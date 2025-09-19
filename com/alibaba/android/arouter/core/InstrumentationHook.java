package com.alibaba.android.arouter.core;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Intent;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.launcher.ARouter;
import com.alibaba.android.arouter.utils.TextUtils;
import java.lang.reflect.Field;

@Deprecated
public class InstrumentationHook extends Instrumentation {
   public Activity newActivity(ClassLoader var1, String var2, Intent var3) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      Class var12 = var1.loadClass(var2);
      Object var11 = var12.newInstance();
      if (ARouter.canAutoInject()) {
         String[] var6 = var3.getStringArrayExtra("wmHzgD4lOj5o4241");
         if (var6 != null && var6.length > 0) {
            int var5 = var6.length;

            for(int var4 = 0; var4 < var5; ++var4) {
               String var8 = var6[var4];
               Object var7 = var3.getExtras().get(TextUtils.getLeft(var8));
               if (var7 != null) {
                  try {
                     Field var14 = var12.getDeclaredField(TextUtils.getLeft(var8));
                     var14.setAccessible(true);
                     var14.set(var11, var7);
                  } catch (Exception var10) {
                     ILogger var9 = ARouter.logger;
                     StringBuilder var13 = new StringBuilder();
                     var13.append("Inject values for activity error! [");
                     var13.append(var10.getMessage());
                     var13.append("]");
                     var9.error("ARouter::", var13.toString());
                  }
               }
            }
         }
      }

      return (Activity)var11;
   }
}
