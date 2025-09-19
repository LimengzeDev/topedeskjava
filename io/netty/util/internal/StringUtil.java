package io.netty.util.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class StringUtil {
   static final boolean $assertionsDisabled = false;
   private static final String[] BYTE2HEX_NOPAD = new String[256];
   private static final String[] BYTE2HEX_PAD = new String[256];
   public static final char CARRIAGE_RETURN = '\r';
   public static final char COMMA = ',';
   private static final int CSV_NUMBER_ESCAPE_CHARACTERS = 7;
   public static final char DOUBLE_QUOTE = '"';
   public static final String EMPTY_STRING = "";
   public static final char LINE_FEED = '\n';
   public static final String NEWLINE = SystemPropertyUtil.get("line.separator", "\n");
   private static final char PACKAGE_SEPARATOR_CHAR = '.';
   public static final char SPACE = ' ';
   public static final char TAB = '\t';

   static {
      int var0 = 0;

      while(true) {
         String[] var3 = BYTE2HEX_PAD;
         if (var0 >= var3.length) {
            return;
         }

         String var2 = Integer.toHexString(var0);
         String var1;
         if (var0 > 15) {
            var1 = var2;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append('0');
            var4.append(var2);
            var1 = var4.toString();
         }

         var3[var0] = var1;
         BYTE2HEX_NOPAD[var0] = var2;
         ++var0;
      }
   }

   private StringUtil() {
   }

   public static <T extends Appendable> T byteToHexString(T var0, int var1) {
      try {
         var0.append(byteToHexString(var1));
      } catch (IOException var3) {
         PlatformDependent.throwException(var3);
      }

      return var0;
   }

   public static String byteToHexString(int var0) {
      return BYTE2HEX_NOPAD[var0 & 255];
   }

   public static <T extends Appendable> T byteToHexStringPadded(T var0, int var1) {
      try {
         var0.append(byteToHexStringPadded(var1));
      } catch (IOException var3) {
         PlatformDependent.throwException(var3);
      }

      return var0;
   }

   public static String byteToHexStringPadded(int var0) {
      return BYTE2HEX_PAD[var0 & 255];
   }

   public static boolean commonSuffixOfLength(String var0, String var1, int var2) {
      boolean var3;
      if (var0 != null && var1 != null && var2 >= 0 && var0.regionMatches(var0.length() - var2, var1, var1.length() - var2, var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static byte decodeHexByte(CharSequence var0, int var1) {
      int var3 = decodeHexNibble(var0.charAt(var1));
      int var2 = decodeHexNibble(var0.charAt(var1 + 1));
      if (var3 != -1 && var2 != -1) {
         return (byte)((var3 << 4) + var2);
      } else {
         throw new IllegalArgumentException(String.format("invalid hex byte '%s' at index %d of '%s'", var0.subSequence(var1, var1 + 2), var1, var0));
      }
   }

   public static byte[] decodeHexDump(CharSequence var0) {
      return decodeHexDump(var0, 0, var0.length());
   }

   public static byte[] decodeHexDump(CharSequence var0, int var1, int var2) {
      if (var2 >= 0 && (var2 & 1) == 0) {
         if (var2 == 0) {
            return EmptyArrays.EMPTY_BYTES;
         } else {
            byte[] var4 = new byte[var2 >>> 1];

            for(int var3 = 0; var3 < var2; var3 += 2) {
               var4[var3 >>> 1] = decodeHexByte(var0, var1 + var3);
            }

            return var4;
         }
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("length: ");
         var5.append(var2);
         throw new IllegalArgumentException(var5.toString());
      }
   }

   public static int decodeHexNibble(char var0) {
      if (var0 >= '0' && var0 <= '9') {
         return var0 - 48;
      } else if (var0 >= 'A' && var0 <= 'F') {
         return var0 - 55;
      } else {
         return var0 >= 'a' && var0 <= 'f' ? var0 - 87 : -1;
      }
   }

   public static boolean endsWith(CharSequence var0, char var1) {
      int var2 = var0.length();
      boolean var3 = true;
      if (var2 <= 0 || var0.charAt(var2 - 1) != var1) {
         var3 = false;
      }

      return var3;
   }

   public static CharSequence escapeCsv(CharSequence var0) {
      return escapeCsv(var0, false);
   }

   public static CharSequence escapeCsv(CharSequence var0, boolean var1) {
      int var3 = ((CharSequence)ObjectUtil.checkNotNull(var0, "value")).length();
      boolean var6 = false;
      int var4;
      if (var1) {
         var4 = indexOfFirstNonOwsChar(var0, var3);
         var3 = indexOfLastNonOwsChar(var0, var4, var3);
      } else {
         --var3;
         var4 = 0;
      }

      if (var4 > var3) {
         return "";
      } else {
         int var7;
         boolean var8;
         int var10;
         label102: {
            boolean var5;
            if (isDoubleQuote(var0.charAt(var4))) {
               var5 = var6;
               if (isDoubleQuote(var0.charAt(var3))) {
                  var5 = var6;
                  if (var3 > var4) {
                     var5 = true;
                  }
               }

               if (!var5) {
                  var7 = var3;
                  var3 = var4;
                  var8 = var5;
                  break label102;
               }

               ++var4;
               --var3;
            } else {
               var5 = false;
            }

            var10 = var4;
            var4 = -1;
            var8 = var5;
            var7 = var3;
            var3 = var10;
         }

         int var11 = var4;
         char var2;
         if (var4 < 0) {
            if (var8) {
               var11 = var3;

               while(true) {
                  var10 = var4;
                  if (var11 > var7) {
                     break;
                  }

                  var10 = var11;
                  if (isDoubleQuote(var0.charAt(var11))) {
                     var10 = var11;
                     if (var11 == var7) {
                        break;
                     }

                     var10 = var11 + 1;
                     if (!isDoubleQuote(var0.charAt(var10))) {
                        var10 = var11;
                        break;
                     }
                  }

                  var11 = var10 + 1;
               }
            } else {
               var11 = var3;

               while(true) {
                  var10 = var4;
                  if (var11 > var7) {
                     break;
                  }

                  var2 = var0.charAt(var11);
                  var10 = var11;
                  if (var2 == '\n') {
                     break;
                  }

                  var10 = var11;
                  if (var2 == '\r') {
                     break;
                  }

                  if (var2 == ',') {
                     var10 = var11;
                     break;
                  }

                  var10 = var11;
                  if (isDoubleQuote(var2)) {
                     var10 = var11;
                     if (var11 == var7) {
                        break;
                     }

                     var10 = var11 + 1;
                     if (!isDoubleQuote(var0.charAt(var10))) {
                        var10 = var11;
                        break;
                     }
                  }

                  var11 = var10 + 1;
               }
            }

            var11 = var10;
            if (var10 < 0) {
               if (var8) {
                  --var3;
                  var4 = var7 + 2;
               } else {
                  var4 = var7 + 1;
               }

               return var0.subSequence(var3, var4);
            }
         }

         StringBuilder var9 = new StringBuilder(var7 - var3 + 1 + 7);
         var9.append('"');
         var9.append(var0, var3, var11);

         while(var11 <= var7) {
            var2 = var0.charAt(var11);
            var3 = var11;
            if (isDoubleQuote(var2)) {
               var9.append('"');
               var3 = var11;
               if (var11 < var7) {
                  var4 = var11 + 1;
                  var3 = var11;
                  if (isDoubleQuote(var0.charAt(var4))) {
                     var3 = var4;
                  }
               }
            }

            var9.append(var2);
            var11 = var3 + 1;
         }

         var9.append('"');
         return var9;
      }
   }

   private static int indexOfFirstNonOwsChar(CharSequence var0, int var1) {
      int var2;
      for(var2 = 0; var2 < var1 && isOws(var0.charAt(var2)); ++var2) {
      }

      return var2;
   }

   private static int indexOfLastNonOwsChar(CharSequence var0, int var1, int var2) {
      --var2;

      while(var2 > var1 && isOws(var0.charAt(var2))) {
         --var2;
      }

      return var2;
   }

   public static int indexOfNonWhiteSpace(CharSequence var0, int var1) {
      while(var1 < var0.length()) {
         if (!Character.isWhitespace(var0.charAt(var1))) {
            return var1;
         }

         ++var1;
      }

      return -1;
   }

   private static boolean isDoubleQuote(char var0) {
      boolean var1;
      if (var0 == '"') {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isNullOrEmpty(String var0) {
      boolean var1;
      if (var0 != null && !var0.isEmpty()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isOws(char var0) {
      boolean var1;
      if (var0 != ' ' && var0 != '\t') {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isSurrogate(char var0) {
      boolean var1;
      if (var0 >= '\ud800' && var0 <= '\udfff') {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static int length(String var0) {
      int var1;
      if (var0 == null) {
         var1 = 0;
      } else {
         var1 = var0.length();
      }

      return var1;
   }

   private static IllegalArgumentException newInvalidEscapedCsvFieldException(CharSequence var0, int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("invalid escaped CSV field: ");
      var2.append(var0);
      var2.append(" index: ");
      var2.append(var1);
      return new IllegalArgumentException(var2.toString());
   }

   public static String simpleClassName(Class<?> var0) {
      String var2 = ((Class)ObjectUtil.checkNotNull(var0, "clazz")).getName();
      int var1 = var2.lastIndexOf(46);
      String var3 = var2;
      if (var1 > -1) {
         var3 = var2.substring(var1 + 1);
      }

      return var3;
   }

   public static String simpleClassName(Object var0) {
      return var0 == null ? "null_object" : simpleClassName(var0.getClass());
   }

   public static String substringAfter(String var0, char var1) {
      var1 = var0.indexOf(var1);
      return var1 >= 0 ? var0.substring(var1 + 1) : null;
   }

   public static <T extends Appendable> T toHexString(T var0, byte[] var1) {
      return toHexString(var0, var1, 0, var1.length);
   }

   public static <T extends Appendable> T toHexString(T var0, byte[] var1, int var2, int var3) {
      if (var3 == 0) {
         return var0;
      } else {
         for(var3 += var2; var2 < var3 - 1 && var1[var2] == 0; ++var2) {
         }

         int var4 = var2 + 1;
         byteToHexString(var0, var1[var2]);
         toHexStringPadded(var0, var1, var4, var3 - var4);
         return var0;
      }
   }

   public static String toHexString(byte[] var0) {
      return toHexString(var0, 0, var0.length);
   }

   public static String toHexString(byte[] var0, int var1, int var2) {
      return ((StringBuilder)toHexString(new StringBuilder(var2 << 1), var0, var1, var2)).toString();
   }

   public static <T extends Appendable> T toHexStringPadded(T var0, byte[] var1) {
      return toHexStringPadded(var0, var1, 0, var1.length);
   }

   public static <T extends Appendable> T toHexStringPadded(T var0, byte[] var1, int var2, int var3) {
      for(int var4 = var2; var4 < var3 + var2; ++var4) {
         byteToHexStringPadded(var0, var1[var4]);
      }

      return var0;
   }

   public static String toHexStringPadded(byte[] var0) {
      return toHexStringPadded(var0, 0, var0.length);
   }

   public static String toHexStringPadded(byte[] var0, int var1, int var2) {
      return ((StringBuilder)toHexStringPadded(new StringBuilder(var2 << 1), var0, var1, var2)).toString();
   }

   public static CharSequence trimOws(CharSequence var0) {
      int var2 = var0.length();
      if (var2 == 0) {
         return var0;
      } else {
         int var3 = indexOfFirstNonOwsChar(var0, var2);
         int var1 = indexOfLastNonOwsChar(var0, var3, var2);
         if (var3 != 0 || var1 != var2 - 1) {
            var0 = var0.subSequence(var3, var1 + 1);
         }

         return var0;
      }
   }

   public static CharSequence unescapeCsv(CharSequence var0) {
      int var5 = ((CharSequence)ObjectUtil.checkNotNull(var0, "value")).length();
      if (var5 == 0) {
         return var0;
      } else {
         int var4 = var5 - 1;
         boolean var3 = false;
         boolean var2 = var3;
         if (isDoubleQuote(var0.charAt(0))) {
            var2 = var3;
            if (isDoubleQuote(var0.charAt(var4))) {
               var2 = var3;
               if (var5 != 1) {
                  var2 = true;
               }
            }
         }

         if (!var2) {
            validateCsvFormat(var0);
            return var0;
         } else {
            StringBuilder var6 = InternalThreadLocalMap.get().stringBuilder();

            int var7;
            for(int var8 = 1; var8 < var4; var8 = var7 + 1) {
               char var1 = var0.charAt(var8);
               var7 = var8;
               if (var1 == '"') {
                  var7 = var8 + 1;
                  if (!isDoubleQuote(var0.charAt(var7)) || var7 == var4) {
                     throw newInvalidEscapedCsvFieldException(var0, var8);
                  }
               }

               var6.append(var1);
            }

            return var6.toString();
         }
      }
   }

   public static List<CharSequence> unescapeCsvFields(CharSequence var0) {
      ArrayList var6 = new ArrayList(2);
      StringBuilder var7 = InternalThreadLocalMap.get().stringBuilder();
      int var4 = var0.length() - 1;
      int var2 = 0;
      boolean var3 = false;

      while(true) {
         if (var2 > var4) {
            if (!var3) {
               var6.add(var7.toString());
               return var6;
            }

            throw newInvalidEscapedCsvFieldException(var0, var4);
         }

         char var1 = var0.charAt(var2);
         if (var3) {
            if (var1 != '"') {
               var7.append(var1);
            } else {
               if (var2 == var4) {
                  var6.add(var7.toString());
                  return var6;
               }

               ++var2;
               char var5 = var0.charAt(var2);
               if (var5 == '"') {
                  var7.append('"');
               } else {
                  if (var5 != ',') {
                     throw newInvalidEscapedCsvFieldException(var0, var2 - 1);
                  }

                  var6.add(var7.toString());
                  var7.setLength(0);
                  var3 = false;
               }
            }
         } else {
            if (var1 == '\n' || var1 == '\r') {
               break;
            }

            if (var1 != '"') {
               if (var1 != ',') {
                  var7.append(var1);
               } else {
                  var6.add(var7.toString());
                  var7.setLength(0);
               }
            } else {
               if (var7.length() != 0) {
                  break;
               }

               var3 = true;
            }
         }

         ++var2;
      }

      throw newInvalidEscapedCsvFieldException(var0, var2);
   }

   private static void validateCsvFormat(CharSequence var0) {
      int var2 = var0.length();

      for(int var1 = 0; var1 < var2; ++var1) {
         char var3 = var0.charAt(var1);
         if (var3 == '\n' || var3 == '\r' || var3 == '"' || var3 == ',') {
            throw newInvalidEscapedCsvFieldException(var0, var1);
         }
      }

   }
}
