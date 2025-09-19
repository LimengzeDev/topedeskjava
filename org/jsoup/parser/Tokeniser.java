package org.jsoup.parser;

import java.util.Arrays;
import org.jsoup.helper.StringUtil;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Entities;

final class Tokeniser {
   private static final char[] notCharRefCharsSorted;
   static final char replacementChar = '�';
   static final int[] win1252Extensions;
   static final int win1252ExtensionsStart = 128;
   Token.Character charPending;
   private StringBuilder charsBuilder;
   private String charsString;
   private final int[] codepointHolder;
   Token.Comment commentPending;
   StringBuilder dataBuffer;
   Token.Doctype doctypePending;
   private Token emitPending;
   Token.EndTag endPending;
   private final ParseErrorList errors;
   private boolean isEmitPending;
   private String lastStartTag;
   private final int[] multipointHolder;
   private final CharacterReader reader;
   Token.StartTag startPending;
   private TokeniserState state;
   Token.Tag tagPending;

   static {
      char[] var0 = new char[]{'\t', '\n', '\r', '\f', ' ', '<', '&'};
      notCharRefCharsSorted = var0;
      win1252Extensions = new int[]{8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
      Arrays.sort(var0);
   }

   Tokeniser(CharacterReader var1, ParseErrorList var2) {
      this.state = TokeniserState.Data;
      this.isEmitPending = false;
      this.charsString = null;
      this.charsBuilder = new StringBuilder(1024);
      this.dataBuffer = new StringBuilder(1024);
      this.startPending = new Token.StartTag();
      this.endPending = new Token.EndTag();
      this.charPending = new Token.Character();
      this.doctypePending = new Token.Doctype();
      this.commentPending = new Token.Comment();
      this.codepointHolder = new int[1];
      this.multipointHolder = new int[2];
      this.reader = var1;
      this.errors = var2;
   }

   private void characterReferenceError(String var1) {
      if (this.errors.canAddError()) {
         this.errors.add(new ParseError(this.reader.pos(), "Invalid character reference: %s", new Object[]{var1}));
      }

   }

   void advanceTransition(TokeniserState var1) {
      this.reader.advance();
      this.state = var1;
   }

   String appropriateEndTagName() {
      return this.lastStartTag;
   }

   int[] consumeCharacterReference(Character var1, boolean var2) {
      if (this.reader.isEmpty()) {
         return null;
      } else if (var1 != null && var1 == this.reader.current()) {
         return null;
      } else if (this.reader.matchesAnySorted(notCharRefCharsSorted)) {
         return null;
      } else {
         int[] var6 = this.codepointHolder;
         this.reader.mark();
         String var8;
         int var11;
         if (this.reader.matchConsume("#")) {
            var2 = this.reader.matchConsumeIgnoreCase("X");
            CharacterReader var9 = this.reader;
            if (var2) {
               var8 = var9.consumeHexSequence();
            } else {
               var8 = var9.consumeDigitSequence();
            }

            if (var8.length() == 0) {
               this.characterReferenceError("numeric reference with no numerals");
               this.reader.rewindToMark();
               return null;
            } else {
               if (!this.reader.matchConsume(";")) {
                  this.characterReferenceError("missing semicolon");
               }

               byte var12;
               if (var2) {
                  var12 = 16;
               } else {
                  var12 = 10;
               }

               try {
                  var11 = Integer.valueOf(var8, var12);
               } catch (NumberFormatException var7) {
                  var11 = -1;
               }

               if (var11 != -1 && (var11 < 55296 || var11 > 57343) && var11 <= 1114111) {
                  int var4 = var11;
                  if (var11 >= 128) {
                     int[] var10 = win1252Extensions;
                     var4 = var11;
                     if (var11 < var10.length + 128) {
                        this.characterReferenceError("character is not a valid unicode code point");
                        var4 = var10[var11 - 128];
                     }
                  }

                  var6[0] = var4;
                  return var6;
               } else {
                  this.characterReferenceError("character outside of valid range");
                  var6[0] = 65533;
                  return var6;
               }
            }
         } else {
            var8 = this.reader.consumeLetterThenDigitSequence();
            boolean var5 = this.reader.matches(';');
            boolean var3;
            if (Entities.isBaseNamedEntity(var8) || Entities.isNamedEntity(var8) && var5) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (!var3) {
               this.reader.rewindToMark();
               if (var5) {
                  this.characterReferenceError(String.format("invalid named referenece '%s'", var8));
               }

               return null;
            } else if (var2 && (this.reader.matchesLetter() || this.reader.matchesDigit() || this.reader.matchesAny('=', '-', '_'))) {
               this.reader.rewindToMark();
               return null;
            } else {
               if (!this.reader.matchConsume(";")) {
                  this.characterReferenceError("missing semicolon");
               }

               var11 = Entities.codepointsForName(var8, this.multipointHolder);
               if (var11 == 1) {
                  var6[0] = this.multipointHolder[0];
                  return var6;
               } else if (var11 == 2) {
                  return this.multipointHolder;
               } else {
                  StringBuilder var13 = new StringBuilder();
                  var13.append("Unexpected characters returned for ");
                  var13.append(var8);
                  Validate.fail(var13.toString());
                  return this.multipointHolder;
               }
            }
         }
      }
   }

   void createCommentPending() {
      this.commentPending.reset();
   }

   void createDoctypePending() {
      this.doctypePending.reset();
   }

   Token.Tag createTagPending(boolean var1) {
      Token.Tag var2;
      if (var1) {
         var2 = this.startPending.reset();
      } else {
         var2 = this.endPending.reset();
      }

      this.tagPending = var2;
      return var2;
   }

   void createTempBuffer() {
      Token.reset(this.dataBuffer);
   }

   boolean currentNodeInHtmlNS() {
      return true;
   }

   void emit(char var1) {
      this.emit(String.valueOf(var1));
   }

   void emit(String var1) {
      if (this.charsString == null) {
         this.charsString = var1;
      } else {
         if (this.charsBuilder.length() == 0) {
            this.charsBuilder.append(this.charsString);
         }

         this.charsBuilder.append(var1);
      }

   }

   void emit(Token var1) {
      Validate.isFalse(this.isEmitPending, "There is an unread token pending!");
      this.emitPending = var1;
      this.isEmitPending = true;
      if (var1.type == Token.TokenType.StartTag) {
         this.lastStartTag = ((Token.StartTag)var1).tagName;
      } else if (var1.type == Token.TokenType.EndTag && ((Token.EndTag)var1).attributes != null) {
         this.error("Attributes incorrectly present on end tag");
      }

   }

   void emit(char[] var1) {
      this.emit(String.valueOf(var1));
   }

   void emit(int[] var1) {
      this.emit(new String(var1, 0, var1.length));
   }

   void emitCommentPending() {
      this.emit((Token)this.commentPending);
   }

   void emitDoctypePending() {
      this.emit((Token)this.doctypePending);
   }

   void emitTagPending() {
      this.tagPending.finaliseTag();
      this.emit((Token)this.tagPending);
   }

   void eofError(TokeniserState var1) {
      if (this.errors.canAddError()) {
         this.errors.add(new ParseError(this.reader.pos(), "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{var1}));
      }

   }

   void error(String var1) {
      if (this.errors.canAddError()) {
         this.errors.add(new ParseError(this.reader.pos(), var1));
      }

   }

   void error(TokeniserState var1) {
      if (this.errors.canAddError()) {
         this.errors.add(new ParseError(this.reader.pos(), "Unexpected character '%s' in input state [%s]", new Object[]{this.reader.current(), var1}));
      }

   }

   TokeniserState getState() {
      return this.state;
   }

   boolean isAppropriateEndTagToken() {
      boolean var1;
      if (this.lastStartTag != null && this.tagPending.name().equalsIgnoreCase(this.lastStartTag)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   Token read() {
      while(!this.isEmitPending) {
         this.state.read(this, this.reader);
      }

      if (this.charsBuilder.length() > 0) {
         String var2 = this.charsBuilder.toString();
         StringBuilder var4 = this.charsBuilder;
         var4.delete(0, var4.length());
         this.charsString = null;
         return this.charPending.data(var2);
      } else {
         String var1 = this.charsString;
         if (var1 != null) {
            Token.Character var3 = this.charPending.data(var1);
            this.charsString = null;
            return var3;
         } else {
            this.isEmitPending = false;
            return this.emitPending;
         }
      }
   }

   void transition(TokeniserState var1) {
      this.state = var1;
   }

   String unescapeEntities(boolean var1) {
      StringBuilder var2 = StringUtil.stringBuilder();

      while(true) {
         while(true) {
            do {
               if (this.reader.isEmpty()) {
                  return var2.toString();
               }

               var2.append(this.reader.consumeTo('&'));
            } while(!this.reader.matches('&'));

            this.reader.consume();
            int[] var3 = this.consumeCharacterReference((Character)null, var1);
            if (var3 != null && var3.length != 0) {
               var2.appendCodePoint(var3[0]);
               if (var3.length == 2) {
                  var2.appendCodePoint(var3[1]);
               }
            } else {
               var2.append('&');
            }
         }
      }
   }
}
