package com.github.gzuliyujiang.wheelpicker.entity;

import java.util.ArrayList;
import java.util.List;

public class CityEntity extends AddressEntity {
   private List<CountyEntity> countyList;

   public List<CountyEntity> getCountyList() {
      if (this.countyList == null) {
         this.countyList = new ArrayList();
      }

      return this.countyList;
   }

   public void setCountyList(List<CountyEntity> var1) {
      this.countyList = var1;
   }
}
