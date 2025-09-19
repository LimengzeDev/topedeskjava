package io.netty.handler.ssl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SNIHostName;
import javax.net.ssl.SNIMatcher;
import javax.net.ssl.SNIServerName;
import javax.net.ssl.SSLParameters;

final class Java8SslUtils {
   private Java8SslUtils() {
   }

   static boolean checkSniHostnameMatch(Collection<?> var0, String var1) {
      if (var0 != null && !var0.isEmpty()) {
         SNIHostName var4 = new SNIHostName(var1);
         Iterator var3 = var0.iterator();

         SNIMatcher var2;
         do {
            if (!var3.hasNext()) {
               return false;
            }

            var2 = (SNIMatcher)var3.next();
         } while(var2.getType() != 0 || !var2.matches(var4));

         return true;
      } else {
         return true;
      }
   }

   static List<String> getSniHostNames(SSLParameters var0) {
      List var3 = var0.getServerNames();
      if (var3 != null && !var3.isEmpty()) {
         ArrayList var1 = new ArrayList(var3.size());
         Iterator var2 = var3.iterator();

         while(var2.hasNext()) {
            SNIServerName var4 = (SNIServerName)var2.next();
            if (!(var4 instanceof SNIHostName)) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Only ");
               var5.append(SNIHostName.class.getName());
               var5.append(" instances are supported, but found: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            }

            var1.add(((SNIHostName)var4).getAsciiName());
         }

         return var1;
      } else {
         return Collections.emptyList();
      }
   }

   static boolean getUseCipherSuitesOrder(SSLParameters var0) {
      return var0.getUseCipherSuitesOrder();
   }

   static void setSNIMatchers(SSLParameters var0, Collection<?> var1) {
      var0.setSNIMatchers(var1);
   }

   static void setSniHostNames(SSLParameters var0, List<String> var1) {
      ArrayList var2 = new ArrayList(var1.size());
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         var2.add(new SNIHostName((String)var3.next()));
      }

      var0.setServerNames(var2);
   }

   static void setUseCipherSuitesOrder(SSLParameters var0, boolean var1) {
      var0.setUseCipherSuitesOrder(var1);
   }
}
