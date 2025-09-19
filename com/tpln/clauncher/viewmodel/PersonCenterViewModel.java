package com.tpln.clauncher.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tpln.clauncher.bean.ProductAccountModel;
import com.tpln.clauncher.bean.ProductInfo;
import com.tpln.clauncher.repository.HomePageRepository;
import com.tpln.core.utils.L;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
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
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\u0006J\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bJ\u0006\u0010\u000e\u001a\u00020\u0006J\u0010\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\u0006J\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"},
   d2 = {"Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel;", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "mainPageRepository", "Lcom/tpln/clauncher/repository/HomePageRepository;", "(Lcom/tpln/clauncher/repository/HomePageRepository;)V", "checkPassword", "", "password", "", "exitApp", "getAccountInfoDetail", "Landroidx/lifecycle/LiveData;", "Lcom/tpln/network/entity/Result;", "Lcom/tpln/clauncher/bean/ProductAccountModel;", "getContactAI", "getInformation", "showLoadingByDialog", "", "getProductPowerDetail", "getSystemPortraitList", "updatePortraitUrl", "portraitUrl", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PersonCenterViewModel extends BaseViewModel {
   public static final String ACCOUNT_CONTACT_US = "account_contact_us";
   private static final String ACCOUNT_INFO_DETAIL = "account_info_detail";
   public static final String APP_LOGOUT = "app_log_out";
   public static final String CHECK_PSW = "check_psw";
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String PRODUCT_INFO_LIST = "product_info_list";
   public static final String SYSTEM_PORTRAIT_LIST = "system_portrait_list";
   public static final String UPDATE_PORTRAIT = "update_portrait";
   private final HomePageRepository mainPageRepository;

   public PersonCenterViewModel() {
      this((HomePageRepository)null, 1, (DefaultConstructorMarker)null);
   }

   public PersonCenterViewModel(HomePageRepository var1) {
      Intrinsics.checkNotNullParameter(var1, "mainPageRepository");
      super();
      this.mainPageRepository = var1;
   }

   // $FF: synthetic method
   public PersonCenterViewModel(HomePageRepository var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = new HomePageRepository();
      }

      this(var1);
   }

   // $FF: synthetic method
   public static void getInformation$default(PersonCenterViewModel var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.getInformation(var1);
   }

   public final void checkPassword(String var1) {
      Intrinsics.checkNotNullParameter(var1, "password");
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
         final String $password;
         Object L$0;
         int label;
         final PersonCenterViewModel this$0;

         {
            this.this$0 = var1;
            this.$password = var2;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            return (new <anonymous constructor>(this.this$0, this.$password, var3)).invokeSuspend(Unit.INSTANCE);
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
               PersonCenterViewModel var9 = this.this$0;
               var4 = (BaseViewModel)var9;
               HomePageRepository var7 = var9.mainPageRepository;
               String var6 = this.$password;
               Continuation var10 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.checkPassword(var6, var10);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var11 = (Result)var1;
            Integer var15 = (Integer)null;
            Function1 var16 = (Function1)null;
            if (var11 instanceof Result.NoData) {
               Result.NoData var17 = (Result.NoData)var11;
               var17.setDrawable((Integer)null);
               var17.setText((Integer)null);
            }

            boolean var3 = var11 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var11).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var11);
            if (var3) {
               var1 = ((Result.Success)var11).getData();
               if (var1 != null) {
                  var4.setLiveData("check_psw", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(Boolean.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var12 = new ArrayList();
                     var4.setLiveData("check_psw", (List)var12);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var13 = Boolean.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var13, "declaredConstructor");
                     var13.setAccessible(true);
                     var1 = var13.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("check_psw", var1);
                  }
               } catch (Exception var8) {
                  L.d("data null 抛异常");
                  var4.setLiveData("state_livedata_key", new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
                  L.e("=============================解析");
                  return Unit.INSTANCE;
               }

               Unit var14 = Unit.INSTANCE;
            } else if (!(var11 instanceof Result.Error)) {
               var3 = var11 instanceof Result.NoNet;
            }

            return Unit.INSTANCE;
         }
      }), 12, (Object)null);
   }

   public final void exitApp() {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final PersonCenterViewModel this$0;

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
               PersonCenterViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var17 = var6.mainPageRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var17.logOut(var9, var7);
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
                  var4.setLiveData("app_log_out", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(Object.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("app_log_out", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = Object.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("app_log_out", var1);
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
      }), 12, (Object)null);
   }

   public final LiveData<Result<ProductAccountModel>> getAccountInfoDetail() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("account_info_detail") != null) {
         var2.getMData().remove("account_info_detail");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("account_info_detail", var1);
      return (LiveData)var1;
   }

   public final void getContactAI() {
      BaseViewModel var2 = (BaseViewModel)this;
      Function3 var1 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final PersonCenterViewModel this$0;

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
               PersonCenterViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var13 = var6.mainPageRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.getContactAI(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<String>, Unit>(this.this$0) {
               final PersonCenterViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<String> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("account_contact_us", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<String>, Unit>(this.this$0) {
               final PersonCenterViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<String> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("account_contact_us", var1);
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
      BaseViewModel.execute$default(var2, 2131821010, true, false, new Pair[0], var1, 4, (Object)null);
   }

   public final void getInformation(boolean var1) {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, var1, var1, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final PersonCenterViewModel this$0;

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
               PersonCenterViewModel var8 = this.this$0;
               var4 = (BaseViewModel)var8;
               HomePageRepository var6 = var8.mainPageRepository;
               Continuation var9 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var6.getInformation(var9);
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
                  var4.setLiveData("product_info_list", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(ProductInfo.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("product_info_list", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = ProductInfo.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("product_info_list", var1);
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
      }), 8, (Object)null);
   }

   public final void getProductPowerDetail() {
      BaseViewModel var1 = (BaseViewModel)this;
      Function3 var2 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final PersonCenterViewModel this$0;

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
               PersonCenterViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var7 = var6.mainPageRepository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getProductPowerDetail(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<ProductAccountModel>, Unit>(this.this$0) {
               final PersonCenterViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<ProductAccountModel> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("account_info_detail", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<ProductAccountModel>, Unit>(this.this$0) {
               final PersonCenterViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<ProductAccountModel> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("account_info_detail", var1);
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
      BaseViewModel.execute$default(var1, 2131821010, true, false, new Pair[0], var2, 4, (Object)null);
   }

   public final void getSystemPortraitList() {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final PersonCenterViewModel this$0;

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
               PersonCenterViewModel var8 = this.this$0;
               var4 = (BaseViewModel)var8;
               HomePageRepository var6 = var8.mainPageRepository;
               Continuation var9 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var6.getSystemPortraitList(var9);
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
                  var4.setLiveData("system_portrait_list", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(List.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("system_portrait_list", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = List.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("system_portrait_list", var1);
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

   public final void updatePortraitUrl(String var1) {
      Intrinsics.checkNotNullParameter(var1, "portraitUrl");
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
         final String $portraitUrl;
         Object L$0;
         int label;
         final PersonCenterViewModel this$0;

         {
            this.this$0 = var1;
            this.$portraitUrl = var2;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            return (new <anonymous constructor>(this.this$0, this.$portraitUrl, var3)).invokeSuspend(Unit.INSTANCE);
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
               PersonCenterViewModel var9 = this.this$0;
               var4 = (BaseViewModel)var9;
               HomePageRepository var7 = var9.mainPageRepository;
               String var6 = this.$portraitUrl;
               Continuation var10 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.updatePortraitUrl(var6, var10);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var11 = (Result)var1;
            Integer var15 = (Integer)null;
            Function1 var16 = (Function1)null;
            if (var11 instanceof Result.NoData) {
               Result.NoData var17 = (Result.NoData)var11;
               var17.setDrawable((Integer)null);
               var17.setText((Integer)null);
            }

            boolean var3 = var11 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var11).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var11);
            if (var3) {
               var1 = ((Result.Success)var11).getData();
               if (var1 != null) {
                  var4.setLiveData("update_portrait", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(Object.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var12 = new ArrayList();
                     var4.setLiveData("update_portrait", (List)var12);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var13 = Object.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var13, "declaredConstructor");
                     var13.setAccessible(true);
                     var1 = var13.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("update_portrait", var1);
                  }
               } catch (Exception var8) {
                  L.d("data null 抛异常");
                  var4.setLiveData("state_livedata_key", new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
                  L.e("=============================解析");
                  return Unit.INSTANCE;
               }

               Unit var14 = Unit.INSTANCE;
            } else if (!(var11 instanceof Result.Error)) {
               var3 = var11 instanceof Result.NoNet;
            }

            return Unit.INSTANCE;
         }
      }), 12, (Object)null);
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"},
      d2 = {"Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel$Companion;", "", "()V", "ACCOUNT_CONTACT_US", "", "ACCOUNT_INFO_DETAIL", "APP_LOGOUT", "CHECK_PSW", "PRODUCT_INFO_LIST", "SYSTEM_PORTRAIT_LIST", "UPDATE_PORTRAIT", "app_tclRelease"},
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
