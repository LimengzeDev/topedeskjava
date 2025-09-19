package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.BiConsumer;
import com.google.android.gms.tasks.TaskCompletionSource;

public abstract class TaskApiCall<A extends Api.AnyClient, ResultT> {
   private final Feature[] zake;
   private final boolean zakl;

   @Deprecated
   public TaskApiCall() {
      this.zake = null;
      this.zakl = false;
   }

   private TaskApiCall(Feature[] var1, boolean var2) {
      this.zake = var1;
      this.zakl = var2;
   }

   // $FF: synthetic method
   TaskApiCall(Feature[] var1, boolean var2, zaci var3) {
      this(var1, var2);
   }

   public static <A extends Api.AnyClient, ResultT> Builder<A, ResultT> builder() {
      return new Builder((zaci)null);
   }

   protected abstract void doExecute(A var1, TaskCompletionSource<ResultT> var2) throws RemoteException;

   public boolean shouldAutoResolveMissingFeatures() {
      return this.zakl;
   }

   public final Feature[] zabt() {
      return this.zake;
   }

   public static class Builder<A extends Api.AnyClient, ResultT> {
      private Feature[] zake;
      private boolean zakl;
      private RemoteCall<A, TaskCompletionSource<ResultT>> zakm;

      private Builder() {
         this.zakl = true;
      }

      // $FF: synthetic method
      Builder(zaci var1) {
         this();
      }

      // $FF: synthetic method
      static RemoteCall zaa(Builder var0) {
         return var0.zakm;
      }

      public TaskApiCall<A, ResultT> build() {
         boolean var1;
         if (this.zakm != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         Preconditions.checkArgument(var1, "execute parameter required");
         return new zack(this, this.zake, this.zakl);
      }

      @Deprecated
      public Builder<A, ResultT> execute(BiConsumer<A, TaskCompletionSource<ResultT>> var1) {
         this.zakm = new zacj(var1);
         return this;
      }

      public Builder<A, ResultT> run(RemoteCall<A, TaskCompletionSource<ResultT>> var1) {
         this.zakm = var1;
         return this;
      }

      public Builder<A, ResultT> setAutoResolveMissingFeatures(boolean var1) {
         this.zakl = var1;
         return this;
      }

      public Builder<A, ResultT> setFeatures(Feature... var1) {
         this.zake = var1;
         return this;
      }
   }
}
