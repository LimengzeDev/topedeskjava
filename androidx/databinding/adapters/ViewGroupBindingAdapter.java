package androidx.databinding.adapters;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

public class ViewGroupBindingAdapter {
   public static void setAnimateLayoutChanges(ViewGroup var0, boolean var1) {
      if (var1) {
         var0.setLayoutTransition(new LayoutTransition());
      } else {
         var0.setLayoutTransition((LayoutTransition)null);
      }

   }

   public static void setListener(ViewGroup var0, OnAnimationStart var1, OnAnimationEnd var2, OnAnimationRepeat var3) {
      if (var1 == null && var2 == null && var3 == null) {
         var0.setLayoutAnimationListener((Animation.AnimationListener)null);
      } else {
         var0.setLayoutAnimationListener(new Animation.AnimationListener(var1, var2, var3) {
            final OnAnimationEnd val$end;
            final OnAnimationRepeat val$repeat;
            final OnAnimationStart val$start;

            {
               this.val$start = var1;
               this.val$end = var2;
               this.val$repeat = var3;
            }

            public void onAnimationEnd(Animation var1) {
               OnAnimationEnd var2 = this.val$end;
               if (var2 != null) {
                  var2.onAnimationEnd(var1);
               }

            }

            public void onAnimationRepeat(Animation var1) {
               OnAnimationRepeat var2 = this.val$repeat;
               if (var2 != null) {
                  var2.onAnimationRepeat(var1);
               }

            }

            public void onAnimationStart(Animation var1) {
               OnAnimationStart var2 = this.val$start;
               if (var2 != null) {
                  var2.onAnimationStart(var1);
               }

            }
         });
      }

   }

   public static void setListener(ViewGroup var0, OnChildViewAdded var1, OnChildViewRemoved var2) {
      if (var1 == null && var2 == null) {
         var0.setOnHierarchyChangeListener((ViewGroup.OnHierarchyChangeListener)null);
      } else {
         var0.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener(var1, var2) {
            final OnChildViewAdded val$added;
            final OnChildViewRemoved val$removed;

            {
               this.val$added = var1;
               this.val$removed = var2;
            }

            public void onChildViewAdded(View var1, View var2) {
               OnChildViewAdded var3 = this.val$added;
               if (var3 != null) {
                  var3.onChildViewAdded(var1, var2);
               }

            }

            public void onChildViewRemoved(View var1, View var2) {
               OnChildViewRemoved var3 = this.val$removed;
               if (var3 != null) {
                  var3.onChildViewRemoved(var1, var2);
               }

            }
         });
      }

   }

   public interface OnAnimationEnd {
      void onAnimationEnd(Animation var1);
   }

   public interface OnAnimationRepeat {
      void onAnimationRepeat(Animation var1);
   }

   public interface OnAnimationStart {
      void onAnimationStart(Animation var1);
   }

   public interface OnChildViewAdded {
      void onChildViewAdded(View var1, View var2);
   }

   public interface OnChildViewRemoved {
      void onChildViewRemoved(View var1, View var2);
   }
}
