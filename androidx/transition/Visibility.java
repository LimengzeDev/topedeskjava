package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.TypedArrayUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public abstract class Visibility extends Transition {
   public static final int MODE_IN = 1;
   public static final int MODE_OUT = 2;
   private static final String PROPNAME_PARENT = "android:visibility:parent";
   private static final String PROPNAME_SCREEN_LOCATION = "android:visibility:screenLocation";
   static final String PROPNAME_VISIBILITY = "android:visibility:visibility";
   private static final String[] sTransitionProperties = new String[]{"android:visibility:visibility", "android:visibility:parent"};
   private int mMode = 3;

   public Visibility() {
   }

   public Visibility(Context var1, AttributeSet var2) {
      super(var1, var2);
      TypedArray var4 = var1.obtainStyledAttributes(var2, Styleable.VISIBILITY_TRANSITION);
      int var3 = TypedArrayUtils.getNamedInt(var4, (XmlResourceParser)var2, "transitionVisibilityMode", 0, 0);
      var4.recycle();
      if (var3 != 0) {
         this.setMode(var3);
      }

   }

   private void captureValues(TransitionValues var1) {
      int var2 = var1.view.getVisibility();
      var1.values.put("android:visibility:visibility", var2);
      var1.values.put("android:visibility:parent", var1.view.getParent());
      int[] var3 = new int[2];
      var1.view.getLocationOnScreen(var3);
      var1.values.put("android:visibility:screenLocation", var3);
   }

   private VisibilityInfo getVisibilityChangeInfo(TransitionValues var1, TransitionValues var2) {
      VisibilityInfo var3 = new VisibilityInfo();
      var3.mVisibilityChange = false;
      var3.mFadeIn = false;
      if (var1 != null && var1.values.containsKey("android:visibility:visibility")) {
         var3.mStartVisibility = (Integer)var1.values.get("android:visibility:visibility");
         var3.mStartParent = (ViewGroup)var1.values.get("android:visibility:parent");
      } else {
         var3.mStartVisibility = -1;
         var3.mStartParent = null;
      }

      if (var2 != null && var2.values.containsKey("android:visibility:visibility")) {
         var3.mEndVisibility = (Integer)var2.values.get("android:visibility:visibility");
         var3.mEndParent = (ViewGroup)var2.values.get("android:visibility:parent");
      } else {
         var3.mEndVisibility = -1;
         var3.mEndParent = null;
      }

      if (var1 != null && var2 != null) {
         if (var3.mStartVisibility == var3.mEndVisibility && var3.mStartParent == var3.mEndParent) {
            return var3;
         }

         if (var3.mStartVisibility != var3.mEndVisibility) {
            if (var3.mStartVisibility == 0) {
               var3.mFadeIn = false;
               var3.mVisibilityChange = true;
            } else if (var3.mEndVisibility == 0) {
               var3.mFadeIn = true;
               var3.mVisibilityChange = true;
            }
         } else if (var3.mEndParent == null) {
            var3.mFadeIn = false;
            var3.mVisibilityChange = true;
         } else if (var3.mStartParent == null) {
            var3.mFadeIn = true;
            var3.mVisibilityChange = true;
         }
      } else if (var1 == null && var3.mEndVisibility == 0) {
         var3.mFadeIn = true;
         var3.mVisibilityChange = true;
      } else if (var2 == null && var3.mStartVisibility == 0) {
         var3.mFadeIn = false;
         var3.mVisibilityChange = true;
      }

      return var3;
   }

   public void captureEndValues(TransitionValues var1) {
      this.captureValues(var1);
   }

   public void captureStartValues(TransitionValues var1) {
      this.captureValues(var1);
   }

   public Animator createAnimator(ViewGroup var1, TransitionValues var2, TransitionValues var3) {
      VisibilityInfo var4 = this.getVisibilityChangeInfo(var2, var3);
      if (var4.mVisibilityChange && (var4.mStartParent != null || var4.mEndParent != null)) {
         return var4.mFadeIn ? this.onAppear(var1, var2, var4.mStartVisibility, var3, var4.mEndVisibility) : this.onDisappear(var1, var2, var4.mStartVisibility, var3, var4.mEndVisibility);
      } else {
         return null;
      }
   }

   public int getMode() {
      return this.mMode;
   }

   public String[] getTransitionProperties() {
      return sTransitionProperties;
   }

   public boolean isTransitionRequired(TransitionValues var1, TransitionValues var2) {
      boolean var4 = false;
      if (var1 == null && var2 == null) {
         return false;
      } else if (var1 != null && var2 != null && var2.values.containsKey("android:visibility:visibility") != var1.values.containsKey("android:visibility:visibility")) {
         return false;
      } else {
         VisibilityInfo var5 = this.getVisibilityChangeInfo(var1, var2);
         boolean var3 = var4;
         if (var5.mVisibilityChange) {
            if (var5.mStartVisibility != 0) {
               var3 = var4;
               if (var5.mEndVisibility != 0) {
                  return var3;
               }
            }

            var3 = true;
         }

         return var3;
      }
   }

   public boolean isVisible(TransitionValues var1) {
      boolean var4 = false;
      if (var1 == null) {
         return false;
      } else {
         int var2 = (Integer)var1.values.get("android:visibility:visibility");
         View var5 = (View)var1.values.get("android:visibility:parent");
         boolean var3 = var4;
         if (var2 == 0) {
            var3 = var4;
            if (var5 != null) {
               var3 = true;
            }
         }

         return var3;
      }
   }

   public Animator onAppear(ViewGroup var1, View var2, TransitionValues var3, TransitionValues var4) {
      return null;
   }

   public Animator onAppear(ViewGroup var1, TransitionValues var2, int var3, TransitionValues var4, int var5) {
      if ((this.mMode & 1) == 1 && var4 != null) {
         if (var2 == null) {
            View var6 = (View)var4.view.getParent();
            if (this.getVisibilityChangeInfo(this.getMatchedTransitionValues(var6, false), this.getTransitionValues(var6, false)).mVisibilityChange) {
               return null;
            }
         }

         return this.onAppear(var1, var4.view, var2, var4);
      } else {
         return null;
      }
   }

   public Animator onDisappear(ViewGroup var1, View var2, TransitionValues var3, TransitionValues var4) {
      return null;
   }

   public Animator onDisappear(ViewGroup var1, TransitionValues var2, int var3, TransitionValues var4, int var5) {
      if ((this.mMode & 2) != 2) {
         return null;
      } else if (var2 == null) {
         return null;
      } else {
         View var10 = var2.view;
         View var8;
         if (var4 != null) {
            var8 = var4.view;
         } else {
            var8 = null;
         }

         View var7 = (View)var10.getTag(R.id.save_overlay_view);
         boolean var15;
         if (var7 != null) {
            var8 = null;
            var15 = true;
         } else {
            label102: {
               label100: {
                  if (var8 != null && var8.getParent() != null) {
                     if (var5 == 4 || var10 == var8) {
                        var7 = var8;
                        var15 = false;
                        var8 = null;
                        break label100;
                     }
                  } else if (var8 != null) {
                     var7 = null;
                     var15 = false;
                     break label100;
                  }

                  var8 = null;
                  var7 = null;
                  var15 = true;
               }

               label73: {
                  View var9 = var8;
                  if (var15) {
                     if (var10.getParent() == null) {
                        break label73;
                     }

                     var9 = var8;
                     if (var10.getParent() instanceof View) {
                        View var11 = (View)var10.getParent();
                        if (!this.getVisibilityChangeInfo(this.getTransitionValues(var11, true), this.getMatchedTransitionValues(var11, true)).mVisibilityChange) {
                           var9 = TransitionUtils.copyViewImage(var1, var10, var11);
                        } else {
                           var3 = var11.getId();
                           var9 = var8;
                           if (var11.getParent() == null) {
                              var9 = var8;
                              if (var3 != -1) {
                                 var9 = var8;
                                 if (var1.findViewById(var3) != null) {
                                    var9 = var8;
                                    if (this.mCanRemoveViews) {
                                       break label73;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  var15 = false;
                  var8 = var7;
                  var7 = var9;
                  break label102;
               }

               var8 = var7;
               var15 = false;
               var7 = var10;
            }
         }

         if (var7 != null) {
            if (!var15) {
               int[] var16 = (int[])var2.values.get("android:visibility:screenLocation");
               int var6 = var16[0];
               var5 = var16[1];
               var16 = new int[2];
               var1.getLocationOnScreen(var16);
               var7.offsetLeftAndRight(var6 - var16[0] - var7.getLeft());
               var7.offsetTopAndBottom(var5 - var16[1] - var7.getTop());
               ViewGroupUtils.getOverlay(var1).add(var7);
            }

            Animator var14 = this.onDisappear(var1, var7, var2, var4);
            if (!var15) {
               if (var14 == null) {
                  ViewGroupUtils.getOverlay(var1).remove(var7);
               } else {
                  var10.setTag(R.id.save_overlay_view, var7);
                  this.addListener(new TransitionListenerAdapter(this, var1, var7, var10) {
                     final Visibility this$0;
                     final View val$finalOverlayView;
                     final ViewGroup val$overlayHost;
                     final View val$startView;

                     {
                        this.this$0 = var1;
                        this.val$overlayHost = var2;
                        this.val$finalOverlayView = var3;
                        this.val$startView = var4;
                     }

                     public void onTransitionEnd(Transition var1) {
                        this.val$startView.setTag(R.id.save_overlay_view, (Object)null);
                        ViewGroupUtils.getOverlay(this.val$overlayHost).remove(this.val$finalOverlayView);
                        var1.removeListener(this);
                     }

                     public void onTransitionPause(Transition var1) {
                        ViewGroupUtils.getOverlay(this.val$overlayHost).remove(this.val$finalOverlayView);
                     }

                     public void onTransitionResume(Transition var1) {
                        if (this.val$finalOverlayView.getParent() == null) {
                           ViewGroupUtils.getOverlay(this.val$overlayHost).add(this.val$finalOverlayView);
                        } else {
                           this.this$0.cancel();
                        }

                     }
                  });
               }
            }

            return var14;
         } else if (var8 != null) {
            var3 = var8.getVisibility();
            ViewUtils.setTransitionVisibility(var8, 0);
            Animator var12 = this.onDisappear(var1, var8, var2, var4);
            if (var12 != null) {
               DisappearListener var13 = new DisappearListener(var8, var5, true);
               var12.addListener(var13);
               AnimatorUtils.addPauseListener(var12, var13);
               this.addListener(var13);
            } else {
               ViewUtils.setTransitionVisibility(var8, var3);
            }

            return var12;
         } else {
            return null;
         }
      }
   }

   public void setMode(int var1) {
      if ((var1 & -4) == 0) {
         this.mMode = var1;
      } else {
         throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
      }
   }

   private static class DisappearListener extends AnimatorListenerAdapter implements Transition.TransitionListener, AnimatorUtils.AnimatorPauseListenerCompat {
      boolean mCanceled = false;
      private final int mFinalVisibility;
      private boolean mLayoutSuppressed;
      private final ViewGroup mParent;
      private final boolean mSuppressLayout;
      private final View mView;

      DisappearListener(View var1, int var2, boolean var3) {
         this.mView = var1;
         this.mFinalVisibility = var2;
         this.mParent = (ViewGroup)var1.getParent();
         this.mSuppressLayout = var3;
         this.suppressLayout(true);
      }

      private void hideViewWhenNotCanceled() {
         if (!this.mCanceled) {
            ViewUtils.setTransitionVisibility(this.mView, this.mFinalVisibility);
            ViewGroup var1 = this.mParent;
            if (var1 != null) {
               var1.invalidate();
            }
         }

         this.suppressLayout(false);
      }

      private void suppressLayout(boolean var1) {
         if (this.mSuppressLayout && this.mLayoutSuppressed != var1) {
            ViewGroup var2 = this.mParent;
            if (var2 != null) {
               this.mLayoutSuppressed = var1;
               ViewGroupUtils.suppressLayout(var2, var1);
            }
         }

      }

      public void onAnimationCancel(Animator var1) {
         this.mCanceled = true;
      }

      public void onAnimationEnd(Animator var1) {
         this.hideViewWhenNotCanceled();
      }

      public void onAnimationPause(Animator var1) {
         if (!this.mCanceled) {
            ViewUtils.setTransitionVisibility(this.mView, this.mFinalVisibility);
         }

      }

      public void onAnimationRepeat(Animator var1) {
      }

      public void onAnimationResume(Animator var1) {
         if (!this.mCanceled) {
            ViewUtils.setTransitionVisibility(this.mView, 0);
         }

      }

      public void onAnimationStart(Animator var1) {
      }

      public void onTransitionCancel(Transition var1) {
      }

      public void onTransitionEnd(Transition var1) {
         this.hideViewWhenNotCanceled();
         var1.removeListener(this);
      }

      public void onTransitionPause(Transition var1) {
         this.suppressLayout(false);
      }

      public void onTransitionResume(Transition var1) {
         this.suppressLayout(true);
      }

      public void onTransitionStart(Transition var1) {
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface Mode {
   }

   private static class VisibilityInfo {
      ViewGroup mEndParent;
      int mEndVisibility;
      boolean mFadeIn;
      ViewGroup mStartParent;
      int mStartVisibility;
      boolean mVisibilityChange;

      VisibilityInfo() {
      }
   }
}
