package androidx.room;

import androidx.sqlite.db.SupportSQLiteProgram;
import androidx.sqlite.db.SupportSQLiteQuery;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class RoomSQLiteQuery implements SupportSQLiteQuery, SupportSQLiteProgram {
   private static final int BLOB = 5;
   static final int DESIRED_POOL_SIZE = 10;
   private static final int DOUBLE = 3;
   private static final int LONG = 2;
   private static final int NULL = 1;
   static final int POOL_LIMIT = 15;
   private static final int STRING = 4;
   static final TreeMap<Integer, RoomSQLiteQuery> sQueryPool = new TreeMap();
   int mArgCount;
   private final int[] mBindingTypes;
   final byte[][] mBlobBindings;
   final int mCapacity;
   final double[] mDoubleBindings;
   final long[] mLongBindings;
   private volatile String mQuery;
   final String[] mStringBindings;

   private RoomSQLiteQuery(int var1) {
      this.mCapacity = var1++;
      this.mBindingTypes = new int[var1];
      this.mLongBindings = new long[var1];
      this.mDoubleBindings = new double[var1];
      this.mStringBindings = new String[var1];
      this.mBlobBindings = new byte[var1][];
   }

   public static RoomSQLiteQuery acquire(String var0, int var1) {
      TreeMap var2 = sQueryPool;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label173: {
         Map.Entry var3;
         try {
            var3 = var2.ceilingEntry(var1);
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label173;
         }

         if (var3 != null) {
            label166:
            try {
               var2.remove(var3.getKey());
               RoomSQLiteQuery var26 = (RoomSQLiteQuery)var3.getValue();
               var26.init(var0, var1);
               return var26;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label166;
            }
         } else {
            label169: {
               try {
                  ;
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label169;
               }

               RoomSQLiteQuery var25 = new RoomSQLiteQuery(var1);
               var25.init(var0, var1);
               return var25;
            }
         }
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   public static RoomSQLiteQuery copyFrom(SupportSQLiteQuery var0) {
      RoomSQLiteQuery var1 = acquire(var0.getSql(), var0.getArgCount());
      var0.bindTo(new SupportSQLiteProgram(var1) {
         final RoomSQLiteQuery val$query;

         {
            this.val$query = var1;
         }

         public void bindBlob(int var1, byte[] var2) {
            this.val$query.bindBlob(var1, var2);
         }

         public void bindDouble(int var1, double var2) {
            this.val$query.bindDouble(var1, var2);
         }

         public void bindLong(int var1, long var2) {
            this.val$query.bindLong(var1, var2);
         }

         public void bindNull(int var1) {
            this.val$query.bindNull(var1);
         }

         public void bindString(int var1, String var2) {
            this.val$query.bindString(var1, var2);
         }

         public void clearBindings() {
            this.val$query.clearBindings();
         }

         public void close() {
         }
      });
      return var1;
   }

   private static void prunePoolLocked() {
      TreeMap var1 = sQueryPool;
      if (var1.size() > 15) {
         int var0 = var1.size() - 10;

         for(Iterator var2 = var1.descendingKeySet().iterator(); var0 > 0; --var0) {
            var2.next();
            var2.remove();
         }
      }

   }

   public void bindBlob(int var1, byte[] var2) {
      this.mBindingTypes[var1] = 5;
      this.mBlobBindings[var1] = var2;
   }

   public void bindDouble(int var1, double var2) {
      this.mBindingTypes[var1] = 3;
      this.mDoubleBindings[var1] = var2;
   }

   public void bindLong(int var1, long var2) {
      this.mBindingTypes[var1] = 2;
      this.mLongBindings[var1] = var2;
   }

   public void bindNull(int var1) {
      this.mBindingTypes[var1] = 1;
   }

   public void bindString(int var1, String var2) {
      this.mBindingTypes[var1] = 4;
      this.mStringBindings[var1] = var2;
   }

   public void bindTo(SupportSQLiteProgram var1) {
      for(int var2 = 1; var2 <= this.mArgCount; ++var2) {
         int var3 = this.mBindingTypes[var2];
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  if (var3 != 4) {
                     if (var3 == 5) {
                        var1.bindBlob(var2, this.mBlobBindings[var2]);
                     }
                  } else {
                     var1.bindString(var2, this.mStringBindings[var2]);
                  }
               } else {
                  var1.bindDouble(var2, this.mDoubleBindings[var2]);
               }
            } else {
               var1.bindLong(var2, this.mLongBindings[var2]);
            }
         } else {
            var1.bindNull(var2);
         }
      }

   }

   public void clearBindings() {
      Arrays.fill(this.mBindingTypes, 1);
      Arrays.fill(this.mStringBindings, (Object)null);
      Arrays.fill(this.mBlobBindings, (Object)null);
      this.mQuery = null;
   }

   public void close() {
   }

   public void copyArgumentsFrom(RoomSQLiteQuery var1) {
      int var2 = var1.getArgCount() + 1;
      System.arraycopy(var1.mBindingTypes, 0, this.mBindingTypes, 0, var2);
      System.arraycopy(var1.mLongBindings, 0, this.mLongBindings, 0, var2);
      System.arraycopy(var1.mStringBindings, 0, this.mStringBindings, 0, var2);
      System.arraycopy(var1.mBlobBindings, 0, this.mBlobBindings, 0, var2);
      System.arraycopy(var1.mDoubleBindings, 0, this.mDoubleBindings, 0, var2);
   }

   public int getArgCount() {
      return this.mArgCount;
   }

   public String getSql() {
      return this.mQuery;
   }

   void init(String var1, int var2) {
      this.mQuery = var1;
      this.mArgCount = var2;
   }

   public void release() {
      // $FF: Couldn't be decompiled
   }
}
