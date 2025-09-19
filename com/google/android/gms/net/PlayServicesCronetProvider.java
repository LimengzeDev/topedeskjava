package com.google.android.gms.net;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamite.DynamiteModule;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import javax.annotation.Nullable;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetProvider;
import org.chromium.net.ExperimentalCronetEngine;
import org.chromium.net.ICronetEngineBuilder;

public class PlayServicesCronetProvider extends CronetProvider {
   private static final String NATIVE_CRONET_ENGINE_BUILDER_IMPL = "org.chromium.net.impl.NativeCronetEngineBuilderImpl";
   private static final String TAG = "PlayServicesCronet";

   public PlayServicesCronetProvider(Context var1) {
      super(var1);
   }

   private void tryToInstallCronetProvider() {
      try {
         CronetProviderInstaller.zzc(this.mContext);
         return;
      } catch (GooglePlayServicesRepairableException var2) {
         if (Log.isLoggable("PlayServicesCronet", 4)) {
            Log.i("PlayServicesCronet", "Google-Play-Services-Cronet-Provider is not installed yet.");
         }
      } catch (GooglePlayServicesNotAvailableException var3) {
         if (Log.isLoggable("PlayServicesCronet", 4)) {
            Log.i("PlayServicesCronet", "Google-Play-Services-Cronet-Provider is unavailable.");
            return;
         }
      }

   }

   public CronetEngine.Builder createBuilder() {
      try {
         CronetProviderInstaller.zzc(this.mContext);
      } catch (GooglePlayServicesRepairableException var4) {
         throw new IllegalStateException("Google Play Services Cronet provider is not enabled. Call com.google.android.gms.net.CronetProviderInstaller.installIfNeeded(Context) to enable it.", var4);
      } catch (GooglePlayServicesNotAvailableException var5) {
         throw new IllegalStateException("Google Play Services Cronet provider is unavailable on this device.", var5);
      }

      Object var1 = null;

      ExperimentalCronetEngine.Builder var2;
      label33: {
         try {
            ICronetEngineBuilder var3 = (ICronetEngineBuilder)((ClassLoader)Preconditions.checkNotNull(((DynamiteModule)Preconditions.checkNotNull(CronetProviderInstaller.zza())).getModuleContext().getClassLoader())).loadClass("org.chromium.net.impl.NativeCronetEngineBuilderImpl").asSubclass(ICronetEngineBuilder.class).getConstructor(Context.class).newInstance(this.mContext);
            var2 = new ExperimentalCronetEngine.Builder(var3);
            break label33;
         } catch (ClassNotFoundException var6) {
            var1 = var6;
         } catch (NoSuchMethodException var7) {
            var1 = var7;
         } catch (IllegalAccessException var8) {
            var1 = var8;
         } catch (InstantiationException var9) {
            var1 = var9;
         } catch (InvocationTargetException var10) {
            var1 = var10;
         }

         var2 = null;
      }

      if (var1 == null) {
         Preconditions.checkNotNull(var2, "The value of the constructed builder should never be null");
         return var2;
      } else {
         throw new RuntimeException("Unable to construct the implementation of the Cronet Engine Builder: org.chromium.net.impl.NativeCronetEngineBuilderImpl", (Throwable)var1);
      }
   }

   public boolean equals(@Nullable Object var1) {
      boolean var2 = false;
      if (var1 != this) {
         if (!(var1 instanceof PlayServicesCronetProvider)) {
            return var2;
         }

         if (!this.mContext.equals(((PlayServicesCronetProvider)var1).mContext)) {
            return false;
         }
      }

      var2 = true;
      return var2;
   }

   public String getName() {
      return "Google-Play-Services-Cronet-Provider";
   }

   public String getVersion() {
      this.tryToInstallCronetProvider();
      return CronetProviderInstaller.zzb();
   }

   public int hashCode() {
      return Arrays.hashCode(new Object[]{PlayServicesCronetProvider.class, this.mContext});
   }

   public boolean isEnabled() {
      this.tryToInstallCronetProvider();
      return CronetProviderInstaller.isInstalled();
   }
}
