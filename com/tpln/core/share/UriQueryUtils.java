package com.tpln.core.share;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\fR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
   d2 = {"Lcom/tpln/core/share/UriQueryUtils;", "", "()V", "TPLN_URI_LIST", "", "", "getSelfUri", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "getUsefulUri", "pos", "", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class UriQueryUtils {
   public static final UriQueryUtils INSTANCE = new UriQueryUtils();
   private static final List<String> TPLN_URI_LIST;

   static {
      List var0 = (List)(new ArrayList());
      var0.add("com.tpln.clauncher");
      var0.add("com.ReadApp.client");
      var0.add("com.tpln.ichinese");
      var0.add("com.tpln.textwins");
      var0.add("com.tpln.french");
      TPLN_URI_LIST = var0;
   }

   private UriQueryUtils() {
   }

   // $FF: synthetic method
   public static Uri getUsefulUri$default(UriQueryUtils var0, int var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = -1;
      }

      return var0.getUsefulUri(var1);
   }

   public final Uri getSelfUri(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      StringBuilder var2 = new StringBuilder();
      var2.append("content://");
      var2.append(var1.getPackageName());
      var2.append(".provider/tpln_shared_data");
      Uri var3 = Uri.parse(var2.toString());
      Intrinsics.checkNotNullExpressionValue(var3, "parse(\"content://${conte…ovider/tpln_shared_data\")");
      return var3;
   }

   public final Uri getUsefulUri(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("content://");
      var2.append((String)TPLN_URI_LIST.get(var1));
      var2.append(".provider/tpln_shared_data");
      Uri var3 = Uri.parse(var2.toString());
      Intrinsics.checkNotNullExpressionValue(var3, "parse(uri)");
      return var3;
   }
}
