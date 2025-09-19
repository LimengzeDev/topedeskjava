package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

final class GeneralAppIdDecoder {
   private final StringBuilder buffer = new StringBuilder();
   private final CurrentParsingState current = new CurrentParsingState();
   private final BitArray information;

   GeneralAppIdDecoder(BitArray var1) {
      this.information = var1;
   }

   private DecodedChar decodeAlphanumeric(int var1) {
      int var3 = this.extractNumericValueFromBitArray(var1, 5);
      if (var3 == 15) {
         return new DecodedChar(var1 + 5, '$');
      } else if (var3 >= 5 && var3 < 15) {
         return new DecodedChar(var1 + 5, (char)(var3 + 48 - 5));
      } else {
         var3 = this.extractNumericValueFromBitArray(var1, 6);
         if (var3 >= 32 && var3 < 58) {
            return new DecodedChar(var1 + 6, (char)(var3 + 33));
         } else {
            char var2;
            switch (var3) {
               case 58:
                  var2 = '*';
                  break;
               case 59:
                  var2 = ',';
                  break;
               case 60:
                  var2 = '-';
                  break;
               case 61:
                  var2 = '.';
                  break;
               case 62:
                  var2 = '/';
                  break;
               default:
                  throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(var3)));
            }

            return new DecodedChar(var1 + 6, var2);
         }
      }
   }

   private DecodedChar decodeIsoIec646(int var1) throws FormatException {
      int var3 = this.extractNumericValueFromBitArray(var1, 5);
      if (var3 == 15) {
         return new DecodedChar(var1 + 5, '$');
      } else if (var3 >= 5 && var3 < 15) {
         return new DecodedChar(var1 + 5, (char)(var3 + 48 - 5));
      } else {
         var3 = this.extractNumericValueFromBitArray(var1, 7);
         if (var3 >= 64 && var3 < 90) {
            return new DecodedChar(var1 + 7, (char)(var3 + 1));
         } else if (var3 >= 90 && var3 < 116) {
            return new DecodedChar(var1 + 7, (char)(var3 + 7));
         } else {
            char var2;
            switch (this.extractNumericValueFromBitArray(var1, 8)) {
               case 232:
                  var2 = '!';
                  break;
               case 233:
                  var2 = '"';
                  break;
               case 234:
                  var2 = '%';
                  break;
               case 235:
                  var2 = '&';
                  break;
               case 236:
                  var2 = '\'';
                  break;
               case 237:
                  var2 = '(';
                  break;
               case 238:
                  var2 = ')';
                  break;
               case 239:
                  var2 = '*';
                  break;
               case 240:
                  var2 = '+';
                  break;
               case 241:
                  var2 = ',';
                  break;
               case 242:
                  var2 = '-';
                  break;
               case 243:
                  var2 = '.';
                  break;
               case 244:
                  var2 = '/';
                  break;
               case 245:
                  var2 = ':';
                  break;
               case 246:
                  var2 = ';';
                  break;
               case 247:
                  var2 = '<';
                  break;
               case 248:
                  var2 = '=';
                  break;
               case 249:
                  var2 = '>';
                  break;
               case 250:
                  var2 = '?';
                  break;
               case 251:
                  var2 = '_';
                  break;
               case 252:
                  var2 = ' ';
                  break;
               default:
                  throw FormatException.getFormatInstance();
            }

            return new DecodedChar(var1 + 8, var2);
         }
      }
   }

   private DecodedNumeric decodeNumeric(int var1) throws FormatException {
      int var2 = var1 + 7;
      if (var2 > this.information.getSize()) {
         var1 = this.extractNumericValueFromBitArray(var1, 4);
         return var1 == 0 ? new DecodedNumeric(this.information.getSize(), 10, 10) : new DecodedNumeric(this.information.getSize(), var1 - 1, 10);
      } else {
         var1 = this.extractNumericValueFromBitArray(var1, 7) - 8;
         return new DecodedNumeric(var2, var1 / 11, var1 % 11);
      }
   }

   static int extractNumericValueFromBitArray(BitArray var0, int var1, int var2) {
      int var5 = 0;

      int var3;
      int var4;
      for(var3 = 0; var5 < var2; var3 = var4) {
         var4 = var3;
         if (var0.get(var1 + var5)) {
            var4 = var3 | 1 << var2 - var5 - 1;
         }

         ++var5;
      }

      return var3;
   }

   private boolean isAlphaOr646ToNumericLatch(int var1) {
      int var2 = var1 + 3;
      if (var2 > this.information.getSize()) {
         return false;
      } else {
         while(var1 < var2) {
            if (this.information.get(var1)) {
               return false;
            }

            ++var1;
         }

         return true;
      }
   }

   private boolean isAlphaTo646ToAlphaLatch(int var1) {
      if (var1 + 1 > this.information.getSize()) {
         return false;
      } else {
         for(int var2 = 0; var2 < 5; ++var2) {
            int var3 = var2 + var1;
            if (var3 >= this.information.getSize()) {
               break;
            }

            if (var2 == 2) {
               if (!this.information.get(var1 + 2)) {
                  return false;
               }
            } else if (this.information.get(var3)) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean isNumericToAlphaNumericLatch(int var1) {
      if (var1 + 1 > this.information.getSize()) {
         return false;
      } else {
         for(int var2 = 0; var2 < 4; ++var2) {
            int var3 = var2 + var1;
            if (var3 >= this.information.getSize()) {
               break;
            }

            if (this.information.get(var3)) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean isStillAlpha(int var1) {
      if (var1 + 5 > this.information.getSize()) {
         return false;
      } else {
         int var2 = this.extractNumericValueFromBitArray(var1, 5);
         if (var2 >= 5 && var2 < 16) {
            return true;
         } else if (var1 + 6 > this.information.getSize()) {
            return false;
         } else {
            var1 = this.extractNumericValueFromBitArray(var1, 6);
            return var1 >= 16 && var1 < 63;
         }
      }
   }

   private boolean isStillIsoIec646(int var1) {
      if (var1 + 5 > this.information.getSize()) {
         return false;
      } else {
         int var2 = this.extractNumericValueFromBitArray(var1, 5);
         if (var2 >= 5 && var2 < 16) {
            return true;
         } else if (var1 + 7 > this.information.getSize()) {
            return false;
         } else {
            var2 = this.extractNumericValueFromBitArray(var1, 7);
            if (var2 >= 64 && var2 < 116) {
               return true;
            } else if (var1 + 8 > this.information.getSize()) {
               return false;
            } else {
               var1 = this.extractNumericValueFromBitArray(var1, 8);
               return var1 >= 232 && var1 < 253;
            }
         }
      }
   }

   private boolean isStillNumeric(int var1) {
      if (var1 + 7 > this.information.getSize()) {
         return var1 + 4 <= this.information.getSize();
      } else {
         int var2 = var1;

         while(true) {
            int var3 = var1 + 3;
            if (var2 >= var3) {
               return this.information.get(var3);
            }

            if (this.information.get(var2)) {
               return true;
            }

            ++var2;
         }
      }
   }

   private BlockParsedResult parseAlphaBlock() {
      while(this.isStillAlpha(this.current.getPosition())) {
         DecodedChar var1 = this.decodeAlphanumeric(this.current.getPosition());
         this.current.setPosition(var1.getNewPosition());
         if (var1.isFNC1()) {
            return new BlockParsedResult(new DecodedInformation(this.current.getPosition(), this.buffer.toString()), true);
         }

         this.buffer.append(var1.getValue());
      }

      if (this.isAlphaOr646ToNumericLatch(this.current.getPosition())) {
         this.current.incrementPosition(3);
         this.current.setNumeric();
      } else if (this.isAlphaTo646ToAlphaLatch(this.current.getPosition())) {
         if (this.current.getPosition() + 5 < this.information.getSize()) {
            this.current.incrementPosition(5);
         } else {
            this.current.setPosition(this.information.getSize());
         }

         this.current.setIsoIec646();
      }

      return new BlockParsedResult(false);
   }

   private DecodedInformation parseBlocks() throws FormatException {
      boolean var2;
      BlockParsedResult var3;
      boolean var4;
      do {
         int var1 = this.current.getPosition();
         if (this.current.isAlpha()) {
            var3 = this.parseAlphaBlock();
            var2 = var3.isFinished();
         } else if (this.current.isIsoIec646()) {
            var3 = this.parseIsoIec646Block();
            var2 = var3.isFinished();
         } else {
            var3 = this.parseNumericBlock();
            var2 = var3.isFinished();
         }

         if (var1 != this.current.getPosition()) {
            var4 = true;
         } else {
            var4 = false;
         }
      } while((var4 || var2) && !var2);

      return var3.getDecodedInformation();
   }

   private BlockParsedResult parseIsoIec646Block() throws FormatException {
      while(this.isStillIsoIec646(this.current.getPosition())) {
         DecodedChar var1 = this.decodeIsoIec646(this.current.getPosition());
         this.current.setPosition(var1.getNewPosition());
         if (var1.isFNC1()) {
            return new BlockParsedResult(new DecodedInformation(this.current.getPosition(), this.buffer.toString()), true);
         }

         this.buffer.append(var1.getValue());
      }

      if (this.isAlphaOr646ToNumericLatch(this.current.getPosition())) {
         this.current.incrementPosition(3);
         this.current.setNumeric();
      } else if (this.isAlphaTo646ToAlphaLatch(this.current.getPosition())) {
         if (this.current.getPosition() + 5 < this.information.getSize()) {
            this.current.incrementPosition(5);
         } else {
            this.current.setPosition(this.information.getSize());
         }

         this.current.setAlpha();
      }

      return new BlockParsedResult(false);
   }

   private BlockParsedResult parseNumericBlock() throws FormatException {
      while(this.isStillNumeric(this.current.getPosition())) {
         DecodedNumeric var1 = this.decodeNumeric(this.current.getPosition());
         this.current.setPosition(var1.getNewPosition());
         if (var1.isFirstDigitFNC1()) {
            DecodedInformation var2;
            if (var1.isSecondDigitFNC1()) {
               var2 = new DecodedInformation(this.current.getPosition(), this.buffer.toString());
            } else {
               var2 = new DecodedInformation(this.current.getPosition(), this.buffer.toString(), var1.getSecondDigit());
            }

            return new BlockParsedResult(var2, true);
         }

         this.buffer.append(var1.getFirstDigit());
         if (var1.isSecondDigitFNC1()) {
            return new BlockParsedResult(new DecodedInformation(this.current.getPosition(), this.buffer.toString()), true);
         }

         this.buffer.append(var1.getSecondDigit());
      }

      if (this.isNumericToAlphaNumericLatch(this.current.getPosition())) {
         this.current.setAlpha();
         this.current.incrementPosition(4);
      }

      return new BlockParsedResult(false);
   }

   String decodeAllCodes(StringBuilder var1, int var2) throws NotFoundException, FormatException {
      String var3 = null;

      while(true) {
         DecodedInformation var4 = this.decodeGeneralPurposeField(var2, var3);
         var3 = FieldParser.parseFieldsInGeneralPurpose(var4.getNewString());
         if (var3 != null) {
            var1.append(var3);
         }

         if (var4.isRemaining()) {
            var3 = String.valueOf(var4.getRemainingValue());
         } else {
            var3 = null;
         }

         if (var2 == var4.getNewPosition()) {
            return var1.toString();
         }

         var2 = var4.getNewPosition();
      }
   }

   DecodedInformation decodeGeneralPurposeField(int var1, String var2) throws FormatException {
      this.buffer.setLength(0);
      if (var2 != null) {
         this.buffer.append(var2);
      }

      this.current.setPosition(var1);
      DecodedInformation var3 = this.parseBlocks();
      return var3 != null && var3.isRemaining() ? new DecodedInformation(this.current.getPosition(), this.buffer.toString(), var3.getRemainingValue()) : new DecodedInformation(this.current.getPosition(), this.buffer.toString());
   }

   int extractNumericValueFromBitArray(int var1, int var2) {
      return extractNumericValueFromBitArray(this.information, var1, var2);
   }
}
