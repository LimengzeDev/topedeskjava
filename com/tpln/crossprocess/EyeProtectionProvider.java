package com.tpln.crossprocess;

import android.content.Context;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.tpln.core.router.provider.ConnectionCallback;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0010H&J\b\u0010\u0013\u001a\u00020\u0003H&¨\u0006\u0014"},
   d2 = {"Lcom/tpln/crossprocess/EyeProtectionProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "bindService", "", "context", "Landroid/content/Context;", "callback", "Lcom/tpln/core/router/provider/ConnectionCallback;", "setFrom", "from", "", "setToken", "token", "", "show", "isShow", "", "showDistanceAlert", "showEyeProtectionTime", "unbindService", "crossprocess_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface EyeProtectionProvider extends IProvider {
   void bindService(Context var1, ConnectionCallback var2);

   void setFrom(int var1);

   void setToken(String var1);

   void show(boolean var1);

   void showDistanceAlert(boolean var1);

   void showEyeProtectionTime(boolean var1);

   void unbindService();
}
