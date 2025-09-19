package com.lzy.okgo.utils;

import android.text.TextUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.model.HttpParams;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class HttpUtils {
   public static Request.Builder appendHeaders(Request.Builder var0, HttpHeaders var1) {
      if (var1.headersMap.isEmpty()) {
         return var0;
      } else {
         Headers.Builder var2 = new Headers.Builder();

         label28: {
            Exception var10000;
            label27: {
               boolean var10001;
               Iterator var3;
               try {
                  var3 = var1.headersMap.entrySet().iterator();
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label27;
               }

               while(true) {
                  try {
                     if (!var3.hasNext()) {
                        break label28;
                     }

                     Map.Entry var7 = (Map.Entry)var3.next();
                     var2.add((String)var7.getKey(), (String)var7.getValue());
                  } catch (Exception var4) {
                     var10000 = var4;
                     var10001 = false;
                     break;
                  }
               }
            }

            Exception var6 = var10000;
            OkLogger.printStackTrace(var6);
         }

         var0.headers(var2.build());
         return var0;
      }
   }

   public static <T> T checkNotNull(T var0, String var1) {
      Objects.requireNonNull(var0, var1);
      return var0;
   }

   public static String createUrlFromParams(String var0, Map<String, List<String>> var1) {
      UnsupportedEncodingException var10000;
      label74: {
         int var2;
         StringBuilder var3;
         boolean var10001;
         try {
            var3 = new StringBuilder();
            var3.append(var0);
            var2 = var0.indexOf(38);
         } catch (UnsupportedEncodingException var14) {
            var10000 = var14;
            var10001 = false;
            break label74;
         }

         label79: {
            if (var2 <= 0) {
               label78: {
                  try {
                     if (var0.indexOf(63) > 0) {
                        break label78;
                     }
                  } catch (UnsupportedEncodingException var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label74;
                  }

                  try {
                     var3.append("?");
                     break label79;
                  } catch (UnsupportedEncodingException var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label74;
                  }
               }
            }

            try {
               var3.append("&");
            } catch (UnsupportedEncodingException var11) {
               var10000 = var11;
               var10001 = false;
               break label74;
            }
         }

         Iterator var4;
         try {
            var4 = var1.entrySet().iterator();
         } catch (UnsupportedEncodingException var8) {
            var10000 = var8;
            var10001 = false;
            break label74;
         }

         while(true) {
            Map.Entry var5;
            Iterator var15;
            try {
               if (!var4.hasNext()) {
                  break;
               }

               var5 = (Map.Entry)var4.next();
               var15 = ((List)var5.getValue()).iterator();
            } catch (UnsupportedEncodingException var10) {
               var10000 = var10;
               var10001 = false;
               break label74;
            }

            while(true) {
               try {
                  if (!var15.hasNext()) {
                     break;
                  }

                  String var6 = URLEncoder.encode((String)var15.next(), "UTF-8");
                  var3.append((String)var5.getKey());
                  var3.append("=");
                  var3.append(var6);
                  var3.append("&");
               } catch (UnsupportedEncodingException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label74;
               }
            }
         }

         try {
            var3.deleteCharAt(var3.length() - 1);
            String var17 = var3.toString();
            return var17;
         } catch (UnsupportedEncodingException var7) {
            var10000 = var7;
            var10001 = false;
         }
      }

      UnsupportedEncodingException var16 = var10000;
      OkLogger.printStackTrace(var16);
      return var0;
   }

   public static boolean deleteFile(String var0) {
      if (TextUtils.isEmpty(var0)) {
         return true;
      } else {
         File var2 = new File(var0);
         if (!var2.exists()) {
            return true;
         } else if (var2.isFile()) {
            boolean var1 = var2.delete();
            StringBuilder var3 = new StringBuilder();
            var3.append("deleteFile:");
            var3.append(var1);
            var3.append(" path:");
            var3.append(var0);
            OkLogger.e(var3.toString());
            return var1;
         } else {
            return false;
         }
      }
   }

   public static RequestBody generateMultipartRequestBody(HttpParams var0, boolean var1) {
      String var4;
      if (var0.fileParamsMap.isEmpty() && !var1) {
         FormBody.Builder var9 = new FormBody.Builder();
         Iterator var8 = var0.urlParamsMap.keySet().iterator();

         while(var8.hasNext()) {
            var4 = (String)var8.next();
            Iterator var12 = ((List)var0.urlParamsMap.get(var4)).iterator();

            while(var12.hasNext()) {
               var9.add(var4, (String)var12.next());
            }
         }

         return var9.build();
      } else {
         MultipartBody.Builder var2 = (new MultipartBody.Builder()).setType(MultipartBody.FORM);
         Iterator var3;
         if (!var0.urlParamsMap.isEmpty()) {
            var3 = var0.urlParamsMap.entrySet().iterator();

            while(var3.hasNext()) {
               Map.Entry var5 = (Map.Entry)var3.next();
               Iterator var6 = ((List)var5.getValue()).iterator();

               while(var6.hasNext()) {
                  var4 = (String)var6.next();
                  var2.addFormDataPart((String)var5.getKey(), var4);
               }
            }
         }

         Iterator var10 = var0.fileParamsMap.entrySet().iterator();

         while(var10.hasNext()) {
            Map.Entry var13 = (Map.Entry)var10.next();
            var3 = ((List)var13.getValue()).iterator();

            while(var3.hasNext()) {
               HttpParams.FileWrapper var11 = (HttpParams.FileWrapper)var3.next();
               RequestBody var7 = RequestBody.create(var11.contentType, var11.file);
               var2.addFormDataPart((String)var13.getKey(), var11.fileName, var7);
            }
         }

         return var2.build();
      }
   }

   private static String getHeaderFileName(Response var0) {
      String var3 = var0.header("Content-Disposition");
      if (var3 != null) {
         var3 = var3.replaceAll("\"", "");
         int var1 = var3.indexOf("filename=");
         if (var1 != -1) {
            return var3.substring(var1 + 9, var3.length());
         }

         var1 = var3.indexOf("filename*=");
         if (var1 != -1) {
            String var2 = var3.substring(var1 + 10, var3.length());
            var3 = var2;
            if (var2.startsWith("UTF-8''")) {
               var3 = var2.substring(7, var2.length());
            }

            return var3;
         }
      }

      return null;
   }

   public static String getNetFileName(Response var0, String var1) {
      String var4 = getHeaderFileName(var0);
      String var2 = var4;
      if (TextUtils.isEmpty(var4)) {
         var2 = getUrlFileName(var1);
      }

      var4 = var2;
      if (TextUtils.isEmpty(var2)) {
         StringBuilder var5 = new StringBuilder();
         var5.append("unknownfile_");
         var5.append(System.currentTimeMillis());
         var4 = var5.toString();
      }

      try {
         var1 = URLDecoder.decode(var4, "UTF-8");
      } catch (UnsupportedEncodingException var3) {
         OkLogger.printStackTrace(var3);
         return var4;
      }

      var4 = var1;
      return var4;
   }

   private static String getUrlFileName(String var0) {
      String[] var5 = var0.split("/");
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         String var4 = var5[var1];
         if (var4.contains("?")) {
            int var3 = var4.indexOf("?");
            if (var3 != -1) {
               return var4.substring(0, var3);
            }
         }
      }

      if (var5.length > 0) {
         var0 = var5[var5.length - 1];
      } else {
         var0 = null;
      }

      return var0;
   }

   public static MediaType guessMimeType(String var0) {
      var0 = URLConnection.getFileNameMap().getContentTypeFor(var0.replace("#", ""));
      return var0 == null ? HttpParams.MEDIA_TYPE_STREAM : MediaType.parse(var0);
   }

   public static void runOnUiThread(Runnable var0) {
      OkGo.getInstance().getDelivery().post(var0);
   }
}
