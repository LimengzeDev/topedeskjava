package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public final class Api<O extends ApiOptions> {
   private final String mName;
   private final AbstractClientBuilder<?, O> zaau;
   private final zaa<?, O> zaav;
   private final ClientKey<?> zaaw;
   private final zab<?> zaax;

   public <C extends Client> Api(String var1, AbstractClientBuilder<C, O> var2, ClientKey<C> var3) {
      Preconditions.checkNotNull(var2, "Cannot construct an Api with a null ClientBuilder");
      Preconditions.checkNotNull(var3, "Cannot construct an Api with a null ClientKey");
      this.mName = var1;
      this.zaau = var2;
      this.zaav = null;
      this.zaaw = var3;
      this.zaax = null;
   }

   public final AnyClientKey<?> getClientKey() {
      ClientKey var1 = this.zaaw;
      if (var1 != null) {
         return var1;
      } else {
         throw new IllegalStateException("This API was constructed with null client keys. This should not be possible.");
      }
   }

   public final String getName() {
      return this.mName;
   }

   public final BaseClientBuilder<?, O> zah() {
      return this.zaau;
   }

   public final AbstractClientBuilder<?, O> zai() {
      boolean var1;
      if (this.zaau != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkState(var1, "This API was constructed with a SimpleClientBuilder. Use getSimpleClientBuilder");
      return this.zaau;
   }

   public abstract static class AbstractClientBuilder<T extends Client, O> extends BaseClientBuilder<T, O> {
      public abstract T buildClient(Context var1, Looper var2, ClientSettings var3, O var4, GoogleApiClient.ConnectionCallbacks var5, GoogleApiClient.OnConnectionFailedListener var6);
   }

   public interface AnyClient {
   }

   public static class AnyClientKey<C extends AnyClient> {
   }

   public interface ApiOptions {
      public interface HasAccountOptions extends HasOptions, NotRequiredOptions {
         Account getAccount();
      }

      public interface HasGoogleSignInAccountOptions extends HasOptions {
         GoogleSignInAccount getGoogleSignInAccount();
      }

      public interface HasOptions extends ApiOptions {
      }

      public static final class NoOptions implements NotRequiredOptions {
         private NoOptions() {
         }
      }

      public interface NotRequiredOptions extends ApiOptions {
      }

      public interface Optional extends HasOptions, NotRequiredOptions {
      }
   }

   public static class BaseClientBuilder<T extends AnyClient, O> {
      public static final int API_PRIORITY_GAMES = 1;
      public static final int API_PRIORITY_OTHER = Integer.MAX_VALUE;
      public static final int API_PRIORITY_PLUS = 2;

      public List<Scope> getImpliedScopes(O var1) {
         return Collections.emptyList();
      }

      public int getPriority() {
         return Integer.MAX_VALUE;
      }
   }

   public interface Client extends AnyClient {
      void connect(BaseGmsClient.ConnectionProgressReportCallbacks var1);

      void disconnect();

      void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4);

      Feature[] getAvailableFeatures();

      String getEndpointPackageName();

      int getMinApkVersion();

      void getRemoteService(IAccountAccessor var1, Set<Scope> var2);

      Feature[] getRequiredFeatures();

      IBinder getServiceBrokerBinder();

      Intent getSignInIntent();

      boolean isConnected();

      boolean isConnecting();

      void onUserSignOut(BaseGmsClient.SignOutCallbacks var1);

      boolean providesSignIn();

      boolean requiresAccount();

      boolean requiresGooglePlayServices();

      boolean requiresSignIn();
   }

   public static final class ClientKey<C extends Client> extends AnyClientKey<C> {
   }

   public interface SimpleClient<T extends IInterface> extends AnyClient {
      T createServiceInterface(IBinder var1);

      Context getContext();

      String getServiceDescriptor();

      String getStartServiceAction();

      void setState(int var1, T var2);
   }

   public static class zaa<T extends SimpleClient, O> extends BaseClientBuilder<T, O> {
   }

   public static final class zab<C extends SimpleClient> extends AnyClientKey<C> {
   }
}
