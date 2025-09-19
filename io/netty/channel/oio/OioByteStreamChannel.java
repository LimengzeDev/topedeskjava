package io.netty.channel.oio;

import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.FileRegion;
import io.netty.channel.RecvByteBufAllocator;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.Channels;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.NotYetConnectedException;
import java.nio.channels.WritableByteChannel;
import java.util.Objects;

public abstract class OioByteStreamChannel extends AbstractOioByteChannel {
   private static final InputStream CLOSED_IN = new InputStream() {
      public int read() {
         return -1;
      }
   };
   private static final OutputStream CLOSED_OUT = new OutputStream() {
      public void write(int var1) throws IOException {
         throw new ClosedChannelException();
      }
   };
   private InputStream is;
   private OutputStream os;
   private WritableByteChannel outChannel;

   protected OioByteStreamChannel(Channel var1) {
      super(var1);
   }

   private static void checkEOF(FileRegion var0) throws IOException {
      if (var0.transferred() < var0.count()) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Expected to be able to write ");
         var1.append(var0.count());
         var1.append(" bytes, but only wrote ");
         var1.append(var0.transferred());
         throw new EOFException(var1.toString());
      }
   }

   protected final void activate(InputStream var1, OutputStream var2) {
      if (this.is == null) {
         if (this.os == null) {
            Objects.requireNonNull(var1, "is");
            Objects.requireNonNull(var2, "os");
            this.is = var1;
            this.os = var2;
         } else {
            throw new IllegalStateException("output was set already");
         }
      } else {
         throw new IllegalStateException("input was set already");
      }
   }

   protected int available() {
      try {
         int var1 = this.is.available();
         return var1;
      } catch (IOException var3) {
         return 0;
      }
   }

   protected void doClose() throws Exception {
      InputStream var2 = this.is;
      OutputStream var1 = this.os;
      this.is = CLOSED_IN;
      this.os = CLOSED_OUT;
      if (var2 != null) {
         try {
            var2.close();
         } finally {
            if (var1 != null) {
               var1.close();
            }

         }
      }

   }

   protected int doReadBytes(ByteBuf var1) throws Exception {
      RecvByteBufAllocator.Handle var2 = this.unsafe().recvBufAllocHandle();
      var2.attemptedBytesRead(Math.max(1, Math.min(this.available(), var1.maxWritableBytes())));
      return var1.writeBytes(this.is, var2.attemptedBytesRead());
   }

   protected void doWriteBytes(ByteBuf var1) throws Exception {
      OutputStream var2 = this.os;
      if (var2 != null) {
         var1.readBytes(var2, var1.readableBytes());
      } else {
         throw new NotYetConnectedException();
      }
   }

   protected void doWriteFileRegion(FileRegion var1) throws Exception {
      OutputStream var6 = this.os;
      if (var6 == null) {
         throw new NotYetConnectedException();
      } else {
         if (this.outChannel == null) {
            this.outChannel = Channels.newChannel(var6);
         }

         long var2 = 0L;

         long var4;
         do {
            var4 = var1.transferTo(this.outChannel, var2);
            if (var4 == -1L) {
               checkEOF(var1);
               return;
            }

            var4 += var2;
            var2 = var4;
         } while(var4 < var1.count());

      }
   }

   public boolean isActive() {
      InputStream var3 = this.is;
      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != null) {
         if (var3 == CLOSED_IN) {
            var1 = var2;
         } else {
            OutputStream var4 = this.os;
            var1 = var2;
            if (var4 != null) {
               var1 = var2;
               if (var4 != CLOSED_OUT) {
                  var1 = true;
               }
            }
         }
      }

      return var1;
   }
}
