package com.bumptech.glide.load.model.stream;

import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.UrlUriLoader;
import java.io.InputStream;

@Deprecated
public class HttpUriLoader extends UrlUriLoader<InputStream> {
   public HttpUriLoader(ModelLoader<GlideUrl, InputStream> var1) {
      super(var1);
   }

   @Deprecated
   public static class Factory extends UrlUriLoader.StreamFactory {
   }
}
