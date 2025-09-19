package com.android.volley.toolbox;

import com.android.volley.Cache;
import com.android.volley.Header;
import com.android.volley.NetworkResponse;
import com.android.volley.VolleyLog;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;

public class HttpHeaderParser {
   private static final String DEFAULT_CONTENT_CHARSET = "ISO-8859-1";
   public static final String HEADER_CONTENT_TYPE = "Content-Type";
   private static final String RFC1123_OUTPUT_FORMAT = "EEE, dd MMM yyyy HH:mm:ss 'GMT'";
   private static final String RFC1123_PARSE_FORMAT = "EEE, dd MMM yyyy HH:mm:ss zzz";

   static List<Header> combineHeaders(List<Header> var0, Cache.Entry var1) {
      TreeSet var2 = new TreeSet(String.CASE_INSENSITIVE_ORDER);
      if (!var0.isEmpty()) {
         Iterator var3 = var0.iterator();

         while(var3.hasNext()) {
            var2.add(((Header)var3.next()).getName());
         }
      }

      ArrayList var4 = new ArrayList(var0);
      Iterator var5;
      if (var1.allResponseHeaders != null) {
         if (!var1.allResponseHeaders.isEmpty()) {
            var5 = var1.allResponseHeaders.iterator();

            while(var5.hasNext()) {
               Header var6 = (Header)var5.next();
               if (!var2.contains(var6.getName())) {
                  var4.add(var6);
               }
            }
         }
      } else if (!var1.responseHeaders.isEmpty()) {
         var5 = var1.responseHeaders.entrySet().iterator();

         while(var5.hasNext()) {
            Map.Entry var7 = (Map.Entry)var5.next();
            if (!var2.contains(var7.getKey())) {
               var4.add(new Header((String)var7.getKey(), (String)var7.getValue()));
            }
         }
      }

      return var4;
   }

   static String formatEpochAsRfc1123(long var0) {
      return newUsGmtFormatter("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(var0));
   }

   static Map<String, String> getCacheHeaders(Cache.Entry var0) {
      if (var0 == null) {
         return Collections.emptyMap();
      } else {
         HashMap var1 = new HashMap();
         if (var0.etag != null) {
            var1.put("If-None-Match", var0.etag);
         }

         if (var0.lastModified > 0L) {
            var1.put("If-Modified-Since", formatEpochAsRfc1123(var0.lastModified));
         }

         return var1;
      }
   }

   private static SimpleDateFormat newUsGmtFormatter(String var0) {
      SimpleDateFormat var1 = new SimpleDateFormat(var0, Locale.US);
      var1.setTimeZone(TimeZone.getTimeZone("GMT"));
      return var1;
   }

   public static Cache.Entry parseCacheHeaders(NetworkResponse var0) {
      long var13 = System.currentTimeMillis();
      Map var15 = var0.headers;
      if (var15 == null) {
         return null;
      } else {
         String var16 = (String)var15.get("Date");
         long var7;
         if (var16 != null) {
            var7 = parseDateAsEpoch(var16);
         } else {
            var7 = 0L;
         }

         var16 = (String)var15.get("Cache-Control");
         boolean var1 = false;
         int var2 = 0;
         long var3;
         long var5;
         long var9;
         long var11;
         boolean var20;
         if (var16 == null) {
            var20 = false;
            var5 = 0L;
            var3 = 0L;
         } else {
            String[] var21 = var16.split(",", 0);
            var1 = false;
            var5 = 0L;
            var3 = 0L;

            while(true) {
               if (var2 >= var21.length) {
                  var20 = true;
                  break;
               }

               String var17 = var21[var2].trim();
               if (var17.equals("no-cache") || var17.equals("no-store")) {
                  return null;
               }

               label86: {
                  boolean var10001;
                  if (var17.startsWith("max-age=")) {
                     label79: {
                        try {
                           var9 = Long.parseLong(var17.substring(8));
                        } catch (Exception var18) {
                           var10001 = false;
                           break label79;
                        }

                        var11 = var3;
                        break label86;
                     }
                  } else {
                     label102: {
                        if (!var17.startsWith("stale-while-revalidate=")) {
                           if (!var17.equals("must-revalidate")) {
                              var9 = var5;
                              var11 = var3;
                              if (!var17.equals("proxy-revalidate")) {
                                 break label86;
                              }
                           }

                           var1 = true;
                           var11 = var3;
                           var9 = var5;
                           break label86;
                        }

                        try {
                           var11 = Long.parseLong(var17.substring(23));
                        } catch (Exception var19) {
                           var10001 = false;
                           break label102;
                        }

                        var9 = var5;
                        break label86;
                     }
                  }

                  var9 = var5;
                  var11 = var3;
               }

               ++var2;
               var5 = var9;
               var3 = var11;
            }
         }

         var16 = (String)var15.get("Expires");
         if (var16 != null) {
            var11 = parseDateAsEpoch(var16);
         } else {
            var11 = 0L;
         }

         var16 = (String)var15.get("Last-Modified");
         if (var16 != null) {
            var9 = parseDateAsEpoch(var16);
         } else {
            var9 = 0L;
         }

         var16 = (String)var15.get("ETag");
         if (var20) {
            var5 = var13 + var5 * 1000L;
            if (var1) {
               var3 = var5;
            } else {
               Long.signum(var3);
               var3 = var3 * 1000L + var5;
            }

            var11 = var3;
            var3 = var5;
            var5 = var11;
         } else {
            var5 = 0L;
            if (var7 > 0L && var11 >= var7) {
               var3 = var13 + (var11 - var7);
               var5 = var3;
            } else {
               var3 = 0L;
            }
         }

         Cache.Entry var22 = new Cache.Entry();
         var22.data = var0.data;
         var22.etag = var16;
         var22.softTtl = var3;
         var22.ttl = var5;
         var22.serverDate = var7;
         var22.lastModified = var9;
         var22.responseHeaders = var15;
         var22.allResponseHeaders = var0.allHeaders;
         return var22;
      }
   }

   public static String parseCharset(Map<String, String> var0) {
      return parseCharset(var0, "ISO-8859-1");
   }

   public static String parseCharset(Map<String, String> var0, String var1) {
      if (var0 == null) {
         return var1;
      } else {
         String var4 = (String)var0.get("Content-Type");
         if (var4 != null) {
            String[] var5 = var4.split(";", 0);

            for(int var2 = 1; var2 < var5.length; ++var2) {
               String[] var3 = var5[var2].trim().split("=", 0);
               if (var3.length == 2 && var3[0].equals("charset")) {
                  return var3[1];
               }
            }
         }

         return var1;
      }
   }

   public static long parseDateAsEpoch(String var0) {
      try {
         long var1 = newUsGmtFormatter("EEE, dd MMM yyyy HH:mm:ss zzz").parse(var0).getTime();
         return var1;
      } catch (ParseException var4) {
         if (!"0".equals(var0) && !"-1".equals(var0)) {
            VolleyLog.e(var4, "Unable to parse dateStr: %s, falling back to 0", var0);
         } else {
            VolleyLog.v("Unable to parse dateStr: %s, falling back to 0", var0);
         }

         return 0L;
      }
   }

   static List<Header> toAllHeaderList(Map<String, String> var0) {
      ArrayList var1 = new ArrayList(var0.size());
      Iterator var3 = var0.entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var2 = (Map.Entry)var3.next();
         var1.add(new Header((String)var2.getKey(), (String)var2.getValue()));
      }

      return var1;
   }

   static Map<String, String> toHeaderMap(List<Header> var0) {
      TreeMap var1 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
      Iterator var3 = var0.iterator();

      while(var3.hasNext()) {
         Header var2 = (Header)var3.next();
         var1.put(var2.getName(), var2.getValue());
      }

      return var1;
   }
}
