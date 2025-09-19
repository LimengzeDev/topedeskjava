package com.tpln.clauncher.activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.clauncher.adapter.WeekPlanEditAdapter;
import com.tpln.clauncher.bean.ArticlePlan;
import com.tpln.clauncher.bean.CommentBean;
import com.tpln.clauncher.bean.EngBookPlan;
import com.tpln.clauncher.bean.EngVideoPlan;
import com.tpln.clauncher.bean.EnglishWeeklyReadPlanParam;
import com.tpln.clauncher.bean.ExercisePlan;
import com.tpln.clauncher.bean.LockedDate;
import com.tpln.clauncher.bean.LockedDatesBean;
import com.tpln.clauncher.bean.ModuleInfoRecent;
import com.tpln.clauncher.bean.ModuleInfoVo;
import com.tpln.clauncher.bean.ReadPlan;
import com.tpln.clauncher.bean.ResourceModule;
import com.tpln.clauncher.bean.ResourcePlanRecent;
import com.tpln.clauncher.bean.SubjectModuleBean;
import com.tpln.clauncher.bean.SubjectPlan;
import com.tpln.clauncher.bean.SubjectPlanRecent;
import com.tpln.clauncher.bean.SubjectWeekBean;
import com.tpln.clauncher.bean.UserEngBookPlan;
import com.tpln.clauncher.bean.UserEngVideoPlan;
import com.tpln.clauncher.bean.WeekPlan;
import com.tpln.clauncher.bean.WeekPlanProductInfoVo;
import com.tpln.clauncher.bean.WeekPlanRecent;
import com.tpln.clauncher.bean.WeeklyPlanAuthorityBean;
import com.tpln.clauncher.bean.WeeklyReadPlanParam;
import com.tpln.clauncher.databinding.ActivityAddWeekPlanBinding;
import com.tpln.clauncher.databinding.FooterWeekPlanBookEditBinding;
import com.tpln.clauncher.databinding.FooterWeekPlanEditBinding;
import com.tpln.clauncher.databinding.LayoutAddWeekPlanEngBinding;
import com.tpln.clauncher.databinding.LayoutAddWeekPlanTextwinBinding;
import com.tpln.clauncher.dialog.CommentMessageDialog;
import com.tpln.clauncher.dialog.PlantContentAdjustDialog;
import com.tpln.clauncher.dialog.TimeSelectorDialog;
import com.tpln.clauncher.dialog.TimeSelectorDialogKt;
import com.tpln.clauncher.fragment.PlanContentSelectFragment;
import com.tpln.clauncher.utils.UtilKt;
import com.tpln.clauncher.view.SlideDeleteRecyclerView;
import com.tpln.clauncher.view.smartpopupwindow.SmartPopupWindow;
import com.tpln.clauncher.viewmodel.AddWeekPlanViewModel;
import com.tpln.clauncher.viewmodel.WeekPlanViewModel;
import com.tpln.core.exts.DialogExtKt;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.DateUtil;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 [2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001[B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010>\u001a\u00020?H\u0002J\b\u0010@\u001a\u00020AH\u0016J\b\u0010B\u001a\u00020?H\u0002J\u0016\u0010C\u001a\u00020?2\u000e\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010EJ!\u0010F\u001a\u00020?2\b\u0010G\u001a\u0004\u0018\u00010\"2\b\u0010H\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010IJ\b\u0010J\u001a\u00020\"H\u0016J\b\u0010K\u001a\u00020?H\u0002J\b\u0010L\u001a\u00020?H\u0016J\b\u0010M\u001a\u00020?H\u0016J\b\u0010N\u001a\u00020?H\u0016J\b\u0010O\u001a\u00020?H\u0016J\b\u0010P\u001a\u00020?H\u0014J\u0012\u0010Q\u001a\u00020?2\b\u0010R\u001a\u0004\u0018\u00010\u001dH\u0002J\u0012\u0010S\u001a\u00020?2\b\u0010T\u001a\u0004\u0018\u00010UH\u0002J\u0012\u0010V\u001a\u00020?2\b\u0010R\u001a\u0004\u0018\u00010\u001dH\u0002J\u0010\u0010W\u001a\u00020?2\u0006\u0010X\u001a\u00020\u0019H\u0002J\b\u0010Y\u001a\u00020?H\u0002J\b\u0010Z\u001a\u00020?H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \b*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0004\n\u0002\u0010#R\u000e\u0010$\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010/\u001a\n\u0012\u0004\u0012\u000201\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u00103\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b5\u00106R\u001b\u00109\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00108\u001a\u0004\b;\u0010<¨\u0006\\"},
   d2 = {"Lcom/tpln/clauncher/activity/AddWeekPlanActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/clauncher/databinding/ActivityAddWeekPlanBinding;", "()V", "STATUS_CLOSE", "", "STATUS_OPEN", "TAG", "kotlin.jvm.PlatformType", "adapterFirst", "Lcom/tpln/clauncher/adapter/WeekPlanEditAdapter;", "adapterSec", "allowModifyDate", "", "bindingBook", "Lcom/tpln/clauncher/databinding/FooterWeekPlanBookEditBinding;", "bindingEng", "Lcom/tpln/clauncher/databinding/LayoutAddWeekPlanEngBinding;", "bindingRead", "Lcom/tpln/clauncher/databinding/FooterWeekPlanEditBinding;", "bindingTextWin", "Lcom/tpln/clauncher/databinding/LayoutAddWeekPlanTextwinBinding;", "bindingVisual", "currentAdapter", "currentSubjectPlan", "Lcom/tpln/clauncher/bean/SubjectPlan;", "guideJsonList", "", "mBookPlanParam", "Lcom/tpln/clauncher/bean/EnglishWeeklyReadPlanParam;", "mCurrentLockedDates", "Lcom/tpln/clauncher/bean/LockedDate;", "mEditSubjectName", "mEditSubjectType", "", "Ljava/lang/Integer;", "mIsEdit", "mPlanId", "", "mTimeSelectorDialog", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog;", "mVisualPlanParam", "mWeekPlan", "Lcom/tpln/clauncher/bean/WeekPlan;", "onSureClick", "Landroid/view/View$OnClickListener;", "selectFirst", "startAddEnReadPlanActivityForResult", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "startAddReadingPlanActivityForResult", "viewModel", "Lcom/tpln/clauncher/viewmodel/AddWeekPlanViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/AddWeekPlanViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "viewModelWeek", "Lcom/tpln/clauncher/viewmodel/WeekPlanViewModel;", "getViewModelWeek", "()Lcom/tpln/clauncher/viewmodel/WeekPlanViewModel;", "viewModelWeek$delegate", "addGuideView", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "confirmWeekPlan", "dismissPlanContentSelectFragment", "subjectPlans", "", "generatePlanView", "subjectType", "subjectName", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getLayoutId", "getLockedDates", "initData", "initObserve", "initView", "onBackPressed", "onResume", "setBookPlan", "plan", "setReadPlan", "readPlan", "Lcom/tpln/clauncher/bean/WeeklyReadPlanParam;", "setVisualPlan", "showAdjustDialog", "sp", "showDateSelectionDialog", "updateNoteRemindStatus", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AddWeekPlanActivity extends DeskTopUiStateActivity<ActivityAddWeekPlanBinding> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String INTENT_END_TIME = "intent_end_time";
   public static final String INTENT_HAVE_COMMENT_STATUS = "intent_have_comment_status";
   public static final String INTENT_PLAN_ID = "intent_plan_id";
   public static final String INTENT_PLAN_STATUS = "intent_plan_status";
   public static final String INTENT_REMIND_STATUS = "intent_remind_status";
   public static final String INTENT_START_TIME = "intent_start_time";
   public static final String INTENT_SUBJECT_NAME = "intent_subject_name";
   public static final String INTENT_SUBJECT_PLAN_RECENT = "intent_subject_plan_recent";
   public static final String INTENT_SUBJECT_TYPE = "intent_subject_type";
   public static final String INTENT_UNREAD_COMMENT_STATUS = "intent_unread_comment_status";
   private static boolean needRequestData;
   private String STATUS_CLOSE;
   private String STATUS_OPEN;
   private final String TAG;
   private WeekPlanEditAdapter adapterFirst;
   private WeekPlanEditAdapter adapterSec;
   private boolean allowModifyDate;
   private FooterWeekPlanBookEditBinding bindingBook;
   private LayoutAddWeekPlanEngBinding bindingEng;
   private FooterWeekPlanEditBinding bindingRead;
   private LayoutAddWeekPlanTextwinBinding bindingTextWin;
   private FooterWeekPlanBookEditBinding bindingVisual;
   private WeekPlanEditAdapter currentAdapter;
   private SubjectPlan currentSubjectPlan;
   private List<String> guideJsonList;
   private EnglishWeeklyReadPlanParam mBookPlanParam;
   private List<LockedDate> mCurrentLockedDates;
   private String mEditSubjectName;
   private Integer mEditSubjectType;
   private boolean mIsEdit;
   private long mPlanId;
   private TimeSelectorDialog mTimeSelectorDialog;
   private EnglishWeeklyReadPlanParam mVisualPlanParam;
   private final WeekPlan mWeekPlan;
   private final View.OnClickListener onSureClick;
   private boolean selectFirst;
   private ActivityResultLauncher<Intent> startAddEnReadPlanActivityForResult;
   private ActivityResultLauncher<Intent> startAddReadingPlanActivityForResult;
   private final Lazy viewModel$delegate;
   private final Lazy viewModelWeek$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$BUQcRjMUYVBhHu0d1dxazJ1l9UI(AddWeekPlanActivity var0, View var1) {
      onSureClick$lambda$0(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$GFj__fLUiGOMP8Ajdo7SsO4iIfQ/* $FF was: $r8$lambda$GFj_-fLUiGOMP8Ajdo7SsO4iIfQ*/(AddWeekPlanActivity var0) {
      addGuideView$lambda$18(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$LxDzzDI9PlEBas7mw_0VgTv6vhU/* $FF was: $r8$lambda$LxDzzDI9PlEBas7mw-0VgTv6vhU*/(Function1 var0, Object var1) {
      initObserve$lambda$25(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$M5HA8Eai7wICDXQkj_D3wZgQu5A(AddWeekPlanActivity var0, ActivityResult var1) {
      initData$lambda$6(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$UYN__HWUrkC8_RxJfr5_AzyX5PQ/* $FF was: $r8$lambda$UYN-_HWUrkC8-RxJfr5_AzyX5PQ*/(Function1 var0, Object var1) {
      initObserve$lambda$29(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$ZA9cgEIEwe011WXbgi6yw_Gs1B0/* $FF was: $r8$lambda$ZA9cgEIEwe011WXbgi6yw-Gs1B0*/(AddWeekPlanActivity var0, ActivityResult var1) {
      initData$lambda$5(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$fWMfqi987ZzbdyVHqDey5X38kLI(Function1 var0, Object var1) {
      initObserve$lambda$27(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$hZyHdfYMrkN6Vads8PkoM6QkDRo(Function1 var0, Object var1) {
      initObserve$lambda$30(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$oQM4aDidedqzfRBsWLqDkJrGuJI(Function1 var0, Object var1) {
      initObserve$lambda$26(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$rBhYtCJRp2qS6wIPfuXRH3_HyiU/* $FF was: $r8$lambda$rBhYtCJRp2qS6wIPfuXRH3-HyiU*/(Function1 var0, Object var1) {
      initObserve$lambda$28(var0, var1);
   }

   public AddWeekPlanActivity() {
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
      this.viewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(AddWeekPlanViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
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
      var2 = (Function0)(new Function0<ViewModelProvider.Factory>(var1) {
         final ComponentActivity $this_viewModels;

         public {
            this.$this_viewModels = var1;
         }

         public final ViewModelProvider.Factory invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
         }
      });
      this.viewModelWeek$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(WeekPlanViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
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
      this.mWeekPlan = new WeekPlan((Long)null, (String)null, (String)null, (Long)null, (List)null, (Integer)null, (WeeklyReadPlanParam)null, (List)null, 255, (DefaultConstructorMarker)null);
      this.selectFirst = true;
      this.STATUS_OPEN = "open";
      this.STATUS_CLOSE = "close";
      this.TAG = this.getClass().getSimpleName();
      this.allowModifyDate = true;
      this.guideJsonList = CollectionsKt.listOf("week_edit.json");
      this.onSureClick = new AddWeekPlanActivity$$ExternalSyntheticLambda0(this);
   }

   private final void addGuideView() {
      ((ActivityAddWeekPlanBinding)this.getBinding()).ivComment.postDelayed(new AddWeekPlanActivity$$ExternalSyntheticLambda9(this), 500L);
   }

   private static final void addGuideView$lambda$18(AddWeekPlanActivity var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      TPS var6 = TPS.INSTANCE;
      StringBuilder var7 = new StringBuilder();
      var7.append(var0.TAG);
      var7.append(TPSKV.INSTANCE.getStudentId());
      if (((Number)var6.get(var7.toString(), 0)).intValue() == 0) {
         View var8 = View.inflate((Context)var0, 2131493070, (ViewGroup)null);
         SmartPopupWindow var10 = SmartPopupWindow.Builder.build((Activity)var0, var8).setOutsideTouchDismiss(true).createPopupWindow();
         int[] var9 = new int[2];
         ((ActivityAddWeekPlanBinding)var0.getBinding()).ivComment.getLocationInWindow(var9);
         int var2 = var9[0];
         int var3 = ScreenUtils.dp2px(218.0F);
         int var5 = var9[1];
         int var1 = ((ActivityAddWeekPlanBinding)var0.getBinding()).ivComment.getHeight();
         int var4 = ScreenUtils.dp2px(6.0F);
         var10.showAtLocation((View)((ActivityAddWeekPlanBinding)var0.getBinding()).ivComment, 0, var2 - var3, var5 + var1 + var4);
         var6 = TPS.INSTANCE;
         var7 = new StringBuilder();
         var7.append(var0.TAG);
         var7.append(TPSKV.INSTANCE.getStudentId());
         var6.set(var7.toString(), 1);
      }

   }

   private final void confirmWeekPlan() {
      this.mWeekPlan.setSubjectPlans((List)(new ArrayList()));
      WeekPlanEditAdapter var1 = this.adapterFirst;
      List var2;
      List var3;
      if (var1 != null) {
         var2 = var1.getData();
         if (var2 != null) {
            var3 = this.mWeekPlan.getSubjectPlans();
            if (var3 != null) {
               var3.addAll((Collection)var2);
            }
         }
      }

      var1 = this.adapterSec;
      if (var1 != null) {
         var2 = var1.getData();
         if (var2 != null) {
            var3 = this.mWeekPlan.getSubjectPlans();
            if (var3 != null) {
               var3.addAll((Collection)var2);
            }
         }
      }

      this.mWeekPlan.setEnglishWeeklyReadPlanParams((List)(new ArrayList()));
      EnglishWeeklyReadPlanParam var4 = this.mBookPlanParam;
      if (var4 != null) {
         var2 = this.mWeekPlan.getEnglishWeeklyReadPlanParams();
         if (var2 != null) {
            var2.add(var4);
         }
      }

      EnglishWeeklyReadPlanParam var5 = this.mVisualPlanParam;
      if (var5 != null) {
         var3 = this.mWeekPlan.getEnglishWeeklyReadPlanParams();
         if (var3 != null) {
            var3.add(var5);
         }
      }

      this.getViewModel().saveOrUpdateWeeklyPlan(this.mWeekPlan);
   }

   private final void generatePlanView(Integer var1, String var2) {
      Context var3 = null;
      Context var4 = null;
      TextView var6;
      LinearLayout var7;
      View var8;
      SlideDeleteRecyclerView var9;
      if (var1 != null && var1 == 24) {
         var3 = (Context)this;
         LayoutAddWeekPlanTextwinBinding var12 = LayoutAddWeekPlanTextwinBinding.inflate(LayoutInflater.from(var3), (ViewGroup)null, false);
         this.bindingTextWin = var12;
         if (var12 != null) {
            var6 = var12.tvSubjectNameFirst;
         } else {
            var6 = null;
         }

         if (var6 != null) {
            var6.setText((CharSequence)var2);
         }

         var12 = this.bindingTextWin;
         if (var12 != null) {
            var8 = var12.viewAddFirst;
            if (var8 != null) {
               ViewKt.clickDelay$default(var8, (Function1)(new Function1<View, Unit>(this) {
                  final AddWeekPlanActivity this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke(View var1) {
                     long var2;
                     ArrayList var4;
                     FragmentTransaction var5;
                     PlanContentSelectFragment.Companion var6;
                     List var8;
                     label16: {
                        Intrinsics.checkNotNullParameter(var1, "it");
                        this.this$0.selectFirst = true;
                        var5 = this.this$0.getSupportFragmentManager().beginTransaction().setTransition(4097).setCustomAnimations(2130772022, 2130772023);
                        var6 = PlanContentSelectFragment.Companion;
                        var2 = this.this$0.mPlanId;
                        WeekPlanEditAdapter var7 = this.this$0.adapterFirst;
                        var4 = null;
                        if (var7 != null) {
                           var8 = var7.getData();
                           if (var8 != null) {
                              var8 = CollectionsKt.toMutableList((Collection)var8);
                              break label16;
                           }
                        }

                        var8 = null;
                     }

                     if (var8 instanceof ArrayList) {
                        var4 = (ArrayList)var8;
                     }

                     var5.add(2131296585, (Fragment)var6.newInstance(String.valueOf(var2), "24", var4), "PlanContentSelectFragment").commit();
                  }
               }), 0, 0, false, 14, (Object)null);
            }
         }

         var12 = this.bindingTextWin;
         if (var12 != null) {
            var8 = var12.viewAddFirstText;
            if (var8 != null) {
               ViewKt.clickDelay$default(var8, (Function1)(new Function1<View, Unit>(this) {
                  final AddWeekPlanActivity this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke(View var1) {
                     long var2;
                     ArrayList var4;
                     FragmentTransaction var5;
                     PlanContentSelectFragment.Companion var6;
                     List var8;
                     label16: {
                        Intrinsics.checkNotNullParameter(var1, "it");
                        this.this$0.selectFirst = true;
                        var5 = this.this$0.getSupportFragmentManager().beginTransaction().setTransition(4097).setCustomAnimations(2130772022, 2130772023);
                        var6 = PlanContentSelectFragment.Companion;
                        var2 = this.this$0.mPlanId;
                        WeekPlanEditAdapter var7 = this.this$0.adapterFirst;
                        var4 = null;
                        if (var7 != null) {
                           var8 = var7.getData();
                           if (var8 != null) {
                              var8 = CollectionsKt.toMutableList((Collection)var8);
                              break label16;
                           }
                        }

                        var8 = null;
                     }

                     if (var8 instanceof ArrayList) {
                        var4 = (ArrayList)var8;
                     }

                     var5.add(2131296585, (Fragment)var6.newInstance(String.valueOf(var2), "24", var4), "PlanContentSelectFragment").commit();
                  }
               }), 0, 0, false, 14, (Object)null);
            }
         }

         var12 = this.bindingTextWin;
         if (var12 != null) {
            var8 = var12.viewAddFirstRead;
            if (var8 != null) {
               ViewKt.clickDelay$default(var8, (Function1)(new Function1<View, Unit>(this) {
                  final AddWeekPlanActivity this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke(View var1) {
                     Intrinsics.checkNotNullParameter(var1, "it");
                     Intent var2 = new Intent((Context)this.this$0, AddReadingWeekPlanActivity.class);
                     ActivityResultLauncher var3 = this.this$0.startAddReadingPlanActivityForResult;
                     if (var3 != null) {
                        var3.launch(var2);
                     }

                  }
               }), 0, 0, false, 14, (Object)null);
            }
         }

         this.adapterFirst = new WeekPlanEditAdapter((Function1)(new Function1<SubjectPlan, Unit>(this) {
            final AddWeekPlanActivity this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(SubjectPlan var1) {
               Intrinsics.checkNotNullParameter(var1, "sp");
               AddWeekPlanActivity var3 = this.this$0;
               var3.currentAdapter = var3.adapterFirst;
               Collection var14 = (Collection)var1.getModuleInfoVosSel();
               boolean var2;
               if (var14 != null && !var14.isEmpty()) {
                  var2 = false;
               } else {
                  var2 = true;
               }

               if (var2) {
                  this.this$0.currentSubjectPlan = var1;
                  AddWeekPlanViewModel var11 = this.this$0.getViewModel();
                  String var4 = var1.getSubjectType();
                  String var15 = var4;
                  if (var4 == null) {
                     var15 = "";
                  }

                  String var5 = var1.getPressId();
                  var4 = var5;
                  if (var5 == null) {
                     var4 = "";
                  }

                  String var6 = var1.getUnitId();
                  var5 = var6;
                  if (var6 == null) {
                     var5 = "";
                  }

                  String var12 = String.valueOf(var1.getUserResourcePlanId());
                  String var7 = var1.getResourceId();
                  var6 = var7;
                  if (var7 == null) {
                     var6 = "";
                  }

                  String var8 = var1.getUnitPracticeId();
                  var7 = var8;
                  if (var8 == null) {
                     var7 = "";
                  }

                  String var9 = var1.getSprintUnit();
                  var8 = var9;
                  if (var9 == null) {
                     var8 = "";
                  }

                  String var10 = var1.getModuleCode();
                  var9 = var10;
                  if (var10 == null) {
                     var9 = "";
                  }

                  String var13 = var1.getPressCode();
                  if (var13 == null) {
                     var13 = "";
                  }

                  var11.getResourceModule(var15, var4, var5, var12, var6, var7, var8, var9, var13);
               } else {
                  this.this$0.showAdjustDialog(var1);
               }

            }
         }));
         var12 = this.bindingTextWin;
         if (var12 != null) {
            var9 = var12.rvResourceFirst;
         } else {
            var9 = null;
         }

         if (var9 != null) {
            var9.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager(var3)));
         }

         var12 = this.bindingTextWin;
         if (var12 != null) {
            var9 = var12.rvResourceFirst;
         } else {
            var9 = null;
         }

         if (var9 != null) {
            var9.setAdapter((RecyclerView.Adapter)this.adapterFirst);
         }

         var7 = ((ActivityAddWeekPlanBinding)this.getBinding()).llPlanContent;
         LayoutAddWeekPlanTextwinBinding var10 = this.bindingTextWin;
         var8 = var4;
         if (var10 != null) {
            var8 = var10.getRoot();
         }

         var7.addView(var8);
      } else {
         var4 = (Context)this;
         LayoutAddWeekPlanEngBinding var5 = LayoutAddWeekPlanEngBinding.inflate(LayoutInflater.from(var4), (ViewGroup)null, false);
         this.bindingEng = var5;
         if (var5 != null) {
            var6 = var5.tvSubjectNameSec;
         } else {
            var6 = null;
         }

         if (var6 != null) {
            var6.setText((CharSequence)var2);
         }

         var5 = this.bindingEng;
         if (var5 != null) {
            var8 = var5.viewAddSec;
            if (var8 != null) {
               ViewKt.clickDelay$default(var8, (Function1)(new Function1<View, Unit>(this) {
                  final AddWeekPlanActivity this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke(View var1) {
                     long var2;
                     ArrayList var4;
                     FragmentTransaction var5;
                     PlanContentSelectFragment.Companion var6;
                     List var8;
                     label16: {
                        Intrinsics.checkNotNullParameter(var1, "it");
                        this.this$0.selectFirst = false;
                        var5 = this.this$0.getSupportFragmentManager().beginTransaction().setTransition(4097).setCustomAnimations(2130772022, 2130772023);
                        var6 = PlanContentSelectFragment.Companion;
                        var2 = this.this$0.mPlanId;
                        WeekPlanEditAdapter var7 = this.this$0.adapterSec;
                        var4 = null;
                        if (var7 != null) {
                           var8 = var7.getData();
                           if (var8 != null) {
                              var8 = CollectionsKt.toMutableList((Collection)var8);
                              break label16;
                           }
                        }

                        var8 = null;
                     }

                     if (var8 instanceof ArrayList) {
                        var4 = (ArrayList)var8;
                     }

                     var5.add(2131296585, (Fragment)var6.newInstance(String.valueOf(var2), "105", var4), "PlanContentSelectFragment").commit();
                  }
               }), 0, 0, false, 14, (Object)null);
            }
         }

         this.adapterSec = new WeekPlanEditAdapter((Function1)(new Function1<SubjectPlan, Unit>(this) {
            final AddWeekPlanActivity this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(SubjectPlan var1) {
               Intrinsics.checkNotNullParameter(var1, "sp");
               AddWeekPlanActivity var3 = this.this$0;
               var3.currentAdapter = var3.adapterSec;
               Collection var14 = (Collection)var1.getModuleInfoVosSel();
               boolean var2;
               if (var14 != null && !var14.isEmpty()) {
                  var2 = false;
               } else {
                  var2 = true;
               }

               if (var2) {
                  this.this$0.currentSubjectPlan = var1;
                  AddWeekPlanViewModel var11 = this.this$0.getViewModel();
                  String var4 = var1.getSubjectType();
                  String var15 = var4;
                  if (var4 == null) {
                     var15 = "";
                  }

                  String var5 = var1.getPressId();
                  var4 = var5;
                  if (var5 == null) {
                     var4 = "";
                  }

                  String var6 = var1.getUnitId();
                  var5 = var6;
                  if (var6 == null) {
                     var5 = "";
                  }

                  String var12 = String.valueOf(var1.getUserResourcePlanId());
                  String var7 = var1.getResourceId();
                  var6 = var7;
                  if (var7 == null) {
                     var6 = "";
                  }

                  String var8 = var1.getUnitPracticeId();
                  var7 = var8;
                  if (var8 == null) {
                     var7 = "";
                  }

                  String var9 = var1.getSprintUnit();
                  var8 = var9;
                  if (var9 == null) {
                     var8 = "";
                  }

                  String var10 = var1.getModuleCode();
                  var9 = var10;
                  if (var10 == null) {
                     var9 = "";
                  }

                  String var13 = var1.getPressCode();
                  if (var13 == null) {
                     var13 = "";
                  }

                  var11.getResourceModule(var15, var4, var5, var12, var6, var7, var8, var9, var13);
               } else {
                  this.this$0.showAdjustDialog(var1);
               }

            }
         }));
         var5 = this.bindingEng;
         if (var5 != null) {
            var9 = var5.rvResourceSec;
         } else {
            var9 = null;
         }

         if (var9 != null) {
            var9.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager(var4)));
         }

         var5 = this.bindingEng;
         if (var5 != null) {
            var9 = var5.rvResourceSec;
         } else {
            var9 = null;
         }

         if (var9 != null) {
            var9.setAdapter((RecyclerView.Adapter)this.adapterSec);
         }

         var5 = this.bindingEng;
         if (var5 != null) {
            var8 = var5.viewAddSecBook;
            if (var8 != null) {
               ViewKt.clickDelay$default(var8, (Function1)(new Function1<View, Unit>(this) {
                  final AddWeekPlanActivity this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke(View var1) {
                     Intrinsics.checkNotNullParameter(var1, "it");
                     Intent var3 = AddEnReadWeekPlanActivity.Companion.getEditJumpIntent$default(AddEnReadWeekPlanActivity.Companion, (Context)this.this$0, (EnglishWeeklyReadPlanParam)null, 5, 2, (Object)null);
                     ActivityResultLauncher var2 = this.this$0.startAddEnReadPlanActivityForResult;
                     if (var2 != null) {
                        var2.launch(var3);
                     }

                  }
               }), 0, 0, false, 14, (Object)null);
            }
         }

         var5 = this.bindingEng;
         if (var5 != null) {
            var8 = var5.viewAddSecVisual;
            if (var8 != null) {
               ViewKt.clickDelay$default(var8, (Function1)(new Function1<View, Unit>(this) {
                  final AddWeekPlanActivity this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke(View var1) {
                     Intrinsics.checkNotNullParameter(var1, "it");
                     Intent var2 = AddEnReadWeekPlanActivity.Companion.getEditJumpIntent$default(AddEnReadWeekPlanActivity.Companion, (Context)this.this$0, (EnglishWeeklyReadPlanParam)null, 4, 2, (Object)null);
                     ActivityResultLauncher var3 = this.this$0.startAddEnReadPlanActivityForResult;
                     if (var3 != null) {
                        var3.launch(var2);
                     }

                  }
               }), 0, 0, false, 14, (Object)null);
            }
         }

         var7 = ((ActivityAddWeekPlanBinding)this.getBinding()).llPlanContent;
         LayoutAddWeekPlanEngBinding var11 = this.bindingEng;
         var8 = var3;
         if (var11 != null) {
            var8 = var11.getRoot();
         }

         var7.addView(var8);
      }

   }

   private final void getLockedDates() {
      Calendar var1 = Calendar.getInstance();
      this.getViewModel().listLockedDates(var1.get(1), var1.get(2) + 1, this.mPlanId);
   }

   private final AddWeekPlanViewModel getViewModel() {
      return (AddWeekPlanViewModel)this.viewModel$delegate.getValue();
   }

   private final WeekPlanViewModel getViewModelWeek() {
      return (WeekPlanViewModel)this.viewModelWeek$delegate.getValue();
   }

   private static final void initData$lambda$5(AddWeekPlanActivity var0, ActivityResult var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      if (var1.getResultCode() == -1) {
         Intent var2 = var1.getData();
         WeeklyReadPlanParam var3;
         if (var2 != null) {
            var3 = (WeeklyReadPlanParam)var2.getParcelableExtra("week_plan_reading_key");
         } else {
            var3 = null;
         }

         if (var3 != null) {
            var0.setReadPlan(var3);
         } else {
            var0.setReadPlan((WeeklyReadPlanParam)null);
         }
      }

   }

   private static final void initData$lambda$6(AddWeekPlanActivity var0, ActivityResult var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      if (var1.getResultCode() == -1) {
         Intent var3 = var1.getData();
         Integer var2 = null;
         EnglishWeeklyReadPlanParam var4;
         if (var3 != null) {
            var4 = (EnglishWeeklyReadPlanParam)var3.getParcelableExtra("en_week_plan_read_key");
         } else {
            var4 = null;
         }

         if (var3 != null) {
            var2 = var3.getIntExtra("en_week_type", 5);
         }

         if (var2 != null && var2 == 4) {
            var0.setVisualPlan(var4);
         } else if (var2 != null && var2 == 5) {
            var0.setBookPlan(var4);
         }
      }

   }

   private static final void initObserve$lambda$25(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$26(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$27(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$28(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$29(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$30(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void onSureClick$lambda$0(AddWeekPlanActivity var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      if (var0.mWeekPlan.getStartTime() == null) {
         UIExtsKt.toast((Activity)var0, 2131821437);
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      } else {
         boolean var2;
         boolean var3;
         WeekPlanEditAdapter var4;
         List var5;
         label37: {
            var4 = var0.adapterFirst;
            var3 = false;
            if (var4 != null) {
               var5 = var4.getData();
               if (var5 != null && ((Collection)var5).isEmpty() ^ true) {
                  var2 = true;
                  break label37;
               }
            }

            var2 = false;
         }

         if (!var2) {
            var4 = var0.adapterSec;
            var2 = var3;
            if (var4 != null) {
               var5 = var4.getData();
               var2 = var3;
               if (var5 != null) {
                  var2 = var3;
                  if (((Collection)var5).isEmpty() ^ true) {
                     var2 = true;
                  }
               }
            }

            if (!var2 && var0.mWeekPlan.getWeeklyReadPlanParam() == null && var0.mBookPlanParam == null && var0.mVisualPlanParam == null) {
               UIExtsKt.toast((Activity)var0, 2131821447);
               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
               return;
            }
         }

         var0.confirmWeekPlan();
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      }
   }

   private final void setBookPlan(EnglishWeeklyReadPlanParam var1) {
      if (var1 != null) {
         this.mBookPlanParam = var1;
      }

      int var2;
      Integer var7;
      label143: {
         if (var1 != null) {
            var7 = var1.getPlanNum();
            if (var7 != null) {
               var2 = var7;
               break label143;
            }
         }

         var2 = 0;
      }

      Object var9 = null;
      String var8 = null;
      Object var10 = null;
      long var3 = 0L;
      long var5;
      Long var16;
      FooterWeekPlanBookEditBinding var21;
      if (var2 == 0) {
         label135: {
            if (var1 != null) {
               var16 = var1.getPlanStudyTime();
               if (var16 != null) {
                  var5 = var16;
                  break label135;
               }
            }

            var5 = 0L;
         }

         if (var5 == 0L) {
            LayoutAddWeekPlanEngBinding var13 = this.bindingEng;
            if (var13 != null) {
               Group var14 = var13.groupAddBook;
               if (var14 != null) {
                  ViewKt.visible((View)var14);
               }
            }

            this.mBookPlanParam = null;
            var21 = this.bindingBook;
            if (var21 != null) {
               WeekPlanEditAdapter var15 = this.adapterSec;
               if (var15 != null) {
                  FrameLayout var26 = var21.llRoot;
                  Intrinsics.checkNotNullExpressionValue(var26, "it.llRoot");
                  var15.removeFooterView((View)var26);
               }
            }

            this.bindingBook = null;
            return;
         }
      }

      LayoutAddWeekPlanEngBinding var17 = this.bindingEng;
      if (var17 != null) {
         Group var18 = var17.groupAddBook;
         if (var18 != null) {
            ViewKt.gone((View)var18);
         }
      }

      if (this.bindingBook == null) {
         FooterWeekPlanBookEditBinding var11 = FooterWeekPlanBookEditBinding.inflate(LayoutInflater.from((Context)this), (ViewGroup)null, false);
         this.bindingBook = var11;
         if (var11 != null) {
            WeekPlanEditAdapter var19 = this.adapterSec;
            if (var19 != null) {
               BaseQuickAdapter var20 = (BaseQuickAdapter)var19;
               FrameLayout var23 = var11.llRoot;
               Intrinsics.checkNotNullExpressionValue(var23, "it.llRoot");
               BaseQuickAdapter.addFooterView$default(var20, (View)var23, 0, 0, 4, (Object)null);
            }
         }

         var21 = this.bindingBook;
         TextView var22;
         if (var21 != null) {
            var22 = var21.tvResourceNameExercises;
         } else {
            var22 = null;
         }

         if (var22 != null) {
            var22.setText((CharSequence)this.getString(2131820938));
         }
      }

      FooterWeekPlanBookEditBinding var12 = this.bindingBook;
      if (var12 != null) {
         TextView var24;
         label124: {
            var24 = var12.tvExercisesNum;
            if (var1 != null) {
               var16 = var1.getPlanStudyTime();
               if (var16 != null) {
                  var5 = var16;
                  break label124;
               }
            }

            var5 = 0L;
         }

         CharSequence var25;
         label151: {
            if (var5 > 0L) {
               label116: {
                  if (var1 != null) {
                     var7 = var1.getPlanNum();
                     if (var7 != null) {
                        var2 = var7;
                        break label116;
                     }
                  }

                  var2 = 0;
               }

               if (var2 > 0) {
                  var5 = var3;
                  if (var1 != null) {
                     var16 = var1.getPlanStudyTime();
                     var5 = var3;
                     if (var16 != null) {
                        var5 = var16;
                     }
                  }

                  var8 = UtilKt.convertSecondsToHoursMinutes(var5);
                  var7 = (Integer)var10;
                  if (var1 != null) {
                     var7 = var1.getPlanNum();
                  }

                  var25 = (CharSequence)this.getString(2131820923, new Object[]{var8, var7});
                  break label151;
               }
            }

            label111: {
               if (var1 != null) {
                  var16 = var1.getPlanStudyTime();
                  if (var16 != null) {
                     var5 = var16;
                     break label111;
                  }
               }

               var5 = 0L;
            }

            if (var5 > 0L) {
               var5 = var3;
               if (var1 != null) {
                  var16 = var1.getPlanStudyTime();
                  var5 = var3;
                  if (var16 != null) {
                     var5 = var16;
                  }
               }

               var25 = (CharSequence)this.getString(2131820922, new Object[]{UtilKt.convertSecondsToHoursMinutes(var5)});
            } else {
               label105: {
                  if (var1 != null) {
                     var7 = var1.getPlanNum();
                     if (var7 != null) {
                        var2 = var7;
                        break label105;
                     }
                  }

                  var2 = 0;
               }

               if (var2 > 0) {
                  var7 = (Integer)var9;
                  if (var1 != null) {
                     var7 = var1.getPlanNum();
                  }

                  var25 = (CharSequence)this.getString(2131820920, new Object[]{var7});
               } else {
                  var25 = (CharSequence)null;
                  var25 = var8;
               }
            }
         }

         var24.setText(var25);
         ViewKt.clickDelay$default(var12.viewEditClick, (Function1)(new Function1<View, Unit>(var1, this) {
            final EnglishWeeklyReadPlanParam $plan;
            final AddWeekPlanActivity this$0;

            {
               this.$plan = var1;
               this.this$0 = var2;
            }

            public final void invoke(View var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               EnglishWeeklyReadPlanParam var3 = this.$plan;
               if (var3 != null) {
                  AddWeekPlanActivity var2 = this.this$0;
                  Intent var4 = AddEnReadWeekPlanActivity.Companion.getEditJumpIntent((Context)var2, var3, 5);
                  ActivityResultLauncher var5 = var2.startAddEnReadPlanActivityForResult;
                  if (var5 != null) {
                     var5.launch(var4);
                  }
               }

            }
         }), 0, 0, false, 14, (Object)null);
         ViewKt.clickDelay$default((View)var12.clDelete, (Function1)(new Function1<ConstraintLayout, Unit>(this) {
            final AddWeekPlanActivity this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(ConstraintLayout var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               this.this$0.setBookPlan((EnglishWeeklyReadPlanParam)null);
            }
         }), 0, 0, false, 14, (Object)null);
      }

   }

   private final void setReadPlan(WeeklyReadPlanParam var1) {
      int var2;
      Integer var7;
      label243: {
         this.mWeekPlan.setWeeklyReadPlanParam(var1);
         if (var1 != null) {
            var7 = var1.getPlanExamNum();
            if (var7 != null) {
               var2 = var7;
               break label243;
            }
         }

         var2 = 0;
      }

      Object var8 = null;
      long var3 = 0L;
      long var5;
      Long var14;
      if (var2 == 0) {
         label235: {
            if (var1 != null) {
               var14 = var1.getPlanReadTime();
               if (var14 != null) {
                  var5 = var14;
                  break label235;
               }
            }

            var5 = 0L;
         }

         if (var5 == 0L) {
            label229: {
               if (var1 != null) {
                  var7 = var1.getPlanReadNum();
                  if (var7 != null) {
                     var2 = var7;
                     break label229;
                  }
               }

               var2 = 0;
            }

            if (var2 == 0) {
               label223: {
                  if (var1 != null) {
                     var7 = var1.getPlanNoteNum();
                     if (var7 != null) {
                        var2 = var7;
                        break label223;
                     }
                  }

                  var2 = 0;
               }

               if (var2 == 0) {
                  LayoutAddWeekPlanTextwinBinding var11 = this.bindingTextWin;
                  Group var12;
                  if (var11 != null) {
                     var12 = var11.groupAddFirstTwo;
                     if (var12 != null) {
                        ViewKt.visible((View)var12);
                     }
                  }

                  var11 = this.bindingTextWin;
                  if (var11 != null) {
                     var12 = var11.groupAddFirst;
                     if (var12 != null) {
                        ViewKt.gone((View)var12);
                     }
                  }

                  this.mWeekPlan.setWeeklyReadPlanParam((WeeklyReadPlanParam)null);
                  FooterWeekPlanEditBinding var24 = this.bindingRead;
                  if (var24 != null) {
                     WeekPlanEditAdapter var13 = this.adapterFirst;
                     if (var13 != null) {
                        LinearLayout var25 = var24.llRoot;
                        Intrinsics.checkNotNullExpressionValue(var25, "it.llRoot");
                        var13.removeFooterView((View)var25);
                     }
                  }

                  this.bindingRead = null;
                  return;
               }
            }
         }
      }

      LayoutAddWeekPlanTextwinBinding var15 = this.bindingTextWin;
      Group var16;
      if (var15 != null) {
         var16 = var15.groupAddFirstTwo;
         if (var16 != null) {
            ViewKt.gone((View)var16);
         }
      }

      var15 = this.bindingTextWin;
      if (var15 != null) {
         var16 = var15.groupAddFirst;
         if (var16 != null) {
            ViewKt.visible((View)var16);
         }
      }

      FooterWeekPlanEditBinding var9;
      if (this.bindingRead == null) {
         var9 = FooterWeekPlanEditBinding.inflate(LayoutInflater.from((Context)this), (ViewGroup)null, false);
         this.bindingRead = var9;
         if (var9 != null) {
            WeekPlanEditAdapter var18 = this.adapterFirst;
            if (var18 != null) {
               BaseQuickAdapter var19 = (BaseQuickAdapter)var18;
               LinearLayout var17 = var9.llRoot;
               Intrinsics.checkNotNullExpressionValue(var17, "it.llRoot");
               BaseQuickAdapter.addFooterView$default(var19, (View)var17, 0, 0, 6, (Object)null);
            }
         }
      }

      var9 = this.bindingRead;
      if (var9 != null) {
         label211: {
            if (var1 != null) {
               var7 = var1.getPlanExamNum();
               if (var7 != null) {
                  var2 = var7;
                  break label211;
               }
            }

            var2 = 0;
         }

         TextView var10;
         if (var2 == 0) {
            var16 = var9.groupExercises;
            Intrinsics.checkNotNullExpressionValue(var16, "groupExercises");
            ViewKt.gone((View)var16);
         } else {
            var16 = var9.groupExercises;
            Intrinsics.checkNotNullExpressionValue(var16, "groupExercises");
            ViewKt.visible((View)var16);
            var10 = var9.tvExercisesNum;
            if (var1 != null) {
               var7 = var1.getPlanExamNum();
            } else {
               var7 = null;
            }

            var10.setText((CharSequence)this.getString(2131820926, new Object[]{var7}));
         }

         label205: {
            if (var1 != null) {
               var14 = var1.getPlanReadTime();
               if (var14 != null) {
                  var5 = var14;
                  break label205;
               }
            }

            var5 = 0L;
         }

         label249: {
            TextView var22;
            ImageView var23;
            if (var5 == 0L) {
               label197: {
                  if (var1 != null) {
                     var7 = var1.getPlanReadNum();
                     if (var7 != null) {
                        var2 = var7;
                        break label197;
                     }
                  }

                  var2 = 0;
               }

               if (var2 == 0) {
                  label191: {
                     if (var1 != null) {
                        var7 = var1.getPlanNoteNum();
                        if (var7 != null) {
                           var2 = var7;
                           break label191;
                        }
                     }

                     var2 = 0;
                  }

                  if (var2 == 0) {
                     var16 = var9.groupArticle;
                     Intrinsics.checkNotNullExpressionValue(var16, "groupArticle");
                     ViewKt.gone((View)var16);
                     var22 = var9.tvArticleReadNum;
                     Intrinsics.checkNotNullExpressionValue(var22, "tvArticleReadNum");
                     ViewKt.gone((View)var22);
                     var23 = var9.ivArticleReadNum;
                     Intrinsics.checkNotNullExpressionValue(var23, "ivArticleReadNum");
                     ViewKt.gone((View)var23);
                     var22 = var9.tvArticleNoteNum;
                     Intrinsics.checkNotNullExpressionValue(var22, "tvArticleNoteNum");
                     ViewKt.gone((View)var22);
                     var23 = var9.ivArticleNoteNum;
                     Intrinsics.checkNotNullExpressionValue(var23, "ivArticleNoteNum");
                     ViewKt.gone((View)var23);
                     break label249;
                  }
               }
            }

            label186: {
               var16 = var9.groupArticle;
               Intrinsics.checkNotNullExpressionValue(var16, "groupArticle");
               ViewKt.visible((View)var16);
               if (var1 != null) {
                  var14 = var1.getPlanReadTime();
                  if (var14 != null) {
                     var5 = var14;
                     break label186;
                  }
               }

               var5 = 0L;
            }

            String var21;
            label250: {
               if (var5 > 0L) {
                  label178: {
                     if (var1 != null) {
                        var7 = var1.getPlanReadNum();
                        if (var7 != null) {
                           var2 = var7;
                           break label178;
                        }
                     }

                     var2 = 0;
                  }

                  if (var2 > 0) {
                     var5 = var3;
                     if (var1 != null) {
                        var14 = var1.getPlanReadTime();
                        var5 = var3;
                        if (var14 != null) {
                           var5 = var14;
                        }
                     }

                     String var20 = UtilKt.convertSecondsToHoursMinutes(var5);
                     if (var1 != null) {
                        var7 = var1.getPlanReadNum();
                     } else {
                        var7 = null;
                     }

                     var21 = this.getString(2131820919, new Object[]{var20, var7});
                     break label250;
                  }
               }

               label171: {
                  if (var1 != null) {
                     var14 = var1.getPlanReadTime();
                     if (var14 != null) {
                        var5 = var14;
                        break label171;
                     }
                  }

                  var5 = 0L;
               }

               if (var5 > 0L) {
                  var5 = var3;
                  if (var1 != null) {
                     var14 = var1.getPlanReadTime();
                     var5 = var3;
                     if (var14 != null) {
                        var5 = var14;
                     }
                  }

                  var21 = this.getString(2131820918, new Object[]{UtilKt.convertSecondsToHoursMinutes(var5)});
               } else {
                  label165: {
                     if (var1 != null) {
                        var7 = var1.getPlanReadNum();
                        if (var7 != null) {
                           var2 = var7;
                           break label165;
                        }
                     }

                     var2 = 0;
                  }

                  if (var2 > 0) {
                     if (var1 != null) {
                        var7 = var1.getPlanReadNum();
                     } else {
                        var7 = null;
                     }

                     var21 = this.getString(2131820917, new Object[]{var7});
                  } else {
                     var21 = (String)null;
                     var21 = null;
                  }
               }
            }

            if (var21 == null) {
               var22 = var9.tvArticleReadNum;
               Intrinsics.checkNotNullExpressionValue(var22, "tvArticleReadNum");
               ViewKt.gone((View)var22);
               var23 = var9.ivArticleReadNum;
               Intrinsics.checkNotNullExpressionValue(var23, "ivArticleReadNum");
               ViewKt.gone((View)var23);
            } else {
               var9.tvArticleReadNum.setText((CharSequence)var21);
               var22 = var9.tvArticleReadNum;
               Intrinsics.checkNotNullExpressionValue(var22, "tvArticleReadNum");
               ViewKt.visible((View)var22);
               var23 = var9.ivArticleReadNum;
               Intrinsics.checkNotNullExpressionValue(var23, "ivArticleReadNum");
               ViewKt.visible((View)var23);
            }

            label159: {
               if (var1 != null) {
                  var7 = var1.getPlanNoteNum();
                  if (var7 != null) {
                     var2 = var7;
                     break label159;
                  }
               }

               var2 = 0;
            }

            if (var2 == 0) {
               var22 = var9.tvArticleNoteNum;
               Intrinsics.checkNotNullExpressionValue(var22, "tvArticleNoteNum");
               ViewKt.gone((View)var22);
               var23 = var9.ivArticleNoteNum;
               Intrinsics.checkNotNullExpressionValue(var23, "ivArticleNoteNum");
               ViewKt.gone((View)var23);
            } else {
               var22 = var9.tvArticleNoteNum;
               Intrinsics.checkNotNullExpressionValue(var22, "tvArticleNoteNum");
               ViewKt.visible((View)var22);
               var23 = var9.ivArticleNoteNum;
               Intrinsics.checkNotNullExpressionValue(var23, "ivArticleNoteNum");
               ViewKt.visible((View)var23);
               var10 = var9.tvArticleNoteNum;
               var7 = (Integer)var8;
               if (var1 != null) {
                  var7 = var1.getPlanNoteNum();
               }

               var10.setText((CharSequence)this.getString(2131820915, new Object[]{var7}));
            }
         }

         ViewKt.clickDelay$default(var9.viewEditClick, (Function1)(new Function1<View, Unit>(var1, this) {
            final WeeklyReadPlanParam $readPlan;
            final AddWeekPlanActivity this$0;

            {
               this.$readPlan = var1;
               this.this$0 = var2;
            }

            public final void invoke(View var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               WeeklyReadPlanParam var3 = this.$readPlan;
               if (var3 != null) {
                  AddWeekPlanActivity var2 = this.this$0;
                  Intent var4 = AddReadingWeekPlanActivity.Companion.getEditJumpIntent((Context)var2, var3);
                  ActivityResultLauncher var5 = var2.startAddReadingPlanActivityForResult;
                  if (var5 != null) {
                     var5.launch(var4);
                  }
               }

            }
         }), 0, 0, false, 14, (Object)null);
         ViewKt.clickDelay$default((View)var9.clDelete, (Function1)(new Function1<ConstraintLayout, Unit>(this) {
            final AddWeekPlanActivity this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(ConstraintLayout var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               this.this$0.setReadPlan((WeeklyReadPlanParam)null);
            }
         }), 0, 0, false, 14, (Object)null);
      }

   }

   private final void setVisualPlan(EnglishWeeklyReadPlanParam var1) {
      if (var1 != null) {
         this.mVisualPlanParam = var1;
      }

      int var2;
      Integer var7;
      label143: {
         if (var1 != null) {
            var7 = var1.getPlanNum();
            if (var7 != null) {
               var2 = var7;
               break label143;
            }
         }

         var2 = 0;
      }

      Object var10 = null;
      String var8 = null;
      Object var9 = null;
      long var3 = 0L;
      long var5;
      Long var16;
      FooterWeekPlanBookEditBinding var19;
      FrameLayout var20;
      if (var2 == 0) {
         label135: {
            if (var1 != null) {
               var16 = var1.getPlanStudyTime();
               if (var16 != null) {
                  var5 = var16;
                  break label135;
               }
            }

            var5 = 0L;
         }

         if (var5 == 0L) {
            LayoutAddWeekPlanEngBinding var13 = this.bindingEng;
            if (var13 != null) {
               Group var14 = var13.groupAddVisual;
               if (var14 != null) {
                  ViewKt.visible((View)var14);
               }
            }

            this.mVisualPlanParam = null;
            var19 = this.bindingVisual;
            if (var19 != null) {
               WeekPlanEditAdapter var15 = this.adapterSec;
               if (var15 != null) {
                  var20 = var19.llRoot;
                  Intrinsics.checkNotNullExpressionValue(var20, "it.llRoot");
                  var15.removeFooterView((View)var20);
               }
            }

            this.bindingVisual = null;
            return;
         }
      }

      LayoutAddWeekPlanEngBinding var17 = this.bindingEng;
      if (var17 != null) {
         Group var18 = var17.groupAddVisual;
         if (var18 != null) {
            ViewKt.gone((View)var18);
         }
      }

      if (this.bindingVisual == null) {
         var19 = FooterWeekPlanBookEditBinding.inflate(LayoutInflater.from((Context)this), (ViewGroup)null, false);
         this.bindingVisual = var19;
         if (var19 != null) {
            WeekPlanEditAdapter var11 = this.adapterSec;
            if (var11 != null) {
               BaseQuickAdapter var22 = (BaseQuickAdapter)var11;
               var20 = var19.llRoot;
               Intrinsics.checkNotNullExpressionValue(var20, "it.llRoot");
               BaseQuickAdapter.addFooterView$default(var22, (View)var20, 0, 0, 6, (Object)null);
            }
         }

         var19 = this.bindingVisual;
         TextView var21;
         if (var19 != null) {
            var21 = var19.tvResourceNameExercises;
         } else {
            var21 = null;
         }

         if (var21 != null) {
            var21.setText((CharSequence)this.getString(2131820939));
         }
      }

      FooterWeekPlanBookEditBinding var12 = this.bindingVisual;
      if (var12 != null) {
         TextView var23;
         label124: {
            var23 = var12.tvExercisesNum;
            if (var1 != null) {
               var16 = var1.getPlanStudyTime();
               if (var16 != null) {
                  var5 = var16;
                  break label124;
               }
            }

            var5 = 0L;
         }

         CharSequence var24;
         label151: {
            if (var5 > 0L) {
               label116: {
                  if (var1 != null) {
                     var7 = var1.getPlanNum();
                     if (var7 != null) {
                        var2 = var7;
                        break label116;
                     }
                  }

                  var2 = 0;
               }

               if (var2 > 0) {
                  var5 = var3;
                  if (var1 != null) {
                     var16 = var1.getPlanStudyTime();
                     var5 = var3;
                     if (var16 != null) {
                        var5 = var16;
                     }
                  }

                  var8 = UtilKt.convertSecondsToHoursMinutes(var5);
                  var7 = (Integer)var9;
                  if (var1 != null) {
                     var7 = var1.getPlanNum();
                  }

                  var24 = (CharSequence)this.getString(2131820924, new Object[]{var8, var7});
                  break label151;
               }
            }

            label111: {
               if (var1 != null) {
                  var16 = var1.getPlanStudyTime();
                  if (var16 != null) {
                     var5 = var16;
                     break label111;
                  }
               }

               var5 = 0L;
            }

            if (var5 > 0L) {
               var5 = var3;
               if (var1 != null) {
                  var16 = var1.getPlanStudyTime();
                  var5 = var3;
                  if (var16 != null) {
                     var5 = var16;
                  }
               }

               var24 = (CharSequence)this.getString(2131820922, new Object[]{UtilKt.convertSecondsToHoursMinutes(var5)});
            } else {
               label105: {
                  if (var1 != null) {
                     var7 = var1.getPlanNum();
                     if (var7 != null) {
                        var2 = var7;
                        break label105;
                     }
                  }

                  var2 = 0;
               }

               if (var2 > 0) {
                  var7 = (Integer)var10;
                  if (var1 != null) {
                     var7 = var1.getPlanNum();
                  }

                  var24 = (CharSequence)this.getString(2131820921, new Object[]{var7});
               } else {
                  var24 = (CharSequence)null;
                  var24 = var8;
               }
            }
         }

         var23.setText(var24);
         ViewKt.clickDelay$default(var12.viewEditClick, (Function1)(new Function1<View, Unit>(var1, this) {
            final EnglishWeeklyReadPlanParam $plan;
            final AddWeekPlanActivity this$0;

            {
               this.$plan = var1;
               this.this$0 = var2;
            }

            public final void invoke(View var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               EnglishWeeklyReadPlanParam var2 = this.$plan;
               if (var2 != null) {
                  AddWeekPlanActivity var3 = this.this$0;
                  Intent var5 = AddEnReadWeekPlanActivity.Companion.getEditJumpIntent((Context)var3, var2, 4);
                  ActivityResultLauncher var4 = var3.startAddEnReadPlanActivityForResult;
                  if (var4 != null) {
                     var4.launch(var5);
                  }
               }

            }
         }), 0, 0, false, 14, (Object)null);
         ViewKt.clickDelay$default((View)var12.clDelete, (Function1)(new Function1<ConstraintLayout, Unit>(this) {
            final AddWeekPlanActivity this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(ConstraintLayout var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               this.this$0.setVisualPlan((EnglishWeeklyReadPlanParam)null);
            }
         }), 0, 0, false, 14, (Object)null);
      }

   }

   private final void showAdjustDialog(SubjectPlan var1) {
      Context var21 = (Context)this;
      String var6 = var1.getPressCode();
      if (var6 == null) {
         var6 = "";
      }

      String var7 = var1.getPressId();
      if (var7 == null) {
         var7 = "";
      }

      String var8 = var1.getPressName();
      if (var8 == null) {
         var8 = "";
      }

      String var9 = var1.getResourceId();
      if (var9 == null) {
         var9 = "";
      }

      String var10 = var1.getResourceName();
      if (var10 == null) {
         var10 = "";
      }

      List var11 = var1.getModuleInfoVos();
      boolean var3;
      if (var11 != null && ((Collection)var11).isEmpty() ^ true) {
         var3 = true;
      } else {
         var3 = false;
      }

      String var25 = var1.getSprintUnit();
      if (var25 == null) {
         var25 = "";
      }

      String var12 = var1.getModuleCode();
      if (var12 == null) {
         var12 = "";
      }

      String var13 = var1.getSubjectType();
      if (var13 == null) {
         var13 = "";
      }

      String var14 = var1.getUnitId();
      if (var14 == null) {
         var14 = "";
      }

      String var15 = var1.getUnitName();
      if (var15 == null) {
         var15 = "";
      }

      List var16;
      String var17;
      String var18;
      label77: {
         var16 = var1.getModuleInfoVosSel();
         if (var16 != null) {
            Iterable var26 = (Iterable)var16;
            Collection var22 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var26, 10)));

            int var2;
            boolean var4;
            boolean var5;
            String var19;
            String var20;
            ModuleInfoVo var23;
            for(Iterator var27 = var26.iterator(); var27.hasNext(); var22.add(new SubjectModuleBean(var17, var18, var19, var5, false, var4, var20, var2, var23.getMaxNumber(), var23.getMinNumber(), 16, (DefaultConstructorMarker)null))) {
               var23 = (ModuleInfoVo)var27.next();
               var17 = var23.getModuleCode();
               if (var17 == null) {
                  var17 = "";
               }

               var18 = var23.getModuleName();
               if (var18 == null) {
                  var18 = "";
               }

               var19 = var23.getResourceId();
               if (var19 == null) {
                  var19 = "";
               }

               var5 = var23.getSelected();
               var4 = var23.getDisabled();
               var20 = var23.getModulePathCode();
               if (var20 == null) {
                  var20 = "";
               }

               Integer var24 = var23.getPlanArticleNum();
               if (var24 != null) {
                  var2 = var24;
               } else {
                  var2 = 1;
               }
            }

            List var28 = CollectionsKt.toList((Iterable)((List)var22));
            var16 = var28;
            if (var28 != null) {
               break label77;
            }
         }

         var16 = (List)(new ArrayList());
      }

      var17 = "";
      var18 = var1.getUnitPracticeId();
      if (var18 != null) {
         var17 = var18;
      }

      (new PlantContentAdjustDialog(var21, new SubjectWeekBean(var6, var7, var8, var9, var10, var3, var25, var12, var13, var14, var15, false, false, var16, var17, 6144, (DefaultConstructorMarker)null))).setOnConfirmListener((Function1)(new Function1<SubjectWeekBean, Unit>(this, var1) {
         final SubjectPlan $sp;
         final AddWeekPlanActivity this$0;

         {
            this.this$0 = var1;
            this.$sp = var2;
         }

         public final void invoke(SubjectWeekBean var1) {
            Intrinsics.checkNotNullParameter(var1, "swb");
            Iterable var4 = (Iterable)var1.getModuleList();
            Collection var3 = (Collection)(new ArrayList());
            Iterator var5 = var4.iterator();

            while(var5.hasNext()) {
               Object var13 = var5.next();
               if (((SubjectModuleBean)var13).getSelected()) {
                  var3.add(var13);
               }
            }

            var4 = (Iterable)((List)var3);
            var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
            var5 = var4.iterator();

            while(var5.hasNext()) {
               SubjectModuleBean var14 = (SubjectModuleBean)var5.next();
               var3.add(new ModuleInfoVo(var14.getResourceId(), var14.getModuleCode(), var14.getModuleName(), var14.getModulePathCode(), false, false, var14.getTempUserEditNum(), 0, 0, 432, (DefaultConstructorMarker)null));
            }

            List var16 = (List)var3;
            List var12;
            if (var16.isEmpty()) {
               WeekPlanEditAdapter var11 = this.this$0.currentAdapter;
               if (var11 != null) {
                  var12 = var11.getData();
                  if (var12 != null) {
                     var12.remove(this.$sp);
                  }
               }
            } else {
               var12 = this.$sp.getModuleInfoVos();
               if (var12 != null) {
                  var12.clear();
               }

               var12 = this.$sp.getModuleInfoVos();
               if (var12 != null) {
                  var12.addAll((Collection)var16);
               }
            }

            var12 = this.$sp.getModuleInfoVosSel();
            if (var12 != null) {
               Iterator var7 = ((Iterable)var12).iterator();

               label83:
               while(true) {
                  ModuleInfoVo var6;
                  Iterable var8;
                  Object var15;
                  do {
                     do {
                        if (!var7.hasNext()) {
                           break label83;
                        }

                        var6 = (ModuleInfoVo)var7.next();
                        var8 = (Iterable)var16;
                        Iterator var9 = var8.iterator();

                        boolean var2;
                        do {
                           var2 = var9.hasNext();
                           var4 = null;
                           if (!var2) {
                              var15 = null;
                              break;
                           }

                           var15 = var9.next();
                        } while(!Intrinsics.areEqual(((ModuleInfoVo)var15).getModuleCode(), var6.getModuleCode()));

                        if (var15 != null) {
                           var2 = true;
                        } else {
                           var2 = false;
                        }

                        var6.setSelected(var2);
                     } while(!Intrinsics.areEqual(var6.getModuleCode(), "5"));
                  } while(!Intrinsics.areEqual(var1.getSubjectType(), "24"));

                  Iterator var20 = var8.iterator();

                  do {
                     var15 = var4;
                     if (!var20.hasNext()) {
                        break;
                     }

                     var15 = var20.next();
                  } while(!Intrinsics.areEqual(((ModuleInfoVo)var15).getModuleCode(), var6.getModuleCode()));

                  Integer var19;
                  label80: {
                     ModuleInfoVo var18 = (ModuleInfoVo)var15;
                     if (var18 != null) {
                        Integer var17 = var18.getPlanArticleNum();
                        var19 = var17;
                        if (var17 != null) {
                           break label80;
                        }
                     }

                     var19 = 1;
                  }

                  var6.setPlanArticleNum(var19);
               }
            }

            WeekPlanEditAdapter var10 = this.this$0.currentAdapter;
            if (var10 != null) {
               var10.notifyDataSetChanged();
            }

         }
      })).show();
   }

   private final void showDateSelectionDialog() {
      TimeSelectorDialog var1;
      if (this.mTimeSelectorDialog == null) {
         var1 = new TimeSelectorDialog((Context)this);
         this.mTimeSelectorDialog = var1;
         var1.setConfirmListener((Function2)(new Function2<TimeSelectorDialog.DayBean, TimeSelectorDialog.DayBean, Unit>(this) {
            final AddWeekPlanActivity this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(TimeSelectorDialog.DayBean var1, TimeSelectorDialog.DayBean var2) {
               Intrinsics.checkNotNullParameter(var1, "s");
               Intrinsics.checkNotNullParameter(var2, "e");
               Group var3 = ((ActivityAddWeekPlanBinding)this.this$0.getBinding()).groupDate;
               Intrinsics.checkNotNullExpressionValue(var3, "binding.groupDate");
               ViewKt.visible((View)var3);
               var3 = ((ActivityAddWeekPlanBinding)this.this$0.getBinding()).groupDateSelect;
               Intrinsics.checkNotNullExpressionValue(var3, "binding.groupDateSelect");
               ViewKt.gone((View)var3);
               ((ActivityAddWeekPlanBinding)this.this$0.getBinding()).tvPlanDateStart.setText((CharSequence)this.this$0.getString(2131820882, new Object[]{var1.getMonth() + 1, var1.getDay()}));
               ((ActivityAddWeekPlanBinding)this.this$0.getBinding()).tvPlanDateEnd.setText((CharSequence)this.this$0.getString(2131820882, new Object[]{var2.getMonth() + 1, var2.getDay()}));
               Calendar var5 = Calendar.getInstance();
               var5.set(var1.getYear(), var1.getMonth(), var1.getDay(), 0, 0, 0);
               Calendar var4 = Calendar.getInstance();
               var4.set(var2.getYear(), var2.getMonth(), var2.getDay(), 23, 59, 59);
               this.this$0.mWeekPlan.setStartTime(DateUtil.INSTANCE.format(var5.getTimeInMillis(), "yyyy-MM-dd HH:mm:ss"));
               this.this$0.mWeekPlan.setEndTime(DateUtil.INSTANCE.format(var4.getTimeInMillis(), "yyyy-MM-dd HH:mm:ss"));
            }
         }));
      }

      Calendar var7 = Calendar.getInstance();
      SimpleDateFormat var8 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
      TimeSelectorDialog var6 = this.mTimeSelectorDialog;
      String var4 = "";
      String var2;
      String var19;
      TimeSelectorDialog.DayBean var20;
      TimeSelectorDialog.DayBean var23;
      if (var6 != null) {
         List var17 = this.mCurrentLockedDates;
         if (var17 == null) {
            var17 = CollectionsKt.emptyList();
         } else {
            Iterable var18 = (Iterable)var17;
            Collection var9 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var18, 10)));

            TimeSelectorDialog.DayBean var3;
            for(Iterator var10 = var18.iterator(); var10.hasNext(); var9.add(new TimeSelectorDialog.PlanDuration(var20, var3))) {
               LockedDate var5 = (LockedDate)var10.next();
               var3 = null;

               ParseException var10000;
               boolean var10001;
               ParseException var22;
               label111: {
                  label110: {
                     label124: {
                        try {
                           var2 = var5.getStartTime();
                        } catch (ParseException var16) {
                           var10000 = var16;
                           var10001 = false;
                           break label124;
                        }

                        var19 = var2;
                        if (var2 == null) {
                           var19 = "";
                        }

                        Date var21;
                        try {
                           var21 = var8.parse(var19);
                        } catch (ParseException var15) {
                           var10000 = var15;
                           var10001 = false;
                           break label124;
                        }

                        if (var21 == null) {
                           break label110;
                        }

                        try {
                           Intrinsics.checkNotNullExpressionValue(var21, "parse(lockedDate.startTime ?: \"\")");
                           var7.setTime(var21);
                           Intrinsics.checkNotNullExpressionValue(var7, "calendar");
                           var23 = TimeSelectorDialogKt.toDayBean(var7);
                           break label111;
                        } catch (ParseException var14) {
                           var10000 = var14;
                           var10001 = false;
                        }
                     }

                     var22 = var10000;
                     var22.printStackTrace();
                     var23 = (TimeSelectorDialog.DayBean)null;
                  }

                  var23 = null;
               }

               var20 = var23;
               if (var23 == null) {
                  var20 = new TimeSelectorDialog.DayBean(0, 0, 0);
               }

               label92: {
                  label129: {
                     String var26;
                     try {
                        var26 = var5.getEndTime();
                     } catch (ParseException var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label129;
                     }

                     var19 = var26;
                     if (var26 == null) {
                        var19 = "";
                     }

                     Date var27;
                     try {
                        var27 = var8.parse(var19);
                     } catch (ParseException var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label129;
                     }

                     var23 = var3;
                     if (var27 == null) {
                        break label92;
                     }

                     try {
                        Intrinsics.checkNotNullExpressionValue(var27, "parse(lockedDate.endTime ?: \"\")");
                        var7.setTime(var27);
                        Intrinsics.checkNotNullExpressionValue(var7, "calendar");
                        var23 = TimeSelectorDialogKt.toDayBean(var7);
                        break label92;
                     } catch (ParseException var11) {
                        var10000 = var11;
                        var10001 = false;
                     }
                  }

                  var22 = var10000;
                  var22.printStackTrace();
                  var23 = (TimeSelectorDialog.DayBean)null;
                  var23 = var3;
               }

               var3 = var23;
               if (var23 == null) {
                  var3 = new TimeSelectorDialog.DayBean(0, 0, 0);
               }
            }

            var17 = (List)var9;
         }

         var6.setPlanList(var17);
      }

      if (this.mPlanId != 0L) {
         Calendar var28 = Calendar.getInstance();
         DateUtil var24 = DateUtil.INSTANCE;
         var2 = this.mWeekPlan.getStartTime();
         var19 = var2;
         if (var2 == null) {
            var19 = "";
         }

         var28.setTime(var24.getDateByFormat(var19, "yyyy-MM-dd HH:mm:ss"));
         Intrinsics.checkNotNullExpressionValue(var28, "getInstance().apply {\n  …MAT_YMDHMS)\n            }");
         var20 = TimeSelectorDialogKt.toDayBean(var28);
         var28 = Calendar.getInstance();
         var24 = DateUtil.INSTANCE;
         var19 = this.mWeekPlan.getEndTime();
         if (var19 == null) {
            var19 = var4;
         }

         var28.setTime(var24.getDateByFormat(var19, "yyyy-MM-dd HH:mm:ss"));
         Intrinsics.checkNotNullExpressionValue(var28, "getInstance()\n          …  )\n                    }");
         var23 = TimeSelectorDialogKt.toDayBean(var28);
         TimeSelectorDialog var25 = this.mTimeSelectorDialog;
         if (var25 != null) {
            var25.setCurrentPlanTime(var20, var23);
         }
      }

      var1 = this.mTimeSelectorDialog;
      if (var1 != null) {
         DialogExtKt.fullScreenShow((Dialog)var1);
      }

   }

   private final void updateNoteRemindStatus() {
      ActivityAddWeekPlanBinding var2 = (ActivityAddWeekPlanBinding)this.getBinding();
      Drawable var1;
      if (Intrinsics.areEqual(var2.tvNoteRemind.getTag(), this.STATUS_CLOSE)) {
         var2.tvNoteRemind.setTag(this.STATUS_OPEN);
         this.mWeekPlan.setRemind(1);
         var1 = AppCompatResources.getDrawable((Context)this, 2131624101);
      } else {
         var2.tvNoteRemind.setTag(this.STATUS_CLOSE);
         this.mWeekPlan.setRemind(0);
         var1 = AppCompatResources.getDrawable((Context)this, 2131624100);
      }

      var2.tvNoteRemind.setCompoundDrawablesWithIntrinsicBounds(AppCompatResources.getDrawable((Context)this, 2131624098), (Drawable)null, var1, (Drawable)null);
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public final void dismissPlanContentSelectFragment(List<SubjectPlan> var1) {
      if (var1 != null) {
         UtilKt.addLottieGuideView$default((Activity)this, (String)this.guideJsonList.get(0), (String)null, (Function0)null, (Function0)null, 0.0F, false, 0, false, 254, (Object)null);
         WeekPlanEditAdapter var2;
         WeekPlanEditAdapter var3;
         List var5;
         if (this.selectFirst) {
            var2 = this.adapterFirst;
            if (var2 != null) {
               var5 = var2.getData();
               if (var5 != null) {
                  var5.clear();
               }
            }

            var2 = this.adapterFirst;
            if (var2 != null) {
               var5 = var2.getData();
               if (var5 != null) {
                  var5.addAll((Collection)var1);
               }
            }

            var3 = this.adapterFirst;
            if (var3 != null) {
               var3.notifyDataSetChanged();
            }
         } else {
            var2 = this.adapterSec;
            if (var2 != null) {
               var5 = var2.getData();
               if (var5 != null) {
                  var5.clear();
               }
            }

            var2 = this.adapterSec;
            if (var2 != null) {
               var5 = var2.getData();
               if (var5 != null) {
                  var5.addAll((Collection)var1);
               }
            }

            var3 = this.adapterSec;
            if (var3 != null) {
               var3.notifyDataSetChanged();
            }
         }
      }

      Fragment var4 = this.getSupportFragmentManager().findFragmentByTag("PlanContentSelectFragment");
      if (var4 != null) {
         this.getSupportFragmentManager().beginTransaction().setTransition(4097).setCustomAnimations(2130772022, 2130772023).remove(var4).commit();
      }

   }

   public int getLayoutId() {
      return 2131492898;
   }

   public void initData() {
      this.getViewModelWeek().getPopWindow(6);
      this.startAddReadingPlanActivityForResult = this.registerForActivityResult((ActivityResultContract)(new ActivityResultContracts.StartActivityForResult()), new AddWeekPlanActivity$$ExternalSyntheticLambda2(this));
      this.startAddEnReadPlanActivityForResult = this.registerForActivityResult((ActivityResultContract)(new ActivityResultContracts.StartActivityForResult()), new AddWeekPlanActivity$$ExternalSyntheticLambda1(this));
      long var2 = this.getIntent().getLongExtra("intent_plan_id", 0L);
      this.mPlanId = var2;
      if (needRequestData && var2 != 0L) {
         this.getViewModelWeek().getDailyPlan(this.mPlanId);
      } else {
         if (var2 == 0L) {
            this.getViewModel().getWeeklyPlanAuthority();
         } else {
            List var8 = (List)(new ArrayList());
            SubjectPlanRecent var9 = (SubjectPlanRecent)this.getIntent().getSerializableExtra("intent_subject_plan_recent");
            int var16;
            String var26;
            if (var9 != null) {
               Boolean var5 = var9.getAllowModifyDate();
               boolean var4;
               if (var5 != null) {
                  var4 = var5;
               } else {
                  var4 = true;
               }

               this.allowModifyDate = var4;
               this.mEditSubjectType = var9.getSubjectType();
               this.mEditSubjectName = var9.getSubjectName();
               List var17 = var9.getResourcePlans();
               boolean var1;
               if (var17 != null && ((Collection)var17).isEmpty() ^ true) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (var1) {
                  this.mWeekPlan.setSubjectPlanId(var9.getUserSubjectPlanId());
                  this.mIsEdit = true;
                  var17 = var9.getResourcePlans();
                  SubjectPlan var6;
                  if (var17 != null) {
                     for(Iterator var18 = ((Iterable)var17).iterator(); var18.hasNext(); var8.add(var6)) {
                        ResourcePlanRecent var7 = (ResourcePlanRecent)var18.next();
                        var6 = new SubjectPlan((String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (List)null, (List)null, (Long)null, (String)null, 16383, (DefaultConstructorMarker)null);
                        var6.setPressId(var7.getPressId());
                        var6.setPressName(var7.getPressName());
                        var6.setPressCode(var7.getPressCode());
                        var6.setUnitId(var7.getUnitId());
                        var6.setUnitName(var7.getUnitName());
                        var6.setSprintUnit(var7.getSprintUnit());
                        var6.setResourceId(var7.getResourceId());
                        var6.setModuleCode(var7.getModuleCode());
                        var6.setResourceName(var7.getResourceName());
                        var6.setSubjectType(var7.getSubjectType());
                        var6.setUserResourcePlanId(var7.getUserResourcePlanId());
                        var6.setUnitPracticeId(var7.getUnitPracticeId());
                        var6.setModuleInfoVos((List)(new ArrayList()));
                        List var24 = var7.getModuleInfos();
                        if (var24 != null) {
                           Iterator var10 = ((Iterable)var24).iterator();

                           while(var10.hasNext()) {
                              ModuleInfoRecent var15 = (ModuleInfoRecent)var10.next();
                              List var11 = var6.getModuleInfoVos();
                              if (var11 != null) {
                                 String var12 = var15.getResourceId();
                                 String var13 = var15.getModuleCode();
                                 var26 = var15.getModuleName();
                                 String var14 = var15.getModulePathCode();
                                 Integer var50 = var15.getPlanArticleNum();
                                 if (var50 != null) {
                                    var16 = var50;
                                 } else {
                                    var16 = 1;
                                 }

                                 var11.add(new ModuleInfoVo(var12, var13, var26, var14, false, false, var16, 0, 0, 432, (DefaultConstructorMarker)null));
                              }
                           }
                        }
                     }
                  }
               }
            }

            this.mWeekPlan.setPlanId(this.mPlanId);
            this.mWeekPlan.setStartTime(this.getIntent().getStringExtra("intent_start_time"));
            this.mWeekPlan.setEndTime(this.getIntent().getStringExtra("intent_end_time"));
            TextView var19 = ((ActivityAddWeekPlanBinding)this.getBinding()).tvNoteRemind;
            String var20;
            if (this.getIntent().getIntExtra("intent_remind_status", 0) == 1) {
               var20 = this.STATUS_CLOSE;
            } else {
               var20 = this.STATUS_OPEN;
            }

            var19.setTag(var20);
            Group var23 = ((ActivityAddWeekPlanBinding)this.getBinding()).groupDate;
            Intrinsics.checkNotNullExpressionValue(var23, "binding.groupDate");
            ViewKt.visible((View)var23);
            var23 = ((ActivityAddWeekPlanBinding)this.getBinding()).groupDateSelect;
            Intrinsics.checkNotNullExpressionValue(var23, "binding.groupDateSelect");
            ViewKt.gone((View)var23);
            Calendar var38 = Calendar.getInstance();
            DateUtil var43 = DateUtil.INSTANCE;
            var26 = this.mWeekPlan.getStartTime();
            String var21 = "";
            var20 = var26;
            if (var26 == null) {
               var20 = "";
            }

            var38.setTime(var43.getDateByFormat(var20, "yyyy-MM-dd HH:mm:ss"));
            Calendar var27 = Calendar.getInstance();
            var43 = DateUtil.INSTANCE;
            var20 = this.mWeekPlan.getEndTime();
            if (var20 == null) {
               var20 = var21;
            }

            var27.setTime(var43.getDateByFormat(var20, "yyyy-MM-dd HH:mm:ss"));
            ((ActivityAddWeekPlanBinding)this.getBinding()).tvPlanDateStart.setText((CharSequence)this.getString(2131820882, new Object[]{var38.get(2) + 1, var38.get(5)}));
            ((ActivityAddWeekPlanBinding)this.getBinding()).tvPlanDateEnd.setText((CharSequence)this.getString(2131820882, new Object[]{var27.get(2) + 1, var27.get(5)}));
            this.updateNoteRemindStatus();
            this.generatePlanView(this.mEditSubjectType, this.mEditSubjectName);
            WeekPlanEditAdapter var35 = this.adapterFirst;
            if (var35 != null) {
               var35.addMoreData(var8);
            }

            var35 = this.adapterSec;
            if (var35 != null) {
               var35.addMoreData(var8);
            }

            Long var25;
            Integer var33;
            Integer var42;
            if (var9 != null) {
               ReadPlan var28 = var9.getReadPlan();
               if (var28 != null) {
                  this.mIsEdit = true;
                  ExercisePlan var41 = var28.getExercisePlan();
                  if (var41 != null) {
                     var42 = var41.getPlanExamNum();
                  } else {
                     var42 = null;
                  }

                  ArticlePlan var22 = var28.getArticlePlan();
                  if (var22 != null) {
                     var25 = var22.getPlanReadTime();
                  } else {
                     var25 = null;
                  }

                  ArticlePlan var31 = var28.getArticlePlan();
                  if (var31 != null) {
                     var33 = var31.getPlanReadNum();
                  } else {
                     var33 = null;
                  }

                  ArticlePlan var32 = var28.getArticlePlan();
                  Integer var34;
                  if (var32 != null) {
                     var34 = var32.getPlanNoteNum();
                  } else {
                     var34 = null;
                  }

                  this.setReadPlan(new WeeklyReadPlanParam(var42, var25, var33, var34, (String)null, 16, (DefaultConstructorMarker)null));
               }
            }

            if (var9 != null) {
               EngBookPlan var29 = var9.getEngBookPlan();
               if (var29 != null) {
                  this.mIsEdit = true;
                  UserEngBookPlan var45 = var29.getUserEngBookPlan();
                  if (var45 != null) {
                     var42 = var45.getPlanNum();
                  } else {
                     var42 = null;
                  }

                  UserEngBookPlan var30 = var29.getUserEngBookPlan();
                  if (var30 != null) {
                     var25 = var30.getPlanStudyTime();
                  } else {
                     var25 = null;
                  }

                  this.setBookPlan(new EnglishWeeklyReadPlanParam(var42, var25, 5, "105"));
               }
            }

            if (var9 != null) {
               EngVideoPlan var36 = var9.getEngVideoPlan();
               if (var36 != null) {
                  this.mIsEdit = true;
                  UserEngVideoPlan var48 = var36.getUserVideoPlan();
                  if (var48 != null) {
                     var42 = var48.getPlanNum();
                  } else {
                     var42 = null;
                  }

                  UserEngVideoPlan var39 = var36.getUserVideoPlan();
                  if (var39 != null) {
                     var25 = var39.getPlanStudyTime();
                  } else {
                     var25 = null;
                  }

                  this.setVisualPlan(new EnglishWeeklyReadPlanParam(var42, var25, 4, "105"));
               }
            }

            ImageView var49;
            if (this.mIsEdit) {
               ((ActivityAddWeekPlanBinding)this.getBinding()).tvTitle.setText((CharSequence)this.getString(2131821440));
               if (this.getIntent().getIntExtra("intent_have_comment_status", 0) == 1) {
                  var49 = ((ActivityAddWeekPlanBinding)this.getBinding()).ivComment;
                  Intrinsics.checkNotNullExpressionValue(var49, "binding.ivComment");
                  ViewKt.visible((View)var49);
                  this.addGuideView();
               } else {
                  var49 = ((ActivityAddWeekPlanBinding)this.getBinding()).ivComment;
                  Intrinsics.checkNotNullExpressionValue(var49, "binding.ivComment");
                  ViewKt.gone((View)var49);
               }
            } else {
               var49 = ((ActivityAddWeekPlanBinding)this.getBinding()).ivComment;
               Intrinsics.checkNotNullExpressionValue(var49, "binding.ivComment");
               ViewKt.gone((View)var49);
               Context var44 = (Context)this;
               LayoutAddWeekPlanEngBinding var51 = LayoutAddWeekPlanEngBinding.inflate(LayoutInflater.from(var44), (ViewGroup)null, false);
               Intrinsics.checkNotNullExpressionValue(var51, "inflate(LayoutInflater.f…anActivity), null, false)");
               var51.tvSubjectNameSec.setText((CharSequence)this.getIntent().getStringExtra("intent_subject_name"));
               ImageView var37 = var51.ivSubjectSec;
               var33 = this.mEditSubjectType;
               if (var33 != null && var33 == 24) {
                  var16 = 2131624019;
               } else {
                  var16 = 2131624017;
               }

               var37.setImageResource(var16);
               TextView var40 = var51.tvSubjectProgressSec;
               Intrinsics.checkNotNullExpressionValue(var40, "bindingEng.tvSubjectProgressSec");
               ViewKt.visible((View)var40);
               var51.layerSec.setBackgroundColor(ContextCompat.getColor(var44, 2131100117));
               Group var46 = var51.groupSecNoTitle;
               Intrinsics.checkNotNullExpressionValue(var46, "bindingEng.groupSecNoTitle");
               ViewKt.gone((View)var46);
               var46 = var51.groupAddBook;
               Intrinsics.checkNotNullExpressionValue(var46, "bindingEng.groupAddBook");
               ViewKt.gone((View)var46);
               var46 = var51.groupAddVisual;
               Intrinsics.checkNotNullExpressionValue(var46, "bindingEng.groupAddVisual");
               ViewKt.gone((View)var46);
               View var47 = var51.viewBottomSpace;
               Intrinsics.checkNotNullExpressionValue(var47, "bindingEng.viewBottomSpace");
               ViewKt.gone(var47);
               ((ActivityAddWeekPlanBinding)this.getBinding()).llPlanContent.addView(var51.getRoot());
            }
         }

      }
   }

   public void initObserve() {
      LiveData var2 = this.getViewModelWeek().getPopWindowResult();
      LifecycleOwner var1 = (LifecycleOwner)this;
      var2.observe(var1, new AddWeekPlanActivity$$ExternalSyntheticLambda3((Function1)(new Function1<Pair<? extends Integer, ? extends Boolean>, Unit>(this) {
         final AddWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Pair<Integer, Boolean> var1) {
            Group var7;
            if ((Boolean)var1.getSecond()) {
               Intent var6 = this.this$0.getIntent();
               boolean var2 = false;
               if (var6.getBooleanExtra("intent_plan_status", false)) {
                  var7 = ((ActivityAddWeekPlanBinding)this.this$0.getBinding()).groupPlanAlert;
                  Intrinsics.checkNotNullExpressionValue(var7, "binding.groupPlanAlert");
                  ViewKt.visible((View)var7);
                  TextView var3 = ((ActivityAddWeekPlanBinding)this.this$0.getBinding()).tvPlanAlert;
                  Resources var4 = this.this$0.getResources();
                  Integer var8 = 2131821431;
                  AddWeekPlanActivity var5 = this.this$0;
                  ((Number)var8).intValue();
                  if (var5.mPlanId == 0L) {
                     var2 = true;
                  }

                  if (!var2) {
                     var8 = null;
                  }

                  int var9;
                  if (var8 != null) {
                     var9 = var8;
                  } else {
                     var9 = 2131821432;
                  }

                  var3.setText((CharSequence)var4.getString(var9));
                  return;
               }
            }

            var7 = ((ActivityAddWeekPlanBinding)this.this$0.getBinding()).groupPlanAlert;
            Intrinsics.checkNotNullExpressionValue(var7, "binding.groupPlanAlert");
            ViewKt.gone((View)var7);
         }
      })));
      BaseViewModel var3 = (BaseViewModel)this.getViewModelWeek();
      if (var3.getMData().get("recent_week_plan") != null) {
         var3.getMData().remove("recent_week_plan");
      }

      MutableLiveData var4 = new MutableLiveData();
      ((Map)var3.getMData()).put("recent_week_plan", var4);
      var4.observe(var1, new AddWeekPlanActivity$$ExternalSyntheticLambda7((Function1)(new Function1<Result<? extends WeekPlanRecent>, Unit>(this) {
         final AddWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<WeekPlanRecent> var1) {
            if (var1 instanceof Result.Success) {
               Result.Success var6 = (Result.Success)var1;
               WeekPlanRecent var10 = (WeekPlanRecent)var6.getData();
               boolean var3 = false;
               TextView var5;
               String var16;
               Integer var17;
               if (var10 != null) {
                  List var11 = var10.getSubjectPlans();
                  if (var11 != null) {
                     Iterable var12 = (Iterable)var11;
                     AddWeekPlanActivity var7 = this.this$0;
                     Iterator var9 = var12.iterator();

                     SubjectPlanRecent var8;
                     Object var13;
                     do {
                        boolean var4 = var9.hasNext();
                        var5 = null;
                        if (!var4) {
                           var13 = null;
                           break;
                        }

                        var13 = var9.next();
                        var8 = (SubjectPlanRecent)var13;
                     } while(!Intrinsics.areEqual(var7.getIntent().getStringExtra("intent_subject_type"), String.valueOf(var8.getSubjectType())));

                     SubjectPlanRecent var14 = (SubjectPlanRecent)var13;
                     if (var14 != null) {
                        var7 = this.this$0;
                        Intent var18 = var7.getIntent();
                        var18.putExtra("intent_subject_plan_recent", (Serializable)var14);
                        var10 = (WeekPlanRecent)var6.getData();
                        Long var15;
                        if (var10 != null) {
                           var15 = var10.getPlanId();
                        } else {
                           var15 = null;
                        }

                        var18.putExtra("intent_plan_id", (Serializable)var15);
                        var10 = (WeekPlanRecent)var6.getData();
                        if (var10 != null) {
                           var16 = var10.getStartTime();
                        } else {
                           var16 = null;
                        }

                        var18.putExtra("intent_start_time", var16);
                        var10 = (WeekPlanRecent)var6.getData();
                        if (var10 != null) {
                           var16 = var10.getEndTime();
                        } else {
                           var16 = null;
                        }

                        var18.putExtra("intent_end_time", var16);
                        var10 = (WeekPlanRecent)var6.getData();
                        if (var10 != null) {
                           var17 = var10.getUnreadComment();
                        } else {
                           var17 = null;
                        }

                        var18.putExtra("intent_unread_comment_status", (Serializable)var17);
                        WeekPlanRecent var19 = (WeekPlanRecent)var6.getData();
                        var17 = var5;
                        if (var19 != null) {
                           var17 = var19.getHaveComment();
                        }

                        var18.putExtra("intent_have_comment_status", (Serializable)var17);
                        Companion var20 = AddWeekPlanActivity.Companion;
                        AddWeekPlanActivity.needRequestData = false;
                        var7.initData();
                     }
                  }
               }

               var5 = ((ActivityAddWeekPlanBinding)this.this$0.getBinding()).tvNoteRemind;
               var10 = (WeekPlanRecent)var6.getData();
               boolean var2 = var3;
               if (var10 != null) {
                  var17 = var10.getRemind();
                  if (var17 == null) {
                     var2 = var3;
                  } else {
                     var2 = var3;
                     if (var17 == 1) {
                        var2 = true;
                     }
                  }
               }

               if (var2) {
                  var16 = this.this$0.STATUS_CLOSE;
               } else {
                  var16 = this.this$0.STATUS_OPEN;
               }

               var5.setTag(var16);
            } else {
               this.this$0.finish();
            }

         }
      })));
      this.getViewModel().saveOrUpdateWeeklyPlanResult().observe(var1, new AddWeekPlanActivity$$ExternalSyntheticLambda5((Function1)(new Function1<Result<? extends String>, Unit>(this) {
         final AddWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<String> var1) {
            if (var1 instanceof Result.Success) {
               if (this.this$0.mIsEdit) {
                  AddWeekPlanActivity var2 = this.this$0;
                  UIExtsKt.toast$default((Activity)var2, var2.getString(2131820973), 0, 2, (Object)null);
               }

               Intent var3 = new Intent((Context)this.this$0, PlanHomeActivity.class);
               var3.putExtra("intent_plan_type", "plan_week");
               var3.putExtra("intent_show_create_finish", this.this$0.mIsEdit ^ true);
               var3.putExtra("plan_id", (String)((Result.Success)var1).getData());
               var3.setFlags(67108864);
               this.this$0.startActivity(var3);
               this.this$0.finish();
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)this.this$0, ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
      this.getViewModel().listLockedDatesResult().observe(var1, new AddWeekPlanActivity$$ExternalSyntheticLambda8((Function1)(new Function1<Result<? extends LockedDatesBean>, Unit>(this) {
         final AddWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<LockedDatesBean> var1) {
            boolean var2 = var1 instanceof Result.Success;
            Object var3 = null;
            if (var2) {
               AddWeekPlanActivity var4 = this.this$0;
               LockedDatesBean var5 = (LockedDatesBean)((Result.Success)var1).getData();
               List var6 = (List)var3;
               if (var5 != null) {
                  var6 = var5.getLockedDates();
               }

               var4.mCurrentLockedDates = var6;
               this.this$0.showDateSelectionDialog();
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)this.this$0, ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
      this.getViewModel().getWeeklyPlanAuthorityResult().observe(var1, new AddWeekPlanActivity$$ExternalSyntheticLambda4((Function1)(new Function1<Result<? extends WeeklyPlanAuthorityBean>, Unit>(this) {
         final AddWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<WeeklyPlanAuthorityBean> var1) {
            boolean var3 = var1 instanceof Result.Success;
            WeekPlanProductInfoVo var5 = null;
            boolean var4 = false;
            Boolean var6 = false;
            if (var3) {
               WeeklyPlanAuthorityBean var11 = (WeeklyPlanAuthorityBean)((Result.Success)var1).getData();
               if (var11 != null) {
                  AddWeekPlanActivity var7 = this.this$0;
                  List var12 = var11.getWeekPlanProductInfoVo();
                  if (var12 == null) {
                     var12 = null;
                  } else {
                     Iterable var8 = (Iterable)var12;
                     Collection var13 = (Collection)(new ArrayList());
                     Iterator var15 = var8.iterator();

                     while(true) {
                        if (!var15.hasNext()) {
                           var12 = (List)var13;
                           break;
                        }

                        Object var9 = var15.next();
                        WeekPlanProductInfoVo var10 = (WeekPlanProductInfoVo)var9;
                        boolean var2;
                        if (Intrinsics.areEqual(var10.getExpired(), var6) && Intrinsics.areEqual(var10.getAllowShow(), true)) {
                           var2 = true;
                        } else {
                           var2 = false;
                        }

                        if (var2) {
                           var13.add(var9);
                        }
                     }
                  }

                  if (var12 != null) {
                     var5 = (WeekPlanProductInfoVo)CollectionsKt.getOrNull(var12, 0);
                  }

                  if (var5 != null) {
                     var3 = Intrinsics.areEqual(var5.getExpired(), var6);
                  } else {
                     var3 = false;
                  }

                  if (!var3) {
                     UIExtsKt.toast((Activity)var7, 2131820856);
                     var7.finish();
                     return;
                  }

                  var7.generatePlanView(var5.getSubjectType(), var5.getSubjectName());
                  WeekPlanProductInfoVo var14 = (WeekPlanProductInfoVo)CollectionsKt.getOrNull(var12, 1);
                  var3 = var4;
                  if (var14 != null) {
                     var3 = Intrinsics.areEqual(var14.getExpired(), var6);
                  }

                  if (var3) {
                     var7.generatePlanView(var14.getSubjectType(), var14.getSubjectName());
                  }
               }
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)this.this$0, ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
      this.getViewModel().getResourceModuleResult().observe(var1, new AddWeekPlanActivity$$ExternalSyntheticLambda6((Function1)(new Function1<Result<? extends ResourceModule>, Unit>(this) {
         final AddWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<ResourceModule> var1) {
            if (var1 instanceof Result.Success) {
               SubjectPlan var2 = this.this$0.currentSubjectPlan;
               if (var2 != null) {
                  var2.setModuleInfoVosSel((List)(new ArrayList()));
               }

               ResourceModule var6 = (ResourceModule)((Result.Success)var1).getData();
               List var7;
               if (var6 != null) {
                  var7 = var6.getModuleList();
                  if (var7 != null) {
                     var2 = this.this$0.currentSubjectPlan;
                     if (var2 != null) {
                        List var9 = var2.getModuleInfoVosSel();
                        if (var9 != null) {
                           var9.addAll((Collection)var7);
                        }
                     }
                  }
               }

               SubjectPlan var8 = this.this$0.currentSubjectPlan;
               if (var8 != null) {
                  var7 = var8.getModuleInfoVosSel();
                  if (var7 != null) {
                     Iterable var10 = (Iterable)var7;
                     AddWeekPlanActivity var3 = this.this$0;
                     Iterator var4 = var10.iterator();

                     label75:
                     while(true) {
                        ModuleInfoVo var5;
                        String var12;
                        do {
                           do {
                              if (!var4.hasNext()) {
                                 break label75;
                              }

                              var5 = (ModuleInfoVo)var4.next();
                           } while(!Intrinsics.areEqual(var5.getModuleCode(), "5"));

                           var8 = var3.currentSubjectPlan;
                           if (var8 != null) {
                              var12 = var8.getSubjectType();
                           } else {
                              var12 = null;
                           }
                        } while(!Intrinsics.areEqual(var12, "24"));

                        Integer var16;
                        label72: {
                           var8 = var3.currentSubjectPlan;
                           if (var8 != null) {
                              var7 = var8.getModuleInfoVos();
                              if (var7 != null) {
                                 Iterator var11 = ((Iterable)var7).iterator();

                                 Object var14;
                                 do {
                                    if (!var11.hasNext()) {
                                       var14 = null;
                                       break;
                                    }

                                    var14 = var11.next();
                                 } while(!Intrinsics.areEqual(((ModuleInfoVo)var14).getModuleCode(), var5.getModuleCode()));

                                 ModuleInfoVo var15 = (ModuleInfoVo)var14;
                                 if (var15 != null) {
                                    Integer var13 = var15.getPlanArticleNum();
                                    var16 = var13;
                                    if (var13 != null) {
                                       break label72;
                                    }
                                 }
                              }
                           }

                           var16 = 1;
                        }

                        var5.setPlanArticleNum(var16);
                     }
                  }
               }

               var8 = this.this$0.currentSubjectPlan;
               if (var8 != null) {
                  this.this$0.showAdjustDialog(var8);
               }
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)this.this$0, ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
   }

   public void initView() {
      super.initView();
      ActivityAddWeekPlanBinding var1 = (ActivityAddWeekPlanBinding)this.getBinding();
      ViewKt.clickDelay$default((View)var1.ivBack, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivSure, this.onSureClick, 1000, 0, false, 12, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvPlanAlertClose, (Function1)(new Function1<TextView, Unit>(var1, this) {
         final ActivityAddWeekPlanBinding $this_apply;
         final AddWeekPlanActivity this$0;

         {
            this.$this_apply = var1;
            this.this$0 = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Group var2 = this.$this_apply.groupPlanAlert;
            Intrinsics.checkNotNullExpressionValue(var2, "groupPlanAlert");
            ViewKt.gone((View)var2);
            this.this$0.getViewModelWeek().updatePopWindow(6);
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default(var1.viewDateNewClick, (Function1)(new Function1<View, Unit>(this) {
         final AddWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(View var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (this.this$0.mCurrentLockedDates == null) {
               this.this$0.getLockedDates();
            } else {
               this.this$0.showDateSelectionDialog();
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default(var1.viewDateClick, (Function1)(new Function1<View, Unit>(this) {
         final AddWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(View var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (this.this$0.mCurrentLockedDates == null) {
               this.this$0.getLockedDates();
            } else {
               this.this$0.showDateSelectionDialog();
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvNoteRemind, (Function1)(new Function1<TextView, Unit>(this) {
         final AddWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.updateNoteRemindStatus();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivComment, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            (new CommentMessageDialog((Context)this.this$0)).setPlanId(this.this$0.mPlanId).changeCommentWeekMode().setSubjectType(this.this$0.mEditSubjectType).setOnModifyListener((Function1)(new Function1<CommentBean, Unit>(this.this$0) {
               final AddWeekPlanActivity this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(CommentBean var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.finish();
               }
            })).show();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivNoteRemindTip, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddWeekPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            View var7 = View.inflate((Context)this.this$0, 2131493078, (ViewGroup)null);
            SmartPopupWindow var9 = SmartPopupWindow.Builder.build((Activity)this.this$0, var7).setOutsideTouchDismiss(true).createPopupWindow();
            int[] var8 = new int[2];
            var1.getLocationInWindow(var8);
            int var2 = var8[0];
            int var3 = ScreenUtils.dp2px(28.0F);
            int var4 = var8[1];
            int var5 = var1.getHeight();
            int var6 = ScreenUtils.dp2px(5.0F);
            var9.showAtLocation((View)var1, 0, var2 - var3, var4 + var5 + var6);
            BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this.this$0), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var9, (Continuation)null) {
               final SmartPopupWindow $popupWindow;
               int label;

               {
                  this.$popupWindow = var1;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.$popupWindow, var2));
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
                     Continuation var4 = (Continuation)this;
                     this.label = 1;
                     if (DelayKt.delay(3000L, var4) == var3) {
                        return var3;
                     }
                  }

                  SmartPopupWindow var5 = this.$popupWindow;
                  if (var5 != null) {
                     var5.dismiss();
                  }

                  return Unit.INSTANCE;
               }
            }), 2, (Object)null);
         }
      }), 0, 0, false, 14, (Object)null);
      var1.nsvRoot.setNestedScrollingEnabled(false);
   }

   public void onBackPressed() {
      Fragment var1 = this.getSupportFragmentManager().findFragmentByTag("PlanContentSelectFragment");
      if (var1 == null) {
         super.onBackPressed();
      } else {
         this.getSupportFragmentManager().beginTransaction().setTransition(4097).setCustomAnimations(2130772022, 2130772023).remove(var1).commit();
      }

   }

   protected void onResume() {
      super.onResume();
   }

   @Metadata(
      d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jk\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010 J'\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010!\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\"R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"},
      d2 = {"Lcom/tpln/clauncher/activity/AddWeekPlanActivity$Companion;", "", "()V", "INTENT_END_TIME", "", "INTENT_HAVE_COMMENT_STATUS", "INTENT_PLAN_ID", "INTENT_PLAN_STATUS", "INTENT_REMIND_STATUS", "INTENT_START_TIME", "INTENT_SUBJECT_NAME", "INTENT_SUBJECT_PLAN_RECENT", "INTENT_SUBJECT_TYPE", "INTENT_UNREAD_COMMENT_STATUS", "needRequestData", "", "startForEdit", "", "context", "Landroid/content/Context;", "subjectPlanRecent", "Lcom/tpln/clauncher/bean/SubjectPlanRecent;", "planId", "", "startTime", "endTime", "subjectName", "remindStatus", "", "unreadComment", "haveComment", "showTip", "(Landroid/content/Context;Lcom/tpln/clauncher/bean/SubjectPlanRecent;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "subjectType", "(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/String;)V", "app_tclRelease"},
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

      public final void startForEdit(Context var1, SubjectPlanRecent var2, Long var3, String var4, String var5, String var6, Integer var7, Integer var8, Integer var9, Boolean var10) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Intrinsics.checkNotNullParameter(var2, "subjectPlanRecent");
         Intent var11 = new Intent(var1, AddWeekPlanActivity.class);
         var11.putExtra("intent_subject_plan_recent", (Serializable)var2);
         var11.putExtra("intent_plan_id", (Serializable)var3);
         var11.putExtra("intent_start_time", var4);
         var11.putExtra("intent_end_time", var5);
         var11.putExtra("intent_subject_name", var6);
         var11.putExtra("intent_remind_status", (Serializable)var7);
         var11.putExtra("intent_unread_comment_status", (Serializable)var8);
         var11.putExtra("intent_have_comment_status", (Serializable)var9);
         var11.putExtra("intent_plan_status", (Serializable)var10);
         AddWeekPlanActivity.needRequestData = false;
         var1.startActivity(var11);
      }

      public final void startForEdit(Context var1, Long var2, String var3) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Intent var4 = new Intent(var1, AddWeekPlanActivity.class);
         var4.putExtra("intent_plan_id", (Serializable)var2);
         var4.putExtra("intent_subject_type", var3);
         AddWeekPlanActivity.needRequestData = true;
         var1.startActivity(var4);
      }
   }
}
