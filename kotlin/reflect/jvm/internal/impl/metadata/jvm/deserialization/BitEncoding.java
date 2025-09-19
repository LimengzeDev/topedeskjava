package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

public class BitEncoding {
   static final boolean $assertionsDisabled = false;
   private static final boolean FORCE_8TO7_ENCODING;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 1 && var0 != 3 && var0 != 6 && var0 != 8 && var0 != 10 && var0 != 12 && var0 != 14) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 1 && var0 != 3 && var0 != 6 && var0 != 8 && var0 != 10 && var0 != 12 && var0 != 14) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      if (var0 != 1 && var0 != 3 && var0 != 6 && var0 != 8 && var0 != 10 && var0 != 12 && var0 != 14) {
         var3[0] = "data";
      } else {
         var3[0] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
      }

      if (var0 != 1) {
         if (var0 != 3) {
            if (var0 != 6) {
               if (var0 != 8) {
                  if (var0 != 10) {
                     if (var0 != 12) {
                        if (var0 != 14) {
                           var3[1] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
                        } else {
                           var3[1] = "decode7to8";
                        }
                     } else {
                        var3[1] = "combineStringArrayIntoBytes";
                     }
                  } else {
                     var3[1] = "dropMarker";
                  }
               } else {
                  var3[1] = "decodeBytes";
               }
            } else {
               var3[1] = "splitBytesToStringArray";
            }
         } else {
            var3[1] = "encode8to7";
         }
      } else {
         var3[1] = "encodeBytes";
      }

      switch (var0) {
         case 1:
         case 3:
         case 6:
         case 8:
         case 10:
         case 12:
         case 14:
            break;
         case 2:
            var3[2] = "encode8to7";
            break;
         case 4:
            var3[2] = "addModuloByte";
            break;
         case 5:
            var3[2] = "splitBytesToStringArray";
            break;
         case 7:
            var3[2] = "decodeBytes";
            break;
         case 9:
            var3[2] = "dropMarker";
            break;
         case 11:
            var3[2] = "combineStringArrayIntoBytes";
            break;
         case 13:
            var3[2] = "decode7to8";
            break;
         default:
            var3[2] = "encodeBytes";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 1 && var0 != 3 && var0 != 6 && var0 != 8 && var0 != 10 && var0 != 12 && var0 != 14) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   static {
      String var0;
      try {
         var0 = System.getProperty("kotlin.jvm.serialization.use8to7");
      } catch (SecurityException var1) {
         var0 = null;
      }

      FORCE_8TO7_ENCODING = "true".equals(var0);
   }

   private BitEncoding() {
   }

   private static void addModuloByte(byte[] var0, int var1) {
      if (var0 == null) {
         $$$reportNull$$$0(4);
      }

      int var2 = 0;

      for(int var3 = var0.length; var2 < var3; ++var2) {
         var0[var2] = (byte)(var0[var2] + var1 & 127);
      }

   }

   private static byte[] combineStringArrayIntoBytes(String[] var0) {
      if (var0 == null) {
         $$$reportNull$$$0(11);
      }

      int var3 = var0.length;
      int var2 = 0;

      int var1;
      for(var1 = 0; var2 < var3; ++var2) {
         var1 += var0[var2].length();
      }

      byte[] var6 = new byte[var1];
      int var4 = var0.length;
      var1 = 0;

      for(var2 = 0; var1 < var4; ++var1) {
         String var7 = var0[var1];
         int var5 = var7.length();

         for(var3 = 0; var3 < var5; ++var2) {
            var6[var2] = (byte)var7.charAt(var3);
            ++var3;
         }
      }

      return var6;
   }

   private static byte[] decode7to8(byte[] var0) {
      if (var0 == null) {
         $$$reportNull$$$0(13);
      }

      int var5 = var0.length * 7 / 8;
      byte[] var8 = new byte[var5];
      int var3 = 0;
      int var2 = 0;

      for(int var1 = 0; var3 < var5; ++var3) {
         byte var6 = var0[var2];
         ++var2;
         byte var7 = var0[var2];
         int var4 = var1 + 1;
         var8[var3] = (byte)(((var6 & 255) >>> var1) + ((var7 & (1 << var4) - 1) << 7 - var1));
         if (var1 == 6) {
            ++var2;
            var1 = 0;
         } else {
            var1 = var4;
         }
      }

      return var8;
   }

   public static byte[] decodeBytes(String[] var0) {
      if (var0 == null) {
         $$$reportNull$$$0(7);
      }

      String[] var2 = var0;
      byte[] var3;
      if (var0.length > 0) {
         var2 = var0;
         if (!var0[0].isEmpty()) {
            char var1 = var0[0].charAt(0);
            if (var1 == 0) {
               var3 = UtfEncodingKt.stringsToBytes(dropMarker(var0));
               if (var3 == null) {
                  $$$reportNull$$$0(8);
               }

               return var3;
            }

            var2 = var0;
            if (var1 == '\uffff') {
               var2 = dropMarker(var0);
            }
         }
      }

      var3 = combineStringArrayIntoBytes(var2);
      addModuloByte(var3, 127);
      return decode7to8(var3);
   }

   private static String[] dropMarker(String[] var0) {
      if (var0 == null) {
         $$$reportNull$$$0(9);
      }

      var0 = (String[])var0.clone();
      var0[0] = var0[0].substring(1);
      if (var0 == null) {
         $$$reportNull$$$0(10);
      }

      return var0;
   }
}
