package com.tpln.desktop_login.repository;

import com.tpln.core.bean.DesktopPowerEntity;
import com.tpln.desktop_login.api.LoginService;
import com.tpln.desktop_login.bean.BindInfo;
import com.tpln.desktop_login.bean.CheckTimeBean;
import com.tpln.desktop_login.bean.ContactUs;
import com.tpln.desktop_login.bean.EditionVO;
import com.tpln.desktop_login.bean.LoginBean;
import com.tpln.desktop_login.bean.SecurityPhoneInfo;
import com.tpln.desktop_login.bean.SecurityQuestionBean;
import com.tpln.desktop_login.bean.SecurityQuestionListBean;
import com.tpln.desktop_login.bean.StuInfo;
import com.tpln.desktop_login.bean.StuInfoUpdate;
import com.tpln.desktop_login.bean.VersionUpdateEntity;
import com.tpln.mvvm.repo.BaseRepository;
import com.tpln.network.entity.BaseModel;
import com.tpln.network.entity.BaseModelKt;
import com.tpln.network.entity.Result;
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
   d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001cJ\u001f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001cJ'\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00052\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010+J\u001f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u00106\u001a\b\u0012\u0004\u0012\u0002070\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u00069"},
   d2 = {"Lcom/tpln/desktop_login/repository/LoginRepository;", "Lcom/tpln/mvvm/repo/BaseRepository;", "Lcom/tpln/desktop_login/api/LoginService;", "()V", "checkPassword", "Lcom/tpln/network/entity/Result;", "", "password", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkQuestionAndLogin", "Lcom/tpln/desktop_login/bean/SecurityQuestionBean;", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkTime", "Lcom/tpln/desktop_login/bean/CheckTimeBean;", "checkUserName", "Ljava/lang/Void;", "contactUs", "Lcom/tpln/desktop_login/bean/ContactUs;", "getBindInfo", "Lcom/tpln/desktop_login/bean/BindInfo;", "getCheckLoginNameGetPhone", "Lcom/tpln/desktop_login/bean/SecurityPhoneInfo;", "getEnglishPower", "Lcom/tpln/core/bean/DesktopPowerEntity;", "getGameVersionInfo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGradeInfo", "Lcom/tpln/desktop_login/bean/StuInfo;", "getMsgCodeAndLogin", "getPhoneCode", "getQuestion", "getQuestionList", "Lcom/tpln/desktop_login/bean/SecurityQuestionListBean;", "getVersionInfo", "Lcom/tpln/desktop_login/bean/VersionUpdateEntity;", "getiEng", "Lcom/tpln/desktop_login/bean/EditionVO;", "appId", "", "channel", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "Lcom/tpln/desktop_login/bean/LoginBean;", "macUnbind", "postLoginUpdateAnswer", "saveOrUpdateUserProduct", "setPrimaryPwd", "skipSetPrimaryPwd", "updateAgreement", "updateComAgreement", "updatePsw", "updateUserInfo", "Lcom/tpln/desktop_login/bean/StuInfoUpdate;", "uploadRegisterInfo", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class LoginRepository extends BaseRepository<LoginService> {
   public LoginRepository() {
      super(LoginService.class);
   }

   public final Object checkPassword(@Query("password ") String var1, Continuation<? super Result<? extends Object>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, (Continuation)null) {
         final String $password;
         int label;
         final LoginRepository this$0;

         {
            this.this$0 = var1;
            this.$password = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$password, var1));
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
               LoginService var3 = (LoginService)this.this$0.getApi();
               String var5 = this.$password;
               var6 = (Continuation)this;
               this.label = 1;
               var7 = var3.checkPassword(var5, var6);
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

   public final Object checkQuestionAndLogin(RequestBody var1, Continuation<? super Result<SecurityQuestionBean>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends SecurityQuestionBean>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<SecurityQuestionBean>> var1) {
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
               LoginService var6 = (LoginService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var6.checkQuestionAndLogin(var3, var5);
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

   public final Object checkTime(RequestBody var1, Continuation<? super Result<CheckTimeBean>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends CheckTimeBean>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<CheckTimeBean>> var1) {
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
               LoginService var6 = (LoginService)this.this$0.getApi();
               RequestBody var5 = this.$requestBody;
               Continuation var3 = (Continuation)this;
               this.label = 1;
               var8 = var6.checkTime(var5, var3);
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

   public final Object checkUserName(RequestBody var1, Continuation<? super Result<Void>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Void>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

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
               LoginService var5 = (LoginService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               var3 = (Continuation)this;
               this.label = 1;
               var8 = var5.checkUserName(var6, var3);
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

   public final Object contactUs(RequestBody var1, Continuation<? super Result<ContactUs>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends ContactUs>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<ContactUs>> var1) {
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
               LoginService var5 = (LoginService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               var3 = (Continuation)this;
               this.label = 1;
               var8 = var5.onlineHelp(var6, var3);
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

   public final Object getBindInfo(RequestBody var1, Continuation<? super Result<BindInfo>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends BindInfo>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<BindInfo>> var1) {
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
               LoginService var6 = (LoginService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var6.getBindInfo(var3, var5);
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

   public final Object getCheckLoginNameGetPhone(RequestBody var1, Continuation<? super Result<SecurityPhoneInfo>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends SecurityPhoneInfo>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<SecurityPhoneInfo>> var1) {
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
               LoginService var6 = (LoginService)this.this$0.getApi();
               RequestBody var5 = this.$requestBody;
               Continuation var3 = (Continuation)this;
               this.label = 1;
               var8 = var6.getCheckLoginNameGetPhone(var5, var3);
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

   public final Object getEnglishPower(RequestBody var1, Continuation<? super Result<DesktopPowerEntity>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends DesktopPowerEntity>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<DesktopPowerEntity>> var1) {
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
               LoginService var5 = (LoginService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               Continuation var6 = (Continuation)this;
               this.label = 1;
               var8 = var5.getEnglishPower(var3, var6);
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

   public final Object getGameVersionInfo(Continuation<Object> var1) {
      return this.safeApiCallSpecial((Function1)(new Function1<Continuation<? super Object>, Object>(this, (Continuation)null) {
         int label;
         final LoginRepository this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var1));
         }

         public final Object invoke(Continuation<Object> var1) {
            return ((<undefinedtype>)this.create(var1)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               LoginService var3 = (LoginService)this.this$0.getApi();
               Continuation var5 = (Continuation)this;
               this.label = 1;
               Object var6 = var3.getGameVersionInfo(var5);
               var1 = var6;
               if (var6 == var4) {
                  return var4;
               }
            }

            return var1;
         }
      }), var1);
   }

   public final Object getGradeInfo(RequestBody var1, Continuation<? super Result<StuInfo>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends StuInfo>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<StuInfo>> var1) {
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
               LoginService var5 = (LoginService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var3 = (Continuation)this;
               this.label = 1;
               var8 = var5.getGradeInfo(var6, var3);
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

   public final Object getMsgCodeAndLogin(RequestBody var1, Continuation<? super Result<Void>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Void>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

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
               LoginService var6 = (LoginService)this.this$0.getApi();
               RequestBody var5 = this.$requestBody;
               var3 = (Continuation)this;
               this.label = 1;
               var8 = var6.checkMsgCodeAndLogin(var5, var3);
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

   public final Object getPhoneCode(RequestBody var1, Continuation<? super Result<Void>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Void>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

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
               LoginService var5 = (LoginService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               var3 = (Continuation)this;
               this.label = 1;
               var8 = var5.getPhoneCode(var6, var3);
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

   public final Object getQuestion(RequestBody var1, Continuation<? super Result<SecurityQuestionBean>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends SecurityQuestionBean>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<SecurityQuestionBean>> var1) {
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
               LoginService var3 = (LoginService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var3.getQuestion(var6, var5);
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

   public final Object getQuestionList(RequestBody var1, Continuation<? super Result<SecurityQuestionListBean>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends SecurityQuestionListBean>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<SecurityQuestionListBean>> var1) {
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
               LoginService var6 = (LoginService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var6.getQuestionList(var3, var5);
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

   public final Object getVersionInfo(Continuation<? super Result<VersionUpdateEntity>> var1) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends VersionUpdateEntity>>, Object>(this, (Continuation)null) {
         int label;
         final LoginRepository this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var1));
         }

         public final Object invoke(Continuation<? super Result<VersionUpdateEntity>> var1) {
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
               LoginService var3 = (LoginService)this.this$0.getApi();
               var5 = (Continuation)this;
               this.label = 1;
               var6 = var3.getVersion(var5);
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

   public final Object getiEng(int var1, String var2, Continuation<? super Result<EditionVO>> var3) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends EditionVO>>, Object>(this, var1, var2, (Continuation)null) {
         final int $appId;
         final String $channel;
         int label;
         final LoginRepository this$0;

         {
            this.this$0 = var1;
            this.$appId = var2;
            this.$channel = var3;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$appId, this.$channel, var1));
         }

         public final Object invoke(Continuation<? super Result<EditionVO>> var1) {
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
               LoginService var5 = (LoginService)this.this$0.getApi();
               var2 = this.$appId;
               String var6 = this.$channel;
               var3 = (Continuation)this;
               this.label = 1;
               var8 = var5.getiEng(var2, var6, var3);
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
      }), var3);
   }

   public final Object login(RequestBody var1, Continuation<? super Result<LoginBean>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends LoginBean>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<LoginBean>> var1) {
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
               LoginService var3 = (LoginService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var3.login(var6, var5);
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

   public final Object macUnbind(RequestBody var1, Continuation<? super Result<Void>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Void>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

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
               LoginService var6 = (LoginService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var6.macUnbind(var3, var5);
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

   public final Object postLoginUpdateAnswer(RequestBody var1, Continuation<? super Result<Void>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Void>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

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
               LoginService var5 = (LoginService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var3 = (Continuation)this;
               this.label = 1;
               var8 = var5.postLoginUpdateAnswer(var6, var3);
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

   public final Object saveOrUpdateUserProduct(RequestBody var1, Continuation<? super Result<? extends Object>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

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
               LoginService var3 = (LoginService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var3.saveOrUpdateUserProduct(var6, var5);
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

   public final Object setPrimaryPwd(RequestBody var1, Continuation<? super Result<Void>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Void>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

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
               LoginService var5 = (LoginService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var3 = (Continuation)this;
               this.label = 1;
               var8 = var5.setPrimaryPwd(var6, var3);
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

   public final Object skipSetPrimaryPwd(RequestBody var1, Continuation<? super Result<Void>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Void>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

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
               LoginService var5 = (LoginService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var3 = (Continuation)this;
               this.label = 1;
               var8 = var5.skipSetPrimaryPwd(var6, var3);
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

   public final Object updateAgreement(RequestBody var1, Continuation<? super Result<? extends Object>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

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
               LoginService var5 = (LoginService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               var6 = (Continuation)this;
               this.label = 1;
               var7 = var5.updateAgreement(var3, var6);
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

   public final Object updateComAgreement(RequestBody var1, Continuation<? super Result<? extends Object>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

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
               LoginService var6 = (LoginService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var6.updateComAgreement(var3, var5);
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

   public final Object updatePsw(RequestBody var1, Continuation<? super Result<Void>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Void>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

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
               LoginService var3 = (LoginService)this.this$0.getApi();
               RequestBody var6 = this.$requestBody;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               var8 = var3.updatePsw(var6, var5);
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

   public final Object updateUserInfo(RequestBody var1, Continuation<? super Result<StuInfoUpdate>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends StuInfoUpdate>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

         {
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         public final Continuation<Unit> create(Continuation<?> var1) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$requestBody, var1));
         }

         public final Object invoke(Continuation<? super Result<StuInfoUpdate>> var1) {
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
               LoginService var5 = (LoginService)this.this$0.getApi();
               RequestBody var3 = this.$requestBody;
               Continuation var6 = (Continuation)this;
               this.label = 1;
               var8 = var5.updateUserInfo(var3, var6);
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

   public final Object uploadRegisterInfo(RequestBody var1, Continuation<? super Result<Void>> var2) {
      return this.safeApiCall((Function1)(new Function1<Continuation<? super Result<? extends Void>>, Object>(this, var1, (Continuation)null) {
         final RequestBody $requestBody;
         int label;
         final LoginRepository this$0;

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
               LoginService var3 = (LoginService)this.this$0.getApi();
               RequestBody var5 = this.$requestBody;
               Continuation var6 = (Continuation)this;
               this.label = 1;
               var8 = var3.uploadRegisterInfo(var5, var6);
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
