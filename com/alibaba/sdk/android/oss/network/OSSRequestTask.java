package com.alibaba.sdk.android.oss.network;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.CRC64;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.internal.OSSRetryHandler;
import com.alibaba.sdk.android.oss.internal.OSSRetryType;
import com.alibaba.sdk.android.oss.internal.RequestMessage;
import com.alibaba.sdk.android.oss.internal.ResponseMessage;
import com.alibaba.sdk.android.oss.internal.ResponseParser;
import com.alibaba.sdk.android.oss.internal.ResponseParsers;
import com.alibaba.sdk.android.oss.model.GetObjectRequest;
import com.alibaba.sdk.android.oss.model.ListBucketsRequest;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.OSSResult;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.CheckedInputStream;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class OSSRequestTask<T extends OSSResult> implements Callable<T> {
   private OkHttpClient client;
   private ExecutionContext context;
   private int currentRetryCount = 0;
   private RequestMessage message;
   private ResponseParser<T> responseParser;
   private OSSRetryHandler retryHandler;

   public OSSRequestTask(RequestMessage var1, ResponseParser var2, ExecutionContext var3, int var4) {
      this.responseParser = var2;
      this.message = var1;
      this.context = var3;
      this.client = var3.getClient();
      this.retryHandler = new OSSRetryHandler(var4);
   }

   private ResponseMessage buildResponseMessage(RequestMessage var1, Response var2) {
      ResponseMessage var4 = new ResponseMessage();
      var4.setRequest(var1);
      var4.setResponse(var2);
      HashMap var6 = new HashMap();
      Headers var5 = var2.headers();

      for(int var3 = 0; var3 < var5.size(); ++var3) {
         var6.put(var5.name(var3), var5.value(var3));
      }

      var4.setHeaders(var6);
      var4.setStatusCode(var2.code());
      var4.setContentLength(var2.body().contentLength());
      var4.setContent(var2.body().byteStream());
      return var4;
   }

   public T call() throws Exception {
      String var5;
      StringBuilder var43;
      Object var44;
      Request var45;
      ResponseMessage var50;
      Call var56;
      ClientException var61;
      label339: {
         Exception var57;
         Call var62;
         label335: {
            Exception var10000;
            label340: {
               boolean var10001;
               try {
                  if (this.context.getApplicationContext() != null) {
                     OSSLog.logInfo(OSSUtils.buildBaseLogInfo(this.context.getApplicationContext()));
                  }
               } catch (Exception var41) {
                  var10000 = var41;
                  var10001 = false;
                  break label340;
               }

               label358: {
                  Request.Builder var6;
                  OSSRequest var8;
                  label328: {
                     try {
                        OSSLog.logDebug("[call] - ");
                        var8 = this.context.getRequest();
                        OSSUtils.ensureRequestValid(var8, this.message);
                        OSSUtils.signRequest(this.message);
                        if (this.context.getCancellationHandler().isCancelled()) {
                           break label358;
                        }

                        var6 = new Request.Builder();
                        if (var8 instanceof ListBucketsRequest) {
                           var5 = this.message.buildOSSServiceURL();
                           break label328;
                        }
                     } catch (Exception var40) {
                        var10000 = var40;
                        var10001 = false;
                        break label340;
                     }

                     try {
                        var5 = this.message.buildCanonicalURL();
                     } catch (Exception var39) {
                        var10000 = var39;
                        var10001 = false;
                        break label340;
                     }
                  }

                  Iterator var42;
                  try {
                     var6 = var6.url(var5);
                     var42 = this.message.getHeaders().keySet().iterator();
                  } catch (Exception var37) {
                     var10000 = var37;
                     var10001 = false;
                     break label340;
                  }

                  String var7;
                  while(true) {
                     try {
                        if (!var42.hasNext()) {
                           break;
                        }

                        var7 = (String)var42.next();
                        var6 = var6.addHeader(var7, (String)this.message.getHeaders().get(var7));
                     } catch (Exception var38) {
                        var10000 = var38;
                        var10001 = false;
                        break label340;
                     }
                  }

                  int var1;
                  String var9;
                  try {
                     var9 = (String)this.message.getHeaders().get("Content-Type");
                     var43 = new StringBuilder();
                     var43.append("request method = ");
                     var43.append(this.message.getMethod());
                     OSSLog.logDebug(var43.toString());
                     var1 = null.$SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[this.message.getMethod().ordinal()];
                  } catch (Exception var36) {
                     var10000 = var36;
                     var10001 = false;
                     break label340;
                  }

                  Request.Builder var51;
                  if (var1 != 1 && var1 != 2) {
                     if (var1 != 3) {
                        if (var1 != 4) {
                           if (var1 != 5) {
                              var51 = var6;
                           } else {
                              try {
                                 var51 = var6.delete();
                              } catch (Exception var31) {
                                 var10000 = var31;
                                 var10001 = false;
                                 break label340;
                              }
                           }
                        } else {
                           try {
                              var51 = var6.head();
                           } catch (Exception var30) {
                              var10000 = var30;
                              var10001 = false;
                              break label340;
                           }
                        }
                     } else {
                        try {
                           var51 = var6.get();
                        } catch (Exception var29) {
                           var10000 = var29;
                           var10001 = false;
                           break label340;
                        }
                     }
                  } else {
                     boolean var4;
                     if (var9 != null) {
                        var4 = true;
                     } else {
                        var4 = false;
                     }

                     long var2;
                     label344: {
                        label345: {
                           label294: {
                              label346: {
                                 try {
                                    OSSUtils.assertTrue(var4, "Content type can't be null when upload!");
                                    if (this.message.getUploadData() != null) {
                                       var44 = new ByteArrayInputStream(this.message.getUploadData());
                                       var2 = (long)this.message.getUploadData().length;
                                       break label346;
                                    }
                                 } catch (Exception var34) {
                                    var10000 = var34;
                                    var10001 = false;
                                    break label340;
                                 }

                                 try {
                                    if (this.message.getUploadFilePath() != null) {
                                       File var46 = new File(this.message.getUploadFilePath());
                                       var44 = new FileInputStream(var46);
                                       var2 = var46.length();
                                       break label294;
                                    }
                                 } catch (Exception var35) {
                                    var10000 = var35;
                                    var10001 = false;
                                    break label340;
                                 }

                                 try {
                                    if (this.message.getContent() == null) {
                                       break label345;
                                    }

                                    var44 = this.message.getContent();
                                    var2 = this.message.getContentLength();
                                 } catch (Exception var33) {
                                    var10000 = var33;
                                    var10001 = false;
                                    break label340;
                                 }
                              }

                              var7 = null;
                              break label344;
                           }

                           if (var2 <= 0L) {
                              try {
                                 ClientException var47 = new ClientException("the length of file is 0!");
                                 throw var47;
                              } catch (Exception var16) {
                                 var10000 = var16;
                                 var10001 = false;
                                 break label340;
                              }
                           }

                           var7 = null;
                           break label344;
                        }

                        try {
                           var7 = this.message.getStringBody();
                        } catch (Exception var28) {
                           var10000 = var28;
                           var10001 = false;
                           break label340;
                        }

                        var2 = 0L;
                        var44 = null;
                     }

                     if (var44 != null) {
                        Object var52 = var44;

                        try {
                           if (this.message.isCheckCRC64()) {
                              CRC64 var10 = new CRC64();
                              var52 = new CheckedInputStream((InputStream)var44, var10);
                           }
                        } catch (Exception var32) {
                           var10000 = var32;
                           var10001 = false;
                           break label340;
                        }

                        try {
                           this.message.setContent((InputStream)var52);
                           this.message.setContentLength(var2);
                           var51 = var6.method(this.message.getMethod().toString(), NetworkProgressHelper.addProgressRequestBody((InputStream)var52, var2, var9, this.context));
                        } catch (Exception var27) {
                           var10000 = var27;
                           var10001 = false;
                           break label340;
                        }
                     } else if (var7 != null) {
                        try {
                           var51 = var6.method(this.message.getMethod().toString(), RequestBody.create(MediaType.parse(var9), var7.getBytes("UTF-8")));
                        } catch (Exception var26) {
                           var10000 = var26;
                           var10001 = false;
                           break label340;
                        }
                     } else {
                        try {
                           var51 = var6.method(this.message.getMethod().toString(), RequestBody.create((MediaType)null, new byte[0]));
                        } catch (Exception var25) {
                           var10000 = var25;
                           var10001 = false;
                           break label340;
                        }
                     }
                  }

                  try {
                     var45 = var51.build();
                  } catch (Exception var24) {
                     var10000 = var24;
                     var10001 = false;
                     break label340;
                  }

                  label245: {
                     label244: {
                        try {
                           if (var8 instanceof GetObjectRequest) {
                              this.client = NetworkProgressHelper.addProgressResponseListener(this.client, this.context);
                              OSSLog.logDebug("getObject");
                           }
                        } catch (Exception var23) {
                           var10000 = var23;
                           var10001 = false;
                           break label244;
                        }

                        try {
                           var62 = this.client.newCall(var45);
                           break label245;
                        } catch (Exception var22) {
                           var10000 = var22;
                           var10001 = false;
                        }
                     }

                     var57 = var10000;
                     var62 = null;
                     break label335;
                  }

                  label348: {
                     Response var49;
                     label235: {
                        Iterator var11;
                        StringBuilder var55;
                        Map var58;
                        try {
                           this.context.getCancellationHandler().setCall(var62);
                           var49 = var62.execute();
                           if (!OSSLog.isEnableLog()) {
                              break label235;
                           }

                           var58 = var49.headers().toMultimap();
                           var55 = new StringBuilder();
                           var55.append("response:---------------------\n");
                           StringBuilder var59 = new StringBuilder();
                           var59.append("response code: ");
                           var59.append(var49.code());
                           var59.append(" for url: ");
                           var59.append(var45.url());
                           var59.append("\n");
                           var55.append(var59.toString());
                           var11 = var58.keySet().iterator();
                        } catch (Exception var20) {
                           var10000 = var20;
                           var10001 = false;
                           break label348;
                        }

                        while(true) {
                           try {
                              if (var11.hasNext()) {
                                 String var60 = (String)var11.next();
                                 StringBuilder var12 = new StringBuilder();
                                 var12.append("responseHeader [");
                                 var12.append(var60);
                                 var12.append("]: ");
                                 var55.append(var12.toString());
                                 var12 = new StringBuilder();
                                 var12.append((String)((List)var58.get(var60)).get(0));
                                 var12.append("\n");
                                 var55.append(var12.toString());
                                 continue;
                              }
                           } catch (Exception var21) {
                              var10000 = var21;
                              var10001 = false;
                              break label348;
                           }

                           try {
                              OSSLog.logDebug(var55.toString());
                              break;
                           } catch (Exception var19) {
                              var10000 = var19;
                              var10001 = false;
                              break label348;
                           }
                        }
                     }

                     try {
                        var50 = this.buildResponseMessage(this.message, var49);
                     } catch (Exception var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label348;
                     }

                     var61 = null;
                     var56 = var62;
                     break label339;
                  }

                  var57 = var10000;
                  break label335;
               }

               try {
                  InterruptedIOException var65 = new InterruptedIOException("This task is cancelled!");
                  throw var65;
               } catch (Exception var17) {
                  var10000 = var17;
                  var10001 = false;
               }
            }

            var57 = var10000;
            var62 = null;
            var45 = null;
         }

         StringBuilder var53 = new StringBuilder();
         var53.append("Encounter local execpiton: ");
         var53.append(var57.toString());
         OSSLog.logError(var53.toString());
         if (OSSLog.isEnableLog()) {
            var57.printStackTrace();
         }

         var61 = new ClientException(var57.getMessage(), var57);
         var50 = null;
         var56 = var62;
      }

      if (var61 == null && (var50.getStatusCode() == 203 || var50.getStatusCode() >= 300)) {
         var44 = ResponseParsers.parseResponseErrorXML(var50, var45.method().equals("HEAD"));
      } else {
         var44 = var61;
         if (var61 == null) {
            try {
               OSSResult var64 = this.responseParser.parse(var50);
               if (this.context.getCompletedCallback() != null) {
                  this.context.getCompletedCallback().onSuccess(this.context.getRequest(), var64);
               }

               return var64;
            } catch (IOException var15) {
               var44 = new ClientException(var15.getMessage(), var15);
            }
         }
      }

      Object var48;
      label359: {
         if (var56 == null || !var56.isCanceled()) {
            var48 = var44;
            if (!this.context.getCancellationHandler().isCancelled()) {
               break label359;
            }
         }

         var48 = new ClientException("Task is cancelled!", ((Exception)var44).getCause(), true);
      }

      OSSRetryType var63 = this.retryHandler.shouldRetry((Exception)var48, this.currentRetryCount);
      var43 = new StringBuilder();
      var43.append("[run] - retry, retry type: ");
      var43.append(var63);
      OSSLog.logError(var43.toString());
      if (var63 == OSSRetryType.OSSRetryTypeShouldRetry) {
         ++this.currentRetryCount;
         if (this.context.getRetryCallback() != null) {
            this.context.getRetryCallback().onRetryCallback();
         }

         try {
            Thread.sleep(this.retryHandler.timeInterval(this.currentRetryCount, var63));
         } catch (InterruptedException var13) {
            Thread.currentThread().interrupt();
            var13.printStackTrace();
         }

         return this.call();
      } else if (var63 == OSSRetryType.OSSRetryTypeShouldFixedTimeSkewedAndRetry) {
         if (var50 != null) {
            var5 = (String)var50.getHeaders().get("Date");

            try {
               DateUtil.setCurrentServerTime(DateUtil.parseRfc822Date(var5).getTime());
               this.message.getHeaders().put("Date", var5);
            } catch (Exception var14) {
               StringBuilder var54 = new StringBuilder();
               var54.append("[error] - synchronize time, reponseDate:");
               var54.append(var5);
               OSSLog.logError(var54.toString());
            }
         }

         ++this.currentRetryCount;
         if (this.context.getRetryCallback() != null) {
            this.context.getRetryCallback().onRetryCallback();
         }

         return this.call();
      } else {
         if (var48 instanceof ClientException) {
            if (this.context.getCompletedCallback() != null) {
               this.context.getCompletedCallback().onFailure(this.context.getRequest(), (ClientException)var48, (ServiceException)null);
            }
         } else if (this.context.getCompletedCallback() != null) {
            this.context.getCompletedCallback().onFailure(this.context.getRequest(), (ClientException)null, (ServiceException)var48);
         }

         throw (Exception)var48;
      }
   }
}
