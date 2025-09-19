package com.tpln.clauncher.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"},
   d2 = {"Lcom/tpln/clauncher/bean/DownloadTaskExtraItem;", "Ljava/io/Serializable;", "downloadTaskExtraKey", "", "downloadTaskExtraValue", "(Ljava/lang/String;Ljava/lang/String;)V", "getDownloadTaskExtraKey", "()Ljava/lang/String;", "getDownloadTaskExtraValue", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DownloadTaskExtraItem implements Serializable {
   private final String downloadTaskExtraKey;
   private final String downloadTaskExtraValue;

   public DownloadTaskExtraItem(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "downloadTaskExtraKey");
      Intrinsics.checkNotNullParameter(var2, "downloadTaskExtraValue");
      super();
      this.downloadTaskExtraKey = var1;
      this.downloadTaskExtraValue = var2;
   }

   // $FF: synthetic method
   public static DownloadTaskExtraItem copy$default(DownloadTaskExtraItem var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.downloadTaskExtraKey;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.downloadTaskExtraValue;
      }

      return var0.copy(var1, var2);
   }

   public final String component1() {
      return this.downloadTaskExtraKey;
   }

   public final String component2() {
      return this.downloadTaskExtraValue;
   }

   public final DownloadTaskExtraItem copy(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "downloadTaskExtraKey");
      Intrinsics.checkNotNullParameter(var2, "downloadTaskExtraValue");
      return new DownloadTaskExtraItem(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DownloadTaskExtraItem)) {
         return false;
      } else {
         DownloadTaskExtraItem var2 = (DownloadTaskExtraItem)var1;
         if (!Intrinsics.areEqual(this.downloadTaskExtraKey, var2.downloadTaskExtraKey)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.downloadTaskExtraValue, var2.downloadTaskExtraValue);
         }
      }
   }

   public final String getDownloadTaskExtraKey() {
      return this.downloadTaskExtraKey;
   }

   public final String getDownloadTaskExtraValue() {
      return this.downloadTaskExtraValue;
   }

   public int hashCode() {
      return this.downloadTaskExtraKey.hashCode() * 31 + this.downloadTaskExtraValue.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DownloadTaskExtraItem(downloadTaskExtraKey=");
      var1.append(this.downloadTaskExtraKey);
      var1.append(", downloadTaskExtraValue=");
      var1.append(this.downloadTaskExtraValue);
      var1.append(')');
      return var1.toString();
   }
}
