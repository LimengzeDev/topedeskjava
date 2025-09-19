package com.tpln.core.base.widget.actionbar;

import android.app.Application;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tpln.core.R;
import com.tpln.core.exts.StringKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ViewUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(
   d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001!BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u0015\u001a\u00020\rJ\u0006\u0010\u0016\u001a\u00020\u0011J\u0006\u0010\u0017\u001a\u00020\u0011J\u0006\u0010\u0018\u001a\u00020\u0011J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u0010\u0010 \u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""},
   d2 = {"Lcom/tpln/core/base/widget/actionbar/TpActionBar;", "", "headerContent", "Landroid/view/ViewGroup;", "title", "", "leftText", "leftIcon", "Landroid/graphics/drawable/Drawable;", "rightText", "rightIcon", "(Landroid/view/ViewGroup;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "header", "Landroid/view/View;", "leftImageView", "Landroid/widget/ImageView;", "leftTextView", "Landroid/widget/TextView;", "rightImageView", "rightTextView", "titleTextView", "get", "getLeftBackView", "getRightView", "getTitleView", "gone", "", "onLeftBackClick", "onClickListener", "Landroid/view/View$OnClickListener;", "onLeftIconClick", "onRightClick", "onRightIconClick", "Builder", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TpActionBar {
   private View header;
   private ImageView leftImageView;
   private TextView leftTextView;
   private ImageView rightImageView;
   private TextView rightTextView;
   private TextView titleTextView;

   public TpActionBar(ViewGroup var1, String var2, String var3, Drawable var4, String var5, Drawable var6) {
      Intrinsics.checkNotNullParameter(var1, "headerContent");
      super();
      View var7 = ViewUtilsKt.inflateView(R.layout.action_bar, var1);
      this.header = var7;
      var7 = var7.findViewById(R.id.tv_left);
      Intrinsics.checkNotNullExpressionValue(var7, "header.findViewById(R.id.tv_left)");
      this.leftTextView = (TextView)var7;
      var7 = this.header.findViewById(R.id.icon_left);
      Intrinsics.checkNotNullExpressionValue(var7, "header.findViewById(R.id.icon_left)");
      this.leftImageView = (ImageView)var7;
      var7 = this.header.findViewById(R.id.tv_title);
      Intrinsics.checkNotNullExpressionValue(var7, "header.findViewById(R.id.tv_title)");
      this.titleTextView = (TextView)var7;
      var7 = this.header.findViewById(R.id.tv_right);
      Intrinsics.checkNotNullExpressionValue(var7, "header.findViewById(R.id.tv_right)");
      this.rightTextView = (TextView)var7;
      var7 = this.header.findViewById(R.id.icon_right);
      Intrinsics.checkNotNullExpressionValue(var7, "header.findViewById(R.id.icon_right)");
      this.rightImageView = (ImageView)var7;
      ViewKt.setNotNullText(this.leftTextView, var3);
      ViewKt.setNotNullText(this.titleTextView, var2);
      ViewKt.setNotNullText(this.rightTextView, var5);
      if (var4 != null) {
         this.leftImageView.setImageDrawable(var4);
      }

      if (var6 != null) {
         this.rightImageView.setImageDrawable(var6);
      }

   }

   // $FF: synthetic method
   public TpActionBar(ViewGroup var1, String var2, String var3, Drawable var4, String var5, Drawable var6, int var7, DefaultConstructorMarker var8) {
      if ((var7 & 2) != 0) {
         var2 = StringKt.empty(StringCompanionObject.INSTANCE);
      }

      if ((var7 & 4) != 0) {
         var3 = StringKt.empty(StringCompanionObject.INSTANCE);
      }

      if ((var7 & 8) != 0) {
         var4 = null;
      }

      if ((var7 & 16) != 0) {
         var5 = StringKt.empty(StringCompanionObject.INSTANCE);
      }

      if ((var7 & 32) != 0) {
         var6 = null;
      }

      this(var1, var2, var3, var4, var5, var6);
   }

   public final View get() {
      return this.header;
   }

   public final TextView getLeftBackView() {
      return this.leftTextView;
   }

   public final TextView getRightView() {
      return this.rightTextView;
   }

   public final TextView getTitleView() {
      return this.titleTextView;
   }

   public final void gone() {
      ViewKt.gone(this.header);
   }

   public final TpActionBar onLeftBackClick(View.OnClickListener var1) {
      this.leftTextView.setOnClickListener(var1);
      return this;
   }

   public final TpActionBar onLeftIconClick(View.OnClickListener var1) {
      this.leftImageView.setOnClickListener(var1);
      return this;
   }

   public final TpActionBar onRightClick(View.OnClickListener var1) {
      this.rightTextView.setOnClickListener(var1);
      return this;
   }

   public final TpActionBar onRightIconClick(View.OnClickListener var1) {
      this.rightImageView.setOnClickListener(var1);
      return this;
   }

   @Metadata(
      d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0007\u001a\u00020\u00002\b\b\u0001\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0006J\u0018\u0010\t\u001a\u00020\u00002\b\b\u0001\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0006J\u0016\u0010\f\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0006J\u0018\u0010\u000f\u001a\u00020\u00002\b\b\u0001\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0006J\u0016\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0018J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"},
      d2 = {"Lcom/tpln/core/base/widget/actionbar/TpActionBar$Builder;", "", "headerContent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "leftClick", "Landroid/view/View$OnClickListener;", "leftIcon", "Landroid/graphics/drawable/Drawable;", "leftIcon2", "leftIcon2Click", "leftIconClick", "leftText", "", "rightClick", "rightIcon", "rightIconClick", "rightText", "title", "titleCustomerView", "Landroid/view/View;", "build", "Lcom/tpln/core/base/widget/actionbar/TpActionBar;", "resId", "", "click", "text", "titleCustomer", "titleView", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Builder {
      private final ViewGroup headerContent;
      private View.OnClickListener leftClick;
      private Drawable leftIcon;
      private Drawable leftIcon2;
      private View.OnClickListener leftIcon2Click;
      private View.OnClickListener leftIconClick;
      private String leftText;
      private View.OnClickListener rightClick;
      private Drawable rightIcon;
      private View.OnClickListener rightIconClick;
      private String rightText;
      private String title;
      private View titleCustomerView;

      public Builder(ViewGroup var1) {
         Intrinsics.checkNotNullParameter(var1, "headerContent");
         super();
         this.headerContent = var1;
         this.title = StringKt.empty(StringCompanionObject.INSTANCE);
         this.rightText = StringKt.empty(StringCompanionObject.INSTANCE);
         this.leftText = StringKt.empty(StringCompanionObject.INSTANCE);
      }

      public final TpActionBar build() {
         return (new TpActionBar(this.headerContent, this.title, this.leftText, this.leftIcon, this.rightText, this.rightIcon)).onLeftBackClick(this.leftClick).onRightClick(this.rightClick).onLeftIconClick(this.leftIconClick).onRightIconClick(this.rightIconClick);
      }

      public final Builder leftIcon(int var1, View.OnClickListener var2) {
         Drawable var5;
         label12: {
            Intrinsics.checkNotNullParameter(var2, "click");
            this.leftIconClick = var2;
            Application var3 = AppManagerKt.getApplication();
            if (var3 != null) {
               Resources var4 = var3.getResources();
               if (var4 != null) {
                  var5 = var4.getDrawable(var1);
                  break label12;
               }
            }

            var5 = null;
         }

         this.leftIcon = var5;
         return this;
      }

      public final Builder leftIcon2(int var1, View.OnClickListener var2) {
         Drawable var5;
         label12: {
            Intrinsics.checkNotNullParameter(var2, "click");
            this.leftIcon2Click = var2;
            Application var3 = AppManagerKt.getApplication();
            if (var3 != null) {
               Resources var4 = var3.getResources();
               if (var4 != null) {
                  var5 = var4.getDrawable(var1);
                  break label12;
               }
            }

            var5 = null;
         }

         this.leftIcon2 = var5;
         return this;
      }

      public final Builder leftText(String var1, View.OnClickListener var2) {
         Intrinsics.checkNotNullParameter(var1, "text");
         Intrinsics.checkNotNullParameter(var2, "click");
         this.leftClick = var2;
         this.leftText = var1;
         return this;
      }

      public final Builder rightIcon(int var1, View.OnClickListener var2) {
         Drawable var5;
         label12: {
            Intrinsics.checkNotNullParameter(var2, "click");
            Application var3 = AppManagerKt.getApplication();
            if (var3 != null) {
               Resources var4 = var3.getResources();
               if (var4 != null) {
                  var5 = var4.getDrawable(var1);
                  break label12;
               }
            }

            var5 = null;
         }

         this.rightIcon = var5;
         this.rightIconClick = var2;
         return this;
      }

      public final Builder rightText(String var1, View.OnClickListener var2) {
         Intrinsics.checkNotNullParameter(var1, "text");
         Intrinsics.checkNotNullParameter(var2, "click");
         this.rightText = var1;
         this.rightClick = var2;
         return this;
      }

      public final Builder title(int var1) {
         this.title = ResourceUtils.getString(var1);
         return this;
      }

      public final Builder titleCustomer(View var1) {
         Intrinsics.checkNotNullParameter(var1, "titleView");
         this.titleCustomerView = var1;
         return this;
      }
   }
}
