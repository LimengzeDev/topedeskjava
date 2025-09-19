package com.google.android.gms.common.api.internal;

abstract class zabf {
   private final zabd zahu;

   protected zabf(zabd var1) {
      this.zahu = var1;
   }

   protected abstract void zaan();

   public final void zac(zabe var1) {
      zabe.zaa(var1).lock();

      Throwable var10000;
      label78: {
         boolean var10001;
         zabd var2;
         zabd var3;
         try {
            var3 = zabe.zab(var1);
            var2 = this.zahu;
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label78;
         }

         if (var3 != var2) {
            zabe.zaa(var1).unlock();
            return;
         }

         try {
            this.zaan();
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label78;
         }

         zabe.zaa(var1).unlock();
         return;
      }

      Throwable var10 = var10000;
      zabe.zaa(var1).unlock();
      throw var10;
   }
}
