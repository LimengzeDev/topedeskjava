package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.FieldTypeResolver;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.serializer.IntegerCodec;
import com.alibaba.fastjson.serializer.StringCodec;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.Closeable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public class DefaultJSONParser implements Closeable {
   public static final int NONE = 0;
   public static final int NeedToResolve = 1;
   public static final int TypeNameRedirect = 2;
   public ParserConfig config;
   protected ParseContext contex;
   private ParseContext[] contextArray;
   private int contextArrayIndex;
   private DateFormat dateFormat;
   private String dateFormatPattern;
   protected List<ExtraProcessor> extraProcessors;
   protected List<ExtraTypeProvider> extraTypeProviders;
   public FieldTypeResolver fieldTypeResolver;
   public final JSONLexer lexer;
   public int resolveStatus;
   private List<ResolveTask> resolveTaskList;
   public final SymbolTable symbolTable;

   public DefaultJSONParser(JSONLexer var1) {
      this(var1, ParserConfig.global);
   }

   public DefaultJSONParser(JSONLexer var1, ParserConfig var2) {
      this.dateFormatPattern = JSON.DEFFAULT_DATE_FORMAT;
      this.contextArrayIndex = 0;
      this.resolveStatus = 0;
      this.extraTypeProviders = null;
      this.extraProcessors = null;
      this.fieldTypeResolver = null;
      this.lexer = var1;
      this.config = var2;
      this.symbolTable = var2.symbolTable;
      int var4 = var1.ch;
      char var3 = 26;
      if (var4 == 123) {
         var4 = var1.bp + 1;
         var1.bp = var4;
         if (var4 < var1.len) {
            var3 = var1.text.charAt(var4);
         }

         var1.ch = var3;
         var1.token = 12;
      } else if (var1.ch == '[') {
         var4 = var1.bp + 1;
         var1.bp = var4;
         if (var4 < var1.len) {
            var3 = var1.text.charAt(var4);
         }

         var1.ch = var3;
         var1.token = 14;
      } else {
         var1.nextToken();
      }

   }

   public DefaultJSONParser(String var1) {
      this(var1, ParserConfig.global, JSON.DEFAULT_PARSER_FEATURE);
   }

   public DefaultJSONParser(String var1, ParserConfig var2) {
      this(new JSONLexer(var1, JSON.DEFAULT_PARSER_FEATURE), var2);
   }

   public DefaultJSONParser(String var1, ParserConfig var2, int var3) {
      this(new JSONLexer(var1, var3), var2);
   }

   public DefaultJSONParser(char[] var1, int var2, ParserConfig var3, int var4) {
      this(new JSONLexer(var1, var2, var4), var3);
   }

   public final void accept(int var1) {
      if (this.lexer.token == var1) {
         this.lexer.nextToken();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("syntax error, expect ");
         var2.append(JSONToken.name(var1));
         var2.append(", actual ");
         var2.append(JSONToken.name(this.lexer.token));
         throw new JSONException(var2.toString());
      }
   }

   protected void addResolveTask(ResolveTask var1) {
      if (this.resolveTaskList == null) {
         this.resolveTaskList = new ArrayList(2);
      }

      this.resolveTaskList.add(var1);
   }

   protected void checkListResolve(Collection var1) {
      ResolveTask var2;
      if (var1 instanceof List) {
         var2 = this.getLastResolveTask();
         var2.fieldDeserializer = new ResolveFieldDeserializer(this, (List)var1, var1.size() - 1);
         var2.ownerContext = this.contex;
         this.resolveStatus = 0;
      } else {
         var2 = this.getLastResolveTask();
         var2.fieldDeserializer = new ResolveFieldDeserializer(var1);
         var2.ownerContext = this.contex;
         this.resolveStatus = 0;
      }

   }

   protected void checkMapResolve(Map var1, Object var2) {
      ResolveFieldDeserializer var4 = new ResolveFieldDeserializer(var1, var2);
      ResolveTask var3 = this.getLastResolveTask();
      var3.fieldDeserializer = var4;
      var3.ownerContext = this.contex;
      this.resolveStatus = 0;
   }

   public void close() {
      // $FF: Couldn't be decompiled
   }

   public void config(Feature var1, boolean var2) {
      this.lexer.config(var1, var2);
   }

   public String getDateFomartPattern() {
      return this.dateFormatPattern;
   }

   public DateFormat getDateFormat() {
      if (this.dateFormat == null) {
         SimpleDateFormat var1 = new SimpleDateFormat(this.dateFormatPattern, this.lexer.locale);
         this.dateFormat = var1;
         var1.setTimeZone(this.lexer.timeZone);
      }

      return this.dateFormat;
   }

   public List<ExtraProcessor> getExtraProcessors() {
      if (this.extraProcessors == null) {
         this.extraProcessors = new ArrayList(2);
      }

      return this.extraProcessors;
   }

   public List<ExtraTypeProvider> getExtraTypeProviders() {
      if (this.extraTypeProviders == null) {
         this.extraTypeProviders = new ArrayList(2);
      }

      return this.extraTypeProviders;
   }

   protected ResolveTask getLastResolveTask() {
      List var1 = this.resolveTaskList;
      return (ResolveTask)var1.get(var1.size() - 1);
   }

   public void handleResovleTask(Object var1) {
      List var9 = this.resolveTaskList;
      if (var9 != null) {
         int var4 = var9.size();

         for(int var2 = 0; var2 < var4; ++var2) {
            ResolveTask var6 = (ResolveTask)this.resolveTaskList.get(var2);
            FieldDeserializer var7 = var6.fieldDeserializer;
            if (var7 != null) {
               ParseContext var5 = var6.ownerContext;
               var1 = null;
               Object var10;
               if (var5 != null) {
                  var10 = var6.ownerContext.object;
               } else {
                  var10 = null;
               }

               String var8 = var6.referenceValue;
               Object var11;
               if (var8.startsWith("$")) {
                  int var3 = 0;

                  while(true) {
                     var11 = var1;
                     if (var3 >= this.contextArrayIndex) {
                        break;
                     }

                     if (var8.equals(this.contextArray[var3].toString())) {
                        var1 = this.contextArray[var3].object;
                     }

                     ++var3;
                  }
               } else {
                  var11 = var6.context.object;
               }

               var7.setValue(var10, var11);
            }
         }

      }
   }

   public Object parse() {
      return this.parse((Object)null);
   }

   public Object parse(Object var1) {
      int var2 = this.lexer.token;
      Number var9;
      if (var2 == 2) {
         var9 = this.lexer.integerValue();
         this.lexer.nextToken();
         return var9;
      } else {
         boolean var3 = true;
         if (var2 != 3) {
            if (var2 != 4) {
               if (var2 != 12) {
                  if (var2 != 14) {
                     StringBuilder var11;
                     switch (var2) {
                        case 6:
                           this.lexer.nextToken(16);
                           return Boolean.TRUE;
                        case 7:
                           this.lexer.nextToken(16);
                           return Boolean.FALSE;
                        case 9:
                           this.lexer.nextToken(18);
                           if (this.lexer.token == 18) {
                              this.lexer.nextToken(10);
                              this.accept(10);
                              long var4 = this.lexer.integerValue().longValue();
                              this.accept(2);
                              this.accept(11);
                              return new Date(var4);
                           }

                           var11 = new StringBuilder();
                           var11.append("syntax error, ");
                           var11.append(this.lexer.info());
                           throw new JSONException(var11.toString());
                        default:
                           switch (var2) {
                              case 20:
                                 if (this.lexer.isBlankInput()) {
                                    return null;
                                 }

                                 var11 = new StringBuilder();
                                 var11.append("syntax error, ");
                                 var11.append(this.lexer.info());
                                 throw new JSONException(var11.toString());
                              case 21:
                                 this.lexer.nextToken();
                                 HashSet var16 = new HashSet();
                                 this.parseArray((Collection)var16, (Object)var1);
                                 return var16;
                              case 22:
                                 this.lexer.nextToken();
                                 TreeSet var15 = new TreeSet();
                                 this.parseArray((Collection)var15, (Object)var1);
                                 return var15;
                              case 23:
                                 break;
                              default:
                                 var11 = new StringBuilder();
                                 var11.append("syntax error, ");
                                 var11.append(this.lexer.info());
                                 throw new JSONException(var11.toString());
                           }
                        case 8:
                           this.lexer.nextToken();
                           return null;
                     }
                  } else {
                     JSONArray var14 = new JSONArray();
                     this.parseArray((Collection)var14, (Object)var1);
                     return var14;
                  }
               } else {
                  JSONObject var13;
                  if ((this.lexer.features & Feature.OrderedField.mask) != 0) {
                     var13 = new JSONObject(new LinkedHashMap());
                  } else {
                     var13 = new JSONObject();
                  }

                  return this.parseObject((Map)var13, var1);
               }
            } else {
               String var6 = this.lexer.stringVal();
               this.lexer.nextToken(16);
               if ((this.lexer.features & Feature.AllowISO8601DateFormat.mask) != 0) {
                  JSONLexer var10 = new JSONLexer(var6);

                  Date var12;
                  try {
                     if (!var10.scanISO8601DateIfMatch(true)) {
                        return var6;
                     }

                     var12 = var10.calendar.getTime();
                  } finally {
                     var10.close();
                  }

                  return var12;
               } else {
                  return var6;
               }
            }
         } else {
            if ((this.lexer.features & Feature.UseBigDecimal.mask) == 0) {
               var3 = false;
            }

            var9 = this.lexer.decimalValue(var3);
            this.lexer.nextToken();
            return var9;
         }
      }
   }

   public <T> List<T> parseArray(Class<T> var1) {
      ArrayList var2 = new ArrayList();
      this.parseArray((Class)var1, (Collection)var2);
      return var2;
   }

   public void parseArray(Class<?> var1, Collection var2) {
      this.parseArray((Type)var1, (Collection)var2);
   }

   public void parseArray(Type var1, Collection var2) {
      this.parseArray(var1, var2, (Object)null);
   }

   public void parseArray(Type var1, Collection var2, Object var3) {
      if (this.lexer.token == 21 || this.lexer.token == 22) {
         this.lexer.nextToken();
      }

      if (this.lexer.token != 14) {
         StringBuilder var167 = new StringBuilder();
         var167.append("exepct '[', but ");
         var167.append(JSONToken.name(this.lexer.token));
         var167.append(", ");
         var167.append(this.lexer.info());
         throw new JSONException(var167.toString());
      } else {
         Object var6;
         if (Integer.TYPE == var1) {
            var6 = IntegerCodec.instance;
            this.lexer.nextToken(2);
         } else if (String.class == var1) {
            var6 = StringCodec.instance;
            this.lexer.nextToken(4);
         } else {
            var6 = this.config.getDeserializer(var1);
            this.lexer.nextToken(12);
         }

         ParseContext var8 = this.contex;
         if (!this.lexer.disableCircularReferenceDetect) {
            this.setContext(this.contex, var2, var3);
         }

         int var4 = 0;

         Throwable var10000;
         label1718:
         while(true) {
            boolean var10001;
            while(true) {
               try {
                  if (this.lexer.token != 16) {
                     break;
                  }

                  this.lexer.nextToken();
               } catch (Throwable var165) {
                  var10000 = var165;
                  var10001 = false;
                  break label1718;
               }
            }

            int var5;
            try {
               var5 = this.lexer.token;
            } catch (Throwable var164) {
               var10000 = var164;
               var10001 = false;
               break;
            }

            if (var5 == 15) {
               this.contex = var8;
               this.lexer.nextToken(16);
               return;
            }

            Class var9;
            try {
               var9 = Integer.TYPE;
            } catch (Throwable var163) {
               var10000 = var163;
               var10001 = false;
               break;
            }

            Object var7 = null;
            String var168 = null;
            if (var9 == var1) {
               try {
                  var2.add(IntegerCodec.instance.deserialze(this, (Type)null, (Object)null));
               } catch (Throwable var160) {
                  var10000 = var160;
                  var10001 = false;
                  break;
               }
            } else if (String.class == var1) {
               label1733: {
                  try {
                     if (this.lexer.token == 4) {
                        var168 = this.lexer.stringVal();
                        this.lexer.nextToken(16);
                        break label1733;
                     }
                  } catch (Throwable var161) {
                     var10000 = var161;
                     var10001 = false;
                     break;
                  }

                  try {
                     var7 = this.parse();
                  } catch (Throwable var159) {
                     var10000 = var159;
                     var10001 = false;
                     break;
                  }

                  if (var7 != null) {
                     try {
                        var168 = var7.toString();
                     } catch (Throwable var158) {
                        var10000 = var158;
                        var10001 = false;
                        break;
                     }
                  }
               }

               try {
                  var2.add(var168);
               } catch (Throwable var157) {
                  var10000 = var157;
                  var10001 = false;
                  break;
               }
            } else {
               label1698: {
                  label1697: {
                     try {
                        if (this.lexer.token == 8) {
                           this.lexer.nextToken();
                           break label1697;
                        }
                     } catch (Throwable var162) {
                        var10000 = var162;
                        var10001 = false;
                        break;
                     }

                     try {
                        var3 = ((ObjectDeserializer)var6).deserialze(this, var1, var4);
                        break label1698;
                     } catch (Throwable var156) {
                        var10000 = var156;
                        var10001 = false;
                        break;
                     }
                  }

                  var3 = var7;
               }

               try {
                  var2.add(var3);
                  if (this.resolveStatus == 1) {
                     this.checkListResolve(var2);
                  }
               } catch (Throwable var155) {
                  var10000 = var155;
                  var10001 = false;
                  break;
               }
            }

            try {
               if (this.lexer.token == 16) {
                  this.lexer.nextToken();
               }
            } catch (Throwable var154) {
               var10000 = var154;
               var10001 = false;
               break;
            }

            ++var4;
         }

         Throwable var166 = var10000;
         this.contex = var8;
         throw var166;
      }
   }

   public final void parseArray(Collection var1) {
      this.parseArray((Collection)var1, (Object)null);
   }

   public final void parseArray(Collection var1, Object var2) {
      int var4;
      int var5;
      label19237: {
         var5 = this.lexer.token;
         if (var5 != 21) {
            var4 = var5;
            if (var5 != 22) {
               break label19237;
            }
         }

         this.lexer.nextToken();
         var4 = this.lexer.token;
      }

      if (var4 != 14) {
         StringBuilder var2269 = new StringBuilder();
         var2269.append("syntax error, expect [, actual ");
         var2269.append(JSONToken.name(var4));
         var2269.append(", pos ");
         var2269.append(this.lexer.pos);
         throw new JSONException(var2269.toString());
      } else {
         boolean var7 = this.lexer.disableCircularReferenceDetect;
         ParseContext var9 = this.contex;
         if (!var7) {
            this.setContext(var9, var1, var2);
         }

         Throwable var10000;
         label19240: {
            boolean var10001;
            char var2272;
            try {
               var2272 = this.lexer.ch;
            } catch (Throwable var2266) {
               var10000 = var2266;
               var10001 = false;
               break label19240;
            }

            char var3;
            JSONLexer var2270;
            boolean var2274;
            label19262: {
               if (var2272 != '"') {
                  if (var2272 == ']') {
                     try {
                        this.lexer.next();
                        this.lexer.nextToken(16);
                     } catch (Throwable var2220) {
                        var10000 = var2220;
                        var10001 = false;
                        break label19240;
                     }

                     if (!var7) {
                        this.contex = var9;
                     }

                     return;
                  }

                  if (var2272 == '{') {
                     label19212: {
                        label19211: {
                           try {
                              var2270 = this.lexer;
                              var4 = var2270.bp + 1;
                              var2270.bp = var4;
                              var2270 = this.lexer;
                              if (var4 >= var2270.len) {
                                 break label19211;
                              }
                           } catch (Throwable var2264) {
                              var10000 = var2264;
                              var10001 = false;
                              break label19240;
                           }

                           try {
                              var3 = this.lexer.text.charAt(var4);
                              break label19212;
                           } catch (Throwable var2263) {
                              var10000 = var2263;
                              var10001 = false;
                              break label19240;
                           }
                        }

                        var3 = 26;
                     }

                     try {
                        var2270.ch = var3;
                        this.lexer.token = 12;
                     } catch (Throwable var2262) {
                        var10000 = var2262;
                        var10001 = false;
                        break label19240;
                     }
                  } else {
                     try {
                        this.lexer.nextToken(12);
                     } catch (Throwable var2261) {
                        var10000 = var2261;
                        var10001 = false;
                        break label19240;
                     }
                  }
               } else {
                  label19222: {
                     try {
                        if ((this.lexer.features & Feature.AllowISO8601DateFormat.mask) != 0) {
                           break label19222;
                        }
                     } catch (Throwable var2265) {
                        var10000 = var2265;
                        var10001 = false;
                        break label19240;
                     }

                     var2274 = true;
                     break label19262;
                  }

                  try {
                     this.lexer.nextToken(4);
                  } catch (Throwable var2260) {
                     var10000 = var2260;
                     var10001 = false;
                     break label19240;
                  }
               }

               var2274 = false;
            }

            int var6 = 0;

            label19198:
            while(true) {
               boolean var2275;
               label19195: {
                  label19244: {
                     var2275 = var2274;
                     if (var2274) {
                        label19245: {
                           var2275 = var2274;

                           String var2271;
                           try {
                              if (this.lexer.ch != '"') {
                                 break label19245;
                              }

                              var2271 = this.lexer.scanStringValue('"');
                              var2272 = this.lexer.ch;
                           } catch (Throwable var2259) {
                              var10000 = var2259;
                              var10001 = false;
                              break;
                           }

                           JSONLexer var8;
                           if (var2272 == ',') {
                              label19184: {
                                 label19183: {
                                    try {
                                       var8 = this.lexer;
                                       var4 = var8.bp + 1;
                                       var8.bp = var4;
                                       var8 = this.lexer;
                                       if (var4 >= var8.len) {
                                          break label19183;
                                       }
                                    } catch (Throwable var2258) {
                                       var10000 = var2258;
                                       var10001 = false;
                                       break;
                                    }

                                    try {
                                       var3 = this.lexer.text.charAt(var4);
                                       break label19184;
                                    } catch (Throwable var2250) {
                                       var10000 = var2250;
                                       var10001 = false;
                                       break;
                                    }
                                 }

                                 var3 = 26;
                              }

                              try {
                                 var8.ch = var3;
                                 var1.add(var2271);
                                 if (this.resolveStatus == 1) {
                                    this.checkListResolve(var1);
                                 }
                              } catch (Throwable var2249) {
                                 var10000 = var2249;
                                 var10001 = false;
                                 break;
                              }

                              if (var3 == '"') {
                                 break label19244;
                              }

                              try {
                                 this.lexer.nextToken();
                              } catch (Throwable var2230) {
                                 var10000 = var2230;
                                 var10001 = false;
                                 break;
                              }

                              var2275 = false;
                           } else {
                              if (var2272 == ']') {
                                 label19053: {
                                    label19052: {
                                       try {
                                          var8 = this.lexer;
                                          var4 = var8.bp + 1;
                                          var8.bp = var4;
                                          var8 = this.lexer;
                                          if (var4 < var8.len) {
                                             break label19052;
                                          }
                                       } catch (Throwable var2224) {
                                          var10000 = var2224;
                                          var10001 = false;
                                          break;
                                       }

                                       var3 = 26;
                                       break label19053;
                                    }

                                    try {
                                       var3 = this.lexer.text.charAt(var4);
                                    } catch (Throwable var2223) {
                                       var10000 = var2223;
                                       var10001 = false;
                                       break;
                                    }
                                 }

                                 try {
                                    var8.ch = var3;
                                    var1.add(var2271);
                                    if (this.resolveStatus == 1) {
                                       this.checkListResolve(var1);
                                    }
                                 } catch (Throwable var2222) {
                                    var10000 = var2222;
                                    var10001 = false;
                                    break;
                                 }

                                 try {
                                    this.lexer.nextToken(16);
                                 } catch (Throwable var2221) {
                                    var10000 = var2221;
                                    var10001 = false;
                                    break;
                                 }

                                 if (!var7) {
                                    this.contex = var9;
                                 }

                                 return;
                              }

                              try {
                                 this.lexer.nextToken();
                              } catch (Throwable var2229) {
                                 var10000 = var2229;
                                 var10001 = false;
                                 break;
                              }

                              var2275 = var2274;
                           }
                        }
                     }

                     try {
                        var5 = this.lexer.token;
                     } catch (Throwable var2228) {
                        var10000 = var2228;
                        var10001 = false;
                        break;
                     }

                     while(var5 == 16) {
                        try {
                           this.lexer.nextToken();
                           var5 = this.lexer.token;
                        } catch (Throwable var2227) {
                           var10000 = var2227;
                           var10001 = false;
                           break label19198;
                        }
                     }

                     var2 = null;
                     if (var5 != 2) {
                        if (var5 != 3) {
                           if (var5 != 4) {
                              if (var5 != 6) {
                                 if (var5 == 7) {
                                    try {
                                       var2 = Boolean.FALSE;
                                       this.lexer.nextToken(16);
                                    } catch (Throwable var2242) {
                                       var10000 = var2242;
                                       var10001 = false;
                                       break;
                                    }
                                 } else if (var5 != 8) {
                                    if (var5 != 12) {
                                       if (var5 == 20) {
                                          try {
                                             JSONException var2267 = new JSONException("unclosed jsonArray");
                                             throw var2267;
                                          } catch (Throwable var2226) {
                                             var10000 = var2226;
                                             var10001 = false;
                                             break;
                                          }
                                       }

                                       if (var5 != 23) {
                                          if (var5 != 14) {
                                             if (var5 == 15) {
                                                try {
                                                   this.lexer.nextToken(16);
                                                } catch (Throwable var2225) {
                                                   var10000 = var2225;
                                                   var10001 = false;
                                                   break;
                                                }

                                                if (!var7) {
                                                   this.contex = var9;
                                                }

                                                return;
                                             }

                                             try {
                                                var2 = this.parse();
                                             } catch (Throwable var2248) {
                                                var10000 = var2248;
                                                var10001 = false;
                                                break;
                                             }
                                          } else {
                                             try {
                                                var2 = new JSONArray();
                                                this.parseArray((Collection)var2, (Object)var6);
                                             } catch (Throwable var2247) {
                                                var10000 = var2247;
                                                var10001 = false;
                                                break;
                                             }
                                          }
                                       } else {
                                          try {
                                             this.lexer.nextToken(4);
                                          } catch (Throwable var2246) {
                                             var10000 = var2246;
                                             var10001 = false;
                                             break;
                                          }
                                       }
                                    } else {
                                       JSONObject var2273;
                                       label19263: {
                                          try {
                                             if ((this.lexer.features & Feature.OrderedField.mask) != 0) {
                                                LinkedHashMap var2278 = new LinkedHashMap();
                                                var2273 = new JSONObject(var2278);
                                                break label19263;
                                             }
                                          } catch (Throwable var2256) {
                                             var10000 = var2256;
                                             var10001 = false;
                                             break;
                                          }

                                          try {
                                             var2273 = new JSONObject();
                                          } catch (Throwable var2245) {
                                             var10000 = var2245;
                                             var10001 = false;
                                             break;
                                          }
                                       }

                                       try {
                                          var2 = this.parseObject((Map)var2273, var6);
                                       } catch (Throwable var2244) {
                                          var10000 = var2244;
                                          var10001 = false;
                                          break;
                                       }
                                    }
                                 } else {
                                    try {
                                       this.lexer.nextToken(4);
                                    } catch (Throwable var2243) {
                                       var10000 = var2243;
                                       var10001 = false;
                                       break;
                                    }
                                 }
                              } else {
                                 try {
                                    var2 = Boolean.TRUE;
                                    this.lexer.nextToken(16);
                                 } catch (Throwable var2241) {
                                    var10000 = var2241;
                                    var10001 = false;
                                    break;
                                 }
                              }
                           } else {
                              label19258: {
                                 String var2277;
                                 try {
                                    var2277 = this.lexer.stringVal();
                                    this.lexer.nextToken(16);
                                 } catch (Throwable var2240) {
                                    var10000 = var2240;
                                    var10001 = false;
                                    break;
                                 }

                                 var2 = var2277;

                                 JSONLexer var10;
                                 try {
                                    if ((this.lexer.features & Feature.AllowISO8601DateFormat.mask) == 0) {
                                       break label19258;
                                    }

                                    var10 = new JSONLexer(var2277);
                                 } catch (Throwable var2255) {
                                    var10000 = var2255;
                                    var10001 = false;
                                    break;
                                 }

                                 var2 = var2277;

                                 try {
                                    if (var10.scanISO8601DateIfMatch(true)) {
                                       var2 = var10.calendar.getTime();
                                    }
                                 } catch (Throwable var2257) {
                                    var10000 = var2257;
                                    var10001 = false;
                                    break;
                                 }

                                 try {
                                    var10.close();
                                 } catch (Throwable var2239) {
                                    var10000 = var2239;
                                    var10001 = false;
                                    break;
                                 }
                              }
                           }
                        } else {
                           label19136: {
                              try {
                                 if ((this.lexer.features & Feature.UseBigDecimal.mask) != 0) {
                                    var2 = this.lexer.decimalValue(true);
                                    break label19136;
                                 }
                              } catch (Throwable var2254) {
                                 var10000 = var2254;
                                 var10001 = false;
                                 break;
                              }

                              try {
                                 var2 = this.lexer.decimalValue(false);
                              } catch (Throwable var2238) {
                                 var10000 = var2238;
                                 var10001 = false;
                                 break;
                              }
                           }

                           try {
                              this.lexer.nextToken(16);
                           } catch (Throwable var2237) {
                              var10000 = var2237;
                              var10001 = false;
                              break;
                           }
                        }
                     } else {
                        try {
                           var2 = this.lexer.integerValue();
                           this.lexer.nextToken(16);
                        } catch (Throwable var2236) {
                           var10000 = var2236;
                           var10001 = false;
                           break;
                        }
                     }

                     try {
                        var1.add(var2);
                        if (this.resolveStatus == 1) {
                           this.checkListResolve(var1);
                        }
                     } catch (Throwable var2253) {
                        var10000 = var2253;
                        var10001 = false;
                        break;
                     }

                     var2274 = var2275;

                     char var2276;
                     try {
                        if (this.lexer.token != 16) {
                           break label19244;
                        }

                        var2276 = this.lexer.ch;
                     } catch (Throwable var2252) {
                        var10000 = var2252;
                        var10001 = false;
                        break;
                     }

                     if (var2276 == '"') {
                        try {
                           var2270 = this.lexer;
                           var2270.pos = var2270.bp;
                           this.lexer.scanString();
                        } catch (Throwable var2235) {
                           var10000 = var2235;
                           var10001 = false;
                           break;
                        }

                        var2274 = var2275;
                     } else {
                        if (var2276 < '0' || var2276 > '9') {
                           if (var2276 != '{') {
                              try {
                                 this.lexer.nextToken();
                              } catch (Throwable var2231) {
                                 var10000 = var2231;
                                 var10001 = false;
                                 break;
                              }
                           } else {
                              label19106: {
                                 label19105: {
                                    try {
                                       this.lexer.token = 12;
                                       var2270 = this.lexer;
                                       var5 = var2270.bp + 1;
                                       var2270.bp = var5;
                                       var2270 = this.lexer;
                                       if (var5 < var2270.len) {
                                          break label19105;
                                       }
                                    } catch (Throwable var2251) {
                                       var10000 = var2251;
                                       var10001 = false;
                                       break;
                                    }

                                    var3 = 26;
                                    break label19106;
                                 }

                                 try {
                                    var3 = this.lexer.text.charAt(var5);
                                 } catch (Throwable var2233) {
                                    var10000 = var2233;
                                    var10001 = false;
                                    break;
                                 }
                              }

                              try {
                                 var2270.ch = var3;
                              } catch (Throwable var2232) {
                                 var10000 = var2232;
                                 var10001 = false;
                                 break;
                              }
                           }
                           break label19195;
                        }

                        try {
                           var2270 = this.lexer;
                           var2270.pos = var2270.bp;
                           this.lexer.scanNumber();
                        } catch (Throwable var2234) {
                           var10000 = var2234;
                           var10001 = false;
                           break;
                        }

                        var2274 = var2275;
                     }
                  }

                  var2275 = var2274;
               }

               ++var6;
               var2274 = var2275;
            }
         }

         Throwable var2268 = var10000;
         if (!var7) {
            this.contex = var9;
         }

         throw var2268;
      }
   }

   public Object[] parseArray(Type[] var1) {
      if (this.lexer.token == 8) {
         this.lexer.nextToken(16);
         return null;
      } else {
         StringBuilder var8;
         if (this.lexer.token != 14) {
            var8 = new StringBuilder();
            var8.append("syntax error, ");
            var8.append(this.lexer.info());
            throw new JSONException(var8.toString());
         } else {
            Object[] var5 = new Object[var1.length];
            if (var1.length == 0) {
               this.lexer.nextToken(15);
               if (this.lexer.token == 15) {
                  this.lexer.nextToken(16);
                  return new Object[0];
               } else {
                  var8 = new StringBuilder();
                  var8.append("syntax error, ");
                  var8.append(this.lexer.info());
                  throw new JSONException(var8.toString());
               }
            } else {
               this.lexer.nextToken(2);

               for(int var2 = 0; var2 < var1.length; ++var2) {
                  Object var4;
                  if (this.lexer.token == 8) {
                     this.lexer.nextToken(16);
                     var4 = null;
                  } else {
                     Type var6 = var1[var2];
                     if (var6 != Integer.TYPE && var6 != Integer.class) {
                        if (var6 == String.class) {
                           if (this.lexer.token == 4) {
                              var4 = this.lexer.stringVal();
                              this.lexer.nextToken(16);
                           } else {
                              var4 = TypeUtils.cast(this.parse(), var6, this.config);
                           }
                        } else {
                           boolean var3;
                           Class var9;
                           if (var2 == var1.length - 1 && var6 instanceof Class) {
                              var9 = (Class)var6;
                              var3 = var9.isArray();
                              var9 = var9.getComponentType();
                           } else {
                              var9 = null;
                              var3 = false;
                           }

                           if (var3 && this.lexer.token != 14) {
                              ArrayList var7 = new ArrayList();
                              ObjectDeserializer var10 = this.config.getDeserializer(var9);
                              if (this.lexer.token != 15) {
                                 while(true) {
                                    var7.add(var10.deserialze(this, var6, (Object)null));
                                    if (this.lexer.token != 16) {
                                       if (this.lexer.token != 15) {
                                          var8 = new StringBuilder();
                                          var8.append("syntax error, ");
                                          var8.append(this.lexer.info());
                                          throw new JSONException(var8.toString());
                                       }
                                       break;
                                    }

                                    this.lexer.nextToken(12);
                                 }
                              }

                              var4 = TypeUtils.cast(var7, (Type)var6, this.config);
                           } else {
                              var4 = this.config.getDeserializer(var6).deserialze(this, var6, (Object)null);
                           }
                        }
                     } else if (this.lexer.token == 2) {
                        var4 = this.lexer.intValue();
                        this.lexer.nextToken(16);
                     } else {
                        var4 = TypeUtils.cast(this.parse(), var6, this.config);
                     }
                  }

                  var5[var2] = var4;
                  if (this.lexer.token == 15) {
                     break;
                  }

                  if (this.lexer.token != 16) {
                     var8 = new StringBuilder();
                     var8.append("syntax error, ");
                     var8.append(this.lexer.info());
                     throw new JSONException(var8.toString());
                  }

                  if (var2 == var1.length - 1) {
                     this.lexer.nextToken(15);
                  } else {
                     this.lexer.nextToken(2);
                  }
               }

               if (this.lexer.token == 15) {
                  this.lexer.nextToken(16);
                  return var5;
               } else {
                  var8 = new StringBuilder();
                  var8.append("syntax error, ");
                  var8.append(this.lexer.info());
                  throw new JSONException(var8.toString());
               }
            }
         }
      }
   }

   public Object parseArrayWithType(Type var1) {
      if (this.lexer.token == 8) {
         this.lexer.nextToken();
         return null;
      } else {
         Type[] var2 = ((ParameterizedType)var1).getActualTypeArguments();
         StringBuilder var8;
         if (var2.length == 1) {
            Type var9 = var2[0];
            ArrayList var6;
            if (var9 instanceof Class) {
               var6 = new ArrayList();
               this.parseArray((Class)((Class)var9), (Collection)var6);
               return var6;
            } else if (var9 instanceof WildcardType) {
               WildcardType var12 = (WildcardType)var9;
               var9 = var12.getUpperBounds()[0];
               if (Object.class.equals(var9)) {
                  if (var12.getLowerBounds().length == 0) {
                     return this.parse();
                  } else {
                     var8 = new StringBuilder();
                     var8.append("not support type : ");
                     var8.append(var1);
                     throw new JSONException(var8.toString());
                  }
               } else {
                  var6 = new ArrayList();
                  this.parseArray((Class)((Class)var9), (Collection)var6);
                  return var6;
               }
            } else {
               if (var9 instanceof TypeVariable) {
                  TypeVariable var3 = (TypeVariable)var9;
                  Type[] var4 = var3.getBounds();
                  if (var4.length != 1) {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("not support : ");
                     var7.append(var3);
                     throw new JSONException(var7.toString());
                  }

                  Type var10 = var4[0];
                  if (var10 instanceof Class) {
                     var6 = new ArrayList();
                     this.parseArray((Class)((Class)var10), (Collection)var6);
                     return var6;
                  }
               }

               if (var9 instanceof ParameterizedType) {
                  ParameterizedType var5 = (ParameterizedType)var9;
                  ArrayList var11 = new ArrayList();
                  this.parseArray((Type)var5, (Collection)var11);
                  return var11;
               } else {
                  var8 = new StringBuilder();
                  var8.append("TODO : ");
                  var8.append(var1);
                  throw new JSONException(var8.toString());
               }
            }
         } else {
            var8 = new StringBuilder();
            var8.append("not support type ");
            var8.append(var1);
            throw new JSONException(var8.toString());
         }
      }
   }

   public JSONObject parseObject() {
      JSONObject var1;
      if ((this.lexer.features & Feature.OrderedField.mask) != 0) {
         var1 = new JSONObject(new LinkedHashMap());
      } else {
         var1 = new JSONObject();
      }

      return (JSONObject)this.parseObject((Map)var1, (Object)null);
   }

   public <T> T parseObject(Class<T> var1) {
      return this.parseObject((Type)var1, (Object)null);
   }

   public <T> T parseObject(Type var1) {
      return this.parseObject((Type)var1, (Object)null);
   }

   public <T> T parseObject(Type var1, Object var2) {
      if (this.lexer.token == 8) {
         this.lexer.nextToken();
         return null;
      } else {
         if (this.lexer.token == 4) {
            if (var1 == byte[].class) {
               byte[] var8 = this.lexer.bytesValue();
               this.lexer.nextToken();
               return var8;
            }

            if (var1 == char[].class) {
               String var7 = this.lexer.stringVal();
               this.lexer.nextToken();
               return var7.toCharArray();
            }
         }

         ObjectDeserializer var3 = this.config.getDeserializer(var1);

         try {
            Object var6 = var3.deserialze(this, var1, var2);
            return var6;
         } catch (JSONException var4) {
            throw var4;
         } catch (Exception var5) {
            throw new JSONException(var5.getMessage(), var5);
         }
      }
   }

   public Object parseObject(Map var1) {
      return this.parseObject((Map)var1, (Object)null);
   }

   public final Object parseObject(Map param1, Object param2) {
      // $FF: Couldn't be decompiled
   }

   public void parseObject(Object var1) {
      Class var6 = var1.getClass();
      ObjectDeserializer var3 = this.config.getDeserializer(var6);
      JavaBeanDeserializer var4;
      if (var3 instanceof JavaBeanDeserializer) {
         var4 = (JavaBeanDeserializer)var3;
      } else {
         var4 = null;
      }

      int var2 = this.lexer.token;
      StringBuilder var8;
      if (var2 != 12 && var2 != 16) {
         var8 = new StringBuilder();
         var8.append("syntax error, expect {, actual ");
         var8.append(JSONToken.name(var2));
         throw new JSONException(var8.toString());
      } else {
         while(true) {
            String var9;
            do {
               var9 = this.lexer.scanSymbol(this.symbolTable);
               if (var9 != null) {
                  break;
               }

               if (this.lexer.token == 13) {
                  this.lexer.nextToken(16);
                  return;
               }
            } while(this.lexer.token == 16);

            FieldDeserializer var5;
            if (var4 != null) {
               var5 = var4.getFieldDeserializer(var9);
            } else {
               var5 = null;
            }

            if (var5 == null) {
               if ((this.lexer.features & Feature.IgnoreNotMatch.mask) == 0) {
                  var8 = new StringBuilder();
                  var8.append("setter not found, class ");
                  var8.append(var6.getName());
                  var8.append(", property ");
                  var8.append(var9);
                  throw new JSONException(var8.toString());
               }

               this.lexer.nextTokenWithChar(':');
               this.parse();
               if (this.lexer.token == 13) {
                  this.lexer.nextToken();
                  return;
               }
            } else {
               Class var7 = var5.fieldInfo.fieldClass;
               Type var10 = var5.fieldInfo.fieldType;
               Object var11;
               if (var7 == Integer.TYPE) {
                  this.lexer.nextTokenWithChar(':');
                  var11 = IntegerCodec.instance.deserialze(this, var10, (Object)null);
               } else if (var7 == String.class) {
                  this.lexer.nextTokenWithChar(':');
                  var11 = this.parseString();
               } else if (var7 == Long.TYPE) {
                  this.lexer.nextTokenWithChar(':');
                  var11 = IntegerCodec.instance.deserialze(this, var10, (Object)null);
               } else {
                  ObjectDeserializer var12 = this.config.getDeserializer(var7, var10);
                  this.lexer.nextTokenWithChar(':');
                  var11 = var12.deserialze(this, var10, (Object)null);
               }

               var5.setValue(var1, var11);
               if (this.lexer.token != 16 && this.lexer.token == 13) {
                  this.lexer.nextToken(16);
                  return;
               }
            }
         }
      }
   }

   public String parseString() {
      int var2 = this.lexer.token;
      String var6;
      if (var2 == 4) {
         var6 = this.lexer.stringVal();
         char var5 = this.lexer.ch;
         char var1 = 26;
         JSONLexer var4;
         if (var5 == ',') {
            var4 = this.lexer;
            var2 = var4.bp + 1;
            var4.bp = var2;
            var4 = this.lexer;
            if (var2 < var4.len) {
               var1 = this.lexer.text.charAt(var2);
            }

            var4.ch = var1;
            this.lexer.token = 16;
         } else if (this.lexer.ch == ']') {
            var4 = this.lexer;
            var2 = var4.bp + 1;
            var4.bp = var2;
            var4 = this.lexer;
            if (var2 < var4.len) {
               var1 = this.lexer.text.charAt(var2);
            }

            var4.ch = var1;
            this.lexer.token = 15;
         } else if (this.lexer.ch == '}') {
            var4 = this.lexer;
            var2 = var4.bp + 1;
            var4.bp = var2;
            var4 = this.lexer;
            if (var2 < var4.len) {
               var1 = this.lexer.text.charAt(var2);
            }

            var4.ch = var1;
            this.lexer.token = 13;
         } else {
            this.lexer.nextToken();
         }

         return var6;
      } else if (var2 == 2) {
         var6 = this.lexer.numberString();
         this.lexer.nextToken(16);
         return var6;
      } else {
         Object var3 = this.parse();
         return var3 == null ? null : var3.toString();
      }
   }

   protected void popContext() {
      this.contex = this.contex.parent;
      ParseContext[] var2 = this.contextArray;
      int var1 = this.contextArrayIndex;
      var2[var1 - 1] = null;
      this.contextArrayIndex = var1 - 1;
   }

   protected ParseContext setContext(ParseContext var1, Object var2, Object var3) {
      if (this.lexer.disableCircularReferenceDetect) {
         return null;
      } else {
         this.contex = new ParseContext(var1, var2, var3);
         int var4 = this.contextArrayIndex++;
         ParseContext[] var5 = this.contextArray;
         ParseContext[] var6;
         if (var5 == null) {
            this.contextArray = new ParseContext[8];
         } else if (var4 >= var5.length) {
            var6 = new ParseContext[var5.length * 3 / 2];
            System.arraycopy(var5, 0, var6, 0, var5.length);
            this.contextArray = var6;
         }

         var6 = this.contextArray;
         var1 = this.contex;
         var6[var4] = var1;
         return var1;
      }
   }

   public void setContext(ParseContext var1) {
      if (!this.lexer.disableCircularReferenceDetect) {
         this.contex = var1;
      }
   }

   public void setDateFomrat(DateFormat var1) {
      this.dateFormat = var1;
   }

   public void setDateFormat(String var1) {
      this.dateFormatPattern = var1;
      this.dateFormat = null;
   }

   public static class ResolveTask {
      private final ParseContext context;
      public FieldDeserializer fieldDeserializer;
      public ParseContext ownerContext;
      private final String referenceValue;

      public ResolveTask(ParseContext var1, String var2) {
         this.context = var1;
         this.referenceValue = var2;
      }
   }
}
