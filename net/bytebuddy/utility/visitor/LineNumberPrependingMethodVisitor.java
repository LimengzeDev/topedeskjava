package net.bytebuddy.utility.visitor;

import net.bytebuddy.jar.asm.Label;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.OpenedClassReader;

public class LineNumberPrependingMethodVisitor extends ExceptionTableSensitiveMethodVisitor {
   private boolean prependLineNumber = true;
   private final Label startOfMethod = new Label();

   public LineNumberPrependingMethodVisitor(MethodVisitor var1) {
      super(OpenedClassReader.ASM_API, var1);
   }

   protected void onAfterExceptionTable() {
      super.visitLabel(this.startOfMethod);
   }

   public void visitLineNumber(int var1, Label var2) {
      if (this.prependLineNumber) {
         var2 = this.startOfMethod;
         this.prependLineNumber = false;
      }

      super.visitLineNumber(var1, var2);
   }
}
