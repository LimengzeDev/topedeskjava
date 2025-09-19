package net.bytebuddy.asm;

import java.io.IOException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.build.RepeatedAnnotationPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationValue;
import net.bytebuddy.description.enumeration.EnumerationDescription;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.method.ParameterList;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.TargetType;
import net.bytebuddy.dynamic.scaffold.FieldLocator;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.implementation.FieldAccessor;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.SuperMethodCall;
import net.bytebuddy.implementation.bytecode.Addition;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.Removal;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.implementation.bytecode.Throw;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.collection.ArrayAccess;
import net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import net.bytebuddy.implementation.bytecode.constant.MethodConstant;
import net.bytebuddy.implementation.bytecode.constant.NullConstant;
import net.bytebuddy.implementation.bytecode.constant.SerializedConstant;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.AnnotationVisitor;
import net.bytebuddy.jar.asm.Attribute;
import net.bytebuddy.jar.asm.ClassReader;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.Label;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.Opcodes;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.jar.asm.TypePath;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.ConstantValue;
import net.bytebuddy.utility.JavaConstant;
import net.bytebuddy.utility.JavaType;
import net.bytebuddy.utility.OpenedClassReader;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.visitor.ExceptionTableSensitiveMethodVisitor;
import net.bytebuddy.utility.visitor.LineNumberPrependingMethodVisitor;
import net.bytebuddy.utility.visitor.StackAwareMethodVisitor;

@HashCodeAndEqualsPlugin.Enhance
public class Advice implements AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper, Implementation {
   private static final MethodDescription.InDefinedShape BACKUP_ARGUMENTS;
   private static final MethodDescription.InDefinedShape INLINE_ENTER;
   private static final MethodDescription.InDefinedShape INLINE_EXIT;
   private static final MethodDescription.InDefinedShape ON_THROWABLE;
   private static final MethodDescription.InDefinedShape PREPEND_LINE_NUMBER;
   private static final MethodDescription.InDefinedShape REPEAT_ON;
   private static final MethodDescription.InDefinedShape REPEAT_ON_INDEX;
   private static final MethodDescription.InDefinedShape SKIP_ON;
   private static final MethodDescription.InDefinedShape SKIP_ON_INDEX;
   private static final MethodDescription.InDefinedShape SUPPRESS_ENTER;
   private static final MethodDescription.InDefinedShape SUPPRESS_EXIT;
   @AlwaysNull
   private static final ClassReader UNDEFINED;
   private final Assigner assigner;
   private final Implementation delegate;
   private final ExceptionHandler exceptionHandler;
   private final Dispatcher.Resolved.ForMethodEnter methodEnter;
   private final Dispatcher.Resolved.ForMethodExit methodExit;

   static {
      MethodList var0 = TypeDescription.ForLoadedType.of(OnMethodEnter.class).getDeclaredMethods();
      SKIP_ON = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("skipOn"))).getOnly();
      SKIP_ON_INDEX = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("skipOnIndex"))).getOnly();
      PREPEND_LINE_NUMBER = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("prependLineNumber"))).getOnly();
      INLINE_ENTER = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("inline"))).getOnly();
      SUPPRESS_ENTER = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("suppress"))).getOnly();
      var0 = TypeDescription.ForLoadedType.of(OnMethodExit.class).getDeclaredMethods();
      REPEAT_ON = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("repeatOn"))).getOnly();
      REPEAT_ON_INDEX = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("repeatOnIndex"))).getOnly();
      ON_THROWABLE = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("onThrowable"))).getOnly();
      BACKUP_ARGUMENTS = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("backupArguments"))).getOnly();
      INLINE_EXIT = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("inline"))).getOnly();
      SUPPRESS_EXIT = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("suppress"))).getOnly();
   }

   protected Advice(Dispatcher.Resolved.ForMethodEnter var1, Dispatcher.Resolved.ForMethodExit var2) {
      this(var1, var2, Assigner.DEFAULT, Advice.ExceptionHandler.Default.SUPPRESSING, SuperMethodCall.INSTANCE);
   }

   private Advice(Dispatcher.Resolved.ForMethodEnter var1, Dispatcher.Resolved.ForMethodExit var2, Assigner var3, ExceptionHandler var4, Implementation var5) {
      this.methodEnter = var1;
      this.methodExit = var2;
      this.assigner = var3;
      this.exceptionHandler = var4;
      this.delegate = var5;
   }

   private static Dispatcher.Unresolved locate(Class<? extends Annotation> var0, MethodDescription.InDefinedShape var1, Dispatcher.Unresolved var2, MethodDescription.InDefinedShape var3, Delegator.Factory var4) {
      AnnotationDescription.Loadable var5 = var3.getDeclaredAnnotations().ofType(var0);
      if (var5 == null) {
         return var2;
      } else {
         StringBuilder var6;
         if (!var2.isAlive()) {
            if (var3.isStatic()) {
               Object var7;
               if ((Boolean)var5.getValue(var1).resolve(Boolean.class)) {
                  var7 = new Dispatcher.Inlining(var3);
               } else {
                  var7 = new Dispatcher.Delegating(var3, var4);
               }

               return (Dispatcher.Unresolved)var7;
            } else {
               var6 = new StringBuilder();
               var6.append("Advice for ");
               var6.append(var3);
               var6.append(" is not static");
               throw new IllegalStateException(var6.toString());
            }
         } else {
            var6 = new StringBuilder();
            var6.append("Duplicate advice for ");
            var6.append(var2);
            var6.append(" and ");
            var6.append(var3);
            throw new IllegalStateException(var6.toString());
         }
      }
   }

   public static Advice to(Class<?> var0) {
      return to(var0, ClassFileLocator.ForClassLoader.of(var0.getClassLoader()));
   }

   public static Advice to(Class<?> var0, Class<?> var1) {
      ClassLoader var2 = var0.getClassLoader();
      ClassLoader var3 = var1.getClassLoader();
      Object var4;
      if (var2 == var3) {
         var4 = ClassFileLocator.ForClassLoader.of(var2);
      } else {
         var4 = new ClassFileLocator.Compound(new ClassFileLocator[]{ClassFileLocator.ForClassLoader.of(var2), ClassFileLocator.ForClassLoader.of(var3)});
      }

      return to((Class)var0, (Class)var1, (ClassFileLocator)var4);
   }

   public static Advice to(Class<?> var0, Class<?> var1, ClassFileLocator var2) {
      return to(TypeDescription.ForLoadedType.of(var0), TypeDescription.ForLoadedType.of(var1), var2);
   }

   public static Advice to(Class<?> var0, ClassFileLocator var1) {
      return to(TypeDescription.ForLoadedType.of(var0), var1);
   }

   public static Advice to(TypeDescription var0) {
      return to((TypeDescription)var0, (ClassFileLocator)ClassFileLocator.NoOp.INSTANCE);
   }

   protected static Advice to(TypeDescription var0, PostProcessor.Factory var1, ClassFileLocator var2, List<? extends OffsetMapping.Factory<?>> var3, Delegator.Factory var4) {
      Object var6 = Advice.Dispatcher.Inactive.INSTANCE;
      Object var5 = Advice.Dispatcher.Inactive.INSTANCE;

      MethodDescription.InDefinedShape var8;
      for(Iterator var7 = var0.getDeclaredMethods().iterator(); var7.hasNext(); var5 = locate(OnMethodExit.class, INLINE_EXIT, (Dispatcher.Unresolved)var5, var8, var4)) {
         var8 = (MethodDescription.InDefinedShape)var7.next();
         var6 = locate(OnMethodEnter.class, INLINE_ENTER, (Dispatcher.Unresolved)var6, var8, var4);
      }

      if (!((Dispatcher.Unresolved)var6).isAlive() && !((Dispatcher.Unresolved)var5).isAlive()) {
         StringBuilder var15 = new StringBuilder();
         var15.append("No advice defined by ");
         var15.append(var0);
         throw new IllegalArgumentException(var15.toString());
      } else {
         IOException var10000;
         label48: {
            ClassReader var16;
            boolean var10001;
            label47: {
               label60: {
                  label44:
                  try {
                     if (!((Dispatcher.Unresolved)var6).isBinary() && !((Dispatcher.Unresolved)var5).isBinary()) {
                        break label44;
                     }
                     break label60;
                  } catch (IOException var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label48;
                  }

                  try {
                     var16 = UNDEFINED;
                     break label47;
                  } catch (IOException var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label48;
                  }
               }

               try {
                  var16 = OpenedClassReader.of(var2.locate(var0.getName()).resolve());
               } catch (IOException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label48;
               }
            }

            try {
               Advice var14 = new Advice(((Dispatcher.Unresolved)var6).asMethodEnter(var3, var16, (Dispatcher.Unresolved)var5, var1), ((Dispatcher.Unresolved)var5).asMethodExit(var3, var16, (Dispatcher.Unresolved)var6, var1));
               return var14;
            } catch (IOException var9) {
               var10000 = var9;
               var10001 = false;
            }
         }

         IOException var13 = var10000;
         StringBuilder var17 = new StringBuilder();
         var17.append("Error reading class file of ");
         var17.append(var0);
         throw new IllegalStateException(var17.toString(), var13);
      }
   }

   public static Advice to(TypeDescription var0, TypeDescription var1) {
      return to((TypeDescription)var0, (TypeDescription)var1, ClassFileLocator.NoOp.INSTANCE);
   }

   protected static Advice to(TypeDescription var0, TypeDescription var1, PostProcessor.Factory var2, ClassFileLocator var3, List<? extends OffsetMapping.Factory<?>> var4, Delegator.Factory var5) {
      Object var6 = Advice.Dispatcher.Inactive.INSTANCE;
      Object var7 = Advice.Dispatcher.Inactive.INSTANCE;

      Iterator var8;
      MethodDescription.InDefinedShape var9;
      for(var8 = var0.getDeclaredMethods().iterator(); var8.hasNext(); var6 = locate(OnMethodEnter.class, INLINE_ENTER, (Dispatcher.Unresolved)var6, var9, var5)) {
         var9 = (MethodDescription.InDefinedShape)var8.next();
      }

      if (!((Dispatcher.Unresolved)var6).isAlive()) {
         StringBuilder var16 = new StringBuilder();
         var16.append("No enter advice defined by ");
         var16.append(var0);
         throw new IllegalArgumentException(var16.toString());
      } else {
         for(var8 = var1.getDeclaredMethods().iterator(); var8.hasNext(); var7 = locate(OnMethodExit.class, INLINE_EXIT, (Dispatcher.Unresolved)var7, var9, var5)) {
            var9 = (MethodDescription.InDefinedShape)var8.next();
         }

         if (!((Dispatcher.Unresolved)var7).isAlive()) {
            StringBuilder var15 = new StringBuilder();
            var15.append("No exit advice defined by ");
            var15.append(var1);
            throw new IllegalArgumentException(var15.toString());
         } else {
            IOException var10000;
            label77: {
               boolean var10001;
               ClassReader var21;
               label80: {
                  try {
                     if (((Dispatcher.Unresolved)var6).isBinary()) {
                        var21 = OpenedClassReader.of(var3.locate(var0.getName()).resolve());
                        break label80;
                     }
                  } catch (IOException var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label77;
                  }

                  try {
                     var21 = UNDEFINED;
                  } catch (IOException var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label77;
                  }
               }

               ClassReader var19;
               Dispatcher.Resolved.ForMethodEnter var22;
               label81: {
                  try {
                     var22 = ((Dispatcher.Unresolved)var6).asMethodEnter(var4, var21, (Dispatcher.Unresolved)var7, var2);
                     if (((Dispatcher.Unresolved)var7).isBinary()) {
                        var19 = OpenedClassReader.of(var3.locate(var1.getName()).resolve());
                        break label81;
                     }
                  } catch (IOException var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label77;
                  }

                  try {
                     var19 = UNDEFINED;
                  } catch (IOException var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label77;
                  }
               }

               try {
                  Advice var18 = new Advice(var22, ((Dispatcher.Unresolved)var7).asMethodExit(var4, var19, (Dispatcher.Unresolved)var6, var2));
                  return var18;
               } catch (IOException var10) {
                  var10000 = var10;
                  var10001 = false;
               }
            }

            IOException var20 = var10000;
            StringBuilder var17 = new StringBuilder();
            var17.append("Error reading class file of ");
            var17.append(var0);
            var17.append(" or ");
            var17.append(var1);
            throw new IllegalStateException(var17.toString(), var20);
         }
      }
   }

   public static Advice to(TypeDescription var0, TypeDescription var1, ClassFileLocator var2) {
      return to(var0, var1, Advice.PostProcessor.NoOp.INSTANCE, var2, Collections.emptyList(), Advice.Delegator.ForRegularInvocation.Factory.INSTANCE);
   }

   public static Advice to(TypeDescription var0, ClassFileLocator var1) {
      return to(var0, Advice.PostProcessor.NoOp.INSTANCE, var1, Collections.emptyList(), Advice.Delegator.ForRegularInvocation.Factory.INSTANCE);
   }

   public static WithCustomMapping withCustomMapping() {
      return new WithCustomMapping();
   }

   public ByteCodeAppender appender(Implementation.Target var1) {
      return new Appender(this, var1, this.delegate.appender(var1));
   }

   protected MethodVisitor doWrap(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, int var5, int var6) {
      if (this.methodEnter.isPrependLineNumber()) {
         var3 = new LineNumberPrependingMethodVisitor((MethodVisitor)var3);
      }

      if (!this.methodExit.isAlive()) {
         return new AdviceVisitor.WithoutExitAdvice((MethodVisitor)var3, var4, this.assigner, this.exceptionHandler.resolve(var2, var1), var1, var2, this.methodEnter, var5, var6);
      } else if (this.methodExit.getThrowable().represents(NoExceptionHandler.class)) {
         return new AdviceVisitor.WithExitAdvice.WithoutExceptionHandling((MethodVisitor)var3, var4, this.assigner, this.exceptionHandler.resolve(var2, var1), var1, var2, this.methodEnter, this.methodExit, var5, var6);
      } else if (!var2.isConstructor()) {
         Assigner var9 = this.assigner;
         StackManipulation var7 = this.exceptionHandler.resolve(var2, var1);
         Dispatcher.Resolved.ForMethodEnter var10 = this.methodEnter;
         Dispatcher.Resolved.ForMethodExit var8 = this.methodExit;
         return new AdviceVisitor.WithExitAdvice.WithExceptionHandling((MethodVisitor)var3, var4, var9, var7, var1, var2, var10, var8, var5, var6, var8.getThrowable());
      } else {
         StringBuilder var11 = new StringBuilder();
         var11.append("Cannot catch exception during constructor call for ");
         var11.append(var2);
         throw new IllegalStateException(var11.toString());
      }
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         Dispatcher.Resolved.ForMethodEnter var2 = this.methodEnter;
         Advice var3 = (Advice)var1;
         if (!var2.equals(var3.methodEnter)) {
            return false;
         } else if (!this.methodExit.equals(var3.methodExit)) {
            return false;
         } else if (!this.assigner.equals(var3.assigner)) {
            return false;
         } else if (!this.exceptionHandler.equals(var3.exceptionHandler)) {
            return false;
         } else {
            return this.delegate.equals(var3.delegate);
         }
      }
   }

   public int hashCode() {
      return ((((this.getClass().hashCode() * 31 + this.methodEnter.hashCode()) * 31 + this.methodExit.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.exceptionHandler.hashCode()) * 31 + this.delegate.hashCode();
   }

   public AsmVisitorWrapper.ForDeclaredMethods on(ElementMatcher<? super MethodDescription> var1) {
      return (new AsmVisitorWrapper.ForDeclaredMethods()).invokable(var1, this);
   }

   public InstrumentedType prepare(InstrumentedType var1) {
      return this.delegate.prepare(var1);
   }

   public Advice withAssigner(Assigner var1) {
      return new Advice(this.methodEnter, this.methodExit, var1, this.exceptionHandler, this.delegate);
   }

   public Advice withExceptionHandler(ExceptionHandler var1) {
      return new Advice(this.methodEnter, this.methodExit, this.assigner, var1, this.delegate);
   }

   public Advice withExceptionHandler(StackManipulation var1) {
      return this.withExceptionHandler((ExceptionHandler)(new ExceptionHandler.Simple(var1)));
   }

   public Advice withExceptionPrinting() {
      return this.withExceptionHandler((ExceptionHandler)Advice.ExceptionHandler.Default.PRINTING);
   }

   public Implementation wrap(Implementation var1) {
      return new Advice(this.methodEnter, this.methodExit, this.assigner, this.exceptionHandler, var1);
   }

   public MethodVisitor wrap(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, TypePool var5, int var6, int var7) {
      MethodVisitor var8 = var3;
      if (!var2.isAbstract()) {
         if (var2.isNative()) {
            var8 = var3;
         } else {
            var8 = this.doWrap(var1, var2, var3, var4, var6, var7);
         }
      }

      return var8;
   }

   protected abstract static class AdviceVisitor extends ExceptionTableSensitiveMethodVisitor implements Dispatcher.RelocationHandler.Relocation {
      private static final int THIS_VARIABLE_INDEX = 0;
      private static final String THIS_VARIABLE_NAME = "this";
      protected final ArgumentHandler.ForInstrumentedMethod argumentHandler;
      protected final MethodDescription instrumentedMethod;
      private final Dispatcher.Bound methodEnter;
      protected final Dispatcher.Bound methodExit;
      protected final MethodSizeHandler.ForInstrumentedMethod methodSizeHandler;
      private final Label preparationStart;
      protected final StackMapFrameHandler.ForInstrumentedMethod stackMapFrameHandler;

      protected AdviceVisitor(MethodVisitor var1, Implementation.Context var2, Assigner var3, StackManipulation var4, TypeDescription var5, MethodDescription var6, Dispatcher.Resolved.ForMethodEnter var7, Dispatcher.Resolved.ForMethodExit var8, List<? extends TypeDescription> var9, int var10, int var11) {
         super(OpenedClassReader.ASM_API, var1);
         this.instrumentedMethod = var6;
         Label var14 = new Label();
         this.preparationStart = var14;
         TreeMap var12 = new TreeMap();
         var12.putAll(var7.getNamedTypes());
         var12.putAll(var8.getNamedTypes());
         ArgumentHandler.ForInstrumentedMethod var15 = var8.getArgumentHandlerFactory().resolve(var6, var7.getAdviceType(), var8.getAdviceType(), var12);
         this.argumentHandler = var15;
         List var18;
         if (var8.getAdviceType().represents(Void.TYPE)) {
            var18 = Collections.emptyList();
         } else {
            var18 = Collections.singletonList(var8.getAdviceType().asErasure());
         }

         List var16 = CompoundList.of(var18, var15.getNamedTypes());
         if (var7.getActualAdviceType().represents(Void.TYPE)) {
            var18 = Collections.emptyList();
         } else {
            var18 = Collections.singletonList(var7.getActualAdviceType().asErasure());
         }

         List var13;
         if (var7.getAdviceType().represents(Void.TYPE)) {
            var13 = Collections.emptyList();
         } else {
            var13 = Collections.singletonList(var7.getAdviceType().asErasure());
         }

         MethodSizeHandler.ForInstrumentedMethod var17 = Advice.MethodSizeHandler.Default.of(var6, var16, var13, var9, var15.isCopyingArguments(), var10);
         this.methodSizeHandler = var17;
         StackMapFrameHandler.ForInstrumentedMethod var19 = Advice.StackMapFrameHandler.Default.of(var5, var6, var16, var18, var13, var9, var8.isAlive(), var15.isCopyingArguments(), var2.getClassFileVersion(), var10, var11);
         this.stackMapFrameHandler = var19;
         this.methodEnter = var7.bind(var5, var6, var1, var2, var3, var15, var17, var19, var4, this);
         this.methodExit = var8.bind(var5, var6, var1, var2, var3, var15, var17, var19, var4, new Dispatcher.RelocationHandler.Relocation.ForLabel(var14));
      }

      protected void onAfterExceptionTable() {
         this.methodEnter.prepare();
         this.onUserPrepare();
         this.methodExit.prepare();
         this.methodEnter.initialize();
         this.methodExit.initialize();
         this.stackMapFrameHandler.injectInitializationFrame(this.mv);
         this.methodEnter.apply();
         this.mv.visitLabel(this.preparationStart);
         this.methodSizeHandler.requireStackSize(this.argumentHandler.prepare(this.mv));
         this.stackMapFrameHandler.injectStartFrame(this.mv);
         this.mv.visitInsn(0);
         this.onUserStart();
      }

      protected abstract void onUserEnd();

      protected abstract void onUserPrepare();

      protected abstract void onUserStart();

      public void onVisitFrame(int var1, int var2, @MaybeNull Object[] var3, int var4, @MaybeNull Object[] var5) {
         this.stackMapFrameHandler.translateFrame(this.mv, var1, var2, var3, var4, var5);
      }

      protected void onVisitIincInsn(int var1, int var2) {
         this.mv.visitIincInsn(this.argumentHandler.argument(var1), var2);
      }

      protected void onVisitVarInsn(int var1, int var2) {
         this.mv.visitVarInsn(var1, this.argumentHandler.argument(var2));
      }

      public void visitLocalVariable(String var1, String var2, String var3, Label var4, Label var5, int var6) {
         MethodVisitor var7 = this.mv;
         if (var6 != 0 || !"this".equals(var1)) {
            var6 = this.argumentHandler.argument(var6);
         }

         var7.visitLocalVariable(var1, var2, var3, var4, var5, var6);
      }

      public AnnotationVisitor visitLocalVariableAnnotation(int var1, TypePath var2, Label[] var3, Label[] var4, int[] var5, String var6, boolean var7) {
         int[] var9 = new int[var5.length];

         for(int var8 = 0; var8 < var5.length; ++var8) {
            var9[var8] = this.argumentHandler.argument(var5[var8]);
         }

         return this.mv.visitLocalVariableAnnotation(var1, var2, var3, var4, var9, var6, var7);
      }

      public void visitMaxs(int var1, int var2) {
         this.onUserEnd();
         this.mv.visitMaxs(this.methodSizeHandler.compoundStackSize(var1), this.methodSizeHandler.compoundLocalVariableLength(var2));
      }

      protected abstract static class WithExitAdvice extends AdviceVisitor {
         protected final Label returnHandler = new Label();

         protected WithExitAdvice(MethodVisitor var1, Implementation.Context var2, Assigner var3, StackManipulation var4, TypeDescription var5, MethodDescription var6, Dispatcher.Resolved.ForMethodEnter var7, Dispatcher.Resolved.ForMethodExit var8, List<? extends TypeDescription> var9, int var10, int var11) {
            super(StackAwareMethodVisitor.of(var1, var6), var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         }

         public void apply(MethodVisitor var1) {
            if (!this.instrumentedMethod.getReturnType().represents(Boolean.TYPE) && !this.instrumentedMethod.getReturnType().represents(Byte.TYPE) && !this.instrumentedMethod.getReturnType().represents(Short.TYPE) && !this.instrumentedMethod.getReturnType().represents(Character.TYPE) && !this.instrumentedMethod.getReturnType().represents(Integer.TYPE)) {
               if (this.instrumentedMethod.getReturnType().represents(Long.TYPE)) {
                  var1.visitInsn(9);
               } else if (this.instrumentedMethod.getReturnType().represents(Float.TYPE)) {
                  var1.visitInsn(11);
               } else if (this.instrumentedMethod.getReturnType().represents(Double.TYPE)) {
                  var1.visitInsn(14);
               } else if (!this.instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                  var1.visitInsn(1);
               }
            } else {
               var1.visitInsn(3);
            }

            var1.visitJumpInsn(167, this.returnHandler);
         }

         protected abstract void onExitAdviceReturn();

         protected void onUserEnd() {
            this.mv.visitLabel(this.returnHandler);
            this.onUserReturn();
            this.stackMapFrameHandler.injectCompletionFrame(this.mv);
            this.methodExit.apply();
            this.onExitAdviceReturn();
            if (!this.instrumentedMethod.getReturnType().represents(Boolean.TYPE) && !this.instrumentedMethod.getReturnType().represents(Byte.TYPE) && !this.instrumentedMethod.getReturnType().represents(Short.TYPE) && !this.instrumentedMethod.getReturnType().represents(Character.TYPE) && !this.instrumentedMethod.getReturnType().represents(Integer.TYPE)) {
               if (this.instrumentedMethod.getReturnType().represents(Long.TYPE)) {
                  this.mv.visitVarInsn(22, this.argumentHandler.returned());
                  this.mv.visitInsn(173);
               } else if (this.instrumentedMethod.getReturnType().represents(Float.TYPE)) {
                  this.mv.visitVarInsn(23, this.argumentHandler.returned());
                  this.mv.visitInsn(174);
               } else if (this.instrumentedMethod.getReturnType().represents(Double.TYPE)) {
                  this.mv.visitVarInsn(24, this.argumentHandler.returned());
                  this.mv.visitInsn(175);
               } else if (!this.instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                  this.mv.visitVarInsn(25, this.argumentHandler.returned());
                  this.mv.visitInsn(176);
               } else {
                  this.mv.visitInsn(177);
               }
            } else {
               this.mv.visitVarInsn(21, this.argumentHandler.returned());
               this.mv.visitInsn(172);
            }

            this.methodSizeHandler.requireStackSize(this.instrumentedMethod.getReturnType().getStackSize().getSize());
         }

         protected abstract void onUserReturn();

         protected void onVisitInsn(int var1) {
            switch (var1) {
               case 172:
                  this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(54, 21, StackSize.SINGLE));
                  break;
               case 173:
                  this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(55, 22, StackSize.DOUBLE));
                  break;
               case 174:
                  this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(56, 23, StackSize.SINGLE));
                  break;
               case 175:
                  this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(57, 24, StackSize.DOUBLE));
                  break;
               case 176:
                  this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(58, 25, StackSize.SINGLE));
                  break;
               case 177:
                  ((StackAwareMethodVisitor)this.mv).drainStack();
                  break;
               default:
                  this.mv.visitInsn(var1);
                  return;
            }

            this.mv.visitJumpInsn(167, this.returnHandler);
         }

         protected static class WithExceptionHandling extends WithExitAdvice {
            private final Label exceptionHandler;
            private final TypeDescription throwable;
            protected final Label userStart;

            protected WithExceptionHandling(MethodVisitor var1, Implementation.Context var2, Assigner var3, StackManipulation var4, TypeDescription var5, MethodDescription var6, Dispatcher.Resolved.ForMethodEnter var7, Dispatcher.Resolved.ForMethodExit var8, int var9, int var10, TypeDescription var11) {
               List var12;
               if (var6.getReturnType().represents(Void.TYPE)) {
                  var12 = Collections.singletonList(TypeDescription.ForLoadedType.of(Throwable.class));
               } else {
                  var12 = Arrays.asList(var6.getReturnType().asErasure(), TypeDescription.ForLoadedType.of(Throwable.class));
               }

               super(var1, var2, var3, var4, var5, var6, var7, var8, var12, var9, var10);
               this.throwable = var11;
               this.exceptionHandler = new Label();
               this.userStart = new Label();
            }

            protected void onExitAdviceReturn() {
               this.mv.visitVarInsn(25, this.argumentHandler.thrown());
               Label var1 = new Label();
               this.mv.visitJumpInsn(198, var1);
               this.mv.visitVarInsn(25, this.argumentHandler.thrown());
               this.mv.visitInsn(191);
               this.mv.visitLabel(var1);
               this.stackMapFrameHandler.injectPostCompletionFrame(this.mv);
            }

            protected void onUserPrepare() {
               this.mv.visitTryCatchBlock(this.userStart, this.returnHandler, this.exceptionHandler, this.throwable.getInternalName());
            }

            protected void onUserReturn() {
               this.stackMapFrameHandler.injectReturnFrame(this.mv);
               if (!this.instrumentedMethod.getReturnType().represents(Boolean.TYPE) && !this.instrumentedMethod.getReturnType().represents(Byte.TYPE) && !this.instrumentedMethod.getReturnType().represents(Short.TYPE) && !this.instrumentedMethod.getReturnType().represents(Character.TYPE) && !this.instrumentedMethod.getReturnType().represents(Integer.TYPE)) {
                  if (this.instrumentedMethod.getReturnType().represents(Long.TYPE)) {
                     this.mv.visitVarInsn(55, this.argumentHandler.returned());
                  } else if (this.instrumentedMethod.getReturnType().represents(Float.TYPE)) {
                     this.mv.visitVarInsn(56, this.argumentHandler.returned());
                  } else if (this.instrumentedMethod.getReturnType().represents(Double.TYPE)) {
                     this.mv.visitVarInsn(57, this.argumentHandler.returned());
                  } else if (!this.instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                     this.mv.visitVarInsn(58, this.argumentHandler.returned());
                  }
               } else {
                  this.mv.visitVarInsn(54, this.argumentHandler.returned());
               }

               this.mv.visitInsn(1);
               this.mv.visitVarInsn(58, this.argumentHandler.thrown());
               Label var1 = new Label();
               this.mv.visitJumpInsn(167, var1);
               this.mv.visitLabel(this.exceptionHandler);
               this.stackMapFrameHandler.injectExceptionFrame(this.mv);
               this.mv.visitVarInsn(58, this.argumentHandler.thrown());
               if (!this.instrumentedMethod.getReturnType().represents(Boolean.TYPE) && !this.instrumentedMethod.getReturnType().represents(Byte.TYPE) && !this.instrumentedMethod.getReturnType().represents(Short.TYPE) && !this.instrumentedMethod.getReturnType().represents(Character.TYPE) && !this.instrumentedMethod.getReturnType().represents(Integer.TYPE)) {
                  if (this.instrumentedMethod.getReturnType().represents(Long.TYPE)) {
                     this.mv.visitInsn(9);
                     this.mv.visitVarInsn(55, this.argumentHandler.returned());
                  } else if (this.instrumentedMethod.getReturnType().represents(Float.TYPE)) {
                     this.mv.visitInsn(11);
                     this.mv.visitVarInsn(56, this.argumentHandler.returned());
                  } else if (this.instrumentedMethod.getReturnType().represents(Double.TYPE)) {
                     this.mv.visitInsn(14);
                     this.mv.visitVarInsn(57, this.argumentHandler.returned());
                  } else if (!this.instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                     this.mv.visitInsn(1);
                     this.mv.visitVarInsn(58, this.argumentHandler.returned());
                  }
               } else {
                  this.mv.visitInsn(3);
                  this.mv.visitVarInsn(54, this.argumentHandler.returned());
               }

               this.mv.visitLabel(var1);
               this.methodSizeHandler.requireStackSize(StackSize.SINGLE.getSize());
            }

            protected void onUserStart() {
               this.mv.visitLabel(this.userStart);
            }
         }

         protected static class WithoutExceptionHandling extends WithExitAdvice {
            protected WithoutExceptionHandling(MethodVisitor var1, Implementation.Context var2, Assigner var3, StackManipulation var4, TypeDescription var5, MethodDescription var6, Dispatcher.Resolved.ForMethodEnter var7, Dispatcher.Resolved.ForMethodExit var8, int var9, int var10) {
               List var11;
               if (var6.getReturnType().represents(Void.TYPE)) {
                  var11 = Collections.emptyList();
               } else {
                  var11 = Collections.singletonList(var6.getReturnType().asErasure());
               }

               super(var1, var2, var3, var4, var5, var6, var7, var8, var11, var9, var10);
            }

            protected void onExitAdviceReturn() {
            }

            protected void onUserPrepare() {
            }

            protected void onUserReturn() {
               if (!this.instrumentedMethod.getReturnType().represents(Boolean.TYPE) && !this.instrumentedMethod.getReturnType().represents(Byte.TYPE) && !this.instrumentedMethod.getReturnType().represents(Short.TYPE) && !this.instrumentedMethod.getReturnType().represents(Character.TYPE) && !this.instrumentedMethod.getReturnType().represents(Integer.TYPE)) {
                  if (this.instrumentedMethod.getReturnType().represents(Long.TYPE)) {
                     this.stackMapFrameHandler.injectReturnFrame(this.mv);
                     this.mv.visitVarInsn(55, this.argumentHandler.returned());
                  } else if (this.instrumentedMethod.getReturnType().represents(Float.TYPE)) {
                     this.stackMapFrameHandler.injectReturnFrame(this.mv);
                     this.mv.visitVarInsn(56, this.argumentHandler.returned());
                  } else if (this.instrumentedMethod.getReturnType().represents(Double.TYPE)) {
                     this.stackMapFrameHandler.injectReturnFrame(this.mv);
                     this.mv.visitVarInsn(57, this.argumentHandler.returned());
                  } else if (!this.instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                     this.stackMapFrameHandler.injectReturnFrame(this.mv);
                     this.mv.visitVarInsn(58, this.argumentHandler.returned());
                  }
               } else {
                  this.stackMapFrameHandler.injectReturnFrame(this.mv);
                  this.mv.visitVarInsn(54, this.argumentHandler.returned());
               }

            }

            protected void onUserStart() {
            }
         }
      }

      protected static class WithoutExitAdvice extends AdviceVisitor {
         protected WithoutExitAdvice(MethodVisitor var1, Implementation.Context var2, Assigner var3, StackManipulation var4, TypeDescription var5, MethodDescription var6, Dispatcher.Resolved.ForMethodEnter var7, int var8, int var9) {
            super(var1, var2, var3, var4, var5, var6, var7, Advice.Dispatcher.Inactive.INSTANCE, Collections.emptyList(), var8, var9);
         }

         public void apply(MethodVisitor var1) {
            if (!this.instrumentedMethod.getReturnType().represents(Boolean.TYPE) && !this.instrumentedMethod.getReturnType().represents(Byte.TYPE) && !this.instrumentedMethod.getReturnType().represents(Short.TYPE) && !this.instrumentedMethod.getReturnType().represents(Character.TYPE) && !this.instrumentedMethod.getReturnType().represents(Integer.TYPE)) {
               if (this.instrumentedMethod.getReturnType().represents(Long.TYPE)) {
                  var1.visitInsn(9);
                  var1.visitInsn(173);
               } else if (this.instrumentedMethod.getReturnType().represents(Float.TYPE)) {
                  var1.visitInsn(11);
                  var1.visitInsn(174);
               } else if (this.instrumentedMethod.getReturnType().represents(Double.TYPE)) {
                  var1.visitInsn(14);
                  var1.visitInsn(175);
               } else if (this.instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                  var1.visitInsn(177);
               } else {
                  var1.visitInsn(1);
                  var1.visitInsn(176);
               }
            } else {
               var1.visitInsn(3);
               var1.visitInsn(172);
            }

         }

         protected void onUserEnd() {
         }

         protected void onUserPrepare() {
         }

         protected void onUserStart() {
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   public @interface AllArguments {
      boolean includeSelf() default false;

      boolean nullIfEmpty() default false;

      boolean readOnly() default true;

      Assigner.Typing typing() default Assigner.Typing.STATIC;
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class Appender implements ByteCodeAppender {
      private final Advice advice;
      private final ByteCodeAppender delegate;
      private final Implementation.Target implementationTarget;

      protected Appender(Advice var1, Implementation.Target var2, ByteCodeAppender var3) {
         this.advice = var1;
         this.implementationTarget = var2;
         this.delegate = var3;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         EmulatingMethodVisitor var4 = new EmulatingMethodVisitor(var1, this.delegate);
         return var4.resolve(this.advice.doWrap(this.implementationTarget.getInstrumentedType(), var3, var4, var2, 0, 0), var2, var3);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            Advice var2 = this.advice;
            Appender var3 = (Appender)var1;
            if (!var2.equals(var3.advice)) {
               return false;
            } else if (!this.implementationTarget.equals(var3.implementationTarget)) {
               return false;
            } else {
               return this.delegate.equals(var3.delegate);
            }
         }
      }

      public int hashCode() {
         return ((this.getClass().hashCode() * 31 + this.advice.hashCode()) * 31 + this.implementationTarget.hashCode()) * 31 + this.delegate.hashCode();
      }

      protected static class EmulatingMethodVisitor extends MethodVisitor {
         private final ByteCodeAppender delegate;
         private int localVariableLength;
         private int stackSize;

         protected EmulatingMethodVisitor(MethodVisitor var1, ByteCodeAppender var2) {
            super(OpenedClassReader.ASM_API, var1);
            this.delegate = var2;
         }

         protected ByteCodeAppender.Size resolve(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            var1.visitCode();
            ByteCodeAppender.Size var4 = this.delegate.apply(var1, var2, var3);
            var1.visitMaxs(var4.getOperandStackSize(), var4.getLocalVariableSize());
            var1.visitEnd();
            return new ByteCodeAppender.Size(this.stackSize, this.localVariableLength);
         }

         public void visitCode() {
         }

         public void visitEnd() {
         }

         public void visitMaxs(int var1, int var2) {
            this.stackSize = var1;
            this.localVariableLength = var2;
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   public @interface Argument {
      boolean optional() default false;

      boolean readOnly() default true;

      Assigner.Typing typing() default Assigner.Typing.STATIC;

      int value();
   }

   public interface ArgumentHandler {
      int THIS_REFERENCE = 0;

      int argument(int var1);

      int enter();

      int exit();

      int named(String var1);

      int returned();

      int thrown();

      public static enum Factory {
         private static final Factory[] $VALUES;
         COPYING,
         SIMPLE;

         static {
            Factory var1 = new Factory("SIMPLE", 0) {
               protected ForInstrumentedMethod resolve(MethodDescription var1, TypeDefinition var2, TypeDefinition var3, SortedMap<String, TypeDefinition> var4) {
                  return new ForInstrumentedMethod.Default.Simple(var1, var3, var4, var2);
               }
            };
            SIMPLE = var1;
            Factory var0 = new Factory("COPYING", 1) {
               protected ForInstrumentedMethod resolve(MethodDescription var1, TypeDefinition var2, TypeDefinition var3, SortedMap<String, TypeDefinition> var4) {
                  return new ForInstrumentedMethod.Default.Copying(var1, var3, var4, var2);
               }
            };
            COPYING = var0;
            $VALUES = new Factory[]{var1, var0};
         }

         private Factory() {
         }

         // $FF: synthetic method
         Factory(Object var3) {
            this();
         }

         protected abstract ForInstrumentedMethod resolve(MethodDescription var1, TypeDefinition var2, TypeDefinition var3, SortedMap<String, TypeDefinition> var4);
      }

      public interface ForAdvice extends ArgumentHandler {
         int mapped(int var1);

         public abstract static class Default implements ForAdvice {
            protected final MethodDescription adviceMethod;
            protected final TypeDefinition exitType;
            protected final MethodDescription instrumentedMethod;
            protected final SortedMap<String, TypeDefinition> namedTypes;

            protected Default(MethodDescription var1, MethodDescription var2, TypeDefinition var3, SortedMap<String, TypeDefinition> var4) {
               this.instrumentedMethod = var1;
               this.adviceMethod = var2;
               this.exitType = var3;
               this.namedTypes = var4;
            }

            public int argument(int var1) {
               return var1;
            }

            public int enter() {
               return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values());
            }

            public int exit() {
               return this.instrumentedMethod.getStackSize();
            }

            public int named(String var1) {
               return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.headMap(var1).values());
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class ForMethodEnter extends Default {
               protected ForMethodEnter(MethodDescription var1, MethodDescription var2, TypeDefinition var3, SortedMap<String, TypeDefinition> var4) {
                  super(var1, var2, var3, var4);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else {
                     return this.getClass() == var1.getClass();
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode();
               }

               public int mapped(int var1) {
                  return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) - this.adviceMethod.getStackSize() + var1;
               }

               public int returned() {
                  throw new IllegalStateException("Cannot resolve the return value offset during enter advice");
               }

               public int thrown() {
                  throw new IllegalStateException("Cannot resolve the thrown value offset during enter advice");
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class ForMethodExit extends Default {
               private final TypeDefinition enterType;
               private final StackSize throwableSize;

               protected ForMethodExit(MethodDescription var1, MethodDescription var2, TypeDefinition var3, SortedMap<String, TypeDefinition> var4, TypeDefinition var5, StackSize var6) {
                  super(var1, var2, var3, var4);
                  this.enterType = var5;
                  this.throwableSize = var6;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     StackSize var2 = this.throwableSize;
                     ForMethodExit var3 = (ForMethodExit)var1;
                     if (!var2.equals(var3.throwableSize)) {
                        return false;
                     } else {
                        return this.enterType.equals(var3.enterType);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.enterType.hashCode()) * 31 + this.throwableSize.hashCode();
               }

               public int mapped(int var1) {
                  return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize() + this.instrumentedMethod.getReturnType().getStackSize().getSize() + this.throwableSize.getSize() - this.adviceMethod.getStackSize() + var1;
               }

               public int returned() {
                  return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize();
               }

               public int thrown() {
                  return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize() + this.instrumentedMethod.getReturnType().getStackSize().getSize();
               }
            }
         }
      }

      public interface ForInstrumentedMethod extends ArgumentHandler {
         ForAdvice bindEnter(MethodDescription var1);

         ForAdvice bindExit(MethodDescription var1, boolean var2);

         List<TypeDescription> getNamedTypes();

         boolean isCopyingArguments();

         int prepare(MethodVisitor var1);

         public abstract static class Default implements ForInstrumentedMethod {
            protected final TypeDefinition enterType;
            protected final TypeDefinition exitType;
            protected final MethodDescription instrumentedMethod;
            protected final SortedMap<String, TypeDefinition> namedTypes;

            protected Default(MethodDescription var1, TypeDefinition var2, SortedMap<String, TypeDefinition> var3, TypeDefinition var4) {
               this.instrumentedMethod = var1;
               this.namedTypes = var3;
               this.exitType = var2;
               this.enterType = var4;
            }

            public ForAdvice bindEnter(MethodDescription var1) {
               return new ForAdvice.ForMethodEnter(this.instrumentedMethod, var1, this.exitType, this.namedTypes);
            }

            public ForAdvice bindExit(MethodDescription var1, boolean var2) {
               MethodDescription var4 = this.instrumentedMethod;
               TypeDefinition var7 = this.exitType;
               SortedMap var5 = this.namedTypes;
               TypeDefinition var6 = this.enterType;
               StackSize var3;
               if (var2) {
                  var3 = StackSize.ZERO;
               } else {
                  var3 = StackSize.SINGLE;
               }

               return new ForAdvice.ForMethodExit(var4, var1, var7, var5, var6, var3);
            }

            public int enter() {
               return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values());
            }

            public int exit() {
               return this.instrumentedMethod.getStackSize();
            }

            public List<TypeDescription> getNamedTypes() {
               ArrayList var2 = new ArrayList(this.namedTypes.size());
               Iterator var1 = this.namedTypes.values().iterator();

               while(var1.hasNext()) {
                  var2.add(((TypeDefinition)var1.next()).asErasure());
               }

               return var2;
            }

            public int named(String var1) {
               return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.headMap(var1).values());
            }

            public int returned() {
               return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize();
            }

            public int thrown() {
               return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize() + this.instrumentedMethod.getReturnType().getStackSize().getSize();
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class Copying extends Default {
               protected Copying(MethodDescription var1, TypeDefinition var2, SortedMap<String, TypeDefinition> var3, TypeDefinition var4) {
                  super(var1, var2, var3, var4);
               }

               public int argument(int var1) {
                  return this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize() + var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else {
                     return this.getClass() == var1.getClass();
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode();
               }

               public boolean isCopyingArguments() {
                  return true;
               }

               public int prepare(MethodVisitor var1) {
                  StackSize var2;
                  if (!this.instrumentedMethod.isStatic()) {
                     var1.visitVarInsn(25, 0);
                     var1.visitVarInsn(58, this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize());
                     var2 = StackSize.SINGLE;
                  } else {
                     var2 = StackSize.ZERO;
                  }

                  ParameterDescription var4;
                  for(Iterator var3 = this.instrumentedMethod.getParameters().iterator(); var3.hasNext(); var2 = var2.maximum(var4.getType().getStackSize())) {
                     var4 = (ParameterDescription)var3.next();
                     Type var5 = Type.getType(var4.getType().asErasure().getDescriptor());
                     var1.visitVarInsn(var5.getOpcode(21), var4.getOffset());
                     var1.visitVarInsn(var5.getOpcode(54), this.instrumentedMethod.getStackSize() + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize() + var4.getOffset());
                  }

                  return var2.getSize();
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class Simple extends Default {
               protected Simple(MethodDescription var1, TypeDefinition var2, SortedMap<String, TypeDefinition> var3, TypeDefinition var4) {
                  super(var1, var2, var3, var4);
               }

               public int argument(int var1) {
                  if (var1 >= this.instrumentedMethod.getStackSize()) {
                     var1 = var1 + this.exitType.getStackSize().getSize() + StackSize.of(this.namedTypes.values()) + this.enterType.getStackSize().getSize();
                  }

                  return var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else {
                     return this.getClass() == var1.getClass();
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode();
               }

               public boolean isCopyingArguments() {
                  return false;
               }

               public int prepare(MethodVisitor var1) {
                  return 0;
               }
            }
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public abstract static class AssignReturned implements PostProcessor {
      public static final int NO_INDEX = -1;
      protected final ExceptionHandler.Factory exceptionHandlerFactory;
      protected final boolean exit;
      protected final boolean skipOnDefaultValue;
      protected final TypeDescription.Generic type;

      protected AssignReturned(TypeDescription.Generic var1, ExceptionHandler.Factory var2, boolean var3, boolean var4) {
         this.type = var1;
         this.exceptionHandlerFactory = var2;
         this.exit = var3;
         this.skipOnDefaultValue = var4;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            boolean var2 = this.exit;
            AssignReturned var3 = (AssignReturned)var1;
            if (var2 != var3.exit) {
               return false;
            } else if (this.skipOnDefaultValue != var3.skipOnDefaultValue) {
               return false;
            } else if (!this.type.equals(var3.type)) {
               return false;
            } else {
               return this.exceptionHandlerFactory.equals(var3.exceptionHandlerFactory);
            }
         }
      }

      protected abstract Collection<Handler> getHandlers();

      protected abstract TypeDescription.Generic getType();

      public int hashCode() {
         return (((this.getClass().hashCode() * 31 + this.type.hashCode()) * 31 + this.exceptionHandlerFactory.hashCode()) * 31 + this.exit) * 31 + this.skipOnDefaultValue;
      }

      public StackManipulation resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, StackMapFrameHandler.ForPostProcessor var5, StackManipulation var6) {
         ArrayList var8 = new ArrayList(this.getHandlers().size());

         int var7;
         Handler var9;
         TypeDescription.Generic var10;
         for(Iterator var11 = this.getHandlers().iterator(); var11.hasNext(); var8.add(var9.resolve(var1, var2, var3, var4, var10, this.toLoadInstruction(var9, var7)))) {
            var9 = (Handler)var11.next();
            var10 = this.getType();
            if (this.exit) {
               var7 = var4.exit();
            } else {
               var7 = var4.enter();
            }
         }

         StackManipulation var13 = this.exceptionHandlerFactory.wrap(new StackManipulation.Compound(var8), var6, var5);
         StackManipulation var12 = var13;
         if (this.skipOnDefaultValue) {
            if (this.exit) {
               var7 = var4.exit();
            } else {
               var7 = var4.enter();
            }

            var12 = Advice.AssignReturned.DefaultValueSkip.of(var13, var5, var7, this.type);
         }

         return var12;
      }

      protected abstract StackManipulation toLoadInstruction(Handler var1, int var2);

      @Documented
      @Retention(RetentionPolicy.RUNTIME)
      @java.lang.annotation.Target({ElementType.METHOD})
      public @interface AsScalar {
         boolean skipOnDefaultValue() default true;
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class DefaultValueSkip implements StackManipulation {
         private final Dispatcher dispatcher;
         private final int offset;
         private final StackManipulation stackManipulation;
         private final StackMapFrameHandler.ForPostProcessor stackMapFrameHandler;

         protected DefaultValueSkip(StackManipulation var1, StackMapFrameHandler.ForPostProcessor var2, int var3, Dispatcher var4) {
            this.stackManipulation = var1;
            this.stackMapFrameHandler = var2;
            this.offset = var3;
            this.dispatcher = var4;
         }

         protected static StackManipulation of(StackManipulation var0, StackMapFrameHandler.ForPostProcessor var1, int var2, TypeDefinition var3) {
            Dispatcher var5;
            if (var3.isPrimitive()) {
               if (!var3.represents(Boolean.TYPE) && !var3.represents(Byte.TYPE) && !var3.represents(Short.TYPE) && !var3.represents(Character.TYPE) && !var3.represents(Integer.TYPE)) {
                  if (var3.represents(Long.TYPE)) {
                     var5 = Advice.AssignReturned.DefaultValueSkip.Dispatcher.LONG;
                  } else if (var3.represents(Float.TYPE)) {
                     var5 = Advice.AssignReturned.DefaultValueSkip.Dispatcher.FLOAT;
                  } else {
                     if (!var3.represents(Double.TYPE)) {
                        StringBuilder var4 = new StringBuilder();
                        var4.append("Cannot apply skip for ");
                        var4.append(var3);
                        throw new IllegalArgumentException(var4.toString());
                     }

                     var5 = Advice.AssignReturned.DefaultValueSkip.Dispatcher.DOUBLE;
                  }
               } else {
                  var5 = Advice.AssignReturned.DefaultValueSkip.Dispatcher.INTEGER;
               }
            } else {
               var5 = Advice.AssignReturned.DefaultValueSkip.Dispatcher.REFERENCE;
            }

            return new DefaultValueSkip(var0, var1, var2, var5);
         }

         public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
            Label var3 = new Label();
            StackManipulation.Size var4 = this.dispatcher.apply(var1, this.offset, var3).aggregate(this.stackManipulation.apply(var1, var2));
            var1.visitLabel(var3);
            this.stackMapFrameHandler.injectIntermediateFrame(var1, Collections.emptyList());
            var1.visitInsn(0);
            return var4;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               int var2 = this.offset;
               DefaultValueSkip var3 = (DefaultValueSkip)var1;
               if (var2 != var3.offset) {
                  return false;
               } else if (!this.dispatcher.equals(var3.dispatcher)) {
                  return false;
               } else if (!this.stackManipulation.equals(var3.stackManipulation)) {
                  return false;
               } else {
                  return this.stackMapFrameHandler.equals(var3.stackMapFrameHandler);
               }
            }
         }

         public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.stackMapFrameHandler.hashCode()) * 31 + this.offset) * 31 + this.dispatcher.hashCode();
         }

         public boolean isValid() {
            return this.stackManipulation.isValid();
         }

         protected static enum Dispatcher {
            private static final Dispatcher[] $VALUES;
            DOUBLE,
            FLOAT,
            INTEGER,
            LONG,
            REFERENCE;

            static {
               Dispatcher var3 = new Dispatcher("INTEGER", 0) {
                  protected StackManipulation.Size apply(MethodVisitor var1, int var2, Label var3) {
                     var1.visitVarInsn(21, var2);
                     var1.visitJumpInsn(153, var3);
                     return new StackManipulation.Size(0, 1);
                  }
               };
               INTEGER = var3;
               Dispatcher var1 = new Dispatcher("LONG", 1) {
                  protected StackManipulation.Size apply(MethodVisitor var1, int var2, Label var3) {
                     var1.visitVarInsn(22, var2);
                     var1.visitInsn(9);
                     var1.visitInsn(148);
                     var1.visitJumpInsn(153, var3);
                     return new StackManipulation.Size(0, 4);
                  }
               };
               LONG = var1;
               Dispatcher var4 = new Dispatcher("FLOAT", 2) {
                  protected StackManipulation.Size apply(MethodVisitor var1, int var2, Label var3) {
                     var1.visitVarInsn(23, var2);
                     var1.visitInsn(11);
                     var1.visitInsn(149);
                     var1.visitJumpInsn(153, var3);
                     return new StackManipulation.Size(0, 2);
                  }
               };
               FLOAT = var4;
               Dispatcher var2 = new Dispatcher("DOUBLE", 3) {
                  protected StackManipulation.Size apply(MethodVisitor var1, int var2, Label var3) {
                     var1.visitVarInsn(24, var2);
                     var1.visitInsn(14);
                     var1.visitInsn(151);
                     var1.visitJumpInsn(153, var3);
                     return new StackManipulation.Size(0, 4);
                  }
               };
               DOUBLE = var2;
               Dispatcher var0 = new Dispatcher("REFERENCE", 4) {
                  protected StackManipulation.Size apply(MethodVisitor var1, int var2, Label var3) {
                     var1.visitVarInsn(25, var2);
                     var1.visitJumpInsn(198, var3);
                     return new StackManipulation.Size(0, 2);
                  }
               };
               REFERENCE = var0;
               $VALUES = new Dispatcher[]{var3, var1, var4, var2, var0};
            }

            private Dispatcher() {
            }

            // $FF: synthetic method
            Dispatcher(Object var3) {
               this();
            }

            protected abstract StackManipulation.Size apply(MethodVisitor var1, int var2, Label var3);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class ExceptionHandler implements StackManipulation {
         private final StackManipulation exceptionHandler;
         private final TypeDescription exceptionType;
         private final StackManipulation stackManipulation;
         private final StackMapFrameHandler.ForPostProcessor stackMapFrameHandler;

         protected ExceptionHandler(StackManipulation var1, StackManipulation var2, TypeDescription var3, StackMapFrameHandler.ForPostProcessor var4) {
            this.stackManipulation = var1;
            this.exceptionHandler = var2;
            this.exceptionType = var3;
            this.stackMapFrameHandler = var4;
         }

         public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
            Label var5 = new Label();
            Label var4 = new Label();
            Label var3 = new Label();
            var1.visitTryCatchBlock(var5, var4, var4, this.exceptionType.getInternalName());
            var1.visitLabel(var5);
            StackManipulation.Size var6 = this.stackManipulation.apply(var1, var2);
            var1.visitJumpInsn(167, var3);
            var1.visitLabel(var4);
            this.stackMapFrameHandler.injectIntermediateFrame(var1, Collections.singletonList(this.exceptionType));
            StackManipulation.Size var7 = this.exceptionHandler.apply(var1, var2).aggregate(var6);
            var1.visitLabel(var3);
            this.stackMapFrameHandler.injectIntermediateFrame(var1, Collections.emptyList());
            return var7;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               StackManipulation var2 = this.stackManipulation;
               ExceptionHandler var3 = (ExceptionHandler)var1;
               if (!var2.equals(var3.stackManipulation)) {
                  return false;
               } else if (!this.exceptionHandler.equals(var3.exceptionHandler)) {
                  return false;
               } else if (!this.exceptionType.equals(var3.exceptionType)) {
                  return false;
               } else {
                  return this.stackMapFrameHandler.equals(var3.stackMapFrameHandler);
               }
            }
         }

         public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.exceptionHandler.hashCode()) * 31 + this.exceptionType.hashCode()) * 31 + this.stackMapFrameHandler.hashCode();
         }

         public boolean isValid() {
            boolean var1;
            if (this.stackManipulation.isValid() && this.exceptionHandler.isValid()) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public interface Factory {
            StackManipulation wrap(StackManipulation var1, StackManipulation var2, StackMapFrameHandler.ForPostProcessor var3);

            @HashCodeAndEqualsPlugin.Enhance
            public static class Enabled implements Factory {
               private final TypeDescription exceptionType;

               protected Enabled(TypeDescription var1) {
                  this.exceptionType = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.exceptionType.equals(((Enabled)var1).exceptionType);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.exceptionType.hashCode();
               }

               public StackManipulation wrap(StackManipulation var1, StackManipulation var2, StackMapFrameHandler.ForPostProcessor var3) {
                  return new ExceptionHandler(var1, var2, this.exceptionType, var3);
               }
            }

            public static enum NoOp implements Factory {
               private static final NoOp[] $VALUES;
               INSTANCE;

               static {
                  NoOp var0 = new NoOp("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new NoOp[]{var0};
               }

               public StackManipulation wrap(StackManipulation var1, StackManipulation var2, StackMapFrameHandler.ForPostProcessor var3) {
                  return var1;
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Factory implements PostProcessor.Factory {
         private static final MethodDescription.InDefinedShape SKIP_ON_DEFAULT_VALUE = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(AsScalar.class).getDeclaredMethods().filter(ElementMatchers.named("skipOnDefaultValue"))).getOnly();
         private final ExceptionHandler.Factory exceptionHandlerFactory;
         private final List<? extends Handler.Factory<?>> factories;

         public Factory() {
            this(Arrays.asList(Advice.AssignReturned.ToArguments.Handler.Factory.INSTANCE, Advice.AssignReturned.ToAllArguments.Handler.Factory.INSTANCE, Advice.AssignReturned.ToThis.Handler.Factory.INSTANCE, Advice.AssignReturned.ToFields.Handler.Factory.INSTANCE, Advice.AssignReturned.ToReturned.Handler.Factory.INSTANCE, Advice.AssignReturned.ToThrown.Handler.Factory.INSTANCE), Advice.AssignReturned.ExceptionHandler.Factory.NoOp.INSTANCE);
         }

         protected Factory(List<? extends Handler.Factory<?>> var1, ExceptionHandler.Factory var2) {
            this.factories = var1;
            this.exceptionHandlerFactory = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               List var2 = this.factories;
               Factory var3 = (Factory)var1;
               if (!var2.equals(var3.factories)) {
                  return false;
               } else {
                  return this.exceptionHandlerFactory.equals(var3.exceptionHandlerFactory);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.factories.hashCode()) * 31 + this.exceptionHandlerFactory.hashCode();
         }

         public PostProcessor make(MethodDescription.InDefinedShape var1, boolean var2) {
            if (var1.getReturnType().represents(Void.TYPE)) {
               return Advice.PostProcessor.NoOp.INSTANCE;
            } else {
               HashMap var5 = new HashMap();
               Iterator var7 = this.factories.iterator();

               StringBuilder var10;
               while(var7.hasNext()) {
                  Handler.Factory var6 = (Handler.Factory)var7.next();
                  if (var5.put(var6.getAnnotationType().getName(), var6) != null) {
                     var10 = new StringBuilder();
                     var10.append("Duplicate registration of handler for ");
                     var10.append(var6.getAnnotationType());
                     throw new IllegalStateException(var10.toString());
                  }
               }

               LinkedHashMap var9 = new LinkedHashMap();
               boolean var3 = false;
               Iterator var8 = var1.getDeclaredAnnotations().iterator();
               boolean var4 = true;

               while(var8.hasNext()) {
                  AnnotationDescription var12 = (AnnotationDescription)var8.next();
                  if (var12.getAnnotationType().represents(AsScalar.class)) {
                     var4 = (Boolean)var12.getValue(SKIP_ON_DEFAULT_VALUE).resolve(Boolean.class);
                     var3 = true;
                  } else {
                     Handler.Factory var13 = (Handler.Factory)var5.get(var12.getAnnotationType().getName());
                     if (var13 != null && var9.put(var13.getAnnotationType(), var13.make(var1, var2, var12.prepare(var13.getAnnotationType()))) != null) {
                        var10 = new StringBuilder();
                        var10.append("Duplicate handler registration for ");
                        var10.append(var12.getAnnotationType());
                        throw new IllegalStateException(var10.toString());
                     }
                  }
               }

               if (var9.isEmpty()) {
                  return Advice.PostProcessor.NoOp.INSTANCE;
               } else {
                  Object var11;
                  if (!var3 && var1.getReturnType().isArray()) {
                     var11 = new ForArray(var1.getReturnType(), this.exceptionHandlerFactory, var2, var9.values());
                  } else {
                     var11 = new ForScalar(var1.getReturnType(), this.exceptionHandlerFactory, var2, var4, var9.values());
                  }

                  return (PostProcessor)var11;
               }
            }
         }

         public Factory with(Class<? extends Annotation> var1, List<Handler> var2) {
            return this.with(new Handler.Factory.Simple(var1, var2));
         }

         public Factory with(Class<? extends Annotation> var1, Handler... var2) {
            return this.with(var1, Arrays.asList(var2));
         }

         public Factory with(Handler.Factory<?> var1) {
            return new Factory(CompoundList.of((List)this.factories, (Object)var1), this.exceptionHandlerFactory);
         }

         public PostProcessor.Factory withSuppressed(Class<? extends Throwable> var1) {
            return this.withSuppressed(TypeDescription.ForLoadedType.of(var1));
         }

         public PostProcessor.Factory withSuppressed(TypeDescription var1) {
            if (var1.isAssignableTo(Throwable.class)) {
               return new Factory(this.factories, new ExceptionHandler.Factory.Enabled(var1));
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append(var1);
               var2.append(" is not a throwable type");
               throw new IllegalArgumentException(var2.toString());
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class ForArray extends AssignReturned {
         private final Map<Handler, Integer> handlers = new LinkedHashMap();

         protected ForArray(TypeDescription.Generic var1, ExceptionHandler.Factory var2, boolean var3, Collection<List<Handler>> var4) {
            super(var1, var2, var3, true);
            Iterator var9 = var4.iterator();

            while(var9.hasNext()) {
               Iterator var7 = ((List)var9.next()).iterator();

               while(var7.hasNext()) {
                  Handler var6 = (Handler)var7.next();
                  int var5 = var6.getIndex();
                  if (var5 <= -1) {
                     StringBuilder var8 = new StringBuilder();
                     var8.append("Handler on array requires positive index for ");
                     var8.append(var6);
                     throw new IllegalStateException(var8.toString());
                  }

                  this.handlers.put(var6, var5);
               }
            }

         }

         public boolean equals(@MaybeNull Object var1) {
            if (!super.equals(var1)) {
               return false;
            } else if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.handlers.equals(((ForArray)var1).handlers);
            }
         }

         protected Collection<Handler> getHandlers() {
            return this.handlers.keySet();
         }

         protected TypeDescription.Generic getType() {
            return this.type.getComponentType();
         }

         public int hashCode() {
            return super.hashCode() * 31 + this.handlers.hashCode();
         }

         protected StackManipulation toLoadInstruction(Handler var1, int var2) {
            return new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.REFERENCE.loadFrom(var2), IntegerConstant.forValue((Integer)this.handlers.get(var1)), ArrayAccess.of(this.type.getComponentType()).load()});
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class ForScalar extends AssignReturned {
         private final List<Handler> handlers = new ArrayList();

         protected ForScalar(TypeDescription.Generic var1, ExceptionHandler.Factory var2, boolean var3, boolean var4, Collection<List<Handler>> var5) {
            super(var1, var2, var3, var4);
            Iterator var7 = var5.iterator();

            while(var7.hasNext()) {
               Iterator var9 = ((List)var7.next()).iterator();

               while(var9.hasNext()) {
                  Handler var6 = (Handler)var9.next();
                  if (var6.getIndex() > -1) {
                     StringBuilder var8 = new StringBuilder();
                     var8.append("Handler on array requires negative index for ");
                     var8.append(var6);
                     throw new IllegalStateException(var8.toString());
                  }

                  this.handlers.add(var6);
               }
            }

         }

         public boolean equals(@MaybeNull Object var1) {
            if (!super.equals(var1)) {
               return false;
            } else if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.handlers.equals(((ForScalar)var1).handlers);
            }
         }

         protected Collection<Handler> getHandlers() {
            return this.handlers;
         }

         protected TypeDescription.Generic getType() {
            return this.type;
         }

         public int hashCode() {
            return super.hashCode() * 31 + this.handlers.hashCode();
         }

         protected StackManipulation toLoadInstruction(Handler var1, int var2) {
            return MethodVariableAccess.of(this.type).loadFrom(var2);
         }
      }

      public interface Handler {
         int getIndex();

         StackManipulation resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, TypeDescription.Generic var5, StackManipulation var6);

         public interface Factory<T extends Annotation> {
            Class<T> getAnnotationType();

            List<Handler> make(MethodDescription.InDefinedShape var1, boolean var2, AnnotationDescription.Loadable<? extends T> var3);

            @HashCodeAndEqualsPlugin.Enhance
            public static class Simple<S extends Annotation> implements Factory<S> {
               private final List<Handler> handlers;
               private final Class<S> type;

               public Simple(Class<S> var1, List<Handler> var2) {
                  this.type = var1;
                  this.handlers = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     Class var2 = this.type;
                     Simple var3 = (Simple)var1;
                     if (!var2.equals(var3.type)) {
                        return false;
                     } else {
                        return this.handlers.equals(var3.handlers);
                     }
                  }
               }

               public Class<S> getAnnotationType() {
                  return this.type;
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.type.hashCode()) * 31 + this.handlers.hashCode();
               }

               public List<Handler> make(MethodDescription.InDefinedShape var1, boolean var2, AnnotationDescription.Loadable<? extends S> var3) {
                  return this.handlers;
               }
            }
         }
      }

      @Documented
      @Retention(RetentionPolicy.RUNTIME)
      @java.lang.annotation.Target({ElementType.METHOD})
      public @interface ToAllArguments {
         int index() default -1;

         Assigner.Typing typing() default Assigner.Typing.STATIC;

         @HashCodeAndEqualsPlugin.Enhance
         public static class Handler implements Handler {
            private final int index;
            private final Assigner.Typing typing;

            protected Handler(int var1, Assigner.Typing var2) {
               this.index = var1;
               this.typing = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  int var2 = this.index;
                  Handler var3 = (Handler)var1;
                  if (var2 != var3.index) {
                     return false;
                  } else {
                     return this.typing.equals(var3.typing);
                  }
               }
            }

            public int getIndex() {
               return this.index;
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.index) * 31 + this.typing.hashCode();
            }

            public StackManipulation resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, TypeDescription.Generic var5, StackManipulation var6) {
               ArrayList var8 = new ArrayList(var2.getParameters().size());
               TypeDescription.Generic var9 = var5;
               Object var7 = var6;
               if (!var5.isArray()) {
                  StackManipulation var15 = var3.assign(var5, TypeDefinition.Sort.describe(Object[].class), this.typing);
                  if (!var15.isValid()) {
                     StringBuilder var11 = new StringBuilder();
                     var11.append("Cannot assign ");
                     var11.append(var5);
                     var11.append(" to ");
                     var11.append(Object[].class);
                     throw new IllegalStateException(var11.toString());
                  }

                  var9 = TypeDefinition.Sort.describe(Object[].class);
                  var7 = new StackManipulation.Compound(new StackManipulation[]{var6, var15});
               }

               Iterator var14 = var2.getParameters().iterator();

               while(var14.hasNext()) {
                  ParameterDescription var10 = (ParameterDescription)var14.next();
                  StackManipulation var13 = var3.assign(var9.getComponentType(), var10.getType(), this.typing);
                  if (!var13.isValid()) {
                     StringBuilder var12 = new StringBuilder();
                     var12.append("Cannot assign ");
                     var12.append(var9.getComponentType());
                     var12.append(" to ");
                     var12.append(var10);
                     throw new IllegalStateException(var12.toString());
                  }

                  var8.add(new StackManipulation.Compound(new StackManipulation[]{var13, MethodVariableAccess.of(var10.getType()).storeAt(var4.argument(var10.getOffset()))}));
               }

               return new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var7, ArrayAccess.of(var9.getComponentType()).forEach(var8), Removal.SINGLE});
            }

            public static enum Factory implements Handler.Factory<ToAllArguments> {
               private static final Factory[] $VALUES;
               INSTANCE;

               private static final MethodDescription.InDefinedShape TO_ALL_ARGUMENTS_INDEX;
               private static final MethodDescription.InDefinedShape TO_ALL_ARGUMENTS_TYPING;

               static {
                  Factory var0 = new Factory("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new Factory[]{var0};
                  MethodList var1 = TypeDescription.ForLoadedType.of(ToAllArguments.class).getDeclaredMethods();
                  TO_ALL_ARGUMENTS_INDEX = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("index"))).getOnly();
                  TO_ALL_ARGUMENTS_TYPING = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("typing"))).getOnly();
               }

               public Class<ToAllArguments> getAnnotationType() {
                  return ToAllArguments.class;
               }

               public List<Handler> make(MethodDescription.InDefinedShape var1, boolean var2, AnnotationDescription.Loadable<? extends ToAllArguments> var3) {
                  return Collections.singletonList(new Handler((Integer)var3.getValue(TO_ALL_ARGUMENTS_INDEX).resolve(Integer.class), (Assigner.Typing)((EnumerationDescription)var3.getValue(TO_ALL_ARGUMENTS_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class)));
               }
            }
         }
      }

      @Documented
      @Retention(RetentionPolicy.RUNTIME)
      @java.lang.annotation.Target({ElementType.METHOD})
      public @interface ToArguments {
         ToArgument[] value();

         @HashCodeAndEqualsPlugin.Enhance
         public static class Handler implements Handler {
            private final int index;
            private final Assigner.Typing typing;
            private final int value;

            protected Handler(int var1, int var2, Assigner.Typing var3) {
               this.value = var1;
               this.index = var2;
               this.typing = var3;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  int var2 = this.value;
                  Handler var3 = (Handler)var1;
                  if (var2 != var3.value) {
                     return false;
                  } else if (this.index != var3.index) {
                     return false;
                  } else {
                     return this.typing.equals(var3.typing);
                  }
               }
            }

            public int getIndex() {
               return this.index;
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.value) * 31 + this.index) * 31 + this.typing.hashCode();
            }

            public StackManipulation resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, TypeDescription.Generic var5, StackManipulation var6) {
               StringBuilder var7;
               if (var2.getParameters().size() >= this.value) {
                  StackManipulation var8 = var3.assign(var5, ((ParameterDescription)var2.getParameters().get(this.value)).getType(), this.typing);
                  if (var8.isValid()) {
                     return new StackManipulation.Compound(new StackManipulation[]{var6, var8, MethodVariableAccess.of(((ParameterDescription)var2.getParameters().get(this.value)).getType()).storeAt(var4.argument(((ParameterDescription)var2.getParameters().get(this.value)).getOffset()))});
                  } else {
                     var7 = new StringBuilder();
                     var7.append("Cannot assign ");
                     var7.append(var5);
                     var7.append(" to ");
                     var7.append(((ParameterDescription)var2.getParameters().get(this.value)).getType());
                     throw new IllegalStateException(var7.toString());
                  }
               } else {
                  var7 = new StringBuilder();
                  var7.append(var2);
                  var7.append(" declares less then ");
                  var7.append(this.value);
                  var7.append(" parameters");
                  throw new IllegalStateException(var7.toString());
               }
            }

            public static enum Factory implements Handler.Factory<ToArguments> {
               private static final Factory[] $VALUES;
               INSTANCE;

               private static final MethodDescription.InDefinedShape TO_ARGUMENTS_VALUE;
               private static final MethodDescription.InDefinedShape TO_ARGUMENT_INDEX;
               private static final MethodDescription.InDefinedShape TO_ARGUMENT_TYPING;
               private static final MethodDescription.InDefinedShape TO_ARGUMENT_VALUE;

               static {
                  Factory var0 = new Factory("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new Factory[]{var0};
                  TO_ARGUMENTS_VALUE = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(ToArguments.class).getDeclaredMethods().filter(ElementMatchers.named("value"))).getOnly();
                  MethodList var1 = TypeDescription.ForLoadedType.of(ToArgument.class).getDeclaredMethods();
                  TO_ARGUMENT_VALUE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("value"))).getOnly();
                  TO_ARGUMENT_INDEX = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("index"))).getOnly();
                  TO_ARGUMENT_TYPING = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("typing"))).getOnly();
               }

               public Class<ToArguments> getAnnotationType() {
                  return ToArguments.class;
               }

               public List<Handler> make(MethodDescription.InDefinedShape var1, boolean var2, AnnotationDescription.Loadable<? extends ToArguments> var3) {
                  ArrayList var7 = new ArrayList();
                  AnnotationDescription[] var9 = (AnnotationDescription[])var3.getValue(TO_ARGUMENTS_VALUE).resolve(AnnotationDescription[].class);
                  int var5 = var9.length;

                  for(int var4 = 0; var4 < var5; ++var4) {
                     AnnotationDescription var8 = var9[var4];
                     int var6 = (Integer)var8.getValue(TO_ARGUMENT_VALUE).resolve(Integer.class);
                     if (var6 < 0) {
                        StringBuilder var10 = new StringBuilder();
                        var10.append("An argument cannot have a negative index for ");
                        var10.append(var1);
                        throw new IllegalStateException(var10.toString());
                     }

                     var7.add(new Handler(var6, (Integer)var8.getValue(TO_ARGUMENT_INDEX).resolve(Integer.class), (Assigner.Typing)((EnumerationDescription)var8.getValue(TO_ARGUMENT_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class)));
                  }

                  return var7;
               }
            }
         }

         @Repeatable(ToArguments.class)
         @java.lang.annotation.Target({})
         @RepeatedAnnotationPlugin.Enhance(ToArguments.class)
         public @interface ToArgument {
            int index() default -1;

            Assigner.Typing typing() default Assigner.Typing.STATIC;

            int value();
         }
      }

      @Documented
      @Retention(RetentionPolicy.RUNTIME)
      @java.lang.annotation.Target({ElementType.METHOD})
      public @interface ToFields {
         ToField[] value();

         @HashCodeAndEqualsPlugin.Enhance
         public static class Handler implements Handler {
            private final TypeDescription declaringType;
            private final int index;
            private final String name;
            private final Assigner.Typing typing;

            protected Handler(int var1, String var2, TypeDescription var3, Assigner.Typing var4) {
               this.index = var1;
               this.name = var2;
               this.declaringType = var3;
               this.typing = var4;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  int var2 = this.index;
                  Handler var3 = (Handler)var1;
                  if (var2 != var3.index) {
                     return false;
                  } else if (!this.typing.equals(var3.typing)) {
                     return false;
                  } else if (!this.name.equals(var3.name)) {
                     return false;
                  } else {
                     return this.declaringType.equals(var3.declaringType);
                  }
               }
            }

            public int getIndex() {
               return this.index;
            }

            public int hashCode() {
               return (((this.getClass().hashCode() * 31 + this.index) * 31 + this.name.hashCode()) * 31 + this.declaringType.hashCode()) * 31 + this.typing.hashCode();
            }

            public StackManipulation resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, TypeDescription.Generic var5, StackManipulation var6) {
               Object var11;
               if (this.declaringType.represents(Void.TYPE)) {
                  var11 = new FieldLocator.ForClassHierarchy(var1);
               } else {
                  var11 = new FieldLocator.ForExactType(this.declaringType);
               }

               FieldLocator.Resolution var12;
               if (this.name.equals("")) {
                  var12 = FieldLocator.Resolution.Simple.ofBeanAccessor((FieldLocator)var11, var2);
               } else {
                  var12 = ((FieldLocator)var11).locate(this.name);
               }

               StringBuilder var9;
               if (var12.isResolved()) {
                  if (var12.getField().isVisibleTo(var1)) {
                     Object var7;
                     StringBuilder var8;
                     if (var12.getField().isStatic()) {
                        var7 = StackManipulation.Trivial.INSTANCE;
                     } else {
                        if (var2.isStatic()) {
                           var8 = new StringBuilder();
                           var8.append("Cannot access member field ");
                           var8.append(var12.getField());
                           var8.append(" from static ");
                           var8.append(var2);
                           throw new IllegalStateException(var8.toString());
                        }

                        if (!var1.isAssignableTo(var12.getField().getDeclaringType().asErasure())) {
                           var9 = new StringBuilder();
                           var9.append(var1);
                           var9.append(" does not define ");
                           var9.append(var12.getField());
                           throw new IllegalStateException(var9.toString());
                        }

                        var7 = MethodVariableAccess.loadThis();
                     }

                     StackManipulation var10 = var3.assign(var5, var12.getField().getType(), this.typing);
                     if (var10.isValid()) {
                        return new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var7, var6, var10, FieldAccess.forField(var12.getField()).write()});
                     } else {
                        var8 = new StringBuilder();
                        var8.append("Cannot assign ");
                        var8.append(var5);
                        var8.append(" to ");
                        var8.append(var12.getField());
                        throw new IllegalStateException(var8.toString());
                     }
                  } else {
                     var9 = new StringBuilder();
                     var9.append(var12.getField());
                     var9.append(" is not visible to ");
                     var9.append(var1);
                     throw new IllegalStateException(var9.toString());
                  }
               } else {
                  var9 = new StringBuilder();
                  var9.append("Cannot resolve field ");
                  var9.append(this.name);
                  var9.append(" for ");
                  var9.append(var1);
                  throw new IllegalStateException(var9.toString());
               }
            }

            public static enum Factory implements Handler.Factory<ToFields> {
               private static final Factory[] $VALUES;
               INSTANCE;

               private static final MethodDescription.InDefinedShape TO_FIELDS_VALUE;
               private static final MethodDescription.InDefinedShape TO_FIELD_DECLARING_TYPE;
               private static final MethodDescription.InDefinedShape TO_FIELD_INDEX;
               private static final MethodDescription.InDefinedShape TO_FIELD_TYPING;
               private static final MethodDescription.InDefinedShape TO_FIELD_VALUE;

               static {
                  Factory var0 = new Factory("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new Factory[]{var0};
                  TO_FIELDS_VALUE = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(ToFields.class).getDeclaredMethods().filter(ElementMatchers.named("value"))).getOnly();
                  MethodList var1 = TypeDescription.ForLoadedType.of(ToField.class).getDeclaredMethods();
                  TO_FIELD_VALUE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("value"))).getOnly();
                  TO_FIELD_INDEX = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("index"))).getOnly();
                  TO_FIELD_DECLARING_TYPE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("declaringType"))).getOnly();
                  TO_FIELD_TYPING = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("typing"))).getOnly();
               }

               public Class<ToFields> getAnnotationType() {
                  return ToFields.class;
               }

               public List<Handler> make(MethodDescription.InDefinedShape var1, boolean var2, AnnotationDescription.Loadable<? extends ToFields> var3) {
                  ArrayList var7 = new ArrayList();
                  AnnotationDescription[] var6 = (AnnotationDescription[])var3.getValue(TO_FIELDS_VALUE).resolve(AnnotationDescription[].class);
                  int var5 = var6.length;

                  for(int var4 = 0; var4 < var5; ++var4) {
                     AnnotationDescription var8 = var6[var4];
                     var7.add(new Handler((Integer)var8.getValue(TO_FIELD_INDEX).resolve(Integer.class), (String)var8.getValue(TO_FIELD_VALUE).resolve(String.class), (TypeDescription)var8.getValue(TO_FIELD_DECLARING_TYPE).resolve(TypeDescription.class), (Assigner.Typing)((EnumerationDescription)var8.getValue(TO_FIELD_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class)));
                  }

                  return var7;
               }
            }
         }

         @Repeatable(ToFields.class)
         @java.lang.annotation.Target({})
         @RepeatedAnnotationPlugin.Enhance(ToFields.class)
         public @interface ToField {
            Class<?> declaringType() default void.class;

            int index() default -1;

            Assigner.Typing typing() default Assigner.Typing.STATIC;

            String value() default "";
         }
      }

      @Documented
      @Retention(RetentionPolicy.RUNTIME)
      @java.lang.annotation.Target({ElementType.METHOD})
      public @interface ToReturned {
         int index() default -1;

         Assigner.Typing typing() default Assigner.Typing.STATIC;

         @HashCodeAndEqualsPlugin.Enhance
         public static class Handler implements Handler {
            private final int index;
            private final Assigner.Typing typing;

            protected Handler(int var1, Assigner.Typing var2) {
               this.index = var1;
               this.typing = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  int var2 = this.index;
                  Handler var3 = (Handler)var1;
                  if (var2 != var3.index) {
                     return false;
                  } else {
                     return this.typing.equals(var3.typing);
                  }
               }
            }

            public int getIndex() {
               return this.index;
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.index) * 31 + this.typing.hashCode();
            }

            public StackManipulation resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, TypeDescription.Generic var5, StackManipulation var6) {
               if (var2.getReturnType().represents(Void.TYPE)) {
                  return StackManipulation.Trivial.INSTANCE;
               } else {
                  StackManipulation var7 = var3.assign(var5, var2.getReturnType(), this.typing);
                  if (var7.isValid()) {
                     return new StackManipulation.Compound(new StackManipulation[]{var6, var7, MethodVariableAccess.of(var2.getReturnType()).storeAt(var4.returned())});
                  } else {
                     StringBuilder var8 = new StringBuilder();
                     var8.append("Cannot assign ");
                     var8.append(var5);
                     var8.append(" to ");
                     var8.append(var2.getReturnType());
                     throw new IllegalStateException(var8.toString());
                  }
               }
            }

            public static enum Factory implements Handler.Factory<ToReturned> {
               private static final Factory[] $VALUES;
               INSTANCE;

               private static final MethodDescription.InDefinedShape TO_RETURNED_INDEX;
               private static final MethodDescription.InDefinedShape TO_RETURNED_TYPING;

               static {
                  Factory var0 = new Factory("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new Factory[]{var0};
                  MethodList var1 = TypeDescription.ForLoadedType.of(ToReturned.class).getDeclaredMethods();
                  TO_RETURNED_INDEX = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("index"))).getOnly();
                  TO_RETURNED_TYPING = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("typing"))).getOnly();
               }

               public Class<ToReturned> getAnnotationType() {
                  return ToReturned.class;
               }

               public List<Handler> make(MethodDescription.InDefinedShape var1, boolean var2, AnnotationDescription.Loadable<? extends ToReturned> var3) {
                  if (var2) {
                     return Collections.singletonList(new Handler((Integer)var3.getValue(TO_RETURNED_INDEX).resolve(Integer.class), (Assigner.Typing)((EnumerationDescription)var3.getValue(TO_RETURNED_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class)));
                  } else {
                     StringBuilder var4 = new StringBuilder();
                     var4.append("Cannot write returned value from enter advice ");
                     var4.append(var1);
                     throw new IllegalStateException(var4.toString());
                  }
               }
            }
         }
      }

      @Documented
      @Retention(RetentionPolicy.RUNTIME)
      @java.lang.annotation.Target({ElementType.METHOD})
      public @interface ToThis {
         int index() default -1;

         Assigner.Typing typing() default Assigner.Typing.STATIC;

         @HashCodeAndEqualsPlugin.Enhance
         public static class Handler implements Handler {
            private final boolean exit;
            private final int index;
            private final Assigner.Typing typing;

            protected Handler(int var1, Assigner.Typing var2, boolean var3) {
               this.index = var1;
               this.typing = var2;
               this.exit = var3;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  int var2 = this.index;
                  Handler var3 = (Handler)var1;
                  if (var2 != var3.index) {
                     return false;
                  } else if (this.exit != var3.exit) {
                     return false;
                  } else {
                     return this.typing.equals(var3.typing);
                  }
               }
            }

            public int getIndex() {
               return this.index;
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.index) * 31 + this.typing.hashCode()) * 31 + this.exit;
            }

            public StackManipulation resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, TypeDescription.Generic var5, StackManipulation var6) {
               StringBuilder var7;
               if (!var2.isStatic()) {
                  if (!this.exit && var2.isConstructor()) {
                     var7 = new StringBuilder();
                     var7.append("Cannot assign this reference in constructor prior to initialization for ");
                     var7.append(var2);
                     throw new IllegalStateException(var7.toString());
                  } else {
                     StackManipulation var8 = var3.assign(var5, var1.asGenericType(), this.typing);
                     if (var8.isValid()) {
                        return new StackManipulation.Compound(new StackManipulation[]{var6, var8, MethodVariableAccess.REFERENCE.storeAt(var4.argument(0))});
                     } else {
                        StringBuilder var9 = new StringBuilder();
                        var9.append("Cannot assign ");
                        var9.append(var5);
                        var9.append(" to ");
                        var9.append(var1);
                        throw new IllegalStateException(var9.toString());
                     }
                  }
               } else {
                  var7 = new StringBuilder();
                  var7.append("Cannot assign this reference for static method ");
                  var7.append(var2);
                  throw new IllegalStateException(var7.toString());
               }
            }

            public static enum Factory implements Handler.Factory<ToThis> {
               private static final Factory[] $VALUES;
               INSTANCE;

               private static final MethodDescription.InDefinedShape TO_THIS_INDEX;
               private static final MethodDescription.InDefinedShape TO_THIS_TYPING;

               static {
                  Factory var0 = new Factory("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new Factory[]{var0};
                  MethodList var1 = TypeDescription.ForLoadedType.of(ToThis.class).getDeclaredMethods();
                  TO_THIS_INDEX = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("index"))).getOnly();
                  TO_THIS_TYPING = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("typing"))).getOnly();
               }

               public Class<ToThis> getAnnotationType() {
                  return ToThis.class;
               }

               public List<Handler> make(MethodDescription.InDefinedShape var1, boolean var2, AnnotationDescription.Loadable<? extends ToThis> var3) {
                  return Collections.singletonList(new Handler((Integer)var3.getValue(TO_THIS_INDEX).resolve(Integer.class), (Assigner.Typing)((EnumerationDescription)var3.getValue(TO_THIS_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class), var2));
               }
            }
         }
      }

      @Documented
      @Retention(RetentionPolicy.RUNTIME)
      @java.lang.annotation.Target({ElementType.METHOD})
      public @interface ToThrown {
         int index() default -1;

         Assigner.Typing typing() default Assigner.Typing.STATIC;

         @HashCodeAndEqualsPlugin.Enhance
         public static class Handler implements Handler {
            private final int index;
            private final Assigner.Typing typing;

            protected Handler(int var1, Assigner.Typing var2) {
               this.index = var1;
               this.typing = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  int var2 = this.index;
                  Handler var3 = (Handler)var1;
                  if (var2 != var3.index) {
                     return false;
                  } else {
                     return this.typing.equals(var3.typing);
                  }
               }
            }

            public int getIndex() {
               return this.index;
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.index) * 31 + this.typing.hashCode();
            }

            public StackManipulation resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, TypeDescription.Generic var5, StackManipulation var6) {
               StackManipulation var7 = var3.assign(var5, TypeDefinition.Sort.describe(Throwable.class), this.typing);
               if (var7.isValid()) {
                  return new StackManipulation.Compound(new StackManipulation[]{var6, var7, MethodVariableAccess.REFERENCE.storeAt(var4.thrown())});
               } else {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("Cannot assign ");
                  var8.append(var5);
                  var8.append(" to ");
                  var8.append(Throwable.class.getName());
                  throw new IllegalStateException(var8.toString());
               }
            }

            public static enum Factory implements Handler.Factory<ToThrown> {
               private static final Factory[] $VALUES;
               INSTANCE;

               private static final MethodDescription.InDefinedShape TO_THROWN_INDEX;
               private static final MethodDescription.InDefinedShape TO_THROWN_TYPING;

               static {
                  Factory var0 = new Factory("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new Factory[]{var0};
                  MethodList var1 = TypeDescription.ForLoadedType.of(ToThrown.class).getDeclaredMethods();
                  TO_THROWN_INDEX = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("index"))).getOnly();
                  TO_THROWN_TYPING = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("typing"))).getOnly();
               }

               public Class<ToThrown> getAnnotationType() {
                  return ToThrown.class;
               }

               public List<Handler> make(MethodDescription.InDefinedShape var1, boolean var2, AnnotationDescription.Loadable<? extends ToThrown> var3) {
                  StringBuilder var4;
                  if (var2) {
                     if (!((TypeDescription)var1.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.ON_THROWABLE).resolve(TypeDescription.class)).represents(NoExceptionHandler.class)) {
                        return Collections.singletonList(new Handler((Integer)var3.getValue(TO_THROWN_INDEX).resolve(Integer.class), (Assigner.Typing)((EnumerationDescription)var3.getValue(TO_THROWN_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class)));
                     } else {
                        var4 = new StringBuilder();
                        var4.append("Cannot assign thrown value for non-catching exit advice ");
                        var4.append(var1);
                        throw new IllegalStateException(var4.toString());
                     }
                  } else {
                     var4 = new StringBuilder();
                     var4.append("Cannot assign thrown value from enter advice ");
                     var4.append(var1);
                     throw new IllegalStateException(var4.toString());
                  }
               }
            }
         }
      }
   }

   public interface BootstrapArgumentResolver {
      List<JavaConstant> resolve(TypeDescription var1, MethodDescription var2);

      public interface Factory {
         BootstrapArgumentResolver resolve(MethodDescription.InDefinedShape var1, boolean var2);
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForDefaultValues implements BootstrapArgumentResolver {
         private final MethodDescription.InDefinedShape adviceMethod;
         private final boolean exit;

         protected ForDefaultValues(MethodDescription.InDefinedShape var1, boolean var2) {
            this.adviceMethod = var1;
            this.exit = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.exit;
               ForDefaultValues var3 = (ForDefaultValues)var1;
               if (var2 != var3.exit) {
                  return false;
               } else {
                  return this.adviceMethod.equals(var3.adviceMethod);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.adviceMethod.hashCode()) * 31 + this.exit;
         }

         public List<JavaConstant> resolve(TypeDescription var1, MethodDescription var2) {
            return var2.isTypeInitializer() ? Arrays.asList(JavaConstant.Simple.ofLoaded(this.adviceMethod.getDeclaringType().getName()), JavaConstant.Simple.ofLoaded(Integer.valueOf(this.exit)), JavaConstant.Simple.of(var1), JavaConstant.Simple.ofLoaded(var2.getInternalName())) : Arrays.asList(JavaConstant.Simple.ofLoaded(this.adviceMethod.getDeclaringType().getName()), JavaConstant.Simple.ofLoaded(Integer.valueOf(this.exit)), JavaConstant.Simple.of(var1), JavaConstant.Simple.ofLoaded(var2.getInternalName()), JavaConstant.MethodHandle.of((MethodDescription.InDefinedShape)var2.asDefined()));
         }

         public static enum Factory implements Factory {
            private static final Factory[] $VALUES;
            INSTANCE;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
            }

            public BootstrapArgumentResolver resolve(MethodDescription.InDefinedShape var1, boolean var2) {
               return new ForDefaultValues(var1, var2);
            }
         }
      }
   }

   protected interface Delegator {
      StackManipulation apply(TypeDescription var1, MethodDescription var2);

      public interface Factory {
         Delegator make(MethodDescription.InDefinedShape var1, boolean var2);
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForDynamicInvocation implements Delegator {
         private final MethodDescription.InDefinedShape adviceMethod;
         private final MethodDescription.InDefinedShape bootstrapMethod;
         private final BootstrapArgumentResolver resolver;

         protected ForDynamicInvocation(MethodDescription.InDefinedShape var1, MethodDescription.InDefinedShape var2, BootstrapArgumentResolver var3) {
            this.bootstrapMethod = var1;
            this.adviceMethod = var2;
            this.resolver = var3;
         }

         protected static Factory of(MethodDescription.InDefinedShape var0, BootstrapArgumentResolver.Factory var1) {
            if (var0.isInvokeBootstrap()) {
               return new Factory(var0, var1);
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append("Not a suitable bootstrap target: ");
               var2.append(var0);
               throw new IllegalArgumentException(var2.toString());
            }
         }

         public StackManipulation apply(TypeDescription var1, MethodDescription var2) {
            List var4 = this.resolver.resolve(var1, var2);
            if (this.bootstrapMethod.isInvokeBootstrap(TypeList.Explicit.of(var4))) {
               return MethodInvocation.invoke(this.bootstrapMethod).dynamic(this.adviceMethod.getInternalName(), this.adviceMethod.getReturnType().asErasure(), this.adviceMethod.getParameters().asTypeList().asErasures(), var4);
            } else {
               StringBuilder var3 = new StringBuilder();
               var3.append("Cannot invoke ");
               var3.append(this.bootstrapMethod);
               var3.append(" with arguments: ");
               var3.append(var4);
               throw new IllegalStateException(var3.toString());
            }
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               MethodDescription.InDefinedShape var2 = this.bootstrapMethod;
               ForDynamicInvocation var3 = (ForDynamicInvocation)var1;
               if (!var2.equals(var3.bootstrapMethod)) {
                  return false;
               } else if (!this.adviceMethod.equals(var3.adviceMethod)) {
                  return false;
               } else {
                  return this.resolver.equals(var3.resolver);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.bootstrapMethod.hashCode()) * 31 + this.adviceMethod.hashCode()) * 31 + this.resolver.hashCode();
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Factory implements Factory {
            private final MethodDescription.InDefinedShape bootstrapMethod;
            private final BootstrapArgumentResolver.Factory resolverFactory;

            protected Factory(MethodDescription.InDefinedShape var1, BootstrapArgumentResolver.Factory var2) {
               this.bootstrapMethod = var1;
               this.resolverFactory = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  MethodDescription.InDefinedShape var2 = this.bootstrapMethod;
                  Factory var3 = (Factory)var1;
                  if (!var2.equals(var3.bootstrapMethod)) {
                     return false;
                  } else {
                     return this.resolverFactory.equals(var3.resolverFactory);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.bootstrapMethod.hashCode()) * 31 + this.resolverFactory.hashCode();
            }

            public Delegator make(MethodDescription.InDefinedShape var1, boolean var2) {
               return new ForDynamicInvocation(this.bootstrapMethod, var1, this.resolverFactory.resolve(var1, var2));
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForRegularInvocation implements Delegator {
         private final MethodDescription.InDefinedShape adviceMethod;

         protected ForRegularInvocation(MethodDescription.InDefinedShape var1) {
            this.adviceMethod = var1;
         }

         public StackManipulation apply(TypeDescription var1, MethodDescription var2) {
            return MethodInvocation.invoke(this.adviceMethod);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.adviceMethod.equals(((ForRegularInvocation)var1).adviceMethod);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.adviceMethod.hashCode();
         }

         protected static enum Factory implements Factory {
            private static final Factory[] $VALUES;
            INSTANCE;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
            }

            public Delegator make(MethodDescription.InDefinedShape var1, boolean var2) {
               return new ForRegularInvocation(var1);
            }
         }
      }
   }

   protected interface Dispatcher {
      @AlwaysNull
      AnnotationVisitor IGNORE_ANNOTATION;
      @AlwaysNull
      MethodVisitor IGNORE_METHOD;

      TypeDefinition getAdviceType();

      boolean isAlive();

      public interface Bound {
         void apply();

         void initialize();

         void prepare();
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Delegating implements Unresolved {
         protected final MethodDescription.InDefinedShape adviceMethod;
         protected final Delegator.Factory delegatorFactory;

         protected Delegating(MethodDescription.InDefinedShape var1, Delegator.Factory var2) {
            this.adviceMethod = var1;
            this.delegatorFactory = var2;
         }

         public Resolved.ForMethodEnter asMethodEnter(List<? extends OffsetMapping.Factory<?>> var1, @MaybeNull ClassReader var2, Unresolved var3, PostProcessor.Factory var4) {
            MethodDescription.InDefinedShape var5 = this.adviceMethod;
            return Advice.Dispatcher.Delegating.Resolved.ForMethodEnter.of(var5, var4.make(var5, false), this.delegatorFactory.make(this.adviceMethod, false), var1, var3.getAdviceType(), var3.isAlive());
         }

         public Resolved.ForMethodExit asMethodExit(List<? extends OffsetMapping.Factory<?>> var1, @MaybeNull ClassReader var2, Unresolved var3, PostProcessor.Factory var4) {
            Map var5 = var3.getNamedTypes();
            Iterator var7 = this.adviceMethod.getParameters().iterator();

            while(var7.hasNext()) {
               ParameterDescription var8 = (ParameterDescription)var7.next();
               AnnotationDescription.Loadable var10 = var8.getDeclaredAnnotations().ofType(Local.class);
               if (var10 != null) {
                  String var11 = (String)var10.getValue(Advice.OffsetMapping.ForLocalValue.Factory.LOCAL_VALUE).resolve(String.class);
                  TypeDefinition var6 = (TypeDefinition)var5.get(var11);
                  StringBuilder var9;
                  if (var6 == null) {
                     var9 = new StringBuilder();
                     var9.append(this.adviceMethod);
                     var9.append(" attempts use of undeclared local variable ");
                     var9.append(var11);
                     throw new IllegalStateException(var9.toString());
                  }

                  if (!var6.equals(var8.getType())) {
                     var9 = new StringBuilder();
                     var9.append(this.adviceMethod);
                     var9.append(" does not read variable ");
                     var9.append(var11);
                     var9.append(" as ");
                     var9.append(var6);
                     throw new IllegalStateException(var9.toString());
                  }
               }
            }

            MethodDescription.InDefinedShape var12 = this.adviceMethod;
            return Advice.Dispatcher.Delegating.Resolved.ForMethodExit.of(var12, var4.make(var12, true), this.delegatorFactory.make(this.adviceMethod, true), var5, var1, var3.getAdviceType());
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               MethodDescription.InDefinedShape var2 = this.adviceMethod;
               Delegating var3 = (Delegating)var1;
               if (!var2.equals(var3.adviceMethod)) {
                  return false;
               } else {
                  return this.delegatorFactory.equals(var3.delegatorFactory);
               }
            }
         }

         public TypeDescription getAdviceType() {
            return this.adviceMethod.getReturnType().asErasure();
         }

         public Map<String, TypeDefinition> getNamedTypes() {
            return Collections.emptyMap();
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.adviceMethod.hashCode()) * 31 + this.delegatorFactory.hashCode();
         }

         public boolean isAlive() {
            return true;
         }

         public boolean isBinary() {
            return false;
         }

         protected abstract static class Resolved extends Resolved.AbstractBase {
            protected final Delegator delegator;

            protected Resolved(MethodDescription.InDefinedShape var1, PostProcessor var2, List<? extends OffsetMapping.Factory<?>> var3, TypeDescription var4, TypeDescription var5, int var6, Delegator var7) {
               super(var1, var2, var3, var4, var5, var6, Advice.OffsetMapping.Factory.AdviceType.DELEGATION);
               this.delegator = var7;
            }

            public Bound bind(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, Assigner var5, ArgumentHandler.ForInstrumentedMethod var6, MethodSizeHandler.ForInstrumentedMethod var7, StackMapFrameHandler.ForInstrumentedMethod var8, StackManipulation var9, RelocationHandler.Relocation var10) {
               if (this.adviceMethod.isVisibleTo(var1)) {
                  return this.resolve(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
               } else {
                  StringBuilder var11 = new StringBuilder();
                  var11.append(this.adviceMethod);
                  var11.append(" is not visible to ");
                  var11.append(var2.getDeclaringType());
                  throw new IllegalStateException(var11.toString());
               }
            }

            public Map<String, TypeDefinition> getNamedTypes() {
               return Collections.emptyMap();
            }

            protected abstract Bound resolve(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, Assigner var5, ArgumentHandler.ForInstrumentedMethod var6, MethodSizeHandler.ForInstrumentedMethod var7, StackMapFrameHandler.ForInstrumentedMethod var8, StackManipulation var9, RelocationHandler.Relocation var10);

            protected abstract static class AdviceMethodWriter implements Bound {
               protected final MethodDescription.InDefinedShape adviceMethod;
               protected final ArgumentHandler.ForAdvice argumentHandler;
               private final Assigner assigner;
               private final Delegator delegator;
               private final StackManipulation exceptionHandler;
               protected final Implementation.Context implementationContext;
               private final MethodDescription instrumentedMethod;
               private final TypeDescription instrumentedType;
               protected final MethodSizeHandler.ForAdvice methodSizeHandler;
               protected final MethodVisitor methodVisitor;
               private final List<OffsetMapping.Target> offsetMappings;
               private final PostProcessor postProcessor;
               private final RelocationHandler.Bound relocationHandler;
               protected final StackMapFrameHandler.ForAdvice stackMapFrameHandler;
               private final SuppressionHandler.Bound suppressionHandler;

               protected AdviceMethodWriter(MethodDescription.InDefinedShape var1, TypeDescription var2, MethodDescription var3, Assigner var4, PostProcessor var5, List<OffsetMapping.Target> var6, MethodVisitor var7, Implementation.Context var8, ArgumentHandler.ForAdvice var9, MethodSizeHandler.ForAdvice var10, StackMapFrameHandler.ForAdvice var11, SuppressionHandler.Bound var12, RelocationHandler.Bound var13, StackManipulation var14, Delegator var15) {
                  this.adviceMethod = var1;
                  this.instrumentedType = var2;
                  this.instrumentedMethod = var3;
                  this.assigner = var4;
                  this.postProcessor = var5;
                  this.offsetMappings = var6;
                  this.methodVisitor = var7;
                  this.implementationContext = var8;
                  this.argumentHandler = var9;
                  this.methodSizeHandler = var10;
                  this.stackMapFrameHandler = var11;
                  this.suppressionHandler = var12;
                  this.relocationHandler = var13;
                  this.exceptionHandler = var14;
                  this.delegator = var15;
               }

               public void apply() {
                  this.suppressionHandler.onStart(this.methodVisitor);
                  Iterator var5 = this.offsetMappings.iterator();
                  int var2 = 0;
                  int var3 = 0;

                  int var1;
                  for(var1 = 0; var5.hasNext(); ++var1) {
                     OffsetMapping.Target var4 = (OffsetMapping.Target)var5.next();
                     var3 += ((ParameterDescription.InDefinedShape)this.adviceMethod.getParameters().get(var1)).getType().getStackSize().getSize();
                     var2 = Math.max(var2, var4.resolveRead().apply(this.methodVisitor, this.implementationContext).getMaximalSize() + var3);
                  }

                  var2 = Math.max(var2, this.delegator.apply(this.instrumentedType, this.instrumentedMethod).apply(this.methodVisitor, this.implementationContext).getMaximalSize());
                  this.suppressionHandler.onEndWithSkip(this.methodVisitor, this.implementationContext, this.methodSizeHandler, this.stackMapFrameHandler, this.adviceMethod.getReturnType());
                  MethodVisitor var8;
                  if (!this.adviceMethod.getReturnType().represents(Boolean.TYPE) && !this.adviceMethod.getReturnType().represents(Byte.TYPE) && !this.adviceMethod.getReturnType().represents(Short.TYPE) && !this.adviceMethod.getReturnType().represents(Character.TYPE) && !this.adviceMethod.getReturnType().represents(Integer.TYPE)) {
                     if (this.adviceMethod.getReturnType().represents(Long.TYPE)) {
                        var8 = this.methodVisitor;
                        if (this.isExitAdvice()) {
                           var1 = this.argumentHandler.exit();
                        } else {
                           var1 = this.argumentHandler.enter();
                        }

                        var8.visitVarInsn(55, var1);
                     } else if (this.adviceMethod.getReturnType().represents(Float.TYPE)) {
                        var8 = this.methodVisitor;
                        if (this.isExitAdvice()) {
                           var1 = this.argumentHandler.exit();
                        } else {
                           var1 = this.argumentHandler.enter();
                        }

                        var8.visitVarInsn(56, var1);
                     } else if (this.adviceMethod.getReturnType().represents(Double.TYPE)) {
                        var8 = this.methodVisitor;
                        if (this.isExitAdvice()) {
                           var1 = this.argumentHandler.exit();
                        } else {
                           var1 = this.argumentHandler.enter();
                        }

                        var8.visitVarInsn(57, var1);
                     } else if (!this.adviceMethod.getReturnType().represents(Void.TYPE)) {
                        var8 = this.methodVisitor;
                        if (this.isExitAdvice()) {
                           var1 = this.argumentHandler.exit();
                        } else {
                           var1 = this.argumentHandler.enter();
                        }

                        var8.visitVarInsn(58, var1);
                     }
                  } else {
                     var8 = this.methodVisitor;
                     if (this.isExitAdvice()) {
                        var1 = this.argumentHandler.exit();
                     } else {
                        var1 = this.argumentHandler.enter();
                     }

                     var8.visitVarInsn(54, var1);
                  }

                  this.methodSizeHandler.requireStackSize(this.postProcessor.resolve(this.instrumentedType, this.instrumentedMethod, this.assigner, this.argumentHandler, this.stackMapFrameHandler, this.exceptionHandler).apply(this.methodVisitor, this.implementationContext).getMaximalSize());
                  MethodSizeHandler.ForAdvice var6 = this.methodSizeHandler;
                  RelocationHandler.Bound var10 = this.relocationHandler;
                  MethodVisitor var9 = this.methodVisitor;
                  Implementation.Context var7 = this.implementationContext;
                  if (this.isExitAdvice()) {
                     var1 = this.argumentHandler.exit();
                  } else {
                     var1 = this.argumentHandler.enter();
                  }

                  var6.requireStackSize(var10.apply(var9, var7, var1));
                  this.stackMapFrameHandler.injectCompletionFrame(this.methodVisitor);
                  this.methodSizeHandler.requireStackSize(Math.max(var2, this.adviceMethod.getReturnType().getStackSize().getSize()));
                  this.methodSizeHandler.requireLocalVariableLength(this.instrumentedMethod.getStackSize() + this.adviceMethod.getReturnType().getStackSize().getSize());
               }

               protected abstract boolean isExitAdvice();

               public void prepare() {
                  this.suppressionHandler.onPrepare(this.methodVisitor);
               }

               protected static class ForMethodEnter extends AdviceMethodWriter {
                  protected ForMethodEnter(MethodDescription.InDefinedShape var1, TypeDescription var2, MethodDescription var3, Assigner var4, PostProcessor var5, List<OffsetMapping.Target> var6, MethodVisitor var7, Implementation.Context var8, ArgumentHandler.ForAdvice var9, MethodSizeHandler.ForAdvice var10, StackMapFrameHandler.ForAdvice var11, SuppressionHandler.Bound var12, RelocationHandler.Bound var13, StackManipulation var14, Delegator var15) {
                     super(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
                  }

                  public void initialize() {
                  }

                  protected boolean isExitAdvice() {
                     return false;
                  }
               }

               protected static class ForMethodExit extends AdviceMethodWriter {
                  protected ForMethodExit(MethodDescription.InDefinedShape var1, TypeDescription var2, MethodDescription var3, Assigner var4, PostProcessor var5, List<OffsetMapping.Target> var6, MethodVisitor var7, Implementation.Context var8, ArgumentHandler.ForAdvice var9, MethodSizeHandler.ForAdvice var10, StackMapFrameHandler.ForAdvice var11, SuppressionHandler.Bound var12, RelocationHandler.Bound var13, StackManipulation var14, Delegator var15) {
                     super(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
                  }

                  public void initialize() {
                     if (!this.adviceMethod.getReturnType().represents(Boolean.TYPE) && !this.adviceMethod.getReturnType().represents(Byte.TYPE) && !this.adviceMethod.getReturnType().represents(Short.TYPE) && !this.adviceMethod.getReturnType().represents(Character.TYPE) && !this.adviceMethod.getReturnType().represents(Integer.TYPE)) {
                        if (this.adviceMethod.getReturnType().represents(Long.TYPE)) {
                           this.methodVisitor.visitInsn(9);
                           this.methodVisitor.visitVarInsn(55, this.argumentHandler.exit());
                        } else if (this.adviceMethod.getReturnType().represents(Float.TYPE)) {
                           this.methodVisitor.visitInsn(11);
                           this.methodVisitor.visitVarInsn(56, this.argumentHandler.exit());
                        } else if (this.adviceMethod.getReturnType().represents(Double.TYPE)) {
                           this.methodVisitor.visitInsn(14);
                           this.methodVisitor.visitVarInsn(57, this.argumentHandler.exit());
                        } else if (!this.adviceMethod.getReturnType().represents(Void.TYPE)) {
                           this.methodVisitor.visitInsn(1);
                           this.methodVisitor.visitVarInsn(58, this.argumentHandler.exit());
                        }
                     } else {
                        this.methodVisitor.visitInsn(3);
                        this.methodVisitor.visitVarInsn(54, this.argumentHandler.exit());
                     }

                     this.methodSizeHandler.requireStackSize(this.adviceMethod.getReturnType().getStackSize().getSize());
                  }

                  protected boolean isExitAdvice() {
                     return true;
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected abstract static class ForMethodEnter extends Resolved implements Resolved.ForMethodEnter {
               private final boolean prependLineNumber;

               protected ForMethodEnter(MethodDescription.InDefinedShape var1, PostProcessor var2, List<? extends OffsetMapping.Factory<?>> var3, TypeDefinition var4, Delegator var5) {
                  super(var1, var2, CompoundList.of(Arrays.asList(Advice.OffsetMapping.ForArgument.Unresolved.Factory.INSTANCE, Advice.OffsetMapping.ForAllArguments.Factory.INSTANCE, Advice.OffsetMapping.ForThisReference.Factory.INSTANCE, Advice.OffsetMapping.ForField.Unresolved.Factory.INSTANCE, Advice.OffsetMapping.ForFieldHandle.Unresolved.ReaderFactory.INSTANCE, Advice.OffsetMapping.ForFieldHandle.Unresolved.WriterFactory.INSTANCE, Advice.OffsetMapping.ForOrigin.Factory.INSTANCE, Advice.OffsetMapping.ForSelfCallHandle.Factory.INSTANCE, Advice.OffsetMapping.ForUnusedValue.Factory.INSTANCE, Advice.OffsetMapping.ForStubValue.INSTANCE, Advice.OffsetMapping.ForExitValue.Factory.of(var4), new OffsetMapping.Factory.Illegal(Thrown.class), new OffsetMapping.Factory.Illegal(Enter.class), new OffsetMapping.Factory.Illegal(Local.class), new OffsetMapping.Factory.Illegal(Return.class)), var3), (TypeDescription)var1.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.SUPPRESS_ENTER).resolve(TypeDescription.class), (TypeDescription)var1.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.SKIP_ON).resolve(TypeDescription.class), (Integer)var1.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.SKIP_ON_INDEX).resolve(Integer.class), var5);
                  this.prependLineNumber = (Boolean)var1.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.PREPEND_LINE_NUMBER).resolve(Boolean.class);
               }

               protected static Resolved.ForMethodEnter of(MethodDescription.InDefinedShape var0, PostProcessor var1, Delegator var2, List<? extends OffsetMapping.Factory<?>> var3, TypeDefinition var4, boolean var5) {
                  Object var6;
                  if (var5) {
                     var6 = new WithRetainedEnterType(var0, var1, var3, var4, var2);
                  } else {
                     var6 = new WithDiscardedEnterType(var0, var1, var3, var4, var2);
                  }

                  return (Resolved.ForMethodEnter)var6;
               }

               protected Bound doResolve(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, Assigner var5, ArgumentHandler.ForAdvice var6, MethodSizeHandler.ForAdvice var7, StackMapFrameHandler.ForAdvice var8, SuppressionHandler.Bound var9, RelocationHandler.Bound var10, StackManipulation var11) {
                  ArrayList var12 = new ArrayList(this.offsetMappings.size());
                  Iterator var13 = this.offsetMappings.values().iterator();

                  while(var13.hasNext()) {
                     var12.add(((OffsetMapping)var13.next()).resolve(var1, var2, var5, var6, Advice.OffsetMapping.Sort.ENTER));
                  }

                  return new AdviceMethodWriter.ForMethodEnter(this.adviceMethod, var1, var2, var5, this.postProcessor, var12, var3, var4, var6, var7, var8, var9, var10, var11, this.delegator);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (!super.equals(var1)) {
                     return false;
                  } else if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.prependLineNumber == ((ForMethodEnter)var1).prependLineNumber;
                  }
               }

               public TypeDefinition getActualAdviceType() {
                  return this.adviceMethod.getReturnType();
               }

               public int hashCode() {
                  return super.hashCode() * 31 + this.prependLineNumber;
               }

               public boolean isPrependLineNumber() {
                  return this.prependLineNumber;
               }

               protected Bound resolve(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, Assigner var5, ArgumentHandler.ForInstrumentedMethod var6, MethodSizeHandler.ForInstrumentedMethod var7, StackMapFrameHandler.ForInstrumentedMethod var8, StackManipulation var9, RelocationHandler.Relocation var10) {
                  return this.doResolve(var1, var2, var3, var4, var5, var6.bindEnter(this.adviceMethod), var7.bindEnter(this.adviceMethod), var8.bindEnter(this.adviceMethod), this.suppressionHandler.bind(var9), this.relocationHandler.bind(var2, var10), var9);
               }

               protected static class WithDiscardedEnterType extends ForMethodEnter {
                  protected WithDiscardedEnterType(MethodDescription.InDefinedShape var1, PostProcessor var2, List<? extends OffsetMapping.Factory<?>> var3, TypeDefinition var4, Delegator var5) {
                     super(var1, var2, var3, var4, var5);
                  }

                  protected Bound doResolve(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, Assigner var5, ArgumentHandler.ForAdvice var6, MethodSizeHandler.ForAdvice var7, StackMapFrameHandler.ForAdvice var8, SuppressionHandler.Bound var9, RelocationHandler.Bound var10, StackManipulation var11) {
                     var7.requireLocalVariableLengthPadding(this.adviceMethod.getReturnType().getStackSize().getSize());
                     return super.doResolve(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
                  }

                  public TypeDefinition getAdviceType() {
                     return TypeDescription.ForLoadedType.of(Void.TYPE);
                  }
               }

               protected static class WithRetainedEnterType extends ForMethodEnter {
                  protected WithRetainedEnterType(MethodDescription.InDefinedShape var1, PostProcessor var2, List<? extends OffsetMapping.Factory<?>> var3, TypeDefinition var4, Delegator var5) {
                     super(var1, var2, var3, var4, var5);
                  }

                  public TypeDefinition getAdviceType() {
                     return this.adviceMethod.getReturnType();
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected abstract static class ForMethodExit extends Resolved implements Resolved.ForMethodExit {
               private final boolean backupArguments;

               protected ForMethodExit(MethodDescription.InDefinedShape var1, PostProcessor var2, Map<String, TypeDefinition> var3, List<? extends OffsetMapping.Factory<?>> var4, TypeDefinition var5, Delegator var6) {
                  super(var1, var2, CompoundList.of(Arrays.asList(Advice.OffsetMapping.ForArgument.Unresolved.Factory.INSTANCE, Advice.OffsetMapping.ForAllArguments.Factory.INSTANCE, Advice.OffsetMapping.ForThisReference.Factory.INSTANCE, Advice.OffsetMapping.ForField.Unresolved.Factory.INSTANCE, Advice.OffsetMapping.ForFieldHandle.Unresolved.ReaderFactory.INSTANCE, Advice.OffsetMapping.ForFieldHandle.Unresolved.WriterFactory.INSTANCE, Advice.OffsetMapping.ForOrigin.Factory.INSTANCE, Advice.OffsetMapping.ForSelfCallHandle.Factory.INSTANCE, Advice.OffsetMapping.ForUnusedValue.Factory.INSTANCE, Advice.OffsetMapping.ForStubValue.INSTANCE, Advice.OffsetMapping.ForEnterValue.Factory.of(var5), Advice.OffsetMapping.ForExitValue.Factory.of(var1.getReturnType()), new OffsetMapping.ForLocalValue.Factory(var3), Advice.OffsetMapping.ForReturnValue.Factory.INSTANCE, Advice.OffsetMapping.ForThrowable.Factory.of(var1)), var4), (TypeDescription)var1.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.SUPPRESS_EXIT).resolve(TypeDescription.class), (TypeDescription)var1.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.REPEAT_ON).resolve(TypeDescription.class), (Integer)var1.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.REPEAT_ON_INDEX).resolve(Integer.class), var6);
                  this.backupArguments = (Boolean)var1.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.BACKUP_ARGUMENTS).resolve(Boolean.class);
               }

               private Bound doResolve(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, Assigner var5, ArgumentHandler.ForAdvice var6, MethodSizeHandler.ForAdvice var7, StackMapFrameHandler.ForAdvice var8, SuppressionHandler.Bound var9, RelocationHandler.Bound var10, StackManipulation var11) {
                  ArrayList var13 = new ArrayList(this.offsetMappings.size());
                  Iterator var12 = this.offsetMappings.values().iterator();

                  while(var12.hasNext()) {
                     var13.add(((OffsetMapping)var12.next()).resolve(var1, var2, var5, var6, Advice.OffsetMapping.Sort.EXIT));
                  }

                  return new AdviceMethodWriter.ForMethodExit(this.adviceMethod, var1, var2, var5, this.postProcessor, var13, var3, var4, var6, var7, var8, var9, var10, var11, this.delegator);
               }

               protected static Resolved.ForMethodExit of(MethodDescription.InDefinedShape var0, PostProcessor var1, Delegator var2, Map<String, TypeDefinition> var3, List<? extends OffsetMapping.Factory<?>> var4, TypeDefinition var5) {
                  TypeDescription var6 = (TypeDescription)var0.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.ON_THROWABLE).resolve(TypeDescription.class);
                  Object var7;
                  if (var6.represents(NoExceptionHandler.class)) {
                     var7 = new WithoutExceptionHandler(var0, var1, var3, var4, var5, var2);
                  } else {
                     var7 = new WithExceptionHandler(var0, var1, var3, var4, var5, var6, var2);
                  }

                  return (Resolved.ForMethodExit)var7;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (!super.equals(var1)) {
                     return false;
                  } else if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.backupArguments == ((ForMethodExit)var1).backupArguments;
                  }
               }

               public TypeDefinition getAdviceType() {
                  return this.adviceMethod.getReturnType();
               }

               public ArgumentHandler.Factory getArgumentHandlerFactory() {
                  ArgumentHandler.Factory var1;
                  if (this.backupArguments) {
                     var1 = Advice.ArgumentHandler.Factory.COPYING;
                  } else {
                     var1 = Advice.ArgumentHandler.Factory.SIMPLE;
                  }

                  return var1;
               }

               public int hashCode() {
                  return super.hashCode() * 31 + this.backupArguments;
               }

               protected Bound resolve(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, Assigner var5, ArgumentHandler.ForInstrumentedMethod var6, MethodSizeHandler.ForInstrumentedMethod var7, StackMapFrameHandler.ForInstrumentedMethod var8, StackManipulation var9, RelocationHandler.Relocation var10) {
                  return this.doResolve(var1, var2, var3, var4, var5, var6.bindExit(this.adviceMethod, this.getThrowable().represents(NoExceptionHandler.class)), var7.bindExit(this.adviceMethod), var8.bindExit(this.adviceMethod), this.suppressionHandler.bind(var9), this.relocationHandler.bind(var2, var10), var9);
               }

               @HashCodeAndEqualsPlugin.Enhance
               protected static class WithExceptionHandler extends ForMethodExit {
                  private final TypeDescription throwable;

                  protected WithExceptionHandler(MethodDescription.InDefinedShape var1, PostProcessor var2, Map<String, TypeDefinition> var3, List<? extends OffsetMapping.Factory<?>> var4, TypeDefinition var5, TypeDescription var6, Delegator var7) {
                     super(var1, var2, var3, var4, var5, var7);
                     this.throwable = var6;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (!super.equals(var1)) {
                        return false;
                     } else if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.throwable.equals(((WithExceptionHandler)var1).throwable);
                     }
                  }

                  public TypeDescription getThrowable() {
                     return this.throwable;
                  }

                  public int hashCode() {
                     return super.hashCode() * 31 + this.throwable.hashCode();
                  }
               }

               protected static class WithoutExceptionHandler extends ForMethodExit {
                  protected WithoutExceptionHandler(MethodDescription.InDefinedShape var1, PostProcessor var2, Map<String, TypeDefinition> var3, List<? extends OffsetMapping.Factory<?>> var4, TypeDefinition var5, Delegator var6) {
                     super(var1, var2, var3, var4, var5, var6);
                  }

                  public TypeDescription getThrowable() {
                     return Advice.NoExceptionHandler.DESCRIPTION;
                  }
               }
            }
         }
      }

      public static enum Inactive implements Unresolved, Resolved.ForMethodEnter, Resolved.ForMethodExit, Bound {
         private static final Inactive[] $VALUES;
         INSTANCE;

         static {
            Inactive var0 = new Inactive("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Inactive[]{var0};
         }

         public void apply() {
         }

         public Resolved.ForMethodEnter asMethodEnter(List<? extends OffsetMapping.Factory<?>> var1, @MaybeNull ClassReader var2, Unresolved var3, PostProcessor.Factory var4) {
            return this;
         }

         public Resolved.ForMethodExit asMethodExit(List<? extends OffsetMapping.Factory<?>> var1, @MaybeNull ClassReader var2, Unresolved var3, PostProcessor.Factory var4) {
            return this;
         }

         public Bound bind(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, Assigner var5, ArgumentHandler.ForInstrumentedMethod var6, MethodSizeHandler.ForInstrumentedMethod var7, StackMapFrameHandler.ForInstrumentedMethod var8, StackManipulation var9, RelocationHandler.Relocation var10) {
            return this;
         }

         public TypeDefinition getActualAdviceType() {
            return TypeDescription.ForLoadedType.of(Void.TYPE);
         }

         public TypeDescription getAdviceType() {
            return TypeDescription.ForLoadedType.of(Void.TYPE);
         }

         public ArgumentHandler.Factory getArgumentHandlerFactory() {
            return Advice.ArgumentHandler.Factory.SIMPLE;
         }

         public Map<String, TypeDefinition> getNamedTypes() {
            return Collections.emptyMap();
         }

         public TypeDescription getThrowable() {
            return Advice.NoExceptionHandler.DESCRIPTION;
         }

         public void initialize() {
         }

         public boolean isAlive() {
            return false;
         }

         public boolean isBinary() {
            return false;
         }

         public boolean isPrependLineNumber() {
            return false;
         }

         public void prepare() {
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Inlining implements Unresolved {
         protected final MethodDescription.InDefinedShape adviceMethod;
         private final Map<String, TypeDefinition> namedTypes;

         protected Inlining(MethodDescription.InDefinedShape var1) {
            this.adviceMethod = var1;
            this.namedTypes = new HashMap();
            Iterator var3 = var1.getParameters().iterator();

            while(var3.hasNext()) {
               ParameterDescription var2 = (ParameterDescription)var3.next();
               AnnotationDescription.Loadable var5 = var2.getDeclaredAnnotations().ofType(Local.class);
               if (var5 != null) {
                  String var6 = (String)var5.getValue(Advice.OffsetMapping.ForLocalValue.Factory.LOCAL_VALUE).resolve(String.class);
                  TypeDefinition var4 = (TypeDefinition)this.namedTypes.put(var6, var2.getType());
                  if (var4 != null && !var4.equals(var2.getType())) {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("Local variable for ");
                     var7.append(var6);
                     var7.append(" is defined with inconsistent types");
                     throw new IllegalStateException(var7.toString());
                  }
               }
            }

         }

         public Resolved.ForMethodEnter asMethodEnter(List<? extends OffsetMapping.Factory<?>> var1, @MaybeNull ClassReader var2, Unresolved var3, PostProcessor.Factory var4) {
            if (var2 != null) {
               MethodDescription.InDefinedShape var5 = this.adviceMethod;
               return Advice.Dispatcher.Inlining.Resolved.ForMethodEnter.of(var5, var4.make(var5, false), this.namedTypes, var1, var3.getAdviceType(), var2, var3.isAlive());
            } else {
               throw new IllegalStateException("Class reader not expected null");
            }
         }

         public Resolved.ForMethodExit asMethodExit(List<? extends OffsetMapping.Factory<?>> var1, @MaybeNull ClassReader var2, Unresolved var3, PostProcessor.Factory var4) {
            HashMap var8 = new HashMap(var3.getNamedTypes());
            HashMap var9 = new HashMap();
            Iterator var11 = this.namedTypes.entrySet().iterator();

            while(true) {
               while(var11.hasNext()) {
                  Map.Entry var10 = (Map.Entry)var11.next();
                  TypeDefinition var7 = (TypeDefinition)var8.get(var10.getKey());
                  TypeDefinition var6 = (TypeDefinition)var9.get(var10.getKey());
                  if (var7 == null && var6 == null) {
                     var8.put(var10.getKey(), var10.getValue());
                     var9.put(var10.getKey(), var10.getValue());
                  } else {
                     TypeDefinition var5 = var7;
                     if (var7 == null) {
                        var5 = var6;
                     }

                     if (!var5.equals(var10.getValue())) {
                        StringBuilder var12 = new StringBuilder();
                        var12.append("Local variable for ");
                        var12.append((String)var10.getKey());
                        var12.append(" is defined with inconsistent types");
                        throw new IllegalStateException(var12.toString());
                     }
                  }
               }

               MethodDescription.InDefinedShape var13 = this.adviceMethod;
               return Advice.Dispatcher.Inlining.Resolved.ForMethodExit.of(var13, var4.make(var13, true), var8, var9, var1, var2, var3.getAdviceType());
            }
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               MethodDescription.InDefinedShape var2 = this.adviceMethod;
               Inlining var3 = (Inlining)var1;
               if (!var2.equals(var3.adviceMethod)) {
                  return false;
               } else {
                  return this.namedTypes.equals(var3.namedTypes);
               }
            }
         }

         public TypeDescription getAdviceType() {
            return this.adviceMethod.getReturnType().asErasure();
         }

         public Map<String, TypeDefinition> getNamedTypes() {
            return this.namedTypes;
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.adviceMethod.hashCode()) * 31 + this.namedTypes.hashCode();
         }

         public boolean isAlive() {
            return true;
         }

         public boolean isBinary() {
            return true;
         }

         protected static class CodeTranslationVisitor extends MethodVisitor {
            protected final MethodDescription.InDefinedShape adviceMethod;
            protected final ArgumentHandler.ForAdvice argumentHandler;
            private final Assigner assigner;
            protected final Label endOfMethod;
            private final StackManipulation exceptionHandler;
            private final boolean exit;
            protected final Implementation.Context implementationContext;
            private final MethodDescription instrumentedMethod;
            private final TypeDescription instrumentedType;
            protected final MethodSizeHandler.ForAdvice methodSizeHandler;
            protected final MethodVisitor methodVisitor;
            private final Map<Integer, OffsetMapping.Target> offsetMappings;
            private final PostProcessor postProcessor;
            private final RelocationHandler.Bound relocationHandler;
            protected final StackMapFrameHandler.ForAdvice stackMapFrameHandler;
            private final SuppressionHandler.Bound suppressionHandler;

            protected CodeTranslationVisitor(MethodVisitor var1, Implementation.Context var2, ArgumentHandler.ForAdvice var3, MethodSizeHandler.ForAdvice var4, StackMapFrameHandler.ForAdvice var5, TypeDescription var6, MethodDescription var7, Assigner var8, MethodDescription.InDefinedShape var9, Map<Integer, OffsetMapping.Target> var10, SuppressionHandler.Bound var11, RelocationHandler.Bound var12, StackManipulation var13, PostProcessor var14, boolean var15) {
               super(OpenedClassReader.ASM_API, StackAwareMethodVisitor.of(var1, var7));
               this.methodVisitor = var1;
               this.implementationContext = var2;
               this.argumentHandler = var3;
               this.methodSizeHandler = var4;
               this.stackMapFrameHandler = var5;
               this.instrumentedType = var6;
               this.instrumentedMethod = var7;
               this.assigner = var8;
               this.adviceMethod = var9;
               this.offsetMappings = var10;
               this.suppressionHandler = var11;
               this.relocationHandler = var12;
               this.exceptionHandler = var13;
               this.postProcessor = var14;
               this.exit = var15;
               this.endOfMethod = new Label();
            }

            protected void propagateHandler(Label var1) {
               ((StackAwareMethodVisitor)this.mv).register(var1, Collections.singletonList(StackSize.SINGLE));
            }

            public void visitAnnotableParameterCount(int var1, boolean var2) {
            }

            @MaybeNull
            public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
               return Advice.Dispatcher.IGNORE_ANNOTATION;
            }

            @MaybeNull
            public AnnotationVisitor visitAnnotationDefault() {
               return Advice.Dispatcher.IGNORE_ANNOTATION;
            }

            public void visitAttribute(Attribute var1) {
            }

            public void visitCode() {
               this.suppressionHandler.onStart(this.methodVisitor);
            }

            public void visitEnd() {
               this.suppressionHandler.onEnd(this.methodVisitor, this.implementationContext, this.methodSizeHandler, this.stackMapFrameHandler, this.adviceMethod.getReturnType());
               this.methodVisitor.visitLabel(this.endOfMethod);
               int var1;
               MethodVisitor var2;
               if (!this.adviceMethod.getReturnType().represents(Boolean.TYPE) && !this.adviceMethod.getReturnType().represents(Byte.TYPE) && !this.adviceMethod.getReturnType().represents(Short.TYPE) && !this.adviceMethod.getReturnType().represents(Character.TYPE) && !this.adviceMethod.getReturnType().represents(Integer.TYPE)) {
                  if (this.adviceMethod.getReturnType().represents(Long.TYPE)) {
                     this.stackMapFrameHandler.injectReturnFrame(this.methodVisitor);
                     var2 = this.methodVisitor;
                     if (this.exit) {
                        var1 = this.argumentHandler.exit();
                     } else {
                        var1 = this.argumentHandler.enter();
                     }

                     var2.visitVarInsn(55, var1);
                  } else if (this.adviceMethod.getReturnType().represents(Float.TYPE)) {
                     this.stackMapFrameHandler.injectReturnFrame(this.methodVisitor);
                     var2 = this.methodVisitor;
                     if (this.exit) {
                        var1 = this.argumentHandler.exit();
                     } else {
                        var1 = this.argumentHandler.enter();
                     }

                     var2.visitVarInsn(56, var1);
                  } else if (this.adviceMethod.getReturnType().represents(Double.TYPE)) {
                     this.stackMapFrameHandler.injectReturnFrame(this.methodVisitor);
                     var2 = this.methodVisitor;
                     if (this.exit) {
                        var1 = this.argumentHandler.exit();
                     } else {
                        var1 = this.argumentHandler.enter();
                     }

                     var2.visitVarInsn(57, var1);
                  } else if (!this.adviceMethod.getReturnType().represents(Void.TYPE)) {
                     this.stackMapFrameHandler.injectReturnFrame(this.methodVisitor);
                     var2 = this.methodVisitor;
                     if (this.exit) {
                        var1 = this.argumentHandler.exit();
                     } else {
                        var1 = this.argumentHandler.enter();
                     }

                     var2.visitVarInsn(58, var1);
                  }
               } else {
                  this.stackMapFrameHandler.injectReturnFrame(this.methodVisitor);
                  var2 = this.methodVisitor;
                  if (this.exit) {
                     var1 = this.argumentHandler.exit();
                  } else {
                     var1 = this.argumentHandler.enter();
                  }

                  var2.visitVarInsn(54, var1);
               }

               this.methodSizeHandler.requireStackSize(this.postProcessor.resolve(this.instrumentedType, this.instrumentedMethod, this.assigner, this.argumentHandler, this.stackMapFrameHandler, this.exceptionHandler).apply(this.methodVisitor, this.implementationContext).getMaximalSize());
               MethodSizeHandler.ForAdvice var3 = this.methodSizeHandler;
               RelocationHandler.Bound var4 = this.relocationHandler;
               MethodVisitor var5 = this.methodVisitor;
               Implementation.Context var6 = this.implementationContext;
               if (this.exit) {
                  var1 = this.argumentHandler.exit();
               } else {
                  var1 = this.argumentHandler.enter();
               }

               var3.requireStackSize(var4.apply(var5, var6, var1));
               this.stackMapFrameHandler.injectCompletionFrame(this.methodVisitor);
            }

            public void visitFrame(int var1, int var2, @MaybeNull Object[] var3, int var4, @MaybeNull Object[] var5) {
               this.stackMapFrameHandler.translateFrame(this.methodVisitor, var1, var2, var3, var4, var5);
            }

            public void visitIincInsn(int var1, int var2) {
               OffsetMapping.Target var3 = (OffsetMapping.Target)this.offsetMappings.get(var1);
               if (var3 != null) {
                  this.methodSizeHandler.requireStackSizePadding(var3.resolveIncrement(var2).apply(this.mv, this.implementationContext).getMaximalSize());
               } else {
                  this.mv.visitIincInsn(this.argumentHandler.mapped(var1), var2);
               }

            }

            public void visitInsn(int var1) {
               switch (var1) {
                  case 172:
                     this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(54, 21, StackSize.SINGLE));
                     break;
                  case 173:
                     this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(55, 22, StackSize.DOUBLE));
                     break;
                  case 174:
                     this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(56, 23, StackSize.SINGLE));
                     break;
                  case 175:
                     this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(57, 24, StackSize.DOUBLE));
                     break;
                  case 176:
                     this.methodSizeHandler.requireLocalVariableLength(((StackAwareMethodVisitor)this.mv).drainStack(58, 25, StackSize.SINGLE));
                     break;
                  case 177:
                     ((StackAwareMethodVisitor)this.mv).drainStack();
                     break;
                  default:
                     this.mv.visitInsn(var1);
                     return;
               }

               this.mv.visitJumpInsn(167, this.endOfMethod);
            }

            public void visitMaxs(int var1, int var2) {
               this.methodSizeHandler.recordMaxima(var1, var2);
            }

            public void visitParameter(String var1, int var2) {
            }

            @MaybeNull
            public AnnotationVisitor visitParameterAnnotation(int var1, String var2, boolean var3) {
               return Advice.Dispatcher.IGNORE_ANNOTATION;
            }

            @MaybeNull
            public AnnotationVisitor visitTypeAnnotation(int var1, @MaybeNull TypePath var2, String var3, boolean var4) {
               return Advice.Dispatcher.IGNORE_ANNOTATION;
            }

            public void visitVarInsn(int var1, int var2) {
               OffsetMapping.Target var3 = (OffsetMapping.Target)this.offsetMappings.get(var2);
               if (var3 != null) {
                  StackSize var4;
                  StackManipulation var5;
                  switch (var1) {
                     case 21:
                     case 23:
                     case 25:
                        var5 = var3.resolveRead();
                        var4 = StackSize.SINGLE;
                        break;
                     case 22:
                     case 24:
                        var5 = var3.resolveRead();
                        var4 = StackSize.DOUBLE;
                        break;
                     default:
                        switch (var1) {
                           case 54:
                           case 55:
                           case 56:
                           case 57:
                           case 58:
                              var5 = var3.resolveWrite();
                              var4 = StackSize.ZERO;
                              break;
                           default:
                              StringBuilder var6 = new StringBuilder();
                              var6.append("Unexpected opcode: ");
                              var6.append(var1);
                              throw new IllegalStateException(var6.toString());
                        }
                  }

                  this.methodSizeHandler.requireStackSizePadding(var5.apply(this.mv, this.implementationContext).getMaximalSize() - var4.getSize());
               } else {
                  this.mv.visitVarInsn(var1, this.argumentHandler.mapped(var2));
               }

            }
         }

         protected abstract static class Resolved extends Resolved.AbstractBase {
            protected final ClassReader classReader;

            protected Resolved(MethodDescription.InDefinedShape var1, PostProcessor var2, List<? extends OffsetMapping.Factory<?>> var3, TypeDescription var4, TypeDescription var5, int var6, ClassReader var7) {
               super(var1, var2, var3, var4, var5, var6, Advice.OffsetMapping.Factory.AdviceType.INLINING);
               this.classReader = var7;
            }

            protected abstract MethodVisitor apply(MethodVisitor var1, Implementation.Context var2, Assigner var3, ArgumentHandler.ForInstrumentedMethod var4, MethodSizeHandler.ForInstrumentedMethod var5, StackMapFrameHandler.ForInstrumentedMethod var6, TypeDescription var7, MethodDescription var8, SuppressionHandler.Bound var9, RelocationHandler.Bound var10, StackManipulation var11);

            protected abstract Map<Integer, TypeDefinition> resolveInitializationTypes(ArgumentHandler var1);

            protected class AdviceMethodInliner extends ClassVisitor implements Bound {
               protected final ArgumentHandler.ForInstrumentedMethod argumentHandler;
               protected final Assigner assigner;
               protected final ClassReader classReader;
               protected final StackManipulation exceptionHandler;
               protected final Implementation.Context implementationContext;
               protected final MethodDescription instrumentedMethod;
               protected final TypeDescription instrumentedType;
               protected final List<Label> labels;
               protected final MethodSizeHandler.ForInstrumentedMethod methodSizeHandler;
               protected final MethodVisitor methodVisitor;
               protected final RelocationHandler.Bound relocationHandler;
               protected final StackMapFrameHandler.ForInstrumentedMethod stackMapFrameHandler;
               protected final SuppressionHandler.Bound suppressionHandler;
               final Resolved this$0;

               protected AdviceMethodInliner(Resolved var1, TypeDescription var2, MethodDescription var3, MethodVisitor var4, Implementation.Context var5, Assigner var6, ArgumentHandler.ForInstrumentedMethod var7, MethodSizeHandler.ForInstrumentedMethod var8, StackMapFrameHandler.ForInstrumentedMethod var9, SuppressionHandler.Bound var10, RelocationHandler.Bound var11, StackManipulation var12, ClassReader var13) {
                  super(OpenedClassReader.ASM_API);
                  this.this$0 = var1;
                  this.instrumentedType = var2;
                  this.instrumentedMethod = var3;
                  this.methodVisitor = var4;
                  this.implementationContext = var5;
                  this.assigner = var6;
                  this.argumentHandler = var7;
                  this.methodSizeHandler = var8;
                  this.stackMapFrameHandler = var9;
                  this.suppressionHandler = var10;
                  this.relocationHandler = var11;
                  this.exceptionHandler = var12;
                  this.classReader = var13;
                  this.labels = new ArrayList();
               }

               public void apply() {
                  this.classReader.accept(this, this.stackMapFrameHandler.getReaderHint() | 2);
               }

               public void initialize() {
                  Map.Entry var2;
                  for(Iterator var1 = this.this$0.resolveInitializationTypes(this.argumentHandler).entrySet().iterator(); var1.hasNext(); this.methodSizeHandler.requireStackSize(((TypeDefinition)var2.getValue()).getStackSize().getSize())) {
                     var2 = (Map.Entry)var1.next();
                     if (!((TypeDefinition)var2.getValue()).represents(Boolean.TYPE) && !((TypeDefinition)var2.getValue()).represents(Byte.TYPE) && !((TypeDefinition)var2.getValue()).represents(Short.TYPE) && !((TypeDefinition)var2.getValue()).represents(Character.TYPE) && !((TypeDefinition)var2.getValue()).represents(Integer.TYPE)) {
                        if (((TypeDefinition)var2.getValue()).represents(Long.TYPE)) {
                           this.methodVisitor.visitInsn(9);
                           this.methodVisitor.visitVarInsn(55, (Integer)var2.getKey());
                        } else if (((TypeDefinition)var2.getValue()).represents(Float.TYPE)) {
                           this.methodVisitor.visitInsn(11);
                           this.methodVisitor.visitVarInsn(56, (Integer)var2.getKey());
                        } else if (((TypeDefinition)var2.getValue()).represents(Double.TYPE)) {
                           this.methodVisitor.visitInsn(14);
                           this.methodVisitor.visitVarInsn(57, (Integer)var2.getKey());
                        } else {
                           this.methodVisitor.visitInsn(1);
                           this.methodVisitor.visitVarInsn(58, (Integer)var2.getKey());
                        }
                     } else {
                        this.methodVisitor.visitInsn(3);
                        this.methodVisitor.visitVarInsn(54, (Integer)var2.getKey());
                     }
                  }

               }

               public void prepare() {
                  this.classReader.accept(new ExceptionTableExtractor(this), 6);
                  this.suppressionHandler.onPrepare(this.methodVisitor);
               }

               @MaybeNull
               public MethodVisitor visitMethod(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull String[] var5) {
                  Object var6;
                  if (this.this$0.adviceMethod.getInternalName().equals(var2) && this.this$0.adviceMethod.getDescriptor().equals(var3)) {
                     var6 = new ExceptionTableSubstitutor(this, this.this$0.apply(this.methodVisitor, this.implementationContext, this.assigner, this.argumentHandler, this.methodSizeHandler, this.stackMapFrameHandler, this.instrumentedType, this.instrumentedMethod, this.suppressionHandler, this.relocationHandler, this.exceptionHandler));
                  } else {
                     var6 = Advice.Dispatcher.IGNORE_METHOD;
                  }

                  return (MethodVisitor)var6;
               }

               protected class ExceptionTableCollector extends MethodVisitor {
                  private final MethodVisitor methodVisitor;
                  final AdviceMethodInliner this$1;

                  protected ExceptionTableCollector(AdviceMethodInliner var1, MethodVisitor var2) {
                     super(OpenedClassReader.ASM_API);
                     this.this$1 = var1;
                     this.methodVisitor = var2;
                  }

                  @MaybeNull
                  public AnnotationVisitor visitTryCatchAnnotation(int var1, @MaybeNull TypePath var2, String var3, boolean var4) {
                     return this.methodVisitor.visitTryCatchAnnotation(var1, var2, var3, var4);
                  }

                  public void visitTryCatchBlock(Label var1, Label var2, Label var3, @MaybeNull String var4) {
                     this.methodVisitor.visitTryCatchBlock(var1, var2, var3, var4);
                     this.this$1.labels.addAll(Arrays.asList(var1, var2, var3));
                  }
               }

               protected class ExceptionTableExtractor extends ClassVisitor {
                  final AdviceMethodInliner this$1;

                  protected ExceptionTableExtractor(AdviceMethodInliner var1) {
                     super(OpenedClassReader.ASM_API);
                     this.this$1 = var1;
                  }

                  @MaybeNull
                  public MethodVisitor visitMethod(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull String[] var5) {
                     Object var6;
                     if (this.this$1.this$0.adviceMethod.getInternalName().equals(var2) && this.this$1.this$0.adviceMethod.getDescriptor().equals(var3)) {
                        AdviceMethodInliner var7 = this.this$1;
                        var6 = var7.new ExceptionTableCollector(var7, var7.methodVisitor);
                     } else {
                        var6 = Advice.Dispatcher.IGNORE_METHOD;
                     }

                     return (MethodVisitor)var6;
                  }
               }

               protected class ExceptionTableSubstitutor extends MethodVisitor {
                  private int index;
                  private final Map<Label, Label> substitutions;
                  final AdviceMethodInliner this$1;

                  protected ExceptionTableSubstitutor(AdviceMethodInliner var1, MethodVisitor var2) {
                     super(OpenedClassReader.ASM_API, var2);
                     this.this$1 = var1;
                     this.substitutions = new IdentityHashMap();
                  }

                  private Label resolve(Label var1) {
                     Label var2 = (Label)this.substitutions.get(var1);
                     if (var2 != null) {
                        var1 = var2;
                     }

                     return var1;
                  }

                  private Label[] resolve(Label[] var1) {
                     Label[] var5 = new Label[var1.length];
                     int var4 = var1.length;
                     int var3 = 0;

                     for(int var2 = 0; var3 < var4; ++var2) {
                        var5[var2] = this.resolve(var1[var3]);
                        ++var3;
                     }

                     return var5;
                  }

                  public void visitJumpInsn(int var1, Label var2) {
                     super.visitJumpInsn(var1, this.resolve(var2));
                  }

                  public void visitLabel(Label var1) {
                     super.visitLabel(this.resolve(var1));
                  }

                  public void visitLookupSwitchInsn(Label var1, int[] var2, Label[] var3) {
                     super.visitLookupSwitchInsn(this.resolve(var1), var2, this.resolve(var3));
                  }

                  public void visitTableSwitchInsn(int var1, int var2, Label var3, Label... var4) {
                     super.visitTableSwitchInsn(var1, var2, var3, this.resolve(var4));
                  }

                  @MaybeNull
                  public AnnotationVisitor visitTryCatchAnnotation(int var1, @MaybeNull TypePath var2, String var3, boolean var4) {
                     return Advice.Dispatcher.IGNORE_ANNOTATION;
                  }

                  public void visitTryCatchBlock(Label var1, Label var2, Label var3, String var4) {
                     Map var6 = this.substitutions;
                     List var9 = this.this$1.labels;
                     int var5 = this.index++;
                     var6.put(var1, var9.get(var5));
                     Map var7 = this.substitutions;
                     var9 = this.this$1.labels;
                     var5 = this.index++;
                     var7.put(var2, var9.get(var5));
                     List var8 = this.this$1.labels;
                     var5 = this.index++;
                     var1 = (Label)var8.get(var5);
                     this.substitutions.put(var3, var1);
                     ((CodeTranslationVisitor)this.mv).propagateHandler(var1);
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected abstract static class ForMethodEnter extends Resolved implements Resolved.ForMethodEnter {
               private final Map<String, TypeDefinition> namedTypes;
               private final boolean prependLineNumber;

               protected ForMethodEnter(MethodDescription.InDefinedShape var1, PostProcessor var2, Map<String, TypeDefinition> var3, List<? extends OffsetMapping.Factory<?>> var4, TypeDefinition var5, ClassReader var6) {
                  super(var1, var2, CompoundList.of(Arrays.asList(Advice.OffsetMapping.ForArgument.Unresolved.Factory.INSTANCE, Advice.OffsetMapping.ForAllArguments.Factory.INSTANCE, Advice.OffsetMapping.ForThisReference.Factory.INSTANCE, Advice.OffsetMapping.ForField.Unresolved.Factory.INSTANCE, Advice.OffsetMapping.ForFieldHandle.Unresolved.ReaderFactory.INSTANCE, Advice.OffsetMapping.ForFieldHandle.Unresolved.WriterFactory.INSTANCE, Advice.OffsetMapping.ForOrigin.Factory.INSTANCE, Advice.OffsetMapping.ForSelfCallHandle.Factory.INSTANCE, Advice.OffsetMapping.ForUnusedValue.Factory.INSTANCE, Advice.OffsetMapping.ForStubValue.INSTANCE, Advice.OffsetMapping.ForThrowable.Factory.INSTANCE, Advice.OffsetMapping.ForExitValue.Factory.of(var5), new OffsetMapping.ForLocalValue.Factory(var3), new OffsetMapping.Factory.Illegal(Thrown.class), new OffsetMapping.Factory.Illegal(Enter.class), new OffsetMapping.Factory.Illegal(Return.class)), var4), (TypeDescription)var1.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.SUPPRESS_ENTER).resolve(TypeDescription.class), (TypeDescription)var1.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.SKIP_ON).resolve(TypeDescription.class), (Integer)var1.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.SKIP_ON_INDEX).resolve(Integer.class), var6);
                  this.namedTypes = var3;
                  this.prependLineNumber = (Boolean)var1.getDeclaredAnnotations().ofType(OnMethodEnter.class).getValue(Advice.PREPEND_LINE_NUMBER).resolve(Boolean.class);
               }

               protected static Resolved.ForMethodEnter of(MethodDescription.InDefinedShape var0, PostProcessor var1, Map<String, TypeDefinition> var2, List<? extends OffsetMapping.Factory<?>> var3, TypeDefinition var4, ClassReader var5, boolean var6) {
                  Object var7;
                  if (var6) {
                     var7 = new WithRetainedEnterType(var0, var1, var2, var3, var4, var5);
                  } else {
                     var7 = new WithDiscardedEnterType(var0, var1, var2, var3, var4, var5);
                  }

                  return (Resolved.ForMethodEnter)var7;
               }

               protected MethodVisitor apply(MethodVisitor var1, Implementation.Context var2, Assigner var3, ArgumentHandler.ForInstrumentedMethod var4, MethodSizeHandler.ForInstrumentedMethod var5, StackMapFrameHandler.ForInstrumentedMethod var6, TypeDescription var7, MethodDescription var8, SuppressionHandler.Bound var9, RelocationHandler.Bound var10, StackManipulation var11) {
                  return this.doApply(var1, var2, var3, var4.bindEnter(this.adviceMethod), var5.bindEnter(this.adviceMethod), var6.bindEnter(this.adviceMethod), var7, var8, var9, var10, var11);
               }

               public Bound bind(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, Assigner var5, ArgumentHandler.ForInstrumentedMethod var6, MethodSizeHandler.ForInstrumentedMethod var7, StackMapFrameHandler.ForInstrumentedMethod var8, StackManipulation var9, RelocationHandler.Relocation var10) {
                  return new AdviceMethodInliner(this, var1, var2, var3, var4, var5, var6, var7, var8, this.suppressionHandler.bind(var9), this.relocationHandler.bind(var2, var10), var9, this.classReader);
               }

               protected MethodVisitor doApply(MethodVisitor var1, Implementation.Context var2, Assigner var3, ArgumentHandler.ForAdvice var4, MethodSizeHandler.ForAdvice var5, StackMapFrameHandler.ForAdvice var6, TypeDescription var7, MethodDescription var8, SuppressionHandler.Bound var9, RelocationHandler.Bound var10, StackManipulation var11) {
                  HashMap var14 = new HashMap();
                  Iterator var12 = this.offsetMappings.entrySet().iterator();

                  while(var12.hasNext()) {
                     Map.Entry var13 = (Map.Entry)var12.next();
                     var14.put(var13.getKey(), ((OffsetMapping)var13.getValue()).resolve(var7, var8, var3, var4, Advice.OffsetMapping.Sort.ENTER));
                  }

                  return new CodeTranslationVisitor(var1, var2, var4, var5, var6, var7, var8, var3, this.adviceMethod, var14, var9, var10, var11, this.postProcessor, false);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (!super.equals(var1)) {
                     return false;
                  } else if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     boolean var2 = this.prependLineNumber;
                     ForMethodEnter var3 = (ForMethodEnter)var1;
                     if (var2 != var3.prependLineNumber) {
                        return false;
                     } else {
                        return this.namedTypes.equals(var3.namedTypes);
                     }
                  }
               }

               public TypeDefinition getActualAdviceType() {
                  return this.adviceMethod.getReturnType();
               }

               public Map<String, TypeDefinition> getNamedTypes() {
                  return this.namedTypes;
               }

               public int hashCode() {
                  return (super.hashCode() * 31 + this.namedTypes.hashCode()) * 31 + this.prependLineNumber;
               }

               public boolean isPrependLineNumber() {
                  return this.prependLineNumber;
               }

               protected Map<Integer, TypeDefinition> resolveInitializationTypes(ArgumentHandler var1) {
                  TreeMap var2 = new TreeMap();
                  Iterator var4 = this.namedTypes.entrySet().iterator();

                  while(var4.hasNext()) {
                     Map.Entry var3 = (Map.Entry)var4.next();
                     var2.put(var1.named((String)var3.getKey()), var3.getValue());
                  }

                  return var2;
               }

               protected static class WithDiscardedEnterType extends ForMethodEnter {
                  protected WithDiscardedEnterType(MethodDescription.InDefinedShape var1, PostProcessor var2, Map<String, TypeDefinition> var3, List<? extends OffsetMapping.Factory<?>> var4, TypeDefinition var5, ClassReader var6) {
                     super(var1, var2, var3, var4, var5, var6);
                  }

                  protected MethodVisitor doApply(MethodVisitor var1, Implementation.Context var2, Assigner var3, ArgumentHandler.ForAdvice var4, MethodSizeHandler.ForAdvice var5, StackMapFrameHandler.ForAdvice var6, TypeDescription var7, MethodDescription var8, SuppressionHandler.Bound var9, RelocationHandler.Bound var10, StackManipulation var11) {
                     var5.requireLocalVariableLengthPadding(this.adviceMethod.getReturnType().getStackSize().getSize());
                     return super.doApply(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
                  }

                  public TypeDefinition getAdviceType() {
                     return TypeDescription.ForLoadedType.of(Void.TYPE);
                  }
               }

               protected static class WithRetainedEnterType extends ForMethodEnter {
                  protected WithRetainedEnterType(MethodDescription.InDefinedShape var1, PostProcessor var2, Map<String, TypeDefinition> var3, List<? extends OffsetMapping.Factory<?>> var4, TypeDefinition var5, ClassReader var6) {
                     super(var1, var2, var3, var4, var5, var6);
                  }

                  public TypeDefinition getAdviceType() {
                     return this.adviceMethod.getReturnType();
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected abstract static class ForMethodExit extends Resolved implements Resolved.ForMethodExit {
               private final boolean backupArguments;
               private final Map<String, TypeDefinition> uninitializedNamedTypes;

               protected ForMethodExit(MethodDescription.InDefinedShape var1, PostProcessor var2, Map<String, TypeDefinition> var3, Map<String, TypeDefinition> var4, List<? extends OffsetMapping.Factory<?>> var5, ClassReader var6, TypeDefinition var7) {
                  super(var1, var2, CompoundList.of(Arrays.asList(Advice.OffsetMapping.ForArgument.Unresolved.Factory.INSTANCE, Advice.OffsetMapping.ForAllArguments.Factory.INSTANCE, Advice.OffsetMapping.ForThisReference.Factory.INSTANCE, Advice.OffsetMapping.ForField.Unresolved.Factory.INSTANCE, Advice.OffsetMapping.ForFieldHandle.Unresolved.ReaderFactory.INSTANCE, Advice.OffsetMapping.ForFieldHandle.Unresolved.WriterFactory.INSTANCE, Advice.OffsetMapping.ForOrigin.Factory.INSTANCE, Advice.OffsetMapping.ForSelfCallHandle.Factory.INSTANCE, Advice.OffsetMapping.ForUnusedValue.Factory.INSTANCE, Advice.OffsetMapping.ForStubValue.INSTANCE, Advice.OffsetMapping.ForEnterValue.Factory.of(var7), Advice.OffsetMapping.ForExitValue.Factory.of(var1.getReturnType()), new OffsetMapping.ForLocalValue.Factory(var3), Advice.OffsetMapping.ForReturnValue.Factory.INSTANCE, Advice.OffsetMapping.ForThrowable.Factory.of(var1)), var5), (TypeDescription)var1.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.SUPPRESS_EXIT).resolve(TypeDescription.class), (TypeDescription)var1.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.REPEAT_ON).resolve(TypeDescription.class), (Integer)var1.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.REPEAT_ON_INDEX).resolve(Integer.class), var6);
                  this.uninitializedNamedTypes = var4;
                  this.backupArguments = (Boolean)var1.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.BACKUP_ARGUMENTS).resolve(Boolean.class);
               }

               private MethodVisitor doApply(MethodVisitor var1, Implementation.Context var2, Assigner var3, ArgumentHandler.ForAdvice var4, MethodSizeHandler.ForAdvice var5, StackMapFrameHandler.ForAdvice var6, TypeDescription var7, MethodDescription var8, SuppressionHandler.Bound var9, RelocationHandler.Bound var10, StackManipulation var11) {
                  HashMap var12 = new HashMap();
                  Iterator var14 = this.offsetMappings.entrySet().iterator();

                  while(var14.hasNext()) {
                     Map.Entry var13 = (Map.Entry)var14.next();
                     var12.put(var13.getKey(), ((OffsetMapping)var13.getValue()).resolve(var7, var8, var3, var4, Advice.OffsetMapping.Sort.EXIT));
                  }

                  return new CodeTranslationVisitor(var1, var2, var4, var5, var6, var7, var8, var3, this.adviceMethod, var12, var9, var10, var11, this.postProcessor, true);
               }

               protected static Resolved.ForMethodExit of(MethodDescription.InDefinedShape var0, PostProcessor var1, Map<String, TypeDefinition> var2, Map<String, TypeDefinition> var3, List<? extends OffsetMapping.Factory<?>> var4, ClassReader var5, TypeDefinition var6) {
                  TypeDescription var7 = (TypeDescription)var0.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.ON_THROWABLE).resolve(TypeDescription.class);
                  Object var8;
                  if (var7.represents(NoExceptionHandler.class)) {
                     var8 = new WithoutExceptionHandler(var0, var1, var2, var3, var4, var5, var6);
                  } else {
                     var8 = new WithExceptionHandler(var0, var1, var2, var3, var4, var5, var6, var7);
                  }

                  return (Resolved.ForMethodExit)var8;
               }

               protected MethodVisitor apply(MethodVisitor var1, Implementation.Context var2, Assigner var3, ArgumentHandler.ForInstrumentedMethod var4, MethodSizeHandler.ForInstrumentedMethod var5, StackMapFrameHandler.ForInstrumentedMethod var6, TypeDescription var7, MethodDescription var8, SuppressionHandler.Bound var9, RelocationHandler.Bound var10, StackManipulation var11) {
                  return this.doApply(var1, var2, var3, var4.bindExit(this.adviceMethod, this.getThrowable().represents(NoExceptionHandler.class)), var5.bindExit(this.adviceMethod), var6.bindExit(this.adviceMethod), var7, var8, var9, var10, var11);
               }

               public Bound bind(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, Assigner var5, ArgumentHandler.ForInstrumentedMethod var6, MethodSizeHandler.ForInstrumentedMethod var7, StackMapFrameHandler.ForInstrumentedMethod var8, StackManipulation var9, RelocationHandler.Relocation var10) {
                  return new AdviceMethodInliner(this, var1, var2, var3, var4, var5, var6, var7, var8, this.suppressionHandler.bind(var9), this.relocationHandler.bind(var2, var10), var9, this.classReader);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (!super.equals(var1)) {
                     return false;
                  } else if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     boolean var2 = this.backupArguments;
                     ForMethodExit var3 = (ForMethodExit)var1;
                     if (var2 != var3.backupArguments) {
                        return false;
                     } else {
                        return this.uninitializedNamedTypes.equals(var3.uninitializedNamedTypes);
                     }
                  }
               }

               public TypeDefinition getAdviceType() {
                  return this.adviceMethod.getReturnType();
               }

               public ArgumentHandler.Factory getArgumentHandlerFactory() {
                  ArgumentHandler.Factory var1;
                  if (this.backupArguments) {
                     var1 = Advice.ArgumentHandler.Factory.COPYING;
                  } else {
                     var1 = Advice.ArgumentHandler.Factory.SIMPLE;
                  }

                  return var1;
               }

               public Map<String, TypeDefinition> getNamedTypes() {
                  return this.uninitializedNamedTypes;
               }

               public int hashCode() {
                  return (super.hashCode() * 31 + this.uninitializedNamedTypes.hashCode()) * 31 + this.backupArguments;
               }

               protected Map<Integer, TypeDefinition> resolveInitializationTypes(ArgumentHandler var1) {
                  TreeMap var3 = new TreeMap();
                  Iterator var2 = this.uninitializedNamedTypes.entrySet().iterator();

                  while(var2.hasNext()) {
                     Map.Entry var4 = (Map.Entry)var2.next();
                     var3.put(var1.named((String)var4.getKey()), var4.getValue());
                  }

                  if (!this.adviceMethod.getReturnType().represents(Void.TYPE)) {
                     var3.put(var1.exit(), this.adviceMethod.getReturnType());
                  }

                  return var3;
               }

               @HashCodeAndEqualsPlugin.Enhance
               protected static class WithExceptionHandler extends ForMethodExit {
                  private final TypeDescription throwable;

                  protected WithExceptionHandler(MethodDescription.InDefinedShape var1, PostProcessor var2, Map<String, TypeDefinition> var3, Map<String, TypeDefinition> var4, List<? extends OffsetMapping.Factory<?>> var5, ClassReader var6, TypeDefinition var7, TypeDescription var8) {
                     super(var1, var2, var3, var4, var5, var6, var7);
                     this.throwable = var8;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (!super.equals(var1)) {
                        return false;
                     } else if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.throwable.equals(((WithExceptionHandler)var1).throwable);
                     }
                  }

                  public TypeDescription getThrowable() {
                     return this.throwable;
                  }

                  public int hashCode() {
                     return super.hashCode() * 31 + this.throwable.hashCode();
                  }
               }

               protected static class WithoutExceptionHandler extends ForMethodExit {
                  protected WithoutExceptionHandler(MethodDescription.InDefinedShape var1, PostProcessor var2, Map<String, TypeDefinition> var3, Map<String, TypeDefinition> var4, List<? extends OffsetMapping.Factory<?>> var5, ClassReader var6, TypeDefinition var7) {
                     super(var1, var2, var3, var4, var5, var6, var7);
                  }

                  public TypeDescription getThrowable() {
                     return Advice.NoExceptionHandler.DESCRIPTION;
                  }
               }
            }
         }
      }

      public interface RelocationHandler {
         Bound bind(MethodDescription var1, Relocation var2);

         public interface Bound {
            int NO_REQUIRED_SIZE = 0;

            int apply(MethodVisitor var1, Implementation.Context var2, int var3);
         }

         public static enum Disabled implements RelocationHandler, Bound {
            private static final Disabled[] $VALUES;
            INSTANCE;

            static {
               Disabled var0 = new Disabled("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Disabled[]{var0};
            }

            public int apply(MethodVisitor var1, Implementation.Context var2, int var3) {
               return 0;
            }

            public Bound bind(MethodDescription var1, Relocation var2) {
               return this;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForType implements RelocationHandler {
            private final int index;
            private final TypeDescription typeDescription;

            protected ForType(TypeDescription var1, int var2) {
               this.typeDescription = var1;
               this.index = var2;
            }

            protected static RelocationHandler of(TypeDescription var0, int var1, TypeDefinition var2) {
               if (var1 >= 0) {
                  if (!var2.isArray()) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append(var2);
                     var3.append(" is not an array type but an index for a relocation is defined");
                     throw new IllegalStateException(var3.toString());
                  }

                  var2 = var2.getComponentType();
               }

               if (var0.represents(Void.TYPE)) {
                  return Advice.Dispatcher.RelocationHandler.Disabled.INSTANCE;
               } else if (var0.represents(OnDefaultValue.class)) {
                  return Advice.Dispatcher.RelocationHandler.ForValue.of(var2, var1, false);
               } else if (var0.represents(OnNonDefaultValue.class)) {
                  return Advice.Dispatcher.RelocationHandler.ForValue.of(var2, var1, true);
               } else if (!var0.isPrimitive() && !var2.isPrimitive()) {
                  return new ForType(var0, var1);
               } else {
                  throw new IllegalStateException("Cannot relocate execution by instance type for primitive type");
               }
            }

            public Bound bind(MethodDescription var1, Relocation var2) {
               return new Bound(this, var1, var2);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  int var2 = this.index;
                  ForType var3 = (ForType)var1;
                  if (var2 != var3.index) {
                     return false;
                  } else {
                     return this.typeDescription.equals(var3.typeDescription);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.index;
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class Bound implements Bound {
               private final MethodDescription instrumentedMethod;
               private final Relocation relocation;
               final ForType this$0;

               protected Bound(ForType var1, MethodDescription var2, Relocation var3) {
                  this.this$0 = var1;
                  this.instrumentedMethod = var2;
                  this.relocation = var3;
               }

               public int apply(MethodVisitor var1, Implementation.Context var2, int var3) {
                  if (!this.instrumentedMethod.isConstructor()) {
                     var1.visitVarInsn(25, var3);
                     Label var4 = new Label();
                     if (this.this$0.index < 0) {
                        var3 = 0;
                     } else {
                        var1.visitJumpInsn(198, var4);
                        var1.visitVarInsn(25, var3);
                        var3 = IntegerConstant.forValue(this.this$0.index).apply(var1, var2).getMaximalSize() + 1;
                        var1.visitInsn(50);
                     }

                     var1.visitTypeInsn(193, this.this$0.typeDescription.getInternalName());
                     var1.visitJumpInsn(153, var4);
                     this.relocation.apply(var1);
                     var1.visitLabel(var4);
                     return var3;
                  } else {
                     StringBuilder var5 = new StringBuilder();
                     var5.append("Cannot skip code execution from constructor: ");
                     var5.append(this.instrumentedMethod);
                     throw new IllegalStateException(var5.toString());
                  }
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     MethodDescription var2 = this.instrumentedMethod;
                     Bound var3 = (Bound)var1;
                     if (!var2.equals(var3.instrumentedMethod)) {
                        return false;
                     } else if (!this.relocation.equals(var3.relocation)) {
                        return false;
                     } else {
                        return this.this$0.equals(var3.this$0);
                     }
                  }
               }

               public int hashCode() {
                  return ((this.getClass().hashCode() * 31 + this.instrumentedMethod.hashCode()) * 31 + this.relocation.hashCode()) * 31 + this.this$0.hashCode();
               }
            }
         }

         public static enum ForValue {
            private static final ForValue[] $VALUES;
            BOOLEAN,
            BYTE,
            CHARACTER,
            DOUBLE,
            FLOAT,
            INTEGER,
            LONG,
            REFERENCE,
            SHORT;

            private final int arrayLoad;
            private final int defaultJump;
            private final int load;
            private final int nonDefaultJump;
            private final int requiredSize;

            static {
               ForValue var7 = new ForValue("BOOLEAN", 0, 21, 51, 154, 153, 0) {
                  protected void convertValue(MethodVisitor var1) {
                  }
               };
               BOOLEAN = var7;
               ForValue var5 = new ForValue("BYTE", 1, 21, 51, 154, 153, 0) {
                  protected void convertValue(MethodVisitor var1) {
                  }
               };
               BYTE = var5;
               ForValue var6 = new ForValue("SHORT", 2, 21, 53, 154, 153, 0) {
                  protected void convertValue(MethodVisitor var1) {
                  }
               };
               SHORT = var6;
               ForValue var2 = new ForValue("CHARACTER", 3, 21, 52, 154, 153, 0) {
                  protected void convertValue(MethodVisitor var1) {
                  }
               };
               CHARACTER = var2;
               ForValue var4 = new ForValue("INTEGER", 4, 21, 46, 154, 153, 0) {
                  protected void convertValue(MethodVisitor var1) {
                  }
               };
               INTEGER = var4;
               ForValue var0 = new ForValue("LONG", 5, 22, 47, 154, 153, 0) {
                  protected void convertValue(MethodVisitor var1) {
                     var1.visitInsn(136);
                  }
               };
               LONG = var0;
               ForValue var3 = new ForValue("FLOAT", 6, 23, 48, 154, 153, 2) {
                  protected void convertValue(MethodVisitor var1) {
                     var1.visitInsn(11);
                     var1.visitInsn(149);
                  }
               };
               FLOAT = var3;
               ForValue var1 = new ForValue("DOUBLE", 7, 24, 49, 154, 153, 4) {
                  protected void convertValue(MethodVisitor var1) {
                     var1.visitInsn(14);
                     var1.visitInsn(151);
                  }
               };
               DOUBLE = var1;
               ForValue var8 = new ForValue("REFERENCE", 8, 25, 50, 199, 198, 0) {
                  protected void convertValue(MethodVisitor var1) {
                  }
               };
               REFERENCE = var8;
               $VALUES = new ForValue[]{var7, var5, var6, var2, var4, var0, var3, var1, var8};
            }

            private ForValue(int var3, int var4, int var5, int var6, int var7) {
               this.load = var3;
               this.arrayLoad = var4;
               this.defaultJump = var5;
               this.nonDefaultJump = var6;
               this.requiredSize = var7;
            }

            // $FF: synthetic method
            ForValue(int var3, int var4, int var5, int var6, int var7, Object var8) {
               this(var3, var4, var5, var6, var7);
            }

            protected static RelocationHandler of(TypeDefinition var0, int var1, boolean var2) {
               ForValue var3;
               if (var0.represents(Boolean.TYPE)) {
                  var3 = BOOLEAN;
               } else if (var0.represents(Byte.TYPE)) {
                  var3 = BYTE;
               } else if (var0.represents(Short.TYPE)) {
                  var3 = SHORT;
               } else if (var0.represents(Character.TYPE)) {
                  var3 = CHARACTER;
               } else if (var0.represents(Integer.TYPE)) {
                  var3 = INTEGER;
               } else if (var0.represents(Long.TYPE)) {
                  var3 = LONG;
               } else if (var0.represents(Float.TYPE)) {
                  var3 = FLOAT;
               } else if (var0.represents(Double.TYPE)) {
                  var3 = DOUBLE;
               } else {
                  if (var0.represents(Void.TYPE)) {
                     throw new IllegalStateException("Cannot skip on default value for void return type");
                  }

                  var3 = REFERENCE;
               }

               Object var4;
               if (var2) {
                  var4 = var3.new OfNonDefault(var3, var1);
               } else {
                  var4 = var3.new OfDefault(var3, var1);
               }

               return (RelocationHandler)var4;
            }

            protected abstract void convertValue(MethodVisitor var1);

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class Bound implements Bound {
               private final int index;
               private final MethodDescription instrumentedMethod;
               private final boolean inverted;
               private final Relocation relocation;
               final ForValue this$0;

               protected Bound(ForValue var1, MethodDescription var2, Relocation var3, int var4, boolean var5) {
                  this.this$0 = var1;
                  this.instrumentedMethod = var2;
                  this.relocation = var3;
                  this.index = var4;
                  this.inverted = var5;
               }

               public int apply(MethodVisitor var1, Implementation.Context var2, int var3) {
                  if (!this.instrumentedMethod.isConstructor()) {
                     Label var5 = new Label();
                     int var4;
                     if (this.index < 0) {
                        var4 = this.this$0.requiredSize;
                        var1.visitVarInsn(this.this$0.load, var3);
                        var3 = var4;
                     } else {
                        var1.visitVarInsn(25, var3);
                        var1.visitJumpInsn(198, var5);
                        var1.visitVarInsn(25, var3);
                        var3 = Math.max(this.this$0.requiredSize, IntegerConstant.forValue(this.index).apply(var1, var2).getMaximalSize() + 1);
                        var1.visitInsn(this.this$0.arrayLoad);
                     }

                     this.this$0.convertValue(var1);
                     if (this.inverted) {
                        var4 = this.this$0.nonDefaultJump;
                     } else {
                        var4 = this.this$0.defaultJump;
                     }

                     var1.visitJumpInsn(var4, var5);
                     this.relocation.apply(var1);
                     var1.visitLabel(var5);
                     return var3;
                  } else {
                     StringBuilder var6 = new StringBuilder();
                     var6.append("Cannot skip code execution from constructor: ");
                     var6.append(this.instrumentedMethod);
                     throw new IllegalStateException(var6.toString());
                  }
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     int var2 = this.index;
                     Bound var3 = (Bound)var1;
                     if (var2 != var3.index) {
                        return false;
                     } else if (this.inverted != var3.inverted) {
                        return false;
                     } else if (!this.this$0.equals(var3.this$0)) {
                        return false;
                     } else if (!this.instrumentedMethod.equals(var3.instrumentedMethod)) {
                        return false;
                     } else {
                        return this.relocation.equals(var3.relocation);
                     }
                  }
               }

               public int hashCode() {
                  return ((((this.getClass().hashCode() * 31 + this.instrumentedMethod.hashCode()) * 31 + this.relocation.hashCode()) * 31 + this.index) * 31 + this.inverted) * 31 + this.this$0.hashCode();
               }
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class OfDefault implements RelocationHandler {
               private final int index;
               final ForValue this$0;

               public OfDefault(ForValue var1, int var2) {
                  this.this$0 = var1;
                  this.index = var2;
               }

               public Bound bind(MethodDescription var1, Relocation var2) {
                  return this.this$0.new Bound(this.this$0, var1, var2, this.index, false);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     int var2 = this.index;
                     OfDefault var3 = (OfDefault)var1;
                     if (var2 != var3.index) {
                        return false;
                     } else {
                        return this.this$0.equals(var3.this$0);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.index) * 31 + this.this$0.hashCode();
               }
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class OfNonDefault implements RelocationHandler {
               private final int index;
               final ForValue this$0;

               protected OfNonDefault(ForValue var1, int var2) {
                  this.this$0 = var1;
                  this.index = var2;
               }

               public Bound bind(MethodDescription var1, Relocation var2) {
                  return this.this$0.new Bound(this.this$0, var1, var2, this.index, true);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     int var2 = this.index;
                     OfNonDefault var3 = (OfNonDefault)var1;
                     if (var2 != var3.index) {
                        return false;
                     } else {
                        return this.this$0.equals(var3.this$0);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.index) * 31 + this.this$0.hashCode();
               }
            }
         }

         public interface Relocation {
            void apply(MethodVisitor var1);

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForLabel implements Relocation {
               private final Label label;

               public ForLabel(Label var1) {
                  this.label = var1;
               }

               public void apply(MethodVisitor var1) {
                  var1.visitJumpInsn(167, this.label);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.label.equals(((ForLabel)var1).label);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.label.hashCode();
               }
            }
         }
      }

      public interface Resolved extends Dispatcher {
         Bound bind(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, Assigner var5, ArgumentHandler.ForInstrumentedMethod var6, MethodSizeHandler.ForInstrumentedMethod var7, StackMapFrameHandler.ForInstrumentedMethod var8, StackManipulation var9, RelocationHandler.Relocation var10);

         Map<String, TypeDefinition> getNamedTypes();

         @HashCodeAndEqualsPlugin.Enhance
         public abstract static class AbstractBase implements Resolved {
            protected final MethodDescription.InDefinedShape adviceMethod;
            protected final Map<Integer, OffsetMapping> offsetMappings;
            protected final PostProcessor postProcessor;
            protected final RelocationHandler relocationHandler;
            protected final SuppressionHandler suppressionHandler;

            protected AbstractBase(MethodDescription.InDefinedShape var1, PostProcessor var2, List<? extends OffsetMapping.Factory<?>> var3, TypeDescription var4, TypeDescription var5, int var6, OffsetMapping.Factory.AdviceType var7) {
               this.adviceMethod = var1;
               this.postProcessor = var2;
               HashMap var9 = new HashMap();
               Iterator var17 = var3.iterator();

               while(var17.hasNext()) {
                  OffsetMapping.Factory var15 = (OffsetMapping.Factory)var17.next();
                  var9.put(TypeDescription.ForLoadedType.of(var15.getAnnotationType()), var15);
               }

               this.offsetMappings = new LinkedHashMap();

               int var8;
               Object var20;
               Map var21;
               for(Iterator var10 = var1.getParameters().iterator(); var10.hasNext(); var21.put(var8, var20)) {
                  ParameterDescription.InDefinedShape var11 = (ParameterDescription.InDefinedShape)var10.next();
                  OffsetMapping var16 = null;
                  Iterator var12 = var11.getDeclaredAnnotations().iterator();

                  while(var12.hasNext()) {
                     AnnotationDescription var18 = (AnnotationDescription)var12.next();
                     OffsetMapping.Factory var13 = (OffsetMapping.Factory)var9.get(var18.getAnnotationType());
                     if (var13 != null) {
                        OffsetMapping var19 = var13.make(var11, var18.prepare(var13.getAnnotationType()), var7);
                        if (var16 != null) {
                           StringBuilder var14 = new StringBuilder();
                           var14.append(var11);
                           var14.append(" is bound to both ");
                           var14.append(var19);
                           var14.append(" and ");
                           var14.append(var16);
                           throw new IllegalStateException(var14.toString());
                        }

                        var16 = var19;
                     }
                  }

                  var21 = this.offsetMappings;
                  var8 = var11.getOffset();
                  var20 = var16;
                  if (var16 == null) {
                     var20 = new OffsetMapping.ForArgument.Unresolved(var11);
                  }
               }

               this.suppressionHandler = Advice.Dispatcher.SuppressionHandler.Suppressing.of(var4);
               this.relocationHandler = Advice.Dispatcher.RelocationHandler.ForType.of(var5, var6, var1.getReturnType());
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  MethodDescription.InDefinedShape var2 = this.adviceMethod;
                  AbstractBase var3 = (AbstractBase)var1;
                  if (!var2.equals(var3.adviceMethod)) {
                     return false;
                  } else if (!this.postProcessor.equals(var3.postProcessor)) {
                     return false;
                  } else if (!this.offsetMappings.equals(var3.offsetMappings)) {
                     return false;
                  } else if (!this.suppressionHandler.equals(var3.suppressionHandler)) {
                     return false;
                  } else {
                     return this.relocationHandler.equals(var3.relocationHandler);
                  }
               }
            }

            public int hashCode() {
               return ((((this.getClass().hashCode() * 31 + this.adviceMethod.hashCode()) * 31 + this.postProcessor.hashCode()) * 31 + this.offsetMappings.hashCode()) * 31 + this.suppressionHandler.hashCode()) * 31 + this.relocationHandler.hashCode();
            }

            public boolean isAlive() {
               return true;
            }
         }

         public interface ForMethodEnter extends Resolved {
            TypeDefinition getActualAdviceType();

            boolean isPrependLineNumber();
         }

         public interface ForMethodExit extends Resolved {
            ArgumentHandler.Factory getArgumentHandlerFactory();

            TypeDescription getThrowable();
         }
      }

      public interface SuppressionHandler {
         Bound bind(StackManipulation var1);

         public interface Bound {
            void onEnd(MethodVisitor var1, Implementation.Context var2, MethodSizeHandler.ForAdvice var3, StackMapFrameHandler.ForAdvice var4, TypeDefinition var5);

            void onEndWithSkip(MethodVisitor var1, Implementation.Context var2, MethodSizeHandler.ForAdvice var3, StackMapFrameHandler.ForAdvice var4, TypeDefinition var5);

            void onPrepare(MethodVisitor var1);

            void onStart(MethodVisitor var1);
         }

         public static enum NoOp implements SuppressionHandler, Bound {
            private static final NoOp[] $VALUES;
            INSTANCE;

            static {
               NoOp var0 = new NoOp("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new NoOp[]{var0};
            }

            public Bound bind(StackManipulation var1) {
               return this;
            }

            public void onEnd(MethodVisitor var1, Implementation.Context var2, MethodSizeHandler.ForAdvice var3, StackMapFrameHandler.ForAdvice var4, TypeDefinition var5) {
            }

            public void onEndWithSkip(MethodVisitor var1, Implementation.Context var2, MethodSizeHandler.ForAdvice var3, StackMapFrameHandler.ForAdvice var4, TypeDefinition var5) {
            }

            public void onPrepare(MethodVisitor var1) {
            }

            public void onStart(MethodVisitor var1) {
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Suppressing implements SuppressionHandler {
            private final TypeDescription suppressedType;

            protected Suppressing(TypeDescription var1) {
               this.suppressedType = var1;
            }

            protected static SuppressionHandler of(TypeDescription var0) {
               Object var1;
               if (var0.represents(NoExceptionHandler.class)) {
                  var1 = Advice.Dispatcher.SuppressionHandler.NoOp.INSTANCE;
               } else {
                  var1 = new Suppressing(var0);
               }

               return (SuppressionHandler)var1;
            }

            public Bound bind(StackManipulation var1) {
               return new Bound(this.suppressedType, var1);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.suppressedType.equals(((Suppressing)var1).suppressedType);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.suppressedType.hashCode();
            }

            protected static class Bound implements Bound {
               private final Label endOfMethod;
               private final StackManipulation exceptionHandler;
               private final Label startOfMethod;
               private final TypeDescription suppressedType;

               protected Bound(TypeDescription var1, StackManipulation var2) {
                  this.suppressedType = var1;
                  this.exceptionHandler = var2;
                  this.startOfMethod = new Label();
                  this.endOfMethod = new Label();
               }

               public void onEnd(MethodVisitor var1, Implementation.Context var2, MethodSizeHandler.ForAdvice var3, StackMapFrameHandler.ForAdvice var4, TypeDefinition var5) {
                  var1.visitLabel(this.endOfMethod);
                  var4.injectExceptionFrame(var1);
                  var3.requireStackSize(this.exceptionHandler.apply(var1, var2).getMaximalSize() + 1);
                  if (!var5.represents(Boolean.TYPE) && !var5.represents(Byte.TYPE) && !var5.represents(Short.TYPE) && !var5.represents(Character.TYPE) && !var5.represents(Integer.TYPE)) {
                     if (var5.represents(Long.TYPE)) {
                        var1.visitInsn(9);
                     } else if (var5.represents(Float.TYPE)) {
                        var1.visitInsn(11);
                     } else if (var5.represents(Double.TYPE)) {
                        var1.visitInsn(14);
                     } else if (!var5.represents(Void.TYPE)) {
                        var1.visitInsn(1);
                     }
                  } else {
                     var1.visitInsn(3);
                  }

               }

               public void onEndWithSkip(MethodVisitor var1, Implementation.Context var2, MethodSizeHandler.ForAdvice var3, StackMapFrameHandler.ForAdvice var4, TypeDefinition var5) {
                  Label var6 = new Label();
                  var1.visitJumpInsn(167, var6);
                  this.onEnd(var1, var2, var3, var4, var5);
                  var1.visitLabel(var6);
                  var4.injectReturnFrame(var1);
               }

               public void onPrepare(MethodVisitor var1) {
                  Label var2 = this.startOfMethod;
                  Label var3 = this.endOfMethod;
                  var1.visitTryCatchBlock(var2, var3, var3, this.suppressedType.getInternalName());
               }

               public void onStart(MethodVisitor var1) {
                  var1.visitLabel(this.startOfMethod);
               }
            }
         }
      }

      public interface Unresolved extends Dispatcher {
         Resolved.ForMethodEnter asMethodEnter(List<? extends OffsetMapping.Factory<?>> var1, @MaybeNull ClassReader var2, Unresolved var3, PostProcessor.Factory var4);

         Resolved.ForMethodExit asMethodExit(List<? extends OffsetMapping.Factory<?>> var1, @MaybeNull ClassReader var2, Unresolved var3, PostProcessor.Factory var4);

         Map<String, TypeDefinition> getNamedTypes();

         boolean isBinary();
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   public @interface Enter {
      boolean readOnly() default true;

      Assigner.Typing typing() default Assigner.Typing.STATIC;
   }

   public interface ExceptionHandler {
      StackManipulation resolve(MethodDescription var1, TypeDescription var2);

      public static enum Default implements ExceptionHandler {
         private static final Default[] $VALUES;
         PRINTING,
         RETHROWING,
         SUPPRESSING;

         static {
            Default var1 = new Default("SUPPRESSING", 0) {
               public StackManipulation resolve(MethodDescription var1, TypeDescription var2) {
                  return Removal.SINGLE;
               }
            };
            SUPPRESSING = var1;
            Default var2 = new Default("PRINTING", 1) {
               public StackManipulation resolve(MethodDescription var1, TypeDescription var2) {
                  try {
                     MethodDescription.ForLoadedMethod var4 = new MethodDescription.ForLoadedMethod(Throwable.class.getMethod("printStackTrace"));
                     MethodInvocation.WithImplicitInvocationTargetType var5 = MethodInvocation.invoke((MethodDescription.InDefinedShape)var4);
                     return var5;
                  } catch (NoSuchMethodException var3) {
                     throw new IllegalStateException("Cannot locate Throwable::printStackTrace");
                  }
               }
            };
            PRINTING = var2;
            Default var0 = new Default("RETHROWING", 2) {
               public StackManipulation resolve(MethodDescription var1, TypeDescription var2) {
                  return Throw.INSTANCE;
               }
            };
            RETHROWING = var0;
            $VALUES = new Default[]{var1, var2, var0};
         }

         private Default() {
         }

         // $FF: synthetic method
         Default(Object var3) {
            this();
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Simple implements ExceptionHandler {
         private final StackManipulation stackManipulation;

         public Simple(StackManipulation var1) {
            this.stackManipulation = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.stackManipulation.equals(((Simple)var1).stackManipulation);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.stackManipulation.hashCode();
         }

         public StackManipulation resolve(MethodDescription var1, TypeDescription var2) {
            return this.stackManipulation;
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   public @interface Exit {
      boolean readOnly() default true;

      Assigner.Typing typing() default Assigner.Typing.STATIC;
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   public @interface FieldGetterHandle {
      Class<?> declaringType() default void.class;

      String value() default "";
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   public @interface FieldSetterHandle {
      Class<?> declaringType() default void.class;

      String value() default "";
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   public @interface FieldValue {
      Class<?> declaringType() default void.class;

      boolean readOnly() default true;

      Assigner.Typing typing() default Assigner.Typing.STATIC;

      String value() default "";
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   public @interface Local {
      String value();
   }

   protected interface MethodSizeHandler {
      int UNDEFINED_SIZE = 32767;

      void requireLocalVariableLength(int var1);

      void requireStackSize(int var1);

      public abstract static class Default implements ForInstrumentedMethod {
         protected final List<? extends TypeDescription> initialTypes;
         protected final MethodDescription instrumentedMethod;
         protected int localVariableLength;
         protected final List<? extends TypeDescription> postMethodTypes;
         protected final List<? extends TypeDescription> preMethodTypes;
         protected int stackSize;

         protected Default(MethodDescription var1, List<? extends TypeDescription> var2, List<? extends TypeDescription> var3, List<? extends TypeDescription> var4) {
            this.instrumentedMethod = var1;
            this.initialTypes = var2;
            this.preMethodTypes = var3;
            this.postMethodTypes = var4;
         }

         protected static ForInstrumentedMethod of(MethodDescription var0, List<? extends TypeDescription> var1, List<? extends TypeDescription> var2, List<? extends TypeDescription> var3, boolean var4, int var5) {
            if ((var5 & 3) != 0) {
               return Advice.MethodSizeHandler.NoOp.INSTANCE;
            } else {
               return (ForInstrumentedMethod)(var4 ? new WithCopiedArguments(var0, var1, var2, var3) : new WithRetainedArguments(var0, var1, var2, var3));
            }
         }

         public ForAdvice bindEnter(MethodDescription.InDefinedShape var1) {
            return new ForAdvice(this, var1, this.instrumentedMethod.getStackSize() + StackSize.of((Collection)this.initialTypes));
         }

         public int compoundLocalVariableLength(int var1) {
            return Math.max(this.localVariableLength, var1 + StackSize.of((Collection)this.postMethodTypes) + StackSize.of((Collection)this.initialTypes) + StackSize.of((Collection)this.preMethodTypes));
         }

         public int compoundStackSize(int var1) {
            return Math.max(this.stackSize, var1);
         }

         public void requireLocalVariableLength(int var1) {
            this.localVariableLength = Math.max(this.localVariableLength, var1);
         }

         public void requireStackSize(int var1) {
            this.stackSize = Math.max(this.stackSize, var1);
         }

         protected class ForAdvice implements ForAdvice {
            private final MethodDescription.InDefinedShape adviceMethod;
            private final int baseLocalVariableLength;
            private int localVariableLengthPadding;
            private int stackSizePadding;
            final Default this$0;

            protected ForAdvice(Default var1, MethodDescription.InDefinedShape var2, int var3) {
               this.this$0 = var1;
               this.adviceMethod = var2;
               this.baseLocalVariableLength = var3;
            }

            public void recordMaxima(int var1, int var2) {
               this.this$0.requireStackSize(var1 + this.stackSizePadding);
               this.this$0.requireLocalVariableLength(var2 - this.adviceMethod.getStackSize() + this.baseLocalVariableLength + this.localVariableLengthPadding);
            }

            public void requireLocalVariableLength(int var1) {
               this.this$0.requireLocalVariableLength(var1);
            }

            public void requireLocalVariableLengthPadding(int var1) {
               this.localVariableLengthPadding = Math.max(this.localVariableLengthPadding, var1);
            }

            public void requireStackSize(int var1) {
               this.this$0.requireStackSize(var1);
            }

            public void requireStackSizePadding(int var1) {
               this.stackSizePadding = Math.max(this.stackSizePadding, var1);
            }
         }

         protected static class WithCopiedArguments extends Default {
            protected WithCopiedArguments(MethodDescription var1, List<? extends TypeDescription> var2, List<? extends TypeDescription> var3, List<? extends TypeDescription> var4) {
               super(var1, var2, var3, var4);
            }

            public ForAdvice bindExit(MethodDescription.InDefinedShape var1) {
               return new ForAdvice(this, var1, this.instrumentedMethod.getStackSize() * 2 + StackSize.of((Collection)this.initialTypes) + StackSize.of((Collection)this.preMethodTypes) + StackSize.of((Collection)this.postMethodTypes));
            }

            public int compoundLocalVariableLength(int var1) {
               return Math.max(this.localVariableLength, var1 + this.instrumentedMethod.getStackSize() + StackSize.of((Collection)this.postMethodTypes) + StackSize.of((Collection)this.initialTypes) + StackSize.of((Collection)this.preMethodTypes));
            }
         }

         protected static class WithRetainedArguments extends Default {
            protected WithRetainedArguments(MethodDescription var1, List<? extends TypeDescription> var2, List<? extends TypeDescription> var3, List<? extends TypeDescription> var4) {
               super(var1, var2, var3, var4);
            }

            public ForAdvice bindExit(MethodDescription.InDefinedShape var1) {
               return new ForAdvice(this, var1, this.instrumentedMethod.getStackSize() + StackSize.of((Collection)this.postMethodTypes) + StackSize.of((Collection)this.initialTypes) + StackSize.of((Collection)this.preMethodTypes));
            }

            public int compoundLocalVariableLength(int var1) {
               return Math.max(this.localVariableLength, var1 + StackSize.of((Collection)this.postMethodTypes) + StackSize.of((Collection)this.initialTypes) + StackSize.of((Collection)this.preMethodTypes));
            }
         }
      }

      public interface ForAdvice extends MethodSizeHandler {
         void recordMaxima(int var1, int var2);

         void requireLocalVariableLengthPadding(int var1);

         void requireStackSizePadding(int var1);
      }

      public interface ForInstrumentedMethod extends MethodSizeHandler {
         ForAdvice bindEnter(MethodDescription.InDefinedShape var1);

         ForAdvice bindExit(MethodDescription.InDefinedShape var1);

         int compoundLocalVariableLength(int var1);

         int compoundStackSize(int var1);
      }

      public static enum NoOp implements ForInstrumentedMethod, ForAdvice {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public ForAdvice bindEnter(MethodDescription.InDefinedShape var1) {
            return this;
         }

         public ForAdvice bindExit(MethodDescription.InDefinedShape var1) {
            return this;
         }

         public int compoundLocalVariableLength(int var1) {
            return 32767;
         }

         public int compoundStackSize(int var1) {
            return 32767;
         }

         public void recordMaxima(int var1, int var2) {
         }

         public void requireLocalVariableLength(int var1) {
         }

         public void requireLocalVariableLengthPadding(int var1) {
         }

         public void requireStackSize(int var1) {
         }

         public void requireStackSizePadding(int var1) {
         }
      }
   }

   private static class NoExceptionHandler extends Throwable {
      private static final TypeDescription DESCRIPTION = TypeDescription.ForLoadedType.of(NoExceptionHandler.class);
      private static final long serialVersionUID = 1L;

      private NoExceptionHandler() {
         throw new UnsupportedOperationException("This class only serves as a marker type and should not be instantiated");
      }
   }

   public interface OffsetMapping {
      Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5);

      public interface Factory<T extends Annotation> {
         Class<T> getAnnotationType();

         OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2, AdviceType var3);

         public static enum AdviceType {
            private static final AdviceType[] $VALUES;
            DELEGATION,
            INLINING;

            private final boolean delegation;

            static {
               AdviceType var1 = new AdviceType("DELEGATION", 0, true);
               DELEGATION = var1;
               AdviceType var0 = new AdviceType("INLINING", 1, false);
               INLINING = var0;
               $VALUES = new AdviceType[]{var1, var0};
            }

            private AdviceType(boolean var3) {
               this.delegation = var3;
            }

            public boolean isDelegation() {
               return this.delegation;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Illegal<T extends Annotation> implements Factory<T> {
            private final Class<T> annotationType;

            public Illegal(Class<T> var1) {
               this.annotationType = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.annotationType.equals(((Illegal)var1).annotationType);
               }
            }

            public Class<T> getAnnotationType() {
               return this.annotationType;
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.annotationType.hashCode();
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2, AdviceType var3) {
               StringBuilder var4 = new StringBuilder();
               var4.append("Usage of ");
               var4.append(this.annotationType);
               var4.append(" is not allowed on ");
               var4.append(var1);
               throw new IllegalStateException(var4.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Simple<T extends Annotation> implements Factory<T> {
            private final Class<T> annotationType;
            private final OffsetMapping offsetMapping;

            public Simple(Class<T> var1, OffsetMapping var2) {
               this.annotationType = var1;
               this.offsetMapping = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Class var2 = this.annotationType;
                  Simple var3 = (Simple)var1;
                  if (!var2.equals(var3.annotationType)) {
                     return false;
                  } else {
                     return this.offsetMapping.equals(var3.offsetMapping);
                  }
               }
            }

            public Class<T> getAnnotationType() {
               return this.annotationType;
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.offsetMapping.hashCode();
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2, AdviceType var3) {
               return this.offsetMapping;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForAllArguments implements OffsetMapping {
         private final boolean includeSelf;
         private final boolean nullIfEmpty;
         private final boolean readOnly;
         private final TypeDescription.Generic target;
         private final Assigner.Typing typing;

         protected ForAllArguments(TypeDescription.Generic var1, AnnotationDescription.Loadable<AllArguments> var2) {
            this(var1, (Boolean)var2.getValue(Advice.OffsetMapping.ForAllArguments.Factory.ALL_ARGUMENTS_READ_ONLY).resolve(Boolean.class), (Assigner.Typing)((EnumerationDescription)var2.getValue(Advice.OffsetMapping.ForAllArguments.Factory.ALL_ARGUMENTS_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class), (Boolean)var2.getValue(Advice.OffsetMapping.ForAllArguments.Factory.ALL_ARGUMENTS_INCLUDE_SELF).resolve(Boolean.class), (Boolean)var2.getValue(Advice.OffsetMapping.ForAllArguments.Factory.ALL_ARGUMENTS_NULL_IF_EMPTY).resolve(Boolean.class));
         }

         public ForAllArguments(TypeDescription.Generic var1, boolean var2, Assigner.Typing var3, boolean var4, boolean var5) {
            this.target = var1;
            this.readOnly = var2;
            this.typing = var3;
            this.includeSelf = var4;
            this.nullIfEmpty = var5;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.readOnly;
               ForAllArguments var3 = (ForAllArguments)var1;
               if (var2 != var3.readOnly) {
                  return false;
               } else if (this.includeSelf != var3.includeSelf) {
                  return false;
               } else if (this.nullIfEmpty != var3.nullIfEmpty) {
                  return false;
               } else if (!this.typing.equals(var3.typing)) {
                  return false;
               } else {
                  return this.target.equals(var3.target);
               }
            }
         }

         public int hashCode() {
            return ((((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.readOnly) * 31 + this.typing.hashCode()) * 31 + this.includeSelf) * 31 + this.nullIfEmpty;
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            if (!this.nullIfEmpty || !var2.getParameters().isEmpty() || this.includeSelf && !var2.isStatic()) {
               byte var6;
               if (this.includeSelf && !var2.isStatic()) {
                  var6 = 1;
               } else {
                  var6 = 0;
               }

               ArrayList var10 = new ArrayList(var6 + var2.getParameters().size());
               StringBuilder var12;
               if (this.includeSelf && !var2.isStatic()) {
                  if (var5.isPremature(var2) && var2.isConstructor()) {
                     var12 = new StringBuilder();
                     var12.append("Cannot include self in all arguments array from ");
                     var12.append(var2);
                     throw new IllegalStateException(var12.toString());
                  }

                  StackManipulation var13 = var3.assign(var2.getDeclaringType().asGenericType(), this.target, this.typing);
                  if (!var13.isValid()) {
                     var12 = new StringBuilder();
                     var12.append("Cannot assign ");
                     var12.append(var2.getDeclaringType());
                     var12.append(" to ");
                     var12.append(this.target);
                     throw new IllegalStateException(var12.toString());
                  }

                  var10.add(new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.REFERENCE.loadFrom(var4.argument(0)), var13}));
               }

               Iterator var7 = var2.getParameters().iterator();

               while(var7.hasNext()) {
                  ParameterDescription var14 = (ParameterDescription)var7.next();
                  StackManipulation var8 = var3.assign(var14.getType(), this.target, this.typing);
                  if (!var8.isValid()) {
                     var12 = new StringBuilder();
                     var12.append("Cannot assign ");
                     var12.append(var14);
                     var12.append(" to ");
                     var12.append(this.target);
                     throw new IllegalStateException(var12.toString());
                  }

                  var10.add(new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.of(var14.getType()).loadFrom(var4.argument(var14.getOffset())), var8}));
               }

               if (this.readOnly) {
                  return new Target.ForArray.ReadOnly(this.target, var10);
               } else {
                  if (this.includeSelf && !var2.isStatic()) {
                     var6 = 1;
                  } else {
                     var6 = 0;
                  }

                  ArrayList var15 = new ArrayList((var6 + var2.getParameters().size()) * 2);
                  StackManipulation var16;
                  if (this.includeSelf && !var2.isStatic()) {
                     var16 = var3.assign(this.target, var2.getDeclaringType().asGenericType(), this.typing);
                     if (!var16.isValid()) {
                        var12 = new StringBuilder();
                        var12.append("Cannot assign ");
                        var12.append(this.target);
                        var12.append(" to ");
                        var12.append(var2.getDeclaringType());
                        throw new IllegalStateException(var12.toString());
                     }

                     var15.add(new StackManipulation.Compound(new StackManipulation[]{var16, MethodVariableAccess.REFERENCE.storeAt(var4.argument(0))}));
                  }

                  Iterator var17 = var2.getParameters().iterator();

                  while(var17.hasNext()) {
                     ParameterDescription var11 = (ParameterDescription)var17.next();
                     var16 = var3.assign(this.target, var11.getType(), this.typing);
                     if (!var16.isValid()) {
                        var12 = new StringBuilder();
                        var12.append("Cannot assign ");
                        var12.append(this.target);
                        var12.append(" to ");
                        var12.append(var11);
                        throw new IllegalStateException(var12.toString());
                     }

                     var15.add(new StackManipulation.Compound(new StackManipulation[]{var16, MethodVariableAccess.of(var11.getType()).storeAt(var4.argument(var11.getOffset()))}));
                  }

                  return new Target.ForArray.ReadWrite(this.target, var10, var15);
               }
            } else {
               Object var9;
               if (this.readOnly) {
                  var9 = new Target.ForStackManipulation(NullConstant.INSTANCE);
               } else {
                  var9 = new Target.ForStackManipulation.Writable(NullConstant.INSTANCE, Removal.SINGLE);
               }

               return (Target)var9;
            }
         }

         protected static enum Factory implements Factory<AllArguments> {
            private static final Factory[] $VALUES;
            private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_INCLUDE_SELF;
            private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_NULL_IF_EMPTY;
            private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_READ_ONLY;
            private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_TYPING;
            INSTANCE;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
               MethodList var1 = TypeDescription.ForLoadedType.of(AllArguments.class).getDeclaredMethods();
               ALL_ARGUMENTS_READ_ONLY = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("readOnly"))).getOnly();
               ALL_ARGUMENTS_TYPING = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("typing"))).getOnly();
               ALL_ARGUMENTS_INCLUDE_SELF = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("includeSelf"))).getOnly();
               ALL_ARGUMENTS_NULL_IF_EMPTY = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("nullIfEmpty"))).getOnly();
            }

            public Class<AllArguments> getAnnotationType() {
               return AllArguments.class;
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<AllArguments> var2, Factory.AdviceType var3) {
               if (!var1.getType().represents(Object.class) && !var1.getType().isArray()) {
                  throw new IllegalStateException("Cannot use AllArguments annotation on a non-array type");
               } else if (var3.isDelegation() && !(Boolean)var2.getValue(ALL_ARGUMENTS_READ_ONLY).resolve(Boolean.class)) {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Cannot define writable field access for ");
                  var5.append(var1);
                  throw new IllegalStateException(var5.toString());
               } else {
                  TypeDescription.Generic var4;
                  if (var1.getType().represents(Object.class)) {
                     var4 = TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class);
                  } else {
                     var4 = var1.getType().getComponentType();
                  }

                  return new ForAllArguments(var4, var2);
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public abstract static class ForArgument implements OffsetMapping {
         protected final boolean readOnly;
         protected final TypeDescription.Generic target;
         private final Assigner.Typing typing;

         protected ForArgument(TypeDescription.Generic var1, boolean var2, Assigner.Typing var3) {
            this.target = var1;
            this.readOnly = var2;
            this.typing = var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.readOnly;
               ForArgument var3 = (ForArgument)var1;
               if (var2 != var3.readOnly) {
                  return false;
               } else if (!this.typing.equals(var3.typing)) {
                  return false;
               } else {
                  return this.target.equals(var3.target);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.readOnly) * 31 + this.typing.hashCode();
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            ParameterDescription var6 = this.resolve(var2);
            StackManipulation var7 = var3.assign(var6.getType(), this.target, this.typing);
            StringBuilder var8;
            if (var7.isValid()) {
               if (this.readOnly) {
                  return new Target.ForVariable.ReadOnly(var6.getType(), var4.argument(var6.getOffset()), var7);
               } else {
                  StackManipulation var9 = var3.assign(this.target, var6.getType(), this.typing);
                  if (var9.isValid()) {
                     return new Target.ForVariable.ReadWrite(var6.getType(), var4.argument(var6.getOffset()), var7, var9);
                  } else {
                     var8 = new StringBuilder();
                     var8.append("Cannot assign ");
                     var8.append(var6);
                     var8.append(" to ");
                     var8.append(this.target);
                     throw new IllegalStateException(var8.toString());
                  }
               }
            } else {
               var8 = new StringBuilder();
               var8.append("Cannot assign ");
               var8.append(var6);
               var8.append(" to ");
               var8.append(this.target);
               throw new IllegalStateException(var8.toString());
            }
         }

         protected abstract ParameterDescription resolve(MethodDescription var1);

         @HashCodeAndEqualsPlugin.Enhance
         public static class Resolved extends ForArgument {
            private final ParameterDescription parameterDescription;

            public Resolved(TypeDescription.Generic var1, boolean var2, Assigner.Typing var3, ParameterDescription var4) {
               super(var1, var2, var3);
               this.parameterDescription = var4;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.parameterDescription.equals(((Resolved)var1).parameterDescription);
               }
            }

            public int hashCode() {
               return super.hashCode() * 31 + this.parameterDescription.hashCode();
            }

            protected ParameterDescription resolve(MethodDescription var1) {
               if (this.parameterDescription.getDeclaringMethod().equals(var1)) {
                  return this.parameterDescription;
               } else {
                  StringBuilder var2 = new StringBuilder();
                  var2.append(this.parameterDescription);
                  var2.append(" is not a parameter of ");
                  var2.append(var1);
                  throw new IllegalStateException(var2.toString());
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class Factory<T extends Annotation> implements Factory<T> {
               private final Class<T> annotationType;
               private final ParameterDescription parameterDescription;
               private final boolean readOnly;
               private final Assigner.Typing typing;

               public Factory(Class<T> var1, ParameterDescription var2) {
                  this(var1, var2, true, Assigner.Typing.STATIC);
               }

               public Factory(Class<T> var1, ParameterDescription var2, boolean var3, Assigner.Typing var4) {
                  this.annotationType = var1;
                  this.parameterDescription = var2;
                  this.readOnly = var3;
                  this.typing = var4;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     boolean var2 = this.readOnly;
                     Factory var3 = (Factory)var1;
                     if (var2 != var3.readOnly) {
                        return false;
                     } else if (!this.typing.equals(var3.typing)) {
                        return false;
                     } else if (!this.annotationType.equals(var3.annotationType)) {
                        return false;
                     } else {
                        return this.parameterDescription.equals(var3.parameterDescription);
                     }
                  }
               }

               public Class<T> getAnnotationType() {
                  return this.annotationType;
               }

               public int hashCode() {
                  return (((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.parameterDescription.hashCode()) * 31 + this.readOnly) * 31 + this.typing.hashCode();
               }

               public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2, Factory.AdviceType var3) {
                  return new Resolved(var1.getType(), this.readOnly, this.typing, this.parameterDescription);
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Unresolved extends ForArgument {
            private final int index;
            private final boolean optional;

            protected Unresolved(ParameterDescription var1) {
               this(var1.getType(), true, Assigner.Typing.STATIC, var1.getIndex());
            }

            protected Unresolved(TypeDescription.Generic var1, AnnotationDescription.Loadable<Argument> var2) {
               this(var1, (Boolean)var2.getValue(Advice.OffsetMapping.ForArgument.Unresolved.Factory.ARGUMENT_READ_ONLY).resolve(Boolean.class), (Assigner.Typing)((EnumerationDescription)var2.getValue(Advice.OffsetMapping.ForArgument.Unresolved.Factory.ARGUMENT_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class), (Integer)var2.getValue(Advice.OffsetMapping.ForArgument.Unresolved.Factory.ARGUMENT_VALUE).resolve(Integer.class), (Boolean)var2.getValue(Advice.OffsetMapping.ForArgument.Unresolved.Factory.ARGUMENT_OPTIONAL).resolve(Boolean.class));
            }

            public Unresolved(TypeDescription.Generic var1, boolean var2, Assigner.Typing var3, int var4) {
               this(var1, var2, var3, var4, false);
            }

            public Unresolved(TypeDescription.Generic var1, boolean var2, Assigner.Typing var3, int var4, boolean var5) {
               super(var1, var2, var3);
               this.index = var4;
               this.optional = var5;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  int var2 = this.index;
                  Unresolved var3 = (Unresolved)var1;
                  if (var2 != var3.index) {
                     return false;
                  } else {
                     return this.optional == var3.optional;
                  }
               }
            }

            public int hashCode() {
               return (super.hashCode() * 31 + this.index) * 31 + this.optional;
            }

            public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
               if (this.optional && var2.getParameters().size() <= this.index) {
                  Object var6;
                  if (this.readOnly) {
                     var6 = new Target.ForDefaultValue.ReadOnly(this.target);
                  } else {
                     var6 = new Target.ForDefaultValue.ReadWrite(this.target);
                  }

                  return (Target)var6;
               } else {
                  return super.resolve(var1, var2, var3, var4, var5);
               }
            }

            protected ParameterDescription resolve(MethodDescription var1) {
               ParameterList var4 = var1.getParameters();
               int var2 = var4.size();
               int var3 = this.index;
               if (var2 > var3) {
                  return (ParameterDescription)var4.get(var3);
               } else {
                  StringBuilder var5 = new StringBuilder();
                  var5.append(var1);
                  var5.append(" does not define an index ");
                  var5.append(this.index);
                  throw new IllegalStateException(var5.toString());
               }
            }

            protected static enum Factory implements Factory<Argument> {
               private static final Factory[] $VALUES;
               private static final MethodDescription.InDefinedShape ARGUMENT_OPTIONAL;
               private static final MethodDescription.InDefinedShape ARGUMENT_READ_ONLY;
               private static final MethodDescription.InDefinedShape ARGUMENT_TYPING;
               private static final MethodDescription.InDefinedShape ARGUMENT_VALUE;
               INSTANCE;

               static {
                  Factory var0 = new Factory("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new Factory[]{var0};
                  MethodList var1 = TypeDescription.ForLoadedType.of(Argument.class).getDeclaredMethods();
                  ARGUMENT_VALUE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("value"))).getOnly();
                  ARGUMENT_READ_ONLY = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("readOnly"))).getOnly();
                  ARGUMENT_TYPING = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("typing"))).getOnly();
                  ARGUMENT_OPTIONAL = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("optional"))).getOnly();
               }

               public Class<Argument> getAnnotationType() {
                  return Argument.class;
               }

               public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<Argument> var2, Factory.AdviceType var3) {
                  if (var3.isDelegation() && !(Boolean)var2.getValue(ARGUMENT_READ_ONLY).resolve(Boolean.class)) {
                     StringBuilder var4 = new StringBuilder();
                     var4.append("Cannot define writable field access for ");
                     var4.append(var1);
                     var4.append(" when using delegation");
                     throw new IllegalStateException(var4.toString());
                  } else {
                     return new Unresolved(var1.getType(), var2);
                  }
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForEnterValue implements OffsetMapping {
         private final TypeDescription.Generic enterType;
         private final boolean readOnly;
         private final TypeDescription.Generic target;
         private final Assigner.Typing typing;

         protected ForEnterValue(TypeDescription.Generic var1, TypeDescription.Generic var2, AnnotationDescription.Loadable<Enter> var3) {
            this(var1, var2, (Boolean)var3.getValue(Advice.OffsetMapping.ForEnterValue.Factory.ENTER_READ_ONLY).resolve(Boolean.class), (Assigner.Typing)((EnumerationDescription)var3.getValue(Advice.OffsetMapping.ForEnterValue.Factory.ENTER_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class));
         }

         public ForEnterValue(TypeDescription.Generic var1, TypeDescription.Generic var2, boolean var3, Assigner.Typing var4) {
            this.target = var1;
            this.enterType = var2;
            this.readOnly = var3;
            this.typing = var4;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.readOnly;
               ForEnterValue var3 = (ForEnterValue)var1;
               if (var2 != var3.readOnly) {
                  return false;
               } else if (!this.typing.equals(var3.typing)) {
                  return false;
               } else if (!this.target.equals(var3.target)) {
                  return false;
               } else {
                  return this.enterType.equals(var3.enterType);
               }
            }
         }

         public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.enterType.hashCode()) * 31 + this.readOnly) * 31 + this.typing.hashCode();
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            StackManipulation var6 = var3.assign(this.enterType, this.target, this.typing);
            StringBuilder var7;
            if (var6.isValid()) {
               if (this.readOnly) {
                  return new Target.ForVariable.ReadOnly(this.target, var4.enter(), var6);
               } else {
                  StackManipulation var8 = var3.assign(this.target, this.enterType, this.typing);
                  if (var8.isValid()) {
                     return new Target.ForVariable.ReadWrite(this.target, var4.enter(), var6, var8);
                  } else {
                     var7 = new StringBuilder();
                     var7.append("Cannot assign ");
                     var7.append(this.target);
                     var7.append(" to ");
                     var7.append(this.enterType);
                     throw new IllegalStateException(var7.toString());
                  }
               }
            } else {
               var7 = new StringBuilder();
               var7.append("Cannot assign ");
               var7.append(this.enterType);
               var7.append(" to ");
               var7.append(this.target);
               throw new IllegalStateException(var7.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Factory implements Factory<Enter> {
            private static final MethodDescription.InDefinedShape ENTER_READ_ONLY;
            private static final MethodDescription.InDefinedShape ENTER_TYPING;
            private final TypeDefinition enterType;

            static {
               MethodList var0 = TypeDescription.ForLoadedType.of(Enter.class).getDeclaredMethods();
               ENTER_READ_ONLY = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("readOnly"))).getOnly();
               ENTER_TYPING = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("typing"))).getOnly();
            }

            protected Factory(TypeDefinition var1) {
               this.enterType = var1;
            }

            protected static Factory<Enter> of(TypeDefinition var0) {
               Object var1;
               if (var0.represents(Void.TYPE)) {
                  var1 = new Factory.Illegal(Enter.class);
               } else {
                  var1 = new Factory(var0);
               }

               return (Factory)var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.enterType.equals(((Factory)var1).enterType);
               }
            }

            public Class<Enter> getAnnotationType() {
               return Enter.class;
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.enterType.hashCode();
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<Enter> var2, Factory.AdviceType var3) {
               if (var3.isDelegation() && !(Boolean)var2.getValue(ENTER_READ_ONLY).resolve(Boolean.class)) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Cannot use writable ");
                  var4.append(var1);
                  var4.append(" on read-only parameter");
                  throw new IllegalStateException(var4.toString());
               } else {
                  return new ForEnterValue(var1.getType(), this.enterType.asGenericType(), var2);
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForExitValue implements OffsetMapping {
         private final TypeDescription.Generic exitType;
         private final boolean readOnly;
         private final TypeDescription.Generic target;
         private final Assigner.Typing typing;

         protected ForExitValue(TypeDescription.Generic var1, TypeDescription.Generic var2, AnnotationDescription.Loadable<Exit> var3) {
            this(var1, var2, (Boolean)var3.getValue(Advice.OffsetMapping.ForExitValue.Factory.EXIT_READ_ONLY).resolve(Boolean.class), (Assigner.Typing)((EnumerationDescription)var3.getValue(Advice.OffsetMapping.ForExitValue.Factory.EXIT_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class));
         }

         public ForExitValue(TypeDescription.Generic var1, TypeDescription.Generic var2, boolean var3, Assigner.Typing var4) {
            this.target = var1;
            this.exitType = var2;
            this.readOnly = var3;
            this.typing = var4;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.readOnly;
               ForExitValue var3 = (ForExitValue)var1;
               if (var2 != var3.readOnly) {
                  return false;
               } else if (!this.typing.equals(var3.typing)) {
                  return false;
               } else if (!this.target.equals(var3.target)) {
                  return false;
               } else {
                  return this.exitType.equals(var3.exitType);
               }
            }
         }

         public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.exitType.hashCode()) * 31 + this.readOnly) * 31 + this.typing.hashCode();
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            StackManipulation var6 = var3.assign(this.exitType, this.target, this.typing);
            StringBuilder var7;
            if (var6.isValid()) {
               if (this.readOnly) {
                  return new Target.ForVariable.ReadOnly(this.target, var4.exit(), var6);
               } else {
                  StackManipulation var8 = var3.assign(this.target, this.exitType, this.typing);
                  if (var8.isValid()) {
                     return new Target.ForVariable.ReadWrite(this.target, var4.exit(), var6, var8);
                  } else {
                     var7 = new StringBuilder();
                     var7.append("Cannot assign ");
                     var7.append(this.target);
                     var7.append(" to ");
                     var7.append(this.exitType);
                     throw new IllegalStateException(var7.toString());
                  }
               }
            } else {
               var7 = new StringBuilder();
               var7.append("Cannot assign ");
               var7.append(this.exitType);
               var7.append(" to ");
               var7.append(this.target);
               throw new IllegalStateException(var7.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Factory implements Factory<Exit> {
            private static final MethodDescription.InDefinedShape EXIT_READ_ONLY;
            private static final MethodDescription.InDefinedShape EXIT_TYPING;
            private final TypeDefinition exitType;

            static {
               MethodList var0 = TypeDescription.ForLoadedType.of(Exit.class).getDeclaredMethods();
               EXIT_READ_ONLY = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("readOnly"))).getOnly();
               EXIT_TYPING = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("typing"))).getOnly();
            }

            protected Factory(TypeDefinition var1) {
               this.exitType = var1;
            }

            protected static Factory<Exit> of(TypeDefinition var0) {
               Object var1;
               if (var0.represents(Void.TYPE)) {
                  var1 = new Factory.Illegal(Exit.class);
               } else {
                  var1 = new Factory(var0);
               }

               return (Factory)var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.exitType.equals(((Factory)var1).exitType);
               }
            }

            public Class<Exit> getAnnotationType() {
               return Exit.class;
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.exitType.hashCode();
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<Exit> var2, Factory.AdviceType var3) {
               if (var3.isDelegation() && !(Boolean)var2.getValue(EXIT_READ_ONLY).resolve(Boolean.class)) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Cannot use writable ");
                  var4.append(var1);
                  var4.append(" on read-only parameter");
                  throw new IllegalStateException(var4.toString());
               } else {
                  return new ForExitValue(var1.getType(), this.exitType.asGenericType(), var2);
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public abstract static class ForField implements OffsetMapping {
         private static final MethodDescription.InDefinedShape FIELD_DECLARING_TYPE;
         private static final MethodDescription.InDefinedShape FIELD_READ_ONLY;
         private static final MethodDescription.InDefinedShape FIELD_TYPING;
         private static final MethodDescription.InDefinedShape FIELD_VALUE;
         private final boolean readOnly;
         private final TypeDescription.Generic target;
         private final Assigner.Typing typing;

         static {
            MethodList var0 = TypeDescription.ForLoadedType.of(FieldValue.class).getDeclaredMethods();
            FIELD_VALUE = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("value"))).getOnly();
            FIELD_DECLARING_TYPE = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("declaringType"))).getOnly();
            FIELD_READ_ONLY = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("readOnly"))).getOnly();
            FIELD_TYPING = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("typing"))).getOnly();
         }

         protected ForField(TypeDescription.Generic var1, boolean var2, Assigner.Typing var3) {
            this.target = var1;
            this.readOnly = var2;
            this.typing = var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.readOnly;
               ForField var3 = (ForField)var1;
               if (var2 != var3.readOnly) {
                  return false;
               } else if (!this.typing.equals(var3.typing)) {
                  return false;
               } else {
                  return this.target.equals(var3.target);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.readOnly) * 31 + this.typing.hashCode();
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            FieldDescription var6 = this.resolve(var1, var2);
            if (!var6.isStatic() && var2.isStatic()) {
               StringBuilder var10 = new StringBuilder();
               var10.append("Cannot access non-static field ");
               var10.append(var6);
               var10.append(" from static method ");
               var10.append(var2);
               throw new IllegalStateException(var10.toString());
            } else {
               StackManipulation var7;
               StringBuilder var8;
               if (var5.isPremature(var2) && !var6.isStatic()) {
                  if (!this.readOnly) {
                     var7 = var3.assign(this.target, var6.getType(), this.typing);
                     if (var7.isValid()) {
                        return new Target.ForField.WriteOnly((FieldDescription)var6.asDefined(), var7);
                     } else {
                        var8 = new StringBuilder();
                        var8.append("Cannot assign ");
                        var8.append(this.target);
                        var8.append(" to ");
                        var8.append(var6);
                        throw new IllegalStateException(var8.toString());
                     }
                  } else {
                     var8 = new StringBuilder();
                     var8.append("Cannot read ");
                     var8.append(var6);
                     var8.append(" before super constructor call");
                     throw new IllegalStateException(var8.toString());
                  }
               } else {
                  var7 = var3.assign(var6.getType(), this.target, this.typing);
                  if (var7.isValid()) {
                     if (this.readOnly) {
                        return new Target.ForField.ReadOnly(var6, var7);
                     } else {
                        StackManipulation var9 = var3.assign(this.target, var6.getType(), this.typing);
                        if (var9.isValid()) {
                           return new Target.ForField.ReadWrite((FieldDescription)var6.asDefined(), var7, var9);
                        } else {
                           var8 = new StringBuilder();
                           var8.append("Cannot assign ");
                           var8.append(this.target);
                           var8.append(" to ");
                           var8.append(var6);
                           throw new IllegalStateException(var8.toString());
                        }
                     }
                  } else {
                     var8 = new StringBuilder();
                     var8.append("Cannot assign ");
                     var8.append(var6);
                     var8.append(" to ");
                     var8.append(this.target);
                     throw new IllegalStateException(var8.toString());
                  }
               }
            }
         }

         protected abstract FieldDescription resolve(TypeDescription var1, MethodDescription var2);

         @HashCodeAndEqualsPlugin.Enhance
         public static class Resolved extends ForField {
            private final FieldDescription fieldDescription;

            public Resolved(TypeDescription.Generic var1, boolean var2, Assigner.Typing var3, FieldDescription var4) {
               super(var1, var2, var3);
               this.fieldDescription = var4;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.fieldDescription.equals(((Resolved)var1).fieldDescription);
               }
            }

            public int hashCode() {
               return super.hashCode() * 31 + this.fieldDescription.hashCode();
            }

            protected FieldDescription resolve(TypeDescription var1, MethodDescription var2) {
               StringBuilder var3;
               if (!this.fieldDescription.isStatic() && !this.fieldDescription.getDeclaringType().asErasure().isAssignableFrom(var1)) {
                  var3 = new StringBuilder();
                  var3.append(this.fieldDescription);
                  var3.append(" is no member of ");
                  var3.append(var1);
                  throw new IllegalStateException(var3.toString());
               } else if (this.fieldDescription.isVisibleTo(var1)) {
                  return this.fieldDescription;
               } else {
                  var3 = new StringBuilder();
                  var3.append("Cannot access ");
                  var3.append(this.fieldDescription);
                  var3.append(" from ");
                  var3.append(var1);
                  throw new IllegalStateException(var3.toString());
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class Factory<T extends Annotation> implements Factory<T> {
               private final Class<T> annotationType;
               private final FieldDescription fieldDescription;
               private final boolean readOnly;
               private final Assigner.Typing typing;

               public Factory(Class<T> var1, FieldDescription var2) {
                  this(var1, var2, true, Assigner.Typing.STATIC);
               }

               public Factory(Class<T> var1, FieldDescription var2, boolean var3, Assigner.Typing var4) {
                  this.annotationType = var1;
                  this.fieldDescription = var2;
                  this.readOnly = var3;
                  this.typing = var4;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     boolean var2 = this.readOnly;
                     Factory var3 = (Factory)var1;
                     if (var2 != var3.readOnly) {
                        return false;
                     } else if (!this.typing.equals(var3.typing)) {
                        return false;
                     } else if (!this.annotationType.equals(var3.annotationType)) {
                        return false;
                     } else {
                        return this.fieldDescription.equals(var3.fieldDescription);
                     }
                  }
               }

               public Class<T> getAnnotationType() {
                  return this.annotationType;
               }

               public int hashCode() {
                  return (((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.fieldDescription.hashCode()) * 31 + this.readOnly) * 31 + this.typing.hashCode();
               }

               public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2, Factory.AdviceType var3) {
                  return new Resolved(var1.getType(), this.readOnly, this.typing, this.fieldDescription);
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public abstract static class Unresolved extends ForField {
            protected static final String BEAN_PROPERTY = "";
            private final String name;

            protected Unresolved(TypeDescription.Generic var1, boolean var2, Assigner.Typing var3, String var4) {
               super(var1, var2, var3);
               this.name = var4;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.name.equals(((Unresolved)var1).name);
               }
            }

            protected abstract FieldLocator fieldLocator(TypeDescription var1);

            public int hashCode() {
               return super.hashCode() * 31 + this.name.hashCode();
            }

            protected FieldDescription resolve(TypeDescription var1, MethodDescription var2) {
               FieldLocator var3 = this.fieldLocator(var1);
               FieldLocator.Resolution var4;
               if (this.name.equals("")) {
                  var4 = FieldLocator.Resolution.Simple.ofBeanAccessor(var3, var2);
               } else {
                  var4 = var3.locate(this.name);
               }

               if (var4.isResolved()) {
                  return var4.getField();
               } else {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Cannot locate field named ");
                  var5.append(this.name);
                  var5.append(" for ");
                  var5.append(var1);
                  throw new IllegalStateException(var5.toString());
               }
            }

            protected static enum Factory implements Factory<FieldValue> {
               private static final Factory[] $VALUES;
               INSTANCE;

               static {
                  Factory var0 = new Factory("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new Factory[]{var0};
               }

               public Class<FieldValue> getAnnotationType() {
                  return FieldValue.class;
               }

               public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<FieldValue> var2, Factory.AdviceType var3) {
                  if (var3.isDelegation() && !(Boolean)var2.getValue(Advice.OffsetMapping.ForField.FIELD_READ_ONLY).resolve(Boolean.class)) {
                     StringBuilder var5 = new StringBuilder();
                     var5.append("Cannot write to field for ");
                     var5.append(var1);
                     var5.append(" in read-only context");
                     throw new IllegalStateException(var5.toString());
                  } else {
                     TypeDescription var6 = (TypeDescription)var2.getValue(Advice.OffsetMapping.ForField.FIELD_DECLARING_TYPE).resolve(TypeDescription.class);
                     Object var4;
                     if (var6.represents(Void.TYPE)) {
                        var4 = new WithImplicitType(var1.getType(), var2);
                     } else {
                        var4 = new WithExplicitType(var1.getType(), var2, var6);
                     }

                     return (OffsetMapping)var4;
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class WithExplicitType extends Unresolved {
               private final TypeDescription declaringType;

               protected WithExplicitType(TypeDescription.Generic var1, AnnotationDescription.Loadable<FieldValue> var2, TypeDescription var3) {
                  this(var1, (Boolean)var2.getValue(Advice.OffsetMapping.ForField.FIELD_READ_ONLY).resolve(Boolean.class), (Assigner.Typing)((EnumerationDescription)var2.getValue(Advice.OffsetMapping.ForField.FIELD_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class), (String)var2.getValue(Advice.OffsetMapping.ForField.FIELD_VALUE).resolve(String.class), var3);
               }

               public WithExplicitType(TypeDescription.Generic var1, boolean var2, Assigner.Typing var3, String var4, TypeDescription var5) {
                  super(var1, var2, var3, var4);
                  this.declaringType = var5;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (!super.equals(var1)) {
                     return false;
                  } else if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.declaringType.equals(((WithExplicitType)var1).declaringType);
                  }
               }

               protected FieldLocator fieldLocator(TypeDescription var1) {
                  if (!this.declaringType.represents(TargetType.class) && !var1.isAssignableTo(this.declaringType)) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append(this.declaringType);
                     var2.append(" is no super type of ");
                     var2.append(var1);
                     throw new IllegalStateException(var2.toString());
                  } else {
                     return new FieldLocator.ForExactType(TargetType.resolve(this.declaringType, var1));
                  }
               }

               public int hashCode() {
                  return super.hashCode() * 31 + this.declaringType.hashCode();
               }
            }

            public static class WithImplicitType extends Unresolved {
               protected WithImplicitType(TypeDescription.Generic var1, AnnotationDescription.Loadable<FieldValue> var2) {
                  this(var1, (Boolean)var2.getValue(Advice.OffsetMapping.ForField.FIELD_READ_ONLY).resolve(Boolean.class), (Assigner.Typing)((EnumerationDescription)var2.getValue(Advice.OffsetMapping.ForField.FIELD_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class), (String)var2.getValue(Advice.OffsetMapping.ForField.FIELD_VALUE).resolve(String.class));
               }

               public WithImplicitType(TypeDescription.Generic var1, boolean var2, Assigner.Typing var3, String var4) {
                  super(var1, var2, var3, var4);
               }

               protected FieldLocator fieldLocator(TypeDescription var1) {
                  return new FieldLocator.ForClassHierarchy(var1);
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public abstract static class ForFieldHandle implements OffsetMapping {
         private final Access access;

         protected ForFieldHandle(Access var1) {
            this.access = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.access.equals(((ForFieldHandle)var1).access);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.access.hashCode();
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            FieldDescription var6 = this.resolve(var1, var2);
            if (!var6.isStatic() && var2.isStatic()) {
               StringBuilder var8 = new StringBuilder();
               var8.append("Cannot access non-static field ");
               var8.append(var6);
               var8.append(" from static method ");
               var8.append(var2);
               throw new IllegalStateException(var8.toString());
            } else if (var5.isPremature(var2) && !var6.isStatic()) {
               StringBuilder var7 = new StringBuilder();
               var7.append("Cannot access ");
               var7.append(var6);
               var7.append(" before super constructor call");
               throw new IllegalStateException(var7.toString());
            } else {
               return var6.isStatic() ? new Target.ForStackManipulation(this.access.resolve((FieldDescription.InDefinedShape)var6.asDefined()).toStackManipulation()) : new Target.ForStackManipulation(new StackManipulation.Compound(new StackManipulation[]{this.access.resolve((FieldDescription.InDefinedShape)var6.asDefined()).toStackManipulation(), MethodVariableAccess.REFERENCE.loadFrom(var4.argument(0)), MethodInvocation.invoke((MethodDescription.InDefinedShape)(new MethodDescription.Latent(JavaType.METHOD_HANDLE.getTypeStub(), new MethodDescription.Token("bindTo", 1, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), new TypeList.Generic.Explicit(new TypeDefinition[]{TypeDefinition.Sort.describe(Object.class)})))))}));
            }
         }

         protected abstract FieldDescription resolve(TypeDescription var1, MethodDescription var2);

         public static enum Access {
            private static final Access[] $VALUES;
            GETTER,
            SETTER;

            static {
               Access var0 = new Access("GETTER", 0) {
                  protected JavaConstant.MethodHandle resolve(FieldDescription.InDefinedShape var1) {
                     return JavaConstant.MethodHandle.ofGetter(var1);
                  }
               };
               GETTER = var0;
               Access var1 = new Access("SETTER", 1) {
                  protected JavaConstant.MethodHandle resolve(FieldDescription.InDefinedShape var1) {
                     return JavaConstant.MethodHandle.ofSetter(var1);
                  }
               };
               SETTER = var1;
               $VALUES = new Access[]{var0, var1};
            }

            private Access() {
            }

            // $FF: synthetic method
            Access(Object var3) {
               this();
            }

            protected abstract JavaConstant.MethodHandle resolve(FieldDescription.InDefinedShape var1);
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Resolved extends ForFieldHandle {
            private final FieldDescription fieldDescription;

            public Resolved(Access var1, FieldDescription var2) {
               super(var1);
               this.fieldDescription = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.fieldDescription.equals(((Resolved)var1).fieldDescription);
               }
            }

            public int hashCode() {
               return super.hashCode() * 31 + this.fieldDescription.hashCode();
            }

            protected FieldDescription resolve(TypeDescription var1, MethodDescription var2) {
               StringBuilder var3;
               if (!this.fieldDescription.isStatic() && !this.fieldDescription.getDeclaringType().asErasure().isAssignableFrom(var1)) {
                  var3 = new StringBuilder();
                  var3.append(this.fieldDescription);
                  var3.append(" is no member of ");
                  var3.append(var1);
                  throw new IllegalStateException(var3.toString());
               } else if (this.fieldDescription.isVisibleTo(var1)) {
                  return this.fieldDescription;
               } else {
                  var3 = new StringBuilder();
                  var3.append("Cannot access ");
                  var3.append(this.fieldDescription);
                  var3.append(" from ");
                  var3.append(var1);
                  throw new IllegalStateException(var3.toString());
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class Factory<T extends Annotation> implements Factory<T> {
               private final Access access;
               private final Class<T> annotationType;
               private final FieldDescription fieldDescription;

               public Factory(Class<T> var1, FieldDescription var2, Access var3) {
                  this.annotationType = var1;
                  this.fieldDescription = var2;
                  this.access = var3;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     Access var2 = this.access;
                     Factory var3 = (Factory)var1;
                     if (!var2.equals(var3.access)) {
                        return false;
                     } else if (!this.annotationType.equals(var3.annotationType)) {
                        return false;
                     } else {
                        return this.fieldDescription.equals(var3.fieldDescription);
                     }
                  }
               }

               public Class<T> getAnnotationType() {
                  return this.annotationType;
               }

               public int hashCode() {
                  return ((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.fieldDescription.hashCode()) * 31 + this.access.hashCode();
               }

               public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2, Factory.AdviceType var3) {
                  if (var1.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                     return new Resolved(this.access, this.fieldDescription);
                  } else {
                     StringBuilder var4 = new StringBuilder();
                     var4.append("Cannot assign method handle to ");
                     var4.append(var1);
                     throw new IllegalStateException(var4.toString());
                  }
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public abstract static class Unresolved extends ForFieldHandle {
            protected static final String BEAN_PROPERTY = "";
            private final String name;

            public Unresolved(Access var1, String var2) {
               super(var1);
               this.name = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.name.equals(((Unresolved)var1).name);
               }
            }

            protected abstract FieldLocator fieldLocator(TypeDescription var1);

            public int hashCode() {
               return super.hashCode() * 31 + this.name.hashCode();
            }

            protected FieldDescription resolve(TypeDescription var1, MethodDescription var2) {
               FieldLocator var3 = this.fieldLocator(var1);
               FieldLocator.Resolution var4;
               if (this.name.equals("")) {
                  var4 = FieldLocator.Resolution.Simple.ofBeanAccessor(var3, var2);
               } else {
                  var4 = var3.locate(this.name);
               }

               if (var4.isResolved()) {
                  return var4.getField();
               } else {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Cannot locate field named ");
                  var5.append(this.name);
                  var5.append(" for ");
                  var5.append(var1);
                  throw new IllegalStateException(var5.toString());
               }
            }

            protected static enum ReaderFactory implements Factory<FieldGetterHandle> {
               private static final ReaderFactory[] $VALUES;
               private static final MethodDescription.InDefinedShape FIELD_GETTER_HANDLE_DECLARING_TYPE;
               private static final MethodDescription.InDefinedShape FIELD_GETTER_HANDLE_VALUE;
               INSTANCE;

               static {
                  ReaderFactory var0 = new ReaderFactory("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new ReaderFactory[]{var0};
                  MethodList var1 = TypeDescription.ForLoadedType.of(FieldGetterHandle.class).getDeclaredMethods();
                  FIELD_GETTER_HANDLE_VALUE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("value"))).getOnly();
                  FIELD_GETTER_HANDLE_DECLARING_TYPE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("declaringType"))).getOnly();
               }

               public Class<FieldGetterHandle> getAnnotationType() {
                  return FieldGetterHandle.class;
               }

               public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<FieldGetterHandle> var2, Factory.AdviceType var3) {
                  if (var1.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                     TypeDescription var4 = (TypeDescription)var2.getValue(FIELD_GETTER_HANDLE_DECLARING_TYPE).resolve(TypeDescription.class);
                     Object var5;
                     if (var4.represents(Void.TYPE)) {
                        var5 = new WithImplicitType(Advice.OffsetMapping.ForFieldHandle.Access.GETTER, (String)var2.getValue(FIELD_GETTER_HANDLE_VALUE).resolve(String.class));
                     } else {
                        var5 = new WithExplicitType(Advice.OffsetMapping.ForFieldHandle.Access.GETTER, (String)var2.getValue(FIELD_GETTER_HANDLE_VALUE).resolve(String.class), var4);
                     }

                     return (OffsetMapping)var5;
                  } else {
                     StringBuilder var6 = new StringBuilder();
                     var6.append("Cannot assign method handle to ");
                     var6.append(var1);
                     throw new IllegalStateException(var6.toString());
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class WithExplicitType extends Unresolved {
               private final TypeDescription declaringType;

               public WithExplicitType(Access var1, String var2, TypeDescription var3) {
                  super(var1, var2);
                  this.declaringType = var3;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (!super.equals(var1)) {
                     return false;
                  } else if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.declaringType.equals(((WithExplicitType)var1).declaringType);
                  }
               }

               protected FieldLocator fieldLocator(TypeDescription var1) {
                  if (!this.declaringType.represents(TargetType.class) && !var1.isAssignableTo(this.declaringType)) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append(this.declaringType);
                     var2.append(" is no super type of ");
                     var2.append(var1);
                     throw new IllegalStateException(var2.toString());
                  } else {
                     return new FieldLocator.ForExactType(TargetType.resolve(this.declaringType, var1));
                  }
               }

               public int hashCode() {
                  return super.hashCode() * 31 + this.declaringType.hashCode();
               }
            }

            public static class WithImplicitType extends Unresolved {
               public WithImplicitType(Access var1, String var2) {
                  super(var1, var2);
               }

               protected FieldLocator fieldLocator(TypeDescription var1) {
                  return new FieldLocator.ForClassHierarchy(var1);
               }
            }

            protected static enum WriterFactory implements Factory<FieldSetterHandle> {
               private static final WriterFactory[] $VALUES;
               private static final MethodDescription.InDefinedShape FIELD_SETTER_HANDLE_DECLARING_TYPE;
               private static final MethodDescription.InDefinedShape FIELD_SETTER_HANDLE_VALUE;
               INSTANCE;

               static {
                  WriterFactory var0 = new WriterFactory("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new WriterFactory[]{var0};
                  MethodList var1 = TypeDescription.ForLoadedType.of(FieldSetterHandle.class).getDeclaredMethods();
                  FIELD_SETTER_HANDLE_VALUE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("value"))).getOnly();
                  FIELD_SETTER_HANDLE_DECLARING_TYPE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("declaringType"))).getOnly();
               }

               public Class<FieldSetterHandle> getAnnotationType() {
                  return FieldSetterHandle.class;
               }

               public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<FieldSetterHandle> var2, Factory.AdviceType var3) {
                  if (var1.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                     TypeDescription var4 = (TypeDescription)var2.getValue(FIELD_SETTER_HANDLE_DECLARING_TYPE).resolve(TypeDescription.class);
                     Object var5;
                     if (var4.represents(Void.TYPE)) {
                        var5 = new WithImplicitType(Advice.OffsetMapping.ForFieldHandle.Access.SETTER, (String)var2.getValue(FIELD_SETTER_HANDLE_VALUE).resolve(String.class));
                     } else {
                        var5 = new WithExplicitType(Advice.OffsetMapping.ForFieldHandle.Access.SETTER, (String)var2.getValue(FIELD_SETTER_HANDLE_VALUE).resolve(String.class), var4);
                     }

                     return (OffsetMapping)var5;
                  } else {
                     StringBuilder var6 = new StringBuilder();
                     var6.append("Cannot assign method handle to ");
                     var6.append(var1);
                     throw new IllegalStateException(var6.toString());
                  }
               }
            }
         }
      }

      public static enum ForInstrumentedMethod implements OffsetMapping {
         private static final ForInstrumentedMethod[] $VALUES;
         CONSTRUCTOR,
         EXECUTABLE,
         METHOD,
         METHOD_HANDLE,
         METHOD_TYPE;

         static {
            ForInstrumentedMethod var1 = new ForInstrumentedMethod("METHOD", 0) {
               protected boolean isRepresentable(MethodDescription var1) {
                  return var1.isMethod();
               }

               protected Target resolve(MethodDescription.InDefinedShape var1) {
                  return Advice.OffsetMapping.Target.ForStackManipulation.of(var1);
               }
            };
            METHOD = var1;
            ForInstrumentedMethod var4 = new ForInstrumentedMethod("CONSTRUCTOR", 1) {
               protected boolean isRepresentable(MethodDescription var1) {
                  return var1.isConstructor();
               }

               protected Target resolve(MethodDescription.InDefinedShape var1) {
                  return Advice.OffsetMapping.Target.ForStackManipulation.of(var1);
               }
            };
            CONSTRUCTOR = var4;
            ForInstrumentedMethod var2 = new ForInstrumentedMethod("EXECUTABLE", 2) {
               protected boolean isRepresentable(MethodDescription var1) {
                  return true;
               }

               protected Target resolve(MethodDescription.InDefinedShape var1) {
                  return Advice.OffsetMapping.Target.ForStackManipulation.of(var1);
               }
            };
            EXECUTABLE = var2;
            ForInstrumentedMethod var0 = new ForInstrumentedMethod("METHOD_HANDLE", 3) {
               protected boolean isRepresentable(MethodDescription var1) {
                  return true;
               }

               protected Target resolve(MethodDescription.InDefinedShape var1) {
                  return new Target.ForStackManipulation(JavaConstant.MethodHandle.of(var1).toStackManipulation());
               }
            };
            METHOD_HANDLE = var0;
            ForInstrumentedMethod var3 = new ForInstrumentedMethod("METHOD_TYPE", 4) {
               protected boolean isRepresentable(MethodDescription var1) {
                  return true;
               }

               protected Target resolve(MethodDescription.InDefinedShape var1) {
                  return new Target.ForStackManipulation(JavaConstant.MethodType.of((MethodDescription)var1).toStackManipulation());
               }
            };
            METHOD_TYPE = var3;
            $VALUES = new ForInstrumentedMethod[]{var1, var4, var2, var0, var3};
         }

         private ForInstrumentedMethod() {
         }

         // $FF: synthetic method
         ForInstrumentedMethod(Object var3) {
            this();
         }

         protected abstract boolean isRepresentable(MethodDescription var1);

         protected abstract Target resolve(MethodDescription.InDefinedShape var1);

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            if (this.isRepresentable(var2)) {
               return this.resolve((MethodDescription.InDefinedShape)var2.asDefined());
            } else {
               StringBuilder var6 = new StringBuilder();
               var6.append("Cannot represent ");
               var6.append(var2);
               var6.append(" as the specified constant");
               throw new IllegalStateException(var6.toString());
            }
         }
      }

      public static enum ForInstrumentedType implements OffsetMapping {
         private static final ForInstrumentedType[] $VALUES;
         INSTANCE;

         static {
            ForInstrumentedType var0 = new ForInstrumentedType("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForInstrumentedType[]{var0};
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            return Advice.OffsetMapping.Target.ForStackManipulation.of(var1);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForLocalValue implements OffsetMapping {
         private final TypeDescription.Generic localType;
         private final String name;
         private final TypeDescription.Generic target;

         public ForLocalValue(TypeDescription.Generic var1, TypeDescription.Generic var2, String var3) {
            this.target = var1;
            this.localType = var2;
            this.name = var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               String var2 = this.name;
               ForLocalValue var3 = (ForLocalValue)var1;
               if (!var2.equals(var3.name)) {
                  return false;
               } else if (!this.target.equals(var3.target)) {
                  return false;
               } else {
                  return this.localType.equals(var3.localType);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.localType.hashCode()) * 31 + this.name.hashCode();
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            StackManipulation var6 = var3.assign(this.localType, this.target, Assigner.Typing.STATIC);
            StackManipulation var8 = var3.assign(this.target, this.localType, Assigner.Typing.STATIC);
            if (var6.isValid() && var8.isValid()) {
               return new Target.ForVariable.ReadWrite(this.target, var4.named(this.name), var6, var8);
            } else {
               StringBuilder var7 = new StringBuilder();
               var7.append("Cannot assign ");
               var7.append(this.localType);
               var7.append(" to ");
               var7.append(this.target);
               throw new IllegalStateException(var7.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Factory implements Factory<Local> {
            protected static final MethodDescription.InDefinedShape LOCAL_VALUE = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Local.class).getDeclaredMethods().filter(ElementMatchers.named("value"))).getOnly();
            private final Map<String, TypeDefinition> namedTypes;

            protected Factory(Map<String, TypeDefinition> var1) {
               this.namedTypes = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.namedTypes.equals(((Factory)var1).namedTypes);
               }
            }

            public Class<Local> getAnnotationType() {
               return Local.class;
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.namedTypes.hashCode();
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<Local> var2, Factory.AdviceType var3) {
               String var5 = (String)var2.getValue(LOCAL_VALUE).resolve(String.class);
               TypeDefinition var6 = (TypeDefinition)this.namedTypes.get(var5);
               if (var6 != null) {
                  return new ForLocalValue(var1.getType(), var6.asGenericType(), var5);
               } else {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Named local variable is unknown: ");
                  var4.append(var5);
                  throw new IllegalStateException(var4.toString());
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForOrigin implements OffsetMapping {
         private static final char DELIMITER = '#';
         private static final char ESCAPE = '\\';
         private final List<Renderer> renderers;

         public ForOrigin(List<Renderer> var1) {
            this.renderers = var1;
         }

         public static OffsetMapping parse(String var0) {
            if (var0.equals("")) {
               return new ForOrigin(Collections.singletonList(Advice.OffsetMapping.ForOrigin.Renderer.ForStringRepresentation.INSTANCE));
            } else {
               ArrayList var6 = new ArrayList(var0.length());
               int var1 = var0.indexOf(35);

               int var2;
               for(var2 = 0; var1 != -1; var1 = var0.indexOf(35, var1)) {
                  label62: {
                     int var3;
                     StringBuilder var5;
                     if (var1 != 0) {
                        var3 = var1 - 1;
                        if (var0.charAt(var3) == '\\' && (var1 == 1 || var0.charAt(var1 - 2) != '\\')) {
                           var5 = new StringBuilder();
                           var5.append(var0.substring(var2, Math.max(0, var3)));
                           var5.append('#');
                           var6.add(new Renderer.ForConstantValue(var5.toString()));
                           ++var1;
                           break label62;
                        }
                     }

                     int var4 = var0.length();
                     var3 = var1 + 1;
                     if (var4 == var3) {
                        var5 = new StringBuilder();
                        var5.append("Missing sort descriptor for ");
                        var5.append(var0);
                        var5.append(" at index ");
                        var5.append(var1);
                        throw new IllegalStateException(var5.toString());
                     }

                     var6.add(new Renderer.ForConstantValue(var0.substring(var2, var1).replace("\\\\", "\\")));
                     char var7 = var0.charAt(var3);
                     if (var7 != 'd') {
                        if (var7 != 'm') {
                           if (var7 != 'p') {
                              switch (var7) {
                                 case 'r':
                                    var6.add(Advice.OffsetMapping.ForOrigin.Renderer.ForReturnTypeName.INSTANCE);
                                    break;
                                 case 's':
                                    var6.add(Advice.OffsetMapping.ForOrigin.Renderer.ForJavaSignature.INSTANCE);
                                    break;
                                 case 't':
                                    var6.add(Advice.OffsetMapping.ForOrigin.Renderer.ForTypeName.INSTANCE);
                                    break;
                                 default:
                                    var5 = new StringBuilder();
                                    var5.append("Illegal sort descriptor ");
                                    var5.append(var0.charAt(var3));
                                    var5.append(" for ");
                                    var5.append(var0);
                                    throw new IllegalStateException(var5.toString());
                              }
                           } else {
                              var6.add(Advice.OffsetMapping.ForOrigin.Renderer.ForPropertyName.INSTANCE);
                           }
                        } else {
                           var6.add(Advice.OffsetMapping.ForOrigin.Renderer.ForMethodName.INSTANCE);
                        }
                     } else {
                        var6.add(Advice.OffsetMapping.ForOrigin.Renderer.ForDescriptor.INSTANCE);
                     }

                     var1 += 2;
                  }

                  var2 = var1;
               }

               var6.add(new Renderer.ForConstantValue(var0.substring(var2)));
               return new ForOrigin(var6);
            }
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.renderers.equals(((ForOrigin)var1).renderers);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.renderers.hashCode();
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            StringBuilder var6 = new StringBuilder();
            Iterator var7 = this.renderers.iterator();

            while(var7.hasNext()) {
               var6.append(((Renderer)var7.next()).apply(var1, var2));
            }

            return Advice.OffsetMapping.Target.ForStackManipulation.of((Object)var6.toString());
         }

         protected static enum Factory implements Factory<Origin> {
            private static final Factory[] $VALUES;
            INSTANCE;

            private static final MethodDescription.InDefinedShape ORIGIN_VALUE;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
               ORIGIN_VALUE = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Origin.class).getDeclaredMethods().filter(ElementMatchers.named("value"))).getOnly();
            }

            public Class<Origin> getAnnotationType() {
               return Origin.class;
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<Origin> var2, Factory.AdviceType var3) {
               if (var1.getType().asErasure().represents(Class.class)) {
                  return Advice.OffsetMapping.ForInstrumentedType.INSTANCE;
               } else if (var1.getType().asErasure().represents(Method.class)) {
                  return Advice.OffsetMapping.ForInstrumentedMethod.METHOD;
               } else if (var1.getType().asErasure().represents(Constructor.class)) {
                  return Advice.OffsetMapping.ForInstrumentedMethod.CONSTRUCTOR;
               } else if (JavaType.EXECUTABLE.getTypeStub().equals(var1.getType().asErasure())) {
                  return Advice.OffsetMapping.ForInstrumentedMethod.EXECUTABLE;
               } else if (JavaType.METHOD_HANDLE.getTypeStub().equals(var1.getType().asErasure())) {
                  return Advice.OffsetMapping.ForInstrumentedMethod.METHOD_HANDLE;
               } else if (JavaType.METHOD_TYPE.getTypeStub().equals(var1.getType().asErasure())) {
                  return Advice.OffsetMapping.ForInstrumentedMethod.METHOD_TYPE;
               } else if (JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().equals(var1.getType().asErasure())) {
                  return new ForStackManipulation(MethodInvocation.lookup(), JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().asGenericType(), var1.getType(), Assigner.Typing.STATIC);
               } else if (var1.getType().asErasure().isAssignableFrom(String.class)) {
                  return Advice.OffsetMapping.ForOrigin.parse((String)var2.getValue(ORIGIN_VALUE).resolve(String.class));
               } else {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Non-supported type ");
                  var4.append(var1.getType());
                  var4.append(" for @Origin annotation");
                  throw new IllegalStateException(var4.toString());
               }
            }
         }

         public interface Renderer {
            String apply(TypeDescription var1, MethodDescription var2);

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForConstantValue implements Renderer {
               private final String value;

               public ForConstantValue(String var1) {
                  this.value = var1;
               }

               public String apply(TypeDescription var1, MethodDescription var2) {
                  return this.value;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.value.equals(((ForConstantValue)var1).value);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.value.hashCode();
               }
            }

            public static enum ForDescriptor implements Renderer {
               private static final ForDescriptor[] $VALUES;
               INSTANCE;

               public static final char SYMBOL = 'd';

               static {
                  ForDescriptor var0 = new ForDescriptor("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new ForDescriptor[]{var0};
               }

               public String apply(TypeDescription var1, MethodDescription var2) {
                  return var2.getDescriptor();
               }
            }

            public static enum ForJavaSignature implements Renderer {
               private static final ForJavaSignature[] $VALUES;
               INSTANCE;

               public static final char SYMBOL = 's';

               static {
                  ForJavaSignature var0 = new ForJavaSignature("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new ForJavaSignature[]{var0};
               }

               public String apply(TypeDescription var1, MethodDescription var2) {
                  StringBuilder var5 = new StringBuilder("(");
                  Iterator var6 = var2.getParameters().asTypeList().asErasures().iterator();

                  TypeDescription var4;
                  for(boolean var3 = false; var6.hasNext(); var5.append(var4.getName())) {
                     var4 = (TypeDescription)var6.next();
                     if (var3) {
                        var5.append(',');
                     } else {
                        var3 = true;
                     }
                  }

                  var5.append(')');
                  return var5.toString();
               }
            }

            public static enum ForMethodName implements Renderer {
               private static final ForMethodName[] $VALUES;
               INSTANCE;

               public static final char SYMBOL = 'm';

               static {
                  ForMethodName var0 = new ForMethodName("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new ForMethodName[]{var0};
               }

               public String apply(TypeDescription var1, MethodDescription var2) {
                  return var2.getInternalName();
               }
            }

            public static enum ForPropertyName implements Renderer {
               private static final ForPropertyName[] $VALUES;
               INSTANCE;

               public static final char SYMBOL = 'p';

               static {
                  ForPropertyName var0 = new ForPropertyName("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new ForPropertyName[]{var0};
               }

               public String apply(TypeDescription var1, MethodDescription var2) {
                  return FieldAccessor.FieldNameExtractor.ForBeanProperty.INSTANCE.resolve(var2);
               }
            }

            public static enum ForReturnTypeName implements Renderer {
               private static final ForReturnTypeName[] $VALUES;
               INSTANCE;

               public static final char SYMBOL = 'r';

               static {
                  ForReturnTypeName var0 = new ForReturnTypeName("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new ForReturnTypeName[]{var0};
               }

               public String apply(TypeDescription var1, MethodDescription var2) {
                  return var2.getReturnType().asErasure().getName();
               }
            }

            public static enum ForStringRepresentation implements Renderer {
               private static final ForStringRepresentation[] $VALUES;
               INSTANCE;

               static {
                  ForStringRepresentation var0 = new ForStringRepresentation("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new ForStringRepresentation[]{var0};
               }

               public String apply(TypeDescription var1, MethodDescription var2) {
                  return var2.toString();
               }
            }

            public static enum ForTypeName implements Renderer {
               private static final ForTypeName[] $VALUES;
               INSTANCE;

               public static final char SYMBOL = 't';

               static {
                  ForTypeName var0 = new ForTypeName("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new ForTypeName[]{var0};
               }

               public String apply(TypeDescription var1, MethodDescription var2) {
                  return var1.getName();
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForReturnValue implements OffsetMapping {
         private final boolean readOnly;
         private final TypeDescription.Generic target;
         private final Assigner.Typing typing;

         protected ForReturnValue(TypeDescription.Generic var1, AnnotationDescription.Loadable<Return> var2) {
            this(var1, (Boolean)var2.getValue(Advice.OffsetMapping.ForReturnValue.Factory.RETURN_READ_ONLY).resolve(Boolean.class), (Assigner.Typing)((EnumerationDescription)var2.getValue(Advice.OffsetMapping.ForReturnValue.Factory.RETURN_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class));
         }

         public ForReturnValue(TypeDescription.Generic var1, boolean var2, Assigner.Typing var3) {
            this.target = var1;
            this.readOnly = var2;
            this.typing = var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.readOnly;
               ForReturnValue var3 = (ForReturnValue)var1;
               if (var2 != var3.readOnly) {
                  return false;
               } else if (!this.typing.equals(var3.typing)) {
                  return false;
               } else {
                  return this.target.equals(var3.target);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.readOnly) * 31 + this.typing.hashCode();
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            StackManipulation var6 = var3.assign(var2.getReturnType(), this.target, this.typing);
            StringBuilder var7;
            if (var6.isValid()) {
               Object var8;
               if (this.readOnly) {
                  if (var2.getReturnType().represents(Void.TYPE)) {
                     var8 = new Target.ForDefaultValue.ReadOnly(this.target);
                  } else {
                     var8 = new Target.ForVariable.ReadOnly(var2.getReturnType(), var4.returned(), var6);
                  }

                  return (Target)var8;
               } else {
                  StackManipulation var9 = var3.assign(this.target, var2.getReturnType(), this.typing);
                  if (var9.isValid()) {
                     if (var2.getReturnType().represents(Void.TYPE)) {
                        var8 = new Target.ForDefaultValue.ReadWrite(this.target);
                     } else {
                        var8 = new Target.ForVariable.ReadWrite(var2.getReturnType(), var4.returned(), var6, var9);
                     }

                     return (Target)var8;
                  } else {
                     var7 = new StringBuilder();
                     var7.append("Cannot assign ");
                     var7.append(this.target);
                     var7.append(" to ");
                     var7.append(var2.getReturnType());
                     throw new IllegalStateException(var7.toString());
                  }
               }
            } else {
               var7 = new StringBuilder();
               var7.append("Cannot assign ");
               var7.append(var2.getReturnType());
               var7.append(" to ");
               var7.append(this.target);
               throw new IllegalStateException(var7.toString());
            }
         }

         protected static enum Factory implements Factory<Return> {
            private static final Factory[] $VALUES;
            INSTANCE;

            private static final MethodDescription.InDefinedShape RETURN_READ_ONLY;
            private static final MethodDescription.InDefinedShape RETURN_TYPING;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
               MethodList var1 = TypeDescription.ForLoadedType.of(Return.class).getDeclaredMethods();
               RETURN_READ_ONLY = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("readOnly"))).getOnly();
               RETURN_TYPING = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("typing"))).getOnly();
            }

            public Class<Return> getAnnotationType() {
               return Return.class;
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<Return> var2, Factory.AdviceType var3) {
               if (var3.isDelegation() && !(Boolean)var2.getValue(RETURN_READ_ONLY).resolve(Boolean.class)) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Cannot write return value for ");
                  var4.append(var1);
                  var4.append(" in read-only context");
                  throw new IllegalStateException(var4.toString());
               } else {
                  return new ForReturnValue(var1.getType(), var2);
               }
            }
         }
      }

      public static enum ForSelfCallHandle implements OffsetMapping {
         private static final ForSelfCallHandle[] $VALUES;
         BOUND,
         UNBOUND;

         static {
            ForSelfCallHandle var0 = new ForSelfCallHandle("BOUND", 0) {
               protected StackManipulation decorate(MethodDescription var1, StackManipulation var2) {
                  byte var3;
                  if (var1.isStatic()) {
                     var3 = 0;
                  } else {
                     var3 = 2;
                  }

                  ArrayList var4 = new ArrayList(var3 + 1 + var1.getParameters().size() * 3);
                  var4.add(var2);
                  if (!var1.isStatic()) {
                     var4.add(MethodVariableAccess.loadThis());
                     var4.add(MethodInvocation.invoke((MethodDescription.InDefinedShape)(new MethodDescription.Latent(JavaType.METHOD_HANDLE.getTypeStub(), new MethodDescription.Token("bindTo", 1, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), new TypeList.Generic.Explicit(new TypeDefinition[]{TypeDefinition.Sort.describe(Object.class)}))))));
                  }

                  if (!var1.getParameters().isEmpty()) {
                     ArrayList var8 = new ArrayList(var1.getParameters().size());

                     Object var7;
                     for(Iterator var5 = var1.getParameters().iterator(); var5.hasNext(); var8.add(var7)) {
                        ParameterDescription var6 = (ParameterDescription)var5.next();
                        if (var6.getType().isPrimitive()) {
                           var7 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.load(var6), Assigner.DEFAULT.assign(var6.getType(), var6.getType().asErasure().asBoxed().asGenericType(), Assigner.Typing.STATIC)});
                        } else {
                           var7 = MethodVariableAccess.load(var6);
                        }
                     }

                     var4.add(IntegerConstant.forValue(0));
                     var4.add(ArrayFactory.forType(TypeDescription.ForLoadedType.of(Object.class).asGenericType()).withValues(var8));
                     var4.add(MethodInvocation.invoke((MethodDescription.InDefinedShape)(new MethodDescription.Latent(JavaType.METHOD_HANDLES.getTypeStub(), new MethodDescription.Token("insertArguments", 9, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), new TypeList.Generic.Explicit(new TypeDefinition[]{JavaType.METHOD_HANDLE.getTypeStub(), TypeDefinition.Sort.describe(Integer.TYPE), TypeDefinition.Sort.describe(Object[].class)}))))));
                  }

                  return new StackManipulation.Compound(var4);
               }
            };
            BOUND = var0;
            ForSelfCallHandle var1 = new ForSelfCallHandle("UNBOUND", 1) {
               protected StackManipulation decorate(MethodDescription var1, StackManipulation var2) {
                  return var2;
               }
            };
            UNBOUND = var1;
            $VALUES = new ForSelfCallHandle[]{var0, var1};
         }

         private ForSelfCallHandle() {
         }

         // $FF: synthetic method
         ForSelfCallHandle(Object var3) {
            this();
         }

         protected abstract StackManipulation decorate(MethodDescription var1, StackManipulation var2);

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            if (var2.isMethod()) {
               JavaConstant.MethodHandle var6;
               if (var2.isStatic()) {
                  var6 = JavaConstant.MethodHandle.of((MethodDescription.InDefinedShape)var2.asDefined());
               } else {
                  var6 = JavaConstant.MethodHandle.ofSpecial((MethodDescription.InDefinedShape)var2.asDefined(), var1);
               }

               return new Target.ForStackManipulation(this.decorate(var2, var6.toStackManipulation()));
            } else {
               throw new IllegalStateException();
            }
         }

         protected static enum Factory implements Factory<SelfCallHandle> {
            private static final Factory[] $VALUES;
            INSTANCE;

            private static final MethodDescription.InDefinedShape SELF_CALL_HANDLE_BOUND;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
               SELF_CALL_HANDLE_BOUND = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(SelfCallHandle.class).getDeclaredMethods().filter(ElementMatchers.named("bound"))).getOnly();
            }

            public Class<SelfCallHandle> getAnnotationType() {
               return SelfCallHandle.class;
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<SelfCallHandle> var2, Factory.AdviceType var3) {
               if (var1.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                  ForSelfCallHandle var4;
                  if ((Boolean)var2.getValue(SELF_CALL_HANDLE_BOUND).resolve(Boolean.class)) {
                     var4 = Advice.OffsetMapping.ForSelfCallHandle.BOUND;
                  } else {
                     var4 = Advice.OffsetMapping.ForSelfCallHandle.UNBOUND;
                  }

                  return var4;
               } else {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Cannot assign a MethodHandle to ");
                  var5.append(var1);
                  throw new IllegalStateException(var5.toString());
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForSerializedValue implements OffsetMapping {
         private final StackManipulation deserialization;
         private final TypeDescription.Generic target;
         private final TypeDescription typeDescription;

         public ForSerializedValue(TypeDescription.Generic var1, TypeDescription var2, StackManipulation var3) {
            this.target = var1;
            this.typeDescription = var2;
            this.deserialization = var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               TypeDescription.Generic var2 = this.target;
               ForSerializedValue var3 = (ForSerializedValue)var1;
               if (!var2.equals(var3.target)) {
                  return false;
               } else if (!this.typeDescription.equals(var3.typeDescription)) {
                  return false;
               } else {
                  return this.deserialization.equals(var3.deserialization);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.typeDescription.hashCode()) * 31 + this.deserialization.hashCode();
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            StackManipulation var6 = var3.assign(this.typeDescription.asGenericType(), this.target, Assigner.Typing.DYNAMIC);
            if (var6.isValid()) {
               return new Target.ForStackManipulation(new StackManipulation.Compound(new StackManipulation[]{this.deserialization, var6}));
            } else {
               StringBuilder var7 = new StringBuilder();
               var7.append("Cannot assign ");
               var7.append(this.typeDescription);
               var7.append(" to ");
               var7.append(this.target);
               throw new IllegalStateException(var7.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Factory<T extends Annotation> implements Factory<T> {
            private final Class<T> annotationType;
            private final StackManipulation deserialization;
            private final TypeDescription typeDescription;

            protected Factory(Class<T> var1, TypeDescription var2, StackManipulation var3) {
               this.annotationType = var1;
               this.typeDescription = var2;
               this.deserialization = var3;
            }

            public static <S extends Annotation, U extends Serializable> Factory<S> of(Class<S> var0, U var1, Class<? super U> var2) {
               if (var2.isInstance(var1)) {
                  return new Factory(var0, TypeDescription.ForLoadedType.of(var2), SerializedConstant.of(var1));
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append(var1);
                  var3.append(" is no instance of ");
                  var3.append(var2);
                  throw new IllegalArgumentException(var3.toString());
               }
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Class var2 = this.annotationType;
                  Factory var3 = (Factory)var1;
                  if (!var2.equals(var3.annotationType)) {
                     return false;
                  } else if (!this.typeDescription.equals(var3.typeDescription)) {
                     return false;
                  } else {
                     return this.deserialization.equals(var3.deserialization);
                  }
               }
            }

            public Class<T> getAnnotationType() {
               return this.annotationType;
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.typeDescription.hashCode()) * 31 + this.deserialization.hashCode();
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2, Factory.AdviceType var3) {
               return new ForSerializedValue(var1.getType(), this.typeDescription, this.deserialization);
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForStackManipulation implements OffsetMapping {
         private final StackManipulation stackManipulation;
         private final TypeDescription.Generic targetType;
         private final TypeDescription.Generic typeDescription;
         private final Assigner.Typing typing;

         public ForStackManipulation(StackManipulation var1, TypeDescription.Generic var2, TypeDescription.Generic var3, Assigner.Typing var4) {
            this.stackManipulation = var1;
            this.typeDescription = var2;
            this.targetType = var3;
            this.typing = var4;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               Assigner.Typing var2 = this.typing;
               ForStackManipulation var3 = (ForStackManipulation)var1;
               if (!var2.equals(var3.typing)) {
                  return false;
               } else if (!this.stackManipulation.equals(var3.stackManipulation)) {
                  return false;
               } else if (!this.typeDescription.equals(var3.typeDescription)) {
                  return false;
               } else {
                  return this.targetType.equals(var3.targetType);
               }
            }
         }

         public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDescription.hashCode()) * 31 + this.targetType.hashCode()) * 31 + this.typing.hashCode();
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            StackManipulation var6 = var3.assign(this.typeDescription, this.targetType, this.typing);
            if (var6.isValid()) {
               return new Target.ForStackManipulation(new StackManipulation.Compound(new StackManipulation[]{this.stackManipulation, var6}));
            } else {
               StringBuilder var7 = new StringBuilder();
               var7.append("Cannot assign ");
               var7.append(this.typeDescription);
               var7.append(" to ");
               var7.append(this.targetType);
               throw new IllegalStateException(var7.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Factory<T extends Annotation> implements Factory<T> {
            private final Class<T> annotationType;
            private final StackManipulation stackManipulation;
            private final TypeDescription.Generic typeDescription;

            public Factory(Class<T> var1, EnumerationDescription var2) {
               this(var1, FieldAccess.forEnumeration(var2), var2.getEnumerationType().asGenericType());
            }

            public Factory(Class<T> var1, TypeDescription var2) {
               this(var1, ClassConstant.of(var2), TypeDescription.ForLoadedType.of(Class.class).asGenericType());
            }

            public Factory(Class<T> var1, StackManipulation var2, TypeDescription.Generic var3) {
               this.annotationType = var1;
               this.stackManipulation = var2;
               this.typeDescription = var3;
            }

            public Factory(Class<T> var1, ConstantValue var2) {
               this(var1, var2.toStackManipulation(), var2.getTypeDescription().asGenericType());
            }

            public static <S extends Annotation> Factory<S> of(Class<S> var0, @MaybeNull Object var1) {
               Object var2;
               if (var1 == null) {
                  var2 = new OfDefaultValue(var0);
               } else {
                  var2 = new Factory(var0, ConstantValue.Simple.wrap(var1));
               }

               return (Factory)var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Class var2 = this.annotationType;
                  Factory var3 = (Factory)var1;
                  if (!var2.equals(var3.annotationType)) {
                     return false;
                  } else if (!this.stackManipulation.equals(var3.stackManipulation)) {
                     return false;
                  } else {
                     return this.typeDescription.equals(var3.typeDescription);
                  }
               }
            }

            public Class<T> getAnnotationType() {
               return this.annotationType;
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDescription.hashCode();
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2, Factory.AdviceType var3) {
               return new ForStackManipulation(this.stackManipulation, this.typeDescription, var1.getType(), Assigner.Typing.STATIC);
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class OfAnnotationProperty<T extends Annotation> implements Factory<T> {
            private final Class<T> annotationType;
            private final MethodDescription.InDefinedShape property;

            protected OfAnnotationProperty(Class<T> var1, MethodDescription.InDefinedShape var2) {
               this.annotationType = var1;
               this.property = var2;
            }

            public static <S extends Annotation> Factory<S> of(Class<S> var0, String var1) {
               if (var0.isAnnotation()) {
                  try {
                     MethodDescription.ForLoadedMethod var6 = new MethodDescription.ForLoadedMethod(var0.getMethod(var1));
                     OfAnnotationProperty var7 = new OfAnnotationProperty(var0, var6);
                     return var7;
                  } catch (NoSuchMethodException var4) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("Cannot find a property ");
                     var2.append(var1);
                     var2.append(" on ");
                     var2.append(var0);
                     throw new IllegalArgumentException(var2.toString(), var4);
                  }
               } else {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Not an annotation type: ");
                  var5.append(var0);
                  throw new IllegalArgumentException(var5.toString());
               }
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Class var2 = this.annotationType;
                  OfAnnotationProperty var3 = (OfAnnotationProperty)var1;
                  if (!var2.equals(var3.annotationType)) {
                     return false;
                  } else {
                     return this.property.equals(var3.property);
                  }
               }
            }

            public Class<T> getAnnotationType() {
               return this.annotationType;
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.property.hashCode();
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2, Factory.AdviceType var3) {
               ConstantValue var5 = ConstantValue.Simple.wrapOrNull(var2.getValue(this.property).resolve());
               if (var5 != null) {
                  return new ForStackManipulation(var5.toStackManipulation(), var5.getTypeDescription().asGenericType(), var1.getType(), Assigner.Typing.STATIC);
               } else {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Property does not represent a constant value: ");
                  var4.append(this.property);
                  throw new IllegalStateException(var4.toString());
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class OfDefaultValue<T extends Annotation> implements Factory<T> {
            private final Class<T> annotationType;

            public OfDefaultValue(Class<T> var1) {
               this.annotationType = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.annotationType.equals(((OfDefaultValue)var1).annotationType);
               }
            }

            public Class<T> getAnnotationType() {
               return this.annotationType;
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.annotationType.hashCode();
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2, Factory.AdviceType var3) {
               return new ForStackManipulation(DefaultValue.of(var1.getType()), var1.getType(), var1.getType(), Assigner.Typing.STATIC);
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class OfDynamicInvocation<T extends Annotation> implements Factory<T> {
            private final Class<T> annotationType;
            private final List<? extends JavaConstant> arguments;
            private final MethodDescription.InDefinedShape bootstrapMethod;

            public OfDynamicInvocation(Class<T> var1, MethodDescription.InDefinedShape var2, List<? extends JavaConstant> var3) {
               this.annotationType = var1;
               this.bootstrapMethod = var2;
               this.arguments = var3;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Class var2 = this.annotationType;
                  OfDynamicInvocation var3 = (OfDynamicInvocation)var1;
                  if (!var2.equals(var3.annotationType)) {
                     return false;
                  } else if (!this.bootstrapMethod.equals(var3.bootstrapMethod)) {
                     return false;
                  } else {
                     return this.arguments.equals(var3.arguments);
                  }
               }
            }

            public Class<T> getAnnotationType() {
               return this.annotationType;
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.bootstrapMethod.hashCode()) * 31 + this.arguments.hashCode();
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2, Factory.AdviceType var3) {
               StringBuilder var4;
               if (var1.getType().isInterface()) {
                  if (var1.getType().getInterfaces().isEmpty()) {
                     if (var1.getType().isPublic()) {
                        MethodList var5 = (MethodList)var1.getType().getDeclaredMethods().filter(ElementMatchers.isAbstract());
                        if (var5.size() == 1) {
                           return new ForStackManipulation(MethodInvocation.invoke(this.bootstrapMethod).dynamic(((MethodDescription)var5.getOnly()).getInternalName(), var1.getType().asErasure(), Collections.emptyList(), this.arguments), var1.getType(), var1.getType(), Assigner.Typing.STATIC);
                        } else {
                           var4 = new StringBuilder();
                           var4.append(var1.getType());
                           var4.append(" must declare exactly one abstract method");
                           throw new IllegalArgumentException(var4.toString());
                        }
                     } else {
                        var4 = new StringBuilder();
                        var4.append(var1.getType());
                        var4.append(" is mot public");
                        throw new IllegalArgumentException(var4.toString());
                     }
                  } else {
                     var4 = new StringBuilder();
                     var4.append(var1.getType());
                     var4.append(" must not extend other interfaces");
                     throw new IllegalArgumentException(var4.toString());
                  }
               } else {
                  var4 = new StringBuilder();
                  var4.append(var1.getType());
                  var4.append(" is not an interface");
                  throw new IllegalArgumentException(var4.toString());
               }
            }
         }
      }

      public static enum ForStubValue implements OffsetMapping, Factory<StubValue> {
         private static final ForStubValue[] $VALUES;
         INSTANCE;

         static {
            ForStubValue var0 = new ForStubValue("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForStubValue[]{var0};
         }

         public Class<StubValue> getAnnotationType() {
            return StubValue.class;
         }

         public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<StubValue> var2, Factory.AdviceType var3) {
            if (var1.getType().represents(Object.class)) {
               return this;
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("Cannot use StubValue on non-Object parameter type ");
               var4.append(var1);
               throw new IllegalStateException(var4.toString());
            }
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            return new Target.ForDefaultValue.ReadOnly(var2.getReturnType(), var3.assign(var2.getReturnType(), TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), Assigner.Typing.DYNAMIC));
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForThisReference implements OffsetMapping {
         private final boolean optional;
         private final boolean readOnly;
         private final TypeDescription.Generic target;
         private final Assigner.Typing typing;

         protected ForThisReference(TypeDescription.Generic var1, AnnotationDescription.Loadable<This> var2) {
            this(var1, (Boolean)var2.getValue(Advice.OffsetMapping.ForThisReference.Factory.THIS_READ_ONLY).resolve(Boolean.class), (Assigner.Typing)((EnumerationDescription)var2.getValue(Advice.OffsetMapping.ForThisReference.Factory.THIS_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class), (Boolean)var2.getValue(Advice.OffsetMapping.ForThisReference.Factory.THIS_OPTIONAL).resolve(Boolean.class));
         }

         public ForThisReference(TypeDescription.Generic var1, boolean var2, Assigner.Typing var3, boolean var4) {
            this.target = var1;
            this.readOnly = var2;
            this.typing = var3;
            this.optional = var4;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.readOnly;
               ForThisReference var3 = (ForThisReference)var1;
               if (var2 != var3.readOnly) {
                  return false;
               } else if (this.optional != var3.optional) {
                  return false;
               } else if (!this.typing.equals(var3.typing)) {
                  return false;
               } else {
                  return this.target.equals(var3.target);
               }
            }
         }

         public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.readOnly) * 31 + this.typing.hashCode()) * 31 + this.optional;
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            if (!var2.isStatic() && !var5.isPremature(var2)) {
               StackManipulation var8 = var3.assign(var1.asGenericType(), this.target, this.typing);
               StringBuilder var9;
               if (var8.isValid()) {
                  if (this.readOnly) {
                     return new Target.ForVariable.ReadOnly(var1.asGenericType(), var4.argument(0), var8);
                  } else {
                     StackManipulation var10 = var3.assign(this.target, var1.asGenericType(), this.typing);
                     if (var10.isValid()) {
                        return new Target.ForVariable.ReadWrite(var1.asGenericType(), var4.argument(0), var8, var10);
                     } else {
                        var9 = new StringBuilder();
                        var9.append("Cannot assign ");
                        var9.append(this.target);
                        var9.append(" to ");
                        var9.append(var1);
                        throw new IllegalStateException(var9.toString());
                     }
                  }
               } else {
                  var9 = new StringBuilder();
                  var9.append("Cannot assign ");
                  var9.append(var1);
                  var9.append(" to ");
                  var9.append(this.target);
                  throw new IllegalStateException(var9.toString());
               }
            } else if (this.optional) {
               Object var7;
               if (this.readOnly) {
                  var7 = new Target.ForDefaultValue.ReadOnly(var1);
               } else {
                  var7 = new Target.ForDefaultValue.ReadWrite(var1);
               }

               return (Target)var7;
            } else {
               StringBuilder var6 = new StringBuilder();
               var6.append("Cannot map this reference for static method or constructor start: ");
               var6.append(var2);
               throw new IllegalStateException(var6.toString());
            }
         }

         protected static enum Factory implements Factory<This> {
            private static final Factory[] $VALUES;
            INSTANCE;

            private static final MethodDescription.InDefinedShape THIS_OPTIONAL;
            private static final MethodDescription.InDefinedShape THIS_READ_ONLY;
            private static final MethodDescription.InDefinedShape THIS_TYPING;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
               MethodList var1 = TypeDescription.ForLoadedType.of(This.class).getDeclaredMethods();
               THIS_READ_ONLY = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("readOnly"))).getOnly();
               THIS_TYPING = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("typing"))).getOnly();
               THIS_OPTIONAL = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("optional"))).getOnly();
            }

            public Class<This> getAnnotationType() {
               return This.class;
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<This> var2, Factory.AdviceType var3) {
               if (var3.isDelegation() && !(Boolean)var2.getValue(THIS_READ_ONLY).resolve(Boolean.class)) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Cannot write to this reference for ");
                  var4.append(var1);
                  var4.append(" in read-only context");
                  throw new IllegalStateException(var4.toString());
               } else {
                  return new ForThisReference(var1.getType(), var2);
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForThrowable implements OffsetMapping {
         private final boolean readOnly;
         private final TypeDescription.Generic target;
         private final Assigner.Typing typing;

         protected ForThrowable(TypeDescription.Generic var1, AnnotationDescription.Loadable<Thrown> var2) {
            this(var1, (Boolean)var2.getValue(Advice.OffsetMapping.ForThrowable.Factory.THROWN_READ_ONLY).resolve(Boolean.class), (Assigner.Typing)((EnumerationDescription)var2.getValue(Advice.OffsetMapping.ForThrowable.Factory.THROWN_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class));
         }

         public ForThrowable(TypeDescription.Generic var1, boolean var2, Assigner.Typing var3) {
            this.target = var1;
            this.readOnly = var2;
            this.typing = var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.readOnly;
               ForThrowable var3 = (ForThrowable)var1;
               if (var2 != var3.readOnly) {
                  return false;
               } else if (!this.typing.equals(var3.typing)) {
                  return false;
               } else {
                  return this.target.equals(var3.target);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.readOnly) * 31 + this.typing.hashCode();
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            StackManipulation var6 = var3.assign(TypeDescription.ForLoadedType.of(Throwable.class).asGenericType(), this.target, this.typing);
            StringBuilder var7;
            if (var6.isValid()) {
               if (this.readOnly) {
                  return new Target.ForVariable.ReadOnly(TypeDescription.ForLoadedType.of(Throwable.class), var4.thrown(), var6);
               } else {
                  StackManipulation var8 = var3.assign(this.target, TypeDescription.ForLoadedType.of(Throwable.class).asGenericType(), this.typing);
                  if (var8.isValid()) {
                     return new Target.ForVariable.ReadWrite(TypeDescription.ForLoadedType.of(Throwable.class), var4.thrown(), var6, var8);
                  } else {
                     var7 = new StringBuilder();
                     var7.append("Cannot assign ");
                     var7.append(this.target);
                     var7.append(" to Throwable");
                     throw new IllegalStateException(var7.toString());
                  }
               }
            } else {
               var7 = new StringBuilder();
               var7.append("Cannot assign Throwable to ");
               var7.append(this.target);
               throw new IllegalStateException(var7.toString());
            }
         }

         protected static enum Factory implements Factory<Thrown> {
            private static final Factory[] $VALUES;
            INSTANCE;

            private static final MethodDescription.InDefinedShape THROWN_READ_ONLY;
            private static final MethodDescription.InDefinedShape THROWN_TYPING;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
               MethodList var1 = TypeDescription.ForLoadedType.of(Thrown.class).getDeclaredMethods();
               THROWN_READ_ONLY = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("readOnly"))).getOnly();
               THROWN_TYPING = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("typing"))).getOnly();
            }

            protected static Factory<?> of(MethodDescription.InDefinedShape var0) {
               Object var1;
               if (((TypeDescription)var0.getDeclaredAnnotations().ofType(OnMethodExit.class).getValue(Advice.ON_THROWABLE).resolve(TypeDescription.class)).represents(NoExceptionHandler.class)) {
                  var1 = new Factory.Illegal(Thrown.class);
               } else {
                  var1 = INSTANCE;
               }

               return (Factory)var1;
            }

            public Class<Thrown> getAnnotationType() {
               return Thrown.class;
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<Thrown> var2, Factory.AdviceType var3) {
               if (var3.isDelegation() && !(Boolean)var2.getValue(THROWN_READ_ONLY).resolve(Boolean.class)) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Cannot use writable ");
                  var4.append(var1);
                  var4.append(" on read-only parameter");
                  throw new IllegalStateException(var4.toString());
               } else {
                  return new ForThrowable(var1.getType(), var2);
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForUnusedValue implements OffsetMapping {
         private final TypeDefinition target;

         public ForUnusedValue(TypeDefinition var1) {
            this.target = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.target.equals(((ForUnusedValue)var1).target);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.target.hashCode();
         }

         public Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, Sort var5) {
            return new Target.ForDefaultValue.ReadWrite(this.target);
         }

         protected static enum Factory implements Factory<Unused> {
            private static final Factory[] $VALUES;
            INSTANCE;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
            }

            public Class<Unused> getAnnotationType() {
               return Unused.class;
            }

            public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<Unused> var2, Factory.AdviceType var3) {
               return new ForUnusedValue(var1.getType());
            }
         }
      }

      public static enum Sort {
         private static final Sort[] $VALUES;
         ENTER,
         EXIT;

         static {
            Sort var1 = new Sort("ENTER", 0) {
               public boolean isPremature(MethodDescription var1) {
                  return var1.isConstructor();
               }
            };
            ENTER = var1;
            Sort var0 = new Sort("EXIT", 1) {
               public boolean isPremature(MethodDescription var1) {
                  return false;
               }
            };
            EXIT = var0;
            $VALUES = new Sort[]{var1, var0};
         }

         private Sort() {
         }

         // $FF: synthetic method
         Sort(Object var3) {
            this();
         }

         public abstract boolean isPremature(MethodDescription var1);
      }

      public interface Target {
         StackManipulation resolveIncrement(int var1);

         StackManipulation resolveRead();

         StackManipulation resolveWrite();

         public abstract static class AbstractReadOnlyAdapter implements Target {
            public StackManipulation resolveIncrement(int var1) {
               throw new IllegalStateException("Cannot write to read-only value");
            }

            public StackManipulation resolveWrite() {
               throw new IllegalStateException("Cannot write to read-only value");
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public abstract static class ForArray implements Target {
            protected final TypeDescription.Generic target;
            protected final List<? extends StackManipulation> valueReads;

            protected ForArray(TypeDescription.Generic var1, List<? extends StackManipulation> var2) {
               this.target = var1;
               this.valueReads = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  TypeDescription.Generic var2 = this.target;
                  ForArray var3 = (ForArray)var1;
                  if (!var2.equals(var3.target)) {
                     return false;
                  } else {
                     return this.valueReads.equals(var3.valueReads);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.valueReads.hashCode();
            }

            public StackManipulation resolveIncrement(int var1) {
               throw new IllegalStateException("Cannot increment read-only array value");
            }

            public StackManipulation resolveRead() {
               return ArrayFactory.forType(this.target).withValues(this.valueReads);
            }

            public static class ReadOnly extends ForArray {
               public ReadOnly(TypeDescription.Generic var1, List<? extends StackManipulation> var2) {
                  super(var1, var2);
               }

               public StackManipulation resolveWrite() {
                  throw new IllegalStateException("Cannot write to read-only array value");
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ReadWrite extends ForArray {
               private final List<? extends StackManipulation> valueWrites;

               public ReadWrite(TypeDescription.Generic var1, List<? extends StackManipulation> var2, List<? extends StackManipulation> var3) {
                  super(var1, var2);
                  this.valueWrites = var3;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (!super.equals(var1)) {
                     return false;
                  } else if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.valueWrites.equals(((ReadWrite)var1).valueWrites);
                  }
               }

               public int hashCode() {
                  return super.hashCode() * 31 + this.valueWrites.hashCode();
               }

               public StackManipulation resolveWrite() {
                  return new StackManipulation.Compound(new StackManipulation[]{ArrayAccess.of(this.target).forEach(this.valueWrites), Removal.SINGLE});
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public abstract static class ForDefaultValue implements Target {
            protected final StackManipulation readAssignment;
            protected final TypeDefinition typeDefinition;

            protected ForDefaultValue(TypeDefinition var1, StackManipulation var2) {
               this.typeDefinition = var1;
               this.readAssignment = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  TypeDefinition var2 = this.typeDefinition;
                  ForDefaultValue var3 = (ForDefaultValue)var1;
                  if (!var2.equals(var3.typeDefinition)) {
                     return false;
                  } else {
                     return this.readAssignment.equals(var3.readAssignment);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.typeDefinition.hashCode()) * 31 + this.readAssignment.hashCode();
            }

            public StackManipulation resolveRead() {
               return new StackManipulation.Compound(new StackManipulation[]{DefaultValue.of(this.typeDefinition), this.readAssignment});
            }

            public static class ReadOnly extends ForDefaultValue {
               public ReadOnly(TypeDefinition var1) {
                  this(var1, StackManipulation.Trivial.INSTANCE);
               }

               public ReadOnly(TypeDefinition var1, StackManipulation var2) {
                  super(var1, var2);
               }

               public StackManipulation resolveIncrement(int var1) {
                  throw new IllegalStateException("Cannot write to read-only default value");
               }

               public StackManipulation resolveWrite() {
                  throw new IllegalStateException("Cannot write to read-only default value");
               }
            }

            public static class ReadWrite extends ForDefaultValue {
               public ReadWrite(TypeDefinition var1) {
                  this(var1, StackManipulation.Trivial.INSTANCE);
               }

               public ReadWrite(TypeDefinition var1, StackManipulation var2) {
                  super(var1, var2);
               }

               public StackManipulation resolveIncrement(int var1) {
                  return StackManipulation.Trivial.INSTANCE;
               }

               public StackManipulation resolveWrite() {
                  return Removal.of(this.typeDefinition);
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public abstract static class ForField implements Target {
            protected final FieldDescription fieldDescription;
            protected final StackManipulation readAssignment;

            protected ForField(FieldDescription var1, StackManipulation var2) {
               this.fieldDescription = var1;
               this.readAssignment = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  FieldDescription var2 = this.fieldDescription;
                  ForField var3 = (ForField)var1;
                  if (!var2.equals(var3.fieldDescription)) {
                     return false;
                  } else {
                     return this.readAssignment.equals(var3.readAssignment);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.readAssignment.hashCode();
            }

            public StackManipulation resolveRead() {
               Object var1;
               if (this.fieldDescription.isStatic()) {
                  var1 = StackManipulation.Trivial.INSTANCE;
               } else {
                  var1 = MethodVariableAccess.loadThis();
               }

               return new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var1, FieldAccess.forField(this.fieldDescription).read(), this.readAssignment});
            }

            public static class ReadOnly extends ForField {
               public ReadOnly(FieldDescription var1) {
                  this(var1, StackManipulation.Trivial.INSTANCE);
               }

               public ReadOnly(FieldDescription var1, StackManipulation var2) {
                  super(var1, var2);
               }

               public StackManipulation resolveIncrement(int var1) {
                  throw new IllegalStateException("Cannot write to read-only field value");
               }

               public StackManipulation resolveWrite() {
                  throw new IllegalStateException("Cannot write to read-only field value");
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ReadWrite extends ForField {
               private final StackManipulation writeAssignment;

               public ReadWrite(FieldDescription var1) {
                  this(var1, StackManipulation.Trivial.INSTANCE, StackManipulation.Trivial.INSTANCE);
               }

               public ReadWrite(FieldDescription var1, StackManipulation var2, StackManipulation var3) {
                  super(var1, var2);
                  this.writeAssignment = var3;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (!super.equals(var1)) {
                     return false;
                  } else if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.writeAssignment.equals(((ReadWrite)var1).writeAssignment);
                  }
               }

               public int hashCode() {
                  return super.hashCode() * 31 + this.writeAssignment.hashCode();
               }

               public StackManipulation resolveIncrement(int var1) {
                  return new StackManipulation.Compound(new StackManipulation[]{this.resolveRead(), IntegerConstant.forValue(var1), Addition.INTEGER, this.resolveWrite()});
               }

               public StackManipulation resolveWrite() {
                  Object var1;
                  if (this.fieldDescription.isStatic()) {
                     var1 = StackManipulation.Trivial.INSTANCE;
                  } else {
                     var1 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), Duplication.SINGLE.flipOver(this.fieldDescription.getType()), Removal.SINGLE});
                  }

                  return new StackManipulation.Compound(new StackManipulation[]{this.writeAssignment, (StackManipulation)var1, FieldAccess.forField(this.fieldDescription).write()});
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class WriteOnly implements Target {
               private final FieldDescription fieldDescription;
               private final StackManipulation writeAssignment;

               protected WriteOnly(FieldDescription var1, StackManipulation var2) {
                  this.fieldDescription = var1;
                  this.writeAssignment = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     FieldDescription var2 = this.fieldDescription;
                     WriteOnly var3 = (WriteOnly)var1;
                     if (!var2.equals(var3.fieldDescription)) {
                        return false;
                     } else {
                        return this.writeAssignment.equals(var3.writeAssignment);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.writeAssignment.hashCode();
               }

               public StackManipulation resolveIncrement(int var1) {
                  throw new IllegalStateException("Cannot increment write-only field value");
               }

               public StackManipulation resolveRead() {
                  throw new IllegalStateException("Cannot read write-only field value");
               }

               public StackManipulation resolveWrite() {
                  Object var1;
                  if (this.fieldDescription.isStatic()) {
                     var1 = StackManipulation.Trivial.INSTANCE;
                  } else {
                     var1 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), Duplication.SINGLE.flipOver(this.fieldDescription.getType()), Removal.SINGLE});
                  }

                  return new StackManipulation.Compound(new StackManipulation[]{this.writeAssignment, (StackManipulation)var1, FieldAccess.forField(this.fieldDescription).write()});
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForStackManipulation implements Target {
            private final StackManipulation stackManipulation;

            public ForStackManipulation(StackManipulation var1) {
               this.stackManipulation = var1;
            }

            public static Target of(@MaybeNull Object var0) {
               if (var0 == null) {
                  var0 = NullConstant.INSTANCE;
               } else {
                  var0 = ConstantValue.Simple.wrap(var0).toStackManipulation();
               }

               return new ForStackManipulation((StackManipulation)var0);
            }

            public static Target of(MethodDescription.InDefinedShape var0) {
               return new ForStackManipulation(MethodConstant.of(var0));
            }

            public static Target of(TypeDescription var0) {
               return new ForStackManipulation(ClassConstant.of(var0));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.stackManipulation.equals(((ForStackManipulation)var1).stackManipulation);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.stackManipulation.hashCode();
            }

            public StackManipulation resolveIncrement(int var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Cannot write to constant value: ");
               var2.append(this.stackManipulation);
               throw new IllegalStateException(var2.toString());
            }

            public StackManipulation resolveRead() {
               return this.stackManipulation;
            }

            public StackManipulation resolveWrite() {
               StringBuilder var1 = new StringBuilder();
               var1.append("Cannot write to constant value: ");
               var1.append(this.stackManipulation);
               throw new IllegalStateException(var1.toString());
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class Writable implements Target {
               private final StackManipulation read;
               private final StackManipulation write;

               public Writable(StackManipulation var1, StackManipulation var2) {
                  this.read = var1;
                  this.write = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     StackManipulation var2 = this.read;
                     Writable var3 = (Writable)var1;
                     if (!var2.equals(var3.read)) {
                        return false;
                     } else {
                        return this.write.equals(var3.write);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.read.hashCode()) * 31 + this.write.hashCode();
               }

               public StackManipulation resolveIncrement(int var1) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Cannot increment mutable constant value: ");
                  var2.append(this.write);
                  throw new IllegalStateException(var2.toString());
               }

               public StackManipulation resolveRead() {
                  return this.read;
               }

               public StackManipulation resolveWrite() {
                  return this.write;
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public abstract static class ForVariable implements Target {
            protected final int offset;
            protected final StackManipulation readAssignment;
            protected final TypeDefinition typeDefinition;

            protected ForVariable(TypeDefinition var1, int var2, StackManipulation var3) {
               this.typeDefinition = var1;
               this.offset = var2;
               this.readAssignment = var3;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  int var2 = this.offset;
                  ForVariable var3 = (ForVariable)var1;
                  if (var2 != var3.offset) {
                     return false;
                  } else if (!this.typeDefinition.equals(var3.typeDefinition)) {
                     return false;
                  } else {
                     return this.readAssignment.equals(var3.readAssignment);
                  }
               }
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.typeDefinition.hashCode()) * 31 + this.offset) * 31 + this.readAssignment.hashCode();
            }

            public StackManipulation resolveRead() {
               return new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.of(this.typeDefinition).loadFrom(this.offset), this.readAssignment});
            }

            public static class ReadOnly extends ForVariable {
               public ReadOnly(TypeDefinition var1, int var2) {
                  this(var1, var2, StackManipulation.Trivial.INSTANCE);
               }

               public ReadOnly(TypeDefinition var1, int var2, StackManipulation var3) {
                  super(var1, var2, var3);
               }

               public StackManipulation resolveIncrement(int var1) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Cannot write to read-only variable ");
                  var2.append(this.typeDefinition);
                  var2.append(" at ");
                  var2.append(this.offset);
                  throw new IllegalStateException(var2.toString());
               }

               public StackManipulation resolveWrite() {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("Cannot write to read-only parameter ");
                  var1.append(this.typeDefinition);
                  var1.append(" at ");
                  var1.append(this.offset);
                  throw new IllegalStateException(var1.toString());
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ReadWrite extends ForVariable {
               private final StackManipulation writeAssignment;

               public ReadWrite(TypeDefinition var1, int var2) {
                  this(var1, var2, StackManipulation.Trivial.INSTANCE, StackManipulation.Trivial.INSTANCE);
               }

               public ReadWrite(TypeDefinition var1, int var2, StackManipulation var3, StackManipulation var4) {
                  super(var1, var2, var3);
                  this.writeAssignment = var4;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (!super.equals(var1)) {
                     return false;
                  } else if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.writeAssignment.equals(((ReadWrite)var1).writeAssignment);
                  }
               }

               public int hashCode() {
                  return super.hashCode() * 31 + this.writeAssignment.hashCode();
               }

               public StackManipulation resolveIncrement(int var1) {
                  Object var2;
                  if (this.typeDefinition.represents(Integer.TYPE)) {
                     var2 = MethodVariableAccess.of(this.typeDefinition).increment(this.offset, var1);
                  } else {
                     var2 = new StackManipulation.Compound(new StackManipulation[]{this.resolveRead(), IntegerConstant.forValue(1), Addition.INTEGER, this.resolveWrite()});
                  }

                  return (StackManipulation)var2;
               }

               public StackManipulation resolveWrite() {
                  return new StackManipulation.Compound(new StackManipulation[]{this.writeAssignment, MethodVariableAccess.of(this.typeDefinition).storeAt(this.offset)});
               }
            }
         }
      }
   }

   public static final class OnDefaultValue {
      private OnDefaultValue() {
         throw new UnsupportedOperationException("This class only serves as a marker type and should not be instantiated");
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.METHOD})
   public @interface OnMethodEnter {
      boolean inline() default true;

      boolean prependLineNumber() default true;

      Class<?> skipOn() default void.class;

      int skipOnIndex() default -1;

      Class<? extends Throwable> suppress() default NoExceptionHandler.class;
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.METHOD})
   public @interface OnMethodExit {
      boolean backupArguments() default true;

      boolean inline() default true;

      Class<? extends Throwable> onThrowable() default NoExceptionHandler.class;

      Class<?> repeatOn() default void.class;

      int repeatOnIndex() default -1;

      Class<? extends Throwable> suppress() default NoExceptionHandler.class;
   }

   public static final class OnNonDefaultValue {
      private OnNonDefaultValue() {
         throw new UnsupportedOperationException("This class only serves as a marker type and should not be instantiated");
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   public @interface Origin {
      String DEFAULT = "";

      String value() default "";
   }

   public interface PostProcessor {
      StackManipulation resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, StackMapFrameHandler.ForPostProcessor var5, StackManipulation var6);

      @HashCodeAndEqualsPlugin.Enhance
      public static class Compound implements PostProcessor {
         private final List<PostProcessor> postProcessors;

         protected Compound(List<PostProcessor> var1) {
            this.postProcessors = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.postProcessors.equals(((Compound)var1).postProcessors);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.postProcessors.hashCode();
         }

         public StackManipulation resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, StackMapFrameHandler.ForPostProcessor var5, StackManipulation var6) {
            ArrayList var7 = new ArrayList(this.postProcessors.size());
            Iterator var8 = this.postProcessors.iterator();

            while(var8.hasNext()) {
               var7.add(((PostProcessor)var8.next()).resolve(var1, var2, var3, var4, var5, var6));
            }

            return new StackManipulation.Compound(var7);
         }
      }

      public interface Factory {
         PostProcessor make(MethodDescription.InDefinedShape var1, boolean var2);

         @HashCodeAndEqualsPlugin.Enhance
         public static class Compound implements Factory {
            private final List<Factory> factories;

            public Compound(List<? extends Factory> var1) {
               this.factories = new ArrayList();
               Iterator var2 = var1.iterator();

               while(var2.hasNext()) {
                  Factory var3 = (Factory)var2.next();
                  if (var3 instanceof Compound) {
                     this.factories.addAll(((Compound)var3).factories);
                  } else if (!(var3 instanceof NoOp)) {
                     this.factories.add(var3);
                  }
               }

            }

            public Compound(Factory... var1) {
               this(Arrays.asList(var1));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.factories.equals(((Compound)var1).factories);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.factories.hashCode();
            }

            public PostProcessor make(MethodDescription.InDefinedShape var1, boolean var2) {
               ArrayList var3 = new ArrayList(this.factories.size());
               Iterator var4 = this.factories.iterator();

               while(var4.hasNext()) {
                  var3.add(((Factory)var4.next()).make(var1, var2));
               }

               return new Compound(var3);
            }
         }
      }

      public static enum NoOp implements PostProcessor, Factory {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public PostProcessor make(MethodDescription.InDefinedShape var1, boolean var2) {
            return this;
         }

         public StackManipulation resolve(TypeDescription var1, MethodDescription var2, Assigner var3, ArgumentHandler var4, StackMapFrameHandler.ForPostProcessor var5, StackManipulation var6) {
            return StackManipulation.Trivial.INSTANCE;
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   public @interface Return {
      boolean readOnly() default true;

      Assigner.Typing typing() default Assigner.Typing.STATIC;
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   public @interface SelfCallHandle {
      boolean bound() default true;
   }

   public interface StackMapFrameHandler {
      void injectCompletionFrame(MethodVisitor var1);

      void injectExceptionFrame(MethodVisitor var1);

      void injectReturnFrame(MethodVisitor var1);

      void translateFrame(MethodVisitor var1, int var2, int var3, @MaybeNull Object[] var4, int var5, @MaybeNull Object[] var6);

      public abstract static class Default implements ForInstrumentedMethod {
         protected static final Object[] EMPTY = new Object[0];
         protected int currentFrameDivergence;
         protected final boolean expandFrames;
         protected final List<? extends TypeDescription> initialTypes;
         protected final MethodDescription instrumentedMethod;
         protected final TypeDescription instrumentedType;
         protected final List<? extends TypeDescription> latentTypes;
         protected final List<? extends TypeDescription> postMethodTypes;
         protected final List<? extends TypeDescription> preMethodTypes;

         protected Default(TypeDescription var1, MethodDescription var2, List<? extends TypeDescription> var3, List<? extends TypeDescription> var4, List<? extends TypeDescription> var5, List<? extends TypeDescription> var6, boolean var7) {
            this.instrumentedType = var1;
            this.instrumentedMethod = var2;
            this.initialTypes = var3;
            this.latentTypes = var4;
            this.preMethodTypes = var5;
            this.postMethodTypes = var6;
            this.expandFrames = var7;
         }

         protected static ForInstrumentedMethod of(TypeDescription var0, MethodDescription var1, List<? extends TypeDescription> var2, List<? extends TypeDescription> var3, List<? extends TypeDescription> var4, List<? extends TypeDescription> var5, boolean var6, boolean var7, ClassFileVersion var8, int var9, int var10) {
            if ((var9 & 2) == 0 && !var8.isLessThan(ClassFileVersion.JAVA_V6)) {
               boolean var11 = false;
               if (!var6 && var2.isEmpty()) {
                  var6 = var11;
                  if ((var10 & 8) != 0) {
                     var6 = true;
                  }

                  return new Trivial(var0, var1, var3, var6);
               } else if (var7) {
                  if ((var10 & 8) != 0) {
                     var6 = true;
                  } else {
                     var6 = false;
                  }

                  return new WithPreservedArguments.WithArgumentCopy(var0, var1, var2, var3, var4, var5, var6);
               } else {
                  if ((var10 & 8) != 0) {
                     var6 = true;
                  } else {
                     var6 = false;
                  }

                  return new WithPreservedArguments.WithoutArgumentCopy(var0, var1, var2, var3, var4, var5, var6, var1.isConstructor() ^ true);
               }
            } else {
               return Advice.StackMapFrameHandler.NoOp.INSTANCE;
            }
         }

         public ForAdvice bindEnter(MethodDescription.InDefinedShape var1) {
            List var6 = this.initialTypes;
            List var4 = this.latentTypes;
            List var5 = this.preMethodTypes;
            TranslationMode var3 = Advice.StackMapFrameHandler.Default.TranslationMode.ENTER;
            Initialization var2;
            if (this.instrumentedMethod.isConstructor()) {
               var2 = Advice.StackMapFrameHandler.Default.Initialization.UNITIALIZED;
            } else {
               var2 = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED;
            }

            return new ForAdvice(this, var1, var6, var4, var5, var3, var2);
         }

         public int getReaderHint() {
            byte var1;
            if (this.expandFrames) {
               var1 = 8;
            } else {
               var1 = 0;
            }

            return var1;
         }

         protected void injectFullFrame(MethodVisitor var1, Initialization var2, List<? extends TypeDescription> var3, List<? extends TypeDescription> var4) {
            int var6 = this.instrumentedMethod.getParameters().size();
            byte var8 = this.instrumentedMethod.isStatic();
            int var5 = 1;
            var6 = var6 + (var8 ^ 1) + var3.size();
            Object[] var9 = new Object[var6];
            if (!this.instrumentedMethod.isStatic()) {
               var9[0] = var2.toFrame(this.instrumentedType);
            } else {
               var5 = 0;
            }

            for(Iterator var11 = this.instrumentedMethod.getParameters().asTypeList().asErasures().iterator(); var11.hasNext(); ++var5) {
               TypeDescription var10 = (TypeDescription)var11.next();
               var9[var5] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var10);
            }

            for(Iterator var14 = var3.iterator(); var14.hasNext(); ++var5) {
               TypeDescription var12 = (TypeDescription)var14.next();
               var9[var5] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var12);
            }

            int var7 = var4.size();
            Object[] var13 = new Object[var7];
            Iterator var16 = var4.iterator();

            for(var5 = 0; var16.hasNext(); ++var5) {
               TypeDescription var15 = (TypeDescription)var16.next();
               var13[var5] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var15);
            }

            byte var17;
            if (this.expandFrames) {
               var17 = -1;
            } else {
               var17 = 0;
            }

            var1.visitFrame(var17, var6, var9, var7, var13);
            this.currentFrameDivergence = 0;
         }

         protected void translateFrame(MethodVisitor var1, TranslationMode var2, MethodDescription var3, List<? extends TypeDescription> var4, int var5, int var6, @MaybeNull Object[] var7, int var8, @MaybeNull Object[] var9) {
            int var10;
            StringBuilder var15;
            Object[] var17;
            if (var5 != -1 && var5 != 0) {
               if (var5 != 1) {
                  if (var5 != 2) {
                     if (var5 != 3 && var5 != 4) {
                        var15 = new StringBuilder();
                        var15.append("Unexpected frame type: ");
                        var15.append(var5);
                        throw new IllegalArgumentException(var15.toString());
                     }
                  } else {
                     var10 = this.currentFrameDivergence - var6;
                     this.currentFrameDivergence = var10;
                     if (var10 < 0) {
                        var15 = new StringBuilder();
                        var15.append(var3);
                        var15.append(" dropped ");
                        var15.append(Math.abs(this.currentFrameDivergence));
                        var15.append(" implicit frames");
                        throw new IllegalStateException(var15.toString());
                     }
                  }
               } else {
                  this.currentFrameDivergence += var6;
               }

               var17 = var7;
            } else {
               if (var3.getParameters().size() + (var3.isStatic() ^ 1) > var6) {
                  var15 = new StringBuilder();
                  var15.append("Inconsistent frame length for ");
                  var15.append(var3);
                  var15.append(": ");
                  var15.append(var6);
                  throw new IllegalStateException(var15.toString());
               }

               boolean var13 = var3.isStatic();
               int var11 = 0;
               if (var13) {
                  var10 = 0;
               } else {
                  if (!var2.isPossibleThisFrameValue(this.instrumentedType, this.instrumentedMethod, var7[0])) {
                     var15 = new StringBuilder();
                     var15.append(var3);
                     var15.append(" is inconsistent for 'this' reference: ");
                     var15.append(var7[0]);
                     throw new IllegalStateException(var15.toString());
                  }

                  var10 = 1;
               }

               int var12;
               while(var11 < var3.getParameters().size()) {
                  Object var14 = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(((ParameterDescription)var3.getParameters().get(var11)).getType().asErasure());
                  var12 = var11 + var10;
                  if (!var14.equals(var7[var12])) {
                     var15 = new StringBuilder();
                     var15.append(var3);
                     var15.append(" is inconsistent at ");
                     var15.append(var11);
                     var15.append(": ");
                     var15.append(var7[var12]);
                     throw new IllegalStateException(var15.toString());
                  }

                  ++var11;
               }

               var10 = var6 - (var3.isStatic() ^ 1) - var3.getParameters().size() + (this.instrumentedMethod.isStatic() ^ 1) + this.instrumentedMethod.getParameters().size() + var4.size();
               Object[] var20 = new Object[var10];
               var6 = var2.copy(this.instrumentedType, this.instrumentedMethod, var3, var7, var20);

               for(Iterator var18 = var4.iterator(); var18.hasNext(); ++var6) {
                  TypeDescription var16 = (TypeDescription)var18.next();
                  var20[var6] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var16);
               }

               var11 = var3.getParameters().size();
               byte var19 = var3.isStatic();
               var12 = var10 - var6;
               System.arraycopy(var7, var11 + (var19 ^ 1), var20, var6, var12);
               this.currentFrameDivergence = var12;
               var6 = var10;
               var17 = var20;
            }

            var1.visitFrame(var5, var6, var17, var8, var9);
         }

         protected class ForAdvice implements ForAdvice {
            protected final MethodDescription.InDefinedShape adviceMethod;
            protected final List<? extends TypeDescription> endTypes;
            private final Initialization initialization;
            private boolean intermedate;
            private final List<? extends TypeDescription> intermediateTypes;
            protected final List<? extends TypeDescription> startTypes;
            final Default this$0;
            protected final TranslationMode translationMode;

            protected ForAdvice(Default var1, MethodDescription.InDefinedShape var2, List var3, List var4, List var5, TranslationMode var6, Initialization var7) {
               this.this$0 = var1;
               this.adviceMethod = var2;
               this.startTypes = var3;
               this.intermediateTypes = var4;
               this.endTypes = var5;
               this.translationMode = var6;
               this.initialization = var7;
               this.intermedate = false;
            }

            public void injectCompletionFrame(MethodVisitor var1) {
               if (this.this$0.expandFrames) {
                  this.this$0.injectFullFrame(var1, this.initialization, CompoundList.of(this.startTypes, this.endTypes), Collections.emptyList());
               } else {
                  int var3 = this.this$0.currentFrameDivergence;
                  int var2 = 0;
                  if (var3 != 0 || !this.intermedate && this.endTypes.size() >= 4) {
                     if (this.this$0.currentFrameDivergence < 3 && this.endTypes.isEmpty()) {
                        var1.visitFrame(2, this.this$0.currentFrameDivergence, Advice.StackMapFrameHandler.Default.EMPTY, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY);
                        this.this$0.currentFrameDivergence = 0;
                     } else {
                        this.this$0.injectFullFrame(var1, this.initialization, CompoundList.of(this.startTypes, this.endTypes), Collections.emptyList());
                     }
                  } else if (!this.intermedate && !this.endTypes.isEmpty()) {
                     var3 = this.endTypes.size();
                     Object[] var6 = new Object[var3];

                     for(Iterator var4 = this.endTypes.iterator(); var4.hasNext(); ++var2) {
                        TypeDescription var5 = (TypeDescription)var4.next();
                        var6[var2] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var5);
                     }

                     var1.visitFrame(1, var3, var6, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY);
                  } else {
                     var1.visitFrame(3, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY);
                  }
               }

            }

            public void injectExceptionFrame(MethodVisitor var1) {
               if (!this.this$0.expandFrames && this.this$0.currentFrameDivergence == 0) {
                  var1.visitFrame(4, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY, 1, new Object[]{Type.getInternalName(Throwable.class)});
               } else {
                  this.this$0.injectFullFrame(var1, this.initialization, this.startTypes, Collections.singletonList(TypeDescription.ForLoadedType.of(Throwable.class)));
               }

            }

            public void injectIntermediateFrame(MethodVisitor var1, List<? extends TypeDescription> var2) {
               if (this.this$0.expandFrames) {
                  this.this$0.injectFullFrame(var1, this.initialization, CompoundList.of(this.startTypes, this.intermediateTypes), var2);
               } else {
                  boolean var5 = this.intermedate;
                  int var3 = 0;
                  if (var5 && var2.size() < 2) {
                     if (var2.isEmpty()) {
                        var1.visitFrame(3, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY);
                     } else {
                        var1.visitFrame(4, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY, 1, new Object[]{Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame((TypeDescription)var2.get(0))});
                     }
                  } else if (this.this$0.currentFrameDivergence == 0 && this.intermediateTypes.size() < 4 && (var2.isEmpty() || var2.size() < 2 && this.intermediateTypes.isEmpty())) {
                     if (this.intermediateTypes.isEmpty()) {
                        if (var2.isEmpty()) {
                           var1.visitFrame(3, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY);
                        } else {
                           var1.visitFrame(4, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY, 1, new Object[]{Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame((TypeDescription)var2.get(0))});
                        }
                     } else {
                        int var4 = this.intermediateTypes.size();
                        Object[] var6 = new Object[var4];

                        for(Iterator var7 = this.intermediateTypes.iterator(); var7.hasNext(); ++var3) {
                           TypeDescription var8 = (TypeDescription)var7.next();
                           var6[var3] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var8);
                        }

                        var1.visitFrame(1, var4, var6, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY);
                     }
                  } else if (this.this$0.currentFrameDivergence < 3 && this.intermediateTypes.isEmpty() && var2.isEmpty()) {
                     var1.visitFrame(2, this.this$0.currentFrameDivergence, Advice.StackMapFrameHandler.Default.EMPTY, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY);
                  } else {
                     this.this$0.injectFullFrame(var1, this.initialization, CompoundList.of(this.startTypes, this.intermediateTypes), var2);
                  }
               }

               this.this$0.currentFrameDivergence = this.intermediateTypes.size() - this.endTypes.size();
               this.intermedate = true;
            }

            public void injectReturnFrame(MethodVisitor var1) {
               if (!this.this$0.expandFrames && this.this$0.currentFrameDivergence == 0) {
                  if (this.adviceMethod.getReturnType().represents(Void.TYPE)) {
                     var1.visitFrame(3, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY);
                  } else {
                     var1.visitFrame(4, Advice.StackMapFrameHandler.Default.EMPTY.length, Advice.StackMapFrameHandler.Default.EMPTY, 1, new Object[]{Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(this.adviceMethod.getReturnType().asErasure())});
                  }
               } else {
                  Default var3 = this.this$0;
                  Initialization var5 = this.initialization;
                  List var4 = this.startTypes;
                  List var2;
                  if (this.adviceMethod.getReturnType().represents(Void.TYPE)) {
                     var2 = Collections.emptyList();
                  } else {
                     var2 = Collections.singletonList(this.adviceMethod.getReturnType().asErasure());
                  }

                  var3.injectFullFrame(var1, var5, var4, var2);
               }

            }

            public void translateFrame(MethodVisitor var1, int var2, int var3, @MaybeNull Object[] var4, int var5, @MaybeNull Object[] var6) {
               this.this$0.translateFrame(var1, this.translationMode, this.adviceMethod, this.startTypes, var2, var3, var4, var5, var6);
            }
         }

         protected static enum Initialization {
            private static final Initialization[] $VALUES;
            INITIALIZED,
            UNITIALIZED;

            static {
               Initialization var0 = new Initialization("UNITIALIZED", 0) {
                  protected Object toFrame(TypeDescription var1) {
                     if (!var1.isPrimitive()) {
                        return Opcodes.UNINITIALIZED_THIS;
                     } else {
                        StringBuilder var2 = new StringBuilder();
                        var2.append("Cannot assume primitive uninitialized value: ");
                        var2.append(var1);
                        throw new IllegalArgumentException(var2.toString());
                     }
                  }
               };
               UNITIALIZED = var0;
               Initialization var1 = new Initialization("INITIALIZED", 1) {
                  protected Object toFrame(TypeDescription var1) {
                     if (!var1.represents(Boolean.TYPE) && !var1.represents(Byte.TYPE) && !var1.represents(Short.TYPE) && !var1.represents(Character.TYPE) && !var1.represents(Integer.TYPE)) {
                        if (var1.represents(Long.TYPE)) {
                           return Opcodes.LONG;
                        } else if (var1.represents(Float.TYPE)) {
                           return Opcodes.FLOAT;
                        } else {
                           return var1.represents(Double.TYPE) ? Opcodes.DOUBLE : var1.getInternalName();
                        }
                     } else {
                        return Opcodes.INTEGER;
                     }
                  }
               };
               INITIALIZED = var1;
               $VALUES = new Initialization[]{var0, var1};
            }

            private Initialization() {
            }

            // $FF: synthetic method
            Initialization(Object var3) {
               this();
            }

            protected abstract Object toFrame(TypeDescription var1);
         }

         protected static enum TranslationMode {
            private static final TranslationMode[] $VALUES;
            COPY,
            ENTER,
            EXIT;

            static {
               TranslationMode var2 = new TranslationMode("COPY", 0) {
                  protected int copy(TypeDescription var1, MethodDescription var2, MethodDescription var3, Object[] var4, Object[] var5) {
                     int var6 = var2.getParameters().size() + (var2.isStatic() ^ 1);
                     System.arraycopy(var4, 0, var5, 0, var6);
                     return var6;
                  }

                  protected boolean isPossibleThisFrameValue(TypeDescription var1, MethodDescription var2, Object var3) {
                     boolean var4;
                     if ((!var2.isConstructor() || !Opcodes.UNINITIALIZED_THIS.equals(var3)) && !Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var1).equals(var3)) {
                        var4 = false;
                     } else {
                        var4 = true;
                     }

                     return var4;
                  }
               };
               COPY = var2;
               TranslationMode var0 = new TranslationMode("ENTER", 1) {
                  protected int copy(TypeDescription var1, MethodDescription var2, MethodDescription var3, Object[] var4, Object[] var5) {
                     boolean var7 = var2.isStatic();
                     int var6 = 0;
                     if (!var7) {
                        Object var8;
                        if (var2.isConstructor()) {
                           var8 = Opcodes.UNINITIALIZED_THIS;
                        } else {
                           var8 = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var1);
                        }

                        var5[0] = var8;
                        var6 = 1;
                     }

                     for(Iterator var9 = var2.getParameters().asTypeList().asErasures().iterator(); var9.hasNext(); ++var6) {
                        var1 = (TypeDescription)var9.next();
                        var5[var6] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var1);
                     }

                     return var6;
                  }

                  protected boolean isPossibleThisFrameValue(TypeDescription var1, MethodDescription var2, Object var3) {
                     boolean var4;
                     if (var2.isConstructor()) {
                        var4 = Opcodes.UNINITIALIZED_THIS.equals(var3);
                     } else {
                        var4 = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var1).equals(var3);
                     }

                     return var4;
                  }
               };
               ENTER = var0;
               TranslationMode var1 = new TranslationMode("EXIT", 2) {
                  protected int copy(TypeDescription var1, MethodDescription var2, MethodDescription var3, Object[] var4, Object[] var5) {
                     boolean var7 = var2.isStatic();
                     int var6 = 0;
                     if (!var7) {
                        var5[0] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var1);
                        var6 = 1;
                     }

                     for(Iterator var8 = var2.getParameters().asTypeList().asErasures().iterator(); var8.hasNext(); ++var6) {
                        TypeDescription var9 = (TypeDescription)var8.next();
                        var5[var6] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var9);
                     }

                     return var6;
                  }

                  protected boolean isPossibleThisFrameValue(TypeDescription var1, MethodDescription var2, Object var3) {
                     return Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var1).equals(var3);
                  }
               };
               EXIT = var1;
               $VALUES = new TranslationMode[]{var2, var0, var1};
            }

            private TranslationMode() {
            }

            // $FF: synthetic method
            TranslationMode(Object var3) {
               this();
            }

            protected abstract int copy(TypeDescription var1, MethodDescription var2, MethodDescription var3, Object[] var4, Object[] var5);

            protected abstract boolean isPossibleThisFrameValue(TypeDescription var1, MethodDescription var2, Object var3);
         }

         protected static class Trivial extends Default {
            protected Trivial(TypeDescription var1, MethodDescription var2, List<? extends TypeDescription> var3, boolean var4) {
               super(var1, var2, Collections.emptyList(), var3, Collections.emptyList(), Collections.emptyList(), var4);
            }

            public ForAdvice bindExit(MethodDescription.InDefinedShape var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Did not expect exit advice ");
               var2.append(var1);
               var2.append(" for ");
               var2.append(this.instrumentedMethod);
               throw new IllegalStateException(var2.toString());
            }

            public void injectCompletionFrame(MethodVisitor var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Did not expect completion frame for ");
               var2.append(this.instrumentedMethod);
               throw new IllegalStateException(var2.toString());
            }

            public void injectExceptionFrame(MethodVisitor var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Did not expect exception frame for ");
               var2.append(this.instrumentedMethod);
               throw new IllegalStateException(var2.toString());
            }

            public void injectInitializationFrame(MethodVisitor var1) {
            }

            public void injectPostCompletionFrame(MethodVisitor var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Did not expect post completion frame for ");
               var2.append(this.instrumentedMethod);
               throw new IllegalStateException(var2.toString());
            }

            public void injectReturnFrame(MethodVisitor var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Did not expect return frame for ");
               var2.append(this.instrumentedMethod);
               throw new IllegalStateException(var2.toString());
            }

            public void injectStartFrame(MethodVisitor var1) {
            }

            public void translateFrame(MethodVisitor var1, int var2, int var3, @MaybeNull Object[] var4, int var5, @MaybeNull Object[] var6) {
               var1.visitFrame(var2, var3, var4, var5, var6);
            }
         }

         protected abstract static class WithPreservedArguments extends Default {
            protected boolean allowCompactCompletionFrame;

            protected WithPreservedArguments(TypeDescription var1, MethodDescription var2, List<? extends TypeDescription> var3, List<? extends TypeDescription> var4, List<? extends TypeDescription> var5, List<? extends TypeDescription> var6, boolean var7, boolean var8) {
               super(var1, var2, var3, var4, var5, var6, var7);
               this.allowCompactCompletionFrame = var8;
            }

            public ForAdvice bindExit(MethodDescription.InDefinedShape var1) {
               return new ForAdvice(this, var1, CompoundList.of(this.initialTypes, this.preMethodTypes, this.postMethodTypes), Collections.emptyList(), Collections.emptyList(), Advice.StackMapFrameHandler.Default.TranslationMode.EXIT, Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED);
            }

            public void injectCompletionFrame(MethodVisitor var1) {
               if (this.allowCompactCompletionFrame && !this.expandFrames && this.currentFrameDivergence == 0 && this.postMethodTypes.size() < 4) {
                  if (this.postMethodTypes.isEmpty()) {
                     var1.visitFrame(3, EMPTY.length, EMPTY, EMPTY.length, EMPTY);
                  } else {
                     int var3 = this.postMethodTypes.size();
                     Object[] var4 = new Object[var3];
                     int var2 = 0;

                     for(Iterator var6 = this.postMethodTypes.iterator(); var6.hasNext(); ++var2) {
                        TypeDescription var5 = (TypeDescription)var6.next();
                        var4[var2] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var5);
                     }

                     var1.visitFrame(1, var3, var4, EMPTY.length, EMPTY);
                  }
               } else {
                  this.injectFullFrame(var1, Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED, CompoundList.of(this.initialTypes, this.preMethodTypes, this.postMethodTypes), Collections.emptyList());
               }

            }

            public void injectExceptionFrame(MethodVisitor var1) {
               if (!this.expandFrames && this.currentFrameDivergence == 0) {
                  var1.visitFrame(4, EMPTY.length, EMPTY, 1, new Object[]{Type.getInternalName(Throwable.class)});
               } else {
                  this.injectFullFrame(var1, Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED, CompoundList.of(this.initialTypes, this.preMethodTypes), Collections.singletonList(TypeDescription.ForLoadedType.of(Throwable.class)));
               }

            }

            public void injectInitializationFrame(MethodVisitor var1) {
               if (!this.initialTypes.isEmpty()) {
                  boolean var4 = this.expandFrames;
                  int var2 = 0;
                  int var3;
                  TypeDescription var6;
                  if (!var4 && this.initialTypes.size() < 4) {
                     var3 = this.initialTypes.size();
                     Object[] var11 = new Object[var3];

                     for(Iterator var10 = this.initialTypes.iterator(); var10.hasNext(); ++var2) {
                        var6 = (TypeDescription)var10.next();
                        var11[var2] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var6);
                     }

                     var1.visitFrame(1, var3, var11, EMPTY.length, EMPTY);
                  } else {
                     byte var8 = this.instrumentedMethod.isStatic();
                     var2 = 1;
                     var3 = (var8 ^ 1) + this.instrumentedMethod.getParameters().size() + this.initialTypes.size();
                     Object[] var5 = new Object[var3];
                     if (this.instrumentedMethod.isConstructor()) {
                        var5[0] = Opcodes.UNINITIALIZED_THIS;
                     } else if (!this.instrumentedMethod.isStatic()) {
                        var5[0] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(this.instrumentedType);
                     } else {
                        var2 = 0;
                     }

                     Iterator var7;
                     for(var7 = this.instrumentedMethod.getParameters().asTypeList().asErasures().iterator(); var7.hasNext(); ++var2) {
                        var6 = (TypeDescription)var7.next();
                        var5[var2] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var6);
                     }

                     for(var7 = this.initialTypes.iterator(); var7.hasNext(); ++var2) {
                        var6 = (TypeDescription)var7.next();
                        var5[var2] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var6);
                     }

                     byte var9;
                     if (this.expandFrames) {
                        var9 = -1;
                     } else {
                        var9 = 0;
                     }

                     var1.visitFrame(var9, var3, var5, EMPTY.length, EMPTY);
                  }
               }

            }

            public void injectPostCompletionFrame(MethodVisitor var1) {
               if (!this.expandFrames && this.currentFrameDivergence == 0) {
                  var1.visitFrame(3, EMPTY.length, EMPTY, EMPTY.length, EMPTY);
               } else {
                  this.injectFullFrame(var1, Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED, CompoundList.of(this.initialTypes, this.preMethodTypes, this.postMethodTypes), Collections.emptyList());
               }

            }

            public void injectReturnFrame(MethodVisitor var1) {
               if (!this.expandFrames && this.currentFrameDivergence == 0) {
                  if (this.instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                     var1.visitFrame(3, EMPTY.length, EMPTY, EMPTY.length, EMPTY);
                  } else {
                     var1.visitFrame(4, EMPTY.length, EMPTY, 1, new Object[]{Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(this.instrumentedMethod.getReturnType().asErasure())});
                  }
               } else {
                  Initialization var3 = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED;
                  List var4 = CompoundList.of(this.initialTypes, this.preMethodTypes);
                  List var2;
                  if (this.instrumentedMethod.getReturnType().represents(Void.TYPE)) {
                     var2 = Collections.emptyList();
                  } else {
                     var2 = Collections.singletonList(this.instrumentedMethod.getReturnType().asErasure());
                  }

                  this.injectFullFrame(var1, var3, var4, var2);
               }

            }

            protected void translateFrame(MethodVisitor var1, TranslationMode var2, MethodDescription var3, List<? extends TypeDescription> var4, int var5, int var6, @MaybeNull Object[] var7, int var8, @MaybeNull Object[] var9) {
               if (var5 == 0 && var6 > 0 && var7[0] != Opcodes.UNINITIALIZED_THIS) {
                  this.allowCompactCompletionFrame = true;
               }

               super.translateFrame(var1, var2, var3, var4, var5, var6, var7, var8, var9);
            }

            protected static class WithArgumentCopy extends WithPreservedArguments {
               protected WithArgumentCopy(TypeDescription var1, MethodDescription var2, List<? extends TypeDescription> var3, List<? extends TypeDescription> var4, List<? extends TypeDescription> var5, List<? extends TypeDescription> var6, boolean var7) {
                  super(var1, var2, var3, var4, var5, var6, var7, true);
               }

               public void injectStartFrame(MethodVisitor var1) {
                  if (!this.instrumentedMethod.isStatic() || !this.instrumentedMethod.getParameters().isEmpty()) {
                     boolean var5 = this.expandFrames;
                     int var2 = 0;
                     int var3;
                     TypeDescription var14;
                     if (!var5 && (this.instrumentedMethod.isStatic() ^ 1) + this.instrumentedMethod.getParameters().size() < 4) {
                        Object[] var13;
                        label98: {
                           var3 = (this.instrumentedMethod.isStatic() ^ 1) + this.instrumentedMethod.getParameters().size();
                           var13 = new Object[var3];
                           if (this.instrumentedMethod.isConstructor()) {
                              var13[0] = Opcodes.UNINITIALIZED_THIS;
                           } else {
                              if (this.instrumentedMethod.isStatic()) {
                                 break label98;
                              }

                              var13[0] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(this.instrumentedType);
                           }

                           var2 = 1;
                        }

                        for(Iterator var10 = this.instrumentedMethod.getParameters().asTypeList().asErasures().iterator(); var10.hasNext(); ++var2) {
                           var14 = (TypeDescription)var10.next();
                           var13[var2] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var14);
                        }

                        var1.visitFrame(1, var3, var13, EMPTY.length, EMPTY);
                     } else {
                        byte var9;
                        if (this.instrumentedMethod.isStatic()) {
                           var9 = 0;
                        } else {
                           var9 = 2;
                        }

                        int var4;
                        Object[] var6;
                        label85: {
                           var4 = var9 + this.instrumentedMethod.getParameters().size() * 2 + this.initialTypes.size() + this.preMethodTypes.size();
                           var6 = new Object[var4];
                           if (this.instrumentedMethod.isConstructor()) {
                              var6[0] = Opcodes.UNINITIALIZED_THIS;
                           } else {
                              if (this.instrumentedMethod.isStatic()) {
                                 var2 = 0;
                                 break label85;
                              }

                              var6[0] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(this.instrumentedType);
                           }

                           var2 = 1;
                        }

                        for(Iterator var8 = this.instrumentedMethod.getParameters().asTypeList().asErasures().iterator(); var8.hasNext(); ++var2) {
                           TypeDescription var7 = (TypeDescription)var8.next();
                           var6[var2] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var7);
                        }

                        Iterator var11;
                        for(var11 = this.initialTypes.iterator(); var11.hasNext(); ++var2) {
                           var14 = (TypeDescription)var11.next();
                           var6[var2] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var14);
                        }

                        for(var11 = this.preMethodTypes.iterator(); var11.hasNext(); ++var2) {
                           var14 = (TypeDescription)var11.next();
                           var6[var2] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var14);
                        }

                        label61: {
                           if (this.instrumentedMethod.isConstructor()) {
                              var3 = var2 + 1;
                              var6[var2] = Opcodes.UNINITIALIZED_THIS;
                              var2 = var3;
                           } else {
                              var3 = var2;
                              if (this.instrumentedMethod.isStatic()) {
                                 break label61;
                              }

                              var3 = var2 + 1;
                              var6[var2] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(this.instrumentedType);
                              var2 = var3;
                           }

                           var3 = var2;
                        }

                        for(var11 = this.instrumentedMethod.getParameters().asTypeList().asErasures().iterator(); var11.hasNext(); ++var3) {
                           var14 = (TypeDescription)var11.next();
                           var6[var3] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var14);
                        }

                        byte var12;
                        if (this.expandFrames) {
                           var12 = -1;
                        } else {
                           var12 = 0;
                        }

                        var1.visitFrame(var12, var4, var6, EMPTY.length, EMPTY);
                     }
                  }

                  this.currentFrameDivergence = (this.instrumentedMethod.isStatic() ^ 1) + this.instrumentedMethod.getParameters().size();
               }

               public void translateFrame(MethodVisitor var1, int var2, int var3, @MaybeNull Object[] var4, int var5, @MaybeNull Object[] var6) {
                  byte var9 = 1;
                  if (var2 != -1 && var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           if (var2 != 3 && var2 != 4) {
                              StringBuilder var13 = new StringBuilder();
                              var13.append("Unexpected frame type: ");
                              var13.append(var2);
                              throw new IllegalArgumentException(var13.toString());
                           }
                        } else {
                           this.currentFrameDivergence -= var3;
                        }
                     } else {
                        this.currentFrameDivergence += var3;
                     }
                  } else {
                     int var8 = (this.instrumentedMethod.isStatic() ^ 1) + var3 + this.instrumentedMethod.getParameters().size() + this.initialTypes.size() + this.preMethodTypes.size();
                     Object[] var11 = new Object[var8];
                     int var7;
                     if (!this.instrumentedMethod.isConstructor()) {
                        if (!this.instrumentedMethod.isStatic()) {
                           var11[0] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(this.instrumentedType);
                           var7 = var9;
                        } else {
                           var7 = 0;
                        }
                     } else {
                        Initialization var12 = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED;
                        var7 = 0;

                        Initialization var10;
                        while(true) {
                           var10 = var12;
                           if (var7 >= var3) {
                              break;
                           }

                           if (var4[var7] == Opcodes.UNINITIALIZED_THIS) {
                              var10 = Advice.StackMapFrameHandler.Default.Initialization.UNITIALIZED;
                              break;
                           }

                           ++var7;
                        }

                        var11[0] = var10.toFrame(this.instrumentedType);
                        var7 = var9;
                     }

                     for(Iterator var14 = this.instrumentedMethod.getParameters().asTypeList().asErasures().iterator(); var14.hasNext(); ++var7) {
                        TypeDescription var16 = (TypeDescription)var14.next();
                        var11[var7] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var16);
                     }

                     TypeDescription var15;
                     Iterator var17;
                     for(var17 = this.initialTypes.iterator(); var17.hasNext(); ++var7) {
                        var15 = (TypeDescription)var17.next();
                        var11[var7] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var15);
                     }

                     for(var17 = this.preMethodTypes.iterator(); var17.hasNext(); ++var7) {
                        var15 = (TypeDescription)var17.next();
                        var11[var7] = Advice.StackMapFrameHandler.Default.Initialization.INITIALIZED.toFrame(var15);
                     }

                     if (var3 > 0) {
                        System.arraycopy(var4, 0, var11, var7, var3);
                     }

                     this.currentFrameDivergence = var8;
                     var3 = var8;
                     var4 = var11;
                  }

                  var1.visitFrame(var2, var3, var4, var5, var6);
               }
            }

            protected static class WithoutArgumentCopy extends WithPreservedArguments {
               protected WithoutArgumentCopy(TypeDescription var1, MethodDescription var2, List<? extends TypeDescription> var3, List<? extends TypeDescription> var4, List<? extends TypeDescription> var5, List<? extends TypeDescription> var6, boolean var7, boolean var8) {
                  super(var1, var2, var3, var4, var5, var6, var7, var8);
               }

               public void injectStartFrame(MethodVisitor var1) {
               }

               public void translateFrame(MethodVisitor var1, int var2, int var3, @MaybeNull Object[] var4, int var5, @MaybeNull Object[] var6) {
                  this.translateFrame(var1, Advice.StackMapFrameHandler.Default.TranslationMode.COPY, this.instrumentedMethod, CompoundList.of(this.initialTypes, this.preMethodTypes), var2, var3, var4, var5, var6);
               }
            }
         }
      }

      public interface ForAdvice extends StackMapFrameHandler, ForPostProcessor {
      }

      public interface ForInstrumentedMethod extends StackMapFrameHandler {
         ForAdvice bindEnter(MethodDescription.InDefinedShape var1);

         ForAdvice bindExit(MethodDescription.InDefinedShape var1);

         int getReaderHint();

         void injectInitializationFrame(MethodVisitor var1);

         void injectPostCompletionFrame(MethodVisitor var1);

         void injectStartFrame(MethodVisitor var1);
      }

      public interface ForPostProcessor {
         void injectIntermediateFrame(MethodVisitor var1, List<? extends TypeDescription> var2);
      }

      public static enum NoOp implements ForInstrumentedMethod, ForAdvice {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public ForAdvice bindEnter(MethodDescription.InDefinedShape var1) {
            return this;
         }

         public ForAdvice bindExit(MethodDescription.InDefinedShape var1) {
            return this;
         }

         public int getReaderHint() {
            return 4;
         }

         public void injectCompletionFrame(MethodVisitor var1) {
         }

         public void injectExceptionFrame(MethodVisitor var1) {
         }

         public void injectInitializationFrame(MethodVisitor var1) {
         }

         public void injectIntermediateFrame(MethodVisitor var1, List<? extends TypeDescription> var2) {
         }

         public void injectPostCompletionFrame(MethodVisitor var1) {
         }

         public void injectReturnFrame(MethodVisitor var1) {
         }

         public void injectStartFrame(MethodVisitor var1) {
         }

         public void translateFrame(MethodVisitor var1, int var2, int var3, @MaybeNull Object[] var4, int var5, @MaybeNull Object[] var6) {
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   public @interface StubValue {
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   public @interface This {
      boolean optional() default false;

      boolean readOnly() default true;

      Assigner.Typing typing() default Assigner.Typing.STATIC;
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   public @interface Thrown {
      boolean readOnly() default true;

      Assigner.Typing typing() default Assigner.Typing.DYNAMIC;
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   public @interface Unused {
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class WithCustomMapping {
      private final Delegator.Factory delegatorFactory;
      private final Map<Class<? extends Annotation>, OffsetMapping.Factory<?>> offsetMappings;
      private final PostProcessor.Factory postProcessorFactory;

      protected WithCustomMapping() {
         this(Advice.PostProcessor.NoOp.INSTANCE, Collections.emptyMap(), Advice.Delegator.ForRegularInvocation.Factory.INSTANCE);
      }

      protected WithCustomMapping(PostProcessor.Factory var1, Map<Class<? extends Annotation>, OffsetMapping.Factory<?>> var2, Delegator.Factory var3) {
         this.postProcessorFactory = var1;
         this.offsetMappings = var2;
         this.delegatorFactory = var3;
      }

      public <T extends Annotation> WithCustomMapping bind(Class<T> var1, Class<?> var2) {
         return this.bind(var1, TypeDescription.ForLoadedType.of(var2));
      }

      public <T extends Annotation> WithCustomMapping bind(Class<T> var1, Enum<?> var2) {
         return this.bind(var1, (EnumerationDescription)(new EnumerationDescription.ForLoadedEnumeration(var2)));
      }

      public <T extends Annotation> WithCustomMapping bind(Class<T> var1, @MaybeNull Object var2) {
         return this.bind(Advice.OffsetMapping.ForStackManipulation.Factory.of(var1, var2));
      }

      public <T extends Annotation> WithCustomMapping bind(Class<T> var1, Constructor<?> var2, int var3) {
         StringBuilder var4;
         if (var3 >= 0) {
            if (var2.getParameterTypes().length > var3) {
               return this.bind(var1, (ParameterDescription)(new MethodDescription.ForLoadedConstructor(var2)).getParameters().get(var3));
            } else {
               var4 = new StringBuilder();
               var4.append(var2);
               var4.append(" does not declare a parameter with index ");
               var4.append(var3);
               throw new IllegalArgumentException(var4.toString());
            }
         } else {
            var4 = new StringBuilder();
            var4.append("A parameter cannot be negative: ");
            var4.append(var3);
            throw new IllegalArgumentException(var4.toString());
         }
      }

      public <T extends Annotation> WithCustomMapping bind(Class<T> var1, Field var2) {
         return this.bind(var1, (FieldDescription)(new FieldDescription.ForLoadedField(var2)));
      }

      public <T extends Annotation> WithCustomMapping bind(Class<T> var1, Method var2, int var3) {
         StringBuilder var4;
         if (var3 >= 0) {
            if (var2.getParameterTypes().length > var3) {
               return this.bind(var1, (ParameterDescription)(new MethodDescription.ForLoadedMethod(var2)).getParameters().get(var3));
            } else {
               var4 = new StringBuilder();
               var4.append(var2);
               var4.append(" does not declare a parameter with index ");
               var4.append(var3);
               throw new IllegalArgumentException(var4.toString());
            }
         } else {
            var4 = new StringBuilder();
            var4.append("A parameter cannot be negative: ");
            var4.append(var3);
            throw new IllegalArgumentException(var4.toString());
         }
      }

      public <T extends Annotation> WithCustomMapping bind(Class<T> var1, OffsetMapping var2) {
         return this.bind(new OffsetMapping.Factory.Simple(var1, var2));
      }

      public <T extends Annotation> WithCustomMapping bind(Class<T> var1, EnumerationDescription var2) {
         return this.bind(new OffsetMapping.ForStackManipulation.Factory(var1, var2));
      }

      public <T extends Annotation> WithCustomMapping bind(Class<T> var1, FieldDescription var2) {
         return this.bind(new OffsetMapping.ForField.Resolved.Factory(var1, var2));
      }

      public <T extends Annotation> WithCustomMapping bind(Class<T> var1, ParameterDescription var2) {
         return this.bind(new OffsetMapping.ForArgument.Resolved.Factory(var1, var2));
      }

      public <T extends Annotation> WithCustomMapping bind(Class<T> var1, TypeDescription var2) {
         return this.bind(new OffsetMapping.ForStackManipulation.Factory(var1, var2));
      }

      public <T extends Annotation> WithCustomMapping bind(Class<T> var1, StackManipulation var2, java.lang.reflect.Type var3) {
         return this.bind(var1, var2, TypeDefinition.Sort.describe(var3));
      }

      public <T extends Annotation> WithCustomMapping bind(Class<T> var1, StackManipulation var2, TypeDescription.Generic var3) {
         return this.bind(new OffsetMapping.ForStackManipulation.Factory(var1, var2, var3));
      }

      public <T extends Annotation> WithCustomMapping bind(Class<T> var1, ConstantValue var2) {
         return this.bind(new OffsetMapping.ForStackManipulation.Factory(var1, var2.toStackManipulation(), var2.getTypeDescription().asGenericType()));
      }

      public <T extends Annotation> WithCustomMapping bind(Class<T> var1, JavaConstant var2) {
         return this.bind(var1, (ConstantValue)var2);
      }

      public WithCustomMapping bind(OffsetMapping.Factory<?> var1) {
         LinkedHashMap var2 = new LinkedHashMap(this.offsetMappings);
         StringBuilder var3;
         if (var1.getAnnotationType().isAnnotation()) {
            if (var2.put(var1.getAnnotationType(), var1) == null) {
               return new WithCustomMapping(this.postProcessorFactory, var2, this.delegatorFactory);
            } else {
               var3 = new StringBuilder();
               var3.append("Annotation type already mapped: ");
               var3.append(var1.getAnnotationType());
               throw new IllegalArgumentException(var3.toString());
            }
         } else {
            var3 = new StringBuilder();
            var3.append("Not an annotation type: ");
            var3.append(var1.getAnnotationType());
            throw new IllegalArgumentException(var3.toString());
         }
      }

      public <T extends Annotation> WithCustomMapping bindDynamic(Class<T> var1, Constructor<?> var2, List<?> var3) {
         return this.bindDynamic(var1, (MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var2)), (List)var3);
      }

      public <T extends Annotation> WithCustomMapping bindDynamic(Class<T> var1, Constructor<?> var2, Object... var3) {
         return this.bindDynamic(var1, var2, Arrays.asList(var3));
      }

      public <T extends Annotation> WithCustomMapping bindDynamic(Class<T> var1, Method var2, List<?> var3) {
         return this.bindDynamic(var1, (MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var2)), (List)var3);
      }

      public <T extends Annotation> WithCustomMapping bindDynamic(Class<T> var1, Method var2, Object... var3) {
         return this.bindDynamic(var1, var2, Arrays.asList(var3));
      }

      public <T extends Annotation> WithCustomMapping bindDynamic(Class<T> var1, MethodDescription.InDefinedShape var2, List<?> var3) {
         var3 = JavaConstant.Simple.wrap(var3);
         if (var2.isInvokeBootstrap(TypeList.Explicit.of(var3))) {
            return this.bind(new OffsetMapping.ForStackManipulation.OfDynamicInvocation(var1, var2, var3));
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Not a valid bootstrap method ");
            var4.append(var2);
            var4.append(" for ");
            var4.append(var3);
            throw new IllegalArgumentException(var4.toString());
         }
      }

      public <T extends Annotation> WithCustomMapping bindDynamic(Class<T> var1, MethodDescription.InDefinedShape var2, Object... var3) {
         return this.bindDynamic(var1, var2, Arrays.asList(var3));
      }

      public <T extends Annotation> WithCustomMapping bindLambda(Class<T> var1, Constructor<?> var2, Class<?> var3) {
         return this.bindLambda(var1, (MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var2)), (TypeDescription)TypeDescription.ForLoadedType.of(var3));
      }

      public <T extends Annotation> WithCustomMapping bindLambda(Class<T> var1, Constructor<?> var2, Class<?> var3, MethodGraph.Compiler var4) {
         return this.bindLambda(var1, (MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var2)), (TypeDescription)TypeDescription.ForLoadedType.of(var3), var4);
      }

      public <T extends Annotation> WithCustomMapping bindLambda(Class<T> var1, Method var2, Class<?> var3) {
         return this.bindLambda(var1, (MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var2)), (TypeDescription)TypeDescription.ForLoadedType.of(var3));
      }

      public <T extends Annotation> WithCustomMapping bindLambda(Class<T> var1, Method var2, Class<?> var3, MethodGraph.Compiler var4) {
         return this.bindLambda(var1, (MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var2)), (TypeDescription)TypeDescription.ForLoadedType.of(var3), var4);
      }

      public <T extends Annotation> WithCustomMapping bindLambda(Class<T> var1, MethodDescription.InDefinedShape var2, TypeDescription var3) {
         return this.bindLambda(var1, var2, var3, MethodGraph.Compiler.DEFAULT);
      }

      public <T extends Annotation> WithCustomMapping bindLambda(Class<T> var1, MethodDescription.InDefinedShape var2, TypeDescription var3, MethodGraph.Compiler var4) {
         StringBuilder var5;
         if (var3.isInterface()) {
            MethodList var6 = (MethodList)var4.compile((TypeDefinition)var3).listNodes().asMethodList().filter(ElementMatchers.isAbstract());
            if (var6.size() == 1) {
               return this.bindDynamic(var1, (MethodDescription.InDefinedShape)(new MethodDescription.Latent(new TypeDescription.Latent("java.lang.invoke.LambdaMetafactory", 1, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), new TypeDescription.Generic[0]), "metafactory", 9, Collections.emptyList(), JavaType.CALL_SITE.getTypeStub().asGenericType(), Arrays.asList(new ParameterDescription.Token(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().asGenericType()), new ParameterDescription.Token(TypeDescription.ForLoadedType.of(String.class).asGenericType()), new ParameterDescription.Token(JavaType.METHOD_TYPE.getTypeStub().asGenericType()), new ParameterDescription.Token(JavaType.METHOD_TYPE.getTypeStub().asGenericType()), new ParameterDescription.Token(JavaType.METHOD_HANDLE.getTypeStub().asGenericType()), new ParameterDescription.Token(JavaType.METHOD_TYPE.getTypeStub().asGenericType())), Collections.emptyList(), Collections.emptyList(), AnnotationValue.UNDEFINED, TypeDescription.Generic.UNDEFINED)), (Object[])(JavaConstant.MethodType.ofSignature((MethodDescription)var6.asDefined().getOnly()), JavaConstant.MethodHandle.of(var2), JavaConstant.MethodType.ofSignature((MethodDescription)var6.asDefined().getOnly())));
            } else {
               var5 = new StringBuilder();
               var5.append(var3);
               var5.append(" does not define exactly one abstract method: ");
               var5.append(var6);
               throw new IllegalArgumentException(var5.toString());
            }
         } else {
            var5 = new StringBuilder();
            var5.append(var3);
            var5.append(" is not an interface type");
            throw new IllegalArgumentException(var5.toString());
         }
      }

      public <T extends Annotation> WithCustomMapping bindProperty(Class<T> var1, String var2) {
         return this.bind(Advice.OffsetMapping.ForStackManipulation.OfAnnotationProperty.of(var1, var2));
      }

      public <T extends Annotation> WithCustomMapping bindSerialized(Class<T> var1, Serializable var2) {
         return this.bindSerialized(var1, var2, var2.getClass());
      }

      public <T extends Annotation, S extends Serializable> WithCustomMapping bindSerialized(Class<T> var1, S var2, Class<? super S> var3) {
         return this.bind(Advice.OffsetMapping.ForSerializedValue.Factory.of(var1, var2, var3));
      }

      public WithCustomMapping bootstrap(Constructor<?> var1) {
         return this.bootstrap((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var1)));
      }

      public WithCustomMapping bootstrap(Constructor<?> var1, BootstrapArgumentResolver.Factory var2) {
         return this.bootstrap((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var1)), var2);
      }

      public WithCustomMapping bootstrap(Method var1) {
         return this.bootstrap((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var1)));
      }

      public WithCustomMapping bootstrap(Method var1, BootstrapArgumentResolver.Factory var2) {
         return this.bootstrap((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var1)), var2);
      }

      public WithCustomMapping bootstrap(MethodDescription.InDefinedShape var1) {
         return this.bootstrap((MethodDescription.InDefinedShape)var1, Advice.BootstrapArgumentResolver.ForDefaultValues.Factory.INSTANCE);
      }

      public WithCustomMapping bootstrap(MethodDescription.InDefinedShape var1, BootstrapArgumentResolver.Factory var2) {
         return new WithCustomMapping(this.postProcessorFactory, this.offsetMappings, Advice.Delegator.ForDynamicInvocation.of(var1, var2));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            PostProcessor.Factory var2 = this.postProcessorFactory;
            WithCustomMapping var3 = (WithCustomMapping)var1;
            if (!var2.equals(var3.postProcessorFactory)) {
               return false;
            } else if (!this.delegatorFactory.equals(var3.delegatorFactory)) {
               return false;
            } else {
               return this.offsetMappings.equals(var3.offsetMappings);
            }
         }
      }

      public int hashCode() {
         return ((this.getClass().hashCode() * 31 + this.postProcessorFactory.hashCode()) * 31 + this.delegatorFactory.hashCode()) * 31 + this.offsetMappings.hashCode();
      }

      public Advice to(Class<?> var1) {
         return this.to(var1, ClassFileLocator.ForClassLoader.of(var1.getClassLoader()));
      }

      public Advice to(Class<?> var1, Class<?> var2) {
         ClassLoader var4 = var1.getClassLoader();
         ClassLoader var3 = var2.getClassLoader();
         Object var5;
         if (var4 == var3) {
            var5 = ClassFileLocator.ForClassLoader.of(var4);
         } else {
            var5 = new ClassFileLocator.Compound(new ClassFileLocator[]{ClassFileLocator.ForClassLoader.of(var4), ClassFileLocator.ForClassLoader.of(var3)});
         }

         return this.to((Class)var1, (Class)var2, (ClassFileLocator)var5);
      }

      public Advice to(Class<?> var1, Class<?> var2, ClassFileLocator var3) {
         return this.to(TypeDescription.ForLoadedType.of(var1), TypeDescription.ForLoadedType.of(var2), var3);
      }

      public Advice to(Class<?> var1, ClassFileLocator var2) {
         return this.to(TypeDescription.ForLoadedType.of(var1), var2);
      }

      public Advice to(TypeDescription var1, TypeDescription var2) {
         return this.to((TypeDescription)var1, (TypeDescription)var2, ClassFileLocator.NoOp.INSTANCE);
      }

      public Advice to(TypeDescription var1, TypeDescription var2, ClassFileLocator var3) {
         return Advice.to(var1, var2, this.postProcessorFactory, var3, new ArrayList(this.offsetMappings.values()), this.delegatorFactory);
      }

      public Advice to(TypeDescription var1, ClassFileLocator var2) {
         return Advice.to(var1, this.postProcessorFactory, var2, new ArrayList(this.offsetMappings.values()), this.delegatorFactory);
      }

      public WithCustomMapping with(PostProcessor.Factory var1) {
         return new WithCustomMapping(new PostProcessor.Factory.Compound(new PostProcessor.Factory[]{this.postProcessorFactory, var1}), this.offsetMappings, this.delegatorFactory);
      }
   }
}
