package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.util.NullableArrayMapAccessor;

public final class AnnotationsTypeAttributeKt {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl(Reflection.getOrCreateKotlinPackage(AnnotationsTypeAttributeKt.class, "descriptors"), "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;")))};
   private static final ReadOnlyProperty annotationsAttribute$delegate;

   static {
      NullableArrayMapAccessor var0 = TypeAttributes.Companion.generateNullableAccessor(Reflection.getOrCreateKotlinClass(AnnotationsTypeAttribute.class));
      Intrinsics.checkNotNull(var0, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
      annotationsAttribute$delegate = (ReadOnlyProperty)var0;
   }

   public static final Annotations getAnnotations(TypeAttributes var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      AnnotationsTypeAttribute var2 = getAnnotationsAttribute(var0);
      Annotations var3;
      if (var2 != null) {
         Annotations var1 = var2.getAnnotations();
         var3 = var1;
         if (var1 != null) {
            return var3;
         }
      }

      var3 = Annotations.Companion.getEMPTY();
      return var3;
   }

   public static final AnnotationsTypeAttribute getAnnotationsAttribute(TypeAttributes var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (AnnotationsTypeAttribute)annotationsAttribute$delegate.getValue(var0, $$delegatedProperties[0]);
   }
}
