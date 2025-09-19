package com.tpln.desktop_login.update;

import android.app.Application;
import android.content.Context;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.download.DownLoadUtils;
import com.tpln.core.utils.download.OnDownLoadListener;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.bean.ApplicationItem;
import com.tpln.desktop_login.updateversion.OnUpdateCheckListener;
import com.tpln.desktop_login.updateversion.VersionUpdateManager;
import com.tpln.desktop_login.utils.Constants;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

@Metadata(
   d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020)J\u001a\u0010+\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/J\u0006\u00100\u001a\u00020\u0017R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001c\u0010 \u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0013\"\u0004\b\"\u0010\u0015R\u001c\u0010#\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"},
   d2 = {"Lcom/tpln/desktop_login/update/VersionUpdateApplicationManager;", "", "()V", "code", "", "getCode", "()Ljava/lang/Integer;", "setCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "downLoadUtils", "Lcom/tpln/core/utils/download/DownLoadUtils;", "getDownLoadUtils", "()Lcom/tpln/core/utils/download/DownLoadUtils;", "setDownLoadUtils", "(Lcom/tpln/core/utils/download/DownLoadUtils;)V", "downloadPath", "", "getDownloadPath", "()Ljava/lang/String;", "setDownloadPath", "(Ljava/lang/String;)V", "isCancel", "", "()Z", "setCancel", "(Z)V", "isDownloading", "setDownloading", "md5", "getMd5", "setMd5", "name", "getName", "setName", "path", "getPath", "setPath", "versionUpdateDialog", "Lcom/tpln/desktop_login/update/VersionUpdateApplicationDialog;", "cancel", "", "deskInstallApk", "downApplication", "context", "Landroid/content/Context;", "editionVO", "Lcom/tpln/desktop_login/bean/ApplicationItem;", "isShow", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class VersionUpdateApplicationManager {
   private Integer code = 0;
   private DownLoadUtils downLoadUtils;
   private String downloadPath = "";
   private boolean isCancel;
   private boolean isDownloading;
   private String md5 = "";
   private String name = "";
   private String path = "";
   private VersionUpdateApplicationDialog versionUpdateDialog;

   public final void cancel() {
      VersionUpdateApplicationDialog var1 = this.versionUpdateDialog;
      if (var1 != null) {
         var1.cancel();
      }

   }

   public final void deskInstallApk() {
      String var1;
      if (!Constants.Companion.getI4LatestVersion()) {
         var1 = this.path;
         if (var1 != null) {
            AppManagerKt.installApk(var1);
         }
      } else {
         label53: {
            boolean var10001;
            Application var6;
            label54: {
               try {
                  if (MdmUtils.Companion.getINSTANCE().silentInstall(this.path, false)) {
                     var6 = AppManagerKt.getApplication();
                     break label54;
                  }
               } catch (Exception var5) {
                  var10001 = false;
                  break label53;
               }

               try {
                  var6 = AppManagerKt.getApplication();
               } catch (Exception var4) {
                  var10001 = false;
                  break label53;
               }

               if (var6 == null) {
                  return;
               }

               try {
                  UIExtsKt.toast$default((Context)var6, R.string.app_install_fail, 0, 2, (Object)null);
                  return;
               } catch (Exception var3) {
                  var10001 = false;
                  break label53;
               }
            }

            if (var6 == null) {
               return;
            }

            try {
               UIExtsKt.toast$default((Context)var6, R.string.app_install_success, 0, 2, (Object)null);
               return;
            } catch (Exception var2) {
               var10001 = false;
            }
         }

         var1 = this.path;
         if (var1 != null) {
            AppManagerKt.installApk(var1);
         }
      }

   }

   public final void downApplication(Context var1, ApplicationItem var2) {
      Object var4 = null;
      Integer var3;
      if (var2 != null) {
         var3 = var2.getVersionCode();
      } else {
         var3 = null;
      }

      this.code = var3;
      String var7;
      if (var2 != null) {
         var7 = var2.getAppName();
      } else {
         var7 = null;
      }

      this.name = var7;
      if (var2 != null) {
         var7 = var2.getDownloadLink();
      } else {
         var7 = null;
      }

      this.downloadPath = var7;
      StringBuilder var5 = new StringBuilder();
      var5.append(VersionUpdateManager.Companion.getDownloadAppsDir());
      if (var2 != null) {
         var7 = var2.getPackageName();
      } else {
         var7 = null;
      }

      var5.append(var7);
      var5.append('/');
      var5.append(this.name);
      var5.append(this.code);
      var5.append(".apk");
      this.path = var5.toString();
      var7 = (String)var4;
      if (var2 != null) {
         var7 = var2.getCheckCode();
      }

      this.md5 = var7;
      UtilExtsKt.todo(this.versionUpdateDialog, (Function0)(new Function0<Unit>(this, var1, var2) {
         final Context $context;
         final ApplicationItem $editionVO;
         final VersionUpdateApplicationManager this$0;

         {
            this.this$0 = var1;
            this.$context = var2;
            this.$editionVO = var3;
         }

         public final Unit invoke() {
            this.this$0.versionUpdateDialog = new VersionUpdateApplicationDialog();
            VersionUpdateApplicationDialog var4 = this.this$0.versionUpdateDialog;
            Unit var5;
            if (var4 != null) {
               Context var3 = this.$context;
               ApplicationItem var1 = this.$editionVO;
               VersionUpdateApplicationManager var2 = this.this$0;
               if (var3 != null) {
                  var4.createUpdateView(var3, true, var1);
                  var4.setUpdateListener((OnUpdateCheckListener)(new OnUpdateCheckListener(var2, var3) {
                     final Context $context;
                     final VersionUpdateApplicationManager this$0;

                     {
                        this.this$0 = var1;
                        this.$context = var2;
                     }

                     public void cancel() {
                        DownLoadUtils var1 = this.this$0.getDownLoadUtils();
                        if (var1 != null) {
                           this.this$0.setCancel(true);
                           var1.pause();
                        }

                        this.this$0.setDownloading(false);
                     }

                     public void dismiss() {
                        this.this$0.versionUpdateDialog = null;
                        this.this$0.setDownloading(false);
                     }

                     public void update() {
                        if (!this.this$0.isDownloading()) {
                           UtilExtsKt.nullTo(this.this$0.getDownLoadUtils(), (Function0)(new Function0<Object>(this.this$0, this.$context) {
                              final Context $context;
                              final VersionUpdateApplicationManager this$0;

                              {
                                 this.this$0 = var1;
                                 this.$context = var2;
                              }

                              public final Object invoke() {
                                 this.this$0.setDownLoadUtils(new DownLoadUtils());
                                 DownLoadUtils var1 = this.this$0.getDownLoadUtils();
                                 Unit var2;
                                 if (var1 != null) {
                                    var1.setOnDownLoadListener((OnDownLoadListener)(new OnDownLoadListener(this.$context, this.this$0) {
                                       final Context $context;
                                       final VersionUpdateApplicationManager this$0;

                                       {
                                          this.$context = var1;
                                          this.this$0 = var2;
                                       }

                                       public void completed() {
                                          UIExtsKt.toast$default(this.$context, R.string.login_download_completion, 0, 2, (Object)null);
                                          this.this$0.setDownloading(false);
                                          String var3 = this.this$0.getPath();
                                          if (var3 != null) {
                                             Context var1 = this.$context;
                                             VersionUpdateApplicationManager var2 = this.this$0;
                                             BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, var2, var3, (Continuation)null) {
                                                final Context $context;
                                                final String $it;
                                                int label;
                                                final VersionUpdateApplicationManager this$0;

                                                {
                                                   this.$context = var1;
                                                   this.this$0 = var2;
                                                   this.$it = var3;
                                                }

                                                public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                                   return (Continuation)(new <anonymous constructor>(this.$context, this.this$0, this.$it, var2));
                                                }

                                                public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                                                   return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                                                }

                                                public final Object invokeSuspend(Object var1) {
                                                   Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                   int var2 = this.label;
                                                   if (var2 != 0) {
                                                      if (var2 != 1) {
                                                         throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                      }

                                                      ResultKt.throwOnFailure(var1);
                                                   } else {
                                                      ResultKt.throwOnFailure(var1);
                                                      VersionUpdateManager.Companion var6 = VersionUpdateManager.Companion;
                                                      Context var7 = this.$context;
                                                      String var3 = this.this$0.getMd5();
                                                      String var8 = this.$it;
                                                      Continuation var5 = (Continuation)this;
                                                      this.label = 1;
                                                      Object var10 = var6.downloadCompletion(var7, var3, var8, var5);
                                                      var1 = var10;
                                                      if (var10 == var4) {
                                                         return var4;
                                                      }
                                                   }

                                                   VersionUpdateApplicationDialog var9;
                                                   if ((Boolean)var1) {
                                                      var9 = this.this$0.versionUpdateDialog;
                                                      if (var9 != null) {
                                                         var9.dismiss();
                                                      }
                                                   } else {
                                                      var9 = this.this$0.versionUpdateDialog;
                                                      if (var9 != null) {
                                                         var9.showError();
                                                      }
                                                   }

                                                   return Unit.INSTANCE;
                                                }
                                             }), 2, (Object)null);
                                          }

                                       }

                                       public void error(Throwable var1) {
                                          UIExtsKt.toast$default(this.$context, R.string.login_download_error, 0, 2, (Object)null);
                                          VersionUpdateApplicationDialog var2 = this.this$0.versionUpdateDialog;
                                          if (var2 != null) {
                                             var2.showError();
                                          }

                                          this.this$0.setDownloading(false);
                                       }

                                       public void onPause() {
                                          if (!this.this$0.isCancel()) {
                                             UIExtsKt.toast$default(this.$context, R.string.login_download_pause, 0, 2, (Object)null);
                                          }

                                          VersionUpdateApplicationDialog var1 = this.this$0.versionUpdateDialog;
                                          if (var1 != null) {
                                             var1.showError();
                                          }

                                          this.this$0.setCancel(false);
                                          this.this$0.setDownloading(false);
                                       }

                                       public void progress(int var1) {
                                          VersionUpdateApplicationDialog var2 = this.this$0.versionUpdateDialog;
                                          if (var2 != null) {
                                             var2.setProgress(var1);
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
                              VersionUpdateApplicationManager var1 = this.this$0;
                              var1.setDownloading(true);
                              if ((new File(var1.getPath())).exists()) {
                                 (new File(var1.getPath())).delete();
                              }

                              DownLoadUtils.downLoadFileSpeedObserve$default(var2, var1.getDownloadPath(), var1.getPath(), false, 0L, 8, (Object)null);
                           }

                        } else {
                           UIExtsKt.toast$default(this.$context, R.string.login_download_doing, 0, 2, (Object)null);
                        }
                     }
                  }));
               }

               var5 = Unit.INSTANCE;
            } else {
               var5 = null;
            }

            return var5;
         }
      }), (Function0)(new Function0<Unit>(this, var2) {
         final ApplicationItem $editionVO;
         final VersionUpdateApplicationManager this$0;

         {
            this.this$0 = var1;
            this.$editionVO = var2;
         }

         public final Unit invoke() {
            VersionUpdateApplicationDialog var1 = this.this$0.versionUpdateDialog;
            Unit var2;
            if (var1 != null) {
               var1.reSetContent(this.$editionVO, true);
               var2 = Unit.INSTANCE;
            } else {
               var2 = null;
            }

            return var2;
         }
      }));
      VersionUpdateApplicationDialog var6 = this.versionUpdateDialog;
      if (var6 != null) {
         var6.show();
      }

      var6 = this.versionUpdateDialog;
      if (var6 != null) {
         var6.update();
      }

   }

   public final Integer getCode() {
      return this.code;
   }

   public final DownLoadUtils getDownLoadUtils() {
      return this.downLoadUtils;
   }

   public final String getDownloadPath() {
      return this.downloadPath;
   }

   public final String getMd5() {
      return this.md5;
   }

   public final String getName() {
      return this.name;
   }

   public final String getPath() {
      return this.path;
   }

   public final boolean isCancel() {
      return this.isCancel;
   }

   public final boolean isDownloading() {
      return this.isDownloading;
   }

   public final boolean isShow() {
      VersionUpdateApplicationDialog var2 = this.versionUpdateDialog;
      boolean var1;
      if (var2 != null && var2.isShowing()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final void setCancel(boolean var1) {
      this.isCancel = var1;
   }

   public final void setCode(Integer var1) {
      this.code = var1;
   }

   public final void setDownLoadUtils(DownLoadUtils var1) {
      this.downLoadUtils = var1;
   }

   public final void setDownloadPath(String var1) {
      this.downloadPath = var1;
   }

   public final void setDownloading(boolean var1) {
      this.isDownloading = var1;
   }

   public final void setMd5(String var1) {
      this.md5 = var1;
   }

   public final void setName(String var1) {
      this.name = var1;
   }

   public final void setPath(String var1) {
      this.path = var1;
   }
}
