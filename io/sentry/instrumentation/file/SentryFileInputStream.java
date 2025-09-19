package io.sentry.instrumentation.file;

import io.sentry.HubAdapter;
import io.sentry.IHub;
import io.sentry.ISpan;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

public final class SentryFileInputStream extends FileInputStream {
   private final FileInputStream delegate;
   private final FileIOSpanManager spanManager;

   private SentryFileInputStream(FileInputStreamInitData var1) throws FileNotFoundException {
      super(getFileDescriptor(var1.delegate));
      this.spanManager = new FileIOSpanManager(var1.span, var1.file, var1.isSendDefaultPii);
      this.delegate = var1.delegate;
   }

   // $FF: synthetic method
   SentryFileInputStream(FileInputStreamInitData var1, Object var2) throws FileNotFoundException {
      this(var1);
   }

   private SentryFileInputStream(FileInputStreamInitData var1, FileDescriptor var2) {
      super(var2);
      this.spanManager = new FileIOSpanManager(var1.span, var1.file, var1.isSendDefaultPii);
      this.delegate = var1.delegate;
   }

   // $FF: synthetic method
   SentryFileInputStream(FileInputStreamInitData var1, FileDescriptor var2, Object var3) {
      this(var1, var2);
   }

   public SentryFileInputStream(File var1) throws FileNotFoundException {
      this((File)var1, (IHub)HubAdapter.getInstance());
   }

   SentryFileInputStream(File var1, IHub var2) throws FileNotFoundException {
      this(init((File)var1, (FileInputStream)null, var2));
   }

   public SentryFileInputStream(FileDescriptor var1) {
      this((FileDescriptor)var1, (IHub)HubAdapter.getInstance());
   }

   SentryFileInputStream(FileDescriptor var1, IHub var2) {
      this(init((FileDescriptor)var1, (FileInputStream)null, var2), var1);
   }

   public SentryFileInputStream(String var1) throws FileNotFoundException {
      File var2;
      if (var1 != null) {
         var2 = new File(var1);
      } else {
         var2 = null;
      }

      this((File)var2, (IHub)HubAdapter.getInstance());
   }

   private static FileDescriptor getFileDescriptor(FileInputStream var0) throws FileNotFoundException {
      try {
         FileDescriptor var2 = var0.getFD();
         return var2;
      } catch (IOException var1) {
         throw new FileNotFoundException("No file descriptor");
      }
   }

   private static FileInputStreamInitData init(File var0, FileInputStream var1, IHub var2) throws FileNotFoundException {
      ISpan var4 = FileIOSpanManager.startSpan(var2, "file.read");
      FileInputStream var3 = var1;
      if (var1 == null) {
         var3 = new FileInputStream(var0);
      }

      return new FileInputStreamInitData(var0, var4, var3, var2.getOptions().isSendDefaultPii());
   }

   private static FileInputStreamInitData init(FileDescriptor var0, FileInputStream var1, IHub var2) {
      ISpan var4 = FileIOSpanManager.startSpan(var2, "file.read");
      FileInputStream var3 = var1;
      if (var1 == null) {
         var3 = new FileInputStream(var0);
      }

      return new FileInputStreamInitData((File)null, var4, var3, var2.getOptions().isSendDefaultPii());
   }

   public void close() throws IOException {
      this.spanManager.finish(this.delegate);
   }

   // $FF: synthetic method
   public Integer lambda$read$0$io_sentry_instrumentation_file_SentryFileInputStream/* $FF was: lambda$read$0$io-sentry-instrumentation-file-SentryFileInputStream*/(AtomicInteger var1) throws IOException {
      int var2 = this.delegate.read();
      var1.set(var2);
      byte var3;
      if (var2 != -1) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      return Integer.valueOf(var3);
   }

   // $FF: synthetic method
   public Integer lambda$read$1$io_sentry_instrumentation_file_SentryFileInputStream/* $FF was: lambda$read$1$io-sentry-instrumentation-file-SentryFileInputStream*/(byte[] var1) throws IOException {
      return this.delegate.read(var1);
   }

   // $FF: synthetic method
   public Integer lambda$read$2$io_sentry_instrumentation_file_SentryFileInputStream/* $FF was: lambda$read$2$io-sentry-instrumentation-file-SentryFileInputStream*/(byte[] var1, int var2, int var3) throws IOException {
      return this.delegate.read(var1, var2, var3);
   }

   // $FF: synthetic method
   public Long lambda$skip$3$io_sentry_instrumentation_file_SentryFileInputStream/* $FF was: lambda$skip$3$io-sentry-instrumentation-file-SentryFileInputStream*/(long var1) throws IOException {
      return this.delegate.skip(var1);
   }

   public int read() throws IOException {
      AtomicInteger var1 = new AtomicInteger(0);
      this.spanManager.performIO(new SentryFileInputStream$$ExternalSyntheticLambda1(this, var1));
      return var1.get();
   }

   public int read(byte[] var1) throws IOException {
      return (Integer)this.spanManager.performIO(new SentryFileInputStream$$ExternalSyntheticLambda2(this, var1));
   }

   public int read(byte[] var1, int var2, int var3) throws IOException {
      return (Integer)this.spanManager.performIO(new SentryFileInputStream$$ExternalSyntheticLambda3(this, var1, var2, var3));
   }

   public long skip(long var1) throws IOException {
      return (Long)this.spanManager.performIO(new SentryFileInputStream$$ExternalSyntheticLambda0(this, var1));
   }

   public static final class Factory {
      public static FileInputStream create(FileInputStream var0, File var1) throws FileNotFoundException {
         return new SentryFileInputStream(SentryFileInputStream.init((File)var1, var0, HubAdapter.getInstance()));
      }

      static FileInputStream create(FileInputStream var0, File var1, IHub var2) throws FileNotFoundException {
         return new SentryFileInputStream(SentryFileInputStream.init(var1, var0, var2));
      }

      public static FileInputStream create(FileInputStream var0, FileDescriptor var1) {
         return new SentryFileInputStream(SentryFileInputStream.init((FileDescriptor)var1, var0, HubAdapter.getInstance()), var1);
      }

      public static FileInputStream create(FileInputStream var0, String var1) throws FileNotFoundException {
         File var2;
         if (var1 != null) {
            var2 = new File(var1);
         } else {
            var2 = null;
         }

         return new SentryFileInputStream(SentryFileInputStream.init((File)var2, var0, HubAdapter.getInstance()));
      }
   }
}
