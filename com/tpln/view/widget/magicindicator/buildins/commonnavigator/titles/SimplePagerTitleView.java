package com.tpln.view.widget.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tpln.view.widget.magicindicator.buildins.UIUtil;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView;

public class SimplePagerTitleView extends TextView implements IMeasurablePagerTitleView {
   protected int mNormalColor;
   protected int mSelectedColor;

   public SimplePagerTitleView(Context var1) {
      super(var1, (AttributeSet)null);
      this.init(var1);
   }

   private void init(Context var1) {
      this.setGravity(17);
      int var2 = UIUtil.dip2px(var1, 10.0);
      this.setPadding(var2, 0, var2, 0);
      this.setSingleLine();
      this.setEllipsize(TruncateAt.END);
   }

   public int getContentBottom() {
      Paint.FontMetrics var3 = this.getPaint().getFontMetrics();
      float var1 = var3.bottom;
      float var2 = var3.top;
      return (int)((float)(this.getHeight() / 2) + (var1 - var2) / 2.0F);
   }

   public int getContentLeft() {
      Rect var6 = new Rect();
      int var1;
      String var4;
      if (this.getText().toString().contains("\n")) {
         String[] var7 = this.getText().toString().split("\\n");
         int var2 = var7.length;
         String var3 = "";
         var1 = 0;

         while(true) {
            var4 = var3;
            if (var1 >= var2) {
               break;
            }

            String var5 = var7[var1];
            var4 = var3;
            if (var5.length() > var3.length()) {
               var4 = var5;
            }

            ++var1;
            var3 = var4;
         }
      } else {
         var4 = this.getText().toString();
      }

      this.getPaint().getTextBounds(var4, 0, var4.length(), var6);
      var1 = var6.width();
      return this.getLeft() + this.getWidth() / 2 - var1 / 2;
   }

   public int getContentRight() {
      Rect var6 = new Rect();
      int var1;
      String var4;
      if (this.getText().toString().contains("\n")) {
         String[] var7 = this.getText().toString().split("\\n");
         int var2 = var7.length;
         String var3 = "";
         var1 = 0;

         while(true) {
            var4 = var3;
            if (var1 >= var2) {
               break;
            }

            String var5 = var7[var1];
            var4 = var3;
            if (var5.length() > var3.length()) {
               var4 = var5;
            }

            ++var1;
            var3 = var4;
         }
      } else {
         var4 = this.getText().toString();
      }

      this.getPaint().getTextBounds(var4, 0, var4.length(), var6);
      var1 = var6.width();
      return this.getLeft() + this.getWidth() / 2 + var1 / 2;
   }

   public int getContentTop() {
      Paint.FontMetrics var3 = this.getPaint().getFontMetrics();
      float var1 = var3.bottom;
      float var2 = var3.top;
      return (int)((float)(this.getHeight() / 2) - (var1 - var2) / 2.0F);
   }

   public int getNormalColor() {
      return this.mNormalColor;
   }

   public int getSelectedColor() {
      return this.mSelectedColor;
   }

   public void onDeselected(int var1, int var2) {
      this.setTextColor(this.mNormalColor);
   }

   public void onEnter(int var1, int var2, float var3, boolean var4) {
   }

   public void onLeave(int var1, int var2, float var3, boolean var4) {
   }

   public void onSelected(int var1, int var2) {
      this.setTextColor(this.mSelectedColor);
   }

   public void setNormalColor(int var1) {
      this.mNormalColor = var1;
   }

   public void setSelectedColor(int var1) {
      this.mSelectedColor = var1;
   }

   public void setTextBold(boolean var1) {
      this.getPaint().setFakeBoldText(var1);
      this.invalidate();
   }
}
