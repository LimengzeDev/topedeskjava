package com.google.android.gms.common.config;

import android.content.Context;
import java.util.HashSet;

public abstract class GservicesValue<T> {
   private static final Object sLock = new Object();
   private static zza zzbm;
   private static int zzbn;
   private static Context zzbo;
   private static HashSet<String> zzbp;
   protected final String mKey;
   protected final T zzbq;
   private T zzbr = null;

   protected GservicesValue(String var1, T var2) {
      this.mKey = var1;
      this.zzbq = var2;
   }

   public static boolean isInitialized() {
      // $FF: Couldn't be decompiled
   }

   public static GservicesValue<Float> value(String var0, Float var1) {
      return new zzd(var0, var1);
   }

   public static GservicesValue<Integer> value(String var0, Integer var1) {
      return new zzc(var0, var1);
   }

   public static GservicesValue<Long> value(String var0, Long var1) {
      return new zzb(var0, var1);
   }

   public static GservicesValue<String> value(String var0, String var1) {
      return new zze(var0, var1);
   }

   public static GservicesValue<Boolean> value(String var0, boolean var1) {
      return new com.google.android.gms.common.config.zza(var0, var1);
   }

   private static boolean zzi() {
      // $FF: Couldn't be decompiled
   }

   public final T get() {
      // $FF: Couldn't be decompiled
   }

   @Deprecated
   public final T getBinderSafe() {
      return this.get();
   }

   public void override(T param1) {
      // $FF: Couldn't be decompiled
   }

   public void resetOverride() {
      this.zzbr = null;
   }

   protected abstract T zzd(String var1);

   private interface zza {
      Long getLong(String var1, Long var2);

      String getString(String var1, String var2);

      Boolean zza(String var1, Boolean var2);

      Float zza(String var1, Float var2);

      Integer zza(String var1, Integer var2);
   }
}
