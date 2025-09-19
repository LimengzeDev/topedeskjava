package com.squareup.kotlinpoet;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000bHÖ\u0001J\b\u0010\u0014\u001a\u00020\u0003H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u0015"},
   d2 = {"Lcom/squareup/kotlinpoet/Import;", "", "qualifiedName", "", "alias", "(Ljava/lang/String;Ljava/lang/String;)V", "getAlias", "()Ljava/lang/String;", "importString", "getQualifiedName", "compareTo", "", "other", "component1", "component2", "copy", "equals", "", "", "hashCode", "toString", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class Import implements Comparable<Import> {
   private final String alias;
   private final String importString;
   private final String qualifiedName;

   public Import(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "qualifiedName");
      super();
      this.qualifiedName = var1;
      this.alias = var2;
      StringBuilder var3 = new StringBuilder();
      var3.append(UtilKt.escapeSegmentsIfNecessary$default(var1, '\u0000', 1, (Object)null));
      if (var2 != null) {
         StringBuilder var4 = new StringBuilder();
         var4.append("·as·");
         var4.append(UtilKt.escapeIfNecessary$default(var2, false, 1, (Object)null));
         var3.append(var4.toString());
      }

      var1 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var1, "StringBuilder().apply(builderAction).toString()");
      this.importString = var1;
   }

   // $FF: synthetic method
   public Import(String var1, String var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   // $FF: synthetic method
   public static Import copy$default(Import var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.qualifiedName;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.alias;
      }

      return var0.copy(var1, var2);
   }

   public int compareTo(Import var1) {
      Intrinsics.checkNotNullParameter(var1, "other");
      return this.importString.compareTo(var1.importString);
   }

   public final String component1() {
      return this.qualifiedName;
   }

   public final String component2() {
      return this.alias;
   }

   public final Import copy(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "qualifiedName");
      return new Import(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Import)) {
         return false;
      } else {
         Import var2 = (Import)var1;
         if (!Intrinsics.areEqual(this.qualifiedName, var2.qualifiedName)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.alias, var2.alias);
         }
      }
   }

   public final String getAlias() {
      return this.alias;
   }

   public final String getQualifiedName() {
      return this.qualifiedName;
   }

   public int hashCode() {
      int var2 = this.qualifiedName.hashCode();
      String var3 = this.alias;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      return var2 * 31 + var1;
   }

   public String toString() {
      return this.importString;
   }
}
