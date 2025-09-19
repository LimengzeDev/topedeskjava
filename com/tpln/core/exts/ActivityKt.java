package com.tpln.core.exts;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.app.ActivityCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.core.R.anim;
import com.tpln.core.R.layout;
import com.tpln.core.base.ui.activity.BaseActivity;
import com.tpln.core.databinding.ActivityFullStateLayoutBinding;
import com.tpln.core.databinding.ActivityRootLayoutBinding;
import com.tpln.core.databinding.ActivityRootStateLayoutBinding;
import com.tpln.core.utils.FooterController;
import com.tpln.core.utils.HeaderController;
import com.tpln.core.utils.L;
import com.tpln.core.utils.PermissionUtilsKt;
import com.tpln.core.utils.StateViewController;
import com.tpln.core.utils.ViewUtilsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0088\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a)\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u0006\u001a\u0012\u0010\u0007\u001a\u00020\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u0005\u001a6\u0010\u000b\u001a\u00020\b*\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u000e\b\b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0086\bø\u0001\u0000\u001a\u0012\u0010\u0014\u001a\u00020\b*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005\u001a \u0010\u0017\u001a\u00020\b*\u00020\f2\u000e\b\b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0086\bø\u0001\u0000\u001a \u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0019\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u0003\u001a3\u0010\u001a\u001a\u00020\b*\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0002\u0010!\u001a\u001c\u0010\"\u001a\u00020\b*\u00020\u001b2\b\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u000e\u001a*\u0010\"\u001a\u00020\b*\u00020\u001b2\b\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u0012\u001ae\u0010$\u001a\u00020\b*\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u001a\b\u0002\u0010%\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0'\u0012\u0004\u0012\u00020\b0&2\u001a\b\u0002\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0'\u0012\u0004\u0012\u00020\b0&¢\u0006\u0002\u0010)\u001aJ\u0010*\u001a\u00020\b*\u00020\u001b2\b\u0010#\u001a\u0004\u0018\u00010\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0&2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0&\u001a \u0010+\u001a\u00020\b*\u00020\f2\u000e\b\b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0086\bø\u0001\u0000\u001a \u0010,\u001a\u00020\b*\u00020\f2\u000e\b\b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0086\bø\u0001\u0000\u001a\u0014\u0010-\u001a\u00020.*\u00020\u001b2\b\u0010#\u001a\u0004\u0018\u00010\u001e\u001ae\u0010/\u001a\u00020\b*\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u001a\b\u0002\u0010%\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0'\u0012\u0004\u0012\u00020\b0&2\u001a\b\u0002\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0'\u0012\u0004\u0012\u00020\b0&¢\u0006\u0002\u0010)\u001ad\u00100\u001a\u00020\b*\u00020\u001b2\b\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u00101\u001a\u0002022\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u001a\b\u0002\u0010%\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0'\u0012\u0004\u0012\u00020\b0&2\u001a\b\u0002\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0'\u0012\u0004\u0012\u00020\b0&\u001a2\u00103\u001a\u00020\b\"\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u0003*\u00020\u001b2\f\u00104\u001a\b\u0012\u0004\u0012\u0002H\u0001052\n\b\u0002\u00106\u001a\u0004\u0018\u000107\u001a<\u00103\u001a\u00020\b\"\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u0003*\u00020\u001b2\f\u00104\u001a\b\u0012\u0004\u0012\u0002H\u0001052\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\b\b\u0002\u00108\u001a\u00020.\u001a<\u00109\u001a\u00020\b\"\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u0003*\u00020\u001b2\f\u00104\u001a\b\u0012\u0004\u0012\u0002H\u0001052\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\b\b\u0002\u0010\u001f\u001a\u00020\u000e\u001aF\u0010:\u001a\u00020\b*\u00020\u001b2\u0006\u0010;\u001a\u00020\u001e2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u001f\u001a\u00020\u000e2\b\b\u0002\u0010=\u001a\u00020\u000e2\b\b\u0002\u0010>\u001a\u00020\u000e2\b\b\u0002\u00108\u001a\u00020.\u001a4\u0010?\u001a\u00020\b*\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u000e\b\b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0086\bø\u0001\u0000\u001a)\u0010@\u001a\u00020\b*\u00020\u001b2\u0010\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u000e¢\u0006\u0002\u0010A\u001a\u001c\u0010B\u001a\u00020\b*\u00020\u001b2\b\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u000e\u001a\f\u0010C\u001a\u00020\b*\u0004\u0018\u00010\u001b\u001a\u0012\u0010D\u001a\u00020\b*\u00020\u001b2\u0006\u0010E\u001a\u00020\u000e\u001a6\u0010F\u001a\u00020\b*\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u000e\b\b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006G"},
   d2 = {"addContent", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/tpln/core/base/ui/activity/BaseActivity;", "content", "Landroid/widget/FrameLayout;", "(Lcom/tpln/core/base/ui/activity/BaseActivity;Landroid/widget/FrameLayout;)Landroidx/databinding/ViewDataBinding;", "addFooter", "", "Lcom/tpln/core/utils/FooterController;", "footerContent", "addFragment", "Landroidx/fragment/app/FragmentActivity;", "containerViewId", "", "bundle", "Landroid/os/Bundle;", "fragment", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "addHeader", "Lcom/tpln/core/utils/HeaderController;", "headerContent", "attachFragment", "bind", "Lkotlin/Lazy;", "checkAndRequestMorePermissions", "Landroid/app/Activity;", "permissions", "", "", "requestCode", "hasPermission", "(Landroid/app/Activity;[Ljava/lang/String;ILkotlin/jvm/functions/Function0;)V", "checkAndRequestPermission", "permission", "checkMorePermissions", "userHasAlreadyTurnedDown", "Lkotlin/Function1;", "", "userHasAlreadyTurnedDownAndDontAsk", "(Landroid/app/Activity;[Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "checkPermission", "detachFragment", "hideFragment", "judgePermission", "", "onRequestMorePermissionsResult", "onRequestPermissionResult", "grantResults", "", "open", "cls", "Ljava/lang/Class;", "intent", "Landroid/content/Intent;", "isFinish", "openForResult", "openRouter", "routePath", "extras", "animEnter", "animExit", "replace", "requestMorePermissions", "(Landroid/app/Activity;[Ljava/lang/String;I)V", "requestPermission", "setFullScreen", "setStatusBarColor", "color", "showFragment", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class ActivityKt {
   private static final <T extends ViewDataBinding> T addContent(BaseActivity<T> var0, FrameLayout var1) {
      ViewDataBinding var2 = DataBindingUtil.inflate(LayoutInflater.from((Context)var0), var0.getLayoutId(), (ViewGroup)var1, false);
      var1.addView(var2.getRoot());
      Intrinsics.checkNotNullExpressionValue(var2, "binding");
      return var2;
   }

   public static final void addFooter(FooterController var0, FrameLayout var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "footerContent");
      Integer var2 = var0.getFooterLayoutId();
      View var3 = var0.getFooterView();
      if (var2 != null) {
         Number var4 = (Number)var2;
         var1.addView(ViewUtilsKt.inflateView(var4.intValue(), (ViewGroup)var1));
         ((View)var1).setVisibility(0);
         var4.intValue();
      } else if (var3 != null) {
         var1.addView(var3, new ViewGroup.LayoutParams(-1, -2));
         ((View)var1).setVisibility(0);
      }

   }

   public static final void addFragment(FragmentActivity var0, int var1, Bundle var2, Function0<? extends Fragment> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "fragment");
      Fragment var4 = (Fragment)var3.invoke();
      if (!var4.isAdded()) {
         if (var2 != null) {
            var4.setArguments(var2);
         }

         var0.getSupportFragmentManager().beginTransaction().add(var1, (Fragment)var3.invoke()).commitAllowingStateLoss();
      }

   }

   // $FF: synthetic method
   public static void addFragment$default(FragmentActivity var0, int var1, Bundle var2, Function0 var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "fragment");
      Fragment var6 = (Fragment)var3.invoke();
      if (!var6.isAdded()) {
         if (var2 != null) {
            var6.setArguments(var2);
         }

         var0.getSupportFragmentManager().beginTransaction().add(var1, (Fragment)var3.invoke()).commitAllowingStateLoss();
      }

   }

   public static final void addHeader(HeaderController var0, FrameLayout var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "headerContent");
      ViewDataBinding var2 = var0.getHeaderLayoutBinding(var1);
      View var3 = var0.getHeaderView((ViewGroup)var1);
      if (var2 != null) {
         var1.addView(var2.getRoot());
         ((View)var1).setVisibility(0);
      } else if (var3 != null) {
         var1.addView(var3);
         ((View)var1).setVisibility(0);
      }

   }

   public static final void attachFragment(FragmentActivity var0, Function0<? extends Fragment> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "fragment");
      Fragment var2 = (Fragment)var1.invoke();
      if (var2.isAdded() && var2.isDetached()) {
         var0.getSupportFragmentManager().beginTransaction().attach(var2).commitAllowingStateLoss();
      }

   }

   public static final <T extends ViewDataBinding> Lazy<T> bind(BaseActivity<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return LazyKt.lazy((Function0)(new Function0<T>(var0) {
         final BaseActivity<T> $this_bind;

         {
            this.$this_bind = var1;
         }

         public final T invoke() {
            BaseActivity var2 = this.$this_bind;
            ActivityRootStateLayoutBinding var1;
            FrameLayout var3;
            FrameLayout var4;
            ViewDataBinding var5;
            ActivityRootLayoutBinding var6;
            HeaderController var7;
            FooterController var8;
            if (var2 instanceof FooterController) {
               if (var2 instanceof StateViewController) {
                  var1 = (ActivityRootStateLayoutBinding)DataBindingUtil.setContentView((Activity)var2, layout.activity_root_state_layout);
                  var2.setRootBinding((ViewBinding)var1);
                  var2 = this.$this_bind;
                  if (var2 instanceof HeaderController) {
                     var7 = (HeaderController)var2;
                     var3 = var1.header;
                     Intrinsics.checkNotNullExpressionValue(var3, "rootBinding.header");
                     ActivityKt.addHeader(var7, var3);
                  }

                  var8 = (FooterController)this.$this_bind;
                  var3 = var1.footer;
                  Intrinsics.checkNotNullExpressionValue(var3, "rootBinding.footer");
                  ActivityKt.addFooter(var8, var3);
                  var2 = this.$this_bind;
                  var4 = var1.content;
                  Intrinsics.checkNotNullExpressionValue(var4, "rootBinding.content");
                  var5 = ActivityKt.addContent(var2, var4);
               } else {
                  var6 = (ActivityRootLayoutBinding)DataBindingUtil.setContentView((Activity)var2, layout.activity_root_layout);
                  var2.setRootBinding((ViewBinding)var6);
                  var2 = this.$this_bind;
                  if (var2 instanceof HeaderController) {
                     var7 = (HeaderController)var2;
                     var3 = var6.header;
                     Intrinsics.checkNotNullExpressionValue(var3, "rootBinding.header");
                     ActivityKt.addHeader(var7, var3);
                  }

                  var8 = (FooterController)this.$this_bind;
                  var3 = var6.footer;
                  Intrinsics.checkNotNullExpressionValue(var3, "rootBinding.footer");
                  ActivityKt.addFooter(var8, var3);
                  var2 = this.$this_bind;
                  var4 = var6.content;
                  Intrinsics.checkNotNullExpressionValue(var4, "rootBinding.content");
                  var5 = ActivityKt.addContent(var2, var4);
               }
            } else {
               FrameLayout var10;
               if (var2 instanceof HeaderController) {
                  if (var2 instanceof StateViewController) {
                     var1 = (ActivityRootStateLayoutBinding)DataBindingUtil.setContentView((Activity)var2, layout.activity_root_state_layout);
                     var2.setRootBinding((ViewBinding)var1);
                     HeaderController var9 = (HeaderController)this.$this_bind;
                     var10 = var1.header;
                     Intrinsics.checkNotNullExpressionValue(var10, "rootBinding.header");
                     ActivityKt.addHeader(var9, var10);
                     var2 = this.$this_bind;
                     if (var2 instanceof FooterController) {
                        var8 = (FooterController)var2;
                        var3 = var1.footer;
                        Intrinsics.checkNotNullExpressionValue(var3, "rootBinding.footer");
                        ActivityKt.addFooter(var8, var3);
                     }

                     var2 = this.$this_bind;
                     var4 = var1.content;
                     Intrinsics.checkNotNullExpressionValue(var4, "rootBinding.content");
                     var5 = ActivityKt.addContent(var2, var4);
                  } else {
                     var6 = (ActivityRootLayoutBinding)DataBindingUtil.setContentView((Activity)var2, layout.activity_root_layout);
                     var2.setRootBinding((ViewBinding)var6);
                     var7 = (HeaderController)this.$this_bind;
                     var3 = var6.header;
                     Intrinsics.checkNotNullExpressionValue(var3, "rootBinding.header");
                     ActivityKt.addHeader(var7, var3);
                     var2 = this.$this_bind;
                     if (var2 instanceof FooterController) {
                        var8 = (FooterController)var2;
                        var3 = var6.footer;
                        Intrinsics.checkNotNullExpressionValue(var3, "rootBinding.footer");
                        ActivityKt.addFooter(var8, var3);
                     }

                     var2 = this.$this_bind;
                     var4 = var6.content;
                     Intrinsics.checkNotNullExpressionValue(var4, "rootBinding.content");
                     var5 = ActivityKt.addContent(var2, var4);
                  }
               } else if (var2 instanceof StateViewController) {
                  var5 = DataBindingUtil.setContentView((Activity)var2, layout.activity_full_state_layout);
                  Intrinsics.checkNotNullExpressionValue(var5, "setContentView<ActivityF…out\n                    )");
                  ActivityFullStateLayoutBinding var12 = (ActivityFullStateLayoutBinding)var5;
                  var2.setRootBinding((ViewBinding)var12);
                  BaseActivity var11 = this.$this_bind;
                  var10 = var12.content;
                  Intrinsics.checkNotNullExpressionValue(var10, "rootBinding.content");
                  var5 = ActivityKt.addContent(var11, var10);
               } else {
                  var5 = DataBindingUtil.setContentView((Activity)var2, var2.getLayoutId());
                  var2.setRootBinding((ViewBinding)var5);
               }
            }

            return var5;
         }
      }));
   }

   public static final void checkAndRequestMorePermissions(Activity var0, String[] var1, int var2, Function0<Unit> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "permissions");
      Intrinsics.checkNotNullParameter(var3, "hasPermission");
      List var4 = ContextKt.checkPermissions((Context)var0, var1);
      if (var4.isEmpty()) {
         var3.invoke();
      } else {
         Object[] var5 = ((Collection)var4).toArray(new String[0]);
         Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         requestMorePermissions(var0, (String[])var5, var2);
      }

   }

   public static final void checkAndRequestPermission(Activity var0, String var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (!ContextKt.checkPermission((Context)var0, var1)) {
         requestPermission(var0, var1, var2);
      }

   }

   public static final void checkAndRequestPermission(Activity var0, String var1, int var2, Function0<Unit> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "hasPermission");
      if (ContextKt.checkPermission((Context)var0, var1)) {
         var3.invoke();
      } else {
         requestPermission(var0, var1, var2);
      }

   }

   public static final void checkMorePermissions(Activity var0, String[] var1, Function0<Unit> var2, Function1<? super List<String>, Unit> var3, Function1<? super List<String>, Unit> var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "permissions");
      Intrinsics.checkNotNullParameter(var2, "hasPermission");
      Intrinsics.checkNotNullParameter(var3, "userHasAlreadyTurnedDown");
      Intrinsics.checkNotNullParameter(var4, "userHasAlreadyTurnedDownAndDontAsk");
      int var5 = var1.length;
      boolean var6 = true;
      boolean var11;
      if (var5 == 0) {
         var11 = true;
      } else {
         var11 = false;
      }

      if (var11) {
         var2.invoke();
      } else {
         List var8 = ContextKt.checkPermissions((Context)var0, var1);
         if (var8.isEmpty()) {
            var2.invoke();
         } else {
            Iterable var10 = (Iterable)var8;
            Iterator var9 = var10.iterator();
            var11 = var6;

            while(var9.hasNext()) {
               if (judgePermission(var0, (String)var9.next())) {
                  var11 = false;
               }
            }

            List var7 = CollectionsKt.toList(var10);
            if (!var11) {
               var3.invoke(var7);
            } else {
               var4.invoke(var7);
            }
         }

      }
   }

   // $FF: synthetic method
   public static void checkMorePermissions$default(Activity var0, String[] var1, Function0 var2, Function1 var3, Function1 var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var2 = (Function0)null.INSTANCE;
      }

      if ((var5 & 4) != 0) {
         var3 = (Function1)null.INSTANCE;
      }

      if ((var5 & 8) != 0) {
         var4 = (Function1)null.INSTANCE;
      }

      checkMorePermissions(var0, var1, var2, var3, var4);
   }

   public static final void checkPermission(Activity var0, String var1, Function0<Unit> var2, Function1<? super String, Unit> var3, Function1<? super String, Unit> var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "hasPermission");
      Intrinsics.checkNotNullParameter(var3, "userHasAlreadyTurnedDown");
      Intrinsics.checkNotNullParameter(var4, "userHasAlreadyTurnedDownAndDontAsk");
      if (ContextKt.checkPermission((Context)var0, var1)) {
         var2.invoke();
      } else if (judgePermission(var0, var1)) {
         Intrinsics.checkNotNull(var1);
         var3.invoke(var1);
      } else {
         Intrinsics.checkNotNull(var1);
         var4.invoke(var1);
      }

   }

   public static final void detachFragment(FragmentActivity var0, Function0<? extends Fragment> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "fragment");
      Fragment var2 = (Fragment)var1.invoke();
      if (var2.isAdded() && !var2.isDetached()) {
         var0.getSupportFragmentManager().beginTransaction().detach(var2).commitAllowingStateLoss();
      }

   }

   public static final void hideFragment(FragmentActivity var0, Function0<? extends Fragment> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "fragment");
      Fragment var2 = (Fragment)var1.invoke();
      if (var2.isAdded() && !var2.isHidden()) {
         var0.getSupportFragmentManager().beginTransaction().hide(var2).commitAllowingStateLoss();
      }

   }

   public static final boolean judgePermission(Activity var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var4 = false;
      boolean var3 = var4;
      if (var1 != null) {
         boolean var2;
         if (((CharSequence)var1).length() == 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            var3 = var4;
         } else {
            var3 = ActivityCompat.shouldShowRequestPermissionRationale(var0, var1);
         }
      }

      return var3;
   }

   public static final void onRequestMorePermissionsResult(Activity var0, String[] var1, Function0<Unit> var2, Function1<? super List<String>, Unit> var3, Function1<? super List<String>, Unit> var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "permissions");
      Intrinsics.checkNotNullParameter(var2, "hasPermission");
      Intrinsics.checkNotNullParameter(var3, "userHasAlreadyTurnedDown");
      Intrinsics.checkNotNullParameter(var4, "userHasAlreadyTurnedDownAndDontAsk");
      List var7 = ContextKt.checkPermissions((Context)var0, var1);
      if (var7.isEmpty()) {
         var2.invoke();
      } else {
         int var5 = var1.length;
         boolean var6 = false;
         boolean var10;
         if (var5 == 0) {
            var10 = true;
         } else {
            var10 = false;
         }

         if (var10 ^ true) {
            Iterator var9 = ((Iterable)var7).iterator();
            var10 = var6;

            while(var9.hasNext()) {
               if (!judgePermission(var0, (String)var9.next())) {
                  var10 = true;
               }
            }

            List var8 = ArraysKt.toList(var1);
            if (var10) {
               var4.invoke(var8);
            } else {
               var3.invoke(var8);
            }
         }
      }

   }

   // $FF: synthetic method
   public static void onRequestMorePermissionsResult$default(Activity var0, String[] var1, Function0 var2, Function1 var3, Function1 var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var2 = (Function0)null.INSTANCE;
      }

      if ((var5 & 4) != 0) {
         var3 = (Function1)null.INSTANCE;
      }

      if ((var5 & 8) != 0) {
         var4 = (Function1)null.INSTANCE;
      }

      onRequestMorePermissionsResult(var0, var1, var2, var3, var4);
   }

   public static final void onRequestPermissionResult(Activity var0, String var1, int[] var2, Function0<Unit> var3, Function1<? super List<String>, Unit> var4, Function1<? super List<String>, Unit> var5) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "grantResults");
      Intrinsics.checkNotNullParameter(var3, "hasPermission");
      Intrinsics.checkNotNullParameter(var4, "userHasAlreadyTurnedDown");
      Intrinsics.checkNotNullParameter(var5, "userHasAlreadyTurnedDownAndDontAsk");
      if (PermissionUtilsKt.isPermissionRequestSuccess(var2)) {
         var3.invoke();
      } else {
         String var6;
         if (judgePermission(var0, var1)) {
            var6 = var1;
            if (var1 == null) {
               var6 = "";
            }

            var4.invoke(CollectionsKt.arrayListOf(new String[]{var6}));
         } else {
            var6 = var1;
            if (var1 == null) {
               var6 = "";
            }

            var5.invoke(CollectionsKt.arrayListOf(new String[]{var6}));
         }
      }

   }

   // $FF: synthetic method
   public static void onRequestPermissionResult$default(Activity var0, String var1, int[] var2, Function0 var3, Function1 var4, Function1 var5, int var6, Object var7) {
      if ((var6 & 4) != 0) {
         var3 = (Function0)null.INSTANCE;
      }

      if ((var6 & 8) != 0) {
         var4 = (Function1)null.INSTANCE;
      }

      if ((var6 & 16) != 0) {
         var5 = (Function1)null.INSTANCE;
      }

      onRequestPermissionResult(var0, var1, var2, var3, var4, var5);
   }

   public static final <T extends BaseActivity<?>> void open(Activity var0, Class<T> var1, Intent var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "cls");
      open(var0, var1, var2, false);
   }

   public static final <T extends BaseActivity<?>> void open(Activity var0, Class<T> var1, Intent var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "cls");
      Intent var4 = var2;
      if (var2 == null) {
         var4 = new Intent((Context)var0, var1);
      }

      if (var4.getComponent() == null) {
         var4.setClass((Context)var0, var1);
      }

      var0.startActivity(var4);
      if (var3) {
         var0.finish();
      }

   }

   // $FF: synthetic method
   public static void open$default(Activity var0, Class var1, Intent var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      open(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void open$default(Activity var0, Class var1, Intent var2, boolean var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = false;
      }

      open(var0, var1, var2, var3);
   }

   public static final <T extends BaseActivity<?>> void openForResult(Activity var0, Class<T> var1, Intent var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "cls");
      Intent var4 = var2;
      if (var2 == null) {
         var4 = new Intent((Context)var0, var1);
      }

      if (var4.getComponent() == null) {
         var4.setClass((Context)var0, var1);
      }

      var0.startActivityForResult(var4, var3);
   }

   // $FF: synthetic method
   public static void openForResult$default(Activity var0, Class var1, Intent var2, int var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 1100;
      }

      openForResult(var0, var1, var2, var3);
   }

   public static final void openRouter(Activity var0, String var1, Bundle var2, int var3, int var4, int var5, boolean var6) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "routePath");
      ARouter.getInstance().build(var1).with(var2).withTransition(var4, var5).navigation(var0, var3, (NavigationCallback)(new NavigationCallback(var6, var0) {
         final boolean $isFinish;
         final Activity $it;

         {
            this.$isFinish = var1;
            this.$it = var2;
         }

         public void onArrival(Postcard var1) {
            if (this.$isFinish) {
               this.$it.finish();
            }

         }

         public void onFound(Postcard var1) {
         }

         public void onInterrupt(Postcard var1) {
         }

         public void onLost(Postcard var1) {
         }
      }));
   }

   // $FF: synthetic method
   public static void openRouter$default(Activity var0, String var1, Bundle var2, int var3, int var4, int var5, boolean var6, int var7, Object var8) {
      if ((var7 & 2) != 0) {
         var2 = null;
      }

      if ((var7 & 4) != 0) {
         var3 = 1001;
      }

      if ((var7 & 8) != 0) {
         var4 = anim.anim_enter;
      }

      if ((var7 & 16) != 0) {
         var5 = anim.anim_exit;
      }

      if ((var7 & 32) != 0) {
         var6 = false;
      }

      openRouter(var0, var1, var2, var3, var4, var5, var6);
   }

   public static final void replace(FragmentActivity var0, int var1, Bundle var2, Function0<? extends Fragment> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "fragment");
      Fragment var4 = (Fragment)var3.invoke();
      var0.getSupportFragmentManager().beginTransaction().replace(var1, var4).commitAllowingStateLoss();
   }

   public static final void requestMorePermissions(Activity var0, String[] var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var1 != null) {
         boolean var3;
         if (var1.length == 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            ActivityCompat.requestPermissions(var0, var1, var2);
         }
      }

   }

   public static final void requestPermission(Activity var0, String var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (TextUtils.isEmpty((CharSequence)var1)) {
         L.el("ActivityExt", "requestPermission permission is null");
      } else {
         ActivityCompat.requestPermissions(var0, new String[]{var1}, var2);
      }
   }

   public static final void setFullScreen(Activity var0) {
      if (var0 != null) {
         if (VERSION.SDK_INT >= 21) {
            var0.getWindow().clearFlags(67108864);
            var0.getWindow().getDecorView().setSystemUiVisibility(1280);
            var0.getWindow().addFlags(Integer.MIN_VALUE);
            var0.getWindow().setStatusBarColor(0);
         } else if (VERSION.SDK_INT >= 19) {
            var0.getWindow().addFlags(67108864);
         }
      }

   }

   public static final void setStatusBarColor(Activity var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (VERSION.SDK_INT >= 21) {
         Window var2 = var0.getWindow();
         Intrinsics.checkNotNullExpressionValue(var2, "this.window");
         var2.clearFlags(67108864);
         var2.getDecorView().setSystemUiVisibility(1280);
         var2.addFlags(Integer.MIN_VALUE);
         var2.setStatusBarColor(var0.getResources().getColor(var1));
      } else if (VERSION.SDK_INT >= 19) {
         Window var3 = var0.getWindow();
         Intrinsics.checkNotNullExpressionValue(var3, "this.window");
         var3.addFlags(67108864);
      }

   }

   public static final void showFragment(FragmentActivity var0, int var1, Bundle var2, Function0<? extends Fragment> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "fragment");
      Fragment var4 = (Fragment)var3.invoke();
      if (var4.isAdded()) {
         var0.getSupportFragmentManager().beginTransaction().show(var4).commitAllowingStateLoss();
      } else {
         if (var2 != null) {
            var4.setArguments(var2);
         }

         var0.getSupportFragmentManager().beginTransaction().add(var1, (Fragment)var3.invoke()).commitAllowingStateLoss();
      }

   }

   // $FF: synthetic method
   public static void showFragment$default(FragmentActivity var0, int var1, Bundle var2, Function0 var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "fragment");
      Fragment var6 = (Fragment)var3.invoke();
      if (var6.isAdded()) {
         var0.getSupportFragmentManager().beginTransaction().show(var6).commitAllowingStateLoss();
      } else {
         if (var2 != null) {
            var6.setArguments(var2);
         }

         var0.getSupportFragmentManager().beginTransaction().add(var1, (Fragment)var3.invoke()).commitAllowingStateLoss();
      }

   }
}
