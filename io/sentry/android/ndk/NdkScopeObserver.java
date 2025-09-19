package io.sentry.android.ndk;

import io.sentry.Breadcrumb;
import io.sentry.DateUtils;
import io.sentry.IScopeObserver;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.User;
import io.sentry.util.Objects;
import java.util.Locale;
import java.util.Map;

public final class NdkScopeObserver implements IScopeObserver {
   private final INativeScope nativeScope;
   private final SentryOptions options;

   public NdkScopeObserver(SentryOptions var1) {
      this(var1, new NativeScope());
   }

   NdkScopeObserver(SentryOptions var1, INativeScope var2) {
      this.options = (SentryOptions)Objects.requireNonNull(var1, "The SentryOptions object is required.");
      this.nativeScope = (INativeScope)Objects.requireNonNull(var2, "The NativeScope object is required.");
   }

   public void addBreadcrumb(Breadcrumb var1) {
      Throwable var10000;
      label480: {
         SentryLevel var2;
         boolean var10001;
         try {
            var2 = var1.getLevel();
         } catch (Throwable var62) {
            var10000 = var62;
            var10001 = false;
            break label480;
         }

         Object var4 = null;
         String var64;
         if (var2 != null) {
            try {
               var64 = var1.getLevel().name().toLowerCase(Locale.ROOT);
            } catch (Throwable var61) {
               var10000 = var61;
               var10001 = false;
               break label480;
            }
         } else {
            var64 = null;
         }

         String var5;
         try {
            var5 = DateUtils.getTimestamp(var1.getTimestamp());
         } catch (Throwable var60) {
            var10000 = var60;
            var10001 = false;
            break label480;
         }

         String var3;
         label481: {
            label482: {
               Map var6;
               try {
                  var6 = var1.getData();
               } catch (Throwable var59) {
                  var10000 = var59;
                  var10001 = false;
                  break label482;
               }

               var3 = (String)var4;

               label460:
               try {
                  if (!var6.isEmpty()) {
                     var3 = this.options.getSerializer().serialize(var6);
                  }
                  break label481;
               } catch (Throwable var58) {
                  var10000 = var58;
                  var10001 = false;
                  break label460;
               }
            }

            Throwable var65 = var10000;

            try {
               this.options.getLogger().log(SentryLevel.ERROR, var65, "Breadcrumb data is not serializable.");
            } catch (Throwable var57) {
               var10000 = var57;
               var10001 = false;
               break label480;
            }

            var3 = (String)var4;
         }

         label453:
         try {
            this.nativeScope.addBreadcrumb(var64, var1.getMessage(), var1.getCategory(), var1.getType(), var5, var3);
            return;
         } catch (Throwable var56) {
            var10000 = var56;
            var10001 = false;
            break label453;
         }
      }

      Throwable var63 = var10000;
      this.options.getLogger().log(SentryLevel.ERROR, var63, "Scope sync addBreadcrumb has an error.");
   }

   public void removeExtra(String var1) {
      try {
         this.nativeScope.removeExtra(var1);
      } catch (Throwable var4) {
         this.options.getLogger().log(SentryLevel.ERROR, var4, "Scope sync removeExtra(%s) has an error.", var1);
         return;
      }

   }

   public void removeTag(String var1) {
      try {
         this.nativeScope.removeTag(var1);
      } catch (Throwable var4) {
         this.options.getLogger().log(SentryLevel.ERROR, var4, "Scope sync removeTag(%s) has an error.", var1);
         return;
      }

   }

   public void setExtra(String var1, String var2) {
      try {
         this.nativeScope.setExtra(var1, var2);
      } catch (Throwable var4) {
         this.options.getLogger().log(SentryLevel.ERROR, var4, "Scope sync setExtra(%s) has an error.", var1);
         return;
      }

   }

   public void setTag(String var1, String var2) {
      try {
         this.nativeScope.setTag(var1, var2);
      } catch (Throwable var4) {
         this.options.getLogger().log(SentryLevel.ERROR, var4, "Scope sync setTag(%s) has an error.", var1);
         return;
      }

   }

   public void setUser(User var1) {
      Throwable var10000;
      boolean var10001;
      if (var1 == null) {
         label54:
         try {
            this.nativeScope.removeUser();
            return;
         } catch (Throwable var6) {
            var10000 = var6;
            var10001 = false;
            break label54;
         }
      } else {
         label56:
         try {
            this.nativeScope.setUser(var1.getId(), var1.getEmail(), var1.getIpAddress(), var1.getUsername());
            return;
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label56;
         }
      }

      Throwable var8 = var10000;
      this.options.getLogger().log(SentryLevel.ERROR, var8, "Scope sync setUser has an error.");
   }
}
