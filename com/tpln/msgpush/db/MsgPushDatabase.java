package com.tpln.msgpush.db;

import androidx.room.RoomDatabase;
import com.tpln.msgpush.dao.MsgDisturbDao;
import com.tpln.msgpush.dao.MsgPushItemDao;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"},
   d2 = {"Lcom/tpln/msgpush/db/MsgPushDatabase;", "Landroidx/room/RoomDatabase;", "()V", "getDisturbDao", "Lcom/tpln/msgpush/dao/MsgDisturbDao;", "getMsgPushItemDao", "Lcom/tpln/msgpush/dao/MsgPushItemDao;", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class MsgPushDatabase extends RoomDatabase {
   public abstract MsgDisturbDao getDisturbDao();

   public abstract MsgPushItemDao getMsgPushItemDao();
}
