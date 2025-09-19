package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.os.Build.VERSION;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

final class PermissionChecker {
   static boolean checkActivityStatus(Activity var0, boolean var1) {
      if (var0 == null) {
         if (!var1) {
            return false;
         } else {
            throw new IllegalArgumentException("The instance of the context must be an activity object");
         }
      } else if (var0.isFinishing()) {
         if (!var1) {
            return false;
         } else {
            throw new IllegalStateException("The activity has been finishing, please manually determine the status of the activity");
         }
      } else if (VERSION.SDK_INT >= 17 && var0.isDestroyed()) {
         if (!var1) {
            return false;
         } else {
            throw new IllegalStateException("The activity has been destroyed, please manually determine the status of the activity");
         }
      } else {
         return true;
      }
   }

   static void checkBodySensorsPermission(List<String> var0) {
      if (PermissionUtils.containsPermission(var0, "android.permission.BODY_SENSORS_BACKGROUND")) {
         if (PermissionUtils.containsPermission(var0, "android.permission.BODY_SENSORS_BACKGROUND") && !PermissionUtils.containsPermission(var0, "android.permission.BODY_SENSORS")) {
            throw new IllegalArgumentException("Applying for background sensor permissions must contain android.permission.BODY_SENSORS");
         } else {
            Iterator var1 = var0.iterator();

            String var2;
            do {
               if (!var1.hasNext()) {
                  return;
               }

               var2 = (String)var1.next();
               if (PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                  throw new IllegalArgumentException("Applying for permissions android.permission.BODY_SENSORS_BACKGROUND and android.permission.ACCESS_BACKGROUND_LOCATION at the same time is not supported");
               }
            } while(!PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_MEDIA_LOCATION"));

            throw new IllegalArgumentException("Applying for permissions android.permission.BODY_SENSORS_BACKGROUND and android.permission.ACCESS_MEDIA_LOCATION at the same time is not supported");
         }
      }
   }

   static void checkLocationPermission(Context var0, List<String> var1) {
      if (AndroidVersion.getTargetSdkVersionCode(var0) >= 31 && PermissionUtils.containsPermission(var1, "android.permission.ACCESS_FINE_LOCATION") && !PermissionUtils.containsPermission(var1, "android.permission.ACCESS_COARSE_LOCATION")) {
         throw new IllegalArgumentException("If your app targets Android 12 or higher and requests the ACCESS_FINE_LOCATION runtime permission, you must also request the ACCESS_COARSE_LOCATION permission. You must include both permissions in a single runtime request.");
      } else if (PermissionUtils.containsPermission(var1, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
         if (PermissionUtils.containsPermission(var1, "android.permission.ACCESS_COARSE_LOCATION") && !PermissionUtils.containsPermission(var1, "android.permission.ACCESS_FINE_LOCATION")) {
            throw new IllegalArgumentException("Applying for background positioning permissions must include android.permission.ACCESS_FINE_LOCATION");
         } else {
            Iterator var3 = var1.iterator();

            String var2;
            do {
               if (!var3.hasNext()) {
                  return;
               }

               var2 = (String)var3.next();
            } while(PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_FINE_LOCATION") || PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_COARSE_LOCATION") || PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_BACKGROUND_LOCATION"));

            throw new IllegalArgumentException("Because it includes background location permissions, do not apply for permissions unrelated to location");
         }
      }
   }

   static void checkManifestPermission(HashMap<String, Integer> var0, String var1, int var2) {
      StringBuilder var4;
      if (var0.containsKey(var1)) {
         Integer var5 = (Integer)var0.get(var1);
         if (var5 != null) {
            if (var5 < var2) {
               StringBuilder var3 = new StringBuilder();
               var3.append("The AndroidManifest.xml file <uses-permission android:name=\"");
               var3.append(var1);
               var3.append("\" android:maxSdkVersion=\"");
               var3.append(var5);
               var3.append("\" /> does not meet the requirements, ");
               String var7;
               if (var2 != Integer.MAX_VALUE) {
                  var4 = new StringBuilder();
                  var4.append("the minimum requirement for maxSdkVersion is ");
                  var4.append(var2);
                  var7 = var4.toString();
               } else {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("please delete the android:maxSdkVersion=\"");
                  var6.append(var5);
                  var6.append("\" attribute");
                  var7 = var6.toString();
               }

               var3.append(var7);
               throw new IllegalArgumentException(var3.toString());
            }
         }
      } else {
         var4 = new StringBuilder();
         var4.append("Please register permissions in the AndroidManifest.xml file <uses-permission android:name=\"");
         var4.append(var1);
         var4.append("\" />");
         throw new IllegalStateException(var4.toString());
      }
   }

   static void checkManifestPermissions(Context var0, List<String> var1) {
      HashMap var3 = PermissionUtils.getManifestPermissions(var0);
      if (var3.isEmpty()) {
         throw new IllegalStateException("No permissions are registered in the AndroidManifest.xml file");
      } else {
         int var2;
         if (VERSION.SDK_INT >= 24) {
            var2 = var0.getApplicationInfo().minSdkVersion;
         } else {
            var2 = 23;
         }

         Iterator var5 = var1.iterator();

         while(true) {
            while(true) {
               String var4;
               do {
                  do {
                     do {
                        do {
                           if (!var5.hasNext()) {
                              return;
                           }

                           var4 = (String)var5.next();
                        } while(PermissionUtils.equalsPermission(var4, "android.permission.NOTIFICATION_SERVICE"));
                     } while(PermissionUtils.equalsPermission(var4, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE"));
                  } while(PermissionUtils.equalsPermission(var4, "android.permission.BIND_VPN_SERVICE"));
               } while(PermissionUtils.equalsPermission(var4, "android.permission.PICTURE_IN_PICTURE"));

               if (PermissionUtils.equalsPermission(var4, "android.permission.BODY_SENSORS_BACKGROUND")) {
                  checkManifestPermission(var3, "android.permission.BODY_SENSORS", Integer.MAX_VALUE);
               } else if (PermissionUtils.equalsPermission(var4, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                  if (AndroidVersion.getTargetSdkVersionCode(var0) >= 31) {
                     checkManifestPermission(var3, "android.permission.ACCESS_FINE_LOCATION", 30);
                     checkManifestPermission(var3, "android.permission.ACCESS_COARSE_LOCATION", Integer.MAX_VALUE);
                  } else {
                     checkManifestPermission(var3, "android.permission.ACCESS_FINE_LOCATION", Integer.MAX_VALUE);
                  }
               } else {
                  if (var2 < 33) {
                     if (PermissionUtils.equalsPermission(var4, "android.permission.READ_MEDIA_IMAGES") || PermissionUtils.equalsPermission(var4, "android.permission.READ_MEDIA_VIDEO") || PermissionUtils.equalsPermission(var4, "android.permission.READ_MEDIA_AUDIO")) {
                        checkManifestPermission(var3, "android.permission.READ_EXTERNAL_STORAGE", 32);
                        continue;
                     }

                     if (PermissionUtils.equalsPermission(var4, "android.permission.NEARBY_WIFI_DEVICES")) {
                        checkManifestPermission(var3, "android.permission.ACCESS_FINE_LOCATION", 32);
                        continue;
                     }

                     if (PermissionUtils.equalsPermission(var4, "android.permission.SCHEDULE_EXACT_ALARM")) {
                        if (AndroidVersion.getTargetSdkVersionCode(var0) >= 33) {
                           checkManifestPermission(var3, "android.permission.SCHEDULE_EXACT_ALARM", 32);
                        } else {
                           checkManifestPermission(var3, "android.permission.SCHEDULE_EXACT_ALARM", Integer.MAX_VALUE);
                        }
                        continue;
                     }
                  }

                  if (var2 < 31) {
                     if (PermissionUtils.equalsPermission(var4, "android.permission.BLUETOOTH_SCAN")) {
                        checkManifestPermission(var3, "android.permission.BLUETOOTH_ADMIN", 30);
                        checkManifestPermission(var3, "android.permission.ACCESS_FINE_LOCATION", 30);
                        continue;
                     }

                     if (PermissionUtils.equalsPermission(var4, "android.permission.BLUETOOTH_CONNECT")) {
                        checkManifestPermission(var3, "android.permission.BLUETOOTH", 30);
                        continue;
                     }

                     if (PermissionUtils.equalsPermission(var4, "android.permission.BLUETOOTH_ADVERTISE")) {
                        checkManifestPermission(var3, "android.permission.BLUETOOTH_ADMIN", 30);
                        continue;
                     }
                  }

                  if (var2 < 30 && PermissionUtils.equalsPermission(var4, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                     checkManifestPermission(var3, "android.permission.READ_EXTERNAL_STORAGE", 29);
                     checkManifestPermission(var3, "android.permission.WRITE_EXTERNAL_STORAGE", 29);
                  } else if (var2 < 26 && PermissionUtils.equalsPermission(var4, "android.permission.READ_PHONE_NUMBERS")) {
                     checkManifestPermission(var3, "android.permission.READ_PHONE_STATE", 25);
                  } else {
                     checkManifestPermission(var3, var4, Integer.MAX_VALUE);
                  }
               }
            }
         }
      }
   }

   static void checkMediaLocationPermission(Context var0, List<String> var1) {
      if (PermissionUtils.containsPermission(var1, "android.permission.ACCESS_MEDIA_LOCATION")) {
         Iterator var2 = var1.iterator();

         String var3;
         do {
            if (!var2.hasNext()) {
               if (AndroidVersion.getTargetSdkVersionCode(var0) >= 33) {
                  if (!PermissionUtils.containsPermission(var1, "android.permission.READ_MEDIA_IMAGES") && !PermissionUtils.containsPermission(var1, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                     throw new IllegalArgumentException("You must add android.permission.READ_MEDIA_IMAGES or android.permission.MANAGE_EXTERNAL_STORAGE rights to apply for android.permission.ACCESS_MEDIA_LOCATION rights");
                  }
               } else if (!PermissionUtils.containsPermission(var1, "android.permission.READ_EXTERNAL_STORAGE") && !PermissionUtils.containsPermission(var1, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                  throw new IllegalArgumentException("You must add android.permission.READ_EXTERNAL_STORAGE or android.permission.MANAGE_EXTERNAL_STORAGE rights to apply for android.permission.ACCESS_MEDIA_LOCATION rights");
               }

               return;
            }

            var3 = (String)var2.next();
         } while(PermissionUtils.equalsPermission(var3, "android.permission.ACCESS_MEDIA_LOCATION") || PermissionUtils.equalsPermission(var3, "android.permission.READ_MEDIA_IMAGES") || PermissionUtils.equalsPermission(var3, "android.permission.READ_EXTERNAL_STORAGE") || PermissionUtils.equalsPermission(var3, "android.permission.WRITE_EXTERNAL_STORAGE") || PermissionUtils.equalsPermission(var3, "android.permission.MANAGE_EXTERNAL_STORAGE"));

         throw new IllegalArgumentException("Because it includes access media location permissions, do not apply for permissions unrelated to access media location");
      }
   }

   static boolean checkPermissionArgument(List<String> var0, boolean var1) {
      int var2 = 0;
      if (var0 != null && !var0.isEmpty()) {
         if (VERSION.SDK_INT > 32) {
            return true;
         } else {
            if (var1) {
               ArrayList var4 = new ArrayList();
               Field[] var5 = Permission.class.getDeclaredFields();
               if (var5.length == 0) {
                  return true;
               }

               for(int var3 = var5.length; var2 < var3; ++var2) {
                  Field var6 = var5[var2];
                  if (String.class.equals(var6.getType())) {
                     try {
                        var4.add((String)var6.get((Object)null));
                     } catch (IllegalAccessException var7) {
                        var7.printStackTrace();
                     }
                  }
               }

               Iterator var10 = var0.iterator();

               while(var10.hasNext()) {
                  String var8 = (String)var10.next();
                  if (!PermissionUtils.containsPermission(var4, var8)) {
                     StringBuilder var9 = new StringBuilder();
                     var9.append("The ");
                     var9.append(var8);
                     var9.append(" is not a dangerous permission or special permission, please do not apply dynamically");
                     throw new IllegalArgumentException(var9.toString());
                  }
               }
            }

            return true;
         }
      } else if (!var1) {
         return false;
      } else {
         throw new IllegalArgumentException("The requested permission cannot be empty");
      }
   }

   static void checkPictureInPicturePermission(Context param0, List<String> param1) {
      // $FF: Couldn't be decompiled
   }

   static void checkStoragePermission(Context param0, List<String> param1) {
      // $FF: Couldn't be decompiled
   }

   static void checkTargetSdkVersion(Context var0, List<String> var1) {
      byte var2;
      if (!PermissionUtils.containsPermission(var1, "android.permission.POST_NOTIFICATIONS") && !PermissionUtils.containsPermission(var1, "android.permission.NEARBY_WIFI_DEVICES") && !PermissionUtils.containsPermission(var1, "android.permission.BODY_SENSORS_BACKGROUND") && !PermissionUtils.containsPermission(var1, "android.permission.READ_MEDIA_IMAGES") && !PermissionUtils.containsPermission(var1, "android.permission.READ_MEDIA_VIDEO") && !PermissionUtils.containsPermission(var1, "android.permission.READ_MEDIA_AUDIO")) {
         if (!PermissionUtils.containsPermission(var1, "android.permission.BLUETOOTH_SCAN") && !PermissionUtils.containsPermission(var1, "android.permission.BLUETOOTH_CONNECT") && !PermissionUtils.containsPermission(var1, "android.permission.BLUETOOTH_ADVERTISE") && !PermissionUtils.containsPermission(var1, "android.permission.SCHEDULE_EXACT_ALARM")) {
            if (PermissionUtils.containsPermission(var1, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
               var2 = 30;
            } else if (!PermissionUtils.containsPermission(var1, "android.permission.ACCESS_BACKGROUND_LOCATION") && !PermissionUtils.containsPermission(var1, "android.permission.ACTIVITY_RECOGNITION") && !PermissionUtils.containsPermission(var1, "android.permission.ACCESS_MEDIA_LOCATION")) {
               if (PermissionUtils.containsPermission(var1, "android.permission.ACCEPT_HANDOVER")) {
                  var2 = 28;
               } else if (!PermissionUtils.containsPermission(var1, "android.permission.REQUEST_INSTALL_PACKAGES") && !PermissionUtils.containsPermission(var1, "android.permission.ANSWER_PHONE_CALLS") && !PermissionUtils.containsPermission(var1, "android.permission.READ_PHONE_NUMBERS") && !PermissionUtils.containsPermission(var1, "android.permission.PICTURE_IN_PICTURE")) {
                  var2 = 23;
               } else {
                  var2 = 26;
               }
            } else {
               var2 = 29;
            }
         } else {
            var2 = 31;
         }
      } else {
         var2 = 33;
      }

      if (AndroidVersion.getTargetSdkVersionCode(var0) < var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("The targetSdkVersion SDK must be ");
         var3.append(var2);
         var3.append(" or more, if you do not want to upgrade targetSdkVersion, please apply with the old permissions");
         throw new RuntimeException(var3.toString());
      }
   }

   static void optimizeDeprecatedPermission(List<String> var0) {
      if (!AndroidVersion.isAndroid13()) {
         if (PermissionUtils.containsPermission(var0, "android.permission.POST_NOTIFICATIONS") && !PermissionUtils.containsPermission(var0, "android.permission.NOTIFICATION_SERVICE")) {
            var0.add("android.permission.NOTIFICATION_SERVICE");
         }

         if (PermissionUtils.containsPermission(var0, "android.permission.NEARBY_WIFI_DEVICES") && !PermissionUtils.containsPermission(var0, "android.permission.ACCESS_FINE_LOCATION")) {
            var0.add("android.permission.ACCESS_FINE_LOCATION");
         }

         if ((PermissionUtils.containsPermission(var0, "android.permission.READ_MEDIA_IMAGES") || PermissionUtils.containsPermission(var0, "android.permission.READ_MEDIA_VIDEO") || PermissionUtils.containsPermission(var0, "android.permission.READ_MEDIA_AUDIO")) && !PermissionUtils.containsPermission(var0, "android.permission.READ_EXTERNAL_STORAGE")) {
            var0.add("android.permission.READ_EXTERNAL_STORAGE");
         }
      }

      if (!AndroidVersion.isAndroid12() && PermissionUtils.containsPermission(var0, "android.permission.BLUETOOTH_SCAN") && !PermissionUtils.containsPermission(var0, "android.permission.ACCESS_FINE_LOCATION")) {
         var0.add("android.permission.ACCESS_FINE_LOCATION");
      }

      if (PermissionUtils.containsPermission(var0, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
         if (PermissionUtils.containsPermission(var0, "android.permission.READ_EXTERNAL_STORAGE") || PermissionUtils.containsPermission(var0, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            throw new IllegalArgumentException("If you have applied for MANAGE_EXTERNAL_STORAGE permissions, do not apply for the READ_EXTERNAL_STORAGE and WRITE_EXTERNAL_STORAGE permissions");
         }

         if (!AndroidVersion.isAndroid11()) {
            var0.add("android.permission.READ_EXTERNAL_STORAGE");
            var0.add("android.permission.WRITE_EXTERNAL_STORAGE");
         }
      }

      if (!AndroidVersion.isAndroid10() && PermissionUtils.containsPermission(var0, "android.permission.ACTIVITY_RECOGNITION") && !PermissionUtils.containsPermission(var0, "android.permission.BODY_SENSORS")) {
         var0.add("android.permission.BODY_SENSORS");
      }

      if (!AndroidVersion.isAndroid8() && PermissionUtils.containsPermission(var0, "android.permission.READ_PHONE_NUMBERS") && !PermissionUtils.containsPermission(var0, "android.permission.READ_PHONE_STATE")) {
         var0.add("android.permission.READ_PHONE_STATE");
      }

   }
}
