package com.haibin.calendarview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import java.util.ArrayList;
import java.util.List;

abstract class BaseRecyclerAdapter<T> extends RecyclerView.Adapter {
   Context mContext;
   LayoutInflater mInflater;
   private List<T> mItems;
   private OnClickListener onClickListener;
   private OnItemClickListener onItemClickListener;

   BaseRecyclerAdapter(Context var1) {
      this.mContext = var1;
      this.mItems = new ArrayList();
      this.mInflater = LayoutInflater.from(var1);
      this.onClickListener = new OnClickListener(this) {
         final BaseRecyclerAdapter this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(int var1, long var2) {
            if (this.this$0.onItemClickListener != null) {
               this.this$0.onItemClickListener.onItemClick(var1, var2);
            }

         }
      };
   }

   void addAll(List<T> var1) {
      if (var1 != null && var1.size() > 0) {
         this.mItems.addAll(var1);
         this.notifyItemRangeInserted(this.mItems.size(), var1.size());
      }

   }

   final void addItem(T var1) {
      if (var1 != null) {
         this.mItems.add(var1);
         this.notifyItemChanged(this.mItems.size());
      }

   }

   final T getItem(int var1) {
      return var1 >= 0 && var1 < this.mItems.size() ? this.mItems.get(var1) : null;
   }

   public int getItemCount() {
      return this.mItems.size();
   }

   final List<T> getItems() {
      return this.mItems;
   }

   public void onBindViewHolder(RecyclerView.ViewHolder var1, int var2) {
      this.onBindViewHolder(var1, this.mItems.get(var2), var2);
   }

   abstract void onBindViewHolder(RecyclerView.ViewHolder var1, T var2, int var3);

   abstract RecyclerView.ViewHolder onCreateDefaultViewHolder(ViewGroup var1, int var2);

   public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
      RecyclerView.ViewHolder var3 = this.onCreateDefaultViewHolder(var1, var2);
      if (var3 != null) {
         var3.itemView.setTag(var3);
         var3.itemView.setOnClickListener(this.onClickListener);
      }

      return var3;
   }

   void setOnItemClickListener(OnItemClickListener var1) {
      this.onItemClickListener = var1;
   }

   abstract static class OnClickListener implements View.OnClickListener {
      public abstract void onClick(int var1, long var2);

      public void onClick(View var1) {
         RecyclerView.ViewHolder var2 = (RecyclerView.ViewHolder)var1.getTag();
         this.onClick(var2.getAdapterPosition(), var2.getItemId());
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      }
   }

   interface OnItemClickListener {
      void onItemClick(int var1, long var2);
   }
}
