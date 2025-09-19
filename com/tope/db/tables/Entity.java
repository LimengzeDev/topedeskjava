package com.tope.db.tables;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000b¨\u0006\u001d"},
   d2 = {"Lcom/tope/db/tables/Entity;", "", "id", "", "name", "", "(ILjava/lang/String;)V", "address", "getAddress", "()Ljava/lang/String;", "setAddress", "(Ljava/lang/String;)V", "country", "getCountry", "setCountry", "getId", "()I", "getName", "tel", "getTel", "setTel", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "database_release"},
   k = 1,
   mv = {1, 4, 0}
)
public final class Entity {
   private String address;
   private String country;
   private final int id;
   private final String name;
   private String tel;

   public Entity(int var1, String var2) {
      Intrinsics.checkNotNullParameter(var2, "name");
      super();
      this.id = var1;
      this.name = var2;
   }

   // $FF: synthetic method
   public static Entity copy$default(Entity var0, int var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.name;
      }

      return var0.copy(var1, var2);
   }

   public final int component1() {
      return this.id;
   }

   public final String component2() {
      return this.name;
   }

   public final Entity copy(int var1, String var2) {
      Intrinsics.checkNotNullParameter(var2, "name");
      return new Entity(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this != var1) {
         if (!(var1 instanceof Entity)) {
            return false;
         }

         Entity var2 = (Entity)var1;
         if (this.id != var2.id || !Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         }
      }

      return true;
   }

   public final String getAddress() {
      return this.address;
   }

   public final String getCountry() {
      return this.country;
   }

   public final int getId() {
      return this.id;
   }

   public final String getName() {
      return this.name;
   }

   public final String getTel() {
      return this.tel;
   }

   public int hashCode() {
      int var2 = this.id;
      String var3 = this.name;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      return var2 * 31 + var1;
   }

   public final void setAddress(String var1) {
      this.address = var1;
   }

   public final void setCountry(String var1) {
      this.country = var1;
   }

   public final void setTel(String var1) {
      this.tel = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Entity(id=");
      var1.append(this.id);
      var1.append(", name=");
      var1.append(this.name);
      var1.append(")");
      return var1.toString();
   }
}
