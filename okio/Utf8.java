package okio;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000D\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u0011\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0007H\u0080\b\u001a4\u0010\u0010\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u0017\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u0018\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u0019\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u001a\u001a\u00020\u0016*\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u001c\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a%\u0010\u001d\u001a\u00020\u001e*\u00020\u001b2\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0002\b\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "},
   d2 = {"HIGH_SURROGATE_HEADER", "", "LOG_SURROGATE_HEADER", "MASK_2BYTES", "MASK_3BYTES", "MASK_4BYTES", "REPLACEMENT_BYTE", "", "REPLACEMENT_CHARACTER", "", "REPLACEMENT_CODE_POINT", "isIsoControl", "", "codePoint", "isUtf8Continuation", "byte", "process2Utf8Bytes", "", "beginIndex", "endIndex", "yield", "Lkotlin/Function1;", "", "process3Utf8Bytes", "process4Utf8Bytes", "processUtf16Chars", "processUtf8Bytes", "", "processUtf8CodePoints", "utf8Size", "", "size", "okio"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class Utf8 {
   public static final int HIGH_SURROGATE_HEADER = 55232;
   public static final int LOG_SURROGATE_HEADER = 56320;
   public static final int MASK_2BYTES = 3968;
   public static final int MASK_3BYTES = -123008;
   public static final int MASK_4BYTES = 3678080;
   public static final byte REPLACEMENT_BYTE = 63;
   public static final char REPLACEMENT_CHARACTER = '�';
   public static final int REPLACEMENT_CODE_POINT = 65533;

   public static final boolean isIsoControl(int var0) {
      boolean var3 = true;
      boolean var1;
      if (var0 >= 0 && var0 <= 31) {
         var1 = true;
      } else {
         var1 = false;
      }

      boolean var2 = var3;
      if (!var1) {
         boolean var4;
         if (127 <= var0 && var0 <= 159) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      return var2;
   }

   public static final boolean isUtf8Continuation(byte var0) {
      boolean var1;
      if ((var0 & 192) == 128) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final int process2Utf8Bytes(byte[] var0, int var1, int var2, Function1<? super Integer, Unit> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "yield");
      int var4 = var1 + 1;
      Integer var5 = 65533;
      if (var2 <= var4) {
         var3.invoke(var5);
         return 1;
      } else {
         byte var7 = var0[var1];
         byte var8 = var0[var4];
         boolean var6;
         if ((var8 & 192) == 128) {
            var6 = true;
         } else {
            var6 = false;
         }

         if (!var6) {
            var3.invoke(var5);
            return 1;
         } else {
            var1 = var8 ^ 3968 ^ var7 << 6;
            if (var1 < 128) {
               var3.invoke(var5);
            } else {
               var3.invoke(var1);
            }

            return 2;
         }
      }
   }

   public static final int process3Utf8Bytes(byte[] var0, int var1, int var2, Function1<? super Integer, Unit> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "yield");
      int var6 = var1 + 2;
      boolean var4 = false;
      boolean var5 = false;
      Integer var7 = 65533;
      boolean var8;
      if (var2 <= var6) {
         var3.invoke(var7);
         int var10 = var1 + 1;
         if (var2 > var10) {
            var8 = var5;
            if ((var0[var10] & 192) == 128) {
               var8 = true;
            }

            if (var8) {
               return 2;
            }
         }

         return 1;
      } else {
         byte var9 = var0[var1];
         byte var11 = var0[var1 + 1];
         if ((var11 & 192) == 128) {
            var8 = true;
         } else {
            var8 = false;
         }

         if (!var8) {
            var3.invoke(var7);
            return 1;
         } else {
            byte var12 = var0[var6];
            if ((var12 & 192) == 128) {
               var8 = true;
            } else {
               var8 = false;
            }

            if (!var8) {
               var3.invoke(var7);
               return 2;
            } else {
               var2 = var12 ^ -123008 ^ var11 << 6 ^ var9 << 12;
               if (var2 < 2048) {
                  var3.invoke(var7);
               } else {
                  var8 = var4;
                  if (55296 <= var2) {
                     var8 = var4;
                     if (var2 <= 57343) {
                        var8 = true;
                     }
                  }

                  if (var8) {
                     var3.invoke(var7);
                  } else {
                     var3.invoke(var2);
                  }
               }

               return 3;
            }
         }
      }
   }

   public static final int process4Utf8Bytes(byte[] var0, int var1, int var2, Function1<? super Integer, Unit> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "yield");
      int var7 = var1 + 3;
      boolean var4 = false;
      boolean var5 = false;
      Integer var8 = 65533;
      boolean var9;
      if (var2 <= var7) {
         var3.invoke(var8);
         int var12 = var1 + 1;
         if (var2 > var12) {
            if ((var0[var12] & 192) == 128) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (var4) {
               var12 = var1 + 2;
               if (var2 > var12) {
                  var9 = var5;
                  if ((var0[var12] & 192) == 128) {
                     var9 = true;
                  }

                  if (var9) {
                     return 3;
                  }
               }

               return 2;
            }
         }

         return 1;
      } else {
         byte var13 = var0[var1];
         byte var6 = var0[var1 + 1];
         boolean var10;
         if ((var6 & 192) == 128) {
            var10 = true;
         } else {
            var10 = false;
         }

         if (!var10) {
            var3.invoke(var8);
            return 1;
         } else {
            byte var11 = var0[var1 + 2];
            if ((var11 & 192) == 128) {
               var9 = true;
            } else {
               var9 = false;
            }

            if (!var9) {
               var3.invoke(var8);
               return 2;
            } else {
               byte var14 = var0[var7];
               if ((var14 & 192) == 128) {
                  var9 = true;
               } else {
                  var9 = false;
               }

               if (!var9) {
                  var3.invoke(var8);
                  return 3;
               } else {
                  var2 = var14 ^ 3678080 ^ var11 << 6 ^ var6 << 12 ^ var13 << 18;
                  if (var2 > 1114111) {
                     var3.invoke(var8);
                  } else {
                     var9 = var4;
                     if (55296 <= var2) {
                        var9 = var4;
                        if (var2 <= 57343) {
                           var9 = true;
                        }
                     }

                     if (var9) {
                        var3.invoke(var8);
                     } else if (var2 < 65536) {
                        var3.invoke(var8);
                     } else {
                        var3.invoke(var2);
                     }
                  }

                  return 4;
               }
            }
         }
      }
   }

   public static final void processUtf16Chars(byte[] var0, int var1, int var2, Function1<? super Character, Unit> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "yield");

      while(true) {
         while(var1 < var2) {
            int var10 = var0[var1];
            int var12;
            if (var10 >= 0) {
               var3.invoke((char)var10);
               var12 = var1 + 1;

               while(true) {
                  var1 = var12;
                  if (var12 >= var2) {
                     break;
                  }

                  var1 = var12;
                  if (var0[var12] < 0) {
                     break;
                  }

                  var3.invoke((char)var0[var12]);
                  ++var12;
               }
            } else {
               byte var20;
               label167: {
                  label166: {
                     label165: {
                        boolean var9 = false;
                        boolean var7 = false;
                        boolean var8 = false;
                        boolean var6 = false;
                        boolean var5 = false;
                        char var4;
                        Unit var11;
                        int var13;
                        int var15;
                        byte var16;
                        if (var10 >> 5 == -2) {
                           var15 = var1 + 1;
                           if (var2 > var15) {
                              var13 = var0[var1];
                              var16 = var0[var15];
                              if ((var16 & 192) == 128) {
                                 var5 = true;
                              }

                              if (var5) {
                                 var12 = var16 ^ 3968 ^ var13 << 6;
                                 if (var12 < 128) {
                                    var4 = (char)'�';
                                 } else {
                                    var4 = (char)var12;
                                 }

                                 var3.invoke(var4);
                                 var11 = Unit.INSTANCE;
                                 break label165;
                              }
                           }

                           var3.invoke((char)'�');
                           var11 = Unit.INSTANCE;
                        } else {
                           byte var17;
                           byte var18;
                           if (var10 >> 4 == -2) {
                              var10 = var1 + 2;
                              if (var2 <= var10) {
                                 var3.invoke((char)'�');
                                 var11 = Unit.INSTANCE;
                                 var13 = var1 + 1;
                                 if (var2 > var13) {
                                    var5 = var9;
                                    if ((var0[var13] & 192) == 128) {
                                       var5 = true;
                                    }

                                    if (var5) {
                                       break label165;
                                    }
                                 }
                              } else {
                                 byte var14 = var0[var1];
                                 var17 = var0[var1 + 1];
                                 if ((var17 & 192) == 128) {
                                    var5 = true;
                                 } else {
                                    var5 = false;
                                 }

                                 if (var5) {
                                    var18 = var0[var10];
                                    if ((var18 & 192) == 128) {
                                       var5 = true;
                                    } else {
                                       var5 = false;
                                    }

                                    if (var5) {
                                       label131: {
                                          var13 = var18 ^ -123008 ^ var17 << 6 ^ var14 << 12;
                                          if (var13 >= 2048) {
                                             var5 = var7;
                                             if (55296 <= var13) {
                                                var5 = var7;
                                                if (var13 <= 57343) {
                                                   var5 = true;
                                                }
                                             }

                                             if (!var5) {
                                                var4 = (char)var13;
                                                break label131;
                                             }
                                          }

                                          var4 = (char)'�';
                                       }

                                       var3.invoke(var4);
                                       var11 = Unit.INSTANCE;
                                       break label166;
                                    }

                                    var3.invoke((char)'�');
                                    var11 = Unit.INSTANCE;
                                    break label165;
                                 }

                                 var3.invoke((char)'�');
                                 var11 = Unit.INSTANCE;
                              }
                           } else {
                              if (var10 >> 3 != -2) {
                                 var3.invoke('�');
                                 ++var1;
                                 continue;
                              }

                              var10 = var1 + 3;
                              if (var2 <= var10) {
                                 var3.invoke('�');
                                 var11 = Unit.INSTANCE;
                                 var12 = var1 + 1;
                                 if (var2 > var12) {
                                    if ((var0[var12] & 192) == 128) {
                                       var5 = true;
                                    } else {
                                       var5 = false;
                                    }

                                    if (var5) {
                                       var13 = var1 + 2;
                                       if (var2 > var13) {
                                          var5 = var8;
                                          if ((var0[var13] & 192) == 128) {
                                             var5 = true;
                                          }

                                          if (var5) {
                                             break label166;
                                          }
                                       }
                                       break label165;
                                    }
                                 }
                              } else {
                                 var16 = var0[var1];
                                 var17 = var0[var1 + 1];
                                 if ((var17 & 192) == 128) {
                                    var5 = true;
                                 } else {
                                    var5 = false;
                                 }

                                 if (var5) {
                                    var18 = var0[var1 + 2];
                                    if ((var18 & 192) == 128) {
                                       var5 = true;
                                    } else {
                                       var5 = false;
                                    }

                                    if (var5) {
                                       byte var19 = var0[var10];
                                       if ((var19 & 192) == 128) {
                                          var5 = true;
                                       } else {
                                          var5 = false;
                                       }

                                       if (var5) {
                                          label121: {
                                             var15 = var19 ^ 3678080 ^ var18 << 6 ^ var17 << 12 ^ var16 << 18;
                                             if (var15 <= 1114111) {
                                                var5 = var6;
                                                if (55296 <= var15) {
                                                   var5 = var6;
                                                   if (var15 <= 57343) {
                                                      var5 = true;
                                                   }
                                                }

                                                if (!var5 && var15 >= 65536 && var15 != 65533) {
                                                   var3.invoke((char)((var15 >>> 10) + 'ퟀ'));
                                                   var3.invoke((char)((var15 & 1023) + '\udc00'));
                                                   break label121;
                                                }
                                             }

                                             var3.invoke('�');
                                          }

                                          var11 = Unit.INSTANCE;
                                          var20 = 4;
                                          break label167;
                                       }

                                       var3.invoke('�');
                                       var11 = Unit.INSTANCE;
                                       break label166;
                                    }

                                    var3.invoke('�');
                                    var11 = Unit.INSTANCE;
                                    break label165;
                                 }

                                 var3.invoke('�');
                                 var11 = Unit.INSTANCE;
                              }
                           }
                        }

                        var20 = 1;
                        break label167;
                     }

                     var20 = 2;
                     break label167;
                  }

                  var20 = 3;
               }

               var1 += var20;
            }
         }

         return;
      }
   }

   public static final void processUtf8Bytes(String var0, int var1, int var2, Function1<? super Byte, Unit> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "yield");

      while(true) {
         while(var1 < var2) {
            char var6 = var0.charAt(var1);
            int var9;
            if (Intrinsics.compare(var6, 128) < 0) {
               var3.invoke((byte)var6);
               var9 = var1 + 1;

               while(true) {
                  var1 = var9;
                  if (var9 >= var2) {
                     break;
                  }

                  var1 = var9;
                  if (Intrinsics.compare(var0.charAt(var9), 128) >= 0) {
                     break;
                  }

                  var3.invoke((byte)var0.charAt(var9));
                  ++var9;
               }
            } else {
               if (Intrinsics.compare(var6, 2048) < 0) {
                  var3.invoke((byte)(var6 >> 6 | 192));
                  var3.invoke((byte)(var6 & 63 | 128));
               } else {
                  boolean var5 = false;
                  boolean var4;
                  if ('\ud800' <= var6 && var6 <= '\udfff') {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  if (!var4) {
                     var3.invoke((byte)(var6 >> 12 | 224));
                     var3.invoke((byte)(var6 >> 6 & 63 | 128));
                     var3.invoke((byte)(var6 & 63 | 128));
                  } else {
                     if (Intrinsics.compare(var6, 56319) <= 0) {
                        int var7 = var1 + 1;
                        if (var2 > var7) {
                           char var8 = var0.charAt(var7);
                           var4 = var5;
                           if ('\udc00' <= var8) {
                              var4 = var5;
                              if (var8 <= '\udfff') {
                                 var4 = true;
                              }
                           }

                           if (var4) {
                              var9 = (var6 << 10) + var0.charAt(var7) - 56613888;
                              var3.invoke((byte)(var9 >> 18 | 240));
                              var3.invoke((byte)(var9 >> 12 & 63 | 128));
                              var3.invoke((byte)(var9 >> 6 & 63 | 128));
                              var3.invoke((byte)(var9 & 63 | 128));
                              var1 += 2;
                              continue;
                           }
                        }
                     }

                     var3.invoke((byte)63);
                  }
               }

               ++var1;
            }
         }

         return;
      }
   }

   public static final void processUtf8CodePoints(byte[] var0, int var1, int var2, Function1<? super Integer, Unit> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "yield");

      while(true) {
         while(var1 < var2) {
            int var9 = var0[var1];
            int var11;
            if (var9 >= 0) {
               var3.invoke(var9);
               var11 = var1 + 1;

               while(true) {
                  var1 = var11;
                  if (var11 >= var2) {
                     break;
                  }

                  var1 = var11;
                  if (var0[var11] < 0) {
                     break;
                  }

                  var3.invoke(Integer.valueOf(var0[var11]));
                  ++var11;
               }
            } else {
               byte var20;
               label165: {
                  label164: {
                     label163: {
                        boolean var8 = false;
                        boolean var6 = false;
                        boolean var7 = false;
                        boolean var5 = false;
                        boolean var4 = false;
                        Unit var10;
                        int var12;
                        int var14;
                        byte var15;
                        Integer var19;
                        if (var9 >> 5 == -2) {
                           var14 = var1 + 1;
                           if (var2 > var14) {
                              var12 = var0[var1];
                              var15 = var0[var14];
                              if ((var15 & 192) == 128) {
                                 var4 = true;
                              }

                              if (var4) {
                                 var11 = var15 ^ 3968 ^ var12 << 6;
                                 if (var11 < 128) {
                                    var19 = 65533;
                                 } else {
                                    var19 = var11;
                                 }

                                 var3.invoke(var19);
                                 var10 = Unit.INSTANCE;
                                 break label163;
                              }
                           }

                           var3.invoke(65533);
                           var10 = Unit.INSTANCE;
                        } else {
                           byte var16;
                           byte var17;
                           if (var9 >> 4 == -2) {
                              var9 = var1 + 2;
                              if (var2 <= var9) {
                                 var3.invoke(65533);
                                 var10 = Unit.INSTANCE;
                                 var12 = var1 + 1;
                                 if (var2 > var12) {
                                    var4 = var8;
                                    if ((var0[var12] & 192) == 128) {
                                       var4 = true;
                                    }

                                    if (var4) {
                                       break label163;
                                    }
                                 }
                              } else {
                                 var16 = var0[var1];
                                 byte var13 = var0[var1 + 1];
                                 if ((var13 & 192) == 128) {
                                    var4 = true;
                                 } else {
                                    var4 = false;
                                 }

                                 if (var4) {
                                    var17 = var0[var9];
                                    if ((var17 & 192) == 128) {
                                       var4 = true;
                                    } else {
                                       var4 = false;
                                    }

                                    if (var4) {
                                       label129: {
                                          var12 = var17 ^ -123008 ^ var13 << 6 ^ var16 << 12;
                                          if (var12 >= 2048) {
                                             var4 = var6;
                                             if (55296 <= var12) {
                                                var4 = var6;
                                                if (var12 <= 57343) {
                                                   var4 = true;
                                                }
                                             }

                                             if (!var4) {
                                                var19 = var12;
                                                break label129;
                                             }
                                          }

                                          var19 = 65533;
                                       }

                                       var3.invoke(var19);
                                       var10 = Unit.INSTANCE;
                                       break label164;
                                    }

                                    var3.invoke(65533);
                                    var10 = Unit.INSTANCE;
                                    break label163;
                                 }

                                 var3.invoke(65533);
                                 var10 = Unit.INSTANCE;
                              }
                           } else {
                              if (var9 >> 3 != -2) {
                                 var3.invoke(65533);
                                 ++var1;
                                 continue;
                              }

                              var9 = var1 + 3;
                              if (var2 <= var9) {
                                 var3.invoke(65533);
                                 var10 = Unit.INSTANCE;
                                 var11 = var1 + 1;
                                 if (var2 > var11) {
                                    if ((var0[var11] & 192) == 128) {
                                       var4 = true;
                                    } else {
                                       var4 = false;
                                    }

                                    if (var4) {
                                       var12 = var1 + 2;
                                       if (var2 > var12) {
                                          var4 = var7;
                                          if ((var0[var12] & 192) == 128) {
                                             var4 = true;
                                          }

                                          if (var4) {
                                             break label164;
                                          }
                                       }
                                       break label163;
                                    }
                                 }
                              } else {
                                 var15 = var0[var1];
                                 var16 = var0[var1 + 1];
                                 if ((var16 & 192) == 128) {
                                    var4 = true;
                                 } else {
                                    var4 = false;
                                 }

                                 if (var4) {
                                    var17 = var0[var1 + 2];
                                    if ((var17 & 192) == 128) {
                                       var4 = true;
                                    } else {
                                       var4 = false;
                                    }

                                    if (var4) {
                                       byte var18 = var0[var9];
                                       if ((var18 & 192) == 128) {
                                          var4 = true;
                                       } else {
                                          var4 = false;
                                       }

                                       if (var4) {
                                          label119: {
                                             var14 = var18 ^ 3678080 ^ var17 << 6 ^ var16 << 12 ^ var15 << 18;
                                             if (var14 <= 1114111) {
                                                var4 = var5;
                                                if (55296 <= var14) {
                                                   var4 = var5;
                                                   if (var14 <= 57343) {
                                                      var4 = true;
                                                   }
                                                }

                                                if (!var4 && var14 >= 65536) {
                                                   var19 = var14;
                                                   break label119;
                                                }
                                             }

                                             var19 = 65533;
                                          }

                                          var3.invoke(var19);
                                          var10 = Unit.INSTANCE;
                                          var20 = 4;
                                          break label165;
                                       }

                                       var3.invoke(65533);
                                       var10 = Unit.INSTANCE;
                                       break label164;
                                    }

                                    var3.invoke(65533);
                                    var10 = Unit.INSTANCE;
                                    break label163;
                                 }

                                 var3.invoke(65533);
                                 var10 = Unit.INSTANCE;
                              }
                           }
                        }

                        var20 = 1;
                        break label165;
                     }

                     var20 = 2;
                     break label165;
                  }

                  var20 = 3;
               }

               var1 += var20;
            }
         }

         return;
      }
   }

   public static final long size(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return size$default(var0, 0, 0, 3, (Object)null);
   }

   public static final long size(String var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return size$default(var0, var1, 0, 2, (Object)null);
   }

   public static final long size(String var0, int var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var4 = true;
      boolean var3;
      if (var1 >= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3) {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("beginIndex < 0: ", var1).toString()));
      } else {
         if (var2 >= var1) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            StringBuilder var9 = new StringBuilder();
            var9.append("endIndex < beginIndex: ");
            var9.append(var2);
            var9.append(" < ");
            var9.append(var1);
            throw (Throwable)(new IllegalArgumentException(var9.toString().toString()));
         } else {
            if (var2 <= var0.length()) {
               var3 = var4;
            } else {
               var3 = false;
            }

            if (!var3) {
               StringBuilder var8 = new StringBuilder();
               var8.append("endIndex > string.length: ");
               var8.append(var2);
               var8.append(" > ");
               var8.append(var0.length());
               throw (Throwable)(new IllegalArgumentException(var8.toString().toString()));
            } else {
               long var6 = 0L;

               while(true) {
                  while(true) {
                     while(var1 < var2) {
                        char var5 = var0.charAt(var1);
                        if (var5 < 128) {
                           ++var6;
                        } else {
                           char var11;
                           if (var5 < 2048) {
                              var11 = 2;
                           } else {
                              if (var5 >= '\ud800' && var5 <= '\udfff') {
                                 int var10 = var1 + 1;
                                 if (var10 < var2) {
                                    var11 = var0.charAt(var10);
                                 } else {
                                    var11 = 0;
                                 }

                                 if (var5 <= '\udbff' && var11 >= '\udc00' && var11 <= '\udfff') {
                                    var6 += (long)4;
                                    var1 += 2;
                                    continue;
                                 }

                                 ++var6;
                                 var1 = var10;
                                 continue;
                              }

                              var11 = 3;
                           }

                           var6 += (long)var11;
                        }

                        ++var1;
                     }

                     return var6;
                  }
               }
            }
         }
      }
   }

   // $FF: synthetic method
   public static long size$default(String var0, int var1, int var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = 0;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.length();
      }

      return size(var0, var1, var2);
   }
}
