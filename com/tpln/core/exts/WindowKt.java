package com.tpln.core.exts;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@Metadata(
   d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"},
   d2 = {"addOnGlobalLayoutListener", "", "Landroid/view/Window;", "hideSystemUI", "hideSystemUILater", "keepScreenOnOrOff", "isKeepOn", "", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class WindowKt {
   // $FF: synthetic method
   public static void $r8$lambda$Hmhk8YR6e9avQOOMSK_qos40SFc/* $FF was: $r8$lambda$Hmhk8YR6e9avQOOMSK-qos40SFc*/(Window var0, Ref.IntRef var1) {
      addOnGlobalLayoutListener$lambda-0(var0, var1);
   }

   public static final void addOnGlobalLayoutListener(Window var0) {
      Ref.IntRef var1 = new Ref.IntRef();
      var1.element = Integer.MIN_VALUE;
      if (var0 != null) {
         View var2 = var0.getDecorView();
         if (var2 != null) {
            ViewTreeObserver var3 = var2.getViewTreeObserver();
            if (var3 != null) {
               var3.addOnGlobalLayoutListener(new WindowKt$$ExternalSyntheticLambda0(var0, var1));
            }
         }
      }

   }

   private static final void addOnGlobalLayoutListener$lambda_0/* $FF was: addOnGlobalLayoutListener$lambda-0*/(Window var0, Ref.IntRef var1) {
      Intrinsics.checkNotNullParameter(var1, "$rootBottom");
      Rect var2 = new Rect();
      var0.getDecorView().getWindowVisibleDisplayFrame(var2);
      if (var1.element == Integer.MIN_VALUE) {
         var1.element = var2.bottom;
      } else {
         if (var2.bottom < var1.element) {
            var0.getDecorView().requestFocus();
         }

         hideSystemUILater(var0);
      }

   }

   public static final void hideSystemUI(Window var0) {
      View var1;
      if (var0 != null) {
         var1 = var0.getDecorView();
      } else {
         var1 = null;
      }

      if (var1 != null) {
         var1.setSystemUiVisibility(3846);
      }

   }

   public static final void hideSystemUILater(Window var0) {
      View var1;
      if (var0 != null) {
         var1 = var0.getDecorView();
      } else {
         var1 = null;
      }

      if (var1 != null) {
         var1.setSystemUiVisibility(5894);
      }

   }

   public static final void keepScreenOnOrOff(Window var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var1) {
         var0.addFlags(128);
      } else {
         var0.clearFlags(128);
      }

   }
}
