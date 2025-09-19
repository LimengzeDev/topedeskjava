package com.sensorsdata.analytics.android.sdk.data;

import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentAppEndData;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentAppPaused;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentAppStartTime;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFlushDataState;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentLoginId;

public class SensorsDataContentProvider extends ContentProvider {
   private static final int ACTIVITY_START_COUNT = 2;
   private static final int APP_END_DATA = 4;
   private static final int APP_PAUSED_TIME = 5;
   private static final int APP_START_TIME = 3;
   private static final int CHANNEL_PERSISTENT = 8;
   private static final int EVENTS = 1;
   private static final int FIRST_PROCESS_START = 10;
   private static final int FLUSH_DATA = 9;
   private static final int LOGIN_ID = 7;
   private static final int SESSION_INTERVAL_TIME = 6;
   private static UriMatcher uriMatcher = new UriMatcher(-1);
   private ContentResolver contentResolver;
   private SensorsDataDBHelper dbHelper;
   private boolean isDbWritable = true;
   private boolean isFirstProcessStarted = true;
   private int mSessionTime = 30000;
   private PersistentAppEndData persistentAppEndData;
   private PersistentAppPaused persistentAppPaused;
   private PersistentAppStartTime persistentAppStartTime;
   private PersistentFlushDataState persistentFlushDataState;
   private PersistentLoginId persistentLoginId;
   private int startActivityCount = 0;

   private void insert(int var1, Uri var2, ContentValues var3) {
      switch (var1) {
         case 2:
            this.startActivityCount = var3.getAsInteger("activity_started_count");
            break;
         case 3:
            this.persistentAppStartTime.commit(var3.getAsLong("app_start_time"));
            break;
         case 4:
            this.persistentAppEndData.commit(var3.getAsString("app_end_data"));
            break;
         case 5:
            this.persistentAppPaused.commit(var3.getAsLong("app_end_time"));
            break;
         case 6:
            this.mSessionTime = var3.getAsInteger("session_interval_time");
            this.contentResolver.notifyChange(var2, (ContentObserver)null);
            break;
         case 7:
            this.persistentLoginId.commit(var3.getAsString("events_login_id"));
         case 8:
         default:
            break;
         case 9:
            this.persistentFlushDataState.commit(var3.getAsBoolean("sub_process_flush_data"));
            break;
         case 10:
            this.isFirstProcessStarted = var3.getAsBoolean("first_process_start");
      }

   }

   private Uri insertChannelPersistent(Uri var1, ContentValues var2) {
      SQLiteDatabase var4;
      try {
         var4 = this.dbHelper.getWritableDatabase();
      } catch (SQLiteException var5) {
         this.isDbWritable = false;
         SALog.printStackTrace(var5);
         return var1;
      }

      Uri var3 = var1;
      if (var2.containsKey("event_name")) {
         if (!var2.containsKey("result")) {
            var3 = var1;
         } else {
            var3 = ContentUris.withAppendedId(var1, var4.insertWithOnConflict("t_channel", (String)null, var2, 5));
         }
      }

      return var3;
   }

   private Uri insertEvent(Uri var1, ContentValues var2) {
      SQLiteDatabase var4;
      try {
         var4 = this.dbHelper.getWritableDatabase();
      } catch (SQLiteException var5) {
         this.isDbWritable = false;
         SALog.printStackTrace(var5);
         return var1;
      }

      Uri var3 = var1;
      if (var2.containsKey("data")) {
         if (!var2.containsKey("created_at")) {
            var3 = var1;
         } else {
            var3 = ContentUris.withAppendedId(var1, var4.insert("events", "_id", var2));
         }
      }

      return var3;
   }

   private Cursor query(int var1) {
      String var3 = null;
      Object var2;
      switch (var1) {
         case 2:
            var2 = this.startActivityCount;
            var3 = "activity_started_count";
            break;
         case 3:
            var2 = this.persistentAppStartTime.get();
            var3 = "app_start_time";
            break;
         case 4:
            var2 = this.persistentAppEndData.get();
            var3 = "app_end_data";
            break;
         case 5:
            var2 = this.persistentAppPaused.get();
            var3 = "app_end_time";
            break;
         case 6:
            var2 = this.mSessionTime;
            var3 = "session_interval_time";
            break;
         case 7:
            var2 = this.persistentLoginId.get();
            var3 = "events_login_id";
            break;
         case 8:
         default:
            var2 = null;
            break;
         case 9:
            Class var25 = SensorsDataContentProvider.class;
            synchronized(var25){}

            label277: {
               Throwable var10000;
               boolean var10001;
               label270: {
                  label278: {
                     try {
                        if ((Boolean)this.persistentFlushDataState.get()) {
                           var2 = 1;
                           break label278;
                        }
                     } catch (Throwable var23) {
                        var10000 = var23;
                        var10001 = false;
                        break label270;
                     }

                     try {
                        var2 = 0;
                        this.persistentFlushDataState.commit(true);
                     } catch (Throwable var22) {
                        var10000 = var22;
                        var10001 = false;
                        break label270;
                     }
                  }

                  label260:
                  try {
                     break label277;
                  } catch (Throwable var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label260;
                  }
               }

               while(true) {
                  Throwable var24 = var10000;

                  try {
                     throw var24;
                  } catch (Throwable var20) {
                     var10000 = var20;
                     var10001 = false;
                     continue;
                  }
               }
            }

            var3 = "sub_process_flush_data";
            break;
         case 10:
            var2 = Integer.valueOf(this.isFirstProcessStarted);
            var3 = "first_process_start";
      }

      MatrixCursor var26 = new MatrixCursor(new String[]{var3});
      var26.addRow(new Object[]{var2});
      return var26;
   }

   private Cursor queryByTable(String var1, String[] var2, String var3, String[] var4, String var5) {
      Cursor var7;
      try {
         var7 = this.dbHelper.getWritableDatabase().query(var1, var2, var3, var4, (String)null, (String)null, var5);
      } catch (SQLiteException var6) {
         this.isDbWritable = false;
         SALog.printStackTrace(var6);
         var7 = null;
      }

      return var7;
   }

   public int bulkInsert(Uri var1, ContentValues[] var2) {
      boolean var5 = this.isDbWritable;
      int var3 = 0;
      if (!var5) {
         return 0;
      } else {
         Object var7 = null;
         SQLiteDatabase var6 = (SQLiteDatabase)var7;

         int var4;
         SQLiteDatabase var8;
         label672: {
            Throwable var10000;
            label673: {
               boolean var10001;
               label674: {
                  SQLiteException var73;
                  try {
                     try {
                        var8 = this.dbHelper.getWritableDatabase();
                        break label674;
                     } catch (SQLiteException var71) {
                        var73 = var71;
                     }
                  } catch (Throwable var72) {
                     var10000 = var72;
                     var10001 = false;
                     break label673;
                  }

                  var6 = (SQLiteDatabase)var7;

                  try {
                     this.isDbWritable = false;
                  } catch (Throwable var66) {
                     var10000 = var66;
                     var10001 = false;
                     break label673;
                  }

                  var6 = (SQLiteDatabase)var7;

                  try {
                     SALog.printStackTrace(var73);
                     return 0;
                  } catch (Throwable var65) {
                     var10000 = var65;
                     var10001 = false;
                     break label673;
                  }
               }

               var6 = var8;

               try {
                  var8.beginTransaction();
               } catch (Throwable var70) {
                  var10000 = var70;
                  var10001 = false;
                  break label673;
               }

               var6 = var8;

               try {
                  var4 = var2.length;
               } catch (Throwable var69) {
                  var10000 = var69;
                  var10001 = false;
                  break label673;
               }

               for(; var3 < var4; ++var3) {
                  var6 = var8;

                  try {
                     this.insert(var1, var2[var3]);
                  } catch (Throwable var68) {
                     var10000 = var68;
                     var10001 = false;
                     break label673;
                  }
               }

               var6 = var8;

               label641:
               try {
                  var8.setTransactionSuccessful();
                  break label672;
               } catch (Throwable var67) {
                  var10000 = var67;
                  var10001 = false;
                  break label641;
               }
            }

            Throwable var74 = var10000;
            if (var6 != null) {
               var6.endTransaction();
            }

            throw var74;
         }

         if (var8 != null) {
            var8.endTransaction();
         }

         return var4;
      }
   }

   public int delete(Uri param1, String param2, String[] param3) {
      // $FF: Couldn't be decompiled
   }

   public String getType(Uri var1) {
      return null;
   }

   public Uri insert(Uri var1, ContentValues var2) {
      if (this.isDbWritable && var2 != null && var2.size() != 0) {
         Exception var10000;
         label36: {
            boolean var10001;
            int var3;
            try {
               var3 = uriMatcher.match(var1);
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label36;
            }

            if (var3 == 1) {
               try {
                  return this.insertEvent(var1, var2);
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
               }
            } else if (var3 == 8) {
               try {
                  return this.insertChannelPersistent(var1, var2);
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            } else {
               try {
                  this.insert(var3, var1, var2);
                  return var1;
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
               }
            }
         }

         Exception var8 = var10000;
         SALog.printStackTrace(var8);
      }

      return var1;
   }

   public boolean onCreate() {
      // $FF: Couldn't be decompiled
   }

   public Cursor query(Uri var1, String[] var2, String var3, String[] var4, String var5) {
      boolean var7 = this.isDbWritable;
      Object var8 = null;
      if (!var7) {
         return null;
      } else {
         Cursor var13;
         Exception var10000;
         label37: {
            int var6;
            boolean var10001;
            try {
               var6 = uriMatcher.match(var1);
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label37;
            }

            if (var6 == 1) {
               try {
                  var13 = this.queryByTable("events", var2, var3, var4, var5);
                  return var13;
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
               }
            } else if (var6 == 8) {
               try {
                  var13 = this.queryByTable("t_channel", var2, var3, var4, var5);
                  return var13;
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
               }
            } else {
               try {
                  var13 = this.query(var6);
                  return var13;
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
               }
            }
         }

         Exception var14 = var10000;
         SALog.printStackTrace(var14);
         var13 = (Cursor)var8;
         return var13;
      }
   }

   public int update(Uri var1, ContentValues var2, String var3, String[] var4) {
      return 0;
   }
}
