package net.bytebuddy.jar.asm;

public final class TypePath {
   public static final int ARRAY_ELEMENT = 0;
   public static final int INNER_TYPE = 1;
   public static final int TYPE_ARGUMENT = 3;
   public static final int WILDCARD_BOUND = 2;
   private final byte[] typePathContainer;
   private final int typePathOffset;

   TypePath(byte[] var1, int var2) {
      this.typePathContainer = var1;
      this.typePathOffset = var2;
   }

   public static TypePath fromString(String var0) {
      if (var0 != null && var0.length() != 0) {
         int var4 = var0.length();
         ByteVector var5 = new ByteVector(var4);
         var5.putByte(0);
         int var2 = 0;

         while(true) {
            while(true) {
               while(true) {
                  while(var2 < var4) {
                     int var1 = var2 + 1;
                     char var7 = var0.charAt(var2);
                     if (var7 != '[') {
                        if (var7 != '.') {
                           if (var7 != '*') {
                              if (var7 < '0' || var7 > '9') {
                                 throw new IllegalArgumentException();
                              }

                              int var3 = var7 - 48;

                              while(true) {
                                 var2 = var1;
                                 if (var1 >= var4) {
                                    break;
                                 }

                                 var2 = var1 + 1;
                                 char var6 = var0.charAt(var1);
                                 if (var6 < '0' || var6 > '9') {
                                    if (var6 != ';') {
                                       throw new IllegalArgumentException();
                                    }
                                    break;
                                 }

                                 var3 = var3 * 10 + var6 - 48;
                                 var1 = var2;
                              }

                              var5.put11(3, var3);
                           } else {
                              var5.put11(2, 0);
                              var2 = var1;
                           }
                        } else {
                           var5.put11(1, 0);
                           var2 = var1;
                        }
                     } else {
                        var5.put11(0, 0);
                        var2 = var1;
                     }
                  }

                  var5.data[0] = (byte)(var5.length / 2);
                  return new TypePath(var5.data, 0);
               }
            }
         }
      } else {
         return null;
      }
   }

   static void put(TypePath var0, ByteVector var1) {
      if (var0 == null) {
         var1.putByte(0);
      } else {
         byte[] var3 = var0.typePathContainer;
         int var2 = var0.typePathOffset;
         var1.putByteArray(var3, var2, var3[var2] * 2 + 1);
      }

   }

   public int getLength() {
      return this.typePathContainer[this.typePathOffset];
   }

   public int getStep(int var1) {
      return this.typePathContainer[this.typePathOffset + var1 * 2 + 1];
   }

   public int getStepArgument(int var1) {
      return this.typePathContainer[this.typePathOffset + var1 * 2 + 2];
   }

   public String toString() {
      int var2 = this.getLength();
      StringBuilder var4 = new StringBuilder(var2 * 2);

      for(int var1 = 0; var1 < var2; ++var1) {
         int var3 = this.getStep(var1);
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 != 3) {
                     throw new AssertionError();
                  }

                  var4.append(this.getStepArgument(var1));
                  var4.append(';');
               } else {
                  var4.append('*');
               }
            } else {
               var4.append('.');
            }
         } else {
            var4.append('[');
         }
      }

      return var4.toString();
   }
}
