package com.tpln.clauncher.utils;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppInstallUtilsKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.desktop_login.bean.ApplicationItem;
import com.tpln.desktop_login.update.VersionUpdateApplicationManager;
import com.tpln.desktop_login.view.DeskTopCommonDialog;
import com.tpln.desktop_login.view.PayRenewalDialog;
import com.tpln.view.widget.okgo.GsonUtil;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"},
   d2 = {"Lcom/tpln/clauncher/utils/ProcessUtils;", "", "()V", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ProcessUtils {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);

   @Metadata(
      d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ \u0010\f\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006J\"\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011J?\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062'\b\u0002\u0010\u0014\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\r\u0018\u00010\u0015J\u0006\u0010\u0019\u001a\u00020\rJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011J\u0010\u0010\u001d\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0011J\"\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00112\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0011J\u000e\u0010\"\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0011¨\u0006#"},
      d2 = {"Lcom/tpln/clauncher/utils/ProcessUtils$Companion;", "", "()V", "actionApplicationDownload", "", "context", "Landroid/content/Context;", "editionVO", "Lcom/tpln/desktop_login/bean/ApplicationItem;", "versionManager", "Lcom/tpln/desktop_login/update/VersionUpdateApplicationManager;", "actionApplicationUpdate", "actionDownload", "", "actionEnterApp", "item", "pushData", "", "actionHasPower", "t", "payClick", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "payProductType", "checkMathDebugPkg", "getVersion", "", "packageName", "isPastDate", "str", "showTipsDialog", "content", "title", "silentUninstall", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      // $FF: synthetic method
      public static void actionEnterApp$default(Companion var0, Context var1, ApplicationItem var2, String var3, int var4, Object var5) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         var0.actionEnterApp(var1, var2, var3);
      }

      // $FF: synthetic method
      public static boolean actionHasPower$default(Companion var0, ApplicationItem var1, Context var2, Function1 var3, int var4, Object var5) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         return var0.actionHasPower(var1, var2, var3);
      }

      // $FF: synthetic method
      public static void showTipsDialog$default(Companion var0, Context var1, String var2, String var3, int var4, Object var5) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         var0.showTipsDialog(var1, var2, var3);
      }

      public final boolean actionApplicationDownload(Context var1, ApplicationItem var2, VersionUpdateApplicationManager var3) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Intrinsics.checkNotNullParameter(var2, "editionVO");
         Intrinsics.checkNotNullParameter(var3, "versionManager");
         if (!AppUtils.isAppInstalled(var2.getPackageName())) {
            if (!NetworkUtilsKt.isWifi()) {
               DeskTopCommonDialog var4 = new DeskTopCommonDialog(var1, ResourceUtils.getString(2131820675), 2131821415, (SpannableStringBuilder)null, 0, false, true, false, ResourceUtils.getString(2131820655), ResourceUtils.getString(2131820656), (String)null, false, true, 0, 2131165559, var2.getAppSize(), (String)null, 76984, (DefaultConstructorMarker)null);
               var4.setClickTwoEvent((Function1)(new Function1<Integer, Unit>(var4, var2, var3, var1) {
                  final Context $context;
                  final DeskTopCommonDialog $dialog;
                  final ApplicationItem $editionVO;
                  final VersionUpdateApplicationManager $versionManager;

                  {
                     this.$dialog = var1;
                     this.$editionVO = var2;
                     this.$versionManager = var3;
                     this.$context = var4;
                  }

                  public final void invoke(int var1) {
                     if (var1 == 0) {
                        this.$dialog.dismiss();
                     } else {
                        this.$dialog.dismiss();
                        ProcessUtils.Companion.actionDownload(this.$editionVO, this.$versionManager, this.$context);
                     }

                  }
               }));
               var4.show();
               return true;
            } else {
               this.actionDownload(var2, var3, var1);
               return true;
            }
         } else {
            return false;
         }
      }

      public final boolean actionApplicationUpdate(Context var1, ApplicationItem var2, VersionUpdateApplicationManager var3) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Intrinsics.checkNotNullParameter(var2, "editionVO");
         Intrinsics.checkNotNullParameter(var3, "versionManager");
         int var4 = this.getVersion(var2.getPackageName());
         if (AppInstallUtilsKt.isInstallApkByName(var2.getPackageName(), (Context)AppManagerKt.getApplication()) && var4 < var2.getVersionCode() && var4 < var2.getLowestVersion()) {
            DeskTopCommonDialog var5 = new DeskTopCommonDialog(var1, ResourceUtils.getString(2131820676), 2131821415, (SpannableStringBuilder)null, 0, false, true, false, ResourceUtils.getString(2131820655), ResourceUtils.getString(2131820656), (String)null, false, true, 0, 2131165559, var2.getAppSize(), (String)null, 76984, (DefaultConstructorMarker)null);
            var5.setClickTwoEvent((Function1)(new Function1<Integer, Unit>(var5, var2, var3, var1) {
               final Context $context;
               final DeskTopCommonDialog $dialog;
               final ApplicationItem $editionVO;
               final VersionUpdateApplicationManager $versionManager;

               {
                  this.$dialog = var1;
                  this.$editionVO = var2;
                  this.$versionManager = var3;
                  this.$context = var4;
               }

               public final void invoke(int var1) {
                  if (var1 == 0) {
                     this.$dialog.dismiss();
                  } else {
                     this.$dialog.dismiss();
                     ProcessUtils.Companion.actionDownload(this.$editionVO, this.$versionManager, this.$context);
                  }

               }
            }));
            var5.show();
            return true;
         } else {
            return false;
         }
      }

      public final void actionDownload(ApplicationItem var1, VersionUpdateApplicationManager var2, Context var3) {
         Intrinsics.checkNotNullParameter(var2, "versionManager");
         Intrinsics.checkNotNullParameter(var3, "context");
         var2.downApplication(var3, var1);
      }

      public final void actionEnterApp(Context var1, ApplicationItem var2, String var3) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Intrinsics.checkNotNullParameter(var2, "item");
         BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, var2, var3, (Continuation)null) {
            final Context $context;
            final ApplicationItem $item;
            final String $pushData;
            int label;

            {
               this.$context = var1;
               this.$item = var2;
               this.$pushData = var3;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(this.$context, this.$item, this.$pushData, var2));
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  Context var7 = this.$context;
                  ApplicationItem var4 = this.$item;
                  String var6 = this.$pushData;
                  PackageManager var5 = var7.getPackageManager();
                  Intrinsics.checkNotNullExpressionValue(var5, "ctx.packageManager");
                  Intent var10 = var5.getLaunchIntentForPackage(var4.getPackageName());
                  if (var10 != null) {
                     var10.putExtra("loginInfo", TPSKV.INSTANCE.getLoginInfo());
                  }

                  if (var10 != null) {
                     var10.putExtra("appInfo", GsonUtil.bean2String(var4));
                  }

                  if (var10 != null) {
                     var10.putExtra("pwd", TPSKV.INSTANCE.getPassword());
                  }

                  if (var10 != null) {
                     var10.putExtra("loginName", TPSKV.INSTANCE.getLoginName());
                  }

                  if (var10 != null) {
                     var10.putExtra("token", TPSKV.INSTANCE.getToken());
                  }

                  if (var10 != null) {
                     var10.putExtra("imei", TPSKV.INSTANCE.getImei());
                  }

                  if (var10 != null) {
                     var10.putExtra("padType", AppManagerKt.getDeviceType().name());
                  }

                  if (var6 != null && var10 != null) {
                     var10.putExtra("pushData", var6);
                  }

                  CoroutineContext var9 = (CoroutineContext)Dispatchers.getMain();
                  Function2 var8 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var10, var7, (Continuation)null) {
                     final Context $ctx;
                     final Intent $it;
                     int label;

                     {
                        this.$it = var1;
                        this.$ctx = var2;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.$it, this.$ctx, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                           ResultKt.throwOnFailure(var1);

                           Exception var10000;
                           label32: {
                              boolean var10001;
                              Intent var4;
                              try {
                                 var4 = this.$it;
                              } catch (Exception var3) {
                                 var10000 = var3;
                                 var10001 = false;
                                 break label32;
                              }

                              if (var4 == null) {
                                 return Unit.INSTANCE;
                              }

                              try {
                                 this.$ctx.startActivity(var4);
                                 return Unit.INSTANCE;
                              } catch (Exception var2) {
                                 var10000 = var2;
                                 var10001 = false;
                              }
                           }

                           Exception var5 = var10000;
                           var5.printStackTrace();
                           return Unit.INSTANCE;
                        } else {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }
                  });
                  this.label = 1;
                  if (BuildersKt.withContext(var9, var8, this) == var3) {
                     return var3;
                  }
               }

               return Unit.INSTANCE;
            }
         }), 2, (Object)null);
      }

      public final boolean actionHasPower(ApplicationItem var1, Context var2, Function1<? super String, Unit> var3) {
         Intrinsics.checkNotNullParameter(var1, "t");
         Intrinsics.checkNotNullParameter(var2, "context");
         if ((Intrinsics.areEqual(var1.getPackageName(), "com.ReadApp.client") || Intrinsics.areEqual(var1.getPackageName(), "com.ReadApp.client")) && var1.getVersionType() == 102) {
            return true;
         } else {
            Map var8 = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(1, "iEnglish"), TuplesKt.to(2, "read"), TuplesKt.to(9, "iMaths")});
            boolean var4;
            if (!var1.getPowerStatus() && TPSKV.INSTANCE.getPrimaryApp() == 1 && var8.keySet().contains(var1.getVersionType())) {
               var4 = true;
            } else {
               var4 = false;
            }

            boolean var5;
            if (var1.isNeedPay() == 1) {
               var5 = true;
            } else {
               var5 = false;
            }

            String var7 = "";
            if (!var4 && !var5) {
               if (var1.getPowerStatus()) {
                  return true;
               } else {
                  String var10;
                  DeskTopCommonDialog var11;
                  StringCompanionObject var13;
                  String var14;
                  int var15;
                  if (!TextUtils.isEmpty((CharSequence)var1.getInvalidTime()) && this.isPastDate(var1.getInvalidTime())) {
                     var13 = StringCompanionObject.INSTANCE;
                     boolean var6 = Intrinsics.areEqual(var1.getPackageName(), "com.ReadApp.client");
                     var15 = 2131820747;
                     if (!var6 && !Intrinsics.areEqual(var1.getPackageName(), "com.ReadApp.client")) {
                        if (var1.getVersionType() != 24) {
                           var15 = 2131821282;
                        }
                     } else if (var1.getVersionType() == 1 || var1.getVersionType() == 109) {
                        var15 = 2131820748;
                     }

                     var14 = ResourceUtils.getString(var15);
                     if (var14 == null) {
                        var14 = var7;
                     }

                     var10 = String.format(var14, Arrays.copyOf(new Object[]{var1.getAppName(), var1.getInvalidTime()}, 2));
                     Intrinsics.checkNotNullExpressionValue(var10, "format(format, *args)");
                     var11 = new DeskTopCommonDialog(var2, var10, 2131821406, (SpannableStringBuilder)null, 0, true, false, false, (String)null, (String)null, (String)null, false, false, 0, 0, (String)null, (String)null, 131032, (DefaultConstructorMarker)null);
                     var11.setClickEvent((Function0)(new Function0<Unit>(var11) {
                        final DeskTopCommonDialog $dialog;

                        {
                           this.$dialog = var1;
                        }

                        public final void invoke() {
                           this.$dialog.dismiss();
                        }
                     }));
                     var11.show();
                  } else {
                     var13 = StringCompanionObject.INSTANCE;
                     if (!Intrinsics.areEqual(var1.getPackageName(), "com.ReadApp.client") && !Intrinsics.areEqual(var1.getPackageName(), "com.ReadApp.client")) {
                        var15 = 2131821185;
                     } else if (var1.getVersionType() != 1 && var1.getVersionType() != 109) {
                        var15 = 2131821186;
                     } else {
                        var15 = 2131821187;
                     }

                     var14 = ResourceUtils.getString(var15);
                     if (var14 == null) {
                        var14 = var7;
                     }

                     var10 = String.format(var14, Arrays.copyOf(new Object[]{var1.getAppName()}, 1));
                     Intrinsics.checkNotNullExpressionValue(var10, "format(format, *args)");
                     var11 = new DeskTopCommonDialog(var2, var10, 2131821405, (SpannableStringBuilder)null, 0, true, false, false, (String)null, (String)null, (String)null, false, false, 0, 0, (String)null, (String)null, 131032, (DefaultConstructorMarker)null);
                     var11.setClickEvent((Function0)(new Function0<Unit>(var11) {
                        final DeskTopCommonDialog $dialog;

                        {
                           this.$dialog = var1;
                        }

                        public final void invoke() {
                           this.$dialog.dismiss();
                        }
                     }));
                     var11.show();
                  }

                  return false;
               }
            } else {
               PayRenewalDialog var9;
               String var12;
               if ((TextUtils.isEmpty((CharSequence)var1.getInvalidTime()) || !this.isPastDate(var1.getInvalidTime())) && !var5) {
                  var9 = new PayRenewalDialog(var2);
                  var12 = var1.getSubjectName();
                  if (var12 != null) {
                     var7 = var12;
                  }

                  var9.buildNoPower(var7).setRightBtn((Function0)(new Function0<Unit>(var3, var8, var1) {
                     final Function1<String, Unit> $payClick;
                     final Map<Integer, String> $payList;
                     final ApplicationItem $t;

                     {
                        this.$payClick = var1;
                        this.$payList = var2;
                        this.$t = var3;
                     }

                     public final void invoke() {
                        Function1 var3 = this.$payClick;
                        if (var3 != null) {
                           String var2 = (String)this.$payList.get(this.$t.getVersionType());
                           String var1 = var2;
                           if (var2 == null) {
                              var1 = "iEnglish";
                           }

                           var3.invoke(var1);
                        }

                     }
                  })).show();
               } else {
                  var9 = new PayRenewalDialog(var2);
                  var12 = var1.getSubjectName();
                  if (var12 != null) {
                     var7 = var12;
                  }

                  var9.buildRenewal(var7).setRightBtn((Function0)(new Function0<Unit>(var3, var8, var1) {
                     final Function1<String, Unit> $payClick;
                     final Map<Integer, String> $payList;
                     final ApplicationItem $t;

                     {
                        this.$payClick = var1;
                        this.$payList = var2;
                        this.$t = var3;
                     }

                     public final void invoke() {
                        Function1 var3 = this.$payClick;
                        if (var3 != null) {
                           String var2 = (String)this.$payList.get(this.$t.getVersionType());
                           String var1 = var2;
                           if (var2 == null) {
                              var1 = "iEnglish";
                           }

                           var3.invoke(var1);
                        }

                     }
                  })).show();
               }

               return false;
            }
         }
      }

      public final void checkMathDebugPkg() {
         if (AppUtils.isAppInstalled("com.tpln.mathgame") && this.getVersion("com.tpln.mathgame") <= 33) {
            ProcessUtils.Companion.silentUninstall("com.tpln.mathgame");
            L.d("uninstall math debug pkg success");
         }

      }

      public final int getVersion(String var1) {
         Intrinsics.checkNotNullParameter(var1, "packageName");
         int var2 = 0;
         Integer var4 = 0;

         Integer var12;
         label49: {
            Exception var10000;
            label53: {
               Application var5;
               boolean var10001;
               try {
                  var5 = AppManagerKt.getApplication();
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label53;
               }

               PackageInfo var10;
               label44: {
                  if (var5 != null) {
                     PackageManager var13;
                     try {
                        var13 = var5.getPackageManager();
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label53;
                     }

                     if (var13 != null) {
                        try {
                           var10 = var13.getPackageInfo(var1, 0);
                           break label44;
                        } catch (Exception var7) {
                           var10000 = var7;
                           var10001 = false;
                           break label53;
                        }
                     }
                  }

                  var10 = null;
               }

               if (var10 == null) {
                  var12 = null;
                  break label49;
               }

               int var3;
               try {
                  var3 = var10.versionCode;
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label53;
               }

               var12 = var3;
               break label49;
            }

            Exception var11 = var10000;
            var11.printStackTrace();
            var12 = var4;
         }

         if (var12 != null) {
            var2 = var12;
         }

         return var2;
      }

      public final boolean isPastDate(String var1) {
         Date var6 = new Date();
         boolean var4 = TextUtils.isEmpty((CharSequence)var1);
         boolean var3 = true;
         boolean var2 = var3;
         if (!var4) {
            try {
               SimpleDateFormat var5 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
               var2 = var5.parse(var1).before(var6);
            } catch (ParseException var7) {
               var2 = var3;
            }
         }

         return var2;
      }

      public final void showTipsDialog(Context var1, String var2, String var3) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Intrinsics.checkNotNullParameter(var2, "content");
         int var4;
         if (var3 != null) {
            var4 = -1;
         } else {
            Companion var5 = (Companion)this;
            var4 = 2131821409;
         }

         DeskTopCommonDialog var6 = new DeskTopCommonDialog(var1, var2, var4, (SpannableStringBuilder)null, 0, true, false, false, (String)null, (String)null, (String)null, false, false, 0, 0, (String)null, var3, 65496, (DefaultConstructorMarker)null);
         var6.setClickEvent((Function0)(new Function0<Unit>(var6) {
            final DeskTopCommonDialog $dialog;

            {
               this.$dialog = var1;
            }

            public final void invoke() {
               this.$dialog.dismiss();
            }
         }));
         var6.show();
      }

      public final void silentUninstall(String var1) {
         Intrinsics.checkNotNullParameter(var1, "packageName");
         MdmUtils.Companion.getINSTANCE().silentUninstall(var1);
      }
   }
}
