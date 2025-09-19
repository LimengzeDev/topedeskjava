package com.tope.db.comm;

import androidx.collection.LruCache;
import com.tope.db.core.IDao;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002¨\u0006\t"},
   d2 = {"Lcom/tope/db/comm/DaoLruCache;", "Landroidx/collection/LruCache;", "", "Lcom/tope/db/core/IDao;", "()V", "cacheDao", "name", "dao", "getDao", "database_release"},
   k = 1,
   mv = {1, 4, 0}
)
public final class DaoLruCache extends LruCache<String, IDao> {
   public static final DaoLruCache INSTANCE = new DaoLruCache();

   private DaoLruCache() {
      super(10);
   }

   public final IDao cacheDao(String var1, IDao var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "dao");
      if ((IDao)this.get(var1) == null) {
         IDao var3 = (IDao)this.put(var1, var2);
      }

      return var2;
   }

   public final IDao getDao(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return (IDao)this.get(var1);
   }
}
