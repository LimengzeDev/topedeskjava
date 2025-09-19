package com.caverock.androidsvg;

import android.graphics.Bitmap;
import android.graphics.Typeface;

public abstract class SVGExternalFileResolver {
   public boolean isFormatSupported(String var1) {
      return false;
   }

   public Typeface resolveFont(String var1, int var2, String var3) {
      return null;
   }

   public Bitmap resolveImage(String var1) {
      return null;
   }
}
