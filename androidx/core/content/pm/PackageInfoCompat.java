package androidx.core.content.pm;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build.VERSION;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class PackageInfoCompat {
   private PackageInfoCompat() {
   }

   private static boolean byteArrayContains(byte[][] var0, byte[] var1) {
      int var3 = var0.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         if (Arrays.equals(var1, var0[var2])) {
            return true;
         }
      }

      return false;
   }

   private static byte[] computeSHA256Digest(byte[] var0) {
      try {
         var0 = MessageDigest.getInstance("SHA256").digest(var0);
         return var0;
      } catch (NoSuchAlgorithmException var1) {
         throw new RuntimeException("Device doesn't support SHA256 cert checking", var1);
      }
   }

   public static long getLongVersionCode(PackageInfo var0) {
      return VERSION.SDK_INT >= 28 ? var0.getLongVersionCode() : (long)var0.versionCode;
   }

   public static List<Signature> getSignatures(PackageManager var0, String var1) throws PackageManager.NameNotFoundException {
      Signature[] var3;
      if (VERSION.SDK_INT >= 28) {
         SigningInfo var2 = var0.getPackageInfo(var1, 134217728).signingInfo;
         if (PackageInfoCompat.Api28Impl.hasMultipleSigners(var2)) {
            var3 = PackageInfoCompat.Api28Impl.getApkContentsSigners(var2);
         } else {
            var3 = PackageInfoCompat.Api28Impl.getSigningCertificateHistory(var2);
         }
      } else {
         var3 = var0.getPackageInfo(var1, 64).signatures;
      }

      return var3 == null ? Collections.emptyList() : Arrays.asList(var3);
   }

   public static boolean hasSignatures(PackageManager var0, String var1, Map<byte[], Integer> var2, boolean var3) throws PackageManager.NameNotFoundException {
      if (var2.isEmpty()) {
         return false;
      } else {
         Set var6 = var2.keySet();
         Iterator var7 = var6.iterator();

         int var4;
         StringBuilder var8;
         while(var7.hasNext()) {
            byte[] var5 = (byte[])var7.next();
            if (var5 == null) {
               var8 = new StringBuilder();
               var8.append("Cert byte array cannot be null when verifying ");
               var8.append(var1);
               throw new IllegalArgumentException(var8.toString());
            }

            Integer var13 = (Integer)var2.get(var5);
            if (var13 == null) {
               var8 = new StringBuilder();
               var8.append("Type must be specified for cert when verifying ");
               var8.append(var1);
               throw new IllegalArgumentException(var8.toString());
            }

            var4 = var13;
            if (var4 != 0 && var4 != 1) {
               var8 = new StringBuilder();
               var8.append("Unsupported certificate type ");
               var8.append(var13);
               var8.append(" when verifying ");
               var8.append(var1);
               throw new IllegalArgumentException(var8.toString());
            }
         }

         List var14 = getSignatures(var0, var1);
         byte[] var16;
         if (!var3 && VERSION.SDK_INT >= 28) {
            Iterator var15 = var6.iterator();

            do {
               if (!var15.hasNext()) {
                  return true;
               }

               var16 = (byte[])var15.next();
            } while(PackageInfoCompat.Api28Impl.hasSigningCertificate(var0, var1, var16, (Integer)var2.get(var16)));

            return false;
         } else {
            if (var14.size() != 0 && var2.size() <= var14.size() && (!var3 || var2.size() == var14.size())) {
               var3 = var2.containsValue(1);
               byte[][] var9 = null;
               if (var3) {
                  byte[][] var10 = new byte[var14.size()][];
                  var4 = 0;

                  while(true) {
                     var9 = var10;
                     if (var4 >= var14.size()) {
                        break;
                     }

                     var10[var4] = computeSHA256Digest(((Signature)var14.get(var4)).toByteArray());
                     ++var4;
                  }
               }

               Iterator var11 = var6.iterator();
               if (var11.hasNext()) {
                  var16 = (byte[])var11.next();
                  Integer var12 = (Integer)var2.get(var16);
                  var4 = var12;
                  if (var4 != 0) {
                     if (var4 != 1) {
                        var8 = new StringBuilder();
                        var8.append("Unsupported certificate type ");
                        var8.append(var12);
                        throw new IllegalArgumentException(var8.toString());
                     }

                     if (!byteArrayContains(var9, var16)) {
                        return false;
                     }
                  } else if (!var14.contains(new Signature(var16))) {
                     return false;
                  }

                  return true;
               }
            }

            return false;
         }
      }
   }

   private static class Api28Impl {
      static Signature[] getApkContentsSigners(SigningInfo var0) {
         return var0.getApkContentsSigners();
      }

      static Signature[] getSigningCertificateHistory(SigningInfo var0) {
         return var0.getSigningCertificateHistory();
      }

      static boolean hasMultipleSigners(SigningInfo var0) {
         return var0.hasMultipleSigners();
      }

      static boolean hasSigningCertificate(PackageManager var0, String var1, byte[] var2, int var3) {
         return var0.hasSigningCertificate(var1, var2, var3);
      }
   }
}
