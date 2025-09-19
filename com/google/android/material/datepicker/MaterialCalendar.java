package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.core.util.Pair;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

public final class MaterialCalendar<S> extends PickerFragment<S> {
   private static final String CALENDAR_CONSTRAINTS_KEY = "CALENDAR_CONSTRAINTS_KEY";
   private static final String CURRENT_MONTH_KEY = "CURRENT_MONTH_KEY";
   private static final String GRID_SELECTOR_KEY = "GRID_SELECTOR_KEY";
   static final Object MONTHS_VIEW_GROUP_TAG = "MONTHS_VIEW_GROUP_TAG";
   static final Object NAVIGATION_NEXT_TAG = "NAVIGATION_NEXT_TAG";
   static final Object NAVIGATION_PREV_TAG = "NAVIGATION_PREV_TAG";
   static final Object SELECTOR_TOGGLE_TAG = "SELECTOR_TOGGLE_TAG";
   private static final int SMOOTH_SCROLL_MAX = 3;
   private static final String THEME_RES_ID_KEY = "THEME_RES_ID_KEY";
   private CalendarConstraints calendarConstraints;
   private CalendarSelector calendarSelector;
   private CalendarStyle calendarStyle;
   private Month current;
   private DateSelector<S> dateSelector;
   private View dayFrame;
   private RecyclerView recyclerView;
   private int themeResId;
   private View yearFrame;
   private RecyclerView yearSelector;

   private void addActionsToMonthNavigation(View var1, MonthsPagerAdapter var2) {
      MaterialButton var3 = (MaterialButton)var1.findViewById(R.id.month_navigation_fragment_toggle);
      var3.setTag(SELECTOR_TOGGLE_TAG);
      ViewCompat.setAccessibilityDelegate(var3, new AccessibilityDelegateCompat(this) {
         final MaterialCalendar this$0;

         {
            this.this$0 = var1;
         }

         public void onInitializeAccessibilityNodeInfo(View var1, AccessibilityNodeInfoCompat var2) {
            super.onInitializeAccessibilityNodeInfo(var1, var2);
            String var3;
            if (this.this$0.dayFrame.getVisibility() == 0) {
               var3 = this.this$0.getString(R.string.mtrl_picker_toggle_to_year_selection);
            } else {
               var3 = this.this$0.getString(R.string.mtrl_picker_toggle_to_day_selection);
            }

            var2.setHintText(var3);
         }
      });
      MaterialButton var4 = (MaterialButton)var1.findViewById(R.id.month_navigation_previous);
      var4.setTag(NAVIGATION_PREV_TAG);
      MaterialButton var5 = (MaterialButton)var1.findViewById(R.id.month_navigation_next);
      var5.setTag(NAVIGATION_NEXT_TAG);
      this.yearFrame = var1.findViewById(R.id.mtrl_calendar_year_selector_frame);
      this.dayFrame = var1.findViewById(R.id.mtrl_calendar_day_selector_frame);
      this.setSelector(MaterialCalendar.CalendarSelector.DAY);
      var3.setText(this.current.getLongName(var1.getContext()));
      this.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener(this, var2, var3) {
         final MaterialCalendar this$0;
         final MaterialButton val$monthDropSelect;
         final MonthsPagerAdapter val$monthsPagerAdapter;

         {
            this.this$0 = var1;
            this.val$monthsPagerAdapter = var2;
            this.val$monthDropSelect = var3;
         }

         public void onScrollStateChanged(RecyclerView var1, int var2) {
            if (var2 == 0) {
               CharSequence var3 = this.val$monthDropSelect.getText();
               if (VERSION.SDK_INT >= 16) {
                  var1.announceForAccessibility(var3);
               } else {
                  var1.sendAccessibilityEvent(2048);
               }
            }

         }

         public void onScrolled(RecyclerView var1, int var2, int var3) {
            if (var2 < 0) {
               var2 = this.this$0.getLayoutManager().findFirstVisibleItemPosition();
            } else {
               var2 = this.this$0.getLayoutManager().findLastVisibleItemPosition();
            }

            this.this$0.current = this.val$monthsPagerAdapter.getPageMonth(var2);
            this.val$monthDropSelect.setText(this.val$monthsPagerAdapter.getPageTitle(var2));
         }
      });
      var3.setOnClickListener(new View.OnClickListener(this) {
         final MaterialCalendar this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.toggleVisibleSelector();
         }
      });
      var5.setOnClickListener(new View.OnClickListener(this, var2) {
         final MaterialCalendar this$0;
         final MonthsPagerAdapter val$monthsPagerAdapter;

         {
            this.this$0 = var1;
            this.val$monthsPagerAdapter = var2;
         }

         public void onClick(View var1) {
            int var2 = this.this$0.getLayoutManager().findFirstVisibleItemPosition() + 1;
            if (var2 < this.this$0.recyclerView.getAdapter().getItemCount()) {
               this.this$0.setCurrentMonth(this.val$monthsPagerAdapter.getPageMonth(var2));
            }

         }
      });
      var4.setOnClickListener(new View.OnClickListener(this, var2) {
         final MaterialCalendar this$0;
         final MonthsPagerAdapter val$monthsPagerAdapter;

         {
            this.this$0 = var1;
            this.val$monthsPagerAdapter = var2;
         }

         public void onClick(View var1) {
            int var2 = this.this$0.getLayoutManager().findLastVisibleItemPosition() - 1;
            if (var2 >= 0) {
               this.this$0.setCurrentMonth(this.val$monthsPagerAdapter.getPageMonth(var2));
            }

         }
      });
   }

   private RecyclerView.ItemDecoration createItemDecoration() {
      return new RecyclerView.ItemDecoration(this) {
         private final Calendar endItem;
         private final Calendar startItem;
         final MaterialCalendar this$0;

         {
            this.this$0 = var1;
            this.startItem = UtcDates.getUtcCalendar();
            this.endItem = UtcDates.getUtcCalendar();
         }

         public void onDraw(Canvas var1, RecyclerView var2, RecyclerView.State var3) {
            if (var2.getAdapter() instanceof YearGridAdapter && var2.getLayoutManager() instanceof GridLayoutManager) {
               YearGridAdapter var14 = (YearGridAdapter)var2.getAdapter();
               GridLayoutManager var18 = (GridLayoutManager)var2.getLayoutManager();
               Iterator var13 = this.this$0.dateSelector.getSelectedRanges().iterator();

               while(true) {
                  Pair var15;
                  do {
                     do {
                        if (!var13.hasNext()) {
                           return;
                        }

                        var15 = (Pair)var13.next();
                     } while(var15.first == null);
                  } while(var15.second == null);

                  this.startItem.setTimeInMillis((Long)var15.first);
                  this.endItem.setTimeInMillis((Long)var15.second);
                  int var5 = var14.getPositionForYear(this.startItem.get(1));
                  int var4 = var14.getPositionForYear(this.endItem.get(1));
                  View var19 = var18.findViewByPosition(var5);
                  View var17 = var18.findViewByPosition(var4);
                  int var7 = var5 / var18.getSpanCount();
                  int var8 = var4 / var18.getSpanCount();

                  for(var4 = var7; var4 <= var8; ++var4) {
                     View var16 = var18.findViewByPosition(var18.getSpanCount() * var4);
                     if (var16 != null) {
                        int var12 = var16.getTop();
                        int var9 = this.this$0.calendarStyle.year.getTopInset();
                        int var11 = var16.getBottom();
                        int var10 = this.this$0.calendarStyle.year.getBottomInset();
                        if (var4 == var7) {
                           var5 = var19.getLeft() + var19.getWidth() / 2;
                        } else {
                           var5 = 0;
                        }

                        int var6;
                        if (var4 == var8) {
                           var6 = var17.getLeft() + var17.getWidth() / 2;
                        } else {
                           var6 = var2.getWidth();
                        }

                        var1.drawRect((float)var5, (float)(var12 + var9), (float)var6, (float)(var11 - var10), this.this$0.calendarStyle.rangeFill);
                     }
                  }
               }
            }
         }
      };
   }

   static int getDayHeight(Context var0) {
      return var0.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height);
   }

   public static <T> MaterialCalendar<T> newInstance(DateSelector<T> var0, int var1, CalendarConstraints var2) {
      MaterialCalendar var4 = new MaterialCalendar();
      Bundle var3 = new Bundle();
      var3.putInt("THEME_RES_ID_KEY", var1);
      var3.putParcelable("GRID_SELECTOR_KEY", var0);
      var3.putParcelable("CALENDAR_CONSTRAINTS_KEY", var2);
      var3.putParcelable("CURRENT_MONTH_KEY", var2.getOpenAt());
      var4.setArguments(var3);
      return var4;
   }

   private void postSmoothRecyclerViewScroll(int var1) {
      this.recyclerView.post(new Runnable(this, var1) {
         final MaterialCalendar this$0;
         final int val$position;

         {
            this.this$0 = var1;
            this.val$position = var2;
         }

         public void run() {
            this.this$0.recyclerView.smoothScrollToPosition(this.val$position);
         }
      });
   }

   public boolean addOnSelectionChangedListener(OnSelectionChangedListener<S> var1) {
      return super.addOnSelectionChangedListener(var1);
   }

   CalendarConstraints getCalendarConstraints() {
      return this.calendarConstraints;
   }

   CalendarStyle getCalendarStyle() {
      return this.calendarStyle;
   }

   Month getCurrentMonth() {
      return this.current;
   }

   public DateSelector<S> getDateSelector() {
      return this.dateSelector;
   }

   LinearLayoutManager getLayoutManager() {
      return (LinearLayoutManager)this.recyclerView.getLayoutManager();
   }

   public void onCreate(Bundle var1) {
      super.onCreate(var1);
      Bundle var2 = var1;
      if (var1 == null) {
         var2 = this.getArguments();
      }

      this.themeResId = var2.getInt("THEME_RES_ID_KEY");
      this.dateSelector = (DateSelector)var2.getParcelable("GRID_SELECTOR_KEY");
      this.calendarConstraints = (CalendarConstraints)var2.getParcelable("CALENDAR_CONSTRAINTS_KEY");
      this.current = (Month)var2.getParcelable("CURRENT_MONTH_KEY");
   }

   public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
      ContextThemeWrapper var11 = new ContextThemeWrapper(this.getContext(), this.themeResId);
      this.calendarStyle = new CalendarStyle(var11);
      var1 = var1.cloneInContext(var11);
      Month var6 = this.calendarConstraints.getStart();
      int var4;
      byte var5;
      if (MaterialDatePicker.isFullscreen(var11)) {
         var4 = R.layout.mtrl_calendar_vertical;
         var5 = 1;
      } else {
         var4 = R.layout.mtrl_calendar_horizontal;
         var5 = 0;
      }

      View var7 = var1.inflate(var4, var2, false);
      GridView var8 = (GridView)var7.findViewById(R.id.mtrl_calendar_days_of_week);
      ViewCompat.setAccessibilityDelegate(var8, new AccessibilityDelegateCompat(this) {
         final MaterialCalendar this$0;

         {
            this.this$0 = var1;
         }

         public void onInitializeAccessibilityNodeInfo(View var1, AccessibilityNodeInfoCompat var2) {
            super.onInitializeAccessibilityNodeInfo(var1, var2);
            var2.setCollectionInfo((Object)null);
         }
      });
      var8.setAdapter(new DaysOfWeekAdapter());
      var8.setNumColumns(var6.daysInWeek);
      var8.setEnabled(false);
      this.recyclerView = (RecyclerView)var7.findViewById(R.id.mtrl_calendar_months);
      SmoothCalendarLayoutManager var9 = new SmoothCalendarLayoutManager(this, this.getContext(), var5, false, var5) {
         final MaterialCalendar this$0;
         final int val$orientation;

         {
            this.this$0 = var1;
            this.val$orientation = var5;
         }

         protected void calculateExtraLayoutSpace(RecyclerView.State var1, int[] var2) {
            if (this.val$orientation == 0) {
               var2[0] = this.this$0.recyclerView.getWidth();
               var2[1] = this.this$0.recyclerView.getWidth();
            } else {
               var2[0] = this.this$0.recyclerView.getHeight();
               var2[1] = this.this$0.recyclerView.getHeight();
            }

         }
      };
      this.recyclerView.setLayoutManager(var9);
      this.recyclerView.setTag(MONTHS_VIEW_GROUP_TAG);
      MonthsPagerAdapter var10 = new MonthsPagerAdapter(var11, this.dateSelector, this.calendarConstraints, new OnDayClickListener(this) {
         final MaterialCalendar this$0;

         {
            this.this$0 = var1;
         }

         public void onDayClick(long var1) {
            if (this.this$0.calendarConstraints.getDateValidator().isValid(var1)) {
               this.this$0.dateSelector.select(var1);
               Iterator var3 = this.this$0.onSelectionChangedListeners.iterator();

               while(var3.hasNext()) {
                  ((OnSelectionChangedListener)var3.next()).onSelectionChanged(this.this$0.dateSelector.getSelection());
               }

               this.this$0.recyclerView.getAdapter().notifyDataSetChanged();
               if (this.this$0.yearSelector != null) {
                  this.this$0.yearSelector.getAdapter().notifyDataSetChanged();
               }
            }

         }
      });
      this.recyclerView.setAdapter(var10);
      var4 = var11.getResources().getInteger(R.integer.mtrl_calendar_year_selector_span);
      RecyclerView var12 = (RecyclerView)var7.findViewById(R.id.mtrl_calendar_year_selector_frame);
      this.yearSelector = var12;
      if (var12 != null) {
         var12.setHasFixedSize(true);
         this.yearSelector.setLayoutManager(new GridLayoutManager(var11, var4, 1, false));
         this.yearSelector.setAdapter(new YearGridAdapter(this));
         this.yearSelector.addItemDecoration(this.createItemDecoration());
      }

      if (var7.findViewById(R.id.month_navigation_fragment_toggle) != null) {
         this.addActionsToMonthNavigation(var7, var10);
      }

      if (!MaterialDatePicker.isFullscreen(var11)) {
         (new PagerSnapHelper()).attachToRecyclerView(this.recyclerView);
      }

      this.recyclerView.scrollToPosition(var10.getPosition(this.current));
      return var7;
   }

   public void onSaveInstanceState(Bundle var1) {
      super.onSaveInstanceState(var1);
      var1.putInt("THEME_RES_ID_KEY", this.themeResId);
      var1.putParcelable("GRID_SELECTOR_KEY", this.dateSelector);
      var1.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.calendarConstraints);
      var1.putParcelable("CURRENT_MONTH_KEY", this.current);
   }

   void setCurrentMonth(Month var1) {
      MonthsPagerAdapter var6 = (MonthsPagerAdapter)this.recyclerView.getAdapter();
      int var4 = var6.getPosition(var1);
      int var5 = var4 - var6.getPosition(this.current);
      int var2 = Math.abs(var5);
      boolean var3 = true;
      boolean var7;
      if (var2 > 3) {
         var7 = true;
      } else {
         var7 = false;
      }

      if (var5 <= 0) {
         var3 = false;
      }

      this.current = var1;
      if (var7 && var3) {
         this.recyclerView.scrollToPosition(var4 - 3);
         this.postSmoothRecyclerViewScroll(var4);
      } else if (var7) {
         this.recyclerView.scrollToPosition(var4 + 3);
         this.postSmoothRecyclerViewScroll(var4);
      } else {
         this.postSmoothRecyclerViewScroll(var4);
      }

   }

   void setSelector(CalendarSelector var1) {
      this.calendarSelector = var1;
      if (var1 == MaterialCalendar.CalendarSelector.YEAR) {
         this.yearSelector.getLayoutManager().scrollToPosition(((YearGridAdapter)this.yearSelector.getAdapter()).getPositionForYear(this.current.year));
         this.yearFrame.setVisibility(0);
         this.dayFrame.setVisibility(8);
      } else if (var1 == MaterialCalendar.CalendarSelector.DAY) {
         this.yearFrame.setVisibility(8);
         this.dayFrame.setVisibility(0);
         this.setCurrentMonth(this.current);
      }

   }

   void toggleVisibleSelector() {
      if (this.calendarSelector == MaterialCalendar.CalendarSelector.YEAR) {
         this.setSelector(MaterialCalendar.CalendarSelector.DAY);
      } else if (this.calendarSelector == MaterialCalendar.CalendarSelector.DAY) {
         this.setSelector(MaterialCalendar.CalendarSelector.YEAR);
      }

   }

   static enum CalendarSelector {
      private static final CalendarSelector[] $VALUES;
      DAY,
      YEAR;

      static {
         CalendarSelector var1 = new CalendarSelector("DAY", 0);
         DAY = var1;
         CalendarSelector var0 = new CalendarSelector("YEAR", 1);
         YEAR = var0;
         $VALUES = new CalendarSelector[]{var1, var0};
      }
   }

   interface OnDayClickListener {
      void onDayClick(long var1);
   }
}
