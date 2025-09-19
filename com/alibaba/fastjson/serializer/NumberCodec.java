package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.DecimalFormat;

public class NumberCodec implements ObjectSerializer, ObjectDeserializer {
   public static final NumberCodec instance = new NumberCodec();
   private DecimalFormat decimalFormat;

   private NumberCodec() {
      this.decimalFormat = null;
   }

   public NumberCodec(String var1) {
      this(new DecimalFormat(var1));
   }

   public NumberCodec(DecimalFormat var1) {
      this.decimalFormat = null;
      this.decimalFormat = var1;
   }

   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexer var10 = var1.lexer;
      int var4 = var10.token();
      String var8;
      if (var4 == 2) {
         if (var2 != Double.TYPE && var2 != Double.class) {
            if (var2 != Float.TYPE && var2 != Float.class) {
               long var5 = var10.longValue();
               var10.nextToken(16);
               if (var2 != Short.TYPE && var2 != Short.class) {
                  if (var2 != Byte.TYPE && var2 != Byte.class) {
                     return var5 >= -2147483648L && var5 <= 2147483647L ? (int)var5 : var5;
                  } else {
                     return (byte)((int)var5);
                  }
               } else {
                  return (short)((int)var5);
               }
            } else {
               var8 = var10.numberString();
               var10.nextToken(16);
               return Float.parseFloat(var8);
            }
         } else {
            var8 = var10.numberString();
            var10.nextToken(16);
            return Double.parseDouble(var8);
         }
      } else if (var4 == 3) {
         if (var2 != Double.TYPE && var2 != Double.class) {
            if (var2 != Float.TYPE && var2 != Float.class) {
               BigDecimal var9 = var10.decimalValue();
               var10.nextToken(16);
               if (var2 != Short.TYPE && var2 != Short.class) {
                  return var2 != Byte.TYPE && var2 != Byte.class ? var9 : var9.byteValue();
               } else {
                  return var9.shortValue();
               }
            } else {
               var8 = var10.numberString();
               var10.nextToken(16);
               return Float.parseFloat(var8);
            }
         } else {
            var8 = var10.numberString();
            var10.nextToken(16);
            return Double.parseDouble(var8);
         }
      } else {
         Object var7 = var1.parse();
         if (var7 == null) {
            return null;
         } else if (var2 != Double.TYPE && var2 != Double.class) {
            if (var2 != Float.TYPE && var2 != Float.class) {
               if (var2 != Short.TYPE && var2 != Short.class) {
                  return var2 != Byte.TYPE && var2 != Byte.class ? TypeUtils.castToBigDecimal(var7) : TypeUtils.castToByte(var7);
               } else {
                  return TypeUtils.castToShort(var7);
               }
            } else {
               return TypeUtils.castToFloat(var7);
            }
         } else {
            return TypeUtils.castToDouble(var7);
         }
      }
   }

   public void write(JSONSerializer var1, Object var2, Object var3, Type var4) throws IOException {
      SerializeWriter var11 = var1.out;
      if (var2 == null) {
         if ((var11.features & SerializerFeature.WriteNullNumberAsZero.mask) != 0) {
            var11.write(48);
         } else {
            var11.writeNull();
         }

      } else {
         String var9;
         String var10;
         if (var2 instanceof Float) {
            float var7 = (Float)var2;
            if (Float.isNaN(var7)) {
               var11.writeNull();
            } else if (Float.isInfinite(var7)) {
               var11.writeNull();
            } else {
               var10 = Float.toString(var7);
               var9 = var10;
               if (var10.endsWith(".0")) {
                  var9 = var10.substring(0, var10.length() - 2);
               }

               var11.write(var9);
               if ((var11.features & SerializerFeature.WriteClassName.mask) != 0) {
                  var11.write(70);
               }
            }

         } else {
            double var5 = (Double)var2;
            if (Double.isNaN(var5)) {
               var11.writeNull();
            } else if (Double.isInfinite(var5)) {
               var11.writeNull();
            } else {
               DecimalFormat var8 = this.decimalFormat;
               if (var8 == null) {
                  var10 = Double.toString(var5);
                  var9 = var10;
                  if (var10.endsWith(".0")) {
                     var9 = var10.substring(0, var10.length() - 2);
                  }
               } else {
                  var9 = var8.format(var5);
               }

               var11.append(var9);
               if ((var11.features & SerializerFeature.WriteClassName.mask) != 0) {
                  var11.write(68);
               }
            }

         }
      }
   }
}
