package com.image.crop.widget;

import android.graphics.Bitmap;
import android.graphics.Matrix;

class RotateBitmap {
   private Bitmap bitmap;
   private int rotation;

   public RotateBitmap(Bitmap var1, int var2) {
      this.bitmap = var1;
      this.rotation = var2 % 360;
   }

   public Bitmap getBitmap() {
      return this.bitmap;
   }

   public int getHeight() {
      if (this.bitmap == null) {
         return 0;
      } else {
         return this.isOrientationChanged() ? this.bitmap.getWidth() : this.bitmap.getHeight();
      }
   }

   public Matrix getRotateMatrix() {
      Matrix var3 = new Matrix();
      Bitmap var4 = this.bitmap;
      if (var4 != null && this.rotation != 0) {
         int var1 = var4.getWidth() / 2;
         int var2 = this.bitmap.getHeight() / 2;
         var3.preTranslate((float)(-var1), (float)(-var2));
         var3.postRotate((float)this.rotation);
         var3.postTranslate((float)(this.getWidth() / 2), (float)(this.getHeight() / 2));
      }

      return var3;
   }

   public int getRotation() {
      return this.rotation;
   }

   public int getWidth() {
      if (this.bitmap == null) {
         return 0;
      } else {
         return this.isOrientationChanged() ? this.bitmap.getHeight() : this.bitmap.getWidth();
      }
   }

   public boolean isOrientationChanged() {
      boolean var1;
      if (this.rotation / 90 % 2 != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void recycle() {
      Bitmap var1 = this.bitmap;
      if (var1 != null) {
         var1.recycle();
         this.bitmap = null;
      }

   }

   public void setBitmap(Bitmap var1) {
      this.bitmap = var1;
   }

   public void setRotation(int var1) {
      this.rotation = var1;
   }
}
