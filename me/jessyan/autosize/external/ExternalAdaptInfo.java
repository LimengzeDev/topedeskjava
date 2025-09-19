package me.jessyan.autosize.external;

import android.os.Parcel;
import android.os.Parcelable;

public class ExternalAdaptInfo implements Parcelable {
   public static final Parcelable.Creator<ExternalAdaptInfo> CREATOR = new Parcelable.Creator<ExternalAdaptInfo>() {
      public ExternalAdaptInfo createFromParcel(Parcel var1) {
         return new ExternalAdaptInfo(var1);
      }

      public ExternalAdaptInfo[] newArray(int var1) {
         return new ExternalAdaptInfo[var1];
      }
   };
   private boolean isBaseOnWidth;
   private float sizeInDp;

   protected ExternalAdaptInfo(Parcel var1) {
      boolean var2;
      if (var1.readByte() != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.isBaseOnWidth = var2;
      this.sizeInDp = var1.readFloat();
   }

   public ExternalAdaptInfo(boolean var1) {
      this.isBaseOnWidth = var1;
   }

   public ExternalAdaptInfo(boolean var1, float var2) {
      this.isBaseOnWidth = var1;
      this.sizeInDp = var2;
   }

   public int describeContents() {
      return 0;
   }

   public float getSizeInDp() {
      return this.sizeInDp;
   }

   public boolean isBaseOnWidth() {
      return this.isBaseOnWidth;
   }

   public void setBaseOnWidth(boolean var1) {
      this.isBaseOnWidth = var1;
   }

   public void setSizeInDp(float var1) {
      this.sizeInDp = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ExternalAdaptInfo{isBaseOnWidth=");
      var1.append(this.isBaseOnWidth);
      var1.append(", sizeInDp=");
      var1.append(this.sizeInDp);
      var1.append('}');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeByte(this.isBaseOnWidth);
      var1.writeFloat(this.sizeInDp);
   }
}
