package com.tpln.mvvm.activity;

import android.view.View;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.mvvm.R;
import com.tpln.mvvm.databinding.ActivityControllOldChineseBinding;
import kotlin.Metadata;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"},
   d2 = {"Lcom/tpln/mvvm/activity/IengControllOldChineseActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/mvvm/databinding/ActivityControllOldChineseBinding;", "()V", "getLayoutId", "", "initData", "", "initObserve", "initView", "mvvm_release"},
   k = 1,
   mv = {1, 4, 0}
)
public final class IengControllOldChineseActivity extends StateLessActivity<ActivityControllOldChineseBinding> {
   public int getLayoutId() {
      return R.layout.activity_controll_old_chinese;
   }

   public void initData() {
   }

   public void initObserve() {
   }

   public void initView() {
      ((ActivityControllOldChineseBinding)this.getBinding()).ok.setOnClickListener((View.OnClickListener)(new View.OnClickListener(this) {
         final IengControllOldChineseActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void onClick(View var1) {
            this.this$0.finish();
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         }
      }));
   }
}
