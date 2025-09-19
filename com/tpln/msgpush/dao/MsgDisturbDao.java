package com.tpln.msgpush.dao;

import com.tpln.msgpush.entity.DisturbTimeEntity;
import com.tpln.msgpush.entity.DisturbUserEntity;
import java.util.List;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH'J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH'J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\bH'J\u0010\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0013H'J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H'J\u0010\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0013H'J\n\u0010\u0016\u001a\u0004\u0018\u00010\fH'J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH'J\u0010\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH'J\u0010\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH'¨\u0006\u001a"},
   d2 = {"Lcom/tpln/msgpush/dao/MsgDisturbDao;", "", "countDuplicateTimes", "", "startTime", "", "endTime", "repeatDays", "", "deleteDisturbTime", "", "disturbTime", "Lcom/tpln/msgpush/entity/DisturbTimeEntity;", "deleteDisturbUser", "disturbUser", "Lcom/tpln/msgpush/entity/DisturbUserEntity;", "deleteDisturbUserByUserId", "userId", "getAllDisturbTimes", "", "getAllDisturbUsers", "getEnabledDisturbTimes", "getNewInsertedData", "insertDisturbTime", "insertOrUpdateDisturbUser", "updateDisturbTime", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface MsgDisturbDao {
   int countDuplicateTimes(long var1, long var3, String var5);

   void deleteDisturbTime(DisturbTimeEntity var1);

   void deleteDisturbUser(DisturbUserEntity var1);

   void deleteDisturbUserByUserId(String var1);

   List<DisturbTimeEntity> getAllDisturbTimes();

   List<DisturbUserEntity> getAllDisturbUsers();

   List<DisturbTimeEntity> getEnabledDisturbTimes();

   DisturbTimeEntity getNewInsertedData();

   void insertDisturbTime(DisturbTimeEntity var1);

   void insertOrUpdateDisturbUser(DisturbUserEntity var1);

   void updateDisturbTime(DisturbTimeEntity var1);
}
