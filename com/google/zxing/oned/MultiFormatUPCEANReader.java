package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

public final class MultiFormatUPCEANReader extends OneDReader {
   private static final UPCEANReader[] EMPTY_READER_ARRAY = new UPCEANReader[0];
   private final UPCEANReader[] readers;

   public MultiFormatUPCEANReader(Map<DecodeHintType, ?> var1) {
      Collection var3;
      if (var1 == null) {
         var3 = null;
      } else {
         var3 = (Collection)var1.get(DecodeHintType.POSSIBLE_FORMATS);
      }

      ArrayList var2 = new ArrayList();
      if (var3 != null) {
         if (var3.contains(BarcodeFormat.EAN_13)) {
            var2.add(new EAN13Reader());
         } else if (var3.contains(BarcodeFormat.UPC_A)) {
            var2.add(new UPCAReader());
         }

         if (var3.contains(BarcodeFormat.EAN_8)) {
            var2.add(new EAN8Reader());
         }

         if (var3.contains(BarcodeFormat.UPC_E)) {
            var2.add(new UPCEReader());
         }
      }

      if (var2.isEmpty()) {
         var2.add(new EAN13Reader());
         var2.add(new EAN8Reader());
         var2.add(new UPCEReader());
      }

      this.readers = (UPCEANReader[])var2.toArray(EMPTY_READER_ARRAY);
   }

   public Result decodeRow(int var1, BitArray var2, Map<DecodeHintType, ?> var3) throws NotFoundException {
      int[] var9 = UPCEANReader.findStartGuardPattern(var2);
      UPCEANReader[] var10 = this.readers;
      int var7 = var10.length;

      for(int var4 = 0; var4 < var7; ++var4) {
         UPCEANReader var8 = var10[var4];

         boolean var5;
         Result var11;
         boolean var10001;
         label65: {
            label64: {
               try {
                  var11 = var8.decodeRow(var1, var2, var9, var3);
                  if (var11.getBarcodeFormat() == BarcodeFormat.EAN_13 && var11.getText().charAt(0) == '0') {
                     break label64;
                  }
               } catch (ReaderException var15) {
                  var10001 = false;
                  continue;
               }

               var5 = false;
               break label65;
            }

            var5 = true;
         }

         Collection var16;
         if (var3 == null) {
            var16 = null;
         } else {
            try {
               var16 = (Collection)var3.get(DecodeHintType.POSSIBLE_FORMATS);
            } catch (ReaderException var13) {
               var10001 = false;
               continue;
            }
         }

         boolean var6;
         label54: {
            label53: {
               if (var16 != null) {
                  try {
                     if (!var16.contains(BarcodeFormat.UPC_A)) {
                        break label53;
                     }
                  } catch (ReaderException var14) {
                     var10001 = false;
                     continue;
                  }
               }

               var6 = true;
               break label54;
            }

            var6 = false;
         }

         if (!var5 || !var6) {
            return var11;
         }

         try {
            Result var17 = new Result(var11.getText().substring(1), var11.getRawBytes(), var11.getResultPoints(), BarcodeFormat.UPC_A);
            var17.putAllMetadata(var11.getResultMetadata());
            return var17;
         } catch (ReaderException var12) {
            var10001 = false;
         }
      }

      throw NotFoundException.getNotFoundInstance();
   }

   public void reset() {
      UPCEANReader[] var3 = this.readers;
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1].reset();
      }

   }
}
