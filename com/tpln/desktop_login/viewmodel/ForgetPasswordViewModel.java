package com.tpln.desktop_login.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.bean.SecurityPhoneInfo;
import com.tpln.desktop_login.repository.LoginRepository;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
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
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006J\u0016\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000bJ\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000bJ\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006J\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006J\u0016\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bJ\u0012\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006J\u0016\u0010\u0016\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bJ\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00070\u0006J\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006J\u001e\u0010\u0019\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"},
   d2 = {"Lcom/tpln/desktop_login/viewmodel/ForgetPasswordViewModel;", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "loginRepository", "Lcom/tpln/desktop_login/repository/LoginRepository;", "(Lcom/tpln/desktop_login/repository/LoginRepository;)V", "checkMsgCode", "Landroidx/lifecycle/LiveData;", "Lcom/tpln/network/entity/Result;", "Ljava/lang/Void;", "", "phoneNum", "", "phoneMsgCode", "checkMsgEmailCode", "checkUserName", "loginName", "checkUserNameCode", "getCheckLoginNameGetPhone", "getCheckUserNameAndCodeResponse", "getCheckUserNameResponse", "getEmailCode", "captchaVerification", "getPhoneCode", "getUserPhone", "Lcom/tpln/desktop_login/bean/SecurityPhoneInfo;", "updatePsw", "password", "confirmPassword", "Companion", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ForgetPasswordViewModel extends BaseViewModel {
   private static final String CHECK_USER_NAME = "check_user_name";
   private static final String CHECK_USER_NAME_CODE = "check_user_name_code";
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String UPDATE_PSW = "update_psw";
   private static final String USER_PHONE = "user_phone";
   private static final String USER_PHONE_CODE_CHECK = "user_phone_code_check";
   private static final String USER_PHONE_CODE_GET = "user_phone_code_get";
   private final LoginRepository loginRepository;

   public ForgetPasswordViewModel() {
      this((LoginRepository)null, 1, (DefaultConstructorMarker)null);
   }

   public ForgetPasswordViewModel(LoginRepository var1) {
      Intrinsics.checkNotNullParameter(var1, "loginRepository");
      super();
      this.loginRepository = var1;
   }

   // $FF: synthetic method
   public ForgetPasswordViewModel(LoginRepository var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = new LoginRepository();
      }

      this(var1);
   }

   public final LiveData<Result<Void>> checkMsgCode() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("user_phone_code_check") != null) {
         var2.getMData().remove("user_phone_code_check");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("user_phone_code_check", var1);
      return (LiveData)var1;
   }

   public final void checkMsgCode(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "phoneNum");
      Intrinsics.checkNotNullParameter(var2, "phoneMsgCode");
      BaseViewModel var4 = (BaseViewModel)this;
      int var3 = R.string.loading;
      Pair var7 = TuplesKt.to("phoneNumber", var1);
      Pair var8 = TuplesKt.to("checkCode", var2);
      Pair var5 = TuplesKt.to("type", 0);
      Function3 var6 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final ForgetPasswordViewModel this$0;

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
               ForgetPasswordViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var13 = var6.loginRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.getMsgCodeAndLogin(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_phone_code_check", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_phone_code_check", var1);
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
      BaseViewModel.execute$default(var4, var3, true, false, (Pair[])(new Pair[]{var7, var8, var5}), var6, 4, (Object)null);
   }

   public final void checkMsgEmailCode(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "phoneNum");
      Intrinsics.checkNotNullParameter(var2, "phoneMsgCode");
      BaseViewModel var4 = (BaseViewModel)this;
      int var3 = R.string.loading;
      Pair var7 = TuplesKt.to("email", var1);
      Pair var6 = TuplesKt.to("checkCode", var2);
      Pair var5 = TuplesKt.to("type", 1);
      Function3 var8 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final ForgetPasswordViewModel this$0;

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
               ForgetPasswordViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var13 = var6.loginRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.getMsgCodeAndLogin(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_phone_code_check", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_phone_code_check", var1);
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
      BaseViewModel.execute$default(var4, var3, true, false, (Pair[])(new Pair[]{var7, var6, var5}), var8, 4, (Object)null);
   }

   public final void checkUserName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "loginName");
      BaseViewModel var3 = (BaseViewModel)this;
      int var2 = R.string.loading;
      Pair var5 = TuplesKt.to("loginName", var1);
      Function3 var4 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final ForgetPasswordViewModel this$0;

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
               ForgetPasswordViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var7 = var6.loginRepository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.checkUserName(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("check_user_name", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("check_user_name", var1);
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
      BaseViewModel.execute$default(var3, var2, false, false, (Pair[])(new Pair[]{var5}), var4, 4, (Object)null);
   }

   public final void checkUserNameCode(String var1) {
      Intrinsics.checkNotNullParameter(var1, "loginName");
      BaseViewModel var3 = (BaseViewModel)this;
      int var2 = R.string.loading;
      Pair var5 = TuplesKt.to("loginName", var1);
      Function3 var4 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final ForgetPasswordViewModel this$0;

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
               ForgetPasswordViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var13 = var6.loginRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.checkUserName(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("check_user_name_code", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("check_user_name_code", var1);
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

   public final void getCheckLoginNameGetPhone(String var1) {
      Intrinsics.checkNotNullParameter(var1, "loginName");
      BaseViewModel var3 = (BaseViewModel)this;
      int var2 = R.string.loading;
      Pair var5 = TuplesKt.to("loginName", var1);
      Function3 var4 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final ForgetPasswordViewModel this$0;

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
               ForgetPasswordViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var7 = var6.loginRepository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getCheckLoginNameGetPhone(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<SecurityPhoneInfo>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<SecurityPhoneInfo> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_phone", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<SecurityPhoneInfo>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<SecurityPhoneInfo> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_phone", var1);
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

   public final LiveData<Result<Void>> getCheckUserNameAndCodeResponse() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("check_user_name_code") != null) {
         var2.getMData().remove("check_user_name_code");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("check_user_name_code", var1);
      return (LiveData)var1;
   }

   public final LiveData<Result<Void>> getCheckUserNameResponse() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("check_user_name") != null) {
         var1.getMData().remove("check_user_name");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("check_user_name", var2);
      return (LiveData)var2;
   }

   public final void getEmailCode(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "phoneNum");
      Intrinsics.checkNotNullParameter(var2, "captchaVerification");
      BaseViewModel var4 = (BaseViewModel)this;
      int var3 = R.string.loading;
      Pair var7 = TuplesKt.to("email", var1);
      Pair var6 = TuplesKt.to("captchaVerification", var2);
      Pair var8 = TuplesKt.to("type", 1);
      Function3 var5 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final ForgetPasswordViewModel this$0;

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
               ForgetPasswordViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var13 = var6.loginRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.getPhoneCode(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_phone_code_get", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_phone_code_get", var1);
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
      BaseViewModel.execute$default(var4, var3, true, false, (Pair[])(new Pair[]{var7, var6, var8}), var5, 4, (Object)null);
   }

   public final LiveData<Result<Void>> getPhoneCode() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("user_phone_code_get") != null) {
         var2.getMData().remove("user_phone_code_get");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("user_phone_code_get", var1);
      return (LiveData)var1;
   }

   public final void getPhoneCode(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "phoneNum");
      Intrinsics.checkNotNullParameter(var2, "captchaVerification");
      BaseViewModel var4 = (BaseViewModel)this;
      int var3 = R.string.loading;
      Pair var7 = TuplesKt.to("phoneNumber", var1);
      Pair var8 = TuplesKt.to("captchaVerification", var2);
      Pair var5 = TuplesKt.to("type", 0);
      Function3 var6 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final ForgetPasswordViewModel this$0;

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
               ForgetPasswordViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var7 = var6.loginRepository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getPhoneCode(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_phone_code_get", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_phone_code_get", var1);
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
      BaseViewModel.execute$default(var4, var3, true, false, (Pair[])(new Pair[]{var7, var8, var5}), var6, 4, (Object)null);
   }

   public final LiveData<Result<SecurityPhoneInfo>> getUserPhone() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("user_phone") != null) {
         var1.getMData().remove("user_phone");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("user_phone", var2);
      return (LiveData)var2;
   }

   public final LiveData<Result<Void>> updatePsw() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("update_psw") != null) {
         var1.getMData().remove("update_psw");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("update_psw", var2);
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
         final ForgetPasswordViewModel this$0;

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
               ForgetPasswordViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var13 = var6.loginRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.updatePsw(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("update_psw", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final ForgetPasswordViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("update_psw", var1);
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
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"},
      d2 = {"Lcom/tpln/desktop_login/viewmodel/ForgetPasswordViewModel$Companion;", "", "()V", "CHECK_USER_NAME", "", "CHECK_USER_NAME_CODE", "UPDATE_PSW", "USER_PHONE", "USER_PHONE_CODE_CHECK", "USER_PHONE_CODE_GET", "desktop_login_release"},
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
