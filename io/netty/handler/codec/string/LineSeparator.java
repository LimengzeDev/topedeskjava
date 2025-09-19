package io.netty.handler.codec.string;

import io.netty.buffer.ByteBufUtil;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public final class LineSeparator {
   public static final LineSeparator DEFAULT;
   public static final LineSeparator UNIX;
   public static final LineSeparator WINDOWS;
   private final String value;

   static {
      DEFAULT = new LineSeparator(StringUtil.NEWLINE);
      UNIX = new LineSeparator("\n");
      WINDOWS = new LineSeparator("\r\n");
   }

   public LineSeparator(String var1) {
      this.value = (String)ObjectUtil.checkNotNull(var1, "lineSeparator");
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof LineSeparator)) {
         return false;
      } else {
         LineSeparator var3 = (LineSeparator)var1;
         String var4 = this.value;
         String var5 = var3.value;
         if (var4 != null) {
            var2 = var4.equals(var5);
         } else if (var5 != null) {
            var2 = false;
         }

         return var2;
      }
   }

   public int hashCode() {
      String var2 = this.value;
      int var1;
      if (var2 != null) {
         var1 = var2.hashCode();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public String toString() {
      return ByteBufUtil.hexDump(this.value.getBytes(CharsetUtil.UTF_8));
   }

   public String value() {
      return this.value;
   }
}
