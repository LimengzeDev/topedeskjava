package com.google.android.gms.common.server.response;

import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class FastParser<T extends FastJsonResponse> {
   private static final char[] zaqg = new char[]{'u', 'l', 'l'};
   private static final char[] zaqh = new char[]{'r', 'u', 'e'};
   private static final char[] zaqi = new char[]{'r', 'u', 'e', '"'};
   private static final char[] zaqj = new char[]{'a', 'l', 's', 'e'};
   private static final char[] zaqk = new char[]{'a', 'l', 's', 'e', '"'};
   private static final char[] zaql = new char[]{'\n'};
   private static final zaa<Integer> zaqn = new com.google.android.gms.common.server.response.zaa();
   private static final zaa<Long> zaqo = new zab();
   private static final zaa<Float> zaqp = new zac();
   private static final zaa<Double> zaqq = new zad();
   private static final zaa<Boolean> zaqr = new zae();
   private static final zaa<String> zaqs = new zaf();
   private static final zaa<BigInteger> zaqt = new zag();
   private static final zaa<BigDecimal> zaqu = new zah();
   private final char[] zaqb = new char[1];
   private final char[] zaqc = new char[32];
   private final char[] zaqd = new char[1024];
   private final StringBuilder zaqe = new StringBuilder(32);
   private final StringBuilder zaqf = new StringBuilder(1024);
   private final Stack<Integer> zaqm = new Stack();

   // $FF: synthetic method
   static int zaa(FastParser var0, BufferedReader var1) throws ParseException, IOException {
      return var0.zad(var1);
   }

   private final int zaa(BufferedReader var1, char[] var2) throws ParseException, IOException {
      char var3 = this.zaj(var1);
      if (var3 == 0) {
         throw new ParseException("Unexpected EOF");
      } else if (var3 != ',') {
         if (var3 == 'n') {
            this.zab(var1, zaqg);
            return 0;
         } else {
            var1.mark(1024);
            int var4;
            int var6;
            if (var3 == '"') {
               var4 = 0;
               boolean var5 = false;

               while(true) {
                  var6 = var4;
                  if (var4 >= var2.length) {
                     break;
                  }

                  var6 = var4;
                  if (var1.read(var2, var4, 1) == -1) {
                     break;
                  }

                  var3 = var2[var4];
                  if (Character.isISOControl(var3)) {
                     throw new ParseException("Unexpected control character while reading string");
                  }

                  if (var3 == '"' && !var5) {
                     var1.reset();
                     var1.skip((long)(var4 + 1));
                     return var4;
                  }

                  if (var3 == '\\') {
                     var5 ^= true;
                  } else {
                     var5 = false;
                  }

                  ++var4;
               }
            } else {
               var2[0] = var3;
               var4 = 1;

               while(true) {
                  var6 = var4;
                  if (var4 >= var2.length) {
                     break;
                  }

                  var6 = var4;
                  if (var1.read(var2, var4, 1) == -1) {
                     break;
                  }

                  if (var2[var4] == '}' || var2[var4] == ',' || Character.isWhitespace(var2[var4]) || var2[var4] == ']') {
                     var1.reset();
                     var1.skip((long)(var4 - 1));
                     var2[var4] = 0;
                     return var4;
                  }

                  ++var4;
               }
            }

            if (var6 == var2.length) {
               throw new ParseException("Absurdly long value");
            } else {
               throw new ParseException("Unexpected EOF");
            }
         }
      } else {
         throw new ParseException("Missing value");
      }
   }

   private final String zaa(BufferedReader var1) throws ParseException, IOException {
      this.zaqm.push(2);
      char var2 = this.zaj(var1);
      if (var2 != '"') {
         if (var2 != ']') {
            if (var2 == '}') {
               this.zak(2);
               return null;
            } else {
               StringBuilder var4 = new StringBuilder(19);
               var4.append("Unexpected token: ");
               var4.append(var2);
               throw new ParseException(var4.toString());
            }
         } else {
            this.zak(2);
            this.zak(1);
            this.zak(5);
            return null;
         }
      } else {
         this.zaqm.push(3);
         String var3 = zab(var1, this.zaqc, this.zaqe, (char[])null);
         this.zak(3);
         if (this.zaj(var1) == ':') {
            return var3;
         } else {
            throw new ParseException("Expected key/value separator");
         }
      }
   }

   private final String zaa(BufferedReader var1, char[] var2, StringBuilder var3, char[] var4) throws ParseException, IOException {
      char var5 = this.zaj(var1);
      if (var5 != '"') {
         if (var5 == 'n') {
            this.zab(var1, zaqg);
            return null;
         } else {
            throw new ParseException("Expected string");
         }
      } else {
         return zab(var1, var2, var3, var4);
      }
   }

   private final <T extends FastJsonResponse> ArrayList<T> zaa(BufferedReader var1, FastJsonResponse.Field<?, ?> var2) throws ParseException, IOException {
      ArrayList var4 = new ArrayList();
      char var3 = this.zaj(var1);
      if (var3 == ']') {
         this.zak(5);
         return var4;
      } else if (var3 == 'n') {
         this.zab(var1, zaqg);
         this.zak(5);
         return null;
      } else {
         StringBuilder var8;
         if (var3 != '{') {
            var8 = new StringBuilder(19);
            var8.append("Unexpected token: ");
            var8.append(var3);
            throw new ParseException(var8.toString());
         } else {
            this.zaqm.push(1);

            while(true) {
               try {
                  FastJsonResponse var5 = var2.zacp();
                  if (!this.zaa(var1, var5)) {
                     return var4;
                  }

                  var4.add(var5);
               } catch (InstantiationException var6) {
                  throw new ParseException("Error instantiating inner object", var6);
               } catch (IllegalAccessException var7) {
                  throw new ParseException("Error instantiating inner object", var7);
               }

               var3 = this.zaj(var1);
               if (var3 != ',') {
                  if (var3 == ']') {
                     this.zak(5);
                     return var4;
                  }

                  var8 = new StringBuilder(19);
                  var8.append("Unexpected token: ");
                  var8.append(var3);
                  throw new ParseException(var8.toString());
               }

               if (this.zaj(var1) != '{') {
                  throw new ParseException("Expected start of next object in array");
               }

               this.zaqm.push(1);
            }
         }
      }
   }

   private final <O> ArrayList<O> zaa(BufferedReader var1, zaa<O> var2) throws ParseException, IOException {
      char var3 = this.zaj(var1);
      if (var3 == 'n') {
         this.zab(var1, zaqg);
         return null;
      } else if (var3 == '[') {
         this.zaqm.push(5);
         ArrayList var4 = new ArrayList();

         while(true) {
            var1.mark(1024);
            var3 = this.zaj(var1);
            if (var3 == 0) {
               throw new ParseException("Unexpected EOF");
            }

            if (var3 != ',') {
               if (var3 == ']') {
                  this.zak(5);
                  return var4;
               }

               var1.reset();
               var4.add(var2.zah(this, var1));
            }
         }
      } else {
         throw new ParseException("Expected start of array");
      }
   }

   // $FF: synthetic method
   static boolean zaa(FastParser var0, BufferedReader var1, boolean var2) throws ParseException, IOException {
      return var0.zaa(var1, false);
   }

   private final boolean zaa(BufferedReader var1, FastJsonResponse var2) throws ParseException, IOException {
      Map var7 = var2.getFieldMappings();
      String var5 = this.zaa(var1);
      Integer var6 = 1;
      if (var5 == null) {
         this.zak(1);
         return false;
      } else {
         while(true) {
            while(var5 != null) {
               FastJsonResponse.Field var8 = (FastJsonResponse.Field)var7.get(var5);
               if (var8 != null) {
                  this.zaqm.push(4);
                  char var3;
                  int var4;
                  StringBuilder var12;
                  switch (var8.zapr) {
                     case 0:
                        if (var8.zaps) {
                           var2.zaa(var8, this.zaa(var1, zaqn));
                        } else {
                           var2.zaa(var8, this.zad(var1));
                        }
                        break;
                     case 1:
                        if (var8.zaps) {
                           var2.zab(var8, this.zaa(var1, zaqt));
                        } else {
                           var2.zaa(var8, this.zaf(var1));
                        }
                        break;
                     case 2:
                        if (var8.zaps) {
                           var2.zac(var8, this.zaa(var1, zaqo));
                        } else {
                           var2.zaa(var8, this.zae(var1));
                        }
                        break;
                     case 3:
                        if (var8.zaps) {
                           var2.zad(var8, this.zaa(var1, zaqp));
                        } else {
                           var2.zaa(var8, this.zag(var1));
                        }
                        break;
                     case 4:
                        if (var8.zaps) {
                           var2.zae(var8, this.zaa(var1, zaqq));
                        } else {
                           var2.zaa(var8, this.zah(var1));
                        }
                        break;
                     case 5:
                        if (var8.zaps) {
                           var2.zaf(var8, this.zaa(var1, zaqu));
                        } else {
                           var2.zaa(var8, this.zai(var1));
                        }
                        break;
                     case 6:
                        if (var8.zaps) {
                           var2.zag(var8, this.zaa(var1, zaqr));
                        } else {
                           var2.zaa(var8, this.zaa(var1, false));
                        }
                        break;
                     case 7:
                        if (var8.zaps) {
                           var2.zah(var8, this.zaa(var1, zaqs));
                        } else {
                           var2.zaa(var8, this.zac(var1));
                        }
                        break;
                     case 8:
                        var2.zaa(var8, Base64Utils.decode(this.zaa(var1, this.zaqd, this.zaqf, zaql)));
                        break;
                     case 9:
                        var2.zaa(var8, Base64Utils.decodeUrlSafe(this.zaa(var1, this.zaqd, this.zaqf, zaql)));
                        break;
                     case 10:
                        var4 = this.zaj(var1);
                        HashMap var15;
                        if (var4 == 110) {
                           this.zab(var1, zaqg);
                           var15 = null;
                        } else {
                           if (var4 != 123) {
                              throw new ParseException("Expected start of a map object");
                           }

                           this.zaqm.push(var6);
                           var15 = new HashMap();

                           while(true) {
                              var4 = this.zaj(var1);
                              if (var4 == 0) {
                                 throw new ParseException("Unexpected EOF");
                              }

                              if (var4 != 34) {
                                 if (var4 == 125) {
                                    this.zak(1);
                                    break;
                                 }
                              } else {
                                 String var9 = zab(var1, this.zaqc, this.zaqe, (char[])null);
                                 String var13;
                                 if (this.zaj(var1) != ':') {
                                    var13 = String.valueOf(var9);
                                    if (var13.length() != 0) {
                                       var13 = "No map value found for key ".concat(var13);
                                    } else {
                                       var13 = new String("No map value found for key ");
                                    }

                                    throw new ParseException(var13);
                                 }

                                 if (this.zaj(var1) != '"') {
                                    var13 = String.valueOf(var9);
                                    if (var13.length() != 0) {
                                       var13 = "Expected String value for key ".concat(var13);
                                    } else {
                                       var13 = new String("Expected String value for key ");
                                    }

                                    throw new ParseException(var13);
                                 }

                                 var15.put(var9, zab(var1, this.zaqc, this.zaqe, (char[])null));
                                 var3 = this.zaj(var1);
                                 if (var3 != ',') {
                                    if (var3 != '}') {
                                       var12 = new StringBuilder(48);
                                       var12.append("Unexpected character while parsing string map: ");
                                       var12.append(var3);
                                       throw new ParseException(var12.toString());
                                    }

                                    this.zak(1);
                                    break;
                                 }
                              }
                           }
                        }

                        var2.zaa((FastJsonResponse.Field)var8, (Map)var15);
                        break;
                     case 11:
                        if (var8.zaps) {
                           var4 = this.zaj(var1);
                           if (var4 == 110) {
                              this.zab(var1, zaqg);
                              var2.addConcreteTypeArrayInternal(var8, var8.zapv, (ArrayList)null);
                           } else {
                              this.zaqm.push(5);
                              if (var4 != 91) {
                                 throw new ParseException("Expected array start");
                              }

                              var2.addConcreteTypeArrayInternal(var8, var8.zapv, this.zaa(var1, var8));
                           }
                        } else {
                           var4 = this.zaj(var1);
                           if (var4 == 110) {
                              this.zab(var1, zaqg);
                              var2.addConcreteTypeInternal(var8, var8.zapv, (FastJsonResponse)null);
                           } else {
                              this.zaqm.push(var6);
                              if (var4 != 123) {
                                 throw new ParseException("Expected start of object");
                              }

                              try {
                                 FastJsonResponse var14 = var8.zacp();
                                 this.zaa(var1, var14);
                                 var2.addConcreteTypeInternal(var8, var8.zapv, var14);
                              } catch (InstantiationException var10) {
                                 throw new ParseException("Error instantiating inner object", var10);
                              } catch (IllegalAccessException var11) {
                                 throw new ParseException("Error instantiating inner object", var11);
                              }
                           }
                        }
                        break;
                     default:
                        var4 = var8.zapr;
                        var12 = new StringBuilder(30);
                        var12.append("Invalid field type ");
                        var12.append(var4);
                        throw new ParseException(var12.toString());
                  }

                  this.zak(4);
                  this.zak(2);
                  var3 = this.zaj(var1);
                  if (var3 != ',') {
                     if (var3 != '}') {
                        var12 = new StringBuilder(55);
                        var12.append("Expected end of object or field separator, but found: ");
                        var12.append(var3);
                        throw new ParseException(var12.toString());
                     }

                     var5 = null;
                  } else {
                     var5 = this.zaa(var1);
                  }
               } else {
                  var5 = this.zab(var1);
               }
            }

            this.zak(1);
            return true;
         }
      }
   }

   private final boolean zaa(BufferedReader var1, boolean var2) throws ParseException, IOException {
      while(true) {
         char var3 = this.zaj(var1);
         if (var3 != '"') {
            char[] var4;
            if (var3 != 'f') {
               if (var3 != 'n') {
                  if (var3 == 't') {
                     if (var2) {
                        var4 = zaqi;
                     } else {
                        var4 = zaqh;
                     }

                     this.zab(var1, var4);
                     return true;
                  }

                  StringBuilder var5 = new StringBuilder(19);
                  var5.append("Unexpected token: ");
                  var5.append(var3);
                  throw new ParseException(var5.toString());
               }

               this.zab(var1, zaqg);
               return false;
            }

            if (var2) {
               var4 = zaqk;
            } else {
               var4 = zaqj;
            }

            this.zab(var1, var4);
            return false;
         }

         if (var2) {
            throw new ParseException("No boolean value found in string");
         }

         var2 = true;
      }
   }

   // $FF: synthetic method
   static long zab(FastParser var0, BufferedReader var1) throws ParseException, IOException {
      return var0.zae(var1);
   }

   private final String zab(BufferedReader var1) throws ParseException, IOException {
      var1.mark(1024);
      char var3 = this.zaj(var1);
      char var2;
      StringBuilder var7;
      boolean var8;
      if (var3 == '"') {
         if (var1.read(this.zaqb) == -1) {
            throw new ParseException("Unexpected EOF while parsing string");
         }

         char var9 = this.zaqb[0];

         for(var8 = false; var9 != '"' || var8; var9 = var2) {
            if (var9 == '\\') {
               var8 ^= true;
            } else {
               var8 = false;
            }

            if (var1.read(this.zaqb) == -1) {
               throw new ParseException("Unexpected EOF while parsing string");
            }

            var2 = this.zaqb[0];
            if (Character.isISOControl(var2)) {
               throw new ParseException("Unexpected control character while reading string");
            }
         }
      } else {
         if (var3 == ',') {
            throw new ParseException("Missing value");
         }

         int var4 = 1;
         if (var3 != '[') {
            if (var3 != '{') {
               var1.reset();
               this.zaa(var1, this.zaqd);
            } else {
               this.zaqm.push(1);
               var1.mark(32);
               var2 = this.zaj(var1);
               if (var2 == '}') {
                  this.zak(1);
               } else {
                  if (var2 != '"') {
                     var7 = new StringBuilder(18);
                     var7.append("Unexpected token ");
                     var7.append(var2);
                     throw new ParseException(var7.toString());
                  }

                  var1.reset();
                  this.zaa(var1);

                  while(this.zab(var1) != null) {
                  }

                  this.zak(1);
               }
            }
         } else {
            this.zaqm.push(5);
            var1.mark(32);
            if (this.zaj(var1) == ']') {
               this.zak(5);
            } else {
               var1.reset();
               var8 = false;
               boolean var5 = false;

               while(true) {
                  if (var4 <= 0) {
                     this.zak(5);
                     break;
                  }

                  var2 = this.zaj(var1);
                  if (var2 == 0) {
                     throw new ParseException("Unexpected EOF while parsing array");
                  }

                  if (Character.isISOControl(var2)) {
                     throw new ParseException("Unexpected control character while reading array");
                  }

                  boolean var6 = var5;
                  if (var2 == '"') {
                     var6 = var5;
                     if (!var8) {
                        var6 = var5 ^ true;
                     }
                  }

                  int var10 = var4;
                  if (var2 == '[') {
                     var10 = var4;
                     if (!var6) {
                        var10 = var4 + 1;
                     }
                  }

                  var4 = var10;
                  if (var2 == ']') {
                     var4 = var10;
                     if (!var6) {
                        var4 = var10 - 1;
                     }
                  }

                  if (var2 == '\\' && var6) {
                     var8 ^= true;
                     var5 = var6;
                  } else {
                     var8 = false;
                     var5 = var6;
                  }
               }
            }
         }
      }

      var2 = this.zaj(var1);
      if (var2 != ',') {
         if (var2 == '}') {
            this.zak(2);
            return null;
         } else {
            var7 = new StringBuilder(18);
            var7.append("Unexpected token ");
            var7.append(var2);
            throw new ParseException(var7.toString());
         }
      } else {
         this.zak(2);
         return this.zaa(var1);
      }
   }

   private static String zab(BufferedReader var0, char[] var1, StringBuilder var2, char[] var3) throws ParseException, IOException {
      var2.setLength(0);
      var0.mark(var1.length);
      boolean var7 = false;
      boolean var5 = false;

      while(true) {
         int var9 = var0.read(var1);
         if (var9 == -1) {
            throw new ParseException("Unexpected EOF while parsing string");
         }

         boolean var10;
         for(int var6 = 0; var6 < var9; var5 = var10) {
            char var4 = var1[var6];
            if (Character.isISOControl(var4)) {
               label54: {
                  if (var3 != null) {
                     for(int var8 = 0; var8 < var3.length; ++var8) {
                        if (var3[var8] == var4) {
                           var10 = true;
                           break label54;
                        }
                     }
                  }

                  var10 = false;
               }

               if (!var10) {
                  throw new ParseException("Unexpected control character while reading string");
               }
            }

            if (var4 == '"' && !var7) {
               var2.append(var1, 0, var6);
               var0.reset();
               var0.skip((long)(var6 + 1));
               if (var5) {
                  return JsonUtils.unescapeString(var2.toString());
               }

               return var2.toString();
            }

            if (var4 == '\\') {
               var5 = var7 ^ true;
               var10 = true;
            } else {
               var7 = false;
               var10 = var5;
               var5 = var7;
            }

            ++var6;
            var7 = var5;
         }

         var2.append(var1, 0, var9);
         var0.mark(var1.length);
      }
   }

   private final void zab(BufferedReader var1, char[] var2) throws ParseException, IOException {
      int var5;
      for(int var3 = 0; var3 < var2.length; var3 += var5) {
         var5 = var1.read(this.zaqc, 0, var2.length - var3);
         if (var5 == -1) {
            throw new ParseException("Unexpected EOF");
         }

         for(int var4 = 0; var4 < var5; ++var4) {
            if (var2[var4 + var3] != this.zaqc[var4]) {
               throw new ParseException("Unexpected character");
            }
         }
      }

   }

   // $FF: synthetic method
   static float zac(FastParser var0, BufferedReader var1) throws ParseException, IOException {
      return var0.zag(var1);
   }

   private final String zac(BufferedReader var1) throws ParseException, IOException {
      return this.zaa(var1, this.zaqc, this.zaqe, (char[])null);
   }

   // $FF: synthetic method
   static double zad(FastParser var0, BufferedReader var1) throws ParseException, IOException {
      return var0.zah(var1);
   }

   private final int zad(BufferedReader var1) throws ParseException, IOException {
      int var7 = this.zaa(var1, this.zaqd);
      int var3 = 0;
      if (var7 == 0) {
         return 0;
      } else {
         char[] var8 = this.zaqd;
         if (var7 > 0) {
            int var2;
            boolean var5;
            int var6;
            if (var8[0] == '-') {
               var6 = Integer.MIN_VALUE;
               var2 = 1;
               var5 = true;
            } else {
               var6 = -2147483647;
               var2 = 0;
               var5 = false;
            }

            int var4 = var2;
            if (var2 < var7) {
               var3 = Character.digit(var8[var2], 10);
               if (var3 < 0) {
                  throw new ParseException("Unexpected non-digit character");
               }

               var3 = -var3;
               var4 = var2 + 1;
            }

            while(var4 < var7) {
               var2 = Character.digit(var8[var4], 10);
               if (var2 < 0) {
                  throw new ParseException("Unexpected non-digit character");
               }

               if (var3 < -214748364) {
                  throw new ParseException("Number too large");
               }

               var3 *= 10;
               if (var3 < var6 + var2) {
                  throw new ParseException("Number too large");
               }

               var3 -= var2;
               ++var4;
            }

            if (var5) {
               if (var4 > 1) {
                  return var3;
               } else {
                  throw new ParseException("No digits to parse");
               }
            } else {
               return -var3;
            }
         } else {
            throw new ParseException("No number to parse");
         }
      }
   }

   private final long zae(BufferedReader var1) throws ParseException, IOException {
      int var5 = this.zaa(var1, this.zaqd);
      long var6 = 0L;
      if (var5 == 0) {
         return 0L;
      } else {
         char[] var12 = this.zaqd;
         if (var5 > 0) {
            int var2 = 0;
            boolean var4;
            long var8;
            if (var12[0] == '-') {
               var8 = Long.MIN_VALUE;
               var2 = 1;
               var4 = true;
            } else {
               var8 = -9223372036854775807L;
               var4 = false;
            }

            int var3 = var2;
            if (var2 < var5) {
               var3 = Character.digit(var12[var2], 10);
               if (var3 < 0) {
                  throw new ParseException("Unexpected non-digit character");
               }

               var6 = (long)(-var3);
               var3 = var2 + 1;
            }

            while(var3 < var5) {
               var2 = Character.digit(var12[var3], 10);
               if (var2 < 0) {
                  throw new ParseException("Unexpected non-digit character");
               }

               if (var6 < -922337203685477580L) {
                  throw new ParseException("Number too large");
               }

               var6 *= 10L;
               long var10 = (long)var2;
               if (var6 < var8 + var10) {
                  throw new ParseException("Number too large");
               }

               var6 -= var10;
               ++var3;
            }

            if (var4) {
               if (var3 > 1) {
                  return var6;
               } else {
                  throw new ParseException("No digits to parse");
               }
            } else {
               return -var6;
            }
         } else {
            throw new ParseException("No number to parse");
         }
      }
   }

   // $FF: synthetic method
   static String zae(FastParser var0, BufferedReader var1) throws ParseException, IOException {
      return var0.zac(var1);
   }

   // $FF: synthetic method
   static BigInteger zaf(FastParser var0, BufferedReader var1) throws ParseException, IOException {
      return var0.zaf(var1);
   }

   private final BigInteger zaf(BufferedReader var1) throws ParseException, IOException {
      int var2 = this.zaa(var1, this.zaqd);
      return var2 == 0 ? null : new BigInteger(new String(this.zaqd, 0, var2));
   }

   private final float zag(BufferedReader var1) throws ParseException, IOException {
      int var2 = this.zaa(var1, this.zaqd);
      return var2 == 0 ? 0.0F : Float.parseFloat(new String(this.zaqd, 0, var2));
   }

   // $FF: synthetic method
   static BigDecimal zag(FastParser var0, BufferedReader var1) throws ParseException, IOException {
      return var0.zai(var1);
   }

   private final double zah(BufferedReader var1) throws ParseException, IOException {
      int var2 = this.zaa(var1, this.zaqd);
      return var2 == 0 ? 0.0 : Double.parseDouble(new String(this.zaqd, 0, var2));
   }

   private final BigDecimal zai(BufferedReader var1) throws ParseException, IOException {
      int var2 = this.zaa(var1, this.zaqd);
      return var2 == 0 ? null : new BigDecimal(new String(this.zaqd, 0, var2));
   }

   private final char zaj(BufferedReader var1) throws ParseException, IOException {
      if (var1.read(this.zaqb) == -1) {
         return '\u0000';
      } else {
         do {
            if (!Character.isWhitespace(this.zaqb[0])) {
               return this.zaqb[0];
            }
         } while(var1.read(this.zaqb) != -1);

         return '\u0000';
      }
   }

   private final void zak(int var1) throws ParseException {
      StringBuilder var3;
      if (!this.zaqm.isEmpty()) {
         int var2 = (Integer)this.zaqm.pop();
         if (var2 != var1) {
            var3 = new StringBuilder(46);
            var3.append("Expected state ");
            var3.append(var1);
            var3.append(" but had ");
            var3.append(var2);
            throw new ParseException(var3.toString());
         }
      } else {
         var3 = new StringBuilder(46);
         var3.append("Expected state ");
         var3.append(var1);
         var3.append(" but had empty stack");
         throw new ParseException(var3.toString());
      }
   }

   public void parse(InputStream param1, T param2) throws ParseException {
      // $FF: Couldn't be decompiled
   }

   public static class ParseException extends Exception {
      public ParseException(String var1) {
         super(var1);
      }

      public ParseException(String var1, Throwable var2) {
         super(var1, var2);
      }

      public ParseException(Throwable var1) {
         super(var1);
      }
   }

   private interface zaa<O> {
      O zah(FastParser var1, BufferedReader var2) throws ParseException, IOException;
   }
}
