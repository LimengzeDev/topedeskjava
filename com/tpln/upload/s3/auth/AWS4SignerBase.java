package com.tpln.upload.s3.auth;

import com.tpln.upload.s3.util.BinaryUtils;
import com.tpln.upload.s3.util.HttpUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.SimpleTimeZone;
import java.util.TreeMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public abstract class AWS4SignerBase {
   public static final String ALGORITHM = "HMAC-SHA256";
   public static final String DateStringFormat = "yyyyMMdd";
   public static final String EMPTY_BODY_SHA256 = "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855";
   public static final String ISO8601BasicFormat = "yyyyMMdd'T'HHmmss'Z'";
   public static final String SCHEME = "AWS4";
   public static final String TERMINATOR = "aws4_request";
   public static final String UNSIGNED_PAYLOAD = "UNSIGNED-PAYLOAD";
   protected final SimpleDateFormat dateStampFormat;
   protected final SimpleDateFormat dateTimeFormat;
   protected URL endpointUrl;
   protected String httpMethod;
   protected String regionName;
   protected String serviceName;

   public AWS4SignerBase(URL var1, String var2, String var3, String var4) {
      this.endpointUrl = var1;
      this.httpMethod = var2;
      this.serviceName = var3;
      this.regionName = var4;
      SimpleDateFormat var5 = new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'");
      this.dateTimeFormat = var5;
      var5.setTimeZone(new SimpleTimeZone(0, "UTC"));
      var5 = new SimpleDateFormat("yyyyMMdd");
      this.dateStampFormat = var5;
      var5.setTimeZone(new SimpleTimeZone(0, "UTC"));
   }

   protected static String getCanonicalRequest(URL var0, String var1, String var2, String var3, String var4, String var5) {
      StringBuilder var6 = new StringBuilder();
      var6.append(var1);
      var6.append("\n");
      var6.append(getCanonicalizedResourcePath(var0));
      var6.append("\n");
      var6.append(var2);
      var6.append("\n");
      var6.append(var4);
      var6.append("\n");
      var6.append(var3);
      var6.append("\n");
      var6.append(var5);
      return var6.toString();
   }

   protected static String getCanonicalizeHeaderNames(Map<String, String> var0) {
      ArrayList var1 = new ArrayList();
      var1.addAll(var0.keySet());
      Collections.sort(var1, String.CASE_INSENSITIVE_ORDER);
      StringBuilder var3 = new StringBuilder();

      String var4;
      for(Iterator var2 = var1.iterator(); var2.hasNext(); var3.append(var4.toLowerCase())) {
         var4 = (String)var2.next();
         if (var3.length() > 0) {
            var3.append(";");
         }
      }

      return var3.toString();
   }

   protected static String getCanonicalizedHeaderString(Map<String, String> var0) {
      if (var0 != null && !var0.isEmpty()) {
         ArrayList var2 = new ArrayList();
         var2.addAll(var0.keySet());
         Collections.sort(var2, String.CASE_INSENSITIVE_ORDER);
         StringBuilder var1 = new StringBuilder();
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            String var5 = (String)var3.next();
            StringBuilder var4 = new StringBuilder();
            var4.append(var5.toLowerCase().replaceAll("\\s+", " "));
            var4.append(":");
            var4.append(((String)var0.get(var5)).replaceAll("\\s+", " "));
            var1.append(var4.toString());
            var1.append("\n");
         }

         return var1.toString();
      } else {
         return "";
      }
   }

   public static String getCanonicalizedQueryString(Map<String, String> var0) {
      if (var0 != null && !var0.isEmpty()) {
         TreeMap var1 = new TreeMap();
         Iterator var4 = var0.entrySet().iterator();

         while(var4.hasNext()) {
            Map.Entry var3 = (Map.Entry)var4.next();
            String var2 = (String)var3.getKey();
            String var8 = (String)var3.getValue();
            var1.put(HttpUtils.urlEncode(var2, false), HttpUtils.urlEncode(var8, false));
         }

         StringBuilder var5 = new StringBuilder();
         Iterator var7 = var1.entrySet().iterator();

         while(var7.hasNext()) {
            Map.Entry var6 = (Map.Entry)var7.next();
            var5.append((String)var6.getKey());
            var5.append("=");
            var5.append((String)var6.getValue());
            if (var7.hasNext()) {
               var5.append("&");
            }
         }

         return var5.toString();
      } else {
         return "";
      }
   }

   protected static String getCanonicalizedResourcePath(URL var0) {
      if (var0 == null) {
         return "/";
      } else {
         String var1 = var0.getPath();
         if (var1 != null && !var1.isEmpty()) {
            var1 = HttpUtils.urlEncode(var1, true);
            return var1.startsWith("/") ? var1 : "/".concat(var1);
         } else {
            return "/";
         }
      }
   }

   protected static String getStringToSign(String var0, String var1, String var2, String var3, String var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append(var0);
      var5.append("-");
      var5.append(var1);
      var5.append("\n");
      var5.append(var2);
      var5.append("\n");
      var5.append(var3);
      var5.append("\n");
      var5.append(BinaryUtils.toHex(hash(var4)));
      return var5.toString();
   }

   public static byte[] hash(String var0) {
      try {
         MessageDigest var4 = MessageDigest.getInstance("SHA-256");
         var4.update(var0.getBytes("UTF-8"));
         byte[] var3 = var4.digest();
         return var3;
      } catch (Exception var2) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Unable to compute hash while signing request: ");
         var1.append(var2.getMessage());
         throw new RuntimeException(var1.toString(), var2);
      }
   }

   public static byte[] hash(byte[] var0) {
      try {
         MessageDigest var3 = MessageDigest.getInstance("SHA-256");
         var3.update(var0);
         var0 = var3.digest();
         return var0;
      } catch (Exception var2) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Unable to compute hash while signing request: ");
         var1.append(var2.getMessage());
         throw new RuntimeException(var1.toString(), var2);
      }
   }

   protected static byte[] sign(String var0, byte[] var1, String var2) {
      try {
         byte[] var4 = var0.getBytes("UTF-8");
         Mac var3 = Mac.getInstance(var2);
         SecretKeySpec var6 = new SecretKeySpec(var1, var2);
         var3.init(var6);
         byte[] var7 = var3.doFinal(var4);
         return var7;
      } catch (Exception var5) {
         StringBuilder var8 = new StringBuilder();
         var8.append("Unable to calculate a request signature: ");
         var8.append(var5.getMessage());
         throw new RuntimeException(var8.toString(), var5);
      }
   }
}
