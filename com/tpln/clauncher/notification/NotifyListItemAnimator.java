package com.tpln.clauncher.notification;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u0016\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"},
   d2 = {"Lcom/tpln/clauncher/notification/NotifyListItemAnimator;", "Landroidx/recyclerview/widget/DefaultItemAnimator;", "onAnimationEndCallback", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "animateAdd", "", "holder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "animateRemove", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class NotifyListItemAnimator extends DefaultItemAnimator {
   private final Function0<Unit> onAnimationEndCallback;

   // $FF: synthetic method
   public static void $r8$lambda$0B_E_6jZ6wGey1rRPgw56K4T_KU/* $FF was: $r8$lambda$0B-E-6jZ6wGey1rRPgw56K4T-KU*/(NotifyListItemAnimator var0, RecyclerView.ViewHolder var1) {
      animateAdd$lambda$0(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$EDuNf_uFxqRwhJTcr3tPTQdDp00/* $FF was: $r8$lambda$EDuNf-uFxqRwhJTcr3tPTQdDp00*/(NotifyListItemAnimator var0, RecyclerView.ViewHolder var1) {
      animateRemove$lambda$1(var0, var1);
   }

   public NotifyListItemAnimator() {
      this((Function0)null, 1, (DefaultConstructorMarker)null);
   }

   public NotifyListItemAnimator(Function0<Unit> var1) {
      this.onAnimationEndCallback = var1;
   }

   // $FF: synthetic method
   public NotifyListItemAnimator(Function0 var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   private static final void animateAdd$lambda$0(NotifyListItemAnimator var0, RecyclerView.ViewHolder var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.dispatchAddFinished(var1);
      Function0 var2 = var0.onAnimationEndCallback;
      if (var2 != null) {
         var2.invoke();
      }

   }

   private static final void animateRemove$lambda$1(NotifyListItemAnimator var0, RecyclerView.ViewHolder var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.dispatchRemoveFinished(var1);
      Function0 var2 = var0.onAnimationEndCallback;
      if (var2 != null) {
         var2.invoke();
      }

   }

   public boolean animateAdd(RecyclerView.ViewHolder var1) {
      Object var4 = null;
      View var2;
      if (var1 != null) {
         var2 = var1.itemView;
      } else {
         var2 = null;
      }

      if (var2 != null) {
         Float var3 = (Float)var4;
         if (var1 != null) {
            View var5 = var1.itemView;
            var3 = (Float)var4;
            if (var5 != null) {
               var3 = (float)var5.getHeight();
            }
         }

         Intrinsics.checkNotNull(var3);
         var2.setTranslationY(-var3);
      }

      if (var1 != null) {
         var2 = var1.itemView;
         if (var2 != null) {
            ViewPropertyAnimator var7 = var2.animate();
            if (var7 != null) {
               var7 = var7.translationY(0.0F);
               if (var7 != null) {
                  var7 = var7.setDuration(300L);
                  if (var7 != null) {
                     ViewPropertyAnimator var6 = var7.withEndAction(new NotifyListItemAnimator$$ExternalSyntheticLambda0(this, var1));
                     if (var6 != null) {
                        var6.start();
                     }
                  }
               }
            }
         }
      }

      return true;
   }

   public boolean animateRemove(RecyclerView.ViewHolder var1) {
      if (var1 != null) {
         View var2 = var1.itemView;
         if (var2 != null) {
            ViewPropertyAnimator var4 = var2.animate();
            if (var4 != null) {
               var4 = var4.translationY(-((float)var1.itemView.getHeight()));
               if (var4 != null) {
                  var4 = var4.setDuration(300L);
                  if (var4 != null) {
                     ViewPropertyAnimator var3 = var4.withEndAction(new NotifyListItemAnimator$$ExternalSyntheticLambda1(this, var1));
                     if (var3 != null) {
                        var3.start();
                     }
                  }
               }
            }
         }
      }

      return true;
   }
}
