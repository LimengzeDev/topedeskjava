package net.bytebuddy.implementation.bytecode;

import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum ShiftRight implements StackManipulation {
   private static final ShiftRight[] $VALUES;
   INTEGER,
   LONG;

   private final int opcode;
   private final StackSize stackSize;
   private final StackManipulation unsigned;

   static {
      ShiftRight var0 = new ShiftRight("INTEGER", 0, 122, StackSize.SINGLE, ShiftRight.Unsigned.INTEGER);
      INTEGER = var0;
      ShiftRight var1 = new ShiftRight("LONG", 1, 123, StackSize.DOUBLE, ShiftRight.Unsigned.LONG);
      LONG = var1;
      $VALUES = new ShiftRight[]{var0, var1};
   }

   private ShiftRight(int var3, StackSize var4, StackManipulation var5) {
      this.opcode = var3;
      this.stackSize = var4;
      this.unsigned = var5;
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      var1.visitInsn(this.opcode);
      return this.stackSize.toDecreasingSize();
   }

   public boolean isValid() {
      return true;
   }

   public StackManipulation toUnsigned() {
      return this.unsigned;
   }

   protected static enum Unsigned implements StackManipulation {
      private static final Unsigned[] $VALUES;
      INTEGER,
      LONG;

      private final int opcode;
      private final StackSize stackSize;

      static {
         Unsigned var1 = new Unsigned("INTEGER", 0, 124, StackSize.SINGLE);
         INTEGER = var1;
         Unsigned var0 = new Unsigned("LONG", 1, 125, StackSize.DOUBLE);
         LONG = var0;
         $VALUES = new Unsigned[]{var1, var0};
      }

      private Unsigned(int var3, StackSize var4) {
         this.opcode = var3;
         this.stackSize = var4;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         var1.visitInsn(this.opcode);
         return this.stackSize.toDecreasingSize();
      }

      public boolean isValid() {
         return true;
      }
   }
}
