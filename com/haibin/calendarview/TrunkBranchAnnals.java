package com.haibin.calendarview;

import android.content.Context;
import com.tpln.view.R.array;

public final class TrunkBranchAnnals {
   private static String[] BRANCH_STR;
   private static String[] TRUNK_STR;

   public static int getBranchInt(int var0) {
      var0 %= 12;
      if (var0 == 0) {
         var0 = 11;
      } else {
         --var0;
      }

      return var0;
   }

   public static String getBranchString(int var0) {
      return BRANCH_STR[getBranchInt(var0)];
   }

   public static String getTrunkBranchYear(int var0) {
      return String.format("%s%s", getTrunkString(var0), getBranchString(var0));
   }

   public static int getTrunkInt(int var0) {
      var0 %= 10;
      if (var0 == 0) {
         var0 = 9;
      } else {
         --var0;
      }

      return var0;
   }

   public static String getTrunkString(int var0) {
      return TRUNK_STR[getTrunkInt(var0)];
   }

   public static void init(Context var0) {
      if (TRUNK_STR == null) {
         TRUNK_STR = var0.getResources().getStringArray(array.trunk_string_array);
         BRANCH_STR = var0.getResources().getStringArray(array.branch_string_array);
      }
   }
}
