package com.tpln.desktop_login.activity;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPS;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.databinding.ActivityUninstallBinding;
import com.tpln.mvvm.activity.StateLessActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0002\u0005\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0014R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001a"},
   d2 = {"Lcom/tpln/desktop_login/activity/UninstallActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/desktop_login/databinding/ActivityUninstallBinding;", "()V", "uninstallAdapter", "com/tpln/desktop_login/activity/UninstallActivity$uninstallAdapter$2$1", "getUninstallAdapter", "()Lcom/tpln/desktop_login/activity/UninstallActivity$uninstallAdapter$2$1;", "uninstallAdapter$delegate", "Lkotlin/Lazy;", "uninstallAppLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "uninstallBroadcastReceiver", "com/tpln/desktop_login/activity/UninstallActivity$uninstallBroadcastReceiver$2$1", "getUninstallBroadcastReceiver", "()Lcom/tpln/desktop_login/activity/UninstallActivity$uninstallBroadcastReceiver$2$1;", "uninstallBroadcastReceiver$delegate", "getLayoutId", "", "initData", "", "initObserve", "initView", "onDestroy", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class UninstallActivity extends StateLessActivity<ActivityUninstallBinding> {
   private final Lazy uninstallAdapter$delegate;
   private final ActivityResultLauncher<Intent> uninstallAppLauncher;
   private final Lazy uninstallBroadcastReceiver$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$IUkQOOahUmrjP_y0Jd4rl_ewRUY(UninstallActivity var0, View var1) {
      initView$lambda$1(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$lY_4X1MvKy0EThopfE8tenucuuY/* $FF was: $r8$lambda$lY-4X1MvKy0EThopfE8tenucuuY*/(ActivityResult var0) {
      uninstallAppLauncher$lambda$0(var0);
   }

   public UninstallActivity() {
      // $FF: Couldn't be decompiled
   }

   private final <undefinedtype> getUninstallAdapter() {
      return (<undefinedtype>)this.uninstallAdapter$delegate.getValue();
   }

   private final <undefinedtype> getUninstallBroadcastReceiver() {
      return (<undefinedtype>)this.uninstallBroadcastReceiver$delegate.getValue();
   }

   private static final void initView$lambda$1(UninstallActivity var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      if (((ActivityUninstallBinding)var0.getBinding()).vSwitch.getTag() == null) {
         ((ActivityUninstallBinding)var0.getBinding()).vSwitch.setTag(1);
      } else {
         View var3 = ((ActivityUninstallBinding)var0.getBinding()).vSwitch;
         Object var2 = ((ActivityUninstallBinding)var0.getBinding()).vSwitch.getTag();
         Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type kotlin.Int");
         var3.setTag((Integer)var2 + 1);
      }

      if (Intrinsics.areEqual(((ActivityUninstallBinding)var0.getBinding()).vSwitch.getTag(), 4)) {
         var0.initData();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final void uninstallAppLauncher$lambda$0(ActivityResult var0) {
   }

   public int getLayoutId() {
      return R.layout.activity_uninstall;
   }

   public void initData() {
      BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final UninstallActivity this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               PackageManager var13 = this.this$0.getApplicationContext().getPackageManager();
               List var6 = var13.getInstalledApplications(128);
               Intrinsics.checkNotNullExpressionValue(var6, "packageManager.getInstal…ageManager.GET_META_DATA)");
               Iterable var7 = (Iterable)var6;
               Collection var16 = (Collection)(new ArrayList());
               Iterator var8 = var7.iterator();

               while(true) {
                  boolean var4 = var8.hasNext();
                  boolean var3 = false;
                  ApplicationInfo var9;
                  boolean var15;
                  if (!var4) {
                     Iterable var20 = (Iterable)((List)var16);
                     UninstallActivity var18 = this.this$0;
                     var16 = (Collection)(new ArrayList());
                     var8 = var20.iterator();

                     while(var8.hasNext()) {
                        Object var24;
                        label65: {
                           label64: {
                              var24 = var8.next();
                              ApplicationInfo var10 = (ApplicationInfo)var24;
                              if (Intrinsics.areEqual(((ActivityUninstallBinding)var18.getBinding()).vSwitch.getTag(), Boxing.boxInt(4))) {
                                 if (!CollectionsKt.listOf(new String[]{"com.tpln.protection", "com.tpln.clauncher"}).contains(var10.packageName)) {
                                    String var11 = var10.packageName;
                                    Intrinsics.checkNotNullExpressionValue(var11, "it.packageName");
                                    if (StringsKt.contains$default((CharSequence)var11, (CharSequence)"tpln", false, 2, (Object)null)) {
                                       break label64;
                                    }

                                    var11 = var10.packageName;
                                    Intrinsics.checkNotNullExpressionValue(var11, "it.packageName");
                                    if (StringsKt.contains$default((CharSequence)var11, (CharSequence)"tp", false, 2, (Object)null)) {
                                       break label64;
                                    }

                                    String var27 = var10.packageName;
                                    Intrinsics.checkNotNullExpressionValue(var27, "it.packageName");
                                    if (StringsKt.contains$default((CharSequence)var27, (CharSequence)"ReadApp", false, 2, (Object)null)) {
                                       break label64;
                                    }
                                 }
                              } else {
                                 CharSequence var28 = (CharSequence)TPS.INSTANCE.get("PACKAGE_NAME_LIST", "");
                                 String var12 = var10.packageName;
                                 Intrinsics.checkNotNullExpressionValue(var12, "it.packageName");
                                 if (StringsKt.contains$default(var28, (CharSequence)var12, false, 2, (Object)null) && !CollectionsKt.listOf(new String[]{"com.tpln.protection", "com.tpln.clauncher"}).contains(var10.packageName)) {
                                    break label64;
                                 }
                              }

                              var15 = false;
                              break label65;
                           }

                           var15 = true;
                        }

                        if (var15) {
                           var16.add(var24);
                        }
                     }

                     var7 = (Iterable)((List)var16);
                     var16 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));
                     Iterator var21 = var7.iterator();

                     while(var21.hasNext()) {
                        ApplicationInfo var23 = (ApplicationInfo)var21.next();
                        var9 = var13.getApplicationInfo(var23.packageName, 0);
                        Intrinsics.checkNotNullExpressionValue(var9, "packageManager.getApplic…onInfo(it.packageName, 0)");
                        String var26 = var13.getApplicationLabel(var9).toString();
                        String var25 = var23.packageName;
                        Intrinsics.checkNotNullExpressionValue(var25, "it.packageName");
                        var16.add(new PackageInfo(var25, var26, false, 4, (DefaultConstructorMarker)null));
                     }

                     var6 = (List)var16;
                     CoroutineContext var14 = (CoroutineContext)Dispatchers.getMain();
                     Function2 var22 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, var6, (Continuation)null) {
                        final List<PackageInfo> $list;
                        int label;
                        final UninstallActivity this$0;

                        {
                           this.this$0 = var1;
                           this.$list = var2;
                        }

                        public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                           return (Continuation)(new <anonymous constructor>(this.this$0, this.$list, var2));
                        }

                        public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                           return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                        }

                        public final Object invokeSuspend(Object var1) {
                           IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           if (this.label == 0) {
                              ResultKt.throwOnFailure(var1);
                              ((ActivityUninstallBinding)this.this$0.getBinding()).vSwitch.setTag(Boxing.boxInt(0));
                              this.this$0.getUninstallAdapter().setData(this.$list);
                              return Unit.INSTANCE;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     });
                     Continuation var19 = (Continuation)this;
                     this.label = 1;
                     if (BuildersKt.withContext(var14, var22, var19) == var5) {
                        return var5;
                     }
                     break;
                  }

                  Object var17 = var8.next();
                  var9 = (ApplicationInfo)var17;
                  var15 = var3;
                  if ((var9.flags & 1) == 0) {
                     var15 = var3;
                     if ((var9.flags & 128) == 0) {
                        var15 = true;
                     }
                  }

                  if (var15) {
                     var16.add(var17);
                  }
               }
            }

            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   public void initObserve() {
   }

   public void initView() {
      IntentFilter var1 = new IntentFilter("android.intent.action.PACKAGE_REMOVED");
      var1.addDataScheme("package");
      this.registerReceiver((BroadcastReceiver)this.getUninstallBroadcastReceiver(), var1);
      ViewKt.clickDelay$default((View)((ActivityUninstallBinding)this.getBinding()).ivBack, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final UninstallActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      })), 0, 0, false, 14, (Object)null);
      ((ActivityUninstallBinding)this.getBinding()).rvPackage.setAdapter((RecyclerView.Adapter)this.getUninstallAdapter());
      ((ActivityUninstallBinding)this.getBinding()).rvPackage.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager((Context)this)));
      ViewKt.clickDelay$default((View)((ActivityUninstallBinding)this.getBinding()).btnSure, (Function1)((Function1)(new Function1<Button, Unit>(this) {
         final UninstallActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Button var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Iterable var2 = (Iterable)this.this$0.getUninstallAdapter().getData();
            Collection var5 = (Collection)(new ArrayList());
            Iterator var7 = var2.iterator();

            while(var7.hasNext()) {
               Object var3 = var7.next();
               if (((PackageInfo)var3).isChecked()) {
                  var5.add(var3);
               }
            }

            List var8 = (List)var5;
            UninstallActivity var6 = this.this$0;
            if (var8.isEmpty()) {
               UIExtsKt.toast$default((Activity)((Activity)var6), var6.getString(R.string.login_app_unload_tip), 0, 2, (Object)null);
            } else {
               var7 = ((Iterable)var8).iterator();

               while(var7.hasNext()) {
                  PackageInfo var4 = (PackageInfo)var7.next();
                  StringBuilder var9 = new StringBuilder();
                  var9.append("package:");
                  var9.append(var4.getPackageName());
                  Intent var10 = new Intent("android.intent.action.DELETE", Uri.parse(var9.toString()));
                  var6.uninstallAppLauncher.launch(var10);
               }

            }
         }
      })), 0, 0, false, 14, (Object)null);
      ((ActivityUninstallBinding)this.getBinding()).vSwitch.setOnClickListener(new UninstallActivity$$ExternalSyntheticLambda0(this));
   }

   protected void onDestroy() {
      super.onDestroy();
      this.uninstallAppLauncher.unregister();
      this.unregisterReceiver((BroadcastReceiver)this.getUninstallBroadcastReceiver());
   }
}
