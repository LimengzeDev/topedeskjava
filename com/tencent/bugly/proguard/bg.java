package com.tencent.bugly.proguard;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

public final class bg extends Thread {
   public bf a;
   public boolean b = true;
   private boolean c = false;
   private boolean d = true;
   private boolean e = false;
   private int f = 1;
   private a g;

   private void a(bf var1) {
      synchronized(this){}

      Throwable var10000;
      label96: {
         boolean var10001;
         boolean var2;
         try {
            var2 = this.d;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label96;
         }

         if (var2) {
            return;
         }

         label87:
         try {
            if (this.e && !var1.a()) {
               al.c("Restart getting main stack trace.");
               this.d = true;
               this.e = false;
            }

            return;
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label87;
         }
      }

      Throwable var9 = var10000;
      throw var9;
   }

   public final boolean a() {
      this.c = true;
      if (!this.isAlive()) {
         return false;
      } else {
         try {
            this.interrupt();
         } catch (Exception var2) {
            al.b(var2);
         }

         al.d("MainHandlerChecker is reset to null.");
         this.a = null;
         return true;
      }
   }

   public final boolean b() {
      Handler var3 = new Handler(Looper.getMainLooper());
      bf var4 = this.a;
      if (var4 != null) {
         var4.b = 5000L;
      } else {
         this.a = new bf(var3, var3.getLooper().getThread().getName());
      }

      boolean var2 = this.isAlive();
      boolean var1 = false;
      if (var2) {
         return false;
      } else {
         try {
            this.start();
         } catch (Exception var5) {
            al.b(var5);
            return var1;
         }

         var1 = true;
         return var1;
      }
   }

   public final void c() {
      synchronized(this){}

      try {
         this.d = false;
         al.c("Record stack trace is disabled.");
      } finally {
         ;
      }

   }

   public final void d() {
      synchronized(this){}

      try {
         this.e = true;
      } finally {
         ;
      }

   }

   public final void run() {
      long var6 = System.currentTimeMillis();

      while(!this.c) {
         Exception var37;
         label141: {
            OutOfMemoryError var10000;
            label140: {
               bf var9;
               boolean var10001;
               try {
                  var9 = this.a;
               } catch (Exception var32) {
                  var37 = var32;
                  var10001 = false;
                  break label141;
               } catch (OutOfMemoryError var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label140;
               }

               boolean var3 = false;
               if (var9 == null) {
                  try {
                     al.c("Main handler checker is null. Stop thread monitor.");
                     return;
                  } catch (Exception var10) {
                     var37 = var10;
                     var10001 = false;
                     break label141;
                  } catch (OutOfMemoryError var11) {
                     var10000 = var11;
                     var10001 = false;
                  }
               } else {
                  label147: {
                     try {
                        if (var9.c) {
                           var9.c = false;
                           var9.d = SystemClock.uptimeMillis();
                           var9.a.post(var9);
                        }
                     } catch (Exception var30) {
                        var37 = var30;
                        var10001 = false;
                        break label141;
                     } catch (OutOfMemoryError var31) {
                        var10000 = var31;
                        var10001 = false;
                        break label147;
                     }

                     boolean var8;
                     try {
                        this.a(var9);
                        var8 = this.b;
                     } catch (Exception var28) {
                        var37 = var28;
                        var10001 = false;
                        break label141;
                     } catch (OutOfMemoryError var29) {
                        var10000 = var29;
                        var10001 = false;
                        break label147;
                     }

                     boolean var2 = true;
                     boolean var1 = var3;
                     if (var8) {
                        label148: {
                           label127: {
                              try {
                                 if (this.d) {
                                    break label127;
                                 }
                              } catch (Exception var26) {
                                 var37 = var26;
                                 var10001 = false;
                                 break label141;
                              } catch (OutOfMemoryError var27) {
                                 var10000 = var27;
                                 var10001 = false;
                                 break label147;
                              }

                              var1 = var3;
                              break label148;
                           }

                           long var4;
                           try {
                              var4 = var9.b();
                           } catch (Exception var24) {
                              var37 = var24;
                              var10001 = false;
                              break label141;
                           } catch (OutOfMemoryError var25) {
                              var10000 = var25;
                              var10001 = false;
                              break label147;
                           }

                           var1 = var3;
                           if (var4 > 1510L) {
                              if (var4 >= 199990L) {
                                 var1 = var3;
                              } else if (var4 <= 5010L) {
                                 try {
                                    this.f = 1;
                                    al.c("timeSinceMsgSent in [2s, 5s], record stack");
                                 } catch (Exception var22) {
                                    var37 = var22;
                                    var10001 = false;
                                    break label141;
                                 } catch (OutOfMemoryError var23) {
                                    var10000 = var23;
                                    var10001 = false;
                                    break label147;
                                 }

                                 var1 = true;
                              } else {
                                 int var34;
                                 try {
                                    var34 = this.f + 1;
                                    this.f = var34;
                                 } catch (Exception var20) {
                                    var37 = var20;
                                    var10001 = false;
                                    break label141;
                                 } catch (OutOfMemoryError var21) {
                                    var10000 = var21;
                                    var10001 = false;
                                    break label147;
                                 }

                                 if ((var34 & var34 - 1) == 0) {
                                    var1 = var2;
                                 } else {
                                    var1 = false;
                                 }

                                 if (var1) {
                                    try {
                                       al.c("timeSinceMsgSent in (5s, 200s), should record stack:true");
                                    } catch (Exception var18) {
                                       var37 = var18;
                                       var10001 = false;
                                       break label141;
                                    } catch (OutOfMemoryError var19) {
                                       var10000 = var19;
                                       var10001 = false;
                                       break label147;
                                    }
                                 }
                              }
                           }
                        }
                     }

                     if (var1) {
                        try {
                           var9.d();
                        } catch (Exception var16) {
                           var37 = var16;
                           var10001 = false;
                           break label141;
                        } catch (OutOfMemoryError var17) {
                           var10000 = var17;
                           var10001 = false;
                           break label147;
                        }
                     }

                     try {
                        if (this.g != null && this.d) {
                           var9.a();
                           var9.b();
                        }
                     } catch (Exception var14) {
                        var37 = var14;
                        var10001 = false;
                        break label141;
                     } catch (OutOfMemoryError var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label147;
                     }

                     try {
                        ap.b(500L - (System.currentTimeMillis() - var6) % 500L);
                        continue;
                     } catch (Exception var12) {
                        var37 = var12;
                        var10001 = false;
                        break label141;
                     } catch (OutOfMemoryError var13) {
                        var10000 = var13;
                        var10001 = false;
                     }
                  }
               }
            }

            OutOfMemoryError var35 = var10000;
            al.b(var35);
            continue;
         }

         Exception var36 = var37;
         al.b(var36);
      }

   }

   public interface a {
   }
}
