package io.netty.util.internal.logging;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.spi.ExtendedLogger;
import org.apache.logging.log4j.spi.ExtendedLoggerWrapper;

class Log4J2Logger extends ExtendedLoggerWrapper implements InternalLogger {
   private static final String EXCEPTION_MESSAGE = "Unexpected exception:";
   private static final long serialVersionUID = 5485418394879791397L;

   Log4J2Logger(Logger var1) {
      super((ExtendedLogger)var1, var1.getName(), var1.getMessageFactory());
   }

   public void debug(Throwable var1) {
      this.log((Level)Level.DEBUG, "Unexpected exception:", (Throwable)var1);
   }

   public void error(Throwable var1) {
      this.log((Level)Level.ERROR, "Unexpected exception:", (Throwable)var1);
   }

   public void info(Throwable var1) {
      this.log((Level)Level.INFO, "Unexpected exception:", (Throwable)var1);
   }

   public boolean isEnabled(InternalLogLevel var1) {
      return this.isEnabled(this.toLevel(var1));
   }

   public void log(InternalLogLevel var1, String var2) {
      this.log((Level)this.toLevel(var1), (String)var2);
   }

   public void log(InternalLogLevel var1, String var2, Object var3) {
      this.log((Level)this.toLevel(var1), var2, (Object)var3);
   }

   public void log(InternalLogLevel var1, String var2, Object var3, Object var4) {
      this.log(this.toLevel(var1), var2, var3, var4);
   }

   public void log(InternalLogLevel var1, String var2, Throwable var3) {
      this.log((Level)this.toLevel(var1), var2, (Throwable)var3);
   }

   public void log(InternalLogLevel var1, String var2, Object... var3) {
      this.log((Level)this.toLevel(var1), var2, (Object[])var3);
   }

   public void log(InternalLogLevel var1, Throwable var2) {
      this.log((Level)this.toLevel(var1), "Unexpected exception:", (Throwable)var2);
   }

   public String name() {
      return this.getName();
   }

   protected Level toLevel(InternalLogLevel var1) {
      int var2 = null.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel[var1.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 != 4) {
                  if (var2 == 5) {
                     return Level.TRACE;
                  } else {
                     throw new Error();
                  }
               } else {
                  return Level.ERROR;
               }
            } else {
               return Level.WARN;
            }
         } else {
            return Level.DEBUG;
         }
      } else {
         return Level.INFO;
      }
   }

   public void trace(Throwable var1) {
      this.log((Level)Level.TRACE, "Unexpected exception:", (Throwable)var1);
   }

   public void warn(Throwable var1) {
      this.log((Level)Level.WARN, "Unexpected exception:", (Throwable)var1);
   }
}
