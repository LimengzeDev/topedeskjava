package androidx.work.impl.model;

import androidx.work.Data;
import java.util.List;

public interface WorkProgressDao {
   void delete(String var1);

   void deleteAll();

   Data getProgressForWorkSpecId(String var1);

   List<Data> getProgressForWorkSpecIds(List<String> var1);

   void insert(WorkProgress var1);
}
