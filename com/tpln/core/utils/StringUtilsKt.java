package com.tpln.core.utils;

import android.app.Application;
import android.content.ClipboardManager;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000.\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\r\n\u0002\b\n\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u001a\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b\u001a\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003\u001a\u0018\u0010\f\u001a\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u0003\u001a\u0016\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0001\u001a2\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001\u001a4\u0010\u0016\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\b\b\u0001\u0010\u0015\u001a\u00020\u0001\u001a<\u0010\u0017\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\b\b\u0001\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001\u001a2\u0010\u0019\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001\u001a2\u0010\u001a\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001\u001a2\u0010\u001b\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001\u001a2\u0010\u001c\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001\u001a\u0010\u0010\u001e\u001a\u00020\b2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a\u0010\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010!\u001a\u0010\u0010\"\u001a\u00020\b2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a\u0010\u0010#\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010!\u001a\u0010\u0010$\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u0003\u001a\u0010\u0010&\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u0003\u001a\u0010\u0010'\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010\u0003\u001a\u0010\u0010)\u001a\u0004\u0018\u00010\u00032\u0006\u0010*\u001a\u00020\u0003¨\u0006+"},
   d2 = {"calculateWordCount", "", "text", "", "cnSymbolToEnSymbol", "convertBigNumber", "number", "isChinese", "", "copy", "", "content", "getFirstMatcherIndex", "aimContent", "getIsLowerCase", "position", "getSpanBgColors", "Landroid/text/SpannableStringBuilder;", "builder", "startIndex", "endIndex", "color", "getSpanColor", "getSpanColorSize", "sizePx", "getSpanColors", "getSpanColorsAndUnderLine", "getSpanHigtLightColors", "getSpanSize", "sizeDp", "isAllNumber", "isBlank", "cs", "", "isLetter", "isNotBlank", "isPWD", "pass", "isPWD8To16", "isUserName", "name", "toDBC", "input", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class StringUtilsKt {
   public static final int calculateWordCount(String var0) {
      int var2 = 0;
      int var4 = 0;
      int var3;
      if (var0 != null) {
         var3 = var0.length();
      } else {
         var3 = 0;
      }

      int var1 = var2;
      if (var0 != null) {
         var0 = StringsKt.replace$default(var0, ", ", ",", false, 4, (Object)null);
         var1 = var2;
         if (var0 != null) {
            var0 = StringsKt.replace$default(var0, ",", ", ", false, 4, (Object)null);
            var1 = var2;
            if (var0 != null) {
               var2 = 0;

               for(var1 = var4; var1 < var3; var2 = var4) {
                  int var5 = var1;
                  var4 = var2;
                  if (Character.isLetter(var0.charAt(var1))) {
                     while(true) {
                        var4 = var1 + 1;
                        if (var4 >= var3 || var0.charAt(var4) == ' ') {
                           var4 = var2 + 1;
                           var5 = var1;
                           break;
                        }

                        var1 = var4;
                     }
                  }

                  var1 = var5 + 1;
               }

               var1 = var2;
            }
         }
      }

      return var1;
   }

   public static final String cnSymbolToEnSymbol(String var0) throws PatternSyntaxException {
      Intrinsics.checkNotNullParameter(var0, "text");
      CharSequence var5 = (CharSequence)var0;
      var5 = (CharSequence)(new Regex("【")).replace(var5, "[");
      var5 = (CharSequence)(new Regex("】")).replace(var5, "]");
      var0 = (new Regex("！")).replace(var5, "!");
      var0 = Pattern.compile("[『』]").matcher((CharSequence)var0).replaceAll("");
      Intrinsics.checkNotNullExpressionValue(var0, "m.replaceAll(\"\")");
      var5 = (CharSequence)var0;
      int var2 = var5.length() - 1;
      int var1 = 0;
      boolean var3 = false;

      while(var1 <= var2) {
         int var4;
         if (!var3) {
            var4 = var1;
         } else {
            var4 = var2;
         }

         boolean var6;
         if (Intrinsics.compare(var5.charAt(var4), 32) <= 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         if (!var3) {
            if (!var6) {
               var3 = true;
            } else {
               ++var1;
            }
         } else {
            if (!var6) {
               break;
            }

            --var2;
         }
      }

      return var5.subSequence(var1, var2 + 1).toString();
   }

   public static final String convertBigNumber(String var0, boolean var1) {
      double var2;
      if (var0 != null) {
         var2 = Double.parseDouble(var0);
      } else {
         var2 = 0.0;
      }

      String var4;
      StringBuilder var5;
      label82: {
         var4 = "w";
         boolean var10001;
         if (var2 > 10000.0) {
            var2 /= (double)10000;

            try {
               BigDecimal var12 = new BigDecimal(var2);
               var2 = var12.setScale(1, 0).doubleValue();
               var5 = new StringBuilder();
               var5.append(var2);
            } catch (Exception var10) {
               var10001 = false;
               break label82;
            }

            if (var1) {
               var0 = "w";
            } else {
               var0 = "万";
            }

            try {
               var5.append(var0);
               var0 = var5.toString();
            } catch (Exception var9) {
               var10001 = false;
               break label82;
            }
         } else {
            label81: {
               label80: {
                  try {
                     if (!TextUtils.isEmpty((CharSequence)var0)) {
                        break label80;
                     }

                     var5 = new StringBuilder();
                     var5.append('0');
                  } catch (Exception var11) {
                     var10001 = false;
                     break label82;
                  }

                  if (var1) {
                     var0 = "w";
                  } else {
                     var0 = "万";
                  }

                  try {
                     var5.append(var0);
                     var0 = var5.toString();
                     break label81;
                  } catch (Exception var8) {
                     var10001 = false;
                     break label82;
                  }
               }

               try {
                  BigDecimal var13 = new BigDecimal(var0);
                  var0 = var13.stripTrailingZeros().toPlainString();
               } catch (Exception var7) {
                  var10001 = false;
                  break label82;
               }
            }
         }

         try {
            Intrinsics.checkNotNullExpressionValue(var0, "{\n        if (d > 10000)…       }\n\n        }\n    }");
            return var0;
         } catch (Exception var6) {
            var10001 = false;
         }
      }

      var5 = new StringBuilder();
      var5.append('0');
      if (var1) {
         var0 = var4;
      } else {
         var0 = "万";
      }

      var5.append(var0);
      var0 = var5.toString();
      return var0;
   }

   // $FF: synthetic method
   public static String convertBigNumber$default(String var0, boolean var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = false;
      }

      return convertBigNumber(var0, var1);
   }

   public static final void copy(String var0) {
      Intrinsics.checkNotNullParameter(var0, "content");
      Application var5 = AppManagerKt.getApplication();
      Object var8;
      if (var5 != null) {
         var8 = var5.getSystemService("clipboard");
      } else {
         var8 = null;
      }

      ClipboardManager var9 = (ClipboardManager)var8;
      if (var9 != null) {
         CharSequence var6 = (CharSequence)var0;
         int var2 = var6.length() - 1;
         int var1 = 0;
         boolean var3 = false;

         while(var1 <= var2) {
            int var4;
            if (!var3) {
               var4 = var1;
            } else {
               var4 = var2;
            }

            boolean var7;
            if (Intrinsics.compare(var6.charAt(var4), 32) <= 0) {
               var7 = true;
            } else {
               var7 = false;
            }

            if (!var3) {
               if (!var7) {
                  var3 = true;
               } else {
                  ++var1;
               }
            } else {
               if (!var7) {
                  break;
               }

               --var2;
            }
         }

         var9.setText((CharSequence)var6.subSequence(var1, var2 + 1).toString());
      }

   }

   public static final int getFirstMatcherIndex(String var0, String var1) {
      Intrinsics.checkNotNullParameter(var1, "aimContent");
      StringBuilder var4 = new StringBuilder();
      var4.append("\\b");
      var4.append(var1);
      var4.append("\\b");
      Pattern var6 = Pattern.compile(var4.toString());
      byte var3 = -1;
      int var2 = var3;
      if (var0 != null) {
         Matcher var5 = var6.matcher((CharSequence)var0);
         var2 = var3;
         if (var5.find()) {
            var2 = var5.start();
         }
      }

      return var2;
   }

   public static final boolean getIsLowerCase(String var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "text");
      int var3 = var0.length();
      boolean var4 = true;
      int var2 = var1;
      if (var1 >= var3) {
         var2 = var0.length() - 1;
      }

      var1 = var2;
      if (var2 < 0) {
         var1 = 0;
      }

      char var5 = var0.charAt(var1);
      if ('a' > var5 || var5 >= '{') {
         var4 = false;
      }

      return var4;
   }

   public static final SpannableStringBuilder getSpanBgColors(SpannableStringBuilder var0, String var1, int var2, int var3, int var4) {
      SpannableStringBuilder var5 = var0;
      if (var0 == null) {
         var5 = new SpannableStringBuilder((CharSequence)var1);
      }

      if (var4 != 0) {
         var5.setSpan(new BackgroundColorSpan(var4), var2, var3, 33);
      }

      return var5;
   }

   public static final SpannableStringBuilder getSpanColor(SpannableStringBuilder var0, String var1, int var2, int var3, int var4) {
      return getSpanColorSize(var0, var1, var2, var3, var4, 0);
   }

   public static final SpannableStringBuilder getSpanColorSize(SpannableStringBuilder var0, String var1, int var2, int var3, int var4, int var5) {
      SpannableStringBuilder var6 = var0;
      if (var0 == null) {
         var6 = new SpannableStringBuilder((CharSequence)var1);
      }

      if (var4 != 0) {
         label21: {
            Application var7 = AppManagerKt.getApplication();
            if (var7 != null) {
               Resources var8 = var7.getResources();
               if (var8 != null) {
                  var4 = var8.getColor(var4);
                  break label21;
               }
            }

            var4 = 0;
         }

         var6.setSpan(new ForegroundColorSpan(var4), var2, var3 + 1, 33);
      }

      if (var5 != 0) {
         var6.setSpan(new AbsoluteSizeSpan(var5), var2, var3 + 1, 33);
      }

      return var6;
   }

   public static final SpannableStringBuilder getSpanColors(SpannableStringBuilder var0, String var1, int var2, int var3, int var4) {
      SpannableStringBuilder var7 = var0;
      if (var0 == null) {
         var7 = new SpannableStringBuilder((CharSequence)var1);
      }

      int var6 = var7.length();
      int var5 = var3 + 1;
      if (var5 <= var6) {
         var3 = var5;
      }

      var5 = var2;
      if (var2 > var6) {
         var5 = var6 - 1;
      }

      if (var3 > var6) {
         var2 = var6;
      } else {
         var2 = var3;
      }

      if (var4 != 0) {
         var7.setSpan(new ForegroundColorSpan(var4), var5, var2, 33);
      }

      var7.setSpan(new StyleSpan(3), var5, var2, 33);
      return var7;
   }

   public static final SpannableStringBuilder getSpanColorsAndUnderLine(SpannableStringBuilder var0, String var1, int var2, int var3, int var4) {
      SpannableStringBuilder var7 = var0;
      if (var0 == null) {
         var7 = new SpannableStringBuilder((CharSequence)var1);
      }

      int var6 = var7.length();
      int var5 = var3 + 1;
      if (var5 <= var6) {
         var3 = var5;
      }

      var5 = var2;
      if (var2 > var6) {
         var5 = var6 - 1;
      }

      if (var3 > var6) {
         var2 = var6;
      } else {
         var2 = var3;
      }

      var7.setSpan(new UnderlineSpan(), var5, var2, 33);
      if (var4 != 0) {
         var7.setSpan(new ForegroundColorSpan(var4), var5, var2, 33);
      }

      return var7;
   }

   public static final SpannableStringBuilder getSpanHigtLightColors(SpannableStringBuilder var0, String var1, int var2, int var3, int var4) {
      SpannableStringBuilder var5 = var0;
      if (var0 == null) {
         var5 = new SpannableStringBuilder((CharSequence)var1);
      }

      if (var4 != 0) {
         var5.setSpan(new ForegroundColorSpan(var4), var2, var3, 33);
      }

      return var5;
   }

   public static final SpannableStringBuilder getSpanSize(SpannableStringBuilder var0, String var1, int var2, int var3, int var4) {
      return getSpanColorSize(var0, var1, var2, var3, 0, var4);
   }

   public static final boolean isAllNumber(String var0) {
      Pattern var2 = Pattern.compile("[0-9]*");
      boolean var1;
      if (var0 != null) {
         var1 = var2.matcher((CharSequence)var0).matches();
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isBlank(CharSequence var0) {
      if (var0 != null) {
         boolean var1;
         if (var0.length() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (!var1) {
            for(int var2 = 0; var2 < var0.length(); ++var2) {
               if (!Character.isWhitespace(var0.charAt(var2))) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   public static final boolean isLetter(String var0) {
      Pattern var2 = Pattern.compile("[a-zA-Z]+");
      boolean var1;
      if (var0 != null) {
         var1 = var2.matcher((CharSequence)var0).matches();
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isNotBlank(CharSequence var0) {
      return isBlank(var0) ^ true;
   }

   public static final boolean isPWD(String var0) {
      Pattern var2 = Pattern.compile("^[a-zA-Z0-9]{6,16}$");
      boolean var1;
      if (var0 != null) {
         var1 = var2.matcher((CharSequence)var0).matches();
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isPWD8To16(String var0) {
      CharSequence var2 = (CharSequence)var0;
      boolean var1;
      if (TextUtils.isEmpty(var2)) {
         var1 = false;
      } else {
         Pattern var3 = Pattern.compile("^(?![0-9]+$)(?![a-zA-Z]+$)[0-9A-Za-z]{8,16}$");
         Intrinsics.checkNotNull(var0);
         var1 = var3.matcher(var2).matches();
      }

      return var1;
   }

   public static final boolean isUserName(String var0) {
      Pattern var2 = Pattern.compile("^[a-zA-Z0-9]+$");
      boolean var1;
      if (var0 != null) {
         var1 = var2.matcher((CharSequence)var0).matches();
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final String toDBC(String var0) {
      Intrinsics.checkNotNullParameter(var0, "input");
      char[] var4 = var0.toCharArray();
      Intrinsics.checkNotNullExpressionValue(var4, "this as java.lang.String).toCharArray()");
      int var3 = var4.length;

      for(int var1 = 0; var1 < var3; ++var1) {
         if (var4[var1] == 12288) {
            var4[var1] = ' ';
         } else {
            char var2 = var4[var1];
            boolean var5;
            if ('！' <= var2 && var2 < '｟') {
               var5 = true;
            } else {
               var5 = false;
            }

            if (var5) {
               var4[var1] -= 'ﻠ';
            }
         }
      }

      return new String(var4);
   }
}
