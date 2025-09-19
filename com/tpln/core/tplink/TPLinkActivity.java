package com.tpln.core.tplink;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.core.utils.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\"\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0014J\u0012\u0010\u000e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"Lcom/tpln/core/tplink/TPLinkActivity;", "Landroid/app/Activity;", "()V", "fromUrl", "", "handleUrl", "", "it", "Landroid/content/Intent;", "onActivityResult", "requestCode", "", "resultCode", "data", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "openUri", "url", "Landroid/net/Uri;", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TPLinkActivity extends Activity {
   private String fromUrl;

   private final void handleUrl(Intent var1) {
      Uri var3 = var1.getData();
      if (var3 != null) {
         this.fromUrl = var1.getStringExtra("fromUrl");
         StringBuilder var4 = new StringBuilder();
         var4.append("handleUrl==toUrl=");
         var4.append(var3);
         var4.append("==fromUrl=");
         var4.append(this.fromUrl);
         L.el("tplink", var4.toString());
         if (TPLinkUtilsKt.isRightProtocal(var3.toString())) {
            this.openUri(var3);
            CharSequence var5 = (CharSequence)this.fromUrl;
            boolean var2;
            if (var5 != null && var5.length() != 0) {
               var2 = false;
            } else {
               var2 = true;
            }

            if (var2 || !TPLinkUtilsKt.isRightProtocal(this.fromUrl)) {
               this.finish();
            }
         }

      }
   }

   private final void openUri(Uri var1) {
      String var3 = var1.getHost();
      String var4 = var1.getPath();
      String var2 = var1.getQueryParameter("params");
      StringBuilder var5 = new StringBuilder();
      var5.append("openUri==scheme=");
      var5.append(var1.getScheme());
      var5.append("==host=");
      var5.append(var3);
      var5.append("==path=");
      var5.append(var4);
      var5.append("==params=");
      var5.append(var2);
      L.el("tplink", var5.toString());
      ARouter var6 = ARouter.getInstance();
      StringBuilder var7 = new StringBuilder();
      var7.append('/');
      var7.append(var3);
      var7.append(var4);
      Postcard var8 = var6.build(var7.toString());
      if (var8 != null) {
         var8 = var8.withString("tplink_params", var2);
         if (var8 != null) {
            var8.navigation((Activity)this, 1000);
         }
      }

   }

   protected void onActivityResult(int var1, int var2, Intent var3) {
      super.onActivityResult(var1, var2, var3);
      if (var1 == 1000) {
         String var4 = this.fromUrl;
         if (var4 != null) {
            TPLinkUtilsKt.jumpOtherApp$default(var4, (String)null, 2, (Object)null);
            this.finish();
         }
      }

   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.setTheme(16973840);
      Intent var2 = this.getIntent();
      Intrinsics.checkNotNullExpressionValue(var2, "intent");
      this.handleUrl(var2);
   }
}
