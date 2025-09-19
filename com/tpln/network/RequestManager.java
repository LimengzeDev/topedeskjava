package com.tpln.network;

import android.text.TextUtils;
import com.tpln.core.utils.L;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.network.entity.GetEntity;
import com.tpln.network.entity.HostEntity;
import com.tpln.network.entity.PostEntity;
import com.tpln.network.entity.RequestEntity;
import com.tpln.network.entity.ResponseEntity;
import com.tpln.network.interfaces.RequestCallBack;
import com.tpln.network.retrofit.HostChangeInterceptor;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0002\u0013\u0014B\u0005¢\u0006\u0002\u0010\u0002J0\u0010\u0003\u001a\u00020\u0004\"\u0006\b\u0000\u0010\u0005\u0018\u0001\"\u0010\b\u0001\u0010\u0006\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00050\u00072\u0006\u0010\b\u001a\u0002H\u0006H\u0086\b¢\u0006\u0002\u0010\tJ6\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000b\"\u0006\b\u0000\u0010\u0005\u0018\u0001\"\u0010\b\u0001\u0010\u0006\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00050\u00072\u0006\u0010\b\u001a\u0002H\u0006H\u0086\b¢\u0006\u0002\u0010\fJ0\u0010\r\u001a\u00020\u000e\"\u0006\b\u0000\u0010\u0005\u0018\u0001\"\u0010\b\u0001\u0010\u0006\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00050\u00072\u0006\u0010\b\u001a\u0002H\u0006H\u0086\b¢\u0006\u0002\u0010\u000fJ\"\u0010\u0010\u001a\u00020\u0004\"\f\b\u0000\u0010\u0006*\u0006\u0012\u0002\b\u00030\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0011J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000b\"\f\b\u0000\u0010\u0006*\u0006\u0012\u0002\b\u00030\u000b\"\u0004\b\u0001\u0010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0011¨\u0006\u0015"},
   d2 = {"Lcom/tpln/network/RequestManager;", "", "()V", "enqueue", "", "R", "T", "Lcom/tpln/network/entity/RequestEntity;", "params", "(Lcom/tpln/network/entity/RequestEntity;)V", "execute", "Lcom/tpln/network/entity/ResponseEntity;", "(Lcom/tpln/network/entity/RequestEntity;)Lcom/tpln/network/entity/ResponseEntity;", "getRequestType", "Lcom/tpln/network/RequestManager$RequestType;", "(Lcom/tpln/network/entity/RequestEntity;)Lcom/tpln/network/RequestManager$RequestType;", "postAsync", "Lcom/tpln/network/entity/PostEntity;", "postExc", "Companion", "RequestType", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class RequestManager {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static HashMap<String, String> baseUrl;
   private static final String http = "http://";
   private static final String https = "https://";
   private static final Lazy<RequestManager> instance$delegate;

   static {
      instance$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      baseUrl = new HashMap();
   }

   // $FF: synthetic method
   public final <R, T extends RequestEntity<R>> void enqueue(T var1) {
      Intrinsics.checkNotNullParameter(var1, "params");
      RequestType var2;
      if (var1 instanceof PostEntity) {
         var2 = RequestManager.RequestType.POST;
      } else if (var1 instanceof GetEntity) {
         var2 = RequestManager.RequestType.GET;
      } else {
         var2 = RequestManager.RequestType.POST;
      }

      RequestCallBack var13;
      Call var17;
      if (var2 == RequestManager.RequestType.POST) {
         RequestServiceExec var4 = RequestServiceExec.Companion.getInstance();
         if (var4.checkUrl(var1)) {
            Request.Builder var6 = var4.getBuilder((Map)RequestEntity.getHeader$default(var1, (HashMap)null, 1, (Object)null)).url(var1.getUrl());
            RequestBody.Companion var5 = RequestBody.Companion;
            String var3 = var1.getContent();
            String var15 = var3;
            if (var3 == null) {
               var15 = "";
            }

            Request var19 = var6.post(var5.create(var15, RequestServiceExec.Companion.getJson())).build();
            var13 = var1.getCallBack();

            try {
               OkHttpClient var16 = var4.getHttpClient();
               Intrinsics.checkNotNull(var16);
               var17 = var16.newCall(var19);
               Intrinsics.needClassReification();
               Callback var21 = new Callback(var13, var4) {
                  final RequestCallBack $httpCallBack;
                  final RequestServiceExec this$0;

                  public {
                     this.$httpCallBack = var1;
                     this.this$0 = var2;
                  }

                  public void onFailure(Call var1, IOException var2) {
                     Intrinsics.checkNotNullParameter(var1, "call");
                     Intrinsics.checkNotNullParameter(var2, "e");
                     String var3;
                     if (var1.request().body() != null) {
                        var3 = String.valueOf(var2.getMessage());
                     } else {
                        var3 = "server not return message !";
                     }

                     RequestCallBack var4 = this.$httpCallBack;
                     if (var4 != null) {
                        var4.onFail(-1, var3);
                     }

                  }

                  public void onResponse(Call var1, Response var2) throws IOException {
                     Intrinsics.checkNotNullParameter(var1, "call");
                     Intrinsics.checkNotNullParameter(var2, "response");
                     RequestCallBack var14;
                     if (var2.code() == 200) {
                        ResponseBody var12 = var2.body();
                        Intrinsics.checkNotNull(var12);
                        String var13 = var12.string();

                        Exception var10000;
                        label67: {
                           CharSequence var16;
                           boolean var10001;
                           try {
                              Intrinsics.reifiedOperationMarker(4, "R");
                              String var4 = Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
                              StringBuilder var3 = new StringBuilder();
                              var3.append("onResponse ");
                              var3.append(var4);
                              L.d(var3.toString());
                              Intrinsics.reifiedOperationMarker(4, "R");
                              var16 = (CharSequence)Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
                           } catch (Exception var11) {
                              var10000 = var11;
                              var10001 = false;
                              break label67;
                           }

                           Class var19 = String.class;

                           Class var5;
                           label68: {
                              RequestCallBack var17;
                              try {
                                 var5 = (Class)var19;
                                 if (!TextUtils.equals(var16, (CharSequence)var19.getSimpleName())) {
                                    break label68;
                                 }

                                 var17 = this.$httpCallBack;
                              } catch (Exception var10) {
                                 var10000 = var10;
                                 var10001 = false;
                                 break label67;
                              }

                              if (var17 == null) {
                                 return;
                              }

                              try {
                                 Intrinsics.reifiedOperationMarker(1, "R");
                                 var17.onSuccess((Object)var13);
                                 return;
                              } catch (Exception var6) {
                                 var10000 = var6;
                                 var10001 = false;
                                 break label67;
                              }
                           }

                           JsonUtil var18;
                           try {
                              var18 = JsonUtil.INSTANCE;
                              Intrinsics.reifiedOperationMarker(4, "R");
                           } catch (Exception var9) {
                              var10000 = var9;
                              var10001 = false;
                              break label67;
                           }

                           var5 = Object.class;

                           Object var20;
                           try {
                              var19 = (Class)var5;
                              var20 = var18.fromJson(var13, var5);
                              var14 = this.$httpCallBack;
                           } catch (Exception var8) {
                              var10000 = var8;
                              var10001 = false;
                              break label67;
                           }

                           if (var14 == null) {
                              return;
                           }

                           try {
                              var14.onSuccess(var20);
                              return;
                           } catch (Exception var7) {
                              var10000 = var7;
                              var10001 = false;
                           }
                        }

                        Exception var15 = var10000;
                        var15.getStackTrace();
                        var14 = this.$httpCallBack;
                        Intrinsics.checkNotNull(var14);
                        var14.onFail(var2.code(), var2.message());
                     } else {
                        var14 = this.$httpCallBack;
                        Intrinsics.checkNotNull(var14);
                        var14.onFail(var2.code(), var2.message());
                     }

                  }
               };
               var17.enqueue((Callback)var21);
            } catch (Exception var12) {
               var12.getStackTrace();
               if (var13 != null) {
                  var13.onFail(-1, "request error");
               }
            }
         }
      } else if (var2 == RequestManager.RequestType.GET) {
         RequestServiceExec var23 = RequestServiceExec.Companion.getInstance();

         Exception var10000;
         label81: {
            boolean var10001;
            try {
               if (!var23.checkUrl(var1)) {
                  return;
               }
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label81;
            }

            Request var18;
            try {
               var18 = var23.getBuilder((Map)RequestEntity.getHeader$default(var1, (HashMap)null, 1, (Object)null)).url(var23.appendParams(var1.getUrl(), (Map)var1.getParams())).build();
               var13 = var1.getCallBack();
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label81;
            }

            try {
               OkHttpClient var20 = var23.getHttpClient();
               Intrinsics.checkNotNull(var20);
               var17 = var20.newCall(var18);
               Intrinsics.needClassReification();
               Callback var22 = new Callback(var13, var23) {
                  final RequestCallBack $httpCallBack;
                  final RequestServiceExec this$0;

                  public {
                     this.$httpCallBack = var1;
                     this.this$0 = var2;
                  }

                  public void onFailure(Call var1, IOException var2) {
                     Intrinsics.checkNotNullParameter(var1, "call");
                     Intrinsics.checkNotNullParameter(var2, "e");
                     String var3;
                     if (var1.request().body() != null) {
                        var3 = String.valueOf(var2.getMessage());
                     } else {
                        var3 = "server not return message !";
                     }

                     RequestCallBack var4 = this.$httpCallBack;
                     if (var4 != null) {
                        var4.onFail(-1, var3);
                     }

                  }

                  public void onResponse(Call var1, Response var2) throws IOException {
                     Intrinsics.checkNotNullParameter(var1, "call");
                     Intrinsics.checkNotNullParameter(var2, "response");
                     RequestCallBack var14;
                     if (var2.code() == 200) {
                        ResponseBody var12 = var2.body();
                        Intrinsics.checkNotNull(var12);
                        String var13 = var12.string();

                        Exception var10000;
                        label67: {
                           CharSequence var5;
                           boolean var10001;
                           try {
                              Intrinsics.reifiedOperationMarker(4, "R");
                              String var3 = Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
                              StringBuilder var4 = new StringBuilder();
                              var4.append("onResponse ");
                              var4.append(var3);
                              L.d(var4.toString());
                              Intrinsics.reifiedOperationMarker(4, "R");
                              var5 = (CharSequence)Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
                           } catch (Exception var11) {
                              var10000 = var11;
                              var10001 = false;
                              break label67;
                           }

                           Class var16 = String.class;

                           Class var18;
                           label68: {
                              RequestCallBack var17;
                              try {
                                 var18 = (Class)var16;
                                 if (!TextUtils.equals(var5, (CharSequence)var16.getSimpleName())) {
                                    break label68;
                                 }

                                 var17 = this.$httpCallBack;
                              } catch (Exception var10) {
                                 var10000 = var10;
                                 var10001 = false;
                                 break label67;
                              }

                              if (var17 == null) {
                                 return;
                              }

                              try {
                                 Intrinsics.reifiedOperationMarker(1, "R");
                                 var17.onSuccess((Object)var13);
                                 return;
                              } catch (Exception var6) {
                                 var10000 = var6;
                                 var10001 = false;
                                 break label67;
                              }
                           }

                           JsonUtil var20;
                           try {
                              var20 = JsonUtil.INSTANCE;
                              Intrinsics.reifiedOperationMarker(4, "R");
                           } catch (Exception var9) {
                              var10000 = var9;
                              var10001 = false;
                              break label67;
                           }

                           var18 = Object.class;

                           Object var19;
                           try {
                              var16 = (Class)var18;
                              var19 = var20.fromJson(var13, var18);
                              var14 = this.$httpCallBack;
                           } catch (Exception var8) {
                              var10000 = var8;
                              var10001 = false;
                              break label67;
                           }

                           if (var14 == null) {
                              return;
                           }

                           try {
                              var14.onSuccess(var19);
                              return;
                           } catch (Exception var7) {
                              var10000 = var7;
                              var10001 = false;
                           }
                        }

                        Exception var15 = var10000;
                        var15.getStackTrace();
                        var14 = this.$httpCallBack;
                        Intrinsics.checkNotNull(var14);
                        var14.onFail(var2.code(), var2.message());
                     } else {
                        var14 = this.$httpCallBack;
                        Intrinsics.checkNotNull(var14);
                        var14.onFail(var2.code(), var2.message());
                     }

                  }
               };
               var17.enqueue((Callback)var22);
               return;
            } catch (Exception var9) {
               label82: {
                  Exception var24 = var9;

                  try {
                     var24.getStackTrace();
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label82;
                  }

                  if (var13 == null) {
                     return;
                  }

                  try {
                     var13.onFail(-1, "request error");
                     return;
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                  }
               }
            }
         }

         Exception var14 = var10000;
         var14.getStackTrace();
      }

   }

   // $FF: synthetic method
   public final <R, T extends RequestEntity<R>> ResponseEntity<R> execute(T var1) {
      Intrinsics.checkNotNullParameter(var1, "params");
      RequestType var3;
      if (var1 instanceof PostEntity) {
         var3 = RequestManager.RequestType.POST;
      } else if (var1 instanceof GetEntity) {
         var3 = RequestManager.RequestType.GET;
      } else {
         var3 = RequestManager.RequestType.POST;
      }

      int var2 = RequestManager.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      String var24 = null;
      Class var5 = null;
      ResponseEntity var4;
      Exception var10000;
      boolean var10001;
      ResponseEntity var18;
      Request var19;
      ResponseBody var20;
      String var21;
      Exception var23;
      if (var2 != 1) {
         if (var2 != 2) {
            throw new NoWhenBranchMatchedException();
         }

         RequestServiceExec var26 = RequestServiceExec.Companion.getInstance();
         if (!var26.checkUrl(var1)) {
            var18 = new ResponseEntity();
         } else {
            var19 = var26.getBuilder((Map)RequestEntity.getHeader$default(var1, (HashMap)null, 1, (Object)null)).url(var26.appendParams(var1.getUrl(), (Map)var1.getParams())).build();
            var4 = new ResponseEntity();

            label149: {
               label132: {
                  Response var28;
                  try {
                     OkHttpClient var27 = var26.getHttpClient();
                     Intrinsics.checkNotNull(var27);
                     var28 = var27.newCall(var19).execute();
                     var4.setCode(var28.code());
                  } catch (Exception var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label132;
                  }

                  var18 = var4;

                  try {
                     if (var28.code() != 200) {
                        return var18;
                     }

                     var20 = var28.body();
                  } catch (Exception var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label132;
                  }

                  var24 = var5;
                  if (var20 != null) {
                     try {
                        var24 = var20.string();
                     } catch (Exception var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label132;
                     }
                  }

                  var18 = var4;
                  if (var24 == null) {
                     return var18;
                  }

                  JsonUtil var22;
                  try {
                     var21 = (String)var24;
                     var22 = JsonUtil.INSTANCE;
                     Intrinsics.reifiedOperationMarker(4, "R");
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label132;
                  }

                  var5 = Object.class;

                  try {
                     Class var6 = (Class)var5;
                     var4.setData(var22.fromJson(var24, var5));
                     break label149;
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                  }
               }

               var23 = var10000;
               var23.getStackTrace();
               var18 = var4;
               return var18;
            }

            var18 = var4;
         }
      } else {
         RequestServiceExec var29 = RequestServiceExec.Companion.getInstance();
         if (!var29.checkUrl(var1)) {
            var18 = new ResponseEntity();
         } else {
            Request.Builder var31 = var29.getBuilder((Map)RequestEntity.getHeader$default(var1, (HashMap)null, 1, (Object)null)).url(var1.getUrl());
            RequestBody.Companion var7 = RequestBody.Companion;
            String var25 = var1.getContent();
            var21 = var25;
            if (var25 == null) {
               var21 = "";
            }

            var19 = var31.post(var7.create(var21, RequestServiceExec.Companion.getJson())).build();
            var4 = new ResponseEntity();

            label150: {
               label134: {
                  Response var32;
                  try {
                     OkHttpClient var30 = var29.getHttpClient();
                     Intrinsics.checkNotNull(var30);
                     var32 = var30.newCall(var19).execute();
                     var4.setCode(var32.code());
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label134;
                  }

                  var18 = var4;

                  try {
                     if (var32.code() != 200) {
                        return var18;
                     }

                     var20 = var32.body();
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label134;
                  }

                  if (var20 != null) {
                     try {
                        var24 = var20.string();
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label134;
                     }
                  }

                  var18 = var4;
                  if (var24 == null) {
                     return var18;
                  }

                  JsonUtil var33;
                  try {
                     var21 = (String)var24;
                     var33 = JsonUtil.INSTANCE;
                     Intrinsics.reifiedOperationMarker(4, "R");
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label134;
                  }

                  Class var34 = Object.class;

                  try {
                     var5 = (Class)var34;
                     var4.setData(var33.fromJson(var24, var34));
                     break label150;
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                  }
               }

               var23 = var10000;
               var23.getStackTrace();
               var18 = var4;
               return var18;
            }

            var18 = var4;
         }
      }

      return var18;
   }

   // $FF: synthetic method
   public final <R, T extends RequestEntity<R>> RequestType getRequestType(T var1) {
      Intrinsics.checkNotNullParameter(var1, "params");
      RequestType var2;
      if (var1 instanceof PostEntity) {
         var2 = RequestManager.RequestType.POST;
      } else if (var1 instanceof GetEntity) {
         var2 = RequestManager.RequestType.GET;
      } else {
         var2 = RequestManager.RequestType.POST;
      }

      return var2;
   }

   public final <T extends ResponseEntity<?>> void postAsync(PostEntity<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "params");
   }

   public final <T extends ResponseEntity<?>, R> ResponseEntity<R> postExc(PostEntity<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "params");
      ResponseEntity var2 = new ResponseEntity();
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(var2));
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
               CoroutineContext var5 = (CoroutineContext)Dispatchers.getIO();
               Function2 var4 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                  int label;

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (this.label == 0) {
                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               });
               Continuation var6 = (Continuation)this;
               this.label = 1;
               if (BuildersKt.withContext(var5, var4, var6) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }), 3, (Object)null);
      return var2;
   }

   @Metadata(
      d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0013\u001a\u00020\u00142\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0016`\u0006J\"\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u0005J8\u0010\t\u001a\u00020\u00142&\u0010\u001b\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u001dR6\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"},
      d2 = {"Lcom/tpln/network/RequestManager$Companion;", "", "()V", "baseUrl", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getBaseUrl", "()Ljava/util/HashMap;", "setBaseUrl", "(Ljava/util/HashMap;)V", "http", "https", "instance", "Lcom/tpln/network/RequestManager;", "getInstance", "()Lcom/tpln/network/RequestManager;", "instance$delegate", "Lkotlin/Lazy;", "addOrUpdateMapUrls", "", "map", "Lcom/tpln/network/entity/HostEntity;", "addOrUpdateUrl", "key", "url", "suffix", "urls", "httpType", "Lcom/tpln/network/HttpType;", "network_release"},
      k = 1,
      mv = {1, 6, 0},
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
      public static void addOrUpdateUrl$default(Companion var0, String var1, String var2, String var3, int var4, Object var5) {
         if ((var4 & 4) != 0) {
            var3 = "";
         }

         var0.addOrUpdateUrl(var1, var2, var3);
      }

      // $FF: synthetic method
      public static void setBaseUrl$default(Companion var0, HashMap var1, HttpType var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = HttpType.Http;
         }

         var0.setBaseUrl(var1, var2);
      }

      public final void addOrUpdateMapUrls(HashMap<String, HostEntity> var1) {
         Intrinsics.checkNotNullParameter(var1, "map");
         HostChangeInterceptor.Companion.putUrls(var1);
      }

      public final void addOrUpdateUrl(String var1, String var2, String var3) {
         Intrinsics.checkNotNullParameter(var1, "key");
         Intrinsics.checkNotNullParameter(var3, "suffix");
         if (var2 != null && !TextUtils.isEmpty((CharSequence)var2)) {
            HashMap var4 = new HashMap();
            ((Map)var4).put(var1, new HostEntity(var2, var3));
            this.addOrUpdateMapUrls(var4);
         }

      }

      public final HashMap<String, String> getBaseUrl() {
         return RequestManager.baseUrl;
      }

      public final RequestManager getInstance() {
         return (RequestManager)RequestManager.instance$delegate.getValue();
      }

      public final void setBaseUrl(HashMap<String, String> var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         RequestManager.baseUrl = var1;
      }

      public final void setBaseUrl(HashMap<String, String> var1, HttpType var2) {
         Intrinsics.checkNotNullParameter(var2, "httpType");
         if (var1 != null) {
            Iterator var3 = ((Map)var1).entrySet().iterator();

            while(var3.hasNext()) {
               Map.Entry var7 = (Map.Entry)var3.next();
               String var6;
               String var8;
               StringBuilder var9;
               if (var2 == HttpType.Http) {
                  if (!TextUtils.isEmpty((CharSequence)var7.getValue())) {
                     if (StringsKt.startsWith$default((String)var7.getValue(), "http://", false, 2, (Object)null)) {
                        ((Map)RequestManager.Companion.getBaseUrl()).put(var7.getKey(), var7.getValue());
                     } else {
                        Map var5 = (Map)RequestManager.Companion.getBaseUrl();
                        Object var4 = var7.getKey();
                        var6 = (String)var7.getValue();
                        if (StringsKt.startsWith$default(var6, "https://", false, 2, (Object)null)) {
                           var8 = StringsKt.replace$default(var6, "https://", "http://", false, 4, (Object)null);
                        } else {
                           var9 = new StringBuilder();
                           var9.append("http://");
                           var9.append(var6);
                           var8 = var9.toString();
                        }

                        var5.put(var4, var8);
                     }
                  }
               } else if (!TextUtils.isEmpty((CharSequence)var7.getValue())) {
                  if (StringsKt.startsWith$default((String)var7.getValue(), "https://", false, 2, (Object)null)) {
                     ((Map)RequestManager.Companion.getBaseUrl()).put(var7.getKey(), var7.getValue());
                  } else {
                     Map var10 = (Map)RequestManager.Companion.getBaseUrl();
                     Object var11 = var7.getKey();
                     var6 = (String)var7.getValue();
                     if (StringsKt.startsWith$default(var6, "http://", false, 2, (Object)null)) {
                        var8 = StringsKt.replace$default(var6, "http://", "https://", false, 4, (Object)null);
                     } else {
                        var9 = new StringBuilder();
                        var9.append("https://");
                        var9.append(var6);
                        var8 = var9.toString();
                     }

                     var10.put(var11, var8);
                  }
               }
            }
         }

      }
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"},
      d2 = {"Lcom/tpln/network/RequestManager$RequestType;", "", "(Ljava/lang/String;I)V", "POST", "GET", "network_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static enum RequestType {
      private static final RequestType[] $VALUES = $values();
      GET,
      POST;

      // $FF: synthetic method
      private static final RequestType[] $values() {
         return new RequestType[]{POST, GET};
      }
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 176
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[RequestManager.RequestType.values().length];
         var0[RequestManager.RequestType.POST.ordinal()] = 1;
         var0[RequestManager.RequestType.GET.ordinal()] = 2;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
