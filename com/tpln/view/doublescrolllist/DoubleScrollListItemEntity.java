package com.tpln.view.doublescrolllist;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\tJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ@\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001R\u001e\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u000f\"\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006#"},
   d2 = {"Lcom/tpln/view/doublescrolllist/DoubleScrollListItemEntity;", "T", "Ljava/io/Serializable;", "showContent", "", "isSelecting", "", "isLocking", "data", "(Ljava/lang/String;ZZLjava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "()Z", "setLocking", "(Z)V", "setSelecting", "getShowContent", "()Ljava/lang/String;", "setShowContent", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;ZZLjava/lang/Object;)Lcom/tpln/view/doublescrolllist/DoubleScrollListItemEntity;", "equals", "other", "", "hashCode", "", "toString", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DoubleScrollListItemEntity<T> implements Serializable {
   private T data;
   private boolean isLocking;
   private boolean isSelecting;
   private String showContent;

   public DoubleScrollListItemEntity() {
      this((String)null, false, false, (Object)null, 15, (DefaultConstructorMarker)null);
   }

   public DoubleScrollListItemEntity(String var1, boolean var2, boolean var3, T var4) {
      this.showContent = var1;
      this.isSelecting = var2;
      this.isLocking = var3;
      this.data = var4;
   }

   // $FF: synthetic method
   public DoubleScrollListItemEntity(String var1, boolean var2, boolean var3, Object var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 1) != 0) {
         var1 = null;
      }

      if ((var5 & 2) != 0) {
         var2 = false;
      }

      if ((var5 & 4) != 0) {
         var3 = true;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static DoubleScrollListItemEntity copy$default(DoubleScrollListItemEntity var0, String var1, boolean var2, boolean var3, Object var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.showContent;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.isSelecting;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.isLocking;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.data;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final String component1() {
      return this.showContent;
   }

   public final boolean component2() {
      return this.isSelecting;
   }

   public final boolean component3() {
      return this.isLocking;
   }

   public final T component4() {
      return this.data;
   }

   public final DoubleScrollListItemEntity<T> copy(String var1, boolean var2, boolean var3, T var4) {
      return new DoubleScrollListItemEntity(var1, var2, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DoubleScrollListItemEntity)) {
         return false;
      } else {
         DoubleScrollListItemEntity var2 = (DoubleScrollListItemEntity)var1;
         if (!Intrinsics.areEqual((Object)this.showContent, (Object)var2.showContent)) {
            return false;
         } else if (this.isSelecting != var2.isSelecting) {
            return false;
         } else if (this.isLocking != var2.isLocking) {
            return false;
         } else {
            return Intrinsics.areEqual(this.data, var2.data);
         }
      }
   }

   public final T getData() {
      return this.data;
   }

   public final String getShowContent() {
      return this.showContent;
   }

   public int hashCode() {
      String var6 = this.showContent;
      int var4 = 0;
      int var1;
      if (var6 == null) {
         var1 = 0;
      } else {
         var1 = var6.hashCode();
      }

      byte var5 = this.isSelecting;
      byte var3 = 1;
      byte var2 = var5;
      if (var5 != 0) {
         var2 = 1;
      }

      var5 = this.isLocking;
      if (var5 == 0) {
         var3 = var5;
      }

      Object var7 = this.data;
      if (var7 != null) {
         var4 = var7.hashCode();
      }

      return ((var1 * 31 + var2) * 31 + var3) * 31 + var4;
   }

   public final boolean isLocking() {
      return this.isLocking;
   }

   public final boolean isSelecting() {
      return this.isSelecting;
   }

   public final void setData(T var1) {
      this.data = var1;
   }

   public final void setLocking(boolean var1) {
      this.isLocking = var1;
   }

   public final void setSelecting(boolean var1) {
      this.isSelecting = var1;
   }

   public final void setShowContent(String var1) {
      this.showContent = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DoubleScrollListItemEntity(showContent=");
      var1.append(this.showContent);
      var1.append(", isSelecting=");
      var1.append(this.isSelecting);
      var1.append(", isLocking=");
      var1.append(this.isLocking);
      var1.append(", data=");
      var1.append(this.data);
      var1.append(')');
      return var1.toString();
   }
}
