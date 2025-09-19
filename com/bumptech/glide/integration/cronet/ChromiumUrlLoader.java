package com.bumptech.glide.integration.cronet;

import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class ChromiumUrlLoader<T> implements ModelLoader<GlideUrl, T> {
   private final ByteBufferParser<T> parser;
   private final ChromiumRequestSerializer requestSerializer;

   ChromiumUrlLoader(ByteBufferParser<T> var1, CronetRequestFactory var2, DataLogger var3) {
      this.parser = var1;
      this.requestSerializer = new ChromiumRequestSerializer(var2, var3, (GlideExecutor)null);
   }

   ChromiumUrlLoader(ByteBufferParser<T> var1, CronetRequestFactory var2, DataLogger var3, GlideExecutor var4) {
      this.parser = var1;
      this.requestSerializer = new ChromiumRequestSerializer(var2, var3, var4);
   }

   ChromiumUrlLoader(CronetRequestFactory var1, ByteBufferParser<T> var2) {
      this(var2, var1, (DataLogger)null);
   }

   public ModelLoader.LoadData<T> buildLoadData(GlideUrl var1, int var2, int var3, Options var4) {
      return new ModelLoader.LoadData(var1, new ChromiumUrlFetcher(this.requestSerializer, this.parser, var1));
   }

   public boolean handles(GlideUrl var1) {
      return true;
   }

   public static final class ByteBufferFactory implements ModelLoaderFactory<GlideUrl, ByteBuffer>, ByteBufferParser<ByteBuffer> {
      private final DataLogger dataLogger;
      private final GlideExecutor executor;
      private CronetRequestFactory requestFactory;

      public ByteBufferFactory(CronetRequestFactory var1, DataLogger var2) {
         this.requestFactory = var1;
         this.dataLogger = var2;
         this.executor = null;
      }

      public ByteBufferFactory(CronetRequestFactory var1, DataLogger var2, GlideExecutor var3) {
         this.requestFactory = var1;
         this.dataLogger = var2;
         this.executor = var3;
      }

      public ModelLoader<GlideUrl, ByteBuffer> build(MultiModelLoaderFactory var1) {
         return new ChromiumUrlLoader(this, this.requestFactory, this.dataLogger, this.executor);
      }

      public Class<ByteBuffer> getDataClass() {
         return ByteBuffer.class;
      }

      public ByteBuffer parse(ByteBuffer var1) {
         return var1;
      }

      public void teardown() {
      }
   }

   public static final class StreamFactory implements ModelLoaderFactory<GlideUrl, InputStream>, ByteBufferParser<InputStream> {
      private final DataLogger dataLogger;
      private final GlideExecutor executor;
      private CronetRequestFactory requestFactory;

      public StreamFactory(CronetRequestFactory var1, DataLogger var2) {
         this.requestFactory = var1;
         this.dataLogger = var2;
         this.executor = null;
      }

      public StreamFactory(CronetRequestFactory var1, DataLogger var2, GlideExecutor var3) {
         this.requestFactory = var1;
         this.dataLogger = var2;
         this.executor = var3;
      }

      public ModelLoader<GlideUrl, InputStream> build(MultiModelLoaderFactory var1) {
         return new ChromiumUrlLoader(this, this.requestFactory, this.dataLogger, this.executor);
      }

      public Class<InputStream> getDataClass() {
         return InputStream.class;
      }

      public InputStream parse(ByteBuffer var1) {
         return ByteBufferUtil.toStream(var1);
      }

      public void teardown() {
      }
   }
}
