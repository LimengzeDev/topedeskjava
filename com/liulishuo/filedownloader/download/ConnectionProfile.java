package com.liulishuo.filedownloader.download;

import com.liulishuo.filedownloader.connection.FileDownloadConnection;
import com.liulishuo.filedownloader.util.FileDownloadProperties;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.net.ProtocolException;

public class ConnectionProfile {
   static final int RANGE_INFINITE = -1;
   final long contentLength;
   final long currentOffset;
   final long endOffset;
   private final boolean isForceNoRange;
   private final boolean isTrialConnect;
   final long startOffset;

   private ConnectionProfile() {
      this.startOffset = 0L;
      this.currentOffset = 0L;
      this.endOffset = 0L;
      this.contentLength = 0L;
      this.isForceNoRange = false;
      this.isTrialConnect = true;
   }

   private ConnectionProfile(long var1, long var3, long var5, long var7) {
      this(var1, var3, var5, var7, false);
   }

   // $FF: synthetic method
   ConnectionProfile(long var1, long var3, long var5, long var7, Object var9) {
      this(var1, var3, var5, var7);
   }

   private ConnectionProfile(long var1, long var3, long var5, long var7, boolean var9) {
      if ((var1 != 0L || var5 != 0L) && var9) {
         throw new IllegalArgumentException();
      } else {
         this.startOffset = var1;
         this.currentOffset = var3;
         this.endOffset = var5;
         this.contentLength = var7;
         this.isForceNoRange = var9;
         this.isTrialConnect = false;
      }
   }

   // $FF: synthetic method
   ConnectionProfile(long var1, long var3, long var5, long var7, boolean var9, Object var10) {
      this(var1, var3, var5, var7, var9);
   }

   // $FF: synthetic method
   ConnectionProfile(Object var1) {
      this();
   }

   public void processProfile(FileDownloadConnection var1) throws ProtocolException {
      if (!this.isForceNoRange) {
         if (this.isTrialConnect && FileDownloadProperties.getImpl().trialConnectionHeadMethod) {
            var1.setRequestMethod("HEAD");
         }

         String var2;
         if (this.endOffset == -1L) {
            var2 = FileDownloadUtils.formatString("bytes=%d-", this.currentOffset);
         } else {
            var2 = FileDownloadUtils.formatString("bytes=%d-%d", this.currentOffset, this.endOffset);
         }

         var1.addHeader("Range", var2);
      }
   }

   public String toString() {
      return FileDownloadUtils.formatString("range[%d, %d) current offset[%d]", this.startOffset, this.endOffset, this.currentOffset);
   }

   public static class ConnectionProfileBuild {
      public static ConnectionProfile buildBeginToEndConnectionProfile(long var0) {
         return new ConnectionProfile(0L, 0L, -1L, var0);
      }

      public static ConnectionProfile buildConnectionProfile(long var0, long var2, long var4, long var6) {
         return new ConnectionProfile(var0, var2, var4, var6);
      }

      public static ConnectionProfile buildToEndConnectionProfile(long var0, long var2, long var4) {
         return new ConnectionProfile(var0, var2, -1L, var4);
      }

      public static ConnectionProfile buildTrialConnectionProfile() {
         return new ConnectionProfile();
      }

      public static ConnectionProfile buildTrialConnectionProfileNoRange() {
         return new ConnectionProfile(0L, 0L, 0L, 0L, true);
      }
   }
}
