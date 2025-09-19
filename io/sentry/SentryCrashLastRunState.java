package io.sentry;

import java.io.File;

public final class SentryCrashLastRunState {
   private static final SentryCrashLastRunState INSTANCE = new SentryCrashLastRunState();
   private Boolean crashedLastRun;
   private final Object crashedLastRunLock = new Object();
   private boolean readCrashedLastRun;

   private SentryCrashLastRunState() {
   }

   public static SentryCrashLastRunState getInstance() {
      return INSTANCE;
   }

   public Boolean isCrashedLastRun(String var1, boolean var2) {
      Object var5 = this.crashedLastRunLock;
      synchronized(var5){}

      Throwable var10000;
      boolean var10001;
      label847: {
         Boolean var99;
         try {
            if (this.readCrashedLastRun) {
               var99 = this.crashedLastRun;
               return var99;
            }
         } catch (Throwable var97) {
            var10000 = var97;
            var10001 = false;
            break label847;
         }

         if (var1 == null) {
            label836:
            try {
               return null;
            } catch (Throwable var94) {
               var10000 = var94;
               var10001 = false;
               break label836;
            }
         } else {
            label851: {
               boolean var4 = true;

               File var6;
               File var7;
               try {
                  this.readCrashedLastRun = true;
                  var7 = new File(var1, "last_crash");
                  var6 = new File(var1, ".sentry-native/last_crash");
               } catch (Throwable var96) {
                  var10000 = var96;
                  var10001 = false;
                  break label851;
               }

               boolean var3;
               label833: {
                  label854: {
                     label852: {
                        try {
                           var3 = var7.exists();
                        } catch (Throwable var93) {
                           var10001 = false;
                           break label852;
                        }

                        if (var3) {
                           try {
                              var7.delete();
                           } catch (Throwable var90) {
                              var10001 = false;
                              break label854;
                           }

                           var3 = var4;
                           break label833;
                        }

                        try {
                           var3 = var6.exists();
                        } catch (Throwable var92) {
                           var10001 = false;
                           break label852;
                        }

                        if (var3) {
                           var3 = var4;
                           if (!var2) {
                              break label833;
                           }

                           try {
                              var6.delete();
                           } catch (Throwable var91) {
                              var10001 = false;
                              break label854;
                           }

                           var3 = var4;
                           break label833;
                        }
                     }

                     var3 = false;
                     break label833;
                  }

                  var3 = var4;
               }

               label838:
               try {
                  var99 = var3;
                  this.crashedLastRun = var99;
                  return var99;
               } catch (Throwable var95) {
                  var10000 = var95;
                  var10001 = false;
                  break label838;
               }
            }
         }
      }

      while(true) {
         Throwable var98 = var10000;

         try {
            throw var98;
         } catch (Throwable var89) {
            var10000 = var89;
            var10001 = false;
            continue;
         }
      }
   }

   public void reset() {
      // $FF: Couldn't be decompiled
   }

   public void setCrashedLastRun(boolean var1) {
      Object var3 = this.crashedLastRunLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (!this.readCrashedLastRun) {
               this.crashedLastRun = var1;
               this.readCrashedLastRun = true;
            }
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }
}
