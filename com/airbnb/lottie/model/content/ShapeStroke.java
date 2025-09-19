package com.airbnb.lottie.model.content;

import android.graphics.Paint;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.StrokeContent;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.List;

public class ShapeStroke implements ContentModel {
   private final LineCapType capType;
   private final AnimatableColorValue color;
   private final boolean hidden;
   private final LineJoinType joinType;
   private final List<AnimatableFloatValue> lineDashPattern;
   private final float miterLimit;
   private final String name;
   private final AnimatableFloatValue offset;
   private final AnimatableIntegerValue opacity;
   private final AnimatableFloatValue width;

   public ShapeStroke(String var1, AnimatableFloatValue var2, List<AnimatableFloatValue> var3, AnimatableColorValue var4, AnimatableIntegerValue var5, AnimatableFloatValue var6, LineCapType var7, LineJoinType var8, float var9, boolean var10) {
      this.name = var1;
      this.offset = var2;
      this.lineDashPattern = var3;
      this.color = var4;
      this.opacity = var5;
      this.width = var6;
      this.capType = var7;
      this.joinType = var8;
      this.miterLimit = var9;
      this.hidden = var10;
   }

   public LineCapType getCapType() {
      return this.capType;
   }

   public AnimatableColorValue getColor() {
      return this.color;
   }

   public AnimatableFloatValue getDashOffset() {
      return this.offset;
   }

   public LineJoinType getJoinType() {
      return this.joinType;
   }

   public List<AnimatableFloatValue> getLineDashPattern() {
      return this.lineDashPattern;
   }

   public float getMiterLimit() {
      return this.miterLimit;
   }

   public String getName() {
      return this.name;
   }

   public AnimatableIntegerValue getOpacity() {
      return this.opacity;
   }

   public AnimatableFloatValue getWidth() {
      return this.width;
   }

   public boolean isHidden() {
      return this.hidden;
   }

   public Content toContent(LottieDrawable var1, BaseLayer var2) {
      return new StrokeContent(var1, var2, this);
   }

   public static enum LineCapType {
      private static final LineCapType[] $VALUES;
      BUTT,
      ROUND,
      UNKNOWN;

      static {
         LineCapType var1 = new LineCapType("BUTT", 0);
         BUTT = var1;
         LineCapType var0 = new LineCapType("ROUND", 1);
         ROUND = var0;
         LineCapType var2 = new LineCapType("UNKNOWN", 2);
         UNKNOWN = var2;
         $VALUES = new LineCapType[]{var1, var0, var2};
      }

      public Paint.Cap toPaintCap() {
         int var1 = null.$SwitchMap$com$airbnb$lottie$model$content$ShapeStroke$LineCapType[this.ordinal()];
         if (var1 != 1) {
            return var1 != 2 ? Cap.SQUARE : Cap.ROUND;
         } else {
            return Cap.BUTT;
         }
      }
   }

   public static enum LineJoinType {
      private static final LineJoinType[] $VALUES;
      BEVEL,
      MITER,
      ROUND;

      static {
         LineJoinType var0 = new LineJoinType("MITER", 0);
         MITER = var0;
         LineJoinType var1 = new LineJoinType("ROUND", 1);
         ROUND = var1;
         LineJoinType var2 = new LineJoinType("BEVEL", 2);
         BEVEL = var2;
         $VALUES = new LineJoinType[]{var0, var1, var2};
      }

      public Paint.Join toPaintJoin() {
         int var1 = null.$SwitchMap$com$airbnb$lottie$model$content$ShapeStroke$LineJoinType[this.ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               return var1 != 3 ? null : Join.ROUND;
            } else {
               return Join.MITER;
            }
         } else {
            return Join.BEVEL;
         }
      }
   }
}
