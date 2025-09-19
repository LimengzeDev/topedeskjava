package com.haibin.calendarview;

import java.io.Serializable;

class Month implements Serializable {
   private int count;
   private int diff;
   private int month;
   private int year;

   int getCount() {
      return this.count;
   }

   int getDiff() {
      return this.diff;
   }

   int getMonth() {
      return this.month;
   }

   int getYear() {
      return this.year;
   }

   void setCount(int var1) {
      this.count = var1;
   }

   void setDiff(int var1) {
      this.diff = var1;
   }

   void setMonth(int var1) {
      this.month = var1;
   }

   void setYear(int var1) {
      this.year = var1;
   }
}
