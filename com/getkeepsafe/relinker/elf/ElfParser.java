package com.getkeepsafe.relinker.elf;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ElfParser implements Closeable, Elf {
   private final int MAGIC = 1179403647;
   private final FileChannel channel;

   public ElfParser(File var1) throws FileNotFoundException {
      if (var1 != null && var1.exists()) {
         this.channel = (new FileInputStream(var1)).getChannel();
      } else {
         throw new IllegalArgumentException("File is null or does not exist");
      }
   }

   private long offsetFromVma(Elf.Header var1, long var2, long var4) throws IOException {
      for(long var6 = 0L; var6 < var2; ++var6) {
         Elf.ProgramHeader var8 = var1.getProgramHeader(var6);
         if (var8.type == 1L && var8.vaddr <= var4 && var4 <= var8.vaddr + var8.memsz) {
            return var4 - var8.vaddr + var8.offset;
         }
      }

      throw new IllegalStateException("Could not map vma to file offset!");
   }

   public void close() throws IOException {
      this.channel.close();
   }

   public Elf.Header parseHeader() throws IOException {
      this.channel.position(0L);
      ByteBuffer var3 = ByteBuffer.allocate(8);
      var3.order(ByteOrder.LITTLE_ENDIAN);
      if (this.readWord(var3, 0L) == 1179403647L) {
         short var1 = this.readByte(var3, 4L);
         boolean var2;
         if (this.readByte(var3, 5L) == 2) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var1 == 1) {
            return new Elf32Header(var2, this);
         } else if (var1 == 2) {
            return new Elf64Header(var2, this);
         } else {
            throw new IllegalStateException("Invalid class type!");
         }
      } else {
         throw new IllegalArgumentException("Invalid ELF Magic!");
      }
   }

   public List<String> parseNeededDependencies() throws IOException {
      this.channel.position(0L);
      ArrayList var9 = new ArrayList();
      Elf.Header var11 = this.parseHeader();
      ByteBuffer var10 = ByteBuffer.allocate(8);
      ByteOrder var8;
      if (var11.bigEndian) {
         var8 = ByteOrder.BIG_ENDIAN;
      } else {
         var8 = ByteOrder.LITTLE_ENDIAN;
      }

      var10.order(var8);
      long var2 = (long)var11.phnum;
      int var1 = 0;
      long var4 = var2;
      if (var2 == 65535L) {
         var4 = var11.getSectionHeader(0).info;
      }

      var2 = 0L;

      while(true) {
         if (var2 >= var4) {
            var2 = 0L;
            break;
         }

         Elf.ProgramHeader var13 = var11.getProgramHeader(var2);
         if (var13.type == 2L) {
            var2 = var13.offset;
            break;
         }

         ++var2;
      }

      if (var2 == 0L) {
         return Collections.unmodifiableList(var9);
      } else {
         ArrayList var14 = new ArrayList();
         long var6 = 0L;

         Elf.DynamicStructure var12;
         do {
            var12 = var11.getDynamicStructure(var2, var1);
            if (var12.tag == 1L) {
               var14.add(var12.val);
            } else if (var12.tag == 5L) {
               var6 = var12.val;
            }

            ++var1;
         } while(var12.tag != 0L);

         if (var6 == 0L) {
            throw new IllegalStateException("String table offset not found!");
         } else {
            var2 = this.offsetFromVma(var11, var4, var6);
            Iterator var15 = var14.iterator();

            while(var15.hasNext()) {
               var9.add(this.readString(var10, (Long)var15.next() + var2));
            }

            return var9;
         }
      }
   }

   protected void read(ByteBuffer var1, long var2, int var4) throws IOException {
      var1.position(0);
      var1.limit(var4);

      int var5;
      for(long var6 = 0L; var6 < (long)var4; var6 += (long)var5) {
         var5 = this.channel.read(var1, var2 + var6);
         if (var5 == -1) {
            throw new EOFException();
         }
      }

      var1.position(0);
   }

   protected short readByte(ByteBuffer var1, long var2) throws IOException {
      this.read(var1, var2, 1);
      return (short)(var1.get() & 255);
   }

   protected int readHalf(ByteBuffer var1, long var2) throws IOException {
      this.read(var1, var2, 2);
      return var1.getShort() & '\uffff';
   }

   protected long readLong(ByteBuffer var1, long var2) throws IOException {
      this.read(var1, var2, 8);
      return var1.getLong();
   }

   protected String readString(ByteBuffer var1, long var2) throws IOException {
      StringBuilder var5 = new StringBuilder();

      while(true) {
         short var4 = this.readByte(var1, var2);
         if (var4 == 0) {
            return var5.toString();
         }

         var5.append((char)var4);
         ++var2;
      }
   }

   protected long readWord(ByteBuffer var1, long var2) throws IOException {
      this.read(var1, var2, 4);
      return (long)var1.getInt() & 4294967295L;
   }
}
