package com.bigkoo.pickerview.utils;

import com.tpln.core.utils.multilanguage.LanguageType;
import com.tpln.core.utils.multilanguage.LanguageUtilKt;
import java.util.ArrayList;

public class EnglishData {
   private static String getEnglishMonthData(int var0) {
      if (var0 == 1) {
         return "Jan";
      } else if (var0 == 2) {
         return "Feb";
      } else if (var0 == 3) {
         return "Mar";
      } else if (var0 == 4) {
         return "Apr";
      } else if (var0 == 5) {
         return "May";
      } else if (var0 == 6) {
         return "Jun";
      } else if (var0 == 7) {
         return "Jul";
      } else if (var0 == 8) {
         return "Aug";
      } else if (var0 == 9) {
         return "Sep";
      } else if (var0 == 10) {
         return "Oct";
      } else if (var0 == 11) {
         return "Nov";
      } else {
         return var0 == 12 ? "Dec" : "";
      }
   }

   public static ArrayList<String> getLunarMonth(int var0) {
      ArrayList var5 = new ArrayList();
      int var4 = LanguageUtilKt.getCurrentLanguageType();
      int var3 = LanguageType.TH.getValue();
      int var1 = 1;
      byte var2 = 1;
      if (var4 == var3) {
         for(var1 = var2; var1 <= var0; ++var1) {
            var5.add(getTHMonthData(var1));
         }
      } else {
         while(var1 <= var0) {
            var5.add(getEnglishMonthData(var1));
            ++var1;
         }
      }

      return var5;
   }

   private static String getTHMonthData(int var0) {
      if (var0 == 1) {
         return "มกราคม";
      } else if (var0 == 2) {
         return "กุมภาพันธ์";
      } else if (var0 == 3) {
         return "มีนาคม";
      } else if (var0 == 4) {
         return "เมษายน";
      } else if (var0 == 5) {
         return "พฤษภาคม";
      } else if (var0 == 6) {
         return "มิถุนายน";
      } else if (var0 == 7) {
         return "กรกฎาคม";
      } else if (var0 == 8) {
         return "สิงหาคม";
      } else if (var0 == 9) {
         return "กันยายน";
      } else if (var0 == 10) {
         return "ตุลาคม";
      } else if (var0 == 11) {
         return "พฤศจิกายน";
      } else {
         return var0 == 12 ? "ธันวาคม" : "";
      }
   }
}
