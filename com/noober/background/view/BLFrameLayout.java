package com.noober.background.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.noober.background.BackgroundFactory;

public class BLFrameLayout extends FrameLayout {
   public BLFrameLayout(Context var1) {
      super(var1);
   }

   public BLFrameLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init(var1, var2);
   }

   public BLFrameLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init(var1, var2);
   }

   private void init(Context var1, AttributeSet var2) {
      BackgroundFactory.setViewBackground(var1, var2, this);
   }
}
