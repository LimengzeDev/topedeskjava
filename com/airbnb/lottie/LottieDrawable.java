package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.view.View;
import android.widget.ImageView;
import com.airbnb.lottie.manager.FontAssetManager;
import com.airbnb.lottie.manager.ImageAssetManager;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.CompositionLayer;
import com.airbnb.lottie.parser.LayerParser;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.LottieValueAnimator;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {
   public static final int INFINITE = -1;
   public static final int RESTART = 1;
   public static final int REVERSE = 2;
   private int alpha;
   private final LottieValueAnimator animator;
   private LottieComposition composition;
   private CompositionLayer compositionLayer;
   private boolean enableMergePaths;
   FontAssetDelegate fontAssetDelegate;
   private FontAssetManager fontAssetManager;
   private boolean ignoreSystemAnimationsDisabled;
   private ImageAssetDelegate imageAssetDelegate;
   private ImageAssetManager imageAssetManager;
   private String imageAssetsFolder;
   private boolean isApplyingOpacityToLayersEnabled;
   private boolean isDirty;
   private boolean isExtraScaleEnabled;
   private final ArrayList<LazyCompositionTask> lazyCompositionTasks;
   private final Matrix matrix = new Matrix();
   private boolean outlineMasksAndMattes;
   private boolean performanceTrackingEnabled;
   private final ValueAnimator.AnimatorUpdateListener progressUpdateListener;
   private boolean safeMode;
   private float scale;
   private boolean systemAnimationsEnabled;
   TextDelegate textDelegate;

   public LottieDrawable() {
      LottieValueAnimator var2 = new LottieValueAnimator();
      this.animator = var2;
      this.scale = 1.0F;
      this.systemAnimationsEnabled = true;
      this.ignoreSystemAnimationsDisabled = false;
      this.safeMode = false;
      this.lazyCompositionTasks = new ArrayList();
      ValueAnimator.AnimatorUpdateListener var1 = new ValueAnimator.AnimatorUpdateListener(this) {
         final LottieDrawable this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            if (this.this$0.compositionLayer != null) {
               this.this$0.compositionLayer.setProgress(this.this$0.animator.getAnimatedValueAbsolute());
            }

         }
      };
      this.progressUpdateListener = var1;
      this.alpha = 255;
      this.isExtraScaleEnabled = true;
      this.isDirty = false;
      var2.addUpdateListener(var1);
   }

   private boolean animationsEnabled() {
      boolean var1;
      if (!this.systemAnimationsEnabled && !this.ignoreSystemAnimationsDisabled) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private float aspectRatio(Rect var1) {
      return (float)var1.width() / (float)var1.height();
   }

   private boolean boundsMatchesCompositionAspectRatio() {
      LottieComposition var3 = this.composition;
      boolean var2 = true;
      boolean var1 = var2;
      if (var3 != null) {
         if (this.getBounds().isEmpty()) {
            var1 = var2;
         } else if (this.aspectRatio(this.getBounds()) == this.aspectRatio(var3.getBounds())) {
            var1 = var2;
         } else {
            var1 = false;
         }
      }

      return var1;
   }

   private void buildCompositionLayer() {
      CompositionLayer var1 = new CompositionLayer(this, LayerParser.parse(this.composition), this.composition.getLayers(), this.composition);
      this.compositionLayer = var1;
      if (this.outlineMasksAndMattes) {
         var1.setOutlineMasksAndMattes(true);
      }

   }

   private void drawInternal(Canvas var1) {
      if (!this.boundsMatchesCompositionAspectRatio()) {
         this.drawWithNewAspectRatio(var1);
      } else {
         this.drawWithOriginalAspectRatio(var1);
      }

   }

   private void drawWithNewAspectRatio(Canvas var1) {
      CompositionLayer var11 = this.compositionLayer;
      LottieComposition var13 = this.composition;
      if (var11 != null && var13 != null) {
         byte var10 = -1;
         Rect var12 = this.getBounds();
         float var3 = (float)var12.width() / (float)var13.getBounds().width();
         float var2 = (float)var12.height() / (float)var13.getBounds().height();
         int var9 = var10;
         float var5 = var3;
         float var6 = var2;
         if (this.isExtraScaleEnabled) {
            float var7 = Math.min(var3, var2);
            float var4;
            if (var7 < 1.0F) {
               var4 = 1.0F / var7;
               var3 /= var4;
               var2 /= var4;
            } else {
               var4 = 1.0F;
            }

            var9 = var10;
            var5 = var3;
            var6 = var2;
            if (var4 > 1.0F) {
               var9 = var1.save();
               float var8 = (float)var12.width() / 2.0F;
               var6 = (float)var12.height() / 2.0F;
               var5 = var8 * var7;
               var7 *= var6;
               var1.translate(var8 - var5, var6 - var7);
               var1.scale(var4, var4, var5, var7);
               var6 = var2;
               var5 = var3;
            }
         }

         this.matrix.reset();
         this.matrix.preScale(var5, var6);
         var11.draw(var1, this.matrix, this.alpha);
         if (var9 > 0) {
            var1.restoreToCount(var9);
         }
      }

   }

   private void drawWithOriginalAspectRatio(Canvas var1) {
      CompositionLayer var9 = this.compositionLayer;
      LottieComposition var10 = this.composition;
      if (var9 != null && var10 != null) {
         float var2 = this.scale;
         float var3 = this.getMaxScale(var1, var10);
         if (var2 > var3) {
            var2 = this.scale / var3;
         } else {
            var3 = var2;
            var2 = 1.0F;
         }

         int var8 = -1;
         if (var2 > 1.0F) {
            var8 = var1.save();
            float var5 = (float)var10.getBounds().width() / 2.0F;
            float var7 = (float)var10.getBounds().height() / 2.0F;
            float var6 = var5 * var3;
            float var4 = var7 * var3;
            var1.translate(this.getScale() * var5 - var6, this.getScale() * var7 - var4);
            var1.scale(var2, var2, var6, var4);
         }

         this.matrix.reset();
         this.matrix.preScale(var3, var3);
         var9.draw(var1, this.matrix, this.alpha);
         if (var8 > 0) {
            var1.restoreToCount(var8);
         }
      }

   }

   private Context getContext() {
      Drawable.Callback var1 = this.getCallback();
      if (var1 == null) {
         return null;
      } else {
         return var1 instanceof View ? ((View)var1).getContext() : null;
      }
   }

   private FontAssetManager getFontAssetManager() {
      if (this.getCallback() == null) {
         return null;
      } else {
         if (this.fontAssetManager == null) {
            this.fontAssetManager = new FontAssetManager(this.getCallback(), this.fontAssetDelegate);
         }

         return this.fontAssetManager;
      }
   }

   private ImageAssetManager getImageAssetManager() {
      if (this.getCallback() == null) {
         return null;
      } else {
         ImageAssetManager var1 = this.imageAssetManager;
         if (var1 != null && !var1.hasSameContext(this.getContext())) {
            this.imageAssetManager = null;
         }

         if (this.imageAssetManager == null) {
            this.imageAssetManager = new ImageAssetManager(this.getCallback(), this.imageAssetsFolder, this.imageAssetDelegate, this.composition.getImages());
         }

         return this.imageAssetManager;
      }
   }

   private float getMaxScale(Canvas var1, LottieComposition var2) {
      return Math.min((float)var1.getWidth() / (float)var2.getBounds().width(), (float)var1.getHeight() / (float)var2.getBounds().height());
   }

   public void addAnimatorListener(Animator.AnimatorListener var1) {
      this.animator.addListener(var1);
   }

   public void addAnimatorPauseListener(Animator.AnimatorPauseListener var1) {
      this.animator.addPauseListener(var1);
   }

   public void addAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener var1) {
      this.animator.addUpdateListener(var1);
   }

   public <T> void addValueCallback(KeyPath var1, T var2, LottieValueCallback<T> var3) {
      if (this.compositionLayer == null) {
         this.lazyCompositionTasks.add(new LazyCompositionTask(this, var1, var2, var3) {
            final LottieDrawable this$0;
            final LottieValueCallback val$callback;
            final KeyPath val$keyPath;
            final Object val$property;

            {
               this.this$0 = var1;
               this.val$keyPath = var2;
               this.val$property = var3;
               this.val$callback = var4;
            }

            public void run(LottieComposition var1) {
               this.this$0.addValueCallback(this.val$keyPath, this.val$property, this.val$callback);
            }
         });
      } else {
         KeyPath var5 = KeyPath.COMPOSITION;
         boolean var4 = true;
         if (var1 == var5) {
            this.compositionLayer.addValueCallback(var2, var3);
         } else if (var1.getResolvedElement() != null) {
            var1.getResolvedElement().addValueCallback(var2, var3);
         } else {
            List var6 = this.resolveKeyPath(var1);

            for(int var7 = 0; var7 < var6.size(); ++var7) {
               ((KeyPath)var6.get(var7)).getResolvedElement().addValueCallback(var2, var3);
            }

            var4 = true ^ var6.isEmpty();
         }

         if (var4) {
            this.invalidateSelf();
            if (var2 == LottieProperty.TIME_REMAP) {
               this.setProgress(this.getProgress());
            }
         }

      }
   }

   public <T> void addValueCallback(KeyPath var1, T var2, SimpleLottieValueCallback<T> var3) {
      this.addValueCallback(var1, var2, new LottieValueCallback<T>(this, var3) {
         final LottieDrawable this$0;
         final SimpleLottieValueCallback val$callback;

         {
            this.this$0 = var1;
            this.val$callback = var2;
         }

         public T getValue(LottieFrameInfo<T> var1) {
            return this.val$callback.getValue(var1);
         }
      });
   }

   public void cancelAnimation() {
      this.lazyCompositionTasks.clear();
      this.animator.cancel();
   }

   public void clearComposition() {
      if (this.animator.isRunning()) {
         this.animator.cancel();
      }

      this.composition = null;
      this.compositionLayer = null;
      this.imageAssetManager = null;
      this.animator.clearComposition();
      this.invalidateSelf();
   }

   public void disableExtraScaleModeInFitXY() {
      this.isExtraScaleEnabled = false;
   }

   public void draw(Canvas var1) {
      this.isDirty = false;
      L.beginSection("Drawable#draw");
      if (this.safeMode) {
         label25:
         try {
            this.drawInternal(var1);
         } catch (Throwable var3) {
            Logger.error("Lottie crashed in draw!", var3);
            break label25;
         }
      } else {
         this.drawInternal(var1);
      }

      L.endSection("Drawable#draw");
   }

   public void draw(Canvas var1, Matrix var2) {
      CompositionLayer var3 = this.compositionLayer;
      if (var3 != null) {
         var3.draw(var1, var2, this.alpha);
      }
   }

   public void enableMergePathsForKitKatAndAbove(boolean var1) {
      if (this.enableMergePaths != var1) {
         if (VERSION.SDK_INT < 19) {
            Logger.warning("Merge paths are not supported pre-Kit Kat.");
         } else {
            this.enableMergePaths = var1;
            if (this.composition != null) {
               this.buildCompositionLayer();
            }

         }
      }
   }

   public boolean enableMergePathsForKitKatAndAbove() {
      return this.enableMergePaths;
   }

   public void endAnimation() {
      this.lazyCompositionTasks.clear();
      this.animator.endAnimation();
   }

   public int getAlpha() {
      return this.alpha;
   }

   public LottieComposition getComposition() {
      return this.composition;
   }

   public int getFrame() {
      return (int)this.animator.getFrame();
   }

   public Bitmap getImageAsset(String var1) {
      ImageAssetManager var2 = this.getImageAssetManager();
      if (var2 != null) {
         return var2.bitmapForId(var1);
      } else {
         LottieComposition var4 = this.composition;
         LottieImageAsset var3;
         if (var4 == null) {
            var3 = null;
         } else {
            var3 = (LottieImageAsset)var4.getImages().get(var1);
         }

         return var3 != null ? var3.getBitmap() : null;
      }
   }

   public String getImageAssetsFolder() {
      return this.imageAssetsFolder;
   }

   public int getIntrinsicHeight() {
      LottieComposition var2 = this.composition;
      int var1;
      if (var2 == null) {
         var1 = -1;
      } else {
         var1 = (int)((float)var2.getBounds().height() * this.getScale());
      }

      return var1;
   }

   public int getIntrinsicWidth() {
      LottieComposition var2 = this.composition;
      int var1;
      if (var2 == null) {
         var1 = -1;
      } else {
         var1 = (int)((float)var2.getBounds().width() * this.getScale());
      }

      return var1;
   }

   public float getMaxFrame() {
      return this.animator.getMaxFrame();
   }

   public float getMinFrame() {
      return this.animator.getMinFrame();
   }

   public int getOpacity() {
      return -3;
   }

   public PerformanceTracker getPerformanceTracker() {
      LottieComposition var1 = this.composition;
      return var1 != null ? var1.getPerformanceTracker() : null;
   }

   public float getProgress() {
      return this.animator.getAnimatedValueAbsolute();
   }

   public int getRepeatCount() {
      return this.animator.getRepeatCount();
   }

   public int getRepeatMode() {
      return this.animator.getRepeatMode();
   }

   public float getScale() {
      return this.scale;
   }

   public float getSpeed() {
      return this.animator.getSpeed();
   }

   public TextDelegate getTextDelegate() {
      return this.textDelegate;
   }

   public Typeface getTypeface(String var1, String var2) {
      FontAssetManager var3 = this.getFontAssetManager();
      return var3 != null ? var3.getTypeface(var1, var2) : null;
   }

   public boolean hasMasks() {
      CompositionLayer var2 = this.compositionLayer;
      boolean var1;
      if (var2 != null && var2.hasMasks()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasMatte() {
      CompositionLayer var2 = this.compositionLayer;
      boolean var1;
      if (var2 != null && var2.hasMatte()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void invalidateDrawable(Drawable var1) {
      Drawable.Callback var2 = this.getCallback();
      if (var2 != null) {
         var2.invalidateDrawable(this);
      }
   }

   public void invalidateSelf() {
      if (!this.isDirty) {
         this.isDirty = true;
         Drawable.Callback var1 = this.getCallback();
         if (var1 != null) {
            var1.invalidateDrawable(this);
         }

      }
   }

   public boolean isAnimating() {
      LottieValueAnimator var1 = this.animator;
      return var1 == null ? false : var1.isRunning();
   }

   public boolean isApplyingOpacityToLayersEnabled() {
      return this.isApplyingOpacityToLayersEnabled;
   }

   public boolean isLooping() {
      boolean var1;
      if (this.animator.getRepeatCount() == -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isMergePathsEnabledForKitKatAndAbove() {
      return this.enableMergePaths;
   }

   public boolean isRunning() {
      return this.isAnimating();
   }

   @Deprecated
   public void loop(boolean var1) {
      LottieValueAnimator var3 = this.animator;
      byte var2;
      if (var1) {
         var2 = -1;
      } else {
         var2 = 0;
      }

      var3.setRepeatCount(var2);
   }

   public void pauseAnimation() {
      this.lazyCompositionTasks.clear();
      this.animator.pauseAnimation();
   }

   public void playAnimation() {
      if (this.compositionLayer == null) {
         this.lazyCompositionTasks.add(new LazyCompositionTask(this) {
            final LottieDrawable this$0;

            {
               this.this$0 = var1;
            }

            public void run(LottieComposition var1) {
               this.this$0.playAnimation();
            }
         });
      } else {
         if (this.animationsEnabled() || this.getRepeatCount() == 0) {
            this.animator.playAnimation();
         }

         if (!this.animationsEnabled()) {
            float var1;
            if (this.getSpeed() < 0.0F) {
               var1 = this.getMinFrame();
            } else {
               var1 = this.getMaxFrame();
            }

            this.setFrame((int)var1);
            this.animator.endAnimation();
         }

      }
   }

   public void removeAllAnimatorListeners() {
      this.animator.removeAllListeners();
   }

   public void removeAllUpdateListeners() {
      this.animator.removeAllUpdateListeners();
      this.animator.addUpdateListener(this.progressUpdateListener);
   }

   public void removeAnimatorListener(Animator.AnimatorListener var1) {
      this.animator.removeListener(var1);
   }

   public void removeAnimatorPauseListener(Animator.AnimatorPauseListener var1) {
      this.animator.removePauseListener(var1);
   }

   public void removeAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener var1) {
      this.animator.removeUpdateListener(var1);
   }

   public List<KeyPath> resolveKeyPath(KeyPath var1) {
      if (this.compositionLayer == null) {
         Logger.warning("Cannot resolve KeyPath. Composition is not set yet.");
         return Collections.emptyList();
      } else {
         ArrayList var2 = new ArrayList();
         this.compositionLayer.resolveKeyPath(var1, 0, var2, new KeyPath(new String[0]));
         return var2;
      }
   }

   public void resumeAnimation() {
      if (this.compositionLayer == null) {
         this.lazyCompositionTasks.add(new LazyCompositionTask(this) {
            final LottieDrawable this$0;

            {
               this.this$0 = var1;
            }

            public void run(LottieComposition var1) {
               this.this$0.resumeAnimation();
            }
         });
      } else {
         if (this.animationsEnabled() || this.getRepeatCount() == 0) {
            this.animator.resumeAnimation();
         }

         if (!this.animationsEnabled()) {
            float var1;
            if (this.getSpeed() < 0.0F) {
               var1 = this.getMinFrame();
            } else {
               var1 = this.getMaxFrame();
            }

            this.setFrame((int)var1);
            this.animator.endAnimation();
         }

      }
   }

   public void reverseAnimationSpeed() {
      this.animator.reverseAnimationSpeed();
   }

   public void scheduleDrawable(Drawable var1, Runnable var2, long var3) {
      Drawable.Callback var5 = this.getCallback();
      if (var5 != null) {
         var5.scheduleDrawable(this, var2, var3);
      }
   }

   public void setAlpha(int var1) {
      this.alpha = var1;
      this.invalidateSelf();
   }

   public void setApplyingOpacityToLayersEnabled(boolean var1) {
      this.isApplyingOpacityToLayersEnabled = var1;
   }

   public void setColorFilter(ColorFilter var1) {
      Logger.warning("Use addColorFilter instead.");
   }

   public boolean setComposition(LottieComposition var1) {
      if (this.composition == var1) {
         return false;
      } else {
         this.isDirty = false;
         this.clearComposition();
         this.composition = var1;
         this.buildCompositionLayer();
         this.animator.setComposition(var1);
         this.setProgress(this.animator.getAnimatedFraction());
         this.setScale(this.scale);

         for(Iterator var2 = (new ArrayList(this.lazyCompositionTasks)).iterator(); var2.hasNext(); var2.remove()) {
            LazyCompositionTask var3 = (LazyCompositionTask)var2.next();
            if (var3 != null) {
               var3.run(var1);
            }
         }

         this.lazyCompositionTasks.clear();
         var1.setPerformanceTrackingEnabled(this.performanceTrackingEnabled);
         Drawable.Callback var4 = this.getCallback();
         if (var4 instanceof ImageView) {
            ImageView var5 = (ImageView)var4;
            var5.setImageDrawable((Drawable)null);
            var5.setImageDrawable(this);
         }

         return true;
      }
   }

   public void setFontAssetDelegate(FontAssetDelegate var1) {
      this.fontAssetDelegate = var1;
      FontAssetManager var2 = this.fontAssetManager;
      if (var2 != null) {
         var2.setDelegate(var1);
      }

   }

   public void setFrame(int var1) {
      if (this.composition == null) {
         this.lazyCompositionTasks.add(new LazyCompositionTask(this, var1) {
            final LottieDrawable this$0;
            final int val$frame;

            {
               this.this$0 = var1;
               this.val$frame = var2;
            }

            public void run(LottieComposition var1) {
               this.this$0.setFrame(this.val$frame);
            }
         });
      } else {
         this.animator.setFrame((float)var1);
      }
   }

   public void setIgnoreDisabledSystemAnimations(boolean var1) {
      this.ignoreSystemAnimationsDisabled = var1;
   }

   public void setImageAssetDelegate(ImageAssetDelegate var1) {
      this.imageAssetDelegate = var1;
      ImageAssetManager var2 = this.imageAssetManager;
      if (var2 != null) {
         var2.setDelegate(var1);
      }

   }

   public void setImagesAssetsFolder(String var1) {
      this.imageAssetsFolder = var1;
   }

   public void setMaxFrame(int var1) {
      if (this.composition == null) {
         this.lazyCompositionTasks.add(new LazyCompositionTask(this, var1) {
            final LottieDrawable this$0;
            final int val$maxFrame;

            {
               this.this$0 = var1;
               this.val$maxFrame = var2;
            }

            public void run(LottieComposition var1) {
               this.this$0.setMaxFrame(this.val$maxFrame);
            }
         });
      } else {
         this.animator.setMaxFrame((float)var1 + 0.99F);
      }
   }

   public void setMaxFrame(String var1) {
      LottieComposition var2 = this.composition;
      if (var2 == null) {
         this.lazyCompositionTasks.add(new LazyCompositionTask(this, var1) {
            final LottieDrawable this$0;
            final String val$markerName;

            {
               this.this$0 = var1;
               this.val$markerName = var2;
            }

            public void run(LottieComposition var1) {
               this.this$0.setMaxFrame(this.val$markerName);
            }
         });
      } else {
         Marker var3 = var2.getMarker(var1);
         if (var3 != null) {
            this.setMaxFrame((int)(var3.startFrame + var3.durationFrames));
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Cannot find marker with name ");
            var4.append(var1);
            var4.append(".");
            throw new IllegalArgumentException(var4.toString());
         }
      }
   }

   public void setMaxProgress(float var1) {
      LottieComposition var2 = this.composition;
      if (var2 == null) {
         this.lazyCompositionTasks.add(new LazyCompositionTask(this, var1) {
            final LottieDrawable this$0;
            final float val$maxProgress;

            {
               this.this$0 = var1;
               this.val$maxProgress = var2;
            }

            public void run(LottieComposition var1) {
               this.this$0.setMaxProgress(this.val$maxProgress);
            }
         });
      } else {
         this.setMaxFrame((int)MiscUtils.lerp(var2.getStartFrame(), this.composition.getEndFrame(), var1));
      }
   }

   public void setMinAndMaxFrame(int var1, int var2) {
      if (this.composition == null) {
         this.lazyCompositionTasks.add(new LazyCompositionTask(this, var1, var2) {
            final LottieDrawable this$0;
            final int val$maxFrame;
            final int val$minFrame;

            {
               this.this$0 = var1;
               this.val$minFrame = var2;
               this.val$maxFrame = var3;
            }

            public void run(LottieComposition var1) {
               this.this$0.setMinAndMaxFrame(this.val$minFrame, this.val$maxFrame);
            }
         });
      } else {
         this.animator.setMinAndMaxFrames((float)var1, (float)var2 + 0.99F);
      }
   }

   public void setMinAndMaxFrame(String var1) {
      LottieComposition var3 = this.composition;
      if (var3 == null) {
         this.lazyCompositionTasks.add(new LazyCompositionTask(this, var1) {
            final LottieDrawable this$0;
            final String val$markerName;

            {
               this.this$0 = var1;
               this.val$markerName = var2;
            }

            public void run(LottieComposition var1) {
               this.this$0.setMinAndMaxFrame(this.val$markerName);
            }
         });
      } else {
         Marker var4 = var3.getMarker(var1);
         if (var4 != null) {
            int var2 = (int)var4.startFrame;
            this.setMinAndMaxFrame(var2, (int)var4.durationFrames + var2);
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("Cannot find marker with name ");
            var5.append(var1);
            var5.append(".");
            throw new IllegalArgumentException(var5.toString());
         }
      }
   }

   public void setMinAndMaxFrame(String var1, String var2, boolean var3) {
      LottieComposition var7 = this.composition;
      if (var7 == null) {
         this.lazyCompositionTasks.add(new LazyCompositionTask(this, var1, var2, var3) {
            final LottieDrawable this$0;
            final String val$endMarkerName;
            final boolean val$playEndMarkerStartFrame;
            final String val$startMarkerName;

            {
               this.this$0 = var1;
               this.val$startMarkerName = var2;
               this.val$endMarkerName = var3;
               this.val$playEndMarkerStartFrame = var4;
            }

            public void run(LottieComposition var1) {
               this.this$0.setMinAndMaxFrame(this.val$startMarkerName, this.val$endMarkerName, this.val$playEndMarkerStartFrame);
            }
         });
      } else {
         Marker var11 = var7.getMarker(var1);
         if (var11 != null) {
            int var6 = (int)var11.startFrame;
            Marker var8 = this.composition.getMarker(var2);
            if (var8 != null) {
               float var5 = var8.startFrame;
               float var4;
               if (var3) {
                  var4 = 1.0F;
               } else {
                  var4 = 0.0F;
               }

               this.setMinAndMaxFrame(var6, (int)(var5 + var4));
            } else {
               StringBuilder var9 = new StringBuilder();
               var9.append("Cannot find marker with name ");
               var9.append(var2);
               var9.append(".");
               throw new IllegalArgumentException(var9.toString());
            }
         } else {
            StringBuilder var10 = new StringBuilder();
            var10.append("Cannot find marker with name ");
            var10.append(var1);
            var10.append(".");
            throw new IllegalArgumentException(var10.toString());
         }
      }
   }

   public void setMinAndMaxProgress(float var1, float var2) {
      LottieComposition var3 = this.composition;
      if (var3 == null) {
         this.lazyCompositionTasks.add(new LazyCompositionTask(this, var1, var2) {
            final LottieDrawable this$0;
            final float val$maxProgress;
            final float val$minProgress;

            {
               this.this$0 = var1;
               this.val$minProgress = var2;
               this.val$maxProgress = var3;
            }

            public void run(LottieComposition var1) {
               this.this$0.setMinAndMaxProgress(this.val$minProgress, this.val$maxProgress);
            }
         });
      } else {
         this.setMinAndMaxFrame((int)MiscUtils.lerp(var3.getStartFrame(), this.composition.getEndFrame(), var1), (int)MiscUtils.lerp(this.composition.getStartFrame(), this.composition.getEndFrame(), var2));
      }
   }

   public void setMinFrame(int var1) {
      if (this.composition == null) {
         this.lazyCompositionTasks.add(new LazyCompositionTask(this, var1) {
            final LottieDrawable this$0;
            final int val$minFrame;

            {
               this.this$0 = var1;
               this.val$minFrame = var2;
            }

            public void run(LottieComposition var1) {
               this.this$0.setMinFrame(this.val$minFrame);
            }
         });
      } else {
         this.animator.setMinFrame(var1);
      }
   }

   public void setMinFrame(String var1) {
      LottieComposition var2 = this.composition;
      if (var2 == null) {
         this.lazyCompositionTasks.add(new LazyCompositionTask(this, var1) {
            final LottieDrawable this$0;
            final String val$markerName;

            {
               this.this$0 = var1;
               this.val$markerName = var2;
            }

            public void run(LottieComposition var1) {
               this.this$0.setMinFrame(this.val$markerName);
            }
         });
      } else {
         Marker var3 = var2.getMarker(var1);
         if (var3 != null) {
            this.setMinFrame((int)var3.startFrame);
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Cannot find marker with name ");
            var4.append(var1);
            var4.append(".");
            throw new IllegalArgumentException(var4.toString());
         }
      }
   }

   public void setMinProgress(float var1) {
      LottieComposition var2 = this.composition;
      if (var2 == null) {
         this.lazyCompositionTasks.add(new LazyCompositionTask(this, var1) {
            final LottieDrawable this$0;
            final float val$minProgress;

            {
               this.this$0 = var1;
               this.val$minProgress = var2;
            }

            public void run(LottieComposition var1) {
               this.this$0.setMinProgress(this.val$minProgress);
            }
         });
      } else {
         this.setMinFrame((int)MiscUtils.lerp(var2.getStartFrame(), this.composition.getEndFrame(), var1));
      }
   }

   public void setOutlineMasksAndMattes(boolean var1) {
      if (this.outlineMasksAndMattes != var1) {
         this.outlineMasksAndMattes = var1;
         CompositionLayer var2 = this.compositionLayer;
         if (var2 != null) {
            var2.setOutlineMasksAndMattes(var1);
         }

      }
   }

   public void setPerformanceTrackingEnabled(boolean var1) {
      this.performanceTrackingEnabled = var1;
      LottieComposition var2 = this.composition;
      if (var2 != null) {
         var2.setPerformanceTrackingEnabled(var1);
      }

   }

   public void setProgress(float var1) {
      if (this.composition == null) {
         this.lazyCompositionTasks.add(new LazyCompositionTask(this, var1) {
            final LottieDrawable this$0;
            final float val$progress;

            {
               this.this$0 = var1;
               this.val$progress = var2;
            }

            public void run(LottieComposition var1) {
               this.this$0.setProgress(this.val$progress);
            }
         });
      } else {
         L.beginSection("Drawable#setProgress");
         this.animator.setFrame(this.composition.getFrameForProgress(var1));
         L.endSection("Drawable#setProgress");
      }
   }

   public void setRepeatCount(int var1) {
      this.animator.setRepeatCount(var1);
   }

   public void setRepeatMode(int var1) {
      this.animator.setRepeatMode(var1);
   }

   public void setSafeMode(boolean var1) {
      this.safeMode = var1;
   }

   public void setScale(float var1) {
      this.scale = var1;
   }

   public void setSpeed(float var1) {
      this.animator.setSpeed(var1);
   }

   void setSystemAnimationsAreEnabled(Boolean var1) {
      this.systemAnimationsEnabled = var1;
   }

   public void setTextDelegate(TextDelegate var1) {
      this.textDelegate = var1;
   }

   public void start() {
      Drawable.Callback var1 = this.getCallback();
      if (var1 instanceof View && !((View)var1).isInEditMode()) {
         this.playAnimation();
      }

   }

   public void stop() {
      this.endAnimation();
   }

   public void unscheduleDrawable(Drawable var1, Runnable var2) {
      Drawable.Callback var3 = this.getCallback();
      if (var3 != null) {
         var3.unscheduleDrawable(this, var2);
      }
   }

   public Bitmap updateBitmap(String var1, Bitmap var2) {
      ImageAssetManager var3 = this.getImageAssetManager();
      if (var3 == null) {
         Logger.warning("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
         return null;
      } else {
         Bitmap var4 = var3.updateBitmap(var1, var2);
         this.invalidateSelf();
         return var4;
      }
   }

   public boolean useTextGlyphs() {
      boolean var1;
      if (this.textDelegate == null && this.composition.getCharacters().size() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private interface LazyCompositionTask {
      void run(LottieComposition var1);
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface RepeatMode {
   }
}
