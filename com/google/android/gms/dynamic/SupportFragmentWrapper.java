package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;

public final class SupportFragmentWrapper extends IFragmentWrapper.Stub {
   private Fragment zzie;

   private SupportFragmentWrapper(Fragment var1) {
      this.zzie = var1;
   }

   public static SupportFragmentWrapper wrap(Fragment var0) {
      return var0 != null ? new SupportFragmentWrapper(var0) : null;
   }

   public final Bundle getArguments() {
      return this.zzie.getArguments();
   }

   public final int getId() {
      return this.zzie.getId();
   }

   public final boolean getRetainInstance() {
      return this.zzie.getRetainInstance();
   }

   public final String getTag() {
      return this.zzie.getTag();
   }

   public final int getTargetRequestCode() {
      return this.zzie.getTargetRequestCode();
   }

   public final boolean getUserVisibleHint() {
      return this.zzie.getUserVisibleHint();
   }

   public final boolean isAdded() {
      return this.zzie.isAdded();
   }

   public final boolean isDetached() {
      return this.zzie.isDetached();
   }

   public final boolean isHidden() {
      return this.zzie.isHidden();
   }

   public final boolean isInLayout() {
      return this.zzie.isInLayout();
   }

   public final boolean isRemoving() {
      return this.zzie.isRemoving();
   }

   public final boolean isResumed() {
      return this.zzie.isResumed();
   }

   public final boolean isVisible() {
      return this.zzie.isVisible();
   }

   public final void setHasOptionsMenu(boolean var1) {
      this.zzie.setHasOptionsMenu(var1);
   }

   public final void setMenuVisibility(boolean var1) {
      this.zzie.setMenuVisibility(var1);
   }

   public final void setRetainInstance(boolean var1) {
      this.zzie.setRetainInstance(var1);
   }

   public final void setUserVisibleHint(boolean var1) {
      this.zzie.setUserVisibleHint(var1);
   }

   public final void startActivity(Intent var1) {
      this.zzie.startActivity(var1);
   }

   public final void startActivityForResult(Intent var1, int var2) {
      this.zzie.startActivityForResult(var1, var2);
   }

   public final void zza(IObjectWrapper var1) {
      View var2 = (View)ObjectWrapper.unwrap(var1);
      this.zzie.registerForContextMenu(var2);
   }

   public final IObjectWrapper zzae() {
      return ObjectWrapper.wrap(this.zzie.getActivity());
   }

   public final IFragmentWrapper zzaf() {
      return wrap(this.zzie.getParentFragment());
   }

   public final IObjectWrapper zzag() {
      return ObjectWrapper.wrap(this.zzie.getResources());
   }

   public final IFragmentWrapper zzah() {
      return wrap(this.zzie.getTargetFragment());
   }

   public final IObjectWrapper zzai() {
      return ObjectWrapper.wrap(this.zzie.getView());
   }

   public final void zzb(IObjectWrapper var1) {
      View var2 = (View)ObjectWrapper.unwrap(var1);
      this.zzie.unregisterForContextMenu(var2);
   }
}
