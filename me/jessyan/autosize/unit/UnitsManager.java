package me.jessyan.autosize.unit;

import me.jessyan.autosize.utils.Preconditions;

public class UnitsManager {
   private boolean isSupportDP = true;
   private boolean isSupportSP = true;
   private boolean isSupportScreenSizeDP;
   private float mDesignHeight;
   private float mDesignWidth;
   private Subunits mSupportSubunits;

   public UnitsManager() {
      this.mSupportSubunits = Subunits.NONE;
      this.isSupportScreenSizeDP = false;
   }

   public float getDesignHeight() {
      return this.mDesignHeight;
   }

   public float getDesignWidth() {
      return this.mDesignWidth;
   }

   public Subunits getSupportSubunits() {
      return this.mSupportSubunits;
   }

   public boolean isSupportDP() {
      return this.isSupportDP;
   }

   public boolean isSupportSP() {
      return this.isSupportSP;
   }

   public boolean isSupportScreenSizeDP() {
      return this.isSupportScreenSizeDP;
   }

   public UnitsManager setDesignHeight(float var1) {
      boolean var2;
      if (var1 > 0.0F) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "designHeight must be > 0");
      this.mDesignHeight = var1;
      return this;
   }

   public UnitsManager setDesignSize(float var1, float var2) {
      this.setDesignWidth(var1);
      this.setDesignHeight(var2);
      return this;
   }

   public UnitsManager setDesignWidth(float var1) {
      boolean var2;
      if (var1 > 0.0F) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "designWidth must be > 0");
      this.mDesignWidth = var1;
      return this;
   }

   public UnitsManager setSupportDP(boolean var1) {
      this.isSupportDP = var1;
      return this;
   }

   public UnitsManager setSupportSP(boolean var1) {
      this.isSupportSP = var1;
      return this;
   }

   public UnitsManager setSupportScreenSizeDP(boolean var1) {
      this.isSupportScreenSizeDP = var1;
      return this;
   }

   public UnitsManager setSupportSubunits(Subunits var1) {
      this.mSupportSubunits = (Subunits)Preconditions.checkNotNull(var1, "The supportSubunits can not be null, use Subunits.NONE instead");
      return this;
   }
}
