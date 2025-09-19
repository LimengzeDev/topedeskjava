package com.getkeepsafe.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class Dynamic64Structure extends Elf.DynamicStructure {
   public Dynamic64Structure(ElfParser var1, Elf.Header var2, long var3, int var5) throws IOException {
      ByteBuffer var6 = ByteBuffer.allocate(8);
      ByteOrder var7;
      if (var2.bigEndian) {
         var7 = ByteOrder.BIG_ENDIAN;
      } else {
         var7 = ByteOrder.LITTLE_ENDIAN;
      }

      var6.order(var7);
      var3 += (long)(var5 * 16);
      this.tag = var1.readLong(var6, var3);
      this.val = var1.readLong(var6, var3 + 8L);
   }
}
