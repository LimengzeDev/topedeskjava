package org.mockito.internal.creation.bytebuddy;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.SoftReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.function.Predicate;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.asm.Advice;
import net.bytebuddy.asm.AsmVisitorWrapper;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bind.annotation.Argument;
import net.bytebuddy.implementation.bind.annotation.This;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.jar.asm.Label;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.Opcodes;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.OpenedClassReader;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.creation.bytebuddy.inject.MockMethodDispatcher;
import org.mockito.internal.debugging.LocationFactory;
import org.mockito.internal.exceptions.stacktrace.ConditionalStackTraceFilter;
import org.mockito.internal.invocation.RealMethod;
import org.mockito.internal.invocation.SerializableMethod;
import org.mockito.internal.invocation.mockref.MockReference;
import org.mockito.internal.invocation.mockref.MockWeakReference;
import org.mockito.internal.util.concurrent.DetachedThreadLocal;
import org.mockito.internal.util.concurrent.WeakConcurrentMap;
import org.mockito.plugins.MemberAccessor;

public class MockMethodAdvice extends MockMethodDispatcher {
   private final MethodGraph.Compiler compiler = MethodGraph.Compiler.Default.forJavaHierarchy();
   private final WeakConcurrentMap<Class<?>, SoftReference<MethodGraph>> graphs = new WeakConcurrentMap.WithInlinedExpunction();
   private final String identifier;
   private final WeakConcurrentMap<Object, MockMethodInterceptor> interceptors;
   private final Predicate<Class<?>> isMockConstruction;
   private final DetachedThreadLocal<Map<Class<?>, MockMethodInterceptor>> mockedStatics;
   private final ConstructionCallback onConstruction;
   private final SelfCallInfo selfCallInfo = new SelfCallInfo((MockMethodAdvice$SelfCallInfo-IA)null);

   public MockMethodAdvice(WeakConcurrentMap<Object, MockMethodInterceptor> var1, DetachedThreadLocal<Map<Class<?>, MockMethodInterceptor>> var2, String var3, Predicate<Class<?>> var4, ConstructionCallback var5) {
      this.interceptors = var1;
      this.mockedStatics = var2;
      this.onConstruction = var5;
      this.identifier = var3;
      this.isMockConstruction = var4;
   }

   @Advice.OnMethodEnter(
      skipOn = Advice.OnNonDefaultValue.class
   )
   private static Callable<?> enter(@MockMethodAdvice.Identifier String var0, @Advice.This Object var1, @Advice.Origin Method var2, @Advice.AllArguments Object[] var3) throws Throwable {
      MockMethodDispatcher var4 = MockMethodDispatcher.get(var0, var1);
      return var4 != null && var4.isMocked(var1) && !var4.isOverridden(var1, var2) ? var4.handle(var1, var2, var3) : null;
   }

   @Advice.OnMethodExit
   private static void exit(@Advice.Return(readOnly = false,typing = Assigner.Typing.DYNAMIC) Object var0, @Advice.Enter Callable<?> var1) throws Throwable {
      if (var1 != null) {
         var1.call();
      }

   }

   static Throwable removeRecursiveCalls(Throwable var0, Class<?> var1) {
      ArrayList var8 = new ArrayList();
      ArrayList var5 = new ArrayList();
      StackTraceElement[] var6 = var0.getStackTrace();
      int var3 = var6.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         StackTraceElement var7 = var6[var2];
         String var10 = var7.getClassName();
         int var4 = var7.getLineNumber();
         StringBuilder var9 = new StringBuilder();
         var9.append(var10);
         var9.append(var4);
         String var12 = var9.toString();
         var4 = var8.lastIndexOf(var12);
         var8.add(var12);
         if (var4 > -1 && var1.getName().equals(var7.getClassName())) {
            var5.add(var4);
         }
      }

      ArrayList var11 = new ArrayList(Arrays.asList(var0.getStackTrace()));
      var5.stream().sorted(Comparator.reverseOrder()).mapToInt(MockMethodAdvice$$ExternalSyntheticLambda1.INSTANCE).forEach(new MockMethodAdvice$$ExternalSyntheticLambda0(var11));
      var0.setStackTrace((StackTraceElement[])var11.toArray(new StackTraceElement[0]));
      return var0;
   }

   private static Object tryInvoke(Method var0, Object var1, Object[] var2) throws Throwable {
      MemberAccessor var3 = Plugins.getMemberAccessor();

      try {
         var1 = var3.invoke(var0, var1, var2);
         return var1;
      } catch (InvocationTargetException var4) {
         Throwable var5 = var4.getCause();
         (new ConditionalStackTraceFilter()).filter(removeRecursiveCalls(var5, var0.getDeclaringClass()));
         throw var5;
      }
   }

   public Callable<?> handle(Object var1, Method var2, Object[] var3) throws Throwable {
      MockMethodInterceptor var5 = (MockMethodInterceptor)this.interceptors.get(var1);
      if (var5 == null) {
         return null;
      } else {
         Object var4;
         if (var1 instanceof Serializable) {
            var4 = new SerializableRealMethodCall(this.identifier, var2, var1, var3, (MockMethodAdvice$SerializableRealMethodCall-IA)null);
         } else {
            var4 = new RealMethodCall(this.selfCallInfo, var2, var1, var3, (MockMethodAdvice$RealMethodCall-IA)null);
         }

         return new ReturnValueWrapper(var5.doIntercept(var1, var2, var3, (RealMethod)var4, LocationFactory.create(true)), (MockMethodAdvice$ReturnValueWrapper-IA)null);
      }
   }

   public Object handleConstruction(Class<?> var1, Object var2, Object[] var3, String[] var4) {
      return this.onConstruction.apply(var1, var2, var3, var4);
   }

   public Callable<?> handleStatic(Class<?> var1, Method var2, Object[] var3) throws Throwable {
      Map var4 = (Map)this.mockedStatics.get();
      return var4 != null && var4.containsKey(var1) ? new ReturnValueWrapper(((MockMethodInterceptor)var4.get(var1)).doIntercept(var1, var2, var3, new StaticMethodCall(this.selfCallInfo, var1, var2, var3, (MockMethodAdvice$StaticMethodCall-IA)null), LocationFactory.create(true)), (MockMethodAdvice$ReturnValueWrapper-IA)null) : null;
   }

   public boolean isConstructorMock(Class<?> var1) {
      return this.isMockConstruction.test(var1);
   }

   public boolean isMock(Object var1) {
      boolean var2;
      if (var1 != this.interceptors.target && this.interceptors.containsKey(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isMocked(Object var1) {
      boolean var2;
      if (this.isMock(var1) && this.selfCallInfo.checkSelfCall(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isMockedStatic(Class<?> var1) {
      boolean var2 = this.selfCallInfo.checkSelfCall(var1);
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         Map var4 = (Map)this.mockedStatics.get();
         var2 = var3;
         if (var4 != null) {
            var2 = var3;
            if (var4.containsKey(var1)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public boolean isOverridden(Object var1, Method var2) {
      SoftReference var4 = (SoftReference)this.graphs.get(var1.getClass());
      MethodGraph var7;
      if (var4 == null) {
         var7 = null;
      } else {
         var7 = (MethodGraph)var4.get();
      }

      Object var5 = var7;
      if (var7 == null) {
         var5 = this.compiler.compile((TypeDefinition)TypeDescription.ForLoadedType.of(var1.getClass()));
         this.graphs.put(var1.getClass(), new SoftReference(var5));
      }

      MethodGraph.Node var6 = ((MethodGraph)var5).locate((new MethodDescription.ForLoadedMethod(var2)).asSignatureToken());
      boolean var3;
      if (var6.getSort().isResolved() && ((MethodDescription.InDefinedShape)var6.getRepresentative().asDefined()).getDeclaringType().represents(var2.getDeclaringClass())) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   static class ConstructorShortcut implements AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper {
      private final String identifier;

      ConstructorShortcut(String var1) {
         this.identifier = var1;
      }

      private static Object[] toFrames(Object var0, List<TypeDescription> var1) {
         Object[] var3 = new Object[var1.size() + 1];
         int var2 = 0;
         var3[0] = var0;

         for(Iterator var5 = var1.iterator(); var5.hasNext(); var3[var2] = var0) {
            TypeDescription var4 = (TypeDescription)var5.next();
            if (!var4.represents(Boolean.TYPE) && !var4.represents(Byte.TYPE) && !var4.represents(Short.TYPE) && !var4.represents(Character.TYPE) && !var4.represents(Integer.TYPE)) {
               if (var4.represents(Long.TYPE)) {
                  var0 = Opcodes.LONG;
               } else if (var4.represents(Float.TYPE)) {
                  var0 = Opcodes.FLOAT;
               } else if (var4.represents(Double.TYPE)) {
                  var0 = Opcodes.DOUBLE;
               } else {
                  var0 = var4.getInternalName();
               }
            } else {
               var0 = Opcodes.INTEGER;
            }

            ++var2;
         }

         return var3;
      }

      public MethodVisitor wrap(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, TypePool var5, int var6, int var7) {
         if (var2.isConstructor() && !var1.represents(Object.class)) {
            MethodList var9 = (MethodList)var1.getSuperClass().asErasure().getDeclaredMethods().filter(ElementMatchers.isConstructor().and(ElementMatchers.isVisibleTo(var1)));
            var6 = Integer.MAX_VALUE;
            boolean var8 = true;
            MethodDescription.InDefinedShape var11 = null;
            Iterator var10 = var9.iterator();

            while(true) {
               MethodDescription.InDefinedShape var12;
               do {
                  do {
                     if (!var10.hasNext()) {
                        if (var11 != null) {
                           return new MethodVisitor(this, OpenedClassReader.ASM_API, var3, var4, var1, var11, var2) {
                              final ConstructorShortcut this$0;
                              final Implementation.Context val$implementationContext;
                              final MethodDescription val$instrumentedMethod;
                              final TypeDescription val$instrumentedType;
                              final MethodDescription.InDefinedShape val$selected;

                              {
                                 this.this$0 = var1;
                                 this.val$implementationContext = var4;
                                 this.val$instrumentedType = var5;
                                 this.val$selected = var6;
                                 this.val$instrumentedMethod = var7;
                              }

                              public void visitCode() {
                                 super.visitCode();
                                 Label var2 = new Label();
                                 super.visitLdcInsn(this.this$0.identifier);
                                 if (this.val$implementationContext.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V5)) {
                                    super.visitLdcInsn(Type.getType(this.val$instrumentedType.getDescriptor()));
                                 } else {
                                    super.visitLdcInsn(this.val$instrumentedType.getName());
                                    super.visitMethodInsn(184, Type.getInternalName(Class.class), "forName", Type.getMethodDescriptor(Type.getType(Class.class), Type.getType(String.class)), false);
                                 }

                                 super.visitMethodInsn(184, Type.getInternalName(MockMethodDispatcher.class), "isConstructorMock", Type.getMethodDescriptor(Type.BOOLEAN_TYPE, Type.getType(String.class), Type.getType(Class.class)), false);
                                 super.visitInsn(3);
                                 super.visitJumpInsn(159, var2);
                                 super.visitVarInsn(25, 0);
                                 Iterator var3 = this.val$selected.getParameters().asTypeList().asErasures().iterator();

                                 while(true) {
                                    TypeDescription var4;
                                    while(var3.hasNext()) {
                                       var4 = (TypeDescription)var3.next();
                                       if (!var4.represents(Boolean.TYPE) && !var4.represents(Byte.TYPE) && !var4.represents(Short.TYPE) && !var4.represents(Character.TYPE) && !var4.represents(Integer.TYPE)) {
                                          if (var4.represents(Long.TYPE)) {
                                             super.visitInsn(9);
                                          } else if (var4.represents(Float.TYPE)) {
                                             super.visitInsn(11);
                                          } else if (var4.represents(Double.TYPE)) {
                                             super.visitInsn(14);
                                          } else {
                                             super.visitInsn(1);
                                          }
                                       } else {
                                          super.visitInsn(3);
                                       }
                                    }

                                    super.visitMethodInsn(183, this.val$selected.getDeclaringType().getInternalName(), this.val$selected.getInternalName(), this.val$selected.getDescriptor(), false);
                                    super.visitLdcInsn(this.this$0.identifier);
                                    if (this.val$implementationContext.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V5)) {
                                       super.visitLdcInsn(Type.getType(this.val$instrumentedType.getDescriptor()));
                                    } else {
                                       super.visitLdcInsn(this.val$instrumentedType.getName());
                                       super.visitMethodInsn(184, Type.getInternalName(Class.class), "forName", Type.getMethodDescriptor(Type.getType(Class.class), Type.getType(String.class)), false);
                                    }

                                    super.visitVarInsn(25, 0);
                                    super.visitLdcInsn(this.val$instrumentedMethod.getParameters().size());
                                    super.visitTypeInsn(189, Type.getInternalName(Object.class));
                                    Iterator var10 = this.val$instrumentedMethod.getParameters().iterator();

                                    int var1;
                                    for(var1 = 0; var10.hasNext(); ++var1) {
                                       ParameterDescription var5 = (ParameterDescription)var10.next();
                                       super.visitInsn(89);
                                       super.visitLdcInsn(var1);
                                       Type var8 = Type.getType(var5.getType().asErasure().getDescriptor());
                                       super.visitVarInsn(var8.getOpcode(21), var5.getOffset());
                                       if (var5.getType().isPrimitive()) {
                                          Type var13 = Type.getType(var5.getType().asErasure().asBoxed().getDescriptor());
                                          super.visitMethodInsn(184, var13.getInternalName(), "valueOf", Type.getMethodDescriptor(var13, var8), false);
                                       }

                                       super.visitInsn(83);
                                    }

                                    super.visitLdcInsn(this.val$instrumentedMethod.getParameters().size());
                                    super.visitTypeInsn(189, Type.getInternalName(String.class));
                                    var3 = this.val$instrumentedMethod.getParameters().asTypeList().asErasures().iterator();

                                    for(var1 = 0; var3.hasNext(); ++var1) {
                                       var4 = (TypeDescription)var3.next();
                                       super.visitInsn(89);
                                       super.visitLdcInsn(var1);
                                       super.visitLdcInsn(var4.getName());
                                       super.visitInsn(83);
                                    }

                                    super.visitMethodInsn(184, Type.getInternalName(MockMethodDispatcher.class), "handleConstruction", Type.getMethodDescriptor(Type.getType(Object.class), Type.getType(String.class), Type.getType(Class.class), Type.getType(Object.class), Type.getType(Object[].class), Type.getType(String[].class)), false);
                                    FieldList var12 = (FieldList)this.val$instrumentedType.getDeclaredFields().filter(ElementMatchers.not(ElementMatchers.isStatic()));
                                    super.visitTypeInsn(192, this.val$instrumentedType.getInternalName());
                                    super.visitInsn(89);
                                    Label var9 = new Label();
                                    super.visitJumpInsn(198, var9);
                                    Iterator var15 = var12.iterator();

                                    while(var15.hasNext()) {
                                       FieldDescription var14 = (FieldDescription)var15.next();
                                       super.visitInsn(89);
                                       super.visitFieldInsn(180, this.val$instrumentedType.getInternalName(), var14.getInternalName(), var14.getDescriptor());
                                       super.visitVarInsn(25, 0);
                                       byte var6;
                                       if (var14.getType().getStackSize() == StackSize.DOUBLE) {
                                          var6 = 91;
                                       } else {
                                          var6 = 90;
                                       }

                                       super.visitInsn(var6);
                                       super.visitInsn(87);
                                       super.visitFieldInsn(181, this.val$instrumentedType.getInternalName(), var14.getInternalName(), var14.getDescriptor());
                                    }

                                    super.visitLabel(var9);
                                    if (this.val$implementationContext.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V6)) {
                                       Object[] var11 = MockMethodAdvice.ConstructorShortcut.toFrames(this.val$instrumentedType.getInternalName(), this.val$instrumentedMethod.getParameters().asTypeList().asErasures());
                                       super.visitFrame(0, var11.length, var11, 1, new Object[]{this.val$instrumentedType.getInternalName()});
                                    }

                                    super.visitInsn(87);
                                    super.visitInsn(177);
                                    super.visitLabel(var2);
                                    if (this.val$implementationContext.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V6)) {
                                       Object[] var7 = MockMethodAdvice.ConstructorShortcut.toFrames(Opcodes.UNINITIALIZED_THIS, this.val$instrumentedMethod.getParameters().asTypeList().asErasures());
                                       super.visitFrame(0, var7.length, var7, 0, new Object[0]);
                                    }

                                    return;
                                 }
                              }

                              public void visitMaxs(int var1, int var2) {
                                 int var3 = Math.max(5, this.val$selected.getStackSize());

                                 for(Iterator var4 = this.val$instrumentedMethod.getParameters().iterator(); var4.hasNext(); var3 = Math.max(Math.max(var3, ((ParameterDescription)var4.next()).getType().getStackSize().getSize() + 6), 8)) {
                                 }

                                 super.visitMaxs(Math.max(var1, var3), var2);
                              }
                           };
                        }

                        return var3;
                     }

                     var12 = (MethodDescription.InDefinedShape)var10.next();
                  } while(var12.getParameters().size() >= var6);
               } while(!var8 && var12.isPackagePrivate());

               var6 = var12.getParameters().size();
               var8 = var12.isPackagePrivate();
               var11 = var12;
            }
         } else {
            return var3;
         }
      }
   }

   static class ForEquals {
      @Advice.OnMethodExit
      private static void enter(@Advice.This Object var0, @Advice.Argument(0) Object var1, @Advice.Return(readOnly = false) boolean var2, @Advice.Enter boolean var3) {
      }

      @Advice.OnMethodEnter(
         skipOn = Advice.OnNonDefaultValue.class
      )
      private static boolean enter(@MockMethodAdvice.Identifier String var0, @Advice.This Object var1) {
         MockMethodDispatcher var3 = MockMethodDispatcher.get(var0, var1);
         boolean var2;
         if (var3 != null && var3.isMock(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   static class ForHashCode {
      @Advice.OnMethodExit
      private static void enter(@Advice.This Object var0, @Advice.Return(readOnly = false) int var1, @Advice.Enter boolean var2) {
         if (var2) {
            System.identityHashCode(var0);
         }

      }

      @Advice.OnMethodEnter(
         skipOn = Advice.OnNonDefaultValue.class
      )
      private static boolean enter(@MockMethodAdvice.Identifier String var0, @Advice.This Object var1) {
         MockMethodDispatcher var3 = MockMethodDispatcher.get(var0, var1);
         boolean var2;
         if (var3 != null && var3.isMock(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   public static class ForReadObject {
      public static void doReadObject(@MockMethodAdvice.Identifier String var0, @This MockAccess var1, @Argument(0) ObjectInputStream var2) throws IOException, ClassNotFoundException {
         var2.defaultReadObject();
         MockMethodAdvice var3 = (MockMethodAdvice)MockMethodDispatcher.get(var0, var1);
         if (var3 != null) {
            var3.interceptors.put(var1, var1.getMockitoInterceptor());
         }

      }
   }

   static class ForStatic {
      @Advice.OnMethodEnter(
         skipOn = Advice.OnNonDefaultValue.class
      )
      private static Callable<?> enter(@MockMethodAdvice.Identifier String var0, @Advice.Origin Class<?> var1, @Advice.Origin Method var2, @Advice.AllArguments Object[] var3) throws Throwable {
         MockMethodDispatcher var4 = MockMethodDispatcher.getStatic(var0, var1);
         return var4 != null && var4.isMockedStatic(var1) ? var4.handleStatic(var1, var2, var3) : null;
      }

      @Advice.OnMethodExit
      private static void exit(@Advice.Return(readOnly = false,typing = Assigner.Typing.DYNAMIC) Object var0, @Advice.Enter Callable<?> var1) throws Throwable {
         if (var1 != null) {
            var1.call();
         }

      }
   }

   @Retention(RetentionPolicy.RUNTIME)
   @interface Identifier {
   }

   private static class RealMethodCall implements RealMethod {
      private final Object[] arguments;
      private final MockWeakReference<Object> instanceRef;
      private final Method origin;
      private final SelfCallInfo selfCallInfo;

      private RealMethodCall(SelfCallInfo var1, Method var2, Object var3, Object[] var4) {
         this.selfCallInfo = var1;
         this.origin = var2;
         this.instanceRef = new MockWeakReference(var3);
         this.arguments = var4;
      }

      // $FF: synthetic method
      RealMethodCall(SelfCallInfo var1, Method var2, Object var3, Object[] var4, MockMethodAdvice$RealMethodCall-IA var5) {
         this(var1, var2, var3, var4);
      }

      public Object invoke() throws Throwable {
         this.selfCallInfo.set(this.instanceRef.get());
         return MockMethodAdvice.tryInvoke(this.origin, this.instanceRef.get(), this.arguments);
      }

      public boolean isInvokable() {
         return true;
      }
   }

   private static class ReturnValueWrapper implements Callable<Object> {
      private final Object returned;

      private ReturnValueWrapper(Object var1) {
         this.returned = var1;
      }

      // $FF: synthetic method
      ReturnValueWrapper(Object var1, MockMethodAdvice$ReturnValueWrapper-IA var2) {
         this(var1);
      }

      public Object call() {
         return this.returned;
      }
   }

   private static class SelfCallInfo extends ThreadLocal<Object> {
      private SelfCallInfo() {
      }

      // $FF: synthetic method
      SelfCallInfo(MockMethodAdvice$SelfCallInfo-IA var1) {
         this();
      }

      boolean checkSelfCall(Object var1) {
         if (var1 == this.get()) {
            this.set((Object)null);
            return false;
         } else {
            return true;
         }
      }

      Object replace(Object var1) {
         Object var2 = this.get();
         this.set(var1);
         return var2;
      }
   }

   private static class SerializableRealMethodCall implements RealMethod {
      private final Object[] arguments;
      private final String identifier;
      private final MockReference<Object> instanceRef;
      private final SerializableMethod origin;

      private SerializableRealMethodCall(String var1, Method var2, Object var3, Object[] var4) {
         this.origin = new SerializableMethod(var2);
         this.identifier = var1;
         this.instanceRef = new MockWeakReference(var3);
         this.arguments = var4;
      }

      // $FF: synthetic method
      SerializableRealMethodCall(String var1, Method var2, Object var3, Object[] var4, MockMethodAdvice$SerializableRealMethodCall-IA var5) {
         this(var1, var2, var3, var4);
      }

      public Object invoke() throws Throwable {
         Method var3 = this.origin.getJavaMethod();
         MockMethodDispatcher var1 = MockMethodDispatcher.get(this.identifier, this.instanceRef.get());
         if (var1 instanceof MockMethodAdvice) {
            MockMethodAdvice var2 = (MockMethodAdvice)var1;
            Object var6 = var2.selfCallInfo.replace(this.instanceRef.get());

            Object var7;
            try {
               var7 = MockMethodAdvice.tryInvoke(var3, this.instanceRef.get(), this.arguments);
            } finally {
               var2.selfCallInfo.set(var6);
            }

            return var7;
         } else {
            throw new MockitoException("Unexpected dispatcher for advice-based super call");
         }
      }

      public boolean isInvokable() {
         return true;
      }
   }

   private static class StaticMethodCall implements RealMethod {
      private final Object[] arguments;
      private final Method origin;
      private final SelfCallInfo selfCallInfo;
      private final Class<?> type;

      private StaticMethodCall(SelfCallInfo var1, Class<?> var2, Method var3, Object[] var4) {
         this.selfCallInfo = var1;
         this.type = var2;
         this.origin = var3;
         this.arguments = var4;
      }

      // $FF: synthetic method
      StaticMethodCall(SelfCallInfo var1, Class var2, Method var3, Object[] var4, MockMethodAdvice$StaticMethodCall-IA var5) {
         this(var1, var2, var3, var4);
      }

      public Object invoke() throws Throwable {
         this.selfCallInfo.set(this.type);
         return MockMethodAdvice.tryInvoke(this.origin, (Object)null, this.arguments);
      }

      public boolean isInvokable() {
         return true;
      }
   }
}
