package com.tpln.core.utils.function;

import android.text.TextUtils;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.PadType;
import kotlin.Metadata;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0006\u0010\u0003\u001a\u00020\u0001\u001a\u0006\u0010\u0004\u001a\u00020\u0001\u001a\u0006\u0010\u0005\u001a\u00020\u0001\u001a\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u0006\u0010\u0007\u001a\u00020\u0001\u001a\u0006\u0010\b\u001a\u00020\u0001\u001a\u0006\u0010\t\u001a\u00020\u0001\u001a\u0006\u0010\n\u001a\u00020\u0001\u001a\u0006\u0010\u000b\u001a\u00020\u0001\u001a\u0006\u0010\f\u001a\u00020\u0001\u001a\u0006\u0010\r\u001a\u00020\u0001¨\u0006\u000e"},
   d2 = {"isCNLiveUser", "", "isChildAgeStage", "isCnPromotion", "isHKChina", "isHKInternational", "isHideFilm", "isHighSchoolAgeStage", "isMiddleSchoolAgeStage", "isPayBookOpen", "isPopularAgeStage", "isPrimarySchoolAgeStage", "isTextwinMiddle", "isTextwinPrimary", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class FunctionsKt {
   public static final boolean isCNLiveUser() {
      return TextUtils.equals((CharSequence)TPSKV.INSTANCE.getProductType(), (CharSequence)IChineseAgeStage.CN_LIVE.getAgeStage());
   }

   public static final boolean isChildAgeStage() {
      boolean var0;
      if (!TextUtils.equals((CharSequence)TPSKV.INSTANCE.getProductType(), (CharSequence)IEnglishAgeStage.CHILD.getAgeStage()) && !TextUtils.equals((CharSequence)TPSKV.INSTANCE.getProductType(), (CharSequence)IChineseAgeStage.CHILD.getAgeStage())) {
         var0 = false;
      } else {
         var0 = true;
      }

      return var0;
   }

   public static final boolean isCnPromotion() {
      return TextUtils.equals((CharSequence)TPSKV.INSTANCE.getProductType(), (CharSequence)IChineseAgeStage.CN_PROMOTION.getAgeStage());
   }

   public static final boolean isHKChina() {
      return StringsKt.startsWith$default(TPSKV.INSTANCE.getUserRole(), "CN_zh_CN", false, 2, (Object)null);
   }

   public static final boolean isHKInternational() {
      return StringsKt.startsWith$default(TPSKV.INSTANCE.getUserRole(), "GJ_en_US", false, 2, (Object)null);
   }

   public static final boolean isHideFilm() {
      boolean var0;
      if (isChildAgeStage() || AppManagerKt.getDeviceType() == PadType.I5 && isPrimarySchoolAgeStage()) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static final boolean isHighSchoolAgeStage() {
      boolean var0;
      if (!TextUtils.equals((CharSequence)TPSKV.INSTANCE.getProductType(), (CharSequence)IEnglishAgeStage.HIGH_SCHOOL.getAgeStage()) && !TextUtils.equals((CharSequence)TPSKV.INSTANCE.getProductType(), (CharSequence)IChineseAgeStage.HIGH_SCHOOL.getAgeStage())) {
         var0 = false;
      } else {
         var0 = true;
      }

      return var0;
   }

   public static final boolean isMiddleSchoolAgeStage() {
      boolean var0;
      if (!TextUtils.equals((CharSequence)TPSKV.INSTANCE.getProductType(), (CharSequence)IEnglishAgeStage.MIDDLE_SCHOOL.getAgeStage()) && !TextUtils.equals((CharSequence)TPSKV.INSTANCE.getProductType(), (CharSequence)IChineseAgeStage.MIDDLE_SCHOOL.getAgeStage())) {
         var0 = false;
      } else {
         var0 = true;
      }

      return var0;
   }

   public static final boolean isPayBookOpen() {
      return TextUtils.equals((CharSequence)TPSKV.INSTANCE.getProductType(), (CharSequence)IChineseAgeStage.PAY_BOOK.getAgeStage());
   }

   public static final boolean isPopularAgeStage() {
      boolean var0;
      if (!TextUtils.equals((CharSequence)TPSKV.INSTANCE.getProductType(), (CharSequence)IEnglishAgeStage.POPULAR.getAgeStage()) && !TextUtils.equals((CharSequence)TPSKV.INSTANCE.getProductType(), (CharSequence)IChineseAgeStage.POPULAR.getAgeStage()) && !isPayBookOpen()) {
         var0 = false;
      } else {
         var0 = true;
      }

      return var0;
   }

   public static final boolean isPrimarySchoolAgeStage() {
      boolean var0;
      if (!TextUtils.equals((CharSequence)TPSKV.INSTANCE.getProductType(), (CharSequence)IEnglishAgeStage.PRIMARY_SCHOOL.getAgeStage()) && !TextUtils.equals((CharSequence)TPSKV.INSTANCE.getProductType(), (CharSequence)IChineseAgeStage.PRIMARY_SCHOOL.getAgeStage())) {
         var0 = false;
      } else {
         var0 = true;
      }

      return var0;
   }

   public static final boolean isTextwinMiddle() {
      return TextUtils.equals((CharSequence)TPSKV.INSTANCE.getProductType(), (CharSequence)IChineseAgeStage.TEXTWINS_MIDDLE.getAgeStage());
   }

   public static final boolean isTextwinPrimary() {
      return TextUtils.equals((CharSequence)TPSKV.INSTANCE.getProductType(), (CharSequence)IChineseAgeStage.TEXTWINS_PRIMARY.getAgeStage());
   }
}
