package com.tpln.core.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"},
   d2 = {"Lcom/tpln/core/utils/H5UrlManager;", "", "()V", "Companion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class H5UrlManager {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String H5_HOST_QA = "http://qa-chinese-student.tope365.com/readingRins/";
   private static final String H5_HOST_RELEASE = "https://chinese-student.tope365.com/readingRins/";

   @Metadata(
      d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0010\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\tJ\u0010\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\tJ\u0010\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"},
      d2 = {"Lcom/tpln/core/utils/H5UrlManager$Companion;", "", "()V", "H5_HOST_QA", "", "H5_HOST_RELEASE", "getH5Host", "getProductFAQ", "appendTimestamp", "", "getProductIntroduction", "getTaskRuleWithSeven", "getTaskRuleWithSex", "now", "", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      // $FF: synthetic method
      public static String getProductFAQ$default(Companion var0, boolean var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = true;
         }

         return var0.getProductFAQ(var1);
      }

      // $FF: synthetic method
      public static String getProductIntroduction$default(Companion var0, boolean var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = true;
         }

         return var0.getProductIntroduction(var1);
      }

      // $FF: synthetic method
      public static String getTaskRuleWithSeven$default(Companion var0, boolean var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = true;
         }

         return var0.getTaskRuleWithSeven(var1);
      }

      // $FF: synthetic method
      public static String getTaskRuleWithSex$default(Companion var0, boolean var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = true;
         }

         return var0.getTaskRuleWithSex(var1);
      }

      public final String getH5Host() {
         String var1;
         if (AppManagerKt.getDebugConfig()) {
            var1 = "http://qa-chinese-student.tope365.com/readingRins/";
         } else {
            var1 = "https://chinese-student.tope365.com/readingRins/";
         }

         return var1;
      }

      public final String getProductFAQ(boolean var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.getH5Host());
         var2.append("product_FAQ.html");
         String var3 = var2.toString();
         String var4 = var3;
         if (var1) {
            var2 = new StringBuilder();
            var2.append(var3);
            var2.append("?time=");
            var2.append(this.now());
            var4 = var2.toString();
         }

         return var4;
      }

      public final String getProductIntroduction(boolean var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.getH5Host());
         var2.append("product_introduction.html");
         String var3 = var2.toString();
         String var4 = var3;
         if (var1) {
            var2 = new StringBuilder();
            var2.append(var3);
            var2.append("?time=");
            var2.append(this.now());
            var4 = var2.toString();
         }

         return var4;
      }

      public final String getTaskRuleWithSeven(boolean var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.getH5Host());
         var2.append("giftRules.html");
         String var3 = var2.toString();
         String var4 = var3;
         if (var1) {
            var2 = new StringBuilder();
            var2.append(var3);
            var2.append("?time=");
            var2.append(this.now());
            var4 = var2.toString();
         }

         return var4;
      }

      public final String getTaskRuleWithSex(boolean var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.getH5Host());
         var2.append("rewardRules.html");
         String var3 = var2.toString();
         String var4 = var3;
         if (var1) {
            var2 = new StringBuilder();
            var2.append(var3);
            var2.append("?time=");
            var2.append(this.now());
            var4 = var2.toString();
         }

         return var4;
      }

      public final long now() {
         return System.currentTimeMillis();
      }
   }
}
