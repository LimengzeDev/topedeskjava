package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

class JavaBeanInfo {
   final Constructor<?> creatorConstructor;
   public final String[] creatorConstructorParameters;
   final Constructor<?> defaultConstructor;
   final int defaultConstructorParameterSize;
   final Method factoryMethod;
   final FieldInfo[] fields;
   final JSONType jsonType;
   boolean ordered;
   public final int parserFeatures;
   final FieldInfo[] sortedFields;
   final boolean supportBeanToArray;
   public final String typeKey;
   public final String typeName;

   JavaBeanInfo(Class<?> var1, Constructor<?> var2, Constructor<?> var3, Method var4, FieldInfo[] var5, FieldInfo[] var6, JSONType var7, String[] var8) {
      byte var12 = 0;
      this.ordered = false;
      this.defaultConstructor = var2;
      this.creatorConstructor = var3;
      this.factoryMethod = var4;
      this.fields = var5;
      this.jsonType = var7;
      var3 = null;
      if (var8 != null && var8.length == var5.length) {
         this.creatorConstructorParameters = null;
      } else {
         this.creatorConstructorParameters = var8;
      }

      int var9;
      int var10;
      int var11;
      Feature[] var17;
      if (var7 != null) {
         String var19 = var7.typeName();
         String var16;
         if (var19.length() > 0) {
            var16 = var19;
         } else {
            var16 = var1.getName();
         }

         this.typeName = var16;
         var19 = var7.typeKey();
         var16 = var3;
         if (var19.length() > 0) {
            var16 = var19;
         }

         this.typeKey = var16;
         var17 = var7.parseFeatures();
         int var13 = var17.length;
         var10 = 0;
         var9 = 0;

         while(true) {
            var11 = var9;
            if (var10 >= var13) {
               break;
            }

            var9 |= var17[var10].mask;
            ++var10;
         }
      } else {
         this.typeName = var1.getName();
         this.typeKey = null;
         var11 = 0;
      }

      this.parserFeatures = var11;
      boolean var15;
      if (var7 != null) {
         var17 = var7.parseFeatures();
         var10 = var17.length;
         var9 = 0;
         boolean var14 = false;

         while(true) {
            var15 = var14;
            if (var9 >= var10) {
               break;
            }

            if (var17[var9] == Feature.SupportArrayToBean) {
               var14 = true;
            }

            ++var9;
         }
      } else {
         var15 = false;
      }

      this.supportBeanToArray = var15;
      FieldInfo[] var18 = this.computeSortedFields(var5, var6);
      if (Arrays.equals(var5, var18)) {
         var18 = var5;
      }

      this.sortedFields = var18;
      if (var2 != null) {
         var9 = var2.getParameterTypes().length;
      } else {
         var9 = var12;
         if (var4 != null) {
            var9 = var4.getParameterTypes().length;
         }
      }

      this.defaultConstructorParameterSize = var9;
   }

   static boolean addField(List<FieldInfo> var0, FieldInfo var1, boolean var2) {
      if (!var2) {
         int var4 = var0.size();

         for(int var3 = 0; var3 < var4; ++var3) {
            FieldInfo var5 = (FieldInfo)var0.get(var3);
            if (var5.name.equals(var1.name) && (!var5.getOnly || var1.getOnly)) {
               return false;
            }
         }
      }

      var0.add(var1);
      return true;
   }

   public static JavaBeanInfo build(Class<?> var0, int var1, Type var2, boolean var3, boolean var4, boolean var5, boolean var6, PropertyNamingStrategy var7) {
      ArrayList var29 = new ArrayList();
      HashMap var18 = new HashMap();
      Constructor[] var26 = var0.getDeclaredConstructors();
      boolean var15 = TypeUtils.isKotlin(var0);
      int var11 = var1 & 1024;
      int var9;
      int var10;
      Constructor var16;
      if (var11 == 0 && (var26.length == 1 || !var15)) {
         label656: {
            try {
               var16 = var0.getDeclaredConstructor();
            } catch (Exception var34) {
               var16 = null;
            }

            Constructor var17 = var16;
            if (var16 == null) {
               var17 = var16;
               if (var0.isMemberClass()) {
                  var17 = var16;
                  if ((var1 & 8) == 0) {
                     var10 = var26.length;
                     var9 = 0;

                     while(true) {
                        var17 = var16;
                        if (var9 >= var10) {
                           break;
                        }

                        var17 = var26[var9];
                        Class[] var19 = var17.getParameterTypes();
                        if (var19.length == 1 && var19[0].equals(var0.getDeclaringClass())) {
                           var16 = var17;
                           break label656;
                        }

                        ++var9;
                     }
                  }
               }
            }

            var16 = var17;
         }
      } else {
         var16 = null;
      }

      Object var22 = null;
      String[] var25 = null;
      int var12;
      ArrayList var23;
      Object var50;
      Method var51;
      Method var52;
      if (var3) {
         var50 = null;
         var52 = null;
      } else {
         var23 = new ArrayList();
         Class var53 = var0;
         var51 = null;

         while(true) {
            var10 = 0;
            Method[] var20;
            if (var53 == null || var53 == Object.class) {
               var20 = new Method[var23.size()];
               var23.toArray(var20);
               var52 = var51;
               var50 = var20;
               break;
            }

            var20 = var53.getDeclaredMethods();

            for(var9 = var20.length; var10 < var9; ++var10) {
               Method var21 = var20[var10];
               var12 = var21.getModifiers();
               if ((var12 & 8) != 0) {
                  if (var21.isAnnotationPresent(JSONCreator.class)) {
                     if (var51 != null) {
                        throw new JSONException("multi-json creator");
                     }

                     var51 = var21;
                  }
               } else if ((var12 & 2) == 0 && (var12 & 256) == 0 && (var12 & 4) == 0) {
                  var23.add(var21);
               }
            }

            var53 = var53.getSuperclass();
         }
      }

      Field[] var59 = var0.getDeclaredFields();
      boolean var43;
      if (!var0.isInterface() && var11 == 0) {
         var43 = false;
      } else {
         var43 = true;
      }

      Object var48;
      FieldInfo[] var54;
      Field[] var55;
      Object var56;
      String[] var64;
      JSONField var69;
      HashMap var85;
      JSONField var86;
      String var105;
      if (var16 != null && !var43) {
         var85 = var18;
         var23 = null;
         var48 = var16;
         var55 = var59;
         var64 = (String[])var22;
         var22 = var23;
      } else {
         var11 = var26.length;
         var10 = 0;

         while(true) {
            if (var10 >= var11) {
               var56 = null;
               break;
            }

            var56 = var26[var10];
            if ((JSONCreator)((Constructor)var56).getAnnotation(JSONCreator.class) != null) {
               break;
            }

            ++var10;
         }

         String var24 = "illegal json creator";
         FieldInfo[] var81;
         if (var56 != null) {
            TypeUtils.setAccessible(var0, (Member)var56, var1);
            Class[] var72 = ((Constructor)var56).getParameterTypes();
            if (var6) {
               var22 = ((Constructor)var56).getGenericParameterTypes();
            } else {
               var22 = var72;
            }

            Annotation[][] var90 = ((Constructor)var56).getParameterAnnotations();

            for(var9 = 0; var9 < var72.length; ++var9) {
               Annotation[] var84 = var90[var9];
               var11 = var84.length;
               var10 = 0;

               while(true) {
                  if (var10 >= var11) {
                     var86 = null;
                     break;
                  }

                  Annotation var95 = var84[var10];
                  if (var95 instanceof JSONField) {
                     var86 = (JSONField)var95;
                     break;
                  }

                  ++var10;
               }

               if (var86 == null) {
                  throw new JSONException(var24);
               }

               Class var99 = var72[var9];
               Object var106 = ((Object[])var22)[var9];
               Field var107 = TypeUtils.getField(var0, var86.name(), var59, var18);
               if (var107 != null) {
                  TypeUtils.setAccessible(var0, var107, var1);
               }

               var10 = var86.ordinal();
               var11 = SerializerFeature.of(var86.serialzeFeatures());
               addField(var29, new FieldInfo(var86.name(), var0, var99, (Type)var106, var107, var10, var11), var3);
            }

            var22 = var56;
            var10 = var29.size();
            var81 = new FieldInfo[var10];
            var29.toArray(var81);
            FieldInfo[] var76 = new FieldInfo[var10];
            System.arraycopy(var81, 0, var76, 0, var10);
            Arrays.sort(var76);
            if (var4) {
               JSONType var78 = (JSONType)var0.getAnnotation(JSONType.class);
            }

            String[] var79 = new String[var10];

            for(var9 = 0; var9 < var10; ++var9) {
               var79[var9] = var81[var9].name;
            }

            var85 = var18;
            var48 = var16;
            var55 = var59;
            var64 = var79;
         } else {
            Field[] var71;
            label548: {
               HashMap var77 = var18;
               var71 = var59;
               Object var62;
               if (var52 != null) {
                  TypeUtils.setAccessible(var0, var52, var1);
                  var50 = var52.getParameterTypes();
                  if (((Object[])var50).length > 0) {
                     Object var35;
                     if (var6) {
                        var35 = var52.getGenericParameterTypes();
                     } else {
                        var35 = var50;
                     }

                     Annotation[][] var46 = var52.getParameterAnnotations();
                     var1 = 0;

                     for(Object var39 = var50; var1 < ((Object[])var39).length; ++var1) {
                        Annotation[] var47 = var46[var1];
                        var10 = var47.length;
                        var9 = 0;

                        JSONField var49;
                        while(true) {
                           if (var9 >= var10) {
                              var49 = null;
                              break;
                           }

                           Annotation var57 = var47[var9];
                           if (var57 instanceof JSONField) {
                              var49 = (JSONField)var57;
                              break;
                           }

                           ++var9;
                        }

                        if (var49 == null) {
                           throw new JSONException("illegal json creator");
                        }

                        var62 = ((Object[])var39)[var1];
                        var56 = ((Object[])var35)[var1];
                        Field var58 = TypeUtils.getField(var0, var49.name(), var71, var77);
                        var10 = var49.ordinal();
                        var9 = SerializerFeature.of(var49.serialzeFeatures());
                        addField(var29, new FieldInfo(var49.name(), var0, (Class)var62, (Type)var56, var58, var10, var9), var3);
                     }

                     var1 = var29.size();
                     var54 = new FieldInfo[var1];
                     var29.toArray(var54);
                     FieldInfo[] var36 = new FieldInfo[var1];
                     System.arraycopy(var54, 0, var36, 0, var1);
                     Arrays.sort(var36);
                     if (Arrays.equals(var54, var36)) {
                        var36 = var54;
                     }

                     JSONType var40;
                     if (var4) {
                        var40 = (JSONType)var0.getAnnotation(JSONType.class);
                     } else {
                        var40 = null;
                     }

                     return new JavaBeanInfo(var0, (Constructor)null, (Constructor)null, var52, var54, var36, var40, (String[])null);
                  }
               } else if (!var43) {
                  StringBuilder var37;
                  if (!var15 || var26.length <= 0) {
                     var37 = new StringBuilder();
                     var37.append("default constructor not found. ");
                     var37.append(var0);
                     throw new JSONException(var37.toString());
                  }

                  var25 = TypeUtils.getKoltinConstructorParameters(var0);
                  if (var25 == null) {
                     var37 = new StringBuilder();
                     var37.append("default constructor not found. ");
                     var37.append(var0);
                     throw new JSONException(var37.toString());
                  }

                  var10 = var26.length;
                  var50 = var56;

                  for(var9 = 0; var9 < var10; ++var9) {
                     Constructor var65 = var26[var9];
                     Class[] var67 = var65.getParameterTypes();
                     if ((var67.length <= 0 || !var67[var67.length - 1].getName().equals("kotlin.jvm.internal.DefaultConstructorMarker")) && (var50 == null || ((Constructor)var50).getParameterTypes().length < var67.length)) {
                        var50 = var65;
                     }
                  }

                  ((Constructor)var50).setAccessible(true);
                  TypeUtils.setAccessible(var0, (Member)var50, var1);
                  Class[] var88 = ((Constructor)var50).getParameterTypes();
                  if (var6) {
                     var62 = ((Constructor)var50).getGenericParameterTypes();
                  } else {
                     var62 = var88;
                  }

                  Annotation[][] var30 = ((Constructor)var50).getParameterAnnotations();

                  for(var9 = 0; var9 < var88.length; ++var9) {
                     String var27 = var25[var9];
                     Annotation[] var68 = var30[var9];
                     var11 = var68.length;
                     var10 = 0;

                     while(true) {
                        if (var10 >= var11) {
                           var69 = null;
                           break;
                        }

                        Annotation var28 = var68[var10];
                        if (var28 instanceof JSONField) {
                           var69 = (JSONField)var28;
                           break;
                        }

                        ++var10;
                     }

                     Class var31 = var88[var9];
                     Object var32 = ((Object[])var62)[var9];
                     Field var33 = TypeUtils.getField(var0, var27, var71, var77);
                     JSONField var102 = var69;
                     if (var33 != null) {
                        var102 = var69;
                        if (var69 == null) {
                           var102 = (JSONField)var33.getAnnotation(JSONField.class);
                        }
                     }

                     String var75;
                     if (var102 != null) {
                        var11 = var102.ordinal();
                        var10 = SerializerFeature.of(var102.serialzeFeatures());
                        var105 = var102.name();
                        var75 = var27;
                        if (var105.length() != 0) {
                           var75 = var105;
                        }
                     } else {
                        var11 = 0;
                        var10 = 0;
                        var75 = var27;
                     }

                     addField(var29, new FieldInfo(var75, var0, var31, (Type)var32, var33, var11, var10), var3);
                  }

                  var10 = var29.size();
                  var81 = new FieldInfo[var10];
                  var29.toArray(var81);
                  FieldInfo[] var73 = new FieldInfo[var10];
                  System.arraycopy(var81, 0, var73, 0, var10);
                  Arrays.sort(var73);
                  var64 = new String[var10];

                  for(var9 = 0; var9 < var10; ++var9) {
                     var64[var9] = var81[var9].name;
                  }

                  var56 = var50;
                  break label548;
               }

               var64 = var25;
            }

            var48 = var16;
            var50 = var50;
            var22 = var56;
            var85 = var18;
            var55 = var71;
         }
      }

      if (var48 != null) {
         TypeUtils.setAccessible(var0, (Member)var48, var1);
      }

      Object var60;
      if (!var3) {
         Object var82 = var50;
         var11 = ((Object[])var50).length;
         var12 = 0;

         for(HashMap var70 = var85; var12 < var11; ++var12) {
            Object var101 = ((Object[])var82)[var12];
            String var91 = ((Method)var101).getName();
            if (var91.length() >= 4) {
               var48 = ((Method)var101).getReturnType();
               if ((var48 == Void.TYPE || var48 == ((Method)var101).getDeclaringClass()) && ((Method)var101).getParameterTypes().length == 1) {
                  if (var5) {
                     var48 = (JSONField)((Method)var101).getAnnotation(JSONField.class);
                  } else {
                     var48 = null;
                  }

                  Object var80 = var48;
                  if (var48 == null) {
                     var80 = var48;
                     if (var5) {
                        var80 = TypeUtils.getSupperMethodAnnotation(var0, (Method)var101);
                     }
                  }

                  if (var80 != null) {
                     if (!((JSONField)var80).deserialize()) {
                        continue;
                     }

                     var10 = ((JSONField)var80).ordinal();
                     var9 = SerializerFeature.of(((JSONField)var80).serialzeFeatures());
                     if (((JSONField)var80).name().length() != 0) {
                        addField(var29, new FieldInfo(((JSONField)var80).name(), (Method)var101, (Field)null, var0, var2, var10, var9, (JSONField)var80, (JSONField)null, var6), var3);
                        TypeUtils.setAccessible(var0, (Member)var101, var1);
                        continue;
                     }
                  } else {
                     var10 = 0;
                     var9 = 0;
                  }

                  if (var91.startsWith("set")) {
                     char var8 = var91.charAt(3);
                     if (Character.isUpperCase(var8)) {
                        if (TypeUtils.compatibleWithJavaBean) {
                           var48 = TypeUtils.decapitalize(var91.substring(3));
                        } else {
                           StringBuilder var63 = new StringBuilder();
                           var63.append(Character.toLowerCase(var91.charAt(3)));
                           var63.append(var91.substring(4));
                           var48 = var63.toString();
                        }
                     } else if (var8 == '_') {
                        var48 = var91.substring(4);
                     } else if (var8 == 'f') {
                        var48 = var91.substring(3);
                     } else {
                        if (var91.length() < 5 || !Character.isUpperCase(var91.charAt(4))) {
                           continue;
                        }

                        var48 = TypeUtils.decapitalize(var91.substring(3));
                     }

                     Field var93 = TypeUtils.getField(var0, (String)var48, var55, var70);
                     if (var93 == null && ((Method)var101).getParameterTypes()[0] == Boolean.TYPE) {
                        StringBuilder var96 = new StringBuilder();
                        var96.append("is");
                        var96.append(Character.toUpperCase(((String)var48).charAt(0)));
                        var96.append(((String)var48).substring(1));
                        var93 = TypeUtils.getField(var0, var96.toString(), var55, var70);
                     }

                     if (var93 != null) {
                        if (var5) {
                           var86 = (JSONField)var93.getAnnotation(JSONField.class);
                        } else {
                           var86 = null;
                        }

                        if (var86 != null) {
                           int var14 = var86.ordinal();
                           int var13 = SerializerFeature.of(var86.serialzeFeatures());
                           if (var86.name().length() != 0) {
                              var105 = var86.name();
                              addField(var29, new FieldInfo(var105, (Method)var101, var93, var0, var2, var14, var13, (JSONField)var80, var86, var6), var3);
                              continue;
                           }

                           var10 = var14;
                           var9 = var13;
                           if (var80 == null) {
                              var10 = var14;
                              var80 = var86;
                              var9 = var13;
                           }
                        }
                     }

                     Object var103 = var48;
                     if (var7 != null) {
                        var103 = var7.translate((String)var48);
                     }

                     addField(var29, new FieldInfo((String)var103, (Method)var101, (Field)null, var0, var2, var10, var9, (JSONField)var80, (JSONField)null, var6), var3);
                     TypeUtils.setAccessible(var0, (Member)var101, var1);
                  }
               }
            }
         }

         var48 = var48;
         var51 = var52;
         var60 = var82;
      } else {
         var60 = var50;
         var51 = var52;
      }

      ArrayList var100 = new ArrayList(var55.length);
      var11 = var55.length;

      boolean var45;
      for(var9 = 0; var9 < var11; ++var9) {
         Field var83 = var55[var9];
         var10 = var83.getModifiers();
         if ((var10 & 8) == 0) {
            if ((var10 & 16) != 0) {
               Class var92 = var83.getType();
               if (!Map.class.isAssignableFrom(var92) && !Collection.class.isAssignableFrom(var92)) {
                  var45 = false;
               } else {
                  var45 = true;
               }

               if (!var45) {
                  continue;
               }
            }

            if ((var83.getModifiers() & 1) != 0) {
               var100.add(var83);
            }
         }
      }

      Field var104;
      for(Class var61 = var0.getSuperclass(); var61 != null && var61 != Object.class; var61 = var61.getSuperclass()) {
         Field[] var94 = var61.getDeclaredFields();
         var11 = var94.length;

         for(var9 = 0; var9 < var11; ++var9) {
            var104 = var94[var9];
            var12 = var104.getModifiers();
            if ((var12 & 8) == 0) {
               if ((var12 & 16) != 0) {
                  Class var87 = var104.getType();
                  if (!Map.class.isAssignableFrom(var87) && !Collection.class.isAssignableFrom(var87)) {
                     var45 = false;
                  } else {
                     var45 = true;
                  }

                  if (!var45) {
                     continue;
                  }
               }

               if ((var12 & 1) != 0) {
                  var100.add(var104);
               }
            }
         }
      }

      Iterator var98 = var100.iterator();

      String var66;
      String var89;
      while(var98.hasNext()) {
         var104 = (Field)var98.next();
         var66 = var104.getName();
         var11 = var29.size();
         var9 = 0;

         for(var45 = false; var9 < var11; ++var9) {
            if (((FieldInfo)var29.get(var9)).name.equals(var66)) {
               var45 = true;
            }
         }

         if (!var45) {
            if (var5) {
               var69 = (JSONField)var104.getAnnotation(JSONField.class);
            } else {
               var69 = null;
            }

            if (var69 != null) {
               var9 = var69.ordinal();
               var10 = SerializerFeature.of(var69.serialzeFeatures());
               if (var69.name().length() != 0) {
                  var66 = var69.name();
               }
            } else {
               var9 = 0;
               var10 = 0;
            }

            var89 = var66;
            if (var7 != null) {
               var89 = var7.translate(var66);
            }

            TypeUtils.setAccessible(var0, var104, var1);
            addField(var29, new FieldInfo(var89, (Method)null, var104, var0, var2, var9, var10, (JSONField)null, var69, var6), var3);
         }
      }

      if (!var3) {
         var9 = ((Object[])var60).length;

         for(var10 = 0; var10 < var9; ++var10) {
            var56 = ((Object[])var60)[var10];
            var89 = ((Method)var56).getName();
            if (var89.length() >= 4 && var89.startsWith("get") && Character.isUpperCase(var89.charAt(3)) && ((Method)var56).getParameterTypes().length == 0) {
               Class var41 = ((Method)var56).getReturnType();
               if (Collection.class.isAssignableFrom(var41) || Map.class.isAssignableFrom(var41)) {
                  JSONField var42;
                  if (var5) {
                     var42 = (JSONField)((Method)var56).getAnnotation(JSONField.class);
                  } else {
                     var42 = null;
                  }

                  label371: {
                     if (var42 != null) {
                        var66 = var42.name();
                        if (var66.length() > 0) {
                           break label371;
                        }
                     }

                     StringBuilder var74 = new StringBuilder();
                     var74.append(Character.toLowerCase(var89.charAt(3)));
                     var74.append(var89.substring(4));
                     var66 = var74.toString();
                  }

                  addField(var29, new FieldInfo(var66, (Method)var56, (Field)null, var0, var2, 0, 0, var42, (JSONField)null, var6), var3);
                  TypeUtils.setAccessible(var0, (Member)var56, var1);
               }
            }
         }
      }

      var1 = var29.size();
      FieldInfo[] var44 = new FieldInfo[var1];
      var29.toArray(var44);
      var54 = new FieldInfo[var1];
      System.arraycopy(var44, 0, var54, 0, var1);
      Arrays.sort(var54);
      JSONType var38;
      if (var4) {
         var38 = (JSONType)var0.getAnnotation(JSONType.class);
      } else {
         var38 = null;
      }

      return new JavaBeanInfo(var0, (Constructor)var48, (Constructor)var22, var51, var44, var54, var38, var64);
   }

   private FieldInfo[] computeSortedFields(FieldInfo[] var1, FieldInfo[] var2) {
      JSONType var8 = this.jsonType;
      if (var8 == null) {
         return var2;
      } else {
         String[] var11 = var8.orders();
         if (var11 != null && var11.length != 0) {
            int var3 = 0;

            int var4;
            boolean var9;
            while(true) {
               if (var3 >= var11.length) {
                  var9 = true;
                  break;
               }

               var4 = 0;

               boolean var10;
               while(true) {
                  if (var4 >= var2.length) {
                     var10 = false;
                     break;
                  }

                  if (var2[var4].name.equals(var11[var3])) {
                     var10 = true;
                     break;
                  }

                  ++var4;
               }

               if (!var10) {
                  var9 = false;
                  break;
               }

               ++var3;
            }

            if (!var9) {
               return var2;
            }

            if (var11.length == var1.length) {
               var3 = 0;

               while(true) {
                  if (var3 >= var11.length) {
                     var9 = true;
                     break;
                  }

                  if (!var2[var3].name.equals(var11[var3])) {
                     var9 = false;
                     break;
                  }

                  ++var3;
               }

               if (var9) {
                  return var2;
               }

               var1 = new FieldInfo[var2.length];

               for(var3 = 0; var3 < var11.length; ++var3) {
                  for(var4 = 0; var4 < var2.length; ++var4) {
                     if (var2[var4].name.equals(var11[var3])) {
                        var1[var3] = var2[var4];
                        break;
                     }
                  }
               }

               this.ordered = true;
               return var1;
            }

            int var7 = var2.length;
            var1 = new FieldInfo[var7];

            for(var3 = 0; var3 < var11.length; ++var3) {
               for(var4 = 0; var4 < var2.length; ++var4) {
                  if (var2[var4].name.equals(var11[var3])) {
                     var1[var3] = var2[var4];
                     break;
                  }
               }
            }

            var4 = var11.length;

            int var5;
            for(var3 = 0; var3 < var2.length; var4 = var5) {
               boolean var6;
               label103: {
                  for(var5 = 0; var5 < var7 && var5 < var4; ++var5) {
                     if (var1[var3].equals(var2[var5])) {
                        var6 = true;
                        break label103;
                     }
                  }

                  var6 = false;
               }

               var5 = var4;
               if (!var6) {
                  var1[var4] = var2[var3];
                  var5 = var4 + 1;
               }

               ++var3;
            }

            this.ordered = true;
         }

         return var2;
      }
   }
}
