package com.tpln.core.exts;

import android.text.TextUtils;
import com.tpln.core.utils.AppManagerKt;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(
   d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0001\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0001\u001a\n\u0010\u0006\u001a\u00020\u0004*\u00020\u0001\u001a\n\u0010\u0007\u001a\u00020\u0004*\u00020\u0001¨\u0006\b"},
   d2 = {"empty", "", "Lkotlin/String$Companion;", "isAllNumBer", "", "isEmail", "isPhoneNum", "isSpace", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class StringKt {
   public static final String empty(StringCompanionObject var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return "";
   }

   public static final boolean isAllNumBer(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return Pattern.compile("[0-9]*").matcher((CharSequence)var0).matches();
   }

   public static final boolean isEmail(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return Pattern.compile("^(\\w+([-.][A-Za-z0-9]+)*){3,18}@\\w+([-.][A-Za-z0-9]+)*\\.\\w+([-.][A-Za-z0-9]+)*$").matcher((CharSequence)var0).matches();
   }

   public static final boolean isPhoneNum(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Pattern var1;
      if (AppManagerKt.isInternationChannel()) {
         var1 = Pattern.compile("^[0-9]{6,20}$");
      } else {
         var1 = Pattern.compile("^[0-9]{11}$");
      }

      return var1.matcher((CharSequence)var0).matches();
   }

   public static final boolean isSpace(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      CharSequence var4 = (CharSequence)var0;
      boolean var2 = TextUtils.isEmpty(var4);
      boolean var3 = false;
      if (var2) {
         var2 = true;
      } else {
         int var1 = 0;

         while(true) {
            var2 = var3;
            if (var1 >= var4.length()) {
               break;
            }

            if (Character.isWhitespace(var4.charAt(var1))) {
               return true;
            }

            ++var1;
         }
      }

      return var2;
   }
}
