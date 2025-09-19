package com.tpln.core.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0001HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0001HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u001a"},
   d2 = {"Lcom/tpln/core/bean/IReaderIdeaEntity;", "", "articleId", "", "id", "newIdeaNumber", "", "sign", "(Ljava/lang/String;Ljava/lang/Object;ILjava/lang/Object;)V", "getArticleId", "()Ljava/lang/String;", "getId", "()Ljava/lang/Object;", "getNewIdeaNumber", "()I", "getSign", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class IReaderIdeaEntity {
   private final String articleId;
   private final Object id;
   private final int newIdeaNumber;
   private final Object sign;

   public IReaderIdeaEntity(String var1, Object var2, int var3, Object var4) {
      Intrinsics.checkNotNullParameter(var1, "articleId");
      Intrinsics.checkNotNullParameter(var2, "id");
      Intrinsics.checkNotNullParameter(var4, "sign");
      super();
      this.articleId = var1;
      this.id = var2;
      this.newIdeaNumber = var3;
      this.sign = var4;
   }

   // $FF: synthetic method
   public static IReaderIdeaEntity copy$default(IReaderIdeaEntity var0, String var1, Object var2, int var3, Object var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.articleId;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.id;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.newIdeaNumber;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.sign;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final String component1() {
      return this.articleId;
   }

   public final Object component2() {
      return this.id;
   }

   public final int component3() {
      return this.newIdeaNumber;
   }

   public final Object component4() {
      return this.sign;
   }

   public final IReaderIdeaEntity copy(String var1, Object var2, int var3, Object var4) {
      Intrinsics.checkNotNullParameter(var1, "articleId");
      Intrinsics.checkNotNullParameter(var2, "id");
      Intrinsics.checkNotNullParameter(var4, "sign");
      return new IReaderIdeaEntity(var1, var2, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof IReaderIdeaEntity)) {
         return false;
      } else {
         IReaderIdeaEntity var2 = (IReaderIdeaEntity)var1;
         if (!Intrinsics.areEqual(this.articleId, var2.articleId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (this.newIdeaNumber != var2.newIdeaNumber) {
            return false;
         } else {
            return Intrinsics.areEqual(this.sign, var2.sign);
         }
      }
   }

   public final String getArticleId() {
      return this.articleId;
   }

   public final Object getId() {
      return this.id;
   }

   public final int getNewIdeaNumber() {
      return this.newIdeaNumber;
   }

   public final Object getSign() {
      return this.sign;
   }

   public int hashCode() {
      return ((this.articleId.hashCode() * 31 + this.id.hashCode()) * 31 + this.newIdeaNumber) * 31 + this.sign.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("IReaderIdeaEntity(articleId=");
      var1.append(this.articleId);
      var1.append(", id=");
      var1.append(this.id);
      var1.append(", newIdeaNumber=");
      var1.append(this.newIdeaNumber);
      var1.append(", sign=");
      var1.append(this.sign);
      var1.append(')');
      return var1.toString();
   }
}
