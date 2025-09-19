package com.lzy.okgo.db;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.cache.CacheEntity;
import java.util.List;

public class CacheManager extends BaseDao<CacheEntity<?>> {
   private CacheManager() {
      super(new DBHelper());
   }

   // $FF: synthetic method
   CacheManager(Object var1) {
      this();
   }

   public static CacheManager getInstance() {
      return CacheManager.CacheManagerHolder.instance;
   }

   public boolean clear() {
      return this.deleteAll();
   }

   public CacheEntity<?> get(String var1) {
      Object var2 = null;
      if (var1 == null) {
         return null;
      } else {
         List var3 = this.query("key=?", new String[]{var1});
         CacheEntity var4 = (CacheEntity)var2;
         if (var3.size() > 0) {
            var4 = (CacheEntity)var3.get(0);
         }

         return var4;
      }
   }

   public <T> CacheEntity<T> get(String var1, Class<T> var2) {
      return this.get(var1);
   }

   public List<CacheEntity<?>> getAll() {
      return this.queryAll();
   }

   public ContentValues getContentValues(CacheEntity<?> var1) {
      return CacheEntity.getContentValues(var1);
   }

   public String getTableName() {
      return "cache";
   }

   public CacheEntity<?> parseCursorToBean(Cursor var1) {
      return CacheEntity.parseCursorToBean(var1);
   }

   public boolean remove(String var1) {
      return var1 == null ? false : this.delete("key=?", new String[]{var1});
   }

   public <T> CacheEntity<T> replace(String var1, CacheEntity<T> var2) {
      var2.setKey(var1);
      this.replace(var2);
      return var2;
   }

   public void unInit() {
   }

   private static class CacheManagerHolder {
      private static final CacheManager instance = new CacheManager();
   }
}
