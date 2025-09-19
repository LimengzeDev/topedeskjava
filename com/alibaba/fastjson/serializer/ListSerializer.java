package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.IdentityHashMap;
import java.util.List;

public final class ListSerializer implements ObjectSerializer {
   public final void write(JSONSerializer var1, Object var2, Object var3, Type var4) throws IOException {
      SerializeWriter var13 = var1.out;
      int var6 = var13.features;
      int var5 = SerializerFeature.WriteClassName.mask;
      byte var8 = 1;
      boolean var1012;
      if ((var6 & var5) != 0) {
         var1012 = true;
      } else {
         var1012 = false;
      }

      Type var12 = null;
      if (var1012) {
         var12 = TypeUtils.getCollectionItemType(var4);
      }

      if (var2 == null) {
         if ((var13.features & SerializerFeature.WriteNullListAsEmpty.mask) != 0) {
            var13.write("[]");
         } else {
            var13.writeNull();
         }

      } else {
         List var14 = (List)var2;
         var6 = var14.size();
         if (var6 == 0) {
            var13.append("[]");
         } else {
            SerialContext var1011 = var1.context;
            if ((var13.features & SerializerFeature.DisableCircularReferenceDetect.mask) == 0) {
               var1.context = new SerialContext(var1011, var2, var3, 0);
               if (var1.references == null) {
                  var1.references = new IdentityHashMap();
               }

               var1.references.put(var2, var1.context);
            }

            Throwable var10000;
            label8987: {
               boolean var10001;
               label8999: {
                  try {
                     if ((var13.features & SerializerFeature.PrettyFormat.mask) != 0) {
                        var13.write(91);
                        var1.incrementIndent();
                        break label8999;
                     }
                  } catch (Throwable var1009) {
                     var10000 = var1009;
                     var10001 = false;
                     break label8987;
                  }

                  int var7;
                  try {
                     var7 = var13.count + 1;
                  } catch (Throwable var1008) {
                     var10000 = var1008;
                     var10001 = false;
                     break label8987;
                  }

                  var6 = var7;

                  label8964: {
                     label8989: {
                        try {
                           if (var7 <= var13.buf.length) {
                              break label8964;
                           }

                           if (var13.writer == null) {
                              var13.expandCapacity(var7);
                              break label8989;
                           }
                        } catch (Throwable var1007) {
                           var10000 = var1007;
                           var10001 = false;
                           break label8987;
                        }

                        try {
                           var13.flush();
                        } catch (Throwable var1006) {
                           var10000 = var1006;
                           var10001 = false;
                           break label8987;
                        }

                        var6 = 1;
                        break label8964;
                     }

                     var6 = var7;
                  }

                  try {
                     var13.buf[var13.count] = '[';
                     var13.count = var6;
                  } catch (Throwable var1005) {
                     var10000 = var1005;
                     var10001 = false;
                     break label8987;
                  }

                  var6 = 0;

                  while(true) {
                     Object var15;
                     try {
                        if (var6 >= var14.size()) {
                           break;
                        }

                        var15 = var14.get(var6);
                     } catch (Throwable var1001) {
                        var10000 = var1001;
                        var10001 = false;
                        break label8987;
                     }

                     if (var6 != 0) {
                        int var9;
                        try {
                           var9 = var13.count + 1;
                        } catch (Throwable var1000) {
                           var10000 = var1000;
                           var10001 = false;
                           break label8987;
                        }

                        var7 = var9;

                        label8940: {
                           label8993: {
                              try {
                                 if (var9 <= var13.buf.length) {
                                    break label8940;
                                 }

                                 if (var13.writer == null) {
                                    var13.expandCapacity(var9);
                                    break label8993;
                                 }
                              } catch (Throwable var1004) {
                                 var10000 = var1004;
                                 var10001 = false;
                                 break label8987;
                              }

                              try {
                                 var13.flush();
                              } catch (Throwable var999) {
                                 var10000 = var999;
                                 var10001 = false;
                                 break label8987;
                              }

                              var7 = 1;
                              break label8940;
                           }

                           var7 = var9;
                        }

                        try {
                           var13.buf[var13.count] = ',';
                           var13.count = var7;
                        } catch (Throwable var998) {
                           var10000 = var998;
                           var10001 = false;
                           break label8987;
                        }
                     }

                     if (var15 == null) {
                        try {
                           var13.append("null");
                        } catch (Throwable var997) {
                           var10000 = var997;
                           var10001 = false;
                           break label8987;
                        }
                     } else {
                        Class var16;
                        try {
                           var16 = var15.getClass();
                        } catch (Throwable var996) {
                           var10000 = var996;
                           var10001 = false;
                           break label8987;
                        }

                        if (var16 == Integer.class) {
                           try {
                              var13.writeInt((Integer)var15);
                           } catch (Throwable var995) {
                              var10000 = var995;
                              var10001 = false;
                              break label8987;
                           }
                        } else if (var16 == Long.class) {
                           long var10;
                           try {
                              var10 = (Long)var15;
                           } catch (Throwable var994) {
                              var10000 = var994;
                              var10001 = false;
                              break label8987;
                           }

                           if (var1012) {
                              try {
                                 var13.writeLong(var10);
                                 var13.write(76);
                              } catch (Throwable var993) {
                                 var10000 = var993;
                                 var10001 = false;
                                 break label8987;
                              }
                           } else {
                              try {
                                 var13.writeLong(var10);
                              } catch (Throwable var992) {
                                 var10000 = var992;
                                 var10001 = false;
                                 break label8987;
                              }
                           }
                        } else if (var16 == String.class) {
                           label8924: {
                              String var1013;
                              try {
                                 var1013 = (String)var15;
                                 if ((var13.features & SerializerFeature.UseSingleQuotes.mask) != 0) {
                                    var13.writeStringWithSingleQuote(var1013);
                                    break label8924;
                                 }
                              } catch (Throwable var1003) {
                                 var10000 = var1003;
                                 var10001 = false;
                                 break label8987;
                              }

                              try {
                                 var13.writeStringWithDoubleQuote(var1013, '\u0000', true);
                              } catch (Throwable var991) {
                                 var10000 = var991;
                                 var10001 = false;
                                 break label8987;
                              }
                           }
                        } else {
                           label8995: {
                              try {
                                 if ((var13.features & SerializerFeature.DisableCircularReferenceDetect.mask) == 0) {
                                    SerialContext var1015 = new SerialContext(var1011, var2, var3, 0);
                                    var1.context = var1015;
                                 }
                              } catch (Throwable var990) {
                                 var10000 = var990;
                                 var10001 = false;
                                 break label8987;
                              }

                              try {
                                 if (var1.references != null && var1.references.containsKey(var15)) {
                                    var1.writeReference(var15);
                                    break label8995;
                                 }
                              } catch (Throwable var1002) {
                                 var10000 = var1002;
                                 var10001 = false;
                                 break label8987;
                              }

                              try {
                                 var1.config.get(var15.getClass()).write(var1, var15, var6, var12);
                              } catch (Throwable var989) {
                                 var10000 = var989;
                                 var10001 = false;
                                 break label8987;
                              }
                           }
                        }
                     }

                     ++var6;
                  }

                  label8996: {
                     try {
                        var5 = var13.count + 1;
                        if (var5 <= var13.buf.length) {
                           break label8996;
                        }

                        if (var13.writer == null) {
                           var13.expandCapacity(var5);
                           break label8996;
                        }
                     } catch (Throwable var988) {
                        var10000 = var988;
                        var10001 = false;
                        break label8987;
                     }

                     try {
                        var13.flush();
                     } catch (Throwable var987) {
                        var10000 = var987;
                        var10001 = false;
                        break label8987;
                     }

                     var5 = var8;
                  }

                  try {
                     var13.buf[var13.count] = ']';
                     var13.count = var5;
                  } catch (Throwable var986) {
                     var10000 = var986;
                     var10001 = false;
                     break label8987;
                  }

                  var1.context = var1011;
                  return;
               }

               for(var5 = 0; var5 < var6; ++var5) {
                  Object var1016;
                  try {
                     var1016 = var14.get(var5);
                  } catch (Throwable var984) {
                     var10000 = var984;
                     var10001 = false;
                     break label8987;
                  }

                  if (var5 != 0) {
                     try {
                        var13.write(44);
                     } catch (Throwable var983) {
                        var10000 = var983;
                        var10001 = false;
                        break label8987;
                     }
                  }

                  try {
                     var1.println();
                  } catch (Throwable var982) {
                     var10000 = var982;
                     var10001 = false;
                     break label8987;
                  }

                  if (var1016 != null) {
                     try {
                        if (var1.references != null && var1.references.containsKey(var1016)) {
                           var1.writeReference(var1016);
                           continue;
                        }
                     } catch (Throwable var985) {
                        var10000 = var985;
                        var10001 = false;
                        break label8987;
                     }

                     try {
                        ObjectSerializer var1014 = var1.config.get(var1016.getClass());
                        SerialContext var17 = new SerialContext(var1011, var2, var3, 0);
                        var1.context = var17;
                        var1014.write(var1, var1016, var5, var12);
                     } catch (Throwable var981) {
                        var10000 = var981;
                        var10001 = false;
                        break label8987;
                     }
                  } else {
                     try {
                        var1.out.writeNull();
                     } catch (Throwable var980) {
                        var10000 = var980;
                        var10001 = false;
                        break label8987;
                     }
                  }
               }

               try {
                  var1.decrementIdent();
                  var1.println();
                  var13.write(93);
               } catch (Throwable var979) {
                  var10000 = var979;
                  var10001 = false;
                  break label8987;
               }

               var1.context = var1011;
               return;
            }

            Throwable var1010 = var10000;
            var1.context = var1011;
            throw var1010;
         }
      }
   }
}
