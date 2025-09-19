package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class CollectionCodec implements ObjectSerializer, ObjectDeserializer {
   public static final CollectionCodec instance = new CollectionCodec();

   private CollectionCodec() {
   }

   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      if (var1.lexer.token() == 8) {
         var1.lexer.nextToken(16);
         return null;
      } else if (var2 == JSONArray.class) {
         JSONArray var8 = new JSONArray();
         var1.parseArray((Collection)var8);
         return var8;
      } else {
         Type var4;
         for(var4 = var2; !(var4 instanceof Class); var4 = ((ParameterizedType)var4).getRawType()) {
            if (!(var4 instanceof ParameterizedType)) {
               throw new JSONException("TODO");
            }
         }

         Class var5 = (Class)var4;
         Object var9;
         if (var5 != AbstractCollection.class && var5 != Collection.class) {
            if (var5.isAssignableFrom(HashSet.class)) {
               var9 = new HashSet();
            } else if (var5.isAssignableFrom(LinkedHashSet.class)) {
               var9 = new LinkedHashSet();
            } else if (var5.isAssignableFrom(TreeSet.class)) {
               var9 = new TreeSet();
            } else if (var5.isAssignableFrom(ArrayList.class)) {
               var9 = new ArrayList();
            } else if (var5.isAssignableFrom(EnumSet.class)) {
               if (var2 instanceof ParameterizedType) {
                  var9 = ((ParameterizedType)var2).getActualTypeArguments()[0];
               } else {
                  var9 = Object.class;
               }

               var9 = EnumSet.noneOf((Class)var9);
            } else {
               try {
                  var9 = (Collection)var5.newInstance();
               } catch (Exception var6) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("create instane error, class ");
                  var7.append(var5.getName());
                  throw new JSONException(var7.toString());
               }
            }
         } else {
            var9 = new ArrayList();
         }

         var1.parseArray(TypeUtils.getCollectionItemType(var2), (Collection)var9, var3);
         return var9;
      }
   }

   public void write(JSONSerializer var1, Object var2, Object var3, Type var4) throws IOException {
      SerializeWriter var8 = var1.out;
      if (var2 == null) {
         if ((var8.features & SerializerFeature.WriteNullListAsEmpty.mask) != 0) {
            var8.write("[]");
         } else {
            var8.writeNull();
         }

      } else {
         Type var7 = null;
         if ((var8.features & SerializerFeature.WriteClassName.mask) != 0) {
            var7 = TypeUtils.getCollectionItemType(var4);
         }

         Collection var9 = (Collection)var2;
         SerialContext var103 = var1.context;
         int var5 = 0;
         var1.setContext(var103, var2, var3, 0);
         if ((var8.features & SerializerFeature.WriteClassName.mask) != 0) {
            if (HashSet.class == var9.getClass()) {
               var8.append("Set");
            } else if (TreeSet.class == var9.getClass()) {
               var8.append("TreeSet");
            }
         }

         label855: {
            Throwable var10000;
            label854: {
               boolean var10001;
               Iterator var102;
               try {
                  var8.write(91);
                  var102 = var9.iterator();
               } catch (Throwable var98) {
                  var10000 = var98;
                  var10001 = false;
                  break label854;
               }

               while(true) {
                  Object var104;
                  label851: {
                     try {
                        if (var102.hasNext()) {
                           var104 = var102.next();
                           break label851;
                        }
                     } catch (Throwable var99) {
                        var10000 = var99;
                        var10001 = false;
                        break;
                     }

                     try {
                        var8.write(93);
                        break label855;
                     } catch (Throwable var91) {
                        var10000 = var91;
                        var10001 = false;
                        break;
                     }
                  }

                  int var6 = var5 + 1;
                  if (var5 != 0) {
                     try {
                        var8.write(44);
                     } catch (Throwable var97) {
                        var10000 = var97;
                        var10001 = false;
                        break;
                     }
                  }

                  if (var104 == null) {
                     try {
                        var8.writeNull();
                     } catch (Throwable var96) {
                        var10000 = var96;
                        var10001 = false;
                        break;
                     }
                  } else {
                     Class var100;
                     try {
                        var100 = var104.getClass();
                     } catch (Throwable var95) {
                        var10000 = var95;
                        var10001 = false;
                        break;
                     }

                     if (var100 == Integer.class) {
                        try {
                           var8.writeInt((Integer)var104);
                        } catch (Throwable var94) {
                           var10000 = var94;
                           var10001 = false;
                           break;
                        }
                     } else if (var100 == Long.class) {
                        try {
                           var8.writeLong((Long)var104);
                           if ((var8.features & SerializerFeature.WriteClassName.mask) != 0) {
                              var8.write(76);
                           }
                        } catch (Throwable var92) {
                           var10000 = var92;
                           var10001 = false;
                           break;
                        }
                     } else {
                        try {
                           var1.config.get(var100).write(var1, var104, var6 - 1, var7);
                        } catch (Throwable var93) {
                           var10000 = var93;
                           var10001 = false;
                           break;
                        }
                     }
                  }

                  var5 = var6;
               }
            }

            Throwable var101 = var10000;
            var1.context = var103;
            throw var101;
         }

         var1.context = var103;
      }
   }
}
