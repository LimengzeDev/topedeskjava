package com.tpln.view.utils;

import android.app.Activity;
import android.content.Context;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.tpln.view.R;
import com.tpln.view.dialog.CommonTipsDialog;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"},
   d2 = {"Lcom/tpln/view/utils/GkInterruptCallback;", "Lcom/alibaba/android/arouter/facade/callback/NavigationCallback;", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "getActivity", "()Landroid/app/Activity;", "onArrival", "", "postcard", "Lcom/alibaba/android/arouter/facade/Postcard;", "onFound", "onInterrupt", "onLost", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class GkInterruptCallback implements NavigationCallback {
   private final Activity activity;

   // $FF: synthetic method
   public static void $r8$lambda$85MKmCtTVQ81C6DFXgFoP5P4_ws(Postcard var0, GkInterruptCallback var1) {
      onInterrupt$lambda-0(var0, var1);
   }

   public GkInterruptCallback(Activity var1) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      super();
      this.activity = var1;
   }

   private static final void onInterrupt$lambda_0/* $FF was: onInterrupt$lambda-0*/(Postcard var0, GkInterruptCallback var1) {
      Intrinsics.checkNotNullParameter(var0, "$postcard");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      boolean var3 = Intrinsics.areEqual((Object)var0.getPath(), (Object)"/video/detail");
      CommonTipsDialog var4 = new CommonTipsDialog((Context)var1.activity, true, false, false, true, false, 44, (DefaultConstructorMarker)null);
      int var2;
      if (var3) {
         var2 = R.string.controll;
      } else {
         var2 = R.string.controll_book;
      }

      var4 = var4.setDes(var2);
      var4.setRightDes(R.string.all_right);
      var4.setRightClick((Function0)null);
      var4.show();
   }

   public final Activity getActivity() {
      return this.activity;
   }

   public void onArrival(Postcard var1) {
   }

   public void onFound(Postcard var1) {
   }

   public void onInterrupt(Postcard var1) {
      Intrinsics.checkNotNullParameter(var1, "postcard");
      this.activity.runOnUiThread(new GkInterruptCallback$$ExternalSyntheticLambda0(var1, this));
   }

   public void onLost(Postcard var1) {
   }
}
