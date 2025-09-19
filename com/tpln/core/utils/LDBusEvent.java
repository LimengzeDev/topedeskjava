package com.tpln.core.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\bJ\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003J7\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"},
   d2 = {"Lcom/tpln/core/utils/LDBusEvent;", "T", "", "key", "", "type", "Ljava/lang/Class;", "data", "(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "getKey", "()Ljava/lang/String;", "getType", "()Ljava/lang/Class;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class LDBusEvent<T> {
   private Object data;
   private final String key;
   private final Class<T> type;

   public LDBusEvent(String var1, Class<T> var2, Object var3) {
      Intrinsics.checkNotNullParameter(var1, "key");
      super();
      this.key = var1;
      this.type = var2;
      this.data = var3;
   }

   // $FF: synthetic method
   public LDBusEvent(String var1, Class var2, Object var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
   }

   // $FF: synthetic method
   public static LDBusEvent copy$default(LDBusEvent var0, String var1, Class var2, Object var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.key;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.type;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.data;
      }

      return var0.copy(var1, var2, var3);
   }

   public final String component1() {
      return this.key;
   }

   public final Class<T> component2() {
      return this.type;
   }

   public final Object component3() {
      return this.data;
   }

   public final LDBusEvent<T> copy(String var1, Class<T> var2, Object var3) {
      Intrinsics.checkNotNullParameter(var1, "key");
      return new LDBusEvent(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof LDBusEvent)) {
         return false;
      } else {
         LDBusEvent var2 = (LDBusEvent)var1;
         if (!Intrinsics.areEqual(this.key, var2.key)) {
            return false;
         } else if (!Intrinsics.areEqual(this.type, var2.type)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.data, var2.data);
         }
      }
   }

   public final Object getData() {
      return this.data;
   }

   public final String getKey() {
      return this.key;
   }

   public final Class<T> getType() {
      return this.type;
   }

   public int hashCode() {
      int var3 = this.key.hashCode();
      Class var4 = this.type;
      int var2 = 0;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      Object var5 = this.data;
      if (var5 != null) {
         var2 = var5.hashCode();
      }

      return (var3 * 31 + var1) * 31 + var2;
   }

   public final void setData(Object var1) {
      this.data = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("LDBusEvent(key=");
      var1.append(this.key);
      var1.append(", type=");
      var1.append(this.type);
      var1.append(", data=");
      var1.append(this.data);
      var1.append(')');
      return var1.toString();
   }
}
