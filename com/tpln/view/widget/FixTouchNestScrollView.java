package com.tpln.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;

public class FixTouchNestScrollView extends NestedScrollView {
   public FixTouchNestScrollView(Context var1) {
      super(var1);
   }

   public FixTouchNestScrollView(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public FixTouchNestScrollView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public boolean onTouchEvent(MotionEvent var1) {
      try {
         boolean var2 = super.onTouchEvent(var1);
         return var2;
      } catch (IllegalArgumentException var3) {
         var3.printStackTrace();
         return false;
      }
   }
}
