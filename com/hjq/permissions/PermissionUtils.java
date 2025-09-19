package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.XmlResourceParser;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

final class PermissionUtils {
   private static final Handler HANDLER = new Handler(Looper.getMainLooper());

   static boolean areActivityIntent(Context var0, Intent var1) {
      return var0.getPackageManager().queryIntentActivities(var1, 65536).isEmpty() ^ true;
   }

   static <T> ArrayList<T> asArrayList(T... var0) {
      ArrayList var3 = new ArrayList(var0.length);
      if (var0 != null && var0.length != 0) {
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.add(var0[var1]);
         }
      }

      return var3;
   }

   @SafeVarargs
   static <T> ArrayList<T> asArrayLists(T[]... var0) {
      ArrayList var3 = new ArrayList();
      if (var0 != null && var0.length != 0) {
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.addAll(asArrayList(var0[var1]));
         }
      }

      return var3;
   }

   public static boolean checkSelfPermission(Context var0, String var1) {
      boolean var2;
      if (var0.checkSelfPermission(var1) == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   static boolean containsPermission(Collection<String> var0, String var1) {
      if (var0 != null && !var0.isEmpty() && var1 != null) {
         Iterator var2 = var0.iterator();

         while(var2.hasNext()) {
            if (equalsPermission((String)var2.next(), var1)) {
               return true;
            }
         }
      }

      return false;
   }

   static boolean equalsPermission(String var0, String var1) {
      if (var0 != null && var1 != null) {
         int var2 = var0.length();
         if (var2 != var1.length()) {
            return false;
         } else {
            --var2;

            while(var2 >= 0) {
               if (var0.charAt(var2) != var1.charAt(var2)) {
                  return false;
               }

               --var2;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   static Activity findActivity(Context var0) {
      while(!(var0 instanceof Activity)) {
         if (var0 instanceof ContextWrapper) {
            Context var1 = ((ContextWrapper)var0).getBaseContext();
            var0 = var1;
            if (var1 != null) {
               continue;
            }
         }

         return null;
      }

      return (Activity)var0;
   }

   static int findApkPathCookie(Context var0, String var1) {
      AssetManager var3 = var0.getAssets();

      int var2;
      InvocationTargetException var10000;
      boolean var10001;
      Integer var20;
      InvocationTargetException var21;
      IllegalAccessException var22;
      NoSuchMethodException var23;
      IllegalAccessException var24;
      NoSuchMethodException var25;
      label95: {
         label94: {
            label93: {
               label99: {
                  Method var4;
                  try {
                     if (AndroidVersion.getTargetSdkVersionCode(var0) < 28 || AndroidVersion.getAndroidVersionCode() < 28 || AndroidVersion.getAndroidVersionCode() >= 30) {
                        break label95;
                     }

                     var4 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                     var4.setAccessible(true);
                     var4 = (Method)var4.invoke(AssetManager.class, "findCookieForPath", new Class[]{String.class});
                  } catch (NoSuchMethodException var17) {
                     var25 = var17;
                     var10001 = false;
                     break label94;
                  } catch (IllegalAccessException var18) {
                     var24 = var18;
                     var10001 = false;
                     break label93;
                  } catch (InvocationTargetException var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label99;
                  }

                  if (var4 == null) {
                     break label95;
                  }

                  try {
                     var4.setAccessible(true);
                     var20 = (Integer)var4.invoke(var0.getAssets(), var1);
                  } catch (NoSuchMethodException var14) {
                     var25 = var14;
                     var10001 = false;
                     break label94;
                  } catch (IllegalAccessException var15) {
                     var24 = var15;
                     var10001 = false;
                     break label93;
                  } catch (InvocationTargetException var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label99;
                  }

                  if (var20 == null) {
                     break label95;
                  }

                  try {
                     var2 = var20;
                     return var2;
                  } catch (NoSuchMethodException var11) {
                     var25 = var11;
                     var10001 = false;
                     break label94;
                  } catch (IllegalAccessException var12) {
                     var24 = var12;
                     var10001 = false;
                     break label93;
                  } catch (InvocationTargetException var13) {
                     var10000 = var13;
                     var10001 = false;
                  }
               }

               var21 = var10000;
               var21.printStackTrace();
               break label95;
            }

            var22 = var24;
            var22.printStackTrace();
            break label95;
         }

         var23 = var25;
         var23.printStackTrace();
      }

      label111: {
         label112: {
            label101: {
               try {
                  var20 = (Integer)var3.getClass().getDeclaredMethod("addAssetPath", String.class).invoke(var3, var1);
               } catch (NoSuchMethodException var8) {
                  var25 = var8;
                  var10001 = false;
                  break label111;
               } catch (IllegalAccessException var9) {
                  var24 = var9;
                  var10001 = false;
                  break label112;
               } catch (InvocationTargetException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label101;
               }

               if (var20 == null) {
                  return 0;
               }

               try {
                  var2 = var20;
                  return var2;
               } catch (NoSuchMethodException var5) {
                  var25 = var5;
                  var10001 = false;
                  break label111;
               } catch (IllegalAccessException var6) {
                  var24 = var6;
                  var10001 = false;
                  break label112;
               } catch (InvocationTargetException var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            }

            var21 = var10000;
            var21.printStackTrace();
            return 0;
         }

         var22 = var24;
         var22.printStackTrace();
         return 0;
      }

      var23 = var25;
      var23.printStackTrace();
      return 0;
   }

   static String getAndroidNamespace() {
      return "http://schemas.android.com/apk/res/android";
   }

   public static Intent getApplicationDetailsIntent(Context var0) {
      Intent var2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
      var2.setData(getPackageNameUri(var0));
      Intent var1 = var2;
      if (!areActivityIntent(var0, var2)) {
         var2 = new Intent("android.settings.APPLICATION_SETTINGS");
         var1 = var2;
         if (!areActivityIntent(var0, var2)) {
            var1 = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
         }
      }

      return var1;
   }

   static HashMap<String, Integer> getManifestPermissions(Context param0) {
      // $FF: Couldn't be decompiled
   }

   public static Uri getPackageNameUri(Context var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("package:");
      var1.append(var0.getPackageName());
      return Uri.parse(var1.toString());
   }

   static Intent getSmartPermissionIntent(Context var0, List<String> var1) {
      if (var1 != null && !var1.isEmpty() && PermissionApi.containsSpecialPermission(var1)) {
         int var2 = var1.size();
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 == 3 && AndroidVersion.isAndroid11() && containsPermission(var1, "android.permission.MANAGE_EXTERNAL_STORAGE") && containsPermission(var1, "android.permission.READ_EXTERNAL_STORAGE") && containsPermission(var1, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                  return PermissionApi.getPermissionIntent(var0, "android.permission.MANAGE_EXTERNAL_STORAGE");
               }
            } else if (!AndroidVersion.isAndroid13() && containsPermission(var1, "android.permission.NOTIFICATION_SERVICE") && containsPermission(var1, "android.permission.POST_NOTIFICATIONS")) {
               return PermissionApi.getPermissionIntent(var0, "android.permission.NOTIFICATION_SERVICE");
            }

            return getApplicationDetailsIntent(var0);
         } else {
            return PermissionApi.getPermissionIntent(var0, (String)var1.get(0));
         }
      } else {
         return getApplicationDetailsIntent(var0);
      }
   }

   static boolean isActivityReverse(Activity var0) {
      int var1;
      if (AndroidVersion.isAndroid11()) {
         var1 = var0.getDisplay().getRotation();
      } else {
         var1 = var0.getWindowManager().getDefaultDisplay().getRotation();
      }

      return var1 == 2 || var1 == 3;
   }

   static boolean isDebugMode(Context var0) {
      boolean var1;
      if ((var0.getApplicationInfo().flags & 2) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   static boolean isScopedStorage(Context param0) {
      // $FF: Couldn't be decompiled
   }

   public static boolean isSpecialPermission(String var0) {
      boolean var1;
      if (!equalsPermission(var0, "android.permission.MANAGE_EXTERNAL_STORAGE") && !equalsPermission(var0, "android.permission.REQUEST_INSTALL_PACKAGES") && !equalsPermission(var0, "android.permission.SYSTEM_ALERT_WINDOW") && !equalsPermission(var0, "android.permission.WRITE_SETTINGS") && !equalsPermission(var0, "android.permission.NOTIFICATION_SERVICE") && !equalsPermission(var0, "android.permission.PACKAGE_USAGE_STATS") && !equalsPermission(var0, "android.permission.SCHEDULE_EXACT_ALARM") && !equalsPermission(var0, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE") && !equalsPermission(var0, "android.permission.ACCESS_NOTIFICATION_POLICY") && !equalsPermission(var0, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS") && !equalsPermission(var0, "android.permission.BIND_VPN_SERVICE") && !equalsPermission(var0, "android.permission.PICTURE_IN_PICTURE")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   static void lockActivityOrientation(Activity var0) {
      IllegalStateException var10000;
      label54: {
         boolean var10001;
         int var2;
         try {
            var2 = var0.getResources().getConfiguration().orientation;
         } catch (IllegalStateException var7) {
            var10000 = var7;
            var10001 = false;
            break label54;
         }

         byte var1 = 1;
         if (var2 != 1) {
            label57: {
               if (var2 != 2) {
                  return;
               }

               label40: {
                  label39: {
                     try {
                        if (isActivityReverse(var0)) {
                           break label39;
                        }
                     } catch (IllegalStateException var4) {
                        var10000 = var4;
                        var10001 = false;
                        break label57;
                     }

                     var1 = 0;
                     break label40;
                  }

                  var1 = 8;
               }

               try {
                  var0.setRequestedOrientation(var1);
                  return;
               } catch (IllegalStateException var3) {
                  var10000 = var3;
                  var10001 = false;
               }
            }
         } else {
            label50: {
               label49: {
                  try {
                     if (!isActivityReverse(var0)) {
                        break label49;
                     }
                  } catch (IllegalStateException var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label50;
                  }

                  var1 = 9;
               }

               try {
                  var0.setRequestedOrientation(var1);
                  return;
               } catch (IllegalStateException var5) {
                  var10000 = var5;
                  var10001 = false;
               }
            }
         }
      }

      IllegalStateException var8 = var10000;
      var8.printStackTrace();
   }

   static void optimizePermissionResults(Activity var0, String[] var1, int[] var2) {
      for(int var3 = 0; var3 < var1.length; ++var3) {
         String var9 = var1[var3];
         boolean var6 = PermissionApi.isSpecialPermission(var9);
         boolean var8 = AndroidVersion.isAndroid13();
         boolean var7 = true;
         boolean var5 = var6;
         if (!var8) {
            label88: {
               if (!equalsPermission(var9, "android.permission.POST_NOTIFICATIONS") && !equalsPermission(var9, "android.permission.NEARBY_WIFI_DEVICES") && !equalsPermission(var9, "android.permission.BODY_SENSORS_BACKGROUND") && !equalsPermission(var9, "android.permission.READ_MEDIA_IMAGES") && !equalsPermission(var9, "android.permission.READ_MEDIA_VIDEO")) {
                  var5 = var6;
                  if (!equalsPermission(var9, "android.permission.READ_MEDIA_AUDIO")) {
                     break label88;
                  }
               }

               var5 = true;
            }
         }

         var6 = var5;
         if (!AndroidVersion.isAndroid12()) {
            label89: {
               if (!equalsPermission(var9, "android.permission.BLUETOOTH_SCAN") && !equalsPermission(var9, "android.permission.BLUETOOTH_CONNECT")) {
                  var6 = var5;
                  if (!equalsPermission(var9, "android.permission.BLUETOOTH_ADVERTISE")) {
                     break label89;
                  }
               }

               var6 = true;
            }
         }

         var5 = var6;
         if (!AndroidVersion.isAndroid10()) {
            label90: {
               if (!equalsPermission(var9, "android.permission.ACCESS_BACKGROUND_LOCATION") && !equalsPermission(var9, "android.permission.ACTIVITY_RECOGNITION")) {
                  var5 = var6;
                  if (!equalsPermission(var9, "android.permission.ACCESS_MEDIA_LOCATION")) {
                     break label90;
                  }
               }

               var5 = true;
            }
         }

         var6 = var5;
         if (!AndroidVersion.isAndroid9()) {
            var6 = var5;
            if (equalsPermission(var9, "android.permission.ACCEPT_HANDOVER")) {
               var6 = true;
            }
         }

         label79: {
            if (!AndroidVersion.isAndroid8()) {
               var5 = var7;
               if (equalsPermission(var9, "android.permission.ANSWER_PHONE_CALLS")) {
                  break label79;
               }

               if (equalsPermission(var9, "android.permission.READ_PHONE_NUMBERS")) {
                  var5 = var7;
                  break label79;
               }
            }

            var5 = var6;
         }

         if (var5) {
            byte var4;
            if (PermissionApi.isGrantedPermission(var0, var9)) {
               var4 = 0;
            } else {
               var4 = -1;
            }

            var2[var3] = var4;
         }
      }

   }

   static XmlResourceParser parseAndroidManifest(Context var0) {
      int var1 = findApkPathCookie(var0, var0.getApplicationInfo().sourceDir);
      if (var1 == 0) {
         return null;
      } else {
         IOException var13;
         label70: {
            XmlPullParserException var10000;
            label54: {
               XmlResourceParser var2;
               boolean var10001;
               try {
                  var2 = var0.getAssets().openXmlResourceParser(var1, "AndroidManifest.xml");
               } catch (IOException var9) {
                  var13 = var9;
                  var10001 = false;
                  break label70;
               } catch (XmlPullParserException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label54;
               }

               while(true) {
                  label48: {
                     try {
                        if (var2.getEventType() != 2) {
                           break label48;
                        }
                     } catch (IOException var7) {
                        var13 = var7;
                        var10001 = false;
                        break label70;
                     } catch (XmlPullParserException var8) {
                        var10000 = var8;
                        var10001 = false;
                        break;
                     }

                     try {
                        if ("manifest".equals(var2.getName()) && TextUtils.equals(var0.getPackageName(), var2.getAttributeValue((String)null, "package"))) {
                           return var2;
                        }
                     } catch (IOException var5) {
                        var13 = var5;
                        var10001 = false;
                        break label70;
                     } catch (XmlPullParserException var6) {
                        var10000 = var6;
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     var1 = var2.next();
                  } catch (IOException var3) {
                     var13 = var3;
                     var10001 = false;
                     break label70;
                  } catch (XmlPullParserException var4) {
                     var10000 = var4;
                     var10001 = false;
                     break;
                  }

                  if (var1 == 1) {
                     return null;
                  }
               }
            }

            XmlPullParserException var11 = var10000;
            var11.printStackTrace();
            return null;
         }

         IOException var12 = var13;
         var12.printStackTrace();
         return null;
      }
   }

   static void postActivityResult(List<String> var0, Runnable var1) {
      boolean var6 = AndroidVersion.isAndroid11();
      long var4 = 300L;
      long var2;
      if (var6) {
         var2 = 200L;
      } else {
         var2 = 300L;
      }

      String var7 = Build.MANUFACTURER.toLowerCase();
      if (var7.contains("huawei")) {
         if (AndroidVersion.isAndroid8()) {
            var2 = var4;
         } else {
            var2 = 500L;
         }
      } else if (var7.contains("xiaomi") && AndroidVersion.isAndroid11() && containsPermission(var0, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS")) {
         var2 = 1000L;
      }

      HANDLER.postDelayed(var1, var2);
   }

   static void postDelayed(Runnable var0, long var1) {
      HANDLER.postDelayed(var0, var1);
   }

   public static boolean shouldShowRequestPermissionRationale(Activity var0, String var1) {
      if (AndroidVersion.getAndroidVersionCode() == 31) {
         Object var3;
         try {
            PackageManager var7 = var0.getApplication().getPackageManager();
            boolean var2 = (Boolean)PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(var7, var1);
            return var2;
         } catch (NoSuchMethodException var4) {
            var3 = var4;
         } catch (InvocationTargetException var5) {
            var3 = var5;
         } catch (IllegalAccessException var6) {
            var3 = var6;
         }

         ((ReflectiveOperationException)var3).printStackTrace();
      }

      return var0.shouldShowRequestPermissionRationale(var1);
   }
}
