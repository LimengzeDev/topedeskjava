package com.tpln.core.utils;

import androidx.lifecycle.MutableLiveData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0006J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003J+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"},
   d2 = {"Lcom/tpln/core/utils/LDBusEventMessage;", "T", "", "observer", "Landroidx/lifecycle/MutableLiveData;", "data", "(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "getObserver", "()Landroidx/lifecycle/MutableLiveData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class LDBusEventMessage<T> {
   private Object data;
   private final MutableLiveData<T> observer;

   public LDBusEventMessage(MutableLiveData<T> var1, Object var2) {
      Intrinsics.checkNotNullParameter(var1, "observer");
      super();
      this.observer = var1;
      this.data = var2;
   }

   // $FF: synthetic method
   public static LDBusEventMessage copy$default(LDBusEventMessage var0, MutableLiveData var1, Object var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.observer;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.data;
      }

      return var0.copy(var1, var2);
   }

   public final MutableLiveData<T> component1() {
      return this.observer;
   }

   public final Object component2() {
      return this.data;
   }

   public final LDBusEventMessage<T> copy(MutableLiveData<T> var1, Object var2) {
      Intrinsics.checkNotNullParameter(var1, "observer");
      return new LDBusEventMessage(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof LDBusEventMessage)) {
         return false;
      } else {
         LDBusEventMessage var2 = (LDBusEventMessage)var1;
         if (!Intrinsics.areEqual(this.observer, var2.observer)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.data, var2.data);
         }
      }
   }

   public final Object getData() {
      return this.data;
   }

   public final MutableLiveData<T> getObserver() {
      return this.observer;
   }

   public int hashCode() {
      int var2 = this.observer.hashCode();
      Object var3 = this.data;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      return var2 * 31 + var1;
   }

   public final void setData(Object var1) {
      this.data = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("LDBusEventMessage(observer=");
      var1.append(this.observer);
      var1.append(", data=");
      var1.append(this.data);
      var1.append(')');
      return var1.toString();
   }
}
