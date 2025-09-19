package net.bytebuddy.implementation.bytecode;

import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum Removal implements StackManipulation {
   private static final Removal[] $VALUES;
   DOUBLE,
   SINGLE,
   ZERO;

   private final int opcode;
   private final StackManipulation.Size size;

   static {
      Removal var2 = new Removal("ZERO", 0, StackSize.ZERO, 0) {
         public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
            return StackManipulation.Size.ZERO;
         }
      };
      ZERO = var2;
      Removal var1 = new Removal("SINGLE", 1, StackSize.SINGLE, 87);
      SINGLE = var1;
      Removal var0 = new Removal("DOUBLE", 2, StackSize.DOUBLE, 88);
      DOUBLE = var0;
      $VALUES = new Removal[]{var2, var1, var0};
   }

   private Removal(StackSize var3, int var4) {
      this.size = var3.toDecreasingSize();
      this.opcode = var4;
   }

   // $FF: synthetic method
   Removal(StackSize var3, int var4, Object var5) {
      this(var3, var4);
   }

   public static StackManipulation of(TypeDefinition var0) {
      int var1 = null.$SwitchMap$net$bytebuddy$implementation$bytecode$StackSize[var0.getStackSize().ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 == 3) {
               return ZERO;
            } else {
               throw new AssertionError();
            }
         } else {
            return DOUBLE;
         }
      } else {
         return SINGLE;
      }
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      var1.visitInsn(this.opcode);
      return this.size;
   }

   public boolean isValid() {
      return true;
   }
}
