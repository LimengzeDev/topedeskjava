package org.mockito.internal.util.io;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.LinkedList;
import org.mockito.exceptions.base.MockitoException;

public final class IOUtil {
   private IOUtil() {
   }

   public static void close(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (IOException var3) {
            StringBuilder var1 = new StringBuilder();
            var1.append("Problems closing stream: ");
            var1.append(var0);
            throw new MockitoException(var1.toString(), var3);
         }
      }

   }

   public static void closeQuietly(Closeable var0) {
      try {
         close(var0);
      } catch (MockitoException var1) {
      }

   }

   public static Collection<String> readLines(InputStream var0) {
      LinkedList var1 = new LinkedList();
      BufferedReader var2 = new BufferedReader(new InputStreamReader(var0, StandardCharsets.UTF_8));

      while(true) {
         IOException var10000;
         label31: {
            boolean var10001;
            String var3;
            try {
               var3 = var2.readLine();
            } catch (IOException var5) {
               var10000 = var5;
               var10001 = false;
               break label31;
            }

            if (var3 == null) {
               return var1;
            }

            try {
               var1.add(var3);
               continue;
            } catch (IOException var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         IOException var6 = var10000;
         StringBuilder var7 = new StringBuilder();
         var7.append("Problems reading from: ");
         var7.append(var0);
         throw new MockitoException(var7.toString(), var6);
      }
   }

   public static void writeText(String param0, File param1) {
      // $FF: Couldn't be decompiled
   }
}
