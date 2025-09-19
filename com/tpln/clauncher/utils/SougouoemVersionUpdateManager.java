package com.tpln.clauncher.utils;

import android.text.TextUtils;
import com.tpln.clauncher.api.HomePageService;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.ThreadManager;
import com.tpln.core.utils.download.DownLoadUtils;
import com.tpln.core.utils.download.OnDownLoadListener;
import com.tpln.desktop_login.bean.EditionVO;
import com.tpln.network.entity.BaseModel;
import com.tpln.network.entity.BaseModelKt;
import com.tpln.network.entity.Result;
import com.tpln.network.retrofit.RetrofitToolFactory;
import java.util.HashMap;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

@Metadata(
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0011J\u0012\u0010\u001b\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u000e\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0011J$\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110!j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011`\"H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\tR\u001a\u0010\f\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006#"},
   d2 = {"Lcom/tpln/clauncher/utils/SougouoemVersionUpdateManager;", "", "()V", "downLoadUtils", "Lcom/tpln/core/utils/download/DownLoadUtils;", "isCancel", "", "()Z", "setCancel", "(Z)V", "isDownloadComplete", "setDownloadComplete", "isDownloading", "setDownloading", "isInstall", "setInstall", "path", "", "getPath", "()Ljava/lang/String;", "setPath", "(Ljava/lang/String;)V", "checkVersion", "", "versionCode", "", "versionName", "downloadAPK", "editionVO", "Lcom/tpln/desktop_login/bean/EditionVO;", "downloadCompletion", "apkFilePath", "getHeaders", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SougouoemVersionUpdateManager {
   private DownLoadUtils downLoadUtils;
   private boolean isCancel;
   private boolean isDownloadComplete;
   private boolean isDownloading;
   private boolean isInstall = true;
   private String path = "";

   // $FF: synthetic method
   public static void $r8$lambda$ggTSoZsD8ST6KJwQZaorZ3ulu6o(String var0) {
      downloadCompletion$lambda$2(var0);
   }

   private final void downloadAPK(EditionVO var1) {
      String var3 = null;
      String var2;
      if (var1 != null) {
         var2 = var1.getDownloadLink();
      } else {
         var2 = null;
      }

      if (!TextUtils.isEmpty((CharSequence)var2)) {
         StringBuilder var4 = new StringBuilder();
         var4.append(ConstantsKt.getEnvPath());
         var4.append("Sougou-");
         if (var1 != null) {
            var3 = var1.getVersionCode();
         }

         var4.append(var3);
         var4.append(".apk");
         this.path = var4.toString();
         this.isCancel = false;
         this.isDownloading = false;
         UtilExtsKt.nullTo(this.downLoadUtils, (Function0)(new Function0<Object>(this) {
            final SougouoemVersionUpdateManager this$0;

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
                     final SougouoemVersionUpdateManager this$0;

                     {
                        this.this$0 = var1;
                     }

                     public void completed() {
                        if (this.this$0.isInstall()) {
                           SougouoemVersionUpdateManager var1 = this.this$0;
                           var1.downloadCompletion(var1.getPath());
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
         DownLoadUtils var5 = this.downLoadUtils;
         if (var5 != null) {
            L.d("开始下载 ");
            this.isDownloading = true;
            var5.downLoadFile(var2, this.path, false);
         }

      }
   }

   private static final void downloadCompletion$lambda$2(String var0) {
      Intrinsics.checkNotNullParameter(var0, "$apkFilePath");
      StringBuilder var1 = new StringBuilder();
      var1.append("downloadCompletion ");
      var1.append(var0);
      L.d(var1.toString());
      MdmUtils.Companion.getINSTANCE().silentInstall(var0, true);
   }

   private final HashMap<String, String> getHeaders() {
      HashMap var1 = new HashMap();
      var1.put("appId", "4");
      return var1;
   }

   public final void checkVersion(int var1, String var2) {
      Intrinsics.checkNotNullParameter(var2, "versionName");
      HashMap var3 = this.getHeaders();
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var3, var1, this, (Continuation)null) {
         final HashMap<String, String> $map;
         final int $versionCode;
         int label;
         final SougouoemVersionUpdateManager this$0;

         {
            this.$map = var1;
            this.$versionCode = var2;
            this.this$0 = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$map, this.$versionCode, this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Exception var10000;
            label93: {
               Continuation var3;
               Object var4;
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
                        HomePageService var12 = (HomePageService)RetrofitToolFactory.Companion.getInstance(this.$map).getService(HomePageService.class);
                        var3 = (Continuation)this;
                        this.label = 1;
                        var15 = var12.getSouGouVersion(var3);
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
                     BaseModel var16 = (BaseModel)var1;
                     Continuation var13 = (Continuation)this;
                     this.label = 2;
                     var15 = BaseModelKt.executeResponse$default(var16, (Function3)null, (Function2)null, var13, 3, (Object)null);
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
                  Function2 var18 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$versionCode, var5, this.this$0, (Continuation)null) {
                     final Result<EditionVO> $result;
                     final int $versionCode;
                     int label;
                     final SougouoemVersionUpdateManager this$0;

                     {
                        this.$versionCode = var1;
                        this.$result = var2;
                        this.this$0 = var3;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.$versionCode, this.$result, this.this$0, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        } else {
                           int var2;
                           int var3;
                           label19: {
                              ResultKt.throwOnFailure(var1);
                              var3 = this.$versionCode;
                              EditionVO var4 = (EditionVO)((Result.Success)this.$result).getData();
                              if (var4 != null) {
                                 String var5 = var4.getVersionCode();
                                 if (var5 != null) {
                                    var2 = Integer.parseInt(var5);
                                    break label19;
                                 }
                              }

                              var2 = 0;
                           }

                           if (var3 < var2) {
                              this.this$0.downloadAPK((EditionVO)((Result.Success)this.$result).getData());
                           }

                           return Unit.INSTANCE;
                        }
                     }
                  };
                  Function2 var19 = (Function2)var18;
                  var3 = (Continuation)this;
                  this.label = 3;
                  var1 = BuildersKt.withContext(var17, var19, var3);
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

   public final void downloadCompletion(String var1) {
      Intrinsics.checkNotNullParameter(var1, "apkFilePath");
      ThreadManager.Companion.getINSTANCE().setExecutors(new SougouoemVersionUpdateManager$$ExternalSyntheticLambda0(var1));
   }

   public final String getPath() {
      return this.path;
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

   public final void setPath(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.path = var1;
   }
}
