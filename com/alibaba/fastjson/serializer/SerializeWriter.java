package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.JSONLexer;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.charset.Charset;

public final class SerializeWriter extends Writer {
   public static final char[] DIGITS;
   static final char[] DigitOnes = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
   static final char[] DigitTens = new char[]{'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};
   static final char[] ascii_chars = new char[]{'0', '0', '0', '1', '0', '2', '0', '3', '0', '4', '0', '5', '0', '6', '0', '7', '0', '8', '0', '9', '0', 'A', '0', 'B', '0', 'C', '0', 'D', '0', 'E', '0', 'F', '1', '0', '1', '1', '1', '2', '1', '3', '1', '4', '1', '5', '1', '6', '1', '7', '1', '8', '1', '9', '1', 'A', '1', 'B', '1', 'C', '1', 'D', '1', 'E', '1', 'F', '2', '0', '2', '1', '2', '2', '2', '3', '2', '4', '2', '5', '2', '6', '2', '7', '2', '8', '2', '9', '2', 'A', '2', 'B', '2', 'C', '2', 'D', '2', 'E', '2', 'F'};
   private static final ThreadLocal<char[]> bufLocal = new ThreadLocal();
   static final char[] digits = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
   static final char[] replaceChars;
   static final int[] sizeTable = new int[]{9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE};
   static final byte[] specicalFlags_doubleQuotes;
   static final byte[] specicalFlags_singleQuotes;
   protected char[] buf;
   protected int count;
   protected int features;
   protected final Writer writer;

   static {
      byte[] var1 = new byte[161];
      specicalFlags_doubleQuotes = var1;
      byte[] var2 = new byte[161];
      specicalFlags_singleQuotes = var2;
      replaceChars = new char[93];
      var1[0] = 4;
      var1[1] = 4;
      var1[2] = 4;
      var1[3] = 4;
      var1[4] = 4;
      var1[5] = 4;
      var1[6] = 4;
      var1[7] = 4;
      var1[8] = 1;
      var1[9] = 1;
      var1[10] = 1;
      var1[11] = 4;
      var1[12] = 1;
      var1[13] = 1;
      var1[34] = 1;
      var1[92] = 1;
      var2[0] = 4;
      var2[1] = 4;
      var2[2] = 4;
      var2[3] = 4;
      var2[4] = 4;
      var2[5] = 4;
      var2[6] = 4;
      var2[7] = 4;
      var2[8] = 1;
      var2[9] = 1;
      var2[10] = 1;
      var2[11] = 4;
      var2[12] = 1;
      var2[13] = 1;
      var2[92] = 1;
      var2[39] = 1;

      int var0;
      for(var0 = 14; var0 <= 31; ++var0) {
         specicalFlags_doubleQuotes[var0] = 4;
         specicalFlags_singleQuotes[var0] = 4;
      }

      for(var0 = 127; var0 < 160; ++var0) {
         specicalFlags_doubleQuotes[var0] = 4;
         specicalFlags_singleQuotes[var0] = 4;
      }

      char[] var3 = replaceChars;
      var3[0] = '0';
      var3[1] = '1';
      var3[2] = '2';
      var3[3] = '3';
      var3[4] = '4';
      var3[5] = '5';
      var3[6] = '6';
      var3[7] = '7';
      var3[8] = 'b';
      var3[9] = 't';
      var3[10] = 'n';
      var3[11] = 'v';
      var3[12] = 'f';
      var3[13] = 'r';
      var3[34] = '"';
      var3[39] = '\'';
      var3[47] = '/';
      var3[92] = '\\';
      DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
   }

   public SerializeWriter() {
      Writer var1 = (Writer)null;
      this((Writer)null);
   }

   public SerializeWriter(int var1) {
      this((Writer)null, var1);
   }

   public SerializeWriter(Writer var1) {
      this.writer = var1;
      this.features = JSON.DEFAULT_GENERATE_FEATURE;
      ThreadLocal var2 = bufLocal;
      this.buf = (char[])var2.get();
      if (var2 != null) {
         var2.set((Object)null);
      }

      if (this.buf == null) {
         this.buf = new char[1024];
      }

   }

   public SerializeWriter(Writer var1, int var2) {
      this.writer = var1;
      if (var2 > 0) {
         this.buf = new char[var2];
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Negative initial size: ");
         var3.append(var2);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public SerializeWriter(Writer var1, int var2, SerializerFeature[] var3) {
      this.writer = var1;
      ThreadLocal var8 = bufLocal;
      char[] var7 = (char[])var8.get();
      this.buf = var7;
      if (var7 != null) {
         var8.set((Object)null);
      }

      if (this.buf == null) {
         this.buf = new char[1024];
      }

      int var6 = var3.length;
      byte var5 = 0;
      int var4 = var2;

      for(var2 = var5; var2 < var6; ++var2) {
         var4 |= var3[var2].mask;
      }

      this.features = var4;
   }

   public SerializeWriter(SerializerFeature... var1) {
      this((Writer)null, 0, var1);
   }

   protected static void getChars(long var0, int var2, char[] var3) {
      byte var4;
      if (var0 < 0L) {
         var4 = 45;
         var0 = -var0;
      } else {
         var4 = 0;
      }

      int var5;
      while(var0 > 2147483647L) {
         long var8 = var0 / 100L;
         var5 = (int)(var0 - ((var8 << 6) + (var8 << 5) + (var8 << 2)));
         --var2;
         var3[var2] = DigitOnes[var5];
         --var2;
         var3[var2] = DigitTens[var5];
         var0 = var8;
      }

      var5 = (int)var0;

      while(true) {
         int var6 = var5;
         int var7 = var2;
         if (var5 < 65536) {
            while(true) {
               var2 = '쳍' * var6 >>> 19;
               --var7;
               var3[var7] = digits[var6 - ((var2 << 3) + (var2 << 1))];
               if (var2 == 0) {
                  if (var4 != 0) {
                     var3[var7 - 1] = (char)var4;
                  }

                  return;
               }

               var6 = var2;
            }
         }

         var6 = var5 / 100;
         var5 -= (var6 << 6) + (var6 << 5) + (var6 << 2);
         --var2;
         var3[var2] = DigitOnes[var5];
         --var2;
         var3[var2] = DigitTens[var5];
         var5 = var6;
      }
   }

   private void writeKeyWithDoubleQuoteIfHasSpecial(String var1) {
      int var5 = var1.length();
      int var2 = this.count;
      boolean var3 = true;
      int var9 = var2 + var5 + 1;
      var2 = this.buf.length;
      int var4 = 0;
      int var15;
      if (var9 > var2) {
         if (this.writer != null) {
            if (var5 == 0) {
               this.write(34);
               this.write(34);
               this.write(58);
               return;
            }

            var2 = 0;

            boolean var16;
            byte[] var19;
            while(true) {
               if (var2 >= var5) {
                  var16 = false;
                  break;
               }

               char var18 = var1.charAt(var2);
               var19 = specicalFlags_doubleQuotes;
               if (var18 < var19.length && var19[var18] != 0) {
                  var16 = var3;
                  break;
               }

               ++var2;
            }

            var15 = var4;
            if (var16) {
               this.write(34);
               var15 = var4;
            }

            for(; var15 < var5; ++var15) {
               char var17 = var1.charAt(var15);
               var19 = specicalFlags_doubleQuotes;
               if (var17 < var19.length && var19[var17] != 0) {
                  this.write(92);
                  this.write(replaceChars[var17]);
               } else {
                  this.write(var17);
               }
            }

            if (var16) {
               this.write(34);
            }

            this.write(58);
            return;
         }

         this.expandCapacity(var9);
      }

      char[] var14;
      if (var5 == 0) {
         var2 = this.count;
         if (var2 + 3 > this.buf.length) {
            this.expandCapacity(var2 + 3);
         }

         var14 = this.buf;
         var15 = this.count;
         var2 = var15 + 1;
         this.count = var2;
         var14[var15] = '"';
         var15 = var2 + 1;
         this.count = var15;
         var14[var2] = '"';
         this.count = var15 + 1;
         var14[var15] = ':';
      } else {
         int var10 = this.count;
         int var6 = var10 + var5;
         var1.getChars(0, var5, this.buf, var10);
         this.count = var9;
         var2 = var10;

         for(boolean var7 = false; var2 < var6; var6 = var15) {
            char[] var12 = this.buf;
            char var11 = var12[var2];
            byte[] var13 = specicalFlags_doubleQuotes;
            boolean var8 = var7;
            var4 = var9;
            var15 = var6;
            var5 = var2;
            if (var11 < var13.length) {
               var8 = var7;
               var4 = var9;
               var15 = var6;
               var5 = var2;
               if (var13[var11] != 0) {
                  if (!var7) {
                     var4 = var9 + 3;
                     if (var4 > var12.length) {
                        this.expandCapacity(var4);
                     }

                     this.count = var4;
                     var14 = this.buf;
                     var15 = var2 + 1;
                     System.arraycopy(var14, var15, var14, var2 + 3, var6 - var2 - 1);
                     var14 = this.buf;
                     System.arraycopy(var14, 0, var14, 1, var2);
                     var14 = this.buf;
                     var14[var10] = '"';
                     var14[var15] = '\\';
                     var5 = var15 + 1;
                     var14[var5] = replaceChars[var11];
                     var15 = var6 + 2;
                     var14[this.count - 2] = '"';
                     var8 = true;
                  } else {
                     var4 = var9 + 1;
                     if (var4 > var12.length) {
                        this.expandCapacity(var4);
                     }

                     this.count = var4;
                     var14 = this.buf;
                     var5 = var2 + 1;
                     System.arraycopy(var14, var5, var14, var2 + 2, var6 - var2);
                     var14 = this.buf;
                     var14[var2] = '\\';
                     var14[var5] = replaceChars[var11];
                     var15 = var6 + 1;
                     var8 = var7;
                  }
               }
            }

            var2 = var5 + 1;
            var7 = var8;
            var9 = var4;
         }

         this.buf[this.count - 1] = ':';
      }
   }

   private void writeKeyWithSingleQuoteIfHasSpecial(String var1) {
      int var5 = var1.length();
      int var2 = this.count;
      boolean var3 = true;
      int var9 = var2 + var5 + 1;
      var2 = this.buf.length;
      int var4 = 0;
      byte[] var12;
      int var14;
      if (var9 > var2) {
         if (this.writer != null) {
            if (var5 == 0) {
               this.write(39);
               this.write(39);
               this.write(58);
               return;
            }

            var2 = 0;

            boolean var15;
            while(true) {
               if (var2 >= var5) {
                  var15 = false;
                  break;
               }

               char var17 = var1.charAt(var2);
               var12 = specicalFlags_singleQuotes;
               if (var17 < var12.length && var12[var17] != 0) {
                  var15 = var3;
                  break;
               }

               ++var2;
            }

            var14 = var4;
            if (var15) {
               this.write(39);
               var14 = var4;
            }

            for(; var14 < var5; ++var14) {
               char var16 = var1.charAt(var14);
               var12 = specicalFlags_singleQuotes;
               if (var16 < var12.length && var12[var16] != 0) {
                  this.write(92);
                  this.write(replaceChars[var16]);
               } else {
                  this.write(var16);
               }
            }

            if (var15) {
               this.write(39);
            }

            this.write(58);
            return;
         }

         this.expandCapacity(var9);
      }

      char[] var13;
      if (var5 == 0) {
         var2 = this.count;
         if (var2 + 3 > this.buf.length) {
            this.expandCapacity(var2 + 3);
         }

         var13 = this.buf;
         var14 = this.count;
         var2 = var14 + 1;
         this.count = var2;
         var13[var14] = '\'';
         var14 = var2 + 1;
         this.count = var14;
         var13[var2] = '\'';
         this.count = var14 + 1;
         var13[var14] = ':';
      } else {
         int var10 = this.count;
         int var6 = var10 + var5;
         var1.getChars(0, var5, this.buf, var10);
         this.count = var9;
         var2 = var10;

         for(boolean var7 = false; var2 < var6; var6 = var4) {
            var13 = this.buf;
            char var11 = var13[var2];
            var12 = specicalFlags_singleQuotes;
            boolean var8 = var7;
            var14 = var9;
            var4 = var6;
            var5 = var2;
            if (var11 < var12.length) {
               var8 = var7;
               var14 = var9;
               var4 = var6;
               var5 = var2;
               if (var12[var11] != 0) {
                  if (!var7) {
                     var14 = var9 + 3;
                     if (var14 > var13.length) {
                        this.expandCapacity(var14);
                     }

                     this.count = var14;
                     var13 = this.buf;
                     var4 = var2 + 1;
                     System.arraycopy(var13, var4, var13, var2 + 3, var6 - var2 - 1);
                     var13 = this.buf;
                     System.arraycopy(var13, 0, var13, 1, var2);
                     var13 = this.buf;
                     var13[var10] = '\'';
                     var13[var4] = '\\';
                     var5 = var4 + 1;
                     var13[var5] = replaceChars[var11];
                     var4 = var6 + 2;
                     var13[this.count - 2] = '\'';
                     var8 = true;
                  } else {
                     var14 = var9 + 1;
                     if (var14 > var13.length) {
                        this.expandCapacity(var14);
                     }

                     this.count = var14;
                     var13 = this.buf;
                     var5 = var2 + 1;
                     System.arraycopy(var13, var5, var13, var2 + 2, var6 - var2);
                     var13 = this.buf;
                     var13[var2] = '\\';
                     var13[var5] = replaceChars[var11];
                     var4 = var6 + 1;
                     var8 = var7;
                  }
               }
            }

            var2 = var5 + 1;
            var7 = var8;
            var9 = var14;
         }

         this.buf[var9 - 1] = ':';
      }
   }

   public SerializeWriter append(char var1) {
      this.write(var1);
      return this;
   }

   public SerializeWriter append(CharSequence var1) {
      String var2;
      if (var1 == null) {
         var2 = "null";
      } else {
         var2 = var1.toString();
      }

      this.write((String)var2, 0, var2.length());
      return this;
   }

   public SerializeWriter append(CharSequence var1, int var2, int var3) {
      Object var4 = var1;
      if (var1 == null) {
         var4 = "null";
      }

      String var5 = ((CharSequence)var4).subSequence(var2, var3).toString();
      this.write((String)var5, 0, var5.length());
      return this;
   }

   public void close() {
      if (this.writer != null && this.count > 0) {
         this.flush();
      }

      char[] var1 = this.buf;
      if (var1.length <= 8192) {
         bufLocal.set(var1);
      }

      this.buf = null;
   }

   public void config(SerializerFeature var1, boolean var2) {
      int var3;
      if (var2) {
         var3 = this.features;
         this.features = var1.mask | var3;
      } else {
         var3 = this.features;
         this.features = ~var1.mask & var3;
      }

   }

   protected void expandCapacity(int var1) {
      char[] var4 = this.buf;
      int var2 = var4.length * 3 / 2 + 1;
      if (var2 >= var1) {
         var1 = var2;
      }

      char[] var3 = new char[var1];
      System.arraycopy(var4, 0, var3, 0, this.count);
      this.buf = var3;
   }

   public void flush() {
      Writer var1 = this.writer;
      if (var1 != null) {
         try {
            var1.write(this.buf, 0, this.count);
            this.writer.flush();
            this.count = 0;
         } catch (IOException var2) {
            throw new JSONException(var2.getMessage(), var2);
         }
      }
   }

   public boolean isEnabled(SerializerFeature var1) {
      int var2 = this.features;
      boolean var3;
      if ((var1.mask & var2) != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public byte[] toBytes(String var1) {
      if (this.writer == null) {
         String var2 = var1;
         if (var1 == null) {
            var2 = "UTF-8";
         }

         try {
            var1 = new String(this.buf, 0, this.count);
            byte[] var4 = var1.getBytes(var2);
            return var4;
         } catch (UnsupportedEncodingException var3) {
            throw new JSONException("toBytes error", var3);
         }
      } else {
         throw new UnsupportedOperationException("writer not null");
      }
   }

   public String toString() {
      return new String(this.buf, 0, this.count);
   }

   public void write(int var1) {
      int var2;
      label14: {
         int var3 = this.count;
         var2 = 1;
         ++var3;
         if (var3 > this.buf.length) {
            if (this.writer != null) {
               this.flush();
               break label14;
            }

            this.expandCapacity(var3);
         }

         var2 = var3;
      }

      this.buf[this.count] = (char)var1;
      this.count = var2;
   }

   public void write(String var1) {
      if (var1 == null) {
         this.writeNull();
      } else {
         this.write((String)var1, 0, var1.length());
      }
   }

   public void write(String var1, int var2, int var3) {
      int var7 = this.count + var3;
      int var4 = var7;
      int var5 = var2;
      int var6 = var3;
      if (var7 > this.buf.length) {
         var4 = var2;
         var5 = var3;
         if (this.writer == null) {
            this.expandCapacity(var7);
            var4 = var7;
            var5 = var2;
            var6 = var3;
         } else {
            while(true) {
               char[] var8 = this.buf;
               var3 = var8.length;
               var2 = this.count;
               var6 = var3 - var2;
               var3 = var4 + var6;
               var1.getChars(var4, var3, var8, var2);
               this.count = this.buf.length;
               this.flush();
               var2 = var5 - var6;
               if (var2 <= this.buf.length) {
                  var4 = var2;
                  var5 = var3;
                  var6 = var2;
                  break;
               }

               var4 = var3;
               var5 = var2;
            }
         }
      }

      var1.getChars(var5, var6 + var5, this.buf, this.count);
      this.count = var4;
   }

   public void write(boolean var1) {
      String var2;
      if (var1) {
         var2 = "true";
      } else {
         var2 = "false";
      }

      this.write(var2);
   }

   public void write(char[] var1, int var2, int var3) {
      if (var2 >= 0 && var2 <= var1.length && var3 >= 0) {
         int var4 = var2 + var3;
         if (var4 <= var1.length && var4 >= 0) {
            if (var3 == 0) {
               return;
            }

            int var7 = this.count + var3;
            int var6 = var7;
            int var5 = var2;
            var4 = var3;
            if (var7 > this.buf.length) {
               var5 = var2;
               var4 = var3;
               if (this.writer == null) {
                  this.expandCapacity(var7);
                  var6 = var7;
                  var5 = var2;
                  var4 = var3;
               } else {
                  do {
                     char[] var8 = this.buf;
                     var3 = var8.length;
                     var2 = this.count;
                     var3 -= var2;
                     System.arraycopy(var1, var5, var8, var2, var3);
                     this.count = this.buf.length;
                     this.flush();
                     var2 = var4 - var3;
                     var3 += var5;
                     var5 = var3;
                     var4 = var2;
                  } while(var2 > this.buf.length);

                  var6 = var2;
                  var4 = var2;
                  var5 = var3;
               }
            }

            System.arraycopy(var1, var5, this.buf, this.count, var4);
            this.count = var6;
            return;
         }
      }

      throw new IndexOutOfBoundsException();
   }

   public void writeByteArray(byte[] var1) {
      int var8 = var1.length;
      int var7 = this.features;
      int var4 = SerializerFeature.UseSingleQuotes.mask;
      int var6 = 0;
      int var5 = 0;
      boolean var17;
      if ((var7 & var4) != 0) {
         var17 = true;
      } else {
         var17 = false;
      }

      byte var2;
      if (var17) {
         var2 = 39;
      } else {
         var2 = 34;
      }

      if (var8 == 0) {
         String var16;
         if (var17) {
            var16 = "''";
         } else {
            var16 = "\"\"";
         }

         this.write(var16);
      } else {
         char[] var13 = JSONLexer.CA;
         int var9 = var8 / 3 * 3;
         var7 = var8 - 1;
         var4 = var7 / 3;
         int var11 = this.count;
         int var10 = (var4 + 1 << 2) + var11 + 2;
         byte var18;
         if (var10 > this.buf.length) {
            if (this.writer != null) {
               this.write(var2);

               for(var4 = 0; var4 < var9; ++var4) {
                  var6 = var4 + 1;
                  byte var19 = var1[var4];
                  var4 = var6 + 1;
                  var6 = (var19 & 255) << 16 | (var1[var6] & 255) << 8 | var1[var4] & 255;
                  this.write(var13[var6 >>> 18 & 63]);
                  this.write(var13[var6 >>> 12 & 63]);
                  this.write(var13[var6 >>> 6 & 63]);
                  this.write(var13[var6 & 63]);
               }

               var6 = var8 - var9;
               if (var6 > 0) {
                  var18 = var1[var9];
                  var4 = var5;
                  if (var6 == 2) {
                     var4 = (var1[var7] & 255) << 2;
                  }

                  var4 |= (var18 & 255) << 10;
                  this.write(var13[var4 >> 12]);
                  this.write(var13[var4 >>> 6 & 63]);
                  char var20;
                  if (var6 == 2) {
                     var20 = var13[var4 & 63];
                  } else {
                     var20 = '=';
                  }

                  this.write(var20);
                  this.write(61);
               }

               this.write(var2);
               return;
            }

            this.expandCapacity(var10);
         }

         this.count = var10;
         char[] var14 = this.buf;
         var4 = var11 + 1;
         var14[var11] = (char)var2;

         for(var5 = 0; var5 < var9; ++var5) {
            var11 = var5 + 1;
            int var12 = var1[var5];
            var5 = var11 + 1;
            var11 = (var12 & 255) << 16 | (var1[var11] & 255) << 8 | var1[var5] & 255;
            var14 = this.buf;
            var12 = var4 + 1;
            var14[var4] = var13[var11 >>> 18 & 63];
            var4 = var12 + 1;
            var14[var12] = var13[var11 >>> 12 & 63];
            var12 = var4 + 1;
            var14[var4] = var13[var11 >>> 6 & 63];
            var4 = var12 + 1;
            var14[var12] = var13[var11 & 63];
         }

         var5 = var8 - var9;
         if (var5 > 0) {
            var18 = var1[var9];
            var4 = var6;
            if (var5 == 2) {
               var4 = (var1[var7] & 255) << 2;
            }

            var4 |= (var18 & 255) << 10;
            char[] var15 = this.buf;
            var15[var10 - 5] = var13[var4 >> 12];
            var15[var10 - 4] = var13[var4 >>> 6 & 63];
            char var3;
            if (var5 == 2) {
               var3 = var13[var4 & 63];
            } else {
               var3 = '=';
            }

            var15[var10 - 3] = var3;
            var15[var10 - 2] = '=';
         }

         this.buf[var10 - 1] = (char)var2;
      }
   }

   public void writeFieldName(String var1, boolean var2) {
      if ((this.features & SerializerFeature.UseSingleQuotes.mask) != 0) {
         if ((this.features & SerializerFeature.QuoteFieldNames.mask) != 0) {
            this.writeStringWithSingleQuote(var1);
            this.write(58);
         } else {
            this.writeKeyWithSingleQuoteIfHasSpecial(var1);
         }
      } else if ((this.features & SerializerFeature.QuoteFieldNames.mask) != 0) {
         this.writeStringWithDoubleQuote(var1, ':', var2);
      } else {
         this.writeKeyWithDoubleQuoteIfHasSpecial(var1);
      }

   }

   public void writeInt(int var1) {
      if (var1 == Integer.MIN_VALUE) {
         this.write("-2147483648");
      } else {
         int var2;
         if (var1 < 0) {
            var2 = -var1;
         } else {
            var2 = var1;
         }

         int var3;
         for(var3 = 0; var2 > sizeTable[var3]; ++var3) {
         }

         ++var3;
         var2 = var3;
         if (var1 < 0) {
            var2 = var3 + 1;
         }

         var3 = this.count + var2;
         if (var3 > this.buf.length) {
            if (this.writer != null) {
               char[] var4 = new char[var2];
               getChars((long)var1, var2, var4);
               this.write((char[])var4, 0, var2);
               return;
            }

            this.expandCapacity(var3);
         }

         getChars((long)var1, var3, this.buf);
         this.count = var3;
      }
   }

   public void writeLong(long var1) {
      if (var1 == Long.MIN_VALUE) {
         this.write("-9223372036854775808");
      } else {
         long var11;
         int var5 = (var11 = var1 - 0L) == 0L ? 0 : (var11 < 0L ? -1 : 1);
         long var6;
         if (var5 < 0) {
            var6 = -var1;
         } else {
            var6 = var1;
         }

         int var3 = 1;
         long var8 = 10L;

         int var4;
         while(true) {
            var4 = 19;
            if (var3 >= 19) {
               var3 = 0;
               break;
            }

            if (var6 < var8) {
               break;
            }

            var8 *= 10L;
            ++var3;
         }

         if (var3 == 0) {
            var3 = var4;
         }

         var4 = var3;
         if (var5 < 0) {
            var4 = var3 + 1;
         }

         var3 = this.count + var4;
         if (var3 > this.buf.length) {
            if (this.writer != null) {
               char[] var10 = new char[var4];
               getChars(var1, var4, var10);
               this.write((char[])var10, 0, var4);
               return;
            }

            this.expandCapacity(var3);
         }

         getChars(var1, var3, this.buf);
         this.count = var3;
      }
   }

   public void writeNull() {
      this.write("null");
   }

   public void writeString(String var1) {
      if ((this.features & SerializerFeature.UseSingleQuotes.mask) != 0) {
         this.writeStringWithSingleQuote(var1);
      } else {
         this.writeStringWithDoubleQuote(var1, '\u0000', true);
      }

   }

   protected void writeStringWithDoubleQuote(String var1, char var2, boolean var3) {
      if (var1 == null) {
         this.writeNull();
         if (var2 != 0) {
            this.write(var2);
         }

      } else {
         int var6 = var1.length();
         int var5 = this.count + var6 + 2;
         int var7 = var5;
         if (var2 != 0) {
            var7 = var5 + 1;
         }

         int var8 = this.buf.length;
         var5 = 0;
         byte[] var26;
         if (var7 > var8) {
            if (this.writer != null) {
               this.write(34);

               for(; var5 < var1.length(); ++var5) {
                  char var24 = var1.charAt(var5);
                  var26 = specicalFlags_doubleQuotes;
                  if (var24 < var26.length && var26[var24] != 0 || var24 == '/' && (this.features & SerializerFeature.WriteSlashAsSpecial.mask) != 0) {
                     this.write(92);
                     this.write(replaceChars[var24]);
                  } else {
                     this.write(var24);
                  }
               }

               this.write(34);
               if (var2 != 0) {
                  this.write(var2);
               }

               return;
            }

            this.expandCapacity(var7);
         }

         var5 = this.count;
         int var18 = var5 + 1;
         int var19 = var18 + var6;
         char[] var20 = this.buf;
         var20[var5] = '"';
         var1.getChars(0, var6, var20, var18);
         this.count = var7;
         char[] var22;
         if (var3) {
            var5 = var18;
            int var16 = 0;
            var6 = -1;
            char var14 = 0;

            int var12;
            int var15;
            for(var15 = -1; var5 < var19; var15 = var12) {
               int var9;
               int var10;
               char var25;
               label185: {
                  char var13;
                  label184: {
                     var13 = this.buf[var5];
                     int var11;
                     if (var13 == 8232) {
                        var9 = var16 + 1;
                        var11 = var7 + 4;
                        var8 = var11;
                        var7 = var9;
                        var10 = var6;
                        if (var6 == -1) {
                           var8 = var11;
                           break label184;
                        }
                     } else if (var13 >= ']') {
                        var8 = var7;
                        var9 = var16;
                        var10 = var6;
                        var25 = var14;
                        var12 = var15;
                        if (var13 < 127) {
                           break label185;
                        }

                        var8 = var7;
                        var9 = var16;
                        var10 = var6;
                        var25 = var14;
                        var12 = var15;
                        if (var13 >= 160) {
                           break label185;
                        }

                        var10 = var6;
                        if (var6 == -1) {
                           var10 = var5;
                        }

                        var6 = var16 + 1;
                        var8 = var7 + 4;
                        var7 = var6;
                     } else {
                        boolean var17;
                        label209: {
                           if (var13 != ' ') {
                              label208: {
                                 label204: {
                                    if (var13 == '/') {
                                       var8 = this.features;
                                       if ((SerializerFeature.WriteSlashAsSpecial.mask & var8) != 0) {
                                          break label204;
                                       }
                                    }

                                    if (var13 > '#' && var13 != '\\' || var13 > 31 && var13 != '\\' && var13 != '"') {
                                       break label208;
                                    }
                                 }

                                 var17 = true;
                                 break label209;
                              }
                           }

                           var17 = false;
                        }

                        var8 = var7;
                        var9 = var16;
                        var10 = var6;
                        var25 = var14;
                        var12 = var15;
                        if (!var17) {
                           break label185;
                        }

                        var11 = var16 + 1;
                        var26 = specicalFlags_doubleQuotes;
                        var9 = var7;
                        if (var13 < var26.length) {
                           var9 = var7;
                           if (var26[var13] == 4) {
                              var9 = var7 + 4;
                           }
                        }

                        var8 = var9;
                        var7 = var11;
                        var10 = var6;
                        if (var6 == -1) {
                           var8 = var9;
                           var9 = var11;
                           break label184;
                        }
                     }

                     var25 = var13;
                     var12 = var5;
                     var9 = var7;
                     break label185;
                  }

                  var25 = var13;
                  var10 = var5;
                  var12 = var5;
               }

               ++var5;
               var7 = var8;
               var16 = var9;
               var6 = var10;
               var14 = var25;
            }

            if (var16 > 0) {
               var5 = var7 + var16;
               if (var5 > this.buf.length) {
                  this.expandCapacity(var5);
               }

               this.count = var5;
               if (var16 == 1) {
                  if (var14 == 8232) {
                     var5 = var15 + 1;
                     var22 = this.buf;
                     System.arraycopy(var22, var5, var22, var15 + 6, var19 - var15 - 1);
                     var22 = this.buf;
                     var22[var15] = '\\';
                     var22[var5] = 'u';
                     ++var5;
                     var22[var5] = '2';
                     ++var5;
                     var22[var5] = '0';
                     ++var5;
                     var22[var5] = '2';
                     var22[var5 + 1] = '8';
                  } else {
                     byte[] var23 = specicalFlags_doubleQuotes;
                     if (var14 < var23.length && var23[var14] == 4) {
                        var5 = var15 + 1;
                        var22 = this.buf;
                        System.arraycopy(var22, var5, var22, var15 + 6, var19 - var15 - 1);
                        var22 = this.buf;
                        var22[var15] = '\\';
                        var6 = var5 + 1;
                        var22[var5] = 'u';
                        var5 = var6 + 1;
                        var20 = DIGITS;
                        var22[var6] = var20[var14 >>> 12 & 15];
                        var6 = var5 + 1;
                        var22[var5] = var20[var14 >>> 8 & 15];
                        var22[var6] = var20[var14 >>> 4 & 15];
                        var22[var6 + 1] = var20[var14 & 15];
                     } else {
                        var5 = var15 + 1;
                        var22 = this.buf;
                        System.arraycopy(var22, var5, var22, var15 + 2, var19 - var15 - 1);
                        var22 = this.buf;
                        var22[var15] = '\\';
                        var22[var5] = replaceChars[var14];
                     }
                  }
               } else if (var16 > 1) {
                  var7 = var6 - var18;
                  var5 = var6;

                  for(var6 = var7; var6 < var1.length(); ++var6) {
                     char var4 = var1.charAt(var6);
                     byte[] var21 = specicalFlags_doubleQuotes;
                     char[] var27;
                     if (var4 < var21.length && var21[var4] != 0 || var4 == '/' && (this.features & SerializerFeature.WriteSlashAsSpecial.mask) != 0) {
                        var20 = this.buf;
                        var7 = var5 + 1;
                        var20[var5] = '\\';
                        if (var21[var4] == 4) {
                           var5 = var7 + 1;
                           var20[var7] = 'u';
                           var7 = var5 + 1;
                           var27 = DIGITS;
                           var20[var5] = var27[var4 >>> 12 & 15];
                           var5 = var7 + 1;
                           var20[var7] = var27[var4 >>> 8 & 15];
                           var7 = var5 + 1;
                           var20[var5] = var27[var4 >>> 4 & 15];
                           var5 = var7 + 1;
                           var20[var7] = var27[var4 & 15];
                        } else {
                           var5 = var7 + 1;
                           var20[var7] = replaceChars[var4];
                        }
                     } else if (var4 == 8232) {
                        var27 = this.buf;
                        var7 = var5 + 1;
                        var27[var5] = '\\';
                        var5 = var7 + 1;
                        var27[var7] = 'u';
                        var7 = var5 + 1;
                        var20 = DIGITS;
                        var27[var5] = var20[var4 >>> 12 & 15];
                        var5 = var7 + 1;
                        var27[var7] = var20[var4 >>> 8 & 15];
                        var7 = var5 + 1;
                        var27[var5] = var20[var4 >>> 4 & 15];
                        var27[var7] = var20[var4 & 15];
                        var5 = var7 + 1;
                     } else {
                        this.buf[var5] = var4;
                        ++var5;
                     }
                  }
               }
            }
         }

         if (var2 != 0) {
            var22 = this.buf;
            var5 = this.count;
            var22[var5 - 2] = '"';
            var22[var5 - 1] = var2;
         } else {
            this.buf[this.count - 1] = '"';
         }

      }
   }

   protected void writeStringWithSingleQuote(String var1) {
      int var6 = 0;
      int var2 = 0;
      if (var1 == null) {
         var2 = this.count + 4;
         if (var2 > this.buf.length) {
            this.expandCapacity(var2);
         }

         "null".getChars(0, 4, this.buf, this.count);
         this.count = var2;
      } else {
         int var3 = var1.length();
         int var12 = this.count + var3 + 2;
         if (var12 > this.buf.length) {
            if (this.writer != null) {
               this.write(39);

               for(; var2 < var1.length(); ++var2) {
                  char var15 = var1.charAt(var2);
                  if (var15 > '\r' && var15 != '\\' && var15 != '\'' && (var15 != '/' || (this.features & SerializerFeature.WriteSlashAsSpecial.mask) == 0)) {
                     this.write(var15);
                  } else {
                     this.write(92);
                     this.write(replaceChars[var15]);
                  }
               }

               this.write(39);
               return;
            }

            this.expandCapacity(var12);
         }

         var2 = this.count;
         int var9 = var2 + 1;
         int var11 = var9 + var3;
         char[] var13 = this.buf;
         var13[var2] = '\'';
         var1.getChars(0, var3, var13, var9);
         this.count = var12;
         var3 = -1;
         var2 = var9;

         int var4;
         int var5;
         for(var4 = 0; var2 < var11; var3 = var5) {
            char var7;
            int var8;
            label100: {
               char var10 = this.buf[var2];
               if (var10 > '\r' && var10 != '\\' && var10 != '\'') {
                  var8 = var6;
                  var7 = (char)var4;
                  var5 = var3;
                  if (var10 != '/') {
                     break label100;
                  }

                  var8 = var6;
                  var7 = (char)var4;
                  var5 = var3;
                  if ((this.features & SerializerFeature.WriteSlashAsSpecial.mask) == 0) {
                     break label100;
                  }
               }

               var8 = var6 + 1;
               var5 = var2;
               var7 = var10;
            }

            ++var2;
            var6 = var8;
            var4 = var7;
         }

         var2 = var12 + var6;
         if (var2 > this.buf.length) {
            this.expandCapacity(var2);
         }

         this.count = var2;
         char[] var14;
         if (var6 == 1) {
            var14 = this.buf;
            var2 = var3 + 1;
            System.arraycopy(var14, var2, var14, var3 + 2, var11 - var3 - 1);
            var14 = this.buf;
            var14[var3] = '\\';
            var14[var2] = replaceChars[var4];
         } else if (var6 > 1) {
            var14 = this.buf;
            var2 = var3 + 1;
            System.arraycopy(var14, var2, var14, var3 + 2, var11 - var3 - 1);
            var14 = this.buf;
            var14[var3] = '\\';
            var14[var2] = replaceChars[var4];
            var3 = var11 + 1;

            for(var2 -= 2; var2 >= var9; var3 = var4) {
               label83: {
                  char var16 = this.buf[var2];
                  if (var16 > '\r' && var16 != '\\' && var16 != '\'') {
                     var4 = var3;
                     if (var16 != '/') {
                        break label83;
                     }

                     var4 = var3;
                     if ((this.features & SerializerFeature.WriteSlashAsSpecial.mask) == 0) {
                        break label83;
                     }
                  }

                  var14 = this.buf;
                  var4 = var2 + 1;
                  System.arraycopy(var14, var4, var14, var2 + 2, var3 - var2 - 1);
                  var14 = this.buf;
                  var14[var2] = '\\';
                  var14[var4] = replaceChars[var16];
                  var4 = var3 + 1;
               }

               --var2;
            }
         }

         this.buf[this.count - 1] = '\'';
      }
   }

   public void writeTo(OutputStream var1, String var2) throws IOException {
      this.writeTo(var1, Charset.forName(var2));
   }

   public void writeTo(OutputStream var1, Charset var2) throws IOException {
      if (this.writer == null) {
         var1.write((new String(this.buf, 0, this.count)).getBytes(var2.name()));
      } else {
         throw new UnsupportedOperationException("writer not null");
      }
   }

   public void writeTo(Writer var1) throws IOException {
      if (this.writer == null) {
         var1.write(this.buf, 0, this.count);
      } else {
         throw new UnsupportedOperationException("writer not null");
      }
   }
}
