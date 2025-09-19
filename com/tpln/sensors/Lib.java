package com.tpln.sensors;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"},
   d2 = {"Lcom/tpln/sensors/Lib;", "", "$app_version", "", "$lib", "$lib_detail", "$lib_method", "$lib_version", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "get$app_version", "()Ljava/lang/String;", "get$lib", "get$lib_detail", "get$lib_method", "get$lib_version", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "sensors_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Lib {
   private final String $app_version;
   private final String $lib;
   private final String $lib_detail;
   private final String $lib_method;
   private final String $lib_version;

   public Lib(String var1, String var2, String var3, String var4, String var5) {
      Intrinsics.checkNotNullParameter(var1, "$app_version");
      Intrinsics.checkNotNullParameter(var2, "$lib");
      Intrinsics.checkNotNullParameter(var3, "$lib_detail");
      Intrinsics.checkNotNullParameter(var4, "$lib_method");
      Intrinsics.checkNotNullParameter(var5, "$lib_version");
      super();
      this.$app_version = var1;
      this.$lib = var2;
      this.$lib_detail = var3;
      this.$lib_method = var4;
      this.$lib_version = var5;
   }

   // $FF: synthetic method
   public static Lib copy$default(Lib var0, String var1, String var2, String var3, String var4, String var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.$app_version;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.$lib;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.$lib_detail;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.$lib_method;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.$lib_version;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   public final String component1() {
      return this.$app_version;
   }

   public final String component2() {
      return this.$lib;
   }

   public final String component3() {
      return this.$lib_detail;
   }

   public final String component4() {
      return this.$lib_method;
   }

   public final String component5() {
      return this.$lib_version;
   }

   public final Lib copy(String var1, String var2, String var3, String var4, String var5) {
      Intrinsics.checkNotNullParameter(var1, "$app_version");
      Intrinsics.checkNotNullParameter(var2, "$lib");
      Intrinsics.checkNotNullParameter(var3, "$lib_detail");
      Intrinsics.checkNotNullParameter(var4, "$lib_method");
      Intrinsics.checkNotNullParameter(var5, "$lib_version");
      return new Lib(var1, var2, var3, var4, var5);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Lib)) {
         return false;
      } else {
         Lib var2 = (Lib)var1;
         if (!Intrinsics.areEqual(this.$app_version, var2.$app_version)) {
            return false;
         } else if (!Intrinsics.areEqual(this.$lib, var2.$lib)) {
            return false;
         } else if (!Intrinsics.areEqual(this.$lib_detail, var2.$lib_detail)) {
            return false;
         } else if (!Intrinsics.areEqual(this.$lib_method, var2.$lib_method)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.$lib_version, var2.$lib_version);
         }
      }
   }

   public final String get$app_version() {
      return this.$app_version;
   }

   public final String get$lib() {
      return this.$lib;
   }

   public final String get$lib_detail() {
      return this.$lib_detail;
   }

   public final String get$lib_method() {
      return this.$lib_method;
   }

   public final String get$lib_version() {
      return this.$lib_version;
   }

   public int hashCode() {
      return (((this.$app_version.hashCode() * 31 + this.$lib.hashCode()) * 31 + this.$lib_detail.hashCode()) * 31 + this.$lib_method.hashCode()) * 31 + this.$lib_version.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Lib($app_version=");
      var1.append(this.$app_version);
      var1.append(", $lib=");
      var1.append(this.$lib);
      var1.append(", $lib_detail=");
      var1.append(this.$lib_detail);
      var1.append(", $lib_method=");
      var1.append(this.$lib_method);
      var1.append(", $lib_version=");
      var1.append(this.$lib_version);
      var1.append(')');
      return var1.toString();
   }
}
