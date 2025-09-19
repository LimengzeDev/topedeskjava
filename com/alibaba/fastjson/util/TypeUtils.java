package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JavaBeanDeserializer;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.serializer.SerializerFeature;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.AccessControlException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class TypeUtils {
   public static boolean compatibleWithJavaBean;
   private static volatile Map<Class, String[]> kotlinIgnores;
   private static volatile boolean kotlinIgnores_error;
   private static volatile boolean kotlin_class_klass_error;
   private static volatile boolean kotlin_error;
   private static volatile Constructor kotlin_kclass_constructor;
   private static volatile Method kotlin_kclass_getConstructors;
   private static volatile Method kotlin_kfunction_getParameters;
   private static volatile Method kotlin_kparameter_getName;
   private static volatile Class kotlin_metadata;
   private static volatile boolean kotlin_metadata_error;
   private static final ConcurrentMap<String, Class<?>> mappings;
   private static boolean setAccessibleEnable;

   static {
      Class var0 = char[].class;
      Class var2 = boolean[].class;
      Class var5 = double[].class;
      Class var8 = float[].class;
      Class var1 = long[].class;
      Class var3 = int[].class;
      Class var7 = short[].class;
      Class var4 = byte[].class;
      ConcurrentHashMap var6 = new ConcurrentHashMap(36, 0.75F, 1);
      mappings = var6;
      var6.put("byte", Byte.TYPE);
      var6.put("short", Short.TYPE);
      var6.put("int", Integer.TYPE);
      var6.put("long", Long.TYPE);
      var6.put("float", Float.TYPE);
      var6.put("double", Double.TYPE);
      var6.put("boolean", Boolean.TYPE);
      var6.put("char", Character.TYPE);
      var6.put("[byte", var4);
      var6.put("[short", var7);
      var6.put("[int", var3);
      var6.put("[long", var1);
      var6.put("[float", var8);
      var6.put("[double", var5);
      var6.put("[boolean", var2);
      var6.put("[char", var0);
      var6.put("[B", var4);
      var6.put("[S", var7);
      var6.put("[I", var3);
      var6.put("[J", var1);
      var6.put("[F", var8);
      var6.put("[D", var5);
      var6.put("[C", var0);
      var6.put("[Z", var2);
      var6.put("java.util.HashMap", HashMap.class);
      var6.put("java.util.TreeMap", TreeMap.class);
      var6.put("java.util.Date", Date.class);
      var6.put("com.alibaba.fastjson.JSONObject", JSONObject.class);
      var6.put("java.util.concurrent.ConcurrentHashMap", ConcurrentHashMap.class);
      var6.put("java.text.SimpleDateFormat", SimpleDateFormat.class);
      var6.put("java.lang.StackTraceElement", StackTraceElement.class);
      var6.put("java.lang.RuntimeException", RuntimeException.class);
   }

   public static void addMapping(String var0, Class<?> var1) {
      mappings.put(var0, var1);
   }

   public static final <T> T cast(Object var0, Class<T> var1, ParserConfig var2) {
      return cast(var0, var1, var2, 0);
   }

   public static final <T> T cast(Object var0, Class<T> var1, ParserConfig var2, int var3) {
      if (var0 == null) {
         return null;
      } else if (var1 == null) {
         throw new IllegalArgumentException("clazz is null");
      } else if (var1 == var0.getClass()) {
         return var0;
      } else if (var0 instanceof Map) {
         if (var1 == Map.class) {
            return var0;
         } else {
            Map var14 = (Map)var0;
            return var1 == Object.class && !var14.containsKey("@type") ? var0 : castToJavaBean(var14, var1, var2, var3);
         }
      } else {
         boolean var4 = var1.isArray();
         var3 = 0;
         if (var4) {
            if (var0 instanceof Collection) {
               Collection var12 = (Collection)var0;
               var0 = Array.newInstance(var1.getComponentType(), var12.size());

               for(Iterator var13 = var12.iterator(); var13.hasNext(); ++var3) {
                  Array.set(var0, var3, cast(var13.next(), var1.getComponentType(), var2));
               }

               return var0;
            }

            if (var1 == byte[].class) {
               return castToBytes(var0);
            }
         }

         if (var1.isAssignableFrom(var0.getClass())) {
            return var0;
         } else if (var1 != Boolean.TYPE && var1 != Boolean.class) {
            if (var1 != Byte.TYPE && var1 != Byte.class) {
               if ((var1 == Character.TYPE || var1 == Character.class) && var0 instanceof String) {
                  String var5 = (String)var0;
                  if (var5.length() == 1) {
                     return var5.charAt(0);
                  }
               }

               if (var1 != Short.TYPE && var1 != Short.class) {
                  if (var1 != Integer.TYPE && var1 != Integer.class) {
                     if (var1 != Long.TYPE && var1 != Long.class) {
                        if (var1 != Float.TYPE && var1 != Float.class) {
                           if (var1 != Double.TYPE && var1 != Double.class) {
                              if (var1 == String.class) {
                                 return castToString(var0);
                              } else if (var1 == BigDecimal.class) {
                                 return castToBigDecimal(var0);
                              } else if (var1 == BigInteger.class) {
                                 return castToBigInteger(var0);
                              } else if (var1 == Date.class) {
                                 return castToDate(var0);
                              } else if (var1.isEnum()) {
                                 return castToEnum(var0, var1, var2);
                              } else if (Calendar.class.isAssignableFrom(var1)) {
                                 Date var10 = castToDate(var0);
                                 Calendar var9;
                                 if (var1 == Calendar.class) {
                                    var9 = Calendar.getInstance(JSON.defaultTimeZone, JSON.defaultLocale);
                                 } else {
                                    try {
                                       var9 = (Calendar)var1.newInstance();
                                    } catch (Exception var6) {
                                       StringBuilder var11 = new StringBuilder();
                                       var11.append("can not cast to : ");
                                       var11.append(var1.getName());
                                       throw new JSONException(var11.toString(), var6);
                                    }
                                 }

                                 var9.setTime(var10);
                                 return var9;
                              } else {
                                 if (var0 instanceof String) {
                                    String var7 = (String)var0;
                                    if (var7.length() == 0 || "null".equals(var7)) {
                                       return null;
                                    }

                                    if (var1 == Currency.class) {
                                       return Currency.getInstance(var7);
                                    }
                                 }

                                 StringBuilder var8 = new StringBuilder();
                                 var8.append("can not cast to : ");
                                 var8.append(var1.getName());
                                 throw new JSONException(var8.toString());
                              }
                           } else {
                              return castToDouble(var0);
                           }
                        } else {
                           return castToFloat(var0);
                        }
                     } else {
                        return castToLong(var0);
                     }
                  } else {
                     return castToInt(var0);
                  }
               } else {
                  return castToShort(var0);
               }
            } else {
               return castToByte(var0);
            }
         } else {
            return castToBoolean(var0);
         }
      }
   }

   public static final <T> T cast(Object var0, ParameterizedType var1, ParserConfig var2) {
      Type var5 = var1.getRawType();
      Type var3;
      Iterator var7;
      if (var5 == Set.class || var5 == HashSet.class || var5 == TreeSet.class || var5 == List.class || var5 == ArrayList.class) {
         var3 = var1.getActualTypeArguments()[0];
         if (var0 instanceof Iterable) {
            Object var9;
            if (var5 != Set.class && var5 != HashSet.class) {
               if (var5 == TreeSet.class) {
                  var9 = new TreeSet();
               } else {
                  var9 = new ArrayList();
               }
            } else {
               var9 = new HashSet();
            }

            var7 = ((Iterable)var0).iterator();

            while(var7.hasNext()) {
               ((Collection)var9).add(cast(var7.next(), var3, var2));
            }

            return var9;
         }
      }

      if (var5 == Map.class || var5 == HashMap.class) {
         var3 = var1.getActualTypeArguments()[0];
         Type var4 = var1.getActualTypeArguments()[1];
         if (var0 instanceof Map) {
            HashMap var8 = new HashMap();
            var7 = ((Map)var0).entrySet().iterator();

            while(var7.hasNext()) {
               Map.Entry var11 = (Map.Entry)var7.next();
               var8.put(cast(var11.getKey(), var3, var2), cast(var11.getValue(), var4, var2));
            }

            return var8;
         }
      }

      if (var0 instanceof String) {
         String var10 = (String)var0;
         if (var10.length() == 0 || "null".equals(var10)) {
            return null;
         }
      }

      if (var1.getActualTypeArguments().length == 1 && var1.getActualTypeArguments()[0] instanceof WildcardType) {
         return cast(var0, var5, var2);
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("can not cast to : ");
         var6.append(var1);
         throw new JSONException(var6.toString());
      }
   }

   public static final <T> T cast(Object var0, Type var1, ParserConfig var2) {
      if (var0 == null) {
         return null;
      } else if (var1 instanceof Class) {
         return cast(var0, (Class)var1, var2);
      } else if (var1 instanceof ParameterizedType) {
         return cast(var0, (ParameterizedType)var1, var2);
      } else {
         if (var0 instanceof String) {
            String var4 = (String)var0;
            if (var4.length() == 0 || "null".equals(var4)) {
               return null;
            }
         }

         if (var1 instanceof TypeVariable) {
            return var0;
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("can not cast to : ");
            var3.append(var1);
            throw new JSONException(var3.toString());
         }
      }
   }

   public static final BigDecimal castToBigDecimal(Object var0) {
      Object var1 = null;
      if (var0 == null) {
         return null;
      } else if (var0 instanceof BigDecimal) {
         return (BigDecimal)var0;
      } else if (var0 instanceof BigInteger) {
         return new BigDecimal((BigInteger)var0);
      } else {
         String var2 = var0.toString();
         BigDecimal var3 = (BigDecimal)var1;
         if (var2.length() != 0) {
            if ("null".equals(var2)) {
               var3 = (BigDecimal)var1;
            } else {
               var3 = new BigDecimal(var2);
            }
         }

         return var3;
      }
   }

   public static final BigInteger castToBigInteger(Object var0) {
      Object var1 = null;
      if (var0 == null) {
         return null;
      } else if (var0 instanceof BigInteger) {
         return (BigInteger)var0;
      } else if (!(var0 instanceof Float) && !(var0 instanceof Double)) {
         String var2 = var0.toString();
         BigInteger var3 = (BigInteger)var1;
         if (var2.length() != 0) {
            if ("null".equals(var2)) {
               var3 = (BigInteger)var1;
            } else {
               var3 = new BigInteger(var2);
            }
         }

         return var3;
      } else {
         return BigInteger.valueOf(((Number)var0).longValue());
      }
   }

   public static final Boolean castToBoolean(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Boolean) {
         return (Boolean)var0;
      } else if (var0 instanceof Number) {
         int var1 = ((Number)var0).intValue();
         boolean var2 = true;
         if (var1 != 1) {
            var2 = false;
         }

         return var2;
      } else {
         if (var0 instanceof String) {
            String var3 = (String)var0;
            if (var3.length() == 0 || "null".equals(var3)) {
               return null;
            }

            if ("true".equalsIgnoreCase(var3) || "1".equals(var3)) {
               return Boolean.TRUE;
            }

            if ("false".equalsIgnoreCase(var3) || "0".equals(var3)) {
               return Boolean.FALSE;
            }
         }

         StringBuilder var4 = new StringBuilder();
         var4.append("can not cast to int, value : ");
         var4.append(var0);
         throw new JSONException(var4.toString());
      }
   }

   public static final Byte castToByte(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Number) {
         return ((Number)var0).byteValue();
      } else if (var0 instanceof String) {
         String var2 = (String)var0;
         return var2.length() != 0 && !"null".equals(var2) ? Byte.parseByte(var2) : null;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("can not cast to byte, value : ");
         var1.append(var0);
         throw new JSONException(var1.toString());
      }
   }

   public static final byte[] castToBytes(Object var0) {
      if (var0 instanceof byte[]) {
         return (byte[])var0;
      } else if (var0 instanceof String) {
         String var2 = (String)var0;
         return JSONLexer.decodeFast(var2, 0, var2.length());
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("can not cast to int, value : ");
         var1.append(var0);
         throw new JSONException(var1.toString());
      }
   }

   public static final Character castToChar(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Character) {
         return (Character)var0;
      } else {
         StringBuilder var1;
         if (var0 instanceof String) {
            String var2 = (String)var0;
            if (var2.length() == 0) {
               return null;
            } else if (var2.length() == 1) {
               return var2.charAt(0);
            } else {
               var1 = new StringBuilder();
               var1.append("can not cast to byte, value : ");
               var1.append(var0);
               throw new JSONException(var1.toString());
            }
         } else {
            var1 = new StringBuilder();
            var1.append("can not cast to byte, value : ");
            var1.append(var0);
            throw new JSONException(var1.toString());
         }
      }
   }

   public static final Date castToDate(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Calendar) {
         return ((Calendar)var0).getTime();
      } else if (var0 instanceof Date) {
         return (Date)var0;
      } else {
         long var1 = -1L;
         if (var0 instanceof Number) {
            var1 = ((Number)var0).longValue();
         }

         if (var0 instanceof String) {
            String var3 = (String)var0;
            if (var3.indexOf(45) != -1) {
               String var5;
               if (var3.length() == JSON.DEFFAULT_DATE_FORMAT.length()) {
                  var5 = JSON.DEFFAULT_DATE_FORMAT;
               } else if (var3.length() == 10) {
                  var5 = "yyyy-MM-dd";
               } else if (var3.length() == 19) {
                  var5 = "yyyy-MM-dd HH:mm:ss";
               } else if (var3.length() == 29 && var3.charAt(26) == ':' && var3.charAt(28) == '0') {
                  var5 = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX";
               } else {
                  var5 = "yyyy-MM-dd HH:mm:ss.SSS";
               }

               SimpleDateFormat var6 = new SimpleDateFormat(var5, JSON.defaultLocale);
               var6.setTimeZone(JSON.defaultTimeZone);

               try {
                  Date var8 = var6.parse(var3);
                  return var8;
               } catch (ParseException var4) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("can not cast to Date, value : ");
                  var7.append(var3);
                  throw new JSONException(var7.toString());
               }
            }

            if (var3.length() == 0 || "null".equals(var3)) {
               return null;
            }

            var1 = Long.parseLong(var3);
         }

         if (var1 >= 0L) {
            return new Date(var1);
         } else {
            StringBuilder var9 = new StringBuilder();
            var9.append("can not cast to Date, value : ");
            var9.append(var0);
            throw new JSONException(var9.toString());
         }
      }
   }

   public static final Double castToDouble(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Number) {
         return ((Number)var0).doubleValue();
      } else if (var0 instanceof String) {
         String var2 = var0.toString();
         return var2.length() != 0 && !"null".equals(var2) && !"NULL".equals(var2) ? Double.parseDouble(var2) : null;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("can not cast to double, value : ");
         var1.append(var0);
         throw new JSONException(var1.toString());
      }
   }

   public static final <T> T castToEnum(Object var0, Class<T> var1, ParserConfig var2) {
      int var3;
      Object[] var6;
      label27: {
         StringBuilder var5;
         try {
            if (var0 instanceof String) {
               String var7 = (String)var0;
               if (var7.length() == 0) {
                  return null;
               }

               return Enum.valueOf(var1, var7);
            }

            if (var0 instanceof Number) {
               var3 = ((Number)var0).intValue();
               var6 = var1.getEnumConstants();
               if (var3 < var6.length) {
                  break label27;
               }
            }
         } catch (Exception var4) {
            var5 = new StringBuilder();
            var5.append("can not cast to : ");
            var5.append(var1.getName());
            throw new JSONException(var5.toString(), var4);
         }

         var5 = new StringBuilder();
         var5.append("can not cast to : ");
         var5.append(var1.getName());
         throw new JSONException(var5.toString());
      }

      var0 = var6[var3];
      return var0;
   }

   public static final Float castToFloat(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Number) {
         return ((Number)var0).floatValue();
      } else if (var0 instanceof String) {
         String var2 = var0.toString();
         return var2.length() != 0 && !"null".equals(var2) ? Float.parseFloat(var2) : null;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("can not cast to float, value : ");
         var1.append(var0);
         throw new JSONException(var1.toString());
      }
   }

   public static final Integer castToInt(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Integer) {
         return (Integer)var0;
      } else if (var0 instanceof Number) {
         return ((Number)var0).intValue();
      } else if (var0 instanceof String) {
         String var2 = (String)var0;
         return var2.length() != 0 && !"null".equals(var2) ? Integer.parseInt(var2) : null;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("can not cast to int, value : ");
         var1.append(var0);
         throw new JSONException(var1.toString());
      }
   }

   public static final <T> T castToJavaBean(Object var0, Class<T> var1) {
      return cast(var0, var1, ParserConfig.global);
   }

   public static final <T> T castToJavaBean(Map<String, Object> var0, Class<T> var1, ParserConfig var2) {
      return castToJavaBean(var0, var1, var2, 0);
   }

   public static final <T> T castToJavaBean(Map<String, Object> var0, Class<T> var1, ParserConfig var2, int var3) {
      byte var4 = 0;
      Exception var10000;
      boolean var10001;
      String var39;
      if (var1 == StackTraceElement.class) {
         label163: {
            Number var33;
            String var36;
            String var38;
            try {
               var38 = (String)var0.get("className");
               var36 = (String)var0.get("methodName");
               var39 = (String)var0.get("fileName");
               var33 = (Number)var0.get("lineNumber");
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label163;
            }

            if (var33 == null) {
               var3 = var4;
            } else {
               try {
                  var3 = var33.intValue();
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label163;
               }
            }

            try {
               return new StackTraceElement(var38, var36, var39, var3);
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
            }
         }
      } else {
         label167: {
            boolean var5;
            Object var7;
            try {
               var7 = var0.get("@type");
               var5 = var7 instanceof String;
            } catch (Exception var26) {
               var10000 = var26;
               var10001 = false;
               break label167;
            }

            Object var8 = null;
            ParserConfig var6 = var2;
            if (var5) {
               try {
                  var39 = (String)var7;
               } catch (Exception var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label167;
               }

               ParserConfig var40 = var2;
               if (var2 == null) {
                  try {
                     var40 = ParserConfig.global;
                  } catch (Exception var24) {
                     var10000 = var24;
                     var10001 = false;
                     break label167;
                  }
               }

               Class var34;
               try {
                  var34 = var40.checkAutoType(var39, (Class)null, var3);
               } catch (Exception var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label167;
               }

               if (var34 == null) {
                  try {
                     StringBuilder var35 = new StringBuilder();
                     var35.append(var39);
                     var35.append(" not found");
                     ClassNotFoundException var32 = new ClassNotFoundException(var35.toString());
                     throw var32;
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label167;
                  }
               }

               var6 = var40;

               try {
                  if (!var34.equals(var1)) {
                     return castToJavaBean(var0, var34, var40, var3);
                  }
               } catch (Exception var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label167;
               }
            }

            JSONObject var29;
            label165: {
               label155: {
                  try {
                     if (!var1.isInterface()) {
                        break label155;
                     }

                     if (var0 instanceof JSONObject) {
                        var29 = (JSONObject)var0;
                        break label165;
                     }
                  } catch (Exception var28) {
                     var10000 = var28;
                     var10001 = false;
                     break label167;
                  }

                  try {
                     var29 = new JSONObject(var0);
                     break label165;
                  } catch (Exception var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label167;
                  }
               }

               if (var1 == String.class) {
                  try {
                     if (var0 instanceof JSONObject) {
                        return var0.toString();
                     }
                  } catch (Exception var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label167;
                  }
               }

               var2 = var6;
               if (var6 == null) {
                  try {
                     var2 = ParserConfig.global;
                  } catch (Exception var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label167;
                  }
               }

               ObjectDeserializer var41;
               try {
                  var41 = var2.getDeserializer(var1);
               } catch (Exception var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label167;
               }

               JavaBeanDeserializer var30 = (JavaBeanDeserializer)var8;

               try {
                  if (var41 instanceof JavaBeanDeserializer) {
                     var30 = (JavaBeanDeserializer)var41;
                  }
               } catch (Exception var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label167;
               }

               if (var30 != null) {
                  try {
                     return var30.createInstance(var0, var2);
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label167;
                  }
               } else {
                  try {
                     JSONException var31 = new JSONException("can not get javaBeanDeserializer");
                     throw var31;
                  } catch (Exception var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label167;
                  }
               }
            }

            var2 = var6;
            if (var6 == null) {
               try {
                  var2 = ParserConfig.getGlobalInstance();
               } catch (Exception var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label167;
               }
            }

            try {
               if (var2.getDeserializer(var1) != null) {
                  return JSON.parseObject(JSON.toJSONString(var29), var1);
               }
            } catch (Exception var27) {
               var10000 = var27;
               var10001 = false;
               break label167;
            }

            try {
               return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{var1}, var29);
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
            }
         }
      }

      Exception var37 = var10000;
      throw new JSONException(var37.getMessage(), var37);
   }

   public static final Long castToLong(Object var0) {
      Calendar var3 = null;
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Number) {
         return ((Number)var0).longValue();
      } else {
         if (var0 instanceof String) {
            label49: {
               String var5 = (String)var0;
               if (var5.length() == 0 || "null".equals(var5)) {
                  return null;
               }

               long var1;
               try {
                  var1 = Long.parseLong(var5);
               } catch (NumberFormatException var6) {
                  JSONLexer var4 = new JSONLexer(var5);
                  if (var4.scanISO8601DateIfMatch(false)) {
                     var3 = var4.calendar;
                  }

                  var4.close();
                  if (var3 != null) {
                     return var3.getTimeInMillis();
                  }
                  break label49;
               }

               return var1;
            }
         }

         StringBuilder var7 = new StringBuilder();
         var7.append("can not cast to long, value : ");
         var7.append(var0);
         throw new JSONException(var7.toString());
      }
   }

   public static final Short castToShort(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Number) {
         return ((Number)var0).shortValue();
      } else if (var0 instanceof String) {
         String var2 = (String)var0;
         return var2.length() != 0 && !"null".equals(var2) ? Short.parseShort(var2) : null;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("can not cast to short, value : ");
         var1.append(var0);
         throw new JSONException(var1.toString());
      }
   }

   public static final String castToString(Object var0) {
      return var0 == null ? null : var0.toString();
   }

   public static Type checkPrimitiveArray(GenericArrayType var0) {
      Type var3 = var0.getGenericComponentType();

      StringBuilder var1;
      String var2;
      for(var2 = "["; var3 instanceof GenericArrayType; var2 = var1.toString()) {
         var3 = ((GenericArrayType)var3).getGenericComponentType();
         var1 = new StringBuilder();
         var1.append(var2);
         var1.append(var2);
      }

      Object var12 = var0;
      if (var3 instanceof Class) {
         Class var13 = (Class)var3;
         var12 = var0;
         if (var13.isPrimitive()) {
            label101: {
               boolean var10001;
               try {
                  if (var13 == Boolean.TYPE) {
                     var1 = new StringBuilder();
                     var1.append(var2);
                     var1.append("Z");
                     var12 = Class.forName(var1.toString());
                     return (Type)var12;
                  }
               } catch (ClassNotFoundException var11) {
                  var10001 = false;
                  break label101;
               }

               try {
                  if (var13 == Character.TYPE) {
                     var1 = new StringBuilder();
                     var1.append(var2);
                     var1.append("C");
                     var12 = Class.forName(var1.toString());
                     return (Type)var12;
                  }
               } catch (ClassNotFoundException var7) {
                  var10001 = false;
                  break label101;
               }

               try {
                  if (var13 == Byte.TYPE) {
                     var1 = new StringBuilder();
                     var1.append(var2);
                     var1.append("B");
                     var12 = Class.forName(var1.toString());
                     return (Type)var12;
                  }
               } catch (ClassNotFoundException var10) {
                  var10001 = false;
                  break label101;
               }

               try {
                  if (var13 == Short.TYPE) {
                     var1 = new StringBuilder();
                     var1.append(var2);
                     var1.append("S");
                     var12 = Class.forName(var1.toString());
                     return (Type)var12;
                  }
               } catch (ClassNotFoundException var6) {
                  var10001 = false;
                  break label101;
               }

               try {
                  if (var13 == Integer.TYPE) {
                     var1 = new StringBuilder();
                     var1.append(var2);
                     var1.append("I");
                     var12 = Class.forName(var1.toString());
                     return (Type)var12;
                  }
               } catch (ClassNotFoundException var9) {
                  var10001 = false;
                  break label101;
               }

               try {
                  if (var13 == Long.TYPE) {
                     var1 = new StringBuilder();
                     var1.append(var2);
                     var1.append("J");
                     var12 = Class.forName(var1.toString());
                     return (Type)var12;
                  }
               } catch (ClassNotFoundException var5) {
                  var10001 = false;
                  break label101;
               }

               try {
                  if (var13 == Float.TYPE) {
                     var1 = new StringBuilder();
                     var1.append(var2);
                     var1.append("F");
                     var12 = Class.forName(var1.toString());
                     return (Type)var12;
                  }
               } catch (ClassNotFoundException var8) {
                  var10001 = false;
                  break label101;
               }

               var12 = var0;

               try {
                  if (var13 == Double.TYPE) {
                     var1 = new StringBuilder();
                     var1.append(var2);
                     var1.append("D");
                     var12 = Class.forName(var1.toString());
                  }

                  return (Type)var12;
               } catch (ClassNotFoundException var4) {
                  var10001 = false;
               }
            }

            var12 = var0;
         }
      }

      return (Type)var12;
   }

   public static List<FieldInfo> computeGetters(Class<?> var0, int var1, boolean var2, JSONType var3, Map<String, String> var4, boolean var5, boolean var6, boolean var7, PropertyNamingStrategy var8) {
      int var11 = var1;
      Map var22 = var4;
      LinkedHashMap var15 = new LinkedHashMap();
      HashMap var20 = new HashMap();
      Field[] var16 = var0.getDeclaredFields();
      Field[] var25 = var16;
      LinkedHashMap var19 = var15;
      int var12 = var1;
      Map var24 = var4;
      if (!var2) {
         var2 = isKotlin(var0);
         ArrayList var18 = new ArrayList();

         int var13;
         int var14;
         for(Class var17 = var0; var17 != null && var17 != Object.class; var17 = var17.getSuperclass()) {
            Method[] var21 = var17.getDeclaredMethods();
            var13 = var21.length;

            for(var12 = 0; var12 < var13; ++var12) {
               Method var49 = var21[var12];
               var14 = var49.getModifiers();
               if ((var14 & 8) == 0 && (var14 & 2) == 0 && (var14 & 256) == 0 && (var14 & 4) == 0 && !var49.getReturnType().equals(Void.TYPE) && var49.getParameterTypes().length == 0 && var49.getReturnType() != ClassLoader.class && var49.getDeclaringClass() != Object.class) {
                  var18.add(var49);
               }
            }
         }

         Annotation[][] var44 = (Annotation[][])null;
         Iterator var29 = var18.iterator();
         var19 = null;
         String[] var46 = null;
         Object var23 = var46;
         Object var55 = var46;
         HashMap var45 = var20;
         Constructor[] var51 = var19;

         label462:
         while(true) {
            String var28;
            Method var30;
            JSONField var52;
            do {
               do {
                  var25 = var16;
                  var19 = var15;
                  var12 = var11;
                  var24 = var22;
                  if (!var29.hasNext()) {
                     break label462;
                  }

                  var30 = (Method)var29.next();
                  var28 = var30.getName();
               } while(var28.equals("getMetaClass") && var30.getReturnType().getName().equals("groovy.lang.MetaClass"));

               JSONField var62;
               if (var6) {
                  var62 = (JSONField)var30.getAnnotation(JSONField.class);
               } else {
                  var62 = null;
               }

               var52 = var62;
               if (var62 == null) {
                  var52 = var62;
                  if (var6) {
                     var52 = getSupperMethodAnnotation(var0, var30);
                  }
               }
            } while(var2 && isKotlinIgnore(var0, var28));

            JSONField var27;
            Constructor[] var63;
            String[] var64;
            label515: {
               if (var52 == null && var2) {
                  if (var51 == null) {
                     label509: {
                        var63 = var0.getDeclaredConstructors();
                        var12 = var63.length;
                        Object var53 = var55;
                        if (var12 == 1) {
                           Object var9 = 0;
                           var55 = var63[0].getParameterAnnotations();
                           var46 = getKoltinConstructorParameters(var0);
                           if (var46 != null) {
                              String[] var57 = new String[var46.length];
                              System.arraycopy(var46, 0, var57, 0, var46.length);
                              Arrays.sort(var57);

                              for(var23 = new short[var46.length]; var9 < var46.length; var9 = (short)(var9 + 1)) {
                                 ((Object[])var23)[Arrays.binarySearch(var57, var46[var9])] = var9;
                              }

                              var46 = var57;
                              var51 = var63;
                              break label509;
                           }

                           var53 = var55;
                        }

                        var55 = var53;
                        var51 = var63;
                     }
                  }

                  if (var46 != null && var23 != null && var28.startsWith("get")) {
                     String var65 = decapitalize(var28.substring(3));
                     var14 = Arrays.binarySearch(var46, var65);
                     var13 = var14;
                     if (var14 < 0) {
                        var12 = 0;

                        while(true) {
                           var13 = var14;
                           if (var12 >= var46.length) {
                              break;
                           }

                           if (var65.equalsIgnoreCase(var46[var12])) {
                              var13 = var12;
                              break;
                           }

                           ++var12;
                        }
                     }

                     String[] var67 = var46;
                     if (var13 >= 0) {
                        Object var66 = ((Object[])var55)[((Object[])var23)[var13]];
                        var67 = var46;
                        if (var66 != null) {
                           var13 = ((Object[])var66).length;
                           var12 = 0;

                           while(true) {
                              var67 = var46;
                              if (var12 >= var13) {
                                 break;
                              }

                              Object var69 = ((Object[])var66)[var12];
                              if (var69 instanceof JSONField) {
                                 var27 = (JSONField)var69;
                                 var64 = var46;
                                 var63 = var51;
                                 break label515;
                              }

                              ++var12;
                           }
                        }
                     }

                     var64 = var67;
                  } else {
                     var64 = var46;
                  }

                  var63 = var51;
               } else {
                  var63 = var51;
                  var64 = var46;
               }

               var27 = var52;
            }

            Map var58;
            label459: {
               label458: {
                  label493: {
                     char var10;
                     String var56;
                     StringBuilder var60;
                     JSONField var61;
                     label456: {
                        label455: {
                           label494: {
                              if (var27 != null) {
                                 if (!var27.serialize()) {
                                    break label493;
                                 }

                                 var12 = var27.ordinal();
                                 var13 = SerializerFeature.of(var27.serialzeFeatures());
                                 if (var27.name().length() != 0) {
                                    var56 = var27.name();
                                    String var50 = var56;
                                    if (var22 != null) {
                                       var56 = (String)var22.get(var56);
                                       var50 = var56;
                                       if (var56 == null) {
                                          break label493;
                                       }
                                    }

                                    setAccessible(var0, var30, var11);
                                    var15.put(var50, new FieldInfo(var50, var30, (Field)null, var0, (Type)null, var12, var13, var27, (JSONField)null, true));
                                    break label494;
                                 }

                                 var11 = var13;
                              } else {
                                 var12 = 0;
                                 var11 = 0;
                              }

                              if (!var28.startsWith("get")) {
                                 break label456;
                              }

                              if (var28.length() < 4) {
                                 break label455;
                              }

                              if (!var28.equals("getClass")) {
                                 var10 = var28.charAt(3);
                                 if (Character.isUpperCase(var10)) {
                                    if (compatibleWithJavaBean) {
                                       var56 = decapitalize(var28.substring(3));
                                    } else {
                                       var60 = new StringBuilder();
                                       var60.append(Character.toLowerCase(var28.charAt(3)));
                                       var60.append(var28.substring(4));
                                       var56 = var60.toString();
                                    }
                                 } else if (var10 == '_') {
                                    var56 = var28.substring(4);
                                 } else if (var10 == 'f') {
                                    var56 = var28.substring(3);
                                 } else {
                                    if (var28.length() < 5 || !Character.isUpperCase(var28.charAt(4))) {
                                       break label455;
                                    }

                                    var56 = decapitalize(var28.substring(3));
                                 }

                                 if (!isJSONTypeIgnore(var0, var3, var56)) {
                                    label513: {
                                       Field var31 = getField(var0, var56, var16, var45);
                                       String var26;
                                       boolean var41;
                                       if (var31 != null) {
                                          label498: {
                                             if (var6) {
                                                var61 = (JSONField)var31.getAnnotation(JSONField.class);
                                             } else {
                                                var61 = null;
                                             }

                                             if (var61 != null) {
                                                if (!var61.serialize()) {
                                                   break label513;
                                                }

                                                var13 = var61.ordinal();
                                                var14 = SerializerFeature.of(var61.serialzeFeatures());
                                                var12 = var13;
                                                var11 = var14;
                                                if (var61.name().length() != 0) {
                                                   var26 = var61.name();
                                                   var56 = var26;
                                                   if (var22 != null) {
                                                      var26 = (String)var22.get(var26);
                                                      var56 = var26;
                                                      if (var26 == null) {
                                                         break label513;
                                                      }
                                                   }

                                                   var12 = var13;
                                                   var41 = true;
                                                   var11 = var14;
                                                   break label498;
                                                }
                                             }

                                             var41 = false;
                                          }
                                       } else {
                                          var41 = false;
                                          var61 = null;
                                       }

                                       var26 = var56;
                                       if (var8 != null) {
                                          var26 = var56;
                                          if (!var41) {
                                             var26 = var8.translate(var56);
                                          }
                                       }

                                       var56 = var26;
                                       if (var22 != null) {
                                          var26 = (String)var22.get(var26);
                                          var56 = var26;
                                          if (var26 == null) {
                                             var11 = var1;
                                             var58 = var22;
                                             break label459;
                                          }
                                       }

                                       setAccessible(var0, var30, var1);
                                       var15.put(var56, new FieldInfo(var56, var30, var31, var0, (Type)null, var12, var11, var27, var61, var7));
                                       break label456;
                                    }

                                    var58 = var22;
                                    break label458;
                                 }
                              }
                           }

                           var58 = var22;
                           break label458;
                        }

                        var58 = var4;
                        break label458;
                     }

                     label499: {
                        String var59;
                        Field var70;
                        label514: {
                           if (var28.startsWith("is") && var28.length() >= 3) {
                              label511: {
                                 var10 = var28.charAt(2);
                                 if (Character.isUpperCase(var10)) {
                                    if (compatibleWithJavaBean) {
                                       var56 = decapitalize(var28.substring(2));
                                    } else {
                                       var60 = new StringBuilder();
                                       var60.append(Character.toLowerCase(var28.charAt(2)));
                                       var60.append(var28.substring(3));
                                       var56 = var60.toString();
                                    }
                                 } else if (var10 == '_') {
                                    var56 = var28.substring(3);
                                 } else {
                                    if (var10 != 'f') {
                                       break label511;
                                    }

                                    var56 = var28.substring(2);
                                 }

                                 if (!isJSONTypeIgnore(var0, var3, var56)) {
                                    var70 = getField(var0, var56, var16, var45);
                                    if (var70 == null) {
                                       var70 = getField(var0, var28, var16, var45);
                                    }

                                    if (var70 == null) {
                                       var13 = var12;
                                       var61 = null;
                                       var12 = var11;
                                       var11 = var13;
                                       break label514;
                                    }

                                    if (var6) {
                                       var61 = (JSONField)var70.getAnnotation(JSONField.class);
                                    } else {
                                       var61 = null;
                                    }

                                    if (var61 == null) {
                                       var13 = var12;
                                       var12 = var11;
                                       var11 = var13;
                                       break label514;
                                    }

                                    if (var61.serialize()) {
                                       var11 = var61.ordinal();
                                       var12 = SerializerFeature.of(var61.serialzeFeatures());
                                       if (var61.name().length() != 0) {
                                          var59 = var61.name();
                                          var56 = var59;
                                          if (var4 != null) {
                                             var59 = (String)var4.get(var59);
                                             var56 = var59;
                                             if (var59 == null) {
                                                break label499;
                                             }
                                          }
                                       }
                                       break label514;
                                    }
                                 }
                              }
                           }

                           var11 = var1;
                           var58 = var4;
                           break label459;
                        }

                        var59 = var56;
                        if (var8 != null) {
                           var59 = var8.translate(var56);
                        }

                        var56 = var59;
                        if (var4 != null) {
                           var59 = (String)var4.get(var59);
                           var56 = var59;
                           if (var59 == null) {
                              break label499;
                           }
                        }

                        setAccessible(var0, var70, var1);
                        setAccessible(var0, var30, var1);
                        FieldInfo var68 = new FieldInfo(var56, var30, var70, var0, (Type)null, var11, var12, var27, var61, var7);
                        var15.put(var56, var68);
                        var58 = var4;
                        var11 = var1;
                        break label459;
                     }

                     var58 = var4;
                     var11 = var1;
                     break label459;
                  }

                  var58 = var22;
                  break label459;
               }

               var11 = var1;
            }

            var46 = var64;
            var51 = var63;
            var22 = var58;
         }
      }

      ArrayList var40 = new ArrayList(var25.length);
      var11 = var25.length;

      for(var1 = 0; var1 < var11; ++var1) {
         Field var35 = var25[var1];
         if ((var35.getModifiers() & 8) == 0 && !var35.getName().equals("this$0") && (var35.getModifiers() & 1) != 0) {
            var40.add(var35);
         }
      }

      for(Class var37 = var0.getSuperclass(); var37 != null && var37 != Object.class; var37 = var37.getSuperclass()) {
         var16 = var37.getDeclaredFields();
         var11 = var16.length;

         for(var1 = 0; var1 < var11; ++var1) {
            Field var47 = var16[var1];
            if ((var47.getModifiers() & 8) == 0 && (var47.getModifiers() & 1) != 0) {
               var40.add(var47);
            }
         }
      }

      Iterator var43 = var40.iterator();

      while(var43.hasNext()) {
         Field var54 = (Field)var43.next();
         JSONField var48;
         if (var6) {
            var48 = (JSONField)var54.getAnnotation(JSONField.class);
         } else {
            var48 = null;
         }

         String var42 = var54.getName();
         if (var48 != null) {
            if (!var48.serialize()) {
               continue;
            }

            var1 = var48.ordinal();
            var11 = SerializerFeature.of(var48.serialzeFeatures());
            if (var48.name().length() != 0) {
               var42 = var48.name();
            }
         } else {
            var1 = 0;
            var11 = 0;
         }

         String var38 = var42;
         if (var24 != null) {
            var42 = (String)var24.get(var42);
            var38 = var42;
            if (var42 == null) {
               continue;
            }
         }

         var42 = var38;
         if (var8 != null) {
            var42 = var8.translate(var38);
         }

         if (!var19.containsKey(var42)) {
            setAccessible(var0, var54, var12);
            var19.put(var42, new FieldInfo(var42, (Method)null, var54, var0, (Type)null, var1, var11, (JSONField)null, var48, var7));
         }
      }

      String[] var32;
      boolean var36;
      ArrayList var39;
      label277: {
         var39 = new ArrayList();
         if (var3 != null) {
            String[] var34 = var3.orders();
            var32 = var34;
            if (var34 != null) {
               var32 = var34;
               if (var34.length == var19.size()) {
                  var11 = var34.length;
                  var1 = 0;

                  while(true) {
                     if (var1 >= var11) {
                        var36 = true;
                        break;
                     }

                     if (!var19.containsKey(var34[var1])) {
                        var36 = false;
                        break;
                     }

                     ++var1;
                  }

                  var32 = var34;
                  break label277;
               }
            }
         } else {
            var32 = null;
         }

         var36 = false;
      }

      if (var36) {
         var11 = var32.length;

         for(var1 = 0; var1 < var11; ++var1) {
            var39.add((FieldInfo)var19.get(var32[var1]));
         }
      } else {
         Iterator var33 = var19.values().iterator();

         while(var33.hasNext()) {
            var39.add((FieldInfo)var33.next());
         }

         if (var5) {
            Collections.sort(var39);
         }
      }

      return var39;
   }

   public static String decapitalize(String var0) {
      if (var0 == null || var0.length() == 0 || var0.length() > 1 && Character.isUpperCase(var0.charAt(1)) && Character.isUpperCase(var0.charAt(0))) {
         return var0;
      } else {
         char[] var1 = var0.toCharArray();
         var1[0] = Character.toLowerCase(var1[0]);
         return new String(var1);
      }
   }

   public static Object defaultValue(Class<?> var0) {
      if (var0 == Byte.TYPE) {
         return 0;
      } else if (var0 == Short.TYPE) {
         return Short.valueOf((short)0);
      } else if (var0 == Integer.TYPE) {
         return 0;
      } else if (var0 == Long.TYPE) {
         return 0L;
      } else if (var0 == Float.TYPE) {
         return 0.0F;
      } else if (var0 == Double.TYPE) {
         return 0.0;
      } else if (var0 == Boolean.TYPE) {
         return Boolean.FALSE;
      } else {
         return var0 == Character.TYPE ? '0' : null;
      }
   }

   public static long fnv_64_lower(String var0) {
      long var6 = -3750763034362895579L;

      long var4;
      for(int var1 = 0; var1 < var0.length(); var6 = var4) {
         char var3 = var0.charAt(var1);
         var4 = var6;
         if (var3 != '_') {
            if (var3 == '-') {
               var4 = var6;
            } else {
               char var2 = var3;
               if (var3 >= 'A') {
                  var2 = var3;
                  if (var3 <= 'Z') {
                     var2 = (char)(var3 + 32);
                  }
               }

               var4 = (var6 ^ (long)var2) * 1099511628211L;
            }
         }

         ++var1;
      }

      return var6;
   }

   public static boolean getArgument(Type[] var0, TypeVariable[] var1, Type[] var2) {
      if (var2 != null && var1.length != 0) {
         int var3 = 0;

         boolean var5;
         boolean var6;
         for(var6 = false; var3 < var0.length; var6 = var5) {
            Type var7 = var0[var3];
            if (var7 instanceof ParameterizedType) {
               ParameterizedType var8 = (ParameterizedType)var7;
               Type[] var9 = var8.getActualTypeArguments();
               var5 = var6;
               if (getArgument(var9, var1, var2)) {
                  var0[var3] = new ParameterizedTypeImpl(var9, var8.getOwnerType(), var8.getRawType());
                  var5 = true;
               }
            } else {
               var5 = var6;
               if (var7 instanceof TypeVariable) {
                  int var4 = 0;

                  while(true) {
                     var5 = var6;
                     if (var4 >= var1.length) {
                        break;
                     }

                     if (var7.equals(var1[var4])) {
                        var0[var3] = var2[var4];
                        var6 = true;
                     }

                     ++var4;
                  }
               }
            }

            ++var3;
         }

         return var6;
      } else {
         return false;
      }
   }

   public static Class<?> getClass(Type var0) {
      if (var0.getClass() == Class.class) {
         return (Class)var0;
      } else if (var0 instanceof ParameterizedType) {
         return getClass(((ParameterizedType)var0).getRawType());
      } else if (var0 instanceof TypeVariable) {
         return (Class)((TypeVariable)var0).getBounds()[0];
      } else {
         if (var0 instanceof WildcardType) {
            Type[] var1 = ((WildcardType)var0).getUpperBounds();
            if (var1.length == 1) {
               return getClass(var1[0]);
            }
         }

         return Object.class;
      }
   }

   public static Class<?> getClassFromMapping(String var0) {
      return (Class)mappings.get(var0);
   }

   public static Type getCollectionItemType(Type var0) {
      if (var0 instanceof ParameterizedType) {
         Type var1 = ((ParameterizedType)var0).getActualTypeArguments()[0];
         var0 = var1;
         if (var1 instanceof WildcardType) {
            Type[] var2 = ((WildcardType)var1).getUpperBounds();
            var0 = var1;
            if (var2.length == 1) {
               var0 = var2[0];
            }
         }
      } else {
         label22: {
            if (var0 instanceof Class) {
               Class var3 = (Class)var0;
               if (!var3.getName().startsWith("java.")) {
                  var0 = getCollectionItemType(var3.getGenericSuperclass());
                  break label22;
               }
            }

            var0 = null;
         }
      }

      Object var4 = var0;
      if (var0 == null) {
         var4 = Object.class;
      }

      return (Type)var4;
   }

   public static Field getField(Class<?> var0, String var1, Field[] var2) {
      return getField(var0, var1, var2, (Map)null);
   }

   public static Field getField(Class<?> var0, String var1, Field[] var2, Map<Class<?>, Field[]> var3) {
      Field var4 = getField0(var0, var1, var2, var3);
      Field var5 = var4;
      StringBuilder var6;
      if (var4 == null) {
         var6 = new StringBuilder();
         var6.append("_");
         var6.append(var1);
         var5 = getField0(var0, var6.toString(), var2, var3);
      }

      var4 = var5;
      if (var5 == null) {
         var6 = new StringBuilder();
         var6.append("m_");
         var6.append(var1);
         var4 = getField0(var0, var6.toString(), var2, var3);
      }

      var5 = var4;
      if (var4 == null) {
         var6 = new StringBuilder();
         var6.append("m");
         var6.append(var1.substring(0, 1).toUpperCase());
         var6.append(var1.substring(1));
         var5 = getField0(var0, var6.toString(), var2, var3);
      }

      return var5;
   }

   private static Field getField0(Class<?> var0, String var1, Field[] var2, Map<Class<?>, Field[]> var3) {
      int var5 = var2.length;

      for(int var4 = 0; var4 < var5; ++var4) {
         Field var7 = var2[var4];
         String var8 = var7.getName();
         if (var1.equals(var8)) {
            return var7;
         }

         if (var1.length() > 2) {
            char var6 = var1.charAt(0);
            if (var6 >= 'a' && var6 <= 'z') {
               var6 = var1.charAt(1);
               if (var6 >= 'A' && var6 <= 'Z' && var1.equalsIgnoreCase(var8)) {
                  return var7;
               }
            }
         }
      }

      Class var10 = var0.getSuperclass();
      Field[] var9 = null;
      if (var10 != null && var10 != Object.class) {
         if (var3 != null) {
            var9 = (Field[])var3.get(var10);
         }

         var2 = var9;
         if (var9 == null) {
            var9 = var10.getDeclaredFields();
            var2 = var9;
            if (var3 != null) {
               var3.put(var10, var9);
               var2 = var9;
            }
         }

         return getField(var10, var1, var2, var3);
      } else {
         return null;
      }
   }

   public static Type getGenericParamType(Type var0) {
      Type var1 = var0;
      if (var0 instanceof Class) {
         var1 = getGenericParamType(((Class)var0).getGenericSuperclass());
      }

      return var1;
   }

   public static String[] getKoltinConstructorParameters(Class var0) {
      if (kotlin_kclass_constructor == null && !kotlin_class_klass_error) {
         try {
            Class var2 = Class.forName("kotlin.reflect.jvm.internal.KClassImpl");
            kotlin_kclass_constructor = var2.getConstructor(Class.class);
            kotlin_kclass_getConstructors = var2.getMethod("getConstructors");
            kotlin_kfunction_getParameters = Class.forName("kotlin.reflect.KFunction").getMethod("getParameters");
            kotlin_kparameter_getName = Class.forName("kotlin.reflect.KParameter").getMethod("getName");
         } finally {
            ;
         }
      }

      if (kotlin_kclass_constructor == null) {
         return null;
      } else if (kotlin_error) {
         return null;
      } else {
         label658: {
            boolean var10001;
            Iterator var3;
            Object var61;
            try {
               var61 = kotlin_kclass_constructor.newInstance(var0);
               var3 = ((Iterable)kotlin_kclass_getConstructors.invoke(var61)).iterator();
            } catch (Throwable var60) {
               var10001 = false;
               break label658;
            }

            var61 = null;

            while(true) {
               List var4;
               Object var62;
               try {
                  if (!var3.hasNext()) {
                     break;
                  }

                  var62 = var3.next();
                  var4 = (List)kotlin_kfunction_getParameters.invoke(var62);
               } catch (Throwable var58) {
                  var10001 = false;
                  break label658;
               }

               label642: {
                  if (var61 != null) {
                     try {
                        if (var4.size() == 0) {
                           break label642;
                        }
                     } catch (Throwable var59) {
                        var10001 = false;
                        break label658;
                     }
                  }

                  var61 = var62;
               }

               try {
                  var3.hasNext();
               } catch (Throwable var57) {
                  var10001 = false;
                  break label658;
               }
            }

            List var64;
            String[] var63;
            try {
               var64 = (List)kotlin_kfunction_getParameters.invoke(var61);
               var63 = new String[var64.size()];
            } catch (Throwable var56) {
               var10001 = false;
               break label658;
            }

            int var1 = 0;

            while(true) {
               try {
                  if (var1 >= var64.size()) {
                     return var63;
                  }

                  var61 = var64.get(var1);
                  var63[var1] = (String)kotlin_kparameter_getName.invoke(var61);
               } catch (Throwable var55) {
                  var10001 = false;
                  break;
               }

               ++var1;
            }
         }

         kotlin_error = true;
         return null;
      }
   }

   public static JSONField getSupperMethodAnnotation(Class<?> var0, Method var1) {
      Class[] var8 = var0.getInterfaces();
      int var5 = var8.length;

      int var2;
      int var3;
      int var4;
      Method[] var7;
      Method var9;
      for(var2 = 0; var2 < var5; ++var2) {
         var7 = var8[var2].getMethods();
         int var6 = var7.length;

         for(var3 = 0; var3 < var6; ++var3) {
            var9 = var7[var3];
            if (var9.getName().equals(var1.getName())) {
               Class[] var11 = var9.getParameterTypes();
               Class[] var10 = var1.getParameterTypes();
               if (var11.length == var10.length) {
                  var4 = 0;

                  boolean var14;
                  while(true) {
                     if (var4 >= var11.length) {
                        var14 = true;
                        break;
                     }

                     if (!var11[var4].equals(var10[var4])) {
                        var14 = false;
                        break;
                     }

                     ++var4;
                  }

                  if (var14) {
                     JSONField var17 = (JSONField)var9.getAnnotation(JSONField.class);
                     if (var17 != null) {
                        return var17;
                     }
                  }
               }
            }
         }
      }

      Class var15 = var0.getSuperclass();
      if (var15 == null) {
         return null;
      } else {
         if (Modifier.isAbstract(var15.getModifiers())) {
            Class[] var12 = var1.getParameterTypes();
            var7 = var15.getMethods();
            var4 = var7.length;

            for(var2 = 0; var2 < var4; ++var2) {
               var9 = var7[var2];
               var8 = var9.getParameterTypes();
               if (var8.length == var12.length && var9.getName().equals(var1.getName())) {
                  var3 = 0;

                  boolean var13;
                  while(true) {
                     if (var3 >= var12.length) {
                        var13 = true;
                        break;
                     }

                     if (!var8[var3].equals(var12[var3])) {
                        var13 = false;
                        break;
                     }

                     ++var3;
                  }

                  if (var13) {
                     JSONField var16 = (JSONField)var9.getAnnotation(JSONField.class);
                     if (var16 != null) {
                        return var16;
                     }
                  }
               }
            }
         }

         return null;
      }
   }

   public static boolean isGenericParamType(Type var0) {
      boolean var2 = var0 instanceof ParameterizedType;
      boolean var1 = true;
      if (var2) {
         return true;
      } else if (!(var0 instanceof Class)) {
         return false;
      } else {
         var0 = ((Class)var0).getGenericSuperclass();
         if (var0 == Object.class || !isGenericParamType(var0)) {
            var1 = false;
         }

         return var1;
      }
   }

   private static boolean isJSONTypeIgnore(Class<?> var0, JSONType var1, String var2) {
      boolean var6 = false;
      if (var1 != null && var1.ignores() != null) {
         String[] var7 = var1.ignores();
         int var4 = var7.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            if (var2.equalsIgnoreCase(var7[var3])) {
               return true;
            }
         }
      }

      var0 = var0.getSuperclass();
      boolean var5 = var6;
      if (var0 != Object.class) {
         var5 = var6;
         if (var0 != null) {
            var5 = var6;
            if (isJSONTypeIgnore(var0, (JSONType)var0.getAnnotation(JSONType.class), var2)) {
               var5 = true;
            }
         }
      }

      return var5;
   }

   public static boolean isKotlin(Class var0) {
      if (kotlin_metadata == null && !kotlin_metadata_error) {
         try {
            kotlin_metadata = Class.forName("kotlin.Metadata");
         } finally {
            ;
         }
      }

      return kotlin_metadata == null ? false : var0.isAnnotationPresent(kotlin_metadata);
   }

   private static boolean isKotlinIgnore(Class var0, String var1) {
      Map var3 = kotlinIgnores;
      boolean var2 = true;
      if (var3 == null && !kotlinIgnores_error) {
         try {
            HashMap var7 = new HashMap();
            var7.put(Class.forName("kotlin.ranges.CharRange"), new String[]{"getEndInclusive", "isEmpty"});
            var7.put(Class.forName("kotlin.ranges.IntRange"), new String[]{"getEndInclusive", "isEmpty"});
            var7.put(Class.forName("kotlin.ranges.LongRange"), new String[]{"getEndInclusive", "isEmpty"});
            var7.put(Class.forName("kotlin.ranges.ClosedFloatRange"), new String[]{"getEndInclusive", "isEmpty"});
            var7.put(Class.forName("kotlin.ranges.ClosedDoubleRange"), new String[]{"getEndInclusive", "isEmpty"});
            kotlinIgnores = var7;
         } finally {
            ;
         }
      }

      if (kotlinIgnores == null) {
         return false;
      } else {
         String[] var6 = (String[])kotlinIgnores.get(var0);
         if (var6 == null) {
            return false;
         } else {
            if (Arrays.binarySearch(var6, var1) < 0) {
               var2 = false;
            }

            return var2;
         }
      }
   }

   public static Class<?> loadClass(String var0, ClassLoader var1) {
      return loadClass(var0, var1, false);
   }

   public static Class<?> loadClass(String var0, ClassLoader var1, boolean var2) {
      if (var0 != null && var0.length() != 0) {
         if (var0.length() < 256) {
            ConcurrentMap var5 = mappings;
            Class var4 = (Class)var5.get(var0);
            if (var4 != null) {
               return var4;
            } else if (var0.charAt(0) == '[') {
               Class var13 = loadClass(var0.substring(1), var1, false);
               return var13 == null ? null : Array.newInstance(var13, 0).getClass();
            } else if (var0.startsWith("L") && var0.endsWith(";")) {
               return loadClass(var0.substring(1, var0.length() - 1), var1, false);
            } else {
               Class var3 = var4;
               boolean var10001;
               if (var1 != null) {
                  label123: {
                     var3 = var4;

                     try {
                        var4 = var1.loadClass(var0);
                     } catch (Exception var12) {
                        var10001 = false;
                        break label123;
                     }

                     if (var2) {
                        var3 = var4;

                        try {
                           var5.put(var0, var4);
                        } catch (Exception var11) {
                           var10001 = false;
                           break label123;
                        }
                     }

                     return var4;
                  }
               }

               label115: {
                  label86: {
                     label116: {
                        ClassLoader var16;
                        try {
                           var16 = Thread.currentThread().getContextClassLoader();
                        } catch (Exception var10) {
                           var10001 = false;
                           break label116;
                        }

                        var4 = var3;
                        if (var16 == null) {
                           break label115;
                        }

                        var4 = var3;
                        if (var16 == var1) {
                           break label115;
                        }

                        try {
                           var4 = var16.loadClass(var0);
                           break label86;
                        } catch (Exception var9) {
                           var10001 = false;
                        }
                     }

                     var4 = var3;
                     break label115;
                  }

                  if (var2) {
                     try {
                        mappings.put(var0, var4);
                     } catch (Exception var8) {
                        break label115;
                     }
                  }

                  return var4;
               }

               Class var15;
               label117: {
                  try {
                     var15 = Class.forName(var0);
                  } catch (Exception var7) {
                     var10001 = false;
                     break label117;
                  }

                  var4 = var15;

                  try {
                     mappings.put(var0, var15);
                     return var15;
                  } catch (Exception var6) {
                     var10001 = false;
                  }
               }

               var15 = var4;
               return var15;
            }
         } else {
            StringBuilder var14 = new StringBuilder();
            var14.append("className too long. ");
            var14.append(var0);
            throw new JSONException(var14.toString());
         }
      } else {
         return null;
      }
   }

   public static boolean setAccessible(Class<?> var0, Member var1, int var2) {
      if (var1 != null && setAccessibleEnable) {
         var0 = var0.getSuperclass();
         if ((var0 == null || var0 == Object.class) && (var1.getModifiers() & 1) != 0 && (var2 & 1) != 0) {
            return false;
         }

         AccessibleObject var4 = (AccessibleObject)var1;

         try {
            var4.setAccessible(true);
            return true;
         } catch (AccessControlException var3) {
            setAccessibleEnable = false;
         }
      }

      return false;
   }
}
