package io.netty.handler.codec.http.websocketx.extensions;

public interface WebSocketClientExtensionHandshaker {
   WebSocketClientExtension handshakeExtension(WebSocketExtensionData var1);

   WebSocketExtensionData newRequestData();
}
