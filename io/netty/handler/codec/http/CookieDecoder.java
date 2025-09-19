package io.netty.handler.codec.http;

import io.netty.handler.codec.DateFormatter;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

@Deprecated
public final class CookieDecoder {
   private static final String COMMENT = "Comment";
   private static final String COMMENTURL = "CommentURL";
   private static final String DISCARD = "Discard";
   private static final CookieDecoder LAX = new CookieDecoder(false);
   private static final String PORT = "Port";
   private static final CookieDecoder STRICT = new CookieDecoder(true);
   private static final String VERSION = "Version";
   private final InternalLogger logger = InternalLoggerFactory.getInstance(this.getClass());
   private final boolean strict;

   private CookieDecoder(boolean var1) {
      this.strict = var1;
   }

   public static Set<Cookie> decode(String var0) {
      return decode(var0, true);
   }

   public static Set<Cookie> decode(String var0, boolean var1) {
      CookieDecoder var2;
      if (var1) {
         var2 = STRICT;
      } else {
         var2 = LAX;
      }

      return var2.doDecode(var0);
   }

   private Set<Cookie> doDecode(String var1) {
      ArrayList var18 = new ArrayList(8);
      ArrayList var19 = new ArrayList(8);
      extractKeyValuePairs(var1, var18, var19);
      if (var18.isEmpty()) {
         return Collections.emptySet();
      } else {
         int var2;
         int var3;
         if (((String)var18.get(0)).equalsIgnoreCase("Version")) {
            try {
               var3 = Integer.parseInt((String)var19.get(0));
            } catch (NumberFormatException var32) {
               var3 = 0;
            }

            var2 = 1;
         } else {
            var3 = 0;
            var2 = 0;
         }

         if (var18.size() <= var2) {
            return Collections.emptySet();
         } else {
            TreeSet var20 = new TreeSet();

            for(int var4 = var3; var2 < var18.size(); ++var2) {
               String var22 = (String)var18.get(var2);
               String var21 = (String)var19.get(var2);
               var1 = var21;
               if (var21 == null) {
                  var1 = "";
               }

               DefaultCookie var30 = this.initCookie(var22, var1);
               if (var30 == null) {
                  break;
               }

               long var10 = Long.MIN_VALUE;
               ArrayList var29 = new ArrayList(2);
               var3 = var2 + 1;
               var22 = null;
               String var24 = null;
               String var23 = null;
               var21 = var23;
               boolean var14 = false;
               boolean var13 = false;

               boolean var12;
               String var27;
               for(var12 = false; var3 < var18.size(); var21 = var27) {
                  String var25 = (String)var18.get(var3);
                  var1 = (String)var19.get(var3);
                  int var5;
                  long var8;
                  boolean var15;
                  boolean var16;
                  boolean var17;
                  String var26;
                  if ("Discard".equalsIgnoreCase(var25)) {
                     var17 = true;
                     var1 = var24;
                     var5 = var4;
                     var25 = var23;
                     var15 = var14;
                     var16 = var13;
                     var8 = var10;
                     var26 = var22;
                     var27 = var21;
                  } else if ("Secure".equalsIgnoreCase(var25)) {
                     var15 = true;
                     var1 = var24;
                     var5 = var4;
                     var25 = var23;
                     var16 = var13;
                     var8 = var10;
                     var26 = var22;
                     var17 = var12;
                     var27 = var21;
                  } else if ("HTTPOnly".equalsIgnoreCase(var25)) {
                     var16 = true;
                     var1 = var24;
                     var5 = var4;
                     var25 = var23;
                     var15 = var14;
                     var8 = var10;
                     var26 = var22;
                     var17 = var12;
                     var27 = var21;
                  } else if ("Comment".equalsIgnoreCase(var25)) {
                     var26 = var1;
                     var1 = var24;
                     var5 = var4;
                     var25 = var23;
                     var15 = var14;
                     var16 = var13;
                     var8 = var10;
                     var17 = var12;
                     var27 = var21;
                  } else if ("CommentURL".equalsIgnoreCase(var25)) {
                     var27 = var1;
                     var1 = var24;
                     var5 = var4;
                     var25 = var23;
                     var15 = var14;
                     var16 = var13;
                     var8 = var10;
                     var26 = var22;
                     var17 = var12;
                  } else if ("Domain".equalsIgnoreCase(var25)) {
                     var5 = var4;
                     var25 = var23;
                     var15 = var14;
                     var16 = var13;
                     var8 = var10;
                     var26 = var22;
                     var17 = var12;
                     var27 = var21;
                  } else if ("Path".equalsIgnoreCase(var25)) {
                     var25 = var1;
                     var1 = var24;
                     var5 = var4;
                     var15 = var14;
                     var16 = var13;
                     var8 = var10;
                     var26 = var22;
                     var17 = var12;
                     var27 = var21;
                  } else if ("Expires".equalsIgnoreCase(var25)) {
                     Date var28 = DateFormatter.parseHttpDate(var1);
                     var1 = var24;
                     var5 = var4;
                     var25 = var23;
                     var15 = var14;
                     var16 = var13;
                     var8 = var10;
                     var26 = var22;
                     var17 = var12;
                     var27 = var21;
                     if (var28 != null) {
                        var8 = var28.getTime() - System.currentTimeMillis();
                        var10 = var8 / 1000L;
                        byte var33;
                        if (var8 % 1000L != 0L) {
                           var33 = 1;
                        } else {
                           var33 = 0;
                        }

                        var8 = var10 + (long)var33;
                        var1 = var24;
                        var5 = var4;
                        var25 = var23;
                        var15 = var14;
                        var16 = var13;
                        var26 = var22;
                        var17 = var12;
                        var27 = var21;
                     }
                  } else if ("Max-Age".equalsIgnoreCase(var25)) {
                     var8 = (long)Integer.parseInt(var1);
                     var1 = var24;
                     var5 = var4;
                     var25 = var23;
                     var15 = var14;
                     var16 = var13;
                     var26 = var22;
                     var17 = var12;
                     var27 = var21;
                  } else if ("Version".equalsIgnoreCase(var25)) {
                     var5 = Integer.parseInt(var1);
                     var1 = var24;
                     var25 = var23;
                     var15 = var14;
                     var16 = var13;
                     var8 = var10;
                     var26 = var22;
                     var17 = var12;
                     var27 = var21;
                  } else {
                     if (!"Port".equalsIgnoreCase(var25)) {
                        break;
                     }

                     String[] var34 = var1.split(",");
                     int var7 = var34.length;
                     int var6 = 0;

                     while(true) {
                        var1 = var24;
                        var5 = var4;
                        var25 = var23;
                        var15 = var14;
                        var16 = var13;
                        var8 = var10;
                        var26 = var22;
                        var17 = var12;
                        var27 = var21;
                        if (var6 >= var7) {
                           break;
                        }

                        var1 = var34[var6];

                        try {
                           var29.add(Integer.valueOf(var1));
                        } catch (NumberFormatException var31) {
                        }

                        ++var6;
                     }
                  }

                  ++var3;
                  ++var2;
                  var24 = var1;
                  var4 = var5;
                  var23 = var25;
                  var14 = var15;
                  var13 = var16;
                  var10 = var8;
                  var22 = var26;
                  var12 = var17;
               }

               var30.setVersion(var4);
               var30.setMaxAge(var10);
               var30.setPath(var23);
               var30.setDomain(var24);
               var30.setSecure(var14);
               var30.setHttpOnly(var13);
               if (var4 > 0) {
                  var30.setComment(var22);
               }

               if (var4 > 1) {
                  var30.setCommentUrl(var21);
                  var30.setPorts((Iterable)var29);
                  var30.setDiscard(var12);
               }

               var20.add(var30);
            }

            return var20;
         }
      }
   }

   private static void extractKeyValuePairs(String var0, List<String> var1, List<String> var2) {
      int var7 = var0.length();
      int var4 = 0;

      label112:
      while(var4 != var7) {
         int var5 = var0.charAt(var4);
         if (var5 != 32 && var5 != 44 && var5 != 59) {
            switch (var5) {
               case 9:
               case 10:
               case 11:
               case 12:
               case 13:
                  break;
               default:
                  while(var4 != var7) {
                     if (var0.charAt(var4) != '$') {
                        String var9 = null;
                        String var10;
                        if (var4 == var7) {
                           var10 = null;
                        } else {
                           label118: {
                              var5 = var4;

                              while(true) {
                                 int var6 = var0.charAt(var5);
                                 if (var6 != 59) {
                                    if (var6 == 61) {
                                       String var11;
                                       label85: {
                                          var11 = var0.substring(var4, var5);
                                          var4 = var5 + 1;
                                          if (var4 == var7) {
                                             var9 = "";
                                          } else {
                                             char var8 = var0.charAt(var4);
                                             if (var8 != '"' && var8 != '\'') {
                                                var5 = var0.indexOf(59, var4);
                                                if (var5 > 0) {
                                                   var9 = var0.substring(var4, var5);
                                                   var4 = var5;
                                                } else {
                                                   var9 = var0.substring(var4);
                                                   var4 = var7;
                                                }

                                                var10 = var9;
                                                break label85;
                                             }

                                             StringBuilder var13 = new StringBuilder(var0.length() - var4);
                                             ++var4;

                                             label81:
                                             while(true) {
                                                boolean var12 = false;

                                                while(var4 != var7) {
                                                   char var3;
                                                   if (var12) {
                                                      var3 = var0.charAt(var4);
                                                      if (var3 != '"' && var3 != '\'' && var3 != '\\') {
                                                         var13.append(var3);
                                                      } else {
                                                         var13.setCharAt(var13.length() - 1, var3);
                                                      }

                                                      ++var4;
                                                      continue label81;
                                                   }

                                                   var5 = var4 + 1;
                                                   var3 = var0.charAt(var4);
                                                   if (var3 == var8) {
                                                      var10 = var13.toString();
                                                      var9 = var11;
                                                      var4 = var5;
                                                      break label118;
                                                   }

                                                   var13.append(var3);
                                                   if (var3 == '\\') {
                                                      var4 = var5;
                                                      var12 = true;
                                                   } else {
                                                      var4 = var5;
                                                   }
                                                }

                                                var9 = var13.toString();
                                                break;
                                             }
                                          }

                                          var10 = var9;
                                       }

                                       var9 = var11;
                                       break label118;
                                    }

                                    var6 = var5 + 1;
                                    var5 = var6;
                                    if (var6 != var7) {
                                       continue;
                                    }

                                    var9 = var0.substring(var4);
                                    var5 = var6;
                                    break;
                                 }

                                 var9 = var0.substring(var4, var5);
                                 break;
                              }

                              var10 = null;
                              var4 = var5;
                           }
                        }

                        var1.add(var9);
                        var2.add(var10);
                        continue label112;
                     }

                     ++var4;
                  }

                  return;
            }
         }

         ++var4;
      }

   }

   private DefaultCookie initCookie(String var1, String var2) {
      if (var1 != null && var1.length() != 0) {
         if (var2 == null) {
            this.logger.debug("Skipping cookie with null value");
            return null;
         } else {
            CharSequence var5 = CookieUtil.unwrapValue(var2);
            if (var5 == null) {
               this.logger.debug("Skipping cookie because starting quotes are not properly balanced in '{}'", (Object)var5);
               return null;
            } else {
               int var3;
               if (this.strict) {
                  var3 = CookieUtil.firstInvalidCookieNameOctet(var1);
                  if (var3 >= 0) {
                     if (this.logger.isDebugEnabled()) {
                        this.logger.debug("Skipping cookie because name '{}' contains invalid char '{}'", var1, var1.charAt(var3));
                     }

                     return null;
                  }
               }

               boolean var4;
               if (var5.length() != var2.length()) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (this.strict) {
                  var3 = CookieUtil.firstInvalidCookieValueOctet(var5);
                  if (var3 >= 0) {
                     if (this.logger.isDebugEnabled()) {
                        this.logger.debug("Skipping cookie because value '{}' contains invalid char '{}'", var5, var5.charAt(var3));
                     }

                     return null;
                  }
               }

               DefaultCookie var6 = new DefaultCookie(var1, var5.toString());
               var6.setWrap(var4);
               return var6;
            }
         }
      } else {
         this.logger.debug("Skipping cookie with null name");
         return null;
      }
   }
}
