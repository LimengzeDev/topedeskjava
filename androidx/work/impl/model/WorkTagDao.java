package androidx.work.impl.model;

import java.util.List;

public interface WorkTagDao {
   List<String> getTagsForWorkSpecId(String var1);

   List<String> getWorkSpecIdsWithTag(String var1);

   void insert(WorkTag var1);
}
