package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.util.FieldInfo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

public abstract class FieldDeserializer {
   public final Class<?> clazz;
   protected long[] enumNameHashCodes;
   protected Enum[] enums;
   public final FieldInfo fieldInfo;

   public FieldDeserializer(Class<?> var1, FieldInfo var2, int var3) {
      this.clazz = var1;
      this.fieldInfo = var2;
      if (var2 != null) {
         var1 = var2.fieldClass;
         if (var1.isEnum()) {
            Enum[] var9 = (Enum[])var1.getEnumConstants();
            int var5 = var9.length;
            long[] var10 = new long[var5];
            this.enumNameHashCodes = new long[var9.length];

            int var4;
            for(var3 = 0; var3 < var9.length; ++var3) {
               String var8 = var9[var3].name();
               long var6 = -3750763034362895579L;

               for(var4 = 0; var4 < var8.length(); ++var4) {
                  var6 = (var6 ^ (long)var8.charAt(var4)) * 1099511628211L;
               }

               var10[var3] = var6;
               this.enumNameHashCodes[var3] = var6;
            }

            Arrays.sort(this.enumNameHashCodes);
            this.enums = new Enum[var9.length];

            for(var3 = 0; var3 < this.enumNameHashCodes.length; ++var3) {
               for(var4 = 0; var4 < var5; ++var4) {
                  if (this.enumNameHashCodes[var3] == var10[var4]) {
                     this.enums[var3] = var9[var4];
                     break;
                  }
               }
            }
         }

      }
   }

   public Enum getEnumByHashCode(long var1) {
      if (this.enums == null) {
         return null;
      } else {
         int var3 = Arrays.binarySearch(this.enumNameHashCodes, var1);
         return var3 < 0 ? null : this.enums[var3];
      }
   }

   public abstract void parseField(DefaultJSONParser var1, Object var2, Type var3, Map<String, Object> var4);

   public void setValue(Object var1, double var2) throws IllegalAccessException {
      this.fieldInfo.field.setDouble(var1, var2);
   }

   public void setValue(Object var1, float var2) throws IllegalAccessException {
      this.fieldInfo.field.setFloat(var1, var2);
   }

   public void setValue(Object var1, int var2) throws IllegalAccessException {
      this.fieldInfo.field.setInt(var1, var2);
   }

   public void setValue(Object var1, long var2) throws IllegalAccessException {
      this.fieldInfo.field.setLong(var1, var2);
   }

   public void setValue(Object var1, Object var2) {
      if (var2 != null || !this.fieldInfo.fieldClass.isPrimitive()) {
         Field var3 = this.fieldInfo.field;
         Method var4 = this.fieldInfo.method;

         Exception var10000;
         label115: {
            Collection var16;
            boolean var10001;
            label107: {
               label116: {
                  Map var15;
                  label117: {
                     try {
                        if (!this.fieldInfo.fieldAccess) {
                           break label117;
                        }

                        if (!this.fieldInfo.getOnly) {
                           break label116;
                        }

                        if (!Map.class.isAssignableFrom(this.fieldInfo.fieldClass)) {
                           break label107;
                        }

                        var15 = (Map)var3.get(var1);
                     } catch (Exception var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label115;
                     }

                     if (var15 == null) {
                        return;
                     }

                     try {
                        var15.putAll((Map)var2);
                        return;
                     } catch (Exception var5) {
                        var10000 = var5;
                        var10001 = false;
                        break label115;
                     }
                  }

                  label92: {
                     label119: {
                        try {
                           if (!this.fieldInfo.getOnly) {
                              break label119;
                           }

                           if (!Map.class.isAssignableFrom(this.fieldInfo.fieldClass)) {
                              break label92;
                           }

                           var15 = (Map)var4.invoke(var1);
                        } catch (Exception var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label115;
                        }

                        if (var15 == null) {
                           return;
                        }

                        try {
                           var15.putAll((Map)var2);
                           return;
                        } catch (Exception var9) {
                           var10000 = var9;
                           var10001 = false;
                           break label115;
                        }
                     }

                     try {
                        var4.invoke(var1, var2);
                        return;
                     } catch (Exception var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label115;
                     }
                  }

                  try {
                     var16 = (Collection)var4.invoke(var1);
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label115;
                  }

                  if (var16 == null) {
                     return;
                  }

                  try {
                     var16.addAll((Collection)var2);
                     return;
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label115;
                  }
               }

               try {
                  var3.set(var1, var2);
                  return;
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label115;
               }
            }

            try {
               var16 = (Collection)var3.get(var1);
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label115;
            }

            if (var16 == null) {
               return;
            }

            try {
               var16.addAll((Collection)var2);
               return;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
            }
         }

         Exception var17 = var10000;
         StringBuilder var18 = new StringBuilder();
         var18.append("set property error, ");
         var18.append(this.fieldInfo.name);
         throw new JSONException(var18.toString(), var17);
      }
   }
}
