package com.tpln.msgpush.utils;

import com.tpln.core.storage.TPSKV;
import com.tpln.sensors.SensorType;
import com.tpln.sensors.SensorUtilsKt;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\tJ\u0010\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000b¨\u0006\u0015"},
   d2 = {"Lcom/tpln/msgpush/utils/MsgPushUtils;", "", "()V", "bindTracks", "", "mode", "", "formatPromiseTime", "createTime", "", "formatSecond", "", "formatTimeMills", "formatTimeMinute", "timesMinute", "formatTimeName", "timestamp", "getPackageNameFromAppId", "appId", "getWeekdayName", "weekday", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MsgPushUtils {
   public static final MsgPushUtils INSTANCE = new MsgPushUtils();

   private MsgPushUtils() {
   }

   // $FF: synthetic method
   public static void bindTracks$default(MsgPushUtils var0, String var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = "";
      }

      var0.bindTracks(var1);
   }

   public final void bindTracks(String var1) {
      Intrinsics.checkNotNullParameter(var1, "mode");
      List var2 = StringsKt.split$default((CharSequence)TPSKV.INSTANCE.getPowerApp(), new String[]{","}, false, 0, 6, (Object)null);
      String var3;
      if (var2.contains("902")) {
         var3 = "小学";
      } else if (var2.contains("9")) {
         var3 = "幼儿";
      } else {
         var3 = "";
      }

      SensorUtilsKt.bindTrack$default("143969921094295578479", MapsKt.mapOf(new Pair[]{TuplesKt.to("my_role", ""), TuplesKt.to("product_power", var3), TuplesKt.to("mode", var1)}), false, (SensorType)null, (Function0)null, (Function2)null, 56, (Object)null);
   }

   public final String formatPromiseTime(long var1, int var3) {
      long var5 = System.currentTimeMillis();
      Duration.Companion var7 = Duration.Companion;
      int var4 = (int)(Duration.getInWholeSeconds-impl(DurationKt.toDuration(var5 - var1, DurationUnit.SECONDS)) / (long)1000);
      String var9;
      if (var4 < var3) {
         StringBuilder var8 = new StringBuilder();
         var8.append("应战时间：");
         var8.append(var3 - var4);
         var8.append('秒');
         var9 = var8.toString();
      } else {
         var9 = "应战时间：0秒";
      }

      return var9;
   }

   public final String formatTimeMills(long var1) {
      long var6 = System.currentTimeMillis();
      Duration.Companion var8 = Duration.Companion;
      var1 = DurationKt.toDuration(var6 - var1, DurationUnit.MILLISECONDS);
      var6 = Duration.getInWholeDays-impl(var1);
      int var3 = Duration.getHoursComponent-impl(var1);
      int var5 = Duration.getMinutesComponent-impl(var1);
      int var4 = Duration.getSecondsComponent-impl(var1);
      Duration.getNanosecondsComponent-impl(var1);
      StringBuilder var9;
      String var10;
      if (var6 > 365L) {
         var9 = new StringBuilder();
         var9.append(var6 / (long)365);
         var9.append("年前");
         var10 = var9.toString();
      } else if (var6 > 30L) {
         var9 = new StringBuilder();
         var9.append(var6 / (long)30);
         var9.append("个月前");
         var10 = var9.toString();
      } else if (var6 > 7L) {
         var9 = new StringBuilder();
         var9.append(var6 / (long)7);
         var9.append("周前");
         var10 = var9.toString();
      } else if (var6 > 0L) {
         var9 = new StringBuilder();
         var9.append(var6);
         var9.append("天前");
         var10 = var9.toString();
      } else if (var3 > 0) {
         var9 = new StringBuilder();
         var9.append(var3);
         var9.append("小时前");
         var10 = var9.toString();
      } else if (var5 > 0) {
         var9 = new StringBuilder();
         var9.append(var5);
         var9.append("分钟前");
         var10 = var9.toString();
      } else if (var4 > 0) {
         var9 = new StringBuilder();
         var9.append(var4);
         var9.append("秒前");
         var10 = var9.toString();
      } else {
         var10 = "刚刚";
      }

      return var10;
   }

   public final String formatTimeMinute(long var1) {
      long var5 = (long)60;
      int var4 = (int)(var1 / var5);
      boolean var3;
      if (var4 >= 0 && var4 < 1) {
         var3 = true;
      } else {
         var3 = false;
      }

      String var7 = "半夜";
      if (!var3) {
         if (1 <= var4 && var4 < 5) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            var7 = "凌晨";
         } else {
            if (5 <= var4 && var4 < 7) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (var3) {
               var7 = "清晨";
            } else {
               if (7 <= var4 && var4 < 9) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var3) {
                  var7 = "早上";
               } else {
                  if (9 <= var4 && var4 < 11) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  if (var3) {
                     var7 = "上午";
                  } else {
                     if (11 <= var4 && var4 < 13) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     if (var3) {
                        var7 = "中午";
                     } else {
                        if (13 <= var4 && var4 < 17) {
                           var3 = true;
                        } else {
                           var3 = false;
                        }

                        if (var3) {
                           var7 = "下午";
                        } else {
                           if (17 <= var4 && var4 < 19) {
                              var3 = true;
                           } else {
                              var3 = false;
                           }

                           if (var3) {
                              var7 = "傍晚";
                           } else {
                              if (19 <= var4 && var4 < 23) {
                                 var3 = true;
                              } else {
                                 var3 = false;
                              }

                              if (var3) {
                                 var7 = "晚上";
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      int var11 = var4;
      if (var4 > 12) {
         var11 = var4 - 12;
      }

      StringCompanionObject var8 = StringCompanionObject.INSTANCE;
      String var10 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{var11, var1 % var5}, 2));
      Intrinsics.checkNotNullExpressionValue(var10, "format(format, *args)");
      StringBuilder var9 = new StringBuilder();
      var9.append(var7);
      var9.append(var10);
      return var9.toString();
   }

   public final String formatTimeName(long var1) {
      Calendar var6 = Calendar.getInstance();
      var6.setTimeInMillis(var1);
      int var4 = var6.get(11);
      int var5 = var6.get(12);
      boolean var3;
      if (var4 >= 0 && var4 < 1) {
         var3 = true;
      } else {
         var3 = false;
      }

      String var9 = "半夜";
      if (!var3) {
         if (1 <= var4 && var4 < 5) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            var9 = "凌晨";
         } else {
            if (5 <= var4 && var4 < 7) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (var3) {
               var9 = "清晨";
            } else {
               if (7 <= var4 && var4 < 9) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var3) {
                  var9 = "早上";
               } else {
                  if (9 <= var4 && var4 < 11) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  if (var3) {
                     var9 = "上午";
                  } else {
                     if (11 <= var4 && var4 < 13) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     if (var3) {
                        var9 = "中午";
                     } else {
                        if (13 <= var4 && var4 < 17) {
                           var3 = true;
                        } else {
                           var3 = false;
                        }

                        if (var3) {
                           var9 = "下午";
                        } else {
                           if (17 <= var4 && var4 < 19) {
                              var3 = true;
                           } else {
                              var3 = false;
                           }

                           if (var3) {
                              var9 = "傍晚";
                           } else {
                              if (19 <= var4 && var4 < 23) {
                                 var3 = true;
                              } else {
                                 var3 = false;
                              }

                              if (var3) {
                                 var9 = "晚上";
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      StringCompanionObject var7 = StringCompanionObject.INSTANCE;
      String var10 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{var4, var5}, 2));
      Intrinsics.checkNotNullExpressionValue(var10, "format(format, *args)");
      StringBuilder var8 = new StringBuilder();
      var8.append(var9);
      var8.append(var10);
      return var8.toString();
   }

   public final String getPackageNameFromAppId(String var1) {
      label100: {
         if (var1 != null) {
            int var2 = var1.hashCode();
            if (var2 != 49) {
               if (var2 != 50) {
                  if (var2 != 1572) {
                     if (var2 != 1602) {
                        if (var2 != 1604) {
                           if (var2 != 56315) {
                              if (var2 != 1629) {
                                 if (var2 != 1630) {
                                    switch (var2) {
                                       case 55:
                                          if (var1.equals("7")) {
                                             break label100;
                                          }
                                          break;
                                       case 56:
                                          if (var1.equals("8")) {
                                             var1 = "com.tpln.clauncher";
                                             return var1;
                                          }
                                          break;
                                       case 57:
                                          if (var1.equals("9")) {
                                             var1 = "com.tpln.mathgame";
                                             return var1;
                                          }
                                    }
                                 } else if (var1.equals("31")) {
                                    break label100;
                                 }
                              } else if (var1.equals("30")) {
                                 var1 = "com.tpln.french";
                                 return var1;
                              }
                           } else if (var1.equals("902")) {
                              var1 = "com.tpln.mathgameprimary";
                              return var1;
                           }
                        } else if (var1.equals("26")) {
                           var1 = "com.tpln.history";
                           return var1;
                        }
                     } else if (var1.equals("24")) {
                        break label100;
                     }
                  } else if (var1.equals("15")) {
                     break label100;
                  }
               } else if (var1.equals("2")) {
                  var1 = "com.tpln.ichinese";
                  return var1;
               }
            } else if (var1.equals("1")) {
               var1 = "com.ReadApp.client";
               return var1;
            }
         }

         var1 = "";
         return var1;
      }

      var1 = "com.tpln.textwins";
      return var1;
   }

   public final String getWeekdayName(int var1) {
      String var3 = "周一";
      String var2 = var3;
      switch (var1) {
         case 1:
            break;
         case 2:
            var2 = "周二";
            break;
         case 3:
            var2 = "周三";
            break;
         case 4:
            var2 = "周四";
            break;
         case 5:
            var2 = "周五";
            break;
         case 6:
            var2 = "周六";
            break;
         case 7:
            var2 = "周日";
            break;
         default:
            var2 = var3;
      }

      return var2;
   }
}
