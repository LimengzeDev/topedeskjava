package com.github.gzuliyujiang.wheelpicker.entity;

import java.util.ArrayList;
import java.util.List;

public class ProvinceEntity extends AddressEntity {
   private List<CityEntity> cityList;

   public List<CityEntity> getCityList() {
      if (this.cityList == null) {
         this.cityList = new ArrayList();
      }

      return this.cityList;
   }

   public void setCityList(List<CityEntity> var1) {
      this.cityList = var1;
   }
}
