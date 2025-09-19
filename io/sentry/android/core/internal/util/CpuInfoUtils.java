package io.sentry.android.core.internal.util;

import io.sentry.util.FileUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class CpuInfoUtils {
   static final String CPUINFO_MAX_FREQ_PATH = "cpufreq/cpuinfo_max_freq";
   private static final String SYSTEM_CPU_PATH = "/sys/devices/system/cpu";
   private static final CpuInfoUtils instance = new CpuInfoUtils();
   private final List<Integer> cpuMaxFrequenciesMhz = new ArrayList();

   private CpuInfoUtils() {
   }

   public static CpuInfoUtils getInstance() {
      return instance;
   }

   final void clear() {
      this.cpuMaxFrequenciesMhz.clear();
   }

   String getSystemCpuPath() {
      return "/sys/devices/system/cpu";
   }

   public List<Integer> readMaxFrequencies() {
      if (!this.cpuMaxFrequenciesMhz.isEmpty()) {
         return this.cpuMaxFrequenciesMhz;
      } else {
         File[] var5 = (new File(this.getSystemCpuPath())).listFiles();
         if (var5 == null) {
            return new ArrayList();
         } else {
            int var2 = var5.length;

            for(int var1 = 0; var1 < var2; ++var1) {
               File var6 = var5[var1];
               if (var6.getName().matches("cpu[0-9]+")) {
                  var6 = new File(var6, "cpufreq/cpuinfo_max_freq");
                  if (var6.exists() && var6.canRead()) {
                     boolean var10001;
                     String var9;
                     try {
                        var9 = FileUtils.readText(var6);
                     } catch (IOException | NumberFormatException var8) {
                        var10001 = false;
                        continue;
                     }

                     if (var9 == null) {
                        continue;
                     }

                     long var3;
                     try {
                        var3 = Long.parseLong(var9.trim());
                     } catch (IOException | NumberFormatException var7) {
                        var10001 = false;
                        continue;
                     }

                     this.cpuMaxFrequenciesMhz.add((int)(var3 / 1000L));
                  }
               }
            }

            return this.cpuMaxFrequenciesMhz;
         }
      }
   }
}
