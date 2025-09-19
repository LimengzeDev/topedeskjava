package com.tpln.verification.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.verification.R;
import com.tpln.verification.utils.DisplayUtil;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(
   d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001<B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0006\u0010\u001e\u001a\u00020\u001dJ\b\u0010\u001f\u001a\u00020\u001dH\u0002J\b\u0010 \u001a\u00020\u001dH\u0002J\u0006\u0010!\u001a\u00020\u001dJ \u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u0016H\u0016J\u0010\u0010(\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u0016H\u0016J\u0006\u0010)\u001a\u00020\u001dJ\u000e\u0010*\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020\nH\u0002J\u000e\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020&J\u000e\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\nJ\u000e\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u000204J\u0016\u00105\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u00106\u001a\u00020\u001d2\u0006\u00107\u001a\u00020&H\u0002J\u0010\u00108\u001a\u00020\u001d2\u0006\u00107\u001a\u00020&H\u0002J\u0012\u00109\u001a\u00020\u001d2\b\u0010:\u001a\u0004\u0018\u00010;H\u0002R\u000e\u0010\f\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="},
   d2 = {"Lcom/tpln/verification/widget/DragImageView;", "Landroid/widget/FrameLayout;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animeTime", "block", "Landroid/graphics/Bitmap;", "cover", "dragListenner", "Lcom/tpln/verification/widget/DragImageView$DragListenner;", "flashTime", "resetRun", "Ljava/lang/Runnable;", "sb", "Landroid/widget/SeekBar;", "showTipsTime", "timeTemp", "", "timeUse", "", "blockHideAnime", "", "fail", "flashShowAnime", "init", "ok", "onProgressChanged", "seekBar", "progress", "fromUser", "", "onStartTrackingTouch", "onStopTrackingTouch", "reset", "setDragListenner", "setLocation", "cover_wph", "cover_w", "setSBUnMove", "isMove", "setSbThumb", "id", "setTips", "tips", "", "setUp", "tips2ShowAnime", "isShow", "tipsShowAnime", "twinkleImage", "view", "Landroid/view/View;", "DragListenner", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class DragImageView extends FrameLayout implements SeekBar.OnSeekBarChangeListener {
   private final int animeTime;
   private Bitmap block;
   private Bitmap cover;
   private DragListenner dragListenner;
   private final int flashTime;
   private final Runnable resetRun;
   private SeekBar sb;
   private final int showTipsTime;
   private long timeTemp;
   private float timeUse;

   // $FF: synthetic method
   public static void $r8$lambda$8QAtLqwbHJMI4I9g_YxSp_2_QAY/* $FF was: $r8$lambda$8QAtLqwbHJMI4I9g_YxSp_2-QAY*/(DragImageView var0, int var1, ValueAnimator var2) {
      resetRun$lambda-1$lambda-0(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$9OR5yXyAwZXOIYQqEHsza9mEb5U(DragImageView var0, int var1, ValueAnimator var2) {
      reset$lambda-3(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$SBPLN5Nw_0zXSn9H6u0dNTCbV4w(DragImageView var0, View var1, ValueAnimator var2) {
      twinkleImage$lambda-4(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$gnLSv46MhRfgyM5agrw0TuO4tn0(DragImageView var0) {
      resetRun$lambda-1(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$uDliTTEJ2FciQj45OwZybISK4Zo(int var0, float var1, DragImageView var2) {
      setLocation$lambda-2(var0, var1, var2);
   }

   public DragImageView(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1);
      this.showTipsTime = 1500;
      this.animeTime = 333;
      this.flashTime = 800;
      this.resetRun = new DragImageView$$ExternalSyntheticLambda4(this);
      this.init();
   }

   public DragImageView(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "attrs");
      super(var1, var2);
      this.showTipsTime = 1500;
      this.animeTime = 333;
      this.flashTime = 800;
      this.resetRun = new DragImageView$$ExternalSyntheticLambda4(this);
      this.init();
   }

   public DragImageView(Context var1, AttributeSet var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "attrs");
      super(var1, var2, var3);
      this.showTipsTime = 1500;
      this.animeTime = 333;
      this.flashTime = 800;
      this.resetRun = new DragImageView$$ExternalSyntheticLambda4(this);
      this.init();
   }

   private final void blockHideAnime() {
      AlphaAnimation var1 = new AlphaAnimation(1.0F, 0.0F);
      var1.setDuration((long)this.animeTime);
      ImageView var2 = (ImageView)this.findViewById(R.id.drag_iv_block);
      Intrinsics.checkNotNull(var2);
      var2.setAnimation((Animation)var1);
      ImageView var3 = (ImageView)this.findViewById(R.id.drag_iv_block);
      Intrinsics.checkNotNull(var3);
      var3.setVisibility(8);
   }

   private final void flashShowAnime() {
      TranslateAnimation var1 = new TranslateAnimation(1, 1.0F, 1, -1.0F, 1, 0.0F, 1, 0.0F);
      var1.setDuration((long)this.flashTime);
      View var2 = this.findViewById(R.id.drag_v_flash);
      Intrinsics.checkNotNull(var2);
      var2.setAnimation((Animation)var1);
      var2 = this.findViewById(R.id.drag_v_flash);
      Intrinsics.checkNotNull(var2);
      var2.setVisibility(0);
      var1.setAnimationListener((Animation.AnimationListener)(new Animation.AnimationListener(this) {
         final DragImageView this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animation var1) {
            Intrinsics.checkNotNullParameter(var1, "animation");
            View var2 = this.this$0.findViewById(R.id.drag_v_flash);
            Intrinsics.checkNotNull(var2);
            var2.setVisibility(8);
         }

         public void onAnimationRepeat(Animation var1) {
            Intrinsics.checkNotNullParameter(var1, "animation");
         }

         public void onAnimationStart(Animation var1) {
            Intrinsics.checkNotNullParameter(var1, "animation");
         }
      }));
   }

   private final void init() {
      View.inflate(this.getContext(), R.layout.drag_view, (ViewGroup)this);
      DiyStyleTextView var2 = (DiyStyleTextView)this.findViewById(R.id.drag_tv_tips);
      Intrinsics.checkNotNull(var2);
      Application var3 = AppManagerKt.getApplication();
      String var1 = null;
      if (var3 != null) {
         Resources var5 = var3.getResources();
         if (var5 != null) {
            var1 = var5.getString(R.string.color_regex);
         }
      }

      var2.setColorRegex(Intrinsics.stringPlus(var1, "[\\d\\.%]+"), -569007);
      SeekBar var4 = (SeekBar)this.findViewById(R.id.drag_sb);
      this.sb = var4;
      Intrinsics.checkNotNull(var4);
      var4.setMax(this.getContext().getResources().getDisplayMetrics().widthPixels);
      var4 = this.sb;
      Intrinsics.checkNotNull(var4);
      var4.setOnSeekBarChangeListener((SeekBar.OnSeekBarChangeListener)this);
      this.reset();
   }

   private static final void reset$lambda_3/* $FF was: reset$lambda-3*/(DragImageView var0, int var1, ValueAnimator var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Object var5 = var2.getAnimatedValue();
      Objects.requireNonNull(var5, "null cannot be cast to non-null type kotlin.Float");
      float var3 = (Float)var5;
      SeekBar var4 = var0.sb;
      Intrinsics.checkNotNull(var4);
      var4.setProgress((int)((float)var1 * var3));
   }

   private static final void resetRun$lambda_1/* $FF was: resetRun$lambda-1*/(DragImageView var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.tipsShowAnime(false);
      var0.tips2ShowAnime(true);
      SeekBar var2 = var0.sb;
      Intrinsics.checkNotNull(var2);
      var2.setEnabled(true);
      var2 = var0.sb;
      Intrinsics.checkNotNull(var2);
      int var1 = var2.getProgress();
      ValueAnimator var3 = ValueAnimator.ofFloat(new float[]{1.0F, 0.0F});
      var3.setDuration((long)var0.animeTime).start();
      var3.addUpdateListener(new DragImageView$$ExternalSyntheticLambda0(var0, var1));
   }

   private static final void resetRun$lambda_1$lambda_0/* $FF was: resetRun$lambda-1$lambda-0*/(DragImageView var0, int var1, ValueAnimator var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Object var4 = var2.getAnimatedValue();
      Objects.requireNonNull(var4, "null cannot be cast to non-null type kotlin.Float");
      float var3 = (Float)var4;
      SeekBar var5 = var0.sb;
      Intrinsics.checkNotNull(var5);
      var5.setProgress((int)((float)var1 * var3));
      var0.setSbThumb(R.drawable.drag_btn_n);
      var5 = var0.sb;
      Intrinsics.checkNotNull(var5);
      var5.setProgressDrawable(var0.getContext().getResources().getDrawable(R.drawable.drag_seek_progress));
   }

   private final void setLocation(float var1, int var2) {
      this.post(new DragImageView$$ExternalSyntheticLambda3(var2, var1, this));
   }

   private static final void setLocation$lambda_2/* $FF was: setLocation$lambda-2*/(int var0, float var1, DragImageView var2) {
      Intrinsics.checkNotNullParameter(var2, "this$0");
      float var3 = (float)var0;
      var0 = (int)(var3 / var1);
      FrameLayout var4 = (FrameLayout)var2.findViewById(R.id.drag_fl_content);
      Intrinsics.checkNotNull(var4);
      ViewGroup.LayoutParams var10 = var4.getLayoutParams();
      DisplayUtil var5 = DisplayUtil.INSTANCE;
      Context var6 = var2.getContext();
      Intrinsics.checkNotNullExpressionValue(var6, "context");
      var10.width = var5.dip2px(var6, var3);
      DisplayUtil var8 = DisplayUtil.INSTANCE;
      Context var7 = var2.getContext();
      Intrinsics.checkNotNullExpressionValue(var7, "context");
      var10.height = var8.dip2px(var7, (float)var0);
      FrameLayout var9 = (FrameLayout)var2.findViewById(R.id.drag_fl_content);
      Intrinsics.checkNotNull(var9);
      var9.setLayoutParams(var10);
   }

   private final void tips2ShowAnime(boolean var1) {
      TextView var4 = (TextView)this.findViewById(R.id.drag_tv_tips2);
      Intrinsics.checkNotNull(var4);
      int var2 = var4.getVisibility();
      byte var3 = 0;
      byte var6;
      if (var2 == 0) {
         var6 = 1;
      } else {
         var6 = 0;
      }

      if (var6 != var1) {
         AlphaAnimation var7 = new AlphaAnimation((float)(var1 ^ 1), (float)var1);
         var7.setDuration((long)this.animeTime);
         TextView var5 = (TextView)this.findViewById(R.id.drag_tv_tips2);
         Intrinsics.checkNotNull(var5);
         var5.setAnimation((Animation)var7);
         var4 = (TextView)this.findViewById(R.id.drag_tv_tips2);
         Intrinsics.checkNotNull(var4);
         if (var1 != 0) {
            var1 = var3;
         } else {
            var1 = 8;
         }

         var4.setVisibility(var1);
      }
   }

   private final void tipsShowAnime(boolean var1) {
      DiyStyleTextView var7 = (DiyStyleTextView)this.findViewById(R.id.drag_tv_tips);
      Intrinsics.checkNotNull(var7);
      int var5 = var7.getVisibility();
      byte var4 = 0;
      boolean var6;
      if (var5 == 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var6 != var1) {
         float var2;
         if (var1) {
            var2 = 1.0F;
         } else {
            var2 = 0.0F;
         }

         float var3;
         if (var1) {
            var3 = 0.0F;
         } else {
            var3 = 1.0F;
         }

         TranslateAnimation var8 = new TranslateAnimation(1, 0.0F, 1, 0.0F, 1, var2, 1, var3);
         var8.setDuration((long)this.animeTime);
         var7 = (DiyStyleTextView)this.findViewById(R.id.drag_tv_tips);
         Intrinsics.checkNotNull(var7);
         var7.setAnimation((Animation)var8);
         var7 = (DiyStyleTextView)this.findViewById(R.id.drag_tv_tips);
         Intrinsics.checkNotNull(var7);
         if (!var1) {
            var4 = 8;
         }

         var7.setVisibility(var4);
      }
   }

   private final void twinkleImage(View var1) {
      ValueAnimator var2 = ValueAnimator.ofFloat(new float[]{0.0F, 1.0F});
      var2.setTarget(var1);
      var2.setInterpolator((TimeInterpolator)(new LinearInterpolator()));
      var2.setDuration((long)this.showTipsTime).start();
      var2.addUpdateListener(new DragImageView$$ExternalSyntheticLambda2(this, var1));
   }

   private static final void twinkleImage$lambda_4/* $FF was: twinkleImage$lambda-4*/(DragImageView var0, View var1, ValueAnimator var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Object var5 = var2.getAnimatedValue();
      Objects.requireNonNull(var5, "null cannot be cast to non-null type kotlin.Float");
      float var3 = (Float)var5;
      int var4 = (int)((float)var0.showTipsTime * var3);
      if (var4 < 125) {
         Intrinsics.checkNotNull(var1);
         var1.setVisibility(4);
      } else if (var4 < 250) {
         Intrinsics.checkNotNull(var1);
         var1.setVisibility(0);
      } else if (var4 < 375) {
         Intrinsics.checkNotNull(var1);
         var1.setVisibility(4);
      } else {
         Intrinsics.checkNotNull(var1);
         var1.setVisibility(0);
      }

   }

   public void _$_clearFindViewByIdCache() {
   }

   public final void fail() {
      DiyStyleTextView var2 = (DiyStyleTextView)this.findViewById(R.id.drag_tv_tips);
      Intrinsics.checkNotNull(var2);
      Application var3 = AppManagerKt.getApplication();
      String var1 = null;
      if (var3 != null) {
         Resources var6 = var3.getResources();
         if (var6 != null) {
            var1 = var6.getString(R.string.image_fail_again);
         }
      }

      var2.setText((CharSequence)var1);
      this.tipsShowAnime(true);
      Handler var4 = this.getHandler();
      if (var4 != null) {
         var4.postDelayed(this.resetRun, (long)this.showTipsTime);
      }

      SeekBar var5 = this.sb;
      Intrinsics.checkNotNull(var5);
      var5.setEnabled(false);
      this.setSbThumb(R.drawable.drag_btn_error);
      var5 = this.sb;
      Intrinsics.checkNotNull(var5);
      var5.setProgressDrawable(this.getContext().getResources().getDrawable(R.drawable.drag_seek_progress_fail));
   }

   public final void ok() {
      Object var2;
      DiyStyleTextView var3;
      StringBuilder var4;
      Application var5;
      Resources var6;
      String var7;
      label21: {
         this.blockHideAnime();
         var3 = (DiyStyleTextView)this.findViewById(R.id.drag_tv_tips);
         Intrinsics.checkNotNull(var3);
         StringCompanionObject var1 = StringCompanionObject.INSTANCE;
         var4 = new StringBuilder();
         var5 = AppManagerKt.getApplication();
         var2 = null;
         if (var5 != null) {
            var6 = var5.getResources();
            if (var6 != null) {
               var7 = var6.getString(R.string.image_success_time);
               break label21;
            }
         }

         var7 = null;
      }

      var4.append(var7);
      var4.append("%.1f");
      var5 = AppManagerKt.getApplication();
      if (var5 == null) {
         var7 = (String)var2;
      } else {
         var6 = var5.getResources();
         if (var6 == null) {
            var7 = (String)var2;
         } else {
            var7 = var6.getString(R.string.image_success_count);
         }
      }

      var4.append(var7);
      var7 = String.format(var4.toString(), Arrays.copyOf(new Object[]{this.timeUse}, 1));
      Intrinsics.checkNotNullExpressionValue(var7, "java.lang.String.format(format, *args)");
      var3.setText((CharSequence)var7);
      this.tipsShowAnime(true);
      this.flashShowAnime();
      SeekBar var8 = this.sb;
      Intrinsics.checkNotNull(var8);
      var8.setEnabled(false);
      this.setSbThumb(R.drawable.drag_btn_success);
      var8 = this.sb;
      Intrinsics.checkNotNull(var8);
      var8.setProgressDrawable(this.getContext().getResources().getDrawable(R.drawable.drag_seek_progress_success));
   }

   public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "seekBar");
      ImageView var6 = (ImageView)this.findViewById(R.id.drag_iv_cover);
      Intrinsics.checkNotNull(var6);
      int var5 = var6.getMeasuredWidth();
      var6 = (ImageView)this.findViewById(R.id.drag_iv_block);
      Intrinsics.checkNotNull(var6);
      int var4 = var6.getMeasuredWidth();
      var6 = (ImageView)this.findViewById(R.id.drag_iv_block);
      Intrinsics.checkNotNull(var6);
      ViewGroup.LayoutParams var8 = var6.getLayoutParams();
      Objects.requireNonNull(var8, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
      ViewGroup.MarginLayoutParams var9 = (ViewGroup.MarginLayoutParams)var8;
      var9.leftMargin = (var5 - var4) * var2 / var1.getMax();
      ImageView var7 = (ImageView)this.findViewById(R.id.drag_iv_block);
      Intrinsics.checkNotNull(var7);
      var7.setLayoutParams((ViewGroup.LayoutParams)var9);
   }

   public void onStartTrackingTouch(SeekBar var1) {
      Intrinsics.checkNotNullParameter(var1, "seekBar");
      this.setSbThumb(R.drawable.drag_btn);
      var1 = this.sb;
      Intrinsics.checkNotNull(var1);
      var1.setProgressDrawable(this.getContext().getResources().getDrawable(R.drawable.drag_seek_progress));
      ImageView var2 = (ImageView)this.findViewById(R.id.drag_iv_block);
      Intrinsics.checkNotNull(var2);
      var2.setVisibility(0);
      var2 = (ImageView)this.findViewById(R.id.drag_iv_cover);
      Intrinsics.checkNotNull(var2);
      var2.setImageBitmap(this.cover);
      this.tips2ShowAnime(false);
      this.timeTemp = System.currentTimeMillis();
   }

   public void onStopTrackingTouch(SeekBar var1) {
      Intrinsics.checkNotNullParameter(var1, "seekBar");
      this.timeUse = (float)(System.currentTimeMillis() - this.timeTemp) / 1000.0F;
      DragListenner var5 = this.dragListenner;
      if (var5 != null) {
         Intrinsics.checkNotNull(var5);
         DisplayUtil var4 = DisplayUtil.INSTANCE;
         Context var3 = this.getContext();
         Intrinsics.checkNotNullExpressionValue(var3, "context");
         ImageView var6 = (ImageView)this.findViewById(R.id.drag_iv_cover);
         Intrinsics.checkNotNull(var6);
         int var2 = var6.getMeasuredWidth();
         var6 = (ImageView)this.findViewById(R.id.drag_iv_block);
         Intrinsics.checkNotNull(var6);
         var5.onDrag((double)var4.px2dip(var3, (float)(var2 - var6.getMeasuredWidth()) * 1.0F * (float)var1.getProgress() / (float)var1.getMax()));
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public final void reset() {
      SeekBar var2 = this.sb;
      Intrinsics.checkNotNull(var2);
      int var1 = var2.getProgress();
      if (var1 != 0) {
         ValueAnimator var3 = ValueAnimator.ofFloat(new float[]{1.0F, 0.0F});
         var3.setDuration((long)this.animeTime).start();
         var3.addUpdateListener(new DragImageView$$ExternalSyntheticLambda1(this, var1));
      }

      this.tipsShowAnime(false);
      this.tips2ShowAnime(true);
      var2 = this.sb;
      Intrinsics.checkNotNull(var2);
      var2.setEnabled(true);
      View var4 = this.findViewById(R.id.drag_v_flash);
      Intrinsics.checkNotNull(var4);
      var4.setVisibility(8);
      this.setSbThumb(R.drawable.drag_btn_n);
      var2 = this.sb;
      Intrinsics.checkNotNull(var2);
      var2.setProgressDrawable(this.getContext().getResources().getDrawable(R.drawable.drag_seek_progress));
      ImageView var5 = (ImageView)this.findViewById(R.id.drag_iv_block);
      Intrinsics.checkNotNull(var5);
      var5.setVisibility(0);
   }

   public final void setDragListenner(DragListenner var1) {
      Intrinsics.checkNotNullParameter(var1, "dragListenner");
      this.dragListenner = var1;
   }

   public final void setSBUnMove(boolean var1) {
      SeekBar var2 = this.sb;
      Intrinsics.checkNotNull(var2);
      var2.setEnabled(var1);
   }

   public final void setSbThumb(int var1) {
      Drawable var2 = this.getResources().getDrawable(var1);
      SeekBar var3 = this.sb;
      Intrinsics.checkNotNull(var3);
      var2.setBounds(var3.getThumb().getBounds());
      var3 = this.sb;
      Intrinsics.checkNotNull(var3);
      var3.setThumb(var2);
      SeekBar var4 = this.sb;
      Intrinsics.checkNotNull(var4);
      var4.setThumbOffset(0);
   }

   public final void setTips(String var1) {
      Intrinsics.checkNotNullParameter(var1, "tips");
      TextView var2 = (TextView)this.findViewById(R.id.drag_tv_tips2);
      Intrinsics.checkNotNull(var2);
      var2.setText((CharSequence)var1);
   }

   public final void setUp(Bitmap var1, Bitmap var2) {
      Intrinsics.checkNotNullParameter(var1, "cover");
      Intrinsics.checkNotNullParameter(var2, "block");
      this.cover = var1;
      this.block = var2;
      int var4 = var1.getWidth();
      int var3 = var1.getHeight();
      ImageView var5 = (ImageView)this.findViewById(R.id.drag_iv_cover);
      Intrinsics.checkNotNull(var5);
      ViewGroup.LayoutParams var8 = var5.getLayoutParams();
      DisplayUtil var7 = DisplayUtil.INSTANCE;
      Context var6 = this.getContext();
      Intrinsics.checkNotNullExpressionValue(var6, "context");
      var8.width = var7.dip2px(var6, (float)var4);
      var7 = DisplayUtil.INSTANCE;
      var6 = this.getContext();
      Intrinsics.checkNotNullExpressionValue(var6, "context");
      var8.height = var7.dip2px(var6, (float)var3);
      ImageView var9 = (ImageView)this.findViewById(R.id.drag_iv_cover);
      Intrinsics.checkNotNull(var9);
      var9.setLayoutParams(var8);
      var5 = (ImageView)this.findViewById(R.id.drag_iv_cover);
      Intrinsics.checkNotNull(var5);
      var5.setImageBitmap(var1);
      var5 = (ImageView)this.findViewById(R.id.drag_iv_block);
      Intrinsics.checkNotNull(var5);
      var8 = var5.getLayoutParams();
      Objects.requireNonNull(var8, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
      ViewGroup.MarginLayoutParams var10 = (ViewGroup.MarginLayoutParams)var8;
      DisplayUtil var11 = DisplayUtil.INSTANCE;
      Context var12 = this.getContext();
      Intrinsics.checkNotNullExpressionValue(var12, "context");
      var10.height = var11.dip2px(var12, (float)var2.getHeight());
      var11 = DisplayUtil.INSTANCE;
      var12 = this.getContext();
      Intrinsics.checkNotNullExpressionValue(var12, "context");
      var10.width = var11.dip2px(var12, (float)var2.getWidth());
      var9 = (ImageView)this.findViewById(R.id.drag_iv_block);
      Intrinsics.checkNotNull(var9);
      var9.setLayoutParams((ViewGroup.LayoutParams)var10);
      var5 = (ImageView)this.findViewById(R.id.drag_iv_block);
      Intrinsics.checkNotNull(var5);
      var5.setImageBitmap(var2);
      this.setLocation((float)var1.getWidth() * 1.0F / (float)var1.getHeight(), var1.getWidth());
   }

   @Metadata(
      d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"},
      d2 = {"Lcom/tpln/verification/widget/DragImageView$DragListenner;", "", "onDrag", "", "position", "", "verification_release"},
      k = 1,
      mv = {1, 5, 1},
      xi = 48
   )
   public interface DragListenner {
      void onDrag(double var1);
   }
}
