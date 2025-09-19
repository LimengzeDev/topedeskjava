package com.tpln.view.theme;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n¨\u0006\u001b"},
   d2 = {"Lcom/tpln/view/theme/ThemeResourceBean;", "", "zipUrl", "", "version", "", "md5", "password", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getMd5", "()Ljava/lang/String;", "getPassword", "getVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getZipUrl", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/tpln/view/theme/ThemeResourceBean;", "equals", "", "other", "hashCode", "toString", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ThemeResourceBean {
   private final String md5;
   private final String password;
   private final Integer version;
   private final String zipUrl;

   public ThemeResourceBean() {
      this((String)null, (Integer)null, (String)null, (String)null, 15, (DefaultConstructorMarker)null);
   }

   public ThemeResourceBean(String var1, Integer var2, String var3, String var4) {
      this.zipUrl = var1;
      this.version = var2;
      this.md5 = var3;
      this.password = var4;
   }

   // $FF: synthetic method
   public ThemeResourceBean(String var1, Integer var2, String var3, String var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 1) != 0) {
         var1 = null;
      }

      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static ThemeResourceBean copy$default(ThemeResourceBean var0, String var1, Integer var2, String var3, String var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.zipUrl;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.version;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.md5;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.password;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final String component1() {
      return this.zipUrl;
   }

   public final Integer component2() {
      return this.version;
   }

   public final String component3() {
      return this.md5;
   }

   public final String component4() {
      return this.password;
   }

   public final ThemeResourceBean copy(String var1, Integer var2, String var3, String var4) {
      return new ThemeResourceBean(var1, var2, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ThemeResourceBean)) {
         return false;
      } else {
         ThemeResourceBean var2 = (ThemeResourceBean)var1;
         if (!Intrinsics.areEqual((Object)this.zipUrl, (Object)var2.zipUrl)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.version, (Object)var2.version)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.md5, (Object)var2.md5)) {
            return false;
         } else {
            return Intrinsics.areEqual((Object)this.password, (Object)var2.password);
         }
      }
   }

   public final String getMd5() {
      return this.md5;
   }

   public final String getPassword() {
      return this.password;
   }

   public final Integer getVersion() {
      return this.version;
   }

   public final String getZipUrl() {
      return this.zipUrl;
   }

   public int hashCode() {
      String var5 = this.zipUrl;
      int var4 = 0;
      int var1;
      if (var5 == null) {
         var1 = 0;
      } else {
         var1 = var5.hashCode();
      }

      Integer var6 = this.version;
      int var2;
      if (var6 == null) {
         var2 = 0;
      } else {
         var2 = var6.hashCode();
      }

      var5 = this.md5;
      int var3;
      if (var5 == null) {
         var3 = 0;
      } else {
         var3 = var5.hashCode();
      }

      var5 = this.password;
      if (var5 != null) {
         var4 = var5.hashCode();
      }

      return ((var1 * 31 + var2) * 31 + var3) * 31 + var4;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ThemeResourceBean(zipUrl=");
      var1.append(this.zipUrl);
      var1.append(", version=");
      var1.append(this.version);
      var1.append(", md5=");
      var1.append(this.md5);
      var1.append(", password=");
      var1.append(this.password);
      var1.append(')');
      return var1.toString();
   }
}
