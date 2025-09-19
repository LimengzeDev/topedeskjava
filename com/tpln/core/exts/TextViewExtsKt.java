package com.tpln.core.exts;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u001a(\u0010\u0000\u001a\u00020\u0006*\u00020\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¨\u0006\b"},
   d2 = {"highlight", "Landroid/text/SpannableString;", "text", "", "target", "color", "", "Landroid/widget/TextView;", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class TextViewExtsKt {
   public static final SpannableString highlight(String var0, String var1, String var2) {
      if (var0 != null && var1 != null) {
         CharSequence var3 = (CharSequence)var0;
         SpannableString var4 = new SpannableString(var3);
         Pattern var5 = Pattern.compile(var1);
         Intrinsics.checkNotNullExpressionValue(var5, "compile(target)");
         Matcher var6 = var5.matcher(var3);
         Intrinsics.checkNotNullExpressionValue(var6, "pattern.matcher(text)");

         while(var6.find()) {
            var4.setSpan(new ForegroundColorSpan(Color.parseColor(var2)), var6.start(), var6.end(), 33);
         }

         return var4;
      } else {
         return null;
      }
   }

   public static final void highlight(TextView var0, String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var4;
      if (var1 != null && var2 != null) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (!var4) {
         var0 = null;
      }

      if (var0 != null) {
         CharSequence var5 = (CharSequence)var1;
         SpannableString var7 = new SpannableString(var5);
         StringBuilder var6 = new StringBuilder();
         var6.append("");
         var6.append(var2);
         Pattern var8 = Pattern.compile(Pattern.quote(var6.toString()));
         Intrinsics.checkNotNullExpressionValue(var8, "compile(Pattern.quote(\"\" + target))");
         Matcher var9 = var8.matcher(var5);
         Intrinsics.checkNotNullExpressionValue(var9, "pattern.matcher(text)");

         while(var9.find()) {
            var7.setSpan(new ForegroundColorSpan(Color.parseColor(var3)), var9.start(), var9.end(), 33);
         }

         var0.setText((CharSequence)var7);
      }

   }
}
