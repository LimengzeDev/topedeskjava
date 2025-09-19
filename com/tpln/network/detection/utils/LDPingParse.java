package com.tpln.network.detection.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LDPingParse {
   public static String getFormattingStr(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      StringBuilder var3;
      if (var1.contains("timeout")) {
         var3 = new StringBuilder();
         var3.append("ping: cannot resolve ");
         var3.append(var0);
         var3.append(": Timeout");
         var2.append(var3.toString());
      } else if (var1.contains("unknown")) {
         var3 = new StringBuilder();
         var3.append("ping: cannot resolve ");
         var3.append(var0);
         var3.append(": Unknown host");
         var2.append(var3.toString());
      } else {
         makePingResponse(var1, var2);
      }

      return var2.toString();
   }

   private static String getIP(String var0) {
      Matcher var1 = Pattern.compile("(?<=\\()([\\d]+\\.)+[\\d]+(?=\\))").matcher(var0);

      for(var0 = null; var1.find(); var0 = var1.group().toString().trim()) {
      }

      return var0;
   }

   private static List<String> getIcmp_seq(String var0) {
      ArrayList var1 = new ArrayList();
      Matcher var2 = Pattern.compile("(?<=icmp_seq=)([0-9]+)(?=\\s)").matcher(var0);

      while(var2.find()) {
         var1.add(var2.group().toString().trim());
      }

      return var1;
   }

   private static List<String> getSumBytes(String var0) {
      ArrayList var1 = new ArrayList();
      Matcher var3 = Pattern.compile("(?<=\\D)([\\s0-9]+)(?=bytes)").matcher(var0);

      while(var3.find()) {
         String var2 = var3.group().toString().trim();
         if (var3.group().toString().trim().matches("\\d+")) {
            var1.add(var2);
         }
      }

      return var1;
   }

   private static List<String> getTTL(String var0) {
      ArrayList var1 = new ArrayList();
      Matcher var2 = Pattern.compile("(?<=ttl=)([0-9]+)(?=\\s)").matcher(var0);

      while(var2.find()) {
         var1.add(var2.group().toString().trim());
      }

      return var1;
   }

   private static List<String> getTime(String var0) {
      ArrayList var1 = new ArrayList();
      Matcher var2 = Pattern.compile("(?<==)([\\.0-9\\s]+)(?=ms)").matcher(var0);

      while(var2.find()) {
         var1.add(var2.group().toString().trim());
      }

      return var1;
   }

   public static void makePingResponse(String var0, StringBuilder var1) {
      String var7 = getIP(var0);
      List var5 = getSumBytes(var0);
      List var6 = getTTL(var0);
      List var8 = getTime(var0);
      List var10 = getIcmp_seq(var0);
      int var3 = var8.size();
      int var2 = 0;

      while(true) {
         int var4 = var3 - 1;
         StringBuilder var9;
         if (var2 >= var4) {
            var9 = new StringBuilder();
            var9.append((String)var5.get(var4));
            var9.append("bytes from ");
            var9.append(var7);
            var9.append(": icmp_seq=#");
            var9.append((String)var10.get(var4));
            var9.append(" ttl=");
            var9.append((String)var6.get(var4));
            var9.append(" time=");
            var9.append((String)var8.get(var4));
            var9.append("ms");
            var1.append(var9.toString());
            return;
         }

         var9 = new StringBuilder();
         var9.append((String)var5.get(var2));
         var9.append("bytes from ");
         var9.append(var7);
         var9.append(": icmp_seq=#");
         var9.append((String)var10.get(var2));
         var9.append(" ttl=");
         var9.append((String)var6.get(var2));
         var9.append(" time=");
         var9.append((String)var8.get(var2));
         var9.append("ms\n");
         var1.append(var9.toString());
         ++var2;
      }
   }
}
