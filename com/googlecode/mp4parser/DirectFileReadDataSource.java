package com.googlecode.mp4parser;

import com.googlecode.mp4parser.util.CastUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public class DirectFileReadDataSource implements DataSource {
   private static final int TRANSFER_SIZE = 8192;
   private String filename;
   private RandomAccessFile raf;

   public DirectFileReadDataSource(File var1) throws IOException {
      this.raf = new RandomAccessFile(var1, "r");
      this.filename = var1.getName();
   }

   public void close() throws IOException {
      this.raf.close();
   }

   public ByteBuffer map(long var1, long var3) throws IOException {
      this.raf.seek(var1);
      byte[] var5 = new byte[CastUtils.l2i(var3)];
      this.raf.readFully(var5);
      return ByteBuffer.wrap(var5);
   }

   public long position() throws IOException {
      return this.raf.getFilePointer();
   }

   public void position(long var1) throws IOException {
      this.raf.seek(var1);
   }

   public int read(ByteBuffer var1) throws IOException {
      int var4 = var1.remaining();
      byte[] var5 = new byte[8192];
      int var2 = 0;
      int var3 = 0;

      while(true) {
         if (var2 >= var4) {
            var4 = var3;
            break;
         }

         var3 = Math.min(var4 - var2, 8192);
         var3 = this.raf.read(var5, 0, var3);
         if (var3 < 0) {
            var4 = var3;
            break;
         }

         var2 += var3;
         var1.put(var5, 0, var3);
      }

      var3 = var2;
      if (var4 < 0) {
         var3 = var2;
         if (var2 == 0) {
            var3 = -1;
         }
      }

      return var3;
   }

   public int readAllInOnce(ByteBuffer var1) throws IOException {
      byte[] var3 = new byte[var1.remaining()];
      int var2 = this.raf.read(var3);
      var1.put(var3, 0, var2);
      return var2;
   }

   public long size() throws IOException {
      return this.raf.length();
   }

   public String toString() {
      return this.filename;
   }

   public long transferTo(long var1, long var3, WritableByteChannel var5) throws IOException {
      return (long)var5.write(this.map(var1, var3));
   }
}
