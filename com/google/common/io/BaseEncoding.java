package com.google.common.io;

import com.google.common.base.Ascii;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.math.RoundingMode;
import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public abstract class BaseEncoding {
   private static final BaseEncoding BASE16;
   private static final BaseEncoding BASE32;
   private static final BaseEncoding BASE32_HEX;
   private static final BaseEncoding BASE64;
   private static final BaseEncoding BASE64_URL;

   static {
      Character var0 = '=';
      BASE64 = new Base64Encoding("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", var0);
      BASE64_URL = new Base64Encoding("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", var0);
      BASE32 = new StandardBaseEncoding("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", var0);
      BASE32_HEX = new StandardBaseEncoding("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", var0);
      BASE16 = new Base16Encoding("base16()", "0123456789ABCDEF");
   }

   BaseEncoding() {
   }

   public static BaseEncoding base16() {
      return BASE16;
   }

   public static BaseEncoding base32() {
      return BASE32;
   }

   public static BaseEncoding base32Hex() {
      return BASE32_HEX;
   }

   public static BaseEncoding base64() {
      return BASE64;
   }

   public static BaseEncoding base64Url() {
      return BASE64_URL;
   }

   private static byte[] extract(byte[] var0, int var1) {
      if (var1 == var0.length) {
         return var0;
      } else {
         byte[] var2 = new byte[var1];
         System.arraycopy(var0, 0, var2, 0, var1);
         return var2;
      }
   }

   static Reader ignoringReader(Reader var0, String var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new Reader(var0, var1) {
         final Reader val$delegate;
         final String val$toIgnore;

         {
            this.val$delegate = var1;
            this.val$toIgnore = var2;
         }

         public void close() throws IOException {
            this.val$delegate.close();
         }

         public int read() throws IOException {
            int var1;
            do {
               var1 = this.val$delegate.read();
            } while(var1 != -1 && this.val$toIgnore.indexOf((char)var1) >= 0);

            return var1;
         }

         public int read(char[] var1, int var2, int var3) throws IOException {
            throw new UnsupportedOperationException();
         }
      };
   }

   static Appendable separatingAppendable(Appendable var0, String var1, int var2) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      boolean var3;
      if (var2 > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      return new Appendable(var2, var0, var1) {
         int charsUntilSeparator;
         final int val$afterEveryChars;
         final Appendable val$delegate;
         final String val$separator;

         {
            this.val$afterEveryChars = var1;
            this.val$delegate = var2;
            this.val$separator = var3;
            this.charsUntilSeparator = var1;
         }

         public Appendable append(char var1) throws IOException {
            if (this.charsUntilSeparator == 0) {
               this.val$delegate.append(this.val$separator);
               this.charsUntilSeparator = this.val$afterEveryChars;
            }

            this.val$delegate.append(var1);
            --this.charsUntilSeparator;
            return this;
         }

         public Appendable append(@NullableDecl CharSequence var1) throws IOException {
            throw new UnsupportedOperationException();
         }

         public Appendable append(@NullableDecl CharSequence var1, int var2, int var3) throws IOException {
            throw new UnsupportedOperationException();
         }
      };
   }

   static Writer separatingWriter(Writer var0, String var1, int var2) {
      return new Writer(separatingAppendable(var0, var1, var2), var0) {
         final Writer val$delegate;
         final Appendable val$seperatingAppendable;

         {
            this.val$seperatingAppendable = var1;
            this.val$delegate = var2;
         }

         public void close() throws IOException {
            this.val$delegate.close();
         }

         public void flush() throws IOException {
            this.val$delegate.flush();
         }

         public void write(int var1) throws IOException {
            this.val$seperatingAppendable.append((char)var1);
         }

         public void write(char[] var1, int var2, int var3) throws IOException {
            throw new UnsupportedOperationException();
         }
      };
   }

   public abstract boolean canDecode(CharSequence var1);

   public final byte[] decode(CharSequence var1) {
      try {
         byte[] var3 = this.decodeChecked(var1);
         return var3;
      } catch (DecodingException var2) {
         throw new IllegalArgumentException(var2);
      }
   }

   final byte[] decodeChecked(CharSequence var1) throws DecodingException {
      CharSequence var2 = this.trimTrailingPadding(var1);
      byte[] var3 = new byte[this.maxDecodedSize(var2.length())];
      return extract(var3, this.decodeTo(var3, var2));
   }

   abstract int decodeTo(byte[] var1, CharSequence var2) throws DecodingException;

   public final ByteSource decodingSource(CharSource var1) {
      Preconditions.checkNotNull(var1);
      return new ByteSource(this, var1) {
         final BaseEncoding this$0;
         final CharSource val$encodedSource;

         {
            this.this$0 = var1;
            this.val$encodedSource = var2;
         }

         public InputStream openStream() throws IOException {
            return this.this$0.decodingStream(this.val$encodedSource.openStream());
         }
      };
   }

   public abstract InputStream decodingStream(Reader var1);

   public String encode(byte[] var1) {
      return this.encode(var1, 0, var1.length);
   }

   public final String encode(byte[] var1, int var2, int var3) {
      Preconditions.checkPositionIndexes(var2, var2 + var3, var1.length);
      StringBuilder var4 = new StringBuilder(this.maxEncodedSize(var3));

      try {
         this.encodeTo(var4, var1, var2, var3);
      } catch (IOException var5) {
         throw new AssertionError(var5);
      }

      return var4.toString();
   }

   abstract void encodeTo(Appendable var1, byte[] var2, int var3, int var4) throws IOException;

   public final ByteSink encodingSink(CharSink var1) {
      Preconditions.checkNotNull(var1);
      return new ByteSink(this, var1) {
         final BaseEncoding this$0;
         final CharSink val$encodedSink;

         {
            this.this$0 = var1;
            this.val$encodedSink = var2;
         }

         public OutputStream openStream() throws IOException {
            return this.this$0.encodingStream(this.val$encodedSink.openStream());
         }
      };
   }

   public abstract OutputStream encodingStream(Writer var1);

   public abstract BaseEncoding lowerCase();

   abstract int maxDecodedSize(int var1);

   abstract int maxEncodedSize(int var1);

   public abstract BaseEncoding omitPadding();

   CharSequence trimTrailingPadding(CharSequence var1) {
      return (CharSequence)Preconditions.checkNotNull(var1);
   }

   public abstract BaseEncoding upperCase();

   public abstract BaseEncoding withPadChar(char var1);

   public abstract BaseEncoding withSeparator(String var1, int var2);

   private static final class Alphabet {
      final int bitsPerChar;
      final int bytesPerChunk;
      private final char[] chars;
      final int charsPerChunk;
      private final byte[] decodabet;
      final int mask;
      private final String name;
      private final boolean[] validPadding;

      Alphabet(String var1, char[] var2) {
         this.name = (String)Preconditions.checkNotNull(var1);
         this.chars = (char[])Preconditions.checkNotNull(var2);

         int var4;
         try {
            var4 = IntMath.log2(var2.length, RoundingMode.UNNECESSARY);
            this.bitsPerChar = var4;
         } catch (ArithmeticException var9) {
            StringBuilder var10 = new StringBuilder();
            var10.append("Illegal alphabet length ");
            var10.append(var2.length);
            throw new IllegalArgumentException(var10.toString(), var9);
         }

         int var5 = Math.min(8, Integer.lowestOneBit(var4));

         try {
            this.charsPerChunk = 8 / var5;
            this.bytesPerChunk = var4 / var5;
         } catch (ArithmeticException var8) {
            StringBuilder var7 = new StringBuilder();
            var7.append("Illegal alphabet ");
            var7.append(new String(var2));
            throw new IllegalArgumentException(var7.toString(), var8);
         }

         this.mask = var2.length - 1;
         byte[] var11 = new byte[128];
         Arrays.fill(var11, (byte)-1);
         byte var13 = 0;

         for(var4 = 0; var4 < var2.length; ++var4) {
            char var3 = var2[var4];
            boolean var6;
            if (var3 < 128) {
               var6 = true;
            } else {
               var6 = false;
            }

            Preconditions.checkArgument(var6, "Non-ASCII character: %s", var3);
            if (var11[var3] == -1) {
               var6 = true;
            } else {
               var6 = false;
            }

            Preconditions.checkArgument(var6, "Duplicate character: %s", var3);
            var11[var3] = (byte)var4;
         }

         this.decodabet = var11;
         boolean[] var12 = new boolean[this.charsPerChunk];

         for(var4 = var13; var4 < this.bytesPerChunk; ++var4) {
            var12[IntMath.divide(var4 * 8, this.bitsPerChar, RoundingMode.CEILING)] = true;
         }

         this.validPadding = var12;
      }

      private boolean hasLowerCase() {
         char[] var3 = this.chars;
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            if (Ascii.isLowerCase(var3[var1])) {
               return true;
            }
         }

         return false;
      }

      private boolean hasUpperCase() {
         char[] var3 = this.chars;
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            if (Ascii.isUpperCase(var3[var1])) {
               return true;
            }
         }

         return false;
      }

      boolean canDecode(char var1) {
         boolean var2;
         if (var1 <= 127 && this.decodabet[var1] != -1) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      int decode(char var1) throws DecodingException {
         StringBuilder var3;
         if (var1 <= 127) {
            byte var2 = this.decodabet[var1];
            if (var2 == -1) {
               if (var1 > ' ' && var1 != 127) {
                  var3 = new StringBuilder();
                  var3.append("Unrecognized character: ");
                  var3.append(var1);
                  throw new DecodingException(var3.toString());
               } else {
                  var3 = new StringBuilder();
                  var3.append("Unrecognized character: 0x");
                  var3.append(Integer.toHexString(var1));
                  throw new DecodingException(var3.toString());
               }
            } else {
               return var2;
            }
         } else {
            var3 = new StringBuilder();
            var3.append("Unrecognized character: 0x");
            var3.append(Integer.toHexString(var1));
            throw new DecodingException(var3.toString());
         }
      }

      char encode(int var1) {
         return this.chars[var1];
      }

      public boolean equals(@NullableDecl Object var1) {
         if (var1 instanceof Alphabet) {
            Alphabet var2 = (Alphabet)var1;
            return Arrays.equals(this.chars, var2.chars);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return Arrays.hashCode(this.chars);
      }

      boolean isValidPaddingStartPosition(int var1) {
         return this.validPadding[var1 % this.charsPerChunk];
      }

      Alphabet lowerCase() {
         if (!this.hasUpperCase()) {
            return this;
         } else {
            Preconditions.checkState(this.hasLowerCase() ^ true, "Cannot call lowerCase() on a mixed-case alphabet");
            char[] var2 = new char[this.chars.length];
            int var1 = 0;

            while(true) {
               char[] var3 = this.chars;
               if (var1 >= var3.length) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append(this.name);
                  var4.append(".lowerCase()");
                  return new Alphabet(var4.toString(), var2);
               }

               var2[var1] = Ascii.toLowerCase(var3[var1]);
               ++var1;
            }
         }
      }

      public boolean matches(char var1) {
         byte[] var3 = this.decodabet;
         boolean var2;
         if (var1 < var3.length && var3[var1] != -1) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public String toString() {
         return this.name;
      }

      Alphabet upperCase() {
         if (!this.hasLowerCase()) {
            return this;
         } else {
            Preconditions.checkState(this.hasUpperCase() ^ true, "Cannot call upperCase() on a mixed-case alphabet");
            char[] var2 = new char[this.chars.length];
            int var1 = 0;

            while(true) {
               char[] var3 = this.chars;
               if (var1 >= var3.length) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append(this.name);
                  var4.append(".upperCase()");
                  return new Alphabet(var4.toString(), var2);
               }

               var2[var1] = Ascii.toUpperCase(var3[var1]);
               ++var1;
            }
         }
      }
   }

   static final class Base16Encoding extends StandardBaseEncoding {
      final char[] encoding;

      private Base16Encoding(Alphabet var1) {
         super(var1, (Character)null);
         this.encoding = new char[512];
         int var3 = var1.chars.length;
         int var2 = 0;
         boolean var4;
         if (var3 == 16) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4);

         while(var2 < 256) {
            this.encoding[var2] = var1.encode(var2 >>> 4);
            this.encoding[var2 | 256] = var1.encode(var2 & 15);
            ++var2;
         }

      }

      Base16Encoding(String var1, String var2) {
         this(new Alphabet(var1, var2.toCharArray()));
      }

      int decodeTo(byte[] var1, CharSequence var2) throws DecodingException {
         Preconditions.checkNotNull(var1);
         if (var2.length() % 2 == 1) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Invalid input length ");
            var5.append(var2.length());
            throw new DecodingException(var5.toString());
         } else {
            int var4 = 0;

            int var3;
            for(var3 = 0; var4 < var2.length(); ++var3) {
               var1[var3] = (byte)(this.alphabet.decode(var2.charAt(var4)) << 4 | this.alphabet.decode(var2.charAt(var4 + 1)));
               var4 += 2;
            }

            return var3;
         }
      }

      void encodeTo(Appendable var1, byte[] var2, int var3, int var4) throws IOException {
         Preconditions.checkNotNull(var1);
         Preconditions.checkPositionIndexes(var3, var3 + var4, var2.length);

         for(int var5 = 0; var5 < var4; ++var5) {
            int var6 = var2[var3 + var5] & 255;
            var1.append(this.encoding[var6]);
            var1.append(this.encoding[var6 | 256]);
         }

      }

      BaseEncoding newInstance(Alphabet var1, @NullableDecl Character var2) {
         return new Base16Encoding(var1);
      }
   }

   static final class Base64Encoding extends StandardBaseEncoding {
      private Base64Encoding(Alphabet var1, @NullableDecl Character var2) {
         super(var1, var2);
         boolean var3;
         if (var1.chars.length == 64) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkArgument(var3);
      }

      Base64Encoding(String var1, String var2, @NullableDecl Character var3) {
         this(new Alphabet(var1, var2.toCharArray()), var3);
      }

      int decodeTo(byte[] var1, CharSequence var2) throws DecodingException {
         Preconditions.checkNotNull(var1);
         var2 = this.trimTrailingPadding(var2);
         if (this.alphabet.isValidPaddingStartPosition(var2.length())) {
            int var4 = 0;
            int var3 = 0;

            while(var4 < var2.length()) {
               Alphabet var9 = this.alphabet;
               int var6 = var4 + 1;
               var4 = var9.decode(var2.charAt(var4));
               var9 = this.alphabet;
               int var5 = var6 + 1;
               int var8 = var4 << 18 | var9.decode(var2.charAt(var6)) << 12;
               var6 = var3 + 1;
               var1[var3] = (byte)(var8 >>> 16);
               var3 = var6;
               var4 = var5;
               if (var5 < var2.length()) {
                  var9 = this.alphabet;
                  int var7 = var5 + 1;
                  var8 |= var9.decode(var2.charAt(var5)) << 6;
                  var3 = var6 + 1;
                  var1[var6] = (byte)(var8 >>> 8 & 255);
                  if (var7 < var2.length()) {
                     var9 = this.alphabet;
                     var4 = var7 + 1;
                     var6 = var9.decode(var2.charAt(var7));
                     var5 = var3 + 1;
                     var1[var3] = (byte)((var8 | var6) & 255);
                     var3 = var5;
                  } else {
                     var4 = var7;
                  }
               }
            }

            return var3;
         } else {
            StringBuilder var10 = new StringBuilder();
            var10.append("Invalid input length ");
            var10.append(var2.length());
            throw new DecodingException(var10.toString());
         }
      }

      void encodeTo(Appendable var1, byte[] var2, int var3, int var4) throws IOException {
         Preconditions.checkNotNull(var1);
         int var5 = var3 + var4;
         Preconditions.checkPositionIndexes(var3, var5, var2.length);

         while(var4 >= 3) {
            int var6 = var3 + 1;
            byte var7 = var2[var3];
            var3 = var6 + 1;
            var6 = (var7 & 255) << 16 | (var2[var6] & 255) << 8 | var2[var3] & 255;
            var1.append(this.alphabet.encode(var6 >>> 18));
            var1.append(this.alphabet.encode(var6 >>> 12 & 63));
            var1.append(this.alphabet.encode(var6 >>> 6 & 63));
            var1.append(this.alphabet.encode(var6 & 63));
            var4 -= 3;
            ++var3;
         }

         if (var3 < var5) {
            this.encodeChunkTo(var1, var2, var3, var5 - var3);
         }

      }

      BaseEncoding newInstance(Alphabet var1, @NullableDecl Character var2) {
         return new Base64Encoding(var1, var2);
      }
   }

   public static final class DecodingException extends IOException {
      DecodingException(String var1) {
         super(var1);
      }

      DecodingException(Throwable var1) {
         super(var1);
      }
   }

   static final class SeparatedBaseEncoding extends BaseEncoding {
      private final int afterEveryChars;
      private final BaseEncoding delegate;
      private final String separator;

      SeparatedBaseEncoding(BaseEncoding var1, String var2, int var3) {
         this.delegate = (BaseEncoding)Preconditions.checkNotNull(var1);
         this.separator = (String)Preconditions.checkNotNull(var2);
         this.afterEveryChars = var3;
         boolean var4;
         if (var3 > 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "Cannot add a separator after every %s chars", var3);
      }

      public boolean canDecode(CharSequence var1) {
         StringBuilder var4 = new StringBuilder();

         for(int var3 = 0; var3 < var1.length(); ++var3) {
            char var2 = var1.charAt(var3);
            if (this.separator.indexOf(var2) < 0) {
               var4.append(var2);
            }
         }

         return this.delegate.canDecode(var4);
      }

      int decodeTo(byte[] var1, CharSequence var2) throws DecodingException {
         StringBuilder var5 = new StringBuilder(var2.length());

         for(int var4 = 0; var4 < var2.length(); ++var4) {
            char var3 = var2.charAt(var4);
            if (this.separator.indexOf(var3) < 0) {
               var5.append(var3);
            }
         }

         return this.delegate.decodeTo(var1, var5);
      }

      public InputStream decodingStream(Reader var1) {
         return this.delegate.decodingStream(ignoringReader(var1, this.separator));
      }

      void encodeTo(Appendable var1, byte[] var2, int var3, int var4) throws IOException {
         this.delegate.encodeTo(separatingAppendable(var1, this.separator, this.afterEveryChars), var2, var3, var4);
      }

      public OutputStream encodingStream(Writer var1) {
         return this.delegate.encodingStream(separatingWriter(var1, this.separator, this.afterEveryChars));
      }

      public BaseEncoding lowerCase() {
         return this.delegate.lowerCase().withSeparator(this.separator, this.afterEveryChars);
      }

      int maxDecodedSize(int var1) {
         return this.delegate.maxDecodedSize(var1);
      }

      int maxEncodedSize(int var1) {
         var1 = this.delegate.maxEncodedSize(var1);
         return var1 + this.separator.length() * IntMath.divide(Math.max(0, var1 - 1), this.afterEveryChars, RoundingMode.FLOOR);
      }

      public BaseEncoding omitPadding() {
         return this.delegate.omitPadding().withSeparator(this.separator, this.afterEveryChars);
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.delegate);
         var1.append(".withSeparator(\"");
         var1.append(this.separator);
         var1.append("\", ");
         var1.append(this.afterEveryChars);
         var1.append(")");
         return var1.toString();
      }

      CharSequence trimTrailingPadding(CharSequence var1) {
         return this.delegate.trimTrailingPadding(var1);
      }

      public BaseEncoding upperCase() {
         return this.delegate.upperCase().withSeparator(this.separator, this.afterEveryChars);
      }

      public BaseEncoding withPadChar(char var1) {
         return this.delegate.withPadChar(var1).withSeparator(this.separator, this.afterEveryChars);
      }

      public BaseEncoding withSeparator(String var1, int var2) {
         throw new UnsupportedOperationException("Already have a separator");
      }
   }

   static class StandardBaseEncoding extends BaseEncoding {
      final Alphabet alphabet;
      @MonotonicNonNullDecl
      private transient BaseEncoding lowerCase;
      @NullableDecl
      final Character paddingChar;
      @MonotonicNonNullDecl
      private transient BaseEncoding upperCase;

      StandardBaseEncoding(Alphabet var1, @NullableDecl Character var2) {
         this.alphabet = (Alphabet)Preconditions.checkNotNull(var1);
         boolean var3;
         if (var2 != null && var1.matches(var2)) {
            var3 = false;
         } else {
            var3 = true;
         }

         Preconditions.checkArgument(var3, "Padding character %s was already in alphabet", var2);
         this.paddingChar = var2;
      }

      StandardBaseEncoding(String var1, String var2, @NullableDecl Character var3) {
         this(new Alphabet(var1, var2.toCharArray()), var3);
      }

      public boolean canDecode(CharSequence var1) {
         Preconditions.checkNotNull(var1);
         var1 = this.trimTrailingPadding(var1);
         if (!this.alphabet.isValidPaddingStartPosition(var1.length())) {
            return false;
         } else {
            for(int var2 = 0; var2 < var1.length(); ++var2) {
               if (!this.alphabet.canDecode(var1.charAt(var2))) {
                  return false;
               }
            }

            return true;
         }
      }

      int decodeTo(byte[] var1, CharSequence var2) throws DecodingException {
         Preconditions.checkNotNull(var1);
         var2 = this.trimTrailingPadding(var2);
         if (!this.alphabet.isValidPaddingStartPosition(var2.length())) {
            StringBuilder var13 = new StringBuilder();
            var13.append("Invalid input length ");
            var13.append(var2.length());
            throw new DecodingException(var13.toString());
         } else {
            int var3 = 0;

            int var4;
            for(var4 = 0; var3 < var2.length(); var3 += this.alphabet.charsPerChunk) {
               long var9 = 0L;
               int var6 = 0;

               int var5;
               int var7;
               for(var5 = 0; var6 < this.alphabet.charsPerChunk; var5 = var7) {
                  long var11 = var9 << this.alphabet.bitsPerChar;
                  var9 = var11;
                  var7 = var5;
                  if (var3 + var6 < var2.length()) {
                     var9 = var11 | (long)this.alphabet.decode(var2.charAt(var5 + var3));
                     var7 = var5 + 1;
                  }

                  ++var6;
               }

               var7 = this.alphabet.bytesPerChunk;
               int var8 = this.alphabet.bitsPerChar;

               for(var6 = (this.alphabet.bytesPerChunk - 1) * 8; var6 >= var7 * 8 - var5 * var8; ++var4) {
                  var1[var4] = (byte)((int)(var9 >>> var6 & 255L));
                  var6 -= 8;
               }
            }

            return var4;
         }
      }

      public InputStream decodingStream(Reader var1) {
         Preconditions.checkNotNull(var1);
         return new InputStream(this, var1) {
            int bitBuffer;
            int bitBufferLength;
            boolean hitPadding;
            int readChars;
            final StandardBaseEncoding this$0;
            final Reader val$reader;

            {
               this.this$0 = var1;
               this.val$reader = var2;
               this.bitBuffer = 0;
               this.bitBufferLength = 0;
               this.readChars = 0;
               this.hitPadding = false;
            }

            public void close() throws IOException {
               this.val$reader.close();
            }

            public int read() throws IOException {
               while(true) {
                  int var2 = this.val$reader.read();
                  StringBuilder var3;
                  if (var2 == -1) {
                     if (!this.hitPadding && !this.this$0.alphabet.isValidPaddingStartPosition(this.readChars)) {
                        var3 = new StringBuilder();
                        var3.append("Invalid input length ");
                        var3.append(this.readChars);
                        throw new DecodingException(var3.toString());
                     }

                     return -1;
                  }

                  ++this.readChars;
                  char var1 = (char)var2;
                  if (this.this$0.paddingChar != null && this.this$0.paddingChar == var1) {
                     if (!this.hitPadding && (this.readChars == 1 || !this.this$0.alphabet.isValidPaddingStartPosition(this.readChars - 1))) {
                        var3 = new StringBuilder();
                        var3.append("Padding cannot start at index ");
                        var3.append(this.readChars);
                        throw new DecodingException(var3.toString());
                     }

                     this.hitPadding = true;
                  } else {
                     if (!this.hitPadding) {
                        var2 = this.bitBuffer << this.this$0.alphabet.bitsPerChar;
                        this.bitBuffer = var2;
                        this.bitBuffer = this.this$0.alphabet.decode(var1) | var2;
                        var2 = this.bitBufferLength + this.this$0.alphabet.bitsPerChar;
                        this.bitBufferLength = var2;
                        if (var2 < 8) {
                           continue;
                        }

                        var2 -= 8;
                        this.bitBufferLength = var2;
                        return this.bitBuffer >> var2 & 255;
                     }

                     var3 = new StringBuilder();
                     var3.append("Expected padding character but found '");
                     var3.append(var1);
                     var3.append("' at index ");
                     var3.append(this.readChars);
                     throw new DecodingException(var3.toString());
                  }
               }
            }

            public int read(byte[] var1, int var2, int var3) throws IOException {
               int var5 = var3 + var2;
               Preconditions.checkPositionIndexes(var2, var5, var1.length);

               for(var3 = var2; var3 < var5; ++var3) {
                  int var6 = this.read();
                  byte var4 = -1;
                  if (var6 == -1) {
                     var2 = var3 - var2;
                     if (var2 == 0) {
                        var2 = var4;
                     }

                     return var2;
                  }

                  var1[var3] = (byte)var6;
               }

               return var3 - var2;
            }
         };
      }

      void encodeChunkTo(Appendable var1, byte[] var2, int var3, int var4) throws IOException {
         Preconditions.checkNotNull(var1);
         Preconditions.checkPositionIndexes(var3, var3 + var4, var2.length);
         int var5 = this.alphabet.bytesPerChunk;
         int var6 = 0;
         boolean var8;
         if (var4 <= var5) {
            var8 = true;
         } else {
            var8 = false;
         }

         Preconditions.checkArgument(var8);
         long var9 = 0L;

         for(var5 = 0; var5 < var4; ++var5) {
            var9 = (var9 | (long)(var2[var3 + var5] & 255)) << 8;
         }

         var5 = this.alphabet.bitsPerChar;

         for(var3 = var6; var3 < var4 * 8; var3 += this.alphabet.bitsPerChar) {
            var6 = (int)(var9 >>> (var4 + 1) * 8 - var5 - var3);
            int var7 = this.alphabet.mask;
            var1.append(this.alphabet.encode(var6 & var7));
         }

         if (this.paddingChar != null) {
            while(var3 < this.alphabet.bytesPerChunk * 8) {
               var1.append(this.paddingChar);
               var3 += this.alphabet.bitsPerChar;
            }
         }

      }

      void encodeTo(Appendable var1, byte[] var2, int var3, int var4) throws IOException {
         Preconditions.checkNotNull(var1);
         Preconditions.checkPositionIndexes(var3, var3 + var4, var2.length);

         for(int var5 = 0; var5 < var4; var5 += this.alphabet.bytesPerChunk) {
            this.encodeChunkTo(var1, var2, var3 + var5, Math.min(this.alphabet.bytesPerChunk, var4 - var5));
         }

      }

      public OutputStream encodingStream(Writer var1) {
         Preconditions.checkNotNull(var1);
         return new OutputStream(this, var1) {
            int bitBuffer;
            int bitBufferLength;
            final StandardBaseEncoding this$0;
            final Writer val$out;
            int writtenChars;

            {
               this.this$0 = var1;
               this.val$out = var2;
               this.bitBuffer = 0;
               this.bitBufferLength = 0;
               this.writtenChars = 0;
            }

            public void close() throws IOException {
               if (this.bitBufferLength > 0) {
                  int var2 = this.bitBuffer;
                  int var3 = this.this$0.alphabet.bitsPerChar;
                  int var1 = this.bitBufferLength;
                  int var4 = this.this$0.alphabet.mask;
                  this.val$out.write(this.this$0.alphabet.encode(var2 << var3 - var1 & var4));
                  ++this.writtenChars;
                  if (this.this$0.paddingChar != null) {
                     while(this.writtenChars % this.this$0.alphabet.charsPerChunk != 0) {
                        this.val$out.write(this.this$0.paddingChar);
                        ++this.writtenChars;
                     }
                  }
               }

               this.val$out.close();
            }

            public void flush() throws IOException {
               this.val$out.flush();
            }

            public void write(int var1) throws IOException {
               int var2 = this.bitBuffer << 8;
               this.bitBuffer = var2;
               this.bitBuffer = var1 & 255 | var2;

               for(this.bitBufferLength += 8; this.bitBufferLength >= this.this$0.alphabet.bitsPerChar; this.bitBufferLength -= this.this$0.alphabet.bitsPerChar) {
                  var1 = this.bitBuffer;
                  var2 = this.bitBufferLength;
                  int var4 = this.this$0.alphabet.bitsPerChar;
                  int var3 = this.this$0.alphabet.mask;
                  this.val$out.write(this.this$0.alphabet.encode(var1 >> var2 - var4 & var3));
                  ++this.writtenChars;
               }

            }
         };
      }

      public boolean equals(@NullableDecl Object var1) {
         boolean var4 = var1 instanceof StandardBaseEncoding;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            StandardBaseEncoding var5 = (StandardBaseEncoding)var1;
            var2 = var3;
            if (this.alphabet.equals(var5.alphabet)) {
               var2 = var3;
               if (Objects.equal(this.paddingChar, var5.paddingChar)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      public int hashCode() {
         return this.alphabet.hashCode() ^ Objects.hashCode(new Object[]{this.paddingChar});
      }

      public BaseEncoding lowerCase() {
         BaseEncoding var2 = this.lowerCase;
         Object var1 = var2;
         if (var2 == null) {
            Alphabet var3 = this.alphabet.lowerCase();
            if (var3 == this.alphabet) {
               var1 = this;
            } else {
               var1 = this.newInstance(var3, this.paddingChar);
            }

            this.lowerCase = (BaseEncoding)var1;
         }

         return (BaseEncoding)var1;
      }

      int maxDecodedSize(int var1) {
         return (int)(((long)this.alphabet.bitsPerChar * (long)var1 + 7L) / 8L);
      }

      int maxEncodedSize(int var1) {
         return this.alphabet.charsPerChunk * IntMath.divide(var1, this.alphabet.bytesPerChunk, RoundingMode.CEILING);
      }

      BaseEncoding newInstance(Alphabet var1, @NullableDecl Character var2) {
         return new StandardBaseEncoding(var1, var2);
      }

      public BaseEncoding omitPadding() {
         Object var1;
         if (this.paddingChar == null) {
            var1 = this;
         } else {
            var1 = this.newInstance(this.alphabet, (Character)null);
         }

         return (BaseEncoding)var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("BaseEncoding.");
         var1.append(this.alphabet.toString());
         if (8 % this.alphabet.bitsPerChar != 0) {
            if (this.paddingChar == null) {
               var1.append(".omitPadding()");
            } else {
               var1.append(".withPadChar('");
               var1.append(this.paddingChar);
               var1.append("')");
            }
         }

         return var1.toString();
      }

      CharSequence trimTrailingPadding(CharSequence var1) {
         Preconditions.checkNotNull(var1);
         Character var4 = this.paddingChar;
         if (var4 == null) {
            return var1;
         } else {
            char var3 = var4;

            int var2;
            for(var2 = var1.length() - 1; var2 >= 0 && var1.charAt(var2) == var3; --var2) {
            }

            return var1.subSequence(0, var2 + 1);
         }
      }

      public BaseEncoding upperCase() {
         BaseEncoding var2 = this.upperCase;
         Object var1 = var2;
         if (var2 == null) {
            Alphabet var3 = this.alphabet.upperCase();
            if (var3 == this.alphabet) {
               var1 = this;
            } else {
               var1 = this.newInstance(var3, this.paddingChar);
            }

            this.upperCase = (BaseEncoding)var1;
         }

         return (BaseEncoding)var1;
      }

      public BaseEncoding withPadChar(char var1) {
         if (8 % this.alphabet.bitsPerChar != 0) {
            Character var2 = this.paddingChar;
            if (var2 == null || var2 != var1) {
               return this.newInstance(this.alphabet, var1);
            }
         }

         return this;
      }

      public BaseEncoding withSeparator(String var1, int var2) {
         boolean var4 = false;

         for(int var3 = 0; var3 < var1.length(); ++var3) {
            Preconditions.checkArgument(this.alphabet.matches(var1.charAt(var3)) ^ true, "Separator (%s) cannot contain alphabet characters", var1);
         }

         Character var5 = this.paddingChar;
         if (var5 != null) {
            if (var1.indexOf(var5) < 0) {
               var4 = true;
            }

            Preconditions.checkArgument(var4, "Separator (%s) cannot contain padding character", var1);
         }

         return new SeparatedBaseEncoding(this, var1, var2);
      }
   }
}
