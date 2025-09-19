package com.noober.background.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.noober.background.BackgroundFactory;

public class BLRadioButton extends AppCompatRadioButton {
   public BLRadioButton(Context var1) {
      super(var1);
   }

   public BLRadioButton(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init(var1, var2);
   }

   public BLRadioButton(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init(var1, var2);
   }

   private void init(Context var1, AttributeSet var2) {
      BackgroundFactory.setViewBackground(var1, var2, this);
   }
}
