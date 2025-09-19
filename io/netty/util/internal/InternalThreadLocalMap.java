package io.netty.util.internal;

import io.netty.util.concurrent.FastThreadLocalThread;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.WeakHashMap;

public final class InternalThreadLocalMap extends UnpaddedInternalThreadLocalMap {
   private static final int DEFAULT_ARRAY_LIST_INITIAL_CAPACITY = 8;
   private static final int STRING_BUILDER_INITIAL_SIZE;
   private static final int STRING_BUILDER_MAX_SIZE;
   public static final Object UNSET;
   private static final InternalLogger logger;
   public long rp1;
   public long rp2;
   public long rp3;
   public long rp4;
   public long rp5;
   public long rp6;
   public long rp7;
   public long rp8;
   public long rp9;

   static {
      InternalLogger var1 = InternalLoggerFactory.getInstance(InternalThreadLocalMap.class);
      logger = var1;
      UNSET = new Object();
      int var0 = SystemPropertyUtil.getInt("io.netty.threadLocalMap.stringBuilder.initialSize", 1024);
      STRING_BUILDER_INITIAL_SIZE = var0;
      var1.debug("-Dio.netty.threadLocalMap.stringBuilder.initialSize: {}", (Object)var0);
      var0 = SystemPropertyUtil.getInt("io.netty.threadLocalMap.stringBuilder.maxSize", 4096);
      STRING_BUILDER_MAX_SIZE = var0;
      var1.debug("-Dio.netty.threadLocalMap.stringBuilder.maxSize: {}", (Object)var0);
   }

   private InternalThreadLocalMap() {
      super(newIndexedVariableTable());
   }

   public static void destroy() {
      slowThreadLocalMap.remove();
   }

   private void expandIndexedVariableTableAndSet(int var1, Object var2) {
      Object[] var5 = this.indexedVariables;
      int var3 = var5.length;
      int var4 = var1 >>> 1 | var1;
      var4 |= var4 >>> 2;
      var4 |= var4 >>> 4;
      var4 |= var4 >>> 8;
      var5 = Arrays.copyOf(var5, (var4 | var4 >>> 16) + 1);
      Arrays.fill(var5, var3, var5.length, UNSET);
      var5[var1] = var2;
      this.indexedVariables = var5;
   }

   private static InternalThreadLocalMap fastGet(FastThreadLocalThread var0) {
      InternalThreadLocalMap var2 = var0.threadLocalMap();
      InternalThreadLocalMap var1 = var2;
      if (var2 == null) {
         var1 = new InternalThreadLocalMap();
         var0.setThreadLocalMap(var1);
      }

      return var1;
   }

   public static InternalThreadLocalMap get() {
      Thread var0 = Thread.currentThread();
      return var0 instanceof FastThreadLocalThread ? fastGet((FastThreadLocalThread)var0) : slowGet();
   }

   public static InternalThreadLocalMap getIfSet() {
      Thread var0 = Thread.currentThread();
      return var0 instanceof FastThreadLocalThread ? ((FastThreadLocalThread)var0).threadLocalMap() : (InternalThreadLocalMap)slowThreadLocalMap.get();
   }

   public static int lastVariableIndex() {
      return nextIndex.get() - 1;
   }

   private static Object[] newIndexedVariableTable() {
      Object[] var0 = new Object[32];
      Arrays.fill(var0, UNSET);
      return var0;
   }

   public static int nextVariableIndex() {
      int var0 = nextIndex.getAndIncrement();
      if (var0 >= 0) {
         return var0;
      } else {
         nextIndex.decrementAndGet();
         throw new IllegalStateException("too many thread-local indexed variables");
      }
   }

   public static void remove() {
      Thread var0 = Thread.currentThread();
      if (var0 instanceof FastThreadLocalThread) {
         ((FastThreadLocalThread)var0).setThreadLocalMap((InternalThreadLocalMap)null);
      } else {
         slowThreadLocalMap.remove();
      }

   }

   private static InternalThreadLocalMap slowGet() {
      ThreadLocal var2 = UnpaddedInternalThreadLocalMap.slowThreadLocalMap;
      InternalThreadLocalMap var1 = (InternalThreadLocalMap)var2.get();
      InternalThreadLocalMap var0 = var1;
      if (var1 == null) {
         var0 = new InternalThreadLocalMap();
         var2.set(var0);
      }

      return var0;
   }

   public <E> ArrayList<E> arrayList() {
      return this.arrayList(8);
   }

   public <E> ArrayList<E> arrayList(int var1) {
      ArrayList var2 = this.arrayList;
      if (var2 == null) {
         this.arrayList = new ArrayList(var1);
         return this.arrayList;
      } else {
         var2.clear();
         var2.ensureCapacity(var1);
         return var2;
      }
   }

   public Map<Charset, CharsetDecoder> charsetDecoderCache() {
      Map var2 = this.charsetDecoderCache;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new IdentityHashMap();
         this.charsetDecoderCache = (Map)var1;
      }

      return (Map)var1;
   }

   public Map<Charset, CharsetEncoder> charsetEncoderCache() {
      Map var2 = this.charsetEncoderCache;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new IdentityHashMap();
         this.charsetEncoderCache = (Map)var1;
      }

      return (Map)var1;
   }

   public IntegerHolder counterHashCode() {
      return this.counterHashCode;
   }

   public int futureListenerStackDepth() {
      return this.futureListenerStackDepth;
   }

   public Map<Class<?>, Boolean> handlerSharableCache() {
      Map var2 = this.handlerSharableCache;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new WeakHashMap(4);
         this.handlerSharableCache = (Map)var1;
      }

      return (Map)var1;
   }

   public Object indexedVariable(int var1) {
      Object[] var2 = this.indexedVariables;
      Object var3;
      if (var1 < var2.length) {
         var3 = var2[var1];
      } else {
         var3 = UNSET;
      }

      return var3;
   }

   public boolean isIndexedVariableSet(int var1) {
      Object[] var3 = this.indexedVariables;
      boolean var2;
      if (var1 < var3.length && var3[var1] != UNSET) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public int localChannelReaderStackDepth() {
      return this.localChannelReaderStackDepth;
   }

   public ThreadLocalRandom random() {
      ThreadLocalRandom var2 = this.random;
      ThreadLocalRandom var1 = var2;
      if (var2 == null) {
         var1 = new ThreadLocalRandom();
         this.random = var1;
      }

      return var1;
   }

   public Object removeIndexedVariable(int var1) {
      Object[] var2 = this.indexedVariables;
      if (var1 < var2.length) {
         Object var3 = var2[var1];
         var2[var1] = UNSET;
         return var3;
      } else {
         return UNSET;
      }
   }

   public void setCounterHashCode(IntegerHolder var1) {
      this.counterHashCode = var1;
   }

   public void setFutureListenerStackDepth(int var1) {
      this.futureListenerStackDepth = var1;
   }

   public boolean setIndexedVariable(int var1, Object var2) {
      Object[] var5 = this.indexedVariables;
      int var3 = var5.length;
      boolean var4 = true;
      if (var1 < var3) {
         Object var6 = var5[var1];
         var5[var1] = var2;
         if (var6 != UNSET) {
            var4 = false;
         }

         return var4;
      } else {
         this.expandIndexedVariableTableAndSet(var1, var2);
         return true;
      }
   }

   public void setLocalChannelReaderStackDepth(int var1) {
      this.localChannelReaderStackDepth = var1;
   }

   public int size() {
      int var1 = this.futureListenerStackDepth;
      int var3 = 0;
      byte var6;
      if (var1 != 0) {
         var6 = 1;
      } else {
         var6 = 0;
      }

      int var2 = var6;
      if (this.localChannelReaderStackDepth != 0) {
         var2 = var6 + 1;
      }

      var1 = var2;
      if (this.handlerSharableCache != null) {
         var1 = var2 + 1;
      }

      var2 = var1;
      if (this.counterHashCode != null) {
         var2 = var1 + 1;
      }

      var1 = var2;
      if (this.random != null) {
         var1 = var2 + 1;
      }

      var2 = var1;
      if (this.typeParameterMatcherGetCache != null) {
         var2 = var1 + 1;
      }

      var1 = var2;
      if (this.typeParameterMatcherFindCache != null) {
         var1 = var2 + 1;
      }

      var2 = var1;
      if (this.stringBuilder != null) {
         var2 = var1 + 1;
      }

      var1 = var2;
      if (this.charsetEncoderCache != null) {
         var1 = var2 + 1;
      }

      var2 = var1;
      if (this.charsetDecoderCache != null) {
         var2 = var1 + 1;
      }

      var1 = var2;
      if (this.arrayList != null) {
         var1 = var2 + 1;
      }

      Object[] var5 = this.indexedVariables;
      int var4 = var5.length;

      for(var2 = var3; var2 < var4; var1 = var3) {
         var3 = var1;
         if (var5[var2] != UNSET) {
            var3 = var1 + 1;
         }

         ++var2;
      }

      return var1 - 1;
   }

   public StringBuilder stringBuilder() {
      StringBuilder var1 = this.stringBuilder;
      if (var1 == null) {
         var1 = new StringBuilder(STRING_BUILDER_INITIAL_SIZE);
         this.stringBuilder = var1;
         return var1;
      } else {
         if (var1.capacity() > STRING_BUILDER_MAX_SIZE) {
            var1.setLength(STRING_BUILDER_INITIAL_SIZE);
            var1.trimToSize();
         }

         var1.setLength(0);
         return var1;
      }
   }

   public Map<Class<?>, Map<String, TypeParameterMatcher>> typeParameterMatcherFindCache() {
      Map var2 = this.typeParameterMatcherFindCache;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new IdentityHashMap();
         this.typeParameterMatcherFindCache = (Map)var1;
      }

      return (Map)var1;
   }

   public Map<Class<?>, TypeParameterMatcher> typeParameterMatcherGetCache() {
      Map var2 = this.typeParameterMatcherGetCache;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new IdentityHashMap();
         this.typeParameterMatcherGetCache = (Map)var1;
      }

      return (Map)var1;
   }
}
