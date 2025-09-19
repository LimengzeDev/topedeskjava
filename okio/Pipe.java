package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u0010J\r\u0010\u0017\u001a\u00020\u0010H\u0007¢\u0006\u0002\b$J\r\u0010\u001b\u001a\u00020\u001cH\u0007¢\u0006\u0002\b%J&\u0010&\u001a\u00020\"*\u00020\u00102\u0017\u0010'\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\"0(¢\u0006\u0002\b)H\u0082\bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u00020\u00108G¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u0013\u0010\u001b\u001a\u00020\u001c8G¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000e¨\u0006*"},
   d2 = {"Lokio/Pipe;", "", "maxBufferSize", "", "(J)V", "buffer", "Lokio/Buffer;", "getBuffer$okio", "()Lokio/Buffer;", "canceled", "", "getCanceled$okio", "()Z", "setCanceled$okio", "(Z)V", "foldedSink", "Lokio/Sink;", "getFoldedSink$okio", "()Lokio/Sink;", "setFoldedSink$okio", "(Lokio/Sink;)V", "getMaxBufferSize$okio", "()J", "sink", "sinkClosed", "getSinkClosed$okio", "setSinkClosed$okio", "source", "Lokio/Source;", "()Lokio/Source;", "sourceClosed", "getSourceClosed$okio", "setSourceClosed$okio", "cancel", "", "fold", "-deprecated_sink", "-deprecated_source", "forward", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class Pipe {
   private final Buffer buffer;
   private boolean canceled;
   private Sink foldedSink;
   private final long maxBufferSize;
   private final Sink sink;
   private boolean sinkClosed;
   private final Source source;
   private boolean sourceClosed;

   public Pipe(long var1) {
      this.maxBufferSize = var1;
      this.buffer = new Buffer();
      boolean var3;
      if (var1 >= 1L) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         this.sink = (Sink)(new Sink(this) {
            final Pipe this$0;
            private final Timeout timeout;

            {
               this.this$0 = var1;
               this.timeout = new Timeout();
            }

            public void close() {
               Buffer var8 = this.this$0.getBuffer$okio();
               Pipe var9 = this.this$0;
               synchronized(var8){}

               Throwable var10000;
               label847: {
                  boolean var1;
                  boolean var10001;
                  try {
                     var1 = var9.getSinkClosed$okio();
                  } catch (Throwable var81) {
                     var10000 = var81;
                     var10001 = false;
                     break label847;
                  }

                  if (var1) {
                     return;
                  }

                  Sink var7;
                  try {
                     var7 = var9.getFoldedSink$okio();
                  } catch (Throwable var80) {
                     var10000 = var80;
                     var10001 = false;
                     break label847;
                  }

                  Sink var6 = var7;
                  if (var7 == null) {
                     label829: {
                        try {
                           if (!var9.getSourceClosed$okio() || var9.getBuffer$okio().size() <= 0L) {
                              break label829;
                           }
                        } catch (Throwable var79) {
                           var10000 = var79;
                           var10001 = false;
                           break label847;
                        }

                        try {
                           IOException var82 = new IOException("source is closed");
                           throw var82;
                        } catch (Throwable var76) {
                           var10000 = var76;
                           var10001 = false;
                           break label847;
                        }
                     }

                     try {
                        var9.setSinkClosed$okio(true);
                        ((Object)var9.getBuffer$okio()).notifyAll();
                     } catch (Throwable var78) {
                        var10000 = var78;
                        var10001 = false;
                        break label847;
                     }

                     var6 = null;
                  }

                  try {
                     Unit var84 = Unit.INSTANCE;
                  } catch (Throwable var77) {
                     var10000 = var77;
                     var10001 = false;
                     break label847;
                  }

                  if (var6 != null) {
                     Pipe var87 = this.this$0;
                     Timeout var85 = var6.timeout();
                     Timeout var88 = var87.sink().timeout();
                     long var2 = var85.timeoutNanos();
                     var85.timeout(Timeout.Companion.minTimeout(var88.timeoutNanos(), var85.timeoutNanos()), TimeUnit.NANOSECONDS);
                     Unit var86;
                     if (var85.hasDeadline()) {
                        long var4 = var85.deadlineNanoTime();
                        if (var88.hasDeadline()) {
                           var85.deadlineNanoTime(Math.min(var85.deadlineNanoTime(), var88.deadlineNanoTime()));
                        }

                        try {
                           var6.close();
                           var86 = Unit.INSTANCE;
                        } finally {
                           var85.timeout(var2, TimeUnit.NANOSECONDS);
                           if (var88.hasDeadline()) {
                              var85.deadlineNanoTime(var4);
                           }

                        }
                     } else {
                        if (var88.hasDeadline()) {
                           var85.deadlineNanoTime(var88.deadlineNanoTime());
                        }

                        try {
                           var6.close();
                           var86 = Unit.INSTANCE;
                        } finally {
                           var85.timeout(var2, TimeUnit.NANOSECONDS);
                           if (var88.hasDeadline()) {
                              var85.clearDeadline();
                           }

                        }
                     }
                  }

                  return;
               }

               Throwable var83 = var10000;
               throw var83;
            }

            public void flush() {
               Buffer var7 = this.this$0.getBuffer$okio();
               Pipe var8 = this.this$0;
               synchronized(var7){}

               Throwable var10000;
               label909: {
                  boolean var10001;
                  label917: {
                     IOException var5;
                     Sink var6;
                     label907: {
                        try {
                           if (!(var8.getSinkClosed$okio() ^ true)) {
                              break label917;
                           }

                           if (!var8.getCanceled$okio()) {
                              var6 = var8.getFoldedSink$okio();
                              break label907;
                           }
                        } catch (Throwable var80) {
                           var10000 = var80;
                           var10001 = false;
                           break label909;
                        }

                        try {
                           var5 = new IOException("canceled");
                           throw var5;
                        } catch (Throwable var78) {
                           var10000 = var78;
                           var10001 = false;
                           break label909;
                        }
                     }

                     Sink var81 = var6;
                     if (var6 == null) {
                        label890: {
                           try {
                              if (!var8.getSourceClosed$okio() || var8.getBuffer$okio().size() <= 0L) {
                                 break label890;
                              }
                           } catch (Throwable var77) {
                              var10000 = var77;
                              var10001 = false;
                              break label909;
                           }

                           try {
                              var5 = new IOException("source is closed");
                              throw var5;
                           } catch (Throwable var75) {
                              var10000 = var75;
                              var10001 = false;
                              break label909;
                           }
                        }

                        var81 = null;
                     }

                     try {
                        Unit var82 = Unit.INSTANCE;
                     } catch (Throwable var76) {
                        var10000 = var76;
                        var10001 = false;
                        break label909;
                     }

                     if (var81 != null) {
                        Pipe var86 = this.this$0;
                        Timeout var83 = var81.timeout();
                        Timeout var88 = var86.sink().timeout();
                        long var1 = var83.timeoutNanos();
                        var83.timeout(Timeout.Companion.minTimeout(var88.timeoutNanos(), var83.timeoutNanos()), TimeUnit.NANOSECONDS);
                        Unit var84;
                        if (var83.hasDeadline()) {
                           long var3 = var83.deadlineNanoTime();
                           if (var88.hasDeadline()) {
                              var83.deadlineNanoTime(Math.min(var83.deadlineNanoTime(), var88.deadlineNanoTime()));
                           }

                           try {
                              var81.flush();
                              var84 = Unit.INSTANCE;
                           } finally {
                              var83.timeout(var1, TimeUnit.NANOSECONDS);
                              if (var88.hasDeadline()) {
                                 var83.deadlineNanoTime(var3);
                              }

                           }
                        } else {
                           if (var88.hasDeadline()) {
                              var83.deadlineNanoTime(var88.deadlineNanoTime());
                           }

                           try {
                              var81.flush();
                              var84 = Unit.INSTANCE;
                           } finally {
                              var83.timeout(var1, TimeUnit.NANOSECONDS);
                              if (var88.hasDeadline()) {
                                 var83.clearDeadline();
                              }

                           }
                        }
                     }

                     return;
                  }

                  label897:
                  try {
                     IllegalStateException var87 = new IllegalStateException("closed".toString());
                     throw (Throwable)var87;
                  } catch (Throwable var79) {
                     var10000 = var79;
                     var10001 = false;
                     break label897;
                  }
               }

               Throwable var85 = var10000;
               throw var85;
            }

            public Timeout timeout() {
               return this.timeout;
            }

            public void write(Buffer var1, long var2) {
               Intrinsics.checkNotNullParameter(var1, "source");
               Buffer var10 = this.this$0.getBuffer$okio();
               Pipe var11 = this.this$0;
               synchronized(var10){}

               Throwable var10000;
               label1681: {
                  boolean var10001;
                  label1680: {
                     IOException var194;
                     label1679: {
                        try {
                           if (!(var11.getSinkClosed$okio() ^ true)) {
                              break label1680;
                           }

                           if (!var11.getCanceled$okio()) {
                              break label1679;
                           }
                        } catch (Throwable var193) {
                           var10000 = var193;
                           var10001 = false;
                           break label1681;
                        }

                        try {
                           var194 = new IOException("canceled");
                           throw var194;
                        } catch (Throwable var186) {
                           var10000 = var186;
                           var10001 = false;
                           break label1681;
                        }
                     }

                     while(true) {
                        long var4;
                        Sink var8;
                        if (var2 > 0L) {
                           Sink var9;
                           try {
                              var9 = var11.getFoldedSink$okio();
                           } catch (Throwable var188) {
                              var10000 = var188;
                              var10001 = false;
                              break label1681;
                           }

                           var8 = var9;
                           if (var9 == null) {
                              label1686: {
                                 try {
                                    if (var11.getSourceClosed$okio()) {
                                       break label1686;
                                    }

                                    var4 = var11.getMaxBufferSize$okio() - var11.getBuffer$okio().size();
                                 } catch (Throwable var192) {
                                    var10000 = var192;
                                    var10001 = false;
                                    break label1681;
                                 }

                                 if (var4 == 0L) {
                                    try {
                                       this.timeout.waitUntilNotified(var11.getBuffer$okio());
                                       if (!var11.getCanceled$okio()) {
                                          continue;
                                       }
                                    } catch (Throwable var191) {
                                       var10000 = var191;
                                       var10001 = false;
                                       break label1681;
                                    }

                                    try {
                                       var194 = new IOException("canceled");
                                       throw var194;
                                    } catch (Throwable var183) {
                                       var10000 = var183;
                                       var10001 = false;
                                       break label1681;
                                    }
                                 }

                                 try {
                                    var4 = Math.min(var4, var2);
                                    var11.getBuffer$okio().write(var1, var4);
                                 } catch (Throwable var190) {
                                    var10000 = var190;
                                    var10001 = false;
                                    break label1681;
                                 }

                                 var2 -= var4;

                                 try {
                                    ((Object)var11.getBuffer$okio()).notifyAll();
                                    continue;
                                 } catch (Throwable var189) {
                                    var10000 = var189;
                                    var10001 = false;
                                    break label1681;
                                 }
                              }

                              try {
                                 var194 = new IOException("source is closed");
                                 throw var194;
                              } catch (Throwable var184) {
                                 var10000 = var184;
                                 var10001 = false;
                                 break label1681;
                              }
                           }
                        } else {
                           var8 = null;
                        }

                        try {
                           Unit var198 = Unit.INSTANCE;
                        } catch (Throwable var185) {
                           var10000 = var185;
                           var10001 = false;
                           break label1681;
                        }

                        if (var8 != null) {
                           Pipe var200 = this.this$0;
                           Timeout var199 = var8.timeout();
                           Timeout var201 = var200.sink().timeout();
                           var4 = var199.timeoutNanos();
                           var199.timeout(Timeout.Companion.minTimeout(var201.timeoutNanos(), var199.timeoutNanos()), TimeUnit.NANOSECONDS);
                           Unit var195;
                           if (var199.hasDeadline()) {
                              long var6 = var199.deadlineNanoTime();
                              if (var201.hasDeadline()) {
                                 var199.deadlineNanoTime(Math.min(var199.deadlineNanoTime(), var201.deadlineNanoTime()));
                              }

                              try {
                                 var8.write(var1, var2);
                                 var195 = Unit.INSTANCE;
                              } finally {
                                 var199.timeout(var4, TimeUnit.NANOSECONDS);
                                 if (var201.hasDeadline()) {
                                    var199.deadlineNanoTime(var6);
                                 }

                              }
                           } else {
                              if (var201.hasDeadline()) {
                                 var199.deadlineNanoTime(var201.deadlineNanoTime());
                              }

                              try {
                                 var8.write(var1, var2);
                                 var195 = Unit.INSTANCE;
                              } finally {
                                 var199.timeout(var4, TimeUnit.NANOSECONDS);
                                 if (var201.hasDeadline()) {
                                    var199.clearDeadline();
                                 }

                              }
                           }
                        }

                        return;
                     }
                  }

                  label1648:
                  try {
                     IllegalStateException var197 = new IllegalStateException("closed".toString());
                     throw (Throwable)var197;
                  } catch (Throwable var187) {
                     var10000 = var187;
                     var10001 = false;
                     break label1648;
                  }
               }

               Throwable var196 = var10000;
               throw var196;
            }
         });
         this.source = (Source)(new Source(this) {
            final Pipe this$0;
            private final Timeout timeout;

            {
               this.this$0 = var1;
               this.timeout = new Timeout();
            }

            public void close() {
               Buffer var1 = this.this$0.getBuffer$okio();
               Pipe var2 = this.this$0;
               synchronized(var1){}

               try {
                  var2.setSourceClosed$okio(true);
                  ((Object)var2.getBuffer$okio()).notifyAll();
                  Unit var5 = Unit.INSTANCE;
               } finally {
                  ;
               }

            }

            public long read(Buffer var1, long var2) {
               Intrinsics.checkNotNullParameter(var1, "sink");
               Buffer var5 = this.this$0.getBuffer$okio();
               Pipe var6 = this.this$0;
               synchronized(var5){}

               Throwable var10000;
               label539: {
                  boolean var10001;
                  label538: {
                     IOException var63;
                     label537: {
                        try {
                           if (!(var6.getSourceClosed$okio() ^ true)) {
                              break label538;
                           }

                           if (!var6.getCanceled$okio()) {
                              break label537;
                           }
                        } catch (Throwable var62) {
                           var10000 = var62;
                           var10001 = false;
                           break label539;
                        }

                        try {
                           var63 = new IOException("canceled");
                           throw var63;
                        } catch (Throwable var58) {
                           var10000 = var58;
                           var10001 = false;
                           break label539;
                        }
                     }

                     while(true) {
                        boolean var4;
                        label544: {
                           try {
                              if (var6.getBuffer$okio().size() == 0L) {
                                 var4 = var6.getSinkClosed$okio();
                                 break label544;
                              }
                           } catch (Throwable var61) {
                              var10000 = var61;
                              var10001 = false;
                              break label539;
                           }

                           try {
                              var2 = var6.getBuffer$okio().read(var1, var2);
                              ((Object)var6.getBuffer$okio()).notifyAll();
                           } catch (Throwable var57) {
                              var10000 = var57;
                              var10001 = false;
                              break label539;
                           }

                           return var2;
                        }

                        if (var4) {
                           return -1L;
                        }

                        try {
                           this.timeout.waitUntilNotified(var6.getBuffer$okio());
                           if (!var6.getCanceled$okio()) {
                              continue;
                           }
                        } catch (Throwable var60) {
                           var10000 = var60;
                           var10001 = false;
                           break label539;
                        }

                        try {
                           var63 = new IOException("canceled");
                           throw var63;
                        } catch (Throwable var56) {
                           var10000 = var56;
                           var10001 = false;
                           break label539;
                        }
                     }
                  }

                  label513:
                  try {
                     IllegalStateException var65 = new IllegalStateException("closed".toString());
                     throw (Throwable)var65;
                  } catch (Throwable var59) {
                     var10000 = var59;
                     var10001 = false;
                     break label513;
                  }
               }

               Throwable var64 = var10000;
               throw var64;
            }

            public Timeout timeout() {
               return this.timeout;
            }
         });
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("maxBufferSize < 1: ", this.getMaxBufferSize$okio()).toString()));
      }
   }

   private final void forward(Sink var1, Function1<? super Sink, Unit> var2) {
      Timeout var7 = var1.timeout();
      Timeout var8 = this.sink().timeout();
      long var5 = var7.timeoutNanos();
      var7.timeout(Timeout.Companion.minTimeout(var8.timeoutNanos(), var7.timeoutNanos()), TimeUnit.NANOSECONDS);
      Unit var15;
      if (var7.hasDeadline()) {
         long var3 = var7.deadlineNanoTime();
         if (var8.hasDeadline()) {
            var7.deadlineNanoTime(Math.min(var7.deadlineNanoTime(), var8.deadlineNanoTime()));
         }

         try {
            var2.invoke(var1);
            var15 = Unit.INSTANCE;
         } finally {
            InlineMarker.finallyStart(1);
            var7.timeout(var5, TimeUnit.NANOSECONDS);
            if (var8.hasDeadline()) {
               var7.deadlineNanoTime(var3);
            }

            InlineMarker.finallyEnd(1);
         }
      } else {
         if (var8.hasDeadline()) {
            var7.deadlineNanoTime(var8.deadlineNanoTime());
         }

         try {
            var2.invoke(var1);
            var15 = Unit.INSTANCE;
         } finally {
            InlineMarker.finallyStart(1);
            var7.timeout(var5, TimeUnit.NANOSECONDS);
            if (var8.hasDeadline()) {
               var7.clearDeadline();
            }

            InlineMarker.finallyEnd(1);
         }
      }

   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "sink",
   imports = {}
)
   )
   public final Sink _deprecated_sink/* $FF was: -deprecated_sink*/() {
      return this.sink;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "source",
   imports = {}
)
   )
   public final Source _deprecated_source/* $FF was: -deprecated_source*/() {
      return this.source;
   }

   public final void cancel() {
      Buffer var1 = this.buffer;
      synchronized(var1){}

      try {
         this.setCanceled$okio(true);
         this.getBuffer$okio().clear();
         ((Object)this.getBuffer$okio()).notifyAll();
         Unit var2 = Unit.INSTANCE;
      } finally {
         ;
      }

   }

   public final void fold(Sink var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "sink");

      while(true) {
         Buffer var4 = this.buffer;
         synchronized(var4){}

         Throwable var10000;
         label868: {
            boolean var2;
            boolean var10001;
            label861: {
               label860: {
                  try {
                     if (this.getFoldedSink$okio() == null) {
                        break label860;
                     }
                  } catch (Throwable var96) {
                     var10000 = var96;
                     var10001 = false;
                     break label868;
                  }

                  var2 = false;
                  break label861;
               }

               var2 = true;
            }

            if (!var2) {
               label841:
               try {
                  IllegalStateException var100 = new IllegalStateException("sink already folded".toString());
                  throw (Throwable)var100;
               } catch (Throwable var94) {
                  var10000 = var94;
                  var10001 = false;
                  break label841;
               }
            } else {
               label870: {
                  label853: {
                     label852: {
                        try {
                           if (this.getCanceled$okio()) {
                              break label852;
                           }

                           if (!this.getBuffer$okio().exhausted()) {
                              break label853;
                           }

                           this.setSourceClosed$okio(true);
                           this.setFoldedSink$okio(var1);
                        } catch (Throwable var95) {
                           var10000 = var95;
                           var10001 = false;
                           break label870;
                        }

                        return;
                     }

                     try {
                        this.setFoldedSink$okio(var1);
                        IOException var98 = new IOException("canceled");
                        throw var98;
                     } catch (Throwable var93) {
                        var10000 = var93;
                        var10001 = false;
                        break label870;
                     }
                  }

                  boolean var3;
                  Unit var5;
                  Buffer var6;
                  try {
                     var3 = this.getSinkClosed$okio();
                     var6 = new Buffer();
                     var6.write(this.getBuffer$okio(), this.getBuffer$okio().size());
                     ((Object)this.getBuffer$okio()).notifyAll();
                     var5 = Unit.INSTANCE;
                  } catch (Throwable var92) {
                     var10000 = var92;
                     var10001 = false;
                     break label870;
                  }

                  label831: {
                     try {
                        var1.write(var6, var6.size());
                     } catch (Throwable var91) {
                        var10000 = var91;
                        var10001 = false;
                        break label831;
                     }

                     if (var3) {
                        label825:
                        try {
                           var1.close();
                        } catch (Throwable var89) {
                           var10000 = var89;
                           var10001 = false;
                           break label825;
                        }
                     } else {
                        label827:
                        try {
                           var1.flush();
                        } catch (Throwable var90) {
                           var10000 = var90;
                           var10001 = false;
                           break label827;
                        }
                     }
                     continue;
                  }

                  Throwable var101 = var10000;
                  Buffer var97 = this.buffer;
                  synchronized(var97){}

                  try {
                     this.setSourceClosed$okio(true);
                     ((Object)this.getBuffer$okio()).notifyAll();
                     var5 = Unit.INSTANCE;
                  } finally {
                     ;
                  }

                  throw var101;
               }
            }
         }

         Throwable var99 = var10000;
         throw var99;
      }
   }

   public final Buffer getBuffer$okio() {
      return this.buffer;
   }

   public final boolean getCanceled$okio() {
      return this.canceled;
   }

   public final Sink getFoldedSink$okio() {
      return this.foldedSink;
   }

   public final long getMaxBufferSize$okio() {
      return this.maxBufferSize;
   }

   public final boolean getSinkClosed$okio() {
      return this.sinkClosed;
   }

   public final boolean getSourceClosed$okio() {
      return this.sourceClosed;
   }

   public final void setCanceled$okio(boolean var1) {
      this.canceled = var1;
   }

   public final void setFoldedSink$okio(Sink var1) {
      this.foldedSink = var1;
   }

   public final void setSinkClosed$okio(boolean var1) {
      this.sinkClosed = var1;
   }

   public final void setSourceClosed$okio(boolean var1) {
      this.sourceClosed = var1;
   }

   public final Sink sink() {
      return this.sink;
   }

   public final Source source() {
      return this.source;
   }
}
