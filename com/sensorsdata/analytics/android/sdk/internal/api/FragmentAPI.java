package com.sensorsdata.analytics.android.sdk.internal.api;

import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.SensorsDataIgnoreTrackAppViewScreen;
import com.sensorsdata.analytics.android.sdk.SensorsDataIgnoreTrackAppViewScreenAndAppClick;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public class FragmentAPI implements IFragmentAPI {
   private static final String TAG = "FragmentAPI";
   private Set<Integer> mAutoTrackFragments;
   private Set<Integer> mAutoTrackIgnoredFragments;
   private boolean mTrackFragmentAppViewScreen;

   public void enableAutoTrackFragment(Class<?> var1) {
      if (var1 != null) {
         try {
            if (this.mAutoTrackFragments == null) {
               CopyOnWriteArraySet var2 = new CopyOnWriteArraySet();
               this.mAutoTrackFragments = var2;
            }

            String var4 = var1.getCanonicalName();
            if (!TextUtils.isEmpty(var4)) {
               this.mAutoTrackFragments.add(var4.hashCode());
            }
         } catch (Exception var3) {
            SALog.printStackTrace(var3);
         }

      }
   }

   public void enableAutoTrackFragments(List<Class<?>> var1) {
      if (var1 != null && var1.size() != 0) {
         if (this.mAutoTrackFragments == null) {
            this.mAutoTrackFragments = new CopyOnWriteArraySet();
         }

         Exception var10000;
         label34: {
            boolean var10001;
            Iterator var2;
            try {
               var2 = var1.iterator();
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label34;
            }

            while(true) {
               try {
                  String var6;
                  do {
                     if (!var2.hasNext()) {
                        return;
                     }

                     var6 = ((Class)var2.next()).getCanonicalName();
                  } while(TextUtils.isEmpty(var6));

                  this.mAutoTrackFragments.add(var6.hashCode());
               } catch (Exception var3) {
                  var10000 = var3;
                  var10001 = false;
                  break;
               }
            }
         }

         Exception var5 = var10000;
         SALog.printStackTrace(var5);
      }

   }

   public void ignoreAutoTrackFragment(Class<?> var1) {
      if (var1 != null) {
         try {
            if (this.mAutoTrackIgnoredFragments == null) {
               CopyOnWriteArraySet var2 = new CopyOnWriteArraySet();
               this.mAutoTrackIgnoredFragments = var2;
            }

            String var4 = var1.getCanonicalName();
            if (!TextUtils.isEmpty(var4)) {
               this.mAutoTrackIgnoredFragments.add(var4.hashCode());
            }
         } catch (Exception var3) {
            SALog.printStackTrace(var3);
         }

      }
   }

   public void ignoreAutoTrackFragments(List<Class<?>> var1) {
      if (var1 != null) {
         Exception var10000;
         label58: {
            boolean var10001;
            try {
               if (var1.size() == 0) {
                  return;
               }
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label58;
            }

            try {
               if (this.mAutoTrackIgnoredFragments == null) {
                  CopyOnWriteArraySet var2 = new CopyOnWriteArraySet();
                  this.mAutoTrackIgnoredFragments = var2;
               }
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label58;
            }

            Iterator var8;
            try {
               var8 = var1.iterator();
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label58;
            }

            while(true) {
               Class var10;
               try {
                  if (!var8.hasNext()) {
                     return;
                  }

                  var10 = (Class)var8.next();
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
                  break;
               }

               if (var10 != null) {
                  try {
                     String var11 = var10.getCanonicalName();
                     if (!TextUtils.isEmpty(var11)) {
                        this.mAutoTrackIgnoredFragments.add(var11.hashCode());
                     }
                  } catch (Exception var3) {
                     var10000 = var3;
                     var10001 = false;
                     break;
                  }
               }
            }
         }

         Exception var9 = var10000;
         SALog.printStackTrace(var9);
      }

   }

   public boolean isFragmentAutoTrackAppViewScreen(Class<?> var1) {
      if (var1 == null) {
         return false;
      } else {
         Exception var10000;
         label83: {
            boolean var10001;
            try {
               if (SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN) || !this.mTrackFragmentAppViewScreen) {
                  return false;
               }
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label83;
            }

            Set var3;
            try {
               var3 = this.mAutoTrackFragments;
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label83;
            }

            if (var3 != null) {
               try {
                  if (var3.size() > 0) {
                     String var13 = var1.getCanonicalName();
                     if (!TextUtils.isEmpty(var13)) {
                        return this.mAutoTrackFragments.contains(var13.hashCode());
                     }
                  }
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label83;
               }
            }

            try {
               if (var1.getAnnotation(SensorsDataIgnoreTrackAppViewScreen.class) != null) {
                  return false;
               }
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label83;
            }

            try {
               if (var1.getAnnotation(SensorsDataIgnoreTrackAppViewScreenAndAppClick.class) != null) {
                  return false;
               }
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label83;
            }

            try {
               var3 = this.mAutoTrackIgnoredFragments;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label83;
            }

            if (var3 == null) {
               return true;
            }

            try {
               if (var3.size() > 0) {
                  String var12 = var1.getCanonicalName();
                  if (!TextUtils.isEmpty(var12)) {
                     boolean var2 = this.mAutoTrackIgnoredFragments.contains(var12.hashCode());
                     return var2 ^ true;
                  }
               }

               return true;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         Exception var11 = var10000;
         SALog.printStackTrace(var11);
         return true;
      }
   }

   public boolean isTrackFragmentAppViewScreenEnabled() {
      return this.mTrackFragmentAppViewScreen;
   }

   public void resumeIgnoredAutoTrackFragment(Class<?> var1) {
      if (var1 != null) {
         try {
            if (this.mAutoTrackIgnoredFragments != null) {
               String var3 = var1.getCanonicalName();
               if (!TextUtils.isEmpty(var3)) {
                  this.mAutoTrackIgnoredFragments.remove(var3.hashCode());
               }
            }
         } catch (Exception var2) {
            SALog.printStackTrace(var2);
         }
      }

   }

   public void resumeIgnoredAutoTrackFragments(List<Class<?>> var1) {
      if (var1 != null) {
         Exception var10000;
         label51: {
            boolean var10001;
            try {
               if (var1.size() == 0 || this.mAutoTrackIgnoredFragments == null) {
                  return;
               }
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label51;
            }

            Iterator var7;
            try {
               var7 = var1.iterator();
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label51;
            }

            while(true) {
               Class var2;
               try {
                  if (!var7.hasNext()) {
                     return;
                  }

                  var2 = (Class)var7.next();
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
                  break;
               }

               if (var2 != null) {
                  try {
                     String var9 = var2.getCanonicalName();
                     if (!TextUtils.isEmpty(var9)) {
                        this.mAutoTrackIgnoredFragments.remove(var9.hashCode());
                     }
                  } catch (Exception var3) {
                     var10000 = var3;
                     var10001 = false;
                     break;
                  }
               }
            }
         }

         Exception var8 = var10000;
         SALog.printStackTrace(var8);
      }

   }

   public void trackFragmentAppViewScreen() {
      this.mTrackFragmentAppViewScreen = true;
   }
}
