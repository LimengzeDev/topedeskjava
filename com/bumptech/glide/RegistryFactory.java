package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Build.VERSION;
import androidx.tracing.Trace;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.data.InputStreamRewinder;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.model.AssetUriLoader;
import com.bumptech.glide.load.model.ByteArrayLoader;
import com.bumptech.glide.load.model.ByteBufferEncoder;
import com.bumptech.glide.load.model.ByteBufferFileLoader;
import com.bumptech.glide.load.model.DataUrlLoader;
import com.bumptech.glide.load.model.DirectResourceLoader;
import com.bumptech.glide.load.model.FileLoader;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.MediaStoreFileLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.ResourceLoader;
import com.bumptech.glide.load.model.ResourceUriLoader;
import com.bumptech.glide.load.model.StreamEncoder;
import com.bumptech.glide.load.model.StringLoader;
import com.bumptech.glide.load.model.UnitModelLoader;
import com.bumptech.glide.load.model.UriLoader;
import com.bumptech.glide.load.model.UrlUriLoader;
import com.bumptech.glide.load.model.stream.HttpGlideUrlLoader;
import com.bumptech.glide.load.model.stream.MediaStoreImageThumbLoader;
import com.bumptech.glide.load.model.stream.MediaStoreVideoThumbLoader;
import com.bumptech.glide.load.model.stream.QMediaStoreUriLoader;
import com.bumptech.glide.load.model.stream.UrlLoader;
import com.bumptech.glide.load.resource.bitmap.BitmapDrawableDecoder;
import com.bumptech.glide.load.resource.bitmap.BitmapDrawableEncoder;
import com.bumptech.glide.load.resource.bitmap.BitmapEncoder;
import com.bumptech.glide.load.resource.bitmap.ByteBufferBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.ByteBufferBitmapImageDecoderResourceDecoder;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.ExifInterfaceImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.InputStreamBitmapImageDecoderResourceDecoder;
import com.bumptech.glide.load.resource.bitmap.ParcelFileDescriptorBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.ResourceBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.StreamBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.UnitBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.bytes.ByteBufferRewinder;
import com.bumptech.glide.load.resource.drawable.AnimatedImageDecoder;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.bumptech.glide.load.resource.drawable.UnitDrawableDecoder;
import com.bumptech.glide.load.resource.file.FileDecoder;
import com.bumptech.glide.load.resource.gif.ByteBufferGifDecoder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.load.resource.gif.GifDrawableEncoder;
import com.bumptech.glide.load.resource.gif.GifFrameResourceDecoder;
import com.bumptech.glide.load.resource.gif.StreamGifDecoder;
import com.bumptech.glide.load.resource.transcode.BitmapBytesTranscoder;
import com.bumptech.glide.load.resource.transcode.BitmapDrawableTranscoder;
import com.bumptech.glide.load.resource.transcode.DrawableBytesTranscoder;
import com.bumptech.glide.load.resource.transcode.GifDrawableBytesTranscoder;
import com.bumptech.glide.module.AppGlideModule;
import com.bumptech.glide.module.GlideModule;
import com.bumptech.glide.util.GlideSuppliers;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;

final class RegistryFactory {
   private RegistryFactory() {
   }

   static Registry createAndInitRegistry(Glide var0, List<GlideModule> var1, AppGlideModule var2) {
      BitmapPool var3 = var0.getBitmapPool();
      ArrayPool var5 = var0.getArrayPool();
      Context var6 = var0.getGlideContext().getApplicationContext();
      GlideExperiments var7 = var0.getGlideContext().getExperiments();
      Registry var4 = new Registry();
      initializeDefaults(var6, var4, var3, var5, var7);
      initializeModules(var6, var0, var4, var1, var2);
      return var4;
   }

   private static void initializeDefaults(Context var0, Registry var1, BitmapPool var2, ArrayPool var3, GlideExperiments var4) {
      Class var7 = byte[].class;
      var1.register((ImageHeaderParser)(new DefaultImageHeaderParser()));
      if (VERSION.SDK_INT >= 27) {
         var1.register((ImageHeaderParser)(new ExifInterfaceImageHeaderParser()));
      }

      Resources var6 = var0.getResources();
      List var13 = var1.getImageHeaderParsers();
      ByteBufferGifDecoder var14 = new ByteBufferGifDecoder(var0, var13, var2, var3);
      ResourceDecoder var11 = VideoDecoder.parcel(var2);
      Downsampler var12 = new Downsampler(var1.getImageHeaderParsers(), var6.getDisplayMetrics(), var2, var3);
      Object var5;
      Object var20;
      if (VERSION.SDK_INT >= 28 && var4.isEnabled(GlideBuilder.EnableImageDecoderForBitmaps.class)) {
         var20 = new InputStreamBitmapImageDecoderResourceDecoder();
         var5 = new ByteBufferBitmapImageDecoderResourceDecoder();
      } else {
         var5 = new ByteBufferBitmapDecoder(var12);
         var20 = new StreamBitmapDecoder(var12, var3);
      }

      if (VERSION.SDK_INT >= 28) {
         var1.append("Animation", InputStream.class, Drawable.class, AnimatedImageDecoder.streamDecoder(var13, var3));
         var1.append("Animation", ByteBuffer.class, Drawable.class, AnimatedImageDecoder.byteBufferDecoder(var13, var3));
      }

      ResourceDrawableDecoder var15 = new ResourceDrawableDecoder(var0);
      BitmapEncoder var16 = new BitmapEncoder(var3);
      BitmapBytesTranscoder var8 = new BitmapBytesTranscoder();
      GifDrawableBytesTranscoder var9 = new GifDrawableBytesTranscoder();
      ContentResolver var10 = var0.getContentResolver();
      var1.append(ByteBuffer.class, (Encoder)(new ByteBufferEncoder())).append(InputStream.class, (Encoder)(new StreamEncoder(var3))).append("Bitmap", ByteBuffer.class, Bitmap.class, (ResourceDecoder)var5).append("Bitmap", InputStream.class, Bitmap.class, (ResourceDecoder)var20);
      if (ParcelFileDescriptorRewinder.isSupported()) {
         var1.append("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new ParcelFileDescriptorBitmapDecoder(var12));
      }

      if (VERSION.SDK_INT >= 16) {
         var1.append("Bitmap", AssetFileDescriptor.class, Bitmap.class, VideoDecoder.asset(var2));
      }

      var1.append("Bitmap", ParcelFileDescriptor.class, Bitmap.class, var11).append(Bitmap.class, Bitmap.class, (ModelLoaderFactory)UnitModelLoader.Factory.getInstance()).append("Bitmap", Bitmap.class, Bitmap.class, new UnitBitmapDecoder()).append(Bitmap.class, (ResourceEncoder)var16).append("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new BitmapDrawableDecoder(var6, (ResourceDecoder)var5)).append("BitmapDrawable", InputStream.class, BitmapDrawable.class, new BitmapDrawableDecoder(var6, (ResourceDecoder)var20)).append("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new BitmapDrawableDecoder(var6, var11)).append(BitmapDrawable.class, (ResourceEncoder)(new BitmapDrawableEncoder(var2, var16))).append("Animation", InputStream.class, GifDrawable.class, new StreamGifDecoder(var13, var14, var3)).append("Animation", ByteBuffer.class, GifDrawable.class, var14).append(GifDrawable.class, (ResourceEncoder)(new GifDrawableEncoder())).append(GifDecoder.class, GifDecoder.class, (ModelLoaderFactory)UnitModelLoader.Factory.getInstance()).append("Bitmap", GifDecoder.class, Bitmap.class, new GifFrameResourceDecoder(var2)).append(Uri.class, Drawable.class, (ResourceDecoder)var15).append(Uri.class, Bitmap.class, (ResourceDecoder)(new ResourceBitmapDecoder(var15, var2))).register((DataRewinder.Factory)(new ByteBufferRewinder.Factory())).append(File.class, ByteBuffer.class, (ModelLoaderFactory)(new ByteBufferFileLoader.Factory())).append(File.class, InputStream.class, (ModelLoaderFactory)(new FileLoader.StreamFactory())).append(File.class, File.class, (ResourceDecoder)(new FileDecoder())).append(File.class, ParcelFileDescriptor.class, (ModelLoaderFactory)(new FileLoader.FileDescriptorFactory())).append(File.class, File.class, (ModelLoaderFactory)UnitModelLoader.Factory.getInstance()).register((DataRewinder.Factory)(new InputStreamRewinder.Factory(var3)));
      if (ParcelFileDescriptorRewinder.isSupported()) {
         var1.register((DataRewinder.Factory)(new ParcelFileDescriptorRewinder.Factory()));
      }

      ModelLoaderFactory var18 = DirectResourceLoader.inputStreamFactory(var0);
      ModelLoaderFactory var23 = DirectResourceLoader.assetFileDescriptorFactory(var0);
      ModelLoaderFactory var21 = DirectResourceLoader.drawableFactory(var0);
      var1.append(Integer.TYPE, InputStream.class, var18).append(Integer.class, InputStream.class, var18).append(Integer.TYPE, AssetFileDescriptor.class, var23).append(Integer.class, AssetFileDescriptor.class, var23).append(Integer.TYPE, Drawable.class, var21).append(Integer.class, Drawable.class, var21).append(Uri.class, InputStream.class, ResourceUriLoader.newStreamFactory(var0)).append(Uri.class, AssetFileDescriptor.class, ResourceUriLoader.newAssetFileDescriptorFactory(var0));
      ResourceLoader.UriFactory var22 = new ResourceLoader.UriFactory(var6);
      ResourceLoader.AssetFileDescriptorFactory var19 = new ResourceLoader.AssetFileDescriptorFactory(var6);
      ResourceLoader.StreamFactory var24 = new ResourceLoader.StreamFactory(var6);
      var1.append(Integer.class, Uri.class, (ModelLoaderFactory)var22).append(Integer.TYPE, Uri.class, (ModelLoaderFactory)var22).append(Integer.class, AssetFileDescriptor.class, (ModelLoaderFactory)var19).append(Integer.TYPE, AssetFileDescriptor.class, (ModelLoaderFactory)var19).append(Integer.class, InputStream.class, (ModelLoaderFactory)var24).append(Integer.TYPE, InputStream.class, (ModelLoaderFactory)var24);
      var1.append(String.class, InputStream.class, (ModelLoaderFactory)(new DataUrlLoader.StreamFactory())).append(Uri.class, InputStream.class, (ModelLoaderFactory)(new DataUrlLoader.StreamFactory())).append(String.class, InputStream.class, (ModelLoaderFactory)(new StringLoader.StreamFactory())).append(String.class, ParcelFileDescriptor.class, (ModelLoaderFactory)(new StringLoader.FileDescriptorFactory())).append(String.class, AssetFileDescriptor.class, (ModelLoaderFactory)(new StringLoader.AssetFileDescriptorFactory())).append(Uri.class, InputStream.class, (ModelLoaderFactory)(new AssetUriLoader.StreamFactory(var0.getAssets()))).append(Uri.class, AssetFileDescriptor.class, (ModelLoaderFactory)(new AssetUriLoader.FileDescriptorFactory(var0.getAssets()))).append(Uri.class, InputStream.class, (ModelLoaderFactory)(new MediaStoreImageThumbLoader.Factory(var0))).append(Uri.class, InputStream.class, (ModelLoaderFactory)(new MediaStoreVideoThumbLoader.Factory(var0)));
      if (VERSION.SDK_INT >= 29) {
         var1.append(Uri.class, InputStream.class, (ModelLoaderFactory)(new QMediaStoreUriLoader.InputStreamFactory(var0)));
         var1.append(Uri.class, ParcelFileDescriptor.class, (ModelLoaderFactory)(new QMediaStoreUriLoader.FileDescriptorFactory(var0)));
      }

      var1.append(Uri.class, InputStream.class, (ModelLoaderFactory)(new UriLoader.StreamFactory(var10))).append(Uri.class, ParcelFileDescriptor.class, (ModelLoaderFactory)(new UriLoader.FileDescriptorFactory(var10))).append(Uri.class, AssetFileDescriptor.class, (ModelLoaderFactory)(new UriLoader.AssetFileDescriptorFactory(var10))).append(Uri.class, InputStream.class, (ModelLoaderFactory)(new UrlUriLoader.StreamFactory())).append(URL.class, InputStream.class, (ModelLoaderFactory)(new UrlLoader.StreamFactory())).append(Uri.class, File.class, (ModelLoaderFactory)(new MediaStoreFileLoader.Factory(var0))).append(GlideUrl.class, InputStream.class, (ModelLoaderFactory)(new HttpGlideUrlLoader.Factory())).append(var7, ByteBuffer.class, (ModelLoaderFactory)(new ByteArrayLoader.ByteBufferFactory())).append(var7, InputStream.class, (ModelLoaderFactory)(new ByteArrayLoader.StreamFactory())).append(Uri.class, Uri.class, (ModelLoaderFactory)UnitModelLoader.Factory.getInstance()).append(Drawable.class, Drawable.class, (ModelLoaderFactory)UnitModelLoader.Factory.getInstance()).append(Drawable.class, Drawable.class, (ResourceDecoder)(new UnitDrawableDecoder())).register(Bitmap.class, BitmapDrawable.class, new BitmapDrawableTranscoder(var6)).register(Bitmap.class, var7, var8).register(Drawable.class, var7, new DrawableBytesTranscoder(var2, var8, var9)).register(GifDrawable.class, var7, var9);
      if (VERSION.SDK_INT >= 23) {
         ResourceDecoder var17 = VideoDecoder.byteBuffer(var2);
         var1.append(ByteBuffer.class, Bitmap.class, var17);
         var1.append(ByteBuffer.class, BitmapDrawable.class, (ResourceDecoder)(new BitmapDrawableDecoder(var6, var17)));
      }

   }

   private static void initializeModules(Context var0, Glide var1, Registry var2, List<GlideModule> var3, AppGlideModule var4) {
      Iterator var5 = var3.iterator();

      while(var5.hasNext()) {
         GlideModule var8 = (GlideModule)var5.next();

         try {
            var8.registerComponents(var0, var1, var2);
         } catch (AbstractMethodError var6) {
            StringBuilder var7 = new StringBuilder();
            var7.append("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ");
            var7.append(var8.getClass().getName());
            throw new IllegalStateException(var7.toString(), var6);
         }
      }

      if (var4 != null) {
         var4.registerComponents(var0, var1, var2);
      }

   }

   static GlideSuppliers.GlideSupplier<Registry> lazilyCreateAndInitializeRegistry(Glide var0, List<GlideModule> var1, AppGlideModule var2) {
      return new GlideSuppliers.GlideSupplier<Registry>(var0, var1, var2) {
         private boolean isInitializing;
         final AppGlideModule val$annotationGeneratedModule;
         final Glide val$glide;
         final List val$manifestModules;

         {
            this.val$glide = var1;
            this.val$manifestModules = var2;
            this.val$annotationGeneratedModule = var3;
         }

         public Registry get() {
            if (!this.isInitializing) {
               Trace.beginSection("Glide registry");
               this.isInitializing = true;

               Registry var1;
               try {
                  var1 = RegistryFactory.createAndInitRegistry(this.val$glide, this.val$manifestModules, this.val$annotationGeneratedModule);
               } finally {
                  this.isInitializing = false;
                  Trace.endSection();
               }

               return var1;
            } else {
               throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
         }
      };
   }
}
