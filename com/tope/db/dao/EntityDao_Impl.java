package com.tope.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.lifecycle.LiveData;
import androidx.room.EntityInsertionAdapter;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.tope.db.tables.Entity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

public final class EntityDao_Impl implements EntityDao {
   private final RoomDatabase __db;
   private final EntityInsertionAdapter<Entity> __insertionAdapterOfEntity;

   public EntityDao_Impl(RoomDatabase var1) {
      this.__db = var1;
      this.__insertionAdapterOfEntity = new EntityInsertionAdapter<Entity>(this, var1) {
         final EntityDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, Entity var2) {
            if (var2.getAddress() == null) {
               var1.bindNull(1);
            } else {
               var1.bindString(1, var2.getAddress());
            }

            if (var2.getTel() == null) {
               var1.bindNull(2);
            } else {
               var1.bindString(2, var2.getTel());
            }

            if (var2.getCountry() == null) {
               var1.bindNull(3);
            } else {
               var1.bindString(3, var2.getCountry());
            }

            var1.bindLong(4, (long)var2.getId());
            if (var2.getName() == null) {
               var1.bindNull(5);
            } else {
               var1.bindString(5, var2.getName());
            }

         }

         public String createQuery() {
            return "INSERT OR REPLACE INTO `entity` (`address`,`tel`,`country`,`id`,`name`) VALUES (?,?,?,nullif(?, 0),?)";
         }
      };
   }

   public static List<Class<?>> getRequiredConverters() {
      return Collections.emptyList();
   }

   public List<Entity> allEntity() {
      RoomSQLiteQuery var9 = RoomSQLiteQuery.acquire("SELECT * FROM entity", 0);
      this.__db.assertNotSuspendingTransaction();
      Cursor var8 = DBUtil.query(this.__db, var9, false, (CancellationSignal)null);

      ArrayList var10;
      label876: {
         Throwable var10000;
         label875: {
            int var1;
            int var2;
            int var3;
            int var4;
            int var5;
            boolean var10001;
            try {
               var3 = CursorUtil.getColumnIndexOrThrow(var8, "address");
               var4 = CursorUtil.getColumnIndexOrThrow(var8, "tel");
               var5 = CursorUtil.getColumnIndexOrThrow(var8, "country");
               var1 = CursorUtil.getColumnIndexOrThrow(var8, "id");
               var2 = CursorUtil.getColumnIndexOrThrow(var8, "name");
               var10 = new ArrayList(var8.getCount());
            } catch (Throwable var121) {
               var10000 = var121;
               var10001 = false;
               break label875;
            }

            while(true) {
               int var6;
               String var7;
               label870: {
                  label869: {
                     try {
                        if (!var8.moveToNext()) {
                           break label876;
                        }

                        var6 = var8.getInt(var1);
                        if (var8.isNull(var2)) {
                           break label869;
                        }
                     } catch (Throwable var120) {
                        var10000 = var120;
                        var10001 = false;
                        break;
                     }

                     try {
                        var7 = var8.getString(var2);
                        break label870;
                     } catch (Throwable var116) {
                        var10000 = var116;
                        var10001 = false;
                        break;
                     }
                  }

                  var7 = null;
               }

               Entity var11;
               label862: {
                  label861: {
                     try {
                        var11 = new Entity(var6, var7);
                        if (var8.isNull(var3)) {
                           break label861;
                        }
                     } catch (Throwable var119) {
                        var10000 = var119;
                        var10001 = false;
                        break;
                     }

                     try {
                        var7 = var8.getString(var3);
                        break label862;
                     } catch (Throwable var115) {
                        var10000 = var115;
                        var10001 = false;
                        break;
                     }
                  }

                  var7 = null;
               }

               label855: {
                  label854: {
                     try {
                        var11.setAddress(var7);
                        if (!var8.isNull(var4)) {
                           break label854;
                        }
                     } catch (Throwable var118) {
                        var10000 = var118;
                        var10001 = false;
                        break;
                     }

                     var7 = null;
                     break label855;
                  }

                  try {
                     var7 = var8.getString(var4);
                  } catch (Throwable var114) {
                     var10000 = var114;
                     var10001 = false;
                     break;
                  }
               }

               label848: {
                  label847: {
                     try {
                        var11.setTel(var7);
                        if (!var8.isNull(var5)) {
                           break label847;
                        }
                     } catch (Throwable var117) {
                        var10000 = var117;
                        var10001 = false;
                        break;
                     }

                     var7 = null;
                     break label848;
                  }

                  try {
                     var7 = var8.getString(var5);
                  } catch (Throwable var113) {
                     var10000 = var113;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  var11.setCountry(var7);
                  var10.add(var11);
               } catch (Throwable var112) {
                  var10000 = var112;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var122 = var10000;
         var8.close();
         var9.release();
         throw var122;
      }

      var8.close();
      var9.release();
      return var10;
   }

   public LiveData<Entity> getEntity(String var1) {
      RoomSQLiteQuery var2 = RoomSQLiteQuery.acquire("SELECT * FROM entity WHERE name = ?", 1);
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      InvalidationTracker var3 = this.__db.getInvalidationTracker();
      Callable var4 = new Callable<Entity>(this, var2) {
         final EntityDao_Impl this$0;
         final RoomSQLiteQuery val$_statement;

         {
            this.this$0 = var1;
            this.val$_statement = var2;
         }

         public Entity call() throws Exception {
            RoomDatabase var8 = this.this$0.__db;
            RoomSQLiteQuery var9 = this.val$_statement;
            Entity var6 = null;
            Object var7 = null;
            Cursor var122 = DBUtil.query(var8, var9, false, (CancellationSignal)null);

            label920: {
               Entity var121;
               label919: {
                  Throwable var10000;
                  label924: {
                     int var1;
                     int var2;
                     int var3;
                     int var4;
                     int var5;
                     boolean var10001;
                     try {
                        var3 = CursorUtil.getColumnIndexOrThrow(var122, "address");
                        var1 = CursorUtil.getColumnIndexOrThrow(var122, "tel");
                        var2 = CursorUtil.getColumnIndexOrThrow(var122, "country");
                        var5 = CursorUtil.getColumnIndexOrThrow(var122, "id");
                        var4 = CursorUtil.getColumnIndexOrThrow(var122, "name");
                     } catch (Throwable var119) {
                        var10000 = var119;
                        var10001 = false;
                        break label924;
                     }

                     String var120;
                     label914: {
                        label913: {
                           try {
                              if (!var122.moveToFirst()) {
                                 break label920;
                              }

                              var5 = var122.getInt(var5);
                              if (var122.isNull(var4)) {
                                 break label913;
                              }
                           } catch (Throwable var118) {
                              var10000 = var118;
                              var10001 = false;
                              break label924;
                           }

                           try {
                              var120 = var122.getString(var4);
                              break label914;
                           } catch (Throwable var117) {
                              var10000 = var117;
                              var10001 = false;
                              break label924;
                           }
                        }

                        var120 = null;
                     }

                     label904: {
                        label903: {
                           try {
                              var121 = new Entity(var5, var120);
                              if (!var122.isNull(var3)) {
                                 break label903;
                              }
                           } catch (Throwable var116) {
                              var10000 = var116;
                              var10001 = false;
                              break label924;
                           }

                           var120 = null;
                           break label904;
                        }

                        try {
                           var120 = var122.getString(var3);
                        } catch (Throwable var115) {
                           var10000 = var115;
                           var10001 = false;
                           break label924;
                        }
                     }

                     label895: {
                        label894: {
                           try {
                              var121.setAddress(var120);
                              if (!var122.isNull(var1)) {
                                 break label894;
                              }
                           } catch (Throwable var114) {
                              var10000 = var114;
                              var10001 = false;
                              break label924;
                           }

                           var120 = null;
                           break label895;
                        }

                        try {
                           var120 = var122.getString(var1);
                        } catch (Throwable var113) {
                           var10000 = var113;
                           var10001 = false;
                           break label924;
                        }
                     }

                     label886: {
                        label885: {
                           try {
                              var121.setTel(var120);
                              if (!var122.isNull(var2)) {
                                 break label885;
                              }
                           } catch (Throwable var112) {
                              var10000 = var112;
                              var10001 = false;
                              break label924;
                           }

                           var120 = (String)var7;
                           break label886;
                        }

                        try {
                           var120 = var122.getString(var2);
                        } catch (Throwable var111) {
                           var10000 = var111;
                           var10001 = false;
                           break label924;
                        }
                     }

                     label878:
                     try {
                        var121.setCountry(var120);
                        break label919;
                     } catch (Throwable var110) {
                        var10000 = var110;
                        var10001 = false;
                        break label878;
                     }
                  }

                  Throwable var123 = var10000;
                  var122.close();
                  throw var123;
               }

               var6 = var121;
            }

            var122.close();
            return var6;
         }

         protected void finalize() {
            this.val$_statement.release();
         }
      };
      return var3.createLiveData(new String[]{"entity"}, false, var4);
   }

   public void insertEntity(Entity var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__insertionAdapterOfEntity.insert(var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }
}
