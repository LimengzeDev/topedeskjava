package com.image.crop.widget;

import android.app.Activity;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;

abstract class MonitoredActivity extends Activity {
   private final ArrayList<LifeCycleListener> listeners = new ArrayList();

   public void addLifeCycleListener(LifeCycleListener var1) {
      if (!this.listeners.contains(var1)) {
         this.listeners.add(var1);
      }
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      Iterator var2 = this.listeners.iterator();

      while(var2.hasNext()) {
         ((LifeCycleListener)var2.next()).onActivityCreated(this);
      }

   }

   protected void onDestroy() {
      super.onDestroy();
      Iterator var1 = this.listeners.iterator();

      while(var1.hasNext()) {
         ((LifeCycleListener)var1.next()).onActivityDestroyed(this);
      }

   }

   protected void onStart() {
      super.onStart();
      Iterator var1 = this.listeners.iterator();

      while(var1.hasNext()) {
         ((LifeCycleListener)var1.next()).onActivityStarted(this);
      }

   }

   protected void onStop() {
      super.onStop();
      Iterator var1 = this.listeners.iterator();

      while(var1.hasNext()) {
         ((LifeCycleListener)var1.next()).onActivityStopped(this);
      }

   }

   public void removeLifeCycleListener(LifeCycleListener var1) {
      this.listeners.remove(var1);
   }

   public static class LifeCycleAdapter implements LifeCycleListener {
      public void onActivityCreated(MonitoredActivity var1) {
      }

      public void onActivityDestroyed(MonitoredActivity var1) {
      }

      public void onActivityStarted(MonitoredActivity var1) {
      }

      public void onActivityStopped(MonitoredActivity var1) {
      }
   }

   public interface LifeCycleListener {
      void onActivityCreated(MonitoredActivity var1);

      void onActivityDestroyed(MonitoredActivity var1);

      void onActivityStarted(MonitoredActivity var1);

      void onActivityStopped(MonitoredActivity var1);
   }
}
