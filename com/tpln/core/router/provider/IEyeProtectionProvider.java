package com.tpln.core.router.provider;

import android.content.Context;
import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000f"},
   d2 = {"Lcom/tpln/core/router/provider/IEyeProtectionProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "bindService", "", "context", "Landroid/content/Context;", "callback", "Lcom/tpln/core/router/provider/ConnectionCallback;", "show", "isShow", "", "className", "", "showDistanceAlert", "unbindService", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface IEyeProtectionProvider extends IProvider {
   void bindService(Context var1, ConnectionCallback var2);

   void show(boolean var1, String var2);

   void showDistanceAlert(boolean var1);

   void unbindService(Context var1);
}
