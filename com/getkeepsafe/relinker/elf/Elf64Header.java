package com.getkeepsafe.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class Elf64Header extends Elf.Header {
   private final ElfParser parser;

   public Elf64Header(boolean var1, ElfParser var2) throws IOException {
      this.bigEndian = var1;
      this.parser = var2;
      ByteBuffer var4 = ByteBuffer.allocate(8);
      ByteOrder var3;
      if (var1) {
         var3 = ByteOrder.BIG_ENDIAN;
      } else {
         var3 = ByteOrder.LITTLE_ENDIAN;
      }

      var4.order(var3);
      this.type = var2.readHalf(var4, 16L);
      this.phoff = var2.readLong(var4, 32L);
      this.shoff = var2.readLong(var4, 40L);
      this.phentsize = var2.readHalf(var4, 54L);
      this.phnum = var2.readHalf(var4, 56L);
      this.shentsize = var2.readHalf(var4, 58L);
      this.shnum = var2.readHalf(var4, 60L);
      this.shstrndx = var2.readHalf(var4, 62L);
   }

   public Elf.DynamicStructure getDynamicStructure(long var1, int var3) throws IOException {
      return new Dynamic64Structure(this.parser, this, var1, var3);
   }

   public Elf.ProgramHeader getProgramHeader(long var1) throws IOException {
      return new Program64Header(this.parser, this, var1);
   }

   public Elf.SectionHeader getSectionHeader(int var1) throws IOException {
      return new Section64Header(this.parser, this, var1);
   }
}
