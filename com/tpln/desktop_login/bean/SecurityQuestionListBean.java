package com.tpln.desktop_login.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b¢\u0006\u0002\u0010\u000eJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bHÆ\u0003Jg\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bHÆ\u0001J\u0013\u0010.\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012¨\u00063"},
   d2 = {"Lcom/tpln/desktop_login/bean/SecurityQuestionListBean;", "", "total", "", "size", "current", "hitCount", "", "searchCount", "pages", "records", "", "Lcom/tpln/desktop_login/bean/SecurityPatternQuestion;", "orders", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getCurrent", "()Ljava/lang/String;", "setCurrent", "(Ljava/lang/String;)V", "getHitCount", "()Z", "setHitCount", "(Z)V", "getOrders", "()Ljava/util/List;", "setOrders", "(Ljava/util/List;)V", "getPages", "setPages", "getRecords", "setRecords", "getSearchCount", "setSearchCount", "getSize", "setSize", "getTotal", "setTotal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SecurityQuestionListBean {
   private String current;
   private boolean hitCount;
   private List<?> orders;
   private String pages;
   private List<SecurityPatternQuestion> records;
   private boolean searchCount;
   private String size;
   private String total;

   public SecurityQuestionListBean(String var1, String var2, String var3, boolean var4, boolean var5, String var6, List<SecurityPatternQuestion> var7, List<?> var8) {
      Intrinsics.checkNotNullParameter(var1, "total");
      Intrinsics.checkNotNullParameter(var2, "size");
      Intrinsics.checkNotNullParameter(var3, "current");
      Intrinsics.checkNotNullParameter(var6, "pages");
      super();
      this.total = var1;
      this.size = var2;
      this.current = var3;
      this.hitCount = var4;
      this.searchCount = var5;
      this.pages = var6;
      this.records = var7;
      this.orders = var8;
   }

   // $FF: synthetic method
   public SecurityQuestionListBean(String var1, String var2, String var3, boolean var4, boolean var5, String var6, List var7, List var8, int var9, DefaultConstructorMarker var10) {
      if ((var9 & 1) != 0) {
         var1 = "";
      }

      if ((var9 & 2) != 0) {
         var2 = "";
      }

      if ((var9 & 4) != 0) {
         var3 = "";
      }

      if ((var9 & 32) != 0) {
         var6 = "";
      }

      if ((var9 & 64) != 0) {
         var7 = null;
      }

      if ((var9 & 128) != 0) {
         var8 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   // $FF: synthetic method
   public static SecurityQuestionListBean copy$default(SecurityQuestionListBean var0, String var1, String var2, String var3, boolean var4, boolean var5, String var6, List var7, List var8, int var9, Object var10) {
      if ((var9 & 1) != 0) {
         var1 = var0.total;
      }

      if ((var9 & 2) != 0) {
         var2 = var0.size;
      }

      if ((var9 & 4) != 0) {
         var3 = var0.current;
      }

      if ((var9 & 8) != 0) {
         var4 = var0.hitCount;
      }

      if ((var9 & 16) != 0) {
         var5 = var0.searchCount;
      }

      if ((var9 & 32) != 0) {
         var6 = var0.pages;
      }

      if ((var9 & 64) != 0) {
         var7 = var0.records;
      }

      if ((var9 & 128) != 0) {
         var8 = var0.orders;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public final String component1() {
      return this.total;
   }

   public final String component2() {
      return this.size;
   }

   public final String component3() {
      return this.current;
   }

   public final boolean component4() {
      return this.hitCount;
   }

   public final boolean component5() {
      return this.searchCount;
   }

   public final String component6() {
      return this.pages;
   }

   public final List<SecurityPatternQuestion> component7() {
      return this.records;
   }

   public final List<?> component8() {
      return this.orders;
   }

   public final SecurityQuestionListBean copy(String var1, String var2, String var3, boolean var4, boolean var5, String var6, List<SecurityPatternQuestion> var7, List<?> var8) {
      Intrinsics.checkNotNullParameter(var1, "total");
      Intrinsics.checkNotNullParameter(var2, "size");
      Intrinsics.checkNotNullParameter(var3, "current");
      Intrinsics.checkNotNullParameter(var6, "pages");
      return new SecurityQuestionListBean(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof SecurityQuestionListBean)) {
         return false;
      } else {
         SecurityQuestionListBean var2 = (SecurityQuestionListBean)var1;
         if (!Intrinsics.areEqual(this.total, var2.total)) {
            return false;
         } else if (!Intrinsics.areEqual(this.size, var2.size)) {
            return false;
         } else if (!Intrinsics.areEqual(this.current, var2.current)) {
            return false;
         } else if (this.hitCount != var2.hitCount) {
            return false;
         } else if (this.searchCount != var2.searchCount) {
            return false;
         } else if (!Intrinsics.areEqual(this.pages, var2.pages)) {
            return false;
         } else if (!Intrinsics.areEqual(this.records, var2.records)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.orders, var2.orders);
         }
      }
   }

   public final String getCurrent() {
      return this.current;
   }

   public final boolean getHitCount() {
      return this.hitCount;
   }

   public final List<?> getOrders() {
      return this.orders;
   }

   public final String getPages() {
      return this.pages;
   }

   public final List<SecurityPatternQuestion> getRecords() {
      return this.records;
   }

   public final boolean getSearchCount() {
      return this.searchCount;
   }

   public final String getSize() {
      return this.size;
   }

   public final String getTotal() {
      return this.total;
   }

   public int hashCode() {
      int var5 = this.total.hashCode();
      int var6 = this.size.hashCode();
      int var7 = this.current.hashCode();
      int var3 = this.hitCount;
      byte var2 = 1;
      byte var1 = (byte)var3;
      if (var3 != 0) {
         var1 = 1;
      }

      var3 = this.searchCount;
      if (var3 == 0) {
         var2 = (byte)var3;
      }

      int var8 = this.pages.hashCode();
      List var9 = this.records;
      int var4 = 0;
      if (var9 == null) {
         var3 = 0;
      } else {
         var3 = var9.hashCode();
      }

      var9 = this.orders;
      if (var9 != null) {
         var4 = var9.hashCode();
      }

      return ((((((var5 * 31 + var6) * 31 + var7) * 31 + var1) * 31 + var2) * 31 + var8) * 31 + var3) * 31 + var4;
   }

   public final void setCurrent(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.current = var1;
   }

   public final void setHitCount(boolean var1) {
      this.hitCount = var1;
   }

   public final void setOrders(List<?> var1) {
      this.orders = var1;
   }

   public final void setPages(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.pages = var1;
   }

   public final void setRecords(List<SecurityPatternQuestion> var1) {
      this.records = var1;
   }

   public final void setSearchCount(boolean var1) {
      this.searchCount = var1;
   }

   public final void setSize(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.size = var1;
   }

   public final void setTotal(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.total = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SecurityQuestionListBean(total=");
      var1.append(this.total);
      var1.append(", size=");
      var1.append(this.size);
      var1.append(", current=");
      var1.append(this.current);
      var1.append(", hitCount=");
      var1.append(this.hitCount);
      var1.append(", searchCount=");
      var1.append(this.searchCount);
      var1.append(", pages=");
      var1.append(this.pages);
      var1.append(", records=");
      var1.append(this.records);
      var1.append(", orders=");
      var1.append(this.orders);
      var1.append(')');
      return var1.toString();
   }
}
