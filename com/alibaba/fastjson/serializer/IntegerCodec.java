package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;

public final class IntegerCodec implements ObjectSerializer, ObjectDeserializer {
   public static IntegerCodec instance = new IntegerCodec();

   private IntegerCodec() {
   }

   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexer var5 = var1.lexer;
      int var4 = var5.token();
      if (var4 == 8) {
         var5.nextToken(16);
         return null;
      } else {
         Object var10;
         StringBuilder var13;
         if (var4 == 2) {
            if (var2 != Long.TYPE && var2 != Long.class) {
               try {
                  var10 = var5.intValue();
               } catch (NumberFormatException var6) {
                  var13 = new StringBuilder();
                  var13.append("int value overflow, field : ");
                  var13.append(var3);
                  throw new JSONException(var13.toString(), var6);
               }
            } else {
               var10 = var5.longValue();
            }

            var5.nextToken(16);
         } else if (var4 == 3) {
            BigDecimal var12 = var5.decimalValue();
            var5.nextToken(16);
            if (var2 != Long.TYPE && var2 != Long.class) {
               var10 = var12.intValue();
            } else {
               var10 = var12.longValue();
            }
         } else {
            Object var14 = var1.parse();

            Exception var10000;
            label62: {
               boolean var10001;
               label61: {
                  try {
                     if (var2 == Long.TYPE) {
                        break label61;
                     }
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label62;
                  }

                  if (var2 != Long.class) {
                     try {
                        var10 = TypeUtils.castToInt(var14);
                        return var10;
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                        break label62;
                     }
                  }
               }

               try {
                  var10 = TypeUtils.castToLong(var14);
                  return var10;
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
               }
            }

            Exception var11 = var10000;
            var13 = new StringBuilder();
            var13.append("cast error, field : ");
            var13.append(var3);
            var13.append(", value ");
            var13.append(var14);
            throw new JSONException(var13.toString(), var11);
         }

         return var10;
      }
   }

   public void write(JSONSerializer var1, Object var2, Object var3, Type var4) throws IOException {
      SerializeWriter var7 = var1.out;
      Number var9 = (Number)var2;
      if (var9 == null) {
         if ((var7.features & SerializerFeature.WriteNullNumberAsZero.mask) != 0) {
            var7.write(48);
         } else {
            var7.writeNull();
         }

      } else {
         if (var2 instanceof Long) {
            var7.writeLong(var9.longValue());
         } else {
            var7.writeInt(var9.intValue());
         }

         if ((var7.features & SerializerFeature.WriteClassName.mask) != 0) {
            Class var8 = var9.getClass();
            if (var8 == Byte.class) {
               var7.write(66);
            } else if (var8 == Short.class) {
               var7.write(83);
            } else if (var8 == Long.class) {
               long var5 = var9.longValue();
               if (var5 <= 2147483647L && var5 >= -2147483648L && var4 != Long.class) {
                  var7.write(76);
               }
            }
         }

      }
   }
}
