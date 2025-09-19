package com.github.gzuliyujiang.wheelpicker;

import android.app.Activity;
import com.github.gzuliyujiang.wheelpicker.entity.PhoneCodeEntity;
import java.util.ArrayList;
import java.util.List;

public class PhoneCodePicker extends OptionPicker {
   public PhoneCodePicker(Activity var1) {
      super(var1);
   }

   public PhoneCodePicker(Activity var1, int var2) {
      super(var1, var2);
   }

   protected List<?> provideData() {
      ArrayList var1 = new ArrayList();
      var1.add(new PhoneCodeEntity("大陆+86", "+86"));
      var1.add(new PhoneCodeEntity("香港+852", "+852"));
      var1.add(new PhoneCodeEntity("澳门+853", "+853"));
      var1.add(new PhoneCodeEntity("台湾+886", "+886"));
      return var1;
   }
}
