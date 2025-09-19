package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;
import java.util.Map;
import java.util.Objects;

public final class AsciiHeadersEncoder {
   private final ByteBuf buf;
   private final NewlineType newlineType;
   private final SeparatorType separatorType;

   public AsciiHeadersEncoder(ByteBuf var1) {
      this(var1, AsciiHeadersEncoder.SeparatorType.COLON_SPACE, AsciiHeadersEncoder.NewlineType.CRLF);
   }

   public AsciiHeadersEncoder(ByteBuf var1, SeparatorType var2, NewlineType var3) {
      Objects.requireNonNull(var1, "buf");
      Objects.requireNonNull(var2, "separatorType");
      Objects.requireNonNull(var3, "newlineType");
      this.buf = var1;
      this.separatorType = var2;
      this.newlineType = var3;
   }

   private static void writeAscii(ByteBuf var0, int var1, CharSequence var2) {
      if (var2 instanceof AsciiString) {
         ByteBufUtil.copy((AsciiString)var2, 0, var0, var1, var2.length());
      } else {
         var0.setCharSequence(var1, var2, CharsetUtil.US_ASCII);
      }

   }

   public void encode(Map.Entry<CharSequence, CharSequence> var1) {
      CharSequence var5 = (CharSequence)var1.getKey();
      CharSequence var6 = (CharSequence)var1.getValue();
      ByteBuf var7 = this.buf;
      int var2 = var5.length();
      int var3 = var6.length();
      int var4 = var7.writerIndex();
      var7.ensureWritable(var2 + var3 + 4);
      writeAscii(var7, var4, var5);
      var2 += var4;
      var4 = null.$SwitchMap$io$netty$handler$codec$AsciiHeadersEncoder$SeparatorType[this.separatorType.ordinal()];
      if (var4 != 1) {
         if (var4 != 2) {
            throw new Error();
         }

         var4 = var2 + 1;
         var7.setByte(var2, 58);
         var2 = var4 + 1;
         var7.setByte(var4, 32);
      } else {
         var7.setByte(var2, 58);
         ++var2;
      }

      writeAscii(var7, var2, var6);
      var2 += var3;
      var3 = null.$SwitchMap$io$netty$handler$codec$AsciiHeadersEncoder$NewlineType[this.newlineType.ordinal()];
      if (var3 != 1) {
         if (var3 != 2) {
            throw new Error();
         }

         var3 = var2 + 1;
         var7.setByte(var2, 13);
         var2 = var3 + 1;
         var7.setByte(var3, 10);
      } else {
         var7.setByte(var2, 10);
         ++var2;
      }

      var7.writerIndex(var2);
   }

   public static enum NewlineType {
      private static final NewlineType[] $VALUES;
      CRLF,
      LF;

      static {
         NewlineType var0 = new NewlineType("LF", 0);
         LF = var0;
         NewlineType var1 = new NewlineType("CRLF", 1);
         CRLF = var1;
         $VALUES = new NewlineType[]{var0, var1};
      }
   }

   public static enum SeparatorType {
      private static final SeparatorType[] $VALUES;
      COLON,
      COLON_SPACE;

      static {
         SeparatorType var1 = new SeparatorType("COLON", 0);
         COLON = var1;
         SeparatorType var0 = new SeparatorType("COLON_SPACE", 1);
         COLON_SPACE = var0;
         $VALUES = new SeparatorType[]{var1, var0};
      }
   }
}
