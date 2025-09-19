package com.tpln.core.utils;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import com.tpln.core.utils.multilanguage.LanguageUtilKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\rJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u000bH\u0007J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0001\u0010\u0019\u001a\u00020\u000bH\u0007J\n\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0002J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u00122\b\b\u0001\u0010\u001e\u001a\u00020\u000bH\u0007J\u001f\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010 2\b\b\u0001\u0010\u0019\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010!J\u001c\u0010\"\u001a\u0004\u0018\u00010\u00122\b\b\u0001\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020%H\u0007J\u001c\u0010\"\u001a\u0004\u0018\u00010\u00122\b\b\u0001\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000bH\u0007J1\u0010\"\u001a\u0004\u0018\u00010\u00122\b\b\u0001\u0010#\u001a\u00020\u000b2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0002\u0010(J\u001e\u0010\"\u001a\u0004\u0018\u00010\u00122\b\b\u0001\u0010#\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u0012H\u0007J,\u0010\"\u001a\u0004\u0018\u00010\u00122\b\b\u0001\u0010#\u001a\u00020\u000b2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0012H\u0007J<\u0010\"\u001a\u0004\u0018\u00010\u00122\b\b\u0001\u0010#\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u00122\b\u0010'\u001a\u0004\u0018\u00010\u00122\b\u0010)\u001a\u0004\u0018\u00010\u00122\b\u0010*\u001a\u0004\u0018\u00010\u0012H\u0007R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"},
   d2 = {"Lcom/tpln/core/utils/ResourceUtils;", "", "()V", "isChange", "", "()Z", "setChange", "(Z)V", "resources", "Landroid/content/res/Resources;", "getColor", "", "colorId", "(I)Ljava/lang/Integer;", "getDimens", "dimensId", "getDrawable", "drawableName", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "getDrawale", "Landroid/graphics/drawable/Drawable;", "resId", "getIntArray", "", "arrayId", "getResource", "getScreenWidth", "()Ljava/lang/Integer;", "getString", "strId", "getStringArray", "", "(I)[Ljava/lang/String;", "stringFormat", "str", "value", "", "value1", "value2", "(ILjava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "value3", "value4", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ResourceUtils {
   public static final ResourceUtils INSTANCE = new ResourceUtils();
   private static volatile boolean isChange = true;
   private static Resources resources;

   private ResourceUtils() {
   }

   @JvmStatic
   public static final Integer getColor(int var0) {
      Resources var1 = INSTANCE.getResource();
      Integer var2;
      if (var1 != null) {
         var2 = var1.getColor(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   @JvmStatic
   public static final Integer getDimens(int var0) {
      Resources var1 = INSTANCE.getResource();
      Integer var2;
      if (var1 != null) {
         var2 = (int)var1.getDimension(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   @JvmStatic
   public static final Integer getDrawable(String var0) {
      Intrinsics.checkNotNullParameter(var0, "drawableName");
      Resources var1 = INSTANCE.getResource();
      Integer var2;
      if (var1 != null) {
         var2 = var1.getIdentifier(var0, "drawable", AppManagerKt.getAppPackageName());
      } else {
         var2 = null;
      }

      return var2;
   }

   @JvmStatic
   public static final Drawable getDrawale(int var0) {
      Resources var1 = INSTANCE.getResource();
      Drawable var2;
      if (var1 != null) {
         var2 = var1.getDrawable(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   @JvmStatic
   public static final int[] getIntArray(int var0) {
      Resources var1 = INSTANCE.getResource();
      int[] var2;
      if (var1 != null) {
         var2 = var1.getIntArray(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   private final Resources getResource() {
      if (isChange) {
         boolean var1 = Intrinsics.areEqual(AppManagerKt.isPlugin(), true);
         Object var4 = null;
         Resources var2;
         Application var3;
         if (var1) {
            var3 = AppManagerKt.getApplication();
            var2 = (Resources)var4;
            if (var3 != null) {
               var2 = var3.getResources();
            }
         } else {
            var3 = AppManagerKt.getApplication();
            var2 = (Resources)var4;
            if (var3 != null) {
               Context var5;
               if (!AppManagerKt.isInternationChannel() && !AppManagerKt.isFrenchInternationChannel()) {
                  var5 = var3.getApplicationContext();
               } else {
                  var5 = LanguageUtilKt.attachLanguageContext(var3.getApplicationContext());
               }

               var2 = (Resources)var4;
               if (var5 != null) {
                  var2 = var5.getResources();
               }
            }
         }

         resources = var2;
         isChange = false;
      }

      return resources;
   }

   @JvmStatic
   public static final Integer getScreenWidth() {
      Resources var0 = INSTANCE.getResource();
      Integer var2;
      if (var0 != null) {
         DisplayMetrics var1 = var0.getDisplayMetrics();
         if (var1 != null) {
            var2 = var1.widthPixels;
            return var2;
         }
      }

      var2 = null;
      return var2;
   }

   @JvmStatic
   public static final String getString(int var0) {
      Resources var1 = INSTANCE.getResource();
      String var2;
      if (var1 != null) {
         var2 = var1.getString(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   @JvmStatic
   public static final String[] getStringArray(int var0) {
      Resources var1 = INSTANCE.getResource();
      String[] var2;
      if (var1 != null) {
         var2 = var1.getStringArray(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   @JvmStatic
   public static final String stringFormat(int var0, float var1) {
      String var2 = getString(var0);
      if (var2 != null) {
         StringCompanionObject var3 = StringCompanionObject.INSTANCE;
         var2 = String.format(var2, Arrays.copyOf(new Object[]{var1}, 1));
         Intrinsics.checkNotNullExpressionValue(var2, "format(format, *args)");
         return var2;
      } else {
         return null;
      }
   }

   @JvmStatic
   public static final String stringFormat(int var0, int var1) {
      String var2 = getString(var0);
      if (var2 != null) {
         StringCompanionObject var3 = StringCompanionObject.INSTANCE;
         var2 = String.format(var2, Arrays.copyOf(new Object[]{var1}, 1));
         Intrinsics.checkNotNullExpressionValue(var2, "format(format, *args)");
         return var2;
      } else {
         return null;
      }
   }

   @JvmStatic
   public static final String stringFormat(int var0, Integer var1, Integer var2) {
      String var4 = getString(var0);
      if (var4 != null) {
         StringCompanionObject var3 = StringCompanionObject.INSTANCE;
         String var5 = String.format(var4, Arrays.copyOf(new Object[]{var1, var2}, 2));
         Intrinsics.checkNotNullExpressionValue(var5, "format(format, *args)");
         return var5;
      } else {
         return null;
      }
   }

   @JvmStatic
   public static final String stringFormat(int var0, String var1) {
      String var2 = getString(var0);
      if (var2 != null) {
         StringCompanionObject var3 = StringCompanionObject.INSTANCE;
         var1 = String.format(var2, Arrays.copyOf(new Object[]{var1}, 1));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         return var1;
      } else {
         return null;
      }
   }

   @JvmStatic
   public static final String stringFormat(int var0, String var1, String var2) {
      String var4 = getString(var0);
      if (var4 != null) {
         StringCompanionObject var3 = StringCompanionObject.INSTANCE;
         var1 = String.format(var4, Arrays.copyOf(new Object[]{var1, var2}, 2));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         return var1;
      } else {
         return null;
      }
   }

   @JvmStatic
   public static final String stringFormat(int var0, String var1, String var2, String var3, String var4) {
      String var5 = getString(var0);
      if (var5 != null) {
         StringCompanionObject var6 = StringCompanionObject.INSTANCE;
         var1 = String.format(var5, Arrays.copyOf(new Object[]{var1, var2, var3, var4}, 4));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         return var1;
      } else {
         return null;
      }
   }

   // $FF: synthetic method
   public static String stringFormat$default(int var0, Integer var1, Integer var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var1 = null;
      }

      if ((var3 & 4) != 0) {
         var2 = null;
      }

      return stringFormat(var0, var1, var2);
   }

   // $FF: synthetic method
   public static String stringFormat$default(int var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var1 = null;
      }

      if ((var3 & 4) != 0) {
         var2 = null;
      }

      return stringFormat(var0, var1, var2);
   }

   public final boolean isChange() {
      return isChange;
   }

   public final void setChange(boolean var1) {
      isChange = var1;
   }
}
