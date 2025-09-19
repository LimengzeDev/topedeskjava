package com.android.volley;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public interface Cache {
   void clear();

   Entry get(String var1);

   void initialize();

   void invalidate(String var1, boolean var2);

   void put(String var1, Entry var2);

   void remove(String var1);

   public static class Entry {
      public List<Header> allResponseHeaders;
      public byte[] data;
      public String etag;
      public long lastModified;
      public Map<String, String> responseHeaders = Collections.emptyMap();
      public long serverDate;
      public long softTtl;
      public long ttl;

      public boolean isExpired() {
         return this.isExpired(System.currentTimeMillis());
      }

      boolean isExpired(long var1) {
         boolean var3;
         if (this.ttl < var1) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public boolean refreshNeeded() {
         return this.refreshNeeded(System.currentTimeMillis());
      }

      boolean refreshNeeded(long var1) {
         boolean var3;
         if (this.softTtl < var1) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }
   }
}
