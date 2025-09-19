package com.tpln.msgpush.dao;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.tpln.msgpush.entity.GameInfo;
import com.tpln.msgpush.entity.MsgPushItemEntity;
import com.tpln.msgpush.entity.NettyInfo;
import com.tpln.msgpush.entity.UserInfo;
import java.util.Collections;
import java.util.List;

public final class MsgPushItemDao_Impl implements MsgPushItemDao {
   private final RoomDatabase __db;
   private final EntityDeletionOrUpdateAdapter<MsgPushItemEntity> __deletionAdapterOfMsgPushItemEntity;
   private final EntityInsertionAdapter<MsgPushItemEntity> __insertionAdapterOfMsgPushItemEntity;
   private final SharedSQLiteStatement __preparedStmtOfDeleteAllMsgPushItems;
   private final SharedSQLiteStatement __preparedStmtOfDeleteAllMsgPushItems_1;
   private final SharedSQLiteStatement __preparedStmtOfDeleteOldMsg;
   private final EntityDeletionOrUpdateAdapter<MsgPushItemEntity> __updateAdapterOfMsgPushItemEntity;

   public MsgPushItemDao_Impl(RoomDatabase var1) {
      this.__db = var1;
      this.__insertionAdapterOfMsgPushItemEntity = new EntityInsertionAdapter<MsgPushItemEntity>(this, var1) {
         final MsgPushItemDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, MsgPushItemEntity var2) {
            var1.bindLong(1, var2.getId());
            if (var2.getSourceAppId() == null) {
               var1.bindNull(2);
            } else {
               var1.bindString(2, var2.getSourceAppId());
            }

            if (var2.getDestAppId() == null) {
               var1.bindNull(3);
            } else {
               var1.bindString(3, var2.getDestAppId());
            }

            var1.bindLong(4, (long)var2.getMsgType());
            var1.bindLong(5, (long)var2.getMsgInnerStatus());
            if (var2.getOpenPackage() == null) {
               var1.bindNull(6);
            } else {
               var1.bindString(6, var2.getOpenPackage());
            }

            var1.bindLong(7, var2.getCreateTime());
            if (var2.getMsgContent() == null) {
               var1.bindNull(8);
            } else {
               var1.bindString(8, var2.getMsgContent());
            }

            UserInfo var3 = var2.getUserInfo();
            if (var3 != null) {
               if (var3.getSourceUserId() == null) {
                  var1.bindNull(9);
               } else {
                  var1.bindString(9, var3.getSourceUserId());
               }

               if (var3.getSourceUserName() == null) {
                  var1.bindNull(10);
               } else {
                  var1.bindString(10, var3.getSourceUserName());
               }

               if (var3.getSourceUserAvatar() == null) {
                  var1.bindNull(11);
               } else {
                  var1.bindString(11, var3.getSourceUserAvatar());
               }

               if (var3.getTargetUserId() == null) {
                  var1.bindNull(12);
               } else {
                  var1.bindString(12, var3.getTargetUserId());
               }

               if (var3.getTargetUserName() == null) {
                  var1.bindNull(13);
               } else {
                  var1.bindString(13, var3.getTargetUserName());
               }

               if (var3.getTargetUserAvatar() == null) {
                  var1.bindNull(14);
               } else {
                  var1.bindString(14, var3.getTargetUserAvatar());
               }
            } else {
               var1.bindNull(9);
               var1.bindNull(10);
               var1.bindNull(11);
               var1.bindNull(12);
               var1.bindNull(13);
               var1.bindNull(14);
            }

            GameInfo var5 = var2.getGameInfo();
            if (var5 != null) {
               if (var5.getGameName() == null) {
                  var1.bindNull(15);
               } else {
                  var1.bindString(15, var5.getGameName());
               }

               if (var5.getGameLevel() == null) {
                  var1.bindNull(16);
               } else {
                  var1.bindString(16, var5.getGameLevel());
               }

               if (var5.getGameId() == null) {
                  var1.bindNull(17);
               } else {
                  var1.bindString(17, var5.getGameId());
               }

               if (var5.getGameType() == null) {
                  var1.bindNull(18);
               } else {
                  var1.bindString(18, var5.getGameType());
               }

               if (var5.getGameTypeName() == null) {
                  var1.bindNull(19);
               } else {
                  var1.bindString(19, var5.getGameTypeName());
               }

               if (var5.getGameCompleteTime() == null) {
                  var1.bindNull(20);
               } else {
                  var1.bindString(20, var5.getGameCompleteTime());
               }

               if (var5.getGameRoomId() == null) {
                  var1.bindNull(21);
               } else {
                  var1.bindString(21, var5.getGameRoomId());
               }

               if (var5.getPromiseTime() == null) {
                  var1.bindNull(22);
               } else {
                  var1.bindLong(22, (long)var5.getPromiseTime());
               }

               if (var5.getTeamType() == null) {
                  var1.bindNull(23);
               } else {
                  var1.bindString(23, var5.getTeamType());
               }
            } else {
               var1.bindNull(15);
               var1.bindNull(16);
               var1.bindNull(17);
               var1.bindNull(18);
               var1.bindNull(19);
               var1.bindNull(20);
               var1.bindNull(21);
               var1.bindNull(22);
               var1.bindNull(23);
            }

            NettyInfo var4 = var2.getNettyInfo();
            if (var4 != null) {
               if (var4.getCluster() == null) {
                  var1.bindNull(24);
               } else {
                  var1.bindString(24, var4.getCluster());
               }

               if (var4.getMessageSource() == null) {
                  var1.bindNull(25);
               } else {
                  var1.bindLong(25, (long)var4.getMessageSource());
               }

               if (var4.getMessageDest() == null) {
                  var1.bindNull(26);
               } else {
                  var1.bindLong(26, (long)var4.getMessageDest());
               }
            } else {
               var1.bindNull(24);
               var1.bindNull(25);
               var1.bindNull(26);
            }

         }

         public String createQuery() {
            return "INSERT OR ABORT INTO `msg_push_items` (`id`,`sourceAppId`,`destAppId`,`msgType`,`msgInnerStatus`,`openPackage`,`createTime`,`msgContent`,`sourceUserId`,`sourceUserName`,`sourceUserAvatar`,`targetUserId`,`targetUserName`,`targetUserAvatar`,`gameName`,`gameLevel`,`gameId`,`gameType`,`gameTypeName`,`gameCompleteTime`,`gameRoomId`,`promiseTime`,`teamType`,`cluster`,`messageSource`,`messageDest`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
         }
      };
      this.__deletionAdapterOfMsgPushItemEntity = new EntityDeletionOrUpdateAdapter<MsgPushItemEntity>(this, var1) {
         final MsgPushItemDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, MsgPushItemEntity var2) {
            var1.bindLong(1, var2.getId());
         }

         public String createQuery() {
            return "DELETE FROM `msg_push_items` WHERE `id` = ?";
         }
      };
      this.__updateAdapterOfMsgPushItemEntity = new EntityDeletionOrUpdateAdapter<MsgPushItemEntity>(this, var1) {
         final MsgPushItemDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, MsgPushItemEntity var2) {
            var1.bindLong(1, var2.getId());
            if (var2.getSourceAppId() == null) {
               var1.bindNull(2);
            } else {
               var1.bindString(2, var2.getSourceAppId());
            }

            if (var2.getDestAppId() == null) {
               var1.bindNull(3);
            } else {
               var1.bindString(3, var2.getDestAppId());
            }

            var1.bindLong(4, (long)var2.getMsgType());
            var1.bindLong(5, (long)var2.getMsgInnerStatus());
            if (var2.getOpenPackage() == null) {
               var1.bindNull(6);
            } else {
               var1.bindString(6, var2.getOpenPackage());
            }

            var1.bindLong(7, var2.getCreateTime());
            if (var2.getMsgContent() == null) {
               var1.bindNull(8);
            } else {
               var1.bindString(8, var2.getMsgContent());
            }

            UserInfo var3 = var2.getUserInfo();
            if (var3 != null) {
               if (var3.getSourceUserId() == null) {
                  var1.bindNull(9);
               } else {
                  var1.bindString(9, var3.getSourceUserId());
               }

               if (var3.getSourceUserName() == null) {
                  var1.bindNull(10);
               } else {
                  var1.bindString(10, var3.getSourceUserName());
               }

               if (var3.getSourceUserAvatar() == null) {
                  var1.bindNull(11);
               } else {
                  var1.bindString(11, var3.getSourceUserAvatar());
               }

               if (var3.getTargetUserId() == null) {
                  var1.bindNull(12);
               } else {
                  var1.bindString(12, var3.getTargetUserId());
               }

               if (var3.getTargetUserName() == null) {
                  var1.bindNull(13);
               } else {
                  var1.bindString(13, var3.getTargetUserName());
               }

               if (var3.getTargetUserAvatar() == null) {
                  var1.bindNull(14);
               } else {
                  var1.bindString(14, var3.getTargetUserAvatar());
               }
            } else {
               var1.bindNull(9);
               var1.bindNull(10);
               var1.bindNull(11);
               var1.bindNull(12);
               var1.bindNull(13);
               var1.bindNull(14);
            }

            GameInfo var4 = var2.getGameInfo();
            if (var4 != null) {
               if (var4.getGameName() == null) {
                  var1.bindNull(15);
               } else {
                  var1.bindString(15, var4.getGameName());
               }

               if (var4.getGameLevel() == null) {
                  var1.bindNull(16);
               } else {
                  var1.bindString(16, var4.getGameLevel());
               }

               if (var4.getGameId() == null) {
                  var1.bindNull(17);
               } else {
                  var1.bindString(17, var4.getGameId());
               }

               if (var4.getGameType() == null) {
                  var1.bindNull(18);
               } else {
                  var1.bindString(18, var4.getGameType());
               }

               if (var4.getGameTypeName() == null) {
                  var1.bindNull(19);
               } else {
                  var1.bindString(19, var4.getGameTypeName());
               }

               if (var4.getGameCompleteTime() == null) {
                  var1.bindNull(20);
               } else {
                  var1.bindString(20, var4.getGameCompleteTime());
               }

               if (var4.getGameRoomId() == null) {
                  var1.bindNull(21);
               } else {
                  var1.bindString(21, var4.getGameRoomId());
               }

               if (var4.getPromiseTime() == null) {
                  var1.bindNull(22);
               } else {
                  var1.bindLong(22, (long)var4.getPromiseTime());
               }

               if (var4.getTeamType() == null) {
                  var1.bindNull(23);
               } else {
                  var1.bindString(23, var4.getTeamType());
               }
            } else {
               var1.bindNull(15);
               var1.bindNull(16);
               var1.bindNull(17);
               var1.bindNull(18);
               var1.bindNull(19);
               var1.bindNull(20);
               var1.bindNull(21);
               var1.bindNull(22);
               var1.bindNull(23);
            }

            NettyInfo var5 = var2.getNettyInfo();
            if (var5 != null) {
               if (var5.getCluster() == null) {
                  var1.bindNull(24);
               } else {
                  var1.bindString(24, var5.getCluster());
               }

               if (var5.getMessageSource() == null) {
                  var1.bindNull(25);
               } else {
                  var1.bindLong(25, (long)var5.getMessageSource());
               }

               if (var5.getMessageDest() == null) {
                  var1.bindNull(26);
               } else {
                  var1.bindLong(26, (long)var5.getMessageDest());
               }
            } else {
               var1.bindNull(24);
               var1.bindNull(25);
               var1.bindNull(26);
            }

            var1.bindLong(27, var2.getId());
         }

         public String createQuery() {
            return "UPDATE OR ABORT `msg_push_items` SET `id` = ?,`sourceAppId` = ?,`destAppId` = ?,`msgType` = ?,`msgInnerStatus` = ?,`openPackage` = ?,`createTime` = ?,`msgContent` = ?,`sourceUserId` = ?,`sourceUserName` = ?,`sourceUserAvatar` = ?,`targetUserId` = ?,`targetUserName` = ?,`targetUserAvatar` = ?,`gameName` = ?,`gameLevel` = ?,`gameId` = ?,`gameType` = ?,`gameTypeName` = ?,`gameCompleteTime` = ?,`gameRoomId` = ?,`promiseTime` = ?,`teamType` = ?,`cluster` = ?,`messageSource` = ?,`messageDest` = ? WHERE `id` = ?";
         }
      };
      this.__preparedStmtOfDeleteAllMsgPushItems = new SharedSQLiteStatement(this, var1) {
         final MsgPushItemDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "DELETE FROM msg_push_items";
         }
      };
      this.__preparedStmtOfDeleteAllMsgPushItems_1 = new SharedSQLiteStatement(this, var1) {
         final MsgPushItemDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "DELETE FROM msg_push_items WHERE targetUserId = ?";
         }
      };
      this.__preparedStmtOfDeleteOldMsg = new SharedSQLiteStatement(this, var1) {
         final MsgPushItemDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "DELETE FROM msg_push_items WHERE createTime < ?";
         }
      };
   }

   public static List<Class<?>> getRequiredConverters() {
      return Collections.emptyList();
   }

   public void deleteAllMsgPushItems() {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var1 = this.__preparedStmtOfDeleteAllMsgPushItems.acquire();
      this.__db.beginTransaction();

      try {
         var1.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
         this.__preparedStmtOfDeleteAllMsgPushItems.release(var1);
      }

   }

   public void deleteAllMsgPushItems(String var1) {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var2 = this.__preparedStmtOfDeleteAllMsgPushItems_1.acquire();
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
         this.__preparedStmtOfDeleteAllMsgPushItems_1.release(var2);
      }

   }

   public void deleteMsgPushItem(MsgPushItemEntity var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__deletionAdapterOfMsgPushItemEntity.handle(var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }

   public void deleteOldMsg(long var1) {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var4 = this.__preparedStmtOfDeleteOldMsg.acquire();
      var4.bindLong(1, var1);
      this.__db.beginTransaction();

      try {
         var4.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
         this.__preparedStmtOfDeleteOldMsg.release(var4);
      }

   }

   public List<MsgPushItemEntity> getMsgPushItems(String param1) {
      // $FF: Couldn't be decompiled
   }

   public MsgPushItemEntity getNewInsertedItem(String param1) {
      // $FF: Couldn't be decompiled
   }

   public List<MsgPushItemEntity> getRecentMsgPushItems(String param1, long param2) {
      // $FF: Couldn't be decompiled
   }

   public void insertMsgPushItem(MsgPushItemEntity var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__insertionAdapterOfMsgPushItemEntity.insert(var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }

   public void updateMsgPushItem(MsgPushItemEntity var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__updateAdapterOfMsgPushItemEntity.handle(var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }
}
