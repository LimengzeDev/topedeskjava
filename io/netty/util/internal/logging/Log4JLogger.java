package io.netty.util.internal.logging;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;

class Log4JLogger extends AbstractInternalLogger {
   static final String FQCN = "io.netty.util.internal.logging.Log4JLogger";
   private static final long serialVersionUID = 2851357342488183058L;
   final transient Logger logger;
   final boolean traceCapable;

   Log4JLogger(Logger var1) {
      super(var1.getName());
      this.logger = var1;
      this.traceCapable = this.isTraceCapable();
   }

   private boolean isTraceCapable() {
      try {
         this.logger.isTraceEnabled();
         return true;
      } catch (NoSuchMethodError var2) {
         return false;
      }
   }

   public void debug(String var1) {
      this.logger.log(FQCN, Level.DEBUG, var1, (Throwable)null);
   }

   public void debug(String var1, Object var2) {
      if (this.logger.isDebugEnabled()) {
         FormattingTuple var3 = MessageFormatter.format(var1, var2);
         this.logger.log(FQCN, Level.DEBUG, var3.getMessage(), var3.getThrowable());
      }

   }

   public void debug(String var1, Object var2, Object var3) {
      if (this.logger.isDebugEnabled()) {
         FormattingTuple var4 = MessageFormatter.format(var1, var2, var3);
         this.logger.log(FQCN, Level.DEBUG, var4.getMessage(), var4.getThrowable());
      }

   }

   public void debug(String var1, Throwable var2) {
      this.logger.log(FQCN, Level.DEBUG, var1, var2);
   }

   public void debug(String var1, Object... var2) {
      if (this.logger.isDebugEnabled()) {
         FormattingTuple var3 = MessageFormatter.arrayFormat(var1, var2);
         this.logger.log(FQCN, Level.DEBUG, var3.getMessage(), var3.getThrowable());
      }

   }

   public void error(String var1) {
      this.logger.log(FQCN, Level.ERROR, var1, (Throwable)null);
   }

   public void error(String var1, Object var2) {
      if (this.logger.isEnabledFor(Level.ERROR)) {
         FormattingTuple var3 = MessageFormatter.format(var1, var2);
         this.logger.log(FQCN, Level.ERROR, var3.getMessage(), var3.getThrowable());
      }

   }

   public void error(String var1, Object var2, Object var3) {
      if (this.logger.isEnabledFor(Level.ERROR)) {
         FormattingTuple var4 = MessageFormatter.format(var1, var2, var3);
         this.logger.log(FQCN, Level.ERROR, var4.getMessage(), var4.getThrowable());
      }

   }

   public void error(String var1, Throwable var2) {
      this.logger.log(FQCN, Level.ERROR, var1, var2);
   }

   public void error(String var1, Object... var2) {
      if (this.logger.isEnabledFor(Level.ERROR)) {
         FormattingTuple var3 = MessageFormatter.arrayFormat(var1, var2);
         this.logger.log(FQCN, Level.ERROR, var3.getMessage(), var3.getThrowable());
      }

   }

   public void info(String var1) {
      this.logger.log(FQCN, Level.INFO, var1, (Throwable)null);
   }

   public void info(String var1, Object var2) {
      if (this.logger.isInfoEnabled()) {
         FormattingTuple var3 = MessageFormatter.format(var1, var2);
         this.logger.log(FQCN, Level.INFO, var3.getMessage(), var3.getThrowable());
      }

   }

   public void info(String var1, Object var2, Object var3) {
      if (this.logger.isInfoEnabled()) {
         FormattingTuple var4 = MessageFormatter.format(var1, var2, var3);
         this.logger.log(FQCN, Level.INFO, var4.getMessage(), var4.getThrowable());
      }

   }

   public void info(String var1, Throwable var2) {
      this.logger.log(FQCN, Level.INFO, var1, var2);
   }

   public void info(String var1, Object... var2) {
      if (this.logger.isInfoEnabled()) {
         FormattingTuple var3 = MessageFormatter.arrayFormat(var1, var2);
         this.logger.log(FQCN, Level.INFO, var3.getMessage(), var3.getThrowable());
      }

   }

   public boolean isDebugEnabled() {
      return this.logger.isDebugEnabled();
   }

   public boolean isErrorEnabled() {
      return this.logger.isEnabledFor(Level.ERROR);
   }

   public boolean isInfoEnabled() {
      return this.logger.isInfoEnabled();
   }

   public boolean isTraceEnabled() {
      return this.traceCapable ? this.logger.isTraceEnabled() : this.logger.isDebugEnabled();
   }

   public boolean isWarnEnabled() {
      return this.logger.isEnabledFor(Level.WARN);
   }

   public void trace(String var1) {
      Logger var3 = this.logger;
      String var4 = FQCN;
      Level var2;
      if (this.traceCapable) {
         var2 = Level.TRACE;
      } else {
         var2 = Level.DEBUG;
      }

      var3.log(var4, var2, var1, (Throwable)null);
   }

   public void trace(String var1, Object var2) {
      if (this.isTraceEnabled()) {
         FormattingTuple var6 = MessageFormatter.format(var1, var2);
         Logger var4 = this.logger;
         String var3 = FQCN;
         Level var5;
         if (this.traceCapable) {
            var5 = Level.TRACE;
         } else {
            var5 = Level.DEBUG;
         }

         var4.log(var3, var5, var6.getMessage(), var6.getThrowable());
      }

   }

   public void trace(String var1, Object var2, Object var3) {
      if (this.isTraceEnabled()) {
         FormattingTuple var4 = MessageFormatter.format(var1, var2, var3);
         Logger var6 = this.logger;
         String var7 = FQCN;
         Level var5;
         if (this.traceCapable) {
            var5 = Level.TRACE;
         } else {
            var5 = Level.DEBUG;
         }

         var6.log(var7, var5, var4.getMessage(), var4.getThrowable());
      }

   }

   public void trace(String var1, Throwable var2) {
      Logger var4 = this.logger;
      String var5 = FQCN;
      Level var3;
      if (this.traceCapable) {
         var3 = Level.TRACE;
      } else {
         var3 = Level.DEBUG;
      }

      var4.log(var5, var3, var1, var2);
   }

   public void trace(String var1, Object... var2) {
      if (this.isTraceEnabled()) {
         FormattingTuple var4 = MessageFormatter.arrayFormat(var1, var2);
         Logger var3 = this.logger;
         String var6 = FQCN;
         Level var5;
         if (this.traceCapable) {
            var5 = Level.TRACE;
         } else {
            var5 = Level.DEBUG;
         }

         var3.log(var6, var5, var4.getMessage(), var4.getThrowable());
      }

   }

   public void warn(String var1) {
      this.logger.log(FQCN, Level.WARN, var1, (Throwable)null);
   }

   public void warn(String var1, Object var2) {
      if (this.logger.isEnabledFor(Level.WARN)) {
         FormattingTuple var3 = MessageFormatter.format(var1, var2);
         this.logger.log(FQCN, Level.WARN, var3.getMessage(), var3.getThrowable());
      }

   }

   public void warn(String var1, Object var2, Object var3) {
      if (this.logger.isEnabledFor(Level.WARN)) {
         FormattingTuple var4 = MessageFormatter.format(var1, var2, var3);
         this.logger.log(FQCN, Level.WARN, var4.getMessage(), var4.getThrowable());
      }

   }

   public void warn(String var1, Throwable var2) {
      this.logger.log(FQCN, Level.WARN, var1, var2);
   }

   public void warn(String var1, Object... var2) {
      if (this.logger.isEnabledFor(Level.WARN)) {
         FormattingTuple var3 = MessageFormatter.arrayFormat(var1, var2);
         this.logger.log(FQCN, Level.WARN, var3.getMessage(), var3.getThrowable());
      }

   }
}
