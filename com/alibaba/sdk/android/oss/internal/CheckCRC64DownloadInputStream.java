package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.CheckedInputStream;
import java.util.zip.Checksum;

public class CheckCRC64DownloadInputStream extends CheckedInputStream {
   private long mClientCRC64;
   private String mRequestId;
   private long mServerCRC64;
   private long mTotalBytesRead;
   private long mTotalLength;

   public CheckCRC64DownloadInputStream(InputStream var1, Checksum var2, long var3, long var5, String var7) {
      super(var1, var2);
      this.mTotalLength = var3;
      this.mServerCRC64 = var5;
      this.mRequestId = var7;
   }

   private void checkCRC64(int var1) throws IOException {
      long var2 = this.mTotalBytesRead + (long)var1;
      this.mTotalBytesRead = var2;
      if (var2 >= this.mTotalLength) {
         var2 = this.getChecksum().getValue();
         this.mClientCRC64 = var2;
         OSSUtils.checkChecksum(var2, this.mServerCRC64, this.mRequestId);
      }

   }

   public long getClientCRC64() {
      return this.mClientCRC64;
   }

   public int read() throws IOException {
      int var1 = super.read();
      this.checkCRC64(var1);
      return var1;
   }

   public int read(byte[] var1, int var2, int var3) throws IOException {
      var2 = super.read(var1, var2, var3);
      this.checkCRC64(var2);
      return var2;
   }
}
