package okio;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.internal._ByteStringKt;

@Metadata(
   d1 = {"\u0000N\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a0\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001H\u0000\u001a \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0015H\u0000\u001a\u0019\u0010\u0017\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0015H\u0080\b\u001a\u0019\u0010\u0017\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0001H\u0080\b\u001a\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0000\u001a\u0015\u0010\u001a\u001a\u00020\u0001*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0001H\u0080\f\u001a\u0015\u0010\u001a\u001a\u00020\u0015*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015H\u0080\f\u001a\u0015\u0010\u001a\u001a\u00020\u0015*\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0015H\u0080\f\u001a\u0015\u0010\u001d\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u0001H\u0080\f\u001a\u0014\u0010\u0018\u001a\u00020\u0001*\u00020\u001f2\u0006\u0010 \u001a\u00020\u0001H\u0000\u001a\f\u0010!\u001a\u00020\u0001*\u00020\u0001H\u0000\u001a\f\u0010!\u001a\u00020\u0015*\u00020\u0015H\u0000\u001a\f\u0010!\u001a\u00020\"*\u00020\"H\u0000\u001a\u0015\u0010#\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0001H\u0080\f\u001a\u0015\u0010$\u001a\u00020\u0001*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0001H\u0080\f\u001a\u0015\u0010%\u001a\u00020\u0001*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0001H\u0080\f\u001a\f\u0010&\u001a\u00020'*\u00020\u001bH\u0000\u001a\f\u0010&\u001a\u00020'*\u00020\u0001H\u0000\u001a\f\u0010&\u001a\u00020'*\u00020\u0015H\u0000\u001a\u0015\u0010(\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0080\f\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u001c\u0010\u0004\u001a\u00020\u00058\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006)"},
   d2 = {"DEFAULT__ByteString_size", "", "getDEFAULT__ByteString_size", "()I", "DEFAULT__new_UnsafeCursor", "Lokio/Buffer$UnsafeCursor;", "getDEFAULT__new_UnsafeCursor$annotations", "()V", "getDEFAULT__new_UnsafeCursor", "()Lokio/Buffer$UnsafeCursor;", "arrayRangeEquals", "", "a", "", "aOffset", "b", "bOffset", "byteCount", "checkOffsetAndCount", "", "size", "", "offset", "minOf", "resolveDefaultParameter", "unsafeCursor", "and", "", "other", "leftRotate", "bitCount", "Lokio/ByteString;", "position", "reverseBytes", "", "rightRotate", "shl", "shr", "toHexString", "", "xor", "okio"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class _UtilKt {
   private static final int DEFAULT__ByteString_size = -1234567890;
   private static final Buffer.UnsafeCursor DEFAULT__new_UnsafeCursor = new Buffer.UnsafeCursor();

   public static final int and(byte var0, int var1) {
      return var0 & var1;
   }

   public static final long and(byte var0, long var1) {
      return (long)var0 & var1;
   }

   public static final long and(int var0, long var1) {
      return (long)var0 & var1;
   }

   public static final boolean arrayRangeEquals(byte[] var0, int var1, byte[] var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var0, "a");
      Intrinsics.checkNotNullParameter(var2, "b");
      if (var4 > 0) {
         int var5 = 0;

         while(true) {
            int var6 = var5 + 1;
            if (var0[var5 + var1] != var2[var5 + var3]) {
               return false;
            }

            if (var6 >= var4) {
               break;
            }

            var5 = var6;
         }
      }

      return true;
   }

   public static final void checkOffsetAndCount(long var0, long var2, long var4) {
      if ((var2 | var4) < 0L || var2 > var0 || var0 - var2 < var4) {
         StringBuilder var6 = new StringBuilder();
         var6.append("size=");
         var6.append(var0);
         var6.append(" offset=");
         var6.append(var2);
         var6.append(" byteCount=");
         var6.append(var4);
         throw new ArrayIndexOutOfBoundsException(var6.toString());
      }
   }

   public static final int getDEFAULT__ByteString_size() {
      return DEFAULT__ByteString_size;
   }

   public static final Buffer.UnsafeCursor getDEFAULT__new_UnsafeCursor() {
      return DEFAULT__new_UnsafeCursor;
   }

   // $FF: synthetic method
   public static void getDEFAULT__new_UnsafeCursor$annotations() {
   }

   public static final int leftRotate(int var0, int var1) {
      return var0 >>> 32 - var1 | var0 << var1;
   }

   public static final long minOf(int var0, long var1) {
      return Math.min((long)var0, var1);
   }

   public static final long minOf(long var0, int var2) {
      return Math.min(var0, (long)var2);
   }

   public static final int resolveDefaultParameter(ByteString var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var1 == DEFAULT__ByteString_size ? var0.size() : var1;
   }

   public static final Buffer.UnsafeCursor resolveDefaultParameter(Buffer.UnsafeCursor var0) {
      Intrinsics.checkNotNullParameter(var0, "unsafeCursor");
      Buffer.UnsafeCursor var1 = var0;
      if (var0 == DEFAULT__new_UnsafeCursor) {
         var1 = new Buffer.UnsafeCursor();
      }

      return var1;
   }

   public static final int reverseBytes(int var0) {
      return (var0 & 255) << 24 | (-16777216 & var0) >>> 24 | (16711680 & var0) >>> 8 | ('\uff00' & var0) << 8;
   }

   public static final long reverseBytes(long var0) {
      return (var0 & 255L) << 56 | (-72057594037927936L & var0) >>> 56 | (71776119061217280L & var0) >>> 40 | (280375465082880L & var0) >>> 24 | (1095216660480L & var0) >>> 8 | (4278190080L & var0) << 8 | (16711680L & var0) << 24 | (65280L & var0) << 40;
   }

   public static final short reverseBytes(short var0) {
      var0 &= 65535;
      return (short)((var0 & 255) << 8 | ('\uff00' & var0) >>> 8);
   }

   public static final long rightRotate(long var0, int var2) {
      return var0 << 64 - var2 | var0 >>> var2;
   }

   public static final int shl(byte var0, int var1) {
      return var0 << var1;
   }

   public static final int shr(byte var0, int var1) {
      return var0 >> var1;
   }

   public static final String toHexString(byte var0) {
      return StringsKt.concatToString(new char[]{_ByteStringKt.getHEX_DIGIT_CHARS()[var0 >> 4 & 15], _ByteStringKt.getHEX_DIGIT_CHARS()[var0 & 15]});
   }

   public static final String toHexString(int var0) {
      if (var0 == 0) {
         return "0";
      } else {
         char[] var3 = new char[8];
         char var1 = _ByteStringKt.getHEX_DIGIT_CHARS()[var0 >> 28 & 15];
         byte var2 = 0;
         var3[0] = var1;
         var3[1] = _ByteStringKt.getHEX_DIGIT_CHARS()[var0 >> 24 & 15];
         var3[2] = _ByteStringKt.getHEX_DIGIT_CHARS()[var0 >> 20 & 15];
         var3[3] = _ByteStringKt.getHEX_DIGIT_CHARS()[var0 >> 16 & 15];
         var3[4] = _ByteStringKt.getHEX_DIGIT_CHARS()[var0 >> 12 & 15];
         var3[5] = _ByteStringKt.getHEX_DIGIT_CHARS()[var0 >> 8 & 15];
         var3[6] = _ByteStringKt.getHEX_DIGIT_CHARS()[var0 >> 4 & 15];
         var3[7] = _ByteStringKt.getHEX_DIGIT_CHARS()[var0 & 15];

         for(var0 = var2; var0 < 8 && var3[var0] == '0'; ++var0) {
         }

         return StringsKt.concatToString(var3, var0, 8);
      }
   }

   public static final String toHexString(long var0) {
      if (var0 == 0L) {
         return "0";
      } else {
         char[] var4 = new char[16];
         char var2 = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 >> 60 & 15L)];
         int var3 = 0;
         var4[0] = var2;
         var4[1] = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 >> 56 & 15L)];
         var4[2] = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 >> 52 & 15L)];
         var4[3] = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 >> 48 & 15L)];
         var4[4] = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 >> 44 & 15L)];
         var4[5] = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 >> 40 & 15L)];
         var4[6] = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 >> 36 & 15L)];
         var4[7] = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 >> 32 & 15L)];
         var4[8] = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 >> 28 & 15L)];
         var4[9] = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 >> 24 & 15L)];
         var4[10] = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 >> 20 & 15L)];
         var4[11] = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 >> 16 & 15L)];
         var4[12] = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 >> 12 & 15L)];
         var4[13] = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 >> 8 & 15L)];
         var4[14] = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 >> 4 & 15L)];

         for(var4[15] = _ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 & 15L)]; var3 < 16 && var4[var3] == '0'; ++var3) {
         }

         return StringsKt.concatToString(var4, var3, 16);
      }
   }

   public static final byte xor(byte var0, byte var1) {
      return (byte)(var0 ^ var1);
   }
}
