package com.github.gzuliyujiang.basepicker;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;

public abstract class ConfirmPicker extends BottomDialog implements View.OnClickListener {
   protected View bodyView;
   protected TextView cancelView;
   protected View footerView;
   protected View headerView;
   protected TextView okView;
   protected TextView titleView;
   protected View topLineView;

   public ConfirmPicker(Activity var1) {
      super(var1);
   }

   public ConfirmPicker(Activity var1, int var2) {
      super(var1, var2);
   }

   protected abstract View createBodyView(Activity var1);

   protected View createContentView(Activity var1) {
      LinearLayout var2 = new LinearLayout(var1);
      var2.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
      var2.setOrientation(1);
      var2.setGravity(17);
      var2.setPadding(0, 0, 0, 0);
      var2.setBackgroundColor(-1);
      View var3 = this.createHeaderView(var1);
      this.headerView = var3;
      if (var3 != null) {
         var2.addView(var3);
      }

      var3 = this.createTopLineView(var1);
      this.topLineView = var3;
      if (var3 != null) {
         var2.addView(var3);
      }

      var3 = this.createBodyView(var1);
      this.bodyView = var3;
      var2.addView(var3, new LinearLayout.LayoutParams(-1, 0, 1.0F));
      View var4 = this.createFooterView(var1);
      this.footerView = var4;
      if (var4 != null) {
         var2.addView(var4);
      }

      return var2;
   }

   protected View createFooterView(Activity var1) {
      return null;
   }

   protected View createHeaderView(Activity var1) {
      return View.inflate(var1, R.layout.confirm_picker_header, (ViewGroup)null);
   }

   protected View createTopLineView(Activity var1) {
      View var2 = new View(var1);
      var2.setLayoutParams(new LinearLayout.LayoutParams(-1, 1));
      var2.setBackgroundColor(-3355444);
      return var2;
   }

   public final View getBodyView() {
      return this.bodyView;
   }

   public final TextView getCancelView() {
      return this.cancelView;
   }

   public final View getFooterView() {
      return this.footerView;
   }

   public final View getHeaderView() {
      return this.headerView;
   }

   public final TextView getOkView() {
      return this.okView;
   }

   public final TextView getTitleView() {
      return this.titleView;
   }

   public final View getTopLineView() {
      return this.topLineView;
   }

   protected void initData() {
      super.initData();
      TextView var1 = this.cancelView;
      if (var1 != null) {
         var1.setOnClickListener(this);
      }

      var1 = this.okView;
      if (var1 != null) {
         var1.setOnClickListener(this);
      }

   }

   protected void initView(View var1) {
      super.initView(var1);
      this.cancelView = (TextView)var1.findViewById(R.id.confirm_picker_cancel);
      this.titleView = (TextView)var1.findViewById(R.id.confirm_picker_title);
      this.okView = (TextView)var1.findViewById(R.id.confirm_picker_ok);
   }

   protected abstract void onCancel();

   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == R.id.confirm_picker_cancel) {
         PickerLog.print("cancel clicked");
         this.onCancel();
         this.dismiss();
      } else if (var2 == R.id.confirm_picker_ok) {
         PickerLog.print("ok clicked");
         this.onOk();
         this.dismiss();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected abstract void onOk();

   public final void setBodyHeight(int var1) {
      ViewGroup.LayoutParams var4 = this.bodyView.getLayoutParams();
      byte var3 = -2;
      int var2 = var3;
      if (var1 != -2) {
         var2 = var3;
         if (var1 != -1) {
            var2 = (int)(this.bodyView.getResources().getDisplayMetrics().density * (float)var1);
         }
      }

      var4.height = var2;
      this.bodyView.setLayoutParams(var4);
   }

   public final void setBodyWidth(int var1) {
      ViewGroup.LayoutParams var4 = this.bodyView.getLayoutParams();
      byte var3 = -2;
      int var2 = var3;
      if (var1 != -2) {
         var2 = var3;
         if (var1 != -1) {
            var2 = (int)(this.bodyView.getResources().getDisplayMetrics().density * (float)var1);
         }
      }

      var4.width = var2;
      this.bodyView.setLayoutParams(var4);
   }
}
