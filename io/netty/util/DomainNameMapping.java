package io.netty.util;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.IDN;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class DomainNameMapping<V> implements Mapping<String, V> {
   final V defaultValue;
   private final Map<String, V> map;
   private final Map<String, V> unmodifiableMap;

   @Deprecated
   public DomainNameMapping(int var1, V var2) {
      this(new LinkedHashMap(var1), var2);
   }

   @Deprecated
   public DomainNameMapping(V var1) {
      this(4, var1);
   }

   DomainNameMapping(Map<String, V> var1, V var2) {
      this.defaultValue = ObjectUtil.checkNotNull(var2, "defaultValue");
      this.map = var1;
      if (var1 != null) {
         var1 = Collections.unmodifiableMap(var1);
      } else {
         var1 = null;
      }

      this.unmodifiableMap = var1;
   }

   static boolean matches(String var0, String var1) {
      if (!var0.startsWith("*.")) {
         return var0.equals(var1);
      } else {
         int var2 = var1.length();
         boolean var3 = false;
         if (var0.regionMatches(2, var1, 0, var2) || StringUtil.commonSuffixOfLength(var1, var0, var0.length() - 1)) {
            var3 = true;
         }

         return var3;
      }
   }

   private static boolean needsNormalization(String var0) {
      int var2 = var0.length();

      for(int var1 = 0; var1 < var2; ++var1) {
         if (var0.charAt(var1) > 127) {
            return true;
         }
      }

      return false;
   }

   static String normalizeHostname(String var0) {
      String var1 = var0;
      if (needsNormalization(var0)) {
         var1 = IDN.toASCII(var0, 1);
      }

      return var1.toLowerCase(Locale.US);
   }

   @Deprecated
   public DomainNameMapping<V> add(String var1, V var2) {
      this.map.put(normalizeHostname((String)ObjectUtil.checkNotNull(var1, "hostname")), ObjectUtil.checkNotNull(var2, "output"));
      return this;
   }

   public Map<String, V> asMap() {
      return this.unmodifiableMap;
   }

   public V map(String var1) {
      if (var1 != null) {
         String var3 = normalizeHostname(var1);
         Iterator var4 = this.map.entrySet().iterator();

         while(var4.hasNext()) {
            Map.Entry var2 = (Map.Entry)var4.next();
            if (matches((String)var2.getKey(), var3)) {
               return var2.getValue();
            }
         }
      }

      return this.defaultValue;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("(default: ");
      var1.append(this.defaultValue);
      var1.append(", map: ");
      var1.append(this.map);
      var1.append(')');
      return var1.toString();
   }
}
