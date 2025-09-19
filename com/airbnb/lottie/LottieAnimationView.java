package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

public class LottieAnimationView extends AppCompatImageView {
   private static final LottieListener<Throwable> DEFAULT_FAILURE_LISTENER = new LottieListener<Throwable>() {
      public void onResult(Throwable var1) {
         if (Utils.isNetworkException(var1)) {
            Logger.warning("Unable to load composition.", var1);
         } else {
            throw new IllegalStateException("Unable to parse composition", var1);
         }
      }
   };
   private static final String TAG = "LottieAnimationView";
   private String animationName;
   private int animationResId;
   private boolean autoPlay = false;
   private int buildDrawingCacheDepth;
   private boolean cacheComposition = true;
   private LottieComposition composition;
   private LottieTask<LottieComposition> compositionTask;
   private LottieListener<Throwable> failureListener;
   private int fallbackResource = 0;
   private boolean ignoreUnschedule = false;
   private boolean isInitialized;
   private final LottieListener<LottieComposition> loadedListener = new LottieListener<LottieComposition>(this) {
      final LottieAnimationView this$0;

      {
         this.this$0 = var1;
      }

      public void onResult(LottieComposition var1) {
         this.this$0.setComposition(var1);
      }
   };
   private final LottieDrawable lottieDrawable = new LottieDrawable();
   private final Set<LottieOnCompositionLoadedListener> lottieOnCompositionLoadedListeners;
   private boolean playAnimationWhenShown = false;
   private RenderMode renderMode;
   private boolean wasAnimatingWhenDetached = false;
   private boolean wasAnimatingWhenNotShown = false;
   private final LottieListener<Throwable> wrappedFailureListener = new LottieListener<Throwable>(this) {
      final LottieAnimationView this$0;

      {
         this.this$0 = var1;
      }

      public void onResult(Throwable var1) {
         if (this.this$0.fallbackResource != 0) {
            LottieAnimationView var2 = this.this$0;
            var2.setImageResource(var2.fallbackResource);
         }

         LottieListener var3;
         if (this.this$0.failureListener == null) {
            var3 = LottieAnimationView.DEFAULT_FAILURE_LISTENER;
         } else {
            var3 = this.this$0.failureListener;
         }

         var3.onResult(var1);
      }
   };

   public LottieAnimationView(Context var1) {
      super(var1);
      this.renderMode = RenderMode.AUTOMATIC;
      this.lottieOnCompositionLoadedListeners = new HashSet();
      this.buildDrawingCacheDepth = 0;
      this.init((AttributeSet)null, R.attr.lottieAnimationViewStyle);
   }

   public LottieAnimationView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.renderMode = RenderMode.AUTOMATIC;
      this.lottieOnCompositionLoadedListeners = new HashSet();
      this.buildDrawingCacheDepth = 0;
      this.init(var2, R.attr.lottieAnimationViewStyle);
   }

   public LottieAnimationView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.renderMode = RenderMode.AUTOMATIC;
      this.lottieOnCompositionLoadedListeners = new HashSet();
      this.buildDrawingCacheDepth = 0;
      this.init(var2, var3);
   }

   private void cancelLoaderTask() {
      LottieTask var1 = this.compositionTask;
      if (var1 != null) {
         var1.removeListener(this.loadedListener);
         this.compositionTask.removeFailureListener(this.wrappedFailureListener);
      }

   }

   private void clearComposition() {
      this.composition = null;
      this.lottieDrawable.clearComposition();
   }

   private void enableOrDisableHardwareLayer() {
      int var3 = null.$SwitchMap$com$airbnb$lottie$RenderMode[this.renderMode.ordinal()];
      byte var2 = 2;
      byte var1 = var2;
      if (var3 != 1) {
         label44: {
            if (var3 != 2 && var3 == 3) {
               LottieComposition var4 = this.composition;
               boolean var6 = false;
               boolean var5;
               if (var4 != null && var4.hasDashPattern() && VERSION.SDK_INT < 28) {
                  var5 = var6;
               } else {
                  var4 = this.composition;
                  if (var4 != null && var4.getMaskAndMatteCount() > 4) {
                     var5 = var6;
                  } else if (VERSION.SDK_INT < 21) {
                     var5 = var6;
                  } else {
                     var5 = var6;
                     if (VERSION.SDK_INT != 24) {
                        if (VERSION.SDK_INT == 25) {
                           var5 = var6;
                        } else {
                           var5 = true;
                        }
                     }
                  }
               }

               if (var5) {
                  var1 = var2;
                  break label44;
               }
            }

            var1 = 1;
         }
      }

      if (var1 != this.getLayerType()) {
         this.setLayerType(var1, (Paint)null);
      }

   }

   private LottieTask<LottieComposition> fromAssets(String var1) {
      if (this.isInEditMode()) {
         return new LottieTask(new Callable<LottieResult<LottieComposition>>(this, var1) {
            final LottieAnimationView this$0;
            final String val$assetName;

            {
               this.this$0 = var1;
               this.val$assetName = var2;
            }

            public LottieResult<LottieComposition> call() {
               LottieResult var1;
               if (this.this$0.cacheComposition) {
                  var1 = LottieCompositionFactory.fromAssetSync(this.this$0.getContext(), this.val$assetName);
               } else {
                  var1 = LottieCompositionFactory.fromAssetSync(this.this$0.getContext(), this.val$assetName, (String)null);
               }

               return var1;
            }
         }, true);
      } else {
         LottieTask var2;
         if (this.cacheComposition) {
            var2 = LottieCompositionFactory.fromAsset(this.getContext(), var1);
         } else {
            var2 = LottieCompositionFactory.fromAsset(this.getContext(), var1, (String)null);
         }

         return var2;
      }
   }

   private LottieTask<LottieComposition> fromRawRes(int var1) {
      if (this.isInEditMode()) {
         return new LottieTask(new Callable<LottieResult<LottieComposition>>(this, var1) {
            final LottieAnimationView this$0;
            final int val$rawRes;

            {
               this.this$0 = var1;
               this.val$rawRes = var2;
            }

            public LottieResult<LottieComposition> call() {
               LottieResult var1;
               if (this.this$0.cacheComposition) {
                  var1 = LottieCompositionFactory.fromRawResSync(this.this$0.getContext(), this.val$rawRes);
               } else {
                  var1 = LottieCompositionFactory.fromRawResSync(this.this$0.getContext(), this.val$rawRes, (String)null);
               }

               return var1;
            }
         }, true);
      } else {
         LottieTask var2;
         if (this.cacheComposition) {
            var2 = LottieCompositionFactory.fromRawRes(this.getContext(), var1);
         } else {
            var2 = LottieCompositionFactory.fromRawRes(this.getContext(), var1, (String)null);
         }

         return var2;
      }
   }

   private void init(AttributeSet var1, int var2) {
      Context var9 = this.getContext();
      int[] var8 = R.styleable.LottieAnimationView;
      boolean var4 = false;
      TypedArray var10 = var9.obtainStyledAttributes(var1, var8, var2, 0);
      this.cacheComposition = var10.getBoolean(R.styleable.LottieAnimationView_lottie_cacheComposition, true);
      boolean var5 = var10.hasValue(R.styleable.LottieAnimationView_lottie_rawRes);
      boolean var7 = var10.hasValue(R.styleable.LottieAnimationView_lottie_fileName);
      boolean var6 = var10.hasValue(R.styleable.LottieAnimationView_lottie_url);
      if (var5 && var7) {
         throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
      } else {
         if (var5) {
            var2 = var10.getResourceId(R.styleable.LottieAnimationView_lottie_rawRes, 0);
            if (var2 != 0) {
               this.setAnimation(var2);
            }
         } else {
            String var12;
            if (var7) {
               var12 = var10.getString(R.styleable.LottieAnimationView_lottie_fileName);
               if (var12 != null) {
                  this.setAnimation(var12);
               }
            } else if (var6) {
               var12 = var10.getString(R.styleable.LottieAnimationView_lottie_url);
               if (var12 != null) {
                  this.setAnimationFromUrl(var12);
               }
            }
         }

         this.setFallbackResource(var10.getResourceId(R.styleable.LottieAnimationView_lottie_fallbackRes, 0));
         if (var10.getBoolean(R.styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.wasAnimatingWhenDetached = true;
            this.autoPlay = true;
         }

         if (var10.getBoolean(R.styleable.LottieAnimationView_lottie_loop, false)) {
            this.lottieDrawable.setRepeatCount(-1);
         }

         if (var10.hasValue(R.styleable.LottieAnimationView_lottie_repeatMode)) {
            this.setRepeatMode(var10.getInt(R.styleable.LottieAnimationView_lottie_repeatMode, 1));
         }

         if (var10.hasValue(R.styleable.LottieAnimationView_lottie_repeatCount)) {
            this.setRepeatCount(var10.getInt(R.styleable.LottieAnimationView_lottie_repeatCount, -1));
         }

         if (var10.hasValue(R.styleable.LottieAnimationView_lottie_speed)) {
            this.setSpeed(var10.getFloat(R.styleable.LottieAnimationView_lottie_speed, 1.0F));
         }

         this.setImageAssetsFolder(var10.getString(R.styleable.LottieAnimationView_lottie_imageAssetsFolder));
         this.setProgress(var10.getFloat(R.styleable.LottieAnimationView_lottie_progress, 0.0F));
         this.enableMergePathsForKitKatAndAbove(var10.getBoolean(R.styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
         if (var10.hasValue(R.styleable.LottieAnimationView_lottie_colorFilter)) {
            var2 = var10.getResourceId(R.styleable.LottieAnimationView_lottie_colorFilter, -1);
            SimpleColorFilter var14 = new SimpleColorFilter(AppCompatResources.getColorStateList(this.getContext(), var2).getDefaultColor());
            KeyPath var13 = new KeyPath(new String[]{"**"});
            LottieValueCallback var15 = new LottieValueCallback(var14);
            this.addValueCallback(var13, LottieProperty.COLOR_FILTER, (LottieValueCallback)var15);
         }

         if (var10.hasValue(R.styleable.LottieAnimationView_lottie_scale)) {
            this.lottieDrawable.setScale(var10.getFloat(R.styleable.LottieAnimationView_lottie_scale, 1.0F));
         }

         if (var10.hasValue(R.styleable.LottieAnimationView_lottie_renderMode)) {
            int var3 = var10.getInt(R.styleable.LottieAnimationView_lottie_renderMode, RenderMode.AUTOMATIC.ordinal());
            var2 = var3;
            if (var3 >= RenderMode.values().length) {
               var2 = RenderMode.AUTOMATIC.ordinal();
            }

            this.setRenderMode(RenderMode.values()[var2]);
         }

         this.setIgnoreDisabledSystemAnimations(var10.getBoolean(R.styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
         var10.recycle();
         LottieDrawable var11 = this.lottieDrawable;
         if (Utils.getAnimationScale(this.getContext()) != 0.0F) {
            var4 = true;
         }

         var11.setSystemAnimationsAreEnabled(var4);
         this.enableOrDisableHardwareLayer();
         this.isInitialized = true;
      }
   }

   private void setCompositionTask(LottieTask<LottieComposition> var1) {
      this.clearComposition();
      this.cancelLoaderTask();
      this.compositionTask = var1.addListener(this.loadedListener).addFailureListener(this.wrappedFailureListener);
   }

   private void setLottieDrawable() {
      boolean var1 = this.isAnimating();
      this.setImageDrawable((Drawable)null);
      this.setImageDrawable(this.lottieDrawable);
      if (var1) {
         this.lottieDrawable.resumeAnimation();
      }

   }

   public void addAnimatorListener(Animator.AnimatorListener var1) {
      this.lottieDrawable.addAnimatorListener(var1);
   }

   public void addAnimatorPauseListener(Animator.AnimatorPauseListener var1) {
      this.lottieDrawable.addAnimatorPauseListener(var1);
   }

   public void addAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener var1) {
      this.lottieDrawable.addAnimatorUpdateListener(var1);
   }

   public boolean addLottieOnCompositionLoadedListener(LottieOnCompositionLoadedListener var1) {
      LottieComposition var2 = this.composition;
      if (var2 != null) {
         var1.onCompositionLoaded(var2);
      }

      return this.lottieOnCompositionLoadedListeners.add(var1);
   }

   public <T> void addValueCallback(KeyPath var1, T var2, LottieValueCallback<T> var3) {
      this.lottieDrawable.addValueCallback(var1, var2, var3);
   }

   public <T> void addValueCallback(KeyPath var1, T var2, SimpleLottieValueCallback<T> var3) {
      this.lottieDrawable.addValueCallback(var1, var2, new LottieValueCallback<T>(this, var3) {
         final LottieAnimationView this$0;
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

   public void buildDrawingCache(boolean var1) {
      L.beginSection("buildDrawingCache");
      ++this.buildDrawingCacheDepth;
      super.buildDrawingCache(var1);
      if (this.buildDrawingCacheDepth == 1 && this.getWidth() > 0 && this.getHeight() > 0 && this.getLayerType() == 1 && this.getDrawingCache(var1) == null) {
         this.setRenderMode(RenderMode.HARDWARE);
      }

      --this.buildDrawingCacheDepth;
      L.endSection("buildDrawingCache");
   }

   public void cancelAnimation() {
      this.wasAnimatingWhenDetached = false;
      this.wasAnimatingWhenNotShown = false;
      this.playAnimationWhenShown = false;
      this.lottieDrawable.cancelAnimation();
      this.enableOrDisableHardwareLayer();
   }

   public void disableExtraScaleModeInFitXY() {
      this.lottieDrawable.disableExtraScaleModeInFitXY();
   }

   public void enableMergePathsForKitKatAndAbove(boolean var1) {
      this.lottieDrawable.enableMergePathsForKitKatAndAbove(var1);
   }

   public LottieComposition getComposition() {
      return this.composition;
   }

   public long getDuration() {
      LottieComposition var3 = this.composition;
      long var1;
      if (var3 != null) {
         var1 = (long)var3.getDuration();
      } else {
         var1 = 0L;
      }

      return var1;
   }

   public int getFrame() {
      return this.lottieDrawable.getFrame();
   }

   public String getImageAssetsFolder() {
      return this.lottieDrawable.getImageAssetsFolder();
   }

   public float getMaxFrame() {
      return this.lottieDrawable.getMaxFrame();
   }

   public float getMinFrame() {
      return this.lottieDrawable.getMinFrame();
   }

   public PerformanceTracker getPerformanceTracker() {
      return this.lottieDrawable.getPerformanceTracker();
   }

   public float getProgress() {
      return this.lottieDrawable.getProgress();
   }

   public int getRepeatCount() {
      return this.lottieDrawable.getRepeatCount();
   }

   public int getRepeatMode() {
      return this.lottieDrawable.getRepeatMode();
   }

   public float getScale() {
      return this.lottieDrawable.getScale();
   }

   public float getSpeed() {
      return this.lottieDrawable.getSpeed();
   }

   public boolean hasMasks() {
      return this.lottieDrawable.hasMasks();
   }

   public boolean hasMatte() {
      return this.lottieDrawable.hasMatte();
   }

   public void invalidateDrawable(Drawable var1) {
      Drawable var2 = this.getDrawable();
      LottieDrawable var3 = this.lottieDrawable;
      if (var2 == var3) {
         super.invalidateDrawable(var3);
      } else {
         super.invalidateDrawable(var1);
      }

   }

   public boolean isAnimating() {
      return this.lottieDrawable.isAnimating();
   }

   public boolean isMergePathsEnabledForKitKatAndAbove() {
      return this.lottieDrawable.isMergePathsEnabledForKitKatAndAbove();
   }

   @Deprecated
   public void loop(boolean var1) {
      LottieDrawable var3 = this.lottieDrawable;
      byte var2;
      if (var1) {
         var2 = -1;
      } else {
         var2 = 0;
      }

      var3.setRepeatCount(var2);
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      if (!this.isInEditMode() && (this.autoPlay || this.wasAnimatingWhenDetached)) {
         this.playAnimation();
         this.autoPlay = false;
         this.wasAnimatingWhenDetached = false;
      }

      if (VERSION.SDK_INT < 23) {
         this.onVisibilityChanged(this, this.getVisibility());
      }

   }

   protected void onDetachedFromWindow() {
      if (this.isAnimating()) {
         this.cancelAnimation();
         this.wasAnimatingWhenDetached = true;
      }

      super.onDetachedFromWindow();
   }

   protected void onRestoreInstanceState(Parcelable var1) {
      if (!(var1 instanceof SavedState)) {
         super.onRestoreInstanceState(var1);
      } else {
         SavedState var3 = (SavedState)var1;
         super.onRestoreInstanceState(var3.getSuperState());
         String var4 = var3.animationName;
         this.animationName = var4;
         if (!TextUtils.isEmpty(var4)) {
            this.setAnimation(this.animationName);
         }

         int var2 = var3.animationResId;
         this.animationResId = var2;
         if (var2 != 0) {
            this.setAnimation(var2);
         }

         this.setProgress(var3.progress);
         if (var3.isAnimating) {
            this.playAnimation();
         }

         this.lottieDrawable.setImagesAssetsFolder(var3.imageAssetsFolder);
         this.setRepeatMode(var3.repeatMode);
         this.setRepeatCount(var3.repeatCount);
      }
   }

   protected Parcelable onSaveInstanceState() {
      SavedState var2 = new SavedState(super.onSaveInstanceState());
      var2.animationName = this.animationName;
      var2.animationResId = this.animationResId;
      var2.progress = this.lottieDrawable.getProgress();
      boolean var1;
      if (this.lottieDrawable.isAnimating() || !ViewCompat.isAttachedToWindow(this) && this.wasAnimatingWhenDetached) {
         var1 = true;
      } else {
         var1 = false;
      }

      var2.isAnimating = var1;
      var2.imageAssetsFolder = this.lottieDrawable.getImageAssetsFolder();
      var2.repeatMode = this.lottieDrawable.getRepeatMode();
      var2.repeatCount = this.lottieDrawable.getRepeatCount();
      return var2;
   }

   protected void onVisibilityChanged(View var1, int var2) {
      if (this.isInitialized) {
         if (this.isShown()) {
            if (this.wasAnimatingWhenNotShown) {
               this.resumeAnimation();
            } else if (this.playAnimationWhenShown) {
               this.playAnimation();
            }

            this.wasAnimatingWhenNotShown = false;
            this.playAnimationWhenShown = false;
         } else if (this.isAnimating()) {
            this.pauseAnimation();
            this.wasAnimatingWhenNotShown = true;
         }

      }
   }

   public void pauseAnimation() {
      this.autoPlay = false;
      this.wasAnimatingWhenDetached = false;
      this.wasAnimatingWhenNotShown = false;
      this.playAnimationWhenShown = false;
      this.lottieDrawable.pauseAnimation();
      this.enableOrDisableHardwareLayer();
   }

   public void playAnimation() {
      if (this.isShown()) {
         this.lottieDrawable.playAnimation();
         this.enableOrDisableHardwareLayer();
      } else {
         this.playAnimationWhenShown = true;
      }

   }

   public void removeAllAnimatorListeners() {
      this.lottieDrawable.removeAllAnimatorListeners();
   }

   public void removeAllLottieOnCompositionLoadedListener() {
      this.lottieOnCompositionLoadedListeners.clear();
   }

   public void removeAllUpdateListeners() {
      this.lottieDrawable.removeAllUpdateListeners();
   }

   public void removeAnimatorListener(Animator.AnimatorListener var1) {
      this.lottieDrawable.removeAnimatorListener(var1);
   }

   public void removeAnimatorPauseListener(Animator.AnimatorPauseListener var1) {
      this.lottieDrawable.removeAnimatorPauseListener(var1);
   }

   public boolean removeLottieOnCompositionLoadedListener(LottieOnCompositionLoadedListener var1) {
      return this.lottieOnCompositionLoadedListeners.remove(var1);
   }

   public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener var1) {
      this.lottieDrawable.removeAnimatorUpdateListener(var1);
   }

   public List<KeyPath> resolveKeyPath(KeyPath var1) {
      return this.lottieDrawable.resolveKeyPath(var1);
   }

   public void resumeAnimation() {
      if (this.isShown()) {
         this.lottieDrawable.resumeAnimation();
         this.enableOrDisableHardwareLayer();
      } else {
         this.playAnimationWhenShown = false;
         this.wasAnimatingWhenNotShown = true;
      }

   }

   public void reverseAnimationSpeed() {
      this.lottieDrawable.reverseAnimationSpeed();
   }

   public void setAnimation(int var1) {
      this.animationResId = var1;
      this.animationName = null;
      this.setCompositionTask(this.fromRawRes(var1));
   }

   public void setAnimation(InputStream var1, String var2) {
      this.setCompositionTask(LottieCompositionFactory.fromJsonInputStream(var1, var2));
   }

   public void setAnimation(String var1) {
      this.animationName = var1;
      this.animationResId = 0;
      this.setCompositionTask(this.fromAssets(var1));
   }

   @Deprecated
   public void setAnimationFromJson(String var1) {
      this.setAnimationFromJson(var1, (String)null);
   }

   public void setAnimationFromJson(String var1, String var2) {
      this.setAnimation(new ByteArrayInputStream(var1.getBytes()), var2);
   }

   public void setAnimationFromUrl(String var1) {
      LottieTask var2;
      if (this.cacheComposition) {
         var2 = LottieCompositionFactory.fromUrl(this.getContext(), var1);
      } else {
         var2 = LottieCompositionFactory.fromUrl(this.getContext(), var1, (String)null);
      }

      this.setCompositionTask(var2);
   }

   public void setAnimationFromUrl(String var1, String var2) {
      this.setCompositionTask(LottieCompositionFactory.fromUrl(this.getContext(), var1, var2));
   }

   public void setApplyingOpacityToLayersEnabled(boolean var1) {
      this.lottieDrawable.setApplyingOpacityToLayersEnabled(var1);
   }

   public void setCacheComposition(boolean var1) {
      this.cacheComposition = var1;
   }

   public void setComposition(LottieComposition var1) {
      if (L.DBG) {
         String var4 = TAG;
         StringBuilder var3 = new StringBuilder();
         var3.append("Set Composition \n");
         var3.append(var1);
         Log.v(var4, var3.toString());
      }

      this.lottieDrawable.setCallback(this);
      this.composition = var1;
      this.ignoreUnschedule = true;
      boolean var2 = this.lottieDrawable.setComposition(var1);
      this.ignoreUnschedule = false;
      this.enableOrDisableHardwareLayer();
      if (this.getDrawable() != this.lottieDrawable || var2) {
         if (!var2) {
            this.setLottieDrawable();
         }

         this.onVisibilityChanged(this, this.getVisibility());
         this.requestLayout();
         Iterator var5 = this.lottieOnCompositionLoadedListeners.iterator();

         while(var5.hasNext()) {
            ((LottieOnCompositionLoadedListener)var5.next()).onCompositionLoaded(var1);
         }

      }
   }

   public void setFailureListener(LottieListener<Throwable> var1) {
      this.failureListener = var1;
   }

   public void setFallbackResource(int var1) {
      this.fallbackResource = var1;
   }

   public void setFontAssetDelegate(FontAssetDelegate var1) {
      this.lottieDrawable.setFontAssetDelegate(var1);
   }

   public void setFrame(int var1) {
      this.lottieDrawable.setFrame(var1);
   }

   public void setIgnoreDisabledSystemAnimations(boolean var1) {
      this.lottieDrawable.setIgnoreDisabledSystemAnimations(var1);
   }

   public void setImageAssetDelegate(ImageAssetDelegate var1) {
      this.lottieDrawable.setImageAssetDelegate(var1);
   }

   public void setImageAssetsFolder(String var1) {
      this.lottieDrawable.setImagesAssetsFolder(var1);
   }

   public void setImageBitmap(Bitmap var1) {
      this.cancelLoaderTask();
      super.setImageBitmap(var1);
   }

   public void setImageDrawable(Drawable var1) {
      this.cancelLoaderTask();
      super.setImageDrawable(var1);
   }

   public void setImageResource(int var1) {
      this.cancelLoaderTask();
      super.setImageResource(var1);
   }

   public void setMaxFrame(int var1) {
      this.lottieDrawable.setMaxFrame(var1);
   }

   public void setMaxFrame(String var1) {
      this.lottieDrawable.setMaxFrame(var1);
   }

   public void setMaxProgress(float var1) {
      this.lottieDrawable.setMaxProgress(var1);
   }

   public void setMinAndMaxFrame(int var1, int var2) {
      this.lottieDrawable.setMinAndMaxFrame(var1, var2);
   }

   public void setMinAndMaxFrame(String var1) {
      this.lottieDrawable.setMinAndMaxFrame(var1);
   }

   public void setMinAndMaxFrame(String var1, String var2, boolean var3) {
      this.lottieDrawable.setMinAndMaxFrame(var1, var2, var3);
   }

   public void setMinAndMaxProgress(float var1, float var2) {
      this.lottieDrawable.setMinAndMaxProgress(var1, var2);
   }

   public void setMinFrame(int var1) {
      this.lottieDrawable.setMinFrame(var1);
   }

   public void setMinFrame(String var1) {
      this.lottieDrawable.setMinFrame(var1);
   }

   public void setMinProgress(float var1) {
      this.lottieDrawable.setMinProgress(var1);
   }

   public void setOutlineMasksAndMattes(boolean var1) {
      this.lottieDrawable.setOutlineMasksAndMattes(var1);
   }

   public void setPerformanceTrackingEnabled(boolean var1) {
      this.lottieDrawable.setPerformanceTrackingEnabled(var1);
   }

   public void setProgress(float var1) {
      this.lottieDrawable.setProgress(var1);
   }

   public void setRenderMode(RenderMode var1) {
      this.renderMode = var1;
      this.enableOrDisableHardwareLayer();
   }

   public void setRepeatCount(int var1) {
      this.lottieDrawable.setRepeatCount(var1);
   }

   public void setRepeatMode(int var1) {
      this.lottieDrawable.setRepeatMode(var1);
   }

   public void setSafeMode(boolean var1) {
      this.lottieDrawable.setSafeMode(var1);
   }

   public void setScale(float var1) {
      this.lottieDrawable.setScale(var1);
      if (this.getDrawable() == this.lottieDrawable) {
         this.setLottieDrawable();
      }

   }

   public void setSpeed(float var1) {
      this.lottieDrawable.setSpeed(var1);
   }

   public void setTextDelegate(TextDelegate var1) {
      this.lottieDrawable.setTextDelegate(var1);
   }

   public void unscheduleDrawable(Drawable var1) {
      label20: {
         LottieDrawable var2;
         if (!this.ignoreUnschedule) {
            var2 = this.lottieDrawable;
            if (var1 == var2 && var2.isAnimating()) {
               this.pauseAnimation();
               break label20;
            }
         }

         if (!this.ignoreUnschedule && var1 instanceof LottieDrawable) {
            var2 = (LottieDrawable)var1;
            if (var2.isAnimating()) {
               var2.pauseAnimation();
            }
         }
      }

      super.unscheduleDrawable(var1);
   }

   public Bitmap updateBitmap(String var1, Bitmap var2) {
      return this.lottieDrawable.updateBitmap(var1, var2);
   }

   private static class SavedState extends View.BaseSavedState {
      public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() {
         public SavedState createFromParcel(Parcel var1) {
            return new SavedState(var1);
         }

         public SavedState[] newArray(int var1) {
            return new SavedState[var1];
         }
      };
      String animationName;
      int animationResId;
      String imageAssetsFolder;
      boolean isAnimating;
      float progress;
      int repeatCount;
      int repeatMode;

      private SavedState(Parcel var1) {
         super(var1);
         this.animationName = var1.readString();
         this.progress = var1.readFloat();
         int var2 = var1.readInt();
         boolean var3 = true;
         if (var2 != 1) {
            var3 = false;
         }

         this.isAnimating = var3;
         this.imageAssetsFolder = var1.readString();
         this.repeatMode = var1.readInt();
         this.repeatCount = var1.readInt();
      }

      // $FF: synthetic method
      SavedState(Parcel var1, Object var2) {
         this(var1);
      }

      SavedState(Parcelable var1) {
         super(var1);
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeString(this.animationName);
         var1.writeFloat(this.progress);
         var1.writeInt(this.isAnimating);
         var1.writeString(this.imageAssetsFolder);
         var1.writeInt(this.repeatMode);
         var1.writeInt(this.repeatCount);
      }
   }
}
