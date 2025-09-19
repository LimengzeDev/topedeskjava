package okio.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u001e\u0010\u0003\u001a\u00020\u0002*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"},
   d2 = {"commonAsUtf8ToByteArray", "", "", "commonToUtf8String", "beginIndex", "", "endIndex", "okio"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class _Utf8Kt {
   public static final byte[] commonAsUtf8ToByteArray(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      byte[] var9 = new byte[var0.length() * 4];
      int var4 = var0.length();
      byte[] var10;
      if (var4 > 0) {
         int var2 = 0;

         while(true) {
            int var3 = var2 + 1;
            int var5 = var0.charAt(var2);
            if (Intrinsics.compare(var5, 128) >= 0) {
               int var6 = var0.length();
               var4 = var2;
               var3 = var2;

               while(true) {
                  while(var3 < var6) {
                     int var7 = var0.charAt(var3);
                     byte var1;
                     if (Intrinsics.compare(var7, 128) < 0) {
                        var1 = (byte)var7;
                        var2 = var4 + 1;
                        var9[var4] = var1;
                        var4 = var3 + 1;
                        var3 = var2;
                        var2 = var4;

                        while(true) {
                           var5 = var3;
                           var3 = var2;
                           var4 = var5;
                           if (var2 >= var6) {
                              break;
                           }

                           var3 = var2;
                           var4 = var5;
                           if (Intrinsics.compare(var0.charAt(var2), 128) >= 0) {
                              break;
                           }

                           var1 = (byte)var0.charAt(var2);
                           var3 = var5 + 1;
                           var9[var5] = var1;
                           ++var2;
                        }
                     } else {
                        label63: {
                           if (Intrinsics.compare(var7, 2048) < 0) {
                              var1 = (byte)(var7 >> 6 | 192);
                              var5 = var4 + 1;
                              var9[var4] = var1;
                              var1 = (byte)(var7 & 63 | 128);
                              var2 = var5 + 1;
                              var9[var5] = var1;
                           } else {
                              boolean var13 = true;
                              boolean var11;
                              if (55296 <= var7 && var7 <= 57343) {
                                 var11 = true;
                              } else {
                                 var11 = false;
                              }

                              if (!var11) {
                                 var1 = (byte)(var7 >> 12 | 224);
                                 var2 = var4 + 1;
                                 var9[var4] = var1;
                                 var1 = (byte)(var7 >> 6 & 63 | 128);
                                 var4 = var2 + 1;
                                 var9[var2] = var1;
                                 var1 = (byte)(var7 & 63 | 128);
                                 var2 = var4 + 1;
                                 var9[var4] = var1;
                              } else {
                                 if (Intrinsics.compare(var7, 56319) <= 0) {
                                    int var8 = var3 + 1;
                                    if (var6 > var8) {
                                       char var12 = var0.charAt(var8);
                                       if ('\udc00' <= var12 && var12 <= '\udfff') {
                                          var11 = var13;
                                       } else {
                                          var11 = false;
                                       }

                                       if (var11) {
                                          var2 = (var7 << 10) + var0.charAt(var8) - 56613888;
                                          var1 = (byte)(var2 >> 18 | 240);
                                          var5 = var4 + 1;
                                          var9[var4] = var1;
                                          var1 = (byte)(var2 >> 12 & 63 | 128);
                                          var7 = var5 + 1;
                                          var9[var5] = var1;
                                          var1 = (byte)(var2 >> 6 & 63 | 128);
                                          var4 = var7 + 1;
                                          var9[var7] = var1;
                                          var1 = (byte)(var2 & 63 | 128);
                                          var2 = var4 + 1;
                                          var9[var4] = var1;
                                          var3 += 2;
                                          break label63;
                                       }
                                    }
                                 }

                                 var2 = var4 + 1;
                                 var9[var4] = 63;
                              }
                           }

                           ++var3;
                        }

                        var4 = var2;
                     }
                  }

                  var10 = Arrays.copyOf(var9, var4);
                  Intrinsics.checkNotNullExpressionValue(var10, "java.util.Arrays.copyOf(this, newSize)");
                  return var10;
               }
            }

            var9[var2] = (byte)var5;
            if (var3 >= var4) {
               break;
            }

            var2 = var3;
         }
      }

      var10 = Arrays.copyOf(var9, var0.length());
      Intrinsics.checkNotNullExpressionValue(var10, "java.util.Arrays.copyOf(this, newSize)");
      return var10;
   }

   public static final String commonToUtf8String(byte[] var0, int var1, int var2) {
      int var4 = var1;
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var1 >= 0 && var2 <= var0.length && var1 <= var2) {
         char[] var18 = new char[var2 - var1];
         var1 = 0;

         while(true) {
            while(var4 < var2) {
               int var5 = var0[var4];
               char var3;
               int var6;
               if (var5 >= 0) {
                  var3 = (char)var5;
                  var5 = var1 + 1;
                  var18[var1] = var3;
                  ++var4;
                  var1 = var5;
                  var5 = var4;

                  while(true) {
                     var6 = var1;
                     var4 = var5;
                     var1 = var1;
                     if (var5 >= var2) {
                        break;
                     }

                     var4 = var5;
                     var1 = var6;
                     if (var0[var5] < 0) {
                        break;
                     }

                     var3 = (char)var0[var5];
                     var1 = var6 + 1;
                     var18[var6] = var3;
                     ++var5;
                  }
               } else {
                  byte var19;
                  label189: {
                     label188: {
                        label187: {
                           byte var7;
                           Unit var11;
                           boolean var12;
                           if (var5 >> 5 == -2) {
                              var5 = var4 + 1;
                              if (var2 <= var5) {
                                 var3 = (char)'�';
                                 var5 = var1 + 1;
                                 var18[var1] = var3;
                                 var1 = var5;
                              } else {
                                 var6 = var0[var4];
                                 var7 = var0[var5];
                                 if ((var7 & 192) == 128) {
                                    var12 = true;
                                 } else {
                                    var12 = false;
                                 }

                                 if (var12) {
                                    var5 = var7 ^ 3968 ^ var6 << 6;
                                    if (var5 < 128) {
                                       var3 = (char)'�';
                                       var5 = var1 + 1;
                                       var18[var1] = var3;
                                       var1 = var5;
                                    } else {
                                       var3 = (char)var5;
                                       var5 = var1 + 1;
                                       var18[var1] = var3;
                                       var1 = var5;
                                    }

                                    var11 = Unit.INSTANCE;
                                    break label187;
                                 }

                                 var3 = (char)'�';
                                 var5 = var1 + 1;
                                 var18[var1] = var3;
                                 var1 = var5;
                              }

                              var11 = Unit.INSTANCE;
                           } else {
                              boolean var14;
                              byte var15;
                              byte var16;
                              if (var5 >> 4 == -2) {
                                 int var8 = var4 + 2;
                                 if (var2 <= var8) {
                                    var3 = (char)'�';
                                    var5 = var1 + 1;
                                    var18[var1] = var3;
                                    var11 = Unit.INSTANCE;
                                    var6 = var4 + 1;
                                    var1 = var5;
                                    if (var2 > var6) {
                                       if ((var0[var6] & 192) == 128) {
                                          var14 = true;
                                       } else {
                                          var14 = false;
                                       }

                                       var1 = var5;
                                       if (var14) {
                                          break label187;
                                       }

                                       var1 = var5;
                                    }
                                 } else {
                                    var7 = var0[var4];
                                    var15 = var0[var4 + 1];
                                    if ((var15 & 192) == 128) {
                                       var12 = true;
                                    } else {
                                       var12 = false;
                                    }

                                    if (var12) {
                                       var16 = var0[var8];
                                       if ((var16 & 192) == 128) {
                                          var12 = true;
                                       } else {
                                          var12 = false;
                                       }

                                       if (var12) {
                                          var6 = var16 ^ -123008 ^ var15 << 6 ^ var7 << 12;
                                          if (var6 < 2048) {
                                             var3 = (char)'�';
                                             var5 = var1 + 1;
                                             var18[var1] = var3;
                                             var1 = var5;
                                          } else {
                                             if (55296 <= var6 && var6 <= 57343) {
                                                var12 = true;
                                             } else {
                                                var12 = false;
                                             }

                                             if (var12) {
                                                var3 = (char)'�';
                                                var5 = var1 + 1;
                                                var18[var1] = var3;
                                                var1 = var5;
                                             } else {
                                                var3 = (char)var6;
                                                var5 = var1 + 1;
                                                var18[var1] = var3;
                                                var1 = var5;
                                             }
                                          }

                                          var11 = Unit.INSTANCE;
                                          break label188;
                                       }

                                       var3 = (char)'�';
                                       var5 = var1 + 1;
                                       var18[var1] = var3;
                                       var11 = Unit.INSTANCE;
                                       var1 = var5;
                                       break label187;
                                    }

                                    var3 = (char)'�';
                                    var5 = var1 + 1;
                                    var18[var1] = var3;
                                    var11 = Unit.INSTANCE;
                                    var1 = var5;
                                 }
                              } else {
                                 if (var5 >> 3 != -2) {
                                    var18[var1] = '�';
                                    ++var4;
                                    ++var1;
                                    continue;
                                 }

                                 int var9 = var4 + 3;
                                 if (var2 <= var9) {
                                    var5 = var1 + 1;
                                    var18[var1] = '�';
                                    var11 = Unit.INSTANCE;
                                    var6 = var4 + 1;
                                    var1 = var5;
                                    if (var2 > var6) {
                                       boolean var13;
                                       if ((var0[var6] & 192) == 128) {
                                          var13 = true;
                                       } else {
                                          var13 = false;
                                       }

                                       if (var13) {
                                          var6 = var4 + 2;
                                          var1 = var5;
                                          if (var2 > var6) {
                                             if ((var0[var6] & 192) == 128) {
                                                var14 = true;
                                             } else {
                                                var14 = false;
                                             }

                                             var1 = var5;
                                             if (var14) {
                                                break label188;
                                             }

                                             var1 = var5;
                                          }
                                          break label187;
                                       }

                                       var1 = var5;
                                    }
                                 } else {
                                    var7 = var0[var4];
                                    var15 = var0[var4 + 1];
                                    if ((var15 & 192) == 128) {
                                       var12 = true;
                                    } else {
                                       var12 = false;
                                    }

                                    if (var12) {
                                       var16 = var0[var4 + 2];
                                       if ((var16 & 192) == 128) {
                                          var12 = true;
                                       } else {
                                          var12 = false;
                                       }

                                       if (var12) {
                                          byte var17 = var0[var9];
                                          if ((var17 & 192) == 128) {
                                             var12 = true;
                                          } else {
                                             var12 = false;
                                          }

                                          if (var12) {
                                             var6 = var17 ^ 3678080 ^ var16 << 6 ^ var15 << 12 ^ var7 << 18;
                                             if (var6 > 1114111) {
                                                var5 = var1 + 1;
                                                var18[var1] = '�';
                                                var1 = var5;
                                             } else {
                                                if (55296 <= var6 && var6 <= 57343) {
                                                   var12 = true;
                                                } else {
                                                   var12 = false;
                                                }

                                                if (var12) {
                                                   var5 = var1 + 1;
                                                   var18[var1] = '�';
                                                   var1 = var5;
                                                } else if (var6 < 65536) {
                                                   var5 = var1 + 1;
                                                   var18[var1] = '�';
                                                   var1 = var5;
                                                } else if (var6 != 65533) {
                                                   var3 = (char)((var6 >>> 10) + 'ퟀ');
                                                   var5 = var1 + 1;
                                                   var18[var1] = var3;
                                                   var3 = (char)((var6 & 1023) + '\udc00');
                                                   var1 = var5 + 1;
                                                   var18[var5] = var3;
                                                } else {
                                                   var5 = var1 + 1;
                                                   var18[var1] = '�';
                                                   var1 = var5;
                                                }
                                             }

                                             var11 = Unit.INSTANCE;
                                             var19 = 4;
                                             break label189;
                                          }

                                          var5 = var1 + 1;
                                          var18[var1] = '�';
                                          var11 = Unit.INSTANCE;
                                          var1 = var5;
                                          break label188;
                                       }

                                       var5 = var1 + 1;
                                       var18[var1] = '�';
                                       var11 = Unit.INSTANCE;
                                       var1 = var5;
                                       break label187;
                                    }

                                    var5 = var1 + 1;
                                    var18[var1] = '�';
                                    var11 = Unit.INSTANCE;
                                    var1 = var5;
                                 }
                              }
                           }

                           var19 = 1;
                           break label189;
                        }

                        var19 = 2;
                        break label189;
                     }

                     var19 = 3;
                  }

                  var4 += var19;
               }
            }

            return StringsKt.concatToString(var18, 0, var1);
         }
      } else {
         StringBuilder var10 = new StringBuilder();
         var10.append("size=");
         var10.append(var0.length);
         var10.append(" beginIndex=");
         var10.append(var1);
         var10.append(" endIndex=");
         var10.append(var2);
         throw new ArrayIndexOutOfBoundsException(var10.toString());
      }
   }

   // $FF: synthetic method
   public static String commonToUtf8String$default(byte[] var0, int var1, int var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = 0;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.length;
      }

      return commonToUtf8String(var0, var1, var2);
   }
}
