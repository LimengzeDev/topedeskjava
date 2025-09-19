package com.tpln.view.theme;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build.VERSION;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ScreenUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u001a\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007H\u0002\u001a\u0012\u0010\n\u001a\u00020\u0003*\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007\u001a\u001a\u0010\u000b\u001a\u00020\u0003*\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007\u001a\u0012\u0010\u000f\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007\u001a\u001c\u0010\u000f\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u001a\u001c\u0010\u0014\u001a\u00020\u0010*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0007H\u0007\u001a,\u0010\u0018\u001a\u00020\u0010*\u00020\u00112\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u001a&\u0010\u001d\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u001e\u001a\u00020\u0010\u001a&\u0010\u001f\u001a\u00020\u0010*\u00020\u00112\u0006\u0010 \u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010!\u001a\u00020\u0010\u001a6\u0010\"\u001a\u00020\u0010*\u00020#2\u0006\u0010$\u001a\u00020\u00172\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0007\u001a$\u0010(\u001a\u00020\u0010*\u00020\u00112\u0018\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070+0*\u001a6\u0010(\u001a\u00020\u0010*\u00020\u00112 \u0010,\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001c0-0*2\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u001aB\u0010.\u001a\u00020\u0010*\u00020\u00112\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010/\u001a\u00020\u001c2\n\b\u0002\u00100\u001a\u0004\u0018\u000101\"\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u00062"},
   d2 = {"svgParser", "Lcom/opensource/svgaplayer/SVGAParser;", "loadAnimationFromAssets", "", "view", "Lcom/opensource/svgaplayer/SVGAImageView;", "assetName", "", "loadAnimationFromFile", "filePath", "loadAnimationByFilePath", "setCustomImageAndAnimationDelegate", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieName", "imagePath", "setViewThemeColor", "", "Landroid/view/View;", "colorId", "foreground", "setViewThemeCursorDrawableColor", "Landroid/widget/TextView;", "drawableId", "", "setViewThemeDrawableColor", "solidColorId", "strokeColorId", "strokeWidth", "", "setViewThemeHitColor", "drawableHint", "setViewThemeIcon", "iconId", "isDotPng", "setViewThemeProgressDrawableColor", "Landroid/widget/ProgressBar;", "progressDrawable", "progressColorId", "secondaryProgressColorId", "secondaryProgressEndColorId", "setViewThemeSelectorDrawable", "stateToDrawable", "", "Lkotlin/Pair;", "stateToColors", "Lkotlin/Triple;", "setViewThemeShape", "cornerRadius", "cornerRadii", "", "view_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class ThemeExpandKt {
   private static SVGAParser svgParser;

   public static final void loadAnimationByFilePath(SVGAImageView var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "filePath");
      if (var0.getContext() == null) {
         L.e("SVGAImageView loadAnimationByFile context is null");
      } else {
         if (svgParser == null) {
            svgParser = new SVGAParser(var0.getContext().getApplicationContext());
         }

         try {
            ThemeResourceManager var3 = ThemeResourceManager.INSTANCE;
            StringBuilder var2 = new StringBuilder();
            var2.append(ThemeResourceManager.INSTANCE.getResourcePath());
            var2.append(var1);
            File var4 = new File(var3.checkLanguageResourcePath(var2.toString()));
            if (var4.exists() && ThemeResourceManager.INSTANCE.getOpenStates()) {
               var1 = var4.getPath();
               Intrinsics.checkNotNullExpressionValue(var1, "file.path");
               loadAnimationFromFile(var0, var1);
            } else {
               loadAnimationFromAssets(var0, var1);
            }
         } catch (Exception var5) {
            var5.printStackTrace();
         }

      }
   }

   private static final void loadAnimationFromAssets(SVGAImageView var0, String var1) {
      SVGAParser var2 = svgParser;
      if (var2 != null) {
         var2.decodeFromAssets(var1, (SVGAParser.ParseCompletion)(new SVGAParser.ParseCompletion(var0, var1) {
            final String $assetName;
            final SVGAImageView $view;

            {
               this.$view = var1;
               this.$assetName = var2;
            }

            public void onComplete(SVGAVideoEntity var1) {
               Intrinsics.checkNotNullParameter(var1, "videoItem");
               this.$view.setVideoItem(var1);
               this.$view.stepToFrame(0, true);
            }

            public void onError() {
               StringBuilder var1 = new StringBuilder();
               var1.append("SVGAImageView loadAnimationFromAssets failed assetName=[");
               var1.append(this.$assetName);
               var1.append(']');
               L.e(var1.toString());
            }
         }));
      }

   }

   private static final void loadAnimationFromFile(SVGAImageView var0, String var1) {
      File var4 = new File(var1);
      SVGAParser var3 = svgParser;
      if (var3 != null) {
         InputStream var2 = (InputStream)(new FileInputStream(var4));
         String var5 = var4.getName();
         Intrinsics.checkNotNullExpressionValue(var5, "file.name");
         var3.decodeFromInputStream(var2, var5, (SVGAParser.ParseCompletion)(new SVGAParser.ParseCompletion(var0, var1) {
            final String $filePath;
            final SVGAImageView $view;

            {
               this.$view = var1;
               this.$filePath = var2;
            }

            public void onComplete(SVGAVideoEntity var1) {
               Intrinsics.checkNotNullParameter(var1, "videoItem");
               this.$view.setVideoItem(var1);
               this.$view.stepToFrame(0, true);
            }

            public void onError() {
               StringBuilder var1 = new StringBuilder();
               var1.append("SVGAImageView loadAnimationFromFile failed filePath=[");
               var1.append(this.$filePath);
               var1.append(']');
               L.e(var1.toString());
            }
         }), true);
      }

   }

   public static final void setCustomImageAndAnimationDelegate(LottieAnimationView var0, String var1, String var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "lottieName");
      Intrinsics.checkNotNullParameter(var2, "imagePath");
      ThemeResourceManager var6 = ThemeResourceManager.INSTANCE;
      StringBuilder var5 = new StringBuilder();
      var5.append(ThemeResourceManager.INSTANCE.getResourcePath());
      var5.append(var1);
      File var15 = new File(var6.checkLanguageResourcePath(var5.toString()));
      StringBuilder var16 = new StringBuilder();
      var16.append(var15.getParent());
      var16.append('/');
      var16.append(var2);
      String var17 = var16.toString();
      int var3 = ((CharSequence)var1).length();
      boolean var4 = true;
      boolean var14;
      if (var3 > 0) {
         var14 = true;
      } else {
         var14 = false;
      }

      if (var14 && var15.exists() && ThemeResourceManager.INSTANCE.getOpenStates()) {
         try {
            CustomImageAssetDelegate var12 = new CustomImageAssetDelegate(var17);
            var0.setImageAssetDelegate((ImageAssetDelegate)var12);
            FileInputStream var13 = new FileInputStream(var15);
            var0.setAnimation((InputStream)var13, (String)null);
         } catch (Exception var7) {
            var7.printStackTrace();
         }
      } else {
         Exception var10000;
         label57: {
            boolean var10001;
            label45: {
               label44: {
                  try {
                     if (((CharSequence)var2).length() == 0) {
                        break label44;
                     }
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label57;
                  }

                  var14 = false;
                  break label45;
               }

               var14 = var4;
            }

            if (!var14) {
               try {
                  var0.setImageAssetsFolder(var2);
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label57;
               }
            }

            try {
               var0.setAnimation(var1);
               return;
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
            }
         }

         Exception var11 = var10000;
         var11.printStackTrace();
      }

   }

   public static final boolean setViewThemeColor(View var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "colorId");
      Integer var4 = ThemeResourceManager.INSTANCE.getThemeColorResource(var1);
      boolean var3;
      if (var4 != null) {
         int var2 = ((Number)var4).intValue();
         var3 = true;
         if (var0 instanceof TextView) {
            ((TextView)var0).setTextColor(var2);
         } else {
            var0.setBackgroundColor(var2);
         }
      } else {
         var3 = false;
      }

      return var3;
   }

   public static final boolean setViewThemeColor(View var0, String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "colorId");
      Integer var5 = ThemeResourceManager.INSTANCE.getThemeColorResource(var1);
      if (var5 != null) {
         int var3 = ((Number)var5).intValue();
         boolean var4 = true;
         if (var0 instanceof TextView) {
            if (var2) {
               ((TextView)var0).setTextColor(var3);
               var2 = var4;
            } else {
               var0.setBackgroundColor(var3);
               var2 = var4;
            }
         } else {
            var0.setBackgroundColor(var3);
            var2 = var4;
         }
      } else {
         var2 = false;
      }

      return var2;
   }

   // $FF: synthetic method
   public static boolean setViewThemeColor$default(View var0, String var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = true;
      }

      return setViewThemeColor(var0, var1, var2);
   }

   public static final boolean setViewThemeCursorDrawableColor(TextView var0, int var1, String var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "colorId");
      Integer var9 = ThemeResourceManager.INSTANCE.getThemeColorResource(var2);
      boolean var5 = false;
      boolean var4 = var5;
      if (var9 != null) {
         int var3 = ((Number)var9).intValue();
         Drawable var10 = ContextCompat.getDrawable(var0.getContext(), var1);
         Objects.requireNonNull(var10, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
         GradientDrawable var11 = (GradientDrawable)var10;
         var11.setColor(var3);
         if (VERSION.SDK_INT >= 29) {
            var0.setTextCursorDrawable((Drawable)var11);
         } else {
            try {
               Field var6 = TextView.class.getDeclaredField("mEditor");
               var6.setAccessible(true);
               Object var8 = var6.get(var0);
               var6 = var8.getClass().getDeclaredField("mCursorDrawable");
               var6.setAccessible(true);
               var6.set(var8, new GradientDrawable[]{var11, var11});
            } catch (Exception var7) {
               var7.printStackTrace();
               var4 = var5;
               return var4;
            }
         }

         var4 = true;
      }

      return var4;
   }

   public static final boolean setViewThemeDrawableColor(View var0, String var1, String var2, float var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var7 = true;
      boolean var6 = false;
      boolean var5 = var6;
      int var4;
      Integer var9;
      if (var1 != null) {
         var9 = ThemeResourceManager.INSTANCE.getThemeColorResource(var1);
         var5 = var6;
         if (var9 != null) {
            var4 = ((Number)var9).intValue();
            Drawable var10 = var0.getBackground();
            Objects.requireNonNull(var10, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable)var10).setColor(var4);
            var5 = true;
         }
      }

      var6 = var5;
      if (var2 != null) {
         var9 = ThemeResourceManager.INSTANCE.getThemeColorResource(var2);
         if (var9 != null) {
            var4 = ((Number)var9).intValue();
            Drawable var8 = var0.getBackground();
            Objects.requireNonNull(var8, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable)var8).setStroke(ScreenUtils.dp2px(var3), var4);
            var5 = var7;
         }

         var6 = var5;
      }

      return var6;
   }

   // $FF: synthetic method
   public static boolean setViewThemeDrawableColor$default(View var0, String var1, String var2, float var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = null;
      }

      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 1.0F;
      }

      return setViewThemeDrawableColor(var0, var1, var2, var3);
   }

   public static final boolean setViewThemeHitColor(View var0, String var1, boolean var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "colorId");
      Integer var6 = ThemeResourceManager.INSTANCE.getThemeColorResource(var1);
      if (var6 != null) {
         int var4 = ((Number)var6).intValue();
         boolean var5 = true;
         if (var0 instanceof TextView) {
            if (var3) {
               TextViewCompat.setCompoundDrawableTintList((TextView)var0, ColorStateList.valueOf(var4));
               var2 = var5;
            } else if (var2) {
               ((TextView)var0).setHintTextColor(var4);
               var2 = var5;
            } else {
               ViewCompat.setBackgroundTintList(var0, ColorStateList.valueOf(var4));
               var2 = var5;
            }
         } else {
            ViewCompat.setBackgroundTintList(var0, ColorStateList.valueOf(var4));
            var2 = var5;
         }
      } else {
         var2 = false;
      }

      return var2;
   }

   // $FF: synthetic method
   public static boolean setViewThemeHitColor$default(View var0, String var1, boolean var2, boolean var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = true;
      }

      if ((var4 & 4) != 0) {
         var3 = false;
      }

      return setViewThemeHitColor(var0, var1, var2, var3);
   }

   public static final boolean setViewThemeIcon(View var0, String var1, boolean var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "iconId");
      ThemeResourceManager var6 = ThemeResourceManager.INSTANCE;
      Context var7 = var0.getContext();
      Intrinsics.checkNotNullExpressionValue(var7, "context");
      Drawable var13 = var6.getThemeIconResourceDrawable(var7, var1);
      boolean var5 = true;
      if (var13 != null) {
         Object var12 = var13;
         if (var3) {
            Bitmap var8 = ThemeResourceManager.INSTANCE.getThemeIconResourceBitmap(var1);
            var12 = var13;
            if (var8 != null) {
               var12 = var13;
               if (NinePatch.isNinePatchChunk(var8.getNinePatchChunk())) {
                  var12 = new NinePatchDrawable(var0.getResources(), var8, var8.getNinePatchChunk(), (Rect)null, (String)null);
               }
            }
         }

         if (var0 instanceof ImageView) {
            if (var2) {
               ((ImageView)var0).setImageDrawable((Drawable)var12);
               var2 = var5;
            } else {
               ((ImageView)var0).setBackground((Drawable)var12);
               var2 = var5;
            }
         } else {
            var0.setBackground((Drawable)var12);
            var2 = var5;
         }
      } else {
         ThemeResourceManager var14 = ThemeResourceManager.INSTANCE;
         Context var15 = var0.getContext();
         Intrinsics.checkNotNullExpressionValue(var15, "context");
         Integer var9 = var14.getThemeIconResource(var15, var1);
         if (var9 != null) {
            int var4 = ((Number)var9).intValue();
            if (var4 != 0) {
               NinePatchDrawable var10 = null;
               if (var3) {
                  Drawable var11 = ContextCompat.getDrawable(var0.getContext(), var4);
                  Objects.requireNonNull(var11, "null cannot be cast to non-null type android.graphics.drawable.NinePatchDrawable");
                  var10 = (NinePatchDrawable)var11;
               }

               if (var0 instanceof ImageView) {
                  if (var10 != null) {
                     ((ImageView)var0).setImageDrawable((Drawable)var10);
                     var2 = var5;
                  } else {
                     ((ImageView)var0).setImageResource(var4);
                     var2 = var5;
                  }

                  return var2;
               } else {
                  if (var10 != null) {
                     var0.setBackground((Drawable)var10);
                     var2 = var5;
                  } else {
                     var0.setBackgroundResource(var4);
                     var2 = var5;
                  }

                  return var2;
               }
            }
         }

         var2 = false;
      }

      return var2;
   }

   // $FF: synthetic method
   public static boolean setViewThemeIcon$default(View var0, String var1, boolean var2, boolean var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = true;
      }

      if ((var4 & 4) != 0) {
         var3 = false;
      }

      return setViewThemeIcon(var0, var1, var2, var3);
   }

   public static final boolean setViewThemeProgressDrawableColor(ProgressBar var0, int var1, String var2, String var3, String var4) {
      boolean var7;
      boolean var8;
      Integer var10;
      Drawable var11;
      LayerDrawable var12;
      label42: {
         Intrinsics.checkNotNullParameter(var0, "<this>");
         Drawable var9 = ContextCompat.getDrawable(var0.getContext(), var1);
         Objects.requireNonNull(var9, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
         var12 = (LayerDrawable)var9;
         var8 = true;
         if (var2 != null) {
            var10 = ThemeResourceManager.INSTANCE.getThemeColorResource(var2);
            if (var10 != null) {
               var1 = ((Number)var10).intValue();
               var11 = var12.getDrawable(0);
               if (var11 instanceof GradientDrawable) {
                  ((GradientDrawable)var11).setColor(var1);
                  var7 = true;
                  break label42;
               }
            }
         }

         var7 = false;
      }

      boolean var6 = var7;
      if (var4 == null) {
         var6 = var7;
         if (var3 != null) {
            var10 = ThemeResourceManager.INSTANCE.getThemeColorResource(var3);
            var6 = var7;
            if (var10 != null) {
               var1 = ((Number)var10).intValue();
               var11 = var12.getDrawable(1);
               var6 = var7;
               if (var11 instanceof ScaleDrawable) {
                  var11 = ((ScaleDrawable)var11).getDrawable();
                  Objects.requireNonNull(var11, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                  ((GradientDrawable)var11).setColor(var1);
                  var6 = true;
               }
            }
         }
      }

      var7 = var6;
      if (var4 != null) {
         var10 = ThemeResourceManager.INSTANCE.getThemeColorResource(var4);
         var7 = var6;
         if (var10 != null) {
            int var5 = ((Number)var10).intValue();
            var7 = var6;
            if (var3 != null) {
               var10 = ThemeResourceManager.INSTANCE.getThemeColorResource(var3);
               var7 = var6;
               if (var10 != null) {
                  var1 = ((Number)var10).intValue();
                  var11 = var12.getDrawable(1);
                  if (var11 instanceof ScaleDrawable) {
                     var11 = ((ScaleDrawable)var11).getDrawable();
                     Objects.requireNonNull(var11, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                     ((GradientDrawable)var11).setColors(new int[]{var1, var5});
                     var6 = var8;
                  }

                  var7 = var6;
               }
            }
         }
      }

      if (var7) {
         var0.setProgressDrawable((Drawable)var12);
      }

      return var7;
   }

   // $FF: synthetic method
   public static boolean setViewThemeProgressDrawableColor$default(ProgressBar var0, int var1, String var2, String var3, String var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      return setViewThemeProgressDrawableColor(var0, var1, var2, var3, var4);
   }

   public static final boolean setViewThemeSelectorDrawable(View var0, List<Pair<Integer, String>> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "stateToDrawable");
      Iterator var5 = ((Iterable)var1).iterator();
      StateListDrawable var8 = null;

      while(true) {
         boolean var3 = var5.hasNext();
         boolean var2 = true;
         if (!var3) {
            if (var8 != null) {
               var0.setBackground((Drawable)var8);
            } else {
               var2 = false;
            }

            return var2;
         }

         Pair var6 = (Pair)var5.next();
         ThemeResourceManager var7 = ThemeResourceManager.INSTANCE;
         Context var4 = var0.getContext();
         Intrinsics.checkNotNullExpressionValue(var4, "context");
         Drawable var10 = var7.getThemeIconResourceDrawable(var4, (String)var6.getSecond());
         if (var10 != null) {
            StateListDrawable var9 = var8;
            if (var8 == null) {
               var9 = new StateListDrawable();
            }

            var9.addState(new int[]{((Number)var6.getFirst()).intValue()}, var10);
            var8 = var9;
         }
      }
   }

   public static final boolean setViewThemeSelectorDrawable(View var0, List<Triple<Integer, String, Float>> var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "stateToColors");
      List var8 = (List)(new ArrayList());
      List var9 = (List)(new ArrayList());
      Iterator var10 = ((Iterable)var1).iterator();
      StateListDrawable var13 = null;

      while(true) {
         boolean var4 = var10.hasNext();
         boolean var6 = false;
         boolean var5 = true;
         if (!var4) {
            var4 = var6;
            if (var2) {
               var4 = var6;
               if (var0 instanceof TextView) {
                  Collection var19 = (Collection)var9;
                  var4 = var6;
                  if (var19.isEmpty() ^ true) {
                     TextView var17 = (TextView)var0;
                     Object[] var18 = ((Collection)var8).toArray(new int[0][]);
                     Objects.requireNonNull(var18, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                     var17.setTextColor(new ColorStateList((int[][])var18, CollectionsKt.toIntArray(var19)));
                     var4 = true;
                  }
               }
            }

            if (var13 != null) {
               var0.setBackground((Drawable)var13);
               var2 = var5;
            } else {
               var2 = var4;
            }

            return var2;
         }

         Triple var11 = (Triple)var10.next();
         Integer var7 = ThemeResourceManager.INSTANCE.getThemeColorResource((String)var11.getSecond());
         if (var7 != null) {
            int var3 = ((Number)var7).intValue();
            if (var2) {
               var9.add(var3);
               var8.add(new int[]{((Number)var11.getFirst()).intValue()});
            } else {
               StateListDrawable var16 = var13;
               if (var13 == null) {
                  var16 = new StateListDrawable();
               }

               GradientDrawable var14 = new GradientDrawable();
               Float var12 = (Float)var11.getThird();
               if (var12 != null) {
                  var14.setCornerRadius((float)ScreenUtils.dp2px(((Number)var12).floatValue()));
               }

               var14.setColor(var3);
               var3 = ((Number)var11.getFirst()).intValue();
               Drawable var15 = (Drawable)var14;
               var16.addState(new int[]{var3}, var15);
               var13 = var16;
            }
         }
      }
   }

   // $FF: synthetic method
   public static boolean setViewThemeSelectorDrawable$default(View var0, List var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      return setViewThemeSelectorDrawable(var0, var1, var2);
   }

   public static final boolean setViewThemeShape(View var0, String var1, String var2, float var3, float var4, float[] var5) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Drawable var11 = var0.getBackground();
      boolean var7 = var11 instanceof GradientDrawable;
      Object var10 = null;
      GradientDrawable var12;
      if (var7) {
         var12 = (GradientDrawable)var11;
      } else {
         var12 = null;
      }

      if (var12 == null) {
         return false;
      } else {
         boolean var9;
         Integer var13;
         label42: {
            var9 = true;
            if (var1 != null) {
               var13 = ThemeResourceManager.INSTANCE.getThemeColorResource(var1);
               if (var13 != null) {
                  var12.setColor(((Number)var13).intValue());
                  var7 = true;
                  break label42;
               }
            }

            var7 = false;
         }

         boolean var8 = var7;
         if (var2 != null) {
            var13 = ThemeResourceManager.INSTANCE.getThemeColorResource(var2);
            var8 = var7;
            if (var13 != null) {
               int var6 = ((Number)var13).intValue();
               var12.setStroke(ScreenUtils.dp2px(var3), var6);
               var8 = true;
            }
         }

         Unit var14 = (Unit)var10;
         var7 = var8;
         if (var5 != null) {
            var7 = var8;
            if (var5.length == 4) {
               var12.setCornerRadii(new float[]{(float)ScreenUtils.dp2px(var5[0]), (float)ScreenUtils.dp2px(var5[0]), (float)ScreenUtils.dp2px(var5[1]), (float)ScreenUtils.dp2px(var5[1]), (float)ScreenUtils.dp2px(var5[2]), (float)ScreenUtils.dp2px(var5[2]), (float)ScreenUtils.dp2px(var5[3]), (float)ScreenUtils.dp2px(var5[3])});
               var7 = true;
            }

            var14 = Unit.INSTANCE;
         }

         var8 = var7;
         if (var14 == null) {
            if (var4 > 0.0F) {
               var12.setCornerRadius((float)ScreenUtils.dp2px(var4));
               var7 = var9;
            }

            var8 = var7;
         }

         return var8;
      }
   }

   // $FF: synthetic method
   public static boolean setViewThemeShape$default(View var0, String var1, String var2, float var3, float var4, float[] var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = null;
      }

      if ((var6 & 2) != 0) {
         var2 = null;
      }

      if ((var6 & 4) != 0) {
         var3 = 1.0F;
      }

      if ((var6 & 8) != 0) {
         var4 = 0.0F;
      }

      if ((var6 & 16) != 0) {
         var5 = null;
      }

      return setViewThemeShape(var0, var1, var2, var3, var4, var5);
   }
}
