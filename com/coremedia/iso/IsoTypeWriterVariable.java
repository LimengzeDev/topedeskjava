package com.coremedia.iso;

import java.nio.ByteBuffer;

public final class IsoTypeWriterVariable {
   public static void write(long var0, ByteBuffer var2, int var3) {
      if (var3 != 1) {
         if (var3 != 2) {
            if (var3 != 3) {
               if (var3 != 4) {
                  if (var3 != 8) {
                     StringBuilder var4 = new StringBuilder("I don't know how to read ");
                     var4.append(var3);
                     var4.append(" bytes");
                     throw new RuntimeException(var4.toString());
                  }

                  IsoTypeWriter.writeUInt64(var2, var0);
               } else {
                  IsoTypeWriter.writeUInt32(var2, var0);
               }
            } else {
               IsoTypeWriter.writeUInt24(var2, (int)(var0 & 16777215L));
            }
         } else {
            IsoTypeWriter.writeUInt16(var2, (int)(var0 & 65535L));
         }
      } else {
         IsoTypeWriter.writeUInt8(var2, (int)(var0 & 255L));
      }

   }
}
