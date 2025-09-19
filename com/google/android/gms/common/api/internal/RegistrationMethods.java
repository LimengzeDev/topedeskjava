package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.BiConsumer;
import com.google.android.gms.tasks.TaskCompletionSource;

public class RegistrationMethods<A extends Api.AnyClient, L> {
   public final RegisterListenerMethod<A, L> zajz;
   public final UnregisterListenerMethod<A, L> zaka;

   private RegistrationMethods(RegisterListenerMethod<A, L> var1, UnregisterListenerMethod<A, L> var2) {
      this.zajz = var1;
      this.zaka = var2;
   }

   // $FF: synthetic method
   RegistrationMethods(RegisterListenerMethod var1, UnregisterListenerMethod var2, zabx var3) {
      this(var1, var2);
   }

   public static <A extends Api.AnyClient, L> Builder<A, L> builder() {
      return new Builder((zabx)null);
   }

   public static class Builder<A extends Api.AnyClient, L> {
      private boolean zajw;
      private RemoteCall<A, TaskCompletionSource<Void>> zakb;
      private RemoteCall<A, TaskCompletionSource<Boolean>> zakc;
      private ListenerHolder<L> zakd;
      private Feature[] zake;

      private Builder() {
         this.zajw = true;
      }

      // $FF: synthetic method
      Builder(zabx var1) {
         this();
      }

      // $FF: synthetic method
      static RemoteCall zaa(Builder var0) {
         return var0.zakb;
      }

      // $FF: synthetic method
      static RemoteCall zab(Builder var0) {
         return var0.zakc;
      }

      public RegistrationMethods<A, L> build() {
         RemoteCall var3 = this.zakb;
         boolean var2 = true;
         boolean var1;
         if (var3 != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         Preconditions.checkArgument(var1, "Must set register function");
         if (this.zakc != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         Preconditions.checkArgument(var1, "Must set unregister function");
         if (this.zakd != null) {
            var1 = var2;
         } else {
            var1 = false;
         }

         Preconditions.checkArgument(var1, "Must set holder");
         return new RegistrationMethods(new zaca(this, this.zakd, this.zake, this.zajw), new zacb(this, this.zakd.getListenerKey()), (zabx)null);
      }

      public Builder<A, L> register(RemoteCall<A, TaskCompletionSource<Void>> var1) {
         this.zakb = var1;
         return this;
      }

      @Deprecated
      public Builder<A, L> register(BiConsumer<A, TaskCompletionSource<Void>> var1) {
         this.zakb = new zaby(var1);
         return this;
      }

      public Builder<A, L> setAutoResolveMissingFeatures(boolean var1) {
         this.zajw = var1;
         return this;
      }

      public Builder<A, L> setFeatures(Feature[] var1) {
         this.zake = var1;
         return this;
      }

      public Builder<A, L> unregister(RemoteCall<A, TaskCompletionSource<Boolean>> var1) {
         this.zakc = var1;
         return this;
      }

      @Deprecated
      public Builder<A, L> unregister(BiConsumer<A, TaskCompletionSource<Boolean>> var1) {
         this.zakb = new zabz(this);
         return this;
      }

      public Builder<A, L> withHolder(ListenerHolder<L> var1) {
         this.zakd = var1;
         return this;
      }

      // $FF: synthetic method
      final void zaa(Api.AnyClient var1, TaskCompletionSource var2) throws RemoteException {
         this.zakb.accept(var1, var2);
      }
   }
}
