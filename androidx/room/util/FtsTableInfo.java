package androidx.room.util;

import android.database.Cursor;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class FtsTableInfo {
   private static final String[] FTS_OPTIONS = new String[]{"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};
   public final Set<String> columns;
   public final String name;
   public final Set<String> options;

   public FtsTableInfo(String var1, Set<String> var2, String var3) {
      this.name = var1;
      this.columns = var2;
      this.options = parseOptions(var3);
   }

   public FtsTableInfo(String var1, Set<String> var2, Set<String> var3) {
      this.name = var1;
      this.columns = var2;
      this.options = var3;
   }

   static Set<String> parseOptions(String var0) {
      if (var0.isEmpty()) {
         return new HashSet();
      } else {
         String var6 = var0.substring(var0.indexOf(40) + 1, var0.lastIndexOf(41));
         ArrayList var5 = new ArrayList();
         ArrayDeque var8 = new ArrayDeque();
         int var3 = -1;

         int var2;
         int var4;
         for(var2 = 0; var2 < var6.length(); var3 = var4) {
            label65: {
               char var1 = var6.charAt(var2);
               if (var1 != '"' && var1 != '\'') {
                  if (var1 == ',') {
                     var4 = var3;
                     if (var8.isEmpty()) {
                        var5.add(var6.substring(var3 + 1, var2).trim());
                        var4 = var2;
                     }
                     break label65;
                  }

                  if (var1 == '[') {
                     var4 = var3;
                     if (var8.isEmpty()) {
                        var8.push(var1);
                        var4 = var3;
                     }
                     break label65;
                  }

                  if (var1 == ']') {
                     var4 = var3;
                     if (!var8.isEmpty()) {
                        var4 = var3;
                        if ((Character)var8.peek() == '[') {
                           var8.pop();
                           var4 = var3;
                        }
                     }
                     break label65;
                  }

                  if (var1 != '`') {
                     var4 = var3;
                     break label65;
                  }
               }

               if (var8.isEmpty()) {
                  var8.push(var1);
                  var4 = var3;
               } else {
                  var4 = var3;
                  if ((Character)var8.peek() == var1) {
                     var8.pop();
                     var4 = var3;
                  }
               }
            }

            ++var2;
         }

         var5.add(var6.substring(var3 + 1).trim());
         HashSet var9 = new HashSet();
         Iterator var10 = var5.iterator();

         while(var10.hasNext()) {
            var6 = (String)var10.next();
            String[] var7 = FTS_OPTIONS;
            var3 = var7.length;

            for(var2 = 0; var2 < var3; ++var2) {
               if (var6.startsWith(var7[var2])) {
                  var9.add(var6);
               }
            }
         }

         return var9;
      }
   }

   public static FtsTableInfo read(SupportSQLiteDatabase var0, String var1) {
      return new FtsTableInfo(var1, readColumns(var0, var1), readOptions(var0, var1));
   }

   private static Set<String> readColumns(SupportSQLiteDatabase var0, String var1) {
      StringBuilder var3 = new StringBuilder();
      var3.append("PRAGMA table_info(`");
      var3.append(var1);
      var3.append("`)");
      Cursor var10 = var0.query(var3.toString());
      HashSet var11 = new HashSet();

      label87: {
         Throwable var10000;
         label86: {
            boolean var10001;
            int var2;
            try {
               if (var10.getColumnCount() <= 0) {
                  break label87;
               }

               var2 = var10.getColumnIndex("name");
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break label86;
            }

            while(true) {
               try {
                  if (!var10.moveToNext()) {
                     break label87;
                  }

                  var11.add(var10.getString(var2));
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var12 = var10000;
         var10.close();
         throw var12;
      }

      var10.close();
      return var11;
   }

   private static Set<String> readOptions(SupportSQLiteDatabase var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("SELECT * FROM sqlite_master WHERE `name` = '");
      var2.append(var1);
      var2.append("'");
      Cursor var7 = var0.query(var2.toString());
      boolean var4 = false;

      String var6;
      label37: {
         try {
            var4 = true;
            if (var7.moveToFirst()) {
               var6 = var7.getString(var7.getColumnIndexOrThrow("sql"));
               var4 = false;
               break label37;
            }

            var4 = false;
         } finally {
            if (var4) {
               var7.close();
            }
         }

         var6 = "";
      }

      var7.close();
      return parseOptions(var6);
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof FtsTableInfo)) {
         return false;
      } else {
         FtsTableInfo var4;
         label40: {
            var4 = (FtsTableInfo)var1;
            String var3 = this.name;
            if (var3 != null) {
               if (var3.equals(var4.name)) {
                  break label40;
               }
            } else if (var4.name == null) {
               break label40;
            }

            return false;
         }

         Set var6;
         label33: {
            var6 = this.columns;
            if (var6 != null) {
               if (var6.equals(var4.columns)) {
                  break label33;
               }
            } else if (var4.columns == null) {
               break label33;
            }

            return false;
         }

         var6 = this.options;
         Set var5 = var4.options;
         if (var6 != null) {
            var2 = var6.equals(var5);
         } else if (var5 != null) {
            var2 = false;
         }

         return var2;
      }
   }

   public int hashCode() {
      String var4 = this.name;
      int var3 = 0;
      int var1;
      if (var4 != null) {
         var1 = var4.hashCode();
      } else {
         var1 = 0;
      }

      Set var5 = this.columns;
      int var2;
      if (var5 != null) {
         var2 = var5.hashCode();
      } else {
         var2 = 0;
      }

      var5 = this.options;
      if (var5 != null) {
         var3 = var5.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("FtsTableInfo{name='");
      var1.append(this.name);
      var1.append('\'');
      var1.append(", columns=");
      var1.append(this.columns);
      var1.append(", options=");
      var1.append(this.options);
      var1.append('}');
      return var1.toString();
   }
}
