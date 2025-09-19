package org.eclipse.paho.client.mqttv3.logging;

import java.text.MessageFormat;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.LogRecord;

public class JSR47Logger implements Logger {
   private String catalogID = null;
   private java.util.logging.Logger julLogger = null;
   private ResourceBundle logMessageCatalog = null;
   private String loggerName = null;
   private String resourceName = null;
   private ResourceBundle traceMessageCatalog = null;

   protected static void dumpMemoryTrace47(java.util.logging.Logger param0) {
      // $FF: Couldn't be decompiled
   }

   private String getResourceMessage(ResourceBundle var1, String var2) {
      String var4;
      try {
         var4 = var1.getString(var2);
      } catch (MissingResourceException var3) {
         return var2;
      }

      var2 = var4;
      return var2;
   }

   private void logToJsr47(Level var1, String var2, String var3, String var4, ResourceBundle var5, String var6, Object[] var7, Throwable var8) {
      var4 = var6;
      if (var6.indexOf("=====") == -1) {
         var4 = MessageFormat.format(this.getResourceMessage(var5, var6), var7);
      }

      StringBuilder var10 = new StringBuilder(String.valueOf(this.resourceName));
      var10.append(": ");
      var10.append(var4);
      LogRecord var9 = new LogRecord(var1, var10.toString());
      var9.setSourceClassName(var2);
      var9.setSourceMethodName(var3);
      var9.setLoggerName(this.loggerName);
      if (var8 != null) {
         var9.setThrown(var8);
      }

      this.julLogger.log(var9);
   }

   private Level mapJULLevel(int var1) {
      Level var2;
      switch (var1) {
         case 1:
            var2 = Level.SEVERE;
            break;
         case 2:
            var2 = Level.WARNING;
            break;
         case 3:
            var2 = Level.INFO;
            break;
         case 4:
            var2 = Level.CONFIG;
            break;
         case 5:
            var2 = Level.FINE;
            break;
         case 6:
            var2 = Level.FINER;
            break;
         case 7:
            var2 = Level.FINEST;
            break;
         default:
            var2 = null;
      }

      return var2;
   }

   public void config(String var1, String var2, String var3) {
      this.log(4, var1, var2, var3, (Object[])null, (Throwable)null);
   }

   public void config(String var1, String var2, String var3, Object[] var4) {
      this.log(4, var1, var2, var3, var4, (Throwable)null);
   }

   public void config(String var1, String var2, String var3, Object[] var4, Throwable var5) {
      this.log(4, var1, var2, var3, var4, var5);
   }

   public void dumpTrace() {
      dumpMemoryTrace47(this.julLogger);
   }

   public void fine(String var1, String var2, String var3) {
      this.trace(5, var1, var2, var3, (Object[])null, (Throwable)null);
   }

   public void fine(String var1, String var2, String var3, Object[] var4) {
      this.trace(5, var1, var2, var3, var4, (Throwable)null);
   }

   public void fine(String var1, String var2, String var3, Object[] var4, Throwable var5) {
      this.trace(5, var1, var2, var3, var4, var5);
   }

   public void finer(String var1, String var2, String var3) {
      this.trace(6, var1, var2, var3, (Object[])null, (Throwable)null);
   }

   public void finer(String var1, String var2, String var3, Object[] var4) {
      this.trace(6, var1, var2, var3, var4, (Throwable)null);
   }

   public void finer(String var1, String var2, String var3, Object[] var4, Throwable var5) {
      this.trace(6, var1, var2, var3, var4, var5);
   }

   public void finest(String var1, String var2, String var3) {
      this.trace(7, var1, var2, var3, (Object[])null, (Throwable)null);
   }

   public void finest(String var1, String var2, String var3, Object[] var4) {
      this.trace(7, var1, var2, var3, var4, (Throwable)null);
   }

   public void finest(String var1, String var2, String var3, Object[] var4, Throwable var5) {
      this.trace(7, var1, var2, var3, var4, var5);
   }

   public String formatMessage(String var1, Object[] var2) {
      String var4;
      try {
         var4 = this.logMessageCatalog.getString(var1);
      } catch (MissingResourceException var3) {
         return var1;
      }

      var1 = var4;
      return var1;
   }

   public void info(String var1, String var2, String var3) {
      this.log(3, var1, var2, var3, (Object[])null, (Throwable)null);
   }

   public void info(String var1, String var2, String var3, Object[] var4) {
      this.log(3, var1, var2, var3, var4, (Throwable)null);
   }

   public void info(String var1, String var2, String var3, Object[] var4, Throwable var5) {
      this.log(3, var1, var2, var3, var4, var5);
   }

   public void initialise(ResourceBundle var1, String var2, String var3) {
      this.traceMessageCatalog = this.logMessageCatalog;
      this.resourceName = var3;
      this.loggerName = var2;
      this.julLogger = java.util.logging.Logger.getLogger(var2);
      this.logMessageCatalog = var1;
      this.traceMessageCatalog = var1;
      this.catalogID = var1.getString("0");
   }

   public boolean isLoggable(int var1) {
      return this.julLogger.isLoggable(this.mapJULLevel(var1));
   }

   public void log(int var1, String var2, String var3, String var4, Object[] var5, Throwable var6) {
      Level var7 = this.mapJULLevel(var1);
      if (this.julLogger.isLoggable(var7)) {
         this.logToJsr47(var7, var2, var3, this.catalogID, this.logMessageCatalog, var4, var5, var6);
      }

   }

   public void setResourceName(String var1) {
      this.resourceName = var1;
   }

   public void severe(String var1, String var2, String var3) {
      this.log(1, var1, var2, var3, (Object[])null, (Throwable)null);
   }

   public void severe(String var1, String var2, String var3, Object[] var4) {
      this.log(1, var1, var2, var3, var4, (Throwable)null);
   }

   public void severe(String var1, String var2, String var3, Object[] var4, Throwable var5) {
      this.log(1, var1, var2, var3, var4, var5);
   }

   public void trace(int var1, String var2, String var3, String var4, Object[] var5, Throwable var6) {
      Level var7 = this.mapJULLevel(var1);
      if (this.julLogger.isLoggable(var7)) {
         this.logToJsr47(var7, var2, var3, this.catalogID, this.traceMessageCatalog, var4, var5, var6);
      }

   }

   public void warning(String var1, String var2, String var3) {
      this.log(2, var1, var2, var3, (Object[])null, (Throwable)null);
   }

   public void warning(String var1, String var2, String var3, Object[] var4) {
      this.log(2, var1, var2, var3, var4, (Throwable)null);
   }

   public void warning(String var1, String var2, String var3, Object[] var4, Throwable var5) {
      this.log(2, var1, var2, var3, var4, var5);
   }
}
