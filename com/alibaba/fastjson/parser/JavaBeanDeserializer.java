package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessable;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class JavaBeanDeserializer implements ObjectDeserializer {
   private final Map<String, FieldDeserializer> alterNameFieldDeserializers;
   public final JavaBeanInfo beanInfo;
   protected final Class<?> clazz;
   private ConcurrentMap<String, Object> extraFieldDeserializers;
   private final FieldDeserializer[] fieldDeserializers;
   private transient long[] smartMatchHashArray;
   private transient int[] smartMatchHashArrayMapping;
   private final FieldDeserializer[] sortedFieldDeserializers;

   public JavaBeanDeserializer(ParserConfig var1, Class<?> var2, Type var3) {
      this(var1, var2, var3, JavaBeanInfo.build(var2, var2.getModifiers(), var3, false, true, true, true, var1.propertyNamingStrategy));
   }

   public JavaBeanDeserializer(ParserConfig var1, Class<?> var2, Type var3, JavaBeanInfo var4) {
      this.clazz = var2;
      this.beanInfo = var4;
      this.sortedFieldDeserializers = new FieldDeserializer[var4.sortedFields.length];
      int var8 = var4.sortedFields.length;
      byte var7 = 0;
      HashMap var15 = null;

      int var5;
      int var6;
      for(var5 = 0; var5 < var8; ++var5) {
         FieldInfo var10 = var4.sortedFields[var5];
         FieldDeserializer var11 = var1.createFieldDeserializer(var1, var2, var10);
         this.sortedFieldDeserializers[var5] = var11;
         String[] var12 = var10.alternateNames;
         int var9 = var12.length;

         HashMap var16;
         for(var6 = 0; var6 < var9; var15 = var16) {
            String var13 = var12[var6];
            var16 = var15;
            if (var15 == null) {
               var16 = new HashMap();
            }

            var16.put(var13, var11);
            ++var6;
         }
      }

      this.alterNameFieldDeserializers = var15;
      this.fieldDeserializers = new FieldDeserializer[var4.fields.length];
      var6 = var4.fields.length;

      for(var5 = var7; var5 < var6; ++var5) {
         FieldDeserializer var14 = this.getFieldDeserializer(var4.fields[var5].name);
         this.fieldDeserializers[var5] = var14;
      }

   }

   private <T> T deserialze(DefaultJSONParser param1, Type param2, Object param3, Object param4) {
      // $FF: Couldn't be decompiled
   }

   private <T> T deserialzeArrayMapping(DefaultJSONParser var1, Type var2, Object var3, Object var4) {
      JSONLexer var13 = var1.lexer;
      Object var15 = this.createInstance(var1, var2);
      int var8 = this.sortedFieldDeserializers.length;

      char var5;
      int var6;
      for(var6 = 0; var6 < var8; ++var6) {
         int var7;
         if (var6 == var8 - 1) {
            var7 = 93;
         } else {
            var7 = 44;
         }

         FieldDeserializer var14 = this.sortedFieldDeserializers[var6];
         FieldInfo var94 = var14.fieldInfo;
         Class var91 = var94.fieldClass;

         IllegalAccessException var10000;
         StringBuilder var89;
         label688: {
            boolean var10001;
            label680: {
               label711: {
                  try {
                     if (var91 != Integer.TYPE) {
                        break label711;
                     }

                     var7 = (int)var13.scanLongValue();
                     if (var94.fieldAccess) {
                        var94.field.setInt(var15, var7);
                        break label680;
                     }
                  } catch (IllegalAccessException var88) {
                     var10000 = var88;
                     var10001 = false;
                     break label688;
                  }

                  try {
                     Integer var92 = new Integer(var7);
                     var14.setValue(var15, var92);
                     break label680;
                  } catch (IllegalAccessException var87) {
                     var10000 = var87;
                     var10001 = false;
                     break label688;
                  }
               }

               if (var91 == String.class) {
                  label690: {
                     String var93;
                     label714: {
                        try {
                           if (var13.ch == '"') {
                              var93 = var13.scanStringValue('"');
                              break label714;
                           }
                        } catch (IllegalAccessException var75) {
                           var10000 = var75;
                           var10001 = false;
                           break label688;
                        }

                        label587: {
                           label586: {
                              try {
                                 if (var13.ch != 'n' || !var13.text.startsWith("null", var13.bp)) {
                                    break label690;
                                 }

                                 var13.bp += 4;
                                 var7 = var13.bp;
                                 if (var13.bp >= var13.len) {
                                    break label586;
                                 }
                              } catch (IllegalAccessException var74) {
                                 var10000 = var74;
                                 var10001 = false;
                                 break label688;
                              }

                              try {
                                 var5 = var13.text.charAt(var7);
                                 break label587;
                              } catch (IllegalAccessException var73) {
                                 var10000 = var73;
                                 var10001 = false;
                                 break label688;
                              }
                           }

                           var5 = 26;
                        }

                        try {
                           var13.ch = var5;
                        } catch (IllegalAccessException var72) {
                           var10000 = var72;
                           var10001 = false;
                           break label688;
                        }

                        var93 = null;
                     }

                     label715: {
                        try {
                           if (var94.fieldAccess) {
                              var94.field.set(var15, var93);
                              break label715;
                           }
                        } catch (IllegalAccessException var71) {
                           var10000 = var71;
                           var10001 = false;
                           break label688;
                        }

                        try {
                           var14.setValue(var15, var93);
                        } catch (IllegalAccessException var70) {
                           var10000 = var70;
                           var10001 = false;
                           break label688;
                        }
                     }

                     label559: {
                        label558: {
                           label557: {
                              try {
                                 if (var13.ch != ',') {
                                    break label559;
                                 }

                                 var7 = var13.bp + 1;
                                 var13.bp = var7;
                                 if (var7 < var13.len) {
                                    break label557;
                                 }
                              } catch (IllegalAccessException var69) {
                                 var10000 = var69;
                                 var10001 = false;
                                 break label688;
                              }

                              var5 = 26;
                              break label558;
                           }

                           try {
                              var5 = var13.text.charAt(var7);
                           } catch (IllegalAccessException var68) {
                              var10000 = var68;
                              var10001 = false;
                              break label688;
                           }
                        }

                        try {
                           var13.ch = var5;
                           var13.token = 16;
                           continue;
                        } catch (IllegalAccessException var34) {
                           var10000 = var34;
                           var10001 = false;
                           break label688;
                        }
                     }

                     label546: {
                        label545: {
                           label544: {
                              try {
                                 if (var13.ch != ']') {
                                    break label545;
                                 }

                                 var7 = var13.bp + 1;
                                 var13.bp = var7;
                                 if (var7 >= var13.len) {
                                    break label544;
                                 }
                              } catch (IllegalAccessException var67) {
                                 var10000 = var67;
                                 var10001 = false;
                                 break label688;
                              }

                              try {
                                 var5 = var13.text.charAt(var7);
                                 break label546;
                              } catch (IllegalAccessException var66) {
                                 var10000 = var66;
                                 var10001 = false;
                                 break label688;
                              }
                           }

                           var5 = 26;
                           break label546;
                        }

                        try {
                           var13.nextToken();
                           continue;
                        } catch (IllegalAccessException var65) {
                           var10000 = var65;
                           var10001 = false;
                           break label688;
                        }
                     }

                     try {
                        var13.ch = var5;
                        var13.token = 15;
                        continue;
                     } catch (IllegalAccessException var64) {
                        var10000 = var64;
                        var10001 = false;
                        break label688;
                     }
                  }

                  try {
                     var89 = new StringBuilder();
                     var89.append("not match string. feild : ");
                     var89.append(var3);
                     JSONException var95 = new JSONException(var89.toString());
                     throw var95;
                  } catch (IllegalAccessException var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label688;
                  }
               } else {
                  label694: {
                     long var11;
                     label716: {
                        try {
                           if (var91 != Long.TYPE) {
                              break label716;
                           }

                           var11 = var13.scanLongValue();
                           if (var94.fieldAccess) {
                              var94.field.setLong(var15, var11);
                              break label694;
                           }
                        } catch (IllegalAccessException var81) {
                           var10000 = var81;
                           var10001 = false;
                           break label688;
                        }

                        try {
                           Long var96 = new Long(var11);
                           var14.setValue(var15, var96);
                           break label694;
                        } catch (IllegalAccessException var80) {
                           var10000 = var80;
                           var10001 = false;
                           break label688;
                        }
                     }

                     label696: {
                        label717: {
                           boolean var10;
                           try {
                              if (var91 != Boolean.TYPE) {
                                 break label717;
                              }

                              var10 = var13.scanBoolean();
                              if (var94.fieldAccess) {
                                 var94.field.setBoolean(var15, var10);
                                 break label696;
                              }
                           } catch (IllegalAccessException var79) {
                              var10000 = var79;
                              var10001 = false;
                              break label688;
                           }

                           try {
                              var14.setValue(var15, var10);
                              break label696;
                           } catch (IllegalAccessException var78) {
                              var10000 = var78;
                              var10001 = false;
                              break label688;
                           }
                        }

                        JSONException var90;
                        label722: {
                           char var101;
                           try {
                              if (!var91.isEnum()) {
                                 break label722;
                              }

                              var101 = var13.ch;
                           } catch (IllegalAccessException var59) {
                              var10000 = var59;
                              var10001 = false;
                              break label688;
                           }

                           Enum var97;
                           if (var101 == '"') {
                              String var16;
                              try {
                                 var16 = var13.scanSymbol(var1.symbolTable);
                              } catch (IllegalAccessException var58) {
                                 var10000 = var58;
                                 var10001 = false;
                                 break label688;
                              }

                              if (var16 == null) {
                                 var97 = null;
                              } else {
                                 try {
                                    var97 = Enum.valueOf(var91, var16);
                                 } catch (IllegalAccessException var57) {
                                    var10000 = var57;
                                    var10001 = false;
                                    break label688;
                                 }
                              }
                           } else {
                              if (var101 < '0' || var101 > '9') {
                                 try {
                                    StringBuilder var98 = new StringBuilder();
                                    var98.append("illegal enum.");
                                    var98.append(var13.info());
                                    var90 = new JSONException(var98.toString());
                                    throw var90;
                                 } catch (IllegalAccessException var18) {
                                    var10000 = var18;
                                    var10001 = false;
                                    break label688;
                                 }
                              }

                              try {
                                 var7 = (int)var13.scanLongValue();
                                 var97 = ((EnumDeserializer)((DefaultFieldDeserializer)var14).getFieldValueDeserilizer(var1.config)).ordinalEnums[var7];
                              } catch (IllegalAccessException var56) {
                                 var10000 = var56;
                                 var10001 = false;
                                 break label688;
                              }
                           }

                           label490: {
                              label489: {
                                 label488: {
                                    try {
                                       var14.setValue(var15, var97);
                                       if (var13.ch != ',') {
                                          break label490;
                                       }

                                       var7 = var13.bp + 1;
                                       var13.bp = var7;
                                       if (var7 < var13.len) {
                                          break label488;
                                       }
                                    } catch (IllegalAccessException var55) {
                                       var10000 = var55;
                                       var10001 = false;
                                       break label688;
                                    }

                                    var5 = 26;
                                    break label489;
                                 }

                                 try {
                                    var5 = var13.text.charAt(var7);
                                 } catch (IllegalAccessException var54) {
                                    var10000 = var54;
                                    var10001 = false;
                                    break label688;
                                 }
                              }

                              try {
                                 var13.ch = var5;
                                 var13.token = 16;
                                 continue;
                              } catch (IllegalAccessException var31) {
                                 var10000 = var31;
                                 var10001 = false;
                                 break label688;
                              }
                           }

                           label477: {
                              label476: {
                                 label475: {
                                    try {
                                       if (var13.ch != ']') {
                                          break label477;
                                       }

                                       var7 = var13.bp + 1;
                                       var13.bp = var7;
                                       if (var7 >= var13.len) {
                                          break label475;
                                       }
                                    } catch (IllegalAccessException var53) {
                                       var10000 = var53;
                                       var10001 = false;
                                       break label688;
                                    }

                                    try {
                                       var5 = var13.text.charAt(var7);
                                       break label476;
                                    } catch (IllegalAccessException var52) {
                                       var10000 = var52;
                                       var10001 = false;
                                       break label688;
                                    }
                                 }

                                 var5 = 26;
                              }

                              try {
                                 var13.ch = var5;
                                 var13.token = 15;
                                 continue;
                              } catch (IllegalAccessException var36) {
                                 var10000 = var36;
                                 var10001 = false;
                                 break label688;
                              }
                           }

                           try {
                              var13.nextToken();
                              continue;
                           } catch (IllegalAccessException var51) {
                              var10000 = var51;
                              var10001 = false;
                              break label688;
                           }
                        }

                        label713: {
                           if (var91 == Date.class) {
                              label712: {
                                 label703: {
                                    label428: {
                                       try {
                                          if (var13.ch != '1') {
                                             break label712;
                                          }

                                          var11 = var13.scanLongValue();
                                          Date var99 = new Date(var11);
                                          var14.setValue(var15, var99);
                                          if (var13.ch != ',') {
                                             break label428;
                                          }

                                          var7 = var13.bp + 1;
                                          var13.bp = var7;
                                          if (var7 >= var13.len) {
                                             break label703;
                                          }
                                       } catch (IllegalAccessException var44) {
                                          var10000 = var44;
                                          var10001 = false;
                                          break label688;
                                       }

                                       try {
                                          var5 = var13.text.charAt(var7);
                                          break label713;
                                       } catch (IllegalAccessException var43) {
                                          var10000 = var43;
                                          var10001 = false;
                                          break label688;
                                       }
                                    }

                                    label412: {
                                       label411: {
                                          label410: {
                                             try {
                                                if (var13.ch != ']') {
                                                   break label411;
                                                }

                                                var7 = var13.bp + 1;
                                                var13.bp = var7;
                                                if (var7 >= var13.len) {
                                                   break label410;
                                                }
                                             } catch (IllegalAccessException var42) {
                                                var10000 = var42;
                                                var10001 = false;
                                                break label688;
                                             }

                                             try {
                                                var5 = var13.text.charAt(var7);
                                                break label412;
                                             } catch (IllegalAccessException var41) {
                                                var10000 = var41;
                                                var10001 = false;
                                                break label688;
                                             }
                                          }

                                          var5 = 26;
                                          break label412;
                                       }

                                       try {
                                          var13.nextToken();
                                          continue;
                                       } catch (IllegalAccessException var38) {
                                          var10000 = var38;
                                          var10001 = false;
                                          break label688;
                                       }
                                    }

                                    try {
                                       var13.ch = var5;
                                       var13.token = 15;
                                       continue;
                                    } catch (IllegalAccessException var35) {
                                       var10000 = var35;
                                       var10001 = false;
                                       break label688;
                                    }
                                 }

                                 var5 = 26;
                                 break label713;
                              }
                           }

                           label705: {
                              label706: {
                                 int var9;
                                 label377: {
                                    label376: {
                                       try {
                                          if (var13.ch != '[') {
                                             break label377;
                                          }

                                          var9 = var13.bp + 1;
                                          var13.bp = var9;
                                          if (var9 < var13.len) {
                                             break label376;
                                          }
                                       } catch (IllegalAccessException var30) {
                                          var10000 = var30;
                                          var10001 = false;
                                          break label688;
                                       }

                                       var5 = 26;
                                       break label706;
                                    }

                                    try {
                                       var5 = var13.text.charAt(var9);
                                       break label706;
                                    } catch (IllegalAccessException var28) {
                                       var10000 = var28;
                                       var10001 = false;
                                       break label688;
                                    }
                                 }

                                 label707: {
                                    label365: {
                                       label364: {
                                          try {
                                             if (var13.ch != '{') {
                                                break label707;
                                             }

                                             var9 = var13.bp + 1;
                                             var13.bp = var9;
                                             if (var9 < var13.len) {
                                                break label364;
                                             }
                                          } catch (IllegalAccessException var29) {
                                             var10000 = var29;
                                             var10001 = false;
                                             break label688;
                                          }

                                          var5 = 26;
                                          break label365;
                                       }

                                       try {
                                          var5 = var13.text.charAt(var9);
                                       } catch (IllegalAccessException var26) {
                                          var10000 = var26;
                                          var10001 = false;
                                          break label688;
                                       }
                                    }

                                    try {
                                       var13.ch = var5;
                                       var13.token = 12;
                                       break label705;
                                    } catch (IllegalAccessException var25) {
                                       var10000 = var25;
                                       var10001 = false;
                                       break label688;
                                    }
                                 }

                                 try {
                                    var13.nextToken();
                                    break label705;
                                 } catch (IllegalAccessException var24) {
                                    var10000 = var24;
                                    var10001 = false;
                                    break label688;
                                 }
                              }

                              try {
                                 var13.ch = var5;
                                 var13.token = 14;
                              } catch (IllegalAccessException var27) {
                                 var10000 = var27;
                                 var10001 = false;
                                 break label688;
                              }
                           }

                           try {
                              var14.parseField(var1, var15, var94.fieldType, (Map)null);
                           } catch (IllegalAccessException var23) {
                              var10000 = var23;
                              var10001 = false;
                              break label688;
                           }

                           if (var7 == 93) {
                              try {
                                 if (var13.token == 15) {
                                    continue;
                                 }
                              } catch (IllegalAccessException var22) {
                                 var10000 = var22;
                                 var10001 = false;
                                 break label688;
                              }

                              try {
                                 var90 = new JSONException("syntax error");
                                 throw var90;
                              } catch (IllegalAccessException var19) {
                                 var10000 = var19;
                                 var10001 = false;
                                 break label688;
                              }
                           } else {
                              if (var7 != 44) {
                                 continue;
                              }

                              try {
                                 if (var13.token == 16) {
                                    continue;
                                 }
                              } catch (IllegalAccessException var21) {
                                 var10000 = var21;
                                 var10001 = false;
                                 break label688;
                              }

                              try {
                                 var90 = new JSONException("syntax error");
                                 throw var90;
                              } catch (IllegalAccessException var20) {
                                 var10000 = var20;
                                 var10001 = false;
                                 break label688;
                              }
                           }
                        }

                        try {
                           var13.ch = var5;
                           var13.token = 16;
                           continue;
                        } catch (IllegalAccessException var33) {
                           var10000 = var33;
                           var10001 = false;
                           break label688;
                        }
                     }

                     label709: {
                        label607: {
                           label606: {
                              try {
                                 if (var13.ch != ',') {
                                    break label607;
                                 }

                                 var7 = var13.bp + 1;
                                 var13.bp = var7;
                                 if (var7 >= var13.len) {
                                    break label606;
                                 }
                              } catch (IllegalAccessException var77) {
                                 var10000 = var77;
                                 var10001 = false;
                                 break label688;
                              }

                              try {
                                 var5 = var13.text.charAt(var7);
                                 break label709;
                              } catch (IllegalAccessException var76) {
                                 var10000 = var76;
                                 var10001 = false;
                                 break label688;
                              }
                           }

                           var5 = 26;
                           break label709;
                        }

                        label462: {
                           label461: {
                              label460: {
                                 try {
                                    if (var13.ch != ']') {
                                       break label462;
                                    }

                                    var7 = var13.bp + 1;
                                    var13.bp = var7;
                                    if (var7 < var13.len) {
                                       break label460;
                                    }
                                 } catch (IllegalAccessException var50) {
                                    var10000 = var50;
                                    var10001 = false;
                                    break label688;
                                 }

                                 var5 = 26;
                                 break label461;
                              }

                              try {
                                 var5 = var13.text.charAt(var7);
                              } catch (IllegalAccessException var49) {
                                 var10000 = var49;
                                 var10001 = false;
                                 break label688;
                              }
                           }

                           try {
                              var13.ch = var5;
                              var13.token = 15;
                              continue;
                           } catch (IllegalAccessException var39) {
                              var10000 = var39;
                              var10001 = false;
                              break label688;
                           }
                        }

                        try {
                           var13.nextToken();
                           continue;
                        } catch (IllegalAccessException var48) {
                           var10000 = var48;
                           var10001 = false;
                           break label688;
                        }
                     }

                     try {
                        var13.ch = var5;
                        var13.token = 16;
                        continue;
                     } catch (IllegalAccessException var40) {
                        var10000 = var40;
                        var10001 = false;
                        break label688;
                     }
                  }

                  label529: {
                     label528: {
                        label527: {
                           try {
                              if (var13.ch != ',') {
                                 break label529;
                              }

                              var7 = var13.bp + 1;
                              var13.bp = var7;
                              if (var7 < var13.len) {
                                 break label527;
                              }
                           } catch (IllegalAccessException var63) {
                              var10000 = var63;
                              var10001 = false;
                              break label688;
                           }

                           var5 = 26;
                           break label528;
                        }

                        try {
                           var5 = var13.text.charAt(var7);
                        } catch (IllegalAccessException var62) {
                           var10000 = var62;
                           var10001 = false;
                           break label688;
                        }
                     }

                     try {
                        var13.ch = var5;
                        var13.token = 16;
                        continue;
                     } catch (IllegalAccessException var61) {
                        var10000 = var61;
                        var10001 = false;
                        break label688;
                     }
                  }

                  label447: {
                     label446: {
                        label445: {
                           try {
                              if (var13.ch != ']') {
                                 break label447;
                              }

                              var7 = var13.bp + 1;
                              var13.bp = var7;
                              if (var7 < var13.len) {
                                 break label445;
                              }
                           } catch (IllegalAccessException var47) {
                              var10000 = var47;
                              var10001 = false;
                              break label688;
                           }

                           var5 = 26;
                           break label446;
                        }

                        try {
                           var5 = var13.text.charAt(var7);
                        } catch (IllegalAccessException var46) {
                           var10000 = var46;
                           var10001 = false;
                           break label688;
                        }
                     }

                     try {
                        var13.ch = var5;
                        var13.token = 15;
                        continue;
                     } catch (IllegalAccessException var37) {
                        var10000 = var37;
                        var10001 = false;
                        break label688;
                     }
                  }

                  try {
                     var13.nextToken();
                     continue;
                  } catch (IllegalAccessException var45) {
                     var10000 = var45;
                     var10001 = false;
                     break label688;
                  }
               }
            }

            label710: {
               label664: {
                  label663: {
                     try {
                        if (var13.ch != ',') {
                           break label664;
                        }

                        var7 = var13.bp + 1;
                        var13.bp = var7;
                        if (var7 >= var13.len) {
                           break label663;
                        }
                     } catch (IllegalAccessException var86) {
                        var10000 = var86;
                        var10001 = false;
                        break label688;
                     }

                     try {
                        var5 = var13.text.charAt(var7);
                        break label710;
                     } catch (IllegalAccessException var85) {
                        var10000 = var85;
                        var10001 = false;
                        break label688;
                     }
                  }

                  var5 = 26;
                  break label710;
               }

               label652: {
                  label651: {
                     label650: {
                        try {
                           if (var13.ch != ']') {
                              break label651;
                           }

                           var7 = var13.bp + 1;
                           var13.bp = var7;
                           if (var7 < var13.len) {
                              break label650;
                           }
                        } catch (IllegalAccessException var84) {
                           var10000 = var84;
                           var10001 = false;
                           break label688;
                        }

                        var5 = 26;
                        break label652;
                     }

                     try {
                        var5 = var13.text.charAt(var7);
                        break label652;
                     } catch (IllegalAccessException var83) {
                        var10000 = var83;
                        var10001 = false;
                        break label688;
                     }
                  }

                  try {
                     var13.nextToken();
                     continue;
                  } catch (IllegalAccessException var82) {
                     var10000 = var82;
                     var10001 = false;
                     break label688;
                  }
               }

               try {
                  var13.ch = var5;
                  var13.token = 15;
                  continue;
               } catch (IllegalAccessException var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label688;
               }
            }

            try {
               var13.ch = var5;
               var13.token = 16;
               continue;
            } catch (IllegalAccessException var60) {
               var10000 = var60;
               var10001 = false;
            }
         }

         IllegalAccessException var100 = var10000;
         var89 = new StringBuilder();
         var89.append("set ");
         var89.append(var94.name);
         var89.append("error");
         throw new JSONException(var89.toString(), var100);
      }

      if (var13.ch == ',') {
         var6 = var13.bp + 1;
         var13.bp = var6;
         if (var6 >= var13.len) {
            var5 = 26;
         } else {
            var5 = var13.text.charAt(var6);
         }

         var13.ch = var5;
         var13.token = 16;
      } else {
         var13.nextToken();
      }

      return var15;
   }

   private boolean parseField(DefaultJSONParser var1, String var2, Object var3, Type var4, Map<String, Object> var5) {
      JSONLexer var15 = var1.lexer;
      FieldDeserializer var14 = this.getFieldDeserializer(var2);
      FieldDeserializer var13 = var14;
      int var6;
      int var7;
      int var8;
      if (var14 == null) {
         long var11 = TypeUtils.fnv_64_lower(var2);
         FieldDeserializer[] var20;
         if (this.smartMatchHashArray == null) {
            long[] var16 = new long[this.sortedFieldDeserializers.length];
            var6 = 0;

            while(true) {
               var20 = this.sortedFieldDeserializers;
               if (var6 >= var20.length) {
                  Arrays.sort(var16);
                  this.smartMatchHashArray = var16;
                  break;
               }

               var16[var6] = TypeUtils.fnv_64_lower(var20[var6].fieldInfo.name);
               ++var6;
            }
         }

         var6 = Arrays.binarySearch(this.smartMatchHashArray, var11);
         boolean var9;
         if (var6 < 0) {
            boolean var10 = var2.startsWith("is");
            var9 = var10;
            if (var10) {
               var11 = TypeUtils.fnv_64_lower(var2.substring(2));
               var6 = Arrays.binarySearch(this.smartMatchHashArray, var11);
               var9 = var10;
            }
         } else {
            var9 = false;
         }

         var13 = var14;
         if (var6 >= 0) {
            if (this.smartMatchHashArrayMapping == null) {
               int[] var23 = new int[this.smartMatchHashArray.length];
               Arrays.fill(var23, -1);
               var7 = 0;

               while(true) {
                  var20 = this.sortedFieldDeserializers;
                  if (var7 >= var20.length) {
                     this.smartMatchHashArrayMapping = var23;
                     break;
                  }

                  var8 = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv_64_lower(var20[var7].fieldInfo.name));
                  if (var8 >= 0) {
                     var23[var8] = var7;
                  }

                  ++var7;
               }
            }

            var6 = this.smartMatchHashArrayMapping[var6];
            var13 = var14;
            if (var6 != -1) {
               var14 = this.sortedFieldDeserializers[var6];
               Class var26 = var14.fieldInfo.fieldClass;
               var13 = var14;
               if (var9) {
                  var13 = var14;
                  if (var26 != Boolean.TYPE) {
                     var13 = var14;
                     if (var26 != Boolean.class) {
                        var13 = null;
                     }
                  }
               }
            }
         }
      }

      var6 = Feature.SupportNonPublicField.mask;
      Object var21 = var13;
      if (var13 == null) {
         label130: {
            if ((var1.lexer.features & var6) == 0) {
               var21 = var13;
               if ((var6 & this.beanInfo.parserFeatures) == 0) {
                  break label130;
               }
            }

            if (this.extraFieldDeserializers == null) {
               ConcurrentHashMap var27 = new ConcurrentHashMap(1, 0.75F, 1);

               for(Class var22 = this.clazz; var22 != null && var22 != Object.class; var22 = var22.getSuperclass()) {
                  Field[] var17 = var22.getDeclaredFields();
                  var7 = var17.length;

                  for(var6 = 0; var6 < var7; ++var6) {
                     Field var18 = var17[var6];
                     String var19 = var18.getName();
                     if (this.getFieldDeserializer(var19) == null) {
                        var8 = var18.getModifiers();
                        if ((var8 & 16) == 0 && (var8 & 8) == 0) {
                           var27.put(var19, var18);
                        }
                     }
                  }
               }

               this.extraFieldDeserializers = var27;
            }

            Object var28 = this.extraFieldDeserializers.get(var2);
            var21 = var13;
            if (var28 != null) {
               if (var28 instanceof FieldDeserializer) {
                  var21 = (FieldDeserializer)var28;
               } else {
                  Field var24 = (Field)var28;
                  var24.setAccessible(true);
                  FieldInfo var25 = new FieldInfo(var2, var24.getDeclaringClass(), var24.getType(), var24.getGenericType(), var24, 0, 0);
                  var21 = new DefaultFieldDeserializer(var1.config, this.clazz, var25);
                  this.extraFieldDeserializers.put(var2, var21);
               }
            }
         }
      }

      if (var21 == null) {
         this.parseExtra(var1, var3, var2);
         return false;
      } else {
         var15.nextTokenWithChar(':');
         ((FieldDeserializer)var21).parseField(var1, var3, var4, var5);
         return true;
      }
   }

   protected Object createInstance(DefaultJSONParser var1, Type var2) {
      boolean var5 = var2 instanceof Class;
      int var3 = 0;
      if (var5 && this.clazz.isInterface()) {
         Class var20 = (Class)var2;
         ClassLoader var19 = Thread.currentThread().getContextClassLoader();
         if ((var1.lexer.features & Feature.OrderedField.mask) != 0) {
            var5 = true;
         } else {
            var5 = false;
         }

         JSONObject var15 = new JSONObject(var5);
         return Proxy.newProxyInstance(var19, new Class[]{var20}, var15);
      } else if (this.beanInfo.defaultConstructor == null && this.beanInfo.factoryMethod == null) {
         return null;
      } else if (this.beanInfo.factoryMethod != null && this.beanInfo.defaultConstructorParameterSize > 0) {
         return null;
      } else {
         Exception var10000;
         label90: {
            boolean var10001;
            Object var17;
            label81: {
               Constructor var16;
               label80: {
                  try {
                     var16 = this.beanInfo.defaultConstructor;
                     if (this.beanInfo.defaultConstructorParameterSize != 0) {
                        break label80;
                     }
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label90;
                  }

                  if (var16 != null) {
                     try {
                        var17 = var16.newInstance();
                        break label81;
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label90;
                     }
                  } else {
                     try {
                        var17 = this.beanInfo.factoryMethod.invoke((Object)null);
                        break label81;
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label90;
                     }
                  }
               }

               try {
                  var17 = var16.newInstance(var1.contex.object);
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label90;
               }
            }

            if (var1 == null) {
               return var17;
            }

            int var4;
            FieldInfo[] var6;
            try {
               if ((var1.lexer.features & Feature.InitStringFieldAsEmpty.mask) == 0) {
                  return var17;
               }

               var6 = this.beanInfo.fields;
               var4 = var6.length;
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label90;
            }

            while(true) {
               if (var3 >= var4) {
                  return var17;
               }

               FieldInfo var13 = var6[var3];

               try {
                  if (var13.fieldClass == String.class) {
                     var13.set(var17, "");
                  }
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break;
               }

               ++var3;
            }
         }

         Exception var14 = var10000;
         StringBuilder var18 = new StringBuilder();
         var18.append("create instance error, class ");
         var18.append(this.clazz.getName());
         throw new JSONException(var18.toString(), var14);
      }
   }

   public Object createInstance(Map<String, Object> var1, ParserConfig var2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
      Constructor var6 = this.beanInfo.creatorConstructor;
      int var3 = 0;
      Object var5 = null;
      Object var13;
      if (var6 != null) {
         FieldInfo[] var21 = this.beanInfo.fields;
         int var4 = var21.length;

         Object[] var19;
         for(var19 = new Object[var4]; var3 < var4; ++var3) {
            FieldInfo var23 = var21[var3];
            Object var17 = var1.get(var23.name);
            Object var14 = var17;
            if (var17 == null) {
               var14 = TypeUtils.defaultValue(var23.fieldClass);
            }

            var19[var3] = var14;
         }

         var13 = var5;
         if (this.beanInfo.creatorConstructor != null) {
            try {
               var13 = this.beanInfo.creatorConstructor.newInstance(var19);
            } catch (Exception var11) {
               StringBuilder var15 = new StringBuilder();
               var15.append("create instance error, ");
               var15.append(this.beanInfo.creatorConstructor.toGenericString());
               throw new JSONException(var15.toString(), var11);
            }
         }

         return var13;
      } else {
         var5 = this.createInstance((DefaultJSONParser)null, (Type)this.clazz);
         Iterator var16 = var1.entrySet().iterator();

         while(true) {
            while(true) {
               FieldDeserializer var8;
               Map.Entry var12;
               do {
                  if (!var16.hasNext()) {
                     return var5;
                  }

                  var12 = (Map.Entry)var16.next();
                  var8 = this.getFieldDeserializer((String)var12.getKey());
               } while(var8 == null);

               var13 = var12.getValue();
               Method var7 = var8.fieldInfo.method;
               if (var7 != null) {
                  var7.invoke(var5, TypeUtils.cast(var13, var7.getGenericParameterTypes()[0], var2));
               } else {
                  Field var18 = var8.fieldInfo.field;
                  Type var9 = var8.fieldInfo.fieldType;
                  String var20 = var8.fieldInfo.format;
                  if (var20 != null && var9 == Date.class && var13 instanceof String) {
                     try {
                        SimpleDateFormat var22 = new SimpleDateFormat(var20);
                        var13 = var22.parse((String)var13);
                     } catch (ParseException var10) {
                        var13 = null;
                     }
                  } else {
                     var13 = TypeUtils.cast(var13, var9, var2);
                  }

                  var18.set(var5, var13);
               }
            }
         }
      }
   }

   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      return this.deserialze(var1, var2, var3, (Object)null);
   }

   protected FieldDeserializer getFieldDeserializer(String var1) {
      if (var1 == null) {
         return null;
      } else {
         boolean var6 = this.beanInfo.ordered;
         int var2 = 0;
         int var3 = 0;
         if (var6) {
            var2 = var3;

            while(true) {
               FieldDeserializer[] var8 = this.sortedFieldDeserializers;
               if (var2 >= var8.length) {
                  return null;
               }

               FieldDeserializer var9 = var8[var2];
               if (var9.fieldInfo.name.equalsIgnoreCase(var1)) {
                  return var9;
               }

               ++var2;
            }
         } else {
            var3 = this.sortedFieldDeserializers.length - 1;

            while(var2 <= var3) {
               int var5 = var2 + var3 >>> 1;
               int var4 = this.sortedFieldDeserializers[var5].fieldInfo.name.compareTo(var1);
               if (var4 < 0) {
                  var2 = var5 + 1;
               } else {
                  if (var4 <= 0) {
                     return this.sortedFieldDeserializers[var5];
                  }

                  var3 = var5 - 1;
               }
            }

            Map var7 = this.alterNameFieldDeserializers;
            if (var7 != null) {
               return (FieldDeserializer)var7.get(var1);
            } else {
               return null;
            }
         }
      }
   }

   protected FieldDeserializer getFieldDeserializerByHash(long var1) {
      int var3 = 0;

      while(true) {
         FieldDeserializer[] var4 = this.sortedFieldDeserializers;
         if (var3 >= var4.length) {
            return null;
         }

         FieldDeserializer var5 = var4[var3];
         if (var5.fieldInfo.nameHashCode == var1) {
            return var5;
         }

         ++var3;
      }
   }

   protected JavaBeanDeserializer getSeeAlso(ParserConfig var1, JavaBeanInfo var2, String var3) {
      if (var2.jsonType == null) {
         return null;
      } else {
         Class[] var8 = var2.jsonType.seeAlso();
         int var5 = var8.length;

         for(int var4 = 0; var4 < var5; ++var4) {
            ObjectDeserializer var6 = var1.getDeserializer(var8[var4]);
            if (var6 instanceof JavaBeanDeserializer) {
               JavaBeanDeserializer var7 = (JavaBeanDeserializer)var6;
               JavaBeanInfo var9 = var7.beanInfo;
               if (var9.typeName.equals(var3)) {
                  return var7;
               }

               JavaBeanDeserializer var10 = this.getSeeAlso(var1, var9, var3);
               if (var10 != null) {
                  return var10;
               }
            }
         }

         return null;
      }
   }

   void parseExtra(DefaultJSONParser var1, Object var2, String var3) {
      JSONLexer var4 = var1.lexer;
      if ((var1.lexer.features & Feature.IgnoreNotMatch.mask) == 0) {
         StringBuilder var9 = new StringBuilder();
         var9.append("setter not found, class ");
         var9.append(this.clazz.getName());
         var9.append(", property ");
         var9.append(var3);
         throw new JSONException(var9.toString());
      } else {
         var4.nextTokenWithChar(':');
         Type var10 = null;
         Object var5 = null;
         List var6 = var1.extraTypeProviders;
         if (var6 != null) {
            Iterator var12 = var6.iterator();

            for(var10 = (Type)var5; var12.hasNext(); var10 = ((ExtraTypeProvider)var12.next()).getExtraType(var2, var3)) {
            }
         }

         Object var11;
         if (var10 == null) {
            var11 = var1.parse();
         } else {
            var11 = var1.parseObject(var10);
         }

         if (var2 instanceof ExtraProcessable) {
            ((ExtraProcessable)var2).processExtra(var3, var11);
         } else {
            List var7 = var1.extraProcessors;
            if (var7 != null) {
               Iterator var8 = var7.iterator();

               while(var8.hasNext()) {
                  ((ExtraProcessor)var8.next()).processExtra(var2, var3, var11);
               }
            }

         }
      }
   }
}
