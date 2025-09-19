package com.tpln.webview;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.HttpDnsService;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.network.OkHttpDns;
import com.tpln.webview.utils.HttpDnsCacheManager;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Random;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0004J0\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00042\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0018"},
   d2 = {"Lcom/tpln/webview/WebDnsUtil;", "", "()V", "TAG", "", "containCookie", "", "headers", "", "getCharset", "contentType", "getMime", "isBinaryRes", "mime", "needRedirect", "code", "", "onUrlLoadError", "", "url", "recursiveRequest", "Ljava/net/URLConnection;", "path", "reffer", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class WebDnsUtil {
   public static final WebDnsUtil INSTANCE = new WebDnsUtil();
   private static final String TAG = "WebDnsUtil";

   // $FF: synthetic method
   public static boolean $r8$lambda$KdEHQ17zkkVPL6nRVJINplDaj_E/* $FF was: $r8$lambda$KdEHQ17zkkVPL6nRVJINplDaj-E*/(HttpURLConnection var0, String var1, SSLSession var2) {
      return recursiveRequest$lambda-3(var0, var1, var2);
   }

   private WebDnsUtil() {
   }

   private final boolean containCookie(Map<String, String> var1) {
      Intrinsics.checkNotNull(var1);
      Iterator var2 = var1.entrySet().iterator();

      do {
         if (!var2.hasNext()) {
            return false;
         }
      } while(!StringsKt.contains$default((CharSequence)((String)((Map.Entry)var2.next()).getKey()), (CharSequence)"Cookie", false, 2, (Object)null));

      return true;
   }

   private final boolean needRedirect(int var1) {
      boolean var3 = false;
      boolean var2 = var3;
      if (300 <= var1) {
         var2 = var3;
         if (var1 < 400) {
            var2 = true;
         }
      }

      return var2;
   }

   private static final boolean recursiveRequest$lambda_3/* $FF was: recursiveRequest$lambda-3*/(HttpURLConnection var0, String var1, SSLSession var2) {
      Intrinsics.checkNotNullParameter(var0, "$httpsURLConnection");
      String var3 = var0.getRequestProperty("Host");
      var1 = var3;
      if (var3 == null) {
         var1 = ((HttpsURLConnection)var0).getURL().getHost();
      }

      return HttpsURLConnection.getDefaultHostnameVerifier().verify(var1, var2);
   }

   public final String getCharset(String var1) {
      if (var1 == null) {
         return null;
      } else {
         List var5;
         label35: {
            CharSequence var4 = (CharSequence)var1;
            var5 = (new Regex(";")).split(var4, 0);
            if (!var5.isEmpty()) {
               ListIterator var3 = var5.listIterator(var5.size());

               while(var3.hasPrevious()) {
                  boolean var2;
                  if (((CharSequence)((String)var3.previous())).length() == 0) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (!var2) {
                     var5 = CollectionsKt.take((Iterable)var5, var3.nextIndex() + 1);
                     break label35;
                  }
               }
            }

            var5 = CollectionsKt.emptyList();
         }

         Object[] var6 = ((Collection)var5).toArray(new String[0]);
         Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         String[] var7 = (String[])var6;
         if (var7.length <= 1) {
            return null;
         } else {
            var1 = var7[1];
            CharSequence var8 = (CharSequence)var1;
            if (!StringsKt.contains$default(var8, (CharSequence)"=", false, 2, (Object)null)) {
               return null;
            } else {
               var1 = var1.substring(StringsKt.indexOf$default(var8, "=", 0, false, 6, (Object)null) + 1);
               Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String).substring(startIndex)");
               return var1;
            }
         }
      }
   }

   public final String getMime(String var1) {
      if (var1 == null) {
         return null;
      } else {
         List var5;
         label27: {
            CharSequence var4 = (CharSequence)var1;
            var5 = (new Regex(";")).split(var4, 0);
            if (!var5.isEmpty()) {
               ListIterator var3 = var5.listIterator(var5.size());

               while(var3.hasPrevious()) {
                  boolean var2;
                  if (((CharSequence)((String)var3.previous())).length() == 0) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (!var2) {
                     var5 = CollectionsKt.take((Iterable)var5, var3.nextIndex() + 1);
                     break label27;
                  }
               }
            }

            var5 = CollectionsKt.emptyList();
         }

         Object[] var6 = ((Collection)var5).toArray(new String[0]);
         Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return ((String[])var6)[0];
      }
   }

   public final boolean isBinaryRes(String var1) {
      boolean var2 = false;
      if (var1 != null && (StringsKt.startsWith$default(var1, "image", false, 2, (Object)null) || StringsKt.startsWith$default(var1, "audio", false, 2, (Object)null) || StringsKt.startsWith$default(var1, "video", false, 2, (Object)null))) {
         var2 = true;
      }

      return var2;
   }

   public final void onUrlLoadError(String var1) {
      Intrinsics.checkNotNullParameter(var1, "url");
      var1 = (new URL(var1)).getHost();
      HttpDnsCacheManager.getInstance().clearCache(var1);
   }

   public final URLConnection recursiveRequest(String var1, Map<String, String> var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "path");

      label351: {
         label352: {
            label339: {
               URL var5;
               boolean var10001;
               label324: {
                  try {
                     if (StringsKt.endsWith$default(var1, "favicon.ico", false, 2, (Object)null)) {
                        var5 = new URL("https://prod-new-student.tope365.com/favicon.ico");
                        break label324;
                     }
                  } catch (MalformedURLException var78) {
                     var10001 = false;
                     break label351;
                  } catch (IOException var79) {
                     var10001 = false;
                     break label352;
                  } catch (Exception var80) {
                     var10001 = false;
                     break label339;
                  }

                  try {
                     var5 = new URL(var1);
                  } catch (MalformedURLException var75) {
                     var10001 = false;
                     break label351;
                  } catch (IOException var76) {
                     var10001 = false;
                     break label352;
                  } catch (Exception var77) {
                     var10001 = false;
                     break label339;
                  }
               }

               StringBuilder var83;
               URLConnection var84;
               try {
                  var83 = new StringBuilder();
                  var83.append("get url-1: ");
                  var83.append(var5);
                  var83.append(" for host: ");
                  var83.append(var5.getHost());
                  L.d(var83.toString());
                  var84 = var5.openConnection();
               } catch (MalformedURLException var72) {
                  var10001 = false;
                  break label351;
               } catch (IOException var73) {
                  var10001 = false;
                  break label352;
               } catch (Exception var74) {
                  var10001 = false;
                  break label339;
               }

               NullPointerException var81;
               if (var84 != null) {
                  label342: {
                     StringBuilder var91;
                     label335: {
                        try {
                           HttpURLConnection var85 = (HttpURLConnection)var84;
                           var3 = HttpDnsCacheManager.getInstance().getCachedIp(var5.getHost());
                           if (!TextUtils.isEmpty((CharSequence)var3)) {
                              break label335;
                           }
                        } catch (MalformedURLException var66) {
                           var10001 = false;
                           break label351;
                        } catch (IOException var67) {
                           var10001 = false;
                           break label352;
                        } catch (Exception var68) {
                           var10001 = false;
                           break label342;
                        }

                        HttpDnsService var87;
                        try {
                           OkHttpDns.Companion var6 = OkHttpDns.Companion;
                           Application var86 = AppManagerKt.getApplication();
                           Intrinsics.checkNotNull(var86);
                           var87 = var6.getInstance((Context)var86).getHttpDnsService();
                        } catch (MalformedURLException var60) {
                           var10001 = false;
                           break label351;
                        } catch (IOException var61) {
                           var10001 = false;
                           break label352;
                        } catch (Exception var62) {
                           var10001 = false;
                           break label342;
                        }

                        HTTPDNSResult var89;
                        if (var87 != null) {
                           try {
                              var89 = var87.getHttpDnsResultForHostSync(var5.getHost(), RequestIpType.auto);
                           } catch (MalformedURLException var57) {
                              var10001 = false;
                              break label351;
                           } catch (IOException var58) {
                              var10001 = false;
                              break label352;
                           } catch (Exception var59) {
                              var10001 = false;
                              break label342;
                           }
                        } else {
                           var89 = null;
                        }

                        try {
                           var91 = new StringBuilder();
                           var91.append("tp-webview:解析结果httpdnsResult===");
                           var91.append(var89);
                           L.e(var91.toString());
                        } catch (MalformedURLException var54) {
                           var10001 = false;
                           break label351;
                        } catch (IOException var55) {
                           var10001 = false;
                           break label352;
                        } catch (Exception var56) {
                           var10001 = false;
                           break label342;
                        }

                        if (var89 != null) {
                           label299: {
                              boolean var4;
                              String[] var93;
                              label298: {
                                 label297: {
                                    try {
                                       if (var89.getIps() == null) {
                                          break label299;
                                       }

                                       var93 = var89.getIps();
                                       Intrinsics.checkNotNullExpressionValue(var93, "httpdnsResult.ips");
                                       if (((Object[])var93).length == 0) {
                                          break label297;
                                       }
                                    } catch (MalformedURLException var63) {
                                       var10001 = false;
                                       break label351;
                                    } catch (IOException var64) {
                                       var10001 = false;
                                       break label352;
                                    } catch (Exception var65) {
                                       var10001 = false;
                                       break label342;
                                    }

                                    var4 = false;
                                    break label298;
                                 }

                                 var4 = true;
                              }

                              if (var4 ^ true) {
                                 try {
                                    var93 = var89.getIps();
                                    Random var7 = new Random();
                                    var3 = var93[var7.nextInt(var89.getIps().length)];
                                    HttpDnsCacheManager.getInstance().cacheHttpDnsIp(var5.getHost(), var3);
                                    break label335;
                                 } catch (MalformedURLException var51) {
                                    var10001 = false;
                                    break label351;
                                 } catch (IOException var52) {
                                    var10001 = false;
                                    break label352;
                                 } catch (Exception var53) {
                                    var10001 = false;
                                    break label342;
                                 }
                              }
                           }
                        }

                        var3 = null;
                     }

                     try {
                        var91 = new StringBuilder();
                        var91.append("get url-2: ");
                        var91.append(var5);
                        var91.append(" for host: ");
                        var91.append(var5.getHost());
                        var91.append(" from httpdns: ");
                        var91.append(var3);
                        L.d(var91.toString());
                     } catch (MalformedURLException var48) {
                        var10001 = false;
                        break label351;
                     } catch (IOException var49) {
                        var10001 = false;
                        break label352;
                     } catch (Exception var50) {
                        var10001 = false;
                        break label342;
                     }

                     if (var3 == null) {
                        return null;
                     }

                     try {
                        var91 = new StringBuilder();
                        var91.append("get IP: ");
                        var91.append(var3);
                        var91.append(" for host: ");
                        var91.append(var5.getHost());
                        var91.append("from pdns resolver success!");
                        L.d(var91.toString());
                        CharSequence var94 = (CharSequence)var1;
                        String var97 = var5.getHost();
                        Intrinsics.checkNotNullExpressionValue(var97, "url.host");
                        Regex var8 = new Regex(var97);
                        var97 = var8.replaceFirst(var94, var3);
                        URL var95 = new URL(var97);
                        var84 = var95.openConnection();
                     } catch (MalformedURLException var45) {
                        var10001 = false;
                        break label351;
                     } catch (IOException var46) {
                        var10001 = false;
                        break label352;
                     } catch (Exception var47) {
                        var10001 = false;
                        break label342;
                     }

                     if (var84 != null) {
                        label343: {
                           HttpURLConnection var100;
                           try {
                              var100 = (HttpURLConnection)var84;
                           } catch (MalformedURLException var39) {
                              var10001 = false;
                              break label351;
                           } catch (IOException var40) {
                              var10001 = false;
                              break label352;
                           } catch (Exception var41) {
                              var10001 = false;
                              break label343;
                           }

                           if (var2 != null) {
                              Iterator var98;
                              try {
                                 var98 = var2.entrySet().iterator();
                              } catch (MalformedURLException var33) {
                                 var10001 = false;
                                 break label351;
                              } catch (IOException var34) {
                                 var10001 = false;
                                 break label352;
                              } catch (Exception var35) {
                                 var10001 = false;
                                 break label343;
                              }

                              while(true) {
                                 try {
                                    if (!var98.hasNext()) {
                                       break;
                                    }

                                    Map.Entry var96 = (Map.Entry)var98.next();
                                    var100.setRequestProperty((String)var96.getKey(), (String)var96.getValue());
                                 } catch (MalformedURLException var36) {
                                    var10001 = false;
                                    break label351;
                                 } catch (IOException var37) {
                                    var10001 = false;
                                    break label352;
                                 } catch (Exception var38) {
                                    var10001 = false;
                                    break label343;
                                 }
                              }
                           }

                           try {
                              var100.setRequestProperty("Host", var5.getHost());
                              var100.setRequestProperty("X-Online-Host", var5.getHost());
                              var100.setConnectTimeout(10000);
                              var100.setReadTimeout(10000);
                              var100.setInstanceFollowRedirects(false);
                              if (var100 instanceof HttpsURLConnection) {
                                 TlsSniSocketFactory var99 = new TlsSniSocketFactory((HttpsURLConnection)var100);
                                 ((HttpsURLConnection)var100).setSSLSocketFactory((SSLSocketFactory)var99);
                                 HttpsURLConnection var101 = (HttpsURLConnection)var100;
                                 WebDnsUtil$$ExternalSyntheticLambda0 var90 = new WebDnsUtil$$ExternalSyntheticLambda0(var100);
                                 var101.setHostnameVerifier(var90);
                              }
                           } catch (MalformedURLException var30) {
                              var10001 = false;
                              break label351;
                           } catch (IOException var31) {
                              var10001 = false;
                              break label352;
                           } catch (Exception var32) {
                              var10001 = false;
                              break label343;
                           }

                           int var88;
                           label249: {
                              try {
                                 var88 = var100.getResponseCode();
                                 if (this.needRedirect(var88)) {
                                    if (!this.containCookie(var2)) {
                                       break label249;
                                    }

                                    return null;
                                 }
                              } catch (MalformedURLException var27) {
                                 var10001 = false;
                                 break label351;
                              } catch (IOException var28) {
                                 var10001 = false;
                                 break label352;
                              } catch (Exception var29) {
                                 var10001 = false;
                                 break label343;
                              }

                              try {
                                 StringBuilder var82 = new StringBuilder();
                                 var82.append("redirect finish === ");
                                 var82.append(var88);
                                 var82.append(" === ");
                                 var82.append(var1);
                                 var82.append(" === ");
                                 var82.append(var100.getResponseMessage());
                                 var82.append(" === ");
                                 var82.append(var100.getURL());
                                 L.e(var82.toString());
                                 return (URLConnection)var100;
                              } catch (MalformedURLException var24) {
                                 var10001 = false;
                                 break label351;
                              } catch (IOException var25) {
                                 var10001 = false;
                                 break label352;
                              } catch (Exception var26) {
                                 var10001 = false;
                                 break label343;
                              }
                           }

                           String var92;
                           try {
                              var92 = var100.getHeaderField("Location");
                           } catch (MalformedURLException var21) {
                              var10001 = false;
                              break label351;
                           } catch (IOException var22) {
                              var10001 = false;
                              break label352;
                           } catch (Exception var23) {
                              var10001 = false;
                              break label343;
                           }

                           var3 = var92;
                           if (var92 == null) {
                              try {
                                 var3 = var100.getHeaderField("location");
                              } catch (MalformedURLException var18) {
                                 var10001 = false;
                                 break label351;
                              } catch (IOException var19) {
                                 var10001 = false;
                                 break label352;
                              } catch (Exception var20) {
                                 var10001 = false;
                                 break label343;
                              }
                           }

                           if (var3 == null) {
                              return null;
                           }

                           var92 = var3;

                           label338: {
                              try {
                                 if (StringsKt.startsWith$default(var3, "http://", false, 2, (Object)null)) {
                                    break label338;
                                 }
                              } catch (MalformedURLException var15) {
                                 var10001 = false;
                                 break label351;
                              } catch (IOException var16) {
                                 var10001 = false;
                                 break label352;
                              } catch (Exception var17) {
                                 var10001 = false;
                                 break label343;
                              }

                              var92 = var3;

                              try {
                                 if (!StringsKt.startsWith$default(var3, "https://", false, 2, (Object)null)) {
                                    var5 = new URL(var1);
                                    var91 = new StringBuilder();
                                    var91.append(var5.getProtocol());
                                    var91.append("://");
                                    var91.append(var5.getHost());
                                    var91.append(var3);
                                    var92 = var91.toString();
                                 }
                              } catch (MalformedURLException var12) {
                                 var10001 = false;
                                 break label351;
                              } catch (IOException var13) {
                                 var10001 = false;
                                 break label352;
                              } catch (Exception var14) {
                                 var10001 = false;
                                 break label343;
                              }
                           }

                           try {
                              var83 = new StringBuilder();
                              var83.append("code:");
                              var83.append(var88);
                              var83.append("; location:");
                              var83.append(var92);
                              var83.append("; path");
                              var83.append(var1);
                              L.e(var83.toString());
                              Intrinsics.checkNotNullExpressionValue(var92, "location");
                              return this.recursiveRequest(var92, var2, var1);
                           } catch (MalformedURLException var9) {
                              var10001 = false;
                              break label351;
                           } catch (IOException var10) {
                              var10001 = false;
                              break label352;
                           } catch (Exception var11) {
                              var10001 = false;
                           }
                        }
                     } else {
                        try {
                           var81 = new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                           throw var81;
                        } catch (MalformedURLException var42) {
                           var10001 = false;
                           break label351;
                        } catch (IOException var43) {
                           var10001 = false;
                           break label352;
                        } catch (Exception var44) {
                           var10001 = false;
                        }
                     }
                  }
               } else {
                  try {
                     var81 = new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                     throw var81;
                  } catch (MalformedURLException var69) {
                     var10001 = false;
                     break label351;
                  } catch (IOException var70) {
                     var10001 = false;
                     break label352;
                  } catch (Exception var71) {
                     var10001 = false;
                  }
               }
            }

            L.w("unknow exception");
            return null;
         }

         L.w("recursiveRequest IOException");
         return null;
      }

      L.w("recursiveRequest MalformedURLException");
      return null;
   }
}
