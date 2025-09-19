package com.tpln.clauncher.activity;

import android.app.AppOpsManager;
import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.os.Build.VERSION;
import android.text.SpannableStringBuilder;
import android.text.format.Formatter;
import android.view.View;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.clauncher.bean.AppInfo;
import com.tpln.clauncher.databinding.ActivityClearCacheBinding;
import com.tpln.clauncher.viewmodel.PersonCenterViewModel;
import com.tpln.core.exts.ViewKt;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.desktop_login.view.DeskTopCommonDialog;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0016j\b\u0012\u0004\u0012\u00020\u000b`\u0017H\u0007J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0017J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\"\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00192\b\u0010 \u001a\u0004\u0018\u00010!H\u0015J\b\u0010\"\u001a\u00020\u001bH\u0003J\b\u0010#\u001a\u00020\u001bH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u000e\u0010\u000f¨\u0006$"},
   d2 = {"Lcom/tpln/clauncher/activity/ClearCacheSetActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/clauncher/databinding/ActivityClearCacheBinding;", "()V", "adapter", "com/tpln/clauncher/activity/ClearCacheSetActivity$adapter$2$1", "getAdapter", "()Lcom/tpln/clauncher/activity/ClearCacheSetActivity$adapter$2$1;", "adapter$delegate", "Lkotlin/Lazy;", "selectAppInfo", "Lcom/tpln/clauncher/bean/AppInfo;", "viewModel", "Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "checkUsagePermission", "", "getAllAppInfo", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getLayoutId", "", "initData", "", "initObserve", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "requestAppData", "showSettingDialog", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ClearCacheSetActivity extends DeskTopUiStateActivity<ActivityClearCacheBinding> {
   private final Lazy adapter$delegate;
   private AppInfo selectAppInfo;
   private final Lazy viewModel$delegate;

   public ClearCacheSetActivity() {
      // $FF: Couldn't be decompiled
   }

   private final boolean checkUsagePermission() {
      if (VERSION.SDK_INT >= 19) {
         Object var2 = this.getSystemService("appops");
         Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type android.app.AppOpsManager");
         boolean var1;
         if (((AppOpsManager)var2).checkOpNoThrow("android:get_usage_stats", Process.myUid(), this.getPackageName()) == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (!var1) {
            return false;
         }
      }

      return true;
   }

   private final <undefinedtype> getAdapter() {
      return (<undefinedtype>)this.adapter$delegate.getValue();
   }

   private final PersonCenterViewModel getViewModel() {
      return (PersonCenterViewModel)this.viewModel$delegate.getValue();
   }

   private final void requestAppData() {
      this.showLoading(2131821010, true);
      BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final ClearCacheSetActivity this$0;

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
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               ArrayList var4 = this.this$0.getAllAppInfo();
               CoroutineContext var6 = (CoroutineContext)Dispatchers.getMain();
               Function2 var7 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, var4, (Continuation)null) {
                  final ArrayList<AppInfo> $list;
                  int label;
                  final ClearCacheSetActivity this$0;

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
                        this.this$0.dismissLoading();
                        this.this$0.getAdapter().setData((List)this.$list);
                        return Unit.INSTANCE;
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               });
               Continuation var5 = (Continuation)this;
               this.label = 1;
               if (BuildersKt.withContext(var6, var7, var5) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   private final void showSettingDialog() {
      DeskTopCommonDialog var1 = new DeskTopCommonDialog((Context)this, "该功能需要手动开启使用情况访问权限,是否打开设置页面?", 2131821415, (SpannableStringBuilder)null, 0, false, true, false, "取消", "确定", (String)null, false, true, 0, 0, (String)null, (String)null, 126136, (DefaultConstructorMarker)null);
      var1.setClickTwoEvent((Function1)(new Function1<Integer, Unit>(var1, this) {
         final DeskTopCommonDialog $dialog;
         final ClearCacheSetActivity this$0;

         {
            this.$dialog = var1;
            this.this$0 = var2;
         }

         public final void invoke(int var1) {
            if (var1 == 0) {
               this.$dialog.dismiss();
               this.this$0.finish();
            } else {
               this.$dialog.dismiss();
               Intent var2 = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
               this.this$0.startActivityForResult(var2, 1);
            }

         }
      }));
      var1.setCancelable(false);
      var1.setCanceledOnTouchOutside(false);
      var1.show();
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public final ArrayList<AppInfo> getAllAppInfo() {
      ArrayList var4 = new ArrayList();
      Object var5 = this.getSystemService("storagestats");
      Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
      StorageStatsManager var12 = (StorageStatsManager)var5;
      List var6 = this.getPackageManager().getInstalledPackages(0);
      Intrinsics.checkNotNullExpressionValue(var6, "packageManager.getInstalledPackages(0)");
      Iterator var13 = var6.iterator();

      while(var13.hasNext()) {
         PackageInfo var7 = (PackageInfo)var13.next();
         if ((var7.applicationInfo.flags & 1) == 0) {
            int var1 = var7.applicationInfo.uid;
            UUID var8 = var7.applicationInfo.storageUuid;

            try {
               StorageStats var9 = var12.queryStatsForUid(var8, var1);
               Intrinsics.checkNotNullExpressionValue(var9, "ssm.queryStatsForUid(storageUuid, uid)");
               long var2 = var9.getCacheBytes();
               String var14 = Formatter.formatFileSize((Context)this, var2);
               AppInfo var10 = new AppInfo();
               var10.setCacheBytes(var2);
               var10.setMemory(var14);
               var10.setUid(var1);
               var10.setStorageUuid(var8);
               var10.setIcon(var7.applicationInfo.loadIcon(this.getPackageManager()));
               var10.setLabel(this.getPackageManager().getApplicationLabel(var7.applicationInfo).toString());
               var10.setPackageName(var7.applicationInfo.packageName);
               var4.add(var10);
            } catch (IOException var11) {
               var11.printStackTrace();
            }
         }
      }

      return var4;
   }

   public int getLayoutId() {
      return 2131492903;
   }

   public void initData() {
      ((ActivityClearCacheBinding)this.getBinding()).setViewModel(this.getViewModel());
      ActivityClearCacheBinding var2 = (ActivityClearCacheBinding)this.getBinding();
      ViewKt.clickDelay$default((View)var2.ivBack, (Function1)(new Function1<ImageView, Unit>(this) {
         final ClearCacheSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      }), 0, 0, false, 14, (Object)null);
      RecyclerView var3 = var2.rclAppList;
      Context var1 = (Context)this;
      var3.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager(var1)));
      var2.rclAppList.addItemDecoration((RecyclerView.ItemDecoration)(new DividerItemDecoration(var1, 1)));
      var2.rclAppList.setAdapter((RecyclerView.Adapter)this.getAdapter());
      if (this.checkUsagePermission()) {
         this.requestAppData();
      } else {
         this.showSettingDialog();
      }

   }

   public void initObserve() {
   }

   protected void onActivityResult(int var1, int var2, Intent var3) {
      super.onActivityResult(var1, var2, var3);
      boolean var9 = true;
      if (var1 != 1) {
         if (var1 == 2) {
            AppInfo var10 = this.selectAppInfo;
            if (var10 != null) {
               Object var6 = this.getSystemService("storagestats");
               Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
               StorageStatsManager var12 = (StorageStatsManager)var6;
               UUID var7 = var10.getStorageUuid();
               Intrinsics.checkNotNull(var7);
               StorageStats var13 = var12.queryStatsForUid(var7, var10.getUid());
               Intrinsics.checkNotNullExpressionValue(var13, "ssm.queryStatsForUid(it.storageUuid!!, it.uid)");
               long var4 = var13.getCacheBytes();
               String var14 = Formatter.formatFileSize((Context)this, var4);
               var10.setCacheBytes(var4);
               var10.setMemory(var14);
               this.getAdapter().notifyDataSetChanged();
            }
         }
      } else {
         Object var11 = this.getSystemService("appops");
         Intrinsics.checkNotNull(var11, "null cannot be cast to non-null type android.app.AppOpsManager");
         boolean var8;
         if (((AppOpsManager)var11).checkOpNoThrow("android:get_usage_stats", Process.myUid(), this.getPackageName()) == 0) {
            var8 = var9;
         } else {
            var8 = false;
         }

         if (!var8) {
            this.showSettingDialog();
         } else {
            this.requestAppData();
         }
      }

   }
}
