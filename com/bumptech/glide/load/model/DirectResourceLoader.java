package com.bumptech.glide.load.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.resource.drawable.DrawableDecoderCompat;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.bumptech.glide.signature.ObjectKey;
import java.io.IOException;
import java.io.InputStream;

public final class DirectResourceLoader<DataT> implements ModelLoader<Integer, DataT> {
   private final Context context;
   private final ResourceOpener<DataT> resourceOpener;

   DirectResourceLoader(Context var1, ResourceOpener<DataT> var2) {
      this.context = var1.getApplicationContext();
      this.resourceOpener = var2;
   }

   public static ModelLoaderFactory<Integer, AssetFileDescriptor> assetFileDescriptorFactory(Context var0) {
      return new AssetFileDescriptorFactory(var0);
   }

   public static ModelLoaderFactory<Integer, Drawable> drawableFactory(Context var0) {
      return new DrawableFactory(var0);
   }

   public static ModelLoaderFactory<Integer, InputStream> inputStreamFactory(Context var0) {
      return new InputStreamFactory(var0);
   }

   public ModelLoader.LoadData<DataT> buildLoadData(Integer var1, int var2, int var3, Options var4) {
      Resources.Theme var5 = (Resources.Theme)var4.get(ResourceDrawableDecoder.THEME);
      Resources var6;
      if (VERSION.SDK_INT >= 21 && var5 != null) {
         var6 = var5.getResources();
      } else {
         var6 = this.context.getResources();
      }

      return new ModelLoader.LoadData(new ObjectKey(var1), new ResourceDataFetcher(var5, var6, this.resourceOpener, var1));
   }

   public boolean handles(Integer var1) {
      return true;
   }

   private static final class AssetFileDescriptorFactory implements ModelLoaderFactory<Integer, AssetFileDescriptor>, ResourceOpener<AssetFileDescriptor> {
      private final Context context;

      AssetFileDescriptorFactory(Context var1) {
         this.context = var1;
      }

      public ModelLoader<Integer, AssetFileDescriptor> build(MultiModelLoaderFactory var1) {
         return new DirectResourceLoader(this.context, this);
      }

      public void close(AssetFileDescriptor var1) throws IOException {
         var1.close();
      }

      public Class<AssetFileDescriptor> getDataClass() {
         return AssetFileDescriptor.class;
      }

      public AssetFileDescriptor open(Resources.Theme var1, Resources var2, int var3) {
         return var2.openRawResourceFd(var3);
      }

      public void teardown() {
      }
   }

   private static final class DrawableFactory implements ModelLoaderFactory<Integer, Drawable>, ResourceOpener<Drawable> {
      private final Context context;

      DrawableFactory(Context var1) {
         this.context = var1;
      }

      public ModelLoader<Integer, Drawable> build(MultiModelLoaderFactory var1) {
         return new DirectResourceLoader(this.context, this);
      }

      public void close(Drawable var1) throws IOException {
      }

      public Class<Drawable> getDataClass() {
         return Drawable.class;
      }

      public Drawable open(Resources.Theme var1, Resources var2, int var3) {
         return DrawableDecoderCompat.getDrawable(this.context, var3, var1);
      }

      public void teardown() {
      }
   }

   private static final class InputStreamFactory implements ModelLoaderFactory<Integer, InputStream>, ResourceOpener<InputStream> {
      private final Context context;

      InputStreamFactory(Context var1) {
         this.context = var1;
      }

      public ModelLoader<Integer, InputStream> build(MultiModelLoaderFactory var1) {
         return new DirectResourceLoader(this.context, this);
      }

      public void close(InputStream var1) throws IOException {
         var1.close();
      }

      public Class<InputStream> getDataClass() {
         return InputStream.class;
      }

      public InputStream open(Resources.Theme var1, Resources var2, int var3) {
         return var2.openRawResource(var3);
      }

      public void teardown() {
      }
   }

   private static final class ResourceDataFetcher<DataT> implements DataFetcher<DataT> {
      private DataT data;
      private final int resourceId;
      private final ResourceOpener<DataT> resourceOpener;
      private final Resources resources;
      private final Resources.Theme theme;

      ResourceDataFetcher(Resources.Theme var1, Resources var2, ResourceOpener<DataT> var3, int var4) {
         this.theme = var1;
         this.resources = var2;
         this.resourceOpener = var3;
         this.resourceId = var4;
      }

      public void cancel() {
      }

      public void cleanup() {
         Object var1 = this.data;
         if (var1 != null) {
            try {
               this.resourceOpener.close(var1);
            } catch (IOException var2) {
            }
         }

      }

      public Class<DataT> getDataClass() {
         return this.resourceOpener.getDataClass();
      }

      public DataSource getDataSource() {
         return DataSource.LOCAL;
      }

      public void loadData(Priority var1, DataFetcher.DataCallback<? super DataT> var2) {
         try {
            Object var4 = this.resourceOpener.open(this.theme, this.resources, this.resourceId);
            this.data = var4;
            var2.onDataReady(var4);
         } catch (Resources.NotFoundException var3) {
            var2.onLoadFailed(var3);
         }

      }
   }

   private interface ResourceOpener<DataT> {
      void close(DataT var1) throws IOException;

      Class<DataT> getDataClass();

      DataT open(Resources.Theme var1, Resources var2, int var3);
   }
}
