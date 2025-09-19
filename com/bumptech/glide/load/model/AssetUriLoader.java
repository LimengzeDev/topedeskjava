package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.FileDescriptorAssetPathFetcher;
import com.bumptech.glide.load.data.StreamAssetPathFetcher;
import com.bumptech.glide.signature.ObjectKey;
import java.io.InputStream;

public class AssetUriLoader<Data> implements ModelLoader<Uri, Data> {
   private static final String ASSET_PATH_SEGMENT = "android_asset";
   private static final String ASSET_PREFIX = "file:///android_asset/";
   private static final int ASSET_PREFIX_LENGTH = 22;
   private final AssetManager assetManager;
   private final AssetFetcherFactory<Data> factory;

   public AssetUriLoader(AssetManager var1, AssetFetcherFactory<Data> var2) {
      this.assetManager = var1;
      this.factory = var2;
   }

   public ModelLoader.LoadData<Data> buildLoadData(Uri var1, int var2, int var3, Options var4) {
      String var5 = var1.toString().substring(ASSET_PREFIX_LENGTH);
      return new ModelLoader.LoadData(new ObjectKey(var1), this.factory.buildFetcher(this.assetManager, var5));
   }

   public boolean handles(Uri var1) {
      boolean var4 = "file".equals(var1.getScheme());
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         var2 = var3;
         if (!var1.getPathSegments().isEmpty()) {
            var2 = var3;
            if ("android_asset".equals(var1.getPathSegments().get(0))) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   public interface AssetFetcherFactory<Data> {
      DataFetcher<Data> buildFetcher(AssetManager var1, String var2);
   }

   public static class FileDescriptorFactory implements ModelLoaderFactory<Uri, AssetFileDescriptor>, AssetFetcherFactory<AssetFileDescriptor> {
      private final AssetManager assetManager;

      public FileDescriptorFactory(AssetManager var1) {
         this.assetManager = var1;
      }

      public ModelLoader<Uri, AssetFileDescriptor> build(MultiModelLoaderFactory var1) {
         return new AssetUriLoader(this.assetManager, this);
      }

      public DataFetcher<AssetFileDescriptor> buildFetcher(AssetManager var1, String var2) {
         return new FileDescriptorAssetPathFetcher(var1, var2);
      }

      public void teardown() {
      }
   }

   public static class StreamFactory implements ModelLoaderFactory<Uri, InputStream>, AssetFetcherFactory<InputStream> {
      private final AssetManager assetManager;

      public StreamFactory(AssetManager var1) {
         this.assetManager = var1;
      }

      public ModelLoader<Uri, InputStream> build(MultiModelLoaderFactory var1) {
         return new AssetUriLoader(this.assetManager, this);
      }

      public DataFetcher<InputStream> buildFetcher(AssetManager var1, String var2) {
         return new StreamAssetPathFetcher(var1, var2);
      }

      public void teardown() {
      }
   }
}
