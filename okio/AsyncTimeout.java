package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001b\u001cB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u0004J\u0012\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\fH\u0014J%\u0010\u0016\u001a\u0002H\u0017\"\u0004\b\u0000\u0010\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00170\u0019H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001d"},
   d2 = {"Lokio/AsyncTimeout;", "Lokio/Timeout;", "()V", "inQueue", "", "next", "timeoutAt", "", "access$newTimeoutException", "Ljava/io/IOException;", "cause", "enter", "", "exit", "newTimeoutException", "remainingNanos", "now", "sink", "Lokio/Sink;", "source", "Lokio/Source;", "timedOut", "withTimeout", "T", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Companion", "Watchdog", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public class AsyncTimeout extends Timeout {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final long IDLE_TIMEOUT_MILLIS;
   private static final long IDLE_TIMEOUT_NANOS;
   private static final int TIMEOUT_WRITE_SIZE = 65536;
   private static AsyncTimeout head;
   private boolean inQueue;
   private AsyncTimeout next;
   private long timeoutAt;

   static {
      long var0 = TimeUnit.SECONDS.toMillis(60L);
      IDLE_TIMEOUT_MILLIS = var0;
      IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(var0);
   }

   private final long remainingNanos(long var1) {
      return this.timeoutAt - var1;
   }

   public final IOException access$newTimeoutException(IOException var1) {
      return this.newTimeoutException(var1);
   }

   public final void enter() {
      long var2 = this.timeoutNanos();
      boolean var1 = this.hasDeadline();
      if (var2 != 0L || var1) {
         Companion.scheduleTimeout(this, var2, var1);
      }
   }

   public final boolean exit() {
      return Companion.cancelScheduledTimeout(this);
   }

   protected IOException newTimeoutException(IOException var1) {
      InterruptedIOException var2 = new InterruptedIOException("timeout");
      if (var1 != null) {
         var2.initCause((Throwable)var1);
      }

      return (IOException)var2;
   }

   public final Sink sink(Sink var1) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      return (Sink)(new Sink(this, var1) {
         final Sink $sink;
         final AsyncTimeout this$0;

         {
            this.this$0 = var1;
            this.$sink = var2;
         }

         public void close() {
            AsyncTimeout var2 = this.this$0;
            Sink var1 = this.$sink;
            var2.enter();

            label297: {
               Throwable var40;
               Throwable var10000;
               label301: {
                  IOException var39;
                  boolean var10001;
                  try {
                     try {
                        var1.close();
                        Unit var41 = Unit.INSTANCE;
                        break label297;
                     } catch (IOException var37) {
                        var39 = var37;
                     }
                  } catch (Throwable var38) {
                     var10000 = var38;
                     var10001 = false;
                     break label301;
                  }

                  label302: {
                     try {
                        if (!var2.exit()) {
                           break label302;
                        }
                     } catch (Throwable var36) {
                        var10000 = var36;
                        var10001 = false;
                        break label301;
                     }

                     try {
                        var39 = var2.access$newTimeoutException(var39);
                     } catch (Throwable var35) {
                        var10000 = var35;
                        var10001 = false;
                        break label301;
                     }
                  }

                  try {
                     var40 = (Throwable)var39;
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label301;
                  }

                  label279:
                  try {
                     throw var40;
                  } catch (Throwable var33) {
                     var10000 = var33;
                     var10001 = false;
                     break label279;
                  }
               }

               var40 = var10000;
               var2.exit();
               throw var40;
            }

            if (var2.exit()) {
               throw var2.access$newTimeoutException((IOException)null);
            }
         }

         public void flush() {
            AsyncTimeout var2 = this.this$0;
            Sink var1 = this.$sink;
            var2.enter();

            label297: {
               Throwable var40;
               Throwable var10000;
               label301: {
                  IOException var39;
                  boolean var10001;
                  try {
                     try {
                        var1.flush();
                        Unit var41 = Unit.INSTANCE;
                        break label297;
                     } catch (IOException var37) {
                        var39 = var37;
                     }
                  } catch (Throwable var38) {
                     var10000 = var38;
                     var10001 = false;
                     break label301;
                  }

                  label302: {
                     try {
                        if (!var2.exit()) {
                           break label302;
                        }
                     } catch (Throwable var36) {
                        var10000 = var36;
                        var10001 = false;
                        break label301;
                     }

                     try {
                        var39 = var2.access$newTimeoutException(var39);
                     } catch (Throwable var35) {
                        var10000 = var35;
                        var10001 = false;
                        break label301;
                     }
                  }

                  try {
                     var40 = (Throwable)var39;
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label301;
                  }

                  label279:
                  try {
                     throw var40;
                  } catch (Throwable var33) {
                     var10000 = var33;
                     var10001 = false;
                     break label279;
                  }
               }

               var40 = var10000;
               var2.exit();
               throw var40;
            }

            if (var2.exit()) {
               throw var2.access$newTimeoutException((IOException)null);
            }
         }

         public AsyncTimeout timeout() {
            return this.this$0;
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("AsyncTimeout.sink(");
            var1.append(this.$sink);
            var1.append(')');
            return var1.toString();
         }

         public void write(Buffer var1, long var2) {
            Intrinsics.checkNotNullParameter(var1, "source");
            _UtilKt.checkOffsetAndCount(var1.size(), 0L, var2);

            while(true) {
               long var4 = 0L;
               if (var2 <= 0L) {
                  return;
               }

               Segment var8 = var1.head;
               Intrinsics.checkNotNull(var8);

               long var6;
               while(true) {
                  var6 = var4;
                  if (var4 >= 65536L) {
                     break;
                  }

                  var4 += (long)(var8.limit - var8.pos);
                  if (var4 >= var2) {
                     var6 = var2;
                     break;
                  }

                  var8 = var8.next;
                  Intrinsics.checkNotNull(var8);
               }

               AsyncTimeout var48 = this.this$0;
               Sink var9 = this.$sink;
               var48.enter();

               label426: {
                  Throwable var47;
                  Throwable var10000;
                  label433: {
                     IOException var46;
                     boolean var10001;
                     try {
                        try {
                           var9.write(var1, var6);
                           Unit var49 = Unit.INSTANCE;
                           break label426;
                        } catch (IOException var44) {
                           var46 = var44;
                        }
                     } catch (Throwable var45) {
                        var10000 = var45;
                        var10001 = false;
                        break label433;
                     }

                     label434: {
                        try {
                           if (!var48.exit()) {
                              break label434;
                           }
                        } catch (Throwable var43) {
                           var10000 = var43;
                           var10001 = false;
                           break label433;
                        }

                        try {
                           var46 = var48.access$newTimeoutException(var46);
                        } catch (Throwable var42) {
                           var10000 = var42;
                           var10001 = false;
                           break label433;
                        }
                     }

                     try {
                        var47 = (Throwable)var46;
                     } catch (Throwable var41) {
                        var10000 = var41;
                        var10001 = false;
                        break label433;
                     }

                     label408:
                     try {
                        throw var47;
                     } catch (Throwable var40) {
                        var10000 = var40;
                        var10001 = false;
                        break label408;
                     }
                  }

                  var47 = var10000;
                  var48.exit();
                  throw var47;
               }

               if (var48.exit()) {
                  throw var48.access$newTimeoutException((IOException)null);
               }

               var2 -= var6;
            }
         }
      });
   }

   public final Source source(Source var1) {
      Intrinsics.checkNotNullParameter(var1, "source");
      return (Source)(new Source(this, var1) {
         final Source $source;
         final AsyncTimeout this$0;

         {
            this.this$0 = var1;
            this.$source = var2;
         }

         public void close() {
            AsyncTimeout var2 = this.this$0;
            Source var1 = this.$source;
            var2.enter();

            label297: {
               Throwable var40;
               Throwable var10000;
               label301: {
                  IOException var39;
                  boolean var10001;
                  try {
                     try {
                        var1.close();
                        Unit var41 = Unit.INSTANCE;
                        break label297;
                     } catch (IOException var37) {
                        var39 = var37;
                     }
                  } catch (Throwable var38) {
                     var10000 = var38;
                     var10001 = false;
                     break label301;
                  }

                  label302: {
                     try {
                        if (!var2.exit()) {
                           break label302;
                        }
                     } catch (Throwable var36) {
                        var10000 = var36;
                        var10001 = false;
                        break label301;
                     }

                     try {
                        var39 = var2.access$newTimeoutException(var39);
                     } catch (Throwable var35) {
                        var10000 = var35;
                        var10001 = false;
                        break label301;
                     }
                  }

                  try {
                     var40 = (Throwable)var39;
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label301;
                  }

                  label279:
                  try {
                     throw var40;
                  } catch (Throwable var33) {
                     var10000 = var33;
                     var10001 = false;
                     break label279;
                  }
               }

               var40 = var10000;
               var2.exit();
               throw var40;
            }

            if (var2.exit()) {
               throw var2.access$newTimeoutException((IOException)null);
            }
         }

         public long read(Buffer var1, long var2) {
            Intrinsics.checkNotNullParameter(var1, "sink");
            AsyncTimeout var4 = this.this$0;
            Source var5 = this.$source;
            var4.enter();

            label297: {
               Throwable var43;
               Throwable var10000;
               label301: {
                  IOException var42;
                  boolean var10001;
                  try {
                     try {
                        var2 = var5.read(var1, var2);
                        break label297;
                     } catch (IOException var40) {
                        var42 = var40;
                     }
                  } catch (Throwable var41) {
                     var10000 = var41;
                     var10001 = false;
                     break label301;
                  }

                  label302: {
                     try {
                        if (!var4.exit()) {
                           break label302;
                        }
                     } catch (Throwable var39) {
                        var10000 = var39;
                        var10001 = false;
                        break label301;
                     }

                     try {
                        var42 = var4.access$newTimeoutException(var42);
                     } catch (Throwable var38) {
                        var10000 = var38;
                        var10001 = false;
                        break label301;
                     }
                  }

                  try {
                     var43 = (Throwable)var42;
                  } catch (Throwable var37) {
                     var10000 = var37;
                     var10001 = false;
                     break label301;
                  }

                  label279:
                  try {
                     throw var43;
                  } catch (Throwable var36) {
                     var10000 = var36;
                     var10001 = false;
                     break label279;
                  }
               }

               var43 = var10000;
               var4.exit();
               throw var43;
            }

            if (!var4.exit()) {
               return var2;
            } else {
               throw var4.access$newTimeoutException((IOException)null);
            }
         }

         public AsyncTimeout timeout() {
            return this.this$0;
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("AsyncTimeout.source(");
            var1.append(this.$source);
            var1.append(')');
            return var1.toString();
         }
      });
   }

   protected void timedOut() {
   }

   public final <T> T withTimeout(Function0<? extends T> var1) {
      Intrinsics.checkNotNullParameter(var1, "block");
      this.enter();

      Object var40;
      label297: {
         Throwable var39;
         Throwable var10000;
         label301: {
            IOException var38;
            boolean var10001;
            try {
               try {
                  var40 = var1.invoke();
                  break label297;
               } catch (IOException var36) {
                  var38 = var36;
               }
            } catch (Throwable var37) {
               var10000 = var37;
               var10001 = false;
               break label301;
            }

            label302: {
               try {
                  if (!this.exit()) {
                     break label302;
                  }
               } catch (Throwable var35) {
                  var10000 = var35;
                  var10001 = false;
                  break label301;
               }

               try {
                  var38 = this.access$newTimeoutException(var38);
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label301;
               }
            }

            try {
               var39 = (Throwable)var38;
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label301;
            }

            label279:
            try {
               throw var39;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label279;
            }
         }

         var39 = var10000;
         InlineMarker.finallyStart(1);
         this.exit();
         InlineMarker.finallyEnd(1);
         throw var39;
      }

      InlineMarker.finallyStart(1);
      if (!this.exit()) {
         InlineMarker.finallyEnd(1);
         return var40;
      } else {
         throw this.access$newTimeoutException((IOException)null);
      }
   }

   @Metadata(
      d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0002J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"},
      d2 = {"Lokio/AsyncTimeout$Companion;", "", "()V", "IDLE_TIMEOUT_MILLIS", "", "IDLE_TIMEOUT_NANOS", "TIMEOUT_WRITE_SIZE", "", "head", "Lokio/AsyncTimeout;", "awaitTimeout", "awaitTimeout$okio", "cancelScheduledTimeout", "", "node", "scheduleTimeout", "", "timeoutNanos", "hasDeadline", "okio"},
      k = 1,
      mv = {1, 5, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final boolean cancelScheduledTimeout(AsyncTimeout var1) {
         Class var4 = AsyncTimeout.class;
         synchronized(var4){}

         Throwable var10000;
         label232: {
            boolean var10001;
            boolean var2;
            try {
               var2 = var1.inQueue;
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label232;
            }

            if (!var2) {
               return false;
            }

            AsyncTimeout var3;
            try {
               var1.inQueue = false;
               var3 = AsyncTimeout.head;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label232;
            }

            while(true) {
               if (var3 == null) {
                  return true;
               }

               label217: {
                  try {
                     if (var3.next != var1) {
                        break label217;
                     }

                     var3.next = var1.next;
                     var1.next = null;
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break;
                  }

                  return false;
               }

               try {
                  var3 = var3.next;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var25 = var10000;
         throw var25;
      }

      private final void scheduleTimeout(AsyncTimeout var1, long var2, boolean var4) {
         Class var9 = AsyncTimeout.class;
         synchronized(var9){}

         Throwable var10000;
         label1378: {
            boolean var10001;
            AsyncTimeout var171;
            label1369: {
               try {
                  if (var1.inQueue ^ true) {
                     var1.inQueue = true;
                     if (AsyncTimeout.head == null) {
                        Companion var8 = AsyncTimeout.Companion;
                        var171 = new AsyncTimeout();
                        AsyncTimeout.head = var171;
                        Watchdog var172 = new Watchdog();
                        var172.start();
                     }
                     break label1369;
                  }
               } catch (Throwable var166) {
                  var10000 = var166;
                  var10001 = false;
                  break label1378;
               }

               try {
                  IllegalStateException var167 = new IllegalStateException("Unbalanced enter/exit".toString());
                  throw (Throwable)var167;
               } catch (Throwable var165) {
                  var10000 = var165;
                  var10001 = false;
                  break label1378;
               }
            }

            long var6;
            try {
               var6 = System.nanoTime();
            } catch (Throwable var164) {
               var10000 = var164;
               var10001 = false;
               break label1378;
            }

            long var173;
            int var5 = (var173 = var2 - 0L) == 0L ? 0 : (var173 < 0L ? -1 : 1);
            if (var5 != 0 && var4) {
               try {
                  var1.timeoutAt = Math.min(var2, var1.deadlineNanoTime() - var6) + var6;
               } catch (Throwable var163) {
                  var10000 = var163;
                  var10001 = false;
                  break label1378;
               }
            } else if (var5 != 0) {
               try {
                  var1.timeoutAt = var2 + var6;
               } catch (Throwable var162) {
                  var10000 = var162;
                  var10001 = false;
                  break label1378;
               }
            } else {
               if (!var4) {
                  try {
                     AssertionError var168 = new AssertionError();
                     throw var168;
                  } catch (Throwable var160) {
                     var10000 = var160;
                     var10001 = false;
                     break label1378;
                  }
               }

               try {
                  var1.timeoutAt = var1.deadlineNanoTime();
               } catch (Throwable var161) {
                  var10000 = var161;
                  var10001 = false;
                  break label1378;
               }
            }

            try {
               var2 = var1.remainingNanos(var6);
               var171 = AsyncTimeout.head;
               Intrinsics.checkNotNull(var171);
            } catch (Throwable var158) {
               var10000 = var158;
               var10001 = false;
               break label1378;
            }

            while(true) {
               label1336:
               try {
                  if (var171.next != null) {
                     AsyncTimeout var10 = var171.next;
                     Intrinsics.checkNotNull(var10);
                     if (var2 >= var10.remainingNanos(var6)) {
                        break label1336;
                     }
                  }
                  break;
               } catch (Throwable var159) {
                  var10000 = var159;
                  var10001 = false;
                  break label1378;
               }

               try {
                  var171 = var171.next;
                  Intrinsics.checkNotNull(var171);
               } catch (Throwable var157) {
                  var10000 = var157;
                  var10001 = false;
                  break label1378;
               }
            }

            try {
               var1.next = var171.next;
               var171.next = var1;
               if (var171 == AsyncTimeout.head) {
                  ((Object)AsyncTimeout.class).notify();
               }
            } catch (Throwable var156) {
               var10000 = var156;
               var10001 = false;
               break label1378;
            }

            try {
               Unit var169 = Unit.INSTANCE;
            } catch (Throwable var155) {
               var10000 = var155;
               var10001 = false;
               break label1378;
            }

            return;
         }

         Throwable var170 = var10000;
         throw var170;
      }

      public final AsyncTimeout awaitTimeout$okio() throws InterruptedException {
         AsyncTimeout var5 = AsyncTimeout.head;
         Intrinsics.checkNotNull(var5);
         AsyncTimeout var6 = var5.next;
         var5 = null;
         long var1;
         if (var6 != null) {
            var1 = var6.remainingNanos(System.nanoTime());
            if (var1 > 0L) {
               long var3 = var1 / 1000000L;
               ((Object)AsyncTimeout.class).wait(var3, (int)(var1 - 1000000L * var3));
               return null;
            } else {
               var5 = AsyncTimeout.head;
               Intrinsics.checkNotNull(var5);
               var5.next = var6.next;
               var6.next = null;
               return var6;
            }
         } else {
            var1 = System.nanoTime();
            ((Object)AsyncTimeout.class).wait(AsyncTimeout.IDLE_TIMEOUT_MILLIS);
            var6 = AsyncTimeout.head;
            Intrinsics.checkNotNull(var6);
            if (var6.next == null && System.nanoTime() - var1 >= AsyncTimeout.IDLE_TIMEOUT_NANOS) {
               var5 = AsyncTimeout.head;
            } else {
               var6 = (AsyncTimeout)null;
            }

            return var5;
         }
      }
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"},
      d2 = {"Lokio/AsyncTimeout$Watchdog;", "Ljava/lang/Thread;", "()V", "run", "", "okio"},
      k = 1,
      mv = {1, 5, 1},
      xi = 48
   )
   private static final class Watchdog extends Thread {
      public Watchdog() {
         super("Okio Watchdog");
         this.setDaemon(true);
      }

      public void run() {
         // $FF: Couldn't be decompiled
      }
   }
}
