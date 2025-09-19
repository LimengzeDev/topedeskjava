package net.bytebuddy.implementation.bytecode.constant;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class TextConstant extends StackManipulation.AbstractBase {
   private final String text;

   public TextConstant(String var1) {
      this.text = var1;
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      var1.visitLdcInsn(this.text);
      return StackSize.SINGLE.toIncreasingSize();
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.text.equals(((TextConstant)var1).text);
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.text.hashCode();
   }
}
