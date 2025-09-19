package com.hjq.permissions;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.provider.Settings;
import android.provider.Settings.System;

class PermissionDelegateImplV23 extends PermissionDelegateImplV14 {
   private static Intent getIgnoreBatteryPermissionIntent(Context var0) {
      Intent var2 = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
      var2.setData(PermissionUtils.getPackageNameUri(var0));
      Intent var1 = var2;
      if (!PermissionUtils.areActivityIntent(var0, var2)) {
         var1 = new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
      }

      var2 = var1;
      if (!PermissionUtils.areActivityIntent(var0, var1)) {
         var2 = PermissionUtils.getApplicationDetailsIntent(var0);
      }

      return var2;
   }

   private static Intent getNotDisturbPermissionIntent(Context var0) {
      Intent var2;
      if (AndroidVersion.isAndroid10()) {
         var2 = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_DETAIL_SETTINGS");
         var2.setData(PermissionUtils.getPackageNameUri(var0));
      } else {
         var2 = null;
      }

      Intent var1;
      label19: {
         if (var2 != null) {
            var1 = var2;
            if (PermissionUtils.areActivityIntent(var0, var2)) {
               break label19;
            }
         }

         var1 = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
      }

      var2 = var1;
      if (!PermissionUtils.areActivityIntent(var0, var1)) {
         var2 = PermissionUtils.getApplicationDetailsIntent(var0);
      }

      return var2;
   }

   private static Intent getSettingPermissionIntent(Context var0) {
      Intent var2 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
      var2.setData(PermissionUtils.getPackageNameUri(var0));
      Intent var1 = var2;
      if (!PermissionUtils.areActivityIntent(var0, var2)) {
         var1 = PermissionUtils.getApplicationDetailsIntent(var0);
      }

      return var1;
   }

   private static Intent getWindowPermissionIntent(Context var0) {
      Intent var2 = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
      var2.setData(PermissionUtils.getPackageNameUri(var0));
      Intent var1 = var2;
      if (!PermissionUtils.areActivityIntent(var0, var2)) {
         var1 = PermissionUtils.getApplicationDetailsIntent(var0);
      }

      return var1;
   }

   private static boolean isGrantedIgnoreBatteryPermission(Context var0) {
      return ((PowerManager)var0.getSystemService(PowerManager.class)).isIgnoringBatteryOptimizations(var0.getPackageName());
   }

   private static boolean isGrantedNotDisturbPermission(Context var0) {
      return ((NotificationManager)var0.getSystemService(NotificationManager.class)).isNotificationPolicyAccessGranted();
   }

   private static boolean isGrantedSettingPermission(Context var0) {
      return AndroidVersion.isAndroid6() ? System.canWrite(var0) : true;
   }

   private static boolean isGrantedWindowPermission(Context var0) {
      return Settings.canDrawOverlays(var0);
   }

   public Intent getPermissionIntent(Context var1, String var2) {
      if (PermissionUtils.equalsPermission(var2, "android.permission.SYSTEM_ALERT_WINDOW")) {
         return getWindowPermissionIntent(var1);
      } else if (PermissionUtils.equalsPermission(var2, "android.permission.WRITE_SETTINGS")) {
         return getSettingPermissionIntent(var1);
      } else if (PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_NOTIFICATION_POLICY")) {
         return getNotDisturbPermissionIntent(var1);
      } else {
         return PermissionUtils.equalsPermission(var2, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS") ? getIgnoreBatteryPermissionIntent(var1) : super.getPermissionIntent(var1, var2);
      }
   }

   public boolean isGrantedPermission(Context var1, String var2) {
      boolean var4 = PermissionUtils.isSpecialPermission(var2);
      boolean var3 = true;
      if (var4) {
         if (PermissionUtils.equalsPermission(var2, "android.permission.SYSTEM_ALERT_WINDOW")) {
            return isGrantedWindowPermission(var1);
         } else if (PermissionUtils.equalsPermission(var2, "android.permission.WRITE_SETTINGS")) {
            return isGrantedSettingPermission(var1);
         } else if (PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_NOTIFICATION_POLICY")) {
            return isGrantedNotDisturbPermission(var1);
         } else if (PermissionUtils.equalsPermission(var2, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS")) {
            return isGrantedIgnoreBatteryPermission(var1);
         } else if (!AndroidVersion.isAndroid11() && PermissionUtils.equalsPermission(var2, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
            if (!PermissionUtils.checkSelfPermission(var1, "android.permission.READ_EXTERNAL_STORAGE") || !PermissionUtils.checkSelfPermission(var1, "android.permission.WRITE_EXTERNAL_STORAGE")) {
               var3 = false;
            }

            return var3;
         } else {
            return super.isGrantedPermission(var1, var2);
         }
      } else {
         if (!AndroidVersion.isAndroid13()) {
            if (PermissionUtils.equalsPermission(var2, "android.permission.POST_NOTIFICATIONS")) {
               return super.isGrantedPermission(var1, var2);
            }

            if (PermissionUtils.equalsPermission(var2, "android.permission.NEARBY_WIFI_DEVICES")) {
               return PermissionUtils.checkSelfPermission(var1, "android.permission.ACCESS_FINE_LOCATION");
            }

            if (PermissionUtils.equalsPermission(var2, "android.permission.BODY_SENSORS_BACKGROUND")) {
               return PermissionUtils.checkSelfPermission(var1, "android.permission.BODY_SENSORS");
            }

            if (PermissionUtils.equalsPermission(var2, "android.permission.READ_MEDIA_IMAGES") || PermissionUtils.equalsPermission(var2, "android.permission.READ_MEDIA_VIDEO") || PermissionUtils.equalsPermission(var2, "android.permission.READ_MEDIA_AUDIO")) {
               return PermissionUtils.checkSelfPermission(var1, "android.permission.READ_EXTERNAL_STORAGE");
            }
         }

         if (!AndroidVersion.isAndroid12()) {
            if (PermissionUtils.equalsPermission(var2, "android.permission.BLUETOOTH_SCAN")) {
               return PermissionUtils.checkSelfPermission(var1, "android.permission.ACCESS_FINE_LOCATION");
            }

            if (PermissionUtils.equalsPermission(var2, "android.permission.BLUETOOTH_CONNECT") || PermissionUtils.equalsPermission(var2, "android.permission.BLUETOOTH_ADVERTISE")) {
               return true;
            }
         }

         if (!AndroidVersion.isAndroid10()) {
            if (PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
               return PermissionUtils.checkSelfPermission(var1, "android.permission.ACCESS_FINE_LOCATION");
            }

            if (PermissionUtils.equalsPermission(var2, "android.permission.ACTIVITY_RECOGNITION")) {
               return true;
            }

            if (PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_MEDIA_LOCATION")) {
               return PermissionUtils.checkSelfPermission(var1, "android.permission.READ_EXTERNAL_STORAGE");
            }
         }

         if (!AndroidVersion.isAndroid9() && PermissionUtils.equalsPermission(var2, "android.permission.ACCEPT_HANDOVER")) {
            return true;
         } else {
            if (!AndroidVersion.isAndroid8()) {
               if (PermissionUtils.equalsPermission(var2, "android.permission.ANSWER_PHONE_CALLS")) {
                  return true;
               }

               if (PermissionUtils.equalsPermission(var2, "android.permission.READ_PHONE_NUMBERS")) {
                  return PermissionUtils.checkSelfPermission(var1, "android.permission.READ_PHONE_STATE");
               }
            }

            return PermissionUtils.checkSelfPermission(var1, var2);
         }
      }
   }

   public boolean isPermissionPermanentDenied(Activity var1, String var2) {
      boolean var3 = PermissionUtils.isSpecialPermission(var2);
      boolean var10 = false;
      boolean var6 = false;
      boolean var8 = false;
      boolean var9 = false;
      boolean var7 = false;
      boolean var11 = false;
      boolean var5 = false;
      boolean var4 = false;
      if (var3) {
         return false;
      } else {
         if (!AndroidVersion.isAndroid13()) {
            if (PermissionUtils.equalsPermission(var2, "android.permission.POST_NOTIFICATIONS")) {
               return super.isPermissionPermanentDenied(var1, var2);
            }

            if (PermissionUtils.equalsPermission(var2, "android.permission.NEARBY_WIFI_DEVICES")) {
               var3 = var4;
               if (!PermissionUtils.checkSelfPermission(var1, "android.permission.ACCESS_FINE_LOCATION")) {
                  var3 = var4;
                  if (!PermissionUtils.shouldShowRequestPermissionRationale(var1, "android.permission.ACCESS_FINE_LOCATION")) {
                     var3 = true;
                  }
               }

               return var3;
            }

            if (PermissionUtils.equalsPermission(var2, "android.permission.BODY_SENSORS_BACKGROUND")) {
               var3 = var10;
               if (!PermissionUtils.checkSelfPermission(var1, "android.permission.BODY_SENSORS")) {
                  var3 = var10;
                  if (!PermissionUtils.shouldShowRequestPermissionRationale(var1, "android.permission.BODY_SENSORS")) {
                     var3 = true;
                  }
               }

               return var3;
            }

            if (PermissionUtils.equalsPermission(var2, "android.permission.READ_MEDIA_IMAGES") || PermissionUtils.equalsPermission(var2, "android.permission.READ_MEDIA_VIDEO") || PermissionUtils.equalsPermission(var2, "android.permission.READ_MEDIA_AUDIO")) {
               var3 = var6;
               if (!PermissionUtils.checkSelfPermission(var1, "android.permission.READ_EXTERNAL_STORAGE")) {
                  var3 = var6;
                  if (!PermissionUtils.shouldShowRequestPermissionRationale(var1, "android.permission.READ_EXTERNAL_STORAGE")) {
                     var3 = true;
                  }
               }

               return var3;
            }
         }

         if (!AndroidVersion.isAndroid12()) {
            if (PermissionUtils.equalsPermission(var2, "android.permission.BLUETOOTH_SCAN")) {
               var3 = var8;
               if (!PermissionUtils.checkSelfPermission(var1, "android.permission.ACCESS_FINE_LOCATION")) {
                  var3 = var8;
                  if (!PermissionUtils.shouldShowRequestPermissionRationale(var1, "android.permission.ACCESS_FINE_LOCATION")) {
                     var3 = true;
                  }
               }

               return var3;
            }

            if (PermissionUtils.equalsPermission(var2, "android.permission.BLUETOOTH_CONNECT") || PermissionUtils.equalsPermission(var2, "android.permission.BLUETOOTH_ADVERTISE")) {
               return false;
            }
         }

         if (!AndroidVersion.isAndroid10()) {
            if (PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
               var3 = var9;
               if (!PermissionUtils.checkSelfPermission(var1, "android.permission.ACCESS_FINE_LOCATION")) {
                  var3 = var9;
                  if (!PermissionUtils.shouldShowRequestPermissionRationale(var1, "android.permission.ACCESS_FINE_LOCATION")) {
                     var3 = true;
                  }
               }

               return var3;
            }

            if (PermissionUtils.equalsPermission(var2, "android.permission.ACTIVITY_RECOGNITION")) {
               return false;
            }

            if (PermissionUtils.equalsPermission(var2, "android.permission.ACCESS_MEDIA_LOCATION")) {
               var3 = var7;
               if (!PermissionUtils.checkSelfPermission(var1, "android.permission.READ_EXTERNAL_STORAGE")) {
                  var3 = var7;
                  if (!PermissionUtils.shouldShowRequestPermissionRationale(var1, "android.permission.READ_EXTERNAL_STORAGE")) {
                     var3 = true;
                  }
               }

               return var3;
            }
         }

         if (!AndroidVersion.isAndroid9() && PermissionUtils.equalsPermission(var2, "android.permission.ACCEPT_HANDOVER")) {
            return false;
         } else {
            if (!AndroidVersion.isAndroid8()) {
               if (PermissionUtils.equalsPermission(var2, "android.permission.ANSWER_PHONE_CALLS")) {
                  return false;
               }

               if (PermissionUtils.equalsPermission(var2, "android.permission.READ_PHONE_NUMBERS")) {
                  var3 = var11;
                  if (!PermissionUtils.checkSelfPermission(var1, "android.permission.READ_PHONE_STATE")) {
                     var3 = var11;
                     if (!PermissionUtils.shouldShowRequestPermissionRationale(var1, "android.permission.READ_PHONE_STATE")) {
                        var3 = true;
                     }
                  }

                  return var3;
               }
            }

            var3 = var5;
            if (!PermissionUtils.checkSelfPermission(var1, var2)) {
               var3 = var5;
               if (!PermissionUtils.shouldShowRequestPermissionRationale(var1, var2)) {
                  var3 = true;
               }
            }

            return var3;
         }
      }
   }
}
