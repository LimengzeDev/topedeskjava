package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import java.util.Map;

public class ChangeBounds extends Transition {
   private static final Property<View, PointF> BOTTOM_RIGHT_ONLY_PROPERTY = new Property<View, PointF>(PointF.class, "bottomRight") {
      public PointF get(View var1) {
         return null;
      }

      public void set(View var1, PointF var2) {
         ViewUtils.setLeftTopRightBottom(var1, var1.getLeft(), var1.getTop(), Math.round(var2.x), Math.round(var2.y));
      }
   };
   private static final Property<ViewBounds, PointF> BOTTOM_RIGHT_PROPERTY = new Property<ViewBounds, PointF>(PointF.class, "bottomRight") {
      public PointF get(ViewBounds var1) {
         return null;
      }

      public void set(ViewBounds var1, PointF var2) {
         var1.setBottomRight(var2);
      }
   };
   private static final Property<Drawable, PointF> DRAWABLE_ORIGIN_PROPERTY = new Property<Drawable, PointF>(PointF.class, "boundsOrigin") {
      private Rect mBounds = new Rect();

      public PointF get(Drawable var1) {
         var1.copyBounds(this.mBounds);
         return new PointF((float)this.mBounds.left, (float)this.mBounds.top);
      }

      public void set(Drawable var1, PointF var2) {
         var1.copyBounds(this.mBounds);
         this.mBounds.offsetTo(Math.round(var2.x), Math.round(var2.y));
         var1.setBounds(this.mBounds);
      }
   };
   private static final Property<View, PointF> POSITION_PROPERTY = new Property<View, PointF>(PointF.class, "position") {
      public PointF get(View var1) {
         return null;
      }

      public void set(View var1, PointF var2) {
         int var3 = Math.round(var2.x);
         int var4 = Math.round(var2.y);
         ViewUtils.setLeftTopRightBottom(var1, var3, var4, var1.getWidth() + var3, var1.getHeight() + var4);
      }
   };
   private static final String PROPNAME_BOUNDS = "android:changeBounds:bounds";
   private static final String PROPNAME_CLIP = "android:changeBounds:clip";
   private static final String PROPNAME_PARENT = "android:changeBounds:parent";
   private static final String PROPNAME_WINDOW_X = "android:changeBounds:windowX";
   private static final String PROPNAME_WINDOW_Y = "android:changeBounds:windowY";
   private static final Property<View, PointF> TOP_LEFT_ONLY_PROPERTY = new Property<View, PointF>(PointF.class, "topLeft") {
      public PointF get(View var1) {
         return null;
      }

      public void set(View var1, PointF var2) {
         ViewUtils.setLeftTopRightBottom(var1, Math.round(var2.x), Math.round(var2.y), var1.getRight(), var1.getBottom());
      }
   };
   private static final Property<ViewBounds, PointF> TOP_LEFT_PROPERTY = new Property<ViewBounds, PointF>(PointF.class, "topLeft") {
      public PointF get(ViewBounds var1) {
         return null;
      }

      public void set(ViewBounds var1, PointF var2) {
         var1.setTopLeft(var2);
      }
   };
   private static RectEvaluator sRectEvaluator = new RectEvaluator();
   private static final String[] sTransitionProperties = new String[]{"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
   private boolean mReparent = false;
   private boolean mResizeClip = false;
   private int[] mTempLocation = new int[2];

   public ChangeBounds() {
   }

   public ChangeBounds(Context var1, AttributeSet var2) {
      super(var1, var2);
      TypedArray var4 = var1.obtainStyledAttributes(var2, Styleable.CHANGE_BOUNDS);
      boolean var3 = TypedArrayUtils.getNamedBoolean(var4, (XmlResourceParser)var2, "resizeClip", 0, false);
      var4.recycle();
      this.setResizeClip(var3);
   }

   private void captureValues(TransitionValues var1) {
      View var2 = var1.view;
      if (ViewCompat.isLaidOut(var2) || var2.getWidth() != 0 || var2.getHeight() != 0) {
         var1.values.put("android:changeBounds:bounds", new Rect(var2.getLeft(), var2.getTop(), var2.getRight(), var2.getBottom()));
         var1.values.put("android:changeBounds:parent", var1.view.getParent());
         if (this.mReparent) {
            var1.view.getLocationInWindow(this.mTempLocation);
            var1.values.put("android:changeBounds:windowX", this.mTempLocation[0]);
            var1.values.put("android:changeBounds:windowY", this.mTempLocation[1]);
         }

         if (this.mResizeClip) {
            var1.values.put("android:changeBounds:clip", ViewCompat.getClipBounds(var2));
         }
      }

   }

   private boolean parentMatches(View var1, View var2) {
      boolean var5 = this.mReparent;
      boolean var4 = true;
      boolean var3 = var4;
      if (var5) {
         TransitionValues var6 = this.getMatchedTransitionValues(var1, true);
         if (var6 == null) {
            if (var1 == var2) {
               var3 = var4;
               return var3;
            }
         } else if (var2 == var6.view) {
            var3 = var4;
            return var3;
         }

         var3 = false;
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
      if (var2 != null && var3 != null) {
         Map var19 = var2.values;
         Map var20 = var3.values;
         ViewGroup var37 = (ViewGroup)var19.get("android:changeBounds:parent");
         ViewGroup var21 = (ViewGroup)var20.get("android:changeBounds:parent");
         if (var37 != null && var21 != null) {
            View var40 = var3.view;
            int var5;
            int var6;
            int var7;
            int var8;
            ObjectAnimator var31;
            if (this.parentMatches(var37, var21)) {
               Rect var39 = (Rect)var2.values.get("android:changeBounds:bounds");
               Rect var22 = (Rect)var3.values.get("android:changeBounds:bounds");
               int var12 = var39.left;
               int var9 = var22.left;
               var7 = var39.top;
               int var13 = var22.top;
               int var15 = var39.right;
               int var17 = var22.right;
               int var16 = var39.bottom;
               int var11 = var22.bottom;
               int var14 = var15 - var12;
               int var18 = var16 - var7;
               var8 = var17 - var9;
               int var10 = var11 - var13;
               Rect var27 = (Rect)var2.values.get("android:changeBounds:clip");
               var39 = (Rect)var3.values.get("android:changeBounds:clip");
               if (var14 != 0 && var18 != 0 || var8 != 0 && var10 != 0) {
                  label146: {
                     byte var36;
                     if (var12 == var9 && var7 == var13) {
                        var36 = 0;
                     } else {
                        var36 = 1;
                     }

                     if (var15 == var17) {
                        var5 = var36;
                        if (var16 == var11) {
                           break label146;
                        }
                     }

                     var5 = var36 + 1;
                  }
               } else {
                  var5 = 0;
               }

               label149: {
                  if (var27 == null || var27.equals(var39)) {
                     var6 = var5;
                     if (var27 != null) {
                        break label149;
                     }

                     var6 = var5;
                     if (var39 == null) {
                        break label149;
                     }
                  }

                  var6 = var5 + 1;
               }

               if (var6 > 0) {
                  Path var23;
                  Object var25;
                  if (!this.mResizeClip) {
                     ViewUtils.setLeftTopRightBottom(var40, var12, var7, var15, var16);
                     if (var6 == 2) {
                        if (var14 == var8 && var18 == var10) {
                           var23 = this.getPathMotion().getPath((float)var12, (float)var7, (float)var9, (float)var13);
                           var25 = ObjectAnimatorUtils.ofPointF(var40, POSITION_PROPERTY, var23);
                        } else {
                           ViewBounds var29 = new ViewBounds(var40);
                           var23 = this.getPathMotion().getPath((float)var12, (float)var7, (float)var9, (float)var13);
                           var31 = ObjectAnimatorUtils.ofPointF(var29, TOP_LEFT_PROPERTY, var23);
                           var23 = this.getPathMotion().getPath((float)var15, (float)var16, (float)var17, (float)var11);
                           ObjectAnimator var41 = ObjectAnimatorUtils.ofPointF(var29, BOTTOM_RIGHT_PROPERTY, var23);
                           var25 = new AnimatorSet();
                           ((AnimatorSet)var25).playTogether(new Animator[]{var31, var41});
                           ((AnimatorSet)var25).addListener(new AnimatorListenerAdapter(this, var29) {
                              private ViewBounds mViewBounds;
                              final ChangeBounds this$0;
                              final ViewBounds val$viewBounds;

                              {
                                 this.this$0 = var1;
                                 this.val$viewBounds = var2;
                                 this.mViewBounds = var2;
                              }
                           });
                        }
                     } else if (var12 == var9 && var7 == var13) {
                        var23 = this.getPathMotion().getPath((float)var15, (float)var16, (float)var17, (float)var11);
                        var25 = ObjectAnimatorUtils.ofPointF(var40, BOTTOM_RIGHT_ONLY_PROPERTY, var23);
                     } else {
                        var23 = this.getPathMotion().getPath((float)var12, (float)var7, (float)var9, (float)var13);
                        var25 = ObjectAnimatorUtils.ofPointF(var40, TOP_LEFT_ONLY_PROPERTY, var23);
                     }
                  } else {
                     ViewUtils.setLeftTopRightBottom(var40, var12, var7, Math.max(var14, var8) + var12, Math.max(var18, var10) + var7);
                     ObjectAnimator var34;
                     if (var12 == var9 && var7 == var13) {
                        var34 = null;
                     } else {
                        var23 = this.getPathMotion().getPath((float)var12, (float)var7, (float)var9, (float)var13);
                        var34 = ObjectAnimatorUtils.ofPointF(var40, POSITION_PROPERTY, var23);
                     }

                     if (var27 == null) {
                        var27 = new Rect(0, 0, var14, var18);
                     }

                     Rect var33;
                     if (var39 == null) {
                        var33 = new Rect(0, 0, var8, var10);
                     } else {
                        var33 = var39;
                     }

                     ObjectAnimator var32;
                     if (!var27.equals(var33)) {
                        ViewCompat.setClipBounds(var40, var27);
                        var32 = ObjectAnimator.ofObject(var40, "clipBounds", sRectEvaluator, new Object[]{var27, var33});
                        var32.addListener(new AnimatorListenerAdapter(this, var40, var39, var9, var13, var17, var11) {
                           private boolean mIsCanceled;
                           final ChangeBounds this$0;
                           final int val$endBottom;
                           final int val$endLeft;
                           final int val$endRight;
                           final int val$endTop;
                           final Rect val$finalClip;
                           final View val$view;

                           {
                              this.this$0 = var1;
                              this.val$view = var2;
                              this.val$finalClip = var3;
                              this.val$endLeft = var4;
                              this.val$endTop = var5;
                              this.val$endRight = var6;
                              this.val$endBottom = var7;
                           }

                           public void onAnimationCancel(Animator var1) {
                              this.mIsCanceled = true;
                           }

                           public void onAnimationEnd(Animator var1) {
                              if (!this.mIsCanceled) {
                                 ViewCompat.setClipBounds(this.val$view, this.val$finalClip);
                                 ViewUtils.setLeftTopRightBottom(this.val$view, this.val$endLeft, this.val$endTop, this.val$endRight, this.val$endBottom);
                              }

                           }
                        });
                     } else {
                        var32 = null;
                     }

                     var25 = TransitionUtils.mergeAnimators(var34, var32);
                  }

                  if (var40.getParent() instanceof ViewGroup) {
                     ViewGroup var35 = (ViewGroup)var40.getParent();
                     ViewGroupUtils.suppressLayout(var35, true);
                     this.addListener(new TransitionListenerAdapter(this, var35) {
                        boolean mCanceled;
                        final ChangeBounds this$0;
                        final ViewGroup val$parent;

                        {
                           this.this$0 = var1;
                           this.val$parent = var2;
                           this.mCanceled = false;
                        }

                        public void onTransitionCancel(Transition var1) {
                           ViewGroupUtils.suppressLayout(this.val$parent, false);
                           this.mCanceled = true;
                        }

                        public void onTransitionEnd(Transition var1) {
                           if (!this.mCanceled) {
                              ViewGroupUtils.suppressLayout(this.val$parent, false);
                           }

                           var1.removeListener(this);
                        }

                        public void onTransitionPause(Transition var1) {
                           ViewGroupUtils.suppressLayout(this.val$parent, false);
                        }

                        public void onTransitionResume(Transition var1) {
                           ViewGroupUtils.suppressLayout(this.val$parent, true);
                        }
                     });
                  }

                  return (Animator)var25;
               }
            } else {
               var6 = (Integer)var2.values.get("android:changeBounds:windowX");
               var7 = (Integer)var2.values.get("android:changeBounds:windowY");
               var8 = (Integer)var3.values.get("android:changeBounds:windowX");
               var5 = (Integer)var3.values.get("android:changeBounds:windowY");
               if (var6 != var8 || var7 != var5) {
                  var1.getLocationInWindow(this.mTempLocation);
                  Bitmap var24 = Bitmap.createBitmap(var40.getWidth(), var40.getHeight(), Config.ARGB_8888);
                  var40.draw(new Canvas(var24));
                  BitmapDrawable var26 = new BitmapDrawable(var24);
                  float var4 = ViewUtils.getTransitionAlpha(var40);
                  ViewUtils.setTransitionAlpha(var40, 0.0F);
                  ViewUtils.getOverlay(var1).add(var26);
                  PathMotion var28 = this.getPathMotion();
                  int[] var38 = this.mTempLocation;
                  Path var30 = var28.getPath((float)(var6 - var38[0]), (float)(var7 - var38[1]), (float)(var8 - var38[0]), (float)(var5 - var38[1]));
                  var31 = ObjectAnimator.ofPropertyValuesHolder(var26, new PropertyValuesHolder[]{PropertyValuesHolderUtils.ofPointF(DRAWABLE_ORIGIN_PROPERTY, var30)});
                  var31.addListener(new AnimatorListenerAdapter(this, var1, var26, var40, var4) {
                     final ChangeBounds this$0;
                     final BitmapDrawable val$drawable;
                     final ViewGroup val$sceneRoot;
                     final float val$transitionAlpha;
                     final View val$view;

                     {
                        this.this$0 = var1;
                        this.val$sceneRoot = var2;
                        this.val$drawable = var3;
                        this.val$view = var4;
                        this.val$transitionAlpha = var5;
                     }

                     public void onAnimationEnd(Animator var1) {
                        ViewUtils.getOverlay(this.val$sceneRoot).remove(this.val$drawable);
                        ViewUtils.setTransitionAlpha(this.val$view, this.val$transitionAlpha);
                     }
                  });
                  return var31;
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public boolean getResizeClip() {
      return this.mResizeClip;
   }

   public String[] getTransitionProperties() {
      return sTransitionProperties;
   }

   public void setResizeClip(boolean var1) {
      this.mResizeClip = var1;
   }

   private static class ViewBounds {
      private int mBottom;
      private int mBottomRightCalls;
      private int mLeft;
      private int mRight;
      private int mTop;
      private int mTopLeftCalls;
      private View mView;

      ViewBounds(View var1) {
         this.mView = var1;
      }

      private void setLeftTopRightBottom() {
         ViewUtils.setLeftTopRightBottom(this.mView, this.mLeft, this.mTop, this.mRight, this.mBottom);
         this.mTopLeftCalls = 0;
         this.mBottomRightCalls = 0;
      }

      void setBottomRight(PointF var1) {
         this.mRight = Math.round(var1.x);
         this.mBottom = Math.round(var1.y);
         int var2 = this.mBottomRightCalls + 1;
         this.mBottomRightCalls = var2;
         if (this.mTopLeftCalls == var2) {
            this.setLeftTopRightBottom();
         }

      }

      void setTopLeft(PointF var1) {
         this.mLeft = Math.round(var1.x);
         this.mTop = Math.round(var1.y);
         int var2 = this.mTopLeftCalls + 1;
         this.mTopLeftCalls = var2;
         if (var2 == this.mBottomRightCalls) {
            this.setLeftTopRightBottom();
         }

      }
   }
}
