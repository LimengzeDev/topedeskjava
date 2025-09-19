package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.Options;
import java.io.InputStream;

public class ResourceLoader<Data> implements ModelLoader<Integer, Data> {
   private static final String TAG = "ResourceLoader";
   private final Resources resources;
   private final ModelLoader<Uri, Data> uriLoader;

   public ResourceLoader(Resources var1, ModelLoader<Uri, Data> var2) {
      this.resources = var1;
      this.uriLoader = var2;
   }

   private Uri getResourceUri(Integer var1) {
      StringBuilder var2;
      try {
         var2 = new StringBuilder();
         var2.append("android.resource://");
         var2.append(this.resources.getResourcePackageName(var1));
         var2.append('/');
         var2.append(var1);
         Uri var5 = Uri.parse(var2.toString());
         return var5;
      } catch (Resources.NotFoundException var4) {
         if (Log.isLoggable("ResourceLoader", 5)) {
            var2 = new StringBuilder();
            var2.append("Received invalid resource id: ");
            var2.append(var1);
            Log.w("ResourceLoader", var2.toString(), var4);
         }

         return null;
      }
   }

   public ModelLoader.LoadData<Data> buildLoadData(Integer var1, int var2, int var3, Options var4) {
      Uri var5 = this.getResourceUri(var1);
      ModelLoader.LoadData var6;
      if (var5 == null) {
         var6 = null;
      } else {
         var6 = this.uriLoader.buildLoadData(var5, var2, var3, var4);
      }

      return var6;
   }

   public boolean handles(Integer var1) {
      return true;
   }

   public static final class AssetFileDescriptorFactory implements ModelLoaderFactory<Integer, AssetFileDescriptor> {
      private final Resources resources;

      public AssetFileDescriptorFactory(Resources var1) {
         this.resources = var1;
      }

      public ModelLoader<Integer, AssetFileDescriptor> build(MultiModelLoaderFactory var1) {
         return new ResourceLoader(this.resources, var1.build(Uri.class, AssetFileDescriptor.class));
      }

      public void teardown() {
      }
   }

   @Deprecated
   public static class FileDescriptorFactory implements ModelLoaderFactory<Integer, ParcelFileDescriptor> {
      private final Resources resources;

      public FileDescriptorFactory(Resources var1) {
         this.resources = var1;
      }

      public ModelLoader<Integer, ParcelFileDescriptor> build(MultiModelLoaderFactory var1) {
         return new ResourceLoader(this.resources, var1.build(Uri.class, ParcelFileDescriptor.class));
      }

      public void teardown() {
      }
   }

   public static class StreamFactory implements ModelLoaderFactory<Integer, InputStream> {
      private final Resources resources;

      public StreamFactory(Resources var1) {
         this.resources = var1;
      }

      public ModelLoader<Integer, InputStream> build(MultiModelLoaderFactory var1) {
         return new ResourceLoader(this.resources, var1.build(Uri.class, InputStream.class));
      }

      public void teardown() {
      }
   }

   public static class UriFactory implements ModelLoaderFactory<Integer, Uri> {
      private final Resources resources;

      public UriFactory(Resources var1) {
         this.resources = var1;
      }

      public ModelLoader<Integer, Uri> build(MultiModelLoaderFactory var1) {
         return new ResourceLoader(this.resources, UnitModelLoader.getInstance());
      }

      public void teardown() {
      }
   }
}
