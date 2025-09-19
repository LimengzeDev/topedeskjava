package com.coremedia.iso;

import java.nio.ByteBuffer;

public final class IsoTypeReaderVariable {
   public static long read(ByteBuffer var0, int var1) {
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 4) {
                  if (var1 == 8) {
                     return IsoTypeReader.readUInt64(var0);
                  }

                  StringBuilder var2 = new StringBuilder("I don't know how to read ");
                  var2.append(var1);
                  var2.append(" bytes");
                  throw new RuntimeException(var2.toString());
               }

               return IsoTypeReader.readUInt32(var0);
            }

            var1 = IsoTypeReader.readUInt24(var0);
         } else {
            var1 = IsoTypeReader.readUInt16(var0);
         }
      } else {
         var1 = IsoTypeReader.readUInt8(var0);
      }

      return (long)var1;
   }
}
