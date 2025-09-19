package io.netty.channel.unix;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public abstract class SocketWritableByteChannel implements WritableByteChannel {
   private final FileDescriptor fd;

   protected SocketWritableByteChannel(FileDescriptor var1) {
      this.fd = (FileDescriptor)ObjectUtil.checkNotNull(var1, "fd");
   }

   protected abstract ByteBufAllocator alloc();

   public final void close() throws IOException {
      this.fd.close();
   }

   public final boolean isOpen() {
      return this.fd.isOpen();
   }

   public final int write(ByteBuffer var1) throws IOException {
      int var4 = var1.position();
      int var2 = var1.limit();
      if (var1.isDirect()) {
         var2 = this.fd.write(var1, var4, var1.limit());
      } else {
         int var3;
         ByteBuf var5;
         label979: {
            ByteBuf var6;
            Throwable var10000;
            label986: {
               var2 -= var4;
               var5 = null;
               boolean var10001;
               if (var2 == 0) {
                  var6 = var5;

                  try {
                     var5 = Unpooled.EMPTY_BUFFER;
                  } catch (Throwable var96) {
                     var10000 = var96;
                     var10001 = false;
                     break label986;
                  }
               } else {
                  label984: {
                     var6 = var5;

                     ByteBufAllocator var7;
                     try {
                        var7 = this.alloc();
                     } catch (Throwable var95) {
                        var10000 = var95;
                        var10001 = false;
                        break label986;
                     }

                     var6 = var5;

                     label982: {
                        try {
                           if (!var7.isDirectBufferPooled()) {
                              break label982;
                           }
                        } catch (Throwable var97) {
                           var10000 = var97;
                           var10001 = false;
                           break label986;
                        }

                        var6 = var5;

                        try {
                           var5 = var7.directBuffer(var2);
                           break label984;
                        } catch (Throwable var94) {
                           var10000 = var94;
                           var10001 = false;
                           break label986;
                        }
                     }

                     var6 = var5;

                     ByteBuf var99;
                     try {
                        var99 = ByteBufUtil.threadLocalDirectBuffer();
                     } catch (Throwable var93) {
                        var10000 = var93;
                        var10001 = false;
                        break label986;
                     }

                     var5 = var99;
                     if (var99 == null) {
                        var6 = var99;

                        try {
                           var5 = Unpooled.directBuffer(var2);
                        } catch (Throwable var92) {
                           var10000 = var92;
                           var10001 = false;
                           break label986;
                        }
                     }
                  }
               }

               var6 = var5;

               try {
                  var5.writeBytes(var1.duplicate());
               } catch (Throwable var91) {
                  var10000 = var91;
                  var10001 = false;
                  break label986;
               }

               var6 = var5;

               ByteBuffer var100;
               try {
                  var100 = var5.internalNioBuffer(var5.readerIndex(), var2);
               } catch (Throwable var90) {
                  var10000 = var90;
                  var10001 = false;
                  break label986;
               }

               var6 = var5;

               label938:
               try {
                  var3 = this.fd.write(var100, var100.position(), var100.limit());
                  break label979;
               } catch (Throwable var89) {
                  var10000 = var89;
                  var10001 = false;
                  break label938;
               }
            }

            Throwable var98 = var10000;
            if (var6 != null) {
               var6.release();
            }

            throw var98;
         }

         var2 = var3;
         if (var5 != null) {
            var5.release();
            var2 = var3;
         }
      }

      if (var2 > 0) {
         var1.position(var4 + var2);
      }

      return var2;
   }
}
