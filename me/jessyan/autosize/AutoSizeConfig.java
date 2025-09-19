package me.jessyan.autosize;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import java.lang.reflect.Field;
import me.jessyan.autosize.external.ExternalAdaptManager;
import me.jessyan.autosize.unit.Subunits;
import me.jessyan.autosize.unit.UnitsManager;
import me.jessyan.autosize.utils.AutoSizeLog;
import me.jessyan.autosize.utils.Preconditions;
import me.jessyan.autosize.utils.ScreenUtils;

public final class AutoSizeConfig {
   public static final boolean DEPENDENCY_ANDROIDX = findClassByClassName("androidx.fragment.app.FragmentActivity");
   public static final boolean DEPENDENCY_SUPPORT = findClassByClassName("androidx.fragment.app.FragmentActivity");
   private static final String KEY_DESIGN_HEIGHT_IN_DP = "design_height_in_dp";
   private static final String KEY_DESIGN_WIDTH_IN_DP = "design_width_in_dp";
   private static volatile AutoSizeConfig sInstance;
   private boolean isBaseOnWidth = true;
   private boolean isCustomFragment;
   private boolean isExcludeFontScale;
   private boolean isMiui;
   private boolean isStop;
   private boolean isUseDeviceSize = true;
   private boolean isVertical;
   private ActivityLifecycleCallbacksImpl mActivityLifecycleCallbacks;
   private Application mApplication;
   private int mDesignHeightInDp;
   private int mDesignWidthInDp;
   private ExternalAdaptManager mExternalAdaptManager = new ExternalAdaptManager();
   private float mInitDensity = -1.0F;
   private int mInitDensityDpi;
   private float mInitScaledDensity;
   private int mInitScreenHeightDp;
   private int mInitScreenWidthDp;
   private float mInitXdpi;
   private onAdaptListener mOnAdaptListener;
   private int mScreenHeight;
   private int mScreenWidth;
   private int mStatusBarHeight;
   private Field mTmpMetricsField;
   private UnitsManager mUnitsManager = new UnitsManager();
   private float privateFontScale;

   private AutoSizeConfig() {
   }

   private static boolean findClassByClassName(String var0) {
      boolean var1;
      try {
         Class.forName(var0);
      } catch (ClassNotFoundException var2) {
         var1 = false;
         return var1;
      }

      var1 = true;
      return var1;
   }

   public static AutoSizeConfig getInstance() {
      if (sInstance == null) {
         Class var0 = AutoSizeConfig.class;
         synchronized(var0){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (sInstance == null) {
                  AutoSizeConfig var1 = new AutoSizeConfig();
                  sInstance = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return sInstance;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      } else {
         return sInstance;
      }
   }

   private void getMetaData(Context var1) {
      (new Thread(new Runnable(this, var1) {
         final AutoSizeConfig this$0;
         final Context val$context;

         {
            this.this$0 = var1;
            this.val$context = var2;
         }

         public void run() {
            PackageManager var1 = this.val$context.getPackageManager();

            PackageManager.NameNotFoundException var10000;
            label43: {
               boolean var10001;
               ApplicationInfo var5;
               try {
                  var5 = var1.getApplicationInfo(this.val$context.getPackageName(), 128);
               } catch (PackageManager.NameNotFoundException var4) {
                  var10000 = var4;
                  var10001 = false;
                  break label43;
               }

               if (var5 == null) {
                  return;
               }

               try {
                  if (var5.metaData == null) {
                     return;
                  }

                  if (var5.metaData.containsKey("design_width_in_dp")) {
                     this.this$0.mDesignWidthInDp = (Integer)var5.metaData.get("design_width_in_dp");
                  }
               } catch (PackageManager.NameNotFoundException var3) {
                  var10000 = var3;
                  var10001 = false;
                  break label43;
               }

               try {
                  if (var5.metaData.containsKey("design_height_in_dp")) {
                     this.this$0.mDesignHeightInDp = (Integer)var5.metaData.get("design_height_in_dp");
                  }

                  return;
               } catch (PackageManager.NameNotFoundException var2) {
                  var10000 = var2;
                  var10001 = false;
               }
            }

            PackageManager.NameNotFoundException var6 = var10000;
            var6.printStackTrace();
         }
      })).start();
   }

   public Application getApplication() {
      Preconditions.checkNotNull(this.mApplication, "Please call the AutoSizeConfig#init() first");
      return this.mApplication;
   }

   public int getDesignHeightInDp() {
      boolean var1;
      if (this.mDesignHeightInDp > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkArgument(var1, "you must set design_height_in_dp  in your AndroidManifest file");
      return this.mDesignHeightInDp;
   }

   public int getDesignWidthInDp() {
      boolean var1;
      if (this.mDesignWidthInDp > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkArgument(var1, "you must set design_width_in_dp  in your AndroidManifest file");
      return this.mDesignWidthInDp;
   }

   public ExternalAdaptManager getExternalAdaptManager() {
      return this.mExternalAdaptManager;
   }

   public float getInitDensity() {
      return this.mInitDensity;
   }

   public int getInitDensityDpi() {
      return this.mInitDensityDpi;
   }

   public float getInitScaledDensity() {
      return this.mInitScaledDensity;
   }

   public int getInitScreenHeightDp() {
      return this.mInitScreenHeightDp;
   }

   public int getInitScreenWidthDp() {
      return this.mInitScreenWidthDp;
   }

   public float getInitXdpi() {
      return this.mInitXdpi;
   }

   public onAdaptListener getOnAdaptListener() {
      return this.mOnAdaptListener;
   }

   public float getPrivateFontScale() {
      return this.privateFontScale;
   }

   public int getScreenHeight() {
      int var1;
      if (this.isUseDeviceSize()) {
         var1 = this.mScreenHeight;
      } else {
         var1 = this.mScreenHeight - this.mStatusBarHeight;
      }

      return var1;
   }

   public int getScreenWidth() {
      return this.mScreenWidth;
   }

   public Field getTmpMetricsField() {
      return this.mTmpMetricsField;
   }

   public UnitsManager getUnitsManager() {
      return this.mUnitsManager;
   }

   AutoSizeConfig init(Application var1) {
      return this.init(var1, true, (AutoAdaptStrategy)null);
   }

   AutoSizeConfig init(Application var1, boolean var2) {
      return this.init(var1, var2, (AutoAdaptStrategy)null);
   }

   AutoSizeConfig init(Application var1, boolean var2, AutoAdaptStrategy var3) {
      boolean var4;
      if (this.mInitDensity == -1.0F) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4, "AutoSizeConfig#init() can only be called once");
      Preconditions.checkNotNull(var1, "application == null");
      this.mApplication = var1;
      this.isBaseOnWidth = var2;
      DisplayMetrics var6 = Resources.getSystem().getDisplayMetrics();
      Configuration var5 = Resources.getSystem().getConfiguration();
      if (getInstance().getUnitsManager().getSupportSubunits() == Subunits.NONE) {
         this.mDesignWidthInDp = 360;
         this.mDesignHeightInDp = 640;
      } else {
         this.mDesignWidthInDp = 1080;
         this.mDesignHeightInDp = 1920;
      }

      this.getMetaData(var1);
      if (var1.getResources().getConfiguration().orientation == 1) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.isVertical = var2;
      int[] var7 = ScreenUtils.getScreenSize(var1);
      this.mScreenWidth = var7[0];
      this.mScreenHeight = var7[1];
      this.mStatusBarHeight = ScreenUtils.getStatusBarHeight();
      StringBuilder var13 = new StringBuilder();
      var13.append("designWidthInDp = ");
      var13.append(this.mDesignWidthInDp);
      var13.append(", designHeightInDp = ");
      var13.append(this.mDesignHeightInDp);
      var13.append(", screenWidth = ");
      var13.append(this.mScreenWidth);
      var13.append(", screenHeight = ");
      var13.append(this.mScreenHeight);
      AutoSizeLog.d(var13.toString());
      this.mInitDensity = var6.density;
      this.mInitDensityDpi = var6.densityDpi;
      this.mInitScaledDensity = var6.scaledDensity;
      this.mInitXdpi = var6.xdpi;
      this.mInitScreenWidthDp = var5.screenWidthDp;
      this.mInitScreenHeightDp = var5.screenHeightDp;
      var1.registerComponentCallbacks(new ComponentCallbacks(this, var1) {
         final AutoSizeConfig this$0;
         final Application val$application;

         {
            this.this$0 = var1;
            this.val$application = var2;
         }

         public void onConfigurationChanged(Configuration var1) {
            if (var1 != null) {
               if (var1.fontScale > 0.0F) {
                  this.this$0.mInitScaledDensity = Resources.getSystem().getDisplayMetrics().scaledDensity;
                  StringBuilder var3 = new StringBuilder();
                  var3.append("initScaledDensity = ");
                  var3.append(this.this$0.mInitScaledDensity);
                  var3.append(" on ConfigurationChanged");
                  AutoSizeLog.d(var3.toString());
               }

               AutoSizeConfig var5 = this.this$0;
               boolean var2;
               if (var1.orientation == 1) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               var5.isVertical = var2;
               int[] var4 = ScreenUtils.getScreenSize(this.val$application);
               this.this$0.mScreenWidth = var4[0];
               this.this$0.mScreenHeight = var4[1];
            }

         }

         public void onLowMemory() {
         }
      });
      StringBuilder var11 = new StringBuilder();
      var11.append("initDensity = ");
      var11.append(this.mInitDensity);
      var11.append(", initScaledDensity = ");
      var11.append(this.mInitScaledDensity);
      AutoSizeLog.d(var11.toString());
      Object var12 = var3;
      if (var3 == null) {
         var12 = new DefaultAutoAdaptStrategy();
      }

      ActivityLifecycleCallbacksImpl var10 = new ActivityLifecycleCallbacksImpl(new WrapperAutoAdaptStrategy((AutoAdaptStrategy)var12));
      this.mActivityLifecycleCallbacks = var10;
      var1.registerActivityLifecycleCallbacks(var10);
      if ("MiuiResources".equals(var1.getResources().getClass().getSimpleName()) || "XResources".equals(var1.getResources().getClass().getSimpleName())) {
         this.isMiui = true;

         try {
            Field var9 = Resources.class.getDeclaredField("mTmpMetrics");
            this.mTmpMetricsField = var9;
            var9.setAccessible(true);
         } catch (Exception var8) {
            this.mTmpMetricsField = null;
         }
      }

      return this;
   }

   public boolean isBaseOnWidth() {
      return this.isBaseOnWidth;
   }

   public boolean isCustomFragment() {
      return this.isCustomFragment;
   }

   public boolean isExcludeFontScale() {
      return this.isExcludeFontScale;
   }

   public boolean isMiui() {
      return this.isMiui;
   }

   public boolean isStop() {
      return this.isStop;
   }

   public boolean isUseDeviceSize() {
      return this.isUseDeviceSize;
   }

   public boolean isVertical() {
      return this.isVertical;
   }

   public void restart() {
      Preconditions.checkNotNull(this.mActivityLifecycleCallbacks, "Please call the AutoSizeConfig#init() first");
      Class var2 = AutoSizeConfig.class;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (this.isStop) {
               this.mApplication.registerActivityLifecycleCallbacks(this.mActivityLifecycleCallbacks);
               this.isStop = false;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var1 = var10000;

         try {
            throw var1;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public AutoSizeConfig setAutoAdaptStrategy(AutoAdaptStrategy var1) {
      Preconditions.checkNotNull(var1, "autoAdaptStrategy == null");
      Preconditions.checkNotNull(this.mActivityLifecycleCallbacks, "Please call the AutoSizeConfig#init() first");
      this.mActivityLifecycleCallbacks.setAutoAdaptStrategy(new WrapperAutoAdaptStrategy(var1));
      return this;
   }

   public AutoSizeConfig setBaseOnWidth(boolean var1) {
      this.isBaseOnWidth = var1;
      return this;
   }

   public AutoSizeConfig setCustomFragment(boolean var1) {
      this.isCustomFragment = var1;
      return this;
   }

   public AutoSizeConfig setDesignHeightInDp(int var1) {
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "designHeightInDp must be > 0");
      this.mDesignHeightInDp = var1;
      return this;
   }

   public AutoSizeConfig setDesignWidthInDp(int var1) {
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "designWidthInDp must be > 0");
      this.mDesignWidthInDp = var1;
      return this;
   }

   public AutoSizeConfig setExcludeFontScale(boolean var1) {
      this.isExcludeFontScale = var1;
      return this;
   }

   public AutoSizeConfig setLog(boolean var1) {
      AutoSizeLog.setDebug(var1);
      return this;
   }

   public AutoSizeConfig setOnAdaptListener(onAdaptListener var1) {
      Preconditions.checkNotNull(var1, "onAdaptListener == null");
      this.mOnAdaptListener = var1;
      return this;
   }

   public AutoSizeConfig setPrivateFontScale(float var1) {
      this.privateFontScale = var1;
      return this;
   }

   public AutoSizeConfig setScreenHeight(int var1) {
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "screenHeight must be > 0");
      this.mScreenHeight = var1;
      return this;
   }

   public AutoSizeConfig setScreenWidth(int var1) {
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "screenWidth must be > 0");
      this.mScreenWidth = var1;
      return this;
   }

   public AutoSizeConfig setStatusBarHeight(int var1) {
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "statusBarHeight must be > 0");
      this.mStatusBarHeight = var1;
      return this;
   }

   public AutoSizeConfig setUseDeviceSize(boolean var1) {
      this.isUseDeviceSize = var1;
      return this;
   }

   public AutoSizeConfig setVertical(boolean var1) {
      this.isVertical = var1;
      return this;
   }

   public void stop(Activity var1) {
      Preconditions.checkNotNull(this.mActivityLifecycleCallbacks, "Please call the AutoSizeConfig#init() first");
      Class var2 = AutoSizeConfig.class;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (!this.isStop) {
               this.mApplication.unregisterActivityLifecycleCallbacks(this.mActivityLifecycleCallbacks);
               AutoSize.cancelAdapt(var1);
               this.isStop = true;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }
}
