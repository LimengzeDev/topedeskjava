package com.caverock.androidsvg;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.PictureDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.caverock.androidsvg.R.styleable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class SVGImageView extends ImageView {
   private static Method setLayerTypeMethod;

   public SVGImageView(Context var1) {
      super(var1);

      try {
         setLayerTypeMethod = View.class.getMethod("setLayerType", Integer.TYPE, Paint.class);
      } catch (NoSuchMethodException var2) {
      }

   }

   public SVGImageView(Context var1, AttributeSet var2) {
      super(var1, var2, 0);

      try {
         setLayerTypeMethod = View.class.getMethod("setLayerType", Integer.TYPE, Paint.class);
      } catch (NoSuchMethodException var3) {
      }

      this.init(var2, 0);
   }

   public SVGImageView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);

      try {
         setLayerTypeMethod = View.class.getMethod("setLayerType", Integer.TYPE, Paint.class);
      } catch (NoSuchMethodException var4) {
      }

      this.init(var2, var3);
   }

   private void init(AttributeSet var1, int var2) {
      TypedArray var35 = this.getContext().getTheme().obtainStyledAttributes(var1, styleable.SVGImageView, var2, 0);

      Throwable var10000;
      label271: {
         boolean var10001;
         try {
            var2 = var35.getResourceId(0, -1);
         } catch (Throwable var34) {
            var10000 = var34;
            var10001 = false;
            break label271;
         }

         if (var2 != -1) {
            label256: {
               try {
                  this.setImageResource(var2);
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label256;
               }

               var35.recycle();
               return;
            }
         } else {
            label275: {
               String var4;
               try {
                  var4 = var35.getString(0);
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label275;
               }

               if (var4 != null) {
                  boolean var3;
                  try {
                     var3 = this.internalSetImageURI(Uri.parse(var4), false);
                  } catch (Throwable var32) {
                     var10000 = var32;
                     var10001 = false;
                     break label275;
                  }

                  if (var3) {
                     var35.recycle();
                     return;
                  }

                  try {
                     this.setImageAsset(var4);
                  } catch (Throwable var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label275;
                  }
               }

               var35.recycle();
               return;
            }
         }
      }

      Throwable var36 = var10000;
      var35.recycle();
      throw var36;
   }

   private boolean internalSetImageURI(Uri param1, boolean param2) {
      // $FF: Couldn't be decompiled
   }

   private void setSoftwareLayerType() {
      if (setLayerTypeMethod != null) {
         try {
            Field var2 = View.class.getField("LAYER_TYPE_SOFTWARE");
            View var3 = new View(this.getContext());
            int var1 = var2.getInt(var3);
            setLayerTypeMethod.invoke(this, var1, null);
         } catch (Exception var4) {
            Log.w("SVGImageView", "Unexpected failure calling setLayerType", var4);
         }

      }
   }

   public void setImageAsset(String var1) {
      StringBuilder var2;
      try {
         SVG var3 = SVG.getFromAsset(this.getContext().getAssets(), var1);
         this.setSoftwareLayerType();
         PictureDrawable var7 = new PictureDrawable(var3.renderToPicture());
         this.setImageDrawable(var7);
      } catch (SVGParseException var4) {
         var2 = new StringBuilder("Error loading file ");
         var2.append(var1);
         var2.append(": ");
         var2.append(var4.getMessage());
         Log.e("SVGImageView", var2.toString());
      } catch (FileNotFoundException var5) {
         var2 = new StringBuilder("File not found: ");
         var2.append(var1);
         Log.e("SVGImageView", var2.toString());
      } catch (IOException var6) {
         var2 = new StringBuilder("Unable to load asset file: ");
         var2.append(var1);
         Log.e("SVGImageView", var2.toString(), var6);
      }

   }

   public void setImageResource(int var1) {
      try {
         SVG var3 = SVG.getFromResource(this.getContext(), var1);
         this.setSoftwareLayerType();
         PictureDrawable var2 = new PictureDrawable(var3.renderToPicture());
         this.setImageDrawable(var2);
      } catch (SVGParseException var4) {
         Log.e("SVGImageView", String.format("Error loading resource 0x%x: %s", var1, var4.getMessage()));
      }

   }

   public void setImageURI(Uri var1) {
      this.internalSetImageURI(var1, true);
   }

   public void setSVG(SVG var1) {
      if (var1 != null) {
         this.setSoftwareLayerType();
         this.setImageDrawable(new PictureDrawable(var1.renderToPicture()));
      } else {
         throw new IllegalArgumentException("Null value passed to setSVG()");
      }
   }
}
