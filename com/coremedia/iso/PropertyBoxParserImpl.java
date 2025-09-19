package com.coremedia.iso;

import com.coremedia.iso.boxes.Box;
import java.lang.reflect.InvocationTargetException;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PropertyBoxParserImpl extends AbstractBoxParser {
   static String[] EMPTY_STRING_ARRAY = new String[0];
   StringBuilder buildLookupStrings = new StringBuilder();
   ThreadLocal<String> clazzName = new ThreadLocal();
   Pattern constuctorPattern = Pattern.compile("(.*)\\((.*?)\\)");
   Properties mapping;
   ThreadLocal<String[]> param = new ThreadLocal();

   public PropertyBoxParserImpl(Properties var1) {
      this.mapping = var1;
   }

   public PropertyBoxParserImpl(String... param1) {
      // $FF: Couldn't be decompiled
   }

   public Box createBox(String var1, byte[] var2, String var3) {
      this.invoke(var1, var2, var3);
      String[] var5 = (String[])this.param.get();

      ClassNotFoundException var55;
      label139: {
         InstantiationException var54;
         label138: {
            IllegalAccessException var53;
            label137: {
               InvocationTargetException var52;
               label136: {
                  NoSuchMethodException var10000;
                  label135: {
                     Class var6;
                     boolean var10001;
                     label143: {
                        Class[] var7;
                        Object[] var8;
                        try {
                           var6 = Class.forName((String)this.clazzName.get());
                           if (var5.length <= 0) {
                              break label143;
                           }

                           var7 = new Class[var5.length];
                           var8 = new Object[var5.length];
                        } catch (ClassNotFoundException var39) {
                           var55 = var39;
                           var10001 = false;
                           break label139;
                        } catch (InstantiationException var40) {
                           var54 = var40;
                           var10001 = false;
                           break label138;
                        } catch (IllegalAccessException var41) {
                           var53 = var41;
                           var10001 = false;
                           break label137;
                        } catch (InvocationTargetException var42) {
                           var52 = var42;
                           var10001 = false;
                           break label136;
                        } catch (NoSuchMethodException var43) {
                           var10000 = var43;
                           var10001 = false;
                           break label135;
                        }

                        int var4 = 0;

                        while(true) {
                           try {
                              if (var4 >= var5.length) {
                                 return (Box)var6.getConstructor(var7).newInstance(var8);
                              }
                           } catch (ClassNotFoundException var14) {
                              var55 = var14;
                              var10001 = false;
                              break label139;
                           } catch (InstantiationException var15) {
                              var54 = var15;
                              var10001 = false;
                              break label138;
                           } catch (IllegalAccessException var16) {
                              var53 = var16;
                              var10001 = false;
                              break label137;
                           } catch (InvocationTargetException var17) {
                              var52 = var17;
                              var10001 = false;
                              break label136;
                           } catch (NoSuchMethodException var18) {
                              var10000 = var18;
                              var10001 = false;
                              break label135;
                           }

                           label145: {
                              label120: {
                                 try {
                                    if (!"userType".equals(var5[var4])) {
                                       break label120;
                                    }
                                 } catch (ClassNotFoundException var29) {
                                    var55 = var29;
                                    var10001 = false;
                                    break label139;
                                 } catch (InstantiationException var30) {
                                    var54 = var30;
                                    var10001 = false;
                                    break label138;
                                 } catch (IllegalAccessException var31) {
                                    var53 = var31;
                                    var10001 = false;
                                    break label137;
                                 } catch (InvocationTargetException var32) {
                                    var52 = var32;
                                    var10001 = false;
                                    break label136;
                                 } catch (NoSuchMethodException var33) {
                                    var10000 = var33;
                                    var10001 = false;
                                    break label135;
                                 }

                                 var8[var4] = var2;
                                 var7[var4] = byte[].class;
                                 break label145;
                              }

                              label146: {
                                 try {
                                    if ("type".equals(var5[var4])) {
                                       break label146;
                                    }
                                 } catch (ClassNotFoundException var24) {
                                    var55 = var24;
                                    var10001 = false;
                                    break label139;
                                 } catch (InstantiationException var25) {
                                    var54 = var25;
                                    var10001 = false;
                                    break label138;
                                 } catch (IllegalAccessException var26) {
                                    var53 = var26;
                                    var10001 = false;
                                    break label137;
                                 } catch (InvocationTargetException var27) {
                                    var52 = var27;
                                    var10001 = false;
                                    break label136;
                                 } catch (NoSuchMethodException var28) {
                                    var10000 = var28;
                                    var10001 = false;
                                    break label135;
                                 }

                                 try {
                                    if (!"parent".equals(var5[var4])) {
                                       break;
                                    }
                                 } catch (ClassNotFoundException var19) {
                                    var55 = var19;
                                    var10001 = false;
                                    break label139;
                                 } catch (InstantiationException var20) {
                                    var54 = var20;
                                    var10001 = false;
                                    break label138;
                                 } catch (IllegalAccessException var21) {
                                    var53 = var21;
                                    var10001 = false;
                                    break label137;
                                 } catch (InvocationTargetException var22) {
                                    var52 = var22;
                                    var10001 = false;
                                    break label136;
                                 } catch (NoSuchMethodException var23) {
                                    var10000 = var23;
                                    var10001 = false;
                                    break label135;
                                 }

                                 var8[var4] = var3;
                                 var7[var4] = String.class;
                                 break label145;
                              }

                              var8[var4] = var1;
                              var7[var4] = String.class;
                           }

                           ++var4;
                        }

                        try {
                           StringBuilder var48 = new StringBuilder("No such param: ");
                           var48.append(var5[var4]);
                           InternalError var44 = new InternalError(var48.toString());
                           throw var44;
                        } catch (ClassNotFoundException var9) {
                           var55 = var9;
                           var10001 = false;
                           break label139;
                        } catch (InstantiationException var10) {
                           var54 = var10;
                           var10001 = false;
                           break label138;
                        } catch (IllegalAccessException var11) {
                           var53 = var11;
                           var10001 = false;
                           break label137;
                        } catch (InvocationTargetException var12) {
                           var52 = var12;
                           var10001 = false;
                           break label136;
                        } catch (NoSuchMethodException var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label135;
                        }
                     }

                     try {
                        Box var51 = (Box)var6.newInstance();
                        return var51;
                     } catch (ClassNotFoundException var34) {
                        var55 = var34;
                        var10001 = false;
                        break label139;
                     } catch (InstantiationException var35) {
                        var54 = var35;
                        var10001 = false;
                        break label138;
                     } catch (IllegalAccessException var36) {
                        var53 = var36;
                        var10001 = false;
                        break label137;
                     } catch (InvocationTargetException var37) {
                        var52 = var37;
                        var10001 = false;
                        break label136;
                     } catch (NoSuchMethodException var38) {
                        var10000 = var38;
                        var10001 = false;
                     }
                  }

                  NoSuchMethodException var45 = var10000;
                  throw new RuntimeException(var45);
               }

               InvocationTargetException var46 = var52;
               throw new RuntimeException(var46);
            }

            IllegalAccessException var47 = var53;
            throw new RuntimeException(var47);
         }

         InstantiationException var49 = var54;
         throw new RuntimeException(var49);
      }

      ClassNotFoundException var50 = var55;
      throw new RuntimeException(var50);
   }

   public void invoke(String var1, byte[] var2, String var3) {
      String var8;
      StringBuilder var10;
      String var12;
      if (var2 != null) {
         if (!"uuid".equals(var1)) {
            throw new RuntimeException("we have a userType but no uuid box type. Something's wrong");
         }

         Properties var5 = this.mapping;
         StringBuilder var4 = new StringBuilder("uuid[");
         var4.append(Hex.encodeHex(var2).toUpperCase());
         var4.append("]");
         String var15 = var5.getProperty(var4.toString());
         var12 = var15;
         if (var15 == null) {
            Properties var13 = this.mapping;
            StringBuilder var11 = new StringBuilder(String.valueOf(var3));
            var11.append("-uuid[");
            var11.append(Hex.encodeHex(var2).toUpperCase());
            var11.append("]");
            var12 = var13.getProperty(var11.toString());
         }

         var8 = var12;
         if (var12 == null) {
            var8 = this.mapping.getProperty("uuid");
         }
      } else {
         var12 = this.mapping.getProperty(var1);
         var8 = var12;
         if (var12 == null) {
            var10 = this.buildLookupStrings;
            var10.append(var3);
            var10.append('-');
            var10.append(var1);
            var8 = var10.toString();
            this.buildLookupStrings.setLength(0);
            var8 = this.mapping.getProperty(var8);
         }
      }

      var3 = var8;
      if (var8 == null) {
         var3 = this.mapping.getProperty("default");
      }

      if (var3 != null) {
         if (!var3.endsWith(")")) {
            this.param.set(EMPTY_STRING_ARRAY);
            this.clazzName.set(var3);
         } else {
            Matcher var6 = this.constuctorPattern.matcher(var3);
            if (!var6.matches()) {
               StringBuilder var9 = new StringBuilder("Cannot work with that constructor: ");
               var9.append(var3);
               throw new RuntimeException(var9.toString());
            }

            this.clazzName.set(var6.group(1));
            if (var6.group(2).length() == 0) {
               this.param.set(EMPTY_STRING_ARRAY);
            } else {
               ThreadLocal var14 = this.param;
               String[] var7;
               if (var6.group(2).length() > 0) {
                  var7 = var6.group(2).split(",");
               } else {
                  var7 = new String[0];
               }

               var14.set(var7);
            }
         }

      } else {
         var10 = new StringBuilder("No box object found for ");
         var10.append(var1);
         throw new RuntimeException(var10.toString());
      }
   }
}
