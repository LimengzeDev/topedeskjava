package io.netty.channel;

import io.netty.util.IntSupplier;

final class DefaultSelectStrategy implements SelectStrategy {
   static final SelectStrategy INSTANCE = new DefaultSelectStrategy();

   private DefaultSelectStrategy() {
   }

   public int calculateStrategy(IntSupplier var1, boolean var2) throws Exception {
      int var3;
      if (var2) {
         var3 = var1.get();
      } else {
         var3 = -1;
      }

      return var3;
   }
}
