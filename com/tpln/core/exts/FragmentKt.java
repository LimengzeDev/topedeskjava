package com.tpln.core.exts;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;
import com.tpln.core.R.layout;
import com.tpln.core.base.ui.activity.BaseActivity;
import com.tpln.core.base.ui.fragment.BaseFragment;
import com.tpln.core.databinding.ActivityFullStateLayoutBinding;
import com.tpln.core.databinding.ActivityRootLayoutBinding;
import com.tpln.core.databinding.ActivityRootStateLayoutBinding;
import com.tpln.core.utils.FooterController;
import com.tpln.core.utils.HeaderController;
import com.tpln.core.utils.StateViewController;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u0006\u001a \u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00010\b\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u0003\u001a2\u0010\t\u001a\u00020\n\"\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u000b*\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¨\u0006\u0011"},
   d2 = {"addContent", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/tpln/core/base/ui/fragment/BaseFragment;", "content", "Landroid/widget/FrameLayout;", "(Lcom/tpln/core/base/ui/fragment/BaseFragment;Landroid/widget/FrameLayout;)Landroidx/databinding/ViewDataBinding;", "bind", "Lkotlin/Lazy;", "open", "", "Lcom/tpln/core/base/ui/activity/BaseActivity;", "Landroidx/fragment/app/Fragment;", "cls", "Ljava/lang/Class;", "intent", "Landroid/content/Intent;", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class FragmentKt {
   private static final <T extends ViewDataBinding> T addContent(BaseFragment<T> var0, FrameLayout var1) {
      ViewDataBinding var2 = DataBindingUtil.inflate(var0.getLayoutInflater(), var0.getLayoutId(), (ViewGroup)var1, false);
      var1.addView(var2.getRoot());
      Intrinsics.checkNotNullExpressionValue(var2, "binding");
      return var2;
   }

   public static final <T extends ViewDataBinding> Lazy<T> bind(BaseFragment<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return LazyKt.lazy((Function0)(new Function0<T>(var0) {
         final BaseFragment<T> $this_bind;

         {
            this.$this_bind = var1;
         }

         public final T invoke() {
            BaseFragment var3 = this.$this_bind;
            FragmentActivity var1;
            LayoutInflater var2;
            LayoutInflater var4;
            ActivityRootStateLayoutBinding var5;
            BaseFragment var6;
            FrameLayout var7;
            FrameLayout var8;
            ViewDataBinding var9;
            FooterController var11;
            FrameLayout var12;
            HeaderController var13;
            ActivityRootLayoutBinding var14;
            FooterController var15;
            if (var3 instanceof FooterController) {
               if (var3 instanceof StateViewController) {
                  label53: {
                     var1 = var3.getActivity();
                     if (var1 != null) {
                        var2 = var1.getLayoutInflater();
                        var4 = var2;
                        if (var2 != null) {
                           break label53;
                        }
                     }

                     var4 = this.$this_bind.getLayoutInflater();
                  }

                  var5 = (ActivityRootStateLayoutBinding)DataBindingUtil.inflate(var4, layout.activity_root_state_layout, (ViewGroup)null, false);
                  var3.setRootBinding((ViewBinding)var5);
                  var6 = this.$this_bind;
                  if (var6 instanceof HeaderController) {
                     HeaderController var10 = (HeaderController)var6;
                     var7 = var5.header;
                     Intrinsics.checkNotNullExpressionValue(var7, "rootBinding.header");
                     ActivityKt.addHeader(var10, var7);
                  }

                  var11 = (FooterController)this.$this_bind;
                  var7 = var5.footer;
                  Intrinsics.checkNotNullExpressionValue(var7, "rootBinding.footer");
                  ActivityKt.addFooter(var11, var7);
                  var6 = this.$this_bind;
                  var8 = var5.content;
                  Intrinsics.checkNotNullExpressionValue(var8, "rootBinding.content");
                  var9 = FragmentKt.addContent(var6, var8);
               } else {
                  label58: {
                     var1 = var3.getActivity();
                     if (var1 != null) {
                        var2 = var1.getLayoutInflater();
                        var4 = var2;
                        if (var2 != null) {
                           break label58;
                        }
                     }

                     var4 = this.$this_bind.getLayoutInflater();
                  }

                  var14 = (ActivityRootLayoutBinding)DataBindingUtil.inflate(var4, layout.activity_root_layout, (ViewGroup)null, false);
                  var3.setRootBinding((ViewBinding)var14);
                  var6 = this.$this_bind;
                  if (var6 instanceof HeaderController) {
                     var13 = (HeaderController)var6;
                     var12 = var14.header;
                     Intrinsics.checkNotNullExpressionValue(var12, "rootBinding.header");
                     ActivityKt.addHeader(var13, var12);
                  }

                  var15 = (FooterController)this.$this_bind;
                  var12 = var14.footer;
                  Intrinsics.checkNotNullExpressionValue(var12, "rootBinding.footer");
                  ActivityKt.addFooter(var15, var12);
                  var6 = this.$this_bind;
                  var8 = var14.content;
                  Intrinsics.checkNotNullExpressionValue(var8, "rootBinding.content");
                  var9 = FragmentKt.addContent(var6, var8);
               }
            } else if (var3 instanceof HeaderController) {
               if (var3 instanceof StateViewController) {
                  label64: {
                     var1 = var3.getActivity();
                     if (var1 != null) {
                        var2 = var1.getLayoutInflater();
                        var4 = var2;
                        if (var2 != null) {
                           break label64;
                        }
                     }

                     var4 = this.$this_bind.getLayoutInflater();
                  }

                  var5 = (ActivityRootStateLayoutBinding)DataBindingUtil.inflate(var4, layout.activity_root_state_layout, (ViewGroup)null, false);
                  var3.setRootBinding((ViewBinding)var5);
                  var13 = (HeaderController)this.$this_bind;
                  var12 = var5.header;
                  Intrinsics.checkNotNullExpressionValue(var12, "rootBinding.header");
                  ActivityKt.addHeader(var13, var12);
                  var6 = this.$this_bind;
                  if (var6 instanceof FooterController) {
                     var15 = (FooterController)var6;
                     var12 = var5.footer;
                     Intrinsics.checkNotNullExpressionValue(var12, "rootBinding.footer");
                     ActivityKt.addFooter(var15, var12);
                  }

                  var6 = this.$this_bind;
                  var8 = var5.content;
                  Intrinsics.checkNotNullExpressionValue(var8, "rootBinding.content");
                  var9 = FragmentKt.addContent(var6, var8);
               } else {
                  label69: {
                     var1 = var3.getActivity();
                     if (var1 != null) {
                        var2 = var1.getLayoutInflater();
                        var4 = var2;
                        if (var2 != null) {
                           break label69;
                        }
                     }

                     var4 = this.$this_bind.getLayoutInflater();
                  }

                  var14 = (ActivityRootLayoutBinding)DataBindingUtil.inflate(var4, layout.activity_root_layout, (ViewGroup)null, false);
                  var3.setRootBinding((ViewBinding)var14);
                  var13 = (HeaderController)this.$this_bind;
                  var12 = var14.header;
                  Intrinsics.checkNotNullExpressionValue(var12, "rootBinding.header");
                  ActivityKt.addHeader(var13, var12);
                  var6 = this.$this_bind;
                  if (var6 instanceof FooterController) {
                     var11 = (FooterController)var6;
                     var7 = var14.footer;
                     Intrinsics.checkNotNullExpressionValue(var7, "rootBinding.footer");
                     ActivityKt.addFooter(var11, var7);
                  }

                  var6 = this.$this_bind;
                  var8 = var14.content;
                  Intrinsics.checkNotNullExpressionValue(var8, "rootBinding.content");
                  var9 = FragmentKt.addContent(var6, var8);
               }
            } else if (var3 instanceof StateViewController) {
               label80: {
                  var1 = var3.getActivity();
                  if (var1 != null) {
                     var2 = var1.getLayoutInflater();
                     var4 = var2;
                     if (var2 != null) {
                        break label80;
                     }
                  }

                  var4 = this.$this_bind.getLayoutInflater();
               }

               ActivityFullStateLayoutBinding var16 = (ActivityFullStateLayoutBinding)DataBindingUtil.inflate(var4, layout.activity_full_state_layout, (ViewGroup)null, false);
               var3.setRootBinding((ViewBinding)var16);
               var6 = this.$this_bind;
               var8 = var16.content;
               Intrinsics.checkNotNullExpressionValue(var8, "rootBinding.content");
               var9 = FragmentKt.addContent(var6, var8);
            } else {
               label75: {
                  var1 = var3.getActivity();
                  if (var1 != null) {
                     var2 = var1.getLayoutInflater();
                     var4 = var2;
                     if (var2 != null) {
                        break label75;
                     }
                  }

                  var4 = this.$this_bind.getLayoutInflater();
               }

               var9 = DataBindingUtil.inflate(var4, this.$this_bind.getLayoutId(), (ViewGroup)null, false);
               var3.setRootBinding((ViewBinding)var9);
            }

            return var9;
         }
      }));
   }

   public static final <T extends BaseActivity<?>> void open(Fragment var0, Class<T> var1, Intent var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "cls");
      Intent var3 = var2;
      if (var2 == null) {
         var3 = new Intent(var0.requireContext(), var1);
      }

      if (var3.getComponent() == null) {
         var3.setClass(var0.requireContext(), var1);
      }

      var0.startActivity(var3);
   }

   // $FF: synthetic method
   public static void open$default(Fragment var0, Class var1, Intent var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      open(var0, var1, var2);
   }
}
