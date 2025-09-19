package com.github.gzuliyujiang.wheelpicker;

import android.app.Activity;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

public class ConstellationPicker extends OptionPicker {
   public static final List<String> DATA_CN = Arrays.asList("水瓶座", "双鱼座", "白羊座", "金牛座", "双子座", "巨蟹座", "狮子座", "处女座", "天秤座", "天蝎座", "射手座", "摩羯座");
   public static final List<String> DATA_EN = Arrays.asList("Aquarius", "Pisces", "Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo", "Libra", "Scorpio", "Sagittarius", "Capricorn");
   private final boolean includeUnlimited;

   public ConstellationPicker(Activity var1) {
      this(var1, false);
   }

   public ConstellationPicker(Activity var1, boolean var2) {
      super(var1);
      this.includeUnlimited = var2;
   }

   protected List<?> provideData() {
      boolean var1 = Locale.getDefault().getDisplayLanguage().contains("中文");
      LinkedList var2 = new LinkedList();
      if (var1) {
         var2.addAll(DATA_CN);
         if (this.includeUnlimited) {
            var2.addFirst("不限");
         }
      } else {
         var2.addAll(DATA_EN);
         if (this.includeUnlimited) {
            var2.addFirst("Unlimited");
         }
      }

      return var2;
   }
}
