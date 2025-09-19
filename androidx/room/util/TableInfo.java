package androidx.room.util;

import android.database.Cursor;
import android.os.Build.VERSION;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public final class TableInfo {
   public static final int CREATED_FROM_DATABASE = 2;
   public static final int CREATED_FROM_ENTITY = 1;
   public static final int CREATED_FROM_UNKNOWN = 0;
   public final Map<String, Column> columns;
   public final Set<ForeignKey> foreignKeys;
   public final Set<Index> indices;
   public final String name;

   public TableInfo(String var1, Map<String, Column> var2, Set<ForeignKey> var3) {
      this(var1, var2, var3, Collections.emptySet());
   }

   public TableInfo(String var1, Map<String, Column> var2, Set<ForeignKey> var3, Set<Index> var4) {
      this.name = var1;
      this.columns = Collections.unmodifiableMap(var2);
      this.foreignKeys = Collections.unmodifiableSet(var3);
      Set var5;
      if (var4 == null) {
         var5 = null;
      } else {
         var5 = Collections.unmodifiableSet(var4);
      }

      this.indices = var5;
   }

   public static TableInfo read(SupportSQLiteDatabase var0, String var1) {
      return new TableInfo(var1, readColumns(var0, var1), readForeignKeys(var0, var1), readIndices(var0, var1));
   }

   private static Map<String, Column> readColumns(SupportSQLiteDatabase var0, String var1) {
      StringBuilder var9 = new StringBuilder();
      var9.append("PRAGMA table_info(`");
      var9.append(var1);
      var9.append("`)");
      Cursor var25 = var0.query(var9.toString());
      HashMap var12 = new HashMap();

      label164: {
         Throwable var10000;
         label163: {
            int var2;
            int var3;
            int var4;
            int var5;
            int var7;
            boolean var10001;
            try {
               if (var25.getColumnCount() <= 0) {
                  break label164;
               }

               var7 = var25.getColumnIndex("name");
               var5 = var25.getColumnIndex("type");
               var4 = var25.getColumnIndex("notnull");
               var3 = var25.getColumnIndex("pk");
               var2 = var25.getColumnIndex("dflt_value");
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label163;
            }

            while(true) {
               boolean var8;
               String var27;
               label158: {
                  label157: {
                     try {
                        if (!var25.moveToNext()) {
                           break label164;
                        }

                        var27 = var25.getString(var7);
                        var1 = var25.getString(var5);
                        if (var25.getInt(var4) != 0) {
                           break label157;
                        }
                     } catch (Throwable var23) {
                        var10000 = var23;
                        var10001 = false;
                        break;
                     }

                     var8 = false;
                     break label158;
                  }

                  var8 = true;
               }

               try {
                  int var6 = var25.getInt(var3);
                  String var10 = var25.getString(var2);
                  Column var11 = new Column(var27, var1, var8, var6, var10, 2);
                  var12.put(var27, var11);
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var26 = var10000;
         var25.close();
         throw var26;
      }

      var25.close();
      return var12;
   }

   private static List<ForeignKeyWithSequence> readForeignKeyFieldMappings(Cursor var0) {
      int var3 = var0.getColumnIndex("id");
      int var2 = var0.getColumnIndex("seq");
      int var4 = var0.getColumnIndex("from");
      int var5 = var0.getColumnIndex("to");
      int var6 = var0.getCount();
      ArrayList var7 = new ArrayList();

      for(int var1 = 0; var1 < var6; ++var1) {
         var0.moveToPosition(var1);
         var7.add(new ForeignKeyWithSequence(var0.getInt(var3), var0.getInt(var2), var0.getString(var4), var0.getString(var5)));
      }

      Collections.sort(var7);
      return var7;
   }

   private static Set<ForeignKey> readForeignKeys(SupportSQLiteDatabase var0, String var1) {
      HashSet var10 = new HashSet();
      StringBuilder var11 = new StringBuilder();
      var11.append("PRAGMA foreign_key_list(`");
      var11.append(var1);
      var11.append("`)");
      Cursor var45 = var0.query(var11.toString());

      Throwable var10000;
      label341: {
         int var3;
         int var4;
         int var5;
         int var6;
         int var7;
         int var8;
         boolean var10001;
         List var46;
         try {
            var7 = var45.getColumnIndex("id");
            var3 = var45.getColumnIndex("seq");
            var6 = var45.getColumnIndex("table");
            var8 = var45.getColumnIndex("on_delete");
            var5 = var45.getColumnIndex("on_update");
            var46 = readForeignKeyFieldMappings(var45);
            var4 = var45.getCount();
         } catch (Throwable var44) {
            var10000 = var44;
            var10001 = false;
            break label341;
         }

         int var2 = 0;

         label333:
         while(true) {
            if (var2 >= var4) {
               var45.close();
               return var10;
            }

            label343: {
               try {
                  var45.moveToPosition(var2);
                  if (var45.getInt(var3) != 0) {
                     break label343;
                  }
               } catch (Throwable var43) {
                  var10000 = var43;
                  var10001 = false;
                  break;
               }

               int var9;
               ArrayList var12;
               Iterator var14;
               ArrayList var48;
               try {
                  var9 = var45.getInt(var7);
                  var12 = new ArrayList();
                  var48 = new ArrayList();
                  var14 = var46.iterator();
               } catch (Throwable var41) {
                  var10000 = var41;
                  var10001 = false;
                  break;
               }

               label324:
               while(true) {
                  try {
                     ForeignKeyWithSequence var13;
                     do {
                        if (!var14.hasNext()) {
                           break label324;
                        }

                        var13 = (ForeignKeyWithSequence)var14.next();
                     } while(var13.mId != var9);

                     var12.add(var13.mFrom);
                     var48.add(var13.mTo);
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label333;
                  }
               }

               try {
                  ForeignKey var49 = new ForeignKey(var45.getString(var6), var45.getString(var8), var45.getString(var5), var12, var48);
                  var10.add(var49);
               } catch (Throwable var40) {
                  var10000 = var40;
                  var10001 = false;
                  break;
               }
            }

            ++var2;
         }
      }

      Throwable var47 = var10000;
      var45.close();
      throw var47;
   }

   private static Index readIndex(SupportSQLiteDatabase var0, String var1, boolean var2) {
      StringBuilder var8 = new StringBuilder();
      var8.append("PRAGMA index_xinfo(`");
      var8.append(var1);
      var8.append("`)");
      Cursor var58 = var0.query(var8.toString());

      Throwable var10000;
      label518: {
         int var3;
         int var4;
         int var5;
         int var6;
         boolean var10001;
         try {
            var6 = var58.getColumnIndex("seqno");
            var4 = var58.getColumnIndex("cid");
            var3 = var58.getColumnIndex("name");
            var5 = var58.getColumnIndex("desc");
         } catch (Throwable var53) {
            var10000 = var53;
            var10001 = false;
            break label518;
         }

         if (var6 == -1 || var4 == -1 || var3 == -1 || var5 == -1) {
            var58.close();
            return null;
         }

         TreeMap var9;
         TreeMap var10;
         try {
            var10 = new TreeMap();
            var9 = new TreeMap();
         } catch (Throwable var50) {
            var10000 = var50;
            var10001 = false;
            break label518;
         }

         label499:
         while(true) {
            while(true) {
               try {
                  if (!var58.moveToNext()) {
                     break label499;
                  }

                  if (var58.getInt(var4) < 0) {
                     continue;
                  }
               } catch (Throwable var52) {
                  var10000 = var52;
                  var10001 = false;
                  break label518;
               }

               int var7;
               String var11;
               String var54;
               label490: {
                  label489: {
                     try {
                        var7 = var58.getInt(var6);
                        var11 = var58.getString(var3);
                        if (var58.getInt(var5) > 0) {
                           break label489;
                        }
                     } catch (Throwable var51) {
                        var10000 = var51;
                        var10001 = false;
                        break label518;
                     }

                     var54 = "ASC";
                     break label490;
                  }

                  var54 = "DESC";
               }

               try {
                  var10.put(var7, var11);
                  var9.put(var7, var54);
               } catch (Throwable var49) {
                  var10000 = var49;
                  var10001 = false;
                  break label518;
               }
            }
         }

         Index var57;
         try {
            ArrayList var56 = new ArrayList(var10.size());
            var56.addAll(var10.values());
            ArrayList var59 = new ArrayList(var9.size());
            var59.addAll(var9.values());
            var57 = new Index(var1, var2, var56, var59);
         } catch (Throwable var48) {
            var10000 = var48;
            var10001 = false;
            break label518;
         }

         var58.close();
         return var57;
      }

      Throwable var55 = var10000;
      var58.close();
      throw var55;
   }

   private static Set<Index> readIndices(SupportSQLiteDatabase var0, String var1) {
      StringBuilder var7 = new StringBuilder();
      var7.append("PRAGMA index_list(`");
      var7.append(var1);
      var7.append("`)");
      Cursor var52 = var0.query(var7.toString());

      Throwable var10000;
      label505: {
         int var2;
         int var3;
         int var4;
         boolean var10001;
         try {
            var3 = var52.getColumnIndex("name");
            var2 = var52.getColumnIndex("origin");
            var4 = var52.getColumnIndex("unique");
         } catch (Throwable var50) {
            var10000 = var50;
            var10001 = false;
            break label505;
         }

         if (var3 == -1 || var2 == -1 || var4 == -1) {
            var52.close();
            return null;
         }

         HashSet var53;
         try {
            var53 = new HashSet();
         } catch (Throwable var49) {
            var10000 = var49;
            var10001 = false;
            break label505;
         }

         label486:
         while(true) {
            while(true) {
               try {
                  if (!var52.moveToNext()) {
                     break label486;
                  }

                  if (!"c".equals(var52.getString(var2))) {
                     continue;
                  }
               } catch (Throwable var48) {
                  var10000 = var48;
                  var10001 = false;
                  break label505;
               }

               int var5;
               String var8;
               try {
                  var8 = var52.getString(var3);
                  var5 = var52.getInt(var4);
               } catch (Throwable var47) {
                  var10000 = var47;
                  var10001 = false;
                  break label505;
               }

               boolean var6 = true;
               if (var5 != 1) {
                  var6 = false;
               }

               Index var54;
               try {
                  var54 = readIndex(var0, var8, var6);
               } catch (Throwable var46) {
                  var10000 = var46;
                  var10001 = false;
                  break label505;
               }

               if (var54 == null) {
                  var52.close();
                  return null;
               }

               try {
                  var53.add(var54);
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label505;
               }
            }
         }

         var52.close();
         return var53;
      }

      Throwable var51 = var10000;
      var52.close();
      throw var51;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof TableInfo)) {
         return false;
      } else {
         TableInfo var3 = (TableInfo)var1;
         String var2 = this.name;
         if (var2 != null) {
            if (!var2.equals(var3.name)) {
               return false;
            }
         } else if (var3.name != null) {
            return false;
         }

         label44: {
            Map var5 = this.columns;
            if (var5 != null) {
               if (var5.equals(var3.columns)) {
                  break label44;
               }
            } else if (var3.columns == null) {
               break label44;
            }

            return false;
         }

         Set var6 = this.foreignKeys;
         if (var6 != null) {
            if (!var6.equals(var3.foreignKeys)) {
               return false;
            }
         } else if (var3.foreignKeys != null) {
            return false;
         }

         var6 = this.indices;
         if (var6 != null) {
            Set var4 = var3.indices;
            if (var4 != null) {
               return var6.equals(var4);
            }
         }

         return true;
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

      Map var5 = this.columns;
      int var2;
      if (var5 != null) {
         var2 = var5.hashCode();
      } else {
         var2 = 0;
      }

      Set var6 = this.foreignKeys;
      if (var6 != null) {
         var3 = var6.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("TableInfo{name='");
      var1.append(this.name);
      var1.append('\'');
      var1.append(", columns=");
      var1.append(this.columns);
      var1.append(", foreignKeys=");
      var1.append(this.foreignKeys);
      var1.append(", indices=");
      var1.append(this.indices);
      var1.append('}');
      return var1.toString();
   }

   public static final class Column {
      public final int affinity;
      public final String defaultValue;
      private final int mCreatedFrom;
      public final String name;
      public final boolean notNull;
      public final int primaryKeyPosition;
      public final String type;

      @Deprecated
      public Column(String var1, String var2, boolean var3, int var4) {
         this(var1, var2, var3, var4, (String)null, 0);
      }

      public Column(String var1, String var2, boolean var3, int var4, String var5, int var6) {
         this.name = var1;
         this.type = var2;
         this.notNull = var3;
         this.primaryKeyPosition = var4;
         this.affinity = findAffinity(var2);
         this.defaultValue = var5;
         this.mCreatedFrom = var6;
      }

      private static boolean containsSurroundingParenthesis(String var0) {
         int var1 = var0.length();
         boolean var5 = false;
         if (var1 == 0) {
            return false;
         } else {
            int var2 = 0;

            int var3;
            for(var3 = 0; var2 < var0.length(); var3 = var1) {
               char var4 = var0.charAt(var2);
               if (var2 == 0 && var4 != '(') {
                  return false;
               }

               if (var4 == '(') {
                  var1 = var3 + 1;
               } else {
                  var1 = var3;
                  if (var4 == ')') {
                     --var3;
                     var1 = var3;
                     if (var3 == 0) {
                        var1 = var3;
                        if (var2 != var0.length() - 1) {
                           return false;
                        }
                     }
                  }
               }

               ++var2;
            }

            if (var3 == 0) {
               var5 = true;
            }

            return var5;
         }
      }

      public static boolean defaultValueEquals(String var0, String var1) {
         if (var1 == null) {
            return false;
         } else if (var0.equals(var1)) {
            return true;
         } else {
            return containsSurroundingParenthesis(var0) ? var0.substring(1, var0.length() - 1).trim().equals(var1) : false;
         }
      }

      private static int findAffinity(String var0) {
         if (var0 == null) {
            return 5;
         } else {
            var0 = var0.toUpperCase(Locale.US);
            if (var0.contains("INT")) {
               return 3;
            } else if (!var0.contains("CHAR") && !var0.contains("CLOB") && !var0.contains("TEXT")) {
               if (var0.contains("BLOB")) {
                  return 5;
               } else {
                  return !var0.contains("REAL") && !var0.contains("FLOA") && !var0.contains("DOUB") ? 1 : 4;
               }
            } else {
               return 2;
            }
         }
      }

      public boolean equals(Object var1) {
         boolean var3 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Column)) {
            return false;
         } else {
            Column var5 = (Column)var1;
            if (VERSION.SDK_INT >= 20) {
               if (this.primaryKeyPosition != var5.primaryKeyPosition) {
                  return false;
               }
            } else if (this.isPrimaryKey() != var5.isPrimaryKey()) {
               return false;
            }

            if (!this.name.equals(var5.name)) {
               return false;
            } else if (this.notNull != var5.notNull) {
               return false;
            } else {
               String var4;
               if (this.mCreatedFrom == 1 && var5.mCreatedFrom == 2) {
                  var4 = this.defaultValue;
                  if (var4 != null && !defaultValueEquals(var4, var5.defaultValue)) {
                     return false;
                  }
               }

               if (this.mCreatedFrom == 2 && var5.mCreatedFrom == 1) {
                  var4 = var5.defaultValue;
                  if (var4 != null && !defaultValueEquals(var4, this.defaultValue)) {
                     return false;
                  }
               }

               int var2 = this.mCreatedFrom;
               if (var2 != 0 && var2 == var5.mCreatedFrom) {
                  label80: {
                     var4 = this.defaultValue;
                     if (var4 != null) {
                        if (defaultValueEquals(var4, var5.defaultValue)) {
                           break label80;
                        }
                     } else if (var5.defaultValue == null) {
                        break label80;
                     }

                     return false;
                  }
               }

               if (this.affinity != var5.affinity) {
                  var3 = false;
               }

               return var3;
            }
         }
      }

      public int hashCode() {
         int var2 = this.name.hashCode();
         int var3 = this.affinity;
         short var1;
         if (this.notNull) {
            var1 = 1231;
         } else {
            var1 = 1237;
         }

         return ((var2 * 31 + var3) * 31 + var1) * 31 + this.primaryKeyPosition;
      }

      public boolean isPrimaryKey() {
         boolean var1;
         if (this.primaryKeyPosition > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Column{name='");
         var1.append(this.name);
         var1.append('\'');
         var1.append(", type='");
         var1.append(this.type);
         var1.append('\'');
         var1.append(", affinity='");
         var1.append(this.affinity);
         var1.append('\'');
         var1.append(", notNull=");
         var1.append(this.notNull);
         var1.append(", primaryKeyPosition=");
         var1.append(this.primaryKeyPosition);
         var1.append(", defaultValue='");
         var1.append(this.defaultValue);
         var1.append('\'');
         var1.append('}');
         return var1.toString();
      }
   }

   public static final class ForeignKey {
      public final List<String> columnNames;
      public final String onDelete;
      public final String onUpdate;
      public final List<String> referenceColumnNames;
      public final String referenceTable;

      public ForeignKey(String var1, String var2, String var3, List<String> var4, List<String> var5) {
         this.referenceTable = var1;
         this.onDelete = var2;
         this.onUpdate = var3;
         this.columnNames = Collections.unmodifiableList(var4);
         this.referenceColumnNames = Collections.unmodifiableList(var5);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof ForeignKey)) {
            return false;
         } else {
            ForeignKey var2 = (ForeignKey)var1;
            if (!this.referenceTable.equals(var2.referenceTable)) {
               return false;
            } else if (!this.onDelete.equals(var2.onDelete)) {
               return false;
            } else if (!this.onUpdate.equals(var2.onUpdate)) {
               return false;
            } else {
               return !this.columnNames.equals(var2.columnNames) ? false : this.referenceColumnNames.equals(var2.referenceColumnNames);
            }
         }
      }

      public int hashCode() {
         return (((this.referenceTable.hashCode() * 31 + this.onDelete.hashCode()) * 31 + this.onUpdate.hashCode()) * 31 + this.columnNames.hashCode()) * 31 + this.referenceColumnNames.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("ForeignKey{referenceTable='");
         var1.append(this.referenceTable);
         var1.append('\'');
         var1.append(", onDelete='");
         var1.append(this.onDelete);
         var1.append('\'');
         var1.append(", onUpdate='");
         var1.append(this.onUpdate);
         var1.append('\'');
         var1.append(", columnNames=");
         var1.append(this.columnNames);
         var1.append(", referenceColumnNames=");
         var1.append(this.referenceColumnNames);
         var1.append('}');
         return var1.toString();
      }
   }

   static class ForeignKeyWithSequence implements Comparable<ForeignKeyWithSequence> {
      final String mFrom;
      final int mId;
      final int mSequence;
      final String mTo;

      ForeignKeyWithSequence(int var1, int var2, String var3, String var4) {
         this.mId = var1;
         this.mSequence = var2;
         this.mFrom = var3;
         this.mTo = var4;
      }

      public int compareTo(ForeignKeyWithSequence var1) {
         int var3 = this.mId - var1.mId;
         int var2 = var3;
         if (var3 == 0) {
            var2 = this.mSequence - var1.mSequence;
         }

         return var2;
      }
   }

   public static final class Index {
      public static final String DEFAULT_PREFIX = "index_";
      public final List<String> columns;
      public final String name;
      public final List<String> orders;
      public final boolean unique;

      public Index(String var1, boolean var2, List<String> var3) {
         this(var1, var2, var3, (List)null);
      }

      public Index(String var1, boolean var2, List<String> var3, List<String> var4) {
         List var5;
         label11: {
            super();
            this.name = var1;
            this.unique = var2;
            this.columns = var3;
            if (var4 != null) {
               var5 = var4;
               if (var4.size() != 0) {
                  break label11;
               }
            }

            var5 = Collections.nCopies(var3.size(), androidx.room.Index.Order.ASC.name());
         }

         this.orders = var5;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Index)) {
            return false;
         } else {
            Index var2 = (Index)var1;
            if (this.unique != var2.unique) {
               return false;
            } else if (!this.columns.equals(var2.columns)) {
               return false;
            } else if (!this.orders.equals(var2.orders)) {
               return false;
            } else {
               return this.name.startsWith("index_") ? var2.name.startsWith("index_") : this.name.equals(var2.name);
            }
         }
      }

      public int hashCode() {
         int var1;
         if (this.name.startsWith("index_")) {
            var1 = -1184239155;
         } else {
            var1 = this.name.hashCode();
         }

         return ((var1 * 31 + this.unique) * 31 + this.columns.hashCode()) * 31 + this.orders.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Index{name='");
         var1.append(this.name);
         var1.append('\'');
         var1.append(", unique=");
         var1.append(this.unique);
         var1.append(", columns=");
         var1.append(this.columns);
         var1.append(", orders=");
         var1.append(this.orders);
         var1.append('}');
         return var1.toString();
      }
   }
}
