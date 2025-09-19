package com.airbnb.lottie.model.layer;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.parser.DropShadowEffect;
import com.airbnb.lottie.value.Keyframe;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public class Layer {
   private final BlurEffect blurEffect;
   private final LottieComposition composition;
   private final DropShadowEffect dropShadowEffect;
   private final boolean hidden;
   private final List<Keyframe<Float>> inOutKeyframes;
   private final long layerId;
   private final String layerName;
   private final LayerType layerType;
   private final List<Mask> masks;
   private final MatteType matteType;
   private final long parentId;
   private final int preCompHeight;
   private final int preCompWidth;
   private final String refId;
   private final List<ContentModel> shapes;
   private final int solidColor;
   private final int solidHeight;
   private final int solidWidth;
   private final float startFrame;
   private final AnimatableTextFrame text;
   private final AnimatableTextProperties textProperties;
   private final AnimatableFloatValue timeRemapping;
   private final float timeStretch;
   private final AnimatableTransform transform;

   public Layer(List<ContentModel> var1, LottieComposition var2, String var3, long var4, LayerType var6, long var7, String var9, List<Mask> var10, AnimatableTransform var11, int var12, int var13, int var14, float var15, float var16, int var17, int var18, AnimatableTextFrame var19, AnimatableTextProperties var20, List<Keyframe<Float>> var21, MatteType var22, AnimatableFloatValue var23, boolean var24, BlurEffect var25, DropShadowEffect var26) {
      this.shapes = var1;
      this.composition = var2;
      this.layerName = var3;
      this.layerId = var4;
      this.layerType = var6;
      this.parentId = var7;
      this.refId = var9;
      this.masks = var10;
      this.transform = var11;
      this.solidWidth = var12;
      this.solidHeight = var13;
      this.solidColor = var14;
      this.timeStretch = var15;
      this.startFrame = var16;
      this.preCompWidth = var17;
      this.preCompHeight = var18;
      this.text = var19;
      this.textProperties = var20;
      this.inOutKeyframes = var21;
      this.matteType = var22;
      this.timeRemapping = var23;
      this.hidden = var24;
      this.blurEffect = var25;
      this.dropShadowEffect = var26;
   }

   public BlurEffect getBlurEffect() {
      return this.blurEffect;
   }

   LottieComposition getComposition() {
      return this.composition;
   }

   public DropShadowEffect getDropShadowEffect() {
      return this.dropShadowEffect;
   }

   public long getId() {
      return this.layerId;
   }

   List<Keyframe<Float>> getInOutKeyframes() {
      return this.inOutKeyframes;
   }

   public LayerType getLayerType() {
      return this.layerType;
   }

   List<Mask> getMasks() {
      return this.masks;
   }

   MatteType getMatteType() {
      return this.matteType;
   }

   String getName() {
      return this.layerName;
   }

   long getParentId() {
      return this.parentId;
   }

   int getPreCompHeight() {
      return this.preCompHeight;
   }

   int getPreCompWidth() {
      return this.preCompWidth;
   }

   String getRefId() {
      return this.refId;
   }

   List<ContentModel> getShapes() {
      return this.shapes;
   }

   int getSolidColor() {
      return this.solidColor;
   }

   int getSolidHeight() {
      return this.solidHeight;
   }

   int getSolidWidth() {
      return this.solidWidth;
   }

   float getStartProgress() {
      return this.startFrame / this.composition.getDurationFrames();
   }

   AnimatableTextFrame getText() {
      return this.text;
   }

   AnimatableTextProperties getTextProperties() {
      return this.textProperties;
   }

   AnimatableFloatValue getTimeRemapping() {
      return this.timeRemapping;
   }

   float getTimeStretch() {
      return this.timeStretch;
   }

   AnimatableTransform getTransform() {
      return this.transform;
   }

   public boolean isHidden() {
      return this.hidden;
   }

   public String toString() {
      return this.toString("");
   }

   public String toString(String var1) {
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(this.getName());
      var3.append("\n");
      Layer var2 = this.composition.layerModelForId(this.getParentId());
      if (var2 != null) {
         var3.append("\t\tParents: ");
         var3.append(var2.getName());

         for(var2 = this.composition.layerModelForId(var2.getParentId()); var2 != null; var2 = this.composition.layerModelForId(var2.getParentId())) {
            var3.append("->");
            var3.append(var2.getName());
         }

         var3.append(var1);
         var3.append("\n");
      }

      if (!this.getMasks().isEmpty()) {
         var3.append(var1);
         var3.append("\tMasks: ");
         var3.append(this.getMasks().size());
         var3.append("\n");
      }

      if (this.getSolidWidth() != 0 && this.getSolidHeight() != 0) {
         var3.append(var1);
         var3.append("\tBackground: ");
         var3.append(String.format(Locale.US, "%dx%d %X\n", this.getSolidWidth(), this.getSolidHeight(), this.getSolidColor()));
      }

      if (!this.shapes.isEmpty()) {
         var3.append(var1);
         var3.append("\tShapes:\n");
         Iterator var4 = this.shapes.iterator();

         while(var4.hasNext()) {
            Object var5 = var4.next();
            var3.append(var1);
            var3.append("\t\t");
            var3.append(var5);
            var3.append("\n");
         }
      }

      return var3.toString();
   }

   public static enum LayerType {
      private static final LayerType[] $VALUES;
      IMAGE,
      NULL,
      PRE_COMP,
      SHAPE,
      SOLID,
      TEXT,
      UNKNOWN;

      static {
         LayerType var6 = new LayerType("PRE_COMP", 0);
         PRE_COMP = var6;
         LayerType var2 = new LayerType("SOLID", 1);
         SOLID = var2;
         LayerType var1 = new LayerType("IMAGE", 2);
         IMAGE = var1;
         LayerType var3 = new LayerType("NULL", 3);
         NULL = var3;
         LayerType var4 = new LayerType("SHAPE", 4);
         SHAPE = var4;
         LayerType var0 = new LayerType("TEXT", 5);
         TEXT = var0;
         LayerType var5 = new LayerType("UNKNOWN", 6);
         UNKNOWN = var5;
         $VALUES = new LayerType[]{var6, var2, var1, var3, var4, var0, var5};
      }
   }

   public static enum MatteType {
      private static final MatteType[] $VALUES;
      ADD,
      INVERT,
      LUMA,
      LUMA_INVERTED,
      NONE,
      UNKNOWN;

      static {
         MatteType var3 = new MatteType("NONE", 0);
         NONE = var3;
         MatteType var4 = new MatteType("ADD", 1);
         ADD = var4;
         MatteType var5 = new MatteType("INVERT", 2);
         INVERT = var5;
         MatteType var1 = new MatteType("LUMA", 3);
         LUMA = var1;
         MatteType var0 = new MatteType("LUMA_INVERTED", 4);
         LUMA_INVERTED = var0;
         MatteType var2 = new MatteType("UNKNOWN", 5);
         UNKNOWN = var2;
         $VALUES = new MatteType[]{var3, var4, var5, var1, var0, var2};
      }
   }
}
