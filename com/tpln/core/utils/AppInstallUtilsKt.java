package com.tpln.core.utils;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.tpln.core.broadcast.TPPackageReceiver;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u001a\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0007\u001a\u001a\u0010\u000b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\r\u001a\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0002\u001a\u001c\u0010\u000f\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0000\u001a\u001c\u0010\u0010\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0003H\u0007\u001a\u0006\u0010\u0012\u001a\u00020\b\u001a\u001c\u0010\u0013\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0000\u001a\u0006\u0010\u0014\u001a\u00020\u0015\u001a\u0010\u0010\u0016\u001a\u00020\u00152\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u001a\u0006\u0010\u0017\u001a\u00020\u0015\"*\u0010\u0000\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"},
   d2 = {"installMap", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "tpPackageReceiver", "Lcom/tpln/core/broadcast/TPPackageReceiver;", "getAppVersionByPackageName", "", "packageName", "havePackageNameAPK", "isInstallApkByName", "context", "Landroid/content/Context;", "isInstallApkByNameInCache", "isInstalledApkByName", "openPackageNameAPK", "isJump", "readSDCardPercent", "refreshInstalledApkName", "registerTPPackageReceiver", "", "removeInstallMap", "unRegisterTPPackageReceiver", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class AppInstallUtilsKt {
   private static final HashMap<String, Boolean> installMap = new HashMap();
   private static TPPackageReceiver tpPackageReceiver;

   public static final int getAppVersionByPackageName(String var0) {
      byte var2 = 0;
      if (var0 == null) {
         return 0;
      } else {
         int var1;
         label47: {
            boolean var10001;
            Application var3;
            try {
               var3 = AppManagerKt.getApplication();
            } catch (Exception var7) {
               var10001 = false;
               break label47;
            }

            var1 = var2;
            if (var3 == null) {
               return var1;
            }

            PackageManager var9;
            try {
               var9 = var3.getPackageManager();
            } catch (Exception var6) {
               var10001 = false;
               break label47;
            }

            var1 = var2;
            if (var9 == null) {
               return var1;
            }

            PackageInfo var8;
            try {
               var8 = var9.getPackageInfo(var0, 0);
            } catch (Exception var5) {
               var10001 = false;
               break label47;
            }

            var1 = var2;
            if (var8 == null) {
               return var1;
            }

            try {
               var1 = var8.versionCode;
               return var1;
            } catch (Exception var4) {
               var10001 = false;
            }
         }

         var1 = var2;
         return var1;
      }
   }

   @Deprecated(
      message = "替换方法 -> isInstallApkByName()"
   )
   public static final boolean havePackageNameAPK(String var0) {
      boolean var1 = false;
      if (var0 == null) {
         return false;
      } else {
         PackageInfo var6;
         label45: {
            boolean var10001;
            Application var2;
            try {
               var2 = AppManagerKt.getApplication();
            } catch (Exception var5) {
               var10001 = false;
               return var1;
            }

            if (var2 != null) {
               PackageManager var7;
               try {
                  var7 = var2.getPackageManager();
               } catch (Exception var4) {
                  var10001 = false;
                  return var1;
               }

               if (var7 != null) {
                  try {
                     var6 = var7.getPackageInfo(var0, 0);
                     break label45;
                  } catch (Exception var3) {
                     var10001 = false;
                     return var1;
                  }
               }
            }

            var6 = null;
         }

         if (var6 != null) {
            var1 = true;
         }

         return var1;
      }
   }

   public static final boolean isInstallApkByName(String var0, Context var1) {
      boolean var2;
      if (installMap.isEmpty()) {
         var2 = isInstalledApkByName(var0, var1);
      } else {
         var2 = isInstallApkByNameInCache(var0);
      }

      return var2;
   }

   private static final boolean isInstallApkByNameInCache(String var0) {
      Boolean var2 = (Boolean)((Map)installMap).get(var0);
      boolean var1;
      if (var2 != null) {
         var1 = var2;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isInstalledApkByName(String var0, Context var1) {
      Class var5 = AppInstallUtilsKt.class;
      synchronized(var5){}

      Throwable var10000;
      label240: {
         boolean var10001;
         try {
            if (tpPackageReceiver == null) {
               registerTPPackageReceiver();
            }
         } catch (Throwable var17) {
            var10000 = var17;
            var10001 = false;
            break label240;
         }

         boolean var3 = false;
         if (var0 == null) {
            return false;
         }

         boolean var2;
         label223: {
            label222: {
               try {
                  if (((CharSequence)var0).length() == 0) {
                     break label222;
                  }
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label240;
               }

               var2 = false;
               break label223;
            }

            var2 = true;
         }

         if (var2 || var1 == null) {
            return false;
         }

         label208: {
            boolean var4;
            try {
               if (isInstallApkByNameInCache(var0)) {
                  break label208;
               }

               var4 = refreshInstalledApkName(var0, var1);
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label240;
            }

            if (!var4) {
               return var3;
            }
         }

         var3 = true;
         return var3;
      }

      Throwable var18 = var10000;
      throw var18;
   }

   public static final boolean openPackageNameAPK(String var0) {
      return openPackageNameAPK$default(var0, false, 2, (Object)null);
   }

   public static final boolean openPackageNameAPK(String var0, boolean var1) {
      boolean var3 = false;
      if (var0 == null) {
         return false;
      } else {
         boolean var2;
         label114: {
            Application var4;
            boolean var10001;
            try {
               var4 = AppManagerKt.getApplication();
            } catch (Exception var16) {
               var10001 = false;
               break label114;
            }

            String var5;
            PackageInfo var17;
            label93: {
               var5 = null;
               if (var4 != null) {
                  PackageManager var23;
                  try {
                     var23 = var4.getPackageManager();
                  } catch (Exception var15) {
                     var10001 = false;
                     break label114;
                  }

                  if (var23 != null) {
                     try {
                        var17 = var23.getPackageInfo(var0, 0);
                        break label93;
                     } catch (Exception var14) {
                        var10001 = false;
                        break label114;
                     }
                  }
               }

               var17 = null;
            }

            if (var17 == null) {
               var2 = var3;
               return var2;
            }

            Application var18;
            Intent var24;
            try {
               var24 = new Intent("android.intent.action.MAIN", (Uri)null);
               var24.addCategory("android.intent.category.LAUNCHER");
               var24.setPackage(var17.packageName);
               var18 = AppManagerKt.getApplication();
            } catch (Exception var13) {
               var10001 = false;
               break label114;
            }

            List var25;
            label79: {
               if (var18 != null) {
                  PackageManager var19;
                  try {
                     var19 = var18.getPackageManager();
                  } catch (Exception var12) {
                     var10001 = false;
                     break label114;
                  }

                  if (var19 != null) {
                     try {
                        var25 = var19.queryIntentActivities(var24, 0);
                        break label79;
                     } catch (Exception var11) {
                        var10001 = false;
                        break label114;
                     }
                  }
               }

               var25 = null;
            }

            ResolveInfo var20 = var5;
            if (var25 != null) {
               Iterator var26;
               try {
                  var26 = var25.iterator();
               } catch (Exception var10) {
                  var10001 = false;
                  break label114;
               }

               var20 = var5;
               if (var26 != null) {
                  try {
                     var20 = (ResolveInfo)var26.next();
                  } catch (Exception var9) {
                     var10001 = false;
                     break label114;
                  }
               }
            }

            var2 = var3;
            if (var20 == null) {
               return var2;
            }

            if (var1) {
               Intent var22;
               try {
                  String var27 = var20.activityInfo.packageName;
                  var5 = var20.activityInfo.name;
                  StringBuilder var21 = new StringBuilder();
                  var21.append("packageName:");
                  var21.append(var27);
                  var21.append("\nclassName:");
                  var21.append(var5);
                  L.e(var21.toString());
                  var22 = new Intent("android.intent.action.MAIN");
                  var22.addCategory("android.intent.category.LAUNCHER");
                  ComponentName var6 = new ComponentName(var27, var5);
                  var22.setComponent(var6);
                  var22.addFlags(268435456);
                  var4 = AppManagerKt.getApplication();
               } catch (Exception var8) {
                  var10001 = false;
                  break label114;
               }

               if (var4 != null) {
                  try {
                     var4.startActivity(var22);
                  } catch (Exception var7) {
                     var10001 = false;
                     break label114;
                  }
               }
            }

            var2 = true;
            return var2;
         }

         var2 = var3;
         return var2;
      }
   }

   // $FF: synthetic method
   public static boolean openPackageNameAPK$default(String var0, boolean var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = true;
      }

      return openPackageNameAPK(var0, var1);
   }

   public static final int readSDCardPercent() {
      // $FF: Couldn't be decompiled
   }

   public static final boolean refreshInstalledApkName(String var0, Context var1) {
      Boolean var5 = null;
      boolean var4 = false;
      Boolean var6 = false;
      if (var0 != null) {
         label63: {
            if (var1 != null) {
               List var9 = var1.getPackageManager().getInstalledPackages(0);
               Intrinsics.checkNotNullExpressionValue(var9, "manager.getInstalledPackages(0)");
               if (var9.size() != 0) {
                  int var3 = var9.size();

                  for(int var2 = 0; var2 < var3; ++var2) {
                     if (!Intrinsics.areEqual(var0, ((PackageInfo)var9.get(var2)).packageName)) {
                        String var11 = ((PackageInfo)var9.get(var2)).packageName;
                        Intrinsics.checkNotNullExpressionValue(var11, "list[i].packageName");
                        if (!StringsKt.startsWith$default(var11, "com.tpln.", false, 2, (Object)null)) {
                           var11 = ((PackageInfo)var9.get(var2)).packageName;
                           Intrinsics.checkNotNullExpressionValue(var11, "list[i].packageName");
                           if (!StringsKt.startsWith$default(var11, "com.ReadApp.", false, 2, (Object)null)) {
                              var11 = ((PackageInfo)var9.get(var2)).packageName;
                              Intrinsics.checkNotNullExpressionValue(var11, "list[i].packageName");
                              if (!StringsKt.startsWith$default(var11, "com.ReadAppTest.", false, 2, (Object)null)) {
                                 var11 = ((PackageInfo)var9.get(var2)).packageName;
                                 Intrinsics.checkNotNullExpressionValue(var11, "list[i].packageName");
                                 if (!StringsKt.startsWith$default(var11, "com.tp.", false, 2, (Object)null)) {
                                    var11 = ((PackageInfo)var9.get(var2)).packageName;
                                    Intrinsics.checkNotNullExpressionValue(var11, "list[i].packageName");
                                    if (!StringsKt.startsWith$default(var11, "com.reading.", false, 2, (Object)null)) {
                                       var11 = ((PackageInfo)var9.get(var2)).packageName;
                                       Intrinsics.checkNotNullExpressionValue(var11, "list[i].packageName");
                                       if (!StringsKt.startsWith$default(var11, "com.mtk.", false, 2, (Object)null)) {
                                          var11 = ((PackageInfo)var9.get(var2)).packageName;
                                          Intrinsics.checkNotNullExpressionValue(var11, "list[i].packageName");
                                          if (!StringsKt.startsWith$default(var11, "com.wapi.", false, 2, (Object)null)) {
                                             var11 = ((PackageInfo)var9.get(var2)).packageName;
                                             Intrinsics.checkNotNullExpressionValue(var11, "list[i].packageName");
                                             if (!StringsKt.startsWith$default(var11, "com.tcl.", false, 2, (Object)null)) {
                                                var11 = ((PackageInfo)var9.get(var2)).packageName;
                                                Intrinsics.checkNotNullExpressionValue(var11, "list[i].packageName");
                                                if (!StringsKt.startsWith$default(var11, "com.gd.", false, 2, (Object)null)) {
                                                   var11 = ((PackageInfo)var9.get(var2)).packageName;
                                                   Intrinsics.checkNotNullExpressionValue(var11, "list[i].packageName");
                                                   if (!StringsKt.startsWith$default(var11, "com.sohu.", false, 2, (Object)null)) {
                                                      var11 = ((PackageInfo)var9.get(var2)).packageName;
                                                      Intrinsics.checkNotNullExpressionValue(var11, "list[i].packageName");
                                                      if (!StringsKt.startsWith$default(var11, "com.ienglish.", false, 2, (Object)null)) {
                                                         continue;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     Map var12 = (Map)installMap;
                     String var7 = ((PackageInfo)var9.get(var2)).packageName;
                     Intrinsics.checkNotNullExpressionValue(var7, "list[i].packageName");
                     var12.put(var7, true);
                  }
               }

               Boolean var10 = (Boolean)installMap.get(var0);
               Boolean var8 = var10;
               if (var10 == null) {
                  var8 = var6;
               }

               if (var8 != null) {
                  var5 = var8;
                  break label63;
               }
            }

            var5 = var6;
         }
      }

      if (var5 != null) {
         var4 = var5;
      }

      return var4;
   }

   public static final void registerTPPackageReceiver() {
      Application var0 = AppManagerKt.getApplication();
      if (var0 != null) {
         Exception var10000;
         label32: {
            TPPackageReceiver var1;
            boolean var10001;
            try {
               var1 = tpPackageReceiver;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label32;
            }

            if (var1 != null) {
               try {
                  var0.unregisterReceiver((BroadcastReceiver)var1);
               } catch (Exception var3) {
                  var10000 = var3;
                  var10001 = false;
                  break label32;
               }
            }

            try {
               var1 = new TPPackageReceiver();
               tpPackageReceiver = var1;
               IntentFilter var7 = new IntentFilter("android.intent.action.PACKAGE_ADDED");
               var7.addAction("android.intent.action.PACKAGE_REMOVED");
               var7.addAction("android.intent.action.PACKAGE_REPLACED");
               var7.addDataScheme("package");
               var0.registerReceiver((BroadcastReceiver)tpPackageReceiver, var7);
               return;
            } catch (Exception var2) {
               var10000 = var2;
               var10001 = false;
            }
         }

         Exception var5 = var10000;
         var5.printStackTrace();
         Unit var6 = Unit.INSTANCE;
      }

   }

   public static final void removeInstallMap(String var0) {
      if (var0 != null) {
         Boolean var10000 = (Boolean)installMap.remove(StringsKt.replace$default(var0, "package:", "", false, 4, (Object)null));
      }

   }

   public static final void unRegisterTPPackageReceiver() {
      Application var0 = AppManagerKt.getApplication();
      if (var0 != null) {
         Exception var10000;
         Unit var5;
         label27: {
            TPPackageReceiver var1;
            boolean var10001;
            try {
               var1 = tpPackageReceiver;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
               break label27;
            }

            if (var1 == null) {
               return;
            }

            try {
               var0.unregisterReceiver((BroadcastReceiver)var1);
               var5 = Unit.INSTANCE;
               return;
            } catch (Exception var2) {
               var10000 = var2;
               var10001 = false;
            }
         }

         Exception var4 = var10000;
         var4.printStackTrace();
         var5 = Unit.INSTANCE;
      }

   }
}
