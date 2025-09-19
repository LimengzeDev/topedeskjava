package com.tpln.desktop_login.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tpln.core.utils.L;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.bean.StuInfo;
import com.tpln.desktop_login.bean.StuInfoUpdate;
import com.tpln.desktop_login.repository.LoginRepository;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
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
   d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bJ\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\bJ>\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"},
   d2 = {"Lcom/tpln/desktop_login/viewmodel/InfoSetViewModel;", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "loginRepository", "Lcom/tpln/desktop_login/repository/LoginRepository;", "(Lcom/tpln/desktop_login/repository/LoginRepository;)V", "getGradeInfo", "", "getGradeInfoData", "Landroidx/lifecycle/LiveData;", "Lcom/tpln/network/entity/Result;", "Lcom/tpln/desktop_login/bean/StuInfo;", "saveOrUpdateUserProduct", "nationalLanguage", "", "saveOrUpdateUserProductData", "", "updateInfoInfo", "birthday", "gender", "", "isBasic", "realGradeId", "cityId", "countyId", "provinceId", "updateInfoInfoData", "Lcom/tpln/desktop_login/bean/StuInfoUpdate;", "Companion", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class InfoSetViewModel extends BaseViewModel {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String GET_GRADELIST = "grade_list";
   private static final String RESULT_SAVE_OR_UPDATE_USER_PRODUCT = "result_save_or_update_user_product";
   private static final String UPDATE_INFO_RESULT = "update_info_result";
   private final LoginRepository loginRepository;

   public InfoSetViewModel() {
      this((LoginRepository)null, 1, (DefaultConstructorMarker)null);
   }

   public InfoSetViewModel(LoginRepository var1) {
      Intrinsics.checkNotNullParameter(var1, "loginRepository");
      super();
      this.loginRepository = var1;
   }

   // $FF: synthetic method
   public InfoSetViewModel(LoginRepository var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = new LoginRepository();
      }

      this(var1);
   }

   public final void getGradeInfo() {
      BaseViewModel.execute$default((BaseViewModel)this, R.string.loading, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final InfoSetViewModel this$0;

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
               InfoSetViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var7 = var6.loginRepository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getGradeInfo(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<StuInfo>, Unit>(this.this$0) {
               final InfoSetViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<StuInfo> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("grade_list", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<StuInfo>, Unit>(this.this$0) {
               final InfoSetViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<StuInfo> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("grade_list", var1);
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
      }), 12, (Object)null);
   }

   public final LiveData<Result<StuInfo>> getGradeInfoData() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("grade_list") != null) {
         var1.getMData().remove("grade_list");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("grade_list", var2);
      return (LiveData)var2;
   }

   public final void saveOrUpdateUserProduct(String var1) {
      Intrinsics.checkNotNullParameter(var1, "nationalLanguage");
      BaseViewModel var3 = (BaseViewModel)this;
      int var2 = R.string.loading;
      Pair var5 = TuplesKt.to("nationalLanguage", var1);
      Function3 var4 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final InfoSetViewModel this$0;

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
               InfoSetViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var7 = var6.loginRepository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.saveOrUpdateUserProduct(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<Object>, Unit>(this.this$0) {
               final InfoSetViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Object> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("result_save_or_update_user_product", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Object>, Unit>(this.this$0) {
               final InfoSetViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Object> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("result_save_or_update_user_product", var1);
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
      BaseViewModel.execute$default(var3, var2, true, false, (Pair[])(new Pair[]{var5}), var4, 4, (Object)null);
   }

   public final LiveData<Object> saveOrUpdateUserProductData() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("result_save_or_update_user_product") != null) {
         var1.getMData().remove("result_save_or_update_user_product");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("result_save_or_update_user_product", var2);
      return (LiveData)var2;
   }

   public final void updateInfoInfo(String var1, int var2, int var3, String var4, int var5, int var6, int var7) {
      Intrinsics.checkNotNullParameter(var1, "birthday");
      Intrinsics.checkNotNullParameter(var4, "realGradeId");
      BaseViewModel var9 = (BaseViewModel)this;
      int var8 = R.string.loading;
      Pair var11 = TuplesKt.to("birthday", var1);
      Pair var10 = TuplesKt.to("gender", var2);
      Pair var16 = TuplesKt.to("isBasic", var3);
      Pair var17 = TuplesKt.to("realGradeId", var4);
      Pair var13 = TuplesKt.to("cityId", var5);
      Pair var12 = TuplesKt.to("countyId", var6);
      Pair var14 = TuplesKt.to("provinceId", var7);
      Function3 var15 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final InfoSetViewModel this$0;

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
               InfoSetViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var7 = var6.loginRepository;
               Continuation var17 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.updateUserInfo(var9, var17);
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
                  var4.setLiveData("update_info_result", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(StuInfoUpdate.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("update_info_result", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = StuInfoUpdate.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("update_info_result", var1);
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
      });
      BaseViewModel.execute$default(var9, var8, true, false, (Pair[])(new Pair[]{var11, var10, var16, var17, var13, var12, var14}), var15, 4, (Object)null);
   }

   public final LiveData<StuInfoUpdate> updateInfoInfoData() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("update_info_result") != null) {
         var1.getMData().remove("update_info_result");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("update_info_result", var2);
      return (LiveData)var2;
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"},
      d2 = {"Lcom/tpln/desktop_login/viewmodel/InfoSetViewModel$Companion;", "", "()V", "GET_GRADELIST", "", "RESULT_SAVE_OR_UPDATE_USER_PRODUCT", "UPDATE_INFO_RESULT", "desktop_login_release"},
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
