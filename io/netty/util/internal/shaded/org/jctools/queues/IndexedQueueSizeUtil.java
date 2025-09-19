package io.netty.util.internal.shaded.org.jctools.queues;

public final class IndexedQueueSizeUtil {
   public static boolean isEmpty(IndexedQueue var0) {
      boolean var1;
      if (var0.lvConsumerIndex() == var0.lvProducerIndex()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static int size(IndexedQueue var0) {
      long var1 = var0.lvConsumerIndex();

      while(true) {
         long var5 = var0.lvProducerIndex();
         long var3 = var0.lvConsumerIndex();
         if (var1 == var3) {
            var1 = var5 - var3;
            return var1 > 2147483647L ? Integer.MAX_VALUE : (int)var1;
         }

         var1 = var3;
      }
   }

   public interface IndexedQueue {
      long lvConsumerIndex();

      long lvProducerIndex();
   }
}
