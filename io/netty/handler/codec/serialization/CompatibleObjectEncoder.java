package io.netty.handler.codec.serialization;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;

public class CompatibleObjectEncoder extends MessageToByteEncoder<Serializable> {
   private final int resetInterval;
   private int writtenObjects;

   public CompatibleObjectEncoder() {
      this(16);
   }

   public CompatibleObjectEncoder(int var1) {
      if (var1 >= 0) {
         this.resetInterval = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("resetInterval: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   protected void encode(ChannelHandlerContext var1, Serializable var2, ByteBuf var3) throws Exception {
      ObjectOutputStream var26 = this.newObjectOutputStream(new ByteBufOutputStream(var3));

      label171: {
         Throwable var10000;
         label175: {
            int var5;
            boolean var10001;
            try {
               var5 = this.resetInterval;
            } catch (Throwable var25) {
               var10000 = var25;
               var10001 = false;
               break label175;
            }

            if (var5 != 0) {
               int var4;
               try {
                  var4 = this.writtenObjects + 1;
                  this.writtenObjects = var4;
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label175;
               }

               if (var4 % var5 == 0) {
                  try {
                     var26.reset();
                  } catch (Throwable var23) {
                     var10000 = var23;
                     var10001 = false;
                     break label175;
                  }
               }
            }

            label160:
            try {
               var26.writeObject(var2);
               var26.flush();
               break label171;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label160;
            }
         }

         Throwable var27 = var10000;
         var26.close();
         throw var27;
      }

      var26.close();
   }

   protected ObjectOutputStream newObjectOutputStream(OutputStream var1) throws Exception {
      return new ObjectOutputStream(var1);
   }
}
