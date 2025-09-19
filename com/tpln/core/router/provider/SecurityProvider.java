package com.tpln.core.router.provider;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000b"},
   d2 = {"Lcom/tpln/core/router/provider/SecurityProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "openThePasswordBox", "", "fragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "openFrom", "", "forwardTo", "listener", "Lcom/tpln/core/router/provider/OnPwdListener;", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface SecurityProvider extends IProvider {
   void openThePasswordBox(FragmentActivity var1, int var2, int var3, OnPwdListener var4);
}
