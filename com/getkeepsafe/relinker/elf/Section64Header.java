package com.getkeepsafe.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class Section64Header extends Elf.SectionHeader {
   public Section64Header(ElfParser var1, Elf.Header var2, int var3) throws IOException {
      ByteBuffer var5 = ByteBuffer.allocate(8);
      ByteOrder var4;
      if (var2.bigEndian) {
         var4 = ByteOrder.BIG_ENDIAN;
      } else {
         var4 = ByteOrder.LITTLE_ENDIAN;
      }

      var5.order(var4);
      this.info = var1.readWord(var5, var2.shoff + (long)(var3 * var2.shentsize) + 44L);
   }
}
