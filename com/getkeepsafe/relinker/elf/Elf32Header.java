package com.getkeepsafe.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class Elf32Header extends Elf.Header {
   private final ElfParser parser;

   public Elf32Header(boolean var1, ElfParser var2) throws IOException {
      this.bigEndian = var1;
      this.parser = var2;
      ByteBuffer var4 = ByteBuffer.allocate(4);
      ByteOrder var3;
      if (var1) {
         var3 = ByteOrder.BIG_ENDIAN;
      } else {
         var3 = ByteOrder.LITTLE_ENDIAN;
      }

      var4.order(var3);
      this.type = var2.readHalf(var4, 16L);
      this.phoff = var2.readWord(var4, 28L);
      this.shoff = var2.readWord(var4, 32L);
      this.phentsize = var2.readHalf(var4, 42L);
      this.phnum = var2.readHalf(var4, 44L);
      this.shentsize = var2.readHalf(var4, 46L);
      this.shnum = var2.readHalf(var4, 48L);
      this.shstrndx = var2.readHalf(var4, 50L);
   }

   public Elf.DynamicStructure getDynamicStructure(long var1, int var3) throws IOException {
      return new Dynamic32Structure(this.parser, this, var1, var3);
   }

   public Elf.ProgramHeader getProgramHeader(long var1) throws IOException {
      return new Program32Header(this.parser, this, var1);
   }

   public Elf.SectionHeader getSectionHeader(int var1) throws IOException {
      return new Section32Header(this.parser, this, var1);
   }
}
