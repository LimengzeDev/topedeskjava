package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.MessageAggregator;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

public class HttpObjectAggregator extends MessageAggregator<HttpObject, HttpMessage, HttpContent, FullHttpMessage> {
   static final boolean $assertionsDisabled = false;
   private static final FullHttpResponse CONTINUE;
   private static final FullHttpResponse EXPECTATION_FAILED;
   private static final FullHttpResponse TOO_LARGE;
   private static final FullHttpResponse TOO_LARGE_CLOSE;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(HttpObjectAggregator.class);
   private final boolean closeOnExpectationFailed;

   static {
      CONTINUE = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, HttpResponseStatus.CONTINUE, Unpooled.EMPTY_BUFFER);
      DefaultFullHttpResponse var2 = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, HttpResponseStatus.EXPECTATION_FAILED, Unpooled.EMPTY_BUFFER);
      EXPECTATION_FAILED = var2;
      DefaultFullHttpResponse var0 = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, HttpResponseStatus.REQUEST_ENTITY_TOO_LARGE, Unpooled.EMPTY_BUFFER);
      TOO_LARGE_CLOSE = var0;
      DefaultFullHttpResponse var1 = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, HttpResponseStatus.REQUEST_ENTITY_TOO_LARGE, Unpooled.EMPTY_BUFFER);
      TOO_LARGE = var1;
      var2.headers().set((CharSequence)HttpHeaderNames.CONTENT_LENGTH, (int)0);
      var1.headers().set((CharSequence)HttpHeaderNames.CONTENT_LENGTH, (int)0);
      var0.headers().set((CharSequence)HttpHeaderNames.CONTENT_LENGTH, (int)0);
      var0.headers().set((CharSequence)HttpHeaderNames.CONNECTION, (Object)HttpHeaderValues.CLOSE);
   }

   public HttpObjectAggregator(int var1) {
      this(var1, false);
   }

   public HttpObjectAggregator(int var1, boolean var2) {
      super(var1);
      this.closeOnExpectationFailed = var2;
   }

   private static Object continueResponse(HttpMessage var0, int var1, ChannelPipeline var2) {
      if (HttpUtil.isUnsupportedExpectation(var0)) {
         var2.fireUserEventTriggered(HttpExpectationFailedEvent.INSTANCE);
         return EXPECTATION_FAILED.retainedDuplicate();
      } else if (HttpUtil.is100ContinueExpected(var0)) {
         if (HttpUtil.getContentLength(var0, -1L) <= (long)var1) {
            return CONTINUE.retainedDuplicate();
         } else {
            var2.fireUserEventTriggered(HttpExpectationFailedEvent.INSTANCE);
            return TOO_LARGE.retainedDuplicate();
         }
      } else {
         return null;
      }
   }

   protected void aggregate(FullHttpMessage var1, HttpContent var2) throws Exception {
      if (var2 instanceof LastHttpContent) {
         ((AggregatedFullHttpMessage)var1).setTrailingHeaders(((LastHttpContent)var2).trailingHeaders());
      }

   }

   protected FullHttpMessage beginAggregation(HttpMessage var1, ByteBuf var2) throws Exception {
      HttpUtil.setTransferEncodingChunked(var1, false);
      Object var3;
      if (var1 instanceof HttpRequest) {
         var3 = new AggregatedFullHttpRequest((HttpRequest)var1, var2, (HttpHeaders)null);
      } else {
         if (!(var1 instanceof HttpResponse)) {
            throw new Error();
         }

         var3 = new AggregatedFullHttpResponse((HttpResponse)var1, var2, (HttpHeaders)null);
      }

      return (FullHttpMessage)var3;
   }

   protected boolean closeAfterContinueResponse(Object var1) {
      boolean var2;
      if (this.closeOnExpectationFailed && this.ignoreContentAfterContinueResponse(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected void finishAggregation(FullHttpMessage var1) throws Exception {
      if (!HttpUtil.isContentLengthSet(var1)) {
         var1.headers().set((CharSequence)HttpHeaderNames.CONTENT_LENGTH, (Object)String.valueOf(var1.content().readableBytes()));
      }

   }

   protected void handleOversizedMessage(ChannelHandlerContext var1, HttpMessage var2) throws Exception {
      if (!(var2 instanceof HttpRequest)) {
         if (var2 instanceof HttpResponse) {
            var1.close();
            StringBuilder var4 = new StringBuilder();
            var4.append("Response entity too large: ");
            var4.append(var2);
            throw new TooLongFrameException(var4.toString());
         } else {
            throw new IllegalStateException();
         }
      } else {
         if (var2 instanceof FullHttpMessage || !HttpUtil.is100ContinueExpected(var2) && !HttpUtil.isKeepAlive(var2)) {
            var1.writeAndFlush(TOO_LARGE_CLOSE.retainedDuplicate()).addListener(new ChannelFutureListener(this, var1) {
               final HttpObjectAggregator this$0;
               final ChannelHandlerContext val$ctx;

               {
                  this.this$0 = var1;
                  this.val$ctx = var2;
               }

               public void operationComplete(ChannelFuture var1) throws Exception {
                  if (!var1.isSuccess()) {
                     HttpObjectAggregator.logger.debug("Failed to send a 413 Request Entity Too Large.", var1.cause());
                  }

                  this.val$ctx.close();
               }
            });
         } else {
            var1.writeAndFlush(TOO_LARGE.retainedDuplicate()).addListener(new ChannelFutureListener(this, var1) {
               final HttpObjectAggregator this$0;
               final ChannelHandlerContext val$ctx;

               {
                  this.this$0 = var1;
                  this.val$ctx = var2;
               }

               public void operationComplete(ChannelFuture var1) throws Exception {
                  if (!var1.isSuccess()) {
                     HttpObjectAggregator.logger.debug("Failed to send a 413 Request Entity Too Large.", var1.cause());
                     this.val$ctx.close();
                  }

               }
            });
         }

         HttpObjectDecoder var3 = (HttpObjectDecoder)var1.pipeline().get(HttpObjectDecoder.class);
         if (var3 != null) {
            var3.reset();
         }

      }
   }

   protected boolean ignoreContentAfterContinueResponse(Object var1) {
      return var1 instanceof HttpResponse ? ((HttpResponse)var1).status().codeClass().equals(HttpStatusClass.CLIENT_ERROR) : false;
   }

   protected boolean isAggregated(HttpObject var1) throws Exception {
      return var1 instanceof FullHttpMessage;
   }

   protected boolean isContentLengthInvalid(HttpMessage var1, int var2) {
      boolean var3 = false;

      long var4;
      try {
         var4 = HttpUtil.getContentLength(var1, -1L);
      } catch (NumberFormatException var6) {
         return var3;
      }

      if (var4 > (long)var2) {
         var3 = true;
      }

      return var3;
   }

   protected boolean isContentMessage(HttpObject var1) throws Exception {
      return var1 instanceof HttpContent;
   }

   protected boolean isLastContentMessage(HttpContent var1) throws Exception {
      return var1 instanceof LastHttpContent;
   }

   protected boolean isStartMessage(HttpObject var1) throws Exception {
      return var1 instanceof HttpMessage;
   }

   protected Object newContinueResponse(HttpMessage var1, int var2, ChannelPipeline var3) {
      Object var4 = continueResponse(var1, var2, var3);
      if (var4 != null) {
         var1.headers().remove((CharSequence)HttpHeaderNames.EXPECT);
      }

      return var4;
   }

   private abstract static class AggregatedFullHttpMessage implements FullHttpMessage {
      private final ByteBuf content;
      protected final HttpMessage message;
      private HttpHeaders trailingHeaders;

      AggregatedFullHttpMessage(HttpMessage var1, ByteBuf var2, HttpHeaders var3) {
         this.message = var1;
         this.content = var2;
         this.trailingHeaders = var3;
      }

      public ByteBuf content() {
         return this.content;
      }

      public abstract FullHttpMessage copy();

      public DecoderResult decoderResult() {
         return this.message.decoderResult();
      }

      public abstract FullHttpMessage duplicate();

      public DecoderResult getDecoderResult() {
         return this.message.decoderResult();
      }

      public HttpVersion getProtocolVersion() {
         return this.message.protocolVersion();
      }

      public HttpHeaders headers() {
         return this.message.headers();
      }

      public HttpVersion protocolVersion() {
         return this.message.protocolVersion();
      }

      public int refCnt() {
         return this.content.refCnt();
      }

      public boolean release() {
         return this.content.release();
      }

      public boolean release(int var1) {
         return this.content.release(var1);
      }

      public FullHttpMessage retain() {
         this.content.retain();
         return this;
      }

      public FullHttpMessage retain(int var1) {
         this.content.retain(var1);
         return this;
      }

      public abstract FullHttpMessage retainedDuplicate();

      public void setDecoderResult(DecoderResult var1) {
         this.message.setDecoderResult(var1);
      }

      public FullHttpMessage setProtocolVersion(HttpVersion var1) {
         this.message.setProtocolVersion(var1);
         return this;
      }

      void setTrailingHeaders(HttpHeaders var1) {
         this.trailingHeaders = var1;
      }

      public FullHttpMessage touch() {
         this.content.touch();
         return this;
      }

      public FullHttpMessage touch(Object var1) {
         this.content.touch(var1);
         return this;
      }

      public HttpHeaders trailingHeaders() {
         HttpHeaders var2 = this.trailingHeaders;
         Object var1 = var2;
         if (var2 == null) {
            var1 = EmptyHttpHeaders.INSTANCE;
         }

         return (HttpHeaders)var1;
      }
   }

   private static final class AggregatedFullHttpRequest extends AggregatedFullHttpMessage implements FullHttpRequest {
      AggregatedFullHttpRequest(HttpRequest var1, ByteBuf var2, HttpHeaders var3) {
         super(var1, var2, var3);
      }

      public FullHttpRequest copy() {
         return this.replace(this.content().copy());
      }

      public FullHttpRequest duplicate() {
         return this.replace(this.content().duplicate());
      }

      public HttpMethod getMethod() {
         return ((HttpRequest)this.message).method();
      }

      public String getUri() {
         return ((HttpRequest)this.message).uri();
      }

      public HttpMethod method() {
         return this.getMethod();
      }

      public FullHttpRequest replace(ByteBuf var1) {
         DefaultFullHttpRequest var2 = new DefaultFullHttpRequest(this.protocolVersion(), this.method(), this.uri(), var1, this.headers().copy(), this.trailingHeaders().copy());
         var2.setDecoderResult(this.decoderResult());
         return var2;
      }

      public FullHttpRequest retain() {
         super.retain();
         return this;
      }

      public FullHttpRequest retain(int var1) {
         super.retain(var1);
         return this;
      }

      public FullHttpRequest retainedDuplicate() {
         return this.replace(this.content().retainedDuplicate());
      }

      public FullHttpRequest setMethod(HttpMethod var1) {
         ((HttpRequest)this.message).setMethod(var1);
         return this;
      }

      public FullHttpRequest setProtocolVersion(HttpVersion var1) {
         super.setProtocolVersion(var1);
         return this;
      }

      public FullHttpRequest setUri(String var1) {
         ((HttpRequest)this.message).setUri(var1);
         return this;
      }

      public String toString() {
         return HttpMessageUtil.appendFullRequest(new StringBuilder(256), this).toString();
      }

      public FullHttpRequest touch() {
         super.touch();
         return this;
      }

      public FullHttpRequest touch(Object var1) {
         super.touch(var1);
         return this;
      }

      public String uri() {
         return this.getUri();
      }
   }

   private static final class AggregatedFullHttpResponse extends AggregatedFullHttpMessage implements FullHttpResponse {
      AggregatedFullHttpResponse(HttpResponse var1, ByteBuf var2, HttpHeaders var3) {
         super(var1, var2, var3);
      }

      public FullHttpResponse copy() {
         return this.replace(this.content().copy());
      }

      public FullHttpResponse duplicate() {
         return this.replace(this.content().duplicate());
      }

      public HttpResponseStatus getStatus() {
         return ((HttpResponse)this.message).status();
      }

      public FullHttpResponse replace(ByteBuf var1) {
         DefaultFullHttpResponse var2 = new DefaultFullHttpResponse(this.getProtocolVersion(), this.getStatus(), var1, this.headers().copy(), this.trailingHeaders().copy());
         var2.setDecoderResult(this.decoderResult());
         return var2;
      }

      public FullHttpResponse retain() {
         super.retain();
         return this;
      }

      public FullHttpResponse retain(int var1) {
         super.retain(var1);
         return this;
      }

      public FullHttpResponse retainedDuplicate() {
         return this.replace(this.content().retainedDuplicate());
      }

      public FullHttpResponse setProtocolVersion(HttpVersion var1) {
         super.setProtocolVersion(var1);
         return this;
      }

      public FullHttpResponse setStatus(HttpResponseStatus var1) {
         ((HttpResponse)this.message).setStatus(var1);
         return this;
      }

      public HttpResponseStatus status() {
         return this.getStatus();
      }

      public String toString() {
         return HttpMessageUtil.appendFullResponse(new StringBuilder(256), this).toString();
      }

      public FullHttpResponse touch() {
         super.touch();
         return this;
      }

      public FullHttpResponse touch(Object var1) {
         super.touch(var1);
         return this;
      }
   }
}
