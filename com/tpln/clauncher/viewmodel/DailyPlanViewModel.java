package com.tpln.clauncher.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.tpln.clauncher.bean.DailyPlanItem;
import com.tpln.clauncher.repository.HomePageRepository;
import com.tpln.core.storage.TPSKV;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.sensors.SensorType;
import com.tpln.sensors.SensorUtilsKt;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.RequestBody;

@Metadata(
   d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u000b\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J(\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0018\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00190\u00180\u0017J.\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J&\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0010J\u000e\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0010J&\u0010\"\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012R(\u0010\u0005\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"},
   d2 = {"Lcom/tpln/clauncher/viewmodel/DailyPlanViewModel;", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "repository", "Lcom/tpln/clauncher/repository/HomePageRepository;", "(Lcom/tpln/clauncher/repository/HomePageRepository;)V", "editModel", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "getEditModel", "()Landroidx/lifecycle/MutableLiveData;", "setEditModel", "(Landroidx/lifecycle/MutableLiveData;)V", "cancelDailyPlan", "", "planDate", "", "userPlanRuleId", "", "planMark", "", "clockInMultiple", "recordParams", "", "", "", "clockInSingle", "planExperience", "planName", "deleteDailyPlan", "deleteMethod", "getDailyPlan", "date", "getDailyPlanCalendar", "updateExperience", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DailyPlanViewModel extends BaseViewModel {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String clock_in_mutiple = "clock_in_mutiple";
   public static final String clock_in_single = "clock_in_single";
   public static final String daily_plan_calendar = "daily_plan_calendar";
   public static final String daily_plan_cancel = "daily_plan_cancel";
   public static final String daily_plan_delete = "daily_plan_delete";
   public static final String daily_plan_list = "daily_plan_list";
   public static final String update_daily_data = "update_daily_data";
   public static final String update_experience = "update_experience";
   private MutableLiveData<Boolean> editModel;
   private final HomePageRepository repository;

   public DailyPlanViewModel() {
      this((HomePageRepository)null, 1, (DefaultConstructorMarker)null);
   }

   public DailyPlanViewModel(HomePageRepository var1) {
      Intrinsics.checkNotNullParameter(var1, "repository");
      super();
      this.repository = var1;
      this.editModel = new MutableLiveData(false);
   }

   // $FF: synthetic method
   public DailyPlanViewModel(HomePageRepository var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = new HomePageRepository();
      }

      this(var1);
   }

   public final void cancelDailyPlan(String var1, long var2, int var4) {
      Intrinsics.checkNotNullParameter(var1, "planDate");
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, true, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, var2, var4, (Continuation)null) {
         final String $planDate;
         final int $planMark;
         final long $userPlanRuleId;
         Object L$0;
         int label;
         final DailyPlanViewModel this$0;

         {
            this.this$0 = var1;
            this.$planDate = var2;
            this.$userPlanRuleId = var3;
            this.$planMark = var5;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            return (new <anonymous constructor>(this.this$0, this.$planDate, this.$userPlanRuleId, this.$planMark, var3)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            BaseViewModel var6;
            String var9;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var6 = (BaseViewModel)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               DailyPlanViewModel var10 = this.this$0;
               var6 = (BaseViewModel)var10;
               HomePageRepository var11 = var10.repository;
               var9 = this.$planDate;
               long var4 = this.$userPlanRuleId;
               Continuation var8 = (Continuation)this;
               this.L$0 = var6;
               this.label = 1;
               var1 = var11.cancelDailyPlan(var9, var4, var8);
               if (var1 == var7) {
                  return var7;
               }
            }

            Result var15 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<Object>, Unit>(this.$planMark, this.this$0) {
               final int $planMark;
               final DailyPlanViewModel this$0;

               {
                  this.$planMark = var1;
                  this.this$0 = var2;
               }

               public final void invoke(Result.Success<Object> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  String var2;
                  if (this.$planMark == 4) {
                     var2 = "日常习惯";
                  } else {
                     var2 = "每日计划";
                  }

                  SensorUtilsKt.bindTrack$default("143922495685369135246", MapsKt.mapOf(new Pair[]{TuplesKt.to("task_type", var2), TuplesKt.to("code", "143922495685369135246"), TuplesKt.to("userId", TPSKV.INSTANCE.getStudentId())}), false, (SensorType)null, (Function0)null, (Function2)null, 56, (Object)null);
                  this.this$0.setLiveData("daily_plan_cancel", var1);
               }
            });
            Function1 var16 = (Function1)(new Function1<Result.Error<Object>, Unit>(this.this$0) {
               final DailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Object> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("daily_plan_cancel", var1);
               }
            });
            var9 = (String)null;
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
      }), 8, (Object)null);
   }

   public final void clockInMultiple(String var1, List<? extends Map<String, ? extends Object>> var2) {
      Intrinsics.checkNotNullParameter(var1, "planDate");
      Intrinsics.checkNotNullParameter(var2, "recordParams");
      this.execute(2131821010, true, true, var2, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
         final String $planDate;
         Object L$0;
         int label;
         final DailyPlanViewModel this$0;

         {
            this.this$0 = var1;
            this.$planDate = var2;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            Function3 var4 = new <anonymous constructor>(this.this$0, this.$planDate, var3);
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
               DailyPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var8 = var6.repository;
               String var14 = this.$planDate;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var8.clockInMultiple(var14, var9, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var10 = (Result)var1;
            Function1 var13 = (Function1)(new Function1<Result.Success<Object>, Unit>(this.this$0) {
               final DailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Object> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  SensorUtilsKt.bindTrack$default("143922495685367451890", MapsKt.mapOf(new Pair[]{TuplesKt.to("task_type", "每日计划"), TuplesKt.to("code", "143922495685367451890"), TuplesKt.to("userId", TPSKV.INSTANCE.getStudentId())}), false, (SensorType)null, (Function0)null, (Function2)null, 56, (Object)null);
                  this.this$0.setLiveData("clock_in_mutiple", var1);
               }
            });
            Function1 var15 = (Function1)(new Function1<Result.Error<Object>, Unit>(this.this$0) {
               final DailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Object> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("clock_in_mutiple", var1);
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
               var11 = (Unit)var15.invoke(var10);
            } else if (var10 instanceof Result.NoNet) {
               var11 = (Unit)var15.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      }));
   }

   public final void clockInSingle(String var1, String var2, int var3, String var4, long var5) {
      Intrinsics.checkNotNullParameter(var1, "planDate");
      Intrinsics.checkNotNullParameter(var2, "planExperience");
      Intrinsics.checkNotNullParameter(var4, "planName");
      Pair var10 = TuplesKt.to("planDate", var1);
      Pair var11 = TuplesKt.to("planExperience", var2);
      Pair var7 = TuplesKt.to("planMark", var3);
      Pair var8 = TuplesKt.to("planName", var4);
      Pair var12 = TuplesKt.to("userPlanRuleId", var5);
      Function3 var9 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final DailyPlanViewModel this$0;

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
               DailyPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var7 = var6.repository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.clockInSingle(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<Object>, Unit>(this.this$0) {
               final DailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Object> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  SensorUtilsKt.bindTrack$default("143922495685364782482", MapsKt.mapOf(new Pair[]{TuplesKt.to("task_type", "每日计划"), TuplesKt.to("code", "143922495685364782482"), TuplesKt.to("userId", TPSKV.INSTANCE.getStudentId())}), false, (SensorType)null, (Function0)null, (Function2)null, 56, (Object)null);
                  this.this$0.setLiveData("clock_in_single", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Object>, Unit>(this.this$0) {
               final DailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Object> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("clock_in_single", var1);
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
      this.execute(2131821010, true, true, new Pair[]{var10, var11, var7, var8, var12}, var9);
   }

   public final void deleteDailyPlan(String var1, int var2, int var3, long var4) {
      Intrinsics.checkNotNullParameter(var1, "planDate");
      Pair[] var6;
      Pair[] var7;
      if (var2 >= 0) {
         var6 = new Pair[]{TuplesKt.to("planDate", var1), TuplesKt.to("deleteMethod", var2), TuplesKt.to("planMark", var3), TuplesKt.to("userPlanRuleId", var4)};
         var7 = var6;
      } else {
         var6 = new Pair[]{TuplesKt.to("planDate", var1), TuplesKt.to("planMark", var3), TuplesKt.to("userPlanRuleId", var4)};
         var7 = var6;
      }

      this.execute(2131821010, true, true, (Pair[])Arrays.copyOf(var7, var7.length), (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final DailyPlanViewModel this$0;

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
               DailyPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var13 = var6.repository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.deleteDailyPlan(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<Object>, Unit>(this.this$0) {
               final DailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Object> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("daily_plan_delete", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Object>, Unit>(this.this$0) {
               final DailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Object> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("daily_plan_delete", var1);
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
      }));
   }

   public final void getDailyPlan(String var1) {
      Intrinsics.checkNotNullParameter(var1, "date");
      Pair var2 = TuplesKt.to("userDate", var1);
      Function3 var3 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
         final String $date;
         Object L$0;
         int label;
         final DailyPlanViewModel this$0;

         {
            this.this$0 = var1;
            this.$date = var2;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            return (new <anonymous constructor>(this.this$0, this.$date, var3)).invokeSuspend(Unit.INSTANCE);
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
               DailyPlanViewModel var9 = this.this$0;
               var4 = (BaseViewModel)var9;
               HomePageRepository var7 = var9.repository;
               String var10 = this.$date;
               Continuation var6 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getDailyPlanList(var10, var6);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var14 = (Result)var1;
            Function1 var11 = (Function1)(new Function1<Result.Success<List<? extends DailyPlanItem>>, Unit>(this.this$0) {
               final DailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<List<DailyPlanItem>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("daily_plan_list", var1);
               }
            });
            Function1 var15 = (Function1)(new Function1<Result.Error<List<? extends DailyPlanItem>>, Unit>(this.this$0) {
               final DailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<List<DailyPlanItem>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("daily_plan_list", var1);
               }
            });
            Function1 var16 = (Function1)(new Function1<Result.NoData, Unit>(this.this$0) {
               final DailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.NoData var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("daily_plan_list", var1);
               }
            });
            String var8 = (String)null;
            Integer var18 = (Integer)null;
            if (var14 instanceof Result.NoData) {
               Result.NoData var19 = (Result.NoData)var14;
               var19.setDrawable((Integer)null);
               var19.setText((Integer)null);
               Unit var17 = (Unit)var16.invoke(var14);
            }

            boolean var3 = var14 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var14).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var14);
            Unit var12;
            if (var3) {
               Result.Success var13 = (Result.Success)var14;
               var13.getData();
               var13.setDismissLoading(true);
               var12 = (Unit)var11.invoke(var14);
            } else if (var14 instanceof Result.Error) {
               var12 = (Unit)var15.invoke(var14);
            } else if (var14 instanceof Result.NoNet) {
               var12 = (Unit)var15.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      });
      this.execute(2131821010, true, true, new Pair[]{var2}, var3);
   }

   public final void getDailyPlanCalendar(String var1) {
      Intrinsics.checkNotNullParameter(var1, "date");
      Pair var2 = TuplesKt.to("date", var1);
      Function3 var3 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
         final String $date;
         Object L$0;
         int label;
         final DailyPlanViewModel this$0;

         {
            this.this$0 = var1;
            this.$date = var2;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            return (new <anonymous constructor>(this.this$0, this.$date, var3)).invokeSuspend(Unit.INSTANCE);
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
               DailyPlanViewModel var9 = this.this$0;
               var4 = (BaseViewModel)var9;
               HomePageRepository var6 = var9.repository;
               String var7 = this.$date;
               Continuation var10 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var6.getDailyPlanList(var7, var10);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var14 = (Result)var1;
            Function1 var11 = (Function1)(new Function1<Result.Success<List<? extends DailyPlanItem>>, Unit>(this.this$0) {
               final DailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<List<DailyPlanItem>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("daily_plan_calendar", var1);
               }
            });
            Function1 var15 = (Function1)(new Function1<Result.Error<List<? extends DailyPlanItem>>, Unit>(this.this$0) {
               final DailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<List<DailyPlanItem>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("daily_plan_calendar", var1);
               }
            });
            Function1 var16 = (Function1)(new Function1<Result.NoData, Unit>(this.this$0) {
               final DailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.NoData var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("daily_plan_calendar", var1);
               }
            });
            String var8 = (String)null;
            Integer var18 = (Integer)null;
            if (var14 instanceof Result.NoData) {
               Result.NoData var19 = (Result.NoData)var14;
               var19.setDrawable((Integer)null);
               var19.setText((Integer)null);
               Unit var17 = (Unit)var16.invoke(var14);
            }

            boolean var3 = var14 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var14).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var14);
            Unit var12;
            if (var3) {
               Result.Success var13 = (Result.Success)var14;
               var13.getData();
               var13.setDismissLoading(true);
               var12 = (Unit)var11.invoke(var14);
            } else if (var14 instanceof Result.Error) {
               var12 = (Unit)var15.invoke(var14);
            } else if (var14 instanceof Result.NoNet) {
               var12 = (Unit)var15.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      });
      this.execute(2131821010, true, true, new Pair[]{var2}, var3);
   }

   public final MutableLiveData<Boolean> getEditModel() {
      return this.editModel;
   }

   public final void setEditModel(MutableLiveData<Boolean> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.editModel = var1;
   }

   public final void updateExperience(String var1, String var2, int var3, long var4) {
      Intrinsics.checkNotNullParameter(var1, "planDate");
      Intrinsics.checkNotNullParameter(var2, "planExperience");
      Pair var9 = TuplesKt.to("planDate", var1);
      Pair var7 = TuplesKt.to("planExperience", var2);
      Pair var10 = TuplesKt.to("planMark", var3);
      Pair var6 = TuplesKt.to("userPlanRuleId", var4);
      Function3 var8 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final DailyPlanViewModel this$0;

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
               DailyPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var13 = var6.repository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.updateExperience(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<Object>, Unit>(this.this$0) {
               final DailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Object> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("update_experience", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Object>, Unit>(this.this$0) {
               final DailyPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Object> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("update_experience", var1);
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
      this.execute(2131821010, true, true, new Pair[]{var9, var7, var10, var6}, var8);
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"},
      d2 = {"Lcom/tpln/clauncher/viewmodel/DailyPlanViewModel$Companion;", "", "()V", "clock_in_mutiple", "", "clock_in_single", "daily_plan_calendar", "daily_plan_cancel", "daily_plan_delete", "daily_plan_list", "update_daily_data", "update_experience", "app_tclRelease"},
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
