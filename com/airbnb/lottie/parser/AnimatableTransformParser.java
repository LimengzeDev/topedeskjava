package com.airbnb.lottie.parser;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePathValue;
import com.airbnb.lottie.model.animatable.AnimatableScaleValue;
import com.airbnb.lottie.model.animatable.AnimatableSplitDimensionPathValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.ScaleXY;
import java.io.IOException;

public class AnimatableTransformParser {
   private static final JsonReader.Options ANIMATABLE_NAMES = JsonReader.Options.of("k");
   private static final JsonReader.Options NAMES = JsonReader.Options.of("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

   private AnimatableTransformParser() {
   }

   private static boolean isAnchorPointIdentity(AnimatablePathValue var0) {
      boolean var2 = false;
      boolean var1;
      if (var0 != null) {
         var1 = var2;
         if (!var0.isStatic()) {
            return var1;
         }

         var1 = var2;
         if (!((PointF)((Keyframe)var0.getKeyframes().get(0)).startValue).equals(0.0F, 0.0F)) {
            return var1;
         }
      }

      var1 = true;
      return var1;
   }

   private static boolean isPositionIdentity(AnimatableValue<PointF, PointF> var0) {
      boolean var2 = false;
      boolean var1;
      if (var0 != null) {
         var1 = var2;
         if (var0 instanceof AnimatableSplitDimensionPathValue) {
            return var1;
         }

         var1 = var2;
         if (!var0.isStatic()) {
            return var1;
         }

         var1 = var2;
         if (!((PointF)((Keyframe)var0.getKeyframes().get(0)).startValue).equals(0.0F, 0.0F)) {
            return var1;
         }
      }

      var1 = true;
      return var1;
   }

   private static boolean isRotationIdentity(AnimatableFloatValue var0) {
      boolean var2 = false;
      boolean var1;
      if (var0 != null) {
         var1 = var2;
         if (!var0.isStatic()) {
            return var1;
         }

         var1 = var2;
         if ((Float)((Keyframe)var0.getKeyframes().get(0)).startValue != 0.0F) {
            return var1;
         }
      }

      var1 = true;
      return var1;
   }

   private static boolean isScaleIdentity(AnimatableScaleValue var0) {
      boolean var2 = false;
      boolean var1;
      if (var0 != null) {
         var1 = var2;
         if (!var0.isStatic()) {
            return var1;
         }

         var1 = var2;
         if (!((ScaleXY)((Keyframe)var0.getKeyframes().get(0)).startValue).equals(1.0F, 1.0F)) {
            return var1;
         }
      }

      var1 = true;
      return var1;
   }

   private static boolean isSkewAngleIdentity(AnimatableFloatValue var0) {
      boolean var2 = false;
      boolean var1;
      if (var0 != null) {
         var1 = var2;
         if (!var0.isStatic()) {
            return var1;
         }

         var1 = var2;
         if ((Float)((Keyframe)var0.getKeyframes().get(0)).startValue != 0.0F) {
            return var1;
         }
      }

      var1 = true;
      return var1;
   }

   private static boolean isSkewIdentity(AnimatableFloatValue var0) {
      boolean var2 = false;
      boolean var1;
      if (var0 != null) {
         var1 = var2;
         if (!var0.isStatic()) {
            return var1;
         }

         var1 = var2;
         if ((Float)((Keyframe)var0.getKeyframes().get(0)).startValue != 0.0F) {
            return var1;
         }
      }

      var1 = true;
      return var1;
   }

   public static AnimatableTransform parse(JsonReader var0, LottieComposition var1) throws IOException {
      boolean var2;
      if (var0.peek() == JsonReader.Token.BEGIN_OBJECT) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var0.beginObject();
      }

      AnimatableFloatValue var8 = null;
      AnimatablePathValue var3 = null;
      AnimatableValue var7 = null;
      AnimatableScaleValue var6 = null;
      AnimatableFloatValue var5 = null;
      AnimatableFloatValue var4 = null;
      AnimatableIntegerValue var11 = null;
      AnimatableFloatValue var10 = null;
      AnimatableFloatValue var9 = null;

      while(true) {
         while(var0.hasNext()) {
            switch (var0.selectName(NAMES)) {
               case 0:
                  var0.beginObject();

                  while(var0.hasNext()) {
                     if (var0.selectName(ANIMATABLE_NAMES) != 0) {
                        var0.skipName();
                        var0.skipValue();
                     } else {
                        var3 = AnimatablePathValueParser.parse(var0, var1);
                     }
                  }

                  var0.endObject();
                  break;
               case 1:
                  var7 = AnimatablePathValueParser.parseSplitPath(var0, var1);
                  break;
               case 2:
                  var6 = AnimatableValueParser.parseScale(var0, var1);
                  break;
               case 3:
                  var1.addWarning("Lottie doesn't support 3D layers.");
               case 4:
                  var8 = AnimatableValueParser.parseFloat(var0, var1, false);
                  if (var8.getKeyframes().isEmpty()) {
                     var8.getKeyframes().add(new Keyframe(var1, 0.0F, 0.0F, (Interpolator)null, 0.0F, var1.getEndFrame()));
                  } else if (((Keyframe)var8.getKeyframes().get(0)).startValue == null) {
                     var8.getKeyframes().set(0, new Keyframe(var1, 0.0F, 0.0F, (Interpolator)null, 0.0F, var1.getEndFrame()));
                  }
                  break;
               case 5:
                  var11 = AnimatableValueParser.parseInteger(var0, var1);
                  break;
               case 6:
                  var10 = AnimatableValueParser.parseFloat(var0, var1, false);
                  break;
               case 7:
                  var9 = AnimatableValueParser.parseFloat(var0, var1, false);
                  break;
               case 8:
                  var5 = AnimatableValueParser.parseFloat(var0, var1, false);
                  break;
               case 9:
                  var4 = AnimatableValueParser.parseFloat(var0, var1, false);
                  break;
               default:
                  var0.skipName();
                  var0.skipValue();
            }
         }

         if (var2) {
            var0.endObject();
         }

         AnimatablePathValue var12;
         if (isAnchorPointIdentity(var3)) {
            var12 = null;
         } else {
            var12 = var3;
         }

         AnimatableValue var13;
         if (isPositionIdentity(var7)) {
            var13 = null;
         } else {
            var13 = var7;
         }

         AnimatableFloatValue var14;
         if (isRotationIdentity(var8)) {
            var14 = null;
         } else {
            var14 = var8;
         }

         AnimatableScaleValue var15 = var6;
         if (isScaleIdentity(var6)) {
            var15 = null;
         }

         if (isSkewIdentity(var5)) {
            var5 = null;
         }

         if (isSkewAngleIdentity(var4)) {
            var4 = null;
         }

         return new AnimatableTransform(var12, var13, var15, var14, var11, var10, var9, var5, var4);
      }
   }
}
