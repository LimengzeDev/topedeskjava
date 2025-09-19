package com.tpln.network.detection.task;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.DateUtil;
import com.tpln.core.utils.FileUtilKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.network.R;
import com.tpln.network.detection.service.LDNetDiagnoListener;
import com.tpln.network.detection.service.LDNetDiagnoService;
import com.tpln.network.detection.utils.CoroutineScopeUtil;
import com.tpln.network.detection.utils.LDUpLoadUtilKt;
import com.tpln.network.detection.utils.NetDetectionUtilKt;
import com.tpln.network.entity.OSSAuthMode;
import com.tpln.network.retrofit.AnalyzedDnsUtilKt;
import com.tpln.network.retrofit.OnNetListener;
import com.tpln.upload.oss.AliyunOssUploadHelper;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0004H\u0016J\u0010\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0004H\u0016J\u000e\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004J\b\u0010(\u001a\u00020\u0004H\u0002J\b\u0010)\u001a\u00020\u001aH\u0016J\u000e\u0010*\u001a\u00020#2\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010+\u001a\u00020#2\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010,\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010-\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u0004J\u000e\u0010.\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u0004J\u0010\u0010/\u001a\u00020#2\b\u0010!\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R&\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"},
   d2 = {"Lcom/tpln/network/detection/task/TraceTask;", "Lcom/tpln/network/detection/task/BaseTask;", "Lcom/tpln/network/detection/service/LDNetDiagnoListener;", "host", "", "callBack", "Lcom/tpln/network/detection/task/TaskCallBack;", "(Ljava/lang/String;Lcom/tpln/network/detection/task/TaskCallBack;)V", "alwaysPing", "", "appCode", "appName", "appVersion", "createTime", "", "getCreateTime", "()J", "customDataMap", "", "", "getCustomDataMap", "()Ljava/util/Map;", "setCustomDataMap", "(Ljava/util/Map;)V", "deviceId", "mExecRunnable", "Ljava/lang/Runnable;", "getMExecRunnable", "()Ljava/lang/Runnable;", "setMExecRunnable", "(Ljava/lang/Runnable;)V", "maxCount", "", "url", "OnNetDiagnoFinished", "", "log", "OnNetDiagnoUpdated", "extractTimeStamp", "str", "getAppName", "getExecRunnable", "setAlwaysPing", "setAppCode", "setAppName", "setAppVersion", "setDeviceId", "setUrl", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TraceTask extends BaseTask implements LDNetDiagnoListener {
   private boolean alwaysPing;
   private String appCode;
   private String appName;
   private String appVersion;
   private final long createTime;
   private Map<String, ? extends Object> customDataMap;
   private String deviceId;
   private Runnable mExecRunnable;
   private final int maxCount = 20;
   private String url;

   // $FF: synthetic method
   public static void $r8$lambda$O19dPAiQQPC0lX0W4bZJNODBoaI(TraceTask var0, String var1, TaskCallBack var2) {
      mExecRunnable$lambda-0(var0, var1, var2);
   }

   public TraceTask(String var1, TaskCallBack var2) {
      super(var1, var2);
      StringBuilder var3 = new StringBuilder();
      var3.append(AppManagerKt.getTpVersionCode());
      var3.append("");
      this.appCode = var3.toString();
      this.appName = this.getAppName();
      this.deviceId = AppManagerKt.getIMEI();
      this.appVersion = AppManagerKt.getTpVersionName();
      this.customDataMap = (Map)(new HashMap());
      this.createTime = System.currentTimeMillis();
      this.mExecRunnable = new TraceTask$$ExternalSyntheticLambda0(this, var1, var2);
   }

   private final String getAppName() {
      Application var1 = AppManagerKt.getApplication();
      CharSequence var3 = null;
      PackageManager var7;
      if (var1 != null) {
         var7 = var1.getPackageManager();
      } else {
         var7 = null;
      }

      String var8;
      ApplicationInfo var11;
      label56: {
         label55: {
            PackageManager.NameNotFoundException var10000;
            label60: {
               Application var2;
               boolean var10001;
               try {
                  var2 = AppManagerKt.getApplication();
               } catch (PackageManager.NameNotFoundException var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label60;
               }

               if (var2 == null) {
                  break label55;
               }

               try {
                  var8 = var2.getPackageName();
               } catch (PackageManager.NameNotFoundException var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label60;
               }

               if (var8 == null || var7 == null) {
                  break label55;
               }

               try {
                  var11 = var7.getApplicationInfo(var8, 0);
                  break label56;
               } catch (PackageManager.NameNotFoundException var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            }

            PackageManager.NameNotFoundException var9 = var10000;
            var9.printStackTrace();
         }

         var11 = null;
      }

      String var10;
      if (var11 != null) {
         if (var7 != null) {
            var3 = var7.getApplicationLabel(var11);
         }

         if (var3 != null) {
            var8 = var3.toString();
            var10 = var8;
            if (var8 != null) {
               return var10;
            }
         }
      }

      var10 = "未知应用";
      return var10;
   }

   private static final void mExecRunnable$lambda_0/* $FF was: mExecRunnable$lambda-0*/(TraceTask var0, String var1, TaskCallBack var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");

      try {
         LDNetDiagnoService var3 = new LDNetDiagnoService((Context)AppManagerKt.getApplication(), var0.appCode, var0.appName, var0.appVersion, "", var0.deviceId, var1, "", "", "", "", var0.alwaysPing, (LDNetDiagnoListener)var0);
         var3.execute(new String[0]);
      } catch (Exception var4) {
         if (var2 != null) {
            CoroutineScopeUtil.launchMain((Function0)(new Function0<Boolean>(var2, var4) {
               final TaskCallBack $callBack;
               final Exception $e;

               {
                  this.$callBack = var1;
                  this.$e = var2;
               }

               public final Boolean invoke() {
                  this.$callBack.onFailed(this.$e);
                  return true;
               }
            }));
         }
      }

   }

   public void OnNetDiagnoFinished(String var1) {
      Intrinsics.checkNotNullParameter(var1, "log");
      if (this.callBack != null) {
         CoroutineScopeUtil.launchIO((Function0)(new Function0<Boolean>(this, var1) {
            final String $log;
            final TraceTask this$0;

            {
               this.this$0 = var1;
               this.$log = var2;
            }

            public final Boolean invoke() {
               AnalyzedDnsUtilKt.setNetListener((OnNetListener)(new OnNetListener(this.this$0, this.$log) {
                  final String $log;
                  final TraceTask this$0;

                  {
                     this.this$0 = var1;
                     this.$log = var2;
                  }

                  public void onResult(String var1, String var2, String var3) {
                     Intrinsics.checkNotNullParameter(var1, "ip");
                     Intrinsics.checkNotNullParameter(var2, "dns");
                     Intrinsics.checkNotNullParameter(var3, "operator");
                     StringBuilder var6 = new StringBuilder();
                     var6.append(ResourceUtils.getString(R.string.current_network_ip));
                     var6.append(var1);
                     var6.append('\n');
                     var6.append(ResourceUtils.getString(R.string.dns_address));
                     var6.append(var2);
                     var6.append('\n');
                     var6.append(ResourceUtils.getString(R.string.operator_info));
                     var6.append(var3);
                     var6.append('\n');
                     var6.append(ResourceUtils.getString(R.string.complete_url));
                     var6.append(this.this$0.url);
                     var6.append('\n');
                     var6.append(ResourceUtils.getString(R.string.custom_data));
                     var6.append(this.this$0.getCustomDataMap());
                     var6.append('\n');
                     var6.append(this.$log);
                     var1 = StringsKt.trimIndent(var6.toString());
                     this.this$0.callBack.onFinish(var1);
                     long var4 = System.currentTimeMillis();
                     StringBuilder var8 = new StringBuilder();
                     var8.append(ConstantsKt.getEnvPath());
                     var8.append("/net/detection/txt");
                     var3 = var8.toString();
                     var8 = new StringBuilder();
                     var8.append("netDetection_");
                     var8.append(var4);
                     File var7 = FileUtilKt.saveStringToFile(var1, var3, var8.toString(), ".txt");
                     LDUpLoadUtilKt.getUploadOssToken((Function1)(new Function1<OSSAuthMode, Unit>(this.this$0, var4, var7) {
                        final File $file;
                        final long $time;
                        final TraceTask this$0;

                        {
                           this.this$0 = var1;
                           this.$time = var2;
                           this.$file = var4;
                        }

                        public final void invoke(OSSAuthMode var1) {
                           this.this$0.callBack.onGetOSSTokenStatus(true);
                           CoroutineScopeUtil.launchIO((Function0)(new Function0<Boolean>(this.this$0, this.$time, this.$file, var1) {
                              final File $file;
                              final OSSAuthMode $ossAuthMode;
                              final long $time;
                              final TraceTask this$0;

                              {
                                 this.this$0 = var1;
                                 this.$time = var2;
                                 this.$file = var4;
                                 this.$ossAuthMode = var5;
                              }

                              public final Boolean invoke() {
                                 StringBuilder var3 = new StringBuilder();
                                 var3.append(ConstantsKt.getEnvPath());
                                 var3.append("/net/detection/txt");
                                 FileUtilKt.cleanFolder(var3.toString(), this.this$0.maxCount);
                                 var3 = new StringBuilder();
                                 var3.append(ConstantsKt.getEnvPath());
                                 var3.append("/net/detection/zip/detection_");
                                 var3.append(this.$time);
                                 var3.append(".zip");
                                 String var8 = var3.toString();
                                 var3 = new StringBuilder();
                                 var3.append(ConstantsKt.getEnvPath());
                                 var3.append("/net/detection/txt");
                                 FileUtilKt.zipFolder(var3.toString(), var8);
                                 Application var11 = AppManagerKt.getApplication();
                                 Object var7 = null;
                                 String var5;
                                 OSSAuthMode var6;
                                 String var12;
                                 if (var11 != null) {
                                    var6 = this.$ossAuthMode;
                                    AliyunOssUploadHelper var9 = AliyunOssUploadHelper.getInstance();
                                    Context var10 = var11.getApplicationContext();
                                    if (var6 != null) {
                                       var12 = var6.getEndpoint();
                                    } else {
                                       var12 = null;
                                    }

                                    String var4;
                                    if (var6 != null) {
                                       var4 = var6.getAccessKeyId();
                                    } else {
                                       var4 = null;
                                    }

                                    if (var6 != null) {
                                       var5 = var6.getAccessKeySecret();
                                    } else {
                                       var5 = null;
                                    }

                                    String var17;
                                    if (var6 != null) {
                                       var17 = var6.getSecurityToken();
                                    } else {
                                       var17 = null;
                                    }

                                    var9.initOssConfig(var10, var12, var4, var5, var17);
                                 }

                                 File var14 = this.$file;
                                 boolean var2 = false;
                                 boolean var1;
                                 if (var14 != null && var14.exists()) {
                                    var1 = true;
                                 } else {
                                    var1 = false;
                                 }

                                 if (var1) {
                                    StringBuilder var13 = new StringBuilder();
                                    var13.append("netDetection/");
                                    var13.append(AppManagerKt.getAppPackageName());
                                    var13.append('/');
                                    Object var16 = (CharSequence)TPSKV.INSTANCE.getStudentId();
                                    var1 = var2;
                                    if (((CharSequence)var16).length() == 0) {
                                       var1 = true;
                                    }

                                    if (var1) {
                                       var16 = "-1";
                                    }

                                    var13.append((String)var16);
                                    var13.append('/');
                                    var13.append(DateUtil.INSTANCE.getStringByFormat(this.$time, "yyyy-MM-dd"));
                                    var13.append('/');
                                    var13.append(DateUtil.INSTANCE.getStringByFormat(this.$time, "HH:mm:ss"));
                                    var13.append("/detection_");
                                    var13.append(this.$time);
                                    var13.append(".zip");
                                    var5 = var13.toString();
                                    AliyunOssUploadHelper var15 = AliyunOssUploadHelper.getInstance();
                                    var6 = this.$ossAuthMode;
                                    var12 = (String)var7;
                                    if (var6 != null) {
                                       var12 = var6.getBucket();
                                    }

                                    var15.upLoadFile(var12, var5, var8, (AliyunOssUploadHelper.onResultListener)(new AliyunOssUploadHelper.onResultListener(this.this$0) {
                                       final TraceTask this$0;

                                       {
                                          this.this$0 = var1;
                                       }

                                       public void onFail(String var1, String var2) {
                                          Intrinsics.checkNotNullParameter(var1, "s");
                                          Intrinsics.checkNotNullParameter(var2, "s1");
                                          this.this$0.callBack.onUploadStatus(false);
                                          L.d(ResourceUtils.getString(R.string.upload_failed));
                                       }

                                       public void onSuccess(String var1, String var2) {
                                          Intrinsics.checkNotNullParameter(var1, "s");
                                          Intrinsics.checkNotNullParameter(var2, "s1");
                                          this.this$0.callBack.onUploadStatus(true);
                                          L.d(ResourceUtils.getString(R.string.upload_success));
                                          FileUtilKt.deleteFileByPath(var1);
                                          StringBuilder var4 = new StringBuilder();
                                          var4.append(ConstantsKt.getEnvPath());
                                          var4.append("/net/detection/txt/netDetection_");
                                          var4.append(this.this$0.extractTimeStamp(var1));
                                          var4.append(".txt");
                                          FileUtilKt.deleteFileByPath(var4.toString());
                                          if (NetDetectionUtilKt.isFinishUpload()) {
                                             StringBuilder var3 = new StringBuilder();
                                             var3.append(ConstantsKt.getEnvPath());
                                             var3.append("/net");
                                             FileUtilKt.deleteFileByPath(var3.toString());
                                          }

                                       }

                                       public void onprogress(String var1) {
                                          Intrinsics.checkNotNullParameter(var1, "s");
                                       }
                                    }));
                                 }

                                 return true;
                              }
                           }));
                        }
                     }), (Function1)(new Function1<Exception, Unit>(this.this$0) {
                        final TraceTask this$0;

                        {
                           this.this$0 = var1;
                        }

                        public final void invoke(Exception var1) {
                           Intrinsics.checkNotNullParameter(var1, "e");
                           this.this$0.callBack.onGetOSSTokenStatus(false);
                           StringBuilder var2 = new StringBuilder();
                           var2.append(ResourceUtils.getString(R.string.oss_token_failed));
                           var2.append(var1.getMessage());
                           L.d(var2.toString());
                        }
                     }));
                  }
               }));
               return true;
            }
         }));
      }

   }

   public void OnNetDiagnoUpdated(String var1) {
      Intrinsics.checkNotNullParameter(var1, "log");
      if (this.callBack != null) {
         CoroutineScopeUtil.launchMain((Function0)(new Function0<Boolean>(this, var1) {
            final String $log;
            final TraceTask this$0;

            {
               this.this$0 = var1;
               this.$log = var2;
            }

            public final Boolean invoke() {
               this.this$0.callBack.onUpdated(this.$log);
               return true;
            }
         }));
      }

   }

   public final String extractTimeStamp(String var1) {
      Intrinsics.checkNotNullParameter(var1, "str");
      CharSequence var2 = (CharSequence)var1;
      var1 = var1.substring(StringsKt.lastIndexOf$default(var2, '_', 0, false, 6, (Object)null) + 1, StringsKt.lastIndexOf$default(var2, '.', 0, false, 6, (Object)null));
      Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String…ing(startIndex, endIndex)");
      return var1;
   }

   public final long getCreateTime() {
      return this.createTime;
   }

   public final Map<String, Object> getCustomDataMap() {
      return this.customDataMap;
   }

   public Runnable getExecRunnable() {
      return this.mExecRunnable;
   }

   public final Runnable getMExecRunnable() {
      return this.mExecRunnable;
   }

   public final void setAlwaysPing(boolean var1) {
      this.alwaysPing = var1;
   }

   public final void setAppCode(String var1) {
      Intrinsics.checkNotNullParameter(var1, "appCode");
      this.appCode = var1;
   }

   public final void setAppName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "appName");
      this.appName = var1;
   }

   public final void setAppVersion(String var1) {
      Intrinsics.checkNotNullParameter(var1, "appVersion");
      this.appVersion = var1;
   }

   public final void setCustomDataMap(Map<String, ? extends Object> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.customDataMap = var1;
   }

   public final void setDeviceId(String var1) {
      Intrinsics.checkNotNullParameter(var1, "deviceId");
      this.deviceId = var1;
   }

   public final void setMExecRunnable(Runnable var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.mExecRunnable = var1;
   }

   public final void setUrl(String var1) {
      this.url = var1;
   }
}
