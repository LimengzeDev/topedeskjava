package com.tpln.network.retrofit;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.network.constants.ConsRequestKt;
import com.tpln.network.entity.HostEntity;
import com.tpln.network.entity.RequestEntity;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSink;
import retrofit2.Invocation;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0002\u0014\u0015B/\u0012(\b\u0002\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005¢\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002R.\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"},
   d2 = {"Lcom/tpln/network/retrofit/HostChangeInterceptor;", "Lokhttp3/Interceptor;", "headers", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "(Ljava/util/HashMap;)V", "getDefaultResponse", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "request", "Lokhttp3/Request;", "message", "getParams", "body", "Lokhttp3/RequestBody;", "intercept", "processChain", "url", "BaseUrlException", "Companion", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HostChangeInterceptor implements Interceptor {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Lazy<String> DEFAULT_HOST$delegate;
   private static final Lazy<HashMap<String, HostEntity>> hostMap$delegate;
   public static final String httpStr = "http://";
   public static final String httpsStr = "https://";
   private final HashMap<String, String> headers;

   static {
      DEFAULT_HOST$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      hostMap$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   public HostChangeInterceptor() {
      this((HashMap)null, 1, (DefaultConstructorMarker)null);
   }

   public HostChangeInterceptor(HashMap<String, String> var1) {
      this.headers = var1;
   }

   // $FF: synthetic method
   public HostChangeInterceptor(HashMap var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   private final Response getDefaultResponse(Interceptor.Chain var1, Request var2, String var3) {
      Response.Builder var4 = (new Response.Builder()).code(404);
      StringCompanionObject var5 = StringCompanionObject.INSTANCE;
      String var6 = String.format("%s==>Exception:%s", Arrays.copyOf(new Object[]{var1.request().url().host(), var3}, 2));
      Intrinsics.checkNotNullExpressionValue(var6, "format(format, *args)");
      var4 = var4.message(var6).request(var2);
      ResponseBody.Companion var8 = ResponseBody.Companion;
      StringBuilder var7 = new StringBuilder();
      var7.append("");
      var7.append(var3);
      return var4.body(var8.create(var7.toString(), MediaType.Companion.parse("application/json;charset=utf-8"))).protocol(Protocol.HTTP_1_1).build();
   }

   // $FF: synthetic method
   static Response getDefaultResponse$default(HostChangeInterceptor var0, Interceptor.Chain var1, Request var2, String var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = "";
      }

      return var0.getDefaultResponse(var1, var2, var3);
   }

   private final String getParams(RequestBody var1) {
      String var10;
      if (var1 != null) {
         label34: {
            IOException var10000;
            label38: {
               boolean var10001;
               Charset var2;
               Buffer var3;
               MediaType var4;
               try {
                  var3 = new Buffer();
                  var1.writeTo((BufferedSink)var3);
                  var2 = StandardCharsets.UTF_8;
                  var4 = var1.contentType();
               } catch (IOException var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label38;
               }

               Charset var8 = var2;
               if (var4 != null) {
                  try {
                     var8 = var4.charset(StandardCharsets.UTF_8);
                  } catch (IOException var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label38;
                  }
               }

               if (var8 == null) {
                  break label34;
               }

               try {
                  var10 = var3.readString(var8);
                  return var10;
               } catch (IOException var5) {
                  var10000 = var5;
                  var10001 = false;
               }
            }

            IOException var9 = var10000;
            var9.printStackTrace();
         }
      }

      var10 = "{}";
      return var10;
   }

   private final Response processChain(Interceptor.Chain var1, Request var2, String var3) {
      Response var12;
      Exception var10000;
      label69: {
         HttpUrl var13;
         boolean var10001;
         try {
            var13 = HttpUrl.Companion.parse(var3);
         } catch (Exception var10) {
            var10000 = var10;
            var10001 = false;
            break label69;
         }

         Response var15;
         if (var13 == null) {
            label78: {
               try {
                  var15 = this.getDefaultResponse(var1, var2, "request httpUrl is null");
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label78;
               }

               var12 = var15;
               return var12;
            }
         } else {
            label70: {
               Response var4;
               ResponseBody var14;
               label79: {
                  try {
                     var4 = var1.proceed(var2.newBuilder().url(var13).build());
                     if (AppManagerKt.getLoggerEnable() == 1) {
                        var14 = var4.body();
                        break label79;
                     }
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label70;
                  }

                  var12 = var4;
                  return var12;
               }

               label49: {
                  if (var14 != null) {
                     String var5;
                     try {
                        var5 = var14.string();
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label70;
                     }

                     var3 = var5;
                     if (var5 != null) {
                        break label49;
                     }
                  }

                  var3 = "";
               }

               try {
                  StringBuilder var17 = new StringBuilder();
                  var17.append(" 网络请求     \n");
                  var17.append(var4.request().method());
                  var17.append(" # ");
                  var17.append(var4.request().url());
                  var17.append("  \n请求参数 : \n ");
                  var17.append(this.getParams(var2.body()));
                  L.il("tp-network", var17.toString());
                  var17 = new StringBuilder();
                  var17.append(" 网络返回  \n ");
                  var17.append(var3);
                  L.il("tp-network", var17.toString());
                  if (ConsRequestKt.isRequestPrintHeader()) {
                     var17 = new StringBuilder();
                     var17.append("header:");
                     var17.append(var2.headers());
                     L.il("tp-network", var17.toString());
                  }
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label70;
               }

               try {
                  var15 = var4.newBuilder().body(ResponseBody.Companion.create(var3, MediaType.Companion.get("text/plain"))).build();
                  return var15;
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
               }
            }
         }
      }

      Exception var16 = var10000;
      var12 = this.getDefaultResponse(var1, var2, var16.getMessage());
      return var12;
   }

   public Response intercept(Interceptor.Chain var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "chain");

      String var5;
      String var6;
      Request var7;
      String var8;
      boolean var10001;
      try {
         var7 = var1.request();
         var5 = var7.header("apiServiceBusName");
         var8 = Companion.getDEFAULT_HOST();
         var6 = var7.url().toString();
      } catch (BaseUrlException var54) {
         var10001 = false;
         throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      String var4 = var5;

      label433: {
         Invocation var55;
         try {
            if (!TextUtils.isEmpty((CharSequence)var5)) {
               break label433;
            }

            var55 = (Invocation)var7.tag(Invocation.class);
         } catch (BaseUrlException var53) {
            var10001 = false;
            throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }

         Method var56;
         if (var55 != null) {
            try {
               var56 = var55.method();
            } catch (BaseUrlException var49) {
               var10001 = false;
               throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
            }
         } else {
            var56 = null;
         }

         int var2;
         int var3;
         if (var56 != null) {
            Annotation[] var9;
            try {
               var9 = var56.getAnnotations();
            } catch (BaseUrlException var48) {
               var10001 = false;
               throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
            }

            if (var9 != null) {
               try {
                  var3 = var9.length;
               } catch (BaseUrlException var47) {
                  var10001 = false;
                  throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
               }

               Annotation var57;
               label410: {
                  for(var2 = 0; var2 < var3; ++var2) {
                     var57 = var9[var2];

                     try {
                        if (var57 instanceof HostMethod) {
                           break label410;
                        }
                     } catch (BaseUrlException var52) {
                        var10001 = false;
                        throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                     }
                  }

                  var57 = null;
               }

               if (var57 != null) {
                  try {
                     var5 = ((HostMethod)var57).apiServiceBusNameKey();
                  } catch (BaseUrlException var46) {
                     var10001 = false;
                     throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                  }

                  if (var5 != null) {
                     var4 = var5;
                     break label433;
                  }
               }
            }
         }

         if (var56 != null) {
            label394: {
               Class var58;
               label393: {
                  try {
                     var58 = var56.getDeclaringClass();
                     if (VERSION.SDK_INT < 24) {
                        break label393;
                     }
                  } catch (BaseUrlException var51) {
                     var10001 = false;
                     throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                  }

                  if (var58 != null) {
                     HostDomain var59;
                     try {
                        var59 = (HostDomain)var58.getDeclaredAnnotation(HostDomain.class);
                     } catch (BaseUrlException var45) {
                        var10001 = false;
                        throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                     }

                     if (var59 != null) {
                        try {
                           var4 = var59.apiServiceBusNameKey();
                           break label433;
                        } catch (BaseUrlException var44) {
                           var10001 = false;
                           throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                        }
                     }
                  }
                  break label394;
               }

               if (var58 != null) {
                  Annotation[] var60;
                  try {
                     var60 = var58.getAnnotations();
                  } catch (BaseUrlException var43) {
                     var10001 = false;
                     throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                  }

                  if (var60 != null) {
                     try {
                        Intrinsics.checkNotNullExpressionValue(var60, "annotations");
                        var3 = var60.length;
                     } catch (BaseUrlException var42) {
                        var10001 = false;
                        throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                     }

                     Annotation var61;
                     label383: {
                        for(var2 = 0; var2 < var3; ++var2) {
                           var61 = var60[var2];

                           try {
                              if (var61 instanceof HostDomain) {
                                 break label383;
                              }
                           } catch (BaseUrlException var50) {
                              var10001 = false;
                              throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                           }
                        }

                        var61 = null;
                     }

                     if (var61 != null) {
                        try {
                           var4 = ((HostDomain)var61).apiServiceBusNameKey();
                           break label433;
                        } catch (BaseUrlException var41) {
                           var10001 = false;
                           throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                        }
                     }
                  }
               }
            }
         }

         var4 = null;
      }

      Companion var71;
      Map var10;
      HashMap var62;
      try {
         var71 = Companion;
         var10 = (Map)var71.getHostMap();
         var62 = this.headers;
      } catch (BaseUrlException var40) {
         var10001 = false;
         throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      if (var62 != null) {
         try {
            var5 = (String)var62.get("Network_Replace_Key");
         } catch (BaseUrlException var39) {
            var10001 = false;
            throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }
      } else {
         var5 = null;
      }

      HostEntity var67;
      try {
         var67 = (HostEntity)var10.get(var5);
      } catch (BaseUrlException var38) {
         var10001 = false;
         throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      label341: {
         if (var67 != null) {
            try {
               var5 = var67.getHost();
            } catch (BaseUrlException var37) {
               var10001 = false;
               throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
            }

            if (var5 != null) {
               break label341;
            }
         }

         var5 = "";
      }

      try {
         if (!TextUtils.isEmpty((CharSequence)var5)) {
            var6 = StringsKt.replace$default(var6, var8, var5, false, 4, (Object)null);
         }
      } catch (BaseUrlException var36) {
         var10001 = false;
         throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      label326: {
         label438: {
            HostEntity var73;
            label439: {
               try {
                  if (!TextUtils.isEmpty((CharSequence)var4)) {
                     break label439;
                  }

                  var73 = (HostEntity)var71.getHostMap().get("base");
               } catch (BaseUrlException var35) {
                  var10001 = false;
                  throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
               }

               var5 = var6;
               if (var73 == null) {
                  break label326;
               }

               if (var6 != null) {
                  try {
                     var5 = StringsKt.replace$default(var6, var8, var73.getHost(), false, 4, (Object)null);
                     break label326;
                  } catch (BaseUrlException var34) {
                     var10001 = false;
                     throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
                  }
               }
               break label438;
            }

            var5 = var6;
            if (var4 == null) {
               break label326;
            }

            try {
               var73 = (HostEntity)var71.getHostMap().get(var4);
            } catch (BaseUrlException var33) {
               var10001 = false;
               throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
            }

            var5 = var6;
            if (var73 == null) {
               break label326;
            }

            if (var6 != null) {
               try {
                  var5 = StringsKt.replace$default(var6, var8, var73.getHost(), false, 4, (Object)null);
                  break label326;
               } catch (BaseUrlException var32) {
                  var10001 = false;
                  throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
               }
            }
         }

         var5 = null;
      }

      if (var5 != null) {
         label445: {
            try {
               if (StringsKt.startsWith$default(var5, "http://", false, 2, (Object)null) || StringsKt.startsWith$default(var5, "https://", false, 2, (Object)null)) {
                  break label445;
               }
            } catch (BaseUrlException var31) {
               var10001 = false;
               throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
            }

            StringBuilder var63;
            try {
               if (AppManagerKt.getDebugConfig()) {
                  var63 = new StringBuilder();
                  var63.append("http://");
                  var63.append(var5);
                  var5 = var63.toString();
                  break label445;
               }
            } catch (BaseUrlException var30) {
               var10001 = false;
               throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
            }

            try {
               var63 = new StringBuilder();
               var63.append("https://");
               var63.append(var5);
               var5 = var63.toString();
            } catch (BaseUrlException var29) {
               var10001 = false;
               throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
            }
         }
      } else {
         var5 = null;
      }

      Request.Builder var68;
      Headers var74;
      try {
         var74 = var7.headers();
         var68 = var7.newBuilder();
      } catch (BaseUrlException var28) {
         var10001 = false;
         throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      if (var4 != null) {
         try {
            var68.removeHeader("apiServiceBusName:");
         } catch (BaseUrlException var27) {
            var10001 = false;
            throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }
      }

      HashMap var66;
      StringBuilder var72;
      HashMap var75;
      try {
         var75 = new HashMap();
         RequestEntity var70 = new RequestEntity();
         var66 = var70.getHeader(this.headers);
         if (ConsRequestKt.isRequestPrintHeader()) {
            var72 = new StringBuilder();
            var72.append("循环添加header前信息 -> ");
            var72.append(var66);
            Log.e("tp-network", var72.toString());
         }
      } catch (BaseUrlException var26) {
         var10001 = false;
         throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      Iterator var11;
      try {
         var11 = ((Map)var66).entrySet().iterator();
      } catch (BaseUrlException var23) {
         var10001 = false;
         throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      while(true) {
         Map.Entry var12;
         try {
            if (!var11.hasNext()) {
               break;
            }

            var12 = (Map.Entry)var11.next();
         } catch (BaseUrlException var24) {
            var10001 = false;
            throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }

         label269: {
            if (var12 != null) {
               try {
                  if (var12.getKey() != null && var12.getValue() != null) {
                     break label269;
                  }
               } catch (BaseUrlException var25) {
                  var10001 = false;
                  throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
               }
            }

            try {
               var72 = new StringBuilder();
               var72.append("请求头数据错误：地址为:");
               var72.append(var5);
               var72.append(" ===headers为:");
               RequestEntity var69 = new RequestEntity();
               var72.append(var69.getHeader(this.headers));
               Log.e("HostchangeIntercepton", var72.toString());
            } catch (BaseUrlException var22) {
               var10001 = false;
               throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
            }
         }

         try {
            var6 = (String)var12.getKey();
         } catch (BaseUrlException var21) {
            var10001 = false;
            throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }

         var4 = var6;
         if (var6 == null) {
            var4 = "";
         }

         String var64;
         try {
            var64 = (String)var12.getValue();
         } catch (BaseUrlException var20) {
            var10001 = false;
            throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }

         var6 = var64;
         if (var64 == null) {
            var6 = "";
         }

         try {
            var68.addHeader(var4, var6);
            ((Map)var75).put(var12.getKey(), var12.getValue());
         } catch (BaseUrlException var19) {
            var10001 = false;
            throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }
      }

      Iterator var77;
      try {
         var77 = ((Iterable)var74).iterator();
      } catch (BaseUrlException var17) {
         var10001 = false;
         throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      while(true) {
         Pair var65;
         try {
            if (!var77.hasNext()) {
               break;
            }

            var65 = (Pair)var77.next();
            var6 = (String)var65.getFirst();
            if (TextUtils.equals((CharSequence)"apiServiceBusName", (CharSequence)var6)) {
               continue;
            }

            if (((Map)var75).containsKey(var6)) {
               var68.removeHeader(var6);
            }
         } catch (BaseUrlException var18) {
            var10001 = false;
            throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }

         try {
            var68.header(var6, (String)var65.getSecond());
         } catch (BaseUrlException var16) {
            var10001 = false;
            throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }
      }

      try {
         var68.removeHeader("authorization");
         var6 = TPSKV.INSTANCE.getToken();
      } catch (BaseUrlException var15) {
         var10001 = false;
         throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      var4 = var6;

      label227: {
         try {
            if (!TextUtils.equals((CharSequence)var6, (CharSequence)"-1")) {
               break label227;
            }
         } catch (BaseUrlException var14) {
            var10001 = false;
            throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
         }

         var4 = "";
      }

      Request var76;
      try {
         var68.addHeader("authorization", var4);
         var76 = var68.build();
      } catch (BaseUrlException var13) {
         var10001 = false;
         throw new BaseUrlException("BaseUrlInterceptor 中request 或者 path 为空");
      }

      var4 = var5;
      if (var5 == null) {
         var4 = "";
      }

      return this.processChain(var1, var76, var4);
   }

   @Metadata(
      d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"},
      d2 = {"Lcom/tpln/network/retrofit/HostChangeInterceptor$BaseUrlException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "mes", "", "(Ljava/lang/String;)V", "network_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class BaseUrlException extends RuntimeException {
      public BaseUrlException(String var1) {
         super(var1);
      }
   }

   @Metadata(
      d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b`\fH\u0000¢\u0006\u0002\b\u0013J$\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b`\fH\u0002J*\u0010\u0015\u001a\u00020\u00162\"\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b`\fR\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R7\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b`\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"},
      d2 = {"Lcom/tpln/network/retrofit/HostChangeInterceptor$Companion;", "", "()V", "DEFAULT_HOST", "", "getDEFAULT_HOST", "()Ljava/lang/String;", "DEFAULT_HOST$delegate", "Lkotlin/Lazy;", "hostMap", "Ljava/util/HashMap;", "Lcom/tpln/network/entity/HostEntity;", "Lkotlin/collections/HashMap;", "getHostMap", "()Ljava/util/HashMap;", "hostMap$delegate", "httpStr", "httpsStr", "getDomainMap", "getDomainMap$network_release", "getHost", "putUrls", "", "map", "network_release"},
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
      public static final HashMap access$getHost(Companion var0) {
         return var0.getHost();
      }

      private final HashMap<String, HostEntity> getHost() {
         Object var2;
         String var14;
         label138: {
            Application var1 = AppManagerKt.getApplication();
            var2 = null;
            if (var1 != null) {
               Context var11 = var1.getApplicationContext();
               if (var11 != null) {
                  AssetManager var12 = var11.getAssets();
                  if (var12 != null) {
                     InputStream var13 = var12.open("host.json");
                     if (var13 != null) {
                        Reader var16 = (Reader)(new InputStreamReader(var13, Charsets.UTF_8));
                        BufferedReader var17;
                        if (var16 instanceof BufferedReader) {
                           var17 = (BufferedReader)var16;
                        } else {
                           var17 = new BufferedReader(var16, 8192);
                        }

                        Closeable var3 = (Closeable)var17;

                        try {
                           var14 = TextStreamsKt.readText((Reader)((BufferedReader)var3));
                        } catch (Throwable var10) {
                           Throwable var15 = var10;

                           try {
                              throw var15;
                           } finally {
                              CloseableKt.closeFinally(var3, var10);
                           }
                        }

                        CloseableKt.closeFinally(var3, (Throwable)null);
                        break label138;
                     }
                  }
               }
            }

            var14 = null;
         }

         HashMap var18 = new HashMap();
         if (var14 != null) {
            Gson var4 = JsonUtil.INSTANCE.getMMapGson();
            if (var4 != null) {
               var2 = var4.fromJson(var14, (new TypeToken<HashMap<String, HashMap<String, HostEntity>>>() {
               }).getType());
            }

            HashMap var19 = (HashMap)var2;
            if (var19 != null) {
               var19 = (HashMap)var19.get(AppManagerKt.getNetworkEnv());
               if (var19 != null) {
                  var18.putAll((Map)var19);
               }
            }
         }

         return var18;
      }

      private final HashMap<String, HostEntity> getHostMap() {
         return (HashMap)HostChangeInterceptor.hostMap$delegate.getValue();
      }

      public final String getDEFAULT_HOST() {
         return (String)HostChangeInterceptor.DEFAULT_HOST$delegate.getValue();
      }

      public final HashMap<String, HostEntity> getDomainMap$network_release() {
         return this.getHostMap();
      }

      public final void putUrls(HashMap<String, HostEntity> var1) {
         Intrinsics.checkNotNullParameter(var1, "map");
         Iterator var2 = ((Map)var1).entrySet().iterator();

         while(var2.hasNext()) {
            Map.Entry var3 = (Map.Entry)var2.next();
            ((Map)HostChangeInterceptor.Companion.getHostMap()).put(var3.getKey(), new HostEntity(((HostEntity)var3.getValue()).getHost(), ((HostEntity)var3.getValue()).getSuffix()));
         }

      }
   }
}
