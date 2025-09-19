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
import com.tpln.clauncher.bean.WeeklyReadPlanParam;
import com.tpln.clauncher.databinding.ActivityAddReadingWeekPlanBinding;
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
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u001eH\u0002J\b\u0010!\u001a\u00020\u001eH\u0002J\b\u0010\"\u001a\u00020\tH\u0016J\b\u0010#\u001a\u00020\u001eH\u0016J\b\u0010$\u001a\u00020\u001eH\u0016J\b\u0010%\u001a\u00020\u001eH\u0016J\b\u0010&\u001a\u00020\u001eH\u0002J\b\u0010'\u001a\u00020\u001eH\u0002J\b\u0010(\u001a\u00020\u001eH\u0002J\b\u0010)\u001a\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0012\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0012\u0010\u0011\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0012\u0010\u0012\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"},
   d2 = {"Lcom/tpln/clauncher/activity/AddReadingWeekPlanActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/clauncher/databinding/ActivityAddReadingWeekPlanBinding;", "()V", "articleNoteIsSelect", "", "articleReadNumIsSelect", "articleReadTimeIsSelect", "editBackgroundSelected", "", "editBackgroundUnSelected", "exercisesIsSelect", "ivSelectedMipmapId", "ivUnSelectedMipmapId", "titleSelectedColor", "Ljava/lang/Integer;", "titleUnSelectedColor", "unitSelectedColor", "unitUnSelectedColor", "viewModel", "Lcom/tpln/clauncher/viewmodel/AddReadingWeekPlanViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/AddReadingWeekPlanViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "weekPlan", "Lcom/tpln/clauncher/bean/WeeklyReadPlanParam;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "changeExercisesSelect", "", "changeNoteSelect", "changeReadNumSelect", "changeReadTimeSelect", "getLayoutId", "initData", "initObserve", "initView", "refreshExerciseUiBySelect", "refreshNoteUiBySelect", "refreshReadingNumUiBySelect", "refreshReadingTimeUiBySelect", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AddReadingWeekPlanActivity extends DeskTopUiStateActivity<ActivityAddReadingWeekPlanBinding> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String PARAMS_KEY_READING_PLAN = "reading_plan_key";
   public static final String RESULT_WEEK_READING_PLAN_KEY = "week_plan_reading_key";
   private boolean articleNoteIsSelect;
   private boolean articleReadNumIsSelect;
   private boolean articleReadTimeIsSelect;
   private final int editBackgroundSelected;
   private final int editBackgroundUnSelected;
   private boolean exercisesIsSelect;
   private final int ivSelectedMipmapId;
   private final int ivUnSelectedMipmapId;
   private final Integer titleSelectedColor;
   private final Integer titleUnSelectedColor;
   private final Integer unitSelectedColor;
   private final Integer unitUnSelectedColor;
   private final Lazy viewModel$delegate;
   private WeeklyReadPlanParam weekPlan;

   // $FF: synthetic method
   public static void $r8$lambda$quf57IMuihbDatdXz_BCyjfBlBY(Function1 var0, Object var1) {
      initObserve$lambda$2(var0, var1);
   }

   public AddReadingWeekPlanActivity() {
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
      this.ivSelectedMipmapId = 2131624064;
      this.ivUnSelectedMipmapId = 2131624065;
      this.titleSelectedColor = ResourceUtils.getColor(2131099748);
      this.titleUnSelectedColor = ResourceUtils.getColor(2131099767);
      this.unitSelectedColor = ResourceUtils.getColor(2131099767);
      this.unitUnSelectedColor = ResourceUtils.getColor(2131099800);
      this.editBackgroundSelected = 2131231187;
      this.editBackgroundUnSelected = 2131231188;
   }

   private final void changeExercisesSelect() {
      this.exercisesIsSelect ^= true;
      this.refreshExerciseUiBySelect();
   }

   private final void changeNoteSelect() {
      this.articleNoteIsSelect ^= true;
      this.refreshNoteUiBySelect();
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

   private final void refreshExerciseUiBySelect() {
      ActivityAddReadingWeekPlanBinding var2 = (ActivityAddReadingWeekPlanBinding)this.getBinding();
      int var1;
      Integer var3;
      if (this.exercisesIsSelect) {
         var2.ivExercisesSelect.setImageResource(this.ivSelectedMipmapId);
         var3 = this.titleSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvExercisesTitle.setTextColor(var1);
         }

         var3 = this.unitSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvExercisesUnit.setTextColor(var1);
         }

         var2.etExercisesNum.setBackgroundResource(this.editBackgroundSelected);
         var2.etExercisesNum.setFocusable(true);
         var2.etExercisesNum.setFocusableInTouchMode(true);
      } else {
         var2.ivExercisesSelect.setImageResource(this.ivUnSelectedMipmapId);
         var3 = this.titleUnSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvExercisesTitle.setTextColor(var1);
         }

         var3 = this.unitUnSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvExercisesUnit.setTextColor(var1);
         }

         var2.etExercisesNum.setBackgroundResource(this.editBackgroundUnSelected);
         var2.etExercisesNum.setFocusable(false);
         var2.etExercisesNum.setFocusableInTouchMode(false);
         var2.etExercisesNum.setText((CharSequence)"");
      }

   }

   private final void refreshNoteUiBySelect() {
      ActivityAddReadingWeekPlanBinding var2 = (ActivityAddReadingWeekPlanBinding)this.getBinding();
      int var1;
      Integer var3;
      if (this.articleNoteIsSelect) {
         var2.ivNoteNumSelect.setImageResource(this.ivSelectedMipmapId);
         var3 = this.titleSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvNoteNumTitle.setTextColor(var1);
         }

         var3 = this.unitSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvNoteNumUnit.setTextColor(var1);
         }

         var2.etNoteNum.setBackgroundResource(this.editBackgroundSelected);
         var2.etNoteNum.setFocusable(true);
         var2.etNoteNum.setFocusableInTouchMode(true);
      } else {
         var2.ivNoteNumSelect.setImageResource(this.ivUnSelectedMipmapId);
         var3 = this.titleUnSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvNoteNumTitle.setTextColor(var1);
         }

         var3 = this.unitUnSelectedColor;
         if (var3 != null) {
            var1 = ((Number)var3).intValue();
            var2.tvNoteNumUnit.setTextColor(var1);
         }

         var2.etNoteNum.setBackgroundResource(this.editBackgroundUnSelected);
         var2.etNoteNum.setFocusable(false);
         var2.etNoteNum.setFocusableInTouchMode(false);
         var2.etNoteNum.setText((CharSequence)"");
      }

   }

   private final void refreshReadingNumUiBySelect() {
      ActivityAddReadingWeekPlanBinding var2 = (ActivityAddReadingWeekPlanBinding)this.getBinding();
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
      ActivityAddReadingWeekPlanBinding var2 = (ActivityAddReadingWeekPlanBinding)this.getBinding();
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
      return 2131492897;
   }

   public void initData() {
      WeeklyReadPlanParam var3 = (WeeklyReadPlanParam)this.getIntent().getParcelableExtra("reading_plan_key");
      this.weekPlan = var3;
      if (var3 != null) {
         ((ActivityAddReadingWeekPlanBinding)this.getBinding()).tvTitle.setText(2131821458);
         var3 = this.weekPlan;
         Object var4 = null;
         Integer var7;
         if (var3 != null) {
            var7 = var3.getPlanExamNum();
         } else {
            var7 = null;
         }

         EditText var5;
         if (var7 != null) {
            var3 = this.weekPlan;
            if (var3 != null) {
               var7 = var3.getPlanExamNum();
            } else {
               var7 = null;
            }

            Intrinsics.checkNotNull(var7);
            if (var7 > 0) {
               this.exercisesIsSelect = true;
               this.refreshExerciseUiBySelect();
               var5 = ((ActivityAddReadingWeekPlanBinding)this.getBinding()).etExercisesNum;
               var3 = this.weekPlan;
               if (var3 != null) {
                  var7 = var3.getPlanExamNum();
               } else {
                  var7 = null;
               }

               var5.setText((CharSequence)String.valueOf(var7));
            }
         }

         var3 = this.weekPlan;
         Long var8;
         if (var3 != null) {
            var8 = var3.getPlanReadTime();
         } else {
            var8 = null;
         }

         if (var8 != null) {
            var3 = this.weekPlan;
            if (var3 != null) {
               var8 = var3.getPlanReadTime();
            } else {
               var8 = null;
            }

            Intrinsics.checkNotNull(var8);
            if (var8 > 0L) {
               int var1;
               label87: {
                  this.articleReadTimeIsSelect = true;
                  this.refreshReadingTimeUiBySelect();
                  var3 = this.weekPlan;
                  if (var3 != null) {
                     var8 = var3.getPlanReadTime();
                     if (var8 != null) {
                        var1 = (int)var8;
                        break label87;
                     }
                  }

                  var1 = 0;
               }

               int var2 = var1 / 3600;
               var1 = var1 % 3600 / 60;
               ((ActivityAddReadingWeekPlanBinding)this.getBinding()).etReadTimeHour.setText((CharSequence)String.valueOf(var2));
               ((ActivityAddReadingWeekPlanBinding)this.getBinding()).etReadTimeMin.setText((CharSequence)String.valueOf(var1));
            }
         }

         var3 = this.weekPlan;
         if (var3 != null) {
            var7 = var3.getPlanReadNum();
         } else {
            var7 = null;
         }

         if (var7 != null) {
            var3 = this.weekPlan;
            if (var3 != null) {
               var7 = var3.getPlanReadNum();
            } else {
               var7 = null;
            }

            Intrinsics.checkNotNull(var7);
            if (var7 > 0) {
               this.articleReadNumIsSelect = true;
               this.refreshReadingNumUiBySelect();
               var5 = ((ActivityAddReadingWeekPlanBinding)this.getBinding()).etReadNum;
               var3 = this.weekPlan;
               if (var3 != null) {
                  var7 = var3.getPlanReadNum();
               } else {
                  var7 = null;
               }

               var5.setText((CharSequence)String.valueOf(var7));
            }
         }

         var3 = this.weekPlan;
         if (var3 != null) {
            var7 = var3.getPlanNoteNum();
         } else {
            var7 = null;
         }

         if (var7 != null) {
            var3 = this.weekPlan;
            if (var3 != null) {
               var7 = var3.getPlanNoteNum();
            } else {
               var7 = null;
            }

            Intrinsics.checkNotNull(var7);
            if (var7 > 0) {
               this.articleNoteIsSelect = true;
               this.refreshNoteUiBySelect();
               var5 = ((ActivityAddReadingWeekPlanBinding)this.getBinding()).etNoteNum;
               WeeklyReadPlanParam var6 = this.weekPlan;
               var7 = (Integer)var4;
               if (var6 != null) {
                  var7 = var6.getPlanNoteNum();
               }

               var5.setText((CharSequence)String.valueOf(var7));
            }
         }
      }

      this.getViewModel().getPopWindow(9);
   }

   public void initObserve() {
      this.getViewModel().getPopWindowResult().observe((LifecycleOwner)this, new AddReadingWeekPlanActivity$$ExternalSyntheticLambda0((Function1)(new Function1<Pair<? extends Integer, ? extends Boolean>, Unit>(this) {
         final AddReadingWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Pair<Integer, Boolean> var1) {
            if (((Number)var1.getFirst()).intValue() == 9) {
               LinearLayout var2;
               if ((Boolean)var1.getSecond()) {
                  var2 = ((ActivityAddReadingWeekPlanBinding)this.this$0.getBinding()).llRemindTips;
                  Intrinsics.checkNotNullExpressionValue(var2, "binding.llRemindTips");
                  ViewKt.visible((View)var2);
               } else {
                  var2 = ((ActivityAddReadingWeekPlanBinding)this.this$0.getBinding()).llRemindTips;
                  Intrinsics.checkNotNullExpressionValue(var2, "binding.llRemindTips");
                  ViewKt.gone((View)var2);
               }
            }

         }
      })));
   }

   public void initView() {
      super.initView();
      ActivityAddReadingWeekPlanBinding var2 = (ActivityAddReadingWeekPlanBinding)this.getBinding();
      ViewKt.clickDelay$default((View)var2.tvNoRemindTip, (Function1)(new Function1<TextView, Unit>(this, var2) {
         final ActivityAddReadingWeekPlanBinding $this_apply;
         final AddReadingWeekPlanActivity this$0;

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
      ViewKt.clickDelay$default((View)var2.ivExercisesSelect, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddReadingWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.changeExercisesSelect();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.tvExercisesTitle, (Function1)(new Function1<TextView, Unit>(this) {
         final AddReadingWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.changeExercisesSelect();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.ivReadTimeSelect, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddReadingWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.changeReadTimeSelect();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.tvReadTimeTitle, (Function1)(new Function1<TextView, Unit>(this) {
         final AddReadingWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.changeReadTimeSelect();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.ivReadNumSelect, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddReadingWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.changeReadNumSelect();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.tvReadNumTitle, (Function1)(new Function1<TextView, Unit>(this) {
         final AddReadingWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.changeReadNumSelect();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.ivNoteNumSelect, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddReadingWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.changeNoteSelect();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.tvNoteNumTitle, (Function1)(new Function1<TextView, Unit>(this) {
         final AddReadingWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.changeNoteSelect();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.ivBack, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddReadingWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.setResult(0);
            this.this$0.finish();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.tvTime2hour, (Function1)(new Function1<TextView, Unit>(this, var2) {
         final ActivityAddReadingWeekPlanBinding $this_apply;
         final AddReadingWeekPlanActivity this$0;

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
      ViewKt.clickDelay$default((View)var2.tvTime4hour, (Function1)(new Function1<TextView, Unit>(this, var2) {
         final ActivityAddReadingWeekPlanBinding $this_apply;
         final AddReadingWeekPlanActivity this$0;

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
      ViewKt.clickDelay$default((View)var2.tvTime8hour, (Function1)(new Function1<TextView, Unit>(this, var2) {
         final ActivityAddReadingWeekPlanBinding $this_apply;
         final AddReadingWeekPlanActivity this$0;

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
      EditText var1 = var2.etReadTimeMin;
      Intrinsics.checkNotNullExpressionValue(var1, "etReadTimeMin");
      ((TextView)var1).addTextChangedListener((TextWatcher)(new TextWatcher(var2) {
         final ActivityAddReadingWeekPlanBinding $this_apply$inlined;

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
      ViewKt.clickDelay$default((View)var2.ivSure, (Function1)(new Function1<ImageView, Unit>(this, var2) {
         final ActivityAddReadingWeekPlanBinding $this_apply;
         final AddReadingWeekPlanActivity this$0;

         {
            this.this$0 = var1;
            this.$this_apply = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (!this.this$0.exercisesIsSelect && !this.this$0.articleReadTimeIsSelect && !this.this$0.articleReadNumIsSelect && !this.this$0.articleNoteIsSelect) {
               this.this$0.setResult(-1);
            } else {
               if (this.this$0.weekPlan == null) {
                  this.this$0.weekPlan = new WeeklyReadPlanParam((Integer)null, (Long)null, (Integer)null, (Integer)null, (String)null, 31, (DefaultConstructorMarker)null);
               }

               boolean var9 = this.this$0.exercisesIsSelect;
               byte var4 = 0;
               int var2;
               Integer var12;
               WeeklyReadPlanParam var13;
               if (var9) {
                  var12 = StringsKt.toIntOrNull(((ActivityAddReadingWeekPlanBinding)this.this$0.getBinding()).etExercisesNum.getText().toString());
                  if (var12 != null) {
                     var2 = var12;
                  } else {
                     var2 = 0;
                  }

                  if (var2 <= 0) {
                     UIExtsKt.toast((Activity)this.this$0, 2131820940);
                     ((ActivityAddReadingWeekPlanBinding)this.this$0.getBinding()).etExercisesNum.setBackgroundResource(2131231189);
                     return;
                  }

                  this.$this_apply.etExercisesNum.setBackgroundResource(this.this$0.editBackgroundSelected);
                  var13 = this.this$0.weekPlan;
                  if (var13 != null) {
                     var13.setPlanExamNum(var2);
                  }
               } else {
                  var13 = this.this$0.weekPlan;
                  if (var13 != null) {
                     var13.setPlanExamNum((Integer)null);
                  }
               }

               if (this.this$0.articleReadTimeIsSelect) {
                  String var10 = ((ActivityAddReadingWeekPlanBinding)this.this$0.getBinding()).etReadTimeHour.getText().toString();
                  String var14 = ((ActivityAddReadingWeekPlanBinding)this.this$0.getBinding()).etReadTimeMin.getText().toString();
                  var2 = ((CharSequence)var10).length();
                  boolean var3 = true;
                  boolean var15;
                  if (var2 == 0) {
                     var15 = true;
                  } else {
                     var15 = false;
                  }

                  if (var15) {
                     var2 = 0;
                  } else {
                     var2 = Integer.parseInt(var10);
                  }

                  if (((CharSequence)var14).length() != 0) {
                     var3 = false;
                  }

                  int var16;
                  if (var3) {
                     var16 = var4;
                  } else {
                     var16 = Integer.parseInt(var14);
                  }

                  if (var2 == 0 && var16 == 0) {
                     UIExtsKt.toast((Activity)this.this$0, 2131820940);
                     ((ActivityAddReadingWeekPlanBinding)this.this$0.getBinding()).etReadTimeHour.setBackgroundResource(2131231189);
                     ((ActivityAddReadingWeekPlanBinding)this.this$0.getBinding()).etReadTimeMin.setBackgroundResource(2131231189);
                     return;
                  }

                  this.$this_apply.etReadTimeHour.setBackgroundResource(this.this$0.editBackgroundSelected);
                  this.$this_apply.etReadTimeMin.setBackgroundResource(this.this$0.editBackgroundSelected);
                  long var5 = (long)var2;
                  long var7 = (long)(var16 * 60);
                  var13 = this.this$0.weekPlan;
                  if (var13 != null) {
                     var13.setPlanReadTime(var5 * 3600L + var7);
                  }
               } else {
                  var13 = this.this$0.weekPlan;
                  if (var13 != null) {
                     var13.setPlanReadTime((Long)null);
                  }
               }

               if (this.this$0.articleReadNumIsSelect) {
                  var12 = StringsKt.toIntOrNull(((ActivityAddReadingWeekPlanBinding)this.this$0.getBinding()).etReadNum.getText().toString());
                  if (var12 == null || var12 <= 0) {
                     UIExtsKt.toast((Activity)this.this$0, 2131820940);
                     ((ActivityAddReadingWeekPlanBinding)this.this$0.getBinding()).etReadNum.setBackgroundResource(2131231189);
                     return;
                  }

                  ((ActivityAddReadingWeekPlanBinding)this.this$0.getBinding()).etReadNum.setBackgroundResource(this.this$0.editBackgroundSelected);
                  WeeklyReadPlanParam var18 = this.this$0.weekPlan;
                  if (var18 != null) {
                     var18.setPlanReadNum(var12);
                  }
               } else {
                  var13 = this.this$0.weekPlan;
                  if (var13 != null) {
                     var13.setPlanReadNum((Integer)null);
                  }
               }

               if (this.this$0.articleNoteIsSelect) {
                  Integer var19 = StringsKt.toIntOrNull(((ActivityAddReadingWeekPlanBinding)this.this$0.getBinding()).etNoteNum.getText().toString());
                  if (var19 == null || var19 <= 0) {
                     UIExtsKt.toast((Activity)this.this$0, 2131820940);
                     ((ActivityAddReadingWeekPlanBinding)this.this$0.getBinding()).etNoteNum.setBackgroundResource(2131231189);
                     return;
                  }

                  ((ActivityAddReadingWeekPlanBinding)this.this$0.getBinding()).etNoteNum.setBackgroundResource(this.this$0.editBackgroundSelected);
                  var13 = this.this$0.weekPlan;
                  if (var13 != null) {
                     var13.setPlanNoteNum(var19);
                  }
               } else {
                  var13 = this.this$0.weekPlan;
                  if (var13 != null) {
                     var13.setPlanNoteNum((Integer)null);
                  }
               }

               AddReadingWeekPlanActivity var11 = this.this$0;
               Intent var20 = new Intent();
               var20.putExtra("week_plan_reading_key", (Parcelable)this.this$0.weekPlan);
               Unit var17 = Unit.INSTANCE;
               var11.setResult(-1, var20);
            }

            this.this$0.finish();
         }
      }), 0, 0, false, 14, (Object)null);
   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"},
      d2 = {"Lcom/tpln/clauncher/activity/AddReadingWeekPlanActivity$Companion;", "", "()V", "PARAMS_KEY_READING_PLAN", "", "RESULT_WEEK_READING_PLAN_KEY", "getEditJumpIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "weekPlan", "Lcom/tpln/clauncher/bean/WeeklyReadPlanParam;", "app_tclRelease"},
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

      public final Intent getEditJumpIntent(Context var1, WeeklyReadPlanParam var2) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Intrinsics.checkNotNullParameter(var2, "weekPlan");
         Intent var3 = new Intent(var1, AddReadingWeekPlanActivity.class);
         var3.putExtra("reading_plan_key", (Parcelable)var2);
         return var3;
      }
   }
}
