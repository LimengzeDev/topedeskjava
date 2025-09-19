package com.tpln.view.adapter.adapterHelper.entity;

public abstract class JSectionEntity implements SectionEntity {
   public int getItemType() {
      SectionEntity.Companion var1;
      if (this.isHeader()) {
         var1 = SectionEntity.Companion;
         return -99;
      } else {
         var1 = SectionEntity.Companion;
         return -100;
      }
   }
}
