package io.netty.handler.codec.spdy;

import io.netty.handler.codec.CharSequenceValueConverter;
import io.netty.handler.codec.DefaultHeaders;
import io.netty.handler.codec.HeadersUtils;
import io.netty.handler.codec.ValueConverter;
import io.netty.util.AsciiString;
import io.netty.util.HashingStrategy;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class DefaultSpdyHeaders extends DefaultHeaders<CharSequence, CharSequence, SpdyHeaders> implements SpdyHeaders {
   private static final DefaultHeaders.NameValidator<CharSequence> SpdyNameValidator = new DefaultHeaders.NameValidator<CharSequence>() {
      public void validateName(CharSequence var1) {
         SpdyCodecUtil.validateHeaderName(var1);
      }
   };

   public DefaultSpdyHeaders() {
      this(true);
   }

   public DefaultSpdyHeaders(boolean var1) {
      HashingStrategy var4 = AsciiString.CASE_INSENSITIVE_HASHER;
      Object var2;
      if (var1) {
         var2 = DefaultSpdyHeaders.HeaderValueConverterAndValidator.INSTANCE;
      } else {
         var2 = CharSequenceValueConverter.INSTANCE;
      }

      DefaultHeaders.NameValidator var3;
      if (var1) {
         var3 = SpdyNameValidator;
      } else {
         var3 = DefaultHeaders.NameValidator.NOT_NULL;
      }

      super(var4, (ValueConverter)var2, var3);
   }

   public boolean contains(CharSequence var1, CharSequence var2) {
      return this.contains(var1, var2, false);
   }

   public boolean contains(CharSequence var1, CharSequence var2, boolean var3) {
      HashingStrategy var4;
      if (var3) {
         var4 = AsciiString.CASE_INSENSITIVE_HASHER;
      } else {
         var4 = AsciiString.CASE_SENSITIVE_HASHER;
      }

      return this.contains(var1, var2, var4);
   }

   public List<String> getAllAsString(CharSequence var1) {
      return HeadersUtils.getAllAsString(this, var1);
   }

   public String getAsString(CharSequence var1) {
      return HeadersUtils.getAsString(this, var1);
   }

   public Iterator<Map.Entry<String, String>> iteratorAsString() {
      return HeadersUtils.iteratorAsString(this);
   }

   private static final class HeaderValueConverterAndValidator extends CharSequenceValueConverter {
      public static final HeaderValueConverterAndValidator INSTANCE = new HeaderValueConverterAndValidator();

      public CharSequence convertObject(Object var1) {
         CharSequence var2 = super.convertObject(var1);
         SpdyCodecUtil.validateHeaderValue(var2);
         return var2;
      }
   }
}
