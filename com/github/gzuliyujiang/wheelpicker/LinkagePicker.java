package com.github.gzuliyujiang.wheelpicker;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.github.gzuliyujiang.basepicker.ConfirmPicker;
import com.github.gzuliyujiang.wheelpicker.contract.LinkageProvider;
import com.github.gzuliyujiang.wheelpicker.contract.OnLinkagePickedListener;
import com.github.gzuliyujiang.wheelpicker.widget.LinkageWheelLayout;
import com.github.gzuliyujiang.wheelview.widget.WheelView;

public class LinkagePicker extends ConfirmPicker {
   private OnLinkagePickedListener onLinkagePickedListener;
   protected LinkageWheelLayout wheelLayout;

   public LinkagePicker(Activity var1) {
      super(var1);
   }

   public LinkagePicker(Activity var1, int var2) {
      super(var1, var2);
   }

   protected View createBodyView(Activity var1) {
      LinkageWheelLayout var2 = new LinkageWheelLayout(var1);
      this.wheelLayout = var2;
      return var2;
   }

   public final TextView getFirstLabelView() {
      return this.wheelLayout.getFirstLabelView();
   }

   public final WheelView getFirstWheelView() {
      return this.wheelLayout.getFirstWheelView();
   }

   public final TextView getSecondLabelView() {
      return this.wheelLayout.getSecondLabelView();
   }

   public final WheelView getSecondWheelView() {
      return this.wheelLayout.getSecondWheelView();
   }

   public final TextView getThirdLabelView() {
      return this.wheelLayout.getThirdLabelView();
   }

   public final WheelView getThirdWheelView() {
      return this.wheelLayout.getThirdWheelView();
   }

   public final LinkageWheelLayout getWheelLayout() {
      return this.wheelLayout;
   }

   protected void onCancel() {
   }

   protected void onOk() {
      if (this.onLinkagePickedListener != null) {
         Object var3 = this.wheelLayout.getFirstWheelView().getCurrentItem();
         Object var1 = this.wheelLayout.getSecondWheelView().getCurrentItem();
         Object var2 = this.wheelLayout.getThirdWheelView().getCurrentItem();
         this.onLinkagePickedListener.onLinkagePicked(var3, var1, var2);
      }

   }

   public void setData(LinkageProvider var1) {
      this.wheelLayout.setData(var1);
   }

   public void setDefaultValue(Object var1, Object var2, Object var3) {
      this.wheelLayout.setDefaultValue(var1, var2, var3);
   }

   public void setOnLinkagePickedListener(OnLinkagePickedListener var1) {
      this.onLinkagePickedListener = var1;
   }
}
