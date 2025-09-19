package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

public class Internal {
   public static final byte[] EMPTY_BYTE_ARRAY;
   public static final ByteBuffer EMPTY_BYTE_BUFFER;

   static {
      byte[] var0 = new byte[0];
      EMPTY_BYTE_ARRAY = var0;
      EMPTY_BYTE_BUFFER = ByteBuffer.wrap(var0);
   }

   public static boolean isValidUtf8(byte[] var0) {
      return Utf8.isValidUtf8(var0);
   }

   public static String toStringUtf8(byte[] var0) {
      try {
         String var2 = new String(var0, "UTF-8");
         return var2;
      } catch (UnsupportedEncodingException var1) {
         throw new RuntimeException("UTF-8 not supported?", var1);
      }
   }

   public interface EnumLite {
      int getNumber();
   }

   public interface EnumLiteMap<T extends EnumLite> {
      T findValueByNumber(int var1);
   }
}
