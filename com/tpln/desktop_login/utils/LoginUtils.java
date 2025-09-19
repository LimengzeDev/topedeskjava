package com.tpln.desktop_login.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Parcelable;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.launcher.ARouter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tpln.core.exts.ActivityKt;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.share.AppInfo;
import com.tpln.core.share.TplnShareUtils;
import com.tpln.core.storage.SPType;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ThreadManager;
import com.tpln.core.utils.function.FunctionsKt;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.activity.AgreementWebActivity;
import com.tpln.desktop_login.activity.LoginActivity;
import com.tpln.desktop_login.activity.RegisterActivity;
import com.tpln.desktop_login.activity.SecuritySetActivity;
import com.tpln.desktop_login.bean.AgreementInfoList;
import com.tpln.desktop_login.bean.LoginBean;
import com.tpln.desktop_login.bean.ProductPowerVOSBean;
import com.tpln.desktop_login.bean.TokenInfoBean;
import com.tpln.view.widget.okgo.GsonUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"},
   d2 = {"Lcom/tpln/desktop_login/utils/LoginUtils;", "", "()V", "Companion", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class LoginUtils {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String DESKTOP_LOGIN = "login_desktop";
   private static final String DESK_TOKEN = "desktop_token";
   private static final String IS_DESKTOP = "is_desktop";
   private static final String IS_SEND_PAYMENT = "is_send_payment";
   private static final String IS_SHOW_HABIT_ALARM = "is_show_habit_alarm";
   private static final String IS_SHOW_PLAN = "is_show_plan";
   private static final String NAME_DESKTOP = "name_desktop";
   private static final String NEW_CHINESE_STU_ID = "new_chinese_student_id";
   private static final String PWD_DESKTOP = "pwd_desktop";
   private static String agreementCode = "";
   private static String htmlUrl = "";
   private static boolean isSign = true;

   @Metadata(
      d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010#\u001a\u00020\u001fJ\u0006\u0010$\u001a\u00020\u001fJ\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020\u0004J\b\u0010(\u001a\u0004\u0018\u00010)J\u001a\u0010*\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010)2\u0006\u0010,\u001a\u00020-H\u0002J\u0018\u0010.\u001a\u00020&2\b\u0010/\u001a\u0004\u0018\u00010)2\u0006\u0010,\u001a\u00020-J\u0006\u00100\u001a\u00020&J\u0018\u00101\u001a\u00020\u001f2\b\u0010,\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u00020\u0004J\u0006\u00104\u001a\u00020\u001fJ\u000e\u00105\u001a\u00020&2\u0006\u00106\u001a\u00020\u0004J,\u00107\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010)2\u0006\u00108\u001a\u00020\u001f2\b\u00109\u001a\u0004\u0018\u00010\u00042\b\u0010:\u001a\u0004\u0018\u00010\u0004J\u0006\u0010;\u001a\u00020&J\u0006\u0010<\u001a\u00020&J.\u0010=\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010)2\u0006\u0010,\u001a\u00020-2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010?2\b\b\u0002\u0010@\u001a\u00020\u001fJ$\u0010A\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010)2\u0006\u0010,\u001a\u00020-2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010?R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"¨\u0006C"},
      d2 = {"Lcom/tpln/desktop_login/utils/LoginUtils$Companion;", "", "()V", "DESKTOP_LOGIN", "", "getDESKTOP_LOGIN", "()Ljava/lang/String;", "DESK_TOKEN", "getDESK_TOKEN", "IS_DESKTOP", "getIS_DESKTOP", "IS_SEND_PAYMENT", "getIS_SEND_PAYMENT", "IS_SHOW_HABIT_ALARM", "getIS_SHOW_HABIT_ALARM", "IS_SHOW_PLAN", "getIS_SHOW_PLAN", "NAME_DESKTOP", "getNAME_DESKTOP", "NEW_CHINESE_STU_ID", "getNEW_CHINESE_STU_ID", "PWD_DESKTOP", "getPWD_DESKTOP", "agreementCode", "getAgreementCode", "setAgreementCode", "(Ljava/lang/String;)V", "htmlUrl", "getHtmlUrl", "setHtmlUrl", "isSign", "", "()Z", "setSign", "(Z)V", "checkIsRealLogin", "checkUserIsLogged", "clearLoginInfo", "", "getNewChineseStuId", "getUserInfo", "Lcom/tpln/desktop_login/bean/LoginBean;", "goToAgreement", "loginBean", "context", "Landroid/app/Activity;", "gotoReg", "initloginBean", "gotoSetPrimaryPWD", "isApplicationAvilible", "Landroid/content/Context;", "appPackageName", "isShowOnLineHelp", "openAppByPackageName", "packageName", "saveUserInfo", "isLoginSuccess", "usernameStr", "pwdStr", "sendBroadcast", "sendEyeProtestBroadcast", "toHomeOrOther", "loginActivity", "Lcom/tpln/desktop_login/activity/LoginActivity;", "isSkip", "toHomeOrOtherAfterAgreement", "activity", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      // $FF: synthetic method
      public static void $r8$lambda$3OAK_CvxYU_W4fQwsgdKiyvLtbU/* $FF was: $r8$lambda$3OAK-CvxYU-W4fQwsgdKiyvLtbU*/() {
         saveUserInfo$lambda$18$lambda$16();
      }

      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final void goToAgreement(LoginBean var1, Activity var2) {
         if (var1 != null) {
            Intent var3 = new Intent();
            if (var1.isLogined() == 0) {
               var3.putExtra("login_agreement_type_key", "no_pay_user_agreement");
            }

            var3.putExtra("CompanyProtocol", var1.getCompanyProtocol());
            var3.putExtra("sendPaymentId", var1.getSendPaymentId());
            var3.putExtra("LoginBean", (Parcelable)var1);
            var3.putExtra("login_agreement_url", LoginUtils.Companion.getHtmlUrl());
            var3.putExtra("login_agreement_code", LoginUtils.Companion.getAgreementCode());
            ActivityKt.openForResult(var2, AgreementWebActivity.class, var3, 1100);
         }

      }

      private static final void saveUserInfo$lambda$18$lambda$16() {
         TplnShareUtils.insertData$default(TplnShareUtils.INSTANCE, TPSKV.INSTANCE.getLoginInfo(), (AppInfo)null, (String)null, TPSKV.INSTANCE.getPassword(), TPSKV.INSTANCE.getLoginName(), TPSKV.INSTANCE.getToken(), (String)null, false, 128, (Object)null);
         MMKVUtil.INSTANCE.copyMMKVInfo();
      }

      // $FF: synthetic method
      public static void toHomeOrOther$default(Companion var0, LoginBean var1, Activity var2, LoginActivity var3, boolean var4, int var5, Object var6) {
         if ((var5 & 4) != 0) {
            var3 = null;
         }

         if ((var5 & 8) != 0) {
            var4 = false;
         }

         var0.toHomeOrOther(var1, var2, var3, var4);
      }

      // $FF: synthetic method
      public static void toHomeOrOtherAfterAgreement$default(Companion var0, LoginBean var1, Activity var2, LoginActivity var3, int var4, Object var5) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         var0.toHomeOrOtherAfterAgreement(var1, var2, var3);
      }

      public final boolean checkIsRealLogin() {
         String var2;
         try {
            var2 = TPSKV.INSTANCE.getLoginInfo();
         } catch (Exception var7) {
            var2 = "";
         }

         if (TextUtils.isEmpty((CharSequence)var2)) {
            return false;
         } else {
            LoginBean var8;
            try {
               var8 = (LoginBean)GsonUtil.GsonToBean(var2, LoginBean.class);
            } catch (Exception var6) {
               return false;
            }

            if (var8 == null) {
               return false;
            } else if (var8.isInsure()) {
               return false;
            } else {
               List var5 = var8.getAgreementInfoList();
               this.setSign(true);
               if (!TPSKV.INSTANCE.getIsInsure()) {
                  if (AppManagerKt.isInternationChannel()) {
                     this.setSign(true);
                  } else if (var5 != null) {
                     label114: {
                        Iterator var3;
                        AgreementInfoList var4;
                        if (FunctionsKt.isChildAgeStage()) {
                           var3 = var5.iterator();

                           while(var3.hasNext()) {
                              var4 = (AgreementInfoList)var3.next();
                              if (var4.getTenantId() != null && StringsKt.equals$default(var4.getTenantId(), "8", false, 2, (Object)null) && Intrinsics.areEqual(String.valueOf(var4.getProductPower()), TPSKV.INSTANCE.getProductType())) {
                                 LoginUtils.Companion.setSign(var4.isSign());
                                 break label114;
                              }
                           }
                        }

                        var3 = var5.iterator();

                        while(var3.hasNext()) {
                           var4 = (AgreementInfoList)var3.next();
                           if (var4.getTenantId() != null && StringsKt.equals$default(var4.getTenantId(), "8", false, 2, (Object)null)) {
                              LoginUtils.Companion.setSign(var4.isSign());
                              break;
                           }
                        }
                     }
                  }
               } else {
                  boolean var1;
                  if (var8.isLogined() != var8.getIS_LOGINED_YES()) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  this.setSign(var1);
               }

               if (!this.isSign()) {
                  return false;
               } else if (var8.getStudentType() == 2) {
                  return false;
               } else if (!AppManagerKt.isInternationChannel() && var8.isLogined() == 0) {
                  return false;
               } else if (var8.getLoginAnswerStatus() == 0 && var8.isAllowSecurityQuestionLogin() == 1) {
                  return false;
               } else if (var8.getRealGradeId() == null) {
                  return false;
               } else if (!AppManagerKt.isInternationChannel() && StringsKt.equals$default(var8.getRealGradeId(), "0", false, 2, (Object)null)) {
                  return false;
               } else if (!Intrinsics.areEqual("0", var8.getRealGradeId()) && var8.getProvinceId() == 0) {
                  return false;
               } else {
                  return !var8.isInsure();
               }
            }
         }
      }

      public final boolean checkUserIsLogged() {
         boolean var1;
         if (((CharSequence)TPSKV.INSTANCE.getToken()).length() > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final void clearLoginInfo() {
         TPSKV.INSTANCE.setToken("");
         MMKVUtil.INSTANCE.clearMMKV();
      }

      public final String getAgreementCode() {
         return LoginUtils.agreementCode;
      }

      public final String getDESKTOP_LOGIN() {
         return LoginUtils.DESKTOP_LOGIN;
      }

      public final String getDESK_TOKEN() {
         return LoginUtils.DESK_TOKEN;
      }

      public final String getHtmlUrl() {
         return LoginUtils.htmlUrl;
      }

      public final String getIS_DESKTOP() {
         return LoginUtils.IS_DESKTOP;
      }

      public final String getIS_SEND_PAYMENT() {
         return LoginUtils.IS_SEND_PAYMENT;
      }

      public final String getIS_SHOW_HABIT_ALARM() {
         return LoginUtils.IS_SHOW_HABIT_ALARM;
      }

      public final String getIS_SHOW_PLAN() {
         return LoginUtils.IS_SHOW_PLAN;
      }

      public final String getNAME_DESKTOP() {
         return LoginUtils.NAME_DESKTOP;
      }

      public final String getNEW_CHINESE_STU_ID() {
         return LoginUtils.NEW_CHINESE_STU_ID;
      }

      public final String getNewChineseStuId() {
         TPS var2 = TPS.INSTANCE;
         String var4 = LoginUtils.Companion.getNEW_CHINESE_STU_ID();
         String var3 = "";
         String var5 = (String)var2.get(var4, "");
         boolean var1;
         if (((CharSequence)var5).length() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            LoginBean var6 = this.getUserInfo();
            var5 = var3;
            if (var6 != null) {
               var5 = Long.valueOf(var6.getNewChineseStudentId()).toString();
               if (var5 == null) {
                  var5 = var3;
               }
            }
         }

         return var5;
      }

      public final String getPWD_DESKTOP() {
         return LoginUtils.PWD_DESKTOP;
      }

      public final LoginBean getUserInfo() {
         String var4 = TPSKV.INSTANCE.getLoginInfo();
         boolean var1 = TextUtils.isEmpty((CharSequence)var4);
         Gson var3 = null;
         Object var2 = null;
         LoginBean var5;
         if (var1) {
            var5 = (LoginBean)null;
            var5 = var3;
         } else {
            var3 = JsonUtil.INSTANCE.getMMapGson();
            if (var3 != null) {
               var2 = var3.fromJson(var4, (new TypeToken<LoginBean>() {
               }).getType());
            }

            var5 = (LoginBean)var2;
         }

         return var5;
      }

      public final void gotoReg(LoginBean var1, Activity var2) {
         Intrinsics.checkNotNullParameter(var2, "context");
         Intent var3 = new Intent();
         var3.putExtra("LoginBean", (Parcelable)var1);
         ActivityKt.openForResult(var2, RegisterActivity.class, var3, 1100);
      }

      public final void gotoSetPrimaryPWD() {
         ARouter.getInstance().build("/loginFun/primary_pwd_set").navigation();
      }

      public final boolean isApplicationAvilible(Context var1, String var2) {
         Intrinsics.checkNotNullParameter(var2, "appPackageName");

         Object var26;
         label193: {
            Throwable var10000;
            label197: {
               boolean var10001;
               try {
                  Result.Companion var3 = Result.Companion;
                  Companion var28 = (Companion)this;
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label197;
               }

               if (var1 != null) {
                  PackageManager var24;
                  try {
                     var24 = var1.getPackageManager();
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label197;
                  }

                  if (var24 != null) {
                     try {
                        var24.getPackageInfo(var2, 0);
                     } catch (Throwable var21) {
                        var10000 = var21;
                        var10001 = false;
                        break label197;
                     }
                  }
               }

               label182:
               try {
                  var26 = Result.constructor-impl(true);
                  break label193;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label182;
               }
            }

            Throwable var27 = var10000;
            Result.Companion var25 = Result.Companion;
            var26 = Result.constructor-impl(ResultKt.createFailure(var27));
         }

         if (Result.exceptionOrNull-impl(var26) != null) {
            var26 = false;
         }

         return (Boolean)var26;
      }

      public final boolean isShowOnLineHelp() {
         List var5 = (List)(new ArrayList());
         var5.add(17);
         var5.add(105);
         var5.add(24);
         boolean var4 = Intrinsics.areEqual(TPSKV.INSTANCE.getPowerApp(), "1");
         boolean var3 = true;
         boolean var2 = true;
         int var1;
         if (var4) {
            LoginBean var6 = this.getUserInfo();
            if (var6 != null) {
               List var12 = var6.getProductPowerVOS();
               if (var12 != null) {
                  Iterable var14 = (Iterable)var12;
                  if (!(var14 instanceof Collection) || !((Collection)var14).isEmpty()) {
                     Iterator var7 = var14.iterator();

                     while(var7.hasNext()) {
                        boolean var9;
                        label93: {
                           ProductPowerVOSBean var15 = (ProductPowerVOSBean)var7.next();
                           Iterable var8 = (Iterable)var5;
                           if (!(var8 instanceof Collection) || !((Collection)var8).isEmpty()) {
                              Iterator var16 = var8.iterator();

                              while(var16.hasNext()) {
                                 var1 = ((Number)var16.next()).intValue();
                                 if (var15 != null && var15.getProductPower() == var1) {
                                    var9 = true;
                                 } else {
                                    var9 = false;
                                 }

                                 if (var9) {
                                    var9 = true;
                                    break label93;
                                 }
                              }
                           }

                           var9 = false;
                        }

                        if (var9) {
                           return var2;
                        }
                     }
                  }

                  var2 = false;
                  return var2;
               }

               Void var13 = (Void)null;
            }
         }

         Iterable var10 = (Iterable)var5;
         if (!(var10 instanceof Collection) || !((Collection)var10).isEmpty()) {
            Iterator var11 = var10.iterator();

            while(var11.hasNext()) {
               var1 = ((Number)var11.next()).intValue();
               if (StringsKt.contains$default((CharSequence)TPSKV.INSTANCE.getPowerApp(), (CharSequence)String.valueOf(var1), false, 2, (Object)null)) {
                  var2 = var3;
                  return var2;
               }
            }
         }

         var2 = false;
         return var2;
      }

      public final boolean isSign() {
         return LoginUtils.isSign;
      }

      public final void openAppByPackageName(String var1) {
         Intrinsics.checkNotNullParameter(var1, "packageName");
         Application var3 = AppManagerKt.getApplication();
         Intent var2 = null;
         PackageManager var5;
         if (var3 != null) {
            var5 = var3.getPackageManager();
         } else {
            var5 = null;
         }

         if (var5 != null) {
            var2 = var5.getLaunchIntentForPackage(var1);
         }

         Application var4 = AppManagerKt.getApplication();
         if (var4 != null) {
            var4.startActivity(var2);
         }

      }

      public final void saveUserInfo(LoginBean var1, boolean var2, String var3, String var4) {
         if (var1 != null) {
            TokenInfoBean var8 = var1.getTokenVo();
            TPSKV var10;
            if (var8 != null) {
               var10 = TPSKV.INSTANCE;
               StringBuilder var9 = new StringBuilder();
               var9.append("Bearer ");
               var9.append(var8.getAccessToken());
               var10.setToken(var9.toString());
            }

            CharSequence var11 = (CharSequence)var3;
            boolean var7 = TextUtils.isEmpty(var11);
            boolean var6 = false;
            String var18;
            if (!var7) {
               TPSKV.INSTANCE.setLoginName(var3);
               List var17 = GsonUtil.GsonToList((String)TPS.INSTANCE.get("historyLoginName", "[]"), String.class);
               var17.remove(var3);
               var17.add(0, var3);
               if (var17.size() > 5) {
                  Intrinsics.checkNotNullExpressionValue(var17, "nameList");
                  CollectionsKt.removeLast(var17);
               }

               TPS var15 = TPS.INSTANCE;
               var18 = GsonUtil.bean2String(var17);
               Intrinsics.checkNotNullExpressionValue(var18, "bean2String(nameList)");
               var15.set("historyLoginName", var18);
            }

            var7 = TextUtils.equals((CharSequence)TPSKV.INSTANCE.getStudentId(), (CharSequence)String.valueOf(var1.getNewChineseStudentId()));
            var18 = "";
            if (!var7) {
               TPSKV.INSTANCE.setAge(0);
               TPSKV.INSTANCE.setBirthday("");
            }

            TPSKV.INSTANCE.setStudentId(String.valueOf(var1.getStudentId()));
            TPSKV.INSTANCE.setIsChild(var1.isChild());
            var10 = TPSKV.INSTANCE;
            String var16 = var1.getBirthday();
            if (var16 != null) {
               var16 = var16.substring(0, 10);
               Intrinsics.checkNotNullExpressionValue(var16, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
               var16 = null;
            }

            var10.setBirthday(var16);
            TPSKV.INSTANCE.setGender(var1.getGender());
            TPSKV.INSTANCE.setArea(var1.getRegion());
            TPSKV.INSTANCE.setStudySection(var1.getStudySection());
            TPSKV.INSTANCE.setIsGameOpen(var1.isExcitation());
            TPSKV var12 = TPSKV.INSTANCE;
            String var19 = var1.getSystemLoginName();
            var16 = var19;
            if (var19 == null) {
               var16 = "";
            }

            var12.setSystemLoginName(var16);
            TPSKV.INSTANCE.setStudentType(String.valueOf(var1.getStudentType()));
            TPSKV.INSTANCE.setLoginInfo((new Gson()).toJson(var1));
            TPSKV.INSTANCE.setAudioVisualVersion(var1.getAudioVisualVersion());
            TPS var20 = TPS.INSTANCE;
            var16 = LoginUtils.Companion.getIS_SHOW_PLAN();
            if (var1.isShowPlan() == 1) {
               var7 = true;
            } else {
               var7 = false;
            }

            var20.set(var16, var7);
            var20 = TPS.INSTANCE;
            var16 = LoginUtils.Companion.getIS_SHOW_HABIT_ALARM();
            if (var1.isShowHabitAlarm() == 1) {
               var7 = true;
            } else {
               var7 = false;
            }

            var20.set(var16, var7);
            TPS.INSTANCE.set(LoginUtils.Companion.getIS_SEND_PAYMENT(), var1.isSendPayment());
            TPS.INSTANCE.set(LoginUtils.Companion.getNEW_CHINESE_STU_ID(), var1.getNewChineseStudentId());
            if (var2) {
               TPSKV.INSTANCE.setPortraitUrl(var1.getPortraitUrl());
               TPSKV.INSTANCE.setStudentName(var1.getStudentName());
               if (var4 != null) {
                  var10 = TPSKV.INSTANCE;
                  var16 = var4.toLowerCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var16, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                  var10.setPassword(var16);
               }

               TPSKV.INSTANCE.setChineseInvalidTime(var1.getChineseInvalidTime());
               TPSKV.INSTANCE.setEngInvalidTime(var1.getInvalidTime());
               TPSKV.INSTANCE.setSendPaymentId(var1.getPaymentModeId());
               TPSKV.INSTANCE.setPrimaryApp(var1.getPrimary());
               var10 = TPSKV.INSTANCE;
               var16 = var1.getPower();
               if (var16 == null) {
                  var16 = var18;
               }

               var10.setPowerApp(var16);
               TPSKV.INSTANCE.setMobile(var1.getMobile());
               TPSKV.INSTANCE.setClassId(var1.getEclassId());
               TPSKV.INSTANCE.setIsInsure(var1.isInsure());
            }

            var16 = var1.getReservedInformation();
            if (var16 != null) {
               TPSKV.INSTANCE.setDeskTopReservedInformation(var16);
            }

            TPS.INSTANCE.set(SPType.SP_TYPE_USER, LoginUtils.Companion.getDESKTOP_LOGIN(), JsonUtil.INSTANCE.toJson(var1));
            var8 = var1.getTokenVo();
            if (var8 != null) {
               var16 = var8.getAccessToken();
               if (var16 != null) {
                  TPS.INSTANCE.set(SPType.SP_TYPE_USER, LoginUtils.Companion.getDESK_TOKEN(), var16);
               }
            }

            TPS.INSTANCE.set(SPType.SP_TYPE_USER, "is_init", true);
            TPS.INSTANCE.set(SPType.SP_TYPE_USER, LoginUtils.Companion.getIS_DESKTOP(), true);
            TPS.INSTANCE.set(SPType.SP_TYPE_USER, "imei", AppManagerKt.getIMEI());
            boolean var5;
            if (var11 != null && var11.length() != 0) {
               var5 = false;
            } else {
               var5 = true;
            }

            if (!var5) {
               TPS.INSTANCE.set(SPType.SP_TYPE_USER, LoginUtils.Companion.getNAME_DESKTOP(), var3);
            }

            label72: {
               CharSequence var14 = (CharSequence)var4;
               if (var14 != null) {
                  var5 = var6;
                  if (var14.length() != 0) {
                     break label72;
                  }
               }

               var5 = true;
            }

            if (!var5) {
               TPS.INSTANCE.set(SPType.SP_TYPE_USER, LoginUtils.Companion.getPWD_DESKTOP(), var4);
            }

            ThreadManager.Companion.getINSTANCE().setExecutors(LoginUtils$Companion$$ExternalSyntheticLambda0.INSTANCE);
            String var13 = var1.getCountryCode();
            if (var13 != null) {
               TPSKV.INSTANCE.setCountryCode(var13);
            }
         }

      }

      public final void sendBroadcast() {
         Intent var2 = new Intent("Broadcast_to_login");
         Application var1 = AppManagerKt.getApplication();
         String var3;
         if (var1 != null) {
            var3 = var1.getPackageName();
         } else {
            var3 = null;
         }

         var2.setPackage(var3);
         var1 = AppManagerKt.getApplication();
         if (var1 != null) {
            var1.sendBroadcast(var2);
         }

      }

      public final void sendEyeProtestBroadcast() {
         Intent var2 = new Intent("com.tpln.protection.lib.start");
         Application var1 = AppManagerKt.getApplication();
         String var3;
         if (var1 != null) {
            var3 = var1.getPackageName();
         } else {
            var3 = null;
         }

         var2.setPackage(var3);
         var2.setFlags(32);
         var1 = AppManagerKt.getApplication();
         if (var1 != null) {
            var1.sendBroadcast(var2);
         }

      }

      public final void setAgreementCode(String var1) {
         LoginUtils.agreementCode = var1;
      }

      public final void setHtmlUrl(String var1) {
         LoginUtils.htmlUrl = var1;
      }

      public final void setSign(boolean var1) {
         LoginUtils.isSign = var1;
      }

      public final void toHomeOrOther(LoginBean var1, Activity var2, LoginActivity var3, boolean var4) {
         Intrinsics.checkNotNullParameter(var2, "context");
         Object var9 = null;
         Object var10 = null;
         boolean var6 = true;
         boolean var5;
         String var27;
         if (!var4) {
            Iterator var12;
            Integer var20;
            label269: {
               if (var1 != null) {
                  List var7 = var1.getProductPowerVOS();
                  if (var7 != null) {
                     Iterable var8 = (Iterable)var7;
                     Collection var21 = (Collection)(new ArrayList());
                     var12 = var8.iterator();

                     while(var12.hasNext()) {
                        Object var22 = var12.next();
                        ProductPowerVOSBean var11 = (ProductPowerVOSBean)var22;
                        if (var11 != null && var11.getProductType() == 1) {
                           var5 = true;
                        } else {
                           var5 = false;
                        }

                        if (var5) {
                           var21.add(var22);
                        }
                     }

                     Iterator var24 = ((Iterable)((List)var21)).iterator();

                     while(true) {
                        var20 = null;

                        while(true) {
                           if (!var24.hasNext()) {
                              break label269;
                           }

                           ProductPowerVOSBean var23 = (ProductPowerVOSBean)var24.next();
                           if (var23 == null) {
                              break;
                           }

                           var20 = var23.getProductPower();
                        }
                     }
                  }
               }

               var20 = null;
            }

            if (var20 != null) {
               int var19 = ((Number)var20).intValue();
               TPSKV.INSTANCE.setProductType(String.valueOf(var19));
            }

            List var25;
            if (var1 != null) {
               var25 = var1.getAgreementInfoList();
            } else {
               var25 = null;
            }

            this.setSign(true);
            this.setHtmlUrl("");
            this.setAgreementCode("");
            if (!TPSKV.INSTANCE.getIsInsure() && !AppManagerKt.isInternationChannel()) {
               if (var25 != null) {
                  label277: {
                     if (FunctionsKt.isChildAgeStage()) {
                        var12 = var25.iterator();

                        while(var12.hasNext()) {
                           AgreementInfoList var31 = (AgreementInfoList)var12.next();
                           if (var31.getTenantId() != null && StringsKt.equals$default(var31.getTenantId(), "8", false, 2, (Object)null) && Intrinsics.areEqual(var31.getProductPower(), var20)) {
                              LoginUtils.Companion.setSign(var31.isSign());
                              LoginUtils.Companion.setHtmlUrl(var31.getAgreementUrl());
                              LoginUtils.Companion.setAgreementCode(var31.getAgreementCode());
                              break label277;
                           }
                        }
                     }

                     Iterator var30 = var25.iterator();

                     while(var30.hasNext()) {
                        AgreementInfoList var28 = (AgreementInfoList)var30.next();
                        if (var28.getTenantId() != null && StringsKt.equals$default(var28.getTenantId(), "8", false, 2, (Object)null)) {
                           LoginUtils.Companion.setSign(var28.isSign());
                           LoginUtils.Companion.setHtmlUrl(var28.getAgreementUrl());
                           LoginUtils.Companion.setAgreementCode(var28.getAgreementCode());
                           break;
                        }
                     }
                  }
               }
            } else {
               if (var1 != null) {
                  var20 = var1.isLogined();
               } else {
                  var20 = null;
               }

               Integer var26;
               if (var1 != null) {
                  var26 = var1.getIS_LOGINED_YES();
               } else {
                  var26 = null;
               }

               this.setSign(Intrinsics.areEqual(var20, var26) ^ true);
               if (var1 != null) {
                  var27 = var1.getCompanyProtocol();
               } else {
                  var27 = null;
               }

               this.setHtmlUrl(var27);
            }
         }

         CharSequence var32 = (CharSequence)this.getHtmlUrl();
         if (var32 != null && var32.length() != 0) {
            var5 = false;
         } else {
            var5 = true;
         }

         if (!var5) {
            TPS var33 = TPS.INSTANCE;
            String var29 = this.getHtmlUrl();
            var27 = var29;
            if (var29 == null) {
               var27 = "";
            }

            var33.set("htmlUrl", var27);
         }

         if (!this.isSign() && !var4) {
            this.goToAgreement(var1, var2);
         } else {
            if (var1 != null && var1.isLogined() == 0) {
               var5 = true;
            } else {
               var5 = false;
            }

            if (var5 && !AppManagerKt.isInternationChannel()) {
               this.gotoSetPrimaryPWD();
            } else {
               if (var1 != null && var1.getLoginAnswerStatus() == 0) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               if (var5 && var1.isAllowSecurityQuestionLogin() == 1) {
                  UtilExtsKt.todo(var3, (Function0)(new Function0<Unit>(var2) {
                     final Activity $context;

                     {
                        this.$context = var1;
                     }

                     public final void invoke() {
                        ActivityKt.openForResult(this.$context, SecuritySetActivity.class, (Intent)null, 2200);
                     }
                  }), (Function0)(new Function0<Unit>(var3) {
                     final LoginActivity $loginActivity;

                     {
                        this.$loginActivity = var1;
                     }

                     public final Unit invoke() {
                        LoginActivity var1 = this.$loginActivity;
                        Unit var2;
                        if (var1 != null) {
                           var1.showSecuritySetDialog();
                           var2 = Unit.INSTANCE;
                        } else {
                           var2 = null;
                        }

                        return var2;
                     }
                  }));
               } else {
                  String var15;
                  if (var1 != null) {
                     var15 = var1.getRealGradeId();
                  } else {
                     var15 = null;
                  }

                  label190: {
                     if (!StringsKt.equals$default(var15, "0", false, 2, (Object)null)) {
                        if (var1 != null && var1.getProvinceId() == 0) {
                           var5 = true;
                        } else {
                           var5 = false;
                        }

                        if (!var5) {
                           if (var1 != null && var1.getProvinceId() == -1) {
                              var5 = true;
                           } else {
                              var5 = false;
                           }

                           if (!var5) {
                              break label190;
                           }
                        }
                     }

                     if (!AppManagerKt.isInternationChannel()) {
                        Postcard var16 = ARouter.getInstance().build("/loginFun/infoset");
                        if (var16 != null) {
                           var16 = var16.withBoolean("isfromJump", true);
                           if (var16 != null) {
                              Postcard var13 = var16.withParcelable("LoginBean", (Parcelable)var1);
                              if (var13 != null) {
                                 var13.navigation();
                              }

                              return;
                           }
                        }

                        return;
                     }
                  }

                  if (var1 != null && var1.isInsure()) {
                     var5 = var6;
                  } else {
                     var5 = false;
                  }

                  if (var5) {
                     Intent var14;
                     Application var17;
                     PackageManager var18;
                     if (Intrinsics.areEqual(AppManagerKt.getMetaDataByString("NETWORK_ENV"), "qa")) {
                        if (!this.isApplicationAvilible((Context)AppManagerKt.getApplication(), "com.ReadApp.client")) {
                           if (var3 != null) {
                              L.d("loginActivity");
                              if (!var3.isFinishing()) {
                                 UIExtsKt.toast((Activity)var3, R.string.check_is_english);
                                 var3.getIEng();
                              }

                              return;
                           }

                           ARouter.getInstance().build("/loginFun/openLogin").addFlags(268468224).navigation();
                           return;
                        }

                        var17 = AppManagerKt.getApplication();
                        var14 = (Intent)var10;
                        if (var17 != null) {
                           var18 = var17.getPackageManager();
                           var14 = (Intent)var10;
                           if (var18 != null) {
                              var14 = var18.getLaunchIntentForPackage("com.ReadApp.client");
                           }
                        }

                        var17 = AppManagerKt.getApplication();
                        if (var17 != null) {
                           var17.startActivity(var14);
                        }

                        TPSKV.INSTANCE.setToken("");
                     } else {
                        if (!this.isApplicationAvilible((Context)AppManagerKt.getApplication(), "com.ReadApp.client")) {
                           if (var3 != null) {
                              L.d("loginActivity");
                              if (!var3.isFinishing()) {
                                 UIExtsKt.toast((Activity)var3, R.string.check_is_english);
                                 var3.getIEng();
                              }

                              return;
                           }

                           ARouter.getInstance().build("/loginFun/openLogin").addFlags(268468224).navigation();
                           return;
                        }

                        var17 = AppManagerKt.getApplication();
                        var14 = (Intent)var9;
                        if (var17 != null) {
                           var18 = var17.getPackageManager();
                           var14 = (Intent)var9;
                           if (var18 != null) {
                              var14 = var18.getLaunchIntentForPackage("com.ReadApp.client");
                           }
                        }

                        var17 = AppManagerKt.getApplication();
                        if (var17 != null) {
                           var17.startActivity(var14);
                        }

                        TPSKV.INSTANCE.setToken("");
                     }
                  } else {
                     ARouter.getInstance().build("/homeFun/openHome").addFlags(268468224).navigation();
                     if (var3 != null) {
                        var3.finish();
                     }
                  }
               }
            }
         }

      }

      public final void toHomeOrOtherAfterAgreement(LoginBean var1, Activity var2, LoginActivity var3) {
         Intrinsics.checkNotNullParameter(var2, "context");
         this.toHomeOrOther(var1, var2, var3, true);
      }
   }
}
