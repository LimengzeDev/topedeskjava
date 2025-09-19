package com.tpln.clauncher.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"},
   d2 = {"Lcom/tpln/clauncher/bean/AllSubjectsCompletionBean;", "", "completed", "", "hasPopupShown", "completionText", "", "(ZZLjava/lang/String;)V", "getCompleted", "()Z", "getCompletionText", "()Ljava/lang/String;", "getHasPopupShown", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AllSubjectsCompletionBean {
   private final boolean completed;
   private final String completionText;
   private final boolean hasPopupShown;

   public AllSubjectsCompletionBean(boolean var1, boolean var2, String var3) {
      Intrinsics.checkNotNullParameter(var3, "completionText");
      super();
      this.completed = var1;
      this.hasPopupShown = var2;
      this.completionText = var3;
   }

   // $FF: synthetic method
   public static AllSubjectsCompletionBean copy$default(AllSubjectsCompletionBean var0, boolean var1, boolean var2, String var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.completed;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.hasPopupShown;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.completionText;
      }

      return var0.copy(var1, var2, var3);
   }

   public final boolean component1() {
      return this.completed;
   }

   public final boolean component2() {
      return this.hasPopupShown;
   }

   public final String component3() {
      return this.completionText;
   }

   public final AllSubjectsCompletionBean copy(boolean var1, boolean var2, String var3) {
      Intrinsics.checkNotNullParameter(var3, "completionText");
      return new AllSubjectsCompletionBean(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AllSubjectsCompletionBean)) {
         return false;
      } else {
         AllSubjectsCompletionBean var2 = (AllSubjectsCompletionBean)var1;
         if (this.completed != var2.completed) {
            return false;
         } else if (this.hasPopupShown != var2.hasPopupShown) {
            return false;
         } else {
            return Intrinsics.areEqual(this.completionText, var2.completionText);
         }
      }
   }

   public final boolean getCompleted() {
      return this.completed;
   }

   public final String getCompletionText() {
      return this.completionText;
   }

   public final boolean getHasPopupShown() {
      return this.hasPopupShown;
   }

   public int hashCode() {
      byte var3 = this.completed;
      byte var2 = 1;
      byte var1 = var3;
      if (var3 != 0) {
         var1 = 1;
      }

      var3 = this.hasPopupShown;
      if (var3 == 0) {
         var2 = var3;
      }

      return (var1 * 31 + var2) * 31 + this.completionText.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("AllSubjectsCompletionBean(completed=");
      var1.append(this.completed);
      var1.append(", hasPopupShown=");
      var1.append(this.hasPopupShown);
      var1.append(", completionText=");
      var1.append(this.completionText);
      var1.append(')');
      return var1.toString();
   }
}
