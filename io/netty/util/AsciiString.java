package io.netty.util;

import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.regex.Pattern;

public final class AsciiString implements CharSequence, Comparable<CharSequence> {
   public static final HashingStrategy<CharSequence> CASE_INSENSITIVE_HASHER = new HashingStrategy<CharSequence>() {
      public boolean equals(CharSequence var1, CharSequence var2) {
         return AsciiString.contentEqualsIgnoreCase(var1, var2);
      }

      public int hashCode(CharSequence var1) {
         return AsciiString.hashCode(var1);
      }
   };
   public static final HashingStrategy<CharSequence> CASE_SENSITIVE_HASHER = new HashingStrategy<CharSequence>() {
      public boolean equals(CharSequence var1, CharSequence var2) {
         return AsciiString.contentEquals(var1, var2);
      }

      public int hashCode(CharSequence var1) {
         return AsciiString.hashCode(var1);
      }
   };
   public static final AsciiString EMPTY_STRING = cached("");
   public static final int INDEX_NOT_FOUND = -1;
   private static final char MAX_CHAR_VALUE = 'ÿ';
   private int hash;
   private final int length;
   private final int offset;
   private String string;
   private final byte[] value;

   public AsciiString(CharSequence var1) {
      this((CharSequence)var1, 0, var1.length());
   }

   public AsciiString(CharSequence var1, int var2, int var3) {
      if (MathUtil.isOutOfBounds(var2, var3, var1.length())) {
         StringBuilder var5 = new StringBuilder();
         var5.append("expected: 0 <= start(");
         var5.append(var2);
         var5.append(") <= start + length(");
         var5.append(var3);
         var5.append(") <= value.length(");
         var5.append(var1.length());
         var5.append(')');
         throw new IndexOutOfBoundsException(var5.toString());
      } else {
         this.value = new byte[var3];

         for(int var4 = 0; var4 < var3; ++var2) {
            this.value[var4] = c2b(var1.charAt(var2));
            ++var4;
         }

         this.offset = 0;
         this.length = var3;
      }
   }

   public AsciiString(CharSequence var1, Charset var2) {
      this((CharSequence)var1, var2, 0, var1.length());
   }

   public AsciiString(CharSequence var1, Charset var2, int var3, int var4) {
      CharBuffer var6 = CharBuffer.wrap(var1, var3, var3 + var4);
      CharsetEncoder var8 = CharsetUtil.encoder(var2);
      ByteBuffer var5 = ByteBuffer.allocate((int)(var8.maxBytesPerChar() * (float)var4));
      var8.encode(var6, var5, true);
      var3 = var5.arrayOffset();
      byte[] var7 = Arrays.copyOfRange(var5.array(), var3, var5.position() + var3);
      this.value = var7;
      this.offset = 0;
      this.length = var7.length;
   }

   public AsciiString(ByteBuffer var1) {
      this(var1, true);
   }

   public AsciiString(ByteBuffer var1, int var2, int var3, boolean var4) {
      if (!MathUtil.isOutOfBounds(var2, var3, var1.capacity())) {
         if (var1.hasArray()) {
            if (var4) {
               var2 += var1.arrayOffset();
               this.value = Arrays.copyOfRange(var1.array(), var2, var2 + var3);
               this.offset = 0;
            } else {
               this.value = var1.array();
               this.offset = var2;
            }
         } else {
            byte[] var6 = new byte[var3];
            this.value = var6;
            var2 = var1.position();
            var1.get(var6, 0, var3);
            var1.position(var2);
            this.offset = 0;
         }

         this.length = var3;
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("expected: 0 <= start(");
         var5.append(var2);
         var5.append(") <= start + length(");
         var5.append(var3);
         var5.append(") <= value.capacity(");
         var5.append(var1.capacity());
         var5.append(')');
         throw new IndexOutOfBoundsException(var5.toString());
      }
   }

   public AsciiString(ByteBuffer var1, boolean var2) {
      this(var1, var1.position(), var1.remaining(), var2);
   }

   public AsciiString(byte[] var1) {
      this(var1, true);
   }

   public AsciiString(byte[] var1, int var2, int var3, boolean var4) {
      if (var4) {
         this.value = Arrays.copyOfRange(var1, var2, var2 + var3);
         this.offset = 0;
      } else {
         if (MathUtil.isOutOfBounds(var2, var3, var1.length)) {
            StringBuilder var5 = new StringBuilder();
            var5.append("expected: 0 <= start(");
            var5.append(var2);
            var5.append(") <= start + length(");
            var5.append(var3);
            var5.append(") <= value.length(");
            var5.append(var1.length);
            var5.append(')');
            throw new IndexOutOfBoundsException(var5.toString());
         }

         this.value = var1;
         this.offset = var2;
      }

      this.length = var3;
   }

   public AsciiString(byte[] var1, boolean var2) {
      this((byte[])var1, 0, var1.length, var2);
   }

   public AsciiString(char[] var1) {
      this((char[])var1, 0, var1.length);
   }

   public AsciiString(char[] var1, int var2, int var3) {
      if (MathUtil.isOutOfBounds(var2, var3, var1.length)) {
         StringBuilder var5 = new StringBuilder();
         var5.append("expected: 0 <= start(");
         var5.append(var2);
         var5.append(") <= start + length(");
         var5.append(var3);
         var5.append(") <= value.length(");
         var5.append(var1.length);
         var5.append(')');
         throw new IndexOutOfBoundsException(var5.toString());
      } else {
         this.value = new byte[var3];

         for(int var4 = 0; var4 < var3; ++var2) {
            this.value[var4] = c2b(var1[var2]);
            ++var4;
         }

         this.offset = 0;
         this.length = var3;
      }
   }

   public AsciiString(char[] var1, Charset var2) {
      this((char[])var1, var2, 0, var1.length);
   }

   public AsciiString(char[] var1, Charset var2, int var3, int var4) {
      CharBuffer var6 = CharBuffer.wrap(var1, var3, var4);
      CharsetEncoder var5 = CharsetUtil.encoder(var2);
      ByteBuffer var8 = ByteBuffer.allocate((int)(var5.maxBytesPerChar() * (float)var4));
      var5.encode(var6, var8, true);
      var3 = var8.arrayOffset();
      byte[] var7 = Arrays.copyOfRange(var8.array(), var3, var8.position() + var3);
      this.value = var7;
      this.offset = 0;
      this.length = var7.length;
   }

   public static char b2c(byte var0) {
      return (char)(var0 & 255);
   }

   public static byte c2b(char var0) {
      char var1 = var0;
      if (var0 > 255) {
         var1 = '?';
      }

      return (byte)var1;
   }

   private static byte c2b0(char var0) {
      return (byte)var0;
   }

   public static AsciiString cached(String var0) {
      AsciiString var1 = new AsciiString(var0);
      var1.string = var0;
      return var1;
   }

   public static boolean contains(CharSequence var0, CharSequence var1) {
      return contains(var0, var1, AsciiString.DefaultCharEqualityComparator.INSTANCE);
   }

   private static boolean contains(CharSequence var0, CharSequence var1, CharEqualityComparator var2) {
      if (var0 != null && var1 != null && var0.length() >= var1.length()) {
         if (var1.length() == 0) {
            return true;
         }

         int var4 = 0;

         for(int var3 = 0; var4 < var0.length(); ++var4) {
            if (var2.equals(var1.charAt(var3), var0.charAt(var4))) {
               int var5 = var3 + 1;
               var3 = var5;
               if (var5 == var1.length()) {
                  return true;
               }
            } else {
               if (var0.length() - var4 < var1.length()) {
                  return false;
               }

               var3 = 0;
            }
         }
      }

      return false;
   }

   public static boolean containsAllContentEqualsIgnoreCase(Collection<CharSequence> var0, Collection<CharSequence> var1) {
      Iterator var2 = var1.iterator();

      do {
         if (!var2.hasNext()) {
            return true;
         }
      } while(containsContentEqualsIgnoreCase(var0, (CharSequence)var2.next()));

      return false;
   }

   public static boolean containsContentEqualsIgnoreCase(Collection<CharSequence> var0, CharSequence var1) {
      Iterator var2 = var0.iterator();

      do {
         if (!var2.hasNext()) {
            return false;
         }
      } while(!contentEqualsIgnoreCase(var1, (CharSequence)var2.next()));

      return true;
   }

   public static boolean containsIgnoreCase(CharSequence var0, CharSequence var1) {
      return contains(var0, var1, AsciiString.AsciiCaseInsensitiveCharEqualityComparator.INSTANCE);
   }

   public static boolean contentEquals(CharSequence var0, CharSequence var1) {
      Class var4 = AsciiString.class;
      boolean var3 = true;
      if (var0 != null && var1 != null) {
         if (var0.getClass() == var4) {
            return ((AsciiString)var0).contentEquals(var1);
         } else if (var1.getClass() == var4) {
            return ((AsciiString)var1).contentEquals(var0);
         } else if (var0.length() != var1.length()) {
            return false;
         } else {
            for(int var2 = 0; var2 < var0.length(); ++var2) {
               if (var0.charAt(var2) != var1.charAt(var2)) {
                  return false;
               }
            }

            return true;
         }
      } else {
         if (var0 != var1) {
            var3 = false;
         }

         return var3;
      }
   }

   public static boolean contentEqualsIgnoreCase(CharSequence var0, CharSequence var1) {
      Class var5 = AsciiString.class;
      boolean var4 = true;
      if (var0 != null && var1 != null) {
         if (var0.getClass() == var5) {
            return ((AsciiString)var0).contentEqualsIgnoreCase(var1);
         } else if (var1.getClass() == var5) {
            return ((AsciiString)var1).contentEqualsIgnoreCase(var0);
         } else if (var0.length() != var1.length()) {
            return false;
         } else {
            int var3 = 0;

            for(int var2 = 0; var3 < var0.length(); ++var2) {
               if (!equalsIgnoreCase(var0.charAt(var3), var1.charAt(var2))) {
                  return false;
               }

               ++var3;
            }

            return true;
         }
      } else {
         if (var0 != var1) {
            var4 = false;
         }

         return var4;
      }
   }

   private static boolean equalsIgnoreCase(byte var0, byte var1) {
      boolean var2;
      if (var0 != var1 && toLowerCase(var0) != toLowerCase(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private static boolean equalsIgnoreCase(char var0, char var1) {
      boolean var2;
      if (var0 != var1 && toLowerCase(var0) != toLowerCase(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private int forEachByte0(int var1, int var2, ByteProcessor var3) throws Exception {
      int var5 = this.offset;

      for(int var4 = var5 + var1; var4 < var5 + var1 + var2; ++var4) {
         if (!var3.process(this.value[var4])) {
            return var4 - this.offset;
         }
      }

      return -1;
   }

   private int forEachByteDesc0(int var1, int var2, ByteProcessor var3) throws Exception {
      int var4 = this.offset;

      for(var2 = var4 + var1 + var2 - 1; var2 >= var4 + var1; --var2) {
         if (!var3.process(this.value[var2])) {
            return var2 - this.offset;
         }
      }

      return -1;
   }

   public static int hashCode(CharSequence var0) {
      if (var0 == null) {
         return 0;
      } else {
         return var0.getClass() == AsciiString.class ? var0.hashCode() : PlatformDependent.hashCodeAscii(var0);
      }
   }

   public static int indexOf(CharSequence var0, char var1, int var2) {
      if (var0 instanceof String) {
         return ((String)var0).indexOf(var1, var2);
      } else if (var0 instanceof AsciiString) {
         return ((AsciiString)var0).indexOf(var1, var2);
      } else if (var0 == null) {
         return -1;
      } else {
         int var4 = var0.length();
         int var3 = var2;
         if (var2 < 0) {
            var3 = 0;
         }

         while(var3 < var4) {
            if (var0.charAt(var3) == var1) {
               return var3;
            }

            ++var3;
         }

         return -1;
      }
   }

   public static int indexOfIgnoreCase(CharSequence var0, CharSequence var1, int var2) {
      if (var0 != null && var1 != null) {
         int var3 = var2;
         if (var2 < 0) {
            var3 = 0;
         }

         int var4 = var1.length();
         int var5 = var0.length() - var4 + 1;
         if (var3 > var5) {
            return -1;
         }

         var2 = var3;
         if (var4 == 0) {
            return var3;
         }

         while(var2 < var5) {
            if (regionMatches(var0, true, var2, var1, 0, var4)) {
               return var2;
            }

            ++var2;
         }
      }

      return -1;
   }

   public static int indexOfIgnoreCaseAscii(CharSequence var0, CharSequence var1, int var2) {
      if (var0 != null && var1 != null) {
         int var3 = var2;
         if (var2 < 0) {
            var3 = 0;
         }

         int var4 = var1.length();
         int var5 = var0.length() - var4 + 1;
         if (var3 > var5) {
            return -1;
         }

         var2 = var3;
         if (var4 == 0) {
            return var3;
         }

         while(var2 < var5) {
            if (regionMatchesAscii(var0, true, var2, var1, 0, var4)) {
               return var2;
            }

            ++var2;
         }
      }

      return -1;
   }

   private static boolean isLowerCase(byte var0) {
      boolean var1;
      if (var0 >= 97 && var0 <= 122) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isUpperCase(byte var0) {
      boolean var1;
      if (var0 >= 65 && var0 <= 90) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isUpperCase(char var0) {
      boolean var1;
      if (var0 >= 'A' && var0 <= 'Z') {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static AsciiString of(CharSequence var0) {
      AsciiString var1;
      if (var0.getClass() == AsciiString.class) {
         var1 = (AsciiString)var0;
      } else {
         var1 = new AsciiString(var0);
      }

      return var1;
   }

   private int parseInt(int var1, int var2, int var3, boolean var4) {
      int var8 = Integer.MIN_VALUE / var3;
      int var6 = var1;

      int var5;
      for(var5 = 0; var6 < var2; ++var6) {
         int var7 = Character.digit((char)(this.value[var6 + this.offset] & 255), var3);
         if (var7 == -1) {
            throw new NumberFormatException(this.subSequence(var1, var2, false).toString());
         }

         if (var8 > var5) {
            throw new NumberFormatException(this.subSequence(var1, var2, false).toString());
         }

         var7 = var5 * var3 - var7;
         if (var7 > var5) {
            throw new NumberFormatException(this.subSequence(var1, var2, false).toString());
         }

         var5 = var7;
      }

      var3 = var5;
      if (!var4) {
         var3 = -var5;
         if (var3 < 0) {
            throw new NumberFormatException(this.subSequence(var1, var2, false).toString());
         }
      }

      return var3;
   }

   private long parseLong(int var1, int var2, int var3, boolean var4) {
      long var13 = (long)var3;
      long var11 = Long.MIN_VALUE / var13;
      int var5 = var1;

      long var7;
      long var9;
      for(var7 = 0L; var5 < var2; ++var5) {
         int var6 = Character.digit((char)(this.value[var5 + this.offset] & 255), var3);
         if (var6 == -1) {
            throw new NumberFormatException(this.subSequence(var1, var2, false).toString());
         }

         if (var11 > var7) {
            throw new NumberFormatException(this.subSequence(var1, var2, false).toString());
         }

         var9 = var7 * var13 - (long)var6;
         if (var9 > var7) {
            throw new NumberFormatException(this.subSequence(var1, var2, false).toString());
         }

         var7 = var9;
      }

      var9 = var7;
      if (!var4) {
         var9 = -var7;
         if (var9 < 0L) {
            throw new NumberFormatException(this.subSequence(var1, var2, false).toString());
         }
      }

      return var9;
   }

   public static boolean regionMatches(CharSequence var0, boolean var1, int var2, CharSequence var3, int var4, int var5) {
      if (var0 != null && var3 != null) {
         if (var0 instanceof String && var3 instanceof String) {
            return ((String)var0).regionMatches(var1, var2, (String)var3, var4, var5);
         } else if (var0 instanceof AsciiString) {
            return ((AsciiString)var0).regionMatches(var1, var2, var3, var4, var5);
         } else {
            Object var6;
            if (var1) {
               var6 = AsciiString.GeneralCaseInsensitiveCharEqualityComparator.INSTANCE;
            } else {
               var6 = AsciiString.DefaultCharEqualityComparator.INSTANCE;
            }

            return regionMatchesCharSequences(var0, var2, var3, var4, var5, (CharEqualityComparator)var6);
         }
      } else {
         return false;
      }
   }

   public static boolean regionMatchesAscii(CharSequence var0, boolean var1, int var2, CharSequence var3, int var4, int var5) {
      if (var0 != null && var3 != null) {
         if (!var1 && var0 instanceof String && var3 instanceof String) {
            return ((String)var0).regionMatches(false, var2, (String)var3, var4, var5);
         } else if (var0 instanceof AsciiString) {
            return ((AsciiString)var0).regionMatches(var1, var2, var3, var4, var5);
         } else {
            Object var6;
            if (var1) {
               var6 = AsciiString.AsciiCaseInsensitiveCharEqualityComparator.INSTANCE;
            } else {
               var6 = AsciiString.DefaultCharEqualityComparator.INSTANCE;
            }

            return regionMatchesCharSequences(var0, var2, var3, var4, var5, (CharEqualityComparator)var6);
         }
      } else {
         return false;
      }
   }

   private static boolean regionMatchesCharSequences(CharSequence var0, int var1, CharSequence var2, int var3, int var4, CharEqualityComparator var5) {
      if (var1 >= 0 && var4 <= var0.length() - var1 && var3 >= 0 && var4 <= var2.length() - var3) {
         int var6 = var3;

         for(var3 = var1; var3 < var4 + var1; ++var6) {
            if (!var5.equals(var0.charAt(var3), var2.charAt(var6))) {
               return false;
            }

            ++var3;
         }

         return true;
      } else {
         return false;
      }
   }

   private static AsciiString[] toAsciiStringArray(String[] var0) {
      AsciiString[] var2 = new AsciiString[var0.length];

      for(int var1 = 0; var1 < var0.length; ++var1) {
         var2[var1] = new AsciiString(var0[var1]);
      }

      return var2;
   }

   private static byte toLowerCase(byte var0) {
      byte var1 = var0;
      if (isUpperCase(var0)) {
         var1 = (byte)(var0 + 32);
      }

      return var1;
   }

   private static char toLowerCase(char var0) {
      char var1 = var0;
      if (isUpperCase(var0)) {
         var1 = (char)(var0 + 32);
      }

      return var1;
   }

   private static byte toUpperCase(byte var0) {
      byte var1 = var0;
      if (isLowerCase(var0)) {
         var1 = (byte)(var0 - 32);
      }

      return var1;
   }

   public static CharSequence trim(CharSequence var0) {
      if (var0.getClass() == AsciiString.class) {
         return ((AsciiString)var0).trim();
      } else if (var0 instanceof String) {
         return ((String)var0).trim();
      } else {
         int var1 = 0;

         int var3;
         for(var3 = var0.length() - 1; var1 <= var3 && var0.charAt(var1) <= ' '; ++var1) {
         }

         int var2;
         for(var2 = var3; var2 >= var1 && var0.charAt(var2) <= ' '; --var2) {
         }

         return var1 == 0 && var2 == var3 ? var0 : var0.subSequence(var1, var2);
      }
   }

   public byte[] array() {
      return this.value;
   }

   public void arrayChanged() {
      this.string = null;
      this.hash = 0;
   }

   public int arrayOffset() {
      return this.offset;
   }

   public byte byteAt(int var1) {
      if (var1 >= 0 && var1 < this.length) {
         return PlatformDependent.hasUnsafe() ? PlatformDependent.getByte(this.value, var1 + this.offset) : this.value[var1 + this.offset];
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("index: ");
         var2.append(var1);
         var2.append(" must be in the range [0,");
         var2.append(this.length);
         var2.append(")");
         throw new IndexOutOfBoundsException(var2.toString());
      }
   }

   public char charAt(int var1) {
      return b2c(this.byteAt(var1));
   }

   public int compareTo(CharSequence var1) {
      int var3 = 0;
      if (this == var1) {
         return 0;
      } else {
         int var4 = this.length();
         int var5 = var1.length();
         int var6 = Math.min(var4, var5);

         for(int var2 = this.arrayOffset(); var3 < var6; ++var2) {
            int var7 = b2c(this.value[var2]) - var1.charAt(var3);
            if (var7 != 0) {
               return var7;
            }

            ++var3;
         }

         return var4 - var5;
      }
   }

   public AsciiString concat(CharSequence var1) {
      int var3 = this.length();
      int var2 = var1.length();
      if (var2 == 0) {
         return this;
      } else {
         byte[] var5;
         if (var1.getClass() == AsciiString.class) {
            AsciiString var6 = (AsciiString)var1;
            if (this.isEmpty()) {
               return var6;
            } else {
               var5 = new byte[var3 + var2];
               System.arraycopy(this.value, this.arrayOffset(), var5, 0, var3);
               System.arraycopy(var6.value, var6.arrayOffset(), var5, var3, var2);
               return new AsciiString(var5, false);
            }
         } else if (this.isEmpty()) {
            return new AsciiString(var1);
         } else {
            int var4 = var2 + var3;
            var5 = new byte[var4];
            System.arraycopy(this.value, this.arrayOffset(), var5, 0, var3);

            for(var2 = 0; var3 < var4; ++var2) {
               var5[var3] = c2b(var1.charAt(var2));
               ++var3;
            }

            return new AsciiString(var5, false);
         }
      }
   }

   public boolean contains(CharSequence var1) {
      boolean var2;
      if (this.indexOf(var1) >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean contentEquals(CharSequence var1) {
      if (var1 != null && var1.length() == this.length()) {
         if (var1.getClass() == AsciiString.class) {
            return this.equals(var1);
         } else {
            int var3 = this.arrayOffset();

            for(int var2 = 0; var2 < var1.length(); ++var2) {
               if (b2c(this.value[var3]) != var1.charAt(var2)) {
                  return false;
               }

               ++var3;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public boolean contentEqualsIgnoreCase(CharSequence var1) {
      if (var1 != null && var1.length() == this.length()) {
         int var2;
         int var3;
         if (var1.getClass() == AsciiString.class) {
            AsciiString var4 = (AsciiString)var1;
            var3 = this.arrayOffset();

            for(var2 = var4.arrayOffset(); var3 < this.length(); ++var2) {
               if (!equalsIgnoreCase(this.value[var3], var4.value[var2])) {
                  return false;
               }

               ++var3;
            }

            return true;
         } else {
            var3 = this.arrayOffset();

            for(var2 = 0; var3 < this.length(); ++var2) {
               if (!equalsIgnoreCase(b2c(this.value[var3]), var1.charAt(var2))) {
                  return false;
               }

               ++var3;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public void copy(int var1, byte[] var2, int var3, int var4) {
      if (!MathUtil.isOutOfBounds(var1, var4, this.length())) {
         System.arraycopy(this.value, var1 + this.offset, ObjectUtil.checkNotNull(var2, "dst"), var3, var4);
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("expected: 0 <= srcIdx(");
         var5.append(var1);
         var5.append(") <= srcIdx + length(");
         var5.append(var4);
         var5.append(") <= srcLen(");
         var5.append(this.length());
         var5.append(')');
         throw new IndexOutOfBoundsException(var5.toString());
      }
   }

   public void copy(int var1, char[] var2, int var3, int var4) {
      Objects.requireNonNull(var2, "dst");
      if (MathUtil.isOutOfBounds(var1, var4, this.length())) {
         StringBuilder var6 = new StringBuilder();
         var6.append("expected: 0 <= srcIdx(");
         var6.append(var1);
         var6.append(") <= srcIdx + length(");
         var6.append(var4);
         var6.append(") <= srcLen(");
         var6.append(this.length());
         var6.append(')');
         throw new IndexOutOfBoundsException(var6.toString());
      } else {
         int var5 = var1 + this.arrayOffset();

         for(var1 = var3; var1 < var4 + var3; ++var5) {
            var2[var1] = b2c(this.value[var5]);
            ++var1;
         }

      }
   }

   public boolean endsWith(CharSequence var1) {
      int var2 = var1.length();
      return this.regionMatches(this.length() - var2, var1, 0, var2);
   }

   public boolean equals(Object var1) {
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 != null) {
         if (var1.getClass() != AsciiString.class) {
            var2 = var3;
         } else {
            if (this == var1) {
               return true;
            }

            AsciiString var4 = (AsciiString)var1;
            var2 = var3;
            if (this.length() == var4.length()) {
               var2 = var3;
               if (this.hashCode() == var4.hashCode()) {
                  var2 = var3;
                  if (PlatformDependent.equals(this.array(), this.arrayOffset(), var4.array(), var4.arrayOffset(), this.length())) {
                     var2 = true;
                  }
               }
            }
         }
      }

      return var2;
   }

   public int forEachByte(int var1, int var2, ByteProcessor var3) throws Exception {
      if (!MathUtil.isOutOfBounds(var1, var2, this.length())) {
         return this.forEachByte0(var1, var2, var3);
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("expected: 0 <= index(");
         var4.append(var1);
         var4.append(") <= start + length(");
         var4.append(var2);
         var4.append(") <= length(");
         var4.append(this.length());
         var4.append(')');
         throw new IndexOutOfBoundsException(var4.toString());
      }
   }

   public int forEachByte(ByteProcessor var1) throws Exception {
      return this.forEachByte0(0, this.length(), var1);
   }

   public int forEachByteDesc(int var1, int var2, ByteProcessor var3) throws Exception {
      if (!MathUtil.isOutOfBounds(var1, var2, this.length())) {
         return this.forEachByteDesc0(var1, var2, var3);
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("expected: 0 <= index(");
         var4.append(var1);
         var4.append(") <= start + length(");
         var4.append(var2);
         var4.append(") <= length(");
         var4.append(this.length());
         var4.append(')');
         throw new IndexOutOfBoundsException(var4.toString());
      }
   }

   public int forEachByteDesc(ByteProcessor var1) throws Exception {
      return this.forEachByteDesc0(0, this.length(), var1);
   }

   public int hashCode() {
      int var2 = this.hash;
      int var1 = var2;
      if (var2 == 0) {
         var1 = PlatformDependent.hashCodeAscii(this.value, this.offset, this.length);
         this.hash = var1;
      }

      return var1;
   }

   public int indexOf(char var1, int var2) {
      if (var1 > 255) {
         return -1;
      } else {
         int var3 = var2;
         if (var2 < 0) {
            var3 = 0;
         }

         byte var4 = c2b0(var1);
         int var6 = this.offset;
         int var5 = this.length;

         for(var2 = var3 + var6; var2 < var6 + var3 + var5; ++var2) {
            if (this.value[var2] == var4) {
               return var2 - this.offset;
            }
         }

         return -1;
      }
   }

   public int indexOf(CharSequence var1) {
      return this.indexOf(var1, 0);
   }

   public int indexOf(CharSequence var1, int var2) {
      int var7 = var1.length();
      int var4 = var2;
      if (var2 < 0) {
         var4 = 0;
      }

      if (var7 <= 0) {
         var2 = this.length;
         if (var4 >= var2) {
            var4 = var2;
         }

         return var4;
      } else if (var7 > this.length - var4) {
         return -1;
      } else {
         char var3 = var1.charAt(0);
         if (var3 > 255) {
            return -1;
         } else {
            byte var10 = c2b0(var3);
            int var9 = this.offset;
            int var8 = this.length;

            for(var2 = var4 + var9; var2 <= var9 + var4 + var8 - var7; ++var2) {
               if (this.value[var2] == var10) {
                  int var5 = var2;
                  int var6 = 0;

                  byte[] var11;
                  do {
                     ++var6;
                     if (var6 >= var7) {
                        break;
                     }

                     var11 = this.value;
                     ++var5;
                  } while(b2c(var11[var5]) == var1.charAt(var6));

                  if (var6 == var7) {
                     return var2 - this.offset;
                  }
               }
            }

            return -1;
         }
      }
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.length == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isEntireArrayUsed() {
      boolean var1;
      if (this.offset == 0 && this.length == this.value.length) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public int lastIndexOf(CharSequence var1) {
      return this.lastIndexOf(var1, this.length());
   }

   public int lastIndexOf(CharSequence var1, int var2) {
      int var7 = var1.length();
      int var4 = var2;
      if (var2 < 0) {
         var4 = 0;
      }

      if (var7 <= 0) {
         var2 = this.length;
         if (var4 < var2) {
            var2 = var4;
         }

         return var2;
      } else if (var7 > this.length - var4) {
         return -1;
      } else {
         char var3 = var1.charAt(0);
         if (var3 > 255) {
            return -1;
         } else {
            byte var8 = c2b0(var3);
            int var9 = this.offset;

            for(var2 = var9 + var4 + this.length - var7; var2 >= var9 + var4; --var2) {
               if (this.value[var2] == var8) {
                  int var5 = var2;
                  int var6 = 0;

                  byte[] var10;
                  do {
                     ++var6;
                     if (var6 >= var7) {
                        break;
                     }

                     var10 = this.value;
                     ++var5;
                  } while(b2c(var10[var5]) == var1.charAt(var6));

                  if (var6 == var7) {
                     return var2 - this.offset;
                  }
               }
            }

            return -1;
         }
      }
   }

   public int length() {
      return this.length;
   }

   public boolean matches(String var1) {
      return Pattern.matches(var1, this);
   }

   public boolean parseBoolean() {
      int var1 = this.length;
      boolean var2 = true;
      if (var1 < 1 || this.value[this.offset] == 0) {
         var2 = false;
      }

      return var2;
   }

   public char parseChar() {
      return this.parseChar(0);
   }

   public char parseChar(int var1) {
      if (var1 + 1 < this.length()) {
         var1 += this.offset;
         char var2 = b2c(this.value[var1]);
         return (char)(b2c(this.value[var1 + 1]) | var2 << 8);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("2 bytes required to convert to character. index ");
         var3.append(var1);
         var3.append(" would go out of bounds.");
         throw new IndexOutOfBoundsException(var3.toString());
      }
   }

   public double parseDouble() {
      return this.parseDouble(0, this.length());
   }

   public double parseDouble(int var1, int var2) {
      return Double.parseDouble(this.toString(var1, var2));
   }

   public float parseFloat() {
      return this.parseFloat(0, this.length());
   }

   public float parseFloat(int var1, int var2) {
      return Float.parseFloat(this.toString(var1, var2));
   }

   public int parseInt() {
      return this.parseInt(0, this.length(), 10);
   }

   public int parseInt(int var1) {
      return this.parseInt(0, this.length(), var1);
   }

   public int parseInt(int var1, int var2) {
      return this.parseInt(var1, var2, 10);
   }

   public int parseInt(int var1, int var2, int var3) {
      if (var3 >= 2 && var3 <= 36) {
         if (var1 != var2) {
            boolean var5;
            if (this.byteAt(var1) == 45) {
               var5 = true;
            } else {
               var5 = false;
            }

            int var4 = var1;
            if (var5) {
               var4 = var1 + 1;
               if (var4 == var2) {
                  throw new NumberFormatException(this.subSequence(var1, var2, false).toString());
               }
            }

            return this.parseInt(var4, var2, var3, var5);
         } else {
            throw new NumberFormatException();
         }
      } else {
         throw new NumberFormatException();
      }
   }

   public long parseLong() {
      return this.parseLong(0, this.length(), 10);
   }

   public long parseLong(int var1) {
      return this.parseLong(0, this.length(), var1);
   }

   public long parseLong(int var1, int var2) {
      return this.parseLong(var1, var2, 10);
   }

   public long parseLong(int var1, int var2, int var3) {
      if (var3 >= 2 && var3 <= 36) {
         if (var1 != var2) {
            boolean var5;
            if (this.byteAt(var1) == 45) {
               var5 = true;
            } else {
               var5 = false;
            }

            int var4 = var1;
            if (var5) {
               var4 = var1 + 1;
               if (var4 == var2) {
                  throw new NumberFormatException(this.subSequence(var1, var2, false).toString());
               }
            }

            return this.parseLong(var4, var2, var3, var5);
         } else {
            throw new NumberFormatException();
         }
      } else {
         throw new NumberFormatException();
      }
   }

   public short parseShort() {
      return this.parseShort(0, this.length(), 10);
   }

   public short parseShort(int var1) {
      return this.parseShort(0, this.length(), var1);
   }

   public short parseShort(int var1, int var2) {
      return this.parseShort(var1, var2, 10);
   }

   public short parseShort(int var1, int var2, int var3) {
      var3 = this.parseInt(var1, var2, var3);
      short var4 = (short)var3;
      if (var4 == var3) {
         return var4;
      } else {
         throw new NumberFormatException(this.subSequence(var1, var2, false).toString());
      }
   }

   public boolean regionMatches(int var1, CharSequence var2, int var3, int var4) {
      Objects.requireNonNull(var2, "string");
      if (var3 >= 0 && var2.length() - var3 >= var4) {
         int var5 = this.length();
         if (var1 >= 0 && var5 - var1 >= var4) {
            if (var4 <= 0) {
               return true;
            }

            var5 = var1 + this.arrayOffset();

            for(var1 = var3; var1 < var4 + var3; ++var5) {
               if (b2c(this.value[var5]) != var2.charAt(var1)) {
                  return false;
               }

               ++var1;
            }

            return true;
         }
      }

      return false;
   }

   public boolean regionMatches(boolean var1, int var2, CharSequence var3, int var4, int var5) {
      if (!var1) {
         return this.regionMatches(var2, var3, var4, var5);
      } else {
         Objects.requireNonNull(var3, "string");
         int var6 = this.length();
         if (var2 >= 0 && var5 <= var6 - var2 && var4 >= 0 && var5 <= var3.length() - var4) {
            var6 = var2 + this.arrayOffset();

            for(var2 = var6; var2 < var5 + var6; ++var2) {
               if (!equalsIgnoreCase(b2c(this.value[var2]), var3.charAt(var4))) {
                  return false;
               }

               ++var4;
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public AsciiString replace(char var1, char var2) {
      if (var1 > 255) {
         return this;
      } else {
         byte var6 = c2b0(var1);
         byte var4 = c2b(var2);
         int var5 = this.offset;

         for(int var7 = this.length + var5; var5 < var7; ++var5) {
            if (this.value[var5] == var6) {
               byte[] var10 = new byte[this.length()];
               byte[] var9 = this.value;
               int var8 = this.offset;
               System.arraycopy(var9, var8, var10, 0, var5 - var8);
               var10[var5 - this.offset] = var4;

               while(true) {
                  ++var5;
                  if (var5 >= var7) {
                     return new AsciiString(var10, false);
                  }

                  byte var3 = this.value[var5];
                  var8 = this.offset;
                  if (var3 == var6) {
                     var3 = var4;
                  }

                  var10[var5 - var8] = var3;
               }
            }
         }

         return this;
      }
   }

   public AsciiString[] split(char var1) {
      ArrayList var6 = InternalThreadLocalMap.get().arrayList();
      int var5 = this.length();
      int var3 = 0;

      int var2;
      int var4;
      for(var2 = 0; var3 < var5; var2 = var4) {
         var4 = var2;
         if (this.charAt(var3) == var1) {
            if (var2 == var3) {
               var6.add(EMPTY_STRING);
            } else {
               var6.add(new AsciiString(this.value, this.arrayOffset() + var2, var3 - var2, false));
            }

            var4 = var3 + 1;
         }

         ++var3;
      }

      if (var2 == 0) {
         var6.add(this);
      } else if (var2 != var5) {
         var6.add(new AsciiString(this.value, this.arrayOffset() + var2, var5 - var2, false));
      } else {
         for(var1 = var6.size() - 1; var1 >= 0 && ((AsciiString)var6.get(var1)).isEmpty(); --var1) {
            var6.remove(var1);
         }
      }

      return (AsciiString[])var6.toArray(new AsciiString[var6.size()]);
   }

   public AsciiString[] split(String var1, int var2) {
      return toAsciiStringArray(Pattern.compile(var1).split(this, var2));
   }

   public boolean startsWith(CharSequence var1) {
      return this.startsWith(var1, 0);
   }

   public boolean startsWith(CharSequence var1, int var2) {
      return this.regionMatches(var2, var1, 0, var1.length());
   }

   public AsciiString subSequence(int var1) {
      return this.subSequence(var1, this.length());
   }

   public AsciiString subSequence(int var1, int var2) {
      return this.subSequence(var1, var2, true);
   }

   public AsciiString subSequence(int var1, int var2, boolean var3) {
      int var4 = var2 - var1;
      if (!MathUtil.isOutOfBounds(var1, var4, this.length())) {
         if (var1 == 0 && var2 == this.length()) {
            return this;
         } else {
            return var2 == var1 ? EMPTY_STRING : new AsciiString(this.value, var1 + this.offset, var4, var3);
         }
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("expected: 0 <= start(");
         var5.append(var1);
         var5.append(") <= end (");
         var5.append(var2);
         var5.append(") <= length(");
         var5.append(this.length());
         var5.append(')');
         throw new IndexOutOfBoundsException(var5.toString());
      }
   }

   public byte[] toByteArray() {
      return this.toByteArray(0, this.length());
   }

   public byte[] toByteArray(int var1, int var2) {
      byte[] var4 = this.value;
      int var3 = this.offset;
      return Arrays.copyOfRange(var4, var1 + var3, var2 + var3);
   }

   public char[] toCharArray() {
      return this.toCharArray(0, this.length());
   }

   public char[] toCharArray(int var1, int var2) {
      int var3 = var2 - var1;
      if (var3 == 0) {
         return EmptyArrays.EMPTY_CHARS;
      } else if (MathUtil.isOutOfBounds(var1, var3, this.length())) {
         StringBuilder var5 = new StringBuilder();
         var5.append("expected: 0 <= start(");
         var5.append(var1);
         var5.append(") <= srcIdx + length(");
         var5.append(var3);
         var5.append(") <= srcLen(");
         var5.append(this.length());
         var5.append(')');
         throw new IndexOutOfBoundsException(var5.toString());
      } else {
         char[] var4 = new char[var3];
         var2 = 0;

         for(var1 += this.arrayOffset(); var2 < var3; ++var1) {
            var4[var2] = b2c(this.value[var1]);
            ++var2;
         }

         return var4;
      }
   }

   public AsciiString toLowerCase() {
      int var2 = this.length();
      int var3 = this.arrayOffset();
      int var1 = this.arrayOffset();

      boolean var6;
      while(true) {
         if (var1 >= var2 + var3) {
            var6 = true;
            break;
         }

         byte var4 = this.value[var1];
         if (var4 >= 65 && var4 <= 90) {
            var6 = false;
            break;
         }

         ++var1;
      }

      if (var6) {
         return this;
      } else {
         var3 = this.length();
         byte[] var5 = new byte[var3];
         var2 = this.arrayOffset();

         for(var1 = 0; var1 < var3; ++var2) {
            var5[var1] = toLowerCase(this.value[var2]);
            ++var1;
         }

         return new AsciiString(var5, false);
      }
   }

   public String toString() {
      String var2 = this.string;
      String var1 = var2;
      if (var2 == null) {
         var1 = this.toString(0);
         this.string = var1;
      }

      return var1;
   }

   public String toString(int var1) {
      return this.toString(var1, this.length());
   }

   public String toString(int var1, int var2) {
      var2 -= var1;
      if (var2 == 0) {
         return "";
      } else if (!MathUtil.isOutOfBounds(var1, var2, this.length())) {
         return new String(this.value, 0, var1 + this.offset, var2);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("expected: 0 <= start(");
         var3.append(var1);
         var3.append(") <= srcIdx + length(");
         var3.append(var2);
         var3.append(") <= srcLen(");
         var3.append(this.length());
         var3.append(')');
         throw new IndexOutOfBoundsException(var3.toString());
      }
   }

   public AsciiString toUpperCase() {
      int var3 = this.length();
      int var2 = this.arrayOffset();
      int var1 = this.arrayOffset();

      boolean var6;
      while(true) {
         if (var1 >= var3 + var2) {
            var6 = true;
            break;
         }

         byte var4 = this.value[var1];
         if (var4 >= 97 && var4 <= 122) {
            var6 = false;
            break;
         }

         ++var1;
      }

      if (var6) {
         return this;
      } else {
         var3 = this.length();
         byte[] var5 = new byte[var3];
         var2 = this.arrayOffset();

         for(var1 = 0; var1 < var3; ++var2) {
            var5[var1] = toUpperCase(this.value[var2]);
            ++var1;
         }

         return new AsciiString(var5, false);
      }
   }

   public AsciiString trim() {
      int var1 = this.arrayOffset();

      int var3;
      for(var3 = this.arrayOffset() + this.length() - 1; var1 <= var3 && this.value[var1] <= 32; ++var1) {
      }

      int var2;
      for(var2 = var3; var2 >= var1 && this.value[var2] <= 32; --var2) {
      }

      return var1 == 0 && var2 == var3 ? this : new AsciiString(this.value, var1, var2 - var1 + 1, false);
   }

   private static final class AsciiCaseInsensitiveCharEqualityComparator implements CharEqualityComparator {
      static final AsciiCaseInsensitiveCharEqualityComparator INSTANCE = new AsciiCaseInsensitiveCharEqualityComparator();

      public boolean equals(char var1, char var2) {
         return AsciiString.equalsIgnoreCase(var1, var2);
      }
   }

   private interface CharEqualityComparator {
      boolean equals(char var1, char var2);
   }

   private static final class DefaultCharEqualityComparator implements CharEqualityComparator {
      static final DefaultCharEqualityComparator INSTANCE = new DefaultCharEqualityComparator();

      public boolean equals(char var1, char var2) {
         boolean var3;
         if (var1 == var2) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }
   }

   private static final class GeneralCaseInsensitiveCharEqualityComparator implements CharEqualityComparator {
      static final GeneralCaseInsensitiveCharEqualityComparator INSTANCE = new GeneralCaseInsensitiveCharEqualityComparator();

      public boolean equals(char var1, char var2) {
         boolean var3;
         if (Character.toUpperCase(var1) != Character.toUpperCase(var2) && Character.toLowerCase(var1) != Character.toLowerCase(var2)) {
            var3 = false;
         } else {
            var3 = true;
         }

         return var3;
      }
   }
}
