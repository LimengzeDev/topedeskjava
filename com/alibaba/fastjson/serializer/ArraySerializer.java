package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

final class ArraySerializer implements ObjectSerializer {
   private final ObjectSerializer compObjectSerializer;
   private final Class<?> componentType;

   ArraySerializer(Class<?> var1, ObjectSerializer var2) {
      this.componentType = var1;
      this.compObjectSerializer = var2;
   }

   public final void write(JSONSerializer var1, Object var2, Object var3, Type var4) throws IOException {
      SerializeWriter var81 = var1.out;
      if (var2 == null) {
         if ((var81.features & SerializerFeature.WriteNullListAsEmpty.mask) != 0) {
            var81.write("[]");
         } else {
            var81.writeNull();
         }

      } else {
         boolean var15 = var2 instanceof boolean[];
         int var8 = 0;
         int var10 = 0;
         byte var11 = 0;
         byte var13 = 0;
         byte var14 = 0;
         int var9 = 0;
         byte var12 = 0;
         if (var15) {
            boolean[] var80 = (boolean[])var2;
            var81.write(91);

            for(var8 = var12; var8 < var80.length; ++var8) {
               if (var8 != 0) {
                  var81.write(44);
               }

               var81.write(var80[var8]);
            }

            var81.write(93);
         } else if (var2 instanceof byte[]) {
            var81.writeByteArray((byte[])var2);
         } else if (var2 instanceof char[]) {
            var81.writeString(new String((char[])var2));
         } else if (var2 instanceof double[]) {
            double[] var79 = (double[])var2;
            var9 = var79.length - 1;
            if (var9 == -1) {
               var81.append("[]");
            } else {
               var81.write(91);

               double var5;
               while(var8 < var9) {
                  var5 = var79[var8];
                  if (Double.isNaN(var5)) {
                     var81.writeNull();
                  } else {
                     var81.append(Double.toString(var5));
                  }

                  var81.write(44);
                  ++var8;
               }

               var5 = var79[var9];
               if (Double.isNaN(var5)) {
                  var81.writeNull();
               } else {
                  var81.append(Double.toString(var5));
               }

               var81.write(93);
            }
         } else if (var2 instanceof float[]) {
            float[] var77 = (float[])var2;
            var9 = var77.length - 1;
            if (var9 == -1) {
               var81.append("[]");
            } else {
               var81.write(91);

               float var7;
               for(var8 = var10; var8 < var9; ++var8) {
                  var7 = var77[var8];
                  if (Float.isNaN(var7)) {
                     var81.writeNull();
                  } else {
                     var81.append(Float.toString(var7));
                  }

                  var81.write(44);
               }

               var7 = var77[var9];
               if (Float.isNaN(var7)) {
                  var81.writeNull();
               } else {
                  var81.append(Float.toString(var7));
               }

               var81.write(93);
            }
         } else if (var2 instanceof int[]) {
            int[] var76 = (int[])var2;
            var81.write(91);

            for(var8 = var11; var8 < var76.length; ++var8) {
               if (var8 != 0) {
                  var81.write(44);
               }

               var81.writeInt(var76[var8]);
            }

            var81.write(93);
         } else if (var2 instanceof long[]) {
            long[] var75 = (long[])var2;
            var81.write(91);

            for(var8 = var13; var8 < var75.length; ++var8) {
               if (var8 != 0) {
                  var81.write(44);
               }

               var81.writeLong(var75[var8]);
            }

            var81.write(93);
         } else if (var2 instanceof short[]) {
            short[] var74 = (short[])var2;
            var81.write(91);

            for(var8 = var14; var8 < var74.length; ++var8) {
               if (var8 != 0) {
                  var81.write(44);
               }

               var81.writeInt(var74[var8]);
            }

            var81.write(93);
         } else {
            Object[] var17 = (Object[])var2;
            var10 = var17.length;
            SerialContext var16 = var1.context;
            var1.setContext(var16, var2, var3, 0);

            label1592: {
               Throwable var10000;
               label1618: {
                  boolean var10001;
                  try {
                     var81.write(91);
                  } catch (Throwable var73) {
                     var10000 = var73;
                     var10001 = false;
                     break label1618;
                  }

                  var8 = var9;

                  while(true) {
                     if (var8 >= var10) {
                        try {
                           var81.write(93);
                           break label1592;
                        } catch (Throwable var67) {
                           var10000 = var67;
                           var10001 = false;
                           break;
                        }
                     }

                     if (var8 != 0) {
                        try {
                           var81.write(44);
                        } catch (Throwable var68) {
                           var10000 = var68;
                           var10001 = false;
                           break;
                        }
                     }

                     var3 = var17[var8];
                     if (var3 == null) {
                        label1576: {
                           try {
                              if (var81.isEnabled(SerializerFeature.WriteNullStringAsEmpty) && var2 instanceof String[]) {
                                 var81.writeString("");
                                 break label1576;
                              }
                           } catch (Throwable var71) {
                              var10000 = var71;
                              var10001 = false;
                              break;
                           }

                           try {
                              var81.append("null");
                           } catch (Throwable var70) {
                              var10000 = var70;
                              var10001 = false;
                              break;
                           }
                        }
                     } else {
                        label1631: {
                           try {
                              if (var3.getClass() == this.componentType) {
                                 this.compObjectSerializer.write(var1, var3, var8, (Type)null);
                                 break label1631;
                              }
                           } catch (Throwable var72) {
                              var10000 = var72;
                              var10001 = false;
                              break;
                           }

                           try {
                              var1.config.get(var3.getClass()).write(var1, var3, var8, (Type)null);
                           } catch (Throwable var69) {
                              var10000 = var69;
                              var10001 = false;
                              break;
                           }
                        }
                     }

                     ++var8;
                  }
               }

               Throwable var78 = var10000;
               var1.context = var16;
               throw var78;
            }

            var1.context = var16;
         }
      }
   }
}
