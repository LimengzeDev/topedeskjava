package com.bumptech.glide.integration.volley;

import android.content.Context;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.module.GlideModule;
import java.io.InputStream;

@Deprecated
public class VolleyGlideModule implements GlideModule {
   public void applyOptions(Context var1, GlideBuilder var2) {
   }

   public void registerComponents(Context var1, Glide var2, Registry var3) {
      var3.replace(GlideUrl.class, InputStream.class, new VolleyUrlLoader.Factory(var1));
   }
}
