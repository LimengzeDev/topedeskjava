package io.netty.channel;

import androidx.concurrent.futures.AbstractResolvableFuture.SafeAtomicHelper..ExternalSyntheticBackportWithForwarding0;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.EventExecutorGroup;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class DefaultChannelPipeline implements ChannelPipeline {
   static final boolean $assertionsDisabled = false;
   private static final AtomicReferenceFieldUpdater<DefaultChannelPipeline, MessageSizeEstimator.Handle> ESTIMATOR;
   private static final String HEAD_NAME;
   private static final String TAIL_NAME;
   static final InternalLogger logger;
   private static final FastThreadLocal<Map<Class<?>, String>> nameCaches;
   private final Channel channel;
   private Map<EventExecutorGroup, EventExecutor> childExecutors;
   private volatile MessageSizeEstimator.Handle estimatorHandle;
   private boolean firstRegistration = true;
   final AbstractChannelHandlerContext head;
   private PendingHandlerCallback pendingHandlerCallbackHead;
   private boolean registered;
   private final ChannelFuture succeededFuture;
   final AbstractChannelHandlerContext tail;
   private final boolean touch = ResourceLeakDetector.isEnabled();
   private final VoidChannelPromise voidPromise;

   static {
      Class var0 = DefaultChannelPipeline.class;
      logger = InternalLoggerFactory.getInstance(var0);
      HEAD_NAME = generateName0(HeadContext.class);
      TAIL_NAME = generateName0(TailContext.class);
      nameCaches = new FastThreadLocal<Map<Class<?>, String>>() {
         protected Map<Class<?>, String> initialValue() throws Exception {
            return new WeakHashMap();
         }
      };
      ESTIMATOR = AtomicReferenceFieldUpdater.newUpdater(var0, MessageSizeEstimator.Handle.class, "estimatorHandle");
   }

   protected DefaultChannelPipeline(Channel var1) {
      this.channel = (Channel)ObjectUtil.checkNotNull(var1, "channel");
      this.succeededFuture = new SucceededChannelFuture(var1, (EventExecutor)null);
      this.voidPromise = new VoidChannelPromise(var1, true);
      TailContext var3 = new TailContext(this, this);
      this.tail = var3;
      HeadContext var2 = new HeadContext(this, this);
      this.head = var2;
      var2.next = var3;
      var3.prev = var2;
   }

   private static void addAfter0(AbstractChannelHandlerContext var0, AbstractChannelHandlerContext var1) {
      var1.prev = var0;
      var1.next = var0.next;
      var0.next.prev = var1;
      var0.next = var1;
   }

   private static void addBefore0(AbstractChannelHandlerContext var0, AbstractChannelHandlerContext var1) {
      var1.prev = var0.prev;
      var1.next = var0;
      var0.prev.next = var1;
      var0.prev = var1;
   }

   private void addFirst0(AbstractChannelHandlerContext var1) {
      AbstractChannelHandlerContext var2 = this.head.next;
      var1.prev = this.head;
      var1.next = var2;
      this.head.next = var1;
      var2.prev = var1;
   }

   private void addLast0(AbstractChannelHandlerContext var1) {
      AbstractChannelHandlerContext var2 = this.tail.prev;
      var1.prev = var2;
      var1.next = this.tail;
      var2.next = var1;
      this.tail.prev = var1;
   }

   private void callHandlerAdded0(AbstractChannelHandlerContext var1) {
      try {
         var1.setAddComplete();
         var1.handler().handlerAdded(var1);
      } catch (Throwable var34) {
         label259: {
            boolean var3 = false;

            boolean var2;
            label254: {
               label253: {
                  Throwable var10000;
                  label252: {
                     boolean var10001;
                     try {
                        remove0(var1);
                     } catch (Throwable var33) {
                        var10000 = var33;
                        var10001 = false;
                        break label252;
                     }

                     try {
                        var1.handler().handlerRemoved(var1);
                        break label253;
                     } finally {
                        label246:
                        try {
                           var1.setRemoved();
                        } catch (Throwable var31) {
                           var10000 = var31;
                           var10001 = false;
                           break label246;
                        }
                     }
                  }

                  Throwable var5 = var10000;
                  InternalLogger var7 = logger;
                  var2 = var3;
                  if (var7.isWarnEnabled()) {
                     StringBuilder var6 = new StringBuilder();
                     var6.append("Failed to remove a handler: ");
                     var6.append(var1.name());
                     var7.warn(var6.toString(), var5);
                     var2 = var3;
                  }
                  break label254;
               }

               var2 = true;
            }

            StringBuilder var35;
            if (var2) {
               var35 = new StringBuilder();
               var35.append(var1.handler().getClass().getName());
               var35.append(".handlerAdded() has thrown an exception; removed.");
               this.fireExceptionCaught(new ChannelPipelineException(var35.toString(), var34));
            } else {
               var35 = new StringBuilder();
               var35.append(var1.handler().getClass().getName());
               var35.append(".handlerAdded() has thrown an exception; also failed to remove.");
               this.fireExceptionCaught(new ChannelPipelineException(var35.toString(), var34));
            }
            break label259;
         }
      }

   }

   private void callHandlerAddedForAllHandlers() {
      // $FF: Couldn't be decompiled
   }

   private void callHandlerCallbackLater(AbstractChannelHandlerContext var1, boolean var2) {
      Object var5;
      if (var2) {
         var5 = new PendingHandlerAddedTask(this, var1);
      } else {
         var5 = new PendingHandlerRemovedTask(this, var1);
      }

      PendingHandlerCallback var4 = this.pendingHandlerCallbackHead;
      PendingHandlerCallback var3 = var4;
      if (var4 == null) {
         this.pendingHandlerCallbackHead = (PendingHandlerCallback)var5;
      } else {
         while(var3.next != null) {
            var3 = var3.next;
         }

         var3.next = (PendingHandlerCallback)var5;
      }

   }

   private void callHandlerRemoved0(AbstractChannelHandlerContext var1) {
      try {
         var1.handler().handlerRemoved(var1);
      } finally {
         try {
            var1.setRemoved();
         } catch (Throwable var13) {
            boolean var10001 = false;
            StringBuilder var2 = new StringBuilder();
            var2.append(var1.handler().getClass().getName());
            var2.append(".handlerRemoved() has thrown an exception.");
            this.fireExceptionCaught(new ChannelPipelineException(var2.toString(), var13));
            return;
         }
      }

   }

   private void checkDuplicateName(String var1) {
      if (this.context0(var1) != null) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Duplicate handler name: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   private static void checkMultiplicity(ChannelHandler var0) {
      if (var0 instanceof ChannelHandlerAdapter) {
         ChannelHandlerAdapter var2 = (ChannelHandlerAdapter)var0;
         if (!var2.isSharable() && var2.added) {
            StringBuilder var1 = new StringBuilder();
            var1.append(var2.getClass().getName());
            var1.append(" is not a @Sharable handler, so can't be added or removed multiple times.");
            throw new ChannelPipelineException(var1.toString());
         }

         var2.added = true;
      }

   }

   private EventExecutor childExecutor(EventExecutorGroup var1) {
      if (var1 == null) {
         return null;
      } else {
         Boolean var2 = (Boolean)this.channel.config().getOption(ChannelOption.SINGLE_EVENTEXECUTOR_PER_GROUP);
         if (var2 != null && !var2) {
            return var1.next();
         } else {
            Map var3 = this.childExecutors;
            Object var5 = var3;
            if (var3 == null) {
               var5 = new IdentityHashMap(4);
               this.childExecutors = (Map)var5;
            }

            EventExecutor var4 = (EventExecutor)((Map)var5).get(var1);
            EventExecutor var6 = var4;
            if (var4 == null) {
               var6 = var1.next();
               ((Map)var5).put(var1, var6);
            }

            return var6;
         }
      }
   }

   private AbstractChannelHandlerContext context0(String var1) {
      for(AbstractChannelHandlerContext var2 = this.head.next; var2 != this.tail; var2 = var2.next) {
         if (var2.name().equals(var1)) {
            return var2;
         }
      }

      return null;
   }

   private void destroy() {
      synchronized(this){}

      try {
         this.destroyUp(this.head.next, false);
      } finally {
         ;
      }

   }

   private void destroyDown(Thread param1, AbstractChannelHandlerContext param2, boolean param3) {
      // $FF: Couldn't be decompiled
   }

   private void destroyUp(AbstractChannelHandlerContext var1, boolean var2) {
      Thread var4 = Thread.currentThread();
      AbstractChannelHandlerContext var3 = this.tail;

      while(true) {
         if (var1 == var3) {
            this.destroyDown(var4, var3.prev, var2);
            break;
         }

         EventExecutor var5 = var1.executor();
         if (!var2 && !var5.inEventLoop(var4)) {
            var5.execute(new Runnable(this, var1) {
               final DefaultChannelPipeline this$0;
               final AbstractChannelHandlerContext val$finalCtx;

               {
                  this.this$0 = var1;
                  this.val$finalCtx = var2;
               }

               public void run() {
                  this.this$0.destroyUp(this.val$finalCtx, true);
               }
            });
            break;
         }

         var1 = var1.next;
         var2 = false;
      }

   }

   private String filterName(String var1, ChannelHandler var2) {
      if (var1 == null) {
         return this.generateName(var2);
      } else {
         this.checkDuplicateName(var1);
         return var1;
      }
   }

   private String generateName(ChannelHandler var1) {
      Map var5 = (Map)nameCaches.get();
      Class var6 = var1.getClass();
      String var4 = (String)var5.get(var6);
      String var7 = var4;
      if (var4 == null) {
         var7 = generateName0(var6);
         var5.put(var6, var7);
      }

      var4 = var7;
      if (this.context0(var7) != null) {
         int var3 = var7.length();
         int var2 = 1;
         var7 = var7.substring(0, var3 - 1);

         while(true) {
            StringBuilder var8 = new StringBuilder();
            var8.append(var7);
            var8.append(var2);
            var4 = var8.toString();
            if (this.context0(var4) == null) {
               break;
            }

            ++var2;
         }
      }

      return var4;
   }

   private static String generateName0(Class<?> var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName(var0));
      var1.append("#0");
      return var1.toString();
   }

   private AbstractChannelHandlerContext getContextOrDie(ChannelHandler var1) {
      AbstractChannelHandlerContext var2 = (AbstractChannelHandlerContext)this.context(var1);
      if (var2 != null) {
         return var2;
      } else {
         throw new NoSuchElementException(var1.getClass().getName());
      }
   }

   private AbstractChannelHandlerContext getContextOrDie(Class<? extends ChannelHandler> var1) {
      AbstractChannelHandlerContext var2 = (AbstractChannelHandlerContext)this.context(var1);
      if (var2 != null) {
         return var2;
      } else {
         throw new NoSuchElementException(var1.getName());
      }
   }

   private AbstractChannelHandlerContext getContextOrDie(String var1) {
      AbstractChannelHandlerContext var2 = (AbstractChannelHandlerContext)this.context(var1);
      if (var2 != null) {
         return var2;
      } else {
         throw new NoSuchElementException(var1);
      }
   }

   private AbstractChannelHandlerContext newContext(EventExecutorGroup var1, String var2, ChannelHandler var3) {
      return new DefaultChannelHandlerContext(this, this.childExecutor(var1), var2, var3);
   }

   private AbstractChannelHandlerContext remove(AbstractChannelHandlerContext var1) {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label207: {
         try {
            remove0(var1);
            if (!this.registered) {
               this.callHandlerCallbackLater(var1, false);
               return var1;
            }
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label207;
         }

         try {
            EventExecutor var2 = var1.executor();
            if (!var2.inEventLoop()) {
               Runnable var3 = new Runnable(this, var1) {
                  final DefaultChannelPipeline this$0;
                  final AbstractChannelHandlerContext val$ctx;

                  {
                     this.this$0 = var1;
                     this.val$ctx = var2;
                  }

                  public void run() {
                     this.this$0.callHandlerRemoved0(this.val$ctx);
                  }
               };
               var2.execute(var3);
               return var1;
            }
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label207;
         }

         try {
            ;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label207;
         }

         this.callHandlerRemoved0(var1);
         return var1;
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   private static void remove0(AbstractChannelHandlerContext var0) {
      AbstractChannelHandlerContext var1 = var0.prev;
      var0 = var0.next;
      var1.next = var0;
      var0.prev = var1;
   }

   private <T extends ChannelHandler> T removeIfExists(ChannelHandlerContext var1) {
      return var1 == null ? null : this.remove((AbstractChannelHandlerContext)var1).handler();
   }

   private ChannelHandler replace(AbstractChannelHandlerContext var1, String var2, ChannelHandler var3) {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label521: {
         try {
            checkMultiplicity(var3);
         } catch (Throwable var58) {
            var10000 = var58;
            var10001 = false;
            break label521;
         }

         String var4;
         if (var2 == null) {
            try {
               var4 = this.generateName(var3);
            } catch (Throwable var57) {
               var10000 = var57;
               var10001 = false;
               break label521;
            }
         } else {
            label522: {
               var4 = var2;

               try {
                  if (var1.name().equals(var2)) {
                     break label522;
                  }

                  this.checkDuplicateName(var2);
               } catch (Throwable var60) {
                  var10000 = var60;
                  var10001 = false;
                  break label521;
               }

               var4 = var2;
            }
         }

         AbstractChannelHandlerContext var64;
         ChannelHandler var62;
         try {
            var64 = this.newContext(var1.executor, var4, var3);
            replace0(var1, var64);
            if (!this.registered) {
               this.callHandlerCallbackLater(var64, true);
               this.callHandlerCallbackLater(var1, false);
               var62 = var1.handler();
               return var62;
            }
         } catch (Throwable var56) {
            var10000 = var56;
            var10001 = false;
            break label521;
         }

         try {
            EventExecutor var63 = var1.executor();
            if (!var63.inEventLoop()) {
               Runnable var65 = new Runnable(this, var64, var1) {
                  final DefaultChannelPipeline this$0;
                  final AbstractChannelHandlerContext val$ctx;
                  final AbstractChannelHandlerContext val$newCtx;

                  {
                     this.this$0 = var1;
                     this.val$newCtx = var2;
                     this.val$ctx = var3;
                  }

                  public void run() {
                     this.this$0.callHandlerAdded0(this.val$newCtx);
                     this.this$0.callHandlerRemoved0(this.val$ctx);
                  }
               };
               var63.execute(var65);
               var62 = var1.handler();
               return var62;
            }
         } catch (Throwable var59) {
            var10000 = var59;
            var10001 = false;
            break label521;
         }

         try {
            ;
         } catch (Throwable var55) {
            var10000 = var55;
            var10001 = false;
            break label521;
         }

         this.callHandlerAdded0(var64);
         this.callHandlerRemoved0(var1);
         return var1.handler();
      }

      while(true) {
         Throwable var61 = var10000;

         try {
            throw var61;
         } catch (Throwable var54) {
            var10000 = var54;
            var10001 = false;
            continue;
         }
      }
   }

   private static void replace0(AbstractChannelHandlerContext var0, AbstractChannelHandlerContext var1) {
      AbstractChannelHandlerContext var3 = var0.prev;
      AbstractChannelHandlerContext var2 = var0.next;
      var1.prev = var3;
      var1.next = var2;
      var3.next = var1;
      var2.prev = var1;
      var0.prev = var1;
      var0.next = var1;
   }

   public final ChannelPipeline addAfter(EventExecutorGroup var1, String var2, String var3, ChannelHandler var4) {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label207: {
         AbstractChannelHandlerContext var25;
         try {
            checkMultiplicity(var4);
            var3 = this.filterName(var3, var4);
            AbstractChannelHandlerContext var27 = this.getContextOrDie(var2);
            var25 = this.newContext(var1, var3, var4);
            addAfter0(var27, var25);
            if (!this.registered) {
               var25.setAddPending();
               this.callHandlerCallbackLater(var25, true);
               return this;
            }
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label207;
         }

         try {
            EventExecutor var28 = var25.executor();
            if (!var28.inEventLoop()) {
               var25.setAddPending();
               Runnable var29 = new Runnable(this, var25) {
                  final DefaultChannelPipeline this$0;
                  final AbstractChannelHandlerContext val$newCtx;

                  {
                     this.this$0 = var1;
                     this.val$newCtx = var2;
                  }

                  public void run() {
                     this.this$0.callHandlerAdded0(this.val$newCtx);
                  }
               };
               var28.execute(var29);
               return this;
            }
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label207;
         }

         try {
            ;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label207;
         }

         this.callHandlerAdded0(var25);
         return this;
      }

      while(true) {
         Throwable var26 = var10000;

         try {
            throw var26;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   public final ChannelPipeline addAfter(String var1, String var2, ChannelHandler var3) {
      return this.addAfter((EventExecutorGroup)null, var1, var2, var3);
   }

   public final ChannelPipeline addBefore(EventExecutorGroup var1, String var2, String var3, ChannelHandler var4) {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label207: {
         AbstractChannelHandlerContext var25;
         try {
            checkMultiplicity(var4);
            var3 = this.filterName(var3, var4);
            AbstractChannelHandlerContext var27 = this.getContextOrDie(var2);
            var25 = this.newContext(var1, var3, var4);
            addBefore0(var27, var25);
            if (!this.registered) {
               var25.setAddPending();
               this.callHandlerCallbackLater(var25, true);
               return this;
            }
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label207;
         }

         try {
            EventExecutor var28 = var25.executor();
            if (!var28.inEventLoop()) {
               var25.setAddPending();
               Runnable var29 = new Runnable(this, var25) {
                  final DefaultChannelPipeline this$0;
                  final AbstractChannelHandlerContext val$newCtx;

                  {
                     this.this$0 = var1;
                     this.val$newCtx = var2;
                  }

                  public void run() {
                     this.this$0.callHandlerAdded0(this.val$newCtx);
                  }
               };
               var28.execute(var29);
               return this;
            }
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label207;
         }

         try {
            ;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label207;
         }

         this.callHandlerAdded0(var25);
         return this;
      }

      while(true) {
         Throwable var26 = var10000;

         try {
            throw var26;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   public final ChannelPipeline addBefore(String var1, String var2, ChannelHandler var3) {
      return this.addBefore((EventExecutorGroup)null, var1, var2, var3);
   }

   public final ChannelPipeline addFirst(ChannelHandler var1) {
      return this.addFirst((String)null, (ChannelHandler)var1);
   }

   public final ChannelPipeline addFirst(EventExecutorGroup var1, String var2, ChannelHandler var3) {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label207: {
         AbstractChannelHandlerContext var27;
         try {
            checkMultiplicity(var3);
            var27 = this.newContext(var1, this.filterName(var2, var3), var3);
            this.addFirst0(var27);
            if (!this.registered) {
               var27.setAddPending();
               this.callHandlerCallbackLater(var27, true);
               return this;
            }
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label207;
         }

         try {
            EventExecutor var26 = var27.executor();
            if (!var26.inEventLoop()) {
               var27.setAddPending();
               Runnable var25 = new Runnable(this, var27) {
                  final DefaultChannelPipeline this$0;
                  final AbstractChannelHandlerContext val$newCtx;

                  {
                     this.this$0 = var1;
                     this.val$newCtx = var2;
                  }

                  public void run() {
                     this.this$0.callHandlerAdded0(this.val$newCtx);
                  }
               };
               var26.execute(var25);
               return this;
            }
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label207;
         }

         try {
            ;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label207;
         }

         this.callHandlerAdded0(var27);
         return this;
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   public final ChannelPipeline addFirst(EventExecutorGroup var1, ChannelHandler... var2) {
      Objects.requireNonNull(var2, "handlers");
      if (var2.length != 0 && var2[0] != null) {
         int var3;
         for(var3 = 1; var3 < var2.length && var2[var3] != null; ++var3) {
         }

         --var3;

         while(var3 >= 0) {
            this.addFirst(var1, (String)null, var2[var3]);
            --var3;
         }
      }

      return this;
   }

   public final ChannelPipeline addFirst(String var1, ChannelHandler var2) {
      return this.addFirst((EventExecutorGroup)null, var1, var2);
   }

   public final ChannelPipeline addFirst(ChannelHandler... var1) {
      return this.addFirst((EventExecutorGroup)null, (ChannelHandler[])var1);
   }

   public final ChannelPipeline addLast(ChannelHandler var1) {
      return this.addLast((String)null, (ChannelHandler)var1);
   }

   public final ChannelPipeline addLast(EventExecutorGroup var1, String var2, ChannelHandler var3) {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label207: {
         AbstractChannelHandlerContext var27;
         try {
            checkMultiplicity(var3);
            var27 = this.newContext(var1, this.filterName(var2, var3), var3);
            this.addLast0(var27);
            if (!this.registered) {
               var27.setAddPending();
               this.callHandlerCallbackLater(var27, true);
               return this;
            }
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label207;
         }

         try {
            EventExecutor var26 = var27.executor();
            if (!var26.inEventLoop()) {
               var27.setAddPending();
               Runnable var25 = new Runnable(this, var27) {
                  final DefaultChannelPipeline this$0;
                  final AbstractChannelHandlerContext val$newCtx;

                  {
                     this.this$0 = var1;
                     this.val$newCtx = var2;
                  }

                  public void run() {
                     this.this$0.callHandlerAdded0(this.val$newCtx);
                  }
               };
               var26.execute(var25);
               return this;
            }
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label207;
         }

         try {
            ;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label207;
         }

         this.callHandlerAdded0(var27);
         return this;
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   public final ChannelPipeline addLast(EventExecutorGroup var1, ChannelHandler... var2) {
      Objects.requireNonNull(var2, "handlers");
      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         ChannelHandler var5 = var2[var3];
         if (var5 == null) {
            break;
         }

         this.addLast(var1, (String)null, var5);
      }

      return this;
   }

   public final ChannelPipeline addLast(String var1, ChannelHandler var2) {
      return this.addLast((EventExecutorGroup)null, var1, var2);
   }

   public final ChannelPipeline addLast(ChannelHandler... var1) {
      return this.addLast((EventExecutorGroup)null, (ChannelHandler[])var1);
   }

   public final ChannelFuture bind(SocketAddress var1) {
      return this.tail.bind(var1);
   }

   public final ChannelFuture bind(SocketAddress var1, ChannelPromise var2) {
      return this.tail.bind(var1, var2);
   }

   public final Channel channel() {
      return this.channel;
   }

   public final ChannelFuture close() {
      return this.tail.close();
   }

   public final ChannelFuture close(ChannelPromise var1) {
      return this.tail.close(var1);
   }

   public final ChannelFuture connect(SocketAddress var1) {
      return this.tail.connect(var1);
   }

   public final ChannelFuture connect(SocketAddress var1, ChannelPromise var2) {
      return this.tail.connect(var1, var2);
   }

   public final ChannelFuture connect(SocketAddress var1, SocketAddress var2) {
      return this.tail.connect(var1, var2);
   }

   public final ChannelFuture connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3) {
      return this.tail.connect(var1, var2, var3);
   }

   public final ChannelHandlerContext context(ChannelHandler var1) {
      Objects.requireNonNull(var1, "handler");

      for(AbstractChannelHandlerContext var2 = this.head.next; var2 != null; var2 = var2.next) {
         if (var2.handler() == var1) {
            return var2;
         }
      }

      return null;
   }

   public final ChannelHandlerContext context(Class<? extends ChannelHandler> var1) {
      Objects.requireNonNull(var1, "handlerType");

      for(AbstractChannelHandlerContext var2 = this.head.next; var2 != null; var2 = var2.next) {
         if (var1.isAssignableFrom(var2.handler().getClass())) {
            return var2;
         }
      }

      return null;
   }

   public final ChannelHandlerContext context(String var1) {
      Objects.requireNonNull(var1, "name");
      return this.context0(var1);
   }

   protected void decrementPendingOutboundBytes(long var1) {
      ChannelOutboundBuffer var3 = this.channel.unsafe().outboundBuffer();
      if (var3 != null) {
         var3.decrementPendingOutboundBytes(var1);
      }

   }

   public final ChannelFuture deregister() {
      return this.tail.deregister();
   }

   public final ChannelFuture deregister(ChannelPromise var1) {
      return this.tail.deregister(var1);
   }

   public final ChannelFuture disconnect() {
      return this.tail.disconnect();
   }

   public final ChannelFuture disconnect(ChannelPromise var1) {
      return this.tail.disconnect(var1);
   }

   final MessageSizeEstimator.Handle estimatorHandle() {
      MessageSizeEstimator.Handle var2 = this.estimatorHandle;
      MessageSizeEstimator.Handle var1 = var2;
      if (var2 == null) {
         var2 = this.channel.config().getMessageSizeEstimator().newHandle();
         var1 = var2;
         if (!ExternalSyntheticBackportWithForwarding0.m(ESTIMATOR, this, (Object)null, var2)) {
            var1 = this.estimatorHandle;
         }
      }

      return var1;
   }

   public final ChannelPipeline fireChannelActive() {
      AbstractChannelHandlerContext.invokeChannelActive(this.head);
      return this;
   }

   public final ChannelPipeline fireChannelInactive() {
      AbstractChannelHandlerContext.invokeChannelInactive(this.head);
      return this;
   }

   public final ChannelPipeline fireChannelRead(Object var1) {
      AbstractChannelHandlerContext.invokeChannelRead(this.head, var1);
      return this;
   }

   public final ChannelPipeline fireChannelReadComplete() {
      AbstractChannelHandlerContext.invokeChannelReadComplete(this.head);
      return this;
   }

   public final ChannelPipeline fireChannelRegistered() {
      AbstractChannelHandlerContext.invokeChannelRegistered(this.head);
      return this;
   }

   public final ChannelPipeline fireChannelUnregistered() {
      AbstractChannelHandlerContext.invokeChannelUnregistered(this.head);
      return this;
   }

   public final ChannelPipeline fireChannelWritabilityChanged() {
      AbstractChannelHandlerContext.invokeChannelWritabilityChanged(this.head);
      return this;
   }

   public final ChannelPipeline fireExceptionCaught(Throwable var1) {
      AbstractChannelHandlerContext.invokeExceptionCaught(this.head, var1);
      return this;
   }

   public final ChannelPipeline fireUserEventTriggered(Object var1) {
      AbstractChannelHandlerContext.invokeUserEventTriggered(this.head, var1);
      return this;
   }

   public final ChannelHandler first() {
      ChannelHandlerContext var1 = this.firstContext();
      return var1 == null ? null : var1.handler();
   }

   public final ChannelHandlerContext firstContext() {
      return this.head.next == this.tail ? null : this.head.next;
   }

   public final ChannelPipeline flush() {
      this.tail.flush();
      return this;
   }

   public final <T extends ChannelHandler> T get(Class<T> var1) {
      ChannelHandlerContext var2 = this.context(var1);
      return var2 == null ? null : var2.handler();
   }

   public final ChannelHandler get(String var1) {
      ChannelHandlerContext var2 = this.context(var1);
      return var2 == null ? null : var2.handler();
   }

   protected void incrementPendingOutboundBytes(long var1) {
      ChannelOutboundBuffer var3 = this.channel.unsafe().outboundBuffer();
      if (var3 != null) {
         var3.incrementPendingOutboundBytes(var1);
      }

   }

   final void invokeHandlerAddedIfNeeded() {
      if (this.firstRegistration) {
         this.firstRegistration = false;
         this.callHandlerAddedForAllHandlers();
      }

   }

   public final Iterator<Map.Entry<String, ChannelHandler>> iterator() {
      return this.toMap().entrySet().iterator();
   }

   public final ChannelHandler last() {
      AbstractChannelHandlerContext var1 = this.tail.prev;
      return var1 == this.head ? null : var1.handler();
   }

   public final ChannelHandlerContext lastContext() {
      AbstractChannelHandlerContext var2 = this.tail.prev;
      AbstractChannelHandlerContext var1 = var2;
      if (var2 == this.head) {
         var1 = null;
      }

      return var1;
   }

   public final List<String> names() {
      ArrayList var2 = new ArrayList();

      for(AbstractChannelHandlerContext var1 = this.head.next; var1 != null; var1 = var1.next) {
         var2.add(var1.name());
      }

      return var2;
   }

   public final ChannelFuture newFailedFuture(Throwable var1) {
      return new FailedChannelFuture(this.channel, (EventExecutor)null, var1);
   }

   public final ChannelProgressivePromise newProgressivePromise() {
      return new DefaultChannelProgressivePromise(this.channel);
   }

   public final ChannelPromise newPromise() {
      return new DefaultChannelPromise(this.channel);
   }

   public final ChannelFuture newSucceededFuture() {
      return this.succeededFuture;
   }

   protected void onUnhandledChannelWritabilityChanged() {
   }

   protected void onUnhandledInboundChannelActive() {
   }

   protected void onUnhandledInboundChannelInactive() {
   }

   protected void onUnhandledInboundChannelReadComplete() {
   }

   protected void onUnhandledInboundException(Throwable var1) {
      try {
         logger.warn("An exceptionCaught() event was fired, and it reached at the tail of the pipeline. It usually means the last handler in the pipeline did not handle the exception.", var1);
      } finally {
         ReferenceCountUtil.release(var1);
      }

   }

   protected void onUnhandledInboundMessage(Object var1) {
      try {
         logger.debug("Discarded inbound message {} that reached at the tail of the pipeline. Please check your pipeline configuration.", var1);
      } finally {
         ReferenceCountUtil.release(var1);
      }

   }

   protected void onUnhandledInboundUserEventTriggered(Object var1) {
      ReferenceCountUtil.release(var1);
   }

   public final ChannelPipeline read() {
      this.tail.read();
      return this;
   }

   public final <T extends ChannelHandler> T remove(Class<T> var1) {
      return this.remove(this.getContextOrDie(var1)).handler();
   }

   public final ChannelHandler remove(String var1) {
      return this.remove(this.getContextOrDie(var1)).handler();
   }

   public final ChannelPipeline remove(ChannelHandler var1) {
      this.remove(this.getContextOrDie(var1));
      return this;
   }

   public final ChannelHandler removeFirst() {
      if (this.head.next != this.tail) {
         return this.remove(this.head.next).handler();
      } else {
         throw new NoSuchElementException();
      }
   }

   public final <T extends ChannelHandler> T removeIfExists(ChannelHandler var1) {
      return this.removeIfExists(this.context(var1));
   }

   public final <T extends ChannelHandler> T removeIfExists(Class<T> var1) {
      return this.removeIfExists(this.context(var1));
   }

   public final <T extends ChannelHandler> T removeIfExists(String var1) {
      return this.removeIfExists(this.context(var1));
   }

   public final ChannelHandler removeLast() {
      AbstractChannelHandlerContext var2 = this.head.next;
      AbstractChannelHandlerContext var1 = this.tail;
      if (var2 != var1) {
         return this.remove(var1.prev).handler();
      } else {
         throw new NoSuchElementException();
      }
   }

   public final <T extends ChannelHandler> T replace(Class<T> var1, String var2, ChannelHandler var3) {
      return this.replace(this.getContextOrDie(var1), var2, var3);
   }

   public final ChannelHandler replace(String var1, String var2, ChannelHandler var3) {
      return this.replace(this.getContextOrDie(var1), var2, var3);
   }

   public final ChannelPipeline replace(ChannelHandler var1, String var2, ChannelHandler var3) {
      this.replace(this.getContextOrDie(var1), var2, var3);
      return this;
   }

   public final Map<String, ChannelHandler> toMap() {
      LinkedHashMap var2 = new LinkedHashMap();

      for(AbstractChannelHandlerContext var1 = this.head.next; var1 != this.tail; var1 = var1.next) {
         var2.put(var1.name(), var1.handler());
      }

      return var2;
   }

   public final String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append(StringUtil.simpleClassName((Object)this));
      var2.append('{');
      AbstractChannelHandlerContext var1 = this.head.next;

      while(var1 != this.tail) {
         var2.append('(');
         var2.append(var1.name());
         var2.append(" = ");
         var2.append(var1.handler().getClass().getName());
         var2.append(')');
         var1 = var1.next;
         if (var1 == this.tail) {
            break;
         }

         var2.append(", ");
      }

      var2.append('}');
      return var2.toString();
   }

   final Object touch(Object var1, AbstractChannelHandlerContext var2) {
      Object var3 = var1;
      if (this.touch) {
         var3 = ReferenceCountUtil.touch(var1, var2);
      }

      return var3;
   }

   public final ChannelPromise voidPromise() {
      return this.voidPromise;
   }

   public final ChannelFuture write(Object var1) {
      return this.tail.write(var1);
   }

   public final ChannelFuture write(Object var1, ChannelPromise var2) {
      return this.tail.write(var1, var2);
   }

   public final ChannelFuture writeAndFlush(Object var1) {
      return this.tail.writeAndFlush(var1);
   }

   public final ChannelFuture writeAndFlush(Object var1, ChannelPromise var2) {
      return this.tail.writeAndFlush(var1, var2);
   }

   final class HeadContext extends AbstractChannelHandlerContext implements ChannelOutboundHandler, ChannelInboundHandler {
      final DefaultChannelPipeline this$0;
      private final Channel.Unsafe unsafe;

      HeadContext(DefaultChannelPipeline var1, DefaultChannelPipeline var2) {
         super(var2, (EventExecutor)null, DefaultChannelPipeline.HEAD_NAME, false, true);
         this.this$0 = var1;
         this.unsafe = var2.channel().unsafe();
         this.setAddComplete();
      }

      private void readIfIsAutoRead() {
         if (this.this$0.channel.config().isAutoRead()) {
            this.this$0.channel.read();
         }

      }

      public void bind(ChannelHandlerContext var1, SocketAddress var2, ChannelPromise var3) throws Exception {
         this.unsafe.bind(var2, var3);
      }

      public void channelActive(ChannelHandlerContext var1) throws Exception {
         var1.fireChannelActive();
         this.readIfIsAutoRead();
      }

      public void channelInactive(ChannelHandlerContext var1) throws Exception {
         var1.fireChannelInactive();
      }

      public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
         var1.fireChannelRead(var2);
      }

      public void channelReadComplete(ChannelHandlerContext var1) throws Exception {
         var1.fireChannelReadComplete();
         this.readIfIsAutoRead();
      }

      public void channelRegistered(ChannelHandlerContext var1) throws Exception {
         this.this$0.invokeHandlerAddedIfNeeded();
         var1.fireChannelRegistered();
      }

      public void channelUnregistered(ChannelHandlerContext var1) throws Exception {
         var1.fireChannelUnregistered();
         if (!this.this$0.channel.isOpen()) {
            this.this$0.destroy();
         }

      }

      public void channelWritabilityChanged(ChannelHandlerContext var1) throws Exception {
         var1.fireChannelWritabilityChanged();
      }

      public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
         this.unsafe.close(var2);
      }

      public void connect(ChannelHandlerContext var1, SocketAddress var2, SocketAddress var3, ChannelPromise var4) throws Exception {
         this.unsafe.connect(var2, var3, var4);
      }

      public void deregister(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
         this.unsafe.deregister(var2);
      }

      public void disconnect(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
         this.unsafe.disconnect(var2);
      }

      public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
         var1.fireExceptionCaught(var2);
      }

      public void flush(ChannelHandlerContext var1) throws Exception {
         this.unsafe.flush();
      }

      public ChannelHandler handler() {
         return this;
      }

      public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      }

      public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      }

      public void read(ChannelHandlerContext var1) {
         this.unsafe.beginRead();
      }

      public void userEventTriggered(ChannelHandlerContext var1, Object var2) throws Exception {
         var1.fireUserEventTriggered(var2);
      }

      public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
         this.unsafe.write(var2, var3);
      }
   }

   private final class PendingHandlerAddedTask extends PendingHandlerCallback {
      final DefaultChannelPipeline this$0;

      PendingHandlerAddedTask(DefaultChannelPipeline var1, AbstractChannelHandlerContext var2) {
         super(var2);
         this.this$0 = var1;
      }

      void execute() {
         EventExecutor var1 = this.ctx.executor();
         if (var1.inEventLoop()) {
            this.this$0.callHandlerAdded0(this.ctx);
         } else {
            try {
               var1.execute(this);
            } catch (RejectedExecutionException var3) {
               if (DefaultChannelPipeline.logger.isWarnEnabled()) {
                  DefaultChannelPipeline.logger.warn("Can't invoke handlerAdded() as the EventExecutor {} rejected it, removing handler {}.", var1, this.ctx.name(), var3);
               }

               DefaultChannelPipeline.remove0(this.ctx);
               this.ctx.setRemoved();
            }
         }

      }

      public void run() {
         this.this$0.callHandlerAdded0(this.ctx);
      }
   }

   private abstract static class PendingHandlerCallback implements Runnable {
      final AbstractChannelHandlerContext ctx;
      PendingHandlerCallback next;

      PendingHandlerCallback(AbstractChannelHandlerContext var1) {
         this.ctx = var1;
      }

      abstract void execute();
   }

   private final class PendingHandlerRemovedTask extends PendingHandlerCallback {
      final DefaultChannelPipeline this$0;

      PendingHandlerRemovedTask(DefaultChannelPipeline var1, AbstractChannelHandlerContext var2) {
         super(var2);
         this.this$0 = var1;
      }

      void execute() {
         EventExecutor var2 = this.ctx.executor();
         if (var2.inEventLoop()) {
            this.this$0.callHandlerRemoved0(this.ctx);
         } else {
            try {
               var2.execute(this);
            } catch (RejectedExecutionException var3) {
               if (DefaultChannelPipeline.logger.isWarnEnabled()) {
                  DefaultChannelPipeline.logger.warn("Can't invoke handlerRemoved() as the EventExecutor {} rejected it, removing handler {}.", var2, this.ctx.name(), var3);
               }

               this.ctx.setRemoved();
            }
         }

      }

      public void run() {
         this.this$0.callHandlerRemoved0(this.ctx);
      }
   }

   final class TailContext extends AbstractChannelHandlerContext implements ChannelInboundHandler {
      final DefaultChannelPipeline this$0;

      TailContext(DefaultChannelPipeline var1, DefaultChannelPipeline var2) {
         super(var2, (EventExecutor)null, DefaultChannelPipeline.TAIL_NAME, true, false);
         this.this$0 = var1;
         this.setAddComplete();
      }

      public void channelActive(ChannelHandlerContext var1) throws Exception {
         this.this$0.onUnhandledInboundChannelActive();
      }

      public void channelInactive(ChannelHandlerContext var1) throws Exception {
         this.this$0.onUnhandledInboundChannelInactive();
      }

      public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
         this.this$0.onUnhandledInboundMessage(var2);
      }

      public void channelReadComplete(ChannelHandlerContext var1) throws Exception {
         this.this$0.onUnhandledInboundChannelReadComplete();
      }

      public void channelRegistered(ChannelHandlerContext var1) throws Exception {
      }

      public void channelUnregistered(ChannelHandlerContext var1) throws Exception {
      }

      public void channelWritabilityChanged(ChannelHandlerContext var1) throws Exception {
         this.this$0.onUnhandledChannelWritabilityChanged();
      }

      public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
         this.this$0.onUnhandledInboundException(var2);
      }

      public ChannelHandler handler() {
         return this;
      }

      public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      }

      public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      }

      public void userEventTriggered(ChannelHandlerContext var1, Object var2) throws Exception {
         this.this$0.onUnhandledInboundUserEventTriggered(var2);
      }
   }
}
