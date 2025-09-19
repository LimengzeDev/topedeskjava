package com.android.volley;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class NetworkResponse {
   public final List<Header> allHeaders;
   public final byte[] data;
   public final Map<String, String> headers;
   public final long networkTimeMs;
   public final boolean notModified;
   public final int statusCode;

   private NetworkResponse(int var1, byte[] var2, Map<String, String> var3, List<Header> var4, boolean var5, long var6) {
      this.statusCode = var1;
      this.data = var2;
      this.headers = var3;
      if (var4 == null) {
         this.allHeaders = null;
      } else {
         this.allHeaders = Collections.unmodifiableList(var4);
      }

      this.notModified = var5;
      this.networkTimeMs = var6;
   }

   @Deprecated
   public NetworkResponse(int var1, byte[] var2, Map<String, String> var3, boolean var4) {
      this(var1, var2, var3, var4, 0L);
   }

   @Deprecated
   public NetworkResponse(int var1, byte[] var2, Map<String, String> var3, boolean var4, long var5) {
      this(var1, var2, var3, toAllHeaderList(var3), var4, var5);
   }

   public NetworkResponse(int var1, byte[] var2, boolean var3, long var4, List<Header> var6) {
      this(var1, var2, toHeaderMap(var6), var6, var3, var4);
   }

   public NetworkResponse(byte[] var1) {
      this(200, var1, false, 0L, Collections.emptyList());
   }

   @Deprecated
   public NetworkResponse(byte[] var1, Map<String, String> var2) {
      this(200, var1, var2, false, 0L);
   }

   private static List<Header> toAllHeaderList(Map<String, String> var0) {
      if (var0 == null) {
         return null;
      } else if (var0.isEmpty()) {
         return Collections.emptyList();
      } else {
         ArrayList var1 = new ArrayList(var0.size());
         Iterator var3 = var0.entrySet().iterator();

         while(var3.hasNext()) {
            Map.Entry var2 = (Map.Entry)var3.next();
            var1.add(new Header((String)var2.getKey(), (String)var2.getValue()));
         }

         return var1;
      }
   }

   private static Map<String, String> toHeaderMap(List<Header> var0) {
      if (var0 == null) {
         return null;
      } else if (var0.isEmpty()) {
         return Collections.emptyMap();
      } else {
         TreeMap var1 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
         Iterator var2 = var0.iterator();

         while(var2.hasNext()) {
            Header var3 = (Header)var2.next();
            var1.put(var3.getName(), var3.getValue());
         }

         return var1;
      }
   }
}
