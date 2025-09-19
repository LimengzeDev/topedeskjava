package com.airbnb.lottie.model.layer;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.BlurMaskFilter.Blur;
import android.graphics.Paint.Style;
import android.graphics.PorterDuff.Mode;
import android.os.Build.VERSION;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.DrawingContent;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.MaskKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.parser.DropShadowEffect;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public abstract class BaseLayer implements DrawingContent, BaseKeyframeAnimation.AnimationListener, KeyPathElement {
   private static final int CLIP_SAVE_FLAG = 2;
   private static final int CLIP_TO_LAYER_SAVE_FLAG = 16;
   private static final int MATRIX_SAVE_FLAG = 1;
   private static final int SAVE_FLAGS = 19;
   private final List<BaseKeyframeAnimation<?, ?>> animations;
   BlurMaskFilter blurMaskFilter;
   float blurMaskFilterRadius;
   final Matrix boundsMatrix;
   private final Paint clearPaint;
   private final Paint contentPaint = new LPaint(1);
   private final String drawTraceName;
   private final Paint dstInPaint;
   private final Paint dstOutPaint;
   private FloatKeyframeAnimation inOutAnimation;
   final Layer layerModel;
   final LottieDrawable lottieDrawable;
   private MaskKeyframeAnimation mask;
   private final RectF maskBoundsRect;
   private final Matrix matrix = new Matrix();
   private final RectF matteBoundsRect;
   private BaseLayer matteLayer;
   private final Paint mattePaint;
   private boolean outlineMasksAndMattes;
   private Paint outlineMasksAndMattesPaint;
   private BaseLayer parentLayer;
   private List<BaseLayer> parentLayers;
   private final Path path = new Path();
   private final RectF rect;
   private final RectF tempMaskBoundsRect;
   final TransformKeyframeAnimation transform;
   private boolean visible;

   BaseLayer(LottieDrawable var1, Layer var2) {
      this.dstInPaint = new LPaint(1, Mode.DST_IN);
      this.dstOutPaint = new LPaint(1, Mode.DST_OUT);
      LPaint var3 = new LPaint(1);
      this.mattePaint = var3;
      this.clearPaint = new LPaint(Mode.CLEAR);
      this.rect = new RectF();
      this.maskBoundsRect = new RectF();
      this.matteBoundsRect = new RectF();
      this.tempMaskBoundsRect = new RectF();
      this.boundsMatrix = new Matrix();
      this.animations = new ArrayList();
      this.visible = true;
      this.blurMaskFilterRadius = 0.0F;
      this.lottieDrawable = var1;
      this.layerModel = var2;
      StringBuilder var4 = new StringBuilder();
      var4.append(var2.getName());
      var4.append("#draw");
      this.drawTraceName = var4.toString();
      if (var2.getMatteType() == Layer.MatteType.INVERT) {
         var3.setXfermode(new PorterDuffXfermode(Mode.DST_OUT));
      } else {
         var3.setXfermode(new PorterDuffXfermode(Mode.DST_IN));
      }

      TransformKeyframeAnimation var5 = var2.getTransform().createAnimation();
      this.transform = var5;
      var5.addListener(this);
      if (var2.getMasks() != null && !var2.getMasks().isEmpty()) {
         MaskKeyframeAnimation var6 = new MaskKeyframeAnimation(var2.getMasks());
         this.mask = var6;
         Iterator var7 = var6.getMaskAnimations().iterator();

         while(var7.hasNext()) {
            ((BaseKeyframeAnimation)var7.next()).addUpdateListener(this);
         }

         var7 = this.mask.getOpacityAnimations().iterator();

         while(var7.hasNext()) {
            BaseKeyframeAnimation var8 = (BaseKeyframeAnimation)var7.next();
            this.addAnimation(var8);
            var8.addUpdateListener(this);
         }
      }

      this.setupInOutAnimations();
   }

   private void applyAddMask(Canvas var1, Matrix var2, BaseKeyframeAnimation<ShapeData, Path> var3, BaseKeyframeAnimation<Integer, Integer> var4) {
      Path var5 = (Path)var3.getValue();
      this.path.set(var5);
      this.path.transform(var2);
      this.contentPaint.setAlpha((int)((float)(Integer)var4.getValue() * 2.55F));
      var1.drawPath(this.path, this.contentPaint);
   }

   private void applyIntersectMask(Canvas var1, Matrix var2, BaseKeyframeAnimation<ShapeData, Path> var3, BaseKeyframeAnimation<Integer, Integer> var4) {
      Utils.saveLayerCompat(var1, this.rect, this.dstInPaint);
      Path var5 = (Path)var3.getValue();
      this.path.set(var5);
      this.path.transform(var2);
      this.contentPaint.setAlpha((int)((float)(Integer)var4.getValue() * 2.55F));
      var1.drawPath(this.path, this.contentPaint);
      var1.restore();
   }

   private void applyInvertedAddMask(Canvas var1, Matrix var2, BaseKeyframeAnimation<ShapeData, Path> var3, BaseKeyframeAnimation<Integer, Integer> var4) {
      Utils.saveLayerCompat(var1, this.rect, this.contentPaint);
      var1.drawRect(this.rect, this.contentPaint);
      Path var5 = (Path)var3.getValue();
      this.path.set(var5);
      this.path.transform(var2);
      this.contentPaint.setAlpha((int)((float)(Integer)var4.getValue() * 2.55F));
      var1.drawPath(this.path, this.dstOutPaint);
      var1.restore();
   }

   private void applyInvertedIntersectMask(Canvas var1, Matrix var2, BaseKeyframeAnimation<ShapeData, Path> var3, BaseKeyframeAnimation<Integer, Integer> var4) {
      Utils.saveLayerCompat(var1, this.rect, this.dstInPaint);
      var1.drawRect(this.rect, this.contentPaint);
      this.dstOutPaint.setAlpha((int)((float)(Integer)var4.getValue() * 2.55F));
      Path var5 = (Path)var3.getValue();
      this.path.set(var5);
      this.path.transform(var2);
      var1.drawPath(this.path, this.dstOutPaint);
      var1.restore();
   }

   private void applyInvertedSubtractMask(Canvas var1, Matrix var2, BaseKeyframeAnimation<ShapeData, Path> var3, BaseKeyframeAnimation<Integer, Integer> var4) {
      Utils.saveLayerCompat(var1, this.rect, this.dstOutPaint);
      var1.drawRect(this.rect, this.contentPaint);
      this.dstOutPaint.setAlpha((int)((float)(Integer)var4.getValue() * 2.55F));
      Path var5 = (Path)var3.getValue();
      this.path.set(var5);
      this.path.transform(var2);
      var1.drawPath(this.path, this.dstOutPaint);
      var1.restore();
   }

   private void applyMasks(Canvas var1, Matrix var2) {
      L.beginSection("Layer#saveLayer");
      Utils.saveLayerCompat(var1, this.rect, this.dstInPaint, 19);
      if (VERSION.SDK_INT < 28) {
         this.clearCanvas(var1);
      }

      L.endSection("Layer#saveLayer");

      for(int var3 = 0; var3 < this.mask.getMasks().size(); ++var3) {
         Mask var5 = (Mask)this.mask.getMasks().get(var3);
         BaseKeyframeAnimation var7 = (BaseKeyframeAnimation)this.mask.getMaskAnimations().get(var3);
         BaseKeyframeAnimation var6 = (BaseKeyframeAnimation)this.mask.getOpacityAnimations().get(var3);
         int var4 = null.$SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[var5.getMaskMode().ordinal()];
         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 != 3) {
                  if (var4 == 4) {
                     if (var5.isInverted()) {
                        this.applyInvertedAddMask(var1, var2, var7, var6);
                     } else {
                        this.applyAddMask(var1, var2, var7, var6);
                     }
                  }
               } else if (var5.isInverted()) {
                  this.applyInvertedIntersectMask(var1, var2, var7, var6);
               } else {
                  this.applyIntersectMask(var1, var2, var7, var6);
               }
            } else {
               if (var3 == 0) {
                  this.contentPaint.setColor(-16777216);
                  this.contentPaint.setAlpha(255);
                  var1.drawRect(this.rect, this.contentPaint);
               }

               if (var5.isInverted()) {
                  this.applyInvertedSubtractMask(var1, var2, var7, var6);
               } else {
                  this.applySubtractMask(var1, var2, var7);
               }
            }
         } else if (this.areAllMasksNone()) {
            this.contentPaint.setAlpha(255);
            var1.drawRect(this.rect, this.contentPaint);
         }
      }

      L.beginSection("Layer#restoreLayer");
      var1.restore();
      L.endSection("Layer#restoreLayer");
   }

   private void applySubtractMask(Canvas var1, Matrix var2, BaseKeyframeAnimation<ShapeData, Path> var3) {
      Path var4 = (Path)var3.getValue();
      this.path.set(var4);
      this.path.transform(var2);
      var1.drawPath(this.path, this.dstOutPaint);
   }

   private boolean areAllMasksNone() {
      if (this.mask.getMaskAnimations().isEmpty()) {
         return false;
      } else {
         for(int var1 = 0; var1 < this.mask.getMasks().size(); ++var1) {
            if (((Mask)this.mask.getMasks().get(var1)).getMaskMode() != Mask.MaskMode.MASK_MODE_NONE) {
               return false;
            }
         }

         return true;
      }
   }

   private void buildParentLayerListIfNeeded() {
      if (this.parentLayers == null) {
         if (this.parentLayer == null) {
            this.parentLayers = Collections.emptyList();
         } else {
            this.parentLayers = new ArrayList();

            for(BaseLayer var1 = this.parentLayer; var1 != null; var1 = var1.parentLayer) {
               this.parentLayers.add(var1);
            }

         }
      }
   }

   private void clearCanvas(Canvas var1) {
      L.beginSection("Layer#clearLayer");
      var1.drawRect(this.rect.left - 1.0F, this.rect.top - 1.0F, this.rect.right + 1.0F, this.rect.bottom + 1.0F, this.clearPaint);
      L.endSection("Layer#clearLayer");
   }

   static BaseLayer forModel(CompositionLayer var0, Layer var1, LottieDrawable var2, LottieComposition var3) {
      switch (null.$SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[var1.getLayerType().ordinal()]) {
         case 1:
            return new ShapeLayer(var2, var1, var0);
         case 2:
            return new CompositionLayer(var2, var1, var3.getPrecomps(var1.getRefId()), var3);
         case 3:
            return new SolidLayer(var2, var1);
         case 4:
            return new ImageLayer(var2, var1);
         case 5:
            return new NullLayer(var2, var1);
         case 6:
            return new TextLayer(var2, var1);
         default:
            StringBuilder var4 = new StringBuilder();
            var4.append("Unknown layer type ");
            var4.append(var1.getLayerType());
            Logger.warning(var4.toString());
            return null;
      }
   }

   private void intersectBoundsWithMask(RectF var1, Matrix var2) {
      this.maskBoundsRect.set(0.0F, 0.0F, 0.0F, 0.0F);
      if (this.hasMasksOnThisLayer()) {
         int var4 = this.mask.getMasks().size();

         for(int var3 = 0; var3 < var4; ++var3) {
            Mask var7 = (Mask)this.mask.getMasks().get(var3);
            Path var6 = (Path)((BaseKeyframeAnimation)this.mask.getMaskAnimations().get(var3)).getValue();
            if (var6 != null) {
               this.path.set(var6);
               this.path.transform(var2);
               int var5 = null.$SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[var7.getMaskMode().ordinal()];
               if (var5 == 1 || var5 == 2) {
                  return;
               }

               if ((var5 == 3 || var5 == 4) && var7.isInverted()) {
                  return;
               }

               this.path.computeBounds(this.tempMaskBoundsRect, false);
               if (var3 == 0) {
                  this.maskBoundsRect.set(this.tempMaskBoundsRect);
               } else {
                  RectF var8 = this.maskBoundsRect;
                  var8.set(Math.min(var8.left, this.tempMaskBoundsRect.left), Math.min(this.maskBoundsRect.top, this.tempMaskBoundsRect.top), Math.max(this.maskBoundsRect.right, this.tempMaskBoundsRect.right), Math.max(this.maskBoundsRect.bottom, this.tempMaskBoundsRect.bottom));
               }
            }
         }

         if (!var1.intersect(this.maskBoundsRect)) {
            var1.set(0.0F, 0.0F, 0.0F, 0.0F);
         }

      }
   }

   private void intersectBoundsWithMatte(RectF var1, Matrix var2) {
      if (this.hasMatteOnThisLayer()) {
         if (this.layerModel.getMatteType() != Layer.MatteType.INVERT) {
            this.matteBoundsRect.set(0.0F, 0.0F, 0.0F, 0.0F);
            this.matteLayer.getBounds(this.matteBoundsRect, var2, true);
            if (!var1.intersect(this.matteBoundsRect)) {
               var1.set(0.0F, 0.0F, 0.0F, 0.0F);
            }

         }
      }
   }

   private void invalidateSelf() {
      this.lottieDrawable.invalidateSelf();
   }

   private void recordRenderTime(float var1) {
      this.lottieDrawable.getComposition().getPerformanceTracker().recordRenderTime(this.layerModel.getName(), var1);
   }

   private void setVisible(boolean var1) {
      if (var1 != this.visible) {
         this.visible = var1;
         this.invalidateSelf();
      }

   }

   private void setupInOutAnimations() {
      boolean var2 = this.layerModel.getInOutKeyframes().isEmpty();
      boolean var1 = true;
      if (!var2) {
         FloatKeyframeAnimation var3 = new FloatKeyframeAnimation(this.layerModel.getInOutKeyframes());
         this.inOutAnimation = var3;
         var3.setIsDiscrete();
         this.inOutAnimation.addUpdateListener(new BaseLayer$$ExternalSyntheticLambda0(this));
         if ((Float)this.inOutAnimation.getValue() != 1.0F) {
            var1 = false;
         }

         this.setVisible(var1);
         this.addAnimation(this.inOutAnimation);
      } else {
         this.setVisible(true);
      }

   }

   public void addAnimation(BaseKeyframeAnimation<?, ?> var1) {
      if (var1 != null) {
         this.animations.add(var1);
      }
   }

   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      this.transform.applyValueCallback(var1, var2);
   }

   public void draw(Canvas var1, Matrix var2, int var3) {
      L.beginSection(this.drawTraceName);
      if (this.visible && !this.layerModel.isHidden()) {
         this.buildParentLayerListIfNeeded();
         L.beginSection("Layer#parentMatrix");
         this.matrix.reset();
         this.matrix.set(var2);

         int var4;
         for(var4 = this.parentLayers.size() - 1; var4 >= 0; --var4) {
            this.matrix.preConcat(((BaseLayer)this.parentLayers.get(var4)).transform.getMatrix());
         }

         L.endSection("Layer#parentMatrix");
         if (this.transform.getOpacity() == null) {
            var4 = 100;
         } else {
            var4 = (Integer)this.transform.getOpacity().getValue();
         }

         var3 = (int)((float)var3 / 255.0F * (float)var4 / 100.0F * 255.0F);
         if (!this.hasMatteOnThisLayer() && !this.hasMasksOnThisLayer()) {
            this.matrix.preConcat(this.transform.getMatrix());
            L.beginSection("Layer#drawLayer");
            this.drawLayer(var1, this.matrix, var3);
            L.endSection("Layer#drawLayer");
            this.recordRenderTime(L.endSection(this.drawTraceName));
         } else {
            L.beginSection("Layer#computeBounds");
            this.getBounds(this.rect, this.matrix, false);
            this.intersectBoundsWithMatte(this.rect, var2);
            this.matrix.preConcat(this.transform.getMatrix());
            this.intersectBoundsWithMask(this.rect, this.matrix);
            if (!this.rect.intersect(0.0F, 0.0F, (float)var1.getWidth(), (float)var1.getHeight())) {
               this.rect.set(0.0F, 0.0F, 0.0F, 0.0F);
            }

            L.endSection("Layer#computeBounds");
            if (this.rect.width() >= 1.0F && this.rect.height() >= 1.0F) {
               L.beginSection("Layer#saveLayer");
               this.contentPaint.setAlpha(255);
               Utils.saveLayerCompat(var1, this.rect, this.contentPaint);
               L.endSection("Layer#saveLayer");
               this.clearCanvas(var1);
               L.beginSection("Layer#drawLayer");
               this.drawLayer(var1, this.matrix, var3);
               L.endSection("Layer#drawLayer");
               if (this.hasMasksOnThisLayer()) {
                  this.applyMasks(var1, this.matrix);
               }

               if (this.hasMatteOnThisLayer()) {
                  L.beginSection("Layer#drawMatte");
                  L.beginSection("Layer#saveLayer");
                  Utils.saveLayerCompat(var1, this.rect, this.mattePaint, 19);
                  L.endSection("Layer#saveLayer");
                  this.clearCanvas(var1);
                  this.matteLayer.draw(var1, var2, var3);
                  L.beginSection("Layer#restoreLayer");
                  var1.restore();
                  L.endSection("Layer#restoreLayer");
                  L.endSection("Layer#drawMatte");
               }

               L.beginSection("Layer#restoreLayer");
               var1.restore();
               L.endSection("Layer#restoreLayer");
            }

            if (this.outlineMasksAndMattes) {
               Paint var5 = this.outlineMasksAndMattesPaint;
               if (var5 != null) {
                  var5.setStyle(Style.STROKE);
                  this.outlineMasksAndMattesPaint.setColor(-251901);
                  this.outlineMasksAndMattesPaint.setStrokeWidth(4.0F);
                  var1.drawRect(this.rect, this.outlineMasksAndMattesPaint);
                  this.outlineMasksAndMattesPaint.setStyle(Style.FILL);
                  this.outlineMasksAndMattesPaint.setColor(1357638635);
                  var1.drawRect(this.rect, this.outlineMasksAndMattesPaint);
               }
            }

            this.recordRenderTime(L.endSection(this.drawTraceName));
         }
      } else {
         L.endSection(this.drawTraceName);
      }
   }

   abstract void drawLayer(Canvas var1, Matrix var2, int var3);

   public BlurEffect getBlurEffect() {
      return this.layerModel.getBlurEffect();
   }

   public BlurMaskFilter getBlurMaskFilter(float var1) {
      if (this.blurMaskFilterRadius == var1) {
         return this.blurMaskFilter;
      } else {
         BlurMaskFilter var2 = new BlurMaskFilter(var1 / 2.0F, Blur.NORMAL);
         this.blurMaskFilter = var2;
         this.blurMaskFilterRadius = var1;
         return var2;
      }
   }

   public void getBounds(RectF var1, Matrix var2, boolean var3) {
      this.rect.set(0.0F, 0.0F, 0.0F, 0.0F);
      this.buildParentLayerListIfNeeded();
      this.boundsMatrix.set(var2);
      if (var3) {
         List var5 = this.parentLayers;
         if (var5 != null) {
            for(int var4 = var5.size() - 1; var4 >= 0; --var4) {
               this.boundsMatrix.preConcat(((BaseLayer)this.parentLayers.get(var4)).transform.getMatrix());
            }
         } else {
            BaseLayer var6 = this.parentLayer;
            if (var6 != null) {
               this.boundsMatrix.preConcat(var6.transform.getMatrix());
            }
         }
      }

      this.boundsMatrix.preConcat(this.transform.getMatrix());
   }

   public DropShadowEffect getDropShadowEffect() {
      return this.layerModel.getDropShadowEffect();
   }

   Layer getLayerModel() {
      return this.layerModel;
   }

   public String getName() {
      return this.layerModel.getName();
   }

   boolean hasMasksOnThisLayer() {
      MaskKeyframeAnimation var2 = this.mask;
      boolean var1;
      if (var2 != null && !var2.getMaskAnimations().isEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   boolean hasMatteOnThisLayer() {
      boolean var1;
      if (this.matteLayer != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   // $FF: synthetic method
   public void lambda$setupInOutAnimations$0$com_airbnb_lottie_model_layer_BaseLayer/* $FF was: lambda$setupInOutAnimations$0$com-airbnb-lottie-model-layer-BaseLayer*/() {
      boolean var1;
      if (this.inOutAnimation.getFloatValue() == 1.0F) {
         var1 = true;
      } else {
         var1 = false;
      }

      this.setVisible(var1);
   }

   public void onValueChanged() {
      this.invalidateSelf();
   }

   public void removeAnimation(BaseKeyframeAnimation<?, ?> var1) {
      this.animations.remove(var1);
   }

   void resolveChildKeyPath(KeyPath var1, int var2, List<KeyPath> var3, KeyPath var4) {
   }

   public void resolveKeyPath(KeyPath var1, int var2, List<KeyPath> var3, KeyPath var4) {
      BaseLayer var6 = this.matteLayer;
      KeyPath var7;
      if (var6 != null) {
         var7 = var4.addKey(var6.getName());
         if (var1.fullyResolvesTo(this.matteLayer.getName(), var2)) {
            var3.add(var7.resolve(this.matteLayer));
         }

         if (var1.propagateToChildren(this.getName(), var2)) {
            int var5 = var1.incrementDepthBy(this.matteLayer.getName(), var2);
            this.matteLayer.resolveChildKeyPath(var1, var5 + var2, var3, var7);
         }
      }

      if (var1.matches(this.getName(), var2)) {
         var7 = var4;
         if (!"__container".equals(this.getName())) {
            var4 = var4.addKey(this.getName());
            var7 = var4;
            if (var1.fullyResolvesTo(this.getName(), var2)) {
               var3.add(var4.resolve(this));
               var7 = var4;
            }
         }

         if (var1.propagateToChildren(this.getName(), var2)) {
            this.resolveChildKeyPath(var1, var2 + var1.incrementDepthBy(this.getName(), var2), var3, var7);
         }

      }
   }

   public void setContents(List<Content> var1, List<Content> var2) {
   }

   void setMatteLayer(BaseLayer var1) {
      this.matteLayer = var1;
   }

   void setOutlineMasksAndMattes(boolean var1) {
      if (var1 && this.outlineMasksAndMattesPaint == null) {
         this.outlineMasksAndMattesPaint = new LPaint();
      }

      this.outlineMasksAndMattes = var1;
   }

   void setParentLayer(BaseLayer var1) {
      this.parentLayer = var1;
   }

   void setProgress(float var1) {
      this.transform.setProgress(var1);
      MaskKeyframeAnimation var4 = this.mask;
      byte var3 = 0;
      int var2;
      if (var4 != null) {
         for(var2 = 0; var2 < this.mask.getMaskAnimations().size(); ++var2) {
            ((BaseKeyframeAnimation)this.mask.getMaskAnimations().get(var2)).setProgress(var1);
         }
      }

      FloatKeyframeAnimation var5 = this.inOutAnimation;
      if (var5 != null) {
         var5.setProgress(var1);
      }

      BaseLayer var6 = this.matteLayer;
      var2 = var3;
      if (var6 != null) {
         var6.setProgress(var1);
         var2 = var3;
      }

      while(var2 < this.animations.size()) {
         ((BaseKeyframeAnimation)this.animations.get(var2)).setProgress(var1);
         ++var2;
      }

   }
}
