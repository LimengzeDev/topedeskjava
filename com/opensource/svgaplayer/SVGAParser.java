package com.opensource.svgaplayer;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.http.HttpResponseCache;
import android.os.Handler;
import android.os.Looper;
import com.opensource.svgaplayer.proto.MovieEntity;
import com.opensource.svgaplayer.utils.log.LogUtils;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.json.JSONObject;

@Metadata(
   d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 52\u00020\u0001:\u0003567B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J \u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0018\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u001a\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J*\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u001c\u001a\u00020\u001dJ \u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0018\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0012\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020%H\u0002J\u000e\u0010'\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u0003J\u001a\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020*2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u001a\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J,\u0010.\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0007J\u001a\u0010.\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u001a\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u0012\u00100\u001a\u0004\u0018\u00010%2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0016\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\rJ\u0018\u00104\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"},
   d2 = {"Lcom/opensource/svgaplayer/SVGAParser;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "fileDownloader", "Lcom/opensource/svgaplayer/SVGAParser$FileDownloader;", "getFileDownloader", "()Lcom/opensource/svgaplayer/SVGAParser$FileDownloader;", "setFileDownloader", "(Lcom/opensource/svgaplayer/SVGAParser$FileDownloader;)V", "mContext", "mFrameHeight", "", "mFrameWidth", "_decodeFromCacheKey", "", "cacheKey", "", "callback", "Lcom/opensource/svgaplayer/SVGAParser$ParseCompletion;", "_decodeFromInputStream", "inputStream", "Ljava/io/InputStream;", "decodeFromAssets", "name", "decodeFromCacheKey", "decodeFromInputStream", "closeInputStream", "", "decodeFromURL", "Lkotlin/Function0;", "url", "Ljava/net/URL;", "doError", "error", "inflate", "", "byteArray", "init", "invokeCompleteCallback", "videoItem", "Lcom/opensource/svgaplayer/SVGAVideoEntity;", "invokeErrorCallback", "e", "Ljava/lang/Exception;", "parse", "assetsName", "readAsBytes", "setFrameSize", "frameWidth", "frameHeight", "unzip", "Companion", "FileDownloader", "ParseCompletion", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SVGAParser {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String TAG = "SVGAParser";
   private static SVGAParser mShareParser = new SVGAParser((Context)null);
   private static final AtomicInteger threadNum = new AtomicInteger(0);
   private static ExecutorService threadPoolExecutor;
   private FileDownloader fileDownloader;
   private Context mContext;
   private volatile int mFrameHeight;
   private volatile int mFrameWidth;

   // $FF: synthetic method
   public static void $r8$lambda$6Sd2tlS_watJ_0gJnZGF4pdXHa0/* $FF was: $r8$lambda$6Sd2tlS-watJ-0gJnZGF4pdXHa0*/(String var0, byte[] var1) {
      _decodeFromInputStream$lambda-12$lambda-11$lambda-9(var0, var1);
   }

   // $FF: synthetic method
   public static Thread $r8$lambda$AMu0kOTss3VHFZzhCQrgedW8mck(Runnable var0) {
      return threadPoolExecutor$lambda-34(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$Cea8sIfEGJV27Ipl9liK1r3FzRk(SVGAParser var0, String var1, ParseCompletion var2) {
      decodeFromAssets$lambda-1(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$IVIzt22haP22P4f_pcLufVNRhNk/* $FF was: $r8$lambda$IVIzt22haP22P4f-pcLufVNRhNk*/(SVGAParser var0, InputStream var1, ParseCompletion var2, boolean var3, String var4) {
      decodeFromInputStream$lambda-17(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static void $r8$lambda$VkZBAOMeDw_W2eJGqoHYVNmPcm8/* $FF was: $r8$lambda$VkZBAOMeDw-W2eJGqoHYVNmPcm8*/(ParseCompletion var0) {
      invokeErrorCallback$lambda-19(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$aIjLwUdi5mne5Y5he20v1BhnSvs(SVGAParser var0, InputStream var1, ParseCompletion var2, String var3) {
      _decodeFromInputStream$lambda-12(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static void $r8$lambda$mNYbZ5lWkwGuqPRvrGLpfk38_Wg(SVGAParser var0, String var1, ParseCompletion var2) {
      decodeFromURL$lambda-2(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$mjptky8MCvwKYWXKO_JwdS5UX3U/* $FF was: $r8$lambda$mjptky8MCvwKYWXKO-JwdS5UX3U*/(ParseCompletion var0, SVGAVideoEntity var1) {
      invokeCompleteCallback$lambda-18(var0, var1);
   }

   static {
      threadPoolExecutor = Executors.newCachedThreadPool(SVGAParser$$ExternalSyntheticLambda7.INSTANCE);
   }

   public SVGAParser(Context var1) {
      Context var2;
      if (var1 != null) {
         var2 = var1.getApplicationContext();
      } else {
         var2 = null;
      }

      this.mContext = var2;
      SVGACache.INSTANCE.onCreate(var1);
      this.fileDownloader = new FileDownloader();
   }

   private static final void _decodeFromInputStream$lambda_12/* $FF was: _decodeFromInputStream$lambda-12*/(SVGAParser param0, InputStream param1, ParseCompletion param2, String param3) {
      // $FF: Couldn't be decompiled
   }

   private static final void _decodeFromInputStream$lambda_12$lambda_11$lambda_9/* $FF was: _decodeFromInputStream$lambda-12$lambda-11$lambda-9*/(String var0, byte[] var1) {
      Intrinsics.checkNotNullParameter(var0, "$cacheKey");
      Intrinsics.checkNotNullParameter(var1, "$bytes");
      File var2 = SVGACache.INSTANCE.buildSvgaFile(var0);

      Exception var10000;
      label40: {
         boolean var10001;
         File var6;
         label34: {
            label33: {
               try {
                  if (var2.exists() ^ true) {
                     break label33;
                  }
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label40;
               }

               var6 = null;
               break label34;
            }

            var6 = var2;
         }

         if (var6 != null) {
            try {
               var6.createNewFile();
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label40;
            }
         }

         try {
            FileOutputStream var8 = new FileOutputStream(var2);
            var8.write(var1);
            return;
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      Exception var7 = var10000;
      LogUtils.INSTANCE.error("SVGAParser", "create cache file fail.", (Throwable)var7);
      var2.delete();
   }

   private static final void decodeFromAssets$lambda_1/* $FF was: decodeFromAssets$lambda-1*/(SVGAParser var0, String var1, ParseCompletion var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$name");
      Context var3 = var0.mContext;
      if (var3 != null) {
         AssetManager var6 = var3.getAssets();
         if (var6 != null) {
            InputStream var4 = var6.open(var1);
            if (var4 != null) {
               SVGACache var5 = SVGACache.INSTANCE;
               StringBuilder var7 = new StringBuilder();
               var7.append("file:///assets/");
               var7.append(var1);
               var0.decodeFromInputStream(var4, var5.buildCacheKey(var7.toString()), var2, true);
            }
         }
      }

   }

   private final void decodeFromCacheKey(String var1, ParseCompletion var2) {
      LogUtils.INSTANCE.info("SVGAParser", "================ decode from cache ================");
      LogUtils var6 = LogUtils.INSTANCE;
      StringBuilder var5 = new StringBuilder();
      var5.append("decodeFromCacheKey called with cacheKey : ");
      var5.append(var1);
      var6.debug("SVGAParser", var5.toString());
      if (this.mContext == null) {
         LogUtils.INSTANCE.error("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
      } else {
         Exception var10000;
         label1899: {
            boolean var4;
            File var263;
            File var265;
            boolean var10001;
            try {
               var265 = SVGACache.INSTANCE.buildCacheDir(var1);
               var263 = new File(var265, "movie.binary");
               var4 = var263.isFile();
            } catch (Exception var262) {
               var10000 = var262;
               var10001 = false;
               break label1899;
            }

            if (!var4) {
               var263 = null;
            }

            Throwable var8;
            FileInputStream var266;
            Closeable var267;
            Exception var268;
            Unit var269;
            FileInputStream var272;
            if (var263 != null) {
               label1898: {
                  label1891: {
                     try {
                        LogUtils.INSTANCE.info("SVGAParser", "binary change to entity");
                        var266 = new FileInputStream(var263);
                        var267 = (Closeable)var266;
                     } catch (Exception var261) {
                        var10000 = var261;
                        var10001 = false;
                        break label1891;
                     }

                     try {
                        var272 = (FileInputStream)var267;
                        LogUtils.INSTANCE.info("SVGAParser", "binary change to entity success");
                        Object var273 = MovieEntity.ADAPTER.decode((InputStream)var272);
                        Intrinsics.checkNotNullExpressionValue(var273, "ADAPTER.decode(it)");
                        SVGAVideoEntity var7 = new SVGAVideoEntity((MovieEntity)var273, var265, this.mFrameWidth, this.mFrameHeight);
                        this.invokeCompleteCallback(var7, var2);
                        var269 = Unit.INSTANCE;
                     } catch (Throwable var260) {
                        var8 = var260;

                        try {
                           throw var8;
                        } finally {
                           try {
                              CloseableKt.closeFinally(var267, var8);
                           } catch (Exception var248) {
                              var10000 = var248;
                              var10001 = false;
                              break label1891;
                           }
                        }
                     }

                     try {
                        CloseableKt.closeFinally(var267, (Throwable)null);
                        break label1898;
                     } catch (Exception var259) {
                        var10000 = var259;
                        var10001 = false;
                     }
                  }

                  var268 = var10000;

                  try {
                     LogUtils.INSTANCE.error("SVGAParser", "binary change to entity fail", (Throwable)var268);
                     var265.delete();
                     var263.delete();
                     throw var268;
                  } catch (Exception var247) {
                     var10000 = var247;
                     var10001 = false;
                     break label1899;
                  }
               }
            }

            try {
               var263 = new File(var265, "movie.spec");
               var4 = var263.isFile();
            } catch (Exception var258) {
               var10000 = var258;
               var10001 = false;
               break label1899;
            }

            if (!var4) {
               var263 = null;
            }

            if (var263 == null) {
               return;
            }

            label1892: {
               try {
                  LogUtils.INSTANCE.info("SVGAParser", "spec change to entity");
                  var266 = new FileInputStream(var263);
                  var267 = (Closeable)var266;
               } catch (Exception var251) {
                  var10000 = var251;
                  var10001 = false;
                  break label1892;
               }

               label1893: {
                  Throwable var278;
                  label1894: {
                     Closeable var271;
                     try {
                        var272 = (FileInputStream)var267;
                        ByteArrayOutputStream var270 = new ByteArrayOutputStream();
                        var271 = (Closeable)var270;
                     } catch (Throwable var257) {
                        var278 = var257;
                        var10001 = false;
                        break label1894;
                     }

                     label1895: {
                        label1851: {
                           ByteArrayOutputStream var9;
                           byte[] var10;
                           try {
                              var9 = (ByteArrayOutputStream)var271;
                              var10 = new byte[2048];
                           } catch (Throwable var256) {
                              var278 = var256;
                              var10001 = false;
                              break label1851;
                           }

                           while(true) {
                              int var3;
                              try {
                                 var3 = var272.read(var10, 0, 2048);
                              } catch (Throwable var254) {
                                 var278 = var254;
                                 var10001 = false;
                                 break;
                              }

                              if (var3 == -1) {
                                 try {
                                    String var274 = var9.toString();
                                    JSONObject var275 = new JSONObject(var274);
                                    LogUtils.INSTANCE.info("SVGAParser", "spec change to entity success");
                                    SVGAVideoEntity var276 = new SVGAVideoEntity(var275, var265, this.mFrameWidth, this.mFrameHeight);
                                    this.invokeCompleteCallback(var276, var2);
                                    Unit var277 = Unit.INSTANCE;
                                    break label1895;
                                 } catch (Throwable var253) {
                                    var278 = var253;
                                    var10001 = false;
                                    break;
                                 }
                              }

                              try {
                                 var9.write(var10, 0, var3);
                              } catch (Throwable var255) {
                                 var278 = var255;
                                 var10001 = false;
                                 break;
                              }
                           }
                        }

                        var8 = var278;

                        try {
                           throw var8;
                        } finally {
                           try {
                              CloseableKt.closeFinally(var271, var8);
                           } catch (Throwable var245) {
                              var278 = var245;
                              var10001 = false;
                              break label1894;
                           }
                        }
                     }

                     label1838:
                     try {
                        CloseableKt.closeFinally(var271, (Throwable)null);
                        var269 = Unit.INSTANCE;
                        break label1893;
                     } catch (Throwable var252) {
                        var278 = var252;
                        var10001 = false;
                        break label1838;
                     }
                  }

                  var8 = var278;

                  try {
                     throw var8;
                  } finally {
                     try {
                        CloseableKt.closeFinally(var267, var8);
                     } catch (Exception var243) {
                        var10000 = var243;
                        var10001 = false;
                        break label1892;
                     }
                  }
               }

               try {
                  CloseableKt.closeFinally(var267, (Throwable)null);
                  return;
               } catch (Exception var250) {
                  var10000 = var250;
                  var10001 = false;
               }
            }

            var268 = var10000;

            try {
               LogUtils.INSTANCE.error("SVGAParser", "spec change to entity fail", (Throwable)var268);
               var265.delete();
               var263.delete();
               throw var268;
            } catch (Exception var242) {
               var10000 = var242;
               var10001 = false;
            }
         }

         Exception var264 = var10000;
         this.invokeErrorCallback(var264, var2);
      }
   }

   // $FF: synthetic method
   public static void decodeFromInputStream$default(SVGAParser var0, InputStream var1, String var2, ParseCompletion var3, boolean var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = false;
      }

      var0.decodeFromInputStream(var1, var2, var3, var4);
   }

   private static final void decodeFromInputStream$lambda_17/* $FF was: decodeFromInputStream$lambda-17*/(SVGAParser param0, InputStream param1, ParseCompletion param2, boolean param3, String param4) {
      // $FF: Couldn't be decompiled
   }

   private static final void decodeFromURL$lambda_2/* $FF was: decodeFromURL$lambda-2*/(SVGAParser var0, String var1, ParseCompletion var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$cacheKey");
      if (SVGACache.INSTANCE.isDefaultCache()) {
         var0.decodeFromCacheKey(var1, var2);
      } else {
         var0._decodeFromCacheKey(var1, var2);
      }

   }

   private final byte[] inflate(byte[] var1) {
      Inflater var3 = new Inflater();
      var3.setInput(var1, 0, var1.length);
      byte[] var5 = new byte[2048];
      Closeable var36 = (Closeable)(new ByteArrayOutputStream());

      byte[] var37;
      label229: {
         Throwable var10000;
         label224: {
            ByteArrayOutputStream var4;
            boolean var10001;
            try {
               var4 = (ByteArrayOutputStream)var36;
            } catch (Throwable var35) {
               var10000 = var35;
               var10001 = false;
               break label224;
            }

            while(true) {
               int var2;
               try {
                  var2 = var3.inflate(var5, 0, 2048);
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break;
               }

               if (var2 <= 0) {
                  try {
                     var3.end();
                     var37 = var4.toByteArray();
                     break label229;
                  } catch (Throwable var32) {
                     var10000 = var32;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  var4.write(var5, 0, var2);
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var38 = var10000;

         try {
            throw var38;
         } finally {
            CloseableKt.closeFinally(var36, var38);
         }
      }

      CloseableKt.closeFinally(var36, (Throwable)null);
      return var37;
   }

   private final void invokeCompleteCallback(SVGAVideoEntity var1, ParseCompletion var2) {
      (new Handler(Looper.getMainLooper())).post(new SVGAParser$$ExternalSyntheticLambda1(var2, var1));
   }

   private static final void invokeCompleteCallback$lambda_18/* $FF was: invokeCompleteCallback$lambda-18*/(ParseCompletion var0, SVGAVideoEntity var1) {
      Intrinsics.checkNotNullParameter(var1, "$videoItem");
      LogUtils.INSTANCE.info("SVGAParser", "================ parser complete ================");
      if (var0 != null) {
         var0.onComplete(var1);
      }

   }

   private final void invokeErrorCallback(Exception var1, ParseCompletion var2) {
      var1.printStackTrace();
      LogUtils.INSTANCE.error("SVGAParser", "================ parser error ================");
      LogUtils.INSTANCE.error("SVGAParser", "error", (Throwable)var1);
      (new Handler(Looper.getMainLooper())).post(new SVGAParser$$ExternalSyntheticLambda0(var2));
   }

   private static final void invokeErrorCallback$lambda_19/* $FF was: invokeErrorCallback$lambda-19*/(ParseCompletion var0) {
      if (var0 != null) {
         var0.onError();
      }

   }

   // $FF: synthetic method
   public static void parse$default(SVGAParser var0, InputStream var1, String var2, ParseCompletion var3, boolean var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = false;
      }

      var0.parse(var1, var2, var3, var4);
   }

   private final byte[] readAsBytes(InputStream var1) {
      Closeable var3 = (Closeable)(new ByteArrayOutputStream());

      byte[] var36;
      label229: {
         Throwable var10000;
         label224: {
            ByteArrayOutputStream var4;
            byte[] var5;
            boolean var10001;
            try {
               var4 = (ByteArrayOutputStream)var3;
               var5 = new byte[2048];
            } catch (Throwable var35) {
               var10000 = var35;
               var10001 = false;
               break label224;
            }

            while(true) {
               int var2;
               try {
                  var2 = var1.read(var5, 0, 2048);
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break;
               }

               if (var2 <= 0) {
                  try {
                     var36 = var4.toByteArray();
                     break label229;
                  } catch (Throwable var32) {
                     var10000 = var32;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  var4.write(var5, 0, var2);
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var37 = var10000;

         try {
            throw var37;
         } finally {
            CloseableKt.closeFinally(var3, var37);
         }
      }

      CloseableKt.closeFinally(var3, (Throwable)null);
      return var36;
   }

   private static final Thread threadPoolExecutor$lambda_34/* $FF was: threadPoolExecutor$lambda-34*/(Runnable var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("SVGAParser-Thread-");
      var1.append(threadNum.getAndIncrement());
      return new Thread(var0, var1.toString());
   }

   private final void unzip(InputStream var1, String var2) {
      LogUtils.INSTANCE.info("SVGAParser", "================ unzip prepare ================");
      File var410 = SVGACache.INSTANCE.buildCacheDir(var2);
      var410.mkdirs();

      Exception var10000;
      label2644: {
         BufferedInputStream var4;
         boolean var10001;
         Closeable var408;
         try {
            var4 = new BufferedInputStream(var1);
            var408 = (Closeable)var4;
         } catch (Exception var407) {
            var10000 = var407;
            var10001 = false;
            break label2644;
         }

         label2645: {
            Throwable var422;
            label2646: {
               ZipInputStream var5;
               Closeable var411;
               try {
                  var4 = (BufferedInputStream)var408;
                  var5 = new ZipInputStream((InputStream)var4);
                  var411 = (Closeable)var5;
               } catch (Throwable var406) {
                  var422 = var406;
                  var10001 = false;
                  break label2646;
               }

               label2647: {
                  label2630: {
                     try {
                        var5 = (ZipInputStream)var411;
                     } catch (Throwable var399) {
                        var422 = var399;
                        var10001 = false;
                        break label2630;
                     }

                     label2629:
                     while(true) {
                        ZipEntry var6;
                        while(true) {
                           String var7;
                           while(true) {
                              try {
                                 var6 = var5.getNextEntry();
                              } catch (Throwable var398) {
                                 var422 = var398;
                                 var10001 = false;
                                 break label2629;
                              }

                              if (var6 == null) {
                                 try {
                                    Unit var415 = Unit.INSTANCE;
                                    break label2647;
                                 } catch (Throwable var395) {
                                    var422 = var395;
                                    var10001 = false;
                                    break label2629;
                                 }
                              }

                              try {
                                 Intrinsics.checkNotNullExpressionValue(var6, "zipInputStream.nextEntry ?: break");
                                 var7 = var6.getName();
                                 Intrinsics.checkNotNullExpressionValue(var7, "zipItem.name");
                                 if (StringsKt.contains$default((CharSequence)var7, (CharSequence)"../", false, 2, (Object)null)) {
                                    continue;
                                 }
                                 break;
                              } catch (Throwable var404) {
                                 var422 = var404;
                                 var10001 = false;
                                 break label2629;
                              }
                           }

                           try {
                              var7 = var6.getName();
                              Intrinsics.checkNotNullExpressionValue(var7, "zipItem.name");
                              if (StringsKt.contains$default((CharSequence)var7, (CharSequence)"/", false, 2, (Object)null)) {
                                 continue;
                              }
                              break;
                           } catch (Throwable var405) {
                              var422 = var405;
                              var10001 = false;
                              break label2629;
                           }
                        }

                        Closeable var417;
                        try {
                           File var418 = new File(var410, var6.getName());
                           FileOutputStream var416 = new FileOutputStream(var418);
                           var417 = (Closeable)var416;
                        } catch (Throwable var397) {
                           var422 = var397;
                           var10001 = false;
                           break;
                        }

                        label2650: {
                           label2614: {
                              byte[] var8;
                              FileOutputStream var419;
                              try {
                                 var419 = (FileOutputStream)var417;
                                 var8 = new byte[2048];
                              } catch (Throwable var403) {
                                 var422 = var403;
                                 var10001 = false;
                                 break label2614;
                              }

                              while(true) {
                                 int var3;
                                 try {
                                    var3 = var5.read(var8);
                                 } catch (Throwable var401) {
                                    var422 = var401;
                                    var10001 = false;
                                    break;
                                 }

                                 if (var3 <= 0) {
                                    try {
                                       Unit var421 = Unit.INSTANCE;
                                       break label2650;
                                    } catch (Throwable var400) {
                                       var422 = var400;
                                       var10001 = false;
                                       break;
                                    }
                                 }

                                 try {
                                    var419.write(var8, 0, var3);
                                 } catch (Throwable var402) {
                                    var422 = var402;
                                    var10001 = false;
                                    break;
                                 }
                              }
                           }

                           Throwable var420 = var422;

                           try {
                              throw var420;
                           } finally {
                              try {
                                 CloseableKt.closeFinally(var417, var420);
                              } catch (Throwable var391) {
                                 var422 = var391;
                                 var10001 = false;
                                 break;
                              }
                           }
                        }

                        try {
                           CloseableKt.closeFinally(var417, (Throwable)null);
                           LogUtils.INSTANCE.error("SVGAParser", "================ unzip complete ================");
                           var5.closeEntry();
                        } catch (Throwable var396) {
                           var422 = var396;
                           var10001 = false;
                           break;
                        }
                     }
                  }

                  Throwable var414 = var422;

                  try {
                     throw var414;
                  } finally {
                     try {
                        CloseableKt.closeFinally(var411, var414);
                     } catch (Throwable var389) {
                        var422 = var389;
                        var10001 = false;
                        break label2646;
                     }
                  }
               }

               label2590:
               try {
                  CloseableKt.closeFinally(var411, (Throwable)null);
                  Unit var413 = Unit.INSTANCE;
                  break label2645;
               } catch (Throwable var394) {
                  var422 = var394;
                  var10001 = false;
                  break label2590;
               }
            }

            Throwable var412 = var422;

            try {
               throw var412;
            } finally {
               try {
                  CloseableKt.closeFinally(var408, var412);
               } catch (Exception var387) {
                  var10000 = var387;
                  var10001 = false;
                  break label2644;
               }
            }
         }

         try {
            CloseableKt.closeFinally(var408, (Throwable)null);
            return;
         } catch (Exception var393) {
            var10000 = var393;
            var10001 = false;
         }
      }

      Exception var409 = var10000;
      LogUtils.INSTANCE.error("SVGAParser", "================ unzip error ================");
      LogUtils.INSTANCE.error("SVGAParser", "error", (Throwable)var409);
      var410.delete();
      throw var409;
   }

   public final void _decodeFromCacheKey(String param1, ParseCompletion param2) {
      // $FF: Couldn't be decompiled
   }

   public final void _decodeFromInputStream(InputStream var1, String var2, ParseCompletion var3) {
      Intrinsics.checkNotNullParameter(var1, "inputStream");
      Intrinsics.checkNotNullParameter(var2, "cacheKey");
      threadPoolExecutor.execute(new SVGAParser$$ExternalSyntheticLambda2(this, var1, var3, var2));
   }

   public final void decodeFromAssets(String var1, ParseCompletion var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      if (this.mContext == null) {
         LogUtils.INSTANCE.error("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
      } else {
         try {
            LogUtils.INSTANCE.info("SVGAParser", "================ decode from assets ================");
            ExecutorService var3 = threadPoolExecutor;
            SVGAParser$$ExternalSyntheticLambda4 var4 = new SVGAParser$$ExternalSyntheticLambda4(this, var1, var2);
            var3.execute(var4);
         } catch (Exception var5) {
            this.invokeErrorCallback(var5, var2);
         }

      }
   }

   public final void decodeFromInputStream(InputStream var1, String var2, ParseCompletion var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "inputStream");
      Intrinsics.checkNotNullParameter(var2, "cacheKey");
      if (this.mContext == null) {
         LogUtils.INSTANCE.error("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
      } else {
         LogUtils.INSTANCE.info("SVGAParser", "================ decode from input stream ================");
         threadPoolExecutor.execute(new SVGAParser$$ExternalSyntheticLambda3(this, var1, var3, var4, var2));
      }
   }

   public final Function0<Unit> decodeFromURL(URL var1, ParseCompletion var2) {
      Intrinsics.checkNotNullParameter(var1, "url");
      if (this.mContext == null) {
         LogUtils.INSTANCE.error("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
         return null;
      } else {
         LogUtils.INSTANCE.info("SVGAParser", "================ decode from url ================");
         String var3 = SVGACache.INSTANCE.buildCacheKey(var1);
         if (SVGACache.INSTANCE.isCached(var3)) {
            LogUtils.INSTANCE.info("SVGAParser", "this url cached");
            threadPoolExecutor.execute(new SVGAParser$$ExternalSyntheticLambda5(this, var3, var2));
            return null;
         } else {
            LogUtils.INSTANCE.info("SVGAParser", "no cached, prepare to download");
            return this.fileDownloader.resume(var1, (Function1)(new Function1<InputStream, Unit>(this, var3, var2) {
               final String $cacheKey;
               final ParseCompletion $callback;
               final SVGAParser this$0;

               {
                  this.this$0 = var1;
                  this.$cacheKey = var2;
                  this.$callback = var3;
               }

               public final void invoke(InputStream var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  if (SVGACache.INSTANCE.isDefaultCache()) {
                     SVGAParser.decodeFromInputStream$default(this.this$0, var1, this.$cacheKey, this.$callback, false, 8, (Object)null);
                  } else {
                     this.this$0._decodeFromInputStream(var1, this.$cacheKey, this.$callback);
                  }

               }
            }), (Function1)(new Function1<Exception, Unit>(this, var2) {
               final ParseCompletion $callback;
               final SVGAParser this$0;

               {
                  this.this$0 = var1;
                  this.$callback = var2;
               }

               public final void invoke(Exception var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.invokeErrorCallback(var1, this.$callback);
               }
            }));
         }
      }
   }

   public final void doError(String var1, ParseCompletion var2) {
      Intrinsics.checkNotNullParameter(var1, "error");
      LogUtils.INSTANCE.info("SVGAParser", var1);
      this.invokeErrorCallback(new Exception(var1), var2);
   }

   public final FileDownloader getFileDownloader() {
      return this.fileDownloader;
   }

   public final void init(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this.mContext = var1.getApplicationContext();
      SVGACache.INSTANCE.onCreate(this.mContext);
   }

   @Deprecated(
      message = "This method has been deprecated from 2.4.0.",
      replaceWith = @ReplaceWith(
   expression = "this.decodeFromInputStream(inputStream, cacheKey, callback, closeInputStream)",
   imports = {}
)
   )
   public final void parse(InputStream var1, String var2, ParseCompletion var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "inputStream");
      Intrinsics.checkNotNullParameter(var2, "cacheKey");
      this.decodeFromInputStream(var1, var2, var3, var4);
   }

   @Deprecated(
      message = "This method has been deprecated from 2.4.0.",
      replaceWith = @ReplaceWith(
   expression = "this.decodeFromAssets(assetsName, callback)",
   imports = {}
)
   )
   public final void parse(String var1, ParseCompletion var2) {
      Intrinsics.checkNotNullParameter(var1, "assetsName");
      this.decodeFromAssets(var1, var2);
   }

   @Deprecated(
      message = "This method has been deprecated from 2.4.0.",
      replaceWith = @ReplaceWith(
   expression = "this.decodeFromURL(url, callback)",
   imports = {}
)
   )
   public final void parse(URL var1, ParseCompletion var2) {
      Intrinsics.checkNotNullParameter(var1, "url");
      this.decodeFromURL(var1, var2);
   }

   public final void setFileDownloader(FileDownloader var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.fileDownloader = var1;
   }

   public final void setFrameSize(int var1, int var2) {
      this.mFrameWidth = var1;
      this.mFrameHeight = var2;
   }

   @Metadata(
      d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0015"},
      d2 = {"Lcom/opensource/svgaplayer/SVGAParser$Companion;", "", "()V", "TAG", "", "mShareParser", "Lcom/opensource/svgaplayer/SVGAParser;", "threadNum", "Ljava/util/concurrent/atomic/AtomicInteger;", "threadPoolExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getThreadPoolExecutor$view_release", "()Ljava/util/concurrent/ExecutorService;", "setThreadPoolExecutor$view_release", "(Ljava/util/concurrent/ExecutorService;)V", "setThreadPoolExecutor", "", "executor", "Ljava/util/concurrent/ThreadPoolExecutor;", "shareParser", "view_release"},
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

      public final ExecutorService getThreadPoolExecutor$view_release() {
         return SVGAParser.threadPoolExecutor;
      }

      public final void setThreadPoolExecutor(ThreadPoolExecutor var1) {
         Intrinsics.checkNotNullParameter(var1, "executor");
         this.setThreadPoolExecutor$view_release((ExecutorService)var1);
      }

      public final void setThreadPoolExecutor$view_release(ExecutorService var1) {
         SVGAParser.threadPoolExecutor = var1;
      }

      public final SVGAParser shareParser() {
         return SVGAParser.mShareParser;
      }
   }

   @Metadata(
      d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J`\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000b0\u000f2%\u0010\u0014\u001a!\u0012\u0017\u0012\u00150\u0015j\u0002`\u0016¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000b0\u000fH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0018"},
      d2 = {"Lcom/opensource/svgaplayer/SVGAParser$FileDownloader;", "", "()V", "noCache", "", "getNoCache", "()Z", "setNoCache", "(Z)V", "resume", "Lkotlin/Function0;", "", "url", "Ljava/net/URL;", "complete", "Lkotlin/Function1;", "Ljava/io/InputStream;", "Lkotlin/ParameterName;", "name", "inputStream", "failure", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static class FileDownloader {
      private boolean noCache;

      // $FF: synthetic method
      public static void $r8$lambda$2ofIh8xzK3EHGYFNRMkuSWEPAFo(FileDownloader var0, URL var1, Function1 var2, Ref.BooleanRef var3, Function1 var4) {
         resume$lambda-4(var0, var1, var2, var3, var4);
      }

      private static final void resume$lambda_4/* $FF was: resume$lambda-4*/(FileDownloader var0, URL var1, Function1 var2, Ref.BooleanRef var3, Function1 var4) {
         Intrinsics.checkNotNullParameter(var0, "this$0");
         Intrinsics.checkNotNullParameter(var1, "$url");
         Intrinsics.checkNotNullParameter(var2, "$failure");
         Intrinsics.checkNotNullParameter(var3, "$cancelled");
         Intrinsics.checkNotNullParameter(var4, "$complete");

         Exception var10000;
         label2884: {
            boolean var10001;
            try {
               LogUtils.INSTANCE.info("SVGAParser", "================ svga file download start ================");
               if (HttpResponseCache.getInstalled() == null && !var0.noCache) {
                  LogUtils.INSTANCE.error("SVGAParser", "SVGAParser can not handle cache before install HttpResponseCache. see https://github.com/yyued/SVGAPlayer-Android#cache");
                  LogUtils.INSTANCE.error("SVGAParser", "在配置 HttpResponseCache 前 SVGAParser 无法缓存. 查看 https://github.com/yyued/SVGAPlayer-Android#cache ");
               }
            } catch (Exception var423) {
               var10000 = var423;
               var10001 = false;
               break label2884;
            }

            HttpURLConnection var425;
            label2875: {
               try {
                  URLConnection var424 = var1.openConnection();
                  if (var424 instanceof HttpURLConnection) {
                     var425 = (HttpURLConnection)var424;
                     break label2875;
                  }
               } catch (Exception var422) {
                  var10000 = var422;
                  var10001 = false;
                  break label2884;
               }

               var425 = null;
            }

            if (var425 == null) {
               return;
            }

            Closeable var427;
            try {
               var425.setConnectTimeout(20000);
               var425.setRequestMethod("GET");
               var425.connect();
               var427 = (Closeable)var425.getInputStream();
            } catch (Exception var421) {
               var10000 = var421;
               var10001 = false;
               break label2884;
            }

            Throwable var441;
            label2885: {
               InputStream var7;
               Closeable var428;
               try {
                  var7 = (InputStream)var427;
                  ByteArrayOutputStream var426 = new ByteArrayOutputStream();
                  var428 = (Closeable)var426;
               } catch (Throwable var420) {
                  var441 = var420;
                  var10001 = false;
                  break label2885;
               }

               label2886: {
                  label2887: {
                     ByteArrayOutputStream var8;
                     byte[] var9;
                     try {
                        var8 = (ByteArrayOutputStream)var428;
                        var9 = new byte[4096];
                     } catch (Throwable var418) {
                        var441 = var418;
                        var10001 = false;
                        break label2887;
                     }

                     while(true) {
                        boolean var6;
                        try {
                           var6 = var3.element;
                        } catch (Throwable var416) {
                           var441 = var416;
                           var10001 = false;
                           break label2887;
                        }

                        if (var6) {
                           try {
                              LogUtils.INSTANCE.warn("SVGAParser", "================ svga file download canceled ================");
                              break;
                           } catch (Throwable var414) {
                              var441 = var414;
                              var10001 = false;
                              break label2887;
                           }
                        }

                        int var5;
                        try {
                           var5 = var7.read(var9, 0, 4096);
                        } catch (Throwable var415) {
                           var441 = var415;
                           var10001 = false;
                           break label2887;
                        }

                        if (var5 == -1) {
                           break;
                        }

                        try {
                           var8.write(var9, 0, var5);
                        } catch (Throwable var417) {
                           var441 = var417;
                           var10001 = false;
                           break label2887;
                        }
                     }

                     try {
                        if (var3.element) {
                           LogUtils.INSTANCE.warn("SVGAParser", "================ svga file download canceled ================");
                           break label2886;
                        }
                     } catch (Throwable var419) {
                        var441 = var419;
                        var10001 = false;
                        break label2887;
                     }

                     Closeable var434;
                     try {
                        ByteArrayInputStream var433 = new ByteArrayInputStream(var8.toByteArray());
                        var434 = (Closeable)var433;
                     } catch (Throwable var413) {
                        var441 = var413;
                        var10001 = false;
                        break label2887;
                     }

                     try {
                        ByteArrayInputStream var440 = (ByteArrayInputStream)var434;
                        LogUtils.INSTANCE.info("SVGAParser", "================ svga file download complete ================");
                        var4.invoke(var440);
                        Unit var436 = Unit.INSTANCE;
                     } catch (Throwable var412) {
                        Throwable var439 = var412;

                        try {
                           throw var439;
                        } finally {
                           try {
                              CloseableKt.closeFinally(var434, var439);
                           } catch (Throwable var405) {
                              var441 = var405;
                              var10001 = false;
                              break label2887;
                           }
                        }
                     }

                     try {
                        CloseableKt.closeFinally(var434, (Throwable)null);
                        Unit var437 = Unit.INSTANCE;
                     } catch (Throwable var411) {
                        var441 = var411;
                        var10001 = false;
                        break label2887;
                     }

                     try {
                        CloseableKt.closeFinally(var428, (Throwable)null);
                        Unit var430 = Unit.INSTANCE;
                     } catch (Throwable var410) {
                        var441 = var410;
                        var10001 = false;
                        break label2885;
                     }

                     try {
                        CloseableKt.closeFinally(var427, (Throwable)null);
                        return;
                     } catch (Exception var408) {
                        var10000 = var408;
                        var10001 = false;
                        break label2884;
                     }
                  }

                  Throwable var435 = var441;

                  try {
                     throw var435;
                  } finally {
                     try {
                        CloseableKt.closeFinally(var428, var435);
                     } catch (Throwable var403) {
                        var441 = var403;
                        var10001 = false;
                        break label2885;
                     }
                  }
               }

               try {
                  CloseableKt.closeFinally(var428, (Throwable)null);
               } catch (Throwable var409) {
                  var441 = var409;
                  var10001 = false;
                  break label2885;
               }

               try {
                  CloseableKt.closeFinally(var427, (Throwable)null);
                  return;
               } catch (Exception var407) {
                  var10000 = var407;
                  var10001 = false;
                  break label2884;
               }
            }

            Throwable var431 = var441;

            try {
               throw var431;
            } finally {
               label2796:
               try {
                  CloseableKt.closeFinally(var427, var431);
               } catch (Exception var401) {
                  var10000 = var401;
                  var10001 = false;
                  break label2796;
               }
            }
         }

         Exception var429 = var10000;
         LogUtils.INSTANCE.error("SVGAParser", "================ svga file download fail ================");
         LogUtils var432 = LogUtils.INSTANCE;
         StringBuilder var438 = new StringBuilder();
         var438.append("error: ");
         var438.append(var429.getMessage());
         var432.error("SVGAParser", var438.toString());
         var429.printStackTrace();
         var2.invoke(var429);
      }

      public final boolean getNoCache() {
         return this.noCache;
      }

      public Function0<Unit> resume(URL var1, Function1<? super InputStream, Unit> var2, Function1<? super Exception, Unit> var3) {
         Intrinsics.checkNotNullParameter(var1, "url");
         Intrinsics.checkNotNullParameter(var2, "complete");
         Intrinsics.checkNotNullParameter(var3, "failure");
         Ref.BooleanRef var5 = new Ref.BooleanRef();
         Function0 var4 = (Function0)(new Function0<Unit>(var5) {
            final Ref.BooleanRef $cancelled;

            {
               this.$cancelled = var1;
            }

            public final void invoke() {
               this.$cancelled.element = true;
            }
         });
         SVGAParser.Companion.getThreadPoolExecutor$view_release().execute(new SVGAParser$FileDownloader$$ExternalSyntheticLambda0(this, var1, var3, var5, var2));
         return var4;
      }

      public final void setNoCache(boolean var1) {
         this.noCache = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"},
      d2 = {"Lcom/opensource/svgaplayer/SVGAParser$ParseCompletion;", "", "onComplete", "", "videoItem", "Lcom/opensource/svgaplayer/SVGAVideoEntity;", "onError", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface ParseCompletion {
      void onComplete(SVGAVideoEntity var1);

      void onError();
   }
}
