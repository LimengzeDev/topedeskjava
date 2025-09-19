package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public abstract class VariableDescriptorWithInitializerImpl extends VariableDescriptorImpl {
   static final boolean $assertionsDisabled = false;
   protected NullableLazyValue<ConstantValue<?>> compileTimeInitializer;
   protected Function0<NullableLazyValue<ConstantValue<?>>> compileTimeInitializerFactory;
   private final boolean isVar;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      Object[] var1 = new Object[3];
      if (var0 != 1) {
         if (var0 != 2) {
            if (var0 != 3) {
               if (var0 != 4 && var0 != 5) {
                  var1[0] = "containingDeclaration";
               } else {
                  var1[0] = "compileTimeInitializerFactory";
               }
            } else {
               var1[0] = "source";
            }
         } else {
            var1[0] = "name";
         }
      } else {
         var1[0] = "annotations";
      }

      var1[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
      if (var0 != 4) {
         if (var0 != 5) {
            var1[2] = "<init>";
         } else {
            var1[2] = "setCompileTimeInitializer";
         }
      } else {
         var1[2] = "setCompileTimeInitializerFactory";
      }

      throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
   }

   public VariableDescriptorWithInitializerImpl(DeclarationDescriptor var1, Annotations var2, Name var3, KotlinType var4, boolean var5, SourceElement var6) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var6 == null) {
         $$$reportNull$$$0(3);
      }

      super(var1, var2, var3, var4, var6);
      this.isVar = var5;
   }

   public ConstantValue<?> getCompileTimeInitializer() {
      NullableLazyValue var1 = this.compileTimeInitializer;
      return var1 != null ? (ConstantValue)var1.invoke() : null;
   }

   public boolean isVar() {
      return this.isVar;
   }

   public void setCompileTimeInitializer(NullableLazyValue<ConstantValue<?>> var1, Function0<NullableLazyValue<ConstantValue<?>>> var2) {
      if (var2 == null) {
         $$$reportNull$$$0(5);
      }

      this.compileTimeInitializerFactory = var2;
      if (var1 == null) {
         var1 = (NullableLazyValue)var2.invoke();
      }

      this.compileTimeInitializer = var1;
   }

   public void setCompileTimeInitializerFactory(Function0<NullableLazyValue<ConstantValue<?>>> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      this.setCompileTimeInitializer((NullableLazyValue)null, var1);
   }
}
