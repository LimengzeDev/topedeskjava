package com.google.android.gms.dynamic;

import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public final class FragmentWrapper extends IFragmentWrapper.Stub {
   private Fragment zzia;

   private FragmentWrapper(Fragment var1) {
      this.zzia = var1;
   }

   public static FragmentWrapper wrap(Fragment var0) {
      return var0 != null ? new FragmentWrapper(var0) : null;
   }

   public final Bundle getArguments() {
      return this.zzia.getArguments();
   }

   public final int getId() {
      return this.zzia.getId();
   }

   public final boolean getRetainInstance() {
      return this.zzia.getRetainInstance();
   }

   public final String getTag() {
      return this.zzia.getTag();
   }

   public final int getTargetRequestCode() {
      return this.zzia.getTargetRequestCode();
   }

   public final boolean getUserVisibleHint() {
      return this.zzia.getUserVisibleHint();
   }

   public final boolean isAdded() {
      return this.zzia.isAdded();
   }

   public final boolean isDetached() {
      return this.zzia.isDetached();
   }

   public final boolean isHidden() {
      return this.zzia.isHidden();
   }

   public final boolean isInLayout() {
      return this.zzia.isInLayout();
   }

   public final boolean isRemoving() {
      return this.zzia.isRemoving();
   }

   public final boolean isResumed() {
      return this.zzia.isResumed();
   }

   public final boolean isVisible() {
      return this.zzia.isVisible();
   }

   public final void setHasOptionsMenu(boolean var1) {
      this.zzia.setHasOptionsMenu(var1);
   }

   public final void setMenuVisibility(boolean var1) {
      this.zzia.setMenuVisibility(var1);
   }

   public final void setRetainInstance(boolean var1) {
      this.zzia.setRetainInstance(var1);
   }

   public final void setUserVisibleHint(boolean var1) {
      this.zzia.setUserVisibleHint(var1);
   }

   public final void startActivity(Intent var1) {
      this.zzia.startActivity(var1);
   }

   public final void startActivityForResult(Intent var1, int var2) {
      this.zzia.startActivityForResult(var1, var2);
   }

   public final void zza(IObjectWrapper var1) {
      View var2 = (View)ObjectWrapper.unwrap(var1);
      this.zzia.registerForContextMenu(var2);
   }

   public final IObjectWrapper zzae() {
      return ObjectWrapper.wrap(this.zzia.getActivity());
   }

   public final IFragmentWrapper zzaf() {
      return wrap(this.zzia.getParentFragment());
   }

   public final IObjectWrapper zzag() {
      return ObjectWrapper.wrap(this.zzia.getResources());
   }

   public final IFragmentWrapper zzah() {
      return wrap(this.zzia.getTargetFragment());
   }

   public final IObjectWrapper zzai() {
      return ObjectWrapper.wrap(this.zzia.getView());
   }

   public final void zzb(IObjectWrapper var1) {
      View var2 = (View)ObjectWrapper.unwrap(var1);
      this.zzia.unregisterForContextMenu(var2);
   }
}
