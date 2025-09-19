package io.netty.handler.ssl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public final class SupportedCipherSuiteFilter implements CipherSuiteFilter {
   public static final SupportedCipherSuiteFilter INSTANCE = new SupportedCipherSuiteFilter();

   private SupportedCipherSuiteFilter() {
   }

   public String[] filterCipherSuites(Iterable<String> var1, List<String> var2, Set<String> var3) {
      Objects.requireNonNull(var2, "defaultCiphers");
      Objects.requireNonNull(var3, "supportedCiphers");
      ArrayList var6;
      if (var1 == null) {
         ArrayList var4 = new ArrayList(var2.size());
         var1 = var2;
         var6 = var4;
      } else {
         var6 = new ArrayList(var3.size());
      }

      Iterator var5 = ((Iterable)var1).iterator();

      while(var5.hasNext()) {
         String var7 = (String)var5.next();
         if (var7 == null) {
            break;
         }

         if (var3.contains(var7)) {
            var6.add(var7);
         }
      }

      return (String[])var6.toArray(new String[var6.size()]);
   }
}
