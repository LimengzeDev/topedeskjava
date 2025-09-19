package com.github.gzuliyujiang.wheelpicker.entity;

import java.io.Serializable;

public class DatimeEntity implements Serializable {
   private DateEntity date;
   private TimeEntity time;

   public static DatimeEntity dayOnFuture(int var0) {
      DatimeEntity var1 = now();
      var1.setDate(DateEntity.dayOnFuture(var0));
      return var1;
   }

   public static DatimeEntity hourOnFuture(int var0) {
      DatimeEntity var1 = now();
      var1.setTime(TimeEntity.hourOnFuture(var0));
      return var1;
   }

   public static DatimeEntity minuteOnFuture(int var0) {
      DatimeEntity var1 = now();
      var1.setTime(TimeEntity.minuteOnFuture(var0));
      return var1;
   }

   public static DatimeEntity monthOnFuture(int var0) {
      DatimeEntity var1 = now();
      var1.setDate(DateEntity.monthOnFuture(var0));
      return var1;
   }

   public static DatimeEntity now() {
      DatimeEntity var0 = new DatimeEntity();
      var0.setDate(DateEntity.today());
      var0.setTime(TimeEntity.now());
      return var0;
   }

   public static DatimeEntity yearOnFuture(int var0) {
      DatimeEntity var1 = now();
      var1.setDate(DateEntity.yearOnFuture(var0));
      return var1;
   }

   public DateEntity getDate() {
      return this.date;
   }

   public TimeEntity getTime() {
      return this.time;
   }

   public void setDate(DateEntity var1) {
      this.date = var1;
   }

   public void setTime(TimeEntity var1) {
      this.time = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.date.toString());
      var1.append(" ");
      var1.append(this.time.toString());
      return var1.toString();
   }
}
