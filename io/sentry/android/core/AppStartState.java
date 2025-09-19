package io.sentry.android.core;

import android.os.SystemClock;
import java.util.Date;

public final class AppStartState {
   private static final int MAX_APP_START_MILLIS = 60000;
   private static AppStartState instance = new AppStartState();
   private Long appStartEndMillis;
   private Long appStartMillis;
   private Date appStartTime;
   private Boolean coldStart = null;

   private AppStartState() {
   }

   public static AppStartState getInstance() {
      return instance;
   }

   public Long getAppStartInterval() {
      synchronized(this){}

      Throwable var10000;
      label161: {
         boolean var10001;
         Long var5;
         label164: {
            try {
               if (this.appStartMillis == null) {
                  return null;
               }

               var5 = this.appStartEndMillis;
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               break label161;
            }

            if (var5 != null) {
               try {
                  if (this.coldStart != null) {
                     break label164;
                  }
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label161;
               }
            }

            return null;
         }

         long var1;
         long var3;
         try {
            var3 = var5;
            var1 = this.appStartMillis;
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label161;
         }

         var1 = var3 - var1;
         if (var1 >= 60000L) {
            return null;
         }

         return var1;
      }

      Throwable var18 = var10000;
      throw var18;
   }

   public Long getAppStartMillis() {
      return this.appStartMillis;
   }

   public Date getAppStartTime() {
      return this.appStartTime;
   }

   public Boolean isColdStart() {
      return this.coldStart;
   }

   public void reset() {
      synchronized(this){}

      try {
         this.appStartTime = null;
         this.appStartMillis = null;
         this.appStartEndMillis = null;
      } finally {
         ;
      }

   }

   void resetInstance() {
      instance = new AppStartState();
   }

   void setAppStartEnd() {
      synchronized(this){}

      try {
         this.setAppStartEnd(SystemClock.uptimeMillis());
      } finally {
         ;
      }

   }

   void setAppStartEnd(long var1) {
      this.appStartEndMillis = var1;
   }

   public void setAppStartMillis(long var1) {
      synchronized(this){}

      try {
         this.appStartMillis = var1;
      } finally {
         ;
      }

   }

   void setAppStartTime(long var1, Date var3) {
      synchronized(this){}

      Throwable var10000;
      label83: {
         boolean var10001;
         label82: {
            Long var4;
            try {
               if (this.appStartTime == null) {
                  break label82;
               }

               var4 = this.appStartMillis;
            } catch (Throwable var10) {
               var10000 = var10;
               var10001 = false;
               break label83;
            }

            if (var4 != null) {
               return;
            }
         }

         label76:
         try {
            this.appStartTime = var3;
            this.appStartMillis = var1;
            return;
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label76;
         }
      }

      Throwable var11 = var10000;
      throw var11;
   }

   void setColdStart(boolean var1) {
      synchronized(this){}

      Throwable var10000;
      label78: {
         boolean var10001;
         Boolean var2;
         try {
            var2 = this.coldStart;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label78;
         }

         if (var2 != null) {
            return;
         }

         try {
            this.coldStart = var1;
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label78;
         }

         return;
      }

      Throwable var9 = var10000;
      throw var9;
   }
}
