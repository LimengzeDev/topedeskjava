package com.tpln.network;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.network.entity.RequestEntity;
import com.tpln.network.entity.ResponseEntity;
import com.tpln.network.entity.UploadEntity;
import com.tpln.network.interfaces.RequestCallBack;
import com.tpln.network.retrofit.ErrorInterceptor;
import com.tpln.network.retrofit.HostChangeInterceptor;
import com.tpln.network.retrofit.RequestEventListener;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dns;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import okhttp3.logging.HttpLoggingInterceptor.Level;
import org.apache.http.conn.ssl.AllowAllHostnameVerifier;

@Metadata(
   d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 62\u00020\u0001:\u00016B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\rJ!\u0010\u000e\u001a\u00020\u0006\"\f\b\u0000\u0010\u000f*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0011\u001a\u0002H\u000f¢\u0006\u0002\u0010\u0012J \u0010\u0013\u001a\u00020\u00142\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0016H\u0007J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J)\u0010\u001b\u001a\u00020\u001c\"\u0006\b\u0000\u0010\u000f\u0018\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u0002H\u000f\u0018\u00010 H\u0086\bJ)\u0010!\u001a\u00020\u001c\"\u0006\b\u0000\u0010\u000f\u0018\u00012\u0006\u0010\"\u001a\u00020#2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u0002H\u000f\u0018\u00010 H\u0086\bJ1\u0010$\u001a\b\u0012\u0004\u0012\u0002H&0%\"\u0006\b\u0000\u0010&\u0018\u0001\"\u0010\b\u0001\u0010\u000f\u0018\u0001*\b\u0012\u0004\u0012\u0002H&0\u00102\u0006\u0010\u001d\u001a\u00020\u001eH\u0086\bJ\u001c\u0010'\u001a\u00020(2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\rJ0\u0010)\u001a\u00020\u001c\"\u0006\b\u0000\u0010&\u0018\u0001\"\u0010\b\u0001\u0010\u000f\u0018\u0001*\b\u0012\u0004\u0012\u0002H&0\u00102\u0006\u0010\u0011\u001a\u0002H\u000fH\u0086\b¢\u0006\u0002\u0010*J6\u0010+\u001a\b\u0012\u0004\u0012\u0002H&0%\"\u0006\b\u0000\u0010&\u0018\u0001\"\u0010\b\u0001\u0010\u000f\u0018\u0001*\b\u0012\u0004\u0012\u0002H&0\u00102\u0006\u0010\u0011\u001a\u0002H\u000fH\u0086\b¢\u0006\u0002\u0010,J\b\u0010-\u001a\u0004\u0018\u00010\u0014J\u001c\u0010.\u001a\u00020/2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\rJ\u0011\u00100\u001a\u00020\u0006\"\u0006\b\u0000\u0010\u000f\u0018\u0001H\u0086\bJ0\u00101\u001a\u00020\u001c\"\u0006\b\u0000\u0010&\u0018\u0001\"\u0010\b\u0001\u0010\u000f\u0018\u0001*\b\u0012\u0004\u0012\u0002H&0\u00102\u0006\u0010\u0011\u001a\u0002H\u000fH\u0086\b¢\u0006\u0002\u0010*J6\u00102\u001a\b\u0012\u0004\u0012\u0002H\u000f0%\"\u0006\b\u0000\u0010&\u0018\u0001\"\u0010\b\u0001\u0010\u000f\u0018\u0001*\b\u0012\u0004\u0012\u0002H&0\u00102\u0006\u0010\u0011\u001a\u0002H\u000fH\u0086\b¢\u0006\u0002\u0010,J0\u00103\u001a\u00020\u001c\"\u0006\b\u0000\u0010&\u0018\u0001\"\u0010\b\u0001\u0010\u000f\u0018\u0001*\b\u0012\u0004\u0012\u0002H&0\u00102\u0006\u0010\u0011\u001a\u0002H\u000fH\u0086\b¢\u0006\u0002\u0010*J6\u00104\u001a\b\u0012\u0004\u0012\u0002H&0%\"\u0006\b\u0000\u0010&\u0018\u0001\"\u0010\b\u0001\u0010\u000f\u0018\u0001*\b\u0012\u0004\u0012\u0002H&0\u00102\u0006\u0010\u0011\u001a\u0002H\u000fH\u0086\b¢\u0006\u0002\u0010,J&\u00105\u001a\u00020\u001c\"\u000e\b\u0000\u0010\u000f\u0018\u0001*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0011\u001a\u0002H\u000fH\u0086\b¢\u0006\u0002\u0010*R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u00067"},
   d2 = {"Lcom/tpln/network/RequestServiceExec;", "", "()V", "connectTimeout", "", "logEnable", "", "readTimeout", "writeTimeout", "appendParams", "", "url", "params", "", "checkUrl", "T", "Lcom/tpln/network/entity/RequestEntity;", "requestEntity", "(Lcom/tpln/network/entity/RequestEntity;)Z", "createHttpClient", "Lokhttp3/OkHttpClient;", "headers", "Ljava/util/HashMap;", "createTrustAllSSLFactory", "Ljavax/net/ssl/SSLSocketFactory;", "trustAllManager", "Lcom/tpln/network/TrustAllManager;", "enqueue", "", "request", "Lokhttp3/Request;", "httpCallBack", "Lcom/tpln/network/interfaces/RequestCallBack;", "error", "response", "Lokhttp3/Response;", "execute", "Lcom/tpln/network/entity/ResponseEntity;", "R", "getBuilder", "Lokhttp3/Request$Builder;", "getEnqueue", "(Lcom/tpln/network/entity/RequestEntity;)V", "getExec", "(Lcom/tpln/network/entity/RequestEntity;)Lcom/tpln/network/entity/ResponseEntity;", "getHttpClient", "getPostForm", "Lokhttp3/FormBody;", "isSame", "postFormEnqueue", "postFormExec", "postJsonEnqueue", "postJsonExec", "uploadFile", "Companion", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class RequestServiceExec {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final int errorCode = -1;
   private static final Lazy<RequestServiceExec> instance$delegate;
   private static final MediaType json;
   private static OkHttpClient mOkHttpClient;
   private final long connectTimeout = 15L;
   private final boolean logEnable;
   private final long readTimeout = 20L;
   private final long writeTimeout = 20L;

   static {
      json = MediaType.Companion.parse("application/json; charset=utf-8");
      instance$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0)null.INSTANCE);
   }

   public RequestServiceExec() {
      int var1 = AppManagerKt.getMetaDataByInt("LOG_ENABLE");
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      this.logEnable = var2;
   }

   // $FF: synthetic method
   public static OkHttpClient createHttpClient$default(RequestServiceExec var0, HashMap var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      return var0.createHttpClient(var1);
   }

   private final SSLSocketFactory createTrustAllSSLFactory(TrustAllManager var1) {
      Object var3 = null;

      Exception var10000;
      SSLSocketFactory var2;
      label28: {
         boolean var10001;
         SSLContext var4;
         try {
            var4 = SSLContext.getInstance("SSL");
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label28;
         }

         var2 = (SSLSocketFactory)var3;
         if (var4 == null) {
            return var2;
         }

         try {
            TrustManager var9 = (TrustManager)var1;
            SecureRandom var8 = new SecureRandom();
            var4.init((KeyManager[])null, new TrustManager[]{var9}, var8);
            var2 = var4.getSocketFactory();
            return var2;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      Exception var7 = var10000;
      var7.printStackTrace();
      var2 = (SSLSocketFactory)var3;
      return var2;
   }

   public final String appendParams(String var1, Map<String, ? extends Object> var2) {
      Intrinsics.checkNotNullParameter(var1, "url");
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append("?");
      if (var2 != null && var2.isEmpty() ^ true) {
         label41: {
            Set var9 = var2.entrySet();

            UnsupportedEncodingException var10000;
            label35: {
               Iterator var10;
               boolean var10001;
               try {
                  var10 = var9.iterator();
               } catch (UnsupportedEncodingException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label35;
               }

               while(true) {
                  String var4;
                  Object var5;
                  try {
                     if (!var10.hasNext()) {
                        break label41;
                     }

                     var4 = (String)((Map.Entry)var10.next()).getKey();
                     var5 = var2.get(var4);
                  } catch (UnsupportedEncodingException var7) {
                     var10000 = var7;
                     var10001 = false;
                     break;
                  }

                  if (var5 != null) {
                     try {
                        var3.append(var4);
                        var3.append("=");
                        var3.append(URLEncoder.encode(var5.toString(), "utf-8"));
                        var3.append("&");
                     } catch (UnsupportedEncodingException var6) {
                        var10000 = var6;
                        var10001 = false;
                        break;
                     }
                  }
               }
            }

            UnsupportedEncodingException var11 = var10000;
            var11.printStackTrace();
         }
      }

      StringBuilder var12 = var3.deleteCharAt(var3.length() - 1);
      Intrinsics.checkNotNullExpressionValue(var12, "sb.deleteCharAt(sb.length - 1)");
      var1 = var12.toString();
      Intrinsics.checkNotNullExpressionValue(var1, "sb.toString()");
      return var1;
   }

   public final <T extends RequestEntity<?>> boolean checkUrl(T var1) {
      Intrinsics.checkNotNullParameter(var1, "requestEntity");
      return TextUtils.isEmpty((CharSequence)var1.getUrl()) ^ true;
   }

   public final OkHttpClient createHttpClient(HashMap<String, String> var1) {
      OkHttpClient.Builder var3 = new OkHttpClient.Builder();
      Application var5 = AppManagerKt.getApplication();
      if (var5 != null) {
         OkHttpDns.Companion var4 = OkHttpDns.Companion;
         Context var11 = var5.getApplicationContext();
         Intrinsics.checkNotNullExpressionValue(var11, "this.applicationContext");
         var3.dns((Dns)var4.getInstance(var11));
      }

      TrustAllManager var9 = new TrustAllManager();
      OkHttpClient.Builder var12 = var3.hostnameVerifier((HostnameVerifier)(new AllowAllHostnameVerifier()));
      SSLSocketFactory var7 = this.createTrustAllSSLFactory(var9);
      Intrinsics.checkNotNull(var7);
      OkHttpClient.Builder var10 = var12.sslSocketFactory(var7, (X509TrustManager)var9).connectTimeout(this.connectTimeout, TimeUnit.SECONDS).readTimeout(this.readTimeout, TimeUnit.SECONDS).writeTimeout(this.writeTimeout, TimeUnit.SECONDS).addInterceptor((Interceptor)(new HostChangeInterceptor(var1)));
      HttpLoggingInterceptor var8 = new HttpLoggingInterceptor((HttpLoggingInterceptor.Logger)null, 1, (DefaultConstructorMarker)null);
      boolean var2 = this.logEnable;
      HttpLoggingInterceptor.Level var6;
      if (var2) {
         var6 = Level.BODY;
      } else {
         if (var2) {
            throw new NoWhenBranchMatchedException();
         }

         var6 = Level.BASIC;
      }

      var8.level(var6);
      return var10.addInterceptor((Interceptor)var8).addInterceptor((Interceptor)(new ErrorInterceptor())).eventListenerFactory(RequestEventListener.Companion.getFACTORY()).retryOnConnectionFailure(true).build();
   }

   // $FF: synthetic method
   public final <T> void enqueue(Request var1, RequestCallBack<T> var2) {
      Intrinsics.checkNotNullParameter(var1, "request");

      try {
         OkHttpClient var3 = this.getHttpClient();
         Intrinsics.checkNotNull(var3);
         Call var6 = var3.newCall(var1);
         Intrinsics.needClassReification();
         Callback var5 = new Callback(var2, this) {
            final RequestCallBack<T> $httpCallBack;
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
                     boolean var10001;
                     CharSequence var19;
                     try {
                        Intrinsics.reifiedOperationMarker(4, "T");
                        String var3 = Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
                        StringBuilder var4 = new StringBuilder();
                        var4.append("onResponse ");
                        var4.append(var3);
                        L.d(var4.toString());
                        Intrinsics.reifiedOperationMarker(4, "T");
                        var19 = (CharSequence)Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label67;
                     }

                     Class var5 = String.class;

                     label68: {
                        RequestCallBack var17;
                        try {
                           Class var16 = (Class)var5;
                           if (!TextUtils.equals(var19, (CharSequence)var5.getSimpleName())) {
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
                           Intrinsics.reifiedOperationMarker(1, "T");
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
                        Intrinsics.reifiedOperationMarker(4, "T");
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label67;
                     }

                     Class var21 = Object.class;

                     Object var20;
                     try {
                        var5 = (Class)var21;
                        var20 = var18.fromJson(var13, var21);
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
         var6.enqueue((Callback)var5);
      } catch (Exception var4) {
         var4.getStackTrace();
         if (var2 != null) {
            var2.onFail(-1, "request error");
         }
      }

   }

   // $FF: synthetic method
   public final <T> void error(Response var1, RequestCallBack<T> var2) {
      Intrinsics.checkNotNullParameter(var1, "response");
      Intrinsics.checkNotNull(var2);
      var2.onFail(var1.code(), var1.message());
   }

   // $FF: synthetic method
   public final <R, T extends RequestEntity<R>> ResponseEntity<R> execute(Request var1) {
      Intrinsics.checkNotNullParameter(var1, "request");
      ResponseEntity var2 = new ResponseEntity();

      Exception var10000;
      label49: {
         ResponseBody var11;
         boolean var10001;
         try {
            OkHttpClient var3 = this.getHttpClient();
            Intrinsics.checkNotNull(var3);
            Response var10 = var3.newCall(var1).execute();
            var2.setCode(var10.code());
            if (var10.code() != 200) {
               return var2;
            }

            var11 = var10.body();
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label49;
         }

         String var12;
         if (var11 != null) {
            try {
               var12 = var11.string();
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label49;
            }
         } else {
            var12 = null;
         }

         if (var12 == null) {
            return var2;
         }

         JsonUtil var15;
         try {
            String var14 = (String)var12;
            var15 = JsonUtil.INSTANCE;
            Intrinsics.reifiedOperationMarker(4, "R");
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label49;
         }

         Class var4 = Object.class;

         try {
            Class var5 = (Class)var4;
            var2.setData(var15.fromJson(var12, var4));
            return var2;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      Exception var13 = var10000;
      var13.getStackTrace();
      return var2;
   }

   public final Request.Builder getBuilder(Map<String, String> var1) {
      Request.Builder var2 = new Request.Builder();
      if (var1 != null && var1.isEmpty() ^ true) {
         var2.headers(Headers.Companion.of(var1));
      }

      return var2;
   }

   // $FF: synthetic method
   public final <R, T extends RequestEntity<R>> void getEnqueue(T var1) {
      Intrinsics.checkNotNullParameter(var1, "requestEntity");

      Exception var10000;
      label52: {
         boolean var10001;
         try {
            if (!this.checkUrl(var1)) {
               return;
            }
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label52;
         }

         Request var2;
         RequestCallBack var9;
         try {
            var2 = this.getBuilder((Map)RequestEntity.getHeader$default(var1, (HashMap)null, 1, (Object)null)).url(this.appendParams(var1.getUrl(), (Map)var1.getParams())).build();
            var9 = var1.getCallBack();
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label52;
         }

         try {
            OkHttpClient var3 = this.getHttpClient();
            Intrinsics.checkNotNull(var3);
            Call var13 = var3.newCall(var2);
            Intrinsics.needClassReification();
            Callback var12 = new Callback(var9, this) {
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
                        boolean var10001;
                        CharSequence var19;
                        try {
                           Intrinsics.reifiedOperationMarker(4, "R");
                           String var3 = Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
                           StringBuilder var4 = new StringBuilder();
                           var4.append("onResponse ");
                           var4.append(var3);
                           L.d(var4.toString());
                           Intrinsics.reifiedOperationMarker(4, "R");
                           var19 = (CharSequence)Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
                        } catch (Exception var11) {
                           var10000 = var11;
                           var10001 = false;
                           break label67;
                        }

                        Class var16 = String.class;

                        Class var5;
                        label68: {
                           RequestCallBack var17;
                           try {
                              var5 = (Class)var16;
                              if (!TextUtils.equals(var19, (CharSequence)var16.getSimpleName())) {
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

                        Class var21 = Object.class;

                        Object var20;
                        try {
                           var5 = (Class)var21;
                           var20 = var18.fromJson(var13, var21);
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
            var13.enqueue((Callback)var12);
            return;
         } catch (Exception var6) {
            label53: {
               Exception var11 = var6;

               try {
                  var11.getStackTrace();
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label53;
               }

               if (var9 == null) {
                  return;
               }

               try {
                  var9.onFail(-1, "request error");
                  return;
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            }
         }
      }

      Exception var10 = var10000;
      var10.getStackTrace();
   }

   // $FF: synthetic method
   public final <R, T extends RequestEntity<R>> ResponseEntity<R> getExec(T var1) {
      Intrinsics.checkNotNullParameter(var1, "requestEntity");
      if (!this.checkUrl(var1)) {
         return new ResponseEntity();
      } else {
         String var2 = null;
         Request var10 = this.getBuilder((Map)RequestEntity.getHeader$default(var1, (HashMap)null, 1, (Object)null)).url(this.appendParams(var1.getUrl(), (Map)var1.getParams())).build();
         ResponseEntity var3 = new ResponseEntity();

         Exception var10000;
         label51: {
            ResponseBody var15;
            boolean var10001;
            try {
               OkHttpClient var4 = this.getHttpClient();
               Intrinsics.checkNotNull(var4);
               Response var11 = var4.newCall(var10).execute();
               var3.setCode(var11.code());
               if (var11.code() != 200) {
                  return var3;
               }

               var15 = var11.body();
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label51;
            }

            String var12 = var2;
            if (var15 != null) {
               try {
                  var12 = var15.string();
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label51;
               }
            }

            if (var12 == null) {
               return var3;
            }

            JsonUtil var13;
            try {
               var2 = (String)var12;
               var13 = JsonUtil.INSTANCE;
               Intrinsics.reifiedOperationMarker(4, "R");
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label51;
            }

            Class var16 = Object.class;

            try {
               Class var5 = (Class)var16;
               var3.setData(var13.fromJson(var12, var16));
               return var3;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
            }
         }

         Exception var14 = var10000;
         var14.getStackTrace();
         return var3;
      }
   }

   public final OkHttpClient getHttpClient() {
      if (mOkHttpClient == null) {
         mOkHttpClient = createHttpClient$default(this, (HashMap)null, 1, (Object)null);
      }

      return mOkHttpClient;
   }

   public final FormBody getPostForm(Map<String, ? extends Object> var1) {
      FormBody.Builder var2 = new FormBody.Builder((Charset)null, 1, (DefaultConstructorMarker)null);
      String var3;
      String var7;
      if (var1 != null && var1.isEmpty() ^ true) {
         for(Iterator var4 = var1.entrySet().iterator(); var4.hasNext(); var2.add(var3, var7)) {
            Map.Entry var5 = (Map.Entry)var4.next();
            var3 = (String)var5.getKey();
            Object var6 = var5.getValue();
            if (var6 instanceof String) {
               var7 = (String)var6;
            } else if (!(var6 instanceof Long) && !(var6 instanceof Double) && !(var6 instanceof Integer) && !(var6 instanceof Short) && !(var6 instanceof Float) && !(var6 instanceof Byte)) {
               var7 = JsonUtil.INSTANCE.toJson(var6);
            } else {
               var7 = var6.toString();
            }
         }
      }

      return var2.build();
   }

   // $FF: synthetic method
   public final <T> boolean isSame() {
      Intrinsics.reifiedOperationMarker(4, "T");
      CharSequence var2 = (CharSequence)Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
      Class var1 = String.class;
      Class var3 = (Class)var1;
      return TextUtils.equals(var2, (CharSequence)var1.getSimpleName());
   }

   // $FF: synthetic method
   public final <R, T extends RequestEntity<R>> void postFormEnqueue(T var1) {
      Intrinsics.checkNotNullParameter(var1, "requestEntity");
      if (this.checkUrl(var1)) {
         Request var2 = this.getBuilder((Map)RequestEntity.getHeader$default(var1, (HashMap)null, 1, (Object)null)).url(var1.getUrl()).post((RequestBody)this.getPostForm((Map)var1.getParams())).build();
         RequestCallBack var5 = var1.getCallBack();

         try {
            OkHttpClient var3 = this.getHttpClient();
            Intrinsics.checkNotNull(var3);
            Call var7 = var3.newCall(var2);
            Intrinsics.needClassReification();
            Callback var6 = new Callback(var5, this) {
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
                  RequestCallBack var16;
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

                        Class var17 = String.class;

                        RequestCallBack var18;
                        label68: {
                           try {
                              Class var19 = (Class)var17;
                              if (!TextUtils.equals(var5, (CharSequence)var17.getSimpleName())) {
                                 break label68;
                              }

                              var18 = this.$httpCallBack;
                           } catch (Exception var10) {
                              var10000 = var10;
                              var10001 = false;
                              break label67;
                           }

                           if (var18 == null) {
                              return;
                           }

                           try {
                              Intrinsics.reifiedOperationMarker(1, "R");
                              var18.onSuccess((Object)var13);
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

                        Class var21 = Object.class;

                        Object var14;
                        try {
                           var17 = (Class)var21;
                           var14 = var20.fromJson(var13, var21);
                           var18 = this.$httpCallBack;
                        } catch (Exception var8) {
                           var10000 = var8;
                           var10001 = false;
                           break label67;
                        }

                        if (var18 == null) {
                           return;
                        }

                        try {
                           var18.onSuccess(var14);
                           return;
                        } catch (Exception var7) {
                           var10000 = var7;
                           var10001 = false;
                        }
                     }

                     Exception var15 = var10000;
                     var15.getStackTrace();
                     var16 = this.$httpCallBack;
                     Intrinsics.checkNotNull(var16);
                     var16.onFail(var2.code(), var2.message());
                  } else {
                     var16 = this.$httpCallBack;
                     Intrinsics.checkNotNull(var16);
                     var16.onFail(var2.code(), var2.message());
                  }

               }
            };
            var7.enqueue((Callback)var6);
         } catch (Exception var4) {
            var4.getStackTrace();
            if (var5 != null) {
               var5.onFail(-1, "request error");
            }
         }

      }
   }

   // $FF: synthetic method
   public final <R, T extends RequestEntity<R>> ResponseEntity<T> postFormExec(T var1) {
      Intrinsics.checkNotNullParameter(var1, "requestEntity");
      if (!this.checkUrl(var1)) {
         return new ResponseEntity();
      } else {
         String var2 = null;
         Request var10 = this.getBuilder((Map)RequestEntity.getHeader$default(var1, (HashMap)null, 1, (Object)null)).url(var1.getUrl()).post((RequestBody)this.getPostForm((Map)var1.getParams())).build();
         ResponseEntity var3 = new ResponseEntity();

         Exception var10000;
         label51: {
            ResponseBody var15;
            boolean var10001;
            try {
               OkHttpClient var4 = this.getHttpClient();
               Intrinsics.checkNotNull(var4);
               Response var11 = var4.newCall(var10).execute();
               var3.setCode(var11.code());
               if (var11.code() != 200) {
                  return var3;
               }

               var15 = var11.body();
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label51;
            }

            String var12 = var2;
            if (var15 != null) {
               try {
                  var12 = var15.string();
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label51;
               }
            }

            if (var12 == null) {
               return var3;
            }

            JsonUtil var5;
            try {
               var2 = (String)var12;
               var5 = JsonUtil.INSTANCE;
               Intrinsics.reifiedOperationMarker(4, "T");
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label51;
            }

            Class var13 = Object.class;

            try {
               Class var16 = (Class)var13;
               var3.setData(var5.fromJson(var12, var13));
               return var3;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
            }
         }

         Exception var14 = var10000;
         var14.getStackTrace();
         return var3;
      }
   }

   // $FF: synthetic method
   public final <R, T extends RequestEntity<R>> void postJsonEnqueue(T var1) {
      Intrinsics.checkNotNullParameter(var1, "requestEntity");
      if (this.checkUrl(var1)) {
         Request.Builder var4 = this.getBuilder((Map)RequestEntity.getHeader$default(var1, (HashMap)null, 1, (Object)null)).url(var1.getUrl());
         RequestBody.Companion var5 = RequestBody.Companion;
         String var3 = var1.getContent();
         String var2 = var3;
         if (var3 == null) {
            var2 = "";
         }

         Request var8 = var4.post(var5.create(var2, Companion.getJson())).build();
         RequestCallBack var7 = var1.getCallBack();

         try {
            OkHttpClient var9 = this.getHttpClient();
            Intrinsics.checkNotNull(var9);
            Call var11 = var9.newCall(var8);
            Intrinsics.needClassReification();
            Callback var10 = new Callback(var7, this) {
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
                  RequestCallBack var16;
                  if (var2.code() == 200) {
                     ResponseBody var12 = var2.body();
                     Intrinsics.checkNotNull(var12);
                     String var13 = var12.string();

                     Exception var10000;
                     label67: {
                        CharSequence var17;
                        boolean var10001;
                        try {
                           Intrinsics.reifiedOperationMarker(4, "R");
                           String var3 = Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
                           StringBuilder var4 = new StringBuilder();
                           var4.append("onResponse ");
                           var4.append(var3);
                           L.d(var4.toString());
                           Intrinsics.reifiedOperationMarker(4, "R");
                           var17 = (CharSequence)Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
                        } catch (Exception var11) {
                           var10000 = var11;
                           var10001 = false;
                           break label67;
                        }

                        Class var5 = String.class;

                        RequestCallBack var18;
                        label68: {
                           try {
                              Class var20 = (Class)var5;
                              if (!TextUtils.equals(var17, (CharSequence)var5.getSimpleName())) {
                                 break label68;
                              }

                              var18 = this.$httpCallBack;
                           } catch (Exception var10) {
                              var10000 = var10;
                              var10001 = false;
                              break label67;
                           }

                           if (var18 == null) {
                              return;
                           }

                           try {
                              Intrinsics.reifiedOperationMarker(1, "R");
                              var18.onSuccess((Object)var13);
                              return;
                           } catch (Exception var6) {
                              var10000 = var6;
                              var10001 = false;
                              break label67;
                           }
                        }

                        JsonUtil var21;
                        try {
                           var21 = JsonUtil.INSTANCE;
                           Intrinsics.reifiedOperationMarker(4, "R");
                        } catch (Exception var9) {
                           var10000 = var9;
                           var10001 = false;
                           break label67;
                        }

                        var5 = Object.class;

                        Object var14;
                        try {
                           Class var19 = (Class)var5;
                           var14 = var21.fromJson(var13, var5);
                           var18 = this.$httpCallBack;
                        } catch (Exception var8) {
                           var10000 = var8;
                           var10001 = false;
                           break label67;
                        }

                        if (var18 == null) {
                           return;
                        }

                        try {
                           var18.onSuccess(var14);
                           return;
                        } catch (Exception var7) {
                           var10000 = var7;
                           var10001 = false;
                        }
                     }

                     Exception var15 = var10000;
                     var15.getStackTrace();
                     var16 = this.$httpCallBack;
                     Intrinsics.checkNotNull(var16);
                     var16.onFail(var2.code(), var2.message());
                  } else {
                     var16 = this.$httpCallBack;
                     Intrinsics.checkNotNull(var16);
                     var16.onFail(var2.code(), var2.message());
                  }

               }
            };
            var11.enqueue((Callback)var10);
         } catch (Exception var6) {
            var6.getStackTrace();
            if (var7 != null) {
               var7.onFail(-1, "request error");
            }
         }

      }
   }

   // $FF: synthetic method
   public final <R, T extends RequestEntity<R>> ResponseEntity<R> postJsonExec(T var1) {
      Intrinsics.checkNotNullParameter(var1, "requestEntity");
      if (!this.checkUrl(var1)) {
         return new ResponseEntity();
      } else {
         String var2 = null;
         Request.Builder var5 = this.getBuilder((Map)RequestEntity.getHeader$default(var1, (HashMap)null, 1, (Object)null)).url(var1.getUrl());
         RequestBody.Companion var4 = RequestBody.Companion;
         String var3 = var1.getContent();
         String var10 = var3;
         if (var3 == null) {
            var10 = "";
         }

         Request var16 = var5.post(var4.create(var10, Companion.getJson())).build();
         ResponseEntity var14 = new ResponseEntity();

         Exception var10000;
         label55: {
            ResponseBody var17;
            boolean var10001;
            try {
               OkHttpClient var11 = this.getHttpClient();
               Intrinsics.checkNotNull(var11);
               Response var12 = var11.newCall(var16).execute();
               var14.setCode(var12.code());
               if (var12.code() != 200) {
                  return var14;
               }

               var17 = var12.body();
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label55;
            }

            var10 = var2;
            if (var17 != null) {
               try {
                  var10 = var17.string();
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label55;
               }
            }

            if (var10 == null) {
               return var14;
            }

            JsonUtil var18;
            try {
               var2 = (String)var10;
               var18 = JsonUtil.INSTANCE;
               Intrinsics.reifiedOperationMarker(4, "R");
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label55;
            }

            Class var19 = Object.class;

            try {
               Class var13 = (Class)var19;
               var14.setData(var18.fromJson(var10, var19));
               return var14;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
            }
         }

         Exception var15 = var10000;
         var15.getStackTrace();
         return var14;
      }
   }

   // $FF: synthetic method
   public final <T extends RequestEntity<?>> void uploadFile(T var1) {
      Intrinsics.checkNotNullParameter(var1, "requestEntity");
      if (var1 instanceof UploadEntity && var1.getContent() != null) {
         UploadEntity var6 = (UploadEntity)var1;
         if (var6.getFilePath() != null) {
            MultipartBody.Builder var2 = (new MultipartBody.Builder((String)null, 1, (DefaultConstructorMarker)null)).setType(MultipartBody.FORM).addFormDataPart("imgType", "goods");
            String var3 = var6.getFileName();
            Intrinsics.checkNotNull(var3);
            RequestBody.Companion var5 = RequestBody.Companion;
            MediaType var4 = MediaType.Companion.parse("multipart/form-data");
            String var10 = var6.getFilePath();
            Intrinsics.checkNotNull(var10);
            MultipartBody var8 = var2.addFormDataPart("uploadFileInput", var3, var5.create(var4, new File(var10))).build();
            Request var7 = (new Request.Builder()).url(var1.getUrl()).post((RequestBody)var8).build();
            OkHttpClient var9 = this.getHttpClient();
            Intrinsics.checkNotNull(var9);
            var9.newCall(var7).enqueue((Callback)(new Callback() {
               public void onFailure(Call var1, IOException var2) {
                  Intrinsics.checkNotNullParameter(var1, "call");
                  Intrinsics.checkNotNullParameter(var2, "e");
               }

               public void onResponse(Call var1, Response var2) {
                  Intrinsics.checkNotNullParameter(var1, "call");
                  Intrinsics.checkNotNullParameter(var2, "response");
                  if (var2.isSuccessful()) {
                     ResponseBody var3 = var2.body();
                     Intrinsics.checkNotNull(var3);
                     var3.string();
                  }

               }
            }));
         }
      }

   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"},
      d2 = {"Lcom/tpln/network/RequestServiceExec$Companion;", "", "()V", "errorCode", "", "instance", "Lcom/tpln/network/RequestServiceExec;", "getInstance", "()Lcom/tpln/network/RequestServiceExec;", "instance$delegate", "Lkotlin/Lazy;", "json", "Lokhttp3/MediaType;", "getJson", "()Lokhttp3/MediaType;", "mOkHttpClient", "Lokhttp3/OkHttpClient;", "network_release"},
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

      public final RequestServiceExec getInstance() {
         return (RequestServiceExec)RequestServiceExec.instance$delegate.getValue();
      }

      public final MediaType getJson() {
         return RequestServiceExec.json;
      }
   }
}
