package com.google.zxing.datamatrix.encoder;

final class EdifactEncoder implements Encoder {
   private static void encodeChar(char var0, StringBuilder var1) {
      if (var0 >= ' ' && var0 <= '?') {
         var1.append(var0);
      } else if (var0 >= '@' && var0 <= '^') {
         var1.append((char)(var0 - 64));
      } else {
         HighLevelEncoder.illegalCharacter(var0);
      }
   }

   private static String encodeToCodewords(CharSequence var0, int var1) {
      int var8 = var0.length() - var1;
      if (var8 != 0) {
         char var9 = var0.charAt(var1);
         char var7 = 0;
         char var5;
         if (var8 >= 2) {
            var5 = var0.charAt(var1 + 1);
         } else {
            var5 = 0;
         }

         char var6;
         if (var8 >= 3) {
            var6 = var0.charAt(var1 + 2);
         } else {
            var6 = 0;
         }

         if (var8 >= 4) {
            var7 = var0.charAt(var1 + 3);
         }

         var1 = (var9 << 18) + (var5 << 12) + (var6 << 6) + var7;
         char var2 = (char)(var1 >> 16 & 255);
         char var4 = (char)(var1 >> 8 & 255);
         char var3 = (char)(var1 & 255);
         StringBuilder var10 = new StringBuilder(3);
         var10.append(var2);
         if (var8 >= 2) {
            var10.append(var4);
         }

         if (var8 >= 3) {
            var10.append(var3);
         }

         return var10.toString();
      } else {
         throw new IllegalStateException("StringBuilder must not be empty");
      }
   }

   private static void handleEOD(EncoderContext var0, CharSequence var1) {
      Throwable var10000;
      label918: {
         int var6;
         boolean var10001;
         try {
            var6 = var1.length();
         } catch (Throwable var96) {
            var10000 = var96;
            var10001 = false;
            break label918;
         }

         if (var6 == 0) {
            var0.signalEncoderChange(0);
            return;
         }

         boolean var3 = true;
         int var4;
         if (var6 == 1) {
            int var5;
            try {
               var0.updateSymbolInfo();
               var4 = var0.getSymbolInfo().getDataCapacity() - var0.getCodewordCount();
               var5 = var0.getRemainingCharacters();
            } catch (Throwable var95) {
               var10000 = var95;
               var10001 = false;
               break label918;
            }

            int var2 = var4;
            if (var5 > var4) {
               try {
                  var0.updateSymbolInfo(var0.getCodewordCount() + 1);
                  var4 = var0.getSymbolInfo().getDataCapacity();
                  var2 = var0.getCodewordCount();
               } catch (Throwable var94) {
                  var10000 = var94;
                  var10001 = false;
                  break label918;
               }

               var2 = var4 - var2;
            }

            if (var5 <= var2 && var2 <= 2) {
               var0.signalEncoderChange(0);
               return;
            }
         }

         if (var6 <= 4) {
            label920: {
               var4 = var6 - 1;

               String var97;
               boolean var100;
               label898: {
                  label897: {
                     try {
                        var97 = encodeToCodewords(var1, 0);
                        if (!(var0.hasMoreCharacters() ^ true)) {
                           break label897;
                        }
                     } catch (Throwable var92) {
                        var10000 = var92;
                        var10001 = false;
                        break label920;
                     }

                     if (var4 <= 2) {
                        var100 = var3;
                        break label898;
                     }
                  }

                  var100 = false;
               }

               var3 = var100;
               if (var4 <= 2) {
                  label921: {
                     try {
                        var0.updateSymbolInfo(var0.getCodewordCount() + var4);
                     } catch (Throwable var90) {
                        var10000 = var90;
                        var10001 = false;
                        break label920;
                     }

                     var3 = var100;

                     try {
                        if (var0.getSymbolInfo().getDataCapacity() - var0.getCodewordCount() < 3) {
                           break label921;
                        }

                        var0.updateSymbolInfo(var0.getCodewordCount() + var97.length());
                     } catch (Throwable var91) {
                        var10000 = var91;
                        var10001 = false;
                        break label920;
                     }

                     var3 = false;
                  }
               }

               if (var3) {
                  try {
                     var0.resetSymbolInfo();
                     var0.pos -= var4;
                  } catch (Throwable var89) {
                     var10000 = var89;
                     var10001 = false;
                     break label920;
                  }
               } else {
                  try {
                     var0.writeCodewords(var97);
                  } catch (Throwable var88) {
                     var10000 = var88;
                     var10001 = false;
                     break label920;
                  }
               }

               var0.signalEncoderChange(0);
               return;
            }
         } else {
            label902:
            try {
               IllegalStateException var99 = new IllegalStateException("Count must not exceed 4");
               throw var99;
            } catch (Throwable var93) {
               var10000 = var93;
               var10001 = false;
               break label902;
            }
         }
      }

      Throwable var98 = var10000;
      var0.signalEncoderChange(0);
      throw var98;
   }

   public void encode(EncoderContext var1) {
      StringBuilder var2 = new StringBuilder();

      while(var1.hasMoreCharacters()) {
         encodeChar(var1.getCurrentChar(), var2);
         ++var1.pos;
         if (var2.length() >= 4) {
            var1.writeCodewords(encodeToCodewords(var2, 0));
            var2.delete(0, 4);
            if (HighLevelEncoder.lookAheadTest(var1.getMessage(), var1.pos, this.getEncodingMode()) != this.getEncodingMode()) {
               var1.signalEncoderChange(0);
               break;
            }
         }
      }

      var2.append('\u001f');
      handleEOD(var1, var2);
   }

   public int getEncodingMode() {
      return 4;
   }
}
