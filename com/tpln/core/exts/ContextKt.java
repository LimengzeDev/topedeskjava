package com.tpln.core.exts;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.core.R.anim;
import com.tpln.core.utils.AppInstallUtilsKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(
   d1 = {"\u0000X\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a#\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006*\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\u0010\t\u001a\u001b\u0010\n\u001a\u0004\u0018\u00010\u000b*\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0002\u0010\r\u001a\n\u0010\u000e\u001a\u00020\u0004*\u00020\u0002\u001a\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u000b*\u00020\u00022\b\b\u0001\u0010\u0010\u001a\u00020\u000b¢\u0006\u0002\u0010\r\u001a\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u000b\u001a\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0015*\u00020\u00022\b\b\u0001\u0010\u0016\u001a\u00020\u000b\u001a\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u000b\u001a!\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b*\u00020\u00022\b\b\u0001\u0010\u0016\u001a\u00020\u000b¢\u0006\u0002\u0010\u001a\u001a\u0014\u0010\u001b\u001a\u00020\u001c*\u00020\u00022\b\b\u0001\u0010\u001d\u001a\u00020\u000b\u001a\u0014\u0010\u001e\u001a\u00020\u0001*\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u001a\u0018\u0010 \u001a\u0004\u0018\u00010!*\u0004\u0018\u00010\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u0004\u001a\u0018\u0010#\u001a\u0004\u0018\u00010!*\u0004\u0018\u00010\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u0004\u001a \u0010$\u001a\u00020%*\u0004\u0018\u00010\u00022\b\u0010&\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010'\u001a\u00020\u0001\u001a\u001e\u0010(\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\b\b\u0001\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020+\u001a\u001e\u0010(\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\b\b\u0001\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000b\u001a&\u0010(\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\b\b\u0001\u0010)\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b\u001a \u0010(\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\b\b\u0001\u0010)\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010\u0004\u001a*\u0010(\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\b\b\u0001\u0010)\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\u00042\b\u0010-\u001a\u0004\u0018\u00010\u0004\u001a>\u0010(\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\b\b\u0001\u0010)\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\u00042\b\u0010-\u001a\u0004\u0018\u00010\u00042\b\u0010.\u001a\u0004\u0018\u00010\u00042\b\u0010/\u001a\u0004\u0018\u00010\u0004¨\u00060"},
   d2 = {"checkPermission", "", "Landroid/content/Context;", "permission", "", "checkPermissions", "", "permissions", "", "(Landroid/content/Context;[Ljava/lang/String;)Ljava/util/List;", "getColor", "", "colorId", "(Landroid/content/Context;I)Ljava/lang/Integer;", "getCurrentProcessName", "getDimens", "dimensId", "getDrawale", "Landroid/graphics/drawable/Drawable;", "resId", "getIntArray", "", "arrayId", "getString", "strId", "getStringArray", "(Landroid/content/Context;I)[Ljava/lang/String;", "inflate", "Landroid/view/View;", "layoutResId", "isInstalledApkByName", "packageName", "navigation", "Lcom/alibaba/android/arouter/facade/Postcard;", "path", "navigationWithAnim", "showOrHideKeyboard", "", "view", "isShow", "stringFormat", "str", "value", "", "value1", "value2", "value3", "value4", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class ContextKt {
   public static final boolean checkPermission(Context var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var4 = TextUtils.isEmpty((CharSequence)var1);
      boolean var3 = false;
      boolean var2 = var3;
      if (!var4) {
         Intrinsics.checkNotNull(var1);
         var2 = var3;
         if (ContextCompat.checkSelfPermission(var0, var1) == 0) {
            var2 = true;
         }
      }

      return var2;
   }

   public static final List<String> checkPermissions(Context var0, String[] var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "permissions");
      List var4 = (List)(new ArrayList());
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         String var5 = var1[var2];
         if (!checkPermission(var0, var5)) {
            var4.add(var5);
         }
      }

      return var4;
   }

   public static final Integer getColor(Context var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Application var2 = AppManagerKt.getApplication();
      Integer var4;
      if (var2 != null) {
         Resources var3 = var2.getResources();
         if (var3 != null) {
            var4 = var3.getColor(var1);
            return var4;
         }
      }

      var4 = null;
      return var4;
   }

   public static final String getCurrentProcessName(Context var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var2 = Process.myPid();
      ActivityManager var4 = (ActivityManager)var0.getSystemService("activity");
      String var3 = null;
      String var5 = var3;
      if (var4 != null) {
         List var7 = var4.getRunningAppProcesses();
         var5 = var3;
         if (var7 != null) {
            Iterator var8 = ((Iterable)var7).iterator();

            Object var6;
            label30: {
               while(var8.hasNext()) {
                  var6 = var8.next();
                  boolean var1;
                  if (((ActivityManager.RunningAppProcessInfo)var6).pid == var2) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  if (var1) {
                     break label30;
                  }
               }

               var6 = null;
            }

            ActivityManager.RunningAppProcessInfo var9 = (ActivityManager.RunningAppProcessInfo)var6;
            var5 = var3;
            if (var9 != null) {
               var5 = var9.processName;
            }
         }
      }

      var3 = var5;
      if (var5 == null) {
         var3 = "";
      }

      return var3;
   }

   public static final Integer getDimens(Context var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Application var2 = AppManagerKt.getApplication();
      Integer var4;
      if (var2 != null) {
         Resources var3 = var2.getResources();
         if (var3 != null) {
            var4 = (int)var3.getDimension(var1);
            return var4;
         }
      }

      var4 = null;
      return var4;
   }

   public static final Drawable getDrawale(Context var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Application var2 = AppManagerKt.getApplication();
      Drawable var4;
      if (var2 != null) {
         Resources var3 = var2.getResources();
         if (var3 != null) {
            var4 = var3.getDrawable(var1);
            return var4;
         }
      }

      var4 = null;
      return var4;
   }

   public static final int[] getIntArray(Context var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Application var2 = AppManagerKt.getApplication();
      int[] var4;
      if (var2 != null) {
         Resources var3 = var2.getResources();
         if (var3 != null) {
            var4 = var3.getIntArray(var1);
            return var4;
         }
      }

      var4 = null;
      return var4;
   }

   public static final String getString(Context var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Application var2 = AppManagerKt.getApplication();
      String var4;
      if (var2 != null) {
         Resources var3 = var2.getResources();
         if (var3 != null) {
            var4 = var3.getString(var1);
            return var4;
         }
      }

      var4 = null;
      return var4;
   }

   public static final String[] getStringArray(Context var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Application var2 = AppManagerKt.getApplication();
      String[] var4;
      if (var2 != null) {
         Resources var3 = var2.getResources();
         if (var3 != null) {
            var4 = var3.getStringArray(var1);
            return var4;
         }
      }

      var4 = null;
      return var4;
   }

   public static final View inflate(Context var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      View var2 = LayoutInflater.from(var0).inflate(var1, (ViewGroup)null);
      Intrinsics.checkNotNullExpressionValue(var2, "from(this).inflate(layoutResId, null)");
      return var2;
   }

   public static final boolean isInstalledApkByName(Context var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return AppInstallUtilsKt.isInstallApkByName(var1, var0);
   }

   public static final Postcard navigation(Context var0, String var1) {
      Postcard var2;
      if (var0 != null && !TextUtils.isEmpty((CharSequence)var1)) {
         StringBuilder var3 = new StringBuilder();
         var3.append("router path = ");
         var3.append(var1);
         L.d(var3.toString());
         var2 = ARouter.getInstance().build(var1);
      } else {
         var2 = null;
         Postcard var4 = (Postcard)null;
      }

      return var2;
   }

   public static final Postcard navigationWithAnim(Context var0, String var1) {
      Postcard var2;
      if (var0 != null && !TextUtils.isEmpty((CharSequence)var1)) {
         StringBuilder var3 = new StringBuilder();
         var3.append("router path = ");
         var3.append(var1);
         L.d(var3.toString());
         var2 = ARouter.getInstance().build(var1).withTransition(anim.in_from_right, anim.out_to_left).withBoolean("hasAnim", true);
      } else {
         var2 = null;
         Postcard var4 = (Postcard)null;
      }

      return var2;
   }

   public static final void showOrHideKeyboard(Context var0, View var1, boolean var2) {
      if (var0 != null && var1 != null) {
         InputMethodManager var3 = (InputMethodManager)var0.getSystemService("input_method");
         if (var3 != null) {
            if (var2) {
               var3.showSoftInput(var1, 0);
            } else {
               var3.hideSoftInputFromWindow(var1.getWindowToken(), 2);
            }
         }
      }

   }

   // $FF: synthetic method
   public static void showOrHideKeyboard$default(Context var0, View var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      showOrHideKeyboard(var0, var1, var2);
   }

   public static final String stringFormat(Context var0, int var1, float var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var4 = var0.getString(var1);
      StringCompanionObject var3 = StringCompanionObject.INSTANCE;
      Intrinsics.checkNotNullExpressionValue(var4, "this");
      var4 = String.format(var4, Arrays.copyOf(new Object[]{var2}, 1));
      Intrinsics.checkNotNullExpressionValue(var4, "format(format, *args)");
      return var4;
   }

   public static final String stringFormat(Context var0, int var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var3 = var0.getString(var1);
      StringCompanionObject var4 = StringCompanionObject.INSTANCE;
      Intrinsics.checkNotNullExpressionValue(var3, "this");
      String var5 = String.format(var3, Arrays.copyOf(new Object[]{var2}, 1));
      Intrinsics.checkNotNullExpressionValue(var5, "format(format, *args)");
      return var5;
   }

   public static final String stringFormat(Context var0, int var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var5 = var0.getString(var1);
      StringCompanionObject var4 = StringCompanionObject.INSTANCE;
      Intrinsics.checkNotNullExpressionValue(var5, "this");
      var5 = String.format(var5, Arrays.copyOf(new Object[]{var2, var3}, 2));
      Intrinsics.checkNotNullExpressionValue(var5, "format(format, *args)");
      return var5;
   }

   public static final String stringFormat(Context var0, int var1, String var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var3 = var0.getString(var1);
      StringCompanionObject var4 = StringCompanionObject.INSTANCE;
      Intrinsics.checkNotNullExpressionValue(var3, "this");
      String var5 = String.format(var3, Arrays.copyOf(new Object[]{var2}, 1));
      Intrinsics.checkNotNullExpressionValue(var5, "format(format, *args)");
      return var5;
   }

   public static final String stringFormat(Context var0, int var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var4 = var0.getString(var1);
      StringCompanionObject var5 = StringCompanionObject.INSTANCE;
      Intrinsics.checkNotNullExpressionValue(var4, "this");
      String var6 = String.format(var4, Arrays.copyOf(new Object[]{var2, var3}, 2));
      Intrinsics.checkNotNullExpressionValue(var6, "format(format, *args)");
      return var6;
   }

   public static final String stringFormat(Context var0, int var1, String var2, String var3, String var4, String var5) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var7;
      if (var1 <= -1) {
         var7 = null;
         var2 = (String)null;
      } else {
         String var6 = var0.getString(var1);
         StringCompanionObject var8 = StringCompanionObject.INSTANCE;
         Intrinsics.checkNotNullExpressionValue(var6, "this");
         var7 = String.format(var6, Arrays.copyOf(new Object[]{var2, var3, var4, var5}, 4));
         Intrinsics.checkNotNullExpressionValue(var7, "format(format, *args)");
      }

      return var7;
   }
}
