package androidx.core.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Bitmap.Config;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

@Metadata(
   d1 = {"\u0000j\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a5\u0010 \u001a\u00020!*\u00020\u00022#\b\u0004\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020!0#H\u0086\bø\u0001\u0000\u001a5\u0010'\u001a\u00020!*\u00020\u00022#\b\u0004\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020!0#H\u0086\bø\u0001\u0000\u001a5\u0010(\u001a\u00020!*\u00020\u00022#\b\u0004\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020!0#H\u0086\bø\u0001\u0000\u001a5\u0010)\u001a\u00020!*\u00020\u00022#\b\u0004\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020!0#H\u0086\bø\u0001\u0000\u001a5\u0010*\u001a\u00020+*\u00020\u00022#\b\u0004\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020!0#H\u0086\bø\u0001\u0000\u001a\u0014\u0010,\u001a\u00020-*\u00020\u00022\b\b\u0002\u0010.\u001a\u00020/\u001a(\u00100\u001a\u000201*\u00020\u00022\u0006\u00102\u001a\u0002032\u000e\b\u0004\u0010\"\u001a\b\u0012\u0004\u0012\u00020!04H\u0086\bø\u0001\u0000\u001a(\u00105\u001a\u000201*\u00020\u00022\u0006\u00102\u001a\u0002032\u000e\b\u0004\u0010\"\u001a\b\u0012\u0004\u0012\u00020!04H\u0087\bø\u0001\u0000\u001a\u0017\u00106\u001a\u00020!*\u00020\u00022\b\b\u0001\u00107\u001a\u00020\u0013H\u0086\b\u001a:\u00108\u001a\u00020!\"\n\b\u0000\u00109\u0018\u0001*\u00020:*\u00020\u00022\u0017\u0010;\u001a\u0013\u0012\u0004\u0012\u0002H9\u0012\u0004\u0012\u00020!0#¢\u0006\u0002\b<H\u0087\bø\u0001\u0000¢\u0006\u0002\b=\u001a)\u00108\u001a\u00020!*\u00020\u00022\u0017\u0010;\u001a\u0013\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020!0#¢\u0006\u0002\b<H\u0086\bø\u0001\u0000\u001a5\u0010>\u001a\u00020!*\u00020\u00022\b\b\u0003\u0010?\u001a\u00020\u00132\b\b\u0003\u0010@\u001a\u00020\u00132\b\b\u0003\u0010A\u001a\u00020\u00132\b\b\u0003\u0010B\u001a\u00020\u0013H\u0086\b\u001a5\u0010C\u001a\u00020!*\u00020\u00022\b\b\u0003\u0010D\u001a\u00020\u00132\b\b\u0003\u0010@\u001a\u00020\u00132\b\b\u0003\u0010E\u001a\u00020\u00132\b\b\u0003\u0010B\u001a\u00020\u0013H\u0087\b\"\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0004\"*\u0010\n\u001a\u00020\t*\u00020\u00022\u0006\u0010\b\u001a\u00020\t8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\"*\u0010\u000e\u001a\u00020\t*\u00020\u00022\u0006\u0010\b\u001a\u00020\t8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\r\"*\u0010\u0010\u001a\u00020\t*\u00020\u00022\u0006\u0010\b\u001a\u00020\t8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\r\"\u0016\u0010\u0012\u001a\u00020\u0013*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u0016\u0010\u0016\u001a\u00020\u0013*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015\"\u0016\u0010\u0018\u001a\u00020\u0013*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015\"\u0016\u0010\u001a\u001a\u00020\u0013*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015\"\u0016\u0010\u001c\u001a\u00020\u0013*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0015\"\u0016\u0010\u001e\u001a\u00020\u0013*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0015\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006F"},
   d2 = {"allViews", "Lkotlin/sequences/Sequence;", "Landroid/view/View;", "getAllViews", "(Landroid/view/View;)Lkotlin/sequences/Sequence;", "ancestors", "Landroid/view/ViewParent;", "getAncestors", "value", "", "isGone", "(Landroid/view/View;)Z", "setGone", "(Landroid/view/View;Z)V", "isInvisible", "setInvisible", "isVisible", "setVisible", "marginBottom", "", "getMarginBottom", "(Landroid/view/View;)I", "marginEnd", "getMarginEnd", "marginLeft", "getMarginLeft", "marginRight", "getMarginRight", "marginStart", "getMarginStart", "marginTop", "getMarginTop", "doOnAttach", "", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "view", "doOnDetach", "doOnLayout", "doOnNextLayout", "doOnPreDraw", "Landroidx/core/view/OneShotPreDrawListener;", "drawToBitmap", "Landroid/graphics/Bitmap;", "config", "Landroid/graphics/Bitmap$Config;", "postDelayed", "Ljava/lang/Runnable;", "delayInMillis", "", "Lkotlin/Function0;", "postOnAnimationDelayed", "setPadding", "size", "updateLayoutParams", "T", "Landroid/view/ViewGroup$LayoutParams;", "block", "Lkotlin/ExtensionFunctionType;", "updateLayoutParamsTyped", "updatePadding", "left", "top", "right", "bottom", "updatePaddingRelative", "start", "end", "core-ktx_release"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class ViewKt {
   public static final void doOnAttach(View var0, Function1<? super View, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      if (ViewCompat.isAttachedToWindow(var0)) {
         var1.invoke(var0);
      } else {
         var0.addOnAttachStateChangeListener((View.OnAttachStateChangeListener)(new View.OnAttachStateChangeListener(var0, var1) {
            final Function1<View, Unit> $action;
            final View $this_doOnAttach;

            public {
               this.$this_doOnAttach = var1;
               this.$action = var2;
            }

            public void onViewAttachedToWindow(View var1) {
               Intrinsics.checkNotNullParameter(var1, "view");
               this.$this_doOnAttach.removeOnAttachStateChangeListener((View.OnAttachStateChangeListener)this);
               this.$action.invoke(var1);
            }

            public void onViewDetachedFromWindow(View var1) {
               Intrinsics.checkNotNullParameter(var1, "view");
            }
         }));
      }

   }

   public static final void doOnDetach(View var0, Function1<? super View, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      if (!ViewCompat.isAttachedToWindow(var0)) {
         var1.invoke(var0);
      } else {
         var0.addOnAttachStateChangeListener((View.OnAttachStateChangeListener)(new View.OnAttachStateChangeListener(var0, var1) {
            final Function1<View, Unit> $action;
            final View $this_doOnDetach;

            public {
               this.$this_doOnDetach = var1;
               this.$action = var2;
            }

            public void onViewAttachedToWindow(View var1) {
               Intrinsics.checkNotNullParameter(var1, "view");
            }

            public void onViewDetachedFromWindow(View var1) {
               Intrinsics.checkNotNullParameter(var1, "view");
               this.$this_doOnDetach.removeOnAttachStateChangeListener((View.OnAttachStateChangeListener)this);
               this.$action.invoke(var1);
            }
         }));
      }

   }

   public static final void doOnLayout(View var0, Function1<? super View, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      if (ViewCompat.isLaidOut(var0) && !var0.isLayoutRequested()) {
         var1.invoke(var0);
      } else {
         var0.addOnLayoutChangeListener((View.OnLayoutChangeListener)(new View.OnLayoutChangeListener(var1) {
            final Function1 $action$inlined;

            public {
               this.$action$inlined = var1;
            }

            public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
               Intrinsics.checkNotNullParameter(var1, "view");
               var1.removeOnLayoutChangeListener((View.OnLayoutChangeListener)this);
               this.$action$inlined.invoke(var1);
            }
         }));
      }

   }

   public static final void doOnNextLayout(View var0, Function1<? super View, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      var0.addOnLayoutChangeListener((View.OnLayoutChangeListener)(new View.OnLayoutChangeListener(var1) {
         final Function1<View, Unit> $action;

         public {
            this.$action = var1;
         }

         public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
            Intrinsics.checkNotNullParameter(var1, "view");
            var1.removeOnLayoutChangeListener((View.OnLayoutChangeListener)this);
            this.$action.invoke(var1);
         }
      }));
   }

   public static final OneShotPreDrawListener doOnPreDraw(View var0, Function1<? super View, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      OneShotPreDrawListener var2 = OneShotPreDrawListener.add(var0, (Runnable)(new Runnable(var1, var0) {
         final Function1<View, Unit> $action;
         final View $this_doOnPreDraw;

         public {
            this.$action = var1;
            this.$this_doOnPreDraw = var2;
         }

         public final void run() {
            this.$action.invoke(this.$this_doOnPreDraw);
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var2, "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
      return var2;
   }

   public static final Bitmap drawToBitmap(View var0, Bitmap.Config var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "config");
      if (ViewCompat.isLaidOut(var0)) {
         Bitmap var2 = Bitmap.createBitmap(var0.getWidth(), var0.getHeight(), var1);
         Intrinsics.checkNotNullExpressionValue(var2, "createBitmap(width, height, config)");
         Canvas var3 = new Canvas(var2);
         var3.translate(-((float)var0.getScrollX()), -((float)var0.getScrollY()));
         var0.draw(var3);
         return var2;
      } else {
         throw new IllegalStateException("View needs to be laid out before calling drawToBitmap()");
      }
   }

   // $FF: synthetic method
   public static Bitmap drawToBitmap$default(View var0, Bitmap.Config var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = Config.ARGB_8888;
      }

      return drawToBitmap(var0, var1);
   }

   public static final Sequence<View> getAllViews(View var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return SequencesKt.sequence((Function2)(new Function2<SequenceScope<? super View>, Continuation<? super Unit>, Object>(var0, (Continuation)null) {
         final View $this_allViews;
         private Object L$0;
         int label;

         {
            this.$this_allViews = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_allViews, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(SequenceScope<? super View> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            SequenceScope var3;
            SequenceScope var7;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return Unit.INSTANCE;
               }

               var3 = (SequenceScope)this.L$0;
               ResultKt.throwOnFailure(var1);
               var7 = var3;
            } else {
               ResultKt.throwOnFailure(var1);
               var3 = (SequenceScope)this.L$0;
               View var6 = this.$this_allViews;
               Continuation var5 = (Continuation)this;
               this.L$0 = var3;
               this.label = 1;
               var7 = var3;
               if (var3.yield(var6, var5) == var4) {
                  return var4;
               }
            }

            View var8 = this.$this_allViews;
            if (var8 instanceof ViewGroup) {
               Sequence var10 = ViewGroupKt.getDescendants((ViewGroup)var8);
               Continuation var9 = (Continuation)this;
               this.L$0 = null;
               this.label = 2;
               if (var7.yieldAll(var10, var9) == var4) {
                  return var4;
               }
            }

            return Unit.INSTANCE;
         }
      }));
   }

   public static final Sequence<ViewParent> getAncestors(View var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return SequencesKt.generateSequence(var0.getParent(), (Function1)null.INSTANCE);
   }

   public static final int getMarginBottom(View var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ViewGroup.LayoutParams var2 = var0.getLayoutParams();
      ViewGroup.MarginLayoutParams var3;
      if (var2 instanceof ViewGroup.MarginLayoutParams) {
         var3 = (ViewGroup.MarginLayoutParams)var2;
      } else {
         var3 = null;
      }

      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.bottomMargin;
      }

      return var1;
   }

   public static final int getMarginEnd(View var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ViewGroup.LayoutParams var2 = var0.getLayoutParams();
      int var1;
      if (var2 instanceof ViewGroup.MarginLayoutParams) {
         var1 = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams)var2);
      } else {
         var1 = 0;
      }

      return var1;
   }

   public static final int getMarginLeft(View var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ViewGroup.LayoutParams var2 = var0.getLayoutParams();
      ViewGroup.MarginLayoutParams var3;
      if (var2 instanceof ViewGroup.MarginLayoutParams) {
         var3 = (ViewGroup.MarginLayoutParams)var2;
      } else {
         var3 = null;
      }

      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.leftMargin;
      }

      return var1;
   }

   public static final int getMarginRight(View var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ViewGroup.LayoutParams var2 = var0.getLayoutParams();
      ViewGroup.MarginLayoutParams var3;
      if (var2 instanceof ViewGroup.MarginLayoutParams) {
         var3 = (ViewGroup.MarginLayoutParams)var2;
      } else {
         var3 = null;
      }

      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.rightMargin;
      }

      return var1;
   }

   public static final int getMarginStart(View var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ViewGroup.LayoutParams var2 = var0.getLayoutParams();
      int var1;
      if (var2 instanceof ViewGroup.MarginLayoutParams) {
         var1 = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams)var2);
      } else {
         var1 = 0;
      }

      return var1;
   }

   public static final int getMarginTop(View var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ViewGroup.LayoutParams var2 = var0.getLayoutParams();
      ViewGroup.MarginLayoutParams var3;
      if (var2 instanceof ViewGroup.MarginLayoutParams) {
         var3 = (ViewGroup.MarginLayoutParams)var2;
      } else {
         var3 = null;
      }

      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.topMargin;
      }

      return var1;
   }

   public static final boolean isGone(View var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.getVisibility() == 8) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isInvisible(View var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.getVisibility() == 4) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isVisible(View var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.getVisibility() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final Runnable postDelayed(View var0, long var1, Function0<Unit> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "action");
      Runnable var4 = (Runnable)(new Runnable(var3) {
         final Function0<Unit> $action;

         public {
            this.$action = var1;
         }

         public final void run() {
            this.$action.invoke();
         }
      });
      var0.postDelayed(var4, var1);
      return var4;
   }

   public static final Runnable postOnAnimationDelayed(View var0, long var1, Function0<Unit> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "action");
      Runnable var4 = (Runnable)(new Runnable(var3) {
         final Function0<Unit> $action;

         public {
            this.$action = var1;
         }

         public final void run() {
            this.$action.invoke();
         }
      });
      var0.postOnAnimationDelayed(var4, var1);
      return var4;
   }

   public static final void setGone(View var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      byte var2;
      if (var1) {
         var2 = 8;
      } else {
         var2 = 0;
      }

      var0.setVisibility(var2);
   }

   public static final void setInvisible(View var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      byte var2;
      if (var1) {
         var2 = 4;
      } else {
         var2 = 0;
      }

      var0.setVisibility(var2);
   }

   public static final void setPadding(View var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.setPadding(var1, var1, var1, var1);
   }

   public static final void setVisible(View var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      byte var2;
      if (var1) {
         var2 = 0;
      } else {
         var2 = 8;
      }

      var0.setVisibility(var2);
   }

   public static final void updateLayoutParams(View var0, Function1<? super ViewGroup.LayoutParams, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "block");
      ViewGroup.LayoutParams var2 = var0.getLayoutParams();
      Objects.requireNonNull(var2, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
      var1.invoke(var2);
      var0.setLayoutParams(var2);
   }

   // $FF: synthetic method
   public static final <T extends ViewGroup.LayoutParams> void updateLayoutParamsTyped(View var0, Function1<? super T, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "block");
      ViewGroup.LayoutParams var2 = var0.getLayoutParams();
      Intrinsics.reifiedOperationMarker(1, "T");
      ViewGroup.LayoutParams var3 = (ViewGroup.LayoutParams)var2;
      var1.invoke(var2);
      var0.setLayoutParams(var2);
   }

   public static final void updatePadding(View var0, int var1, int var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.setPadding(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static void updatePadding$default(View var0, int var1, int var2, int var3, int var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.getPaddingLeft();
      }

      if ((var5 & 2) != 0) {
         var2 = var0.getPaddingTop();
      }

      if ((var5 & 4) != 0) {
         var3 = var0.getPaddingRight();
      }

      if ((var5 & 8) != 0) {
         var4 = var0.getPaddingBottom();
      }

      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.setPadding(var1, var2, var3, var4);
   }

   public static final void updatePaddingRelative(View var0, int var1, int var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.setPaddingRelative(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static void updatePaddingRelative$default(View var0, int var1, int var2, int var3, int var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.getPaddingStart();
      }

      if ((var5 & 2) != 0) {
         var2 = var0.getPaddingTop();
      }

      if ((var5 & 4) != 0) {
         var3 = var0.getPaddingEnd();
      }

      if ((var5 & 8) != 0) {
         var4 = var0.getPaddingBottom();
      }

      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.setPaddingRelative(var1, var2, var3, var4);
   }
}
