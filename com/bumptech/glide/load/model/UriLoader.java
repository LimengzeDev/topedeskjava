package com.bumptech.glide.load.model;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.AssetFileDescriptorLocalUriFetcher;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.FileDescriptorLocalUriFetcher;
import com.bumptech.glide.load.data.StreamLocalUriFetcher;
import com.bumptech.glide.signature.ObjectKey;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class UriLoader<Data> implements ModelLoader<Uri, Data> {
   private static final Set<String> SCHEMES = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));
   private final LocalUriFetcherFactory<Data> factory;

   public UriLoader(LocalUriFetcherFactory<Data> var1) {
      this.factory = var1;
   }

   public ModelLoader.LoadData<Data> buildLoadData(Uri var1, int var2, int var3, Options var4) {
      return new ModelLoader.LoadData(new ObjectKey(var1), this.factory.build(var1));
   }

   public boolean handles(Uri var1) {
      return SCHEMES.contains(var1.getScheme());
   }

   public static final class AssetFileDescriptorFactory implements ModelLoaderFactory<Uri, AssetFileDescriptor>, LocalUriFetcherFactory<AssetFileDescriptor> {
      private final ContentResolver contentResolver;

      public AssetFileDescriptorFactory(ContentResolver var1) {
         this.contentResolver = var1;
      }

      public DataFetcher<AssetFileDescriptor> build(Uri var1) {
         return new AssetFileDescriptorLocalUriFetcher(this.contentResolver, var1);
      }

      public ModelLoader<Uri, AssetFileDescriptor> build(MultiModelLoaderFactory var1) {
         return new UriLoader(this);
      }

      public void teardown() {
      }
   }

   public static class FileDescriptorFactory implements ModelLoaderFactory<Uri, ParcelFileDescriptor>, LocalUriFetcherFactory<ParcelFileDescriptor> {
      private final ContentResolver contentResolver;

      public FileDescriptorFactory(ContentResolver var1) {
         this.contentResolver = var1;
      }

      public DataFetcher<ParcelFileDescriptor> build(Uri var1) {
         return new FileDescriptorLocalUriFetcher(this.contentResolver, var1);
      }

      public ModelLoader<Uri, ParcelFileDescriptor> build(MultiModelLoaderFactory var1) {
         return new UriLoader(this);
      }

      public void teardown() {
      }
   }

   public interface LocalUriFetcherFactory<Data> {
      DataFetcher<Data> build(Uri var1);
   }

   public static class StreamFactory implements ModelLoaderFactory<Uri, InputStream>, LocalUriFetcherFactory<InputStream> {
      private final ContentResolver contentResolver;

      public StreamFactory(ContentResolver var1) {
         this.contentResolver = var1;
      }

      public DataFetcher<InputStream> build(Uri var1) {
         return new StreamLocalUriFetcher(this.contentResolver, var1);
      }

      public ModelLoader<Uri, InputStream> build(MultiModelLoaderFactory var1) {
         return new UriLoader(this);
      }

      public void teardown() {
      }
   }
}
