package com.tope.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.tope.db.tables.TableSensorsEntity;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

public final class SensorsDao_Impl implements SensorsDao {
   private final RoomDatabase __db;
   private final EntityDeletionOrUpdateAdapter<TableSensorsEntity> __deletionAdapterOfTableSensorsEntity;
   private final EntityInsertionAdapter<TableSensorsEntity> __insertionAdapterOfTableSensorsEntity;

   public SensorsDao_Impl(RoomDatabase var1) {
      this.__db = var1;
      this.__insertionAdapterOfTableSensorsEntity = new EntityInsertionAdapter<TableSensorsEntity>(this, var1) {
         final SensorsDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, TableSensorsEntity var2) {
            if (var2.getNetworkType() == null) {
               var1.bindNull(1);
            } else {
               var1.bindString(1, var2.getNetworkType());
            }

            if (var2.getApp_id() == null) {
               var1.bindNull(2);
            } else {
               var1.bindString(2, var2.getApp_id());
            }

            if (var2.getApp_name() == null) {
               var1.bindNull(3);
            } else {
               var1.bindString(3, var2.getApp_name());
            }

            if (var2.getApp_version() == null) {
               var1.bindNull(4);
            } else {
               var1.bindString(4, var2.getApp_version());
            }

            if (var2.getDevice_id() == null) {
               var1.bindNull(5);
            } else {
               var1.bindString(5, var2.getDevice_id());
            }

            if (var2.getIsfirstday() == null) {
               var1.bindNull(6);
            } else {
               var1.bindString(6, var2.getIsfirstday());
            }

            if (var2.getLib() == null) {
               var1.bindNull(7);
            } else {
               var1.bindString(7, var2.getLib());
            }

            if (var2.getLib_method() == null) {
               var1.bindNull(8);
            } else {
               var1.bindString(8, var2.getLib_method());
            }

            if (var2.getLib_version() == null) {
               var1.bindNull(9);
            } else {
               var1.bindString(9, var2.getLib_version());
            }

            if (var2.getManufacturer() == null) {
               var1.bindNull(10);
            } else {
               var1.bindString(10, var2.getManufacturer());
            }

            if (var2.getModel() == null) {
               var1.bindNull(11);
            } else {
               var1.bindString(11, var2.getModel());
            }

            if (var2.getOs() == null) {
               var1.bindNull(12);
            } else {
               var1.bindString(12, var2.getOs());
            }

            if (var2.getOs_version() == null) {
               var1.bindNull(13);
            } else {
               var1.bindString(13, var2.getOs_version());
            }

            if (var2.getScreen_height() == null) {
               var1.bindNull(14);
            } else {
               var1.bindString(14, var2.getScreen_height());
            }

            if (var2.getScreen_width() == null) {
               var1.bindNull(15);
            } else {
               var1.bindString(15, var2.getScreen_width());
            }

            if (var2.getTimezone_offset() == null) {
               var1.bindNull(16);
            } else {
               var1.bindString(16, var2.getTimezone_offset());
            }

            if (var2.getWifi() == null) {
               var1.bindNull(17);
            } else {
               var1.bindString(17, var2.getWifi());
            }

            if (var2.getUserId() == null) {
               var1.bindNull(18);
            } else {
               var1.bindString(18, var2.getUserId());
            }

            if (var2.getLongitude() == null) {
               var1.bindNull(19);
            } else {
               var1.bindString(19, var2.getLongitude());
            }

            if (var2.getLatitude() == null) {
               var1.bindNull(20);
            } else {
               var1.bindString(20, var2.getLatitude());
            }

            if (var2.getTime() == null) {
               var1.bindNull(21);
            } else {
               var1.bindString(21, var2.getTime());
            }

            if (var2.getAge() == null) {
               var1.bindNull(22);
            } else {
               var1.bindString(22, var2.getAge());
            }

            if (var2.getStudent_type() == null) {
               var1.bindNull(23);
            } else {
               var1.bindString(23, var2.getStudent_type());
            }

            if (var2.getPad_type() == null) {
               var1.bindNull(24);
            } else {
               var1.bindString(24, var2.getPad_type());
            }

            if (var2.getJson() == null) {
               var1.bindNull(25);
            } else {
               var1.bindString(25, var2.getJson());
            }

            if (var2.getCode() == null) {
               var1.bindNull(26);
            } else {
               var1.bindString(26, var2.getCode());
            }

            var1.bindLong(27, var2.getId());
         }

         public String createQuery() {
            return "INSERT OR REPLACE INTO `sensors_db` (`networkType`,`app_id`,`app_name`,`app_version`,`device_id`,`isfirstday`,`lib`,`lib_method`,`lib_version`,`manufacturer`,`model`,`os`,`os_version`,`screen_height`,`screen_width`,`timezone_offset`,`wifi`,`userId`,`longitude`,`latitude`,`time`,`age`,`student_type`,`pad_type`,`json`,`code`,`id`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,nullif(?, 0))";
         }
      };
      this.__deletionAdapterOfTableSensorsEntity = new EntityDeletionOrUpdateAdapter<TableSensorsEntity>(this, var1) {
         final SensorsDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, TableSensorsEntity var2) {
            var1.bindLong(1, var2.getId());
         }

         public String createQuery() {
            return "DELETE FROM `sensors_db` WHERE `id` = ?";
         }
      };
   }

   public static List<Class<?>> getRequiredConverters() {
      return Collections.emptyList();
   }

   public List<TableSensorsEntity> all() {
      // $FF: Couldn't be decompiled
   }

   public void delete(List<TableSensorsEntity> var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__deletionAdapterOfTableSensorsEntity.handleMultiple(var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }

   public LiveData<TableSensorsEntity> get(String var1) {
      RoomSQLiteQuery var2 = RoomSQLiteQuery.acquire("SELECT * FROM sensors_db WHERE code = ?", 1);
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      InvalidationTracker var3 = this.__db.getInvalidationTracker();
      Callable var4 = new Callable<TableSensorsEntity>(this, var2) {
         final SensorsDao_Impl this$0;
         final RoomSQLiteQuery val$_statement;

         {
            this.this$0 = var1;
            this.val$_statement = var2;
         }

         public TableSensorsEntity call() throws Exception {
            Cursor var32 = DBUtil.query(this.this$0.__db, this.val$_statement, false, (CancellationSignal)null);

            TableSensorsEntity var2896;
            label21002: {
               label21001: {
                  Throwable var10000;
                  label21006: {
                     int var1;
                     int var2;
                     int var4;
                     int var5;
                     int var6;
                     int var7;
                     int var8;
                     int var9;
                     int var10;
                     int var11;
                     int var12;
                     int var13;
                     int var14;
                     int var15;
                     int var16;
                     int var17;
                     boolean var10001;
                     int var18;
                     int var19;
                     int var20;
                     int var21;
                     int var22;
                     int var23;
                     int var24;
                     int var25;
                     int var26;
                     int var27;
                     String var30;
                     label20999: {
                        int var3;
                        label20998: {
                           try {
                              var4 = CursorUtil.getColumnIndexOrThrow(var32, "networkType");
                              var11 = CursorUtil.getColumnIndexOrThrow(var32, "app_id");
                              var14 = CursorUtil.getColumnIndexOrThrow(var32, "app_name");
                              var5 = CursorUtil.getColumnIndexOrThrow(var32, "app_version");
                              var12 = CursorUtil.getColumnIndexOrThrow(var32, "device_id");
                              var27 = CursorUtil.getColumnIndexOrThrow(var32, "isfirstday");
                              var8 = CursorUtil.getColumnIndexOrThrow(var32, "lib");
                              var1 = CursorUtil.getColumnIndexOrThrow(var32, "lib_method");
                              var10 = CursorUtil.getColumnIndexOrThrow(var32, "lib_version");
                              var21 = CursorUtil.getColumnIndexOrThrow(var32, "manufacturer");
                              var6 = CursorUtil.getColumnIndexOrThrow(var32, "model");
                              var25 = CursorUtil.getColumnIndexOrThrow(var32, "os");
                              var9 = CursorUtil.getColumnIndexOrThrow(var32, "os_version");
                              var18 = CursorUtil.getColumnIndexOrThrow(var32, "screen_height");
                              var17 = CursorUtil.getColumnIndexOrThrow(var32, "screen_width");
                              var15 = CursorUtil.getColumnIndexOrThrow(var32, "timezone_offset");
                              var26 = CursorUtil.getColumnIndexOrThrow(var32, "wifi");
                              var20 = CursorUtil.getColumnIndexOrThrow(var32, "userId");
                              var19 = CursorUtil.getColumnIndexOrThrow(var32, "longitude");
                              var23 = CursorUtil.getColumnIndexOrThrow(var32, "latitude");
                              var2 = CursorUtil.getColumnIndexOrThrow(var32, "time");
                              var16 = CursorUtil.getColumnIndexOrThrow(var32, "age");
                              var7 = CursorUtil.getColumnIndexOrThrow(var32, "student_type");
                              var24 = CursorUtil.getColumnIndexOrThrow(var32, "pad_type");
                              var13 = CursorUtil.getColumnIndexOrThrow(var32, "json");
                              var3 = CursorUtil.getColumnIndexOrThrow(var32, "code");
                              var22 = CursorUtil.getColumnIndexOrThrow(var32, "id");
                              if (!var32.moveToFirst()) {
                                 break label21001;
                              }

                              if (!var32.isNull(var3)) {
                                 break label20998;
                              }
                           } catch (Throwable var2894) {
                              var10000 = var2894;
                              var10001 = false;
                              break label21006;
                           }

                           var30 = null;
                           break label20999;
                        }

                        try {
                           var30 = var32.getString(var3);
                        } catch (Throwable var2893) {
                           var10000 = var2893;
                           var10001 = false;
                           break label21006;
                        }
                     }

                     TableSensorsEntity var31;
                     label20987: {
                        label20986: {
                           try {
                              long var28 = var32.getLong(var22);
                              var31 = new TableSensorsEntity(var30, var28);
                              if (!var32.isNull(var4)) {
                                 break label20986;
                              }
                           } catch (Throwable var2892) {
                              var10000 = var2892;
                              var10001 = false;
                              break label21006;
                           }

                           var30 = null;
                           break label20987;
                        }

                        try {
                           var30 = var32.getString(var4);
                        } catch (Throwable var2891) {
                           var10000 = var2891;
                           var10001 = false;
                           break label21006;
                        }
                     }

                     label20978: {
                        label20977: {
                           try {
                              var31.setNetworkType(var30);
                              if (var32.isNull(var11)) {
                                 break label20977;
                              }
                           } catch (Throwable var2890) {
                              var10000 = var2890;
                              var10001 = false;
                              break label21006;
                           }

                           try {
                              var30 = var32.getString(var11);
                              break label20978;
                           } catch (Throwable var2889) {
                              var10000 = var2889;
                              var10001 = false;
                              break label21006;
                           }
                        }

                        var30 = null;
                     }

                     label20969: {
                        label20968: {
                           try {
                              var31.setApp_id(var30);
                              if (!var32.isNull(var14)) {
                                 break label20968;
                              }
                           } catch (Throwable var2888) {
                              var10000 = var2888;
                              var10001 = false;
                              break label21006;
                           }

                           var30 = null;
                           break label20969;
                        }

                        try {
                           var30 = var32.getString(var14);
                        } catch (Throwable var2887) {
                           var10000 = var2887;
                           var10001 = false;
                           break label21006;
                        }
                     }

                     label20960: {
                        label20959: {
                           try {
                              var31.setApp_name(var30);
                              if (var32.isNull(var5)) {
                                 break label20959;
                              }
                           } catch (Throwable var2886) {
                              var10000 = var2886;
                              var10001 = false;
                              break label21006;
                           }

                           try {
                              var30 = var32.getString(var5);
                              break label20960;
                           } catch (Throwable var2885) {
                              var10000 = var2885;
                              var10001 = false;
                              break label21006;
                           }
                        }

                        var30 = null;
                     }

                     label20951: {
                        label20950: {
                           try {
                              var31.setApp_version(var30);
                              if (!var32.isNull(var12)) {
                                 break label20950;
                              }
                           } catch (Throwable var2884) {
                              var10000 = var2884;
                              var10001 = false;
                              break label21006;
                           }

                           var30 = null;
                           break label20951;
                        }

                        try {
                           var30 = var32.getString(var12);
                        } catch (Throwable var2883) {
                           var10000 = var2883;
                           var10001 = false;
                           break label21006;
                        }
                     }

                     label20942: {
                        label20941: {
                           try {
                              var31.setDevice_id(var30);
                              if (var32.isNull(var27)) {
                                 break label20941;
                              }
                           } catch (Throwable var2882) {
                              var10000 = var2882;
                              var10001 = false;
                              break label21006;
                           }

                           try {
                              var30 = var32.getString(var27);
                              break label20942;
                           } catch (Throwable var2881) {
                              var10000 = var2881;
                              var10001 = false;
                              break label21006;
                           }
                        }

                        var30 = null;
                     }

                     label20933: {
                        label20932: {
                           try {
                              var31.setIsfirstday(var30);
                              if (var32.isNull(var8)) {
                                 break label20932;
                              }
                           } catch (Throwable var2880) {
                              var10000 = var2880;
                              var10001 = false;
                              break label21006;
                           }

                           try {
                              var30 = var32.getString(var8);
                              break label20933;
                           } catch (Throwable var2879) {
                              var10000 = var2879;
                              var10001 = false;
                              break label21006;
                           }
                        }

                        var30 = null;
                     }

                     label20924: {
                        label20923: {
                           try {
                              var31.setLib(var30);
                              if (!var32.isNull(var1)) {
                                 break label20923;
                              }
                           } catch (Throwable var2878) {
                              var10000 = var2878;
                              var10001 = false;
                              break label21006;
                           }

                           var30 = null;
                           break label20924;
                        }

                        try {
                           var30 = var32.getString(var1);
                        } catch (Throwable var2877) {
                           var10000 = var2877;
                           var10001 = false;
                           break label21006;
                        }
                     }

                     label20915: {
                        label20914: {
                           try {
                              var31.setLib_method(var30);
                              if (!var32.isNull(var10)) {
                                 break label20914;
                              }
                           } catch (Throwable var2876) {
                              var10000 = var2876;
                              var10001 = false;
                              break label21006;
                           }

                           var30 = null;
                           break label20915;
                        }

                        try {
                           var30 = var32.getString(var10);
                        } catch (Throwable var2875) {
                           var10000 = var2875;
                           var10001 = false;
                           break label21006;
                        }
                     }

                     label20906: {
                        label20905: {
                           try {
                              var31.setLib_version(var30);
                              if (var32.isNull(var21)) {
                                 break label20905;
                              }
                           } catch (Throwable var2874) {
                              var10000 = var2874;
                              var10001 = false;
                              break label21006;
                           }

                           try {
                              var30 = var32.getString(var21);
                              break label20906;
                           } catch (Throwable var2873) {
                              var10000 = var2873;
                              var10001 = false;
                              break label21006;
                           }
                        }

                        var30 = null;
                     }

                     label20897: {
                        label20896: {
                           try {
                              var31.setManufacturer(var30);
                              if (var32.isNull(var6)) {
                                 break label20896;
                              }
                           } catch (Throwable var2872) {
                              var10000 = var2872;
                              var10001 = false;
                              break label21006;
                           }

                           try {
                              var30 = var32.getString(var6);
                              break label20897;
                           } catch (Throwable var2871) {
                              var10000 = var2871;
                              var10001 = false;
                              break label21006;
                           }
                        }

                        var30 = null;
                     }

                     label20888: {
                        label20887: {
                           try {
                              var31.setModel(var30);
                              if (!var32.isNull(var25)) {
                                 break label20887;
                              }
                           } catch (Throwable var2870) {
                              var10000 = var2870;
                              var10001 = false;
                              break label21006;
                           }

                           var30 = null;
                           break label20888;
                        }

                        try {
                           var30 = var32.getString(var25);
                        } catch (Throwable var2869) {
                           var10000 = var2869;
                           var10001 = false;
                           break label21006;
                        }
                     }

                     label20879: {
                        label20878: {
                           try {
                              var31.setOs(var30);
                              if (!var32.isNull(var9)) {
                                 break label20878;
                              }
                           } catch (Throwable var2868) {
                              var10000 = var2868;
                              var10001 = false;
                              break label21006;
                           }

                           var30 = null;
                           break label20879;
                        }

                        try {
                           var30 = var32.getString(var9);
                        } catch (Throwable var2867) {
                           var10000 = var2867;
                           var10001 = false;
                           break label21006;
                        }
                     }

                     label20870: {
                        label20869: {
                           try {
                              var31.setOs_version(var30);
                              if (!var32.isNull(var18)) {
                                 break label20869;
                              }
                           } catch (Throwable var2866) {
                              var10000 = var2866;
                              var10001 = false;
                              break label21006;
                           }

                           var30 = null;
                           break label20870;
                        }

                        try {
                           var30 = var32.getString(var18);
                        } catch (Throwable var2865) {
                           var10000 = var2865;
                           var10001 = false;
                           break label21006;
                        }
                     }

                     label20861: {
                        label20860: {
                           try {
                              var31.setScreen_height(var30);
                              if (var32.isNull(var17)) {
                                 break label20860;
                              }
                           } catch (Throwable var2864) {
                              var10000 = var2864;
                              var10001 = false;
                              break label21006;
                           }

                           try {
                              var30 = var32.getString(var17);
                              break label20861;
                           } catch (Throwable var2863) {
                              var10000 = var2863;
                              var10001 = false;
                              break label21006;
                           }
                        }

                        var30 = null;
                     }

                     label20852: {
                        label20851: {
                           try {
                              var31.setScreen_width(var30);
                              if (var32.isNull(var15)) {
                                 break label20851;
                              }
                           } catch (Throwable var2862) {
                              var10000 = var2862;
                              var10001 = false;
                              break label21006;
                           }

                           try {
                              var30 = var32.getString(var15);
                              break label20852;
                           } catch (Throwable var2861) {
                              var10000 = var2861;
                              var10001 = false;
                              break label21006;
                           }
                        }

                        var30 = null;
                     }

                     label20843: {
                        label20842: {
                           try {
                              var31.setTimezone_offset(var30);
                              if (!var32.isNull(var26)) {
                                 break label20842;
                              }
                           } catch (Throwable var2860) {
                              var10000 = var2860;
                              var10001 = false;
                              break label21006;
                           }

                           var30 = null;
                           break label20843;
                        }

                        try {
                           var30 = var32.getString(var26);
                        } catch (Throwable var2859) {
                           var10000 = var2859;
                           var10001 = false;
                           break label21006;
                        }
                     }

                     label20834: {
                        label20833: {
                           try {
                              var31.setWifi(var30);
                              if (var32.isNull(var20)) {
                                 break label20833;
                              }
                           } catch (Throwable var2858) {
                              var10000 = var2858;
                              var10001 = false;
                              break label21006;
                           }

                           try {
                              var30 = var32.getString(var20);
                              break label20834;
                           } catch (Throwable var2857) {
                              var10000 = var2857;
                              var10001 = false;
                              break label21006;
                           }
                        }

                        var30 = null;
                     }

                     label20825: {
                        label20824: {
                           try {
                              var31.setUserId(var30);
                              if (!var32.isNull(var19)) {
                                 break label20824;
                              }
                           } catch (Throwable var2856) {
                              var10000 = var2856;
                              var10001 = false;
                              break label21006;
                           }

                           var30 = null;
                           break label20825;
                        }

                        try {
                           var30 = var32.getString(var19);
                        } catch (Throwable var2855) {
                           var10000 = var2855;
                           var10001 = false;
                           break label21006;
                        }
                     }

                     label20816: {
                        label20815: {
                           try {
                              var31.setLongitude(var30);
                              if (var32.isNull(var23)) {
                                 break label20815;
                              }
                           } catch (Throwable var2854) {
                              var10000 = var2854;
                              var10001 = false;
                              break label21006;
                           }

                           try {
                              var30 = var32.getString(var23);
                              break label20816;
                           } catch (Throwable var2853) {
                              var10000 = var2853;
                              var10001 = false;
                              break label21006;
                           }
                        }

                        var30 = null;
                     }

                     label20807: {
                        label20806: {
                           try {
                              var31.setLatitude(var30);
                              if (!var32.isNull(var2)) {
                                 break label20806;
                              }
                           } catch (Throwable var2852) {
                              var10000 = var2852;
                              var10001 = false;
                              break label21006;
                           }

                           var30 = null;
                           break label20807;
                        }

                        try {
                           var30 = var32.getString(var2);
                        } catch (Throwable var2851) {
                           var10000 = var2851;
                           var10001 = false;
                           break label21006;
                        }
                     }

                     label20798: {
                        label20797: {
                           try {
                              var31.setTime(var30);
                              if (var32.isNull(var16)) {
                                 break label20797;
                              }
                           } catch (Throwable var2850) {
                              var10000 = var2850;
                              var10001 = false;
                              break label21006;
                           }

                           try {
                              var30 = var32.getString(var16);
                              break label20798;
                           } catch (Throwable var2849) {
                              var10000 = var2849;
                              var10001 = false;
                              break label21006;
                           }
                        }

                        var30 = null;
                     }

                     label20789: {
                        label20788: {
                           try {
                              var31.setAge(var30);
                              if (var32.isNull(var7)) {
                                 break label20788;
                              }
                           } catch (Throwable var2848) {
                              var10000 = var2848;
                              var10001 = false;
                              break label21006;
                           }

                           try {
                              var30 = var32.getString(var7);
                              break label20789;
                           } catch (Throwable var2847) {
                              var10000 = var2847;
                              var10001 = false;
                              break label21006;
                           }
                        }

                        var30 = null;
                     }

                     label20780: {
                        label20779: {
                           try {
                              var31.setStudent_type(var30);
                              if (!var32.isNull(var24)) {
                                 break label20779;
                              }
                           } catch (Throwable var2846) {
                              var10000 = var2846;
                              var10001 = false;
                              break label21006;
                           }

                           var30 = null;
                           break label20780;
                        }

                        try {
                           var30 = var32.getString(var24);
                        } catch (Throwable var2845) {
                           var10000 = var2845;
                           var10001 = false;
                           break label21006;
                        }
                     }

                     label20771: {
                        label20770: {
                           try {
                              var31.setPad_type(var30);
                              if (!var32.isNull(var13)) {
                                 break label20770;
                              }
                           } catch (Throwable var2844) {
                              var10000 = var2844;
                              var10001 = false;
                              break label21006;
                           }

                           var30 = null;
                           break label20771;
                        }

                        try {
                           var30 = var32.getString(var13);
                        } catch (Throwable var2843) {
                           var10000 = var2843;
                           var10001 = false;
                           break label21006;
                        }
                     }

                     try {
                        var31.setJson(var30);
                     } catch (Throwable var2842) {
                        var10000 = var2842;
                        var10001 = false;
                        break label21006;
                     }

                     var2896 = var31;
                     break label21002;
                  }

                  Throwable var2895 = var10000;
                  var32.close();
                  throw var2895;
               }

               var2896 = null;
            }

            var32.close();
            return var2896;
         }

         protected void finalize() {
            this.val$_statement.release();
         }
      };
      return var3.createLiveData(new String[]{"sensors_db"}, false, var4);
   }

   public List<TableSensorsEntity> getSensorsLimit(int param1) {
      // $FF: Couldn't be decompiled
   }

   public void insert(TableSensorsEntity var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__insertionAdapterOfTableSensorsEntity.insert(var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }

   public int toBeUploadCount(int var1) {
      RoomSQLiteQuery var2 = RoomSQLiteQuery.acquire("SELECT count(*) FROM sensors_db order by id asc LIMIT ? ", 1);
      var2.bindLong(1, (long)var1);
      this.__db.assertNotSuspendingTransaction();
      RoomDatabase var3 = this.__db;
      var1 = 0;
      Cursor var4 = DBUtil.query(var3, var2, false, (CancellationSignal)null);

      try {
         if (var4.moveToFirst()) {
            var1 = var4.getInt(0);
         }
      } finally {
         var4.close();
         var2.release();
      }

      return var1;
   }
}
