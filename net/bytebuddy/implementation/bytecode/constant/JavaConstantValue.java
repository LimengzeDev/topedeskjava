package net.bytebuddy.implementation.bytecode.constant;

import java.util.Iterator;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.jar.asm.ConstantDynamic;
import net.bytebuddy.jar.asm.Handle;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.utility.JavaConstant;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class JavaConstantValue extends StackManipulation.AbstractBase {
   private final JavaConstant constant;

   public JavaConstantValue(JavaConstant var1) {
      this.constant = var1;
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      var1.visitLdcInsn(this.constant.accept(JavaConstantValue.Visitor.INSTANCE));
      return this.constant.getTypeDescription().getStackSize().toIncreasingSize();
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.constant.equals(((JavaConstantValue)var1).constant);
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.constant.hashCode();
   }

   public static enum Visitor implements JavaConstant.Visitor<Object> {
      private static final Visitor[] $VALUES;
      INSTANCE;

      static {
         Visitor var0 = new Visitor("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Visitor[]{var0};
      }

      public ConstantDynamic onDynamic(JavaConstant.Dynamic var1) {
         int var3 = var1.getArguments().size();
         Object[] var4 = new Object[var3];

         for(int var2 = 0; var2 < var3; ++var2) {
            var4[var2] = ((JavaConstant)var1.getArguments().get(var2)).accept(this);
         }

         return new ConstantDynamic(var1.getName(), var1.getTypeDescription().getDescriptor(), this.onMethodHandle(var1.getBootstrap()), var4);
      }

      public Handle onMethodHandle(JavaConstant.MethodHandle var1) {
         return new Handle(var1.getHandleType().getIdentifier(), var1.getOwnerType().getInternalName(), var1.getName(), var1.getDescriptor(), var1.getOwnerType().isInterface());
      }

      public Type onMethodType(JavaConstant.MethodType var1) {
         StringBuilder var3 = new StringBuilder();
         var3.append('(');
         Iterator var2 = var1.getParameterTypes().iterator();

         while(var2.hasNext()) {
            var3.append(((TypeDescription)var2.next()).getDescriptor());
         }

         var3.append(')');
         var3.append(var1.getReturnType().getDescriptor());
         return Type.getMethodType(var3.toString());
      }

      public Type onType(JavaConstant.Simple<TypeDescription> var1) {
         return Type.getType(((TypeDescription)var1.getValue()).getDescriptor());
      }

      public Object onValue(JavaConstant.Simple<?> var1) {
         return var1.getValue();
      }
   }
}
