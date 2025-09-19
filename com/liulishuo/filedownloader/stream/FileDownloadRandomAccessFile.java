package com.liulishuo.filedownloader.stream;

import com.liulishuo.filedownloader.util.FileDownloadHelper;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

public class FileDownloadRandomAccessFile implements FileDownloadOutputStream {
   private final FileDescriptor fd;
   private final BufferedOutputStream out;
   private final RandomAccessFile randomAccess;

   FileDownloadRandomAccessFile(File var1) throws IOException {
      RandomAccessFile var2 = new RandomAccessFile(var1, "rw");
      this.randomAccess = var2;
      this.fd = var2.getFD();
      this.out = new BufferedOutputStream(new FileOutputStream(var2.getFD()));
   }

   public void close() throws IOException {
      this.out.close();
      this.randomAccess.close();
   }

   public void flushAndSync() throws IOException {
      this.out.flush();
      this.fd.sync();
   }

   public void seek(long var1) throws IOException {
      this.randomAccess.seek(var1);
   }

   public void setLength(long var1) throws IOException {
      this.randomAccess.setLength(var1);
   }

   public void write(byte[] var1, int var2, int var3) throws IOException {
      this.out.write(var1, var2, var3);
   }

   public static class Creator implements FileDownloadHelper.OutputStreamCreator {
      public FileDownloadOutputStream create(File var1) throws IOException {
         return new FileDownloadRandomAccessFile(var1);
      }

      public boolean supportSeek() {
         return true;
      }
   }
}
