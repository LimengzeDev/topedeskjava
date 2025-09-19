package com.googlecode.mp4parser.authoring.tracks.h265;

import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import java.io.IOException;
import java.io.PrintStream;

public class SEIMessage {
   public SEIMessage(BitReaderBuffer var1) throws IOException {
      int var2;
      for(var2 = 0; (long)var1.readBits(8) == 255L; var2 += 255) {
      }

      int var3 = var1.readBits(8);

      while((long)var1.readBits(8) == 255L) {
      }

      var1.readBits(8);
      PrintStream var5 = System.err;
      StringBuilder var4 = new StringBuilder("payloadType ");
      var4.append(var3 + var2);
      var5.println(var4.toString());
   }
}
