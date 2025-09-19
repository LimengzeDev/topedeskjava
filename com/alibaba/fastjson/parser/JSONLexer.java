package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public final class JSONLexer {
   public static final char[] CA;
   public static final int END = 4;
   public static final char EOI = '\u001a';
   static final int[] IA;
   public static final int NOT_MATCH = -1;
   public static final int NOT_MATCH_NAME = -2;
   public static final int UNKNOWN = 0;
   private static boolean V6;
   public static final int VALUE = 3;
   protected static final int[] digits;
   public static final boolean[] firstIdentifierFlags;
   public static final boolean[] identifierFlags;
   private static final ThreadLocal<char[]> sbufLocal;
   protected int bp;
   public Calendar calendar;
   protected char ch;
   public boolean disableCircularReferenceDetect;
   protected int eofPos;
   protected boolean exp;
   public int features;
   protected long fieldHash;
   protected boolean hasSpecial;
   protected boolean isDouble;
   protected final int len;
   public Locale locale;
   public int matchStat;
   protected int np;
   protected int pos;
   protected char[] sbuf;
   protected int sp;
   protected String stringDefaultValue;
   protected final String text;
   public TimeZone timeZone;
   protected int token;

   static {
      int var0;
      try {
         var0 = Class.forName("android.os.Build$VERSION").getField("SDK_INT").getInt((Object)null);
      } catch (Exception var6) {
         var0 = -1;
      }

      byte var1 = 0;
      boolean var3;
      if (var0 >= 23) {
         var3 = true;
      } else {
         var3 = false;
      }

      V6 = var3;
      sbufLocal = new ThreadLocal();
      digits = new int[103];

      for(var0 = 48; var0 <= 57; ++var0) {
         digits[var0] = var0 - 48;
      }

      for(var0 = 97; var0 <= 102; ++var0) {
         digits[var0] = var0 - 97 + 10;
      }

      for(var0 = 65; var0 <= 70; ++var0) {
         digits[var0] = var0 - 65 + 10;
      }

      char[] var5 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
      CA = var5;
      int[] var4 = new int[256];
      IA = var4;
      Arrays.fill(var4, -1);
      int var2 = var5.length;

      for(var0 = 0; var0 < var2; IA[CA[var0]] = var0++) {
      }

      IA[61] = 0;
      firstIdentifierFlags = new boolean[256];
      char var7 = 0;

      while(true) {
         boolean[] var8 = firstIdentifierFlags;
         if (var7 >= var8.length) {
            identifierFlags = new boolean[256];
            var7 = (char)var1;

            while(true) {
               var8 = identifierFlags;
               if (var7 >= var8.length) {
                  return;
               }

               if (var7 >= 'A' && var7 <= 'Z') {
                  var8[var7] = true;
               } else if (var7 >= 'a' && var7 <= 'z') {
                  var8[var7] = true;
               } else if (var7 == '_') {
                  var8[var7] = true;
               } else if (var7 >= '0' && var7 <= '9') {
                  var8[var7] = true;
               }

               ++var7;
            }
         }

         if (var7 >= 'A' && var7 <= 'Z') {
            var8[var7] = true;
         } else if (var7 >= 'a' && var7 <= 'z') {
            var8[var7] = true;
         } else if (var7 == '_') {
            var8[var7] = true;
         }

         ++var7;
      }
   }

   public JSONLexer(String var1) {
      this(var1, JSON.DEFAULT_PARSER_FEATURE);
   }

   public JSONLexer(String var1, int var2) {
      this.features = JSON.DEFAULT_PARSER_FEATURE;
      boolean var6 = false;
      this.exp = false;
      this.isDouble = false;
      this.timeZone = JSON.defaultTimeZone;
      this.locale = JSON.defaultLocale;
      Object var7 = null;
      this.calendar = null;
      this.matchStat = 0;
      char[] var8 = (char[])sbufLocal.get();
      this.sbuf = var8;
      if (var8 == null) {
         this.sbuf = new char[512];
      }

      this.features = var2;
      this.text = var1;
      int var4 = var1.length();
      this.len = var4;
      this.bp = -1;
      int var5 = -1 + 1;
      this.bp = var5;
      char var3;
      if (var5 >= var4) {
         var3 = 26;
      } else {
         var3 = var1.charAt(var5);
      }

      this.ch = var3;
      if (var3 == '\ufeff') {
         this.next();
      }

      var1 = (String)var7;
      if ((Feature.InitStringFieldAsEmpty.mask & var2) != 0) {
         var1 = "";
      }

      this.stringDefaultValue = var1;
      if ((Feature.DisableCircularReferenceDetect.mask & var2) != 0) {
         var6 = true;
      }

      this.disableCircularReferenceDetect = var6;
   }

   public JSONLexer(char[] var1, int var2) {
      this(var1, var2, JSON.DEFAULT_PARSER_FEATURE);
   }

   public JSONLexer(char[] var1, int var2, int var3) {
      this(new String(var1, 0, var2), var3);
   }

   static boolean checkDate(char var0, char var1, char var2, char var3, char var4, char var5, int var6, int var7) {
      if (var0 >= '1' && var0 <= '3' && var1 >= '0' && var1 <= '9' && var2 >= '0' && var2 <= '9' && var3 >= '0' && var3 <= '9') {
         if (var4 == '0') {
            if (var5 < '1' || var5 > '9') {
               return false;
            }
         } else {
            if (var4 != '1') {
               return false;
            }

            if (var5 != '0' && var5 != '1' && var5 != '2') {
               return false;
            }
         }

         if (var6 == 48) {
            if (var7 >= 49 && var7 <= 57) {
               return true;
            }

            return false;
         }

         if (var6 != 49 && var6 != 50) {
            if (var6 != 51 || var7 != 48 && var7 != 49) {
               return false;
            }

            return true;
         }

         if (var7 >= 48 && var7 <= 57) {
            return true;
         }
      }

      return false;
   }

   static boolean checkTime(char var0, char var1, char var2, char var3, char var4, char var5) {
      if (var0 == '0') {
         if (var1 < '0' || var1 > '9') {
            return false;
         }
      } else if (var0 == '1') {
         if (var1 < '0' || var1 > '9') {
            return false;
         }
      } else if (var0 != '2' || var1 < '0' || var1 > '4') {
         return false;
      }

      if (var2 >= '0' && var2 <= '5') {
         if (var3 < '0' || var3 > '9') {
            return false;
         }
      } else {
         if (var2 != '6') {
            return false;
         }

         if (var3 != '0') {
            return false;
         }
      }

      if (var4 >= '0' && var4 <= '5') {
         if (var5 < '0' || var5 > '9') {
            return false;
         } else {
            return true;
         }
      } else if (var4 == '6') {
         if (var5 != '0') {
            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public static final byte[] decodeFast(String var0, int var1, int var2) {
      byte var7 = 0;
      if (var2 == 0) {
         return new byte[0];
      } else {
         int var4 = var1 + var2 - 1;
         int var3 = var1;

         int var5;
         while(true) {
            var5 = var4;
            if (var3 >= var4) {
               break;
            }

            var5 = var4;
            if (IA[var0.charAt(var3)] >= 0) {
               break;
            }

            ++var3;
         }

         while(var5 > 0 && IA[var0.charAt(var5)] < 0) {
            --var5;
         }

         byte var16;
         if (var0.charAt(var5) == '=') {
            if (var0.charAt(var5 - 1) == '=') {
               var16 = 2;
            } else {
               var16 = 1;
            }
         } else {
            var16 = 0;
         }

         var4 = var5 - var3 + 1;
         int var6;
         if (var2 > 76) {
            if (var0.charAt(76) == '\r') {
               var2 = var4 / 78;
            } else {
               var2 = 0;
            }

            var6 = var2 << 1;
         } else {
            var6 = 0;
         }

         int var9 = ((var4 - var6) * 6 >> 3) - var16;
         byte[] var14 = new byte[var9];
         int var10 = var9 / 3;
         var2 = 0;
         int var8 = 0;
         var4 = var3;

         for(var3 = var8; var2 < var10 * 3; var2 = var8 + 1) {
            int[] var15 = IA;
            int var11 = var4 + 1;
            var8 = var15[var0.charAt(var4)];
            var4 = var11 + 1;
            var11 = var15[var0.charAt(var11)];
            int var12 = var4 + 1;
            int var13 = var15[var0.charAt(var4)];
            var4 = var12 + 1;
            var12 = var8 << 18 | var11 << 12 | var13 << 6 | var15[var0.charAt(var12)];
            var11 = var2 + 1;
            var14[var2] = (byte)(var12 >> 16);
            var8 = var11 + 1;
            var14[var11] = (byte)(var12 >> 8);
            var14[var8] = (byte)var12;
            var2 = var3;
            if (var6 > 0) {
               ++var3;
               var2 = var3;
               if (var3 == 19) {
                  var4 += 2;
                  var3 = 0;
                  continue;
               }
            }

            var3 = var2;
         }

         if (var2 < var9) {
            var6 = 0;

            for(var3 = var7; var4 <= var5 - var16; ++var4) {
               var3 |= IA[var0.charAt(var4)] << 18 - var6 * 6;
               ++var6;
            }

            for(var1 = 16; var2 < var9; ++var2) {
               var14[var2] = (byte)(var3 >> var1);
               var1 -= 8;
            }
         }

         return var14;
      }
   }

   private int matchFieldHash(long var1) {
      int var4 = this.ch;

      int var3;
      for(var3 = 1; var4 != 34 && var4 != 39; ++var3) {
         if (var4 != 32 && var4 != 10 && var4 != 13 && var4 != 9 && var4 != 12 && var4 != 8) {
            this.fieldHash = 0L;
            this.matchStat = -2;
            return 0;
         }

         var4 = this.bp + var3;
         if (var4 >= this.len) {
            var4 = 26;
         } else {
            var4 = this.text.charAt(var4);
         }
      }

      long var7 = -3750763034362895579L;
      int var5 = this.bp + var3;

      int var6;
      while(true) {
         var6 = var3;
         if (var5 >= this.len) {
            break;
         }

         char var10 = this.text.charAt(var5);
         if (var10 == var4) {
            var6 = var3 + (var5 - this.bp - var3);
            break;
         }

         var7 = 1099511628211L * ((long)var10 ^ var7);
         ++var5;
      }

      if (var7 != var1) {
         this.fieldHash = var7;
         this.matchStat = -2;
         return 0;
      } else {
         var3 = this.bp;
         var4 = var6 + 1;
         var3 += var4;
         char var9;
         if (var3 >= this.len) {
            var9 = 26;
         } else {
            var9 = this.text.charAt(var3);
         }

         for(; var9 != ':'; ++var4) {
            if (var9 > ' ' || var9 != ' ' && var9 != '\n' && var9 != '\r' && var9 != '\t' && var9 != '\f' && var9 != '\b') {
               throw new JSONException("match feild error expect ':'");
            }

            var3 = this.bp + var4;
            if (var3 >= this.len) {
               var9 = 26;
            } else {
               var9 = this.text.charAt(var3);
            }
         }

         return var4 + 1;
      }
   }

   private static String readString(char[] var0, int var1) {
      char[] var9 = new char[var1];
      int var6 = 0;

      int var5;
      for(var5 = 0; var6 < var1; ++var6) {
         char var2 = var0[var6];
         if (var2 != '\\') {
            var9[var5] = var2;
            ++var5;
         } else {
            ++var6;
            int var7 = var0[var6];
            if (var7 != 34) {
               if (var7 != 39) {
                  if (var7 != 70) {
                     if (var7 == 92) {
                        var7 = var5 + 1;
                        var9[var5] = '\\';
                        var5 = var7;
                        continue;
                     }

                     if (var7 == 98) {
                        var7 = var5 + 1;
                        var9[var5] = '\b';
                        var5 = var7;
                        continue;
                     }

                     if (var7 != 102) {
                        if (var7 != 110) {
                           if (var7 != 114) {
                              if (var7 != 120) {
                                 switch (var7) {
                                    case 47:
                                       var7 = var5 + 1;
                                       var9[var5] = '/';
                                       var5 = var7;
                                       continue;
                                    case 48:
                                       var7 = var5 + 1;
                                       var9[var5] = 0;
                                       var5 = var7;
                                       continue;
                                    case 49:
                                       var7 = var5 + 1;
                                       var9[var5] = 1;
                                       var5 = var7;
                                       continue;
                                    case 50:
                                       var7 = var5 + 1;
                                       var9[var5] = 2;
                                       var5 = var7;
                                       continue;
                                    case 51:
                                       var7 = var5 + 1;
                                       var9[var5] = 3;
                                       var5 = var7;
                                       continue;
                                    case 52:
                                       var7 = var5 + 1;
                                       var9[var5] = 4;
                                       var5 = var7;
                                       continue;
                                    case 53:
                                       var7 = var5 + 1;
                                       var9[var5] = 5;
                                       var5 = var7;
                                       continue;
                                    case 54:
                                       var7 = var5 + 1;
                                       var9[var5] = 6;
                                       var5 = var7;
                                       continue;
                                    case 55:
                                       var7 = var5 + 1;
                                       var9[var5] = 7;
                                       var5 = var7;
                                       continue;
                                    default:
                                       switch (var7) {
                                          case 116:
                                             var7 = var5 + 1;
                                             var9[var5] = '\t';
                                             var5 = var7;
                                             continue;
                                          case 117:
                                             var7 = var5 + 1;
                                             ++var6;
                                             var2 = var0[var6];
                                             ++var6;
                                             char var4 = var0[var6];
                                             ++var6;
                                             char var3 = var0[var6];
                                             ++var6;
                                             var9[var5] = (char)Integer.parseInt(new String(new char[]{var2, var4, var3, var0[var6]}), 16);
                                             var5 = var7;
                                             continue;
                                          case 118:
                                             var7 = var5 + 1;
                                             var9[var5] = 11;
                                             var5 = var7;
                                             continue;
                                          default:
                                             throw new JSONException("unclosed.str.lit");
                                       }
                                 }
                              } else {
                                 var7 = var5 + 1;
                                 int[] var10 = digits;
                                 ++var6;
                                 int var8 = var10[var0[var6]];
                                 ++var6;
                                 var9[var5] = (char)(var8 * 16 + var10[var0[var6]]);
                                 var5 = var7;
                                 continue;
                              }
                           } else {
                              var7 = var5 + 1;
                              var9[var5] = '\r';
                              var5 = var7;
                              continue;
                           }
                        } else {
                           var7 = var5 + 1;
                           var9[var5] = '\n';
                           var5 = var7;
                           continue;
                        }
                     }
                  }

                  var7 = var5 + 1;
                  var9[var5] = '\f';
                  var5 = var7;
               } else {
                  var7 = var5 + 1;
                  var9[var5] = '\'';
                  var5 = var7;
               }
            } else {
               var7 = var5 + 1;
               var9[var5] = '"';
               var5 = var7;
            }
         }
      }

      return new String(var9, 0, var5);
   }

   private void scanIdent() {
      this.np = this.bp - 1;
      this.hasSpecial = false;

      do {
         ++this.sp;
         this.next();
      } while(Character.isLetterOrDigit(this.ch));

      String var1 = this.stringVal();
      if (var1.equals("null")) {
         this.token = 8;
      } else if (var1.equals("true")) {
         this.token = 6;
      } else if (var1.equals("false")) {
         this.token = 7;
      } else if (var1.equals("new")) {
         this.token = 9;
      } else if (var1.equals("undefined")) {
         this.token = 23;
      } else if (var1.equals("Set")) {
         this.token = 21;
      } else if (var1.equals("TreeSet")) {
         this.token = 22;
      } else {
         this.token = 18;
      }

   }

   private void setCalendar(char var1, char var2, char var3, char var4, char var5, char var6, char var7, char var8) {
      Calendar var9 = Calendar.getInstance(this.timeZone, this.locale);
      this.calendar = var9;
      var9.set(1, (var1 - 48) * 1000 + (var2 - 48) * 100 + (var3 - 48) * 10 + (var4 - 48));
      this.calendar.set(2, (var5 - 48) * 10 + (var6 - 48) - 1);
      this.calendar.set(5, (var7 - 48) * 10 + (var8 - 48));
   }

   private final String subString(int var1, int var2) {
      char[] var3 = this.sbuf;
      if (var2 < var3.length) {
         this.text.getChars(var1, var1 + var2, var3, 0);
         return new String(this.sbuf, 0, var2);
      } else {
         var3 = new char[var2];
         this.text.getChars(var1, var2 + var1, var3, 0);
         return new String(var3);
      }
   }

   public byte[] bytesValue() {
      return decodeFast(this.text, this.np + 1, this.sp);
   }

   protected char charAt(int var1) {
      char var2;
      if (var1 >= this.len) {
         var2 = 26;
      } else {
         var2 = this.text.charAt(var1);
      }

      return var2;
   }

   public void close() {
      char[] var1 = this.sbuf;
      if (var1.length <= 8196) {
         sbufLocal.set(var1);
      }

      this.sbuf = null;
   }

   public final void config(Feature var1, boolean var2) {
      if (var2) {
         this.features |= var1.mask;
      } else {
         this.features &= ~var1.mask;
      }

      if (var1 == Feature.InitStringFieldAsEmpty) {
         String var3;
         if (var2) {
            var3 = "";
         } else {
            var3 = null;
         }

         this.stringDefaultValue = var3;
      }

      if ((this.features & Feature.DisableCircularReferenceDetect.mask) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.disableCircularReferenceDetect = var2;
   }

   public final Number decimalValue(boolean var1) {
      int var6 = this.np + this.sp - 1;
      char var25;
      if (var6 >= this.len) {
         var25 = 26;
      } else {
         var25 = this.text.charAt(var6);
      }

      NumberFormatException var10000;
      boolean var10001;
      if (var25 == 'F') {
         try {
            return Float.parseFloat(this.numberString());
         } catch (NumberFormatException var15) {
            var10000 = var15;
            var10001 = false;
         }
      } else if (var25 == 'D') {
         try {
            return Double.parseDouble(this.numberString());
         } catch (NumberFormatException var16) {
            var10000 = var16;
            var10001 = false;
         }
      } else if (var1) {
         try {
            return this.decimalValue();
         } catch (NumberFormatException var17) {
            var10000 = var17;
            var10001 = false;
         }
      } else {
         label131: {
            int var7;
            char var26;
            try {
               var7 = this.np;
               var6 = this.sp;
               var26 = this.text.charAt(var7 + var6 - 1);
               var6 = this.sp;
            } catch (NumberFormatException var24) {
               var10000 = var24;
               var10001 = false;
               break label131;
            }

            int var9;
            label89: {
               if (var26 != 'L' && var26 != 'S' && var26 != 'B' && var26 != 'F') {
                  var9 = var6;
                  if (var26 != 'D') {
                     break label89;
                  }
               }

               var9 = var6 - 1;
            }

            char[] var13;
            try {
               var7 = this.np;
               var13 = this.sbuf;
               var6 = var13.length;
            } catch (NumberFormatException var23) {
               var10000 = var23;
               var10001 = false;
               break label131;
            }

            int var10 = 0;
            if (var9 < var6) {
               try {
                  this.text.getChars(var7, var7 + var9, var13, 0);
                  var13 = this.sbuf;
               } catch (NumberFormatException var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label131;
               }
            } else {
               try {
                  var13 = new char[var9];
                  this.text.getChars(var7, var7 + var9, var13, 0);
               } catch (NumberFormatException var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label131;
               }
            }

            double var2;
            label129: {
               if (var9 <= 9) {
                  try {
                     if (!this.exp) {
                        break label129;
                     }
                  } catch (NumberFormatException var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label131;
                  }
               }

               try {
                  String var14 = new String(var13, 0, var9);
                  var2 = Double.parseDouble(var14);
               } catch (NumberFormatException var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label131;
               }

               return var2;
            }

            int var8 = var13[0];
            byte var27 = 2;
            boolean var28;
            if (var8 == 45) {
               var8 = var13[1];
               var28 = true;
            } else if (var8 == 43) {
               var8 = var13[1];
               var28 = false;
            } else {
               var28 = false;
               var27 = 1;
            }

            int var11 = var8 - 48;

            for(var8 = var27; var8 < var9; var10 = var7) {
               var26 = var13[var8];
               if (var26 == '.') {
                  var7 = 1;
               } else {
                  int var12 = var11 * 10 + (var26 - 48);
                  var11 = var12;
                  var7 = var10;
                  if (var10 != 0) {
                     var7 = var10 * 10;
                     var11 = var12;
                  }
               }

               ++var8;
            }

            double var4 = (double)var11 / (double)var10;
            var2 = var4;
            if (var28) {
               var2 = -var4;
            }

            try {
               return var2;
            } catch (NumberFormatException var18) {
               var10000 = var18;
               var10001 = false;
            }
         }
      }

      NumberFormatException var29 = var10000;
      StringBuilder var30 = new StringBuilder();
      var30.append(var29.getMessage());
      var30.append(", ");
      var30.append(this.info());
      throw new JSONException(var30.toString());
   }

   public final BigDecimal decimalValue() {
      int var1;
      int var2;
      label21: {
         var1 = this.np;
         var2 = this.sp;
         char var3 = this.text.charAt(var1 + var2 - 1);
         var2 = this.sp;
         if (var3 != 'L' && var3 != 'S' && var3 != 'B' && var3 != 'F') {
            var1 = var2;
            if (var3 != 'D') {
               break label21;
            }
         }

         var1 = var2 - 1;
      }

      var2 = this.np;
      char[] var4 = this.sbuf;
      if (var1 < var4.length) {
         this.text.getChars(var2, var2 + var1, var4, 0);
         return new BigDecimal(this.sbuf, 0, var1);
      } else {
         var4 = new char[var1];
         this.text.getChars(var2, var1 + var2, var4, 0);
         return new BigDecimal(var4);
      }
   }

   public String info() {
      StringBuilder var2 = new StringBuilder();
      var2.append("pos ");
      var2.append(this.bp);
      var2.append(", json : ");
      String var1;
      if (this.len < 65536) {
         var1 = this.text;
      } else {
         var1 = this.text.substring(0, 65536);
      }

      var2.append(var1);
      return var2.toString();
   }

   public final int intValue() {
      int var3 = this.np;
      int var6 = this.sp + var3;
      int var1;
      if (var3 >= this.len) {
         var1 = 26;
      } else {
         var1 = this.text.charAt(var3);
      }

      int var2 = 0;
      boolean var4;
      int var5;
      if (var1 == 45) {
         var5 = Integer.MIN_VALUE;
         ++var3;
         var4 = true;
      } else {
         var5 = -2147483647;
         var4 = false;
      }

      var1 = var3;
      char var7;
      if (var3 < var6) {
         if (var3 >= this.len) {
            var7 = 26;
         } else {
            var7 = this.text.charAt(var3);
         }

         var2 = -(var7 - 48);
         var1 = var3 + 1;
      }

      while(true) {
         var3 = var1;
         if (var1 >= var6) {
            break;
         }

         var3 = var1 + 1;
         if (var1 >= this.len) {
            var7 = 26;
         } else {
            var7 = this.text.charAt(var1);
         }

         if (var7 == 'L' || var7 == 'S' || var7 == 'B') {
            break;
         }

         var1 = var7 - 48;
         if (var2 < -214748364) {
            throw new NumberFormatException(this.numberString());
         }

         var2 *= 10;
         if (var2 < var5 + var1) {
            throw new NumberFormatException(this.numberString());
         }

         var2 -= var1;
         var1 = var3;
      }

      if (var4) {
         if (var3 > this.np + 1) {
            return var2;
         } else {
            throw new NumberFormatException(this.numberString());
         }
      } else {
         return -var2;
      }
   }

   public final Number integerValue() throws NumberFormatException {
      int var5 = this.np;
      int var2 = this.sp + var5;
      int var1 = var2 - 1;
      char var12;
      if (var1 >= this.len) {
         var12 = 26;
      } else {
         var12 = this.text.charAt(var1);
      }

      int var3;
      byte var13;
      if (var12 != 'B') {
         if (var12 != 'L') {
            if (var12 != 'S') {
               var3 = 32;
               var1 = var2;
               var13 = (byte)var3;
            } else {
               var1 = var2 - 1;
               var13 = 83;
            }
         } else {
            var1 = var2 - 1;
            var13 = 76;
         }
      } else {
         var1 = var2 - 1;
         var13 = 66;
      }

      var3 = this.np;
      char var14;
      if (var3 >= this.len) {
         var14 = 26;
      } else {
         var14 = this.text.charAt(var3);
      }

      boolean var4;
      long var8;
      if (var14 == '-') {
         var8 = Long.MIN_VALUE;
         var3 = var5 + 1;
         var4 = true;
      } else {
         var8 = -9223372036854775807L;
         var4 = false;
         var3 = var5;
      }

      long var6;
      char var15;
      if (var3 < var1) {
         if (var3 >= this.len) {
            var15 = 26;
         } else {
            var15 = this.text.charAt(var3);
         }

         var6 = (long)(-(var15 - 48));
         ++var3;
      } else {
         var6 = 0L;
      }

      while(var3 < var1) {
         if (var3 >= this.len) {
            var15 = 26;
         } else {
            var15 = this.text.charAt(var3);
         }

         if (var6 < -922337203685477580L) {
            return new BigInteger(this.numberString());
         }

         var6 *= 10L;
         long var10 = (long)(var15 - 48);
         if (var6 < var8 + var10) {
            return new BigInteger(this.numberString());
         }

         var6 -= var10;
         ++var3;
      }

      if (var4) {
         if (var3 > this.np + 1) {
            if (var6 >= -2147483648L && var13 != 76) {
               if (var13 == 83) {
                  return (short)((int)var6);
               } else if (var13 == 66) {
                  return (byte)((int)var6);
               } else {
                  return (int)var6;
               }
            } else {
               return var6;
            }
         } else {
            throw new NumberFormatException(this.numberString());
         }
      } else {
         var6 = -var6;
         if (var6 <= 2147483647L && var13 != 76) {
            if (var13 == 83) {
               return (short)((int)var6);
            } else if (var13 == 66) {
               return (byte)((int)var6);
            } else {
               return (int)var6;
            }
         } else {
            return var6;
         }
      }
   }

   public final boolean isBlankInput() {
      int var1 = 0;

      while(true) {
         char var4 = this.charAt(var1);
         boolean var3 = true;
         if (var4 == 26) {
            return true;
         }

         boolean var2;
         label35: {
            if (var4 <= ' ') {
               var2 = var3;
               if (var4 == ' ') {
                  break label35;
               }

               var2 = var3;
               if (var4 == '\n') {
                  break label35;
               }

               var2 = var3;
               if (var4 == '\r') {
                  break label35;
               }

               var2 = var3;
               if (var4 == '\t') {
                  break label35;
               }

               var2 = var3;
               if (var4 == '\f') {
                  break label35;
               }

               if (var4 == '\b') {
                  var2 = var3;
                  break label35;
               }
            }

            var2 = false;
         }

         if (!var2) {
            return false;
         }

         ++var1;
      }
   }

   public final boolean isEnabled(Feature var1) {
      int var2 = this.features;
      boolean var3;
      if ((var1.mask & var2) != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public final long longValue() throws NumberFormatException {
      int var2 = this.np;
      int var4 = this.sp + var2;
      boolean var1;
      long var5;
      if (this.charAt(var2) == '-') {
         var5 = Long.MIN_VALUE;
         ++var2;
         var1 = true;
      } else {
         var5 = -9223372036854775807L;
         var1 = false;
      }

      long var7;
      int var11;
      boolean var12;
      if (var2 < var4) {
         int var3 = var2 + 1;
         var7 = (long)(-(this.charAt(var2) - 48));
         var12 = var1;
         var11 = var3;
      } else {
         var7 = 0L;
         var12 = var1;
         var11 = var2;
      }

      while(true) {
         var2 = var11;
         if (var11 >= var4) {
            break;
         }

         var2 = var11 + 1;
         char var13;
         if (var11 >= this.len) {
            var13 = 26;
         } else {
            var13 = this.text.charAt(var11);
         }

         if (var13 == 'L' || var13 == 'S' || var13 == 'B') {
            break;
         }

         if (var7 < -922337203685477580L) {
            throw new NumberFormatException(this.numberString());
         }

         long var9 = var7 * 10L;
         var7 = (long)(var13 - 48);
         if (var9 < var5 + var7) {
            throw new NumberFormatException(this.numberString());
         }

         var7 = var9 - var7;
         var11 = var2;
      }

      if (var12) {
         if (var2 > this.np + 1) {
            return var7;
         } else {
            throw new NumberFormatException(this.numberString());
         }
      } else {
         return -var7;
      }
   }

   public boolean matchField(long var1) {
      int var5 = this.ch;
      int var8 = this.bp + 1;
      int var4 = 1;

      while(true) {
         if (var5 != 34 && var5 != 39) {
            if (var5 <= 32 && (var5 == 32 || var5 == 10 || var5 == 13 || var5 == 9 || var5 == 12 || var5 == 8)) {
               var5 = this.bp + var4;
               if (var5 >= this.len) {
                  var5 = 26;
               } else {
                  var5 = this.text.charAt(var5);
               }

               ++var4;
               continue;
            }

            this.fieldHash = 0L;
            this.matchStat = -2;
            return false;
         }

         int var7 = var8;
         long var9 = -3750763034362895579L;

         int var6;
         while(true) {
            var6 = var4;
            if (var7 >= this.len) {
               break;
            }

            char var12 = this.text.charAt(var7);
            if (var12 == var5) {
               var6 = var4 + var7 - var8 + 1;
               break;
            }

            var9 = 1099511628211L * (var9 ^ (long)var12);
            ++var7;
         }

         if (var9 != var1) {
            this.matchStat = -2;
            this.fieldHash = var9;
            return false;
         }

         var4 = this.bp;
         var5 = var6 + 1;
         var4 += var6;
         char var11;
         if (var4 >= this.len) {
            var11 = 26;
         } else {
            var11 = this.text.charAt(var4);
         }

         for(; var11 != ':'; ++var5) {
            if (var11 > ' ' || var11 != ' ' && var11 != '\n' && var11 != '\r' && var11 != '\t' && var11 != '\f' && var11 != '\b') {
               throw new JSONException("match feild error expect ':'");
            }

            var4 = this.bp + var5;
            if (var4 >= this.len) {
               var11 = 26;
            } else {
               var11 = this.text.charAt(var4);
            }
         }

         var5 += this.bp;
         if (var5 >= this.len) {
            var11 = 26;
         } else {
            var11 = this.text.charAt(var5);
         }

         char var3;
         if (var11 == '{') {
            var4 = var5 + 1;
            this.bp = var4;
            if (var4 >= this.len) {
               var3 = 26;
            } else {
               var3 = this.text.charAt(var4);
            }

            this.ch = var3;
            this.token = 12;
         } else if (var11 == '[') {
            var4 = var5 + 1;
            this.bp = var4;
            if (var4 >= this.len) {
               var3 = 26;
            } else {
               var3 = this.text.charAt(var4);
            }

            this.ch = var3;
            this.token = 14;
         } else {
            this.bp = var5;
            if (var5 >= this.len) {
               var3 = 26;
            } else {
               var3 = this.text.charAt(var5);
            }

            this.ch = var3;
            this.nextToken();
         }

         return true;
      }
   }

   public char next() {
      int var2 = this.bp + 1;
      this.bp = var2;
      char var1;
      if (var2 >= this.len) {
         var1 = 26;
      } else {
         var1 = this.text.charAt(var2);
      }

      this.ch = var1;
      return var1;
   }

   public final void nextIdent() {
      while(true) {
         char var1 = this.ch;
         boolean var2;
         if (var1 > ' ' || var1 != ' ' && var1 != '\n' && var1 != '\r' && var1 != '\t' && var1 != '\f' && var1 != '\b') {
            var2 = false;
         } else {
            var2 = true;
         }

         if (!var2) {
            if (var1 != '_' && !Character.isLetter(var1)) {
               this.nextToken();
            } else {
               this.scanIdent();
            }

            return;
         }

         this.next();
      }
   }

   public final void nextToken() {
      this.sp = 0;

      while(true) {
         while(true) {
            int var4 = this.bp;
            this.pos = var4;
            char var3 = this.ch;
            if (var3 != '/') {
               if (var3 == '"') {
                  this.scanString();
                  return;
               }

               if (var3 >= '0' && var3 <= '9' || var3 == '-') {
                  this.scanNumber();
                  return;
               }

               if (var3 == ',') {
                  this.next();
                  this.token = 16;
                  return;
               }

               if (var3 != '\f' && var3 != '\r' && var3 != ' ') {
                  label286: {
                     if (var3 == ':') {
                        this.next();
                        this.token = 17;
                        return;
                     }

                     char var1 = 26;
                     int var2;
                     if (var3 == '[') {
                        var2 = var4 + 1;
                        this.bp = var2;
                        if (var2 < this.len) {
                           var1 = this.text.charAt(var2);
                        }

                        this.ch = var1;
                        this.token = 14;
                        return;
                     }

                     if (var3 == ']') {
                        this.next();
                        this.token = 15;
                        return;
                     }

                     if (var3 == 'f') {
                        if (this.text.startsWith("false", var4)) {
                           var2 = this.bp + 5;
                           this.bp = var2;
                           var1 = this.charAt(var2);
                           this.ch = var1;
                           if (var1 == ' ' || var1 == ',' || var1 == '}' || var1 == ']' || var1 == '\n' || var1 == '\r' || var1 == '\t' || var1 == 26 || var1 == '\f' || var1 == '\b' || var1 == ':') {
                              this.token = 7;
                              return;
                           }
                        }

                        throw new JSONException("scan false error");
                     }

                     if (var3 == 'n') {
                        byte var6;
                        if (this.text.startsWith("null", var4)) {
                           this.bp += 4;
                           var6 = 8;
                        } else if (this.text.startsWith("new", this.bp)) {
                           this.bp += 3;
                           var6 = 9;
                        } else {
                           var6 = 0;
                        }

                        if (var6 != 0) {
                           var1 = this.charAt(this.bp);
                           this.ch = var1;
                           if (var1 == ' ' || var1 == ',' || var1 == '}' || var1 == ']' || var1 == '\n' || var1 == '\r' || var1 == '\t' || var1 == 26 || var1 == '\f' || var1 == '\b') {
                              this.token = var6;
                              return;
                           }
                        }

                        throw new JSONException("scan null/new error");
                     }

                     if (var3 == '{') {
                        var2 = var4 + 1;
                        this.bp = var2;
                        if (var2 < this.len) {
                           var1 = this.text.charAt(var2);
                        }

                        this.ch = var1;
                        this.token = 12;
                        return;
                     }

                     if (var3 == '}') {
                        var2 = var4 + 1;
                        this.bp = var2;
                        if (var2 < this.len) {
                           var1 = this.text.charAt(var2);
                        }

                        this.ch = var1;
                        this.token = 13;
                        return;
                     }

                     if (var3 != 'S' && var3 != 'T') {
                        if (var3 == 't') {
                           if (this.text.startsWith("true", var4)) {
                              var2 = this.bp + 4;
                              this.bp = var2;
                              var1 = this.charAt(var2);
                              this.ch = var1;
                              if (var1 == ' ' || var1 == ',' || var1 == '}' || var1 == ']' || var1 == '\n' || var1 == '\r' || var1 == '\t' || var1 == 26 || var1 == '\f' || var1 == '\b' || var1 == ':') {
                                 this.token = 6;
                                 return;
                              }
                           }

                           throw new JSONException("scan true error");
                        }

                        if (var3 != 'u') {
                           switch (var3) {
                              case '\b':
                              case '\t':
                              case '\n':
                                 break label286;
                              default:
                                 switch (var3) {
                                    case '\'':
                                       this.scanString();
                                       return;
                                    case '(':
                                       this.next();
                                       this.token = 10;
                                       return;
                                    case ')':
                                       this.next();
                                       this.token = 11;
                                       return;
                                    default:
                                       var2 = this.len;
                                       boolean var5;
                                       if (var4 == var2 || var3 == 26 && var4 + 1 == var2) {
                                          var5 = true;
                                       } else {
                                          var5 = false;
                                       }

                                       if (var5) {
                                          if (this.token == 20) {
                                             throw new JSONException("EOF error");
                                          }

                                          this.token = 20;
                                          var2 = this.eofPos;
                                          this.bp = var2;
                                          this.pos = var2;
                                       } else {
                                          if (var3 <= 31 || var3 == 127) {
                                             this.next();
                                             continue;
                                          }

                                          this.token = 1;
                                          this.next();
                                       }

                                       return;
                                 }
                           }
                        }
                     }

                     this.scanIdent();
                     return;
                  }
               }

               this.next();
            } else {
               this.skipComment();
            }
         }
      }
   }

   public final void nextToken(int var1) {
      this.sp = 0;

      while(true) {
         char var3;
         if (var1 != 2) {
            char var2 = 26;
            if (var1 != 4) {
               if (var1 != 12) {
                  label145: {
                     if (var1 == 18) {
                        this.nextIdent();
                        return;
                     }

                     if (var1 != 20) {
                        switch (var1) {
                           case 14:
                              var3 = this.ch;
                              if (var3 == '[') {
                                 this.token = 14;
                                 this.next();
                                 return;
                              }

                              if (var3 == '{') {
                                 this.token = 12;
                                 this.next();
                                 return;
                              }
                              break label145;
                           case 15:
                              if (this.ch == ']') {
                                 this.token = 15;
                                 this.next();
                                 return;
                              }
                              break;
                           case 16:
                              var3 = this.ch;
                              if (var3 == ',') {
                                 this.token = 16;
                                 var1 = this.bp + 1;
                                 this.bp = var1;
                                 if (var1 < this.len) {
                                    var2 = this.text.charAt(var1);
                                 }

                                 this.ch = var2;
                                 return;
                              }

                              if (var3 == '}') {
                                 this.token = 13;
                                 var1 = this.bp + 1;
                                 this.bp = var1;
                                 if (var1 < this.len) {
                                    var2 = this.text.charAt(var1);
                                 }

                                 this.ch = var2;
                                 return;
                              }

                              if (var3 == ']') {
                                 this.token = 15;
                                 var1 = this.bp + 1;
                                 this.bp = var1;
                                 if (var1 < this.len) {
                                    var2 = this.text.charAt(var1);
                                 }

                                 this.ch = var2;
                                 return;
                              }

                              if (var3 == 26) {
                                 this.token = 20;
                                 return;
                              }
                           default:
                              break label145;
                        }
                     }

                     if (this.ch == 26) {
                        this.token = 20;
                        return;
                     }
                  }
               } else {
                  var3 = this.ch;
                  if (var3 == '{') {
                     this.token = 12;
                     var1 = this.bp + 1;
                     this.bp = var1;
                     if (var1 < this.len) {
                        var2 = this.text.charAt(var1);
                     }

                     this.ch = var2;
                     return;
                  }

                  if (var3 == '[') {
                     this.token = 14;
                     var1 = this.bp + 1;
                     this.bp = var1;
                     if (var1 < this.len) {
                        var2 = this.text.charAt(var1);
                     }

                     this.ch = var2;
                     return;
                  }
               }
            } else {
               var3 = this.ch;
               if (var3 == '"') {
                  this.pos = this.bp;
                  this.scanString();
                  return;
               }

               if (var3 >= '0' && var3 <= '9') {
                  this.pos = this.bp;
                  this.scanNumber();
                  return;
               }

               if (var3 == '{') {
                  this.token = 12;
                  var1 = this.bp + 1;
                  this.bp = var1;
                  if (var1 < this.len) {
                     var2 = this.text.charAt(var1);
                  }

                  this.ch = var2;
                  return;
               }
            }
         } else {
            var3 = this.ch;
            if (var3 >= '0' && var3 <= '9') {
               this.pos = this.bp;
               this.scanNumber();
               return;
            }

            if (var3 == '"') {
               this.pos = this.bp;
               this.scanString();
               return;
            }

            if (var3 == '[') {
               this.token = 14;
               this.next();
               return;
            }

            if (var3 == '{') {
               this.token = 12;
               this.next();
               return;
            }
         }

         var3 = this.ch;
         if (var3 != ' ' && var3 != '\n' && var3 != '\r' && var3 != '\t' && var3 != '\f' && var3 != '\b') {
            this.nextToken();
            return;
         }

         this.next();
      }
   }

   public final void nextTokenWithChar(char var1) {
      this.sp = 0;

      while(true) {
         int var2 = this.ch;
         if (var2 == var1) {
            var2 = this.bp + 1;
            this.bp = var2;
            if (var2 >= this.len) {
               var1 = 26;
            } else {
               var1 = this.text.charAt(var2);
            }

            this.ch = var1;
            this.nextToken();
            return;
         }

         if (var2 != 32 && var2 != 10 && var2 != 13 && var2 != 9 && var2 != 12 && var2 != 8) {
            StringBuilder var3 = new StringBuilder();
            var3.append("not match ");
            var3.append(var1);
            var3.append(" - ");
            var3.append(this.ch);
            throw new JSONException(var3.toString());
         }

         this.next();
      }
   }

   public final String numberString() {
      int var2 = this.np;
      int var1 = this.sp;
      char var3 = this.text.charAt(var2 + var1 - 1);
      var2 = this.sp;
      if (var3 != 'L' && var3 != 'S' && var3 != 'B' && var3 != 'F') {
         var1 = var2;
         if (var3 != 'D') {
            return this.subString(this.np, var1);
         }
      }

      var1 = var2 - 1;
      return this.subString(this.np, var1);
   }

   public boolean scanBoolean() {
      boolean var4 = this.text.startsWith("false", this.bp);
      boolean var3 = false;
      int var1 = 1;
      if (var4) {
         var1 = 5;
      } else if (this.text.startsWith("true", this.bp)) {
         var3 = true;
         var1 = 4;
      } else {
         char var2 = this.ch;
         if (var2 == '1') {
            var3 = true;
         } else if (var2 != '0') {
            this.matchStat = -1;
            return false;
         }
      }

      var1 += this.bp;
      this.bp = var1;
      this.ch = this.charAt(var1);
      return var3;
   }

   public boolean scanFieldBoolean(long var1) {
      this.matchStat = 0;
      int var4 = this.matchFieldHash(var1);
      if (var4 == 0) {
         return false;
      } else {
         boolean var7;
         label125: {
            if (this.text.startsWith("false", this.bp + var4)) {
               var4 += 5;
            } else {
               label124: {
                  if (this.text.startsWith("true", this.bp + var4)) {
                     var4 += 4;
                  } else {
                     if (this.text.startsWith("\"false\"", this.bp + var4)) {
                        var4 += 7;
                        break label124;
                     }

                     if (this.text.startsWith("\"true\"", this.bp + var4)) {
                        var4 += 6;
                     } else if (this.text.charAt(this.bp + var4) == '1') {
                        ++var4;
                     } else {
                        if (this.text.charAt(this.bp + var4) == '0') {
                           ++var4;
                           break label124;
                        }

                        if (!this.text.startsWith("\"1\"", this.bp + var4)) {
                           if (!this.text.startsWith("\"0\"", this.bp + var4)) {
                              this.matchStat = -1;
                              return false;
                           }

                           var4 += 3;
                           break label124;
                        }

                        var4 += 3;
                     }
                  }

                  var7 = true;
                  break label125;
               }
            }

            var7 = false;
         }

         int var6 = this.bp;
         int var5 = var4 + 1;
         var6 += var4;
         var4 = this.len;
         char var3 = 26;
         char var9;
         if (var6 >= var4) {
            var9 = 26;
         } else {
            var9 = this.text.charAt(var6);
         }

         for(; var9 != ','; ++var5) {
            if (var9 == '}' || var9 != ' ' && var9 != '\n' && var9 != '\r' && var9 != '\t' && var9 != '\f' && var9 != '\b') {
               if (var9 == '}') {
                  var6 = this.bp;
                  var4 = var5 + 1;
                  char var8 = this.charAt(var6 + var5);
                  if (var8 == ',') {
                     this.token = 16;
                     var4 = this.bp + (var4 - 1);
                     this.bp = var4++;
                     this.bp = var4;
                     if (var4 < this.len) {
                        var3 = this.text.charAt(var4);
                     }

                     this.ch = var3;
                  } else if (var8 == ']') {
                     this.token = 15;
                     var4 = this.bp + (var4 - 1);
                     this.bp = var4++;
                     this.bp = var4;
                     if (var4 < this.len) {
                        var3 = this.text.charAt(var4);
                     }

                     this.ch = var3;
                  } else if (var8 == '}') {
                     this.token = 13;
                     var4 = this.bp + (var4 - 1);
                     this.bp = var4++;
                     this.bp = var4;
                     if (var4 < this.len) {
                        var3 = this.text.charAt(var4);
                     }

                     this.ch = var3;
                  } else {
                     if (var8 != 26) {
                        this.matchStat = -1;
                        return false;
                     }

                     this.token = 20;
                     this.bp += var4 - 1;
                     this.ch = 26;
                  }

                  this.matchStat = 4;
                  return var7;
               } else {
                  this.matchStat = -1;
                  return false;
               }
            }

            var4 = this.bp + var5;
            if (var4 >= this.len) {
               var9 = 26;
            } else {
               var9 = this.text.charAt(var4);
            }
         }

         var4 = this.bp + (var5 - 1);
         this.bp = var4++;
         this.bp = var4;
         if (var4 < this.len) {
            var3 = this.text.charAt(var4);
         }

         this.ch = var3;
         this.matchStat = 3;
         this.token = 16;
         return var7;
      }
   }

   public Date scanFieldDate(long var1) {
      this.matchStat = 0;
      int var5 = this.matchFieldHash(var1);
      if (var5 == 0) {
         return null;
      } else {
         int var7 = this.bp;
         char var4 = this.ch;
         int var6 = var5 + 1;
         int var8 = var5 + var7;
         var5 = this.len;
         char var3 = 26;
         char var11;
         if (var8 >= var5) {
            var11 = 26;
         } else {
            var11 = this.text.charAt(var8);
         }

         Date var10;
         if (var11 == '"') {
            int var9 = this.bp;
            var8 = var9 + var6;
            var5 = var6 + 1;
            var6 += var9;
            if (var6 < this.len) {
               this.text.charAt(var6);
            }

            var6 = this.text.indexOf(34, this.bp + var5);
            if (var6 == -1) {
               throw new JSONException("unclosed str");
            }

            var6 -= var8;
            this.bp = var8;
            if (!this.scanISO8601DateIfMatch(false, var6)) {
               this.bp = var7;
               this.matchStat = -1;
               return null;
            }

            var10 = this.calendar.getTime();
            var5 += var6;
            var6 = var5 + 1;
            var11 = this.charAt(var5 + var7);
            this.bp = var7;
         } else {
            if (var11 < '0' || var11 > '9') {
               this.matchStat = -1;
               return null;
            }

            var1 = (long)(var11 - 48);
            var5 = var6;

            while(true) {
               var8 = this.bp;
               var6 = var5 + 1;
               var5 += var8;
               if (var5 >= this.len) {
                  var11 = 26;
               } else {
                  var11 = this.text.charAt(var5);
               }

               if (var11 < '0' || var11 > '9') {
                  if (var11 == '.') {
                     this.matchStat = -1;
                     return null;
                  }

                  if (var11 == '"') {
                     var5 = this.bp + var6;
                     if (var5 >= this.len) {
                        var11 = 26;
                     } else {
                        var11 = this.text.charAt(var5);
                     }

                     ++var6;
                  }

                  if (var1 < 0L) {
                     this.matchStat = -1;
                     return null;
                  }

                  var10 = new Date(var1);
                  break;
               }

               var1 = var1 * 10L + (long)(var11 - 48);
               var5 = var6;
            }
         }

         if (var11 == ',') {
            var5 = this.bp + (var6 - 1);
            this.bp = var5++;
            this.bp = var5;
            if (var5 < this.len) {
               var3 = this.text.charAt(var5);
            }

            this.ch = var3;
            this.matchStat = 3;
            this.token = 16;
            return var10;
         } else if (var11 == '}') {
            var8 = this.bp;
            var5 = var6 + 1;
            char var12 = this.charAt(var8 + var6);
            if (var12 == ',') {
               this.token = 16;
               var5 = this.bp + (var5 - 1);
               this.bp = var5++;
               this.bp = var5;
               if (var5 < this.len) {
                  var3 = this.text.charAt(var5);
               }

               this.ch = var3;
            } else if (var12 == ']') {
               this.token = 15;
               var5 = this.bp + (var5 - 1);
               this.bp = var5++;
               this.bp = var5;
               if (var5 < this.len) {
                  var3 = this.text.charAt(var5);
               }

               this.ch = var3;
            } else if (var12 == '}') {
               this.token = 13;
               var5 = this.bp + (var5 - 1);
               this.bp = var5++;
               this.bp = var5;
               if (var5 < this.len) {
                  var3 = this.text.charAt(var5);
               }

               this.ch = var3;
            } else {
               if (var12 != 26) {
                  this.bp = var7;
                  this.ch = var4;
                  this.matchStat = -1;
                  return null;
               }

               this.token = 20;
               this.bp += var5 - 1;
               this.ch = 26;
            }

            this.matchStat = 4;
            return var10;
         } else {
            this.bp = var7;
            this.ch = var4;
            this.matchStat = -1;
            return null;
         }
      }
   }

   public final double scanFieldDouble(long var1) {
      this.matchStat = 0;
      int var7 = this.matchFieldHash(var1);
      if (var7 == 0) {
         return 0.0;
      } else {
         int var8 = this.bp;
         int var10 = var7 + 1;
         int var9 = this.charAt(var8 + var7);
         int var11 = this.bp;
         int var19 = var11 + var10 - 1;
         boolean var20;
         if (var9 == 45) {
            var20 = true;
         } else {
            var20 = false;
         }

         var8 = var10;
         if (var20) {
            var9 = this.charAt(var11 + var10);
            var8 = var10 + 1;
         }

         if (var9 >= 48 && var9 <= 57) {
            var10 = var9 - 48;
            var9 = var8;
            var8 = var10;

            while(true) {
               var10 = this.bp;
               var11 = var9 + 1;
               int var12 = this.charAt(var10 + var9);
               if (var12 < 48 || var12 > 57) {
                  boolean var21;
                  if (var12 == 46) {
                     var21 = true;
                  } else {
                     var21 = false;
                  }

                  if (var21) {
                     var9 = this.bp;
                     var10 = var11 + 1;
                     char var24 = this.charAt(var9 + var11);
                     if (var24 < '0' || var24 > '9') {
                        this.matchStat = -1;
                        return 0.0;
                     }

                     var8 = var8 * 10 + (var24 - 48);
                     var9 = 10;

                     while(true) {
                        var12 = this.bp;
                        var11 = var10 + 1;
                        var12 = this.charAt(var12 + var10);
                        if (var12 < 48 || var12 > 57) {
                           break;
                        }

                        var8 = var8 * 10 + (var12 - 48);
                        var9 *= 10;
                        var10 = var11;
                     }
                  } else {
                     var9 = 1;
                  }

                  boolean var23;
                  if (var12 != 101 && var12 != 69) {
                     var23 = false;
                  } else {
                     var23 = true;
                  }

                  boolean var14 = var23;
                  int var15 = var8;
                  char var16 = (char)var12;
                  boolean var17 = var20;
                  int var18 = var9;
                  int var13 = var11;
                  if (var23) {
                     var13 = this.bp;
                     var12 = var11 + 1;
                     char var25 = this.charAt(var13 + var11);
                     char var26;
                     if (var25 != '+' && var25 != '-') {
                        var11 = var12;
                        var26 = var25;
                     } else {
                        var13 = this.bp;
                        var11 = var12 + 1;
                        var26 = this.charAt(var13 + var12);
                     }

                     while(true) {
                        var14 = var23;
                        var15 = var8;
                        var16 = var26;
                        var17 = var20;
                        var18 = var9;
                        var13 = var11;
                        if (var26 < '0') {
                           break;
                        }

                        var14 = var23;
                        var15 = var8;
                        var16 = var26;
                        var17 = var20;
                        var18 = var9;
                        var13 = var11;
                        if (var26 > '9') {
                           break;
                        }

                        var12 = this.bp;
                        var13 = var11 + 1;
                        var26 = this.charAt(var12 + var11);
                        var11 = var13;
                     }
                  }

                  var7 = this.bp + var13 - var19 - 1;
                  double var3;
                  if (!var14 && var7 < 10) {
                     double var5 = (double)var15 / (double)var18;
                     var3 = var5;
                     if (var17) {
                        var3 = -var5;
                     }
                  } else {
                     var3 = Double.parseDouble(this.subString(var19, var7));
                  }

                  if (var16 == ',') {
                     this.bp += var13 - 1;
                     this.next();
                     this.matchStat = 3;
                     this.token = 16;
                     return var3;
                  } else if (var16 == '}') {
                     var8 = this.bp;
                     var7 = var13 + 1;
                     char var22 = this.charAt(var8 + var13);
                     if (var22 == ',') {
                        this.token = 16;
                        this.bp += var7 - 1;
                        this.next();
                     } else if (var22 == ']') {
                        this.token = 15;
                        this.bp += var7 - 1;
                        this.next();
                     } else if (var22 == '}') {
                        this.token = 13;
                        this.bp += var7 - 1;
                        this.next();
                     } else {
                        if (var22 != 26) {
                           this.matchStat = -1;
                           return 0.0;
                        }

                        this.bp += var7 - 1;
                        this.token = 20;
                        this.ch = 26;
                     }

                     this.matchStat = 4;
                     return var3;
                  } else {
                     this.matchStat = -1;
                     return 0.0;
                  }
               }

               var8 = var8 * 10 + (var12 - 48);
               var9 = var11;
            }
         } else {
            this.matchStat = -1;
            return 0.0;
         }
      }
   }

   public final double[] scanFieldDoubleArray(long var1) {
      this.matchStat = 0;
      int var9 = this.matchFieldHash(var1);
      if (var9 == 0) {
         return null;
      } else {
         int var7 = this.bp;
         int var8 = var9 + 1;
         var7 += var9;
         char var24;
         if (var7 >= this.len) {
            var24 = 26;
         } else {
            var24 = this.text.charAt(var7);
         }

         if (var24 != '[') {
            this.matchStat = -1;
            return null;
         } else {
            var7 = this.bp;
            var9 = var8 + 1;
            var7 += var8;
            int var10;
            if (var7 >= this.len) {
               var10 = 26;
            } else {
               var10 = this.text.charAt(var7);
            }

            double[] var22 = new double[16];
            var7 = 0;

            while(true) {
               int var12 = this.bp;
               int var21 = var12 + var9 - 1;
               boolean var25;
               if (var10 == 45) {
                  var25 = true;
               } else {
                  var25 = false;
               }

               int var11 = var10;
               var10 = var9;
               if (var25) {
                  var10 = var12 + var9;
                  char var28;
                  if (var10 >= this.len) {
                     var28 = 26;
                  } else {
                     var28 = this.text.charAt(var10);
                  }

                  ++var9;
                  var11 = var28;
                  var10 = var9;
               }

               if (var11 < 48 || var11 > 57) {
                  this.matchStat = -1;
                  return null;
               }

               var11 -= 48;
               var9 = var10;
               var10 = var11;

               while(true) {
                  var11 = this.bp;
                  int var13 = var9 + 1;
                  var9 += var11;
                  int var14;
                  if (var9 >= this.len) {
                     var14 = 26;
                  } else {
                     var14 = this.text.charAt(var9);
                  }

                  if (var14 < 48 || var14 > 57) {
                     boolean var27;
                     if (var14 == 46) {
                        var27 = true;
                     } else {
                        var27 = false;
                     }

                     char var15;
                     int var16;
                     if (var27) {
                        var9 = this.bp;
                        var11 = var13 + 1;
                        var9 += var13;
                        char var29;
                        if (var9 >= this.len) {
                           var29 = 26;
                        } else {
                           var29 = this.text.charAt(var9);
                        }

                        if (var29 < '0' || var29 > '9') {
                           this.matchStat = -1;
                           return null;
                        }

                        var12 = var10 * 10 + (var29 - 48);
                        byte var31 = 10;
                        var9 = var11;
                        var11 = var31;

                        while(true) {
                           var10 = this.bp;
                           var16 = var9 + 1;
                           var9 += var10;
                           if (var9 >= this.len) {
                              var15 = 26;
                           } else {
                              var15 = this.text.charAt(var9);
                           }

                           var9 = var11;
                           var10 = var12;
                           var14 = var15;
                           var13 = var16;
                           if (var15 < '0') {
                              break;
                           }

                           var9 = var11;
                           var10 = var12;
                           var14 = var15;
                           var13 = var16;
                           if (var15 > '9') {
                              break;
                           }

                           var12 = var12 * 10 + (var15 - 48);
                           var11 *= 10;
                           var9 = var16;
                        }
                     } else {
                        var9 = 1;
                     }

                     boolean var30;
                     if (var14 != 101 && var14 != 69) {
                        var30 = false;
                     } else {
                        var30 = true;
                     }

                     var16 = var9;
                     int var17 = var10;
                     boolean var19 = var30;
                     double[] var23 = var22;
                     int var18 = var7;
                     boolean var20 = var25;
                     var12 = var13;
                     if (var30) {
                        var12 = this.bp;
                        var14 = var13 + 1;
                        var12 += var13;
                        char var32;
                        if (var12 >= this.len) {
                           var32 = 26;
                        } else {
                           var32 = this.text.charAt(var12);
                        }

                        if (var32 != '+' && var32 != '-') {
                           var13 = var14;
                           var15 = var32;
                        } else {
                           var12 = this.bp;
                           var13 = var14 + 1;
                           var12 += var14;
                           if (var12 >= this.len) {
                              var32 = 26;
                           } else {
                              var32 = this.text.charAt(var12);
                           }

                           var15 = var32;
                        }

                        while(true) {
                           var16 = var9;
                           var17 = var10;
                           var14 = var15;
                           var19 = var30;
                           var23 = var22;
                           var18 = var7;
                           var20 = var25;
                           var12 = var13;
                           if (var15 < '0') {
                              break;
                           }

                           var16 = var9;
                           var17 = var10;
                           var14 = var15;
                           var19 = var30;
                           var23 = var22;
                           var18 = var7;
                           var20 = var25;
                           var12 = var13;
                           if (var15 > '9') {
                              break;
                           }

                           var12 = this.bp;
                           var14 = var13 + 1;
                           var12 += var13;
                           if (var12 >= this.len) {
                              var13 = var14;
                              var32 = 26;
                           } else {
                              var32 = this.text.charAt(var12);
                              var13 = var14;
                           }

                           var15 = var32;
                        }
                     }

                     var7 = this.bp + var12 - var21 - 1;
                     double var3;
                     if (!var19 && var7 < 10) {
                        double var5 = (double)var17 / (double)var16;
                        var3 = var5;
                        if (var20) {
                           var3 = -var5;
                        }
                     } else {
                        var3 = Double.parseDouble(this.subString(var21, var7));
                     }

                     var22 = var23;
                     if (var18 >= var23.length) {
                        var22 = new double[var23.length * 3 / 2];
                        System.arraycopy(var23, 0, var22, 0, var18);
                     }

                     var9 = var18 + 1;
                     var22[var18] = var3;
                     char var26;
                     if (var14 == 44) {
                        var7 = this.bp + var12;
                        if (var7 >= this.len) {
                           var24 = 26;
                        } else {
                           var24 = this.text.charAt(var7);
                        }

                        var10 = var12 + 1;
                        var26 = var24;
                        var7 = var10;
                     } else {
                        var26 = (char)var14;
                        var7 = var12;
                        if (var14 == 93) {
                           var7 = this.bp;
                           var8 = var12 + 1;
                           var7 += var12;
                           if (var7 >= this.len) {
                              var24 = 26;
                           } else {
                              var24 = this.text.charAt(var7);
                           }

                           var23 = var22;
                           if (var9 != var22.length) {
                              var23 = new double[var9];
                              System.arraycopy(var22, 0, var23, 0, var9);
                           }

                           if (var24 == ',') {
                              this.bp += var8 - 1;
                              this.next();
                              this.matchStat = 3;
                              this.token = 16;
                              return var23;
                           }

                           if (var24 == '}') {
                              var7 = this.bp;
                              var9 = var8 + 1;
                              var7 += var8;
                              if (var7 >= this.len) {
                                 var24 = 26;
                              } else {
                                 var24 = this.text.charAt(var7);
                              }

                              if (var24 == ',') {
                                 this.token = 16;
                                 this.bp += var9 - 1;
                                 this.next();
                              } else if (var24 == ']') {
                                 this.token = 15;
                                 this.bp += var9 - 1;
                                 this.next();
                              } else if (var24 == '}') {
                                 this.token = 13;
                                 this.bp += var9 - 1;
                                 this.next();
                              } else {
                                 if (var24 != 26) {
                                    this.matchStat = -1;
                                    return null;
                                 }

                                 this.bp += var9 - 1;
                                 this.token = 20;
                                 this.ch = 26;
                              }

                              this.matchStat = 4;
                              return var23;
                           }

                           this.matchStat = -1;
                           return null;
                        }
                     }

                     var10 = var26;
                     var8 = var9;
                     var9 = var7;
                     var7 = var8;
                     break;
                  }

                  var10 = var10 * 10 + (var14 - 48);
                  var9 = var13;
               }
            }
         }
      }
   }

   public final double[][] scanFieldDoubleArray2(long var1) {
      this.matchStat = 0;
      int var7 = this.matchFieldHash(var1);
      double[][] var24;
      if (var7 == 0) {
         var24 = (double[][])null;
         return null;
      } else {
         int var8 = this.bp;
         int var9 = var7 + 1;
         var7 += var8;
         char var28;
         if (var7 >= this.len) {
            var28 = 26;
         } else {
            var28 = this.text.charAt(var7);
         }

         if (var28 != '[') {
            this.matchStat = -1;
            var24 = (double[][])null;
            return null;
         } else {
            var7 = this.bp;
            var8 = var9 + 1;
            var7 += var9;
            if (var7 >= this.len) {
               var28 = 26;
            } else {
               var28 = this.text.charAt(var7);
            }

            var24 = new double[16][];
            int var12 = 0;
            char var30 = var28;

            label247:
            while(true) {
               while(var30 != '[') {
               }

               var7 = this.bp;
               var9 = var8 + 1;
               var7 += var8;
               int var10;
               if (var7 >= this.len) {
                  var10 = 26;
               } else {
                  var10 = this.text.charAt(var7);
               }

               double[] var26 = new double[16];
               var7 = 0;
               double[][] var25 = var24;
               double[] var35 = var26;

               while(true) {
                  int var13 = this.bp;
                  int var23 = var13 + var9 - 1;
                  boolean var29;
                  if (var10 == 45) {
                     var29 = true;
                  } else {
                     var29 = false;
                  }

                  int var11 = var10;
                  var10 = var9;
                  char var32;
                  if (var29) {
                     var10 = var13 + var9;
                     if (var10 >= this.len) {
                        var32 = 26;
                     } else {
                        var32 = this.text.charAt(var10);
                     }

                     ++var9;
                     var11 = var32;
                     var10 = var9;
                  }

                  if (var11 < 48 || var11 > 57) {
                     this.matchStat = -1;
                     var24 = (double[][])null;
                     return null;
                  }

                  var9 = var11 - 48;

                  while(true) {
                     var11 = this.bp;
                     int var14 = var10 + 1;
                     var10 += var11;
                     int var15;
                     if (var10 >= this.len) {
                        var15 = 26;
                     } else {
                        var15 = this.text.charAt(var10);
                     }

                     if (var15 < 48 || var15 > 57) {
                        char var16;
                        int var17;
                        if (var15 == 46) {
                           var10 = this.bp;
                           var11 = var14 + 1;
                           var10 += var14;
                           if (var10 >= this.len) {
                              var32 = 26;
                           } else {
                              var32 = this.text.charAt(var10);
                           }

                           if (var32 < '0' || var32 > '9') {
                              this.matchStat = -1;
                              var24 = (double[][])null;
                              return null;
                           }

                           var10 = var9 * 10 + (var32 - 48);
                           var13 = 10;
                           var9 = var11;
                           var11 = var10;

                           while(true) {
                              var10 = this.bp;
                              var17 = var9 + 1;
                              var9 += var10;
                              if (var9 >= this.len) {
                                 var16 = 26;
                              } else {
                                 var16 = this.text.charAt(var9);
                              }

                              var10 = var13;
                              var9 = var11;
                              var15 = var16;
                              var14 = var17;
                              if (var16 < '0') {
                                 break;
                              }

                              var10 = var13;
                              var9 = var11;
                              var15 = var16;
                              var14 = var17;
                              if (var16 > '9') {
                                 break;
                              }

                              var11 = var11 * 10 + (var16 - 48);
                              var13 *= 10;
                              var9 = var17;
                           }
                        } else {
                           var10 = 1;
                        }

                        boolean var33;
                        if (var15 != 101 && var15 != 69) {
                           var33 = false;
                        } else {
                           var33 = true;
                        }

                        int var19 = var10;
                        int var18 = var9;
                        double[] var27 = var35;
                        double[][] var37 = var25;
                        var17 = var12;
                        boolean var22 = var33;
                        int var20 = var7;
                        boolean var21 = var29;
                        var13 = var14;
                        if (var33) {
                           var13 = this.bp;
                           var15 = var14 + 1;
                           var13 += var14;
                           char var34;
                           if (var13 >= this.len) {
                              var34 = 26;
                           } else {
                              var34 = this.text.charAt(var13);
                           }

                           if (var34 != '+' && var34 != '-') {
                              var14 = var15;
                              var16 = var34;
                           } else {
                              var13 = this.bp;
                              var14 = var15 + 1;
                              var13 += var15;
                              if (var13 >= this.len) {
                                 var34 = 26;
                              } else {
                                 var34 = this.text.charAt(var13);
                              }

                              var16 = var34;
                           }

                           while(true) {
                              var19 = var10;
                              var18 = var9;
                              var15 = var16;
                              var27 = var35;
                              var37 = var25;
                              var17 = var12;
                              var22 = var33;
                              var20 = var7;
                              var21 = var29;
                              var13 = var14;
                              if (var16 < '0') {
                                 break;
                              }

                              var19 = var10;
                              var18 = var9;
                              var15 = var16;
                              var27 = var35;
                              var37 = var25;
                              var17 = var12;
                              var22 = var33;
                              var20 = var7;
                              var21 = var29;
                              var13 = var14;
                              if (var16 > '9') {
                                 break;
                              }

                              var13 = this.bp;
                              var15 = var14 + 1;
                              var13 += var14;
                              if (var13 >= this.len) {
                                 var16 = 26;
                                 var14 = var15;
                              } else {
                                 var34 = this.text.charAt(var13);
                                 var14 = var15;
                                 var16 = var34;
                              }
                           }
                        }

                        var7 = this.bp + var13 - var23 - 1;
                        double var3;
                        if (!var22 && var7 < 10) {
                           double var5 = (double)var18 / (double)var19;
                           var3 = var5;
                           if (var21) {
                              var3 = -var5;
                           }
                        } else {
                           var3 = Double.parseDouble(this.subString(var23, var7));
                        }

                        var35 = var27;
                        if (var20 >= var27.length) {
                           var35 = new double[var27.length * 3 / 2];
                           System.arraycopy(var27, 0, var35, 0, var20);
                        }

                        var8 = var20 + 1;
                        var35[var20] = var3;
                        if (var15 == 44) {
                           var7 = this.bp + var13;
                           if (var7 >= this.len) {
                              var10 = 26;
                           } else {
                              var10 = this.text.charAt(var7);
                           }

                           ++var13;
                        } else {
                           if (var15 == 93) {
                              var7 = this.bp;
                              var9 = var13 + 1;
                              var7 += var13;
                              if (var7 >= this.len) {
                                 var28 = 26;
                              } else {
                                 var28 = this.text.charAt(var7);
                              }

                              double[] var36;
                              if (var8 != var35.length) {
                                 var36 = new double[var8];
                                 System.arraycopy(var35, 0, var36, 0, var8);
                              } else {
                                 var36 = var35;
                              }

                              var24 = var37;
                              if (var17 >= var37.length) {
                                 var24 = new double[var37.length * 3 / 2][];
                                 System.arraycopy(var36, 0, var24, 0, var8);
                              }

                              var12 = var17 + 1;
                              var24[var17] = var36;
                              char var31;
                              if (var28 == ',') {
                                 var7 = this.bp + var9;
                                 if (var7 >= this.len) {
                                    var31 = 26;
                                 } else {
                                    var31 = this.text.charAt(var7);
                                 }

                                 var7 = var9 + 1;
                              } else {
                                 if (var28 == ']') {
                                    var7 = this.bp;
                                    var8 = var9 + 1;
                                    var7 += var9;
                                    if (var7 >= this.len) {
                                       var28 = 26;
                                    } else {
                                       var28 = this.text.charAt(var7);
                                    }

                                    var25 = var24;
                                    if (var12 != var24.length) {
                                       var25 = new double[var12][];
                                       System.arraycopy(var24, 0, var25, 0, var12);
                                    }

                                    if (var28 == ',') {
                                       this.bp += var8 - 1;
                                       this.next();
                                       this.matchStat = 3;
                                       this.token = 16;
                                       return var25;
                                    }

                                    if (var28 == '}') {
                                       var9 = this.bp;
                                       var7 = var8 + 1;
                                       var31 = this.charAt(var9 + var8);
                                       if (var31 == ',') {
                                          this.token = 16;
                                          this.bp += var7 - 1;
                                          this.next();
                                       } else if (var31 == ']') {
                                          this.token = 15;
                                          this.bp += var7 - 1;
                                          this.next();
                                       } else if (var31 == '}') {
                                          this.token = 13;
                                          this.bp += var7 - 1;
                                          this.next();
                                       } else {
                                          if (var31 != 26) {
                                             this.matchStat = -1;
                                             var24 = (double[][])null;
                                             return null;
                                          }

                                          this.bp += var7 - 1;
                                          this.token = 20;
                                          this.ch = 26;
                                       }

                                       this.matchStat = 4;
                                       return var25;
                                    }

                                    this.matchStat = -1;
                                    var24 = (double[][])null;
                                    return null;
                                 }

                                 var31 = var28;
                                 var7 = var9;
                              }

                              var30 = var31;
                              var8 = var7;
                              continue label247;
                           }

                           var10 = var15;
                        }

                        var9 = var13;
                        var7 = var8;
                        var25 = var37;
                        var12 = var17;
                        break;
                     }

                     var9 = var9 * 10 + (var15 - 48);
                     var10 = var14;
                  }
               }
            }
         }
      }
   }

   public final float scanFieldFloat(long var1) {
      boolean var11 = false;
      this.matchStat = 0;
      int var6 = this.matchFieldHash(var1);
      if (var6 == 0) {
         return 0.0F;
      } else {
         int var5 = this.bp;
         int var8 = var6 + 1;
         int var7 = this.charAt(var5 + var6);
         int var9 = this.bp;
         int var17 = var9 + var8 - 1;
         boolean var18;
         if (var7 == 45) {
            var18 = true;
         } else {
            var18 = false;
         }

         var6 = var8;
         if (var18) {
            var7 = this.charAt(var9 + var8);
            var6 = var8 + 1;
         }

         if (var7 >= 48 && var7 <= 57) {
            var8 = var7 - 48;
            var7 = var6;
            var6 = var8;

            while(true) {
               var8 = this.bp;
               var9 = var7 + 1;
               int var10 = this.charAt(var8 + var7);
               if (var10 < 48 || var10 > 57) {
                  boolean var19;
                  if (var10 == 46) {
                     var19 = true;
                  } else {
                     var19 = false;
                  }

                  if (var19) {
                     var7 = this.bp;
                     var8 = var9 + 1;
                     char var22 = this.charAt(var7 + var9);
                     if (var22 < '0' || var22 > '9') {
                        this.matchStat = -1;
                        return 0.0F;
                     }

                     var6 = var6 * 10 + (var22 - 48);
                     var7 = 10;

                     while(true) {
                        var10 = this.bp;
                        var9 = var8 + 1;
                        var10 = this.charAt(var10 + var8);
                        if (var10 < 48 || var10 > 57) {
                           break;
                        }

                        var6 = var6 * 10 + (var10 - 48);
                        var7 *= 10;
                        var8 = var9;
                     }
                  } else {
                     var7 = 1;
                  }

                  boolean var21;
                  label98: {
                     if (var10 != 101) {
                        var21 = var11;
                        if (var10 != 69) {
                           break label98;
                        }
                     }

                     var21 = true;
                  }

                  boolean var12 = var21;
                  int var13 = var6;
                  char var14 = (char)var10;
                  boolean var16 = var18;
                  int var15 = var7;
                  int var23 = var9;
                  if (var21) {
                     var23 = this.bp;
                     var10 = var9 + 1;
                     char var25 = this.charAt(var23 + var9);
                     char var24;
                     if (var25 != '+' && var25 != '-') {
                        var9 = var10;
                        var24 = var25;
                     } else {
                        var23 = this.bp;
                        var9 = var10 + 1;
                        var24 = this.charAt(var23 + var10);
                     }

                     while(true) {
                        var12 = var21;
                        var13 = var6;
                        var14 = var24;
                        var16 = var18;
                        var15 = var7;
                        var23 = var9;
                        if (var24 < '0') {
                           break;
                        }

                        var12 = var21;
                        var13 = var6;
                        var14 = var24;
                        var16 = var18;
                        var15 = var7;
                        var23 = var9;
                        if (var24 > '9') {
                           break;
                        }

                        var10 = this.bp;
                        var23 = var9 + 1;
                        var24 = this.charAt(var10 + var9);
                        var9 = var23;
                     }
                  }

                  var5 = this.bp + var23 - var17 - 1;
                  float var3;
                  if (!var12 && var5 < 10) {
                     float var4 = (float)var13 / (float)var15;
                     var3 = var4;
                     if (var16) {
                        var3 = -var4;
                     }
                  } else {
                     var3 = Float.parseFloat(this.subString(var17, var5));
                  }

                  if (var14 == ',') {
                     this.bp += var23 - 1;
                     this.next();
                     this.matchStat = 3;
                     this.token = 16;
                     return var3;
                  } else if (var14 == '}') {
                     var6 = this.bp;
                     var5 = var23 + 1;
                     char var20 = this.charAt(var6 + var23);
                     if (var20 == ',') {
                        this.token = 16;
                        this.bp += var5 - 1;
                        this.next();
                     } else if (var20 == ']') {
                        this.token = 15;
                        this.bp += var5 - 1;
                        this.next();
                     } else if (var20 == '}') {
                        this.token = 13;
                        this.bp += var5 - 1;
                        this.next();
                     } else {
                        if (var20 != 26) {
                           this.matchStat = -1;
                           return 0.0F;
                        }

                        this.bp += var5 - 1;
                        this.token = 20;
                        this.ch = 26;
                     }

                     this.matchStat = 4;
                     return var3;
                  } else {
                     this.matchStat = -1;
                     return 0.0F;
                  }
               }

               var6 = var6 * 10 + (var10 - 48);
               var7 = var9;
            }
         } else {
            this.matchStat = -1;
            return 0.0F;
         }
      }
   }

   public final float[] scanFieldFloatArray(long var1) {
      this.matchStat = 0;
      int var5 = this.matchFieldHash(var1);
      if (var5 == 0) {
         return null;
      } else {
         int var7 = this.bp;
         int var6 = var5 + 1;
         var5 += var7;
         char var22;
         if (var5 >= this.len) {
            var22 = 26;
         } else {
            var22 = this.text.charAt(var5);
         }

         if (var22 != '[') {
            this.matchStat = -1;
            return null;
         } else {
            var5 = this.bp;
            var7 = var6 + 1;
            var5 += var6;
            int var8;
            if (var5 >= this.len) {
               var8 = 26;
            } else {
               var8 = this.text.charAt(var5);
            }

            float[] var20 = new float[16];
            var5 = 0;

            while(true) {
               int var10 = this.bp;
               int var19 = var10 + var7 - 1;
               boolean var23;
               if (var8 == 45) {
                  var23 = true;
               } else {
                  var23 = false;
               }

               int var9 = var8;
               var8 = var7;
               char var25;
               if (var23) {
                  var8 = var10 + var7;
                  if (var8 >= this.len) {
                     var25 = 26;
                  } else {
                     var25 = this.text.charAt(var8);
                  }

                  ++var7;
                  var9 = var25;
                  var8 = var7;
               }

               if (var9 < 48 || var9 > 57) {
                  this.matchStat = -1;
                  return null;
               }

               var7 = var9 - 48;

               while(true) {
                  var9 = this.bp;
                  int var11 = var8 + 1;
                  var8 += var9;
                  int var12;
                  if (var8 >= this.len) {
                     var12 = 26;
                  } else {
                     var12 = this.text.charAt(var8);
                  }

                  if (var12 < 48 || var12 > 57) {
                     boolean var27;
                     if (var12 == 46) {
                        var27 = true;
                     } else {
                        var27 = false;
                     }

                     char var13;
                     int var14;
                     if (var27) {
                        var8 = this.bp;
                        var9 = var11 + 1;
                        var8 += var11;
                        if (var8 >= this.len) {
                           var25 = 26;
                        } else {
                           var25 = this.text.charAt(var8);
                        }

                        if (var25 < '0' || var25 > '9') {
                           this.matchStat = -1;
                           return null;
                        }

                        var10 = var7 * 10 + (var25 - 48);
                        byte var29 = 10;
                        var7 = var9;
                        var9 = var29;

                        while(true) {
                           var8 = this.bp;
                           var14 = var7 + 1;
                           var7 += var8;
                           if (var7 >= this.len) {
                              var13 = 26;
                           } else {
                              var13 = this.text.charAt(var7);
                           }

                           var8 = var9;
                           var7 = var10;
                           var12 = var13;
                           var11 = var14;
                           if (var13 < '0') {
                              break;
                           }

                           var8 = var9;
                           var7 = var10;
                           var12 = var13;
                           var11 = var14;
                           if (var13 > '9') {
                              break;
                           }

                           var10 = var10 * 10 + (var13 - 48);
                           var9 *= 10;
                           var7 = var14;
                        }
                     } else {
                        var8 = 1;
                     }

                     boolean var26;
                     if (var12 != 101 && var12 != 69) {
                        var26 = false;
                     } else {
                        var26 = true;
                     }

                     int var16 = var8;
                     int var15 = var7;
                     boolean var18 = var26;
                     float[] var21 = var20;
                     var14 = var5;
                     boolean var17 = var23;
                     var10 = var11;
                     if (var26) {
                        var10 = this.bp;
                        var12 = var11 + 1;
                        var10 += var11;
                        char var28;
                        if (var10 >= this.len) {
                           var28 = 26;
                        } else {
                           var28 = this.text.charAt(var10);
                        }

                        if (var28 != '+' && var28 != '-') {
                           var11 = var12;
                           var13 = var28;
                        } else {
                           var10 = this.bp;
                           var11 = var12 + 1;
                           var10 += var12;
                           if (var10 >= this.len) {
                              var28 = 26;
                           } else {
                              var28 = this.text.charAt(var10);
                           }

                           var13 = var28;
                        }

                        while(true) {
                           var16 = var8;
                           var15 = var7;
                           var12 = var13;
                           var18 = var26;
                           var21 = var20;
                           var14 = var5;
                           var17 = var23;
                           var10 = var11;
                           if (var13 < '0') {
                              break;
                           }

                           var16 = var8;
                           var15 = var7;
                           var12 = var13;
                           var18 = var26;
                           var21 = var20;
                           var14 = var5;
                           var17 = var23;
                           var10 = var11;
                           if (var13 > '9') {
                              break;
                           }

                           var10 = this.bp;
                           var12 = var11 + 1;
                           var10 += var11;
                           if (var10 >= this.len) {
                              var11 = var12;
                              var28 = 26;
                           } else {
                              var28 = this.text.charAt(var10);
                              var11 = var12;
                           }

                           var13 = var28;
                        }
                     }

                     var5 = this.bp + var10 - var19 - 1;
                     float var3;
                     if (!var18 && var5 < 10) {
                        float var4 = (float)var15 / (float)var16;
                        var3 = var4;
                        if (var17) {
                           var3 = -var4;
                        }
                     } else {
                        var3 = Float.parseFloat(this.subString(var19, var5));
                     }

                     var20 = var21;
                     if (var14 >= var21.length) {
                        var20 = new float[var21.length * 3 / 2];
                        System.arraycopy(var21, 0, var20, 0, var14);
                     }

                     var7 = var14 + 1;
                     var20[var14] = var3;
                     char var24;
                     if (var12 == 44) {
                        var5 = this.bp + var10;
                        if (var5 >= this.len) {
                           var22 = 26;
                        } else {
                           var22 = this.text.charAt(var5);
                        }

                        var8 = var10 + 1;
                        var24 = var22;
                        var5 = var8;
                     } else {
                        var24 = (char)var12;
                        var5 = var10;
                        if (var12 == 93) {
                           var5 = this.bp;
                           var6 = var10 + 1;
                           var5 += var10;
                           if (var5 >= this.len) {
                              var22 = 26;
                           } else {
                              var22 = this.text.charAt(var5);
                           }

                           var21 = var20;
                           if (var7 != var20.length) {
                              var21 = new float[var7];
                              System.arraycopy(var20, 0, var21, 0, var7);
                           }

                           if (var22 == ',') {
                              this.bp += var6 - 1;
                              this.next();
                              this.matchStat = 3;
                              this.token = 16;
                              return var21;
                           }

                           if (var22 == '}') {
                              var5 = this.bp;
                              var7 = var6 + 1;
                              var5 += var6;
                              if (var5 >= this.len) {
                                 var22 = 26;
                              } else {
                                 var22 = this.text.charAt(var5);
                              }

                              if (var22 == ',') {
                                 this.token = 16;
                                 this.bp += var7 - 1;
                                 this.next();
                              } else if (var22 == ']') {
                                 this.token = 15;
                                 this.bp += var7 - 1;
                                 this.next();
                              } else if (var22 == '}') {
                                 this.token = 13;
                                 this.bp += var7 - 1;
                                 this.next();
                              } else {
                                 if (var22 != 26) {
                                    this.matchStat = -1;
                                    return null;
                                 }

                                 this.bp += var7 - 1;
                                 this.token = 20;
                                 this.ch = 26;
                              }

                              this.matchStat = 4;
                              return var21;
                           }

                           this.matchStat = -1;
                           return null;
                        }
                     }

                     var8 = var24;
                     var6 = var7;
                     var7 = var5;
                     var5 = var6;
                     break;
                  }

                  var7 = var7 * 10 + (var12 - 48);
                  var8 = var11;
               }
            }
         }
      }
   }

   public final float[][] scanFieldFloatArray2(long var1) {
      this.matchStat = 0;
      int var5 = this.matchFieldHash(var1);
      float[][] var22;
      if (var5 == 0) {
         var22 = (float[][])null;
         return null;
      } else {
         int var6 = this.bp;
         int var7 = var5 + 1;
         var5 += var6;
         char var26;
         if (var5 >= this.len) {
            var26 = 26;
         } else {
            var26 = this.text.charAt(var5);
         }

         if (var26 != '[') {
            this.matchStat = -1;
            var22 = (float[][])null;
            return null;
         } else {
            var5 = this.bp;
            var6 = var7 + 1;
            var5 += var7;
            if (var5 >= this.len) {
               var26 = 26;
            } else {
               var26 = this.text.charAt(var5);
            }

            var22 = new float[16][];
            int var10 = 0;
            char var28 = var26;

            label247:
            while(true) {
               while(var28 != '[') {
               }

               var5 = this.bp;
               var7 = var6 + 1;
               var5 += var6;
               int var8;
               if (var5 >= this.len) {
                  var8 = 26;
               } else {
                  var8 = this.text.charAt(var5);
               }

               float[] var24 = new float[16];
               var5 = 0;
               float[][] var23 = var22;
               float[] var34 = var24;

               while(true) {
                  int var11 = this.bp;
                  int var21 = var11 + var7 - 1;
                  boolean var27;
                  if (var8 == 45) {
                     var27 = true;
                  } else {
                     var27 = false;
                  }

                  int var9 = var8;
                  var8 = var7;
                  char var30;
                  if (var27) {
                     var8 = var11 + var7;
                     if (var8 >= this.len) {
                        var30 = 26;
                     } else {
                        var30 = this.text.charAt(var8);
                     }

                     ++var7;
                     var9 = var30;
                     var8 = var7;
                  }

                  if (var9 < 48 || var9 > 57) {
                     this.matchStat = -1;
                     var22 = (float[][])null;
                     return null;
                  }

                  var7 = var9 - 48;

                  while(true) {
                     var9 = this.bp;
                     int var12 = var8 + 1;
                     var8 += var9;
                     int var13;
                     if (var8 >= this.len) {
                        var13 = 26;
                     } else {
                        var13 = this.text.charAt(var8);
                     }

                     if (var13 < 48 || var13 > 57) {
                        char var14;
                        int var15;
                        if (var13 == 46) {
                           var8 = this.bp;
                           var9 = var12 + 1;
                           var8 += var12;
                           if (var8 >= this.len) {
                              var30 = 26;
                           } else {
                              var30 = this.text.charAt(var8);
                           }

                           if (var30 < '0' || var30 > '9') {
                              this.matchStat = -1;
                              var22 = (float[][])null;
                              return null;
                           }

                           var11 = var7 * 10 + (var30 - 48);
                           byte var33 = 10;
                           var7 = var9;
                           var9 = var33;

                           while(true) {
                              var8 = this.bp;
                              var15 = var7 + 1;
                              var7 += var8;
                              if (var7 >= this.len) {
                                 var14 = 26;
                              } else {
                                 var14 = this.text.charAt(var7);
                              }

                              var8 = var9;
                              var7 = var11;
                              var13 = var14;
                              var12 = var15;
                              if (var14 < '0') {
                                 break;
                              }

                              var8 = var9;
                              var7 = var11;
                              var13 = var14;
                              var12 = var15;
                              if (var14 > '9') {
                                 break;
                              }

                              var11 = var11 * 10 + (var14 - 48);
                              var9 *= 10;
                              var7 = var15;
                           }
                        } else {
                           var8 = 1;
                        }

                        boolean var31;
                        if (var13 != 101 && var13 != 69) {
                           var31 = false;
                        } else {
                           var31 = true;
                        }

                        int var18 = var8;
                        int var16 = var7;
                        float[] var25 = var34;
                        float[][] var36 = var23;
                        var15 = var10;
                        boolean var20 = var31;
                        int var17 = var5;
                        boolean var19 = var27;
                        var11 = var12;
                        if (var31) {
                           var11 = this.bp;
                           var13 = var12 + 1;
                           var11 += var12;
                           char var32;
                           if (var11 >= this.len) {
                              var32 = 26;
                           } else {
                              var32 = this.text.charAt(var11);
                           }

                           if (var32 != '+' && var32 != '-') {
                              var12 = var13;
                              var14 = var32;
                           } else {
                              var11 = this.bp;
                              var12 = var13 + 1;
                              var11 += var13;
                              if (var11 >= this.len) {
                                 var32 = 26;
                              } else {
                                 var32 = this.text.charAt(var11);
                              }

                              var14 = var32;
                           }

                           while(true) {
                              var18 = var8;
                              var16 = var7;
                              var13 = var14;
                              var25 = var34;
                              var36 = var23;
                              var15 = var10;
                              var20 = var31;
                              var17 = var5;
                              var19 = var27;
                              var11 = var12;
                              if (var14 < '0') {
                                 break;
                              }

                              var18 = var8;
                              var16 = var7;
                              var13 = var14;
                              var25 = var34;
                              var36 = var23;
                              var15 = var10;
                              var20 = var31;
                              var17 = var5;
                              var19 = var27;
                              var11 = var12;
                              if (var14 > '9') {
                                 break;
                              }

                              var11 = this.bp;
                              var13 = var12 + 1;
                              var11 += var12;
                              if (var11 >= this.len) {
                                 var14 = 26;
                                 var12 = var13;
                              } else {
                                 var32 = this.text.charAt(var11);
                                 var12 = var13;
                                 var14 = var32;
                              }
                           }
                        }

                        var5 = this.bp + var11 - var21 - 1;
                        float var3;
                        if (!var20 && var5 < 10) {
                           float var4 = (float)var16 / (float)var18;
                           var3 = var4;
                           if (var19) {
                              var3 = -var4;
                           }
                        } else {
                           var3 = Float.parseFloat(this.subString(var21, var5));
                        }

                        var34 = var25;
                        if (var17 >= var25.length) {
                           var34 = new float[var25.length * 3 / 2];
                           System.arraycopy(var25, 0, var34, 0, var17);
                        }

                        var6 = var17 + 1;
                        var34[var17] = var3;
                        if (var13 == 44) {
                           var5 = this.bp + var11;
                           if (var5 >= this.len) {
                              var8 = 26;
                           } else {
                              var8 = this.text.charAt(var5);
                           }

                           ++var11;
                        } else {
                           if (var13 == 93) {
                              var5 = this.bp;
                              var7 = var11 + 1;
                              var5 += var11;
                              if (var5 >= this.len) {
                                 var26 = 26;
                              } else {
                                 var26 = this.text.charAt(var5);
                              }

                              float[] var35;
                              if (var6 != var34.length) {
                                 var35 = new float[var6];
                                 System.arraycopy(var34, 0, var35, 0, var6);
                              } else {
                                 var35 = var34;
                              }

                              var22 = var36;
                              if (var15 >= var36.length) {
                                 var22 = new float[var36.length * 3 / 2][];
                                 System.arraycopy(var35, 0, var22, 0, var6);
                              }

                              var10 = var15 + 1;
                              var22[var15] = var35;
                              char var29;
                              if (var26 == ',') {
                                 var5 = this.bp + var7;
                                 if (var5 >= this.len) {
                                    var29 = 26;
                                 } else {
                                    var29 = this.text.charAt(var5);
                                 }

                                 var5 = var7 + 1;
                              } else {
                                 if (var26 == ']') {
                                    var5 = this.bp;
                                    var6 = var7 + 1;
                                    var5 += var7;
                                    if (var5 >= this.len) {
                                       var26 = 26;
                                    } else {
                                       var26 = this.text.charAt(var5);
                                    }

                                    var23 = var22;
                                    if (var10 != var22.length) {
                                       var23 = new float[var10][];
                                       System.arraycopy(var22, 0, var23, 0, var10);
                                    }

                                    if (var26 == ',') {
                                       this.bp += var6 - 1;
                                       this.next();
                                       this.matchStat = 3;
                                       this.token = 16;
                                       return var23;
                                    }

                                    if (var26 == '}') {
                                       var7 = this.bp;
                                       var5 = var6 + 1;
                                       var29 = this.charAt(var7 + var6);
                                       if (var29 == ',') {
                                          this.token = 16;
                                          this.bp += var5 - 1;
                                          this.next();
                                       } else if (var29 == ']') {
                                          this.token = 15;
                                          this.bp += var5 - 1;
                                          this.next();
                                       } else if (var29 == '}') {
                                          this.token = 13;
                                          this.bp += var5 - 1;
                                          this.next();
                                       } else {
                                          if (var29 != 26) {
                                             this.matchStat = -1;
                                             var22 = (float[][])null;
                                             return null;
                                          }

                                          this.bp += var5 - 1;
                                          this.token = 20;
                                          this.ch = 26;
                                       }

                                       this.matchStat = 4;
                                       return var23;
                                    }

                                    this.matchStat = -1;
                                    var22 = (float[][])null;
                                    return null;
                                 }

                                 var29 = var26;
                                 var5 = var7;
                              }

                              var28 = var29;
                              var6 = var5;
                              continue label247;
                           }

                           var8 = var13;
                        }

                        var7 = var11;
                        var5 = var6;
                        var23 = var36;
                        var10 = var15;
                        break;
                     }

                     var7 = var7 * 10 + (var13 - 48);
                     var8 = var12;
                  }
               }
            }
         }
      }
   }

   public int scanFieldInt(long var1) {
      this.matchStat = 0;
      int var5 = this.matchFieldHash(var1);
      if (var5 == 0) {
         return 0;
      } else {
         int var4 = this.bp;
         int var7 = var5 + 1;
         var5 += var4;
         var4 = this.len;
         char var3 = 26;
         char var11;
         if (var5 >= var4) {
            var11 = 26;
         } else {
            var11 = this.text.charAt(var5);
         }

         boolean var6;
         if (var11 == '"') {
            var6 = true;
         } else {
            var6 = false;
         }

         var4 = var7;
         boolean var9 = var6;
         if (var6) {
            var4 = this.bp + var7;
            if (var4 >= this.len) {
               var11 = 26;
            } else {
               var11 = this.text.charAt(var4);
            }

            var4 = var7 + 1;
            var9 = true;
         }

         boolean var8;
         if (var11 == '-') {
            var8 = true;
         } else {
            var8 = false;
         }

         int var12 = var4;
         if (var8) {
            var5 = this.bp + var4;
            if (var5 >= this.len) {
               var11 = 26;
            } else {
               var11 = this.text.charAt(var5);
            }

            var12 = var4 + 1;
         }

         if (var11 >= '0' && var11 <= '9') {
            var4 = var11 - 48;

            while(true) {
               var5 = this.bp;
               int var10 = var12 + 1;
               var5 += var12;
               char var13;
               if (var5 >= this.len) {
                  var13 = 26;
               } else {
                  var13 = this.text.charAt(var5);
               }

               if (var13 < '0' || var13 > '9') {
                  if (var13 == '.') {
                     this.matchStat = -1;
                     return 0;
                  } else {
                     char var14 = var13;
                     var5 = var10;
                     if (var13 == '"') {
                        if (!var9) {
                           this.matchStat = -1;
                           return 0;
                        }

                        var5 = this.bp + var10;
                        if (var5 >= this.len) {
                           var11 = 26;
                        } else {
                           var11 = this.text.charAt(var5);
                        }

                        var7 = var10 + 1;
                        var14 = var11;
                        var5 = var7;
                     }

                     var13 = var14;
                     var12 = var5;
                     if (var4 < 0) {
                        this.matchStat = -1;
                        return 0;
                     } else {
                        while(var13 != ',') {
                           if (var13 > ' ' || var13 != ' ' && var13 != '\n' && var13 != '\r' && var13 != '\t' && var13 != '\f' && var13 != '\b') {
                              if (var13 == '}') {
                                 var7 = this.bp;
                                 var5 = var12 + 1;
                                 var14 = this.charAt(var7 + var12);
                                 if (var14 == ',') {
                                    this.token = 16;
                                    var5 = this.bp + (var5 - 1);
                                    this.bp = var5++;
                                    this.bp = var5;
                                    if (var5 < this.len) {
                                       var3 = this.text.charAt(var5);
                                    }

                                    this.ch = var3;
                                 } else if (var14 == ']') {
                                    this.token = 15;
                                    var5 = this.bp + (var5 - 1);
                                    this.bp = var5++;
                                    this.bp = var5;
                                    if (var5 < this.len) {
                                       var3 = this.text.charAt(var5);
                                    }

                                    this.ch = var3;
                                 } else if (var14 == '}') {
                                    this.token = 13;
                                    var5 = this.bp + (var5 - 1);
                                    this.bp = var5++;
                                    this.bp = var5;
                                    if (var5 < this.len) {
                                       var3 = this.text.charAt(var5);
                                    }

                                    this.ch = var3;
                                 } else {
                                    if (var14 != 26) {
                                       this.matchStat = -1;
                                       return 0;
                                    }

                                    this.token = 20;
                                    this.bp += var5 - 1;
                                    this.ch = 26;
                                 }

                                 this.matchStat = 4;
                                 var5 = var4;
                                 if (var8) {
                                    var5 = -var4;
                                 }

                                 return var5;
                              } else {
                                 this.matchStat = -1;
                                 return 0;
                              }
                           }

                           var5 = this.bp + var12;
                           if (var5 >= this.len) {
                              var11 = 26;
                           } else {
                              var11 = this.text.charAt(var5);
                           }

                           ++var12;
                           var13 = var11;
                        }

                        var5 = this.bp + (var12 - 1);
                        this.bp = var5++;
                        this.bp = var5;
                        if (var5 < this.len) {
                           var3 = this.text.charAt(var5);
                        }

                        this.ch = var3;
                        this.matchStat = 3;
                        this.token = 16;
                        var5 = var4;
                        if (var8) {
                           var5 = -var4;
                        }

                        return var5;
                     }
                  }
               }

               var4 = var4 * 10 + (var13 - 48);
               var12 = var10;
            }
         } else {
            this.matchStat = -1;
            return 0;
         }
      }
   }

   public final int[] scanFieldIntArray(long var1) {
      this.matchStat = 0;
      int var5 = this.matchFieldHash(var1);
      if (var5 == 0) {
         return null;
      } else {
         int var3 = this.bp;
         int var4 = var5 + 1;
         var3 += var5;
         char var12;
         if (var3 >= this.len) {
            var12 = 26;
         } else {
            var12 = this.text.charAt(var3);
         }

         if (var12 != '[') {
            this.matchStat = -1;
            return null;
         } else {
            var5 = this.bp;
            var3 = var4 + 1;
            var4 += var5;
            char var13;
            if (var4 >= this.len) {
               var13 = 26;
            } else {
               var13 = this.text.charAt(var4);
            }

            int[] var10 = new int[16];
            int var6;
            int[] var11;
            if (var13 == ']') {
               var5 = this.bp;
               var4 = var3 + 1;
               var3 += var5;
               if (var3 >= this.len) {
                  var12 = 26;
               } else {
                  var12 = this.text.charAt(var3);
               }

               var6 = 0;
            } else {
               label135: {
                  var5 = 0;
                  var11 = var10;

                  Object var14;
                  while(true) {
                     boolean var8;
                     if (var13 == '-') {
                        var4 = this.bp + var3;
                        if (var4 >= this.len) {
                           var13 = 26;
                        } else {
                           var13 = this.text.charAt(var4);
                        }

                        ++var3;
                        var8 = true;
                     } else {
                        var8 = false;
                     }

                     if (var13 < '0') {
                        var14 = null;
                        break;
                     }

                     if (var13 > '9') {
                        var14 = null;
                        break;
                     }

                     var6 = var13 - 48;
                     var4 = var3;
                     var3 = var6;

                     while(true) {
                        var6 = this.bp;
                        int var7 = var4 + 1;
                        var4 += var6;
                        if (var4 >= this.len) {
                           var13 = 26;
                        } else {
                           var13 = this.text.charAt(var4);
                        }

                        if (var13 < '0' || var13 > '9') {
                           var10 = var11;
                           if (var5 >= var11.length) {
                              var10 = new int[var11.length * 3 / 2];
                              System.arraycopy(var11, 0, var10, 0, var5);
                           }

                           var6 = var5 + 1;
                           int var9 = var3;
                           if (var8) {
                              var9 = -var3;
                           }

                           var10[var5] = var9;
                           if (var13 == ',') {
                              var3 = this.bp + var7;
                              if (var3 >= this.len) {
                                 var12 = 26;
                              } else {
                                 var12 = this.text.charAt(var3);
                              }

                              var5 = var7 + 1;
                              var13 = var12;
                              var3 = var5;
                           } else {
                              if (var13 == ']') {
                                 var3 = this.bp;
                                 var4 = var7 + 1;
                                 var3 += var7;
                                 if (var3 >= this.len) {
                                    var12 = 26;
                                 } else {
                                    var12 = this.text.charAt(var3);
                                 }
                                 break label135;
                              }

                              var3 = var7;
                           }

                           var5 = var6;
                           var11 = var10;
                           break;
                        }

                        var3 = var3 * 10 + (var13 - 48);
                        var4 = var7;
                     }
                  }

                  this.matchStat = -1;
                  return (int[])var14;
               }
            }

            var11 = var10;
            if (var6 != var10.length) {
               var11 = new int[var6];
               System.arraycopy(var10, 0, var11, 0, var6);
            }

            if (var12 == ',') {
               this.bp += var4 - 1;
               this.next();
               this.matchStat = 3;
               this.token = 16;
               return var11;
            } else if (var12 == '}') {
               var5 = this.bp;
               var3 = var4 + 1;
               var13 = this.charAt(var5 + var4);
               if (var13 == ',') {
                  this.token = 16;
                  this.bp += var3 - 1;
                  this.next();
               } else if (var13 == ']') {
                  this.token = 15;
                  this.bp += var3 - 1;
                  this.next();
               } else if (var13 == '}') {
                  this.token = 13;
                  this.bp += var3 - 1;
                  this.next();
               } else {
                  if (var13 != 26) {
                     this.matchStat = -1;
                     return null;
                  }

                  this.bp += var3 - 1;
                  this.token = 20;
                  this.ch = 26;
               }

               this.matchStat = 4;
               return var11;
            } else {
               this.matchStat = -1;
               return null;
            }
         }
      }
   }

   public long scanFieldLong(long var1) {
      boolean var7 = false;
      this.matchStat = 0;
      int var5 = this.matchFieldHash(var1);
      if (var5 == 0) {
         return 0L;
      } else {
         int var4 = this.bp;
         int var6 = var5 + 1;
         var4 += var5;
         char var12;
         if (var4 >= this.len) {
            var12 = 26;
         } else {
            var12 = this.text.charAt(var4);
         }

         boolean var8;
         if (var12 == '"') {
            var8 = true;
         } else {
            var8 = false;
         }

         var4 = var6;
         if (var8) {
            var4 = this.bp + var6;
            if (var4 >= this.len) {
               var12 = 26;
            } else {
               var12 = this.text.charAt(var4);
            }

            var4 = var6 + 1;
         }

         if (var12 == '-') {
            var7 = true;
         }

         char var13 = var12;
         var5 = var4;
         if (var7) {
            var5 = this.bp + var4;
            if (var5 >= this.len) {
               var13 = 26;
            } else {
               var13 = this.text.charAt(var5);
            }

            var5 = var4 + 1;
         }

         if (var13 >= '0' && var13 <= '9') {
            var1 = (long)(var13 - 48);
            var4 = var5;

            while(true) {
               var6 = this.bp;
               var5 = var4 + 1;
               var4 += var6;
               char var14;
               if (var4 >= this.len) {
                  var14 = 26;
               } else {
                  var14 = this.text.charAt(var4);
               }

               if (var14 < '0' || var14 > '9') {
                  if (var14 == '.') {
                     this.matchStat = -1;
                     return 0L;
                  } else {
                     char var9 = var14;
                     var6 = var5;
                     if (var14 == '"') {
                        if (!var8) {
                           this.matchStat = -1;
                           return 0L;
                        }

                        var4 = this.bp + var5;
                        if (var4 >= this.len) {
                           var14 = 26;
                        } else {
                           var14 = this.text.charAt(var4);
                        }

                        var6 = var5 + 1;
                        var9 = var14;
                     }

                     if (var1 < 0L) {
                        this.matchStat = -1;
                        return 0L;
                     } else {
                        char var3;
                        long var10;
                        if (var9 == ',') {
                           var4 = this.bp + (var6 - 1);
                           this.bp = var4++;
                           this.bp = var4;
                           if (var4 >= this.len) {
                              var3 = 26;
                           } else {
                              var3 = this.text.charAt(var4);
                           }

                           this.ch = var3;
                           this.matchStat = 3;
                           this.token = 16;
                           var10 = var1;
                           if (var7) {
                              var10 = -var1;
                           }

                           return var10;
                        } else if (var9 == '}') {
                           var5 = this.bp;
                           var4 = var6 + 1;
                           var12 = this.charAt(var5 + var6);
                           if (var12 == ',') {
                              this.token = 16;
                              var4 = this.bp + (var4 - 1);
                              this.bp = var4++;
                              this.bp = var4;
                              if (var4 >= this.len) {
                                 var3 = 26;
                              } else {
                                 var3 = this.text.charAt(var4);
                              }

                              this.ch = var3;
                           } else if (var12 == ']') {
                              this.token = 15;
                              var4 = this.bp + (var4 - 1);
                              this.bp = var4++;
                              this.bp = var4;
                              if (var4 >= this.len) {
                                 var3 = 26;
                              } else {
                                 var3 = this.text.charAt(var4);
                              }

                              this.ch = var3;
                           } else if (var12 == '}') {
                              this.token = 13;
                              var4 = this.bp + (var4 - 1);
                              this.bp = var4++;
                              this.bp = var4;
                              if (var4 >= this.len) {
                                 var3 = 26;
                              } else {
                                 var3 = this.text.charAt(var4);
                              }

                              this.ch = var3;
                           } else {
                              if (var12 != 26) {
                                 this.matchStat = -1;
                                 return 0L;
                              }

                              this.token = 20;
                              this.bp += var4 - 1;
                              this.ch = 26;
                           }

                           this.matchStat = 4;
                           var10 = var1;
                           if (var7) {
                              var10 = -var1;
                           }

                           return var10;
                        } else {
                           this.matchStat = -1;
                           return 0L;
                        }
                     }
                  }
               }

               var1 = var1 * 10L + (long)(var14 - 48);
               var4 = var5;
            }
         } else {
            this.matchStat = -1;
            return 0L;
         }
      }
   }

   public String scanFieldString(long var1) {
      this.matchStat = 0;
      int var5 = this.matchFieldHash(var1);
      if (var5 == 0) {
         return null;
      } else {
         int var4 = this.bp;
         int var8 = var5 + 1;
         var4 += var5;
         StringBuilder var10;
         if (var4 < this.len) {
            if (this.text.charAt(var4) != '"') {
               this.matchStat = -1;
               return this.stringDefaultValue;
            } else {
               int var9 = this.bp + var8;
               var4 = this.text.indexOf(34, var9);
               if (var4 != -1) {
                  String var11;
                  if (V6) {
                     var11 = this.text.substring(var9, var4);
                  } else {
                     var5 = var4 - var9;
                     var11 = new String(this.sub_chars(this.bp + var8, var5), 0, var5);
                  }

                  String var15 = var11;
                  var5 = var4;
                  if (var11.indexOf(92) != -1) {
                     boolean var14 = false;

                     while(true) {
                        int var6 = var4 - 1;

                        int var7;
                        for(var7 = 0; var6 >= 0 && this.text.charAt(var6) == '\\'; var14 = true) {
                           ++var7;
                           --var6;
                        }

                        if (var7 % 2 == 0) {
                           var6 = var4 - var9;
                           char[] var12 = this.sub_chars(this.bp + var8, var6);
                           if (var14) {
                              var15 = readString(var12, var6);
                              var5 = var4;
                           } else {
                              var11 = new String(var12, 0, var6);
                              var15 = var11;
                              var5 = var4;
                              if (var11.indexOf(92) != -1) {
                                 var15 = readString(var12, var6);
                                 var5 = var4;
                              }
                           }
                           break;
                        }

                        var4 = this.text.indexOf(34, var4 + 1);
                     }
                  }

                  ++var5;
                  var4 = this.len;
                  char var3 = 26;
                  char var13;
                  if (var5 >= var4) {
                     var13 = 26;
                  } else {
                     var13 = this.text.charAt(var5);
                  }

                  if (var13 == ',') {
                     this.bp = var5;
                     var4 = var5 + 1;
                     this.bp = var4;
                     if (var4 < this.len) {
                        var3 = this.text.charAt(var4);
                     }

                     this.ch = var3;
                     this.matchStat = 3;
                     this.token = 16;
                     return var15;
                  } else if (var13 == '}') {
                     ++var5;
                     if (var5 >= this.len) {
                        var13 = 26;
                     } else {
                        var13 = this.text.charAt(var5);
                     }

                     if (var13 == ',') {
                        this.token = 16;
                        this.bp = var5;
                        this.next();
                     } else if (var13 == ']') {
                        this.token = 15;
                        this.bp = var5;
                        this.next();
                     } else if (var13 == '}') {
                        this.token = 13;
                        this.bp = var5;
                        this.next();
                     } else {
                        if (var13 != 26) {
                           this.matchStat = -1;
                           return this.stringDefaultValue;
                        }

                        this.token = 20;
                        this.bp = var5;
                        this.ch = 26;
                     }

                     this.matchStat = 4;
                     return var15;
                  } else {
                     this.matchStat = -1;
                     return this.stringDefaultValue;
                  }
               } else {
                  var10 = new StringBuilder();
                  var10.append("unclosed str, ");
                  var10.append(this.info());
                  throw new JSONException(var10.toString());
               }
            }
         } else {
            var10 = new StringBuilder();
            var10.append("unclosed str, ");
            var10.append(this.info());
            throw new JSONException(var10.toString());
         }
      }
   }

   public long scanFieldSymbol(long var1) {
      this.matchStat = 0;
      int var4 = this.matchFieldHash(var1);
      if (var4 == 0) {
         return 0L;
      } else {
         int var6 = this.bp;
         int var5 = var4 + 1;
         var4 += var6;
         var6 = this.len;
         char var3 = 26;
         char var7;
         if (var4 >= var6) {
            var7 = 26;
         } else {
            var7 = this.text.charAt(var4);
         }

         if (var7 != '"') {
            this.matchStat = -1;
            return 0L;
         } else {
            var1 = -3750763034362895579L;
            var4 = var5;

            while(true) {
               var6 = this.bp;
               var5 = var4 + 1;
               var4 += var6;
               if (var4 >= this.len) {
                  var7 = 26;
               } else {
                  var7 = this.text.charAt(var4);
               }

               if (var7 == '"') {
                  var4 = this.bp;
                  var6 = var5 + 1;
                  var4 += var5;
                  if (var4 >= this.len) {
                     var7 = 26;
                  } else {
                     var7 = this.text.charAt(var4);
                  }

                  if (var7 == ',') {
                     var4 = this.bp + (var6 - 1);
                     this.bp = var4++;
                     this.bp = var4;
                     if (var4 < this.len) {
                        var3 = this.text.charAt(var4);
                     }

                     this.ch = var3;
                     this.matchStat = 3;
                     return var1;
                  }

                  if (var7 == '}') {
                     var4 = this.bp;
                     var5 = var6 + 1;
                     var4 += var6;
                     if (var4 >= this.len) {
                        var7 = 26;
                     } else {
                        var7 = this.text.charAt(var4);
                     }

                     if (var7 == ',') {
                        this.token = 16;
                        this.bp += var5 - 1;
                        this.next();
                     } else if (var7 == ']') {
                        this.token = 15;
                        this.bp += var5 - 1;
                        this.next();
                     } else if (var7 == '}') {
                        this.token = 13;
                        this.bp += var5 - 1;
                        this.next();
                     } else {
                        if (var7 != 26) {
                           this.matchStat = -1;
                           return 0L;
                        }

                        this.token = 20;
                        this.bp += var5 - 1;
                        this.ch = 26;
                     }

                     this.matchStat = 4;
                     return var1;
                  }

                  this.matchStat = -1;
                  return 0L;
               }

               var1 = (var1 ^ (long)var7) * 1099511628211L;
               if (var7 == '\\') {
                  this.matchStat = -1;
                  return 0L;
               }

               var4 = var5;
            }
         }
      }
   }

   public boolean scanISO8601DateIfMatch(boolean var1) {
      return this.scanISO8601DateIfMatch(var1, this.len - this.bp);
   }

   public boolean scanISO8601DateIfMatch(boolean var1, int var2) {
      int var15;
      int var16;
      int var17;
      int var18;
      char var19;
      if (!var1 && var2 > 13) {
         char var21 = this.charAt(this.bp);
         char var20 = this.charAt(this.bp + 1);
         var17 = this.charAt(this.bp + 2);
         var16 = this.charAt(this.bp + 3);
         var15 = this.charAt(this.bp + 4);
         var18 = this.charAt(this.bp + 5);
         var19 = this.charAt(this.bp + var2 - 1);
         char var22 = this.charAt(this.bp + var2 - 2);
         if (var21 == '/' && var20 == 'D' && var17 == 97 && var16 == 116 && var15 == 101 && var18 == 40 && var19 == '/' && var22 == ')') {
            var16 = -1;

            for(var15 = 6; var15 < var2; var16 = var17) {
               char var33 = this.charAt(this.bp + var15);
               if (var33 == '+') {
                  var17 = var15;
               } else {
                  if (var33 < '0') {
                     break;
                  }

                  var17 = var16;
                  if (var33 > '9') {
                     break;
                  }
               }

               ++var15;
            }

            if (var16 == -1) {
               return false;
            }

            var2 = this.bp + 6;
            long var23 = Long.parseLong(this.subString(var2, var16 - var2));
            Calendar var35 = Calendar.getInstance(this.timeZone, this.locale);
            this.calendar = var35;
            var35.setTimeInMillis(var23);
            this.token = 5;
            return true;
         }
      }

      char var3;
      char var4;
      char var5;
      char var6;
      char var7;
      char var8;
      char var9;
      char var10;
      char var11;
      char var12;
      char var13;
      char var26;
      char var29;
      if (var2 != 8 && var2 != 14) {
         label478: {
            if (var2 == 16) {
               var15 = this.charAt(this.bp + 10);
               if (var15 == 84 || var15 == 32) {
                  break label478;
               }
            }

            if (var2 != 17 || this.charAt(this.bp + 6) == '-') {
               if (var2 < 9) {
                  return false;
               } else {
                  byte var28;
                  label509: {
                     var9 = this.charAt(this.bp);
                     var8 = this.charAt(this.bp + 1);
                     var12 = this.charAt(this.bp + 2);
                     var3 = this.charAt(this.bp + 3);
                     var13 = this.charAt(this.bp + 4);
                     var10 = this.charAt(this.bp + 5);
                     var6 = var10;
                     var7 = this.charAt(this.bp + 6);
                     var5 = this.charAt(this.bp + 7);
                     var4 = this.charAt(this.bp + 8);
                     var11 = this.charAt(this.bp + 9);
                     if ((var13 != '-' || var5 != '-') && (var13 != '/' || var5 != '/')) {
                        label510: {
                           if (var13 == '-' && var7 == '-') {
                              if (var4 == ' ') {
                                 var7 = var10;
                                 var4 = var5;
                                 var5 = '0';
                                 var6 = '0';
                                 var28 = 8;
                                 var10 = var12;
                              } else {
                                 var7 = var10;
                                 var6 = '0';
                                 var28 = 9;
                                 var10 = var12;
                              }
                              break label509;
                           }

                           if (var12 == '.' && var10 == '.' || var12 == '-' && var10 == '-') {
                              var6 = var3;
                              var10 = var4;
                              var12 = var9;
                              var4 = var8;
                              var9 = var7;
                              var28 = 10;
                              var7 = var13;
                              var3 = var11;
                              var8 = var5;
                              var5 = var12;
                              break label509;
                           }

                           if (var13 != 24180 && var13 != '년') {
                              return false;
                           }

                           if (var5 != 26376 && var5 != '월') {
                              if (var7 != 26376 && var7 != '월') {
                                 return false;
                              }

                              if (var4 != 26085 && var4 != '일') {
                                 if (var11 != 26085 && var11 != '일') {
                                    return false;
                                 }
                              } else {
                                 var4 = var5;
                                 var5 = '0';
                              }

                              var7 = var10;
                              var6 = '0';
                           } else {
                              if (var11 != 26085 && var11 != '일') {
                                 if (this.charAt(this.bp + 10) != 26085 && this.charAt(this.bp + 10) != '일') {
                                    return false;
                                 }

                                 var28 = 11;
                                 break label510;
                              }

                              var5 = '0';
                           }

                           var28 = 10;
                           var10 = var12;
                           break label509;
                        }
                     } else {
                        var28 = 10;
                     }

                     var5 = var4;
                     var4 = var11;
                     var10 = var12;
                  }

                  if (!checkDate(var9, var8, var10, var3, var6, var7, var5, var4)) {
                     return false;
                  } else {
                     this.setCalendar(var9, var8, var10, var3, var6, var7, var5, var4);
                     var3 = this.charAt(this.bp + var28);
                     if (var3 != 'T' && (var3 != ' ' || var1)) {
                        if (var3 != '"' && var3 != 26 && var3 != 26085 && var3 != '일') {
                           if (var3 != '+' && var3 != '-') {
                              return false;
                           } else if (this.len == var28 + 6 && this.charAt(this.bp + var28 + 3) == ':' && this.charAt(this.bp + var28 + 4) == '0' && this.charAt(this.bp + var28 + 5) == '0') {
                              this.setTime('0', '0', '0', '0', '0', '0');
                              this.calendar.set(14, 0);
                              this.setTimeZone(var3, this.charAt(this.bp + var28 + 1), this.charAt(this.bp + var28 + 2));
                              return true;
                           } else {
                              return false;
                           }
                        } else {
                           this.calendar.set(11, 0);
                           this.calendar.set(12, 0);
                           this.calendar.set(13, 0);
                           this.calendar.set(14, 0);
                           var2 = this.bp + var28;
                           this.bp = var2;
                           this.ch = this.charAt(var2);
                           this.token = 5;
                           return true;
                        }
                     } else {
                        var17 = var28 + 9;
                        if (var2 < var17) {
                           return false;
                        } else if (this.charAt(this.bp + var28 + 3) != ':') {
                           return false;
                        } else if (this.charAt(this.bp + var28 + 6) != ':') {
                           return false;
                        } else {
                           var4 = this.charAt(this.bp + var28 + 1);
                           var3 = this.charAt(this.bp + var28 + 2);
                           var5 = this.charAt(this.bp + var28 + 4);
                           var6 = this.charAt(this.bp + var28 + 5);
                           var8 = this.charAt(this.bp + var28 + 7);
                           var7 = this.charAt(this.bp + var28 + 8);
                           if (!checkTime(var4, var3, var5, var6, var8, var7)) {
                              return false;
                           } else {
                              this.setTime(var4, var3, var5, var6, var8, var7);
                              var16 = this.charAt(this.bp + var28 + 9);
                              String[] var25;
                              TimeZone var34;
                              if (var16 == 46) {
                                 var17 = var28 + 11;
                                 if (var2 < var17) {
                                    return false;
                                 } else {
                                    byte var27;
                                    byte var30;
                                    label494: {
                                       var16 = this.charAt(this.bp + var28 + 10);
                                       if (var16 >= 48 && var16 <= 57) {
                                          label313: {
                                             var16 -= 48;
                                             if (var2 > var17) {
                                                var26 = this.charAt(this.bp + var28 + 11);
                                                if (var26 >= '0' && var26 <= '9') {
                                                   var2 = var16 * 10 + (var26 - 48);
                                                   var29 = 2;
                                                   break label313;
                                                }
                                             }

                                             var30 = 1;
                                             var2 = var16;
                                             var29 = (char)var30;
                                          }

                                          var30 = (byte)var29;
                                          var18 = var2;
                                          if (var29 == 2) {
                                             var19 = this.charAt(this.bp + var28 + 12);
                                             var30 = (byte)var29;
                                             var18 = var2;
                                             if (var19 >= '0') {
                                                var30 = (byte)var29;
                                                var18 = var2;
                                                if (var19 <= '9') {
                                                   var18 = var2 * 10 + (var19 - 48);
                                                   var30 = 3;
                                                }
                                             }
                                          }

                                          this.calendar.set(14, var18);
                                          var4 = this.charAt(this.bp + var28 + 10 + var30);
                                          if (var4 != '+' && var4 != '-') {
                                             if (var4 == 'Z') {
                                                if (this.calendar.getTimeZone().getRawOffset() != 0) {
                                                   var25 = TimeZone.getAvailableIDs(0);
                                                   if (var25.length > 0) {
                                                      var34 = TimeZone.getTimeZone(var25[0]);
                                                      this.calendar.setTimeZone(var34);
                                                   }
                                                }

                                                var27 = 1;
                                             } else {
                                                var27 = 0;
                                             }
                                             break label494;
                                          }

                                          var3 = this.charAt(this.bp + var28 + 10 + var30 + 1);
                                          if (var3 >= '0' && var3 <= '1') {
                                             var5 = this.charAt(this.bp + var28 + 10 + var30 + 2);
                                             if (var5 >= '0' && var5 <= '9') {
                                                var26 = this.charAt(this.bp + var28 + 10 + var30 + 3);
                                                if (var26 == ':') {
                                                   if (this.charAt(this.bp + var28 + 10 + var30 + 4) != '0') {
                                                      return false;
                                                   }

                                                   if (this.charAt(this.bp + var28 + 10 + var30 + 5) != '0') {
                                                      return false;
                                                   }

                                                   var27 = 6;
                                                } else if (var26 == '0') {
                                                   if (this.charAt(this.bp + var28 + 10 + var30 + 4) != '0') {
                                                      return false;
                                                   }

                                                   var27 = 5;
                                                } else {
                                                   var27 = 3;
                                                }

                                                this.setTimeZone(var4, var3, var5);
                                                break label494;
                                             }
                                          }
                                       }

                                       return false;
                                    }

                                    var16 = this.bp;
                                    var2 = var28 + 10 + var30 + var27;
                                    var15 = this.charAt(var16 + var2);
                                    if (var15 != 26 && var15 != 34) {
                                       return false;
                                    } else {
                                       var2 += this.bp;
                                       this.bp = var2;
                                       this.ch = this.charAt(var2);
                                       this.token = 5;
                                       return true;
                                    }
                                 }
                              } else {
                                 this.calendar.set(14, 0);
                                 var2 = this.bp + var17;
                                 this.bp = var2;
                                 this.ch = this.charAt(var2);
                                 this.token = 5;
                                 if (var16 == 90 && this.calendar.getTimeZone().getRawOffset() != 0) {
                                    var25 = TimeZone.getAvailableIDs(0);
                                    if (var25.length > 0) {
                                       var34 = TimeZone.getTimeZone(var25[0]);
                                       this.calendar.setTimeZone(var34);
                                    }
                                 }

                                 return true;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      if (var1) {
         return false;
      } else {
         var11 = this.charAt(this.bp);
         var12 = this.charAt(this.bp + 1);
         var10 = this.charAt(this.bp + 2);
         var9 = this.charAt(this.bp + 3);
         var6 = this.charAt(this.bp + 4);
         var4 = this.charAt(this.bp + 5);
         var5 = this.charAt(this.bp + 6);
         var7 = this.charAt(this.bp + 7);
         var3 = this.charAt(this.bp + 8);
         boolean var32;
         if (var6 == '-' && var7 == '-') {
            var32 = true;
         } else {
            var32 = false;
         }

         boolean var31;
         if (var32 && var2 == 16) {
            var31 = true;
         } else {
            var31 = false;
         }

         if (var32 && var2 == 17) {
            var32 = true;
         } else {
            var32 = false;
         }

         if (!var32 && !var31) {
            var8 = var4;
            var4 = var6;
            var6 = var5;
         } else {
            var7 = this.charAt(this.bp + 9);
            var6 = var3;
            var8 = var5;
         }

         if (!checkDate(var11, var12, var10, var9, var4, var8, var6, var7)) {
            return false;
         } else {
            this.setCalendar(var11, var12, var10, var9, var4, var8, var6, var7);
            if (var2 == 8) {
               var16 = 0;
               var15 = 0;
               var17 = 0;
               var2 = 0;
            } else {
               label508: {
                  var13 = this.charAt(this.bp + 9);
                  var12 = this.charAt(this.bp + 10);
                  var9 = this.charAt(this.bp + 11);
                  var5 = this.charAt(this.bp + 12);
                  char var14 = this.charAt(this.bp + 13);
                  if (!var32 || var12 != 'T' || var14 != ':' || this.charAt(this.bp + 16) != 'Z') {
                     var11 = var13;
                     var10 = var12;
                     var8 = var9;
                     var7 = var14;
                     var6 = var5;
                     var4 = var3;
                     if (!var31) {
                        break label508;
                     }

                     if (var12 != ' ') {
                        var11 = var13;
                        var10 = var12;
                        var8 = var9;
                        var7 = var14;
                        var6 = var5;
                        var4 = var3;
                        if (var12 != 'T') {
                           break label508;
                        }
                     }

                     var11 = var13;
                     var10 = var12;
                     var8 = var9;
                     var7 = var14;
                     var6 = var5;
                     var4 = var3;
                     if (var14 != ':') {
                        break label508;
                     }
                  }

                  var10 = this.charAt(this.bp + 14);
                  var8 = this.charAt(this.bp + 15);
                  var4 = var9;
                  var7 = '0';
                  var6 = '0';
                  var11 = var5;
               }

               if (!checkTime(var4, var11, var10, var8, var6, var7)) {
                  return false;
               }

               if (var2 == 17 && !var32) {
                  var15 = this.charAt(this.bp + 14);
                  var26 = this.charAt(this.bp + 15);
                  var29 = this.charAt(this.bp + 16);
                  if (var15 < 48 || var15 > 57) {
                     return false;
                  }

                  if (var26 < '0' || var26 > '9') {
                     return false;
                  }

                  if (var29 < '0' || var29 > '9') {
                     return false;
                  }

                  var2 = (var15 - 48) * 100 + (var26 - 48) * 10 + (var29 - 48);
               } else {
                  var2 = 0;
               }

               var15 = (var10 - 48) * 10 + (var8 - 48);
               var17 = (var6 - 48) * 10 + (var7 - 48);
               var18 = var11 - 48 + (var4 - 48) * 10;
               var16 = var2;
               var2 = var18;
            }

            this.calendar.set(11, var2);
            this.calendar.set(12, var15);
            this.calendar.set(13, var17);
            this.calendar.set(14, var16);
            this.token = 5;
            return true;
         }
      }
   }

   public final long scanLongValue() {
      boolean var2 = false;
      this.np = 0;
      long var6;
      StringBuilder var10;
      if (this.ch == '-') {
         this.np = 0 + 1;
         int var11 = this.bp + 1;
         this.bp = var11;
         if (var11 >= this.len) {
            var10 = new StringBuilder();
            var10.append("syntax error, ");
            var10.append(this.info());
            throw new JSONException(var10.toString());
         }

         this.ch = this.text.charAt(var11);
         var6 = Long.MIN_VALUE;
         var2 = true;
      } else {
         var6 = -9223372036854775807L;
      }

      long var4 = 0L;

      while(true) {
         int var3 = this.ch;
         if (var3 < 48 || var3 > 57) {
            var6 = var4;
            if (!var2) {
               var6 = -var4;
            }

            return var6;
         }

         if (var4 < -922337203685477580L) {
            var10 = new StringBuilder();
            var10.append("error long value, ");
            var10.append(var4);
            var10.append(", ");
            var10.append(this.info());
            throw new JSONException(var10.toString());
         }

         long var8 = var4 * 10L;
         var4 = (long)(var3 - 48);
         if (var8 < var6 + var4) {
            var10 = new StringBuilder();
            var10.append("error long value, ");
            var10.append(var8);
            var10.append(", ");
            var10.append(this.info());
            throw new JSONException(var10.toString());
         }

         var4 = var8 - var4;
         ++this.np;
         var3 = this.bp + 1;
         this.bp = var3;
         char var1;
         if (var3 >= this.len) {
            var1 = 26;
         } else {
            var1 = this.text.charAt(var3);
         }

         this.ch = var1;
      }
   }

   public final void scanNumber() {
      int var2 = this.bp;
      this.np = var2;
      this.exp = false;
      char var1;
      if (this.ch == '-') {
         ++this.sp;
         ++var2;
         this.bp = var2;
         if (var2 >= this.len) {
            var1 = 26;
         } else {
            var1 = this.text.charAt(var2);
         }

         this.ch = var1;
      }

      while(true) {
         char var3 = this.ch;
         if (var3 < '0' || var3 > '9') {
            this.isDouble = false;
            if (var3 == '.') {
               ++this.sp;
               var2 = this.bp + 1;
               this.bp = var2;
               if (var2 >= this.len) {
                  var1 = 26;
               } else {
                  var1 = this.text.charAt(var2);
               }

               this.ch = var1;
               this.isDouble = true;

               while(true) {
                  var3 = this.ch;
                  if (var3 < '0' || var3 > '9') {
                     break;
                  }

                  ++this.sp;
                  var2 = this.bp + 1;
                  this.bp = var2;
                  if (var2 >= this.len) {
                     var1 = 26;
                  } else {
                     var1 = this.text.charAt(var2);
                  }

                  this.ch = var1;
               }
            }

            var3 = this.ch;
            if (var3 == 'L') {
               ++this.sp;
               this.next();
            } else if (var3 == 'S') {
               ++this.sp;
               this.next();
            } else if (var3 == 'B') {
               ++this.sp;
               this.next();
            } else if (var3 == 'F') {
               ++this.sp;
               this.next();
               this.isDouble = true;
            } else if (var3 == 'D') {
               ++this.sp;
               this.next();
               this.isDouble = true;
            } else if (var3 == 'e' || var3 == 'E') {
               ++this.sp;
               var2 = this.bp + 1;
               this.bp = var2;
               if (var2 >= this.len) {
                  var1 = 26;
               } else {
                  var1 = this.text.charAt(var2);
               }

               this.ch = var1;
               if (var1 == '+' || var1 == '-') {
                  ++this.sp;
                  var2 = this.bp + 1;
                  this.bp = var2;
                  if (var2 >= this.len) {
                     var1 = 26;
                  } else {
                     var1 = this.text.charAt(var2);
                  }

                  this.ch = var1;
               }

               while(true) {
                  var3 = this.ch;
                  if (var3 < '0' || var3 > '9') {
                     if (var3 == 'D' || var3 == 'F') {
                        ++this.sp;
                        this.next();
                     }

                     this.exp = true;
                     this.isDouble = true;
                     break;
                  }

                  ++this.sp;
                  var2 = this.bp + 1;
                  this.bp = var2;
                  if (var2 >= this.len) {
                     var1 = 26;
                  } else {
                     var1 = this.text.charAt(var2);
                  }

                  this.ch = var1;
               }
            }

            if (this.isDouble) {
               this.token = 3;
            } else {
               this.token = 2;
            }

            return;
         }

         ++this.sp;
         var2 = this.bp + 1;
         this.bp = var2;
         if (var2 >= this.len) {
            var1 = 26;
         } else {
            var1 = this.text.charAt(var2);
         }

         this.ch = var1;
      }
   }

   public final Number scanNumberValue() {
      int var13 = this.bp;
      this.np = 0;
      char var1;
      int var8;
      boolean var10;
      long var18;
      if (this.ch == '-') {
         var18 = Long.MIN_VALUE;
         this.np = 0 + 1;
         var8 = var13 + 1;
         this.bp = var8;
         if (var8 >= this.len) {
            var1 = 26;
         } else {
            var1 = this.text.charAt(var8);
         }

         this.ch = var1;
         var10 = true;
      } else {
         var18 = -9223372036854775807L;
         var10 = false;
      }

      long var16 = 0L;
      boolean var29 = false;

      while(true) {
         int var9 = this.ch;
         if (var9 < 48 || var9 > 57) {
            var18 = var16;
            if (!var10) {
               var18 = -var16;
            }

            Object var22;
            if (var9 == 76) {
               ++this.np;
               this.next();
               var22 = var18;
            } else if (var9 == 83) {
               ++this.np;
               this.next();
               var22 = (short)((int)var18);
            } else if (var9 == 66) {
               ++this.np;
               this.next();
               var22 = (byte)((int)var18);
            } else if (var9 == 70) {
               ++this.np;
               this.next();
               var22 = (float)var18;
            } else if (var9 == 68) {
               ++this.np;
               this.next();
               var22 = (double)var18;
            } else {
               var22 = null;
            }

            boolean var11;
            char var31;
            if (this.ch == '.') {
               ++this.np;
               var9 = this.bp + 1;
               this.bp = var9;
               if (var9 >= this.len) {
                  var1 = 26;
               } else {
                  var1 = this.text.charAt(var9);
               }

               this.ch = var1;

               while(true) {
                  var31 = this.ch;
                  if (var31 < '0' || var31 > '9') {
                     var11 = true;
                     break;
                  }

                  ++this.np;
                  var9 = this.bp + 1;
                  this.bp = var9;
                  if (var9 >= this.len) {
                     var1 = 26;
                  } else {
                     var1 = this.text.charAt(var9);
                  }

                  this.ch = var1;
               }
            } else {
               var11 = false;
            }

            var31 = this.ch;
            boolean var12;
            if (var31 != 'e' && var31 != 'E') {
               var31 = 0;
               var12 = false;
            } else {
               ++this.np;
               var9 = this.bp + 1;
               this.bp = var9;
               if (var9 >= this.len) {
                  var1 = 26;
               } else {
                  var1 = this.text.charAt(var9);
               }

               this.ch = var1;
               if (var1 == '+' || var1 == '-') {
                  ++this.np;
                  var9 = this.bp + 1;
                  this.bp = var9;
                  if (var9 >= this.len) {
                     var1 = 26;
                  } else {
                     var1 = this.text.charAt(var9);
                  }

                  this.ch = var1;
               }

               while(true) {
                  var31 = this.ch;
                  if (var31 < '0' || var31 > '9') {
                     if (var31 != 'D' && var31 != 'F') {
                        var31 = 0;
                     } else {
                        ++this.np;
                        this.next();
                     }

                     var12 = true;
                     break;
                  }

                  ++this.np;
                  var9 = this.bp + 1;
                  this.bp = var9;
                  if (var9 >= this.len) {
                     var1 = 26;
                  } else {
                     var1 = this.text.charAt(var9);
                  }

                  this.ch = var1;
               }
            }

            char[] var36;
            if (!var11 && !var12) {
               if (var29) {
                  var8 = this.bp;
                  var36 = new char[var8 - var13];
                  this.text.getChars(var13, var8, var36, 0);
                  var22 = new BigInteger(new String(var36));
               }

               Object var35 = var22;
               if (var22 == null) {
                  if (var18 > -2147483648L && var18 < 2147483647L) {
                     var35 = (int)var18;
                  } else {
                     var35 = var18;
                  }
               }

               return (Number)var35;
            } else {
               var8 = this.bp - var13;
               int var32 = var8;
               if (var31 != 0) {
                  var32 = var8 - 1;
               }

               var36 = this.sbuf;
               if (var32 < var36.length) {
                  this.text.getChars(var13, var13 + var32, var36, 0);
                  var36 = this.sbuf;
               } else {
                  var36 = new char[var32];
                  this.text.getChars(var13, var13 + var32, var36, 0);
               }

               if (!var12 && (this.features & Feature.UseBigDecimal.mask) != 0) {
                  var22 = new BigDecimal(var36, 0, var32);
                  return (Number)var22;
               } else {
                  NumberFormatException var10000;
                  boolean var10001;
                  if (var32 <= 9 && !var12) {
                     int var33 = var36[0];
                     char var30;
                     if (var33 != 45 && var33 != 43) {
                        var30 = 1;
                     } else {
                        var30 = 2;
                        var33 = var36[1];
                     }

                     int var14 = var33 - 48;
                     var13 = 0;

                     for(var33 = var30; var33 < var32; var13 = var8) {
                        var30 = var36[var33];
                        if (var30 == '.') {
                           var8 = 1;
                        } else {
                           int var15 = var14 * 10 + (var30 - 48);
                           var14 = var15;
                           var8 = var13;
                           if (var13 != 0) {
                              var8 = var13 * 10;
                              var14 = var15;
                           }
                        }

                        ++var33;
                     }

                     if (var31 == 'F') {
                        float var7 = (float)var14 / (float)var13;
                        float var6 = var7;
                        if (var10) {
                           var6 = -var7;
                        }

                        try {
                           return var6;
                        } catch (NumberFormatException var24) {
                           var10000 = var24;
                           var10001 = false;
                        }
                     } else {
                        double var4 = (double)var14 / (double)var13;
                        double var2 = var4;
                        if (var10) {
                           var2 = -var4;
                        }

                        try {
                           return var2;
                        } catch (NumberFormatException var25) {
                           var10000 = var25;
                           var10001 = false;
                        }
                     }
                  } else {
                     label279: {
                        String var23;
                        try {
                           var23 = new String(var36, 0, var32);
                        } catch (NumberFormatException var28) {
                           var10000 = var28;
                           var10001 = false;
                           break label279;
                        }

                        if (var31 == 'F') {
                           try {
                              var22 = Float.valueOf(var23);
                              return (Number)var22;
                           } catch (NumberFormatException var26) {
                              var10000 = var26;
                              var10001 = false;
                           }
                        } else {
                           try {
                              var22 = Double.parseDouble(var23);
                              return (Number)var22;
                           } catch (NumberFormatException var27) {
                              var10000 = var27;
                              var10001 = false;
                           }
                        }
                     }
                  }

                  NumberFormatException var34 = var10000;
                  StringBuilder var37 = new StringBuilder();
                  var37.append(var34.getMessage());
                  var37.append(", ");
                  var37.append(this.info());
                  throw new JSONException(var37.toString(), var34);
               }
            }
         }

         if (var16 < -922337203685477580L) {
            var29 = true;
         }

         long var20 = var16 * 10L;
         var16 = (long)(var9 - 48);
         if (var20 < var18 + var16) {
            var29 = true;
         }

         var16 = var20 - var16;
         ++this.np;
         var9 = this.bp + 1;
         this.bp = var9;
         if (var9 >= this.len) {
            var1 = 26;
         } else {
            var1 = this.text.charAt(var9);
         }

         this.ch = var1;
      }
   }

   public final void scanString() {
      char var9 = this.ch;
      int var3 = this.bp + 1;
      int var2 = this.text.indexOf(var9, var3);
      if (var2 == -1) {
         StringBuilder var14 = new StringBuilder();
         var14.append("unclosed str, ");
         var14.append(this.info());
         throw new JSONException(var14.toString());
      } else {
         var3 = var2 - var3;
         char[] var12 = this.sub_chars(this.bp + 1, var3);
         byte var6 = 0;

         int var4;
         boolean var10;
         char[] var13;
         for(var10 = false; var3 > 0 && var12[var3 - 1] == '\\'; var12 = var13) {
            int var5 = var3 - 2;

            for(var4 = 1; var5 >= 0 && var12[var5] == '\\'; --var5) {
               ++var4;
            }

            if (var4 % 2 == 0) {
               break;
            }

            int var7 = this.text.indexOf(var9, var2 + 1);
            var4 = var7 - var2 + var3;
            var13 = var12;
            if (var4 >= var12.length) {
               int var8 = var12.length * 3 / 2;
               var5 = var8;
               if (var8 < var4) {
                  var5 = var4;
               }

               var13 = new char[var5];
               System.arraycopy(var12, 0, var13, 0, var12.length);
            }

            this.text.getChars(var2, var7, var13, var3);
            var2 = var7;
            var3 = var4;
            var10 = true;
         }

         boolean var11 = var10;
         if (!var10) {
            var4 = var6;

            while(true) {
               var11 = var10;
               if (var4 >= var3) {
                  break;
               }

               if (var12[var4] == '\\') {
                  var10 = true;
               }

               ++var4;
            }
         }

         this.sbuf = var12;
         this.sp = var3;
         this.np = this.bp;
         this.hasSpecial = var11;
         ++var2;
         this.bp = var2;
         char var1;
         if (var2 >= this.len) {
            var1 = 26;
         } else {
            var1 = this.text.charAt(var2);
         }

         this.ch = var1;
         this.token = 4;
      }
   }

   public String scanStringValue(char var1) {
      int var6 = this.bp + 1;
      int var3 = this.text.indexOf(var1, var6);
      if (var3 != -1) {
         int var4;
         String var9;
         if (V6) {
            var9 = this.text.substring(var6, var3);
         } else {
            var4 = var3 - var6;
            var9 = new String(this.sub_chars(this.bp + 1, var4), 0, var4);
         }

         var4 = var3;
         String var8 = var9;
         if (var9.indexOf(92) != -1) {
            while(true) {
               int var5 = var3 - 1;

               for(var4 = 0; var5 >= 0 && this.text.charAt(var5) == '\\'; --var5) {
                  ++var4;
               }

               if (var4 % 2 == 0) {
                  var1 = var3 - var6;
                  var8 = readString(this.sub_chars(this.bp + 1, var1), var1);
                  var4 = var3;
                  break;
               }

               var3 = this.text.indexOf(var1, var3 + 1);
            }
         }

         var1 = var4 + 1;
         this.bp = var1;
         char var2;
         if (var1 >= this.len) {
            var2 = 26;
         } else {
            var2 = this.text.charAt(var1);
         }

         this.ch = var2;
         return var8;
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append("unclosed str, ");
         var7.append(this.info());
         throw new JSONException(var7.toString());
      }
   }

   public final String scanSymbol(SymbolTable var1) {
      while(true) {
         char var2 = this.ch;
         if (var2 != ' ' && var2 != '\n' && var2 != '\r' && var2 != '\t' && var2 != '\f' && var2 != '\b') {
            if (var2 == '"') {
               return this.scanSymbol(var1, '"');
            }

            if (var2 == '\'') {
               return this.scanSymbol(var1, '\'');
            }

            if (var2 == '}') {
               this.next();
               this.token = 13;
               return null;
            }

            if (var2 == ',') {
               this.next();
               this.token = 16;
               return null;
            }

            if (var2 == 26) {
               this.token = 20;
               return null;
            }

            return this.scanSymbolUnQuoted(var1);
         }

         this.next();
      }
   }

   public String scanSymbol(SymbolTable var1, char var2) {
      int var4 = this.bp + 1;
      int var5 = this.text.indexOf(var2, var4);
      if (var5 == -1) {
         StringBuilder var13 = new StringBuilder();
         var13.append("unclosed str, ");
         var13.append(this.info());
         throw new JSONException(var13.toString());
      } else {
         int var6 = var5 - var4;
         char[] var10 = this.sub_chars(this.bp + 1, var6);

         int var7;
         boolean var14;
         boolean var15;
         for(var14 = false; var6 > 0 && var10[var6 - 1] == '\\'; var14 = var15) {
            var7 = var6 - 2;

            int var8;
            for(var8 = 1; var7 >= 0 && var10[var7] == '\\'; --var7) {
               ++var8;
            }

            if (var8 % 2 == 0) {
               break;
            }

            var8 = this.text.indexOf(var2, var5 + 1);
            var4 = var8 - var5 + var6;
            char[] var11 = var10;
            if (var4 >= var10.length) {
               int var9 = var10.length * 3 / 2;
               var7 = var9;
               if (var9 < var4) {
                  var7 = var4;
               }

               var11 = new char[var7];
               System.arraycopy(var10, 0, var11, 0, var10.length);
            }

            this.text.getChars(var5, var8, var11, var6);
            var5 = var8;
            var15 = true;
            var6 = var4;
            var10 = var11;
         }

         String var12;
         if (!var14) {
            var2 = 0;

            for(var7 = 0; var2 < var6; ++var2) {
               char var16 = var10[var2];
               var7 = var7 * 31 + var16;
               if (var16 == '\\') {
                  var14 = true;
               }
            }

            if (var14) {
               var12 = readString(var10, var6);
            } else if (var6 < 20) {
               var12 = var1.addSymbol((char[])var10, 0, var6, var7);
            } else {
               var12 = new String(var10, 0, var6);
            }
         } else {
            var12 = readString(var10, var6);
         }

         var2 = var5 + 1;
         this.bp = var2;
         char var3;
         if (var2 >= this.len) {
            var3 = 26;
         } else {
            var3 = this.text.charAt(var2);
         }

         this.ch = var3;
         return var12;
      }
   }

   public final String scanSymbolUnQuoted(SymbolTable var1) {
      char var3 = this.ch;
      boolean[] var4 = firstIdentifierFlags;
      boolean var2;
      if (var3 < var4.length && !var4[var3]) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (!var2) {
         StringBuilder var5 = new StringBuilder();
         var5.append("illegal identifier : ");
         var5.append(this.ch);
         var5.append(", ");
         var5.append(this.info());
         throw new JSONException(var5.toString());
      } else {
         this.np = this.bp;
         this.sp = 1;
         int var6 = var3;

         while(true) {
            var3 = this.next();
            var4 = identifierFlags;
            if (var3 < var4.length && !var4[var3]) {
               this.ch = this.charAt(this.bp);
               this.token = 18;
               if (this.sp == 4 && this.text.startsWith("null", this.np)) {
                  return null;
               }

               return var1.addSymbol(this.text, this.np, this.sp, var6);
            }

            var6 = var6 * 31 + var3;
            ++this.sp;
         }
      }
   }

   protected void setTime(char var1, char var2, char var3, char var4, char var5, char var6) {
      this.calendar.set(11, (var1 - 48) * 10 + (var2 - 48));
      this.calendar.set(12, (var3 - 48) * 10 + (var4 - 48));
      this.calendar.set(13, (var5 - 48) * 10 + (var6 - 48));
   }

   protected void setTimeZone(char var1, char var2, char var3) {
      var3 = ((var2 - 48) * 10 + (var3 - 48)) * 3600 * 1000;
      var2 = var3;
      if (var1 == '-') {
         var2 = -var3;
      }

      if (this.calendar.getTimeZone().getRawOffset() != var2) {
         String[] var4 = TimeZone.getAvailableIDs(var2);
         if (var4.length > 0) {
            TimeZone var5 = TimeZone.getTimeZone(var4[0]);
            this.calendar.setTimeZone(var5);
         }
      }

   }

   protected void skipComment() {
      this.next();
      char var1 = this.ch;
      if (var1 == '/') {
         do {
            this.next();
         } while(this.ch != '\n');

         this.next();
      } else if (var1 != '*') {
         throw new JSONException("invalid comment");
      } else {
         this.next();

         while(true) {
            var1 = this.ch;
            if (var1 == 26) {
               break;
            }

            if (var1 == '*') {
               this.next();
               if (this.ch == '/') {
                  this.next();
                  break;
               }
            } else {
               this.next();
            }
         }

      }
   }

   final void skipWhitespace() {
      while(true) {
         while(true) {
            char var1 = this.ch;
            if (var1 <= '/') {
               if (var1 == ' ' || var1 == '\r' || var1 == '\n' || var1 == '\t' || var1 == '\f' || var1 == '\b') {
                  this.next();
                  continue;
               }

               if (var1 == '/') {
                  this.skipComment();
                  continue;
               }
            }

            return;
         }
      }
   }

   public final String stringVal() {
      String var1;
      if (this.hasSpecial) {
         var1 = readString(this.sbuf, this.sp);
      } else {
         var1 = this.subString(this.np + 1, this.sp);
      }

      return var1;
   }

   final char[] sub_chars(int var1, int var2) {
      char[] var3 = this.sbuf;
      if (var2 < var3.length) {
         this.text.getChars(var1, var2 + var1, var3, 0);
         return this.sbuf;
      } else {
         var3 = new char[var2];
         this.sbuf = var3;
         this.text.getChars(var1, var2 + var1, var3, 0);
         return var3;
      }
   }

   public final int token() {
      return this.token;
   }
}
