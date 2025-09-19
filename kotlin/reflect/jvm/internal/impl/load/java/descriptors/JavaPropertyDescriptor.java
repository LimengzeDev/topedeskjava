package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstUtil;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class JavaPropertyDescriptor extends PropertyDescriptorImpl implements JavaCallableMemberDescriptor {
   private KotlinType inType;
   private final boolean isStaticFinal;
   private final Pair<CallableDescriptor.UserDataKey<?>, ?> singleUserData;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 21) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 21) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 8:
            var3[0] = "annotations";
            break;
         case 2:
         case 9:
            var3[0] = "modality";
            break;
         case 3:
         case 10:
            var3[0] = "visibility";
            break;
         case 4:
         case 11:
            var3[0] = "name";
            break;
         case 5:
         case 12:
         case 18:
            var3[0] = "source";
            break;
         case 6:
         case 16:
            var3[0] = "kind";
            break;
         case 7:
         default:
            var3[0] = "containingDeclaration";
            break;
         case 13:
            var3[0] = "newOwner";
            break;
         case 14:
            var3[0] = "newModality";
            break;
         case 15:
            var3[0] = "newVisibility";
            break;
         case 17:
            var3[0] = "newName";
            break;
         case 19:
            var3[0] = "enhancedValueParameterTypes";
            break;
         case 20:
            var3[0] = "enhancedReturnType";
            break;
         case 21:
            var3[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
            break;
         case 22:
            var3[0] = "inType";
      }

      if (var0 != 21) {
         var3[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
      } else {
         var3[1] = "enhance";
      }

      switch (var0) {
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
            var3[2] = "create";
            break;
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
            var3[2] = "createSubstitutedCopy";
            break;
         case 19:
         case 20:
            var3[2] = "enhance";
         case 21:
            break;
         case 22:
            var3[2] = "setInType";
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 21) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   protected JavaPropertyDescriptor(DeclarationDescriptor var1, Annotations var2, Modality var3, DescriptorVisibility var4, boolean var5, Name var6, SourceElement var7, PropertyDescriptor var8, CallableMemberDescriptor.Kind var9, boolean var10, Pair<CallableDescriptor.UserDataKey<?>, ?> var11) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var4 == null) {
         $$$reportNull$$$0(3);
      }

      if (var6 == null) {
         $$$reportNull$$$0(4);
      }

      if (var7 == null) {
         $$$reportNull$$$0(5);
      }

      if (var9 == null) {
         $$$reportNull$$$0(6);
      }

      super(var1, var8, var2, var3, var4, var5, var6, var9, var7, false, false, false, false, false, false);
      this.inType = null;
      this.isStaticFinal = var10;
      this.singleUserData = var11;
   }

   public static JavaPropertyDescriptor create(DeclarationDescriptor var0, Annotations var1, Modality var2, DescriptorVisibility var3, boolean var4, Name var5, SourceElement var6, boolean var7) {
      if (var0 == null) {
         $$$reportNull$$$0(7);
      }

      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      if (var2 == null) {
         $$$reportNull$$$0(9);
      }

      if (var3 == null) {
         $$$reportNull$$$0(10);
      }

      if (var5 == null) {
         $$$reportNull$$$0(11);
      }

      if (var6 == null) {
         $$$reportNull$$$0(12);
      }

      return new JavaPropertyDescriptor(var0, var1, var2, var3, var4, var5, var6, (PropertyDescriptor)null, CallableMemberDescriptor.Kind.DECLARATION, var7, (Pair)null);
   }

   protected PropertyDescriptorImpl createSubstitutedCopy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, PropertyDescriptor var4, CallableMemberDescriptor.Kind var5, Name var6, SourceElement var7) {
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      if (var2 == null) {
         $$$reportNull$$$0(14);
      }

      if (var3 == null) {
         $$$reportNull$$$0(15);
      }

      if (var5 == null) {
         $$$reportNull$$$0(16);
      }

      if (var6 == null) {
         $$$reportNull$$$0(17);
      }

      if (var7 == null) {
         $$$reportNull$$$0(18);
      }

      return new JavaPropertyDescriptor(var1, this.getAnnotations(), var2, var3, this.isVar(), var6, var7, var4, var5, this.isStaticFinal, this.singleUserData);
   }

   public JavaCallableMemberDescriptor enhance(KotlinType var1, List<KotlinType> var2, KotlinType var3, Pair<CallableDescriptor.UserDataKey<?>, ?> var4) {
      if (var2 == null) {
         $$$reportNull$$$0(19);
      }

      if (var3 == null) {
         $$$reportNull$$$0(20);
      }

      PropertyDescriptor var15;
      if (this.getOriginal() == this) {
         var15 = null;
      } else {
         var15 = this.getOriginal();
      }

      JavaPropertyDescriptor var8 = new JavaPropertyDescriptor(this.getContainingDeclaration(), this.getAnnotations(), this.getModality(), this.getVisibility(), this.isVar(), this.getName(), this.getSource(), var15, this.getKind(), this.isStaticFinal, var4);
      PropertyGetterDescriptorImpl var9 = this.getGetter();
      boolean var5;
      boolean var6;
      boolean var7;
      Annotations var11;
      Modality var12;
      PropertyGetterDescriptorImpl var19;
      if (var9 != null) {
         var11 = var9.getAnnotations();
         var12 = var9.getModality();
         DescriptorVisibility var13 = var9.getVisibility();
         var7 = var9.isDefault();
         var6 = var9.isExternal();
         var5 = var9.isInline();
         CallableMemberDescriptor.Kind var10 = this.getKind();
         PropertyGetterDescriptor var17;
         if (var15 == null) {
            var17 = null;
         } else {
            var17 = var15.getGetter();
         }

         var19 = new PropertyGetterDescriptorImpl(var8, var11, var12, var13, var7, var6, var5, var10, var17, var9.getSource());
         var19.setInitialSignatureDescriptor(var9.getInitialSignatureDescriptor());
         var19.initialize(var3);
      } else {
         var19 = null;
      }

      PropertySetterDescriptor var20 = this.getSetter();
      PropertySetterDescriptorImpl var18;
      if (var20 != null) {
         var11 = var20.getAnnotations();
         var12 = var20.getModality();
         DescriptorVisibility var21 = var20.getVisibility();
         var6 = var20.isDefault();
         var5 = var20.isExternal();
         var7 = var20.isInline();
         CallableMemberDescriptor.Kind var22 = this.getKind();
         PropertySetterDescriptor var16;
         if (var15 == null) {
            var16 = null;
         } else {
            var16 = var15.getSetter();
         }

         var18 = new PropertySetterDescriptorImpl(var8, var11, var12, var21, var6, var5, var7, var22, var16, var20.getSource());
         var18.setInitialSignatureDescriptor(var18.getInitialSignatureDescriptor());
         var18.initialize((ValueParameterDescriptor)var20.getValueParameters().get(0));
      } else {
         var18 = null;
      }

      var8.initialize(var19, var18, this.getBackingField(), this.getDelegateField());
      var8.setSetterProjectedOut(this.isSetterProjectedOut());
      if (this.compileTimeInitializerFactory != null) {
         var8.setCompileTimeInitializer(this.compileTimeInitializer, this.compileTimeInitializerFactory);
      }

      var8.setOverriddenDescriptors(this.getOverriddenDescriptors());
      ReceiverParameterDescriptor var14;
      if (var1 == null) {
         var14 = null;
      } else {
         var14 = DescriptorFactory.createExtensionReceiverParameterForCallable(this, var1, Annotations.Companion.getEMPTY());
      }

      var8.setType(var3, this.getTypeParameters(), this.getDispatchReceiverParameter(), var14, CollectionsKt.emptyList());
      return var8;
   }

   public <V> V getUserData(CallableDescriptor.UserDataKey<V> var1) {
      Pair var2 = this.singleUserData;
      return var2 != null && ((CallableDescriptor.UserDataKey)var2.getFirst()).equals(var1) ? this.singleUserData.getSecond() : null;
   }

   public boolean hasSynthesizedParameterNames() {
      return false;
   }

   public boolean isConst() {
      KotlinType var2 = this.getType();
      boolean var1;
      if (!this.isStaticFinal || !ConstUtil.canBeUsedForConstVal(var2) || TypeEnhancementKt.hasEnhancedNullability(var2) && !KotlinBuiltIns.isString(var2)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public void setInType(KotlinType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(22);
      }

      this.inType = var1;
   }
}
