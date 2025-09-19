package com.tpln.core.base.widget.bottom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u001a\u001a\u00020\u001bH\u0002J\u0006\u0010\u001c\u001a\u00020\u001bJ\u000e\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\"J\b\u0010#\u001a\u00020\u001bH\u0002R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006$"},
   d2 = {"Lcom/tpln/core/base/widget/bottom/BottomView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defaultResId", "defaultTextColorResId", "imageView", "Landroid/widget/ImageView;", "isPress", "", "llParent", "pressResId", "pressTextColorResId", "textView", "Landroid/widget/TextView;", "uniquely", "getUniquely", "()Ljava/lang/Integer;", "setUniquely", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "changeStatus", "", "recoverStatus", "setContent", "bottomViewBuilder", "Lcom/tpln/core/base/widget/bottom/BottomViewBuilder;", "setItemClickListener", "listener", "Landroid/view/View$OnClickListener;", "showFooterImage", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class BottomView extends LinearLayout {
   private int defaultResId;
   private int defaultTextColorResId;
   private ImageView imageView;
   private boolean isPress;
   private LinearLayout llParent;
   private int pressResId;
   private int pressTextColorResId;
   private TextView textView;
   private Integer uniquely;

   // $FF: synthetic method
   public static void $r8$lambda$iE2pZDr8IQXyqj16Q_vLphF4TnE/* $FF was: $r8$lambda$iE2pZDr8IQXyqj16Q-vLphF4TnE*/(BottomView var0, View.OnClickListener var1, View var2) {
      setItemClickListener$lambda-1(var0, var1, var2);
   }

   public BottomView(Context var1, AttributeSet var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1, var2, var3);
      View var4 = View.inflate(var1, R.layout.view_tab_footer, (ViewGroup)null);
      this.llParent = (LinearLayout)var4.findViewById(R.id.ll_view_tab_footer_icon);
      this.imageView = (ImageView)var4.findViewById(R.id.iv_view_tab_footer_icon);
      this.textView = (TextView)var4.findViewById(R.id.tv_view_tab_footer_content);
      this.addView(var4);
   }

   // $FF: synthetic method
   public BottomView(Context var1, AttributeSet var2, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      this(var1, var2, var3);
   }

   private final void changeStatus() {
      this.isPress ^= true;
      this.showFooterImage();
   }

   private static final void setItemClickListener$lambda_1/* $FF was: setItemClickListener$lambda-1*/(BottomView var0, View.OnClickListener var1, View var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      if (!var0.isPress) {
         var0.changeStatus();
         if (var1 != null) {
            var1.onClick((View)var0);
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var2);
   }

   private final void showFooterImage() {
      ImageView var1;
      TextView var2;
      if (this.isPress) {
         if (this.pressResId != 0) {
            var1 = this.imageView;
            if (var1 != null) {
               var1.setBackground(this.getContext().getResources().getDrawable(this.pressResId));
            }
         }

         if (this.pressTextColorResId != 0) {
            var2 = this.textView;
            if (var2 != null) {
               var2.setTextColor(this.getContext().getResources().getColor(this.pressTextColorResId));
            }
         }
      } else {
         if (this.defaultResId != 0) {
            var1 = this.imageView;
            if (var1 != null) {
               var1.setBackground(this.getContext().getResources().getDrawable(this.defaultResId));
            }
         }

         if (this.defaultTextColorResId != 0) {
            var2 = this.textView;
            if (var2 != null) {
               var2.setTextColor(this.getContext().getResources().getColor(this.defaultTextColorResId));
            }
         }
      }

   }

   public final Integer getUniquely() {
      return this.uniquely;
   }

   public final void recoverStatus() {
      boolean var1 = this.isPress;
      this.isPress = false;
      if (var1) {
         this.showFooterImage();
      }

   }

   public final void setContent(BottomViewBuilder var1) {
      Intrinsics.checkNotNullParameter(var1, "bottomViewBuilder");
      TextView var2 = this.textView;
      if (var2 != null) {
         var2.setText((CharSequence)var1.getText());
      }

      this.defaultResId = var1.getDefaultResId();
      this.pressResId = var1.getPressResId();
      this.defaultTextColorResId = var1.getDefaultTextColorResId();
      this.pressTextColorResId = var1.getPressTextColorResId();
      this.showFooterImage();
   }

   public final void setItemClickListener(View.OnClickListener var1) {
      LinearLayout var2 = this.llParent;
      if (var2 != null) {
         var2.setOnClickListener(new BottomView$$ExternalSyntheticLambda0(this, var1));
      }

   }

   public final void setUniquely(Integer var1) {
      this.uniquely = var1;
   }
}
