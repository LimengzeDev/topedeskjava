package io.netty.handler.codec.compression;

import com.jcraft.jzlib.Deflater;
import com.jcraft.jzlib.Inflater;
import com.jcraft.jzlib.JZlib;

final class ZlibUtil {
   private ZlibUtil() {
   }

   static JZlib.WrapperType convertWrapperType(ZlibWrapper var0) {
      int var1 = null.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[var0.ordinal()];
      JZlib.WrapperType var2;
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 4) {
                  throw new Error();
               }

               var2 = JZlib.W_ANY;
            } else {
               var2 = JZlib.W_GZIP;
            }
         } else {
            var2 = JZlib.W_ZLIB;
         }
      } else {
         var2 = JZlib.W_NONE;
      }

      return var2;
   }

   static CompressionException deflaterException(Deflater var0, String var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(" (");
      var3.append(var2);
      var3.append(')');
      String var4;
      if (var0.msg != null) {
         StringBuilder var5 = new StringBuilder();
         var5.append(": ");
         var5.append(var0.msg);
         var4 = var5.toString();
      } else {
         var4 = "";
      }

      var3.append(var4);
      return new CompressionException(var3.toString());
   }

   static void fail(Deflater var0, String var1, int var2) {
      throw deflaterException(var0, var1, var2);
   }

   static void fail(Inflater var0, String var1, int var2) {
      throw inflaterException(var0, var1, var2);
   }

   static DecompressionException inflaterException(Inflater var0, String var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(" (");
      var3.append(var2);
      var3.append(')');
      String var4;
      if (var0.msg != null) {
         StringBuilder var5 = new StringBuilder();
         var5.append(": ");
         var5.append(var0.msg);
         var4 = var5.toString();
      } else {
         var4 = "";
      }

      var3.append(var4);
      return new DecompressionException(var3.toString());
   }

   static int wrapperOverhead(ZlibWrapper var0) {
      int var3 = null.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[var0.ordinal()];
      byte var2 = 2;
      byte var1;
      if (var3 != 1) {
         var1 = var2;
         if (var3 != 2) {
            if (var3 != 3) {
               if (var3 != 4) {
                  throw new Error();
               }

               var1 = var2;
            } else {
               var1 = 10;
            }
         }
      } else {
         var1 = 0;
      }

      return var1;
   }
}
