package androidx.room;

import androidx.sqlite.db.SupportSQLiteProgram;
import java.util.ArrayList;
import java.util.List;

final class QueryInterceptorProgram implements SupportSQLiteProgram {
   private List<Object> mBindArgsCache = new ArrayList();

   private void saveArgsToCache(int var1, Object var2) {
      int var3 = var1 - 1;
      if (var3 >= this.mBindArgsCache.size()) {
         for(var1 = this.mBindArgsCache.size(); var1 <= var3; ++var1) {
            this.mBindArgsCache.add((Object)null);
         }
      }

      this.mBindArgsCache.set(var3, var2);
   }

   public void bindBlob(int var1, byte[] var2) {
      this.saveArgsToCache(var1, var2);
   }

   public void bindDouble(int var1, double var2) {
      this.saveArgsToCache(var1, var2);
   }

   public void bindLong(int var1, long var2) {
      this.saveArgsToCache(var1, var2);
   }

   public void bindNull(int var1) {
      this.saveArgsToCache(var1, (Object)null);
   }

   public void bindString(int var1, String var2) {
      this.saveArgsToCache(var1, var2);
   }

   public void clearBindings() {
      this.mBindArgsCache.clear();
   }

   public void close() {
   }

   List<Object> getBindArgs() {
      return this.mBindArgsCache;
   }
}
