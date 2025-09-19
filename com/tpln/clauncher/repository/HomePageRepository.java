package com.tpln.clauncher.repository;

import com.tpln.clauncher.api.HomePageService;
import com.tpln.clauncher.bean.CheckControllModel;
import com.tpln.clauncher.bean.DailyPlanItem;
import com.tpln.clauncher.bean.EnterIReadingModel;
import com.tpln.clauncher.bean.PayInfoBean;
import com.tpln.clauncher.bean.ProductAccountModel;
import com.tpln.clauncher.bean.ProductInfo;
import com.tpln.clauncher.bean.SystemPortrait;
import com.tpln.core.bean.DesktopPowerEntity;
import com.tpln.desktop_login.bean.ApplicationItem;
import com.tpln.desktop_login.bean.EditionVO;
import com.tpln.desktop_login.bean.FunctionSwitchBean;
import com.tpln.mvvm.repo.BaseRepository;
import com.tpln.network.entity.BaseModel;
import com.tpln.network.entity.BaseModelKt;
import com.tpln.network.entity.Result;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import okhttp3.RequestBody;
import retrofit2.http.Query;

@Metadata(
   d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ+\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\r0\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J+\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\r0\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00052\b\b\u0001\u0010\u0014\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J'\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u001f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J%\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J%\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001c0\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J1\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010%J\u001f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u001f\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J%\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u001c0\u00052\u0006\u0010+\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010.J\u001f\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u001f\u00101\u001a\b\u0012\u0004\u0012\u0002020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u001f\u00103\u001a\b\u0012\u0004\u0012\u0002040\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u001f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0017\u00106\u001a\b\u0012\u0004\u0012\u0002070\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010.J\u001d\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u001c0\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010.J\u001f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010.J\u001f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u001f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J!\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010?\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006@"},
   d2 = {"Lcom/tpln/clauncher/repository/HomePageRepository;", "Lcom/tpln/mvvm/repo/BaseRepository;", "Lcom/tpln/clauncher/api/HomePageService;", "()V", "cancelDailyPlan", "Lcom/tpln/network/entity/Result;", "", "planDate", "", "userPlanRuleId", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkEnglishPower", "", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkFlashLetterPower", "checkPassword", "", "password", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clockInMultiple", "(Ljava/lang/String;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clockInSingle", "closeRenewPopup", "deleteDailyPlan", "getAppList", "", "Lcom/tpln/desktop_login/bean/ApplicationItem;", "getAppStatus", "Lcom/tpln/clauncher/bean/EnterIReadingModel;", "getBlackFuncListConfig", "", "Lcom/tpln/desktop_login/bean/FunctionSwitchBean;", "registerSource", "", "(Lokhttp3/RequestBody;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getChineseTime", "Lcom/tpln/clauncher/bean/CheckControllModel;", "getContactAI", "getDailyPlanList", "Lcom/tpln/clauncher/bean/DailyPlanItem;", "userDate", "getInformation", "Lcom/tpln/clauncher/bean/ProductInfo;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPayInfo", "Lcom/tpln/clauncher/bean/PayInfoBean;", "getPower", "Lcom/tpln/core/bean/DesktopPowerEntity;", "getProductPowerDetail", "Lcom/tpln/clauncher/bean/ProductAccountModel;", "getRenewPopup", "getSouGouVersion", "Lcom/tpln/desktop_login/bean/EditionVO;", "getSystemPortraitList", "Lcom/tpln/clauncher/bean/SystemPortrait;", "insertLocationRecord", "locationIsRecord", "logOut", "updateExperience", "updatePortraitUrl", "portraitUrl", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class HomePageRepository extends BaseRepository<HomePageService> {
   public HomePageRepository() {
      super(HomePageService.class);
   }

   // $FF: synthetic method
   public static Object getBlackFuncListConfig$default(HomePageRepository var0, RequestBody var1, Integer var2, Continuation var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      return var0.getBlackFuncListConfig(var1, var2, var3);
   }

   public final Object cancelDailyPlan(String var1, long var2, Continuation<? super Result<? extends Object>> var4) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, var2, (Continuation)null) {
         final String $planDate;
         final long $userPlanRuleId;
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
            this.$planDate = var2;
            this.$userPlanRuleId = var3;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$planDate, this.$userPlanRuleId, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends Object>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Continuation var8;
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
               HomePageService var7 = (HomePageService)this.this$0.getApi();
               String var5 = this.$planDate;
               long var3 = this.$userPlanRuleId;
               var8 = (Continuation)this;
               this.label = 1;
               var9 = var7.cancelDailyPlan(var5, var3, var8);
               var1 = var9;
               if (var9 == var6) {
                  return var6;
               }
            }

            BaseModel var10 = (BaseModel)var1;
            var8 = (Continuation)this;
            this.label = 2;
            var9 = BaseModelKt.executeResponse$default(var10, (Function3)null, (Function2)null, var8, 3, (Object)null);
            var1 = var9;
            if (var9 == var6) {
               return var6;
            } else {
               return var1;
            }
         }
      }), var4);
   }

   public final Object checkEnglishPower(RequestBody var1, Continuation<? super Result<? extends Map<String, ? extends Object>>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Map<String, ? extends Object>>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends Map<String, ? extends Object>>> var1) {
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
               HomePageService var5 = (HomePageService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               var3 = (Continuation)this;
               this.label = 1;
               var8 = var5.checkEnglishPower(var6, var3);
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

   public final Object checkFlashLetterPower(RequestBody var1, Continuation<? super Result<? extends Map<String, ? extends Object>>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Map<String, ? extends Object>>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends Map<String, ? extends Object>>> var1) {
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
               HomePageService var3 = (HomePageService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var3.checkFlashLetterPower(var6, var5);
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

   public final Object checkPassword(@Query("password ") String var1, Continuation<? super Result<Boolean>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Boolean>>, Object>(this, var1, (Continuation)null) {
         final String $password;
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
            this.$password = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$password, var1));
         }

         public final Object invoke(Continuation<? super Result<Boolean>> var1) {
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
               HomePageService var3 = (HomePageService)this.this$0.getApi();
               String var6 = this.$password;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var3.checkPassword(var6, var5);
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

   public final Object clockInMultiple(String var1, RequestBody var2, Continuation<? super Result<? extends Object>> var3) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, var2, (Continuation)null) {
         final String $planDate;
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
            this.$planDate = var2;
            this.$requestBody = var3;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$planDate, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends Object>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Continuation var3;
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
               HomePageService var7 = (HomePageService)this.this$0.getApi();
               String var5 = this.$planDate;
               RequestBody var6 = this.$requestBody;
               var3 = (Continuation)this;
               this.label = 1;
               var9 = var7.clockInMultiple(var5, var6, var3);
               var1 = var9;
               if (var9 == var4) {
                  return var4;
               }
            }

            BaseModel var8 = (BaseModel)var1;
            var3 = (Continuation)this;
            this.label = 2;
            var9 = BaseModelKt.executeResponse$default(var8, (Function3)null, (Function2)null, var3, 3, (Object)null);
            var1 = var9;
            if (var9 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var3);
   }

   public final Object clockInSingle(RequestBody var1, Continuation<? super Result<? extends Object>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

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
               HomePageService var6 = (HomePageService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var6.clockInSingle(var3, var5);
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

   public final Object closeRenewPopup(RequestBody var1, Continuation<? super Result<? extends Object>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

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
               HomePageService var3 = (HomePageService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var3.closeRenewPopup(var6, var5);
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

   public final Object deleteDailyPlan(RequestBody var1, Continuation<? super Result<? extends Object>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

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
               HomePageService var3 = (HomePageService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var3.deleteDailyPlan(var6, var5);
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

   public final Object getAppList(RequestBody var1, Continuation<? super Result<? extends List<ApplicationItem>>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends List<? extends ApplicationItem>>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends List<ApplicationItem>>> var1) {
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
               HomePageService var6 = (HomePageService)this.this$0.getApi();
               RequestBody var5 = this.$requestBody;
               var3 = (Continuation)this;
               this.label = 1;
               var8 = var6.getAppList(var5, var3);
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

   public final Object getAppStatus(RequestBody var1, Continuation<? super Result<? extends List<EnterIReadingModel>>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends List<? extends EnterIReadingModel>>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends List<EnterIReadingModel>>> var1) {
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
               HomePageService var3 = (HomePageService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var3.getStatus(var6, var5);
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

   public final Object getBlackFuncListConfig(RequestBody var1, Integer var2, Continuation<? super Result<? extends List<FunctionSwitchBean>>> var3) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends List<FunctionSwitchBean>>>, Object>(this, var1, var2, (Continuation)null) {
         final Integer $registerSource;
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
            this.$registerSource = var3;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, this.$registerSource, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends List<FunctionSwitchBean>>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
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
               HomePageService var3 = (HomePageService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Integer var5 = this.$registerSource;
               Continuation var7 = (Continuation)this;
               this.label = 1;
               var9 = HomePageService.DefaultImpls.getBlackFuncListConfig$default(var3, var6, var5, 0, (String)null, var7, 12, (Object)null);
               var1 = var9;
               if (var9 == var4) {
                  return var4;
               }
            }

            BaseModel var8 = (BaseModel)var1;
            Continuation var10 = (Continuation)this;
            this.label = 2;
            var9 = BaseModelKt.executeResponse$default(var8, (Function3)null, (Function2)null, var10, 3, (Object)null);
            var1 = var9;
            if (var9 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var3);
   }

   public final Object getChineseTime(RequestBody var1, Continuation<? super Result<CheckControllModel>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends CheckControllModel>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<CheckControllModel>> var1) {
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
               HomePageService var5 = (HomePageService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               Continuation var6 = (Continuation)this;
               this.label = 1;
               var8 = var5.getChineseTime(var3, var6);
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

   public final Object getContactAI(RequestBody var1, Continuation<? super Result<String>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends String>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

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
               HomePageService var5 = (HomePageService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               var6 = (Continuation)this;
               this.label = 1;
               var7 = var5.getContactAI(var3, var6);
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

   public final Object getDailyPlanList(String var1, Continuation<? super Result<? extends List<DailyPlanItem>>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends List<? extends DailyPlanItem>>>, Object>(this, var1, (Continuation)null) {
         final String $userDate;
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
            this.$userDate = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$userDate, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends List<DailyPlanItem>>> var1) {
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
               HomePageService var6 = (HomePageService)this.this$0.getApi();
               String var3 = this.$userDate;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var6.getDailyPlanList(var3, var5);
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

   public final Object getInformation(Continuation<? super Result<ProductInfo>> var1) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends ProductInfo>>, Object>(this, (Continuation)null) {
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var1));
         }

         public final Object invoke(Continuation<? super Result<ProductInfo>> var1) {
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
               HomePageService var3 = (HomePageService)this.this$0.getApi();
               var5 = (Continuation)this;
               this.label = 1;
               var6 = var3.getInformation(var5);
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

   public final Object getPayInfo(RequestBody var1, Continuation<? super Result<PayInfoBean>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends PayInfoBean>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<PayInfoBean>> var1) {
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
               HomePageService var5 = (HomePageService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               var6 = (Continuation)this;
               this.label = 1;
               var7 = var5.getPayInfo(var3, var6);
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

   public final Object getPower(RequestBody var1, Continuation<? super Result<DesktopPowerEntity>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends DesktopPowerEntity>>, Object>(this, (Continuation)null) {
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var1));
         }

         public final Object invoke(Continuation<? super Result<DesktopPowerEntity>> var1) {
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
               HomePageService var3 = (HomePageService)this.this$0.getApi();
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var7 = var3.getPower(var5);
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
      }), var2);
   }

   public final Object getProductPowerDetail(RequestBody var1, Continuation<? super Result<ProductAccountModel>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends ProductAccountModel>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<ProductAccountModel>> var1) {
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
               HomePageService var3 = (HomePageService)this.this$0.getApi();
               RequestBody var5 = this.$requestBody;
               var6 = (Continuation)this;
               this.label = 1;
               var7 = var3.getProductPowerDetail(var5, var6);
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

   public final Object getRenewPopup(RequestBody var1, Continuation<? super Result<? extends Object>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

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
               HomePageService var5 = (HomePageService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               var3 = (Continuation)this;
               this.label = 1;
               var8 = var5.getRenewPopup(var6, var3);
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

   public final Object getSouGouVersion(Continuation<? super Result<EditionVO>> var1) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends EditionVO>>, Object>(this, (Continuation)null) {
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var1));
         }

         public final Object invoke(Continuation<? super Result<EditionVO>> var1) {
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
               HomePageService var5 = (HomePageService)this.this$0.getApi();
               Continuation var3 = (Continuation)this;
               this.label = 1;
               var7 = var5.getSouGouVersion(var3);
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

   public final Object getSystemPortraitList(Continuation<? super Result<? extends List<SystemPortrait>>> var1) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends List<? extends SystemPortrait>>>, Object>(this, (Continuation)null) {
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends List<SystemPortrait>>> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Continuation var3;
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
               HomePageService var5 = (HomePageService)this.this$0.getApi();
               var3 = (Continuation)this;
               this.label = 1;
               var7 = var5.getSystemPortraitList(var3);
               var1 = var7;
               if (var7 == var4) {
                  return var4;
               }
            }

            BaseModel var6 = (BaseModel)var1;
            var3 = (Continuation)this;
            this.label = 2;
            var7 = BaseModelKt.executeResponse$default(var6, (Function3)null, (Function2)null, var3, 3, (Object)null);
            var1 = var7;
            if (var7 == var4) {
               return var4;
            } else {
               return var1;
            }
         }
      }), var1);
   }

   public final Object insertLocationRecord(RequestBody var1, Continuation<? super Result<? extends Object>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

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
               HomePageService var6 = (HomePageService)this.this$0.getApi();
               RequestBody var5 = this.$requestBody;
               Continuation var3 = (Continuation)this;
               this.label = 1;
               var8 = var6.insertLocationRecord(var5, var3);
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

   public final Object locationIsRecord(Continuation<? super Result<Boolean>> var1) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Boolean>>, Object>(this, (Continuation)null) {
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var1));
         }

         public final Object invoke(Continuation<? super Result<Boolean>> var1) {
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
               HomePageService var3 = (HomePageService)this.this$0.getApi();
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var7 = var3.locationIsRecord(var5);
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

   public final Object logOut(RequestBody var1, Continuation<? super Result<? extends Object>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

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
               HomePageService var5 = (HomePageService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               Continuation var6 = (Continuation)this;
               this.label = 1;
               var8 = var5.logOut(var3, var6);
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

   public final Object updateExperience(RequestBody var1, Continuation<? super Result<? extends Object>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final HomePageRepository this$0;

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
               HomePageService var5 = (HomePageService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               var6 = (Continuation)this;
               this.label = 1;
               var7 = var5.updateExperience(var3, var6);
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

   public final Object updatePortraitUrl(@Query("portraitUrl ") String var1, Continuation<? super Result<? extends Object>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, (Continuation)null) {
         final String $portraitUrl;
         int label;
         final HomePageRepository this$0;

         {
            this.this$0 = var1;
            this.$portraitUrl = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$portraitUrl, var1));
         }

         public final Object invoke(Continuation<? super Result<? extends Object>> var1) {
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
               HomePageService var3 = (HomePageService)this.this$0.getApi();
               String var5 = this.$portraitUrl;
               Continuation var6 = (Continuation)this;
               this.label = 1;
               var8 = var3.updatePortraitUrl(var5, var6);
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
