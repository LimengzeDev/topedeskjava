package com.tpln.core.utils.multilanguage;

import android.app.Application;
import android.content.res.Resources;
import com.tpln.core.R.string;
import com.tpln.core.utils.AppManagerKt;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"},
   d2 = {"Lcom/tpln/core/utils/multilanguage/LanguageType;", "", "value", "", "simpleName", "", "languageName", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getLanguageName", "()Ljava/lang/String;", "getSimpleName", "getValue", "()I", "SIMPLIFIED_CHINESE", "TRADITIONAL_CHINESE", "US", "TH", "HK", "JAPAN", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public enum LanguageType {
   private static final LanguageType[] $VALUES;
   HK,
   JAPAN,
   SIMPLIFIED_CHINESE,
   TH,
   TRADITIONAL_CHINESE,
   US;

   private final String languageName;
   private final String simpleName;
   private final int value;

   // $FF: synthetic method
   private static final LanguageType[] $values() {
      return new LanguageType[]{SIMPLIFIED_CHINESE, TRADITIONAL_CHINESE, US, TH, HK, JAPAN};
   }

   static {
      Application var0;
      Object var1;
      Resources var3;
      String var4;
      label54: {
         var0 = AppManagerKt.getApplication();
         var1 = null;
         if (var0 != null) {
            var3 = var0.getResources();
            if (var3 != null) {
               var4 = var3.getString(string.lauguage_type_zhcn);
               break label54;
            }
         }

         var4 = null;
      }

      label49: {
         SIMPLIFIED_CHINESE = new LanguageType("SIMPLIFIED_CHINESE", 0, 1, "zh_CN", var4);
         var0 = AppManagerKt.getApplication();
         if (var0 != null) {
            var3 = var0.getResources();
            if (var3 != null) {
               var4 = var3.getString(string.lauguage_type_zhtw);
               break label49;
            }
         }

         var4 = null;
      }

      label44: {
         TRADITIONAL_CHINESE = new LanguageType("TRADITIONAL_CHINESE", 1, 2, "zh_TW", var4);
         var0 = AppManagerKt.getApplication();
         if (var0 != null) {
            var3 = var0.getResources();
            if (var3 != null) {
               var4 = var3.getString(string.lauguage_type_enus);
               break label44;
            }
         }

         var4 = null;
      }

      label39: {
         US = new LanguageType("US", 2, 3, "en_US", var4);
         var0 = AppManagerKt.getApplication();
         if (var0 != null) {
            var3 = var0.getResources();
            if (var3 != null) {
               var4 = var3.getString(string.lauguage_type_thth);
               break label39;
            }
         }

         var4 = null;
      }

      label34: {
         TH = new LanguageType("TH", 3, 4, "th_TH", var4);
         var0 = AppManagerKt.getApplication();
         if (var0 != null) {
            var3 = var0.getResources();
            if (var3 != null) {
               var4 = var3.getString(string.lauguage_type_zhhk);
               break label34;
            }
         }

         var4 = null;
      }

      HK = new LanguageType("HK", 4, 5, "zh_HK", var4);
      Application var2 = AppManagerKt.getApplication();
      var4 = (String)var1;
      if (var2 != null) {
         Resources var5 = var2.getResources();
         var4 = (String)var1;
         if (var5 != null) {
            var4 = var5.getString(string.lauguage_type_jajp);
         }
      }

      JAPAN = new LanguageType("JAPAN", 5, 6, "ja_JP", var4);
      $VALUES = $values();
   }

   private LanguageType(int var3, String var4, String var5) {
      this.value = var3;
      this.simpleName = var4;
      this.languageName = var5;
   }

   public final String getLanguageName() {
      return this.languageName;
   }

   public final String getSimpleName() {
      return this.simpleName;
   }

   public final int getValue() {
      return this.value;
   }
}
