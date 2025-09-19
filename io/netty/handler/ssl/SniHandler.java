package io.netty.handler.ssl;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.util.AsyncMapping;
import io.netty.util.DomainNameMapping;
import io.netty.util.Mapping;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;

public class SniHandler extends AbstractSniHandler<SslContext> {
   private static final Selection EMPTY_SELECTION = new Selection((SslContext)null, (String)null);
   protected final AsyncMapping<String, SslContext> mapping;
   private volatile Selection selection;

   public SniHandler(AsyncMapping<? super String, ? extends SslContext> var1) {
      this.selection = EMPTY_SELECTION;
      this.mapping = (AsyncMapping)ObjectUtil.checkNotNull(var1, "mapping");
   }

   public SniHandler(DomainNameMapping<? extends SslContext> var1) {
      this((Mapping)var1);
   }

   public SniHandler(Mapping<? super String, ? extends SslContext> var1) {
      this((AsyncMapping)(new AsyncMappingAdapter(var1)));
   }

   public String hostname() {
      return this.selection.hostname;
   }

   protected Future<SslContext> lookup(ChannelHandlerContext var1, String var2) throws Exception {
      return this.mapping.map(var2, var1.executor().newPromise());
   }

   protected final void onLookupComplete(ChannelHandlerContext var1, String var2, Future<SslContext> var3) throws Exception {
      if (!var3.isSuccess()) {
         Throwable var6 = var3.cause();
         if (var6 instanceof Error) {
            throw (Error)var6;
         } else {
            StringBuilder var8 = new StringBuilder();
            var8.append("failed to get the SslContext for ");
            var8.append(var2);
            throw new DecoderException(var8.toString(), var6);
         }
      } else {
         SslContext var7 = (SslContext)var3.getNow();
         this.selection = new Selection(var7, var2);

         try {
            this.replaceHandler(var1, var2, var7);
         } catch (Throwable var5) {
            this.selection = EMPTY_SELECTION;
            PlatformDependent.throwException(var5);
            return;
         }

      }
   }

   protected void replaceHandler(ChannelHandlerContext var1, String var2, SslContext var3) throws Exception {
      SslHandler var11 = null;

      Throwable var10000;
      label79: {
         boolean var10001;
         SslHandler var12;
         try {
            var12 = var3.newHandler(var1.alloc());
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label79;
         }

         var11 = var12;

         label71:
         try {
            var1.pipeline().replace((ChannelHandler)this, SslHandler.class.getName(), var12);
            return;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label71;
         }
      }

      Throwable var10 = var10000;
      if (var11 != null) {
         ReferenceCountUtil.safeRelease(var11.engine());
      }

      throw var10;
   }

   public SslContext sslContext() {
      return this.selection.context;
   }

   private static final class AsyncMappingAdapter implements AsyncMapping<String, SslContext> {
      private final Mapping<? super String, ? extends SslContext> mapping;

      private AsyncMappingAdapter(Mapping<? super String, ? extends SslContext> var1) {
         this.mapping = (Mapping)ObjectUtil.checkNotNull(var1, "mapping");
      }

      // $FF: synthetic method
      AsyncMappingAdapter(Mapping var1, Object var2) {
         this(var1);
      }

      public Future<SslContext> map(String var1, Promise<SslContext> var2) {
         SslContext var5;
         try {
            var5 = (SslContext)this.mapping.map(var1);
         } catch (Throwable var4) {
            return var2.setFailure(var4);
         }

         return var2.setSuccess(var5);
      }
   }

   private static final class Selection {
      final SslContext context;
      final String hostname;

      Selection(SslContext var1, String var2) {
         this.context = var1;
         this.hostname = var2;
      }
   }
}
