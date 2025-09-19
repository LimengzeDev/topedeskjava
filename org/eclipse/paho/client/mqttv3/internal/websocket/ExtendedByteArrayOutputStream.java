package org.eclipse.paho.client.mqttv3.internal.websocket;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

class ExtendedByteArrayOutputStream extends ByteArrayOutputStream {
   final WebSocketNetworkModule webSocketNetworkModule;
   final WebSocketSecureNetworkModule webSocketSecureNetworkModule;

   ExtendedByteArrayOutputStream(WebSocketNetworkModule var1) {
      this.webSocketNetworkModule = var1;
      this.webSocketSecureNetworkModule = null;
   }

   ExtendedByteArrayOutputStream(WebSocketSecureNetworkModule var1) {
      this.webSocketNetworkModule = null;
      this.webSocketSecureNetworkModule = var1;
   }

   public void flush() throws IOException {
      // $FF: Couldn't be decompiled
   }

   OutputStream getSocketOutputStream() throws IOException {
      WebSocketNetworkModule var1 = this.webSocketNetworkModule;
      if (var1 != null) {
         return var1.getSocketOutputStream();
      } else {
         WebSocketSecureNetworkModule var2 = this.webSocketSecureNetworkModule;
         return var2 != null ? var2.getSocketOutputStream() : null;
      }
   }
}
