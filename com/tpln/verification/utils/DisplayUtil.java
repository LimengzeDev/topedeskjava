package com.tpln.verification.utils;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\b¨\u0006\u000b"},
   d2 = {"Lcom/tpln/verification/utils/DisplayUtil;", "", "()V", "dip2px", "", "context", "Landroid/content/Context;", "dpValue", "", "px2dip", "pxValue", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class DisplayUtil {
   public static final DisplayUtil INSTANCE = new DisplayUtil();

   private DisplayUtil() {
   }

   public final int dip2px(Context var1, float var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      return (int)(var2 * var1.getResources().getDisplayMetrics().density + 0.5F);
   }

   public final int px2dip(Context var1, float var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      return (int)(var2 / var1.getResources().getDisplayMetrics().density + 0.5F);
   }
}
