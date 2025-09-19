package com.tpln.network.detection.utils;

import android.text.TextUtils;
import com.lzy.okgo.exception.HttpException;
import com.tpln.network.detection.task.TaskCallBack;
import com.tpln.network.detection.task.TraceTask;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0007\u001a\u00020\bH\u0002\u001aS\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b`\f2*\u0010\r\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\u000f0\u000e\"\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\u000f¢\u0006\u0002\u0010\u0010\u001a\u0010\u0010\u0011\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u001a\u0006\u0010\u0013\u001a\u00020\u0014\u001a(\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u001a>\u0010\u001a\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u00142\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0007\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "},
   d2 = {"detectionRequestCache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/tpln/network/detection/task/TraceTask;", "diagnosticHttpCodes", "", "", "clearExpiredCache", "", "createCustomMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "pair", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)Ljava/util/HashMap;", "getDomainName", "url", "isFinishUpload", "", "needDetection", "code", "message", "e", "", "netDetectionTask", "isNeedPing", "customMapData", "", "callBack", "Lcom/tpln/network/detection/task/TaskCallBack;", "network_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class NetDetectionUtilKt {
   private static final ConcurrentHashMap<String, TraceTask> detectionRequestCache = new ConcurrentHashMap();
   private static final List<Integer> diagnosticHttpCodes = CollectionsKt.listOf(new Integer[]{400, 404, 500, 502, 503, 504});

   private static final void clearExpiredCache() {
      ConcurrentHashMap var3 = detectionRequestCache;
      if (((Map)var3).isEmpty() ^ true) {
         ConcurrentHashMap var2 = new ConcurrentHashMap();
         long var0 = System.currentTimeMillis();
         Iterator var5 = ((Map)var3).entrySet().iterator();

         while(var5.hasNext()) {
            Map.Entry var4 = (Map.Entry)var5.next();
            if (var0 - ((TraceTask)var4.getValue()).getCreateTime() < (long)3600000) {
               ((Map)var2).put(var4.getKey(), var4.getValue());
            }
         }

         var3 = detectionRequestCache;
         var3.clear();
         var3.putAll((Map)var2);
      }

   }

   public static final HashMap<String, Object> createCustomMap(Pair<String, ? extends Object>... var0) {
      Intrinsics.checkNotNullParameter(var0, "pair");
      return MapsKt.hashMapOf((Pair[])Arrays.copyOf(var0, var0.length));
   }

   public static final String getDomainName(String var0) {
      String var1;
      if (var0 != null) {
         Exception var10000;
         label32: {
            boolean var10001;
            label37: {
               try {
                  if (StringsKt.startsWith$default(var0, "http", false, 2, (Object)null)) {
                     break label37;
                  }
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
                  break label32;
               }

               var1 = var0;

               try {
                  if (!StringsKt.startsWith$default(var0, "https", false, 2, (Object)null)) {
                     return var1;
                  }
               } catch (Exception var3) {
                  var10000 = var3;
                  var10001 = false;
                  break label32;
               }
            }

            try {
               URL var6 = new URL(var0);
               var1 = var6.getHost();
               Intrinsics.checkNotNullExpressionValue(var1, "{\n                val la…astUrl.host\n            }");
               return var1;
            } catch (Exception var2) {
               var10000 = var2;
               var10001 = false;
            }
         }

         Exception var5 = var10000;
         var5.printStackTrace();
      }

      var1 = "";
      return var1;
   }

   public static final boolean isFinishUpload() {
      boolean var0;
      if (detectionRequestCache.size() == 0) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static final boolean needDetection(int var0, String var1, Throwable var2) {
      List var3 = diagnosticHttpCodes;
      if (var3.contains(var0)) {
         return true;
      } else if (var2 instanceof HttpException && var3.contains(((HttpException)var2).code())) {
         return true;
      } else {
         String var5 = var1;
         if (var1 == null) {
            if (var2 != null) {
               var5 = var2.getMessage();
            } else {
               var5 = null;
            }
         }

         if (var5 != null) {
            var1 = var5.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            CharSequence var4 = (CharSequence)var1;
            if (StringsKt.contains$default(var4, (CharSequence)"connection timed out", false, 2, (Object)null) || StringsKt.contains$default(var4, (CharSequence)"no route to host", false, 2, (Object)null) || StringsKt.contains$default(var4, (CharSequence)"dns lookup failed", false, 2, (Object)null)) {
               return true;
            }
         }

         return false;
      }
   }

   // $FF: synthetic method
   public static boolean needDetection$default(int var0, String var1, Throwable var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var0 = 0;
      }

      if ((var3 & 2) != 0) {
         var1 = null;
      }

      if ((var3 & 4) != 0) {
         var2 = null;
      }

      return needDetection(var0, var1, var2);
   }

   public static final void netDetectionTask(String var0) {
      netDetectionTask$default(var0, false, (Map)null, (TaskCallBack)null, 14, (Object)null);
   }

   public static final void netDetectionTask(String var0, boolean var1) {
      netDetectionTask$default(var0, var1, (Map)null, (TaskCallBack)null, 12, (Object)null);
   }

   public static final void netDetectionTask(String var0, boolean var1, Map<String, ? extends Object> var2) {
      Intrinsics.checkNotNullParameter(var2, "customMapData");
      netDetectionTask$default(var0, var1, var2, (TaskCallBack)null, 8, (Object)null);
   }

   public static final void netDetectionTask(String var0, boolean var1, Map<String, ? extends Object> var2, TaskCallBack var3) {
      Intrinsics.checkNotNullParameter(var2, "customMapData");
      if (!TextUtils.isEmpty((CharSequence)var0)) {
         Intrinsics.checkNotNull(var0);
         clearExpiredCache();
         String var4 = getDomainName(var0);
         ConcurrentHashMap var5 = detectionRequestCache;
         if (!var5.containsKey(var4)) {
            Map var6 = (Map)var5;
            TraceTask var7 = new TraceTask(var4, (TaskCallBack)(new TaskCallBack(var3, var4) {
               final TaskCallBack $callBack;
               final String $host;

               {
                  this.$callBack = var1;
                  this.$host = var2;
               }

               public void onFailed(Exception var1) {
                  TaskCallBack var2 = this.$callBack;
                  if (var2 != null) {
                     var2.onFailed(var1);
                  }

                  NetDetectionUtilKt.detectionRequestCache.remove(this.$host);
               }

               public void onFinish(String var1) {
                  TaskCallBack var2 = this.$callBack;
                  if (var2 != null) {
                     var2.onFinish(var1);
                  }

                  NetDetectionUtilKt.detectionRequestCache.remove(this.$host);
               }

               public void onGetOSSTokenStatus(Boolean var1) {
                  TaskCallBack var2 = this.$callBack;
                  if (var2 != null) {
                     var2.onGetOSSTokenStatus(var1);
                  }

               }

               public void onUpdated(String var1) {
                  TaskCallBack var2 = this.$callBack;
                  if (var2 != null) {
                     var2.onUpdated(var1);
                  }

               }

               public void onUploadStatus(Boolean var1) {
                  TaskCallBack var2 = this.$callBack;
                  if (var2 != null) {
                     var2.onUploadStatus(var1);
                  }

               }
            }));
            var7.setAlwaysPing(var1);
            var7.setCustomDataMap(var2);
            var7.setUrl(var0);
            var7.doTask();
            var6.put(var4, var7);
         }
      }
   }

   // $FF: synthetic method
   public static void netDetectionTask$default(String var0, boolean var1, Map var2, TaskCallBack var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var1 = true;
      }

      if ((var4 & 4) != 0) {
         var2 = (Map)(new LinkedHashMap());
      }

      if ((var4 & 8) != 0) {
         var3 = null;
      }

      netDetectionTask(var0, var1, var2, var3);
   }
}
