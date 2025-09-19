package com.bumptech.glide.integration.cronet;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GlideUrl;
import java.nio.ByteBuffer;

final class ChromiumUrlFetcher<T> implements DataFetcher<T>, ChromiumRequestSerializer.Listener {
   private DataFetcher.DataCallback<? super T> callback;
   private final ByteBufferParser<T> parser;
   private final ChromiumRequestSerializer serializer;
   private final GlideUrl url;

   public ChromiumUrlFetcher(ChromiumRequestSerializer var1, ByteBufferParser<T> var2, GlideUrl var3) {
      this.serializer = var1;
      this.parser = var2;
      this.url = var3;
   }

   public void cancel() {
      this.serializer.cancelRequest(this.url, this);
   }

   public void cleanup() {
   }

   public Class<T> getDataClass() {
      return this.parser.getDataClass();
   }

   public DataSource getDataSource() {
      return DataSource.REMOTE;
   }

   public void loadData(Priority var1, DataFetcher.DataCallback<? super T> var2) {
      this.callback = var2;
      this.serializer.startRequest(var1, this.url, this);
   }

   public void onRequestComplete(ByteBuffer var1) {
      this.callback.onDataReady(this.parser.parse(var1));
   }

   public void onRequestFailed(Exception var1) {
      this.callback.onLoadFailed(var1);
   }
}
