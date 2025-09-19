package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public final class JavaForKotlinOverridePropertyDescriptor extends JavaPropertyDescriptor {
   private final SimpleFunctionDescriptor getterMethod;
   private final PropertyDescriptor overriddenProperty;
   private final SimpleFunctionDescriptor setterMethod;

   public JavaForKotlinOverridePropertyDescriptor(ClassDescriptor var1, SimpleFunctionDescriptor var2, SimpleFunctionDescriptor var3, PropertyDescriptor var4) {
      Intrinsics.checkNotNullParameter(var1, "ownerDescriptor");
      Intrinsics.checkNotNullParameter(var2, "getterMethod");
      Intrinsics.checkNotNullParameter(var4, "overriddenProperty");
      DeclarationDescriptor var8 = (DeclarationDescriptor)var1;
      Annotations var7 = Annotations.Companion.getEMPTY();
      Modality var6 = var2.getModality();
      DescriptorVisibility var9 = var2.getVisibility();
      boolean var5;
      if (var3 != null) {
         var5 = true;
      } else {
         var5 = false;
      }

      super(var8, var7, var6, var9, var5, var4.getName(), var2.getSource(), (PropertyDescriptor)null, CallableMemberDescriptor.Kind.DECLARATION, false, (Pair)null);
      this.getterMethod = var2;
      this.setterMethod = var3;
      this.overriddenProperty = var4;
   }
}
