package io.sentry.transport;

import io.sentry.ILogger;
import io.sentry.RequestDetails;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URLConnection;
import java.net.Proxy.Type;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

final class HttpConnection {
   private static final Charset UTF_8 = Charset.forName("UTF-8");
   private final SentryOptions options;
   private final Proxy proxy;
   private final RateLimiter rateLimiter;
   private final RequestDetails requestDetails;

   HttpConnection(SentryOptions var1, RequestDetails var2, AuthenticatorWrapper var3, RateLimiter var4) {
      this.requestDetails = var2;
      this.options = var1;
      this.rateLimiter = var4;
      Proxy var6 = this.resolveProxy(var1.getProxy());
      this.proxy = var6;
      if (var6 != null && var1.getProxy() != null) {
         String var7 = var1.getProxy().getUser();
         String var5 = var1.getProxy().getPass();
         if (var7 != null && var5 != null) {
            var3.setDefault(new ProxyAuthenticator(var7, var5));
         }
      }

   }

   public HttpConnection(SentryOptions var1, RequestDetails var2, RateLimiter var3) {
      this(var1, var2, AuthenticatorWrapper.getInstance(), var3);
   }

   private void closeAndDisconnect(HttpURLConnection var1) {
      try {
         var1.getInputStream().close();
      } catch (IOException var5) {
      } finally {
         var1.disconnect();
      }

   }

   private HttpURLConnection createConnection() throws IOException {
      HttpURLConnection var2 = this.open();
      Iterator var4 = this.requestDetails.getHeaders().entrySet().iterator();

      while(var4.hasNext()) {
         Map.Entry var3 = (Map.Entry)var4.next();
         var2.setRequestProperty((String)var3.getKey(), (String)var3.getValue());
      }

      var2.setRequestMethod("POST");
      var2.setDoOutput(true);
      var2.setRequestProperty("Content-Encoding", "gzip");
      var2.setRequestProperty("Content-Type", "application/x-sentry-envelope");
      var2.setRequestProperty("Accept", "application/json");
      var2.setRequestProperty("Connection", "close");
      var2.setConnectTimeout(this.options.getConnectionTimeoutMillis());
      var2.setReadTimeout(this.options.getReadTimeoutMillis());
      HostnameVerifier var5 = this.options.getHostnameVerifier();
      boolean var1 = var2 instanceof HttpsURLConnection;
      if (var1 && var5 != null) {
         ((HttpsURLConnection)var2).setHostnameVerifier(var5);
      }

      SSLSocketFactory var6 = this.options.getSslSocketFactory();
      if (var1 && var6 != null) {
         ((HttpsURLConnection)var2).setSSLSocketFactory(var6);
      }

      var2.connect();
      return var2;
   }

   private String getErrorMessageFromStream(HttpURLConnection var1) {
      boolean var10001;
      InputStream var186;
      try {
         var186 = var1.getErrorStream();
      } catch (IOException var185) {
         var10001 = false;
         return "Failed to obtain error message while analyzing send failure.";
      }

      String var189;
      label1286: {
         Throwable var10000;
         Throwable var188;
         label1287: {
            BufferedReader var3;
            try {
               InputStreamReader var4 = new InputStreamReader(var186, UTF_8);
               var3 = new BufferedReader(var4);
            } catch (Throwable var184) {
               var10000 = var184;
               var10001 = false;
               break label1287;
            }

            label1288: {
               label1289: {
                  StringBuilder var5;
                  try {
                     var5 = new StringBuilder();
                  } catch (Throwable var183) {
                     var10000 = var183;
                     var10001 = false;
                     break label1289;
                  }

                  boolean var2 = true;

                  while(true) {
                     try {
                        var189 = var3.readLine();
                     } catch (Throwable var181) {
                        var10000 = var181;
                        var10001 = false;
                        break;
                     }

                     if (var189 == null) {
                        try {
                           var189 = var5.toString();
                           break label1288;
                        } catch (Throwable var179) {
                           var10000 = var179;
                           var10001 = false;
                           break;
                        }
                     }

                     if (!var2) {
                        try {
                           var5.append("\n");
                        } catch (Throwable var180) {
                           var10000 = var180;
                           var10001 = false;
                           break;
                        }
                     }

                     try {
                        var5.append(var189);
                     } catch (Throwable var182) {
                        var10000 = var182;
                        var10001 = false;
                        break;
                     }

                     var2 = false;
                  }
               }

               Throwable var190 = var10000;

               try {
                  var3.close();
               } catch (Throwable var177) {
                  var188 = var177;

                  label1245:
                  try {
                     var190.addSuppressed(var188);
                     break label1245;
                  } catch (Throwable var176) {
                     var10000 = var176;
                     var10001 = false;
                     break label1287;
                  }
               }

               try {
                  throw var190;
               } catch (Throwable var174) {
                  var10000 = var174;
                  var10001 = false;
                  break label1287;
               }
            }

            label1253:
            try {
               var3.close();
               break label1286;
            } catch (Throwable var178) {
               var10000 = var178;
               var10001 = false;
               break label1253;
            }
         }

         var188 = var10000;
         if (var186 != null) {
            try {
               var186.close();
            } catch (Throwable var173) {
               Throwable var187 = var173;

               label1232:
               try {
                  var188.addSuppressed(var187);
                  break label1232;
               } catch (IOException var172) {
                  var10001 = false;
                  return "Failed to obtain error message while analyzing send failure.";
               }
            }
         }

         try {
            throw var188;
         } catch (IOException var171) {
            var10001 = false;
            return "Failed to obtain error message while analyzing send failure.";
         }
      }

      if (var186 == null) {
         return var189;
      } else {
         try {
            var186.close();
            return var189;
         } catch (IOException var175) {
            var10001 = false;
            return "Failed to obtain error message while analyzing send failure.";
         }
      }
   }

   private boolean isSuccessfulResponseCode(int var1) {
      boolean var2;
      if (var1 == 200) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private TransportResult readAndLog(HttpURLConnection var1) {
      TransportResult var8;
      try {
         int var2 = var1.getResponseCode();
         this.updateRetryAfterLimits(var1, var2);
         if (this.isSuccessfulResponseCode(var2)) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Envelope sent successfully.");
            var8 = TransportResult.success();
            return var8;
         }

         this.options.getLogger().log(SentryLevel.ERROR, "Request failed, API returned %s", var2);
         if (this.options.isDebug()) {
            String var3 = this.getErrorMessageFromStream(var1);
            this.options.getLogger().log(SentryLevel.ERROR, var3);
         }

         var8 = TransportResult.error(var2);
      } catch (IOException var6) {
         this.options.getLogger().log(SentryLevel.ERROR, var6, "Error reading and logging the response stream");
         return TransportResult.error();
      } finally {
         this.closeAndDisconnect(var1);
      }

      return var8;
   }

   private Proxy resolveProxy(SentryOptions.Proxy var1) {
      Proxy var7;
      if (var1 != null) {
         String var2 = var1.getPort();
         String var4 = var1.getHost();
         if (var2 != null && var4 != null) {
            label27: {
               Proxy var9;
               try {
                  InetSocketAddress var10 = new InetSocketAddress(var4, Integer.parseInt(var2));
                  var9 = new Proxy(Type.HTTP, var10);
               } catch (NumberFormatException var6) {
                  ILogger var8 = this.options.getLogger();
                  SentryLevel var5 = SentryLevel.ERROR;
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Failed to parse Sentry Proxy port: ");
                  var3.append(var1.getPort());
                  var3.append(". Proxy is ignored");
                  var8.log(var5, var6, var3.toString());
                  break label27;
               }

               var7 = var9;
               return var7;
            }
         }
      }

      var7 = null;
      return var7;
   }

   Proxy getProxy() {
      return this.proxy;
   }

   HttpURLConnection open() throws IOException {
      URLConnection var1;
      if (this.proxy == null) {
         var1 = this.requestDetails.getUrl().openConnection();
      } else {
         var1 = this.requestDetails.getUrl().openConnection(this.proxy);
      }

      return (HttpURLConnection)var1;
   }

   public TransportResult send(SentryEnvelope var1) throws IOException {
      HttpURLConnection var2 = this.createConnection();

      Throwable var162;
      Throwable var10000;
      label1066: {
         OutputStream var3;
         boolean var10001;
         try {
            var3 = var2.getOutputStream();
         } catch (Throwable var161) {
            var10000 = var161;
            var10001 = false;
            break label1066;
         }

         label1067: {
            label1068: {
               GZIPOutputStream var4;
               try {
                  var4 = new GZIPOutputStream(var3);
               } catch (Throwable var160) {
                  var10000 = var160;
                  var10001 = false;
                  break label1068;
               }

               try {
                  this.options.getSerializer().serialize((SentryEnvelope)var1, (OutputStream)var4);
               } catch (Throwable var159) {
                  var162 = var159;

                  try {
                     var4.close();
                  } catch (Throwable var157) {
                     Throwable var164 = var157;

                     label1041:
                     try {
                        var162.addSuppressed(var164);
                        break label1041;
                     } catch (Throwable var156) {
                        var10000 = var156;
                        var10001 = false;
                        break label1068;
                     }
                  }

                  try {
                     throw var162;
                  } catch (Throwable var154) {
                     var10000 = var154;
                     var10001 = false;
                     break label1068;
                  }
               }

               label1049:
               try {
                  var4.close();
                  break label1067;
               } catch (Throwable var158) {
                  var10000 = var158;
                  var10001 = false;
                  break label1049;
               }
            }

            var162 = var10000;
            if (var3 != null) {
               try {
                  var3.close();
               } catch (Throwable var153) {
                  Throwable var163 = var153;

                  label1028:
                  try {
                     var162.addSuppressed(var163);
                     break label1028;
                  } catch (Throwable var152) {
                     var10000 = var152;
                     var10001 = false;
                     break label1066;
                  }
               }
            }

            try {
               throw var162;
            } catch (Throwable var151) {
               var10000 = var151;
               var10001 = false;
               break label1066;
            }
         }

         if (var3 == null) {
            return this.readAndLog(var2);
         }

         label1037:
         try {
            var3.close();
            return this.readAndLog(var2);
         } catch (Throwable var155) {
            var10000 = var155;
            var10001 = false;
            break label1037;
         }
      }

      var162 = var10000;
      boolean var17 = false;

      try {
         var17 = true;
         this.options.getLogger().log(SentryLevel.ERROR, var162, "An exception occurred while submitting the envelope to the Sentry server.");
         var17 = false;
      } finally {
         if (var17) {
            this.readAndLog(var2);
         }
      }

      return this.readAndLog(var2);
   }

   public void updateRetryAfterLimits(HttpURLConnection var1, int var2) {
      String var3 = var1.getHeaderField("Retry-After");
      String var4 = var1.getHeaderField("X-Sentry-Rate-Limits");
      this.rateLimiter.updateRetryAfterLimits(var4, var3, var2);
   }
}
