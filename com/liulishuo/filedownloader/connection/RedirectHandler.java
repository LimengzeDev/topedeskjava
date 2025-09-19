package com.liulishuo.filedownloader.connection;

import com.liulishuo.filedownloader.download.CustomComponentHolder;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class RedirectHandler {
   private static final int HTTP_PERMANENT_REDIRECT = 308;
   private static final int HTTP_TEMPORARY_REDIRECT = 307;
   private static final int MAX_REDIRECT_TIMES = 10;

   private static FileDownloadConnection buildRedirectConnection(Map<String, List<String>> var0, String var1) throws IOException {
      FileDownloadConnection var5 = CustomComponentHolder.getImpl().createConnection(var1);
      Iterator var4 = var0.entrySet().iterator();

      while(true) {
         String var2;
         List var6;
         do {
            if (!var4.hasNext()) {
               return var5;
            }

            Map.Entry var3 = (Map.Entry)var4.next();
            var2 = (String)var3.getKey();
            var6 = (List)var3.getValue();
         } while(var6 == null);

         Iterator var7 = var6.iterator();

         while(var7.hasNext()) {
            var5.addHeader(var2, (String)var7.next());
         }
      }
   }

   private static boolean isRedirect(int var0) {
      boolean var1;
      if (var0 != 301 && var0 != 302 && var0 != 303 && var0 != 300 && var0 != 307 && var0 != 308) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static FileDownloadConnection process(Map<String, List<String>> var0, FileDownloadConnection var1, List<String> var2) throws IOException, IllegalAccessException {
      int var4 = var1.getResponseCode();
      String var6 = var1.getResponseHeaderField("Location");
      ArrayList var7 = new ArrayList();
      int var3 = 0;
      FileDownloadConnection var5 = var1;
      String var8 = var6;

      do {
         if (!isRedirect(var4)) {
            if (var2 != null) {
               var2.addAll(var7);
            }

            return var5;
         }

         if (var8 == null) {
            throw new IllegalAccessException(FileDownloadUtils.formatString("receive %d (redirect) but the location is null with response [%s]", var4, var5.getResponseHeaderFields()));
         }

         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(RedirectHandler.class, "redirect to %s with %d, %s", var8, var4, var7);
         }

         var5.ending();
         var5 = buildRedirectConnection(var0, var8);
         var7.add(var8);
         var5.execute();
         var4 = var5.getResponseCode();
         var8 = var5.getResponseHeaderField("Location");
         ++var3;
      } while(var3 < 10);

      throw new IllegalAccessException(FileDownloadUtils.formatString("redirect too many times! %s", var7));
   }
}
