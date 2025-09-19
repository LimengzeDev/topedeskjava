package com.tpln.clauncher.fragment;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.clauncher.activity.AddWeekPlanActivity;
import com.tpln.clauncher.adapter.WeekPlanCnAdapter;
import com.tpln.clauncher.bean.ArticlePlan;
import com.tpln.clauncher.bean.EngBookPlan;
import com.tpln.clauncher.bean.EngVideoPlan;
import com.tpln.clauncher.bean.ExercisePlan;
import com.tpln.clauncher.bean.GuideShowBean;
import com.tpln.clauncher.bean.PlanMenuVo;
import com.tpln.clauncher.bean.PlanSwitchBean;
import com.tpln.clauncher.bean.ReadPlan;
import com.tpln.clauncher.bean.ResourcePlanRecent;
import com.tpln.clauncher.bean.ShowType;
import com.tpln.clauncher.bean.SubjectPlanRecent;
import com.tpln.clauncher.bean.UserEngBookPlan;
import com.tpln.clauncher.bean.UserEngVideoPlan;
import com.tpln.clauncher.bean.WeekPlanInfo;
import com.tpln.clauncher.bean.WeekPlanProductInfoVo;
import com.tpln.clauncher.bean.WeekPlanRecent;
import com.tpln.clauncher.bean.WeeklyPlanAuthorityBean;
import com.tpln.clauncher.bean.YearWeekInfo;
import com.tpln.clauncher.databinding.FooterWeekBookVisualDetailBinding;
import com.tpln.clauncher.databinding.FooterWeekPlanDetailBinding;
import com.tpln.clauncher.databinding.FragmentPlanWeekBinding;
import com.tpln.clauncher.dialog.AllWeekPlanDialog;
import com.tpln.clauncher.dialog.CommentMessageDialog;
import com.tpln.clauncher.dialog.ConfirmTipDialog;
import com.tpln.clauncher.utils.UtilKt;
import com.tpln.clauncher.viewmodel.WeekPlanViewModel;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.DateUtil;
import com.tpln.core.utils.LDBus;
import com.tpln.desktop_login.base.DeskTopUiStateFragment;
import com.tpln.desktop_login.view.DeskTopCommonDialog;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001FB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010 \u001a\u00020\u0017H\u0016J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0013H\u0002J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u0010\u0010'\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010(\u001a\u00020\u0013H\u0016J\u0018\u0010)\u001a\u00020$2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\u000bH\u0002J\b\u0010,\u001a\u00020$H\u0016J\b\u0010-\u001a\u00020$H\u0016J\b\u0010.\u001a\u00020$H\u0016J\u0018\u0010/\u001a\u00020$2\u0006\u00100\u001a\u00020+2\u0006\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020$H\u0016J\u0006\u00104\u001a\u00020$J&\u00105\u001a\u00020$2\b\u00106\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u0001092\b\u0010:\u001a\u0004\u0018\u00010;H\u0002J\u001a\u0010<\u001a\u00020$2\b\u00106\u001a\u0004\u0018\u0001072\u0006\u0010=\u001a\u00020>H\u0002J\b\u0010?\u001a\u00020$H\u0002J\b\u0010@\u001a\u00020$H\u0002J\b\u0010A\u001a\u00020$H\u0002J\u0018\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u0002022\u0006\u00101\u001a\u000202H\u0002J\u0010\u0010D\u001a\u00020$2\u0006\u0010E\u001a\u00020&H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"},
   d2 = {"Lcom/tpln/clauncher/fragment/PlanWeekFragment;", "Lcom/tpln/desktop_login/base/DeskTopUiStateFragment;", "Lcom/tpln/clauncher/databinding/FragmentPlanWeekBinding;", "()V", "createPlantPopWindowState", "", "editPlantPopWindowState", "guideJsonList", "", "", "guideShowList", "", "Lcom/tpln/clauncher/bean/GuideShowBean;", "mCurrentPlanEndTime", "mCurrentPlanId", "", "mCurrentPlanStartTime", "mNextPlanId", "mPlanStatus", "", "mPrevPlanId", "showCreateFinish", "viewModel", "Lcom/tpln/clauncher/viewmodel/WeekPlanViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/WeekPlanViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "weekPlanProductInfoVo", "Lcom/tpln/clauncher/bean/WeekPlanProductInfoVo;", "weekPlanRecent", "Lcom/tpln/clauncher/bean/WeekPlanRecent;", "bindVm", "checkExpired", "subjectType", "clearAnim", "", "view", "Landroid/view/View;", "createAnim", "getLayoutId", "handleSubject", "subjectPlans", "Lcom/tpln/clauncher/bean/SubjectPlanRecent;", "initData", "initObserve", "initView", "jumpAddWeekPan", "sp", "iv2", "Landroid/widget/ImageView;", "onStart", "refreshData", "setBookVideoPlan", "adapter", "Lcom/tpln/clauncher/adapter/WeekPlanCnAdapter;", "bookPlan", "Lcom/tpln/clauncher/bean/EngBookPlan;", "visualPlan", "Lcom/tpln/clauncher/bean/EngVideoPlan;", "setReadPlan", "readPlan", "Lcom/tpln/clauncher/bean/ReadPlan;", "showEmptyContent", "showGuideView", "toAdd", "toEditOrAdd", "iv", "turnToOther", "it", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PlanWeekFragment extends DeskTopUiStateFragment<FragmentPlanWeekBinding> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String kPlanId = "planId";
   public static final String kShowCreateFinish = "show_create_finish";
   private boolean createPlantPopWindowState;
   private boolean editPlantPopWindowState;
   private List<String> guideJsonList;
   private List<GuideShowBean> guideShowList;
   private String mCurrentPlanEndTime;
   private long mCurrentPlanId;
   private String mCurrentPlanStartTime;
   private long mNextPlanId;
   private int mPlanStatus;
   private long mPrevPlanId;
   private boolean showCreateFinish;
   private final Lazy viewModel$delegate;
   private List<WeekPlanProductInfoVo> weekPlanProductInfoVo;
   private WeekPlanRecent weekPlanRecent;

   // $FF: synthetic method
   public static void $r8$lambda$0Z63I216Eakfc2QjEF6eVRFt188(Function1 var0, Object var1) {
      initObserve$lambda$3(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$_op4K0sb1WSE6Wne8ALWky6AhJM(Function1 var0, Object var1) {
      initObserve$lambda$0(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$hQ733govt_umkD1QIbHzQaGvuXI(Function1 var0, Object var1) {
      initObserve$lambda$2(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$hSfE2N4aDMsysA93jjSHfHEj9H0(Function1 var0, Object var1) {
      initObserve$lambda$4(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$qyqvcJr_KsGkF5UN11m7n3gmD8A/* $FF was: $r8$lambda$qyqvcJr-KsGkF5UN11m7n3gmD8A*/(Function1 var0, Object var1) {
      initObserve$lambda$1(var0, var1);
   }

   public PlanWeekFragment() {
      Fragment var1 = (Fragment)this;
      Function0 var2 = (Function0)(new Function0<Fragment>(var1) {
         final Fragment $this_viewModels;

         public {
            this.$this_viewModels = var1;
         }

         public final Fragment invoke() {
            return this.$this_viewModels;
         }
      });
      Function0 var3 = (Function0)null;
      this.viewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(var1, Reflection.getOrCreateKotlinClass(WeekPlanViewModel.class), (Function0)(new Function0<ViewModelStore>(var2) {
         final Function0 $ownerProducer;

         public {
            this.$ownerProducer = var1;
         }

         public final ViewModelStore invoke() {
            ViewModelStore var1 = ((ViewModelStoreOwner)this.$ownerProducer.invoke()).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(var1, "ownerProducer().viewModelStore");
            return var1;
         }
      }), (Function0)null);
      this.guideShowList = (List)(new ArrayList());
      this.guideJsonList = CollectionsKt.listOf(new String[]{"week_create_sure.json", "week_create_success.json", "week_jump.json"});
   }

   private final boolean checkExpired(int var1) {
      boolean var3;
      boolean var4;
      label41: {
         List var5 = this.weekPlanProductInfoVo;
         var4 = true;
         if (var5 != null) {
            Iterator var7 = ((Iterable)var5).iterator();

            boolean var2;
            Object var8;
            do {
               if (!var7.hasNext()) {
                  var8 = null;
                  break;
               }

               var8 = var7.next();
               Integer var6 = ((WeekPlanProductInfoVo)var8).getSubjectType();
               if (var6 != null && var6 == var1) {
                  var2 = true;
               } else {
                  var2 = false;
               }
            } while(!var2);

            WeekPlanProductInfoVo var9 = (WeekPlanProductInfoVo)var8;
            if (var9 != null) {
               var3 = Intrinsics.areEqual(var9.getExpired(), true);
               break label41;
            }
         }

         var3 = false;
      }

      if (var3) {
         Context var10 = this.getContext();
         var3 = var4;
         if (var10 != null) {
            (new DeskTopCommonDialog(var10, this.getResources().getString(2131820856), 2131820857, (SpannableStringBuilder)null, 0, true, false, false, (String)null, (String)null, this.getResources().getString(2131820780), false, false, 0, 0, (String)null, (String)null, 130008, (DefaultConstructorMarker)null)).show();
            var3 = var4;
         }
      } else {
         var3 = false;
      }

      return var3;
   }

   private final void createAnim(View var1) {
      TranslateAnimation var3 = new TranslateAnimation(0.0F, 10.0F, 0.0F, 0.0F);
      var3.setDuration(1000L);
      var3.setRepeatCount(-1);
      AnimationSet var2 = new AnimationSet(true);
      var2.addAnimation((Animation)var3);
      var1.startAnimation((Animation)var2);
      ObjectAnimator var4 = ObjectAnimator.ofFloat(var1, "rotationX", new float[]{0.0F, 90.0F});
      var1.setCameraDistance(this.getResources().getDisplayMetrics().density * (float)10000);
      var4.setDuration(1000L);
      var4.setRepeatCount(-1);
      var4.start();
   }

   private final WeekPlanViewModel getViewModel() {
      return (WeekPlanViewModel)this.viewModel$delegate.getValue();
   }

   private final void handleSubject(List<SubjectPlanRecent> var1) {
      Boolean var5 = true;
      boolean var4 = false;
      int var2;
      boolean var3;
      ImageView var7;
      boolean var12;
      Integer var16;
      Group var17;
      Integer var31;
      if (var1 != null) {
         SubjectPlanRecent var6 = (SubjectPlanRecent)CollectionsKt.getOrNull(var1, 0);
         if (var6 != null) {
            if (this.showCreateFinish) {
               this.showCreateFinish = false;
               this.guideShowList.add(new GuideShowBean((ShowType)null, 0, false, false, (String)null, 0, 61, (DefaultConstructorMarker)null));
               this.guideShowList.add(new GuideShowBean((ShowType)null, 1, true, true, (String)null, 0, 17, (DefaultConstructorMarker)null));
            }

            this.showGuideView();
            ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectNameFirst.setText((CharSequence)var6.getSubjectName());
            var7 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectFirst;
            Integer var8 = var6.getSubjectType();
            if (var8 != null && var8 == 24) {
               var2 = 2131624017;
            } else {
               var2 = 2131624019;
            }

            var7.setImageResource(var2);
            Collection var18 = (Collection)var6.getResourcePlans();
            if (var18 != null && !var18.isEmpty()) {
               var12 = false;
            } else {
               var12 = true;
            }

            TextView var21;
            RecyclerView var30;
            if (var12 && var6.getReadPlan() == null && var6.getEngBookPlan() == null && var6.getEngVideoPlan() == null) {
               var30 = ((FragmentPlanWeekBinding)this.getBinding()).rvResourceFirst;
               Intrinsics.checkNotNullExpressionValue(var30, "binding.rvResourceFirst");
               ViewKt.gone((View)var30);
               var2 = this.mPlanStatus;
               if (var2 != 0 && var2 != 1) {
                  var7 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditFirst;
                  Intrinsics.checkNotNullExpressionValue(var7, "binding.ivSubjectEditFirst");
                  ViewKt.gone((View)var7);
               } else {
                  var7 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditFirst;
                  Intrinsics.checkNotNullExpressionValue(var7, "binding.ivSubjectEditFirst");
                  ViewKt.visible((View)var7);
               }

               var21 = ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectProgressFirst;
               Intrinsics.checkNotNullExpressionValue(var21, "binding.tvSubjectProgressFirst");
               ViewKt.visible((View)var21);
               ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditFirst.setTag(var6);
               ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditFirst.setImageResource(2131624009);
               var21 = ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectProgressFirst;
               var16 = var6.getSubjectType();
               if (var16 != null && var16 == 24) {
                  var2 = 2131821235;
               } else {
                  var2 = 2131821236;
               }

               var21.setText((CharSequence)this.getString(var2));
               var17 = ((FragmentPlanWeekBinding)this.getBinding()).groupSubjectProgressFirst;
               Intrinsics.checkNotNullExpressionValue(var17, "binding.groupSubjectProgressFirst");
               ViewKt.gone((View)var17);
               ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectProgressFirstProgress.setText((CharSequence)"0%");
               ((FragmentPlanWeekBinding)this.getBinding()).sbSubjectProgressFirstProgress.setProgress(0);
               ((FragmentPlanWeekBinding)this.getBinding()).sbSubjectProgressFirstProgress.setEnabled(false);
            } else {
               Group var23;
               if (this.mPlanStatus == 0) {
                  var21 = ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectProgressFirst;
                  Intrinsics.checkNotNullExpressionValue(var21, "binding.tvSubjectProgressFirst");
                  ViewKt.inVisible((View)var21);
                  var23 = ((FragmentPlanWeekBinding)this.getBinding()).groupSubjectProgressFirst;
                  Intrinsics.checkNotNullExpressionValue(var23, "binding.groupSubjectProgressFirst");
                  ViewKt.gone((View)var23);
               } else {
                  var21 = ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectProgressFirst;
                  Intrinsics.checkNotNullExpressionValue(var21, "binding.tvSubjectProgressFirst");
                  ViewKt.inVisible((View)var21);
                  var23 = ((FragmentPlanWeekBinding)this.getBinding()).groupSubjectProgressFirst;
                  Intrinsics.checkNotNullExpressionValue(var23, "binding.groupSubjectProgressFirst");
                  ViewKt.visible((View)var23);
                  var21 = ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectProgressFirstProgress;
                  StringBuilder var24 = new StringBuilder();
                  var24.append(var6.getSubjectPlanProgress());
                  var24.append('%');
                  var21.setText((CharSequence)var24.toString());
                  SeekBar var28 = ((FragmentPlanWeekBinding)this.getBinding()).sbSubjectProgressFirstProgress;
                  var8 = var6.getSubjectPlanProgress();
                  if (var8 != null) {
                     var2 = var8;
                  } else {
                     var2 = 0;
                  }

                  var28.setProgress(var2);
                  ((FragmentPlanWeekBinding)this.getBinding()).sbSubjectProgressFirstProgress.setEnabled(false);
               }

               var30 = ((FragmentPlanWeekBinding)this.getBinding()).rvResourceFirst;
               Intrinsics.checkNotNullExpressionValue(var30, "binding.rvResourceFirst");
               ViewKt.visible((View)var30);
               var31 = var6.getSubjectType();
               if (var31 != null && var31 == 24) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               WeekPlanCnAdapter var34 = new WeekPlanCnAdapter(var3);
               List var27 = var6.getResourcePlans();
               if (var27 != null) {
                  var34.addMoreData(var27);
               }

               ((FragmentPlanWeekBinding)this.getBinding()).rvResourceFirst.setAdapter((RecyclerView.Adapter)var34);
               ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectNameFirst.setTag(var6.getSubjectType());
               ImageView var29;
               if (Intrinsics.areEqual(var6.getAllowModify(), var5)) {
                  var29 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditFirst;
                  Intrinsics.checkNotNullExpressionValue(var29, "binding.ivSubjectEditFirst");
                  ViewKt.visible((View)var29);
                  ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditFirst.setImageResource(2131624010);
                  ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditFirst.setTag(var6);
               } else {
                  var29 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditFirst;
                  Intrinsics.checkNotNullExpressionValue(var29, "binding.ivSubjectEditFirst");
                  ViewKt.gone((View)var29);
               }

               if (var6.getForceUpdateComplete() == 1) {
                  var29 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectReviseFirst;
                  Intrinsics.checkNotNullExpressionValue(var29, "binding.ivSubjectReviseFirst");
                  ViewKt.visible((View)var29);
                  var29 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectReviseFirst;
                  Intrinsics.checkNotNullExpressionValue(var29, "binding.ivSubjectReviseFirst");
                  this.createAnim((View)var29);
               } else {
                  var29 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectReviseFirst;
                  Intrinsics.checkNotNullExpressionValue(var29, "binding.ivSubjectReviseFirst");
                  ViewKt.gone((View)var29);
                  var29 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectReviseFirst;
                  Intrinsics.checkNotNullExpressionValue(var29, "binding.ivSubjectReviseFirst");
                  this.clearAnim((View)var29);
               }

               var8 = var6.getSubjectType();
               if (var8 != null && var8 == 24) {
                  ReadPlan var15 = var6.getReadPlan();
                  if (var15 != null) {
                     this.setReadPlan(var34, var15);
                  }
               } else {
                  this.setBookVideoPlan(var34, var6.getEngBookPlan(), var6.getEngVideoPlan());
               }
            }
         }
      }

      SubjectPlanRecent var9;
      if (var1 != null) {
         var9 = (SubjectPlanRecent)CollectionsKt.getOrNull(var1, 1);
      } else {
         var9 = null;
      }

      Group var10;
      if (var9 == null) {
         var10 = ((FragmentPlanWeekBinding)this.getBinding()).groupSec;
         Intrinsics.checkNotNullExpressionValue(var10, "binding.groupSec");
         ViewKt.gone((View)var10);
      } else {
         var17 = ((FragmentPlanWeekBinding)this.getBinding()).groupSec;
         Intrinsics.checkNotNullExpressionValue(var17, "binding.groupSec");
         ViewKt.visible((View)var17);
         ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectNameSec.setText((CharSequence)var9.getSubjectName());
         var7 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectSec;
         var16 = var9.getSubjectType();
         if (var16 != null && var16 == 24) {
            var2 = 2131624017;
         } else {
            var2 = 2131624019;
         }

         var7.setImageResource(var2);
         Collection var22 = (Collection)var9.getResourcePlans();
         if (var22 != null && !var22.isEmpty()) {
            var12 = false;
         } else {
            var12 = true;
         }

         ImageView var14;
         if (var12 && var9.getReadPlan() == null && var9.getEngBookPlan() == null && var9.getEngVideoPlan() == null) {
            RecyclerView var20 = ((FragmentPlanWeekBinding)this.getBinding()).rvResourceSec;
            Intrinsics.checkNotNullExpressionValue(var20, "binding.rvResourceSec");
            ViewKt.gone((View)var20);
            var2 = this.mPlanStatus;
            if (var2 != 0 && var2 != 1) {
               var14 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditSec;
               Intrinsics.checkNotNullExpressionValue(var14, "binding.ivSubjectEditSec");
               ViewKt.gone((View)var14);
            } else {
               var14 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditSec;
               Intrinsics.checkNotNullExpressionValue(var14, "binding.ivSubjectEditSec");
               ViewKt.visible((View)var14);
            }

            ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditSec.setTag(var9);
            ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditSec.setImageResource(2131624009);
            TextView var26 = ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectProgressSec;
            Intrinsics.checkNotNullExpressionValue(var26, "binding.tvSubjectProgressSec");
            ViewKt.visible((View)var26);
            var26 = ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectProgressSec;
            Integer var13 = var9.getSubjectType();
            if (var13 != null && var13 == 24) {
               var2 = 2131821235;
            } else {
               var2 = 2131821236;
            }

            var26.setText((CharSequence)this.getString(var2));
            ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectProgressSecProgress.setText((CharSequence)"0%");
            ((FragmentPlanWeekBinding)this.getBinding()).sbSubjectProgressSecProgress.setProgress(0);
            ((FragmentPlanWeekBinding)this.getBinding()).sbSubjectProgressSecProgress.setEnabled(false);
            var10 = ((FragmentPlanWeekBinding)this.getBinding()).groupSubjectProgressSec;
            Intrinsics.checkNotNullExpressionValue(var10, "binding.groupSubjectProgressSec");
            ViewKt.gone((View)var10);
         } else {
            TextView var25;
            if (this.mPlanStatus == 0) {
               var25 = ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectProgressSec;
               Intrinsics.checkNotNullExpressionValue(var25, "binding.tvSubjectProgressSec");
               ViewKt.inVisible((View)var25);
               var17 = ((FragmentPlanWeekBinding)this.getBinding()).groupSubjectProgressSec;
               Intrinsics.checkNotNullExpressionValue(var17, "binding.groupSubjectProgressSec");
               ViewKt.gone((View)var17);
            } else {
               var25 = ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectProgressSec;
               Intrinsics.checkNotNullExpressionValue(var25, "binding.tvSubjectProgressSec");
               ViewKt.inVisible((View)var25);
               var17 = ((FragmentPlanWeekBinding)this.getBinding()).groupSubjectProgressSec;
               Intrinsics.checkNotNullExpressionValue(var17, "binding.groupSubjectProgressSec");
               ViewKt.visible((View)var17);
               var25 = ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectProgressSecProgress;
               StringBuilder var36 = new StringBuilder();
               var36.append(var9.getSubjectPlanProgress());
               var36.append('%');
               var25.setText((CharSequence)var36.toString());
               SeekBar var32 = ((FragmentPlanWeekBinding)this.getBinding()).sbSubjectProgressSecProgress;
               var31 = var9.getSubjectPlanProgress();
               if (var31 != null) {
                  var2 = var31;
               } else {
                  var2 = 0;
               }

               var32.setProgress(var2);
               ((FragmentPlanWeekBinding)this.getBinding()).sbSubjectProgressSecProgress.setEnabled(false);
            }

            RecyclerView var33 = ((FragmentPlanWeekBinding)this.getBinding()).rvResourceSec;
            Intrinsics.checkNotNullExpressionValue(var33, "binding.rvResourceSec");
            ViewKt.visible((View)var33);
            var16 = var9.getSubjectType();
            if (var16 == null) {
               var3 = var4;
            } else {
               var3 = var4;
               if (var16 == 24) {
                  var3 = true;
               }
            }

            WeekPlanCnAdapter var35 = new WeekPlanCnAdapter(var3);
            List var37 = var9.getResourcePlans();
            if (var37 != null) {
               var35.addMoreData(var37);
            }

            ((FragmentPlanWeekBinding)this.getBinding()).rvResourceSec.setAdapter((RecyclerView.Adapter)var35);
            ((FragmentPlanWeekBinding)this.getBinding()).tvSubjectNameSec.setTag(var9.getSubjectType());
            if (Intrinsics.areEqual(var9.getAllowModify(), var5)) {
               ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditSec.setTag(var9);
               var14 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditSec;
               Intrinsics.checkNotNullExpressionValue(var14, "binding.ivSubjectEditSec");
               ViewKt.visible((View)var14);
               ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditSec.setImageResource(2131624010);
            } else {
               var14 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditSec;
               Intrinsics.checkNotNullExpressionValue(var14, "binding.ivSubjectEditSec");
               ViewKt.gone((View)var14);
            }

            if (var9.getForceUpdateComplete() == 1) {
               var14 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectReviseSec;
               Intrinsics.checkNotNullExpressionValue(var14, "binding.ivSubjectReviseSec");
               ViewKt.visible((View)var14);
               var14 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectReviseSec;
               Intrinsics.checkNotNullExpressionValue(var14, "binding.ivSubjectReviseSec");
               this.createAnim((View)var14);
            } else {
               var14 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectReviseSec;
               Intrinsics.checkNotNullExpressionValue(var14, "binding.ivSubjectReviseSec");
               ViewKt.gone((View)var14);
               var14 = ((FragmentPlanWeekBinding)this.getBinding()).ivSubjectReviseSec;
               Intrinsics.checkNotNullExpressionValue(var14, "binding.ivSubjectReviseSec");
               this.clearAnim((View)var14);
            }

            Integer var19 = var9.getSubjectType();
            if (var19 != null && var19 == 24) {
               ReadPlan var11 = var9.getReadPlan();
               if (var11 != null) {
                  this.setReadPlan(var35, var11);
               }
            } else {
               this.setBookVideoPlan(var35, var9.getEngBookPlan(), var9.getEngVideoPlan());
            }
         }
      }

   }

   private static final void initObserve$lambda$0(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$1(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$2(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$3(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$4(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private final void jumpAddWeekPan(SubjectPlanRecent var1, ImageView var2) {
      boolean var7;
      List var10;
      boolean var21;
      Iterable var23;
      Integer var24;
      label131: {
         var10 = var1.getResourcePlans();
         var7 = true;
         if (var10 != null) {
            label140: {
               var23 = (Iterable)var10;
               if (!(var23 instanceof Collection) || !((Collection)var23).isEmpty()) {
                  Iterator var11 = var23.iterator();

                  while(var11.hasNext()) {
                     var24 = ((ResourcePlanRecent)var11.next()).getSubjectPlanProgress();
                     int var3;
                     if (var24 != null) {
                        var3 = var24;
                     } else {
                        var3 = 0;
                     }

                     if (var3 != 0) {
                        var21 = true;
                     } else {
                        var21 = false;
                     }

                     if (var21) {
                        var21 = true;
                        break label140;
                     }
                  }
               }

               var21 = false;
            }

            if (var21) {
               var21 = true;
               break label131;
            }
         }

         var21 = false;
      }

      Object var25 = var2.getTag();
      boolean var5 = var25 instanceof SubjectPlanRecent;
      Integer var12 = null;
      SubjectPlanRecent var26;
      if (var5) {
         var26 = (SubjectPlanRecent)var25;
      } else {
         var26 = null;
      }

      boolean var22;
      Integer var27;
      label111: {
         if (var26 != null) {
            var10 = var26.getResourcePlans();
            if (var10 != null) {
               label141: {
                  var23 = (Iterable)var10;
                  if (!(var23 instanceof Collection) || !((Collection)var23).isEmpty()) {
                     Iterator var29 = var23.iterator();

                     while(var29.hasNext()) {
                        var27 = ((ResourcePlanRecent)var29.next()).getSubjectPlanProgress();
                        int var4;
                        if (var27 != null) {
                           var4 = var27;
                        } else {
                           var4 = 0;
                        }

                        if (var4 != 0) {
                           var22 = true;
                        } else {
                           var22 = false;
                        }

                        if (var22) {
                           var22 = true;
                           break label141;
                        }
                     }
                  }

                  var22 = false;
               }

               if (var22) {
                  var5 = true;
                  break label111;
               }
            }
         }

         var5 = false;
      }

      var10 = var1.getResourcePlans();
      if (var10 != null && ((Collection)var10).isEmpty() ^ true) {
         var22 = true;
      } else {
         var22 = false;
      }

      boolean var6;
      if (var22) {
         var6 = var7;
         if (!var21) {
            if (var5) {
               var6 = var7;
            } else {
               var6 = false;
            }
         }
      } else {
         var6 = var5;
      }

      AddWeekPlanActivity.Companion var14 = AddWeekPlanActivity.Companion;
      Context var15 = this.requireContext();
      Intrinsics.checkNotNullExpressionValue(var15, "requireContext()");
      long var8 = this.mCurrentPlanId;
      String var13 = this.mCurrentPlanStartTime;
      String var16 = this.mCurrentPlanEndTime;
      Object var18 = var2.getTag();
      SubjectPlanRecent var19;
      if (var18 instanceof SubjectPlanRecent) {
         var19 = (SubjectPlanRecent)var18;
      } else {
         var19 = null;
      }

      String var20;
      if (var19 != null) {
         var20 = var19.getSubjectName();
      } else {
         var20 = null;
      }

      WeekPlanRecent var30 = this.weekPlanRecent;
      if (var30 != null) {
         var24 = var30.getRemind();
      } else {
         var24 = null;
      }

      WeekPlanRecent var28 = this.weekPlanRecent;
      if (var28 != null) {
         var27 = var28.getUnreadComment();
      } else {
         var27 = null;
      }

      WeekPlanRecent var17 = this.weekPlanRecent;
      if (var17 != null) {
         var12 = var17.getHaveComment();
      }

      var14.startForEdit(var15, var1, var8, var13, var16, var20, var24, var27, var12, var6);
   }

   @JvmStatic
   public static final PlanWeekFragment newInstance(String var0, boolean var1) {
      return Companion.newInstance(var0, var1);
   }

   private final void setBookVideoPlan(WeekPlanCnAdapter var1, EngBookPlan var2, EngVideoPlan var3) {
      if (var1 != null) {
         var1.removeAllFooterView();
      }

      boolean var7 = true;
      boolean var8;
      if (var2 != null) {
         var8 = Intrinsics.areEqual(var2.getHasEngBookPlan(), true);
      } else {
         var8 = false;
      }

      if (!var8) {
         if (var3 != null) {
            var8 = Intrinsics.areEqual(var3.getHasVideoPlan(), true);
         } else {
            var8 = false;
         }

         if (!var8) {
            return;
         }
      }

      LayoutInflater var13 = LayoutInflater.from(this.getContext());
      UserEngVideoPlan var15 = null;
      UserEngVideoPlan var14 = null;
      Object var16 = null;
      FooterWeekBookVisualDetailBinding var17 = FooterWeekBookVisualDetailBinding.inflate(var13, (ViewGroup)null, false);
      Intrinsics.checkNotNullExpressionValue(var17, "inflate(LayoutInflater.from(context), null, false)");
      if (var2 != null) {
         var8 = Intrinsics.areEqual(var2.getHasEngBookPlan(), true);
      } else {
         var8 = false;
      }

      int var5 = 2131624020;
      int var6 = 2131623941;
      long var9 = 0L;
      int var4;
      long var11;
      Integer var21;
      ConstraintLayout var22;
      boolean var26;
      Integer var32;
      if (var8) {
         TextView var18;
         UserEngBookPlan var30;
         Long var31;
         label245: {
            var18 = var17.tvBookNum;
            var30 = var2.getUserEngBookPlan();
            if (var30 != null) {
               var31 = var30.getPlanStudyTime();
               if (var31 != null) {
                  var11 = var31;
                  break label245;
               }
            }

            var11 = 0L;
         }

         CharSequence var34;
         label257: {
            if (var11 > 0L) {
               label237: {
                  var30 = var2.getUserEngBookPlan();
                  if (var30 != null) {
                     var32 = var30.getPlanNum();
                     if (var32 != null) {
                        var4 = var32;
                        break label237;
                     }
                  }

                  var4 = 0;
               }

               if (var4 > 0) {
                  label214: {
                     var30 = var2.getUserEngBookPlan();
                     if (var30 != null) {
                        var31 = var30.getPlanStudyTime();
                        if (var31 != null) {
                           var11 = var31;
                           break label214;
                        }
                     }

                     var11 = 0L;
                  }

                  String var19 = UtilKt.convertSecondsToHoursMinutes(var11);
                  var30 = var2.getUserEngBookPlan();
                  if (var30 != null) {
                     var32 = var30.getPlanNum();
                  } else {
                     var32 = null;
                  }

                  var34 = (CharSequence)this.getString(2131820923, new Object[]{var19, var32});
                  break label257;
               }
            }

            label232: {
               var30 = var2.getUserEngBookPlan();
               if (var30 != null) {
                  var31 = var30.getPlanStudyTime();
                  if (var31 != null) {
                     var11 = var31;
                     break label232;
                  }
               }

               var11 = 0L;
            }

            if (var11 > 0L) {
               label220: {
                  var30 = var2.getUserEngBookPlan();
                  if (var30 != null) {
                     var31 = var30.getPlanStudyTime();
                     if (var31 != null) {
                        var11 = var31;
                        break label220;
                     }
                  }

                  var11 = 0L;
               }

               var34 = (CharSequence)this.getString(2131820922, new Object[]{UtilKt.convertSecondsToHoursMinutes(var11)});
            } else {
               label226: {
                  var30 = var2.getUserEngBookPlan();
                  if (var30 != null) {
                     var32 = var30.getPlanNum();
                     if (var32 != null) {
                        var4 = var32;
                        break label226;
                     }
                  }

                  var4 = 0;
               }

               if (var4 > 0) {
                  var30 = var2.getUserEngBookPlan();
                  if (var30 != null) {
                     var32 = var30.getPlanNum();
                  } else {
                     var32 = null;
                  }

                  var34 = (CharSequence)this.getString(2131820920, new Object[]{var32});
               } else {
                  var34 = (CharSequence)null;
                  var34 = null;
               }
            }
         }

         ImageView var37;
         label208: {
            var18.setText(var34);
            var37 = var17.ivStateBook;
            UserEngBookPlan var35 = var2.getUserEngBookPlan();
            if (var35 != null) {
               Integer var36 = var35.getCompleteStatus();
               if (var36 != null && var36 == 2) {
                  var26 = true;
                  break label208;
               }
            }

            var26 = false;
         }

         if (var26) {
            var4 = 2131623941;
         } else {
            var4 = 2131623942;
         }

         var37.setImageResource(var4);
         var37 = var17.ivBookState;
         var21 = var2.getCompleteStatus();
         if (var21 != null && var21 == 2) {
            var4 = 2131624020;
         } else {
            var4 = 2131624021;
         }

         var37.setImageResource(var4);
      } else {
         var22 = var17.clBook;
         Intrinsics.checkNotNullExpressionValue(var22, "bindingBV.clBook");
         ViewKt.gone((View)var22);
      }

      if (var3 != null) {
         var8 = Intrinsics.areEqual(var3.getHasVideoPlan(), true);
      } else {
         var8 = false;
      }

      if (var8) {
         UserEngVideoPlan var23;
         Long var24;
         TextView var38;
         label193: {
            var38 = var17.tvVisualNum;
            var23 = var3.getUserVideoPlan();
            if (var23 != null) {
               var24 = var23.getPlanStudyTime();
               if (var24 != null) {
                  var11 = var24;
                  break label193;
               }
            }

            var11 = 0L;
         }

         CharSequence var27;
         label260: {
            if (var11 > 0L) {
               label185: {
                  var23 = var3.getUserVideoPlan();
                  if (var23 != null) {
                     var21 = var23.getPlanNum();
                     if (var21 != null) {
                        var4 = var21;
                        break label185;
                     }
                  }

                  var4 = 0;
               }

               if (var4 > 0) {
                  var23 = var3.getUserVideoPlan();
                  var11 = var9;
                  if (var23 != null) {
                     var24 = var23.getPlanStudyTime();
                     var11 = var9;
                     if (var24 != null) {
                        var11 = var24;
                     }
                  }

                  String var33 = UtilKt.convertSecondsToHoursMinutes(var11);
                  var15 = var3.getUserVideoPlan();
                  var21 = (Integer)var16;
                  if (var15 != null) {
                     var21 = var15.getPlanNum();
                  }

                  var27 = (CharSequence)this.getString(2131820924, new Object[]{var33, var21});
                  break label260;
               }
            }

            label180: {
               var23 = var3.getUserVideoPlan();
               if (var23 != null) {
                  var24 = var23.getPlanStudyTime();
                  if (var24 != null) {
                     var11 = var24;
                     break label180;
                  }
               }

               var11 = 0L;
            }

            if (var11 > 0L) {
               var23 = var3.getUserVideoPlan();
               var11 = var9;
               if (var23 != null) {
                  var24 = var23.getPlanStudyTime();
                  var11 = var9;
                  if (var24 != null) {
                     var11 = var24;
                  }
               }

               var27 = (CharSequence)this.getString(2131820922, new Object[]{UtilKt.convertSecondsToHoursMinutes(var11)});
            } else {
               label174: {
                  var23 = var3.getUserVideoPlan();
                  if (var23 != null) {
                     var21 = var23.getPlanNum();
                     if (var21 != null) {
                        var4 = var21;
                        break label174;
                     }
                  }

                  var4 = 0;
               }

               if (var4 > 0) {
                  var14 = var3.getUserVideoPlan();
                  var21 = var15;
                  if (var14 != null) {
                     var21 = var14.getPlanNum();
                  }

                  var27 = (CharSequence)this.getString(2131820921, new Object[]{var21});
               } else {
                  var27 = (CharSequence)null;
                  var27 = var14;
               }
            }
         }

         ImageView var28;
         label166: {
            var38.setText(var27);
            var28 = var17.ivStateVisual;
            UserEngVideoPlan var39 = var3.getUserVideoPlan();
            if (var39 != null) {
               var32 = var39.getCompleteStatus();
               if (var32 != null && var32 == 2) {
                  var26 = var7;
                  break label166;
               }
            }

            var26 = false;
         }

         if (var26) {
            var4 = var6;
         } else {
            var4 = 2131623942;
         }

         var28.setImageResource(var4);
         var28 = var17.ivVisualState;
         Integer var25 = var3.getCompleteVideoPlanStatus();
         if (var25 != null && var25 == 2) {
            var4 = var5;
         } else {
            var4 = 2131624021;
         }

         var28.setImageResource(var4);
      } else {
         var22 = var17.clVisual;
         Intrinsics.checkNotNullExpressionValue(var22, "bindingBV.clVisual");
         ViewKt.gone((View)var22);
      }

      if (var1 != null) {
         BaseQuickAdapter var20 = (BaseQuickAdapter)var1;
         View var29 = var17.getRoot();
         Intrinsics.checkNotNullExpressionValue(var29, "bindingBV.root");
         BaseQuickAdapter.addFooterView$default(var20, var29, 0, 0, 6, (Object)null);
      }

   }

   private final void setReadPlan(WeekPlanCnAdapter var1, ReadPlan var2) {
      if (var1 != null) {
         var1.removeAllFooterView();
      }

      if (Intrinsics.areEqual(var2.getHasArticlePlan(), true) || Intrinsics.areEqual(var2.getHasExercisePlan(), true)) {
         LayoutInflater var11 = LayoutInflater.from(this.getContext());
         String var10 = null;
         FooterWeekPlanDetailBinding var21 = FooterWeekPlanDetailBinding.inflate(var11, (ViewGroup)null, false);
         Intrinsics.checkNotNullExpressionValue(var21, "inflate(LayoutInflater.from(context), null, false)");
         boolean var9 = Intrinsics.areEqual(var2.getHasExercisePlan(), true);
         int var4 = 2131623941;
         int var3;
         Integer var26;
         if (!var9) {
            Group var12 = var21.groupExercises;
            Intrinsics.checkNotNullExpressionValue(var12, "bindingRead.groupExercises");
            ViewKt.gone((View)var12);
         } else {
            ExercisePlan var13;
            TextView var22;
            label138: {
               var22 = var21.tvExercisesNum;
               var13 = var2.getExercisePlan();
               if (var13 != null) {
                  var26 = var13.getPlanExamNum();
                  if (var26 != null) {
                     var3 = var26;
                     break label138;
                  }
               }

               var3 = 0;
            }

            boolean var17;
            ImageView var23;
            label133: {
               var22.setText((CharSequence)this.getString(2131820926, new Object[]{var3}));
               var23 = var21.ivStateExercises;
               var13 = var2.getExercisePlan();
               if (var13 != null) {
                  var26 = var13.getCompleteStatus();
                  if (var26 != null && var26 == 2) {
                     var17 = true;
                     break label133;
                  }
               }

               var17 = false;
            }

            if (var17) {
               var3 = 2131623941;
            } else {
               var3 = 2131623942;
            }

            var23.setImageResource(var3);
         }

         ImageView var19;
         TextView var20;
         if (!Intrinsics.areEqual(var2.getHasArticlePlan(), true)) {
            Group var18 = var21.groupArticle;
            Intrinsics.checkNotNullExpressionValue(var18, "bindingRead.groupArticle");
            ViewKt.gone((View)var18);
            var19 = var21.ivArticleReadNum;
            Intrinsics.checkNotNullExpressionValue(var19, "bindingRead.ivArticleReadNum");
            ViewKt.gone((View)var19);
            var20 = var21.tvArticleReadNum;
            Intrinsics.checkNotNullExpressionValue(var20, "bindingRead.tvArticleReadNum");
            ViewKt.gone((View)var20);
            var19 = var21.ivStateArticleRead;
            Intrinsics.checkNotNullExpressionValue(var19, "bindingRead.ivStateArticleRead");
            ViewKt.gone((View)var19);
            var19 = var21.ivArticleNoteNum;
            Intrinsics.checkNotNullExpressionValue(var19, "bindingRead.ivArticleNoteNum");
            ViewKt.gone((View)var19);
            var20 = var21.tvArticleNoteNum;
            Intrinsics.checkNotNullExpressionValue(var20, "bindingRead.tvArticleNoteNum");
            ViewKt.gone((View)var20);
            var19 = var21.ivStateArticleNote;
            Intrinsics.checkNotNullExpressionValue(var19, "bindingRead.ivStateArticleNote");
            ViewKt.gone((View)var19);
         } else {
            ArticlePlan var25 = var2.getArticlePlan();
            if (var25 != null) {
               Long var28 = var25.getPlanReadTime();
               long var5 = 0L;
               long var7;
               if (var28 != null) {
                  var7 = var28;
               } else {
                  var7 = 0L;
               }

               label148: {
                  Long var24;
                  if (var7 > 0L) {
                     var26 = var25.getPlanReadNum();
                     if (var26 != null) {
                        var3 = var26;
                     } else {
                        var3 = 0;
                     }

                     if (var3 > 0) {
                        var24 = var25.getPlanReadTime();
                        if (var24 != null) {
                           var5 = var24;
                        }

                        var10 = this.getString(2131820919, new Object[]{UtilKt.convertSecondsToHoursMinutes(var5), var25.getPlanReadNum()});
                        break label148;
                     }
                  }

                  var28 = var25.getPlanReadTime();
                  if (var28 != null) {
                     var7 = var28;
                  } else {
                     var7 = 0L;
                  }

                  if (var7 > 0L) {
                     var24 = var25.getPlanReadTime();
                     if (var24 != null) {
                        var5 = var24;
                     }

                     var10 = this.getString(2131820918, new Object[]{UtilKt.convertSecondsToHoursMinutes(var5)});
                  } else {
                     var26 = var25.getPlanReadNum();
                     if (var26 != null) {
                        var3 = var26;
                     } else {
                        var3 = 0;
                     }

                     if (var3 > 0) {
                        var10 = this.getString(2131820917, new Object[]{var25.getPlanReadNum()});
                     } else {
                        String var30 = (String)null;
                     }
                  }
               }

               Integer var29;
               if (var10 == null) {
                  var19 = var21.ivArticleReadNum;
                  Intrinsics.checkNotNullExpressionValue(var19, "bindingRead.ivArticleReadNum");
                  ViewKt.gone((View)var19);
                  var20 = var21.tvArticleReadNum;
                  Intrinsics.checkNotNullExpressionValue(var20, "bindingRead.tvArticleReadNum");
                  ViewKt.gone((View)var20);
                  var19 = var21.ivStateArticleRead;
                  Intrinsics.checkNotNullExpressionValue(var19, "bindingRead.ivStateArticleRead");
                  ViewKt.gone((View)var19);
               } else {
                  var21.tvArticleReadNum.setText((CharSequence)var10);
                  ImageView var31 = var21.ivStateArticleRead;
                  var29 = var25.getCompleteArticleStatus();
                  if (var29 != null && var29 == 2) {
                     var3 = 2131623941;
                  } else {
                     var3 = 2131623942;
                  }

                  var31.setImageResource(var3);
               }

               var29 = var25.getPlanNoteNum();
               if (var29 != null) {
                  var3 = var29;
               } else {
                  var3 = 0;
               }

               if (var3 == 0) {
                  var19 = var21.ivArticleNoteNum;
                  Intrinsics.checkNotNullExpressionValue(var19, "bindingRead.ivArticleNoteNum");
                  ViewKt.gone((View)var19);
                  var20 = var21.tvArticleNoteNum;
                  Intrinsics.checkNotNullExpressionValue(var20, "bindingRead.tvArticleNoteNum");
                  ViewKt.gone((View)var20);
                  var19 = var21.ivStateArticleNote;
                  Intrinsics.checkNotNullExpressionValue(var19, "bindingRead.ivStateArticleNote");
                  ViewKt.gone((View)var19);
               } else {
                  var21.tvArticleNoteNum.setText((CharSequence)this.getString(2131820915, new Object[]{var25.getPlanNoteNum()}));
                  var19 = var21.ivStateArticleNote;
                  Integer var27 = var25.getCompleteNoteStatus();
                  if (var27 != null && var27 == 2) {
                     var3 = var4;
                  } else {
                     var3 = 2131623942;
                  }

                  var19.setImageResource(var3);
               }
            }
         }

         var19 = var21.ivState;
         Integer var15 = var2.getCompleteReadPlanStatus();
         if (var15 != null && var15 == 2) {
            var3 = 2131624020;
         } else {
            var3 = 2131624021;
         }

         var19.setImageResource(var3);
         if (var1 != null) {
            BaseQuickAdapter var14 = (BaseQuickAdapter)var1;
            View var16 = var21.getRoot();
            Intrinsics.checkNotNullExpressionValue(var16, "bindingRead.root");
            BaseQuickAdapter.addFooterView$default(var14, var16, 0, 0, 6, (Object)null);
         }

      }
   }

   private final void showEmptyContent() {
      Group var1 = ((FragmentPlanWeekBinding)this.getBinding()).groupRoot;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.groupRoot");
      ViewKt.gone((View)var1);
      ImageView var2 = ((FragmentPlanWeekBinding)this.getBinding()).ivEmptyAdd;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivEmptyAdd");
      ViewKt.visible((View)var2);
      var2 = ((FragmentPlanWeekBinding)this.getBinding()).ivEmpty;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivEmpty");
      ViewKt.visible((View)var2);
   }

   private final void showGuideView() {
      GuideShowBean var6 = (GuideShowBean)CollectionsKt.firstOrNull(CollectionsKt.reversed((Iterable)CollectionsKt.distinct((Iterable)this.guideShowList)));
      if (var6 != null) {
         FragmentActivity var4 = this.getActivity();
         if (var4 != null) {
            String var5 = (String)this.guideJsonList.get(var6.getGuideValue());
            boolean var2 = var6.getRemoved();
            boolean var3 = var6.getEverShow();
            int var1 = var6.getRepeatCount();
            UtilKt.addLottieGuideView$default((Activity)var4, var5, (String)null, (Function0)(new Function0<Unit>(this, var6) {
               final GuideShowBean $guideShowBean;
               final PlanWeekFragment this$0;

               {
                  this.this$0 = var1;
                  this.$guideShowBean = var2;
               }

               public final void invoke() {
                  this.this$0.guideShowList.remove(this.$guideShowBean);
                  this.this$0.showGuideView();
                  if (this.$guideShowBean.getGuideValue() == 2) {
                     this.this$0.getViewModel().updatePopWindow(7);
                  }

               }
            }), (Function0)null, 0.0F, var3, var1, var2, 26, (Object)null);
         }
      }

   }

   private final void toAdd() {
      List var5 = this.weekPlanProductInfoVo;
      WeekPlanProductInfoVo var3 = null;
      Object var4 = null;
      if (var5 != null) {
         Iterator var10 = ((Iterable)var5).iterator();

         boolean var1;
         Object var8;
         do {
            var8 = var4;
            if (!var10.hasNext()) {
               break;
            }

            var8 = var10.next();
            WeekPlanProductInfoVo var6 = (WeekPlanProductInfoVo)var8;
            Boolean var7 = var6.getExpired();
            boolean var2 = false;
            var1 = var2;
            if (Intrinsics.areEqual(var7, false)) {
               var1 = var2;
               if (Intrinsics.areEqual(var6.getAllowShow(), true)) {
                  var1 = true;
               }
            }
         } while(!var1);

         var3 = (WeekPlanProductInfoVo)var8;
      }

      if (var3 != null) {
         this.startActivity(new Intent((Context)this.requireActivity(), AddWeekPlanActivity.class));
      } else {
         Context var9 = this.getContext();
         if (var9 != null) {
            (new DeskTopCommonDialog(var9, this.getResources().getString(2131820856), 2131820857, (SpannableStringBuilder)null, 0, true, false, false, (String)null, (String)null, this.getResources().getString(2131820780), false, false, 0, 0, (String)null, (String)null, 130008, (DefaultConstructorMarker)null)).show();
         }
      }

   }

   private final void toEditOrAdd(ImageView var1, ImageView var2) {
      Object var12 = var1.getTag();
      Intrinsics.checkNotNull(var12, "null cannot be cast to non-null type com.tpln.clauncher.bean.SubjectPlanRecent");
      SubjectPlanRecent var11 = (SubjectPlanRecent)var12;
      var12 = var2.getTag();
      boolean var8 = var12 instanceof SubjectPlanRecent;
      Object var10 = null;
      SubjectPlanRecent var13;
      if (var8) {
         var13 = (SubjectPlanRecent)var12;
      } else {
         var13 = null;
      }

      SubjectPlanRecent var9 = var13;
      if (var13 == null) {
         var9 = null;
      }

      Integer var14 = var11.getSubjectType();
      boolean var7 = false;
      int var3;
      if (var14 != null) {
         var3 = var14;
      } else {
         var3 = 0;
      }

      if (!this.checkExpired(var3)) {
         List var15;
         Iterable var16;
         Iterator var17;
         boolean var18;
         Integer var22;
         label163: {
            if (var9 != null) {
               var15 = var9.getResourcePlans();
               if (var15 != null) {
                  label183: {
                     var16 = (Iterable)var15;
                     if (!(var16 instanceof Collection) || !((Collection)var16).isEmpty()) {
                        var17 = var16.iterator();

                        while(var17.hasNext()) {
                           var22 = ((ResourcePlanRecent)var17.next()).getSubjectPlanProgress();
                           if (var22 != null) {
                              var3 = var22;
                           } else {
                              var3 = 0;
                           }

                           if (var3 != 0) {
                              var18 = true;
                           } else {
                              var18 = false;
                           }

                           if (var18) {
                              var18 = true;
                              break label183;
                           }
                        }
                     }

                     var18 = false;
                  }

                  if (var18) {
                     var18 = true;
                     break label163;
                  }
               }
            }

            var18 = false;
         }

         boolean var19;
         label143: {
            var15 = var11.getResourcePlans();
            if (var15 != null) {
               label184: {
                  var16 = (Iterable)var15;
                  if (!(var16 instanceof Collection) || !((Collection)var16).isEmpty()) {
                     var17 = var16.iterator();

                     while(var17.hasNext()) {
                        var22 = ((ResourcePlanRecent)var17.next()).getSubjectPlanProgress();
                        int var4;
                        if (var22 != null) {
                           var4 = var22;
                        } else {
                           var4 = 0;
                        }

                        if (var4 != 0) {
                           var19 = true;
                        } else {
                           var19 = false;
                        }

                        if (var19) {
                           var19 = true;
                           break label184;
                        }
                     }
                  }

                  var19 = false;
               }

               if (var19) {
                  var19 = true;
                  break label143;
               }
            }

            var19 = false;
         }

         boolean var5;
         Collection var20;
         label124: {
            if (this.createPlantPopWindowState) {
               var20 = (Collection)var11.getResourcePlans();
               if (var20 != null && !var20.isEmpty()) {
                  var5 = false;
               } else {
                  var5 = true;
               }

               if (var5 && var18 && this.mPlanStatus != 0) {
                  var8 = true;
                  break label124;
               }
            }

            var8 = false;
         }

         var5 = var7;
         if (this.editPlantPopWindowState) {
            var20 = (Collection)var11.getResourcePlans();
            boolean var6;
            if (var20 != null && !var20.isEmpty()) {
               var6 = false;
            } else {
               var6 = true;
            }

            var5 = var7;
            if (!var6) {
               label179: {
                  if (!var19) {
                     var5 = var7;
                     if (!var18) {
                        break label179;
                     }
                  }

                  var5 = var7;
                  if (this.mPlanStatus != 0) {
                     var5 = true;
                  }
               }
            }
         }

         var22 = 4;
         ((Number)var22).intValue();
         var14 = (Integer)var10;
         if (var8) {
            var14 = var22;
         }

         if (var14 != null) {
            var3 = var14;
         } else {
            var3 = 5;
         }

         if (!var8 && !var5) {
            this.jumpAddWeekPan(var11, var2);
         } else {
            Context var21 = this.getContext();
            if (var21 != null) {
               (new ConfirmTipDialog(var21)).setOnCancelListener((Function1)(new Function1<Boolean, Unit>(var8, this, var3) {
                  final boolean $create;
                  final int $type;
                  final PlanWeekFragment this$0;

                  {
                     this.$create = var1;
                     this.this$0 = var2;
                     this.$type = var3;
                  }

                  public final void invoke(boolean var1) {
                     if (var1) {
                        if (this.$create) {
                           this.this$0.createPlantPopWindowState = false;
                        } else {
                           this.this$0.editPlantPopWindowState = false;
                        }

                        this.this$0.getViewModel().updatePopWindow(this.$type);
                     }

                  }
               })).setOnConfirmListener((Function1)(new Function1<Boolean, Unit>(var8, this, var3, var11, var2) {
                  final boolean $create;
                  final ImageView $iv2;
                  final SubjectPlanRecent $sp;
                  final int $type;
                  final PlanWeekFragment this$0;

                  {
                     this.$create = var1;
                     this.this$0 = var2;
                     this.$type = var3;
                     this.$sp = var4;
                     this.$iv2 = var5;
                  }

                  public final void invoke(boolean var1) {
                     if (var1) {
                        if (this.$create) {
                           this.this$0.createPlantPopWindowState = false;
                        } else {
                           this.this$0.editPlantPopWindowState = false;
                        }

                        this.this$0.getViewModel().updatePopWindow(this.$type);
                     }

                     this.this$0.jumpAddWeekPan(this.$sp, this.$iv2);
                  }
               })).buildPlantContent(var8).show();
            }
         }
      }

   }

   private final void turnToOther(View var1) {
      boolean var2;
      Integer var3;
      label43: {
         var3 = (Integer)var1.getTag();
         List var5 = this.weekPlanProductInfoVo;
         if (var5 != null) {
            Iterator var4 = ((Iterable)var5).iterator();

            Object var6;
            do {
               if (!var4.hasNext()) {
                  var6 = null;
                  break;
               }

               var6 = var4.next();
            } while(!Intrinsics.areEqual(((WeekPlanProductInfoVo)var6).getSubjectType(), var3));

            WeekPlanProductInfoVo var7 = (WeekPlanProductInfoVo)var6;
            if (var7 != null) {
               var2 = Intrinsics.areEqual(var7.getExpired(), true);
               break label43;
            }
         }

         var2 = false;
      }

      if (var2) {
         UIExtsKt.toast((Fragment)this, 2131821449);
      } else {
         if (var3 != null && var3 == 24) {
            LDBus.INSTANCE.sendSpecial("AppClick", "com.tpln.textwins");
         } else if (var3 != null && var3 == 105) {
            LDBus.INSTANCE.sendSpecial("AppClick", "com.ReadApp.client");
         }

      }
   }

   public WeekPlanViewModel bindVm() {
      return this.getViewModel();
   }

   public final void clearAnim(View var1) {
      Intrinsics.checkNotNullParameter(var1, "view");
      var1.clearAnimation();
   }

   public int getLayoutId() {
      return 2131493030;
   }

   public void initData() {
      this.getViewModel().getPopWindow(7);
      this.getViewModel().getPopWindow(4);
      this.getViewModel().getPopWindow(5);
   }

   public void initObserve() {
      LiveData var2 = this.getViewModel().getPopWindowResult();
      LifecycleOwner var1 = (LifecycleOwner)this;
      var2.observe(var1, new PlanWeekFragment$$ExternalSyntheticLambda1((Function1)(new Function1<Pair<? extends Integer, ? extends Boolean>, Unit>(this) {
         final PlanWeekFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Pair<Integer, Boolean> var1) {
            if (((Number)var1.getFirst()).intValue() == 7 && (Boolean)var1.getSecond()) {
               this.this$0.guideShowList.add(new GuideShowBean((ShowType)null, 2, false, true, (String)null, 0, 53, (DefaultConstructorMarker)null));
            } else if (((Number)var1.getFirst()).intValue() == 4) {
               this.this$0.createPlantPopWindowState = (Boolean)var1.getSecond();
            } else if (((Number)var1.getFirst()).intValue() == 5) {
               this.this$0.editPlantPopWindowState = (Boolean)var1.getSecond();
            }

         }
      })));
      BaseViewModel var3 = (BaseViewModel)this.getViewModel();
      if (var3.getMData().get("get_weekly_plan_authority") != null) {
         var3.getMData().remove("get_weekly_plan_authority");
      }

      MutableLiveData var4 = new MutableLiveData();
      ((Map)var3.getMData()).put("get_weekly_plan_authority", var4);
      var4.observe(var1, new PlanWeekFragment$$ExternalSyntheticLambda4((Function1)(new Function1<Result<? extends WeeklyPlanAuthorityBean>, Unit>(this) {
         final PlanWeekFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<WeeklyPlanAuthorityBean> var1) {
            boolean var2 = var1 instanceof Result.Success;
            Object var3 = null;
            if (var2) {
               PlanWeekFragment var4 = this.this$0;
               WeeklyPlanAuthorityBean var5 = (WeeklyPlanAuthorityBean)((Result.Success)var1).getData();
               List var6 = (List)var3;
               if (var5 != null) {
                  var6 = var5.getWeekPlanProductInfoVo();
               }

               var4.weekPlanProductInfoVo = var6;
               this.this$0.getViewModel().getDailyPlan(this.this$0.mCurrentPlanId);
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Fragment)this.this$0, ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
               this.this$0.showEmptyContent();
            }

         }
      })));
      BaseViewModel var5 = (BaseViewModel)this.getViewModel();
      if (var5.getMData().get("recent_week_plan") != null) {
         var5.getMData().remove("recent_week_plan");
      }

      MutableLiveData var6 = new MutableLiveData();
      ((Map)var5.getMData()).put("recent_week_plan", var6);
      var6.observe(var1, new PlanWeekFragment$$ExternalSyntheticLambda2((Function1)(new Function1<Result<? extends WeekPlanRecent>, Unit>(this) {
         final PlanWeekFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<WeekPlanRecent> var1) {
            boolean var6 = var1 instanceof Result.Success;
            byte var3 = 0;
            if (var6) {
               boolean var2;
               Result.Success var14;
               label71: {
                  var14 = (Result.Success)var1;
                  WeekPlanRecent var7 = (WeekPlanRecent)var14.getData();
                  if (var7 != null) {
                     List var20 = var7.getSubjectPlans();
                     if (var20 != null && ((Collection)var20).isEmpty() ^ true) {
                        var2 = true;
                        break label71;
                     }
                  }

                  var2 = false;
               }

               if (!var2) {
                  this.this$0.showEmptyContent();
                  return;
               }

               WeekPlanRecent var10 = (WeekPlanRecent)var14.getData();
               if (var10 != null) {
                  PlanWeekFragment var9 = this.this$0;
                  var9.weekPlanRecent = var10;
                  Long var15 = var10.getPlanId();
                  long var4;
                  if (var15 != null) {
                     var4 = var15;
                  } else {
                     var4 = 0L;
                  }

                  var9.mCurrentPlanId = var4;
                  var9.getViewModel().getPreviousNextWeeklyPlan(var9.mCurrentPlanId);
                  var9.mCurrentPlanStartTime = var10.getStartTime();
                  var9.mCurrentPlanEndTime = var10.getEndTime();
                  TextView var12 = ((FragmentPlanWeekBinding)var9.getBinding()).tvWeekPlanDate;
                  StringBuilder var11 = new StringBuilder();
                  DateUtil var13 = DateUtil.INSTANCE;
                  String var8 = var10.getStartTime();
                  String var21 = "";
                  String var16 = var8;
                  if (var8 == null) {
                     var16 = "";
                  }

                  var11.append(DateUtil.getStringByFormat(var13.getDateByFormat(var16, "yyyy-MM-dd HH:mm:ss"), "MM/dd"));
                  var11.append('-');
                  DateUtil var23 = DateUtil.INSTANCE;
                  var16 = var10.getEndTime();
                  if (var16 == null) {
                     var16 = var21;
                  }

                  var11.append(DateUtil.getStringByFormat(var23.getDateByFormat(var16, "yyyy-MM-dd HH:mm:ss"), "MM/dd"));
                  var12.setText((CharSequence)var11.toString());
                  Integer var18 = var10.getCompleteStatus();
                  int var17 = var3;
                  if (var18 != null) {
                     var17 = var18;
                  }

                  var9.mPlanStatus = var17;
                  ImageView var19 = ((FragmentPlanWeekBinding)var9.getBinding()).ivPlanState;
                  Integer var22 = var10.getCompleteStatus();
                  var17 = 2131624025;
                  if (var22 == null || var22 != 0) {
                     if (var22 != null && var22 == 1) {
                        var17 = 2131624022;
                     } else if (var22 != null && var22 == 2) {
                        var17 = 2131624023;
                     } else if (var22 != null && var22 == 3) {
                        var17 = 2131624024;
                     }
                  }

                  var19.setImageResource(var17);
                  var9.handleSubject(var10.getSubjectPlans());
               }
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Fragment)this.this$0, ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
               this.this$0.showEmptyContent();
            }

         }
      })));
      var3 = (BaseViewModel)this.getViewModel();
      if (var3.getMData().get("recent_week_plan_previous_next") != null) {
         var3.getMData().remove("recent_week_plan_previous_next");
      }

      var4 = new MutableLiveData();
      ((Map)var3.getMData()).put("recent_week_plan_previous_next", var4);
      var4.observe(var1, new PlanWeekFragment$$ExternalSyntheticLambda0((Function1)(new Function1<Result<? extends PlanSwitchBean>, Unit>(this) {
         final PlanWeekFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<PlanSwitchBean> var1) {
            boolean var7 = var1 instanceof Result.Success;
            PlanMenuVo var8 = null;
            long var5 = 0L;
            if (var7) {
               PlanSwitchBean var10 = (PlanSwitchBean)((Result.Success)var1).getData();
               if (var10 != null) {
                  PlanWeekFragment var9 = this.this$0;
                  PlanMenuVo var12 = var10.getLastMenu();
                  Long var13;
                  if (var12 != null) {
                     var13 = var12.getPlanId();
                  } else {
                     var13 = null;
                  }

                  long var3;
                  if (var13 == null) {
                     var9.mPrevPlanId = 0L;
                     ((FragmentPlanWeekBinding)var9.getBinding()).ivWeekPrev.setImageResource(2131623998);
                     ((FragmentPlanWeekBinding)var9.getBinding()).tvWeekPrev.setTextColor(ContextCompat.getColor(var9.requireContext(), 2131099717));
                  } else {
                     var13 = var10.getLastMenu().getPlanId();
                     if (var13 != null) {
                        var3 = var13;
                     } else {
                        var3 = 0L;
                     }

                     var9.mPrevPlanId = var3;
                     ((FragmentPlanWeekBinding)var9.getBinding()).ivWeekPrev.setImageResource(2131623997);
                     ((FragmentPlanWeekBinding)var9.getBinding()).tvWeekPrev.setTextColor(ContextCompat.getColor(var9.requireContext(), 2131100118));
                  }

                  PlanMenuVo var11 = var10.getNextMenu();
                  var13 = var8;
                  if (var11 != null) {
                     var13 = var11.getPlanId();
                  }

                  if (var13 == null) {
                     var9.mNextPlanId = 0L;
                     ((FragmentPlanWeekBinding)var9.getBinding()).ivWeekNext.setImageResource(2131623996);
                     ((FragmentPlanWeekBinding)var9.getBinding()).tvWeekNext.setTextColor(ContextCompat.getColor(var9.requireContext(), 2131099717));
                  } else {
                     var13 = var10.getNextMenu().getPlanId();
                     var3 = var5;
                     if (var13 != null) {
                        var3 = var13;
                     }

                     var9.mNextPlanId = var3;
                     ((FragmentPlanWeekBinding)var9.getBinding()).ivWeekNext.setImageResource(2131623995);
                     ((FragmentPlanWeekBinding)var9.getBinding()).tvWeekNext.setTextColor(ContextCompat.getColor(var9.requireContext(), 2131100118));
                  }

                  var8 = var10.getCurrentMenu();
                  if (var8 != null) {
                     int var2 = Calendar.getInstance().get(1);
                     Integer var14 = var8.getPlanYear();
                     String var15;
                     if (var14 != null && var2 == var14) {
                        var15 = var9.getString(2131821451, new Object[]{String.valueOf(var8.getPlanMonth()), String.valueOf(var8.getSeq())});
                     } else {
                        var15 = var9.getString(2131821450, new Object[]{String.valueOf(var8.getPlanYear()), String.valueOf(var8.getPlanMonth()), String.valueOf(var8.getSeq())});
                     }

                     ((FragmentPlanWeekBinding)var9.getBinding()).tvWeekTitle.setText((CharSequence)var15);
                     WeekPlanRecent var16 = var9.weekPlanRecent;
                     if (var16 != null) {
                        ImageView var17;
                        if (var16.getHaveComment() == 1) {
                           var17 = ((FragmentPlanWeekBinding)var9.getBinding()).ivComment;
                           Intrinsics.checkNotNullExpressionValue(var17, "binding.ivComment");
                           ViewKt.visible((View)var17);
                        } else {
                           var17 = ((FragmentPlanWeekBinding)var9.getBinding()).ivComment;
                           Intrinsics.checkNotNullExpressionValue(var17, "binding.ivComment");
                           ViewKt.gone((View)var17);
                        }
                     }
                  }
               }
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Fragment)this.this$0, ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
               this.this$0.mPrevPlanId = 0L;
               ((FragmentPlanWeekBinding)this.this$0.getBinding()).ivWeekPrev.setImageResource(2131623998);
               ((FragmentPlanWeekBinding)this.this$0.getBinding()).tvWeekPrev.setTextColor(ContextCompat.getColor(this.this$0.requireContext(), 2131099717));
               this.this$0.mNextPlanId = 0L;
               ((FragmentPlanWeekBinding)this.this$0.getBinding()).ivWeekNext.setImageResource(2131623996);
               ((FragmentPlanWeekBinding)this.this$0.getBinding()).tvWeekNext.setTextColor(ContextCompat.getColor(this.this$0.requireContext(), 2131099717));
            }

         }
      })));
      var3 = (BaseViewModel)this.getViewModel();
      if (var3.getMData().get("get_weekly_plans_by_month") != null) {
         var3.getMData().remove("get_weekly_plans_by_month");
      }

      var4 = new MutableLiveData();
      ((Map)var3.getMData()).put("get_weekly_plans_by_month", var4);
      var4.observe(var1, new PlanWeekFragment$$ExternalSyntheticLambda3((Function1)(new Function1<Result<? extends List<? extends YearWeekInfo>>, Unit>(this) {
         final PlanWeekFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<? extends List<YearWeekInfo>> var1) {
            if (var1 instanceof Result.Success) {
               List var2 = (List)((Result.Success)var1).getData();
               if (var2 != null) {
                  PlanWeekFragment var4 = this.this$0;
                  FragmentActivity var3 = var4.requireActivity();
                  Intrinsics.checkNotNullExpressionValue(var3, "requireActivity()");
                  (new AllWeekPlanDialog(var3, var2, var4.mCurrentPlanId, (Function1)(new Function1<WeekPlanInfo, Unit>(var4) {
                     final PlanWeekFragment this$0;

                     {
                        this.this$0 = var1;
                     }

                     public final void invoke(WeekPlanInfo var1) {
                        Intrinsics.checkNotNullParameter(var1, "wp");
                        this.this$0.getViewModel().getDailyPlan(var1.getPlanId());
                     }
                  }))).show();
               }
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Fragment)this.this$0, ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
   }

   public void initView() {
      Bundle var3 = this.getArguments();
      if (var3 != null) {
         String var4 = var3.getString("planId", "0L");
         Intrinsics.checkNotNullExpressionValue(var4, "it.getString(kPlanId, \"0L\")");
         Long var6 = StringsKt.toLongOrNull(var4);
         long var1;
         if (var6 != null) {
            var1 = var6;
         } else {
            var1 = 0L;
         }

         this.mCurrentPlanId = var1;
         this.showCreateFinish = var3.getBoolean("show_create_finish");
      }

      FragmentPlanWeekBinding var5 = (FragmentPlanWeekBinding)this.getBinding();
      ViewKt.clickDelay$default((View)var5.tvWeekPrev, (Function1)(new Function1<TextView, Unit>(this) {
         final PlanWeekFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (this.this$0.mPrevPlanId != 0L) {
               this.this$0.getViewModel().getDailyPlan(this.this$0.mPrevPlanId);
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var5.tvWeekNext, (Function1)(new Function1<TextView, Unit>(this) {
         final PlanWeekFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (this.this$0.mNextPlanId != 0L) {
               this.this$0.getViewModel().getDailyPlan(this.this$0.mNextPlanId);
            }

         }
      }), 0, 0, false, 14, (Object)null);
      var5.rvResourceFirst.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager(this.requireContext())));
      var5.rvResourceSec.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager(this.requireContext())));
      ViewKt.clickDelay$default((View)var5.ivWeekPlanAdd, (Function1)(new Function1<ImageView, Unit>(this) {
         final PlanWeekFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.toAdd();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditFirst, (Function1)(new Function1<ImageView, Unit>(this) {
         final PlanWeekFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            PlanWeekFragment var2 = this.this$0;
            ImageView var3 = ((FragmentPlanWeekBinding)var2.getBinding()).ivSubjectEditSec;
            Intrinsics.checkNotNullExpressionValue(var3, "binding.ivSubjectEditSec");
            var2.toEditOrAdd(var1, var3);
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((FragmentPlanWeekBinding)this.getBinding()).ivSubjectEditSec, (Function1)(new Function1<ImageView, Unit>(this) {
         final PlanWeekFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            PlanWeekFragment var2 = this.this$0;
            ImageView var3 = ((FragmentPlanWeekBinding)var2.getBinding()).ivSubjectEditFirst;
            Intrinsics.checkNotNullExpressionValue(var3, "binding.ivSubjectEditFirst");
            var2.toEditOrAdd(var1, var3);
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((FragmentPlanWeekBinding)this.getBinding()).tvSubjectNameFirst, (Function1)(new Function1<TextView, Unit>(this) {
         final PlanWeekFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.turnToOther((View)var1);
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((FragmentPlanWeekBinding)this.getBinding()).tvSubjectNameSec, (Function1)(new Function1<TextView, Unit>(this) {
         final PlanWeekFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.turnToOther((View)var1);
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((FragmentPlanWeekBinding)this.getBinding()).ivEmptyAdd, (Function1)(new Function1<ImageView, Unit>(this) {
         final PlanWeekFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.toAdd();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((FragmentPlanWeekBinding)this.getBinding()).tvWeekTitle, (Function1)(new Function1<TextView, Unit>(this) {
         final PlanWeekFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getViewModel().listUserPlanMenu();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((FragmentPlanWeekBinding)this.getBinding()).ivComment, (Function1)(new Function1<ImageView, Unit>(this) {
         final PlanWeekFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Context var5 = this.this$0.getContext();
            if (var5 != null) {
               WeekPlanRecent var4 = this.this$0.weekPlanRecent;
               if (var4 != null) {
                  Long var6 = var4.getPlanId();
                  if (var6 != null) {
                     long var2 = ((Number)var6).longValue();
                     (new CommentMessageDialog(var5)).setPlanId(var2).changeCommentWeekMode().show();
                  }
               }
            }

         }
      }), 0, 0, false, 14, (Object)null);
   }

   public void onStart() {
      super.onStart();
      if (this.weekPlanProductInfoVo == null) {
         this.getViewModel().getWeeklyPlanAuthority();
      } else {
         this.getViewModel().getDailyPlan(this.mCurrentPlanId);
      }

   }

   public final void refreshData() {
      if (this.weekPlanProductInfoVo != null) {
         this.getViewModel().getDailyPlan(this.mCurrentPlanId);
      }

   }

   @Metadata(
      d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"},
      d2 = {"Lcom/tpln/clauncher/fragment/PlanWeekFragment$Companion;", "", "()V", "kPlanId", "", "kShowCreateFinish", "newInstance", "Lcom/tpln/clauncher/fragment/PlanWeekFragment;", "planId", "showFinish", "", "app_tclRelease"},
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
      public static PlanWeekFragment newInstance$default(Companion var0, String var1, boolean var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         return var0.newInstance(var1, var2);
      }

      @JvmStatic
      public final PlanWeekFragment newInstance(String var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "planId");
         PlanWeekFragment var3 = new PlanWeekFragment();
         Bundle var4 = new Bundle();
         var4.putString("planId", var1);
         var4.putBoolean("show_create_finish", var2);
         var3.setArguments(var4);
         return var3;
      }
   }
}
