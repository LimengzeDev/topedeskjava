package org.chromium.net;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public abstract class CronetProvider {
   private static final String GMS_CORE_CRONET_PROVIDER_CLASS = "com.google.android.gms.net.GmsCoreCronetProvider";
   private static final String JAVA_CRONET_PROVIDER_CLASS = "org.chromium.net.impl.JavaCronetProvider";
   private static final String NATIVE_CRONET_PROVIDER_CLASS = "org.chromium.net.impl.NativeCronetProvider";
   private static final String PLAY_SERVICES_CRONET_PROVIDER_CLASS = "com.google.android.gms.net.PlayServicesCronetProvider";
   public static final String PROVIDER_NAME_APP_PACKAGED = "App-Packaged-Cronet-Provider";
   public static final String PROVIDER_NAME_FALLBACK = "Fallback-Cronet-Provider";
   private static final String RES_KEY_CRONET_IMPL_CLASS = "CronetProviderClassName";
   private static final String TAG = "CronetProvider";
   protected final Context mContext;

   protected CronetProvider(Context var1) {
      if (var1 != null) {
         this.mContext = var1;
      } else {
         throw new IllegalArgumentException("Context must not be null");
      }
   }

   private static boolean addCronetProviderFromResourceFile(Context var0, Set<CronetProvider> var1) {
      int var2 = var0.getResources().getIdentifier("CronetProviderClassName", "string", var0.getPackageName());
      boolean var4 = false;
      if (var2 == 0) {
         return false;
      } else {
         String var5 = var0.getResources().getString(var2);
         boolean var3 = var4;
         if (var5 != null) {
            var3 = var4;
            if (!var5.equals("com.google.android.gms.net.PlayServicesCronetProvider")) {
               var3 = var4;
               if (!var5.equals("com.google.android.gms.net.GmsCoreCronetProvider")) {
                  var3 = var4;
                  if (!var5.equals("org.chromium.net.impl.JavaCronetProvider")) {
                     if (var5.equals("org.chromium.net.impl.NativeCronetProvider")) {
                        var3 = var4;
                     } else {
                        var4 = true;
                        var3 = var4;
                        if (!addCronetProviderImplByClassName(var0, var5, var1, true)) {
                           String var6 = TAG;
                           StringBuilder var7 = new StringBuilder();
                           var7.append("Unable to instantiate Cronet implementation class ");
                           var7.append(var5);
                           var7.append(" that is listed as in the app string resource file under ");
                           var7.append("CronetProviderClassName");
                           var7.append(" key");
                           Log.e(var6, var7.toString());
                           var3 = var4;
                        }
                     }
                  }
               }
            }
         }

         return var3;
      }
   }

   private static boolean addCronetProviderImplByClassName(Context var0, String var1, Set<CronetProvider> var2, boolean var3) {
      ClassLoader var4 = var0.getClassLoader();

      try {
         var2.add(var4.loadClass(var1).asSubclass(CronetProvider.class).getConstructor(Context.class).newInstance(var0));
         return true;
      } catch (InstantiationException var5) {
         logReflectiveOperationException(var1, var3, var5);
      } catch (InvocationTargetException var6) {
         logReflectiveOperationException(var1, var3, var6);
      } catch (NoSuchMethodException var7) {
         logReflectiveOperationException(var1, var3, var7);
      } catch (IllegalAccessException var8) {
         logReflectiveOperationException(var1, var3, var8);
      } catch (ClassNotFoundException var9) {
         logReflectiveOperationException(var1, var3, var9);
      }

      return false;
   }

   public static List<CronetProvider> getAllProviders(Context var0) {
      LinkedHashSet var1 = new LinkedHashSet();
      addCronetProviderFromResourceFile(var0, var1);
      addCronetProviderImplByClassName(var0, "com.google.android.gms.net.PlayServicesCronetProvider", var1, false);
      addCronetProviderImplByClassName(var0, "com.google.android.gms.net.GmsCoreCronetProvider", var1, false);
      addCronetProviderImplByClassName(var0, "org.chromium.net.impl.NativeCronetProvider", var1, false);
      addCronetProviderImplByClassName(var0, "org.chromium.net.impl.JavaCronetProvider", var1, false);
      return Collections.unmodifiableList(new ArrayList(var1));
   }

   private static void logReflectiveOperationException(String var0, boolean var1, Exception var2) {
      if (var1) {
         String var3 = TAG;
         StringBuilder var4 = new StringBuilder();
         var4.append("Unable to load provider class: ");
         var4.append(var0);
         Log.e(var3, var4.toString(), var2);
      } else {
         String var5 = TAG;
         if (Log.isLoggable(var5, 3)) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Tried to load ");
            var6.append(var0);
            var6.append(" provider class but it wasn't");
            var6.append(" included in the app classpath");
            Log.d(var5, var6.toString());
         }
      }

   }

   public abstract CronetEngine.Builder createBuilder();

   public abstract String getName();

   public abstract String getVersion();

   public abstract boolean isEnabled();

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("[class=");
      var1.append(this.getClass().getName());
      var1.append(", ");
      var1.append("name=");
      var1.append(this.getName());
      var1.append(", ");
      var1.append("version=");
      var1.append(this.getVersion());
      var1.append(", ");
      var1.append("enabled=");
      var1.append(this.isEnabled());
      var1.append("]");
      return var1.toString();
   }
}
