package io.sentry.instrumentation.file;

import io.sentry.ISpan;
import java.io.File;
import java.io.FileInputStream;

final class FileInputStreamInitData {
   final FileInputStream delegate;
   final File file;
   final boolean isSendDefaultPii;
   final ISpan span;

   FileInputStreamInitData(File var1, ISpan var2, FileInputStream var3, boolean var4) {
      this.file = var1;
      this.span = var2;
      this.delegate = var3;
      this.isSendDefaultPii = var4;
   }
}
