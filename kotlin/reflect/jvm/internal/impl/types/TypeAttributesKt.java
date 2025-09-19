package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public final class TypeAttributesKt {
   public static final TypeAttributes replaceAnnotations(TypeAttributes var0, Annotations var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "newAnnotations");
      if (AnnotationsTypeAttributeKt.getAnnotations(var0) == var1) {
         return var0;
      } else {
         AnnotationsTypeAttribute var3 = AnnotationsTypeAttributeKt.getAnnotationsAttribute(var0);
         TypeAttributes var2 = var0;
         if (var3 != null) {
            var2 = var0.remove((TypeAttribute)var3);
            if (var2 == null) {
               var2 = var0;
            }
         }

         return !var1.iterator().hasNext() && var1.isEmpty() ? var2 : var2.plus((TypeAttribute)(new AnnotationsTypeAttribute(var1)));
      }
   }

   public static final TypeAttributes toDefaultAttributes(Annotations var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return TypeAttributeTranslator.DefaultImpls.toAttributes$default((TypeAttributeTranslator)DefaultTypeAttributeTranslator.INSTANCE, var0, (TypeConstructor)null, (DeclarationDescriptor)null, 6, (Object)null);
   }
}
