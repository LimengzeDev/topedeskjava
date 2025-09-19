package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CompositionLayer extends BaseLayer {
   private Boolean hasMasks;
   private Boolean hasMatte;
   private final Paint layerPaint = new Paint();
   private final List<BaseLayer> layers = new ArrayList();
   private final RectF newClipRect = new RectF();
   private final RectF rect = new RectF();
   private BaseKeyframeAnimation<Float, Float> timeRemapping;

   public CompositionLayer(LottieDrawable var1, Layer var2, List<Layer> var3, LottieComposition var4) {
      super(var1, var2);
      AnimatableFloatValue var11 = var2.getTimeRemapping();
      if (var11 != null) {
         BaseKeyframeAnimation var12 = var11.createAnimation();
         this.timeRemapping = var12;
         this.addAnimation(var12);
         this.timeRemapping.addUpdateListener(this);
      } else {
         this.timeRemapping = null;
      }

      LongSparseArray var8 = new LongSparseArray(var4.getLayers().size());
      int var5 = var3.size() - 1;
      BaseLayer var13 = null;

      while(true) {
         int var6 = 0;
         if (var5 < 0) {
            for(; var6 < var8.size(); ++var6) {
               BaseLayer var10 = (BaseLayer)var8.get(var8.keyAt(var6));
               if (var10 != null) {
                  var13 = (BaseLayer)var8.get(var10.getLayerModel().getParentId());
                  if (var13 != null) {
                     var10.setParentLayer(var13);
                  }
               }
            }

            return;
         }

         Layer var9 = (Layer)var3.get(var5);
         BaseLayer var7 = BaseLayer.forModel(this, var9, var1, var4);
         if (var7 != null) {
            var8.put(var7.getLayerModel().getId(), var7);
            if (var13 != null) {
               var13.setMatteLayer(var7);
               var13 = null;
            } else {
               this.layers.add(0, var7);
               var6 = null.$SwitchMap$com$airbnb$lottie$model$layer$Layer$MatteType[var9.getMatteType().ordinal()];
               if (var6 == 1 || var6 == 2) {
                  var13 = var7;
               }
            }
         }

         --var5;
      }
   }

   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      super.addValueCallback(var1, var2);
      if (var1 == LottieProperty.TIME_REMAP) {
         if (var2 == null) {
            BaseKeyframeAnimation var3 = this.timeRemapping;
            if (var3 != null) {
               var3.setValueCallback((LottieValueCallback)null);
            }
         } else {
            ValueCallbackKeyframeAnimation var4 = new ValueCallbackKeyframeAnimation(var2);
            this.timeRemapping = var4;
            var4.addUpdateListener(this);
            this.addAnimation(this.timeRemapping);
         }
      }

   }

   void drawLayer(Canvas var1, Matrix var2, int var3) {
      L.beginSection("CompositionLayer#draw");
      this.newClipRect.set(0.0F, 0.0F, (float)this.layerModel.getPreCompWidth(), (float)this.layerModel.getPreCompHeight());
      var2.mapRect(this.newClipRect);
      boolean var4;
      if (this.lottieDrawable.isApplyingOpacityToLayersEnabled() && this.layers.size() > 1 && var3 != 255) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         this.layerPaint.setAlpha(var3);
         Utils.saveLayerCompat(var1, this.newClipRect, this.layerPaint);
      } else {
         var1.save();
      }

      if (var4) {
         var3 = 255;
      }

      for(int var6 = this.layers.size() - 1; var6 >= 0; --var6) {
         boolean var5;
         if (!this.newClipRect.isEmpty()) {
            var5 = var1.clipRect(this.newClipRect);
         } else {
            var5 = true;
         }

         if (var5) {
            ((BaseLayer)this.layers.get(var6)).draw(var1, var2, var3);
         }
      }

      var1.restore();
      L.endSection("CompositionLayer#draw");
   }

   public void getBounds(RectF var1, Matrix var2, boolean var3) {
      super.getBounds(var1, var2, var3);

      for(int var4 = this.layers.size() - 1; var4 >= 0; --var4) {
         this.rect.set(0.0F, 0.0F, 0.0F, 0.0F);
         ((BaseLayer)this.layers.get(var4)).getBounds(this.rect, this.boundsMatrix, true);
         var1.union(this.rect);
      }

   }

   public boolean hasMasks() {
      if (this.hasMasks == null) {
         for(int var1 = this.layers.size() - 1; var1 >= 0; --var1) {
            BaseLayer var2 = (BaseLayer)this.layers.get(var1);
            if (var2 instanceof ShapeLayer) {
               if (var2.hasMasksOnThisLayer()) {
                  this.hasMasks = true;
                  return true;
               }
            } else if (var2 instanceof CompositionLayer && ((CompositionLayer)var2).hasMasks()) {
               this.hasMasks = true;
               return true;
            }
         }

         this.hasMasks = false;
      }

      return this.hasMasks;
   }

   public boolean hasMatte() {
      if (this.hasMatte == null) {
         if (this.hasMatteOnThisLayer()) {
            this.hasMatte = true;
            return true;
         }

         for(int var1 = this.layers.size() - 1; var1 >= 0; --var1) {
            if (((BaseLayer)this.layers.get(var1)).hasMatteOnThisLayer()) {
               this.hasMatte = true;
               return true;
            }
         }

         this.hasMatte = false;
      }

      return this.hasMatte;
   }

   protected void resolveChildKeyPath(KeyPath var1, int var2, List<KeyPath> var3, KeyPath var4) {
      for(int var5 = 0; var5 < this.layers.size(); ++var5) {
         ((BaseLayer)this.layers.get(var5)).resolveKeyPath(var1, var2, var3, var4);
      }

   }

   public void setOutlineMasksAndMattes(boolean var1) {
      super.setOutlineMasksAndMattes(var1);
      Iterator var2 = this.layers.iterator();

      while(var2.hasNext()) {
         ((BaseLayer)var2.next()).setOutlineMasksAndMattes(var1);
      }

   }

   public void setProgress(float var1) {
      super.setProgress(var1);
      float var2 = var1;
      if (this.timeRemapping != null) {
         var1 = this.lottieDrawable.getComposition().getDurationFrames();
         var2 = this.layerModel.getComposition().getStartFrame();
         var2 = ((Float)this.timeRemapping.getValue() * this.layerModel.getComposition().getFrameRate() - var2) / (var1 + 0.01F);
      }

      var1 = var2;
      if (this.timeRemapping == null) {
         var1 = var2 - this.layerModel.getStartProgress();
      }

      var2 = var1;
      if (this.layerModel.getTimeStretch() != 0.0F) {
         var2 = var1;
         if (!"__container".equals(this.layerModel.getName())) {
            var2 = var1 / this.layerModel.getTimeStretch();
         }
      }

      for(int var3 = this.layers.size() - 1; var3 >= 0; --var3) {
         ((BaseLayer)this.layers.get(var3)).setProgress(var2);
      }

   }
}
