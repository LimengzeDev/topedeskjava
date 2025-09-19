package com.haibin.calendarview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

final class YearViewAdapter extends BaseRecyclerAdapter<Month> {
   private CalendarViewDelegate mDelegate;
   private int mItemHeight;
   private int mItemWidth;

   YearViewAdapter(Context var1) {
      super(var1);
   }

   void onBindViewHolder(RecyclerView.ViewHolder var1, Month var2, int var3) {
      YearView var4 = ((YearViewHolder)var1).mYearView;
      var4.init(var2.getYear(), var2.getMonth());
      var4.measureSize(this.mItemWidth, this.mItemHeight);
   }

   RecyclerView.ViewHolder onCreateDefaultViewHolder(ViewGroup var1, int var2) {
      Object var4;
      if (TextUtils.isEmpty(this.mDelegate.getYearViewClassPath())) {
         var4 = new DefaultYearView(this.mContext);
      } else {
         try {
            var4 = (YearView)this.mDelegate.getYearViewClass().getConstructor(Context.class).newInstance(this.mContext);
         } catch (Exception var3) {
            var3.printStackTrace();
            var4 = new DefaultYearView(this.mContext);
         }
      }

      ((YearView)var4).setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
      return new YearViewHolder((View)var4, this.mDelegate);
   }

   final void setYearViewSize(int var1, int var2) {
      this.mItemWidth = var1;
      this.mItemHeight = var2;
   }

   final void setup(CalendarViewDelegate var1) {
      this.mDelegate = var1;
   }

   private static class YearViewHolder extends RecyclerView.ViewHolder {
      YearView mYearView;

      YearViewHolder(View var1, CalendarViewDelegate var2) {
         super(var1);
         YearView var3 = (YearView)var1;
         this.mYearView = var3;
         var3.setup(var2);
      }
   }
}
