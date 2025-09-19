package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import com.google.android.gms.base.R;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;

public final class ConnectionErrorMessages {
   private static final SimpleArrayMap<String, String> zaog = new SimpleArrayMap();

   private ConnectionErrorMessages() {
   }

   public static String getAppName(Context var0) {
      String var1 = var0.getPackageName();

      try {
         String var2 = Wrappers.packageManager(var0).getApplicationLabel(var1).toString();
         return var2;
      } catch (NullPointerException | PackageManager.NameNotFoundException var3) {
         String var4 = var0.getApplicationInfo().name;
         return TextUtils.isEmpty(var4) ? var1 : var4;
      }
   }

   public static String getDefaultNotificationChannelName(Context var0) {
      return var0.getResources().getString(R.string.common_google_play_services_notification_channel_name);
   }

   public static String getErrorDialogButtonMessage(Context var0, int var1) {
      Resources var2 = var0.getResources();
      if (var1 != 1) {
         if (var1 != 2) {
            return var1 != 3 ? var2.getString(17039370) : var2.getString(R.string.common_google_play_services_enable_button);
         } else {
            return var2.getString(R.string.common_google_play_services_update_button);
         }
      } else {
         return var2.getString(R.string.common_google_play_services_install_button);
      }
   }

   public static String getErrorMessage(Context var0, int var1) {
      Resources var2 = var0.getResources();
      String var3 = getAppName(var0);
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 5) {
                  if (var1 != 7) {
                     if (var1 != 9) {
                        if (var1 != 20) {
                           switch (var1) {
                              case 16:
                                 return zaa(var0, "common_google_play_services_api_unavailable_text", var3);
                              case 17:
                                 return zaa(var0, "common_google_play_services_sign_in_failed_text", var3);
                              case 18:
                                 return var2.getString(R.string.common_google_play_services_updating_text, new Object[]{var3});
                              default:
                                 return var2.getString(com.google.android.gms.common.R.string.common_google_play_services_unknown_issue, new Object[]{var3});
                           }
                        } else {
                           return zaa(var0, "common_google_play_services_restricted_profile_text", var3);
                        }
                     } else {
                        return var2.getString(R.string.common_google_play_services_unsupported_text, new Object[]{var3});
                     }
                  } else {
                     return zaa(var0, "common_google_play_services_network_error_text", var3);
                  }
               } else {
                  return zaa(var0, "common_google_play_services_invalid_account_text", var3);
               }
            } else {
               return var2.getString(R.string.common_google_play_services_enable_text, new Object[]{var3});
            }
         } else {
            return DeviceProperties.isWearableWithoutPlayStore(var0) ? var2.getString(R.string.common_google_play_services_wear_update_text) : var2.getString(R.string.common_google_play_services_update_text, new Object[]{var3});
         }
      } else {
         return var2.getString(R.string.common_google_play_services_install_text, new Object[]{var3});
      }
   }

   public static String getErrorNotificationMessage(Context var0, int var1) {
      return var1 == 6 ? zaa(var0, "common_google_play_services_resolution_required_text", getAppName(var0)) : getErrorMessage(var0, var1);
   }

   public static String getErrorNotificationTitle(Context var0, int var1) {
      String var2;
      if (var1 == 6) {
         var2 = zaa(var0, "common_google_play_services_resolution_required_title");
      } else {
         var2 = getErrorTitle(var0, var1);
      }

      String var3 = var2;
      if (var2 == null) {
         var3 = var0.getResources().getString(R.string.common_google_play_services_notification_ticker);
      }

      return var3;
   }

   public static String getErrorTitle(Context var0, int var1) {
      Resources var2 = var0.getResources();
      switch (var1) {
         case 1:
            return var2.getString(R.string.common_google_play_services_install_title);
         case 2:
            return var2.getString(R.string.common_google_play_services_update_title);
         case 3:
            return var2.getString(R.string.common_google_play_services_enable_title);
         case 4:
         case 6:
         case 18:
            return null;
         case 5:
            Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
            return zaa(var0, "common_google_play_services_invalid_account_title");
         case 7:
            Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
            return zaa(var0, "common_google_play_services_network_error_title");
         case 8:
            Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
            return null;
         case 9:
            Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
            return null;
         case 10:
            Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
            return null;
         case 11:
            Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
            return null;
         case 12:
         case 13:
         case 14:
         case 15:
         case 19:
         default:
            StringBuilder var3 = new StringBuilder(33);
            var3.append("Unexpected error code ");
            var3.append(var1);
            Log.e("GoogleApiAvailability", var3.toString());
            return null;
         case 16:
            Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
            return null;
         case 17:
            Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
            return zaa(var0, "common_google_play_services_sign_in_failed_title");
         case 20:
            Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
            return zaa(var0, "common_google_play_services_restricted_profile_title");
      }
   }

   private static String zaa(Context var0, String var1) {
      SimpleArrayMap var3 = zaog;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label1368: {
         String var4;
         try {
            var4 = (String)var3.get(var1);
         } catch (Throwable var186) {
            var10000 = var186;
            var10001 = false;
            break label1368;
         }

         if (var4 != null) {
            label1324:
            try {
               return var4;
            } catch (Throwable var175) {
               var10000 = var175;
               var10001 = false;
               break label1324;
            }
         } else {
            label1364: {
               Resources var187;
               try {
                  var187 = GooglePlayServicesUtil.getRemoteResource(var0);
               } catch (Throwable var185) {
                  var10000 = var185;
                  var10001 = false;
                  break label1364;
               }

               if (var187 == null) {
                  label1326:
                  try {
                     return null;
                  } catch (Throwable var176) {
                     var10000 = var176;
                     var10001 = false;
                     break label1326;
                  }
               } else {
                  label1360: {
                     int var2;
                     try {
                        var2 = var187.getIdentifier(var1, "string", "com.google.android.gms");
                     } catch (Throwable var184) {
                        var10000 = var184;
                        var10001 = false;
                        break label1360;
                     }

                     String var188;
                     if (var2 == 0) {
                        label1338: {
                           label1373: {
                              try {
                                 var188 = String.valueOf(var1);
                                 if (var188.length() != 0) {
                                    var188 = "Missing resource: ".concat(var188);
                                    break label1373;
                                 }
                              } catch (Throwable var179) {
                                 var10000 = var179;
                                 var10001 = false;
                                 break label1338;
                              }

                              try {
                                 var188 = new String("Missing resource: ");
                              } catch (Throwable var178) {
                                 var10000 = var178;
                                 var10001 = false;
                                 break label1338;
                              }
                           }

                           label1328:
                           try {
                              Log.w("GoogleApiAvailability", var188);
                              return null;
                           } catch (Throwable var177) {
                              var10000 = var177;
                              var10001 = false;
                              break label1328;
                           }
                        }
                     } else {
                        label1356: {
                           label1355: {
                              label1374: {
                                 try {
                                    var188 = var187.getString(var2);
                                    if (!TextUtils.isEmpty(var188)) {
                                       break label1374;
                                    }

                                    var188 = String.valueOf(var1);
                                    if (var188.length() != 0) {
                                       var188 = "Got empty resource: ".concat(var188);
                                       break label1355;
                                    }
                                 } catch (Throwable var183) {
                                    var10000 = var183;
                                    var10001 = false;
                                    break label1356;
                                 }

                                 try {
                                    var188 = new String("Got empty resource: ");
                                    break label1355;
                                 } catch (Throwable var182) {
                                    var10000 = var182;
                                    var10001 = false;
                                    break label1356;
                                 }
                              }

                              try {
                                 var3.put(var1, var188);
                                 return var188;
                              } catch (Throwable var181) {
                                 var10000 = var181;
                                 var10001 = false;
                                 break label1356;
                              }
                           }

                           label1340:
                           try {
                              Log.w("GoogleApiAvailability", var188);
                              return null;
                           } catch (Throwable var180) {
                              var10000 = var180;
                              var10001 = false;
                              break label1340;
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      while(true) {
         Throwable var189 = var10000;

         try {
            throw var189;
         } catch (Throwable var174) {
            var10000 = var174;
            var10001 = false;
            continue;
         }
      }
   }

   private static String zaa(Context var0, String var1, String var2) {
      Resources var3 = var0.getResources();
      var1 = zaa(var0, var1);
      String var4 = var1;
      if (var1 == null) {
         var4 = var3.getString(com.google.android.gms.common.R.string.common_google_play_services_unknown_issue);
      }

      return String.format(var3.getConfiguration().locale, var4, var2);
   }
}
