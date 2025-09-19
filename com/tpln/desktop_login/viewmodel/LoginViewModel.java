package com.tpln.desktop_login.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tpln.core.bean.DesktopPowerEntity;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.bean.BindInfo;
import com.tpln.desktop_login.bean.CheckTimeBean;
import com.tpln.desktop_login.bean.ContactUs;
import com.tpln.desktop_login.bean.EditionVO;
import com.tpln.desktop_login.bean.LoginBean;
import com.tpln.desktop_login.bean.SecurityPhoneInfo;
import com.tpln.desktop_login.bean.SecurityQuestionBean;
import com.tpln.desktop_login.repository.LoginRepository;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import io.sentry.Sentry;
import io.sentry.protocol.User;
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
   d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 82\u00020\u0001:\u00018B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006J\u0016\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00070\u0006J\u0016\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bJ\u000e\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000bJ\u0006\u0010\u0014\u001a\u00020\tJ\u0006\u0010\u0015\u001a\u00020\tJ\u0012\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00070\u0006J\u000e\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u000bJ\u0012\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00070\u0006J\u0016\u0010\u001c\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bJ\u000e\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020 J\u0012\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00070\u0006J\u0012\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006J\u0016\u0010#\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bJ\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00070\u0006J\u000e\u0010$\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000bJ\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0006J\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0006J\u0012\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u00070\u0006J\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u00070\u0006J\u0016\u0010,\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010-\u001a\u00020\u000bJ\u0012\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00070\u0006J\u0016\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000bJ\u0012\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006J$\u00104\u001a\u00020\t2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000bJ\u000e\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\u000bJ\u0006\u00107\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"},
   d2 = {"Lcom/tpln/desktop_login/viewmodel/LoginViewModel;", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "loginRepository", "Lcom/tpln/desktop_login/repository/LoginRepository;", "(Lcom/tpln/desktop_login/repository/LoginRepository;)V", "checkMsgCodeAndLogin", "Landroidx/lifecycle/LiveData;", "Lcom/tpln/network/entity/Result;", "Ljava/lang/Void;", "", "phoneNum", "", "phoneMsgCode", "checkMsgEmailCode", "checkQuestionAndLogin", "Lcom/tpln/desktop_login/bean/SecurityQuestionBean;", "answer", "questionId", "checkTime", "currentTime", "contactUs", "getBindInfo", "getBindInfoData", "Lcom/tpln/desktop_login/bean/BindInfo;", "getCheckLoginNameGetPhone", "loginName", "getCheckTimeResponse", "Lcom/tpln/desktop_login/bean/CheckTimeBean;", "getEmailCode", "captchaVerification", "getEnglishPower", "appId", "", "getEnglishPowerLiveData", "Lcom/tpln/core/bean/DesktopPowerEntity;", "getPhoneCode", "getQuestion", "getUpateAgreementResponse", "", "getUpateComAgreementResponse", "getUserData", "Lcom/tpln/desktop_login/bean/LoginBean;", "getUserPhone", "Lcom/tpln/desktop_login/bean/SecurityPhoneInfo;", "getiEng", "channel", "getiEngResponse", "Lcom/tpln/desktop_login/bean/EditionVO;", "macUnbind", "phoneNumber", "password", "macUnbindData", "toLogin", "updateAgreement", "agreementId", "updateComAgreement", "Companion", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class LoginViewModel extends BaseViewModel {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String GET_BIND_INFO = "get_bind_info";
   private static final String GET_ENGLISH_POWER = "get_english_power";
   public static final String KEY_CONTACT_US = "key_contact_us";
   private static final String MAC_UN_BIND = "mac_un_bind";
   private static final String USER_AGREEMENT = "user_agreement";
   public static final String USER_CHECK_TIME = "check_time";
   private static final String USER_COM_AGREEMENT = "user_com_agreement";
   public static final String USER_IENG_APP = "ienglish";
   private static final String USER_LOGIN = "user_login";
   private static final String USER_PHONE = "user_phone";
   private static final String USER_PHONE_CODE_CHECK = "user_phone_code_check";
   private static final String USER_PHONE_CODE_GET = "user_phone_code_get";
   private static final String USER_QUESTION_CHECK = "user_question_check";
   private static final String USER_QUESTION_GET = "user_question_get";
   private final LoginRepository loginRepository;

   public LoginViewModel() {
      this((LoginRepository)null, 1, (DefaultConstructorMarker)null);
   }

   public LoginViewModel(LoginRepository var1) {
      Intrinsics.checkNotNullParameter(var1, "loginRepository");
      super();
      this.loginRepository = var1;
   }

   // $FF: synthetic method
   public LoginViewModel(LoginRepository var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = new LoginRepository();
      }

      this(var1);
   }

   // $FF: synthetic method
   public static void toLogin$default(LoginViewModel var0, String var1, String var2, String var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = "";
      }

      if ((var4 & 2) != 0) {
         var2 = "";
      }

      if ((var4 & 4) != 0) {
         var3 = "";
      }

      var0.toLogin(var1, var2, var3);
   }

   public final LiveData<Result<Void>> checkMsgCodeAndLogin() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("user_phone_code_check") != null) {
         var1.getMData().remove("user_phone_code_check");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("user_phone_code_check", var2);
      return (LiveData)var2;
   }

   public final void checkMsgCodeAndLogin(String var1, String var2) {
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
         final LoginViewModel this$0;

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
               LoginViewModel var6 = this.this$0;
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
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_phone_code_check", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final LoginViewModel this$0;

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
      BaseViewModel.execute$default(var4, var3, true, false, (Pair[])(new Pair[]{var7, var8, var5}), var6, 4, (Object)null);
   }

   public final void checkMsgEmailCode(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "phoneNum");
      Intrinsics.checkNotNullParameter(var2, "phoneMsgCode");
      BaseViewModel var4 = (BaseViewModel)this;
      int var3 = R.string.loading;
      Pair var7 = TuplesKt.to("email", var1);
      Pair var5 = TuplesKt.to("checkCode", var2);
      Pair var6 = TuplesKt.to("type", 1);
      Function3 var8 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final LoginViewModel this$0;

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
               LoginViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var7 = var6.loginRepository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getMsgCodeAndLogin(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_phone_code_check", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final LoginViewModel this$0;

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
      BaseViewModel.execute$default(var4, var3, true, false, (Pair[])(new Pair[]{var7, var5, var6}), var8, 4, (Object)null);
   }

   public final LiveData<Result<SecurityQuestionBean>> checkQuestionAndLogin() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("user_question_check") != null) {
         var2.getMData().remove("user_question_check");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("user_question_check", var1);
      return (LiveData)var1;
   }

   public final void checkQuestionAndLogin(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "answer");
      Intrinsics.checkNotNullParameter(var2, "questionId");
      BaseViewModel var4 = (BaseViewModel)this;
      int var3 = R.string.loading;
      Pair var6 = TuplesKt.to("answer", var1);
      Pair var5 = TuplesKt.to("questionId", var2);
      Function3 var7 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final LoginViewModel this$0;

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
               LoginViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var7 = var6.loginRepository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.checkQuestionAndLogin(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<SecurityQuestionBean>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<SecurityQuestionBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_question_check", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<SecurityQuestionBean>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<SecurityQuestionBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_question_check", var1);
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
      BaseViewModel.execute$default(var4, var3, true, false, (Pair[])(new Pair[]{var6, var5}), var7, 4, (Object)null);
   }

   public final void checkTime(String var1) {
      Intrinsics.checkNotNullParameter(var1, "currentTime");
      int var2 = R.string.loading;
      Pair var3 = TuplesKt.to("currentTime", var1);
      Function3 var4 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final LoginViewModel this$0;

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
               LoginViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var13 = var6.loginRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.checkTime(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<CheckTimeBean>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<CheckTimeBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("check_time", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<CheckTimeBean>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<CheckTimeBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("check_time", var1);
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
      this.execute(var2, true, false, new Pair[]{var3}, var4);
   }

   public final void contactUs() {
      BaseViewModel var1 = (BaseViewModel)this;
      Pair var3 = TuplesKt.to("schoolId", "");
      Pair var4 = TuplesKt.to("studentId", "");
      Function3 var2 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final LoginViewModel this$0;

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
               LoginViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var17 = var6.loginRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var17.contactUs(var9, var7);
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
                  var4.setLiveData("key_contact_us", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(ContactUs.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("key_contact_us", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = ContactUs.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("key_contact_us", var1);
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
      BaseViewModel.execute$default(var1, (Integer)null, false, false, (Pair[])(new Pair[]{var3, var4}), var2, 3, (Object)null);
   }

   public final void getBindInfo() {
      BaseViewModel.execute$default((BaseViewModel)this, R.string.loading, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final LoginViewModel this$0;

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
               LoginViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var13 = var6.loginRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.getBindInfo(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<BindInfo>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<BindInfo> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("get_bind_info", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<BindInfo>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<BindInfo> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("get_bind_info", var1);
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
      }), 12, (Object)null);
   }

   public final LiveData<Result<BindInfo>> getBindInfoData() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("get_bind_info") != null) {
         var2.getMData().remove("get_bind_info");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("get_bind_info", var1);
      return (LiveData)var1;
   }

   public final void getCheckLoginNameGetPhone(String var1) {
      Intrinsics.checkNotNullParameter(var1, "loginName");
      BaseViewModel var3 = (BaseViewModel)this;
      int var2 = R.string.loading;
      Pair var4 = TuplesKt.to("loginName", var1);
      Function3 var5 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final LoginViewModel this$0;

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
               LoginViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var13 = var6.loginRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.getCheckLoginNameGetPhone(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<SecurityPhoneInfo>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<SecurityPhoneInfo> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_phone", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<SecurityPhoneInfo>, Unit>(this.this$0) {
               final LoginViewModel this$0;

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
      BaseViewModel.execute$default(var3, var2, true, false, (Pair[])(new Pair[]{var4}), var5, 4, (Object)null);
   }

   public final LiveData<Result<CheckTimeBean>> getCheckTimeResponse() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("check_time") != null) {
         var1.getMData().remove("check_time");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("check_time", var2);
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
         final LoginViewModel this$0;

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
               LoginViewModel var6 = this.this$0;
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

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_phone_code_get", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final LoginViewModel this$0;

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
      BaseViewModel.execute$default(var4, var3, true, false, (Pair[])(new Pair[]{var7, var6, var8}), var5, 4, (Object)null);
   }

   public final void getEnglishPower(int var1) {
      BaseViewModel var6 = (BaseViewModel)this;
      int var2 = R.string.loading;
      Pair var3 = TuplesKt.to("appId", String.valueOf(var1));
      Pair var5 = TuplesKt.to("channel", AppManagerKt.getChannel());
      Function3 var4 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final LoginViewModel this$0;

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
               LoginViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var7 = var6.loginRepository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getEnglishPower(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<DesktopPowerEntity>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<DesktopPowerEntity> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("get_english_power", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<DesktopPowerEntity>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<DesktopPowerEntity> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("get_english_power", var1);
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
      BaseViewModel.execute$default(var6, var2, true, false, (Pair[])(new Pair[]{var3, var5}), var4, 4, (Object)null);
   }

   public final LiveData<Result<DesktopPowerEntity>> getEnglishPowerLiveData() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("get_english_power") != null) {
         var2.getMData().remove("get_english_power");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("get_english_power", var1);
      return (LiveData)var1;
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
      Pair var6 = TuplesKt.to("captchaVerification", var2);
      Pair var8 = TuplesKt.to("type", 0);
      Function3 var5 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final LoginViewModel this$0;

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
               LoginViewModel var6 = this.this$0;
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

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_phone_code_get", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final LoginViewModel this$0;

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

   public final LiveData<Result<SecurityQuestionBean>> getQuestion() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("user_question_get") != null) {
         var2.getMData().remove("user_question_get");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("user_question_get", var1);
      return (LiveData)var1;
   }

   public final void getQuestion(String var1) {
      Intrinsics.checkNotNullParameter(var1, "questionId");
      BaseViewModel var3 = (BaseViewModel)this;
      int var2 = R.string.loading;
      Pair var5 = TuplesKt.to("questionId", var1);
      Function3 var4 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final LoginViewModel this$0;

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
               LoginViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var7 = var6.loginRepository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getQuestion(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)(new Function1<Result.Success<SecurityQuestionBean>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<SecurityQuestionBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_question_get", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<SecurityQuestionBean>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<SecurityQuestionBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_question_get", var1);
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

   public final LiveData<Object> getUpateAgreementResponse() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("user_agreement") != null) {
         var2.getMData().remove("user_agreement");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("user_agreement", var1);
      return (LiveData)var1;
   }

   public final LiveData<Object> getUpateComAgreementResponse() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("user_com_agreement") != null) {
         var1.getMData().remove("user_com_agreement");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("user_com_agreement", var2);
      return (LiveData)var2;
   }

   public final LiveData<Result<LoginBean>> getUserData() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("user_login") != null) {
         var1.getMData().remove("user_login");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("user_login", var2);
      return (LiveData)var2;
   }

   public final LiveData<Result<SecurityPhoneInfo>> getUserPhone() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("user_phone") != null) {
         var2.getMData().remove("user_phone");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("user_phone", var1);
      return (LiveData)var1;
   }

   public final void getiEng(int var1, String var2) {
      Intrinsics.checkNotNullParameter(var2, "channel");
      BaseViewModel.execute$default((BaseViewModel)this, R.string.loading, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, var2, (Continuation)null) {
         final int $appId;
         final String $channel;
         Object L$0;
         int label;
         final LoginViewModel this$0;

         {
            this.this$0 = var1;
            this.$appId = var2;
            this.$channel = var3;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            return (new <anonymous constructor>(this.this$0, this.$appId, this.$channel, var3)).invokeSuspend(Unit.INSTANCE);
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
               LoginViewModel var8 = this.this$0;
               var4 = (BaseViewModel)var8;
               LoginRepository var7 = var8.loginRepository;
               var2 = this.$appId;
               String var6 = this.$channel;
               Continuation var9 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getiEng(var2, var6, var9);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var13 = (Result)var1;
            Function1 var10 = (Function1)(new Function1<Result.Success<EditionVO>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<EditionVO> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("ienglish", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<EditionVO>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<EditionVO> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("ienglish", var1);
               }
            });
            String var15 = (String)null;
            Integer var16 = (Integer)null;
            if (var13 instanceof Result.NoData) {
               Result.NoData var17 = (Result.NoData)var13;
               var17.setDrawable((Integer)null);
               var17.setText((Integer)null);
            }

            boolean var3 = var13 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var13).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var13);
            Unit var11;
            if (var3) {
               Result.Success var12 = (Result.Success)var13;
               var12.getData();
               var12.setDismissLoading(true);
               var11 = (Unit)var10.invoke(var13);
            } else if (var13 instanceof Result.Error) {
               var11 = (Unit)var14.invoke(var13);
            } else if (var13 instanceof Result.NoNet) {
               var11 = (Unit)var14.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      }), 12, (Object)null);
   }

   public final LiveData<Result<EditionVO>> getiEngResponse() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("ienglish") != null) {
         var1.getMData().remove("ienglish");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("ienglish", var2);
      return (LiveData)var2;
   }

   public final void macUnbind(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "phoneNumber");
      Intrinsics.checkNotNullParameter(var2, "password");
      BaseViewModel var4 = (BaseViewModel)this;
      int var3 = R.string.loading;
      Pair var6 = TuplesKt.to("phoneNum", var1);
      Pair var5 = TuplesKt.to("password", var2);
      Function3 var7 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final LoginViewModel this$0;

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
               LoginViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var13 = var6.loginRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.macUnbind(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("mac_un_bind", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("mac_un_bind", var1);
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
      BaseViewModel.execute$default(var4, var3, true, false, (Pair[])(new Pair[]{var6, var5}), var7, 4, (Object)null);
   }

   public final LiveData<Result<Void>> macUnbindData() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("mac_un_bind") != null) {
         var1.getMData().remove("mac_un_bind");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("mac_un_bind", var2);
      return (LiveData)var2;
   }

   public final void toLogin(String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "loginName");
      Intrinsics.checkNotNullParameter(var2, "password");
      Intrinsics.checkNotNullParameter(var3, "captchaVerification");
      BaseViewModel var5 = (BaseViewModel)this;
      int var4 = R.string.loading;
      Pair var8 = TuplesKt.to("loginName", var1);
      Pair var6 = TuplesKt.to("password", var2);
      Pair var9 = TuplesKt.to("loginType", 1);
      Pair var7 = TuplesKt.to("captchaVerification", var3);
      Function3 var10 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final LoginViewModel this$0;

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
               LoginViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var7 = var6.loginRepository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.login(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<LoginBean>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<LoginBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_login", var1);
                  User var3 = new User();
                  LoginBean var2 = (LoginBean)var1.getData();
                  String var4;
                  if (var2 != null) {
                     var4 = var2.getSystemLoginName();
                  } else {
                     var4 = null;
                  }

                  var3.setId(var4);
                  Sentry.setUser(var3);
                  Sentry.captureMessage(JsonUtil.INSTANCE.toJson(var1));
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<LoginBean>, Unit>(this.this$0) {
               final LoginViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<LoginBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("user_login", var1);
                  User var3 = new User();
                  LoginBean var2 = (LoginBean)var1.getData();
                  String var4;
                  if (var2 != null) {
                     var4 = var2.getSystemLoginName();
                  } else {
                     var4 = null;
                  }

                  var3.setId(var4);
                  Sentry.setUser(var3);
                  Sentry.captureMessage(JsonUtil.INSTANCE.toJson(var1));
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
      BaseViewModel.execute$default(var5, var4, true, false, (Pair[])(new Pair[]{var8, var6, var9, var7}), var10, 4, (Object)null);
   }

   public final void updateAgreement(String var1) {
      Intrinsics.checkNotNullParameter(var1, "agreementId");
      BaseViewModel var3 = (BaseViewModel)this;
      int var2 = R.string.loading;
      Pair var6 = TuplesKt.to("agreementId", var1);
      Pair var5 = TuplesKt.to("status", 1);
      Function3 var4 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final LoginViewModel this$0;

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
               LoginViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var7 = var6.loginRepository;
               Continuation var17 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.updateAgreement(var9, var17);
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
                  var4.setLiveData("user_agreement", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(Object.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("user_agreement", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = Object.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("user_agreement", var1);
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
      BaseViewModel.execute$default(var3, var2, true, false, (Pair[])(new Pair[]{var6, var5}), var4, 4, (Object)null);
   }

   public final void updateComAgreement() {
      BaseViewModel var5 = (BaseViewModel)this;
      int var1 = R.string.loading;
      Pair var2 = TuplesKt.to("status", 1);
      Pair var3 = TuplesKt.to("portalType", 888);
      Function3 var4 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final LoginViewModel this$0;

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
               LoginViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var17 = var6.loginRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var17.updateComAgreement(var9, var7);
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
                  var4.setLiveData("user_agreement", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(Object.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("user_agreement", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = Object.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("user_agreement", var1);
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
      BaseViewModel.execute$default(var5, var1, true, false, (Pair[])(new Pair[]{var2, var3}), var4, 4, (Object)null);
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"},
      d2 = {"Lcom/tpln/desktop_login/viewmodel/LoginViewModel$Companion;", "", "()V", "GET_BIND_INFO", "", "GET_ENGLISH_POWER", "KEY_CONTACT_US", "MAC_UN_BIND", "USER_AGREEMENT", "USER_CHECK_TIME", "USER_COM_AGREEMENT", "USER_IENG_APP", "USER_LOGIN", "USER_PHONE", "USER_PHONE_CODE_CHECK", "USER_PHONE_CODE_GET", "USER_QUESTION_CHECK", "USER_QUESTION_GET", "desktop_login_release"},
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
