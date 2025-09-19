package com.bumptech.glide.integration.okhttp3;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class OkHttpStreamFetcher implements DataFetcher<InputStream>, Callback {
   private static final String TAG = "OkHttpFetcher";
   private volatile Call call;
   private DataFetcher.DataCallback<? super InputStream> callback;
   private final Call.Factory client;
   private ResponseBody responseBody;
   private InputStream stream;
   private final GlideUrl url;

   public OkHttpStreamFetcher(Call.Factory var1, GlideUrl var2) {
      this.client = var1;
      this.url = var2;
   }

   public void cancel() {
      Call var1 = this.call;
      if (var1 != null) {
         var1.cancel();
      }

   }

   public void cleanup() {
      // $FF: Couldn't be decompiled
   }

   public Class<InputStream> getDataClass() {
      return InputStream.class;
   }

   public DataSource getDataSource() {
      return DataSource.REMOTE;
   }

   public void loadData(Priority var1, DataFetcher.DataCallback<? super InputStream> var2) {
      Request.Builder var4 = (new Request.Builder()).url(this.url.toStringUrl());
      Iterator var5 = this.url.getHeaders().entrySet().iterator();

      while(var5.hasNext()) {
         Map.Entry var3 = (Map.Entry)var5.next();
         var4.addHeader((String)var3.getKey(), (String)var3.getValue());
      }

      Request var6 = var4.build();
      this.callback = var2;
      this.call = this.client.newCall(var6);
      this.call.enqueue(this);
   }

   public void onFailure(Call var1, IOException var2) {
      if (Log.isLoggable("OkHttpFetcher", 3)) {
         Log.d("OkHttpFetcher", "OkHttp failed to obtain result", var2);
      }

      this.callback.onLoadFailed(var2);
   }

   public void onResponse(Call var1, Response var2) {
      this.responseBody = var2.body();
      if (var2.isSuccessful()) {
         long var3 = ((ResponseBody)Preconditions.checkNotNull(this.responseBody)).contentLength();
         InputStream var5 = ContentLengthInputStream.obtain(this.responseBody.byteStream(), var3);
         this.stream = var5;
         this.callback.onDataReady(var5);
      } else {
         this.callback.onLoadFailed(new HttpException(var2.message(), var2.code()));
      }

   }
}
