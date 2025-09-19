package me.jessyan.autosize;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

public class FragmentLifecycleCallbacksImplToAndroidx extends FragmentManager.FragmentLifecycleCallbacks {
   private AutoAdaptStrategy mAutoAdaptStrategy;

   public FragmentLifecycleCallbacksImplToAndroidx(AutoAdaptStrategy var1) {
      this.mAutoAdaptStrategy = var1;
   }

   public void onFragmentCreated(FragmentManager var1, Fragment var2, Bundle var3) {
      AutoAdaptStrategy var4 = this.mAutoAdaptStrategy;
      if (var4 != null) {
         var4.applyAdapt(var2, var2.getActivity());
      }

   }

   public void setAutoAdaptStrategy(AutoAdaptStrategy var1) {
      this.mAutoAdaptStrategy = var1;
   }
}
