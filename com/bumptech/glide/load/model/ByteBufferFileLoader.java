package com.bumptech.glide.load.model;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.signature.ObjectKey;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

public class ByteBufferFileLoader implements ModelLoader<File, ByteBuffer> {
   private static final String TAG = "ByteBufferFileLoader";

   public ModelLoader.LoadData<ByteBuffer> buildLoadData(File var1, int var2, int var3, Options var4) {
      return new ModelLoader.LoadData(new ObjectKey(var1), new ByteBufferFetcher(var1));
   }

   public boolean handles(File var1) {
      return true;
   }

   private static final class ByteBufferFetcher implements DataFetcher<ByteBuffer> {
      private final File file;

      ByteBufferFetcher(File var1) {
         this.file = var1;
      }

      public void cancel() {
      }

      public void cleanup() {
      }

      public Class<ByteBuffer> getDataClass() {
         return ByteBuffer.class;
      }

      public DataSource getDataSource() {
         return DataSource.LOCAL;
      }

      public void loadData(Priority var1, DataFetcher.DataCallback<? super ByteBuffer> var2) {
         try {
            var2.onDataReady(ByteBufferUtil.fromFile(this.file));
         } catch (IOException var3) {
            if (Log.isLoggable("ByteBufferFileLoader", 3)) {
               Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", var3);
            }

            var2.onLoadFailed(var3);
         }

      }
   }

   public static class Factory implements ModelLoaderFactory<File, ByteBuffer> {
      public ModelLoader<File, ByteBuffer> build(MultiModelLoaderFactory var1) {
         return new ByteBufferFileLoader();
      }

      public void teardown() {
      }
   }
}
