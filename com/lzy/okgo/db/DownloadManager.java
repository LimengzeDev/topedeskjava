package com.lzy.okgo.db;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.model.Progress;
import java.util.List;

public class DownloadManager extends BaseDao<Progress> {
   private DownloadManager() {
      super(new DBHelper());
   }

   // $FF: synthetic method
   DownloadManager(Object var1) {
      this();
   }

   public static DownloadManager getInstance() {
      return DownloadManager.DownloadManagerHolder.instance;
   }

   public boolean clear() {
      return this.deleteAll();
   }

   public void delete(String var1) {
      this.delete("tag=?", new String[]{var1});
   }

   public Progress get(String var1) {
      return (Progress)this.queryOne("tag=?", new String[]{var1});
   }

   public List<Progress> getAll() {
      return this.query((String[])null, (String)null, (String[])null, (String)null, (String)null, "date ASC", (String)null);
   }

   public ContentValues getContentValues(Progress var1) {
      return Progress.buildContentValues(var1);
   }

   public List<Progress> getDownloading() {
      return this.query((String[])null, "status not in(?)", new String[]{"5"}, (String)null, (String)null, "date ASC", (String)null);
   }

   public List<Progress> getFinished() {
      return this.query((String[])null, "status=?", new String[]{"5"}, (String)null, (String)null, "date ASC", (String)null);
   }

   public String getTableName() {
      return "download";
   }

   public Progress parseCursorToBean(Cursor var1) {
      return Progress.parseCursorToBean(var1);
   }

   public void unInit() {
   }

   public boolean update(ContentValues var1, String var2) {
      return this.update(var1, "tag=?", new String[]{var2});
   }

   public boolean update(Progress var1) {
      return this.update(var1, "tag=?", new String[]{var1.tag});
   }

   private static class DownloadManagerHolder {
      private static final DownloadManager instance = new DownloadManager();
   }
}
