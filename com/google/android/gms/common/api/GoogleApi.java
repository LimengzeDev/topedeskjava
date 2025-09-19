package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.common.api.internal.RegisterListenerMethod;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.UnregisterListenerMethod;
import com.google.android.gms.common.api.internal.zaae;
import com.google.android.gms.common.api.internal.zabp;
import com.google.android.gms.common.api.internal.zace;
import com.google.android.gms.common.api.internal.zai;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;

public class GoogleApi<O extends Api.ApiOptions> {
   private final Api<O> mApi;
   private final Context mContext;
   private final int mId;
   private final O zabh;
   private final zai<O> zabi;
   private final Looper zabj;
   private final GoogleApiClient zabk;
   private final StatusExceptionMapper zabl;
   protected final GoogleApiManager zabm;

   public GoogleApi(Activity var1, Api<O> var2, O var3, Settings var4) {
      Preconditions.checkNotNull(var1, "Null activity is not permitted.");
      Preconditions.checkNotNull(var2, "Api must not be null.");
      Preconditions.checkNotNull(var4, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
      Context var5 = var1.getApplicationContext();
      this.mContext = var5;
      this.mApi = var2;
      this.zabh = var3;
      this.zabj = var4.zabo;
      zai var6 = zai.zaa(var2, var3);
      this.zabi = var6;
      this.zabk = new zabp(this);
      GoogleApiManager var7 = GoogleApiManager.zab(var5);
      this.zabm = var7;
      this.mId = var7.zabd();
      this.zabl = var4.zabn;
      if (!(var1 instanceof GoogleApiActivity)) {
         zaae.zaa(var1, var7, var6);
      }

      var7.zaa(this);
   }

   @Deprecated
   public GoogleApi(Activity var1, Api<O> var2, O var3, StatusExceptionMapper var4) {
      this(var1, var2, var3, (new Settings.Builder()).setMapper(var4).setLooper(var1.getMainLooper()).build());
   }

   protected GoogleApi(Context var1, Api<O> var2, Looper var3) {
      Preconditions.checkNotNull(var1, "Null context is not permitted.");
      Preconditions.checkNotNull(var2, "Api must not be null.");
      Preconditions.checkNotNull(var3, "Looper must not be null.");
      var1 = var1.getApplicationContext();
      this.mContext = var1;
      this.mApi = var2;
      this.zabh = null;
      this.zabj = var3;
      this.zabi = zai.zaa(var2);
      this.zabk = new zabp(this);
      GoogleApiManager var4 = GoogleApiManager.zab(var1);
      this.zabm = var4;
      this.mId = var4.zabd();
      this.zabl = new ApiExceptionMapper();
   }

   @Deprecated
   public GoogleApi(Context var1, Api<O> var2, O var3, Looper var4, StatusExceptionMapper var5) {
      this(var1, var2, var3, (new Settings.Builder()).setLooper(var4).setMapper(var5).build());
   }

   public GoogleApi(Context var1, Api<O> var2, O var3, Settings var4) {
      Preconditions.checkNotNull(var1, "Null context is not permitted.");
      Preconditions.checkNotNull(var2, "Api must not be null.");
      Preconditions.checkNotNull(var4, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
      var1 = var1.getApplicationContext();
      this.mContext = var1;
      this.mApi = var2;
      this.zabh = var3;
      this.zabj = var4.zabo;
      this.zabi = zai.zaa(var2, var3);
      this.zabk = new zabp(this);
      GoogleApiManager var5 = GoogleApiManager.zab(var1);
      this.zabm = var5;
      this.mId = var5.zabd();
      this.zabl = var4.zabn;
      var5.zaa(this);
   }

   @Deprecated
   public GoogleApi(Context var1, Api<O> var2, O var3, StatusExceptionMapper var4) {
      this(var1, var2, var3, (new Settings.Builder()).setMapper(var4).build());
   }

   private final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T zaa(int var1, T var2) {
      var2.zau();
      this.zabm.zaa(this, var1, var2);
      return var2;
   }

   private final <TResult, A extends Api.AnyClient> Task<TResult> zaa(int var1, TaskApiCall<A, TResult> var2) {
      TaskCompletionSource var3 = new TaskCompletionSource();
      this.zabm.zaa(this, var1, var2, var3, this.zabl);
      return var3.getTask();
   }

   public GoogleApiClient asGoogleApiClient() {
      return this.zabk;
   }

   protected ClientSettings.Builder createClientSettingsBuilder() {
      Api.ApiOptions var1;
      ClientSettings.Builder var2;
      GoogleSignInAccount var3;
      Account var4;
      label24: {
         var2 = new ClientSettings.Builder();
         var1 = this.zabh;
         if (var1 instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) {
            var3 = ((Api.ApiOptions.HasGoogleSignInAccountOptions)var1).getGoogleSignInAccount();
            if (var3 != null) {
               var4 = var3.getAccount();
               break label24;
            }
         }

         var1 = this.zabh;
         if (var1 instanceof Api.ApiOptions.HasAccountOptions) {
            var4 = ((Api.ApiOptions.HasAccountOptions)var1).getAccount();
         } else {
            var4 = null;
         }
      }

      var2 = var2.setAccount(var4);
      var1 = this.zabh;
      Set var5;
      if (var1 instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) {
         var3 = ((Api.ApiOptions.HasGoogleSignInAccountOptions)var1).getGoogleSignInAccount();
         if (var3 != null) {
            var5 = var3.getRequestedScopes();
            return var2.addAllRequiredScopes(var5).setRealClientClassName(this.mContext.getClass().getName()).setRealClientPackageName(this.mContext.getPackageName());
         }
      }

      var5 = Collections.emptySet();
      return var2.addAllRequiredScopes(var5).setRealClientClassName(this.mContext.getClass().getName()).setRealClientPackageName(this.mContext.getPackageName());
   }

   protected Task<Boolean> disconnectService() {
      return this.zabm.zac(this);
   }

   public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T doBestEffortWrite(T var1) {
      return this.zaa(2, (BaseImplementation.ApiMethodImpl)var1);
   }

   public <TResult, A extends Api.AnyClient> Task<TResult> doBestEffortWrite(TaskApiCall<A, TResult> var1) {
      return this.zaa(2, (TaskApiCall)var1);
   }

   public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T doRead(T var1) {
      return this.zaa(0, (BaseImplementation.ApiMethodImpl)var1);
   }

   public <TResult, A extends Api.AnyClient> Task<TResult> doRead(TaskApiCall<A, TResult> var1) {
      return this.zaa(0, (TaskApiCall)var1);
   }

   @Deprecated
   public <A extends Api.AnyClient, T extends RegisterListenerMethod<A, ?>, U extends UnregisterListenerMethod<A, ?>> Task<Void> doRegisterEventListener(T var1, U var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      Preconditions.checkNotNull(var1.getListenerKey(), "Listener has already been released.");
      Preconditions.checkNotNull(var2.getListenerKey(), "Listener has already been released.");
      Preconditions.checkArgument(var1.getListenerKey().equals(var2.getListenerKey()), "Listener registration and unregistration methods must be constructed with the same ListenerHolder.");
      return this.zabm.zaa(this, var1, var2);
   }

   public <A extends Api.AnyClient> Task<Void> doRegisterEventListener(RegistrationMethods<A, ?> var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var1.zajz.getListenerKey(), "Listener has already been released.");
      Preconditions.checkNotNull(var1.zaka.getListenerKey(), "Listener has already been released.");
      return this.zabm.zaa(this, var1.zajz, var1.zaka);
   }

   public Task<Boolean> doUnregisterEventListener(ListenerHolder.ListenerKey<?> var1) {
      Preconditions.checkNotNull(var1, "Listener key cannot be null.");
      return this.zabm.zaa(this, var1);
   }

   public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T doWrite(T var1) {
      return this.zaa(1, (BaseImplementation.ApiMethodImpl)var1);
   }

   public <TResult, A extends Api.AnyClient> Task<TResult> doWrite(TaskApiCall<A, TResult> var1) {
      return this.zaa(1, (TaskApiCall)var1);
   }

   public final Api<O> getApi() {
      return this.mApi;
   }

   public O getApiOptions() {
      return this.zabh;
   }

   public Context getApplicationContext() {
      return this.mContext;
   }

   public final int getInstanceId() {
      return this.mId;
   }

   public Looper getLooper() {
      return this.zabj;
   }

   public <L> ListenerHolder<L> registerListener(L var1, String var2) {
      return ListenerHolders.createListenerHolder(var1, this.zabj, var2);
   }

   public Api.Client zaa(Looper var1, GoogleApiManager.zaa<O> var2) {
      ClientSettings var3 = this.createClientSettingsBuilder().build();
      return this.mApi.zai().buildClient(this.mContext, var1, var3, this.zabh, var2, var2);
   }

   public zace zaa(Context var1, Handler var2) {
      return new zace(var1, var2, this.createClientSettingsBuilder().build());
   }

   public final zai<O> zak() {
      return this.zabi;
   }

   public static class Settings {
      public static final Settings DEFAULT_SETTINGS = (new Builder()).build();
      public final StatusExceptionMapper zabn;
      public final Looper zabo;

      private Settings(StatusExceptionMapper var1, Account var2, Looper var3) {
         this.zabn = var1;
         this.zabo = var3;
      }

      // $FF: synthetic method
      Settings(StatusExceptionMapper var1, Account var2, Looper var3, zab var4) {
         this(var1, (Account)null, var3);
      }

      public static class Builder {
         private Looper zabj;
         private StatusExceptionMapper zabl;

         public Settings build() {
            if (this.zabl == null) {
               this.zabl = new ApiExceptionMapper();
            }

            if (this.zabj == null) {
               this.zabj = Looper.getMainLooper();
            }

            return new Settings(this.zabl, (Account)null, this.zabj, (zab)null);
         }

         public Builder setLooper(Looper var1) {
            Preconditions.checkNotNull(var1, "Looper must not be null.");
            this.zabj = var1;
            return this;
         }

         public Builder setMapper(StatusExceptionMapper var1) {
            Preconditions.checkNotNull(var1, "StatusExceptionMapper must not be null.");
            this.zabl = var1;
            return this;
         }
      }
   }
}
