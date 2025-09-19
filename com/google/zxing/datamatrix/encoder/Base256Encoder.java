package com.google.zxing.datamatrix.encoder;

final class Base256Encoder implements Encoder {
   private static char randomize255State(char var0, int var1) {
      var0 += var1 * 149 % 255 + 1;
      return var0 <= 255 ? (char)var0 : (char)(var0 - 256);
   }

   public void encode(EncoderContext var1) {
      StringBuilder var5 = new StringBuilder();
      byte var3 = 0;
      var5.append('\u0000');

      while(var1.hasMoreCharacters()) {
         var5.append(var1.getCurrentChar());
         ++var1.pos;
         if (HighLevelEncoder.lookAheadTest(var1.getMessage(), var1.pos, this.getEncodingMode()) != this.getEncodingMode()) {
            var1.signalEncoderChange(0);
            break;
         }
      }

      int var4 = var5.length() - 1;
      int var2 = var1.getCodewordCount() + var4 + 1;
      var1.updateSymbolInfo(var2);
      boolean var6;
      if (var1.getSymbolInfo().getDataCapacity() - var2 > 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var1.hasMoreCharacters() || var6) {
         if (var4 <= 249) {
            var5.setCharAt(0, (char)var4);
         } else {
            if (var4 > 1555) {
               throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(var4)));
            }

            var5.setCharAt(0, (char)(var4 / 250 + 249));
            var5.insert(1, (char)(var4 % 250));
         }
      }

      var4 = var5.length();

      for(var2 = var3; var2 < var4; ++var2) {
         var1.writeCodeword(randomize255State(var5.charAt(var2), var1.getCodewordCount() + 1));
      }

   }

   public int getEncodingMode() {
      return 5;
   }
}
