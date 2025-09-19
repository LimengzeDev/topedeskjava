package androidx.room.util;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Build.VERSION;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteCompat;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteQuery;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class DBUtil {
   private DBUtil() {
   }

   public static CancellationSignal createCancellationSignal() {
      return VERSION.SDK_INT >= 16 ? SupportSQLiteCompat.Api16Impl.createCancellationSignal() : null;
   }

   public static void dropFtsSyncTriggers(SupportSQLiteDatabase var0) {
      ArrayList var2 = new ArrayList();
      Cursor var1 = var0.query("SELECT name FROM sqlite_master WHERE type = 'trigger'");

      while(true) {
         boolean var5 = false;

         try {
            var5 = true;
            if (!var1.moveToNext()) {
               var5 = false;
               break;
            }

            var2.add(var1.getString(0));
            var5 = false;
         } finally {
            if (var5) {
               var1.close();
            }
         }
      }

      var1.close();
      Iterator var3 = var2.iterator();

      while(var3.hasNext()) {
         String var7 = (String)var3.next();
         if (var7.startsWith("room_fts_content_sync_")) {
            StringBuilder var8 = new StringBuilder();
            var8.append("DROP TRIGGER IF EXISTS ");
            var8.append(var7);
            var0.execSQL(var8.toString());
         }
      }

   }

   public static void foreignKeyCheck(SupportSQLiteDatabase var0, String var1) {
      StringBuilder var3 = new StringBuilder();
      var3.append("PRAGMA foreign_key_check(`");
      var3.append(var1);
      var3.append("`)");
      Cursor var10 = var0.query(var3.toString());

      Throwable var10000;
      label72: {
         boolean var10001;
         int var2;
         try {
            var2 = var10.getCount();
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label72;
         }

         if (var2 <= 0) {
            var10.close();
            return;
         }

         label63:
         try {
            String var13 = processForeignKeyCheckFailure(var10);
            IllegalStateException var12 = new IllegalStateException(var13);
            throw var12;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label63;
         }
      }

      Throwable var11 = var10000;
      var10.close();
      throw var11;
   }

   private static String processForeignKeyCheckFailure(Cursor var0) {
      int var1 = var0.getCount();
      HashMap var4 = new HashMap();
      String var2 = null;

      while(var0.moveToNext()) {
         String var3 = var2;
         if (var2 == null) {
            var3 = var0.getString(0);
         }

         String var5 = var0.getString(3);
         var2 = var3;
         if (!var4.containsKey(var5)) {
            var4.put(var5, var0.getString(2));
            var2 = var3;
         }
      }

      StringBuilder var6 = new StringBuilder();
      var6.append("Foreign key violation(s) detected in '");
      var6.append(var2);
      var6.append("'.\n");
      var6.append("Number of different violations discovered: ");
      var6.append(var4.keySet().size());
      var6.append("\n");
      var6.append("Number of rows in violation: ");
      var6.append(var1);
      var6.append("\n");
      var6.append("Violation(s) detected in the following constraint(s):\n");
      Iterator var8 = var4.entrySet().iterator();

      while(var8.hasNext()) {
         Map.Entry var7 = (Map.Entry)var8.next();
         var6.append("\tParent Table = ");
         var6.append((String)var7.getValue());
         var6.append(", Foreign Key Constraint Index = ");
         var6.append((String)var7.getKey());
         var6.append("\n");
      }

      return var6.toString();
   }

   @Deprecated
   public static Cursor query(RoomDatabase var0, SupportSQLiteQuery var1, boolean var2) {
      return query(var0, var1, var2, (CancellationSignal)null);
   }

   public static Cursor query(RoomDatabase var0, SupportSQLiteQuery var1, boolean var2, CancellationSignal var3) {
      Cursor var7 = var0.query(var1, var3);
      Cursor var6 = var7;
      if (var2) {
         var6 = var7;
         if (var7 instanceof AbstractWindowedCursor) {
            AbstractWindowedCursor var8 = (AbstractWindowedCursor)var7;
            int var5 = var8.getCount();
            int var4;
            if (var8.hasWindow()) {
               var4 = var8.getWindow().getNumRows();
            } else {
               var4 = var5;
            }

            if (VERSION.SDK_INT >= 23) {
               var6 = var7;
               if (var4 >= var5) {
                  return var6;
               }
            }

            var6 = CursorUtil.copyAndClose(var8);
         }
      }

      return var6;
   }

   public static int readVersion(File var0) throws IOException {
      IOException var3 = null;
      FileChannel var2 = var3;

      Throwable var10000;
      label1364: {
         ByteBuffer var4;
         boolean var10001;
         try {
            var4 = ByteBuffer.allocate(4);
         } catch (Throwable var161) {
            var10000 = var161;
            var10001 = false;
            break label1364;
         }

         var2 = var3;

         FileInputStream var5;
         try {
            var5 = new FileInputStream;
         } catch (Throwable var160) {
            var10000 = var160;
            var10001 = false;
            break label1364;
         }

         var2 = var3;

         try {
            var5.<init>(var0);
         } catch (Throwable var159) {
            var10000 = var159;
            var10001 = false;
            break label1364;
         }

         var2 = var3;

         FileChannel var162;
         try {
            var162 = var5.getChannel();
         } catch (Throwable var158) {
            var10000 = var158;
            var10001 = false;
            break label1364;
         }

         var2 = var162;

         try {
            var162.tryLock(60L, 4L, true);
         } catch (Throwable var157) {
            var10000 = var157;
            var10001 = false;
            break label1364;
         }

         var2 = var162;

         try {
            var162.position(60L);
         } catch (Throwable var156) {
            var10000 = var156;
            var10001 = false;
            break label1364;
         }

         var2 = var162;

         label1365: {
            try {
               if (var162.read(var4) != 4) {
                  break label1365;
               }
            } catch (Throwable var155) {
               var10000 = var155;
               var10001 = false;
               break label1364;
            }

            var2 = var162;

            try {
               var4.rewind();
            } catch (Throwable var151) {
               var10000 = var151;
               var10001 = false;
               break label1364;
            }

            var2 = var162;

            int var1;
            try {
               var1 = var4.getInt();
            } catch (Throwable var150) {
               var10000 = var150;
               var10001 = false;
               break label1364;
            }

            if (var162 != null) {
               var162.close();
            }

            return var1;
         }

         var2 = var162;

         try {
            var3 = new IOException;
         } catch (Throwable var154) {
            var10000 = var154;
            var10001 = false;
            break label1364;
         }

         var2 = var162;

         try {
            var3.<init>("Bad database header, unable to read 4 bytes at offset 60");
         } catch (Throwable var153) {
            var10000 = var153;
            var10001 = false;
            break label1364;
         }

         var2 = var162;

         label1321:
         try {
            throw var3;
         } catch (Throwable var152) {
            var10000 = var152;
            var10001 = false;
            break label1321;
         }
      }

      Throwable var163 = var10000;
      if (var2 != null) {
         var2.close();
      }

      throw var163;
   }
}
