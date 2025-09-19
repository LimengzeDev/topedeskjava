package com.haibin.calendarview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

public final class YearRecyclerView extends RecyclerView {
   private YearViewAdapter mAdapter;
   private CalendarViewDelegate mDelegate;
   private OnMonthSelectedListener mListener;

   public YearRecyclerView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public YearRecyclerView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mAdapter = new YearViewAdapter(var1);
      this.setLayoutManager(new GridLayoutManager(var1, 3));
      this.setAdapter(this.mAdapter);
      this.mAdapter.setOnItemClickListener(new BaseRecyclerAdapter.OnItemClickListener(this) {
         final YearRecyclerView this$0;

         {
            this.this$0 = var1;
         }

         public void onItemClick(int var1, long var2) {
            if (this.this$0.mListener != null && this.this$0.mDelegate != null) {
               Month var4 = (Month)this.this$0.mAdapter.getItem(var1);
               if (var4 == null) {
                  return;
               }

               if (!CalendarUtil.isMonthInRange(var4.getYear(), var4.getMonth(), this.this$0.mDelegate.getMinYear(), this.this$0.mDelegate.getMinYearMonth(), this.this$0.mDelegate.getMaxYear(), this.this$0.mDelegate.getMaxYearMonth())) {
                  return;
               }

               this.this$0.mListener.onMonthSelected(var4.getYear(), var4.getMonth());
               if (this.this$0.mDelegate.mYearViewChangeListener != null) {
                  this.this$0.mDelegate.mYearViewChangeListener.onYearViewChange(true);
               }
            }

         }
      });
   }

   final void init(int var1) {
      java.util.Calendar var5 = java.util.Calendar.getInstance();

      for(int var2 = 1; var2 <= 12; ++var2) {
         var5.set(var1, var2 - 1, 1);
         int var3 = CalendarUtil.getMonthDaysCount(var1, var2);
         Month var4 = new Month();
         var4.setDiff(CalendarUtil.getMonthViewStartDiff(var1, var2, this.mDelegate.getWeekStart()));
         var4.setCount(var3);
         var4.setMonth(var2);
         var4.setYear(var1);
         this.mAdapter.addItem(var4);
      }

   }

   void notifyAdapterDataSetChanged() {
      if (this.getAdapter() != null) {
         this.getAdapter().notifyDataSetChanged();
      }
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      var2 = MeasureSpec.getSize(var2);
      var1 = MeasureSpec.getSize(var1);
      this.mAdapter.setYearViewSize(var1 / 3, var2 / 4);
   }

   final void setOnMonthSelectedListener(OnMonthSelectedListener var1) {
      this.mListener = var1;
   }

   final void setup(CalendarViewDelegate var1) {
      this.mDelegate = var1;
      this.mAdapter.setup(var1);
   }

   final void updateStyle() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         YearView var2 = (YearView)this.getChildAt(var1);
         var2.updateStyle();
         var2.invalidate();
      }

   }

   final void updateWeekStart() {
      Iterator var1 = this.mAdapter.getItems().iterator();

      while(var1.hasNext()) {
         Month var2 = (Month)var1.next();
         var2.setDiff(CalendarUtil.getMonthViewStartDiff(var2.getYear(), var2.getMonth(), this.mDelegate.getWeekStart()));
      }

   }

   interface OnMonthSelectedListener {
      void onMonthSelected(int var1, int var2);
   }
}
