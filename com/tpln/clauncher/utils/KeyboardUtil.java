package com.tpln.clauncher.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0015\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"},
   d2 = {"Lcom/tpln/clauncher/utils/KeyboardUtil;", "", "()V", "LAST_SAVE_KEYBOARD_HEIGHT", "", "MAX_PANEL_HEIGHT", "MIN_PANEL_HEIGHT", "getMaxPanelHeight", "res", "Landroid/content/res/Resources;", "getMinPanelHeight", "hideKeyboard", "", "mActivity", "Landroid/app/Activity;", "view", "Landroid/view/View;", "isShowKeyboard", "", "context", "Landroid/content/Context;", "showKeyboard", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class KeyboardUtil {
   public static final KeyboardUtil INSTANCE = new KeyboardUtil();
   private static int LAST_SAVE_KEYBOARD_HEIGHT;
   private static int MAX_PANEL_HEIGHT;
   private static int MIN_PANEL_HEIGHT;

   private KeyboardUtil() {
   }

   private final int getMaxPanelHeight(Resources var1) {
      if (MAX_PANEL_HEIGHT == 0) {
         MAX_PANEL_HEIGHT = var1.getDimensionPixelSize(2131165820);
      }

      return MAX_PANEL_HEIGHT;
   }

   private final int getMinPanelHeight(Resources var1) {
      if (MIN_PANEL_HEIGHT == 0) {
         MIN_PANEL_HEIGHT = var1.getDimensionPixelSize(2131165821);
      }

      return MIN_PANEL_HEIGHT;
   }

   public final void hideKeyboard(Activity var1) {
      Intrinsics.checkNotNullParameter(var1, "mActivity");
      Object var2 = var1.getSystemService("input_method");
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
      ((InputMethodManager)var2).hideSoftInputFromWindow(var1.getWindow().getDecorView().getWindowToken(), 0);
   }

   public final void hideKeyboard(View var1) {
      Intrinsics.checkNotNullParameter(var1, "view");
      Object var2 = var1.getContext().getSystemService("input_method");
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
      InputMethodManager var3 = (InputMethodManager)var2;
      var1.clearFocus();
      var3.hideSoftInputFromWindow(var1.getWindowToken(), 0);
   }

   public final boolean isShowKeyboard(Context var1, View var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "view");
      Object var5 = var1.getSystemService("input_method");
      Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
      InputMethodManager var6 = (InputMethodManager)var5;
      IBinder var4 = var2.getWindowToken();
      boolean var3 = false;
      if (var6.hideSoftInputFromWindow(var4, 0)) {
         var6.showSoftInput(var2, 0);
         var3 = true;
      }

      return var3;
   }

   public final void showKeyboard(View var1) {
      if (var1 != null) {
         var1.requestFocus();
         Object var2 = var1.getContext().getSystemService("input_method");
         Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
         ((InputMethodManager)var2).showSoftInput(var1, 0);
      }

   }
}
