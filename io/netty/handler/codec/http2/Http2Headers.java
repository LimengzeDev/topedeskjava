package io.netty.handler.codec.http2;

import io.netty.handler.codec.Headers;
import io.netty.util.AsciiString;
import java.util.Iterator;
import java.util.Map;

public interface Http2Headers extends Headers<CharSequence, CharSequence, Http2Headers> {
   Http2Headers authority(CharSequence var1);

   CharSequence authority();

   boolean contains(CharSequence var1, CharSequence var2, boolean var3);

   Iterator<Map.Entry<CharSequence, CharSequence>> iterator();

   Http2Headers method(CharSequence var1);

   CharSequence method();

   Http2Headers path(CharSequence var1);

   CharSequence path();

   Http2Headers scheme(CharSequence var1);

   CharSequence scheme();

   Http2Headers status(CharSequence var1);

   CharSequence status();

   Iterator<CharSequence> valueIterator(CharSequence var1);

   public static enum PseudoHeaderName {
      private static final PseudoHeaderName[] $VALUES;
      AUTHORITY,
      METHOD,
      PATH;

      private static final CharSequenceMap<PseudoHeaderName> PSEUDO_HEADERS;
      private static final char PSEUDO_HEADER_PREFIX = ':';
      private static final byte PSEUDO_HEADER_PREFIX_BYTE = 58;
      SCHEME,
      STATUS;

      private final boolean requestOnly;
      private final AsciiString value;

      static {
         int var0 = 0;
         PseudoHeaderName var6 = new PseudoHeaderName("METHOD", 0, ":method", true);
         METHOD = var6;
         PseudoHeaderName var4 = new PseudoHeaderName("SCHEME", 1, ":scheme", true);
         SCHEME = var4;
         PseudoHeaderName var2 = new PseudoHeaderName("AUTHORITY", 2, ":authority", true);
         AUTHORITY = var2;
         PseudoHeaderName var3 = new PseudoHeaderName("PATH", 3, ":path", true);
         PATH = var3;
         PseudoHeaderName var5 = new PseudoHeaderName("STATUS", 4, ":status", false);
         STATUS = var5;
         $VALUES = new PseudoHeaderName[]{var6, var4, var2, var3, var5};
         PSEUDO_HEADERS = new CharSequenceMap();
         PseudoHeaderName[] var7 = values();

         for(int var1 = var7.length; var0 < var1; ++var0) {
            var2 = var7[var0];
            PSEUDO_HEADERS.add(var2.value(), var2);
         }

      }

      private PseudoHeaderName(String var3, boolean var4) {
         this.value = AsciiString.cached(var3);
         this.requestOnly = var4;
      }

      public static PseudoHeaderName getPseudoHeader(CharSequence var0) {
         return (PseudoHeaderName)PSEUDO_HEADERS.get(var0);
      }

      public static boolean hasPseudoHeaderFormat(CharSequence var0) {
         boolean var3 = var0 instanceof AsciiString;
         boolean var2 = true;
         boolean var1 = true;
         if (var3) {
            AsciiString var4 = (AsciiString)var0;
            if (var4.length() <= 0 || var4.byteAt(0) != 58) {
               var1 = false;
            }

            return var1;
         } else {
            if (var0.length() > 0 && var0.charAt(0) == ':') {
               var1 = var2;
            } else {
               var1 = false;
            }

            return var1;
         }
      }

      public static boolean isPseudoHeader(CharSequence var0) {
         return PSEUDO_HEADERS.contains(var0);
      }

      public boolean isRequestOnly() {
         return this.requestOnly;
      }

      public AsciiString value() {
         return this.value;
      }
   }
}
