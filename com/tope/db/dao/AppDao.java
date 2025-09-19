package com.tope.db.dao;

import com.tope.db.core.IDao;
import com.tope.db.tables.ApplicationEntity;
import java.util.List;
import kotlin.Metadata;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH'J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H'J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH'J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\bH'J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u000b\u001a\u00020\fH'J\b\u0010\u000f\u001a\u00020\u0003H'J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0011"},
   d2 = {"Lcom/tope/db/dao/AppDao;", "Lcom/tope/db/core/IDao;", "add", "", "bean", "Lcom/tope/db/tables/ApplicationEntity;", "addAll", "beans", "", "delete", "data", "pakageName", "", "queryAll", "queryReader", "removeAll", "update", "database_release"},
   k = 1,
   mv = {1, 4, 0}
)
public interface AppDao extends IDao {
   void add(ApplicationEntity var1);

   void addAll(List<ApplicationEntity> var1);

   void delete(ApplicationEntity var1);

   void delete(String var1);

   List<ApplicationEntity> queryAll();

   List<ApplicationEntity> queryReader(String var1);

   void removeAll();

   void update(ApplicationEntity var1);
}
