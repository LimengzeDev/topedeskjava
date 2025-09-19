package com.tpln.clauncher.repository;

import com.tpln.clauncher.api.WeekPlanService;
import com.tpln.clauncher.bean.LockedDatesBean;
import com.tpln.clauncher.bean.PlanSwitchBean;
import com.tpln.clauncher.bean.PopWindowBean;
import com.tpln.clauncher.bean.ResourceModule;
import com.tpln.clauncher.bean.WeekPlanRecent;
import com.tpln.clauncher.bean.WeeklyPlanAuthorityBean;
import com.tpln.clauncher.bean.YearWeekInfo;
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
   d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ%\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"},
   d2 = {"Lcom/tpln/clauncher/repository/WeekPlanRepository;", "Lcom/tpln/mvvm/repo/BaseRepository;", "Lcom/tpln/clauncher/api/WeekPlanService;", "()V", "getPopWindow", "Lcom/tpln/network/entity/Result;", "Lcom/tpln/clauncher/bean/PopWindowBean;", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPreviousNextWeeklyPlan", "Lcom/tpln/clauncher/bean/PlanSwitchBean;", "getRecentWeeklyPlan", "Lcom/tpln/clauncher/bean/WeekPlanRecent;", "getResourceModule", "Lcom/tpln/clauncher/bean/ResourceModule;", "getWeeklyPlanAuthority", "Lcom/tpln/clauncher/bean/WeeklyPlanAuthorityBean;", "listLockedDates", "Lcom/tpln/clauncher/bean/LockedDatesBean;", "listUserPlanMenu", "", "Lcom/tpln/clauncher/bean/YearWeekInfo;", "saveOrUpdateWeeklyPlan", "", "updatePopWindow", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class WeekPlanRepository extends BaseRepository<WeekPlanService> {
   public WeekPlanRepository() {
      super(WeekPlanService.class);
   }

   public final Object getPopWindow(RequestBody var1, Continuation<? super Result<PopWindowBean>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends PopWindowBean>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final WeekPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<PopWindowBean>> var1) {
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
               WeekPlanService var5 = (WeekPlanService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var3 = (Continuation)this;
               this.label = 1;
               var8 = var5.getPopWindow(var6, var3);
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

   public final Object getPreviousNextWeeklyPlan(RequestBody var1, Continuation<? super Result<PlanSwitchBean>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends PlanSwitchBean>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final WeekPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<PlanSwitchBean>> var1) {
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
               WeekPlanService var5 = (WeekPlanService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var3 = (Continuation)this;
               this.label = 1;
               var8 = var5.getPreviousNextWeeklyPlan(var6, var3);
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

   public final Object getRecentWeeklyPlan(RequestBody var1, Continuation<? super Result<WeekPlanRecent>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends WeekPlanRecent>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final WeekPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<WeekPlanRecent>> var1) {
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
               WeekPlanService var6 = (WeekPlanService)this.this$0.getApi();
               RequestBody var5 = this.$requestBody;
               Continuation var3 = (Continuation)this;
               this.label = 1;
               var8 = var6.getRecentWeeklyPlan(var5, var3);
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

   public final Object getResourceModule(RequestBody var1, Continuation<? super Result<ResourceModule>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends ResourceModule>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final WeekPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<ResourceModule>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Continuation var3;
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
               WeekPlanService var6 = (WeekPlanService)this.this$0.getApi();
               RequestBody var5 = this.$requestBody;
               var3 = (Continuation)this;
               this.label = 1;
               var8 = var6.getResourceModule(var5, var3);
               var1 = var8;
               if (var8 == var4) {
                  return var4;
               }
            }

            BaseModel var7 = (BaseModel)var1;
            var3 = (Continuation)this;
            this.label = 2;
            var8 = BaseModelKt.executeResponse$default(var7, (Function3)null, (Function2)null, var3, 3, (Object)null);
            var1 = var8;
            if (var8 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var2);
   }

   public final Object getWeeklyPlanAuthority(RequestBody var1, Continuation<? super Result<WeeklyPlanAuthorityBean>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends WeeklyPlanAuthorityBean>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final WeekPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<WeeklyPlanAuthorityBean>> var1) {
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
               WeekPlanService var6 = (WeekPlanService)this.this$0.getApi();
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

   public final Object listLockedDates(RequestBody var1, Continuation<? super Result<LockedDatesBean>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends LockedDatesBean>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final WeekPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<LockedDatesBean>> var1) {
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
               WeekPlanService var5 = (WeekPlanService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               var6 = (Continuation)this;
               this.label = 1;
               var7 = var5.listLockedDates(var3, var6);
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

   public final Object listUserPlanMenu(RequestBody var1, Continuation<? super Result<? extends List<YearWeekInfo>>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends List<? extends YearWeekInfo>>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final WeekPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends List<YearWeekInfo>>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Continuation var3;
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
               WeekPlanService var6 = (WeekPlanService)this.this$0.getApi();
               RequestBody var5 = this.$requestBody;
               var3 = (Continuation)this;
               this.label = 1;
               var8 = var6.listUserPlanMenu(var5, var3);
               var1 = var8;
               if (var8 == var4) {
                  return var4;
               }
            }

            BaseModel var7 = (BaseModel)var1;
            var3 = (Continuation)this;
            this.label = 2;
            var8 = BaseModelKt.executeResponse$default(var7, (Function3)null, (Function2)null, var3, 3, (Object)null);
            var1 = var8;
            if (var8 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var2);
   }

   public final Object saveOrUpdateWeeklyPlan(RequestBody var1, Continuation<? super Result<String>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends String>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final WeekPlanRepository this$0;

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
               WeekPlanService var5 = (WeekPlanService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               Continuation var6 = (Continuation)this;
               this.label = 1;
               var8 = var5.saveOrUpdateWeeklyPlan(var3, var6);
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

   public final Object updatePopWindow(RequestBody var1, Continuation<? super Result<? extends Object>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final WeekPlanRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends Object>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Continuation var3;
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
               WeekPlanService var5 = (WeekPlanService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               var3 = (Continuation)this;
               this.label = 1;
               var8 = var5.updatePopWindow(var6, var3);
               var1 = var8;
               if (var8 == var4) {
                  return var4;
               }
            }

            BaseModel var7 = (BaseModel)var1;
            var3 = (Continuation)this;
            this.label = 2;
            var8 = BaseModelKt.executeResponse$default(var7, (Function3)null, (Function2)null, var3, 3, (Object)null);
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
