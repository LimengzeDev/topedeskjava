package com.noober.background.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import org.xmlpull.v1.XmlPullParserException;

public class DrawableFactory {
   public static AnimationDrawable getAnimationDrawable(TypedArray var0) throws Exception {
      return (AnimationDrawable)(new AnimationDrawableCreator(var0)).create();
   }

   public static StateListDrawable getButtonDrawable(TypedArray var0, TypedArray var1) throws Exception {
      return (StateListDrawable)(new ButtonDrawableCreator(var0, var1)).create();
   }

   public static GradientDrawable getDrawable(TypedArray var0) throws XmlPullParserException {
      return (new GradientDrawableCreator(var0)).create();
   }

   public static GradientDrawable getDrawable(TypedArray var0, int var1) throws XmlPullParserException {
      return (new GradientDrawableCreator(var0, var1)).create();
   }

   public static StateListDrawable getMultiSelectorDrawable(Context var0, TypedArray var1, TypedArray var2) {
      return (StateListDrawable)(new MultiSelectorDrawableCreator(var0, var1, var2)).create();
   }

   public static ColorStateList getMultiTextColorSelectorColorCreator(Context var0, TypedArray var1) {
      return (new MultiTextColorSelectorColorCreator(var0, var1)).create();
   }

   public static StateListDrawable getPressDrawable(GradientDrawable var0, TypedArray var1, TypedArray var2) throws Exception {
      return (StateListDrawable)(new PressDrawableCreator(var0, var1, var2)).create();
   }

   public static StateListDrawable getSelectorDrawable(TypedArray var0, TypedArray var1) throws Exception {
      return (StateListDrawable)(new SelectorDrawableCreator(var0, var1)).create();
   }

   public static StateListDrawable getSelectorPre21Drawable(TypedArray var0) throws Exception {
      return (new SelectorPre21DrawableCreator(var0)).create();
   }

   public static StateListDrawable getStateGradientDrawable(TypedArray var0) throws Exception {
      return (new GradientStateDrawableCreator(var0)).create();
   }

   public static ColorStateList getTextSelectorColor(TypedArray var0) {
      return (new ColorStateCreator(var0)).create();
   }
}
