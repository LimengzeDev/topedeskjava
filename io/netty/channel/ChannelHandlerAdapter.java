package io.netty.channel;

import io.netty.util.internal.InternalThreadLocalMap;
import java.util.Map;

public abstract class ChannelHandlerAdapter implements ChannelHandler {
   boolean added;

   protected void ensureNotSharable() {
      if (this.isSharable()) {
         StringBuilder var1 = new StringBuilder();
         var1.append("ChannelHandler ");
         var1.append(this.getClass().getName());
         var1.append(" is not allowed to be shared");
         throw new IllegalStateException(var1.toString());
      }
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
      var1.fireExceptionCaught(var2);
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
   }

   public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
   }

   public boolean isSharable() {
      Class var3 = this.getClass();
      Map var4 = InternalThreadLocalMap.get().handlerSharableCache();
      Boolean var2 = (Boolean)var4.get(var3);
      Boolean var1 = var2;
      if (var2 == null) {
         var1 = var3.isAnnotationPresent(ChannelHandler.Sharable.class);
         var4.put(var3, var1);
      }

      return var1;
   }
}
