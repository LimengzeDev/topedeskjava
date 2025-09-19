package com.tope.db.dao;

import androidx.lifecycle.LiveData;
import com.tope.db.core.IDao;
import com.tope.db.tables.TableSensorsEntity;
import java.util.List;
import kotlin.Metadata;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\n\u001a\u00020\u000bH'J\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eH'J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H'J\u0012\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000eH'¨\u0006\u0012"},
   d2 = {"Lcom/tope/db/dao/SensorsDao;", "Lcom/tope/db/core/IDao;", "all", "", "Lcom/tope/db/tables/TableSensorsEntity;", "delete", "", "entity", "get", "Landroidx/lifecycle/LiveData;", "code", "", "getSensorsLimit", "count", "", "insert", "toBeUploadCount", "size", "database_release"},
   k = 1,
   mv = {1, 4, 0}
)
public interface SensorsDao extends IDao {
   List<TableSensorsEntity> all();

   void delete(List<TableSensorsEntity> var1);

   LiveData<TableSensorsEntity> get(String var1);

   List<TableSensorsEntity> getSensorsLimit(int var1);

   void insert(TableSensorsEntity var1);

   int toBeUploadCount(int var1);

   @Metadata(
      bv = {1, 0, 3},
      k = 3,
      mv = {1, 4, 0}
   )
   public static final class DefaultImpls {
      // $FF: synthetic method
      public static List getSensorsLimit$default(SensorsDao var0, int var1, int var2, Object var3) {
         if (var3 == null) {
            if ((var2 & 1) != 0) {
               var1 = 100;
            }

            return var0.getSensorsLimit(var1);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSensorsLimit");
         }
      }

      // $FF: synthetic method
      public static int toBeUploadCount$default(SensorsDao var0, int var1, int var2, Object var3) {
         if (var3 == null) {
            if ((var2 & 1) != 0) {
               var1 = 100;
            }

            return var0.toBeUploadCount(var1);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toBeUploadCount");
         }
      }
   }
}
