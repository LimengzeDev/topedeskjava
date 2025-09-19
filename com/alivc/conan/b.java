package com.alivc.conan;

import android.content.Context;
import android.os.CpuUsageInfo;
import android.os.HardwarePropertiesManager;
import android.os.Process;
import android.os.Build.VERSION;
import java.io.Serializable;
import java.lang.reflect.Method;

public class b implements Serializable {
   static final int[] a = new int[]{32, 544, 32, 32, 32, 32, 32, 32, 32, 8224, 32, 8224, 32, 8224, 8224, 32, 32, 32, 32, 8224, 32, 8224, 32};
   static final int[] b = new int[]{288, 8224, 8224, 8224, 8224, 8224, 8224, 8224};
   private String c;
   private Method d;
   private long e;
   private long f;
   private long g;
   private long h;
   private long i;
   private long j;
   private int k;
   private int l;
   private int m;
   private int n;
   private int o;
   private int p;
   private long q;
   private long r;
   private long s;
   private long t;
   private int u;
   private int v;
   private int w;
   private int x;
   private final long[] y = new long[7];
   private final long[] z = new long[6];

   b() {
      try {
         StringBuilder var1 = new StringBuilder();
         var1.append("/proc/");
         var1.append(Process.myPid());
         var1.append("/stat");
         this.c = var1.toString();
         Method var3 = Process.class.getMethod("readProcFile", String.class, int[].class, String[].class, long[].class, float[].class);
         this.d = var3;
         var3.setAccessible(true);
      } catch (Exception var2) {
      }

   }

   int a() {
      return this.x;
   }

   void a(Context var1) {
      Method var32 = this.d;
      int var2;
      int var3;
      int var4;
      boolean var10001;
      if (var32 != null && this.c != null) {
         label258: {
            try {
               if (!(Boolean)var32.invoke((Object)null, "/proc/stat", b, null, this.y, null)) {
                  return;
               }
            } catch (Exception var62) {
               var10001 = false;
               break label258;
            }

            long[] var65;
            try {
               if (!(Boolean)this.d.invoke((Object)null, this.c, a, null, this.z, null)) {
                  break label258;
               }

               var65 = this.z;
            } catch (Exception var61) {
               var10001 = false;
               break label258;
            }

            long var14 = var65[2];

            try {
               this.s = var14;
            } catch (Exception var60) {
               var10001 = false;
               break label258;
            }

            long var10 = var65[3];

            long var12;
            try {
               this.t = var10;
               var12 = this.q;
            } catch (Exception var59) {
               var10001 = false;
               break label258;
            }

            long var8;
            label231: {
               if (var14 >= var12) {
                  try {
                     var8 = this.r;
                  } catch (Exception var58) {
                     var10001 = false;
                     break label258;
                  }

                  if (var10 >= var8) {
                     try {
                        this.u = (int)(var14 - var12);
                        this.v = (int)(var10 - var8);
                        break label231;
                     } catch (Exception var57) {
                        var10001 = false;
                        break label258;
                     }
                  }
               }

               try {
                  this.u = 0;
                  this.v = 0;
               } catch (Exception var56) {
                  var10001 = false;
                  break label258;
               }
            }

            try {
               var65 = this.y;
            } catch (Exception var55) {
               var10001 = false;
               break label258;
            }

            long var16 = var65[0] + var65[1];
            var10 = var65[2];
            var12 = var65[3];
            var8 = var65[4];
            var14 = var65[5];
            long var18 = var65[6];

            long var28;
            try {
               var28 = this.e;
            } catch (Exception var54) {
               var10001 = false;
               break label258;
            }

            label212: {
               if (var16 >= var28) {
                  long var30;
                  try {
                     var30 = this.f;
                  } catch (Exception var52) {
                     var10001 = false;
                     break label258;
                  }

                  if (var10 >= var30) {
                     long var22;
                     try {
                        var22 = this.g;
                     } catch (Exception var51) {
                        var10001 = false;
                        break label258;
                     }

                     if (var8 >= var22) {
                        long var26;
                        try {
                           var26 = this.h;
                        } catch (Exception var50) {
                           var10001 = false;
                           break label258;
                        }

                        if (var14 >= var26) {
                           long var24;
                           try {
                              var24 = this.i;
                           } catch (Exception var49) {
                              var10001 = false;
                              break label258;
                           }

                           if (var18 >= var24) {
                              long var20;
                              try {
                                 var20 = this.j;
                              } catch (Exception var48) {
                                 var10001 = false;
                                 break label258;
                              }

                              if (var12 >= var20) {
                                 var2 = (int)(var16 - var28);

                                 try {
                                    this.k = var2;
                                 } catch (Exception var47) {
                                    var10001 = false;
                                    break label258;
                                 }

                                 var4 = (int)(var10 - var30);

                                 try {
                                    this.l = var4;
                                 } catch (Exception var46) {
                                    var10001 = false;
                                    break label258;
                                 }

                                 int var6 = (int)(var8 - var22);

                                 try {
                                    this.m = var6;
                                 } catch (Exception var45) {
                                    var10001 = false;
                                    break label258;
                                 }

                                 var3 = (int)(var14 - var26);

                                 try {
                                    this.n = var3;
                                 } catch (Exception var44) {
                                    var10001 = false;
                                    break label258;
                                 }

                                 int var7 = (int)(var18 - var24);

                                 try {
                                    this.o = var7;
                                 } catch (Exception var43) {
                                    var10001 = false;
                                    break label258;
                                 }

                                 int var5 = (int)(var12 - var20);

                                 try {
                                    this.p = var5;
                                 } catch (Exception var42) {
                                    var10001 = false;
                                    break label258;
                                 }

                                 var20 = (long)(var2 + var4 + var6 + var3 + var7 + var5);
                                 if (var20 > 1L) {
                                    try {
                                       var2 = Math.abs((int)((long)((this.u + this.v) * 100) / var20));
                                       var3 = Math.abs((int)((long)((this.k + this.l) * 100) / var20));
                                       this.w = var3;
                                       this.x = var2;
                                    } catch (Exception var41) {
                                       var10001 = false;
                                       break label258;
                                    }

                                    if (var3 > 100) {
                                       try {
                                          this.w = 100;
                                       } catch (Exception var40) {
                                          var10001 = false;
                                          break label258;
                                       }
                                    }

                                    try {
                                       var3 = this.w;
                                    } catch (Exception var39) {
                                       var10001 = false;
                                       break label258;
                                    }

                                    if (var2 > var3) {
                                       try {
                                          this.x = var3;
                                       } catch (Exception var38) {
                                          var10001 = false;
                                          break label258;
                                       }
                                    }
                                 }
                                 break label212;
                              }
                           }
                        }
                     }
                  }
               }

               try {
                  this.k = 0;
                  this.l = 0;
                  this.m = 0;
                  this.n = 0;
                  this.o = 0;
                  this.p = 0;
               } catch (Exception var53) {
                  var10001 = false;
                  break label258;
               }
            }

            try {
               this.q = this.s;
               this.r = this.t;
               this.e = var16;
               this.f = var10;
               this.g = var8;
               this.h = var14;
               this.i = var18;
               this.j = var12;
            } catch (Exception var37) {
               var10001 = false;
            }
         }
      }

      var3 = 0;
      if (VERSION.SDK_INT >= 24 && var1 != null) {
         HardwarePropertiesManager var63;
         try {
            var63 = (HardwarePropertiesManager)var1.getSystemService("hardware_properties");
         } catch (Exception var36) {
            var10001 = false;
            return;
         }

         if (var63 != null) {
            CpuUsageInfo[] var66;
            try {
               var66 = var63.getCpuUsages();
               var4 = var66.length;
            } catch (Exception var35) {
               var10001 = false;
               return;
            }

            for(var2 = 0; var3 < var4; ++var3) {
               CpuUsageInfo var64 = var66[var3];

               try {
                  var2 = (int)((long)var2 + var64.getActive());
               } catch (Exception var34) {
                  var10001 = false;
                  return;
               }
            }

            try {
               this.x = var2;
            } catch (Exception var33) {
               var10001 = false;
            }
         }
      }

   }
}
