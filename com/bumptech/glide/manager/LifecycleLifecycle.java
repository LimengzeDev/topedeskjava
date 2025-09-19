package com.bumptech.glide.manager;

import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bumptech.glide.util.Util;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

final class LifecycleLifecycle implements Lifecycle, LifecycleObserver {
   private final androidx.lifecycle.Lifecycle lifecycle;
   private final Set<LifecycleListener> lifecycleListeners = new HashSet();

   LifecycleLifecycle(androidx.lifecycle.Lifecycle var1) {
      this.lifecycle = var1;
      var1.addObserver(this);
   }

   public void addListener(LifecycleListener var1) {
      this.lifecycleListeners.add(var1);
      if (this.lifecycle.getCurrentState() == androidx.lifecycle.Lifecycle.State.DESTROYED) {
         var1.onDestroy();
      } else if (this.lifecycle.getCurrentState().isAtLeast(androidx.lifecycle.Lifecycle.State.STARTED)) {
         var1.onStart();
      } else {
         var1.onStop();
      }

   }

   @OnLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_DESTROY)
   public void onDestroy(LifecycleOwner var1) {
      Iterator var2 = Util.getSnapshot(this.lifecycleListeners).iterator();

      while(var2.hasNext()) {
         ((LifecycleListener)var2.next()).onDestroy();
      }

      var1.getLifecycle().removeObserver(this);
   }

   @OnLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_START)
   public void onStart(LifecycleOwner var1) {
      Iterator var2 = Util.getSnapshot(this.lifecycleListeners).iterator();

      while(var2.hasNext()) {
         ((LifecycleListener)var2.next()).onStart();
      }

   }

   @OnLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_STOP)
   public void onStop(LifecycleOwner var1) {
      Iterator var2 = Util.getSnapshot(this.lifecycleListeners).iterator();

      while(var2.hasNext()) {
         ((LifecycleListener)var2.next()).onStop();
      }

   }

   public void removeListener(LifecycleListener var1) {
      this.lifecycleListeners.remove(var1);
   }
}
