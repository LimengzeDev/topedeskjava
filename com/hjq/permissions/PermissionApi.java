package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

final class PermissionApi {
   private static final PermissionDelegate DELEGATE;

   static {
      if (AndroidVersion.isAndroid13()) {
         DELEGATE = new PermissionDelegateImplV33();
      } else if (AndroidVersion.isAndroid12()) {
         DELEGATE = new PermissionDelegateImplV31();
      } else if (AndroidVersion.isAndroid11()) {
         DELEGATE = new PermissionDelegateImplV30();
      } else if (AndroidVersion.isAndroid10()) {
         DELEGATE = new PermissionDelegateImplV29();
      } else if (AndroidVersion.isAndroid9()) {
         DELEGATE = new PermissionDelegateImplV28();
      } else if (AndroidVersion.isAndroid8()) {
         DELEGATE = new PermissionDelegateImplV26();
      } else if (AndroidVersion.isAndroid6()) {
         DELEGATE = new PermissionDelegateImplV23();
      } else {
         DELEGATE = new PermissionDelegateImplV14();
      }

   }

   static boolean containsSpecialPermission(List<String> var0) {
      if (var0 != null && !var0.isEmpty()) {
         Iterator var1 = var0.iterator();

         while(var1.hasNext()) {
            if (isSpecialPermission((String)var1.next())) {
               return true;
            }
         }
      }

      return false;
   }

   static List<String> getDeniedPermissions(Context var0, List<String> var1) {
      ArrayList var2 = new ArrayList(var1.size());
      Iterator var4 = var1.iterator();

      while(var4.hasNext()) {
         String var3 = (String)var4.next();
         if (!isGrantedPermission(var0, var3)) {
            var2.add(var3);
         }
      }

      return var2;
   }

   static List<String> getDeniedPermissions(List<String> var0, int[] var1) {
      ArrayList var3 = new ArrayList();

      for(int var2 = 0; var2 < var1.length; ++var2) {
         if (var1[var2] == -1) {
            var3.add(var0.get(var2));
         }
      }

      return var3;
   }

   static List<String> getGrantedPermissions(Context var0, List<String> var1) {
      ArrayList var2 = new ArrayList(var1.size());
      Iterator var4 = var1.iterator();

      while(var4.hasNext()) {
         String var3 = (String)var4.next();
         if (isGrantedPermission(var0, var3)) {
            var2.add(var3);
         }
      }

      return var2;
   }

   static List<String> getGrantedPermissions(List<String> var0, int[] var1) {
      ArrayList var3 = new ArrayList();

      for(int var2 = 0; var2 < var1.length; ++var2) {
         if (var1[var2] == 0) {
            var3.add(var0.get(var2));
         }
      }

      return var3;
   }

   static Intent getPermissionIntent(Context var0, String var1) {
      return DELEGATE.getPermissionIntent(var0, var1);
   }

   static boolean isGrantedPermission(Context var0, String var1) {
      return DELEGATE.isGrantedPermission(var0, var1);
   }

   static boolean isGrantedPermissions(Context var0, List<String> var1) {
      if (var1 != null && !var1.isEmpty()) {
         Iterator var2 = var1.iterator();

         do {
            if (!var2.hasNext()) {
               return true;
            }
         } while(isGrantedPermission(var0, (String)var2.next()));

         return false;
      } else {
         return false;
      }
   }

   static boolean isPermissionPermanentDenied(Activity var0, String var1) {
      return DELEGATE.isPermissionPermanentDenied(var0, var1);
   }

   static boolean isPermissionPermanentDenied(Activity var0, List<String> var1) {
      Iterator var2 = var1.iterator();

      do {
         if (!var2.hasNext()) {
            return false;
         }
      } while(!isPermissionPermanentDenied(var0, (String)var2.next()));

      return true;
   }

   static boolean isSpecialPermission(String var0) {
      return PermissionUtils.isSpecialPermission(var0);
   }
}
