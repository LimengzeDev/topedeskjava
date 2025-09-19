package io.netty.handler.codec.http;

import io.netty.handler.codec.CharSequenceValueConverter;
import io.netty.handler.codec.DateFormatter;
import io.netty.handler.codec.DefaultHeaders;
import io.netty.handler.codec.DefaultHeadersImpl;
import io.netty.handler.codec.HeadersUtils;
import io.netty.handler.codec.ValueConverter;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.HashingStrategy;
import io.netty.util.internal.PlatformDependent;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class DefaultHttpHeaders extends HttpHeaders {
   private static final ByteProcessor HEADER_NAME_VALIDATOR = new ByteProcessor() {
      public boolean process(byte var1) throws Exception {
         DefaultHttpHeaders.validateHeaderNameElement(var1);
         return true;
      }
   };
   private static final int HIGHEST_INVALID_VALUE_CHAR_MASK = -16;
   static final DefaultHeaders.NameValidator<CharSequence> HttpNameValidator = new DefaultHeaders.NameValidator<CharSequence>() {
      public void validateName(CharSequence var1) {
         if (var1 != null && var1.length() != 0) {
            if (var1 instanceof AsciiString) {
               try {
                  ((AsciiString)var1).forEachByte(DefaultHttpHeaders.HEADER_NAME_VALIDATOR);
               } catch (Exception var4) {
                  PlatformDependent.throwException(var4);
               }
            } else {
               for(int var2 = 0; var2 < var1.length(); ++var2) {
                  DefaultHttpHeaders.validateHeaderNameElement(var1.charAt(var2));
               }
            }

         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("empty headers are not allowed [");
            var3.append(var1);
            var3.append("]");
            throw new IllegalArgumentException(var3.toString());
         }
      }
   };
   private final DefaultHeaders<CharSequence, CharSequence, ?> headers;

   public DefaultHttpHeaders() {
      this(true);
   }

   protected DefaultHttpHeaders(DefaultHeaders<CharSequence, CharSequence, ?> var1) {
      this.headers = var1;
   }

   public DefaultHttpHeaders(boolean var1) {
      this(var1, nameValidator(var1));
   }

   protected DefaultHttpHeaders(boolean var1, DefaultHeaders.NameValidator<CharSequence> var2) {
      this(new DefaultHeadersImpl(AsciiString.CASE_INSENSITIVE_HASHER, valueConverter(var1), var2));
   }

   static DefaultHeaders.NameValidator<CharSequence> nameValidator(boolean var0) {
      DefaultHeaders.NameValidator var1;
      if (var0) {
         var1 = HttpNameValidator;
      } else {
         var1 = DefaultHeaders.NameValidator.NOT_NULL;
      }

      return var1;
   }

   private static void validateHeaderNameElement(byte var0) {
      StringBuilder var1;
      if (var0 != 0 && var0 != 32 && var0 != 44 && var0 != 61 && var0 != 58 && var0 != 59) {
         switch (var0) {
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
               break;
            default:
               if (var0 >= 0) {
                  return;
               }

               var1 = new StringBuilder();
               var1.append("a header name cannot contain non-ASCII character: ");
               var1.append(var0);
               throw new IllegalArgumentException(var1.toString());
         }
      }

      var1 = new StringBuilder();
      var1.append("a header name cannot contain the following prohibited characters: =,;: \\t\\r\\n\\v\\f: ");
      var1.append(var0);
      throw new IllegalArgumentException(var1.toString());
   }

   private static void validateHeaderNameElement(char var0) {
      StringBuilder var1;
      if (var0 != 0 && var0 != ' ' && var0 != ',' && var0 != '=' && var0 != ':' && var0 != ';') {
         switch (var0) {
            case '\t':
            case '\n':
            case '\u000b':
            case '\f':
            case '\r':
               break;
            default:
               if (var0 <= 127) {
                  return;
               }

               var1 = new StringBuilder();
               var1.append("a header name cannot contain non-ASCII character: ");
               var1.append(var0);
               throw new IllegalArgumentException(var1.toString());
         }
      }

      var1 = new StringBuilder();
      var1.append("a header name cannot contain the following prohibited characters: =,;: \\t\\r\\n\\v\\f: ");
      var1.append(var0);
      throw new IllegalArgumentException(var1.toString());
   }

   static ValueConverter<CharSequence> valueConverter(boolean var0) {
      Object var1;
      if (var0) {
         var1 = DefaultHttpHeaders.HeaderValueConverterAndValidator.INSTANCE;
      } else {
         var1 = DefaultHttpHeaders.HeaderValueConverter.INSTANCE;
      }

      return (ValueConverter)var1;
   }

   public HttpHeaders add(HttpHeaders var1) {
      if (var1 instanceof DefaultHttpHeaders) {
         this.headers.add(((DefaultHttpHeaders)var1).headers);
         return this;
      } else {
         return super.add(var1);
      }
   }

   public HttpHeaders add(CharSequence var1, Iterable<?> var2) {
      this.headers.addObject(var1, (Iterable)var2);
      return this;
   }

   public HttpHeaders add(CharSequence var1, Object var2) {
      this.headers.addObject(var1, (Object)var2);
      return this;
   }

   public HttpHeaders add(String var1, Iterable<?> var2) {
      this.headers.addObject(var1, (Iterable)var2);
      return this;
   }

   public HttpHeaders add(String var1, Object var2) {
      this.headers.addObject(var1, (Object)var2);
      return this;
   }

   public HttpHeaders addInt(CharSequence var1, int var2) {
      this.headers.addInt(var1, var2);
      return this;
   }

   public HttpHeaders addShort(CharSequence var1, short var2) {
      this.headers.addShort(var1, var2);
      return this;
   }

   public HttpHeaders clear() {
      this.headers.clear();
      return this;
   }

   public boolean contains(CharSequence var1) {
      return this.headers.contains(var1);
   }

   public boolean contains(CharSequence var1, CharSequence var2, boolean var3) {
      DefaultHeaders var5 = this.headers;
      HashingStrategy var4;
      if (var3) {
         var4 = AsciiString.CASE_INSENSITIVE_HASHER;
      } else {
         var4 = AsciiString.CASE_SENSITIVE_HASHER;
      }

      return var5.contains(var1, var2, var4);
   }

   public boolean contains(String var1) {
      return this.contains((CharSequence)var1);
   }

   public boolean contains(String var1, String var2, boolean var3) {
      return this.contains((CharSequence)var1, (CharSequence)var2, var3);
   }

   public HttpHeaders copy() {
      return new DefaultHttpHeaders(this.headers.copy());
   }

   public List<Map.Entry<String, String>> entries() {
      if (this.isEmpty()) {
         return Collections.emptyList();
      } else {
         ArrayList var1 = new ArrayList(this.headers.size());
         Iterator var2 = this.iterator();

         while(var2.hasNext()) {
            var1.add((Map.Entry)var2.next());
         }

         return var1;
      }
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof DefaultHttpHeaders && this.headers.equals(((DefaultHttpHeaders)var1).headers, AsciiString.CASE_SENSITIVE_HASHER)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public String get(CharSequence var1) {
      return HeadersUtils.getAsString(this.headers, var1);
   }

   public String get(String var1) {
      return this.get((CharSequence)var1);
   }

   public List<String> getAll(CharSequence var1) {
      return HeadersUtils.getAllAsString(this.headers, var1);
   }

   public List<String> getAll(String var1) {
      return this.getAll((CharSequence)var1);
   }

   public int getInt(CharSequence var1, int var2) {
      return this.headers.getInt(var1, var2);
   }

   public Integer getInt(CharSequence var1) {
      return this.headers.getInt(var1);
   }

   public Short getShort(CharSequence var1) {
      return this.headers.getShort(var1);
   }

   public short getShort(CharSequence var1, short var2) {
      return this.headers.getShort(var1, var2);
   }

   public long getTimeMillis(CharSequence var1, long var2) {
      return this.headers.getTimeMillis(var1, var2);
   }

   public Long getTimeMillis(CharSequence var1) {
      return this.headers.getTimeMillis(var1);
   }

   public int hashCode() {
      return this.headers.hashCode(AsciiString.CASE_SENSITIVE_HASHER);
   }

   public boolean isEmpty() {
      return this.headers.isEmpty();
   }

   @Deprecated
   public Iterator<Map.Entry<String, String>> iterator() {
      return HeadersUtils.iteratorAsString(this.headers);
   }

   public Iterator<Map.Entry<CharSequence, CharSequence>> iteratorCharSequence() {
      return this.headers.iterator();
   }

   public Set<String> names() {
      return HeadersUtils.namesAsString(this.headers);
   }

   public HttpHeaders remove(CharSequence var1) {
      this.headers.remove(var1);
      return this;
   }

   public HttpHeaders remove(String var1) {
      this.headers.remove(var1);
      return this;
   }

   public HttpHeaders set(HttpHeaders var1) {
      if (var1 instanceof DefaultHttpHeaders) {
         this.headers.set(((DefaultHttpHeaders)var1).headers);
         return this;
      } else {
         return super.set(var1);
      }
   }

   public HttpHeaders set(CharSequence var1, Iterable<?> var2) {
      this.headers.setObject(var1, (Iterable)var2);
      return this;
   }

   public HttpHeaders set(CharSequence var1, Object var2) {
      this.headers.setObject(var1, (Object)var2);
      return this;
   }

   public HttpHeaders set(String var1, Iterable<?> var2) {
      this.headers.setObject(var1, (Iterable)var2);
      return this;
   }

   public HttpHeaders set(String var1, Object var2) {
      this.headers.setObject(var1, (Object)var2);
      return this;
   }

   public HttpHeaders setInt(CharSequence var1, int var2) {
      this.headers.setInt(var1, var2);
      return this;
   }

   public HttpHeaders setShort(CharSequence var1, short var2) {
      this.headers.setShort(var1, var2);
      return this;
   }

   public int size() {
      return this.headers.size();
   }

   public Iterator<CharSequence> valueCharSequenceIterator(CharSequence var1) {
      return this.headers.valueIterator(var1);
   }

   public Iterator<String> valueStringIterator(CharSequence var1) {
      return new Iterator<String>(this, this.valueCharSequenceIterator(var1)) {
         final DefaultHttpHeaders this$0;
         final Iterator val$itr;

         {
            this.this$0 = var1;
            this.val$itr = var2;
         }

         public boolean hasNext() {
            return this.val$itr.hasNext();
         }

         public String next() {
            return ((CharSequence)this.val$itr.next()).toString();
         }

         public void remove() {
            this.val$itr.remove();
         }
      };
   }

   private static class HeaderValueConverter extends CharSequenceValueConverter {
      static final HeaderValueConverter INSTANCE = new HeaderValueConverter();

      private HeaderValueConverter() {
      }

      // $FF: synthetic method
      HeaderValueConverter(Object var1) {
         this();
      }

      public CharSequence convertObject(Object var1) {
         if (var1 instanceof CharSequence) {
            return (CharSequence)var1;
         } else if (var1 instanceof Date) {
            return DateFormatter.format((Date)var1);
         } else {
            return var1 instanceof Calendar ? DateFormatter.format(((Calendar)var1).getTime()) : var1.toString();
         }
      }
   }

   private static final class HeaderValueConverterAndValidator extends HeaderValueConverter {
      static final HeaderValueConverterAndValidator INSTANCE = new HeaderValueConverterAndValidator();

      private HeaderValueConverterAndValidator() {
         super(null);
      }

      private static int validateValueChar(CharSequence var0, int var1, char var2) {
         StringBuilder var3;
         if ((var2 & -16) == 0) {
            if (var2 == 0) {
               var3 = new StringBuilder();
               var3.append("a header value contains a prohibited character '\u0000': ");
               var3.append(var0);
               throw new IllegalArgumentException(var3.toString());
            }

            if (var2 == 11) {
               var3 = new StringBuilder();
               var3.append("a header value contains a prohibited character '\\v': ");
               var3.append(var0);
               throw new IllegalArgumentException(var3.toString());
            }

            if (var2 == '\f') {
               var3 = new StringBuilder();
               var3.append("a header value contains a prohibited character '\\f': ");
               var3.append(var0);
               throw new IllegalArgumentException(var3.toString());
            }
         }

         if (var1 != 0) {
            if (var1 == 1) {
               if (var2 == '\n') {
                  return 2;
               }

               var3 = new StringBuilder();
               var3.append("only '\\n' is allowed after '\\r': ");
               var3.append(var0);
               throw new IllegalArgumentException(var3.toString());
            }

            if (var1 == 2) {
               if (var2 != '\t' && var2 != ' ') {
                  var3 = new StringBuilder();
                  var3.append("only ' ' and '\\t' are allowed after '\\n': ");
                  var3.append(var0);
                  throw new IllegalArgumentException(var3.toString());
               }

               return 0;
            }
         } else {
            if (var2 == '\n') {
               return 2;
            }

            if (var2 == '\r') {
               return 1;
            }
         }

         return var1;
      }

      public CharSequence convertObject(Object var1) {
         CharSequence var4 = super.convertObject(var1);
         int var2 = 0;

         int var3;
         for(var3 = 0; var2 < var4.length(); ++var2) {
            var3 = validateValueChar(var4, var3, var4.charAt(var2));
         }

         if (var3 == 0) {
            return var4;
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("a header value must not end with '\\r' or '\\n':");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         }
      }
   }
}
