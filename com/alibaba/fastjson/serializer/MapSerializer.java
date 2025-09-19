package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

public final class MapSerializer implements ObjectSerializer {
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4) throws IOException {
      SerializeWriter var8 = var1.out;
      if (var2 == null) {
         var8.writeNull();
      } else {
         Map var7 = (Map)var2;
         Class var415 = var7.getClass();
         boolean var5;
         if ((var415 == JSONObject.class || var415 == HashMap.class || var415 == LinkedHashMap.class) && var7.containsKey("@type")) {
            var5 = true;
         } else {
            var5 = false;
         }

         Object var416 = var7;
         if ((var8.features & SerializerFeature.SortField.mask) != 0) {
            Map var6 = var7;
            if (var7 instanceof JSONObject) {
               var6 = ((JSONObject)var7).getInnerMap();
            }

            var416 = var6;
            if (!(var6 instanceof SortedMap)) {
               var416 = var6;
               if (!(var6 instanceof LinkedHashMap)) {
                  try {
                     var416 = new TreeMap(var6);
                  } catch (Exception var393) {
                     var416 = var6;
                  }
               }
            }
         }

         if (var1.references != null && var1.references.containsKey(var2)) {
            var1.writeReference(var2);
         } else {
            SerialContext var9 = var1.context;
            var1.setContext(var9, var2, var3, 0);

            label4034: {
               Throwable var10000;
               label4051: {
                  boolean var10001;
                  label4032: {
                     label4031: {
                        try {
                           var8.write(123);
                           var1.incrementIndent();
                           if ((var8.features & SerializerFeature.WriteClassName.mask) == 0) {
                              break label4031;
                           }
                        } catch (Throwable var412) {
                           var10000 = var412;
                           var10001 = false;
                           break label4051;
                        }

                        if (!var5) {
                           try {
                              var8.writeFieldName(var1.config.typeKey, false);
                              var8.writeString(var2.getClass().getName());
                           } catch (Throwable var411) {
                              var10000 = var411;
                              var10001 = false;
                              break label4051;
                           }

                           var5 = false;
                           break label4032;
                        }
                     }

                     var5 = true;
                  }

                  Iterator var10;
                  try {
                     var10 = ((Map)var416).entrySet().iterator();
                  } catch (Throwable var410) {
                     var10000 = var410;
                     var10001 = false;
                     break label4051;
                  }

                  Class var417 = null;
                  ObjectSerializer var414 = null;

                  label4018:
                  while(true) {
                     Object var418;
                     Object var421;
                     while(true) {
                        try {
                           if (!var10.hasNext()) {
                              break label4034;
                           }

                           Map.Entry var11 = (Map.Entry)var10.next();
                           var418 = var11.getValue();
                           var421 = var11.getKey();
                           if (var1.applyName(var2, var421)) {
                              break;
                           }
                        } catch (Throwable var409) {
                           var10000 = var409;
                           var10001 = false;
                           break label4018;
                        }
                     }

                     try {
                        if (!var1.apply(var2, var421, var418)) {
                           continue;
                        }
                     } catch (Throwable var408) {
                        var10000 = var408;
                        var10001 = false;
                        break;
                     }

                     Object var12;
                     try {
                        var421 = var1.processKey(var2, var421, var418);
                        var12 = JSONSerializer.processValue(var1, var2, var421, var418);
                     } catch (Throwable var403) {
                        var10000 = var403;
                        var10001 = false;
                        break;
                     }

                     if (var12 == null) {
                        try {
                           if ((var8.features & SerializerFeature.WriteMapNullValue.mask) == 0) {
                              continue;
                           }
                        } catch (Throwable var407) {
                           var10000 = var407;
                           var10001 = false;
                           break;
                        }
                     }

                     label4058: {
                        label4056: {
                           String var419;
                           try {
                              if (!(var421 instanceof String)) {
                                 break label4056;
                              }

                              var419 = (String)var421;
                           } catch (Throwable var406) {
                              var10000 = var406;
                              var10001 = false;
                              break;
                           }

                           if (!var5) {
                              try {
                                 var8.write(44);
                              } catch (Throwable var402) {
                                 var10000 = var402;
                                 var10001 = false;
                                 break;
                              }
                           }

                           try {
                              if ((var8.features & SerializerFeature.PrettyFormat.mask) != 0) {
                                 var1.println();
                              }
                           } catch (Throwable var404) {
                              var10000 = var404;
                              var10001 = false;
                              break;
                           }

                           try {
                              var8.writeFieldName(var419, true);
                              break label4058;
                           } catch (Throwable var401) {
                              var10000 = var401;
                              var10001 = false;
                              break;
                           }
                        }

                        if (!var5) {
                           try {
                              var8.write(44);
                           } catch (Throwable var400) {
                              var10000 = var400;
                              var10001 = false;
                              break;
                           }
                        }

                        label3985: {
                           try {
                              if ((var8.features & SerializerFeature.WriteNonStringKeyAsString.mask) != 0 && !(var421 instanceof Enum)) {
                                 var1.write(JSON.toJSONString(var421));
                                 break label3985;
                              }
                           } catch (Throwable var405) {
                              var10000 = var405;
                              var10001 = false;
                              break;
                           }

                           try {
                              var1.write(var421);
                           } catch (Throwable var399) {
                              var10000 = var399;
                              var10001 = false;
                              break;
                           }
                        }

                        try {
                           var8.write(58);
                        } catch (Throwable var398) {
                           var10000 = var398;
                           var10001 = false;
                           break;
                        }
                     }

                     if (var12 == null) {
                        try {
                           var8.writeNull();
                        } catch (Throwable var397) {
                           var10000 = var397;
                           var10001 = false;
                           break;
                        }
                     } else {
                        Class var420;
                        try {
                           var420 = var12.getClass();
                        } catch (Throwable var396) {
                           var10000 = var396;
                           var10001 = false;
                           break;
                        }

                        if (var420 == var417) {
                           try {
                              var414.write(var1, var12, var421, (Type)null);
                           } catch (Throwable var395) {
                              var10000 = var395;
                              var10001 = false;
                              break;
                           }
                        } else {
                           try {
                              var414 = var1.config.get(var420);
                              var414.write(var1, var12, var421, (Type)null);
                           } catch (Throwable var394) {
                              var10000 = var394;
                              var10001 = false;
                              break;
                           }

                           var417 = var420;
                        }
                     }

                     var5 = false;
                  }
               }

               Throwable var413 = var10000;
               var1.context = var9;
               throw var413;
            }

            var1.context = var9;
            var1.decrementIdent();
            if ((var8.features & SerializerFeature.PrettyFormat.mask) != 0 && ((Map)var416).size() > 0) {
               var1.println();
            }

            var8.write(125);
         }
      }
   }
}
