package io.netty.util;

import io.netty.util.internal.ObjectUtil;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class DomainNameMappingBuilder<V> {
   private final V defaultValue;
   private final Map<String, V> map;

   public DomainNameMappingBuilder(int var1, V var2) {
      this.defaultValue = ObjectUtil.checkNotNull(var2, "defaultValue");
      this.map = new LinkedHashMap(var1);
   }

   public DomainNameMappingBuilder(V var1) {
      this(4, var1);
   }

   public DomainNameMappingBuilder<V> add(String var1, V var2) {
      this.map.put(ObjectUtil.checkNotNull(var1, "hostname"), ObjectUtil.checkNotNull(var2, "output"));
      return this;
   }

   public DomainNameMapping<V> build() {
      return new ImmutableDomainNameMapping(this.defaultValue, this.map);
   }

   private static final class ImmutableDomainNameMapping<V> extends DomainNameMapping<V> {
      private static final int REPR_CONST_PART_LENGTH = 46;
      private static final String REPR_HEADER = "ImmutableDomainNameMapping(default: ";
      private static final String REPR_MAP_CLOSING = "})";
      private static final String REPR_MAP_OPENING = ", map: {";
      private final String[] domainNamePatterns;
      private final Map<String, V> map;
      private final V[] values;

      private ImmutableDomainNameMapping(V var1, Map<String, V> var2) {
         super((Map)null, var1);
         Set var4 = var2.entrySet();
         int var3 = var4.size();
         this.domainNamePatterns = new String[var3];
         this.values = (Object[])(new Object[var3]);
         LinkedHashMap var6 = new LinkedHashMap(var2.size());
         Iterator var8 = var4.iterator();

         for(var3 = 0; var8.hasNext(); ++var3) {
            Map.Entry var5 = (Map.Entry)var8.next();
            String var7 = normalizeHostname((String)var5.getKey());
            Object var9 = var5.getValue();
            this.domainNamePatterns[var3] = var7;
            this.values[var3] = var9;
            var6.put(var7, var9);
         }

         this.map = Collections.unmodifiableMap(var6);
      }

      // $FF: synthetic method
      ImmutableDomainNameMapping(Object var1, Map var2, Object var3) {
         this(var1, var2);
      }

      private StringBuilder appendMapping(StringBuilder var1, int var2) {
         return appendMapping(var1, this.domainNamePatterns[var2], this.values[var2].toString());
      }

      private static StringBuilder appendMapping(StringBuilder var0, String var1, String var2) {
         var0.append(var1);
         var0.append('=');
         var0.append(var2);
         return var0;
      }

      private static int estimateBufferSize(int var0, int var1, int var2) {
         return REPR_CONST_PART_LENGTH + var0 + (int)((double)(var2 * var1) * 1.1);
      }

      @Deprecated
      public DomainNameMapping<V> add(String var1, V var2) {
         throw new UnsupportedOperationException("Immutable DomainNameMapping does not support modification after initial creation");
      }

      public Map<String, V> asMap() {
         return this.map;
      }

      public V map(String var1) {
         if (var1 != null) {
            var1 = normalizeHostname(var1);
            int var3 = this.domainNamePatterns.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               if (matches(this.domainNamePatterns[var2], var1)) {
                  return this.values[var2];
               }
            }
         }

         return this.defaultValue;
      }

      public String toString() {
         String var4 = this.defaultValue.toString();
         String[] var5 = this.domainNamePatterns;
         int var2 = var5.length;
         if (var2 == 0) {
            StringBuilder var9 = new StringBuilder();
            var9.append("ImmutableDomainNameMapping(default: ");
            var9.append(var4);
            var9.append(", map: {");
            var9.append("})");
            return var9.toString();
         } else {
            String var8 = var5[0];
            String var7 = this.values[0].toString();
            int var3 = var8.length();
            int var1 = var7.length();
            StringBuilder var6 = new StringBuilder(estimateBufferSize(var4.length(), var2, var3 + var1 + 3));
            var6.append("ImmutableDomainNameMapping(default: ");
            var6.append(var4);
            var6.append(", map: {");
            appendMapping(var6, var8, var7);

            for(var1 = 1; var1 < var2; ++var1) {
               var6.append(", ");
               this.appendMapping(var6, var1);
            }

            var6.append("})");
            return var6.toString();
         }
      }
   }
}
