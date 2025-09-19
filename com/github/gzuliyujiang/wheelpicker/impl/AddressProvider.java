package com.github.gzuliyujiang.wheelpicker.impl;

import com.github.gzuliyujiang.wheelpicker.contract.LinkageProvider;
import com.github.gzuliyujiang.wheelpicker.entity.CityEntity;
import com.github.gzuliyujiang.wheelpicker.entity.CountyEntity;
import com.github.gzuliyujiang.wheelpicker.entity.ProvinceEntity;
import java.util.ArrayList;
import java.util.List;

public class AddressProvider implements LinkageProvider {
   private final List<ProvinceEntity> data;
   private final int mode;

   public AddressProvider(List<ProvinceEntity> var1, int var2) {
      this.data = var1;
      this.mode = var2;
   }

   public int findFirstIndex(Object var1) {
      if (var1 == null) {
         return -1;
      } else if (var1 instanceof ProvinceEntity) {
         return this.data.indexOf(var1);
      } else {
         int var2 = 0;

         for(int var3 = this.data.size(); var2 < var3; ++var2) {
            ProvinceEntity var4 = (ProvinceEntity)this.data.get(var2);
            if (var4.getCode().equals(var1.toString()) || var4.getName().contains(var1.toString())) {
               return var2;
            }
         }

         return -1;
      }
   }

   public int findSecondIndex(int var1, Object var2) {
      if (var2 == null) {
         return -1;
      } else {
         List var4 = this.linkageSecondData(var1);
         if (var2 instanceof CityEntity) {
            return var4.indexOf(var2);
         } else {
            var1 = 0;

            for(int var3 = var4.size(); var1 < var3; ++var1) {
               CityEntity var5 = (CityEntity)var4.get(var1);
               if (var5.getCode().equals(var2.toString()) || var5.getName().contains(var2.toString())) {
                  return var1;
               }
            }

            return -1;
         }
      }
   }

   public int findThirdIndex(int var1, int var2, Object var3) {
      if (var3 == null) {
         return -1;
      } else {
         List var4 = this.linkageThirdData(var1, var2);
         if (var3 instanceof CountyEntity) {
            return var4.indexOf(var3);
         } else {
            var1 = 0;

            for(var2 = var4.size(); var1 < var2; ++var1) {
               CountyEntity var5 = (CountyEntity)var4.get(var1);
               if (var5.getCode().equals(var3.toString()) || var5.getName().contains(var3.toString())) {
                  return var1;
               }
            }

            return -1;
         }
      }
   }

   public boolean firstLevelVisible() {
      int var1 = this.mode;
      boolean var3 = true;
      boolean var2 = var3;
      if (var1 != 0) {
         if (var1 == 1) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      return var2;
   }

   public List<CityEntity> linkageSecondData(int var1) {
      if (this.data.size() == 0) {
         return new ArrayList();
      } else {
         int var2 = var1;
         if (var1 == -1) {
            var2 = 0;
         }

         return ((ProvinceEntity)this.data.get(var2)).getCityList();
      }
   }

   public List<CountyEntity> linkageThirdData(int var1, int var2) {
      List var3 = this.linkageSecondData(var1);
      if (var3.size() == 0) {
         return new ArrayList();
      } else {
         var1 = var2;
         if (var2 == -1) {
            var1 = 0;
         }

         return ((CityEntity)var3.get(var1)).getCountyList();
      }
   }

   public List<ProvinceEntity> provideFirstData() {
      return this.data;
   }

   public boolean thirdLevelVisible() {
      int var1 = this.mode;
      boolean var2;
      if (var1 != 0 && var1 != 2) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }
}
