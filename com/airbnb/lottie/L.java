package com.airbnb.lottie;

import android.content.Context;
import androidx.core.os.TraceCompat;
import com.airbnb.lottie.network.DefaultLottieNetworkFetcher;
import com.airbnb.lottie.network.LottieNetworkCacheProvider;
import com.airbnb.lottie.network.LottieNetworkFetcher;
import com.airbnb.lottie.network.NetworkCache;
import com.airbnb.lottie.network.NetworkFetcher;
import java.io.File;

public class L {
   public static boolean DBG;
   private static final int MAX_DEPTH = 20;
   public static final String TAG = "LOTTIE";
   private static LottieNetworkCacheProvider cacheProvider;
   private static int depthPastMaxDepth;
   private static LottieNetworkFetcher fetcher;
   private static volatile NetworkCache networkCache;
   private static volatile NetworkFetcher networkFetcher;
   private static String[] sections;
   private static long[] startTimeNs;
   private static int traceDepth;
   private static boolean traceEnabled;

   private L() {
   }

   public static void beginSection(String var0) {
      if (traceEnabled) {
         int var1 = traceDepth;
         if (var1 == 20) {
            ++depthPastMaxDepth;
         } else {
            sections[var1] = var0;
            startTimeNs[var1] = System.nanoTime();
            TraceCompat.beginSection(var0);
            ++traceDepth;
         }
      }
   }

   public static float endSection(String var0) {
      int var1 = depthPastMaxDepth;
      if (var1 > 0) {
         depthPastMaxDepth = var1 - 1;
         return 0.0F;
      } else if (!traceEnabled) {
         return 0.0F;
      } else {
         var1 = traceDepth - 1;
         traceDepth = var1;
         if (var1 != -1) {
            if (var0.equals(sections[var1])) {
               TraceCompat.endSection();
               return (float)(System.nanoTime() - startTimeNs[traceDepth]) / 1000000.0F;
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append("Unbalanced trace call ");
               var2.append(var0);
               var2.append(". Expected ");
               var2.append(sections[traceDepth]);
               var2.append(".");
               throw new IllegalStateException(var2.toString());
            }
         } else {
            throw new IllegalStateException("Can't end trace section. There are none.");
         }
      }
   }

   public static NetworkCache networkCache(Context var0) {
      Context var3 = var0.getApplicationContext();
      NetworkCache var1 = networkCache;
      NetworkCache var46 = var1;
      if (var1 == null) {
         Class var2 = NetworkCache.class;
         synchronized(var2){}

         Throwable var10000;
         boolean var10001;
         label379: {
            try {
               var1 = networkCache;
            } catch (Throwable var45) {
               var10000 = var45;
               var10001 = false;
               break label379;
            }

            var46 = var1;
            if (var1 == null) {
               LottieNetworkCacheProvider var47;
               try {
                  var1 = new NetworkCache;
                  var47 = cacheProvider;
               } catch (Throwable var44) {
                  var10000 = var44;
                  var10001 = false;
                  break label379;
               }

               if (var47 == null) {
                  try {
                     var47 = new LottieNetworkCacheProvider(var3) {
                        final Context val$appContext;

                        {
                           this.val$appContext = var1;
                        }

                        public File getCacheDir() {
                           return new File(this.val$appContext.getCacheDir(), "lottie_network_cache");
                        }
                     };
                  } catch (Throwable var43) {
                     var10000 = var43;
                     var10001 = false;
                     break label379;
                  }
               }

               try {
                  var1.<init>(var47);
                  networkCache = var1;
               } catch (Throwable var42) {
                  var10000 = var42;
                  var10001 = false;
                  break label379;
               }

               var46 = var1;
            }

            label360:
            try {
               return var46;
            } catch (Throwable var41) {
               var10000 = var41;
               var10001 = false;
               break label360;
            }
         }

         while(true) {
            Throwable var48 = var10000;

            try {
               throw var48;
            } catch (Throwable var40) {
               var10000 = var40;
               var10001 = false;
               continue;
            }
         }
      } else {
         return var46;
      }
   }

   public static NetworkFetcher networkFetcher(Context var0) {
      NetworkFetcher var2 = networkFetcher;
      NetworkFetcher var1 = var2;
      if (var2 == null) {
         Class var3 = NetworkFetcher.class;
         synchronized(var3){}

         Throwable var10000;
         boolean var10001;
         label365: {
            try {
               var2 = networkFetcher;
            } catch (Throwable var45) {
               var10000 = var45;
               var10001 = false;
               break label365;
            }

            var1 = var2;
            if (var2 == null) {
               Object var46;
               NetworkCache var48;
               try {
                  var1 = new NetworkFetcher;
                  var48 = networkCache(var0);
                  var46 = fetcher;
               } catch (Throwable var44) {
                  var10000 = var44;
                  var10001 = false;
                  break label365;
               }

               if (var46 == null) {
                  try {
                     var46 = new DefaultLottieNetworkFetcher();
                  } catch (Throwable var43) {
                     var10000 = var43;
                     var10001 = false;
                     break label365;
                  }
               }

               try {
                  var1.<init>(var48, (LottieNetworkFetcher)var46);
                  networkFetcher = var1;
               } catch (Throwable var42) {
                  var10000 = var42;
                  var10001 = false;
                  break label365;
               }
            }

            label347:
            try {
               return var1;
            } catch (Throwable var41) {
               var10000 = var41;
               var10001 = false;
               break label347;
            }
         }

         while(true) {
            Throwable var47 = var10000;

            try {
               throw var47;
            } catch (Throwable var40) {
               var10000 = var40;
               var10001 = false;
               continue;
            }
         }
      } else {
         return var1;
      }
   }

   public static void setCacheProvider(LottieNetworkCacheProvider var0) {
      cacheProvider = var0;
   }

   public static void setFetcher(LottieNetworkFetcher var0) {
      fetcher = var0;
   }

   public static void setTraceEnabled(boolean var0) {
      if (traceEnabled != var0) {
         traceEnabled = var0;
         if (var0) {
            sections = new String[20];
            startTimeNs = new long[20];
         }

      }
   }
}
