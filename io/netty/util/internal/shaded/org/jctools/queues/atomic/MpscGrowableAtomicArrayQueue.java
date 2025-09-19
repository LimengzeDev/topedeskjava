package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import io.netty.util.internal.shaded.org.jctools.util.RangeUtil;
import java.util.concurrent.atomic.AtomicReferenceArray;

public class MpscGrowableAtomicArrayQueue<E> extends MpscChunkedAtomicArrayQueue<E> {
   public MpscGrowableAtomicArrayQueue(int var1) {
      super(Math.max(2, Pow2.roundToPowerOfTwo(var1 / 8)), var1);
   }

   public MpscGrowableAtomicArrayQueue(int var1, int var2) {
      super(var1, var2);
   }

   protected long getCurrentBufferCapacity(long var1) {
      long var3 = var1;
      if (2L + var1 == this.maxQueueCapacity) {
         var3 = this.maxQueueCapacity;
      }

      return var3;
   }

   protected int getNextBufferSize(AtomicReferenceArray<E> var1) {
      long var2 = this.maxQueueCapacity / 2L;
      RangeUtil.checkLessThanOrEqual(LinkedAtomicArrayQueueUtil.length(var1), var2, "buffer.length");
      return (LinkedAtomicArrayQueueUtil.length(var1) - 1) * 2 + 1;
   }
}
