package org.eclipse.paho.client.mqttv3;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.eclipse.paho.client.mqttv3.internal.ClientComms;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class ScheduledExecutorPingSender implements MqttPingSender {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.ScheduledExecutorPingSender";
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", ScheduledExecutorPingSender.class.getName());
   private String clientid;
   private ClientComms comms;
   private ScheduledExecutorService executorService;
   private ScheduledFuture scheduledFuture;

   public ScheduledExecutorPingSender(ScheduledExecutorService var1) {
      if (var1 != null) {
         this.executorService = var1;
      } else {
         throw new IllegalArgumentException("ExecutorService cannot be null.");
      }
   }

   public void init(ClientComms var1) {
      if (var1 != null) {
         this.comms = var1;
         this.clientid = var1.getClient().getClientId();
      } else {
         throw new IllegalArgumentException("ClientComms cannot be null.");
      }
   }

   public void schedule(long var1) {
      this.scheduledFuture = this.executorService.schedule(new PingRunnable(this, (PingRunnable)null), var1, TimeUnit.MILLISECONDS);
   }

   public void start() {
      log.fine(CLASS_NAME, "start", "659", new Object[]{this.clientid});
      this.schedule(this.comms.getKeepAlive());
   }

   public void stop() {
      log.fine(CLASS_NAME, "stop", "661", (Object[])null);
      ScheduledFuture var1 = this.scheduledFuture;
      if (var1 != null) {
         var1.cancel(true);
      }

   }

   private class PingRunnable implements Runnable {
      private static final String methodName = "PingTask.run";
      final ScheduledExecutorPingSender this$0;

      private PingRunnable(ScheduledExecutorPingSender var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      PingRunnable(ScheduledExecutorPingSender var1, PingRunnable var2) {
         this(var1);
      }

      public void run() {
         String var1 = Thread.currentThread().getName();
         Thread var3 = Thread.currentThread();
         StringBuilder var2 = new StringBuilder("MQTT Ping: ");
         var2.append(this.this$0.clientid);
         var3.setName(var2.toString());
         ScheduledExecutorPingSender.log.fine(ScheduledExecutorPingSender.CLASS_NAME, "PingTask.run", "660", new Object[]{new Long(System.currentTimeMillis())});
         this.this$0.comms.checkForActivity();
         Thread.currentThread().setName(var1);
      }
   }
}
