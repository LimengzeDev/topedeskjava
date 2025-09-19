package com.sensorsdata.analytics.android.sdk.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint.Style;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.sensorsdata.analytics.android.sdk.R;
import com.sensorsdata.analytics.android.sdk.util.SADisplayUtil;

public class SensorsDataLoadingDialog extends Dialog {
   private RelativeLayout mLoadingLayout;

   public SensorsDataLoadingDialog(Context var1) {
      super(var1);
   }

   private void initAnim() {
      RotateAnimation var1 = new RotateAnimation(0.0F, 360.0F, 1, 0.5F, 1, 0.5F);
      var1.setRepeatCount(-1);
      var1.setDuration(1200L);
      var1.setInterpolator(new LinearInterpolator());
      this.mLoadingLayout.setAnimation(var1);
   }

   private void initView() {
      this.mLoadingLayout = (RelativeLayout)this.findViewById(R.id.sensors_analytics_rotate_layout);
      ImageView var2 = (ImageView)this.findViewById(R.id.sensorsdata_analytics_loading_image1);
      ImageView var3 = (ImageView)this.findViewById(R.id.sensorsdata_analytics_loading_image2);
      ImageView var4 = (ImageView)this.findViewById(R.id.sensorsdata_analytics_loading_image3);
      ImageView var1 = (ImageView)this.findViewById(R.id.sensorsdata_analytics_loading_image4);
      this.setCircleBackground(var2, "#00C48E");
      this.setCircleBackground(var3, "#33D0A5");
      this.setCircleBackground(var4, "#CCF3E8");
      this.setCircleBackground(var1, "#80E1C6");
      this.initAnim();
   }

   private void setCircleBackground(View var1, String var2) {
      ShapeDrawable var3 = new ShapeDrawable(new OvalShape());
      var3.getPaint().setColor(Color.parseColor(var2));
      var3.getPaint().setStyle(Style.FILL_AND_STROKE);
      if (VERSION.SDK_INT >= 16) {
         var1.setBackground(var3);
      } else {
         var1.setBackgroundDrawable(var3);
      }

   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.requestWindowFeature(1);
      this.setContentView(R.layout.sensors_analytics_dialog_loading);
      Window var3 = this.getWindow();
      this.setCancelable(false);
      if (var3 != null) {
         WindowManager.LayoutParams var2 = var3.getAttributes();
         var2.height = SADisplayUtil.dip2px(this.getContext(), 98.0F);
         var2.width = SADisplayUtil.dip2px(this.getContext(), 88.0F);
         var3.setAttributes(var2);
         GradientDrawable var4 = new GradientDrawable();
         var4.setShape(0);
         var4.setColor(-1);
         var4.setCornerRadius((float)SADisplayUtil.dip2px(this.getContext(), 7.0F));
         var3.setBackgroundDrawable(var4);
      }

      this.initView();
   }
}
