package androidx.room.util;

import android.database.Cursor;
import androidx.sqlite.db.SupportSQLiteDatabase;

public final class ViewInfo {
   public final String name;
   public final String sql;

   public ViewInfo(String var1, String var2) {
      this.name = var1;
      this.sql = var2;
   }

   public static ViewInfo read(SupportSQLiteDatabase var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("SELECT name, sql FROM sqlite_master WHERE type = 'view' AND name = '");
      var2.append(var1);
      var2.append("'");
      Cursor var5 = var0.query(var2.toString());

      ViewInfo var6;
      try {
         if (var5.moveToFirst()) {
            var6 = new ViewInfo(var5.getString(0), var5.getString(1));
            return var6;
         }

         var6 = new ViewInfo(var1, (String)null);
      } finally {
         var5.close();
      }

      return var6;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ViewInfo)) {
         return false;
      } else {
         label28: {
            ViewInfo var4 = (ViewInfo)var1;
            String var3 = this.name;
            if (var3 != null) {
               if (!var3.equals(var4.name)) {
                  break label28;
               }
            } else if (var4.name != null) {
               break label28;
            }

            var3 = this.sql;
            if (var3 != null) {
               if (var3.equals(var4.sql)) {
                  return var2;
               }
            } else if (var4.sql == null) {
               return var2;
            }
         }

         var2 = false;
         return var2;
      }
   }

   public int hashCode() {
      String var3 = this.name;
      int var2 = 0;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      var3 = this.sql;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 * 31 + var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ViewInfo{name='");
      var1.append(this.name);
      var1.append('\'');
      var1.append(", sql='");
      var1.append(this.sql);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
