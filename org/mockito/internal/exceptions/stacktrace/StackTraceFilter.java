package org.mockito.internal.exceptions.stacktrace;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import org.mockito.exceptions.stacktrace.StackTraceCleaner;
import org.mockito.internal.configuration.plugins.Plugins;

public class StackTraceFilter implements Serializable {
   private static final StackTraceCleaner CLEANER = Plugins.getStackTraceCleanerProvider().getStackTraceCleaner(new DefaultStackTraceCleaner());
   private static Method GET_STACK_TRACE_ELEMENT;
   private static Object JAVA_LANG_ACCESS;
   static final long serialVersionUID = -5499819791513105700L;

   static {
      try {
         JAVA_LANG_ACCESS = Class.forName("sun.misc.SharedSecrets").getMethod("getJavaLangAccess").invoke((Object)null);
         GET_STACK_TRACE_ELEMENT = Class.forName("sun.misc.JavaLangAccess").getMethod("getStackTraceElement", Throwable.class, Integer.TYPE);
      } catch (Exception var1) {
      }

   }

   public StackTraceElement[] filter(StackTraceElement[] var1, boolean var2) {
      ArrayList var5 = new ArrayList();
      int var4 = var1.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         StackTraceElement var6 = var1[var3];
         if (CLEANER.isIn(var6)) {
            var5.add(var6);
         }
      }

      return (StackTraceElement[])var5.toArray(new StackTraceElement[var5.size()]);
   }

   public StackTraceElement filterFirst(Throwable var1, boolean var2) {
      boolean var5 = var2;
      int var3;
      StackTraceElement var7;
      if (GET_STACK_TRACE_ELEMENT != null) {
         var3 = 0;

         while(true) {
            boolean var6;
            try {
               var7 = (StackTraceElement)GET_STACK_TRACE_ELEMENT.invoke(JAVA_LANG_ACCESS, var1, var3);
               var6 = CLEANER.isIn(var7);
            } catch (Exception var8) {
               var5 = var2;
               break;
            }

            var5 = var2;
            if (var6) {
               if (!var2) {
                  return var7;
               }

               var5 = false;
            }

            ++var3;
            var2 = var5;
         }
      }

      StackTraceElement[] var9 = var1.getStackTrace();
      int var4 = var9.length;

      for(var3 = 0; var3 < var4; var5 = var2) {
         var7 = var9[var3];
         var2 = var5;
         if (CLEANER.isIn(var7)) {
            if (!var5) {
               return var7;
            }

            var2 = false;
         }

         ++var3;
      }

      return null;
   }

   public String findSourceFile(StackTraceElement[] var1, String var2) {
      int var4 = var1.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         StackTraceElement var5 = var1[var3];
         if (CLEANER.isIn(var5)) {
            return var5.getFileName();
         }
      }

      return var2;
   }
}
