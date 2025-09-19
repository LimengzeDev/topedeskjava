package com.tpln.view.widget.magicindicator.buildins.commonnavigator.titles.badge;

public class BadgeRule {
   private BadgeAnchor mAnchor;
   private int mOffset;

   public BadgeRule(BadgeAnchor var1, int var2) {
      this.mAnchor = var1;
      this.mOffset = var2;
   }

   public BadgeAnchor getAnchor() {
      return this.mAnchor;
   }

   public int getOffset() {
      return this.mOffset;
   }

   public void setAnchor(BadgeAnchor var1) {
      this.mAnchor = var1;
   }

   public void setOffset(int var1) {
      this.mOffset = var1;
   }
}
