package com.tpln.clauncher.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"},
   d2 = {"Lcom/tpln/clauncher/bean/DownloadTask;", "Ljava/io/Serializable;", "downloadTaskAction", "", "downloadTaskExtras", "", "Lcom/tpln/clauncher/bean/DownloadTaskExtraItem;", "(Ljava/lang/String;Ljava/util/List;)V", "getDownloadTaskAction", "()Ljava/lang/String;", "getDownloadTaskExtras", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DownloadTask implements Serializable {
   private final String downloadTaskAction;
   private final List<DownloadTaskExtraItem> downloadTaskExtras;

   public DownloadTask(String var1, List<DownloadTaskExtraItem> var2) {
      Intrinsics.checkNotNullParameter(var1, "downloadTaskAction");
      Intrinsics.checkNotNullParameter(var2, "downloadTaskExtras");
      super();
      this.downloadTaskAction = var1;
      this.downloadTaskExtras = var2;
   }

   // $FF: synthetic method
   public static DownloadTask copy$default(DownloadTask var0, String var1, List var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.downloadTaskAction;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.downloadTaskExtras;
      }

      return var0.copy(var1, var2);
   }

   public final String component1() {
      return this.downloadTaskAction;
   }

   public final List<DownloadTaskExtraItem> component2() {
      return this.downloadTaskExtras;
   }

   public final DownloadTask copy(String var1, List<DownloadTaskExtraItem> var2) {
      Intrinsics.checkNotNullParameter(var1, "downloadTaskAction");
      Intrinsics.checkNotNullParameter(var2, "downloadTaskExtras");
      return new DownloadTask(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DownloadTask)) {
         return false;
      } else {
         DownloadTask var2 = (DownloadTask)var1;
         if (!Intrinsics.areEqual(this.downloadTaskAction, var2.downloadTaskAction)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.downloadTaskExtras, var2.downloadTaskExtras);
         }
      }
   }

   public final String getDownloadTaskAction() {
      return this.downloadTaskAction;
   }

   public final List<DownloadTaskExtraItem> getDownloadTaskExtras() {
      return this.downloadTaskExtras;
   }

   public int hashCode() {
      return this.downloadTaskAction.hashCode() * 31 + this.downloadTaskExtras.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DownloadTask(downloadTaskAction=");
      var1.append(this.downloadTaskAction);
      var1.append(", downloadTaskExtras=");
      var1.append(this.downloadTaskExtras);
      var1.append(')');
      return var1.toString();
   }
}
