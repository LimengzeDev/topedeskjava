package com.tpln.desktop_login.utils;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.tpln.core.storage.SPType;
import com.tpln.core.storage.TPS;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.PadType;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.desktop_login.api.LoginService;
import com.tpln.desktop_login.bean.NetWorkWhiteInfo;
import com.tpln.network.entity.BaseModel;
import com.tpln.network.entity.BaseModelKt;
import com.tpln.network.entity.Result;
import com.tpln.network.retrofit.RetrofitToolFactory;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0002J\u0006\u0010\u0016\u001a\u00020\fJ\u000e\u0010\u0017\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"},
   d2 = {"Lcom/tpln/desktop_login/utils/NetWorkWhiteConfigUtils;", "", "()V", "KEY_UPDATE_NETWORK_WHITE_TIMES", "", "mFourHour", "", "mLocalNetworkWhiteFile", "mMaxUpdateNetworkWhiteTimes", "", "mTwoHour", "configLocalNetWorkWhite", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "configOnlineNetWorkWhite", "getAssetFileContents", "context", "Landroid/content/Context;", "fileName", "getResetTimeMillis", "currentTimeMillis", "resetNetworkWhiteUpdateTimes", "timingConfigOnlineNetWorkWhite", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class NetWorkWhiteConfigUtils {
   private String KEY_UPDATE_NETWORK_WHITE_TIMES = "key.UPDATE_NETWORK_WHITE_TIMES";
   private long mFourHour = 14400000L;
   private final String mLocalNetworkWhiteFile = "network_white.json";
   private final int mMaxUpdateNetworkWhiteTimes = 5;
   private long mTwoHour = 7200000L;

   private final String getAssetFileContents(Context var1, String var2) {
      Exception var10000;
      String var30;
      label153: {
         boolean var10001;
         BufferedReader var27;
         label149: {
            Reader var26;
            try {
               InputStream var25 = var1.getAssets().open(var2);
               Intrinsics.checkNotNullExpressionValue(var25, "assetManager.open(fileName)");
               Charset var3 = Charsets.UTF_8;
               InputStreamReader var28 = new InputStreamReader(var25, var3);
               var26 = (Reader)var28;
               if (var26 instanceof BufferedReader) {
                  var27 = (BufferedReader)var26;
                  break label149;
               }
            } catch (Exception var24) {
               var10000 = var24;
               var10001 = false;
               break label153;
            }

            try {
               var27 = new BufferedReader(var26, 8192);
            } catch (Exception var23) {
               var10000 = var23;
               var10001 = false;
               break label153;
            }
         }

         Closeable var29;
         try {
            var29 = (Closeable)var27;
         } catch (Exception var22) {
            var10000 = var22;
            var10001 = false;
            break label153;
         }

         try {
            var30 = TextStreamsKt.readText((Reader)((BufferedReader)var29));
         } catch (Throwable var21) {
            Throwable var32 = var21;

            try {
               throw var32;
            } finally {
               try {
                  CloseableKt.closeFinally(var29, var32);
               } catch (Exception var18) {
                  var10000 = var18;
                  var10001 = false;
                  break label153;
               }
            }
         }

         try {
            CloseableKt.closeFinally(var29, (Throwable)null);
            return var30;
         } catch (Exception var20) {
            var10000 = var20;
            var10001 = false;
         }
      }

      Exception var31 = var10000;
      var31.printStackTrace();
      var30 = "";
      return var30;
   }

   private final long getResetTimeMillis(long var1) {
      Calendar var3 = Calendar.getInstance();
      var3.setTimeInMillis(var1);
      var3.set(11, 0);
      var3.set(12, 0);
      var3.set(13, 0);
      var3.set(14, 0);
      var3.add(5, 1);
      return var3.getTimeInMillis();
   }

   public final void configLocalNetWorkWhite(AppCompatActivity var1) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      if (PadType.I4 == AppManagerKt.getDeviceType()) {
         BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)var1), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
            final AppCompatActivity $activity;
            int label;
            final NetWorkWhiteConfigUtils this$0;

            {
               this.this$0 = var1;
               this.$activity = var2;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(this.this$0, this.$activity, var2));
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               if (this.label == 0) {
                  ResultKt.throwOnFailure(var1);
                  NetWorkWhiteConfigUtils var3 = this.this$0;
                  String var4 = var3.getAssetFileContents((Context)this.$activity, var3.mLocalNetworkWhiteFile);
                  boolean var2;
                  if (((CharSequence)var4).length() == 0) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  StringBuilder var6;
                  if (var2) {
                     MdmUtils.Companion.getINSTANCE().clearNetworkWhiteList();
                     var6 = new StringBuilder();
                     var6.append("configLocalNetWorkWhite getAssetFileContents content is empty getWebWhiteList1 = ");
                     var6.append(MdmUtils.Companion.getINSTANCE().getWebWhiteList(1));
                     var6.append(",getWebWhiteList2 = ");
                     var6.append(MdmUtils.Companion.getINSTANCE().getWebWhiteList(2));
                     L.d(var6.toString());
                     return Unit.INSTANCE;
                  } else {
                     NetWorkWhiteInfo var5 = (NetWorkWhiteInfo)JsonUtil.INSTANCE.fromJson(var4, NetWorkWhiteInfo.class);
                     if (var5 != null) {
                        MdmUtils.Companion.getINSTANCE().clearNetworkWhiteList();
                        MdmUtils.Companion.getINSTANCE().setNetworkWhiteList(var5.getDomainWhiteList(), 1);
                        var6 = new StringBuilder();
                        var6.append("configLocalNetWorkWhite getAssetFileContents content not empty getWebWhiteList1 = ");
                        var6.append(MdmUtils.Companion.getINSTANCE().getWebWhiteList(1));
                        var6.append(",getWebWhiteList2 = ");
                        var6.append(MdmUtils.Companion.getINSTANCE().getWebWhiteList(2));
                        L.d(var6.toString());
                     }

                     return Unit.INSTANCE;
                  }
               } else {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }
         }), 2, (Object)null);
      }

   }

   public final void configOnlineNetWorkWhite(AppCompatActivity var1) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      if (PadType.I4 == AppManagerKt.getDeviceType()) {
         LoginService var2 = (LoginService)RetrofitToolFactory.Companion.getInstance((HashMap)null).getService(LoginService.class);
         BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)var1), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, this, var1, (Continuation)null) {
            final AppCompatActivity $activity;
            final LoginService $service;
            int label;
            final NetWorkWhiteConfigUtils this$0;

            {
               this.$service = var1;
               this.this$0 = var2;
               this.$activity = var3;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(this.$service, this.this$0, this.$activity, var2));
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               Exception var10000;
               StringBuilder var16;
               label83: {
                  Object var4;
                  boolean var10001;
                  label84: {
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
                                 break label83;
                              }
                           }

                           try {
                              ResultKt.throwOnFailure(var1);
                              break label84;
                           } catch (Exception var11) {
                              var10000 = var11;
                              var10001 = false;
                              break label83;
                           }
                        }

                        try {
                           ResultKt.throwOnFailure(var1);
                        } catch (Exception var10) {
                           var10000 = var10;
                           var10001 = false;
                           break label83;
                        }
                     } else {
                        ResultKt.throwOnFailure(var1);

                        try {
                           LoginService var3 = this.$service;
                           Continuation var13 = (Continuation)this;
                           this.label = 1;
                           var15 = var3.getDomainAndIpWhiteList(var13);
                        } catch (Exception var9) {
                           var10000 = var9;
                           var10001 = false;
                           break label83;
                        }

                        var1 = var15;
                        if (var15 == var4) {
                           return var4;
                        }
                     }

                     try {
                        BaseModel var14 = (BaseModel)var1;
                        Continuation var17 = (Continuation)this;
                        this.label = 2;
                        var15 = BaseModelKt.executeResponse$default(var14, (Function3)null, (Function2)null, var17, 3, (Object)null);
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label83;
                     }

                     var1 = var15;
                     if (var15 == var4) {
                        return var4;
                     }
                  }

                  try {
                     Result var5 = (Result)var1;
                     if (var5 instanceof Result.Success) {
                        CoroutineContext var18 = (CoroutineContext)Dispatchers.getMain();
                        Function2 var20 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var5, this.this$0, this.$activity, (Continuation)null) {
                           final AppCompatActivity $activity;
                           final Result<NetWorkWhiteInfo> $result;
                           int label;
                           final NetWorkWhiteConfigUtils this$0;

                           {
                              this.$result = var1;
                              this.this$0 = var2;
                              this.$activity = var3;
                           }

                           public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                              return (Continuation)(new <anonymous constructor>(this.$result, this.this$0, this.$activity, var2));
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
                                 NetWorkWhiteInfo var9 = (NetWorkWhiteInfo)((Result.Success)this.$result).getData();
                                 Unit var12;
                                 if (var9 != null) {
                                    NetWorkWhiteConfigUtils var8 = this.this$0;
                                    AppCompatActivity var7 = this.$activity;
                                    MdmUtils.Companion.getINSTANCE().clearNetworkWhiteList();
                                    StringBuilder var5 = new StringBuilder();
                                    var5.append("configOnlineNetWorkWhite getDomainAndIpWhiteList clearNetworkWhiteList getWebWhiteList1 = ");
                                    var5.append(MdmUtils.Companion.getINSTANCE().getWebWhiteList(1));
                                    var5.append(",getWebWhiteList2 = ");
                                    var5.append(MdmUtils.Companion.getINSTANCE().getWebWhiteList(2));
                                    L.d(var5.toString());
                                    List var15 = var9.getDomainWhiteList();
                                    boolean var4 = false;
                                    int var2;
                                    if (var15 != null) {
                                       var2 = var15.size();
                                    } else {
                                       var2 = 0;
                                    }

                                    boolean var13;
                                    if (var2 != 0) {
                                       var13 = true;
                                    } else {
                                       var13 = false;
                                    }

                                    var15 = var9.getIpWhiteList();
                                    int var3;
                                    if (var15 != null) {
                                       var3 = var15.size();
                                    } else {
                                       var3 = 0;
                                    }

                                    boolean var14;
                                    if (var3 != 0) {
                                       var14 = true;
                                    } else {
                                       var14 = false;
                                    }

                                    if (var13 || var14) {
                                       HashSet var6 = new HashSet();
                                       HashSet var16 = new HashSet();
                                       String var17 = var8.getAssetFileContents((Context)var7, var8.mLocalNetworkWhiteFile);
                                       var13 = var4;
                                       if (((CharSequence)var17).length() == 0) {
                                          var13 = true;
                                       }

                                       if (!var13) {
                                          NetWorkWhiteInfo var18 = (NetWorkWhiteInfo)JsonUtil.INSTANCE.fromJson(var17, NetWorkWhiteInfo.class);
                                          List var19;
                                          if (var18 != null) {
                                             var19 = var18.getDomainWhiteList();
                                             if (var19 != null) {
                                                Boxing.boxBoolean(var6.addAll((Collection)var19));
                                             }
                                          }

                                          var19 = var9.getDomainWhiteList();
                                          if (var19 != null) {
                                             Boxing.boxBoolean(var6.addAll((Collection)var19));
                                          }

                                          List var10 = var9.getIpWhiteList();
                                          if (var10 != null) {
                                             Boxing.boxBoolean(var16.addAll((Collection)var10));
                                          }

                                          MdmUtils.Companion.getINSTANCE().setNetworkWhiteList(CollectionsKt.toMutableList((Collection)var6), 1);
                                          MdmUtils.Companion.getINSTANCE().setNetworkWhiteList(CollectionsKt.toMutableList((Collection)var16), 2);
                                          StringBuilder var11 = new StringBuilder();
                                          var11.append("configOnlineNetWorkWhite getDomainAndIpWhiteList Result  Success getWebWhiteList1 = ");
                                          var11.append(MdmUtils.Companion.getINSTANCE().getWebWhiteList(1));
                                          var11.append(",getWebWhiteList2 = ");
                                          var11.append(MdmUtils.Companion.getINSTANCE().getWebWhiteList(2));
                                          L.d(var11.toString());
                                       }
                                    }

                                    var12 = Unit.INSTANCE;
                                 } else {
                                    var12 = null;
                                 }

                                 return var12;
                              }
                           }
                        };
                        var20 = (Function2)var20;
                        Continuation var21 = (Continuation)this;
                        this.label = 3;
                        if (BuildersKt.withContext(var18, var20, var21) == var4) {
                           return var4;
                        }

                        return Unit.INSTANCE;
                     }
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label83;
                  }

                  try {
                     MdmUtils.Companion.getINSTANCE().clearNetworkWhiteList();
                     var16 = new StringBuilder();
                     var16.append("configOnlineNetWorkWhite getDomainAndIpWhiteList Result no Success getWebWhiteList1 = ");
                     var16.append(MdmUtils.Companion.getINSTANCE().getWebWhiteList(1));
                     var16.append(",getWebWhiteList2 = ");
                     var16.append(MdmUtils.Companion.getINSTANCE().getWebWhiteList(2));
                     L.d(var16.toString());
                     return Unit.INSTANCE;
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                  }
               }

               Exception var19 = var10000;
               var19.printStackTrace();
               MdmUtils.Companion.getINSTANCE().clearNetworkWhiteList();
               var16 = new StringBuilder();
               var16.append("configOnlineNetWorkWhite getDomainAndIpWhiteList Exception =");
               var16.append(var19.getMessage());
               var16.append(" getWebWhiteList1 = ");
               var16.append(MdmUtils.Companion.getINSTANCE().getWebWhiteList(1));
               var16.append(",getWebWhiteList2 = ");
               var16.append(MdmUtils.Companion.getINSTANCE().getWebWhiteList(2));
               L.d(var16.toString());
               return Unit.INSTANCE;
            }
         }), 2, (Object)null);
      }

   }

   public final void resetNetworkWhiteUpdateTimes() {
      TPS.INSTANCE.set(SPType.SP_TYPE_USER, this.KEY_UPDATE_NETWORK_WHITE_TIMES, 0);
   }

   public final void timingConfigOnlineNetWorkWhite(AppCompatActivity var1) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      if (PadType.I4 == AppManagerKt.getDeviceType()) {
         BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)var1), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
            final AppCompatActivity $activity;
            int I$0;
            private Object L$0;
            int label;
            final NetWorkWhiteConfigUtils this$0;

            {
               this.this$0 = var1;
               this.$activity = var2;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               Function2 var3 = new <anonymous constructor>(this.this$0, this.$activity, var2);
               var3.L$0 = var1;
               return (Continuation)var3;
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               Object var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               long var3;
               CoroutineScope var9;
               CoroutineScope var11;
               <undefinedtype> var13;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var2 = this.I$0;
                  var9 = (CoroutineScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  TPS.INSTANCE.set(SPType.SP_TYPE_USER, this.this$0.KEY_UPDATE_NETWORK_WHITE_TIMES, Boxing.boxInt(var2 + 1));
                  this.this$0.configOnlineNetWorkWhite(this.$activity);
                  var11 = var9;
                  var3 = System.currentTimeMillis();
                  var9 = var9;
                  var13 = this;
                  if (var3 >= this.this$0.getResetTimeMillis(var3)) {
                     TPS.INSTANCE.set(SPType.SP_TYPE_USER, this.this$0.KEY_UPDATE_NETWORK_WHITE_TIMES, Boxing.boxInt(0));
                     var9 = var11;
                     var13 = this;
                  }

                  if (!CoroutineScopeKt.isActive(var9)) {
                     return Unit.INSTANCE;
                  }
               } else {
                  ResultKt.throwOnFailure(var1);
                  var9 = (CoroutineScope)this.L$0;
                  var13 = this;
                  if (!CoroutineScopeKt.isActive(var9)) {
                     return Unit.INSTANCE;
                  }
               }

               do {
                  var2 = ((Number)TPS.INSTANCE.get(SPType.SP_TYPE_USER, var13.this$0.KEY_UPDATE_NETWORK_WHITE_TIMES, Boxing.boxInt(0))).intValue();
                  var11 = var9;
                  <undefinedtype> var10 = var13;
                  if (var2 < var13.this$0.mMaxUpdateNetworkWhiteTimes) {
                     long var7 = Random.Default.nextLong(var13.this$0.mTwoHour, var13.this$0.mFourHour + 1L);
                     StringBuilder var14 = new StringBuilder();
                     var14.append("timingConfigOnlineNetWorkWhite randomDelay =[");
                     var14.append(var7);
                     var14.append("], randomDelayFormatHour = [");
                     var3 = var7 / (long)1000;
                     long var5 = (long)60;
                     var14.append(var3 / var5 / var5);
                     var14.append(']');
                     L.d(var14.toString());
                     Continuation var15 = (Continuation)var13;
                     var13.L$0 = var9;
                     var13.I$0 = var2;
                     var13.label = 1;
                     if (DelayKt.delay(var7, var15) == var12) {
                        return var12;
                     }

                     TPS.INSTANCE.set(SPType.SP_TYPE_USER, var13.this$0.KEY_UPDATE_NETWORK_WHITE_TIMES, Boxing.boxInt(var2 + 1));
                     var13.this$0.configOnlineNetWorkWhite(var13.$activity);
                     var10 = var13;
                     var11 = var9;
                  }

                  var3 = System.currentTimeMillis();
                  var9 = var11;
                  var13 = var10;
                  if (var3 >= var10.this$0.getResetTimeMillis(var3)) {
                     TPS.INSTANCE.set(SPType.SP_TYPE_USER, var10.this$0.KEY_UPDATE_NETWORK_WHITE_TIMES, Boxing.boxInt(0));
                     var9 = var11;
                     var13 = var10;
                  }
               } while(CoroutineScopeKt.isActive(var9));

               return Unit.INSTANCE;
            }
         }), 2, (Object)null);
      }

   }
}
