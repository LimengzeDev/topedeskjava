package net.bytebuddy.asm;

import java.lang.reflect.Type;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.modifier.FieldManifestation;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.modifier.Ownership;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import net.bytebuddy.implementation.ExceptionMethod;
import net.bytebuddy.implementation.FieldAccessor;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.MethodCall;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.TypeCreation;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.Label;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.OpenedClassReader;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public abstract class ClassVisitorFactory<T> {
   private static final boolean ACCESS_CONTROLLER;
   private static final String DELEGATE = "delegate";
   private static final String LABELS = "labels";
   private static final String WRAP = "wrap";
   private final Class<?> type;

   static {
      boolean var0 = false;

      label16: {
         try {
            Class.forName("java.security.AccessController", false, (ClassLoader)null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
            break label16;
         } catch (ClassNotFoundException var2) {
         } catch (SecurityException var3) {
            var0 = true;
         }

         ACCESS_CONTROLLER = var0;
      }

   }

   protected ClassVisitorFactory(Class<?> var1) {
      this.type = var1;
   }

   // $FF: synthetic method
   static DynamicType.Builder access$000(ByteBuddy var0, Class var1, Class var2, Class var3, Class var4, Class var5, Class var6, Class var7, Class var8, Class var9, Class var10, Class var11, Class var12) throws Exception {
      return toMethodVisitorBuilder(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   // $FF: synthetic method
   static DynamicType.Builder access$100(ByteBuddy var0, Class var1, Class var2, Class var3, Class var4, Implementation var5) throws Exception {
      return toVisitorBuilder(var0, var1, var2, var3, var4, var5);
   }

   // $FF: synthetic method
   static DynamicType access$200(DynamicType.Builder var0, Class var1, Class var2, TypeDescription var3, TypeDescription var4) throws Exception {
      return toAttributeWrapper(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   static MethodCall.ArgumentLoader.Factory access$300(TypeDescription var0, Class var1, String var2, int var3, boolean var4) {
      return toConvertedParameter(var0, var1, var2, var3, var4);
   }

   @AccessControllerPlugin.Enhance
   private static <T> T doPrivileged(PrivilegedAction<T> var0) {
      return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
   }

   public static <S> ClassVisitorFactory<S> of(Class<S> var0) {
      return of(var0, (new ByteBuddy()).with(TypeValidation.DISABLED));
   }

   public static <S> ClassVisitorFactory<S> of(Class<S> var0, ByteBuddy var1) {
      return (ClassVisitorFactory)doPrivileged(new CreateClassVisitorFactory(var0, var1));
   }

   private static DynamicType toAttributeWrapper(DynamicType.Builder<?> var0, Class<?> var1, Class<?> var2, TypeDescription var3, TypeDescription var4) throws Exception {
      return var0.defineField("delegate", (Type)var2, (ModifierContributor.ForField[])(Visibility.PUBLIC, FieldManifestation.FINAL)).defineConstructor(new ModifierContributor.ForMethod[]{Visibility.PUBLIC}).withParameters(var2).intercept(MethodCall.invoke(var1.getDeclaredConstructor(String.class)).onSuper().with(new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.REFERENCE.loadFrom(1), FieldAccess.forField((FieldDescription.InDefinedShape)(new FieldDescription.ForLoadedField(var2.getField("type")))).read()}), (Type)String.class).andThen(FieldAccessor.ofField("delegate").setsArgumentAt(0))).defineMethod("attribute", var1, new ModifierContributor.ForMethod[]{Visibility.PUBLIC, Ownership.STATIC}).withParameters(var2).intercept(new Implementation.Simple(new ByteCodeAppender[]{new AttributeTranslator(var1, var2, var3, var4)})).method(ElementMatchers.isProtected()).intercept(ExceptionMethod.throwing(UnsupportedOperationException.class)).method(ElementMatchers.named("isUnknown")).intercept(MethodCall.invoke(var2.getMethod("isUnknown")).onField("delegate")).method(ElementMatchers.named("isCodeAttribute")).intercept(MethodCall.invoke(var2.getMethod("isCodeAttribute")).onField("delegate")).make();
   }

   private static MethodCall.ArgumentLoader.Factory toConvertedParameter(TypeDescription var0, Class<?> var1, String var2, int var3, boolean var4) {
      Object var5;
      if (var4) {
         var5 = MethodVariableAccess.loadThis();
      } else {
         var5 = StackManipulation.Trivial.INSTANCE;
      }

      return new MethodCall.ArgumentLoader.ForStackManipulation(new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var5, MethodVariableAccess.REFERENCE.loadFrom(var3), MethodInvocation.invoke((MethodDescription.InDefinedShape)((MethodList)var0.getDeclaredMethods().filter(ElementMatchers.named(var2))).getOnly())}), var1);
   }

   private static DynamicType.Builder<?> toMethodVisitorBuilder(ByteBuddy var0, Class<?> var1, Class<?> var2, @MaybeNull Class<?> var3, @MaybeNull Class<?> var4, @MaybeNull Class<?> var5, @MaybeNull Class<?> var6, @MaybeNull Class<?> var7, @MaybeNull Class<?> var8, @MaybeNull Class<?> var9, @MaybeNull Class<?> var10, @MaybeNull Class<?> var11, @MaybeNull Class<?> var12) throws Exception {
      DynamicType.Builder var14 = toVisitorBuilder(var0, var1, var2, var3, var4, FieldAccessor.ofField("labels").setsValue(new StackManipulation.Compound(new StackManipulation[]{TypeCreation.of(TypeDescription.ForLoadedType.of(HashMap.class)), Duplication.SINGLE, MethodInvocation.invoke((MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(HashMap.class).getDeclaredMethods().filter(ElementMatchers.isConstructor().and(ElementMatchers.takesArguments(0)))).getOnly())}), Map.class));
      Object var13 = var14;
      if (var5 != null) {
         var13 = var14;
         if (var6 != null) {
            var13 = var14.defineField("labels", (Type)Map.class, (ModifierContributor.ForField[])(Visibility.PRIVATE, FieldManifestation.FINAL)).defineMethod("label", var6, new ModifierContributor.ForMethod[]{Visibility.PRIVATE}).withParameters(var5).intercept(new Implementation.Simple(new ByteCodeAppender[]{new LabelTranslator(var6)})).defineMethod("labels", TypeDescription.ArrayProjection.of(TypeDescription.ForLoadedType.of(var6)), new ModifierContributor.ForMethod[]{Visibility.PRIVATE}).withParameters(TypeDescription.ArrayProjection.of(TypeDescription.ForLoadedType.of(var5))).intercept(new Implementation.Simple(new ByteCodeAppender[]{new LabelArrayTranslator(var5, var6)})).defineMethod("frames", Object[].class, new ModifierContributor.ForMethod[]{Visibility.PRIVATE}).withParameters(Object[].class).intercept(new Implementation.Simple(new ByteCodeAppender[]{new FrameTranslator(var5, var6)}));
         }
      }

      Object var15 = var13;
      if (var9 != null) {
         var15 = var13;
         if (var10 != null) {
            var15 = ((DynamicType.Builder)var13).defineMethod("handle", (Type)var10, (ModifierContributor.ForMethod[])(Visibility.PRIVATE, Ownership.STATIC)).withParameters(var9).intercept(new Implementation.Simple(new ByteCodeAppender[]{new HandleTranslator(var9, var10)}));
         }
      }

      var13 = var15;
      if (var11 != null) {
         var13 = var15;
         if (var12 != null) {
            var13 = var15;
            if (var9 != null) {
               var13 = var15;
               if (var10 != null) {
                  var13 = ((DynamicType.Builder)var15).defineMethod("constantDyanmic", (Type)var12, (ModifierContributor.ForMethod[])(Visibility.PRIVATE, Ownership.STATIC)).withParameters(var11).intercept(new Implementation.Simple(new ByteCodeAppender[]{new ConstantDynamicTranslator(var11, var12, var9, var10)}));
               }
            }
         }
      }

      return ((DynamicType.Builder)var13).defineMethod("constant", (Type)Object.class, (ModifierContributor.ForMethod[])(Visibility.PRIVATE, Ownership.STATIC)).withParameters(Object.class).intercept(new Implementation.Simple(new ByteCodeAppender[]{new ConstantTranslator(var9, var10, var7, var8, var11, var12)})).defineMethod("constants", Object[].class, new ModifierContributor.ForMethod[]{Visibility.PRIVATE, Ownership.STATIC}).withParameters(Object[].class).intercept(new Implementation.Simple(new ByteCodeAppender[]{new ConstantArrayTranslator()}));
   }

   private static DynamicType.Builder<?> toVisitorBuilder(ByteBuddy var0, Class<?> var1, Class<?> var2, @MaybeNull Class<?> var3, @MaybeNull Class<?> var4, Implementation var5) throws Exception {
      DynamicType.Builder.MethodDefinition.ReceiverTypeDefinition var7 = var0.subclass(var1, ConstructorStrategy.Default.NO_CONSTRUCTORS).defineField("delegate", (Type)var2, (ModifierContributor.ForField[])(Visibility.PRIVATE, FieldManifestation.FINAL)).defineConstructor(new ModifierContributor.ForMethod[]{Visibility.PUBLIC}).withParameters(var2).intercept(MethodCall.invoke(var1.getDeclaredConstructor(Integer.TYPE)).with(new Object[]{OpenedClassReader.ASM_API}).andThen(FieldAccessor.ofField("delegate").setsArgumentAt(0)).andThen(var5)).defineMethod("wrap", var1, new ModifierContributor.ForMethod[]{Visibility.PUBLIC, Ownership.STATIC}).withParameters(var2).intercept(new Implementation.Simple(new ByteCodeAppender[]{new NullCheckedConstruction(var2)}));
      DynamicType.Builder.MethodDefinition.ReceiverTypeDefinition var6 = var7;
      if (var3 != null) {
         if (var4 == null) {
            var6 = var7;
         } else {
            var6 = var7.defineMethod("typePath", (Type)var4, (ModifierContributor.ForMethod[])(Visibility.PRIVATE, Ownership.STATIC)).withParameters(var3).intercept(new Implementation.Simple(new ByteCodeAppender[]{new TypePathTranslator(var3, var4)}));
         }
      }

      return var6;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.type.equals(((ClassVisitorFactory)var1).type);
      }
   }

   public Class<?> getType() {
      return this.type;
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.type.hashCode();
   }

   public abstract ClassVisitor unwrap(T var1);

   public abstract T wrap(ClassVisitor var1);

   @HashCodeAndEqualsPlugin.Enhance
   protected static class AttributeTranslator implements ByteCodeAppender {
      protected static final String NAME = "attribute";
      private final Class<?> sourceAttribute;
      private final TypeDescription sourceWrapper;
      private final Class<?> targetAttribute;
      private final TypeDescription targetWrapper;

      protected AttributeTranslator(Class<?> var1, Class<?> var2, TypeDescription var3, TypeDescription var4) {
         this.sourceAttribute = var1;
         this.targetAttribute = var2;
         this.sourceWrapper = var3;
         this.targetWrapper = var4;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         Label var4 = new Label();
         Label var5 = new Label();
         var1.visitVarInsn(25, 0);
         var1.visitJumpInsn(199, var4);
         var1.visitInsn(1);
         var1.visitInsn(176);
         var1.visitLabel(var4);
         var2.getFrameGeneration().same(var1, var3.getParameters().asTypeList());
         var1.visitVarInsn(25, 0);
         var1.visitTypeInsn(193, this.targetWrapper.getInternalName());
         var1.visitJumpInsn(153, var5);
         var1.visitVarInsn(25, 0);
         var1.visitTypeInsn(192, this.targetWrapper.getInternalName());
         var1.visitFieldInsn(180, this.targetWrapper.getInternalName(), "delegate", net.bytebuddy.jar.asm.Type.getDescriptor(this.sourceAttribute));
         var1.visitInsn(176);
         var1.visitLabel(var5);
         var2.getFrameGeneration().same(var1, var3.getParameters().asTypeList());
         var1.visitTypeInsn(187, this.sourceWrapper.getInternalName());
         var1.visitInsn(89);
         var1.visitVarInsn(25, 0);
         var1.visitMethodInsn(183, this.sourceWrapper.getInternalName(), "<init>", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.VOID_TYPE, net.bytebuddy.jar.asm.Type.getType(this.targetAttribute)), false);
         var1.visitInsn(176);
         return new ByteCodeAppender.Size(3, 1);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            Class var2 = this.sourceAttribute;
            AttributeTranslator var3 = (AttributeTranslator)var1;
            if (!var2.equals(var3.sourceAttribute)) {
               return false;
            } else if (!this.targetAttribute.equals(var3.targetAttribute)) {
               return false;
            } else if (!this.sourceWrapper.equals(var3.sourceWrapper)) {
               return false;
            } else {
               return this.targetWrapper.equals(var3.targetWrapper);
            }
         }
      }

      public int hashCode() {
         return (((this.getClass().hashCode() * 31 + this.sourceAttribute.hashCode()) * 31 + this.targetAttribute.hashCode()) * 31 + this.sourceWrapper.hashCode()) * 31 + this.targetWrapper.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ConstantArrayTranslator implements ByteCodeAppender {
      protected static final String NAME = "constants";

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         Label var6 = new Label();
         Label var4 = new Label();
         Label var5 = new Label();
         var1.visitVarInsn(25, 0);
         var1.visitJumpInsn(199, var6);
         var1.visitInsn(1);
         var1.visitInsn(176);
         var1.visitLabel(var6);
         var2.getFrameGeneration().same(var1, var3.getParameters().asTypeList());
         var1.visitVarInsn(25, 0);
         var1.visitInsn(190);
         var1.visitTypeInsn(189, net.bytebuddy.jar.asm.Type.getInternalName(Object.class));
         var1.visitVarInsn(58, 1);
         var1.visitInsn(3);
         var1.visitVarInsn(54, 2);
         var1.visitLabel(var4);
         var2.getFrameGeneration().append(var1, Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE)), var3.getParameters().asTypeList());
         var1.visitVarInsn(21, 2);
         var1.visitVarInsn(25, 1);
         var1.visitInsn(190);
         var1.visitJumpInsn(162, var5);
         var1.visitVarInsn(25, 1);
         var1.visitVarInsn(21, 2);
         var1.visitVarInsn(25, 0);
         var1.visitVarInsn(21, 2);
         var1.visitInsn(50);
         var1.visitMethodInsn(184, var2.getInstrumentedType().getInternalName(), "constant", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(Object.class), net.bytebuddy.jar.asm.Type.getType(Object.class)), false);
         var1.visitInsn(83);
         var1.visitIincInsn(2, 1);
         var1.visitJumpInsn(167, var4);
         var1.visitLabel(var5);
         var2.getFrameGeneration().chop(var1, 1, CompoundList.of((List)var3.getParameters().asTypeList(), (Object)TypeDescription.ForLoadedType.of(Object[].class)));
         var1.visitVarInsn(25, 1);
         var1.visitInsn(176);
         return new ByteCodeAppender.Size(4, 3);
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
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ConstantDynamicTranslator implements ByteCodeAppender {
      protected static final String NAME = "constantDyanmic";
      private final Class<?> sourceConstantDynamic;
      private final Class<?> sourceHandle;
      private final Class<?> targetConstantDynamic;
      private final Class<?> targetHandle;

      protected ConstantDynamicTranslator(Class<?> var1, Class<?> var2, Class<?> var3, Class<?> var4) {
         this.sourceConstantDynamic = var1;
         this.targetConstantDynamic = var2;
         this.sourceHandle = var3;
         this.targetHandle = var4;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         Label var5 = new Label();
         Label var4 = new Label();
         var1.visitVarInsn(25, 0);
         var1.visitMethodInsn(182, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceConstantDynamic), "getBootstrapMethodArgumentCount", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.INT_TYPE), false);
         var1.visitTypeInsn(189, net.bytebuddy.jar.asm.Type.getInternalName(Object.class));
         var1.visitVarInsn(58, 1);
         var1.visitInsn(3);
         var1.visitVarInsn(54, 2);
         var1.visitLabel(var5);
         var2.getFrameGeneration().append(var1, Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE)), var3.getParameters().asTypeList());
         var1.visitVarInsn(21, 2);
         var1.visitVarInsn(25, 1);
         var1.visitInsn(190);
         var1.visitJumpInsn(162, var4);
         var1.visitVarInsn(25, 1);
         var1.visitVarInsn(21, 2);
         var1.visitVarInsn(25, 0);
         var1.visitVarInsn(21, 2);
         var1.visitMethodInsn(182, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceConstantDynamic), "getBootstrapMethodArgument", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(Object.class), net.bytebuddy.jar.asm.Type.INT_TYPE), false);
         var1.visitMethodInsn(184, var2.getInstrumentedType().getInternalName(), "ldc", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(Object.class), net.bytebuddy.jar.asm.Type.getType(Object.class)), false);
         var1.visitInsn(83);
         var1.visitIincInsn(2, 1);
         var1.visitJumpInsn(167, var5);
         var1.visitLabel(var4);
         var2.getFrameGeneration().chop(var1, 1, CompoundList.of((List)var3.getParameters().asTypeList(), (Object)TypeDescription.ForLoadedType.of(Object[].class)));
         var1.visitTypeInsn(187, net.bytebuddy.jar.asm.Type.getInternalName(this.targetConstantDynamic));
         var1.visitInsn(89);
         var1.visitVarInsn(25, 0);
         var1.visitMethodInsn(182, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceConstantDynamic), "getName", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(String.class)), false);
         var1.visitVarInsn(25, 0);
         var1.visitMethodInsn(182, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceConstantDynamic), "getDescriptor", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(String.class)), false);
         var1.visitVarInsn(25, 0);
         var1.visitMethodInsn(182, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceConstantDynamic), "getBootstrapMethod", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(this.sourceHandle)), false);
         var1.visitMethodInsn(184, var2.getInstrumentedType().getInternalName(), "handle", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(this.targetHandle), net.bytebuddy.jar.asm.Type.getType(this.sourceHandle)), false);
         var1.visitVarInsn(25, 1);
         var1.visitMethodInsn(183, net.bytebuddy.jar.asm.Type.getInternalName(this.targetConstantDynamic), "<init>", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.VOID_TYPE, net.bytebuddy.jar.asm.Type.getType(String.class), net.bytebuddy.jar.asm.Type.getType(String.class), net.bytebuddy.jar.asm.Type.getType(this.targetHandle), net.bytebuddy.jar.asm.Type.getType(Object[].class)), false);
         var1.visitInsn(176);
         var1.visitMaxs(6, 3);
         return new ByteCodeAppender.Size(6, 3);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            Class var2 = this.sourceConstantDynamic;
            ConstantDynamicTranslator var3 = (ConstantDynamicTranslator)var1;
            if (!var2.equals(var3.sourceConstantDynamic)) {
               return false;
            } else if (!this.targetConstantDynamic.equals(var3.targetConstantDynamic)) {
               return false;
            } else if (!this.sourceHandle.equals(var3.sourceHandle)) {
               return false;
            } else {
               return this.targetHandle.equals(var3.targetHandle);
            }
         }
      }

      public int hashCode() {
         return (((this.getClass().hashCode() * 31 + this.sourceConstantDynamic.hashCode()) * 31 + this.targetConstantDynamic.hashCode()) * 31 + this.sourceHandle.hashCode()) * 31 + this.targetHandle.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ConstantTranslator implements ByteCodeAppender {
      protected static final String NAME = "constant";
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
      @MaybeNull
      private final Class<?> sourceConstantDynamic;
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
      @MaybeNull
      private final Class<?> sourceHandle;
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
      @MaybeNull
      private final Class<?> sourceType;
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
      @MaybeNull
      private final Class<?> targetConstantDynamic;
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
      @MaybeNull
      private final Class<?> targetHandle;
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
      @MaybeNull
      private final Class<?> targetType;

      protected ConstantTranslator(@MaybeNull Class<?> var1, @MaybeNull Class<?> var2, @MaybeNull Class<?> var3, @MaybeNull Class<?> var4, @MaybeNull Class<?> var5, @MaybeNull Class<?> var6) {
         this.sourceHandle = var1;
         this.targetHandle = var2;
         this.sourceType = var3;
         this.targetType = var4;
         this.sourceConstantDynamic = var5;
         this.targetConstantDynamic = var6;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         Label var4 = new Label();
         Label var5 = new Label();
         Label var6 = new Label();
         if (this.sourceType != null && this.targetType != null) {
            var1.visitVarInsn(25, 0);
            var1.visitTypeInsn(193, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceType));
            var1.visitJumpInsn(153, var4);
            var1.visitVarInsn(25, 0);
            var1.visitTypeInsn(192, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceType));
            var1.visitMethodInsn(182, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceType), "getDescriptor", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(String.class)), false);
            var1.visitMethodInsn(184, net.bytebuddy.jar.asm.Type.getInternalName(this.targetType), "getType", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(this.targetType), net.bytebuddy.jar.asm.Type.getType(String.class)), false);
            var1.visitInsn(176);
            var1.visitLabel(var4);
            var2.getFrameGeneration().same(var1, var3.getParameters().asTypeList());
         }

         if (this.sourceHandle != null && this.targetHandle != null) {
            var1.visitVarInsn(25, 0);
            var1.visitTypeInsn(193, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceHandle));
            var1.visitJumpInsn(153, var5);
            var1.visitVarInsn(25, 0);
            var1.visitTypeInsn(192, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceHandle));
            var1.visitMethodInsn(184, var2.getInstrumentedType().getInternalName(), "handle", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(this.targetHandle), net.bytebuddy.jar.asm.Type.getType(this.sourceHandle)), false);
            var1.visitInsn(176);
            var1.visitLabel(var5);
            var2.getFrameGeneration().same(var1, var3.getParameters().asTypeList());
         }

         if (this.sourceConstantDynamic != null && this.targetConstantDynamic != null) {
            var1.visitVarInsn(25, 0);
            var1.visitTypeInsn(193, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceConstantDynamic));
            var1.visitJumpInsn(153, var6);
            var1.visitVarInsn(25, 0);
            var1.visitTypeInsn(192, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceConstantDynamic));
            var1.visitMethodInsn(184, var2.getInstrumentedType().getInternalName(), "constantDyanmic", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(this.targetConstantDynamic), net.bytebuddy.jar.asm.Type.getType(this.sourceConstantDynamic)), false);
            var1.visitInsn(176);
            var1.visitLabel(var6);
            var2.getFrameGeneration().same(var1, var3.getParameters().asTypeList());
         }

         var1.visitVarInsn(25, 0);
         var1.visitInsn(176);
         return new ByteCodeAppender.Size(1, 1);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            Class var2 = this.sourceHandle;
            ConstantTranslator var4 = (ConstantTranslator)var1;
            Class var3 = var4.sourceHandle;
            if (var3 != null) {
               if (var2 == null) {
                  return false;
               }

               if (!var2.equals(var3)) {
                  return false;
               }
            } else if (var2 != null) {
               return false;
            }

            var2 = this.targetHandle;
            var3 = var4.targetHandle;
            if (var3 != null) {
               if (var2 == null) {
                  return false;
               }

               if (!var2.equals(var3)) {
                  return false;
               }
            } else if (var2 != null) {
               return false;
            }

            var3 = this.sourceType;
            var2 = var4.sourceType;
            if (var2 != null) {
               if (var3 == null) {
                  return false;
               }

               if (!var3.equals(var2)) {
                  return false;
               }
            } else if (var3 != null) {
               return false;
            }

            label76: {
               var2 = this.targetType;
               var3 = var4.targetType;
               if (var3 != null) {
                  if (var2 != null) {
                     if (!var2.equals(var3)) {
                        return false;
                     }
                     break label76;
                  }
               } else if (var2 == null) {
                  break label76;
               }

               return false;
            }

            var2 = this.sourceConstantDynamic;
            var3 = var4.sourceConstantDynamic;
            if (var3 != null) {
               if (var2 == null) {
                  return false;
               }

               if (!var2.equals(var3)) {
                  return false;
               }
            } else if (var2 != null) {
               return false;
            }

            var2 = this.targetConstantDynamic;
            Class var5 = var4.targetConstantDynamic;
            if (var5 != null) {
               if (var2 == null) {
                  return false;
               }

               if (!var2.equals(var5)) {
                  return false;
               }
            } else if (var2 != null) {
               return false;
            }

            return true;
         }
      }

      public int hashCode() {
         int var2 = this.getClass().hashCode() * 31;
         Class var3 = this.sourceHandle;
         int var1 = var2;
         if (var3 != null) {
            var1 = var2 + var3.hashCode();
         }

         var2 = var1 * 31;
         var3 = this.targetHandle;
         var1 = var2;
         if (var3 != null) {
            var1 = var2 + var3.hashCode();
         }

         var2 = var1 * 31;
         var3 = this.sourceType;
         var1 = var2;
         if (var3 != null) {
            var1 = var2 + var3.hashCode();
         }

         var2 = var1 * 31;
         var3 = this.targetType;
         var1 = var2;
         if (var3 != null) {
            var1 = var2 + var3.hashCode();
         }

         var2 = var1 * 31;
         var3 = this.sourceConstantDynamic;
         var1 = var2;
         if (var3 != null) {
            var1 = var2 + var3.hashCode();
         }

         var2 = var1 * 31;
         var3 = this.targetConstantDynamic;
         var1 = var2;
         if (var3 != null) {
            var1 = var2 + var3.hashCode();
         }

         return var1;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class CreateClassVisitorFactory<S> implements PrivilegedAction<ClassVisitorFactory<S>> {
      private final ByteBuddy byteBuddy;
      private final Class<S> classVisitor;

      protected CreateClassVisitorFactory(Class<S> var1, ByteBuddy var2) {
         this.classVisitor = var1;
         this.byteBuddy = var2;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            Class var2 = this.classVisitor;
            CreateClassVisitorFactory var3 = (CreateClassVisitorFactory)var1;
            if (!var2.equals(var3.classVisitor)) {
               return false;
            } else {
               return this.byteBuddy.equals(var3.byteBuddy);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.classVisitor.hashCode()) * 31 + this.byteBuddy.hashCode();
      }

      public ClassVisitorFactory<S> run() {
         // $FF: Couldn't be decompiled
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class FrameTranslator implements ByteCodeAppender {
      protected static final String NAME = "frames";
      private final Class<?> sourceLabel;
      private final Class<?> targetLabel;

      protected FrameTranslator(Class<?> var1, Class<?> var2) {
         this.sourceLabel = var1;
         this.targetLabel = var2;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         Label var7 = new Label();
         Label var6 = new Label();
         Label var4 = new Label();
         Label var8 = new Label();
         Label var5 = new Label();
         var1.visitVarInsn(25, 1);
         var1.visitJumpInsn(199, var7);
         var1.visitInsn(1);
         var1.visitInsn(176);
         var1.visitLabel(var7);
         var2.getFrameGeneration().same(var1, CompoundList.of((Object)var2.getInstrumentedType(), (List)var3.getParameters().asTypeList()));
         var1.visitVarInsn(25, 1);
         var1.visitInsn(190);
         var1.visitTypeInsn(189, net.bytebuddy.jar.asm.Type.getInternalName(Object.class));
         var1.visitVarInsn(58, 2);
         var1.visitInsn(3);
         var1.visitVarInsn(54, 3);
         var1.visitLabel(var6);
         var2.getFrameGeneration().append(var1, Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE)), CompoundList.of((Object)var2.getInstrumentedType(), (List)var3.getParameters().asTypeList()));
         var1.visitVarInsn(21, 3);
         var1.visitVarInsn(25, 1);
         var1.visitInsn(190);
         var1.visitJumpInsn(162, var8);
         var1.visitVarInsn(25, 2);
         var1.visitVarInsn(21, 3);
         var1.visitVarInsn(25, 1);
         var1.visitVarInsn(21, 3);
         var1.visitInsn(50);
         var1.visitTypeInsn(193, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceLabel));
         var1.visitJumpInsn(153, var5);
         var1.visitVarInsn(25, 0);
         var1.visitVarInsn(25, 1);
         var1.visitVarInsn(21, 3);
         var1.visitInsn(50);
         var1.visitTypeInsn(192, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceLabel));
         var1.visitMethodInsn(183, var2.getInstrumentedType().getInternalName(), "label", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(this.targetLabel), net.bytebuddy.jar.asm.Type.getType(this.sourceLabel)), false);
         var1.visitJumpInsn(167, var4);
         var1.visitLabel(var5);
         var2.getFrameGeneration().full(var1, Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE)), CompoundList.of(Collections.singletonList(var2.getInstrumentedType()), var3.getParameters().asTypeList(), Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE))));
         var1.visitVarInsn(25, 1);
         var1.visitVarInsn(21, 3);
         var1.visitInsn(50);
         var1.visitLabel(var4);
         var2.getFrameGeneration().full(var1, Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE), TypeDescription.ForLoadedType.of(Object.class)), CompoundList.of(Collections.singletonList(var2.getInstrumentedType()), var3.getParameters().asTypeList(), Arrays.asList(TypeDescription.ForLoadedType.of(Object[].class), TypeDescription.ForLoadedType.of(Integer.TYPE))));
         var1.visitInsn(83);
         var1.visitIincInsn(3, 1);
         var1.visitJumpInsn(167, var6);
         var1.visitLabel(var8);
         var2.getFrameGeneration().chop(var1, 1, CompoundList.of(Collections.singletonList(var2.getInstrumentedType()), var3.getParameters().asTypeList(), Collections.singletonList(TypeDescription.ForLoadedType.of(Object[].class))));
         var1.visitVarInsn(25, 2);
         var1.visitInsn(176);
         return new ByteCodeAppender.Size(5, 4);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            Class var2 = this.sourceLabel;
            FrameTranslator var3 = (FrameTranslator)var1;
            if (!var2.equals(var3.sourceLabel)) {
               return false;
            } else {
               return this.targetLabel.equals(var3.targetLabel);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.sourceLabel.hashCode()) * 31 + this.targetLabel.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class HandleTranslator implements ByteCodeAppender {
      protected static final String NAME = "handle";
      private final Class<?> sourceHandle;
      private final Class<?> targetHandle;

      protected HandleTranslator(Class<?> var1, Class<?> var2) {
         this.sourceHandle = var1;
         this.targetHandle = var2;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         Label var4 = new Label();
         var1.visitVarInsn(25, 0);
         var1.visitJumpInsn(199, var4);
         var1.visitInsn(1);
         var1.visitInsn(176);
         var1.visitLabel(var4);
         var2.getFrameGeneration().same(var1, var3.getParameters().asTypeList());
         var1.visitTypeInsn(187, net.bytebuddy.jar.asm.Type.getInternalName(this.targetHandle));
         var1.visitInsn(89);
         var1.visitVarInsn(25, 0);
         var1.visitMethodInsn(182, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceHandle), "getTag", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.INT_TYPE), false);
         var1.visitVarInsn(25, 0);
         var1.visitMethodInsn(182, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceHandle), "getOwner", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(String.class)), false);
         var1.visitVarInsn(25, 0);
         var1.visitMethodInsn(182, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceHandle), "getName", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(String.class)), false);
         var1.visitVarInsn(25, 0);
         var1.visitMethodInsn(182, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceHandle), "getDesc", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(String.class)), false);
         var1.visitVarInsn(25, 0);
         var1.visitMethodInsn(182, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceHandle), "isInterface", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.BOOLEAN_TYPE), false);
         var1.visitMethodInsn(183, net.bytebuddy.jar.asm.Type.getInternalName(this.targetHandle), "<init>", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.VOID_TYPE, net.bytebuddy.jar.asm.Type.INT_TYPE, net.bytebuddy.jar.asm.Type.getType(String.class), net.bytebuddy.jar.asm.Type.getType(String.class), net.bytebuddy.jar.asm.Type.getType(String.class), net.bytebuddy.jar.asm.Type.BOOLEAN_TYPE), false);
         var1.visitInsn(176);
         return new ByteCodeAppender.Size(7, 1);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            Class var2 = this.sourceHandle;
            HandleTranslator var3 = (HandleTranslator)var1;
            if (!var2.equals(var3.sourceHandle)) {
               return false;
            } else {
               return this.targetHandle.equals(var3.targetHandle);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.sourceHandle.hashCode()) * 31 + this.targetHandle.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class LabelArrayTranslator implements ByteCodeAppender {
      protected static final String NAME = "labels";
      private final Class<?> sourceLabel;
      private final Class<?> targetLabel;

      protected LabelArrayTranslator(Class<?> var1, Class<?> var2) {
         this.sourceLabel = var1;
         this.targetLabel = var2;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         Label var5 = new Label();
         Label var6 = new Label();
         Label var4 = new Label();
         var1.visitVarInsn(25, 1);
         var1.visitJumpInsn(199, var5);
         var1.visitInsn(1);
         var1.visitInsn(176);
         var1.visitLabel(var5);
         var2.getFrameGeneration().same(var1, CompoundList.of((Object)var2.getInstrumentedType(), (List)var3.getParameters().asTypeList()));
         var1.visitVarInsn(25, 1);
         var1.visitInsn(190);
         var1.visitTypeInsn(189, net.bytebuddy.jar.asm.Type.getInternalName(this.targetLabel));
         var1.visitVarInsn(58, 2);
         var1.visitInsn(3);
         var1.visitVarInsn(54, 3);
         var1.visitLabel(var6);
         var2.getFrameGeneration().append(var1, Arrays.asList(TypeDescription.ArrayProjection.of(TypeDescription.ForLoadedType.of(this.targetLabel)), TypeDescription.ForLoadedType.of(Integer.TYPE)), CompoundList.of((Object)var2.getInstrumentedType(), (List)var3.getParameters().asTypeList()));
         var1.visitVarInsn(21, 3);
         var1.visitVarInsn(25, 1);
         var1.visitInsn(190);
         var1.visitJumpInsn(162, var4);
         var1.visitVarInsn(25, 2);
         var1.visitVarInsn(21, 3);
         var1.visitVarInsn(25, 0);
         var1.visitVarInsn(25, 1);
         var1.visitVarInsn(21, 3);
         var1.visitInsn(50);
         var1.visitMethodInsn(183, var2.getInstrumentedType().getInternalName(), "label", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(this.targetLabel), net.bytebuddy.jar.asm.Type.getType(this.sourceLabel)), false);
         var1.visitInsn(83);
         var1.visitIincInsn(3, 1);
         var1.visitJumpInsn(167, var6);
         var1.visitLabel(var4);
         var2.getFrameGeneration().chop(var1, 1, CompoundList.of(Collections.singletonList(var2.getInstrumentedType()), var3.getParameters().asTypeList(), Collections.singletonList(TypeDescription.ArrayProjection.of(TypeDescription.ForLoadedType.of(this.targetLabel)))));
         var1.visitVarInsn(25, 2);
         var1.visitInsn(176);
         return new ByteCodeAppender.Size(5, 4);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            Class var2 = this.sourceLabel;
            LabelArrayTranslator var3 = (LabelArrayTranslator)var1;
            if (!var2.equals(var3.sourceLabel)) {
               return false;
            } else {
               return this.targetLabel.equals(var3.targetLabel);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.sourceLabel.hashCode()) * 31 + this.targetLabel.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class LabelTranslator implements ByteCodeAppender {
      protected static final String NAME = "label";
      private final Class<?> target;

      protected LabelTranslator(Class<?> var1) {
         this.target = var1;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         Label var5 = new Label();
         Label var4 = new Label();
         var1.visitVarInsn(25, 1);
         var1.visitJumpInsn(199, var5);
         var1.visitInsn(1);
         var1.visitInsn(176);
         var1.visitLabel(var5);
         var2.getFrameGeneration().same(var1, CompoundList.of((Object)var2.getInstrumentedType(), (List)var3.getParameters().asTypeList()));
         var1.visitVarInsn(25, 0);
         var1.visitFieldInsn(180, var2.getInstrumentedType().getInternalName(), "labels", net.bytebuddy.jar.asm.Type.getDescriptor(Map.class));
         var1.visitVarInsn(25, 1);
         var1.visitMethodInsn(185, net.bytebuddy.jar.asm.Type.getInternalName(Map.class), "get", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(Object.class), net.bytebuddy.jar.asm.Type.getType(Object.class)), true);
         var1.visitTypeInsn(192, net.bytebuddy.jar.asm.Type.getInternalName(this.target));
         var1.visitVarInsn(58, 2);
         var1.visitVarInsn(25, 2);
         var1.visitJumpInsn(199, var4);
         var1.visitTypeInsn(187, net.bytebuddy.jar.asm.Type.getInternalName(this.target));
         var1.visitInsn(89);
         var1.visitMethodInsn(183, net.bytebuddy.jar.asm.Type.getInternalName(this.target), "<init>", "()V", false);
         var1.visitVarInsn(58, 2);
         var1.visitVarInsn(25, 0);
         var1.visitFieldInsn(180, var2.getInstrumentedType().getInternalName(), "labels", net.bytebuddy.jar.asm.Type.getDescriptor(Map.class));
         var1.visitVarInsn(25, 1);
         var1.visitVarInsn(25, 2);
         var1.visitMethodInsn(185, net.bytebuddy.jar.asm.Type.getInternalName(Map.class), "put", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(Object.class), net.bytebuddy.jar.asm.Type.getType(Object.class), net.bytebuddy.jar.asm.Type.getType(Object.class)), true);
         var1.visitInsn(87);
         var1.visitLabel(var4);
         var2.getFrameGeneration().append(var1, Collections.singletonList(TypeDescription.ForLoadedType.of(this.target)), CompoundList.of((Object)var2.getInstrumentedType(), (List)var3.getParameters().asTypeList()));
         var1.visitVarInsn(25, 2);
         var1.visitInsn(176);
         return new ByteCodeAppender.Size(3, 3);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.target.equals(((LabelTranslator)var1).target);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.target.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class NullCheckedConstruction implements ByteCodeAppender {
      private final Class<?> type;

      protected NullCheckedConstruction(Class<?> var1) {
         this.type = var1;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         var1.visitVarInsn(25, 0);
         Label var4 = new Label();
         var1.visitJumpInsn(198, var4);
         var1.visitTypeInsn(187, var2.getInstrumentedType().getInternalName());
         var1.visitInsn(89);
         var1.visitVarInsn(25, 0);
         var1.visitMethodInsn(183, var2.getInstrumentedType().getInternalName(), "<init>", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.VOID_TYPE, net.bytebuddy.jar.asm.Type.getType(this.type)), false);
         var1.visitInsn(176);
         var1.visitLabel(var4);
         var2.getFrameGeneration().same(var1, var3.getParameters().asTypeList());
         var1.visitInsn(1);
         var1.visitInsn(176);
         return new ByteCodeAppender.Size(3, 1);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.type.equals(((NullCheckedConstruction)var1).type);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.type.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class TypePathTranslator implements ByteCodeAppender {
      protected static final String NAME = "typePath";
      private final Class<?> sourceTypePath;
      private final Class<?> targetTypePath;

      protected TypePathTranslator(Class<?> var1, Class<?> var2) {
         this.sourceTypePath = var1;
         this.targetTypePath = var2;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         Label var5 = new Label();
         Label var4 = new Label();
         var1.visitVarInsn(25, 0);
         var1.visitJumpInsn(199, var5);
         var1.visitInsn(1);
         var1.visitJumpInsn(167, var4);
         var2.getFrameGeneration().same(var1, var3.getParameters().asTypeList());
         var1.visitLabel(var5);
         var1.visitVarInsn(25, 0);
         var1.visitMethodInsn(182, net.bytebuddy.jar.asm.Type.getInternalName(this.sourceTypePath), "toString", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(String.class)), false);
         var1.visitMethodInsn(184, net.bytebuddy.jar.asm.Type.getInternalName(this.targetTypePath), "fromString", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(this.targetTypePath), net.bytebuddy.jar.asm.Type.getType(String.class)), false);
         var1.visitLabel(var4);
         var2.getFrameGeneration().same1(var1, TypeDescription.ForLoadedType.of(this.targetTypePath), var3.getParameters().asTypeList());
         var1.visitInsn(176);
         return new ByteCodeAppender.Size(1, 2);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            Class var2 = this.sourceTypePath;
            TypePathTranslator var3 = (TypePathTranslator)var1;
            if (!var2.equals(var3.sourceTypePath)) {
               return false;
            } else {
               return this.targetTypePath.equals(var3.targetTypePath);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.sourceTypePath.hashCode()) * 31 + this.targetTypePath.hashCode();
      }
   }
}
