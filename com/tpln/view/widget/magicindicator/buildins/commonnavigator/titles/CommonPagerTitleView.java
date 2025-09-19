package com.tpln.view.widget.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView;

public class CommonPagerTitleView extends FrameLayout implements IMeasurablePagerTitleView {
   private ContentPositionDataProvider mContentPositionDataProvider;
   private OnPagerTitleChangeListener mOnPagerTitleChangeListener;

   public CommonPagerTitleView(Context var1) {
      super(var1);
   }

   public int getContentBottom() {
      ContentPositionDataProvider var1 = this.mContentPositionDataProvider;
      return var1 != null ? var1.getContentBottom() : this.getBottom();
   }

   public int getContentLeft() {
      ContentPositionDataProvider var1 = this.mContentPositionDataProvider;
      return var1 != null ? var1.getContentLeft() : this.getLeft();
   }

   public ContentPositionDataProvider getContentPositionDataProvider() {
      return this.mContentPositionDataProvider;
   }

   public int getContentRight() {
      ContentPositionDataProvider var1 = this.mContentPositionDataProvider;
      return var1 != null ? var1.getContentRight() : this.getRight();
   }

   public int getContentTop() {
      ContentPositionDataProvider var1 = this.mContentPositionDataProvider;
      return var1 != null ? var1.getContentTop() : this.getTop();
   }

   public OnPagerTitleChangeListener getOnPagerTitleChangeListener() {
      return this.mOnPagerTitleChangeListener;
   }

   public void onDeselected(int var1, int var2) {
      OnPagerTitleChangeListener var3 = this.mOnPagerTitleChangeListener;
      if (var3 != null) {
         var3.onDeselected(var1, var2);
      }

   }

   public void onEnter(int var1, int var2, float var3, boolean var4) {
      OnPagerTitleChangeListener var5 = this.mOnPagerTitleChangeListener;
      if (var5 != null) {
         var5.onEnter(var1, var2, var3, var4);
      }

   }

   public void onLeave(int var1, int var2, float var3, boolean var4) {
      OnPagerTitleChangeListener var5 = this.mOnPagerTitleChangeListener;
      if (var5 != null) {
         var5.onLeave(var1, var2, var3, var4);
      }

   }

   public void onSelected(int var1, int var2) {
      OnPagerTitleChangeListener var3 = this.mOnPagerTitleChangeListener;
      if (var3 != null) {
         var3.onSelected(var1, var2);
      }

   }

   public void setContentPositionDataProvider(ContentPositionDataProvider var1) {
      this.mContentPositionDataProvider = var1;
   }

   public void setContentView(int var1) {
      this.setContentView(LayoutInflater.from(this.getContext()).inflate(var1, (ViewGroup)null), (FrameLayout.LayoutParams)null);
   }

   public void setContentView(View var1) {
      this.setContentView(var1, (FrameLayout.LayoutParams)null);
   }

   public void setContentView(View var1, FrameLayout.LayoutParams var2) {
      this.removeAllViews();
      if (var1 != null) {
         FrameLayout.LayoutParams var3 = var2;
         if (var2 == null) {
            var3 = new FrameLayout.LayoutParams(-1, -1);
         }

         this.addView(var1, var3);
      }

   }

   public void setOnPagerTitleChangeListener(OnPagerTitleChangeListener var1) {
      this.mOnPagerTitleChangeListener = var1;
   }

   public interface ContentPositionDataProvider {
      int getContentBottom();

      int getContentLeft();

      int getContentRight();

      int getContentTop();
   }

   public interface OnPagerTitleChangeListener {
      void onDeselected(int var1, int var2);

      void onEnter(int var1, int var2, float var3, boolean var4);

      void onLeave(int var1, int var2, float var3, boolean var4);

      void onSelected(int var1, int var2);
   }
}
