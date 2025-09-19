package androidx.room;

import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public abstract class EntityInsertionAdapter<T> extends SharedSQLiteStatement {
   public EntityInsertionAdapter(RoomDatabase var1) {
      super(var1);
   }

   protected abstract void bind(SupportSQLiteStatement var1, T var2);

   public final void insert(Iterable<? extends T> var1) {
      SupportSQLiteStatement var2 = this.acquire();

      label78: {
         Throwable var10000;
         label77: {
            boolean var10001;
            Iterator var9;
            try {
               var9 = var1.iterator();
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break label77;
            }

            while(true) {
               try {
                  if (!var9.hasNext()) {
                     break label78;
                  }

                  this.bind(var2, var9.next());
                  var2.executeInsert();
               } catch (Throwable var7) {
                  var10000 = var7;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var10 = var10000;
         this.release(var2);
         throw var10;
      }

      this.release(var2);
   }

   public final void insert(T var1) {
      SupportSQLiteStatement var2 = this.acquire();

      try {
         this.bind(var2, var1);
         var2.executeInsert();
      } finally {
         this.release(var2);
      }

   }

   public final void insert(T[] var1) {
      SupportSQLiteStatement var4 = this.acquire();

      Throwable var10000;
      label92: {
         boolean var10001;
         int var3;
         try {
            var3 = var1.length;
         } catch (Throwable var10) {
            var10000 = var10;
            var10001 = false;
            break label92;
         }

         int var2 = 0;

         while(true) {
            if (var2 >= var3) {
               this.release(var4);
               return;
            }

            try {
               this.bind(var4, var1[var2]);
               var4.executeInsert();
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break;
            }

            ++var2;
         }
      }

      Throwable var11 = var10000;
      this.release(var4);
      throw var11;
   }

   public final long insertAndReturnId(T var1) {
      SupportSQLiteStatement var4 = this.acquire();

      long var2;
      try {
         this.bind(var4, var1);
         var2 = var4.executeInsert();
      } finally {
         this.release(var4);
      }

      return var2;
   }

   public final long[] insertAndReturnIdsArray(Collection<? extends T> var1) {
      SupportSQLiteStatement var3 = this.acquire();

      long[] var4;
      label136: {
         Throwable var10000;
         label140: {
            boolean var10001;
            try {
               var4 = new long[var1.size()];
            } catch (Throwable var16) {
               var10000 = var16;
               var10001 = false;
               break label140;
            }

            int var2 = 0;

            Iterator var17;
            try {
               var17 = var1.iterator();
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label140;
            }

            while(true) {
               try {
                  if (!var17.hasNext()) {
                     break label136;
                  }

                  this.bind(var3, var17.next());
                  var4[var2] = var3.executeInsert();
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break;
               }

               ++var2;
            }
         }

         Throwable var18 = var10000;
         this.release(var3);
         throw var18;
      }

      this.release(var3);
      return var4;
   }

   public final long[] insertAndReturnIdsArray(T[] var1) {
      SupportSQLiteStatement var5 = this.acquire();

      Throwable var10000;
      label92: {
         boolean var10001;
         int var4;
         long[] var6;
         try {
            var6 = new long[var1.length];
            var4 = var1.length;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label92;
         }

         int var2 = 0;
         int var3 = 0;

         while(true) {
            if (var2 >= var4) {
               this.release(var5);
               return var6;
            }

            try {
               this.bind(var5, var1[var2]);
               var6[var3] = var5.executeInsert();
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               break;
            }

            ++var3;
            ++var2;
         }
      }

      Throwable var13 = var10000;
      this.release(var5);
      throw var13;
   }

   public final Long[] insertAndReturnIdsArrayBox(Collection<? extends T> var1) {
      SupportSQLiteStatement var3 = this.acquire();

      Long[] var4;
      label136: {
         Throwable var10000;
         label140: {
            boolean var10001;
            try {
               var4 = new Long[var1.size()];
            } catch (Throwable var16) {
               var10000 = var16;
               var10001 = false;
               break label140;
            }

            int var2 = 0;

            Iterator var17;
            try {
               var17 = var1.iterator();
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label140;
            }

            while(true) {
               try {
                  if (!var17.hasNext()) {
                     break label136;
                  }

                  this.bind(var3, var17.next());
                  var4[var2] = var3.executeInsert();
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break;
               }

               ++var2;
            }
         }

         Throwable var18 = var10000;
         this.release(var3);
         throw var18;
      }

      this.release(var3);
      return var4;
   }

   public final Long[] insertAndReturnIdsArrayBox(T[] var1) {
      SupportSQLiteStatement var5 = this.acquire();

      Throwable var10000;
      label92: {
         boolean var10001;
         int var4;
         Long[] var6;
         try {
            var6 = new Long[var1.length];
            var4 = var1.length;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label92;
         }

         int var3 = 0;
         int var2 = 0;

         while(true) {
            if (var3 >= var4) {
               this.release(var5);
               return var6;
            }

            try {
               this.bind(var5, var1[var3]);
               var6[var2] = var5.executeInsert();
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               break;
            }

            ++var2;
            ++var3;
         }
      }

      Throwable var13 = var10000;
      this.release(var5);
      throw var13;
   }

   public final List<Long> insertAndReturnIdsList(Collection<? extends T> var1) {
      SupportSQLiteStatement var3 = this.acquire();

      ArrayList var4;
      label136: {
         Throwable var10000;
         label140: {
            boolean var10001;
            try {
               var4 = new ArrayList(var1.size());
            } catch (Throwable var16) {
               var10000 = var16;
               var10001 = false;
               break label140;
            }

            int var2 = 0;

            Iterator var17;
            try {
               var17 = var1.iterator();
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label140;
            }

            while(true) {
               try {
                  if (!var17.hasNext()) {
                     break label136;
                  }

                  this.bind(var3, var17.next());
                  var4.add(var2, var3.executeInsert());
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break;
               }

               ++var2;
            }
         }

         Throwable var18 = var10000;
         this.release(var3);
         throw var18;
      }

      this.release(var3);
      return var4;
   }

   public final List<Long> insertAndReturnIdsList(T[] var1) {
      SupportSQLiteStatement var5 = this.acquire();

      Throwable var10000;
      label92: {
         boolean var10001;
         int var4;
         ArrayList var6;
         try {
            var6 = new ArrayList(var1.length);
            var4 = var1.length;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label92;
         }

         int var2 = 0;
         int var3 = 0;

         while(true) {
            if (var2 >= var4) {
               this.release(var5);
               return var6;
            }

            try {
               this.bind(var5, var1[var2]);
               var6.add(var3, var5.executeInsert());
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               break;
            }

            ++var3;
            ++var2;
         }
      }

      Throwable var13 = var10000;
      this.release(var5);
      throw var13;
   }
}
