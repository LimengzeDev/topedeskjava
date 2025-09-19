package com.tpln.desktop_login.infoset;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.bigkoo.pickerview.adapter.ArrayWheelAdapter;
import com.contrarywind.adapter.WheelAdapter;
import com.contrarywind.view.WheelView;
import com.contrarywind.view.WheelView.DividerType;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.multilanguage.LanguageUtilKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.desktop_login.bean.RegionalVersionBean;
import com.tpln.desktop_login.databinding.ActivityVersionSetBinding;
import com.tpln.desktop_login.view.DeskTopCommonDialog;
import com.tpln.desktop_login.viewmodel.InfoSetViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"},
   d2 = {"Lcom/tpln/desktop_login/infoset/VersionSetActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/desktop_login/databinding/ActivityVersionSetBinding;", "()V", "dialog", "Lcom/tpln/desktop_login/view/DeskTopCommonDialog;", "selectRegionalVersion", "", "viewModel", "Lcom/tpln/desktop_login/viewmodel/InfoSetViewModel;", "getViewModel", "()Lcom/tpln/desktop_login/viewmodel/InfoSetViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initData", "", "initObserve", "initView", "showConfirmDialog", "Companion", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class VersionSetActivity extends DeskTopUiStateActivity<ActivityVersionSetBinding> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String INTENT_REGIONAL_VERSION_LIST = "intent_regional_version_list";
   private DeskTopCommonDialog dialog;
   private String selectRegionalVersion;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$MTVOHQDzl2lkJexC7dx6dVy0xas(VersionSetActivity var0, ArrayList var1, int var2) {
      initData$lambda$3$lambda$2$lambda$1(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$tQMACv0BuhWqTHYINqlwKyjKyK8(VersionSetActivity var0, Object var1) {
      initObserve$lambda$4(var0, var1);
   }

   public VersionSetActivity() {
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
      this.viewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(InfoSetViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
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

   private final InfoSetViewModel getViewModel() {
      return (InfoSetViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initData$lambda$3$lambda$2$lambda$1(VersionSetActivity var0, ArrayList var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$addressList");
      var0.selectRegionalVersion = ((RegionalVersionBean)var1.get(var2)).getRegionalVersion();
   }

   private static final void initObserve$lambda$4(VersionSetActivity var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      if (var1 instanceof Result.Success) {
         BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)var0), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, (Continuation)null) {
            int label;
            final VersionSetActivity this$0;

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
               Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  String var8 = this.this$0.selectRegionalVersion;
                  List var9;
                  if (var8 != null) {
                     var9 = StringsKt.split$default((CharSequence)var8, new String[]{"_"}, false, 0, 6, (Object)null);
                  } else {
                     var9 = null;
                  }

                  String var3;
                  String var4;
                  String var5;
                  TPSKV var7;
                  label38: {
                     var7 = TPSKV.INSTANCE;
                     var5 = "US";
                     if (var9 != null) {
                        var4 = (String)CollectionsKt.getOrNull(var9, 0);
                        var3 = var4;
                        if (var4 != null) {
                           break label38;
                        }
                     }

                     var3 = "US";
                  }

                  MdmUtils var12;
                  label33: {
                     var7.setCountryCode(var3);
                     var12 = MdmUtils.Companion.getINSTANCE();
                     if (var9 != null) {
                        var4 = (String)CollectionsKt.getOrNull(var9, 1);
                        var3 = var4;
                        if (var4 != null) {
                           break label33;
                        }
                     }

                     var3 = "en";
                  }

                  var4 = var5;
                  if (var9 != null) {
                     var4 = (String)CollectionsKt.getOrNull(var9, 2);
                     if (var4 == null) {
                        var4 = var5;
                     }
                  }

                  Locale var11 = new Locale(var3, var4);
                  Continuation var10 = (Continuation)this;
                  this.label = 1;
                  if (var12.updateSystemLocale(var11, var10) == var6) {
                     return var6;
                  }
               }

               LanguageUtilKt.updateApplication();
               this.this$0.finish();
               return Unit.INSTANCE;
            }
         }), 2, (Object)null);
      } else if (var1 instanceof Result.Error) {
         UIExtsKt.toast$default((Activity)((Activity)var0), ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
      }

   }

   private final void showConfirmDialog() {
      DeskTopCommonDialog var3 = this.dialog;
      if (var3 != null) {
         var3.dismiss();
      }

      String var5 = this.getResources().getString(R.string.login_select_address_alert_dialog);
      String var4 = this.getResources().getString(R.string.cancel);
      String var6 = this.getResources().getString(R.string.ok);
      int var1 = R.string.warn_prompt_important;
      int var2 = R.dimen.dp_129;
      var3 = new DeskTopCommonDialog((Context)this, var5, var1, (SpannableStringBuilder)null, 0, false, true, false, var4, var6, (String)null, false, false, var2, 0, (String)null, (String)null, 122040, (DefaultConstructorMarker)null);
      this.dialog = var3;
      var3.setClickTwoEvent((Function1)(new Function1<Integer, Unit>(this) {
         final VersionSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final Unit invoke(int var1) {
            int var2 = DeskTopCommonDialog.Companion.getOPTION_FIRST();
            Unit var3 = null;
            DeskTopCommonDialog var4;
            if (var1 == var2) {
               var4 = this.this$0.dialog;
               if (var4 != null) {
                  var4.dismiss();
                  var3 = Unit.INSTANCE;
               }
            } else {
               var4 = this.this$0.dialog;
               if (var4 != null) {
                  var4.dismiss();
               }

               String var5 = this.this$0.selectRegionalVersion;
               if (var5 != null) {
                  this.this$0.getViewModel().saveOrUpdateUserProduct(var5);
                  var3 = Unit.INSTANCE;
               }
            }

            return var3;
         }
      }));
      var3 = this.dialog;
      if (var3 != null) {
         var3.show();
      }

   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return R.layout.activity_version_set;
   }

   public void initData() {
      ArrayList var3 = this.getIntent().getParcelableArrayListExtra("intent_regional_version_list");
      if (var3 != null) {
         WheelView var2 = ((ActivityVersionSetBinding)this.getBinding()).wvAddress;
         var2.setItemsVisibleCount(5);
         var2.setDividerColor(0);
         var2.setDividerType(DividerType.FILL);
         var2.setCyclic(false);
         Iterable var4 = (Iterable)var3;
         Collection var1 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
         Iterator var7 = var4.iterator();

         while(var7.hasNext()) {
            var1.add(((RegionalVersionBean)var7.next()).getRegionalName());
         }

         var2.setAdapter((WheelAdapter)(new ArrayWheelAdapter((List)var1)));
         RegionalVersionBean var5 = (RegionalVersionBean)CollectionsKt.firstOrNull((List)var3);
         String var6;
         if (var5 != null) {
            var6 = var5.getRegionalVersion();
         } else {
            var6 = null;
         }

         this.selectRegionalVersion = var6;
         var2.setOnItemSelectedListener(new VersionSetActivity$$ExternalSyntheticLambda1(this, var3));
      }

   }

   public void initObserve() {
      this.getViewModel().saveOrUpdateUserProductData().observe((LifecycleOwner)this, new VersionSetActivity$$ExternalSyntheticLambda0(this));
   }

   public void initView() {
      ViewKt.clickDelay$default((View)((ActivityVersionSetBinding)this.getBinding()).ivBack, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final VersionSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((ActivityVersionSetBinding)this.getBinding()).tvNextstep, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final VersionSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.showConfirmDialog();
         }
      })), 0, 0, false, 14, (Object)null);
   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"},
      d2 = {"Lcom/tpln/desktop_login/infoset/VersionSetActivity$Companion;", "", "()V", "INTENT_REGIONAL_VERSION_LIST", "", "start", "", "activity", "Landroid/app/Activity;", "list", "Ljava/util/ArrayList;", "Lcom/tpln/desktop_login/bean/RegionalVersionBean;", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final void start(Activity var1, ArrayList<RegionalVersionBean> var2) {
         Intrinsics.checkNotNullParameter(var1, "activity");
         Intent var3 = new Intent((Context)var1, VersionSetActivity.class);
         var3.putParcelableArrayListExtra("intent_regional_version_list", var2);
         var1.startActivity(var3);
      }
   }
}
