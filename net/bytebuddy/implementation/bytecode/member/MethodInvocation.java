package net.bytebuddy.implementation.bytecode.member;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import net.bytebuddy.implementation.bytecode.constant.JavaConstantValue;
import net.bytebuddy.jar.asm.Handle;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.JavaConstant;
import net.bytebuddy.utility.JavaType;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum MethodInvocation {
   private static final MethodInvocation[] $VALUES;
   INTERFACE,
   INTERFACE_PRIVATE,
   SPECIAL,
   SPECIAL_CONSTRUCTOR,
   STATIC,
   VIRTUAL,
   VIRTUAL_PRIVATE;

   private final int handle;
   private final int legacyHandle;
   private final int legacyOpcode;
   private final int opcode;

   static {
      MethodInvocation var4 = new MethodInvocation("VIRTUAL", 0, 182, 5, 182, 5);
      VIRTUAL = var4;
      MethodInvocation var1 = new MethodInvocation("INTERFACE", 1, 185, 9, 185, 9);
      INTERFACE = var1;
      MethodInvocation var2 = new MethodInvocation("STATIC", 2, 184, 6, 184, 6);
      STATIC = var2;
      MethodInvocation var6 = new MethodInvocation("SPECIAL", 3, 183, 7, 183, 7);
      SPECIAL = var6;
      MethodInvocation var5 = new MethodInvocation("SPECIAL_CONSTRUCTOR", 4, 183, 8, 183, 8);
      SPECIAL_CONSTRUCTOR = var5;
      MethodInvocation var3 = new MethodInvocation("VIRTUAL_PRIVATE", 5, 182, 5, 183, 7);
      VIRTUAL_PRIVATE = var3;
      MethodInvocation var0 = new MethodInvocation("INTERFACE_PRIVATE", 6, 185, 9, 183, 7);
      INTERFACE_PRIVATE = var0;
      $VALUES = new MethodInvocation[]{var4, var1, var2, var6, var5, var3, var0};
   }

   private MethodInvocation(int var3, int var4, int var5, int var6) {
      this.opcode = var3;
      this.handle = var4;
      this.legacyOpcode = var5;
      this.legacyHandle = var6;
   }

   public static WithImplicitInvocationTargetType invoke(MethodDescription.InDefinedShape var0) {
      if (var0.isTypeInitializer()) {
         return MethodInvocation.IllegalInvocation.INSTANCE;
      } else {
         MethodInvocation var1;
         if (var0.isStatic()) {
            var1 = STATIC;
            return var1.new Invocation(var1, var0);
         } else if (var0.isConstructor()) {
            var1 = SPECIAL_CONSTRUCTOR;
            return var1.new Invocation(var1, var0);
         } else if (var0.isPrivate()) {
            if (var0.getDeclaringType().isInterface()) {
               var1 = INTERFACE_PRIVATE;
            } else {
               var1 = VIRTUAL_PRIVATE;
            }

            return var1.new Invocation(var1, var0);
         } else if (var0.getDeclaringType().isInterface()) {
            var1 = INTERFACE;
            return var1.new Invocation(var1, var0);
         } else {
            var1 = VIRTUAL;
            return var1.new Invocation(var1, var0);
         }
      }
   }

   public static WithImplicitInvocationTargetType invoke(MethodDescription var0) {
      MethodDescription.InDefinedShape var1 = (MethodDescription.InDefinedShape)var0.asDefined();
      WithImplicitInvocationTargetType var2;
      if (var1.getReturnType().asErasure().equals(var0.getReturnType().asErasure())) {
         var2 = invoke(var1);
      } else {
         var2 = MethodInvocation.OfGenericMethod.of(var0, invoke(var1));
      }

      return var2;
   }

   public static StackManipulation lookup() {
      return invoke((MethodDescription.InDefinedShape)(new MethodDescription.Latent(JavaType.METHOD_HANDLES.getTypeStub(), new MethodDescription.Token("lookup", 9, JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().asGenericType()))));
   }

   @HashCodeAndEqualsPlugin.Enhance(
      includeSyntheticFields = true
   )
   protected class DynamicInvocation extends StackManipulation.AbstractBase {
      private final List<? extends JavaConstant> arguments;
      private final MethodDescription.InDefinedShape bootstrapMethod;
      private final String methodName;
      private final List<? extends TypeDescription> parameterTypes;
      private final TypeDescription returnType;
      final MethodInvocation this$0;

      public DynamicInvocation(MethodInvocation var1, String var2, TypeDescription var3, List var4, MethodDescription.InDefinedShape var5, List var6) {
         this.this$0 = var1;
         this.methodName = var2;
         this.returnType = var3;
         this.parameterTypes = var4;
         this.bootstrapMethod = var5;
         this.arguments = var6;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         StringBuilder var4 = new StringBuilder("(");
         Iterator var5 = this.parameterTypes.iterator();

         while(var5.hasNext()) {
            var4.append(((TypeDescription)var5.next()).getDescriptor());
         }

         var4.append(')');
         var4.append(this.returnType.getDescriptor());
         String var8 = var4.toString();
         Object[] var7 = new Object[this.arguments.size()];
         Iterator var6 = this.arguments.iterator();

         int var3;
         for(var3 = 0; var6.hasNext(); ++var3) {
            var7[var3] = ((JavaConstant)var6.next()).accept(JavaConstantValue.Visitor.INSTANCE);
         }

         String var9 = this.methodName;
         if (this.this$0.handle != this.this$0.legacyHandle && !var2.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V11)) {
            var3 = this.this$0.legacyHandle;
         } else {
            var3 = this.this$0.handle;
         }

         var1.visitInvokeDynamicInsn(var9, var8, new Handle(var3, this.bootstrapMethod.getDeclaringType().getInternalName(), this.bootstrapMethod.getInternalName(), this.bootstrapMethod.getDescriptor(), this.bootstrapMethod.getDeclaringType().isInterface()), var7);
         var3 = this.returnType.getStackSize().getSize() - StackSize.of((Collection)this.parameterTypes);
         return new StackManipulation.Size(var3, Math.max(var3, 0));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            MethodInvocation var2 = this.this$0;
            DynamicInvocation var3 = (DynamicInvocation)var1;
            if (!var2.equals(var3.this$0)) {
               return false;
            } else if (!this.methodName.equals(var3.methodName)) {
               return false;
            } else if (!this.returnType.equals(var3.returnType)) {
               return false;
            } else if (!this.parameterTypes.equals(var3.parameterTypes)) {
               return false;
            } else if (!this.bootstrapMethod.equals(var3.bootstrapMethod)) {
               return false;
            } else {
               return this.arguments.equals(var3.arguments);
            }
         }
      }

      public int hashCode() {
         return (((((this.getClass().hashCode() * 31 + this.methodName.hashCode()) * 31 + this.returnType.hashCode()) * 31 + this.parameterTypes.hashCode()) * 31 + this.bootstrapMethod.hashCode()) * 31 + this.arguments.hashCode()) * 31 + this.this$0.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class HandleInvocation extends StackManipulation.AbstractBase {
      private static final String METHOD_HANDLE = "java/lang/invoke/MethodHandle";
      private final MethodDescription.InDefinedShape methodDescription;
      private final HandleType type;

      protected HandleInvocation(MethodDescription.InDefinedShape var1, HandleType var2) {
         this.methodDescription = var1;
         this.type = var2;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         String var4 = this.type.getMethodName();
         String var5;
         if (!this.methodDescription.isStatic() && !this.methodDescription.isConstructor()) {
            StringBuilder var6 = new StringBuilder();
            var6.append("(");
            var6.append(this.methodDescription.getDeclaringType().getDescriptor());
            var6.append(this.methodDescription.getDescriptor().substring(1));
            var5 = var6.toString();
         } else {
            var5 = this.methodDescription.getDescriptor();
         }

         var1.visitMethodInsn(182, "java/lang/invoke/MethodHandle", var4, var5, false);
         int var3 = this.methodDescription.getStackSize();
         var3 = this.methodDescription.getReturnType().getStackSize().getSize() - (var3 + 1);
         return new StackManipulation.Size(var3, Math.max(0, var3));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            HandleType var2 = this.type;
            HandleInvocation var3 = (HandleInvocation)var1;
            if (!var2.equals(var3.type)) {
               return false;
            } else {
               return this.methodDescription.equals(var3.methodDescription);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.type.hashCode();
      }
   }

   public static enum HandleType {
      private static final HandleType[] $VALUES;
      EXACT,
      REGULAR;

      private final String methodName;

      static {
         HandleType var0 = new HandleType("EXACT", 0, "invokeExact");
         EXACT = var0;
         HandleType var1 = new HandleType("REGULAR", 1, "invoke");
         REGULAR = var1;
         $VALUES = new HandleType[]{var0, var1};
      }

      private HandleType(String var3) {
         this.methodName = var3;
      }

      protected String getMethodName() {
         return this.methodName;
      }
   }

   protected static enum IllegalInvocation implements WithImplicitInvocationTargetType {
      private static final IllegalInvocation[] $VALUES;
      INSTANCE;

      static {
         IllegalInvocation var0 = new IllegalInvocation("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new IllegalInvocation[]{var0};
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         return StackManipulation.Illegal.INSTANCE.apply(var1, var2);
      }

      public StackManipulation dynamic(String var1, TypeDescription var2, List<? extends TypeDescription> var3, List<? extends JavaConstant> var4) {
         return StackManipulation.Illegal.INSTANCE;
      }

      public boolean isValid() {
         return false;
      }

      public StackManipulation onHandle(HandleType var1) {
         return StackManipulation.Illegal.INSTANCE;
      }

      public StackManipulation special(TypeDescription var1) {
         return StackManipulation.Illegal.INSTANCE;
      }

      public StackManipulation virtual(TypeDescription var1) {
         return StackManipulation.Illegal.INSTANCE;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance(
      includeSyntheticFields = true
   )
   protected class Invocation extends StackManipulation.AbstractBase implements WithImplicitInvocationTargetType {
      private final MethodDescription.InDefinedShape methodDescription;
      final MethodInvocation this$0;
      private final TypeDescription typeDescription;

      protected Invocation(MethodInvocation var1, MethodDescription.InDefinedShape var2) {
         this(var1, var2, var2.getDeclaringType());
      }

      protected Invocation(MethodInvocation var1, MethodDescription.InDefinedShape var2, TypeDescription var3) {
         this.this$0 = var1;
         this.typeDescription = var3;
         this.methodDescription = var2;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         int var3;
         if (this.this$0.opcode != this.this$0.legacyOpcode && !var2.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V11)) {
            var3 = this.this$0.legacyOpcode;
         } else {
            var3 = this.this$0.opcode;
         }

         var1.visitMethodInsn(var3, this.typeDescription.getInternalName(), this.methodDescription.getInternalName(), this.methodDescription.getDescriptor(), this.typeDescription.isInterface());
         var3 = this.methodDescription.getStackSize();
         var3 = this.methodDescription.getReturnType().getStackSize().getSize() - var3;
         return new StackManipulation.Size(var3, Math.max(0, var3));
      }

      public StackManipulation dynamic(String var1, TypeDescription var2, List<? extends TypeDescription> var3, List<? extends JavaConstant> var4) {
         Object var5;
         if (this.methodDescription.isInvokeBootstrap(TypeList.Explicit.of(var4))) {
            var5 = this.this$0.new DynamicInvocation(this.this$0, var1, var2, new TypeList.Explicit(var3), (MethodDescription.InDefinedShape)this.methodDescription.asDefined(), var4);
         } else {
            var5 = StackManipulation.Illegal.INSTANCE;
         }

         return (StackManipulation)var5;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            MethodInvocation var2 = this.this$0;
            Invocation var3 = (Invocation)var1;
            if (!var2.equals(var3.this$0)) {
               return false;
            } else if (!this.typeDescription.equals(var3.typeDescription)) {
               return false;
            } else {
               return this.methodDescription.equals(var3.methodDescription);
            }
         }
      }

      public int hashCode() {
         return ((this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + this.this$0.hashCode();
      }

      public StackManipulation onHandle(HandleType var1) {
         return new HandleInvocation(this.methodDescription, var1);
      }

      public StackManipulation special(TypeDescription var1) {
         Object var3;
         if (this.methodDescription.isSpecializableFor(var1)) {
            MethodInvocation var2 = MethodInvocation.SPECIAL;
            var3 = var2.new Invocation(var2, this.methodDescription, var1);
         } else {
            var3 = StackManipulation.Illegal.INSTANCE;
         }

         return (StackManipulation)var3;
      }

      public StackManipulation virtual(TypeDescription var1) {
         if (!this.methodDescription.isConstructor() && !this.methodDescription.isStatic()) {
            if (this.methodDescription.isPrivate()) {
               Object var4;
               if (this.methodDescription.getDeclaringType().equals(var1)) {
                  var4 = this;
               } else {
                  var4 = StackManipulation.Illegal.INSTANCE;
               }

               return (StackManipulation)var4;
            } else {
               MethodInvocation var2;
               if (var1.isInterface()) {
                  Invocation var3;
                  if (this.methodDescription.getDeclaringType().represents(Object.class)) {
                     var3 = this;
                  } else {
                     var2 = MethodInvocation.INTERFACE;
                     var3 = var2.new Invocation(var2, this.methodDescription, var1);
                  }

                  return var3;
               } else {
                  var2 = MethodInvocation.VIRTUAL;
                  return var2.new Invocation(var2, this.methodDescription, var1);
               }
            }
         } else {
            return StackManipulation.Illegal.INSTANCE;
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class OfGenericMethod implements WithImplicitInvocationTargetType {
      private final WithImplicitInvocationTargetType invocation;
      private final TypeDescription targetType;

      protected OfGenericMethod(TypeDescription var1, WithImplicitInvocationTargetType var2) {
         this.targetType = var1;
         this.invocation = var2;
      }

      protected static WithImplicitInvocationTargetType of(MethodDescription var0, WithImplicitInvocationTargetType var1) {
         return new OfGenericMethod(var0.getReturnType().asErasure(), var1);
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         return (new StackManipulation.Compound(new StackManipulation[]{this.invocation, TypeCasting.to(this.targetType)})).apply(var1, var2);
      }

      public StackManipulation dynamic(String var1, TypeDescription var2, List<? extends TypeDescription> var3, List<? extends JavaConstant> var4) {
         return this.invocation.dynamic(var1, var2, var3, var4);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            TypeDescription var2 = this.targetType;
            OfGenericMethod var3 = (OfGenericMethod)var1;
            if (!var2.equals(var3.targetType)) {
               return false;
            } else {
               return this.invocation.equals(var3.invocation);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.invocation.hashCode();
      }

      public boolean isValid() {
         return this.invocation.isValid();
      }

      public StackManipulation onHandle(HandleType var1) {
         return new StackManipulation.Compound(new StackManipulation[]{this.invocation.onHandle(var1), TypeCasting.to(this.targetType)});
      }

      public StackManipulation special(TypeDescription var1) {
         return new StackManipulation.Compound(new StackManipulation[]{this.invocation.special(var1), TypeCasting.to(this.targetType)});
      }

      public StackManipulation virtual(TypeDescription var1) {
         return new StackManipulation.Compound(new StackManipulation[]{this.invocation.virtual(var1), TypeCasting.to(this.targetType)});
      }
   }

   public interface WithImplicitInvocationTargetType extends StackManipulation {
      StackManipulation dynamic(String var1, TypeDescription var2, List<? extends TypeDescription> var3, List<? extends JavaConstant> var4);

      StackManipulation onHandle(HandleType var1);

      StackManipulation special(TypeDescription var1);

      StackManipulation virtual(TypeDescription var1);
   }
}
