package com.tpln.core.utils.multilanguage;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.PadType;
import com.tpln.core.utils.ViewUtilsKt;
import com.tpln.core.utils.international.InternationalConfig;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u001a\b\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\b\u0010\u0007\u001a\u00020\u0006H\u0002\u001a\u0006\u0010\b\u001a\u00020\t\u001a\u0006\u0010\n\u001a\u00020\u0006\u001a\u0006\u0010\u000b\u001a\u00020\u0006\u001a\b\u0010\f\u001a\u00020\u0006H\u0002\u001a\u0006\u0010\r\u001a\u00020\u000e\u001a\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"},
   d2 = {"languageType", "", "attachLanguageContext", "Landroid/content/Context;", "context", "defaultLanguageByCountryCode", "Ljava/util/Locale;", "getCurrentLanguageLocale", "getCurrentLanguageType", "", "getCurrentUserSettingLanguage", "getSystemLocale", "setLanguageByCountryCode", "updateApplication", "", "updateResources", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class LanguageUtilKt {
   public static final String languageType = "languageType";

   public static final Context attachLanguageContext(Context var0) {
      return updateResources(var0);
   }

   private static final Locale defaultLanguageByCountryCode() {
      Locale var0;
      if (!AppManagerKt.isInternationChannel() && !AppManagerKt.isFrenchInternationChannel()) {
         TPSKV.INSTANCE.setLanguage(LanguageType.SIMPLIFIED_CHINESE.getSimpleName());
         var0 = Locale.SIMPLIFIED_CHINESE;
         Intrinsics.checkNotNullExpressionValue(var0, "{\n        TPSKV.setLangu….SIMPLIFIED_CHINESE\n    }");
      } else {
         if (Intrinsics.areEqual(TPSKV.INSTANCE.getCountryCode(), "TW")) {
            TPSKV.INSTANCE.setLanguage(LanguageType.TRADITIONAL_CHINESE.getSimpleName());
            var0 = Locale.TRADITIONAL_CHINESE;
         } else {
            TPSKV.INSTANCE.setLanguage(LanguageType.US.getSimpleName());
            var0 = Locale.US;
         }

         Intrinsics.checkNotNullExpressionValue(var0, "{\n        if (TPSKV.getC…Locale.US\n        }\n    }");
      }

      return var0;
   }

   private static final Locale getCurrentLanguageLocale() {
      String var1 = TPSKV.INSTANCE.getLanguage();
      boolean var0;
      if (Intrinsics.areEqual(var1, "")) {
         var0 = true;
      } else {
         var0 = Intrinsics.areEqual(var1, "0");
      }

      Locale var2;
      if (var0) {
         var2 = getSystemLocale();
      } else if (Intrinsics.areEqual(var1, LanguageType.SIMPLIFIED_CHINESE.getSimpleName())) {
         var2 = Locale.SIMPLIFIED_CHINESE;
         Intrinsics.checkNotNullExpressionValue(var2, "SIMPLIFIED_CHINESE");
      } else if (Intrinsics.areEqual(var1, LanguageType.TRADITIONAL_CHINESE.getSimpleName())) {
         if (!Intrinsics.areEqual(TPSKV.INSTANCE.getCountryCode(), "MO") && !Intrinsics.areEqual(TPSKV.INSTANCE.getCountryCode(), "HK")) {
            var2 = Locale.TRADITIONAL_CHINESE;
         } else {
            var2 = new Locale("zh", "TH");
         }

         Intrinsics.checkNotNullExpressionValue(var2, "{\n            if (TPSKV.…E\n            }\n        }");
      } else if (Intrinsics.areEqual(var1, LanguageType.US.getSimpleName())) {
         var2 = Locale.US;
         Intrinsics.checkNotNullExpressionValue(var2, "US");
      } else if (Intrinsics.areEqual(var1, LanguageType.TH.getSimpleName())) {
         var2 = new Locale("th", "TH");
      } else if (Intrinsics.areEqual(var1, LanguageType.HK.getSimpleName())) {
         var2 = new Locale("zh", "HK");
      } else if (Intrinsics.areEqual(var1, LanguageType.JAPAN.getSimpleName())) {
         var2 = new Locale("ja", "JP");
      } else {
         var2 = Locale.US;
         Intrinsics.checkNotNullExpressionValue(var2, "US");
      }

      return var2;
   }

   public static final int getCurrentLanguageType() {
      String var4 = TPSKV.INSTANCE.getLanguage();
      LanguageType[] var5 = LanguageType.values();
      int var2 = var5.length;
      byte var1 = 0;
      int var0 = 0;

      LanguageType var3;
      while(true) {
         if (var0 >= var2) {
            var3 = null;
            break;
         }

         var3 = var5[var0];
         if (Intrinsics.areEqual(var3.getSimpleName(), var4)) {
            break;
         }

         ++var0;
      }

      var0 = var1;
      if (var3 != null) {
         var0 = var3.getValue();
      }

      return var0;
   }

   public static final Locale getCurrentUserSettingLanguage() {
      String var6 = getSystemLocale().toString();
      Intrinsics.checkNotNullExpressionValue(var6, "systemLocale.toString()");
      LanguageType[] var7 = LanguageType.values();
      int var1 = var7.length;
      int var0 = 0;

      LanguageType var4;
      String var5;
      while(true) {
         var5 = null;
         if (var0 >= var1) {
            var4 = null;
            break;
         }

         var4 = var7[var0];
         if (TextUtils.equals((CharSequence)var4.getSimpleName(), (CharSequence)var6)) {
            break;
         }

         ++var0;
      }

      String var11 = TPSKV.INSTANCE.getLanguage();
      if ((var4 != null || !TextUtils.isEmpty((CharSequence)var11)) && AppManagerKt.isInternationChannel() && (AppManagerKt.getDeviceType() == PadType.I4 || AppManagerKt.getDeviceType() == PadType.I5NORMAL)) {
         StringBuilder var9;
         TPSKV var13;
         if (TPSKV.INSTANCE.getLanguageType()) {
            var13 = TPSKV.INSTANCE;
            var9 = new StringBuilder();
            var9.append(TPSKV.INSTANCE.getStudentId());
            var9.append("languageType");
            var13.setUserSetLanguage(var9.toString(), TPSKV.INSTANCE.getToLanguageSetType());
         }

         var13 = TPSKV.INSTANCE;
         var9 = new StringBuilder();
         var9.append(TPSKV.INSTANCE.getStudentId());
         var9.append("languageType");
         int var3 = var13.getUserSetLanguage(var9.toString());
         var7 = LanguageType.values();
         int var2 = var7.length;
         var0 = 0;

         while(true) {
            var4 = var5;
            if (var0 < var2) {
               var4 = var7[var0];
               boolean var8;
               if (var4.getValue() == var3) {
                  var8 = true;
               } else {
                  var8 = false;
               }

               if (!var8) {
                  ++var0;
                  continue;
               }
            }

            if (AppManagerKt.getDeviceAllType() != PadType.I4IEnglish && AppManagerKt.getDeviceAllType() != PadType.I4IChinese) {
               if (AppManagerKt.getDeviceAllType() == PadType.I4International || AppManagerKt.getDeviceAllType() == PadType.I5NORMAL) {
                  var5 = var6;
                  if (var4 != null) {
                     var5 = var4.getSimpleName();
                     if (var5 == null) {
                        var5 = var6;
                     }
                  }

                  CharSequence var10 = (CharSequence)var5;
                  Locale var12;
                  if (TextUtils.equals(var10, (CharSequence)Locale.SIMPLIFIED_CHINESE.toString())) {
                     TPSKV.INSTANCE.setLanguage(LanguageType.SIMPLIFIED_CHINESE.getSimpleName());
                     var12 = Locale.SIMPLIFIED_CHINESE;
                     Intrinsics.checkNotNullExpressionValue(var12, "SIMPLIFIED_CHINESE");
                     return var12;
                  }

                  if (InternationalConfig.getStatus("isSelectTWLanguage") && TextUtils.equals(var10, (CharSequence)Locale.TRADITIONAL_CHINESE.toString())) {
                     TPSKV.INSTANCE.setLanguage(LanguageType.TRADITIONAL_CHINESE.getSimpleName());
                     var12 = Locale.TRADITIONAL_CHINESE;
                     Intrinsics.checkNotNullExpressionValue(var12, "TRADITIONAL_CHINESE");
                     return var12;
                  }

                  if (InternationalConfig.getStatus("isSelectEngLanguage") && TextUtils.equals(var10, (CharSequence)Locale.US.toString())) {
                     TPSKV.INSTANCE.setLanguage(LanguageType.US.getSimpleName());
                     var12 = Locale.US;
                     Intrinsics.checkNotNullExpressionValue(var12, "US");
                     return var12;
                  }

                  if (InternationalConfig.getStatus("isSelectTHLanguage") && TextUtils.equals(var10, (CharSequence)(new Locale("th", "TH")).toString())) {
                     TPSKV.INSTANCE.setLanguage(LanguageType.TH.getSimpleName());
                     return new Locale("th", "TH");
                  }

                  if (InternationalConfig.getStatus("isSelectHKLanguage") && TextUtils.equals(var10, (CharSequence)(new Locale("zh", "HK")).toString())) {
                     TPSKV.INSTANCE.setLanguage(LanguageType.HK.getSimpleName());
                     return new Locale("zh", "HK");
                  }

                  if (InternationalConfig.getStatus("isSelectJPLanguage") && TextUtils.equals(var10, (CharSequence)(new Locale("ja", "JP")).toString())) {
                     TPSKV.INSTANCE.setLanguage(LanguageType.JAPAN.getSimpleName());
                     var12 = Locale.JAPANESE;
                     Intrinsics.checkNotNullExpressionValue(var12, "JAPANESE");
                     return var12;
                  }

                  defaultLanguageByCountryCode();
               }
               break;
            }

            if (var4 != null) {
               if (TextUtils.equals((CharSequence)var4.getSimpleName(), (CharSequence)LanguageType.SIMPLIFIED_CHINESE.getSimpleName())) {
                  TPSKV.INSTANCE.setLanguage(var4.getSimpleName());
                  return getCurrentLanguageLocale();
               }

               if (TextUtils.equals((CharSequence)var4.getSimpleName(), (CharSequence)LanguageType.TRADITIONAL_CHINESE.getSimpleName()) && InternationalConfig.getStatus("isSelectTWLanguage") || TextUtils.equals((CharSequence)var4.getSimpleName(), (CharSequence)LanguageType.US.getSimpleName()) && InternationalConfig.getStatus("isSelectEngLanguage") || TextUtils.equals((CharSequence)var4.getSimpleName(), (CharSequence)LanguageType.TH.getSimpleName()) && InternationalConfig.getStatus("isSelectTHLanguage") || TextUtils.equals((CharSequence)var4.getSimpleName(), (CharSequence)LanguageType.HK.getSimpleName()) && InternationalConfig.getStatus("isSelectHKLanguage") || TextUtils.equals((CharSequence)var4.getSimpleName(), (CharSequence)LanguageType.JAPAN.getSimpleName()) && InternationalConfig.getStatus("isSelectJPLanguage")) {
                  TPSKV.INSTANCE.setLanguage(var4.getSimpleName());
                  return getCurrentLanguageLocale();
               }
            }

            setLanguageByCountryCode();
            break;
         }
      }

      return defaultLanguageByCountryCode();
   }

   public static final Locale getSystemLocale() {
      Locale var0;
      if (VERSION.SDK_INT >= 24) {
         var0 = LocaleList.getDefault().get(0);
         Intrinsics.checkNotNullExpressionValue(var0, "{\n    LocaleList.getDefault().get(0)\n}");
      } else {
         var0 = Locale.getDefault();
         Intrinsics.checkNotNullExpressionValue(var0, "{\n    Locale.getDefault()\n}");
      }

      return var0;
   }

   private static final Locale setLanguageByCountryCode() {
      Locale var0;
      if (InternationalConfig.getStatus("isSelectTWLanguage") && Intrinsics.areEqual(TPSKV.INSTANCE.getCountryCode(), "TW")) {
         TPSKV.INSTANCE.setLanguage(LanguageType.TRADITIONAL_CHINESE.getSimpleName());
         var0 = Locale.TRADITIONAL_CHINESE;
         Intrinsics.checkNotNullExpressionValue(var0, "{\n        TPSKV.setLangu…TRADITIONAL_CHINESE\n    }");
      } else if (InternationalConfig.getStatus("isSelectTHLanguage") && Intrinsics.areEqual(TPSKV.INSTANCE.getCountryCode(), "TH")) {
         TPSKV.INSTANCE.setLanguage(LanguageType.TH.getSimpleName());
         var0 = new Locale("th", "TH");
      } else if (InternationalConfig.getStatus("isSelectEngLanguage") && Intrinsics.areEqual(TPSKV.INSTANCE.getCountryCode(), "US")) {
         TPSKV.INSTANCE.setLanguage(LanguageType.US.getSimpleName());
         var0 = Locale.US;
         Intrinsics.checkNotNullExpressionValue(var0, "{\n        TPSKV.setLangu…)\n        Locale.US\n    }");
      } else if (InternationalConfig.getStatus("isSelectHKLanguage") && Intrinsics.areEqual(TPSKV.INSTANCE.getCountryCode(), "HK")) {
         TPSKV.INSTANCE.setLanguage(LanguageType.HK.getSimpleName());
         var0 = new Locale("zh", "HK");
      } else if (InternationalConfig.getStatus("isSelectJPLanguage") && Intrinsics.areEqual(TPSKV.INSTANCE.getCountryCode(), "JP")) {
         TPSKV.INSTANCE.setLanguage(LanguageType.JAPAN.getSimpleName());
         var0 = new Locale("ja", "JP");
      } else {
         var0 = defaultLanguageByCountryCode();
      }

      return var0;
   }

   public static final void updateApplication() {
      Application var0 = AppManagerKt.getApplication();
      Context var3;
      if (var0 != null) {
         var3 = var0.getApplicationContext();
      } else {
         var3 = null;
      }

      if (var3 != null) {
         Resources var1 = var3.getResources();
         if (var1 != null) {
            Configuration var4 = var1.getConfiguration();
            if (var4 != null) {
               Locale var2 = getCurrentUserSettingLanguage();
               if (VERSION.SDK_INT >= 24) {
                  var4.setLocale(var2);
                  var4.setLocales(new LocaleList(new Locale[]{var2}));
                  var3.createConfigurationContext(var4);
               } else {
                  var4.setLocale(var2);
               }

               Resources var5 = var3.getResources();
               if (var5 != null) {
                  Intrinsics.checkNotNullExpressionValue(var5, "resources");
                  var5.updateConfiguration(var4, var5.getDisplayMetrics());
               }
            }
         }
      }

      ViewUtilsKt.updateLayoutInflater();
   }

   private static final Context updateResources(Context var0) {
      if (var0 != null) {
         Resources var2 = var0.getResources();
         Locale var1 = getCurrentUserSettingLanguage();
         Configuration var3 = new Configuration(var2.getConfiguration());
         var3.setLocale(var1);
         var0 = var0.createConfigurationContext(var3);
      } else {
         var0 = null;
      }

      return var0;
   }
}
