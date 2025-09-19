package com.airbnb.lottie;

import java.util.HashMap;
import java.util.Map;

public class TextDelegate {
   private final LottieAnimationView animationView;
   private boolean cacheText = true;
   private final LottieDrawable drawable;
   private final Map<String, String> stringMap = new HashMap();

   TextDelegate() {
      this.animationView = null;
      this.drawable = null;
   }

   public TextDelegate(LottieAnimationView var1) {
      this.animationView = var1;
      this.drawable = null;
   }

   public TextDelegate(LottieDrawable var1) {
      this.drawable = var1;
      this.animationView = null;
   }

   private void invalidate() {
      LottieAnimationView var1 = this.animationView;
      if (var1 != null) {
         var1.invalidate();
      }

      LottieDrawable var2 = this.drawable;
      if (var2 != null) {
         var2.invalidateSelf();
      }

   }

   public String getText(String var1) {
      return var1;
   }

   public String getText(String var1, String var2) {
      return this.getText(var2);
   }

   public final String getTextInternal(String var1, String var2) {
      if (this.cacheText && this.stringMap.containsKey(var2)) {
         return (String)this.stringMap.get(var2);
      } else {
         var1 = this.getText(var1, var2);
         if (this.cacheText) {
            this.stringMap.put(var2, var1);
         }

         return var1;
      }
   }

   public void invalidateAllText() {
      this.stringMap.clear();
      this.invalidate();
   }

   public void invalidateText(String var1) {
      this.stringMap.remove(var1);
      this.invalidate();
   }

   public void setCacheText(boolean var1) {
      this.cacheText = var1;
   }

   public void setText(String var1, String var2) {
      this.stringMap.put(var1, var2);
      this.invalidate();
   }
}
