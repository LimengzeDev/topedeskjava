package com.tpln.clauncher.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"},
   d2 = {"Lcom/tpln/clauncher/bean/Comment;", "", "total", "", "pageNo", "", "pageSize", "list", "", "Lcom/tpln/clauncher/bean/CommentBean;", "(Ljava/lang/String;IILjava/util/List;)V", "getList", "()Ljava/util/List;", "getPageNo", "()I", "getPageSize", "getTotal", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class Comment {
   private final List<CommentBean> list;
   private final int pageNo;
   private final int pageSize;
   private final String total;

   public Comment(String var1, int var2, int var3, List<CommentBean> var4) {
      Intrinsics.checkNotNullParameter(var1, "total");
      Intrinsics.checkNotNullParameter(var4, "list");
      super();
      this.total = var1;
      this.pageNo = var2;
      this.pageSize = var3;
      this.list = var4;
   }

   // $FF: synthetic method
   public static Comment copy$default(Comment var0, String var1, int var2, int var3, List var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.total;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.pageNo;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.pageSize;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.list;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final String component1() {
      return this.total;
   }

   public final int component2() {
      return this.pageNo;
   }

   public final int component3() {
      return this.pageSize;
   }

   public final List<CommentBean> component4() {
      return this.list;
   }

   public final Comment copy(String var1, int var2, int var3, List<CommentBean> var4) {
      Intrinsics.checkNotNullParameter(var1, "total");
      Intrinsics.checkNotNullParameter(var4, "list");
      return new Comment(var1, var2, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Comment)) {
         return false;
      } else {
         Comment var2 = (Comment)var1;
         if (!Intrinsics.areEqual(this.total, var2.total)) {
            return false;
         } else if (this.pageNo != var2.pageNo) {
            return false;
         } else if (this.pageSize != var2.pageSize) {
            return false;
         } else {
            return Intrinsics.areEqual(this.list, var2.list);
         }
      }
   }

   public final List<CommentBean> getList() {
      return this.list;
   }

   public final int getPageNo() {
      return this.pageNo;
   }

   public final int getPageSize() {
      return this.pageSize;
   }

   public final String getTotal() {
      return this.total;
   }

   public int hashCode() {
      return ((this.total.hashCode() * 31 + this.pageNo) * 31 + this.pageSize) * 31 + this.list.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Comment(total=");
      var1.append(this.total);
      var1.append(", pageNo=");
      var1.append(this.pageNo);
      var1.append(", pageSize=");
      var1.append(this.pageSize);
      var1.append(", list=");
      var1.append(this.list);
      var1.append(')');
      return var1.toString();
   }
}
