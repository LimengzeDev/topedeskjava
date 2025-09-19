package com.tpln.msgpush.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.tpln.msgpush.entity.DisturbTimeEntity;
import com.tpln.msgpush.entity.DisturbUserEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class MsgDisturbDao_Impl implements MsgDisturbDao {
   private final RoomDatabase __db;
   private final EntityDeletionOrUpdateAdapter<DisturbTimeEntity> __deletionAdapterOfDisturbTimeEntity;
   private final EntityDeletionOrUpdateAdapter<DisturbUserEntity> __deletionAdapterOfDisturbUserEntity;
   private final EntityInsertionAdapter<DisturbTimeEntity> __insertionAdapterOfDisturbTimeEntity;
   private final EntityInsertionAdapter<DisturbUserEntity> __insertionAdapterOfDisturbUserEntity;
   private final SharedSQLiteStatement __preparedStmtOfDeleteDisturbUserByUserId;
   private final EntityDeletionOrUpdateAdapter<DisturbTimeEntity> __updateAdapterOfDisturbTimeEntity;

   public MsgDisturbDao_Impl(RoomDatabase var1) {
      this.__db = var1;
      this.__insertionAdapterOfDisturbTimeEntity = new EntityInsertionAdapter<DisturbTimeEntity>(this, var1) {
         final MsgDisturbDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, DisturbTimeEntity var2) {
            var1.bindLong(1, var2.getId());
            var1.bindLong(2, var2.getStartTime());
            var1.bindLong(3, var2.getEndTime());
            if (var2.getRepeatDays() == null) {
               var1.bindNull(4);
            } else {
               var1.bindString(4, var2.getRepeatDays());
            }

            if (var2.getRepeatDaysStr() == null) {
               var1.bindNull(5);
            } else {
               var1.bindString(5, var2.getRepeatDaysStr());
            }

            var1.bindLong(6, (long)var2.isEnabled());
            var1.bindLong(7, (long)var2.isCommon());
         }

         public String createQuery() {
            return "INSERT OR ABORT INTO `msg_disturb_times` (`id`,`startTime`,`endTime`,`repeatDays`,`repeatDaysStr`,`isEnabled`,`isCommon`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
         }
      };
      this.__insertionAdapterOfDisturbUserEntity = new EntityInsertionAdapter<DisturbUserEntity>(this, var1) {
         final MsgDisturbDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, DisturbUserEntity var2) {
            if (var2.getUserId() == null) {
               var1.bindNull(1);
            } else {
               var1.bindString(1, var2.getUserId());
            }

         }

         public String createQuery() {
            return "INSERT OR REPLACE INTO `msg_disturb_users` (`userId`) VALUES (?)";
         }
      };
      this.__deletionAdapterOfDisturbTimeEntity = new EntityDeletionOrUpdateAdapter<DisturbTimeEntity>(this, var1) {
         final MsgDisturbDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, DisturbTimeEntity var2) {
            var1.bindLong(1, var2.getId());
         }

         public String createQuery() {
            return "DELETE FROM `msg_disturb_times` WHERE `id` = ?";
         }
      };
      this.__deletionAdapterOfDisturbUserEntity = new EntityDeletionOrUpdateAdapter<DisturbUserEntity>(this, var1) {
         final MsgDisturbDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, DisturbUserEntity var2) {
            if (var2.getUserId() == null) {
               var1.bindNull(1);
            } else {
               var1.bindString(1, var2.getUserId());
            }

         }

         public String createQuery() {
            return "DELETE FROM `msg_disturb_users` WHERE `userId` = ?";
         }
      };
      this.__updateAdapterOfDisturbTimeEntity = new EntityDeletionOrUpdateAdapter<DisturbTimeEntity>(this, var1) {
         final MsgDisturbDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, DisturbTimeEntity var2) {
            var1.bindLong(1, var2.getId());
            var1.bindLong(2, var2.getStartTime());
            var1.bindLong(3, var2.getEndTime());
            if (var2.getRepeatDays() == null) {
               var1.bindNull(4);
            } else {
               var1.bindString(4, var2.getRepeatDays());
            }

            if (var2.getRepeatDaysStr() == null) {
               var1.bindNull(5);
            } else {
               var1.bindString(5, var2.getRepeatDaysStr());
            }

            var1.bindLong(6, (long)var2.isEnabled());
            var1.bindLong(7, (long)var2.isCommon());
            var1.bindLong(8, var2.getId());
         }

         public String createQuery() {
            return "UPDATE OR ABORT `msg_disturb_times` SET `id` = ?,`startTime` = ?,`endTime` = ?,`repeatDays` = ?,`repeatDaysStr` = ?,`isEnabled` = ?,`isCommon` = ? WHERE `id` = ?";
         }
      };
      this.__preparedStmtOfDeleteDisturbUserByUserId = new SharedSQLiteStatement(this, var1) {
         final MsgDisturbDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "DELETE FROM msg_disturb_users WHERE userId = ?";
         }
      };
   }

   public static List<Class<?>> getRequiredConverters() {
      return Collections.emptyList();
   }

   public int countDuplicateTimes(long var1, long var3, String var5) {
      RoomSQLiteQuery var7 = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM msg_disturb_times WHERE startTime = ? AND endTime = ? AND repeatDays = ?", 3);
      var7.bindLong(1, var1);
      var7.bindLong(2, var3);
      if (var5 == null) {
         var7.bindNull(3);
      } else {
         var7.bindString(3, var5);
      }

      this.__db.assertNotSuspendingTransaction();
      RoomDatabase var11 = this.__db;
      int var6 = 0;
      Cursor var8 = DBUtil.query(var11, var7, false, (CancellationSignal)null);

      try {
         if (var8.moveToFirst()) {
            var6 = var8.getInt(0);
         }
      } finally {
         var8.close();
         var7.release();
      }

      return var6;
   }

   public void deleteDisturbTime(DisturbTimeEntity var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__deletionAdapterOfDisturbTimeEntity.handle(var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }

   public void deleteDisturbUser(DisturbUserEntity var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__deletionAdapterOfDisturbUserEntity.handle(var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }

   public void deleteDisturbUserByUserId(String var1) {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var2 = this.__preparedStmtOfDeleteDisturbUserByUserId.acquire();
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      this.__db.beginTransaction();

      try {
         var2.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
         this.__preparedStmtOfDeleteDisturbUserByUserId.release(var2);
      }

   }

   public List<DisturbTimeEntity> getAllDisturbTimes() {
      RoomSQLiteQuery var18 = RoomSQLiteQuery.acquire("SELECT * FROM msg_disturb_times", 0);
      this.__db.assertNotSuspendingTransaction();
      Cursor var19 = DBUtil.query(this.__db, var18, false, (CancellationSignal)null);

      ArrayList var20;
      label680: {
         Throwable var10000;
         label679: {
            int var1;
            int var2;
            int var3;
            int var4;
            int var5;
            int var6;
            int var7;
            boolean var10001;
            try {
               var1 = CursorUtil.getColumnIndexOrThrow(var19, "id");
               var4 = CursorUtil.getColumnIndexOrThrow(var19, "startTime");
               var7 = CursorUtil.getColumnIndexOrThrow(var19, "endTime");
               var6 = CursorUtil.getColumnIndexOrThrow(var19, "repeatDays");
               var3 = CursorUtil.getColumnIndexOrThrow(var19, "repeatDaysStr");
               var2 = CursorUtil.getColumnIndexOrThrow(var19, "isEnabled");
               var5 = CursorUtil.getColumnIndexOrThrow(var19, "isCommon");
               var20 = new ArrayList(var19.getCount());
            } catch (Throwable var93) {
               var10000 = var93;
               var10001 = false;
               break label679;
            }

            while(true) {
               long var8;
               long var10;
               long var12;
               String var16;
               label674: {
                  label673: {
                     try {
                        if (!var19.moveToNext()) {
                           break label680;
                        }

                        var8 = var19.getLong(var1);
                        var12 = var19.getLong(var4);
                        var10 = var19.getLong(var7);
                        if (var19.isNull(var6)) {
                           break label673;
                        }
                     } catch (Throwable var92) {
                        var10000 = var92;
                        var10001 = false;
                        break;
                     }

                     try {
                        var16 = var19.getString(var6);
                        break label674;
                     } catch (Throwable var88) {
                        var10000 = var88;
                        var10001 = false;
                        break;
                     }
                  }

                  var16 = null;
               }

               String var17;
               label666: {
                  label665: {
                     try {
                        if (!var19.isNull(var3)) {
                           break label665;
                        }
                     } catch (Throwable var91) {
                        var10000 = var91;
                        var10001 = false;
                        break;
                     }

                     var17 = null;
                     break label666;
                  }

                  try {
                     var17 = var19.getString(var3);
                  } catch (Throwable var87) {
                     var10000 = var87;
                     var10001 = false;
                     break;
                  }
               }

               boolean var14;
               label659: {
                  label658: {
                     try {
                        if (var19.getInt(var2) != 0) {
                           break label658;
                        }
                     } catch (Throwable var90) {
                        var10000 = var90;
                        var10001 = false;
                        break;
                     }

                     var14 = false;
                     break label659;
                  }

                  var14 = true;
               }

               boolean var15;
               label652: {
                  label651: {
                     try {
                        if (var19.getInt(var5) != 0) {
                           break label651;
                        }
                     } catch (Throwable var89) {
                        var10000 = var89;
                        var10001 = false;
                        break;
                     }

                     var15 = false;
                     break label652;
                  }

                  var15 = true;
               }

               try {
                  DisturbTimeEntity var21 = new DisturbTimeEntity(var8, var12, var10, var16, var17, var14, var15);
                  var20.add(var21);
               } catch (Throwable var86) {
                  var10000 = var86;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var94 = var10000;
         var19.close();
         var18.release();
         throw var94;
      }

      var19.close();
      var18.release();
      return var20;
   }

   public List<DisturbUserEntity> getAllDisturbUsers() {
      RoomSQLiteQuery var4 = RoomSQLiteQuery.acquire("SELECT * FROM msg_disturb_users", 0);
      this.__db.assertNotSuspendingTransaction();
      Cursor var3 = DBUtil.query(this.__db, var4, false, (CancellationSignal)null);

      ArrayList var5;
      label201: {
         Throwable var10000;
         label200: {
            int var1;
            boolean var10001;
            try {
               var1 = CursorUtil.getColumnIndexOrThrow(var3, "userId");
               var5 = new ArrayList(var3.getCount());
            } catch (Throwable var26) {
               var10000 = var26;
               var10001 = false;
               break label200;
            }

            while(true) {
               String var2;
               label195: {
                  label194: {
                     try {
                        if (!var3.moveToNext()) {
                           break label201;
                        }

                        if (var3.isNull(var1)) {
                           break label194;
                        }
                     } catch (Throwable var25) {
                        var10000 = var25;
                        var10001 = false;
                        break;
                     }

                     try {
                        var2 = var3.getString(var1);
                        break label195;
                     } catch (Throwable var24) {
                        var10000 = var24;
                        var10001 = false;
                        break;
                     }
                  }

                  var2 = null;
               }

               try {
                  DisturbUserEntity var6 = new DisturbUserEntity(var2);
                  var5.add(var6);
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var27 = var10000;
         var3.close();
         var4.release();
         throw var27;
      }

      var3.close();
      var4.release();
      return var5;
   }

   public List<DisturbTimeEntity> getEnabledDisturbTimes() {
      RoomSQLiteQuery var19 = RoomSQLiteQuery.acquire("SELECT * FROM msg_disturb_times WHERE isEnabled = 1", 0);
      this.__db.assertNotSuspendingTransaction();
      Cursor var18 = DBUtil.query(this.__db, var19, false, (CancellationSignal)null);

      ArrayList var20;
      label680: {
         Throwable var10000;
         label679: {
            int var1;
            int var2;
            int var3;
            int var4;
            int var5;
            int var6;
            int var7;
            boolean var10001;
            try {
               var2 = CursorUtil.getColumnIndexOrThrow(var18, "id");
               var7 = CursorUtil.getColumnIndexOrThrow(var18, "startTime");
               var3 = CursorUtil.getColumnIndexOrThrow(var18, "endTime");
               var4 = CursorUtil.getColumnIndexOrThrow(var18, "repeatDays");
               var6 = CursorUtil.getColumnIndexOrThrow(var18, "repeatDaysStr");
               var5 = CursorUtil.getColumnIndexOrThrow(var18, "isEnabled");
               var1 = CursorUtil.getColumnIndexOrThrow(var18, "isCommon");
               var20 = new ArrayList(var18.getCount());
            } catch (Throwable var93) {
               var10000 = var93;
               var10001 = false;
               break label679;
            }

            while(true) {
               long var10;
               long var12;
               long var14;
               String var16;
               label674: {
                  label673: {
                     try {
                        if (!var18.moveToNext()) {
                           break label680;
                        }

                        var12 = var18.getLong(var2);
                        var14 = var18.getLong(var7);
                        var10 = var18.getLong(var3);
                        if (var18.isNull(var4)) {
                           break label673;
                        }
                     } catch (Throwable var92) {
                        var10000 = var92;
                        var10001 = false;
                        break;
                     }

                     try {
                        var16 = var18.getString(var4);
                        break label674;
                     } catch (Throwable var88) {
                        var10000 = var88;
                        var10001 = false;
                        break;
                     }
                  }

                  var16 = null;
               }

               String var17;
               label666: {
                  label665: {
                     try {
                        if (!var18.isNull(var6)) {
                           break label665;
                        }
                     } catch (Throwable var91) {
                        var10000 = var91;
                        var10001 = false;
                        break;
                     }

                     var17 = null;
                     break label666;
                  }

                  try {
                     var17 = var18.getString(var6);
                  } catch (Throwable var87) {
                     var10000 = var87;
                     var10001 = false;
                     break;
                  }
               }

               boolean var8;
               label659: {
                  label658: {
                     try {
                        if (var18.getInt(var5) != 0) {
                           break label658;
                        }
                     } catch (Throwable var90) {
                        var10000 = var90;
                        var10001 = false;
                        break;
                     }

                     var8 = false;
                     break label659;
                  }

                  var8 = true;
               }

               boolean var9;
               label652: {
                  label651: {
                     try {
                        if (var18.getInt(var1) != 0) {
                           break label651;
                        }
                     } catch (Throwable var89) {
                        var10000 = var89;
                        var10001 = false;
                        break;
                     }

                     var9 = false;
                     break label652;
                  }

                  var9 = true;
               }

               try {
                  DisturbTimeEntity var21 = new DisturbTimeEntity(var12, var14, var10, var16, var17, var8, var9);
                  var20.add(var21);
               } catch (Throwable var86) {
                  var10000 = var86;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var94 = var10000;
         var18.close();
         var19.release();
         throw var94;
      }

      var18.close();
      var19.release();
      return var20;
   }

   public DisturbTimeEntity getNewInsertedData() {
      RoomSQLiteQuery var18 = RoomSQLiteQuery.acquire("SELECT * FROM msg_disturb_times WHERE id = (SELECT id FROM msg_disturb_times ORDER BY id DESC LIMIT 1)", 0);
      this.__db.assertNotSuspendingTransaction();
      RoomDatabase var19 = this.__db;
      DisturbTimeEntity var16 = null;
      String var17 = null;
      Cursor var94 = DBUtil.query(var19, var18, false, (CancellationSignal)null);

      label681: {
         Throwable var10000;
         label685: {
            int var1;
            int var2;
            int var3;
            int var4;
            int var5;
            int var6;
            int var7;
            boolean var10001;
            try {
               var3 = CursorUtil.getColumnIndexOrThrow(var94, "id");
               var5 = CursorUtil.getColumnIndexOrThrow(var94, "startTime");
               var2 = CursorUtil.getColumnIndexOrThrow(var94, "endTime");
               var7 = CursorUtil.getColumnIndexOrThrow(var94, "repeatDays");
               var4 = CursorUtil.getColumnIndexOrThrow(var94, "repeatDaysStr");
               var1 = CursorUtil.getColumnIndexOrThrow(var94, "isEnabled");
               var6 = CursorUtil.getColumnIndexOrThrow(var94, "isCommon");
            } catch (Throwable var91) {
               var10000 = var91;
               var10001 = false;
               break label685;
            }

            long var8;
            long var10;
            long var12;
            String var92;
            label676: {
               label675: {
                  try {
                     if (!var94.moveToFirst()) {
                        break label681;
                     }

                     var8 = var94.getLong(var3);
                     var10 = var94.getLong(var5);
                     var12 = var94.getLong(var2);
                     if (var94.isNull(var7)) {
                        break label675;
                     }
                  } catch (Throwable var90) {
                     var10000 = var90;
                     var10001 = false;
                     break label685;
                  }

                  try {
                     var92 = var94.getString(var7);
                     break label676;
                  } catch (Throwable var89) {
                     var10000 = var89;
                     var10001 = false;
                     break label685;
                  }
               }

               var92 = null;
            }

            label666: {
               try {
                  if (var94.isNull(var4)) {
                     break label666;
                  }
               } catch (Throwable var88) {
                  var10000 = var88;
                  var10001 = false;
                  break label685;
               }

               try {
                  var17 = var94.getString(var4);
               } catch (Throwable var87) {
                  var10000 = var87;
                  var10001 = false;
                  break label685;
               }
            }

            boolean var14;
            label658: {
               label657: {
                  try {
                     if (var94.getInt(var1) != 0) {
                        break label657;
                     }
                  } catch (Throwable var86) {
                     var10000 = var86;
                     var10001 = false;
                     break label685;
                  }

                  var14 = false;
                  break label658;
               }

               var14 = true;
            }

            boolean var15;
            label650: {
               label649: {
                  try {
                     if (var94.getInt(var6) == 0) {
                        break label649;
                     }
                  } catch (Throwable var85) {
                     var10000 = var85;
                     var10001 = false;
                     break label685;
                  }

                  var15 = true;
                  break label650;
               }

               var15 = false;
            }

            label643:
            try {
               var16 = new DisturbTimeEntity(var8, var10, var12, var92, var17, var14, var15);
               break label681;
            } catch (Throwable var84) {
               var10000 = var84;
               var10001 = false;
               break label643;
            }
         }

         Throwable var93 = var10000;
         var94.close();
         var18.release();
         throw var93;
      }

      var94.close();
      var18.release();
      return var16;
   }

   public void insertDisturbTime(DisturbTimeEntity var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__insertionAdapterOfDisturbTimeEntity.insert(var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }

   public void insertOrUpdateDisturbUser(DisturbUserEntity var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__insertionAdapterOfDisturbUserEntity.insert(var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }

   public void updateDisturbTime(DisturbTimeEntity var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__updateAdapterOfDisturbTimeEntity.handle(var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }
}
