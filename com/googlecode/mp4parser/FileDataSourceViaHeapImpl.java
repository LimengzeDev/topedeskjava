package com.googlecode.mp4parser;

import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;

public class FileDataSourceViaHeapImpl implements DataSource {
   private static Logger LOG = Logger.getLogger(FileDataSourceViaHeapImpl.class);
   FileChannel fc;
   String filename;

   public FileDataSourceViaHeapImpl(File var1) throws FileNotFoundException {
      this.fc = (new FileInputStream(var1)).getChannel();
      this.filename = var1.getName();
   }

   public FileDataSourceViaHeapImpl(String var1) throws FileNotFoundException {
      File var2 = new File(var1);
      this.fc = (new FileInputStream(var2)).getChannel();
      this.filename = var2.getName();
   }

   public FileDataSourceViaHeapImpl(FileChannel var1) {
      this.fc = var1;
      this.filename = "unknown";
   }

   public FileDataSourceViaHeapImpl(FileChannel var1, String var2) {
      this.fc = var1;
      this.filename = var2;
   }

   public void close() throws IOException {
      this.fc.close();
   }

   public ByteBuffer map(long var1, long var3) throws IOException {
      synchronized(this){}

      ByteBuffer var5;
      try {
         var5 = ByteBuffer.allocate(CastUtils.l2i(var3));
         this.fc.read(var5, var1);
         var5 = (ByteBuffer)var5.rewind();
      } finally {
         ;
      }

      return var5;
   }

   public long position() throws IOException {
      synchronized(this){}

      long var1;
      try {
         var1 = this.fc.position();
      } finally {
         ;
      }

      return var1;
   }

   public void position(long var1) throws IOException {
      synchronized(this){}

      try {
         this.fc.position(var1);
      } finally {
         ;
      }

   }

   public int read(ByteBuffer var1) throws IOException {
      synchronized(this){}

      int var2;
      try {
         var2 = this.fc.read(var1);
      } finally {
         ;
      }

      return var2;
   }

   public long size() throws IOException {
      synchronized(this){}

      long var1;
      try {
         var1 = this.fc.size();
      } finally {
         ;
      }

      return var1;
   }

   public String toString() {
      return this.filename;
   }

   public long transferTo(long var1, long var3, WritableByteChannel var5) throws IOException {
      synchronized(this){}

      try {
         var1 = this.fc.transferTo(var1, var3, var5);
      } finally {
         ;
      }

      return var1;
   }
}
