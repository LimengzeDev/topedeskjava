package com.tpln.desktop_login.view;

import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"},
   d2 = {"Lcom/tpln/desktop_login/view/SoftKeyBoardListener;", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "(Landroidx/appcompat/app/AppCompatActivity;)V", "onSoftKeyBoardChangeListener", "Lcom/tpln/desktop_login/view/SoftKeyBoardListener$OnSoftKeyBoardChangeListener;", "rootView", "Landroid/view/View;", "rootViewVisibleHeight", "", "getRootViewVisibleHeight", "()I", "setRootViewVisibleHeight", "(I)V", "setOnSoftKeyBoardChangeListener", "", "OnSoftKeyBoardChangeListener", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SoftKeyBoardListener {
   private OnSoftKeyBoardChangeListener onSoftKeyBoardChangeListener;
   private final View rootView;
   private int rootViewVisibleHeight;

   // $FF: synthetic method
   public static void $r8$lambda$VzCNAQRfx2SI7QrPdkKmRAhBryU(SoftKeyBoardListener var0) {
      _init_$lambda$0(var0);
   }

   public SoftKeyBoardListener(AppCompatActivity var1) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      super();
      View var2 = var1.getWindow().getDecorView();
      Intrinsics.checkNotNullExpressionValue(var2, "activity.window.decorView");
      this.rootView = var2;
      var2.getViewTreeObserver().addOnGlobalLayoutListener(new SoftKeyBoardListener$$ExternalSyntheticLambda0(this));
   }

   private static final void _init_$lambda$0(SoftKeyBoardListener var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Rect var3 = new Rect();
      var0.rootView.getWindowVisibleDisplayFrame(var3);
      int var1 = var3.height();
      StringBuilder var4 = new StringBuilder();
      var4.append("");
      var4.append(var1);
      String var5 = var4.toString();
      System.out.println(var5);
      int var2 = var0.rootViewVisibleHeight;
      if (var2 == 0) {
         var0.rootViewVisibleHeight = var1;
      } else if (var2 != var1) {
         OnSoftKeyBoardChangeListener var6;
         if (var2 - var1 > 200) {
            var6 = var0.onSoftKeyBoardChangeListener;
            if (var6 != null) {
               var6.keyBoardShow(var2 - var1);
            }

            var0.rootViewVisibleHeight = var1;
         } else {
            if (var1 - var2 > 200) {
               var6 = var0.onSoftKeyBoardChangeListener;
               if (var6 != null) {
                  var6.keyBoardHide(var1 - var2);
               }

               var0.rootViewVisibleHeight = var1;
            }

         }
      }
   }

   public final int getRootViewVisibleHeight() {
      return this.rootViewVisibleHeight;
   }

   public final void setOnSoftKeyBoardChangeListener(OnSoftKeyBoardChangeListener var1) {
      this.onSoftKeyBoardChangeListener = var1;
   }

   public final void setRootViewVisibleHeight(int var1) {
      this.rootViewVisibleHeight = var1;
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"},
      d2 = {"Lcom/tpln/desktop_login/view/SoftKeyBoardListener$OnSoftKeyBoardChangeListener;", "", "keyBoardHide", "", "height", "", "keyBoardShow", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public interface OnSoftKeyBoardChangeListener {
      void keyBoardHide(int var1);

      void keyBoardShow(int var1);
   }
}
