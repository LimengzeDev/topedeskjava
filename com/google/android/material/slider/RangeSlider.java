package com.google.android.material.slider;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import java.util.ArrayList;
import java.util.List;

public class RangeSlider extends BaseSlider<RangeSlider, OnChangeListener, OnSliderTouchListener> {
   private float minSeparation;
   private int separationUnit;

   public RangeSlider(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public RangeSlider(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.sliderStyle);
   }

   public RangeSlider(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      TypedArray var4 = ThemeEnforcement.obtainStyledAttributes(var1, var2, R.styleable.RangeSlider, var3, DEF_STYLE_RES);
      if (var4.hasValue(R.styleable.RangeSlider_values)) {
         var3 = var4.getResourceId(R.styleable.RangeSlider_values, 0);
         this.setValues(convertToFloat(var4.getResources().obtainTypedArray(var3)));
      }

      this.minSeparation = var4.getDimension(R.styleable.RangeSlider_minSeparation, 0.0F);
      var4.recycle();
   }

   private static List<Float> convertToFloat(TypedArray var0) {
      ArrayList var2 = new ArrayList();

      for(int var1 = 0; var1 < var0.length(); ++var1) {
         var2.add(var0.getFloat(var1, -1.0F));
      }

      return var2;
   }

   public float getMinSeparation() {
      return this.minSeparation;
   }

   public List<Float> getValues() {
      return super.getValues();
   }

   protected void onRestoreInstanceState(Parcelable var1) {
      RangeSliderState var3 = (RangeSliderState)var1;
      super.onRestoreInstanceState(var3.getSuperState());
      this.minSeparation = var3.minSeparation;
      int var2 = var3.separationUnit;
      this.separationUnit = var2;
      this.setSeparationUnit(var2);
   }

   public Parcelable onSaveInstanceState() {
      RangeSliderState var1 = new RangeSliderState(super.onSaveInstanceState());
      var1.minSeparation = this.minSeparation;
      var1.separationUnit = this.separationUnit;
      return var1;
   }

   public void setMinSeparation(float var1) {
      this.minSeparation = var1;
      this.separationUnit = 0;
      this.setSeparationUnit(0);
   }

   public void setMinSeparationValue(float var1) {
      this.minSeparation = var1;
      this.separationUnit = 1;
      this.setSeparationUnit(1);
   }

   public void setValues(List<Float> var1) {
      super.setValues(var1);
   }

   public void setValues(Float... var1) {
      super.setValues(var1);
   }

   public interface OnChangeListener extends BaseOnChangeListener<RangeSlider> {
   }

   public interface OnSliderTouchListener extends BaseOnSliderTouchListener<RangeSlider> {
   }

   static class RangeSliderState extends AbsSavedState {
      public static final Parcelable.Creator<RangeSliderState> CREATOR = new Parcelable.Creator<RangeSliderState>() {
         public RangeSliderState createFromParcel(Parcel var1) {
            return new RangeSliderState(var1);
         }

         public RangeSliderState[] newArray(int var1) {
            return new RangeSliderState[var1];
         }
      };
      private float minSeparation;
      private int separationUnit;

      private RangeSliderState(Parcel var1) {
         super(var1.readParcelable(RangeSliderState.class.getClassLoader()));
         this.minSeparation = var1.readFloat();
         this.separationUnit = var1.readInt();
      }

      // $FF: synthetic method
      RangeSliderState(Parcel var1, Object var2) {
         this(var1);
      }

      RangeSliderState(Parcelable var1) {
         super(var1);
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeFloat(this.minSeparation);
         var1.writeInt(this.separationUnit);
      }
   }
}
