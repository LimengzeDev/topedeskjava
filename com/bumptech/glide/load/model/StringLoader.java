package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.bumptech.glide.load.Options;
import java.io.File;
import java.io.InputStream;

public class StringLoader<Data> implements ModelLoader<String, Data> {
   private final ModelLoader<Uri, Data> uriLoader;

   public StringLoader(ModelLoader<Uri, Data> var1) {
      this.uriLoader = var1;
   }

   private static Uri parseUri(String var0) {
      if (TextUtils.isEmpty(var0)) {
         return null;
      } else {
         Uri var2;
         if (var0.charAt(0) == '/') {
            var2 = toFileUri(var0);
         } else {
            Uri var1 = Uri.parse(var0);
            if (var1.getScheme() == null) {
               var2 = toFileUri(var0);
            } else {
               var2 = var1;
            }
         }

         return var2;
      }
   }

   private static Uri toFileUri(String var0) {
      return Uri.fromFile(new File(var0));
   }

   public ModelLoader.LoadData<Data> buildLoadData(String var1, int var2, int var3, Options var4) {
      Uri var5 = parseUri(var1);
      return var5 != null && this.uriLoader.handles(var5) ? this.uriLoader.buildLoadData(var5, var2, var3, var4) : null;
   }

   public boolean handles(String var1) {
      return true;
   }

   public static final class AssetFileDescriptorFactory implements ModelLoaderFactory<String, AssetFileDescriptor> {
      public ModelLoader<String, AssetFileDescriptor> build(MultiModelLoaderFactory var1) {
         return new StringLoader(var1.build(Uri.class, AssetFileDescriptor.class));
      }

      public void teardown() {
      }
   }

   public static class FileDescriptorFactory implements ModelLoaderFactory<String, ParcelFileDescriptor> {
      public ModelLoader<String, ParcelFileDescriptor> build(MultiModelLoaderFactory var1) {
         return new StringLoader(var1.build(Uri.class, ParcelFileDescriptor.class));
      }

      public void teardown() {
      }
   }

   public static class StreamFactory implements ModelLoaderFactory<String, InputStream> {
      public ModelLoader<String, InputStream> build(MultiModelLoaderFactory var1) {
         return new StringLoader(var1.build(Uri.class, InputStream.class));
      }

      public void teardown() {
      }
   }
}
