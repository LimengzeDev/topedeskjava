package androidx.room.util;

import java.nio.ByteBuffer;
import java.util.UUID;

public final class UUIDUtil {
   private UUIDUtil() {
   }

   public static UUID convertByteToUUID(byte[] var0) {
      ByteBuffer var1 = ByteBuffer.wrap(var0);
      return new UUID(var1.getLong(), var1.getLong());
   }

   public static byte[] convertUUIDToByte(UUID var0) {
      ByteBuffer var1 = ByteBuffer.wrap(new byte[16]);
      var1.putLong(var0.getMostSignificantBits());
      var1.putLong(var0.getLeastSignificantBits());
      return var1.array();
   }
}
