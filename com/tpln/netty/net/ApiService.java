package com.tpln.netty.net;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.netty.TpNettyConstants;
import com.tpln.netty.util.NetUti;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0004J0\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00042 \u0010\u0010\u001a\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000f0\u0011J2\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00042\"\u0010\u0010\u001a\u001e\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u0006\u0010\u0016\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0017"},
   d2 = {"Lcom/tpln/netty/net/ApiService;", "", "()V", "mBaseUrl", "", "mOkHttpClient", "Lokhttp3/OkHttpClient;", "getMOkHttpClient", "()Lokhttp3/OkHttpClient;", "mOkHttpClient$delegate", "Lkotlin/Lazy;", "getHost", "Lkotlin/Pair;", "cluster", "requireHost", "", "callBack", "Lkotlin/Function1;", "requireRegistrationCode", "saveHost", "hosts", "Lcom/tpln/netty/net/RespGetNettyHost;", "setNetType", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ApiService {
   private String mBaseUrl = "";
   private final Lazy mOkHttpClient$delegate;

   public ApiService() {
      this.mOkHttpClient$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   private final OkHttpClient getMOkHttpClient() {
      return (OkHttpClient)this.mOkHttpClient$delegate.getValue();
   }

   private final void saveHost(RespGetNettyHost var1, String var2) {
      JSONArray var3 = new JSONArray();
      List var7 = var1.getData();
      if (var7 != null) {
         Iterator var8 = ((Iterable)var7).iterator();

         while(var8.hasNext()) {
            Host var4 = (Host)var8.next();
            JSONObject var5 = new JSONObject();
            var5.put("host", var4.getDomain());
            var5.put("port", var4.getPort());
            var3.put(var5);
            NetUti var6 = NetUti.INSTANCE;
            StringBuilder var12 = new StringBuilder();
            var12.append("host:");
            var12.append(var4.getDomain());
            var12.append(" port:");
            var12.append(var4.getPort());
            var6.nettLog(var12.toString());
         }
      }

      TPS var9 = TPS.INSTANCE;
      StringBuilder var11 = new StringBuilder();
      var11.append("netty_host_");
      var11.append(var2);
      var2 = var11.toString();
      String var10 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var10, "hostsArr.toString()");
      var9.set(var2, var10);
   }

   public final Pair<String, String> getHost(String var1) {
      Intrinsics.checkNotNullParameter(var1, "cluster");
      TPS var4 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("netty_host_");
      var3.append(var1);
      var1 = (String)var4.get(var3.toString(), "");
      boolean var2;
      if (((CharSequence)var1).length() == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         return null;
      } else {
         JSONArray var5 = new JSONArray(var1);
         if (var5.length() == 0) {
            return null;
         } else {
            Object var6 = var5.get(0);
            Objects.requireNonNull(var6, "null cannot be cast to non-null type org.json.JSONObject");
            JSONObject var7 = (JSONObject)var6;
            return new Pair(var7.getString("host"), var7.getString("port"));
         }
      }
   }

   public final void requireHost(String var1, Function1<? super Pair<String, String>, Unit> var2) {
      Intrinsics.checkNotNullParameter(var1, "cluster");
      Intrinsics.checkNotNullParameter(var2, "callBack");
      boolean var3;
      if (((CharSequence)this.mBaseUrl).length() == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3) {
         JSONObject var5 = new JSONObject();
         var5.put("cluster", var1);
         RequestBody.Companion var4 = RequestBody.Companion;
         String var9 = var5.toString();
         Intrinsics.checkNotNullExpressionValue(var9, "jsonObj.toString()");
         RequestBody var10 = var4.create(var9, MediaType.Companion.parse("application/json; charset=utf-8"));
         Request.Builder var6 = new Request.Builder();
         StringBuilder var7 = new StringBuilder();
         var7.append(this.mBaseUrl);
         var7.append("api/nameserver/client/list/v2");
         Request var8 = var6.url(var7.toString()).addHeader("Authorization", TpNettyConstants.INSTANCE.getAuthorization()).post(var10).build();
         this.getMOkHttpClient().newCall(var8).enqueue((Callback)(new Callback(this, var1, var2) {
            final Function1<Pair<String, String>, Unit> $callBack;
            final String $cluster;
            final ApiService this$0;

            {
               this.this$0 = var1;
               this.$cluster = var2;
               this.$callBack = var3;
            }

            public void onFailure(Call var1, IOException var2) {
               Intrinsics.checkNotNullParameter(var1, "call");
               Intrinsics.checkNotNullParameter(var2, "e");
               NetUti var4 = NetUti.INSTANCE;
               StringBuilder var3 = new StringBuilder();
               var3.append("调用获取host接口失败，\t");
               var3.append(var2.getMessage());
               var4.nettLog(var3.toString());
               this.this$0.requireRegistrationCode(this.$cluster, this.$callBack);
            }

            public void onResponse(Call var1, Response var2) {
               Intrinsics.checkNotNullParameter(var1, "call");
               Intrinsics.checkNotNullParameter(var2, "response");
               NetUti.INSTANCE.nettLog("调用获取host接口成功");
               ResponseBody var5 = var2.body();
               String var6;
               if (var5 != null) {
                  var6 = var5.string();
               } else {
                  var6 = null;
               }

               try {
                  TypeToken var7 = new TypeToken<RespGetNettyHost>() {
                  };
                  Type var8 = var7.getType();
                  Gson var3 = new Gson();
                  Object var9 = var3.fromJson(var6, var8);
                  Intrinsics.checkNotNullExpressionValue(var9, "Gson().fromJson(resp, type)");
                  RespGetNettyHost var10 = (RespGetNettyHost)var9;
                  this.this$0.saveHost(var10, this.$cluster);
                  this.this$0.requireRegistrationCode(this.$cluster, this.$callBack);
               } catch (Exception var4) {
                  var4.printStackTrace();
               }

            }
         }));
      } else {
         throw new Exception("请先调用TpNetty.init()设置网络环境");
      }
   }

   public final void requireRegistrationCode(String var1, Function1<? super Pair<String, String>, Unit> var2) {
      Intrinsics.checkNotNullParameter(var1, "cluster");
      int var3 = ((CharSequence)this.mBaseUrl).length();
      boolean var4 = true;
      boolean var10;
      if (var3 == 0) {
         var10 = true;
      } else {
         var10 = false;
      }

      if (!var10) {
         JSONObject var7 = new JSONObject();
         Long var8 = StringsKt.toLongOrNull(TPSKV.INSTANCE.getImei());
         long var5;
         if (var8 != null) {
            var5 = var8;
         } else {
            var5 = -1L;
         }

         var7.put("deviceId", var5);
         if (((CharSequence)TPSKV.INSTANCE.getStudentId()).length() == 0) {
            var10 = var4;
         } else {
            var10 = false;
         }

         if (var10) {
            NetUti.INSTANCE.nettLog("没有获取到学生id，中止连接");
         } else {
            var7.put("userId", TPSKV.INSTANCE.getStudentId());
            RequestBody.Companion var14 = RequestBody.Companion;
            String var11 = var7.toString();
            Intrinsics.checkNotNullExpressionValue(var11, "jsonObj.toString()");
            RequestBody var15 = var14.create(var11, MediaType.Companion.parse("application/json; charset=utf-8"));
            Request.Builder var12 = new Request.Builder();
            StringBuilder var9 = new StringBuilder();
            var9.append(this.mBaseUrl);
            var9.append("api/nameserver/client/registration-code");
            Request var13 = var12.url(var9.toString()).addHeader("Authorization", TpNettyConstants.INSTANCE.getAuthorization()).post(var15).build();
            this.getMOkHttpClient().newCall(var13).enqueue((Callback)(new Callback(var2, this, var1) {
               final Function1<Pair<String, String>, Unit> $callBack;
               final String $cluster;
               final ApiService this$0;

               {
                  this.$callBack = var1;
                  this.this$0 = var2;
                  this.$cluster = var3;
               }

               public void onFailure(Call var1, IOException var2) {
                  Intrinsics.checkNotNullParameter(var1, "call");
                  Intrinsics.checkNotNullParameter(var2, "e");
                  NetUti var4 = NetUti.INSTANCE;
                  StringBuilder var3 = new StringBuilder();
                  var3.append("调用RegistrationCode接口失败，中止连接\t");
                  var3.append(var2.getMessage());
                  var4.nettLog(var3.toString());
               }

               public void onResponse(Call var1, Response var2) {
                  Intrinsics.checkNotNullParameter(var1, "call");
                  Intrinsics.checkNotNullParameter(var2, "response");
                  ResponseBody var8 = var2.body();
                  String var9;
                  if (var8 != null) {
                     var9 = var8.string();
                  } else {
                     var9 = null;
                  }

                  NetUti var3 = NetUti.INSTANCE;
                  StringBuilder var10 = new StringBuilder();
                  var10.append("调用RegistrationCode接口成功 - ");
                  var10.append(var9);
                  var3.nettLog(var10.toString());
                  if (var9 != null) {
                     Function1 var4 = this.$callBack;
                     ApiService var11 = this.this$0;
                     String var14 = this.$cluster;

                     NetUti var12;
                     Exception var10000;
                     label39: {
                        boolean var10001;
                        try {
                           JSONObject var5 = new JSONObject(var9);
                           if (!var5.has("data")) {
                              return;
                           }

                           TpNettyConstants.INSTANCE.setRegistrationCode(var5.getString("data"));
                           var12 = NetUti.INSTANCE;
                           StringBuilder var16 = new StringBuilder();
                           var16.append("获取RegistrationCode成功 - ");
                           var16.append(TpNettyConstants.INSTANCE.getRegistrationCode());
                           var12.nettLog(var16.toString());
                        } catch (Exception var7) {
                           var10000 = var7;
                           var10001 = false;
                           break label39;
                        }

                        if (var4 == null) {
                           return;
                        }

                        try {
                           var4.invoke(var11.getHost(var14));
                           return;
                        } catch (Exception var6) {
                           var10000 = var6;
                           var10001 = false;
                        }
                     }

                     Exception var13 = var10000;
                     var12 = NetUti.INSTANCE;
                     StringBuilder var15 = new StringBuilder();
                     var15.append("解析RegistrationCode，中止连接\t");
                     var15.append(var13.getMessage());
                     var12.nettLog(var15.toString());
                     var13.printStackTrace();
                  }

               }
            }));
         }
      } else {
         throw new Exception("请先调用TpNetty.init()设置网络环境");
      }
   }

   public final void setNetType() {
      String var1;
      label32: {
         var1 = AppManagerKt.getNetworkEnv();
         switch (var1) {
            case "tclsea":
               var1 = TpNettyConstants.INSTANCE.getBaseUrlSeaOnline();
               break label32;
            case "qa":
               var1 = TpNettyConstants.INSTANCE.getBaseUrlQa();
               break label32;
            case "dev":
               var1 = TpNettyConstants.INSTANCE.getBaseUrlDev();
               break label32;
            case "release":
               var1 = TpNettyConstants.INSTANCE.getBaseUrlOnline();
               break label32;
            case "tclseaqa":
               var1 = TpNettyConstants.INSTANCE.getBaseUrlSeaQa();
               break label32;
         }

         var1 = TpNettyConstants.INSTANCE.getBaseUrlOnline();
      }

      this.mBaseUrl = var1;
   }
}
