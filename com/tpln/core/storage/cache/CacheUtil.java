package com.tpln.core.storage.cache;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0010\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005R6\u0010\u0003\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u0004j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/tpln/core/storage/cache/CacheUtil;", "", "()V", "cacheSoftHashMap", "Ljava/util/HashMap;", "", "Ljava/lang/ref/SoftReference;", "Lkotlin/collections/HashMap;", "cacheWeakHashMap", "Ljava/util/WeakHashMap;", "getSoft", "key", "getWeak", "setSoft", "", "value", "setWeak", "Companion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CacheUtil {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Lazy<CacheUtil> instance$delegate;
   private final HashMap<String, SoftReference<String>> cacheSoftHashMap;
   private WeakHashMap<String, String> cacheWeakHashMap;

   static {
      instance$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   private CacheUtil() {
      this.cacheSoftHashMap = new HashMap();
      this.cacheWeakHashMap = new WeakHashMap();
   }

   // $FF: synthetic method
   public CacheUtil(DefaultConstructorMarker var1) {
      this();
   }

   public final String getSoft(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      SoftReference var2 = (SoftReference)this.cacheSoftHashMap.get(var1);
      if (var2 != null) {
         var1 = (String)var2.get();
      } else {
         var1 = null;
      }

      return var1;
   }

   public final String getWeak(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      return (String)this.cacheWeakHashMap.get(var1);
   }

   public final void setSoft(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      if (var2 != null) {
         ((Map)this.cacheSoftHashMap).put(var1, new SoftReference(var2));
      }

   }

   public final void setWeak(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      if (var2 != null) {
         ((Map)this.cacheWeakHashMap).put(var1, var2);
      }

   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"},
      d2 = {"Lcom/tpln/core/storage/cache/CacheUtil$Companion;", "", "()V", "instance", "Lcom/tpln/core/storage/cache/CacheUtil;", "getInstance", "()Lcom/tpln/core/storage/cache/CacheUtil;", "instance$delegate", "Lkotlin/Lazy;", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final CacheUtil getInstance() {
         return (CacheUtil)CacheUtil.instance$delegate.getValue();
      }
   }
}
