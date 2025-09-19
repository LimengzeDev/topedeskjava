package io.netty.channel;

import io.netty.util.IntSupplier;

public interface SelectStrategy {
   int CONTINUE = -2;
   int SELECT = -1;

   int calculateStrategy(IntSupplier var1, boolean var2) throws Exception;
}
