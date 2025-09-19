package com.bumptech.glide.load.model;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.signature.ObjectKey;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

public class ByteArrayLoader<Data> implements ModelLoader<byte[], Data> {
   private final Converter<Data> converter;

   public ByteArrayLoader(Converter<Data> var1) {
      this.converter = var1;
   }

   public ModelLoader.LoadData<Data> buildLoadData(byte[] var1, int var2, int var3, Options var4) {
      return new ModelLoader.LoadData(new ObjectKey(var1), new Fetcher(var1, this.converter));
   }

   public boolean handles(byte[] var1) {
      return true;
   }

   public static class ByteBufferFactory implements ModelLoaderFactory<byte[], ByteBuffer> {
      public ModelLoader<byte[], ByteBuffer> build(MultiModelLoaderFactory var1) {
         return new ByteArrayLoader(new Converter<ByteBuffer>(this) {
            final ByteBufferFactory this$0;

            {
               this.this$0 = var1;
            }

            public ByteBuffer convert(byte[] var1) {
               return ByteBuffer.wrap(var1);
            }

            public Class<ByteBuffer> getDataClass() {
               return ByteBuffer.class;
            }
         });
      }

      public void teardown() {
      }
   }

   public interface Converter<Data> {
      Data convert(byte[] var1);

      Class<Data> getDataClass();
   }

   private static class Fetcher<Data> implements DataFetcher<Data> {
      private final Converter<Data> converter;
      private final byte[] model;

      Fetcher(byte[] var1, Converter<Data> var2) {
         this.model = var1;
         this.converter = var2;
      }

      public void cancel() {
      }

      public void cleanup() {
      }

      public Class<Data> getDataClass() {
         return this.converter.getDataClass();
      }

      public DataSource getDataSource() {
         return DataSource.LOCAL;
      }

      public void loadData(Priority var1, DataFetcher.DataCallback<? super Data> var2) {
         var2.onDataReady(this.converter.convert(this.model));
      }
   }

   public static class StreamFactory implements ModelLoaderFactory<byte[], InputStream> {
      public ModelLoader<byte[], InputStream> build(MultiModelLoaderFactory var1) {
         return new ByteArrayLoader(new Converter<InputStream>(this) {
            final StreamFactory this$0;

            {
               this.this$0 = var1;
            }

            public InputStream convert(byte[] var1) {
               return new ByteArrayInputStream(var1);
            }

            public Class<InputStream> getDataClass() {
               return InputStream.class;
            }
         });
      }

      public void teardown() {
      }
   }
}
