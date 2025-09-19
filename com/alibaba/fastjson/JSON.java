package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import com.alibaba.fastjson.parser.deserializer.FieldTypeResolver;
import com.alibaba.fastjson.parser.deserializer.ParseProcess;
import com.alibaba.fastjson.serializer.AfterFilter;
import com.alibaba.fastjson.serializer.BeforeFilter;
import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.JavaBeanSerializer;
import com.alibaba.fastjson.serializer.NameFilter;
import com.alibaba.fastjson.serializer.ObjectSerializer;
import com.alibaba.fastjson.serializer.PropertyFilter;
import com.alibaba.fastjson.serializer.PropertyPreFilter;
import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.serializer.SerializeFilter;
import com.alibaba.fastjson.serializer.SerializeWriter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.serializer.ValueFilter;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;

public abstract class JSON implements JSONStreamAware, JSONAware {
   public static int DEFAULT_GENERATE_FEATURE;
   public static int DEFAULT_PARSER_FEATURE;
   public static final String DEFAULT_TYPE_KEY = "@type";
   public static String DEFFAULT_DATE_FORMAT;
   public static final String VERSION = "1.1.70";
   public static Locale defaultLocale = Locale.getDefault();
   public static TimeZone defaultTimeZone = TimeZone.getDefault();

   static {
      DEFAULT_PARSER_FEATURE = Feature.UseBigDecimal.mask | 0 | Feature.SortFeidFastMatch.mask | Feature.IgnoreNotMatch.mask;
      DEFFAULT_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
      DEFAULT_GENERATE_FEATURE = SerializerFeature.QuoteFieldNames.mask | 0 | SerializerFeature.SkipTransientField.mask | SerializerFeature.WriteEnumUsingToString.mask | SerializerFeature.SortField.mask;
   }

   public static final Object parse(String var0) {
      return parse(var0, DEFAULT_PARSER_FEATURE);
   }

   public static final Object parse(String var0, int var1) {
      if (var0 == null) {
         return null;
      } else {
         DefaultJSONParser var2 = new DefaultJSONParser(var0, ParserConfig.global, var1);
         Object var3 = var2.parse((Object)null);
         var2.handleResovleTask(var3);
         var2.close();
         return var3;
      }
   }

   public static Object parse(String var0, ParserConfig var1) {
      return parse(var0, var1, DEFAULT_PARSER_FEATURE);
   }

   public static Object parse(String var0, ParserConfig var1, int var2) {
      if (var0 == null) {
         return null;
      } else {
         DefaultJSONParser var4 = new DefaultJSONParser(var0, var1, var2);
         Object var3 = var4.parse();
         var4.handleResovleTask(var3);
         var4.close();
         return var3;
      }
   }

   public static Object parse(String var0, ParserConfig var1, Feature... var2) {
      int var4 = DEFAULT_PARSER_FEATURE;

      for(int var3 = 0; var3 < var2.length; ++var3) {
         var4 |= var2[var3].mask;
      }

      return parse(var0, var1, var4);
   }

   public static final Object parse(String var0, Feature... var1) {
      int var3 = DEFAULT_PARSER_FEATURE;
      int var4 = var1.length;

      for(int var2 = 0; var2 < var4; ++var2) {
         var3 |= var1[var2].mask;
      }

      return parse(var0, var3);
   }

   public static final Object parse(byte[] var0, Feature... var1) {
      try {
         String var2 = new String(var0, "UTF-8");
         JSONObject var4 = parseObject(var2, var1);
         return var4;
      } catch (UnsupportedEncodingException var3) {
         throw new JSONException("UTF-8 not support", var3);
      }
   }

   public static final JSONArray parseArray(String var0) {
      return parseArray(var0);
   }

   public static final JSONArray parseArray(String var0, Feature... var1) {
      Object var4 = null;
      if (var0 == null) {
         return null;
      } else {
         int var3 = DEFAULT_PARSER_FEATURE;

         int var2;
         for(var2 = 0; var2 < var1.length; ++var2) {
            var3 |= var1[var2].mask;
         }

         DefaultJSONParser var7 = new DefaultJSONParser(var0, ParserConfig.global, var3);
         JSONLexer var5 = var7.lexer;
         var2 = var5.token();
         JSONArray var6;
         if (var2 == 8) {
            var5.nextToken();
            var6 = (JSONArray)var4;
         } else if (var2 == 20) {
            var6 = (JSONArray)var4;
         } else {
            var6 = new JSONArray();
            var7.parseArray((Collection)var6);
            var7.handleResovleTask(var6);
         }

         var7.close();
         return var6;
      }
   }

   public static final <T> List<T> parseArray(String var0, Class<T> var1) {
      Object var3 = null;
      if (var0 == null) {
         return null;
      } else {
         DefaultJSONParser var4 = new DefaultJSONParser(var0, ParserConfig.global);
         JSONLexer var5 = var4.lexer;
         int var2 = var5.token();
         ArrayList var6;
         if (var2 == 8) {
            var5.nextToken();
            var6 = (ArrayList)var3;
         } else if (var2 == 20 && var5.isBlankInput()) {
            var6 = (ArrayList)var3;
         } else {
            var6 = new ArrayList();
            var4.parseArray((Class)var1, (Collection)var6);
            var4.handleResovleTask(var6);
         }

         var4.close();
         return var6;
      }
   }

   public static final List<Object> parseArray(String var0, Type[] var1) {
      Object var2 = null;
      if (var0 == null) {
         return null;
      } else {
         DefaultJSONParser var3 = new DefaultJSONParser(var0, ParserConfig.global);
         Object[] var4 = var3.parseArray(var1);
         List var5;
         if (var4 == null) {
            var5 = (List)var2;
         } else {
            var5 = Arrays.asList(var4);
         }

         var3.handleResovleTask(var5);
         var3.close();
         return var5;
      }
   }

   public static final JSONObject parseObject(String var0) {
      Object var3 = parse(var0);
      if (!(var3 instanceof JSONObject) && var3 != null) {
         JSONObject var2 = (JSONObject)toJSON(var3);
         boolean var1;
         if ((DEFAULT_PARSER_FEATURE & Feature.SupportAutoType.mask) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var2.put((String)"@type", var3.getClass().getName());
         }

         return var2;
      } else {
         return (JSONObject)var3;
      }
   }

   public static final JSONObject parseObject(String var0, Feature... var1) {
      Object var7 = parse(var0, var1);
      if (var7 instanceof JSONObject) {
         return (JSONObject)var7;
      } else {
         JSONObject var6 = (JSONObject)toJSON(var7);
         int var2 = DEFAULT_PARSER_FEATURE;
         int var4 = Feature.SupportAutoType.mask;
         int var3 = 0;
         boolean var8;
         if ((var2 & var4) != 0) {
            var8 = true;
         } else {
            var8 = false;
         }

         boolean var9 = var8;
         if (!var8) {
            int var5 = var1.length;

            while(true) {
               var9 = var8;
               if (var3 >= var5) {
                  break;
               }

               if (var1[var3] == Feature.SupportAutoType) {
                  var8 = true;
               }

               ++var3;
            }
         }

         if (var9) {
            var6.put((String)"@type", var7.getClass().getName());
         }

         return var6;
      }
   }

   public static final <T> T parseObject(String var0, TypeReference<T> var1, Feature... var2) {
      return parseObject(var0, var1.type, ParserConfig.global, DEFAULT_PARSER_FEATURE, var2);
   }

   public static final <T> T parseObject(String var0, Class<T> var1) {
      return parseObject(var0, var1);
   }

   public static final <T> T parseObject(String var0, Class<T> var1, ParseProcess var2, Feature... var3) {
      return parseObject(var0, var1, ParserConfig.global, var2, DEFAULT_PARSER_FEATURE, var3);
   }

   public static final <T> T parseObject(String var0, Class<T> var1, Feature... var2) {
      return parseObject(var0, var1, ParserConfig.global, DEFAULT_PARSER_FEATURE, var2);
   }

   public static final <T> T parseObject(String var0, Type var1, int var2, Feature... var3) {
      if (var0 == null) {
         return null;
      } else {
         int var5 = var3.length;

         for(int var4 = 0; var4 < var5; ++var4) {
            var2 |= var3[var4].mask;
         }

         DefaultJSONParser var6 = new DefaultJSONParser(var0, ParserConfig.global, var2);
         Object var7 = var6.parseObject(var1);
         var6.handleResovleTask(var7);
         var6.close();
         return var7;
      }
   }

   public static final <T> T parseObject(String var0, Type var1, ParserConfig var2, int var3, Feature... var4) {
      return parseObject(var0, var1, var2, (ParseProcess)null, var3, var4);
   }

   public static final <T> T parseObject(String var0, Type var1, ParserConfig var2, ParseProcess var3, int var4, Feature... var5) {
      if (var0 == null) {
         return null;
      } else {
         int var8 = var5.length;
         byte var7 = 0;
         int var6 = var4;

         for(var4 = var7; var4 < var8; ++var4) {
            var6 |= var5[var4].mask;
         }

         DefaultJSONParser var9 = new DefaultJSONParser(var0, var2, var6);
         if (var3 instanceof ExtraTypeProvider) {
            var9.getExtraTypeProviders().add((ExtraTypeProvider)var3);
         }

         if (var3 instanceof ExtraProcessor) {
            var9.getExtraProcessors().add((ExtraProcessor)var3);
         }

         if (var3 instanceof FieldTypeResolver) {
            var9.fieldTypeResolver = (FieldTypeResolver)var3;
         }

         Object var10 = var9.parseObject(var1);
         var9.handleResovleTask(var10);
         var9.close();
         return var10;
      }
   }

   public static final <T> T parseObject(String var0, Type var1, ParseProcess var2, Feature... var3) {
      return parseObject(var0, var1, ParserConfig.global, var2, DEFAULT_PARSER_FEATURE, var3);
   }

   public static final <T> T parseObject(String var0, Type var1, Feature... var2) {
      return parseObject(var0, var1, ParserConfig.global, DEFAULT_PARSER_FEATURE, var2);
   }

   public static final <T> T parseObject(byte[] var0, Type var1, Feature... var2) {
      try {
         String var3 = new String(var0, "UTF-8");
         Object var5 = parseObject(var3, var1, var2);
         return var5;
      } catch (UnsupportedEncodingException var4) {
         throw new JSONException("UTF-8 not support");
      }
   }

   public static final <T> T parseObject(char[] var0, int var1, Type var2, Feature... var3) {
      if (var0 != null && var0.length != 0) {
         int var5 = DEFAULT_PARSER_FEATURE;
         int var6 = var3.length;

         for(int var4 = 0; var4 < var6; ++var4) {
            var5 |= var3[var4].mask;
         }

         DefaultJSONParser var7 = new DefaultJSONParser(var0, var1, ParserConfig.global, var5);
         Object var8 = var7.parseObject(var2);
         var7.handleResovleTask(var8);
         var7.close();
         return var8;
      } else {
         return null;
      }
   }

   public static final Object toJSON(Object var0) {
      return toJSON(var0, SerializeConfig.globalInstance);
   }

   @Deprecated
   public static final Object toJSON(Object var0, ParserConfig var1) {
      return toJSON(var0, SerializeConfig.globalInstance);
   }

   public static Object toJSON(Object var0, SerializeConfig var1) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof JSON) {
         return (JSON)var0;
      } else {
         int var2;
         Iterator var14;
         if (var0 instanceof Map) {
            Map var16 = (Map)var0;
            var2 = var16.size();
            if (var16 instanceof LinkedHashMap) {
               var0 = new LinkedHashMap(var2);
            } else if (var16 instanceof TreeMap) {
               var0 = new TreeMap();
            } else {
               var0 = new HashMap(var2);
            }

            JSONObject var15 = new JSONObject((Map)var0);
            var14 = var16.entrySet().iterator();

            while(var14.hasNext()) {
               Map.Entry var19 = (Map.Entry)var14.next();
               var15.put(TypeUtils.castToString(var19.getKey()), toJSON(var19.getValue()));
            }

            return var15;
         } else if (var0 instanceof Collection) {
            Collection var13 = (Collection)var0;
            JSONArray var9 = new JSONArray(var13.size());
            var14 = var13.iterator();

            while(var14.hasNext()) {
               var9.add(toJSON(var14.next()));
            }

            return var9;
         } else {
            Class var4 = var0.getClass();
            if (var4.isEnum()) {
               return ((Enum)var0).name();
            } else if (var4.isArray()) {
               int var3 = Array.getLength(var0);
               JSONArray var12 = new JSONArray(var3);

               for(var2 = 0; var2 < var3; ++var2) {
                  var12.add(toJSON(Array.get(var0, var2)));
               }

               return var12;
            } else if (ParserConfig.isPrimitive(var4)) {
               return var0;
            } else {
               ObjectSerializer var10 = var1.get(var4);
               if (var10 instanceof JavaBeanSerializer) {
                  JavaBeanSerializer var17 = (JavaBeanSerializer)var10;
                  JSONObject var11 = new JSONObject();

                  Exception var10000;
                  label83: {
                     boolean var10001;
                     Iterator var18;
                     try {
                        var18 = var17.getFieldValuesMap(var0).entrySet().iterator();
                     } catch (Exception var6) {
                        var10000 = var6;
                        var10001 = false;
                        break label83;
                     }

                     while(true) {
                        try {
                           if (!var18.hasNext()) {
                              return var11;
                           }

                           Map.Entry var8 = (Map.Entry)var18.next();
                           var11.put((String)var8.getKey(), toJSON(var8.getValue()));
                        } catch (Exception var5) {
                           var10000 = var5;
                           var10001 = false;
                           break;
                        }
                     }
                  }

                  Exception var7 = var10000;
                  throw new JSONException("toJSON error", var7);
               } else {
                  return null;
               }
            }
         }
      }
   }

   public static byte[] toJSONBytes(Object var0, SerializeConfig var1, int var2, SerializerFeature... var3) {
      return toJSONBytes(var0, var1, new SerializeFilter[0], var2, var3);
   }

   public static byte[] toJSONBytes(Object var0, SerializeConfig var1, SerializeFilter[] var2, int var3, SerializerFeature... var4) {
      SerializeWriter var100 = new SerializeWriter((Writer)null, var3, var4);

      byte[] var98;
      label855: {
         Throwable var10000;
         label859: {
            JSONSerializer var6;
            boolean var10001;
            try {
               var6 = new JSONSerializer(var100, var1);
            } catch (Throwable var96) {
               var10000 = var96;
               var10001 = false;
               break label859;
            }

            if (var2 != null) {
               int var5;
               try {
                  var5 = var2.length;
               } catch (Throwable var92) {
                  var10000 = var92;
                  var10001 = false;
                  break label859;
               }

               for(var3 = 0; var3 < var5; ++var3) {
                  SerializeFilter var99 = var2[var3];
                  if (var99 != null) {
                     try {
                        if (var99 instanceof PropertyPreFilter) {
                           var6.getPropertyPreFilters().add((PropertyPreFilter)var99);
                        }
                     } catch (Throwable var95) {
                        var10000 = var95;
                        var10001 = false;
                        break label859;
                     }

                     try {
                        if (var99 instanceof NameFilter) {
                           var6.getNameFilters().add((NameFilter)var99);
                        }
                     } catch (Throwable var91) {
                        var10000 = var91;
                        var10001 = false;
                        break label859;
                     }

                     try {
                        if (var99 instanceof ValueFilter) {
                           var6.getValueFilters().add((ValueFilter)var99);
                        }
                     } catch (Throwable var94) {
                        var10000 = var94;
                        var10001 = false;
                        break label859;
                     }

                     try {
                        if (var99 instanceof PropertyFilter) {
                           var6.getPropertyFilters().add((PropertyFilter)var99);
                        }
                     } catch (Throwable var90) {
                        var10000 = var90;
                        var10001 = false;
                        break label859;
                     }

                     try {
                        if (var99 instanceof BeforeFilter) {
                           var6.getBeforeFilters().add((BeforeFilter)var99);
                        }
                     } catch (Throwable var93) {
                        var10000 = var93;
                        var10001 = false;
                        break label859;
                     }

                     try {
                        if (var99 instanceof AfterFilter) {
                           var6.getAfterFilters().add((AfterFilter)var99);
                        }
                     } catch (Throwable var89) {
                        var10000 = var89;
                        var10001 = false;
                        break label859;
                     }
                  }
               }
            }

            label817:
            try {
               var6.write(var0);
               var98 = var100.toBytes("UTF-8");
               break label855;
            } catch (Throwable var88) {
               var10000 = var88;
               var10001 = false;
               break label817;
            }
         }

         Throwable var97 = var10000;
         var100.close();
         throw var97;
      }

      var100.close();
      return var98;
   }

   public static final byte[] toJSONBytes(Object var0, SerializeConfig var1, SerializerFeature... var2) {
      Writer var3 = (Writer)null;
      SerializeWriter var7 = new SerializeWriter((Writer)null, DEFAULT_GENERATE_FEATURE, var2);

      byte[] var6;
      try {
         JSONSerializer var8 = new JSONSerializer(var7, var1);
         var8.write(var0);
         var6 = var7.toBytes("UTF-8");
      } finally {
         var7.close();
      }

      return var6;
   }

   public static byte[] toJSONBytes(Object var0, SerializeFilter[] var1, SerializerFeature... var2) {
      return toJSONBytes(var0, SerializeConfig.globalInstance, var1, DEFAULT_GENERATE_FEATURE, var2);
   }

   public static final byte[] toJSONBytes(Object var0, SerializerFeature... var1) {
      Writer var2 = (Writer)null;
      SerializeWriter var6 = new SerializeWriter((Writer)null, DEFAULT_GENERATE_FEATURE, var1);

      byte[] var5;
      try {
         JSONSerializer var7 = new JSONSerializer(var6, SerializeConfig.globalInstance);
         var7.write(var0);
         var5 = var6.toBytes("UTF-8");
      } finally {
         var6.close();
      }

      return var5;
   }

   public static final String toJSONString(Object var0) {
      return toJSONString(var0, SerializeConfig.globalInstance, (SerializeFilter[])null, (String)null, DEFAULT_GENERATE_FEATURE);
   }

   public static final String toJSONString(Object var0, int var1, SerializerFeature... var2) {
      return toJSONString(var0, SerializeConfig.globalInstance, (SerializeFilter[])null, (String)null, var1, var2);
   }

   public static final String toJSONString(Object var0, SerializeConfig var1, SerializeFilter var2, SerializerFeature... var3) {
      int var4 = DEFAULT_GENERATE_FEATURE;
      return toJSONString(var0, var1, new SerializeFilter[]{var2}, (String)null, var4, var3);
   }

   public static String toJSONString(Object var0, SerializeConfig var1, SerializeFilter[] var2, String var3, int var4, SerializerFeature... var5) {
      SerializeWriter var8 = new SerializeWriter((Writer)null, var4, var5);

      String var143;
      label1314: {
         Throwable var10000;
         label1318: {
            int var7;
            JSONSerializer var9;
            boolean var10001;
            try {
               var9 = new JSONSerializer(var8, var1);
               var7 = var5.length;
            } catch (Throwable var141) {
               var10000 = var141;
               var10001 = false;
               break label1318;
            }

            byte var6 = 0;

            for(var4 = 0; var4 < var7; ++var4) {
               try {
                  var9.config(var5[var4], true);
               } catch (Throwable var140) {
                  var10000 = var140;
                  var10001 = false;
                  break label1318;
               }
            }

            if (var3 != null) {
               try {
                  if (var3.length() != 0) {
                     var9.setDateFormat(var3);
                     var9.config(SerializerFeature.WriteDateUseDateFormat, true);
                  }
               } catch (Throwable var139) {
                  var10000 = var139;
                  var10001 = false;
                  break label1318;
               }
            }

            if (var2 != null) {
               try {
                  var7 = var2.length;
               } catch (Throwable var135) {
                  var10000 = var135;
                  var10001 = false;
                  break label1318;
               }

               for(var4 = var6; var4 < var7; ++var4) {
                  SerializeFilter var144 = var2[var4];
                  if (var144 != null) {
                     try {
                        if (var144 instanceof PropertyPreFilter) {
                           var9.getPropertyPreFilters().add((PropertyPreFilter)var144);
                        }
                     } catch (Throwable var138) {
                        var10000 = var138;
                        var10001 = false;
                        break label1318;
                     }

                     try {
                        if (var144 instanceof NameFilter) {
                           var9.getNameFilters().add((NameFilter)var144);
                        }
                     } catch (Throwable var134) {
                        var10000 = var134;
                        var10001 = false;
                        break label1318;
                     }

                     try {
                        if (var144 instanceof ValueFilter) {
                           var9.getValueFilters().add((ValueFilter)var144);
                        }
                     } catch (Throwable var137) {
                        var10000 = var137;
                        var10001 = false;
                        break label1318;
                     }

                     try {
                        if (var144 instanceof PropertyFilter) {
                           var9.getPropertyFilters().add((PropertyFilter)var144);
                        }
                     } catch (Throwable var133) {
                        var10000 = var133;
                        var10001 = false;
                        break label1318;
                     }

                     try {
                        if (var144 instanceof BeforeFilter) {
                           var9.getBeforeFilters().add((BeforeFilter)var144);
                        }
                     } catch (Throwable var136) {
                        var10000 = var136;
                        var10001 = false;
                        break label1318;
                     }

                     try {
                        if (var144 instanceof AfterFilter) {
                           var9.getAfterFilters().add((AfterFilter)var144);
                        }
                     } catch (Throwable var132) {
                        var10000 = var132;
                        var10001 = false;
                        break label1318;
                     }
                  }
               }
            }

            label1263:
            try {
               var9.write(var0);
               var143 = var8.toString();
               break label1314;
            } catch (Throwable var131) {
               var10000 = var131;
               var10001 = false;
               break label1263;
            }
         }

         Throwable var142 = var10000;
         var8.close();
         throw var142;
      }

      var8.close();
      return var143;
   }

   public static final String toJSONString(Object var0, SerializeConfig var1, SerializeFilter[] var2, SerializerFeature... var3) {
      return toJSONString(var0, var1, var2, (String)null, DEFAULT_GENERATE_FEATURE, var3);
   }

   public static final String toJSONString(Object var0, SerializeConfig var1, SerializerFeature... var2) {
      return toJSONString(var0, var1, (SerializeFilter[])null, (String)null, DEFAULT_GENERATE_FEATURE, var2);
   }

   public static final String toJSONString(Object var0, SerializeFilter var1, SerializerFeature... var2) {
      SerializeConfig var4 = SerializeConfig.globalInstance;
      int var3 = DEFAULT_GENERATE_FEATURE;
      return toJSONString(var0, var4, new SerializeFilter[]{var1}, (String)null, var3, var2);
   }

   public static final String toJSONString(Object var0, boolean var1) {
      return !var1 ? toJSONString(var0) : toJSONString(var0, SerializerFeature.PrettyFormat);
   }

   public static final String toJSONString(Object var0, SerializeFilter[] var1, SerializerFeature... var2) {
      return toJSONString(var0, SerializeConfig.globalInstance, var1, (String)null, DEFAULT_GENERATE_FEATURE, var2);
   }

   public static final String toJSONString(Object var0, SerializerFeature... var1) {
      return toJSONString(var0, DEFAULT_GENERATE_FEATURE, var1);
   }

   public static final String toJSONStringWithDateFormat(Object var0, String var1, SerializerFeature... var2) {
      return toJSONString(var0, SerializeConfig.globalInstance, (SerializeFilter[])null, var1, DEFAULT_GENERATE_FEATURE, var2);
   }

   public static final String toJSONStringZ(Object var0, SerializeConfig var1, SerializerFeature... var2) {
      return toJSONString(var0, SerializeConfig.globalInstance, (SerializeFilter[])null, (String)null, 0, var2);
   }

   public static final <T> T toJavaObject(JSON var0, Class<T> var1) {
      return TypeUtils.cast(var0, (Class)var1, ParserConfig.global);
   }

   public static final void writeJSONStringTo(Object var0, Writer var1, SerializerFeature... var2) {
      SerializeWriter var5 = new SerializeWriter(var1, DEFAULT_GENERATE_FEATURE, var2);

      try {
         JSONSerializer var6 = new JSONSerializer(var5, SerializeConfig.globalInstance);
         var6.write(var0);
      } finally {
         var5.close();
      }

   }

   public String toJSONString() {
      Writer var1 = (Writer)null;
      SerializeWriter var5 = new SerializeWriter((Writer)null, DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY);

      String var6;
      try {
         JSONSerializer var2 = new JSONSerializer(var5, SerializeConfig.globalInstance);
         var2.write((Object)this);
         var6 = var5.toString();
      } finally {
         var5.close();
      }

      return var6;
   }

   public <T> T toJavaObject(Class<T> var1) {
      return TypeUtils.cast(this, (Class)var1, ParserConfig.getGlobalInstance());
   }

   public String toString() {
      return this.toJSONString();
   }

   public void writeJSONString(Appendable var1) {
      Writer var2 = (Writer)null;
      SerializeWriter var8 = new SerializeWriter((Writer)null, DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY);

      try {
         JSONSerializer var9 = new JSONSerializer(var8, SerializeConfig.globalInstance);
         var9.write((Object)this);
         var1.append(var8.toString());
      } catch (IOException var6) {
         JSONException var3 = new JSONException(var6.getMessage(), var6);
         throw var3;
      } finally {
         var8.close();
      }

   }
}
