package io.sentry.android.core.internal.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.PackageInfoFlags;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.BuildInfoProvider;
import io.sentry.util.Objects;
import java.io.File;
import java.nio.charset.Charset;

public final class RootChecker {
   private static final Charset UTF_8 = Charset.forName("UTF-8");
   private final BuildInfoProvider buildInfoProvider;
   private final Context context;
   private final ILogger logger;
   private final String[] rootFiles;
   private final String[] rootPackages;
   private final Runtime runtime;

   public RootChecker(Context var1, BuildInfoProvider var2, ILogger var3) {
      Runtime var4 = Runtime.getRuntime();
      this(var1, var2, var3, new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su", "/su/bin", "/system/xbin/daemonsu"}, new String[]{"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "com.koushikdutta.superuser", "com.thirdparty.superuser", "eu.chainfire.supersu", "com.noshufou.android.su"}, var4);
   }

   RootChecker(Context var1, BuildInfoProvider var2, ILogger var3, String[] var4, String[] var5, Runtime var6) {
      this.context = (Context)Objects.requireNonNull(var1, "The application context is required.");
      this.buildInfoProvider = (BuildInfoProvider)Objects.requireNonNull(var2, "The BuildInfoProvider is required.");
      this.logger = (ILogger)Objects.requireNonNull(var3, "The Logger is required.");
      this.rootFiles = (String[])Objects.requireNonNull(var4, "The root Files are required.");
      this.rootPackages = (String[])Objects.requireNonNull(var5, "The root packages are required.");
      this.runtime = (Runtime)Objects.requireNonNull(var6, "The Runtime is required.");
   }

   private boolean checkRootFiles() {
      String[] var5 = this.rootFiles;
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         String var4 = var5[var1];

         boolean var3;
         try {
            File var6 = new File(var4);
            var3 = var6.exists();
         } catch (RuntimeException var7) {
            this.logger.log(SentryLevel.ERROR, var7, "Error when trying to check if root file %s exists.", var4);
            continue;
         }

         if (var3) {
            return true;
         }
      }

      return false;
   }

   private boolean checkRootPackages(ILogger var1) {
      BuildInfoProvider var4 = new BuildInfoProvider(var1);
      PackageManager var5 = this.context.getPackageManager();
      if (var5 != null) {
         String[] var8 = this.rootPackages;
         int var3 = var8.length;
         int var2 = 0;

         while(var2 < var3) {
            String var6 = var8[var2];

            try {
               if (var4.getSdkInfoVersion() >= 33) {
                  var5.getPackageInfo(var6, PackageInfoFlags.of(0L));
               } else {
                  var5.getPackageInfo(var6, 0);
               }

               return true;
            } catch (PackageManager.NameNotFoundException var7) {
               ++var2;
            }
         }
      }

      return false;
   }

   private boolean checkSUExist() {
      // $FF: Couldn't be decompiled
   }

   private boolean checkTestKeys() {
      String var2 = this.buildInfoProvider.getBuildTags();
      boolean var1;
      if (var2 != null && var2.contains("test-keys")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isDeviceRooted() {
      boolean var1;
      if (!this.checkTestKeys() && !this.checkRootFiles() && !this.checkSUExist() && !this.checkRootPackages(this.logger)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
