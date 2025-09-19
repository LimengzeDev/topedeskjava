package com.airbnb.lottie.model.content;

import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;

public class Mask {
   private final boolean inverted;
   private final MaskMode maskMode;
   private final AnimatableShapeValue maskPath;
   private final AnimatableIntegerValue opacity;

   public Mask(MaskMode var1, AnimatableShapeValue var2, AnimatableIntegerValue var3, boolean var4) {
      this.maskMode = var1;
      this.maskPath = var2;
      this.opacity = var3;
      this.inverted = var4;
   }

   public MaskMode getMaskMode() {
      return this.maskMode;
   }

   public AnimatableShapeValue getMaskPath() {
      return this.maskPath;
   }

   public AnimatableIntegerValue getOpacity() {
      return this.opacity;
   }

   public boolean isInverted() {
      return this.inverted;
   }

   public static enum MaskMode {
      private static final MaskMode[] $VALUES;
      MASK_MODE_ADD,
      MASK_MODE_INTERSECT,
      MASK_MODE_NONE,
      MASK_MODE_SUBTRACT;

      static {
         MaskMode var3 = new MaskMode("MASK_MODE_ADD", 0);
         MASK_MODE_ADD = var3;
         MaskMode var0 = new MaskMode("MASK_MODE_SUBTRACT", 1);
         MASK_MODE_SUBTRACT = var0;
         MaskMode var2 = new MaskMode("MASK_MODE_INTERSECT", 2);
         MASK_MODE_INTERSECT = var2;
         MaskMode var1 = new MaskMode("MASK_MODE_NONE", 3);
         MASK_MODE_NONE = var1;
         $VALUES = new MaskMode[]{var3, var0, var2, var1};
      }
   }
}
