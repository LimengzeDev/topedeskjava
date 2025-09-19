package com.tpln.view.widget.guideview;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

public class GuideBuilder {
   private boolean mBuilt;
   private List<Component> mComponents = new ArrayList();
   private Configuration mConfiguration = new Configuration();
   private OnSlideListener mOnSlideListener;
   private OnVisibilityChangedListener mOnVisibilityChangedListener;

   public GuideBuilder addComponent(Component var1) {
      if (!this.mBuilt) {
         this.mComponents.add(var1);
         return this;
      } else {
         throw new BuildException("Already created, rebuild a new one.");
      }
   }

   public Guide createGuide() {
      Guide var1 = new Guide();
      Component[] var2 = new Component[this.mComponents.size()];
      var1.setComponents((Component[])this.mComponents.toArray(var2));
      var1.setConfiguration(this.mConfiguration);
      var1.setCallback(this.mOnVisibilityChangedListener);
      var1.setOnSlideListener(this.mOnSlideListener);
      this.mComponents = null;
      this.mConfiguration = null;
      this.mOnVisibilityChangedListener = null;
      this.mBuilt = true;
      return var1;
   }

   public GuideBuilder setAlpha(int var1) {
      if (this.mBuilt) {
         throw new BuildException("Already created. rebuild a new one.");
      } else {
         int var2;
         label14: {
            if (var1 >= 0) {
               var2 = var1;
               if (var1 <= 255) {
                  break label14;
               }
            }

            var2 = 0;
         }

         this.mConfiguration.mAlpha = var2;
         return this;
      }
   }

   public GuideBuilder setAutoDismiss(boolean var1) {
      if (!this.mBuilt) {
         this.mConfiguration.mAutoDismiss = var1;
         return this;
      } else {
         throw new BuildException("Already created, rebuild a new one.");
      }
   }

   public GuideBuilder setEnterAnimationId(int var1) {
      if (!this.mBuilt) {
         this.mConfiguration.mEnterAnimationId = var1;
         return this;
      } else {
         throw new BuildException("Already created. rebuild a new one.");
      }
   }

   public GuideBuilder setExitAnimationId(int var1) {
      if (!this.mBuilt) {
         this.mConfiguration.mExitAnimationId = var1;
         return this;
      } else {
         throw new BuildException("Already created. rebuild a new one.");
      }
   }

   public GuideBuilder setFullingColorId(int var1) {
      if (!this.mBuilt) {
         this.mConfiguration.mFullingColorId = var1;
         return this;
      } else {
         throw new BuildException("Already created. rebuild a new one.");
      }
   }

   public GuideBuilder setHighTargetCorner(int var1) {
      if (!this.mBuilt) {
         if (var1 < 0) {
            this.mConfiguration.mCorner = 0;
         }

         this.mConfiguration.mCorner = var1;
         return this;
      } else {
         throw new BuildException("Already created. rebuild a new one.");
      }
   }

   public GuideBuilder setHighTargetGraphStyle(int var1) {
      if (!this.mBuilt) {
         this.mConfiguration.mGraphStyle = var1;
         return this;
      } else {
         throw new BuildException("Already created. rebuild a new one.");
      }
   }

   public GuideBuilder setHighTargetPadding(int var1) {
      if (!this.mBuilt) {
         if (var1 < 0) {
            this.mConfiguration.mPadding = 0;
         }

         this.mConfiguration.mPadding = var1;
         return this;
      } else {
         throw new BuildException("Already created. rebuild a new one.");
      }
   }

   public GuideBuilder setHighTargetPaddingBottom(int var1) {
      if (!this.mBuilt) {
         if (var1 < 0) {
            this.mConfiguration.mPaddingBottom = 0;
         }

         this.mConfiguration.mPaddingBottom = var1;
         return this;
      } else {
         throw new BuildException("Already created. rebuild a new one.");
      }
   }

   public GuideBuilder setHighTargetPaddingLeft(int var1) {
      if (!this.mBuilt) {
         if (var1 < 0) {
            this.mConfiguration.mPaddingLeft = 0;
         }

         this.mConfiguration.mPaddingLeft = var1;
         return this;
      } else {
         throw new BuildException("Already created. rebuild a new one.");
      }
   }

   public GuideBuilder setHighTargetPaddingRight(int var1) {
      if (!this.mBuilt) {
         if (var1 < 0) {
            this.mConfiguration.mPaddingRight = 0;
         }

         this.mConfiguration.mPaddingRight = var1;
         return this;
      } else {
         throw new BuildException("Already created. rebuild a new one.");
      }
   }

   public GuideBuilder setHighTargetPaddingTop(int var1) {
      if (!this.mBuilt) {
         if (var1 < 0) {
            this.mConfiguration.mPaddingTop = 0;
         }

         this.mConfiguration.mPaddingTop = var1;
         return this;
      } else {
         throw new BuildException("Already created. rebuild a new one.");
      }
   }

   public GuideBuilder setOnSlideListener(OnSlideListener var1) {
      if (!this.mBuilt) {
         this.mOnSlideListener = var1;
         return this;
      } else {
         throw new BuildException("Already created, rebuild a new one.");
      }
   }

   public GuideBuilder setOnVisibilityChangedListener(OnVisibilityChangedListener var1) {
      if (!this.mBuilt) {
         this.mOnVisibilityChangedListener = var1;
         return this;
      } else {
         throw new BuildException("Already created, rebuild a new one.");
      }
   }

   public GuideBuilder setOutsideTouchable(boolean var1) {
      this.mConfiguration.mOutsideTouchable = var1;
      return this;
   }

   public GuideBuilder setOverlayTarget(boolean var1) {
      if (!this.mBuilt) {
         this.mConfiguration.mOverlayTarget = var1;
         return this;
      } else {
         throw new BuildException("Already created, rebuild a new one.");
      }
   }

   public GuideBuilder setTargetView(View var1) {
      if (!this.mBuilt) {
         this.mConfiguration.mTargetView = var1;
         return this;
      } else {
         throw new BuildException("Already created. rebuild a new one.");
      }
   }

   public GuideBuilder setTargetViewId(int var1) {
      if (!this.mBuilt) {
         this.mConfiguration.mTargetViewId = var1;
         return this;
      } else {
         throw new BuildException("Already created. rebuild a new one.");
      }
   }

   public interface OnSlideListener {
      void onSlideListener(SlideState var1);
   }

   public interface OnVisibilityChangedListener {
      void onDismiss();

      void onShown();
   }

   public static enum SlideState {
      private static final SlideState[] $VALUES = $values();
      DOWN,
      UP;

      // $FF: synthetic method
      private static SlideState[] $values() {
         return new SlideState[]{UP, DOWN};
      }
   }
}
