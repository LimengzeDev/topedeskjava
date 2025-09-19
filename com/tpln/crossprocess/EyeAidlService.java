package com.tpln.crossprocess;

import android.app.Application;
import android.content.Context;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.core.router.provider.ConnectionCallback;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.PadType;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
   d2 = {"Lcom/tpln/crossprocess/EyeAidlService;", "", "()V", "TAG", "", "mProvider", "Lcom/tpln/crossprocess/EyeProtectionProvider;", "kotlin.jvm.PlatformType", "bindEyeService", "", "show", "isShow", "", "crossprocess_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class EyeAidlService {
   public static final EyeAidlService INSTANCE = new EyeAidlService();
   public static final String TAG = "EyeProtectionService";
   private static final EyeProtectionProvider mProvider = (EyeProtectionProvider)ARouter.getInstance().navigation(EyeProtectionProvider.class);

   private EyeAidlService() {
   }

   @JvmStatic
   public static final void bindEyeService() {
      if (AppManagerKt.getDeviceType() == PadType.I3 || AppManagerKt.getDeviceType() == PadType.I4 || AppManagerKt.getDeviceType() == PadType.I5) {
         EyeProtectionProvider var1 = mProvider;
         Application var0 = AppManagerKt.getApplication();
         Context var2;
         if (var0 != null) {
            var2 = var0.getApplicationContext();
         } else {
            var2 = null;
         }

         var1.bindService(var2, (ConnectionCallback)(new ConnectionCallback() {
            public void onConnection() {
               L.d("视力保护服务绑定成功！！！");
               EyeAidlService.mProvider.setToken(TPSKV.INSTANCE.getToken());
               EyeAidlService.mProvider.setFrom(1);
            }

            public void onDisConnection() {
               L.e("EyeProtectionService------>onConnection: 护眼服务绑定失败");
            }
         }));
      }
   }

   @JvmStatic
   public static final void show(int var0) {
      EyeProtectionProvider var3 = mProvider;
      boolean var2 = false;
      boolean var1 = var2;
      if (var0 == 1) {
         var1 = var2;
         if (!AppManagerKt.isSchoolStudent()) {
            var1 = true;
         }
      }

      var3.show(var1);
   }
}
