package com.getkeepsafe.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class Dynamic32Structure extends Elf.DynamicStructure {
   public Dynamic32Structure(ElfParser var1, Elf.Header var2, long var3, int var5) throws IOException {
      ByteBuffer var6 = ByteBuffer.allocate(4);
      ByteOrder var7;
      if (var2.bigEndian) {
         var7 = ByteOrder.BIG_ENDIAN;
      } else {
         var7 = ByteOrder.LITTLE_ENDIAN;
      }

      var6.order(var7);
      var3 += (long)(var5 * 8);
      this.tag = var1.readWord(var6, var3);
      this.val = var1.readWord(var6, var3 + 4L);
   }
}
