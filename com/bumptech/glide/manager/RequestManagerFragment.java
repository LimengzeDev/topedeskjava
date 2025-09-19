package com.bumptech.glide.manager;

import android.app.Fragment;
import android.os.Bundle;
import android.view.View;
import com.bumptech.glide.RequestManager;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import java.util.Collections;
import java.util.Set;

@Deprecated
public class RequestManagerFragment extends Fragment {
   @Deprecated
   public RequestManager getRequestManager() {
      return null;
   }

   @Deprecated
   public RequestManagerTreeNode getRequestManagerTreeNode() {
      return new RequestManagerTreeNode(this) {
         final RequestManagerFragment this$0;

         {
            this.this$0 = var1;
         }

         public Set<RequestManager> getDescendants() {
            return Collections.emptySet();
         }
      };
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

   @Deprecated
   public void setRequestManager(RequestManager var1) {
   }

   public void setUserVisibleHint(boolean var1) {
      super.setUserVisibleHint(var1);
      SensorsDataAutoTrackHelper.trackFragmentSetUserVisibleHint(this, var1);
   }
}
