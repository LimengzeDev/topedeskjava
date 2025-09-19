package org.eclipse.paho.client.mqttv3.logging;

import java.util.ResourceBundle;

public interface Logger {
   int CONFIG = 4;
   int FINE = 5;
   int FINER = 6;
   int FINEST = 7;
   int INFO = 3;
   int SEVERE = 1;
   int WARNING = 2;

   void config(String var1, String var2, String var3);

   void config(String var1, String var2, String var3, Object[] var4);

   void config(String var1, String var2, String var3, Object[] var4, Throwable var5);

   void dumpTrace();

   void fine(String var1, String var2, String var3);

   void fine(String var1, String var2, String var3, Object[] var4);

   void fine(String var1, String var2, String var3, Object[] var4, Throwable var5);

   void finer(String var1, String var2, String var3);

   void finer(String var1, String var2, String var3, Object[] var4);

   void finer(String var1, String var2, String var3, Object[] var4, Throwable var5);

   void finest(String var1, String var2, String var3);

   void finest(String var1, String var2, String var3, Object[] var4);

   void finest(String var1, String var2, String var3, Object[] var4, Throwable var5);

   String formatMessage(String var1, Object[] var2);

   void info(String var1, String var2, String var3);

   void info(String var1, String var2, String var3, Object[] var4);

   void info(String var1, String var2, String var3, Object[] var4, Throwable var5);

   void initialise(ResourceBundle var1, String var2, String var3);

   boolean isLoggable(int var1);

   void log(int var1, String var2, String var3, String var4, Object[] var5, Throwable var6);

   void setResourceName(String var1);

   void severe(String var1, String var2, String var3);

   void severe(String var1, String var2, String var3, Object[] var4);

   void severe(String var1, String var2, String var3, Object[] var4, Throwable var5);

   void trace(int var1, String var2, String var3, String var4, Object[] var5, Throwable var6);

   void warning(String var1, String var2, String var3);

   void warning(String var1, String var2, String var3, Object[] var4);

   void warning(String var1, String var2, String var3, Object[] var4, Throwable var5);
}
