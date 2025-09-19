package io.netty.buffer;

import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakTracker;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;

public abstract class AbstractByteBufAllocator implements ByteBufAllocator {
   static final int CALCULATE_THRESHOLD = 4194304;
   static final int DEFAULT_INITIAL_CAPACITY = 256;
   static final int DEFAULT_MAX_CAPACITY = Integer.MAX_VALUE;
   static final int DEFAULT_MAX_COMPONENTS = 16;
   private final boolean directByDefault;
   private final ByteBuf emptyBuf;

   static {
      ResourceLeakDetector.addExclusions(AbstractByteBufAllocator.class, "toLeakAwareBuffer");
   }

   protected AbstractByteBufAllocator() {
      this(false);
   }

   protected AbstractByteBufAllocator(boolean var1) {
      if (var1 && PlatformDependent.hasUnsafe()) {
         var1 = true;
      } else {
         var1 = false;
      }

      this.directByDefault = var1;
      this.emptyBuf = new EmptyByteBuf(this);
   }

   protected static ByteBuf toLeakAwareBuffer(ByteBuf var0) {
      int var1 = null.$SwitchMap$io$netty$util$ResourceLeakDetector$Level[ResourceLeakDetector.getLevel().ordinal()];
      Object var2;
      ResourceLeakTracker var3;
      Object var4;
      if (var1 != 1) {
         if (var1 != 2 && var1 != 3) {
            var2 = var0;
            return (ByteBuf)var2;
         }

         var3 = AbstractByteBuf.leakDetector.track(var0);
         var2 = var0;
         if (var3 == null) {
            return (ByteBuf)var2;
         }

         var4 = new AdvancedLeakAwareByteBuf(var0, var3);
      } else {
         var3 = AbstractByteBuf.leakDetector.track(var0);
         var2 = var0;
         if (var3 == null) {
            return (ByteBuf)var2;
         }

         var4 = new SimpleLeakAwareByteBuf(var0, var3);
      }

      var2 = var4;
      return (ByteBuf)var2;
   }

   protected static CompositeByteBuf toLeakAwareBuffer(CompositeByteBuf var0) {
      int var1 = null.$SwitchMap$io$netty$util$ResourceLeakDetector$Level[ResourceLeakDetector.getLevel().ordinal()];
      Object var2;
      ResourceLeakTracker var3;
      Object var4;
      if (var1 != 1) {
         if (var1 != 2 && var1 != 3) {
            var2 = var0;
            return (CompositeByteBuf)var2;
         }

         var3 = AbstractByteBuf.leakDetector.track(var0);
         var2 = var0;
         if (var3 == null) {
            return (CompositeByteBuf)var2;
         }

         var4 = new AdvancedLeakAwareCompositeByteBuf(var0, var3);
      } else {
         var3 = AbstractByteBuf.leakDetector.track(var0);
         var2 = var0;
         if (var3 == null) {
            return (CompositeByteBuf)var2;
         }

         var4 = new SimpleLeakAwareCompositeByteBuf(var0, var3);
      }

      var2 = var4;
      return (CompositeByteBuf)var2;
   }

   private static void validate(int var0, int var1) {
      if (var0 >= 0) {
         if (var0 > var1) {
            throw new IllegalArgumentException(String.format("initialCapacity: %d (expected: not greater than maxCapacity(%d)", var0, var1));
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("initialCapacity: ");
         var2.append(var0);
         var2.append(" (expected: 0+)");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public ByteBuf buffer() {
      return this.directByDefault ? this.directBuffer() : this.heapBuffer();
   }

   public ByteBuf buffer(int var1) {
      return this.directByDefault ? this.directBuffer(var1) : this.heapBuffer(var1);
   }

   public ByteBuf buffer(int var1, int var2) {
      return this.directByDefault ? this.directBuffer(var1, var2) : this.heapBuffer(var1, var2);
   }

   public int calculateNewCapacity(int var1, int var2) {
      if (var1 < 0) {
         StringBuilder var4 = new StringBuilder();
         var4.append("minNewCapacity: ");
         var4.append(var1);
         var4.append(" (expected: 0+)");
         throw new IllegalArgumentException(var4.toString());
      } else if (var1 > var2) {
         throw new IllegalArgumentException(String.format("minNewCapacity: %d (expected: not greater than maxCapacity(%d)", var1, var2));
      } else if (var1 == 4194304) {
         return 4194304;
      } else if (var1 > 4194304) {
         var1 = var1 / 4194304 * 4194304;
         if (var1 <= var2 - 4194304) {
            var2 = var1 + 4194304;
         }

         return var2;
      } else {
         int var3;
         for(var3 = 64; var3 < var1; var3 <<= 1) {
         }

         return Math.min(var3, var2);
      }
   }

   public CompositeByteBuf compositeBuffer() {
      return this.directByDefault ? this.compositeDirectBuffer() : this.compositeHeapBuffer();
   }

   public CompositeByteBuf compositeBuffer(int var1) {
      return this.directByDefault ? this.compositeDirectBuffer(var1) : this.compositeHeapBuffer(var1);
   }

   public CompositeByteBuf compositeDirectBuffer() {
      return this.compositeDirectBuffer(16);
   }

   public CompositeByteBuf compositeDirectBuffer(int var1) {
      return toLeakAwareBuffer(new CompositeByteBuf(this, true, var1));
   }

   public CompositeByteBuf compositeHeapBuffer() {
      return this.compositeHeapBuffer(16);
   }

   public CompositeByteBuf compositeHeapBuffer(int var1) {
      return toLeakAwareBuffer(new CompositeByteBuf(this, false, var1));
   }

   public ByteBuf directBuffer() {
      return this.directBuffer(256, Integer.MAX_VALUE);
   }

   public ByteBuf directBuffer(int var1) {
      return this.directBuffer(var1, Integer.MAX_VALUE);
   }

   public ByteBuf directBuffer(int var1, int var2) {
      if (var1 == 0 && var2 == 0) {
         return this.emptyBuf;
      } else {
         validate(var1, var2);
         return this.newDirectBuffer(var1, var2);
      }
   }

   public ByteBuf heapBuffer() {
      return this.heapBuffer(256, Integer.MAX_VALUE);
   }

   public ByteBuf heapBuffer(int var1) {
      return this.heapBuffer(var1, Integer.MAX_VALUE);
   }

   public ByteBuf heapBuffer(int var1, int var2) {
      if (var1 == 0 && var2 == 0) {
         return this.emptyBuf;
      } else {
         validate(var1, var2);
         return this.newHeapBuffer(var1, var2);
      }
   }

   public ByteBuf ioBuffer() {
      return PlatformDependent.hasUnsafe() ? this.directBuffer(256) : this.heapBuffer(256);
   }

   public ByteBuf ioBuffer(int var1) {
      return PlatformDependent.hasUnsafe() ? this.directBuffer(var1) : this.heapBuffer(var1);
   }

   public ByteBuf ioBuffer(int var1, int var2) {
      return PlatformDependent.hasUnsafe() ? this.directBuffer(var1, var2) : this.heapBuffer(var1, var2);
   }

   protected abstract ByteBuf newDirectBuffer(int var1, int var2);

   protected abstract ByteBuf newHeapBuffer(int var1, int var2);

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("(directByDefault: ");
      var1.append(this.directByDefault);
      var1.append(')');
      return var1.toString();
   }
}
