package io.sentry.instrumentation.file;

import io.sentry.ISpan;
import java.io.File;
import java.io.FileOutputStream;

final class FileOutputStreamInitData {
   final boolean append;
   final FileOutputStream delegate;
   final File file;
   final boolean isSendDefaultPii;
   final ISpan span;

   FileOutputStreamInitData(File var1, boolean var2, ISpan var3, FileOutputStream var4, boolean var5) {
      this.file = var1;
      this.append = var2;
      this.span = var3;
      this.delegate = var4;
      this.isSendDefaultPii = var5;
   }
}
