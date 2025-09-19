package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.MessageToMessageCodec;
import io.netty.util.ReferenceCountUtil;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.Queue;

public abstract class HttpContentEncoder extends MessageToMessageCodec<HttpRequest, HttpObject> {
   static final boolean $assertionsDisabled = false;
   private static final int CONTINUE_CODE;
   private static final CharSequence ZERO_LENGTH_CONNECT = "CONNECT";
   private static final CharSequence ZERO_LENGTH_HEAD = "HEAD";
   private final Queue<CharSequence> acceptEncodingQueue = new ArrayDeque();
   private EmbeddedChannel encoder;
   private State state;

   static {
      CONTINUE_CODE = HttpResponseStatus.CONTINUE.code();
   }

   public HttpContentEncoder() {
      this.state = HttpContentEncoder.State.AWAIT_HEADERS;
   }

   private void cleanup() {
      EmbeddedChannel var1 = this.encoder;
      if (var1 != null) {
         var1.finishAndReleaseAll();
         this.encoder = null;
      }

   }

   private void cleanupSafely(ChannelHandlerContext var1) {
      try {
         this.cleanup();
      } catch (Throwable var4) {
         var1.fireExceptionCaught(var4);
         return;
      }

   }

   private void encode(ByteBuf var1, List<Object> var2) {
      this.encoder.writeOutbound(var1.retain());
      this.fetchEncoderOutput(var2);
   }

   private boolean encodeContent(HttpContent var1, List<Object> var2) {
      this.encode(var1.content(), var2);
      if (var1 instanceof LastHttpContent) {
         this.finishEncode(var2);
         HttpHeaders var3 = ((LastHttpContent)var1).trailingHeaders();
         if (var3.isEmpty()) {
            var2.add(LastHttpContent.EMPTY_LAST_CONTENT);
         } else {
            var2.add(new ComposedLastHttpContent(var3));
         }

         return true;
      } else {
         return false;
      }
   }

   private void encodeFullResponse(HttpResponse var1, HttpContent var2, List<Object> var3) {
      int var4 = var3.size();
      this.encodeContent(var2, var3);
      if (HttpUtil.isContentLengthSet(var1)) {
         int var5;
         int var6;
         for(var5 = 0; var4 < var3.size(); var5 = var6) {
            Object var7 = var3.get(var4);
            var6 = var5;
            if (var7 instanceof HttpContent) {
               var6 = var5 + ((HttpContent)var7).content().readableBytes();
            }

            ++var4;
         }

         HttpUtil.setContentLength(var1, (long)var5);
      } else {
         var1.headers().set((CharSequence)HttpHeaderNames.TRANSFER_ENCODING, (Object)HttpHeaderValues.CHUNKED);
      }

   }

   private static void ensureContent(HttpObject var0) {
      if (!(var0 instanceof HttpContent)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("unexpected message type: ");
         var1.append(var0.getClass().getName());
         var1.append(" (expected: ");
         var1.append("HttpContent");
         var1.append(')');
         throw new IllegalStateException(var1.toString());
      }
   }

   private static void ensureHeaders(HttpObject var0) {
      if (!(var0 instanceof HttpResponse)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("unexpected message type: ");
         var1.append(var0.getClass().getName());
         var1.append(" (expected: ");
         var1.append("HttpResponse");
         var1.append(')');
         throw new IllegalStateException(var1.toString());
      }
   }

   private void fetchEncoderOutput(List<Object> var1) {
      while(true) {
         ByteBuf var2 = (ByteBuf)this.encoder.readOutbound();
         if (var2 == null) {
            return;
         }

         if (!var2.isReadable()) {
            var2.release();
         } else {
            var1.add(new DefaultHttpContent(var2));
         }
      }
   }

   private void finishEncode(List<Object> var1) {
      if (this.encoder.finish()) {
         this.fetchEncoderOutput(var1);
      }

      this.encoder = null;
   }

   private static boolean isPassthru(HttpVersion var0, int var1, CharSequence var2) {
      boolean var3;
      if (var1 >= 200 && var1 != 204 && var1 != 304 && var2 != ZERO_LENGTH_HEAD && (var2 != ZERO_LENGTH_CONNECT || var1 != 200) && var0 != HttpVersion.HTTP_1_0) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   public boolean acceptOutboundMessage(Object var1) throws Exception {
      boolean var2;
      if (!(var1 instanceof HttpContent) && !(var1 instanceof HttpResponse)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   protected abstract Result beginEncode(HttpResponse var1, String var2) throws Exception;

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      this.cleanupSafely(var1);
      super.channelInactive(var1);
   }

   protected void decode(ChannelHandlerContext var1, HttpRequest var2, List<Object> var3) throws Exception {
      String var4 = var2.headers().get((CharSequence)HttpHeaderNames.ACCEPT_ENCODING);
      Object var5 = var4;
      if (var4 == null) {
         var5 = HttpContentDecoder.IDENTITY;
      }

      HttpMethod var6 = var2.method();
      if (var6 == HttpMethod.HEAD) {
         var5 = ZERO_LENGTH_HEAD;
      } else if (var6 == HttpMethod.CONNECT) {
         var5 = ZERO_LENGTH_CONNECT;
      }

      this.acceptEncodingQueue.add(var5);
      var3.add(ReferenceCountUtil.retain(var2));
   }

   protected void encode(ChannelHandlerContext var1, HttpObject var2, List<Object> var3) throws Exception {
      boolean var4;
      if (var2 instanceof HttpResponse && var2 instanceof LastHttpContent) {
         var4 = true;
      } else {
         var4 = false;
      }

      int var5 = null.$SwitchMap$io$netty$handler$codec$http$HttpContentEncoder$State[this.state.ordinal()];
      if (var5 != 1) {
         if (var5 != 2) {
            if (var5 == 3) {
               ensureContent(var2);
               var3.add(ReferenceCountUtil.retain(var2));
               if (var2 instanceof LastHttpContent) {
                  this.state = HttpContentEncoder.State.AWAIT_HEADERS;
                  return;
               }
            }

            return;
         }
      } else {
         ensureHeaders(var2);
         HttpResponse var6 = (HttpResponse)var2;
         var5 = var6.status().code();
         CharSequence var7;
         if (var5 == CONTINUE_CODE) {
            var7 = null;
         } else {
            var7 = (CharSequence)this.acceptEncodingQueue.poll();
            if (var7 == null) {
               throw new IllegalStateException("cannot send more responses than requests");
            }
         }

         if (isPassthru(var6.protocolVersion(), var5, var7)) {
            if (var4) {
               var3.add(ReferenceCountUtil.retain(var6));
            } else {
               var3.add(var6);
               this.state = HttpContentEncoder.State.PASS_THROUGH;
            }

            return;
         }

         if (var4 && !((ByteBufHolder)var6).content().isReadable()) {
            var3.add(ReferenceCountUtil.retain(var6));
            return;
         }

         Result var8 = this.beginEncode(var6, var7.toString());
         if (var8 == null) {
            if (var4) {
               var3.add(ReferenceCountUtil.retain(var6));
            } else {
               var3.add(var6);
               this.state = HttpContentEncoder.State.PASS_THROUGH;
            }

            return;
         }

         this.encoder = var8.contentEncoder();
         var6.headers().set((CharSequence)HttpHeaderNames.CONTENT_ENCODING, (Object)var8.targetContentEncoding());
         if (var4) {
            DefaultHttpResponse var9 = new DefaultHttpResponse(var6.protocolVersion(), var6.status());
            var9.headers().set(var6.headers());
            var3.add(var9);
            ensureContent(var6);
            this.encodeFullResponse(var9, (HttpContent)var6, var3);
            return;
         }

         var6.headers().remove((CharSequence)HttpHeaderNames.CONTENT_LENGTH);
         var6.headers().set((CharSequence)HttpHeaderNames.TRANSFER_ENCODING, (Object)HttpHeaderValues.CHUNKED);
         var3.add(var6);
         this.state = HttpContentEncoder.State.AWAIT_CONTENT;
         if (!(var2 instanceof HttpContent)) {
            return;
         }
      }

      ensureContent(var2);
      if (this.encodeContent((HttpContent)var2, var3)) {
         this.state = HttpContentEncoder.State.AWAIT_HEADERS;
      }

   }

   public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      this.cleanupSafely(var1);
      super.handlerRemoved(var1);
   }

   public static final class Result {
      private final EmbeddedChannel contentEncoder;
      private final String targetContentEncoding;

      public Result(String var1, EmbeddedChannel var2) {
         Objects.requireNonNull(var1, "targetContentEncoding");
         Objects.requireNonNull(var2, "contentEncoder");
         this.targetContentEncoding = var1;
         this.contentEncoder = var2;
      }

      public EmbeddedChannel contentEncoder() {
         return this.contentEncoder;
      }

      public String targetContentEncoding() {
         return this.targetContentEncoding;
      }
   }

   private static enum State {
      private static final State[] $VALUES;
      AWAIT_CONTENT,
      AWAIT_HEADERS,
      PASS_THROUGH;

      static {
         State var1 = new State("PASS_THROUGH", 0);
         PASS_THROUGH = var1;
         State var2 = new State("AWAIT_HEADERS", 1);
         AWAIT_HEADERS = var2;
         State var0 = new State("AWAIT_CONTENT", 2);
         AWAIT_CONTENT = var0;
         $VALUES = new State[]{var1, var2, var0};
      }
   }
}
