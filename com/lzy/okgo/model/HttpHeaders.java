package com.lzy.okgo.model;

import android.os.Build;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.utils.OkLogger;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

public class HttpHeaders implements Serializable {
   public static final String FORMAT_HTTP_DATA = "EEE, dd MMM y HH:mm:ss 'GMT'";
   public static final TimeZone GMT_TIME_ZONE = TimeZone.getTimeZone("GMT");
   public static final String HEAD_KEY_ACCEPT = "Accept";
   public static final String HEAD_KEY_ACCEPT_ENCODING = "Accept-Encoding";
   public static final String HEAD_KEY_ACCEPT_LANGUAGE = "Accept-Language";
   public static final String HEAD_KEY_CACHE_CONTROL = "Cache-Control";
   public static final String HEAD_KEY_CONNECTION = "Connection";
   public static final String HEAD_KEY_CONTENT_DISPOSITION = "Content-Disposition";
   public static final String HEAD_KEY_CONTENT_ENCODING = "Content-Encoding";
   public static final String HEAD_KEY_CONTENT_LENGTH = "Content-Length";
   public static final String HEAD_KEY_CONTENT_RANGE = "Content-Range";
   public static final String HEAD_KEY_CONTENT_TYPE = "Content-Type";
   public static final String HEAD_KEY_COOKIE = "Cookie";
   public static final String HEAD_KEY_COOKIE2 = "Cookie2";
   public static final String HEAD_KEY_DATE = "Date";
   public static final String HEAD_KEY_EXPIRES = "Expires";
   public static final String HEAD_KEY_E_TAG = "ETag";
   public static final String HEAD_KEY_IF_MODIFIED_SINCE = "If-Modified-Since";
   public static final String HEAD_KEY_IF_NONE_MATCH = "If-None-Match";
   public static final String HEAD_KEY_LAST_MODIFIED = "Last-Modified";
   public static final String HEAD_KEY_LOCATION = "Location";
   public static final String HEAD_KEY_PRAGMA = "Pragma";
   public static final String HEAD_KEY_RANGE = "Range";
   public static final String HEAD_KEY_RESPONSE_CODE = "ResponseCode";
   public static final String HEAD_KEY_RESPONSE_MESSAGE = "ResponseMessage";
   public static final String HEAD_KEY_SET_COOKIE = "Set-Cookie";
   public static final String HEAD_KEY_SET_COOKIE2 = "Set-Cookie2";
   public static final String HEAD_KEY_USER_AGENT = "User-Agent";
   public static final String HEAD_VALUE_ACCEPT_ENCODING = "gzip, deflate";
   public static final String HEAD_VALUE_CONNECTION_CLOSE = "close";
   public static final String HEAD_VALUE_CONNECTION_KEEP_ALIVE = "keep-alive";
   private static String acceptLanguage;
   private static final long serialVersionUID = 8458647755751403873L;
   private static String userAgent;
   public LinkedHashMap<String, String> headersMap;

   public HttpHeaders() {
      this.init();
   }

   public HttpHeaders(String var1, String var2) {
      this.init();
      this.put(var1, var2);
   }

   public static String formatMillisToGMT(long var0) {
      Date var3 = new Date(var0);
      SimpleDateFormat var2 = new SimpleDateFormat("EEE, dd MMM y HH:mm:ss 'GMT'", Locale.US);
      var2.setTimeZone(GMT_TIME_ZONE);
      return var2.format(var3);
   }

   public static String getAcceptLanguage() {
      if (TextUtils.isEmpty(acceptLanguage)) {
         Locale var1 = Locale.getDefault();
         String var0 = var1.getLanguage();
         String var3 = var1.getCountry();
         StringBuilder var2 = new StringBuilder(var0);
         if (!TextUtils.isEmpty(var3)) {
            var2.append('-');
            var2.append(var3);
            var2.append(',');
            var2.append(var0);
            var2.append(";q=0.8");
         }

         var0 = var2.toString();
         acceptLanguage = var0;
         return var0;
      } else {
         return acceptLanguage;
      }
   }

   public static String getCacheControl(String var0, String var1) {
      if (var0 != null) {
         return var0;
      } else {
         return var1 != null ? var1 : null;
      }
   }

   public static long getDate(String var0) {
      try {
         long var1 = parseGMTToMillis(var0);
         return var1;
      } catch (ParseException var3) {
         return 0L;
      }
   }

   public static String getDate(long var0) {
      return formatMillisToGMT(var0);
   }

   public static long getExpiration(String var0) {
      try {
         long var1 = parseGMTToMillis(var0);
         return var1;
      } catch (ParseException var3) {
         return -1L;
      }
   }

   public static long getLastModified(String var0) {
      try {
         long var1 = parseGMTToMillis(var0);
         return var1;
      } catch (ParseException var3) {
         return 0L;
      }
   }

   public static String getUserAgent() {
      if (TextUtils.isEmpty(userAgent)) {
         String var0 = null;

         String var6;
         label41: {
            try {
               Integer var1 = (Integer)Class.forName("com.android.internal.R$string").getDeclaredField("web_user_agent").get((Object)null);
               var6 = OkGo.getInstance().getContext().getString(var1);
            } catch (Exception var4) {
               break label41;
            }

            var0 = var6;
         }

         var6 = var0;
         if (TextUtils.isEmpty(var0)) {
            var6 = "okhttp-okgo/jeasonlzy";
         }

         Locale var2 = Locale.getDefault();
         StringBuffer var5 = new StringBuffer();
         String var3 = VERSION.RELEASE;
         if (var3.length() > 0) {
            var5.append(var3);
         } else {
            var5.append("1.0");
         }

         var5.append("; ");
         var3 = var2.getLanguage();
         if (var3 != null) {
            var5.append(var3.toLowerCase(var2));
            var3 = var2.getCountry();
            if (!TextUtils.isEmpty(var3)) {
               var5.append("-");
               var5.append(var3.toLowerCase(var2));
            }
         } else {
            var5.append("en");
         }

         String var7;
         if ("REL".equals(VERSION.CODENAME)) {
            var7 = Build.MODEL;
            if (var7.length() > 0) {
               var5.append("; ");
               var5.append(var7);
            }
         }

         var7 = Build.ID;
         if (var7.length() > 0) {
            var5.append(" Build/");
            var5.append(var7);
         }

         var0 = String.format(var6, var5, "Mobile ");
         userAgent = var0;
         return var0;
      } else {
         return userAgent;
      }
   }

   private void init() {
      this.headersMap = new LinkedHashMap();
   }

   public static long parseGMTToMillis(String var0) throws ParseException {
      if (TextUtils.isEmpty(var0)) {
         return 0L;
      } else {
         SimpleDateFormat var1 = new SimpleDateFormat("EEE, dd MMM y HH:mm:ss 'GMT'", Locale.US);
         var1.setTimeZone(GMT_TIME_ZONE);
         return var1.parse(var0).getTime();
      }
   }

   public static void setAcceptLanguage(String var0) {
      acceptLanguage = var0;
   }

   public static void setUserAgent(String var0) {
      userAgent = var0;
   }

   public void clear() {
      this.headersMap.clear();
   }

   public String get(String var1) {
      return (String)this.headersMap.get(var1);
   }

   public Set<String> getNames() {
      return this.headersMap.keySet();
   }

   public void put(HttpHeaders var1) {
      if (var1 != null) {
         LinkedHashMap var2 = var1.headersMap;
         if (var2 != null && !var2.isEmpty()) {
            this.headersMap.putAll(var1.headersMap);
         }
      }

   }

   public void put(String var1, String var2) {
      if (var1 != null && var2 != null) {
         this.headersMap.put(var1, var2);
      }

   }

   public String remove(String var1) {
      return (String)this.headersMap.remove(var1);
   }

   public final String toJSONString() {
      JSONObject var1 = new JSONObject();

      JSONException var10000;
      label25: {
         boolean var10001;
         Iterator var2;
         try {
            var2 = this.headersMap.entrySet().iterator();
         } catch (JSONException var5) {
            var10000 = var5;
            var10001 = false;
            break label25;
         }

         while(true) {
            try {
               if (!var2.hasNext()) {
                  return var1.toString();
               }

               Map.Entry var3 = (Map.Entry)var2.next();
               var1.put((String)var3.getKey(), var3.getValue());
            } catch (JSONException var4) {
               var10000 = var4;
               var10001 = false;
               break;
            }
         }
      }

      JSONException var6 = var10000;
      OkLogger.printStackTrace(var6);
      return var1.toString();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("HttpHeaders{headersMap=");
      var1.append(this.headersMap);
      var1.append('}');
      return var1.toString();
   }
}
