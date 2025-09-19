package com.tpln.view.doublescrolllist;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B_\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0018\u00010\u0005\u0012@\b\u0002\u0010\u0007\u001a:\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0018\u00010\bj\u001c\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0018\u0001`\n¢\u0006\u0002\u0010\u000bJ\u0017\u0010\u0014\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0018\u00010\u0005HÆ\u0003JA\u0010\u0015\u001a:\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0018\u00010\bj\u001c\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0018\u0001`\nHÆ\u0003Jo\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0018\u00010\u00052@\b\u0002\u0010\u0007\u001a:\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0018\u00010\bj\u001c\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0018\u0001`\nHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\tHÖ\u0001R(\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fRR\u0010\u0007\u001a:\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0018\u00010\bj\u001c\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0018\u0001`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001e"},
   d2 = {"Lcom/tpln/view/doublescrolllist/DoubleScrollListEntity;", "T", "R", "Ljava/io/Serializable;", "mLeftList", "", "Lcom/tpln/view/doublescrolllist/DoubleScrollListItemEntity;", "mRightList", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "(Ljava/util/List;Ljava/util/HashMap;)V", "getMLeftList", "()Ljava/util/List;", "setMLeftList", "(Ljava/util/List;)V", "getMRightList", "()Ljava/util/HashMap;", "setMRightList", "(Ljava/util/HashMap;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DoubleScrollListEntity<T, R> implements Serializable {
   private List<DoubleScrollListItemEntity<T>> mLeftList;
   private HashMap<String, List<DoubleScrollListItemEntity<R>>> mRightList;

   public DoubleScrollListEntity() {
      this((List)null, (HashMap)null, 3, (DefaultConstructorMarker)null);
   }

   public DoubleScrollListEntity(List<DoubleScrollListItemEntity<T>> var1, HashMap<String, List<DoubleScrollListItemEntity<R>>> var2) {
      this.mLeftList = var1;
      this.mRightList = var2;
   }

   // $FF: synthetic method
   public DoubleScrollListEntity(List var1, HashMap var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   // $FF: synthetic method
   public static DoubleScrollListEntity copy$default(DoubleScrollListEntity var0, List var1, HashMap var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.mLeftList;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.mRightList;
      }

      return var0.copy(var1, var2);
   }

   public final List<DoubleScrollListItemEntity<T>> component1() {
      return this.mLeftList;
   }

   public final HashMap<String, List<DoubleScrollListItemEntity<R>>> component2() {
      return this.mRightList;
   }

   public final DoubleScrollListEntity<T, R> copy(List<DoubleScrollListItemEntity<T>> var1, HashMap<String, List<DoubleScrollListItemEntity<R>>> var2) {
      return new DoubleScrollListEntity(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DoubleScrollListEntity)) {
         return false;
      } else {
         DoubleScrollListEntity var2 = (DoubleScrollListEntity)var1;
         if (!Intrinsics.areEqual((Object)this.mLeftList, (Object)var2.mLeftList)) {
            return false;
         } else {
            return Intrinsics.areEqual((Object)this.mRightList, (Object)var2.mRightList);
         }
      }
   }

   public final List<DoubleScrollListItemEntity<T>> getMLeftList() {
      return this.mLeftList;
   }

   public final HashMap<String, List<DoubleScrollListItemEntity<R>>> getMRightList() {
      return this.mRightList;
   }

   public int hashCode() {
      List var3 = this.mLeftList;
      int var2 = 0;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      HashMap var4 = this.mRightList;
      if (var4 != null) {
         var2 = var4.hashCode();
      }

      return var1 * 31 + var2;
   }

   public final void setMLeftList(List<DoubleScrollListItemEntity<T>> var1) {
      this.mLeftList = var1;
   }

   public final void setMRightList(HashMap<String, List<DoubleScrollListItemEntity<R>>> var1) {
      this.mRightList = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DoubleScrollListEntity(mLeftList=");
      var1.append(this.mLeftList);
      var1.append(", mRightList=");
      var1.append(this.mRightList);
      var1.append(')');
      return var1.toString();
   }
}
