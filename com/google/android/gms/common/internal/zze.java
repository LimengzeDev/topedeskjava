package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;

final class zze extends GmsClientSupervisor implements Handler.Callback {
   private final Handler mHandler;
   private final HashMap<GmsClientSupervisor.zza, zzf> zzdu = new HashMap();
   private final Context zzdv;
   private final ConnectionTracker zzdw;
   private final long zzdx;
   private final long zzdy;

   zze(Context var1) {
      this.zzdv = var1.getApplicationContext();
      this.mHandler = new com.google.android.gms.internal.common.zze(var1.getMainLooper(), this);
      this.zzdw = ConnectionTracker.getInstance();
      this.zzdx = 5000L;
      this.zzdy = 300000L;
   }

   // $FF: synthetic method
   static HashMap zza(zze var0) {
      return var0.zzdu;
   }

   // $FF: synthetic method
   static Handler zzb(zze var0) {
      return var0.mHandler;
   }

   // $FF: synthetic method
   static Context zzc(zze var0) {
      return var0.zzdv;
   }

   // $FF: synthetic method
   static ConnectionTracker zzd(zze var0) {
      return var0.zzdw;
   }

   // $FF: synthetic method
   static long zze(zze var0) {
      return var0.zzdy;
   }

   public final boolean handleMessage(Message var1) {
      int var2 = var1.what;
      Throwable var10000;
      boolean var10001;
      Throwable var164;
      if (var2 != 0) {
         if (var2 != 1) {
            return false;
         } else {
            HashMap var171 = this.zzdu;
            synchronized(var171){}

            label1390: {
               zzf var5;
               GmsClientSupervisor.zza var6;
               try {
                  var6 = (GmsClientSupervisor.zza)var1.obj;
                  var5 = (zzf)this.zzdu.get(var6);
               } catch (Throwable var158) {
                  var10000 = var158;
                  var10001 = false;
                  break label1390;
               }

               if (var5 != null) {
                  label1391: {
                     ComponentName var170;
                     try {
                        if (var5.getState() != 3) {
                           break label1391;
                        }

                        String var168 = String.valueOf(var6);
                        var2 = String.valueOf(var168).length();
                        StringBuilder var165 = new StringBuilder(var2 + 47);
                        var165.append("Timeout waiting for ServiceConnection callback ");
                        var165.append(var168);
                        String var166 = var165.toString();
                        Exception var169 = new Exception();
                        Log.e("GmsClientSupervisor", var166, var169);
                        var170 = var5.getComponentName();
                     } catch (Throwable var157) {
                        var10000 = var157;
                        var10001 = false;
                        break label1390;
                     }

                     ComponentName var167 = var170;
                     if (var170 == null) {
                        try {
                           var167 = var6.getComponentName();
                        } catch (Throwable var156) {
                           var10000 = var156;
                           var10001 = false;
                           break label1390;
                        }
                     }

                     var170 = var167;
                     if (var167 == null) {
                        try {
                           var170 = new ComponentName(var6.getPackage(), "unknown");
                        } catch (Throwable var155) {
                           var10000 = var155;
                           var10001 = false;
                           break label1390;
                        }
                     }

                     try {
                        var5.onServiceDisconnected(var170);
                     } catch (Throwable var154) {
                        var10000 = var154;
                        var10001 = false;
                        break label1390;
                     }
                  }
               }

               label1343:
               try {
                  return true;
               } catch (Throwable var153) {
                  var10000 = var153;
                  var10001 = false;
                  break label1343;
               }
            }

            while(true) {
               var164 = var10000;

               try {
                  throw var164;
               } catch (Throwable var151) {
                  var10000 = var151;
                  var10001 = false;
                  continue;
               }
            }
         }
      } else {
         HashMap var3 = this.zzdu;
         synchronized(var3){}

         label1392: {
            zzf var4;
            GmsClientSupervisor.zza var163;
            try {
               var163 = (GmsClientSupervisor.zza)var1.obj;
               var4 = (zzf)this.zzdu.get(var163);
            } catch (Throwable var162) {
               var10000 = var162;
               var10001 = false;
               break label1392;
            }

            if (var4 != null) {
               label1378: {
                  try {
                     if (!var4.zzr()) {
                        break label1378;
                     }

                     if (var4.isBound()) {
                        var4.zzf("GmsClientSupervisor");
                     }
                  } catch (Throwable var161) {
                     var10000 = var161;
                     var10001 = false;
                     break label1392;
                  }

                  try {
                     this.zzdu.remove(var163);
                  } catch (Throwable var160) {
                     var10000 = var160;
                     var10001 = false;
                     break label1392;
                  }
               }
            }

            label1371:
            try {
               return true;
            } catch (Throwable var159) {
               var10000 = var159;
               var10001 = false;
               break label1371;
            }
         }

         while(true) {
            var164 = var10000;

            try {
               throw var164;
            } catch (Throwable var152) {
               var10000 = var152;
               var10001 = false;
               continue;
            }
         }
      }
   }

   protected final boolean zza(GmsClientSupervisor.zza var1, ServiceConnection var2, String var3) {
      Preconditions.checkNotNull(var2, "ServiceConnection must not be null");
      HashMap var7 = this.zzdu;
      synchronized(var7){}

      Throwable var10000;
      boolean var10001;
      label617: {
         zzf var6;
         try {
            var6 = (zzf)this.zzdu.get(var1);
         } catch (Throwable var79) {
            var10000 = var79;
            var10001 = false;
            break label617;
         }

         int var4;
         label609: {
            zzf var80;
            if (var6 == null) {
               try {
                  var6 = new zzf(this, var1);
                  var6.zza(var2, var3);
                  var6.zze(var3);
                  this.zzdu.put(var1, var6);
               } catch (Throwable var77) {
                  var10000 = var77;
                  var10001 = false;
                  break label617;
               }

               var80 = var6;
            } else {
               try {
                  this.mHandler.removeMessages(0, var1);
                  if (var6.zza(var2)) {
                     break label609;
                  }

                  var6.zza(var2, var3);
                  var4 = var6.getState();
               } catch (Throwable var78) {
                  var10000 = var78;
                  var10001 = false;
                  break label617;
               }

               if (var4 != 1) {
                  if (var4 != 2) {
                     var80 = var6;
                  } else {
                     try {
                        var6.zze(var3);
                     } catch (Throwable var76) {
                        var10000 = var76;
                        var10001 = false;
                        break label617;
                     }

                     var80 = var6;
                  }
               } else {
                  try {
                     var2.onServiceConnected(var6.getComponentName(), var6.getBinder());
                  } catch (Throwable var75) {
                     var10000 = var75;
                     var10001 = false;
                     break label617;
                  }

                  var80 = var6;
               }
            }

            try {
               boolean var5 = var80.isBound();
               return var5;
            } catch (Throwable var73) {
               var10000 = var73;
               var10001 = false;
               break label617;
            }
         }

         label593:
         try {
            String var83 = String.valueOf(var1);
            var4 = String.valueOf(var83).length();
            StringBuilder var84 = new StringBuilder(var4 + 81);
            var84.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
            var84.append(var83);
            IllegalStateException var81 = new IllegalStateException(var84.toString());
            throw var81;
         } catch (Throwable var74) {
            var10000 = var74;
            var10001 = false;
            break label593;
         }
      }

      while(true) {
         Throwable var82 = var10000;

         try {
            throw var82;
         } catch (Throwable var72) {
            var10000 = var72;
            var10001 = false;
            continue;
         }
      }
   }

   protected final void zzb(GmsClientSupervisor.zza var1, ServiceConnection var2, String var3) {
      Preconditions.checkNotNull(var2, "ServiceConnection must not be null");
      HashMap var5 = this.zzdu;
      synchronized(var5){}

      Throwable var10000;
      boolean var10001;
      label368: {
         zzf var6;
         try {
            var6 = (zzf)this.zzdu.get(var1);
         } catch (Throwable var48) {
            var10000 = var48;
            var10001 = false;
            break label368;
         }

         int var4;
         String var49;
         IllegalStateException var52;
         StringBuilder var53;
         if (var6 != null) {
            label362: {
               label361: {
                  try {
                     if (var6.zza(var2)) {
                        var6.zzb(var2, var3);
                        if (var6.zzr()) {
                           Message var50 = this.mHandler.obtainMessage(0, var1);
                           this.mHandler.sendMessageDelayed(var50, this.zzdx);
                        }
                        break label361;
                     }
                  } catch (Throwable var46) {
                     var10000 = var46;
                     var10001 = false;
                     break label362;
                  }

                  try {
                     var49 = String.valueOf(var1);
                     var4 = String.valueOf(var49).length();
                     var53 = new StringBuilder(var4 + 76);
                     var53.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                     var53.append(var49);
                     var52 = new IllegalStateException(var53.toString());
                     throw var52;
                  } catch (Throwable var45) {
                     var10000 = var45;
                     var10001 = false;
                     break label362;
                  }
               }

               label352:
               try {
                  return;
               } catch (Throwable var44) {
                  var10000 = var44;
                  var10001 = false;
                  break label352;
               }
            }
         } else {
            label364:
            try {
               var49 = String.valueOf(var1);
               var4 = String.valueOf(var49).length();
               var53 = new StringBuilder(var4 + 50);
               var53.append("Nonexistent connection status for service config: ");
               var53.append(var49);
               var52 = new IllegalStateException(var53.toString());
               throw var52;
            } catch (Throwable var47) {
               var10000 = var47;
               var10001 = false;
               break label364;
            }
         }
      }

      while(true) {
         Throwable var51 = var10000;

         try {
            throw var51;
         } catch (Throwable var43) {
            var10000 = var43;
            var10001 = false;
            continue;
         }
      }
   }
}
