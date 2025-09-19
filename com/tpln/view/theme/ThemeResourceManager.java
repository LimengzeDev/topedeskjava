package com.tpln.view.theme;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.qihoo360.replugin.RePlugin;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.exts.FileExtsKt;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.FileUtilKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ThreadManager;
import com.tpln.core.utils.download.DownLoadUtils;
import com.tpln.core.utils.download.OnDownLoadListener;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.network.entity.BaseModel;
import com.tpln.network.entity.BaseModelKt;
import com.tpln.network.entity.Result;
import com.tpln.network.retrofit.RetrofitToolFactory;
import com.tpln.network.retrofit.RetrofitToolFactory.Companion;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

@Metadata(
   d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001>B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bJ\u0006\u0010\u0017\u001a\u00020\u0006J\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0002\u0010\u001bJ\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020\bJ\u0018\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\bJ\n\u0010%\u001a\u0004\u0018\u00010\fH\u0002Jl\u0010&\u001a\u00020'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010+2:\b\u0002\u0010,\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(0\u0012\u0013\u0012\u00110\b¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020'\u0018\u00010-J\u0091\u0001\u00102\u001a\u00020'2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\b2\b\b\u0002\u00104\u001a\u00020\u00062\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010+2:\b\u0002\u0010,\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(0\u0012\u0013\u0012\u00110\b¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020'\u0018\u00010-2%\b\u0002\u00105\u001a\u001f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020'\u0018\u000106J\u000e\u00108\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u00109\u001a\u00020'2\u0006\u0010\u000b\u001a\u00020\fJ\f\u0010:\u001a\u00020\u0019*\u00020;H\u0002J\u0014\u0010<\u001a\u00020'*\u00020;2\u0006\u0010=\u001a\u00020\u0019H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"},
   d2 = {"Lcom/tpln/view/theme/ThemeResourceManager;", "", "()V", "downLoadUtils", "Lcom/tpln/core/utils/download/DownLoadUtils;", "openStates", "", "resourcePath", "", "getResourcePath", "()Ljava/lang/String;", "themeBean", "Lcom/tpln/view/theme/ThemeBean;", "themeDrawableFileName", "getThemeDrawableFileName", "themeFileName", "themeResourceZipPath", "getThemeResourceZipPath", "setThemeResourceZipPath", "(Ljava/lang/String;)V", "zipFileName", "checkLanguageResourcePath", "filePath", "getOpenStates", "getThemeColorResource", "", "colorId", "(Ljava/lang/String;)Ljava/lang/Integer;", "getThemeIconResource", "context", "Landroid/content/Context;", "iconId", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;", "getThemeIconResourceBitmap", "Landroid/graphics/Bitmap;", "getThemeIconResourceDrawable", "Landroid/graphics/drawable/Drawable;", "getThemeResource", "init", "", "zipPath", "unZipPath", "startListener", "Lkotlin/Function0;", "finishListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "result", "message", "initThemeResource", "downLoadZipPath", "reDownload", "processListener", "Lkotlin/Function1;", "process", "open", "updateThemeResource", "getThemeResourceVersion", "Lcom/tpln/core/storage/TPSKV;", "setThemeResourceVersion", "version", "ThemeResourceService", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ThemeResourceManager {
   public static final ThemeResourceManager INSTANCE = new ThemeResourceManager();
   private static DownLoadUtils downLoadUtils;
   private static boolean openStates;
   private static ThemeBean themeBean;
   private static String themeFileName = "theme_resource.json";
   private static String themeResourceZipPath;
   private static String zipFileName = "theme_resource";

   // $FF: synthetic method
   public static void $r8$lambda$Khj9zO_FxYHxocxU_RwziIFMbJM/* $FF was: $r8$lambda$Khj9zO-FxYHxocxU-RwziIFMbJM*/(String var0, String var1, Function2 var2) {
      init$lambda-3(var0, var1, var2);
   }

   static {
      StringBuilder var0;
      String var1;
      if (Intrinsics.areEqual((Object)AppManagerKt.isPlugin(), (Object)true)) {
         var0 = new StringBuilder();
         var0.append(ConstantsKt.getEnvPath());
         var0.append(RePlugin.getHostContext().getPackageName());
         var0.append('/');
         var1 = var0.toString();
      } else {
         var0 = new StringBuilder();
         var0.append(ConstantsKt.getEnvPath());
         var0.append(AppManagerKt.getAppPackageName());
         var0.append('/');
         var1 = var0.toString();
      }

      themeResourceZipPath = var1;
      openStates = true;
   }

   private ThemeResourceManager() {
   }

   private final String getThemeDrawableFileName() {
      StringBuilder var1 = new StringBuilder();
      var1.append("drawable-");
      var1.append(TPSKV.INSTANCE.getLanguage());
      return var1.toString();
   }

   private final ThemeBean getThemeResource() {
      if (!openStates) {
         return null;
      } else {
         if (themeBean == null) {
            StringBuilder var1 = new StringBuilder();
            var1.append("init theme resource is failed, please check theme resource file: ");
            var1.append(themeResourceZipPath);
            var1.append('/');
            var1.append(zipFileName);
            var1.append('/');
            var1.append(themeFileName);
            var1.append(" is available.");
            L.d(var1.toString());
         }

         return themeBean;
      }
   }

   private final int getThemeResourceVersion(TPSKV var1) {
      return ((Number)TPS.INSTANCE.get("themeResourceVersion", -1)).intValue();
   }

   // $FF: synthetic method
   public static void init$default(ThemeResourceManager var0, String var1, String var2, Function0 var3, Function2 var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = null;
      }

      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      var0.init(var1, var2, var3, var4);
   }

   private static final void init$lambda_3/* $FF was: init$lambda-3*/(String var0, String var1, Function2 var2) {
      boolean var5 = false;
      Boolean var6 = false;
      int var3;
      boolean var4;
      if (var0 != null && var1 != null) {
         var3 = FileUtilKt.upZipFile(var0, var1);
         var4 = true;
      } else {
         var3 = -1;
         var4 = false;
      }

      if (var3 != 0 && var4) {
         if (var2 != null) {
            var2.invoke(var6, "unzip theme resource is failed");
         }
      } else {
         if (var0 != null) {
            FileUtilKt.deleteFileByPath(var0);
         }

         StringBuilder var7 = new StringBuilder();
         var7.append(themeResourceZipPath);
         var7.append('/');
         var7.append(zipFileName);
         var7.append('/');
         var7.append(themeFileName);
         var0 = FileUtilKt.getFileContentByPath(var7.toString());
         boolean var9 = var5;
         if (((CharSequence)var0).length() > 0) {
            var9 = true;
         }

         if (var9) {
            ThemeBean var8 = (ThemeBean)JsonUtil.INSTANCE.fromJson(var0, ThemeBean.class);
            if (var8 != null) {
               if (var2 != null) {
                  var2.invoke(true, "init theme resource is success");
               }

               themeBean = var8;
            } else if (var2 != null) {
               var2.invoke(var6, "parse theme resource file is failed");
            }
         } else if (var2 != null) {
            var2.invoke(var6, "get theme resource file is empty");
         }
      }

   }

   // $FF: synthetic method
   public static void initThemeResource$default(ThemeResourceManager var0, String var1, boolean var2, Function0 var3, Function2 var4, Function1 var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = null;
      }

      if ((var6 & 2) != 0) {
         var2 = false;
      }

      if ((var6 & 4) != 0) {
         var3 = null;
      }

      if ((var6 & 8) != 0) {
         var4 = null;
      }

      if ((var6 & 16) != 0) {
         var5 = null;
      }

      var0.initThemeResource(var1, var2, var3, var4, var5);
   }

   private final void setThemeResourceVersion(TPSKV var1, int var2) {
      TPS.INSTANCE.set("themeResourceVersion", var2);
   }

   public final String checkLanguageResourcePath(String var1) {
      Intrinsics.checkNotNullParameter(var1, "filePath");
      if ((new File(var1)).exists()) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append('-');
         var2.append(TPSKV.INSTANCE.getLanguage());
         return StringsKt.replace$default(var1, var2.toString(), "", false, 4, (Object)null);
      }
   }

   public final boolean getOpenStates() {
      return openStates;
   }

   public final String getResourcePath() {
      StringBuilder var1 = new StringBuilder();
      var1.append(themeResourceZipPath);
      var1.append(zipFileName);
      var1.append('/');
      var1.append(this.getThemeDrawableFileName());
      var1.append('/');
      return var1.toString();
   }

   public final Integer getThemeColorResource(String var1) {
      Intrinsics.checkNotNullParameter(var1, "colorId");
      ThemeBean var6 = this.getThemeResource();
      Object var5 = null;
      Integer var4 = (Integer)var5;
      if (var6 != null) {
         List var11 = var6.getColors();
         var4 = (Integer)var5;
         if (var11 != null) {
            Iterator var12 = ((Iterable)var11).iterator();

            Object var9;
            do {
               if (!var12.hasNext()) {
                  var9 = null;
                  break;
               }

               var9 = var12.next();
            } while(!Intrinsics.areEqual((Object)((ColorBean)var9).getId(), (Object)var1));

            ColorBean var14 = (ColorBean)var9;
            var4 = (Integer)var5;
            if (var14 != null) {
               boolean var2;
               label33: {
                  String var10 = var14.getValue();
                  boolean var3 = true;
                  if (var10 != null) {
                     if (((CharSequence)var10).length() > 0) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     if (var2) {
                        var2 = var3;
                        break label33;
                     }
                  }

                  var2 = false;
               }

               var4 = (Integer)var5;
               if (var2) {
                  try {
                     var4 = Color.parseColor(var14.getValue());
                  } catch (Exception var7) {
                     StringBuilder var13 = new StringBuilder();
                     var13.append("color parse is failed, please check color resource type=[");
                     var13.append(var1);
                     var13.append("],color=[");
                     var13.append(var14.getValue());
                     var13.append("] is available.");
                     L.d(var13.toString());
                     Integer var8 = (Integer)null;
                     var4 = (Integer)var5;
                  }
               }
            }
         }
      }

      return var4;
   }

   public final Integer getThemeIconResource(Context var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "iconId");
      ThemeBean var5 = this.getThemeResource();
      if (var5 != null) {
         List var10 = var5.getIcons();
         if (var10 != null) {
            Iterator var6 = ((Iterable)var10).iterator();

            Object var7;
            while(true) {
               if (!var6.hasNext()) {
                  var7 = null;
                  break;
               }

               Object var11 = var6.next();
               if (Intrinsics.areEqual((Object)((IconBean)var11).getId(), (Object)var2)) {
                  var7 = var11;
                  break;
               }
            }

            IconBean var12 = (IconBean)var7;
            if (var12 != null) {
               boolean var3;
               label34: {
                  var2 = var12.getValue();
                  boolean var4 = true;
                  if (var2 != null) {
                     if (((CharSequence)var2).length() > 0) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     if (var3) {
                        var3 = var4;
                        break label34;
                     }
                  }

                  var3 = false;
               }

               if (var3) {
                  var2 = StringsKt.substringBefore$default(var12.getValue(), ".", (String)null, 2, (Object)null);
                  int var8 = var1.getResources().getIdentifier(var2, "drawable", var1.getPackageName());
                  int var9 = var8;
                  if (var8 == 0) {
                     var9 = var1.getResources().getIdentifier(var2, "mipmap", var1.getPackageName());
                  }

                  if (var9 != 0) {
                     return var9;
                  }
               }
            }
         }
      }

      return null;
   }

   public final Bitmap getThemeIconResourceBitmap(String var1) {
      Intrinsics.checkNotNullParameter(var1, "iconId");
      ThemeBean var6 = this.getThemeResource();
      Object var5 = null;
      Bitmap var4 = (Bitmap)var5;
      if (var6 != null) {
         List var13 = var6.getIcons();
         var4 = (Bitmap)var5;
         if (var13 != null) {
            Iterator var14 = ((Iterable)var13).iterator();

            Object var7;
            while(true) {
               if (!var14.hasNext()) {
                  var7 = null;
                  break;
               }

               Object var10 = var14.next();
               if (Intrinsics.areEqual((Object)((IconBean)var10).getId(), (Object)var1)) {
                  var7 = var10;
                  break;
               }
            }

            IconBean var8 = (IconBean)var7;
            var4 = (Bitmap)var5;
            if (var8 != null) {
               boolean var2;
               label31: {
                  String var11 = var8.getValue();
                  boolean var3 = true;
                  if (var11 != null) {
                     if (((CharSequence)var11).length() > 0) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     if (var2) {
                        var2 = var3;
                        break label31;
                     }
                  }

                  var2 = false;
               }

               var4 = (Bitmap)var5;
               if (var2) {
                  ThemeResourceManager var12 = INSTANCE;
                  StringBuilder var15 = new StringBuilder();
                  var15.append(themeResourceZipPath);
                  var15.append('/');
                  var15.append(zipFileName);
                  var15.append('/');
                  var15.append(var12.getThemeDrawableFileName());
                  var15.append('/');
                  var15.append(var8.getValue());
                  var1 = var12.checkLanguageResourcePath(var15.toString());
                  if ((new File(var1)).exists()) {
                     var4 = BitmapFactory.decodeFile(var1);
                  } else {
                     Bitmap var9 = (Bitmap)null;
                     var4 = (Bitmap)var5;
                  }
               }
            }
         }
      }

      return var4;
   }

   public final Drawable getThemeIconResourceDrawable(Context var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "iconId");
      ThemeBean var10 = this.getThemeResource();
      Object var9 = null;
      BitmapDrawable var8 = null;
      Drawable var7 = (Drawable)var9;
      if (var10 != null) {
         List var23 = var10.getIcons();
         var7 = (Drawable)var9;
         if (var23 != null) {
            Iterator var24 = ((Iterable)var23).iterator();

            Object var12;
            while(true) {
               if (!var24.hasNext()) {
                  var12 = null;
                  break;
               }

               Object var19 = var24.next();
               if (Intrinsics.areEqual((Object)((IconBean)var19).getId(), (Object)var2)) {
                  var12 = var19;
                  break;
               }
            }

            IconBean var14 = (IconBean)var12;
            var7 = (Drawable)var9;
            if (var14 != null) {
               String var20 = var14.getValue();
               boolean var6 = false;
               boolean var5 = var6;
               if (var20 != null) {
                  boolean var4;
                  if (((CharSequence)var20).length() > 0) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  var5 = var6;
                  if (var4) {
                     var5 = true;
                  }
               }

               var7 = (Drawable)var9;
               if (var5) {
                  ThemeResourceManager var21 = INSTANCE;
                  StringBuilder var25 = new StringBuilder();
                  var25.append(themeResourceZipPath);
                  var25.append('/');
                  var25.append(zipFileName);
                  var25.append('/');
                  var25.append(var21.getThemeDrawableFileName());
                  var25.append('/');
                  var25.append(var14.getValue());
                  var2 = var21.checkLanguageResourcePath(var25.toString());
                  if ((new File(var2)).exists()) {
                     Bitmap var22 = BitmapFactory.decodeFile(var2);
                     BitmapDrawable var11;
                     if (var22 == null) {
                        var11 = (BitmapDrawable)null;
                        var11 = var8;
                     } else {
                        int var17 = var1.getResources().getConfiguration().densityDpi;
                        int var16 = 240;
                        Bitmap var15;
                        if (var17 > 160 && var17 <= 240) {
                           float var3 = (float)240 / 160.0F;
                           int var18 = (int)((float)var22.getWidth() / var3);
                           var17 = (int)((float)var22.getHeight() / var3);
                           var22.setDensity(240);
                           var15 = Bitmap.createScaledBitmap(var22, var18, var17, true);
                        } else {
                           var16 = var17;
                           var15 = var22;
                        }

                        var8 = new BitmapDrawable(var1.getResources(), var15);
                        var8.setTargetDensity(var16);
                        var11 = var8;
                        if (!Intrinsics.areEqual((Object)var15, (Object)var22)) {
                           var22.recycle();
                           var11 = var8;
                        }
                     }

                     var7 = (Drawable)var11;
                  } else {
                     Drawable var13 = (Drawable)null;
                     var7 = (Drawable)var9;
                  }
               }
            }
         }
      }

      return var7;
   }

   public final String getThemeResourceZipPath() {
      return themeResourceZipPath;
   }

   public final void init(String var1, String var2, Function0<Unit> var3, Function2<? super Boolean, ? super String, Unit> var4) {
      if (openStates) {
         if (var3 != null) {
            var3.invoke();
         }

         if (var2 != null) {
            themeResourceZipPath = var2;
         }

         ThreadManager.Companion.getINSTANCE().setExecutors(new ThemeResourceManager$$ExternalSyntheticLambda0(var1, var2, var4));
      }
   }

   public final void initThemeResource(String var1, boolean var2, Function0<Unit> var3, Function2<? super Boolean, ? super String, Unit> var4, Function1<? super Integer, Unit> var5) {
      if (openStates) {
         BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var3, var4, var2, var1, var5, (Continuation)null) {
            final String $downLoadZipPath;
            final Function2<Boolean, String, Unit> $finishListener;
            final Function1<Integer, Unit> $processListener;
            final boolean $reDownload;
            final Function0<Unit> $startListener;
            int label;

            {
               this.$startListener = var1;
               this.$finishListener = var2;
               this.$reDownload = var3;
               this.$downLoadZipPath = var4;
               this.$processListener = var5;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(this.$startListener, this.$finishListener, this.$reDownload, this.$downLoadZipPath, this.$processListener, var2));
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               Exception var10000;
               Function2 var23;
               Boolean var26;
               label100: {
                  Object var4;
                  Continuation var5;
                  boolean var10001;
                  label101: {
                     var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     Object var17;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           if (var2 != 2) {
                              if (var2 != 3) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              try {
                                 ResultKt.throwOnFailure(var1);
                                 return Unit.INSTANCE;
                              } catch (Exception var6) {
                                 var10000 = var6;
                                 var10001 = false;
                                 break label100;
                              }
                           }

                           try {
                              ResultKt.throwOnFailure(var1);
                              break label101;
                           } catch (Exception var12) {
                              var10000 = var12;
                              var10001 = false;
                              break label100;
                           }
                        }

                        try {
                           ResultKt.throwOnFailure(var1);
                        } catch (Exception var11) {
                           var10000 = var11;
                           var10001 = false;
                           break label100;
                        }
                     } else {
                        ResultKt.throwOnFailure(var1);
                        Function0 var14 = this.$startListener;
                        if (var14 != null) {
                           var14.invoke();
                        }

                        try {
                           ThemeResourceService var15 = (ThemeResourceService)Companion.getInstance$default(RetrofitToolFactory.Companion, (HashMap)null, 1, (Object)null).getService(ThemeResourceService.class);
                           Map var3 = MapsKt.mapOf(TuplesKt.to("currentVersion", String.valueOf(ThemeResourceManager.INSTANCE.getThemeResourceVersion(TPSKV.INSTANCE))));
                           var5 = (Continuation)this;
                           this.label = 1;
                           var17 = var15.getThemeResource(var3, var5);
                        } catch (Exception var10) {
                           var10000 = var10;
                           var10001 = false;
                           break label100;
                        }

                        var1 = var17;
                        if (var17 == var4) {
                           return var4;
                        }
                     }

                     try {
                        BaseModel var16 = (BaseModel)var1;
                        Continuation var18 = (Continuation)this;
                        this.label = 2;
                        var17 = BaseModelKt.executeResponse$default(var16, (Function3)null, (Function2)null, var18, 3, (Object)null);
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label100;
                     }

                     var1 = var17;
                     if (var17 == var4) {
                        return var4;
                     }
                  }

                  Result var19;
                  try {
                     var19 = (Result)var1;
                     if (var19 instanceof Result.Success) {
                        CoroutineContext var25 = (CoroutineContext)Dispatchers.getMain();
                        Function2 var28 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var19, this.$reDownload, this.$downLoadZipPath, this.$finishListener, this.$processListener, (Continuation)null) {
                           final String $downLoadZipPath;
                           final Function2<Boolean, String, Unit> $finishListener;
                           final Function1<Integer, Unit> $processListener;
                           final boolean $reDownload;
                           final Result<ThemeResourceBean> $result;
                           private Object L$0;
                           int label;

                           {
                              this.$result = var1;
                              this.$reDownload = var2;
                              this.$downLoadZipPath = var3;
                              this.$finishListener = var4;
                              this.$processListener = var5;
                           }

                           public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                              Function2 var3 = new <anonymous constructor>(this.$result, this.$reDownload, this.$downLoadZipPath, this.$finishListener, this.$processListener, var2);
                              var3.L$0 = var1;
                              return (Continuation)var3;
                           }

                           public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                              return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                           }

                           public final Object invokeSuspend(Object var1) {
                              IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              if (this.label != 0) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              } else {
                                 ResultKt.throwOnFailure(var1);
                                 CoroutineScope var12 = (CoroutineScope)this.L$0;
                                 ThemeResourceBean var13 = (ThemeResourceBean)((Result.Success)this.$result).getData();
                                 StringBuilder var6 = null;
                                 Function2 var7;
                                 Unit var14;
                                 Unit var18;
                                 if (var13 != null) {
                                    boolean var4 = this.$reDownload;
                                    String var9 = this.$downLoadZipPath;
                                    var7 = this.$finishListener;
                                    Function1 var5 = this.$processListener;
                                    Integer var8 = var13.getVersion();
                                    int var2;
                                    if (var8 != null) {
                                       var2 = var8;
                                    } else {
                                       var2 = 0;
                                    }

                                    label86: {
                                       if (var2 > ThemeResourceManager.INSTANCE.getThemeResourceVersion(TPSKV.INSTANCE) || var4) {
                                          CharSequence var20 = (CharSequence)var13.getZipUrl();
                                          boolean var3 = true;
                                          boolean var15;
                                          if (var20 != null && var20.length() != 0) {
                                             var15 = false;
                                          } else {
                                             var15 = true;
                                          }

                                          if (!var15) {
                                             String var11 = StringsKt.substringAfterLast$default(var13.getZipUrl(), "/", (String)null, 2, (Object)null);
                                             Ref.ObjectRef var21 = new Ref.ObjectRef();
                                             StringBuilder var10 = new StringBuilder();
                                             var10.append(ThemeResourceManager.INSTANCE.getThemeResourceZipPath());
                                             var10.append(var11);
                                             var21.element = var10.toString();
                                             if (var9 != null) {
                                                var21.element = var9;
                                             }

                                             File var22 = new File((String)var21.element);
                                             File var24 = var22.getParentFile();
                                             if (var24 != null && !var24.exists()) {
                                                var15 = var3;
                                             } else {
                                                var15 = false;
                                             }

                                             if (var15) {
                                                var22 = var22.getParentFile();
                                                if (var22 != null) {
                                                   Boxing.boxBoolean(var22.mkdirs());
                                                }
                                             }

                                             StringBuilder var23 = new StringBuilder();
                                             var23.append(StringsKt.substringBeforeLast$default((String)var21.element, "/", (String)null, 2, (Object)null));
                                             var23.append('/');
                                             var9 = var23.toString();
                                             if (ThemeResourceManager.downLoadUtils == null) {
                                                ThemeResourceManager var25 = ThemeResourceManager.INSTANCE;
                                                ThemeResourceManager.downLoadUtils = new DownLoadUtils();
                                             }

                                             DownLoadUtils var26 = ThemeResourceManager.downLoadUtils;
                                             if (var26 != null) {
                                                var26.setOnDownLoadListener((OnDownLoadListener)(new OnDownLoadListener(var21, var13, var7, var9, var5) {
                                                   final Ref.ObjectRef<String> $downLoadZipPathTemp;
                                                   final Function2<Boolean, String, Unit> $finishListener;
                                                   final Function1<Integer, Unit> $processListener;
                                                   final ThemeResourceBean $themeResourceBean;
                                                   final String $unZipPathTemp;

                                                   {
                                                      this.$downLoadZipPathTemp = var1;
                                                      this.$themeResourceBean = var2;
                                                      this.$finishListener = var3;
                                                      this.$unZipPathTemp = var4;
                                                      this.$processListener = var5;
                                                   }

                                                   public void completed() {
                                                      BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$downLoadZipPathTemp, this.$themeResourceBean, this.$finishListener, this.$unZipPathTemp, (Continuation)null) {
                                                         final Ref.ObjectRef<String> $downLoadZipPathTemp;
                                                         final Function2<Boolean, String, Unit> $finishListener;
                                                         final ThemeResourceBean $themeResourceBean;
                                                         final String $unZipPathTemp;
                                                         int label;

                                                         {
                                                            this.$downLoadZipPathTemp = var1;
                                                            this.$themeResourceBean = var2;
                                                            this.$finishListener = var3;
                                                            this.$unZipPathTemp = var4;
                                                         }

                                                         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                                            return (Continuation)(new <anonymous constructor>(this.$downLoadZipPathTemp, this.$themeResourceBean, this.$finishListener, this.$unZipPathTemp, var2));
                                                         }

                                                         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                                                            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                                                         }

                                                         public final Object invokeSuspend(Object var1) {
                                                            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            int var2 = this.label;
                                                            if (var2 != 0) {
                                                               if (var2 != 1) {
                                                                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                               }

                                                               ResultKt.throwOnFailure(var1);
                                                            } else {
                                                               ResultKt.throwOnFailure(var1);
                                                               String var5 = FileExtsKt.fileGetMD5(new File((String)this.$downLoadZipPathTemp.element));
                                                               String var8;
                                                               if (var5 != null) {
                                                                  Locale var7 = Locale.getDefault();
                                                                  Intrinsics.checkNotNullExpressionValue(var7, "getDefault()");
                                                                  var8 = var5.toLowerCase(var7);
                                                                  Intrinsics.checkNotNullExpressionValue(var8, "this as java.lang.String).toLowerCase(locale)");
                                                               } else {
                                                                  var8 = null;
                                                               }

                                                               boolean var3 = Intrinsics.areEqual((Object)var8, (Object)this.$themeResourceBean.getMd5());
                                                               StringBuilder var9 = new StringBuilder();
                                                               var9.append("download theme resource is success  zipUrl=[");
                                                               var9.append(this.$themeResourceBean.getZipUrl());
                                                               var9.append("],checkMd5=[");
                                                               var9.append(var3);
                                                               var9.append("],localMd5File=[");
                                                               var9.append(var5);
                                                               var9.append("],remoteMd5=[");
                                                               var9.append(this.$themeResourceBean.getMd5());
                                                               var9.append(']');
                                                               L.d(var9.toString());
                                                               if (var3) {
                                                                  CoroutineContext var10 = (CoroutineContext)Dispatchers.getMain();
                                                                  Function2 var6 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$downLoadZipPathTemp, this.$unZipPathTemp, this.$themeResourceBean, this.$finishListener, (Continuation)null) {
                                                                     final Ref.ObjectRef<String> $downLoadZipPathTemp;
                                                                     final Function2<Boolean, String, Unit> $finishListener;
                                                                     final ThemeResourceBean $themeResourceBean;
                                                                     final String $unZipPathTemp;
                                                                     int label;

                                                                     {
                                                                        this.$downLoadZipPathTemp = var1;
                                                                        this.$unZipPathTemp = var2;
                                                                        this.$themeResourceBean = var3;
                                                                        this.$finishListener = var4;
                                                                     }

                                                                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                                                        return (Continuation)(new <anonymous constructor>(this.$downLoadZipPathTemp, this.$unZipPathTemp, this.$themeResourceBean, this.$finishListener, var2));
                                                                     }

                                                                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                                                                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                                                                     }

                                                                     public final Object invokeSuspend(Object var1) {
                                                                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                        if (this.label == 0) {
                                                                           ResultKt.throwOnFailure(var1);
                                                                           ThemeResourceManager.init$default(ThemeResourceManager.INSTANCE, (String)this.$downLoadZipPathTemp.element, this.$unZipPathTemp, (Function0)null, (Function2)(new Function2<Boolean, String, Unit>(this.$themeResourceBean, this.$finishListener) {
                                                                              final Function2<Boolean, String, Unit> $finishListener;
                                                                              final ThemeResourceBean $themeResourceBean;

                                                                              {
                                                                                 this.$themeResourceBean = var1;
                                                                                 this.$finishListener = var2;
                                                                              }

                                                                              public final void invoke(boolean var1, String var2) {
                                                                                 Intrinsics.checkNotNullParameter(var2, "message");
                                                                                 if (var1) {
                                                                                    ThemeResourceManager var5 = ThemeResourceManager.INSTANCE;
                                                                                    TPSKV var4 = TPSKV.INSTANCE;
                                                                                    Integer var6 = this.$themeResourceBean.getVersion();
                                                                                    int var3;
                                                                                    if (var6 != null) {
                                                                                       var3 = var6;
                                                                                    } else {
                                                                                       var3 = 0;
                                                                                    }

                                                                                    var5.setThemeResourceVersion(var4, var3);
                                                                                 }

                                                                                 Function2 var7 = this.$finishListener;
                                                                                 if (var7 != null) {
                                                                                    var7.invoke(var1, var2);
                                                                                 }

                                                                              }
                                                                           }), 4, (Object)null);
                                                                           return Unit.INSTANCE;
                                                                        } else {
                                                                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                        }
                                                                     }
                                                                  });
                                                                  Continuation var12 = (Continuation)this;
                                                                  this.label = 1;
                                                                  if (BuildersKt.withContext(var10, var6, var12) == var4) {
                                                                     return var4;
                                                                  }
                                                               } else {
                                                                  Function2 var11 = this.$finishListener;
                                                                  if (var11 != null) {
                                                                     var11.invoke(Boxing.boxBoolean(false), "download theme resource is failed  md5 check is failed");
                                                                  }
                                                               }
                                                            }

                                                            return Unit.INSTANCE;
                                                         }
                                                      }), 3, (Object)null);
                                                   }

                                                   public void error(Throwable var1) {
                                                      Function2 var3 = this.$finishListener;
                                                      if (var3 != null) {
                                                         StringBuilder var2 = new StringBuilder();
                                                         var2.append("download theme resource is failed error=[");
                                                         String var4;
                                                         if (var1 != null) {
                                                            var4 = var1.getMessage();
                                                         } else {
                                                            var4 = null;
                                                         }

                                                         var2.append(var4);
                                                         var2.append(']');
                                                         var3.invoke(false, var2.toString());
                                                      }

                                                   }

                                                   public void onPause() {
                                                      Function2 var1 = this.$finishListener;
                                                      if (var1 != null) {
                                                         var1.invoke(false, "download theme resource is failed  onPause");
                                                      }

                                                   }

                                                   public void progress(int var1) {
                                                      Function1 var2 = this.$processListener;
                                                      if (var2 != null) {
                                                         var2.invoke(var1);
                                                      }

                                                   }
                                                }));
                                             }

                                             DownLoadUtils var17 = ThemeResourceManager.downLoadUtils;
                                             if (var17 != null) {
                                                var17.downLoadFile(var13.getZipUrl(), (String)var21.element, false);
                                                var14 = Unit.INSTANCE;
                                             } else {
                                                var14 = null;
                                             }
                                             break label86;
                                          }
                                       }

                                       ThemeResourceManager.init$default(ThemeResourceManager.INSTANCE, (String)null, (String)null, (Function0)null, (Function2)(new Function2<Boolean, String, Unit>(var7) {
                                          final Function2<Boolean, String, Unit> $finishListener;

                                          {
                                             this.$finishListener = var1;
                                          }

                                          public final void invoke(boolean var1, String var2) {
                                             Intrinsics.checkNotNullParameter(var2, "message");
                                             Function2 var3 = this.$finishListener;
                                             if (var3 != null) {
                                                var3.invoke(var1, var2);
                                             }

                                          }
                                       }), 7, (Object)null);
                                       var14 = Unit.INSTANCE;
                                    }

                                    var18 = var14;
                                    if (var14 != null) {
                                       return var18;
                                    }
                                 }

                                 var7 = this.$finishListener;
                                 Result var19 = this.$result;
                                 var14 = var6;
                                 if (var7 != null) {
                                    Boolean var16 = Boxing.boxBoolean(false);
                                    var6 = new StringBuilder();
                                    var6.append("download theme resource is failed  result=[");
                                    var6.append(var19);
                                    var6.append(']');
                                    var7.invoke(var16, var6.toString());
                                    var14 = Unit.INSTANCE;
                                 }

                                 var18 = var14;
                                 return var18;
                              }
                           }
                        };
                        Function2 var27 = (Function2)var28;
                        var5 = (Continuation)this;
                        this.label = 3;
                        if (BuildersKt.withContext(var25, var27, var5) == var4) {
                           return var4;
                        }

                        return Unit.INSTANCE;
                     }
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label100;
                  }

                  try {
                     var23 = this.$finishListener;
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label100;
                  }

                  if (var23 == null) {
                     return Unit.INSTANCE;
                  }

                  try {
                     var26 = Boxing.boxBoolean(false);
                     StringBuilder var24 = new StringBuilder();
                     var24.append("download theme resource is failed  result=[");
                     var24.append(var19);
                     var24.append(']');
                     var23.invoke(var26, var24.toString());
                     return Unit.INSTANCE;
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                  }
               }

               Exception var20 = var10000;
               var20.printStackTrace();
               var23 = this.$finishListener;
               if (var23 != null) {
                  var26 = Boxing.boxBoolean(false);
                  String var21 = var20.getMessage();
                  String var22 = var21;
                  if (var21 == null) {
                     var22 = "happen exception";
                  }

                  var23.invoke(var26, var22);
               }

               return Unit.INSTANCE;
            }
         }), 3, (Object)null);
      }
   }

   public final void open(boolean var1) {
      openStates = var1;
   }

   public final void setThemeResourceZipPath(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      themeResourceZipPath = var1;
   }

   public final void updateThemeResource(ThemeBean var1) {
      Intrinsics.checkNotNullParameter(var1, "themeBean");
      if (openStates) {
         List var2 = var1.getColors();
         Map var3 = null;
         Iterator var4;
         ThemeBean var13;
         Map var15;
         Unit var19;
         if (var2 != null) {
            Iterable var10 = (Iterable)var2;
            Map var5 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var10, 10)), 16)));
            var4 = var10.iterator();

            while(var4.hasNext()) {
               Object var11 = var4.next();
               var5.put(((ColorBean)var11).getId(), var11);
            }

            label95: {
               var13 = themeBean;
               if (var13 != null) {
                  var2 = var13.getColors();
                  if (var2 != null) {
                     Iterable var17 = (Iterable)var2;
                     var15 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var17, 10)), 16)));
                     var4 = var17.iterator();

                     while(var4.hasNext()) {
                        Object var6 = var4.next();
                        var15.put(((ColorBean)var6).getId(), var6);
                     }

                     Map var18 = MapsKt.toMutableMap(var15);
                     var15 = var18;
                     if (var18 != null) {
                        break label95;
                     }
                  }
               }

               var15 = (Map)(new LinkedHashMap());
            }

            Iterator var20 = var5.entrySet().iterator();

            while(var20.hasNext()) {
               Map.Entry var21 = (Map.Entry)var20.next();
               var15.put(var21.getKey(), var21.getValue());
            }

            ThemeBean var23 = themeBean;
            if (var23 != null) {
               var23.setColors(CollectionsKt.toList((Iterable)var15.values()));
            }

            L.d("update theme colors resource is success");
            var19 = Unit.INSTANCE;
         } else {
            var19 = null;
         }

         if (var19 == null) {
            ThemeResourceManager var24 = (ThemeResourceManager)this;
            L.d("themeBean.colors is null,update theme resource is failed");
         }

         var2 = var1.getIcons();
         Unit var7 = var3;
         if (var2 != null) {
            Iterable var8 = (Iterable)var2;
            var3 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var8, 10)), 16)));
            Iterator var25 = var8.iterator();

            Object var9;
            while(var25.hasNext()) {
               var9 = var25.next();
               var3.put(((IconBean)var9).getId(), var9);
            }

            Map var14;
            label68: {
               var1 = themeBean;
               if (var1 != null) {
                  List var12 = var1.getIcons();
                  if (var12 != null) {
                     var8 = (Iterable)var12;
                     var15 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var8, 10)), 16)));
                     var4 = var8.iterator();

                     while(true) {
                        var14 = var15;
                        if (!var4.hasNext()) {
                           break label68;
                        }

                        var9 = var4.next();
                        var15.put(((IconBean)var9).getId(), var9);
                     }
                  }
               }

               var14 = MapsKt.emptyMap();
            }

            var25 = var3.entrySet().iterator();

            while(var25.hasNext()) {
               Map.Entry var16 = (Map.Entry)var25.next();
               MapsKt.toMutableMap(var14).put(var16.getKey(), var16.getValue());
            }

            var13 = themeBean;
            if (var13 != null) {
               var13.setIcons(CollectionsKt.toList((Iterable)var14.values()));
            }

            L.d("update theme icons resource is success");
            var7 = Unit.INSTANCE;
         }

         if (var7 == null) {
            ThemeResourceManager var22 = (ThemeResourceManager)this;
            L.d("themeBean.icons is null,update theme resource is failed");
         }

      }
   }

   @Metadata(
      d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J/\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0016\b\u0001\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"},
      d2 = {"Lcom/tpln/view/theme/ThemeResourceManager$ThemeResourceService;", "", "getThemeResource", "Lcom/tpln/network/entity/BaseModel;", "Lcom/tpln/view/theme/ThemeResourceBean;", "requestBody", "", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface ThemeResourceService {
      @Headers({"apiServiceBusName:user"})
      @POST("/tope-student-web/theme/getTheme")
      Object getThemeResource(@Body Map<String, String> var1, Continuation<? super BaseModel<ThemeResourceBean>> var2);
   }
}
