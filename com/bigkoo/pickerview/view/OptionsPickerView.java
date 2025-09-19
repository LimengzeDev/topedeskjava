package com.bigkoo.pickerview.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bigkoo.pickerview.configure.PickerOptions;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.view.R.id;
import com.tpln.view.R.string;
import java.util.List;

public class OptionsPickerView<T> extends BasePickerView implements View.OnClickListener {
   private static final String TAG_CANCEL = "cancel";
   private static final String TAG_SUBMIT = "submit";
   private WheelOptions<T> wheelOptions;

   public OptionsPickerView(PickerOptions var1) {
      super(var1.context);
      this.mPickerOptions = var1;
      this.initView(var1.context);
   }

   private void initView(Context var1) {
      this.setDialogOutSideCancelable();
      this.initViews();
      this.initAnim();
      this.initEvents();
      if (this.mPickerOptions.customListener == null) {
         LayoutInflater.from(var1).inflate(this.mPickerOptions.layoutRes, this.contentContainer);
         TextView var4 = (TextView)this.findViewById(id.tvTitle);
         RelativeLayout var6 = (RelativeLayout)this.findViewById(id.rv_topbar);
         Button var5 = (Button)this.findViewById(id.btnSubmit);
         Button var3 = (Button)this.findViewById(id.btnCancel);
         var5.setTag("submit");
         var3.setTag("cancel");
         var5.setOnClickListener(this);
         var3.setOnClickListener(this);
         String var2;
         if (TextUtils.isEmpty(this.mPickerOptions.textContentConfirm)) {
            var2 = var1.getResources().getString(string.pickerview_submit);
         } else {
            var2 = this.mPickerOptions.textContentConfirm;
         }

         var5.setText(var2);
         String var7;
         if (TextUtils.isEmpty(this.mPickerOptions.textContentCancel)) {
            var7 = var1.getResources().getString(string.pickerview_cancel);
         } else {
            var7 = this.mPickerOptions.textContentCancel;
         }

         var3.setText(var7);
         if (TextUtils.isEmpty(this.mPickerOptions.textContentTitle)) {
            var7 = "";
         } else {
            var7 = this.mPickerOptions.textContentTitle;
         }

         var4.setText(var7);
         var5.setTextColor(this.mPickerOptions.textColorConfirm);
         var3.setTextColor(this.mPickerOptions.textColorCancel);
         var4.setTextColor(this.mPickerOptions.textColorTitle);
         var6.setBackgroundColor(this.mPickerOptions.bgColorTitle);
         var5.setTextSize((float)this.mPickerOptions.textSizeSubmitCancel);
         var3.setTextSize((float)this.mPickerOptions.textSizeSubmitCancel);
         var4.setTextSize((float)this.mPickerOptions.textSizeTitle);
      } else {
         this.mPickerOptions.customListener.customLayout(LayoutInflater.from(var1).inflate(this.mPickerOptions.layoutRes, this.contentContainer));
      }

      LinearLayout var8 = (LinearLayout)this.findViewById(id.optionspicker);
      var8.setBackgroundColor(this.mPickerOptions.bgColorWheel);
      this.wheelOptions = new WheelOptions(var8, this.mPickerOptions.isRestoreItem);
      if (this.mPickerOptions.optionsSelectChangeListener != null) {
         this.wheelOptions.setOptionsSelectChangeListener(this.mPickerOptions.optionsSelectChangeListener);
      }

      this.wheelOptions.setTextContentSize(this.mPickerOptions.textSizeContent);
      this.wheelOptions.setItemsVisible(this.mPickerOptions.itemsVisibleCount);
      this.wheelOptions.setAlphaGradient(this.mPickerOptions.isAlphaGradient);
      this.wheelOptions.setLabels(this.mPickerOptions.label1, this.mPickerOptions.label2, this.mPickerOptions.label3);
      this.wheelOptions.setTextXOffset(this.mPickerOptions.x_offset_one, this.mPickerOptions.x_offset_two, this.mPickerOptions.x_offset_three);
      this.wheelOptions.setCyclic(this.mPickerOptions.cyclic1, this.mPickerOptions.cyclic2, this.mPickerOptions.cyclic3);
      this.wheelOptions.setTypeface(this.mPickerOptions.font);
      this.setOutSideCancelable(this.mPickerOptions.cancelable);
      this.wheelOptions.setDividerColor(this.mPickerOptions.dividerColor);
      this.wheelOptions.setDividerType(this.mPickerOptions.dividerType);
      this.wheelOptions.setLineSpacingMultiplier(this.mPickerOptions.lineSpacingMultiplier);
      this.wheelOptions.setTextColorOut(this.mPickerOptions.textColorOut);
      this.wheelOptions.setTextColorCenter(this.mPickerOptions.textColorCenter);
      this.wheelOptions.isCenterLabel(this.mPickerOptions.isCenterLabel);
   }

   private void reSetCurrentItems() {
      WheelOptions var1 = this.wheelOptions;
      if (var1 != null) {
         var1.setCurrentItems(this.mPickerOptions.option1, this.mPickerOptions.option2, this.mPickerOptions.option3);
      }

   }

   public boolean isDialog() {
      return this.mPickerOptions.isDialog;
   }

   public void onClick(View var1) {
      String var2 = (String)var1.getTag();
      if (var2.equals("submit")) {
         this.returnData();
      } else if (var2.equals("cancel") && this.mPickerOptions.cancelListener != null) {
         this.mPickerOptions.cancelListener.onClick(var1);
      }

      this.dismiss();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public void returnData() {
      if (this.mPickerOptions.optionsSelectListener != null) {
         int[] var1 = this.wheelOptions.getCurrentItems();
         this.mPickerOptions.optionsSelectListener.onOptionsSelect(var1[0], var1[1], var1[2], this.clickView);
      }

   }

   public void setNPicker(List<T> var1, List<T> var2, List<T> var3) {
      this.wheelOptions.setLinkage(false);
      this.wheelOptions.setNPicker(var1, var2, var3);
      this.reSetCurrentItems();
   }

   public void setPicker(List<T> var1) {
      this.setPicker(var1, (List)null, (List)null);
   }

   public void setPicker(List<T> var1, List<List<T>> var2) {
      this.setPicker(var1, var2, (List)null);
   }

   public void setPicker(List<T> var1, List<List<T>> var2, List<List<List<T>>> var3) {
      this.wheelOptions.setPicker(var1, var2, var3);
      this.reSetCurrentItems();
   }

   public void setSelectOptions(int var1) {
      this.mPickerOptions.option1 = var1;
      this.reSetCurrentItems();
   }

   public void setSelectOptions(int var1, int var2) {
      this.mPickerOptions.option1 = var1;
      this.mPickerOptions.option2 = var2;
      this.reSetCurrentItems();
   }

   public void setSelectOptions(int var1, int var2, int var3) {
      this.mPickerOptions.option1 = var1;
      this.mPickerOptions.option2 = var2;
      this.mPickerOptions.option3 = var3;
      this.reSetCurrentItems();
   }

   public void setTitleText(String var1) {
      TextView var2 = (TextView)this.findViewById(id.tvTitle);
      if (var2 != null) {
         var2.setText(var1);
      }

   }
}
