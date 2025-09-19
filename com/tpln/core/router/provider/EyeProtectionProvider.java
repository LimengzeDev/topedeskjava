package com.tpln.core.router.provider;

import android.content.Context;
import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u001a\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0010"},
   d2 = {"Lcom/tpln/core/router/provider/EyeProtectionProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "bindService", "", "context", "Landroid/content/Context;", "setCallback", "callback", "Lcom/tpln/core/router/provider/ConnectionCallback;", "show", "isShow", "", "className", "", "showDistanceAlert", "unbindService", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface EyeProtectionProvider extends IProvider {
   void bindService(Context var1);

   void setCallback(ConnectionCallback var1);

   void show(boolean var1, String var2);

   void showDistanceAlert(boolean var1);

   void unbindService(Context var1);
}
