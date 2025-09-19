package io.netty.handler.ssl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public final class IdentityCipherSuiteFilter implements CipherSuiteFilter {
   public static final IdentityCipherSuiteFilter INSTANCE = new IdentityCipherSuiteFilter(true);
   public static final IdentityCipherSuiteFilter INSTANCE_DEFAULTING_TO_SUPPORTED_CIPHERS = new IdentityCipherSuiteFilter(false);
   private final boolean defaultToDefaultCiphers;

   private IdentityCipherSuiteFilter(boolean var1) {
      this.defaultToDefaultCiphers = var1;
   }

   public String[] filterCipherSuites(Iterable<String> var1, List<String> var2, Set<String> var3) {
      if (var1 == null) {
         String[] var5;
         if (this.defaultToDefaultCiphers) {
            var5 = (String[])var2.toArray(new String[var2.size()]);
         } else {
            var5 = (String[])var3.toArray(new String[var3.size()]);
         }

         return var5;
      } else {
         ArrayList var6 = new ArrayList(var3.size());
         Iterator var4 = var1.iterator();

         while(var4.hasNext()) {
            String var7 = (String)var4.next();
            if (var7 == null) {
               break;
            }

            var6.add(var7);
         }

         return (String[])var6.toArray(new String[var6.size()]);
      }
   }
}
