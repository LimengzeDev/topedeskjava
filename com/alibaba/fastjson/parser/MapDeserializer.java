package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

class MapDeserializer implements ObjectDeserializer {
   public static MapDeserializer instance = new MapDeserializer();

   public static Object parseMap(DefaultJSONParser var0, Map<Object, Object> var1, Type var2, Type var3, Object var4) {
      JSONLexer var6 = var0.lexer;
      int var5 = var6.token;
      if (var5 != 12 && var5 != 16) {
         StringBuilder var283 = new StringBuilder();
         var283.append("syntax error, expect {, actual ");
         var283.append(JSONToken.name(var5));
         throw new JSONException(var283.toString());
      } else {
         ObjectDeserializer var9 = var0.config.getDeserializer(var2);
         ObjectDeserializer var10 = var0.config.getDeserializer(var3);
         var6.nextToken();
         ParseContext var291 = var0.contex;

         Throwable var10000;
         label3097:
         while(true) {
            boolean var10001;
            try {
               var5 = var6.token;
            } catch (Throwable var276) {
               var10000 = var276;
               var10001 = false;
               break;
            }

            if (var5 == 13) {
               try {
                  var6.nextToken(16);
               } catch (Throwable var267) {
                  var10000 = var267;
                  var10001 = false;
                  break;
               }

               var0.setContext(var291);
               return var1;
            }

            JSONException var284;
            Object var286;
            label3114: {
               if (var5 == 4) {
                  label3111: {
                     String var285;
                     label3090: {
                        try {
                           if (var6.sp != 4 || !var6.text.startsWith("$ref", var6.np + 1) || var6.isEnabled(Feature.DisableSpecialKeyDetect)) {
                              break label3111;
                           }

                           var6.nextTokenWithChar(':');
                           if (var6.token == 4) {
                              var285 = var6.stringVal();
                              if (!"..".equals(var285)) {
                                 break label3090;
                              }

                              var286 = var291.parent.object;
                              break label3114;
                           }
                        } catch (Throwable var282) {
                           var10000 = var282;
                           var10001 = false;
                           break;
                        }

                        try {
                           StringBuilder var287 = new StringBuilder();
                           var287.append("illegal ref, ");
                           var287.append(JSONToken.name(var5));
                           var284 = new JSONException(var287.toString());
                           throw var284;
                        } catch (Throwable var269) {
                           var10000 = var269;
                           var10001 = false;
                           break;
                        }
                     }

                     label3106: {
                        try {
                           if ("$".equals(var285)) {
                              break label3106;
                           }
                        } catch (Throwable var279) {
                           var10000 = var279;
                           var10001 = false;
                           break;
                        }

                        try {
                           DefaultJSONParser.ResolveTask var289 = new DefaultJSONParser.ResolveTask(var291, var285);
                           var0.addResolveTask(var289);
                           var0.resolveStatus = 1;
                        } catch (Throwable var273) {
                           var10000 = var273;
                           var10001 = false;
                           break;
                        }

                        var286 = null;
                        break label3114;
                     }

                     ParseContext var288 = var291;

                     while(true) {
                        try {
                           if (var288.parent == null) {
                              break;
                           }

                           var288 = var288.parent;
                        } catch (Throwable var278) {
                           var10000 = var278;
                           var10001 = false;
                           break label3097;
                        }
                     }

                     try {
                        var286 = var288.object;
                        break label3114;
                     } catch (Throwable var274) {
                        var10000 = var274;
                        var10001 = false;
                        break;
                     }
                  }
               }

               label3107: {
                  label3108: {
                     try {
                        if (var1.size() != 0) {
                           break label3108;
                        }
                     } catch (Throwable var280) {
                        var10000 = var280;
                        var10001 = false;
                        break;
                     }

                     if (var5 == 4) {
                        label3113: {
                           try {
                              if (!"@type".equals(var6.stringVal()) || var6.isEnabled(Feature.DisableSpecialKeyDetect)) {
                                 break label3113;
                              }

                              var6.nextTokenWithChar(':');
                              var6.nextToken(16);
                              if (var6.token == 13) {
                                 var6.nextToken();
                                 break label3107;
                              }
                           } catch (Throwable var281) {
                              var10000 = var281;
                              var10001 = false;
                              break;
                           }

                           try {
                              var6.nextToken();
                           } catch (Throwable var275) {
                              var10000 = var275;
                              var10001 = false;
                              break;
                           }
                        }
                     }
                  }

                  Object var7;
                  Object var8;
                  label3018: {
                     try {
                        var7 = var9.deserialze(var0, var2, (Object)null);
                        if (var6.token == 17) {
                           var6.nextToken();
                           var8 = var10.deserialze(var0, var3, var7);
                           if (var0.resolveStatus == 1) {
                              var0.checkMapResolve(var1, var7);
                           }
                           break label3018;
                        }
                     } catch (Throwable var272) {
                        var10000 = var272;
                        var10001 = false;
                        break;
                     }

                     try {
                        StringBuilder var292 = new StringBuilder();
                        var292.append("syntax error, expect :, actual ");
                        var292.append(var6.token);
                        JSONException var290 = new JSONException(var292.toString());
                        throw var290;
                     } catch (Throwable var271) {
                        var10000 = var271;
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     var1.put(var7, var8);
                     if (var6.token == 16) {
                        var6.nextToken();
                     }
                     continue;
                  } catch (Throwable var270) {
                     var10000 = var270;
                     var10001 = false;
                     break;
                  }
               }

               var0.setContext(var291);
               return var1;
            }

            label3034: {
               try {
                  var6.nextToken(13);
                  if (var6.token != 13) {
                     break label3034;
                  }

                  var6.nextToken(16);
               } catch (Throwable var277) {
                  var10000 = var277;
                  var10001 = false;
                  break;
               }

               var0.setContext(var291);
               return var286;
            }

            try {
               var284 = new JSONException("illegal ref");
               throw var284;
            } catch (Throwable var268) {
               var10000 = var268;
               var10001 = false;
               break;
            }
         }

         Throwable var293 = var10000;
         var0.setContext(var291);
         throw var293;
      }
   }

   public static Map parseMap(DefaultJSONParser var0, Map<String, Object> var1, Type var2, Object var3) {
      JSONLexer var9 = var0.lexer;
      if (var9.token != 12) {
         StringBuilder var390 = new StringBuilder();
         var390.append("syntax error, expect {, actual ");
         var390.append(var9.token);
         throw new JSONException(var390.toString());
      } else {
         ParseContext var8 = var0.contex;

         Throwable var10000;
         label3541:
         while(true) {
            int var5;
            boolean var10001;
            try {
               var9.skipWhitespace();
               var5 = var9.ch;
            } catch (Throwable var385) {
               var10000 = var385;
               var10001 = false;
               break;
            }

            while(var5 == 44) {
               try {
                  var9.next();
                  var9.skipWhitespace();
                  var5 = var9.ch;
               } catch (Throwable var384) {
                  var10000 = var384;
                  var10001 = false;
                  break label3541;
               }
            }

            JSONException var391;
            StringBuilder var393;
            label3558: {
               String var6;
               if (var5 != 34) {
                  if (var5 == 125) {
                     try {
                        var9.next();
                        var9.sp = 0;
                        var9.nextToken(16);
                     } catch (Throwable var372) {
                        var10000 = var372;
                        var10001 = false;
                        break;
                     }

                     var0.setContext(var8);
                     return var1;
                  }

                  if (var5 == 39) {
                     try {
                        var6 = var9.scanSymbol(var0.symbolTable, '\'');
                        var9.skipWhitespace();
                        if (var9.ch != ':') {
                           break label3558;
                        }
                     } catch (Throwable var388) {
                        var10000 = var388;
                        var10001 = false;
                        break;
                     }
                  } else {
                     char var4;
                     try {
                        var6 = var9.scanSymbolUnQuoted(var0.symbolTable);
                        var9.skipWhitespace();
                        var4 = var9.ch;
                     } catch (Throwable var383) {
                        var10000 = var383;
                        var10001 = false;
                        break;
                     }

                     if (var4 != ':') {
                        try {
                           StringBuilder var394 = new StringBuilder();
                           var394.append("expect ':' at ");
                           var394.append(var9.pos);
                           var394.append(", actual ");
                           var394.append(var4);
                           JSONException var396 = new JSONException(var394.toString());
                           throw var396;
                        } catch (Throwable var378) {
                           var10000 = var378;
                           var10001 = false;
                           break;
                        }
                     }
                  }
               } else {
                  label3555: {
                     try {
                        var6 = var9.scanSymbol(var0.symbolTable, '"');
                        var9.skipWhitespace();
                        if (var9.ch == ':') {
                           break label3555;
                        }
                     } catch (Throwable var389) {
                        var10000 = var389;
                        var10001 = false;
                        break;
                     }

                     try {
                        var393 = new StringBuilder();
                        var393.append("syntax error, ");
                        var393.append(var9.info());
                        var391 = new JSONException(var393.toString());
                        throw var391;
                     } catch (Throwable var371) {
                        var10000 = var371;
                        var10001 = false;
                        break;
                     }
                  }
               }

               try {
                  var9.next();
                  var9.skipWhitespace();
                  var5 = var9.ch;
                  var9.sp = 0;
               } catch (Throwable var382) {
                  var10000 = var382;
                  var10001 = false;
                  break;
               }

               label3559: {
                  Object var7 = null;
                  if (var6 == "@type") {
                     label3556: {
                        Class var397;
                        try {
                           if (var9.isEnabled(Feature.DisableSpecialKeyDetect)) {
                              break label3556;
                           }

                           var6 = var9.scanSymbol(var0.symbolTable, '"');
                           var397 = var0.config.checkAutoType(var6, (Class)null, var9.features);
                           if (var397 == var1.getClass()) {
                              var9.nextToken(16);
                              if (var9.token != 13) {
                                 continue;
                              }

                              var9.nextToken(16);
                              break label3559;
                           }
                        } catch (Throwable var387) {
                           var10000 = var387;
                           var10001 = false;
                           break;
                        }

                        ObjectDeserializer var392;
                        try {
                           var392 = var0.config.getDeserializer(var397);
                           var9.nextToken(16);
                           var0.resolveStatus = 2;
                        } catch (Throwable var376) {
                           var10000 = var376;
                           var10001 = false;
                           break;
                        }

                        if (var8 != null) {
                           try {
                              if (!(var3 instanceof Integer)) {
                                 var0.popContext();
                              }
                           } catch (Throwable var375) {
                              var10000 = var375;
                              var10001 = false;
                              break;
                           }
                        }

                        try {
                           var1 = (Map)var392.deserialze(var0, var397, var3);
                        } catch (Throwable var374) {
                           var10000 = var374;
                           var10001 = false;
                           break;
                        }

                        var0.setContext(var8);
                        return var1;
                     }
                  }

                  label3499: {
                     try {
                        var9.nextToken();
                        var0.setContext(var8);
                        if (var9.token == 8) {
                           var9.nextToken();
                           break label3499;
                        }
                     } catch (Throwable var386) {
                        var10000 = var386;
                        var10001 = false;
                        break;
                     }

                     try {
                        var7 = var0.parseObject((Type)var2, var6);
                     } catch (Throwable var381) {
                        var10000 = var381;
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     var1.put(var6, var7);
                     if (var0.resolveStatus == 1) {
                        var0.checkMapResolve(var1, var6);
                     }
                  } catch (Throwable var380) {
                     var10000 = var380;
                     var10001 = false;
                     break;
                  }

                  try {
                     var0.setContext(var8, var7, var6);
                     var5 = var9.token;
                  } catch (Throwable var379) {
                     var10000 = var379;
                     var10001 = false;
                     break;
                  }

                  if (var5 != 20 && var5 != 15) {
                     if (var5 != 13) {
                        continue;
                     }

                     try {
                        var9.nextToken();
                     } catch (Throwable var377) {
                        var10000 = var377;
                        var10001 = false;
                        break;
                     }

                     var0.setContext(var8);
                     return var1;
                  }

                  var0.setContext(var8);
                  return var1;
               }

               var0.setContext(var8);
               return var1;
            }

            try {
               var393 = new StringBuilder();
               var393.append("syntax error, ");
               var393.append(var9.info());
               var391 = new JSONException(var393.toString());
               throw var391;
            } catch (Throwable var373) {
               var10000 = var373;
               var10001 = false;
               break;
            }
         }

         Throwable var395 = var10000;
         var0.setContext(var8);
         throw var395;
      }
   }

   protected Map<?, ?> createMap(Type var1) {
      if (var1 == Properties.class) {
         return new Properties();
      } else if (var1 == Hashtable.class) {
         return new Hashtable();
      } else if (var1 == IdentityHashMap.class) {
         return new IdentityHashMap();
      } else if (var1 != SortedMap.class && var1 != TreeMap.class) {
         if (var1 != ConcurrentMap.class && var1 != ConcurrentHashMap.class) {
            if (var1 != Map.class && var1 != HashMap.class) {
               if (var1 == LinkedHashMap.class) {
                  return new LinkedHashMap();
               } else if (var1 == JSONObject.class) {
                  return new JSONObject();
               } else if (var1 instanceof ParameterizedType) {
                  ParameterizedType var7 = (ParameterizedType)var1;
                  var1 = var7.getRawType();
                  return (Map)(EnumMap.class.equals(var1) ? new EnumMap((Class)var7.getActualTypeArguments()[0]) : this.createMap(var1));
               } else {
                  Class var2 = (Class)var1;
                  StringBuilder var5;
                  if (!var2.isInterface()) {
                     try {
                        Map var6 = (Map)var2.newInstance();
                        return var6;
                     } catch (Exception var4) {
                        var5 = new StringBuilder();
                        var5.append("unsupport type ");
                        var5.append(var1);
                        throw new JSONException(var5.toString(), var4);
                     }
                  } else {
                     var5 = new StringBuilder();
                     var5.append("unsupport type ");
                     var5.append(var1);
                     throw new JSONException(var5.toString());
                  }
               }
            } else {
               return new HashMap();
            }
         } else {
            return new ConcurrentHashMap();
         }
      } else {
         return new TreeMap();
      }
   }

   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      if (var2 == JSONObject.class && var1.fieldTypeResolver == null) {
         return var1.parseObject();
      } else {
         JSONLexer var4 = var1.lexer;
         if (var4.token == 8) {
            var4.nextToken(16);
            return null;
         } else {
            Map var5 = this.createMap(var2);
            ParseContext var30 = var1.contex;

            Throwable var10000;
            label252: {
               boolean var10001;
               Object var27;
               Type var31;
               label259: {
                  try {
                     var1.setContext(var30, var5, var3);
                     if (var2 instanceof ParameterizedType) {
                        ParameterizedType var6 = (ParameterizedType)var2;
                        var2 = var6.getActualTypeArguments()[0];
                        var31 = var6.getActualTypeArguments()[1];
                        break label259;
                     }
                  } catch (Throwable var26) {
                     var10000 = var26;
                     var10001 = false;
                     break label252;
                  }

                  try {
                     var27 = var1.parseObject(var5, var3);
                  } catch (Throwable var25) {
                     var10000 = var25;
                     var10001 = false;
                     break label252;
                  }

                  var1.setContext(var30);
                  return var27;
               }

               if (String.class == var2) {
                  label237: {
                     Map var28;
                     try {
                        var28 = parseMap(var1, var5, var31, var3);
                     } catch (Throwable var23) {
                        var10000 = var23;
                        var10001 = false;
                        break label237;
                     }

                     var1.setContext(var30);
                     return var28;
                  }
               } else {
                  label240: {
                     try {
                        var27 = parseMap(var1, var5, var2, var31, var3);
                     } catch (Throwable var24) {
                        var10000 = var24;
                        var10001 = false;
                        break label240;
                     }

                     var1.setContext(var30);
                     return var27;
                  }
               }
            }

            Throwable var29 = var10000;
            var1.setContext(var30);
            throw var29;
         }
      }
   }
}
