package com.sensorsdata.analytics.android.sdk.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.R;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.util.SADisplayUtil;

class DebugModeSelectDialog extends Dialog implements View.OnClickListener {
   private SensorsDataAPI.DebugMode currentDebugMode;
   private OnDebugModeViewClickListener onDebugModeDialogClickListener;

   DebugModeSelectDialog(Context var1, SensorsDataAPI.DebugMode var2) {
      super(var1);
      this.currentDebugMode = var2;
   }

   private StateListDrawable getDrawable() {
      GradientDrawable var2 = new GradientDrawable();
      var2.setShape(0);
      var2.setColor(Color.parseColor("#dddddd"));
      GradientDrawable var1 = new GradientDrawable();
      var1.setShape(0);
      var1.setColor(-1);
      StateListDrawable var3 = new StateListDrawable();
      var3.addState(new int[]{16842919}, var2);
      var3.addState(new int[]{16842908}, var2);
      var3.addState(new int[0], var1);
      return var3;
   }

   private void initView() {
      ((TextView)this.findViewById(R.id.sensors_analytics_debug_mode_title)).setText("SDK 调试模式选择");
      TextView var4 = (TextView)this.findViewById(R.id.sensors_analytics_debug_mode_cancel);
      var4.setText("取消");
      var4.setOnClickListener(this);
      var4.setFocusable(true);
      TextView var2 = (TextView)this.findViewById(R.id.sensors_analytics_debug_mode_only);
      var2.setText("开启调试模式（不导入数据）");
      var2.setOnClickListener(this);
      var2.setFocusable(true);
      TextView var3 = (TextView)this.findViewById(R.id.sensors_analytics_debug_mode_track);
      var3.setText("开启调试模式（导入数据）");
      var3.setOnClickListener(this);
      var3.setFocusable(true);
      String var1;
      if (this.currentDebugMode == SensorsDataAPI.DebugMode.DEBUG_ONLY) {
         var1 = "当前为 调试模式（不导入数据）";
      } else if (this.currentDebugMode == SensorsDataAPI.DebugMode.DEBUG_AND_TRACK) {
         var1 = "当前为 测试模式（导入数据）";
      } else {
         var1 = "调试模式已关闭";
      }

      ((TextView)this.findViewById(R.id.sensors_analytics_debug_mode_message)).setText(var1);
      if (VERSION.SDK_INT >= 16) {
         var4.setBackground(this.getDrawable());
         var2.setBackground(this.getDrawable());
         var3.setBackground(this.getDrawable());
      } else {
         var4.setBackgroundDrawable(this.getDrawable());
         var2.setBackgroundDrawable(this.getDrawable());
         var3.setBackgroundDrawable(this.getDrawable());
      }

   }

   public void onClick(View var1) {
      if (this.onDebugModeDialogClickListener != null) {
         int var2 = var1.getId();
         if (var2 == R.id.sensors_analytics_debug_mode_track) {
            this.onDebugModeDialogClickListener.setDebugMode(this, SensorsDataAPI.DebugMode.DEBUG_AND_TRACK);
         } else if (var2 == R.id.sensors_analytics_debug_mode_only) {
            this.onDebugModeDialogClickListener.setDebugMode(this, SensorsDataAPI.DebugMode.DEBUG_ONLY);
         } else if (var2 == R.id.sensors_analytics_debug_mode_cancel) {
            this.onDebugModeDialogClickListener.onCancel(this);
         }

      }
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.requestWindowFeature(1);
      this.setContentView(R.layout.sensors_analytics_debug_mode_dialog_content);
      this.initView();
      Window var3 = this.getWindow();
      if (var3 != null) {
         WindowManager.LayoutParams var2 = var3.getAttributes();
         var2.width = SADisplayUtil.dip2px(this.getContext(), 270.0F);
         var2.height = SADisplayUtil.dip2px(this.getContext(), 240.0F);
         var3.setAttributes(var2);
         GradientDrawable var4 = new GradientDrawable();
         var4.setShape(0);
         var4.setColor(-1);
         var4.setCornerRadius((float)SADisplayUtil.dip2px(this.getContext(), 7.0F));
         var3.setBackgroundDrawable(var4);
      }

   }

   void setOnDebugModeDialogClickListener(OnDebugModeViewClickListener var1) {
      this.onDebugModeDialogClickListener = var1;
   }

   interface OnDebugModeViewClickListener {
      void onCancel(Dialog var1);

      void setDebugMode(Dialog var1, SensorsDataAPI.DebugMode var2);
   }
}
