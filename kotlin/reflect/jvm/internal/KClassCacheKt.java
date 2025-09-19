package kotlin.reflect.jvm.internal;

import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.pcollections.HashPMap;

@Metadata(
   d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0005\u001a\u00020\u0006H\u0000\u001a&\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\t0\b\"\b\b\u0000\u0010\t*\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000bH\u0000\"*\u0010\u0000\u001a\u001e\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u00040\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"},
   d2 = {"K_CLASS_CACHE", "Lkotlin/reflect/jvm/internal/pcollections/HashPMap;", "", "kotlin.jvm.PlatformType", "", "clearKClassCache", "", "getOrCreateKotlinClass", "Lkotlin/reflect/jvm/internal/KClassImpl;", "T", "jClass", "Ljava/lang/Class;", "kotlin-reflection"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class KClassCacheKt {
   private static HashPMap<String, Object> K_CLASS_CACHE;

   static {
      HashPMap var0 = HashPMap.empty();
      Intrinsics.checkNotNullExpressionValue(var0, "empty<String, Any>()");
      K_CLASS_CACHE = var0;
   }

   public static final void clearKClassCache() {
      HashPMap var0 = HashPMap.empty();
      Intrinsics.checkNotNullExpressionValue(var0, "empty()");
      K_CLASS_CACHE = var0;
   }

   public static final <T> KClassImpl<T> getOrCreateKotlinClass(Class<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "jClass");
      String var5 = var0.getName();
      Object var6 = K_CLASS_CACHE.get(var5);
      boolean var3 = var6 instanceof WeakReference;
      Class var4 = null;
      KClassImpl var9;
      HashPMap var10;
      if (var3) {
         KClassImpl var11 = (KClassImpl)((WeakReference)var6).get();
         if (var11 != null) {
            var4 = var11.getJClass();
         }

         if (Intrinsics.areEqual(var4, var0)) {
            return var11;
         }
      } else if (var6 != null) {
         WeakReference[] var7 = (WeakReference[])var6;
         int var2 = var7.length;

         int var1;
         for(var1 = 0; var1 < var2; ++var1) {
            KClassImpl var8 = (KClassImpl)var7[var1].get();
            if (var8 != null) {
               var4 = var8.getJClass();
            } else {
               var4 = null;
            }

            if (Intrinsics.areEqual(var4, var0)) {
               return var8;
            }
         }

         var1 = ((Object[])var6).length;
         WeakReference[] var12 = new WeakReference[var1 + 1];
         System.arraycopy(var6, 0, var12, 0, var1);
         var9 = new KClassImpl(var0);
         var12[var1] = new WeakReference(var9);
         var10 = K_CLASS_CACHE.plus(var5, var12);
         Intrinsics.checkNotNullExpressionValue(var10, "K_CLASS_CACHE.plus(name, newArray)");
         K_CLASS_CACHE = var10;
         return var9;
      }

      var9 = new KClassImpl(var0);
      var10 = K_CLASS_CACHE.plus(var5, new WeakReference(var9));
      Intrinsics.checkNotNullExpressionValue(var10, "K_CLASS_CACHE.plus(name, WeakReference(newKClass))");
      K_CLASS_CACHE = var10;
      return var9;
   }
}
