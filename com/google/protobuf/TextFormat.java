package com.google.protobuf;

import java.io.IOException;
import java.lang.Character.UnicodeBlock;
import java.math.BigInteger;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class TextFormat {
   private static final Parser PARSER = TextFormat.Parser.newBuilder().build();
   private static final Logger logger = Logger.getLogger(TextFormat.class.getName());

   private TextFormat() {
   }

   private static int digitValue(byte var0) {
      if (48 <= var0 && var0 <= 57) {
         return var0 - 48;
      } else {
         if (97 <= var0 && var0 <= 122) {
            var0 -= 97;
         } else {
            var0 -= 65;
         }

         return var0 + 10;
      }
   }

   public static String escapeBytes(ByteString var0) {
      return TextFormatEscaper.escapeBytes(var0);
   }

   public static String escapeBytes(byte[] var0) {
      return TextFormatEscaper.escapeBytes(var0);
   }

   public static String escapeDoubleQuotesAndBackslashes(String var0) {
      return TextFormatEscaper.escapeDoubleQuotesAndBackslashes(var0);
   }

   static String escapeText(String var0) {
      return escapeBytes(ByteString.copyFromUtf8(var0));
   }

   public static Parser getParser() {
      return PARSER;
   }

   private static boolean isHex(byte var0) {
      boolean var1;
      if ((48 > var0 || var0 > 57) && (97 > var0 || var0 > 102) && (65 > var0 || var0 > 70)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isOctal(byte var0) {
      boolean var1;
      if (48 <= var0 && var0 <= 55) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static void merge(CharSequence var0, ExtensionRegistry var1, Message.Builder var2) throws ParseException {
      PARSER.merge(var0, var1, var2);
   }

   public static void merge(CharSequence var0, Message.Builder var1) throws ParseException {
      PARSER.merge(var0, var1);
   }

   public static void merge(Readable var0, ExtensionRegistry var1, Message.Builder var2) throws IOException {
      PARSER.merge(var0, var1, var2);
   }

   public static void merge(Readable var0, Message.Builder var1) throws IOException {
      PARSER.merge(var0, var1);
   }

   private static TextGenerator multiLineOutput(Appendable var0) {
      return new TextGenerator(var0, false);
   }

   public static <T extends Message> T parse(CharSequence var0, ExtensionRegistry var1, Class<T> var2) throws ParseException {
      Message.Builder var3 = ((Message)Internal.getDefaultInstance(var2)).newBuilderForType();
      merge(var0, var1, var3);
      return var3.build();
   }

   public static <T extends Message> T parse(CharSequence var0, Class<T> var1) throws ParseException {
      Message.Builder var2 = ((Message)Internal.getDefaultInstance(var1)).newBuilderForType();
      merge(var0, var2);
      return var2.build();
   }

   static int parseInt32(String var0) throws NumberFormatException {
      return (int)parseInteger(var0, true, false);
   }

   static long parseInt64(String var0) throws NumberFormatException {
      return parseInteger(var0, true, true);
   }

   private static long parseInteger(String var0, boolean var1, boolean var2) throws NumberFormatException {
      byte var3 = 0;
      boolean var11 = var0.startsWith("-", 0);
      boolean var5 = true;
      StringBuilder var12;
      if (var11) {
         if (!var1) {
            var12 = new StringBuilder();
            var12.append("Number must be positive: ");
            var12.append(var0);
            throw new NumberFormatException(var12.toString());
         }

         var3 = 1;
      } else {
         var5 = false;
      }

      byte var4 = 10;
      int var6;
      if (var0.startsWith("0x", var3)) {
         var6 = var3 + 2;
         var4 = 16;
      } else {
         var6 = var3;
         if (var0.startsWith("0", var3)) {
            var4 = 8;
            var6 = var3;
         }
      }

      String var14 = var0.substring(var6);
      long var9;
      if (var14.length() < 16) {
         var9 = Long.parseLong(var14, var4);
         long var7 = var9;
         if (var5) {
            var7 = -var9;
         }

         var9 = var7;
         if (!var2) {
            if (var1) {
               if (var7 > 2147483647L || var7 < -2147483648L) {
                  var12 = new StringBuilder();
                  var12.append("Number out of range for 32-bit signed integer: ");
                  var12.append(var0);
                  throw new NumberFormatException(var12.toString());
               }

               var9 = var7;
            } else {
               if (var7 >= 4294967296L || var7 < 0L) {
                  var12 = new StringBuilder();
                  var12.append("Number out of range for 32-bit unsigned integer: ");
                  var12.append(var0);
                  throw new NumberFormatException(var12.toString());
               }

               var9 = var7;
            }
         }
      } else {
         BigInteger var13 = new BigInteger(var14, var4);
         BigInteger var15 = var13;
         if (var5) {
            var15 = var13.negate();
         }

         if (!var2) {
            if (var1) {
               if (var15.bitLength() > 31) {
                  var12 = new StringBuilder();
                  var12.append("Number out of range for 32-bit signed integer: ");
                  var12.append(var0);
                  throw new NumberFormatException(var12.toString());
               }
            } else if (var15.bitLength() > 32) {
               var12 = new StringBuilder();
               var12.append("Number out of range for 32-bit unsigned integer: ");
               var12.append(var0);
               throw new NumberFormatException(var12.toString());
            }
         } else if (var1) {
            if (var15.bitLength() > 63) {
               var12 = new StringBuilder();
               var12.append("Number out of range for 64-bit signed integer: ");
               var12.append(var0);
               throw new NumberFormatException(var12.toString());
            }
         } else if (var15.bitLength() > 64) {
            var12 = new StringBuilder();
            var12.append("Number out of range for 64-bit unsigned integer: ");
            var12.append(var0);
            throw new NumberFormatException(var12.toString());
         }

         var9 = var15.longValue();
      }

      return var9;
   }

   static int parseUInt32(String var0) throws NumberFormatException {
      return (int)parseInteger(var0, false, false);
   }

   static long parseUInt64(String var0) throws NumberFormatException {
      return parseInteger(var0, false, true);
   }

   @Deprecated
   public static void print(MessageOrBuilder var0, Appendable var1) throws IOException {
      printer().print(var0, var1);
   }

   @Deprecated
   public static void print(UnknownFieldSet var0, Appendable var1) throws IOException {
      printer().print(var0, var1);
   }

   @Deprecated
   public static void printField(Descriptors.FieldDescriptor var0, Object var1, Appendable var2) throws IOException {
      printer().printField(var0, var1, var2);
   }

   @Deprecated
   public static String printFieldToString(Descriptors.FieldDescriptor var0, Object var1) {
      return printer().printFieldToString(var0, var1);
   }

   @Deprecated
   public static void printFieldValue(Descriptors.FieldDescriptor var0, Object var1, Appendable var2) throws IOException {
      printer().printFieldValue(var0, var1, var2);
   }

   @Deprecated
   public static String printToString(MessageOrBuilder var0) {
      return printer().printToString(var0);
   }

   @Deprecated
   public static String printToString(UnknownFieldSet var0) {
      return printer().printToString(var0);
   }

   @Deprecated
   public static String printToUnicodeString(MessageOrBuilder var0) {
      return printer().escapingNonAscii(false).printToString(var0);
   }

   @Deprecated
   public static String printToUnicodeString(UnknownFieldSet var0) {
      return printer().escapingNonAscii(false).printToString(var0);
   }

   @Deprecated
   public static void printUnicode(MessageOrBuilder var0, Appendable var1) throws IOException {
      printer().escapingNonAscii(false).print(var0, var1);
   }

   @Deprecated
   public static void printUnicode(UnknownFieldSet var0, Appendable var1) throws IOException {
      printer().escapingNonAscii(false).print(var0, var1);
   }

   @Deprecated
   public static void printUnicodeFieldValue(Descriptors.FieldDescriptor var0, Object var1, Appendable var2) throws IOException {
      printer().escapingNonAscii(false).printFieldValue(var0, var1, var2);
   }

   private static void printUnknownFieldValue(int var0, Object var1, TextGenerator var2) throws IOException {
      int var3 = WireFormat.getTagWireType(var0);
      if (var3 != 0) {
         Locale var4;
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  if (var3 != 5) {
                     StringBuilder var6 = new StringBuilder();
                     var6.append("Bad tag: ");
                     var6.append(var0);
                     throw new IllegalArgumentException(var6.toString());
                  }

                  var4 = (Locale)null;
                  var2.print(String.format((Locale)null, "0x%08x", (Integer)var1));
               } else {
                  TextFormat.Printer.printUnknownFields((UnknownFieldSet)var1, var2);
               }
            } else {
               try {
                  UnknownFieldSet var7 = UnknownFieldSet.parseFrom((ByteString)var1);
                  var2.print("{");
                  var2.eol();
                  var2.indent();
                  TextFormat.Printer.printUnknownFields(var7, var2);
                  var2.outdent();
                  var2.print("}");
               } catch (InvalidProtocolBufferException var5) {
                  var2.print("\"");
                  var2.print(escapeBytes((ByteString)var1));
                  var2.print("\"");
               }
            }
         } else {
            var4 = (Locale)null;
            var2.print(String.format((Locale)null, "0x%016x", (Long)var1));
         }
      } else {
         var2.print(unsignedToString((Long)var1));
      }

   }

   public static void printUnknownFieldValue(int var0, Object var1, Appendable var2) throws IOException {
      printUnknownFieldValue(var0, var1, multiLineOutput(var2));
   }

   public static Printer printer() {
      return TextFormat.Printer.DEFAULT;
   }

   @Deprecated
   public static String shortDebugString(Descriptors.FieldDescriptor var0, Object var1) {
      return printer().shortDebugString(var0, var1);
   }

   public static String shortDebugString(MessageOrBuilder var0) {
      return printer().shortDebugString(var0);
   }

   @Deprecated
   public static String shortDebugString(UnknownFieldSet var0) {
      return printer().shortDebugString(var0);
   }

   private static TextGenerator singleLineOutput(Appendable var0) {
      return new TextGenerator(var0, true);
   }

   public static ByteString unescapeBytes(CharSequence var0) throws InvalidEscapeSequenceException {
      ByteString var12 = ByteString.copyFromUtf8(var0.toString());
      int var9 = var12.size();
      byte[] var10 = new byte[var9];
      int var3 = 0;

      int var4;
      int var6;
      for(var6 = 0; var3 < var12.size(); var6 = var4) {
         byte var1 = var12.byteAt(var3);
         if (var1 == 92) {
            int var5 = var3 + 1;
            if (var5 >= var12.size()) {
               throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\' at end of string.");
            }

            var1 = var12.byteAt(var5);
            int var7;
            int var8;
            if (isOctal(var1)) {
               var8 = digitValue(var1);
               var7 = var5 + 1;
               var4 = var5;
               var3 = var8;
               if (var7 < var12.size()) {
                  var4 = var5;
                  var3 = var8;
                  if (isOctal(var12.byteAt(var7))) {
                     var3 = var8 * 8 + digitValue(var12.byteAt(var7));
                     var4 = var7;
                  }
               }

               var8 = var4 + 1;
               var5 = var4;
               var7 = var3;
               if (var8 < var12.size()) {
                  var5 = var4;
                  var7 = var3;
                  if (isOctal(var12.byteAt(var8))) {
                     var7 = var3 * 8 + digitValue(var12.byteAt(var8));
                     var5 = var8;
                  }
               }

               var4 = var6 + 1;
               var10[var6] = (byte)var7;
               var3 = var5;
            } else {
               label158: {
                  label142: {
                     if (var1 != 34) {
                        if (var1 != 39) {
                           byte[] var11;
                           if (var1 == 85) {
                              var7 = var5 + 1;
                              var5 = var7 + 7;
                              if (var5 >= var12.size()) {
                                 throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\U' with too few hex chars");
                              }

                              var3 = var7;
                              var4 = 0;

                              while(true) {
                                 var8 = var7 + 8;
                                 if (var3 >= var8) {
                                    StringBuilder var14;
                                    if (!Character.isValidCodePoint(var4)) {
                                       var14 = new StringBuilder();
                                       var14.append("Invalid escape sequence: '\\U");
                                       var14.append(var12.substring(var7, var8).toStringUtf8());
                                       var14.append("' is not a valid code point value");
                                       throw new InvalidEscapeSequenceException(var14.toString());
                                    }

                                    Character.UnicodeBlock var15 = UnicodeBlock.of(var4);
                                    if (!var15.equals(UnicodeBlock.LOW_SURROGATES) && !var15.equals(UnicodeBlock.HIGH_SURROGATES) && !var15.equals(UnicodeBlock.HIGH_PRIVATE_USE_SURROGATES)) {
                                       var11 = (new String(new int[]{var4}, 0, 1)).getBytes(StandardCharsets.UTF_8);
                                       System.arraycopy(var11, 0, var10, var6, var11.length);
                                       var4 = var11.length;
                                       var3 = var5;
                                       break label142;
                                    }

                                    var14 = new StringBuilder();
                                    var14.append("Invalid escape sequence: '\\U");
                                    var14.append(var12.substring(var7, var8).toStringUtf8());
                                    var14.append("' refers to a surrogate code unit");
                                    throw new InvalidEscapeSequenceException(var14.toString());
                                 }

                                 var1 = var12.byteAt(var3);
                                 if (!isHex(var1)) {
                                    throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\U' with too few hex chars");
                                 }

                                 var4 = var4 << 4 | digitValue(var1);
                                 ++var3;
                              }
                           }

                           if (var1 != 92) {
                              if (var1 != 102) {
                                 if (var1 != 110) {
                                    if (var1 != 114) {
                                       if (var1 == 120) {
                                          var8 = var5 + 1;
                                          if (var8 < var12.size() && isHex(var12.byteAt(var8))) {
                                             var7 = digitValue(var12.byteAt(var8));
                                             var5 = var8 + 1;
                                             var3 = var8;
                                             var4 = var7;
                                             if (var5 < var12.size()) {
                                                var3 = var8;
                                                var4 = var7;
                                                if (isHex(var12.byteAt(var5))) {
                                                   var4 = var7 * 16 + digitValue(var12.byteAt(var5));
                                                   var3 = var5;
                                                }
                                             }

                                             var5 = var6 + 1;
                                             var10[var6] = (byte)var4;
                                             var4 = var5;
                                             break label158;
                                          }

                                          throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\x' with no digits");
                                       }

                                       if (var1 != 97) {
                                          if (var1 != 98) {
                                             switch (var1) {
                                                case 116:
                                                   var3 = var6 + 1;
                                                   var10[var6] = 9;
                                                   break;
                                                case 117:
                                                   var4 = var5 + 1;
                                                   var3 = var4 + 3;
                                                   if (var3 >= var12.size() || !isHex(var12.byteAt(var4))) {
                                                      throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\u' with too few hex chars");
                                                   }

                                                   var5 = var4 + 1;
                                                   if (!isHex(var12.byteAt(var5))) {
                                                      throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\u' with too few hex chars");
                                                   }

                                                   var7 = var4 + 2;
                                                   if (!isHex(var12.byteAt(var7)) || !isHex(var12.byteAt(var3))) {
                                                      throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\u' with too few hex chars");
                                                   }

                                                   char var2 = (char)(digitValue(var12.byteAt(var4)) << 12 | digitValue(var12.byteAt(var5)) << 8 | digitValue(var12.byteAt(var7)) << 4 | digitValue(var12.byteAt(var3)));
                                                   if (Character.isSurrogate(var2)) {
                                                      throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\u' refers to a surrogate");
                                                   }

                                                   var11 = Character.toString(var2).getBytes(StandardCharsets.UTF_8);
                                                   System.arraycopy(var11, 0, var10, var6, var11.length);
                                                   var4 = var11.length;
                                                   break label142;
                                                case 118:
                                                   var3 = var6 + 1;
                                                   var10[var6] = 11;
                                                   break;
                                                default:
                                                   StringBuilder var13 = new StringBuilder();
                                                   var13.append("Invalid escape sequence: '\\");
                                                   var13.append((char)var1);
                                                   var13.append('\'');
                                                   throw new InvalidEscapeSequenceException(var13.toString());
                                             }
                                          } else {
                                             var3 = var6 + 1;
                                             var10[var6] = 8;
                                          }
                                       } else {
                                          var3 = var6 + 1;
                                          var10[var6] = 7;
                                       }
                                    } else {
                                       var3 = var6 + 1;
                                       var10[var6] = 13;
                                    }
                                 } else {
                                    var3 = var6 + 1;
                                    var10[var6] = 10;
                                 }
                              } else {
                                 var3 = var6 + 1;
                                 var10[var6] = 12;
                              }
                           } else {
                              var3 = var6 + 1;
                              var10[var6] = 92;
                           }
                        } else {
                           var3 = var6 + 1;
                           var10[var6] = 39;
                        }
                     } else {
                        var3 = var6 + 1;
                        var10[var6] = 34;
                     }

                     var4 = var3;
                     var3 = var5;
                     break label158;
                  }

                  var4 += var6;
               }
            }
         } else {
            var4 = var6 + 1;
            var10[var6] = var1;
         }

         ++var3;
      }

      if (var9 == var6) {
         var12 = ByteString.wrap(var10);
      } else {
         var12 = ByteString.copyFrom(var10, 0, var6);
      }

      return var12;
   }

   static String unescapeText(String var0) throws InvalidEscapeSequenceException {
      return unescapeBytes(var0).toStringUtf8();
   }

   public static String unsignedToString(int var0) {
      return var0 >= 0 ? Integer.toString(var0) : Long.toString((long)var0 & 4294967295L);
   }

   public static String unsignedToString(long var0) {
      return var0 >= 0L ? Long.toString(var0) : BigInteger.valueOf(var0 & Long.MAX_VALUE).setBit(63).toString();
   }

   public static class InvalidEscapeSequenceException extends IOException {
      private static final long serialVersionUID = -8164033650142593304L;

      InvalidEscapeSequenceException(String var1) {
         super(var1);
      }
   }

   public static class ParseException extends IOException {
      private static final long serialVersionUID = 3196188060225107702L;
      private final int column;
      private final int line;

      public ParseException(int var1, int var2, String var3) {
         StringBuilder var4 = new StringBuilder();
         var4.append(Integer.toString(var1));
         var4.append(":");
         var4.append(var2);
         var4.append(": ");
         var4.append(var3);
         super(var4.toString());
         this.line = var1;
         this.column = var2;
      }

      public ParseException(String var1) {
         this(-1, -1, var1);
      }

      public int getColumn() {
         return this.column;
      }

      public int getLine() {
         return this.line;
      }
   }

   public static class Parser {
      private static final int BUFFER_SIZE = 4096;
      private final boolean allowUnknownEnumValues;
      private final boolean allowUnknownExtensions;
      private final boolean allowUnknownFields;
      private TextFormatParseInfoTree.Builder parseInfoTreeBuilder;
      private final SingularOverwritePolicy singularOverwritePolicy;
      private final TypeRegistry typeRegistry;

      private Parser(TypeRegistry var1, boolean var2, boolean var3, boolean var4, SingularOverwritePolicy var5, TextFormatParseInfoTree.Builder var6) {
         this.typeRegistry = var1;
         this.allowUnknownFields = var2;
         this.allowUnknownEnumValues = var3;
         this.allowUnknownExtensions = var4;
         this.singularOverwritePolicy = var5;
         this.parseInfoTreeBuilder = var6;
      }

      // $FF: synthetic method
      Parser(TypeRegistry var1, boolean var2, boolean var3, boolean var4, SingularOverwritePolicy var5, TextFormatParseInfoTree.Builder var6, Object var7) {
         this(var1, var2, var3, var4, var5, var6);
      }

      private void checkUnknownFields(List<UnknownField> var1) throws ParseException {
         if (!var1.isEmpty()) {
            StringBuilder var4 = new StringBuilder("Input contains unknown fields and/or extensions:");
            Iterator var6 = var1.iterator();

            while(var6.hasNext()) {
               UnknownField var5 = (UnknownField)var6.next();
               var4.append('\n');
               var4.append(var5.message);
            }

            if (this.allowUnknownFields) {
               TextFormat.logger.warning(var4.toString());
            } else {
               int var2;
               if (this.allowUnknownExtensions) {
                  Iterator var8 = var1.iterator();
                  var2 = 0;

                  boolean var3;
                  while(true) {
                     if (!var8.hasNext()) {
                        var3 = true;
                        break;
                     }

                     if (((UnknownField)var8.next()).type == TextFormat.Parser.UnknownField.Type.FIELD) {
                        var3 = false;
                        break;
                     }

                     ++var2;
                  }

                  if (var3) {
                     TextFormat.logger.warning(var4.toString());
                     return;
                  }
               } else {
                  var2 = 0;
               }

               String[] var7 = ((UnknownField)var1.get(var2)).message.split(":");
               throw new ParseException(Integer.parseInt(var7[0]), Integer.parseInt(var7[1]), var4.toString());
            }
         }
      }

      private void consumeFieldValue(Tokenizer var1, ExtensionRegistry var2, MessageReflection.MergeTarget var3, Descriptors.FieldDescriptor var4, ExtensionRegistry.ExtensionInfo var5, TextFormatParseInfoTree.Builder var6, List<UnknownField> var7) throws ParseException {
         StringBuilder var14;
         if (this.singularOverwritePolicy == TextFormat.Parser.SingularOverwritePolicy.FORBID_SINGULAR_OVERWRITES && !var4.isRepeated()) {
            if (var3.hasField(var4)) {
               var14 = new StringBuilder();
               var14.append("Non-repeated field \"");
               var14.append(var4.getFullName());
               var14.append("\" cannot be overwritten.");
               throw var1.parseExceptionPreviousToken(var14.toString());
            }

            if (var4.getContainingOneof() != null && var3.hasOneof(var4.getContainingOneof())) {
               Descriptors.OneofDescriptor var23 = var4.getContainingOneof();
               StringBuilder var22 = new StringBuilder();
               var22.append("Field \"");
               var22.append(var4.getFullName());
               var22.append("\" is specified along with field \"");
               var22.append(var3.getOneofFieldDescriptor(var23).getFullName());
               var22.append("\", another member of oneof \"");
               var22.append(var23.getName());
               var22.append("\".");
               throw var1.parseExceptionPreviousToken(var22.toString());
            }
         }

         Descriptors.FieldDescriptor.JavaType var11 = var4.getJavaType();
         Descriptors.FieldDescriptor.JavaType var12 = Descriptors.FieldDescriptor.JavaType.MESSAGE;
         String var9 = null;
         Object var10 = null;
         Object var15;
         if (var11 == var12) {
            if (var1.tryConsume("<")) {
               var9 = ">";
            } else {
               var1.consume("{");
               var9 = "}";
            }

            Object var13;
            MessageReflection.MergeTarget var19;
            if (var4.getMessageType().getFullName().equals("google.protobuf.Any") && var1.tryConsume("[")) {
               var19 = var3.newMergeTargetForField(var4, DynamicMessage.getDefaultInstance(var4.getMessageType()));
               this.mergeAnyFieldValue(var1, var2, var19, var6, var7, var4.getMessageType());
               var15 = var19.finish();
               var1.consume(var9);
               var13 = var15;
            } else {
               Message var17;
               if (var5 == null) {
                  var17 = (Message)var10;
               } else {
                  var17 = var5.defaultInstance;
               }

               var19 = var3.newMergeTargetForField(var4, var17);

               while(!var1.tryConsume(var9)) {
                  if (var1.atEnd()) {
                     var14 = new StringBuilder();
                     var14.append("Expected \"");
                     var14.append(var9);
                     var14.append("\".");
                     throw var1.parseException(var14.toString());
                  }

                  this.mergeField(var1, var2, var19, var6, var7);
               }

               var13 = var19.finish();
            }

            var15 = var13;
         } else {
            switch (null.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[var4.getType().ordinal()]) {
               case 1:
               case 2:
               case 3:
                  var15 = var1.consumeInt32();
                  break;
               case 4:
               case 5:
               case 6:
                  var15 = var1.consumeInt64();
                  break;
               case 7:
                  var15 = var1.consumeBoolean();
                  break;
               case 8:
                  var15 = var1.consumeFloat();
                  break;
               case 9:
                  var15 = var1.consumeDouble();
                  break;
               case 10:
               case 11:
                  var15 = var1.consumeUInt32();
                  break;
               case 12:
               case 13:
                  var15 = var1.consumeUInt64();
                  break;
               case 14:
                  var15 = var1.consumeString();
                  break;
               case 15:
                  var15 = var1.consumeByteString();
                  break;
               case 16:
                  Descriptors.EnumDescriptor var18 = var4.getEnumType();
                  String var16;
                  Descriptors.EnumValueDescriptor var20;
                  if (var1.lookingAtInteger()) {
                     int var8 = var1.consumeInt32();
                     var20 = var18.findValueByNumber(var8);
                     var15 = var20;
                     if (var20 == null) {
                        var14 = new StringBuilder();
                        var14.append("Enum type \"");
                        var14.append(var18.getFullName());
                        var14.append("\" has no value with number ");
                        var14.append(var8);
                        var14.append('.');
                        var16 = var14.toString();
                        if (this.allowUnknownEnumValues) {
                           TextFormat.logger.warning(var16);
                           return;
                        }

                        var14 = new StringBuilder();
                        var14.append("Enum type \"");
                        var14.append(var18.getFullName());
                        var14.append("\" has no value with number ");
                        var14.append(var8);
                        var14.append('.');
                        throw var1.parseExceptionPreviousToken(var14.toString());
                     }
                  } else {
                     String var21 = var1.consumeIdentifier();
                     var20 = var18.findValueByName(var21);
                     var15 = var20;
                     if (var20 == null) {
                        var14 = new StringBuilder();
                        var14.append("Enum type \"");
                        var14.append(var18.getFullName());
                        var14.append("\" has no value named \"");
                        var14.append(var21);
                        var14.append("\".");
                        var16 = var14.toString();
                        if (this.allowUnknownEnumValues) {
                           TextFormat.logger.warning(var16);
                           return;
                        }

                        throw var1.parseExceptionPreviousToken(var16);
                     }
                  }
                  break;
               case 17:
               case 18:
                  throw new RuntimeException("Can't get here.");
               default:
                  var15 = var9;
            }
         }

         if (var4.isRepeated()) {
            var3.addRepeatedField(var4, var15);
         } else {
            var3.setField(var4, var15);
         }

      }

      private void consumeFieldValues(Tokenizer var1, ExtensionRegistry var2, MessageReflection.MergeTarget var3, Descriptors.FieldDescriptor var4, ExtensionRegistry.ExtensionInfo var5, TextFormatParseInfoTree.Builder var6, List<UnknownField> var7) throws ParseException {
         if (var4.isRepeated() && var1.tryConsume("[")) {
            if (!var1.tryConsume("]")) {
               while(true) {
                  this.consumeFieldValue(var1, var2, var3, var4, var5, var6, var7);
                  if (var1.tryConsume("]")) {
                     break;
                  }

                  var1.consume(",");
               }
            }
         } else {
            this.consumeFieldValue(var1, var2, var3, var4, var5, var6, var7);
         }

      }

      private void mergeAnyFieldValue(Tokenizer var1, ExtensionRegistry var2, MessageReflection.MergeTarget var3, TextFormatParseInfoTree.Builder var4, List<UnknownField> var5, Descriptors.Descriptor var6) throws ParseException {
         StringBuilder var8 = new StringBuilder();

         while(true) {
            var8.append(var1.consumeIdentifier());
            if (var1.tryConsume("]")) {
               var1.tryConsume(":");
               String var7;
               if (var1.tryConsume("<")) {
                  var7 = ">";
               } else {
                  var1.consume("{");
                  var7 = "}";
               }

               String var9 = var8.toString();

               Descriptors.Descriptor var10;
               StringBuilder var13;
               try {
                  var10 = this.typeRegistry.getDescriptorForTypeUrl(var9);
               } catch (InvalidProtocolBufferException var11) {
                  var13 = new StringBuilder();
                  var13.append("Invalid valid type URL. Found: ");
                  var13.append(var9);
                  throw var1.parseException(var13.toString());
               }

               if (var10 == null) {
                  var13 = new StringBuilder();
                  var13.append("Unable to parse Any of type: ");
                  var13.append(var9);
                  var13.append(". Please make sure that the TypeRegistry contains the descriptors for the given types.");
                  throw var1.parseException(var13.toString());
               } else {
                  DynamicMessage.Builder var12 = DynamicMessage.getDefaultInstance(var10).newBuilderForType();
                  MessageReflection.BuilderAdapter var14 = new MessageReflection.BuilderAdapter(var12);

                  while(!var1.tryConsume(var7)) {
                     this.mergeField(var1, var2, var14, var4, var5);
                  }

                  var3.setField(var6.findFieldByName("type_url"), var8.toString());
                  var3.setField(var6.findFieldByName("value"), var12.build().toByteString());
                  return;
               }
            }

            if (var1.tryConsume("/")) {
               var8.append("/");
            } else {
               if (!var1.tryConsume(".")) {
                  throw var1.parseExceptionPreviousToken("Expected a valid type URL.");
               }

               var8.append(".");
            }
         }
      }

      private void mergeField(Tokenizer var1, ExtensionRegistry var2, MessageReflection.MergeTarget var3, TextFormatParseInfoTree.Builder var4, List<UnknownField> var5) throws ParseException {
         int var6 = var1.getLine();
         int var7 = var1.getColumn();
         Descriptors.Descriptor var11 = var3.getDescriptorForType();
         if ("google.protobuf.Any".equals(var11.getFullName()) && var1.tryConsume("[")) {
            this.mergeAnyFieldValue(var1, var2, var3, var4, var5, var11);
         } else {
            boolean var8 = var1.tryConsume("[");
            Descriptors.FieldDescriptor var9 = null;
            ExtensionRegistry.ExtensionInfo var10;
            if (var8) {
               StringBuilder var12 = new StringBuilder(var1.consumeIdentifier());

               while(var1.tryConsume(".")) {
                  var12.append('.');
                  var12.append(var1.consumeIdentifier());
               }

               var10 = var3.findExtensionByName(var2, var12.toString());
               if (var10 == null) {
                  StringBuilder var13 = new StringBuilder();
                  var13.append(var1.getPreviousLine() + 1);
                  var13.append(":");
                  var13.append(var1.getPreviousColumn() + 1);
                  var13.append(":\t");
                  var13.append(var11.getFullName());
                  var13.append(".[");
                  var13.append(var12);
                  var13.append("]");
                  var5.add(new UnknownField(var13.toString(), TextFormat.Parser.UnknownField.Type.EXTENSION));
               } else {
                  if (var10.descriptor.getContainingType() != var11) {
                     StringBuilder var14 = new StringBuilder();
                     var14.append("Extension \"");
                     var14.append(var12);
                     var14.append("\" does not extend message type \"");
                     var14.append(var11.getFullName());
                     var14.append("\".");
                     throw var1.parseExceptionPreviousToken(var14.toString());
                  }

                  var9 = var10.descriptor;
               }

               var1.consume("]");
            } else {
               String var17 = var1.consumeIdentifier();
               Descriptors.FieldDescriptor var15 = var11.findFieldByName(var17);
               var9 = var15;
               if (var15 == null) {
                  var15 = var11.findFieldByName(var17.toLowerCase(Locale.US));
                  var9 = var15;
                  if (var15 != null) {
                     var9 = var15;
                     if (var15.getType() != Descriptors.FieldDescriptor.Type.GROUP) {
                        var9 = null;
                     }
                  }
               }

               var15 = var9;
               if (var9 != null) {
                  var15 = var9;
                  if (var9.getType() == Descriptors.FieldDescriptor.Type.GROUP) {
                     var15 = var9;
                     if (!var9.getMessageType().getName().equals(var17)) {
                        var15 = null;
                     }
                  }
               }

               if (var15 == null) {
                  StringBuilder var16 = new StringBuilder();
                  var16.append(var1.getPreviousLine() + 1);
                  var16.append(":");
                  var16.append(var1.getPreviousColumn() + 1);
                  var16.append(":\t");
                  var16.append(var11.getFullName());
                  var16.append(".");
                  var16.append(var17);
                  var5.add(new UnknownField(var16.toString(), TextFormat.Parser.UnknownField.Type.FIELD));
               }

               var11 = null;
               var9 = var15;
               var10 = var11;
            }

            if (var9 != null) {
               if (var9.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                  var1.tryConsume(":");
                  if (var4 != null) {
                     this.consumeFieldValues(var1, var2, var3, var9, var10, var4.getBuilderForSubMessageField(var9), var5);
                  } else {
                     this.consumeFieldValues(var1, var2, var3, var9, var10, var4, var5);
                  }
               } else {
                  var1.consume(":");
                  this.consumeFieldValues(var1, var2, var3, var9, var10, var4, var5);
               }

               if (var4 != null) {
                  var4.setLocation(var9, TextFormatParseLocation.create(var6, var7));
               }

               if (!var1.tryConsume(";")) {
                  var1.tryConsume(",");
               }

            } else {
               if (var1.tryConsume(":") && !var1.lookingAt("{") && !var1.lookingAt("<")) {
                  skipFieldValue(var1);
               } else {
                  skipFieldMessage(var1);
               }

            }
         }
      }

      private void mergeField(Tokenizer var1, ExtensionRegistry var2, MessageReflection.MergeTarget var3, List<UnknownField> var4) throws ParseException {
         this.mergeField(var1, var2, var3, this.parseInfoTreeBuilder, var4);
      }

      public static Builder newBuilder() {
         return new Builder();
      }

      private static void skipField(Tokenizer var0) throws ParseException {
         if (var0.tryConsume("[")) {
            do {
               var0.consumeIdentifier();
            } while(var0.tryConsume("."));

            var0.consume("]");
         } else {
            var0.consumeIdentifier();
         }

         if (var0.tryConsume(":") && !var0.lookingAt("<") && !var0.lookingAt("{")) {
            skipFieldValue(var0);
         } else {
            skipFieldMessage(var0);
         }

         if (!var0.tryConsume(";")) {
            var0.tryConsume(",");
         }

      }

      private static void skipFieldMessage(Tokenizer var0) throws ParseException {
         String var1;
         if (var0.tryConsume("<")) {
            var1 = ">";
         } else {
            var0.consume("{");
            var1 = "}";
         }

         while(!var0.lookingAt(">") && !var0.lookingAt("}")) {
            skipField(var0);
         }

         var0.consume(var1);
      }

      private static void skipFieldValue(Tokenizer var0) throws ParseException {
         if (!var0.tryConsumeString()) {
            if (!var0.tryConsumeIdentifier() && !var0.tryConsumeInt64() && !var0.tryConsumeUInt64() && !var0.tryConsumeDouble() && !var0.tryConsumeFloat()) {
               StringBuilder var1 = new StringBuilder();
               var1.append("Invalid field value: ");
               var1.append(var0.currentToken);
               throw var0.parseException(var1.toString());
            }
         } else {
            while(var0.tryConsumeString()) {
            }

         }
      }

      private static StringBuilder toStringBuilder(Readable var0) throws IOException {
         StringBuilder var2 = new StringBuilder();
         CharBuffer var3 = CharBuffer.allocate(4096);

         while(true) {
            int var1 = var0.read(var3);
            if (var1 == -1) {
               return var2;
            }

            var3.flip();
            var2.append(var3, 0, var1);
         }
      }

      public void merge(CharSequence var1, ExtensionRegistry var2, Message.Builder var3) throws ParseException {
         Tokenizer var5 = new Tokenizer(var1);
         MessageReflection.BuilderAdapter var6 = new MessageReflection.BuilderAdapter(var3);
         ArrayList var4 = new ArrayList();

         while(!var5.atEnd()) {
            this.mergeField(var5, var2, var6, var4);
         }

         this.checkUnknownFields(var4);
      }

      public void merge(CharSequence var1, Message.Builder var2) throws ParseException {
         this.merge(var1, ExtensionRegistry.getEmptyRegistry(), var2);
      }

      public void merge(Readable var1, ExtensionRegistry var2, Message.Builder var3) throws IOException {
         this.merge((CharSequence)toStringBuilder(var1), var2, var3);
      }

      public void merge(Readable var1, Message.Builder var2) throws IOException {
         this.merge(var1, ExtensionRegistry.getEmptyRegistry(), var2);
      }

      public static class Builder {
         private boolean allowUnknownEnumValues = false;
         private boolean allowUnknownExtensions = false;
         private boolean allowUnknownFields = false;
         private TextFormatParseInfoTree.Builder parseInfoTreeBuilder;
         private SingularOverwritePolicy singularOverwritePolicy;
         private TypeRegistry typeRegistry;

         public Builder() {
            this.singularOverwritePolicy = TextFormat.Parser.SingularOverwritePolicy.ALLOW_SINGULAR_OVERWRITES;
            this.parseInfoTreeBuilder = null;
            this.typeRegistry = TypeRegistry.getEmptyTypeRegistry();
         }

         public Parser build() {
            return new Parser(this.typeRegistry, this.allowUnknownFields, this.allowUnknownEnumValues, this.allowUnknownExtensions, this.singularOverwritePolicy, this.parseInfoTreeBuilder);
         }

         public Builder setAllowUnknownExtensions(boolean var1) {
            this.allowUnknownExtensions = var1;
            return this;
         }

         public Builder setAllowUnknownFields(boolean var1) {
            this.allowUnknownFields = var1;
            return this;
         }

         public Builder setParseInfoTreeBuilder(TextFormatParseInfoTree.Builder var1) {
            this.parseInfoTreeBuilder = var1;
            return this;
         }

         public Builder setSingularOverwritePolicy(SingularOverwritePolicy var1) {
            this.singularOverwritePolicy = var1;
            return this;
         }

         public Builder setTypeRegistry(TypeRegistry var1) {
            this.typeRegistry = var1;
            return this;
         }
      }

      public static enum SingularOverwritePolicy {
         private static final SingularOverwritePolicy[] $VALUES;
         ALLOW_SINGULAR_OVERWRITES,
         FORBID_SINGULAR_OVERWRITES;

         static {
            SingularOverwritePolicy var0 = new SingularOverwritePolicy("ALLOW_SINGULAR_OVERWRITES", 0);
            ALLOW_SINGULAR_OVERWRITES = var0;
            SingularOverwritePolicy var1 = new SingularOverwritePolicy("FORBID_SINGULAR_OVERWRITES", 1);
            FORBID_SINGULAR_OVERWRITES = var1;
            $VALUES = new SingularOverwritePolicy[]{var0, var1};
         }
      }

      static final class UnknownField {
         final String message;
         final Type type;

         UnknownField(String var1, Type var2) {
            this.message = var1;
            this.type = var2;
         }

         static enum Type {
            private static final Type[] $VALUES;
            EXTENSION,
            FIELD;

            static {
               Type var0 = new Type("FIELD", 0);
               FIELD = var0;
               Type var1 = new Type("EXTENSION", 1);
               EXTENSION = var1;
               $VALUES = new Type[]{var0, var1};
            }
         }
      }
   }

   public static final class Printer {
      private static final Printer DEFAULT = new Printer(true, TypeRegistry.getEmptyTypeRegistry());
      private final boolean escapeNonAscii;
      private final TypeRegistry typeRegistry;

      private Printer(boolean var1, TypeRegistry var2) {
         this.escapeNonAscii = var1;
         this.typeRegistry = var2;
      }

      private void print(MessageOrBuilder var1, TextGenerator var2) throws IOException {
         if (!var1.getDescriptorForType().getFullName().equals("google.protobuf.Any") || !this.printAny(var1, var2)) {
            this.printMessage(var1, var2);
         }
      }

      private boolean printAny(MessageOrBuilder var1, TextGenerator var2) throws IOException {
         Descriptors.Descriptor var4 = var1.getDescriptorForType();
         Descriptors.FieldDescriptor var3 = var4.findFieldByNumber(1);
         Descriptors.FieldDescriptor var9 = var4.findFieldByNumber(2);
         if (var3 != null && var3.getType() == Descriptors.FieldDescriptor.Type.STRING && var9 != null && var9.getType() == Descriptors.FieldDescriptor.Type.BYTES) {
            String var8 = (String)var1.getField(var3);
            if (var8.isEmpty()) {
               return false;
            } else {
               Object var7 = var1.getField(var9);

               boolean var10001;
               try {
                  var4 = this.typeRegistry.getDescriptorForTypeUrl(var8);
               } catch (InvalidProtocolBufferException var6) {
                  var10001 = false;
                  return false;
               }

               if (var4 == null) {
                  return false;
               } else {
                  DynamicMessage.Builder var10;
                  try {
                     var10 = DynamicMessage.getDefaultInstance(var4).newBuilderForType();
                     var10.mergeFrom((ByteString)var7);
                  } catch (InvalidProtocolBufferException var5) {
                     var10001 = false;
                     return false;
                  }

                  var2.print("[");
                  var2.print(var8);
                  var2.print("] {");
                  var2.eol();
                  var2.indent();
                  this.print((MessageOrBuilder)var10, (TextGenerator)var2);
                  var2.outdent();
                  var2.print("}");
                  var2.eol();
                  return true;
               }
            }
         } else {
            return false;
         }
      }

      private void printField(Descriptors.FieldDescriptor var1, Object var2, TextGenerator var3) throws IOException {
         Iterator var5;
         if (var1.isMapField()) {
            ArrayList var4 = new ArrayList();
            var5 = ((List)var2).iterator();

            while(var5.hasNext()) {
               var4.add(new MapEntryAdapter(var5.next(), var1));
            }

            Collections.sort(var4);
            var5 = var4.iterator();

            while(var5.hasNext()) {
               this.printSingleField(var1, ((MapEntryAdapter)var5.next()).getEntry(), var3);
            }
         } else if (var1.isRepeated()) {
            var5 = ((List)var2).iterator();

            while(var5.hasNext()) {
               this.printSingleField(var1, var5.next(), var3);
            }
         } else {
            this.printSingleField(var1, var2, var3);
         }

      }

      private void printFieldValue(Descriptors.FieldDescriptor var1, Object var2, TextGenerator var3) throws IOException {
         switch (null.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[var1.getType().ordinal()]) {
            case 1:
            case 2:
            case 3:
               var3.print(((Integer)var2).toString());
               break;
            case 4:
            case 5:
            case 6:
               var3.print(((Long)var2).toString());
               break;
            case 7:
               var3.print(((Boolean)var2).toString());
               break;
            case 8:
               var3.print(((Float)var2).toString());
               break;
            case 9:
               var3.print(((Double)var2).toString());
               break;
            case 10:
            case 11:
               var3.print(TextFormat.unsignedToString((Integer)var2));
               break;
            case 12:
            case 13:
               var3.print(TextFormat.unsignedToString((Long)var2));
               break;
            case 14:
               var3.print("\"");
               String var4;
               if (this.escapeNonAscii) {
                  var4 = TextFormatEscaper.escapeText((String)var2);
               } else {
                  var4 = TextFormat.escapeDoubleQuotesAndBackslashes((String)var2).replace("\n", "\\n");
               }

               var3.print(var4);
               var3.print("\"");
               break;
            case 15:
               var3.print("\"");
               if (var2 instanceof ByteString) {
                  var3.print(TextFormat.escapeBytes((ByteString)var2));
               } else {
                  var3.print(TextFormat.escapeBytes((byte[])var2));
               }

               var3.print("\"");
               break;
            case 16:
               var3.print(((Descriptors.EnumValueDescriptor)var2).getName());
               break;
            case 17:
            case 18:
               this.print((MessageOrBuilder)((Message)var2), (TextGenerator)var3);
         }

      }

      private void printMessage(MessageOrBuilder var1, TextGenerator var2) throws IOException {
         Iterator var4 = var1.getAllFields().entrySet().iterator();

         while(var4.hasNext()) {
            Map.Entry var3 = (Map.Entry)var4.next();
            this.printField((Descriptors.FieldDescriptor)var3.getKey(), var3.getValue(), var2);
         }

         printUnknownFields(var1.getUnknownFields(), var2);
      }

      private void printSingleField(Descriptors.FieldDescriptor var1, Object var2, TextGenerator var3) throws IOException {
         if (var1.isExtension()) {
            var3.print("[");
            if (var1.getContainingType().getOptions().getMessageSetWireFormat() && var1.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && var1.isOptional() && var1.getExtensionScope() == var1.getMessageType()) {
               var3.print(var1.getMessageType().getFullName());
            } else {
               var3.print(var1.getFullName());
            }

            var3.print("]");
         } else if (var1.getType() == Descriptors.FieldDescriptor.Type.GROUP) {
            var3.print(var1.getMessageType().getName());
         } else {
            var3.print(var1.getName());
         }

         if (var1.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            var3.print(" {");
            var3.eol();
            var3.indent();
         } else {
            var3.print(": ");
         }

         this.printFieldValue(var1, var2, var3);
         if (var1.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            var3.outdent();
            var3.print("}");
         }

         var3.eol();
      }

      private static void printUnknownField(int var0, int var1, List<?> var2, TextGenerator var3) throws IOException {
         Iterator var4 = var2.iterator();

         while(var4.hasNext()) {
            Object var5 = var4.next();
            var3.print(String.valueOf(var0));
            var3.print(": ");
            printUnknownFieldValue(var1, var5, var3);
            var3.eol();
         }

      }

      private static void printUnknownFieldValue(int var0, Object var1, TextGenerator var2) throws IOException {
         int var3 = WireFormat.getTagWireType(var0);
         if (var3 != 0) {
            Locale var4;
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 != 3) {
                     if (var3 != 5) {
                        StringBuilder var6 = new StringBuilder();
                        var6.append("Bad tag: ");
                        var6.append(var0);
                        throw new IllegalArgumentException(var6.toString());
                     }

                     var4 = (Locale)null;
                     var2.print(String.format((Locale)null, "0x%08x", (Integer)var1));
                  } else {
                     printUnknownFields((UnknownFieldSet)var1, var2);
                  }
               } else {
                  try {
                     UnknownFieldSet var7 = UnknownFieldSet.parseFrom((ByteString)var1);
                     var2.print("{");
                     var2.eol();
                     var2.indent();
                     printUnknownFields(var7, var2);
                     var2.outdent();
                     var2.print("}");
                  } catch (InvalidProtocolBufferException var5) {
                     var2.print("\"");
                     var2.print(TextFormat.escapeBytes((ByteString)var1));
                     var2.print("\"");
                  }
               }
            } else {
               var4 = (Locale)null;
               var2.print(String.format((Locale)null, "0x%016x", (Long)var1));
            }
         } else {
            var2.print(TextFormat.unsignedToString((Long)var1));
         }

      }

      private static void printUnknownFields(UnknownFieldSet var0, TextGenerator var1) throws IOException {
         Iterator var3 = var0.asMap().entrySet().iterator();

         while(var3.hasNext()) {
            Map.Entry var6 = (Map.Entry)var3.next();
            int var2 = (Integer)var6.getKey();
            UnknownFieldSet.Field var4 = (UnknownFieldSet.Field)var6.getValue();
            printUnknownField(var2, 0, var4.getVarintList(), var1);
            printUnknownField(var2, 5, var4.getFixed32List(), var1);
            printUnknownField(var2, 1, var4.getFixed64List(), var1);
            printUnknownField(var2, 2, var4.getLengthDelimitedList(), var1);
            Iterator var7 = var4.getGroupList().iterator();

            while(var7.hasNext()) {
               UnknownFieldSet var5 = (UnknownFieldSet)var7.next();
               var1.print(((Integer)var6.getKey()).toString());
               var1.print(" {");
               var1.eol();
               var1.indent();
               printUnknownFields(var5, var1);
               var1.outdent();
               var1.print("}");
               var1.eol();
            }
         }

      }

      public Printer escapingNonAscii(boolean var1) {
         return new Printer(var1, this.typeRegistry);
      }

      public void print(MessageOrBuilder var1, Appendable var2) throws IOException {
         this.print(var1, TextFormat.multiLineOutput(var2));
      }

      public void print(UnknownFieldSet var1, Appendable var2) throws IOException {
         printUnknownFields(var1, TextFormat.multiLineOutput(var2));
      }

      public void printField(Descriptors.FieldDescriptor var1, Object var2, Appendable var3) throws IOException {
         this.printField(var1, var2, TextFormat.multiLineOutput(var3));
      }

      public String printFieldToString(Descriptors.FieldDescriptor var1, Object var2) {
         try {
            StringBuilder var3 = new StringBuilder();
            this.printField(var1, var2, (Appendable)var3);
            String var5 = var3.toString();
            return var5;
         } catch (IOException var4) {
            throw new IllegalStateException(var4);
         }
      }

      public void printFieldValue(Descriptors.FieldDescriptor var1, Object var2, Appendable var3) throws IOException {
         this.printFieldValue(var1, var2, TextFormat.multiLineOutput(var3));
      }

      public String printToString(MessageOrBuilder var1) {
         try {
            StringBuilder var2 = new StringBuilder();
            this.print((MessageOrBuilder)var1, (Appendable)var2);
            String var4 = var2.toString();
            return var4;
         } catch (IOException var3) {
            throw new IllegalStateException(var3);
         }
      }

      public String printToString(UnknownFieldSet var1) {
         try {
            StringBuilder var2 = new StringBuilder();
            this.print((UnknownFieldSet)var1, (Appendable)var2);
            String var4 = var2.toString();
            return var4;
         } catch (IOException var3) {
            throw new IllegalStateException(var3);
         }
      }

      public String shortDebugString(Descriptors.FieldDescriptor var1, Object var2) {
         try {
            StringBuilder var3 = new StringBuilder();
            this.printField(var1, var2, TextFormat.singleLineOutput(var3));
            String var5 = var3.toString();
            return var5;
         } catch (IOException var4) {
            throw new IllegalStateException(var4);
         }
      }

      public String shortDebugString(MessageOrBuilder var1) {
         try {
            StringBuilder var2 = new StringBuilder();
            this.print(var1, TextFormat.singleLineOutput(var2));
            String var4 = var2.toString();
            return var4;
         } catch (IOException var3) {
            throw new IllegalStateException(var3);
         }
      }

      public String shortDebugString(UnknownFieldSet var1) {
         try {
            StringBuilder var2 = new StringBuilder();
            printUnknownFields(var1, TextFormat.singleLineOutput(var2));
            String var4 = var2.toString();
            return var4;
         } catch (IOException var3) {
            throw new IllegalStateException(var3);
         }
      }

      public Printer usingTypeRegistry(TypeRegistry var1) {
         if (this.typeRegistry == TypeRegistry.getEmptyTypeRegistry()) {
            return new Printer(this.escapeNonAscii, var1);
         } else {
            throw new IllegalArgumentException("Only one typeRegistry is allowed.");
         }
      }

      private static class MapEntryAdapter implements Comparable<MapEntryAdapter> {
         private Object entry;
         private final Descriptors.FieldDescriptor.JavaType fieldType;
         private MapEntry mapEntry;

         public MapEntryAdapter(Object var1, Descriptors.FieldDescriptor var2) {
            if (var1 instanceof MapEntry) {
               this.mapEntry = (MapEntry)var1;
            } else {
               this.entry = var1;
            }

            this.fieldType = extractFieldType(var2);
         }

         private static Descriptors.FieldDescriptor.JavaType extractFieldType(Descriptors.FieldDescriptor var0) {
            return ((Descriptors.FieldDescriptor)var0.getMessageType().getFields().get(0)).getJavaType();
         }

         public int compareTo(MapEntryAdapter var1) {
            if (this.getKey() != null && var1.getKey() != null) {
               int var2 = null.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[this.fieldType.ordinal()];
               if (var2 != 1) {
                  if (var2 != 2) {
                     if (var2 != 3) {
                        if (var2 != 4) {
                           return 0;
                        } else {
                           String var3 = (String)this.getKey();
                           String var4 = (String)var1.getKey();
                           if (var3 == null && var4 == null) {
                              return 0;
                           } else if (var3 == null && var4 != null) {
                              return -1;
                           } else {
                              return var3 != null && var4 == null ? 1 : var3.compareTo(var4);
                           }
                        }
                     } else {
                        return Integer.compare((Integer)this.getKey(), (Integer)var1.getKey());
                     }
                  } else {
                     return Long.compare((Long)this.getKey(), (Long)var1.getKey());
                  }
               } else {
                  return Boolean.compare((Boolean)this.getKey(), (Boolean)var1.getKey());
               }
            } else {
               TextFormat.logger.info("Invalid key for map field.");
               return -1;
            }
         }

         public Object getEntry() {
            MapEntry var1 = this.mapEntry;
            return var1 != null ? var1 : this.entry;
         }

         public Object getKey() {
            MapEntry var1 = this.mapEntry;
            return var1 != null ? var1.getKey() : null;
         }
      }
   }

   private static final class TextGenerator {
      private boolean atStartOfLine;
      private final StringBuilder indent;
      private final Appendable output;
      private final boolean singleLineMode;

      private TextGenerator(Appendable var1, boolean var2) {
         this.indent = new StringBuilder();
         this.atStartOfLine = false;
         this.output = var1;
         this.singleLineMode = var2;
      }

      // $FF: synthetic method
      TextGenerator(Appendable var1, boolean var2, Object var3) {
         this(var1, var2);
      }

      public void eol() throws IOException {
         if (!this.singleLineMode) {
            this.output.append("\n");
         }

         this.atStartOfLine = true;
      }

      public void indent() {
         this.indent.append("  ");
      }

      public void outdent() {
         int var1 = this.indent.length();
         if (var1 != 0) {
            this.indent.setLength(var1 - 2);
         } else {
            throw new IllegalArgumentException(" Outdent() without matching Indent().");
         }
      }

      public void print(CharSequence var1) throws IOException {
         if (this.atStartOfLine) {
            this.atStartOfLine = false;
            Appendable var3 = this.output;
            Object var2;
            if (this.singleLineMode) {
               var2 = " ";
            } else {
               var2 = this.indent;
            }

            var3.append((CharSequence)var2);
         }

         this.output.append(var1);
      }
   }

   private static final class Tokenizer {
      private static final Pattern DOUBLE_INFINITY = Pattern.compile("-?inf(inity)?", 2);
      private static final Pattern FLOAT_INFINITY = Pattern.compile("-?inf(inity)?f?", 2);
      private static final Pattern FLOAT_NAN = Pattern.compile("nanf?", 2);
      private static final Pattern TOKEN = Pattern.compile("[a-zA-Z_][0-9a-zA-Z_+-]*+|[.]?[0-9+-][0-9a-zA-Z_.+-]*+|\"([^\"\n\\\\]|\\\\.)*+(\"|\\\\?$)|'([^'\n\\\\]|\\\\.)*+('|\\\\?$)", 8);
      private static final Pattern WHITESPACE = Pattern.compile("(\\s|(#.*$))++", 8);
      private int column;
      private String currentToken;
      private int line;
      private final Matcher matcher;
      private int pos;
      private int previousColumn;
      private int previousLine;
      private final CharSequence text;

      private Tokenizer(CharSequence var1) {
         this.pos = 0;
         this.line = 0;
         this.column = 0;
         this.previousLine = 0;
         this.previousColumn = 0;
         this.text = var1;
         this.matcher = WHITESPACE.matcher(var1);
         this.skipWhitespace();
         this.nextToken();
      }

      // $FF: synthetic method
      Tokenizer(CharSequence var1, Object var2) {
         this(var1);
      }

      private void consumeByteString(List<ByteString> var1) throws ParseException {
         int var3 = this.currentToken.length();
         char var2 = 0;
         if (var3 > 0) {
            var2 = this.currentToken.charAt(0);
         }

         if (var2 != '"' && var2 != '\'') {
            throw this.parseException("Expected string.");
         } else {
            if (this.currentToken.length() >= 2) {
               String var4 = this.currentToken;
               if (var4.charAt(var4.length() - 1) == var2) {
                  try {
                     var4 = this.currentToken;
                     ByteString var6 = TextFormat.unescapeBytes(var4.substring(1, var4.length() - 1));
                     this.nextToken();
                     var1.add(var6);
                     return;
                  } catch (InvalidEscapeSequenceException var5) {
                     throw this.parseException(var5.getMessage());
                  }
               }
            }

            throw this.parseException("String missing ending quote.");
         }
      }

      private ParseException floatParseException(NumberFormatException var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Couldn't parse number: ");
         var2.append(var1.getMessage());
         return this.parseException(var2.toString());
      }

      private ParseException integerParseException(NumberFormatException var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Couldn't parse integer: ");
         var2.append(var1.getMessage());
         return this.parseException(var2.toString());
      }

      private void skipWhitespace() {
         this.matcher.usePattern(WHITESPACE);
         if (this.matcher.lookingAt()) {
            Matcher var1 = this.matcher;
            var1.region(var1.end(), this.matcher.regionEnd());
         }

      }

      public boolean atEnd() {
         boolean var1;
         if (this.currentToken.length() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void consume(String var1) throws ParseException {
         if (!this.tryConsume(var1)) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Expected \"");
            var2.append(var1);
            var2.append("\".");
            throw this.parseException(var2.toString());
         }
      }

      public boolean consumeBoolean() throws ParseException {
         if (!this.currentToken.equals("true") && !this.currentToken.equals("True") && !this.currentToken.equals("t") && !this.currentToken.equals("1")) {
            if (!this.currentToken.equals("false") && !this.currentToken.equals("False") && !this.currentToken.equals("f") && !this.currentToken.equals("0")) {
               StringBuilder var1 = new StringBuilder();
               var1.append("Expected \"true\" or \"false\". Found \"");
               var1.append(this.currentToken);
               var1.append("\".");
               throw this.parseException(var1.toString());
            } else {
               this.nextToken();
               return false;
            }
         } else {
            this.nextToken();
            return true;
         }
      }

      public ByteString consumeByteString() throws ParseException {
         ArrayList var1 = new ArrayList();
         this.consumeByteString(var1);

         while(this.currentToken.startsWith("'") || this.currentToken.startsWith("\"")) {
            this.consumeByteString(var1);
         }

         return ByteString.copyFrom((Iterable)var1);
      }

      public double consumeDouble() throws ParseException {
         double var1;
         if (DOUBLE_INFINITY.matcher(this.currentToken).matches()) {
            boolean var3 = this.currentToken.startsWith("-");
            this.nextToken();
            if (var3) {
               var1 = Double.NEGATIVE_INFINITY;
            } else {
               var1 = Double.POSITIVE_INFINITY;
            }

            return var1;
         } else if (this.currentToken.equalsIgnoreCase("nan")) {
            this.nextToken();
            return Double.NaN;
         } else {
            try {
               var1 = Double.parseDouble(this.currentToken);
               this.nextToken();
               return var1;
            } catch (NumberFormatException var5) {
               throw this.floatParseException(var5);
            }
         }
      }

      public float consumeFloat() throws ParseException {
         float var1;
         if (FLOAT_INFINITY.matcher(this.currentToken).matches()) {
            boolean var2 = this.currentToken.startsWith("-");
            this.nextToken();
            if (var2) {
               var1 = Float.NEGATIVE_INFINITY;
            } else {
               var1 = Float.POSITIVE_INFINITY;
            }

            return var1;
         } else if (FLOAT_NAN.matcher(this.currentToken).matches()) {
            this.nextToken();
            return Float.NaN;
         } else {
            try {
               var1 = Float.parseFloat(this.currentToken);
               this.nextToken();
               return var1;
            } catch (NumberFormatException var4) {
               throw this.floatParseException(var4);
            }
         }
      }

      public String consumeIdentifier() throws ParseException {
         for(int var1 = 0; var1 < this.currentToken.length(); ++var1) {
            char var2 = this.currentToken.charAt(var1);
            if (('a' > var2 || var2 > 'z') && ('A' > var2 || var2 > 'Z') && ('0' > var2 || var2 > '9') && var2 != '_' && var2 != '.') {
               StringBuilder var3 = new StringBuilder();
               var3.append("Expected identifier. Found '");
               var3.append(this.currentToken);
               var3.append("'");
               throw this.parseException(var3.toString());
            }
         }

         String var4 = this.currentToken;
         this.nextToken();
         return var4;
      }

      public int consumeInt32() throws ParseException {
         try {
            int var1 = TextFormat.parseInt32(this.currentToken);
            this.nextToken();
            return var1;
         } catch (NumberFormatException var3) {
            throw this.integerParseException(var3);
         }
      }

      public long consumeInt64() throws ParseException {
         try {
            long var1 = TextFormat.parseInt64(this.currentToken);
            this.nextToken();
            return var1;
         } catch (NumberFormatException var4) {
            throw this.integerParseException(var4);
         }
      }

      public String consumeString() throws ParseException {
         return this.consumeByteString().toStringUtf8();
      }

      public int consumeUInt32() throws ParseException {
         try {
            int var1 = TextFormat.parseUInt32(this.currentToken);
            this.nextToken();
            return var1;
         } catch (NumberFormatException var3) {
            throw this.integerParseException(var3);
         }
      }

      public long consumeUInt64() throws ParseException {
         try {
            long var1 = TextFormat.parseUInt64(this.currentToken);
            this.nextToken();
            return var1;
         } catch (NumberFormatException var4) {
            throw this.integerParseException(var4);
         }
      }

      int getColumn() {
         return this.column;
      }

      int getLine() {
         return this.line;
      }

      int getPreviousColumn() {
         return this.previousColumn;
      }

      int getPreviousLine() {
         return this.previousLine;
      }

      public boolean lookingAt(String var1) {
         return this.currentToken.equals(var1);
      }

      public boolean lookingAtInteger() {
         int var1 = this.currentToken.length();
         boolean var2 = false;
         if (var1 == 0) {
            return false;
         } else {
            char var3 = this.currentToken.charAt(0);
            if ('0' <= var3 && var3 <= '9' || var3 == '-' || var3 == '+') {
               var2 = true;
            }

            return var2;
         }
      }

      public void nextToken() {
         this.previousLine = this.line;

         for(this.previousColumn = this.column; this.pos < this.matcher.regionStart(); ++this.pos) {
            if (this.text.charAt(this.pos) == '\n') {
               ++this.line;
               this.column = 0;
            } else {
               ++this.column;
            }
         }

         if (this.matcher.regionStart() == this.matcher.regionEnd()) {
            this.currentToken = "";
         } else {
            this.matcher.usePattern(TOKEN);
            Matcher var1;
            if (this.matcher.lookingAt()) {
               this.currentToken = this.matcher.group();
               var1 = this.matcher;
               var1.region(var1.end(), this.matcher.regionEnd());
            } else {
               this.currentToken = String.valueOf(this.text.charAt(this.pos));
               var1 = this.matcher;
               var1.region(this.pos + 1, var1.regionEnd());
            }

            this.skipWhitespace();
         }

      }

      public ParseException parseException(String var1) {
         return new ParseException(this.line + 1, this.column + 1, var1);
      }

      public ParseException parseExceptionPreviousToken(String var1) {
         return new ParseException(this.previousLine + 1, this.previousColumn + 1, var1);
      }

      public boolean tryConsume(String var1) {
         if (this.currentToken.equals(var1)) {
            this.nextToken();
            return true;
         } else {
            return false;
         }
      }

      public boolean tryConsumeDouble() {
         try {
            this.consumeDouble();
            return true;
         } catch (ParseException var2) {
            return false;
         }
      }

      public boolean tryConsumeFloat() {
         try {
            this.consumeFloat();
            return true;
         } catch (ParseException var2) {
            return false;
         }
      }

      public boolean tryConsumeIdentifier() {
         try {
            this.consumeIdentifier();
            return true;
         } catch (ParseException var2) {
            return false;
         }
      }

      public boolean tryConsumeInt64() {
         try {
            this.consumeInt64();
            return true;
         } catch (ParseException var2) {
            return false;
         }
      }

      public boolean tryConsumeString() {
         try {
            this.consumeString();
            return true;
         } catch (ParseException var2) {
            return false;
         }
      }

      public boolean tryConsumeUInt64() {
         try {
            this.consumeUInt64();
            return true;
         } catch (ParseException var2) {
            return false;
         }
      }

      public UnknownFieldParseException unknownFieldParseExceptionPreviousToken(String var1, String var2) {
         return new UnknownFieldParseException(this.previousLine + 1, this.previousColumn + 1, var1, var2);
      }
   }

   public static class UnknownFieldParseException extends ParseException {
      private final String unknownField;

      public UnknownFieldParseException(int var1, int var2, String var3, String var4) {
         super(var1, var2, var4);
         this.unknownField = var3;
      }

      public UnknownFieldParseException(String var1) {
         this(-1, -1, "", var1);
      }

      public String getUnknownField() {
         return this.unknownField;
      }
   }
}
