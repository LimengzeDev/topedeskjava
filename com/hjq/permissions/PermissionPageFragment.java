package com.hjq.permissions;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import java.util.ArrayList;
import java.util.List;

public final class PermissionPageFragment extends Fragment implements Runnable {
   private static final String REQUEST_PERMISSIONS = "request_permissions";
   private OnPermissionPageCallback mCallBack;
   private boolean mRequestFlag;
   private boolean mStartActivityFlag;

   public static void beginRequest(Activity var0, ArrayList<String> var1, OnPermissionPageCallback var2) {
      PermissionPageFragment var3 = new PermissionPageFragment();
      Bundle var4 = new Bundle();
      var4.putStringArrayList("request_permissions", var1);
      var3.setArguments(var4);
      var3.setRetainInstance(true);
      var3.setRequestFlag(true);
      var3.setCallBack(var2);
      var3.attachActivity(var0);
   }

   public void attachActivity(Activity var1) {
      var1.getFragmentManager().beginTransaction().add(this, this.toString()).commitAllowingStateLoss();
   }

   public void detachActivity(Activity var1) {
      var1.getFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
   }

   public void onActivityResult(int var1, int var2, Intent var3) {
      if (var1 == 1025) {
         Activity var4 = this.getActivity();
         Bundle var5 = this.getArguments();
         if (var4 != null && var5 != null) {
            ArrayList var6 = var5.getStringArrayList("request_permissions");
            if (var6 != null && !var6.isEmpty()) {
               PermissionUtils.postActivityResult(var6, this);
            }
         }

      }
   }

   public void onHiddenChanged(boolean var1) {
      super.onHiddenChanged(var1);
      SensorsDataAutoTrackHelper.trackOnHiddenChanged(this, var1);
   }

   public void onResume() {
      super.onResume();
      if (!this.mRequestFlag) {
         this.detachActivity(this.getActivity());
         SensorsDataAutoTrackHelper.trackFragmentResume(this);
      } else if (this.mStartActivityFlag) {
         SensorsDataAutoTrackHelper.trackFragmentResume(this);
      } else {
         this.mStartActivityFlag = true;
         Bundle var1 = this.getArguments();
         Activity var2 = this.getActivity();
         if (var1 != null && var2 != null) {
            ArrayList var3 = var1.getStringArrayList("request_permissions");
            this.startActivityForResult(PermissionUtils.getSmartPermissionIntent(this.getActivity(), var3), 1025);
            SensorsDataAutoTrackHelper.trackFragmentResume(this);
         } else {
            SensorsDataAutoTrackHelper.trackFragmentResume(this);
         }
      }
   }

   public void onViewCreated(View var1, Bundle var2) {
      super.onViewCreated(var1, var2);
      SensorsDataAutoTrackHelper.onFragmentViewCreated(this, var1, var2);
   }

   public void run() {
      if (this.isAdded()) {
         Activity var1 = this.getActivity();
         if (var1 != null) {
            OnPermissionPageCallback var2 = this.mCallBack;
            this.mCallBack = null;
            if (var2 == null) {
               this.detachActivity(this.getActivity());
            } else {
               ArrayList var3 = this.getArguments().getStringArrayList("request_permissions");
               if (PermissionApi.getGrantedPermissions((Context)var1, (List)var3).size() == var3.size()) {
                  var2.onGranted();
               } else {
                  var2.onDenied();
               }

            }
         }
      }
   }

   public void setCallBack(OnPermissionPageCallback var1) {
      this.mCallBack = var1;
   }

   public void setRequestFlag(boolean var1) {
      this.mRequestFlag = var1;
   }

   public void setUserVisibleHint(boolean var1) {
      super.setUserVisibleHint(var1);
      SensorsDataAutoTrackHelper.trackFragmentSetUserVisibleHint(this, var1);
   }
}
