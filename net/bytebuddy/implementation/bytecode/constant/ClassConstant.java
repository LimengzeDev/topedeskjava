package net.bytebuddy.implementation.bytecode.constant;

import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum ClassConstant implements StackManipulation {
   private static final ClassConstant[] $VALUES;
   BOOLEAN,
   BYTE,
   CHARACTER;

   private static final String CLASS_TYPE_INTERNAL_NAME = "Ljava/lang/Class;";
   DOUBLE,
   FLOAT,
   INTEGER,
   LONG;

   private static final String PRIMITIVE_TYPE_FIELD = "TYPE";
   SHORT;

   private static final StackManipulation.Size SIZE;
   VOID;

   private final String fieldOwnerInternalName;

   static {
      ClassConstant var8 = new ClassConstant("VOID", 0, Void.class);
      VOID = var8;
      ClassConstant var1 = new ClassConstant("BOOLEAN", 1, Boolean.class);
      BOOLEAN = var1;
      ClassConstant var6 = new ClassConstant("BYTE", 2, Byte.class);
      BYTE = var6;
      ClassConstant var3 = new ClassConstant("SHORT", 3, Short.class);
      SHORT = var3;
      ClassConstant var0 = new ClassConstant("CHARACTER", 4, Character.class);
      CHARACTER = var0;
      ClassConstant var4 = new ClassConstant("INTEGER", 5, Integer.class);
      INTEGER = var4;
      ClassConstant var5 = new ClassConstant("LONG", 6, Long.class);
      LONG = var5;
      ClassConstant var7 = new ClassConstant("FLOAT", 7, Float.class);
      FLOAT = var7;
      ClassConstant var2 = new ClassConstant("DOUBLE", 8, Double.class);
      DOUBLE = var2;
      $VALUES = new ClassConstant[]{var8, var1, var6, var3, var0, var4, var5, var7, var2};
      SIZE = StackSize.SINGLE.toIncreasingSize();
   }

   private ClassConstant(Class var3) {
      this.fieldOwnerInternalName = Type.getInternalName(var3);
   }

   public static StackManipulation of(TypeDescription var0) {
      if (!var0.isPrimitive()) {
         return new ForReferenceType(var0);
      } else if (var0.represents(Boolean.TYPE)) {
         return BOOLEAN;
      } else if (var0.represents(Byte.TYPE)) {
         return BYTE;
      } else if (var0.represents(Short.TYPE)) {
         return SHORT;
      } else if (var0.represents(Character.TYPE)) {
         return CHARACTER;
      } else if (var0.represents(Integer.TYPE)) {
         return INTEGER;
      } else if (var0.represents(Long.TYPE)) {
         return LONG;
      } else if (var0.represents(Float.TYPE)) {
         return FLOAT;
      } else {
         return var0.represents(Double.TYPE) ? DOUBLE : VOID;
      }
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      var1.visitFieldInsn(178, this.fieldOwnerInternalName, "TYPE", "Ljava/lang/Class;");
      return SIZE;
   }

   public boolean isValid() {
      return true;
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ForReferenceType implements StackManipulation {
      private final TypeDescription typeDescription;

      protected ForReferenceType(TypeDescription var1) {
         this.typeDescription = var1;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         if (var2.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V5) && this.typeDescription.isVisibleTo(var2.getInstrumentedType())) {
            var1.visitLdcInsn(Type.getType(this.typeDescription.getDescriptor()));
         } else {
            var1.visitLdcInsn(this.typeDescription.getName());
            var1.visitMethodInsn(184, "java/lang/Class", "forName", "(Ljava/lang/String;)Ljava/lang/Class;", false);
         }

         return ClassConstant.SIZE;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.typeDescription.equals(((ForReferenceType)var1).typeDescription);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
      }

      public boolean isValid() {
         return true;
      }
   }
}
