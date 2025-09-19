package com.tpln.clauncher.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tpln.clauncher.bean.DetermineStatus;
import com.tpln.clauncher.bean.HistoryPlan;
import com.tpln.clauncher.bean.IconCategory;
import com.tpln.clauncher.bean.PlanWarehouseBean;
import com.tpln.clauncher.bean.PlanWarehouseCategory;
import com.tpln.clauncher.bean.PlanWarehousePermissionsBean;
import com.tpln.clauncher.bean.SubjectBean;
import com.tpln.clauncher.bean.SubjectItemBean;
import com.tpln.clauncher.bean.SubjectWeekBean;
import com.tpln.clauncher.bean.SubmitPlan;
import com.tpln.clauncher.bean.UnitBean;
import com.tpln.clauncher.repository.DailyPlanRepository;
import com.tpln.core.utils.L;
import com.tpln.desktop_login.utils.BlackFuncUtil;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.RequestBody;

@Metadata(
   d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 C2\u00020\u0001:\u0001CB\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J%\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aJ\u0006\u0010\u001c\u001a\u00020\u0012J\u0018\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e0\u001aJ\u0006\u0010!\u001a\u00020\u0012J\u0012\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u001f0\u001aJ\u0006\u0010$\u001a\u00020\u0012J\u0012\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0\u001aJ\u0006\u0010(\u001a\u00020\u0012J\u0006\u0010)\u001a\u00020\u0012J\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0&0\u001aJ\u000e\u0010+\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u0014J\u0012\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0&0\u001aJ.\u0010/\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u00142\u0006\u00102\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u0014J\u0012\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050&0\u001aJ\u001e\u00106\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u0014J\u0012\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080&0\u001aJ\u000e\u00109\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017J\u0012\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001e0\u001aJ\u000e\u0010;\u001a\u00020\u00122\u0006\u0010<\u001a\u00020=J\u0012\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001e0\u001aJ\u000e\u0010?\u001a\u00020\u00122\u0006\u0010<\u001a\u00020=J\u0012\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u001e0\u001aJ\u000e\u0010B\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"},
   d2 = {"Lcom/tpln/clauncher/viewmodel/AddDailyPlanViewModel;", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "repository", "Lcom/tpln/clauncher/repository/DailyPlanRepository;", "(Lcom/tpln/clauncher/repository/DailyPlanRepository;)V", "planWarehouseBean", "Lcom/tpln/clauncher/bean/PlanWarehouseBean;", "getPlanWarehouseBean", "()Lcom/tpln/clauncher/bean/PlanWarehouseBean;", "setPlanWarehouseBean", "(Lcom/tpln/clauncher/bean/PlanWarehouseBean;)V", "planWarehousePermissionsBean", "Lcom/tpln/clauncher/bean/PlanWarehousePermissionsBean;", "getPlanWarehousePermissionsBean", "()Lcom/tpln/clauncher/bean/PlanWarehousePermissionsBean;", "setPlanWarehousePermissionsBean", "(Lcom/tpln/clauncher/bean/PlanWarehousePermissionsBean;)V", "determineTime", "", "start", "", "end", "userPlanRuleId", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "determineTimeResult", "Landroidx/lifecycle/LiveData;", "Lcom/tpln/clauncher/bean/DetermineStatus;", "getHistoryPlan", "getHistoryPlanResult", "Lcom/tpln/network/entity/Result;", "", "Lcom/tpln/clauncher/bean/HistoryPlan;", "getIcon", "getIconResult", "Lcom/tpln/clauncher/bean/IconCategory;", "getPlanWarehouse", "getPlanWarehouseResult", "", "Lcom/tpln/clauncher/bean/PlanWarehouseCategory;", "getTodayWeeklyPlanProgress", "getWeeklyPlanAuthority", "getWeeklyPlanAuthorityResult", "listBySubjectType", "subjectType", "listBySubjectTypeResult", "Lcom/tpln/clauncher/bean/SubjectItemBean;", "listResource", "pressId", "pressCode", "unitId", "planId", "listResourceResult", "Lcom/tpln/clauncher/bean/SubjectWeekBean;", "listUnit", "listUnitResult", "Lcom/tpln/clauncher/bean/UnitBean;", "removeHistoryPlan", "removeHistoryPlanResult", "submitEditPlan", "submitPlan", "Lcom/tpln/clauncher/bean/SubmitPlan;", "submitEditPlanResult", "submitNewPlan", "submitNewPlanResult", "Ljava/lang/Void;", "weeklyConfirmPop", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AddDailyPlanViewModel extends BaseViewModel {
   public static final String CONFLICT = "CONFLICT";
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String EDIT = "EDIT";
   public static final String GET_TODAY_WEEKLY_PLAN_PROGRESS = "getTodayWeeklyPlanProgress";
   public static final String GET_WEEKLY_PLAN_AUTHORITY = "getWeeklyPlanAuthority";
   public static final String HISTORY_PLAN = "HISTORY_PLAN";
   public static final String ICON = "ICON";
   public static final String LIST_RESOURCE = "listResource";
   public static final String LIST_SUBJECT_TYPE = "listBySubjectType";
   public static final String LIST_UNIT = "listUnit";
   public static final String PLAN_WAREHOUSE = "PLAN_WAREHOUSE";
   public static final String REMOVE = "REMOVE";
   public static final String SUBMIT = "SUBMIT";
   public static final String WEEKLY_CONFIRM_POP = "weeklyConfirmPop";
   private PlanWarehouseBean planWarehouseBean;
   private PlanWarehousePermissionsBean planWarehousePermissionsBean;
   private final DailyPlanRepository repository;

   public AddDailyPlanViewModel() {
      this((DailyPlanRepository)null, 1, (DefaultConstructorMarker)null);
   }

   public AddDailyPlanViewModel(DailyPlanRepository var1) {
      Intrinsics.checkNotNullParameter(var1, "repository");
      super();
      this.repository = var1;
   }

   // $FF: synthetic method
   public AddDailyPlanViewModel(DailyPlanRepository var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = new DailyPlanRepository();
      }

      this(var1);
   }

   public final void determineTime(String var1, String var2, Long var3) {
      Intrinsics.checkNotNullParameter(var1, "start");
      Intrinsics.checkNotNullParameter(var2, "end");
      Pair[] var5;
      if (var3 != null) {
         Pair[] var4 = new Pair[]{TuplesKt.to("startTime", var1), TuplesKt.to("endTime", var2), TuplesKt.to("userPlanRuleId", var3)};
         var5 = var4;
      } else {
         Pair[] var6 = new Pair[]{TuplesKt.to("startTime", var1), TuplesKt.to("endTime", var2)};
         var5 = var6;
      }

      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, (Pair[])Arrays.copyOf(var5, var5.length), (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final AddDailyPlanViewModel this$0;

         {
            this.this$0 = var1;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            Function3 var4 = new <anonymous constructor>(this.this$0, var3);
            var4.L$0 = var2;
            return var4.invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            BaseViewModel var4;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = (BaseViewModel)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               RequestBody var9 = (RequestBody)this.L$0;
               AddDailyPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               DailyPlanRepository var7 = var6.repository;
               Continuation var17 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.determineTime(var9, var17);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var10 = (Result)var1;
            Integer var14 = (Integer)null;
            Function1 var15 = (Function1)null;
            if (var10 instanceof Result.NoData) {
               Result.NoData var16 = (Result.NoData)var10;
               var16.setDrawable((Integer)null);
               var16.setText((Integer)null);
            }

            boolean var3 = var10 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var10).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var10);
            if (var3) {
               var1 = ((Result.Success)var10).getData();
               if (var1 != null) {
                  var4.setLiveData("CONFLICT", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(DetermineStatus.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("CONFLICT", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = DetermineStatus.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("CONFLICT", var1);
                  }
               } catch (Exception var8) {
                  L.d("data null 抛异常");
                  var4.setLiveData("state_livedata_key", new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
                  L.e("=============================解析");
                  return Unit.INSTANCE;
               }

               Unit var13 = Unit.INSTANCE;
            } else if (!(var10 instanceof Result.Error)) {
               var3 = var10 instanceof Result.NoNet;
            }

            return Unit.INSTANCE;
         }
      }), 4, (Object)null);
   }

   public final LiveData<DetermineStatus> determineTimeResult() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("CONFLICT") != null) {
         var2.getMData().remove("CONFLICT");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("CONFLICT", var1);
      return (LiveData)var1;
   }

   public final void getHistoryPlan() {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, false, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final AddDailyPlanViewModel this$0;

         {
            this.this$0 = var1;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            return (new <anonymous constructor>(this.this$0, var3)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            BaseViewModel var4;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = (BaseViewModel)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               AddDailyPlanViewModel var9 = this.this$0;
               var4 = (BaseViewModel)var9;
               DailyPlanRepository var10 = var9.repository;
               Continuation var6 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var10.getHistoryPlan(var6);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var11 = (Result)var1;
            Function1 var14 = (Function1)(new Function1<Result.Success<List<HistoryPlan>>, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<List<HistoryPlan>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("HISTORY_PLAN", var1);
               }
            });
            Function1 var15 = (Function1)(new Function1<Result.Error<List<HistoryPlan>>, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<List<HistoryPlan>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("HISTORY_PLAN", var1);
               }
            });
            Function1 var7 = (Function1)(new Function1<Result.NoData, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.NoData var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("HISTORY_PLAN", var1);
               }
            });
            String var8 = (String)null;
            Integer var17 = (Integer)null;
            if (var11 instanceof Result.NoData) {
               Result.NoData var18 = (Result.NoData)var11;
               var18.setDrawable((Integer)null);
               var18.setText((Integer)null);
               Unit var16 = (Unit)var7.invoke(var11);
            }

            boolean var3 = var11 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var11).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var11);
            Unit var12;
            if (var3) {
               Result.Success var13 = (Result.Success)var11;
               var13.getData();
               var13.setDismissLoading(true);
               var12 = (Unit)var14.invoke(var11);
            } else if (var11 instanceof Result.Error) {
               var12 = (Unit)var15.invoke(var11);
            } else if (var11 instanceof Result.NoNet) {
               var12 = (Unit)var15.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      }), 10, (Object)null);
   }

   public final LiveData<Result<List<HistoryPlan>>> getHistoryPlanResult() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("HISTORY_PLAN") != null) {
         var1.getMData().remove("HISTORY_PLAN");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("HISTORY_PLAN", var2);
      return (LiveData)var2;
   }

   public final void getIcon() {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final AddDailyPlanViewModel this$0;

         {
            this.this$0 = var1;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            return (new <anonymous constructor>(this.this$0, var3)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            BaseViewModel var4;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = (BaseViewModel)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               AddDailyPlanViewModel var8 = this.this$0;
               var4 = (BaseViewModel)var8;
               DailyPlanRepository var9 = var8.repository;
               Continuation var6 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var9.getIcon(var6);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var10 = (Result)var1;
            Integer var14 = (Integer)null;
            Function1 var15 = (Function1)null;
            if (var10 instanceof Result.NoData) {
               Result.NoData var16 = (Result.NoData)var10;
               var16.setDrawable((Integer)null);
               var16.setText((Integer)null);
            }

            boolean var3 = var10 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var10).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var10);
            if (var3) {
               var1 = ((Result.Success)var10).getData();
               if (var1 != null) {
                  var4.setLiveData("ICON", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(List.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("ICON", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = List.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("ICON", var1);
                  }
               } catch (Exception var7) {
                  L.d("data null 抛异常");
                  var4.setLiveData("state_livedata_key", new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
                  L.e("=============================解析");
                  return Unit.INSTANCE;
               }

               Unit var13 = Unit.INSTANCE;
            } else if (!(var10 instanceof Result.Error)) {
               var3 = var10 instanceof Result.NoNet;
            }

            return Unit.INSTANCE;
         }
      }), 12, (Object)null);
   }

   public final LiveData<List<IconCategory>> getIconResult() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("ICON") != null) {
         var2.getMData().remove("ICON");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("ICON", var1);
      return (LiveData)var1;
   }

   public final void getPlanWarehouse() {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, false, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final AddDailyPlanViewModel this$0;

         {
            this.this$0 = var1;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            return (new <anonymous constructor>(this.this$0, var3)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            BaseViewModel var4;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = (BaseViewModel)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               AddDailyPlanViewModel var8 = this.this$0;
               var4 = (BaseViewModel)var8;
               DailyPlanRepository var6 = var8.repository;
               Continuation var9 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var6.getPlanWarehouse(var9);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var10 = (Result)var1;
            Integer var14 = (Integer)null;
            Function1 var15 = (Function1)null;
            if (var10 instanceof Result.NoData) {
               Result.NoData var16 = (Result.NoData)var10;
               var16.setDrawable((Integer)null);
               var16.setText((Integer)null);
            }

            boolean var3 = var10 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var10).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var10);
            if (var3) {
               var1 = ((Result.Success)var10).getData();
               if (var1 != null) {
                  var4.setLiveData("PLAN_WAREHOUSE", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(List.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("PLAN_WAREHOUSE", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = List.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("PLAN_WAREHOUSE", var1);
                  }
               } catch (Exception var7) {
                  L.d("data null 抛异常");
                  var4.setLiveData("state_livedata_key", new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
                  L.e("=============================解析");
                  return Unit.INSTANCE;
               }

               Unit var13 = Unit.INSTANCE;
            } else if (!(var10 instanceof Result.Error)) {
               var3 = var10 instanceof Result.NoNet;
            }

            return Unit.INSTANCE;
         }
      }), 10, (Object)null);
   }

   public final PlanWarehouseBean getPlanWarehouseBean() {
      return this.planWarehouseBean;
   }

   public final PlanWarehousePermissionsBean getPlanWarehousePermissionsBean() {
      return this.planWarehousePermissionsBean;
   }

   public final LiveData<List<PlanWarehouseCategory>> getPlanWarehouseResult() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("PLAN_WAREHOUSE") != null) {
         var1.getMData().remove("PLAN_WAREHOUSE");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("PLAN_WAREHOUSE", var2);
      return (LiveData)var2;
   }

   public final void getTodayWeeklyPlanProgress() {
      BaseViewModel var2 = (BaseViewModel)this;
      Function3 var1 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         private Object L$0;
         Object L$1;
         int label;
         final AddDailyPlanViewModel this$0;

         {
            this.this$0 = var1;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            Function3 var4 = new <anonymous constructor>(this.this$0, var3);
            var4.L$0 = var1;
            var4.L$1 = var2;
            return var4.invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            BaseViewModel var4;
            CoroutineScope var5;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = (BaseViewModel)this.L$1;
               var5 = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               var5 = (CoroutineScope)this.L$0;
               RequestBody var9 = (RequestBody)this.L$1;
               AddDailyPlanViewModel var7 = this.this$0;
               var4 = (BaseViewModel)var7;
               DailyPlanRepository var8 = var7.repository;
               Continuation var15 = (Continuation)this;
               this.L$0 = var5;
               this.L$1 = var4;
               this.label = 1;
               var1 = var8.getTodayWeeklyPlanProgress(var9, var15);
               if (var1 == var6) {
                  return var6;
               }
            }

            Result var10 = (Result)var1;
            Function1 var13 = (Function1)(new Function1<Result.Success<PlanWarehouseBean>, Unit>(var5, this.this$0) {
               final CoroutineScope $$this$execute;
               final AddDailyPlanViewModel this$0;

               {
                  this.$$this$execute = var1;
                  this.this$0 = var2;
               }

               public final void invoke(Result.Success<PlanWarehouseBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  PlanWarehouseBean var2 = (PlanWarehouseBean)var1.getData();
                  Unit var4;
                  if (var2 != null) {
                     AddDailyPlanViewModel var3 = this.this$0;
                     var3.setPlanWarehouseBean(var2);
                     var3.setLiveData("getWeeklyPlanAuthority", CollectionsKt.listOf(var3.getPlanWarehousePermissionsBean()));
                     var4 = Unit.INSTANCE;
                  } else {
                     var4 = null;
                  }

                  if (var4 == null) {
                     this.this$0.setLiveData("getWeeklyPlanAuthority", CollectionsKt.emptyList());
                  }

               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<PlanWarehouseBean>, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<PlanWarehouseBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("getWeeklyPlanAuthority", CollectionsKt.emptyList());
               }
            });
            String var16 = (String)null;
            Integer var17 = (Integer)null;
            if (var10 instanceof Result.NoData) {
               Result.NoData var18 = (Result.NoData)var10;
               var18.setDrawable((Integer)null);
               var18.setText((Integer)null);
            }

            boolean var3 = var10 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var10).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var10);
            Unit var11;
            if (var3) {
               Result.Success var12 = (Result.Success)var10;
               var12.getData();
               var12.setDismissLoading(true);
               var11 = (Unit)var13.invoke(var10);
            } else if (var10 instanceof Result.Error) {
               var11 = (Unit)var14.invoke(var10);
            } else if (var10 instanceof Result.NoNet) {
               var11 = (Unit)var14.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      });
      BaseViewModel.execute$default(var2, 2131821010, true, false, new Pair[0], var1, 4, (Object)null);
   }

   public final void getWeeklyPlanAuthority() {
      if (BlackFuncUtil.INSTANCE.getWeeklyPlan()) {
         BaseViewModel var1 = (BaseViewModel)this;
         Function3 var2 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
            Object L$0;
            int label;
            final AddDailyPlanViewModel this$0;

            {
               this.this$0 = var1;
            }

            public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
               Function3 var4 = new <anonymous constructor>(this.this$0, var3);
               var4.L$0 = var2;
               return var4.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               BaseViewModel var4;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var4 = (BaseViewModel)this.L$0;
                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  RequestBody var8 = (RequestBody)this.L$0;
                  AddDailyPlanViewModel var6 = this.this$0;
                  var4 = (BaseViewModel)var6;
                  DailyPlanRepository var7 = var6.repository;
                  Continuation var13 = (Continuation)this;
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = var7.getWeeklyPlanAuthority(var8, var13);
                  if (var1 == var5) {
                     return var5;
                  }
               }

               Result var12 = (Result)var1;
               Function1 var9 = (Function1)(new Function1<Result.Success<PlanWarehousePermissionsBean>, Unit>(this.this$0) {
                  final AddDailyPlanViewModel this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke(Result.Success<PlanWarehousePermissionsBean> var1) {
                     Intrinsics.checkNotNullParameter(var1, "it");
                     PlanWarehousePermissionsBean var3 = (PlanWarehousePermissionsBean)var1.getData();
                     if (var3 != null) {
                        AddDailyPlanViewModel var2 = this.this$0;
                        var2.setPlanWarehousePermissionsBean(var3);
                        var2.getTodayWeeklyPlanProgress();
                     }

                  }
               });
               Function1 var14 = (Function1)(new Function1<Result.Error<PlanWarehousePermissionsBean>, Unit>(this.this$0) {
                  final AddDailyPlanViewModel this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke(Result.Error<PlanWarehousePermissionsBean> var1) {
                     Intrinsics.checkNotNullParameter(var1, "it");
                     this.this$0.setLiveData("getWeeklyPlanAuthority", CollectionsKt.emptyList());
                  }
               });
               String var15 = (String)null;
               Integer var16 = (Integer)null;
               if (var12 instanceof Result.NoData) {
                  Result.NoData var17 = (Result.NoData)var12;
                  var17.setDrawable((Integer)null);
                  var17.setText((Integer)null);
               }

               boolean var3 = var12 instanceof Result.Success;
               if (var3) {
                  ((Result.Success)var12).setDismissLoading(true);
               }

               var4.setLiveData("state_livedata_key", var12);
               Unit var10;
               if (var3) {
                  Result.Success var11 = (Result.Success)var12;
                  var11.getData();
                  var11.setDismissLoading(true);
                  var10 = (Unit)var9.invoke(var12);
               } else if (var12 instanceof Result.Error) {
                  var10 = (Unit)var14.invoke(var12);
               } else if (var12 instanceof Result.NoNet) {
                  var10 = (Unit)var14.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
               }

               return Unit.INSTANCE;
            }
         });
         BaseViewModel.execute$default(var1, 2131821010, true, false, new Pair[0], var2, 4, (Object)null);
      }
   }

   public final LiveData<List<PlanWarehousePermissionsBean>> getWeeklyPlanAuthorityResult() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("getWeeklyPlanAuthority") != null) {
         var1.getMData().remove("getWeeklyPlanAuthority");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("getWeeklyPlanAuthority", var2);
      return (LiveData)var2;
   }

   public final void listBySubjectType(String var1) {
      Intrinsics.checkNotNullParameter(var1, "subjectType");
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
         final String $subjectType;
         private Object L$0;
         Object L$1;
         int label;
         final AddDailyPlanViewModel this$0;

         {
            this.this$0 = var1;
            this.$subjectType = var2;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            Function3 var4 = new <anonymous constructor>(this.this$0, this.$subjectType, var3);
            var4.L$0 = var1;
            return var4.invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            BaseViewModel var4;
            CoroutineScope var5;
            String var8;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = (BaseViewModel)this.L$1;
               var5 = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               var5 = (CoroutineScope)this.L$0;
               AddDailyPlanViewModel var9 = this.this$0;
               var4 = (BaseViewModel)var9;
               DailyPlanRepository var10 = var9.repository;
               var8 = this.$subjectType;
               Continuation var7 = (Continuation)this;
               this.L$0 = var5;
               this.L$1 = var4;
               this.label = 1;
               var1 = var10.listBySubjectType(var8, var7);
               if (var1 == var6) {
                  return var6;
               }
            }

            Result var11 = (Result)var1;
            Function1 var14 = (Function1)(new Function1<Result.Success<SubjectBean>, Unit>(var5, this.this$0) {
               final CoroutineScope $$this$execute;
               final AddDailyPlanViewModel this$0;

               {
                  this.$$this$execute = var1;
                  this.this$0 = var2;
               }

               public final void invoke(Result.Success<SubjectBean> var1) {
                  Unit var4;
                  label16: {
                     Intrinsics.checkNotNullParameter(var1, "it");
                     SubjectBean var2 = (SubjectBean)var1.getData();
                     if (var2 != null) {
                        List var3 = var2.getWeeklyPlanBookInfos();
                        if (var3 != null) {
                           this.this$0.setLiveData("listBySubjectType", var3);
                           var4 = Unit.INSTANCE;
                           break label16;
                        }
                     }

                     var4 = null;
                  }

                  if (var4 == null) {
                     this.this$0.setLiveData("listBySubjectType", CollectionsKt.emptyList());
                  }

               }
            });
            Function1 var15 = (Function1)(new Function1<Result.Error<SubjectBean>, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<SubjectBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("listBySubjectType", CollectionsKt.emptyList());
               }
            });
            Function1 var16 = (Function1)(new Function1<Result.NoData, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.NoData var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("listBySubjectType", CollectionsKt.emptyList());
               }
            });
            var8 = (String)null;
            Integer var18 = (Integer)null;
            if (var11 instanceof Result.NoData) {
               Result.NoData var19 = (Result.NoData)var11;
               var19.setDrawable((Integer)null);
               var19.setText((Integer)null);
               Unit var17 = (Unit)var16.invoke(var11);
            }

            boolean var3 = var11 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var11).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var11);
            Unit var12;
            if (var3) {
               Result.Success var13 = (Result.Success)var11;
               var13.getData();
               var13.setDismissLoading(true);
               var12 = (Unit)var14.invoke(var11);
            } else if (var11 instanceof Result.Error) {
               var12 = (Unit)var15.invoke(var11);
            } else if (var11 instanceof Result.NoNet) {
               var12 = (Unit)var15.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      }), 12, (Object)null);
   }

   public final LiveData<List<SubjectItemBean>> listBySubjectTypeResult() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("listBySubjectType") != null) {
         var2.getMData().remove("listBySubjectType");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("listBySubjectType", var1);
      return (LiveData)var1;
   }

   public final void listResource(String var1, String var2, String var3, String var4, String var5) {
      Intrinsics.checkNotNullParameter(var1, "subjectType");
      Intrinsics.checkNotNullParameter(var2, "pressId");
      Intrinsics.checkNotNullParameter(var3, "pressCode");
      Intrinsics.checkNotNullParameter(var4, "unitId");
      Intrinsics.checkNotNullParameter(var5, "planId");
      BaseViewModel var6 = (BaseViewModel)this;
      Pair var8 = TuplesKt.to("subjectType", var1);
      Pair var9 = TuplesKt.to("pressId", var2);
      Pair var10 = TuplesKt.to("pressCode", var3);
      Pair var11 = TuplesKt.to("unitId", var4);
      Pair var7 = TuplesKt.to("planId", var5);
      Function3 var12 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         private Object L$0;
         Object L$1;
         int label;
         final AddDailyPlanViewModel this$0;

         {
            this.this$0 = var1;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            Function3 var4 = new <anonymous constructor>(this.this$0, var3);
            var4.L$0 = var1;
            var4.L$1 = var2;
            return var4.invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            BaseViewModel var4;
            CoroutineScope var5;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = (BaseViewModel)this.L$1;
               var5 = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               var5 = (CoroutineScope)this.L$0;
               RequestBody var9 = (RequestBody)this.L$1;
               AddDailyPlanViewModel var7 = this.this$0;
               var4 = (BaseViewModel)var7;
               DailyPlanRepository var8 = var7.repository;
               Continuation var15 = (Continuation)this;
               this.L$0 = var5;
               this.L$1 = var4;
               this.label = 1;
               var1 = var8.listResource(var9, var15);
               if (var1 == var6) {
                  return var6;
               }
            }

            Result var10 = (Result)var1;
            Function1 var13 = (Function1)(new Function1<Result.Success<List<? extends SubjectWeekBean>>, Unit>(var5, this.this$0) {
               final CoroutineScope $$this$execute;
               final AddDailyPlanViewModel this$0;

               {
                  this.$$this$execute = var1;
                  this.this$0 = var2;
               }

               public final void invoke(Result.Success<List<SubjectWeekBean>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  List var2 = (List)var1.getData();
                  Unit var3;
                  if (var2 != null) {
                     this.this$0.setLiveData("listResource", var2);
                     var3 = Unit.INSTANCE;
                  } else {
                     var3 = null;
                  }

                  if (var3 == null) {
                     this.this$0.setLiveData("listResource", CollectionsKt.emptyList());
                  }

               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<List<? extends SubjectWeekBean>>, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<List<SubjectWeekBean>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("listResource", CollectionsKt.emptyList());
               }
            });
            Function1 var16 = (Function1)(new Function1<Result.NoData, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.NoData var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("listResource", CollectionsKt.emptyList());
               }
            });
            String var18 = (String)null;
            Integer var19 = (Integer)null;
            if (var10 instanceof Result.NoData) {
               Result.NoData var20 = (Result.NoData)var10;
               var20.setDrawable((Integer)null);
               var20.setText((Integer)null);
               Unit var17 = (Unit)var16.invoke(var10);
            }

            boolean var3 = var10 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var10).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var10);
            Unit var11;
            if (var3) {
               Result.Success var12 = (Result.Success)var10;
               var12.getData();
               var12.setDismissLoading(true);
               var11 = (Unit)var13.invoke(var10);
            } else if (var10 instanceof Result.Error) {
               var11 = (Unit)var14.invoke(var10);
            } else if (var10 instanceof Result.NoNet) {
               var11 = (Unit)var14.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      });
      BaseViewModel.execute$default(var6, 2131821010, true, false, new Pair[]{var8, var9, var10, var11, var7}, var12, 4, (Object)null);
   }

   public final LiveData<List<SubjectWeekBean>> listResourceResult() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("listResource") != null) {
         var2.getMData().remove("listResource");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("listResource", var1);
      return (LiveData)var1;
   }

   public final void listUnit(String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "subjectType");
      Intrinsics.checkNotNullParameter(var2, "pressId");
      Intrinsics.checkNotNullParameter(var3, "pressCode");
      BaseViewModel var4 = (BaseViewModel)this;
      Pair var6 = TuplesKt.to("subjectType", var1);
      Pair var7 = TuplesKt.to("pressId", var2);
      Pair var8 = TuplesKt.to("pressCode", var3);
      Function3 var5 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         private Object L$0;
         Object L$1;
         int label;
         final AddDailyPlanViewModel this$0;

         {
            this.this$0 = var1;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            Function3 var4 = new <anonymous constructor>(this.this$0, var3);
            var4.L$0 = var1;
            var4.L$1 = var2;
            return var4.invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            BaseViewModel var4;
            CoroutineScope var5;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = (BaseViewModel)this.L$1;
               var5 = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               var5 = (CoroutineScope)this.L$0;
               RequestBody var9 = (RequestBody)this.L$1;
               AddDailyPlanViewModel var7 = this.this$0;
               var4 = (BaseViewModel)var7;
               DailyPlanRepository var8 = var7.repository;
               Continuation var15 = (Continuation)this;
               this.L$0 = var5;
               this.L$1 = var4;
               this.label = 1;
               var1 = var8.listUnit(var9, var15);
               if (var1 == var6) {
                  return var6;
               }
            }

            Result var10 = (Result)var1;
            Function1 var13 = (Function1)(new Function1<Result.Success<List<? extends UnitBean>>, Unit>(var5, this.this$0) {
               final CoroutineScope $$this$execute;
               final AddDailyPlanViewModel this$0;

               {
                  this.$$this$execute = var1;
                  this.this$0 = var2;
               }

               public final void invoke(Result.Success<List<UnitBean>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  List var2 = (List)var1.getData();
                  Unit var3;
                  if (var2 != null) {
                     this.this$0.setLiveData("listUnit", var2);
                     var3 = Unit.INSTANCE;
                  } else {
                     var3 = null;
                  }

                  if (var3 == null) {
                     this.this$0.setLiveData("listUnit", CollectionsKt.emptyList());
                  }

               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<List<? extends UnitBean>>, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<List<UnitBean>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("listUnit", CollectionsKt.emptyList());
               }
            });
            Function1 var16 = (Function1)(new Function1<Result.NoData, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.NoData var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("listUnit", CollectionsKt.emptyList());
               }
            });
            String var18 = (String)null;
            Integer var19 = (Integer)null;
            if (var10 instanceof Result.NoData) {
               Result.NoData var20 = (Result.NoData)var10;
               var20.setDrawable((Integer)null);
               var20.setText((Integer)null);
               Unit var17 = (Unit)var16.invoke(var10);
            }

            boolean var3 = var10 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var10).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var10);
            Unit var11;
            if (var3) {
               Result.Success var12 = (Result.Success)var10;
               var12.getData();
               var12.setDismissLoading(true);
               var11 = (Unit)var13.invoke(var10);
            } else if (var10 instanceof Result.Error) {
               var11 = (Unit)var14.invoke(var10);
            } else if (var10 instanceof Result.NoNet) {
               var11 = (Unit)var14.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      });
      BaseViewModel.execute$default(var4, 2131821010, true, false, new Pair[]{var6, var7, var8}, var5, 4, (Object)null);
   }

   public final LiveData<List<UnitBean>> listUnitResult() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("listUnit") != null) {
         var1.getMData().remove("listUnit");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("listUnit", var2);
      return (LiveData)var2;
   }

   public final void removeHistoryPlan(long var1) {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
         final long $userPlanRuleId;
         Object L$0;
         int label;
         final AddDailyPlanViewModel this$0;

         {
            this.this$0 = var1;
            this.$userPlanRuleId = var2;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            return (new <anonymous constructor>(this.this$0, this.$userPlanRuleId, var3)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            BaseViewModel var6;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var6 = (BaseViewModel)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               AddDailyPlanViewModel var10 = this.this$0;
               var6 = (BaseViewModel)var10;
               DailyPlanRepository var11 = var10.repository;
               long var4 = this.$userPlanRuleId;
               Continuation var8 = (Continuation)this;
               this.L$0 = var6;
               this.label = 1;
               var1 = var11.removeHistoryPlan(var4, var8);
               if (var1 == var7) {
                  return var7;
               }
            }

            Result var15 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<String>, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<String> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("REMOVE", var1);
               }
            });
            Function1 var16 = (Function1)(new Function1<Result.Error<String>, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<String> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("REMOVE", var1);
               }
            });
            String var9 = (String)null;
            Integer var17 = (Integer)null;
            if (var15 instanceof Result.NoData) {
               Result.NoData var18 = (Result.NoData)var15;
               var18.setDrawable((Integer)null);
               var18.setText((Integer)null);
            }

            boolean var3 = var15 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var15).setDismissLoading(true);
            }

            var6.setLiveData("state_livedata_key", var15);
            Unit var13;
            if (var3) {
               Result.Success var14 = (Result.Success)var15;
               var14.getData();
               var14.setDismissLoading(true);
               var13 = (Unit)var12.invoke(var15);
            } else if (var15 instanceof Result.Error) {
               var13 = (Unit)var16.invoke(var15);
            } else if (var15 instanceof Result.NoNet) {
               var13 = (Unit)var16.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      }), 12, (Object)null);
   }

   public final LiveData<Result<String>> removeHistoryPlanResult() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("REMOVE") != null) {
         var1.getMData().remove("REMOVE");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("REMOVE", var2);
      return (LiveData)var2;
   }

   public final void setPlanWarehouseBean(PlanWarehouseBean var1) {
      this.planWarehouseBean = var1;
   }

   public final void setPlanWarehousePermissionsBean(PlanWarehousePermissionsBean var1) {
      this.planWarehousePermissionsBean = var1;
   }

   public final void submitEditPlan(SubmitPlan var1) {
      Intrinsics.checkNotNullParameter(var1, "submitPlan");
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, var1, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final AddDailyPlanViewModel this$0;

         {
            this.this$0 = var1;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            Function3 var4 = new <anonymous constructor>(this.this$0, var3);
            var4.L$0 = var2;
            return var4.invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            BaseViewModel var4;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = (BaseViewModel)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               RequestBody var8 = (RequestBody)this.L$0;
               AddDailyPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               DailyPlanRepository var7 = var6.repository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.submitEditPlan(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<String>, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<String> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("EDIT", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<String>, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<String> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("EDIT", var1);
               }
            });
            String var15 = (String)null;
            Integer var16 = (Integer)null;
            if (var9 instanceof Result.NoData) {
               Result.NoData var17 = (Result.NoData)var9;
               var17.setDrawable((Integer)null);
               var17.setText((Integer)null);
            }

            boolean var3 = var9 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var9).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var9);
            Unit var10;
            if (var3) {
               Result.Success var11 = (Result.Success)var9;
               var11.getData();
               var11.setDismissLoading(true);
               var10 = (Unit)var12.invoke(var9);
            } else if (var9 instanceof Result.Error) {
               var10 = (Unit)var14.invoke(var9);
            } else if (var9 instanceof Result.NoNet) {
               var10 = (Unit)var14.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      }), 4, (Object)null);
   }

   public final LiveData<Result<String>> submitEditPlanResult() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("EDIT") != null) {
         var2.getMData().remove("EDIT");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("EDIT", var1);
      return (LiveData)var1;
   }

   public final void submitNewPlan(SubmitPlan var1) {
      Intrinsics.checkNotNullParameter(var1, "submitPlan");
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, var1, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final AddDailyPlanViewModel this$0;

         {
            this.this$0 = var1;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            Function3 var4 = new <anonymous constructor>(this.this$0, var3);
            var4.L$0 = var2;
            return var4.invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            BaseViewModel var4;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = (BaseViewModel)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               RequestBody var8 = (RequestBody)this.L$0;
               AddDailyPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               DailyPlanRepository var7 = var6.repository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.submitNewPlan(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("SUBMIT", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("SUBMIT", var1);
               }
            });
            String var15 = (String)null;
            Integer var16 = (Integer)null;
            if (var12 instanceof Result.NoData) {
               Result.NoData var17 = (Result.NoData)var12;
               var17.setDrawable((Integer)null);
               var17.setText((Integer)null);
            }

            boolean var3 = var12 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var12).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var12);
            Unit var10;
            if (var3) {
               Result.Success var11 = (Result.Success)var12;
               var11.getData();
               var11.setDismissLoading(true);
               var10 = (Unit)var9.invoke(var12);
            } else if (var12 instanceof Result.Error) {
               var10 = (Unit)var14.invoke(var12);
            } else if (var12 instanceof Result.NoNet) {
               var10 = (Unit)var14.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      }), 4, (Object)null);
   }

   public final LiveData<Result<Void>> submitNewPlanResult() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("SUBMIT") != null) {
         var1.getMData().remove("SUBMIT");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("SUBMIT", var2);
      return (LiveData)var2;
   }

   public final void weeklyConfirmPop(String var1) {
      Intrinsics.checkNotNullParameter(var1, "planId");
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, false, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
         final String $planId;
         Object L$0;
         int label;
         final AddDailyPlanViewModel this$0;

         {
            this.this$0 = var1;
            this.$planId = var2;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            return (new <anonymous constructor>(this.this$0, this.$planId, var3)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            BaseViewModel var4;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = (BaseViewModel)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               AddDailyPlanViewModel var9 = this.this$0;
               var4 = (BaseViewModel)var9;
               DailyPlanRepository var6 = var9.repository;
               String var10 = this.$planId;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var6.weeklyConfirmPop(var10, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var11 = (Result)var1;
            Function1 var14 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("weeklyConfirmPop", true);
               }
            });
            Function1 var15 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("weeklyConfirmPop", false);
               }
            });
            Function1 var16 = (Function1)(new Function1<Result.NoData, Unit>(this.this$0) {
               final AddDailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.NoData var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("weeklyConfirmPop", false);
               }
            });
            String var8 = (String)null;
            Integer var18 = (Integer)null;
            if (var11 instanceof Result.NoData) {
               Result.NoData var19 = (Result.NoData)var11;
               var19.setDrawable((Integer)null);
               var19.setText((Integer)null);
               Unit var17 = (Unit)var16.invoke(var11);
            }

            boolean var3 = var11 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var11).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var11);
            Unit var12;
            if (var3) {
               Result.Success var13 = (Result.Success)var11;
               var13.getData();
               var13.setDismissLoading(true);
               var12 = (Unit)var14.invoke(var11);
            } else if (var11 instanceof Result.Error) {
               var12 = (Unit)var15.invoke(var11);
            } else if (var11 instanceof Result.NoNet) {
               var12 = (Unit)var15.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      }), 10, (Object)null);
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"},
      d2 = {"Lcom/tpln/clauncher/viewmodel/AddDailyPlanViewModel$Companion;", "", "()V", "CONFLICT", "", "EDIT", "GET_TODAY_WEEKLY_PLAN_PROGRESS", "GET_WEEKLY_PLAN_AUTHORITY", "HISTORY_PLAN", "ICON", "LIST_RESOURCE", "LIST_SUBJECT_TYPE", "LIST_UNIT", "PLAN_WAREHOUSE", "REMOVE", "SUBMIT", "WEEKLY_CONFIRM_POP", "app_tclRelease"},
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
   }
}
