package com.tpln.core.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001c"},
   d2 = {"Lcom/tpln/core/bean/RecommendBookMsg;", "", "coverImg", "", "elementName", "elementType", "", "elementId", "name", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getCoverImg", "()Ljava/lang/String;", "getElementId", "getElementName", "getElementType", "()I", "getName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class RecommendBookMsg {
   private final String coverImg;
   private final String elementId;
   private final String elementName;
   private final int elementType;
   private final String name;

   public RecommendBookMsg(String var1, String var2, int var3, String var4, String var5) {
      this.coverImg = var1;
      this.elementName = var2;
      this.elementType = var3;
      this.elementId = var4;
      this.name = var5;
   }

   // $FF: synthetic method
   public RecommendBookMsg(String var1, String var2, int var3, String var4, String var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 1) != 0) {
         var1 = null;
      }

      if ((var6 & 2) != 0) {
         var2 = null;
      }

      if ((var6 & 8) != 0) {
         var4 = null;
      }

      if ((var6 & 16) != 0) {
         var5 = null;
      }

      this(var1, var2, var3, var4, var5);
   }

   // $FF: synthetic method
   public static RecommendBookMsg copy$default(RecommendBookMsg var0, String var1, String var2, int var3, String var4, String var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.coverImg;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.elementName;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.elementType;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.elementId;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.name;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   public final String component1() {
      return this.coverImg;
   }

   public final String component2() {
      return this.elementName;
   }

   public final int component3() {
      return this.elementType;
   }

   public final String component4() {
      return this.elementId;
   }

   public final String component5() {
      return this.name;
   }

   public final RecommendBookMsg copy(String var1, String var2, int var3, String var4, String var5) {
      return new RecommendBookMsg(var1, var2, var3, var4, var5);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof RecommendBookMsg)) {
         return false;
      } else {
         RecommendBookMsg var2 = (RecommendBookMsg)var1;
         if (!Intrinsics.areEqual(this.coverImg, var2.coverImg)) {
            return false;
         } else if (!Intrinsics.areEqual(this.elementName, var2.elementName)) {
            return false;
         } else if (this.elementType != var2.elementType) {
            return false;
         } else if (!Intrinsics.areEqual(this.elementId, var2.elementId)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.name, var2.name);
         }
      }
   }

   public final String getCoverImg() {
      return this.coverImg;
   }

   public final String getElementId() {
      return this.elementId;
   }

   public final String getElementName() {
      return this.elementName;
   }

   public final int getElementType() {
      return this.elementType;
   }

   public final String getName() {
      return this.name;
   }

   public int hashCode() {
      String var6 = this.coverImg;
      int var4 = 0;
      int var1;
      if (var6 == null) {
         var1 = 0;
      } else {
         var1 = var6.hashCode();
      }

      var6 = this.elementName;
      int var2;
      if (var6 == null) {
         var2 = 0;
      } else {
         var2 = var6.hashCode();
      }

      int var5 = this.elementType;
      var6 = this.elementId;
      int var3;
      if (var6 == null) {
         var3 = 0;
      } else {
         var3 = var6.hashCode();
      }

      var6 = this.name;
      if (var6 != null) {
         var4 = var6.hashCode();
      }

      return (((var1 * 31 + var2) * 31 + var5) * 31 + var3) * 31 + var4;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("RecommendBookMsg(coverImg=");
      var1.append(this.coverImg);
      var1.append(", elementName=");
      var1.append(this.elementName);
      var1.append(", elementType=");
      var1.append(this.elementType);
      var1.append(", elementId=");
      var1.append(this.elementId);
      var1.append(", name=");
      var1.append(this.name);
      var1.append(')');
      return var1.toString();
   }
}
