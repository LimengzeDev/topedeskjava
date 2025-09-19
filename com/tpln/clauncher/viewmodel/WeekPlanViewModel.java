package com.tpln.clauncher.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tpln.clauncher.bean.PlanSwitchBean;
import com.tpln.clauncher.bean.PopWindowBean;
import com.tpln.clauncher.bean.WeekPlanRecent;
import com.tpln.clauncher.bean.WeeklyPlanAuthorityBean;
import com.tpln.clauncher.bean.YearWeekInfo;
import com.tpln.clauncher.repository.WeekPlanRepository;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.RequestBody;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0017\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u000f0\u000eJ\u000e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\u0006J\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"},
   d2 = {"Lcom/tpln/clauncher/viewmodel/WeekPlanViewModel;", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "repository", "Lcom/tpln/clauncher/repository/WeekPlanRepository;", "(Lcom/tpln/clauncher/repository/WeekPlanRepository;)V", "getDailyPlan", "", "planId", "", "(Ljava/lang/Long;)V", "getPopWindow", "type", "", "getPopWindowResult", "Landroidx/lifecycle/LiveData;", "Lkotlin/Pair;", "", "getPreviousNextWeeklyPlan", "getWeeklyPlanAuthority", "listUserPlanMenu", "updatePopWindow", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class WeekPlanViewModel extends BaseViewModel {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String GET_POP_WINDOW = "get_pop_window";
   public static final String GET_WEEKLY_PLANS_BY_MONTH = "get_weekly_plans_by_month";
   public static final String GET_WEEKLY_PLAN_AUTHORITY = "get_weekly_plan_authority";
   public static final String RECENT_WEEK_PLAN = "recent_week_plan";
   public static final String RECENT_WEEK_PLAN_PREVIOUS_NEXT = "recent_week_plan_previous_next";
   private final WeekPlanRepository repository;

   public WeekPlanViewModel() {
      this((WeekPlanRepository)null, 1, (DefaultConstructorMarker)null);
   }

   public WeekPlanViewModel(WeekPlanRepository var1) {
      Intrinsics.checkNotNullParameter(var1, "repository");
      super();
      this.repository = var1;
   }

   // $FF: synthetic method
   public WeekPlanViewModel(WeekPlanRepository var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = new WeekPlanRepository();
      }

      this(var1);
   }

   // $FF: synthetic method
   public static void getDailyPlan$default(WeekPlanViewModel var0, Long var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      var0.getDailyPlan(var1);
   }

   public final void getDailyPlan(Long var1) {
      Pair[] var3;
      if (var1 != null && var1 != 0L) {
         Pair[] var2 = new Pair[]{TuplesKt.to("planId", var1)};
         var3 = var2;
      } else {
         var3 = new Pair[0];
      }

      this.execute(2131821010, true, true, (Pair[])Arrays.copyOf(var3, var3.length), (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final WeekPlanViewModel this$0;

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
               WeekPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               WeekPlanRepository var13 = var6.repository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.getRecentWeeklyPlan(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<WeekPlanRecent>, Unit>(this.this$0) {
               final WeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<WeekPlanRecent> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("recent_week_plan", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<WeekPlanRecent>, Unit>(this.this$0) {
               final WeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<WeekPlanRecent> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("recent_week_plan", var1);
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

   public final void getPopWindow(int var1) {
      BaseViewModel var3 = (BaseViewModel)this;
      Pair var2 = TuplesKt.to("type", var1);
      Function3 var4 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
         final int $type;
         Object L$0;
         int label;
         final WeekPlanViewModel this$0;

         {
            this.this$0 = var1;
            this.$type = var2;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            Function3 var4 = new <anonymous constructor>(this.this$0, this.$type, var3);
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
               WeekPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               WeekPlanRepository var7 = var6.repository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getPopWindow(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<PopWindowBean>, Unit>(this.this$0, this.$type) {
               final int $type;
               final WeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
                  this.$type = var2;
               }

               public final void invoke(Result.Success<PopWindowBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  WeekPlanViewModel var4 = this.this$0;
                  int var2 = this.$type;
                  PopWindowBean var5 = (PopWindowBean)var1.getData();
                  boolean var3;
                  if (var5 != null) {
                     var3 = var5.getShowPopWindow();
                  } else {
                     var3 = false;
                  }

                  var4.setLiveData("get_pop_window", new Pair(var2, var3));
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<PopWindowBean>, Unit>(this.this$0, this.$type) {
               final int $type;
               final WeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
                  this.$type = var2;
               }

               public final void invoke(Result.Error<PopWindowBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("get_pop_window", new Pair(this.$type, false));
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
      BaseViewModel.execute$default(var3, 2131821010, true, false, new Pair[]{var2}, var4, 4, (Object)null);
   }

   public final LiveData<Pair<Integer, Boolean>> getPopWindowResult() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("get_pop_window") != null) {
         var1.getMData().remove("get_pop_window");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("get_pop_window", var2);
      return (LiveData)var2;
   }

   public final void getPreviousNextWeeklyPlan(long var1) {
      Pair var3 = TuplesKt.to("planId", var1);
      Function3 var4 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final WeekPlanViewModel this$0;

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
               WeekPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               WeekPlanRepository var13 = var6.repository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.getPreviousNextWeeklyPlan(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<PlanSwitchBean>, Unit>(this.this$0) {
               final WeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<PlanSwitchBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("recent_week_plan_previous_next", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<PlanSwitchBean>, Unit>(this.this$0) {
               final WeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<PlanSwitchBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("recent_week_plan_previous_next", var1);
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
      });
      this.execute(2131821010, true, true, new Pair[]{var3}, var4);
   }

   public final void getWeeklyPlanAuthority() {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, true, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final WeekPlanViewModel this$0;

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
               WeekPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               WeekPlanRepository var7 = var6.repository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getWeeklyPlanAuthority(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<WeeklyPlanAuthorityBean>, Unit>(this.this$0) {
               final WeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<WeeklyPlanAuthorityBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("get_weekly_plan_authority", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<WeeklyPlanAuthorityBean>, Unit>(this.this$0) {
               final WeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<WeeklyPlanAuthorityBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("get_weekly_plan_authority", var1);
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
      }), 8, (Object)null);
   }

   public final void listUserPlanMenu() {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, true, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final WeekPlanViewModel this$0;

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
               WeekPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               WeekPlanRepository var7 = var6.repository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.listUserPlanMenu(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<List<? extends YearWeekInfo>>, Unit>(this.this$0) {
               final WeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<List<YearWeekInfo>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("get_weekly_plans_by_month", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<List<? extends YearWeekInfo>>, Unit>(this.this$0) {
               final WeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<List<YearWeekInfo>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("get_weekly_plans_by_month", var1);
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
      }), 8, (Object)null);
   }

   public final void updatePopWindow(int var1) {
      BaseViewModel var3 = (BaseViewModel)this;
      Pair var2 = TuplesKt.to("type", var1);
      Function3 var4 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final WeekPlanViewModel this$0;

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
               WeekPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               WeekPlanRepository var7 = var6.repository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.updatePopWindow(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)null.INSTANCE;
            Function1 var14 = (Function1)null.INSTANCE;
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
               if (var9 != null) {
                  var11.setDismissLoading(true);
                  var10 = (Unit)var9.invoke(var12);
               }
            } else if (var12 instanceof Result.Error) {
               if (var14 != null) {
                  var10 = (Unit)var14.invoke(var12);
               }
            } else if (var12 instanceof Result.NoNet && var14 != null) {
               var10 = (Unit)var14.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      });
      BaseViewModel.execute$default(var3, 2131821010, true, false, new Pair[]{var2}, var4, 4, (Object)null);
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"},
      d2 = {"Lcom/tpln/clauncher/viewmodel/WeekPlanViewModel$Companion;", "", "()V", "GET_POP_WINDOW", "", "GET_WEEKLY_PLANS_BY_MONTH", "GET_WEEKLY_PLAN_AUTHORITY", "RECENT_WEEK_PLAN", "RECENT_WEEK_PLAN_PREVIOUS_NEXT", "app_tclRelease"},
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
