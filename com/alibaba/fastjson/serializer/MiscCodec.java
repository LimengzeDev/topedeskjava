package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONAware;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONStreamAware;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Currency;
import java.util.Enumeration;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;

public final class MiscCodec implements ObjectSerializer, ObjectDeserializer {
   public static final MiscCodec instance = new MiscCodec();

   private MiscCodec() {
   }

   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      if (var2 == StackTraceElement.class) {
         return this.parseStackTraceElement(var1);
      } else {
         JSONLexer var11 = var1.lexer;
         if (var1.resolveStatus == 2) {
            var1.resolveStatus = 0;
            var1.accept(16);
            if (var11.token() != 4) {
               throw new JSONException("syntax error");
            }

            if (!"val".equals(var11.stringVal())) {
               throw new JSONException("syntax error");
            }

            var11.nextToken();
            var1.accept(17);
            var3 = var1.parse();
            var1.accept(13);
         } else {
            var3 = var1.parse();
         }

         if (var3 == null) {
            return null;
         } else {
            String var12;
            if (var3 instanceof String) {
               var12 = (String)var3;
               if (var12.length() == 0) {
                  return null;
               } else if (var2 == UUID.class) {
                  return UUID.fromString(var12);
               } else if (var2 == Class.class) {
                  return TypeUtils.loadClass(var12, var1.config.defaultClassLoader, false);
               } else if (var2 == Locale.class) {
                  String[] var9 = var12.split("_");
                  if (var9.length == 1) {
                     return new Locale(var9[0]);
                  } else {
                     return var9.length == 2 ? new Locale(var9[0], var9[1]) : new Locale(var9[0], var9[1], var9[2]);
                  }
               } else if (var2 == URI.class) {
                  return URI.create(var12);
               } else if (var2 == URL.class) {
                  try {
                     URL var8 = new URL(var12);
                     return var8;
                  } catch (MalformedURLException var4) {
                     throw new JSONException("create url error", var4);
                  }
               } else if (var2 == Pattern.class) {
                  return Pattern.compile(var12);
               } else if (var2 == Charset.class) {
                  return Charset.forName(var12);
               } else if (var2 == Currency.class) {
                  return Currency.getInstance(var12);
               } else if (var2 == SimpleDateFormat.class) {
                  SimpleDateFormat var10 = new SimpleDateFormat(var12, var1.lexer.locale);
                  var10.setTimeZone(var1.lexer.timeZone);
                  return var10;
               } else if (var2 != Character.TYPE && var2 != Character.class) {
                  if (var2 instanceof Class && "android.net.Uri".equals(((Class)var2).getName())) {
                     try {
                        Object var7 = Class.forName("android.net.Uri").getMethod("parse", String.class).invoke((Object)null, var12);
                        return var7;
                     } catch (Exception var5) {
                        throw new JSONException("parse android.net.Uri error.", var5);
                     }
                  } else {
                     return TimeZone.getTimeZone(var12);
                  }
               } else {
                  return TypeUtils.castToChar(var12);
               }
            } else {
               if (var3 instanceof JSONObject) {
                  JSONObject var6 = (JSONObject)var3;
                  if (var2 == Currency.class) {
                     var12 = var6.getString("currency");
                     if (var12 != null) {
                        return Currency.getInstance(var12);
                     }

                     var12 = var6.getString("currencyCode");
                     if (var12 != null) {
                        return Currency.getInstance(var12);
                     }
                  }

                  if (var2 == Map.Entry.class) {
                     return var6.entrySet().iterator().next();
                  }
               }

               throw new JSONException("except string value");
            }
         }
      }
   }

   protected <T> T parseStackTraceElement(DefaultJSONParser var1) {
      JSONLexer var10 = var1.lexer;
      if (var10.token() == 8) {
         var10.nextToken();
         return null;
      } else {
         StringBuilder var11;
         if (var10.token() != 12 && var10.token() != 16) {
            var11 = new StringBuilder();
            var11.append("syntax error: ");
            var11.append(JSONToken.name(var10.token()));
            throw new JSONException(var11.toString());
         } else {
            String var9 = null;
            String var8 = null;
            String var7 = var8;
            int var3 = 0;

            int var2;
            String var4;
            String var5;
            String var6;
            while(true) {
               var4 = var10.scanSymbol(var1.symbolTable);
               if (var4 == null) {
                  if (var10.token() == 13) {
                     var10.nextToken(16);
                     var4 = var9;
                     var5 = var8;
                     var6 = var7;
                     var2 = var3;
                     break;
                  }

                  if (var10.token() == 16) {
                     continue;
                  }
               }

               var10.nextTokenWithChar(':');
               if ("className".equals(var4)) {
                  if (var10.token() == 8) {
                     var4 = null;
                     var5 = var8;
                     var6 = var7;
                     var2 = var3;
                  } else {
                     if (var10.token() != 4) {
                        throw new JSONException("syntax error");
                     }

                     var4 = var10.stringVal();
                     var5 = var8;
                     var6 = var7;
                     var2 = var3;
                  }
               } else if ("methodName".equals(var4)) {
                  if (var10.token() == 8) {
                     var5 = null;
                     var4 = var9;
                     var6 = var7;
                     var2 = var3;
                  } else {
                     if (var10.token() != 4) {
                        throw new JSONException("syntax error");
                     }

                     var5 = var10.stringVal();
                     var4 = var9;
                     var6 = var7;
                     var2 = var3;
                  }
               } else if ("fileName".equals(var4)) {
                  if (var10.token() == 8) {
                     var6 = null;
                     var4 = var9;
                     var5 = var8;
                     var2 = var3;
                  } else {
                     if (var10.token() != 4) {
                        throw new JSONException("syntax error");
                     }

                     var6 = var10.stringVal();
                     var4 = var9;
                     var5 = var8;
                     var2 = var3;
                  }
               } else if ("lineNumber".equals(var4)) {
                  if (var10.token() == 8) {
                     var2 = 0;
                     var4 = var9;
                     var5 = var8;
                     var6 = var7;
                  } else {
                     if (var10.token() != 2) {
                        throw new JSONException("syntax error");
                     }

                     var2 = var10.intValue();
                     var4 = var9;
                     var5 = var8;
                     var6 = var7;
                  }
               } else if ("nativeMethod".equals(var4)) {
                  if (var10.token() == 8) {
                     var10.nextToken(16);
                     var4 = var9;
                     var5 = var8;
                     var6 = var7;
                     var2 = var3;
                  } else if (var10.token() == 6) {
                     var10.nextToken(16);
                     var4 = var9;
                     var5 = var8;
                     var6 = var7;
                     var2 = var3;
                  } else {
                     if (var10.token() != 7) {
                        throw new JSONException("syntax error");
                     }

                     var10.nextToken(16);
                     var4 = var9;
                     var5 = var8;
                     var6 = var7;
                     var2 = var3;
                  }
               } else {
                  if (var4 != "@type") {
                     var11 = new StringBuilder();
                     var11.append("syntax error : ");
                     var11.append(var4);
                     throw new JSONException(var11.toString());
                  }

                  if (var10.token() == 4) {
                     var4 = var10.stringVal();
                     if (!var4.equals("java.lang.StackTraceElement")) {
                        var11 = new StringBuilder();
                        var11.append("syntax error : ");
                        var11.append(var4);
                        throw new JSONException(var11.toString());
                     }

                     var4 = var9;
                     var5 = var8;
                     var6 = var7;
                     var2 = var3;
                  } else {
                     if (var10.token() != 8) {
                        throw new JSONException("syntax error");
                     }

                     var2 = var3;
                     var6 = var7;
                     var5 = var8;
                     var4 = var9;
                  }
               }

               var9 = var4;
               var8 = var5;
               var7 = var6;
               var3 = var2;
               if (var10.token() == 13) {
                  var10.nextToken(16);
                  break;
               }
            }

            return new StackTraceElement(var4, var5, var6, var2);
         }
      }
   }

   public void write(JSONSerializer var1, Object var2, Object var3, Type var4) throws IOException {
      SerializeWriter var10 = var1.out;
      if (var2 == null) {
         if (var4 != Character.TYPE && var4 != Character.class) {
            if ((var10.features & SerializerFeature.WriteNullListAsEmpty.mask) != 0 && Enumeration.class.isAssignableFrom(TypeUtils.getClass(var4))) {
               var10.write("[]");
               return;
            }

            var10.writeNull();
         } else {
            var1.write("");
         }

      } else {
         if (var2 instanceof Pattern) {
            var1.write(((Pattern)var2).pattern());
         } else if (var2 instanceof TimeZone) {
            var1.write(((TimeZone)var2).getID());
         } else if (var2 instanceof Currency) {
            var1.write(((Currency)var2).getCurrencyCode());
         } else if (var2 instanceof Class) {
            var1.write(((Class)var2).getName());
         } else if (var2 instanceof Character) {
            Character var55 = (Character)var2;
            if (var55 == 0) {
               var1.write("\u0000");
            } else {
               var1.write(var55.toString());
            }
         } else {
            boolean var7 = var2 instanceof SimpleDateFormat;
            int var5 = 0;
            if (var7) {
               String var56 = ((SimpleDateFormat)var2).toPattern();
               if ((var10.features & SerializerFeature.WriteClassName.mask) != 0 && var2.getClass() != var4) {
                  var10.write(123);
                  var10.writeFieldName("@type", false);
                  var1.write(var2.getClass().getName());
                  var10.write(44);
                  var10.writeFieldName("val", false);
                  var10.writeString(var56);
                  var10.write(125);
                  return;
               }

               var10.writeString(var56);
            } else if (var2 instanceof JSONStreamAware) {
               ((JSONStreamAware)var2).writeJSONString(var1.out);
            } else if (var2 instanceof JSONAware) {
               var10.write(((JSONAware)var2).toJSONString());
            } else if (var2 instanceof JSONSerializable) {
               ((JSONSerializable)var2).write(var1, var3, var4);
            } else if (!(var2 instanceof Enumeration)) {
               var1.write(var2.toString());
            } else {
               Enumeration var9 = null;
               Type var8 = var9;
               if ((var10.features & SerializerFeature.WriteClassName.mask) != 0) {
                  var8 = var9;
                  if (var4 instanceof ParameterizedType) {
                     var8 = ((ParameterizedType)var4).getActualTypeArguments()[0];
                  }
               }

               var9 = (Enumeration)var2;
               SerialContext var57 = var1.context;
               var1.setContext(var57, var2, var3, 0);

               label873: {
                  Throwable var10000;
                  label897: {
                     boolean var10001;
                     try {
                        var10.write(91);
                     } catch (Throwable var51) {
                        var10000 = var51;
                        var10001 = false;
                        break label897;
                     }

                     while(true) {
                        try {
                           if (!var9.hasMoreElements()) {
                              break;
                           }

                           var3 = var9.nextElement();
                        } catch (Throwable var52) {
                           var10000 = var52;
                           var10001 = false;
                           break label897;
                        }

                        int var6 = var5 + 1;
                        if (var5 != 0) {
                           try {
                              var10.write(44);
                           } catch (Throwable var50) {
                              var10000 = var50;
                              var10001 = false;
                              break label897;
                           }
                        }

                        if (var3 == null) {
                           try {
                              var10.writeNull();
                           } catch (Throwable var49) {
                              var10000 = var49;
                              var10001 = false;
                              break label897;
                           }
                        } else {
                           try {
                              Class var53 = var3.getClass();
                              var1.config.get(var53).write(var1, var3, var6 - 1, var8);
                           } catch (Throwable var48) {
                              var10000 = var48;
                              var10001 = false;
                              break label897;
                           }
                        }

                        var5 = var6;
                     }

                     label854:
                     try {
                        var10.write(93);
                        break label873;
                     } catch (Throwable var47) {
                        var10000 = var47;
                        var10001 = false;
                        break label854;
                     }
                  }

                  Throwable var54 = var10000;
                  var1.context = var57;
                  throw var54;
               }

               var1.context = var57;
            }
         }

      }
   }
}
