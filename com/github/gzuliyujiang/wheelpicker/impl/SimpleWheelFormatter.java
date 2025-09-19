package com.github.gzuliyujiang.wheelpicker.impl;

import com.github.gzuliyujiang.wheelview.contract.WheelFormatter;

public class SimpleWheelFormatter implements WheelFormatter {
   public String formatItem(Object var1) {
      return var1.toString();
   }
}
