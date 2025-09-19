package com.tpln.core.utils;

import androidx.lifecycle.Observer;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0017\u0012\u0010\u0010\u0003\u001a\f\u0012\u0006\b\u0000\u0012\u00028\u0000\u0018\u00010\u0002¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\nR\u0018\u0010\u0003\u001a\f\u0012\u0006\b\u0000\u0012\u00028\u0000\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"},
   d2 = {"Lcom/tpln/core/utils/ObserverWrapper;", "T", "Landroidx/lifecycle/Observer;", "observer", "(Landroidx/lifecycle/Observer;)V", "isCall", "", "onChanged", "", "t", "(Ljava/lang/Object;)V", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
final class ObserverWrapper<T> implements Observer<T> {
   private Observer<? super T> observer;

   public ObserverWrapper(Observer<? super T> var1) {
      this.observer = var1;
   }

   private final boolean isCall() {
      boolean var1;
      StackTraceElement[] var2;
      label33: {
         var2 = Thread.currentThread().getStackTrace();
         if (var2 != null) {
            if (var2.length == 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            if (!var1) {
               var1 = false;
               break label33;
            }
         }

         var1 = true;
      }

      if (!var1) {
         Iterator var4 = ArrayIteratorKt.iterator(var2);

         while(var4.hasNext()) {
            StackTraceElement var3 = (StackTraceElement)var4.next();
            if (Intrinsics.areEqual("android.arch.lifecycle.LiveData", var3.getClassName()) && Intrinsics.areEqual("observeForever", var3.getMethodName())) {
               return true;
            }
         }
      }

      return false;
   }

   public void onChanged(T var1) {
      Observer var2 = this.observer;
      if (var2 != null) {
         if (this.isCall()) {
            return;
         }

         var2.onChanged(var1);
      }

   }
}
