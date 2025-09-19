package com.github.gzuliyujiang.wheelpicker;

import android.app.Activity;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

public class SexPicker extends OptionPicker {
   public static final List<String> DATA_CN = Arrays.asList("男", "女");
   public static final List<String> DATA_EN = Arrays.asList("Male", "Female");
   private final boolean includeSecrecy;

   public SexPicker(Activity var1) {
      this(var1, false);
   }

   public SexPicker(Activity var1, boolean var2) {
      super(var1);
      this.includeSecrecy = var2;
   }

   protected List<?> provideData() {
      boolean var1 = Locale.getDefault().getDisplayLanguage().contains("中文");
      LinkedList var2 = new LinkedList();
      if (var1) {
         var2.addAll(DATA_CN);
         if (this.includeSecrecy) {
            var2.addFirst("保密");
         }
      } else {
         var2.addAll(DATA_EN);
         if (this.includeSecrecy) {
            var2.addFirst("Unlimited");
         }
      }

      return var2;
   }
}
