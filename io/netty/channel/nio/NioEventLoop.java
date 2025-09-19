package io.netty.channel.nio;

import io.netty.channel.ChannelException;
import io.netty.channel.EventLoopException;
import io.netty.channel.SelectStrategy;
import io.netty.channel.SingleThreadEventLoop;
import io.netty.util.IntSupplier;
import io.netty.util.concurrent.RejectedExecutionHandler;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ReflectionUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.AbstractSelector;
import java.nio.channels.spi.SelectorProvider;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class NioEventLoop extends SingleThreadEventLoop {
   private static final int CLEANUP_INTERVAL = 256;
   private static final boolean DISABLE_KEYSET_OPTIMIZATION;
   private static final int MIN_PREMATURE_SELECTOR_RETURNS = 3;
   private static final int SELECTOR_AUTO_REBUILD_THRESHOLD;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(NioEventLoop.class);
   private int cancelledKeys;
   private volatile int ioRatio = 50;
   private boolean needsToSelectAgain;
   private final Callable<Integer> pendingTasksCallable = new Callable<Integer>(this) {
      final NioEventLoop this$0;

      {
         this.this$0 = var1;
      }

      public Integer call() throws Exception {
         return this.this$0.pendingTasks();
      }
   };
   private final SelectorProvider provider;
   private final IntSupplier selectNowSupplier = new IntSupplier(this) {
      final NioEventLoop this$0;

      {
         this.this$0 = var1;
      }

      public int get() throws Exception {
         return this.this$0.selectNow();
      }
   };
   private final SelectStrategy selectStrategy;
   private SelectedSelectionKeySet selectedKeys;
   private Selector selector;
   private Selector unwrappedSelector;
   private final AtomicBoolean wakenUp = new AtomicBoolean();

   static {
      byte var1 = 0;
      DISABLE_KEYSET_OPTIMIZATION = SystemPropertyUtil.getBoolean("io.netty.noKeySetOptimization", false);
      if (SystemPropertyUtil.get("sun.nio.ch.bugLevel") == null) {
         try {
            PrivilegedAction var2 = new PrivilegedAction<Void>() {
               public Void run() {
                  System.setProperty("sun.nio.ch.bugLevel", "");
                  return null;
               }
            };
            AccessController.doPrivileged(var2);
         } catch (SecurityException var3) {
            logger.debug("Unable to get/set System Property: sun.nio.ch.bugLevel", (Throwable)var3);
         }
      }

      int var0 = SystemPropertyUtil.getInt("io.netty.selectorAutoRebuildThreshold", 512);
      if (var0 < 3) {
         var0 = var1;
      }

      SELECTOR_AUTO_REBUILD_THRESHOLD = var0;
      InternalLogger var4 = logger;
      if (var4.isDebugEnabled()) {
         var4.debug("-Dio.netty.noKeySetOptimization: {}", (Object)DISABLE_KEYSET_OPTIMIZATION);
         var4.debug("-Dio.netty.selectorAutoRebuildThreshold: {}", (Object)var0);
      }

   }

   NioEventLoop(NioEventLoopGroup var1, Executor var2, SelectorProvider var3, SelectStrategy var4, RejectedExecutionHandler var5) {
      super(var1, (Executor)var2, false, DEFAULT_MAX_PENDING_TASKS, var5);
      Objects.requireNonNull(var3, "selectorProvider");
      Objects.requireNonNull(var4, "selectStrategy");
      this.provider = var3;
      SelectorTuple var6 = this.openSelector();
      this.selector = var6.selector;
      this.unwrappedSelector = var6.unwrappedSelector;
      this.selectStrategy = var4;
   }

   private void closeAll() {
      this.selectAgain();
      Set var2 = this.selector.keys();
      ArrayList var1 = new ArrayList(var2.size());
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         SelectionKey var6 = (SelectionKey)var4.next();
         Object var3 = var6.attachment();
         if (var3 instanceof AbstractNioChannel) {
            var1.add((AbstractNioChannel)var3);
         } else {
            var6.cancel();
            invokeChannelUnregistered((NioTask)var3, var6, (Throwable)null);
         }
      }

      Iterator var7 = var1.iterator();

      while(var7.hasNext()) {
         AbstractNioChannel var5 = (AbstractNioChannel)var7.next();
         var5.unsafe().close(var5.unsafe().voidPromise());
      }

   }

   private static void handleLoopException(Throwable var0) {
      logger.warn("Unexpected exception in the selector loop.", var0);

      try {
         Thread.sleep(1000L);
      } catch (InterruptedException var1) {
      }

   }

   private static void invokeChannelUnregistered(NioTask<SelectableChannel> var0, SelectionKey var1, Throwable var2) {
      try {
         var0.channelUnregistered(var1.channel(), var2);
      } catch (Exception var3) {
         logger.warn("Unexpected exception while running NioTask.channelUnregistered()", (Throwable)var3);
      }

   }

   private SelectorTuple openSelector() {
      AbstractSelector var1;
      try {
         var1 = this.provider.openSelector();
      } catch (IOException var5) {
         throw new ChannelException("failed to open a new selector", var5);
      }

      if (DISABLE_KEYSET_OPTIMIZATION) {
         return new SelectorTuple(var1);
      } else {
         SelectedSelectionKeySet var2 = new SelectedSelectionKeySet();
         Object var4 = AccessController.doPrivileged(new PrivilegedAction<Object>(this) {
            final NioEventLoop this$0;

            {
               this.this$0 = var1;
            }

            public Object run() {
               try {
                  Class var1 = Class.forName("sun.nio.ch.SelectorImpl", false, PlatformDependent.getSystemClassLoader());
                  return var1;
               } catch (Throwable var3) {
                  return var3;
               }
            }
         });
         if (var4 instanceof Class) {
            Class var3 = (Class)var4;
            if (var3.isAssignableFrom(var1.getClass())) {
               Object var8 = AccessController.doPrivileged(new PrivilegedAction<Object>(this, var3, var1, var2) {
                  final NioEventLoop this$0;
                  final SelectedSelectionKeySet val$selectedKeySet;
                  final Class val$selectorImplClass;
                  final Selector val$unwrappedSelector;

                  {
                     this.this$0 = var1;
                     this.val$selectorImplClass = var2;
                     this.val$unwrappedSelector = var3;
                     this.val$selectedKeySet = var4;
                  }

                  public Object run() {
                     NoSuchFieldException var12;
                     label44: {
                        IllegalAccessException var10000;
                        label47: {
                           Field var1;
                           Field var2;
                           Throwable var3;
                           boolean var10001;
                           try {
                              var1 = this.val$selectorImplClass.getDeclaredField("selectedKeys");
                              var2 = this.val$selectorImplClass.getDeclaredField("publicSelectedKeys");
                              var3 = ReflectionUtil.trySetAccessible(var1, true);
                           } catch (NoSuchFieldException var8) {
                              var12 = var8;
                              var10001 = false;
                              break label44;
                           } catch (IllegalAccessException var9) {
                              var10000 = var9;
                              var10001 = false;
                              break label47;
                           }

                           if (var3 != null) {
                              return var3;
                           }

                           try {
                              var3 = ReflectionUtil.trySetAccessible(var2, true);
                           } catch (NoSuchFieldException var6) {
                              var12 = var6;
                              var10001 = false;
                              break label44;
                           } catch (IllegalAccessException var7) {
                              var10000 = var7;
                              var10001 = false;
                              break label47;
                           }

                           if (var3 != null) {
                              return var3;
                           }

                           try {
                              var1.set(this.val$unwrappedSelector, this.val$selectedKeySet);
                              var2.set(this.val$unwrappedSelector, this.val$selectedKeySet);
                              return null;
                           } catch (NoSuchFieldException var4) {
                              var12 = var4;
                              var10001 = false;
                              break label44;
                           } catch (IllegalAccessException var5) {
                              var10000 = var5;
                              var10001 = false;
                           }
                        }

                        IllegalAccessException var10 = var10000;
                        return var10;
                     }

                     NoSuchFieldException var11 = var12;
                     return var11;
                  }
               });
               if (var8 instanceof Exception) {
                  this.selectedKeys = null;
                  Exception var7 = (Exception)var8;
                  logger.trace("failed to instrument a special java.util.Set into: {}", var1, var7);
                  return new SelectorTuple(var1);
               }

               this.selectedKeys = var2;
               logger.trace("instrumented a special java.util.Set into: {}", (Object)var1);
               return new SelectorTuple(var1, new SelectedSelectionKeySetSelector(var1, var2));
            }
         }

         if (var4 instanceof Throwable) {
            Throwable var6 = (Throwable)var4;
            logger.trace("failed to instrument a special java.util.Set into: {}", var1, var6);
         }

         return new SelectorTuple(var1);
      }
   }

   private void processSelectedKey(SelectionKey param1, AbstractNioChannel param2) {
      // $FF: Couldn't be decompiled
   }

   private static void processSelectedKey(SelectionKey var0, NioTask<SelectableChannel> var1) {
      boolean var5 = false;

      try {
         var5 = true;
         var1.channelReady(var0.channel(), var0);
         var5 = false;
      } catch (Exception var6) {
         var0.cancel();
         invokeChannelUnregistered(var1, var0, var6);
         var5 = false;
         return;
      } finally {
         if (var5) {
            var0.cancel();
            invokeChannelUnregistered(var1, var0, (Throwable)null);
         }
      }

      if (!var0.isValid()) {
         invokeChannelUnregistered(var1, var0, (Throwable)null);
      }

   }

   private void processSelectedKeys() {
      if (this.selectedKeys != null) {
         this.processSelectedKeysOptimized();
      } else {
         this.processSelectedKeysPlain(this.selector.selectedKeys());
      }

   }

   private void processSelectedKeysOptimized() {
      int var2;
      for(int var1 = 0; var1 < this.selectedKeys.size; var1 = var2 + 1) {
         SelectionKey var4 = this.selectedKeys.keys[var1];
         this.selectedKeys.keys[var1] = null;
         Object var3 = var4.attachment();
         if (var3 instanceof AbstractNioChannel) {
            this.processSelectedKey(var4, (AbstractNioChannel)var3);
         } else {
            processSelectedKey(var4, (NioTask)var3);
         }

         var2 = var1;
         if (this.needsToSelectAgain) {
            this.selectedKeys.reset(var1 + 1);
            this.selectAgain();
            var2 = -1;
         }
      }

   }

   private void processSelectedKeysPlain(Set<SelectionKey> var1) {
      if (!var1.isEmpty()) {
         Iterator var4 = var1.iterator();

         while(true) {
            SelectionKey var3 = (SelectionKey)var4.next();
            Object var2 = var3.attachment();
            var4.remove();
            if (var2 instanceof AbstractNioChannel) {
               this.processSelectedKey(var3, (AbstractNioChannel)var2);
            } else {
               processSelectedKey(var3, (NioTask)var2);
            }

            if (!var4.hasNext()) {
               break;
            }

            if (this.needsToSelectAgain) {
               this.selectAgain();
               var1 = this.selector.selectedKeys();
               if (var1.isEmpty()) {
                  break;
               }

               var4 = var1.iterator();
            }
         }

      }
   }

   private void rebuildSelector0() {
      Selector var5 = this.selector;
      if (var5 != null) {
         SelectorTuple var3;
         try {
            var3 = this.openSelector();
         } catch (Exception var12) {
            logger.warn("Failed to create a new Selector.", (Throwable)var12);
            return;
         }

         int var1 = 0;
         Iterator var4 = var5.keys().iterator();

         while(var4.hasNext()) {
            SelectionKey var6 = (SelectionKey)var4.next();
            Object var7 = var6.attachment();

            try {
               if (!var6.isValid() || var6.channel().keyFor(var3.unwrappedSelector) != null) {
                  continue;
               }

               int var2 = var6.interestOps();
               var6.cancel();
               SelectionKey var8 = var6.channel().register(var3.unwrappedSelector, var2, var7);
               if (var7 instanceof AbstractNioChannel) {
                  ((AbstractNioChannel)var7).selectionKey = var8;
               }
            } catch (Exception var14) {
               logger.warn("Failed to re-register a Channel to the new Selector.", (Throwable)var14);
               if (var7 instanceof AbstractNioChannel) {
                  AbstractNioChannel var17 = (AbstractNioChannel)var7;
                  var17.unsafe().close(var17.unsafe().voidPromise());
                  continue;
               }

               invokeChannelUnregistered((NioTask)var7, var6, var14);
               continue;
            }

            ++var1;
         }

         this.selector = var3.selector;
         this.unwrappedSelector = var3.unwrappedSelector;

         label95:
         try {
            var5.close();
         } catch (Throwable var13) {
            if (logger.isWarnEnabled()) {
               logger.warn("Failed to close the old Selector.", var13);
            }
            break label95;
         }

         InternalLogger var16 = logger;
         StringBuilder var15 = new StringBuilder();
         var15.append("Migrated ");
         var15.append(var1);
         var15.append(" channel(s) to the new Selector.");
         var16.info(var15.toString());
      }
   }

   private void select(boolean var1) throws IOException {
      Selector var17 = this.selector;
      Selector var16 = var17;

      CancelledKeyException var10000;
      label253: {
         long var8;
         boolean var10001;
         try {
            var8 = System.nanoTime();
         } catch (CancelledKeyException var44) {
            var10000 = var44;
            var10001 = false;
            break label253;
         }

         var16 = var17;

         long var12;
         try {
            var12 = this.delayNanos(var8);
         } catch (CancelledKeyException var43) {
            var10000 = var43;
            var10001 = false;
            break label253;
         }

         int var3 = 0;
         long var6 = var8;

         int var2;
         Selector var18;
         while(true) {
            long var10 = var6;
            var16 = var17;

            long var14;
            try {
               var14 = (var12 + var8 - var10 + 500000L) / 1000000L;
            } catch (CancelledKeyException var31) {
               var10000 = var31;
               var10001 = false;
               break label253;
            }

            if (var14 <= 0L) {
               var18 = var17;
               var2 = var3;
               if (var3 != 0) {
                  break;
               }

               var16 = var17;

               try {
                  var17.selectNow();
               } catch (CancelledKeyException var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label253;
               }

               var18 = var17;
            } else {
               label260: {
                  var16 = var17;

                  label257: {
                     label258: {
                        try {
                           if (!this.hasTasks()) {
                              break label258;
                           }
                        } catch (CancelledKeyException var42) {
                           var10000 = var42;
                           var10001 = false;
                           break label253;
                        }

                        var16 = var17;

                        try {
                           if (this.wakenUp.compareAndSet(false, true)) {
                              break label257;
                           }
                        } catch (CancelledKeyException var41) {
                           var10000 = var41;
                           var10001 = false;
                           break label253;
                        }
                     }

                     var16 = var17;

                     int var5;
                     try {
                        var5 = var17.select(var14);
                     } catch (CancelledKeyException var34) {
                        var10000 = var34;
                        var10001 = false;
                        break label253;
                     }

                     int var4 = var3 + 1;
                     var18 = var17;
                     var2 = var4;
                     if (var5 != 0) {
                        break;
                     }

                     var18 = var17;
                     var2 = var4;
                     if (var1) {
                        break;
                     }

                     var18 = var17;
                     var2 = var4;
                     var16 = var17;

                     try {
                        if (this.wakenUp.get()) {
                           break;
                        }
                     } catch (CancelledKeyException var36) {
                        var10000 = var36;
                        var10001 = false;
                        break label253;
                     }

                     var18 = var17;
                     var2 = var4;
                     var16 = var17;

                     try {
                        if (this.hasTasks()) {
                           break;
                        }
                     } catch (CancelledKeyException var35) {
                        var10000 = var35;
                        var10001 = false;
                        break label253;
                     }

                     var16 = var17;

                     label220: {
                        try {
                           if (!this.hasScheduledTasks()) {
                              break label220;
                           }
                        } catch (CancelledKeyException var40) {
                           var10000 = var40;
                           var10001 = false;
                           break label253;
                        }

                        var18 = var17;
                        var2 = var4;
                        break;
                     }

                     var16 = var17;

                     label259: {
                        try {
                           if (!Thread.interrupted()) {
                              break label259;
                           }
                        } catch (CancelledKeyException var39) {
                           var10000 = var39;
                           var10001 = false;
                           break label253;
                        }

                        var16 = var17;

                        InternalLogger var19;
                        try {
                           var19 = logger;
                        } catch (CancelledKeyException var28) {
                           var10000 = var28;
                           var10001 = false;
                           break label253;
                        }

                        var18 = var17;
                        var16 = var17;

                        try {
                           if (!var19.isDebugEnabled()) {
                              break label260;
                           }
                        } catch (CancelledKeyException var37) {
                           var10000 = var37;
                           var10001 = false;
                           break label253;
                        }

                        var16 = var17;

                        try {
                           var19.debug("Selector.select() returned prematurely because Thread.currentThread().interrupt() was called. Use NioEventLoop.shutdownGracefully() to shutdown the NioEventLoop.");
                        } catch (CancelledKeyException var27) {
                           var10000 = var27;
                           var10001 = false;
                           break label253;
                        }

                        var18 = var17;
                        break label260;
                     }

                     var16 = var17;

                     try {
                        var6 = System.nanoTime();
                     } catch (CancelledKeyException var33) {
                        var10000 = var33;
                        var10001 = false;
                        break label253;
                     }

                     var16 = var17;

                     label206: {
                        try {
                           if (var6 - TimeUnit.MILLISECONDS.toNanos(var14) < var10) {
                              break label206;
                           }
                        } catch (CancelledKeyException var38) {
                           var10000 = var38;
                           var10001 = false;
                           break label253;
                        }

                        var3 = 1;
                        continue;
                     }

                     var16 = var17;

                     try {
                        var2 = SELECTOR_AUTO_REBUILD_THRESHOLD;
                     } catch (CancelledKeyException var32) {
                        var10000 = var32;
                        var10001 = false;
                        break label253;
                     }

                     var3 = var4;
                     if (var2 <= 0) {
                        continue;
                     }

                     var3 = var4;
                     if (var4 < var2) {
                        continue;
                     }

                     var16 = var17;

                     try {
                        logger.warn("Selector.select() returned prematurely {} times in a row; rebuilding Selector {}.", var4, var17);
                     } catch (CancelledKeyException var26) {
                        var10000 = var26;
                        var10001 = false;
                        break label253;
                     }

                     var16 = var17;

                     try {
                        this.rebuildSelector();
                     } catch (CancelledKeyException var25) {
                        var10000 = var25;
                        var10001 = false;
                        break label253;
                     }

                     var16 = var17;

                     try {
                        var18 = this.selector;
                     } catch (CancelledKeyException var24) {
                        var10000 = var24;
                        var10001 = false;
                        break label253;
                     }

                     var16 = var18;

                     try {
                        var18.selectNow();
                        break label260;
                     } catch (CancelledKeyException var23) {
                        var10000 = var23;
                        var10001 = false;
                        break label253;
                     }
                  }

                  var16 = var17;

                  try {
                     var17.selectNow();
                  } catch (CancelledKeyException var29) {
                     var10000 = var29;
                     var10001 = false;
                     break label253;
                  }

                  var18 = var17;
               }
            }

            var2 = 1;
            break;
         }

         if (var2 <= 3) {
            return;
         }

         var16 = var18;

         InternalLogger var45;
         try {
            var45 = logger;
         } catch (CancelledKeyException var22) {
            var10000 = var22;
            var10001 = false;
            break label253;
         }

         var16 = var18;

         try {
            if (!var45.isDebugEnabled()) {
               return;
            }
         } catch (CancelledKeyException var21) {
            var10000 = var21;
            var10001 = false;
            break label253;
         }

         var16 = var18;

         try {
            var45.debug("Selector.select() returned prematurely {} times in a row for Selector {}.", var2 - 1, var18);
            return;
         } catch (CancelledKeyException var20) {
            var10000 = var20;
            var10001 = false;
         }
      }

      CancelledKeyException var47 = var10000;
      InternalLogger var48 = logger;
      if (var48.isDebugEnabled()) {
         StringBuilder var46 = new StringBuilder();
         var46.append("CancelledKeyException");
         var46.append(" raised by a Selector {} - JDK bug?");
         var48.debug(var46.toString(), var16, var47);
      }

   }

   private void selectAgain() {
      this.needsToSelectAgain = false;

      try {
         this.selector.selectNow();
      } catch (Throwable var3) {
         logger.warn("Failed to update SelectionKeys.", var3);
         return;
      }

   }

   void cancel(SelectionKey var1) {
      var1.cancel();
      int var2 = this.cancelledKeys + 1;
      this.cancelledKeys = var2;
      if (var2 >= 256) {
         this.cancelledKeys = 0;
         this.needsToSelectAgain = true;
      }

   }

   protected void cleanup() {
      try {
         this.selector.close();
      } catch (IOException var2) {
         logger.warn("Failed to close a selector.", (Throwable)var2);
      }

   }

   public int getIoRatio() {
      return this.ioRatio;
   }

   protected Queue<Runnable> newTaskQueue(int var1) {
      Queue var2;
      if (var1 == Integer.MAX_VALUE) {
         var2 = PlatformDependent.newMpscQueue();
      } else {
         var2 = PlatformDependent.newMpscQueue(var1);
      }

      return var2;
   }

   public int pendingTasks() {
      return this.inEventLoop() ? super.pendingTasks() : (Integer)this.submit(this.pendingTasksCallable).syncUninterruptibly().getNow();
   }

   protected Runnable pollTask() {
      Runnable var1 = super.pollTask();
      if (this.needsToSelectAgain) {
         this.selectAgain();
      }

      return var1;
   }

   public void rebuildSelector() {
      if (!this.inEventLoop()) {
         this.execute(new Runnable(this) {
            final NioEventLoop this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               this.this$0.rebuildSelector0();
            }
         });
      } else {
         this.rebuildSelector0();
      }
   }

   public void register(SelectableChannel var1, int var2, NioTask<?> var3) {
      Objects.requireNonNull(var1, "ch");
      if (var2 != 0) {
         if ((~var1.validOps() & var2) == 0) {
            Objects.requireNonNull(var3, "task");
            if (!this.isShutdown()) {
               try {
                  var1.register(this.selector, var2, var3);
               } catch (Exception var4) {
                  throw new EventLoopException("failed to register a channel", var4);
               }
            } else {
               throw new IllegalStateException("event loop shut down");
            }
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("invalid interestOps: ");
            var5.append(var2);
            var5.append("(validOps: ");
            var5.append(var1.validOps());
            var5.append(')');
            throw new IllegalArgumentException(var5.toString());
         }
      } else {
         throw new IllegalArgumentException("interestOps must be non-zero.");
      }
   }

   protected void run() {
      while(true) {
         label903: {
            Throwable var10000;
            while(true) {
               int var1;
               boolean var10001;
               try {
                  var1 = this.selectStrategy.calculateStrategy(this.selectNowSupplier, this.hasTasks());
               } catch (Throwable var125) {
                  var10000 = var125;
                  var10001 = false;
                  break;
               }

               if (var1 != -2) {
                  if (var1 == -1) {
                     try {
                        this.select(this.wakenUp.getAndSet(false));
                        if (this.wakenUp.get()) {
                           this.selector.wakeup();
                        }
                     } catch (Throwable var124) {
                        var10000 = var124;
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     this.cancelledKeys = 0;
                     this.needsToSelectAgain = false;
                     var1 = this.ioRatio;
                  } catch (Throwable var123) {
                     var10000 = var123;
                     var10001 = false;
                     break;
                  }

                  if (var1 == 100) {
                     try {
                        this.processSelectedKeys();
                     } finally {
                        try {
                           this.runAllTasks();
                        } catch (Throwable var118) {
                           var10000 = var118;
                           var10001 = false;
                           break;
                        }
                     }
                  } else {
                     long var3;
                     try {
                        var3 = System.nanoTime();
                     } catch (Throwable var122) {
                        var10000 = var122;
                        var10001 = false;
                        break;
                     }

                     try {
                        this.processSelectedKeys();
                     } finally {
                        try {
                           this.runAllTasks((System.nanoTime() - var3) * (long)(100 - var1) / (long)var1);
                        } catch (Throwable var119) {
                           var10000 = var119;
                           var10001 = false;
                           break;
                        }
                     }
                  }
                  break label903;
               }
            }

            Throwable var5 = var10000;
            handleLoopException(var5);
         }

         boolean var2;
         try {
            if (!this.isShuttingDown()) {
               continue;
            }

            this.closeAll();
            var2 = this.confirmShutdown();
         } catch (Throwable var117) {
            handleLoopException(var117);
            continue;
         }

         if (var2) {
            return;
         }
      }
   }

   int selectNow() throws IOException {
      int var1;
      try {
         var1 = this.selector.selectNow();
      } finally {
         if (this.wakenUp.get()) {
            this.selector.wakeup();
         }

      }

      return var1;
   }

   public SelectorProvider selectorProvider() {
      return this.provider;
   }

   public void setIoRatio(int var1) {
      if (var1 > 0 && var1 <= 100) {
         this.ioRatio = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("ioRatio: ");
         var2.append(var1);
         var2.append(" (expected: 0 < ioRatio <= 100)");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   Selector unwrappedSelector() {
      return this.unwrappedSelector;
   }

   protected void wakeup(boolean var1) {
      if (!var1 && this.wakenUp.compareAndSet(false, true)) {
         this.selector.wakeup();
      }

   }

   private static final class SelectorTuple {
      final Selector selector;
      final Selector unwrappedSelector;

      SelectorTuple(Selector var1) {
         this.unwrappedSelector = var1;
         this.selector = var1;
      }

      SelectorTuple(Selector var1, Selector var2) {
         this.unwrappedSelector = var1;
         this.selector = var2;
      }
   }
}
