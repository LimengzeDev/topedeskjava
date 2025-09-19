package io.netty.channel;

import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.TypeParameterMatcher;

public abstract class SimpleChannelInboundHandler<I> extends ChannelInboundHandlerAdapter {
   private final boolean autoRelease;
   private final TypeParameterMatcher matcher;

   protected SimpleChannelInboundHandler() {
      this(true);
   }

   protected SimpleChannelInboundHandler(Class<? extends I> var1) {
      this(var1, true);
   }

   protected SimpleChannelInboundHandler(Class<? extends I> var1, boolean var2) {
      this.matcher = TypeParameterMatcher.get(var1);
      this.autoRelease = var2;
   }

   protected SimpleChannelInboundHandler(boolean var1) {
      this.matcher = TypeParameterMatcher.find(this, SimpleChannelInboundHandler.class, "I");
      this.autoRelease = var1;
   }

   public boolean acceptInboundMessage(Object var1) throws Exception {
      return this.matcher.match(var1);
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      boolean var4 = true;
      boolean var5 = true;
      boolean var3 = var4;

      label202: {
         Throwable var10000;
         label203: {
            boolean var10001;
            label204: {
               try {
                  if (this.acceptInboundMessage(var2)) {
                     break label204;
                  }
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label203;
               }

               var3 = false;
               var4 = false;

               try {
                  var1.fireChannelRead(var2);
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label203;
               }

               var3 = var4;
               break label202;
            }

            var3 = var4;

            try {
               this.channelRead0(var1, var2);
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label203;
            }

            var3 = var5;
            break label202;
         }

         Throwable var18 = var10000;
         if (this.autoRelease && var3) {
            ReferenceCountUtil.release(var2);
         }

         throw var18;
      }

      if (this.autoRelease && var3) {
         ReferenceCountUtil.release(var2);
      }

   }

   protected abstract void channelRead0(ChannelHandlerContext var1, I var2) throws Exception;
}
