package com.sensorsdata.analytics.android.sdk.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.sensorsdata.analytics.android.sdk.R;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.ScreenAutoTracker;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.SensorsDataFragmentTitle;
import com.sensorsdata.analytics.android.sdk.visual.model.ViewNode;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

public class AopUtil {
   private static LruCache<String, Object> sLruCache;
   private static ArrayList<String> sOSViewPackage = new ArrayList<String>() {
      {
         this.add("android##widget");
         this.add("android##support##v7##widget");
         this.add("android##support##design##widget");
         this.add("android##support##text##emoji##widget");
         this.add("androidx##appcompat##widget");
         this.add("androidx##emoji##widget");
         this.add("androidx##cardview##widget");
         this.add("com##google##android##material");
      }
   };

   public static void addViewPathProperties(Activity var0, View var1, JSONObject var2) {
      if (var1 != null) {
         if (var0 != null) {
            JSONException var10000;
            label104: {
               JSONObject var3 = var2;
               boolean var10001;
               if (var2 == null) {
                  try {
                     var3 = new JSONObject();
                  } catch (JSONException var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label104;
                  }
               }

               label105: {
                  try {
                     if (!SensorsDataAPI.sharedInstance().isHeatMapEnabled() && !SensorsDataAPI.sharedInstance().isVisualizedAutoTrackEnabled()) {
                        break label105;
                     }
                  } catch (JSONException var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label104;
                  }

                  try {
                     if (!SensorsDataAPI.sharedInstance().isHeatMapActivity(var0.getClass()) && !SensorsDataAPI.sharedInstance().isVisualizedAutoTrackActivity(var0.getClass())) {
                        break label105;
                     }
                  } catch (JSONException var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label104;
                  }

                  try {
                     String var15 = ViewUtil.getElementSelector(var1);
                     if (!TextUtils.isEmpty(var15)) {
                        var3.put("$element_selector", var15);
                     }
                  } catch (JSONException var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label104;
                  }
               }

               ViewNode var14;
               try {
                  var14 = ViewUtil.getViewPathAndPosition(var1);
               } catch (JSONException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label104;
               }

               if (var14 == null) {
                  return;
               }

               label71: {
                  label70: {
                     try {
                        if (TextUtils.isEmpty(var14.getViewPath())) {
                           break label71;
                        }

                        if (SensorsDataAPI.sharedInstance().isVisualizedAutoTrackEnabled() && SensorsDataAPI.sharedInstance().isVisualizedAutoTrackActivity(var0.getClass())) {
                           break label70;
                        }
                     } catch (JSONException var7) {
                        var10000 = var7;
                        var10001 = false;
                        break label104;
                     }

                     try {
                        if (!SensorsDataAPI.sharedInstance().isHeatMapEnabled() || !SensorsDataAPI.sharedInstance().isHeatMapActivity(var0.getClass())) {
                           break label71;
                        }
                     } catch (JSONException var6) {
                        var10000 = var6;
                        var10001 = false;
                        break label104;
                     }
                  }

                  try {
                     var3.put("$element_path", var14.getViewPath());
                  } catch (JSONException var5) {
                     var10000 = var5;
                     var10001 = false;
                     break label104;
                  }
               }

               try {
                  if (!TextUtils.isEmpty(var14.getViewPosition())) {
                     var3.put("$element_position", var14.getViewPosition());
                  }

                  return;
               } catch (JSONException var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            }

            JSONException var13 = var10000;
            SALog.printStackTrace(var13);
         }
      }
   }

   public static JSONObject buildTitleAndScreenName(Activity var0) {
      JSONObject var1 = new JSONObject();

      Exception var10000;
      label38: {
         boolean var10001;
         try {
            var1.put("$screen_name", var0.getClass().getCanonicalName());
            String var2 = getActivityTitle(var0);
            if (!TextUtils.isEmpty(var2)) {
               var1.put("$title", var2);
            }
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label38;
         }

         JSONObject var6;
         try {
            if (!(var0 instanceof ScreenAutoTracker)) {
               return var1;
            }

            var6 = ((ScreenAutoTracker)var0).getTrackProperties();
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
            break label38;
         }

         if (var6 == null) {
            return var1;
         }

         try {
            SensorsDataUtils.mergeJSONObject(var6, var1);
            return var1;
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      Exception var7 = var10000;
      SALog.printStackTrace(var7);
      return new JSONObject();
   }

   public static JSONObject buildTitleNoAutoTrackerProperties(Activity var0) {
      JSONObject var2 = new JSONObject();

      Exception var10000;
      label56: {
         boolean var1;
         String var3;
         boolean var10001;
         try {
            var2.put("$screen_name", var0.getClass().getCanonicalName());
            var3 = getActivityTitle(var0);
            var1 = TextUtils.isEmpty(var3);
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label56;
         }

         if (!var1) {
            try {
               var2.put("$title", var3);
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label56;
            }
         }

         JSONObject var9;
         try {
            if (!(var0 instanceof ScreenAutoTracker)) {
               return var2;
            }

            var9 = ((ScreenAutoTracker)var0).getTrackProperties();
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label56;
         }

         if (var9 == null) {
            return var2;
         }

         try {
            if (var9.has("$screen_name")) {
               var2.put("$screen_name", var9.optString("$screen_name"));
            }
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label56;
         }

         try {
            if (var9.has("$title")) {
               var2.put("$title", var9.optString("$title"));
            }

            return var2;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      Exception var10 = var10000;
      SALog.printStackTrace(var10);
      return new JSONObject();
   }

   public static Activity getActivityFromContext(Context var0, View var1) {
      Object var3 = null;
      Activity var2 = (Activity)var3;
      if (var0 != null) {
         Activity var11;
         label95: {
            Exception var10000;
            label81: {
               boolean var10001;
               try {
                  if (var0 instanceof Activity) {
                     var11 = (Activity)var0;
                     break label95;
                  }
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label81;
               }

               label82: {
                  try {
                     if (var0 instanceof ContextWrapper) {
                        break label82;
                     }
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label81;
                  }

                  var2 = (Activity)var3;
                  if (var1 == null) {
                     return var2;
                  }

                  Object var10;
                  try {
                     var10 = var1.getTag(R.id.sensors_analytics_tag_view_activity);
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label81;
                  }

                  var2 = (Activity)var3;
                  if (var10 == null) {
                     return var2;
                  }

                  var2 = (Activity)var3;

                  try {
                     if (!(var10 instanceof Activity)) {
                        return var2;
                     }

                     var11 = (Activity)var10;
                     break label95;
                  } catch (Exception var5) {
                     var10000 = var5;
                     var10001 = false;
                     break label81;
                  }
               }

               while(true) {
                  try {
                     if (var0 instanceof Activity || !(var0 instanceof ContextWrapper)) {
                        break;
                     }

                     var0 = ((ContextWrapper)var0).getBaseContext();
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label81;
                  }
               }

               var2 = (Activity)var3;

               try {
                  if (!(var0 instanceof Activity)) {
                     return var2;
                  }

                  var11 = (Activity)var0;
                  break label95;
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            }

            Exception var12 = var10000;
            SALog.printStackTrace(var12);
            var2 = (Activity)var3;
            return var2;
         }

         var2 = var11;
      }

      return var2;
   }

   public static Activity getActivityFromFragment(Object var0) {
      int var1 = VERSION.SDK_INT;
      Object var3 = null;
      Activity var2 = (Activity)var3;
      if (var1 >= 11) {
         label26: {
            boolean var10001;
            Method var4;
            try {
               var4 = var0.getClass().getMethod("getActivity");
            } catch (Exception var6) {
               var10001 = false;
               break label26;
            }

            var2 = (Activity)var3;
            if (var4 == null) {
               return var2;
            }

            try {
               var2 = (Activity)var4.invoke(var0);
               return var2;
            } catch (Exception var5) {
               var10001 = false;
            }
         }

         var2 = (Activity)var3;
      }

      return var2;
   }

   private static String getActivityTitle(Activity var0) {
      if (var0 != null) {
         boolean var10001;
         String var2;
         label73: {
            try {
               if (!TextUtils.isEmpty(var0.getTitle())) {
                  var2 = var0.getTitle().toString();
                  break label73;
               }
            } catch (Exception var9) {
               var10001 = false;
               return null;
            }

            var2 = null;
         }

         String var1 = var2;

         label79: {
            String var3;
            try {
               if (VERSION.SDK_INT < 11) {
                  break label79;
               }

               var3 = SensorsDataUtils.getToolbarTitle(var0);
            } catch (Exception var8) {
               var10001 = false;
               return null;
            }

            var1 = var2;

            try {
               if (TextUtils.isEmpty(var3)) {
                  break label79;
               }
            } catch (Exception var7) {
               var10001 = false;
               return null;
            }

            var1 = var3;
         }

         var2 = var1;

         PackageManager var11;
         try {
            if (!TextUtils.isEmpty(var1)) {
               return var2;
            }

            var11 = var0.getPackageManager();
         } catch (Exception var6) {
            var10001 = false;
            return null;
         }

         var2 = var1;
         if (var11 != null) {
            ActivityInfo var10;
            try {
               var10 = var11.getActivityInfo(var0.getComponentName(), 0);
            } catch (Exception var5) {
               var10001 = false;
               return null;
            }

            var2 = var1;

            try {
               if (!TextUtils.isEmpty(var10.loadLabel(var11))) {
                  var2 = var10.loadLabel(var11).toString();
               }
            } catch (Exception var4) {
               var10001 = false;
               return null;
            }
         }

         return var2;
      } else {
         return null;
      }
   }

   private static Class<?> getClassByName(String var0) {
      try {
         Class var2 = Class.forName(var0);
         return var2;
      } catch (ClassNotFoundException var1) {
         return null;
      }
   }

   public static String getCompoundButtonText(View param0) {
      // $FF: Couldn't be decompiled
   }

   public static Object getFragmentFromView(View var0) {
      return getFragmentFromView(var0, (Activity)null);
   }

   public static Object getFragmentFromView(View var0, Activity var1) {
      if (var0 != null) {
         Exception var10000;
         label92: {
            String var2;
            String var3;
            boolean var10001;
            try {
               var2 = (String)var0.getTag(R.id.sensors_analytics_tag_view_fragment_name);
               var3 = (String)var0.getTag(R.id.sensors_analytics_tag_view_fragment_name2);
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label92;
            }

            label84: {
               try {
                  if (TextUtils.isEmpty(var3)) {
                     break label84;
                  }
               } catch (Exception var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label92;
               }

               var2 = var3;
            }

            var3 = var2;

            label93: {
               try {
                  if (!TextUtils.isEmpty(var2)) {
                     break label93;
                  }
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label92;
               }

               Activity var4 = var1;
               if (var1 == null) {
                  try {
                     var4 = getActivityFromContext(var0.getContext(), var0);
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label92;
                  }
               }

               var3 = var2;
               if (var4 != null) {
                  Window var17;
                  try {
                     var17 = var4.getWindow();
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label92;
                  }

                  var3 = var2;
                  if (var17 != null) {
                     var3 = var2;

                     try {
                        if (var17.getDecorView().getRootView().getTag(R.id.sensors_analytics_tag_view_fragment_name) != null) {
                           var3 = traverseParentViewTag(var0);
                        }
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label92;
                     }
                  }
               }
            }

            try {
               if (TextUtils.isEmpty(var3)) {
                  return null;
               }

               if (sLruCache == null) {
                  LruCache var14 = new LruCache(10);
                  sLruCache = var14;
               }
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label92;
            }

            Object var15;
            try {
               var15 = sLruCache.get(var3);
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label92;
            }

            if (var15 != null) {
               return var15;
            }

            try {
               var15 = Class.forName(var3).newInstance();
               sLruCache.put(var3, var15);
               return var15;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
            }
         }

         Exception var16 = var10000;
         SALog.printStackTrace(var16);
      }

      return null;
   }

   public static void getScreenNameAndTitleFromFragment(JSONObject var0, Object var1, Activity var2) {
      Exception var10000;
      label153: {
         boolean var3;
         boolean var10001;
         try {
            var3 = var1 instanceof ScreenAutoTracker;
         } catch (Exception var24) {
            var10000 = var24;
            var10001 = false;
            break label153;
         }

         String var5;
         String var6;
         String var7;
         label146: {
            var5 = null;
            var7 = null;
            if (var3) {
               JSONObject var8;
               try {
                  var8 = ((ScreenAutoTracker)var1).getTrackProperties();
               } catch (Exception var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label153;
               }

               if (var8 != null) {
                  label139: {
                     try {
                        if (var8.has("$screen_name")) {
                           var6 = var8.optString("$screen_name");
                           break label139;
                        }
                     } catch (Exception var23) {
                        var10000 = var23;
                        var10001 = false;
                        break label153;
                     }

                     var6 = null;
                  }

                  try {
                     if (var8.has("$title")) {
                        var7 = var8.optString("$title");
                     }
                  } catch (Exception var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label153;
                  }

                  try {
                     SensorsDataUtils.mergeJSONObject(var8, var0);
                     break label146;
                  } catch (Exception var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label153;
                  }
               }
            }

            var6 = null;
            var7 = var5;
         }

         var5 = var7;

         label155: {
            try {
               if (!TextUtils.isEmpty(var7)) {
                  break label155;
               }
            } catch (Exception var19) {
               var10000 = var19;
               var10001 = false;
               break label153;
            }

            var5 = var7;

            SensorsDataFragmentTitle var27;
            try {
               if (!var1.getClass().isAnnotationPresent(SensorsDataFragmentTitle.class)) {
                  break label155;
               }

               var27 = (SensorsDataFragmentTitle)var1.getClass().getAnnotation(SensorsDataFragmentTitle.class);
            } catch (Exception var18) {
               var10000 = var18;
               var10001 = false;
               break label153;
            }

            var5 = var7;
            if (var27 != null) {
               try {
                  var5 = var27.title();
               } catch (Exception var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label153;
               }
            }
         }

         boolean var4;
         try {
            var4 = TextUtils.isEmpty(var5);
            var3 = TextUtils.isEmpty(var6);
         } catch (Exception var16) {
            var10000 = var16;
            var10001 = false;
            break label153;
         }

         String var9;
         String var26;
         label156: {
            if (!var4) {
               var9 = var5;
               var7 = var6;
               if (!var3) {
                  break label156;
               }
            }

            Activity var28 = var2;
            if (var2 == null) {
               try {
                  var28 = getActivityFromFragment(var1);
               } catch (Exception var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label153;
               }
            }

            var9 = var5;
            var7 = var6;
            if (var28 != null) {
               if (var4) {
                  try {
                     var5 = SensorsDataUtils.getActivityTitle(var28);
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label153;
                  }
               }

               var9 = var5;
               var7 = var6;
               if (var3) {
                  try {
                     var26 = var1.getClass().getCanonicalName();
                     var7 = String.format(Locale.CHINA, "%s|%s", var28.getClass().getCanonicalName(), var26);
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label153;
                  }

                  var9 = var5;
               }
            }
         }

         try {
            if (!TextUtils.isEmpty(var9)) {
               var0.put("$title", var9);
            }
         } catch (Exception var12) {
            var10000 = var12;
            var10001 = false;
            break label153;
         }

         var26 = var7;

         try {
            if (TextUtils.isEmpty(var7)) {
               var26 = var1.getClass().getCanonicalName();
            }
         } catch (Exception var11) {
            var10000 = var11;
            var10001 = false;
            break label153;
         }

         try {
            var0.put("$screen_name", var26);
            return;
         } catch (Exception var10) {
            var10000 = var10;
            var10001 = false;
         }
      }

      Exception var25 = var10000;
      SALog.printStackTrace(var25);
   }

   public static String getViewGroupTypeByReflect(View var0) {
      String var1 = var0.getClass().getCanonicalName();
      Class var2 = getClassByName("androidx.cardview.widget.CardView");
      if (var2 != null && var2.isInstance(var0)) {
         return getViewType(var1, "CardView");
      } else {
         var2 = getClassByName("androidx.cardview.widget.CardView");
         if (var2 != null && var2.isInstance(var0)) {
            return getViewType(var1, "CardView");
         } else {
            var2 = getClassByName("com.google.android.material.navigation.NavigationView");
            if (var2 != null && var2.isInstance(var0)) {
               return getViewType(var1, "NavigationView");
            } else {
               var2 = getClassByName("com.google.android.material.navigation.NavigationView");
               return var2 != null && var2.isInstance(var0) ? getViewType(var1, "NavigationView") : var1;
            }
         }
      }
   }

   public static String getViewId(View var0) {
      String var1 = null;

      String var6;
      label40: {
         String var2;
         try {
            var2 = (String)var0.getTag(R.id.sensors_analytics_tag_view_id);
         } catch (Exception var5) {
            var6 = var1;
            break label40;
         }

         var1 = var2;

         label41: {
            boolean var10001;
            try {
               if (!TextUtils.isEmpty(var2)) {
                  return var1;
               }
            } catch (Exception var4) {
               var10001 = false;
               break label41;
            }

            var1 = var2;

            try {
               if (var0.getId() != -1) {
                  var1 = var0.getContext().getResources().getResourceEntryName(var0.getId());
               }

               return var1;
            } catch (Exception var3) {
               var10001 = false;
            }
         }

         var6 = var2;
      }

      var1 = var6;
      return var1;
   }

   public static String getViewText(View var0) {
      if (var0 instanceof EditText) {
         return "";
      } else {
         Object var3 = null;

         Class var1;
         try {
            var1 = Class.forName("androidx.appcompat.widget.SwitchCompat");
         } catch (Exception var5) {
            var1 = null;
         }

         Class var2 = var1;
         if (var1 == null) {
            try {
               var2 = Class.forName("androidx.appcompat.widget.SwitchCompat");
            } catch (Exception var4) {
               var2 = var1;
            }
         }

         Exception var10000;
         label182: {
            boolean var10001;
            Object var25;
            label183: {
               try {
                  if (var0 instanceof CheckBox) {
                     var25 = ((CheckBox)var0).getText();
                     break label183;
                  }
               } catch (Exception var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label182;
               }

               Method var24;
               label192: {
                  if (var2 != null) {
                     label191: {
                        try {
                           if (!var2.isInstance(var0)) {
                              break label191;
                           }

                           if (((CompoundButton)var0).isChecked()) {
                              var24 = var0.getClass().getMethod("getTextOn");
                              break label192;
                           }
                        } catch (Exception var21) {
                           var10000 = var21;
                           var10001 = false;
                           break label182;
                        }

                        try {
                           var24 = var0.getClass().getMethod("getTextOff");
                           break label192;
                        } catch (Exception var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label182;
                        }
                     }
                  }

                  try {
                     if (var0 instanceof RadioButton) {
                        var25 = ((RadioButton)var0).getText();
                        break label183;
                     }
                  } catch (Exception var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label182;
                  }

                  label154: {
                     ToggleButton var26;
                     try {
                        if (!(var0 instanceof ToggleButton)) {
                           break label154;
                        }

                        var26 = (ToggleButton)var0;
                        if (var26.isChecked()) {
                           var25 = var26.getTextOn();
                           break label183;
                        }
                     } catch (Exception var20) {
                        var10000 = var20;
                        var10001 = false;
                        break label182;
                     }

                     try {
                        var25 = var26.getTextOff();
                        break label183;
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label182;
                     }
                  }

                  try {
                     if (var0 instanceof Button) {
                        var25 = ((Button)var0).getText();
                        break label183;
                     }
                  } catch (Exception var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label182;
                  }

                  try {
                     if (var0 instanceof CheckedTextView) {
                        var25 = ((CheckedTextView)var0).getText();
                        break label183;
                     }
                  } catch (Exception var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label182;
                  }

                  try {
                     if (var0 instanceof TextView) {
                        var25 = ((TextView)var0).getText();
                        break label183;
                     }
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label182;
                  }

                  ImageView var27;
                  label136: {
                     try {
                        if (var0 instanceof ImageView) {
                           var27 = (ImageView)var0;
                           break label136;
                        }
                     } catch (Exception var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label182;
                     }

                     try {
                        var25 = var0.getContentDescription();
                        break label183;
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label182;
                     }
                  }

                  var25 = var3;

                  try {
                     if (!TextUtils.isEmpty(var27.getContentDescription())) {
                        var25 = var27.getContentDescription().toString();
                     }
                     break label183;
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label182;
                  }
               }

               try {
                  var25 = (String)var24.invoke(var0);
               } catch (Exception var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label182;
               }
            }

            Object var28 = var25;

            label188: {
               try {
                  if (!TextUtils.isEmpty((CharSequence)var25)) {
                     break label188;
                  }
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label182;
               }

               var28 = var25;

               try {
                  if (var0 instanceof TextView) {
                     var28 = ((TextView)var0).getHint();
                  }
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label182;
               }
            }

            try {
               if (!TextUtils.isEmpty((CharSequence)var28)) {
                  String var23 = ((CharSequence)var28).toString();
                  return var23;
               }

               return "";
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
            }
         }

         Exception var22 = var10000;
         SALog.printStackTrace(var22);
         return "";
      }
   }

   public static String getViewType(String var0, String var1) {
      if (TextUtils.isEmpty(var0)) {
         return var1;
      } else if (TextUtils.isEmpty(var1)) {
         return var0;
      } else {
         return isOSViewByPackage(var0) ? var1 : var0;
      }
   }

   public static String getViewTypeByReflect(View var0) {
      String var1 = var0.getClass().getCanonicalName();
      Class var2 = getClassByName("android.widget.Switch");
      if (var2 != null && var2.isInstance(var0)) {
         return getViewType(var1, "Switch");
      } else {
         var2 = getClassByName("androidx.appcompat.widget.SwitchCompat");
         if (var2 != null && var2.isInstance(var0)) {
            return getViewType(var1, "SwitchCompat");
         } else {
            var2 = getClassByName("androidx.appcompat.widget.SwitchCompat");
            return var2 != null && var2.isInstance(var0) ? getViewType(var1, "SwitchCompat") : var1;
         }
      }
   }

   public static boolean injectClickInfo(View var0, JSONObject var1, boolean var2) {
      if (var0 != null && var1 != null) {
         JSONException var10000;
         label95: {
            boolean var10001;
            try {
               if (!ViewUtil.isTrackEvent(var0, var2)) {
                  return false;
               }
            } catch (JSONException var16) {
               var10000 = var16;
               var10001 = false;
               break label95;
            }

            JSONObject var3;
            Activity var19;
            try {
               Context var4 = var0.getContext();
               var3 = new JSONObject();
               var19 = getActivityFromContext(var4, var0);
               addViewPathProperties(var19, var0, var3);
               String var5 = getViewId(var0);
               if (!TextUtils.isEmpty(var5)) {
                  var3.put("$element_id", var5);
               }
            } catch (JSONException var15) {
               var10000 = var15;
               var10001 = false;
               break label95;
            }

            ViewNode var20;
            try {
               var20 = ViewUtil.getViewContentAndType(var0);
               String var6 = var20.getViewContent();
               if (!TextUtils.isEmpty(var6)) {
                  var3.put("$element_content", var6);
               }
            } catch (JSONException var14) {
               var10000 = var14;
               var10001 = false;
               break label95;
            }

            try {
               var3.put("$element_type", var20.getViewType());
            } catch (JSONException var13) {
               var10000 = var13;
               var10001 = false;
               break label95;
            }

            if (var19 != null) {
               try {
                  SensorsDataUtils.mergeJSONObject(buildTitleAndScreenName(var19), var3);
               } catch (JSONException var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label95;
               }
            }

            Object var21;
            try {
               var21 = getFragmentFromView(var0, var19);
            } catch (JSONException var11) {
               var10000 = var11;
               var10001 = false;
               break label95;
            }

            if (var21 != null) {
               try {
                  getScreenNameAndTitleFromFragment(var3, var21, var19);
               } catch (JSONException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label95;
               }
            }

            JSONObject var17;
            try {
               var17 = (JSONObject)var0.getTag(R.id.sensors_analytics_tag_view_properties);
            } catch (JSONException var9) {
               var10000 = var9;
               var10001 = false;
               break label95;
            }

            if (var17 != null) {
               try {
                  mergeJSONObject(var17, var3);
               } catch (JSONException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label95;
               }
            }

            try {
               JSONUtils.mergeDistinctProperty(var3, var1);
               return true;
            } catch (JSONException var7) {
               var10000 = var7;
               var10001 = false;
            }
         }

         JSONException var18 = var10000;
         SALog.printStackTrace(var18);
      }

      return false;
   }

   private static boolean isOSViewByPackage(String var0) {
      if (TextUtils.isEmpty(var0)) {
         return false;
      } else {
         String var1 = var0.replace(".", "##");
         Iterator var2 = sOSViewPackage.iterator();

         do {
            if (!var2.hasNext()) {
               return false;
            }
         } while(!var1.startsWith((String)var2.next()));

         return true;
      }
   }

   public static boolean isViewIgnored(View var0) {
      if (var0 == null) {
         return true;
      } else {
         Exception var10000;
         label45: {
            boolean var10001;
            List var2;
            try {
               var2 = SensorsDataAPI.sharedInstance().getIgnoredViewTypeList();
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label45;
            }

            if (var2 != null) {
               Iterator var8;
               try {
                  var8 = var2.iterator();
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
                  break label45;
               }

               try {
                  while(var8.hasNext()) {
                     if (((Class)var8.next()).isAssignableFrom(var0.getClass())) {
                        return true;
                     }
                  }
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label45;
               }
            }

            try {
               boolean var1 = "1".equals(var0.getTag(R.id.sensors_analytics_tag_view_ignored));
               return var1;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
            }
         }

         Exception var7 = var10000;
         SALog.printStackTrace(var7);
         return true;
      }
   }

   public static boolean isViewIgnored(Class var0) {
      if (var0 == null) {
         return true;
      } else {
         boolean var10001;
         label35: {
            Iterator var6;
            try {
               List var2 = SensorsDataAPI.sharedInstance().getIgnoredViewTypeList();
               if (var2.isEmpty()) {
                  break label35;
               }

               var6 = var2.iterator();
            } catch (Exception var5) {
               var10001 = false;
               return true;
            }

            while(true) {
               boolean var1;
               try {
                  if (!var6.hasNext()) {
                     break;
                  }

                  var1 = ((Class)var6.next()).isAssignableFrom(var0);
               } catch (Exception var4) {
                  var10001 = false;
                  return true;
               }

               if (var1) {
                  return true;
               }
            }
         }

         try {
            return false;
         } catch (Exception var3) {
            var10001 = false;
            return true;
         }
      }
   }

   public static void mergeJSONObject(JSONObject param0, JSONObject param1) {
      // $FF: Couldn't be decompiled
   }

   private static String traverseParentViewTag(View param0) {
      // $FF: Couldn't be decompiled
   }

   public static String traverseView(StringBuilder var0, ViewGroup var1) {
      StringBuilder var5;
      Exception var10000;
      String var21;
      label139: {
         StringBuilder var4 = var0;
         boolean var10001;
         if (var0 == null) {
            var5 = var0;

            try {
               var4 = new StringBuilder;
            } catch (Exception var19) {
               var10000 = var19;
               var10001 = false;
               break label139;
            }

            var5 = var0;

            try {
               var4.<init>();
            } catch (Exception var18) {
               var10000 = var18;
               var10001 = false;
               break label139;
            }
         }

         if (var1 == null) {
            var5 = var4;

            try {
               return var4.toString();
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
            }
         } else {
            label143: {
               var5 = var4;

               int var3;
               try {
                  var3 = var1.getChildCount();
               } catch (Exception var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label143;
               }

               for(int var2 = 0; var2 < var3; ++var2) {
                  var5 = var4;

                  View var20;
                  try {
                     var20 = var1.getChildAt(var2);
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label143;
                  }

                  var5 = var4;

                  try {
                     if (var20.getVisibility() != 0) {
                        continue;
                     }
                  } catch (Exception var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label143;
                  }

                  var5 = var4;

                  label146: {
                     try {
                        if (!(var20 instanceof ViewGroup)) {
                           break label146;
                        }
                     } catch (Exception var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label143;
                     }

                     var5 = var4;

                     try {
                        traverseView(var4, (ViewGroup)var20);
                        continue;
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label143;
                     }
                  }

                  var5 = var4;

                  try {
                     if (isViewIgnored(var20)) {
                        continue;
                     }
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label143;
                  }

                  var5 = var4;

                  try {
                     var21 = getViewText(var20);
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label143;
                  }

                  var5 = var4;

                  try {
                     if (TextUtils.isEmpty(var21)) {
                        continue;
                     }
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label143;
                  }

                  var5 = var4;

                  try {
                     var4.append(var21);
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label143;
                  }

                  var5 = var4;

                  try {
                     var4.append("-");
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label143;
                  }
               }

               var5 = var4;

               try {
                  var21 = var4.toString();
                  return var21;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            }
         }
      }

      Exception var22 = var10000;
      SALog.printStackTrace(var22);
      if (var5 != null) {
         var21 = var5.toString();
      } else {
         var21 = "";
      }

      return var21;
   }
}
