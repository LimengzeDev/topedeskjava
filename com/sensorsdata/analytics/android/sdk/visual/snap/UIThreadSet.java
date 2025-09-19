package com.sensorsdata.analytics.android.sdk.visual.snap;

import android.os.Looper;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class UIThreadSet<T> {
   private Set<T> mSet = new HashSet();

   public void add(T var1) {
      if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
         this.mSet.add(var1);
      } else {
         throw new RuntimeException("Can't add an activity when not on the UI thread");
      }
   }

   public Set<T> getAll() {
      if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
         return Collections.unmodifiableSet(this.mSet);
      } else {
         throw new RuntimeException("Can't remove an activity when not on the UI thread");
      }
   }

   public boolean isEmpty() {
      if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
         return this.mSet.isEmpty();
      } else {
         throw new RuntimeException("Can't check isEmpty() when not on the UI thread");
      }
   }

   public void remove(T var1) {
      if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
         this.mSet.remove(var1);
      } else {
         throw new RuntimeException("Can't remove an activity when not on the UI thread");
      }
   }
}
