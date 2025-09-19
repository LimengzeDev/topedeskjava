package com.tpln.clauncher.broadcast;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tpln.clauncher.bean.DownloadApkInfo;
import com.tpln.clauncher.bean.DownloadResourceInfo;
import com.tpln.clauncher.bean.DownloadTask;
import com.tpln.clauncher.bean.DownloadTaskExtraItem;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.storage.SPType;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppInstallUtilsKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.FileUtilKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.download.DownLoadUtils;
import com.tpln.core.utils.download.OnDownLoadListener;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.desktop_login.api.LoginService;
import com.tpln.desktop_login.bean.EditionVO;
import com.tpln.desktop_login.bean.VersionUpdateEntity;
import com.tpln.network.entity.BaseModel;
import com.tpln.network.entity.BaseModelKt;
import com.tpln.network.entity.Result;
import com.tpln.network.retrofit.RetrofitToolFactory;
import com.tpln.network.retrofit.RetrofitToolFactory.Companion;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.Job.DefaultImpls;

@Metadata(
   d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JF\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0002J8\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010!\u001a\u00020\"H\u0002J\u000e\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%J\u0018\u0010&\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%2\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%H\u0002J$\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010,\u001a\u00020\"H\u0002J\u0018\u0010-\u001a\u00020\u00142\u0006\u0010'\u001a\u00020(2\u0006\u0010$\u001a\u00020%H\u0002J\u0018\u0010.\u001a\u00020\u00142\u0006\u0010'\u001a\u00020(2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010/\u001a\u00020\u00142\u0006\u0010'\u001a\u00020(H\u0002J\"\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\b2\b\b\u0002\u00102\u001a\u00020\b2\b\b\u0002\u00103\u001a\u00020\bJ\u000e\u00104\u001a\u00020\u00142\u0006\u0010'\u001a\u00020(J\u000e\u00105\u001a\u00020\u00142\u0006\u0010'\u001a\u00020(R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"},
   d2 = {"Lcom/tpln/clauncher/broadcast/CheckApkInstallReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "mCacheDownInfo", "Ljava/util/HashSet;", "Lcom/tpln/clauncher/bean/DownloadTask;", "mCacheDownloadTaskExtras", "", "", "mCheckApkUpdateJob", "Lkotlinx/coroutines/Job;", "mDefaultCacheFileName", "mDownloadApkNameSuffix", "mDownloadInfoKey", "mDownloadResourceJob", "mDownloadUtils", "Lcom/tpln/core/utils/download/DownLoadUtils;", "mPowerScreenReceiver", "Lcom/tpln/clauncher/broadcast/PowerScreenReceiver;", "addDownloadApkTask", "", "packageName", "appId", "versionCode", "productPower", "channel", "screenStates", "downLoadStoragePath", "addDownloadResourceTask", "downloadLinkPrefix", "cacheFilesPath", "downloadFileName", "storagePath", "downLoadLinkModeBatchLevel", "", "addDownloadTask", "intent", "Landroid/content/Intent;", "checkApkInstall", "context", "Landroid/content/Context;", "downloadApkResource", "getDataByLevel", "array", "number", "installApk", "onReceive", "registerPowerScreenReceiver", "removeDownloadTask", "action", "otherTag", "otherTag1", "resetDownloadTask", "unRegister", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class CheckApkInstallReceiver extends BroadcastReceiver {
   private HashSet<DownloadTask> mCacheDownInfo;
   private List<String> mCacheDownloadTaskExtras;
   private Job mCheckApkUpdateJob;
   private String mDefaultCacheFileName = "cacheFiles.txt";
   private String mDownloadApkNameSuffix = ".apk";
   private final String mDownloadInfoKey;
   private Job mDownloadResourceJob;
   private DownLoadUtils mDownloadUtils;
   private PowerScreenReceiver mPowerScreenReceiver;

   public CheckApkInstallReceiver() {
      StringBuilder var1 = new StringBuilder();
      var1.append("key.");
      var1.append(TPSKV.INSTANCE.getStudentId());
      var1.append(".downloadInfo");
      this.mDownloadInfoKey = var1.toString();
      this.mCacheDownloadTaskExtras = CollectionsKt.listOf(new String[]{"extra.PACKAGE_NAME", "extra.APP_ID", "extra.PRODUCT_POWER", "extra.CHANNEL", "extra.ALLOW_UPDATE", "extra.ALLOW_DOWNLOAD", "extra.CONFIRM_MESSAGE", "extra.DOWNLOAD_LINK", "extra.DOWNLOAD_STORAGE_PATH", "extra.DOWNLOAD_CACHE_FILE_NAME", "extra.DOWNLOAD_LINK_MODE", "extra.DOWNLOAD_LINK_BATCH_MODE_LEVEL", "extra.SCREEN_STATES"});
   }

   private final void addDownloadApkTask(String var1, String var2, String var3, String var4, String var5, String var6, String var7) {
      this.mCheckApkUpdateJob = BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, var3, var4, var5, var7, this, var6, var1, (Continuation)null) {
         final String $appId;
         final String $channel;
         final String $downLoadStoragePath;
         final String $packageName;
         final String $productPower;
         final String $screenStates;
         final String $versionCode;
         int label;
         final CheckApkInstallReceiver this$0;

         {
            this.$appId = var1;
            this.$versionCode = var2;
            this.$productPower = var3;
            this.$channel = var4;
            this.$downLoadStoragePath = var5;
            this.this$0 = var6;
            this.$screenStates = var7;
            this.$packageName = var8;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$appId, this.$versionCode, this.$productPower, this.$channel, this.$downLoadStoragePath, this.this$0, this.$screenStates, this.$packageName, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Exception var10000;
            label86: {
               Object var5;
               boolean var10001;
               label87: {
                  var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  Continuation var18;
                  Object var22;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           if (var2 != 3) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           try {
                              ResultKt.throwOnFailure(var1);
                              return Unit.INSTANCE;
                           } catch (Exception var10) {
                              var10000 = var10;
                              var10001 = false;
                              break label86;
                           }
                        }

                        try {
                           ResultKt.throwOnFailure(var1);
                           break label87;
                        } catch (Exception var17) {
                           var10000 = var17;
                           var10001 = false;
                           break label86;
                        }
                     }

                     try {
                        ResultKt.throwOnFailure(var1);
                     } catch (Exception var16) {
                        var10000 = var16;
                        var10001 = false;
                        break label86;
                     }
                  } else {
                     ResultKt.throwOnFailure(var1);

                     try {
                        LoginService var9 = (LoginService)Companion.getInstance$default(RetrofitToolFactory.Companion, (HashMap)null, 1, (Object)null).getService(LoginService.class);
                        String var7 = this.$appId;
                        String var4 = this.$versionCode;
                        String var8 = this.$productPower;
                        String var6 = this.$channel;
                        var18 = (Continuation)this;
                        this.label = 1;
                        var22 = var9.getNewVersion(var7, var4, var8, var6, var18);
                     } catch (Exception var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label86;
                     }

                     var1 = var22;
                     if (var22 == var5) {
                        return var5;
                     }
                  }

                  try {
                     BaseModel var23 = (BaseModel)var1;
                     var18 = (Continuation)this;
                     this.label = 2;
                     var22 = BaseModelKt.executeResponse$default(var23, (Function3)null, (Function2)null, var18, 3, (Object)null);
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label86;
                  }

                  var1 = var22;
                  if (var22 == var5) {
                     return var5;
                  }
               }

               boolean var3;
               Result var24;
               try {
                  var24 = (Result)var1;
                  var3 = var24 instanceof Result.Success;
               } catch (Exception var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label86;
               }

               StringBuilder var19;
               if (var3) {
                  try {
                     var19 = new StringBuilder();
                     var19.append("getNewVersion appId=");
                     var19.append(this.$appId);
                     var19.append(",result=[");
                     var19.append(((Result.Success)var24).getData());
                     var19.append(']');
                     L.d(var19.toString());
                     CoroutineContext var20 = (CoroutineContext)Dispatchers.getMain();
                     Function2 var26 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var24, this.$downLoadStoragePath, this.this$0, this.$screenStates, this.$packageName, (Continuation)null) {
                        final String $downLoadStoragePath;
                        final String $packageName;
                        final Result<VersionUpdateEntity> $result;
                        final String $screenStates;
                        int label;
                        final CheckApkInstallReceiver this$0;

                        {
                           this.$result = var1;
                           this.$downLoadStoragePath = var2;
                           this.this$0 = var3;
                           this.$screenStates = var4;
                           this.$packageName = var5;
                        }

                        public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                           return (Continuation)(new <anonymous constructor>(this.$result, this.$downLoadStoragePath, this.this$0, this.$screenStates, this.$packageName, var2));
                        }

                        public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                           return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                        }

                        public final Object invokeSuspend(Object var1) {
                           IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           if (this.label != 0) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           } else {
                              ResultKt.throwOnFailure(var1);
                              VersionUpdateEntity var8 = (VersionUpdateEntity)((Result.Success)this.$result).getData();
                              boolean var2 = true;
                              if (var8 == null || !var8.getHasVersion()) {
                                 var2 = false;
                              }

                              if (var2) {
                                 String var3;
                                 String var5;
                                 String var10;
                                 label65: {
                                    var8 = (VersionUpdateEntity)((Result.Success)this.$result).getData();
                                    var5 = "";
                                    if (var8 != null) {
                                       EditionVO var9 = var8.getEditionVO();
                                       if (var9 != null) {
                                          var3 = var9.getDownloadLink();
                                          var10 = var3;
                                          if (var3 != null) {
                                             break label65;
                                          }
                                       }
                                    }

                                    var10 = "";
                                 }

                                 String var4;
                                 label59: {
                                    VersionUpdateEntity var11 = (VersionUpdateEntity)((Result.Success)this.$result).getData();
                                    if (var11 != null) {
                                       EditionVO var12 = var11.getEditionVO();
                                       if (var12 != null) {
                                          var4 = var12.getCheckCode();
                                          var3 = var4;
                                          if (var4 != null) {
                                             break label59;
                                          }
                                       }
                                    }

                                    var3 = "";
                                 }

                                 VersionUpdateEntity var6 = (VersionUpdateEntity)((Result.Success)this.$result).getData();
                                 var4 = var5;
                                 if (var6 != null) {
                                    EditionVO var18 = var6.getEditionVO();
                                    var4 = var5;
                                    if (var18 != null) {
                                       var4 = var18.getPackageName();
                                       if (var4 == null) {
                                          var4 = var5;
                                       }
                                    }
                                 }

                                 Ref.ObjectRef var15 = new Ref.ObjectRef();
                                 var15.element = ConstantsKt.getEnvPath();
                                 String var19 = this.$downLoadStoragePath;
                                 if (var19 != null) {
                                    StringBuilder var7 = new StringBuilder();
                                    var7.append(ConstantsKt.getEnvPath());
                                    var7.append(var19);
                                    var7.append('/');
                                    var15.element = var7.toString();
                                 }

                                 PowerScreenReceiver var20 = this.this$0.mPowerScreenReceiver;
                                 if (var20 != null) {
                                    var20.addDownloadApkTask(new DownloadApkInfo(var10, var3, var4, (String)var15.element));
                                 }

                                 var10 = this.$screenStates;
                                 PowerScreenReceiver.ScreenStates var13;
                                 if (Intrinsics.areEqual(var10, "0")) {
                                    var13 = PowerScreenReceiver.ScreenStates.SCREEN_OFF;
                                 } else if (Intrinsics.areEqual(var10, "1")) {
                                    var13 = PowerScreenReceiver.ScreenStates.SCREEN_ON;
                                 } else {
                                    var13 = PowerScreenReceiver.ScreenStates.SCREEN_UNKNOWN;
                                 }

                                 CheckApkInstallReceiver var14 = this.this$0;
                                 PowerScreenReceiver var17 = var14.mPowerScreenReceiver;
                                 if (var17 != null) {
                                    var17.setDownloadApkTaskScreenStates(var13);
                                 }

                                 if (var13 == PowerScreenReceiver.ScreenStates.SCREEN_ON) {
                                    PowerScreenReceiver var16 = var14.mPowerScreenReceiver;
                                    if (var16 != null) {
                                       var16.startDownloadApk();
                                    }
                                 }
                              } else {
                                 CheckApkInstallReceiver.removeDownloadTask$default(this.this$0, "action.BROADCAST_CHECK_APK_INSTALL", this.$packageName, (String)null, 4, (Object)null);
                              }

                              return Unit.INSTANCE;
                           }
                        }
                     };
                     Function2 var25 = (Function2)var26;
                     Continuation var27 = (Continuation)this;
                     this.label = 3;
                     if (BuildersKt.withContext(var20, var25, var27) == var5) {
                        return var5;
                     }

                     return Unit.INSTANCE;
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                  }
               } else {
                  try {
                     var19 = new StringBuilder();
                     var19.append("getNewVersion appId=");
                     var19.append(this.$appId);
                     var19.append(" error ,result=[");
                     var19.append(var24);
                     var19.append(']');
                     L.d(var19.toString());
                     return Unit.INSTANCE;
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                  }
               }
            }

            Exception var21 = var10000;
            var21.printStackTrace();
            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   private final void addDownloadResourceTask(String var1, String var2, String var3, String var4, String var5, int var6) {
      File var7 = new File(var2);
      if (!var7.exists()) {
         var7.createNewFile();
      }

      this.mDownloadResourceJob = BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var7, var3, var6, this, var5, var1, var4, var2, (Continuation)null) {
         final File $cacheFiles;
         final String $cacheFilesPath;
         final int $downLoadLinkModeBatchLevel;
         final String $downloadFileName;
         final String $downloadLinkPrefix;
         final String $screenStates;
         final String $storagePath;
         int label;
         final CheckApkInstallReceiver this$0;

         {
            this.$cacheFiles = var1;
            this.$downloadFileName = var2;
            this.$downLoadLinkModeBatchLevel = var3;
            this.this$0 = var4;
            this.$screenStates = var5;
            this.$downloadLinkPrefix = var6;
            this.$storagePath = var7;
            this.$cacheFilesPath = var8;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$cacheFiles, this.$downloadFileName, this.$downLoadLinkModeBatchLevel, this.this$0, this.$screenStates, this.$downloadLinkPrefix, this.$storagePath, this.$cacheFilesPath, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               List var4 = StringsKt.split$default((CharSequence)FileUtilKt.getFileContent(this.$cacheFiles), new String[]{"\n"}, false, 0, 6, (Object)null);
               List var3 = StringsKt.split$default((CharSequence)StringsKt.replace$default(StringsKt.replace$default(FileUtilKt.getFileContent(new File(this.$downloadFileName)), "\r", "\n", false, 4, (Object)null), "\n\n", "\n", false, 4, (Object)null), new String[]{"\n"}, false, 0, 6, (Object)null);
               int var2 = this.$downLoadLinkModeBatchLevel;
               List var15 = var3;
               if (var2 != -1) {
                  var15 = this.this$0.getDataByLevel(var3, var2);
               }

               List var7 = CollectionsKt.sorted((Iterable)CollectionsKt.toHashSet((Iterable)CollectionsKt.subtract((Iterable)var15, (Iterable)CollectionsKt.toSet((Iterable)var4))));
               String var16 = this.$downloadFileName;
               String var5 = "/";
               String var6 = StringsKt.substringAfterLast$default(var16, "/", (String)null, 2, (Object)null);
               Iterable var9 = (Iterable)var7;
               CheckApkInstallReceiver var8 = this.this$0;
               var16 = this.$downloadLinkPrefix;
               String var17 = this.$storagePath;
               String var21 = this.$cacheFilesPath;
               var2 = this.$downLoadLinkModeBatchLevel;
               Iterator var25 = var9.iterator();

               while(var25.hasNext()) {
                  String var10 = (String)var25.next();
                  CharSequence var13 = (CharSequence)var10;
                  if (StringsKt.split$default(var13, new String[]{"|"}, false, 0, 6, (Object)null).size() == 3) {
                     String var11 = (String)StringsKt.split$default(var13, new String[]{"|"}, false, 0, 6, (Object)null).get(0);
                     String var12 = (String)StringsKt.split$default(var13, new String[]{"|"}, false, 0, 6, (Object)null).get(1);
                     String var14 = (String)StringsKt.split$default(var13, new String[]{"|"}, false, 0, 6, (Object)null).get(2);
                     PowerScreenReceiver var27 = var8.mPowerScreenReceiver;
                     if (var27 != null) {
                        var27.addDownloadResourceTask(new DownloadResourceInfo(var16, var6, var11, var12, var14, var17, StringsKt.substringAfterLast$default(var21, var5, (String)null, 2, (Object)null)));
                     }
                  }

                  if (var2 != -1 && StringsKt.toIntOrNull(var10) != null) {
                     PowerScreenReceiver var26 = var8.mPowerScreenReceiver;
                     if (var26 != null) {
                        PowerScreenReceiver.writeFileContent$default(var26, var21, var10, (DownloadResourceInfo)null, 4, (Object)null);
                     }
                  }
               }

               if (((Collection)var7).isEmpty() ^ true) {
                  var16 = this.$screenStates;
                  PowerScreenReceiver.ScreenStates var18;
                  if (Intrinsics.areEqual(var16, "0")) {
                     var18 = PowerScreenReceiver.ScreenStates.SCREEN_OFF;
                  } else if (Intrinsics.areEqual(var16, "1")) {
                     var18 = PowerScreenReceiver.ScreenStates.SCREEN_ON;
                  } else {
                     var18 = PowerScreenReceiver.ScreenStates.SCREEN_UNKNOWN;
                  }

                  CheckApkInstallReceiver var22 = this.this$0;
                  PowerScreenReceiver var19 = var22.mPowerScreenReceiver;
                  if (var19 != null) {
                     var19.setDownloadResourceTaskScreenStates(var18);
                  }

                  if (var18 == PowerScreenReceiver.ScreenStates.SCREEN_ON) {
                     PowerScreenReceiver var23 = var22.mPowerScreenReceiver;
                     if (var23 != null) {
                        var23.startDownloadResource();
                     }
                  }
               } else {
                  CheckApkInstallReceiver var20;
                  StringBuilder var24;
                  if (this.$downLoadLinkModeBatchLevel != -1) {
                     var20 = this.this$0;
                     var24 = new StringBuilder();
                     var24.append(this.$downloadLinkPrefix);
                     var24.append(var6);
                     var20.removeDownloadTask("action.BROADCAST_DOWNLOAD_APK_RESOURCE", var24.toString(), String.valueOf(this.$downLoadLinkModeBatchLevel));
                  } else {
                     var20 = this.this$0;
                     var24 = new StringBuilder();
                     var24.append(this.$downloadLinkPrefix);
                     var24.append(var6);
                     CheckApkInstallReceiver.removeDownloadTask$default(var20, "action.BROADCAST_DOWNLOAD_APK_RESOURCE", var24.toString(), (String)null, 4, (Object)null);
                  }
               }

               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 2, (Object)null);
   }

   private final void checkApkInstall(Intent var1, Context var2) {
      String var4 = var1.getStringExtra("extra.PACKAGE_NAME");
      if (var4 != null) {
         String var9 = var1.getStringExtra("extra.APP_ID");
         if (var9 != null) {
            String var10 = var1.getStringExtra("extra.ALLOW_UPDATE");
            if (var10 != null) {
               String var5 = var1.getStringExtra("extra.SCREEN_STATES");
               if (var5 != null) {
                  String var6;
                  String var7;
                  String var8;
                  String var15;
                  label37: {
                     var6 = var1.getStringExtra("extra.CHANNEL");
                     var8 = var1.getStringExtra("extra.PRODUCT_POWER");
                     var7 = var1.getStringExtra("extra.DOWNLOAD_STORAGE_PATH");
                     if (AppInstallUtilsKt.isInstallApkByName(var4, var2)) {
                        Application var12 = AppManagerKt.getApplication();
                        if (var12 != null) {
                           PackageManager var13 = var12.getPackageManager();
                           if (var13 != null) {
                              PackageInfo var14 = var13.getPackageInfo(var4, 0);
                              if (var14 != null) {
                                 var15 = String.valueOf(var14.versionCode);
                                 break label37;
                              }
                           }
                        }
                     }

                     var15 = "0";
                  }

                  int var3 = var10.hashCode();
                  if (var3 != 48) {
                     if (var3 == 49 && var10.equals("1")) {
                        PowerScreenReceiver var11 = this.mPowerScreenReceiver;
                        if (var11 != null) {
                           var11.removeAllDownloadApkTaskByPackageName(var4);
                        }

                        removeDownloadTask$default(this, "action.BROADCAST_CHECK_APK_INSTALL", var4, (String)null, 4, (Object)null);
                     }
                  } else if (var10.equals("0")) {
                     this.addDownloadTask(var1);
                     Intrinsics.checkNotNullExpressionValue(var9, "appId");
                     Intrinsics.checkNotNullExpressionValue(var5, "screenStates");
                     this.addDownloadApkTask(var4, var9, var15, var8, var6, var5, var7);
                  }
               }
            }
         }
      }

   }

   private final void downloadApkResource(Intent var1) {
      String var4 = var1.getStringExtra("extra.DOWNLOAD_LINK");
      if (var4 != null) {
         String var6 = var1.getStringExtra("extra.DOWNLOAD_LINK_MODE");
         if (var6 != null) {
            String var5 = var1.getStringExtra("extra.SCREEN_STATES");
            if (var5 != null) {
               String var7 = var1.getStringExtra("extra.ALLOW_DOWNLOAD");
               if (var7 != null) {
                  this.addDownloadTask(var1);
                  String var8 = var1.getStringExtra("extra.DOWNLOAD_LINK_BATCH_MODE_LEVEL");
                  int var2 = -1;
                  if (var8 != null) {
                     boolean var3;
                     if (((CharSequence)var8).length() > 0) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     if (var3) {
                        var2 = Integer.parseInt(var8);
                     }
                  } else {
                     var2 = -1;
                  }

                  var8 = var1.getStringExtra("extra.DOWNLOAD_STORAGE_PATH");
                  String var9 = var1.getStringExtra("extra.DOWNLOAD_CACHE_FILE_NAME");
                  Ref.ObjectRef var11 = new Ref.ObjectRef();
                  var11.element = ConstantsKt.getEnvPath();
                  StringBuilder var10;
                  if (var8 != null) {
                     var10 = new StringBuilder();
                     var10.append(ConstantsKt.getEnvPath());
                     var10.append(var8);
                     var10.append('/');
                     var11.element = var10.toString();
                  }

                  Ref.ObjectRef var16 = new Ref.ObjectRef();
                  var10 = new StringBuilder();
                  var10.append((String)var11.element);
                  var10.append(this.mDefaultCacheFileName);
                  var16.element = var10.toString();
                  if (var6.hashCode() == 48 && var6.equals("0") && var9 != null) {
                     var10 = new StringBuilder();
                     var10.append((String)var11.element);
                     var10.append(var9);
                     var16.element = var10.toString();
                  }

                  StringBuilder var17 = new StringBuilder();
                  var17.append((String)var11.element);
                  var17.append(StringsKt.substringAfterLast$default(var4, "/", (String)null, 2, (Object)null));
                  var9 = var17.toString();
                  var10 = new StringBuilder();
                  var10.append(StringsKt.substringBeforeLast$default(var4, "/", (String)null, 2, (Object)null));
                  var10.append('/');
                  String var18 = var10.toString();
                  if (Intrinsics.areEqual(var7, "1") && Intrinsics.areEqual(var6, "0")) {
                     PowerScreenReceiver var13 = this.mPowerScreenReceiver;
                     if (var13 != null) {
                        var13.removeAllDownloadResourceTaskByDownloadLink(var4);
                     }

                     removeDownloadTask$default(this, "action.BROADCAST_DOWNLOAD_APK_RESOURCE", var4, (String)null, 4, (Object)null);
                     return;
                  }

                  DownLoadUtils var12;
                  if (Intrinsics.areEqual(var7, "1") && Intrinsics.areEqual(var6, "1")) {
                     var12 = this.mDownloadUtils;
                     if (var12 != null) {
                        var12.pauseAll();
                     }

                     removeDownloadTask$default(this, "action.BROADCAST_DOWNLOAD_APK_RESOURCE", var4, (String)null, 4, (Object)null);
                     return;
                  }

                  UtilExtsKt.nullTo(this.mDownloadUtils, (Function0)(new Function0<Unit>(this) {
                     final CheckApkInstallReceiver this$0;

                     {
                        this.this$0 = var1;
                     }

                     public final void invoke() {
                        this.this$0.mDownloadUtils = new DownLoadUtils();
                     }
                  }));
                  DownLoadUtils var15 = this.mDownloadUtils;
                  if (var15 != null) {
                     var15.setOnDownLoadListener((OnDownLoadListener)(new OnDownLoadListener(var4, var6, this, var18, var16, var9, var11, var5, var2) {
                        final Ref.ObjectRef<String> $cacheFileName;
                        final int $downLoadLinkModeBatchLevel;
                        final String $downloadFileName;
                        final String $downloadLink;
                        final String $downloadLinkMode;
                        final String $downloadLinkPrefix;
                        final Ref.ObjectRef<String> $saveLocalStoragePath;
                        final String $screenStates;
                        final CheckApkInstallReceiver this$0;

                        {
                           this.$downloadLink = var1;
                           this.$downloadLinkMode = var2;
                           this.this$0 = var3;
                           this.$downloadLinkPrefix = var4;
                           this.$cacheFileName = var5;
                           this.$downloadFileName = var6;
                           this.$saveLocalStoragePath = var7;
                           this.$screenStates = var8;
                           this.$downLoadLinkModeBatchLevel = var9;
                        }

                        public void completed() {
                           StringBuilder var1 = new StringBuilder();
                           var1.append("fileName=");
                           var1.append(this.$downloadLink);
                           var1.append(" completed ");
                           L.d(var1.toString());
                           String var2;
                           if (Intrinsics.areEqual(this.$downloadLinkMode, "0")) {
                              CheckApkInstallReceiver var5 = this.this$0;
                              String var4 = this.$downloadLinkPrefix;
                              String var3 = (String)this.$cacheFileName.element;
                              String var7 = this.$downloadFileName;
                              var2 = (String)this.$saveLocalStoragePath.element;
                              String var6 = this.$screenStates;
                              Intrinsics.checkNotNullExpressionValue(var6, "screenStates");
                              var5.addDownloadResourceTask(var4, var3, var7, var2, var6, this.$downLoadLinkModeBatchLevel);
                           } else if (Intrinsics.areEqual(this.$downloadLinkMode, "1")) {
                              CheckApkInstallReceiver var8 = this.this$0;
                              var2 = this.$downloadLink;
                              Intrinsics.checkNotNullExpressionValue(var2, "downloadLink");
                              CheckApkInstallReceiver.removeDownloadTask$default(var8, "action.BROADCAST_DOWNLOAD_APK_RESOURCE", var2, (String)null, 4, (Object)null);
                           }

                        }

                        public void error(Throwable var1) {
                           StringBuilder var2 = new StringBuilder();
                           var2.append("fileName=");
                           var2.append(this.$downloadLink);
                           var2.append(" error = ");
                           String var3;
                           if (var1 != null) {
                              var3 = var1.getMessage();
                           } else {
                              var3 = null;
                           }

                           var2.append(var3);
                           L.d(var2.toString());
                           CheckApkInstallReceiver var4 = this.this$0;
                           var3 = this.$downloadLink;
                           Intrinsics.checkNotNullExpressionValue(var3, "downloadLink");
                           CheckApkInstallReceiver.removeDownloadTask$default(var4, "action.BROADCAST_DOWNLOAD_APK_RESOURCE", var3, (String)null, 4, (Object)null);
                        }

                        public void onPause() {
                           StringBuilder var1 = new StringBuilder();
                           var1.append("fileName=");
                           var1.append(this.$downloadLink);
                           var1.append(" onPause ");
                           L.d(var1.toString());
                        }

                        public void progress(int var1) {
                           StringBuilder var2 = new StringBuilder();
                           var2.append("fileName=");
                           var2.append(this.$downloadLink);
                           var2.append(" progress ");
                           var2.append(var1);
                           L.d(var2.toString());
                        }
                     }));
                  }

                  var12 = this.mDownloadUtils;
                  if (var12 != null) {
                     StringBuilder var14 = new StringBuilder();
                     var14.append("开始下载 url=");
                     var14.append(var4);
                     var14.append(" fileName=");
                     var14.append(var9);
                     L.d(var14.toString());
                     var12.downLoadFile(var4, var9, false);
                  }
               }
            }
         }
      }

   }

   private final List<String> getDataByLevel(List<String> var1, int var2) {
      List var5 = (List)(new ArrayList());
      Iterator var6 = var1.iterator();
      boolean var3 = false;

      while(var6.hasNext()) {
         String var7 = (String)var6.next();
         if (StringsKt.toIntOrNull(var7) != null) {
            int var4 = Integer.parseInt(var7);
            if (var3) {
               break;
            }

            if (var4 == var2) {
               var3 = true;
               var5.add(var7);
            }
         } else if (var3) {
            var5.add(var7);
         }
      }

      return var5;
   }

   private final void installApk(Context var1, Intent var2) {
      this.addDownloadTask(var2);
      String var5 = var2.getStringExtra("extra.PACKAGE_NAME");
      boolean var4 = true;
      boolean var3;
      if (var5 != null) {
         if (((CharSequence)var5).length() > 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3 && AppInstallUtilsKt.isInstallApkByName(var5, var1)) {
            removeDownloadTask$default(this, "action.BROADCAST_INSTALL_APK", var5, (String)null, 4, (Object)null);
            return;
         }
      }

      Intent var11 = new Intent("action.BROADCAST_INSTALL_CONFIRM");
      var11.putExtra("extra.CONFIRM_MESSAGE", "1");
      String var6 = var2.getStringExtra("extra.PACKAGE_NAME");
      if (var6 != null) {
         var11.putExtra("extra.PACKAGE_NAME", var6);
         var11.setPackage(var6);
      }

      var1.sendBroadcast(var11);
      var6 = var2.getStringExtra("extra.PACKAGE_NAME");
      if (var6 != null) {
         var5 = ConstantsKt.getEnvPath();
         String var9 = var2.getStringExtra("extra.DOWNLOAD_STORAGE_PATH");
         String var7 = var5;
         if (var9 != null) {
            Intrinsics.checkNotNullExpressionValue(var9, "it");
            if (((CharSequence)var9).length() > 0) {
               var3 = var4;
            } else {
               var3 = false;
            }

            var7 = var5;
            if (var3) {
               StringBuilder var8 = new StringBuilder();
               var8.append(ConstantsKt.getEnvPath());
               var8.append(var9);
               var8.append('/');
               var7 = var8.toString();
            }
         }

         StringBuilder var10 = new StringBuilder();
         var10.append(var7);
         var10.append(var6);
         var10.append(this.mDownloadApkNameSuffix);
         AppManagerKt.installApk(var10.toString());
      }

   }

   private final void registerPowerScreenReceiver(Context var1) {
      UtilExtsKt.nullTo(this.mPowerScreenReceiver, (Function0)(new Function0<Object>(this, var1) {
         final Context $context;
         final CheckApkInstallReceiver this$0;

         {
            this.this$0 = var1;
            this.$context = var2;
         }

         public final Object invoke() {
            this.this$0.mPowerScreenReceiver = new PowerScreenReceiver();
            Context var2 = this.$context;
            BroadcastReceiver var3 = (BroadcastReceiver)this.this$0.mPowerScreenReceiver;
            IntentFilter var4 = new IntentFilter();
            var4.addAction("android.intent.action.SCREEN_OFF");
            var4.addAction("android.intent.action.SCREEN_ON");
            Unit var1 = Unit.INSTANCE;
            return var2.registerReceiver(var3, var4);
         }
      }));
   }

   // $FF: synthetic method
   public static void removeDownloadTask$default(CheckApkInstallReceiver var0, String var1, String var2, String var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = "";
      }

      if ((var4 & 4) != 0) {
         var3 = "";
      }

      var0.removeDownloadTask(var1, var2, var3);
   }

   public final void addDownloadTask(Intent var1) {
      Intrinsics.checkNotNullParameter(var1, "intent");
      String var4 = (String)TPS.INSTANCE.get(SPType.SP_TYPE_USER, this.mDownloadInfoKey, "");
      boolean var2;
      if (((CharSequence)var4).length() > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      HashSet var11;
      if (var2) {
         Gson var3 = JsonUtil.INSTANCE.getMMapGson();
         Object var10;
         if (var3 != null) {
            var10 = var3.fromJson(var4, (new TypeToken<HashSet<DownloadTask>>() {
            }).getType());
         } else {
            var10 = null;
         }

         var11 = (HashSet)var10;
      } else {
         var11 = new HashSet();
      }

      this.mCacheDownInfo = var11;
      String var13 = var1.getAction();
      if (var13 != null) {
         List var12 = (List)(new ArrayList());
         Iterator var5 = ((Iterable)this.mCacheDownloadTaskExtras).iterator();

         while(var5.hasNext()) {
            String var6 = (String)var5.next();
            String var7 = var1.getStringExtra(var6);
            if (var7 != null) {
               Intrinsics.checkNotNullExpressionValue(var7, "value");
               if (((CharSequence)var7).length() > 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var2) {
                  var12.add(new DownloadTaskExtraItem(var6, var7));
               }
            }
         }

         HashSet var8 = this.mCacheDownInfo;
         if (var8 != null) {
            Intrinsics.checkNotNullExpressionValue(var13, "action");
            var8.add(new DownloadTask(var13, var12));
         }

         TPS.INSTANCE.set(SPType.SP_TYPE_USER, this.mDownloadInfoKey, JsonUtil.INSTANCE.toJson(this.mCacheDownInfo));
         StringBuilder var9 = new StringBuilder();
         var9.append("addDownloadTask ");
         var9.append(this.mCacheDownInfo);
         L.d(var9.toString());
      }

   }

   public void onReceive(Context var1, Intent var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "intent");
      this.registerPowerScreenReceiver(var1);
      String var4 = var2.getAction();
      if (var4 != null) {
         int var3 = var4.hashCode();
         if (var3 != -1761924725) {
            if (var3 != -898569102) {
               if (var3 == 1002369250 && var4.equals("action.BROADCAST_INSTALL_APK")) {
                  this.installApk(var1, var2);
               }
            } else if (var4.equals("action.BROADCAST_DOWNLOAD_APK_RESOURCE")) {
               this.downloadApkResource(var2);
            }
         } else if (var4.equals("action.BROADCAST_CHECK_APK_INSTALL")) {
            this.checkApkInstall(var2, var1);
         }
      }

   }

   public final void removeDownloadTask(String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "action");
      Intrinsics.checkNotNullParameter(var2, "otherTag");
      Intrinsics.checkNotNullParameter(var3, "otherTag1");
      String var6 = (String)TPS.INSTANCE.get(SPType.SP_TYPE_USER, this.mDownloadInfoKey, "");
      boolean var4;
      if (((CharSequence)var6).length() > 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         Gson var8 = JsonUtil.INSTANCE.getMMapGson();
         Iterable var7 = null;
         Object var12;
         if (var8 != null) {
            var12 = var8.fromJson(var6, (new TypeToken<HashSet<DownloadTask>>() {
            }).getType());
         } else {
            var12 = null;
         }

         HashSet var16 = (HashSet)var12;
         this.mCacheDownInfo = var16;
         HashSet var13 = var7;
         if (var16 != null) {
            var7 = (Iterable)var16;
            Collection var14 = (Collection)(new ArrayList());
            Iterator var15 = var7.iterator();

            while(var15.hasNext()) {
               Object var17 = var15.next();
               DownloadTask var9 = (DownloadTask)var17;
               CharSequence var10 = (CharSequence)var2;
               if (var10.length() > 0) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               boolean var5;
               label132: {
                  label131: {
                     label147: {
                        Iterable var18;
                        Iterator var19;
                        if (var4) {
                           if (((CharSequence)var3).length() > 0) {
                              var4 = true;
                           } else {
                              var4 = false;
                           }

                           if (var4) {
                              if (!Intrinsics.areEqual(var9.getDownloadTaskAction(), var1)) {
                                 break label147;
                              }

                              label158: {
                                 Iterable var20 = (Iterable)var9.getDownloadTaskExtras();
                                 if (!(var20 instanceof Collection) || !((Collection)var20).isEmpty()) {
                                    Iterator var21 = var20.iterator();

                                    while(var21.hasNext()) {
                                       if (Intrinsics.areEqual(((DownloadTaskExtraItem)var21.next()).getDownloadTaskExtraValue(), var2)) {
                                          var4 = true;
                                          break label158;
                                       }
                                    }
                                 }

                                 var4 = false;
                              }

                              if (!var4) {
                                 break label147;
                              }

                              label159: {
                                 var18 = (Iterable)var9.getDownloadTaskExtras();
                                 if (!(var18 instanceof Collection) || !((Collection)var18).isEmpty()) {
                                    var19 = var18.iterator();

                                    while(var19.hasNext()) {
                                       if (Intrinsics.areEqual(((DownloadTaskExtraItem)var19.next()).getDownloadTaskExtraValue(), var3)) {
                                          var4 = true;
                                          break label159;
                                       }
                                    }
                                 }

                                 var4 = false;
                              }

                              if (var4) {
                                 break label131;
                              }
                              break label147;
                           }
                        }

                        if (var10.length() > 0) {
                           var4 = true;
                        } else {
                           var4 = false;
                        }

                        if (!var4) {
                           var5 = Intrinsics.areEqual(var9.getDownloadTaskAction(), var1);
                           break label132;
                        }

                        if (Intrinsics.areEqual(var9.getDownloadTaskAction(), var1)) {
                           label160: {
                              var18 = (Iterable)var9.getDownloadTaskExtras();
                              if (!(var18 instanceof Collection) || !((Collection)var18).isEmpty()) {
                                 var19 = var18.iterator();

                                 while(var19.hasNext()) {
                                    if (Intrinsics.areEqual(((DownloadTaskExtraItem)var19.next()).getDownloadTaskExtraValue(), var2)) {
                                       var4 = true;
                                       break label160;
                                    }
                                 }
                              }

                              var4 = false;
                           }

                           if (var4) {
                              break label131;
                           }
                        }
                     }

                     var5 = false;
                     break label132;
                  }

                  var5 = true;
               }

               if (!var5) {
                  var14.add(var17);
               }
            }

            var13 = CollectionsKt.toHashSet((Iterable)((List)var14));
         }

         this.mCacheDownInfo = var13;
         StringBuilder var11 = new StringBuilder();
         var11.append("removeDownloadTask ");
         var11.append(this.mCacheDownInfo);
         L.d(var11.toString());
         TPS.INSTANCE.set(SPType.SP_TYPE_USER, this.mDownloadInfoKey, JsonUtil.INSTANCE.toJson(this.mCacheDownInfo));
      }

   }

   public final void resetDownloadTask(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      String var4 = (String)TPS.INSTANCE.get(SPType.SP_TYPE_USER, this.mDownloadInfoKey, "");
      boolean var2;
      if (((CharSequence)var4).length() > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         Gson var3 = JsonUtil.INSTANCE.getMMapGson();
         Object var7;
         if (var3 != null) {
            var7 = var3.fromJson(var4, (new TypeToken<HashSet<DownloadTask>>() {
            }).getType());
         } else {
            var7 = null;
         }

         this.mCacheDownInfo = (HashSet)var7;
         StringBuilder var8 = new StringBuilder();
         var8.append("resetDownloadTask ");
         var8.append(this.mCacheDownInfo);
         L.d(var8.toString());
         HashSet var10 = this.mCacheDownInfo;
         if (var10 != null) {
            Iterator var11 = ((Iterable)var10).iterator();

            while(var11.hasNext()) {
               DownloadTask var5 = (DownloadTask)var11.next();
               Intent var9 = new Intent(var5.getDownloadTaskAction());
               Iterator var12 = ((Iterable)var5.getDownloadTaskExtras()).iterator();

               while(var12.hasNext()) {
                  DownloadTaskExtraItem var6 = (DownloadTaskExtraItem)var12.next();
                  var9.putExtra(var6.getDownloadTaskExtraKey(), var6.getDownloadTaskExtraValue());
               }

               var1.sendBroadcast(var9);
            }
         }
      }

   }

   public final void unRegister(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      PowerScreenReceiver var2 = this.mPowerScreenReceiver;
      if (var2 != null) {
         var2.unRegister();
         var1.unregisterReceiver((BroadcastReceiver)var2);
      }

      Job var3 = this.mCheckApkUpdateJob;
      if (var3 != null) {
         DefaultImpls.cancel$default(var3, (CancellationException)null, 1, (Object)null);
      }

      this.mCheckApkUpdateJob = null;
      var3 = this.mDownloadResourceJob;
      if (var3 != null) {
         DefaultImpls.cancel$default(var3, (CancellationException)null, 1, (Object)null);
      }

      this.mDownloadResourceJob = null;
   }
}
