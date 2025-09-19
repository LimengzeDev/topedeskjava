package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.serializer.ArrayCodec;
import com.alibaba.fastjson.serializer.BigDecimalCodec;
import com.alibaba.fastjson.serializer.BooleanCodec;
import com.alibaba.fastjson.serializer.CollectionCodec;
import com.alibaba.fastjson.serializer.DateCodec;
import com.alibaba.fastjson.serializer.IntegerCodec;
import com.alibaba.fastjson.serializer.MiscCodec;
import com.alibaba.fastjson.serializer.NumberCodec;
import com.alibaba.fastjson.serializer.StringCodec;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.IdentityHashMap;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.Closeable;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;

public class ParserConfig {
   private static long[] denyList = new long[]{-7600952144447537354L, -4082057040235125754L, -2364987994247679115L, -676156662527871184L, -254670111376247151L, 1502845958873959152L, 4147696707147271408L, 5347909877633654828L, 5751393439502795295L, 7702607466162283393L};
   public static ParserConfig global = new ParserConfig();
   public boolean autoTypeSupport;
   public ClassLoader defaultClassLoader;
   private final IdentityHashMap<ObjectDeserializer> deserializers;
   public PropertyNamingStrategy propertyNamingStrategy;
   public final SymbolTable symbolTable;

   public ParserConfig() {
      IdentityHashMap var1 = new IdentityHashMap(1024);
      this.deserializers = var1;
      this.symbolTable = new SymbolTable(16384);
      var1.put(SimpleDateFormat.class, MiscCodec.instance);
      var1.put(Date.class, DateCodec.instance);
      var1.put(Calendar.class, DateCodec.instance);
      var1.put(Map.class, MapDeserializer.instance);
      var1.put(HashMap.class, MapDeserializer.instance);
      var1.put(LinkedHashMap.class, MapDeserializer.instance);
      var1.put(TreeMap.class, MapDeserializer.instance);
      var1.put(ConcurrentMap.class, MapDeserializer.instance);
      var1.put(ConcurrentHashMap.class, MapDeserializer.instance);
      var1.put(Collection.class, CollectionCodec.instance);
      var1.put(List.class, CollectionCodec.instance);
      var1.put(ArrayList.class, CollectionCodec.instance);
      var1.put(Object.class, JavaObjectDeserializer.instance);
      var1.put(String.class, StringCodec.instance);
      var1.put(Character.TYPE, MiscCodec.instance);
      var1.put(Character.class, MiscCodec.instance);
      var1.put(Byte.TYPE, NumberCodec.instance);
      var1.put(Byte.class, NumberCodec.instance);
      var1.put(Short.TYPE, NumberCodec.instance);
      var1.put(Short.class, NumberCodec.instance);
      var1.put(Integer.TYPE, IntegerCodec.instance);
      var1.put(Integer.class, IntegerCodec.instance);
      var1.put(Long.TYPE, IntegerCodec.instance);
      var1.put(Long.class, IntegerCodec.instance);
      var1.put(BigInteger.class, BigDecimalCodec.instance);
      var1.put(BigDecimal.class, BigDecimalCodec.instance);
      var1.put(Float.TYPE, NumberCodec.instance);
      var1.put(Float.class, NumberCodec.instance);
      var1.put(Double.TYPE, NumberCodec.instance);
      var1.put(Double.class, NumberCodec.instance);
      var1.put(Boolean.TYPE, BooleanCodec.instance);
      var1.put(Boolean.class, BooleanCodec.instance);
      var1.put(Class.class, MiscCodec.instance);
      var1.put(char[].class, ArrayCodec.instance);
      var1.put(Object[].class, ArrayCodec.instance);
      var1.put(UUID.class, MiscCodec.instance);
      var1.put(TimeZone.class, MiscCodec.instance);
      var1.put(Locale.class, MiscCodec.instance);
      var1.put(Currency.class, MiscCodec.instance);
      var1.put(URI.class, MiscCodec.instance);
      var1.put(URL.class, MiscCodec.instance);
      var1.put(Pattern.class, MiscCodec.instance);
      var1.put(Charset.class, MiscCodec.instance);
      var1.put(Number.class, NumberCodec.instance);
      var1.put(StackTraceElement.class, MiscCodec.instance);
      var1.put(Serializable.class, JavaObjectDeserializer.instance);
      var1.put(Cloneable.class, JavaObjectDeserializer.instance);
      var1.put(Comparable.class, JavaObjectDeserializer.instance);
      var1.put(Closeable.class, JavaObjectDeserializer.instance);
   }

   public static ParserConfig getGlobalInstance() {
      return global;
   }

   public static boolean isPrimitive(Class<?> var0) {
      boolean var1;
      if (!var0.isPrimitive() && var0 != Boolean.class && var0 != Character.class && var0 != Byte.class && var0 != Short.class && var0 != Integer.class && var0 != Long.class && var0 != Float.class && var0 != Double.class && var0 != BigInteger.class && var0 != BigDecimal.class && var0 != String.class && var0 != Date.class && var0 != java.sql.Date.class && var0 != Time.class && var0 != Timestamp.class) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public Class<?> checkAutoType(String var1, Class<?> var2, int var3) {
      if (var1 == null) {
         return null;
      } else {
         StringBuilder var9;
         if (var1.length() < 128) {
            int var5 = var1.length();
            int var4 = 3;
            if (var5 >= 3) {
               long var6 = ((long)var1.charAt(0) ^ -3750763034362895579L) * 1099511628211L;
               if (var6 != -5808493101479473382L) {
                  if ((var6 ^ (long)var1.charAt(var1.length() - 1)) * 1099511628211L != 655701488918567152L) {
                     for(var6 = ((((long)var1.charAt(0) ^ -3750763034362895579L) * 1099511628211L ^ (long)var1.charAt(1)) * 1099511628211L ^ (long)var1.charAt(2)) * 1099511628211L; var4 < var1.length(); ++var4) {
                        var6 = (var6 ^ (long)var1.charAt(var4)) * 1099511628211L;
                        if (Arrays.binarySearch(denyList, var6) >= 0 && TypeUtils.getClassFromMapping(var1) == null) {
                           var9 = new StringBuilder();
                           var9.append("autoType is not support. ");
                           var9.append(var1);
                           throw new JSONException(var9.toString());
                        }
                     }

                     Class var8 = TypeUtils.getClassFromMapping(var1);
                     if (var8 != null) {
                        return var8;
                     }

                     var8 = this.deserializers.findClass(var1);
                     if (var8 != null) {
                        return var8;
                     }

                     var8 = TypeUtils.loadClass(var1, this.defaultClassLoader, false);
                     if (var8 != null && var2 != null && var8 != HashMap.class) {
                        if (var2.isAssignableFrom(var8)) {
                           TypeUtils.addMapping(var1, var8);
                           return var8;
                        }

                        StringBuilder var10 = new StringBuilder();
                        var10.append("type not match. ");
                        var10.append(var1);
                        var10.append(" -> ");
                        var10.append(var2.getName());
                        throw new JSONException(var10.toString());
                     }

                     if (var8.isAnnotationPresent(JSONType.class)) {
                        TypeUtils.addMapping(var1, var8);
                        return var8;
                     }

                     var4 = Feature.SupportAutoType.mask;
                     if ((var3 & var4) == 0 && (var4 & JSON.DEFAULT_PARSER_FEATURE) == 0 && !this.autoTypeSupport) {
                        var9 = new StringBuilder();
                        var9.append("autoType is not support : ");
                        var9.append(var1);
                        throw new JSONException(var9.toString());
                     }

                     TypeUtils.addMapping(var1, var8);
                     return var8;
                  }

                  var9 = new StringBuilder();
                  var9.append("autoType is not support. ");
                  var9.append(var1);
                  throw new JSONException(var9.toString());
               }

               var9 = new StringBuilder();
               var9.append("autoType is not support. ");
               var9.append(var1);
               throw new JSONException(var9.toString());
            }
         }

         var9 = new StringBuilder();
         var9.append("autoType is not support. ");
         var9.append(var1);
         throw new JSONException(var9.toString());
      }
   }

   public boolean containsKey(Class var1) {
      boolean var2;
      if (this.deserializers.get(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public FieldDeserializer createFieldDeserializer(ParserConfig var1, Class<?> var2, FieldInfo var3) {
      Class var4 = var3.fieldClass;
      return (FieldDeserializer)(var4 == List.class || var4 == ArrayList.class || var4.isArray() && !var4.getComponentType().isPrimitive() ? new ListTypeFieldDeserializer(var1, var2, var3) : new DefaultFieldDeserializer(var1, var2, var3));
   }

   public ObjectDeserializer getDeserializer(Class<?> var1, Type var2) {
      ObjectDeserializer var3 = (ObjectDeserializer)this.deserializers.get(var2);
      if (var3 != null) {
         return var3;
      } else {
         Object var7 = var2;
         if (var2 == null) {
            var7 = var1;
         }

         ObjectDeserializer var6 = (ObjectDeserializer)this.deserializers.get((Type)var7);
         if (var6 != null) {
            return var6;
         } else {
            if (!isPrimitive(var1)) {
               JSONType var4 = (JSONType)var1.getAnnotation(JSONType.class);
               if (var4 != null) {
                  Class var8 = var4.mappingTo();
                  if (var8 != Void.class) {
                     return this.getDeserializer(var8, var8);
                  }
               }
            }

            if (var7 instanceof WildcardType || var7 instanceof TypeVariable || var7 instanceof ParameterizedType) {
               var6 = (ObjectDeserializer)this.deserializers.get(var1);
            }

            if (var6 != null) {
               return var6;
            } else {
               var6 = (ObjectDeserializer)this.deserializers.get((Type)var7);
               if (var6 != null) {
                  return var6;
               } else {
                  Object var5;
                  if (var1.isEnum()) {
                     var5 = new EnumDeserializer(var1);
                  } else if (var1.isArray()) {
                     var5 = ArrayCodec.instance;
                  } else if (var1 != Set.class && var1 != HashSet.class && var1 != Collection.class && var1 != List.class && var1 != ArrayList.class) {
                     if (Collection.class.isAssignableFrom(var1)) {
                        var5 = CollectionCodec.instance;
                     } else if (Map.class.isAssignableFrom(var1)) {
                        var5 = MapDeserializer.instance;
                     } else if (Throwable.class.isAssignableFrom(var1)) {
                        var5 = new ThrowableDeserializer(this, var1);
                     } else if (var1.getName().equals("android.net.Uri")) {
                        var5 = MiscCodec.instance;
                     } else {
                        var5 = new JavaBeanDeserializer(this, var1, (Type)var7);
                     }
                  } else {
                     var5 = CollectionCodec.instance;
                  }

                  this.putDeserializer((Type)var7, (ObjectDeserializer)var5);
                  return (ObjectDeserializer)var5;
               }
            }
         }
      }
   }

   public ObjectDeserializer getDeserializer(Type var1) {
      ObjectDeserializer var2 = (ObjectDeserializer)this.deserializers.get(var1);
      if (var2 != null) {
         return var2;
      } else if (var1 instanceof Class) {
         return this.getDeserializer((Class)var1, var1);
      } else if (var1 instanceof ParameterizedType) {
         Type var4 = ((ParameterizedType)var1).getRawType();
         return var4 instanceof Class ? this.getDeserializer((Class)var4, var1) : this.getDeserializer(var4);
      } else {
         if (var1 instanceof WildcardType) {
            Type[] var3 = ((WildcardType)var1).getUpperBounds();
            if (var3.length == 1) {
               return this.getDeserializer(var3[0]);
            }
         }

         return JavaObjectDeserializer.instance;
      }
   }

   public void putDeserializer(Type var1, ObjectDeserializer var2) {
      this.deserializers.put(var1, var2);
   }

   public ObjectDeserializer registerIfNotExists(Class<?> var1) {
      return this.registerIfNotExists(var1, var1.getModifiers(), false, true, true, true);
   }

   public ObjectDeserializer registerIfNotExists(Class<?> var1, int var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      ObjectDeserializer var7 = (ObjectDeserializer)this.deserializers.get(var1);
      if (var7 != null) {
         return var7;
      } else {
         JavaBeanDeserializer var8 = new JavaBeanDeserializer(this, var1, var1, JavaBeanInfo.build(var1, var2, var1, var3, var4, var5, var6, this.propertyNamingStrategy));
         this.putDeserializer(var1, var8);
         return var8;
      }
   }
}
