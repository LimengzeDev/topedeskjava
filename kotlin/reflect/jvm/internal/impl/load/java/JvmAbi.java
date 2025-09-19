package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.text.StringsKt;

public final class JvmAbi {
   public static final JvmAbi INSTANCE = new JvmAbi();
   public static final ClassId JVM_FIELD_ANNOTATION_CLASS_ID;
   public static final FqName JVM_FIELD_ANNOTATION_FQ_NAME;
   private static final ClassId REFLECTION_FACTORY_IMPL;
   private static final ClassId REPEATABLE_ANNOTATION_CONTAINER_META_ANNOTATION;

   static {
      FqName var0 = new FqName("kotlin.jvm.JvmField");
      JVM_FIELD_ANNOTATION_FQ_NAME = var0;
      ClassId var1 = ClassId.topLevel(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "topLevel(JVM_FIELD_ANNOTATION_FQ_NAME)");
      JVM_FIELD_ANNOTATION_CLASS_ID = var1;
      var1 = ClassId.topLevel(new FqName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
      Intrinsics.checkNotNullExpressionValue(var1, "topLevel(FqName(\"kotlin.….ReflectionFactoryImpl\"))");
      REFLECTION_FACTORY_IMPL = var1;
      var1 = ClassId.fromString("kotlin/jvm/internal/RepeatableContainer");
      Intrinsics.checkNotNullExpressionValue(var1, "fromString(\"kotlin/jvm/i…nal/RepeatableContainer\")");
      REPEATABLE_ANNOTATION_CONTAINER_META_ANNOTATION = var1;
   }

   private JvmAbi() {
   }

   @JvmStatic
   public static final String getterName(String var0) {
      Intrinsics.checkNotNullParameter(var0, "propertyName");
      if (!startsWithIsPrefix(var0)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("get");
         var1.append(CapitalizeDecapitalizeKt.capitalizeAsciiOnly(var0));
         var0 = var1.toString();
      }

      return var0;
   }

   @JvmStatic
   public static final boolean isGetterName(String var0) {
      Intrinsics.checkNotNullParameter(var0, "name");
      boolean var1 = false;
      if (StringsKt.startsWith$default(var0, "get", false, 2, (Object)null) || StringsKt.startsWith$default(var0, "is", false, 2, (Object)null)) {
         var1 = true;
      }

      return var1;
   }

   @JvmStatic
   public static final boolean isSetterName(String var0) {
      Intrinsics.checkNotNullParameter(var0, "name");
      return StringsKt.startsWith$default(var0, "set", false, 2, (Object)null);
   }

   @JvmStatic
   public static final String setterName(String var0) {
      Intrinsics.checkNotNullParameter(var0, "propertyName");
      StringBuilder var1 = new StringBuilder();
      var1.append("set");
      if (startsWithIsPrefix(var0)) {
         var0 = var0.substring(2);
         Intrinsics.checkNotNullExpressionValue(var0, "this as java.lang.String).substring(startIndex)");
      } else {
         var0 = CapitalizeDecapitalizeKt.capitalizeAsciiOnly(var0);
      }

      var1.append(var0);
      return var1.toString();
   }

   @JvmStatic
   public static final boolean startsWithIsPrefix(String var0) {
      Intrinsics.checkNotNullParameter(var0, "name");
      boolean var2 = false;
      if (!StringsKt.startsWith$default(var0, "is", false, 2, (Object)null)) {
         return false;
      } else if (var0.length() == 2) {
         return false;
      } else {
         char var1 = var0.charAt(2);
         if (Intrinsics.compare(97, var1) > 0 || Intrinsics.compare(var1, 122) > 0) {
            var2 = true;
         }

         return var2;
      }
   }

   public final ClassId getREPEATABLE_ANNOTATION_CONTAINER_META_ANNOTATION() {
      return REPEATABLE_ANNOTATION_CONTAINER_META_ANNOTATION;
   }
}
