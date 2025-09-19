package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.IOException;
import java.io.InputStream;

public class CountingInputStream extends InputStream {
   private int counter;
   private InputStream in;

   public CountingInputStream(InputStream var1) {
      this.in = var1;
      this.counter = 0;
   }

   public int getCounter() {
      return this.counter;
   }

   public int read() throws IOException {
      int var1 = this.in.read();
      if (var1 != -1) {
         ++this.counter;
      }

      return var1;
   }

   public void resetCounter() {
      this.counter = 0;
   }
}
