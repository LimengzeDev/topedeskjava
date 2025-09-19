package com.liulishuo.filedownloader.model;

import com.liulishuo.filedownloader.BaseDownloadTask;

public class FileDownloadStatus {
   public static final byte INVALID_STATUS = 0;
   public static final byte blockComplete = 4;
   public static final byte completed = -3;
   public static final byte connected = 2;
   public static final byte error = -1;
   public static final byte paused = -2;
   public static final byte pending = 1;
   public static final byte progress = 3;
   public static final byte retry = 5;
   public static final byte started = 6;
   public static final byte toFileDownloadService = 11;
   public static final byte toLaunchPool = 10;
   public static final byte warn = -4;

   public static boolean isIng(int var0) {
      boolean var1;
      if (var0 > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isKeepAhead(int var0, int var1) {
      if (var0 != 3 && var0 != 5 && var0 == var1) {
         return false;
      } else if (isOver(var0)) {
         return false;
      } else if (var0 >= 1 && var0 <= 6 && var1 >= 10 && var1 <= 11) {
         return false;
      } else if (var0 != 1) {
         if (var0 != 2) {
            if (var0 != 3) {
               if (var0 != 5) {
                  if (var0 != 6) {
                     return true;
                  } else {
                     return var1 != 0 && var1 != 1;
                  }
               } else {
                  return var1 != 1 && var1 != 6;
               }
            } else {
               return var1 != 0 && var1 != 1 && var1 != 2 && var1 != 6;
            }
         } else {
            return var1 != 0 && var1 != 1 && var1 != 6;
         }
      } else {
         return var1 != 0;
      }
   }

   public static boolean isKeepFlow(int var0, int var1) {
      if (var0 != 3 && var0 != 5 && var0 == var1) {
         return false;
      } else if (isOver(var0)) {
         return false;
      } else if (var1 == -2) {
         return true;
      } else if (var1 == -1) {
         return true;
      } else if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2 && var0 != 3) {
               if (var0 != 5 && var0 != 6) {
                  if (var0 != 10) {
                     if (var0 != 11) {
                        return false;
                     } else {
                        return var1 == -4 || var1 == -3 || var1 == 1;
                     }
                  } else {
                     return var1 == 11;
                  }
               } else {
                  return var1 == 2 || var1 == 5;
               }
            } else {
               return var1 == -3 || var1 == 3 || var1 == 5;
            }
         } else {
            return var1 == 6;
         }
      } else {
         return var1 == 10;
      }
   }

   public static boolean isMoreLikelyCompleted(BaseDownloadTask var0) {
      boolean var1;
      if (var0.getStatus() != 0 && var0.getStatus() != 3) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isOver(int var0) {
      boolean var1;
      if (var0 < 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
