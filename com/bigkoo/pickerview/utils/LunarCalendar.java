package com.bigkoo.pickerview.utils;

import android.util.Log;
import java.util.Date;
import java.util.GregorianCalendar;

public class LunarCalendar {
   private static final int[] DAYS_BEFORE_MONTH = new int[]{0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334, 365};
   private static final int[] LUNAR_INFO = new int[]{8697535, 306771, 677704, 5580477, 861776, 890180, 4631225, 354893, 634178, 2404022, 306762, 6966718, 675154, 861510, 6116026, 742478, 879171, 2714935, 613195, 7642049, 300884, 674632, 5973436, 435536, 447557, 4905656, 177741, 612162, 2398135, 300874, 6703934, 870993, 959814, 5690554, 372046, 177732, 3749688, 601675, 8165055, 824659, 870984, 7185723, 742735, 354885, 4894137, 154957, 601410, 2921910, 693578, 8080061, 445009, 742726, 5593787, 318030, 678723, 3484600, 338764, 9082175, 955730, 436808, 7001404, 701775, 308805, 4871993, 677709, 337474, 4100917, 890185, 7711422, 354897, 617798, 5549755, 306511, 675139, 5056183, 861515, 9261759, 742482, 748103, 6909244, 613200, 301893, 4869049, 674637, 11216322, 435540, 447561, 7002685, 702033, 612166, 5543867, 300879, 412484, 3581239, 959818, 8827583, 371795, 702023, 5846716, 601680, 824901, 5065400, 870988, 894273, 2468534, 354889, 8039869, 154962, 601415, 6067642, 693582, 739907, 4937015, 709962, 9788095, 309843, 678728, 6630332, 338768, 693061, 4672185, 436812, 709953, 2415286, 308810, 6969149, 675409, 861766, 6198074, 873293, 371267, 3585335, 617803, 11841215, 306515, 675144, 7153084, 861519, 873028, 6138424, 744012, 355649, 2403766, 301898, 8014782, 674641, 697670, 5984954, 447054, 711234, 3496759, 603979, 8689601, 300883, 412488, 6726972, 959823, 436804, 4896312, 699980, 601666, 3970869, 824905, 8211133, 870993, 894277, 5614266, 354894, 683331, 4533943, 339275, 9082303, 693587, 739911, 7034171, 709967, 350789, 4873528, 678732, 338754, 3838902, 430921, 7809469, 436817, 709958, 5561018, 308814, 677699, 4532024, 861770, 9343806, 873042, 895559, 6731067, 355663, 306757, 4869817, 675148, 857409, 2986677};
   public static final int MAX_YEAR = 2099;
   public static final int MIN_YEAR = 1900;
   private static int[] lunar_month_days = new int[]{1887, 5780, 5802, 19157, 2742, 50359, 1198, 2646, 46378, 7466, 3412, 30122, 5482, 67949, 2396, 5294, 43597, 6732, 6954, 36181, 2772, 4954, 18781, 2396, 54427, 5274, 6730, 47781, 5800, 6868, 21210, 4790, 59703, 2350, 5270, 46667, 3402, 3496, 38325, 1388, 4782, 18735, 2350, 52374, 6804, 7498, 44457, 2906, 1388, 29294, 4700, 63789, 6442, 6804, 56138, 5802, 2772, 38235, 1210, 4698, 22827, 5418, 63125, 3476, 5802, 43701, 2484, 5302, 27223, 2646, 70954, 7466, 3412, 54698, 5482, 2412, 38062, 5294, 2636, 32038, 6954, 60245, 2772, 4826, 43357, 2394, 5274, 39501, 6730, 72357, 5800, 5844, 53978, 4790, 2358, 38039, 5270, 87627, 3402, 3496, 54708, 5484, 4782, 43311, 2350, 3222, 27978, 7498, 68965, 2904, 5484, 45677, 4700, 6444, 39573, 6804, 6986, 19285, 2772, 62811, 1210, 4698, 47403, 5418, 5780, 38570, 5546, 76469, 2420, 5302, 51799, 2646, 5414, 36501, 3412, 5546, 18869, 2412, 54446, 5276, 6732, 48422, 6822, 2900, 28010, 4826, 92509, 2394, 5274, 55883, 6730, 6820, 47956, 5812, 2778, 18779, 2358, 62615, 5270, 5450, 46757, 3492, 5556, 27318, 4718, 67887, 2350, 3222, 52554, 7498, 3428, 38252, 5468, 4700, 31022, 6444, 64149, 6804, 6986, 43861, 2772, 5338, 35421, 2650, 70955, 5418, 5780, 54954, 5546, 2740, 38074, 5302, 2646, 29991, 3366, 61011, 3412, 5546, 43445, 2412, 5294, 35406, 6732, 72998, 6820, 6996, 52586, 2778, 2396, 38045, 5274, 6698, 23333, 6820, 64338, 5812, 2746, 43355, 2358, 5270, 39499, 5450, 79525, 3492, 5548};
   private static int[] solar_1_1 = new int[]{1887, 966732, 967231, 967733, 968265, 968766, 969297, 969798, 970298, 970829, 971330, 971830, 972362, 972863, 973395, 973896, 974397, 974928, 975428, 975929, 976461, 976962, 977462, 977994, 978494, 979026, 979526, 980026, 980558, 981059, 981559, 982091, 982593, 983124, 983624, 984124, 984656, 985157, 985656, 986189, 986690, 987191, 987722, 988222, 988753, 989254, 989754, 990286, 990788, 991288, 991819, 992319, 992851, 993352, 993851, 994383, 994885, 995385, 995917, 996418, 996918, 997450, 997949, 998481, 998982, 999483, 1000014, 1000515, 1001016, 1001548, 1002047, 1002578, 1003080, 1003580, 1004111, 1004613, 1005113, 1005645, 1006146, 1006645, 1007177, 1007678, 1008209, 1008710, 1009211, 1009743, 1010243, 1010743, 1011275, 1011775, 1012306, 1012807, 1013308, 1013840, 1014341, 1014841, 1015373, 1015874, 1016404, 1016905, 1017405, 1017937, 1018438, 1018939, 1019471, 1019972, 1020471, 1021002, 1021503, 1022035, 1022535, 1023036, 1023568, 1024069, 1024568, 1025100, 1025601, 1026102, 1026633, 1027133, 1027666, 1028167, 1028666, 1029198, 1029699, 1030199, 1030730, 1031231, 1031763, 1032264, 1032764, 1033296, 1033797, 1034297, 1034828, 1035329, 1035830, 1036362, 1036861, 1037393, 1037894, 1038394, 1038925, 1039427, 1039927, 1040459, 1040959, 1041491, 1041992, 1042492, 1043023, 1043524, 1044024, 1044556, 1045057, 1045558, 1046090, 1046590, 1047121, 1047622, 1048122, 1048654, 1049154, 1049655, 1050187, 1050689, 1051219, 1051720, 1052220, 1052751, 1053252, 1053752, 1054284, 1054786, 1055285, 1055817, 1056317, 1056849, 1057349, 1057850, 1058382, 1058883, 1059383, 1059915, 1060415, 1060947, 1061447, 1061947, 1062479, 1062981, 1063480, 1064012, 1064514, 1065014, 1065545, 1066045, 1066577, 1067078, 1067578, 1068110, 1068611, 1069112, 1069642, 1070142, 1070674, 1071175, 1071675, 1072207, 1072709, 1073209, 1073740, 1074241, 1074741, 1075273, 1075773, 1076305, 1076807, 1077308, 1077839, 1078340, 1078840, 1079372, 1079871, 1080403, 1080904};

   private static int daysInLunarMonth(int var0, int var1) {
      return (LUNAR_INFO[var0 - 1900] & 1048576 >> var1) == 0 ? 29 : 30;
   }

   private static int daysInLunarYear(int var0) {
      int var1;
      if (leapMonth(var0) != 0) {
         var1 = 377;
      } else {
         var1 = 348;
      }

      int var3 = LUNAR_INFO[var0 - 1900];
      var0 = 524288;

      int var2;
      for(var2 = var1; var0 > 7; var2 = var1) {
         var1 = var2;
         if ((var3 & 1048448 & var0) != 0) {
            var1 = var2 + 1;
         }

         var0 >>= 1;
      }

      return var2;
   }

   public static final int daysInMonth(int var0, int var1) {
      return daysInMonth(var0, var1, false);
   }

   public static final int daysInMonth(int var0, int var1, boolean var2) {
      int var4 = leapMonth(var0);
      byte var3;
      if (var4 != 0 && var1 > var4) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      if (!var2) {
         return daysInLunarMonth(var0, var1 + var3);
      } else {
         return var4 != 0 && var4 == var1 ? daysInLunarMonth(var0, var1 + 1) : 0;
      }
   }

   private static int getBitInt(int var0, int var1, int var2) {
      return (var0 & (1 << var1) - 1 << var2) >> var2;
   }

   public static int leapMonth(int var0) {
      return (LUNAR_INFO[var0 - 1900] & 15728640) >> 20;
   }

   public static final int[] lunarToSolar(int var0, int var1, int var2, boolean var3) {
      if (var0 >= 1900 && var0 <= 2099 && var1 >= 1 && var1 <= 12 && var2 >= 1 && var2 <= 30) {
         int[] var8 = LUNAR_INFO;
         int var6 = var0 - 1900;
         int var5 = (var8[var6] & 31) - 1;
         int var4 = var5;
         if ((var8[var6] & 96) >> 5 == 2) {
            var4 = var5 + 31;
         }

         for(var5 = 1; var5 < var1; ++var5) {
            if ((524288 >> var5 - 1 & LUNAR_INFO[var6]) == 0) {
               var4 += 29;
            } else {
               var4 += 30;
            }
         }

         var4 += var2;
         var8 = LUNAR_INFO;
         var5 = (var8[var6] & 15728640) >> 20;
         var2 = var4;
         if (var5 != 0) {
            label97: {
               if (var1 <= var5) {
                  var2 = var4;
                  if (var1 != var5) {
                     break label97;
                  }

                  var2 = var4;
                  if (!var3) {
                     break label97;
                  }
               }

               if ((524288 >> var1 - 1 & var8[var6]) == 0) {
                  var2 = var4 + 29;
               } else {
                  var2 = var4 + 30;
               }
            }
         }

         label90: {
            if (var2 <= 366) {
               var1 = var2;
               var4 = var0;
               if (var0 % 4 == 0) {
                  break label90;
               }

               var1 = var2;
               var4 = var0;
               if (var2 <= 365) {
                  break label90;
               }
            }

            var4 = var0 + 1;
            if (var4 % 4 == 1) {
               var1 = var2 - 366;
            } else {
               var1 = var2 - 365;
            }
         }

         var8 = new int[3];

         for(var0 = 1; var0 < 13; ++var0) {
            int[] var9 = DAYS_BEFORE_MONTH;
            var5 = var9[var0];
            var6 = var4 % 4;
            var2 = var5;
            if (var6 == 0) {
               var2 = var5;
               if (var0 > 2) {
                  var2 = var5 + 1;
               }
            }

            if (var6 == 0 && var0 == 2 && var2 + 1 == var1) {
               var8[1] = var0;
               var8[2] = var1 - 31;
               break;
            }

            if (var2 >= var1) {
               var8[1] = var0;
               int var7 = var0 - 1;
               var5 = var9[var7];
               var2 = var5;
               if (var6 == 0) {
                  var2 = var5;
                  if (var0 > 2) {
                     var2 = var5 + 1;
                  }
               }

               if (var1 > var2) {
                  var8[2] = var1 - var2;
               } else if (var1 == var2) {
                  if (var6 == 0 && var0 == 2) {
                     var8[2] = var9[var0] - var9[var7] + 1;
                  } else {
                     var8[2] = var9[var0] - var9[var7];
                  }
               } else {
                  var8[2] = var1;
               }
               break;
            }
         }

         var8[0] = var4;
         return var8;
      } else {
         throw new IllegalArgumentException("Illegal lunar date, must be like that:\n\tyear : 1900~2099\n\tmonth : 1~12\n\tday : 1~30");
      }
   }

   private static long solarToInt(int var0, int var1, int var2) {
      var1 = (var1 + 9) % 12;
      var0 -= var1 / 10;
      return (long)(var0 * 365 + var0 / 4 - var0 / 100 + var0 / 400 + (var1 * 306 + 5) / 10 + (var2 - 1));
   }

   public static final int[] solarToLunar(int var0, int var1, int var2) {
      int[] var13 = new int[4];
      int[] var12 = solar_1_1;
      byte var4 = 0;
      int var5 = var0 - var12[0];
      int var3 = var5;
      if (var12[var5] > (var0 << 9 | var1 << 5 | var2)) {
         var3 = var5 - 1;
      }

      int var7 = var12[var3];
      int var6 = getBitInt(var7, 12, 9);
      var5 = getBitInt(var7, 4, 5);
      var7 = getBitInt(var7, 5, 0);
      long var10 = solarToInt(var0, var1, var2);
      long var8 = solarToInt(var6, var5, var7);
      var7 = lunar_month_days[var3];
      var5 = getBitInt(var7, 4, 13);
      var6 = solar_1_1[0];
      var8 = var10 - var8 + 1L;
      var1 = 0;

      for(var0 = 1; var1 < 13; ++var1) {
         byte var15;
         if (getBitInt(var7, 1, 12 - var1) == 1) {
            var15 = 30;
         } else {
            var15 = 29;
         }

         var10 = (long)var15;
         if (var8 <= var10) {
            break;
         }

         ++var0;
         var8 -= var10;
      }

      var2 = (int)var8;
      var13[0] = var3 + var6;
      var13[1] = var0;
      byte var14 = var4;
      if (var5 != 0) {
         var14 = var4;
         if (var0 > var5) {
            var13[1] = var0 - 1;
            var14 = var4;
            if (var0 == var5 + 1) {
               var14 = 1;
            }
         }
      }

      var13[2] = var2;
      var13[3] = var14;
      return var13;
   }

   @Deprecated
   public static final int[] solarToLunarDeprecated(int var0, int var1, int var2) {
      int var4 = 1900;
      byte var9 = 0;
      Date var11 = (new GregorianCalendar(1900, 0, 31)).getTime();
      int var5 = (int)(((new GregorianCalendar(var0, var1 - 1, var2)).getTime().getTime() - var11.getTime()) / 86400000L);

      int var7;
      for(var7 = 0; var4 <= 2099 && var5 > 0; ++var4) {
         var7 = daysInLunarYear(var4);
         var5 -= var7;
      }

      int var3 = var5;
      int var6 = var4;
      if (var5 < 0) {
         var3 = var5 + var7;
         var6 = var4 - 1;
      }

      int var10 = leapMonth(var6);
      var5 = 1;

      for(var7 = 0; var5 <= 13 && var3 > 0; ++var5) {
         var7 = daysInLunarMonth(var6, var5);
         var3 -= var7;
      }

      byte var8 = var9;
      var4 = var5;
      if (var10 != 0) {
         var8 = var9;
         var4 = var5;
         if (var5 > var10) {
            --var5;
            StringBuilder var12 = new StringBuilder();
            var12.append(var0);
            var12.append("-");
            var12.append(var1);
            var12.append("-");
            var12.append(var2);
            var12.append("====>");
            var12.append(var5);
            var12.append("-");
            var12.append(var10);
            Log.i("----------->", var12.toString());
            var8 = var9;
            var4 = var5;
            if (var5 == var10) {
               var8 = 1;
               var4 = var5;
            }
         }
      }

      var1 = var3;
      var0 = var4;
      if (var3 < 0) {
         var1 = var3 + var7;
         var0 = var4 - 1;
      }

      return new int[]{var6, var0, var1 + 1, var8};
   }
}
