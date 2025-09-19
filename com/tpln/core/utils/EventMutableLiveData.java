package com.tpln.core.utils;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\b2\u0010\b\u0001\u0010\t\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0006H\u0002J \u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\t\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0006H\u0016J\u0018\u0010\r\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0006H\u0016J\u0018\u0010\u000e\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0006H\u0016R(\u0010\u0004\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lcom/tpln/core/utils/EventMutableLiveData;", "T", "Landroidx/lifecycle/MutableLiveData;", "()V", "observerMap", "", "Landroidx/lifecycle/Observer;", "hook", "", "observer", "observe", "owner", "Landroidx/lifecycle/LifecycleOwner;", "observeForever", "removeObserver", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
final class EventMutableLiveData<T> extends MutableLiveData<T> {
   private final Map<Observer<? super T>, Observer<T>> observerMap = (Map)(new HashMap());

   public EventMutableLiveData() {
   }

   private final void hook(Observer<? super T> var1) throws Exception {
      Class var4 = LiveData.class;
      Field var2 = var4.getDeclaredField("mObservers");
      Intrinsics.checkNotNullExpressionValue(var2, "classLiveData.getDeclaredField(\"mObservers\")");
      var2.setAccessible(true);
      Object var5 = var2.get(this);
      Field var3 = null;
      Class var7;
      if (var5 != null) {
         var7 = var5.getClass();
      } else {
         var7 = null;
      }

      Method var8;
      if (var7 != null) {
         var8 = var7.getDeclaredMethod("get", Object.class);
      } else {
         var8 = null;
      }

      if (var8 != null) {
         var8.setAccessible(true);
      }

      Object var9;
      if (var8 != null) {
         var9 = var8.invoke(var5, var1);
      } else {
         var9 = null;
      }

      Object var6 = var3;
      if (var9 instanceof Map.Entry) {
         var6 = ((Map.Entry)var9).getValue();
      }

      Objects.requireNonNull(var6, "Wrapper can not be null!");
      var7 = var6.getClass().getSuperclass();
      Intrinsics.checkNotNull(var7);
      var2 = var7.getDeclaredField("mLastVersion");
      Intrinsics.checkNotNullExpressionValue(var2, "classObserverWrapper!!.g…aredField(\"mLastVersion\")");
      var2.setAccessible(true);
      var3 = var4.getDeclaredField("mVersion");
      Intrinsics.checkNotNullExpressionValue(var3, "classLiveData.getDeclaredField(\"mVersion\")");
      var3.setAccessible(true);
      var2.set(var6, var3.get(this));
   }

   public void observe(LifecycleOwner var1, Observer<? super T> var2) {
      Intrinsics.checkNotNullParameter(var1, "owner");
      Intrinsics.checkNotNullParameter(var2, "observer");
      super.observe(var1, var2);

      try {
         this.hook(var2);
      } catch (Exception var3) {
         var3.printStackTrace();
      }

   }

   public void observeForever(Observer<? super T> var1) {
      Intrinsics.checkNotNullParameter(var1, "observer");
      if (!this.observerMap.containsKey(var1)) {
         this.observerMap.put(var1, new ObserverWrapper(var1));
      }

      super.observeForever(var1);
   }

   public void removeObserver(Observer<? super T> var1) {
      Intrinsics.checkNotNullParameter(var1, "observer");
      Observer var2 = var1;
      if (this.observerMap.containsKey(var1)) {
         var2 = (Observer)this.observerMap.remove(var1);
      }

      if (var2 != null) {
         super.removeObserver(var2);
      }

   }
}
