package com.tpln.clauncher.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J5\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014¨\u0006 "},
   d2 = {"Lcom/tpln/clauncher/bean/RingtoneDeleGate;", "", "id", "", "title", "", "uri", "isSelected", "", "(ILjava/lang/String;Ljava/lang/String;Z)V", "getId", "()I", "setId", "(I)V", "()Z", "setSelected", "(Z)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getUri", "setUri", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class RingtoneDeleGate {
   private int id;
   private boolean isSelected;
   private String title;
   private String uri;

   public RingtoneDeleGate(int var1, String var2, String var3, boolean var4) {
      this.id = var1;
      this.title = var2;
      this.uri = var3;
      this.isSelected = var4;
   }

   // $FF: synthetic method
   public RingtoneDeleGate(int var1, String var2, String var3, boolean var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 8) != 0) {
         var4 = false;
      }

      this(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static RingtoneDeleGate copy$default(RingtoneDeleGate var0, int var1, String var2, String var3, boolean var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.title;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.uri;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.isSelected;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final int component1() {
      return this.id;
   }

   public final String component2() {
      return this.title;
   }

   public final String component3() {
      return this.uri;
   }

   public final boolean component4() {
      return this.isSelected;
   }

   public final RingtoneDeleGate copy(int var1, String var2, String var3, boolean var4) {
      return new RingtoneDeleGate(var1, var2, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof RingtoneDeleGate)) {
         return false;
      } else {
         RingtoneDeleGate var2 = (RingtoneDeleGate)var1;
         if (this.id != var2.id) {
            return false;
         } else if (!Intrinsics.areEqual(this.title, var2.title)) {
            return false;
         } else if (!Intrinsics.areEqual(this.uri, var2.uri)) {
            return false;
         } else {
            return this.isSelected == var2.isSelected;
         }
      }
   }

   public final int getId() {
      return this.id;
   }

   public final String getTitle() {
      return this.title;
   }

   public final String getUri() {
      return this.uri;
   }

   public int hashCode() {
      int var5 = this.id;
      String var6 = this.title;
      int var2 = 0;
      int var1;
      if (var6 == null) {
         var1 = 0;
      } else {
         var1 = var6.hashCode();
      }

      var6 = this.uri;
      if (var6 != null) {
         var2 = var6.hashCode();
      }

      byte var4 = this.isSelected;
      byte var3 = var4;
      if (var4 != 0) {
         var3 = 1;
      }

      return ((var5 * 31 + var1) * 31 + var2) * 31 + var3;
   }

   public final boolean isSelected() {
      return this.isSelected;
   }

   public final void setId(int var1) {
      this.id = var1;
   }

   public final void setSelected(boolean var1) {
      this.isSelected = var1;
   }

   public final void setTitle(String var1) {
      this.title = var1;
   }

   public final void setUri(String var1) {
      this.uri = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("RingtoneDeleGate(id=");
      var1.append(this.id);
      var1.append(", title=");
      var1.append(this.title);
      var1.append(", uri=");
      var1.append(this.uri);
      var1.append(", isSelected=");
      var1.append(this.isSelected);
      var1.append(')');
      return var1.toString();
   }
}
