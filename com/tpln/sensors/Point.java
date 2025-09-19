package com.tpln.sensors;

import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012,\u0010\u0006\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\t0\u0007¢\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J/\u0010\u0013\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\t0\u0007HÆ\u0003JM\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052.\b\u0002\u0010\u0006\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\t0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR7\u0010\u0006\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"},
   d2 = {"Lcom/tpln/sensors/Point;", "", "code", "", "lib", "Lcom/tpln/sensors/Lib;", "propertiesList", "", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;Lcom/tpln/sensors/Lib;Ljava/util/List;)V", "getCode", "()Ljava/lang/String;", "getLib", "()Lcom/tpln/sensors/Lib;", "getPropertiesList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sensors_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Point {
   private final String code;
   private final Lib lib;
   private final List<HashMap<String, Object>> propertiesList;

   public Point(String var1, Lib var2, List<HashMap<String, Object>> var3) {
      Intrinsics.checkNotNullParameter(var1, "code");
      Intrinsics.checkNotNullParameter(var2, "lib");
      Intrinsics.checkNotNullParameter(var3, "propertiesList");
      super();
      this.code = var1;
      this.lib = var2;
      this.propertiesList = var3;
   }

   // $FF: synthetic method
   public static Point copy$default(Point var0, String var1, Lib var2, List var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.code;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.lib;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.propertiesList;
      }

      return var0.copy(var1, var2, var3);
   }

   public final String component1() {
      return this.code;
   }

   public final Lib component2() {
      return this.lib;
   }

   public final List<HashMap<String, Object>> component3() {
      return this.propertiesList;
   }

   public final Point copy(String var1, Lib var2, List<HashMap<String, Object>> var3) {
      Intrinsics.checkNotNullParameter(var1, "code");
      Intrinsics.checkNotNullParameter(var2, "lib");
      Intrinsics.checkNotNullParameter(var3, "propertiesList");
      return new Point(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Point)) {
         return false;
      } else {
         Point var2 = (Point)var1;
         if (!Intrinsics.areEqual(this.code, var2.code)) {
            return false;
         } else if (!Intrinsics.areEqual(this.lib, var2.lib)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.propertiesList, var2.propertiesList);
         }
      }
   }

   public final String getCode() {
      return this.code;
   }

   public final Lib getLib() {
      return this.lib;
   }

   public final List<HashMap<String, Object>> getPropertiesList() {
      return this.propertiesList;
   }

   public int hashCode() {
      return (this.code.hashCode() * 31 + this.lib.hashCode()) * 31 + this.propertiesList.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Point(code=");
      var1.append(this.code);
      var1.append(", lib=");
      var1.append(this.lib);
      var1.append(", propertiesList=");
      var1.append(this.propertiesList);
      var1.append(')');
      return var1.toString();
   }
}
