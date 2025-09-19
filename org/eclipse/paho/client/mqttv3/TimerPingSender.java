package org.eclipse.paho.client.mqttv3;

import java.util.Timer;
import java.util.TimerTask;
import org.eclipse.paho.client.mqttv3.internal.ClientComms;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class TimerPingSender implements MqttPingSender {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.TimerPingSender";
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", TimerPingSender.class.getName());
   private ClientComms comms;
   private Timer timer;

   public void init(ClientComms var1) {
      if (var1 != null) {
         this.comms = var1;
      } else {
         throw new IllegalArgumentException("ClientComms cannot be null.");
      }
   }

   public void schedule(long var1) {
      this.timer.schedule(new PingTask(this, (PingTask)null), var1);
   }

   public void start() {
      String var1 = this.comms.getClient().getClientId();
      log.fine(CLASS_NAME, "start", "659", new Object[]{var1});
      StringBuilder var2 = new StringBuilder("MQTT Ping: ");
      var2.append(var1);
      Timer var3 = new Timer(var2.toString());
      this.timer = var3;
      var3.schedule(new PingTask(this, (PingTask)null), this.comms.getKeepAlive());
   }

   public void stop() {
      log.fine(CLASS_NAME, "stop", "661", (Object[])null);
      Timer var1 = this.timer;
      if (var1 != null) {
         var1.cancel();
      }

   }

   private class PingTask extends TimerTask {
      private static final String methodName = "PingTask.run";
      final TimerPingSender this$0;

      private PingTask(TimerPingSender var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      PingTask(TimerPingSender var1, PingTask var2) {
         this(var1);
      }

      public void run() {
         TimerPingSender.log.fine(TimerPingSender.CLASS_NAME, "PingTask.run", "660", new Object[]{new Long(System.currentTimeMillis())});
         this.this$0.comms.checkForActivity();
      }
   }
}
