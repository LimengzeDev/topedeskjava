package io.netty.channel.group;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelId;
import io.netty.channel.ServerChannel;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

public class DefaultChannelGroup extends AbstractSet<Channel> implements ChannelGroup {
   private static final AtomicInteger nextId = new AtomicInteger();
   private volatile boolean closed;
   private final EventExecutor executor;
   private final String name;
   private final ConcurrentMap<ChannelId, Channel> nonServerChannels;
   private final ChannelFutureListener remover;
   private final ConcurrentMap<ChannelId, Channel> serverChannels;
   private final boolean stayClosed;
   private final VoidChannelGroupFuture voidFuture;

   public DefaultChannelGroup(EventExecutor var1) {
      this(var1, false);
   }

   public DefaultChannelGroup(EventExecutor var1, boolean var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("group-0x");
      var3.append(Integer.toHexString(nextId.incrementAndGet()));
      this(var3.toString(), var1, var2);
   }

   public DefaultChannelGroup(String var1, EventExecutor var2) {
      this(var1, var2, false);
   }

   public DefaultChannelGroup(String var1, EventExecutor var2, boolean var3) {
      this.serverChannels = PlatformDependent.newConcurrentHashMap();
      this.nonServerChannels = PlatformDependent.newConcurrentHashMap();
      this.remover = new ChannelFutureListener(this) {
         final DefaultChannelGroup this$0;

         {
            this.this$0 = var1;
         }

         public void operationComplete(ChannelFuture var1) throws Exception {
            this.this$0.remove(var1.channel());
         }
      };
      this.voidFuture = new VoidChannelGroupFuture(this);
      Objects.requireNonNull(var1, "name");
      this.name = var1;
      this.executor = var2;
      this.stayClosed = var3;
   }

   private static Object safeDuplicate(Object var0) {
      if (var0 instanceof ByteBuf) {
         return ((ByteBuf)var0).retainedDuplicate();
      } else {
         return var0 instanceof ByteBufHolder ? ((ByteBufHolder)var0).retainedDuplicate() : ReferenceCountUtil.retain(var0);
      }
   }

   public boolean add(Channel var1) {
      ConcurrentMap var3;
      if (var1 instanceof ServerChannel) {
         var3 = this.serverChannels;
      } else {
         var3 = this.nonServerChannels;
      }

      boolean var2;
      if (var3.putIfAbsent(var1.id(), var1) == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var1.closeFuture().addListener(this.remover);
      }

      if (this.stayClosed && this.closed) {
         var1.close();
      }

      return var2;
   }

   public void clear() {
      this.nonServerChannels.clear();
      this.serverChannels.clear();
   }

   public ChannelGroupFuture close() {
      return this.close(ChannelMatchers.all());
   }

   public ChannelGroupFuture close(ChannelMatcher var1) {
      Objects.requireNonNull(var1, "matcher");
      LinkedHashMap var2 = new LinkedHashMap(this.size());
      if (this.stayClosed) {
         this.closed = true;
      }

      Iterator var4 = this.serverChannels.values().iterator();

      while(var4.hasNext()) {
         Channel var3 = (Channel)var4.next();
         if (var1.matches(var3)) {
            var2.put(var3, var3.close());
         }
      }

      Iterator var5 = this.nonServerChannels.values().iterator();

      while(var5.hasNext()) {
         Channel var6 = (Channel)var5.next();
         if (var1.matches(var6)) {
            var2.put(var6, var6.close());
         }
      }

      return new DefaultChannelGroupFuture(this, var2, this.executor);
   }

   public int compareTo(ChannelGroup var1) {
      int var2 = this.name().compareTo(var1.name());
      return var2 != 0 ? var2 : System.identityHashCode(this) - System.identityHashCode(var1);
   }

   public boolean contains(Object var1) {
      if (var1 instanceof ServerChannel) {
         return this.serverChannels.containsValue(var1);
      } else {
         return var1 instanceof Channel ? this.nonServerChannels.containsValue(var1) : false;
      }
   }

   public ChannelGroupFuture deregister() {
      return this.deregister(ChannelMatchers.all());
   }

   public ChannelGroupFuture deregister(ChannelMatcher var1) {
      Objects.requireNonNull(var1, "matcher");
      LinkedHashMap var2 = new LinkedHashMap(this.size());
      Iterator var4 = this.serverChannels.values().iterator();

      while(var4.hasNext()) {
         Channel var3 = (Channel)var4.next();
         if (var1.matches(var3)) {
            var2.put(var3, var3.deregister());
         }
      }

      Iterator var5 = this.nonServerChannels.values().iterator();

      while(var5.hasNext()) {
         Channel var6 = (Channel)var5.next();
         if (var1.matches(var6)) {
            var2.put(var6, var6.deregister());
         }
      }

      return new DefaultChannelGroupFuture(this, var2, this.executor);
   }

   public ChannelGroupFuture disconnect() {
      return this.disconnect(ChannelMatchers.all());
   }

   public ChannelGroupFuture disconnect(ChannelMatcher var1) {
      Objects.requireNonNull(var1, "matcher");
      LinkedHashMap var2 = new LinkedHashMap(this.size());
      Iterator var4 = this.serverChannels.values().iterator();

      while(var4.hasNext()) {
         Channel var3 = (Channel)var4.next();
         if (var1.matches(var3)) {
            var2.put(var3, var3.disconnect());
         }
      }

      Iterator var5 = this.nonServerChannels.values().iterator();

      while(var5.hasNext()) {
         Channel var6 = (Channel)var5.next();
         if (var1.matches(var6)) {
            var2.put(var6, var6.disconnect());
         }
      }

      return new DefaultChannelGroupFuture(this, var2, this.executor);
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (this == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public Channel find(ChannelId var1) {
      Channel var2 = (Channel)this.nonServerChannels.get(var1);
      return var2 != null ? var2 : (Channel)this.serverChannels.get(var1);
   }

   public ChannelGroup flush() {
      return this.flush(ChannelMatchers.all());
   }

   public ChannelGroup flush(ChannelMatcher var1) {
      Iterator var3 = this.nonServerChannels.values().iterator();

      while(var3.hasNext()) {
         Channel var2 = (Channel)var3.next();
         if (var1.matches(var2)) {
            var2.flush();
         }
      }

      return this;
   }

   public ChannelGroupFuture flushAndWrite(Object var1) {
      return this.writeAndFlush(var1);
   }

   public ChannelGroupFuture flushAndWrite(Object var1, ChannelMatcher var2) {
      return this.writeAndFlush(var1, var2);
   }

   public int hashCode() {
      return System.identityHashCode(this);
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.nonServerChannels.isEmpty() && this.serverChannels.isEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Iterator<Channel> iterator() {
      return new CombinedIterator(this.serverChannels.values().iterator(), this.nonServerChannels.values().iterator());
   }

   public String name() {
      return this.name;
   }

   public ChannelGroupFuture newCloseFuture() {
      return this.newCloseFuture(ChannelMatchers.all());
   }

   public ChannelGroupFuture newCloseFuture(ChannelMatcher var1) {
      LinkedHashMap var2 = new LinkedHashMap(this.size());
      Iterator var3 = this.serverChannels.values().iterator();

      Channel var4;
      while(var3.hasNext()) {
         var4 = (Channel)var3.next();
         if (var1.matches(var4)) {
            var2.put(var4, var4.closeFuture());
         }
      }

      var3 = this.nonServerChannels.values().iterator();

      while(var3.hasNext()) {
         var4 = (Channel)var3.next();
         if (var1.matches(var4)) {
            var2.put(var4, var4.closeFuture());
         }
      }

      return new DefaultChannelGroupFuture(this, var2, this.executor);
   }

   public boolean remove(Object var1) {
      Channel var2;
      if (var1 instanceof ChannelId) {
         Channel var3 = (Channel)this.nonServerChannels.remove(var1);
         var2 = var3;
         if (var3 == null) {
            var2 = (Channel)this.serverChannels.remove(var1);
         }
      } else if (var1 instanceof Channel) {
         Channel var4 = (Channel)var1;
         if (var4 instanceof ServerChannel) {
            var2 = (Channel)this.serverChannels.remove(var4.id());
         } else {
            var2 = (Channel)this.nonServerChannels.remove(var4.id());
         }
      } else {
         var2 = null;
      }

      if (var2 == null) {
         return false;
      } else {
         var2.closeFuture().removeListener(this.remover);
         return true;
      }
   }

   public int size() {
      return this.nonServerChannels.size() + this.serverChannels.size();
   }

   public Object[] toArray() {
      ArrayList var1 = new ArrayList(this.size());
      var1.addAll(this.serverChannels.values());
      var1.addAll(this.nonServerChannels.values());
      return var1.toArray();
   }

   public <T> T[] toArray(T[] var1) {
      ArrayList var2 = new ArrayList(this.size());
      var2.addAll(this.serverChannels.values());
      var2.addAll(this.nonServerChannels.values());
      return var2.toArray(var1);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("(name: ");
      var1.append(this.name());
      var1.append(", size: ");
      var1.append(this.size());
      var1.append(')');
      return var1.toString();
   }

   public ChannelGroupFuture write(Object var1) {
      return this.write(var1, ChannelMatchers.all());
   }

   public ChannelGroupFuture write(Object var1, ChannelMatcher var2) {
      return this.write(var1, var2, false);
   }

   public ChannelGroupFuture write(Object var1, ChannelMatcher var2, boolean var3) {
      Objects.requireNonNull(var1, "message");
      Objects.requireNonNull(var2, "matcher");
      Object var7;
      if (var3) {
         Iterator var5 = this.nonServerChannels.values().iterator();

         while(var5.hasNext()) {
            Channel var4 = (Channel)var5.next();
            if (var2.matches(var4)) {
               var4.write(safeDuplicate(var1), var4.voidPromise());
            }
         }

         var7 = this.voidFuture;
      } else {
         LinkedHashMap var6 = new LinkedHashMap(this.size());
         Iterator var8 = this.nonServerChannels.values().iterator();

         while(var8.hasNext()) {
            Channel var9 = (Channel)var8.next();
            if (var2.matches(var9)) {
               var6.put(var9, var9.write(safeDuplicate(var1)));
            }
         }

         var7 = new DefaultChannelGroupFuture(this, var6, this.executor);
      }

      ReferenceCountUtil.release(var1);
      return (ChannelGroupFuture)var7;
   }

   public ChannelGroupFuture writeAndFlush(Object var1) {
      return this.writeAndFlush(var1, ChannelMatchers.all());
   }

   public ChannelGroupFuture writeAndFlush(Object var1, ChannelMatcher var2) {
      return this.writeAndFlush(var1, var2, false);
   }

   public ChannelGroupFuture writeAndFlush(Object var1, ChannelMatcher var2, boolean var3) {
      Objects.requireNonNull(var1, "message");
      Iterator var4;
      Channel var5;
      Object var7;
      if (var3) {
         var4 = this.nonServerChannels.values().iterator();

         while(var4.hasNext()) {
            var5 = (Channel)var4.next();
            if (var2.matches(var5)) {
               var5.writeAndFlush(safeDuplicate(var1), var5.voidPromise());
            }
         }

         var7 = this.voidFuture;
      } else {
         LinkedHashMap var6 = new LinkedHashMap(this.size());
         var4 = this.nonServerChannels.values().iterator();

         while(var4.hasNext()) {
            var5 = (Channel)var4.next();
            if (var2.matches(var5)) {
               var6.put(var5, var5.writeAndFlush(safeDuplicate(var1)));
            }
         }

         var7 = new DefaultChannelGroupFuture(this, var6, this.executor);
      }

      ReferenceCountUtil.release(var1);
      return (ChannelGroupFuture)var7;
   }
}
