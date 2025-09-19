package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;

public interface Http2HeadersDecoder {
   Configuration configuration();

   Http2Headers decodeHeaders(int var1, ByteBuf var2) throws Http2Exception;

   public interface Configuration {
      long maxHeaderListSize();

      void maxHeaderListSize(long var1, long var3) throws Http2Exception;

      long maxHeaderListSizeGoAway();

      long maxHeaderTableSize();

      void maxHeaderTableSize(long var1) throws Http2Exception;
   }
}
