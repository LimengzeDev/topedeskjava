package com.tpln.core.utils;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J%\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH&J#\u0010\r\u001a\u00020\u00032\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000fH&¢\u0006\u0002\u0010\u0010J\u0012\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fH&J\u001b\u0010\u0012\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00132\u0006\u0010\u0014\u001a\u0002H\u0013H&¢\u0006\u0002\u0010\u0015¨\u0006\u0016"},
   d2 = {"Lcom/tpln/core/utils/StateViewController;", "", "showEmpty", "", "emptyText", "", "emptyImage", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "showError", "code", "", "message", "", "showLoading", "isShowDialog", "", "(Ljava/lang/Integer;Z)V", "showNoNet", "showSuccess", "T", "t", "(Ljava/lang/Object;)V", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface StateViewController {
   void showEmpty(Integer var1, Integer var2);

   void showError(long var1, String var3);

   void showLoading(Integer var1, boolean var2);

   void showNoNet(boolean var1);

   <T> void showSuccess(T var1);

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      // $FF: synthetic method
      public static void showEmpty$default(StateViewController var0, Integer var1, Integer var2, int var3, Object var4) {
         if (var4 == null) {
            if ((var3 & 1) != 0) {
               var1 = null;
            }

            if ((var3 & 2) != 0) {
               var2 = null;
            }

            var0.showEmpty(var1, var2);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showEmpty");
         }
      }

      // $FF: synthetic method
      public static void showError$default(StateViewController var0, long var1, String var3, int var4, Object var5) {
         if (var5 == null) {
            if ((var4 & 2) != 0) {
               var3 = null;
            }

            var0.showError(var1, var3);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showError");
         }
      }

      // $FF: synthetic method
      public static void showLoading$default(StateViewController var0, Integer var1, boolean var2, int var3, Object var4) {
         if (var4 == null) {
            if ((var3 & 2) != 0) {
               var2 = false;
            }

            var0.showLoading(var1, var2);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
         }
      }

      // $FF: synthetic method
      public static void showNoNet$default(StateViewController var0, boolean var1, int var2, Object var3) {
         if (var3 == null) {
            if ((var2 & 1) != 0) {
               var1 = false;
            }

            var0.showNoNet(var1);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showNoNet");
         }
      }
   }
}
