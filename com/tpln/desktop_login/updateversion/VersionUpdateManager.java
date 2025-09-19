package com.tpln.desktop_login.updateversion;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import android.widget.Toast;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.exts.FileExtsKt;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.DateUtil;
import com.tpln.core.utils.FileUtilKt;
import com.tpln.core.utils.PadType;
import com.tpln.core.utils.ThreadManager;
import com.tpln.core.utils.download.DownLoadUtils;
import com.tpln.core.utils.download.OnDownLoadListener;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.api.LoginService;
import com.tpln.desktop_login.bean.EditionVO;
import com.tpln.desktop_login.bean.VersionUpdateEntity;
import com.tpln.network.entity.BaseModel;
import com.tpln.network.entity.BaseModelKt;
import com.tpln.network.entity.Result;
import com.tpln.network.retrofit.RetrofitToolFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

@Metadata(
   d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 %2\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J8\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u001c\b\u0002\u0010\u001a\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001bJ\u0006\u0010\u001e\u001a\u00020\u0015J\"\u0010\u001f\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\nJ\u0012\u0010#\u001a\u00020\u00152\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010$\u001a\u00020\u00152\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"},
   d2 = {"Lcom/tpln/desktop_login/updateversion/VersionUpdateManager;", "", "()V", "downLoadUtils", "Lcom/tpln/core/utils/download/DownLoadUtils;", "getDownLoadUtils", "()Lcom/tpln/core/utils/download/DownLoadUtils;", "setDownLoadUtils", "(Lcom/tpln/core/utils/download/DownLoadUtils;)V", "isCancel", "", "()Z", "setCancel", "(Z)V", "isDownloading", "setDownloading", "lastDialog", "Lcom/tpln/desktop_login/updateversion/VersionUpdateDesktopDialog;", "showDownLoadAnimation", "versionUpdateDialog", "checkVersion", "", "context", "Landroid/content/Context;", "tips", "", "callBack", "Lkotlin/Function1;", "Lcom/tpln/network/entity/Result$Success;", "Lcom/tpln/desktop_login/bean/VersionUpdateEntity;", "dismissDialog", "showUpdateDialog", "editionVO", "Lcom/tpln/desktop_login/bean/EditionVO;", "isMustShowDialog", "startDownloadingAnimation", "stopDownloadingAnimation", "Companion", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class VersionUpdateManager {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String appRootDirs;
   private static final String downloadAppsDir;
   private static final String downloadDir;
   private static final List<VersionUpdateDesktopDialog> list;
   private DownLoadUtils downLoadUtils;
   private boolean isCancel;
   private boolean isDownloading;
   private VersionUpdateDesktopDialog lastDialog;
   private boolean showDownLoadAnimation;
   private VersionUpdateDesktopDialog versionUpdateDialog;

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append(ConstantsKt.getEnvPath());
      var0.append("/tpln/");
      String var1 = var0.toString();
      appRootDirs = var1;
      var0 = new StringBuilder();
      var0.append(var1);
      var0.append("/download/");
      var1 = var0.toString();
      downloadDir = var1;
      var0 = new StringBuilder();
      var0.append(var1);
      var0.append("/apps/");
      downloadAppsDir = var0.toString();
      list = (List)(new ArrayList());
   }

   // $FF: synthetic method
   public static void checkVersion$default(VersionUpdateManager var0, Context var1, String var2, Function1 var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = null;
      }

      var0.checkVersion(var1, var2, var3);
   }

   private final void startDownloadingAnimation(VersionUpdateDesktopDialog var1) {
      if (!this.showDownLoadAnimation) {
         this.showDownLoadAnimation = true;
         if (var1 != null) {
            var1.showLoadingAnimation();
         }
      }

   }

   private final void stopDownloadingAnimation(VersionUpdateDesktopDialog var1) {
      if (this.showDownLoadAnimation) {
         this.showDownLoadAnimation = false;
         if (var1 != null) {
            var1.stopLoaingAnimation();
         }
      }

   }

   public final void checkVersion(Context var1, String var2, Function1<? super Result.Success<VersionUpdateEntity>, Unit> var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      LoginService var4 = (LoginService)RetrofitToolFactory.Companion.getInstance((HashMap)null).getService(LoginService.class);
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var4, var3, this, var1, var2, (Continuation)null) {
         final Function1<Result.Success<VersionUpdateEntity>, Unit> $callBack;
         final Context $context;
         final LoginService $service;
         final String $tips;
         int label;
         final VersionUpdateManager this$0;

         {
            this.$service = var1;
            this.$callBack = var2;
            this.this$0 = var3;
            this.$context = var4;
            this.$tips = var5;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$service, this.$callBack, this.this$0, this.$context, this.$tips, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Exception var10000;
            label93: {
               Object var4;
               Continuation var16;
               boolean var10001;
               label78: {
                  var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  Object var15;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           if (var2 != 3) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           try {
                              ResultKt.throwOnFailure(var1);
                              return Unit.INSTANCE;
                           } catch (Exception var6) {
                              var10000 = var6;
                              var10001 = false;
                              break label93;
                           }
                        }

                        try {
                           ResultKt.throwOnFailure(var1);
                           break label78;
                        } catch (Exception var11) {
                           var10000 = var11;
                           var10001 = false;
                           break label93;
                        }
                     }

                     try {
                        ResultKt.throwOnFailure(var1);
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label93;
                     }
                  } else {
                     ResultKt.throwOnFailure(var1);

                     try {
                        LoginService var3 = this.$service;
                        Continuation var12 = (Continuation)this;
                        this.label = 1;
                        var15 = var3.getVersion(var12);
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label93;
                     }

                     var1 = var15;
                     if (var15 == var4) {
                        return var4;
                     }
                  }

                  try {
                     BaseModel var13 = (BaseModel)var1;
                     var16 = (Continuation)this;
                     this.label = 2;
                     var15 = BaseModelKt.executeResponse$default(var13, (Function3)null, (Function2)null, var16, 3, (Object)null);
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label93;
                  }

                  var1 = var15;
                  if (var15 == var4) {
                     return var4;
                  }
               }

               try {
                  Result var5 = (Result)var1;
                  if (!(var5 instanceof Result.Success)) {
                     return Unit.INSTANCE;
                  }

                  CoroutineContext var17 = (CoroutineContext)Dispatchers.getMain();
                  Function2 var18 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$callBack, var5, this.this$0, this.$context, this.$tips, (Continuation)null) {
                     final Function1<Result.Success<VersionUpdateEntity>, Unit> $callBack;
                     final Context $context;
                     final Result<VersionUpdateEntity> $result;
                     final String $tips;
                     int label;
                     final VersionUpdateManager this$0;

                     {
                        this.$callBack = var1;
                        this.$result = var2;
                        this.this$0 = var3;
                        this.$context = var4;
                        this.$tips = var5;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.$callBack, this.$result, this.this$0, this.$context, this.$tips, var2));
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
                           Function1 var4 = this.$callBack;
                           Context var3 = null;
                           EditionVO var6 = null;
                           Unit var7;
                           if (var4 == null) {
                              VersionUpdateEntity var8 = (VersionUpdateEntity)((Result.Success)this.$result).getData();
                              boolean var2 = true;
                              if (var8 == null || !var8.getHasVersion()) {
                                 var2 = false;
                              }

                              if (var2) {
                                 VersionUpdateManager var9 = this.this$0;
                                 var3 = this.$context;
                                 VersionUpdateEntity var5 = (VersionUpdateEntity)((Result.Success)this.$result).getData();
                                 if (var5 != null) {
                                    var6 = var5.getEditionVO();
                                 }

                                 var9.showUpdateDialog(var3, var6, false);
                                 var7 = Unit.INSTANCE;
                              } else {
                                 String var10 = this.$tips;
                                 var7 = var3;
                                 if (var10 != null) {
                                    Toast.makeText(this.$context, (CharSequence)var10, 0).show();
                                    var7 = Unit.INSTANCE;
                                 }
                              }
                           } else {
                              var4.invoke(this.$result);
                              var7 = Unit.INSTANCE;
                           }

                           return var7;
                        }
                     }
                  };
                  Function2 var19 = (Function2)var18;
                  var16 = (Continuation)this;
                  this.label = 3;
                  var1 = BuildersKt.withContext(var17, var19, var16);
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label93;
               }

               if (var1 == var4) {
                  return var4;
               }

               return Unit.INSTANCE;
            }

            Exception var14 = var10000;
            var14.printStackTrace();
            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   public final void dismissDialog() {
      VersionUpdateDesktopDialog var1 = this.lastDialog;
      if (var1 != null) {
         var1.dismiss();
      }

      var1 = this.versionUpdateDialog;
      if (var1 != null) {
         var1.dismiss();
      }

   }

   public final DownLoadUtils getDownLoadUtils() {
      return this.downLoadUtils;
   }

   public final boolean isCancel() {
      return this.isCancel;
   }

   public final boolean isDownloading() {
      return this.isDownloading;
   }

   public final void setCancel(boolean var1) {
      this.isCancel = var1;
   }

   public final void setDownLoadUtils(DownLoadUtils var1) {
      this.downLoadUtils = var1;
   }

   public final void setDownloading(boolean var1) {
      this.isDownloading = var1;
   }

   public final void showUpdateDialog(Context var1, EditionVO var2, boolean var3) {
      Object var11 = null;
      String var7;
      if (var2 != null) {
         var7 = var2.getDownloadLink();
      } else {
         var7 = null;
      }

      if (!TextUtils.isEmpty((CharSequence)var7)) {
         String var8;
         if (var2 != null) {
            var8 = var2.getCheckCode();
         } else {
            var8 = null;
         }

         if (var2 != null) {
            var2.getVersionInfo();
         }

         String var9;
         if (var2 != null) {
            var9 = var2.getVersionCode();
         } else {
            var9 = null;
         }

         StringBuilder var12 = new StringBuilder();
         var12.append(downloadAppsDir);
         var12.append('/');
         String var10;
         if (var2 != null) {
            var10 = var2.getPackageName();
         } else {
            var10 = null;
         }

         var12.append(var10);
         var12.append("/IDesktop-");
         var12.append(var9);
         var12.append(".apk");
         String var17 = var12.toString();
         boolean var6;
         if (var2 != null && var2.isForced() == 1) {
            var6 = true;
         } else {
            var6 = false;
         }

         Integer var16 = StringsKt.toIntOrNull(TPSKV.INSTANCE.getUpdateVersion());
         int var4;
         if (var16 != null) {
            var4 = var16;
         } else {
            var4 = 0;
         }

         if (!var3 && !var6 && var4 != 0) {
            int var5;
            if (var9 != null) {
               var5 = Integer.parseInt(var9);
            } else {
               var5 = 0;
            }

            if (var4 >= var5) {
               return;
            }
         }

         this.isCancel = false;
         this.isDownloading = false;
         this.versionUpdateDialog = new VersionUpdateDesktopDialog();
         VersionUpdateDesktopDialog var15 = this.lastDialog;
         if (var15 != null) {
            var15.dismiss();
         }

         VersionUpdateDesktopDialog var13 = this.versionUpdateDialog;
         this.lastDialog = var13;
         if (var13 != null && var1 != null) {
            if (var2 != null) {
               var9 = var2.getVersionName();
            } else {
               var9 = null;
            }

            var10 = (String)var11;
            if (var2 != null) {
               var10 = var2.getVersionInfo();
            }

            var13.createUpdateView(var1, var9, var10, var6, true, var17);
            var13.setUpdateListener((OnUpdateCheckListener)(new OnUpdateCheckListener(this, var1, var8, var17, var7, var2) {
               final Context $context;
               final String $downloadPath;
               final EditionVO $editionVO;
               final String $md5;
               final String $path;
               final VersionUpdateManager this$0;

               {
                  this.this$0 = var1;
                  this.$context = var2;
                  this.$md5 = var3;
                  this.$path = var4;
                  this.$downloadPath = var5;
                  this.$editionVO = var6;
               }

               public void cancel() {
                  VersionUpdateManager var1 = this.this$0;
                  var1.stopDownloadingAnimation(var1.versionUpdateDialog);
                  DownLoadUtils var3 = this.this$0.getDownLoadUtils();
                  if (var3 != null) {
                     this.this$0.setCancel(true);
                     var3.pause();
                  }

                  TPSKV var2 = TPSKV.INSTANCE;
                  EditionVO var4 = this.$editionVO;
                  String var5;
                  if (var4 != null) {
                     var5 = var4.getVersionCode();
                  } else {
                     var5 = null;
                  }

                  var2.setUpdateVersion(var5);
                  this.this$0.setDownloading(false);
               }

               public void dismiss() {
                  VersionUpdateManager var1 = this.this$0;
                  var1.stopDownloadingAnimation(var1.versionUpdateDialog);
                  this.this$0.setDownloading(false);
               }

               public void update() {
                  if (!this.this$0.isDownloading()) {
                     UtilExtsKt.nullTo(this.this$0.getDownLoadUtils(), (Function0)(new Function0<Object>(this.this$0, this.$context, this.$md5, this.$path) {
                        final Context $context;
                        final String $md5;
                        final String $path;
                        final VersionUpdateManager this$0;

                        {
                           this.this$0 = var1;
                           this.$context = var2;
                           this.$md5 = var3;
                           this.$path = var4;
                        }

                        public final Object invoke() {
                           this.this$0.setDownLoadUtils(new DownLoadUtils());
                           DownLoadUtils var1 = this.this$0.getDownLoadUtils();
                           Unit var2;
                           if (var1 != null) {
                              var1.setOnDownLoadListener((OnDownLoadListener)(new OnDownLoadListener(this.this$0, this.$context, this.$md5, this.$path) {
                                 final Context $context;
                                 final String $md5;
                                 final String $path;
                                 final VersionUpdateManager this$0;

                                 // $FF: synthetic method
                                 public static void $r8$lambda$BOE_HDFa2qbRMAnlI8vEvC0EHtg() {
                                    completed$lambda$0();
                                 }

                                 {
                                    this.this$0 = var1;
                                    this.$context = var2;
                                    this.$md5 = var3;
                                    this.$path = var4;
                                 }

                                 private static final void completed$lambda$0() {
                                    AppManagerKt.clearSDCard();
                                    StringBuilder var0 = new StringBuilder();
                                    var0.append(ConstantsKt.getEnvPath());
                                    var0.append("/tpln/download/apps/");
                                    FileUtilKt.deleteFileByPath(var0.toString());
                                 }

                                 public void completed() {
                                    UIExtsKt.toast$default(this.$context, R.string.login_download_completion, 0, 2, (Object)null);
                                    BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$context, this.$md5, this.$path, this.this$0, (Continuation)null) {
                                       final Context $context;
                                       final String $md5;
                                       final String $path;
                                       int label;
                                       final VersionUpdateManager this$0;

                                       {
                                          this.$context = var1;
                                          this.$md5 = var2;
                                          this.$path = var3;
                                          this.this$0 = var4;
                                       }

                                       public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                          return (Continuation)(new <anonymous constructor>(this.$context, this.$md5, this.$path, this.this$0, var2));
                                       }

                                       public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                                          return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                                       }

                                       public final Object invokeSuspend(Object var1) {
                                          Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                          int var2 = this.label;
                                          if (var2 != 0) {
                                             if (var2 != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                             }

                                             ResultKt.throwOnFailure(var1);
                                          } else {
                                             ResultKt.throwOnFailure(var1);
                                             Companion var9 = VersionUpdateManager.Companion;
                                             Context var7 = this.$context;
                                             String var8 = this.$md5;
                                             String var6 = this.$path;
                                             Continuation var4 = (Continuation)this;
                                             this.label = 1;
                                             Object var12 = var9.downloadCompletion(var7, var8, var6, var4);
                                             var1 = var12;
                                             if (var12 == var5) {
                                                return var5;
                                             }
                                          }

                                          boolean var3 = (Boolean)var1;
                                          VersionUpdateManager var10 = this.this$0;
                                          var10.stopDownloadingAnimation(var10.versionUpdateDialog);
                                          VersionUpdateDesktopDialog var11;
                                          if (var3) {
                                             var11 = this.this$0.versionUpdateDialog;
                                             if (var11 != null) {
                                                var11.dismiss();
                                             }
                                          } else {
                                             var11 = this.this$0.versionUpdateDialog;
                                             if (var11 != null) {
                                                var11.showError();
                                             }
                                          }

                                          return Unit.INSTANCE;
                                       }
                                    }), 2, (Object)null);
                                    this.this$0.setDownloading(false);
                                    if (!DateUtil.INSTANCE.isSameDay("clear_sdcard") && Environment.getExternalStorageDirectory().getFreeSpace() / (long)1024 < 3145728L) {
                                       ThreadManager.Companion.getINSTANCE().setRatExecutors(VersionUpdateManager$showUpdateDialog$1$1$update$1$1$$ExternalSyntheticLambda0.INSTANCE, 5000);
                                    }

                                 }

                                 public void error(Throwable var1) {
                                    int var2;
                                    if (PadType.Other == AppManagerKt.getDeviceType()) {
                                       var2 = R.string.login_download_error_not_supported;
                                    } else {
                                       var2 = R.string.login_download_error;
                                    }

                                    UIExtsKt.toast$default(this.$context, var2, 0, 2, (Object)null);
                                    VersionUpdateManager var3 = this.this$0;
                                    var3.stopDownloadingAnimation(var3.versionUpdateDialog);
                                    VersionUpdateDesktopDialog var4 = this.this$0.versionUpdateDialog;
                                    if (var4 != null) {
                                       var4.showError();
                                    }

                                    this.this$0.setDownloading(false);
                                 }

                                 public void onPause() {
                                    if (!this.this$0.isCancel()) {
                                       UIExtsKt.toast$default(this.$context, R.string.login_download_pause, 0, 2, (Object)null);
                                    }

                                    VersionUpdateManager var1 = this.this$0;
                                    var1.stopDownloadingAnimation(var1.versionUpdateDialog);
                                    VersionUpdateDesktopDialog var2 = this.this$0.versionUpdateDialog;
                                    if (var2 != null) {
                                       var2.showError();
                                    }

                                    this.this$0.setCancel(false);
                                    this.this$0.setDownloading(false);
                                 }

                                 public void progress(int var1) {
                                    VersionUpdateManager var2 = this.this$0;
                                    var2.startDownloadingAnimation(var2.versionUpdateDialog);
                                    VersionUpdateDesktopDialog var3 = this.this$0.versionUpdateDialog;
                                    if (var3 != null) {
                                       var3.update();
                                    }

                                    var3 = this.this$0.versionUpdateDialog;
                                    if (var3 != null) {
                                       var3.setProgress(var1);
                                    }

                                 }
                              }));
                              var2 = Unit.INSTANCE;
                           } else {
                              var2 = null;
                           }

                           return var2;
                        }
                     }));
                     DownLoadUtils var2 = this.this$0.getDownLoadUtils();
                     if (var2 != null) {
                        VersionUpdateManager var3 = this.this$0;
                        String var1 = this.$path;
                        String var4 = this.$downloadPath;
                        var3.setDownloading(true);
                        if ((new File(var1)).exists()) {
                           (new File(var1)).delete();
                        }

                        DownLoadUtils.downLoadFileSpeedObserve$default(var2, var4, var1, false, 0L, 8, (Object)null);
                     }
                  } else {
                     UIExtsKt.toast$default(this.$context, R.string.login_download_doing, 0, 2, (Object)null);
                  }

               }
            }));
         }

         VersionUpdateDesktopDialog var14 = this.versionUpdateDialog;
         if (var14 != null) {
            var14.show();
         }

      }
   }

   @Metadata(
      d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"},
      d2 = {"Lcom/tpln/desktop_login/updateversion/VersionUpdateManager$Companion;", "", "()V", "appRootDirs", "", "getAppRootDirs", "()Ljava/lang/String;", "downloadAppsDir", "getDownloadAppsDir", "downloadDir", "getDownloadDir", "list", "", "Lcom/tpln/desktop_login/updateversion/VersionUpdateDesktopDialog;", "getList", "()Ljava/util/List;", "downloadCompletion", "", "context", "Landroid/content/Context;", "md5", "apkFilePath", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "desktop_login_release"},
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

      public final Object downloadCompletion(Context var1, String var2, String var3, Continuation<? super Boolean> var4) {
         Object var6;
         label55: {
            if (var4 instanceof <undefinedtype>) {
               var6 = (<undefinedtype>)var4;
               if ((((<undefinedtype>)var6).label & Integer.MIN_VALUE) != 0) {
                  ((<undefinedtype>)var6).label += Integer.MIN_VALUE;
                  break label55;
               }
            }

            var6 = new ContinuationImpl(this, var4) {
               Object L$0;
               Object L$1;
               Object L$2;
               Object L$3;
               int label;
               Object result;
               final Companion this$0;

               {
                  this.this$0 = var1;
               }

               public final Object invokeSuspend(Object var1) {
                  this.result = var1;
                  this.label |= Integer.MIN_VALUE;
                  return this.this$0.downloadCompletion((Context)null, (String)null, (String)null, (Continuation)this);
               }
            };
         }

         Ref.BooleanRef var12;
         Ref.BooleanRef var17;
         label49: {
            Object var10;
            Ref.BooleanRef var11;
            Context var14;
            Function2 var16;
            label58: {
               Object var7 = ((<undefinedtype>)var6).result;
               var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var5 = ((<undefinedtype>)var6).label;
               Context var15;
               if (var5 != 0) {
                  if (var5 != 1) {
                     if (var5 != 2) {
                        if (var5 != 3) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var12 = (Ref.BooleanRef)((<undefinedtype>)var6).L$0;
                        ResultKt.throwOnFailure(var7);
                        break label49;
                     }

                     var11 = (Ref.BooleanRef)((<undefinedtype>)var6).L$1;
                     var14 = (Context)((<undefinedtype>)var6).L$0;
                     ResultKt.throwOnFailure(var7);
                     break label58;
                  }

                  var11 = (Ref.BooleanRef)((<undefinedtype>)var6).L$3;
                  var3 = (String)((<undefinedtype>)var6).L$2;
                  var2 = (String)((<undefinedtype>)var6).L$1;
                  var15 = (Context)((<undefinedtype>)var6).L$0;
                  ResultKt.throwOnFailure(var7);
               } else {
                  ResultKt.throwOnFailure(var7);
                  Ref.BooleanRef var8 = new Ref.BooleanRef();
                  var17 = var8;
                  if (var2 == null) {
                     return Boxing.boxBoolean(var17.element);
                  }

                  CoroutineContext var20 = (CoroutineContext)Dispatchers.getIO();
                  Function2 var18 = (Function2)(new Function2<CoroutineScope, Continuation<? super String>, Object>(var3, (Continuation)null) {
                     final String $apkFilePath;
                     int label;

                     {
                        this.$apkFilePath = var1;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.$apkFilePath, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super String> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                           ResultKt.throwOnFailure(var1);
                           return FileExtsKt.fileGetMD5(new File(this.$apkFilePath));
                        } else {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }
                  });
                  ((<undefinedtype>)var6).L$0 = var1;
                  ((<undefinedtype>)var6).L$1 = var2;
                  ((<undefinedtype>)var6).L$2 = var3;
                  ((<undefinedtype>)var6).L$3 = var8;
                  ((<undefinedtype>)var6).label = 1;
                  Object var9 = BuildersKt.withContext(var20, var18, (Continuation)var6);
                  var7 = var9;
                  var15 = var1;
                  var11 = var8;
                  if (var9 == var10) {
                     return var10;
                  }
               }

               String var21 = (String)var7;
               if (TextUtils.equals((CharSequence)var2, (CharSequence)var21)) {
                  var11.element = true;
                  AppManagerKt.installApk(var3);
                  var17 = var11;
                  return Boxing.boxBoolean(var17.element);
               }

               CoroutineContext var13 = (CoroutineContext)Dispatchers.getIO();
               var16 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var3, (Continuation)null) {
                  final String $apkFilePath;
                  int label;

                  {
                     this.$apkFilePath = var1;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(this.$apkFilePath, var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (this.label == 0) {
                        ResultKt.throwOnFailure(var1);
                        FileExtsKt.deleteFiles(this.$apkFilePath);
                        return Unit.INSTANCE;
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               });
               ((<undefinedtype>)var6).L$0 = var15;
               ((<undefinedtype>)var6).L$1 = var11;
               ((<undefinedtype>)var6).L$2 = null;
               ((<undefinedtype>)var6).L$3 = null;
               ((<undefinedtype>)var6).label = 2;
               if (BuildersKt.withContext(var13, var16, (Continuation)var6) == var10) {
                  return var10;
               }

               var14 = var15;
            }

            var12 = var11;
            if (var14 != null) {
               CoroutineContext var19 = (CoroutineContext)Dispatchers.getMain();
               var16 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var14, (Continuation)null) {
                  final Context $it;
                  int label;

                  {
                     this.$it = var1;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(this.$it, var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (this.label == 0) {
                        ResultKt.throwOnFailure(var1);
                        UIExtsKt.toast$default(this.$it, R.string.login_download_parse_error, 0, 2, (Object)null);
                        return Unit.INSTANCE;
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               });
               ((<undefinedtype>)var6).L$0 = var11;
               ((<undefinedtype>)var6).L$1 = null;
               ((<undefinedtype>)var6).label = 3;
               var12 = var11;
               if (BuildersKt.withContext(var19, var16, (Continuation)var6) == var10) {
                  return var10;
               }
            }
         }

         var17 = var12;
         return Boxing.boxBoolean(var17.element);
      }

      public final String getAppRootDirs() {
         return VersionUpdateManager.appRootDirs;
      }

      public final String getDownloadAppsDir() {
         return VersionUpdateManager.downloadAppsDir;
      }

      public final String getDownloadDir() {
         return VersionUpdateManager.downloadDir;
      }

      public final List<VersionUpdateDesktopDialog> getList() {
         return VersionUpdateManager.list;
      }
   }
}
