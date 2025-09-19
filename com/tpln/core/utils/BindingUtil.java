package com.tpln.core.utils;

import android.graphics.Color;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingConversion;
import androidx.databinding.InverseBindingListener;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.ImageViewKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J;\u0010\u0006\u001a\u00020\u0007\"\n\b\u0000\u0010\b*\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u0001H\b2\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eH\u0007¢\u0006\u0002\u0010\u000fJ\u001a\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0007J&\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0017J\u001a\u0010\u001b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\u001e"},
   d2 = {"Lcom/tpln/core/utils/BindingUtil;", "", "()V", "convertNullToString", "", "content", "initRecycler", "", "T", "Landroid/widget/BaseAdapter;", "view", "Landroid/widget/ListView;", "adapter", "list", "", "(Landroid/widget/ListView;Landroid/widget/BaseAdapter;Ljava/util/List;)V", "loadImage", "imageView", "Landroid/widget/ImageView;", "url", "setSpinnerBeanChangedListener", "spinner", "Landroid/widget/Spinner;", "listener0", "Landroidx/databinding/InverseBindingListener;", "listener1", "Landroid/widget/AdapterView$OnItemSelectedListener;", "setTextColor", "Landroid/widget/TextView;", "textcolor", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class BindingUtil {
   public static final BindingUtil INSTANCE = new BindingUtil();

   private BindingUtil() {
   }

   @BindingConversion
   @JvmStatic
   public static final String convertNullToString(String var0) {
      String var1;
      if (var0 != null && !Intrinsics.areEqual(var0, "null")) {
         var1 = var0;
         if (StringsKt.contains$default((CharSequence)var0, (CharSequence)"null", false, 2, (Object)null)) {
            var1 = StringsKt.replace$default(var0, "null", "", false, 4, (Object)null);
         }
      } else {
         var1 = "";
      }

      return var1;
   }

   @BindingAdapter(
      requireAll = false,
      value = {"listAdapter", "list"}
   )
   @JvmStatic
   public static final <T extends BaseAdapter> void initRecycler(ListView var0, T var1, List<?> var2) {
      if (var0 != null) {
         var0.setAdapter((ListAdapter)var1);
      }

   }

   @BindingAdapter({"loadImage"})
   @JvmStatic
   public static final void loadImage(ImageView var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "imageView");
      if (var1 != null) {
         ImageViewKt.showImage(var0, var1);
      }

   }

   @BindingAdapter(
      requireAll = false,
      value = {"spinnerBeanAttrChanged", "spinnerItemSelectListener"}
   )
   @JvmStatic
   public static void setSpinnerBeanChangedListener(Spinner var0, InverseBindingListener var1, AdapterView.OnItemSelectedListener var2) {
      AdapterView.OnItemSelectedListener var3;
      if (var0 != null) {
         var3 = var0.getOnItemSelectedListener();
      } else {
         var3 = null;
      }

      if (var3 == null) {
         if (var0 != null) {
            var0.setOnItemSelectedListener((AdapterView.OnItemSelectedListener)(new AdapterView.OnItemSelectedListener(var1, var2) {
               final InverseBindingListener $listener0;
               final AdapterView.OnItemSelectedListener $listener1;

               {
                  this.$listener0 = var1;
                  this.$listener1 = var2;
               }

               public void onItemSelected(AdapterView<?> var1, View var2, int var3, long var4) {
                  InverseBindingListener var6 = this.$listener0;
                  if (var6 != null) {
                     var6.onChange();
                  }

                  AdapterView.OnItemSelectedListener var7 = this.$listener1;
                  if (var7 != null) {
                     var7.onItemSelected(var1, var2, var3, var4);
                  }

                  SensorsDataAutoTrackHelper.trackListView(var1, var2, var3);
               }

               public void onNothingSelected(AdapterView<?> var1) {
                  AdapterView.OnItemSelectedListener var2 = this.$listener1;
                  if (var2 != null) {
                     var2.onNothingSelected(var1);
                  }

               }
            }));
         }

      }
   }

   @BindingAdapter(
      requireAll = false,
      value = {"textColorString"}
   )
   @JvmStatic
   public static final void setTextColor(TextView var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "view");
      if (var1 != null) {
         var0.setTextColor(Color.parseColor(var1));
      }

   }
}
