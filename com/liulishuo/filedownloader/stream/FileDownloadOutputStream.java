package com.liulishuo.filedownloader.stream;

import java.io.IOException;

public interface FileDownloadOutputStream {
   void close() throws IOException;

   void flushAndSync() throws IOException;

   void seek(long var1) throws IOException, IllegalAccessException;

   void setLength(long var1) throws IOException, IllegalAccessException;

   void write(byte[] var1, int var2, int var3) throws IOException;
}
