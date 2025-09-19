package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;

public class StringCodec implements ObjectSerializer, ObjectDeserializer {
   public static StringCodec instance = new StringCodec();

   private StringCodec() {
   }

   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      return var1.parseString();
   }

   public void write(JSONSerializer var1, Object var2, Object var3, Type var4) throws IOException {
      String var6 = (String)var2;
      SerializeWriter var5 = var1.out;
      if (var6 == null) {
         var5.writeNull();
      } else {
         var5.writeString(var6);
      }
   }
}
