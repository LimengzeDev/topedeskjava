package com.liulishuo.filedownloader.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.SparseArray;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SqliteDatabaseImpl implements FileDownloadDatabase {
   public static final String CONNECTION_TABLE_NAME = "filedownloaderConnection";
   public static final String TABLE_NAME = "filedownloader";
   private final SQLiteDatabase db = (new SqliteDatabaseOpenHelper(FileDownloadHelper.getAppContext())).getWritableDatabase();

   private static FileDownloadModel createFromCursor(Cursor var0) {
      FileDownloadModel var4 = new FileDownloadModel();
      var4.setId(var0.getInt(var0.getColumnIndex("_id")));
      var4.setUrl(var0.getString(var0.getColumnIndex("url")));
      String var3 = var0.getString(var0.getColumnIndex("path"));
      short var1 = var0.getShort(var0.getColumnIndex("pathAsDirectory"));
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      var4.setPath(var3, var2);
      var4.setStatus((byte)var0.getShort(var0.getColumnIndex("status")));
      var4.setSoFar(var0.getLong(var0.getColumnIndex("sofar")));
      var4.setTotal(var0.getLong(var0.getColumnIndex("total")));
      var4.setErrMsg(var0.getString(var0.getColumnIndex("errMsg")));
      var4.setETag(var0.getString(var0.getColumnIndex("etag")));
      var4.setFilename(var0.getString(var0.getColumnIndex("filename")));
      var4.setConnectionCount(var0.getInt(var0.getColumnIndex("connectionCount")));
      return var4;
   }

   public static Maker createMaker() {
      return new Maker();
   }

   private void update(int var1, ContentValues var2) {
      this.db.update("filedownloader", var2, "_id = ? ", new String[]{String.valueOf(var1)});
   }

   public void clear() {
      this.db.delete("filedownloader", (String)null, (String[])null);
      this.db.delete("filedownloaderConnection", (String)null, (String[])null);
   }

   public FileDownloadModel find(int param1) {
      // $FF: Couldn't be decompiled
   }

   public List<ConnectionModel> findConnectionModel(int var1) {
      ArrayList var4 = new ArrayList();
      Cursor var2 = null;

      Cursor var3;
      label913: {
         Throwable var10000;
         label908: {
            boolean var10001;
            try {
               var3 = this.db.rawQuery(FileDownloadUtils.formatString("SELECT * FROM %s WHERE %s = ?", "filedownloaderConnection", "id"), new String[]{Integer.toString(var1)});
            } catch (Throwable var115) {
               var10000 = var115;
               var10001 = false;
               break label908;
            }

            while(true) {
               var2 = var3;

               try {
                  if (!var3.moveToNext()) {
                     break label913;
                  }
               } catch (Throwable var114) {
                  var10000 = var114;
                  var10001 = false;
                  break;
               }

               var2 = var3;

               ConnectionModel var5;
               try {
                  var5 = new ConnectionModel;
               } catch (Throwable var113) {
                  var10000 = var113;
                  var10001 = false;
                  break;
               }

               var2 = var3;

               try {
                  var5.<init>();
               } catch (Throwable var112) {
                  var10000 = var112;
                  var10001 = false;
                  break;
               }

               var2 = var3;

               try {
                  var5.setId(var1);
               } catch (Throwable var111) {
                  var10000 = var111;
                  var10001 = false;
                  break;
               }

               var2 = var3;

               try {
                  var5.setIndex(var3.getInt(var3.getColumnIndex("connectionIndex")));
               } catch (Throwable var110) {
                  var10000 = var110;
                  var10001 = false;
                  break;
               }

               var2 = var3;

               try {
                  var5.setStartOffset(var3.getLong(var3.getColumnIndex("startOffset")));
               } catch (Throwable var109) {
                  var10000 = var109;
                  var10001 = false;
                  break;
               }

               var2 = var3;

               try {
                  var5.setCurrentOffset(var3.getLong(var3.getColumnIndex("currentOffset")));
               } catch (Throwable var108) {
                  var10000 = var108;
                  var10001 = false;
                  break;
               }

               var2 = var3;

               try {
                  var5.setEndOffset(var3.getLong(var3.getColumnIndex("endOffset")));
               } catch (Throwable var107) {
                  var10000 = var107;
                  var10001 = false;
                  break;
               }

               var2 = var3;

               try {
                  var4.add(var5);
               } catch (Throwable var106) {
                  var10000 = var106;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var116 = var10000;
         if (var2 != null) {
            var2.close();
         }

         throw var116;
      }

      if (var3 != null) {
         var3.close();
      }

      return var4;
   }

   public void insert(FileDownloadModel var1) {
      this.db.insert("filedownloader", (String)null, var1.toContentValues());
   }

   public void insertConnectionModel(ConnectionModel var1) {
      this.db.insert("filedownloaderConnection", (String)null, var1.toContentValues());
   }

   public FileDownloadDatabase.Maintainer maintainer() {
      return new Maintainer(this);
   }

   public FileDownloadDatabase.Maintainer maintainer(SparseArray<FileDownloadModel> var1, SparseArray<List<ConnectionModel>> var2) {
      return new Maintainer(this, var1, var2);
   }

   public void onTaskStart(int var1) {
   }

   public boolean remove(int var1) {
      SQLiteDatabase var3 = this.db;
      boolean var2 = true;
      if (var3.delete("filedownloader", "_id = ?", new String[]{String.valueOf(var1)}) == 0) {
         var2 = false;
      }

      return var2;
   }

   public void removeConnections(int var1) {
      SQLiteDatabase var2 = this.db;
      StringBuilder var3 = new StringBuilder();
      var3.append("DELETE FROM filedownloaderConnection WHERE id = ");
      var3.append(var1);
      var2.execSQL(var3.toString());
   }

   public void update(FileDownloadModel var1) {
      if (var1 == null) {
         FileDownloadLog.w(this, "update but model == null!");
      } else {
         if (this.find(var1.getId()) != null) {
            ContentValues var2 = var1.toContentValues();
            this.db.update("filedownloader", var2, "_id = ? ", new String[]{String.valueOf(var1.getId())});
         } else {
            this.insert(var1);
         }

      }
   }

   public void updateCompleted(int var1, long var2) {
      this.remove(var1);
   }

   public void updateConnected(int var1, long var2, String var4, String var5) {
      ContentValues var6 = new ContentValues();
      var6.put("status", (byte)2);
      var6.put("total", var2);
      var6.put("etag", var4);
      var6.put("filename", var5);
      this.update(var1, var6);
   }

   public void updateConnectionCount(int var1, int var2) {
      ContentValues var3 = new ContentValues();
      var3.put("connectionCount", var2);
      this.db.update("filedownloader", var3, "_id = ? ", new String[]{Integer.toString(var1)});
   }

   public void updateConnectionModel(int var1, int var2, long var3) {
      ContentValues var5 = new ContentValues();
      var5.put("currentOffset", var3);
      this.db.update("filedownloaderConnection", var5, "id = ? AND connectionIndex = ?", new String[]{Integer.toString(var1), Integer.toString(var2)});
   }

   public void updateError(int var1, Throwable var2, long var3) {
      ContentValues var5 = new ContentValues();
      var5.put("errMsg", var2.toString());
      var5.put("status", (byte)-1);
      var5.put("sofar", var3);
      this.update(var1, var5);
   }

   public void updateOldEtagOverdue(int var1, String var2, long var3, long var5, int var7) {
      ContentValues var8 = new ContentValues();
      var8.put("sofar", var3);
      var8.put("total", var5);
      var8.put("etag", var2);
      var8.put("connectionCount", var7);
      this.update(var1, var8);
   }

   public void updatePause(int var1, long var2) {
      ContentValues var4 = new ContentValues();
      var4.put("status", (byte)-2);
      var4.put("sofar", var2);
      this.update(var1, var4);
   }

   public void updatePending(int var1) {
   }

   public void updateProgress(int var1, long var2) {
      ContentValues var4 = new ContentValues();
      var4.put("status", (byte)3);
      var4.put("sofar", var2);
      this.update(var1, var4);
   }

   public void updateRetry(int var1, Throwable var2) {
      ContentValues var3 = new ContentValues();
      var3.put("errMsg", var2.toString());
      var3.put("status", (byte)5);
      this.update(var1, var3);
   }

   public class Maintainer implements FileDownloadDatabase.Maintainer {
      private final SparseArray<List<ConnectionModel>> connectionModelListMap;
      private MaintainerIterator currentIterator;
      private final SparseArray<FileDownloadModel> downloaderModelMap;
      private final SparseArray<FileDownloadModel> needChangeIdList;
      final SqliteDatabaseImpl this$0;

      Maintainer(SqliteDatabaseImpl var1) {
         this(var1, (SparseArray)null, (SparseArray)null);
      }

      Maintainer(SqliteDatabaseImpl var1, SparseArray var2, SparseArray var3) {
         this.this$0 = var1;
         this.needChangeIdList = new SparseArray();
         this.downloaderModelMap = var2;
         this.connectionModelListMap = var3;
      }

      public void changeFileDownloadModelId(int var1, FileDownloadModel var2) {
         this.needChangeIdList.put(var1, var2);
      }

      public Iterator<FileDownloadModel> iterator() {
         MaintainerIterator var1 = this.this$0.new MaintainerIterator(this.this$0);
         this.currentIterator = var1;
         return var1;
      }

      public void onFinishMaintain() {
         MaintainerIterator var5 = this.currentIterator;
         if (var5 != null) {
            var5.onFinishMaintain();
         }

         int var3 = this.needChangeIdList.size();
         if (var3 >= 0) {
            this.this$0.db.beginTransaction();
            int var2 = 0;
            int var1 = 0;

            while(true) {
               Throwable var10000;
               boolean var10001;
               if (var1 < var3) {
                  label814: {
                     label844: {
                        int var4;
                        List var6;
                        FileDownloadModel var80;
                        try {
                           var4 = this.needChangeIdList.keyAt(var1);
                           var80 = (FileDownloadModel)this.needChangeIdList.get(var4);
                           this.this$0.db.delete("filedownloader", "_id = ?", new String[]{String.valueOf(var4)});
                           this.this$0.db.insert("filedownloader", (String)null, var80.toContentValues());
                           if (var80.getConnectionCount() <= 1) {
                              break label844;
                           }

                           var6 = this.this$0.findConnectionModel(var4);
                           if (var6.size() <= 0) {
                              break label844;
                           }
                        } catch (Throwable var74) {
                           var10000 = var74;
                           var10001 = false;
                           break label814;
                        }

                        Iterator var7;
                        try {
                           this.this$0.db.delete("filedownloaderConnection", "id = ?", new String[]{String.valueOf(var4)});
                           var7 = var6.iterator();
                        } catch (Throwable var72) {
                           var10000 = var72;
                           var10001 = false;
                           break label814;
                        }

                        while(true) {
                           try {
                              if (!var7.hasNext()) {
                                 break;
                              }

                              ConnectionModel var84 = (ConnectionModel)var7.next();
                              var84.setId(var80.getId());
                              this.this$0.db.insert("filedownloaderConnection", (String)null, var84.toContentValues());
                           } catch (Throwable var73) {
                              var10000 = var73;
                              var10001 = false;
                              break label814;
                           }
                        }
                     }

                     ++var1;
                     continue;
                  }
               } else {
                  label845: {
                     SparseArray var81;
                     try {
                        var81 = this.downloaderModelMap;
                     } catch (Throwable var79) {
                        var10000 = var79;
                        var10001 = false;
                        break label845;
                     }

                     if (var81 != null) {
                        label846: {
                           try {
                              if (this.connectionModelListMap == null) {
                                 break label846;
                              }

                              var3 = var81.size();
                           } catch (Throwable var78) {
                              var10000 = var78;
                              var10001 = false;
                              break label845;
                           }

                           for(var1 = var2; var1 < var3; ++var1) {
                              List var82;
                              try {
                                 var2 = ((FileDownloadModel)this.downloaderModelMap.valueAt(var1)).getId();
                                 var82 = this.this$0.findConnectionModel(var2);
                              } catch (Throwable var77) {
                                 var10000 = var77;
                                 var10001 = false;
                                 break label845;
                              }

                              if (var82 != null) {
                                 try {
                                    if (var82.size() > 0) {
                                       this.connectionModelListMap.put(var2, var82);
                                    }
                                 } catch (Throwable var76) {
                                    var10000 = var76;
                                    var10001 = false;
                                    break label845;
                                 }
                              }
                           }
                        }
                     }

                     label816:
                     try {
                        this.this$0.db.setTransactionSuccessful();
                        break;
                     } catch (Throwable var75) {
                        var10000 = var75;
                        var10001 = false;
                        break label816;
                     }
                  }
               }

               Throwable var83 = var10000;
               this.this$0.db.endTransaction();
               throw var83;
            }

            this.this$0.db.endTransaction();
         }
      }

      public void onRefreshedValidData(FileDownloadModel var1) {
         SparseArray var2 = this.downloaderModelMap;
         if (var2 != null) {
            var2.put(var1.getId(), var1);
         }

      }

      public void onRemovedInvalidData(FileDownloadModel var1) {
      }
   }

   class MaintainerIterator implements Iterator<FileDownloadModel> {
      private final Cursor c;
      private int currentId;
      private final List<Integer> needRemoveId;
      final SqliteDatabaseImpl this$0;

      MaintainerIterator(SqliteDatabaseImpl var1) {
         this.this$0 = var1;
         this.needRemoveId = new ArrayList();
         this.c = var1.db.rawQuery("SELECT * FROM filedownloader", (String[])null);
      }

      public boolean hasNext() {
         return this.c.moveToNext();
      }

      public FileDownloadModel next() {
         FileDownloadModel var1 = SqliteDatabaseImpl.createFromCursor(this.c);
         this.currentId = var1.getId();
         return var1;
      }

      void onFinishMaintain() {
         this.c.close();
         if (!this.needRemoveId.isEmpty()) {
            String var1 = TextUtils.join(", ", this.needRemoveId);
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "delete %s", var1);
            }

            this.this$0.db.execSQL(FileDownloadUtils.formatString("DELETE FROM %s WHERE %s IN (%s);", "filedownloader", "_id", var1));
            this.this$0.db.execSQL(FileDownloadUtils.formatString("DELETE FROM %s WHERE %s IN (%s);", "filedownloaderConnection", "id", var1));
         }

      }

      public void remove() {
         this.needRemoveId.add(this.currentId);
      }
   }

   public static class Maker implements FileDownloadHelper.DatabaseCustomMaker {
      public FileDownloadDatabase customMake() {
         return new SqliteDatabaseImpl();
      }
   }
}
