package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Type;

public final class ArrayCodec implements ObjectSerializer, ObjectDeserializer {
   public static final ArrayCodec instance = new ArrayCodec();

   private ArrayCodec() {
   }

   private <T> T toObjectArray(DefaultJSONParser var1, Class<?> var2, JSONArray var3) {
      if (var3 == null) {
         return null;
      } else {
         int var5 = var3.size();
         Object var7 = Array.newInstance(var2, var5);

         for(int var4 = 0; var4 < var5; ++var4) {
            Object var6 = var3.get(var4);
            if (var6 == var3) {
               Array.set(var7, var4, var7);
            } else {
               if (var2.isArray()) {
                  if (!var2.isInstance(var6)) {
                     var6 = this.toObjectArray(var1, var2, (JSONArray)var6);
                  }
               } else {
                  var6 = TypeUtils.cast(var6, var2, var1.config);
               }

               Array.set(var7, var4, var6);
            }
         }

         var3.setRelatedArray(var7);
         var3.setComponentType(var2);
         return var7;
      }
   }

   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexer var5 = var1.lexer;
      int var4 = var5.token();
      if (var4 == 8) {
         var5.nextToken(16);
         return null;
      } else if (var2 == char[].class) {
         if (var4 == 4) {
            String var8 = var5.stringVal();
            var5.nextToken(16);
            return var8.toCharArray();
         } else if (var4 == 2) {
            Number var7 = var5.integerValue();
            var5.nextToken(16);
            return var7.toString().toCharArray();
         } else {
            return JSON.toJSONString(var1.parse()).toCharArray();
         }
      } else if (var4 == 4) {
         byte[] var6 = var5.bytesValue();
         var5.nextToken(16);
         return var6;
      } else {
         Class var10 = ((Class)var2).getComponentType();
         JSONArray var9 = new JSONArray();
         var1.parseArray(var10, var9, var3);
         return this.toObjectArray(var1, var10, var9);
      }
   }

   public final void write(JSONSerializer var1, Object var2, Object var3, Type var4) throws IOException {
      SerializeWriter var10 = var1.out;
      Object[] var11 = (Object[])var2;
      if (var2 == null) {
         if ((var10.features & SerializerFeature.WriteNullListAsEmpty.mask) != 0) {
            var10.write("[]");
         } else {
            var10.writeNull();
         }

      } else {
         int var8 = var11.length;
         int var7 = var8 - 1;
         if (var7 == -1) {
            var10.append("[]");
         } else {
            SerialContext var9 = var1.context;
            byte var6 = 0;
            int var5 = 0;
            var1.setContext(var9, var2, var3, 0);

            Throwable var10000;
            label2073: {
               boolean var10001;
               label2093: {
                  try {
                     var10.write(91);
                     if ((var10.features & SerializerFeature.PrettyFormat.mask) != 0) {
                        var1.incrementIndent();
                        var1.println();
                        break label2093;
                     }
                  } catch (Throwable var222) {
                     var10000 = var222;
                     var10001 = false;
                     break label2073;
                  }

                  Class var225 = null;
                  ObjectSerializer var223 = null;

                  for(var5 = var6; var5 < var7; ++var5) {
                     Object var12 = var11[var5];
                     if (var12 == null) {
                        try {
                           var10.append("null,");
                        } catch (Throwable var214) {
                           var10000 = var214;
                           var10001 = false;
                           break label2073;
                        }
                     } else {
                        label2091: {
                           try {
                              if (var1.references != null && var1.references.containsKey(var12)) {
                                 var1.writeReference(var12);
                                 break label2091;
                              }
                           } catch (Throwable var219) {
                              var10000 = var219;
                              var10001 = false;
                              break label2073;
                           }

                           Class var226;
                           try {
                              var226 = var12.getClass();
                           } catch (Throwable var218) {
                              var10000 = var218;
                              var10001 = false;
                              break label2073;
                           }

                           if (var226 == var225) {
                              try {
                                 var223.write(var1, var12, (Object)null, (Type)null);
                              } catch (Throwable var217) {
                                 var10000 = var217;
                                 var10001 = false;
                                 break label2073;
                              }
                           } else {
                              try {
                                 var223 = var1.config.get(var226);
                                 var223.write(var1, var12, (Object)null, (Type)null);
                              } catch (Throwable var216) {
                                 var10000 = var216;
                                 var10001 = false;
                                 break label2073;
                              }

                              var225 = var226;
                           }
                        }

                        try {
                           var10.write(44);
                        } catch (Throwable var215) {
                           var10000 = var215;
                           var10001 = false;
                           break label2073;
                        }
                     }
                  }

                  var2 = var11[var7];
                  if (var2 == null) {
                     try {
                        var10.append("null]");
                     } catch (Throwable var212) {
                        var10000 = var212;
                        var10001 = false;
                        break label2073;
                     }
                  } else {
                     label2090: {
                        try {
                           if (var1.references != null && var1.references.containsKey(var2)) {
                              var1.writeReference(var2);
                              break label2090;
                           }
                        } catch (Throwable var213) {
                           var10000 = var213;
                           var10001 = false;
                           break label2073;
                        }

                        try {
                           var1.writeWithFieldName(var2, var7);
                        } catch (Throwable var211) {
                           var10000 = var211;
                           var10001 = false;
                           break label2073;
                        }
                     }

                     try {
                        var10.write(93);
                     } catch (Throwable var210) {
                        var10000 = var210;
                        var10001 = false;
                        break label2073;
                     }
                  }

                  var1.context = var9;
                  return;
               }

               while(true) {
                  if (var5 >= var8) {
                     try {
                        var1.decrementIdent();
                        var1.println();
                        var10.write(93);
                     } catch (Throwable var209) {
                        var10000 = var209;
                        var10001 = false;
                        break;
                     }

                     var1.context = var9;
                     return;
                  }

                  if (var5 != 0) {
                     try {
                        var10.write(44);
                        var1.println();
                     } catch (Throwable var220) {
                        var10000 = var220;
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     var1.write(var11[var5]);
                  } catch (Throwable var221) {
                     var10000 = var221;
                     var10001 = false;
                     break;
                  }

                  ++var5;
               }
            }

            Throwable var224 = var10000;
            var1.context = var9;
            throw var224;
         }
      }
   }
}
