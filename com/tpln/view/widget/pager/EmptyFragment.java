package com.tpln.view.widget.pager;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"},
   d2 = {"Lcom/tpln/view/widget/pager/EmptyFragment;", "Landroidx/fragment/app/Fragment;", "()V", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class EmptyFragment extends Fragment {
   public Map<Integer, View> _$_findViewCache;

   public EmptyFragment() {
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super();
   }

   public void _$_clearFindViewByIdCache() {
      this._$_findViewCache.clear();
   }

   public View _$_findCachedViewById(int var1) {
      Map var4 = this._$_findViewCache;
      View var3 = (View)var4.get(var1);
      View var2 = var3;
      if (var3 == null) {
         var2 = this.getView();
         if (var2 != null) {
            var2 = var2.findViewById(var1);
            if (var2 != null) {
               var4.put(var1, var2);
               return var2;
            }
         }

         var2 = null;
      }

      return var2;
   }

   // $FF: synthetic method
   public void onDestroyView() {
      super.onDestroyView();
      this._$_clearFindViewByIdCache();
   }

   public void onHiddenChanged(boolean var1) {
      super.onHiddenChanged(var1);
      SensorsDataAutoTrackHelper.trackOnHiddenChanged(this, var1);
   }

   public void onResume() {
      super.onResume();
      SensorsDataAutoTrackHelper.trackFragmentResume(this);
   }

   public void onViewCreated(View var1, Bundle var2) {
      super.onViewCreated(var1, var2);
      SensorsDataAutoTrackHelper.onFragmentViewCreated(this, var1, var2);
   }

   public void setUserVisibleHint(boolean var1) {
      super.setUserVisibleHint(var1);
      SensorsDataAutoTrackHelper.trackFragmentSetUserVisibleHint(this, var1);
   }
}
