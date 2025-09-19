package com.tpln.core.utils;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.base.widget.bottom.BottomView;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tH&J\u001a\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u000bH&J\b\u0010\f\u001a\u00020\rH&J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¨\u0006\u0012"},
   d2 = {"Lcom/tpln/core/utils/BottomViewController;", "Lcom/tpln/core/utils/FooterController;", "addFooterView", "", "view", "Lcom/tpln/core/base/widget/bottom/BottomView;", "index", "", "addFooterViews", "", "bottomClick", "Lkotlin/Function2;", "getContext", "Landroid/content/Context;", "getFooterLayoutId", "", "getFooterView", "Landroid/view/View;", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface BottomViewController extends FooterController {
   List<BottomView> addFooterViews();

   Function2<BottomView, Integer, Unit> bottomClick();

   Context getContext();

   Void getFooterLayoutId();

   View getFooterView();

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      // $FF: synthetic method
      public static void $r8$lambda$wZFD27QQagNpBnUg03WK024T9k4(BottomViewController var0, int var1, View var2) {
         addFooterView$lambda-1(var0, var1, var2);
      }

      private static void addFooterView(BottomViewController var0, BottomView var1, int var2) {
         var1.setItemClickListener(new BottomViewController$DefaultImpls$$ExternalSyntheticLambda0(var0, var2));
      }

      private static void addFooterView$lambda_1/* $FF was: addFooterView$lambda-1*/(BottomViewController var0, int var1, View var2) {
         Intrinsics.checkNotNullParameter(var0, "this$0");
         Function2 var3 = var0.bottomClick();
         if (var2 != null) {
            var3.invoke((BottomView)var2, var1);
            SensorsDataAutoTrackHelper.trackViewOnClick(var2);
         } else {
            NullPointerException var4 = new NullPointerException("null cannot be cast to non-null type com.tpln.core.base.widget.bottom.BottomView");
            SensorsDataAutoTrackHelper.trackViewOnClick(var2);
            throw var4;
         }
      }

      public static Void getFooterLayoutId(BottomViewController var0) {
         return null;
      }

      public static View getFooterView(BottomViewController var0) {
         List var3 = var0.addFooterViews();
         LinearLayout var2 = new LinearLayout(var0.getContext());
         var2.setLayoutParams((ViewGroup.LayoutParams)(new LinearLayout.LayoutParams(-1, -2, 1.0F)));
         var2.setGravity(1);
         Iterator var5 = ((Iterable)var3).iterator();

         for(int var1 = 0; var5.hasNext(); ++var1) {
            Object var4 = var5.next();
            if (var1 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            BottomView var6 = (BottomView)var4;
            addFooterView(var0, var6, var1);
            var2.addView((View)var6);
         }

         return (View)var2;
      }
   }
}
