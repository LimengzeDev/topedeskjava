package com.alibaba.sdk.android.httpdns.utils;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.util.Pair;
import com.alibaba.sdk.android.httpdns.Region;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p.a;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

public class CommonUtil {
   public static final String SEP = ",&#";
   private static final HashMap<String, Boolean> a = new HashMap();
   private static final Pattern a = Pattern.compile("^(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)$");
   private static final HashMap<String, Boolean> b = new HashMap();

   private static int a(Context var0, String var1) {
      return var0.getResources().getIdentifier(var1, "string", var0.getPackageName());
   }

   private static boolean a(String var0) {
      if (var0 != null) {
         int var2;
         char[] var5;
         try {
            var5 = var0.toCharArray();
            if (var5.length <= 0 || var5.length > 255) {
               return false;
            }

            var2 = var5.length;
         } catch (Exception var4) {
            var4.printStackTrace();
            return false;
         }

         for(int var1 = 0; var1 < var2; ++var1) {
            char var3 = var5[var1];
            if ((var3 < 'A' || var3 > 'Z') && (var3 < 'a' || var3 > 'z') && (var3 < '0' || var3 > '9') && var3 != '.' && var3 != '-') {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static void cleanCache() {
      a.clear();
      b.clear();
   }

   public static boolean equals(Object var0, Object var1) {
      boolean var2;
      if (var0 == var1 || var0 != null && var0.equals(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static String fixRegion(String var0) {
      if (var0 == null) {
         return "";
      } else {
         Region[] var3 = Region.values();
         int var2 = var3.length;
         int var1 = 0;

         while(true) {
            if (var1 >= var2) {
               var0 = "";
               break;
            }

            if (TextUtils.equals(var0, var3[var1].getRegion())) {
               break;
            }

            ++var1;
         }

         return var0;
      }
   }

   public static String getAccountId(Context var0) {
      return getStringStr(var0, "ams_accountId");
   }

   public static String getMD5String(String var0) {
      MessageDigest var3 = MessageDigest.getInstance("MD5");
      var3.update(var0.getBytes());
      byte[] var6 = var3.digest();
      StringBuilder var4 = new StringBuilder();
      int var2 = var6.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         StringBuilder var5;
         for(var0 = Integer.toHexString(var6[var1] & 255); var0.length() < 2; var0 = var5.toString()) {
            var5 = new StringBuilder();
            var5.append("0");
            var5.append(var0);
         }

         var4.append(var0);
      }

      return var4.toString();
   }

   public static int getPort(int var0, String var1) {
      if (var0 > 0) {
         return var0;
      } else {
         return var1.equals("http://") ? 80 : 443;
      }
   }

   public static String getSecretKey(Context var0) {
      return getStringStr(var0, "ams_httpdns_secretKey");
   }

   public static String getStringStr(Context var0, String var1) {
      try {
         String var4 = var0.getResources().getString(a(var0, var1));
         return var4;
      } catch (Exception var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("AMSConfigUtils ");
         var3.append(var1);
         var3.append(" is NULL");
         HttpDnsLog.d(var3.toString());
         return null;
      }
   }

   public static boolean isAHost(String var0) {
      HashMap var1 = a;
      Boolean var2 = (Boolean)var1.get(var0);
      if (var2 != null) {
         return var2;
      } else {
         var2 = a(var0);
         var1.put(var0, var2);
         return var2;
      }
   }

   public static boolean isAnIP(String var0) {
      HashMap var2 = b;
      Boolean var3 = (Boolean)var2.get(var0);
      if (var3 != null) {
         return var3;
      } else {
         boolean var1;
         if (var0 != null && var0.length() >= 7 && var0.length() <= 15 && a.matcher(var0).matches()) {
            var1 = true;
         } else {
            var1 = false;
         }

         var3 = var1;
         var2.put(var0, var3);
         return var3;
      }
   }

   public static boolean isSameServer(String[] var0, int[] var1, String[] var2, int[] var3) {
      boolean var4;
      if (Arrays.equals(var0, var2) && Arrays.equals(var1, var3)) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   public static int[] parseIntArray(String var0) {
      if (var0 == null) {
         return null;
      } else {
         boolean var2 = var0.equals("");
         int var1 = 0;
         if (var2) {
            return new int[0];
         } else {
            String[] var3 = var0.split(",&#");
            int[] var6 = new int[var3.length];

            while(true) {
               try {
                  if (var1 >= var3.length) {
                     return var6;
                  }

                  var6[var1] = Integer.parseInt(var3[var1]);
               } finally {
                  ;
               }

               ++var1;
            }
         }
      }
   }

   public static int[] parsePorts(String var0) {
      int[] var1 = parseIntArray(var0);
      return var1 != null && var1.length != 0 ? var1 : com.alibaba.sdk.android.httpdns.p.a.a;
   }

   public static String[] parseStringArray(String var0) {
      if (var0 == null) {
         return null;
      } else {
         return var0.equals("") ? new String[0] : var0.split(",&#");
      }
   }

   public static boolean regionEquals(String var0, String var1) {
      String var2 = var0;
      if (var0 == null) {
         var2 = "";
      }

      var0 = var1;
      if (var1 == null) {
         var0 = "";
      }

      return equals(var2, var0);
   }

   public static String[] sortIpsWithSpeeds(String[] var0, int[] var1) {
      ArrayList var4 = new ArrayList();
      byte var3 = 0;

      int var2;
      for(var2 = 0; var2 < var0.length; ++var2) {
         var4.add(new Pair(var0[var2], var1[var2]));
      }

      Collections.sort(var4, new Comparator<Pair<String, Integer>>() {
         public int a(Pair<String, Integer> var1, Pair<String, Integer> var2) {
            return (Integer)var1.second - (Integer)var2.second;
         }
      });
      var0 = new String[var4.size()];

      for(var2 = var3; var2 < var4.size(); ++var2) {
         var0[var2] = (String)((Pair)var4.get(var2)).first;
      }

      return var0;
   }

   public static Map<String, String> toMap(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         HashMap var1 = new HashMap();

         Exception var10000;
         label45: {
            boolean var10001;
            JSONObject var2;
            Iterator var4;
            try {
               var2 = new JSONObject(Html.fromHtml(Html.fromHtml(var0).toString()).toString());
               var4 = var2.keys();
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label45;
            }

            while(true) {
               String var3;
               label40: {
                  label39: {
                     try {
                        if (!var4.hasNext()) {
                           return var1;
                        }

                        var3 = (String)var4.next();
                        if (var2.get(var3) != null) {
                           break label39;
                        }
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                        break;
                     }

                     var0 = null;
                     break label40;
                  }

                  try {
                     var0 = var2.get(var3).toString();
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  var1.put(var3, var0);
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break;
               }
            }
         }

         Exception var9 = var10000;
         if (HttpDnsLog.a()) {
            HttpDnsLog.b("parse extras fail", var9);
         }

         return var1;
      } else {
         return com.alibaba.sdk.android.httpdns.p.a.a;
      }
   }

   public static String toString(Object var0) {
      return var0 == null ? "null" : var0.toString();
   }

   public static String toString(Map<String, String> var0) {
      if (var0 == null) {
         return "null";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("[");
         Iterator var3 = var0.entrySet().iterator();

         while(var3.hasNext()) {
            Map.Entry var2 = (Map.Entry)var3.next();
            var1.append((String)var2.getKey());
            var1.append("=");
            var1.append((String)var2.getValue());
            var1.append(",");
         }

         if (var1.charAt(var1.length() - 1) == ',') {
            var1.deleteCharAt(var1.length() - 1);
         }

         var1.append("]");
         return var1.toString();
      }
   }

   public static String translateIntArray(int[] var0) {
      if (var0 == null) {
         return null;
      } else {
         StringBuilder var2 = new StringBuilder();

         for(int var1 = 0; var1 < var0.length; ++var1) {
            if (var1 != 0) {
               var2.append(",&#");
            }

            var2.append(var0[var1]);
         }

         return var2.toString();
      }
   }

   public static String translateStringArray(String[] var0) {
      if (var0 == null) {
         return null;
      } else {
         StringBuilder var2 = new StringBuilder();

         for(int var1 = 0; var1 < var0.length; ++var1) {
            if (var1 != 0) {
               var2.append(",&#");
            }

            var2.append(var0[var1]);
         }

         return var2.toString();
      }
   }
}
