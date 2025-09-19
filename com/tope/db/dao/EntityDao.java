package com.tope.db.dao;

import androidx.lifecycle.LiveData;
import com.tope.db.core.IDao;
import com.tope.db.tables.Entity;
import java.util.List;
import kotlin.Metadata;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0007\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H'¨\u0006\f"},
   d2 = {"Lcom/tope/db/dao/EntityDao;", "Lcom/tope/db/core/IDao;", "allEntity", "", "Lcom/tope/db/tables/Entity;", "getEntity", "Landroidx/lifecycle/LiveData;", "name", "", "insertEntity", "", "entity", "database_release"},
   k = 1,
   mv = {1, 4, 0}
)
public interface EntityDao extends IDao {
   List<Entity> allEntity();

   LiveData<Entity> getEntity(String var1);

   void insertEntity(Entity var1);
}
