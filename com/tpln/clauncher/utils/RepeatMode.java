package com.tpln.clauncher.utils;

import android.app.Application;
import com.tpln.core.utils.AppManagerKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"},
   d2 = {"Lcom/tpln/clauncher/utils/RepeatMode;", "", "str", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getStr", "()Ljava/lang/String;", "getLocalizedStr", "SPECIFIED", "NO_REPEAT", "REPEAT_EACH_DAY", "REPEAT_WEEKEND", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public enum RepeatMode {
   private static final RepeatMode[] $VALUES = $values();
   NO_REPEAT("不重复"),
   REPEAT_EACH_DAY("每天重复"),
   REPEAT_WEEKEND("周末重复"),
   SPECIFIED("");

   private final String str;

   // $FF: synthetic method
   private static final RepeatMode[] $values() {
      return new RepeatMode[]{SPECIFIED, NO_REPEAT, REPEAT_EACH_DAY, REPEAT_WEEKEND};
   }

   private RepeatMode(String var3) {
      this.str = var3;
   }

   public final String getLocalizedStr() {
      int var1 = RepeatMode.WhenMappings.$EnumSwitchMapping$0[this.ordinal()];
      String var4;
      if (var1 != 1) {
         Application var2;
         String var3;
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 4) {
                  throw new NoWhenBranchMatchedException();
               }

               var2 = AppManagerKt.getApplication();
               if (var2 != null) {
                  var3 = var2.getString(2131820949);
                  var4 = var3;
                  if (var3 != null) {
                     return var4;
                  }
               }

               var4 = "周末重复";
            } else {
               var2 = AppManagerKt.getApplication();
               if (var2 != null) {
                  var3 = var2.getString(2131820947);
                  var4 = var3;
                  if (var3 != null) {
                     return var4;
                  }
               }

               var4 = "每天重复";
            }
         } else {
            var2 = AppManagerKt.getApplication();
            if (var2 != null) {
               var3 = var2.getString(2131820903);
               var4 = var3;
               if (var3 != null) {
                  return var4;
               }
            }

            var4 = "不重复";
         }
      } else {
         var4 = "";
      }

      return var4;
   }

   public final String getStr() {
      return this.str;
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 7, 1},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[RepeatMode.values().length];

         try {
            var0[RepeatMode.SPECIFIED.ordinal()] = 1;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[RepeatMode.NO_REPEAT.ordinal()] = 2;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[RepeatMode.REPEAT_EACH_DAY.ordinal()] = 3;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[RepeatMode.REPEAT_WEEKEND.ordinal()] = 4;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
