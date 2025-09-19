package io.netty.handler.ssl;

import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class CipherSuiteConverter {
   private static final Pattern JAVA_AES_CBC_PATTERN = Pattern.compile("^(AES)_([0-9]+)_CBC$");
   private static final Pattern JAVA_AES_PATTERN = Pattern.compile("^(AES)_([0-9]+)_(.*)$");
   private static final Pattern JAVA_CIPHERSUITE_PATTERN = Pattern.compile("^(?:TLS|SSL)_((?:(?!_WITH_).)+)_WITH_(.*)_(.*)$");
   private static final Pattern OPENSSL_AES_CBC_PATTERN = Pattern.compile("^(AES)([0-9]+)$");
   private static final Pattern OPENSSL_AES_PATTERN = Pattern.compile("^(AES)([0-9]+)-(.*)$");
   private static final Pattern OPENSSL_CIPHERSUITE_PATTERN = Pattern.compile("^(?:((?:(?:EXP-)?(?:(?:DHE|EDH|ECDH|ECDHE|SRP|RSA)-(?:DSS|RSA|ECDSA|PSK)|(?:ADH|AECDH|KRB5|PSK|SRP)))|EXP)-)?(.*)-(.*)$");
   private static final ConcurrentMap<String, String> j2o = PlatformDependent.newConcurrentHashMap();
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(CipherSuiteConverter.class);
   private static final ConcurrentMap<String, Map<String, String>> o2j = PlatformDependent.newConcurrentHashMap();

   private CipherSuiteConverter() {
   }

   private static String cacheFromJava(String var0) {
      String var2 = toOpenSslUncached(var0);
      if (var2 == null) {
         return null;
      } else {
         j2o.putIfAbsent(var0, var2);
         String var3 = var0.substring(4);
         HashMap var1 = new HashMap(4);
         var1.put("", var3);
         StringBuilder var4 = new StringBuilder();
         var4.append("SSL_");
         var4.append(var3);
         var1.put("SSL", var4.toString());
         var4 = new StringBuilder();
         var4.append("TLS_");
         var4.append(var3);
         var1.put("TLS", var4.toString());
         o2j.put(var2, var1);
         logger.debug("Cipher suite mapping: {} => {}", var0, var2);
         return var2;
      }
   }

   private static Map<String, String> cacheFromOpenSsl(String var0) {
      String var3 = toJavaUncached(var0);
      if (var3 == null) {
         return null;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("SSL_");
         var1.append(var3);
         String var5 = var1.toString();
         StringBuilder var2 = new StringBuilder();
         var2.append("TLS_");
         var2.append(var3);
         String var4 = var2.toString();
         HashMap var6 = new HashMap(4);
         var6.put("", var3);
         var6.put("SSL", var5);
         var6.put("TLS", var4);
         o2j.putIfAbsent(var0, var6);
         ConcurrentMap var7 = j2o;
         var7.putIfAbsent(var4, var0);
         var7.putIfAbsent(var5, var0);
         InternalLogger var8 = logger;
         var8.debug("Cipher suite mapping: {} => {}", var4, var0);
         var8.debug("Cipher suite mapping: {} => {}", var5, var0);
         return var6;
      }
   }

   static void clearCache() {
      j2o.clear();
      o2j.clear();
   }

   static boolean isJ2OCached(String var0, String var1) {
      return var1.equals(j2o.get(var0));
   }

   static boolean isO2JCached(String var0, String var1, String var2) {
      Map var3 = (Map)o2j.get(var0);
      return var3 == null ? false : var2.equals(var3.get(var1));
   }

   static String toJava(String var0, String var1) {
      Map var3 = (Map)o2j.get(var0);
      Map var2 = var3;
      if (var3 == null) {
         Map var4 = cacheFromOpenSsl(var0);
         var2 = var4;
         if (var4 == null) {
            return null;
         }
      }

      String var6 = (String)var2.get(var1);
      var0 = var6;
      if (var6 == null) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var1);
         var5.append('_');
         var5.append((String)var2.get(""));
         var0 = var5.toString();
      }

      return var0;
   }

   private static String toJavaBulkCipher(String var0, boolean var1) {
      if (var0.startsWith("AES")) {
         Matcher var2 = OPENSSL_AES_CBC_PATTERN.matcher(var0);
         if (var2.matches()) {
            return var2.replaceFirst("$1_$2_CBC");
         }

         var2 = OPENSSL_AES_PATTERN.matcher(var0);
         if (var2.matches()) {
            return var2.replaceFirst("$1_$2_$3");
         }
      }

      if ("DES-CBC3".equals(var0)) {
         return "3DES_EDE_CBC";
      } else if ("RC4".equals(var0)) {
         return var1 ? "RC4_40" : "RC4_128";
      } else if ("DES-CBC".equals(var0)) {
         return var1 ? "DES_CBC_40" : "DES_CBC";
      } else if ("RC2-CBC".equals(var0)) {
         return var1 ? "RC2_CBC_40" : "RC2_CBC";
      } else {
         return var0.replace('-', '_');
      }
   }

   private static String toJavaHandshakeAlgo(String var0, boolean var1) {
      String var2;
      if (var0.isEmpty()) {
         var2 = "RSA";
      } else if ("ADH".equals(var0)) {
         var2 = "DH_anon";
      } else {
         var2 = var0;
         if ("AECDH".equals(var0)) {
            var2 = "ECDH_anon";
         }
      }

      var2 = var2.replace('-', '_');
      var0 = var2;
      if (var1) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var2);
         var3.append("_EXPORT");
         var0 = var3.toString();
      }

      return var0;
   }

   private static String toJavaHmacAlgo(String var0) {
      return var0;
   }

   static String toJavaUncached(String var0) {
      Matcher var3 = OPENSSL_CIPHERSUITE_PATTERN.matcher(var0);
      if (!var3.matches()) {
         return null;
      } else {
         boolean var1;
         String var2;
         label24: {
            var1 = true;
            var2 = var3.group(1);
            if (var2 == null) {
               var0 = "";
            } else {
               if (var2.startsWith("EXP-")) {
                  var0 = var2.substring(4);
                  break label24;
               }

               var0 = var2;
               if ("EXP".equals(var2)) {
                  var0 = "";
                  break label24;
               }
            }

            var1 = false;
         }

         var0 = toJavaHandshakeAlgo(var0, var1);
         String var4 = toJavaBulkCipher(var3.group(2), var1);
         var2 = toJavaHmacAlgo(var3.group(3));
         StringBuilder var6 = new StringBuilder();
         var6.append(var0);
         var6.append("_WITH_");
         var6.append(var4);
         var6.append('_');
         var6.append(var2);
         var2 = var6.toString();
         var0 = var2;
         if (var4.contains("CHACHA20")) {
            StringBuilder var5 = new StringBuilder();
            var5.append(var2);
            var5.append("_SHA256");
            var0 = var5.toString();
         }

         return var0;
      }
   }

   static String toOpenSsl(Iterable<String> var0) {
      StringBuilder var2 = new StringBuilder();
      Iterator var3 = var0.iterator();

      while(var3.hasNext()) {
         String var4 = (String)var3.next();
         if (var4 == null) {
            break;
         }

         String var1 = toOpenSsl(var4);
         if (var1 != null) {
            var4 = var1;
         }

         var2.append(var4);
         var2.append(':');
      }

      if (var2.length() > 0) {
         var2.setLength(var2.length() - 1);
         return var2.toString();
      } else {
         return "";
      }
   }

   static String toOpenSsl(String var0) {
      String var1 = (String)j2o.get(var0);
      return var1 != null ? var1 : cacheFromJava(var0);
   }

   private static String toOpenSslBulkCipher(String var0) {
      if (var0.startsWith("AES_")) {
         Matcher var1 = JAVA_AES_CBC_PATTERN.matcher(var0);
         if (var1.matches()) {
            return var1.replaceFirst("$1$2");
         }

         var1 = JAVA_AES_PATTERN.matcher(var0);
         if (var1.matches()) {
            return var1.replaceFirst("$1$2-$3");
         }
      }

      if ("3DES_EDE_CBC".equals(var0)) {
         return "DES-CBC3";
      } else if (!"RC4_128".equals(var0) && !"RC4_40".equals(var0)) {
         if (!"DES40_CBC".equals(var0) && !"DES_CBC_40".equals(var0)) {
            return "RC2_CBC_40".equals(var0) ? "RC2-CBC" : var0.replace('_', '-');
         } else {
            return "DES-CBC";
         }
      } else {
         return "RC4";
      }
   }

   private static String toOpenSslHandshakeAlgo(String var0) {
      boolean var1 = var0.endsWith("_EXPORT");
      String var2 = var0;
      if (var1) {
         var2 = var0.substring(0, var0.length() - 7);
      }

      if ("RSA".equals(var2)) {
         var0 = "";
      } else {
         var0 = var2;
         if (var2.endsWith("_anon")) {
            StringBuilder var3 = new StringBuilder();
            var3.append('A');
            var3.append(var2.substring(0, var2.length() - 5));
            var0 = var3.toString();
         }
      }

      var2 = var0;
      if (var1) {
         if (var0.isEmpty()) {
            var2 = "EXP";
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("EXP-");
            var4.append(var0);
            var2 = var4.toString();
         }
      }

      return var2.replace('_', '-');
   }

   private static String toOpenSslHmacAlgo(String var0) {
      return var0;
   }

   static String toOpenSslUncached(String var0) {
      Matcher var2 = JAVA_CIPHERSUITE_PATTERN.matcher(var0);
      if (!var2.matches()) {
         return null;
      } else {
         String var1 = toOpenSslHandshakeAlgo(var2.group(1));
         var0 = toOpenSslBulkCipher(var2.group(2));
         String var5 = toOpenSslHmacAlgo(var2.group(3));
         if (var1.isEmpty()) {
            StringBuilder var4 = new StringBuilder();
            var4.append(var0);
            var4.append('-');
            var4.append(var5);
            return var4.toString();
         } else if (var0.contains("CHACHA20")) {
            StringBuilder var6 = new StringBuilder();
            var6.append(var1);
            var6.append('-');
            var6.append(var0);
            return var6.toString();
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append(var1);
            var3.append('-');
            var3.append(var0);
            var3.append('-');
            var3.append(var5);
            return var3.toString();
         }
      }
   }
}
