package io.netty.handler.codec.marshalling;

import io.netty.channel.ChannelHandlerContext;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import org.jboss.marshalling.MarshallerFactory;
import org.jboss.marshalling.MarshallingConfiguration;
import org.jboss.marshalling.Unmarshaller;

public class ContextBoundUnmarshallerProvider extends DefaultUnmarshallerProvider {
   private static final AttributeKey<Unmarshaller> UNMARSHALLER = AttributeKey.valueOf(ContextBoundUnmarshallerProvider.class, "UNMARSHALLER");

   public ContextBoundUnmarshallerProvider(MarshallerFactory var1, MarshallingConfiguration var2) {
      super(var1, var2);
   }

   public Unmarshaller getUnmarshaller(ChannelHandlerContext var1) throws Exception {
      Attribute var4 = var1.channel().attr(UNMARSHALLER);
      Unmarshaller var3 = (Unmarshaller)var4.get();
      Unmarshaller var2 = var3;
      if (var3 == null) {
         var2 = super.getUnmarshaller(var1);
         var4.set(var2);
      }

      return var2;
   }
}
