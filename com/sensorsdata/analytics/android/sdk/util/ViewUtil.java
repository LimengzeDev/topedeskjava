package com.sensorsdata.analytics.android.sdk.util;

import android.graphics.Rect;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.sensorsdata.analytics.android.sdk.AppStateManager;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.visual.model.ViewNode;
import com.sensorsdata.analytics.android.sdk.visual.util.VisualUtil;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class ViewUtil {
   private static LruCache<Class, String> sClassNameCache;
   private static boolean sHaveCustomRecyclerView;
   private static boolean sHaveRecyclerView = haveRecyclerView();
   private static Class sRecyclerViewClass;
   private static Method sRecyclerViewGetChildAdapterPositionMethod;
   private static SparseArray sViewCache;

   private static void checkAndInvalidate(View var0) {
      if (var0.getLayerType() != 0) {
         var0.invalidate();
      }

   }

   private static void checkCustomRecyclerView(Class<?> var0, String var1) {
      if (!sHaveRecyclerView && !sHaveCustomRecyclerView && var1 != null && var1.contains("RecyclerView")) {
         try {
            if (findRecyclerInSuper(var0) != null && sRecyclerViewGetChildAdapterPositionMethod != null) {
               sRecyclerViewClass = var0;
               sHaveCustomRecyclerView = true;
            }
         } catch (Exception var2) {
         }
      }

   }

   public static void clear() {
      SparseArray var0 = sViewCache;
      if (var0 != null) {
         var0.clear();
      }

   }

   private static Class<?> findRecyclerInSuper(Class<?> var0) {
      while(var0 != null && !var0.equals(ViewGroup.class)) {
         try {
            sRecyclerViewGetChildAdapterPositionMethod = var0.getDeclaredMethod("getChildAdapterPosition", View.class);
         } catch (NoSuchMethodException var3) {
         }

         if (sRecyclerViewGetChildAdapterPositionMethod == null) {
            try {
               sRecyclerViewGetChildAdapterPositionMethod = var0.getDeclaredMethod("getChildPosition", View.class);
            } catch (NoSuchMethodException var2) {
            }
         }

         if (sRecyclerViewGetChildAdapterPositionMethod != null) {
            return var0;
         }

         var0 = var0.getSuperclass();
      }

      return null;
   }

   private static String getCanonicalName(Class param0) {
      // $FF: Couldn't be decompiled
   }

   private static int getChildAdapterPositionInRecyclerView(View var0, ViewGroup var1) {
      if (instanceOfRecyclerView(var1)) {
         try {
            sRecyclerViewGetChildAdapterPositionMethod = var1.getClass().getDeclaredMethod("getChildAdapterPosition", View.class);
         } catch (NoSuchMethodException var5) {
         }

         if (sRecyclerViewGetChildAdapterPositionMethod == null) {
            try {
               sRecyclerViewGetChildAdapterPositionMethod = var1.getClass().getDeclaredMethod("getChildPosition", View.class);
            } catch (NoSuchMethodException var4) {
            }
         }

         boolean var10001;
         Method var3;
         try {
            var3 = sRecyclerViewGetChildAdapterPositionMethod;
         } catch (InvocationTargetException | IllegalAccessException var8) {
            var10001 = false;
            return -1;
         }

         if (var3 != null) {
            Object var9;
            try {
               var9 = var3.invoke(var1, var0);
            } catch (InvocationTargetException | IllegalAccessException var7) {
               var10001 = false;
               return -1;
            }

            if (var9 != null) {
               try {
                  int var2 = (Integer)var9;
                  return var2;
               } catch (InvocationTargetException | IllegalAccessException var6) {
                  var10001 = false;
               }
            }
         }
      } else if (sHaveCustomRecyclerView) {
         return invokeCRVGetChildAdapterPositionMethod(var1, var0);
      }

      return -1;
   }

   private static int getCurrentItem(View param0) {
      // $FF: Couldn't be decompiled
   }

   public static String getElementSelector(View var0) {
      ArrayList var3 = new ArrayList();

      int var1;
      boolean var2;
      do {
         ViewParent var4 = ((View)var0).getParent();
         var1 = VisualUtil.getChildIndex(var4, (View)var0);
         StringBuilder var5 = new StringBuilder();
         var5.append(var0.getClass().getCanonicalName());
         var5.append("[");
         var5.append(var1);
         var5.append("]");
         var3.add(var5.toString());
         var2 = var4 instanceof ViewGroup;
         if (var2) {
            var0 = (ViewGroup)var4;
         }
      } while(var2);

      Collections.reverse(var3);
      StringBuilder var6 = new StringBuilder();

      for(var1 = 1; var1 < var3.size(); ++var1) {
         var6.append((String)var3.get(var1));
         if (var1 != var3.size() - 1) {
            var6.append("/");
         }
      }

      return var6.toString();
   }

   static Object getItemData(View var0) {
      try {
         Object var2 = var0.getClass().getMethod("getItemData").invoke(var0);
         return var2;
      } catch (InvocationTargetException | NoSuchMethodException | IllegalAccessException var1) {
         return null;
      }
   }

   public static int getMainWindowCount(View[] var0) {
      WindowHelper.init();
      int var4 = var0.length;
      int var2 = 0;

      int var1;
      int var3;
      for(var1 = 0; var2 < var4; var1 = var3) {
         View var5 = var0[var2];
         var3 = var1;
         if (var5 != null) {
            var3 = var1 + WindowHelper.getWindowPrefix(var5).equals(WindowHelper.getMainWindowPrefix());
         }

         ++var2;
      }

      return var1;
   }

   private static String getTabLayoutContent(Object var0) {
      String var1 = null;
      Object var4 = null;
      String var3 = null;
      String var2 = (String)var4;

      label110: {
         boolean var10001;
         Class var5;
         try {
            var5 = ReflectUtil.getCurrentClass(new String[]{"com.google.android.material.tabs.TabLayout$Tab", "com.google.android.material.tabs.TabLayout$Tab"});
         } catch (Exception var16) {
            var10001 = false;
            break label110;
         }

         if (var5 == null) {
            return var1;
         }

         var2 = (String)var4;

         Object var19;
         try {
            var19 = ReflectUtil.callMethod(var0, "getText");
         } catch (Exception var15) {
            var10001 = false;
            break label110;
         }

         if (var19 != null) {
            var2 = (String)var4;

            try {
               var3 = var19.toString();
            } catch (Exception var14) {
               var10001 = false;
               break label110;
            }
         }

         var2 = var3;

         View var17;
         try {
            var17 = (View)ReflectUtil.findField(var5, var0, "mCustomView", "customView");
         } catch (Exception var13) {
            var10001 = false;
            break label110;
         }

         var1 = var3;
         if (var17 == null) {
            return var1;
         }

         var2 = var3;

         StringBuilder var20;
         try {
            var20 = new StringBuilder;
         } catch (Exception var12) {
            var10001 = false;
            break label110;
         }

         var2 = var3;

         try {
            var20.<init>();
         } catch (Exception var11) {
            var10001 = false;
            break label110;
         }

         var2 = var3;

         label111: {
            try {
               if (var17 instanceof ViewGroup) {
                  break label111;
               }
            } catch (Exception var10) {
               var10001 = false;
               break label110;
            }

            var2 = var3;

            try {
               var1 = AopUtil.getViewText(var17);
               return var1;
            } catch (Exception var9) {
               var10001 = false;
               break label110;
            }
         }

         var2 = var3;

         String var18;
         try {
            var18 = AopUtil.traverseView(var20, (ViewGroup)var17);
         } catch (Exception var8) {
            var10001 = false;
            break label110;
         }

         var1 = var18;
         var2 = var18;

         try {
            if (TextUtils.isEmpty(var18)) {
               return var1;
            }
         } catch (Exception var7) {
            var10001 = false;
            break label110;
         }

         var2 = var18;

         try {
            var1 = var18.toString().substring(0, var18.length() - 1);
            return var1;
         } catch (Exception var6) {
            var10001 = false;
         }
      }

      var1 = var2;
      return var1;
   }

   public static ViewNode getViewContentAndType(View var0) {
      String var4 = var0.getClass().getCanonicalName();
      boolean var1 = var0 instanceof CheckBox;
      ImageView var6 = null;
      String var5 = null;
      Object var2 = null;
      String var3;
      if (var1) {
         var3 = AopUtil.getViewType(var4, "CheckBox");
         var2 = ((CheckBox)var0).getText();
      } else if (var0 instanceof RadioButton) {
         var3 = AopUtil.getViewType(var4, "RadioButton");
         var2 = ((RadioButton)var0).getText();
      } else if (var0 instanceof ToggleButton) {
         var3 = AopUtil.getViewType(var4, "ToggleButton");
         var2 = AopUtil.getCompoundButtonText(var0);
      } else if (var0 instanceof CompoundButton) {
         var3 = AopUtil.getViewTypeByReflect(var0);
         var2 = AopUtil.getCompoundButtonText(var0);
      } else if (var0 instanceof Button) {
         var3 = AopUtil.getViewType(var4, "Button");
         var2 = ((Button)var0).getText();
      } else if (var0 instanceof CheckedTextView) {
         var3 = AopUtil.getViewType(var4, "CheckedTextView");
         var2 = ((CheckedTextView)var0).getText();
      } else if (var0 instanceof TextView) {
         var3 = AopUtil.getViewType(var4, "TextView");
         var2 = ((TextView)var0).getText();
      } else if (var0 instanceof ImageView) {
         var4 = AopUtil.getViewType(var4, "ImageView");
         var6 = (ImageView)var0;
         var3 = var4;
         var2 = var5;
         if (!TextUtils.isEmpty(var6.getContentDescription())) {
            var2 = var6.getContentDescription().toString();
            var3 = var4;
         }
      } else if (var0 instanceof RatingBar) {
         var3 = AopUtil.getViewType(var4, "RatingBar");
         var2 = String.valueOf(((RatingBar)var0).getRating());
      } else if (var0 instanceof SeekBar) {
         var3 = AopUtil.getViewType(var4, "SeekBar");
         var2 = String.valueOf(((SeekBar)var0).getProgress());
      } else {
         boolean var10001;
         if (var0 instanceof Spinner) {
            label199: {
               var5 = AopUtil.getViewType(var4, "Spinner");
               var4 = (String)var2;

               label183: {
                  Exception var10000;
                  label200: {
                     StringBuilder var24;
                     try {
                        var24 = new StringBuilder;
                     } catch (Exception var20) {
                        var10000 = var20;
                        var10001 = false;
                        break label200;
                     }

                     var4 = (String)var2;

                     try {
                        var24.<init>();
                     } catch (Exception var19) {
                        var10000 = var19;
                        var10001 = false;
                        break label200;
                     }

                     var4 = (String)var2;

                     String var25;
                     try {
                        var25 = AopUtil.traverseView(var24, (ViewGroup)var0);
                     } catch (Exception var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label200;
                     }

                     var4 = var25;
                     var3 = var5;
                     var2 = var25;

                     try {
                        if (TextUtils.isEmpty(var25)) {
                           break label199;
                        }
                     } catch (Exception var17) {
                        var10000 = var17;
                        var10001 = false;
                        break label200;
                     }

                     var4 = var25;

                     try {
                        var2 = var25.toString().substring(0, var25.length() - 1);
                        break label183;
                     } catch (Exception var16) {
                        var10000 = var16;
                        var10001 = false;
                     }
                  }

                  Exception var23 = var10000;
                  SALog.printStackTrace(var23);
                  var3 = var5;
                  var2 = var4;
                  break label199;
               }

               var3 = var5;
            }
         } else {
            var2 = instanceOfTabView(var0);
            if (var2 != null) {
               var2 = getTabLayoutContent(var2);
               var3 = AopUtil.getViewType(var4, "TabLayout");
            } else if (instanceOfBottomNavigationItemView(var0)) {
               Object var7 = getItemData(var0);
               var3 = var4;
               var2 = var5;
               if (var7 != null) {
                  label203: {
                     var3 = var4;
                     var2 = var6;

                     Class var8;
                     try {
                        var8 = ReflectUtil.getCurrentClass(new String[]{"androidx.appcompat.view.menu.MenuItemImpl"});
                     } catch (Exception var12) {
                        var10001 = false;
                        break label203;
                     }

                     var3 = var4;
                     var2 = var5;
                     if (var8 != null) {
                        label204: {
                           var3 = var4;
                           var2 = var6;

                           String var28;
                           try {
                              var28 = (String)ReflectUtil.findField(var8, var7, "mTitle");
                           } catch (Exception var11) {
                              var10001 = false;
                              break label204;
                           }

                           var3 = var4;
                           var2 = var6;

                           try {
                              var1 = TextUtils.isEmpty(var28);
                           } catch (Exception var10) {
                              var10001 = false;
                              break label204;
                           }

                           var3 = var4;
                           var2 = var5;
                           if (!var1) {
                              var3 = var4;
                              var2 = var28;
                           }
                        }
                     }
                  }
               }
            } else if (instanceOfNavigationView(var0)) {
               if (isViewSelfVisible(var0)) {
                  var2 = "Open";
               } else {
                  var2 = "Close";
               }

               var3 = AopUtil.getViewType(var4, "NavigationView");
            } else {
               var3 = var4;
               var2 = var5;
               if (var0 instanceof ViewGroup) {
                  var4 = AopUtil.getViewGroupTypeByReflect(var0);
                  CharSequence var22 = var0.getContentDescription();
                  var3 = var4;
                  var2 = var22;
                  if (TextUtils.isEmpty(var22)) {
                     label207: {
                        var3 = var4;
                        var2 = var22;

                        StringBuilder var27;
                        try {
                           var27 = new StringBuilder;
                        } catch (Exception var15) {
                           var10001 = false;
                           break label207;
                        }

                        var3 = var4;
                        var2 = var22;

                        try {
                           var27.<init>();
                        } catch (Exception var14) {
                           var10001 = false;
                           break label207;
                        }

                        var3 = var4;
                        var2 = var22;

                        try {
                           var5 = AopUtil.traverseView(var27, (ViewGroup)var0);
                        } catch (Exception var13) {
                           var10001 = false;
                           break label207;
                        }

                        var3 = var4;
                        var2 = var5;

                        try {
                           if (TextUtils.isEmpty(var5)) {
                              break label207;
                           }

                           var2 = var5.toString().substring(0, var5.length() - 1);
                        } catch (Exception var9) {
                           var3 = var4;
                           var2 = var5;
                           break label207;
                        }

                        var3 = var4;
                     }
                  }
               }
            }
         }
      }

      Object var26 = var2;
      if (TextUtils.isEmpty((CharSequence)var2)) {
         var26 = var2;
         if (var0 instanceof TextView) {
            var26 = ((TextView)var0).getHint();
         }
      }

      var2 = var26;
      if (TextUtils.isEmpty((CharSequence)var26)) {
         var2 = var0.getContentDescription();
      }

      var1 = var0 instanceof EditText;
      String var21 = "";
      if (var1) {
         var2 = "";
      }

      if (TextUtils.isEmpty((CharSequence)var2)) {
         var2 = var21;
      }

      return new ViewNode(((CharSequence)var2).toString(), var3);
   }

   public static ViewNode getViewNode(View var0, int var1) {
      var1 = getViewPosition(var0, var1);
      ViewParent var12 = var0.getParent();
      ExpandableListView var6 = null;
      if (var12 == null) {
         return null;
      } else if ((!WindowHelper.isDecorView(var0.getClass()) || var12 instanceof View) && var12 instanceof View) {
         View var10 = (View)var12;
         StringBuilder var8 = new StringBuilder();
         StringBuilder var9 = new StringBuilder();
         String var11 = getCanonicalName(var0.getClass());
         ViewParent var7 = var10.getParent();
         String var5 = var6;
         if (var7 instanceof View) {
            View var14 = (View)var7;
            if (sViewCache == null) {
               sViewCache = new SparseArray();
            }

            String var17 = (String)sViewCache.get(var14.hashCode());
            var5 = var6;
            if (!TextUtils.isEmpty(var17)) {
               var5 = var17;
            }
         }

         if (var10 instanceof ExpandableListView) {
            var6 = (ExpandableListView)var10;
            long var3 = var6.getExpandableListPosition(var1);
            if (ExpandableListView.getPackedPositionType(var3) != 2) {
               var1 = ExpandableListView.getPackedPositionGroup(var3);
               int var2 = ExpandableListView.getPackedPositionChild(var3);
               if (var2 != -1) {
                  var5 = String.format(Locale.CHINA, "%d:%d", var1, var2);
                  var9.append(var8);
                  var9.append("/ELVG[");
                  var9.append(var1);
                  var9.append("]/ELVC[-]/");
                  var9.append(var11);
                  var9.append("[0]");
                  var8.append("/ELVG[");
                  var8.append(var1);
                  var8.append("]/ELVC[");
                  var8.append(var2);
                  var8.append("]/");
                  var8.append(var11);
                  var8.append("[0]");
               } else {
                  var5 = String.format(Locale.CHINA, "%d", var1);
                  var9.append(var8);
                  var9.append("/ELVG[-]/");
                  var9.append(var11);
                  var9.append("[0]");
                  var8.append("/ELVG[");
                  var8.append(var1);
                  var8.append("]/");
                  var8.append(var11);
                  var8.append("[0]");
               }
            } else if (var1 < var6.getHeaderViewsCount()) {
               var8.append("/ELH[");
               var8.append(var1);
               var8.append("]/");
               var8.append(var11);
               var8.append("[0]");
               var9.append("/ELH[");
               var9.append(var1);
               var9.append("]/");
               var9.append(var11);
               var9.append("[0]");
            } else {
               var1 -= var6.getCount() - var6.getFooterViewsCount();
               var8.append("/ELF[");
               var8.append(var1);
               var8.append("]/");
               var8.append(var11);
               var8.append("[0]");
               var9.append("/ELF[");
               var9.append(var1);
               var9.append("]/");
               var9.append(var11);
               var9.append("[0]");
            }
         } else if (isListView(var10)) {
            var5 = String.format(Locale.CHINA, "%d", var1);
            var9.append(var8);
            var9.append("/");
            var9.append(var11);
            var9.append("[-]");
            var8.append("/");
            var8.append(var11);
            var8.append("[");
            var8.append(var5);
            var8.append("]");
         } else if (instanceOfSupportSwipeRefreshLayout(var10)) {
            var8.append("/");
            var8.append(var11);
            var8.append("[0]");
            var9.append("/");
            var9.append(var11);
            var9.append("[0]");
         } else {
            Object var15 = instanceOfFragmentRootView(var10, var0);
            if (var15 != null) {
               String var16 = getCanonicalName(var15.getClass());
               var8.append("/");
               var8.append(var16);
               var8.append("[0]");
               var9.append("/");
               var9.append(var16);
               var9.append("[0]");
            } else {
               var1 = VisualUtil.getChildIndex(var12, var0);
               var8.append("/");
               var8.append(var11);
               var8.append("[");
               var8.append(var1);
               var8.append("]");
               var9.append("/");
               var9.append(var11);
               var9.append("[");
               var9.append(var1);
               var9.append("]");
            }
         }

         if (WindowHelper.isDecorView(var10.getClass())) {
            if (var8.length() > 0) {
               var8.deleteCharAt(0);
            }

            if (var9.length() > 0) {
               var9.deleteCharAt(0);
            }
         }

         if (!TextUtils.isEmpty(var5)) {
            if (sViewCache == null) {
               sViewCache = new SparseArray();
            }

            sViewCache.put(var10.hashCode(), var5);
         }

         ViewNode var13 = getViewContentAndType(var0);
         return new ViewNode(var5, var8.toString(), var9.toString(), var13.getViewContent(), var13.getViewType());
      } else {
         return null;
      }
   }

   static ViewNode getViewPathAndPosition(View var0) {
      ArrayList var6 = new ArrayList(8);
      var6.add(var0);

      for(ViewParent var10 = var0.getParent(); var10 instanceof ViewGroup; var10 = var10.getParent()) {
         var6.add((ViewGroup)var10);
      }

      int var1 = var6.size() - 1;
      View var4 = (View)var6.get(var1);
      StringBuilder var8 = new StringBuilder();
      StringBuilder var7 = new StringBuilder();
      boolean var3 = var4 instanceof ViewGroup;
      String var11 = null;
      if (!var3) {
         return null;
      } else {
         ViewGroup var5 = (ViewGroup)var4;
         --var1;

         String var12;
         while(true) {
            var12 = var11;
            if (var1 < 0) {
               break;
            }

            View var9 = (View)var6.get(var1);
            ViewNode var13 = getViewNode(var9, var5.indexOfChild(var9));
            var12 = var11;
            if (var13 != null) {
               if (!TextUtils.isEmpty(var13.getViewPath()) && var13.getViewPath().contains("-") && !TextUtils.isEmpty(var11)) {
                  int var2 = var7.indexOf("-");
                  if (var2 != -1) {
                     var7.replace(var2, var2 + 1, String.valueOf(var11));
                  }
               }

               var8.append(var13.getViewOriginalPath());
               var7.append(var13.getViewPath());
               var12 = var13.getViewPosition();
            }

            if (!(var9 instanceof ViewGroup)) {
               break;
            }

            var5 = (ViewGroup)var9;
            --var1;
            var11 = var12;
         }

         return new ViewNode(var12, var8.toString(), var7.toString());
      }
   }

   private static int getViewPosition(View var0, int var1) {
      int var2 = var1;
      if (var0.getParent() != null) {
         var2 = var1;
         if (var0.getParent() instanceof ViewGroup) {
            ViewGroup var4 = (ViewGroup)var0.getParent();
            if (!instanceOfAndroidXViewPager(var4) && !instanceOfSupportViewPager(var4)) {
               if (var4 instanceof AdapterView) {
                  var2 = var1 + ((AdapterView)var4).getFirstVisiblePosition();
               } else {
                  var2 = var1;
                  if (instanceOfRecyclerView(var4)) {
                     int var3 = getChildAdapterPositionInRecyclerView(var0, var4);
                     var2 = var1;
                     if (var3 >= 0) {
                        var2 = var3;
                     }
                  }
               }
            } else {
               var2 = getCurrentItem(var4);
            }
         }
      }

      return var2;
   }

   private static boolean haveRecyclerView() {
      try {
         Class.forName("androidx.recyclerview.widget.RecyclerView");
         return true;
      } catch (ClassNotFoundException var2) {
         try {
            Class.forName("androidx.recyclerview.widget.RecyclerView");
            return true;
         } catch (ClassNotFoundException var1) {
            return false;
         }
      }
   }

   static boolean instanceOfActionMenuItem(Object var0) {
      try {
         boolean var1 = Class.forName("androidx.appcompat.view.menu.ActionMenuItem").isInstance(var0);
         return var1;
      } catch (ClassNotFoundException var2) {
         return false;
      }
   }

   static boolean instanceOfAndroidXListMenuItemView(Object var0) {
      try {
         boolean var1 = Class.forName("androidx.appcompat.view.menu.ListMenuItemView").isInstance(var0);
         return var1;
      } catch (ClassNotFoundException var2) {
         return false;
      }
   }

   private static boolean instanceOfAndroidXViewPager(Object var0) {
      Class var1;
      try {
         var1 = Class.forName("androidx.viewpager.widget.ViewPager");
      } catch (ClassNotFoundException var2) {
         return false;
      }

      return var1.isInstance(var0);
   }

   static boolean instanceOfBottomNavigationItemView(Object var0) {
      try {
         boolean var1 = Class.forName("com.google.android.material.bottomnavigation.BottomNavigationItemView").isInstance(var0);
         return var1;
      } catch (ClassNotFoundException var2) {
         return false;
      }
   }

   private static Object instanceOfFragmentRootView(View var0, View var1) {
      Object var2 = AopUtil.getFragmentFromView(var0);
      Object var3 = AopUtil.getFragmentFromView(var1);
      return var2 == null && var3 != null ? var3 : null;
   }

   private static boolean instanceOfNavigationView(Object var0) {
      Class var1;
      try {
         var1 = Class.forName("com.google.android.material.navigation.NavigationView");
      } catch (ClassNotFoundException var3) {
         try {
            var1 = Class.forName("com.google.android.material.navigation.NavigationView");
         } catch (ClassNotFoundException var2) {
            return false;
         }
      }

      return var1.isInstance(var0);
   }

   public static boolean instanceOfRecyclerView(Object var0) {
      Class var2;
      try {
         var2 = Class.forName("androidx.recyclerview.widget.RecyclerView");
      } catch (ClassNotFoundException var4) {
         try {
            var2 = Class.forName("androidx.recyclerview.widget.RecyclerView");
         } catch (ClassNotFoundException var3) {
            boolean var1;
            if (sHaveCustomRecyclerView && var0 != null) {
               var2 = sRecyclerViewClass;
               if (var2 != null && var2.isAssignableFrom(var0.getClass())) {
                  var1 = true;
                  return var1;
               }
            }

            var1 = false;
            return var1;
         }
      }

      return var2.isInstance(var0);
   }

   static boolean instanceOfSupportListMenuItemView(Object var0) {
      try {
         boolean var1 = Class.forName("androidx.appcompat.view.menu.ListMenuItemView").isInstance(var0);
         return var1;
      } catch (ClassNotFoundException var2) {
         return false;
      }
   }

   private static boolean instanceOfSupportSwipeRefreshLayout(Object var0) {
      Class var1;
      try {
         var1 = Class.forName("androidx.swiperefreshlayout.widget.SwipeRefreshLayout");
      } catch (ClassNotFoundException var3) {
         try {
            var1 = Class.forName("androidx.swiperefreshlayout.widget.SwipeRefreshLayout");
         } catch (ClassNotFoundException var2) {
            return false;
         }
      }

      return var1.isInstance(var0);
   }

   private static boolean instanceOfSupportViewPager(Object var0) {
      Class var1;
      try {
         var1 = Class.forName("androidx.viewpager.widget.ViewPager");
      } catch (ClassNotFoundException var2) {
         return false;
      }

      return var1.isInstance(var0);
   }

   private static Object instanceOfTabView(View param0) {
      // $FF: Couldn't be decompiled
   }

   static boolean instanceOfToolbar(Object var0) {
      Class var1;
      try {
         var1 = Class.forName("androidx.appcompat.widget.Toolbar");
      } catch (ClassNotFoundException var4) {
         try {
            var1 = Class.forName("androidx.appcompat.widget.Toolbar");
         } catch (ClassNotFoundException var3) {
            try {
               var1 = Class.forName("android.widget.Toolbar");
            } catch (ClassNotFoundException var2) {
               return false;
            }
         }
      }

      return var1.isInstance(var0);
   }

   private static boolean instanceOfUCWebView(Object var0) {
      try {
         boolean var1 = Class.forName("com.alipay.mobile.nebulauc.impl.UCWebView$WebViewEx").isInstance(var0);
         return var1;
      } catch (ClassNotFoundException var2) {
         return false;
      }
   }

   public static boolean instanceOfWebView(Object var0) {
      boolean var1;
      if (!(var0 instanceof WebView) && !instanceOfX5WebView(var0) && !instanceOfUCWebView(var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean instanceOfX5WebView(Object var0) {
      try {
         boolean var1 = Class.forName("com.tencent.smtt.sdk.WebView").isInstance(var0);
         return var1;
      } catch (ClassNotFoundException var2) {
         return false;
      }
   }

   public static void invalidateLayerTypeView(View[] var0) {
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         View var3 = var0[var1];
         if (viewVisibilityInParents(var3) && var3.isHardwareAccelerated()) {
            checkAndInvalidate(var3);
            if (var3 instanceof ViewGroup) {
               invalidateViewGroup((ViewGroup)var3);
            }
         }
      }

   }

   private static void invalidateViewGroup(ViewGroup var0) {
      for(int var1 = 0; var1 < var0.getChildCount(); ++var1) {
         View var2 = var0.getChildAt(var1);
         if (isViewSelfVisible(var2)) {
            checkAndInvalidate(var2);
            if (var2 instanceof ViewGroup) {
               invalidateViewGroup((ViewGroup)var2);
            }
         }
      }

   }

   private static int invokeCRVGetChildAdapterPositionMethod(View var0, View var1) {
      try {
         if (var0.getClass() == sRecyclerViewClass) {
            int var2 = (Integer)sRecyclerViewGetChildAdapterPositionMethod.invoke(var0, var1);
            return var2;
         }
      } catch (InvocationTargetException | IllegalAccessException var3) {
      }

      return -1;
   }

   private static boolean isListView(View var0) {
      boolean var1;
      if (!(var0 instanceof AdapterView) && !instanceOfRecyclerView(var0) && !instanceOfAndroidXViewPager(var0) && !instanceOfSupportViewPager(var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   static boolean isTrackEvent(View var0, boolean var1) {
      if (var0 instanceof CheckBox) {
         if (!var1) {
            return false;
         }
      } else if (var0 instanceof RadioButton) {
         if (!var1) {
            return false;
         }
      } else if (var0 instanceof ToggleButton) {
         if (!var1) {
            return false;
         }
      } else if (var0 instanceof CompoundButton && !var1) {
         return false;
      }

      return !(var0 instanceof RatingBar) || var1;
   }

   public static boolean isViewSelfVisible(View var0) {
      if (var0 != null && var0.getWindowVisibility() != 8) {
         if (WindowHelper.isDecorView(var0.getClass())) {
            return true;
         }

         if (var0.getWidth() > 0 && var0.getHeight() > 0 && !(var0.getAlpha() <= 0.0F) && var0.getLocalVisibleRect(new Rect())) {
            if ((var0.getVisibility() == 0 || var0.getAnimation() == null || !var0.getAnimation().getFillAfter()) && var0.getVisibility() != 0) {
               return false;
            }

            return true;
         }
      }

      return false;
   }

   public static boolean isWindowNeedTraverse(View var0, String var1, boolean var2) {
      if (var0.hashCode() == AppStateManager.getInstance().getCurrentRootWindowsHashCode()) {
         return true;
      } else {
         if (var0 instanceof ViewGroup) {
            if (!var2) {
               return true;
            }

            if (var0.getWindowVisibility() != 8 && var0.getVisibility() == 0 && !TextUtils.equals(var1, WindowHelper.getMainWindowPrefix()) && var0.getWidth() != 0 && var0.getHeight() != 0) {
               return true;
            }
         }

         return false;
      }
   }

   private static boolean viewVisibilityInParents(View var0) {
      if (var0 == null) {
         return false;
      } else if (!isViewSelfVisible(var0)) {
         return false;
      } else {
         ViewParent var2 = var0.getParent();

         ViewParent var1;
         do {
            if (!(var2 instanceof View)) {
               return true;
            }

            if (!isViewSelfVisible((View)var2)) {
               return false;
            }

            var1 = var2.getParent();
            var2 = var1;
         } while(var1 != null);

         return false;
      }
   }
}
