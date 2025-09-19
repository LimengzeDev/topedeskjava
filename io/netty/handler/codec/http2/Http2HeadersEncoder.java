package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;

public interface Http2HeadersEncoder {
   SensitivityDetector ALWAYS_SENSITIVE = new SensitivityDetector() {
      public boolean isSensitive(CharSequence var1, CharSequence var2) {
         return true;
      }
   };
   SensitivityDetector NEVER_SENSITIVE = new SensitivityDetector() {
      public boolean isSensitive(CharSequence var1, CharSequence var2) {
         return false;
      }
   };

   Configuration configuration();

   void encodeHeaders(int var1, Http2Headers var2, ByteBuf var3) throws Http2Exception;

   public interface Configuration {
      long maxHeaderListSize();

      void maxHeaderListSize(long var1) throws Http2Exception;

      long maxHeaderTableSize();

      void maxHeaderTableSize(long var1) throws Http2Exception;
   }

   public interface SensitivityDetector {
      boolean isSensitive(CharSequence var1, CharSequence var2);
   }
}
