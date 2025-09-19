package com.bumptech.glide.integration.cronet;

import com.google.common.base.Supplier;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import org.chromium.net.CronetEngine;
import org.chromium.net.UrlRequest;

public final class CronetRequestFactoryImpl implements CronetRequestFactory {
   private final Supplier<CronetEngine> cronetEngineGetter;

   public CronetRequestFactoryImpl(Supplier<CronetEngine> var1) {
      this.cronetEngineGetter = var1;
   }

   public UrlRequest.Builder newRequest(String var1, int var2, Map<String, String> var3, UrlRequest.Callback var4) {
      UrlRequest.Builder var6 = ((CronetEngine)this.cronetEngineGetter.get()).newUrlRequestBuilder(var1, var4, new Executor(this) {
         final CronetRequestFactoryImpl this$0;

         {
            this.this$0 = var1;
         }

         public void execute(Runnable var1) {
            var1.run();
         }
      });
      var6.allowDirectExecutor();
      var6.setPriority(var2);
      Iterator var5 = var3.entrySet().iterator();

      while(var5.hasNext()) {
         Map.Entry var7 = (Map.Entry)var5.next();
         String var8 = (String)var7.getKey();
         if (!"Accept-Encoding".equalsIgnoreCase(var8) && !"User-Agent".equalsIgnoreCase(var8)) {
            var6.addHeader(var8, (String)var7.getValue());
         }
      }

      return var6;
   }
}
