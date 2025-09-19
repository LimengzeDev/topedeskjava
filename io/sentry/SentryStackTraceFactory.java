package io.sentry;

import io.sentry.protocol.SentryStackFrame;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

final class SentryStackTraceFactory {
   private final List<String> inAppExcludes;
   private final List<String> inAppIncludes;

   public SentryStackTraceFactory(List<String> var1, List<String> var2) {
      this.inAppExcludes = var1;
      this.inAppIncludes = var2;
   }

   List<SentryStackFrame> getStackFrames(StackTraceElement[] var1) {
      ArrayList var8;
      if (var1 != null && var1.length > 0) {
         ArrayList var4 = new ArrayList();
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            StackTraceElement var6 = var1[var2];
            if (var6 != null) {
               String var7 = var6.getClassName();
               if (!var7.startsWith("io.sentry.") || var7.startsWith("io.sentry.samples.") || var7.startsWith("io.sentry.mobile.")) {
                  SentryStackFrame var5 = new SentryStackFrame();
                  var5.setInApp(this.isInApp(var7));
                  var5.setModule(var7);
                  var5.setFunction(var6.getMethodName());
                  var5.setFilename(var6.getFileName());
                  if (var6.getLineNumber() >= 0) {
                     var5.setLineno(var6.getLineNumber());
                  }

                  var5.setNative(var6.isNativeMethod());
                  var4.add(var5);
               }
            }
         }

         Collections.reverse(var4);
         var8 = var4;
      } else {
         var8 = null;
      }

      return var8;
   }

   boolean isInApp(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         List var2 = this.inAppIncludes;
         Iterator var3;
         if (var2 != null) {
            var3 = var2.iterator();

            while(var3.hasNext()) {
               if (var1.startsWith((String)var3.next())) {
                  return true;
               }
            }
         }

         var2 = this.inAppExcludes;
         if (var2 != null) {
            var3 = var2.iterator();

            while(var3.hasNext() && !var1.startsWith((String)var3.next())) {
            }
         }

         return false;
      } else {
         return true;
      }
   }
}
