package com.tpln.clauncher.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tpln.clauncher.bean.EnglishWeeklyReadPlanParam;
import com.tpln.clauncher.databinding.ActivityAddEnReadWeekPlanBinding;
import com.tpln.clauncher.viewmodel.AddReadingWeekPlanViewModel;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\bH\u0016J\b\u0010 \u001a\u00020\u001dH\u0016J\b\u0010!\u001a\u00020\u001dH\u0016J\b\u0010\"\u001a\u00020\u001dH\u0016J\b\u0010#\u001a\u00020\u001dH\u0002J\b\u0010$\u001a\u00020\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0012\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"},
   d2 = {"Lcom/tpln/clauncher/activity/AddEnReadWeekPlanActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/clauncher/databinding/ActivityAddEnReadWeekPlanBinding;", "()V", "articleReadNumIsSelect", "", "articleReadTimeIsSelect", "businessType", "", "editBackgroundSelected", "editBackgroundUnSelected", "ivSelectedMipmapId", "ivUnSelectedMipmapId", "titleSelectedColor", "Ljava/lang/Integer;", "titleUnSelectedColor", "unitSelectedColor", "unitUnSelectedColor", "viewModel", "Lcom/tpln/clauncher/viewmodel/AddReadingWeekPlanViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/AddReadingWeekPlanViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "weekPlan", "Lcom/tpln/clauncher/bean/EnglishWeeklyReadPlanParam;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "changeReadNumSelect", "", "changeReadTimeSelect", "getLayoutId", "initData", "initObserve", "initView", "refreshReadingNumUiBySelect", "refreshReadingTimeUiBySelect", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AddEnReadWeekPlanActivity extends DeskTopUiStateActivity<ActivityAddEnReadWeekPlanBinding> {
   public static final int BUSINESS_AUDIO_VISUAL = 4;
   public static final int BUSINESS_BOOK = 5;
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String PARAMS_KEY_BUSINESS_TYPE = "business_type";
   public static final String PARAMS_KEY_READING_PLAN = "reading_plan_key";
   public static final String RESULT_EN_WEEK_READ_PLAN_KEY = "en_week_plan_read_key";
   public static final String RESULT_EN_WEEK_TYPE = "en_week_type";
   private boolean articleReadNumIsSelect;
   private boolean articleReadTimeIsSelect;
   private int businessType;
   private final int editBackgroundSelected;
   private final int editBackgroundUnSelected;
   private final int ivSelectedMipmapId;
   private final int ivUnSelectedMipmapId;
   private final Integer titleSelectedColor;
   private final Integer titleUnSelectedColor;
   private final Integer unitSelectedColor;
   private final Integer unitUnSelectedColor;
   private final Lazy viewModel$delegate;
   private EnglishWeeklyReadPlanParam weekPlan;

   // $FF: synthetic method
   public static void $r8$lambda$Gc_xKiaqR0HnFnOnwe74F4Stzs8/* $FF was: $r8$lambda$Gc-xKiaqR0HnFnOnwe74F4Stzs8*/(Function1 var0, Object var1) {
      initObserve$lambda$2(var0, var1);
   }

   public AddEnReadWeekPlanActivity() {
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
      this.viewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(AddReadingWeekPlanViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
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
      this.businessType = 5;
      this.ivSelectedMipmapId = 2131624064;
      this.ivUnSelectedMipmapId = 2131624065;
      this.titleSelectedColor = ResourceUtils.getColor(2131099748);
      this.titleUnSelectedColor = ResourceUtils.getColor(2131099767);
      this.unitSelectedColor = ResourceUtils.getColor(2131099767);
      this.unitUnSelectedColor = ResourceUtils.getColor(2131099800);
      this.editBackgroundSelected = 2131231187;
      this.editBackgroundUnSelected = 2131231188;
   }

   private final void changeReadNumSelect() {
      this.articleReadNumIsSelect ^= true;
      this.refreshReadingNumUiBySelect();
   }

   private final void changeReadTimeSelect() {
      this.articleReadTimeIsSelect ^= true;
      this.refreshReadingTimeUiBySelect();
   }

   private final AddReadingWeekPlanViewModel getViewModel() {
      return (AddReadingWeekPlanViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$2(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private final void refreshReadingNumUiBySelect() {
      ActivityAddEnReadWeekPlanBinding var2 = (ActivityAddEnReadWeekPlanBinding)this.getBinding();
      int var1;
      Integer var3;
      if (this.articleReadNumIsSelect) {
         var2.ivReadNumSelect.setImageResource(this.ivSelectedMipmapId);
         var3 = this.titleSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvReadNumTitle.setTextColor(var1);
         }

         var3 = this.unitSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvReadNumUnit.setTextColor(var1);
         }

         var2.etReadNum.setBackgroundResource(this.editBackgroundSelected);
         var2.etReadNum.setFocusable(true);
         var2.etReadNum.setFocusableInTouchMode(true);
      } else {
         var2.ivReadNumSelect.setImageResource(this.ivUnSelectedMipmapId);
         var3 = this.titleUnSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvReadNumTitle.setTextColor(var1);
         }

         var3 = this.unitUnSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvReadNumUnit.setTextColor(var1);
         }

         var2.etReadNum.setBackgroundResource(this.editBackgroundUnSelected);
         var2.etReadNum.setFocusable(false);
         var2.etReadNum.setFocusableInTouchMode(false);
         var2.etReadNum.setText((CharSequence)"");
      }

   }

   private final void refreshReadingTimeUiBySelect() {
      ActivityAddEnReadWeekPlanBinding var2 = (ActivityAddEnReadWeekPlanBinding)this.getBinding();
      int var1;
      Integer var3;
      if (this.articleReadTimeIsSelect) {
         var2.ivReadTimeSelect.setImageResource(this.ivSelectedMipmapId);
         var3 = this.titleSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvReadTimeTitle.setTextColor(var1);
            var2.tvTime2hour.setTextColor(var1);
            var2.tvTime4hour.setTextColor(var1);
            var2.tvTime8hour.setTextColor(var1);
         }

         var3 = this.unitSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvReadTimeUnit.setTextColor(var1);
            var2.tvReadTimeUnitH.setTextColor(var1);
         }

         var2.etReadTimeHour.setBackgroundResource(this.editBackgroundSelected);
         var2.etReadTimeMin.setBackgroundResource(this.editBackgroundSelected);
         var2.etReadTimeHour.setFocusable(true);
         var2.etReadTimeHour.setFocusableInTouchMode(true);
         var2.etReadTimeMin.setFocusable(true);
         var2.etReadTimeMin.setFocusableInTouchMode(true);
         var2.tvTime2hour.setBackgroundResource(2131231090);
         var2.tvTime4hour.setBackgroundResource(2131231090);
         var2.tvTime8hour.setBackgroundResource(2131231090);
      } else {
         var2.ivReadTimeSelect.setImageResource(this.ivUnSelectedMipmapId);
         var3 = this.titleUnSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvReadTimeTitle.setTextColor(var1);
         }

         var3 = this.unitUnSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvReadTimeUnit.setTextColor(var1);
            var2.tvReadTimeUnitH.setTextColor(var1);
         }

         var2.etReadTimeHour.setBackgroundResource(this.editBackgroundUnSelected);
         var2.etReadTimeMin.setBackgroundResource(this.editBackgroundUnSelected);
         var2.etReadTimeHour.setFocusable(false);
         var2.etReadTimeHour.setFocusableInTouchMode(false);
         var2.etReadTimeMin.setFocusable(false);
         var2.etReadTimeMin.setFocusableInTouchMode(false);
         var2.tvTime2hour.setBackgroundResource(2131231184);
         var2.tvTime4hour.setBackgroundResource(2131231184);
         var2.tvTime8hour.setBackgroundResource(2131231184);
         var3 = ResourceUtils.getColor(2131100118);
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvTime2hour.setTextColor(var1);
            var2.tvTime4hour.setTextColor(var1);
            var2.tvTime8hour.setTextColor(var1);
         }

         var2.etReadTimeMin.setText((CharSequence)"");
         var2.etReadTimeHour.setText((CharSequence)"");
      }

   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return 2131492896;
   }

   public void initData() {
      this.weekPlan = (EnglishWeeklyReadPlanParam)this.getIntent().getParcelableExtra("reading_plan_key");
      int var1 = this.getIntent().getIntExtra("business_type", 5);
      this.businessType = var1;
      if (this.weekPlan != null) {
         if (var1 != 4) {
            if (var1 == 5) {
               ((ActivityAddEnReadWeekPlanBinding)this.getBinding()).tvTitle.setText(2131821456);
               ((ActivityAddEnReadWeekPlanBinding)this.getBinding()).tvArticleName.setText(2131820938);
            }
         } else {
            ((ActivityAddEnReadWeekPlanBinding)this.getBinding()).tvTitle.setText(2131821454);
            ((ActivityAddEnReadWeekPlanBinding)this.getBinding()).tvArticleName.setText(2131820939);
         }

         EnglishWeeklyReadPlanParam var3 = this.weekPlan;
         Object var4 = null;
         Long var7;
         if (var3 != null) {
            var7 = var3.getPlanStudyTime();
         } else {
            var7 = null;
         }

         if (var7 != null) {
            var3 = this.weekPlan;
            if (var3 != null) {
               var7 = var3.getPlanStudyTime();
            } else {
               var7 = null;
            }

            Intrinsics.checkNotNull(var7);
            if (var7 > 0L) {
               label71: {
                  this.articleReadTimeIsSelect = true;
                  this.refreshReadingTimeUiBySelect();
                  var3 = this.weekPlan;
                  if (var3 != null) {
                     var7 = var3.getPlanStudyTime();
                     if (var7 != null) {
                        var1 = (int)var7;
                        break label71;
                     }
                  }

                  var1 = 0;
               }

               int var2 = var1 / 3600;
               var1 = var1 % 3600 / 60;
               ((ActivityAddEnReadWeekPlanBinding)this.getBinding()).etReadTimeHour.setText((CharSequence)String.valueOf(var2));
               ((ActivityAddEnReadWeekPlanBinding)this.getBinding()).etReadTimeMin.setText((CharSequence)String.valueOf(var1));
            }
         }

         var3 = this.weekPlan;
         Integer var8;
         if (var3 != null) {
            var8 = var3.getPlanNum();
         } else {
            var8 = null;
         }

         if (var8 != null) {
            var3 = this.weekPlan;
            if (var3 != null) {
               var8 = var3.getPlanNum();
            } else {
               var8 = null;
            }

            Intrinsics.checkNotNull(var8);
            if (var8 > 0) {
               this.articleReadNumIsSelect = true;
               this.refreshReadingNumUiBySelect();
               EditText var5 = ((ActivityAddEnReadWeekPlanBinding)this.getBinding()).etReadNum;
               EnglishWeeklyReadPlanParam var6 = this.weekPlan;
               var8 = (Integer)var4;
               if (var6 != null) {
                  var8 = var6.getPlanNum();
               }

               var5.setText((CharSequence)String.valueOf(var8));
            }
         }
      } else if (var1 != 4) {
         if (var1 == 5) {
            ((ActivityAddEnReadWeekPlanBinding)this.getBinding()).tvTitle.setText(2131821455);
            ((ActivityAddEnReadWeekPlanBinding)this.getBinding()).tvArticleName.setText(2131820938);
         }
      } else {
         ((ActivityAddEnReadWeekPlanBinding)this.getBinding()).tvTitle.setText(2131821453);
         ((ActivityAddEnReadWeekPlanBinding)this.getBinding()).tvArticleName.setText(2131820939);
      }

      var1 = this.businessType;
      if (var1 != 4) {
         if (var1 == 5) {
            ((ActivityAddEnReadWeekPlanBinding)this.getBinding()).tvReadNumTitle.setText(2131820932);
            ((ActivityAddEnReadWeekPlanBinding)this.getBinding()).tvReadNumUnit.setText(2131820806);
         }
      } else {
         ((ActivityAddEnReadWeekPlanBinding)this.getBinding()).tvReadNumTitle.setText(2131820931);
         ((ActivityAddEnReadWeekPlanBinding)this.getBinding()).tvReadNumUnit.setText(2131820930);
      }

      this.getViewModel().getPopWindow(9);
   }

   public void initObserve() {
      this.getViewModel().getPopWindowResult().observe((LifecycleOwner)this, new AddEnReadWeekPlanActivity$$ExternalSyntheticLambda0((Function1)(new Function1<Pair<? extends Integer, ? extends Boolean>, Unit>(this) {
         final AddEnReadWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Pair<Integer, Boolean> var1) {
            if (((Number)var1.getFirst()).intValue() == 9) {
               LinearLayout var2;
               if ((Boolean)var1.getSecond()) {
                  var2 = ((ActivityAddEnReadWeekPlanBinding)this.this$0.getBinding()).llRemindTips;
                  Intrinsics.checkNotNullExpressionValue(var2, "binding.llRemindTips");
                  ViewKt.visible((View)var2);
               } else {
                  var2 = ((ActivityAddEnReadWeekPlanBinding)this.this$0.getBinding()).llRemindTips;
                  Intrinsics.checkNotNullExpressionValue(var2, "binding.llRemindTips");
                  ViewKt.gone((View)var2);
               }
            }

         }
      })));
   }

   public void initView() {
      super.initView();
      ActivityAddEnReadWeekPlanBinding var1 = (ActivityAddEnReadWeekPlanBinding)this.getBinding();
      ViewKt.clickDelay$default((View)var1.tvNoRemindTip, (Function1)(new Function1<TextView, Unit>(this, var1) {
         final ActivityAddEnReadWeekPlanBinding $this_apply;
         final AddEnReadWeekPlanActivity this$0;

         {
            this.this$0 = var1;
            this.$this_apply = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getViewModel().updatePopWindow(9);
            LinearLayout var2 = this.$this_apply.llRemindTips;
            Intrinsics.checkNotNullExpressionValue(var2, "llRemindTips");
            ViewKt.gone((View)var2);
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivReadTimeSelect, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddEnReadWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.changeReadTimeSelect();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvReadTimeTitle, (Function1)(new Function1<TextView, Unit>(this) {
         final AddEnReadWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.changeReadTimeSelect();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivReadNumSelect, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddEnReadWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.changeReadNumSelect();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvReadNumTitle, (Function1)(new Function1<TextView, Unit>(this) {
         final AddEnReadWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.changeReadNumSelect();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivBack, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddEnReadWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.setResult(0);
            this.this$0.finish();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvTime2hour, (Function1)(new Function1<TextView, Unit>(this, var1) {
         final ActivityAddEnReadWeekPlanBinding $this_apply;
         final AddEnReadWeekPlanActivity this$0;

         {
            this.this$0 = var1;
            this.$this_apply = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (this.this$0.articleReadTimeIsSelect) {
               this.$this_apply.etReadTimeHour.setText((CharSequence)"2");
               this.$this_apply.etReadTimeMin.setText((CharSequence)"0");
            }
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvTime4hour, (Function1)(new Function1<TextView, Unit>(this, var1) {
         final ActivityAddEnReadWeekPlanBinding $this_apply;
         final AddEnReadWeekPlanActivity this$0;

         {
            this.this$0 = var1;
            this.$this_apply = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (this.this$0.articleReadTimeIsSelect) {
               this.$this_apply.etReadTimeHour.setText((CharSequence)"4");
               this.$this_apply.etReadTimeMin.setText((CharSequence)"0");
            }
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvTime8hour, (Function1)(new Function1<TextView, Unit>(this, var1) {
         final ActivityAddEnReadWeekPlanBinding $this_apply;
         final AddEnReadWeekPlanActivity this$0;

         {
            this.this$0 = var1;
            this.$this_apply = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (this.this$0.articleReadTimeIsSelect) {
               this.$this_apply.etReadTimeHour.setText((CharSequence)"8");
               this.$this_apply.etReadTimeMin.setText((CharSequence)"0");
            }
         }
      }), 0, 0, false, 14, (Object)null);
      EditText var2 = var1.etReadTimeMin;
      Intrinsics.checkNotNullExpressionValue(var2, "etReadTimeMin");
      ((TextView)var2).addTextChangedListener((TextWatcher)(new TextWatcher(var1) {
         final ActivityAddEnReadWeekPlanBinding $this_apply$inlined;

         public {
            this.$this_apply$inlined = var1;
         }

         public void afterTextChanged(Editable var1) {
            Exception var10000;
            label30: {
               boolean var10001;
               int var2;
               try {
                  var2 = Integer.parseInt(String.valueOf(var1));
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label30;
               }

               if (var2 > 59) {
                  try {
                     this.$this_apply$inlined.etReadTimeMin.setText((CharSequence)"59");
                     return;
                  } catch (Exception var3) {
                     var10000 = var3;
                     var10001 = false;
                  }
               } else {
                  if (var2 >= 0) {
                     return;
                  }

                  try {
                     this.$this_apply$inlined.etReadTimeMin.setText((CharSequence)"0");
                     return;
                  } catch (Exception var4) {
                     var10000 = var4;
                     var10001 = false;
                  }
               }
            }

            Exception var6 = var10000;
            var6.printStackTrace();
         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
         }
      }));
      ViewKt.clickDelay$default((View)var1.ivSure, (Function1)(new Function1<ImageView, Unit>(this, var1) {
         final ActivityAddEnReadWeekPlanBinding $this_apply;
         final AddEnReadWeekPlanActivity this$0;

         {
            this.this$0 = var1;
            this.$this_apply = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            AddEnReadWeekPlanActivity var10;
            Intent var14;
            if (!this.this$0.articleReadTimeIsSelect && !this.this$0.articleReadNumIsSelect) {
               var10 = this.this$0;
               var14 = new Intent();
               var14.putExtra("en_week_type", this.this$0.businessType);
               Unit var18 = Unit.INSTANCE;
               var10.setResult(-1, var14);
            } else {
               EnglishWeeklyReadPlanParam var11;
               if (this.this$0.weekPlan == null) {
                  this.this$0.weekPlan = new EnglishWeeklyReadPlanParam((Integer)null, (Long)null, (Integer)null, (String)null, 15, (DefaultConstructorMarker)null);
                  var11 = this.this$0.weekPlan;
                  if (var11 != null) {
                     var11.setType(this.this$0.businessType);
                  }

                  var11 = this.this$0.weekPlan;
                  if (var11 != null) {
                     var11.setSubjectType("105");
                  }
               }

               if (this.this$0.articleReadTimeIsSelect) {
                  String var9 = ((ActivityAddEnReadWeekPlanBinding)this.this$0.getBinding()).etReadTimeHour.getText().toString();
                  String var12 = ((ActivityAddEnReadWeekPlanBinding)this.this$0.getBinding()).etReadTimeMin.getText().toString();
                  int var2 = ((CharSequence)var9).length();
                  boolean var3 = true;
                  byte var4 = 0;
                  boolean var13;
                  if (var2 == 0) {
                     var13 = true;
                  } else {
                     var13 = false;
                  }

                  if (var13) {
                     var2 = 0;
                  } else {
                     var2 = Integer.parseInt(var9);
                  }

                  if (((CharSequence)var12).length() != 0) {
                     var3 = false;
                  }

                  int var15;
                  if (var3) {
                     var15 = var4;
                  } else {
                     var15 = Integer.parseInt(var12);
                  }

                  if (var2 == 0 && var15 == 0) {
                     UIExtsKt.toast((Activity)this.this$0, 2131820940);
                     ((ActivityAddEnReadWeekPlanBinding)this.this$0.getBinding()).etReadTimeHour.setBackgroundResource(2131231189);
                     ((ActivityAddEnReadWeekPlanBinding)this.this$0.getBinding()).etReadTimeMin.setBackgroundResource(2131231189);
                     return;
                  }

                  this.$this_apply.etReadTimeHour.setBackgroundResource(this.this$0.editBackgroundSelected);
                  this.$this_apply.etReadTimeMin.setBackgroundResource(this.this$0.editBackgroundSelected);
                  long var7 = (long)var2;
                  long var5 = (long)(var15 * 60);
                  var11 = this.this$0.weekPlan;
                  if (var11 != null) {
                     var11.setPlanStudyTime(var7 * 3600L + var5);
                  }
               } else {
                  var11 = this.this$0.weekPlan;
                  if (var11 != null) {
                     var11.setPlanStudyTime((Long)null);
                  }
               }

               if (this.this$0.articleReadNumIsSelect) {
                  Integer var16 = StringsKt.toIntOrNull(((ActivityAddEnReadWeekPlanBinding)this.this$0.getBinding()).etReadNum.getText().toString());
                  if (var16 == null || var16 <= 0) {
                     UIExtsKt.toast((Activity)this.this$0, 2131820940);
                     ((ActivityAddEnReadWeekPlanBinding)this.this$0.getBinding()).etReadNum.setBackgroundResource(2131231189);
                     return;
                  }

                  ((ActivityAddEnReadWeekPlanBinding)this.this$0.getBinding()).etReadNum.setBackgroundResource(this.this$0.editBackgroundSelected);
                  var11 = this.this$0.weekPlan;
                  if (var11 != null) {
                     var11.setPlanNum(var16);
                  }
               } else {
                  var11 = this.this$0.weekPlan;
                  if (var11 != null) {
                     var11.setPlanNum((Integer)null);
                  }
               }

               AddEnReadWeekPlanActivity var17 = this.this$0;
               var14 = new Intent();
               var10 = this.this$0;
               var14.putExtra("en_week_plan_read_key", (Parcelable)var10.weekPlan);
               var14.putExtra("en_week_type", var10.businessType);
               Unit var19 = Unit.INSTANCE;
               var17.setResult(-1, var14);
            }

            this.this$0.finish();
         }
      }), 0, 0, false, 14, (Object)null);
   }

   @Metadata(
      d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"},
      d2 = {"Lcom/tpln/clauncher/activity/AddEnReadWeekPlanActivity$Companion;", "", "()V", "BUSINESS_AUDIO_VISUAL", "", "BUSINESS_BOOK", "PARAMS_KEY_BUSINESS_TYPE", "", "PARAMS_KEY_READING_PLAN", "RESULT_EN_WEEK_READ_PLAN_KEY", "RESULT_EN_WEEK_TYPE", "getEditJumpIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "weekPlan", "Lcom/tpln/clauncher/bean/EnglishWeeklyReadPlanParam;", "businessType", "app_tclRelease"},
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

      // $FF: synthetic method
      public static Intent getEditJumpIntent$default(Companion var0, Context var1, EnglishWeeklyReadPlanParam var2, int var3, int var4, Object var5) {
         if ((var4 & 2) != 0) {
            var2 = null;
         }

         if ((var4 & 4) != 0) {
            var3 = 5;
         }

         return var0.getEditJumpIntent(var1, var2, var3);
      }

      public final Intent getEditJumpIntent(Context var1, EnglishWeeklyReadPlanParam var2, int var3) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Intent var4 = new Intent(var1, AddEnReadWeekPlanActivity.class);
         var4.putExtra("reading_plan_key", (Parcelable)var2);
         var4.putExtra("business_type", var3);
         return var4;
      }
   }
}
