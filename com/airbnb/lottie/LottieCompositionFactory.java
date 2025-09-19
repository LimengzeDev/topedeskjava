package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.airbnb.lottie.model.LottieCompositionCache;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;
import org.json.JSONObject;

public class LottieCompositionFactory {
   private static final byte[] MAGIC = new byte[]{80, 75, 3, 4};
   private static final Map<String, LottieTask<LottieComposition>> taskCache = new HashMap();

   private LottieCompositionFactory() {
   }

   private static LottieTask<LottieComposition> cache(String var0, Callable<LottieResult<LottieComposition>> var1) {
      LottieComposition var2;
      if (var0 == null) {
         var2 = null;
      } else {
         var2 = LottieCompositionCache.getInstance().get(var0);
      }

      if (var2 != null) {
         return new LottieTask(new Callable<LottieResult<LottieComposition>>(var2) {
            final LottieComposition val$cachedComposition;

            {
               this.val$cachedComposition = var1;
            }

            public LottieResult<LottieComposition> call() {
               return new LottieResult(this.val$cachedComposition);
            }
         });
      } else {
         if (var0 != null) {
            Map var4 = taskCache;
            if (var4.containsKey(var0)) {
               return (LottieTask)var4.get(var0);
            }
         }

         LottieTask var3 = new LottieTask(var1);
         if (var0 != null) {
            var3.addListener(new LottieListener<LottieComposition>(var0) {
               final String val$cacheKey;

               {
                  this.val$cacheKey = var1;
               }

               public void onResult(LottieComposition var1) {
                  LottieCompositionFactory.taskCache.remove(this.val$cacheKey);
               }
            });
            var3.addFailureListener(new LottieListener<Throwable>(var0) {
               final String val$cacheKey;

               {
                  this.val$cacheKey = var1;
               }

               public void onResult(Throwable var1) {
                  LottieCompositionFactory.taskCache.remove(this.val$cacheKey);
               }
            });
            taskCache.put(var0, var3);
         }

         return var3;
      }
   }

   public static void clearCache(Context var0) {
      taskCache.clear();
      LottieCompositionCache.getInstance().clear();
      L.networkCache(var0).clear();
   }

   private static LottieImageAsset findImageAssetForFileName(LottieComposition var0, String var1) {
      Iterator var3 = var0.getImages().values().iterator();

      LottieImageAsset var2;
      do {
         if (!var3.hasNext()) {
            return null;
         }

         var2 = (LottieImageAsset)var3.next();
      } while(!var2.getFileName().equals(var1));

      return var2;
   }

   public static LottieTask<LottieComposition> fromAsset(Context var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("asset_");
      var2.append(var1);
      return fromAsset(var0, var1, var2.toString());
   }

   public static LottieTask<LottieComposition> fromAsset(Context var0, String var1, String var2) {
      return cache(var2, new Callable<LottieResult<LottieComposition>>(var0.getApplicationContext(), var1, var2) {
         final Context val$appContext;
         final String val$cacheKey;
         final String val$fileName;

         {
            this.val$appContext = var1;
            this.val$fileName = var2;
            this.val$cacheKey = var3;
         }

         public LottieResult<LottieComposition> call() {
            return LottieCompositionFactory.fromAssetSync(this.val$appContext, this.val$fileName, this.val$cacheKey);
         }
      });
   }

   public static LottieResult<LottieComposition> fromAssetSync(Context var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("asset_");
      var2.append(var1);
      return fromAssetSync(var0, var1, var2.toString());
   }

   public static LottieResult<LottieComposition> fromAssetSync(Context param0, String param1, String param2) {
      // $FF: Couldn't be decompiled
   }

   @Deprecated
   public static LottieTask<LottieComposition> fromJson(JSONObject var0, String var1) {
      return cache(var1, new Callable<LottieResult<LottieComposition>>(var0, var1) {
         final String val$cacheKey;
         final JSONObject val$json;

         {
            this.val$json = var1;
            this.val$cacheKey = var2;
         }

         public LottieResult<LottieComposition> call() {
            return LottieCompositionFactory.fromJsonSync(this.val$json, this.val$cacheKey);
         }
      });
   }

   public static LottieTask<LottieComposition> fromJsonInputStream(InputStream var0, String var1) {
      return cache(var1, new Callable<LottieResult<LottieComposition>>(var0, var1) {
         final String val$cacheKey;
         final InputStream val$stream;

         {
            this.val$stream = var1;
            this.val$cacheKey = var2;
         }

         public LottieResult<LottieComposition> call() {
            return LottieCompositionFactory.fromJsonInputStreamSync(this.val$stream, this.val$cacheKey);
         }
      });
   }

   public static LottieResult<LottieComposition> fromJsonInputStreamSync(InputStream var0, String var1) {
      return fromJsonInputStreamSync(var0, var1, true);
   }

   private static LottieResult<LottieComposition> fromJsonInputStreamSync(InputStream var0, String var1, boolean var2) {
      LottieResult var5;
      try {
         var5 = fromJsonReaderSync(JsonReader.of(Okio.buffer(Okio.source(var0))), var1);
      } finally {
         if (var2) {
            Utils.closeQuietly(var0);
         }

      }

      return var5;
   }

   public static LottieTask<LottieComposition> fromJsonReader(JsonReader var0, String var1) {
      return cache(var1, new Callable<LottieResult<LottieComposition>>(var0, var1) {
         final String val$cacheKey;
         final JsonReader val$reader;

         {
            this.val$reader = var1;
            this.val$cacheKey = var2;
         }

         public LottieResult<LottieComposition> call() {
            return LottieCompositionFactory.fromJsonReaderSync(this.val$reader, this.val$cacheKey);
         }
      });
   }

   public static LottieResult<LottieComposition> fromJsonReaderSync(JsonReader var0, String var1) {
      return fromJsonReaderSyncInternal(var0, var1, true);
   }

   private static LottieResult<LottieComposition> fromJsonReaderSyncInternal(JsonReader param0, String param1, boolean param2) {
      // $FF: Couldn't be decompiled
   }

   public static LottieTask<LottieComposition> fromJsonString(String var0, String var1) {
      return cache(var1, new Callable<LottieResult<LottieComposition>>(var0, var1) {
         final String val$cacheKey;
         final String val$json;

         {
            this.val$json = var1;
            this.val$cacheKey = var2;
         }

         public LottieResult<LottieComposition> call() {
            return LottieCompositionFactory.fromJsonStringSync(this.val$json, this.val$cacheKey);
         }
      });
   }

   public static LottieResult<LottieComposition> fromJsonStringSync(String var0, String var1) {
      return fromJsonReaderSync(JsonReader.of(Okio.buffer(Okio.source(new ByteArrayInputStream(var0.getBytes())))), var1);
   }

   @Deprecated
   public static LottieResult<LottieComposition> fromJsonSync(JSONObject var0, String var1) {
      return fromJsonStringSync(var0.toString(), var1);
   }

   public static LottieTask<LottieComposition> fromRawRes(Context var0, int var1) {
      return fromRawRes(var0, var1, rawResCacheKey(var0, var1));
   }

   public static LottieTask<LottieComposition> fromRawRes(Context var0, int var1, String var2) {
      return cache(var2, new Callable<LottieResult<LottieComposition>>(new WeakReference(var0), var0.getApplicationContext(), var1, var2) {
         final Context val$appContext;
         final String val$cacheKey;
         final WeakReference val$contextRef;
         final int val$rawRes;

         {
            this.val$contextRef = var1;
            this.val$appContext = var2;
            this.val$rawRes = var3;
            this.val$cacheKey = var4;
         }

         public LottieResult<LottieComposition> call() {
            Context var1 = (Context)this.val$contextRef.get();
            if (var1 == null) {
               var1 = this.val$appContext;
            }

            return LottieCompositionFactory.fromRawResSync(var1, this.val$rawRes, this.val$cacheKey);
         }
      });
   }

   public static LottieResult<LottieComposition> fromRawResSync(Context var0, int var1) {
      return fromRawResSync(var0, var1, rawResCacheKey(var0, var1));
   }

   public static LottieResult<LottieComposition> fromRawResSync(Context var0, int var1, String var2) {
      try {
         BufferedSource var5 = Okio.buffer(Okio.source(var0.getResources().openRawResource(var1)));
         if (isZipCompressed(var5)) {
            ZipInputStream var3 = new ZipInputStream(var5.inputStream());
            return fromZipStreamSync(var3, var2);
         } else {
            LottieResult var6 = fromJsonInputStreamSync(var5.inputStream(), var2);
            return var6;
         }
      } catch (Resources.NotFoundException var4) {
         return new LottieResult(var4);
      }
   }

   public static LottieTask<LottieComposition> fromUrl(Context var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("url_");
      var2.append(var1);
      return fromUrl(var0, var1, var2.toString());
   }

   public static LottieTask<LottieComposition> fromUrl(Context var0, String var1, String var2) {
      return cache(var2, new Callable<LottieResult<LottieComposition>>(var0, var1, var2) {
         final String val$cacheKey;
         final Context val$context;
         final String val$url;

         {
            this.val$context = var1;
            this.val$url = var2;
            this.val$cacheKey = var3;
         }

         public LottieResult<LottieComposition> call() {
            LottieResult var1 = L.networkFetcher(this.val$context).fetchSync(this.val$url, this.val$cacheKey);
            if (this.val$cacheKey != null && var1.getValue() != null) {
               LottieCompositionCache.getInstance().put(this.val$cacheKey, (LottieComposition)var1.getValue());
            }

            return var1;
         }
      });
   }

   public static LottieResult<LottieComposition> fromUrlSync(Context var0, String var1) {
      return fromUrlSync(var0, var1, var1);
   }

   public static LottieResult<LottieComposition> fromUrlSync(Context var0, String var1, String var2) {
      LottieResult var3 = L.networkFetcher(var0).fetchSync(var1, var2);
      if (var2 != null && var3.getValue() != null) {
         LottieCompositionCache.getInstance().put(var2, (LottieComposition)var3.getValue());
      }

      return var3;
   }

   public static LottieTask<LottieComposition> fromZipStream(ZipInputStream var0, String var1) {
      return cache(var1, new Callable<LottieResult<LottieComposition>>(var0, var1) {
         final String val$cacheKey;
         final ZipInputStream val$inputStream;

         {
            this.val$inputStream = var1;
            this.val$cacheKey = var2;
         }

         public LottieResult<LottieComposition> call() {
            return LottieCompositionFactory.fromZipStreamSync(this.val$inputStream, this.val$cacheKey);
         }
      });
   }

   public static LottieResult<LottieComposition> fromZipStreamSync(ZipInputStream var0, String var1) {
      LottieResult var4;
      try {
         var4 = fromZipStreamSyncInternal(var0, var1);
      } finally {
         Utils.closeQuietly(var0);
      }

      return var4;
   }

   private static LottieResult<LottieComposition> fromZipStreamSyncInternal(ZipInputStream var0, String var1) {
      HashMap var4 = new HashMap();

      IOException var10000;
      label125: {
         ZipEntry var3;
         boolean var10001;
         try {
            var3 = var0.getNextEntry();
         } catch (IOException var13) {
            var10000 = var13;
            var10001 = false;
            break label125;
         }

         LottieComposition var2 = null;

         while(true) {
            if (var3 == null) {
               if (var2 == null) {
                  return new LottieResult(new IllegalArgumentException("Unable to parse composition"));
               }

               Iterator var18 = var4.entrySet().iterator();

               Map.Entry var15;
               while(var18.hasNext()) {
                  var15 = (Map.Entry)var18.next();
                  LottieImageAsset var19 = findImageAssetForFileName(var2, (String)var15.getKey());
                  if (var19 != null) {
                     var19.setBitmap(Utils.resizeBitmapIfNeeded((Bitmap)var15.getValue(), var19.getWidth(), var19.getHeight()));
                  }
               }

               var18 = var2.getImages().entrySet().iterator();

               do {
                  if (!var18.hasNext()) {
                     if (var1 != null) {
                        LottieCompositionCache.getInstance().put(var1, var2);
                     }

                     return new LottieResult(var2);
                  }

                  var15 = (Map.Entry)var18.next();
               } while(((LottieImageAsset)var15.getValue()).getBitmap() != null);

               StringBuilder var16 = new StringBuilder();
               var16.append("There is no image for ");
               var16.append(((LottieImageAsset)var15.getValue()).getFileName());
               return new LottieResult(new IllegalStateException(var16.toString()));
            }

            label134: {
               String var5;
               try {
                  var5 = var3.getName();
                  if (var5.contains("__MACOSX")) {
                     var0.closeEntry();
                     break label134;
                  }
               } catch (IOException var12) {
                  var10000 = var12;
                  var10001 = false;
                  break;
               }

               try {
                  if (var3.getName().equalsIgnoreCase("manifest.json")) {
                     var0.closeEntry();
                     break label134;
                  }
               } catch (IOException var11) {
                  var10000 = var11;
                  var10001 = false;
                  break;
               }

               try {
                  if (var3.getName().contains(".json")) {
                     var2 = (LottieComposition)fromJsonReaderSyncInternal(JsonReader.of(Okio.buffer(Okio.source(var0))), (String)null, false).getValue();
                     break label134;
                  }
               } catch (IOException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break;
               }

               label135: {
                  label89:
                  try {
                     if (!var5.contains(".png") && !var5.contains(".webp") && !var5.contains(".jpg") && !var5.contains(".jpeg")) {
                        break label89;
                     }
                     break label135;
                  } catch (IOException var9) {
                     var10000 = var9;
                     var10001 = false;
                     break;
                  }

                  try {
                     var0.closeEntry();
                     break label134;
                  } catch (IOException var8) {
                     var10000 = var8;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  String[] var17 = var5.split("/");
                  var4.put(var17[var17.length - 1], BitmapFactory.decodeStream(var0));
               } catch (IOException var7) {
                  var10000 = var7;
                  var10001 = false;
                  break;
               }
            }

            try {
               var3 = var0.getNextEntry();
            } catch (IOException var6) {
               var10000 = var6;
               var10001 = false;
               break;
            }
         }
      }

      IOException var14 = var10000;
      return new LottieResult(var14);
   }

   private static boolean isNightMode(Context var0) {
      boolean var1;
      if ((var0.getResources().getConfiguration().uiMode & 48) == 32) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static Boolean isZipCompressed(BufferedSource var0) {
      Exception var10000;
      label40: {
         boolean var10001;
         int var2;
         BufferedSource var4;
         byte[] var8;
         try {
            var4 = var0.peek();
            var8 = MAGIC;
            var2 = var8.length;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label40;
         }

         int var1 = 0;

         while(true) {
            if (var1 >= var2) {
               try {
                  var4.close();
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break;
               }

               return true;
            }

            byte var3 = var8[var1];

            try {
               if (var4.readByte() != var3) {
                  return false;
               }
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break;
            }

            ++var1;
         }
      }

      Exception var9 = var10000;
      Logger.error("Failed to check zip file header", var9);
      return false;
   }

   private static String rawResCacheKey(Context var0, int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("rawRes");
      String var3;
      if (isNightMode(var0)) {
         var3 = "_night_";
      } else {
         var3 = "_day_";
      }

      var2.append(var3);
      var2.append(var1);
      return var2.toString();
   }

   public static void setMaxCacheSize(int var0) {
      LottieCompositionCache.getInstance().resize(var0);
   }
}
