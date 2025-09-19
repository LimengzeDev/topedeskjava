package com.airbnb.lottie.network;

import android.util.Pair;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieResult;
import com.airbnb.lottie.utils.Logger;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

public class NetworkFetcher {
   private final LottieNetworkFetcher fetcher;
   private final NetworkCache networkCache;

   public NetworkFetcher(NetworkCache var1, LottieNetworkFetcher var2) {
      this.networkCache = var1;
      this.fetcher = var2;
   }

   private LottieComposition fetchFromCache(String var1, String var2) {
      if (var2 == null) {
         return null;
      } else {
         Pair var3 = this.networkCache.fetch(var1);
         if (var3 == null) {
            return null;
         } else {
            FileExtension var5 = (FileExtension)var3.first;
            InputStream var6 = (InputStream)var3.second;
            LottieResult var4;
            if (var5 == FileExtension.ZIP) {
               var4 = LottieCompositionFactory.fromZipStreamSync(new ZipInputStream(var6), var1);
            } else {
               var4 = LottieCompositionFactory.fromJsonInputStreamSync(var6, var1);
            }

            return var4.getValue() != null ? (LottieComposition)var4.getValue() : null;
         }
      }
   }

   private LottieResult<LottieComposition> fetchFromNetwork(String param1, String param2) {
      // $FF: Couldn't be decompiled
   }

   private LottieResult<LottieComposition> fromInputStream(String var1, InputStream var2, String var3, String var4) throws IOException {
      String var5 = var3;
      if (var3 == null) {
         var5 = "application/json";
      }

      LottieResult var6;
      FileExtension var7;
      if (!var5.contains("application/zip") && !var1.split("\\?")[0].endsWith(".lottie")) {
         Logger.debug("Received json response.");
         var7 = FileExtension.JSON;
         var6 = this.fromJsonStream(var1, var2, var4);
      } else {
         Logger.debug("Handling zip response.");
         var7 = FileExtension.ZIP;
         var6 = this.fromZipStream(var1, var2, var4);
      }

      if (var4 != null && var6.getValue() != null) {
         this.networkCache.renameTempFile(var1, var7);
      }

      return var6;
   }

   private LottieResult<LottieComposition> fromJsonStream(String var1, InputStream var2, String var3) throws IOException {
      return var3 == null ? LottieCompositionFactory.fromJsonInputStreamSync(var2, (String)null) : LottieCompositionFactory.fromJsonInputStreamSync(new FileInputStream(this.networkCache.writeTempCacheFile(var1, var2, FileExtension.JSON).getAbsolutePath()), var1);
   }

   private LottieResult<LottieComposition> fromZipStream(String var1, InputStream var2, String var3) throws IOException {
      return var3 == null ? LottieCompositionFactory.fromZipStreamSync(new ZipInputStream(var2), (String)null) : LottieCompositionFactory.fromZipStreamSync(new ZipInputStream(new FileInputStream(this.networkCache.writeTempCacheFile(var1, var2, FileExtension.ZIP))), var1);
   }

   public LottieResult<LottieComposition> fetchSync(String var1, String var2) {
      LottieComposition var3 = this.fetchFromCache(var1, var2);
      if (var3 != null) {
         return new LottieResult(var3);
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Animation for ");
         var4.append(var1);
         var4.append(" not found in cache. Fetching from network.");
         Logger.debug(var4.toString());
         return this.fetchFromNetwork(var1, var2);
      }
   }
}
