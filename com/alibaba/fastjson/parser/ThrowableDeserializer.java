package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ThrowableDeserializer extends JavaBeanDeserializer {
   public ThrowableDeserializer(ParserConfig var1, Class<?> var2) {
      super(var1, var2, var2);
   }

   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexer var11 = var1.lexer;
      int var4 = var11.token;
      var3 = null;
      if (var4 == 8) {
         var11.nextToken();
         return null;
      } else {
         if (var1.resolveStatus == 2) {
            var1.resolveStatus = 0;
         } else if (var11.token != 12) {
            throw new JSONException("syntax error");
         }

         Class var9;
         label217: {
            if (var2 != null && var2 instanceof Class) {
               var9 = (Class)var2;
               if (Throwable.class.isAssignableFrom(var9)) {
                  break label217;
               }
            }

            var9 = null;
         }

         HashMap var30 = null;
         Throwable var7 = null;
         Object var8 = var7;
         Object var6 = var7;

         HashMap var10;
         while(true) {
            String var12 = var11.scanSymbol(var1.symbolTable);
            if (var12 == null) {
               if (var11.token == 13) {
                  var11.nextToken(16);
                  var10 = var30;
                  break;
               }

               if (var11.token == 16) {
                  continue;
               }
            }

            var11.nextTokenWithChar(':');
            if ("@type".equals(var12)) {
               if (var11.token != 4) {
                  throw new JSONException("syntax error");
               }

               var9 = TypeUtils.loadClass(var11.stringVal(), var1.config.defaultClassLoader, false);
               var11.nextToken(16);
            } else if ("message".equals(var12)) {
               if (var11.token == 8) {
                  var8 = var3;
               } else {
                  if (var11.token != 4) {
                     throw new JSONException("syntax error");
                  }

                  var8 = var11.stringVal();
               }

               var11.nextToken();
            } else if ("cause".equals(var12)) {
               var7 = (Throwable)this.deserialze(var1, (Type)var3, "cause");
            } else if ("stackTrace".equals(var12)) {
               var6 = (StackTraceElement[])var1.parseObject(StackTraceElement[].class);
            } else {
               var10 = var30;
               if (var30 == null) {
                  var10 = new HashMap();
               }

               var10.put(var12, var1.parse());
               var30 = var10;
            }

            if (var11.token == 13) {
               var11.nextToken(16);
               var10 = var30;
               break;
            }

            var3 = null;
         }

         if (var9 == null) {
            var3 = new Exception((String)var8, var7);
         } else {
            label229: {
               Exception var10000;
               label225: {
                  int var5;
                  Constructor[] var16;
                  boolean var10001;
                  try {
                     var16 = var9.getConstructors();
                     var5 = var16.length;
                  } catch (Exception var26) {
                     var10000 = var26;
                     var10001 = false;
                     break label225;
                  }

                  Constructor var39 = (Constructor)var3;
                  var4 = 0;
                  Constructor var40 = (Constructor)var3;

                  Constructor var13;
                  Constructor var15;
                  for(var13 = (Constructor)var3; var4 < var5; var39 = var15) {
                     Constructor var31 = var16[var4];

                     Constructor var14;
                     Constructor var33;
                     label227: {
                        label187: {
                           try {
                              if (var31.getParameterTypes().length != 0) {
                                 break label187;
                              }
                           } catch (Exception var25) {
                              var10000 = var25;
                              var10001 = false;
                              break label225;
                           }

                           var33 = var13;
                           var14 = var40;
                           var15 = var31;
                           break label227;
                        }

                        label181: {
                           try {
                              if (var31.getParameterTypes().length != 1 || var31.getParameterTypes()[0] != String.class) {
                                 break label181;
                              }
                           } catch (Exception var24) {
                              var10000 = var24;
                              var10001 = false;
                              break label225;
                           }

                           var33 = var13;
                           var14 = var31;
                           var15 = var39;
                           break label227;
                        }

                        var33 = var13;
                        var14 = var40;
                        var15 = var39;

                        try {
                           if (var31.getParameterTypes().length != 2) {
                              break label227;
                           }
                        } catch (Exception var23) {
                           var10000 = var23;
                           var10001 = false;
                           break label225;
                        }

                        var33 = var13;
                        var14 = var40;
                        var15 = var39;

                        try {
                           if (var31.getParameterTypes()[0] != String.class) {
                              break label227;
                           }
                        } catch (Exception var22) {
                           var10000 = var22;
                           var10001 = false;
                           break label225;
                        }

                        var33 = var13;
                        var14 = var40;
                        var15 = var39;

                        try {
                           if (var31.getParameterTypes()[1] != Throwable.class) {
                              break label227;
                           }
                        } catch (Exception var21) {
                           var10000 = var21;
                           var10001 = false;
                           break label225;
                        }

                        var15 = var39;
                        var14 = var40;
                        var33 = var31;
                     }

                     ++var4;
                     var13 = var33;
                     var40 = var14;
                  }

                  Throwable var32;
                  if (var13 != null) {
                     try {
                        var32 = (Throwable)var13.newInstance(var8, var7);
                     } catch (Exception var20) {
                        var10000 = var20;
                        var10001 = false;
                        break label225;
                     }
                  } else if (var40 != null) {
                     try {
                        var32 = (Throwable)var40.newInstance(var8);
                     } catch (Exception var19) {
                        var10000 = var19;
                        var10001 = false;
                        break label225;
                     }
                  } else if (var39 != null) {
                     try {
                        var32 = (Throwable)var39.newInstance();
                     } catch (Exception var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label225;
                     }
                  } else {
                     var32 = null;
                  }

                  var3 = var32;
                  if (var32 != null) {
                     break label229;
                  }

                  try {
                     var3 = new Exception((String)var8, var7);
                     break label229;
                  } catch (Exception var17) {
                     var10000 = var17;
                     var10001 = false;
                  }
               }

               Exception var27 = var10000;
               throw new JSONException("create instance error", var27);
            }
         }

         if (var6 != null) {
            ((Throwable)var3).setStackTrace((StackTraceElement[])var6);
         }

         if (var10 != null) {
            Object var29;
            label137: {
               if (var9 != null) {
                  if (var9 == this.clazz) {
                     var29 = this;
                     break label137;
                  }

                  ObjectDeserializer var28 = var1.config.getDeserializer(var9);
                  if (var28 instanceof JavaBeanDeserializer) {
                     var29 = (JavaBeanDeserializer)var28;
                     break label137;
                  }
               }

               var29 = null;
            }

            if (var29 != null) {
               Iterator var34 = var10.entrySet().iterator();

               while(var34.hasNext()) {
                  Map.Entry var37 = (Map.Entry)var34.next();
                  String var35 = (String)var37.getKey();
                  Object var38 = var37.getValue();
                  FieldDeserializer var36 = ((JavaBeanDeserializer)var29).getFieldDeserializer(var35);
                  if (var36 != null) {
                     var36.setValue(var3, var38);
                  }
               }
            }
         }

         return var3;
      }
   }
}
