package cat.ereza.customactivityoncrash.config;

import android.app.Activity;
import cat.ereza.customactivityoncrash.CustomActivityOnCrash;
import java.io.Serializable;
import java.lang.reflect.Modifier;

public class CaocConfig implements Serializable {
   public static final int BACKGROUND_MODE_CRASH = 2;
   public static final int BACKGROUND_MODE_SHOW_CUSTOM = 1;
   public static final int BACKGROUND_MODE_SILENT = 0;
   private int backgroundMode = 1;
   private boolean enabled = true;
   private Class<? extends Activity> errorActivityClass = null;
   private Integer errorDrawable = null;
   private CustomActivityOnCrash.EventListener eventListener = null;
   private boolean logErrorOnRestart = true;
   private int minTimeBetweenCrashesMs = 3000;
   private Class<? extends Activity> restartActivityClass = null;
   private boolean showErrorDetails = true;
   private boolean showRestartButton = true;
   private boolean trackActivities = false;

   public int getBackgroundMode() {
      return this.backgroundMode;
   }

   public Class<? extends Activity> getErrorActivityClass() {
      return this.errorActivityClass;
   }

   public Integer getErrorDrawable() {
      return this.errorDrawable;
   }

   public CustomActivityOnCrash.EventListener getEventListener() {
      return this.eventListener;
   }

   public int getMinTimeBetweenCrashesMs() {
      return this.minTimeBetweenCrashesMs;
   }

   public Class<? extends Activity> getRestartActivityClass() {
      return this.restartActivityClass;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public boolean isLogErrorOnRestart() {
      return this.logErrorOnRestart;
   }

   public boolean isShowErrorDetails() {
      return this.showErrorDetails;
   }

   public boolean isShowRestartButton() {
      return this.showRestartButton;
   }

   public boolean isTrackActivities() {
      return this.trackActivities;
   }

   public void setBackgroundMode(int var1) {
      this.backgroundMode = var1;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public void setErrorActivityClass(Class<? extends Activity> var1) {
      this.errorActivityClass = var1;
   }

   public void setErrorDrawable(Integer var1) {
      this.errorDrawable = var1;
   }

   public void setEventListener(CustomActivityOnCrash.EventListener var1) {
      this.eventListener = var1;
   }

   public void setLogErrorOnRestart(boolean var1) {
      this.logErrorOnRestart = var1;
   }

   public void setMinTimeBetweenCrashesMs(int var1) {
      this.minTimeBetweenCrashesMs = var1;
   }

   public void setRestartActivityClass(Class<? extends Activity> var1) {
      this.restartActivityClass = var1;
   }

   public void setShowErrorDetails(boolean var1) {
      this.showErrorDetails = var1;
   }

   public void setShowRestartButton(boolean var1) {
      this.showRestartButton = var1;
   }

   public void setTrackActivities(boolean var1) {
      this.trackActivities = var1;
   }

   public static class Builder {
      private CaocConfig config;

      public static Builder create() {
         Builder var2 = new Builder();
         CaocConfig var1 = CustomActivityOnCrash.getConfig();
         CaocConfig var0 = new CaocConfig();
         var0.backgroundMode = var1.backgroundMode;
         var0.enabled = var1.enabled;
         var0.showErrorDetails = var1.showErrorDetails;
         var0.showRestartButton = var1.showRestartButton;
         var0.logErrorOnRestart = var1.logErrorOnRestart;
         var0.trackActivities = var1.trackActivities;
         var0.minTimeBetweenCrashesMs = var1.minTimeBetweenCrashesMs;
         var0.errorDrawable = var1.errorDrawable;
         var0.errorActivityClass = var1.errorActivityClass;
         var0.restartActivityClass = var1.restartActivityClass;
         var0.eventListener = var1.eventListener;
         var2.config = var0;
         return var2;
      }

      public void apply() {
         CustomActivityOnCrash.setConfig(this.config);
      }

      public Builder backgroundMode(int var1) {
         this.config.backgroundMode = var1;
         return this;
      }

      public Builder enabled(boolean var1) {
         this.config.enabled = var1;
         return this;
      }

      public Builder errorActivity(Class<? extends Activity> var1) {
         this.config.errorActivityClass = var1;
         return this;
      }

      public Builder errorDrawable(Integer var1) {
         this.config.errorDrawable = var1;
         return this;
      }

      public Builder eventListener(CustomActivityOnCrash.EventListener var1) {
         if (var1 != null && var1.getClass().getEnclosingClass() != null && !Modifier.isStatic(var1.getClass().getModifiers())) {
            throw new IllegalArgumentException("The event listener cannot be an inner or anonymous class, because it will need to be serialized. Change it to a class of its own, or make it a static inner class.");
         } else {
            this.config.eventListener = var1;
            return this;
         }
      }

      public CaocConfig get() {
         return this.config;
      }

      public Builder logErrorOnRestart(boolean var1) {
         this.config.logErrorOnRestart = var1;
         return this;
      }

      public Builder minTimeBetweenCrashesMs(int var1) {
         this.config.minTimeBetweenCrashesMs = var1;
         return this;
      }

      public Builder restartActivity(Class<? extends Activity> var1) {
         this.config.restartActivityClass = var1;
         return this;
      }

      public Builder showErrorDetails(boolean var1) {
         this.config.showErrorDetails = var1;
         return this;
      }

      public Builder showRestartButton(boolean var1) {
         this.config.showRestartButton = var1;
         return this;
      }

      public Builder trackActivities(boolean var1) {
         this.config.trackActivities = var1;
         return this;
      }
   }
}
