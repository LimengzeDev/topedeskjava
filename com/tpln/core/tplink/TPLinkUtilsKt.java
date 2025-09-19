package com.tpln.core.tplink;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u001a\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000¨\u0006\t"},
   d2 = {"TPLN", "", "isRightProtocal", "", "url", "jumpOtherApp", "", "toUrl", "fromUrl", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class TPLinkUtilsKt {
   private static final String TPLN = "tpln";

   public static final boolean isRightProtocal(String var0) {
      boolean var1;
      if (var0 != null && StringsKt.startsWith$default(var0, TPLN, false, 2, (Object)null)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final void jumpOtherApp(String var0, String var1) {
      if (isRightProtocal(var0)) {
         Intent var2 = (new Intent("android.intent.action.VIEW", Uri.parse(var0))).putExtra("fromUrl", var1);
         Intrinsics.checkNotNullExpressionValue(var2, "Intent(\n            Inte…Extra(\"fromUrl\", fromUrl)");
         Application var3 = AppManagerKt.getApplication();
         if (var3 != null) {
            var3.startActivity(var2);
         }
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("应用间跳转地址非法==toUrl=");
         var4.append(var0);
         var4.append("==");
         L.el("tplink", var4.toString());
      }

   }

   // $FF: synthetic method
   public static void jumpOtherApp$default(String var0, String var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = null;
      }

      jumpOtherApp(var0, var1);
   }
}
