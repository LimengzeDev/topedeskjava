package com.sensorsdata.analytics.android.sdk.util;

import android.app.Activity;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.TabHost;
import com.sensorsdata.analytics.android.sdk.AppStateManager;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class WindowHelper {
   private static boolean sArrayListWindowViews;
   private static final String sCustomWindowPrefix = "/CustomWindow";
   private static final String sDialogWindowPrefix = "/DialogWindow";
   private static boolean sIsInitialized;
   private static Method sItemViewGetDataMethod;
   private static Class<?> sListMenuItemViewClazz;
   private static final String sMainWindowPrefix = "/MainWindow";
   private static Class sPhoneWindowClazz;
   private static Class sPopupWindowClazz;
   private static final String sPopupWindowPrefix = "/PopupWindow";
   private static boolean sViewArrayWindowViews;
   private static Comparator<View> sViewSizeComparator = new Comparator<View>() {
      public int compare(View var1, View var2) {
         int var4 = var1.hashCode();
         int var3 = var2.hashCode();
         int var5 = AppStateManager.getInstance().getCurrentRootWindowsHashCode();
         if (var4 == var5) {
            return -1;
         } else {
            if (var3 == var5) {
               var3 = 1;
            } else {
               var3 = var2.getWidth() * var2.getHeight() - var1.getWidth() * var1.getHeight();
            }

            return var3;
         }
      }
   };
   private static Object sWindowManger;
   private static Field viewsField;

   private static View[] filterNullAndDismissToastView(View[] var0) {
      ArrayList var3 = new ArrayList(var0.length);
      System.currentTimeMillis();
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         View var4 = var0[var1];
         if (var4 != null) {
            var3.add(var4);
         }
      }

      var0 = new View[var3.size()];
      var3.toArray(var0);
      return var0;
   }

   private static View findMenuItemView(View var0, MenuItem var1) throws InvocationTargetException, IllegalAccessException {
      View var4;
      if (ViewUtil.instanceOfActionMenuItem(var1) && var1.getItemId() == 16908332 && ViewUtil.instanceOfToolbar(var0.getParent()) && var0 instanceof ImageButton) {
         ViewParent var3 = var0.getParent();
         var4 = (View)ReflectUtil.findField((String[])(new String[]{"androidx.appcompat.widget.Toolbar", "androidx.appcompat.widget.Toolbar", "android.widget.Toolbar"}), var3, "mNavButtonView");
         if (var4 != null && var4 == var0) {
            return var0;
         }
      }

      if (getMenuItemData(var0) == var1) {
         return var0;
      } else {
         if (var0 instanceof ViewGroup) {
            int var2 = 0;

            while(true) {
               ViewGroup var5 = (ViewGroup)var0;
               if (var2 >= var5.getChildCount()) {
                  break;
               }

               var4 = findMenuItemView(var5.getChildAt(var2), var1);
               if (var4 != null) {
                  return var4;
               }

               ++var2;
            }
         }

         return null;
      }
   }

   private static View findTabView(View var0, String var1) {
      boolean var3 = TextUtils.equals(var1, getTabHostTag(var0));
      int var2 = 0;
      if (var3) {
         return (View)ReflectUtil.callMethod(var0, "getCurrentTabView");
      } else {
         if (var0 instanceof ViewGroup) {
            while(true) {
               ViewGroup var4 = (ViewGroup)var0;
               if (var2 >= var4.getChildCount()) {
                  break;
               }

               View var5 = findTabView(var4.getChildAt(var2), var1);
               if (var5 != null) {
                  return var5;
               }

               ++var2;
            }
         }

         return null;
      }
   }

   public static View getClickView(MenuItem var0) {
      if (var0 == null) {
         return null;
      } else {
         init();
         View[] var4 = getWindowViews();

         boolean var10001;
         int var3;
         try {
            var3 = var4.length;
         } catch (IllegalAccessException | Exception | InvocationTargetException var9) {
            var10001 = false;
            return null;
         }

         byte var2 = 0;

         int var1;
         View var5;
         for(var1 = 0; var1 < var3; ++var1) {
            var5 = var4[var1];

            try {
               if (var5.getClass() != sPopupWindowClazz) {
                  continue;
               }

               var5 = findMenuItemView(var5, var0);
            } catch (IllegalAccessException | Exception | InvocationTargetException var8) {
               var10001 = false;
               return null;
            }

            if (var5 != null) {
               return var5;
            }
         }

         try {
            var3 = var4.length;
         } catch (IllegalAccessException | Exception | InvocationTargetException var7) {
            var10001 = false;
            return null;
         }

         for(var1 = var2; var1 < var3; ++var1) {
            var5 = var4[var1];

            try {
               if (var5.getClass() == sPopupWindowClazz) {
                  continue;
               }

               var5 = findMenuItemView(var5, var0);
            } catch (IllegalAccessException | Exception | InvocationTargetException var6) {
               var10001 = false;
               break;
            }

            if (var5 != null) {
               return var5;
            }
         }

         return null;
      }
   }

   public static View getClickView(String var0) {
      if (TextUtils.isEmpty(var0)) {
         return null;
      } else {
         init();
         View[] var2 = getWindowViews();
         int var1 = 0;

         while(true) {
            label44: {
               boolean var10001;
               try {
                  if (var1 >= var2.length) {
                     break;
                  }
               } catch (Exception var5) {
                  var10001 = false;
                  break;
               }

               View var3 = var2[var1];

               try {
                  if (var3.getClass() == sPopupWindowClazz) {
                     break label44;
                  }

                  var3 = findTabView(var3, var0);
               } catch (Exception var4) {
                  var10001 = false;
                  break;
               }

               if (var3 != null) {
                  return var3;
               }
            }

            ++var1;
         }

         return null;
      }
   }

   public static String getMainWindowPrefix() {
      return "/MainWindow";
   }

   private static Object getMenuItemData(View var0) throws InvocationTargetException, IllegalAccessException {
      if (var0.getClass() == sListMenuItemViewClazz) {
         return sItemViewGetDataMethod.invoke(var0);
      } else {
         return !ViewUtil.instanceOfAndroidXListMenuItemView(var0) && !ViewUtil.instanceOfSupportListMenuItemView(var0) && !ViewUtil.instanceOfBottomNavigationItemView(var0) ? null : ViewUtil.getItemData(var0);
      }
   }

   public static View[] getSortedWindowViews() {
      View[] var1 = getWindowViews();
      View[] var0 = var1;
      if (var1.length > 1) {
         var0 = (View[])Arrays.copyOf(var1, var1.length);
         Arrays.sort(var0, sViewSizeComparator);
      }

      return var0;
   }

   private static String getSubWindowPrefix(View var0) {
      ViewGroup.LayoutParams var2 = var0.getLayoutParams();
      if (var2 != null && var2 instanceof WindowManager.LayoutParams) {
         int var1 = ((WindowManager.LayoutParams)var2).type;
         if (var1 == 1) {
            return "/MainWindow";
         }

         if (var1 < 99 && var0.getClass() == sPhoneWindowClazz) {
            return "/DialogWindow";
         }

         if (var1 < 1999 && var0.getClass() == sPopupWindowClazz) {
            return "/PopupWindow";
         }

         if (var1 < 2999) {
            return "/CustomWindow";
         }
      }

      Class var3 = var0.getClass();
      if (var3 == sPhoneWindowClazz) {
         return "/DialogWindow";
      } else {
         return var3 == sPopupWindowClazz ? "/PopupWindow" : "/CustomWindow";
      }
   }

   private static String getTabHostTag(View var0) {
      return var0 instanceof TabHost ? (String)ReflectUtil.callMethod(var0, "getCurrentTabTag") : null;
   }

   public static String getWindowPrefix(View var0) {
      return var0.hashCode() == AppStateManager.getInstance().getCurrentRootWindowsHashCode() ? getMainWindowPrefix() : getSubWindowPrefix(var0);
   }

   private static View[] getWindowViews() {
      View[] var1 = new View[0];
      Object var2 = sWindowManger;
      if (var2 == null) {
         Activity var4 = AppStateManager.getInstance().getForegroundActivity();
         if (var4 != null) {
            var1 = new View[]{var4.getWindow().getDecorView()};
         }

         return var1;
      } else {
         View[] var0 = null;

         try {
            if (sArrayListWindowViews) {
               var0 = (View[])((ArrayList)viewsField.get(var2)).toArray(var1);
            } else if (sViewArrayWindowViews) {
               var0 = (View[])viewsField.get(var2);
            }
         } catch (Exception var3) {
            return filterNullAndDismissToastView(var1);
         }

         if (var0 != null) {
            var1 = var0;
         }

         return filterNullAndDismissToastView(var1);
      }
   }

   public static void init() {
      if (!sIsInitialized) {
         String var1;
         if (VERSION.SDK_INT >= 17) {
            var1 = "android.view.WindowManagerGlobal";
         } else {
            var1 = "android.view.WindowManagerImpl";
         }

         boolean var10001;
         label126: {
            Class var2;
            label116: {
               label125: {
                  try {
                     var2 = Class.forName(var1);
                     if (VERSION.SDK_INT >= 17) {
                        break label125;
                     }
                  } catch (IllegalAccessException | ClassNotFoundException | NoSuchFieldException var14) {
                     var10001 = false;
                     break label126;
                  }

                  label110: {
                     try {
                        if (VERSION.SDK_INT >= 13) {
                           break label110;
                        }
                     } catch (IllegalAccessException | ClassNotFoundException | NoSuchFieldException var13) {
                        var10001 = false;
                        break label126;
                     }

                     var1 = "mWindowManager";
                     break label116;
                  }

                  var1 = "sWindowManager";
                  break label116;
               }

               var1 = "sDefaultWindowManager";
            }

            Field var15;
            label101: {
               try {
                  viewsField = var2.getDeclaredField("mViews");
                  var15 = var2.getDeclaredField(var1);
                  viewsField.setAccessible(true);
                  if (viewsField.getType() == ArrayList.class) {
                     sArrayListWindowViews = true;
                     break label101;
                  }
               } catch (IllegalAccessException | ClassNotFoundException | NoSuchFieldException var12) {
                  var10001 = false;
                  break label126;
               }

               try {
                  if (viewsField.getType() == View[].class) {
                     sViewArrayWindowViews = true;
                  }
               } catch (IllegalAccessException | ClassNotFoundException | NoSuchFieldException var11) {
                  var10001 = false;
                  break label126;
               }
            }

            try {
               var15.setAccessible(true);
               sWindowManger = var15.get((Object)null);
            } catch (IllegalAccessException | ClassNotFoundException | NoSuchFieldException var10) {
               var10001 = false;
            }
         }

         try {
            sListMenuItemViewClazz = Class.forName("com.android.internal.view.menu.ListMenuItemView");
            sItemViewGetDataMethod = Class.forName("com.android.internal.view.menu.MenuView$ItemView").getDeclaredMethod("getItemData");
         } catch (NoSuchMethodException | ClassNotFoundException var3) {
         }

         label86: {
            int var0;
            try {
               var0 = VERSION.SDK_INT;
            } catch (ClassNotFoundException var9) {
               var10001 = false;
               break label86;
            }

            if (var0 >= 23) {
               try {
                  sPhoneWindowClazz = Class.forName("com.android.internal.policy.PhoneWindow$DecorView");
               } catch (ClassNotFoundException var7) {
                  try {
                     sPhoneWindowClazz = Class.forName("com.android.internal.policy.DecorView");
                  } catch (ClassNotFoundException var6) {
                     var10001 = false;
                  }
               }
            } else {
               try {
                  sPhoneWindowClazz = Class.forName("com.android.internal.policy.impl.PhoneWindow$DecorView");
               } catch (ClassNotFoundException var8) {
                  var10001 = false;
               }
            }
         }

         label72: {
            try {
               if (VERSION.SDK_INT >= 23) {
                  sPopupWindowClazz = Class.forName("android.widget.PopupWindow$PopupDecorView");
                  break label72;
               }
            } catch (ClassNotFoundException var5) {
               var10001 = false;
               break label72;
            }

            try {
               sPopupWindowClazz = Class.forName("android.widget.PopupWindow$PopupViewContainer");
            } catch (ClassNotFoundException var4) {
               var10001 = false;
            }
         }

         sIsInitialized = true;
      }

   }

   public static boolean isDecorView(Class var0) {
      if (!sIsInitialized) {
         init();
      }

      boolean var1;
      if (var0 != sPhoneWindowClazz && var0 != sPopupWindowClazz) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isDialogOrPopupWindow(View var0) {
      String var2 = getSubWindowPrefix(var0);
      boolean var1;
      if (!TextUtils.equals("/DialogWindow", var2) && !TextUtils.equals("/PopupWindow", var2)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isMainWindow(View var0) {
      ViewGroup.LayoutParams var4 = var0.getLayoutParams();
      boolean var3 = var4 instanceof WindowManager.LayoutParams;
      boolean var2 = false;
      boolean var1 = var2;
      if (var3) {
         var1 = var2;
         if (((WindowManager.LayoutParams)var4).type == 1) {
            var1 = true;
         }
      }

      return var1;
   }
}
