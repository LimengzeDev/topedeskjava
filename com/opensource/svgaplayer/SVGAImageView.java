package com.opensource.svgaplayer;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.opensource.svgaplayer.utils.SVGARange;
import com.opensource.svgaplayer.utils.log.LogUtils;
import com.tpln.view.R.styleable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001:\u0003]^_B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u00103\u001a\u000204J\u0016\u00105\u001a\u0002062\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000008H\u0002J\b\u00109\u001a\u00020:H\u0002J\n\u0010;\u001a\u0004\u0018\u00010<H\u0002J\u0010\u0010=\u001a\u0002042\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0012\u0010>\u001a\u0002042\b\u0010?\u001a\u0004\u0018\u00010@H\u0002J\u0012\u0010A\u001a\u0002042\b\u0010B\u001a\u0004\u0018\u00010(H\u0002J\b\u0010C\u001a\u000204H\u0014J\u0012\u0010D\u001a\u00020\u00122\b\u0010E\u001a\u0004\u0018\u00010FH\u0017J\u0010\u0010G\u001a\u0002042\u0006\u0010H\u001a\u00020\nH\u0002J\u0006\u0010I\u001a\u000204J\u001a\u0010J\u001a\u0002042\b\u0010K\u001a\u0004\u0018\u00010L2\u0006\u0010M\u001a\u00020\u0012H\u0002J\u000e\u0010N\u001a\u0002042\u0006\u0010O\u001a\u000201J\u0010\u0010P\u001a\u0002042\b\u0010Q\u001a\u0004\u0018\u00010RJ\u001a\u0010P\u001a\u0002042\b\u0010Q\u001a\u0004\u0018\u00010R2\b\u0010S\u001a\u0004\u0018\u00010TJ\b\u0010U\u001a\u000204H\u0002J\u0006\u0010V\u001a\u000204J\u0010\u0010V\u001a\u0002042\u0006\u0010Q\u001a\u00020RH\u0002J\u001a\u0010V\u001a\u0002042\b\u0010K\u001a\u0004\u0018\u00010L2\b\b\u0002\u0010M\u001a\u00020\u0012J\u0016\u0010W\u001a\u0002042\u0006\u0010X\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020\u0012J\u0016\u0010Z\u001a\u0002042\u0006\u0010[\u001a\u00020:2\u0006\u0010Y\u001a\u00020\u0012J\u0006\u0010\\\u001a\u000204J\u000e\u0010\\\u001a\u0002042\u0006\u00103\u001a\u00020\u0012R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u001a\u0010\"\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006`"},
   d2 = {"Lcom/opensource/svgaplayer/SVGAImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "TAG", "", "callback", "Lcom/opensource/svgaplayer/SVGACallback;", "getCallback", "()Lcom/opensource/svgaplayer/SVGACallback;", "setCallback", "(Lcom/opensource/svgaplayer/SVGACallback;)V", "clearsAfterDetached", "", "getClearsAfterDetached", "()Z", "setClearsAfterDetached", "(Z)V", "clearsAfterStop", "getClearsAfterStop", "setClearsAfterStop", "fillMode", "Lcom/opensource/svgaplayer/SVGAImageView$FillMode;", "getFillMode", "()Lcom/opensource/svgaplayer/SVGAImageView$FillMode;", "setFillMode", "(Lcom/opensource/svgaplayer/SVGAImageView$FillMode;)V", "<set-?>", "isAnimating", "loops", "getLoops", "()I", "setLoops", "(I)V", "mAnimator", "Landroid/animation/ValueAnimator;", "mAnimatorListener", "Lcom/opensource/svgaplayer/SVGAImageView$AnimatorListener;", "mAnimatorUpdateListener", "Lcom/opensource/svgaplayer/SVGAImageView$AnimatorUpdateListener;", "mAntiAlias", "mAutoPlay", "mEndFrame", "mItemClickAreaListener", "Lcom/opensource/svgaplayer/SVGAClickAreaListener;", "mStartFrame", "clear", "", "createParseCompletion", "Lcom/opensource/svgaplayer/SVGAParser$ParseCompletion;", "ref", "Ljava/lang/ref/WeakReference;", "generateScale", "", "getSVGADrawable", "Lcom/opensource/svgaplayer/SVGADrawable;", "loadAttrs", "onAnimationEnd", "animation", "Landroid/animation/Animator;", "onAnimatorUpdate", "animator", "onDetachedFromWindow", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "parserSource", "source", "pauseAnimation", "play", "range", "Lcom/opensource/svgaplayer/utils/SVGARange;", "reverse", "setOnAnimKeyClickListener", "clickListener", "setVideoItem", "videoItem", "Lcom/opensource/svgaplayer/SVGAVideoEntity;", "dynamicItem", "Lcom/opensource/svgaplayer/SVGADynamicEntity;", "setupDrawable", "startAnimation", "stepToFrame", "frame", "andPlay", "stepToPercentage", "percentage", "stopAnimation", "AnimatorListener", "AnimatorUpdateListener", "FillMode", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class SVGAImageView extends AppCompatImageView {
   private final String TAG;
   public Map<Integer, View> _$_findViewCache;
   private SVGACallback callback;
   private boolean clearsAfterDetached;
   private boolean clearsAfterStop;
   private FillMode fillMode;
   private boolean isAnimating;
   private int loops;
   private ValueAnimator mAnimator;
   private final AnimatorListener mAnimatorListener;
   private final AnimatorUpdateListener mAnimatorUpdateListener;
   private boolean mAntiAlias;
   private boolean mAutoPlay;
   private int mEndFrame;
   private SVGAClickAreaListener mItemClickAreaListener;
   private int mStartFrame;

   // $FF: synthetic method
   public static void $r8$lambda$NEj7t2JPHfF7fapTwhPWa_J2xe0/* $FF was: $r8$lambda$NEj7t2JPHfF7fapTwhPWa-J2xe0*/(SVGAVideoEntity var0, SVGAImageView var1) {
      startAnimation$lambda-3(var0, var1);
   }

   public SVGAImageView(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, (AttributeSet)null, 0, 6, (DefaultConstructorMarker)null);
   }

   public SVGAImageView(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, var2, 0, 4, (DefaultConstructorMarker)null);
   }

   public SVGAImageView(Context var1, AttributeSet var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2, var3);
      this.TAG = "SVGAImageView";
      this.clearsAfterStop = true;
      this.clearsAfterDetached = true;
      this.fillMode = SVGAImageView.FillMode.Forward;
      this.mAntiAlias = true;
      this.mAutoPlay = true;
      this.mAnimatorListener = new AnimatorListener(this);
      this.mAnimatorUpdateListener = new AnimatorUpdateListener(this);
      if (VERSION.SDK_INT < 18) {
         this.setLayerType(1, (Paint)null);
      }

      if (var2 != null) {
         this.loadAttrs(var2);
      }

   }

   // $FF: synthetic method
   public SVGAImageView(Context var1, AttributeSet var2, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      this(var1, var2, var3);
   }

   private final SVGAParser.ParseCompletion createParseCompletion(WeakReference<SVGAImageView> var1) {
      return (SVGAParser.ParseCompletion)(new SVGAParser.ParseCompletion(var1) {
         final WeakReference<SVGAImageView> $ref;

         {
            this.$ref = var1;
         }

         public void onComplete(SVGAVideoEntity var1) {
            Intrinsics.checkNotNullParameter(var1, "videoItem");
            SVGAImageView var2 = (SVGAImageView)this.$ref.get();
            if (var2 != null) {
               var2.startAnimation(var1);
            }

         }

         public void onError() {
         }
      });
   }

   private final double generateScale() {
      double var1 = 1.0;

      Exception var18;
      label88: {
         Exception var10000;
         label97: {
            Class var7;
            boolean var10001;
            try {
               var7 = Class.forName("android.animation.ValueAnimator");
            } catch (Exception var14) {
               var10000 = var14;
               var10001 = false;
               break label97;
            }

            if (var7 == null) {
               return 1.0;
            }

            Method var8;
            try {
               var8 = var7.getDeclaredMethod("getDurationScale");
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label97;
            }

            if (var8 == null) {
               return 1.0;
            }

            Object var19;
            try {
               var19 = var8.invoke(var7);
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label97;
            }

            if (var19 != null) {
               label98: {
                  float var5;
                  try {
                     var5 = (Float)var19;
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label98;
                  }

                  double var3 = (double)var5;
                  boolean var6;
                  if (var3 == 0.0) {
                     var6 = true;
                  } else {
                     var6 = false;
                  }

                  if (!var6) {
                     var1 = var3;
                     return var1;
                  }

                  label82: {
                     label99: {
                        try {
                           var8 = var7.getDeclaredMethod("setDurationScale", Float.TYPE);
                        } catch (Exception var16) {
                           var10000 = var16;
                           var10001 = false;
                           break label99;
                        }

                        if (var8 == null) {
                           return var3;
                        }

                        try {
                           var8.setAccessible(true);
                           var8.invoke(var7, 1.0F);
                           break label82;
                        } catch (Exception var15) {
                           var10000 = var15;
                           var10001 = false;
                        }
                     }

                     var18 = var10000;
                     var1 = var3;
                     break label88;
                  }

                  try {
                     LogUtils.INSTANCE.info(this.TAG, "The animation duration scale has been reset to 1.0x, because you closed it on developer options.");
                     return var1;
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                  }
               }
            } else {
               try {
                  NullPointerException var17 = new NullPointerException("null cannot be cast to non-null type kotlin.Float");
                  throw var17;
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
               }
            }
         }

         var18 = var10000;
      }

      var18.printStackTrace();
      return var1;
   }

   private final SVGADrawable getSVGADrawable() {
      Drawable var1 = this.getDrawable();
      SVGADrawable var2;
      if (var1 instanceof SVGADrawable) {
         var2 = (SVGADrawable)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   private final void loadAttrs(AttributeSet var1) {
      TypedArray var4 = this.getContext().getTheme().obtainStyledAttributes(var1, styleable.SVGAImageView, 0, 0);
      Intrinsics.checkNotNullExpressionValue(var4, "context.theme.obtainStyl…able.SVGAImageView, 0, 0)");
      this.loops = var4.getInt(styleable.SVGAImageView_loopCount, 0);
      this.clearsAfterStop = var4.getBoolean(styleable.SVGAImageView_clearsAfterStop, true);
      this.mAntiAlias = var4.getBoolean(styleable.SVGAImageView_antiAlias, true);
      this.mAutoPlay = var4.getBoolean(styleable.SVGAImageView_autoPlay, true);
      String var3 = var4.getString(styleable.SVGAImageView_fillMode);
      if (var3 != null) {
         int var2 = var3.hashCode();
         if (var2 != 48) {
            if (var2 == 49 && var3.equals("1")) {
               this.fillMode = SVGAImageView.FillMode.Forward;
            }
         } else if (var3.equals("0")) {
            this.fillMode = SVGAImageView.FillMode.Backward;
         }
      }

      var3 = var4.getString(styleable.SVGAImageView_source);
      if (var3 != null) {
         this.parserSource(var3);
      }

      var4.recycle();
   }

   private final void onAnimationEnd(Animator var1) {
      this.isAnimating = false;
      this.stopAnimation();
      SVGADrawable var2 = this.getSVGADrawable();
      if (!this.clearsAfterStop && var2 != null) {
         if (this.fillMode == SVGAImageView.FillMode.Backward) {
            var2.setCurrentFrame$view_release(this.mStartFrame);
         } else if (this.fillMode == SVGAImageView.FillMode.Forward) {
            var2.setCurrentFrame$view_release(this.mEndFrame);
         }
      }

      if (this.clearsAfterStop) {
         Objects.requireNonNull(var1, "null cannot be cast to non-null type android.animation.ValueAnimator");
         if (((ValueAnimator)var1).getRepeatCount() <= 0) {
            this.clear();
         }
      }

      SVGACallback var3 = this.callback;
      if (var3 != null) {
         var3.onFinished();
      }

   }

   private final void onAnimatorUpdate(ValueAnimator var1) {
      SVGADrawable var4 = this.getSVGADrawable();
      if (var4 != null) {
         Object var5;
         if (var1 != null) {
            var5 = var1.getAnimatedValue();
         } else {
            var5 = null;
         }

         Objects.requireNonNull(var5, "null cannot be cast to non-null type kotlin.Int");
         var4.setCurrentFrame$view_release((Integer)var5);
         double var2 = (double)(var4.getCurrentFrame() + 1) / (double)var4.getVideoItem().getFrames();
         SVGACallback var6 = this.callback;
         if (var6 != null) {
            var6.onStep(var4.getCurrentFrame(), var2);
         }

      }
   }

   private final void parserSource(String var1) {
      WeakReference var3 = new WeakReference(this);
      SVGAParser var2 = new SVGAParser(this.getContext());
      if (!StringsKt.startsWith$default(var1, "http://", false, 2, (Object)null) && !StringsKt.startsWith$default(var1, "https://", false, 2, (Object)null)) {
         var2.decodeFromAssets(var1, this.createParseCompletion(var3));
      } else {
         var2.decodeFromURL(new URL(var1), this.createParseCompletion(var3));
      }

   }

   private final void play(SVGARange var1, boolean var2) {
      LogUtils.INSTANCE.info(this.TAG, "================ start animation ================");
      SVGADrawable var6 = this.getSVGADrawable();
      if (var6 != null) {
         this.setupDrawable();
         int var3;
         if (var1 != null) {
            var3 = var1.getLocation();
         } else {
            var3 = 0;
         }

         this.mStartFrame = Math.max(0, var3);
         SVGAVideoEntity var8 = var6.getVideoItem();
         int var5 = var8.getFrames();
         if (var1 != null) {
            var3 = var1.getLocation();
         } else {
            var3 = 0;
         }

         int var4;
         if (var1 != null) {
            var4 = var1.getLength();
         } else {
            var4 = Integer.MAX_VALUE;
         }

         var3 = Math.min(var5 - 1, var3 + var4 - 1);
         this.mEndFrame = var3;
         ValueAnimator var7 = ValueAnimator.ofInt(new int[]{this.mStartFrame, var3});
         var7.setInterpolator((TimeInterpolator)(new LinearInterpolator()));
         var7.setDuration((long)((double)((this.mEndFrame - this.mStartFrame + 1) * (1000 / var8.getFPS())) / this.generateScale()));
         var3 = this.loops;
         if (var3 <= 0) {
            var3 = 99999;
         } else {
            --var3;
         }

         var7.setRepeatCount(var3);
         var7.addUpdateListener((ValueAnimator.AnimatorUpdateListener)this.mAnimatorUpdateListener);
         var7.addListener((Animator.AnimatorListener)this.mAnimatorListener);
         if (var2) {
            var7.reverse();
         } else {
            var7.start();
         }

         this.mAnimator = var7;
      }
   }

   private final void setupDrawable() {
      SVGADrawable var1 = this.getSVGADrawable();
      if (var1 != null) {
         var1.setCleared$view_release(false);
         ImageView.ScaleType var2 = this.getScaleType();
         Intrinsics.checkNotNullExpressionValue(var2, "scaleType");
         var1.setScaleType(var2);
      }
   }

   private final void startAnimation(SVGAVideoEntity var1) {
      this.post(new SVGAImageView$$ExternalSyntheticLambda0(var1, this));
   }

   // $FF: synthetic method
   public static void startAnimation$default(SVGAImageView var0, SVGARange var1, boolean var2, int var3, Object var4) {
      if (var4 == null) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         var0.startAnimation(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAnimation");
      }
   }

   private static final void startAnimation$lambda_3/* $FF was: startAnimation$lambda-3*/(SVGAVideoEntity var0, SVGAImageView var1) {
      Intrinsics.checkNotNullParameter(var0, "$videoItem");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      var0.setAntiAlias(var1.mAntiAlias);
      var1.setVideoItem(var0);
      SVGADrawable var3 = var1.getSVGADrawable();
      if (var3 != null) {
         ImageView.ScaleType var2 = var1.getScaleType();
         Intrinsics.checkNotNullExpressionValue(var2, "scaleType");
         var3.setScaleType(var2);
      }

      if (var1.mAutoPlay) {
         var1.startAnimation();
      }

   }

   public void _$_clearFindViewByIdCache() {
      this._$_findViewCache.clear();
   }

   public View _$_findCachedViewById(int var1) {
      Map var4 = this._$_findViewCache;
      View var3 = (View)var4.get(var1);
      View var2 = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public final void clear() {
      SVGADrawable var1 = this.getSVGADrawable();
      if (var1 != null) {
         var1.setCleared$view_release(true);
      }

      var1 = this.getSVGADrawable();
      if (var1 != null) {
         var1.clear();
      }

      this.setImageDrawable((Drawable)null);
   }

   public final SVGACallback getCallback() {
      return this.callback;
   }

   public final boolean getClearsAfterDetached() {
      return this.clearsAfterDetached;
   }

   public final boolean getClearsAfterStop() {
      return this.clearsAfterStop;
   }

   public final FillMode getFillMode() {
      return this.fillMode;
   }

   public final int getLoops() {
      return this.loops;
   }

   public final boolean isAnimating() {
      return this.isAnimating;
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.stopAnimation(true);
      if (this.clearsAfterDetached) {
         this.clear();
      }

   }

   public boolean onTouchEvent(MotionEvent var1) {
      boolean var2;
      if (var1 != null && var1.getAction() == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (!var2) {
         return super.onTouchEvent(var1);
      } else {
         SVGADrawable var3 = this.getSVGADrawable();
         if (var3 == null) {
            return false;
         } else {
            Iterator var4 = ((Map)var3.getDynamicItem().getMClickMap$view_release()).entrySet().iterator();

            while(var4.hasNext()) {
               Map.Entry var5 = (Map.Entry)var4.next();
               String var6 = (String)var5.getKey();
               int[] var7 = (int[])var5.getValue();
               if (var1.getX() >= (float)var7[0] && var1.getX() <= (float)var7[2] && var1.getY() >= (float)var7[1] && var1.getY() <= (float)var7[3]) {
                  SVGAClickAreaListener var8 = this.mItemClickAreaListener;
                  if (var8 != null) {
                     var8.onClick(var6);
                     return true;
                  }
               }
            }

            return super.onTouchEvent(var1);
         }
      }
   }

   public final void pauseAnimation() {
      this.stopAnimation(false);
      SVGACallback var1 = this.callback;
      if (var1 != null) {
         var1.onPause();
      }

   }

   public final void setCallback(SVGACallback var1) {
      this.callback = var1;
   }

   public final void setClearsAfterDetached(boolean var1) {
      this.clearsAfterDetached = var1;
   }

   public final void setClearsAfterStop(boolean var1) {
      this.clearsAfterStop = var1;
   }

   public final void setFillMode(FillMode var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.fillMode = var1;
   }

   public final void setLoops(int var1) {
      this.loops = var1;
   }

   public final void setOnAnimKeyClickListener(SVGAClickAreaListener var1) {
      Intrinsics.checkNotNullParameter(var1, "clickListener");
      this.mItemClickAreaListener = var1;
   }

   public final void setVideoItem(SVGAVideoEntity var1) {
      this.setVideoItem(var1, new SVGADynamicEntity());
   }

   public final void setVideoItem(SVGAVideoEntity var1, SVGADynamicEntity var2) {
      if (var1 == null) {
         this.setImageDrawable((Drawable)null);
      } else {
         SVGADynamicEntity var3 = var2;
         if (var2 == null) {
            var3 = new SVGADynamicEntity();
         }

         SVGADrawable var4 = new SVGADrawable(var1, var3);
         var4.setCleared$view_release(this.clearsAfterStop);
         this.setImageDrawable((Drawable)var4);
      }

   }

   public final void startAnimation() {
      this.startAnimation((SVGARange)null, false);
   }

   public final void startAnimation(SVGARange var1, boolean var2) {
      this.stopAnimation(false);
      this.play(var1, var2);
   }

   public final void stepToFrame(int var1, boolean var2) {
      this.pauseAnimation();
      SVGADrawable var3 = this.getSVGADrawable();
      if (var3 != null) {
         var3.setCurrentFrame$view_release(var1);
         if (var2) {
            this.startAnimation();
            ValueAnimator var4 = this.mAnimator;
            if (var4 != null) {
               var4.setCurrentPlayTime((long)(Math.max(0.0F, Math.min(1.0F, (float)var1 / (float)var3.getVideoItem().getFrames())) * (float)var4.getDuration()));
            }
         }

      }
   }

   public final void stepToPercentage(double var1, boolean var3) {
      Drawable var6 = this.getDrawable();
      SVGADrawable var7;
      if (var6 instanceof SVGADrawable) {
         var7 = (SVGADrawable)var6;
      } else {
         var7 = null;
      }

      if (var7 != null) {
         int var5 = (int)((double)var7.getVideoItem().getFrames() * var1);
         int var4 = var5;
         if (var5 >= var7.getVideoItem().getFrames()) {
            var4 = var5;
            if (var5 > 0) {
               var4 = var7.getVideoItem().getFrames() - 1;
            }
         }

         this.stepToFrame(var4, var3);
      }
   }

   public final void stopAnimation() {
      this.stopAnimation(this.clearsAfterStop);
   }

   public final void stopAnimation(boolean var1) {
      ValueAnimator var2 = this.mAnimator;
      if (var2 != null) {
         var2.cancel();
      }

      var2 = this.mAnimator;
      if (var2 != null) {
         var2.removeAllListeners();
      }

      var2 = this.mAnimator;
      if (var2 != null) {
         var2.removeAllUpdateListeners();
      }

      SVGADrawable var3 = this.getSVGADrawable();
      if (var3 != null) {
         var3.setCleared$view_release(var1);
      }

   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
      d2 = {"Lcom/opensource/svgaplayer/SVGAImageView$AnimatorListener;", "Landroid/animation/Animator$AnimatorListener;", "view", "Lcom/opensource/svgaplayer/SVGAImageView;", "(Lcom/opensource/svgaplayer/SVGAImageView;)V", "weakReference", "Ljava/lang/ref/WeakReference;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class AnimatorListener implements Animator.AnimatorListener {
      private final WeakReference<SVGAImageView> weakReference;

      public AnimatorListener(SVGAImageView var1) {
         Intrinsics.checkNotNullParameter(var1, "view");
         super();
         this.weakReference = new WeakReference(var1);
      }

      public void onAnimationCancel(Animator var1) {
         SVGAImageView var2 = (SVGAImageView)this.weakReference.get();
         if (var2 != null) {
            var2.isAnimating = false;
         }

      }

      public void onAnimationEnd(Animator var1) {
         SVGAImageView var2 = (SVGAImageView)this.weakReference.get();
         if (var2 != null) {
            var2.onAnimationEnd(var1);
         }

      }

      public void onAnimationRepeat(Animator var1) {
         SVGAImageView var2 = (SVGAImageView)this.weakReference.get();
         if (var2 != null) {
            SVGACallback var3 = var2.getCallback();
            if (var3 != null) {
               var3.onRepeat();
            }
         }

      }

      public void onAnimationStart(Animator var1) {
         SVGAImageView var2 = (SVGAImageView)this.weakReference.get();
         if (var2 != null) {
            var2.isAnimating = true;
         }

      }
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"},
      d2 = {"Lcom/opensource/svgaplayer/SVGAImageView$AnimatorUpdateListener;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "view", "Lcom/opensource/svgaplayer/SVGAImageView;", "(Lcom/opensource/svgaplayer/SVGAImageView;)V", "weakReference", "Ljava/lang/ref/WeakReference;", "onAnimationUpdate", "", "animation", "Landroid/animation/ValueAnimator;", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class AnimatorUpdateListener implements ValueAnimator.AnimatorUpdateListener {
      private final WeakReference<SVGAImageView> weakReference;

      public AnimatorUpdateListener(SVGAImageView var1) {
         Intrinsics.checkNotNullParameter(var1, "view");
         super();
         this.weakReference = new WeakReference(var1);
      }

      public void onAnimationUpdate(ValueAnimator var1) {
         SVGAImageView var2 = (SVGAImageView)this.weakReference.get();
         if (var2 != null) {
            var2.onAnimatorUpdate(var1);
         }

      }
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"},
      d2 = {"Lcom/opensource/svgaplayer/SVGAImageView$FillMode;", "", "(Ljava/lang/String;I)V", "Backward", "Forward", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static enum FillMode {
      private static final FillMode[] $VALUES = $values();
      Backward,
      Forward;

      // $FF: synthetic method
      private static final FillMode[] $values() {
         return new FillMode[]{Backward, Forward};
      }
   }
}
