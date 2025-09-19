package androidx.core.animation;

import android.animation.Animator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001a¤\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00022#\b\u0006\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\bø\u0001\u0000\u001aZ\u0010\f\u001a\u00020\r*\u00020\u00022#\b\u0006\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0087\bø\u0001\u0000\u001a5\u0010\u0010\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\bø\u0001\u0000\u001a5\u0010\u0012\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\bø\u0001\u0000\u001a5\u0010\u0013\u001a\u00020\r*\u00020\u00022#\b\u0004\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0087\bø\u0001\u0000\u001a5\u0010\u0014\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\bø\u0001\u0000\u001a5\u0010\u0015\u001a\u00020\r*\u00020\u00022#\b\u0004\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0087\bø\u0001\u0000\u001a5\u0010\u0016\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0017"},
   d2 = {"addListener", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "onEnd", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "animator", "", "onStart", "onCancel", "onRepeat", "addPauseListener", "Landroid/animation/Animator$AnimatorPauseListener;", "onResume", "onPause", "doOnCancel", "action", "doOnEnd", "doOnPause", "doOnRepeat", "doOnResume", "doOnStart", "core-ktx_release"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class AnimatorKt {
   public static final Animator.AnimatorListener addListener(Animator var0, Function1<? super Animator, Unit> var1, Function1<? super Animator, Unit> var2, Function1<? super Animator, Unit> var3, Function1<? super Animator, Unit> var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "onEnd");
      Intrinsics.checkNotNullParameter(var2, "onStart");
      Intrinsics.checkNotNullParameter(var3, "onCancel");
      Intrinsics.checkNotNullParameter(var4, "onRepeat");
      Animator.AnimatorListener var5 = (Animator.AnimatorListener)(new Animator.AnimatorListener(var4, var1, var3, var2) {
         final Function1<Animator, Unit> $onCancel;
         final Function1<Animator, Unit> $onEnd;
         final Function1<Animator, Unit> $onRepeat;
         final Function1<Animator, Unit> $onStart;

         public {
            this.$onRepeat = var1;
            this.$onEnd = var2;
            this.$onCancel = var3;
            this.$onStart = var4;
         }

         public void onAnimationCancel(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onCancel.invoke(var1);
         }

         public void onAnimationEnd(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onEnd.invoke(var1);
         }

         public void onAnimationRepeat(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onRepeat.invoke(var1);
         }

         public void onAnimationStart(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onStart.invoke(var1);
         }
      });
      var0.addListener(var5);
      return var5;
   }

   // $FF: synthetic method
   public static Animator.AnimatorListener addListener$default(Animator var0, Function1 var1, Function1 var2, Function1 var3, Function1 var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = (Function1)null.INSTANCE;
      }

      if ((var5 & 2) != 0) {
         var2 = (Function1)null.INSTANCE;
      }

      if ((var5 & 4) != 0) {
         var3 = (Function1)null.INSTANCE;
      }

      if ((var5 & 8) != 0) {
         var4 = (Function1)null.INSTANCE;
      }

      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "onEnd");
      Intrinsics.checkNotNullParameter(var2, "onStart");
      Intrinsics.checkNotNullParameter(var3, "onCancel");
      Intrinsics.checkNotNullParameter(var4, "onRepeat");
      Animator.AnimatorListener var7 = (Animator.AnimatorListener)(new Animator.AnimatorListener(var4, var1, var3, var2) {
         final Function1<Animator, Unit> $onCancel;
         final Function1<Animator, Unit> $onEnd;
         final Function1<Animator, Unit> $onRepeat;
         final Function1<Animator, Unit> $onStart;

         public {
            this.$onRepeat = var1;
            this.$onEnd = var2;
            this.$onCancel = var3;
            this.$onStart = var4;
         }

         public void onAnimationCancel(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onCancel.invoke(var1);
         }

         public void onAnimationEnd(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onEnd.invoke(var1);
         }

         public void onAnimationRepeat(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onRepeat.invoke(var1);
         }

         public void onAnimationStart(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onStart.invoke(var1);
         }
      });
      var0.addListener(var7);
      return var7;
   }

   public static final Animator.AnimatorPauseListener addPauseListener(Animator var0, Function1<? super Animator, Unit> var1, Function1<? super Animator, Unit> var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "onResume");
      Intrinsics.checkNotNullParameter(var2, "onPause");
      Animator.AnimatorPauseListener var3 = (Animator.AnimatorPauseListener)(new Animator.AnimatorPauseListener(var2, var1) {
         final Function1<Animator, Unit> $onPause;
         final Function1<Animator, Unit> $onResume;

         public {
            this.$onPause = var1;
            this.$onResume = var2;
         }

         public void onAnimationPause(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onPause.invoke(var1);
         }

         public void onAnimationResume(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onResume.invoke(var1);
         }
      });
      var0.addPauseListener(var3);
      return var3;
   }

   // $FF: synthetic method
   public static Animator.AnimatorPauseListener addPauseListener$default(Animator var0, Function1 var1, Function1 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = (Function1)null.INSTANCE;
      }

      if ((var3 & 2) != 0) {
         var2 = (Function1)null.INSTANCE;
      }

      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "onResume");
      Intrinsics.checkNotNullParameter(var2, "onPause");
      Animator.AnimatorPauseListener var5 = (Animator.AnimatorPauseListener)(new Animator.AnimatorPauseListener(var2, var1) {
         final Function1<Animator, Unit> $onPause;
         final Function1<Animator, Unit> $onResume;

         public {
            this.$onPause = var1;
            this.$onResume = var2;
         }

         public void onAnimationPause(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onPause.invoke(var1);
         }

         public void onAnimationResume(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onResume.invoke(var1);
         }
      });
      var0.addPauseListener(var5);
      return var5;
   }

   public static final Animator.AnimatorListener doOnCancel(Animator var0, Function1<? super Animator, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      Animator.AnimatorListener var2 = (Animator.AnimatorListener)(new Animator.AnimatorListener(var1) {
         final Function1 $onCancel;

         public {
            this.$onCancel = var1;
         }

         public void onAnimationCancel(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onCancel.invoke(var1);
         }

         public void onAnimationEnd(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
         }

         public void onAnimationRepeat(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
         }

         public void onAnimationStart(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
         }
      });
      var0.addListener(var2);
      return var2;
   }

   public static final Animator.AnimatorListener doOnEnd(Animator var0, Function1<? super Animator, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      Animator.AnimatorListener var2 = (Animator.AnimatorListener)(new Animator.AnimatorListener(var1) {
         final Function1 $onEnd;

         public {
            this.$onEnd = var1;
         }

         public void onAnimationCancel(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
         }

         public void onAnimationEnd(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onEnd.invoke(var1);
         }

         public void onAnimationRepeat(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
         }

         public void onAnimationStart(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
         }
      });
      var0.addListener(var2);
      return var2;
   }

   public static final Animator.AnimatorPauseListener doOnPause(Animator var0, Function1<? super Animator, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      Animator.AnimatorPauseListener var2 = (Animator.AnimatorPauseListener)(new Animator.AnimatorPauseListener(var1) {
         final Function1 $onPause;

         public {
            this.$onPause = var1;
         }

         public void onAnimationPause(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onPause.invoke(var1);
         }

         public void onAnimationResume(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
         }
      });
      var0.addPauseListener(var2);
      return var2;
   }

   public static final Animator.AnimatorListener doOnRepeat(Animator var0, Function1<? super Animator, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      Animator.AnimatorListener var2 = (Animator.AnimatorListener)(new Animator.AnimatorListener(var1) {
         final Function1 $onRepeat;

         public {
            this.$onRepeat = var1;
         }

         public void onAnimationCancel(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
         }

         public void onAnimationEnd(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
         }

         public void onAnimationRepeat(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onRepeat.invoke(var1);
         }

         public void onAnimationStart(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
         }
      });
      var0.addListener(var2);
      return var2;
   }

   public static final Animator.AnimatorPauseListener doOnResume(Animator var0, Function1<? super Animator, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      Animator.AnimatorPauseListener var2 = (Animator.AnimatorPauseListener)(new Animator.AnimatorPauseListener(var1) {
         final Function1 $onResume;

         public {
            this.$onResume = var1;
         }

         public void onAnimationPause(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
         }

         public void onAnimationResume(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onResume.invoke(var1);
         }
      });
      var0.addPauseListener(var2);
      return var2;
   }

   public static final Animator.AnimatorListener doOnStart(Animator var0, Function1<? super Animator, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      Animator.AnimatorListener var2 = (Animator.AnimatorListener)(new Animator.AnimatorListener(var1) {
         final Function1 $onStart;

         public {
            this.$onStart = var1;
         }

         public void onAnimationCancel(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
         }

         public void onAnimationEnd(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
         }

         public void onAnimationRepeat(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
         }

         public void onAnimationStart(Animator var1) {
            Intrinsics.checkNotNullParameter(var1, "animator");
            this.$onStart.invoke(var1);
         }
      });
      var0.addListener(var2);
      return var2;
   }
}
