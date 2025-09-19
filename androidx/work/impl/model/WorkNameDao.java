package androidx.work.impl.model;

import java.util.List;

public interface WorkNameDao {
   List<String> getWorkSpecIdsWithName(String var1);

   void insert(WorkName var1);
}
