package com.google.android.material.internal;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.appcompat.R;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;

public class CheckableImageButton extends AppCompatImageButton implements Checkable {
   private static final int[] DRAWABLE_STATE_CHECKED = new int[]{16842912};
   private boolean checkable;
   private boolean checked;
   private boolean pressable;

   public CheckableImageButton(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public CheckableImageButton(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.imageButtonStyle);
   }

   public CheckableImageButton(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.checkable = true;
      this.pressable = true;
      ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat(this) {
         final CheckableImageButton this$0;

         {
            this.this$0 = var1;
         }

         public void onInitializeAccessibilityEvent(View var1, AccessibilityEvent var2) {
            super.onInitializeAccessibilityEvent(var1, var2);
            var2.setChecked(this.this$0.isChecked());
         }

         public void onInitializeAccessibilityNodeInfo(View var1, AccessibilityNodeInfoCompat var2) {
            super.onInitializeAccessibilityNodeInfo(var1, var2);
            var2.setCheckable(this.this$0.isCheckable());
            var2.setChecked(this.this$0.isChecked());
         }
      });
   }

   public boolean isCheckable() {
      return this.checkable;
   }

   public boolean isChecked() {
      return this.checked;
   }

   public boolean isPressable() {
      return this.pressable;
   }

   public int[] onCreateDrawableState(int var1) {
      if (this.checked) {
         int[] var2 = DRAWABLE_STATE_CHECKED;
         return mergeDrawableStates(super.onCreateDrawableState(var1 + var2.length), var2);
      } else {
         return super.onCreateDrawableState(var1);
      }
   }

   protected void onRestoreInstanceState(Parcelable var1) {
      if (!(var1 instanceof SavedState)) {
         super.onRestoreInstanceState(var1);
      } else {
         SavedState var2 = (SavedState)var1;
         super.onRestoreInstanceState(var2.getSuperState());
         this.setChecked(var2.checked);
      }
   }

   protected Parcelable onSaveInstanceState() {
      SavedState var1 = new SavedState(super.onSaveInstanceState());
      var1.checked = this.checked;
      return var1;
   }

   public void setCheckable(boolean var1) {
      if (this.checkable != var1) {
         this.checkable = var1;
         this.sendAccessibilityEvent(0);
      }

   }

   public void setChecked(boolean var1) {
      if (this.checkable && this.checked != var1) {
         this.checked = var1;
         this.refreshDrawableState();
         this.sendAccessibilityEvent(2048);
      }

   }

   public void setPressable(boolean var1) {
      this.pressable = var1;
   }

   public void setPressed(boolean var1) {
      if (this.pressable) {
         super.setPressed(var1);
      }

   }

   public void toggle() {
      this.setChecked(this.checked ^ true);
   }

   static class SavedState extends AbsSavedState {
      public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() {
         public SavedState createFromParcel(Parcel var1) {
            return new SavedState(var1, (ClassLoader)null);
         }

         public SavedState createFromParcel(Parcel var1, ClassLoader var2) {
            return new SavedState(var1, var2);
         }

         public SavedState[] newArray(int var1) {
            return new SavedState[var1];
         }
      };
      boolean checked;

      public SavedState(Parcel var1, ClassLoader var2) {
         super(var1, var2);
         this.readFromParcel(var1);
      }

      public SavedState(Parcelable var1) {
         super(var1);
      }

      private void readFromParcel(Parcel var1) {
         int var2 = var1.readInt();
         boolean var3 = true;
         if (var2 != 1) {
            var3 = false;
         }

         this.checked = var3;
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeInt(this.checked);
      }
   }
}
