package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

public class ContentGroup implements DrawingContent, PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElement {
   private final List<Content> contents;
   private final boolean hidden;
   private final LottieDrawable lottieDrawable;
   private final Matrix matrix;
   private final String name;
   private final Paint offScreenPaint;
   private final RectF offScreenRectF;
   private final Path path;
   private List<PathContent> pathContents;
   private final RectF rect;
   private TransformKeyframeAnimation transformAnimation;

   public ContentGroup(LottieDrawable var1, BaseLayer var2, ShapeGroup var3) {
      this(var1, var2, var3.getName(), var3.isHidden(), contentsFromModels(var1, var2, var3.getItems()), findTransform(var3.getItems()));
   }

   ContentGroup(LottieDrawable var1, BaseLayer var2, String var3, boolean var4, List<Content> var5, AnimatableTransform var6) {
      this.offScreenPaint = new LPaint();
      this.offScreenRectF = new RectF();
      this.matrix = new Matrix();
      this.path = new Path();
      this.rect = new RectF();
      this.name = var3;
      this.lottieDrawable = var1;
      this.hidden = var4;
      this.contents = var5;
      if (var6 != null) {
         TransformKeyframeAnimation var8 = var6.createAnimation();
         this.transformAnimation = var8;
         var8.addAnimationsToLayer(var2);
         this.transformAnimation.addListener(this);
      }

      ArrayList var10 = new ArrayList();

      int var7;
      for(var7 = var5.size() - 1; var7 >= 0; --var7) {
         Content var9 = (Content)var5.get(var7);
         if (var9 instanceof GreedyContent) {
            var10.add((GreedyContent)var9);
         }
      }

      for(var7 = var10.size() - 1; var7 >= 0; --var7) {
         ((GreedyContent)var10.get(var7)).absorbContent(var5.listIterator(var5.size()));
      }

   }

   private static List<Content> contentsFromModels(LottieDrawable var0, BaseLayer var1, List<ContentModel> var2) {
      ArrayList var5 = new ArrayList(var2.size());

      for(int var3 = 0; var3 < var2.size(); ++var3) {
         Content var4 = ((ContentModel)var2.get(var3)).toContent(var0, var1);
         if (var4 != null) {
            var5.add(var4);
         }
      }

      return var5;
   }

   static AnimatableTransform findTransform(List<ContentModel> var0) {
      for(int var1 = 0; var1 < var0.size(); ++var1) {
         ContentModel var2 = (ContentModel)var0.get(var1);
         if (var2 instanceof AnimatableTransform) {
            return (AnimatableTransform)var2;
         }
      }

      return null;
   }

   private boolean hasTwoOrMoreDrawableContent() {
      int var3 = 0;

      int var1;
      for(int var2 = 0; var3 < this.contents.size(); var2 = var1) {
         var1 = var2;
         if (this.contents.get(var3) instanceof DrawingContent) {
            ++var2;
            var1 = var2;
            if (var2 >= 2) {
               return true;
            }
         }

         ++var3;
      }

      return false;
   }

   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      TransformKeyframeAnimation var3 = this.transformAnimation;
      if (var3 != null) {
         var3.applyValueCallback(var1, var2);
      }

   }

   public void draw(Canvas var1, Matrix var2, int var3) {
      if (!this.hidden) {
         this.matrix.set(var2);
         TransformKeyframeAnimation var6 = this.transformAnimation;
         int var4 = var3;
         if (var6 != null) {
            this.matrix.preConcat(var6.getMatrix());
            if (this.transformAnimation.getOpacity() == null) {
               var4 = 100;
            } else {
               var4 = (Integer)this.transformAnimation.getOpacity().getValue();
            }

            var4 = (int)((float)var4 / 100.0F * (float)var3 / 255.0F * 255.0F);
         }

         boolean var8;
         if (this.lottieDrawable.isApplyingOpacityToLayersEnabled() && this.hasTwoOrMoreDrawableContent() && var4 != 255) {
            var8 = true;
         } else {
            var8 = false;
         }

         if (var8) {
            this.offScreenRectF.set(0.0F, 0.0F, 0.0F, 0.0F);
            this.getBounds(this.offScreenRectF, this.matrix, true);
            this.offScreenPaint.setAlpha(var4);
            Utils.saveLayerCompat(var1, this.offScreenRectF, this.offScreenPaint);
         }

         if (var8) {
            var4 = 255;
         }

         for(int var5 = this.contents.size() - 1; var5 >= 0; --var5) {
            Object var7 = this.contents.get(var5);
            if (var7 instanceof DrawingContent) {
               ((DrawingContent)var7).draw(var1, this.matrix, var4);
            }
         }

         if (var8) {
            var1.restore();
         }

      }
   }

   public void getBounds(RectF var1, Matrix var2, boolean var3) {
      this.matrix.set(var2);
      TransformKeyframeAnimation var5 = this.transformAnimation;
      if (var5 != null) {
         this.matrix.preConcat(var5.getMatrix());
      }

      this.rect.set(0.0F, 0.0F, 0.0F, 0.0F);

      for(int var4 = this.contents.size() - 1; var4 >= 0; --var4) {
         Content var6 = (Content)this.contents.get(var4);
         if (var6 instanceof DrawingContent) {
            ((DrawingContent)var6).getBounds(this.rect, this.matrix, var3);
            var1.union(this.rect);
         }
      }

   }

   public String getName() {
      return this.name;
   }

   public Path getPath() {
      this.matrix.reset();
      TransformKeyframeAnimation var2 = this.transformAnimation;
      if (var2 != null) {
         this.matrix.set(var2.getMatrix());
      }

      this.path.reset();
      if (this.hidden) {
         return this.path;
      } else {
         for(int var1 = this.contents.size() - 1; var1 >= 0; --var1) {
            Content var3 = (Content)this.contents.get(var1);
            if (var3 instanceof PathContent) {
               this.path.addPath(((PathContent)var3).getPath(), this.matrix);
            }
         }

         return this.path;
      }
   }

   List<PathContent> getPathList() {
      if (this.pathContents == null) {
         this.pathContents = new ArrayList();

         for(int var1 = 0; var1 < this.contents.size(); ++var1) {
            Content var2 = (Content)this.contents.get(var1);
            if (var2 instanceof PathContent) {
               this.pathContents.add((PathContent)var2);
            }
         }
      }

      return this.pathContents;
   }

   Matrix getTransformationMatrix() {
      TransformKeyframeAnimation var1 = this.transformAnimation;
      if (var1 != null) {
         return var1.getMatrix();
      } else {
         this.matrix.reset();
         return this.matrix;
      }
   }

   public void onValueChanged() {
      this.lottieDrawable.invalidateSelf();
   }

   public void resolveKeyPath(KeyPath var1, int var2, List<KeyPath> var3, KeyPath var4) {
      if (var1.matches(this.getName(), var2) || "__container".equals(this.getName())) {
         KeyPath var7 = var4;
         if (!"__container".equals(this.getName())) {
            var4 = var4.addKey(this.getName());
            var7 = var4;
            if (var1.fullyResolvesTo(this.getName(), var2)) {
               var3.add(var4.resolve(this));
               var7 = var4;
            }
         }

         if (var1.propagateToChildren(this.getName(), var2)) {
            int var6 = var1.incrementDepthBy(this.getName(), var2);

            for(int var5 = 0; var5 < this.contents.size(); ++var5) {
               Content var8 = (Content)this.contents.get(var5);
               if (var8 instanceof KeyPathElement) {
                  ((KeyPathElement)var8).resolveKeyPath(var1, var2 + var6, var3, var7);
               }
            }
         }

      }
   }

   public void setContents(List<Content> var1, List<Content> var2) {
      ArrayList var5 = new ArrayList(var1.size() + this.contents.size());
      var5.addAll(var1);

      for(int var3 = this.contents.size() - 1; var3 >= 0; --var3) {
         Content var4 = (Content)this.contents.get(var3);
         var4.setContents(var5, this.contents.subList(0, var3));
         var5.add(var4);
      }

   }
}
