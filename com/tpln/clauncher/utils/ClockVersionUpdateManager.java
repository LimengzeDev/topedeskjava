package com.tpln.clauncher.utils;

import android.text.TextUtils;
import com.tpln.clauncher.api.HomePageService;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.exts.FileExtsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.download.DownLoadUtils;
import com.tpln.core.utils.download.OnDownLoadListener;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.desktop_login.bean.EditionVO;
import com.tpln.network.entity.BaseModel;
import com.tpln.network.entity.BaseModelKt;
import com.tpln.network.entity.Result;
import com.tpln.network.retrofit.RetrofitToolFactory;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import okhttp3.MediaType;
import okhttp3.RequestBody;

@Metadata(
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011J\u0018\u0010\u001e\u001a\u00020\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001f\u001a\u00020\u0011J$\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110!j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011`\"H\u0002J\u0006\u0010#\u001a\u00020\u001aJ\u001a\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\tR\u001a\u0010\f\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015¨\u0006("},
   d2 = {"Lcom/tpln/clauncher/utils/ClockVersionUpdateManager;", "", "()V", "downLoadUtils", "Lcom/tpln/core/utils/download/DownLoadUtils;", "isCancel", "", "()Z", "setCancel", "(Z)V", "isDownloadComplete", "setDownloadComplete", "isDownloading", "setDownloading", "isInstall", "setInstall", "md5", "", "getMd5", "()Ljava/lang/String;", "setMd5", "(Ljava/lang/String;)V", "path", "getPath", "setPath", "checkVersion", "", "versionCode", "", "versionName", "downloadCompletion", "apkFilePath", "getHeaders", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "install", "showUpdateDialog", "tempVersion", "editionVO", "Lcom/tpln/desktop_login/bean/EditionVO;", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ClockVersionUpdateManager {
   private DownLoadUtils downLoadUtils;
   private boolean isCancel;
   private boolean isDownloadComplete;
   private boolean isDownloading;
   private boolean isInstall = true;
   private String md5;
   private String path = "";

   private final HashMap<String, String> getHeaders() {
      HashMap var1 = new HashMap();
      var1.put("appId", "4");
      return var1;
   }

   private final void showUpdateDialog(int var1, EditionVO var2) {
      Object var6 = null;
      String var4;
      if (var2 != null) {
         var4 = var2.getDownloadLink();
      } else {
         var4 = null;
      }

      if (!TextUtils.isEmpty((CharSequence)var4)) {
         String var5;
         if (var2 != null) {
            var5 = var2.getCheckCode();
         } else {
            var5 = null;
         }

         this.md5 = var5;
         var5 = (String)var6;
         if (var2 != null) {
            var5 = var2.getVersionCode();
         }

         StringBuilder var7 = new StringBuilder();
         var7.append(ConstantsKt.getEnvPath());
         var7.append("Protection-");
         var7.append(var5);
         var7.append(".apk");
         this.path = var7.toString();
         if (var1 != 0) {
            int var3;
            if (var5 != null) {
               var3 = Integer.parseInt(var5);
            } else {
               var3 = 0;
            }

            if (var1 >= var3) {
               return;
            }
         }

         this.isCancel = false;
         this.isDownloading = false;
         UtilExtsKt.nullTo(this.downLoadUtils, (Function0)(new Function0<Object>(this) {
            final ClockVersionUpdateManager this$0;

            {
               this.this$0 = var1;
            }

            public final Object invoke() {
               StringBuilder var2 = new StringBuilder();
               var2.append("downLoadUtils ");
               boolean var1;
               if (this.this$0.downLoadUtils == null) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               var2.append(var1);
               L.d(var2.toString());
               this.this$0.downLoadUtils = new DownLoadUtils();
               DownLoadUtils var3 = this.this$0.downLoadUtils;
               Unit var4;
               if (var3 != null) {
                  var3.setOnDownLoadListener((OnDownLoadListener)(new OnDownLoadListener(this.this$0) {
                     final ClockVersionUpdateManager this$0;

                     {
                        this.this$0 = var1;
                     }

                     public void completed() {
                        if (this.this$0.isInstall()) {
                           ClockVersionUpdateManager var1 = this.this$0;
                           var1.downloadCompletion(var1.getMd5(), this.this$0.getPath());
                        }

                        L.d("completed ");
                        this.this$0.setDownloading(false);
                        this.this$0.setDownloadComplete(true);
                     }

                     public void error(Throwable var1) {
                        this.this$0.setDownloading(false);
                        StringBuilder var2 = new StringBuilder();
                        var2.append("error = ");
                        String var3;
                        if (var1 != null) {
                           var3 = var1.getMessage();
                        } else {
                           var3 = null;
                        }

                        var2.append(var3);
                        L.d(var2.toString());
                     }

                     public void onPause() {
                        this.this$0.isCancel();
                        L.d("onPause ");
                        this.this$0.setCancel(false);
                        this.this$0.setDownloading(false);
                     }

                     public void progress(int var1) {
                        StringBuilder var2 = new StringBuilder();
                        var2.append("progress ");
                        var2.append(var1);
                        L.d(var2.toString());
                     }
                  }));
                  var4 = Unit.INSTANCE;
               } else {
                  var4 = null;
               }

               return var4;
            }
         }));
         DownLoadUtils var8 = this.downLoadUtils;
         if (var8 != null) {
            L.d("开始下载 ");
            this.isDownloading = true;
            var8.downLoadFile(var4, this.path, false);
         }

      }
   }

   public final void checkVersion(int var1, String var2) {
      Intrinsics.checkNotNullParameter(var2, "versionName");
      HashMap var3 = this.getHeaders();
      Map var4 = (Map)var3;
      var4.put("versionCode", String.valueOf(var1));
      var4.put("appVersion", var2);
      var4.put("channel", AppManagerKt.getChannel());
      var4.put("userId", TPSKV.INSTANCE.getStudentId());
      HomePageService var5 = (HomePageService)RetrofitToolFactory.Companion.getInstance(var3).getService(HomePageService.class);
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var5, var3, this, var1, (Continuation)null) {
         final HashMap<String, String> $map;
         final HomePageService $service;
         final int $versionCode;
         int label;
         final ClockVersionUpdateManager this$0;

         {
            this.$service = var1;
            this.$map = var2;
            this.this$0 = var3;
            this.$versionCode = var4;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$service, this.$map, this.this$0, this.$versionCode, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Exception var10000;
            label119: {
               Object var4;
               boolean var10001;
               CoroutineContext var20;
               Function2 var23;
               Result var25;
               Continuation var27;
               label143: {
                  label124: {
                     Continuation var19;
                     Object var21;
                     BaseModel var22;
                     label125: {
                        var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(var1);

                              boolean var2;
                              try {
                                 var2 = AppManagerKt.isInternationChannel();
                              } catch (Exception var15) {
                                 var10000 = var15;
                                 var10001 = false;
                                 break label119;
                              }

                              RequestBody var18;
                              if (var2) {
                                 try {
                                    HomePageService var24 = this.$service;
                                    var18 = RequestBody.Companion.create(MediaType.Companion.parse("application/json; charset=utf-8"), JsonUtil.INSTANCE.toJson(this.$map));
                                    var27 = (Continuation)this;
                                    this.label = 1;
                                    var21 = var24.checkUpdateInternational(var18, var27);
                                 } catch (Exception var10) {
                                    var10000 = var10;
                                    var10001 = false;
                                    break label119;
                                 }

                                 var1 = var21;
                                 if (var21 == var4) {
                                    return var4;
                                 }
                                 break label125;
                              }

                              try {
                                 HomePageService var5 = this.$service;
                                 var18 = RequestBody.Companion.create(MediaType.Companion.parse("application/json; charset=utf-8"), JsonUtil.INSTANCE.toJson(this.$map));
                                 Continuation var3 = (Continuation)this;
                                 this.label = 4;
                                 var21 = var5.getVersion(var18, var3);
                              } catch (Exception var14) {
                                 var10000 = var14;
                                 var10001 = false;
                                 break label119;
                              }

                              var1 = var21;
                              if (var21 == var4) {
                                 return var4;
                              }
                              break;
                           case 1:
                              try {
                                 ResultKt.throwOnFailure(var1);
                                 break label125;
                              } catch (Exception var11) {
                                 var10000 = var11;
                                 var10001 = false;
                                 break label119;
                              }
                           case 2:
                              try {
                                 ResultKt.throwOnFailure(var1);
                                 break label143;
                              } catch (Exception var12) {
                                 var10000 = var12;
                                 var10001 = false;
                                 break label119;
                              }
                           case 3:
                           case 6:
                              try {
                                 ResultKt.throwOnFailure(var1);
                                 return Unit.INSTANCE;
                              } catch (Exception var6) {
                                 var10000 = var6;
                                 var10001 = false;
                                 break label119;
                              }
                           case 4:
                              try {
                                 ResultKt.throwOnFailure(var1);
                                 break;
                              } catch (Exception var16) {
                                 var10000 = var16;
                                 var10001 = false;
                                 break label119;
                              }
                           case 5:
                              try {
                                 ResultKt.throwOnFailure(var1);
                                 break label124;
                              } catch (Exception var17) {
                                 var10000 = var17;
                                 var10001 = false;
                                 break label119;
                              }
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        try {
                           var22 = (BaseModel)var1;
                           var19 = (Continuation)this;
                           this.label = 5;
                           var21 = BaseModelKt.executeResponse$default(var22, (Function3)null, (Function2)null, var19, 3, (Object)null);
                        } catch (Exception var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label119;
                        }

                        var1 = var21;
                        if (var21 == var4) {
                           return var4;
                        }
                        break label124;
                     }

                     try {
                        var22 = (BaseModel)var1;
                        var19 = (Continuation)this;
                        this.label = 2;
                        var21 = BaseModelKt.executeResponse$default(var22, (Function3)null, (Function2)null, var19, 3, (Object)null);
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label119;
                     }

                     var1 = var21;
                     if (var21 == var4) {
                        return var4;
                     }
                     break label143;
                  }

                  try {
                     var25 = (Result)var1;
                     if (!(var25 instanceof Result.Success)) {
                        return Unit.INSTANCE;
                     }

                     var20 = (CoroutineContext)Dispatchers.getMain();
                     var23 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, this.$versionCode, var25, (Continuation)null) {
                        final Result<EditionVO> $result;
                        final int $versionCode;
                        int label;
                        final ClockVersionUpdateManager this$0;

                        {
                           this.this$0 = var1;
                           this.$versionCode = var2;
                           this.$result = var3;
                        }

                        public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                           return (Continuation)(new <anonymous constructor>(this.this$0, this.$versionCode, this.$result, var2));
                        }

                        public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                           return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                        }

                        public final Object invokeSuspend(Object var1) {
                           IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           if (this.label == 0) {
                              ResultKt.throwOnFailure(var1);
                              this.this$0.showUpdateDialog(this.$versionCode, (EditionVO)((Result.Success)this.$result).getData());
                              return Unit.INSTANCE;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     };
                     var23 = (Function2)var23;
                     var27 = (Continuation)this;
                     this.label = 6;
                     var1 = BuildersKt.withContext(var20, var23, var27);
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label119;
                  }

                  if (var1 == var4) {
                     return var4;
                  }

                  return Unit.INSTANCE;
               }

               try {
                  var25 = (Result)var1;
                  if (var25 instanceof Result.Success) {
                     var20 = (CoroutineContext)Dispatchers.getMain();
                     var23 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, this.$versionCode, var25, (Continuation)null) {
                        final Result<EditionVO> $result;
                        final int $versionCode;
                        int label;
                        final ClockVersionUpdateManager this$0;

                        {
                           this.this$0 = var1;
                           this.$versionCode = var2;
                           this.$result = var3;
                        }

                        public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                           return (Continuation)(new <anonymous constructor>(this.this$0, this.$versionCode, this.$result, var2));
                        }

                        public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                           return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                        }

                        public final Object invokeSuspend(Object var1) {
                           IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           if (this.label == 0) {
                              ResultKt.throwOnFailure(var1);
                              this.this$0.showUpdateDialog(this.$versionCode, (EditionVO)((Result.Success)this.$result).getData());
                              return Unit.INSTANCE;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     };
                     var23 = (Function2)var23;
                     var27 = (Continuation)this;
                     this.label = 3;
                     if (BuildersKt.withContext(var20, var23, var27) == var4) {
                        return var4;
                     }
                  }

                  return Unit.INSTANCE;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            }

            Exception var26 = var10000;
            var26.printStackTrace();
            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   public final void downloadCompletion(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var2, "apkFilePath");
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, var1, (Continuation)null) {
         final String $apkFilePath;
         final String $md5;
         int label;

         {
            this.$apkFilePath = var1;
            this.$md5 = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$apkFilePath, this.$md5, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               StringBuilder var5 = new StringBuilder();
               var5.append("downloadCompletion ");
               var5.append(this.$apkFilePath);
               L.d(var5.toString());
               Ref.BooleanRef var4 = new Ref.BooleanRef();
               String var2 = this.$md5;
               String var6;
               if (var2 != null) {
                  var6 = FileExtsKt.fileGetMD5(new File(this.$apkFilePath));
                  var4.element = TextUtils.equals((CharSequence)var2, (CharSequence)var6);
                  StringBuilder var3 = new StringBuilder();
                  var3.append("downloadCompletion ");
                  var3.append(var2);
                  var3.append(' ');
                  var3.append(var6);
                  L.d(var3.toString());
               }

               if (var4.element) {
                  L.d("开始安装 ");
                  if (MdmUtils.Companion.getINSTANCE().silentInstall(this.$apkFilePath, false)) {
                     var6 = "安装成功";
                  } else {
                     var6 = "安装失败";
                  }

                  L.d(var6);
               } else {
                  FileExtsKt.deleteFiles(this.$apkFilePath);
               }

               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 2, (Object)null);
   }

   public final String getMd5() {
      return this.md5;
   }

   public final String getPath() {
      return this.path;
   }

   public final void install() {
      if (this.isDownloadComplete && this.isInstall) {
         this.downloadCompletion(this.md5, this.path);
      }

   }

   public final boolean isCancel() {
      return this.isCancel;
   }

   public final boolean isDownloadComplete() {
      return this.isDownloadComplete;
   }

   public final boolean isDownloading() {
      return this.isDownloading;
   }

   public final boolean isInstall() {
      return this.isInstall;
   }

   public final void setCancel(boolean var1) {
      this.isCancel = var1;
   }

   public final void setDownloadComplete(boolean var1) {
      this.isDownloadComplete = var1;
   }

   public final void setDownloading(boolean var1) {
      this.isDownloading = var1;
   }

   public final void setInstall(boolean var1) {
      this.isInstall = var1;
   }

   public final void setMd5(String var1) {
      this.md5 = var1;
   }

   public final void setPath(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.path = var1;
   }
}
