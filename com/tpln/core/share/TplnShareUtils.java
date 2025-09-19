package com.tpln.core.share;

import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.gson.JsonUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0006J\u0018\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\f\u001a\u00020\u0006J\u0006\u0010\u0010\u001a\u00020\u0011JX\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\u0006J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\b\b\u0002\u0010\f\u001a\u00020\u0006J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\f\u001a\u00020\u0006Jp\u0010\u001f\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006!"},
   d2 = {"Lcom/tpln/core/share/TplnShareUtils;", "", "()V", "CONTENT_URI", "Landroid/net/Uri;", "checkJson", "", "appInfoJson", "", "checkUri", "deleteAllData", "", "isSelf", "deleteData", "id", "", "initUri", "", "insertData", "loginInfo", "appInfo", "Lcom/tpln/core/share/AppInfo;", "applicationItem", "pwd", "loginName", "token", "extraJson", "queryAllData", "", "Lcom/tpln/core/share/ShareBean;", "queryData", "updateData", "imei", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TplnShareUtils {
   private static Uri CONTENT_URI;
   public static final TplnShareUtils INSTANCE = new TplnShareUtils();

   private TplnShareUtils() {
   }

   private final boolean checkJson(String var1) {
      boolean var2;
      if (!Intrinsics.areEqual(var1, "") && !JsonUtil.INSTANCE.isJson(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private final boolean checkUri() {
      boolean var1;
      if (CONTENT_URI != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   // $FF: synthetic method
   public static int deleteAllData$default(TplnShareUtils var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      return var0.deleteAllData(var1);
   }

   // $FF: synthetic method
   public static int deleteData$default(TplnShareUtils var0, long var1, boolean var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var3 = true;
      }

      return var0.deleteData(var1, var3);
   }

   // $FF: synthetic method
   public static Uri insertData$default(TplnShareUtils var0, String var1, AppInfo var2, String var3, String var4, String var5, String var6, String var7, boolean var8, int var9, Object var10) {
      if ((var9 & 128) != 0) {
         var8 = true;
      }

      return var0.insertData(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   // $FF: synthetic method
   public static List queryAllData$default(TplnShareUtils var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = false;
      }

      return var0.queryAllData(var1);
   }

   // $FF: synthetic method
   public static ShareBean queryData$default(TplnShareUtils var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = false;
      }

      return var0.queryData(var1);
   }

   // $FF: synthetic method
   public static int updateData$default(TplnShareUtils var0, String var1, AppInfo var2, String var3, String var4, String var5, String var6, String var7, String var8, boolean var9, int var10, Object var11) {
      if ((var10 & 1) != 0) {
         var1 = null;
      }

      if ((var10 & 2) != 0) {
         var2 = null;
      }

      if ((var10 & 4) != 0) {
         var3 = null;
      }

      if ((var10 & 8) != 0) {
         var4 = null;
      }

      if ((var10 & 16) != 0) {
         var5 = null;
      }

      if ((var10 & 32) != 0) {
         var6 = null;
      }

      if ((var10 & 64) != 0) {
         var7 = null;
      }

      if ((var10 & 128) != 0) {
         var8 = null;
      }

      if ((var10 & 256) != 0) {
         var9 = false;
      }

      return var0.updateData(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public final int deleteAllData(boolean var1) {
      if (!this.checkUri()) {
         return -1;
      } else {
         Application var4 = AppManagerKt.getApplication();
         if (var4 != null) {
            Uri var2;
            if (var1) {
               var2 = UriQueryUtils.INSTANCE.getSelfUri((Context)var4);
            } else {
               Uri var3 = CONTENT_URI;
               var2 = var3;
               if (var3 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("CONTENT_URI");
                  var2 = null;
               }
            }

            return var4.getContentResolver().delete(var2, (String)null, (String[])null);
         } else {
            return -1;
         }
      }
   }

   public final int deleteData(long var1, boolean var3) {
      if (!this.checkUri()) {
         return -1;
      } else {
         Application var6 = AppManagerKt.getApplication();
         if (var6 != null) {
            Uri var4;
            if (var3) {
               var4 = UriQueryUtils.INSTANCE.getSelfUri((Context)var6);
            } else {
               Uri var5 = CONTENT_URI;
               var4 = var5;
               if (var5 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("CONTENT_URI");
                  var4 = null;
               }
            }

            var4 = ContentUris.withAppendedId(var4, var1);
            Intrinsics.checkNotNullExpressionValue(var4, "withAppendedId(commonUri, id)");
            return var6.getContentResolver().delete(var4, (String)null, (String[])null);
         } else {
            return -1;
         }
      }
   }

   public final void initUri() {
      int var1 = 0;
      Cursor var3 = null;

      Uri var2;
      Uri var4;
      StringBuilder var8;
      for(var2 = null; var3 == null && var1 < 4; var2 = var4) {
         Cursor var7;
         label30: {
            var4 = UriQueryUtils.INSTANCE.getUsefulUri(var1);
            Application var5 = AppManagerKt.getApplication();
            if (var5 != null) {
               ContentResolver var6 = var5.getContentResolver();
               if (var6 != null) {
                  var7 = var6.query(var4, (String[])null, (String)null, (String[])null, (String)null);
                  break label30;
               }
            }

            var7 = null;
         }

         var8 = new StringBuilder();
         var8.append("ShareData,轮询，当前 pos=");
         var8.append(var1);
         var8.append(",uri=");
         var8.append(var4);
         L.d(var8.toString());
         ++var1;
         var3 = var7;
      }

      if (var3 != null) {
         var3.close();
      }

      if (var3 != null && var2 != null) {
         CONTENT_URI = var2;
         var8 = new StringBuilder();
         var8.append("ShareData,赋值，当前 pos=");
         var8.append(var1);
         var8.append(",uri=");
         var8.append(var2);
         L.d(var8.toString());
      }

   }

   public final Uri insertData(String var1, AppInfo var2, String var3, String var4, String var5, String var6, String var7, boolean var8) {
      boolean var9 = this.checkUri();
      Uri var10 = null;
      if (!var9) {
         return null;
      } else {
         Application var12 = AppManagerKt.getApplication();
         if (var12 != null) {
            TplnShareUtils var13 = INSTANCE;
            var13.deleteAllData(var8);
            if (var8) {
               var10 = UriQueryUtils.INSTANCE.getSelfUri((Context)var12);
            } else {
               Uri var11 = CONTENT_URI;
               if (var11 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("CONTENT_URI");
               } else {
                  var10 = var11;
               }
            }

            ContentValues var14 = new ContentValues();
            if (var1 != null) {
               var14.put("login_info", var1);
            }

            if (var2 != null) {
               var14.put("APP_INFO", JsonUtil.INSTANCE.toJson(var2));
            }

            if (var3 != null) {
               if (!var13.checkJson(var3)) {
                  L.e("applicationItem must be json");
               } else {
                  var14.put("APPLICATION_ITEM", var3);
               }
            }

            if (var4 != null) {
               var14.put("data_pwd", var4);
            }

            if (var5 != null) {
               var14.put("login_name", var5);
            }

            if (var6 != null) {
               var14.put("data_token", var6);
            }

            if (var7 != null) {
               var14.put("extra_json", var7);
            }

            var14.put("data_imei", TPSKV.INSTANCE.getImei());
            var14.put("pad_type", AppManagerKt.getDeviceType().name());
            return var12.getContentResolver().insert(var10, var14);
         } else {
            return null;
         }
      }
   }

   public final List<ShareBean> queryAllData(boolean var1) {
      List var6 = (List)(new ArrayList());
      if (!this.checkUri()) {
         return var6;
      } else {
         Application var7 = AppManagerKt.getApplication();
         if (var7 != null) {
            Uri var4;
            if (var1) {
               var4 = UriQueryUtils.INSTANCE.getSelfUri((Context)var7);
            } else {
               Uri var5 = CONTENT_URI;
               var4 = var5;
               if (var5 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("CONTENT_URI");
                  var4 = null;
               }
            }

            Cursor var8 = var7.getContentResolver().query(var4, (String[])null, (String)null, (String[])null, (String)null);
            if (var8 != null) {
               long var2;
               String var9;
               String var10;
               String var11;
               String var12;
               String var13;
               String var14;
               String var16;
               AppInfo var17;
               String var18;
               for(; var8.moveToNext(); var6.add(new ShareBean(var2, var10, var17, var18, var9, var11, var14, var16, var12, var13))) {
                  var2 = var8.getLong(var8.getColumnIndex("_id"));
                  var10 = var8.getString(var8.getColumnIndex("login_info"));
                  String var15 = var8.getString(var8.getColumnIndex("APP_INFO"));
                  var18 = var8.getString(var8.getColumnIndex("APPLICATION_ITEM"));
                  var9 = var8.getString(var8.getColumnIndex("data_pwd"));
                  var11 = var8.getString(var8.getColumnIndex("login_name"));
                  var14 = var8.getString(var8.getColumnIndex("data_token"));
                  var16 = var8.getString(var8.getColumnIndex("data_imei"));
                  var12 = var8.getString(var8.getColumnIndex("extra_json"));
                  var13 = var8.getString(var8.getColumnIndex("pad_type"));
                  if (var15 != null) {
                     Intrinsics.checkNotNullExpressionValue(var15, "appInfoJson");
                     var17 = (AppInfo)JsonUtil.INSTANCE.fromJson(var15, AppInfo.class);
                  } else {
                     var17 = null;
                  }
               }

               var8.close();
            }
         }

         return var6;
      }
   }

   public final ShareBean queryData(boolean var1) {
      boolean var2 = this.checkUri();
      String var7 = null;
      String var8 = null;
      Object var6 = null;
      if (!var2) {
         return null;
      } else {
         Application var10 = AppManagerKt.getApplication();
         ShareBean var5 = var8;
         if (var10 != null) {
            Uri var17;
            if (var1) {
               var17 = UriQueryUtils.INSTANCE.getSelfUri((Context)var10);
            } else {
               Uri var9 = CONTENT_URI;
               var17 = var9;
               if (var9 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("CONTENT_URI");
                  var17 = null;
               }
            }

            Cursor var19 = var10.getContentResolver().query(var17, (String[])null, (String)null, (String[])null, (String)null);
            var5 = var8;
            if (var19 != null) {
               var5 = var7;
               if (var19.moveToLast()) {
                  long var3 = var19.getLong(var19.getColumnIndex("_id"));
                  String var13 = var19.getString(var19.getColumnIndex("login_info"));
                  String var16 = var19.getString(var19.getColumnIndex("APP_INFO"));
                  var8 = var19.getString(var19.getColumnIndex("APPLICATION_ITEM"));
                  String var14 = var19.getString(var19.getColumnIndex("data_pwd"));
                  String var11 = var19.getString(var19.getColumnIndex("login_name"));
                  String var12 = var19.getString(var19.getColumnIndex("data_token"));
                  var7 = var19.getString(var19.getColumnIndex("data_imei"));
                  String var15 = var19.getString(var19.getColumnIndex("extra_json"));
                  String var20 = var19.getString(var19.getColumnIndex("pad_type"));
                  AppInfo var18 = (AppInfo)var6;
                  if (var16 != null) {
                     Intrinsics.checkNotNullExpressionValue(var16, "appInfoJson");
                     var18 = (AppInfo)JsonUtil.INSTANCE.fromJson(var16, AppInfo.class);
                  }

                  var5 = new ShareBean(var3, var13, var18, var8, var14, var11, var12, var7, var15, var20);
               }

               var19.close();
            }
         }

         return var5;
      }
   }

   public final int updateData(String var1, AppInfo var2, String var3, String var4, String var5, String var6, String var7, String var8, boolean var9) {
      if (!this.checkUri()) {
         return -1;
      } else {
         Application var13 = AppManagerKt.getApplication();
         if (var13 != null) {
            Uri var11;
            if (var9) {
               var11 = UriQueryUtils.INSTANCE.getSelfUri((Context)var13);
            } else {
               Uri var12 = CONTENT_URI;
               var11 = var12;
               if (var12 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("CONTENT_URI");
                  var11 = null;
               }
            }

            ContentValues var16 = new ContentValues();
            if (var1 != null) {
               var16.put("login_info", var1);
            }

            Unit var15;
            if (var2 != null) {
               var16.put("APP_INFO", JsonUtil.INSTANCE.toJson(var2));
               var15 = Unit.INSTANCE;
            } else {
               var15 = null;
            }

            if (var15 == null) {
               var16.put("APP_INFO", "");
            }

            if (var3 != null) {
               if (!INSTANCE.checkJson(var3)) {
                  L.e("applicationItem must be json");
               } else {
                  var16.put("APPLICATION_ITEM", var3);
               }
            }

            if (var4 != null) {
               var16.put("data_pwd", var4);
            }

            if (var5 != null) {
               var16.put("login_name", var5);
            }

            if (var6 != null) {
               var16.put("data_token", var6);
            }

            if (var8 != null) {
               var16.put("extra_json", var8);
            }

            if (var7 != null) {
               var16.put("data_imei", var7);
            }

            try {
               int var10 = var13.getContentResolver().update(var11, var16, (String)null, (String[])null);
               return var10;
            } catch (Exception var14) {
            }
         }

         return -1;
      }
   }
}
