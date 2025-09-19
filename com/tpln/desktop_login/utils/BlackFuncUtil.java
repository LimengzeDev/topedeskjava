package com.tpln.desktop_login.utils;

import com.tpln.core.storage.TPS;
import com.tpln.desktop_login.bean.FunctionSwitchBean;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\rJ\u0006\u0010\u0012\u001a\u00020\rJ\u0006\u0010\u0013\u001a\u00020\rJ\u0006\u0010\u0014\u001a\u00020\rJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rH\u0002J\u0014\u0010\u0018\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aJ\u0010\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rH\u0002J\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rH\u0002J\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rH\u0002J\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rH\u0002J\u0010\u0010 \u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rH\u0002J\u0010\u0010!\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rH\u0002J\u0010\u0010\"\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006#"},
   d2 = {"Lcom/tpln/desktop_login/utils/BlackFuncUtil;", "", "()V", "FUNC_KEY_ACCOUNT_UP", "", "FUNC_KEY_CUSTOMER_SERVICE", "FUNC_KEY_DAILY_PLAN", "FUNC_KEY_LANGUAGE_CONTROLLER", "FUNC_KEY_MATH_TRANSFER", "FUNC_KEY_NETTY_MSG_PUSH", "FUNC_KEY_TRUMPET", "FUNC_KEY_WEEKLY_PLAN", "getAccountUp", "", "getCustomerService", "getDailyPlan", "getLanguageController", "getMathTransfer", "getNettyMsgPush", "getTrumpet", "getWeeklyPlan", "refreshAccountUp", "", "isOpen", "refreshBlackFuncListConfig", "functionSwitchList", "", "Lcom/tpln/desktop_login/bean/FunctionSwitchBean;", "refreshCustomerService", "refreshDailyPlan", "refreshLanguageController", "refreshMathTransfer", "refreshNettyMsgPush", "refreshTrumpet", "refreshWeeklyPlan", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class BlackFuncUtil {
   public static final String FUNC_KEY_ACCOUNT_UP = "desktopeAccountUp";
   public static final String FUNC_KEY_CUSTOMER_SERVICE = "desktopeCustomerService";
   public static final String FUNC_KEY_DAILY_PLAN = "desktopeDailyPlan";
   public static final String FUNC_KEY_LANGUAGE_CONTROLLER = "desktopelanguageController";
   public static final String FUNC_KEY_MATH_TRANSFER = "desktopeMathTransfer";
   public static final String FUNC_KEY_NETTY_MSG_PUSH = "desktopeSendMessgae";
   public static final String FUNC_KEY_TRUMPET = "desktopeTrumpet";
   public static final String FUNC_KEY_WEEKLY_PLAN = "desktopeWeeklyPlan";
   public static final BlackFuncUtil INSTANCE = new BlackFuncUtil();

   private BlackFuncUtil() {
   }

   private final void refreshAccountUp(boolean var1) {
      TPS.INSTANCE.set("desktopeAccountUp", var1);
   }

   private final void refreshCustomerService(boolean var1) {
      TPS.INSTANCE.set("desktopeCustomerService", var1);
   }

   private final void refreshDailyPlan(boolean var1) {
      TPS.INSTANCE.set("desktopeDailyPlan", var1);
   }

   private final void refreshLanguageController(boolean var1) {
      TPS.INSTANCE.set("desktopelanguageController", var1);
   }

   private final void refreshMathTransfer(boolean var1) {
      TPS.INSTANCE.set("desktopeMathTransfer", var1);
   }

   private final void refreshNettyMsgPush(boolean var1) {
      TPS.INSTANCE.set("desktopeSendMessgae", var1);
   }

   private final void refreshTrumpet(boolean var1) {
      TPS.INSTANCE.set("desktopeTrumpet", var1);
   }

   private final void refreshWeeklyPlan(boolean var1) {
      TPS.INSTANCE.set("desktopeWeeklyPlan", var1);
   }

   public final boolean getAccountUp() {
      return (Boolean)TPS.INSTANCE.get("desktopeAccountUp", true);
   }

   public final boolean getCustomerService() {
      return (Boolean)TPS.INSTANCE.get("desktopeCustomerService", true);
   }

   public final boolean getDailyPlan() {
      return (Boolean)TPS.INSTANCE.get("desktopeDailyPlan", true);
   }

   public final boolean getLanguageController() {
      return (Boolean)TPS.INSTANCE.get("desktopelanguageController", true);
   }

   public final boolean getMathTransfer() {
      return (Boolean)TPS.INSTANCE.get("desktopeMathTransfer", true);
   }

   public final boolean getNettyMsgPush() {
      return (Boolean)TPS.INSTANCE.get("desktopeSendMessgae", true);
   }

   public final boolean getTrumpet() {
      return (Boolean)TPS.INSTANCE.get("desktopeTrumpet", true);
   }

   public final boolean getWeeklyPlan() {
      return (Boolean)TPS.INSTANCE.get("desktopeWeeklyPlan", true);
   }

   public final void refreshBlackFuncListConfig(List<FunctionSwitchBean> var1) {
      Intrinsics.checkNotNullParameter(var1, "functionSwitchList");
      this.refreshLanguageController(true);
      this.refreshDailyPlan(true);
      this.refreshCustomerService(true);
      this.refreshTrumpet(true);
      this.refreshAccountUp(true);
      this.refreshMathTransfer(true);
      this.refreshWeeklyPlan(true);
      this.refreshNettyMsgPush(true);
      if (((Collection)var1).isEmpty() ^ true) {
         Iterator var12 = ((Iterable)var1).iterator();

         while(true) {
            while(true) {
               FunctionSwitchBean var10;
               String var11;
               do {
                  if (!var12.hasNext()) {
                     return;
                  }

                  var10 = (FunctionSwitchBean)var12.next();
                  var11 = var10.getFunctionCode();
               } while(var11 == null);

               int var2 = var11.hashCode();
               boolean var7 = false;
               boolean var9 = false;
               boolean var4 = false;
               boolean var5 = false;
               boolean var8 = false;
               boolean var6 = false;
               boolean var3 = false;
               Integer var13;
               BlackFuncUtil var14;
               switch (var2) {
                  case -1665730403:
                     if (!var11.equals("desktopelanguageController")) {
                        break;
                     }

                     var13 = var10.getSwitchStatus();
                     if (var13 != null && var13 == 1) {
                        INSTANCE.refreshLanguageController(true);
                        break;
                     }

                     INSTANCE.refreshLanguageController(false);
                     break;
                  case -1286865540:
                     if (var11.equals("desktopeMathTransfer")) {
                        var14 = INSTANCE;
                        var13 = var10.getSwitchStatus();
                        if (var13 == null) {
                           var3 = var6;
                        } else {
                           var3 = var6;
                           if (var13 == 1) {
                              var3 = true;
                           }
                        }

                        var14.refreshMathTransfer(var3);
                     }
                     break;
                  case -1180680205:
                     if (var11.equals("desktopeWeeklyPlan")) {
                        var14 = INSTANCE;
                        var13 = var10.getSwitchStatus();
                        if (var13 == null) {
                           var3 = var8;
                        } else {
                           var3 = var8;
                           if (var13 == 1) {
                              var3 = true;
                           }
                        }

                        var14.refreshWeeklyPlan(var3);
                     }
                     break;
                  case -903478802:
                     if (var11.equals("desktopeCustomerService")) {
                        var14 = INSTANCE;
                        var13 = var10.getSwitchStatus();
                        if (var13 == null) {
                           var3 = var5;
                        } else {
                           var3 = var5;
                           if (var13 == 1) {
                              var3 = true;
                           }
                        }

                        var14.refreshCustomerService(var3);
                     }
                     break;
                  case -196457536:
                     if (var11.equals("desktopeTrumpet")) {
                        var14 = INSTANCE;
                        var13 = var10.getSwitchStatus();
                        if (var13 == null) {
                           var3 = var4;
                        } else {
                           var3 = var4;
                           if (var13 == 1) {
                              var3 = true;
                           }
                        }

                        var14.refreshTrumpet(var3);
                     }
                     break;
                  case -33357406:
                     if (var11.equals("desktopeSendMessgae")) {
                        var14 = INSTANCE;
                        var13 = var10.getSwitchStatus();
                        if (var13 == null) {
                           var3 = var9;
                        } else {
                           var3 = var9;
                           if (var13 == 1) {
                              var3 = true;
                           }
                        }

                        var14.refreshNettyMsgPush(var3);
                     }
                     break;
                  case 1059363807:
                     if (var11.equals("desktopeAccountUp")) {
                        var14 = INSTANCE;
                        var13 = var10.getSwitchStatus();
                        if (var13 == null) {
                           var3 = var7;
                        } else {
                           var3 = var7;
                           if (var13 == 1) {
                              var3 = true;
                           }
                        }

                        var14.refreshAccountUp(var3);
                     }
                     break;
                  case 1688274713:
                     if (var11.equals("desktopeDailyPlan")) {
                        var14 = INSTANCE;
                        var13 = var10.getSwitchStatus();
                        if (var13 != null && var13 == 1) {
                           var3 = true;
                        }

                        var14.refreshDailyPlan(var3);
                     }
               }
            }
         }
      }
   }
}
