package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;

public class BigDecimalCodec implements ObjectSerializer, ObjectDeserializer {
   public static final BigDecimalCodec instance = new BigDecimalCodec();

   private BigDecimalCodec() {
   }

   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexer var5 = var1.lexer;
      int var4 = var5.token();
      if (var4 == 2) {
         if (var2 == BigInteger.class) {
            String var8 = var5.numberString();
            var5.nextToken(16);
            return new BigInteger(var8, 10);
         } else {
            BigDecimal var7 = var5.decimalValue();
            var5.nextToken(16);
            return var7;
         }
      } else {
         Object var6;
         if (var4 == 3) {
            BigDecimal var9 = var5.decimalValue();
            var5.nextToken(16);
            var6 = var9;
            if (var2 == BigInteger.class) {
               var6 = var9.toBigInteger();
            }

            return var6;
         } else {
            var6 = var1.parse();
            if (var6 == null) {
               return null;
            } else {
               return var2 == BigInteger.class ? TypeUtils.castToBigInteger(var6) : TypeUtils.castToBigDecimal(var6);
            }
         }
      }
   }

   public void write(JSONSerializer var1, Object var2, Object var3, Type var4) throws IOException {
      SerializeWriter var5 = var1.out;
      if (var2 == null) {
         if ((var5.features & SerializerFeature.WriteNullNumberAsZero.mask) != 0) {
            var5.write(48);
         } else {
            var5.writeNull();
         }

      } else if (var2 instanceof BigInteger) {
         var5.write(((BigInteger)var2).toString());
      } else {
         BigDecimal var6 = (BigDecimal)var2;
         var5.write(var6.toString());
         if ((var5.features & SerializerFeature.WriteClassName.mask) != 0 && var4 != BigDecimal.class && var6.scale() == 0) {
            var5.write(46);
         }

      }
   }
}
