package com.airbnb.lottie.parser;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;
import java.lang.ref.WeakReference;

class KeyframeParser {
   static JsonReader.Options INTERPOLATOR_NAMES = JsonReader.Options.of("x", "y");
   private static final Interpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
   private static final float MAX_CP_VALUE = 100.0F;
   static JsonReader.Options NAMES = JsonReader.Options.of("t", "s", "e", "o", "i", "h", "to", "ti");
   private static SparseArrayCompat<WeakReference<Interpolator>> pathInterpolatorCache;

   private static WeakReference<Interpolator> getInterpolator(int param0) {
      // $FF: Couldn't be decompiled
   }

   private static Interpolator interpolatorFor(PointF var0, PointF var1) {
      var0.x = MiscUtils.clamp(var0.x, -1.0F, 1.0F);
      var0.y = MiscUtils.clamp(var0.y, -100.0F, 100.0F);
      var1.x = MiscUtils.clamp(var1.x, -1.0F, 1.0F);
      var1.y = MiscUtils.clamp(var1.y, -100.0F, 100.0F);
      int var2 = Utils.hashFor(var0.x, var0.y, var1.x, var1.y);
      WeakReference var4 = getInterpolator(var2);
      Interpolator var3;
      if (var4 != null) {
         var3 = (Interpolator)var4.get();
      } else {
         var3 = null;
      }

      Object var9;
      if (var4 != null) {
         var9 = var3;
         if (var3 != null) {
            return (Interpolator)var9;
         }
      }

      Object var7;
      label30: {
         try {
            var3 = PathInterpolatorCompat.create(var0.x, var0.y, var1.x, var1.y);
         } catch (IllegalArgumentException var6) {
            if ("The Path cannot loop back on itself.".equals(var6.getMessage())) {
               var7 = PathInterpolatorCompat.create(Math.min(var0.x, 1.0F), var0.y, Math.max(var1.x, 0.0F), var1.y);
               break label30;
            }

            var7 = new LinearInterpolator();
            break label30;
         }

         var7 = var3;
      }

      try {
         WeakReference var8 = new WeakReference(var7);
         putInterpolator(var2, var8);
      } catch (ArrayIndexOutOfBoundsException var5) {
         var9 = var7;
         return (Interpolator)var9;
      }

      var9 = var7;
      return (Interpolator)var9;
   }

   static <T> Keyframe<T> parse(JsonReader var0, LottieComposition var1, float var2, ValueParser<T> var3, boolean var4, boolean var5) throws IOException {
      if (var4 && var5) {
         return parseMultiDimensionalKeyframe(var1, var0, var2, var3);
      } else {
         return var4 ? parseKeyframe(var1, var0, var2, var3) : parseStaticValue(var0, var2, var3);
      }
   }

   private static <T> Keyframe<T> parseKeyframe(LottieComposition var0, JsonReader var1, float var2, ValueParser<T> var3) throws IOException {
      var1.beginObject();
      PointF var11 = null;
      Object var12 = null;
      PointF var10 = null;
      Object var6 = var10;
      PointF var8 = var10;
      boolean var5 = false;
      float var4 = 0.0F;
      PointF var9 = var10;
      Object var7 = var10;
      var10 = (PointF)var12;

      while(var1.hasNext()) {
         switch (var1.selectName(NAMES)) {
            case 0:
               var4 = (float)var1.nextDouble();
               break;
            case 1:
               var6 = var3.parse(var1, var2);
               break;
            case 2:
               var7 = var3.parse(var1, var2);
               break;
            case 3:
               var11 = JsonUtils.jsonToPoint(var1, 1.0F);
               break;
            case 4:
               var10 = JsonUtils.jsonToPoint(var1, 1.0F);
               break;
            case 5:
               if (var1.nextInt() == 1) {
                  var5 = true;
               } else {
                  var5 = false;
               }
               break;
            case 6:
               var9 = JsonUtils.jsonToPoint(var1, var2);
               break;
            case 7:
               var8 = JsonUtils.jsonToPoint(var1, var2);
               break;
            default:
               var1.skipValue();
         }
      }

      var1.endObject();
      Interpolator var14;
      Object var15;
      if (var5) {
         var14 = LINEAR_INTERPOLATOR;
         var15 = var6;
      } else {
         if (var11 != null && var10 != null) {
            var14 = interpolatorFor(var11, var10);
         } else {
            var14 = LINEAR_INTERPOLATOR;
         }

         var15 = var7;
      }

      Keyframe var13 = new Keyframe(var0, var6, var15, var14, var4, (Float)null);
      var13.pathCp1 = var9;
      var13.pathCp2 = var8;
      return var13;
   }

   private static <T> Keyframe<T> parseMultiDimensionalKeyframe(LottieComposition var0, JsonReader var1, float var2, ValueParser<T> var3) throws IOException {
      var1.beginObject();
      PointF var11 = null;
      boolean var9 = false;
      PointF var20 = null;
      PointF var19 = null;
      PointF var18 = null;
      Object var14 = null;
      PointF var15 = null;
      PointF var17 = null;
      PointF var16 = null;
      float var4 = 0.0F;
      PointF var12 = null;
      Object var13 = null;

      while(true) {
         while(var1.hasNext()) {
            float var5;
            float var6;
            float var7;
            float var8;
            int var10;
            switch (var1.selectName(NAMES)) {
               case 0:
                  var4 = (float)var1.nextDouble();
                  break;
               case 1:
                  var14 = var3.parse(var1, var2);
                  break;
               case 2:
                  var13 = var3.parse(var1, var2);
                  break;
               case 3:
                  if (var1.peek() != JsonReader.Token.BEGIN_OBJECT) {
                     var20 = JsonUtils.jsonToPoint(var1, var2);
                     break;
                  }

                  var1.beginObject();
                  var8 = 0.0F;
                  var5 = 0.0F;
                  var7 = 0.0F;
                  var6 = 0.0F;

                  while(var1.hasNext()) {
                     var10 = var1.selectName(INTERPOLATOR_NAMES);
                     if (var10 != 0) {
                        if (var10 != 1) {
                           var1.skipValue();
                        } else if (var1.peek() == JsonReader.Token.NUMBER) {
                           var6 = (float)var1.nextDouble();
                           var5 = var6;
                        } else {
                           var1.beginArray();
                           var5 = (float)var1.nextDouble();
                           if (var1.peek() == JsonReader.Token.NUMBER) {
                              var6 = (float)var1.nextDouble();
                           } else {
                              var6 = var5;
                           }

                           var1.endArray();
                        }
                     } else if (var1.peek() == JsonReader.Token.NUMBER) {
                        var7 = (float)var1.nextDouble();
                        var8 = var7;
                     } else {
                        var1.beginArray();
                        var8 = (float)var1.nextDouble();
                        if (var1.peek() == JsonReader.Token.NUMBER) {
                           var7 = (float)var1.nextDouble();
                        } else {
                           var7 = var8;
                        }

                        var1.endArray();
                     }
                  }

                  var18 = new PointF(var8, var5);
                  var15 = new PointF(var7, var6);
                  var1.endObject();
                  break;
               case 4:
                  if (var1.peek() != JsonReader.Token.BEGIN_OBJECT) {
                     var19 = JsonUtils.jsonToPoint(var1, var2);
                     break;
                  }

                  var1.beginObject();
                  var8 = 0.0F;
                  var6 = 0.0F;
                  var5 = 0.0F;
                  var7 = 0.0F;

                  while(var1.hasNext()) {
                     var10 = var1.selectName(INTERPOLATOR_NAMES);
                     if (var10 != 0) {
                        if (var10 != 1) {
                           var1.skipValue();
                        } else if (var1.peek() == JsonReader.Token.NUMBER) {
                           var7 = (float)var1.nextDouble();
                           var6 = var7;
                        } else {
                           var1.beginArray();
                           var6 = (float)var1.nextDouble();
                           if (var1.peek() == JsonReader.Token.NUMBER) {
                              var7 = (float)var1.nextDouble();
                           } else {
                              var7 = var6;
                           }

                           var1.endArray();
                        }
                     } else if (var1.peek() == JsonReader.Token.NUMBER) {
                        var5 = (float)var1.nextDouble();
                        var8 = var5;
                     } else {
                        var1.beginArray();
                        var8 = (float)var1.nextDouble();
                        if (var1.peek() == JsonReader.Token.NUMBER) {
                           var5 = (float)var1.nextDouble();
                        } else {
                           var5 = var8;
                        }

                        var1.endArray();
                     }
                  }

                  var17 = new PointF(var8, var6);
                  var16 = new PointF(var5, var7);
                  var1.endObject();
                  break;
               case 5:
                  if (var1.nextInt() == 1) {
                     var9 = true;
                  } else {
                     var9 = false;
                  }
                  break;
               case 6:
                  var12 = JsonUtils.jsonToPoint(var1, var2);
                  break;
               case 7:
                  var11 = JsonUtils.jsonToPoint(var1, var2);
                  break;
               default:
                  var1.skipValue();
            }
         }

         Object var22;
         Interpolator var24;
         Interpolator var25;
         Interpolator var26;
         label112: {
            var1.endObject();
            if (var9) {
               var24 = LINEAR_INTERPOLATOR;
               var22 = var14;
            } else {
               if (var20 != null && var19 != null) {
                  var24 = interpolatorFor(var20, var19);
               } else {
                  if (var18 != null && var15 != null && var17 != null && var16 != null) {
                     Interpolator var23 = interpolatorFor(var18, var17);
                     var26 = interpolatorFor(var15, var16);
                     var25 = var23;
                     var22 = var13;
                     var24 = null;
                     break label112;
                  }

                  var24 = LINEAR_INTERPOLATOR;
               }

               var22 = var13;
            }

            var25 = null;
            var26 = null;
         }

         Keyframe var21;
         if (var25 != null && var26 != null) {
            var21 = new Keyframe(var0, var14, var22, var25, var26, var4, (Float)null);
         } else {
            var21 = new Keyframe(var0, var14, var22, var24, var4, (Float)null);
         }

         var21.pathCp1 = var12;
         var21.pathCp2 = var11;
         return var21;
      }
   }

   private static <T> Keyframe<T> parseStaticValue(JsonReader var0, float var1, ValueParser<T> var2) throws IOException {
      return new Keyframe(var2.parse(var0, var1));
   }

   private static SparseArrayCompat<WeakReference<Interpolator>> pathInterpolatorCache() {
      if (pathInterpolatorCache == null) {
         pathInterpolatorCache = new SparseArrayCompat();
      }

      return pathInterpolatorCache;
   }

   private static void putInterpolator(int param0, WeakReference<Interpolator> param1) {
      // $FF: Couldn't be decompiled
   }
}
