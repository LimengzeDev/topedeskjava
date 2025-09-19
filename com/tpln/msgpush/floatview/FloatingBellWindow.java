package com.tpln.msgpush.floatview;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import com.opensource.svgaplayer.SVGACallback;
import com.opensource.svgaplayer.SVGAImageView;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.msgpush.R;
import com.tpln.msgpush.exts.TpskvExtKt;
import com.tpln.msgpush.utils.FloatWindowManager;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import me.jessyan.autosize.AutoSizeCompat;

@Metadata(
   d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001*B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u001cH\u0002J\u0006\u0010!\u001a\u00020\u001cJ\u0006\u0010\"\u001a\u00020\u001cJ\u0006\u0010#\u001a\u00020\u001cJ\b\u0010$\u001a\u00020\u001cH\u0002J\u0018\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0002J\u0006\u0010)\u001a\u00020\u001cR\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"},
   d2 = {"Lcom/tpln/msgpush/floatview/FloatingBellWindow;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "<set-?>", "Lcom/tpln/msgpush/floatview/FloatingBellWindow$AttachedEdgeType;", "attachedEdge", "getAttachedEdge", "()Lcom/tpln/msgpush/floatview/FloatingBellWindow$AttachedEdgeType;", "autoAttachRunnable", "Ljava/lang/Runnable;", "flGesture", "Landroid/view/View;", "handler", "Landroid/os/Handler;", "", "isShowing", "()Z", "ivBell", "Landroid/widget/ImageView;", "layoutParamsGesture", "Landroid/view/WindowManager$LayoutParams;", "svgImg", "Lcom/opensource/svgaplayer/SVGAImageView;", "windowManager", "Landroid/view/WindowManager;", "changeBellPos", "", "collect", "resId", "", "createLayoutParams", "onConfigurationChanged", "onDestroy", "play", "resetPostDelay", "saveButtonLocation", "x", "", "y", "show", "AttachedEdgeType", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class FloatingBellWindow {
   private volatile AttachedEdgeType attachedEdge;
   private Runnable autoAttachRunnable;
   private final Context context;
   private View flGesture;
   private Handler handler;
   private boolean isShowing;
   private ImageView ivBell;
   private WindowManager.LayoutParams layoutParamsGesture;
   private SVGAImageView svgImg;
   private WindowManager windowManager;

   // $FF: synthetic method
   public static void $r8$lambda$TY8LIpU4Dw4t9_rpXQsQJJkbaSM(FloatingBellWindow var0) {
      autoAttachRunnable$lambda-0(var0);
   }

   public FloatingBellWindow(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super();
      this.context = var1;
      this.attachedEdge = FloatingBellWindow.AttachedEdgeType.MIDDLE;
      this.handler = new Handler(Looper.getMainLooper());
      this.autoAttachRunnable = new FloatingBellWindow$$ExternalSyntheticLambda0(this);
   }

   private static final void autoAttachRunnable$lambda_0/* $FF was: autoAttachRunnable$lambda-0*/(FloatingBellWindow var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      int var2 = var0.context.getResources().getDisplayMetrics().widthPixels;
      View var7 = var0.flGesture;
      WindowManager.LayoutParams var5 = null;
      WindowManager.LayoutParams var6 = null;
      View var4 = var7;
      if (var7 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("flGesture");
         var4 = null;
      }

      int var3 = var4.getWidth();
      WindowManager.LayoutParams var11 = var0.layoutParamsGesture;
      WindowManager.LayoutParams var8 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
         var8 = null;
      }

      int var1 = -var8.x;
      var2 /= 2;
      var3 = var2 - var3;
      WindowManager var12;
      if (var1 > var3) {
         var5 = var0.layoutParamsGesture;
         var8 = var5;
         if (var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
            var8 = null;
         }

         var8.x = -var2;
         var12 = var0.windowManager;
         if (var12 != null) {
            View var9 = var0.flGesture;
            var4 = var9;
            if (var9 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("flGesture");
               var4 = null;
            }

            var5 = var0.layoutParamsGesture;
            if (var5 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
               var5 = var6;
            }

            var12.updateViewLayout(var4, (ViewGroup.LayoutParams)var5);
         }

         var0.collect(R.drawable.notice_sprite_bell4);
         var0.attachedEdge = FloatingBellWindow.AttachedEdgeType.LEFT;
      } else {
         var6 = var0.layoutParamsGesture;
         var8 = var6;
         if (var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
            var8 = null;
         }

         if (var8.x > var3) {
            var6 = var0.layoutParamsGesture;
            var8 = var6;
            if (var6 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
               var8 = null;
            }

            var8.x = var2;
            var12 = var0.windowManager;
            if (var12 != null) {
               View var10 = var0.flGesture;
               var4 = var10;
               if (var10 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("flGesture");
                  var4 = null;
               }

               var6 = var0.layoutParamsGesture;
               if (var6 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
               } else {
                  var5 = var6;
               }

               var12.updateViewLayout(var4, (ViewGroup.LayoutParams)var5);
            }

            var0.collect(R.drawable.notice_sprite_bell3);
            var0.attachedEdge = FloatingBellWindow.AttachedEdgeType.RIGHT;
         } else {
            var0.attachedEdge = FloatingBellWindow.AttachedEdgeType.MIDDLE;
            var0.collect(R.drawable.notice_sprite_bell2);
         }
      }

   }

   private final void changeBellPos() {
      int var1 = this.context.getResources().getDisplayMetrics().widthPixels;
      AttachedEdgeType var2 = this.attachedEdge;
      AttachedEdgeType var5 = FloatingBellWindow.AttachedEdgeType.LEFT;
      WindowManager.LayoutParams var3 = null;
      WindowManager.LayoutParams var4 = null;
      WindowManager.LayoutParams var6;
      View var7;
      WindowManager var10;
      if (var2 == var5) {
         var3 = this.layoutParamsGesture;
         var6 = var3;
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
            var6 = null;
         }

         var6.x = -(var1 / 2);
         var10 = this.windowManager;
         if (var10 != null) {
            View var8 = this.flGesture;
            var7 = var8;
            if (var8 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("flGesture");
               var7 = null;
            }

            var3 = this.layoutParamsGesture;
            if (var3 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
               var3 = var4;
            }

            var10.updateViewLayout(var7, (ViewGroup.LayoutParams)var3);
         }

         this.collect(R.drawable.notice_sprite_bell4);
      } else if (this.attachedEdge == FloatingBellWindow.AttachedEdgeType.RIGHT) {
         var4 = this.layoutParamsGesture;
         var6 = var4;
         if (var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
            var6 = null;
         }

         var6.x = var1 / 2;
         var10 = this.windowManager;
         if (var10 != null) {
            View var9 = this.flGesture;
            var7 = var9;
            if (var9 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("flGesture");
               var7 = null;
            }

            var4 = this.layoutParamsGesture;
            if (var4 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
            } else {
               var3 = var4;
            }

            var10.updateViewLayout(var7, (ViewGroup.LayoutParams)var3);
         }

         this.collect(R.drawable.notice_sprite_bell3);
      }

   }

   private final void collect(int var1) {
      ImageView var4 = this.ivBell;
      Object var3 = null;
      ImageView var2 = var4;
      if (var4 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("ivBell");
         var2 = null;
      }

      var2.setImageResource(var1);
      SVGAImageView var6 = this.svgImg;
      SVGAImageView var5 = var6;
      if (var6 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("svgImg");
         var5 = null;
      }

      ((View)var5).setVisibility(8);
      var2 = this.ivBell;
      if (var2 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("ivBell");
         var2 = (ImageView)var3;
      }

      ((View)var2).setVisibility(0);
   }

   private final void createLayoutParams() {
      int var1;
      if (VERSION.SDK_INT >= 26) {
         var1 = 2038;
      } else {
         var1 = 2002;
      }

      WindowManager.LayoutParams var3 = new WindowManager.LayoutParams(-2, -2, var1, 8, -3);
      this.layoutParamsGesture = var3;
      var3.gravity = 49;
      int var2 = (int)TpskvExtKt.getFloatxDelta(TPSKV.INSTANCE);
      var1 = var2;
      if (var2 < 0) {
         var1 = this.context.getResources().getDisplayMetrics().widthPixels / 2;
      }

      WindowManager.LayoutParams var5 = this.layoutParamsGesture;
      Object var4 = null;
      var3 = var5;
      if (var5 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
         var3 = null;
      }

      var3.x = var1;
      var3 = this.layoutParamsGesture;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
         var3 = (WindowManager.LayoutParams)var4;
      }

      var3.y = (int)TpskvExtKt.getFloatyDelta(TPSKV.INSTANCE);
   }

   private final void resetPostDelay() {
      this.handler.removeCallbacks(this.autoAttachRunnable);
      this.handler.postDelayed(this.autoAttachRunnable, 2000L);
   }

   private final void saveButtonLocation(float var1, float var2) {
      TpskvExtKt.setFloatxDelta(TPSKV.INSTANCE, var1);
      TpskvExtKt.setFloatyDelta(TPSKV.INSTANCE, var2);
   }

   public final AttachedEdgeType getAttachedEdge() {
      return this.attachedEdge;
   }

   public final boolean isShowing() {
      return this.isShowing;
   }

   public final void onConfigurationChanged() {
      AutoSizeCompat.autoConvertDensity(this.context.getResources(), 600.0F, true);
      if (this.attachedEdge == FloatingBellWindow.AttachedEdgeType.MIDDLE) {
         this.collect(R.drawable.notice_sprite_bell2);
      } else {
         this.changeBellPos();
      }

   }

   public final void onDestroy() {
      this.handler.removeCallbacksAndMessages((Object)null);
      this.isShowing = false;
      SVGAImageView var2 = this.svgImg;
      SVGAImageView var1 = var2;
      if (var2 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("svgImg");
         var1 = null;
      }

      var1.setCallback((SVGACallback)null);
      var2 = this.svgImg;
      var1 = var2;
      if (var2 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("svgImg");
         var1 = null;
      }

      var1.clear();
      WindowManager var3 = this.windowManager;
      if (var3 != null) {
         View var4 = this.flGesture;
         View var5 = var4;
         if (var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flGesture");
            var5 = null;
         }

         var3.removeView(var5);
      }

      this.windowManager = null;
   }

   public final void play() {
      SVGAImageView var3 = this.svgImg;
      Object var2 = null;
      SVGAImageView var1 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("svgImg");
         var1 = null;
      }

      ((View)var1).setVisibility(0);
      ImageView var5 = this.ivBell;
      ImageView var4 = var5;
      if (var5 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("ivBell");
         var4 = null;
      }

      ((View)var4).setVisibility(8);
      var1 = this.svgImg;
      if (var1 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("svgImg");
         var1 = (SVGAImageView)var2;
      }

      var1.startAnimation();
   }

   public final void show() {
      if (!this.isShowing) {
         this.isShowing = true;
         this.createLayoutParams();
         Object var2 = this.context.getSystemService("layout_inflater");
         Objects.requireNonNull(var2, "null cannot be cast to non-null type android.view.LayoutInflater");
         LayoutInflater var7 = (LayoutInflater)var2;
         int var1 = R.layout.floating_window_bell;
         Object var4 = null;
         View var3 = var7.inflate(var1, (ViewGroup)null);
         Intrinsics.checkNotNullExpressionValue(var3, "inflater.inflate(R.layou…oating_window_bell, null)");
         this.flGesture = var3;
         View var8 = var3;
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flGesture");
            var8 = null;
         }

         var8 = var8.findViewById(R.id.svg_img);
         Intrinsics.checkNotNullExpressionValue(var8, "flGesture.findViewById(R.id.svg_img)");
         this.svgImg = (SVGAImageView)var8;
         var3 = this.flGesture;
         var8 = var3;
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flGesture");
            var8 = null;
         }

         var8 = var8.findViewById(R.id.iv_bell);
         Intrinsics.checkNotNullExpressionValue(var8, "flGesture.findViewById(R.id.iv_bell)");
         this.ivBell = (ImageView)var8;
         var2 = this.context.getSystemService("window");
         Objects.requireNonNull(var2, "null cannot be cast to non-null type android.view.WindowManager");
         WindowManager var6 = (WindowManager)var2;
         this.windowManager = var6;
         if (var6 != null) {
            var3 = this.flGesture;
            var8 = var3;
            if (var3 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("flGesture");
               var8 = null;
            }

            WindowManager.LayoutParams var5 = this.layoutParamsGesture;
            WindowManager.LayoutParams var9 = var5;
            if (var5 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
               var9 = null;
            }

            var6.addView(var8, (ViewGroup.LayoutParams)var9);
         }

         SVGAImageView var10 = this.svgImg;
         SVGAImageView var11 = var10;
         if (var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("svgImg");
            var11 = null;
         }

         var11.setCallback((SVGACallback)(new SVGACallback(this) {
            final FloatingBellWindow this$0;

            {
               this.this$0 = var1;
            }

            public void onFinished() {
               this.this$0.attachedEdge = FloatingBellWindow.AttachedEdgeType.MIDDLE;
               ImageView var3 = this.this$0.ivBell;
               Object var2 = null;
               ImageView var1 = var3;
               if (var3 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("ivBell");
                  var1 = null;
               }

               var1.setImageResource(R.drawable.notice_sprite_bell2);
               var3 = this.this$0.ivBell;
               var1 = var3;
               if (var3 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("ivBell");
                  var1 = null;
               }

               ((View)var1).setVisibility(0);
               SVGAImageView var4 = this.this$0.svgImg;
               if (var4 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("svgImg");
                  var4 = (SVGAImageView)var2;
               }

               ((View)var4).setVisibility(8);
               this.this$0.resetPostDelay();
               FloatWindowManager.INSTANCE.showMsg();
            }

            public void onPause() {
            }

            public void onRepeat() {
            }

            public void onStep(int var1, double var2) {
            }
         }));
         var8 = this.flGesture;
         if (var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flGesture");
            var8 = null;
         }

         ViewKt.clickDelay$default(var8, (Function1)((Function1)(new Function1<View, Unit>(this) {
            final FloatingBellWindow this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(View var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               if (this.this$0.getAttachedEdge() != FloatingBellWindow.AttachedEdgeType.MIDDLE) {
                  ImageView var3 = this.this$0.ivBell;
                  Object var2 = null;
                  ImageView var4 = var3;
                  if (var3 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("ivBell");
                     var4 = null;
                  }

                  ((View)var4).setVisibility(0);
                  SVGAImageView var6 = this.this$0.svgImg;
                  SVGAImageView var5 = var6;
                  if (var6 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("svgImg");
                     var5 = null;
                  }

                  ((View)var5).setVisibility(8);
                  var4 = this.this$0.ivBell;
                  if (var4 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("ivBell");
                     var4 = (ImageView)var2;
                  }

                  var4.setImageResource(R.drawable.notice_sprite_bell2);
                  this.this$0.attachedEdge = FloatingBellWindow.AttachedEdgeType.MIDDLE;
               } else {
                  FloatWindowManager.INSTANCE.showMsg();
               }

               this.this$0.resetPostDelay();
            }
         })), 0, 0, false, 14, (Object)null);
         var8 = this.flGesture;
         if (var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flGesture");
            var8 = (View)var4;
         }

         var8.setOnTouchListener((View.OnTouchListener)(new View.OnTouchListener(this) {
            private boolean hasMoved;
            private float initialTouchX;
            private float initialTouchY;
            private int initialX;
            private int initialY;
            final FloatingBellWindow this$0;

            {
               this.this$0 = var1;
            }

            public final boolean getHasMoved() {
               return this.hasMoved;
            }

            public boolean onTouch(View var1, MotionEvent var2) {
               Intrinsics.checkNotNullParameter(var1, "view");
               Intrinsics.checkNotNullParameter(var2, "event");
               int var4 = var2.getAction();
               Object var8 = null;
               WindowManager var7 = null;
               FloatingBellWindow var6 = null;
               WindowManager.LayoutParams var9;
               if (var4 != 0) {
                  WindowManager.LayoutParams var10;
                  if (var4 != 1) {
                     if (var4 == 2) {
                        int var5 = (int)(var2.getRawX() - this.initialTouchX);
                        var4 = (int)(var2.getRawY() - this.initialTouchY);
                        var10 = this.this$0.layoutParamsGesture;
                        var9 = var10;
                        if (var10 == null) {
                           Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
                           var9 = null;
                        }

                        var9.x = this.initialX + var5;
                        var10 = this.this$0.layoutParamsGesture;
                        var9 = var10;
                        if (var10 == null) {
                           Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
                           var9 = null;
                        }

                        var9.y = this.initialY + var4;
                        var7 = this.this$0.windowManager;
                        if (var7 != null) {
                           View var11 = this.this$0.flGesture;
                           var1 = var11;
                           if (var11 == null) {
                              Intrinsics.throwUninitializedPropertyAccessException("flGesture");
                              var1 = null;
                           }

                           var10 = this.this$0.layoutParamsGesture;
                           if (var10 == null) {
                              Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
                              var10 = var6;
                           }

                           var7.updateViewLayout(var1, (ViewGroup.LayoutParams)var10);
                        }

                        if (Math.abs(var5) > 5 || Math.abs(var4) > 5) {
                           this.hasMoved = true;
                           this.this$0.attachedEdge = FloatingBellWindow.AttachedEdgeType.MIDDLE;
                        }
                     }
                  } else {
                     if (!this.hasMoved) {
                        var1.performClick();
                     } else {
                        this.this$0.resetPostDelay();
                     }

                     var6 = this.this$0;
                     var10 = var6.layoutParamsGesture;
                     var9 = var10;
                     if (var10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
                        var9 = null;
                     }

                     float var3 = (float)var9.x;
                     var9 = this.this$0.layoutParamsGesture;
                     if (var9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
                        var9 = (WindowManager.LayoutParams)var8;
                     }

                     var6.saveButtonLocation(var3, (float)var9.y);
                  }
               } else {
                  this.this$0.handler.removeCallbacks(this.this$0.autoAttachRunnable);
                  if (this.this$0.getAttachedEdge() != FloatingBellWindow.AttachedEdgeType.MIDDLE) {
                     ImageView var13 = this.this$0.ivBell;
                     ImageView var12 = var13;
                     if (var13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivBell");
                        var12 = null;
                     }

                     var12.setImageResource(R.drawable.notice_sprite_bell2);
                  }

                  this.hasMoved = false;
                  WindowManager.LayoutParams var14 = this.this$0.layoutParamsGesture;
                  var9 = var14;
                  if (var14 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
                     var9 = null;
                  }

                  this.initialX = var9.x;
                  var9 = this.this$0.layoutParamsGesture;
                  if (var9 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("layoutParamsGesture");
                     var9 = var7;
                  }

                  this.initialY = var9.y;
                  this.initialTouchX = var2.getRawX();
                  this.initialTouchY = var2.getRawY();
               }

               return true;
            }

            public final void setHasMoved(boolean var1) {
               this.hasMoved = var1;
            }
         }));
         this.resetPostDelay();
      }
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"},
      d2 = {"Lcom/tpln/msgpush/floatview/FloatingBellWindow$AttachedEdgeType;", "", "(Ljava/lang/String;I)V", "MIDDLE", "LEFT", "RIGHT", "msgpush_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static enum AttachedEdgeType {
      private static final AttachedEdgeType[] $VALUES = $values();
      LEFT,
      MIDDLE,
      RIGHT;

      // $FF: synthetic method
      private static final AttachedEdgeType[] $values() {
         return new AttachedEdgeType[]{MIDDLE, LEFT, RIGHT};
      }
   }
}
