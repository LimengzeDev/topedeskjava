package net.bytebuddy.utility.visitor;

import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.OpenedClassReader;

public class LocalVariableAwareMethodVisitor extends MethodVisitor {
   private int freeOffset;

   public LocalVariableAwareMethodVisitor(MethodVisitor var1, MethodDescription var2) {
      super(OpenedClassReader.ASM_API, var1);
      this.freeOffset = var2.getStackSize();
   }

   public int getFreeOffset() {
      return this.freeOffset;
   }

   public void visitVarInsn(int var1, int var2) {
      switch (var1) {
         case 54:
         case 56:
         case 58:
            this.freeOffset = Math.max(this.freeOffset, var2 + 1);
            break;
         case 55:
         case 57:
            this.freeOffset = Math.max(this.freeOffset, var2 + 2);
      }

      super.visitVarInsn(var1, var2);
   }
}
