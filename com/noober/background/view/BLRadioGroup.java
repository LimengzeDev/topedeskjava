package com.noober.background.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RadioGroup;
import com.noober.background.BackgroundFactory;

public class BLRadioGroup extends RadioGroup {
   public BLRadioGroup(Context var1) {
      super(var1);
   }

   public BLRadioGroup(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init(var1, var2);
   }

   private void init(Context var1, AttributeSet var2) {
      BackgroundFactory.setViewBackground(var1, var2, this);
   }
}
