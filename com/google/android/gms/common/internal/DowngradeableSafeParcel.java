package com.google.android.gms.common.internal;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public abstract class DowngradeableSafeParcel extends AbstractSafeParcelable implements ReflectedParcelable {
   private static final Object zzdc = new Object();
   private static ClassLoader zzdd;
   private static Integer zzde;
   private boolean zzdf = false;

   protected static boolean canUnparcelSafely(String var0) {
      zzp();
      return true;
   }

   protected static Integer getUnparcelClientVersion() {
      // $FF: Couldn't be decompiled
   }

   private static ClassLoader zzp() {
      // $FF: Couldn't be decompiled
   }

   protected abstract boolean prepareForClientVersion(int var1);

   public void setShouldDowngrade(boolean var1) {
      this.zzdf = var1;
   }

   protected boolean shouldDowngrade() {
      return this.zzdf;
   }
}
