package com.tpln.clauncher.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tpln.clauncher.bean.LockedDatesBean;
import com.tpln.clauncher.bean.ResourceModule;
import com.tpln.clauncher.bean.SubjectPlan;
import com.tpln.clauncher.bean.WeekPlan;
import com.tpln.clauncher.bean.WeeklyPlanAuthorityBean;
import com.tpln.clauncher.repository.WeekPlanRepository;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.Iterator;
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
   d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 $2\u00020\u0001:\u0001$B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004JN\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bJ\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012J\u0006\u0010\u0015\u001a\u00020\u0006J\u0012\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00130\u0012J\u001e\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00130\u0012J\u000e\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\"J\u0012\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"},
   d2 = {"Lcom/tpln/clauncher/viewmodel/AddWeekPlanViewModel;", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "repository", "Lcom/tpln/clauncher/repository/WeekPlanRepository;", "(Lcom/tpln/clauncher/repository/WeekPlanRepository;)V", "getResourceModule", "", "subjectType", "", "pressId", "unitId", "userResourcePlanId", "resourceId", "unitPracticeId", "sprintUnit", "moduleCode", "pressCode", "getResourceModuleResult", "Landroidx/lifecycle/LiveData;", "Lcom/tpln/network/entity/Result;", "Lcom/tpln/clauncher/bean/ResourceModule;", "getWeeklyPlanAuthority", "getWeeklyPlanAuthorityResult", "Lcom/tpln/clauncher/bean/WeeklyPlanAuthorityBean;", "listLockedDates", "year", "", "month", "planId", "", "listLockedDatesResult", "Lcom/tpln/clauncher/bean/LockedDatesBean;", "saveOrUpdateWeeklyPlan", "submitPlan", "Lcom/tpln/clauncher/bean/WeekPlan;", "saveOrUpdateWeeklyPlanResult", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AddWeekPlanViewModel extends BaseViewModel {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String GET_RESOURCE_MODULE = "GET_RESOURCE_MODULE";
   public static final String LIST_LOCK_DATE = "LIST_LOCK_DATE";
   public static final String SUBMIT = "SUBMIT";
   public static final String WEEKLY_PLAN_AUTHORITY = "WEEKLY_PLAN_AUTHORITY";
   private final WeekPlanRepository repository;

   public AddWeekPlanViewModel() {
      this((WeekPlanRepository)null, 1, (DefaultConstructorMarker)null);
   }

   public AddWeekPlanViewModel(WeekPlanRepository var1) {
      Intrinsics.checkNotNullParameter(var1, "repository");
      super();
      this.repository = var1;
   }

   // $FF: synthetic method
   public AddWeekPlanViewModel(WeekPlanRepository var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = new WeekPlanRepository();
      }

      this(var1);
   }

   public final void getResourceModule(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9) {
      Intrinsics.checkNotNullParameter(var1, "subjectType");
      Intrinsics.checkNotNullParameter(var2, "pressId");
      Intrinsics.checkNotNullParameter(var3, "unitId");
      Intrinsics.checkNotNullParameter(var4, "userResourcePlanId");
      Intrinsics.checkNotNullParameter(var5, "resourceId");
      Intrinsics.checkNotNullParameter(var6, "unitPracticeId");
      Intrinsics.checkNotNullParameter(var7, "sprintUnit");
      Intrinsics.checkNotNullParameter(var8, "moduleCode");
      Intrinsics.checkNotNullParameter(var9, "pressCode");
      Pair var11 = TuplesKt.to("subjectType", var1);
      Pair var15 = TuplesKt.to("resourceId", var5);
      Pair var12 = TuplesKt.to("pressId", var2);
      Pair var13 = TuplesKt.to("unitId", var3);
      Pair var14 = TuplesKt.to("userResourcePlanId", var4);
      Pair var16 = TuplesKt.to("unitPracticeId", var6);
      Pair var17 = TuplesKt.to("sprintUnit", var7);
      Pair var18 = TuplesKt.to("moduleCode", var8);
      Pair var19 = TuplesKt.to("pressCode", var9);
      Function3 var10 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final AddWeekPlanViewModel this$0;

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
               AddWeekPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               WeekPlanRepository var7 = var6.repository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getResourceModule(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<ResourceModule>, Unit>(this.this$0) {
               final AddWeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<ResourceModule> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("GET_RESOURCE_MODULE", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<ResourceModule>, Unit>(this.this$0) {
               final AddWeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<ResourceModule> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("GET_RESOURCE_MODULE", var1);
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
      this.execute(2131821010, true, true, new Pair[]{var11, var15, var12, var13, var14, var16, var17, var18, var19}, var10);
   }

   public final LiveData<Result<ResourceModule>> getResourceModuleResult() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("GET_RESOURCE_MODULE") != null) {
         var2.getMData().remove("GET_RESOURCE_MODULE");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("GET_RESOURCE_MODULE", var1);
      return (LiveData)var1;
   }

   public final void getWeeklyPlanAuthority() {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, true, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final AddWeekPlanViewModel this$0;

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
               AddWeekPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               WeekPlanRepository var13 = var6.repository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.getWeeklyPlanAuthority(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<WeeklyPlanAuthorityBean>, Unit>(this.this$0) {
               final AddWeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<WeeklyPlanAuthorityBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("WEEKLY_PLAN_AUTHORITY", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<WeeklyPlanAuthorityBean>, Unit>(this.this$0) {
               final AddWeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<WeeklyPlanAuthorityBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("WEEKLY_PLAN_AUTHORITY", var1);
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
      }), 8, (Object)null);
   }

   public final LiveData<Result<WeeklyPlanAuthorityBean>> getWeeklyPlanAuthorityResult() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("WEEKLY_PLAN_AUTHORITY") != null) {
         var1.getMData().remove("WEEKLY_PLAN_AUTHORITY");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("WEEKLY_PLAN_AUTHORITY", var2);
      return (LiveData)var2;
   }

   public final void listLockedDates(int var1, int var2, long var3) {
      Pair var7 = TuplesKt.to("planId", var3);
      Pair var5 = TuplesKt.to("year", var1);
      Pair var6 = TuplesKt.to("month", var2);
      Function3 var8 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final AddWeekPlanViewModel this$0;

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
               AddWeekPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               WeekPlanRepository var13 = var6.repository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.listLockedDates(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<LockedDatesBean>, Unit>(this.this$0) {
               final AddWeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<LockedDatesBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("LIST_LOCK_DATE", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<LockedDatesBean>, Unit>(this.this$0) {
               final AddWeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<LockedDatesBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("LIST_LOCK_DATE", var1);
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
      this.execute(2131821010, true, true, new Pair[]{var7, var5, var6}, var8);
   }

   public final LiveData<Result<LockedDatesBean>> listLockedDatesResult() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("LIST_LOCK_DATE") != null) {
         var1.getMData().remove("LIST_LOCK_DATE");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("LIST_LOCK_DATE", var2);
      return (LiveData)var2;
   }

   public final void saveOrUpdateWeeklyPlan(WeekPlan var1) {
      Intrinsics.checkNotNullParameter(var1, "submitPlan");
      List var2 = var1.getSubjectPlans();
      if (var2 != null) {
         Iterator var3 = ((Iterable)var2).iterator();

         while(var3.hasNext()) {
            ((SubjectPlan)var3.next()).setModuleInfoVosSel((List)null);
         }
      }

      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, var1, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final AddWeekPlanViewModel this$0;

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
               AddWeekPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               WeekPlanRepository var7 = var6.repository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.saveOrUpdateWeeklyPlan(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<String>, Unit>(this.this$0) {
               final AddWeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<String> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("SUBMIT", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<String>, Unit>(this.this$0) {
               final AddWeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<String> var1) {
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

   public final LiveData<Result<String>> saveOrUpdateWeeklyPlanResult() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("SUBMIT") != null) {
         var2.getMData().remove("SUBMIT");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("SUBMIT", var1);
      return (LiveData)var1;
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"},
      d2 = {"Lcom/tpln/clauncher/viewmodel/AddWeekPlanViewModel$Companion;", "", "()V", "GET_RESOURCE_MODULE", "", "LIST_LOCK_DATE", "SUBMIT", "WEEKLY_PLAN_AUTHORITY", "app_tclRelease"},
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
