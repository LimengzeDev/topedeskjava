package com.liulishuo.filedownloader.connection;

import com.liulishuo.filedownloader.util.FileDownloadHelper;

public class DefaultConnectionCountAdapter implements FileDownloadHelper.ConnectionCountAdapter {
   private static final long FOUR_CONNECTION_UPPER_LIMIT = 104857600L;
   private static final long ONE_CONNECTION_UPPER_LIMIT = 1048576L;
   private static final long THREE_CONNECTION_UPPER_LIMIT = 52428800L;
   private static final long TWO_CONNECTION_UPPER_LIMIT = 5242880L;

   public int determineConnectionCount(int var1, String var2, String var3, long var4) {
      if (var4 < 1048576L) {
         return 1;
      } else if (var4 < 5242880L) {
         return 2;
      } else if (var4 < 52428800L) {
         return 3;
      } else {
         return var4 < 104857600L ? 4 : 5;
      }
   }
}
