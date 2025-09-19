package com.tpln.core.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.media.AudioRecord;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tencent.mmkv.MMKV;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.share.ShareBean;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.multilanguage.LanguageUtilKt;
import java.io.File;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

@Metadata(
   d1 = {"\u0000`\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010)\u001a\u00020*2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030,\u001a\b\u0010-\u001a\u00020*H\u0007\u001a\u0012\u0010.\u001a\u00020*2\b\u0010/\u001a\u0004\u0018\u00010\u0001H\u0007\u001a\u0012\u00100\u001a\u00020*2\b\u00101\u001a\u0004\u0018\u00010\u0001H\u0007\u001a\u001f\u00102\u001a\u00020*2\b\u00103\u001a\u0004\u0018\u00010!2\b\u00104\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u00105\u001a\u0006\u00106\u001a\u000207\u001a\u0010\u00108\u001a\u0004\u0018\u00010\u00012\u0006\u00109\u001a\u00020\u0001\u001a\u0010\u0010:\u001a\u0004\u0018\u00010\u00012\u0006\u00109\u001a\u00020\u0001\u001a\u0010\u0010;\u001a\u0004\u0018\u00010\u00012\u0006\u0010<\u001a\u00020!\u001a\u0012\u0010=\u001a\u00020\u00122\b\u0010>\u001a\u0004\u0018\u00010?H\u0007\u001a\u001e\u0010@\u001a\u0002072\u0006\u0010A\u001a\u00020$2\u0006\u0010B\u001a\u00020\u00122\u0006\u0010C\u001a\u00020D\u001a\b\u0010E\u001a\u00020*H\u0007\u001a\b\u0010F\u001a\u00020*H\u0007\u001a\u0012\u0010G\u001a\u00020*2\b\u0010H\u001a\u0004\u0018\u00010\u0001H\u0007\u001a\u0010\u0010I\u001a\u00020*2\b\u0010J\u001a\u0004\u0018\u00010\u0001\u001a\u0012\u0010K\u001a\u00020*2\b\u0010H\u001a\u0004\u0018\u00010\u0001H\u0007\u001a\u0006\u0010L\u001a\u000207\u001a\u001a\u0010M\u001a\u0002072\u0006\u0010A\u001a\u00020$2\b\b\u0002\u0010B\u001a\u00020\u0012H\u0007\u001a\u0006\u0010N\u001a\u000207\u001a\u0010\u0010O\u001a\u0004\u0018\u00010\u00012\u0006\u0010<\u001a\u00020!\u001aõ\u0001\u0010P\u001a\u0002072\b\u0010Q\u001a\u0004\u0018\u00010\u00012\b\u0010R\u001a\u0004\u0018\u00010\u00012\b\u0010S\u001a\u0004\u0018\u00010\u00012\b\u0010T\u001a\u0004\u0018\u00010\u00012\b\u0010U\u001a\u0004\u0018\u00010\u00012\b\u0010V\u001a\u0004\u0018\u00010\u00012\b\u0010W\u001a\u0004\u0018\u00010*2\b\u0010X\u001a\u0004\u0018\u00010\u00012\b\u0010Y\u001a\u0004\u0018\u00010\u00012\b\u0010Z\u001a\u0004\u0018\u00010\u00012\b\u0010[\u001a\u0004\u0018\u00010\u00012\b\u0010\\\u001a\u0004\u0018\u00010\u00012\b\u0010]\u001a\u0004\u0018\u00010\u00012\b\u0010^\u001a\u0004\u0018\u00010\u00012\b\u0010_\u001a\u0004\u0018\u00010\u00012\b\u0010`\u001a\u0004\u0018\u00010\u00012\b\u0010a\u001a\u0004\u0018\u00010\u00012\b\u0010b\u001a\u0004\u0018\u00010\u00122\b\u0010c\u001a\u0004\u0018\u00010\u00012\b\u0010d\u001a\u0004\u0018\u00010\u00012\b\u0010e\u001a\u0004\u0018\u00010\u00012\u0006\u0010A\u001a\u00020$2\u0006\u0010B\u001a\u00020\u00122\u0006\u0010C\u001a\u00020D¢\u0006\u0002\u0010f\u001a\u0006\u0010g\u001a\u000207\u001a\u0017\u0010h\u001a\u00020*2\b\u00103\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0002\u0010i\u001a:\u0010j\u001a\u00020*2\u0006\u0010Q\u001a\u00020\u00012\u0006\u0010k\u001a\u00020l2\u0006\u0010W\u001a\u00020*2\u0006\u0010m\u001a\u00020\u00012\u0006\u0010n\u001a\u00020*2\b\b\u0002\u0010b\u001a\u00020\u0012H\u0007\u001a\n\u0010o\u001a\u000207*\u00020p\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0002\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\"&\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00120\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010\"\u000e\u0010\u0015\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0018\u001a\u00020\u0001X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0004\"\u001a\u0010\u001a\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0004\"\u0004\b\u001c\u0010\u0006\"\u001a\u0010\u001d\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0004\"\u0004\b\u001f\u0010\u0006\"\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000\" \u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006q"},
   d2 = {"FILM", "", "FORCE_LOGIN_ACTION", "getFORCE_LOGIN_ACTION", "()Ljava/lang/String;", "setFORCE_LOGIN_ACTION", "(Ljava/lang/String;)V", "FRENCH", "ICHONGCI", "IENGLISH", "IENGLISH_MAIN", "MEMORY_DATE", "", "getMEMORY_DATE", "()Ljava/util/Map;", "setMEMORY_DATE", "(Ljava/util/Map;)V", "MEMORY_TIME", "", "getMEMORY_TIME", "setMEMORY_TIME", "MIN_CLICK_DELAY_TIME", "READWIN", "READWIN_DEFAULT", "SUPPORT_DESKTOP", "getSUPPORT_DESKTOP", "TPS_DATE", "getTPS_DATE", "setTPS_DATE", "TPS_TIME", "getTPS_TIME", "setTPS_TIME", "lastClickTime", "", "mActivityList", "Ljava/util/LinkedList;", "Landroid/app/Activity;", "getMActivityList", "()Ljava/util/LinkedList;", "setMActivityList", "(Ljava/util/LinkedList;)V", "activityActive", "", "activityClass", "Ljava/lang/Class;", "checkAudioRecordPermission", "checkName", "name", "checkPWD", "pass", "clearToLogin", "code", "message", "(Ljava/lang/Long;Ljava/lang/String;)Z", "clearTrendData", "", "convertAssetsWord", "number", "convertReadWord", "convertTime", "time", "getAge", "selectDate", "Ljava/util/Date;", "initData", "activity", "appId", "callback", "Lcom/alibaba/android/arouter/facade/callback/NavigationCallback;", "isDesktop", "isFastClick", "isNum", "text", "isPastDate", "str", "isPhoneNum", "killSelf", "openPath", "saveHabitLanguageData", "secToTimeLong", "setDataAndEnter", "path", "token", "studentId", "birthday", "studentName", "studentAvatar", "isLauncher", "imei", "username", "loginPwd", "pwd", "engStudentId", "mobile", "region", "gender", "eClassId", "loginBean", "openPage", "userIdEng", "videoId", "systemLoginName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/app/Activity;ILcom/alibaba/android/arouter/facade/callback/NavigationCallback;)V", "stopGuideToHome", "toLogin", "(Ljava/lang/Long;)Z", "toOtherApp", "context", "Landroid/content/Context;", "appType", "isJump", "printFormat", "Lcom/tpln/core/share/ShareBean;", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class MyUtilsKt {
   public static final String FILM = "film";
   private static String FORCE_LOGIN_ACTION = "force_login_in_english";
   public static final String FRENCH = "french";
   public static final String ICHONGCI = "iChongci";
   public static final String IENGLISH = "iEnglish";
   public static final String IENGLISH_MAIN = "iEnglish_Main";
   private static Map<String, String> MEMORY_DATE = (Map)(new LinkedHashMap());
   private static Map<String, Integer> MEMORY_TIME = (Map)(new LinkedHashMap());
   private static final int MIN_CLICK_DELAY_TIME = 1000;
   public static final String READWIN = "readWin";
   public static final String READWIN_DEFAULT = "readwin_default";
   private static final String SUPPORT_DESKTOP = "SUPPORT_DESKTOP";
   private static String TPS_DATE;
   private static String TPS_TIME;
   private static long lastClickTime;
   private static LinkedList<Activity> mActivityList = new LinkedList();

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append("tpsv_date@");
      var0.append(TPSKV.INSTANCE.getStudentId());
      TPS_DATE = var0.toString();
      var0 = new StringBuilder();
      var0.append("tpsv_time@");
      var0.append(TPSKV.INSTANCE.getStudentId());
      TPS_TIME = var0.toString();
   }

   public static final boolean activityActive(Class<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "activityClass");
      if (!mActivityList.isEmpty()) {
         Iterator var1 = mActivityList.iterator();

         while(var1.hasNext()) {
            Activity var2 = (Activity)var1.next();
            if (TextUtils.equals((CharSequence)var0.getSimpleName(), (CharSequence)var2.getClass().getSimpleName())) {
               return true;
            }
         }
      }

      return false;
   }

   @Deprecated(
      message = "替换为 AudioUtil -> checkAudioRecordPermission"
   )
   public static final boolean checkAudioRecordPermission() {
      AudioRecord var0;
      label41: {
         IllegalStateException var1;
         label42: {
            IllegalArgumentException var7;
            AudioRecord var8;
            label37: {
               try {
                  Process.setThreadPriority(-19);
                  var0 = new AudioRecord(1, 16000, 2, 2, 8192);
               } catch (IllegalArgumentException var5) {
                  var7 = var5;
                  var8 = null;
                  break label37;
               } catch (IllegalStateException var6) {
                  var1 = var6;
                  var0 = null;
                  break label42;
               }

               try {
                  var0.startRecording();
                  if (var0.read(new byte[8192], 0, 8192) <= 0) {
                     var0.stop();
                     var0.release();
                     return false;
                  }
                  break label41;
               } catch (IllegalArgumentException var3) {
                  var8 = var0;
                  var7 = var3;
               } catch (IllegalStateException var4) {
                  var1 = var4;
                  break label42;
               }
            }

            if (var8 != null) {
               var8.release();
            }

            var7.printStackTrace();
            return false;
         }

         Intrinsics.checkNotNull(var0);
         if (var0.getRecordingState() == 3) {
            var0.stop();
         }

         var0.release();
         var1.printStackTrace();
         return false;
      }

      var0.stop();
      var0.release();
      return true;
   }

   @Deprecated(
      message = "替换为 StringUtil ->  isUserName"
   )
   public static final boolean checkName(String var0) {
      return Pattern.compile("^[a-zA-Z0-9]+$").matcher((CharSequence)var0).matches();
   }

   @Deprecated(
      message = "替换为 StringUtil -> isPWD"
   )
   public static final boolean checkPWD(String var0) {
      return Pattern.compile("^[a-zA-Z0-9]{6,16}$").matcher((CharSequence)var0).matches();
   }

   public static final boolean clearToLogin(Long param0, String param1) {
      // $FF: Couldn't be decompiled
   }

   public static final void clearTrendData() {
      TPS.INSTANCE.set(TPS_DATE, "");
      TPS var1 = TPS.INSTANCE;
      String var2 = TPS_TIME;
      Integer var0 = 0;
      var1.set(var2, var0);
      MEMORY_DATE.put(TPS_DATE, "");
      MEMORY_TIME.put(TPS_TIME, var0);
   }

   public static final String convertAssetsWord(String var0) {
      Intrinsics.checkNotNullParameter(var0, "number");
      double var1 = Double.parseDouble(var0);
      if (var1 > 10000.0) {
         var1 = (new BigDecimal(var1 / (double)10000)).setScale(1, 0).doubleValue();
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append('w');
         var0 = var3.toString();
      }

      return var0;
   }

   public static final String convertReadWord(String var0) {
      Intrinsics.checkNotNullParameter(var0, "number");
      double var1 = Double.parseDouble(var0);
      if (var1 > 10000.0) {
         var1 = (new BigDecimal(var1 / (double)10000)).setScale(1, 0).doubleValue();
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append('万');
         var0 = var3.toString();
      }

      return var0;
   }

   public static final String convertTime(long var0) {
      double var2 = (double)var0 / 60.0;

      Exception var10000;
      label25: {
         boolean var10001;
         int var4;
         try {
            var4 = (int)Math.floor(var2);
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label25;
         }

         long var5 = (long)60;

         try {
            StringBuilder var10 = new StringBuilder();
            var10.append(var4);
            var10.append("小时");
            var10.append(var0 % var5);
            var10.append('分');
            String var11 = var10.toString();
            return var11;
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
         }
      }

      Exception var7 = var10000;
      var7.printStackTrace();
      return "";
   }

   @Deprecated(
      message = "替换为 DateUtil -> getAge"
   )
   public static final int getAge(Date var0) {
      Calendar var9 = Calendar.getInstance();
      int var1 = var9.get(1);
      int var6 = var9.get(2) + 1;
      int var4 = var9.get(5);
      var9 = Calendar.getInstance();
      var9.setTime(var0);
      int var8 = var9.get(1);
      int var5 = var9.get(2) + 1;
      int var7 = var9.get(5);
      int var3 = var1 - var8;
      byte var2 = 0;
      if (var1 == var8 && var6 == var5 && var4 == var7) {
         return 0;
      } else {
         var1 = var3;
         if (var6 <= var5) {
            label23: {
               if (var6 == var5) {
                  var1 = var3;
                  if (var4 >= var7) {
                     break label23;
                  }
               }

               var1 = var3 - 1;
            }
         }

         if (var1 < 0) {
            var1 = var2;
         }

         return var1;
      }
   }

   public static final String getFORCE_LOGIN_ACTION() {
      return FORCE_LOGIN_ACTION;
   }

   public static final LinkedList<Activity> getMActivityList() {
      return mActivityList;
   }

   public static final Map<String, String> getMEMORY_DATE() {
      return MEMORY_DATE;
   }

   public static final Map<String, Integer> getMEMORY_TIME() {
      return MEMORY_TIME;
   }

   public static final String getSUPPORT_DESKTOP() {
      return SUPPORT_DESKTOP;
   }

   public static final String getTPS_DATE() {
      return TPS_DATE;
   }

   public static final String getTPS_TIME() {
      return TPS_TIME;
   }

   public static final void initData(Activity var0, int var1, NavigationCallback var2) {
      Intrinsics.checkNotNullParameter(var0, "activity");
      Intrinsics.checkNotNullParameter(var2, "callback");
      StringBuilder var5 = new StringBuilder();
      var5.append(ConstantsKt.getEnvPath());
      var5.append("appBridge/mmkv");
      MMKV.initialize(var5.toString());
      MMKV var25 = MMKV.mmkvWithID("appBridge", 2);
      String var21 = var25.decodeString("path", "");
      String var22 = var25.decodeString("token", "");
      String var14 = var25.decodeString("studentId", "");
      String var8 = var25.decodeString("birthday", "");
      String var15 = var25.decodeString("studentName", "");
      String var16 = var25.decodeString("studentAvatar", "");
      boolean var4 = var25.decodeBool("isLauncher", false);
      String var18 = var25.decodeString("IMEI", "");
      String var20 = var25.decodeString("username", "");
      String var17 = var25.decodeString("loginPwd", "");
      String var13 = var25.decodeString("tps_password", "");
      String var24 = var25.decodeString("engStudentId", "");
      String var10 = var25.decodeString("mobile", "");
      String var23 = var25.decodeString("region", "");
      String var6 = var25.decodeString("gender", "");
      String var7 = var25.decodeString("eClassId", "");
      String var11 = var25.decodeString("loginBean", "");
      int var3 = var25.decodeInt("openPage", 0);
      String var9 = var25.decodeString("userIdEng", "");
      String var19 = var25.decodeString("videoId");
      String var12 = var25.decodeString("systemLoginName", "");
      var25.clearAll();
      TPS.INSTANCE.initMMKV();
      setDataAndEnter(var21, var22, var14, var8, var15, var16, var4, var18, var20, var17, var13, var24, var10, var23, var6, var7, var11, var3, var9, var19, var12, var0, var1, var2);
   }

   @Deprecated(
      message = "为了兼容之前的方法暂时保留",
      replaceWith = @ReplaceWith(
   expression = "isSupportDeskTop()",
   imports = {}
)
   )
   public static final boolean isDesktop() {
      Application var0 = AppManagerKt.getApplication();
      String var2;
      if (var0 != null) {
         var2 = var0.getPackageName();
      } else {
         var2 = null;
      }

      if (StringsKt.equals$default(var2, "com.tpln.clauncher", false, 2, (Object)null)) {
         return true;
      } else {
         var0 = AppManagerKt.getApplication();
         Intrinsics.checkNotNull(var0);
         if (AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", (Context)var0) && AppManagerKt.getMetaDataByInt(SUPPORT_DESKTOP) != 0) {
            String var1 = Environment.getExternalStorageDirectory().getPath();
            StringBuilder var3 = new StringBuilder();
            var3.append(var1);
            var3.append("/tpln/appBridge/mmkv");
            MMKV.initialize(var3.toString());
            return MMKV.mmkvWithID("desktop", 2).decodeBool("is_desktop");
         } else {
            return false;
         }
      }
   }

   @Deprecated(
      message = "替换为 ViewUtils -> interceptFastClick"
   )
   public static final boolean isFastClick() {
      long var1 = System.currentTimeMillis();
      boolean var0;
      if (var1 - lastClickTime >= 1000L) {
         var0 = true;
      } else {
         var0 = false;
      }

      lastClickTime = var1;
      return var0;
   }

   @Deprecated(
      message = "替换为 String -> isAllNumBer"
   )
   public static final boolean isNum(String var0) {
      return Pattern.compile("[0-9]*").matcher((CharSequence)var0).matches();
   }

   public static final boolean isPastDate(String var0) {
      Date var3 = new Date();
      if (!TextUtils.isEmpty((CharSequence)var0)) {
         try {
            SimpleDateFormat var2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            boolean var1 = var2.parse(var0).before(var3);
            return var1;
         } catch (ParseException var4) {
         }
      }

      return true;
   }

   @Deprecated(
      message = "String 增加扩展方法"
   )
   public static final boolean isPhoneNum(String var0) {
      return Pattern.compile("^[0-9]{11}$").matcher((CharSequence)var0).matches();
   }

   public static final void killSelf() {
      if (mActivityList.size() > 0) {
         Iterator var0 = mActivityList.iterator();

         while(var0.hasNext()) {
            ((Activity)var0.next()).finish();
         }

         Application var2 = AppManagerKt.getApplication();
         Object var3;
         if (var2 != null) {
            var3 = var2.getSystemService("activity");
         } else {
            var3 = null;
         }

         Objects.requireNonNull(var3, "null cannot be cast to non-null type android.app.ActivityManager");
         Iterator var1 = ((ActivityManager)var3).getRunningAppProcesses().iterator();

         while(var1.hasNext()) {
            ActivityManager.RunningAppProcessInfo var4 = (ActivityManager.RunningAppProcessInfo)var1.next();
            if (var4.pid != Process.myPid()) {
               Process.killProcess(var4.pid);
            }
         }

         Process.killProcess(Process.myPid());
         System.exit(0);
         throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
      }
   }

   public static final void openPath(Activity var0) {
      Intrinsics.checkNotNullParameter(var0, "activity");
      openPath$default(var0, 0, 2, (Object)null);
   }

   public static final void openPath(Activity param0, int param1) {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   public static void openPath$default(Activity var0, int var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = -1;
      }

      openPath(var0, var1);
   }

   public static final void printFormat(ShareBean var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      StringBuilder var1 = new StringBuilder();
      var1.append("loginInfo:");
      var1.append(var0.getLoginInfo());
      L.e(var1.toString());
      var1 = new StringBuilder();
      var1.append("appInfo:");
      var1.append(var0.getAppInfo());
      L.e(var1.toString());
      var1 = new StringBuilder();
      var1.append("loginName:");
      var1.append(var0.getLoginName());
      L.e(var1.toString());
      var1 = new StringBuilder();
      var1.append("pwd:");
      var1.append(var0.getPwd());
      L.e(var1.toString());
      var1 = new StringBuilder();
      var1.append("token:");
      var1.append(var0.getToken());
      L.e(var1.toString());
      var1 = new StringBuilder();
      var1.append("imei:");
      var1.append(var0.getImei());
      L.e(var1.toString());
      var1 = new StringBuilder();
      var1.append("appInfo:");
      var1.append(var0.getAppInfo());
      L.e(var1.toString());
      var1 = new StringBuilder();
      var1.append("extraJson:");
      var1.append(var0.getExtraJson());
      L.e(var1.toString());
   }

   public static final void saveHabitLanguageData() {
      try {
         StringBuilder var0 = new StringBuilder();
         var0.append(Environment.getExternalStorageDirectory().getPath());
         var0.append("/tpln/appBridge/mmkv");
         String var7 = var0.toString();
         File var1 = new File(var7);
         if (!var1.exists()) {
            var1 = new File(var7);
            var1.mkdirs();
         }

         MMKV.initialize(var7);
         MMKV var8 = MMKV.mmkvWithID("habitLanguage", 2);
         var8.encode("tps_studentId", TPSKV.INSTANCE.getStudentId());
         TPSKV var9 = TPSKV.INSTANCE;
         StringBuilder var2 = new StringBuilder();
         var2.append(TPSKV.INSTANCE.getStudentId());
         var2.append("languageType");
         var8.encode("languageType", var9.getUserSetLanguage(var2.toString()));
         var8.encode("currentLanguageType", LanguageUtilKt.getCurrentLanguageType());
      } catch (Exception var5) {
         var5.printStackTrace();
      } finally {
         TPS.INSTANCE.initMMKV();
      }

   }

   public static final String secToTimeLong(long var0) {
      if (var0 <= 0L) {
         return "0分0秒";
      } else {
         long var2 = (long)60;
         long var10 = var0 / var2;
         StringBuilder var14;
         String var15;
         if (var10 < 60L) {
            var14 = new StringBuilder();
            var14.append(var10);
            var14.append('分');
            var14.append(var0 % var2);
            var14.append('秒');
            var15 = var14.toString();
         } else {
            long var8 = var10 / var2;
            long var4;
            long var6;
            if (var8 > 23L) {
               var4 = (long)24;
               var6 = var8 / var4;
               var8 %= var4;
               long var12 = var10 % var2;
               var10 = (long)3600;
               var14 = new StringBuilder();
               var14.append(var6);
               var14.append('天');
               var14.append(var8);
               var14.append('时');
               var14.append(var12);
               var14.append('分');
               var14.append(var0 - var4 * var6 * var10 - var10 * var8 - var2 * var12);
               var14.append('秒');
               var15 = var14.toString();
            } else {
               var6 = var10 % var2;
               var4 = (long)3600;
               var14 = new StringBuilder();
               var14.append(var8);
               var14.append('时');
               var14.append(var6);
               var14.append('分');
               var14.append(var0 - var4 * var8 - var2 * var6);
               var14.append('秒');
               var15 = var14.toString();
            }
         }

         return var15;
      }
   }

   public static final void setDataAndEnter(String var0, String var1, String var2, String var3, String var4, String var5, Boolean var6, String var7, String var8, String var9, String var10, String var11, String var12, String var13, String var14, String var15, String var16, Integer var17, String var18, String var19, String var20, Activity var21, int var22, NavigationCallback var23) {
      Intrinsics.checkNotNullParameter(var21, "activity");
      Intrinsics.checkNotNullParameter(var23, "callback");
      if (Intrinsics.areEqual(var6, true)) {
         MdmUtils.Companion.getINSTANCE().isOnline();
      }

      StringBuilder var26 = new StringBuilder();
      var26.append("英语跳语文入参:\n  path=");
      var26.append(var0);
      var26.append("\n  token=");
      var26.append(var1);
      var26.append("\n  studentId = ");
      var26.append(var2);
      var26.append("\n  birthday=");
      var26.append(var3);
      var26.append("\n  studentName=");
      var26.append(var4);
      var26.append("\n  studentAvatar=");
      var26.append(var5);
      var26.append("\n  IMEI=");
      var26.append(var7);
      var26.append("\n  isLauncher=");
      var26.append(var6);
      var26.append("\n  username=");
      var26.append(var8);
      var26.append("\n  engStudentId=");
      var26.append(var11);
      var26.append("\n  mobile=");
      var26.append(var12);
      var26.append("\n  region=");
      var26.append(var13);
      var26.append("\n  gender=");
      var26.append(var14);
      var26.append("\n  eClassId=");
      var26.append(var15);
      var26.append("\n  loginBean=");
      var26.append(var16);
      var26.append("\n   loginPwd=");
      var26.append(var9);
      var26.append("\n     pwd=");
      var26.append(var10);
      var26.append('\n');
      L.e(var26.toString());
      TPSKV.INSTANCE.setUserIdEng(var18);
      CharSequence var34 = (CharSequence)var1;
      if (!TextUtils.isEmpty(var34)) {
         TPSKV.INSTANCE.setToken(var1);
      }

      if (!TextUtils.isEmpty((CharSequence)var3)) {
         TPSKV.INSTANCE.setBirthday(var3);
         Date var29 = ((DateFormat)(new SimpleDateFormat("yyyy-MM-dd"))).parse(var3);
         TPSKV.INSTANCE.setAge(getAge(var29));
      }

      if (!TextUtils.isEmpty((CharSequence)String.valueOf(var2))) {
         TPSKV.INSTANCE.setStudentId(String.valueOf(var2));
      }

      if (!TextUtils.isEmpty((CharSequence)var4)) {
         TPSKV.INSTANCE.setStudentName(var4);
      }

      if (!TextUtils.isEmpty((CharSequence)var5)) {
         TPSKV.INSTANCE.setPortraitUrl(var5);
      }

      if (var7 != null) {
         TPSKV.INSTANCE.setImei(var7);
      }

      if (!TextUtils.isEmpty((CharSequence)var8)) {
         TPSKV.INSTANCE.setLoginName(var8);
      }

      if (!TextUtils.isEmpty((CharSequence)var10)) {
         TPSKV.INSTANCE.setPassword(var10);
      }

      if (!TextUtils.isEmpty((CharSequence)var13)) {
         TPSKV.INSTANCE.setArea(var13);
      }

      if (!TextUtils.isEmpty((CharSequence)var14)) {
         TPSKV.INSTANCE.setGender(var14);
      }

      if (!TextUtils.isEmpty((CharSequence)var15)) {
         TPSKV.INSTANCE.setClassId(var15);
      }

      if (!TextUtils.isEmpty((CharSequence)var16)) {
         TPSKV.INSTANCE.setLoginInfo(var16);
      }

      TPSKV var30 = TPSKV.INSTANCE;
      if (var19 == null) {
         var19 = "";
      }

      var30.setVideoId(var19);
      if (var20 != null) {
         TPSKV.INSTANCE.setSystemLoginName(var20);
      }

      TPSKV.INSTANCE.setMobile(var12);
      var30 = TPSKV.INSTANCE;
      int var24;
      if (var17 != null) {
         var24 = var17;
      } else {
         var24 = 0;
      }

      var30.setOpenPage(var24);
      var1 = TPSKV.INSTANCE.getLoginInfo();
      StringBuilder var31 = new StringBuilder();
      var31.append("英语跳语文存参结果:\n  token=");
      var31.append(TPSKV.INSTANCE.getToken());
      var31.append("\n  studentId = ");
      var31.append(TPSKV.INSTANCE.getStudentId());
      var31.append("\n  birthday=");
      var31.append(TPSKV.INSTANCE.getBirthday());
      var31.append("\n  studentName=");
      var31.append(TPSKV.INSTANCE.getStudentName());
      var31.append("\n  studentAvatar=");
      var31.append(TPSKV.INSTANCE.getPortraitUrl());
      var31.append("\n  IMEI=");
      var31.append(TPSKV.INSTANCE.getImei());
      var31.append("\n  isLauncher=");
      var31.append(var6);
      var31.append("\n  username=");
      var31.append(TPSKV.INSTANCE.getLoginName());
      var31.append("\n  engStudentId=");
      var31.append(TPSKV.INSTANCE.getEngStudentId());
      var31.append("\n  mobile=");
      var31.append(TPSKV.INSTANCE.getMobile());
      var31.append("\n  region=");
      var31.append(TPSKV.INSTANCE.getArea());
      var31.append("\n  gender=");
      var31.append(TPSKV.INSTANCE.getGender());
      var31.append("\n  eClassId=");
      var31.append(TPSKV.INSTANCE.getClassId());
      var31.append("\n  loginBean=");
      var31.append(var1);
      L.e(var31.toString());
      JSONObject var32 = new JSONObject(var1);

      try {
         boolean var25 = var32.getBoolean("isInsure");
         var5 = var32.getString("releaseChannel");
         var24 = var32.getInt("primary");
         var4 = var32.getString("power");
         var3 = var32.getString("schoolId");
         TPSKV.INSTANCE.setReleaseChannel(var5);
         TPSKV.INSTANCE.setIsInsure(var25);
         TPSKV.INSTANCE.setPrimaryApp(var24);
         TPSKV var33 = TPSKV.INSTANCE;
         Intrinsics.checkNotNullExpressionValue(var4, "power");
         var33.setPowerApp(var4);
         TPSKV.INSTANCE.setSchoolId(var3);
         MdmUtils.Companion.getINSTANCE();
      } catch (Exception var27) {
      }

      var4 = var32.getString("isLogined");
      var3 = var32.getString("companyProtocol");
      if (var22 == -1) {
         Postcard var28;
         if (TextUtils.isEmpty(var34) || TextUtils.isEmpty((CharSequence)var0)) {
            var28 = ARouter.getInstance().build("/tplogin/main");
            if (var28 != null) {
               var28.navigation((Context)var21, var23);
            }

            return;
         }

         if (var4.equals("0")) {
            var28 = ARouter.getInstance().build("/tplogin/login_agreement");
            if (var28 != null) {
               var28 = var28.addFlags(335544320);
               if (var28 != null) {
                  var28 = var28.withString("login_agreement_type_key", "no_pay_user_agreement");
                  if (var28 != null) {
                     var28 = var28.withString("CompanyProtocol", var3);
                     if (var28 != null) {
                        var28 = var28.withString("loginBeanString", var1);
                        if (var28 != null) {
                           var28 = var28.withBoolean("isfromJump", true);
                           if (var28 != null) {
                              var28.navigation((Context)var21, var23);
                           }
                        }
                     }
                  }
               }
            }

            return;
         }

         var3 = var32.getString("loginAnswerStatus");
         var1 = var32.getString("realGradeId");
         if (var3.equals("0")) {
            var28 = ARouter.getInstance().build("/tplogin/login_security_set");
            if (var28 != null) {
               var28 = var28.addFlags(335544320);
               if (var28 != null) {
                  var28 = var28.withBoolean("isfromJump", true);
                  if (var28 != null) {
                     var28 = var28.withString("realGradeId", var1);
                     if (var28 != null) {
                        var28.navigation((Context)var21, var23);
                     }
                  }
               }
            }

            return;
         }

         if (var1.equals("0")) {
            var28 = ARouter.getInstance().build("/tplogin/login_infoset");
            if (var28 != null) {
               var28 = var28.addFlags(335544320);
               if (var28 != null) {
                  var28 = var28.withBoolean("isfromJump", true);
                  if (var28 != null) {
                     var28.navigation((Context)var21, var23);
                  }
               }
            }

            return;
         }

         if (Intrinsics.areEqual(var0, "iChinese_Main")) {
            var28 = ARouter.getInstance().build("/tphome/home_activity");
            if (var28 != null) {
               var28 = var28.addFlags(335544320);
               if (var28 != null) {
                  var28.navigation((Context)var21, var23);
               }
            }
         } else {
            var28 = ARouter.getInstance().build("/tplogin/main");
            if (var28 != null) {
               var28 = var28.addFlags(335544320);
               if (var28 != null) {
                  var28.navigation((Context)var21, var23);
               }
            }
         }
      } else if (TextUtils.isEmpty(var34) || TextUtils.isEmpty((CharSequence)var0)) {
         var21.finish();
         return;
      }

   }

   public static final void setFORCE_LOGIN_ACTION(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<set-?>");
      FORCE_LOGIN_ACTION = var0;
   }

   public static final void setMActivityList(LinkedList<Activity> var0) {
      Intrinsics.checkNotNullParameter(var0, "<set-?>");
      mActivityList = var0;
   }

   public static final void setMEMORY_DATE(Map<String, String> var0) {
      Intrinsics.checkNotNullParameter(var0, "<set-?>");
      MEMORY_DATE = var0;
   }

   public static final void setMEMORY_TIME(Map<String, Integer> var0) {
      Intrinsics.checkNotNullParameter(var0, "<set-?>");
      MEMORY_TIME = var0;
   }

   public static final void setTPS_DATE(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<set-?>");
      TPS_DATE = var0;
   }

   public static final void setTPS_TIME(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<set-?>");
      TPS_TIME = var0;
   }

   public static final void stopGuideToHome() {
      TPSKV.INSTANCE.setStopGuide(true);
      TPSKV.INSTANCE.setHasHomeGuide();
      TPSKV.INSTANCE.setShowHomeChange(false);
      Iterator var0 = mActivityList.iterator();

      while(var0.hasNext()) {
         Activity var2 = (Activity)var0.next();
         String var1 = var2.getComponentName().getClassName();
         Intrinsics.checkNotNullExpressionValue(var1, "activity.componentName.className");
         if (!StringsKt.contains$default((CharSequence)var1, (CharSequence)"HomeActivity", false, 2, (Object)null)) {
            var2.finish();
         }
      }

   }

   private static final boolean toLogin(Long var0) {
      if (!AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", (Context)AppManagerKt.getApplication())) {
         ARouter.getInstance().build("/tplogin/main").addFlags(335544320).navigation();
         return true;
      } else {
         if (var0 != null) {
            var0;
         }

         if (var0 != null && var0 == 2010L || var0 != null && var0 == 401L) {
            Application var1 = AppManagerKt.getApplication();
            String var3;
            if (var1 != null) {
               var3 = var1.getPackageName();
            } else {
               var3 = null;
            }

            Intent var2;
            if (StringsKt.equals$default(var3, "com.tpln.clauncher", false, 2, (Object)null)) {
               if (mActivityList.size() > 0) {
                  var3 = ((Activity)mActivityList.getLast()).getComponentName().getClassName();
                  Intrinsics.checkNotNullExpressionValue(var3, "mActivityList.last.componentName.className");
                  if (StringsKt.contains$default((CharSequence)var3, (CharSequence)"LoginActivity", false, 2, (Object)null)) {
                     StringBuilder var4 = new StringBuilder();
                     var4.append("code=");
                     var4.append(var0);
                     L.d(var4.toString());
                     return true;
                  }
               }

               var2 = new Intent("Broadcast_to_login");
               var2.setPackage("com.tpln.clauncher");
               var1 = AppManagerKt.getApplication();
               if (var1 != null) {
                  var1.sendBroadcast(var2);
               }
            } else {
               var2 = new Intent("Broadcast_to_login");
               var2.setPackage("com.tpln.clauncher");
               var1 = AppManagerKt.getApplication();
               if (var1 != null) {
                  var1.sendBroadcast(var2);
               }
            }
         }

         return true;
      }
   }

   public static final boolean toOtherApp(String var0, Context var1, boolean var2, String var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var0, "path");
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var3, "appType");
      return toOtherApp$default(var0, var1, var2, var3, var4, 0, 32, (Object)null);
   }

   public static final boolean toOtherApp(String param0, Context param1, boolean param2, String param3, boolean param4, int param5) {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   public static boolean toOtherApp$default(String var0, Context var1, boolean var2, String var3, boolean var4, int var5, int var6, Object var7) {
      if ((var6 & 32) != 0) {
         var5 = 0;
      }

      return toOtherApp(var0, var1, var2, var3, var4, var5);
   }
}
