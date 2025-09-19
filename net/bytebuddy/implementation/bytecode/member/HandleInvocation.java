package net.bytebuddy.implementation.bytecode.member;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.JavaConstant;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class HandleInvocation extends StackManipulation.AbstractBase {
   private static final String INVOKE_EXACT = "invokeExact";
   private static final String METHOD_HANDLE_NAME = "java/lang/invoke/MethodHandle";
   private final JavaConstant.MethodType methodType;

   public HandleInvocation(JavaConstant.MethodType var1) {
      this.methodType = var1;
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      var1.visitMethodInsn(182, "java/lang/invoke/MethodHandle", "invokeExact", this.methodType.getDescriptor(), false);
      int var3 = this.methodType.getReturnType().getStackSize().getSize() - this.methodType.getParameterTypes().getStackSize();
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
         return this.methodType.equals(((HandleInvocation)var1).methodType);
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.methodType.hashCode();
   }
}
