package androidx.core.os;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.util.Size;
import android.util.SizeF;
import java.io.Serializable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a;\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0003\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0002\u0010\u0007¨\u0006\b"},
   d2 = {"bundleOf", "Landroid/os/Bundle;", "pairs", "", "Lkotlin/Pair;", "", "", "([Lkotlin/Pair;)Landroid/os/Bundle;", "core-ktx_release"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class BundleKt {
   public static final Bundle bundleOf(Pair<String, ? extends Object>... var0) {
      Intrinsics.checkNotNullParameter(var0, "pairs");
      Bundle var4 = new Bundle(var0.length);
      int var2 = var0.length;
      int var1 = 0;

      while(true) {
         while(true) {
            while(true) {
               while(true) {
                  while(true) {
                     while(true) {
                        while(true) {
                           while(true) {
                              while(true) {
                                 while(true) {
                                    while(true) {
                                       while(true) {
                                          while(true) {
                                             while(true) {
                                                while(true) {
                                                   while(true) {
                                                      while(true) {
                                                         while(true) {
                                                            while(true) {
                                                               while(true) {
                                                                  while(true) {
                                                                     while(true) {
                                                                        while(true) {
                                                                           while(true) {
                                                                              while(var1 < var2) {
                                                                                 Pair var5 = var0[var1];
                                                                                 ++var1;
                                                                                 String var3 = (String)var5.component1();
                                                                                 Object var11 = var5.component2();
                                                                                 if (var11 != null) {
                                                                                    if (!(var11 instanceof Boolean)) {
                                                                                       if (!(var11 instanceof Byte)) {
                                                                                          if (!(var11 instanceof Character)) {
                                                                                             if (!(var11 instanceof Double)) {
                                                                                                if (!(var11 instanceof Float)) {
                                                                                                   if (!(var11 instanceof Integer)) {
                                                                                                      if (!(var11 instanceof Long)) {
                                                                                                         if (!(var11 instanceof Short)) {
                                                                                                            if (!(var11 instanceof Bundle)) {
                                                                                                               if (!(var11 instanceof CharSequence)) {
                                                                                                                  if (!(var11 instanceof Parcelable)) {
                                                                                                                     if (!(var11 instanceof boolean[])) {
                                                                                                                        if (!(var11 instanceof byte[])) {
                                                                                                                           if (!(var11 instanceof char[])) {
                                                                                                                              if (!(var11 instanceof double[])) {
                                                                                                                                 if (!(var11 instanceof float[])) {
                                                                                                                                    if (!(var11 instanceof int[])) {
                                                                                                                                       if (!(var11 instanceof long[])) {
                                                                                                                                          if (!(var11 instanceof short[])) {
                                                                                                                                             if (!(var11 instanceof Object[])) {
                                                                                                                                                if (!(var11 instanceof Serializable)) {
                                                                                                                                                   if (VERSION.SDK_INT < 18 || !(var11 instanceof IBinder)) {
                                                                                                                                                      if (VERSION.SDK_INT < 21 || !(var11 instanceof Size)) {
                                                                                                                                                         if (VERSION.SDK_INT < 21 || !(var11 instanceof SizeF)) {
                                                                                                                                                            String var10 = var11.getClass().getCanonicalName();
                                                                                                                                                            StringBuilder var8 = new StringBuilder();
                                                                                                                                                            var8.append("Illegal value type ");
                                                                                                                                                            var8.append(var10);
                                                                                                                                                            var8.append(" for key \"");
                                                                                                                                                            var8.append(var3);
                                                                                                                                                            var8.append('"');
                                                                                                                                                            throw new IllegalArgumentException(var8.toString());
                                                                                                                                                         }

                                                                                                                                                         var4.putSizeF(var3, (SizeF)var11);
                                                                                                                                                      } else {
                                                                                                                                                         var4.putSize(var3, (Size)var11);
                                                                                                                                                      }
                                                                                                                                                   } else {
                                                                                                                                                      var4.putBinder(var3, (IBinder)var11);
                                                                                                                                                   }
                                                                                                                                                } else {
                                                                                                                                                   var4.putSerializable(var3, (Serializable)var11);
                                                                                                                                                }
                                                                                                                                             } else {
                                                                                                                                                Class var6 = var11.getClass().getComponentType();
                                                                                                                                                Intrinsics.checkNotNull(var6);
                                                                                                                                                if (Parcelable.class.isAssignableFrom(var6)) {
                                                                                                                                                   Objects.requireNonNull(var11, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                                                                                                                                                   var4.putParcelableArray(var3, (Parcelable[])var11);
                                                                                                                                                } else if (String.class.isAssignableFrom(var6)) {
                                                                                                                                                   Objects.requireNonNull(var11, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                                                                                                                                                   var4.putStringArray(var3, (String[])var11);
                                                                                                                                                } else if (CharSequence.class.isAssignableFrom(var6)) {
                                                                                                                                                   Objects.requireNonNull(var11, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                                                                                                                                                   var4.putCharSequenceArray(var3, (CharSequence[])var11);
                                                                                                                                                } else {
                                                                                                                                                   if (!Serializable.class.isAssignableFrom(var6)) {
                                                                                                                                                      String var7 = var6.getCanonicalName();
                                                                                                                                                      StringBuilder var9 = new StringBuilder();
                                                                                                                                                      var9.append("Illegal value array type ");
                                                                                                                                                      var9.append(var7);
                                                                                                                                                      var9.append(" for key \"");
                                                                                                                                                      var9.append(var3);
                                                                                                                                                      var9.append('"');
                                                                                                                                                      throw new IllegalArgumentException(var9.toString());
                                                                                                                                                   }

                                                                                                                                                   var4.putSerializable(var3, (Serializable)var11);
                                                                                                                                                }
                                                                                                                                             }
                                                                                                                                          } else {
                                                                                                                                             var4.putShortArray(var3, (short[])var11);
                                                                                                                                          }
                                                                                                                                       } else {
                                                                                                                                          var4.putLongArray(var3, (long[])var11);
                                                                                                                                       }
                                                                                                                                    } else {
                                                                                                                                       var4.putIntArray(var3, (int[])var11);
                                                                                                                                    }
                                                                                                                                 } else {
                                                                                                                                    var4.putFloatArray(var3, (float[])var11);
                                                                                                                                 }
                                                                                                                              } else {
                                                                                                                                 var4.putDoubleArray(var3, (double[])var11);
                                                                                                                              }
                                                                                                                           } else {
                                                                                                                              var4.putCharArray(var3, (char[])var11);
                                                                                                                           }
                                                                                                                        } else {
                                                                                                                           var4.putByteArray(var3, (byte[])var11);
                                                                                                                        }
                                                                                                                     } else {
                                                                                                                        var4.putBooleanArray(var3, (boolean[])var11);
                                                                                                                     }
                                                                                                                  } else {
                                                                                                                     var4.putParcelable(var3, (Parcelable)var11);
                                                                                                                  }
                                                                                                               } else {
                                                                                                                  var4.putCharSequence(var3, (CharSequence)var11);
                                                                                                               }
                                                                                                            } else {
                                                                                                               var4.putBundle(var3, (Bundle)var11);
                                                                                                            }
                                                                                                         } else {
                                                                                                            var4.putShort(var3, ((Number)var11).shortValue());
                                                                                                         }
                                                                                                      } else {
                                                                                                         var4.putLong(var3, ((Number)var11).longValue());
                                                                                                      }
                                                                                                   } else {
                                                                                                      var4.putInt(var3, ((Number)var11).intValue());
                                                                                                   }
                                                                                                } else {
                                                                                                   var4.putFloat(var3, ((Number)var11).floatValue());
                                                                                                }
                                                                                             } else {
                                                                                                var4.putDouble(var3, ((Number)var11).doubleValue());
                                                                                             }
                                                                                          } else {
                                                                                             var4.putChar(var3, (Character)var11);
                                                                                          }
                                                                                       } else {
                                                                                          var4.putByte(var3, ((Number)var11).byteValue());
                                                                                       }
                                                                                    } else {
                                                                                       var4.putBoolean(var3, (Boolean)var11);
                                                                                    }
                                                                                 } else {
                                                                                    var4.putString(var3, (String)null);
                                                                                 }
                                                                              }

                                                                              return var4;
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
