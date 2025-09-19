package com.tpln.view.exts;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.qihoo360.replugin.RePlugin;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.view.dialog.BaseDialog;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u001a \u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004\u001a,\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u001a\u001a\u0010\u0007\u001a\u00020\b\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004\u001a\"\u0010\t\u001a\u00020\n\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f\u001a\"\u0010\r\u001a\u00020\n\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f\u001a\"\u0010\u000e\u001a\u00020\u000f\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0010\u001a\u00020\f\u001a\"\u0010\u0011\u001a\u00020\u000f\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0012\u001a\u00020\n\u001a\"\u0010\u0013\u001a\u00020\u000f\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0010\u001a\u00020\f\u001a*\u0010\u0014\u001a\u00020\u000f\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f\u001a\"\u0010\u0016\u001a\u00020\u000f\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0017\u001a\u00020\n¨\u0006\u0018"},
   d2 = {"bind", "Lkotlin/Lazy;", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/tpln/view/dialog/BaseDialog;", "pluginContext", "Landroid/content/Context;", "checkActivityIsDestroyed", "", "getHeightPercent", "", "percent", "", "getWidthPercent", "setHeight", "", "wPercent", "setHeightValue", "height", "setWidth", "setWidthHeight", "hPercent", "setWidthValue", "width", "view_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class DialogKt {
   public static final <T extends ViewDataBinding> Lazy<T> bind(BaseDialog<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return LazyKt.lazy((Function0)(new Function0<T>(var0) {
         final BaseDialog<T> $this_bind;

         {
            this.$this_bind = var1;
         }

         public final T invoke() {
            WeakReference var1;
            if (Intrinsics.areEqual((Object)AppManagerKt.isPlugin(), (Object)true)) {
               var1 = new WeakReference(RePlugin.getPluginContext());
            } else {
               var1 = new WeakReference(this.$this_bind.getContext());
            }

            ViewDataBinding var2 = DataBindingUtil.inflate(LayoutInflater.from((Context)var1.get()), this.$this_bind.getLayoutId(), (ViewGroup)null, false);
            Intrinsics.checkNotNullExpressionValue(var2, "inflate(inflater, getLayoutId(), null, false)");
            this.$this_bind.setContentView(var2.getRoot());
            return var2;
         }
      }));
   }

   public static final <T extends ViewDataBinding> Lazy<T> bind(BaseDialog<T> var0, Context var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return LazyKt.lazy((Function0)(new Function0<T>(var1, var0) {
         final Context $pluginContext;
         final BaseDialog<T> $this_bind;

         {
            this.$pluginContext = var1;
            this.$this_bind = var2;
         }

         public final T invoke() {
            WeakReference var1;
            if (this.$pluginContext == null) {
               var1 = new WeakReference(this.$this_bind.getContext());
            } else {
               var1 = new WeakReference(this.$pluginContext);
            }

            ViewDataBinding var2 = DataBindingUtil.inflate(LayoutInflater.from((Context)var1.get()), this.$this_bind.getLayoutId(), (ViewGroup)null, false);
            Intrinsics.checkNotNullExpressionValue(var2, "inflate(inflater, getLayoutId(), null, false)");
            this.$this_bind.setContentView(var2.getRoot());
            return var2;
         }
      }));
   }

   // $FF: synthetic method
   public static Lazy bind$default(BaseDialog var0, Context var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      return bind(var0, var1);
   }

   public static final <T extends ViewDataBinding> boolean checkActivityIsDestroyed(BaseDialog<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Context var2 = var0.getContext();
      Intrinsics.checkNotNullExpressionValue(var2, "context");
      if (var0.getContext() instanceof ContextThemeWrapper || var0.getContext() instanceof ContextWrapper) {
         var2 = ((ContextWrapper)var0.getContext()).getBaseContext();
         Intrinsics.checkNotNullExpressionValue(var2, "context as ContextWrapper).baseContext");
      }

      Activity var3;
      if (var2 instanceof Activity) {
         var3 = (Activity)var2;
      } else {
         var3 = null;
      }

      boolean var1;
      if (var3 != null && var3.isDestroyed()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final <T extends ViewDataBinding> int getHeightPercent(BaseDialog<T> var0, float var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var2;
      if (Intrinsics.areEqual((Object)AppManagerKt.isPlugin(), (Object)true)) {
         var2 = RePlugin.getHostContext().getResources().getDisplayMetrics().heightPixels;
      } else {
         var2 = var0.getContext().getResources().getDisplayMetrics().heightPixels;
      }

      return (int)((float)var2 * var1);
   }

   public static final <T extends ViewDataBinding> int getWidthPercent(BaseDialog<T> var0, float var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var2;
      if (Intrinsics.areEqual((Object)AppManagerKt.isPlugin(), (Object)true)) {
         var2 = RePlugin.getHostContext().getResources().getDisplayMetrics().widthPixels;
      } else {
         var2 = var0.getContext().getResources().getDisplayMetrics().widthPixels;
      }

      return (int)((float)var2 * var1);
   }

   public static final <T extends ViewDataBinding> void setHeight(BaseDialog<T> var0, float var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Window var2 = var0.getWindow();
      Intrinsics.checkNotNull(var2);
      WindowManager.LayoutParams var4 = var2.getAttributes();
      var4.height = getHeightPercent(var0, var1);
      Window var3 = var0.getWindow();
      Intrinsics.checkNotNull(var3);
      var3.setAttributes(var4);
   }

   public static final <T extends ViewDataBinding> void setHeightValue(BaseDialog<T> var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Window var2 = var0.getWindow();
      Intrinsics.checkNotNull(var2);
      WindowManager.LayoutParams var4 = var2.getAttributes();
      var4.height = var1;
      Window var3 = var0.getWindow();
      Intrinsics.checkNotNull(var3);
      var3.setAttributes(var4);
   }

   public static final <T extends ViewDataBinding> void setWidth(BaseDialog<T> var0, float var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Window var2 = var0.getWindow();
      Intrinsics.checkNotNull(var2);
      WindowManager.LayoutParams var4 = var2.getAttributes();
      var4.width = getWidthPercent(var0, var1);
      Window var3 = var0.getWindow();
      Intrinsics.checkNotNull(var3);
      var3.setAttributes(var4);
   }

   public static final <T extends ViewDataBinding> void setWidthHeight(BaseDialog<T> var0, float var1, float var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Window var3 = var0.getWindow();
      Intrinsics.checkNotNull(var3);
      WindowManager.LayoutParams var5 = var3.getAttributes();
      var5.width = getWidthPercent(var0, var1);
      var5.height = getHeightPercent(var0, var2);
      Window var4 = var0.getWindow();
      Intrinsics.checkNotNull(var4);
      var4.setAttributes(var5);
   }

   public static final <T extends ViewDataBinding> void setWidthValue(BaseDialog<T> var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Window var2 = var0.getWindow();
      Intrinsics.checkNotNull(var2);
      WindowManager.LayoutParams var4 = var2.getAttributes();
      var4.width = var1;
      Window var3 = var0.getWindow();
      Intrinsics.checkNotNull(var3);
      var3.setAttributes(var4);
   }
}
