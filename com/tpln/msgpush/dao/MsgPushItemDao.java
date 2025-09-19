package com.tpln.msgpush.dao;

import com.tpln.msgpush.entity.MsgPushItemEntity;
import java.util.List;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH'J\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\r2\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0005H'J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH'J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH'J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH'¨\u0006\u0012"},
   d2 = {"Lcom/tpln/msgpush/dao/MsgPushItemDao;", "", "deleteAllMsgPushItems", "", "userId", "", "deleteMsgPushItem", "item", "Lcom/tpln/msgpush/entity/MsgPushItemEntity;", "deleteOldMsg", "threeDaysAgo", "", "getMsgPushItems", "", "getNewInsertedItem", "getRecentMsgPushItems", "insertMsgPushItem", "updateMsgPushItem", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface MsgPushItemDao {
   void deleteAllMsgPushItems();

   void deleteAllMsgPushItems(String var1);

   void deleteMsgPushItem(MsgPushItemEntity var1);

   void deleteOldMsg(long var1);

   List<MsgPushItemEntity> getMsgPushItems(String var1);

   MsgPushItemEntity getNewInsertedItem(String var1);

   List<MsgPushItemEntity> getRecentMsgPushItems(String var1, long var2);

   void insertMsgPushItem(MsgPushItemEntity var1);

   void updateMsgPushItem(MsgPushItemEntity var1);
}
