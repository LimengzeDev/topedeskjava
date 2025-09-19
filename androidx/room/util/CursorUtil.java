package androidx.room.util;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Build.VERSION;
import android.util.Log;
import java.util.Arrays;

public class CursorUtil {
   private CursorUtil() {
   }

   public static Cursor copyAndClose(Cursor var0) {
      Throwable var10000;
      label722: {
         MatrixCursor var3;
         boolean var10001;
         try {
            var3 = new MatrixCursor(var0.getColumnNames(), var0.getCount());
         } catch (Throwable var92) {
            var10000 = var92;
            var10001 = false;
            break label722;
         }

         while(true) {
            Object[] var4;
            try {
               if (!var0.moveToNext()) {
                  break;
               }

               var4 = new Object[var0.getColumnCount()];
            } catch (Throwable var93) {
               var10000 = var93;
               var10001 = false;
               break label722;
            }

            int var1 = 0;

            while(true) {
               int var2;
               try {
                  if (var1 >= var0.getColumnCount()) {
                     break;
                  }

                  var2 = var0.getType(var1);
               } catch (Throwable var94) {
                  var10000 = var94;
                  var10001 = false;
                  break label722;
               }

               if (var2 != 0) {
                  if (var2 != 1) {
                     if (var2 != 2) {
                        if (var2 != 3) {
                           if (var2 != 4) {
                              try {
                                 IllegalStateException var95 = new IllegalStateException();
                                 throw var95;
                              } catch (Throwable var86) {
                                 var10000 = var86;
                                 var10001 = false;
                                 break label722;
                              }
                           }

                           try {
                              var4[var1] = var0.getBlob(var1);
                           } catch (Throwable var91) {
                              var10000 = var91;
                              var10001 = false;
                              break label722;
                           }
                        } else {
                           try {
                              var4[var1] = var0.getString(var1);
                           } catch (Throwable var90) {
                              var10000 = var90;
                              var10001 = false;
                              break label722;
                           }
                        }
                     } else {
                        try {
                           var4[var1] = var0.getDouble(var1);
                        } catch (Throwable var89) {
                           var10000 = var89;
                           var10001 = false;
                           break label722;
                        }
                     }
                  } else {
                     try {
                        var4[var1] = var0.getLong(var1);
                     } catch (Throwable var88) {
                        var10000 = var88;
                        var10001 = false;
                        break label722;
                     }
                  }
               } else {
                  var4[var1] = null;
               }

               ++var1;
            }

            try {
               var3.addRow(var4);
            } catch (Throwable var87) {
               var10000 = var87;
               var10001 = false;
               break label722;
            }
         }

         var0.close();
         return var3;
      }

      Throwable var96 = var10000;
      var0.close();
      throw var96;
   }

   private static int findColumnIndexBySuffix(Cursor var0, String var1) {
      if (VERSION.SDK_INT > 25) {
         return -1;
      } else {
         return var1.length() == 0 ? -1 : findColumnIndexBySuffix(var0.getColumnNames(), var1);
      }
   }

   static int findColumnIndexBySuffix(String[] var0, String var1) {
      StringBuilder var3 = new StringBuilder();
      var3.append(".");
      var3.append(var1);
      String var6 = var3.toString();
      StringBuilder var4 = new StringBuilder();
      var4.append(".");
      var4.append(var1);
      var4.append("`");
      String var7 = var4.toString();

      for(int var2 = 0; var2 < var0.length; ++var2) {
         String var5 = var0[var2];
         if (var5.length() >= var1.length() + 2) {
            if (var5.endsWith(var6)) {
               return var2;
            }

            if (var5.charAt(0) == '`' && var5.endsWith(var7)) {
               return var2;
            }
         }
      }

      return -1;
   }

   public static int getColumnIndex(Cursor var0, String var1) {
      int var2 = var0.getColumnIndex(var1);
      if (var2 >= 0) {
         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("`");
         var3.append(var1);
         var3.append("`");
         var2 = var0.getColumnIndex(var3.toString());
         return var2 >= 0 ? var2 : findColumnIndexBySuffix(var0, var1);
      }
   }

   public static int getColumnIndexOrThrow(Cursor var0, String var1) {
      int var2 = getColumnIndex(var0, var1);
      if (var2 >= 0) {
         return var2;
      } else {
         String var5;
         try {
            var5 = Arrays.toString(var0.getColumnNames());
         } catch (Exception var4) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", var4);
            var5 = "";
         }

         StringBuilder var3 = new StringBuilder();
         var3.append("column '");
         var3.append(var1);
         var3.append("' does not exist. Available columns: ");
         var3.append(var5);
         throw new IllegalArgumentException(var3.toString());
      }
   }
}
