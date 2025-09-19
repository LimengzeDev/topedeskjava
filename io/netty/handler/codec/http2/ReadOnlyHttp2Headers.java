package io.netty.handler.codec.http2;

import io.netty.handler.codec.CharSequenceValueConverter;
import io.netty.handler.codec.Headers;
import io.netty.util.AsciiString;
import io.netty.util.HashingStrategy;
import io.netty.util.internal.EmptyArrays;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public final class ReadOnlyHttp2Headers implements Http2Headers {
   static final boolean $assertionsDisabled = false;
   private static final byte PSEUDO_HEADER_TOKEN = 58;
   private final AsciiString[] otherHeaders;
   private final AsciiString[] pseudoHeaders;

   private ReadOnlyHttp2Headers(boolean var1, AsciiString[] var2, AsciiString... var3) {
      if ((var3.length & 1) == 0) {
         if (var1) {
            validateHeaders(var2, var3);
         }

         this.pseudoHeaders = var2;
         this.otherHeaders = var3;
      } else {
         throw newInvalidArraySizeException();
      }
   }

   public static ReadOnlyHttp2Headers clientHeaders(boolean var0, AsciiString var1, AsciiString var2, AsciiString var3, AsciiString var4, AsciiString... var5) {
      return new ReadOnlyHttp2Headers(var0, new AsciiString[]{Http2Headers.PseudoHeaderName.METHOD.value(), var1, Http2Headers.PseudoHeaderName.PATH.value(), var2, Http2Headers.PseudoHeaderName.SCHEME.value(), var3, Http2Headers.PseudoHeaderName.AUTHORITY.value(), var4}, var5);
   }

   private static boolean contains(CharSequence var0, int var1, CharSequence var2, int var3, HashingStrategy<CharSequence> var4, AsciiString[] var5) {
      int var7 = var5.length;

      for(int var6 = 0; var6 < var7 - 1; var6 += 2) {
         AsciiString var9 = var5[var6];
         AsciiString var8 = var5[var6 + 1];
         if (var9.hashCode() == var1 && var8.hashCode() == var3 && var9.contentEqualsIgnoreCase(var0) && var4.equals(var8, var2)) {
            return true;
         }
      }

      return false;
   }

   private AsciiString get0(CharSequence var1) {
      int var4 = AsciiString.hashCode(var1);
      int var5 = this.pseudoHeaders.length;
      byte var3 = 0;

      int var2;
      AsciiString var6;
      for(var2 = 0; var2 < var5 - 1; var2 += 2) {
         var6 = this.pseudoHeaders[var2];
         if (var6.hashCode() == var4 && var6.contentEqualsIgnoreCase(var1)) {
            return this.pseudoHeaders[var2 + 1];
         }
      }

      var5 = this.otherHeaders.length;

      for(var2 = var3; var2 < var5 - 1; var2 += 2) {
         var6 = this.otherHeaders[var2];
         if (var6.hashCode() == var4 && var6.contentEqualsIgnoreCase(var1)) {
            return this.otherHeaders[var2 + 1];
         }
      }

      return null;
   }

   private static IllegalArgumentException newInvalidArraySizeException() {
      return new IllegalArgumentException("pseudoHeaders and otherHeaders must be arrays of [name, value] pairs");
   }

   public static ReadOnlyHttp2Headers serverHeaders(boolean var0, AsciiString var1, AsciiString... var2) {
      return new ReadOnlyHttp2Headers(var0, new AsciiString[]{Http2Headers.PseudoHeaderName.STATUS.value(), var1}, var2);
   }

   public static ReadOnlyHttp2Headers trailers(boolean var0, AsciiString... var1) {
      return new ReadOnlyHttp2Headers(var0, EmptyArrays.EMPTY_ASCII_STRINGS, var1);
   }

   private static void validateHeaders(AsciiString[] var0, AsciiString... var1) {
      StringBuilder var6;
      for(int var2 = 1; var2 < var0.length; var2 += 2) {
         if (var0[var2] == null) {
            var6 = new StringBuilder();
            var6.append("pseudoHeaders value at index ");
            var6.append(var2);
            var6.append(" is null");
            throw new IllegalArgumentException(var6.toString());
         }
      }

      int var5 = var1.length;
      int var3 = 0;

      boolean var8;
      for(boolean var4 = false; var3 < var5 - 1; var4 = var8) {
         AsciiString var7 = var1[var3];
         DefaultHttp2Headers.HTTP2_NAME_VALIDATOR.validateName(var7);
         if (!var4 && !var7.isEmpty() && var7.byteAt(0) != 58) {
            var8 = true;
         } else {
            var8 = var4;
            if (var4) {
               var8 = var4;
               if (!var7.isEmpty()) {
                  if (var7.byteAt(0) == 58) {
                     var6 = new StringBuilder();
                     var6.append("otherHeaders name at index ");
                     var6.append(var3);
                     var6.append(" is a pseudo header that appears after non-pseudo headers.");
                     throw new IllegalArgumentException(var6.toString());
                  }

                  var8 = var4;
               }
            }
         }

         int var9 = var3 + 1;
         if (var1[var9] == null) {
            var6 = new StringBuilder();
            var6.append("otherHeaders value at index ");
            var6.append(var9);
            var6.append(" is null");
            throw new IllegalArgumentException(var6.toString());
         }

         var3 += 2;
      }

   }

   public Http2Headers add(Headers<? extends CharSequence, ? extends CharSequence, ?> var1) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers add(CharSequence var1, CharSequence var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers add(CharSequence var1, Iterable<? extends CharSequence> var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers add(CharSequence var1, CharSequence... var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers addBoolean(CharSequence var1, boolean var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers addByte(CharSequence var1, byte var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers addChar(CharSequence var1, char var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers addDouble(CharSequence var1, double var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers addFloat(CharSequence var1, float var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers addInt(CharSequence var1, int var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers addLong(CharSequence var1, long var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers addObject(CharSequence var1, Iterable<?> var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers addObject(CharSequence var1, Object var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers addObject(CharSequence var1, Object... var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers addShort(CharSequence var1, short var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers addTimeMillis(CharSequence var1, long var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers authority(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public CharSequence authority() {
      return this.get((CharSequence)Http2Headers.PseudoHeaderName.AUTHORITY.value());
   }

   public Http2Headers clear() {
      throw new UnsupportedOperationException("read only");
   }

   public boolean contains(CharSequence var1) {
      boolean var2;
      if (this.get(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean contains(CharSequence var1, CharSequence var2) {
      return this.contains(var1, var2, false);
   }

   public boolean contains(CharSequence var1, CharSequence var2, boolean var3) {
      int var4 = AsciiString.hashCode(var1);
      HashingStrategy var6;
      if (var3) {
         var6 = AsciiString.CASE_INSENSITIVE_HASHER;
      } else {
         var6 = AsciiString.CASE_SENSITIVE_HASHER;
      }

      int var5 = var6.hashCode(var2);
      if (!contains(var1, var4, var2, var5, var6, this.otherHeaders) && !contains(var1, var4, var2, var5, var6, this.pseudoHeaders)) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   public boolean containsBoolean(CharSequence var1, boolean var2) {
      return this.contains((CharSequence)var1, (CharSequence)String.valueOf(var2));
   }

   public boolean containsByte(CharSequence var1, byte var2) {
      return this.contains((CharSequence)var1, (CharSequence)String.valueOf(var2));
   }

   public boolean containsChar(CharSequence var1, char var2) {
      return this.contains((CharSequence)var1, (CharSequence)String.valueOf(var2));
   }

   public boolean containsDouble(CharSequence var1, double var2) {
      return this.contains((CharSequence)var1, (CharSequence)String.valueOf(var2));
   }

   public boolean containsFloat(CharSequence var1, float var2) {
      return false;
   }

   public boolean containsInt(CharSequence var1, int var2) {
      return this.contains((CharSequence)var1, (CharSequence)String.valueOf(var2));
   }

   public boolean containsLong(CharSequence var1, long var2) {
      return this.contains((CharSequence)var1, (CharSequence)String.valueOf(var2));
   }

   public boolean containsObject(CharSequence var1, Object var2) {
      return var2 instanceof CharSequence ? this.contains(var1, (CharSequence)var2) : this.contains((CharSequence)var1, (CharSequence)var2.toString());
   }

   public boolean containsShort(CharSequence var1, short var2) {
      return this.contains((CharSequence)var1, (CharSequence)String.valueOf(var2));
   }

   public boolean containsTimeMillis(CharSequence var1, long var2) {
      return this.contains((CharSequence)var1, (CharSequence)String.valueOf(var2));
   }

   public CharSequence get(CharSequence var1) {
      return this.get0(var1);
   }

   public CharSequence get(CharSequence var1, CharSequence var2) {
      var1 = this.get(var1);
      if (var1 != null) {
         var2 = var1;
      }

      return var2;
   }

   public List<CharSequence> getAll(CharSequence var1) {
      int var4 = AsciiString.hashCode(var1);
      ArrayList var6 = new ArrayList();
      int var5 = this.pseudoHeaders.length;
      byte var3 = 0;

      int var2;
      AsciiString var7;
      for(var2 = 0; var2 < var5 - 1; var2 += 2) {
         var7 = this.pseudoHeaders[var2];
         if (var7.hashCode() == var4 && var7.contentEqualsIgnoreCase(var1)) {
            var6.add(this.pseudoHeaders[var2 + 1]);
         }
      }

      var5 = this.otherHeaders.length;

      for(var2 = var3; var2 < var5 - 1; var2 += 2) {
         var7 = this.otherHeaders[var2];
         if (var7.hashCode() == var4 && var7.contentEqualsIgnoreCase(var1)) {
            var6.add(this.otherHeaders[var2 + 1]);
         }
      }

      return var6;
   }

   public List<CharSequence> getAllAndRemove(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public CharSequence getAndRemove(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public CharSequence getAndRemove(CharSequence var1, CharSequence var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Boolean getBoolean(CharSequence var1) {
      AsciiString var2 = this.get0(var1);
      Boolean var3;
      if (var2 != null) {
         var3 = CharSequenceValueConverter.INSTANCE.convertToBoolean((CharSequence)var2);
      } else {
         var3 = null;
      }

      return var3;
   }

   public boolean getBoolean(CharSequence var1, boolean var2) {
      Boolean var3 = this.getBoolean(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Boolean getBooleanAndRemove(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public boolean getBooleanAndRemove(CharSequence var1, boolean var2) {
      throw new UnsupportedOperationException("read only");
   }

   public byte getByte(CharSequence var1, byte var2) {
      Byte var3 = this.getByte(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Byte getByte(CharSequence var1) {
      AsciiString var2 = this.get0(var1);
      Byte var3;
      if (var2 != null) {
         var3 = CharSequenceValueConverter.INSTANCE.convertToByte((CharSequence)var2);
      } else {
         var3 = null;
      }

      return var3;
   }

   public byte getByteAndRemove(CharSequence var1, byte var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Byte getByteAndRemove(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public char getChar(CharSequence var1, char var2) {
      Character var3 = this.getChar(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Character getChar(CharSequence var1) {
      AsciiString var2 = this.get0(var1);
      Character var3;
      if (var2 != null) {
         var3 = CharSequenceValueConverter.INSTANCE.convertToChar((CharSequence)var2);
      } else {
         var3 = null;
      }

      return var3;
   }

   public char getCharAndRemove(CharSequence var1, char var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Character getCharAndRemove(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public double getDouble(CharSequence var1, double var2) {
      Double var4 = this.getDouble(var1);
      if (var4 != null) {
         var2 = var4;
      }

      return var2;
   }

   public Double getDouble(CharSequence var1) {
      AsciiString var2 = this.get0(var1);
      Double var3;
      if (var2 != null) {
         var3 = CharSequenceValueConverter.INSTANCE.convertToDouble((CharSequence)var2);
      } else {
         var3 = null;
      }

      return var3;
   }

   public double getDoubleAndRemove(CharSequence var1, double var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Double getDoubleAndRemove(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public float getFloat(CharSequence var1, float var2) {
      Float var3 = this.getFloat(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Float getFloat(CharSequence var1) {
      AsciiString var2 = this.get0(var1);
      Float var3;
      if (var2 != null) {
         var3 = CharSequenceValueConverter.INSTANCE.convertToFloat((CharSequence)var2);
      } else {
         var3 = null;
      }

      return var3;
   }

   public float getFloatAndRemove(CharSequence var1, float var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Float getFloatAndRemove(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public int getInt(CharSequence var1, int var2) {
      Integer var3 = this.getInt(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Integer getInt(CharSequence var1) {
      AsciiString var2 = this.get0(var1);
      Integer var3;
      if (var2 != null) {
         var3 = CharSequenceValueConverter.INSTANCE.convertToInt((CharSequence)var2);
      } else {
         var3 = null;
      }

      return var3;
   }

   public int getIntAndRemove(CharSequence var1, int var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Integer getIntAndRemove(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public long getLong(CharSequence var1, long var2) {
      Long var4 = this.getLong(var1);
      if (var4 != null) {
         var2 = var4;
      }

      return var2;
   }

   public Long getLong(CharSequence var1) {
      AsciiString var2 = this.get0(var1);
      Long var3;
      if (var2 != null) {
         var3 = CharSequenceValueConverter.INSTANCE.convertToLong((CharSequence)var2);
      } else {
         var3 = null;
      }

      return var3;
   }

   public long getLongAndRemove(CharSequence var1, long var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Long getLongAndRemove(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public Short getShort(CharSequence var1) {
      AsciiString var2 = this.get0(var1);
      Short var3;
      if (var2 != null) {
         var3 = CharSequenceValueConverter.INSTANCE.convertToShort((CharSequence)var2);
      } else {
         var3 = null;
      }

      return var3;
   }

   public short getShort(CharSequence var1, short var2) {
      Short var3 = this.getShort(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Short getShortAndRemove(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public short getShortAndRemove(CharSequence var1, short var2) {
      throw new UnsupportedOperationException("read only");
   }

   public long getTimeMillis(CharSequence var1, long var2) {
      Long var4 = this.getTimeMillis(var1);
      if (var4 != null) {
         var2 = var4;
      }

      return var2;
   }

   public Long getTimeMillis(CharSequence var1) {
      AsciiString var2 = this.get0(var1);
      Long var3;
      if (var2 != null) {
         var3 = CharSequenceValueConverter.INSTANCE.convertToTimeMillis((CharSequence)var2);
      } else {
         var3 = null;
      }

      return var3;
   }

   public long getTimeMillisAndRemove(CharSequence var1, long var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Long getTimeMillisAndRemove(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.pseudoHeaders.length == 0 && this.otherHeaders.length == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Iterator<Map.Entry<CharSequence, CharSequence>> iterator() {
      return new ReadOnlyIterator(this);
   }

   public Http2Headers method(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public CharSequence method() {
      return this.get((CharSequence)Http2Headers.PseudoHeaderName.METHOD.value());
   }

   public Set<CharSequence> names() {
      if (this.isEmpty()) {
         return Collections.emptySet();
      } else {
         LinkedHashSet var4 = new LinkedHashSet(this.size());
         int var3 = this.pseudoHeaders.length;
         byte var2 = 0;

         int var1;
         for(var1 = 0; var1 < var3 - 1; var1 += 2) {
            var4.add(this.pseudoHeaders[var1]);
         }

         var3 = this.otherHeaders.length;

         for(var1 = var2; var1 < var3 - 1; var1 += 2) {
            var4.add(this.otherHeaders[var1]);
         }

         return var4;
      }
   }

   public Http2Headers path(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public CharSequence path() {
      return this.get((CharSequence)Http2Headers.PseudoHeaderName.PATH.value());
   }

   public boolean remove(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers scheme(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public CharSequence scheme() {
      return this.get((CharSequence)Http2Headers.PseudoHeaderName.SCHEME.value());
   }

   public Http2Headers set(Headers<? extends CharSequence, ? extends CharSequence, ?> var1) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers set(CharSequence var1, CharSequence var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers set(CharSequence var1, Iterable<? extends CharSequence> var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers set(CharSequence var1, CharSequence... var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers setAll(Headers<? extends CharSequence, ? extends CharSequence, ?> var1) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers setBoolean(CharSequence var1, boolean var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers setByte(CharSequence var1, byte var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers setChar(CharSequence var1, char var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers setDouble(CharSequence var1, double var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers setFloat(CharSequence var1, float var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers setInt(CharSequence var1, int var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers setLong(CharSequence var1, long var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers setObject(CharSequence var1, Iterable<?> var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers setObject(CharSequence var1, Object var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers setObject(CharSequence var1, Object... var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers setShort(CharSequence var1, short var2) {
      throw new UnsupportedOperationException("read only");
   }

   public Http2Headers setTimeMillis(CharSequence var1, long var2) {
      throw new UnsupportedOperationException("read only");
   }

   public int size() {
      return this.pseudoHeaders.length + this.otherHeaders.length >>> 1;
   }

   public Http2Headers status(CharSequence var1) {
      throw new UnsupportedOperationException("read only");
   }

   public CharSequence status() {
      return this.get((CharSequence)Http2Headers.PseudoHeaderName.STATUS.value());
   }

   public String toString() {
      StringBuilder var3 = new StringBuilder(this.getClass().getSimpleName());
      var3.append('[');
      Iterator var2 = this.iterator();

      for(String var1 = ""; var2.hasNext(); var1 = ", ") {
         Map.Entry var4 = (Map.Entry)var2.next();
         var3.append(var1);
         var3.append((CharSequence)var4.getKey());
         var3.append(": ");
         var3.append((CharSequence)var4.getValue());
      }

      var3.append(']');
      return var3.toString();
   }

   public Iterator<CharSequence> valueIterator(CharSequence var1) {
      return new ReadOnlyValueIterator(this, var1);
   }

   private final class ReadOnlyIterator implements Map.Entry<CharSequence, CharSequence>, Iterator<Map.Entry<CharSequence, CharSequence>> {
      private AsciiString[] current;
      private int i;
      private AsciiString key;
      final ReadOnlyHttp2Headers this$0;
      private AsciiString value;

      private ReadOnlyIterator(ReadOnlyHttp2Headers var1) {
         this.this$0 = var1;
         AsciiString[] var2;
         if (var1.pseudoHeaders.length != 0) {
            var2 = var1.pseudoHeaders;
         } else {
            var2 = var1.otherHeaders;
         }

         this.current = var2;
      }

      // $FF: synthetic method
      ReadOnlyIterator(ReadOnlyHttp2Headers var1, Object var2) {
         this(var1);
      }

      public CharSequence getKey() {
         return this.key;
      }

      public CharSequence getValue() {
         return this.value;
      }

      public boolean hasNext() {
         boolean var1;
         if (this.i != this.current.length) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public Map.Entry<CharSequence, CharSequence> next() {
         if (this.hasNext()) {
            AsciiString[] var2 = this.current;
            int var1 = this.i;
            this.key = var2[var1];
            this.value = var2[var1 + 1];
            var1 += 2;
            this.i = var1;
            if (var1 == var2.length && var2 == this.this$0.pseudoHeaders) {
               this.current = this.this$0.otherHeaders;
               this.i = 0;
            }

            return this;
         } else {
            throw new NoSuchElementException();
         }
      }

      public void remove() {
         throw new UnsupportedOperationException("read only");
      }

      public CharSequence setValue(CharSequence var1) {
         throw new UnsupportedOperationException("read only");
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.key.toString());
         var1.append('=');
         var1.append(this.value.toString());
         return var1.toString();
      }
   }

   private final class ReadOnlyValueIterator implements Iterator<CharSequence> {
      private AsciiString[] current;
      private int i;
      private final CharSequence name;
      private final int nameHash;
      private AsciiString next;
      final ReadOnlyHttp2Headers this$0;

      ReadOnlyValueIterator(ReadOnlyHttp2Headers var1, CharSequence var2) {
         this.this$0 = var1;
         AsciiString[] var3;
         if (var1.pseudoHeaders.length != 0) {
            var3 = var1.pseudoHeaders;
         } else {
            var3 = var1.otherHeaders;
         }

         this.current = var3;
         this.nameHash = AsciiString.hashCode(var2);
         this.name = var2;
         this.calculateNext();
      }

      private void calculateNext() {
         while(true) {
            int var1 = this.i;
            AsciiString[] var2 = this.current;
            if (var1 >= var2.length) {
               if (var1 >= var2.length && var2 == this.this$0.pseudoHeaders) {
                  this.i = 0;
                  this.current = this.this$0.otherHeaders;
                  this.calculateNext();
               } else {
                  this.next = null;
               }

               return;
            }

            AsciiString var3 = var2[var1];
            if (var3.hashCode() == this.nameHash && var3.contentEqualsIgnoreCase(this.name)) {
               var2 = this.current;
               var1 = this.i;
               this.next = var2[var1 + 1];
               this.i = var1 + 2;
               return;
            }

            this.i += 2;
         }
      }

      public boolean hasNext() {
         boolean var1;
         if (this.next != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public CharSequence next() {
         if (this.hasNext()) {
            AsciiString var1 = this.next;
            this.calculateNext();
            return var1;
         } else {
            throw new NoSuchElementException();
         }
      }

      public void remove() {
         throw new UnsupportedOperationException("read only");
      }
   }
}
