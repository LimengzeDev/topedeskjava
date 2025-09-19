package com.tpln.core.utils;

import android.app.Application;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a:\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u001a\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a*\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u001a\b\u0010\u000e\u001a\u00020\u0003H\u0002\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"contentObserver", "Landroid/database/ContentObserver;", "installAndObserve", "", "packageName", "", "apkPath", "autoLaunch", "", "onSuccess", "Lkotlin/Function0;", "onError", "registerContentObserver", "unInstallAndObserve", "unregisterContentObserver", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class SilentInstallerKt {
   private static ContentObserver contentObserver;

   public static final void installAndObserve(String var0, String var1, boolean var2, Function0<Unit> var3, Function0<Unit> var4) {
      Intrinsics.checkNotNullParameter(var0, "packageName");
      Intrinsics.checkNotNullParameter(var1, "apkPath");
      Intrinsics.checkNotNullParameter(var3, "onSuccess");
      Intrinsics.checkNotNullParameter(var4, "onError");

      try {
         unregisterContentObserver();
         Handler var5 = new Handler(Looper.getMainLooper());
         ContentObserver var6 = new ContentObserver(var0, var3, var4, var5) {
            final Function0<Unit> $onError;
            final Function0<Unit> $onSuccess;
            final String $packageName;

            {
               this.$packageName = var1;
               this.$onSuccess = var2;
               this.$onError = var3;
            }

            public void onChange(boolean var1, Uri var2) {
               super.onChange(var1, var2);
               CharSequence var4 = (CharSequence)MdmUtils.Companion.getINSTANCE().getSilentInstallReturnCode(this.$packageName);
               boolean var3;
               if (var4 != null && var4.length() != 0) {
                  var3 = false;
               } else {
                  var3 = true;
               }

               if (!var3 && StringsKt.contains$default(var4, (CharSequence)"&", false, 2, (Object)null)) {
                  String var5 = (String)StringsKt.split$default(var4, new String[]{"&"}, false, 0, 6, (Object)null).get(0);
                  if (Integer.parseInt(var5) == 1) {
                     this.$onSuccess.invoke();
                  } else if (Integer.parseInt(var5) == -1) {
                     this.$onError.invoke();
                  }
               }

            }
         };
         contentObserver = (ContentObserver)var6;
         registerContentObserver(var0);
         MdmUtils.Companion.getINSTANCE().silentInstallForResult(var1, var0, var2);
      } catch (Exception var7) {
         var7.printStackTrace();
         var4.invoke();
      }

   }

   private static final void registerContentObserver(String var0) {
      Uri var3 = MdmUtils.Companion.getINSTANCE().getSilentInstallUri(var0);
      ContentObserver var1 = contentObserver;
      if (var1 != null && var3 != null) {
         Application var2 = AppManagerKt.getApplication();
         if (var2 != null) {
            ContentResolver var4 = var2.getContentResolver();
            if (var4 != null) {
               var4.registerContentObserver(var3, false, var1);
            }
         }
      }

   }

   public static final void unInstallAndObserve(String var0, Function0<Unit> var1, Function0<Unit> var2) {
      Intrinsics.checkNotNullParameter(var0, "packageName");
      Intrinsics.checkNotNullParameter(var1, "onSuccess");
      Intrinsics.checkNotNullParameter(var2, "onError");

      try {
         unregisterContentObserver();
         Handler var4 = new Handler(Looper.getMainLooper());
         ContentObserver var3 = new ContentObserver(var0, var1, var2, var4) {
            final Function0<Unit> $onError;
            final Function0<Unit> $onSuccess;
            final String $packageName;

            {
               this.$packageName = var1;
               this.$onSuccess = var2;
               this.$onError = var3;
            }

            public void onChange(boolean var1, Uri var2) {
               super.onChange(var1, var2);
               CharSequence var4 = (CharSequence)MdmUtils.Companion.getINSTANCE().getSilentInstallReturnCode(this.$packageName);
               boolean var3;
               if (var4 != null && var4.length() != 0) {
                  var3 = false;
               } else {
                  var3 = true;
               }

               if (!var3 && StringsKt.contains$default(var4, (CharSequence)"&", false, 2, (Object)null)) {
                  String var5 = (String)StringsKt.split$default(var4, new String[]{"&"}, false, 0, 6, (Object)null).get(1);
                  if (Integer.parseInt(var5) == 1) {
                     this.$onSuccess.invoke();
                  } else if (Integer.parseInt(var5) == -1) {
                     this.$onError.invoke();
                  }
               }

            }
         };
         contentObserver = (ContentObserver)var3;
         registerContentObserver(var0);
         MdmUtils.Companion.getINSTANCE().silentUninstall(var0);
      } catch (Exception var5) {
         var5.printStackTrace();
         var2.invoke();
      }

   }

   private static final void unregisterContentObserver() {
      ContentObserver var0 = contentObserver;
      if (var0 != null) {
         Application var1 = AppManagerKt.getApplication();
         if (var1 != null) {
            ContentResolver var2 = var1.getContentResolver();
            if (var2 != null) {
               var2.unregisterContentObserver(var0);
            }
         }

         contentObserver = null;
      }

   }
}
