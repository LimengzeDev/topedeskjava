package com.github.gzuliyujiang.wheelpicker.contract;

import com.github.gzuliyujiang.wheelpicker.entity.CityEntity;
import com.github.gzuliyujiang.wheelpicker.entity.CountyEntity;
import com.github.gzuliyujiang.wheelpicker.entity.ProvinceEntity;

public interface OnAddressPickedListener {
   void onAddressPicked(ProvinceEntity var1, CityEntity var2, CountyEntity var3);
}
