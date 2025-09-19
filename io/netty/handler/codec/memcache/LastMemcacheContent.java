package io.netty.handler.codec.memcache;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.DecoderResult;

public interface LastMemcacheContent extends MemcacheContent {
   LastMemcacheContent EMPTY_LAST_CONTENT = new LastMemcacheContent() {
      public ByteBuf content() {
         return Unpooled.EMPTY_BUFFER;
      }

      public LastMemcacheContent copy() {
         return EMPTY_LAST_CONTENT;
      }

      public DecoderResult decoderResult() {
         return DecoderResult.SUCCESS;
      }

      public LastMemcacheContent duplicate() {
         return this;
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

      public LastMemcacheContent replace(ByteBuf var1) {
         return new DefaultLastMemcacheContent(var1);
      }

      public LastMemcacheContent retain() {
         return this;
      }

      public LastMemcacheContent retain(int var1) {
         return this;
      }

      public LastMemcacheContent retainedDuplicate() {
         return this;
      }

      public void setDecoderResult(DecoderResult var1) {
         throw new UnsupportedOperationException("read only");
      }

      public LastMemcacheContent touch() {
         return this;
      }

      public LastMemcacheContent touch(Object var1) {
         return this;
      }
   };

   LastMemcacheContent copy();

   LastMemcacheContent duplicate();

   LastMemcacheContent replace(ByteBuf var1);

   LastMemcacheContent retain();

   LastMemcacheContent retain(int var1);

   LastMemcacheContent retainedDuplicate();

   LastMemcacheContent touch();

   LastMemcacheContent touch(Object var1);
}
