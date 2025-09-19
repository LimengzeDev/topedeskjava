package com.googlecode.mp4parser;

import com.googlecode.mp4parser.util.CastUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;

public class MultiFileDataSourceImpl implements DataSource {
   FileChannel[] fcs;
   int index;

   public MultiFileDataSourceImpl(File... var1) throws FileNotFoundException {
      int var2 = 0;
      this.index = 0;

      for(this.fcs = new FileChannel[var1.length]; var2 < var1.length; ++var2) {
         this.fcs[var2] = (new FileInputStream(var1[var2])).getChannel();
      }

   }

   public void close() throws IOException {
      FileChannel[] var3 = this.fcs;
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1].close();
      }

   }

   public ByteBuffer map(long var1, long var3) throws IOException {
      ByteArrayOutputStream var5 = new ByteArrayOutputStream(CastUtils.l2i(var3));
      this.transferTo(var1, var3, Channels.newChannel(var5));
      return ByteBuffer.wrap(var5.toByteArray());
   }

   public long position() throws IOException {
      long var3 = 0L;
      int var1 = 0;

      while(true) {
         int var2 = this.index;
         if (var1 >= var2) {
            return var3 + this.fcs[var2].position();
         }

         var3 += this.fcs[var1].size();
         ++var1;
      }
   }

   public void position(long var1) throws IOException {
      int var3 = 0;

      while(true) {
         FileChannel[] var4 = this.fcs;
         if (var3 >= var4.length) {
            break;
         }

         if (var1 - var4[var3].size() < 0L) {
            this.fcs[var3].position(var1);
            this.index = var3;
            break;
         }

         var1 -= this.fcs[var3].size();
         ++var3;
      }

   }

   public int read(ByteBuffer var1) throws IOException {
      int var4 = var1.remaining();
      int var3 = this.fcs[this.index].read(var1);
      int var2 = var3;
      if (var3 != var4) {
         ++this.index;
         var2 = var3 + this.read(var1);
      }

      return var2;
   }

   public long size() throws IOException {
      FileChannel[] var5 = this.fcs;
      int var2 = var5.length;
      long var3 = 0L;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3 += var5[var1].size();
      }

      return var3;
   }

   public long transferTo(long var1, long var3, WritableByteChannel var5) throws IOException {
      if (var3 == 0L) {
         return 0L;
      } else {
         FileChannel[] var13 = this.fcs;
         int var7 = var13.length;
         int var6 = 0;

         for(long var8 = 0L; var6 < var7; ++var6) {
            FileChannel var12 = var13[var6];
            long var10 = var12.size();
            if (var1 >= var8 && var1 < var8 + var10 && var1 + var3 > var8) {
               var8 = var1 - var8;
               var10 = Math.min(var3, var10 - var8);
               var12.transferTo(var8, var10, var5);
               return var10 + this.transferTo(var1 + var10, var3 - var10, var5);
            }

            var8 += var10;
         }

         return 0L;
      }
   }
}
