package okio.internal;

import java.util.Arrays;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.Buffer;
import okio.ByteString;
import okio._Base64Kt;
import okio._JvmPlatformKt;
import okio._UtilKt;

@Metadata(
   d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0002\u001a\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0080\b\u001a\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0002\u001a\r\u0010\u0011\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\r\u0010\u0013\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\u0015\u0010\u0014\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\fH\u0080\b\u001a-\u0010\u0016\u001a\u00020\u0017*\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a\u000f\u0010\u001c\u001a\u0004\u0018\u00010\f*\u00020\u0012H\u0080\b\u001a\r\u0010\u001d\u001a\u00020\f*\u00020\u0012H\u0080\b\u001a\r\u0010\u001e\u001a\u00020\f*\u00020\u0012H\u0080\b\u001a\u0015\u0010\u001f\u001a\u00020 *\u00020\f2\u0006\u0010!\u001a\u00020\tH\u0080\b\u001a\u0015\u0010\u001f\u001a\u00020 *\u00020\f2\u0006\u0010!\u001a\u00020\fH\u0080\b\u001a\u0017\u0010\"\u001a\u00020 *\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010#H\u0080\b\u001a\u0015\u0010$\u001a\u00020%*\u00020\f2\u0006\u0010&\u001a\u00020\u0007H\u0080\b\u001a\r\u0010'\u001a\u00020\u0007*\u00020\fH\u0080\b\u001a\r\u0010(\u001a\u00020\u0007*\u00020\fH\u0080\b\u001a\r\u0010)\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\u001d\u0010*\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0007H\u0080\b\u001a\r\u0010,\u001a\u00020\t*\u00020\fH\u0080\b\u001a\u001d\u0010-\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0007H\u0080\b\u001a\u001d\u0010-\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0007H\u0080\b\u001a-\u0010.\u001a\u00020 *\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a-\u0010.\u001a\u00020 *\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a\u0015\u00100\u001a\u00020 *\u00020\f2\u0006\u00101\u001a\u00020\tH\u0080\b\u001a\u0015\u00100\u001a\u00020 *\u00020\f2\u0006\u00101\u001a\u00020\fH\u0080\b\u001a\u001d\u00102\u001a\u00020\f*\u00020\f2\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0007H\u0080\b\u001a\r\u00105\u001a\u00020\f*\u00020\fH\u0080\b\u001a\r\u00106\u001a\u00020\f*\u00020\fH\u0080\b\u001a\r\u00107\u001a\u00020\t*\u00020\fH\u0080\b\u001a\u001d\u00108\u001a\u00020\f*\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a\r\u00109\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\r\u0010:\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a$\u0010;\u001a\u00020\u0017*\u00020\f2\u0006\u0010<\u001a\u00020=2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0000\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006>"},
   d2 = {"HEX_DIGIT_CHARS", "", "getHEX_DIGIT_CHARS$annotations", "()V", "getHEX_DIGIT_CHARS", "()[C", "codePointIndexToCharIndex", "", "s", "", "codePointCount", "commonOf", "Lokio/ByteString;", "data", "decodeHexDigit", "c", "", "commonBase64", "", "commonBase64Url", "commonCompareTo", "other", "commonCopyInto", "", "offset", "target", "targetOffset", "byteCount", "commonDecodeBase64", "commonDecodeHex", "commonEncodeUtf8", "commonEndsWith", "", "suffix", "commonEquals", "", "commonGetByte", "", "pos", "commonGetSize", "commonHashCode", "commonHex", "commonIndexOf", "fromIndex", "commonInternalArray", "commonLastIndexOf", "commonRangeEquals", "otherOffset", "commonStartsWith", "prefix", "commonSubstring", "beginIndex", "endIndex", "commonToAsciiLowercase", "commonToAsciiUppercase", "commonToByteArray", "commonToByteString", "commonToString", "commonUtf8", "commonWrite", "buffer", "Lokio/Buffer;", "okio"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class _ByteStringKt {
   private static final char[] HEX_DIGIT_CHARS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

   // $FF: synthetic method
   public static final int access$codePointIndexToCharIndex(byte[] var0, int var1) {
      return codePointIndexToCharIndex(var0, var1);
   }

   // $FF: synthetic method
   public static final int access$decodeHexDigit(char var0) {
      return decodeHexDigit(var0);
   }

   private static final int codePointIndexToCharIndex(byte[] var0, int var1) {
      int var8 = var0.length;
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;

      label455:
      while(var2 < var8) {
         int var6 = var0[var2];
         int var7;
         boolean var13;
         byte var16;
         int var17;
         if (var6 >= 0) {
            var17 = var4 + 1;
            if (var4 == var1) {
               return var3;
            }

            if (var6 != 10 && var6 != 13) {
               if (var6 >= 0 && var6 <= 31) {
                  var13 = true;
               } else {
                  var13 = false;
               }

               label328: {
                  if (!var13) {
                     if (127 <= var6 && var6 <= 159) {
                        var13 = true;
                     } else {
                        var13 = false;
                     }

                     if (!var13) {
                        var13 = false;
                        break label328;
                     }
                  }

                  var13 = true;
               }

               if (var13) {
                  return -1;
               }
            }

            if (var6 != 65533) {
               if (var6 < 65536) {
                  var16 = 1;
               } else {
                  var16 = 2;
               }

               var6 = var3 + var16;
               var3 = var2 + 1;
               var2 = var17;
               var17 = var3;

               while(true) {
                  var7 = var2;
                  var2 = var17;
                  var3 = var6;
                  var4 = var7;
                  if (var17 >= var8) {
                     continue label455;
                  }

                  var2 = var17;
                  var3 = var6;
                  var4 = var7;
                  if (var0[var17] < 0) {
                     continue label455;
                  }

                  byte var20 = var0[var17];
                  var3 = var7 + 1;
                  if (var7 == var1) {
                     return var6;
                  }

                  if (var20 != 10 && var20 != 13) {
                     boolean var12;
                     if (var20 >= 0 && var20 <= 31) {
                        var12 = true;
                     } else {
                        var12 = false;
                     }

                     label303: {
                        if (!var12) {
                           if (127 <= var20 && var20 <= 159) {
                              var12 = true;
                           } else {
                              var12 = false;
                           }

                           if (!var12) {
                              var12 = false;
                              break label303;
                           }
                        }

                        var12 = true;
                     }

                     if (var12) {
                        break;
                     }
                  }

                  if (var20 == '�') {
                     break;
                  }

                  byte var15;
                  if (var20 < 65536) {
                     var15 = 1;
                  } else {
                     var15 = 2;
                  }

                  var6 += var15;
                  ++var17;
                  var2 = var3;
               }

               return -1;
            }

            return -1;
         } else {
            boolean var5;
            Unit var11;
            byte var14;
            if (var6 >> 5 == -2) {
               var17 = var2 + 1;
               if (var8 <= var17) {
                  if (var4 == var1) {
                     return var3;
                  }

                  return -1;
               }

               var14 = var0[var2];
               var7 = var0[var17];
               if ((var7 & 192) == 128) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               if (!var5) {
                  if (var4 == var1) {
                     return var3;
                  }

                  return -1;
               }

               var6 = var7 ^ 3968 ^ var14 << 6;
               if (var6 < 128) {
                  if (var4 == var1) {
                     return var3;
                  }

                  return -1;
               }

               var17 = var4 + 1;
               if (var4 == var1) {
                  return var3;
               }

               if (var6 != 10 && var6 != 13) {
                  if (var6 >= 0 && var6 <= 31) {
                     var13 = true;
                  } else {
                     var13 = false;
                  }

                  label352: {
                     if (!var13) {
                        if (127 <= var6 && var6 <= 159) {
                           var13 = true;
                        } else {
                           var13 = false;
                        }

                        if (!var13) {
                           var13 = false;
                           break label352;
                        }
                     }

                     var13 = true;
                  }

                  if (var13) {
                     return -1;
                  }
               }

               if (var6 == 65533) {
                  return -1;
               }

               if (var6 < 65536) {
                  var16 = 1;
               } else {
                  var16 = 2;
               }

               var3 += var16;
               var11 = Unit.INSTANCE;
               var2 += 2;
               var4 = var17;
            } else {
               int var9;
               if (var6 >> 4 == -2) {
                  var9 = var2 + 2;
                  if (var8 <= var9) {
                     if (var4 == var1) {
                        return var3;
                     }

                     return -1;
                  }

                  var14 = var0[var2];
                  var7 = var0[var2 + 1];
                  if ((var7 & 192) == 128) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  if (!var5) {
                     if (var4 == var1) {
                        return var3;
                     }

                     return -1;
                  }

                  byte var18 = var0[var9];
                  if ((var18 & 192) == 128) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  if (!var5) {
                     if (var4 == var1) {
                        return var3;
                     }

                     return -1;
                  }

                  var6 = var18 ^ -123008 ^ var7 << 6 ^ var14 << 12;
                  if (var6 < 2048) {
                     if (var4 == var1) {
                        return var3;
                     }

                     return -1;
                  }

                  if (55296 <= var6 && var6 <= 57343) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  if (var5) {
                     if (var4 == var1) {
                        return var3;
                     }

                     return -1;
                  }

                  var17 = var4 + 1;
                  if (var4 == var1) {
                     return var3;
                  }

                  if (var6 != 10 && var6 != 13) {
                     if (var6 >= 0 && var6 <= 31) {
                        var13 = true;
                     } else {
                        var13 = false;
                     }

                     label381: {
                        if (!var13) {
                           if (127 <= var6 && var6 <= 159) {
                              var13 = true;
                           } else {
                              var13 = false;
                           }

                           if (!var13) {
                              var13 = false;
                              break label381;
                           }
                        }

                        var13 = true;
                     }

                     if (var13) {
                        return -1;
                     }
                  }

                  if (var6 == 65533) {
                     return -1;
                  }

                  if (var6 < 65536) {
                     var16 = 1;
                  } else {
                     var16 = 2;
                  }

                  var3 += var16;
                  var11 = Unit.INSTANCE;
                  var2 += 3;
                  var4 = var17;
               } else {
                  if (var6 >> 3 != -2) {
                     if (var4 == var1) {
                        return var3;
                     }

                     return -1;
                  }

                  int var10 = var2 + 3;
                  if (var8 <= var10) {
                     if (var4 == var1) {
                        return var3;
                     }

                     return -1;
                  }

                  var7 = var0[var2];
                  var6 = var0[var2 + 1];
                  if ((var6 & 192) == 128) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  if (!var5) {
                     if (var4 == var1) {
                        return var3;
                     }

                     return -1;
                  }

                  var9 = var0[var2 + 2];
                  if ((var9 & 192) == 128) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  if (!var5) {
                     if (var4 == var1) {
                        return var3;
                     }

                     return -1;
                  }

                  byte var19 = var0[var10];
                  if ((var19 & 192) == 128) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  if (!var5) {
                     if (var4 == var1) {
                        return var3;
                     }

                     return -1;
                  }

                  var6 = var19 ^ 3678080 ^ var9 << 6 ^ var6 << 12 ^ var7 << 18;
                  if (var6 > 1114111) {
                     if (var4 == var1) {
                        return var3;
                     }

                     return -1;
                  }

                  if (55296 <= var6 && var6 <= 57343) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  if (var5) {
                     if (var4 == var1) {
                        return var3;
                     }

                     return -1;
                  }

                  if (var6 < 65536) {
                     if (var4 == var1) {
                        return var3;
                     }

                     return -1;
                  }

                  var17 = var4 + 1;
                  if (var4 == var1) {
                     return var3;
                  }

                  if (var6 != 10 && var6 != 13) {
                     if (var6 >= 0 && var6 <= 31) {
                        var13 = true;
                     } else {
                        var13 = false;
                     }

                     label419: {
                        if (!var13) {
                           if (127 <= var6 && var6 <= 159) {
                              var13 = true;
                           } else {
                              var13 = false;
                           }

                           if (!var13) {
                              var13 = false;
                              break label419;
                           }
                        }

                        var13 = true;
                     }

                     if (var13) {
                        return -1;
                     }
                  }

                  if (var6 == 65533) {
                     return -1;
                  }

                  if (var6 < 65536) {
                     var16 = 1;
                  } else {
                     var16 = 2;
                  }

                  var3 += var16;
                  var11 = Unit.INSTANCE;
                  var2 += 4;
                  var4 = var17;
               }
            }
         }
      }

      return var3;
   }

   public static final String commonBase64(ByteString var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return _Base64Kt.encodeBase64$default(var0.getData$okio(), (byte[])null, 1, (Object)null);
   }

   public static final String commonBase64Url(ByteString var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return _Base64Kt.encodeBase64(var0.getData$okio(), _Base64Kt.getBASE64_URL_SAFE());
   }

   public static final int commonCompareTo(ByteString var0, ByteString var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "other");
      int var5 = var0.size();
      int var6 = var1.size();
      int var4 = Math.min(var5, var6);
      int var2 = 0;

      while(true) {
         byte var3 = -1;
         if (var2 >= var4) {
            if (var5 == var6) {
               return 0;
            }

            if (var5 >= var6) {
               var3 = 1;
            }

            return var3;
         }

         int var7 = var0.getByte(var2) & 255;
         int var8 = var1.getByte(var2) & 255;
         if (var7 != var8) {
            if (var7 >= var8) {
               var3 = 1;
            }

            return var3;
         }

         ++var2;
      }
   }

   public static final void commonCopyInto(ByteString var0, int var1, byte[] var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "target");
      ArraysKt.copyInto(var0.getData$okio(), var2, var3, var1, var4 + var1);
   }

   public static final ByteString commonDecodeBase64(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      byte[] var1 = _Base64Kt.decodeBase64ToArray(var0);
      ByteString var2;
      if (var1 != null) {
         var2 = new ByteString(var1);
      } else {
         var2 = null;
      }

      return var2;
   }

   public static final ByteString commonDecodeHex(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var1 = var0.length();
      int var2 = 0;
      boolean var6;
      if (var1 % 2 == 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (!var6) {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("Unexpected hex string: ", var0).toString()));
      } else {
         var1 = var0.length() / 2;
         byte[] var5 = new byte[var1];
         int var3 = var1 - 1;
         if (var3 >= 0) {
            var1 = var2;

            while(true) {
               var2 = var1 + 1;
               int var4 = var1 * 2;
               var5[var1] = (byte)((access$decodeHexDigit(var0.charAt(var4)) << 4) + access$decodeHexDigit(var0.charAt(var4 + 1)));
               if (var2 > var3) {
                  break;
               }

               var1 = var2;
            }
         }

         return new ByteString(var5);
      }
   }

   public static final ByteString commonEncodeUtf8(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ByteString var1 = new ByteString(_JvmPlatformKt.asUtf8ToByteArray(var0));
      var1.setUtf8$okio(var0);
      return var1;
   }

   public static final boolean commonEndsWith(ByteString var0, ByteString var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "suffix");
      return var0.rangeEquals(var0.size() - var1.size(), (ByteString)var1, 0, var1.size());
   }

   public static final boolean commonEndsWith(ByteString var0, byte[] var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "suffix");
      return var0.rangeEquals(var0.size() - var1.length, (byte[])var1, 0, var1.length);
   }

   public static final boolean commonEquals(ByteString var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var2 = true;
      if (var1 != var0) {
         if (var1 instanceof ByteString) {
            ByteString var3 = (ByteString)var1;
            if (var3.size() == var0.getData$okio().length && var3.rangeEquals(0, (byte[])var0.getData$okio(), 0, var0.getData$okio().length)) {
               return var2;
            }
         }

         var2 = false;
      }

      return var2;
   }

   public static final byte commonGetByte(ByteString var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.getData$okio()[var1];
   }

   public static final int commonGetSize(ByteString var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.getData$okio().length;
   }

   public static final int commonHashCode(ByteString var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var1 = var0.getHashCode$okio();
      if (var1 != 0) {
         return var1;
      } else {
         var1 = Arrays.hashCode(var0.getData$okio());
         var0.setHashCode$okio(var1);
         return var1;
      }
   }

   public static final String commonHex(ByteString var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      char[] var6 = new char[var0.getData$okio().length * 2];
      byte[] var7 = var0.getData$okio();
      int var3 = var7.length;
      int var2 = 0;

      byte var4;
      int var5;
      for(int var1 = 0; var2 < var3; var6[var5] = getHEX_DIGIT_CHARS()[var4 & 15]) {
         var4 = var7[var2];
         ++var2;
         var5 = var1 + 1;
         var6[var1] = getHEX_DIGIT_CHARS()[var4 >> 4 & 15];
         var1 = var5 + 1;
      }

      return StringsKt.concatToString(var6);
   }

   public static final int commonIndexOf(ByteString var0, byte[] var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "other");
      int var3 = var0.getData$okio().length - var1.length;
      var2 = Math.max(var2, 0);
      if (var2 <= var3) {
         while(true) {
            if (_UtilKt.arrayRangeEquals(var0.getData$okio(), var2, var1, 0, var1.length)) {
               return var2;
            }

            if (var2 == var3) {
               break;
            }

            ++var2;
         }
      }

      return -1;
   }

   public static final byte[] commonInternalArray(ByteString var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.getData$okio();
   }

   public static final int commonLastIndexOf(ByteString var0, ByteString var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "other");
      return var0.lastIndexOf(var1.internalArray$okio(), var2);
   }

   public static final int commonLastIndexOf(ByteString var0, byte[] var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "other");
      var2 = Math.min(_UtilKt.resolveDefaultParameter(var0, var2), var0.getData$okio().length - var1.length);
      if (var2 >= 0) {
         while(true) {
            int var3 = var2 - 1;
            if (_UtilKt.arrayRangeEquals(var0.getData$okio(), var2, var1, 0, var1.length)) {
               return var2;
            }

            if (var3 < 0) {
               break;
            }

            var2 = var3;
         }
      }

      return -1;
   }

   public static final ByteString commonOf(byte[] var0) {
      Intrinsics.checkNotNullParameter(var0, "data");
      var0 = Arrays.copyOf(var0, var0.length);
      Intrinsics.checkNotNullExpressionValue(var0, "java.util.Arrays.copyOf(this, size)");
      return new ByteString(var0);
   }

   public static final boolean commonRangeEquals(ByteString var0, int var1, ByteString var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "other");
      return var2.rangeEquals(var3, var0.getData$okio(), var1, var4);
   }

   public static final boolean commonRangeEquals(ByteString var0, int var1, byte[] var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "other");
      boolean var5;
      if (var1 >= 0 && var1 <= var0.getData$okio().length - var4 && var3 >= 0 && var3 <= var2.length - var4 && _UtilKt.arrayRangeEquals(var0.getData$okio(), var1, var2, var3, var4)) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public static final boolean commonStartsWith(ByteString var0, ByteString var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "prefix");
      return var0.rangeEquals(0, (ByteString)var1, 0, var1.size());
   }

   public static final boolean commonStartsWith(ByteString var0, byte[] var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "prefix");
      return var0.rangeEquals(0, (byte[])var1, 0, var1.length);
   }

   public static final ByteString commonSubstring(ByteString var0, int var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var4 = _UtilKt.resolveDefaultParameter(var0, var2);
      boolean var3 = true;
      boolean var6;
      if (var1 >= 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var6) {
         if (var4 <= var0.getData$okio().length) {
            var6 = true;
         } else {
            var6 = false;
         }

         if (var6) {
            if (var4 - var1 >= 0) {
               var6 = var3;
            } else {
               var6 = false;
            }

            if (var6) {
               return var1 == 0 && var4 == var0.getData$okio().length ? var0 : new ByteString(ArraysKt.copyOfRange(var0.getData$okio(), var1, var4));
            } else {
               throw (Throwable)(new IllegalArgumentException("endIndex < beginIndex".toString()));
            }
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("endIndex > length(");
            var5.append(var0.getData$okio().length);
            var5.append(')');
            throw (Throwable)(new IllegalArgumentException(var5.toString().toString()));
         }
      } else {
         throw (Throwable)(new IllegalArgumentException("beginIndex < 0".toString()));
      }
   }

   public static final ByteString commonToAsciiLowercase(ByteString var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");

      for(int var1 = 0; var1 < var0.getData$okio().length; ++var1) {
         byte var5 = var0.getData$okio()[var1];
         byte var4 = (byte)65;
         if (var5 >= var4) {
            byte var3 = (byte)90;
            if (var5 <= var3) {
               byte[] var6 = var0.getData$okio();
               var6 = Arrays.copyOf(var6, var6.length);
               Intrinsics.checkNotNullExpressionValue(var6, "java.util.Arrays.copyOf(this, size)");
               int var2 = var1 + 1;
               var6[var1] = (byte)(var5 + 32);

               for(var1 = var2; var1 < var6.length; ++var1) {
                  byte var7 = var6[var1];
                  if (var7 >= var4 && var7 <= var3) {
                     var6[var1] = (byte)(var7 + 32);
                  }
               }

               return new ByteString(var6);
            }
         }
      }

      return var0;
   }

   public static final ByteString commonToAsciiUppercase(ByteString var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");

      for(int var1 = 0; var1 < var0.getData$okio().length; ++var1) {
         byte var5 = var0.getData$okio()[var1];
         byte var4 = (byte)97;
         if (var5 >= var4) {
            byte var3 = (byte)122;
            if (var5 <= var3) {
               byte[] var6 = var0.getData$okio();
               var6 = Arrays.copyOf(var6, var6.length);
               Intrinsics.checkNotNullExpressionValue(var6, "java.util.Arrays.copyOf(this, size)");
               int var2 = var1 + 1;
               var6[var1] = (byte)(var5 - 32);

               for(var1 = var2; var1 < var6.length; ++var1) {
                  byte var7 = var6[var1];
                  if (var7 >= var4 && var7 <= var3) {
                     var6[var1] = (byte)(var7 - 32);
                  }
               }

               return new ByteString(var6);
            }
         }
      }

      return var0;
   }

   public static final byte[] commonToByteArray(ByteString var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      byte[] var1 = var0.getData$okio();
      var1 = Arrays.copyOf(var1, var1.length);
      Intrinsics.checkNotNullExpressionValue(var1, "java.util.Arrays.copyOf(this, size)");
      return var1;
   }

   public static final ByteString commonToByteString(byte[] var0, int var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      _UtilKt.checkOffsetAndCount((long)var0.length, (long)var1, (long)var2);
      return new ByteString(ArraysKt.copyOfRange(var0, var1, var2 + var1));
   }

   public static final String commonToString(ByteString var0) {
      ByteString var4 = var0;
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var1 = var0.getData$okio().length;
      boolean var2 = true;
      boolean var8;
      if (var1 == 0) {
         var8 = true;
      } else {
         var8 = false;
      }

      if (var8) {
         return "[size=0]";
      } else {
         var1 = access$codePointIndexToCharIndex(var0.getData$okio(), 64);
         String var6;
         StringBuilder var11;
         if (var1 == -1) {
            StringBuilder var10;
            if (var0.getData$okio().length <= 64) {
               var10 = new StringBuilder();
               var10.append("[hex=");
               var10.append(var0.hex());
               var10.append(']');
               var6 = var10.toString();
            } else {
               var11 = new StringBuilder();
               var11.append("[size=");
               var11.append(var0.getData$okio().length);
               var11.append(" hex=");
               int var3 = _UtilKt.resolveDefaultParameter(var0, 64);
               if (var3 <= var0.getData$okio().length) {
                  var8 = true;
               } else {
                  var8 = false;
               }

               if (!var8) {
                  var10 = new StringBuilder();
                  var10.append("endIndex > length(");
                  var10.append(var0.getData$okio().length);
                  var10.append(')');
                  throw (Throwable)(new IllegalArgumentException(var10.toString().toString()));
               }

               if (var3 + 0 >= 0) {
                  var8 = var2;
               } else {
                  var8 = false;
               }

               if (!var8) {
                  throw (Throwable)(new IllegalArgumentException("endIndex < beginIndex".toString()));
               }

               if (var3 != var0.getData$okio().length) {
                  var4 = new ByteString(ArraysKt.copyOfRange(var0.getData$okio(), 0, var3));
               }

               var11.append(var4.hex());
               var11.append("…]");
               var6 = var11.toString();
            }

            return var6;
         } else {
            String var5 = var0.utf8();
            Objects.requireNonNull(var5, "null cannot be cast to non-null type java.lang.String");
            String var9 = var5.substring(0, var1);
            Intrinsics.checkNotNullExpressionValue(var9, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            var9 = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(var9, "\\", "\\\\", false, 4, (Object)null), "\n", "\\n", false, 4, (Object)null), "\r", "\\r", false, 4, (Object)null);
            if (var1 < var5.length()) {
               var11 = new StringBuilder();
               var11.append("[size=");
               var11.append(var0.getData$okio().length);
               var11.append(" text=");
               var11.append(var9);
               var11.append("…]");
               var6 = var11.toString();
            } else {
               StringBuilder var7 = new StringBuilder();
               var7.append("[text=");
               var7.append(var9);
               var7.append(']');
               var6 = var7.toString();
            }

            return var6;
         }
      }
   }

   public static final String commonUtf8(ByteString var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var2 = var0.getUtf8$okio();
      String var1 = var2;
      if (var2 == null) {
         var1 = _JvmPlatformKt.toUtf8String(var0.internalArray$okio());
         var0.setUtf8$okio(var1);
      }

      return var1;
   }

   public static final void commonWrite(ByteString var0, Buffer var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "buffer");
      var1.write(var0.getData$okio(), var2, var3);
   }

   private static final int decodeHexDigit(char var0) {
      boolean var2 = true;
      boolean var1;
      if ('0' <= var0 && var0 <= '9') {
         var1 = true;
      } else {
         var1 = false;
      }

      int var4;
      if (var1) {
         var4 = var0 - 48;
      } else {
         byte var3 = 97;
         if ('a' <= var0 && var0 <= 'f') {
            var1 = true;
         } else {
            var1 = false;
         }

         byte var5;
         if (var1) {
            var5 = var3;
         } else {
            var3 = 65;
            if ('A' <= var0 && var0 <= 'F') {
               var1 = var2;
            } else {
               var1 = false;
            }

            if (!var1) {
               throw new IllegalArgumentException(Intrinsics.stringPlus("Unexpected hex digit: ", var0));
            }

            var5 = var3;
         }

         var4 = var0 - var5 + 10;
      }

      return var4;
   }

   public static final char[] getHEX_DIGIT_CHARS() {
      return HEX_DIGIT_CHARS;
   }

   // $FF: synthetic method
   public static void getHEX_DIGIT_CHARS$annotations() {
   }
}
