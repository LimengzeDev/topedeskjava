package com.hjq.permissions;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public final class PermissionFragment extends Fragment implements Runnable {
   private static final String REQUEST_CODE = "request_code";
   private static final List<Integer> REQUEST_CODE_ARRAY = new ArrayList();
   private static final String REQUEST_PERMISSIONS = "request_permissions";
   private OnPermissionCallback mCallBack;
   private boolean mDangerousRequest;
   private IPermissionInterceptor mInterceptor;
   private boolean mRequestFlag;
   private int mScreenOrientation;
   private boolean mSpecialRequest;

   public static void beginRequest(Activity var0, ArrayList<String> var1, IPermissionInterceptor var2, OnPermissionCallback var3) {
      PermissionFragment var7 = new PermissionFragment();
      Bundle var5 = new Bundle();

      int var4;
      List var6;
      do {
         var4 = (new Random()).nextInt((int)Math.pow(2.0, 8.0));
         var6 = REQUEST_CODE_ARRAY;
      } while(var6.contains(var4));

      var6.add(var4);
      var5.putInt("request_code", var4);
      var5.putStringArrayList("request_permissions", var1);
      var7.setArguments(var5);
      var7.setRetainInstance(true);
      var7.setRequestFlag(true);
      var7.setCallBack(var3);
      var7.setInterceptor(var2);
      var7.attachActivity(var0);
   }

   public void attachActivity(Activity var1) {
      var1.getFragmentManager().beginTransaction().add(this, this.toString()).commitAllowingStateLoss();
   }

   public void detachActivity(Activity var1) {
      var1.getFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
   }

   public void onActivityResult(int var1, int var2, Intent var3) {
      Activity var5 = this.getActivity();
      Bundle var4 = this.getArguments();
      if (var5 != null && var4 != null && !this.mDangerousRequest && var1 == var4.getInt("request_code")) {
         ArrayList var6 = var4.getStringArrayList("request_permissions");
         if (var6 != null && !var6.isEmpty()) {
            this.mDangerousRequest = true;
            PermissionUtils.postActivityResult(var6, this);
         }
      }

   }

   public void onAttach(Context var1) {
      super.onAttach(var1);
      Activity var3 = this.getActivity();
      if (var3 != null) {
         int var2 = var3.getRequestedOrientation();
         this.mScreenOrientation = var2;
         if (var2 == -1) {
            PermissionUtils.lockActivityOrientation(var3);
         }
      }
   }

   public void onDestroy() {
      super.onDestroy();
      this.mCallBack = null;
   }

   public void onDetach() {
      super.onDetach();
      Activity var1 = this.getActivity();
      if (var1 != null && this.mScreenOrientation == -1 && var1.getRequestedOrientation() != -1) {
         var1.setRequestedOrientation(-1);
      }

   }

   public void onHiddenChanged(boolean var1) {
      super.onHiddenChanged(var1);
      SensorsDataAutoTrackHelper.trackOnHiddenChanged(this, var1);
   }

   public void onRequestPermissionsResult(int var1, String[] var2, int[] var3) {
      if (var2 != null && var2.length != 0 && var3 != null && var3.length != 0) {
         Bundle var5 = this.getArguments();
         Activity var4 = this.getActivity();
         if (var4 != null && var5 != null && this.mInterceptor != null && var1 == var5.getInt("request_code")) {
            OnPermissionCallback var10 = this.mCallBack;
            this.mCallBack = null;
            IPermissionInterceptor var6 = this.mInterceptor;
            this.mInterceptor = null;
            PermissionUtils.optimizePermissionResults(var4, var2, var3);
            ArrayList var7 = PermissionUtils.asArrayList(var2);
            REQUEST_CODE_ARRAY.remove(var1);
            this.detachActivity(var4);
            List var8 = PermissionApi.getGrantedPermissions((List)var7, (int[])var3);
            if (var8.size() == var7.size()) {
               var6.grantedPermissions(var4, var7, var8, true, var10);
               return;
            }

            List var9 = PermissionApi.getDeniedPermissions((List)var7, (int[])var3);
            var6.deniedPermissions(var4, var7, var9, PermissionApi.isPermissionPermanentDenied(var4, var9), var10);
            if (!var8.isEmpty()) {
               var6.grantedPermissions(var4, var7, var8, false, var10);
            }
         }
      }

   }

   public void onResume() {
      super.onResume();
      if (!this.mRequestFlag) {
         this.detachActivity(this.getActivity());
         SensorsDataAutoTrackHelper.trackFragmentResume(this);
      } else if (this.mSpecialRequest) {
         SensorsDataAutoTrackHelper.trackFragmentResume(this);
      } else {
         this.mSpecialRequest = true;
         this.requestSpecialPermission();
         SensorsDataAutoTrackHelper.trackFragmentResume(this);
      }
   }

   public void onViewCreated(View var1, Bundle var2) {
      super.onViewCreated(var1, var2);
      SensorsDataAutoTrackHelper.onFragmentViewCreated(this, var1, var2);
   }

   public void requestDangerousPermission() {
      Activity var5 = this.getActivity();
      Bundle var6 = this.getArguments();
      if (var5 != null && var6 != null) {
         int var3 = var6.getInt("request_code");
         ArrayList var8 = var6.getStringArrayList("request_permissions");
         if (var8 != null && !var8.isEmpty()) {
            if (!AndroidVersion.isAndroid6()) {
               int var4 = var8.size();
               int[] var9 = new int[var4];

               for(int var1 = 0; var1 < var4; ++var1) {
                  byte var2;
                  if (PermissionApi.isGrantedPermission(var5, (String)var8.get(var1))) {
                     var2 = 0;
                  } else {
                     var2 = -1;
                  }

                  var9[var1] = var2;
               }

               this.onRequestPermissionsResult(var3, (String[])var8.toArray(new String[0]), var9);
               return;
            }

            ArrayList var7;
            if (AndroidVersion.isAndroid13() && var8.size() >= 2 && PermissionUtils.containsPermission(var8, "android.permission.BODY_SENSORS_BACKGROUND")) {
               var7 = new ArrayList(var8);
               var7.remove("android.permission.BODY_SENSORS_BACKGROUND");
               this.splitTwiceRequestPermission(var5, var8, var7, var3);
               return;
            }

            if (AndroidVersion.isAndroid10() && var8.size() >= 2 && PermissionUtils.containsPermission(var8, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
               var7 = new ArrayList(var8);
               var7.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
               this.splitTwiceRequestPermission(var5, var8, var7, var3);
               return;
            }

            if (AndroidVersion.isAndroid10() && PermissionUtils.containsPermission(var8, "android.permission.ACCESS_MEDIA_LOCATION") && PermissionUtils.containsPermission(var8, "android.permission.READ_EXTERNAL_STORAGE")) {
               var7 = new ArrayList(var8);
               var7.remove("android.permission.ACCESS_MEDIA_LOCATION");
               this.splitTwiceRequestPermission(var5, var8, var7, var3);
               return;
            }

            this.requestPermissions((String[])var8.toArray(new String[var8.size() - 1]), var3);
         }
      }

   }

   public void requestSpecialPermission() {
      Bundle var3 = this.getArguments();
      Activity var2 = this.getActivity();
      if (var3 != null && var2 != null) {
         Iterator var4 = var3.getStringArrayList("request_permissions").iterator();
         boolean var1 = false;

         while(true) {
            String var5;
            do {
               do {
                  do {
                     if (!var4.hasNext()) {
                        if (var1) {
                           return;
                        }

                        this.requestDangerousPermission();
                        return;
                     }

                     var5 = (String)var4.next();
                  } while(!PermissionApi.isSpecialPermission(var5));
               } while(PermissionApi.isGrantedPermission(var2, var5));
            } while(!AndroidVersion.isAndroid11() && PermissionUtils.equalsPermission(var5, "android.permission.MANAGE_EXTERNAL_STORAGE"));

            this.startActivityForResult(PermissionUtils.getSmartPermissionIntent(var2, PermissionUtils.asArrayList(var5)), this.getArguments().getInt("request_code"));
            var1 = true;
         }
      }
   }

   public void run() {
      if (this.isAdded()) {
         this.requestDangerousPermission();
      }
   }

   public void setCallBack(OnPermissionCallback var1) {
      this.mCallBack = var1;
   }

   public void setInterceptor(IPermissionInterceptor var1) {
      this.mInterceptor = var1;
   }

   public void setRequestFlag(boolean var1) {
      this.mRequestFlag = var1;
   }

   public void setUserVisibleHint(boolean var1) {
      super.setUserVisibleHint(var1);
      SensorsDataAutoTrackHelper.trackFragmentSetUserVisibleHint(this, var1);
   }

   public void splitTwiceRequestPermission(Activity var1, ArrayList<String> var2, ArrayList<String> var3, int var4) {
      ArrayList var6 = new ArrayList(var2);
      Iterator var5 = var3.iterator();

      while(var5.hasNext()) {
         var6.remove((String)var5.next());
      }

      beginRequest(var1, var3, new IPermissionInterceptor(this) {
         final PermissionFragment this$0;

         {
            this.this$0 = var1;
         }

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
      }, new OnPermissionCallback(this, var1, var6, var2, var4) {
         final PermissionFragment this$0;
         final Activity val$activity;
         final ArrayList val$allPermissions;
         final int val$requestCode;
         final ArrayList val$secondPermissions;

         {
            this.this$0 = var1;
            this.val$activity = var2;
            this.val$secondPermissions = var3;
            this.val$allPermissions = var4;
            this.val$requestCode = var5;
         }

         // $FF: synthetic method
         public void lambda$onGranted$0$com_hjq_permissions_PermissionFragment$2/* $FF was: lambda$onGranted$0$com-hjq-permissions-PermissionFragment$2*/(Activity var1, ArrayList var2, ArrayList var3, int var4) {
            PermissionFragment.beginRequest(var1, var2, new IPermissionInterceptor(this) {
               final <undefinedtype> this$1;

               {
                  this.this$1 = var1;
               }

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
            }, new OnPermissionCallback(this, var3, var4, var2) {
               final <undefinedtype> this$1;
               final ArrayList val$allPermissions;
               final int val$requestCode;
               final ArrayList val$secondPermissions;

               {
                  this.this$1 = var1;
                  this.val$allPermissions = var2;
                  this.val$requestCode = var3;
                  this.val$secondPermissions = var4;
               }

               public void onDenied(List<String> var1, boolean var2) {
                  if (this.this$1.this$0.isAdded()) {
                     int[] var5 = new int[this.val$allPermissions.size()];

                     for(int var3 = 0; var3 < this.val$allPermissions.size(); ++var3) {
                        byte var4;
                        if (PermissionUtils.containsPermission(this.val$secondPermissions, (String)this.val$allPermissions.get(var3))) {
                           var4 = -1;
                        } else {
                           var4 = 0;
                        }

                        var5[var3] = var4;
                     }

                     this.this$1.this$0.onRequestPermissionsResult(this.val$requestCode, (String[])this.val$allPermissions.toArray(new String[0]), var5);
                  }
               }

               public void onGranted(List<String> var1, boolean var2) {
                  if (var2 && this.this$1.this$0.isAdded()) {
                     int[] var3 = new int[this.val$allPermissions.size()];
                     Arrays.fill(var3, 0);
                     this.this$1.this$0.onRequestPermissionsResult(this.val$requestCode, (String[])this.val$allPermissions.toArray(new String[0]), var3);
                  }

               }
            });
         }

         public void onDenied(List<String> var1, boolean var2) {
            if (this.this$0.isAdded()) {
               int[] var3 = new int[this.val$allPermissions.size()];
               Arrays.fill(var3, -1);
               this.this$0.onRequestPermissionsResult(this.val$requestCode, (String[])this.val$allPermissions.toArray(new String[0]), var3);
            }
         }

         public void onGranted(List<String> var1, boolean var2) {
            if (var2 && this.this$0.isAdded()) {
               long var3;
               if (AndroidVersion.isAndroid13()) {
                  var3 = 150L;
               } else {
                  var3 = 0L;
               }

               PermissionUtils.postDelayed(new PermissionFragment$2$$ExternalSyntheticLambda0(this, this.val$activity, this.val$secondPermissions, this.val$allPermissions, this.val$requestCode), var3);
            }

         }
      });
   }
}
