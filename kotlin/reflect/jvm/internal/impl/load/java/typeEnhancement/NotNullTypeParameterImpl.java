package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.NotNullTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class NotNullTypeParameterImpl extends DelegatingSimpleType implements NotNullTypeParameter {
   private final SimpleType delegate;

   public NotNullTypeParameterImpl(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      super();
      this.delegate = var1;
   }

   private final SimpleType prepareReplacement(SimpleType var1) {
      SimpleType var2 = var1.makeNullableAsSpecified(false);
      return !TypeUtilsKt.isTypeParameter((KotlinType)var1) ? var2 : (SimpleType)(new NotNullTypeParameterImpl(var2));
   }

   protected SimpleType getDelegate() {
      return this.delegate;
   }

   public boolean isMarkedNullable() {
      return false;
   }

   public boolean isTypeParameter() {
      return true;
   }

   public SimpleType makeNullableAsSpecified(boolean var1) {
      SimpleType var2;
      if (var1) {
         var2 = this.getDelegate().makeNullableAsSpecified(true);
      } else {
         var2 = (SimpleType)this;
      }

      return var2;
   }

   public NotNullTypeParameterImpl replaceAttributes(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "newAttributes");
      return new NotNullTypeParameterImpl(this.getDelegate().replaceAttributes(var1));
   }

   public NotNullTypeParameterImpl replaceDelegate(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      return new NotNullTypeParameterImpl(var1);
   }

   public KotlinType substitutionResult(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "replacement");
      UnwrappedType var2 = var1.unwrap();
      var1 = (KotlinType)var2;
      if (!TypeUtilsKt.isTypeParameter(var1) && !TypeUtils.isNullableType(var1)) {
         return var1;
      } else {
         if (var2 instanceof SimpleType) {
            var1 = (KotlinType)this.prepareReplacement((SimpleType)var2);
         } else {
            if (!(var2 instanceof FlexibleType)) {
               StringBuilder var4 = new StringBuilder();
               var4.append("Incorrect type: ");
               var4.append(var2);
               throw new IllegalStateException(var4.toString().toString());
            }

            FlexibleType var3 = (FlexibleType)var2;
            var1 = (KotlinType)TypeWithEnhancementKt.wrapEnhancement(KotlinTypeFactory.flexibleType(this.prepareReplacement(var3.getLowerBound()), this.prepareReplacement(var3.getUpperBound())), TypeWithEnhancementKt.getEnhancement(var1));
         }

         return var1;
      }
   }
}
