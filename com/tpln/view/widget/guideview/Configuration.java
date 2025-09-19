package com.tpln.view.widget.guideview;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

class Configuration implements Parcelable {
   public static final Parcelable.Creator<Configuration> CREATOR = new Parcelable.Creator<Configuration>() {
      public Configuration createFromParcel(Parcel var1) {
         Configuration var5 = new Configuration();
         var5.mAlpha = var1.readInt();
         var5.mFullingViewId = var1.readInt();
         var5.mTargetViewId = var1.readInt();
         var5.mFullingColorId = var1.readInt();
         var5.mCorner = var1.readInt();
         var5.mPadding = var1.readInt();
         var5.mPaddingLeft = var1.readInt();
         var5.mPaddingTop = var1.readInt();
         var5.mPaddingRight = var1.readInt();
         var5.mPaddingBottom = var1.readInt();
         var5.mGraphStyle = var1.readInt();
         byte var2 = var1.readByte();
         boolean var4 = false;
         boolean var3;
         if (var2 == 1) {
            var3 = true;
         } else {
            var3 = false;
         }

         var5.mAutoDismiss = var3;
         var3 = var4;
         if (var1.readByte() == 1) {
            var3 = true;
         }

         var5.mOverlayTarget = var3;
         return var5;
      }

      public Configuration[] newArray(int var1) {
         return new Configuration[var1];
      }
   };
   int mAlpha = 255;
   boolean mAutoDismiss = true;
   int mCorner = 0;
   int mEnterAnimationId = -1;
   int mExitAnimationId = -1;
   int mFullingColorId = 17170444;
   int mFullingViewId = -1;
   int mGraphStyle = 0;
   boolean mOutsideTouchable = false;
   boolean mOverlayTarget = false;
   int mPadding = 0;
   int mPaddingBottom = 0;
   int mPaddingLeft = 0;
   int mPaddingRight = 0;
   int mPaddingTop = 0;
   boolean mShowCloseButton = false;
   View mTargetView = null;
   int mTargetViewId = -1;

   public int describeContents() {
      return 0;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.mAlpha);
      var1.writeInt(this.mFullingViewId);
      var1.writeInt(this.mTargetViewId);
      var1.writeInt(this.mFullingColorId);
      var1.writeInt(this.mCorner);
      var1.writeInt(this.mPadding);
      var1.writeInt(this.mPaddingLeft);
      var1.writeInt(this.mPaddingTop);
      var1.writeInt(this.mPaddingRight);
      var1.writeInt(this.mPaddingBottom);
      var1.writeInt(this.mGraphStyle);
      var1.writeByte((byte)this.mAutoDismiss);
      var1.writeByte((byte)this.mOverlayTarget);
   }
}
