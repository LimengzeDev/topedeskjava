package com.github.gzuliyujiang.wheelview.widget;

import android.content.Context;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.List;

public class NumberWheelView extends WheelView {
   public NumberWheelView(Context var1) {
      super(var1);
   }

   public NumberWheelView(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public NumberWheelView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   protected List<?> generatePreviewData() {
      ArrayList var2 = new ArrayList();

      for(int var1 = 1; var1 <= 10; ++var1) {
         var2.add(var1);
      }

      return var2;
   }

   @Deprecated
   public void setData(List<?> var1) {
      throw new UnsupportedOperationException("Use setRange instead");
   }

   public void setRange(float var1, float var2, float var3) {
      float var4 = Math.min(var1, var2);
      var2 = Math.max(var1, var2);
      ArrayList var5 = new ArrayList((int)((var2 - var4) / var3));

      for(var1 = var4; var1 <= var2; var1 += var3) {
         var5.add(var1);
      }

      super.setData(var5);
   }

   public void setRange(int var1, int var2, int var3) {
      int var4 = Math.min(var1, var2);
      var2 = Math.max(var1, var2);
      ArrayList var5 = new ArrayList((var2 - var4) / var3);

      for(var1 = var4; var1 <= var2; var1 += var3) {
         var5.add(var1);
      }

      super.setData(var5);
   }
}
