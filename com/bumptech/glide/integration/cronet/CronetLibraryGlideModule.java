package com.bumptech.glide.integration.cronet;

import android.content.Context;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.module.LibraryGlideModule;
import com.google.common.base.Supplier;
import java.io.InputStream;
import java.nio.ByteBuffer;
import org.chromium.net.CronetEngine;

public final class CronetLibraryGlideModule extends LibraryGlideModule {
   public void registerComponents(Context var1, Glide var2, Registry var3) {
      CronetRequestFactoryImpl var4 = new CronetRequestFactoryImpl(new Supplier<CronetEngine>(this, var1) {
         final CronetLibraryGlideModule this$0;
         final Context val$context;

         {
            this.this$0 = var1;
            this.val$context = var2;
         }

         public CronetEngine get() {
            return CronetEngineSingleton.getSingleton(this.val$context);
         }
      });
      var3.replace(GlideUrl.class, InputStream.class, new ChromiumUrlLoader.StreamFactory(var4, (DataLogger)null));
      var3.prepend(GlideUrl.class, ByteBuffer.class, (ModelLoaderFactory)(new ChromiumUrlLoader.ByteBufferFactory(var4, (DataLogger)null)));
   }
}
