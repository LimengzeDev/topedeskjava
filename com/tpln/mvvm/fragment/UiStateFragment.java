package com.tpln.mvvm.fragment;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tpln.core.base.ui.fragment.BaseFragment;
import com.tpln.core.base.widget.state.StatusView;
import com.tpln.core.databinding.ActivityFullStateLayoutBinding;
import com.tpln.core.databinding.ActivityRootStateLayoutBinding;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.FooterController;
import com.tpln.core.utils.HeaderController;
import com.tpln.core.utils.L;
import com.tpln.core.utils.MyUtilsKt;
import com.tpln.core.utils.StateViewController;
import com.tpln.mvvm.R;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.dialog.LoadingDialog;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010\u0007H&J\u001a\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020\u001eH\u0004J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020(H\u0016J\b\u0010*\u001a\u00020(H\u0016J\b\u0010+\u001a\u00020!H\u0016J\b\u0010,\u001a\u00020!H\u0016J\b\u0010-\u001a\u00020!H\u0016J\b\u0010.\u001a\u00020\u001eH\u0016J\b\u0010/\u001a\u00020%H\u0016J\b\u00100\u001a\u00020%H\u0016J%\u00101\u001a\u00020\u001e2\n\b\u0001\u00101\u001a\u0004\u0018\u00010(2\n\b\u0001\u00102\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0002\u00103J\b\u00104\u001a\u00020\u001eH\u0016J\u001a\u00105\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u00106\u001a\u00020\u001eH\u0016J!\u00107\u001a\u00020\u001e2\n\b\u0001\u00107\u001a\u0004\u0018\u00010(2\u0006\u00108\u001a\u00020!H\u0016¢\u0006\u0002\u00109J\u0019\u0010:\u001a\u00020\u001e2\n\b\u0001\u00107\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0002\u0010;J\u0010\u0010<\u001a\u00020\u001e2\u0006\u00108\u001a\u00020!H\u0016J\u0012\u0010=\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010%H\u0002J\u001b\u0010>\u001a\u00020\u001e\"\u0004\b\u0001\u0010\u00012\u0006\u0010?\u001a\u0002H\u0001H\u0016¢\u0006\u0002\u0010@R(\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001a\u0010\u001b¨\u0006A"},
   d2 = {"Lcom/tpln/mvvm/fragment/UiStateFragment;", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/tpln/core/base/ui/fragment/BaseFragment;", "Lcom/tpln/core/utils/StateViewController;", "()V", "value", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "baseViewModel", "getBaseViewModel", "()Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "setBaseViewModel", "(Lcom/tpln/mvvm/viewmodel/BaseViewModel;)V", "content", "Landroid/widget/FrameLayout;", "getContent", "()Landroid/widget/FrameLayout;", "content$delegate", "Lkotlin/Lazy;", "loadingDialog", "Lcom/tpln/view/dialog/LoadingDialog;", "getLoadingDialog", "()Lcom/tpln/view/dialog/LoadingDialog;", "loadingDialog$delegate", "stateView", "Lcom/tpln/core/base/widget/state/StatusView;", "getStateView", "()Lcom/tpln/core/base/widget/state/StatusView;", "stateView$delegate", "bindAction", "", "bindVm", "checkToLogin", "", "code", "", "message", "", "dismissLoadingDialog", "getDialogLoadingIcon", "", "getErrorIcon", "getLoadingIcon", "isLoadingDialogFitWindow", "isShowEmptyButton", "isShowRetryButton", "onDestroyView", "setShowEmptyText", "setShowErrorText", "showEmpty", "drawable", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "showEmptyToDo", "showError", "showErrorToDo", "showLoading", "isShowDialog", "(Ljava/lang/Integer;Z)V", "showLoadingDialog", "(Ljava/lang/Integer;)V", "showNoNet", "showStateError", "showSuccess", "t", "(Ljava/lang/Object;)V", "mvvm_release"},
   k = 1,
   mv = {1, 4, 0}
)
public abstract class UiStateFragment<T extends ViewDataBinding> extends BaseFragment<T> implements StateViewController {
   private BaseViewModel baseViewModel;
   private final Lazy content$delegate = LazyKt.lazy((Function0)(new Function0<FrameLayout>(this) {
      final UiStateFragment this$0;

      {
         this.this$0 = var1;
      }

      public final FrameLayout invoke() {
         UiStateFragment var1 = this.this$0;
         FrameLayout var2;
         if (!(var1 instanceof HeaderController) && !(var1 instanceof FooterController)) {
            var2 = ((ActivityFullStateLayoutBinding)var1.getRootBinding()).content;
         } else {
            var2 = ((ActivityRootStateLayoutBinding)var1.getRootBinding()).content;
         }

         return var2;
      }
   }));
   private final Lazy loadingDialog$delegate = LazyKt.lazy((Function0)(new Function0<LoadingDialog>(this) {
      final UiStateFragment this$0;

      {
         this.this$0 = var1;
      }

      public final LoadingDialog invoke() {
         Context var2 = this.this$0.requireContext();
         Intrinsics.checkNotNullExpressionValue(var2, "requireContext()");
         Integer var1;
         if (this.this$0.getDialogLoadingIcon() != -1) {
            var1 = this.this$0.getDialogLoadingIcon();
         } else {
            var1 = null;
         }

         LoadingDialog var3 = new LoadingDialog(var2, var1, (Function0)(new Function0<Unit>(this) {
            final <undefinedtype> this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke() {
               BaseViewModel var1 = this.this$0.this$0.getBaseViewModel();
               if (var1 != null) {
                  var1.cancel();
               }

            }
         }));
         var3.setFitSystemWindow(this.this$0.isLoadingDialogFitWindow());
         return var3;
      }
   }));
   private final Lazy stateView$delegate = LazyKt.lazy((Function0)(new Function0<StatusView>(this) {
      final UiStateFragment this$0;

      {
         this.this$0 = var1;
      }

      public final StatusView invoke() {
         UiStateFragment var1 = this.this$0;
         StatusView var2;
         if (!(var1 instanceof HeaderController) && !(var1 instanceof FooterController)) {
            var2 = ((ActivityFullStateLayoutBinding)var1.getRootBinding()).stateView;
         } else {
            var2 = ((ActivityRootStateLayoutBinding)var1.getRootBinding()).stateView;
         }

         return var2;
      }
   }));

   private final LoadingDialog getLoadingDialog() {
      return (LoadingDialog)this.loadingDialog$delegate.getValue();
   }

   private final void showLoadingDialog(Integer var1) {
      L.dl("tp-mvvm", "显示loading");
      this.getLoadingDialog().setShowLoading(var1);
   }

   private final void showStateError(String var1) {
      if (this.isShowRetryButton()) {
         if (this.getErrorIcon() != -1) {
            this.getStateView().showError(var1, this.getErrorIcon(), true, this.setShowErrorText(), (Function0)(new Function0<Unit>(this) {
               final UiStateFragment this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke() {
                  this.this$0.showErrorToDo();
               }
            }));
         } else {
            StatusView.showError$default(this.getStateView(), var1, 0, true, this.setShowErrorText(), (Function0)(new Function0<Unit>(this) {
               final UiStateFragment this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke() {
                  this.this$0.showErrorToDo();
               }
            }), 2, (Object)null);
         }
      } else if (this.getErrorIcon() != -1) {
         StatusView.showError$default(this.getStateView(), var1, this.getErrorIcon(), false, (String)null, (Function0)null, 28, (Object)null);
      } else {
         StatusView.showError$default(this.getStateView(), var1, 0, false, (String)null, (Function0)null, 30, (Object)null);
      }

   }

   public void bindAction() {
      this.setBaseViewModel(this.bindVm());
   }

   public abstract BaseViewModel bindVm();

   public boolean checkToLogin(long var1, String var3) {
      return MyUtilsKt.clearToLogin(var1, var3);
   }

   protected final void dismissLoadingDialog() {
      L.dl("tp-mvvm", "隐藏loading");
      this.getLoadingDialog().dismiss();
   }

   public final BaseViewModel getBaseViewModel() {
      return this.baseViewModel;
   }

   public final FrameLayout getContent() {
      return (FrameLayout)this.content$delegate.getValue();
   }

   public int getDialogLoadingIcon() {
      return -1;
   }

   public int getErrorIcon() {
      return -1;
   }

   public int getLoadingIcon() {
      return -1;
   }

   public final StatusView getStateView() {
      return (StatusView)this.stateView$delegate.getValue();
   }

   public boolean isLoadingDialogFitWindow() {
      return false;
   }

   public boolean isShowEmptyButton() {
      return false;
   }

   public boolean isShowRetryButton() {
      return false;
   }

   public void onDestroyView() {
      super.onDestroyView();
      this.dismissLoadingDialog();
   }

   public final void setBaseViewModel(BaseViewModel var1) {
      this.dismissLoadingDialog();
      BaseViewModel var2 = this.baseViewModel;
      if (var2 != null) {
         if (var2.getMData().get("state_livedata_key") != null) {
            var2.getMData().remove("state_livedata_key");
         }

         MutableLiveData var3 = new MutableLiveData();
         ((Map)var2.getMData()).put("state_livedata_key", var3);
         var3.removeObservers((LifecycleOwner)this);
      }

      var2 = this.baseViewModel;
      if (var2 != null) {
         var2.removeLiveData("state_livedata_key");
      }

      this.baseViewModel = var1;
      this.getStateView().setOnRetryListener((StatusView.OnRetryListener)(new StatusView.OnRetryListener(this) {
         final UiStateFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onRetry(View var1) {
            this.this$0.initData();
         }
      }));
      var2 = this.baseViewModel;
      if (var2 != null) {
         if (var2.getMData().get("state_livedata_key") != null) {
            var2.getMData().remove("state_livedata_key");
         }

         MutableLiveData var4 = new MutableLiveData();
         ((Map)var2.getMData()).put("state_livedata_key", var4);
         ((LiveData)var4).observe((LifecycleOwner)this, (Observer)(new Observer<T>(this) {
            final UiStateFragment this$0;

            public {
               this.this$0 = var1;
            }

            public final void onChanged(T var1) {
               Result var3 = (Result)var1;
               UiStateFragment var2;
               if (var3 instanceof Result.Loading) {
                  var2 = this.this$0;
                  Result.Loading var4 = (Result.Loading)var3;
                  var2.showLoading(var4.getShowLoading(), var4.isShowDialog());
               } else if (var3 instanceof Result.Success) {
                  Result.Success var5 = (Result.Success)var3;
                  if (var5.isDismissLoading()) {
                     this.this$0.showSuccess(var5.getData());
                  }
               } else if (var3 instanceof Result.NoData) {
                  var2 = this.this$0;
                  Result.NoData var6 = (Result.NoData)var3;
                  var2.showEmpty(var6.getText(), var6.getDrawable());
               } else if (var3 instanceof Result.Error) {
                  var2 = this.this$0;
                  Result.Error var7 = (Result.Error)var3;
                  var2.showError(var7.getCode(), var7.getMessage());
               } else if (var3 instanceof Result.NoNet) {
                  this.this$0.showNoNet(((Result.NoNet)var3).isShowDialog());
               }

            }
         }));
      }

   }

   public String setShowEmptyText() {
      return "";
   }

   public String setShowErrorText() {
      return "";
   }

   public void showEmpty(Integer var1, Integer var2) {
      L.d("showEmpty");
      if (this.getLoadingDialog().isShowing()) {
         this.dismissLoadingDialog();
      } else {
         FrameLayout var5 = this.getContent();
         Intrinsics.checkNotNullExpressionValue(var5, "content");
         boolean var3;
         if (((View)var5).getVisibility() == 8) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            int var4;
            int var8;
            StatusView var9;
            if (this.isShowEmptyButton()) {
               var9 = this.getStateView();
               if (var1 != null) {
                  var8 = var1;
               } else {
                  var8 = R.string.empty_content;
               }

               if (var2 != null) {
                  var4 = var2;
               } else {
                  var4 = R.drawable.data_is_empty;
               }

               String var7 = this.setShowEmptyText();
               UiStateFragment var6 = (UiStateFragment)this;
               var9.showEmpty(var8, var4, true, var7, (Function0)(new Function0<Unit>(this) {
                  public final void invoke() {
                     ((UiStateFragment)this.receiver).showEmptyToDo();
                  }
               }));
            } else {
               var9 = this.getStateView();
               if (var1 != null) {
                  var8 = var1;
               } else {
                  var8 = R.string.empty_content;
               }

               if (var2 != null) {
                  var4 = var2;
               } else {
                  var4 = R.drawable.data_is_empty;
               }

               StatusView.showEmpty$default(var9, var8, var4, false, (String)null, (Function0)null, 28, (Object)null);
            }
         }
      }

   }

   public void showEmptyToDo() {
   }

   public void showError(long var1, String var3) {
      if (!this.checkToLogin(var1, var3)) {
         if (this.getLoadingDialog().isShowing()) {
            this.dismissLoadingDialog();
            if (var1 == -1001L) {
               UIExtsKt.toast((Fragment)this, R.string.no_net_toast);
            } else if (var1 == -1000L) {
               if (AppManagerKt.getDebugConfig()) {
                  UIExtsKt.toast$default((Fragment)this, var3, 0, 2, (Object)null);
               } else {
                  UIExtsKt.toast((Fragment)this, R.string.error_data);
               }
            }
         } else {
            FrameLayout var5 = this.getContent();
            Intrinsics.checkNotNullExpressionValue(var5, "content");
            boolean var4;
            if (((View)var5).getVisibility() == 8) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (var4) {
               if (var1 == -1001L) {
                  StatusView.showError$default(this.getStateView(), R.string.no_net_toast, 0, 2, (Object)null);
               } else if (var1 == -1000L) {
                  if (AppManagerKt.getDebugConfig()) {
                     this.showStateError(var3);
                  } else {
                     this.showStateError(this.getResources().getString(R.string.error_data));
                  }
               } else if (AppManagerKt.getDebugConfig()) {
                  this.showStateError(var3);
               } else {
                  this.showStateError(this.getResources().getString(R.string.error_data));
               }
            }
         }
      }

   }

   public void showErrorToDo() {
      this.initData();
   }

   public void showLoading(Integer var1, boolean var2) {
      L.d("UiStateActivity showLoading");
      if (var2) {
         this.showLoadingDialog(var1);
      } else {
         FrameLayout var3 = this.getContent();
         Intrinsics.checkNotNullExpressionValue(var3, "content");
         ((View)var3).setVisibility(8);
         if (this.getLoadingIcon() != -1) {
            this.getStateView().showLoading(var1, this.getLoadingIcon());
         } else {
            StatusView.showLoading$default(this.getStateView(), var1, 0, 2, (Object)null);
         }
      }

   }

   public void showNoNet(boolean var1) {
      UIExtsKt.toast((Fragment)this, R.string.no_net_toast);
   }

   public <T> void showSuccess(T var1) {
      L.d("showSuccess");
      if (this.getLoadingDialog().isShowing()) {
         this.dismissLoadingDialog();
      } else {
         FrameLayout var2 = this.getContent();
         Intrinsics.checkNotNullExpressionValue(var2, "content");
         ((View)var2).setVisibility(0);
         this.getStateView().showContent();
      }

   }
}
