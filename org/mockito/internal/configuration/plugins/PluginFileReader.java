package org.mockito.internal.configuration.plugins;

import java.io.InputStream;
import java.util.Iterator;
import org.mockito.internal.util.io.IOUtil;

class PluginFileReader {
   private static String stripCommentAndWhitespace(String var0) {
      int var1 = var0.indexOf(35);
      String var2 = var0;
      if (var1 != -1) {
         var2 = var0.substring(0, var1);
      }

      return var2.trim();
   }

   String readPluginClass(InputStream var1) {
      Iterator var3 = IOUtil.readLines(var1).iterator();

      String var2;
      do {
         if (!var3.hasNext()) {
            return null;
         }

         var2 = stripCommentAndWhitespace((String)var3.next());
      } while(var2.length() <= 0);

      return var2;
   }
}
