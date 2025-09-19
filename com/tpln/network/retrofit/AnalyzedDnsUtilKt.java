package com.tpln.network.retrofit;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tpln.core.storage.TPS;
import com.tpln.core.utils.L;
import com.tpln.core.utils.gson.JsonUtil;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jsoup.Jsoup;

@Metadata(
   d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0011\u0010\u0004\u001a\u00020\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u001a\b\u0010\u0007\u001a\u00020\u0001H\u0002\u001a\u0006\u0010\b\u001a\u00020\t\u001a\b\u0010\n\u001a\u00020\u0005H\u0002\u001a\b\u0010\u000b\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0001H\u0002\u001a\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"},
   d2 = {"NetworkDNSKey", "", "mListener", "Lcom/tpln/network/retrofit/OnNetListener;", "analyzeDNS", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gQuery", "getDNSInfo", "Lcom/tpln/network/retrofit/NetworkDNS;", "getDataByJsoup", "guid", "setDNSInfo", "data", "setNetListener", "listener", "network_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class AnalyzedDnsUtilKt {
   private static final String NetworkDNSKey = "NetworkDNSKey";
   private static OnNetListener mListener;

   public static final Object analyzeDNS(Continuation<? super Unit> var0) {
      Object var9;
      label62: {
         if (var0 instanceof <undefinedtype>) {
            <undefinedtype> var2 = (<undefinedtype>)var0;
            if ((var2.label & Integer.MIN_VALUE) != 0) {
               var2.label += Integer.MIN_VALUE;
               var9 = var2;
               break label62;
            }
         }

         var9 = new ContinuationImpl(var0) {
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return AnalyzedDnsUtilKt.analyzeDNS((Continuation)this);
            }
         };
      }

      Exception var10000;
      label65: {
         Object var10 = ((<undefinedtype>)var9).result;
         Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var1 = ((<undefinedtype>)var9).label;
         boolean var10001;
         if (var1 != 0) {
            if (var1 != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               ResultKt.throwOnFailure(var10);
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label65;
            }

            var9 = var10;
         } else {
            ResultKt.throwOnFailure(var10);

            try {
               StringBuilder var12 = new StringBuilder();
               var12.append("https://");
               var12.append(guid());
               var12.append(".dns-detect.alicdn.com/api/detect/DescribeDNSLookup?cb=jQuery");
               var12.append(gQuery());
               String var4 = var12.toString();
               AnalyzeDNSService var14 = (AnalyzeDNSService)RetrofitToolFactory.Companion.getInstance$default(RetrofitToolFactory.Companion, (HashMap)null, 1, (Object)null).getService(AnalyzeDNSService.class);
               ((<undefinedtype>)var9).label = 1;
               var10 = var14.getDNS(var4, (Continuation)var9);
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label65;
            }

            var9 = var10;
            if (var10 == var3) {
               return var3;
            }
         }

         try {
            NetworkDNSModel var15 = (NetworkDNSModel)var9;
            StringBuilder var11 = new StringBuilder();
            var11.append("当前返回值  ");
            var11.append(var15);
            L.e(var11.toString());
            if (var15.getRetCode() == 200) {
               setDNSInfo(JsonUtil.INSTANCE.toJson(var15.getContent()));
               return Unit.INSTANCE;
            }
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label65;
         }

         try {
            L.e("获取当前设备dns相关信息失败");
            return Unit.INSTANCE;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      Exception var13 = var10000;
      var13.printStackTrace();
      return Unit.INSTANCE;
   }

   private static final String gQuery() {
      StringBuilder var0 = new StringBuilder();
      var0.append("11010453900773320423_");
      var0.append(System.currentTimeMillis());
      var0.append("&_=");
      var0.append(System.currentTimeMillis());
      return var0.toString();
   }

   public static final NetworkDNS getDNSInfo() {
      JsonUtil var1 = JsonUtil.INSTANCE;
      String var0 = (String)TPS.INSTANCE.get("NetworkDNSKey", "");
      Gson var3 = var1.getMMapGson();
      Object var2;
      if (var3 != null) {
         var2 = var3.fromJson(var0, (new TypeToken<NetworkDNS>() {
         }).getType());
      } else {
         var2 = null;
      }

      NetworkDNS var5 = (NetworkDNS)var2;
      NetworkDNS var4 = var5;
      if (var5 == null) {
         var4 = new NetworkDNS("", "", "", "", "数据异常请重新获取dns数据", "");
      }

      return var4;
   }

   private static final void getDataByJsoup() {
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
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
               Ref.ObjectRef var4 = new Ref.ObjectRef();

               try {
                  var4.element = Jsoup.connect(Jsoup.connect("https://xx.nstool.netease.com").timeout(5000).get().select("iframe").attr("src")).timeout(5000).get().body().text();
               } catch (Exception var6) {
                  var6.printStackTrace();
               }

               CoroutineContext var7 = (CoroutineContext)Dispatchers.getMain();
               Function2 var5 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var4, (Continuation)null) {
                  final Ref.ObjectRef<String> $dns;
                  private Object L$0;
                  int label;

                  {
                     this.$dns = var1;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     Function2 var3 = new <anonymous constructor>(this.$dns, var2);
                     var3.L$0 = var1;
                     return (Continuation)var3;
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
                        CoroutineScope var7 = (CoroutineScope)this.L$0;
                        String var8 = (String)this.$dns.element;
                        Unit var10;
                        if (var8 != null) {
                           Object var2 = null;

                           label36: {
                              label45: {
                                 boolean var10001;
                                 String[] var3;
                                 OnNetListener var4;
                                 try {
                                    Object[] var9 = ((Collection)StringsKt.split$default((CharSequence)var8, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
                                    Intrinsics.checkNotNull(var9, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                                    var3 = (String[])var9;
                                    var4 = AnalyzedDnsUtilKt.mListener;
                                 } catch (Exception var6) {
                                    var10001 = false;
                                    break label45;
                                 }

                                 var10 = (Unit)var2;
                                 if (var4 == null) {
                                    break label36;
                                 }

                                 try {
                                    var4.onResult(var3[2], var3[5], var3[6]);
                                    var10 = Unit.INSTANCE;
                                    break label36;
                                 } catch (Exception var5) {
                                    var10001 = false;
                                 }
                              }

                              OnNetListener var11 = AnalyzedDnsUtilKt.mListener;
                              var10 = (Unit)var2;
                              if (var11 != null) {
                                 var11.onResult("ip解析失败", "dns解析失败", "运营商解析失败");
                                 var10 = Unit.INSTANCE;
                              }
                           }

                           if (var10 != null) {
                              return Unit.INSTANCE;
                           }
                        }

                        OnNetListener var12 = AnalyzedDnsUtilKt.mListener;
                        if (var12 != null) {
                           var12.onResult("ip解析失败,网址返回空", "dns解析失败,网址返回空", "运营商解析失败,网址返回空");
                           var10 = Unit.INSTANCE;
                        }

                        return Unit.INSTANCE;
                     }
                  }
               });
               Continuation var8 = (Continuation)this;
               this.label = 1;
               if (BuildersKt.withContext(var7, var5, var8) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   private static final String guid() {
      CharSequence var0 = (CharSequence)"xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx";
      return (new Regex("[xy]")).replace(var0, (Function1)null.INSTANCE);
   }

   private static final void setDNSInfo(String var0) {
      TPS.INSTANCE.set("NetworkDNSKey", var0);
   }

   public static final void setNetListener(OnNetListener var0) {
      Intrinsics.checkNotNullParameter(var0, "listener");
      mListener = var0;
      getDataByJsoup();
   }
}
