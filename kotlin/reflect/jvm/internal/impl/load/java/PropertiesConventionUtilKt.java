package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.text.StringsKt;

public final class PropertiesConventionUtilKt {
   public static final List<Name> getPropertyNamesCandidatesByAccessorName(Name var0) {
      Intrinsics.checkNotNullParameter(var0, "name");
      String var1 = var0.asString();
      Intrinsics.checkNotNullExpressionValue(var1, "name.asString()");
      if (JvmAbi.isGetterName(var1)) {
         return CollectionsKt.listOfNotNull(propertyNameByGetMethodName(var0));
      } else {
         return JvmAbi.isSetterName(var1) ? propertyNamesBySetMethodName(var0) : BuiltinSpecialProperties.INSTANCE.getPropertyNameCandidatesBySpecialGetterName(var0);
      }
   }

   public static final Name propertyNameByGetMethodName(Name var0) {
      Intrinsics.checkNotNullParameter(var0, "methodName");
      Name var2 = propertyNameFromAccessorMethodName$default(var0, "get", false, (String)null, 12, (Object)null);
      Name var1 = var2;
      if (var2 == null) {
         var1 = propertyNameFromAccessorMethodName$default(var0, "is", false, (String)null, 8, (Object)null);
      }

      return var1;
   }

   public static final Name propertyNameBySetMethodName(Name var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "methodName");
      String var2;
      if (var1) {
         var2 = "is";
      } else {
         var2 = null;
      }

      return propertyNameFromAccessorMethodName$default(var0, "set", false, var2, 4, (Object)null);
   }

   private static final Name propertyNameFromAccessorMethodName(Name var0, String var1, boolean var2, String var3) {
      if (var0.isSpecial()) {
         return null;
      } else {
         String var7 = var0.getIdentifier();
         Intrinsics.checkNotNullExpressionValue(var7, "methodName.identifier");
         boolean var5 = false;
         if (!StringsKt.startsWith$default(var7, var1, false, 2, (Object)null)) {
            return null;
         } else if (var7.length() == var1.length()) {
            return null;
         } else {
            char var6 = var7.charAt(var1.length());
            boolean var4 = var5;
            if ('a' <= var6) {
               var4 = var5;
               if (var6 < '{') {
                  var4 = true;
               }
            }

            if (var4) {
               return null;
            } else if (var3 != null) {
               StringBuilder var9 = new StringBuilder();
               var9.append(var3);
               var9.append(StringsKt.removePrefix(var7, (CharSequence)var1));
               return Name.identifier(var9.toString());
            } else if (!var2) {
               return var0;
            } else {
               String var8 = CapitalizeDecapitalizeKt.decapitalizeSmartForCompiler(StringsKt.removePrefix(var7, (CharSequence)var1), true);
               return !Name.isValidIdentifier(var8) ? null : Name.identifier(var8);
            }
         }
      }
   }

   // $FF: synthetic method
   static Name propertyNameFromAccessorMethodName$default(Name var0, String var1, boolean var2, String var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var2 = true;
      }

      if ((var4 & 8) != 0) {
         var3 = null;
      }

      return propertyNameFromAccessorMethodName(var0, var1, var2, var3);
   }

   public static final List<Name> propertyNamesBySetMethodName(Name var0) {
      Intrinsics.checkNotNullParameter(var0, "methodName");
      return CollectionsKt.listOfNotNull(new Name[]{propertyNameBySetMethodName(var0, false), propertyNameBySetMethodName(var0, true)});
   }
}
