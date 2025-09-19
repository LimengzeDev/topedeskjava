package com.google.android.material.resources;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Build.VERSION;
import android.text.TextPaint;
import android.util.Log;
import androidx.core.content.res.ResourcesCompat;
import com.google.android.material.R;

public class TextAppearance {
   private static final String TAG = "TextAppearance";
   private static final int TYPEFACE_MONOSPACE = 3;
   private static final int TYPEFACE_SANS = 1;
   private static final int TYPEFACE_SERIF = 2;
   private Typeface font;
   public final String fontFamily;
   private final int fontFamilyResourceId;
   private boolean fontResolved = false;
   public final boolean hasLetterSpacing;
   public final float letterSpacing;
   public final ColorStateList shadowColor;
   public final float shadowDx;
   public final float shadowDy;
   public final float shadowRadius;
   public final boolean textAllCaps;
   public final ColorStateList textColor;
   public final ColorStateList textColorHint;
   public final ColorStateList textColorLink;
   public float textSize;
   public final int textStyle;
   public final int typeface;

   public TextAppearance(Context var1, int var2) {
      TypedArray var4 = var1.obtainStyledAttributes(var2, R.styleable.TextAppearance);
      this.textSize = var4.getDimension(R.styleable.TextAppearance_android_textSize, 0.0F);
      this.textColor = MaterialResources.getColorStateList(var1, var4, R.styleable.TextAppearance_android_textColor);
      this.textColorHint = MaterialResources.getColorStateList(var1, var4, R.styleable.TextAppearance_android_textColorHint);
      this.textColorLink = MaterialResources.getColorStateList(var1, var4, R.styleable.TextAppearance_android_textColorLink);
      this.textStyle = var4.getInt(R.styleable.TextAppearance_android_textStyle, 0);
      this.typeface = var4.getInt(R.styleable.TextAppearance_android_typeface, 1);
      int var3 = MaterialResources.getIndexWithValue(var4, R.styleable.TextAppearance_fontFamily, R.styleable.TextAppearance_android_fontFamily);
      this.fontFamilyResourceId = var4.getResourceId(var3, 0);
      this.fontFamily = var4.getString(var3);
      this.textAllCaps = var4.getBoolean(R.styleable.TextAppearance_textAllCaps, false);
      this.shadowColor = MaterialResources.getColorStateList(var1, var4, R.styleable.TextAppearance_android_shadowColor);
      this.shadowDx = var4.getFloat(R.styleable.TextAppearance_android_shadowDx, 0.0F);
      this.shadowDy = var4.getFloat(R.styleable.TextAppearance_android_shadowDy, 0.0F);
      this.shadowRadius = var4.getFloat(R.styleable.TextAppearance_android_shadowRadius, 0.0F);
      var4.recycle();
      if (VERSION.SDK_INT >= 21) {
         TypedArray var5 = var1.obtainStyledAttributes(var2, R.styleable.MaterialTextAppearance);
         this.hasLetterSpacing = var5.hasValue(R.styleable.MaterialTextAppearance_android_letterSpacing);
         this.letterSpacing = var5.getFloat(R.styleable.MaterialTextAppearance_android_letterSpacing, 0.0F);
         var5.recycle();
      } else {
         this.hasLetterSpacing = false;
         this.letterSpacing = 0.0F;
      }

   }

   private void createFallbackFont() {
      if (this.font == null) {
         String var2 = this.fontFamily;
         if (var2 != null) {
            this.font = Typeface.create(var2, this.textStyle);
         }
      }

      if (this.font == null) {
         int var1 = this.typeface;
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  this.font = Typeface.DEFAULT;
               } else {
                  this.font = Typeface.MONOSPACE;
               }
            } else {
               this.font = Typeface.SERIF;
            }
         } else {
            this.font = Typeface.SANS_SERIF;
         }

         this.font = Typeface.create(this.font, this.textStyle);
      }

   }

   private boolean shouldLoadFontSynchronously(Context var1) {
      return TextAppearanceConfig.shouldLoadFontSynchronously();
   }

   public Typeface getFallbackFont() {
      this.createFallbackFont();
      return this.font;
   }

   public Typeface getFont(Context var1) {
      if (this.fontResolved) {
         return this.font;
      } else {
         if (!var1.isRestricted()) {
            label33: {
               Exception var10000;
               label39: {
                  boolean var10001;
                  Typeface var7;
                  try {
                     var7 = ResourcesCompat.getFont(var1, this.fontFamilyResourceId);
                     this.font = var7;
                  } catch (Resources.NotFoundException | UnsupportedOperationException var5) {
                     var10001 = false;
                     break label33;
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label39;
                  }

                  if (var7 == null) {
                     break label33;
                  }

                  try {
                     this.font = Typeface.create(var7, this.textStyle);
                     break label33;
                  } catch (Resources.NotFoundException | UnsupportedOperationException var3) {
                     var10001 = false;
                     break label33;
                  } catch (Exception var4) {
                     var10000 = var4;
                     var10001 = false;
                  }
               }

               Exception var8 = var10000;
               StringBuilder var2 = new StringBuilder();
               var2.append("Error loading font ");
               var2.append(this.fontFamily);
               Log.d("TextAppearance", var2.toString(), var8);
            }
         }

         this.createFallbackFont();
         this.fontResolved = true;
         return this.font;
      }
   }

   public void getFontAsync(Context var1, TextPaint var2, TextAppearanceFontCallback var3) {
      this.updateTextPaintMeasureState(var2, this.getFallbackFont());
      this.getFontAsync(var1, new TextAppearanceFontCallback(this, var2, var3) {
         final TextAppearance this$0;
         final TextAppearanceFontCallback val$callback;
         final TextPaint val$textPaint;

         {
            this.this$0 = var1;
            this.val$textPaint = var2;
            this.val$callback = var3;
         }

         public void onFontRetrievalFailed(int var1) {
            this.val$callback.onFontRetrievalFailed(var1);
         }

         public void onFontRetrieved(Typeface var1, boolean var2) {
            this.this$0.updateTextPaintMeasureState(this.val$textPaint, var1);
            this.val$callback.onFontRetrieved(var1, var2);
         }
      });
   }

   public void getFontAsync(Context var1, TextAppearanceFontCallback var2) {
      if (this.shouldLoadFontSynchronously(var1)) {
         this.getFont(var1);
      } else {
         this.createFallbackFont();
      }

      int var3 = this.fontFamilyResourceId;
      if (var3 == 0) {
         this.fontResolved = true;
      }

      if (this.fontResolved) {
         var2.onFontRetrieved(this.font, true);
      } else {
         try {
            ResourcesCompat.FontCallback var7 = new ResourcesCompat.FontCallback(this, var2) {
               final TextAppearance this$0;
               final TextAppearanceFontCallback val$callback;

               {
                  this.this$0 = var1;
                  this.val$callback = var2;
               }

               public void onFontRetrievalFailed(int var1) {
                  this.this$0.fontResolved = true;
                  this.val$callback.onFontRetrievalFailed(var1);
               }

               public void onFontRetrieved(Typeface var1) {
                  TextAppearance var2 = this.this$0;
                  var2.font = Typeface.create(var1, var2.textStyle);
                  this.this$0.fontResolved = true;
                  this.val$callback.onFontRetrieved(this.this$0.font, false);
               }
            };
            ResourcesCompat.getFont(var1, var3, var7, (Handler)null);
         } catch (Resources.NotFoundException var5) {
            this.fontResolved = true;
            var2.onFontRetrievalFailed(1);
         } catch (Exception var6) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Error loading font ");
            var4.append(this.fontFamily);
            Log.d("TextAppearance", var4.toString(), var6);
            this.fontResolved = true;
            var2.onFontRetrievalFailed(-3);
         }

      }
   }

   public void updateDrawState(Context var1, TextPaint var2, TextAppearanceFontCallback var3) {
      this.updateMeasureState(var1, var2, var3);
      ColorStateList var8 = this.textColor;
      int var7;
      if (var8 != null) {
         var7 = var8.getColorForState(var2.drawableState, this.textColor.getDefaultColor());
      } else {
         var7 = -16777216;
      }

      var2.setColor(var7);
      float var5 = this.shadowRadius;
      float var4 = this.shadowDx;
      float var6 = this.shadowDy;
      var8 = this.shadowColor;
      if (var8 != null) {
         var7 = var8.getColorForState(var2.drawableState, this.shadowColor.getDefaultColor());
      } else {
         var7 = 0;
      }

      var2.setShadowLayer(var5, var4, var6, var7);
   }

   public void updateMeasureState(Context var1, TextPaint var2, TextAppearanceFontCallback var3) {
      if (this.shouldLoadFontSynchronously(var1)) {
         this.updateTextPaintMeasureState(var2, this.getFont(var1));
      } else {
         this.getFontAsync(var1, var2, var3);
      }

   }

   public void updateTextPaintMeasureState(TextPaint var1, Typeface var2) {
      var1.setTypeface(var2);
      int var4 = this.textStyle;
      var4 &= ~var2.getStyle();
      boolean var5;
      if ((var4 & 1) != 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      var1.setFakeBoldText(var5);
      float var3;
      if ((var4 & 2) != 0) {
         var3 = -0.25F;
      } else {
         var3 = 0.0F;
      }

      var1.setTextSkewX(var3);
      var1.setTextSize(this.textSize);
      if (VERSION.SDK_INT >= 21 && this.hasLetterSpacing) {
         var1.setLetterSpacing(this.letterSpacing);
      }

   }
}
