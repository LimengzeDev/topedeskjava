package com.tpln.desktop_login.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"},
   d2 = {"Lcom/tpln/desktop_login/bean/ContactUs;", "", "requestUrl", "", "show", "", "(Ljava/lang/String;I)V", "getRequestUrl", "()Ljava/lang/String;", "getShow", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ContactUs {
   private final String requestUrl;
   private final int show;

   public ContactUs() {
      this((String)null, 0, 3, (DefaultConstructorMarker)null);
   }

   public ContactUs(String var1, int var2) {
      this.requestUrl = var1;
      this.show = var2;
   }

   // $FF: synthetic method
   public ContactUs(String var1, int var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = 0;
      }

      this(var1, var2);
   }

   // $FF: synthetic method
   public static ContactUs copy$default(ContactUs var0, String var1, int var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.requestUrl;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.show;
      }

      return var0.copy(var1, var2);
   }

   public final String component1() {
      return this.requestUrl;
   }

   public final int component2() {
      return this.show;
   }

   public final ContactUs copy(String var1, int var2) {
      return new ContactUs(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ContactUs)) {
         return false;
      } else {
         ContactUs var2 = (ContactUs)var1;
         if (!Intrinsics.areEqual(this.requestUrl, var2.requestUrl)) {
            return false;
         } else {
            return this.show == var2.show;
         }
      }
   }

   public final String getRequestUrl() {
      return this.requestUrl;
   }

   public final int getShow() {
      return this.show;
   }

   public int hashCode() {
      String var2 = this.requestUrl;
      int var1;
      if (var2 == null) {
         var1 = 0;
      } else {
         var1 = var2.hashCode();
      }

      return var1 * 31 + this.show;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ContactUs(requestUrl=");
      var1.append(this.requestUrl);
      var1.append(", show=");
      var1.append(this.show);
      var1.append(')');
      return var1.toString();
   }
}
