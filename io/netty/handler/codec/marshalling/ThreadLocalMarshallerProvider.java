package io.netty.handler.codec.marshalling;

import io.netty.channel.ChannelHandlerContext;
import io.netty.util.concurrent.FastThreadLocal;
import org.jboss.marshalling.Marshaller;
import org.jboss.marshalling.MarshallerFactory;
import org.jboss.marshalling.MarshallingConfiguration;

public class ThreadLocalMarshallerProvider implements MarshallerProvider {
   private final MarshallingConfiguration config;
   private final MarshallerFactory factory;
   private final FastThreadLocal<Marshaller> marshallers = new FastThreadLocal();

   public ThreadLocalMarshallerProvider(MarshallerFactory var1, MarshallingConfiguration var2) {
      this.factory = var1;
      this.config = var2;
   }

   public Marshaller getMarshaller(ChannelHandlerContext var1) throws Exception {
      Marshaller var2 = (Marshaller)this.marshallers.get();
      Marshaller var3 = var2;
      if (var2 == null) {
         var3 = this.factory.createMarshaller(this.config);
         this.marshallers.set(var3);
      }

      return var3;
   }
}
