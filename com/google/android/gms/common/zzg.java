package com.google.android.gms.common;

import java.lang.ref.WeakReference;

abstract class zzg extends zze {
   private static final WeakReference<byte[]> zzw = new WeakReference((Object)null);
   private WeakReference<byte[]> zzv;

   zzg(byte[] var1) {
      super(var1);
      this.zzv = zzw;
   }

   final byte[] getBytes() {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label176: {
         byte[] var2;
         try {
            var2 = (byte[])this.zzv.get();
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label176;
         }

         byte[] var1 = var2;
         if (var2 == null) {
            try {
               var1 = this.zzd();
               WeakReference var24 = new WeakReference(var1);
               this.zzv = var24;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label176;
            }
         }

         label165:
         try {
            return var1;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label165;
         }
      }

      while(true) {
         Throwable var23 = var10000;

         try {
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   protected abstract byte[] zzd();
}
