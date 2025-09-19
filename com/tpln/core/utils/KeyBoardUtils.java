package com.tpln.core.utils;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u000f"},
   d2 = {"Lcom/tpln/core/utils/KeyBoardUtils;", "", "()V", "closeKeyboard", "", "view", "Landroid/view/View;", "editTextAble", "editable", "", "forceToUseSougouInput", "isOpen", "mEditText", "Landroid/widget/EditText;", "openKeyboard", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class KeyBoardUtils {
   public static final KeyBoardUtils INSTANCE = new KeyBoardUtils();

   private KeyBoardUtils() {
   }

   public final void closeKeyboard(View var1) {
      Intrinsics.checkNotNullParameter(var1, "view");
      Object var2 = var1.getContext().getSystemService("input_method");
      Objects.requireNonNull(var2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
      ((InputMethodManager)var2).hideSoftInputFromWindow(var1.getWindowToken(), 0);
   }

   public final void editTextAble(View var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "view");
      if (!var2) {
         var1.setFocusable(false);
         var1.setFocusableInTouchMode(false);
         var1.setClickable(false);
      } else {
         var1.setFocusable(true);
         var1.setFocusableInTouchMode(true);
         var1.setClickable(true);
      }

   }

   public final void forceToUseSougouInput() {
   }

   public final boolean isOpen(EditText var1) {
      Intrinsics.checkNotNullParameter(var1, "mEditText");
      Object var2 = var1.getContext().getSystemService("input_method");
      Objects.requireNonNull(var2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
      return ((InputMethodManager)var2).isActive();
   }

   public final void openKeyboard(View var1) {
      Intrinsics.checkNotNullParameter(var1, "view");
      Object var2 = var1.getContext().getSystemService("input_method");
      Objects.requireNonNull(var2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
      ((InputMethodManager)var2).showSoftInput(var1, 0);
   }
}
