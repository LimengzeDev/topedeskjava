package org.chromium.net;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandlerFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

public abstract class CronetEngine {
   private static final String TAG = "CronetEngine";

   public abstract URLStreamHandlerFactory createURLStreamHandlerFactory();

   public abstract byte[] getGlobalMetricsDeltas();

   public abstract String getVersionString();

   public abstract UrlRequest.Builder newUrlRequestBuilder(String var1, UrlRequest.Callback var2, Executor var3);

   public abstract URLConnection openConnection(URL var1) throws IOException;

   public abstract void shutdown();

   public abstract void startNetLogToFile(String var1, boolean var2);

   public abstract void stopNetLog();

   public static class Builder {
      public static final int HTTP_CACHE_DISABLED = 0;
      public static final int HTTP_CACHE_DISK = 3;
      public static final int HTTP_CACHE_DISK_NO_HTTP = 2;
      public static final int HTTP_CACHE_IN_MEMORY = 1;
      protected final ICronetEngineBuilder mBuilderDelegate;

      public Builder(Context var1) {
         this(createBuilderDelegate(var1));
      }

      public Builder(ICronetEngineBuilder var1) {
         this.mBuilderDelegate = var1;
      }

      static int compareVersions(String var0, String var1) {
         if (var0 != null && var1 != null) {
            String[] var9 = var0.split("\\.");
            String[] var5 = var1.split("\\.");
            int var2 = 0;

            while(true) {
               if (var2 < var9.length && var2 < var5.length) {
                  NumberFormatException var10000;
                  label40: {
                     int var3;
                     int var4;
                     boolean var10001;
                     try {
                        var3 = Integer.parseInt(var9[var2]);
                        var4 = Integer.parseInt(var5[var2]);
                     } catch (NumberFormatException var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label40;
                     }

                     if (var3 == var4) {
                        ++var2;
                        continue;
                     }

                     try {
                        var3 = Integer.signum(var3 - var4);
                        return var3;
                     } catch (NumberFormatException var7) {
                        var10000 = var7;
                        var10001 = false;
                     }
                  }

                  NumberFormatException var6 = var10000;
                  StringBuilder var10 = new StringBuilder();
                  var10.append("Unable to convert version segments into integers: ");
                  var10.append(var9[var2]);
                  var10.append(" & ");
                  var10.append(var5[var2]);
                  throw new IllegalArgumentException(var10.toString(), var6);
               }

               return Integer.signum(var9.length - var5.length);
            }
         } else {
            throw new IllegalArgumentException("The input values cannot be null");
         }
      }

      private static ICronetEngineBuilder createBuilderDelegate(Context var0) {
         CronetProvider var1 = (CronetProvider)getEnabledCronetProviders(var0, new ArrayList(CronetProvider.getAllProviders(var0))).get(0);
         if (Log.isLoggable(CronetEngine.TAG, 3)) {
            Log.d(CronetEngine.TAG, String.format("Using '%s' provider for creating CronetEngine.Builder.", var1));
         }

         return var1.createBuilder().mBuilderDelegate;
      }

      static List<CronetProvider> getEnabledCronetProviders(Context var0, List<CronetProvider> var1) {
         if (var1.size() != 0) {
            Iterator var2 = var1.iterator();

            while(var2.hasNext()) {
               if (!((CronetProvider)var2.next()).isEnabled()) {
                  var2.remove();
               }
            }

            if (var1.size() != 0) {
               Collections.sort(var1, new Comparator<CronetProvider>() {
                  public int compare(CronetProvider var1, CronetProvider var2) {
                     if ("Fallback-Cronet-Provider".equals(var1.getName())) {
                        return 1;
                     } else {
                        return "Fallback-Cronet-Provider".equals(var2.getName()) ? -1 : -CronetEngine.Builder.compareVersions(var1.getVersion(), var2.getVersion());
                     }
                  }
               });
               return var1;
            } else {
               throw new RuntimeException("All available Cronet providers are disabled. A provider should be enabled before it can be used.");
            }
         } else {
            throw new RuntimeException("Unable to find any Cronet provider. Have you included all necessary jars?");
         }
      }

      public Builder addPublicKeyPins(String var1, Set<byte[]> var2, boolean var3, Date var4) {
         this.mBuilderDelegate.addPublicKeyPins(var1, var2, var3, var4);
         return this;
      }

      public Builder addQuicHint(String var1, int var2, int var3) {
         this.mBuilderDelegate.addQuicHint(var1, var2, var3);
         return this;
      }

      public CronetEngine build() {
         return this.mBuilderDelegate.build();
      }

      public Builder enableBrotli(boolean var1) {
         this.mBuilderDelegate.enableBrotli(var1);
         return this;
      }

      public Builder enableHttp2(boolean var1) {
         this.mBuilderDelegate.enableHttp2(var1);
         return this;
      }

      public Builder enableHttpCache(int var1, long var2) {
         this.mBuilderDelegate.enableHttpCache(var1, var2);
         return this;
      }

      public Builder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean var1) {
         this.mBuilderDelegate.enablePublicKeyPinningBypassForLocalTrustAnchors(var1);
         return this;
      }

      public Builder enableQuic(boolean var1) {
         this.mBuilderDelegate.enableQuic(var1);
         return this;
      }

      @Deprecated
      public Builder enableSdch(boolean var1) {
         return this;
      }

      public String getDefaultUserAgent() {
         return this.mBuilderDelegate.getDefaultUserAgent();
      }

      public Builder setLibraryLoader(LibraryLoader var1) {
         this.mBuilderDelegate.setLibraryLoader(var1);
         return this;
      }

      public Builder setStoragePath(String var1) {
         this.mBuilderDelegate.setStoragePath(var1);
         return this;
      }

      public Builder setUserAgent(String var1) {
         this.mBuilderDelegate.setUserAgent(var1);
         return this;
      }

      public abstract static class LibraryLoader {
         public abstract void loadLibrary(String var1);
      }
   }
}
