package io.netty.handler.codec.http2;

import io.netty.handler.codec.DefaultHeaders;
import io.netty.handler.codec.UnsupportedValueConverter;
import io.netty.handler.codec.ValueConverter;
import io.netty.util.AsciiString;
import io.netty.util.HashingStrategy;

public final class CharSequenceMap<V> extends DefaultHeaders<CharSequence, V, CharSequenceMap<V>> {
   public CharSequenceMap() {
      this(true);
   }

   public CharSequenceMap(boolean var1) {
      this(var1, UnsupportedValueConverter.instance());
   }

   public CharSequenceMap(boolean var1, ValueConverter<V> var2) {
      HashingStrategy var3;
      if (var1) {
         var3 = AsciiString.CASE_SENSITIVE_HASHER;
      } else {
         var3 = AsciiString.CASE_INSENSITIVE_HASHER;
      }

      super(var3, var2);
   }

   public CharSequenceMap(boolean var1, ValueConverter<V> var2, int var3) {
      HashingStrategy var4;
      if (var1) {
         var4 = AsciiString.CASE_SENSITIVE_HASHER;
      } else {
         var4 = AsciiString.CASE_INSENSITIVE_HASHER;
      }

      super(var4, var2, DefaultHeaders.NameValidator.NOT_NULL, var3);
   }
}
