package com.hjq.permissions;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class XXPermissions {
   public static final int REQUEST_CODE = 1025;
   private static Boolean sCheckMode;
   private static IPermissionInterceptor sInterceptor;
   private Boolean mCheckMode;
   private final Context mContext;
   private IPermissionInterceptor mInterceptor;
   private List<String> mPermissions;

   private XXPermissions(Context var1) {
      this.mContext = var1;
   }

   public static boolean containsSpecial(List<String> var0) {
      return PermissionApi.containsSpecialPermission(var0);
   }

   public static boolean containsSpecial(String... var0) {
      return containsSpecial((List)PermissionUtils.asArrayList(var0));
   }

   public static List<String> getDenied(Context var0, List<String> var1) {
      return PermissionApi.getDeniedPermissions(var0, var1);
   }

   public static List<String> getDenied(Context var0, String... var1) {
      return getDenied(var0, (List)PermissionUtils.asArrayList(var1));
   }

   public static List<String> getDenied(Context var0, String[]... var1) {
      return getDenied(var0, (List)PermissionUtils.asArrayLists(var1));
   }

   public static IPermissionInterceptor getInterceptor() {
      if (sInterceptor == null) {
         sInterceptor = new IPermissionInterceptor() {
            // $FF: synthetic method
            public void deniedPermissions(Activity var1, List var2, List var3, boolean var4, OnPermissionCallback var5) {
               IPermissionInterceptor$-CC.$default$deniedPermissions(this, var1, var2, var3, var4, var5);
            }

            // $FF: synthetic method
            public void grantedPermissions(Activity var1, List var2, List var3, boolean var4, OnPermissionCallback var5) {
               IPermissionInterceptor$-CC.$default$grantedPermissions(this, var1, var2, var3, var4, var5);
            }

            // $FF: synthetic method
            public void requestPermissions(Activity var1, List var2, OnPermissionCallback var3) {
               IPermissionInterceptor$-CC.$default$requestPermissions(this, var1, var2, var3);
            }
         };
      }

      return sInterceptor;
   }

   private boolean isCheckMode() {
      if (this.mCheckMode == null) {
         if (sCheckMode == null) {
            sCheckMode = PermissionUtils.isDebugMode(this.mContext);
         }

         this.mCheckMode = sCheckMode;
      }

      return this.mCheckMode;
   }

   public static boolean isGranted(Context var0, List<String> var1) {
      return PermissionApi.isGrantedPermissions(var0, var1);
   }

   public static boolean isGranted(Context var0, String... var1) {
      return isGranted(var0, (List)PermissionUtils.asArrayList(var1));
   }

   public static boolean isGranted(Context var0, String[]... var1) {
      return isGranted(var0, (List)PermissionUtils.asArrayLists(var1));
   }

   public static boolean isPermanentDenied(Activity var0, List<String> var1) {
      return PermissionApi.isPermissionPermanentDenied(var0, var1);
   }

   public static boolean isPermanentDenied(Activity var0, String... var1) {
      return isPermanentDenied(var0, (List)PermissionUtils.asArrayList(var1));
   }

   public static boolean isPermanentDenied(Activity var0, String[]... var1) {
      return isPermanentDenied(var0, (List)PermissionUtils.asArrayLists(var1));
   }

   public static boolean isSpecial(String var0) {
      return PermissionApi.isSpecialPermission(var0);
   }

   public static void setCheckMode(boolean var0) {
      sCheckMode = var0;
   }

   public static void setInterceptor(IPermissionInterceptor var0) {
      sInterceptor = var0;
   }

   public static void startPermissionActivity(Activity var0) {
      List var1 = (List)null;
      startPermissionActivity((Activity)var0, (List)null);
   }

   public static void startPermissionActivity(Activity var0, String var1, OnPermissionPageCallback var2) {
      startPermissionActivity((Activity)var0, (List)PermissionUtils.asArrayList(var1), var2);
   }

   public static void startPermissionActivity(Activity var0, List<String> var1) {
      startPermissionActivity((Activity)var0, var1, 1025);
   }

   public static void startPermissionActivity(Activity var0, List<String> var1, int var2) {
      var0.startActivityForResult(PermissionUtils.getSmartPermissionIntent(var0, var1), var2);
   }

   public static void startPermissionActivity(Activity var0, List<String> var1, OnPermissionPageCallback var2) {
      PermissionPageFragment.beginRequest(var0, (ArrayList)var1, var2);
   }

   public static void startPermissionActivity(Activity var0, String... var1) {
      startPermissionActivity((Activity)var0, (List)PermissionUtils.asArrayList(var1));
   }

   public static void startPermissionActivity(Activity var0, String[] var1, OnPermissionPageCallback var2) {
      startPermissionActivity((Activity)var0, (List)PermissionUtils.asArrayLists(var1), var2);
   }

   public static void startPermissionActivity(Activity var0, String[]... var1) {
      startPermissionActivity((Activity)var0, (List)PermissionUtils.asArrayLists(var1));
   }

   public static void startPermissionActivity(Fragment var0) {
      List var1 = (List)null;
      startPermissionActivity((Fragment)var0, (List)null);
   }

   public static void startPermissionActivity(Fragment var0, String var1, OnPermissionPageCallback var2) {
      startPermissionActivity((Fragment)var0, (List)PermissionUtils.asArrayList(var1), var2);
   }

   public static void startPermissionActivity(Fragment var0, List<String> var1) {
      startPermissionActivity((Fragment)var0, var1, 1025);
   }

   public static void startPermissionActivity(Fragment var0, List<String> var1, int var2) {
      Activity var3 = var0.getActivity();
      if (var3 != null) {
         var0.startActivityForResult(PermissionUtils.getSmartPermissionIntent(var3, var1), var2);
      }
   }

   public static void startPermissionActivity(Fragment var0, List<String> var1, OnPermissionPageCallback var2) {
      Activity var3 = var0.getActivity();
      if (var3 != null && !var3.isFinishing()) {
         if (VERSION.SDK_INT >= 17 && var3.isDestroyed()) {
            return;
         }

         PermissionPageFragment.beginRequest(var3, (ArrayList)var1, var2);
      }

   }

   public static void startPermissionActivity(Fragment var0, String... var1) {
      startPermissionActivity((Fragment)var0, (List)PermissionUtils.asArrayList(var1));
   }

   public static void startPermissionActivity(Fragment var0, String[] var1, OnPermissionPageCallback var2) {
      startPermissionActivity((Fragment)var0, (List)PermissionUtils.asArrayLists(var1), var2);
   }

   public static void startPermissionActivity(Fragment var0, String[]... var1) {
      startPermissionActivity((Fragment)var0, (List)PermissionUtils.asArrayLists(var1));
   }

   public static void startPermissionActivity(Context var0) {
      List var1 = (List)null;
      startPermissionActivity((Context)var0, (List)null);
   }

   public static void startPermissionActivity(Context var0, List<String> var1) {
      Activity var2 = PermissionUtils.findActivity(var0);
      if (var2 != null) {
         startPermissionActivity(var2, var1);
      } else {
         Intent var3 = PermissionUtils.getSmartPermissionIntent(var0, var1);
         if (!(var0 instanceof Activity)) {
            var3.addFlags(268435456);
         }

         var0.startActivity(var3);
      }
   }

   public static void startPermissionActivity(Context var0, String... var1) {
      startPermissionActivity((Context)var0, (List)PermissionUtils.asArrayList(var1));
   }

   public static void startPermissionActivity(Context var0, String[]... var1) {
      startPermissionActivity((Context)var0, (List)PermissionUtils.asArrayLists(var1));
   }

   public static void startPermissionActivity(androidx.fragment.app.Fragment var0) {
      List var1 = (List)null;
      startPermissionActivity((androidx.fragment.app.Fragment)var0, (List)null);
   }

   public static void startPermissionActivity(androidx.fragment.app.Fragment var0, String var1, OnPermissionPageCallback var2) {
      startPermissionActivity((androidx.fragment.app.Fragment)var0, (List)PermissionUtils.asArrayList(var1), var2);
   }

   public static void startPermissionActivity(androidx.fragment.app.Fragment var0, List<String> var1) {
      startPermissionActivity((androidx.fragment.app.Fragment)var0, var1, 1025);
   }

   public static void startPermissionActivity(androidx.fragment.app.Fragment var0, List<String> var1, int var2) {
      FragmentActivity var3 = var0.getActivity();
      if (var3 != null) {
         var0.startActivityForResult(PermissionUtils.getSmartPermissionIntent(var3, var1), var2);
      }
   }

   public static void startPermissionActivity(androidx.fragment.app.Fragment var0, List<String> var1, OnPermissionPageCallback var2) {
      FragmentActivity var3 = var0.getActivity();
      if (var3 != null && !var3.isFinishing()) {
         if (VERSION.SDK_INT >= 17 && var3.isDestroyed()) {
            return;
         }

         PermissionPageFragment.beginRequest(var3, (ArrayList)var1, var2);
      }

   }

   public static void startPermissionActivity(androidx.fragment.app.Fragment var0, String... var1) {
      startPermissionActivity((androidx.fragment.app.Fragment)var0, (List)PermissionUtils.asArrayList(var1));
   }

   public static void startPermissionActivity(androidx.fragment.app.Fragment var0, String[] var1, OnPermissionPageCallback var2) {
      startPermissionActivity((androidx.fragment.app.Fragment)var0, (List)PermissionUtils.asArrayLists(var1), var2);
   }

   public static void startPermissionActivity(androidx.fragment.app.Fragment var0, String[]... var1) {
      startPermissionActivity((androidx.fragment.app.Fragment)var0, (List)PermissionUtils.asArrayLists(var1));
   }

   public static XXPermissions with(Fragment var0) {
      return with((Context)var0.getActivity());
   }

   public static XXPermissions with(Context var0) {
      return new XXPermissions(var0);
   }

   public static XXPermissions with(androidx.fragment.app.Fragment var0) {
      return with((Context)var0.getActivity());
   }

   public XXPermissions interceptor(IPermissionInterceptor var1) {
      this.mInterceptor = var1;
      return this;
   }

   public XXPermissions permission(List<String> var1) {
      if (var1 != null && !var1.isEmpty()) {
         if (this.mPermissions == null) {
            this.mPermissions = new ArrayList(var1);
            return this;
         }

         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            String var3 = (String)var2.next();
            if (!PermissionUtils.containsPermission(this.mPermissions, var3)) {
               this.mPermissions.add(var3);
            }
         }
      }

      return this;
   }

   public XXPermissions permission(String... var1) {
      return this.permission((List)PermissionUtils.asArrayList(var1));
   }

   public XXPermissions permission(String[]... var1) {
      return this.permission((List)PermissionUtils.asArrayLists(var1));
   }

   public void request(OnPermissionCallback var1) {
      if (this.mContext != null) {
         if (this.mInterceptor == null) {
            this.mInterceptor = getInterceptor();
         }

         ArrayList var4 = new ArrayList(this.mPermissions);
         boolean var2 = this.isCheckMode();
         Activity var3 = PermissionUtils.findActivity(this.mContext);
         if (PermissionChecker.checkActivityStatus(var3, var2)) {
            if (PermissionChecker.checkPermissionArgument(var4, var2)) {
               if (var2) {
                  PermissionChecker.checkMediaLocationPermission(this.mContext, var4);
                  PermissionChecker.checkStoragePermission(this.mContext, var4);
                  PermissionChecker.checkBodySensorsPermission(var4);
                  PermissionChecker.checkLocationPermission(this.mContext, var4);
                  PermissionChecker.checkPictureInPicturePermission(this.mContext, var4);
                  PermissionChecker.checkTargetSdkVersion(this.mContext, var4);
                  PermissionChecker.checkManifestPermissions(this.mContext, var4);
               }

               PermissionChecker.optimizeDeprecatedPermission(var4);
               if (PermissionApi.isGrantedPermissions(this.mContext, var4)) {
                  if (var1 != null) {
                     this.mInterceptor.grantedPermissions(var3, var4, var4, true, var1);
                  }

               } else {
                  this.mInterceptor.requestPermissions(var3, var4, var1);
               }
            }
         }
      }
   }

   public boolean revokeOnKill() {
      if (this.mContext == null) {
         return false;
      } else if (!AndroidVersion.isAndroid13()) {
         return false;
      } else {
         try {
            if (this.mPermissions.size() == 1) {
               this.mContext.revokeSelfPermissionOnKill((String)this.mPermissions.get(0));
            } else {
               this.mContext.revokeSelfPermissionsOnKill(this.mPermissions);
            }

            return true;
         } catch (IllegalArgumentException var2) {
            if (!this.isCheckMode()) {
               var2.printStackTrace();
               return false;
            } else {
               throw var2;
            }
         }
      }
   }

   public XXPermissions unchecked() {
      this.mCheckMode = false;
      return this;
   }
}
