package com.haibin.calendarview;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.tpln.view.R.styleable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class CalendarViewDelegate {
   static final int FIRST_DAY_OF_MONTH = 0;
   static final int LAST_MONTH_VIEW_SELECT_DAY = 1;
   static final int LAST_MONTH_VIEW_SELECT_DAY_IGNORE_CURRENT = 2;
   private static final int MAX_YEAR = 2099;
   static final int MIN_YEAR = 1900;
   static final int MODE_ALL_MONTH = 0;
   static final int MODE_FIT_MONTH = 2;
   static final int MODE_ONLY_CURRENT_MONTH = 1;
   static final int SELECT_MODE_DEFAULT = 0;
   static final int SELECT_MODE_MULTI = 3;
   static final int SELECT_MODE_RANGE = 2;
   static final int SELECT_MODE_SINGLE = 1;
   static final int WEEK_START_WITH_MON = 2;
   static final int WEEK_START_WITH_SAT = 7;
   static final int WEEK_START_WITH_SUN = 1;
   private boolean isFullScreenCalendar;
   boolean isShowYearSelectedLayout;
   CalendarView.OnCalendarInterceptListener mCalendarInterceptListener;
   private int mCalendarItemHeight;
   CalendarView.OnCalendarLongClickListener mCalendarLongClickListener;
   CalendarView.OnCalendarMultiSelectListener mCalendarMultiSelectListener;
   private int mCalendarPadding;
   private int mCalendarPaddingLeft;
   private int mCalendarPaddingRight;
   CalendarView.OnCalendarRangeSelectListener mCalendarRangeSelectListener;
   CalendarView.OnCalendarSelectListener mCalendarSelectListener;
   CalendarView.OnClickCalendarPaddingListener mClickCalendarPaddingListener;
   private int mCurDayLunarTextColor;
   private int mCurDayTextColor;
   private int mCurMonthLunarTextColor;
   private Calendar mCurrentDate;
   private int mCurrentMonthTextColor;
   int mCurrentMonthViewItem;
   private int mDayTextSize;
   private int mDefaultCalendarSelectDay;
   Calendar mIndexCalendar;
   CalendarView.OnInnerDateSelectedListener mInnerListener;
   private int mLunarTextSize;
   private int mMaxMultiSelectSize;
   private int mMaxSelectRange;
   private int mMaxYear;
   private int mMaxYearDay;
   private int mMaxYearMonth;
   private int mMinSelectRange;
   private int mMinYear;
   private int mMinYearDay;
   private int mMinYearMonth;
   CalendarView.OnMonthChangeListener mMonthChangeListener;
   private Class<?> mMonthViewClass;
   private String mMonthViewClassPath;
   private boolean mMonthViewScrollable;
   private int mMonthViewShowMode;
   private int mOtherMonthLunarTextColor;
   private int mOtherMonthTextColor;
   Map<String, Calendar> mSchemeDatesMap;
   private int mSchemeLunarTextColor;
   private String mSchemeText;
   private int mSchemeTextColor;
   private int mSchemeThemeColor;
   private int mSelectMode;
   Calendar mSelectedCalendar;
   Map<String, Calendar> mSelectedCalendars = new HashMap();
   Calendar mSelectedEndRangeCalendar;
   private int mSelectedLunarTextColor;
   Calendar mSelectedStartRangeCalendar;
   private int mSelectedTextColor;
   private int mSelectedThemeColor;
   CalendarView.OnViewChangeListener mViewChangeListener;
   private int mWeekBackground;
   private Class<?> mWeekBarClass;
   private String mWeekBarClassPath;
   private int mWeekBarHeight;
   CalendarView.OnWeekChangeListener mWeekChangeListener;
   private int mWeekLineBackground;
   private int mWeekLineMargin;
   private int mWeekStart;
   private int mWeekTextColor;
   private int mWeekTextSize;
   private Class<?> mWeekViewClass;
   private String mWeekViewClassPath;
   private boolean mWeekViewScrollable;
   CalendarView.OnYearChangeListener mYearChangeListener;
   private int mYearViewBackground;
   CalendarView.OnYearViewChangeListener mYearViewChangeListener;
   private Class<?> mYearViewClass;
   private String mYearViewClassPath;
   private int mYearViewCurDayTextColor;
   private int mYearViewDayTextColor;
   private int mYearViewDayTextSize;
   private int mYearViewMonthHeight;
   private int mYearViewMonthPaddingBottom;
   private int mYearViewMonthPaddingLeft;
   private int mYearViewMonthPaddingRight;
   private int mYearViewMonthPaddingTop;
   private int mYearViewMonthTextColor;
   private int mYearViewMonthTextSize;
   private int mYearViewPadding;
   private int mYearViewPaddingLeft;
   private int mYearViewPaddingRight;
   private int mYearViewSchemeTextColor;
   private boolean mYearViewScrollable;
   private int mYearViewSelectTextColor;
   private int mYearViewWeekHeight;
   private int mYearViewWeekTextColor;
   private int mYearViewWeekTextSize;
   private boolean preventLongPressedSelected;

   CalendarViewDelegate(Context var1, AttributeSet var2) {
      TypedArray var5 = var1.obtainStyledAttributes(var2, styleable.CalendarView);
      LunarCalendar.init(var1);
      this.mCalendarPadding = (int)var5.getDimension(styleable.CalendarView_calendar_padding, 0.0F);
      this.mCalendarPaddingLeft = (int)var5.getDimension(styleable.CalendarView_calendar_padding_left, 0.0F);
      this.mCalendarPaddingRight = (int)var5.getDimension(styleable.CalendarView_calendar_padding_right, 0.0F);
      int var3 = this.mCalendarPadding;
      if (var3 != 0) {
         this.mCalendarPaddingLeft = var3;
         this.mCalendarPaddingRight = var3;
      }

      this.mSchemeTextColor = var5.getColor(styleable.CalendarView_scheme_text_color, -1);
      this.mSchemeLunarTextColor = var5.getColor(styleable.CalendarView_scheme_lunar_text_color, -1973791);
      this.mSchemeThemeColor = var5.getColor(styleable.CalendarView_scheme_theme_color, 1355796431);
      this.mMonthViewClassPath = var5.getString(styleable.CalendarView_month_view);
      this.mYearViewClassPath = var5.getString(styleable.CalendarView_year_view);
      this.mWeekViewClassPath = var5.getString(styleable.CalendarView_week_view);
      this.mWeekBarClassPath = var5.getString(styleable.CalendarView_week_bar_view);
      this.mWeekTextSize = var5.getDimensionPixelSize(styleable.CalendarView_week_text_size, CalendarUtil.dipToPx(var1, 12.0F));
      this.mWeekBarHeight = (int)var5.getDimension(styleable.CalendarView_week_bar_height, (float)CalendarUtil.dipToPx(var1, 40.0F));
      this.mWeekLineMargin = (int)var5.getDimension(styleable.CalendarView_week_line_margin, (float)CalendarUtil.dipToPx(var1, 0.0F));
      String var4 = var5.getString(styleable.CalendarView_scheme_text);
      this.mSchemeText = var4;
      if (TextUtils.isEmpty(var4)) {
         this.mSchemeText = "记";
      }

      this.mMonthViewScrollable = var5.getBoolean(styleable.CalendarView_month_view_scrollable, true);
      this.mWeekViewScrollable = var5.getBoolean(styleable.CalendarView_week_view_scrollable, true);
      this.mYearViewScrollable = var5.getBoolean(styleable.CalendarView_year_view_scrollable, true);
      this.mDefaultCalendarSelectDay = var5.getInt(styleable.CalendarView_month_view_auto_select_day, 0);
      this.mMonthViewShowMode = var5.getInt(styleable.CalendarView_month_view_show_mode, 0);
      this.mWeekStart = var5.getInt(styleable.CalendarView_week_start_with, 1);
      this.mSelectMode = var5.getInt(styleable.CalendarView_select_mode, 0);
      this.mMaxMultiSelectSize = var5.getInt(styleable.CalendarView_max_multi_select_size, Integer.MAX_VALUE);
      this.mMinSelectRange = var5.getInt(styleable.CalendarView_min_select_range, -1);
      var3 = var5.getInt(styleable.CalendarView_max_select_range, -1);
      this.mMaxSelectRange = var3;
      this.setSelectRange(this.mMinSelectRange, var3);
      this.mWeekBackground = var5.getColor(styleable.CalendarView_week_background, -1);
      this.mWeekLineBackground = var5.getColor(styleable.CalendarView_week_line_background, 0);
      this.mYearViewBackground = var5.getColor(styleable.CalendarView_year_view_background, -1);
      this.mWeekTextColor = var5.getColor(styleable.CalendarView_week_text_color, -13421773);
      this.mCurDayTextColor = var5.getColor(styleable.CalendarView_current_day_text_color, -65536);
      this.mCurDayLunarTextColor = var5.getColor(styleable.CalendarView_current_day_lunar_text_color, -65536);
      this.mSelectedThemeColor = var5.getColor(styleable.CalendarView_selected_theme_color, 1355796431);
      this.mSelectedTextColor = var5.getColor(styleable.CalendarView_selected_text_color, -15658735);
      this.mSelectedLunarTextColor = var5.getColor(styleable.CalendarView_selected_lunar_text_color, -15658735);
      this.mCurrentMonthTextColor = var5.getColor(styleable.CalendarView_current_month_text_color, -15658735);
      this.mOtherMonthTextColor = var5.getColor(styleable.CalendarView_other_month_text_color, -1973791);
      this.mCurMonthLunarTextColor = var5.getColor(styleable.CalendarView_current_month_lunar_text_color, -1973791);
      this.mOtherMonthLunarTextColor = var5.getColor(styleable.CalendarView_other_month_lunar_text_color, -1973791);
      this.mMinYear = var5.getInt(styleable.CalendarView_min_year, 1971);
      this.mMaxYear = var5.getInt(styleable.CalendarView_max_year, 2055);
      this.mMinYearMonth = var5.getInt(styleable.CalendarView_min_year_month, 1);
      this.mMaxYearMonth = var5.getInt(styleable.CalendarView_max_year_month, 12);
      this.mMinYearDay = var5.getInt(styleable.CalendarView_min_year_day, 1);
      this.mMaxYearDay = var5.getInt(styleable.CalendarView_max_year_day, -1);
      this.mDayTextSize = var5.getDimensionPixelSize(styleable.CalendarView_day_text_size, CalendarUtil.dipToPx(var1, 16.0F));
      this.mLunarTextSize = var5.getDimensionPixelSize(styleable.CalendarView_lunar_text_size, CalendarUtil.dipToPx(var1, 10.0F));
      this.mCalendarItemHeight = (int)var5.getDimension(styleable.CalendarView_calendar_height, (float)CalendarUtil.dipToPx(var1, 56.0F));
      this.isFullScreenCalendar = var5.getBoolean(styleable.CalendarView_calendar_match_parent, false);
      this.mYearViewMonthTextSize = var5.getDimensionPixelSize(styleable.CalendarView_year_view_month_text_size, CalendarUtil.dipToPx(var1, 18.0F));
      this.mYearViewDayTextSize = var5.getDimensionPixelSize(styleable.CalendarView_year_view_day_text_size, CalendarUtil.dipToPx(var1, 7.0F));
      this.mYearViewMonthTextColor = var5.getColor(styleable.CalendarView_year_view_month_text_color, -15658735);
      this.mYearViewDayTextColor = var5.getColor(styleable.CalendarView_year_view_day_text_color, -15658735);
      this.mYearViewSchemeTextColor = var5.getColor(styleable.CalendarView_year_view_scheme_color, this.mSchemeThemeColor);
      this.mYearViewWeekTextColor = var5.getColor(styleable.CalendarView_year_view_week_text_color, -13421773);
      this.mYearViewCurDayTextColor = var5.getColor(styleable.CalendarView_year_view_current_day_text_color, this.mCurDayTextColor);
      this.mYearViewSelectTextColor = var5.getColor(styleable.CalendarView_year_view_select_text_color, -13421773);
      this.mYearViewWeekTextSize = var5.getDimensionPixelSize(styleable.CalendarView_year_view_week_text_size, CalendarUtil.dipToPx(var1, 8.0F));
      this.mYearViewMonthHeight = var5.getDimensionPixelSize(styleable.CalendarView_year_view_month_height, CalendarUtil.dipToPx(var1, 32.0F));
      this.mYearViewWeekHeight = var5.getDimensionPixelSize(styleable.CalendarView_year_view_week_height, CalendarUtil.dipToPx(var1, 0.0F));
      this.mYearViewPadding = (int)var5.getDimension(styleable.CalendarView_year_view_padding, (float)CalendarUtil.dipToPx(var1, 12.0F));
      this.mYearViewPaddingLeft = (int)var5.getDimension(styleable.CalendarView_year_view_padding_left, (float)CalendarUtil.dipToPx(var1, 12.0F));
      this.mYearViewPaddingRight = (int)var5.getDimension(styleable.CalendarView_year_view_padding_right, (float)CalendarUtil.dipToPx(var1, 12.0F));
      var3 = this.mYearViewPadding;
      if (var3 != 0) {
         this.mYearViewPaddingLeft = var3;
         this.mYearViewPaddingRight = var3;
      }

      this.mYearViewMonthPaddingTop = (int)var5.getDimension(styleable.CalendarView_year_view_month_padding_top, (float)CalendarUtil.dipToPx(var1, 4.0F));
      this.mYearViewMonthPaddingBottom = (int)var5.getDimension(styleable.CalendarView_year_view_month_padding_bottom, (float)CalendarUtil.dipToPx(var1, 4.0F));
      this.mYearViewMonthPaddingLeft = (int)var5.getDimension(styleable.CalendarView_year_view_month_padding_left, (float)CalendarUtil.dipToPx(var1, 4.0F));
      this.mYearViewMonthPaddingRight = (int)var5.getDimension(styleable.CalendarView_year_view_month_padding_right, (float)CalendarUtil.dipToPx(var1, 4.0F));
      if (this.mMinYear <= 1900) {
         this.mMinYear = 1900;
      }

      if (this.mMaxYear >= 2099) {
         this.mMaxYear = 2099;
      }

      var5.recycle();
      this.init();
   }

   private void init() {
      this.mCurrentDate = new Calendar();
      Date var1 = new Date();
      this.mCurrentDate.setYear(CalendarUtil.getDate("yyyy", var1));
      this.mCurrentDate.setMonth(CalendarUtil.getDate("MM", var1));
      this.mCurrentDate.setDay(CalendarUtil.getDate("dd", var1));
      this.mCurrentDate.setCurrentDay(true);
      LunarCalendar.setupLunarCalendar(this.mCurrentDate);
      this.setRange(this.mMinYear, this.mMinYearMonth, this.mMaxYear, this.mMaxYearMonth);

      Exception var10000;
      Class var16;
      boolean var10001;
      Exception var17;
      label123: {
         label122: {
            label121: {
               label127: {
                  try {
                     if (!TextUtils.isEmpty(this.mWeekBarClassPath)) {
                        break label127;
                     }
                  } catch (Exception var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label122;
                  }

                  var16 = WeekBar.class;

                  try {
                     this.mWeekBarClass = var16;
                     break label121;
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label122;
                  }
               }

               try {
                  var16 = Class.forName(this.mWeekBarClassPath);
               } catch (Exception var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label122;
               }
            }

            try {
               this.mWeekBarClass = var16;
               break label123;
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
            }
         }

         var17 = var10000;
         var17.printStackTrace();
      }

      label106: {
         label105: {
            label128: {
               label103: {
                  try {
                     if (TextUtils.isEmpty(this.mYearViewClassPath)) {
                        break label103;
                     }
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label105;
                  }

                  try {
                     var16 = Class.forName(this.mYearViewClassPath);
                     break label128;
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label105;
                  }
               }

               var16 = DefaultYearView.class;

               try {
                  this.mYearViewClass = var16;
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label105;
               }
            }

            try {
               this.mYearViewClass = var16;
               break label106;
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
            }
         }

         var17 = var10000;
         var17.printStackTrace();
      }

      label89: {
         label88: {
            label87: {
               label86: {
                  try {
                     if (!TextUtils.isEmpty(this.mMonthViewClassPath)) {
                        break label86;
                     }
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label88;
                  }

                  var16 = DefaultMonthView.class;
                  break label87;
               }

               try {
                  var16 = Class.forName(this.mMonthViewClassPath);
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label88;
               }
            }

            try {
               this.mMonthViewClass = var16;
               break label89;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
            }
         }

         var17 = var10000;
         var17.printStackTrace();
      }

      label74: {
         label73: {
            label72: {
               try {
                  if (!TextUtils.isEmpty(this.mWeekViewClassPath)) {
                     break label72;
                  }
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
                  break label74;
               }

               var16 = DefaultWeekView.class;
               break label73;
            }

            try {
               var16 = Class.forName(this.mWeekViewClassPath);
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
               break label74;
            }
         }

         try {
            this.mWeekViewClass = var16;
            return;
         } catch (Exception var2) {
            var10000 = var2;
            var10001 = false;
         }
      }

      var17 = var10000;
      var17.printStackTrace();
   }

   private void setRange(int var1, int var2, int var3, int var4) {
      this.mMinYear = var1;
      this.mMinYearMonth = var2;
      this.mMaxYear = var3;
      this.mMaxYearMonth = var4;
      if (var3 < this.mCurrentDate.getYear()) {
         this.mMaxYear = this.mCurrentDate.getYear();
      }

      if (this.mMaxYearDay == -1) {
         this.mMaxYearDay = CalendarUtil.getMonthDaysCount(this.mMaxYear, this.mMaxYearMonth);
      }

      this.mCurrentMonthViewItem = (this.mCurrentDate.getYear() - this.mMinYear) * 12 + this.mCurrentDate.getMonth() - this.mMinYearMonth;
   }

   final void addSchemes(Map<String, Calendar> var1) {
      if (var1 != null && var1.size() != 0) {
         if (this.mSchemeDatesMap == null) {
            this.mSchemeDatesMap = new HashMap();
         }

         Iterator var3 = var1.keySet().iterator();

         while(var3.hasNext()) {
            String var4 = (String)var3.next();
            this.mSchemeDatesMap.remove(var4);
            Calendar var2 = (Calendar)var1.get(var4);
            if (var2 != null) {
               this.mSchemeDatesMap.put(var4, var2);
            }
         }
      }

   }

   final void addSchemesFromMap(List<Calendar> var1) {
      Map var2 = this.mSchemeDatesMap;
      if (var2 != null && var2.size() != 0) {
         Iterator var4 = var1.iterator();

         while(var4.hasNext()) {
            Calendar var6 = (Calendar)var4.next();
            if (this.mSchemeDatesMap.containsKey(var6.toString())) {
               Calendar var3 = (Calendar)this.mSchemeDatesMap.get(var6.toString());
               if (var3 != null) {
                  String var5;
                  if (TextUtils.isEmpty(var3.getScheme())) {
                     var5 = this.getSchemeText();
                  } else {
                     var5 = var3.getScheme();
                  }

                  var6.setScheme(var5);
                  var6.setSchemeColor(var3.getSchemeColor());
                  var6.setSchemes(var3.getSchemes());
               }
            } else {
               var6.setScheme("");
               var6.setSchemeColor(0);
               var6.setSchemes((List)null);
            }
         }
      }

   }

   final void clearSelectRange() {
      this.mSelectedStartRangeCalendar = null;
      this.mSelectedEndRangeCalendar = null;
   }

   void clearSelectedScheme() {
      this.mSelectedCalendar.clearScheme();
   }

   Calendar createCurrentDate() {
      Calendar var1 = new Calendar();
      var1.setYear(this.mCurrentDate.getYear());
      var1.setWeek(this.mCurrentDate.getWeek());
      var1.setMonth(this.mCurrentDate.getMonth());
      var1.setDay(this.mCurrentDate.getDay());
      var1.setCurrentDay(true);
      LunarCalendar.setupLunarCalendar(var1);
      return var1;
   }

   int getCalendarItemHeight() {
      return this.mCalendarItemHeight;
   }

   int getCalendarPadding() {
      return this.mCalendarPadding;
   }

   int getCalendarPaddingLeft() {
      return this.mCalendarPaddingLeft;
   }

   int getCalendarPaddingRight() {
      return this.mCalendarPaddingRight;
   }

   int getCurDayLunarTextColor() {
      return this.mCurDayLunarTextColor;
   }

   int getCurDayTextColor() {
      return this.mCurDayTextColor;
   }

   Calendar getCurrentDay() {
      return this.mCurrentDate;
   }

   int getCurrentMonthLunarTextColor() {
      return this.mCurMonthLunarTextColor;
   }

   int getCurrentMonthTextColor() {
      return this.mCurrentMonthTextColor;
   }

   int getDayTextSize() {
      return this.mDayTextSize;
   }

   int getDefaultCalendarSelectDay() {
      return this.mDefaultCalendarSelectDay;
   }

   int getLunarTextSize() {
      return this.mLunarTextSize;
   }

   int getMaxMultiSelectSize() {
      return this.mMaxMultiSelectSize;
   }

   final Calendar getMaxRangeCalendar() {
      Calendar var1 = new Calendar();
      var1.setYear(this.mMaxYear);
      var1.setMonth(this.mMaxYearMonth);
      var1.setDay(this.mMaxYearDay);
      var1.setCurrentDay(var1.equals(this.mCurrentDate));
      LunarCalendar.setupLunarCalendar(var1);
      return var1;
   }

   int getMaxSelectRange() {
      return this.mMaxSelectRange;
   }

   int getMaxYear() {
      return this.mMaxYear;
   }

   int getMaxYearDay() {
      return this.mMaxYearDay;
   }

   int getMaxYearMonth() {
      return this.mMaxYearMonth;
   }

   final Calendar getMinRangeCalendar() {
      Calendar var1 = new Calendar();
      var1.setYear(this.mMinYear);
      var1.setMonth(this.mMinYearMonth);
      var1.setDay(this.mMinYearDay);
      var1.setCurrentDay(var1.equals(this.mCurrentDate));
      LunarCalendar.setupLunarCalendar(var1);
      return var1;
   }

   int getMinSelectRange() {
      return this.mMinSelectRange;
   }

   int getMinYear() {
      return this.mMinYear;
   }

   int getMinYearDay() {
      return this.mMinYearDay;
   }

   int getMinYearMonth() {
      return this.mMinYearMonth;
   }

   Class<?> getMonthViewClass() {
      return this.mMonthViewClass;
   }

   int getMonthViewShowMode() {
      return this.mMonthViewShowMode;
   }

   int getOtherMonthLunarTextColor() {
      return this.mOtherMonthLunarTextColor;
   }

   int getOtherMonthTextColor() {
      return this.mOtherMonthTextColor;
   }

   int getSchemeLunarTextColor() {
      return this.mSchemeLunarTextColor;
   }

   String getSchemeText() {
      return this.mSchemeText;
   }

   int getSchemeTextColor() {
      return this.mSchemeTextColor;
   }

   int getSchemeThemeColor() {
      return this.mSchemeThemeColor;
   }

   final List<Calendar> getSelectCalendarRange() {
      if (this.mSelectMode != 2) {
         return null;
      } else {
         ArrayList var6 = new ArrayList();
         if (this.mSelectedStartRangeCalendar != null && this.mSelectedEndRangeCalendar != null) {
            java.util.Calendar var5 = java.util.Calendar.getInstance();
            var5.set(this.mSelectedStartRangeCalendar.getYear(), this.mSelectedStartRangeCalendar.getMonth() - 1, this.mSelectedStartRangeCalendar.getDay());
            long var1 = var5.getTimeInMillis();
            var5.set(this.mSelectedEndRangeCalendar.getYear(), this.mSelectedEndRangeCalendar.getMonth() - 1, this.mSelectedEndRangeCalendar.getDay());

            for(long var3 = var5.getTimeInMillis(); var1 <= var3; var1 += 86400000L) {
               var5.setTimeInMillis(var1);
               Calendar var8 = new Calendar();
               var8.setYear(var5.get(1));
               var8.setMonth(var5.get(2) + 1);
               var8.setDay(var5.get(5));
               LunarCalendar.setupLunarCalendar(var8);
               this.updateCalendarScheme(var8);
               CalendarView.OnCalendarInterceptListener var7 = this.mCalendarInterceptListener;
               if (var7 == null || !var7.onCalendarIntercept(var8)) {
                  var6.add(var8);
               }
            }

            this.addSchemesFromMap(var6);
         }

         return var6;
      }
   }

   int getSelectMode() {
      return this.mSelectMode;
   }

   int getSelectedLunarTextColor() {
      return this.mSelectedLunarTextColor;
   }

   int getSelectedTextColor() {
      return this.mSelectedTextColor;
   }

   int getSelectedThemeColor() {
      return this.mSelectedThemeColor;
   }

   int getWeekBackground() {
      return this.mWeekBackground;
   }

   Class<?> getWeekBarClass() {
      return this.mWeekBarClass;
   }

   int getWeekBarHeight() {
      return this.mWeekBarHeight;
   }

   int getWeekLineBackground() {
      return this.mWeekLineBackground;
   }

   int getWeekLineMargin() {
      return this.mWeekLineMargin;
   }

   int getWeekStart() {
      return this.mWeekStart;
   }

   int getWeekTextColor() {
      return this.mWeekTextColor;
   }

   int getWeekTextSize() {
      return this.mWeekTextSize;
   }

   Class<?> getWeekViewClass() {
      return this.mWeekViewClass;
   }

   int getYearViewBackground() {
      return this.mYearViewBackground;
   }

   Class<?> getYearViewClass() {
      return this.mYearViewClass;
   }

   String getYearViewClassPath() {
      return this.mYearViewClassPath;
   }

   int getYearViewCurDayTextColor() {
      return this.mYearViewCurDayTextColor;
   }

   int getYearViewDayTextColor() {
      return this.mYearViewDayTextColor;
   }

   int getYearViewDayTextSize() {
      return this.mYearViewDayTextSize;
   }

   int getYearViewMonthHeight() {
      return this.mYearViewMonthHeight;
   }

   int getYearViewMonthPaddingBottom() {
      return this.mYearViewMonthPaddingBottom;
   }

   int getYearViewMonthPaddingLeft() {
      return this.mYearViewMonthPaddingLeft;
   }

   int getYearViewMonthPaddingRight() {
      return this.mYearViewMonthPaddingRight;
   }

   int getYearViewMonthPaddingTop() {
      return this.mYearViewMonthPaddingTop;
   }

   int getYearViewMonthTextColor() {
      return this.mYearViewMonthTextColor;
   }

   int getYearViewMonthTextSize() {
      return this.mYearViewMonthTextSize;
   }

   int getYearViewPadding() {
      return this.mYearViewPadding;
   }

   int getYearViewPaddingLeft() {
      return this.mYearViewPaddingLeft;
   }

   int getYearViewPaddingRight() {
      return this.mYearViewPaddingRight;
   }

   int getYearViewSchemeTextColor() {
      return this.mYearViewSchemeTextColor;
   }

   int getYearViewSelectTextColor() {
      return this.mYearViewSelectTextColor;
   }

   int getYearViewWeekHeight() {
      return this.mYearViewWeekHeight;
   }

   int getYearViewWeekTextColor() {
      return this.mYearViewWeekTextColor;
   }

   int getYearViewWeekTextSize() {
      return this.mYearViewWeekTextSize;
   }

   boolean isFullScreenCalendar() {
      return this.isFullScreenCalendar;
   }

   boolean isMonthViewScrollable() {
      return this.mMonthViewScrollable;
   }

   boolean isPreventLongPressedSelected() {
      return this.preventLongPressedSelected;
   }

   boolean isWeekViewScrollable() {
      return this.mWeekViewScrollable;
   }

   boolean isYearViewScrollable() {
      return this.mYearViewScrollable;
   }

   void setCalendarItemHeight(int var1) {
      this.mCalendarItemHeight = var1;
   }

   void setCalendarPadding(int var1) {
      this.mCalendarPadding = var1;
      this.mCalendarPaddingLeft = var1;
      this.mCalendarPaddingRight = var1;
   }

   void setCalendarPaddingLeft(int var1) {
      this.mCalendarPaddingLeft = var1;
   }

   void setCalendarPaddingRight(int var1) {
      this.mCalendarPaddingRight = var1;
   }

   void setDefaultCalendarSelectDay(int var1) {
      this.mDefaultCalendarSelectDay = var1;
   }

   void setMaxMultiSelectSize(int var1) {
      this.mMaxMultiSelectSize = var1;
   }

   void setMonthViewClass(Class<?> var1) {
      this.mMonthViewClass = var1;
   }

   void setMonthViewScrollable(boolean var1) {
      this.mMonthViewScrollable = var1;
   }

   void setMonthViewShowMode(int var1) {
      this.mMonthViewShowMode = var1;
   }

   void setPreventLongPressedSelected(boolean var1) {
      this.preventLongPressedSelected = var1;
   }

   void setRange(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.mMinYear = var1;
      this.mMinYearMonth = var2;
      this.mMinYearDay = var3;
      this.mMaxYear = var4;
      this.mMaxYearMonth = var5;
      this.mMaxYearDay = var6;
      if (var6 == -1) {
         this.mMaxYearDay = CalendarUtil.getMonthDaysCount(var4, var5);
      }

      this.mCurrentMonthViewItem = (this.mCurrentDate.getYear() - this.mMinYear) * 12 + this.mCurrentDate.getMonth() - this.mMinYearMonth;
   }

   void setSchemeColor(int var1, int var2, int var3) {
      this.mSchemeThemeColor = var1;
      this.mSchemeTextColor = var2;
      this.mSchemeLunarTextColor = var3;
   }

   void setSelectColor(int var1, int var2, int var3) {
      this.mSelectedThemeColor = var1;
      this.mSelectedTextColor = var2;
      this.mSelectedLunarTextColor = var3;
   }

   void setSelectMode(int var1) {
      this.mSelectMode = var1;
   }

   final void setSelectRange(int var1, int var2) {
      if (var1 > var2 && var2 > 0) {
         this.mMaxSelectRange = var1;
         this.mMinSelectRange = var1;
      } else {
         if (var1 <= 0) {
            this.mMinSelectRange = -1;
         } else {
            this.mMinSelectRange = var1;
         }

         if (var2 <= 0) {
            this.mMaxSelectRange = -1;
         } else {
            this.mMaxSelectRange = var2;
         }

      }
   }

   void setTextColor(int var1, int var2, int var3, int var4, int var5) {
      this.mCurDayTextColor = var1;
      this.mOtherMonthTextColor = var3;
      this.mCurrentMonthTextColor = var2;
      this.mCurMonthLunarTextColor = var4;
      this.mOtherMonthLunarTextColor = var5;
   }

   void setThemeColor(int var1, int var2) {
      this.mSelectedThemeColor = var1;
      this.mSchemeThemeColor = var2;
   }

   void setWeekBarClass(Class<?> var1) {
      this.mWeekBarClass = var1;
   }

   void setWeekStart(int var1) {
      this.mWeekStart = var1;
   }

   void setWeekViewClass(Class<?> var1) {
      this.mWeekViewClass = var1;
   }

   void setWeekViewScrollable(boolean var1) {
      this.mWeekViewScrollable = var1;
   }

   void setYearViewScrollable(boolean var1) {
      this.mYearViewScrollable = var1;
   }

   void setYearViewTextColor(int var1, int var2, int var3) {
      this.mYearViewMonthTextColor = var1;
      this.mYearViewDayTextColor = var2;
      this.mYearViewSchemeTextColor = var3;
   }

   final void updateCalendarScheme(Calendar var1) {
      if (var1 != null) {
         Map var2 = this.mSchemeDatesMap;
         if (var2 != null && var2.size() != 0) {
            String var3 = var1.toString();
            if (this.mSchemeDatesMap.containsKey(var3)) {
               var1.mergeScheme((Calendar)this.mSchemeDatesMap.get(var3), this.getSchemeText());
            }
         }

      }
   }

   void updateCurrentDay() {
      Date var1 = new Date();
      this.mCurrentDate.setYear(CalendarUtil.getDate("yyyy", var1));
      this.mCurrentDate.setMonth(CalendarUtil.getDate("MM", var1));
      this.mCurrentDate.setDay(CalendarUtil.getDate("dd", var1));
      LunarCalendar.setupLunarCalendar(this.mCurrentDate);
   }

   final void updateSelectCalendarScheme() {
      Map var1 = this.mSchemeDatesMap;
      if (var1 != null && var1.size() > 0) {
         String var2 = this.mSelectedCalendar.toString();
         if (this.mSchemeDatesMap.containsKey(var2)) {
            Calendar var3 = (Calendar)this.mSchemeDatesMap.get(var2);
            this.mSelectedCalendar.mergeScheme(var3, this.getSchemeText());
         }
      } else {
         this.clearSelectedScheme();
      }

   }
}
