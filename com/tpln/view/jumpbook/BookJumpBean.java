package com.tpln.view.jumpbook;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002Bk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0004HÆ\u0003J\t\u0010#\u001a\u00020\u0004HÆ\u0003Jo\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0004HÖ\u0001J\t\u0010*\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0016\"\u0004\b\u0019\u0010\u001a¨\u0006+"},
   d2 = {"Lcom/tpln/view/jumpbook/BookJumpBean;", "Ljava/io/Serializable;", "Lcom/tpln/view/jumpbook/CommonStatus;", "nextOperation", "", "bookId", "", "ebookId", "bookName", "bookIntroduction", "author", "message", "ebookSource", "isSuccess", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getAuthor", "()Ljava/lang/String;", "getBookId", "getBookIntroduction", "getBookName", "getEbookId", "getEbookSource", "()I", "getMessage", "getNextOperation", "setNextOperation", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class BookJumpBean extends CommonStatus implements Serializable {
   private final String author;
   private final String bookId;
   private final String bookIntroduction;
   private final String bookName;
   private final String ebookId;
   private final int ebookSource;
   private final int isSuccess;
   private final String message;
   private int nextOperation;

   public BookJumpBean() {
      this(0, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, 0, 0, 511, (DefaultConstructorMarker)null);
   }

   public BookJumpBean(int var1, String var2, String var3, String var4, String var5, String var6, String var7, int var8, int var9) {
      this.nextOperation = var1;
      this.bookId = var2;
      this.ebookId = var3;
      this.bookName = var4;
      this.bookIntroduction = var5;
      this.author = var6;
      this.message = var7;
      this.ebookSource = var8;
      this.isSuccess = var9;
   }

   // $FF: synthetic method
   public BookJumpBean(int var1, String var2, String var3, String var4, String var5, String var6, String var7, int var8, int var9, int var10, DefaultConstructorMarker var11) {
      if ((var10 & 1) != 0) {
         var1 = 3;
      }

      var11 = null;
      if ((var10 & 2) != 0) {
         var2 = null;
      }

      if ((var10 & 4) != 0) {
         var3 = null;
      }

      if ((var10 & 8) != 0) {
         var4 = null;
      }

      if ((var10 & 16) != 0) {
         var5 = null;
      }

      if ((var10 & 32) != 0) {
         var6 = null;
      }

      if ((var10 & 64) != 0) {
         var7 = var11;
      }

      byte var12 = 0;
      if ((var10 & 128) != 0) {
         var8 = 0;
      }

      if ((var10 & 256) != 0) {
         var9 = var12;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   // $FF: synthetic method
   public static BookJumpBean copy$default(BookJumpBean var0, int var1, String var2, String var3, String var4, String var5, String var6, String var7, int var8, int var9, int var10, Object var11) {
      if ((var10 & 1) != 0) {
         var1 = var0.nextOperation;
      }

      if ((var10 & 2) != 0) {
         var2 = var0.bookId;
      }

      if ((var10 & 4) != 0) {
         var3 = var0.ebookId;
      }

      if ((var10 & 8) != 0) {
         var4 = var0.bookName;
      }

      if ((var10 & 16) != 0) {
         var5 = var0.bookIntroduction;
      }

      if ((var10 & 32) != 0) {
         var6 = var0.author;
      }

      if ((var10 & 64) != 0) {
         var7 = var0.message;
      }

      if ((var10 & 128) != 0) {
         var8 = var0.ebookSource;
      }

      if ((var10 & 256) != 0) {
         var9 = var0.isSuccess;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public final int component1() {
      return this.nextOperation;
   }

   public final String component2() {
      return this.bookId;
   }

   public final String component3() {
      return this.ebookId;
   }

   public final String component4() {
      return this.bookName;
   }

   public final String component5() {
      return this.bookIntroduction;
   }

   public final String component6() {
      return this.author;
   }

   public final String component7() {
      return this.message;
   }

   public final int component8() {
      return this.ebookSource;
   }

   public final int component9() {
      return this.isSuccess;
   }

   public final BookJumpBean copy(int var1, String var2, String var3, String var4, String var5, String var6, String var7, int var8, int var9) {
      return new BookJumpBean(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof BookJumpBean)) {
         return false;
      } else {
         BookJumpBean var2 = (BookJumpBean)var1;
         if (this.nextOperation != var2.nextOperation) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.bookId, (Object)var2.bookId)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.ebookId, (Object)var2.ebookId)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.bookName, (Object)var2.bookName)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.bookIntroduction, (Object)var2.bookIntroduction)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.author, (Object)var2.author)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.message, (Object)var2.message)) {
            return false;
         } else if (this.ebookSource != var2.ebookSource) {
            return false;
         } else {
            return this.isSuccess == var2.isSuccess;
         }
      }
   }

   public final String getAuthor() {
      return this.author;
   }

   public final String getBookId() {
      return this.bookId;
   }

   public final String getBookIntroduction() {
      return this.bookIntroduction;
   }

   public final String getBookName() {
      return this.bookName;
   }

   public final String getEbookId() {
      return this.ebookId;
   }

   public final int getEbookSource() {
      return this.ebookSource;
   }

   public final String getMessage() {
      return this.message;
   }

   public final int getNextOperation() {
      return this.nextOperation;
   }

   public int hashCode() {
      int var7 = this.nextOperation;
      String var8 = this.bookId;
      int var6 = 0;
      int var1;
      if (var8 == null) {
         var1 = 0;
      } else {
         var1 = var8.hashCode();
      }

      var8 = this.ebookId;
      int var2;
      if (var8 == null) {
         var2 = 0;
      } else {
         var2 = var8.hashCode();
      }

      var8 = this.bookName;
      int var3;
      if (var8 == null) {
         var3 = 0;
      } else {
         var3 = var8.hashCode();
      }

      var8 = this.bookIntroduction;
      int var4;
      if (var8 == null) {
         var4 = 0;
      } else {
         var4 = var8.hashCode();
      }

      var8 = this.author;
      int var5;
      if (var8 == null) {
         var5 = 0;
      } else {
         var5 = var8.hashCode();
      }

      var8 = this.message;
      if (var8 != null) {
         var6 = var8.hashCode();
      }

      return (((((((var7 * 31 + var1) * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + this.ebookSource) * 31 + this.isSuccess;
   }

   public final int isSuccess() {
      return this.isSuccess;
   }

   public final void setNextOperation(int var1) {
      this.nextOperation = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("BookJumpBean(nextOperation=");
      var1.append(this.nextOperation);
      var1.append(", bookId=");
      var1.append(this.bookId);
      var1.append(", ebookId=");
      var1.append(this.ebookId);
      var1.append(", bookName=");
      var1.append(this.bookName);
      var1.append(", bookIntroduction=");
      var1.append(this.bookIntroduction);
      var1.append(", author=");
      var1.append(this.author);
      var1.append(", message=");
      var1.append(this.message);
      var1.append(", ebookSource=");
      var1.append(this.ebookSource);
      var1.append(", isSuccess=");
      var1.append(this.isSuccess);
      var1.append(')');
      return var1.toString();
   }
}
