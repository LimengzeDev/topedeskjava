package io.netty.handler.codec.http.websocketx.extensions.compression;

import io.netty.handler.codec.http.websocketx.BinaryWebSocketFrame;
import io.netty.handler.codec.http.websocketx.ContinuationWebSocketFrame;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.handler.codec.http.websocketx.WebSocketFrame;

class PerFrameDeflateEncoder extends DeflateEncoder {
   public PerFrameDeflateEncoder(int var1, int var2, boolean var3) {
      super(var1, var2, var3);
   }

   public boolean acceptOutboundMessage(Object var1) throws Exception {
      boolean var2;
      if (var1 instanceof TextWebSocketFrame || var1 instanceof BinaryWebSocketFrame || var1 instanceof ContinuationWebSocketFrame) {
         WebSocketFrame var3 = (WebSocketFrame)var1;
         if (var3.content().readableBytes() > 0 && (var3.rsv() & 4) == 0) {
            var2 = true;
            return var2;
         }
      }

      var2 = false;
      return var2;
   }

   protected boolean removeFrameTail(WebSocketFrame var1) {
      return true;
   }

   protected int rsv(WebSocketFrame var1) {
      return var1.rsv() | 4;
   }
}
