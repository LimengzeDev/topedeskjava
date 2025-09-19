package com.tpln.mvvm.activity;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tpln.core.base.ui.activity.BaseActivity;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\b&\u0018\u0000 B*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u0004:\u0001BB\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010\u0007H&J\u001a\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020\u001eH\u0016J\b\u0010'\u001a\u00020\u001eH\u0002J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020)H\u0016J\b\u0010+\u001a\u00020)H\u0016J\b\u0010,\u001a\u00020!H\u0016J\b\u0010-\u001a\u00020!H\u0016J\b\u0010.\u001a\u00020!H\u0016J\b\u0010/\u001a\u00020!H\u0016J\b\u00100\u001a\u00020%H\u0016J\b\u00101\u001a\u00020%H\u0016J%\u00102\u001a\u00020\u001e2\n\b\u0001\u00102\u001a\u0004\u0018\u00010)2\n\b\u0001\u00103\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0002\u00104J\b\u00105\u001a\u00020\u001eH\u0016J\u001a\u00106\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u00107\u001a\u00020\u001eH\u0016J!\u00108\u001a\u00020\u001e2\n\b\u0001\u00108\u001a\u0004\u0018\u00010)2\u0006\u00109\u001a\u00020!H\u0016¢\u0006\u0002\u0010:J\u0019\u0010;\u001a\u00020\u001e2\n\b\u0001\u00108\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0002\u0010<J\u0010\u0010=\u001a\u00020\u001e2\u0006\u00109\u001a\u00020!H\u0016J\u0012\u0010>\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010%H\u0002J\u001b\u0010?\u001a\u00020\u001e\"\u0004\b\u0001\u0010\u00012\u0006\u0010@\u001a\u0002H\u0001H\u0016¢\u0006\u0002\u0010AR(\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001a\u0010\u001b¨\u0006C"},
   d2 = {"Lcom/tpln/mvvm/activity/UiStateActivity;", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/tpln/core/base/ui/activity/BaseActivity;", "Lcom/tpln/core/utils/StateViewController;", "()V", "value", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "baseViewModel", "getBaseViewModel", "()Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "setBaseViewModel", "(Lcom/tpln/mvvm/viewmodel/BaseViewModel;)V", "content", "Landroid/widget/FrameLayout;", "getContent", "()Landroid/widget/FrameLayout;", "content$delegate", "Lkotlin/Lazy;", "loadingDialog", "Lcom/tpln/view/dialog/LoadingDialog;", "getLoadingDialog", "()Lcom/tpln/view/dialog/LoadingDialog;", "loadingDialog$delegate", "stateView", "Lcom/tpln/core/base/widget/state/StatusView;", "getStateView", "()Lcom/tpln/core/base/widget/state/StatusView;", "stateView$delegate", "bindAction", "", "bindVm", "checkToLogin", "", "code", "", "message", "", "dismissLoading", "dismissLoadingDialog", "getDialogLoadingIcon", "", "getErrorIcon", "getLoadingIcon", "isLoadingDialogFitWindow", "isShowEmptyButton", "isShowEmptyWithNoData", "isShowRetryButton", "setShowEmptyText", "setShowErrorText", "showEmpty", "drawable", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "showEmptyToDo", "showError", "showErrorToDo", "showLoading", "isShowDialog", "(Ljava/lang/Integer;Z)V", "showLoadingDialog", "(Ljava/lang/Integer;)V", "showNoNet", "showStateError", "showSuccess", "t", "(Ljava/lang/Object;)V", "Companion", "mvvm_release"},
   k = 1,
   mv = {1, 4, 0}
)
public abstract class UiStateActivity<T extends ViewDataBinding> extends BaseActivity<T> implements StateViewController {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String TAG = "UiStateActivity";
   private BaseViewModel baseViewModel;
   private final Lazy content$delegate = LazyKt.lazy((Function0)(new Function0<FrameLayout>(this) {
      final UiStateActivity this$0;

      {
         this.this$0 = var1;
      }

      public final FrameLayout invoke() {
         UiStateActivity var1 = this.this$0;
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
      final UiStateActivity this$0;

      {
         this.this$0 = var1;
      }

      public final LoadingDialog invoke() {
         UiStateActivity var1 = this.this$0;
         Context var2 = (Context)var1;
         Integer var3;
         if (var1.getDialogLoadingIcon() != -1) {
            var3 = this.this$0.getDialogLoadingIcon();
         } else {
            var3 = null;
         }

         LoadingDialog var4 = new LoadingDialog(var2, var3, (Function0)(new Function0<Unit>(this) {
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
         var4.setFitSystemWindow(this.this$0.isLoadingDialogFitWindow());
         return var4;
      }
   }));
   private final Lazy stateView$delegate = LazyKt.lazy((Function0)(new Function0<StatusView>(this) {
      final UiStateActivity this$0;

      {
         this.this$0 = var1;
      }

      public final StatusView invoke() {
         UiStateActivity var1 = this.this$0;
         StatusView var2;
         if (!(var1 instanceof HeaderController) && !(var1 instanceof FooterController)) {
            var2 = ((ActivityFullStateLayoutBinding)var1.getRootBinding()).stateView;
         } else {
            var2 = ((ActivityRootStateLayoutBinding)var1.getRootBinding()).stateView;
         }

         return var2;
      }
   }));

   private final void dismissLoadingDialog() {
      if (!this.isFinishing()) {
         this.getLoadingDialog().dismiss();
      }
   }

   private final LoadingDialog getLoadingDialog() {
      return (LoadingDialog)this.loadingDialog$delegate.getValue();
   }

   private final void showLoadingDialog(Integer var1) {
      this.getLoadingDialog().setShowLoading(var1);
   }

   private final void showStateError(String var1) {
      if (!this.isFinishing()) {
         if (this.isShowRetryButton()) {
            if (this.getErrorIcon() != -1) {
               this.getStateView().showError(var1, this.getErrorIcon(), true, this.setShowErrorText(), (Function0)(new Function0<Unit>(this) {
                  final UiStateActivity this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke() {
                     this.this$0.showErrorToDo();
                  }
               }));
            } else {
               StatusView.showError$default(this.getStateView(), var1, 0, true, this.setShowErrorText(), (Function0)(new Function0<Unit>(this) {
                  final UiStateActivity this$0;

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
   }

   public void bindAction() {
      this.setBaseViewModel(this.bindVm());
   }

   public abstract BaseViewModel bindVm();

   public boolean checkToLogin(long var1, String var3) {
      return MyUtilsKt.clearToLogin(var1, var3);
   }

   public void dismissLoading() {
      this.dismissLoadingDialog();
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

   public boolean isShowEmptyWithNoData() {
      return true;
   }

   public boolean isShowRetryButton() {
      return false;
   }

   public final void setBaseViewModel(BaseViewModel var1) {
      this.baseViewModel = var1;
      this.getStateView().setOnRetryListener((StatusView.OnRetryListener)(new StatusView.OnRetryListener(this) {
         final UiStateActivity this$0;

         {
            this.this$0 = var1;
         }

         public void onRetry(View var1) {
            this.this$0.initData();
         }
      }));
      var1 = this.baseViewModel;
      if (var1 != null) {
         if (var1.getMData().get("state_livedata_key") != null) {
            var1.getMData().remove("state_livedata_key");
         }

         MutableLiveData var2 = new MutableLiveData();
         ((Map)var1.getMData()).put("state_livedata_key", var2);
         ((LiveData)var2).observe((LifecycleOwner)this, (Observer)(new Observer<T>(this) {
            final UiStateActivity this$0;

            public {
               this.this$0 = var1;
            }

            public final void onChanged(T var1) {
               Result var3 = (Result)var1;
               UiStateActivity var2;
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
               } else {
                  this.this$0.showNoNet(true);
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

               String var6 = this.setShowEmptyText();
               UiStateActivity var7 = (UiStateActivity)this;
               var9.showEmpty(var8, var4, true, var6, (Function0)(new Function0<Unit>(this) {
                  public final void invoke() {
                     ((UiStateActivity)this.receiver).showEmptyToDo();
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
      if (!this.isFinishing()) {
         if (!this.checkToLogin(var1, var3)) {
            boolean var5 = this.getLoadingDialog().isShowing();
            boolean var4 = false;
            if (var5) {
               this.dismissLoadingDialog();
               if (var1 == -1001L) {
                  UIExtsKt.toast((Activity)this, R.string.no_net_toast);
               } else if (var1 == -1000L) {
                  if (AppManagerKt.getDebugConfig()) {
                     UIExtsKt.toast$default((Activity)this, var3, 0, 2, (Object)null);
                  } else {
                     UIExtsKt.toast((Activity)this, R.string.error_data);
                  }
               }
            } else {
               FrameLayout var6 = this.getContent();
               Intrinsics.checkNotNullExpressionValue(var6, "content");
               if (((View)var6).getVisibility() == 8) {
                  var4 = true;
               }

               if (var4) {
                  if (var1 == -1001L) {
                     this.showStateError(this.getResources().getString(R.string.no_net_toast));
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
   }

   public void showErrorToDo() {
      this.initData();
   }

   public void showLoading(Integer var1, boolean var2) {
      if (!this.isFinishing()) {
         L.d("UiStateActivity showLoading");
         int var3 = -1;
         if (var2) {
            if (var1 != null) {
               var3 = var1;
            }

            this.showLoadingDialog(var3);
         } else {
            FrameLayout var4 = this.getContent();
            Intrinsics.checkNotNullExpressionValue(var4, "content");
            ((View)var4).setVisibility(8);
            if (this.getLoadingIcon() != -1) {
               this.getStateView().showLoading(var1, this.getLoadingIcon());
            } else {
               StatusView.showLoading$default(this.getStateView(), var1, 0, 2, (Object)null);
            }
         }

      }
   }

   public void showNoNet(boolean var1) {
      UIExtsKt.toast((Activity)this, R.string.no_net_toast);
   }

   public <T> void showSuccess(T var1) {
      L.d("showSuccess");
      if (!this.isFinishing()) {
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

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"},
      d2 = {"Lcom/tpln/mvvm/activity/UiStateActivity$Companion;", "", "()V", "TAG", "", "mvvm_release"},
      k = 1,
      mv = {1, 4, 0}
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
