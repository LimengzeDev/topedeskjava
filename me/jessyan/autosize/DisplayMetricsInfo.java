package me.jessyan.autosize;

import android.os.Parcel;
import android.os.Parcelable;

public class DisplayMetricsInfo implements Parcelable {
   public static final Parcelable.Creator<DisplayMetricsInfo> CREATOR = new Parcelable.Creator<DisplayMetricsInfo>() {
      public DisplayMetricsInfo createFromParcel(Parcel var1) {
         return new DisplayMetricsInfo(var1);
      }

      public DisplayMetricsInfo[] newArray(int var1) {
         return new DisplayMetricsInfo[var1];
      }
   };
   private float density;
   private int densityDpi;
   private float scaledDensity;
   private int screenHeightDp;
   private int screenWidthDp;
   private float xdpi;

   public DisplayMetricsInfo(float var1, int var2, float var3, float var4) {
      this.density = var1;
      this.densityDpi = var2;
      this.scaledDensity = var3;
      this.xdpi = var4;
   }

   public DisplayMetricsInfo(float var1, int var2, float var3, float var4, int var5, int var6) {
      this.density = var1;
      this.densityDpi = var2;
      this.scaledDensity = var3;
      this.xdpi = var4;
      this.screenWidthDp = var5;
      this.screenHeightDp = var6;
   }

   protected DisplayMetricsInfo(Parcel var1) {
      this.density = var1.readFloat();
      this.densityDpi = var1.readInt();
      this.scaledDensity = var1.readFloat();
      this.xdpi = var1.readFloat();
      this.screenWidthDp = var1.readInt();
      this.screenHeightDp = var1.readInt();
   }

   public int describeContents() {
      return 0;
   }

   public float getDensity() {
      return this.density;
   }

   public int getDensityDpi() {
      return this.densityDpi;
   }

   public float getScaledDensity() {
      return this.scaledDensity;
   }

   public int getScreenHeightDp() {
      return this.screenHeightDp;
   }

   public int getScreenWidthDp() {
      return this.screenWidthDp;
   }

   public float getXdpi() {
      return this.xdpi;
   }

   public void setDensity(float var1) {
      this.density = var1;
   }

   public void setDensityDpi(int var1) {
      this.densityDpi = var1;
   }

   public void setScaledDensity(float var1) {
      this.scaledDensity = var1;
   }

   public void setScreenHeightDp(int var1) {
      this.screenHeightDp = var1;
   }

   public void setScreenWidthDp(int var1) {
      this.screenWidthDp = var1;
   }

   public void setXdpi(float var1) {
      this.xdpi = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DisplayMetricsInfo{density=");
      var1.append(this.density);
      var1.append(", densityDpi=");
      var1.append(this.densityDpi);
      var1.append(", scaledDensity=");
      var1.append(this.scaledDensity);
      var1.append(", xdpi=");
      var1.append(this.xdpi);
      var1.append(", screenWidthDp=");
      var1.append(this.screenWidthDp);
      var1.append(", screenHeightDp=");
      var1.append(this.screenHeightDp);
      var1.append('}');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeFloat(this.density);
      var1.writeInt(this.densityDpi);
      var1.writeFloat(this.scaledDensity);
      var1.writeFloat(this.xdpi);
      var1.writeInt(this.screenWidthDp);
      var1.writeInt(this.screenHeightDp);
   }
}
