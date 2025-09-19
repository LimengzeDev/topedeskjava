package org.mockito.internal.creation.bytebuddy;

import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.Instrumentation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.ProtectionDomain;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.asm.Advice;
import net.bytebuddy.asm.AsmVisitorWrapper;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.MethodDelegation;
import net.bytebuddy.implementation.bind.annotation.TargetMethodAnnotationDrivenBinder;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.OpenedClassReader;
import net.bytebuddy.utility.RandomString;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.creation.bytebuddy.inject.MockMethodDispatcher;
import org.mockito.internal.util.StringUtil;
import org.mockito.internal.util.concurrent.DetachedThreadLocal;
import org.mockito.internal.util.concurrent.WeakConcurrentMap;
import org.mockito.internal.util.concurrent.WeakConcurrentSet;

public class InlineBytecodeGenerator implements BytecodeGenerator, ClassFileTransformer {
   static final Set<Class<?>> EXCLUDES = new HashSet(Arrays.asList(Class.class, Boolean.class, Byte.class, Short.class, Character.class, Integer.class, Long.class, Float.class, Double.class, String.class));
   private static final String PRELOAD = "org.mockito.inline.preload";
   private final ByteBuddy byteBuddy;
   private final Method canRead;
   private final WeakConcurrentSet<Class<?>> flatMocked;
   private final Method getModule;
   private final Instrumentation instrumentation;
   private volatile Throwable lastException;
   private final AsmVisitorWrapper mockTransformer;
   private final WeakConcurrentSet<Class<?>> mocked;
   private final Method redefineModule;
   private final BytecodeGenerator subclassEngine;

   public InlineBytecodeGenerator(Instrumentation var1, WeakConcurrentMap<Object, MockMethodInterceptor> var2, DetachedThreadLocal<Map<Class<?>, MockMethodInterceptor>> var3, Predicate<Class<?>> var4, ConstructionCallback var5) {
      preload();
      this.instrumentation = var1;
      this.byteBuddy = (new ByteBuddy()).with(TypeValidation.DISABLED).with(Implementation.Context.Disabled.Factory.INSTANCE).with(MethodGraph.Compiler.ForDeclaredMethods.INSTANCE).ignore(ElementMatchers.isSynthetic().and(ElementMatchers.not(ElementMatchers.isConstructor())).or(ElementMatchers.isDefaultFinalizer()));
      this.mocked = new WeakConcurrentSet(WeakConcurrentSet.Cleaner.MANUAL);
      this.flatMocked = new WeakConcurrentSet(WeakConcurrentSet.Cleaner.MANUAL);
      String var10 = RandomString.make();
      this.subclassEngine = new TypeCachingBytecodeGenerator(new SubclassBytecodeGenerator(MethodDelegation.withDefaultConfiguration().withBinders(TargetMethodAnnotationDrivenBinder.ParameterBinder.ForFixedValue.OfConstant.of(MockMethodAdvice.Identifier.class, var10)).to(MockMethodAdvice.ForReadObject.class), ElementMatchers.isAbstract().or(ElementMatchers.isNative()).or(ElementMatchers.isToString())), false);
      this.mockTransformer = (new AsmVisitorWrapper.ForDeclaredMethods()).method(ElementMatchers.isVirtual().and(ElementMatchers.not(ElementMatchers.isBridge().or(ElementMatchers.isHashCode()).or(ElementMatchers.isEquals()).or(ElementMatchers.isDefaultFinalizer()))).and(ElementMatchers.not(ElementMatchers.isDeclaredBy((ElementMatcher)ElementMatchers.nameStartsWith("java.")).and(ElementMatchers.isPackagePrivate())).and(ElementMatchers.not(BytecodeGenerator$-CC.isGroovyMethod(true)))), (AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper[])(Advice.withCustomMapping().bind(MockMethodAdvice.Identifier.class, (Object)var10).to(MockMethodAdvice.class))).method(ElementMatchers.isStatic().and(ElementMatchers.not(BytecodeGenerator$-CC.isGroovyMethod(true))), (AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper[])(Advice.withCustomMapping().bind(MockMethodAdvice.Identifier.class, (Object)var10).to(MockMethodAdvice.ForStatic.class))).constructor(ElementMatchers.any(), (AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper[])(new MockMethodAdvice.ConstructorShortcut(var10))).method(ElementMatchers.isHashCode(), (AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper[])(Advice.withCustomMapping().bind(MockMethodAdvice.Identifier.class, (Object)var10).to(MockMethodAdvice.ForHashCode.class))).method(ElementMatchers.isEquals(), (AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper[])(Advice.withCustomMapping().bind(MockMethodAdvice.Identifier.class, (Object)var10).to(MockMethodAdvice.ForEquals.class)));
      Method var6 = null;

      Method var7;
      Method var8;
      label13: {
         Method var9;
         try {
            var8 = Class.class.getMethod("getModule");
            var9 = var8.getReturnType().getMethod("canRead", var8.getReturnType());
            var7 = Instrumentation.class.getMethod("redefineModule", var8.getReturnType(), Set.class, Map.class, Map.class, Set.class, Map.class);
         } catch (Exception var11) {
            var8 = null;
            var7 = null;
            break label13;
         }

         var6 = var8;
         var8 = var7;
         var7 = var9;
      }

      this.getModule = var6;
      this.canRead = var7;
      this.redefineModule = var8;
      MockMethodDispatcher.set(var10, new MockMethodAdvice(var2, var3, var10, var4, var5));
      var1.addTransformer(this, true);
   }

   private void addInterfaces(Set<Class<?>> var1, Class<?>[] var2) {
      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         Class var5 = var2[var3];
         if (this.mocked.add(var5)) {
            if (!this.flatMocked.remove(var5)) {
               assureInitialization(var5);
               var1.add(var5);
            }

            this.addInterfaces(var1, var5.getInterfaces());
         }
      }

   }

   private void assureCanReadMockito(Set<Class<?>> var1) {
      if (this.redefineModule != null) {
         HashSet var2 = new HashSet();

         Exception var10000;
         label60: {
            Object var3;
            Iterator var9;
            boolean var10001;
            try {
               var3 = this.getModule.invoke(Class.forName("org.mockito.internal.creation.bytebuddy.inject.MockMethodDispatcher", false, (ClassLoader)null));
               var9 = var1.iterator();
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label60;
            }

            while(true) {
               try {
                  if (!var9.hasNext()) {
                     break;
                  }

                  Class var4 = (Class)var9.next();
                  Object var13 = this.getModule.invoke(var4);
                  if (!var2.contains(var13) && !(Boolean)this.canRead.invoke(var13, var3)) {
                     var2.add(var13);
                  }
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label60;
               }
            }

            Iterator var14;
            try {
               var14 = var2.iterator();
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label60;
            }

            while(true) {
               try {
                  if (!var14.hasNext()) {
                     return;
                  }

                  Object var11 = var14.next();
                  this.redefineModule.invoke(this.instrumentation, var11, Collections.singleton(var3), Collections.emptyMap(), Collections.emptyMap(), Collections.emptySet(), Collections.emptyMap());
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break;
               }
            }
         }

         Exception var10 = var10000;
         StringBuilder var12 = new StringBuilder();
         var12.append("At least one of those modules: ");
         var12.append(var2);
         var12.append(" is not reading the unnamed module of the bootstrap loader");
         throw new IllegalStateException(StringUtil.join("Could not adjust module graph to make the mock instance dispatcher visible to some classes", "", var12.toString(), "Without such a read edge, the classes that are redefined to become mocks cannot access the mock dispatcher.", "To circumvent this, Mockito attempted to add a read edge to this module what failed for an unexpected reason"), var10);
      }
   }

   private static void assureInitialization(Class<?> var0) {
      try {
         Class.forName(var0.getName(), true, var0.getClassLoader());
         return;
      } catch (ExceptionInInitializerError var5) {
      } finally {
         return;
      }

   }

   private <T> void checkSupportedCombination(boolean var1, MockFeatures<T> var2) {
      label22: {
         if (var1 && !var2.mockedType.isArray() && !var2.mockedType.isPrimitive()) {
            if (Modifier.isFinal(var2.mockedType.getModifiers()) || TypeSupport.INSTANCE.isSealed(var2.mockedType)) {
               break label22;
            }

            Stream var3 = var2.interfaces.stream();
            TypeSupport var4 = TypeSupport.INSTANCE;
            Objects.requireNonNull(var4);
            if (var3.anyMatch(new InlineBytecodeGenerator$$ExternalSyntheticLambda1(var4))) {
               break label22;
            }
         }

         return;
      }

      String var5 = var2.mockedType.getName();
      StringBuilder var6 = new StringBuilder();
      var6.append("Unsupported settings with this type '");
      var6.append(var5);
      var6.append("'");
      throw new MockitoException(var6.toString());
   }

   private static void preload() {
      String var3 = System.getProperty("org.mockito.inline.preload");
      String var2 = var3;
      if (var3 == null) {
         var2 = "java.lang.WeakPairMap,java.lang.WeakPairMap$Pair,java.lang.WeakPairMap$Pair$Weak";
      }

      String[] var5 = var2.split(",");
      int var1 = var5.length;

      for(int var0 = 0; var0 < var1; ++var0) {
         var3 = var5[var0];

         try {
            Class.forName(var3, false, (ClassLoader)null);
         } catch (ClassNotFoundException var4) {
         }
      }

   }

   private <T> void triggerRetransformation(Set<Class<?>> param1, boolean param2) {
      // $FF: Couldn't be decompiled
   }

   public void clearAllCaches() {
      // $FF: Couldn't be decompiled
   }

   public <T> Class<? extends T> mockClass(MockFeatures<T> param1) {
      // $FF: Couldn't be decompiled
   }

   public void mockClassConstruction(Class<?> var1) {
      synchronized(this){}

      try {
         this.triggerRetransformation(Collections.singleton(var1), false);
      } finally {
         ;
      }

   }

   public void mockClassStatic(Class<?> var1) {
      synchronized(this){}

      try {
         this.triggerRetransformation(Collections.singleton(var1), true);
      } finally {
         ;
      }

   }

   public byte[] transform(ClassLoader var1, String var2, Class<?> var3, ProtectionDomain var4, byte[] var5) {
      if (var3 != null && (this.mocked.contains(var3) || this.flatMocked.contains(var3)) && !EXCLUDES.contains(var3)) {
         try {
            DynamicType.Builder var10 = this.byteBuddy.redefine(var3, ClassFileLocator.Simple.of(var3.getName(), var5));
            ParameterWritingVisitorWrapper var8 = new ParameterWritingVisitorWrapper(var3, (InlineBytecodeGenerator$ParameterWritingVisitorWrapper-IA)null);
            byte[] var9 = var10.visit(var8).visit(this.mockTransformer).make().getBytes();
            return var9;
         } catch (Throwable var7) {
            this.lastException = var7;
            return null;
         }
      } else {
         return null;
      }
   }

   private static class ParameterWritingVisitorWrapper extends AsmVisitorWrapper.AbstractBase {
      private final Class<?> type;

      private ParameterWritingVisitorWrapper(Class<?> var1) {
         this.type = var1;
      }

      // $FF: synthetic method
      ParameterWritingVisitorWrapper(Class var1, InlineBytecodeGenerator$ParameterWritingVisitorWrapper-IA var2) {
         this(var1);
      }

      public ClassVisitor wrap(TypeDescription var1, ClassVisitor var2, Implementation.Context var3, TypePool var4, FieldList<FieldDescription.InDefinedShape> var5, MethodList<?> var6, int var7, int var8) {
         Object var9 = var2;
         if (var3.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V8)) {
            var9 = new ParameterAddingClassVisitor(var2, new TypeDescription.ForLoadedType(this.type), (InlineBytecodeGenerator$ParameterWritingVisitorWrapper$ParameterAddingClassVisitor-IA)null);
         }

         return (ClassVisitor)var9;
      }

      private static class MethodParameterStrippingMethodVisitor extends MethodVisitor {
         public MethodParameterStrippingMethodVisitor(MethodVisitor var1) {
            super(OpenedClassReader.ASM_API, var1);
         }

         public void visitParameter(String var1, int var2) {
         }
      }

      private static class ParameterAddingClassVisitor extends ClassVisitor {
         private final TypeDescription typeDescription;

         private ParameterAddingClassVisitor(ClassVisitor var1, TypeDescription var2) {
            super(OpenedClassReader.ASM_API, var1);
            this.typeDescription = var2;
         }

         // $FF: synthetic method
         ParameterAddingClassVisitor(ClassVisitor var1, TypeDescription var2, InlineBytecodeGenerator$ParameterWritingVisitorWrapper$ParameterAddingClassVisitor-IA var3) {
            this(var1, var2);
         }

         public MethodVisitor visitMethod(int var1, String var2, String var3, String var4, String[] var5) {
            MethodVisitor var10 = super.visitMethod(var1, var2, var3, var4, var5);
            MethodList var11 = this.typeDescription.getDeclaredMethods();
            ElementMatcher.Junction var6;
            if (var2.equals("<init>")) {
               var6 = ElementMatchers.isConstructor();
            } else {
               var6 = ElementMatchers.named(var2);
            }

            MethodList var7 = (MethodList)var11.filter(var6.and(ElementMatchers.hasDescriptor(var3)));
            if (var7.size() == 1 && ((MethodDescription)var7.getOnly()).getParameters().hasExplicitMetaData()) {
               Iterator var8 = ((MethodDescription)var7.getOnly()).getParameters().iterator();

               while(var8.hasNext()) {
                  ParameterDescription var9 = (ParameterDescription)var8.next();
                  var10.visitParameter(var9.getName(), var9.getModifiers());
               }

               return new MethodParameterStrippingMethodVisitor(var10);
            } else {
               return var10;
            }
         }
      }
   }
}
