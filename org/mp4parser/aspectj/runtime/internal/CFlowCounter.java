package org.mp4parser.aspectj.runtime.internal;

import org.mp4parser.aspectj.runtime.internal.cflowstack.ThreadCounter;
import org.mp4parser.aspectj.runtime.internal.cflowstack.ThreadStackFactory;
import org.mp4parser.aspectj.runtime.internal.cflowstack.ThreadStackFactoryImpl;
import org.mp4parser.aspectj.runtime.internal.cflowstack.ThreadStackFactoryImpl11;

public class CFlowCounter {
   private static ThreadStackFactory tsFactory;
   private ThreadCounter flowHeightHandler;

   static {
      selectFactoryForVMVersion();
   }

   public CFlowCounter() {
      this.flowHeightHandler = tsFactory.getNewThreadCounter();
   }

   private static String getSystemPropertyWithoutSecurityException(String var0, String var1) {
      try {
         var0 = System.getProperty(var0, var1);
         return var0;
      } catch (SecurityException var2) {
         return var1;
      }
   }

   private static ThreadStackFactory getThreadLocalStackFactory() {
      return new ThreadStackFactoryImpl();
   }

   private static ThreadStackFactory getThreadLocalStackFactoryFor11() {
      return new ThreadStackFactoryImpl11();
   }

   public static String getThreadStackFactoryClassName() {
      return tsFactory.getClass().getName();
   }

   private static void selectFactoryForVMVersion() {
      boolean var0;
      label21: {
         String var2 = getSystemPropertyWithoutSecurityException("aspectj.runtime.cflowstack.usethreadlocal", "unspecified");
         boolean var1 = var2.equals("unspecified");
         var0 = false;
         if (var1) {
            if (System.getProperty("java.class.version", "0.0").compareTo("46.0") < 0) {
               break label21;
            }
         } else if (!var2.equals("yes") && !var2.equals("true")) {
            break label21;
         }

         var0 = true;
      }

      if (var0) {
         tsFactory = getThreadLocalStackFactory();
      } else {
         tsFactory = getThreadLocalStackFactoryFor11();
      }

   }

   public void dec() {
      this.flowHeightHandler.dec();
      if (!this.flowHeightHandler.isNotZero()) {
         this.flowHeightHandler.removeThreadCounter();
      }

   }

   public void inc() {
      this.flowHeightHandler.inc();
   }

   public boolean isValid() {
      return this.flowHeightHandler.isNotZero();
   }
}
