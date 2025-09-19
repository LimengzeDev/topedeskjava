package com.tpln.core.router.provider;

import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"},
   d2 = {"Lcom/tpln/core/router/provider/GameProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "openGrowthParadise", "", "env", "", "padType", "startGameParmas", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface GameProvider extends IProvider {
   void openGrowthParadise(String var1, String var2);

   void startGameParmas();
}
