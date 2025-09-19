package com.bigkoo.pickerview.view;

import android.view.View;
import com.bigkoo.pickerview.adapter.ArrayWheelAdapter;
import com.bigkoo.pickerview.adapter.NumericWheelAdapter;
import com.bigkoo.pickerview.listener.ISelectTimeCallback;
import com.bigkoo.pickerview.utils.ChinaDate;
import com.bigkoo.pickerview.utils.EnglishData;
import com.bigkoo.pickerview.utils.LunarCalendar;
import com.contrarywind.listener.OnItemSelectedListener;
import com.contrarywind.view.WheelView;
import com.tpln.core.utils.multilanguage.LanguageType;
import com.tpln.core.utils.multilanguage.LanguageUtilKt;
import com.tpln.view.R.id;
import com.tpln.view.R.string;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

public class WheelTime {
   private static final int DEFAULT_END_DAY = 31;
   private static final int DEFAULT_END_MONTH = 12;
   private static final int DEFAULT_END_YEAR = 2100;
   private static final int DEFAULT_START_DAY = 1;
   private static final int DEFAULT_START_MONTH = 1;
   private static final int DEFAULT_START_YEAR = 1900;
   public static DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
   private int currentYear;
   private int endDay = 31;
   private int endMonth = 12;
   private int endYear = 2100;
   private int gravity;
   private boolean isLunarCalendar = false;
   private boolean mIsInternational = false;
   private ISelectTimeCallback mSelectChangeCallback;
   private int startDay = 1;
   private int startMonth = 1;
   private int startYear = 1900;
   private int textSize;
   private boolean[] type;
   private View view;
   private WheelView wv_day;
   private WheelView wv_hours;
   private WheelView wv_minutes;
   private WheelView wv_month;
   private WheelView wv_seconds;
   private WheelView wv_year;

   public WheelTime(View var1, boolean var2, boolean[] var3, int var4, int var5) {
      this.view = var1;
      this.type = var3;
      this.gravity = var4;
      this.textSize = var5;
      this.mIsInternational = var2;
   }

   public WheelTime(View var1, boolean[] var2, int var3, int var4) {
      this.view = var1;
      this.type = var2;
      this.gravity = var3;
      this.textSize = var4;
   }

   private String getLunarTime() {
      int var1;
      int var2;
      boolean var3;
      StringBuilder var4;
      label22: {
         label21: {
            var4 = new StringBuilder();
            var2 = this.wv_year.getCurrentItem() + this.startYear;
            if (ChinaDate.leapMonth(var2) == 0) {
               var1 = this.wv_month.getCurrentItem();
            } else {
               if (this.wv_month.getCurrentItem() + 1 - ChinaDate.leapMonth(var2) > 0) {
                  if (this.wv_month.getCurrentItem() + 1 - ChinaDate.leapMonth(var2) == 1) {
                     var1 = this.wv_month.getCurrentItem();
                     var3 = true;
                     break label22;
                  }

                  var1 = this.wv_month.getCurrentItem();
                  break label21;
               }

               var1 = this.wv_month.getCurrentItem();
            }

            ++var1;
         }

         var3 = false;
      }

      int[] var5 = LunarCalendar.lunarToSolar(var2, var1, this.wv_day.getCurrentItem() + 1, var3);
      var4.append(var5[0]);
      var4.append("-");
      var4.append(var5[1]);
      var4.append("-");
      var4.append(var5[2]);
      var4.append(" ");
      var4.append(this.wv_hours.getCurrentItem());
      var4.append(":");
      var4.append(this.wv_minutes.getCurrentItem());
      var4.append(":");
      var4.append(this.wv_seconds.getCurrentItem());
      return var4.toString();
   }

   private void setChangedListener(WheelView var1) {
      if (this.mSelectChangeCallback != null) {
         var1.setOnItemSelectedListener(new OnItemSelectedListener(this) {
            final WheelTime this$0;

            {
               this.this$0 = var1;
            }

            public void onItemSelected(int var1) {
               this.this$0.mSelectChangeCallback.onTimeSelectChanged();
            }
         });
      }

   }

   private void setContentTextSize() {
      this.wv_day.setTextSize((float)this.textSize);
      this.wv_month.setTextSize((float)this.textSize);
      this.wv_year.setTextSize((float)this.textSize);
      this.wv_hours.setTextSize((float)this.textSize);
      this.wv_minutes.setTextSize((float)this.textSize);
      this.wv_seconds.setTextSize((float)this.textSize);
   }

   private void setLunar(int var1, int var2, int var3, boolean var4, int var5, int var6, int var7) {
      View var8 = this.view;
      if (this.mIsInternational) {
         var7 = id.day;
      } else {
         var7 = id.year;
      }

      WheelView var12 = (WheelView)var8.findViewById(var7);
      this.wv_year = var12;
      var12.setAdapter(new ArrayWheelAdapter(ChinaDate.getYears(this.startYear, this.endYear)));
      this.wv_year.setLabel("");
      this.wv_year.setCurrentItem(var1 - this.startYear);
      this.wv_year.setGravity(this.gravity);
      var12 = (WheelView)this.view.findViewById(id.month);
      this.wv_month = var12;
      var12.setAdapter(new ArrayWheelAdapter(ChinaDate.getMonths(var1)));
      this.wv_month.setLabel("");
      var7 = ChinaDate.leapMonth(var1);
      if (var7 == 0 || var2 <= var7 - 1 && !var4) {
         this.wv_month.setCurrentItem(var2);
      } else {
         this.wv_month.setCurrentItem(var2 + 1);
      }

      this.wv_month.setGravity(this.gravity);
      var8 = this.view;
      if (this.mIsInternational) {
         var7 = id.year;
      } else {
         var7 = id.day;
      }

      this.wv_day = (WheelView)var8.findViewById(var7);
      if (ChinaDate.leapMonth(var1) == 0) {
         this.wv_day.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.monthDays(var1, var2))));
      } else {
         this.wv_day.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.leapDays(var1))));
      }

      this.wv_day.setLabel("");
      this.wv_day.setCurrentItem(var3 - 1);
      this.wv_day.setGravity(this.gravity);
      var12 = (WheelView)this.view.findViewById(id.hour);
      this.wv_hours = var12;
      byte var11 = 0;
      var12.setAdapter(new NumericWheelAdapter(0, 23));
      this.wv_hours.setCurrentItem(var5);
      this.wv_hours.setGravity(this.gravity);
      var12 = (WheelView)this.view.findViewById(id.min);
      this.wv_minutes = var12;
      var12.setAdapter(new NumericWheelAdapter(0, 59));
      this.wv_minutes.setCurrentItem(var6);
      this.wv_minutes.setGravity(this.gravity);
      var12 = (WheelView)this.view.findViewById(id.second);
      this.wv_seconds = var12;
      var12.setAdapter(new NumericWheelAdapter(0, 59));
      this.wv_seconds.setCurrentItem(var6);
      this.wv_seconds.setGravity(this.gravity);
      this.wv_year.setOnItemSelectedListener(new OnItemSelectedListener(this) {
         final WheelTime this$0;

         {
            this.this$0 = var1;
         }

         public void onItemSelected(int var1) {
            var1 += this.this$0.startYear;
            this.this$0.wv_month.setAdapter(new ArrayWheelAdapter(ChinaDate.getMonths(var1)));
            if (ChinaDate.leapMonth(var1) != 0 && this.this$0.wv_month.getCurrentItem() > ChinaDate.leapMonth(var1) - 1) {
               this.this$0.wv_month.setCurrentItem(this.this$0.wv_month.getCurrentItem() + 1);
            } else {
               this.this$0.wv_month.setCurrentItem(this.this$0.wv_month.getCurrentItem());
            }

            int var2 = this.this$0.wv_day.getCurrentItem();
            if (ChinaDate.leapMonth(var1) != 0 && this.this$0.wv_month.getCurrentItem() > ChinaDate.leapMonth(var1) - 1) {
               if (this.this$0.wv_month.getCurrentItem() == ChinaDate.leapMonth(var1) + 1) {
                  this.this$0.wv_day.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.leapDays(var1))));
                  var1 = ChinaDate.leapDays(var1);
               } else {
                  this.this$0.wv_day.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.monthDays(var1, this.this$0.wv_month.getCurrentItem()))));
                  var1 = ChinaDate.monthDays(var1, this.this$0.wv_month.getCurrentItem());
               }
            } else {
               this.this$0.wv_day.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.monthDays(var1, this.this$0.wv_month.getCurrentItem() + 1))));
               var1 = ChinaDate.monthDays(var1, this.this$0.wv_month.getCurrentItem() + 1);
            }

            --var1;
            if (var2 > var1) {
               this.this$0.wv_day.setCurrentItem(var1);
            }

            if (this.this$0.mSelectChangeCallback != null) {
               this.this$0.mSelectChangeCallback.onTimeSelectChanged();
            }

         }
      });
      this.wv_month.setOnItemSelectedListener(new OnItemSelectedListener(this) {
         final WheelTime this$0;

         {
            this.this$0 = var1;
         }

         public void onItemSelected(int var1) {
            int var3 = this.this$0.wv_year.getCurrentItem() + this.this$0.startYear;
            int var2 = this.this$0.wv_day.getCurrentItem();
            if (ChinaDate.leapMonth(var3) != 0 && var1 > ChinaDate.leapMonth(var3) - 1) {
               if (this.this$0.wv_month.getCurrentItem() == ChinaDate.leapMonth(var3) + 1) {
                  this.this$0.wv_day.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.leapDays(var3))));
                  var1 = ChinaDate.leapDays(var3);
               } else {
                  this.this$0.wv_day.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.monthDays(var3, var1))));
                  var1 = ChinaDate.monthDays(var3, var1);
               }
            } else {
               WheelView var4 = this.this$0.wv_day;
               ++var1;
               var4.setAdapter(new ArrayWheelAdapter(ChinaDate.getLunarDays(ChinaDate.monthDays(var3, var1))));
               var1 = ChinaDate.monthDays(var3, var1);
            }

            --var1;
            if (var2 > var1) {
               this.this$0.wv_day.setCurrentItem(var1);
            }

            if (this.this$0.mSelectChangeCallback != null) {
               this.this$0.mSelectChangeCallback.onTimeSelectChanged();
            }

         }
      });
      this.setChangedListener(this.wv_day);
      this.setChangedListener(this.wv_hours);
      this.setChangedListener(this.wv_minutes);
      this.setChangedListener(this.wv_seconds);
      boolean[] var13 = this.type;
      if (var13.length == 6) {
         WheelView var9 = this.wv_year;
         byte var10;
         if (var13[0]) {
            var10 = 0;
         } else {
            var10 = 8;
         }

         var9.setVisibility(var10);
         var12 = this.wv_month;
         if (this.type[1]) {
            var10 = 0;
         } else {
            var10 = 8;
         }

         var12.setVisibility(var10);
         var12 = this.wv_day;
         if (this.type[2]) {
            var10 = 0;
         } else {
            var10 = 8;
         }

         var12.setVisibility(var10);
         var12 = this.wv_hours;
         if (this.type[3]) {
            var10 = 0;
         } else {
            var10 = 8;
         }

         var12.setVisibility(var10);
         var12 = this.wv_minutes;
         if (this.type[4]) {
            var10 = 0;
         } else {
            var10 = 8;
         }

         var12.setVisibility(var10);
         var12 = this.wv_seconds;
         if (this.type[5]) {
            var10 = var11;
         } else {
            var10 = 8;
         }

         var12.setVisibility(var10);
         this.setContentTextSize();
      } else {
         throw new RuntimeException("type[] length is not 6");
      }
   }

   private void setReDay(int var1, int var2, int var3, int var4, List<String> var5, List<String> var6) {
      int var7 = this.wv_day.getCurrentItem();
      var7 = Integer.parseInt(this.wv_day.getAdapter().getItem(var7).toString());
      this.wv_day.getAdapter().getItemsCount();
      if (var5.contains(String.valueOf(var2))) {
         var1 = var4;
         if (var4 > 31) {
            var1 = 31;
         }

         this.wv_day.setAdapter(new NumericWheelAdapter(var3, var1));
      } else if (var6.contains(String.valueOf(var2))) {
         var1 = var4;
         if (var4 > 30) {
            var1 = 30;
         }

         this.wv_day.setAdapter(new NumericWheelAdapter(var3, var1));
      } else if ((var1 % 4 != 0 || var1 % 100 == 0) && var1 % 400 != 0) {
         var1 = var4;
         if (var4 > 28) {
            var1 = 28;
         }

         this.wv_day.setAdapter(new NumericWheelAdapter(var3, var1));
      } else {
         var1 = var4;
         if (var4 > 29) {
            var1 = 29;
         }

         this.wv_day.setAdapter(new NumericWheelAdapter(var3, var1));
      }

      if (var3 >= var7) {
         var1 = 0;
      } else {
         var1 = var7 - var3;
      }

      this.wv_day.setCurrentItem(var1);
   }

   private void setSolar(int var1, int var2, int var3, int var4, int var5, int var6) {
      List var12 = Arrays.asList("1", "3", "5", "7", "8", "10", "12");
      List var13 = Arrays.asList("4", "6", "9", "11");
      this.currentYear = var1;
      View var14 = this.view;
      int var7;
      if (this.mIsInternational) {
         var7 = id.day;
      } else {
         var7 = id.year;
      }

      WheelView var20 = (WheelView)var14.findViewById(var7);
      this.wv_year = var20;
      var20.setAdapter(new NumericWheelAdapter(this.startYear, this.endYear));
      this.wv_year.setCurrentItem(var1 - this.startYear);
      this.wv_year.setGravity(this.gravity);
      this.wv_month = (WheelView)this.view.findViewById(id.month);
      if (LanguageUtilKt.getCurrentLanguageType() != LanguageType.US.getValue() && LanguageUtilKt.getCurrentLanguageType() != LanguageType.TH.getValue()) {
         var7 = this.startYear;
         int var8 = this.endYear;
         if (var7 == var8) {
            this.wv_month.setAdapter(new NumericWheelAdapter(this.startMonth, this.endMonth));
            this.wv_month.setCurrentItem(var2 + 1 - this.startMonth);
         } else if (var1 == var7) {
            this.wv_month.setAdapter(new NumericWheelAdapter(this.startMonth, 12));
            this.wv_month.setCurrentItem(var2 + 1 - this.startMonth);
         } else if (var1 == var8) {
            this.wv_month.setAdapter(new NumericWheelAdapter(1, this.endMonth));
            this.wv_month.setCurrentItem(var2);
         } else {
            this.wv_month.setAdapter(new NumericWheelAdapter(1, 12));
            this.wv_month.setCurrentItem(var2);
         }
      } else {
         var20 = this.wv_month;
         new EnglishData();
         var20.setAdapter(new ArrayWheelAdapter(EnglishData.getLunarMonth(this.endMonth)));
         this.wv_month.setCurrentItem(var2);
      }

      this.wv_month.setGravity(this.gravity);
      var14 = this.view;
      if (this.mIsInternational) {
         var7 = id.year;
      } else {
         var7 = id.day;
      }

      this.wv_day = (WheelView)var14.findViewById(var7);
      byte var9 = 0;
      boolean var17;
      if ((var1 % 4 != 0 || var1 % 100 == 0) && var1 % 400 != 0) {
         var17 = false;
      } else {
         var17 = true;
      }

      int var11 = this.startYear;
      int var10 = this.endYear;
      byte var16 = 29;
      if (var11 == var10 && this.startMonth == this.endMonth) {
         var1 = var2 + 1;
         if (var12.contains(String.valueOf(var1))) {
            if (this.endDay > 31) {
               this.endDay = 31;
            }

            this.wv_day.setAdapter(new NumericWheelAdapter(this.startDay, this.endDay));
         } else if (var13.contains(String.valueOf(var1))) {
            if (this.endDay > 30) {
               this.endDay = 30;
            }

            this.wv_day.setAdapter(new NumericWheelAdapter(this.startDay, this.endDay));
         } else {
            if (var17) {
               if (this.endDay > 29) {
                  this.endDay = 29;
               }
            } else if (this.endDay > 28) {
               this.endDay = 28;
            }

            this.wv_day.setAdapter(new NumericWheelAdapter(this.startDay, this.endDay));
         }

         this.wv_day.setCurrentItem(var3 - this.startDay);
      } else {
         label183: {
            if (var1 == var11) {
               var11 = var2 + 1;
               if (var11 == this.startMonth) {
                  if (var12.contains(String.valueOf(var11))) {
                     this.wv_day.setAdapter(new NumericWheelAdapter(this.startDay, 31));
                  } else if (var13.contains(String.valueOf(var11))) {
                     this.wv_day.setAdapter(new NumericWheelAdapter(this.startDay, 30));
                  } else {
                     var20 = this.wv_day;
                     var1 = this.startDay;
                     if (!var17) {
                        var16 = 28;
                     }

                     var20.setAdapter(new NumericWheelAdapter(var1, var16));
                  }

                  this.wv_day.setCurrentItem(var3 - this.startDay);
                  break label183;
               }
            }

            if (var1 == var10) {
               var1 = var2 + 1;
               if (var1 == this.endMonth) {
                  if (var12.contains(String.valueOf(var1))) {
                     if (this.endDay > 31) {
                        this.endDay = 31;
                     }

                     this.wv_day.setAdapter(new NumericWheelAdapter(1, this.endDay));
                  } else if (var13.contains(String.valueOf(var1))) {
                     if (this.endDay > 30) {
                        this.endDay = 30;
                     }

                     this.wv_day.setAdapter(new NumericWheelAdapter(1, this.endDay));
                  } else {
                     if (var17) {
                        if (this.endDay > 29) {
                           this.endDay = 29;
                        }
                     } else if (this.endDay > 28) {
                        this.endDay = 28;
                     }

                     this.wv_day.setAdapter(new NumericWheelAdapter(1, this.endDay));
                  }

                  this.wv_day.setCurrentItem(var3 - 1);
                  break label183;
               }
            }

            var1 = var2 + 1;
            if (var12.contains(String.valueOf(var1))) {
               this.wv_day.setAdapter(new NumericWheelAdapter(1, 31));
            } else if (var13.contains(String.valueOf(var1))) {
               this.wv_day.setAdapter(new NumericWheelAdapter(1, 30));
            } else {
               var20 = this.wv_day;
               if (!var17) {
                  var16 = 28;
               }

               var20.setAdapter(new NumericWheelAdapter(1, var16));
            }

            this.wv_day.setCurrentItem(var3 - 1);
         }
      }

      this.wv_day.setGravity(this.gravity);
      var20 = (WheelView)this.view.findViewById(id.hour);
      this.wv_hours = var20;
      var20.setAdapter(new NumericWheelAdapter(0, 23));
      this.wv_hours.setCurrentItem(var4);
      this.wv_hours.setGravity(this.gravity);
      var20 = (WheelView)this.view.findViewById(id.min);
      this.wv_minutes = var20;
      var20.setAdapter(new NumericWheelAdapter(0, 59));
      this.wv_minutes.setCurrentItem(var5);
      this.wv_minutes.setGravity(this.gravity);
      var20 = (WheelView)this.view.findViewById(id.second);
      this.wv_seconds = var20;
      var20.setAdapter(new NumericWheelAdapter(0, 59));
      this.wv_seconds.setCurrentItem(var6);
      this.wv_seconds.setGravity(this.gravity);
      this.wv_year.setOnItemSelectedListener(new OnItemSelectedListener(this, var12, var13) {
         final WheelTime this$0;
         final List val$list_big;
         final List val$list_little;

         {
            this.this$0 = var1;
            this.val$list_big = var2;
            this.val$list_little = var3;
         }

         public void onItemSelected(int var1) {
            int var3 = var1 + this.this$0.startYear;
            this.this$0.currentYear = var3;
            var1 = this.this$0.wv_month.getCurrentItem();
            int var2;
            WheelView var4;
            WheelTime var5;
            if (this.this$0.startYear == this.this$0.endYear) {
               if (LanguageUtilKt.getCurrentLanguageType() != LanguageType.US.getValue() && LanguageUtilKt.getCurrentLanguageType() != LanguageType.TH.getValue()) {
                  this.this$0.wv_month.setAdapter(new NumericWheelAdapter(this.this$0.startMonth, this.this$0.endMonth));
               } else {
                  var4 = this.this$0.wv_month;
                  new EnglishData();
                  var4.setAdapter(new ArrayWheelAdapter(EnglishData.getLunarMonth(this.this$0.endMonth)));
               }

               var2 = var1;
               if (var1 > this.this$0.wv_month.getAdapter().getItemsCount() - 1) {
                  var2 = this.this$0.wv_month.getAdapter().getItemsCount() - 1;
                  this.this$0.wv_month.setCurrentItem(var2);
               }

               var1 = var2 + this.this$0.startMonth;
               if (this.this$0.startMonth == this.this$0.endMonth) {
                  var5 = this.this$0;
                  var5.setReDay(var3, var1, var5.startDay, this.this$0.endDay, this.val$list_big, this.val$list_little);
               } else if (var1 == this.this$0.startMonth) {
                  var5 = this.this$0;
                  var5.setReDay(var3, var1, var5.startDay, 31, this.val$list_big, this.val$list_little);
               } else if (var1 == this.this$0.endMonth) {
                  var5 = this.this$0;
                  var5.setReDay(var3, var1, 1, var5.endDay, this.val$list_big, this.val$list_little);
               } else {
                  this.this$0.setReDay(var3, var1, 1, 31, this.val$list_big, this.val$list_little);
               }
            } else if (var3 == this.this$0.startYear) {
               if (LanguageUtilKt.getCurrentLanguageType() != LanguageType.US.getValue() && LanguageUtilKt.getCurrentLanguageType() != LanguageType.TH.getValue()) {
                  this.this$0.wv_month.setAdapter(new NumericWheelAdapter(this.this$0.startMonth, 12));
               } else {
                  var4 = this.this$0.wv_month;
                  new EnglishData();
                  var4.setAdapter(new ArrayWheelAdapter(EnglishData.getLunarMonth(12)));
               }

               var2 = var1;
               if (var1 > this.this$0.wv_month.getAdapter().getItemsCount() - 1) {
                  var2 = this.this$0.wv_month.getAdapter().getItemsCount() - 1;
                  this.this$0.wv_month.setCurrentItem(var2);
               }

               var1 = var2 + this.this$0.startMonth;
               if (var1 == this.this$0.startMonth) {
                  var5 = this.this$0;
                  var5.setReDay(var3, var1, var5.startDay, 31, this.val$list_big, this.val$list_little);
               } else {
                  this.this$0.setReDay(var3, var1, 1, 31, this.val$list_big, this.val$list_little);
               }
            } else if (var3 == this.this$0.endYear) {
               if (LanguageUtilKt.getCurrentLanguageType() != LanguageType.US.getValue() && LanguageUtilKt.getCurrentLanguageType() != LanguageType.TH.getValue()) {
                  this.this$0.wv_month.setAdapter(new NumericWheelAdapter(1, this.this$0.endMonth));
               } else {
                  var4 = this.this$0.wv_month;
                  new EnglishData();
                  var4.setAdapter(new ArrayWheelAdapter(EnglishData.getLunarMonth(this.this$0.endMonth)));
               }

               var2 = var1;
               if (var1 > this.this$0.wv_month.getAdapter().getItemsCount() - 1) {
                  var2 = this.this$0.wv_month.getAdapter().getItemsCount() - 1;
                  this.this$0.wv_month.setCurrentItem(var2);
               }

               var1 = 1 + var2;
               if (var1 == this.this$0.endMonth) {
                  var5 = this.this$0;
                  var5.setReDay(var3, var1, 1, var5.endDay, this.val$list_big, this.val$list_little);
               } else {
                  this.this$0.setReDay(var3, var1, 1, 31, this.val$list_big, this.val$list_little);
               }
            } else {
               if (LanguageUtilKt.getCurrentLanguageType() != LanguageType.US.getValue() && LanguageUtilKt.getCurrentLanguageType() != LanguageType.TH.getValue()) {
                  this.this$0.wv_month.setAdapter(new NumericWheelAdapter(1, 12));
               } else {
                  var4 = this.this$0.wv_month;
                  new EnglishData();
                  var4.setAdapter(new ArrayWheelAdapter(EnglishData.getLunarMonth(12)));
               }

               var5 = this.this$0;
               var5.setReDay(var3, 1 + var5.wv_month.getCurrentItem(), 1, 31, this.val$list_big, this.val$list_little);
            }

            if (this.this$0.mSelectChangeCallback != null) {
               this.this$0.mSelectChangeCallback.onTimeSelectChanged();
            }

         }
      });
      this.wv_month.setOnItemSelectedListener(new OnItemSelectedListener(this, var12, var13) {
         final WheelTime this$0;
         final List val$list_big;
         final List val$list_little;

         {
            this.this$0 = var1;
            this.val$list_big = var2;
            this.val$list_little = var3;
         }

         public void onItemSelected(int var1) {
            ++var1;
            WheelTime var2;
            if (this.this$0.startYear == this.this$0.endYear) {
               var1 = var1 + this.this$0.startMonth - 1;
               if (this.this$0.startMonth == this.this$0.endMonth) {
                  var2 = this.this$0;
                  var2.setReDay(var2.currentYear, var1, this.this$0.startDay, this.this$0.endDay, this.val$list_big, this.val$list_little);
               } else if (this.this$0.startMonth == var1) {
                  var2 = this.this$0;
                  var2.setReDay(var2.currentYear, var1, this.this$0.startDay, 31, this.val$list_big, this.val$list_little);
               } else if (this.this$0.endMonth == var1) {
                  var2 = this.this$0;
                  var2.setReDay(var2.currentYear, var1, 1, this.this$0.endDay, this.val$list_big, this.val$list_little);
               } else {
                  var2 = this.this$0;
                  var2.setReDay(var2.currentYear, var1, 1, 31, this.val$list_big, this.val$list_little);
               }
            } else if (this.this$0.currentYear == this.this$0.startYear) {
               var1 = var1 + this.this$0.startMonth - 1;
               if (var1 == this.this$0.startMonth) {
                  var2 = this.this$0;
                  var2.setReDay(var2.currentYear, var1, this.this$0.startDay, 31, this.val$list_big, this.val$list_little);
               } else {
                  var2 = this.this$0;
                  var2.setReDay(var2.currentYear, var1, 1, 31, this.val$list_big, this.val$list_little);
               }
            } else if (this.this$0.currentYear == this.this$0.endYear) {
               if (var1 == this.this$0.endMonth) {
                  var2 = this.this$0;
                  var2.setReDay(var2.currentYear, this.this$0.wv_month.getCurrentItem() + 1, 1, this.this$0.endDay, this.val$list_big, this.val$list_little);
               } else {
                  var2 = this.this$0;
                  var2.setReDay(var2.currentYear, this.this$0.wv_month.getCurrentItem() + 1, 1, 31, this.val$list_big, this.val$list_little);
               }
            } else {
               var2 = this.this$0;
               var2.setReDay(var2.currentYear, var1, 1, 31, this.val$list_big, this.val$list_little);
            }

            if (this.this$0.mSelectChangeCallback != null) {
               this.this$0.mSelectChangeCallback.onTimeSelectChanged();
            }

         }
      });
      this.setChangedListener(this.wv_day);
      this.setChangedListener(this.wv_hours);
      this.setChangedListener(this.wv_minutes);
      this.setChangedListener(this.wv_seconds);
      boolean[] var19 = this.type;
      if (var19.length == 6) {
         WheelView var18 = this.wv_year;
         byte var15;
         if (var19[0]) {
            var15 = 0;
         } else {
            var15 = 8;
         }

         var18.setVisibility(var15);
         var18 = this.wv_month;
         if (this.type[1]) {
            var15 = 0;
         } else {
            var15 = 8;
         }

         var18.setVisibility(var15);
         var18 = this.wv_day;
         if (this.type[2]) {
            var15 = 0;
         } else {
            var15 = 8;
         }

         var18.setVisibility(var15);
         var18 = this.wv_hours;
         if (this.type[3]) {
            var15 = 0;
         } else {
            var15 = 8;
         }

         var18.setVisibility(var15);
         var18 = this.wv_minutes;
         if (this.type[4]) {
            var15 = 0;
         } else {
            var15 = 8;
         }

         var18.setVisibility(var15);
         var18 = this.wv_seconds;
         if (this.type[5]) {
            var15 = var9;
         } else {
            var15 = 8;
         }

         var18.setVisibility(var15);
         this.setContentTextSize();
      } else {
         throw new IllegalArgumentException("type[] length is not 6");
      }
   }

   public int getEndYear() {
      return this.endYear;
   }

   public int getStartYear() {
      return this.startYear;
   }

   public String getTime() {
      if (this.isLunarCalendar) {
         return this.getLunarTime();
      } else {
         StringBuilder var3 = new StringBuilder();
         if (this.currentYear == this.startYear) {
            int var2 = this.wv_month.getCurrentItem();
            int var1 = this.startMonth;
            if (var2 + var1 == var1) {
               var3.append(this.wv_year.getCurrentItem() + this.startYear);
               var3.append("-");
               var3.append(this.wv_month.getCurrentItem() + this.startMonth);
               var3.append("-");
               var3.append(this.wv_day.getCurrentItem() + this.startDay);
               var3.append(" ");
               var3.append(this.wv_hours.getCurrentItem());
               var3.append(":");
               var3.append(this.wv_minutes.getCurrentItem());
               var3.append(":");
               var3.append(this.wv_seconds.getCurrentItem());
            } else {
               var3.append(this.wv_year.getCurrentItem() + this.startYear);
               var3.append("-");
               var3.append(this.wv_month.getCurrentItem() + this.startMonth);
               var3.append("-");
               var3.append(this.wv_day.getCurrentItem() + 1);
               var3.append(" ");
               var3.append(this.wv_hours.getCurrentItem());
               var3.append(":");
               var3.append(this.wv_minutes.getCurrentItem());
               var3.append(":");
               var3.append(this.wv_seconds.getCurrentItem());
            }
         } else {
            var3.append(this.wv_year.getCurrentItem() + this.startYear);
            var3.append("-");
            var3.append(this.wv_month.getCurrentItem() + 1);
            var3.append("-");
            var3.append(this.wv_day.getCurrentItem() + 1);
            var3.append(" ");
            var3.append(this.wv_hours.getCurrentItem());
            var3.append(":");
            var3.append(this.wv_minutes.getCurrentItem());
            var3.append(":");
            var3.append(this.wv_seconds.getCurrentItem());
         }

         return var3.toString();
      }
   }

   public View getView() {
      return this.view;
   }

   public void isCenterLabel(boolean var1) {
      this.wv_day.isCenterLabel(var1);
      this.wv_month.isCenterLabel(var1);
      this.wv_year.isCenterLabel(var1);
      this.wv_hours.isCenterLabel(var1);
      this.wv_minutes.isCenterLabel(var1);
      this.wv_seconds.isCenterLabel(var1);
   }

   public boolean isLunarMode() {
      return this.isLunarCalendar;
   }

   public void setAlphaGradient(boolean var1) {
      this.wv_day.setAlphaGradient(var1);
      this.wv_month.setAlphaGradient(var1);
      this.wv_year.setAlphaGradient(var1);
      this.wv_hours.setAlphaGradient(var1);
      this.wv_minutes.setAlphaGradient(var1);
      this.wv_seconds.setAlphaGradient(var1);
   }

   public void setCyclic(boolean var1) {
      this.wv_year.setCyclic(var1);
      this.wv_month.setCyclic(var1);
      this.wv_day.setCyclic(var1);
      this.wv_hours.setCyclic(var1);
      this.wv_minutes.setCyclic(var1);
      this.wv_seconds.setCyclic(var1);
   }

   public void setDividerColor(int var1) {
      this.wv_day.setDividerColor(var1);
      this.wv_month.setDividerColor(var1);
      this.wv_year.setDividerColor(var1);
      this.wv_hours.setDividerColor(var1);
      this.wv_minutes.setDividerColor(var1);
      this.wv_seconds.setDividerColor(var1);
   }

   public void setDividerType(WheelView.DividerType var1) {
      this.wv_day.setDividerType(var1);
      this.wv_month.setDividerType(var1);
      this.wv_year.setDividerType(var1);
      this.wv_hours.setDividerType(var1);
      this.wv_minutes.setDividerType(var1);
      this.wv_seconds.setDividerType(var1);
   }

   public void setEndYear(int var1) {
      this.endYear = var1;
   }

   public void setItemsVisible(int var1) {
      this.wv_day.setItemsVisibleCount(var1);
      this.wv_month.setItemsVisibleCount(var1);
      this.wv_year.setItemsVisibleCount(var1);
      this.wv_hours.setItemsVisibleCount(var1);
      this.wv_minutes.setItemsVisibleCount(var1);
      this.wv_seconds.setItemsVisibleCount(var1);
   }

   public void setLabels(String var1, String var2, String var3, String var4, String var5, String var6) {
      if (!this.isLunarCalendar) {
         if (var1 != null) {
            this.wv_year.setLabel(var1);
         } else {
            this.wv_year.setLabel(this.view.getContext().getString(string.pickerview_year));
         }

         if (var2 != null) {
            this.wv_month.setLabel(var2);
         } else {
            this.wv_month.setLabel(this.view.getContext().getString(string.pickerview_month));
         }

         if (var3 != null) {
            this.wv_day.setLabel(var3);
         } else {
            this.wv_day.setLabel(this.view.getContext().getString(string.pickerview_day));
         }

         if (var4 != null) {
            this.wv_hours.setLabel(var4);
         } else {
            this.wv_hours.setLabel(this.view.getContext().getString(string.pickerview_hours));
         }

         if (var5 != null) {
            this.wv_minutes.setLabel(var5);
         } else {
            this.wv_minutes.setLabel(this.view.getContext().getString(string.pickerview_minutes));
         }

         if (var6 != null) {
            this.wv_seconds.setLabel(var6);
         } else {
            this.wv_seconds.setLabel(this.view.getContext().getString(string.pickerview_seconds));
         }

      }
   }

   public void setLineSpacingMultiplier(float var1) {
      this.wv_day.setLineSpacingMultiplier(var1);
      this.wv_month.setLineSpacingMultiplier(var1);
      this.wv_year.setLineSpacingMultiplier(var1);
      this.wv_hours.setLineSpacingMultiplier(var1);
      this.wv_minutes.setLineSpacingMultiplier(var1);
      this.wv_seconds.setLineSpacingMultiplier(var1);
   }

   public void setLunarMode(boolean var1) {
      this.isLunarCalendar = var1;
   }

   public void setPicker(int var1, int var2, int var3) {
      this.setPicker(var1, var2, var3, 0, 0, 0);
   }

   public void setPicker(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (this.isLunarCalendar) {
         int[] var8 = LunarCalendar.solarToLunar(var1, var2 + 1, var3);
         var2 = var8[0];
         var1 = var8[1];
         var3 = var8[2];
         boolean var7;
         if (var8[3] == 1) {
            var7 = true;
         } else {
            var7 = false;
         }

         this.setLunar(var2, var1 - 1, var3, var7, var4, var5, var6);
      } else {
         this.setSolar(var1, var2, var3, var4, var5, var6);
      }

   }

   public void setRangDate(Calendar var1, Calendar var2) {
      int var3;
      int var4;
      int var5;
      int var6;
      if (var1 == null && var2 != null) {
         var3 = var2.get(1);
         var4 = var2.get(2) + 1;
         var5 = var2.get(5);
         var6 = this.startYear;
         if (var3 > var6) {
            this.endYear = var3;
            this.endMonth = var4;
            this.endDay = var5;
         } else if (var3 == var6) {
            var6 = this.startMonth;
            if (var4 > var6) {
               this.endYear = var3;
               this.endMonth = var4;
               this.endDay = var5;
            } else if (var4 == var6 && var5 > this.startDay) {
               this.endYear = var3;
               this.endMonth = var4;
               this.endDay = var5;
            }
         }
      } else if (var1 != null && var2 == null) {
         var5 = var1.get(1);
         var3 = var1.get(2) + 1;
         var4 = var1.get(5);
         var6 = this.endYear;
         if (var5 < var6) {
            this.startMonth = var3;
            this.startDay = var4;
            this.startYear = var5;
         } else if (var5 == var6) {
            var6 = this.endMonth;
            if (var3 < var6) {
               this.startMonth = var3;
               this.startDay = var4;
               this.startYear = var5;
            } else if (var3 == var6 && var4 < this.endDay) {
               this.startMonth = var3;
               this.startDay = var4;
               this.startYear = var5;
            }
         }
      } else if (var1 != null && var2 != null) {
         this.startYear = var1.get(1);
         this.endYear = var2.get(1);
         this.startMonth = var1.get(2) + 1;
         this.endMonth = var2.get(2) + 1;
         this.startDay = var1.get(5);
         this.endDay = var2.get(5);
      }

   }

   public void setSelectChangeCallback(ISelectTimeCallback var1) {
      this.mSelectChangeCallback = var1;
   }

   public void setStartYear(int var1) {
      this.startYear = var1;
   }

   public void setTextColorCenter(int var1) {
      this.wv_day.setTextColorCenter(var1);
      this.wv_month.setTextColorCenter(var1);
      this.wv_year.setTextColorCenter(var1);
      this.wv_hours.setTextColorCenter(var1);
      this.wv_minutes.setTextColorCenter(var1);
      this.wv_seconds.setTextColorCenter(var1);
   }

   public void setTextColorOut(int var1) {
      this.wv_day.setTextColorOut(var1);
      this.wv_month.setTextColorOut(var1);
      this.wv_year.setTextColorOut(var1);
      this.wv_hours.setTextColorOut(var1);
      this.wv_minutes.setTextColorOut(var1);
      this.wv_seconds.setTextColorOut(var1);
   }

   public void setTextXOffset(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.wv_year.setTextXOffset(var1);
      this.wv_month.setTextXOffset(var2);
      this.wv_day.setTextXOffset(var3);
      this.wv_hours.setTextXOffset(var4);
      this.wv_minutes.setTextXOffset(var5);
      this.wv_seconds.setTextXOffset(var6);
   }
}
