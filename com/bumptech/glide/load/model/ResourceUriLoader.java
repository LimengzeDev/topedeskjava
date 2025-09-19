package com.bumptech.glide.load.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.load.Options;
import java.io.InputStream;
import java.util.List;

public final class ResourceUriLoader<DataT> implements ModelLoader<Uri, DataT> {
   private static final int INVALID_RESOURCE_ID = 0;
   private static final String TAG = "ResourceUriLoader";
   private final Context context;
   private final ModelLoader<Integer, DataT> delegate;

   ResourceUriLoader(Context var1, ModelLoader<Integer, DataT> var2) {
      this.context = var1.getApplicationContext();
      this.delegate = var2;
   }

   public static ModelLoaderFactory<Uri, AssetFileDescriptor> newAssetFileDescriptorFactory(Context var0) {
      return new AssetFileDescriptorFactory(var0);
   }

   public static ModelLoaderFactory<Uri, InputStream> newStreamFactory(Context var0) {
      return new InputStreamFactory(var0);
   }

   private ModelLoader.LoadData<DataT> parseResourceIdUri(Uri var1, int var2, int var3, Options var4) {
      NumberFormatException var10000;
      label32: {
         int var5;
         boolean var10001;
         try {
            var5 = Integer.parseInt((String)var1.getPathSegments().get(0));
         } catch (NumberFormatException var9) {
            var10000 = var9;
            var10001 = false;
            break label32;
         }

         if (var5 == 0) {
            try {
               if (Log.isLoggable("ResourceUriLoader", 5)) {
                  StringBuilder var10 = new StringBuilder();
                  var10.append("Failed to parse a valid non-0 resource id from: ");
                  var10.append(var1);
                  Log.w("ResourceUriLoader", var10.toString());
               }

               return null;
            } catch (NumberFormatException var7) {
               var10000 = var7;
               var10001 = false;
            }
         } else {
            try {
               ModelLoader.LoadData var12 = this.delegate.buildLoadData(var5, var2, var3, var4);
               return var12;
            } catch (NumberFormatException var8) {
               var10000 = var8;
               var10001 = false;
            }
         }
      }

      NumberFormatException var11 = var10000;
      if (Log.isLoggable("ResourceUriLoader", 5)) {
         StringBuilder var6 = new StringBuilder();
         var6.append("Failed to parse resource id from: ");
         var6.append(var1);
         Log.w("ResourceUriLoader", var6.toString(), var11);
      }

      return null;
   }

   private ModelLoader.LoadData<DataT> parseResourceNameUri(Uri var1, int var2, int var3, Options var4) {
      List var7 = var1.getPathSegments();
      String var6 = (String)var7.get(0);
      String var9 = (String)var7.get(1);
      int var5 = this.context.getResources().getIdentifier(var9, var6, this.context.getPackageName());
      if (var5 == 0) {
         if (Log.isLoggable("ResourceUriLoader", 5)) {
            StringBuilder var8 = new StringBuilder();
            var8.append("Failed to find resource id for: ");
            var8.append(var1);
            Log.w("ResourceUriLoader", var8.toString());
         }

         return null;
      } else {
         return this.delegate.buildLoadData(var5, var2, var3, var4);
      }
   }

   public ModelLoader.LoadData<DataT> buildLoadData(Uri var1, int var2, int var3, Options var4) {
      List var5 = var1.getPathSegments();
      if (var5.size() == 1) {
         return this.parseResourceIdUri(var1, var2, var3, var4);
      } else if (var5.size() == 2) {
         return this.parseResourceNameUri(var1, var2, var3, var4);
      } else {
         if (Log.isLoggable("ResourceUriLoader", 5)) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Failed to parse resource uri: ");
            var6.append(var1);
            Log.w("ResourceUriLoader", var6.toString());
         }

         return null;
      }
   }

   public boolean handles(Uri var1) {
      boolean var2;
      if ("android.resource".equals(var1.getScheme()) && this.context.getPackageName().equals(var1.getAuthority())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static final class AssetFileDescriptorFactory implements ModelLoaderFactory<Uri, AssetFileDescriptor> {
      private final Context context;

      AssetFileDescriptorFactory(Context var1) {
         this.context = var1;
      }

      public ModelLoader<Uri, AssetFileDescriptor> build(MultiModelLoaderFactory var1) {
         return new ResourceUriLoader(this.context, var1.build(Integer.class, AssetFileDescriptor.class));
      }

      public void teardown() {
      }
   }

   private static final class InputStreamFactory implements ModelLoaderFactory<Uri, InputStream> {
      private final Context context;

      InputStreamFactory(Context var1) {
         this.context = var1;
      }

      public ModelLoader<Uri, InputStream> build(MultiModelLoaderFactory var1) {
         return new ResourceUriLoader(this.context, var1.build(Integer.class, InputStream.class));
      }

      public void teardown() {
      }
   }
}
