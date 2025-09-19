package com.tpln.desktop_login.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tpln.core.utils.L;
import com.tpln.desktop_login.R;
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
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\bJ\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nJ\u001e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/tpln/desktop_login/viewmodel/PrimaryPwdSetViewModel;", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "loginRepository", "Lcom/tpln/desktop_login/repository/LoginRepository;", "(Lcom/tpln/desktop_login/repository/LoginRepository;)V", "checkPassword", "", "password", "", "getSkipSetPsw", "Landroidx/lifecycle/LiveData;", "Lcom/tpln/network/entity/Result;", "Ljava/lang/Void;", "skipSetPsw", "loginName", "updatePsw", "confirmPassword", "Companion", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PrimaryPwdSetViewModel extends BaseViewModel {
   public static final String CHECK_PSW = "check_psw";
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String SKIP_SET_PRIMARY_PSW = "skip_set_primary_psw";
   private static final String UPDATE_PRIMARY_PSW = "update_primary_psw";
   private final LoginRepository loginRepository;

   public PrimaryPwdSetViewModel() {
      this((LoginRepository)null, 1, (DefaultConstructorMarker)null);
   }

   public PrimaryPwdSetViewModel(LoginRepository var1) {
      Intrinsics.checkNotNullParameter(var1, "loginRepository");
      super();
      this.loginRepository = var1;
   }

   // $FF: synthetic method
   public PrimaryPwdSetViewModel(LoginRepository var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = new LoginRepository();
      }

      this(var1);
   }

   public final void checkPassword(String var1) {
      Intrinsics.checkNotNullParameter(var1, "password");
      BaseViewModel.execute$default((BaseViewModel)this, R.string.loading, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
         final String $password;
         Object L$0;
         int label;
         final PrimaryPwdSetViewModel this$0;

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
               PrimaryPwdSetViewModel var9 = this.this$0;
               var4 = (BaseViewModel)var9;
               LoginRepository var10 = var9.loginRepository;
               String var6 = this.$password;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var10.checkPassword(var6, var7);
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
                  if (Intrinsics.areEqual(Object.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var12 = new ArrayList();
                     var4.setLiveData("check_psw", (List)var12);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var13 = Object.class.getDeclaredConstructor();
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

   public final LiveData<Result<Void>> getSkipSetPsw() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("skip_set_primary_psw") != null) {
         var2.getMData().remove("skip_set_primary_psw");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("skip_set_primary_psw", var1);
      return (LiveData)var1;
   }

   public final void skipSetPsw(String var1) {
      Intrinsics.checkNotNullParameter(var1, "loginName");
      BaseViewModel var3 = (BaseViewModel)this;
      int var2 = R.string.loading;
      Pair var5 = TuplesKt.to("loginName", var1);
      Function3 var4 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final PrimaryPwdSetViewModel this$0;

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
               PrimaryPwdSetViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var13 = var6.loginRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.skipSetPrimaryPwd(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final PrimaryPwdSetViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("skip_set_primary_psw", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final PrimaryPwdSetViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("skip_set_primary_psw", var1);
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
      BaseViewModel.execute$default(var3, var2, true, false, (Pair[])(new Pair[]{var5}), var4, 4, (Object)null);
   }

   public final LiveData<Result<Void>> updatePsw() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("update_primary_psw") != null) {
         var1.getMData().remove("update_primary_psw");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("update_primary_psw", var2);
      return (LiveData)var2;
   }

   public final void updatePsw(String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "loginName");
      Intrinsics.checkNotNullParameter(var2, "password");
      Intrinsics.checkNotNullParameter(var3, "confirmPassword");
      BaseViewModel var5 = (BaseViewModel)this;
      int var4 = R.string.loading;
      Pair var7 = TuplesKt.to("loginName", var1);
      Pair var8 = TuplesKt.to("password", var2);
      Pair var9 = TuplesKt.to("confirmPassword", var3);
      Function3 var6 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final PrimaryPwdSetViewModel this$0;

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
               PrimaryPwdSetViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var7 = var6.loginRepository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.setPrimaryPwd(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final PrimaryPwdSetViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("update_primary_psw", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final PrimaryPwdSetViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("update_primary_psw", var1);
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
      BaseViewModel.execute$default(var5, var4, true, false, (Pair[])(new Pair[]{var7, var8, var9}), var6, 4, (Object)null);
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"},
      d2 = {"Lcom/tpln/desktop_login/viewmodel/PrimaryPwdSetViewModel$Companion;", "", "()V", "CHECK_PSW", "", "SKIP_SET_PRIMARY_PSW", "UPDATE_PRIMARY_PSW", "desktop_login_release"},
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
