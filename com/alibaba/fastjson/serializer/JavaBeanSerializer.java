package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class JavaBeanSerializer implements ObjectSerializer {
   private static final char[] false_chars = new char[]{'f', 'a', 'l', 's', 'e'};
   private static final char[] true_chars = new char[]{'t', 'r', 'u', 'e'};
   protected int features;
   private final FieldSerializer[] getters;
   private final FieldSerializer[] sortedGetters;
   protected final String typeKey;
   protected final String typeName;

   public JavaBeanSerializer(Class<?> var1) {
      PropertyNamingStrategy var2 = (PropertyNamingStrategy)null;
      this(var1, (PropertyNamingStrategy)null);
   }

   public JavaBeanSerializer(Class<?> var1, int var2, Map<String, String> var3, boolean var4, boolean var5, boolean var6, boolean var7, PropertyNamingStrategy var8) {
      this.features = 0;
      Object var15 = null;
      JSONType var14;
      if (var5) {
         var14 = (JSONType)var1.getAnnotation(JSONType.class);
      } else {
         var14 = null;
      }

      String var11;
      String var12;
      if (var14 != null) {
         this.features = SerializerFeature.of(var14.serialzeFeatures());
         String var16 = var14.typeName();
         if (var16.length() == 0) {
            var12 = null;
            var11 = null;
         } else {
            Class var13 = var1.getSuperclass();
            var11 = null;

            while(true) {
               var12 = var11;
               if (var13 == null) {
                  break;
               }

               var12 = var11;
               if (var13 == Object.class) {
                  break;
               }

               JSONType var22 = (JSONType)var13.getAnnotation(JSONType.class);
               if (var22 == null) {
                  var12 = var11;
                  break;
               }

               var11 = var22.typeKey();
               if (var11.length() != 0) {
                  var12 = var11;
                  break;
               }

               var13 = var13.getSuperclass();
            }

            Class[] var21 = var1.getInterfaces();
            int var10 = var21.length;
            int var9 = 0;

            String var23;
            while(true) {
               var23 = var12;
               if (var9 >= var10) {
                  break;
               }

               JSONType var25 = (JSONType)var21[var9].getAnnotation(JSONType.class);
               if (var25 != null) {
                  var23 = var25.typeKey();
                  var12 = var23;
                  if (var23.length() != 0) {
                     break;
                  }
               }

               ++var9;
            }

            var12 = var16;
            var11 = var23;
            if (var23 != null) {
               var12 = var16;
               var11 = var23;
               if (var23.length() == 0) {
                  var11 = null;
                  var12 = var16;
               }
            }
         }

         if (var8 == null) {
            PropertyNamingStrategy var27 = var14.naming();
            if (var27 != PropertyNamingStrategy.CamelCase) {
               var8 = var27;
            }
         }
      } else {
         var12 = null;
         var11 = null;
      }

      this.typeName = var12;
      this.typeKey = var11;
      List var28 = TypeUtils.computeGetters(var1, var2, var4, var14, var3, false, var6, var7, var8);
      ArrayList var24 = new ArrayList();
      Iterator var29 = var28.iterator();

      while(var29.hasNext()) {
         var24.add(new FieldSerializer((FieldInfo)var29.next()));
      }

      FieldSerializer[] var30 = (FieldSerializer[])var24.toArray(new FieldSerializer[var24.size()]);
      this.getters = var30;
      String[] var26 = (String[])var15;
      if (var14 != null) {
         var26 = var14.orders();
      }

      if (var26 != null && var26.length != 0) {
         List var19 = TypeUtils.computeGetters(var1, var2, var4, var14, var3, true, var6, var7, var8);
         ArrayList var18 = new ArrayList();
         Iterator var20 = var19.iterator();

         while(var20.hasNext()) {
            var18.add(new FieldSerializer((FieldInfo)var20.next()));
         }

         this.sortedGetters = (FieldSerializer[])var18.toArray(new FieldSerializer[var18.size()]);
      } else {
         FieldSerializer[] var17 = new FieldSerializer[var30.length];
         System.arraycopy(var30, 0, var17, 0, var30.length);
         Arrays.sort(var17);
         if (Arrays.equals(var17, var30)) {
            this.sortedGetters = var30;
         } else {
            this.sortedGetters = var17;
         }
      }

   }

   public JavaBeanSerializer(Class<?> var1, PropertyNamingStrategy var2) {
      int var3 = var1.getModifiers();
      Map var4 = (Map)null;
      this(var1, var3, (Map)null, false, true, true, true, var2);
   }

   public JavaBeanSerializer(Class<?> var1, String... var2) {
      this(var1, var1.getModifiers(), map(var2), false, true, true, true, (PropertyNamingStrategy)null);
   }

   private static Map<String, String> map(String... var0) {
      HashMap var4 = new HashMap();
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         String var3 = var0[var1];
         var4.put(var3, var3);
      }

      return var4;
   }

   public Map<String, Object> getFieldValuesMap(Object var1) throws Exception {
      LinkedHashMap var4 = new LinkedHashMap(this.sortedGetters.length);
      FieldSerializer[] var6 = this.sortedGetters;
      int var3 = var6.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         FieldSerializer var5 = var6[var2];
         var4.put(var5.fieldInfo.name, var5.getPropertyValue(var1));
      }

      return var4;
   }

   public void write(JSONSerializer param1, Object param2, Object param3, Type param4) throws IOException {
      // $FF: Couldn't be decompiled
   }
}
