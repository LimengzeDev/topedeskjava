package io.netty.channel.oio;

import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.RecvByteBufAllocator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractOioMessageChannel extends AbstractOioChannel {
   private final List<Object> readBuf = new ArrayList();

   protected AbstractOioMessageChannel(Channel var1) {
      super(var1);
   }

   protected void doRead() {
      if (this.readPending) {
         boolean var2 = false;
         this.readPending = false;
         ChannelConfig var10 = this.config();
         ChannelPipeline var9 = this.pipeline();
         RecvByteBufAllocator.Handle var8 = this.unsafe().recvBufAllocHandle();
         var8.reset(var10);
         Throwable var6 = null;
         Object var7 = null;

         boolean var4;
         boolean var17;
         while(true) {
            var4 = true;

            label261: {
               label260: {
                  boolean var5;
                  label259: {
                     Throwable var10000;
                     label270: {
                        int var1;
                        boolean var10001;
                        try {
                           var1 = this.doReadMessages(this.readBuf);
                        } catch (Throwable var16) {
                           var10000 = var16;
                           var10001 = false;
                           break label270;
                        }

                        if (var1 == 0) {
                           break label260;
                        }

                        if (var1 < 0) {
                           var17 = true;
                           break;
                        }

                        label254:
                        try {
                           var8.incMessagesRead(var1);
                           var5 = var8.continueReading();
                           break label259;
                        } catch (Throwable var15) {
                           var10000 = var15;
                           var10001 = false;
                           break label254;
                        }
                     }

                     var6 = var10000;
                     break label261;
                  }

                  if (var5) {
                     continue;
                  }
               }

               var6 = (Throwable)var7;
            }

            var17 = false;
            break;
         }

         int var3 = this.readBuf.size();
         if (var3 > 0) {
            for(int var18 = 0; var18 < var3; ++var18) {
               this.readPending = false;
               var9.fireChannelRead(this.readBuf.get(var18));
            }

            this.readBuf.clear();
            var8.readComplete();
            var9.fireChannelReadComplete();
            var2 = true;
         }

         boolean var19 = var17;
         if (var6 != null) {
            if (var6 instanceof IOException) {
               var17 = var4;
            }

            var9.fireExceptionCaught(var6);
            var19 = var17;
         }

         if (var19) {
            if (this.isOpen()) {
               this.unsafe().close(this.unsafe().voidPromise());
            }
         } else if (this.readPending || var10.isAutoRead() || !var2 && this.isActive()) {
            this.read();
         }

      }
   }

   protected abstract int doReadMessages(List<Object> var1) throws Exception;
}
