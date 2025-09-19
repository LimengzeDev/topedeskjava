package com.tpln.clauncher.repository;

import com.tpln.clauncher.api.DailyPlanService;
import com.tpln.clauncher.bean.DetermineStatus;
import com.tpln.clauncher.bean.HistoryPlan;
import com.tpln.clauncher.bean.IconCategory;
import com.tpln.clauncher.bean.PlanWarehouseBean;
import com.tpln.clauncher.bean.PlanWarehouseCategory;
import com.tpln.clauncher.bean.PlanWarehousePermissionsBean;
import com.tpln.clauncher.bean.SubjectBean;
import com.tpln.clauncher.bean.SubjectWeekBean;
import com.tpln.clauncher.bean.UnitBean;
import com.tpln.mvvm.repo.BaseRepository;
import com.tpln.network.entity.BaseModel;
import com.tpln.network.entity.BaseModelKt;
import com.tpln.network.entity.Result;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import okhttp3.RequestBody;

@Metadata(
   d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000f0\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001bJ%\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u000f0\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ%\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u000f0\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010!\u001a\u00020\"H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010#J\u001f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00052\u0006\u0010(\u001a\u00020\u001aH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"},
   d2 = {"Lcom/tpln/clauncher/repository/DailyPlanRepository;", "Lcom/tpln/mvvm/repo/BaseRepository;", "Lcom/tpln/clauncher/api/DailyPlanService;", "()V", "determineTime", "Lcom/tpln/network/entity/Result;", "Lcom/tpln/clauncher/bean/DetermineStatus;", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHistoryPlan", "", "Lcom/tpln/clauncher/bean/HistoryPlan;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getIcon", "", "Lcom/tpln/clauncher/bean/IconCategory;", "getPlanWarehouse", "Lcom/tpln/clauncher/bean/PlanWarehouseCategory;", "getTodayWeeklyPlanProgress", "Lcom/tpln/clauncher/bean/PlanWarehouseBean;", "getWeeklyPlanAuthority", "Lcom/tpln/clauncher/bean/PlanWarehousePermissionsBean;", "listBySubjectType", "Lcom/tpln/clauncher/bean/SubjectBean;", "subjectType", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listResource", "Lcom/tpln/clauncher/bean/SubjectWeekBean;", "listUnit", "Lcom/tpln/clauncher/bean/UnitBean;", "removeHistoryPlan", "userPlanRuleId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitEditPlan", "submitNewPlan", "Ljava/lang/Void;", "weeklyConfirmPop", "planId", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DailyPlanRepository extends BaseRepository<DailyPlanService> {
   public DailyPlanRepository() {
      super(DailyPlanService.class);
   }

   public final Object determineTime(RequestBody var1, Continuation<? super Result<DetermineStatus>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends DetermineStatus>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final DailyPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<DetermineStatus>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Object var8;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return var1;
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               DailyPlanService var6 = (DailyPlanService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var6.determineTime(var3, var5);
               var1 = var8;
               if (var8 == var4) {
                  return var4;
               }
            }

            BaseModel var9 = (BaseModel)var1;
            Continuation var7 = (Continuation)this;
            this.label = 2;
            var8 = BaseModelKt.executeResponse$default(var9, (Function3)null, (Function2)null, var7, 3, (Object)null);
            var1 = var8;
            if (var8 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var2);
   }

   public final Object getHistoryPlan(Continuation<? super Result<? extends List<HistoryPlan>>> var1) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends List<HistoryPlan>>>, Object>(this, (Continuation)null) {
         int label;
         final DailyPlanRepository this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends List<HistoryPlan>>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Object var7;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return var1;
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               DailyPlanService var3 = (DailyPlanService)this.this$0.getApi();
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var7 = var3.getHistoryPlan(var5);
               var1 = var7;
               if (var7 == var4) {
                  return var4;
               }
            }

            BaseModel var6 = (BaseModel)var1;
            Continuation var8 = (Continuation)this;
            this.label = 2;
            var7 = BaseModelKt.executeResponse$default(var6, (Function3)null, (Function2)null, var8, 3, (Object)null);
            var1 = var7;
            if (var7 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var1);
   }

   public final Object getIcon(Continuation<? super Result<? extends List<IconCategory>>> var1) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends List<? extends IconCategory>>>, Object>(this, (Continuation)null) {
         int label;
         final DailyPlanRepository this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends List<IconCategory>>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Object var7;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return var1;
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               DailyPlanService var5 = (DailyPlanService)this.this$0.getApi();
               Continuation var3 = (Continuation)this;
               this.label = 1;
               var7 = var5.getIcon(var3);
               var1 = var7;
               if (var7 == var4) {
                  return var4;
               }
            }

            BaseModel var8 = (BaseModel)var1;
            Continuation var6 = (Continuation)this;
            this.label = 2;
            var7 = BaseModelKt.executeResponse$default(var8, (Function3)null, (Function2)null, var6, 3, (Object)null);
            var1 = var7;
            if (var7 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var1);
   }

   public final Object getPlanWarehouse(Continuation<? super Result<? extends List<PlanWarehouseCategory>>> var1) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends List<? extends PlanWarehouseCategory>>>, Object>(this, (Continuation)null) {
         int label;
         final DailyPlanRepository this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends List<PlanWarehouseCategory>>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Continuation var5;
            Object var6;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return var1;
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               DailyPlanService var3 = (DailyPlanService)this.this$0.getApi();
               var5 = (Continuation)this;
               this.label = 1;
               var6 = var3.getPlanWarehouse(var5);
               var1 = var6;
               if (var6 == var4) {
                  return var4;
               }
            }

            BaseModel var7 = (BaseModel)var1;
            var5 = (Continuation)this;
            this.label = 2;
            var6 = BaseModelKt.executeResponse$default(var7, (Function3)null, (Function2)null, var5, 3, (Object)null);
            var1 = var6;
            if (var6 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var1);
   }

   public final Object getTodayWeeklyPlanProgress(RequestBody var1, Continuation<? super Result<PlanWarehouseBean>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends PlanWarehouseBean>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final DailyPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<PlanWarehouseBean>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Continuation var6;
            Object var7;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return var1;
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               DailyPlanService var3 = (DailyPlanService)this.this$0.getApi();
               RequestBody var5 = this.$requestBody;
               var6 = (Continuation)this;
               this.label = 1;
               var7 = var3.getTodayWeeklyPlanProgress(var5, var6);
               var1 = var7;
               if (var7 == var4) {
                  return var4;
               }
            }

            BaseModel var8 = (BaseModel)var1;
            var6 = (Continuation)this;
            this.label = 2;
            var7 = BaseModelKt.executeResponse$default(var8, (Function3)null, (Function2)null, var6, 3, (Object)null);
            var1 = var7;
            if (var7 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var2);
   }

   public final Object getWeeklyPlanAuthority(RequestBody var1, Continuation<? super Result<PlanWarehousePermissionsBean>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends PlanWarehousePermissionsBean>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final DailyPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<PlanWarehousePermissionsBean>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Object var8;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return var1;
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               DailyPlanService var6 = (DailyPlanService)this.this$0.getApi();
               RequestBody var5 = this.$requestBody;
               Continuation var3 = (Continuation)this;
               this.label = 1;
               var8 = var6.getWeeklyPlanAuthority(var5, var3);
               var1 = var8;
               if (var8 == var4) {
                  return var4;
               }
            }

            BaseModel var9 = (BaseModel)var1;
            Continuation var7 = (Continuation)this;
            this.label = 2;
            var8 = BaseModelKt.executeResponse$default(var9, (Function3)null, (Function2)null, var7, 3, (Object)null);
            var1 = var8;
            if (var8 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var2);
   }

   public final Object listBySubjectType(String var1, Continuation<? super Result<SubjectBean>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends SubjectBean>>, Object>(this, var1, (Continuation)null) {
         final String $subjectType;
         int label;
         final DailyPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$subjectType = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$subjectType, var1));
         }

         public final Object invoke(Continuation<? super Result<SubjectBean>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Object var8;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return var1;
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               DailyPlanService var3 = (DailyPlanService)this.this$0.getApi();
               String var6 = this.$subjectType;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var3.listBySubjectType(var6, var5);
               var1 = var8;
               if (var8 == var4) {
                  return var4;
               }
            }

            BaseModel var7 = (BaseModel)var1;
            Continuation var9 = (Continuation)this;
            this.label = 2;
            var8 = BaseModelKt.executeResponse$default(var7, (Function3)null, (Function2)null, var9, 3, (Object)null);
            var1 = var8;
            if (var8 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var2);
   }

   public final Object listResource(RequestBody var1, Continuation<? super Result<? extends List<SubjectWeekBean>>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends List<? extends SubjectWeekBean>>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final DailyPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends List<SubjectWeekBean>>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Object var8;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return var1;
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               DailyPlanService var6 = (DailyPlanService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var6.listResource(var3, var5);
               var1 = var8;
               if (var8 == var4) {
                  return var4;
               }
            }

            BaseModel var9 = (BaseModel)var1;
            Continuation var7 = (Continuation)this;
            this.label = 2;
            var8 = BaseModelKt.executeResponse$default(var9, (Function3)null, (Function2)null, var7, 3, (Object)null);
            var1 = var8;
            if (var8 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var2);
   }

   public final Object listUnit(RequestBody var1, Continuation<? super Result<? extends List<UnitBean>>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends List<? extends UnitBean>>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final DailyPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends List<UnitBean>>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Object var8;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return var1;
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               DailyPlanService var5 = (DailyPlanService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var3 = (Continuation)this;
               this.label = 1;
               var8 = var5.listUnit(var6, var3);
               var1 = var8;
               if (var8 == var4) {
                  return var4;
               }
            }

            BaseModel var9 = (BaseModel)var1;
            Continuation var7 = (Continuation)this;
            this.label = 2;
            var8 = BaseModelKt.executeResponse$default(var9, (Function3)null, (Function2)null, var7, 3, (Object)null);
            var1 = var8;
            if (var8 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var2);
   }

   public final Object removeHistoryPlan(long var1, Continuation<? super Result<String>> var3) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends String>>, Object>(this, var1, (Continuation)null) {
         final long $userPlanRuleId;
         int label;
         final DailyPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$userPlanRuleId = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$userPlanRuleId, var1));
         }

         public final Object invoke(Continuation<? super Result<String>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Object var9;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return var1;
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               DailyPlanService var5 = (DailyPlanService)this.this$0.getApi();
               long var3 = this.$userPlanRuleId;
               Continuation var7 = (Continuation)this;
               this.label = 1;
               var9 = var5.removeHistoryPlan(var3, var7);
               var1 = var9;
               if (var9 == var6) {
                  return var6;
               }
            }

            BaseModel var8 = (BaseModel)var1;
            Continuation var10 = (Continuation)this;
            this.label = 2;
            var9 = BaseModelKt.executeResponse$default(var8, (Function3)null, (Function2)null, var10, 3, (Object)null);
            var1 = var9;
            if (var9 == var6) {
               return var6;
            } else {
               return var1;
            }
         }
      }), var3);
   }

   public final Object submitEditPlan(RequestBody var1, Continuation<? super Result<String>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends String>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final DailyPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<String>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Object var8;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return var1;
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               DailyPlanService var5 = (DailyPlanService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var3 = (Continuation)this;
               this.label = 1;
               var8 = var5.submitEditPlan(var6, var3);
               var1 = var8;
               if (var8 == var4) {
                  return var4;
               }
            }

            BaseModel var9 = (BaseModel)var1;
            Continuation var7 = (Continuation)this;
            this.label = 2;
            var8 = BaseModelKt.executeResponse$default(var9, (Function3)null, (Function2)null, var7, 3, (Object)null);
            var1 = var8;
            if (var8 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var2);
   }

   public final Object submitNewPlan(RequestBody var1, Continuation<? super Result<Void>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Void>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final DailyPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<Void>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Continuation var6;
            Object var7;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return var1;
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               DailyPlanService var5 = (DailyPlanService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               var6 = (Continuation)this;
               this.label = 1;
               var7 = var5.submitNewPlan(var3, var6);
               var1 = var7;
               if (var7 == var4) {
                  return var4;
               }
            }

            BaseModel var8 = (BaseModel)var1;
            var6 = (Continuation)this;
            this.label = 2;
            var7 = BaseModelKt.executeResponse$default(var8, (Function3)null, (Function2)null, var6, 3, (Object)null);
            var1 = var7;
            if (var7 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var2);
   }

   public final Object weeklyConfirmPop(String var1, Continuation<? super Result<Void>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Void>>, Object>(this, var1, (Continuation)null) {
         final String $planId;
         int label;
         final DailyPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$planId = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$planId, var1));
         }

         public final Object invoke(Continuation<? super Result<Void>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Object var8;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return var1;
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               DailyPlanService var5 = (DailyPlanService)this.this$0.getApi();
               String var3 = this.$planId;
               Continuation var6 = (Continuation)this;
               this.label = 1;
               var8 = var5.weeklyConfirmPop(var3, var6);
               var1 = var8;
               if (var8 == var4) {
                  return var4;
               }
            }

            BaseModel var7 = (BaseModel)var1;
            Continuation var9 = (Continuation)this;
            this.label = 2;
            var8 = BaseModelKt.executeResponse$default(var7, (Function3)null, (Function2)null, var9, 3, (Object)null);
            var1 = var8;
            if (var8 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var2);
   }
}
