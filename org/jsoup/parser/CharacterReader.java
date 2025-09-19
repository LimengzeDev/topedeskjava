package org.jsoup.parser;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Arrays;
import java.util.Locale;
import org.jsoup.UncheckedIOException;
import org.jsoup.helper.Validate;

public final class CharacterReader {
   static final char EOF = '\uffff';
   static final int maxBufferLen = 32768;
   private static final int maxStringCacheLen = 12;
   private static final int readAheadLimit = 24576;
   private int bufLength;
   private int bufMark;
   private int bufPos;
   private int bufSplitPoint;
   private final char[] charBuf;
   private final Reader reader;
   private int readerPos;
   private final String[] stringCache;

   public CharacterReader(Reader var1) {
      this(var1, 32768);
   }

   public CharacterReader(Reader var1, int var2) {
      this.stringCache = new String[512];
      Validate.notNull(var1);
      Validate.isTrue(var1.markSupported());
      this.reader = var1;
      int var3 = var2;
      if (var2 > 32768) {
         var3 = 32768;
      }

      this.charBuf = new char[var3];
      this.bufferUp();
   }

   public CharacterReader(String var1) {
      this(new StringReader(var1), var1.length());
   }

   private void bufferUp() {
      int var1 = this.bufPos;
      if (var1 >= this.bufSplitPoint) {
         IOException var10000;
         label43: {
            boolean var10001;
            int var2;
            try {
               this.reader.skip((long)var1);
               this.reader.mark(32768);
               var2 = this.reader.read(this.charBuf);
               this.reader.reset();
            } catch (IOException var6) {
               var10000 = var6;
               var10001 = false;
               break label43;
            }

            if (var2 == -1) {
               return;
            }

            try {
               this.bufLength = var2;
               this.readerPos += this.bufPos;
               this.bufPos = 0;
               this.bufMark = 0;
            } catch (IOException var5) {
               var10000 = var5;
               var10001 = false;
               break label43;
            }

            var1 = var2;
            if (var2 > 24576) {
               var1 = 24576;
            }

            try {
               this.bufSplitPoint = var1;
               return;
            } catch (IOException var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         IOException var3 = var10000;
         throw new UncheckedIOException(var3);
      }
   }

   private static String cacheString(char[] var0, String[] var1, int var2, int var3) {
      if (var3 > 12) {
         return new String(var0, var2, var3);
      } else if (var3 < 1) {
         return "";
      } else {
         int var5 = 0;
         int var4 = var2;

         int var6;
         for(var6 = 0; var5 < var3; ++var4) {
            var6 = var6 * 31 + var0[var4];
            ++var5;
         }

         var4 = var6 & var1.length - 1;
         String var7 = var1[var4];
         String var8;
         if (var7 == null) {
            var8 = new String(var0, var2, var3);
            var1[var4] = var8;
         } else {
            if (rangeEquals(var0, var2, var3, var7)) {
               return var7;
            }

            var8 = new String(var0, var2, var3);
            var1[var4] = var8;
         }

         return var8;
      }
   }

   private boolean isEmptyNoBufferUp() {
      boolean var1;
      if (this.bufPos >= this.bufLength) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   static boolean rangeEquals(char[] var0, int var1, int var2, String var3) {
      if (var2 == var3.length()) {
         for(int var4 = 0; var2 != 0; ++var4) {
            if (var0[var1] != var3.charAt(var4)) {
               return false;
            }

            ++var1;
            --var2;
         }

         return true;
      } else {
         return false;
      }
   }

   public void advance() {
      ++this.bufPos;
   }

   char consume() {
      this.bufferUp();
      char var1;
      if (this.isEmptyNoBufferUp()) {
         var1 = '\uffff';
      } else {
         var1 = this.charBuf[this.bufPos];
      }

      ++this.bufPos;
      return var1;
   }

   String consumeData() {
      this.bufferUp();
      int var1 = this.bufPos;
      int var3 = this.bufLength;
      char[] var5 = this.charBuf;

      int var2;
      while(true) {
         var2 = this.bufPos;
         if (var2 >= var3) {
            break;
         }

         char var4 = var5[var2];
         if (var4 == '&' || var4 == '<' || var4 == 0) {
            break;
         }

         this.bufPos = var2 + 1;
      }

      String var6;
      if (var2 > var1) {
         var6 = cacheString(this.charBuf, this.stringCache, var1, var2 - var1);
      } else {
         var6 = "";
      }

      return var6;
   }

   String consumeDigitSequence() {
      this.bufferUp();
      int var1 = this.bufPos;

      int var3;
      while(true) {
         var3 = this.bufPos;
         if (var3 >= this.bufLength) {
            break;
         }

         char var2 = this.charBuf[var3];
         if (var2 < '0' || var2 > '9') {
            break;
         }

         this.bufPos = var3 + 1;
      }

      return cacheString(this.charBuf, this.stringCache, var1, var3 - var1);
   }

   String consumeHexSequence() {
      this.bufferUp();
      int var1 = this.bufPos;

      int var2;
      while(true) {
         var2 = this.bufPos;
         if (var2 >= this.bufLength) {
            break;
         }

         char var3 = this.charBuf[var2];
         if ((var3 < '0' || var3 > '9') && (var3 < 'A' || var3 > 'F') && (var3 < 'a' || var3 > 'f')) {
            break;
         }

         this.bufPos = var2 + 1;
      }

      return cacheString(this.charBuf, this.stringCache, var1, var2 - var1);
   }

   String consumeLetterSequence() {
      this.bufferUp();
      int var2 = this.bufPos;

      while(true) {
         int var3 = this.bufPos;
         if (var3 >= this.bufLength) {
            break;
         }

         char var1 = this.charBuf[var3];
         if ((var1 < 'A' || var1 > 'Z') && (var1 < 'a' || var1 > 'z') && !Character.isLetter(var1)) {
            break;
         }

         ++this.bufPos;
      }

      return cacheString(this.charBuf, this.stringCache, var2, this.bufPos - var2);
   }

   String consumeLetterThenDigitSequence() {
      this.bufferUp();
      int var2 = this.bufPos;

      while(true) {
         int var3 = this.bufPos;
         if (var3 >= this.bufLength) {
            break;
         }

         char var1 = this.charBuf[var3];
         if ((var1 < 'A' || var1 > 'Z') && (var1 < 'a' || var1 > 'z') && !Character.isLetter(var1)) {
            break;
         }

         ++this.bufPos;
      }

      while(!this.isEmptyNoBufferUp()) {
         char[] var5 = this.charBuf;
         int var4 = this.bufPos;
         char var6 = var5[var4];
         if (var6 < '0' || var6 > '9') {
            break;
         }

         this.bufPos = var4 + 1;
      }

      return cacheString(this.charBuf, this.stringCache, var2, this.bufPos - var2);
   }

   String consumeTagName() {
      this.bufferUp();
      int var4 = this.bufPos;
      int var1 = this.bufLength;
      char[] var5 = this.charBuf;

      int var3;
      while(true) {
         var3 = this.bufPos;
         if (var3 >= var1) {
            break;
         }

         char var2 = var5[var3];
         if (var2 == '\t' || var2 == '\n' || var2 == '\r' || var2 == '\f' || var2 == ' ' || var2 == '/' || var2 == '>' || var2 == 0) {
            break;
         }

         this.bufPos = var3 + 1;
      }

      String var6;
      if (var3 > var4) {
         var6 = cacheString(this.charBuf, this.stringCache, var4, var3 - var4);
      } else {
         var6 = "";
      }

      return var6;
   }

   public String consumeTo(char var1) {
      int var2 = this.nextIndexOf(var1);
      if (var2 != -1) {
         String var3 = cacheString(this.charBuf, this.stringCache, this.bufPos, var2);
         this.bufPos += var2;
         return var3;
      } else {
         return this.consumeToEnd();
      }
   }

   String consumeTo(String var1) {
      int var2 = this.nextIndexOf(var1);
      if (var2 != -1) {
         var1 = cacheString(this.charBuf, this.stringCache, this.bufPos, var2);
         this.bufPos += var2;
         return var1;
      } else {
         return this.consumeToEnd();
      }
   }

   public String consumeToAny(char... var1) {
      this.bufferUp();
      int var3 = this.bufPos;
      int var5 = this.bufLength;

      int var2;
      label27:
      for(char[] var7 = this.charBuf; this.bufPos < var5; ++this.bufPos) {
         int var4 = var1.length;

         for(var2 = 0; var2 < var4; ++var2) {
            char var6 = var1[var2];
            if (var7[this.bufPos] == var6) {
               break label27;
            }
         }
      }

      var2 = this.bufPos;
      String var8;
      if (var2 > var3) {
         var8 = cacheString(this.charBuf, this.stringCache, var3, var2 - var3);
      } else {
         var8 = "";
      }

      return var8;
   }

   String consumeToAnySorted(char... var1) {
      this.bufferUp();
      int var2 = this.bufPos;
      int var4 = this.bufLength;
      char[] var5 = this.charBuf;

      while(true) {
         int var3 = this.bufPos;
         if (var3 >= var4 || Arrays.binarySearch(var1, var5[var3]) >= 0) {
            var3 = this.bufPos;
            String var6;
            if (var3 > var2) {
               var6 = cacheString(this.charBuf, this.stringCache, var2, var3 - var2);
            } else {
               var6 = "";
            }

            return var6;
         }

         ++this.bufPos;
      }
   }

   String consumeToEnd() {
      this.bufferUp();
      char[] var2 = this.charBuf;
      String[] var3 = this.stringCache;
      int var1 = this.bufPos;
      String var4 = cacheString(var2, var3, var1, this.bufLength - var1);
      this.bufPos = this.bufLength;
      return var4;
   }

   boolean containsIgnoreCase(String var1) {
      String var3 = var1.toLowerCase(Locale.ENGLISH);
      var1 = var1.toUpperCase(Locale.ENGLISH);
      boolean var2;
      if (this.nextIndexOf(var3) <= -1 && this.nextIndexOf(var1) <= -1) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public char current() {
      this.bufferUp();
      char var1;
      if (this.isEmptyNoBufferUp()) {
         var1 = '\uffff';
      } else {
         var1 = this.charBuf[this.bufPos];
      }

      return var1;
   }

   public boolean isEmpty() {
      this.bufferUp();
      boolean var1;
      if (this.bufPos >= this.bufLength) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   void mark() {
      this.bufMark = this.bufPos;
   }

   boolean matchConsume(String var1) {
      this.bufferUp();
      if (this.matches(var1)) {
         this.bufPos += var1.length();
         return true;
      } else {
         return false;
      }
   }

   boolean matchConsumeIgnoreCase(String var1) {
      if (this.matchesIgnoreCase(var1)) {
         this.bufPos += var1.length();
         return true;
      } else {
         return false;
      }
   }

   boolean matches(char var1) {
      boolean var2;
      if (!this.isEmpty() && this.charBuf[this.bufPos] == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   boolean matches(String var1) {
      this.bufferUp();
      int var3 = var1.length();
      if (var3 > this.bufLength - this.bufPos) {
         return false;
      } else {
         for(int var2 = 0; var2 < var3; ++var2) {
            if (var1.charAt(var2) != this.charBuf[this.bufPos + var2]) {
               return false;
            }
         }

         return true;
      }
   }

   boolean matchesAny(char... var1) {
      if (this.isEmpty()) {
         return false;
      } else {
         this.bufferUp();
         char var4 = this.charBuf[this.bufPos];
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            if (var1[var2] == var4) {
               return true;
            }
         }

         return false;
      }
   }

   boolean matchesAnySorted(char[] var1) {
      this.bufferUp();
      boolean var2;
      if (!this.isEmpty() && Arrays.binarySearch(var1, this.charBuf[this.bufPos]) >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   boolean matchesDigit() {
      boolean var2 = this.isEmpty();
      boolean var3 = false;
      if (var2) {
         return false;
      } else {
         char var1 = this.charBuf[this.bufPos];
         var2 = var3;
         if (var1 >= '0') {
            var2 = var3;
            if (var1 <= '9') {
               var2 = true;
            }
         }

         return var2;
      }
   }

   boolean matchesIgnoreCase(String var1) {
      this.bufferUp();
      int var3 = var1.length();
      if (var3 > this.bufLength - this.bufPos) {
         return false;
      } else {
         for(int var2 = 0; var2 < var3; ++var2) {
            if (Character.toUpperCase(var1.charAt(var2)) != Character.toUpperCase(this.charBuf[this.bufPos + var2])) {
               return false;
            }
         }

         return true;
      }
   }

   boolean matchesLetter() {
      boolean var3 = this.isEmpty();
      boolean var2 = false;
      if (var3) {
         return false;
      } else {
         char var1 = this.charBuf[this.bufPos];
         if (var1 >= 'A' && var1 <= 'Z' || var1 >= 'a' && var1 <= 'z' || Character.isLetter(var1)) {
            var2 = true;
         }

         return var2;
      }
   }

   int nextIndexOf(char var1) {
      this.bufferUp();

      for(int var2 = this.bufPos; var2 < this.bufLength; ++var2) {
         if (var1 == this.charBuf[var2]) {
            return var2 - this.bufPos;
         }
      }

      return -1;
   }

   int nextIndexOf(CharSequence var1) {
      this.bufferUp();
      char var6 = var1.charAt(0);
      int var2 = this.bufPos;

      int var3;
      int var5;
      int var7;
      do {
         int var4;
         do {
            do {
               if (var2 >= this.bufLength) {
                  return -1;
               }

               var5 = this.charBuf[var2];
               var4 = 1;
               var3 = var2;
               if (var6 != var5) {
                  do {
                     ++var2;
                     var3 = var2;
                     if (var2 >= this.bufLength) {
                        break;
                     }

                     var3 = var2;
                  } while(var6 != this.charBuf[var2]);
               }

               var2 = var3 + 1;
               var7 = var1.length() + var2 - 1;
               var5 = this.bufLength;
            } while(var3 >= var5);
         } while(var7 > var5);

         for(var5 = var2; var5 < var7 && var1.charAt(var4) == this.charBuf[var5]; ++var4) {
            ++var5;
         }
      } while(var5 != var7);

      return var3 - this.bufPos;
   }

   public int pos() {
      return this.readerPos + this.bufPos;
   }

   boolean rangeEquals(int var1, int var2, String var3) {
      return rangeEquals(this.charBuf, var1, var2, var3);
   }

   void rewindToMark() {
      this.bufPos = this.bufMark;
   }

   public String toString() {
      char[] var2 = this.charBuf;
      int var1 = this.bufPos;
      return new String(var2, var1, this.bufLength - var1);
   }

   void unconsume() {
      --this.bufPos;
   }
}
