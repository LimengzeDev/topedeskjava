package com.tpln.clauncher.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tpln.clauncher.databinding.ActivityAboutInfoBinding;
import com.tpln.clauncher.viewmodel.PersonCenterViewModel;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.desktop_login.bean.EditionVO;
import com.tpln.desktop_login.bean.VersionUpdateEntity;
import com.tpln.desktop_login.updateversion.VersionUpdateManager;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0013"},
   d2 = {"Lcom/tpln/clauncher/activity/AboutInfoActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/clauncher/databinding/ActivityAboutInfoBinding;", "()V", "versionUpdateManager", "Lcom/tpln/desktop_login/updateversion/VersionUpdateManager;", "viewModel", "Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initData", "", "initObserve", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AboutInfoActivity extends DeskTopUiStateActivity<ActivityAboutInfoBinding> {
   private VersionUpdateManager versionUpdateManager;
   private final Lazy viewModel$delegate;

   public AboutInfoActivity() {
      ComponentActivity var1 = (ComponentActivity)this;
      Function0 var2 = (Function0)null;
      var2 = (Function0)(new Function0<ViewModelProvider.Factory>(var1) {
         final ComponentActivity $this_viewModels;

         public {
            this.$this_viewModels = var1;
         }

         public final ViewModelProvider.Factory invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
         }
      });
      this.viewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(PersonCenterViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
         final ComponentActivity $this_viewModels;

         public {
            this.$this_viewModels = var1;
         }

         public final ViewModelStore invoke() {
            ViewModelStore var1 = this.$this_viewModels.getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(var1, "viewModelStore");
            return var1;
         }
      }), var2));
   }

   private final PersonCenterViewModel getViewModel() {
      return (PersonCenterViewModel)this.viewModel$delegate.getValue();
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return 2131492893;
   }

   public void initData() {
      ActivityAboutInfoBinding var1 = (ActivityAboutInfoBinding)this.getBinding();
      ViewKt.clickDelay$default((View)var1.ivBack, (Function1)(new Function1<ImageView, Unit>(this) {
         final AboutInfoActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      }), 0, 0, false, 14, (Object)null);
      var1.setViewModel(var1.getViewModel());
      ScreenUtils.getScreenHeight();
      TextView var2;
      if (AppManagerKt.isInternationChannel()) {
         var2 = var1.tvIcpRecord;
         Intrinsics.checkNotNullExpressionValue(var2, "tvIcpRecord");
         ViewKt.gone((View)var2);
      } else {
         var2 = var1.tvIcpRecord;
         Intrinsics.checkNotNullExpressionValue(var2, "tvIcpRecord");
         ViewKt.visible((View)var2);
      }

      var2 = var1.tvXy;
      var2.getPaint().setFlags(8);
      ViewKt.clickDelay$default((View)var2, (Function1)(new Function1<TextView, Unit>(this) {
         final AboutInfoActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.startActivity(new Intent((Context)this.this$0, AgreementActivity.class));
         }
      }), 0, 0, false, 14, (Object)null);
      var2 = var1.tvVersion;
      StringBuilder var3 = new StringBuilder();
      var3.append(this.getString(2131820821));
      var3.append(AppManagerKt.getMetaDataByString("COMPANYVERSIONNAME"));
      String var4 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var4, "StringBuilder().apply(builderAction).toString()");
      var2.setText((CharSequence)var4);
      VersionUpdateManager var5 = new VersionUpdateManager();
      this.versionUpdateManager = var5;
      VersionUpdateManager.checkVersion$default(var5, (Context)this, (String)null, (Function1)(new Function1<Result.Success<VersionUpdateEntity>, Unit>(var1, this) {
         final ActivityAboutInfoBinding $this_run;
         final AboutInfoActivity this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public final void invoke(Result.Success<VersionUpdateEntity> var1) {
            Intrinsics.checkNotNullParameter(var1, "result");
            VersionUpdateEntity var3 = (VersionUpdateEntity)var1.getData();
            boolean var2 = true;
            if (var3 == null || !var3.getHasVersion()) {
               var2 = false;
            }

            if (var2) {
               this.$this_run.tvVersionNew.setVisibility(8);
               this.$this_run.btnNew.setVisibility(0);
               ViewKt.clickDelay$default((View)this.$this_run.btnNew, (Function1)(new Function1<Button, Unit>(this.this$0, var1) {
                  final Result.Success<VersionUpdateEntity> $result;
                  final AboutInfoActivity this$0;

                  {
                     this.this$0 = var1;
                     this.$result = var2;
                  }

                  public final void invoke(Button var1) {
                     Intrinsics.checkNotNullParameter(var1, "it");
                     VersionUpdateManager var2 = this.this$0.versionUpdateManager;
                     if (var2 != null) {
                        Context var3 = (Context)this.this$0;
                        VersionUpdateEntity var4 = (VersionUpdateEntity)this.$result.getData();
                        EditionVO var5;
                        if (var4 != null) {
                           var5 = var4.getEditionVO();
                        } else {
                           var5 = null;
                        }

                        var2.showUpdateDialog(var3, var5, true);
                     }

                  }
               }), 0, 0, false, 14, (Object)null);
            } else {
               this.$this_run.tvVersionNew.setVisibility(0);
               this.$this_run.btnNew.setVisibility(8);
            }

         }
      }), 2, (Object)null);
   }

   public void initObserve() {
   }
}
