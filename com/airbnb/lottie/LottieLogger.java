package com.airbnb.lottie;

public interface LottieLogger {
   void debug(String var1);

   void debug(String var1, Throwable var2);

   void error(String var1, Throwable var2);

   void warning(String var1);

   void warning(String var1, Throwable var2);
}
