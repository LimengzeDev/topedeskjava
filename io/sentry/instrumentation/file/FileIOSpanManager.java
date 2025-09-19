package io.sentry.instrumentation.file;

import io.sentry.IHub;
import io.sentry.ISpan;
import io.sentry.SpanStatus;
import io.sentry.util.Platform;
import io.sentry.util.StringUtils;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;

final class FileIOSpanManager {
   private long byteCount;
   private final ISpan currentSpan;
   private final File file;
   private final boolean isSendDefaultPii;
   private SpanStatus spanStatus;

   FileIOSpanManager(ISpan var1, File var2, boolean var3) {
      this.spanStatus = SpanStatus.OK;
      this.currentSpan = var1;
      this.file = var2;
      this.isSendDefaultPii = var3;
   }

   private void finishSpan() {
      if (this.currentSpan != null) {
         String var1 = StringUtils.byteCountToString(this.byteCount);
         if (this.file != null) {
            StringBuilder var2 = new StringBuilder();
            var2.append(this.file.getName());
            var2.append(" (");
            var2.append(var1);
            var2.append(")");
            var1 = var2.toString();
            this.currentSpan.setDescription(var1);
            if (Platform.isAndroid() || this.isSendDefaultPii) {
               this.currentSpan.setData("file.path", this.file.getAbsolutePath());
            }
         } else {
            this.currentSpan.setDescription(var1);
         }

         this.currentSpan.setData("file.size", this.byteCount);
         this.currentSpan.finish(this.spanStatus);
      }

   }

   static ISpan startSpan(IHub var0, String var1) {
      ISpan var2 = var0.getSpan();
      if (var2 != null) {
         var2 = var2.startChild(var1);
      } else {
         var2 = null;
      }

      return var2;
   }

   void finish(Closeable var1) throws IOException {
      try {
         var1.close();
      } catch (IOException var4) {
         this.spanStatus = SpanStatus.INTERNAL_ERROR;
         if (this.currentSpan != null) {
            this.currentSpan.setThrowable(var4);
         }

         throw var4;
      } finally {
         this.finishSpan();
      }

   }

   <T> T performIO(FileIOCallable<T> var1) throws IOException {
      IOException var10000;
      label53: {
         int var2;
         Object var10;
         boolean var10001;
         label54: {
            try {
               var10 = var1.call();
               if (var10 instanceof Integer) {
                  var2 = (Integer)var10;
                  break label54;
               }
            } catch (IOException var9) {
               var10000 = var9;
               var10001 = false;
               break label53;
            }

            long var3;
            try {
               if (!(var10 instanceof Long)) {
                  return var10;
               }

               var3 = (Long)var10;
            } catch (IOException var8) {
               var10000 = var8;
               var10001 = false;
               break label53;
            }

            if (var3 == -1L) {
               return var10;
            }

            try {
               this.byteCount += var3;
               return var10;
            } catch (IOException var7) {
               var10000 = var7;
               var10001 = false;
               break label53;
            }
         }

         if (var2 == -1) {
            return var10;
         }

         try {
            this.byteCount += (long)var2;
            return var10;
         } catch (IOException var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      IOException var11 = var10000;
      this.spanStatus = SpanStatus.INTERNAL_ERROR;
      ISpan var5 = this.currentSpan;
      if (var5 != null) {
         var5.setThrowable(var11);
      }

      throw var11;
   }

   @FunctionalInterface
   interface FileIOCallable<T> {
      T call() throws IOException;
   }
}
