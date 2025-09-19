package com.github.gzuliyujiang.wheelpicker;

import android.app.Activity;
import com.github.gzuliyujiang.wheelpicker.contract.AddressLoader;
import com.github.gzuliyujiang.wheelpicker.contract.AddressReceiver;
import com.github.gzuliyujiang.wheelpicker.contract.LinkageProvider;
import com.github.gzuliyujiang.wheelpicker.contract.OnAddressPickedListener;
import com.github.gzuliyujiang.wheelpicker.contract.OnLinkagePickedListener;
import com.github.gzuliyujiang.wheelpicker.entity.CityEntity;
import com.github.gzuliyujiang.wheelpicker.entity.CountyEntity;
import com.github.gzuliyujiang.wheelpicker.entity.ProvinceEntity;
import com.github.gzuliyujiang.wheelpicker.impl.AddressProvider;
import com.github.gzuliyujiang.wheelpicker.impl.AssetsAddressLoader;
import java.util.List;

public class AddressPicker extends LinkagePicker implements AddressReceiver {
   private AddressLoader addressLoader;
   private int addressMode;
   private OnAddressPickedListener onAddressPickedListener;

   public AddressPicker(Activity var1) {
      super(var1);
   }

   public AddressPicker(Activity var1, int var2) {
      super(var1, var2);
   }

   protected void initData() {
      super.initData();
      AddressLoader var1 = this.addressLoader;
      if (var1 != null) {
         var1.loadJson(this);
      }
   }

   public void onAddressReceived(List<ProvinceEntity> var1) {
      this.wheelLayout.setData(new AddressProvider(var1, this.addressMode));
   }

   protected void onOk() {
      if (this.onAddressPickedListener != null) {
         ProvinceEntity var1 = (ProvinceEntity)this.wheelLayout.getFirstWheelView().getCurrentItem();
         CityEntity var3 = (CityEntity)this.wheelLayout.getSecondWheelView().getCurrentItem();
         CountyEntity var2 = (CountyEntity)this.wheelLayout.getThirdWheelView().getCurrentItem();
         this.onAddressPickedListener.onAddressPicked(var1, var3, var2);
      }

   }

   public void setAddressLoader(AddressLoader var1) {
      this.addressLoader = var1;
   }

   public void setAddressMode(String var1, int var2) {
      this.addressMode = var2;
      this.setAddressLoader(new AssetsAddressLoader(this.getContext(), var1));
   }

   @Deprecated
   public void setData(LinkageProvider var1) {
      throw new UnsupportedOperationException("Use setAddressMode or setAddressLoader instead");
   }

   public void setOnAddressPickedListener(OnAddressPickedListener var1) {
      this.onAddressPickedListener = var1;
   }

   @Deprecated
   public void setOnLinkagePickedListener(OnLinkagePickedListener var1) {
      throw new UnsupportedOperationException("Use setOnAddressPickedListener instead");
   }
}
