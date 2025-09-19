package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;
import javax.annotation.CheckReturnValue;

@CheckReturnValue
public class GoogleSignatureVerifier {
   private static GoogleSignatureVerifier zzam;
   private final Context mContext;
   private volatile String zzan;

   private GoogleSignatureVerifier(Context var1) {
      this.mContext = var1.getApplicationContext();
   }

   public static GoogleSignatureVerifier getInstance(Context var0) {
      Preconditions.checkNotNull(var0);
      Class var1 = GoogleSignatureVerifier.class;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label131: {
         try {
            if (zzam == null) {
               zzc.zza(var0);
               GoogleSignatureVerifier var2 = new GoogleSignatureVerifier(var0);
               zzam = var2;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label131;
         }

         label128:
         try {
            return zzam;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label128;
         }
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   private static zze zza(PackageInfo var0, zze... var1) {
      if (var0.signatures == null) {
         return null;
      } else if (var0.signatures.length != 1) {
         Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
         return null;
      } else {
         Signature[] var3 = var0.signatures;
         int var2 = 0;

         for(zzf var4 = new zzf(var3[0].toByteArray()); var2 < var1.length; ++var2) {
            if (var1[var2].equals(var4)) {
               return var1[var2];
            }
         }

         return null;
      }
   }

   private final zzm zza(String var1, int var2) {
      label53: {
         boolean var10001;
         boolean var3;
         PackageInfo var4;
         try {
            var4 = Wrappers.packageManager(this.mContext).zza(var1, 64, var2);
            var3 = GooglePlayServicesUtilLight.honorsDebugCertificates(this.mContext);
         } catch (PackageManager.NameNotFoundException var10) {
            var10001 = false;
            break label53;
         }

         if (var4 == null) {
            try {
               return zzm.zzb("null pkg");
            } catch (PackageManager.NameNotFoundException var8) {
               var10001 = false;
            }
         } else {
            label54: {
               try {
                  if (var4.signatures.length != 1) {
                     return zzm.zzb("single cert required");
                  }
               } catch (PackageManager.NameNotFoundException var11) {
                  var10001 = false;
                  break label54;
               }

               try {
                  zzf var6 = new zzf(var4.signatures[0].toByteArray());
                  String var5 = var4.packageName;
                  zzm var7 = zzc.zza(var5, var6, var3, false);
                  if (var7.zzad && var4.applicationInfo != null && (var4.applicationInfo.flags & 2) != 0 && zzc.zza(var5, var6, false, true).zzad) {
                     zzm var12 = zzm.zzb("debuggable release cert app rejected");
                     return var12;
                  }

                  return var7;
               } catch (PackageManager.NameNotFoundException var9) {
                  var10001 = false;
               }
            }
         }
      }

      var1 = String.valueOf(var1);
      if (var1.length() != 0) {
         var1 = "no pkg ".concat(var1);
      } else {
         var1 = new String("no pkg ");
      }

      return zzm.zzb(var1);
   }

   public static boolean zza(PackageInfo var0, boolean var1) {
      if (var0 != null && var0.signatures != null) {
         zze var2;
         if (var1) {
            var2 = zza(var0, zzh.zzx);
         } else {
            var2 = zza(var0, zzh.zzx[0]);
         }

         if (var2 != null) {
            return true;
         }
      }

      return false;
   }

   private final zzm zzc(String var1) {
      if (var1 == null) {
         return zzm.zzb("null pkg");
      } else if (var1.equals(this.zzan)) {
         return zzm.zze();
      } else {
         PackageInfo var6;
         try {
            var6 = Wrappers.packageManager(this.mContext).getPackageInfo(var1, 64);
         } catch (PackageManager.NameNotFoundException var7) {
            var1 = String.valueOf(var1);
            if (var1.length() != 0) {
               var1 = "no pkg ".concat(var1);
            } else {
               var1 = new String("no pkg ");
            }

            return zzm.zzb(var1);
         }

         boolean var2 = GooglePlayServicesUtilLight.honorsDebugCertificates(this.mContext);
         zzm var3;
         if (var6 == null) {
            var3 = zzm.zzb("null pkg");
         } else if (var6.signatures.length != 1) {
            var3 = zzm.zzb("single cert required");
         } else {
            zzf var5 = new zzf(var6.signatures[0].toByteArray());
            String var4 = var6.packageName;
            var3 = zzc.zza(var4, var5, var2, false);
            if (var3.zzad && var6.applicationInfo != null && (var6.applicationInfo.flags & 2) != 0 && zzc.zza(var4, var5, false, true).zzad) {
               var3 = zzm.zzb("debuggable release cert app rejected");
            }
         }

         if (var3.zzad) {
            this.zzan = var1;
         }

         return var3;
      }
   }

   public boolean isGooglePublicSignedPackage(PackageInfo var1) {
      if (var1 == null) {
         return false;
      } else if (zza(var1, false)) {
         return true;
      } else {
         if (zza(var1, true)) {
            if (GooglePlayServicesUtilLight.honorsDebugCertificates(this.mContext)) {
               return true;
            }

            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
         }

         return false;
      }
   }

   public boolean isPackageGoogleSigned(String var1) {
      zzm var2 = this.zzc(var1);
      var2.zzf();
      return var2.zzad;
   }

   public boolean isUidGoogleSigned(int var1) {
      String[] var6 = Wrappers.packageManager(this.mContext).getPackagesForUid(var1);
      zzm var4;
      if (var6 != null && var6.length != 0) {
         var4 = null;
         int var3 = var6.length;

         zzm var5;
         for(int var2 = 0; var2 < var3; var4 = var5) {
            var5 = this.zza(var6[var2], var1);
            var4 = var5;
            if (var5.zzad) {
               break;
            }

            ++var2;
         }
      } else {
         var4 = zzm.zzb("no pkgs");
      }

      var4.zzf();
      return var4.zzad;
   }
}
