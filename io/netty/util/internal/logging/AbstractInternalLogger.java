package io.netty.util.internal.logging;

import io.netty.util.internal.StringUtil;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.Objects;

public abstract class AbstractInternalLogger implements InternalLogger, Serializable {
   private static final String EXCEPTION_MESSAGE = "Unexpected exception:";
   private static final long serialVersionUID = -6382972526573193470L;
   private final String name;

   protected AbstractInternalLogger(String var1) {
      Objects.requireNonNull(var1, "name");
      this.name = var1;
   }

   public void debug(Throwable var1) {
      this.debug("Unexpected exception:", var1);
   }

   public void error(Throwable var1) {
      this.error("Unexpected exception:", var1);
   }

   public void info(Throwable var1) {
      this.info("Unexpected exception:", var1);
   }

   public boolean isEnabled(InternalLogLevel var1) {
      int var2 = null.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel[var1.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 != 4) {
                  if (var2 == 5) {
                     return this.isErrorEnabled();
                  } else {
                     throw new Error();
                  }
               } else {
                  return this.isWarnEnabled();
               }
            } else {
               return this.isInfoEnabled();
            }
         } else {
            return this.isDebugEnabled();
         }
      } else {
         return this.isTraceEnabled();
      }
   }

   public void log(InternalLogLevel var1, String var2) {
      int var3 = null.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel[var1.ordinal()];
      if (var3 != 1) {
         if (var3 != 2) {
            if (var3 != 3) {
               if (var3 != 4) {
                  if (var3 != 5) {
                     throw new Error();
                  }

                  this.error(var2);
               } else {
                  this.warn(var2);
               }
            } else {
               this.info(var2);
            }
         } else {
            this.debug(var2);
         }
      } else {
         this.trace(var2);
      }

   }

   public void log(InternalLogLevel var1, String var2, Object var3) {
      int var4 = null.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel[var1.ordinal()];
      if (var4 != 1) {
         if (var4 != 2) {
            if (var4 != 3) {
               if (var4 != 4) {
                  if (var4 != 5) {
                     throw new Error();
                  }

                  this.error(var2, var3);
               } else {
                  this.warn(var2, var3);
               }
            } else {
               this.info(var2, var3);
            }
         } else {
            this.debug(var2, var3);
         }
      } else {
         this.trace(var2, var3);
      }

   }

   public void log(InternalLogLevel var1, String var2, Object var3, Object var4) {
      int var5 = null.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel[var1.ordinal()];
      if (var5 != 1) {
         if (var5 != 2) {
            if (var5 != 3) {
               if (var5 != 4) {
                  if (var5 != 5) {
                     throw new Error();
                  }

                  this.error(var2, var3, var4);
               } else {
                  this.warn(var2, var3, var4);
               }
            } else {
               this.info(var2, var3, var4);
            }
         } else {
            this.debug(var2, var3, var4);
         }
      } else {
         this.trace(var2, var3, var4);
      }

   }

   public void log(InternalLogLevel var1, String var2, Throwable var3) {
      int var4 = null.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel[var1.ordinal()];
      if (var4 != 1) {
         if (var4 != 2) {
            if (var4 != 3) {
               if (var4 != 4) {
                  if (var4 != 5) {
                     throw new Error();
                  }

                  this.error(var2, var3);
               } else {
                  this.warn(var2, var3);
               }
            } else {
               this.info(var2, var3);
            }
         } else {
            this.debug(var2, var3);
         }
      } else {
         this.trace(var2, var3);
      }

   }

   public void log(InternalLogLevel var1, String var2, Object... var3) {
      int var4 = null.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel[var1.ordinal()];
      if (var4 != 1) {
         if (var4 != 2) {
            if (var4 != 3) {
               if (var4 != 4) {
                  if (var4 != 5) {
                     throw new Error();
                  }

                  this.error(var2, var3);
               } else {
                  this.warn(var2, var3);
               }
            } else {
               this.info(var2, var3);
            }
         } else {
            this.debug(var2, var3);
         }
      } else {
         this.trace(var2, var3);
      }

   }

   public void log(InternalLogLevel var1, Throwable var2) {
      int var3 = null.$SwitchMap$io$netty$util$internal$logging$InternalLogLevel[var1.ordinal()];
      if (var3 != 1) {
         if (var3 != 2) {
            if (var3 != 3) {
               if (var3 != 4) {
                  if (var3 != 5) {
                     throw new Error();
                  }

                  this.error(var2);
               } else {
                  this.warn(var2);
               }
            } else {
               this.info(var2);
            }
         } else {
            this.debug(var2);
         }
      } else {
         this.trace(var2);
      }

   }

   public String name() {
      return this.name;
   }

   protected Object readResolve() throws ObjectStreamException {
      return InternalLoggerFactory.getInstance(this.name());
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append('(');
      var1.append(this.name());
      var1.append(')');
      return var1.toString();
   }

   public void trace(Throwable var1) {
      this.trace("Unexpected exception:", var1);
   }

   public void warn(Throwable var1) {
      this.warn("Unexpected exception:", var1);
   }
}
