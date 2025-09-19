package kotlin.reflect.jvm.internal.impl.load.java.structure;

public final class JavaTypesKt {
   public static final boolean isSuperWildcard(JavaType var0) {
      JavaWildcardType var3;
      if (var0 instanceof JavaWildcardType) {
         var3 = (JavaWildcardType)var0;
      } else {
         var3 = null;
      }

      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (var3.getBound() != null) {
            var1 = var2;
            if (!var3.isExtends()) {
               var1 = true;
            }
         }
      }

      return var1;
   }
}
