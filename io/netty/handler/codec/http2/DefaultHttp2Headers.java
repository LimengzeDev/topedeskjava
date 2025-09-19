package io.netty.handler.codec.http2;

import io.netty.handler.codec.CharSequenceValueConverter;
import io.netty.handler.codec.DefaultHeaders;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.HashingStrategy;
import io.netty.util.internal.PlatformDependent;

public class DefaultHttp2Headers extends DefaultHeaders<CharSequence, CharSequence, Http2Headers> implements Http2Headers {
   static final DefaultHeaders.NameValidator<CharSequence> HTTP2_NAME_VALIDATOR = new DefaultHeaders.NameValidator<CharSequence>() {
      public void validateName(CharSequence var1) {
         if (var1 == null || var1.length() == 0) {
            PlatformDependent.throwException(Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "empty headers are not allowed [%s]", var1));
         }

         int var2;
         if (var1 instanceof AsciiString) {
            label81: {
               Http2Exception var8;
               try {
                  try {
                     var2 = ((AsciiString)var1).forEachByte(DefaultHttp2Headers.HTTP2_NAME_VALIDATOR_PROCESSOR);
                     break label81;
                  } catch (Http2Exception var6) {
                     var8 = var6;
                  }
               } catch (Throwable var7) {
                  PlatformDependent.throwException(Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, var7, "unexpected error. invalid header name [%s]", var1));
                  return;
               }

               PlatformDependent.throwException(var8);
               return;
            }

            if (var2 != -1) {
               PlatformDependent.throwException(Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "invalid header name [%s]", var1));
            }
         } else {
            for(var2 = 0; var2 < var1.length(); ++var2) {
               if (AsciiString.isUpperCase(var1.charAt(var2))) {
                  PlatformDependent.throwException(Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "invalid header name [%s]", var1));
               }
            }
         }

      }
   };
   private static final ByteProcessor HTTP2_NAME_VALIDATOR_PROCESSOR = new ByteProcessor() {
      public boolean process(byte var1) {
         return AsciiString.isUpperCase(var1) ^ true;
      }
   };
   private DefaultHeaders.HeaderEntry<CharSequence, CharSequence> firstNonPseudo;

   public DefaultHttp2Headers() {
      this(true);
   }

   public DefaultHttp2Headers(boolean var1) {
      HashingStrategy var4 = AsciiString.CASE_SENSITIVE_HASHER;
      CharSequenceValueConverter var3 = CharSequenceValueConverter.INSTANCE;
      DefaultHeaders.NameValidator var2;
      if (var1) {
         var2 = HTTP2_NAME_VALIDATOR;
      } else {
         var2 = DefaultHeaders.NameValidator.NOT_NULL;
      }

      super(var4, var3, var2);
      this.firstNonPseudo = this.head;
   }

   public DefaultHttp2Headers(boolean var1, int var2) {
      HashingStrategy var5 = AsciiString.CASE_SENSITIVE_HASHER;
      CharSequenceValueConverter var4 = CharSequenceValueConverter.INSTANCE;
      DefaultHeaders.NameValidator var3;
      if (var1) {
         var3 = HTTP2_NAME_VALIDATOR;
      } else {
         var3 = DefaultHeaders.NameValidator.NOT_NULL;
      }

      super(var5, var4, var3, var2);
      this.firstNonPseudo = this.head;
   }

   public Http2Headers authority(CharSequence var1) {
      this.set(Http2Headers.PseudoHeaderName.AUTHORITY.value(), var1);
      return this;
   }

   public CharSequence authority() {
      return (CharSequence)this.get(Http2Headers.PseudoHeaderName.AUTHORITY.value());
   }

   public Http2Headers clear() {
      this.firstNonPseudo = this.head;
      return (Http2Headers)super.clear();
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

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof Http2Headers && this.equals((Http2Headers)var1, AsciiString.CASE_SENSITIVE_HASHER)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public int hashCode() {
      return this.hashCode(AsciiString.CASE_SENSITIVE_HASHER);
   }

   public Http2Headers method(CharSequence var1) {
      this.set(Http2Headers.PseudoHeaderName.METHOD.value(), var1);
      return this;
   }

   public CharSequence method() {
      return (CharSequence)this.get(Http2Headers.PseudoHeaderName.METHOD.value());
   }

   protected final DefaultHeaders.HeaderEntry<CharSequence, CharSequence> newHeaderEntry(int var1, CharSequence var2, CharSequence var3, DefaultHeaders.HeaderEntry<CharSequence, CharSequence> var4) {
      return new Http2HeaderEntry(this, var1, var2, var3, var4);
   }

   public Http2Headers path(CharSequence var1) {
      this.set(Http2Headers.PseudoHeaderName.PATH.value(), var1);
      return this;
   }

   public CharSequence path() {
      return (CharSequence)this.get(Http2Headers.PseudoHeaderName.PATH.value());
   }

   public Http2Headers scheme(CharSequence var1) {
      this.set(Http2Headers.PseudoHeaderName.SCHEME.value(), var1);
      return this;
   }

   public CharSequence scheme() {
      return (CharSequence)this.get(Http2Headers.PseudoHeaderName.SCHEME.value());
   }

   public Http2Headers status(CharSequence var1) {
      this.set(Http2Headers.PseudoHeaderName.STATUS.value(), var1);
      return this;
   }

   public CharSequence status() {
      return (CharSequence)this.get(Http2Headers.PseudoHeaderName.STATUS.value());
   }

   private final class Http2HeaderEntry extends DefaultHeaders.HeaderEntry<CharSequence, CharSequence> {
      final DefaultHttp2Headers this$0;

      protected Http2HeaderEntry(DefaultHttp2Headers var1, int var2, CharSequence var3, CharSequence var4, DefaultHeaders.HeaderEntry var5) {
         super(var2, var3);
         this.this$0 = var1;
         this.value = var4;
         this.next = var5;
         if (Http2Headers.PseudoHeaderName.hasPseudoHeaderFormat(var3)) {
            this.after = var1.firstNonPseudo;
            this.before = var1.firstNonPseudo.before();
         } else {
            this.after = var1.head;
            this.before = var1.head.before();
            if (var1.firstNonPseudo == var1.head) {
               var1.firstNonPseudo = this;
            }
         }

         this.pointNeighborsToThis();
      }

      protected void remove() {
         if (this == this.this$0.firstNonPseudo) {
            DefaultHttp2Headers var1 = this.this$0;
            var1.firstNonPseudo = var1.firstNonPseudo.after();
         }

         super.remove();
      }
   }
}
