package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.ParameterizedTypeImpl;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

class ListTypeFieldDeserializer extends FieldDeserializer {
   private final boolean array;
   private ObjectDeserializer deserializer;
   private final Type itemType;

   public ListTypeFieldDeserializer(ParserConfig var1, Class<?> var2, FieldInfo var3) {
      super(var2, var3, 14);
      Type var4 = var3.fieldType;
      var2 = var3.fieldClass;
      if (var2.isArray()) {
         this.itemType = var2.getComponentType();
         this.array = true;
      } else {
         this.itemType = TypeUtils.getCollectionItemType(var4);
         this.array = false;
      }

   }

   final void parseArray(DefaultJSONParser var1, Type var2, Collection var3) {
      Type var12 = this.itemType;
      ObjectDeserializer var11 = this.deserializer;
      int var6;
      int var7;
      Object var21;
      ObjectDeserializer var22;
      if (var2 instanceof ParameterizedType) {
         boolean var8 = var12 instanceof TypeVariable;
         ParameterizedType var13 = null;
         Class var9 = null;
         TypeVariable var10;
         if (var8) {
            var10 = (TypeVariable)var12;
            var13 = (ParameterizedType)var2;
            if (var13.getRawType() instanceof Class) {
               var9 = (Class)var13.getRawType();
            }

            label150: {
               if (var9 != null) {
                  var7 = var9.getTypeParameters().length;

                  for(var6 = 0; var6 < var7; ++var6) {
                     if (var9.getTypeParameters()[var6].getName().equals(var10.getName())) {
                        break label150;
                     }
                  }
               }

               var6 = -1;
            }

            var21 = var12;
            var22 = var11;
            if (var6 != -1) {
               var12 = var13.getActualTypeArguments()[var6];
               var21 = var12;
               var22 = var11;
               if (!var12.equals(this.itemType)) {
                  var22 = var1.config.getDeserializer(var12);
                  var21 = var12;
               }
            }
         } else {
            var21 = var12;
            var22 = var11;
            if (var12 instanceof ParameterizedType) {
               ParameterizedType var14 = (ParameterizedType)var12;
               Type[] var16 = var14.getActualTypeArguments();
               var21 = var12;
               var22 = var11;
               if (var16.length == 1) {
                  var21 = var12;
                  var22 = var11;
                  if (var16[0] instanceof TypeVariable) {
                     var10 = (TypeVariable)var16[0];
                     ParameterizedType var15 = (ParameterizedType)var2;
                     var9 = var13;
                     if (var15.getRawType() instanceof Class) {
                        var9 = (Class)var15.getRawType();
                     }

                     label162: {
                        if (var9 != null) {
                           var7 = var9.getTypeParameters().length;

                           for(var6 = 0; var6 < var7; ++var6) {
                              if (var9.getTypeParameters()[var6].getName().equals(var10.getName())) {
                                 break label162;
                              }
                           }
                        }

                        var6 = -1;
                     }

                     var21 = var12;
                     var22 = var11;
                     if (var6 != -1) {
                        var16[0] = var15.getActualTypeArguments()[var6];
                        var21 = new ParameterizedTypeImpl(var16, var14.getOwnerType(), var14.getRawType());
                        var22 = var11;
                     }
                  }
               }
            }
         }
      } else {
         var21 = var12;
         var22 = var11;
         if (var12 instanceof TypeVariable) {
            var21 = var12;
            var22 = var11;
            if (var2 instanceof Class) {
               Class var24 = (Class)var2;
               TypeVariable var26 = (TypeVariable)var12;
               var24.getTypeParameters();
               var7 = var24.getTypeParameters().length;
               var6 = 0;

               while(true) {
                  var21 = var12;
                  var22 = var11;
                  if (var6 >= var7) {
                     break;
                  }

                  TypeVariable var27 = var24.getTypeParameters()[var6];
                  if (var27.getName().equals(var26.getName())) {
                     Type[] var25 = var27.getBounds();
                     var21 = var12;
                     var22 = var11;
                     if (var25.length == 1) {
                        var21 = var25[0];
                        var22 = var11;
                     }
                     break;
                  }

                  ++var6;
               }
            }
         }
      }

      JSONLexer var23 = var1.lexer;
      var11 = var22;
      if (var22 == null) {
         var11 = var1.config.getDeserializer((Type)var21);
         this.deserializer = var11;
      }

      if (var23.token != 14) {
         if (var23.token == 12) {
            var3.add(var11.deserialze(var1, (Type)var21, 0));
         } else {
            StringBuilder var17 = new StringBuilder();
            var17.append("exepct '[', but ");
            var17.append(JSONToken.name(var23.token));
            String var19 = var17.toString();
            String var18 = var19;
            if (var2 != null) {
               var17 = new StringBuilder();
               var17.append(var19);
               var17.append(", type : ");
               var17.append(var2);
               var18 = var17.toString();
            }

            throw new JSONException(var18);
         }
      } else {
         var6 = 0;
         char var20 = var23.ch;
         byte var5 = 26;
         char var4;
         if (var20 == '[') {
            var7 = var23.bp + 1;
            var23.bp = var7;
            if (var7 >= var23.len) {
               var4 = 26;
            } else {
               var4 = var23.text.charAt(var7);
            }

            var23.ch = var4;
            var23.token = 14;
         } else if (var20 == '{') {
            var7 = var23.bp + 1;
            var23.bp = var7;
            if (var7 >= var23.len) {
               var4 = 26;
            } else {
               var4 = var23.text.charAt(var7);
            }

            var23.ch = var4;
            var23.token = 12;
         } else if (var20 == '"') {
            var23.scanString();
         } else if (var20 == ']') {
            var7 = var23.bp + 1;
            var23.bp = var7;
            if (var7 >= var23.len) {
               var4 = 26;
            } else {
               var4 = var23.text.charAt(var7);
            }

            var23.ch = var4;
            var23.token = 15;
         } else {
            var23.nextToken();
         }

         while(true) {
            for(; var23.token != 16; ++var6) {
               if (var23.token == 15) {
                  if (var23.ch == ',') {
                     var6 = var23.bp + 1;
                     var23.bp = var6;
                     if (var6 >= var23.len) {
                        var4 = (char)var5;
                     } else {
                        var4 = var23.text.charAt(var6);
                     }

                     var23.ch = var4;
                     var23.token = 16;
                  } else {
                     var23.nextToken();
                  }

                  return;
               }

               var3.add(var11.deserialze(var1, (Type)var21, var6));
               if (var1.resolveStatus == 1) {
                  var1.checkListResolve(var3);
               }

               if (var23.token == 16) {
                  var20 = var23.ch;
                  if (var20 == '[') {
                     var7 = var23.bp + 1;
                     var23.bp = var7;
                     if (var7 >= var23.len) {
                        var4 = 26;
                     } else {
                        var4 = var23.text.charAt(var7);
                     }

                     var23.ch = var4;
                     var23.token = 14;
                  } else if (var20 == '{') {
                     var7 = var23.bp + 1;
                     var23.bp = var7;
                     if (var7 >= var23.len) {
                        var4 = 26;
                     } else {
                        var4 = var23.text.charAt(var7);
                     }

                     var23.ch = var4;
                     var23.token = 12;
                  } else if (var20 == '"') {
                     var23.scanString();
                  } else {
                     var23.nextToken();
                  }
               }
            }

            var23.nextToken();
         }
      }
   }

   public void parseField(DefaultJSONParser var1, Object var2, Type var3, Map<String, Object> var4) {
      JSONLexer var6 = var1.lexer;
      int var5 = var6.token();
      if (var5 == 8 || var5 == 4 && var6.stringVal().length() == 0) {
         this.setValue(var2, (Object)null);
         var1.lexer.nextToken();
      } else {
         Object var7;
         Object var10;
         if (this.array) {
            var10 = new JSONArray();
            ((JSONArray)var10).setComponentType(this.itemType);
            var7 = var10;
         } else {
            var10 = new ArrayList();
            var7 = null;
         }

         ParseContext var8 = var1.contex;
         var1.setContext(var8, var2, this.fieldInfo.name);
         this.parseArray(var1, var3, (Collection)var10);
         var1.setContext(var8);
         Object var9 = var10;
         if (this.array) {
            var9 = ((List)var10).toArray((Object[])Array.newInstance((Class)this.itemType, ((List)var10).size()));
            ((JSONArray)var7).setRelatedArray(var9);
         }

         if (var2 == null) {
            var4.put(this.fieldInfo.name, var9);
         } else {
            this.setValue(var2, var9);
         }

      }
   }
}
