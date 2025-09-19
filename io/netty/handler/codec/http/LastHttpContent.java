package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.DecoderResult;

public interface LastHttpContent extends HttpContent {
   LastHttpContent EMPTY_LAST_CONTENT = new LastHttpContent() {
      public ByteBuf content() {
         return Unpooled.EMPTY_BUFFER;
      }

      public LastHttpContent copy() {
         return EMPTY_LAST_CONTENT;
      }

      public DecoderResult decoderResult() {
         return DecoderResult.SUCCESS;
      }

      public LastHttpContent duplicate() {
         return this;
      }

      @Deprecated
      public DecoderResult getDecoderResult() {
         return this.decoderResult();
      }

      public int refCnt() {
         return 1;
      }

      public boolean release() {
         return false;
      }

      public boolean release(int var1) {
         return false;
      }

      public LastHttpContent replace(ByteBuf var1) {
         return new DefaultLastHttpContent(var1);
      }

      public LastHttpContent retain() {
         return this;
      }

      public LastHttpContent retain(int var1) {
         return this;
      }

      public LastHttpContent retainedDuplicate() {
         return this;
      }

      public void setDecoderResult(DecoderResult var1) {
         throw new UnsupportedOperationException("read only");
      }

      public String toString() {
         return "EmptyLastHttpContent";
      }

      public LastHttpContent touch() {
         return this;
      }

      public LastHttpContent touch(Object var1) {
         return this;
      }

      public HttpHeaders trailingHeaders() {
         return EmptyHttpHeaders.INSTANCE;
      }
   };

   LastHttpContent copy();

   LastHttpContent duplicate();

   LastHttpContent replace(ByteBuf var1);

   LastHttpContent retain();

   LastHttpContent retain(int var1);

   LastHttpContent retainedDuplicate();

   LastHttpContent touch();

   LastHttpContent touch(Object var1);

   HttpHeaders trailingHeaders();
}
