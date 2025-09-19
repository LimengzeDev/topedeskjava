package com.tpln.clauncher.fragment;

import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.clauncher.activity.AddWeekPlanActivity;
import com.tpln.clauncher.bean.ModuleInfoVo;
import com.tpln.clauncher.bean.SubjectItemBean;
import com.tpln.clauncher.bean.SubjectModuleBean;
import com.tpln.clauncher.bean.SubjectPlan;
import com.tpln.clauncher.bean.SubjectWeekBean;
import com.tpln.clauncher.bean.UnitBean;
import com.tpln.clauncher.databinding.FragmentPlanContentSelectBinding;
import com.tpln.clauncher.viewmodel.AddDailyPlanViewModel;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.desktop_login.base.DeskTopUiStateFragment;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmStatic;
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

@Metadata(
   d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b*\u0002\u0005\u001c\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001;B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020*H\u0016J\b\u0010.\u001a\u00020*H\u0016J\b\u0010/\u001a\u00020*H\u0002J\b\u00100\u001a\u00020*H\u0002J\b\u00101\u001a\u00020*H\u0016J<\u00102\u001a\u00020*2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\r2\u0006\u00106\u001a\u0002042\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u00107\u001a\u00020\r2\b\b\u0002\u00108\u001a\u00020\rJ\u0006\u00109\u001a\u00020*J\b\u0010:\u001a\u00020*H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\t\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b\"\u0010#¨\u0006<"},
   d2 = {"Lcom/tpln/clauncher/fragment/PlanContentSelectFragment;", "Lcom/tpln/desktop_login/base/DeskTopUiStateFragment;", "Lcom/tpln/clauncher/databinding/FragmentPlanContentSelectBinding;", "()V", "adapter", "com/tpln/clauncher/fragment/PlanContentSelectFragment$adapter$2$1", "getAdapter", "()Lcom/tpln/clauncher/fragment/PlanContentSelectFragment$adapter$2$1;", "adapter$delegate", "Lkotlin/Lazy;", "currentSource", "Lcom/tpln/clauncher/bean/UnitBean;", "planId", "", "pressCode", "pressId", "selectedSubjectPlanInfo", "Ljava/util/ArrayList;", "Lcom/tpln/clauncher/bean/SubjectPlan;", "Lkotlin/collections/ArrayList;", "sourceList", "", "Lcom/tpln/clauncher/bean/SubjectWeekBean;", "subjectType", "tabList", "Lcom/tpln/clauncher/bean/SubjectItemBean;", "tabSourceList", "tabUnitSelectedListener", "com/tpln/clauncher/fragment/PlanContentSelectFragment$tabUnitSelectedListener$2$1", "getTabUnitSelectedListener", "()Lcom/tpln/clauncher/fragment/PlanContentSelectFragment$tabUnitSelectedListener$2$1;", "tabUnitSelectedListener$delegate", "viewModel", "Lcom/tpln/clauncher/viewmodel/AddDailyPlanViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/AddDailyPlanViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "hideToolTipText", "", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "initData", "initObserve", "initSourceTabs", "initTabs", "initView", "selectAllSource", "allSelect", "", "resourceId", "showModule", "sprintUnit", "moduleCode", "updateAdapter", "updateSelectedList", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PlanContentSelectFragment extends DeskTopUiStateFragment<FragmentPlanContentSelectBinding> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String KDefaultSubjectInfo = "defaultSubjectInfo";
   public static final String KSubjectType = "subjectType";
   public static final String kPlanId = "planId";
   private final Lazy adapter$delegate;
   private UnitBean currentSource;
   private String planId;
   private String pressCode;
   private String pressId;
   private ArrayList<SubjectPlan> selectedSubjectPlanInfo;
   private List<SubjectWeekBean> sourceList;
   private String subjectType;
   private List<SubjectItemBean> tabList;
   private List<UnitBean> tabSourceList;
   private final Lazy tabUnitSelectedListener$delegate;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$9Dbnx_sLtOuvTZbokSwNURlSmGE(Function1 var0, Object var1) {
      initObserve$lambda$2(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$9WNaNioChuaoOlcoEmh02fbMsKU(Function1 var0, Object var1) {
      initObserve$lambda$1(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$nDK1Tzw5ZoOSb1X91i3xB9JjKec(Function1 var0, Object var1) {
      initObserve$lambda$0(var0, var1);
   }

   public PlanContentSelectFragment() {
      // $FF: Couldn't be decompiled
   }

   private final <undefinedtype> getAdapter() {
      return (<undefinedtype>)this.adapter$delegate.getValue();
   }

   private final <undefinedtype> getTabUnitSelectedListener() {
      return (<undefinedtype>)this.tabUnitSelectedListener$delegate.getValue();
   }

   private final AddDailyPlanViewModel getViewModel() {
      return (AddDailyPlanViewModel)this.viewModel$delegate.getValue();
   }

   private final void hideToolTipText(TabLayout.Tab var1) {
      var1.view.setLongClickable(false);
      if (VERSION.SDK_INT > 26) {
         var1.view.setTooltipText((CharSequence)"");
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

   private final void initSourceTabs() {
      ((FragmentPlanContentSelectBinding)this.getBinding()).tabUnit.removeAllTabs();
      ((FragmentPlanContentSelectBinding)this.getBinding()).tabUnit.removeOnTabSelectedListener((TabLayout.OnTabSelectedListener)this.getTabUnitSelectedListener());
      Iterator var2 = ((Iterable)this.tabSourceList).iterator();

      while(var2.hasNext()) {
         UnitBean var3 = (UnitBean)var2.next();
         TabLayout var1 = ((FragmentPlanContentSelectBinding)this.getBinding()).tabUnit;
         TabLayout.Tab var5 = ((FragmentPlanContentSelectBinding)this.getBinding()).tabUnit.newTab().setText((CharSequence)var3.getUnitName());
         Intrinsics.checkNotNullExpressionValue(var5, "this");
         this.hideToolTipText(var5);
         var1.addTab(var5);
      }

      ((FragmentPlanContentSelectBinding)this.getBinding()).tabUnit.addOnTabSelectedListener((TabLayout.OnTabSelectedListener)this.getTabUnitSelectedListener());
      TabLayout.Tab var4 = ((FragmentPlanContentSelectBinding)this.getBinding()).tabUnit.getTabAt(0);
      if (var4 != null) {
         var4.select();
      }

      this.currentSource = (UnitBean)this.tabSourceList.get(0);
   }

   private final void initTabs() {
      ((FragmentPlanContentSelectBinding)this.getBinding()).tabGrade.removeAllTabs();
      Iterator var2 = ((Iterable)this.tabList).iterator();

      for(int var1 = 0; var2.hasNext(); ++var1) {
         Object var3 = var2.next();
         if (var1 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         SubjectItemBean var4 = (SubjectItemBean)var3;
         if (var1 == 0) {
            this.pressCode = var4.getPressCode();
            this.pressId = var4.getPressId();
         }

         TabLayout var6 = ((FragmentPlanContentSelectBinding)this.getBinding()).tabGrade;
         TabLayout.Tab var7 = ((FragmentPlanContentSelectBinding)this.getBinding()).tabGrade.newTab().setText((CharSequence)var4.getPressName());
         Intrinsics.checkNotNullExpressionValue(var7, "this");
         this.hideToolTipText(var7);
         var6.addTab(var7);
      }

      ((FragmentPlanContentSelectBinding)this.getBinding()).tabGrade.addOnTabSelectedListener((TabLayout.OnTabSelectedListener)(new TabLayout.OnTabSelectedListener(this) {
         final PlanContentSelectFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onTabReselected(TabLayout.Tab var1) {
         }

         public void onTabSelected(TabLayout.Tab var1) {
            Intrinsics.checkNotNullParameter(var1, "tab");
            this.this$0.updateSelectedList();
            TextView var2 = new TextView(this.this$0.getContext());
            var2.setText(var1.getText());
            var2.setTextSize(17.0F);
            var2.setTextColor(ContextCompat.getColor(var2.getContext(), 2131099748));
            var2.setGravity(17);
            var1.setCustomView((View)var2);
            PlanContentSelectFragment var3 = this.this$0;
            var3.pressCode = ((SubjectItemBean)var3.tabList.get(var1.getPosition())).getPressCode();
            var3 = this.this$0;
            var3.pressId = ((SubjectItemBean)var3.tabList.get(var1.getPosition())).getPressId();
            this.this$0.getViewModel().listUnit(this.this$0.subjectType, this.this$0.pressId, this.this$0.pressCode);
            SensorsDataAutoTrackHelper.trackTabLayoutSelected(this, var1);
         }

         public void onTabUnselected(TabLayout.Tab var1) {
            if (var1 != null) {
               var1.setCustomView((View)null);
            }

         }
      }));
      TabLayout.Tab var5 = ((FragmentPlanContentSelectBinding)this.getBinding()).tabGrade.getTabAt(0);
      if (var5 != null) {
         var5.select();
      }

      this.getViewModel().listUnit(this.subjectType, this.pressId, this.pressCode);
   }

   @JvmStatic
   public static final PlanContentSelectFragment newInstance(String var0, String var1, ArrayList<SubjectPlan> var2) {
      return Companion.newInstance(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void selectAllSource$default(PlanContentSelectFragment var0, boolean var1, String var2, boolean var3, String var4, String var5, String var6, int var7, Object var8) {
      if ((var7 & 8) != 0) {
         var4 = "";
      }

      if ((var7 & 16) != 0) {
         var5 = "";
      }

      if ((var7 & 32) != 0) {
         var6 = "";
      }

      var0.selectAllSource(var1, var2, var3, var4, var5, var6);
   }

   private final void updateSelectedList() {
      Iterable var6 = (Iterable)this.getAdapter().getData();
      Collection var7 = (Collection)(new ArrayList());
      Iterator var10 = var6.iterator();

      while(var10.hasNext()) {
         Object var9 = var10.next();
         String var8 = ((SubjectWeekBean)var9).getUnitId();
         UnitBean var15 = this.currentSource;
         String var16;
         if (var15 != null) {
            var16 = var15.getUnitId();
         } else {
            var16 = null;
         }

         if (Intrinsics.areEqual(var8, var16)) {
            var7.add(var9);
         }
      }

      Iterator var17 = ((Iterable)((List)var7)).iterator();

      while(true) {
         while(true) {
            while(var17.hasNext()) {
               SubjectWeekBean var20 = (SubjectWeekBean)var17.next();
               boolean var5 = var20.getShowModuleV2();
               boolean var4 = false;
               boolean var3 = false;
               boolean var2 = false;
               boolean var1 = false;
               String var13;
               String var14;
               ArrayList var18;
               Object var19;
               ArrayList var21;
               SubjectPlan var22;
               SubjectPlan var24;
               SubjectPlan var26;
               Iterator var28;
               if (var5) {
                  var28 = ((Iterable)var20.getModuleList()).iterator();

                  do {
                     if (!var28.hasNext()) {
                        var19 = null;
                        break;
                     }

                     var19 = var28.next();
                  } while(!((SubjectModuleBean)var19).getTemporarySelected());

                  if (var19 != null) {
                     var22 = new SubjectPlan((String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (List)null, (List)null, (Long)null, (String)null, 16383, (DefaultConstructorMarker)null);
                     var22.setPressId(var20.getPressId());
                     var22.setPressName(var20.getPressName());
                     var22.setPressCode(var20.getPressCode());
                     var22.setUnitId(var20.getUnitId());
                     var22.setUnitName(var20.getUnitName());
                     var22.setSprintUnit(var20.getSprintUnit());
                     var22.setModuleCode(var20.getModuleCode());
                     var22.setResourceId(var20.getResourceId());
                     var22.setResourceName(var20.getResourceName());
                     var22.setSubjectType(var20.getSubjectType());
                     var22.setUnitPracticeId(var20.getUnitPracticeId());
                     var22.setModuleInfoVos((List)(new ArrayList()));
                     var22.setModuleInfoVosSel((List)(new ArrayList()));
                     Iterator var29 = ((Iterable)var20.getModuleList()).iterator();

                     while(var29.hasNext()) {
                        SubjectModuleBean var32 = (SubjectModuleBean)var29.next();
                        List var35 = var22.getModuleInfoVosSel();
                        String var33;
                        String var34;
                        if (var35 != null) {
                           var14 = var32.getResourceId();
                           var33 = var32.getModuleCode();
                           var13 = var32.getModuleName();
                           var34 = var32.getModulePathCode();
                           var5 = var32.getDisabled();
                           var35.add(new ModuleInfoVo(var14, var33, var13, var34, var32.getTemporarySelected(), var5, var32.getTempUserEditNum(), var32.getMaxNumber(), var32.getMinNumber()));
                        }

                        if (var32.getTemporarySelected()) {
                           var35 = var22.getModuleInfoVos();
                           if (var35 != null) {
                              var34 = var32.getResourceId();
                              var33 = var32.getModuleCode();
                              var13 = var32.getModuleName();
                              var5 = var32.getDisabled();
                              var35.add(new ModuleInfoVo(var34, var33, var13, var32.getModulePathCode(), false, var5, var32.getTempUserEditNum(), 0, 0, 400, (DefaultConstructorMarker)null));
                           }
                        }
                     }

                     var21 = this.selectedSubjectPlanInfo;
                     var2 = var4;
                     if (var21 != null) {
                        var29 = ((Iterable)var21).iterator();

                        while(true) {
                           var2 = var1;
                           if (!var29.hasNext()) {
                              break;
                           }

                           var24 = (SubjectPlan)var29.next();
                           if (Intrinsics.areEqual(var22.getResourceId(), var24.getResourceId())) {
                              var24.setModuleInfoVosSel(var22.getModuleInfoVosSel());
                              var24.setModuleInfoVos(var22.getModuleInfoVos());
                              var1 = true;
                           }
                        }
                     }

                     if (!var2) {
                        var21 = this.selectedSubjectPlanInfo;
                        if (var21 != null) {
                           var21.add(var22);
                        }
                     }
                  } else {
                     var18 = this.selectedSubjectPlanInfo;
                     if (var18 != null) {
                        var28 = ((Iterable)var18).iterator();

                        do {
                           if (!var28.hasNext()) {
                              var19 = null;
                              break;
                           }

                           var19 = var28.next();
                        } while(!Intrinsics.areEqual(((SubjectPlan)var19).getResourceId(), var20.getResourceId()));

                        var26 = (SubjectPlan)var19;
                        if (var26 != null) {
                           var18 = this.selectedSubjectPlanInfo;
                           if (var18 != null) {
                              var18.remove(var26);
                           }
                        }
                     }
                  }
               } else if (var20.getTemporarySelected()) {
                  var22 = new SubjectPlan((String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (List)null, (List)null, (Long)null, (String)null, 16383, (DefaultConstructorMarker)null);
                  var22.setPressId(var20.getPressId());
                  var22.setPressName(var20.getPressName());
                  var22.setPressCode(var20.getPressCode());
                  var22.setUnitId(var20.getUnitId());
                  var22.setUnitName(var20.getUnitName());
                  var22.setSprintUnit(var20.getSprintUnit());
                  var22.setModuleCode(var20.getModuleCode());
                  var22.setResourceId(var20.getResourceId());
                  var22.setResourceName(var20.getResourceName());
                  var22.setSubjectType(var20.getSubjectType());
                  var22.setUnitPracticeId(var20.getUnitPracticeId());
                  var22.setModuleInfoVos((List)(new ArrayList()));
                  var22.setModuleInfoVosSel((List)(new ArrayList()));
                  Collection var25 = (Collection)var20.getModuleList();
                  if (var25 != null && !var25.isEmpty()) {
                     var1 = false;
                  } else {
                     var1 = true;
                  }

                  if (!var1) {
                     List var27 = var22.getModuleInfoVos();
                     if (var27 != null) {
                        Iterable var30 = (Iterable)var20.getModuleList();
                        Collection var23 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var30, 10)));
                        Iterator var11 = var30.iterator();

                        while(var11.hasNext()) {
                           SubjectModuleBean var31 = (SubjectModuleBean)var11.next();
                           var13 = var31.getResourceId();
                           var14 = var31.getModuleCode();
                           String var12 = var31.getModuleName();
                           var5 = var31.getDisabled();
                           var23.add(new ModuleInfoVo(var13, var14, var12, var31.getModulePathCode(), false, var5, (Integer)null, 0, 0, 464, (DefaultConstructorMarker)null));
                        }

                        var27.addAll((Collection)CollectionsKt.toMutableList((Collection)((List)var23)));
                     }
                  }

                  var21 = this.selectedSubjectPlanInfo;
                  if (var21 != null) {
                     var28 = ((Iterable)var21).iterator();
                     var1 = var3;

                     while(true) {
                        var2 = var1;
                        if (!var28.hasNext()) {
                           break;
                        }

                        var26 = (SubjectPlan)var28.next();
                        if (Intrinsics.areEqual(var26.getResourceId(), var22.getResourceId()) && Intrinsics.areEqual(var26.getPressCode(), var22.getPressCode()) && Intrinsics.areEqual(var26.getSprintUnit(), var22.getSprintUnit()) && Intrinsics.areEqual(var26.getModuleCode(), var22.getModuleCode())) {
                           var26.setModuleInfoVosSel(var22.getModuleInfoVosSel());
                           var26.setModuleInfoVos(var22.getModuleInfoVos());
                           var1 = true;
                        }
                     }
                  }

                  if (!var2) {
                     var21 = this.selectedSubjectPlanInfo;
                     if (var21 != null) {
                        var21.add(var22);
                     }
                  }
               } else {
                  var18 = this.selectedSubjectPlanInfo;
                  if (var18 != null) {
                     var10 = ((Iterable)var18).iterator();

                     do {
                        if (!var10.hasNext()) {
                           var19 = null;
                           break;
                        }

                        var19 = var10.next();
                        var24 = (SubjectPlan)var19;
                        if (Intrinsics.areEqual(var24.getResourceId(), var20.getResourceId()) && Intrinsics.areEqual(var24.getPressCode(), var20.getPressCode()) && Intrinsics.areEqual(var24.getSprintUnit(), var20.getSprintUnit()) && Intrinsics.areEqual(var24.getModuleCode(), var20.getModuleCode())) {
                           var1 = true;
                        } else {
                           var1 = false;
                        }
                     } while(!var1);

                     var22 = (SubjectPlan)var19;
                     if (var22 != null) {
                        var21 = this.selectedSubjectPlanInfo;
                        if (var21 != null) {
                           var21.remove(var22);
                        }
                     }
                  }
               }
            }

            return;
         }
      }
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return 2131493028;
   }

   public void initData() {
      BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final PlanContentSelectFragment this$0;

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
               Continuation var4 = (Continuation)this;
               this.label = 1;
               if (DelayKt.delay(500L, var4) == var3) {
                  return var3;
               }
            }

            this.this$0.getViewModel().listBySubjectType(this.this$0.subjectType);
            return Unit.INSTANCE;
         }
      }), 3, (Object)null);
   }

   public void initObserve() {
      LiveData var1 = this.getViewModel().listBySubjectTypeResult();
      LifecycleOwner var2 = (LifecycleOwner)this;
      var1.observe(var2, new PlanContentSelectFragment$$ExternalSyntheticLambda2((Function1)(new Function1<List<? extends SubjectItemBean>, Unit>(this) {
         final PlanContentSelectFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(List<SubjectItemBean> var1) {
            if (var1 != null) {
               PlanContentSelectFragment var3 = this.this$0;
               if (((Collection)var1).isEmpty() ^ true) {
                  ImageView var2 = ((FragmentPlanContentSelectBinding)var3.getBinding()).ivNoData;
                  Intrinsics.checkNotNullExpressionValue(var2, "binding.ivNoData");
                  ViewKt.gone((View)var2);
                  var3.tabList = var1;
                  var3.initTabs();
               } else {
                  ImageView var4 = ((FragmentPlanContentSelectBinding)var3.getBinding()).ivNoData;
                  Intrinsics.checkNotNullExpressionValue(var4, "binding.ivNoData");
                  ViewKt.visible((View)var4);
               }
            }

         }
      })));
      this.getViewModel().listUnitResult().observe(var2, new PlanContentSelectFragment$$ExternalSyntheticLambda1((Function1)(new Function1<List<? extends UnitBean>, Unit>(this) {
         final PlanContentSelectFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(List<UnitBean> var1) {
            if (var1 != null) {
               PlanContentSelectFragment var3 = this.this$0;
               if (((Collection)var1).isEmpty() ^ true) {
                  ImageView var2 = ((FragmentPlanContentSelectBinding)var3.getBinding()).ivNoData;
                  Intrinsics.checkNotNullExpressionValue(var2, "binding.ivNoData");
                  ViewKt.gone((View)var2);
                  var3.tabSourceList = var1;
                  var3.initSourceTabs();
                  var3.getViewModel().listResource(((UnitBean)var3.tabSourceList.get(0)).getSubjectType(), ((UnitBean)var3.tabSourceList.get(0)).getPressId(), var3.pressCode, ((UnitBean)var3.tabSourceList.get(0)).getUnitId(), var3.planId);
               } else {
                  ((FragmentPlanContentSelectBinding)var3.getBinding()).tabUnit.removeAllTabs();
                  var3.getAdapter().setData(CollectionsKt.emptyList());
                  ImageView var4 = ((FragmentPlanContentSelectBinding)var3.getBinding()).ivNoData;
                  Intrinsics.checkNotNullExpressionValue(var4, "binding.ivNoData");
                  ViewKt.visible((View)var4);
               }
            }

         }
      })));
      this.getViewModel().listResourceResult().observe(var2, new PlanContentSelectFragment$$ExternalSyntheticLambda0((Function1)(new Function1<List<? extends SubjectWeekBean>, Unit>(this) {
         final PlanContentSelectFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(List<SubjectWeekBean> var1) {
            if (var1 != null) {
               PlanContentSelectFragment var5 = this.this$0;
               if (((Collection)var1).isEmpty() ^ true) {
                  ImageView var3 = ((FragmentPlanContentSelectBinding)var5.getBinding()).ivNoData;
                  Intrinsics.checkNotNullExpressionValue(var3, "binding.ivNoData");
                  ViewKt.gone((View)var3);
                  var5.sourceList = var1;
                  ArrayList var14 = var5.selectedSubjectPlanInfo;
                  if (var14 != null) {
                     Iterator var11 = ((Iterable)var14).iterator();

                     label72:
                     while(var11.hasNext()) {
                        SubjectPlan var6 = (SubjectPlan)var11.next();
                        Iterator var10 = ((Iterable)var5.sourceList).iterator();

                        while(true) {
                           while(true) {
                              if (!var10.hasNext()) {
                                 continue label72;
                              }

                              SubjectWeekBean var7 = (SubjectWeekBean)var10.next();
                              if (var7.getShowModuleV2()) {
                                 Iterator var8 = ((Iterable)var7.getModuleList()).iterator();

                                 while(var8.hasNext()) {
                                    SubjectModuleBean var9 = (SubjectModuleBean)var8.next();
                                    List var12 = var6.getModuleInfoVos();
                                    ModuleInfoVo var15 = null;
                                    Object var4 = null;
                                    if (var12 != null) {
                                       Iterator var18 = ((Iterable)var12).iterator();

                                       Object var16;
                                       do {
                                          var16 = var4;
                                          if (!var18.hasNext()) {
                                             break;
                                          }

                                          var16 = var18.next();
                                       } while(!Intrinsics.areEqual(((ModuleInfoVo)var16).getModuleCode(), var9.getModuleCode()));

                                       var15 = (ModuleInfoVo)var16;
                                    }

                                    if (Intrinsics.areEqual(var6.getResourceId(), var7.getResourceId()) && var15 != null) {
                                       var9.setTemporarySelected(true);
                                       Integer var17 = var15.getPlanArticleNum();
                                       int var2;
                                       if (var17 != null) {
                                          var2 = var17;
                                       } else {
                                          var2 = 1;
                                       }

                                       var9.setTempUserEditNum(var2);
                                    }
                                 }
                              } else if (Intrinsics.areEqual(var7.getResourceId(), var6.getResourceId()) && Intrinsics.areEqual(var7.getPressCode(), var6.getPressCode()) && Intrinsics.areEqual(var7.getSprintUnit(), var6.getSprintUnit()) && Intrinsics.areEqual(var7.getModuleCode(), var6.getModuleCode())) {
                                 var7.setTemporarySelected(true);
                              }
                           }
                        }
                     }
                  }

                  var5.getAdapter().setData(var1);
               } else {
                  var5.getAdapter().setData(CollectionsKt.emptyList());
                  ImageView var13 = ((FragmentPlanContentSelectBinding)var5.getBinding()).ivNoData;
                  Intrinsics.checkNotNullExpressionValue(var13, "binding.ivNoData");
                  ViewKt.visible((View)var13);
               }
            }

         }
      })));
   }

   public void initView() {
      Bundle var2 = this.getArguments();
      if (var2 != null) {
         String var3 = var2.getString("planId", "");
         Intrinsics.checkNotNullExpressionValue(var3, "it.getString(kPlanId, \"\")");
         this.planId = var3;
         var3 = var2.getString("subjectType", "");
         Intrinsics.checkNotNullExpressionValue(var3, "it.getString(KSubjectType, \"\")");
         this.subjectType = var3;
         this.selectedSubjectPlanInfo = var2.getParcelableArrayList("defaultSubjectInfo");
      }

      TextView var5 = ((FragmentPlanContentSelectBinding)this.getBinding()).tvTitle;
      Resources var4 = this.getResources();
      int var1;
      if (Intrinsics.areEqual(this.subjectType, "24")) {
         var1 = 2131820954;
      } else {
         var1 = 2131820952;
      }

      var5.setText((CharSequence)var4.getString(var1));
      ViewKt.clickDelay$default((View)((FragmentPlanContentSelectBinding)this.getBinding()).ivClose, (Function1)(new Function1<ImageView, Unit>(this) {
         final PlanContentSelectFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            AddWeekPlanActivity var2 = (AddWeekPlanActivity)this.this$0.getActivity();
            if (var2 != null) {
               var2.dismissPlanContentSelectFragment((List)null);
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((FragmentPlanContentSelectBinding)this.getBinding()).ivSure, (Function1)(new Function1<ImageView, Unit>(this) {
         final PlanContentSelectFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.updateSelectedList();
            ArrayList var3 = this.this$0.selectedSubjectPlanInfo;
            int var2;
            if (var3 != null) {
               var2 = var3.size();
            } else {
               var2 = 0;
            }

            if (var2 > 10) {
               UIExtsKt.toast((Fragment)this.this$0, 2131820987);
            } else {
               AddWeekPlanActivity var4 = (AddWeekPlanActivity)this.this$0.getActivity();
               if (var4 != null) {
                  var4.dismissPlanContentSelectFragment((List)this.this$0.selectedSubjectPlanInfo);
               }

            }
         }
      }), 0, 0, false, 14, (Object)null);
      ((FragmentPlanContentSelectBinding)this.getBinding()).rvContent.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager(this.getContext())));
      ((FragmentPlanContentSelectBinding)this.getBinding()).rvContent.setAdapter((RecyclerView.Adapter)this.getAdapter());
      ((FragmentPlanContentSelectBinding)this.getBinding()).rvContent.addItemDecoration((RecyclerView.ItemDecoration)(new RecyclerView.ItemDecoration(this) {
         final PlanContentSelectFragment this$0;

         {
            this.this$0 = var1;
         }

         public void getItemOffsets(Rect var1, View var2, RecyclerView var3, RecyclerView.State var4) {
            Intrinsics.checkNotNullParameter(var1, "outRect");
            Intrinsics.checkNotNullParameter(var2, "view");
            Intrinsics.checkNotNullParameter(var3, "parent");
            Intrinsics.checkNotNullParameter(var4, "state");
            var1.set(0, (int)this.this$0.getResources().getDimension(2131165337), 0, 0);
         }
      }));
   }

   public final void selectAllSource(boolean var1, String var2, boolean var3, String var4, String var5, String var6) {
      Intrinsics.checkNotNullParameter(var2, "resourceId");
      Intrinsics.checkNotNullParameter(var4, "pressCode");
      Intrinsics.checkNotNullParameter(var5, "sprintUnit");
      Intrinsics.checkNotNullParameter(var6, "moduleCode");
      Iterator var12;
      if (var3) {
         Iterable var15 = (Iterable)this.getAdapter().getData();
         Collection var13 = (Collection)(new ArrayList());
         Iterator var18 = var15.iterator();

         while(var18.hasNext()) {
            Object var16 = var18.next();
            if (Intrinsics.areEqual(((SubjectWeekBean)var16).getResourceId(), var2)) {
               var13.add(var16);
            }
         }

         var12 = ((Iterable)((List)var13)).iterator();

         while(var12.hasNext()) {
            Iterator var14 = ((Iterable)((SubjectWeekBean)var12.next()).getModuleList()).iterator();

            while(var14.hasNext()) {
               SubjectModuleBean var17 = (SubjectModuleBean)var14.next();
               if (!var17.getDisabled()) {
                  var17.setTemporarySelected(var1 ^ true);
               }
            }
         }
      } else {
         Iterable var9 = (Iterable)this.getAdapter().getData();
         Collection var8 = (Collection)(new ArrayList());
         Iterator var11 = var9.iterator();

         while(var11.hasNext()) {
            Object var19 = var11.next();
            SubjectWeekBean var10 = (SubjectWeekBean)var19;
            boolean var7;
            if (Intrinsics.areEqual(var10.getResourceId(), var2) && Intrinsics.areEqual(var10.getPressCode(), var4) && Intrinsics.areEqual(var10.getSprintUnit(), var5) && Intrinsics.areEqual(var10.getModuleCode(), var6)) {
               var7 = true;
            } else {
               var7 = false;
            }

            if (var7) {
               var8.add(var19);
            }
         }

         var12 = ((Iterable)((List)var8)).iterator();

         while(var12.hasNext()) {
            ((SubjectWeekBean)var12.next()).setTemporarySelected(var1 ^ true);
         }
      }

      this.getAdapter().setData((List)this.getAdapter().getData());
   }

   public final void updateAdapter() {
      this.getAdapter().notifyDataSetChanged();
   }

   @Metadata(
      d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000eH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"},
      d2 = {"Lcom/tpln/clauncher/fragment/PlanContentSelectFragment$Companion;", "", "()V", "KDefaultSubjectInfo", "", "KSubjectType", "kPlanId", "newInstance", "Lcom/tpln/clauncher/fragment/PlanContentSelectFragment;", "planId", "subjectType", "subjectInfo", "Ljava/util/ArrayList;", "Lcom/tpln/clauncher/bean/SubjectPlan;", "Lkotlin/collections/ArrayList;", "app_tclRelease"},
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
      public static PlanContentSelectFragment newInstance$default(Companion var0, String var1, String var2, ArrayList var3, int var4, Object var5) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         return var0.newInstance(var1, var2, var3);
      }

      @JvmStatic
      public final PlanContentSelectFragment newInstance(String var1, String var2, ArrayList<SubjectPlan> var3) {
         Intrinsics.checkNotNullParameter(var1, "planId");
         Intrinsics.checkNotNullParameter(var2, "subjectType");
         PlanContentSelectFragment var4 = new PlanContentSelectFragment();
         Bundle var5 = new Bundle();
         var5.putString("planId", var1);
         var5.putString("subjectType", var2);
         var5.putParcelableArrayList("defaultSubjectInfo", var3);
         var4.setArguments(var5);
         return var4;
      }
   }
}
