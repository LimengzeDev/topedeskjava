package com.alibaba.android.arouter.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build.VERSION;
import android.util.Log;
import com.alibaba.android.arouter.launcher.ARouter;
import com.alibaba.android.arouter.thread.DefaultPoolExecutor;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ClassUtils {
   private static final String EXTRACTED_NAME_EXT = ".classes";
   private static final String EXTRACTED_SUFFIX = ".zip";
   private static final String KEY_DEX_NUMBER = "dex.number";
   private static final String PREFS_FILE = "multidex.version";
   private static final String SECONDARY_FOLDER_NAME;
   private static final int VM_WITH_MULTIDEX_VERSION_MAJOR = 2;
   private static final int VM_WITH_MULTIDEX_VERSION_MINOR = 1;

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append("code_cache");
      var0.append(File.separator);
      var0.append("secondary-dexes");
      SECONDARY_FOLDER_NAME = var0.toString();
   }

   public static Set<String> getFileNameByPackageName(Context var0, String var1) throws PackageManager.NameNotFoundException, IOException, InterruptedException {
      HashSet var2 = new HashSet();
      List var3 = getSourcePaths(var0);
      CountDownLatch var5 = new CountDownLatch(var3.size());
      Iterator var7 = var3.iterator();

      while(var7.hasNext()) {
         String var4 = (String)var7.next();
         DefaultPoolExecutor.getInstance().execute(new Runnable(var4, var1, var2, var5) {
            final Set val$classNames;
            final String val$packageName;
            final CountDownLatch val$parserCtl;
            final String val$path;

            {
               this.val$path = var1;
               this.val$packageName = var2;
               this.val$classNames = var3;
               this.val$parserCtl = var4;
            }

            public void run() {
               DexFile var1 = null;
               DexFile var2 = var1;

               label2188: {
                  label2187: {
                     label2192: {
                        Throwable var10000;
                        label2193: {
                           boolean var10001;
                           label2194: {
                              label2195: {
                                 try {
                                    if (!this.val$path.endsWith(".zip")) {
                                       break label2195;
                                    }
                                 } catch (Throwable var277) {
                                    var10000 = var277;
                                    var10001 = false;
                                    break label2193;
                                 }

                                 var2 = var1;

                                 String var4;
                                 try {
                                    var4 = this.val$path;
                                 } catch (Throwable var276) {
                                    var10000 = var276;
                                    var10001 = false;
                                    break label2193;
                                 }

                                 var2 = var1;

                                 StringBuilder var3;
                                 try {
                                    var3 = new StringBuilder;
                                 } catch (Throwable var275) {
                                    var10000 = var275;
                                    var10001 = false;
                                    break label2193;
                                 }

                                 var2 = var1;

                                 try {
                                    var3.<init>();
                                 } catch (Throwable var274) {
                                    var10000 = var274;
                                    var10001 = false;
                                    break label2193;
                                 }

                                 var2 = var1;

                                 try {
                                    var3.append(this.val$path);
                                 } catch (Throwable var273) {
                                    var10000 = var273;
                                    var10001 = false;
                                    break label2193;
                                 }

                                 var2 = var1;

                                 try {
                                    var3.append(".tmp");
                                 } catch (Throwable var272) {
                                    var10000 = var272;
                                    var10001 = false;
                                    break label2193;
                                 }

                                 var2 = var1;

                                 try {
                                    var1 = DexFile.loadDex(var4, var3.toString(), 0);
                                    break label2194;
                                 } catch (Throwable var271) {
                                    var10000 = var271;
                                    var10001 = false;
                                    break label2193;
                                 }
                              }

                              var2 = var1;

                              try {
                                 var1 = new DexFile(this.val$path);
                              } catch (Throwable var270) {
                                 var10000 = var270;
                                 var10001 = false;
                                 break label2193;
                              }
                           }

                           var2 = var1;

                           Enumeration var280;
                           try {
                              var280 = var1.entries();
                           } catch (Throwable var269) {
                              var10000 = var269;
                              var10001 = false;
                              break label2193;
                           }

                           while(true) {
                              var2 = var1;

                              try {
                                 if (!var280.hasMoreElements()) {
                                    break label2192;
                                 }
                              } catch (Throwable var268) {
                                 var10000 = var268;
                                 var10001 = false;
                                 break;
                              }

                              var2 = var1;

                              String var279;
                              try {
                                 var279 = (String)var280.nextElement();
                              } catch (Throwable var267) {
                                 var10000 = var267;
                                 var10001 = false;
                                 break;
                              }

                              var2 = var1;

                              try {
                                 if (!var279.startsWith(this.val$packageName)) {
                                    continue;
                                 }
                              } catch (Throwable var266) {
                                 var10000 = var266;
                                 var10001 = false;
                                 break;
                              }

                              var2 = var1;

                              try {
                                 this.val$classNames.add(var279);
                              } catch (Throwable var265) {
                                 var10000 = var265;
                                 var10001 = false;
                                 break;
                              }
                           }
                        }

                        Throwable var278 = var10000;
                        boolean var53 = false;

                        try {
                           var53 = true;
                           Log.e("ARouter", "Scan map file in dex files made error.", var278);
                           var53 = false;
                        } finally {
                           if (var53) {
                              if (var2 != null) {
                                 label2124:
                                 try {
                                    var2.close();
                                 } finally {
                                    break label2124;
                                 }
                              }

                              this.val$parserCtl.countDown();
                           }
                        }

                        if (var2 == null) {
                           break label2188;
                        }

                        var1 = var2;
                        break label2187;
                     }

                     if (var1 == null) {
                        break label2188;
                     }
                  }

                  label2132:
                  try {
                     var1.close();
                  } finally {
                     break label2132;
                  }
               }

               this.val$parserCtl.countDown();
            }
         });
      }

      var5.await();
      StringBuilder var6 = new StringBuilder();
      var6.append("Filter ");
      var6.append(var2.size());
      var6.append(" classes by packageName <");
      var6.append(var1);
      var6.append(">");
      Log.d("ARouter::", var6.toString());
      return var2;
   }

   private static SharedPreferences getMultiDexPreferences(Context var0) {
      byte var1;
      if (VERSION.SDK_INT < 11) {
         var1 = 0;
      } else {
         var1 = 4;
      }

      return var0.getSharedPreferences("multidex.version", var1);
   }

   public static List<String> getSourcePaths(Context var0) throws PackageManager.NameNotFoundException, IOException {
      ApplicationInfo var3 = var0.getPackageManager().getApplicationInfo(var0.getPackageName(), 0);
      File var5 = new File(var3.sourceDir);
      ArrayList var4 = new ArrayList();
      var4.add(var3.sourceDir);
      StringBuilder var6 = new StringBuilder();
      var6.append(var5.getName());
      var6.append(".classes");
      String var9 = var6.toString();
      if (!isVMMultidexCapable()) {
         int var2 = getMultiDexPreferences(var0).getInt("dex.number", 1);
         File var7 = new File(var3.dataDir, SECONDARY_FOLDER_NAME);

         for(int var1 = 2; var1 <= var2; ++var1) {
            var6 = new StringBuilder();
            var6.append(var9);
            var6.append(var1);
            var6.append(".zip");
            File var10 = new File(var7, var6.toString());
            if (!var10.isFile()) {
               StringBuilder var8 = new StringBuilder();
               var8.append("Missing extracted secondary dex file '");
               var8.append(var10.getPath());
               var8.append("'");
               throw new IOException(var8.toString());
            }

            var4.add(var10.getAbsolutePath());
         }
      }

      if (ARouter.debuggable()) {
         var4.addAll(tryLoadInstantRunDexFile(var3));
      }

      return var4;
   }

   private static boolean isVMMultidexCapable() {
      boolean var3 = false;
      String var5 = null;

      boolean var2;
      String var6;
      label91: {
         label90: {
            label95: {
               boolean var10001;
               String var7;
               label96: {
                  try {
                     if (!isYunOS()) {
                        break label96;
                     }
                  } catch (Exception var15) {
                     var10001 = false;
                     break label95;
                  }

                  var7 = "'YunOS'";
                  var5 = var7;
                  var2 = var3;
                  var6 = var7;

                  try {
                     if (Integer.valueOf(System.getProperty("ro.build.version.sdk")) < 21) {
                        break label91;
                     }
                  } catch (Exception var9) {
                     var10001 = false;
                     break label95;
                  }

                  var6 = var7;
                  break label90;
               }

               var7 = "'Android'";
               var5 = var7;

               String var8;
               try {
                  var8 = System.getProperty("java.vm.version");
               } catch (Exception var14) {
                  var10001 = false;
                  break label95;
               }

               var2 = var3;
               var6 = var7;
               if (var8 == null) {
                  break label91;
               }

               var5 = var7;

               Matcher var17;
               try {
                  var17 = Pattern.compile("(\\d+)\\.(\\d+)(\\.\\d+)?").matcher(var8);
               } catch (Exception var13) {
                  var10001 = false;
                  break label95;
               }

               var5 = var7;

               boolean var4;
               try {
                  var4 = var17.matches();
               } catch (Exception var12) {
                  var10001 = false;
                  break label95;
               }

               var2 = var3;
               var6 = var7;
               if (!var4) {
                  break label91;
               }

               var5 = var7;

               int var0;
               try {
                  var0 = Integer.parseInt(var17.group(1));
               } catch (Exception | NumberFormatException var11) {
                  var10001 = false;
                  break label95;
               }

               var5 = var7;

               int var1;
               try {
                  var1 = Integer.parseInt(var17.group(2));
               } catch (Exception | NumberFormatException var10) {
                  var10001 = false;
                  break label95;
               }

               var6 = var7;
               if (var0 <= 2) {
                  var2 = var3;
                  var6 = var7;
                  if (var0 != 2) {
                     break label91;
                  }

                  var2 = var3;
                  var6 = var7;
                  if (var1 < 1) {
                     break label91;
                  }

                  var6 = var7;
               }
               break label90;
            }

            var6 = var5;
            var2 = var3;
            break label91;
         }

         var2 = true;
      }

      StringBuilder var16 = new StringBuilder();
      var16.append("VM with name ");
      var16.append(var6);
      if (var2) {
         var5 = " has multidex support";
      } else {
         var5 = " does not have multidex support";
      }

      var16.append(var5);
      Log.i("ARouter::", var16.toString());
      return var2;
   }

   private static boolean isYunOS() {
      boolean var2 = false;

      boolean var1;
      label51: {
         label42: {
            boolean var10001;
            String var3;
            String var4;
            try {
               var4 = System.getProperty("ro.yunos.version");
               var3 = System.getProperty("java.vm.name");
            } catch (Exception var7) {
               var10001 = false;
               break label42;
            }

            if (var3 != null) {
               try {
                  if (var3.toLowerCase().contains("lemur")) {
                     break label51;
                  }
               } catch (Exception var6) {
                  var10001 = false;
                  break label42;
               }
            }

            var1 = var2;
            if (var4 == null) {
               return var1;
            }

            int var0;
            try {
               var0 = var4.trim().length();
            } catch (Exception var5) {
               var10001 = false;
               break label42;
            }

            var1 = var2;
            if (var0 <= 0) {
               return var1;
            }
            break label51;
         }

         var1 = var2;
         return var1;
      }

      var1 = true;
      return var1;
   }

   private static List<String> tryLoadInstantRunDexFile(ApplicationInfo var0) {
      ArrayList var3 = new ArrayList();
      if (VERSION.SDK_INT >= 21 && var0.splitSourceDirs != null) {
         var3.addAll(Arrays.asList(var0.splitSourceDirs));
         Log.d("ARouter::", "Found InstantRun support");
      } else {
         Exception var10000;
         label62: {
            Class var4;
            boolean var10001;
            try {
               var4 = Class.forName("com.android.tools.fd.runtime.Paths");
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label62;
            }

            int var1 = 0;

            int var2;
            File[] var10;
            try {
               String var12 = (String)var4.getMethod("getDexFileDirectory", String.class).invoke((Object)null, var0.packageName);
               File var9 = new File(var12);
               if (!var9.exists() || !var9.isDirectory()) {
                  return var3;
               }

               var10 = var9.listFiles();
               var2 = var10.length;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label62;
            }

            while(true) {
               if (var1 >= var2) {
                  try {
                     Log.d("ARouter::", "Found InstantRun support");
                     return var3;
                  } catch (Exception var5) {
                     var10000 = var5;
                     var10001 = false;
                     break;
                  }
               }

               File var13 = var10[var1];
               if (var13 != null) {
                  try {
                     if (var13.exists() && var13.isFile() && var13.getName().endsWith(".dex")) {
                        var3.add(var13.getAbsolutePath());
                     }
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                     break;
                  }
               }

               ++var1;
            }
         }

         Exception var11 = var10000;
         StringBuilder var14 = new StringBuilder();
         var14.append("InstantRun support error, ");
         var14.append(var11.getMessage());
         Log.e("ARouter::", var14.toString());
      }

      return var3;
   }
}
