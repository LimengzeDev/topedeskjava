package net.bytebuddy.implementation.bytecode.constant;

import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum DefaultValue implements StackManipulation {
   private static final DefaultValue[] $VALUES;
   DOUBLE,
   FLOAT,
   INTEGER,
   LONG,
   REFERENCE,
   VOID;

   private final StackManipulation stackManipulation;

   static {
      DefaultValue var0 = new DefaultValue("INTEGER", 0, IntegerConstant.ZERO);
      INTEGER = var0;
      DefaultValue var2 = new DefaultValue("LONG", 1, LongConstant.ZERO);
      LONG = var2;
      DefaultValue var3 = new DefaultValue("FLOAT", 2, FloatConstant.ZERO);
      FLOAT = var3;
      DefaultValue var5 = new DefaultValue("DOUBLE", 3, DoubleConstant.ZERO);
      DOUBLE = var5;
      DefaultValue var4 = new DefaultValue("VOID", 4, StackManipulation.Trivial.INSTANCE);
      VOID = var4;
      DefaultValue var1 = new DefaultValue("REFERENCE", 5, NullConstant.INSTANCE);
      REFERENCE = var1;
      $VALUES = new DefaultValue[]{var0, var2, var3, var5, var4, var1};
   }

   private DefaultValue(StackManipulation var3) {
      this.stackManipulation = var3;
   }

   public static StackManipulation of(TypeDefinition var0) {
      if (var0.isPrimitive()) {
         if (var0.represents(Long.TYPE)) {
            return LONG;
         } else if (var0.represents(Double.TYPE)) {
            return DOUBLE;
         } else if (var0.represents(Float.TYPE)) {
            return FLOAT;
         } else {
            return var0.represents(Void.TYPE) ? VOID : INTEGER;
         }
      } else {
         return REFERENCE;
      }
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      return this.stackManipulation.apply(var1, var2);
   }

   public boolean isValid() {
      return this.stackManipulation.isValid();
   }
}
