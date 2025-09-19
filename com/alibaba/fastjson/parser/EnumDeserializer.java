package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.lang.reflect.Type;
import java.util.Arrays;

public class EnumDeserializer implements ObjectDeserializer {
   private final Class<?> enumClass;
   protected long[] enumNameHashCodes;
   protected final Enum[] enums;
   protected final Enum[] ordinalEnums;

   public EnumDeserializer(Class<?> var1) {
      this.enumClass = var1;
      Enum[] var7 = (Enum[])var1.getEnumConstants();
      this.ordinalEnums = var7;
      int var4 = var7.length;
      long[] var8 = new long[var4];
      this.enumNameHashCodes = new long[var7.length];
      int var2 = 0;

      while(true) {
         var7 = this.ordinalEnums;
         int var3;
         if (var2 >= var7.length) {
            Arrays.sort(this.enumNameHashCodes);
            this.enums = new Enum[this.ordinalEnums.length];

            for(var2 = 0; var2 < this.enumNameHashCodes.length; ++var2) {
               for(var3 = 0; var3 < var4; ++var3) {
                  if (this.enumNameHashCodes[var2] == var8[var3]) {
                     this.enums[var2] = this.ordinalEnums[var3];
                     break;
                  }
               }
            }

            return;
         }

         String var9 = var7[var2].name();
         long var5 = -3750763034362895579L;

         for(var3 = 0; var3 < var9.length(); ++var3) {
            var5 = (var5 ^ (long)var9.charAt(var3)) * 1099511628211L;
         }

         var8[var2] = var5;
         this.enumNameHashCodes[var2] = var5;
         ++var2;
      }
   }

   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONException var37;
      label115: {
         Exception var10000;
         label114: {
            int var4;
            boolean var10001;
            JSONLexer var30;
            try {
               var30 = var1.lexer;
               var4 = var30.token;
            } catch (JSONException var25) {
               var37 = var25;
               var10001 = false;
               break label115;
            } catch (Exception var26) {
               var10000 = var26;
               var10001 = false;
               break label114;
            }

            if (var4 == 2) {
               label118: {
                  try {
                     var4 = var30.intValue();
                     var30.nextToken(16);
                  } catch (JSONException var11) {
                     var37 = var11;
                     var10001 = false;
                     break label115;
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label118;
                  }

                  if (var4 >= 0) {
                     try {
                        Enum[] var27 = this.ordinalEnums;
                        if (var4 <= var27.length) {
                           return var27[var4];
                        }
                     } catch (JSONException var9) {
                        var37 = var9;
                        var10001 = false;
                        break label115;
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label118;
                     }
                  }

                  try {
                     StringBuilder var28 = new StringBuilder();
                     var28.append("parse enum ");
                     var28.append(this.enumClass.getName());
                     var28.append(" error, value : ");
                     var28.append(var4);
                     JSONException var33 = new JSONException(var28.toString());
                     throw var33;
                  } catch (JSONException var7) {
                     var37 = var7;
                     var10001 = false;
                     break label115;
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                  }
               }
            } else if (var4 == 4) {
               label120: {
                  String var29;
                  try {
                     var29 = var30.stringVal();
                     var30.nextToken(16);
                     if (var29.length() == 0) {
                        return null;
                     }
                  } catch (JSONException var19) {
                     var37 = var19;
                     var10001 = false;
                     break label115;
                  } catch (Exception var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label120;
                  }

                  long var5 = -3750763034362895579L;
                  var4 = 0;

                  while(true) {
                     try {
                        if (var4 >= var29.length()) {
                           break;
                        }

                        var5 = (var5 ^ (long)var29.charAt(var4)) * 1099511628211L;
                     } catch (JSONException var17) {
                        var37 = var17;
                        var10001 = false;
                        break label115;
                     } catch (Exception var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label120;
                     }

                     ++var4;
                  }

                  try {
                     var4 = Arrays.binarySearch(this.enumNameHashCodes, var5);
                  } catch (JSONException var15) {
                     var37 = var15;
                     var10001 = false;
                     break label115;
                  } catch (Exception var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label120;
                  }

                  if (var4 < 0) {
                     return null;
                  }

                  try {
                     return this.enums[var4];
                  } catch (JSONException var13) {
                     var37 = var13;
                     var10001 = false;
                     break label115;
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                  }
               }
            } else if (var4 == 8) {
               try {
                  var30.nextToken(16);
                  return null;
               } catch (JSONException var21) {
                  var37 = var21;
                  var10001 = false;
                  break label115;
               } catch (Exception var22) {
                  var10000 = var22;
                  var10001 = false;
               }
            } else {
               try {
                  Object var34 = var1.parse();
                  StringBuilder var35 = new StringBuilder();
                  var35.append("parse enum ");
                  var35.append(this.enumClass.getName());
                  var35.append(" error, value : ");
                  var35.append(var34);
                  JSONException var36 = new JSONException(var35.toString());
                  throw var36;
               } catch (JSONException var23) {
                  var37 = var23;
                  var10001 = false;
                  break label115;
               } catch (Exception var24) {
                  var10000 = var24;
                  var10001 = false;
               }
            }
         }

         Exception var31 = var10000;
         throw new JSONException(var31.getMessage(), var31);
      }

      JSONException var32 = var37;
      throw var32;
   }
}
