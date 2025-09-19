package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.internal.Preconditions;

public final class ListenerHolder<L> {
   private final zaa zajj;
   private volatile L zajk;
   private final ListenerKey<L> zajl;

   ListenerHolder(Looper var1, L var2, String var3) {
      this.zajj = new zaa(this, var1);
      this.zajk = Preconditions.checkNotNull(var2, "Listener must not be null");
      this.zajl = new ListenerKey(var2, Preconditions.checkNotEmpty(var3));
   }

   public final void clear() {
      this.zajk = null;
   }

   public final ListenerKey<L> getListenerKey() {
      return this.zajl;
   }

   public final boolean hasListener() {
      return this.zajk != null;
   }

   public final void notifyListener(Notifier<? super L> var1) {
      Preconditions.checkNotNull(var1, "Notifier must not be null");
      Message var2 = this.zajj.obtainMessage(1, var1);
      this.zajj.sendMessage(var2);
   }

   final void notifyListenerInternal(Notifier<? super L> var1) {
      Object var2 = this.zajk;
      if (var2 == null) {
         var1.onNotifyListenerFailed();
      } else {
         try {
            var1.notifyListener(var2);
         } catch (RuntimeException var3) {
            var1.onNotifyListenerFailed();
            throw var3;
         }
      }
   }

   public static final class ListenerKey<L> {
      private final L zajk;
      private final String zajn;

      ListenerKey(L var1, String var2) {
         this.zajk = var1;
         this.zajn = var2;
      }

      public final boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof ListenerKey)) {
            return false;
         } else {
            ListenerKey var2 = (ListenerKey)var1;
            return this.zajk == var2.zajk && this.zajn.equals(var2.zajn);
         }
      }

      public final int hashCode() {
         return System.identityHashCode(this.zajk) * 31 + this.zajn.hashCode();
      }
   }

   public interface Notifier<L> {
      void notifyListener(L var1);

      void onNotifyListenerFailed();
   }

   private final class zaa extends com.google.android.gms.internal.base.zap {
      private final ListenerHolder zajm;

      public zaa(ListenerHolder var1, Looper var2) {
         super(var2);
         this.zajm = var1;
      }

      public final void handleMessage(Message var1) {
         int var2 = var1.what;
         boolean var3 = true;
         if (var2 != 1) {
            var3 = false;
         }

         Preconditions.checkArgument(var3);
         this.zajm.notifyListenerInternal((Notifier)var1.obj);
      }
   }
}
