package com.getkeepsafe.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class Program64Header extends Elf.ProgramHeader {
   public Program64Header(ElfParser var1, Elf.Header var2, long var3) throws IOException {
      ByteBuffer var6 = ByteBuffer.allocate(8);
      ByteOrder var5;
      if (var2.bigEndian) {
         var5 = ByteOrder.BIG_ENDIAN;
      } else {
         var5 = ByteOrder.LITTLE_ENDIAN;
      }

      var6.order(var5);
      var3 = var2.phoff + var3 * (long)var2.phentsize;
      this.type = var1.readWord(var6, var3);
      this.offset = var1.readLong(var6, 8L + var3);
      this.vaddr = var1.readLong(var6, 16L + var3);
      this.memsz = var1.readLong(var6, var3 + 40L);
   }
}
