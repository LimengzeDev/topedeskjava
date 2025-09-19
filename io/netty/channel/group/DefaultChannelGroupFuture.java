package io.netty.channel.group;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.BlockingOperationException;
import io.netty.util.concurrent.DefaultPromise;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.ImmediateEventExecutor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

final class DefaultChannelGroupFuture extends DefaultPromise<Void> implements ChannelGroupFuture {
   private final ChannelFutureListener childListener = new ChannelFutureListener(this) {
      static final boolean $assertionsDisabled = false;
      final DefaultChannelGroupFuture this$0;

      {
         this.this$0 = var1;
      }

      public void operationComplete(ChannelFuture var1) throws Exception {
         boolean var2;
         label400: {
            Throwable var10000;
            boolean var10001;
            label401: {
               boolean var3 = var1.isSuccess();
               DefaultChannelGroupFuture var36 = this.this$0;
               synchronized(var36){}
               if (var3) {
                  try {
                     DefaultChannelGroupFuture.access$008(this.this$0);
                  } catch (Throwable var35) {
                     var10000 = var35;
                     var10001 = false;
                     break label401;
                  }
               } else {
                  try {
                     DefaultChannelGroupFuture.access$108(this.this$0);
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label401;
                  }
               }

               label389: {
                  label388: {
                     try {
                        if (this.this$0.successCount + this.this$0.failureCount == this.this$0.futures.size()) {
                           break label388;
                        }
                     } catch (Throwable var33) {
                        var10000 = var33;
                        var10001 = false;
                        break label401;
                     }

                     var2 = false;
                     break label389;
                  }

                  var2 = true;
               }

               label382:
               try {
                  break label400;
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label382;
               }
            }

            while(true) {
               Throwable var4 = var10000;

               try {
                  throw var4;
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  continue;
               }
            }
         }

         if (var2) {
            if (this.this$0.failureCount > 0) {
               ArrayList var37 = new ArrayList(this.this$0.failureCount);
               Iterator var38 = this.this$0.futures.values().iterator();

               while(var38.hasNext()) {
                  ChannelFuture var5 = (ChannelFuture)var38.next();
                  if (!var5.isSuccess()) {
                     var37.add(new DefaultEntry(var5.channel(), var5.cause()));
                  }
               }

               this.this$0.setFailure0(new ChannelGroupException(var37));
            } else {
               this.this$0.setSuccess0();
            }
         }

      }
   };
   private int failureCount;
   private final Map<Channel, ChannelFuture> futures;
   private final ChannelGroup group;
   private int successCount;

   DefaultChannelGroupFuture(ChannelGroup var1, Collection<ChannelFuture> var2, EventExecutor var3) {
      super(var3);
      Objects.requireNonNull(var1, "group");
      Objects.requireNonNull(var2, "futures");
      this.group = var1;
      LinkedHashMap var4 = new LinkedHashMap();
      Iterator var7 = var2.iterator();

      while(var7.hasNext()) {
         ChannelFuture var8 = (ChannelFuture)var7.next();
         var4.put(var8.channel(), var8);
      }

      Map var5 = Collections.unmodifiableMap(var4);
      this.futures = var5;
      Iterator var6 = var5.values().iterator();

      while(var6.hasNext()) {
         ((ChannelFuture)var6.next()).addListener(this.childListener);
      }

      if (this.futures.isEmpty()) {
         this.setSuccess0();
      }

   }

   DefaultChannelGroupFuture(ChannelGroup var1, Map<Channel, ChannelFuture> var2, EventExecutor var3) {
      super(var3);
      this.group = var1;
      Map var4 = Collections.unmodifiableMap(var2);
      this.futures = var4;
      Iterator var5 = var4.values().iterator();

      while(var5.hasNext()) {
         ((ChannelFuture)var5.next()).addListener(this.childListener);
      }

      if (this.futures.isEmpty()) {
         this.setSuccess0();
      }

   }

   // $FF: synthetic method
   static int access$008(DefaultChannelGroupFuture var0) {
      int var1 = var0.successCount++;
      return var1;
   }

   // $FF: synthetic method
   static int access$108(DefaultChannelGroupFuture var0) {
      int var1 = var0.failureCount++;
      return var1;
   }

   private void setFailure0(ChannelGroupException var1) {
      super.setFailure(var1);
   }

   private void setSuccess0() {
      super.setSuccess((Object)null);
   }

   public DefaultChannelGroupFuture addListener(GenericFutureListener<? extends Future<? super Void>> var1) {
      super.addListener(var1);
      return this;
   }

   public DefaultChannelGroupFuture addListeners(GenericFutureListener<? extends Future<? super Void>>... var1) {
      super.addListeners(var1);
      return this;
   }

   public DefaultChannelGroupFuture await() throws InterruptedException {
      super.await();
      return this;
   }

   public DefaultChannelGroupFuture awaitUninterruptibly() {
      super.awaitUninterruptibly();
      return this;
   }

   public ChannelGroupException cause() {
      return (ChannelGroupException)super.cause();
   }

   protected void checkDeadLock() {
      EventExecutor var1 = this.executor();
      if (var1 != null && var1 != ImmediateEventExecutor.INSTANCE && var1.inEventLoop()) {
         throw new BlockingOperationException();
      }
   }

   public ChannelFuture find(Channel var1) {
      return (ChannelFuture)this.futures.get(var1);
   }

   public ChannelGroup group() {
      return this.group;
   }

   public boolean isPartialFailure() {
      synchronized(this){}

      boolean var3;
      label91: {
         Throwable var10000;
         label96: {
            int var1;
            boolean var10001;
            try {
               var1 = this.failureCount;
            } catch (Throwable var10) {
               var10000 = var10;
               var10001 = false;
               break label96;
            }

            if (var1 == 0) {
               break label91;
            }

            int var2;
            try {
               var2 = this.futures.size();
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break label96;
            }

            if (var1 != var2) {
               var3 = true;
               return var3;
            }
            break label91;
         }

         Throwable var4 = var10000;
         throw var4;
      }

      var3 = false;
      return var3;
   }

   public boolean isPartialSuccess() {
      synchronized(this){}

      boolean var3;
      label91: {
         Throwable var10000;
         label96: {
            int var1;
            boolean var10001;
            try {
               var1 = this.successCount;
            } catch (Throwable var10) {
               var10000 = var10;
               var10001 = false;
               break label96;
            }

            if (var1 == 0) {
               break label91;
            }

            int var2;
            try {
               var2 = this.futures.size();
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break label96;
            }

            if (var1 != var2) {
               var3 = true;
               return var3;
            }
            break label91;
         }

         Throwable var4 = var10000;
         throw var4;
      }

      var3 = false;
      return var3;
   }

   public Iterator<ChannelFuture> iterator() {
      return this.futures.values().iterator();
   }

   public DefaultChannelGroupFuture removeListener(GenericFutureListener<? extends Future<? super Void>> var1) {
      super.removeListener(var1);
      return this;
   }

   public DefaultChannelGroupFuture removeListeners(GenericFutureListener<? extends Future<? super Void>>... var1) {
      super.removeListeners(var1);
      return this;
   }

   public DefaultChannelGroupFuture setFailure(Throwable var1) {
      throw new IllegalStateException();
   }

   public DefaultChannelGroupFuture setSuccess(Void var1) {
      throw new IllegalStateException();
   }

   public DefaultChannelGroupFuture sync() throws InterruptedException {
      super.sync();
      return this;
   }

   public DefaultChannelGroupFuture syncUninterruptibly() {
      super.syncUninterruptibly();
      return this;
   }

   public boolean tryFailure(Throwable var1) {
      throw new IllegalStateException();
   }

   public boolean trySuccess(Void var1) {
      throw new IllegalStateException();
   }

   private static final class DefaultEntry<K, V> implements Map.Entry<K, V> {
      private final K key;
      private final V value;

      DefaultEntry(K var1, V var2) {
         this.key = var1;
         this.value = var2;
      }

      public K getKey() {
         return this.key;
      }

      public V getValue() {
         return this.value;
      }

      public V setValue(V var1) {
         throw new UnsupportedOperationException("read-only");
      }
   }
}
