package org.eclipse.paho.client.mqttv3.util;

import java.util.Enumeration;
import java.util.Properties;
import org.eclipse.paho.client.mqttv3.internal.ClientComms;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class Debug {
   private static final String CLASS_NAME;
   private static final String lineSep;
   private static final Logger log;
   private static final String separator = "==============";
   private String clientID;
   private ClientComms comms;

   static {
      String var0 = ClientComms.class.getName();
      CLASS_NAME = var0;
      log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", var0);
      lineSep = System.getProperty("line.separator", "\n");
   }

   public Debug(String var1, ClientComms var2) {
      this.clientID = var1;
      this.comms = var2;
      log.setResourceName(var1);
   }

   public static String dumpProperties(Properties var0, String var1) {
      StringBuffer var2 = new StringBuffer();
      Enumeration var3 = var0.propertyNames();
      String var4 = lineSep;
      StringBuilder var5 = new StringBuilder(String.valueOf(var4));
      var5.append("==============");
      var5.append(" ");
      var5.append(var1);
      var5.append(" ");
      var5.append("==============");
      var5.append(var4);
      var2.append(var5.toString());

      while(var3.hasMoreElements()) {
         var1 = (String)var3.nextElement();
         StringBuilder var7 = new StringBuilder(String.valueOf(left(var1, 28, ' ')));
         var7.append(":  ");
         var7.append(var0.get(var1));
         var7.append(lineSep);
         var2.append(var7.toString());
      }

      StringBuilder var6 = new StringBuilder("==========================================");
      var6.append(lineSep);
      var2.append(var6.toString());
      return var2.toString();
   }

   public static String left(String var0, int var1, char var2) {
      if (var0.length() >= var1) {
         return var0;
      } else {
         StringBuffer var3 = new StringBuffer(var1);
         var3.append(var0);
         var1 -= var0.length();

         while(true) {
            --var1;
            if (var1 < 0) {
               return var3.toString();
            }

            var3.append(var2);
         }
      }
   }

   public void dumpBaseDebug() {
      this.dumpVersion();
      this.dumpSystemProperties();
      this.dumpMemoryTrace();
   }

   public void dumpClientComms() {
      ClientComms var1 = this.comms;
      if (var1 != null) {
         Properties var2 = var1.getDebug();
         Logger var4 = log;
         String var3 = CLASS_NAME;
         StringBuilder var5 = new StringBuilder(String.valueOf(this.clientID));
         var5.append(" : ClientComms");
         var4.fine(var3, "dumpClientComms", dumpProperties(var2, var5.toString()).toString());
      }

   }

   public void dumpClientDebug() {
      this.dumpClientComms();
      this.dumpConOptions();
      this.dumpClientState();
      this.dumpBaseDebug();
   }

   public void dumpClientState() {
      ClientComms var1 = this.comms;
      if (var1 != null && var1.getClientState() != null) {
         Properties var3 = this.comms.getClientState().getDebug();
         Logger var2 = log;
         String var5 = CLASS_NAME;
         StringBuilder var4 = new StringBuilder(String.valueOf(this.clientID));
         var4.append(" : ClientState");
         var2.fine(var5, "dumpClientState", dumpProperties(var3, var4.toString()).toString());
      }

   }

   public void dumpConOptions() {
      ClientComms var1 = this.comms;
      if (var1 != null) {
         Properties var3 = var1.getConOptions().getDebug();
         Logger var2 = log;
         String var4 = CLASS_NAME;
         StringBuilder var5 = new StringBuilder(String.valueOf(this.clientID));
         var5.append(" : Connect Options");
         var2.fine(var4, "dumpConOptions", dumpProperties(var3, var5.toString()).toString());
      }

   }

   protected void dumpMemoryTrace() {
      log.dumpTrace();
   }

   public void dumpSystemProperties() {
      Properties var1 = System.getProperties();
      log.fine(CLASS_NAME, "dumpSystemProperties", dumpProperties(var1, "SystemProperties").toString());
   }

   protected void dumpVersion() {
      StringBuffer var2 = new StringBuffer();
      String var1 = lineSep;
      StringBuilder var3 = new StringBuilder(String.valueOf(var1));
      var3.append("==============");
      var3.append(" Version Info ");
      var3.append("==============");
      var3.append(var1);
      var2.append(var3.toString());
      var3 = new StringBuilder(String.valueOf(left("Version", 20, ' ')));
      var3.append(":  ");
      var3.append(ClientComms.VERSION);
      var3.append(var1);
      var2.append(var3.toString());
      var3 = new StringBuilder(String.valueOf(left("Build Level", 20, ' ')));
      var3.append(":  ");
      var3.append(ClientComms.BUILD_LEVEL);
      var3.append(var1);
      var2.append(var3.toString());
      var3 = new StringBuilder("==========================================");
      var3.append(var1);
      var2.append(var3.toString());
      log.fine(CLASS_NAME, "dumpVersion", var2.toString());
   }
}
