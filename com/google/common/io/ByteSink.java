package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;

public abstract class ByteSink {
   protected ByteSink() {
   }

   public CharSink asCharSink(Charset var1) {
      return new AsCharSink(this, var1);
   }

   public OutputStream openBufferedStream() throws IOException {
      OutputStream var1 = this.openStream();
      BufferedOutputStream var2;
      if (var1 instanceof BufferedOutputStream) {
         var2 = (BufferedOutputStream)var1;
      } else {
         var2 = new BufferedOutputStream(var1);
      }

      return var2;
   }

   public abstract OutputStream openStream() throws IOException;

   public void write(byte[] var1) throws IOException {
      Preconditions.checkNotNull(var1);
      Closer var2 = Closer.create();

      try {
         OutputStream var3 = (OutputStream)var2.register(this.openStream());
         var3.write(var1);
         var3.flush();
      } catch (Throwable var9) {
         Throwable var10 = var9;

         try {
            throw var2.rethrow(var10);
         } finally {
            var2.close();
         }
      }

      var2.close();
   }

   public long writeFrom(InputStream var1) throws IOException {
      Preconditions.checkNotNull(var1);
      Closer var4 = Closer.create();

      long var2;
      try {
         OutputStream var5 = (OutputStream)var4.register(this.openStream());
         var2 = ByteStreams.copy(var1, var5);
         var5.flush();
      } catch (Throwable var11) {
         Throwable var12 = var11;

         try {
            throw var4.rethrow(var12);
         } finally {
            var4.close();
         }
      }

      var4.close();
      return var2;
   }

   private final class AsCharSink extends CharSink {
      private final Charset charset;
      final ByteSink this$0;

      private AsCharSink(ByteSink var1, Charset var2) {
         this.this$0 = var1;
         this.charset = (Charset)Preconditions.checkNotNull(var2);
      }

      // $FF: synthetic method
      AsCharSink(ByteSink var1, Charset var2, Object var3) {
         this(var1, var2);
      }

      public Writer openStream() throws IOException {
         return new OutputStreamWriter(this.this$0.openStream(), this.charset);
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.this$0.toString());
         var1.append(".asCharSink(");
         var1.append(this.charset);
         var1.append(")");
         return var1.toString();
      }
   }
}
