package com.tpln.clauncher.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.clauncher.bean.ProductAccountModel;
import com.tpln.clauncher.bean.ProductTypePower;
import com.tpln.clauncher.databinding.ActivityAccountInfoBinding;
import com.tpln.clauncher.databinding.ItemAccountListInfoBinding;
import com.tpln.clauncher.viewmodel.PersonCenterViewModel;
import com.tpln.core.exts.ImageViewKt;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.CharSpanBuilder;
import com.tpln.core.utils.DateUtil;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.webview.builder.WebBuilder;
import com.tpln.webview.builder.WebType;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J0\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0016H\u0016J\u001a\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u0012H\u0016J\b\u0010 \u001a\u00020\u0012H\u0016J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eJ(\u0010%\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u0016H\u0002R'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f¨\u0006)"},
   d2 = {"Lcom/tpln/clauncher/activity/AccountInfoActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/clauncher/databinding/ActivityAccountInfoBinding;", "()V", "mAccountInfoResultAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/clauncher/bean/ProductTypePower;", "Lcom/tpln/clauncher/databinding/ItemAccountListInfoBinding;", "getMAccountInfoResultAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "mAccountInfoResultAdapter$delegate", "Lkotlin/Lazy;", "personCenterViewModel", "Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel;", "getPersonCenterViewModel", "()Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel;", "personCenterViewModel$delegate", "addModuleInfo", "", "binding", "productTypePower", "validColorResId", "", "soonToExpireColorResId", "expiredColorResId", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "handleDescription", "description", "", "initData", "initObserve", "isValidDate", "", "dateStr", "format", "setAccountState", "stateTextResId", "stateBackgroundResId", "textColorResId", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AccountInfoActivity extends DeskTopUiStateActivity<ActivityAccountInfoBinding> {
   private final Lazy mAccountInfoResultAdapter$delegate;
   private final Lazy personCenterViewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$ZRwdNhj7HsKOPRC1DauQtC8mi80(Function1 var0, Object var1) {
      initObserve$lambda$2(var0, var1);
   }

   public AccountInfoActivity() {
      // $FF: Couldn't be decompiled
   }

   private final void addModuleInfo(ItemAccountListInfoBinding var1, ProductTypePower var2, int var3, int var4, int var5) {
      View var8 = View.inflate(var1.getRoot().getContext(), 2131493040, (ViewGroup)null);
      TextView var7 = (TextView)var8.findViewById(2131297486);
      Context var9 = var1.getRoot().getContext();
      int var6 = var2.isInvalid();
      if (var6 != 1) {
         if (var6 != 2) {
            if (var6 == 3) {
               var7.setTextColor(ContextCompat.getColor(var9, var5));
               if (this.isValidDate(var2.getInvalidTime(), "yyyy-MM-dd HH:mm:ss")) {
                  var7.setText((CharSequence)this.getString(2131821094, new Object[]{var2.getProductType(), DateUtil.INSTANCE.timeTransformation(var2.getInvalidTime(), 1), ""}));
               } else {
                  var7.setText((CharSequence)this.getString(2131821094, new Object[]{var2.getProductType(), var2.getInvalidTime(), ""}));
               }
            }
         } else {
            var7.setTextColor(ContextCompat.getColor(var9, var3));
            if (this.isValidDate(var2.getInvalidTime(), "yyyy-MM-dd HH:mm:ss")) {
               var7.setText((CharSequence)this.getString(2131821094, new Object[]{var2.getProductType(), DateUtil.INSTANCE.timeTransformation(var2.getInvalidTime(), 1), ""}));
            } else {
               var7.setText((CharSequence)this.getString(2131821094, new Object[]{var2.getProductType(), var2.getInvalidTime(), ""}));
            }
         }
      } else {
         var7.setTextColor(ContextCompat.getColor(var9, var4));
         if (this.isValidDate(var2.getInvalidTime(), "yyyy-MM-dd HH:mm:ss")) {
            var7.setText((CharSequence)this.getString(2131821094, new Object[]{var2.getProductType(), DateUtil.INSTANCE.timeTransformation(var2.getInvalidTime(), 1), this.getString(2131820591)}));
         } else {
            var7.setText((CharSequence)this.getString(2131821094, new Object[]{var2.getProductType(), var2.getInvalidTime(), this.getString(2131820591)}));
         }
      }

      var1.llModuleContainer.addView(var8);
   }

   private final BaseRVSimpleAdapter<ProductTypePower, ItemAccountListInfoBinding> getMAccountInfoResultAdapter() {
      return (BaseRVSimpleAdapter)this.mAccountInfoResultAdapter$delegate.getValue();
   }

   private final PersonCenterViewModel getPersonCenterViewModel() {
      return (PersonCenterViewModel)this.personCenterViewModel$delegate.getValue();
   }

   private final void handleDescription(ItemAccountListInfoBinding var1, String var2) {
      CharSequence var5 = (CharSequence)var2;
      boolean var3;
      if (var5 != null && var5.length() != 0) {
         var3 = false;
      } else {
         var3 = true;
      }

      TextView var4;
      if (var3) {
         var1.tvTip.setText((CharSequence)"");
         var4 = var1.tvTip;
         Intrinsics.checkNotNullExpressionValue(var4, "binding.tvTip");
         ViewKt.gone((View)var4);
      } else {
         var1.tvTip.setText(var5);
         var4 = var1.tvTip;
         Intrinsics.checkNotNullExpressionValue(var4, "binding.tvTip");
         ViewKt.visible((View)var4);
      }

   }

   private static final void initObserve$lambda$2(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private final void setAccountState(ItemAccountListInfoBinding var1, int var2, int var3, int var4) {
      var1.tvAccountState.setText((CharSequence)this.getString(var2));
      var1.tvAccountState.setBackgroundResource(var3);
      var2 = ContextCompat.getColor(var1.getRoot().getContext(), var4);
      var1.tvAccountName.setTextColor(var2);
      var1.tvAccountTime.setTextColor(var2);
      var1.tvTip.setTextColor(var2);
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getPersonCenterViewModel();
   }

   public int getLayoutId() {
      return 2131492894;
   }

   public void initData() {
      this.getPersonCenterViewModel().getProductPowerDetail();
      ActivityAccountInfoBinding var1 = (ActivityAccountInfoBinding)this.getBinding();
      TextView var2 = var1.tvAccountInfo;
      StringBuilder var3 = new StringBuilder();
      var3.append(this.getString(2131820798));
      var3.append(TPSKV.INSTANCE.getLoginName());
      String var6 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var6, "StringBuilder().apply(builderAction).toString()");
      var2.setText((CharSequence)var6);
      ViewKt.clickDelay$default((View)var1.ivBack, (Function1)(new Function1<ImageView, Unit>(this) {
         final AccountInfoActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivRefresh, (Function1)(new Function1<ImageView, Unit>(this) {
         final AccountInfoActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getPersonCenterViewModel().getProductPowerDetail();
         }
      }), 0, 0, false, 14, (Object)null);
      var1.rvList.setAdapter((RecyclerView.Adapter)this.getMAccountInfoResultAdapter());
      Context var4 = ((ActivityAccountInfoBinding)this.getBinding()).tvRuleDesc.getContext();
      Intrinsics.checkNotNullExpressionValue(var4, "binding.tvRuleDesc.context");
      var6 = this.getString(2131820592);
      Intrinsics.checkNotNullExpressionValue(var6, "getString(R.string.account_info_rule_desc)");
      CharSpanBuilder var5 = new CharSpanBuilder(var4, (CharSequence)var6);
      var6 = this.getString(2131821255);
      Intrinsics.checkNotNullExpressionValue(var6, "getString(R.string.rule_desc)");
      var5 = var5.first(var6).textColor(2131099736);
      var1.tvRuleDesc.setText((CharSequence)var5);
   }

   public void initObserve() {
      this.getPersonCenterViewModel().getAccountInfoDetail().observe((LifecycleOwner)this, new AccountInfoActivity$$ExternalSyntheticLambda0((Function1)(new Function1<Result<? extends ProductAccountModel>, Unit>(this) {
         final AccountInfoActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<ProductAccountModel> var1) {
            boolean var4 = var1 instanceof Result.Success;
            boolean var3 = false;
            Object var5 = null;
            if (var4) {
               Result.Success var8 = (Result.Success)var1;
               if (var8.getData() == null) {
                  UIExtsKt.toast$default((Activity)this.this$0, var8.getMessage(), 0, 2, (Object)null);
               } else {
                  ViewDataBinding var10 = this.this$0.getBinding();
                  AccountInfoActivity var6 = this.this$0;
                  ActivityAccountInfoBinding var7 = (ActivityAccountInfoBinding)var10;
                  BaseRVSimpleAdapter var9 = var6.getMAccountInfoResultAdapter();
                  ProductAccountModel var11 = (ProductAccountModel)var8.getData();
                  List var12;
                  if (var11 != null) {
                     var12 = var11.getProductTypePowerList();
                  } else {
                     var12 = null;
                  }

                  var9.setData(var12);
                  var11 = (ProductAccountModel)var8.getData();
                  boolean var2 = var3;
                  if (var11 != null) {
                     var2 = var3;
                     if (var11.isTestAccount()) {
                        var2 = true;
                     }
                  }

                  TextView var13;
                  if (var2) {
                     var13 = ((ActivityAccountInfoBinding)var6.getBinding()).tvAccountTest;
                     Intrinsics.checkNotNullExpressionValue(var13, "binding.tvAccountTest");
                     ViewKt.visible((View)var13);
                  } else {
                     var13 = ((ActivityAccountInfoBinding)var6.getBinding()).tvAccountTest;
                     Intrinsics.checkNotNullExpressionValue(var13, "binding.tvAccountTest");
                     ViewKt.gone((View)var13);
                  }

                  AppCompatImageView var14 = var7.ivAccount;
                  Intrinsics.checkNotNullExpressionValue(var14, "ivAccount");
                  ImageView var17 = (ImageView)var14;
                  var11 = (ProductAccountModel)var8.getData();
                  String var15;
                  if (var11 != null) {
                     var15 = var11.getPicture();
                  } else {
                     var15 = null;
                  }

                  ImageViewKt.showCircleImage(var17, var15);
                  ProductAccountModel var16 = (ProductAccountModel)var8.getData();
                  var15 = (String)var5;
                  if (var16 != null) {
                     var15 = var16.getRuleExplainUrl();
                  }

                  ViewKt.clickDelay$default((View)var7.tvRuleDesc, (Function1)(new Function1<TextView, Unit>(var15, var6) {
                     final String $ruleExplainUrl;
                     final AccountInfoActivity this$0;

                     {
                        this.$ruleExplainUrl = var1;
                        this.this$0 = var2;
                     }

                     public final void invoke(TextView var1) {
                        Intrinsics.checkNotNullParameter(var1, "it");
                        CharSequence var5 = (CharSequence)this.$ruleExplainUrl;
                        boolean var2;
                        if (var5 != null && !StringsKt.isBlank(var5)) {
                           var2 = false;
                        } else {
                           var2 = true;
                        }

                        if (var2) {
                           UIExtsKt.toast$default((Activity)this.this$0, "", 0, 2, (Object)null);
                        } else {
                           Postcard var3 = ARouter.getInstance().build("/web/portrait");
                           WebBuilder var6 = new WebBuilder(this.$ruleExplainUrl);
                           AccountInfoActivity var4 = this.this$0;
                           var6.hideSystemUI = false;
                           var6.title = var4.getString(2131820590);
                           var6.titleBar = false;
                           var6.webType = WebType.WEB;
                           var6.screenOrientation = 0;
                           var6.windowFocusChanged = true;
                           Unit var8 = Unit.INSTANCE;
                           Postcard var7 = var3.withSerializable("webSettingKey", (Serializable)var6.build());
                           if (var7 != null) {
                              var7.navigation();
                           }
                        }

                     }
                  }), 0, 0, false, 14, (Object)null);
               }
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)this.this$0, ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
   }

   public final boolean isValidDate(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "dateStr");
      Intrinsics.checkNotNullParameter(var2, "format");
      int var3 = VERSION.SDK_INT;
      boolean var4 = true;
      boolean var10001;
      if (var3 >= 26) {
         try {
            DateTimeFormatter var7 = DateTimeFormatter.ofPattern(var2);
            LocalDate.parse((CharSequence)var1, var7);
            return var4;
         } catch (DateTimeParseException var5) {
            var10001 = false;
         }
      } else {
         SimpleDateFormat var8 = new SimpleDateFormat(var2);
         var8.setLenient(false);

         try {
            var8.parse(var1);
            return var4;
         } catch (ParseException var6) {
            var10001 = false;
         }
      }

      var4 = false;
      return var4;
   }
}
