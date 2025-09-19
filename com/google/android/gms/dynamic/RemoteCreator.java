package com.google.android.gms.dynamic;

import android.content.Context;
import android.os.IBinder;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Preconditions;

public abstract class RemoteCreator<T> {
   private final String zzic;
   private T zzid;

   protected RemoteCreator(String var1) {
      this.zzic = var1;
   }

   protected abstract T getRemoteCreator(IBinder var1);

   protected final T getRemoteCreatorInstance(Context var1) throws RemoteCreatorException {
      if (this.zzid == null) {
         Preconditions.checkNotNull(var1);
         var1 = GooglePlayServicesUtilLight.getRemoteContext(var1);
         if (var1 == null) {
            throw new RemoteCreatorException("Could not get remote context.");
         }

         ClassLoader var5 = var1.getClassLoader();

         try {
            this.zzid = this.getRemoteCreator((IBinder)var5.loadClass(this.zzic).newInstance());
         } catch (ClassNotFoundException var2) {
            throw new RemoteCreatorException("Could not load creator class.", var2);
         } catch (InstantiationException var3) {
            throw new RemoteCreatorException("Could not instantiate creator.", var3);
         } catch (IllegalAccessException var4) {
            throw new RemoteCreatorException("Could not access creator.", var4);
         }
      }

      return this.zzid;
   }

   public static class RemoteCreatorException extends Exception {
      public RemoteCreatorException(String var1) {
         super(var1);
      }

      public RemoteCreatorException(String var1, Throwable var2) {
         super(var1, var2);
      }
   }
}
