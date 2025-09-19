package com.tpln.desktop_login.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tpln.core.utils.L;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.bean.SecurityQuestionListBean;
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
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006J\u0006\u0010\t\u001a\u00020\nJ\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0006J\u0016\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"},
   d2 = {"Lcom/tpln/desktop_login/viewmodel/SecuritySetViewModel;", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "loginRepository", "Lcom/tpln/desktop_login/repository/LoginRepository;", "(Lcom/tpln/desktop_login/repository/LoginRepository;)V", "getLoginUpdateAnswerResponse", "Landroidx/lifecycle/LiveData;", "Lcom/tpln/network/entity/Result;", "Ljava/lang/Void;", "getQuestionList", "", "getQuestionListResponse", "Lcom/tpln/desktop_login/bean/SecurityQuestionListBean;", "postLoginUpdateAnswer", "questionId", "", "answer", "", "Companion", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SecuritySetViewModel extends BaseViewModel {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String QUESTION_LIST = "question_list";
   private static final String UPDATEQUESTION = "update_question";
   private final LoginRepository loginRepository;

   public SecuritySetViewModel() {
      this((LoginRepository)null, 1, (DefaultConstructorMarker)null);
   }

   public SecuritySetViewModel(LoginRepository var1) {
      Intrinsics.checkNotNullParameter(var1, "loginRepository");
      super();
      this.loginRepository = var1;
   }

   // $FF: synthetic method
   public SecuritySetViewModel(LoginRepository var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = new LoginRepository();
      }

      this(var1);
   }

   public final LiveData<Result<Void>> getLoginUpdateAnswerResponse() {
      BaseViewModel var1 = (BaseViewModel)this;
      if (var1.getMData().get("update_question") != null) {
         var1.getMData().remove("update_question");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("update_question", var2);
      return (LiveData)var2;
   }

   public final void getQuestionList() {
      BaseViewModel.execute$default((BaseViewModel)this, R.string.loading, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final SecuritySetViewModel this$0;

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
               SecuritySetViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var7 = var6.loginRepository;
               Continuation var17 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getQuestionList(var9, var17);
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
                  var4.setLiveData("question_list", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(SecurityQuestionListBean.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("question_list", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = SecurityQuestionListBean.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("question_list", var1);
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

   public final LiveData<SecurityQuestionListBean> getQuestionListResponse() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("question_list") != null) {
         var2.getMData().remove("question_list");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("question_list", var1);
      return (LiveData)var1;
   }

   public final void postLoginUpdateAnswer(long var1, String var3) {
      Intrinsics.checkNotNullParameter(var3, "answer");
      BaseViewModel var6 = (BaseViewModel)this;
      int var4 = R.string.loading;
      Pair var5 = TuplesKt.to("questionId", var1);
      Pair var7 = TuplesKt.to("answer", var3);
      Function3 var8 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final SecuritySetViewModel this$0;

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
               SecuritySetViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               LoginRepository var13 = var6.loginRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.postLoginUpdateAnswer(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<Void>, Unit>(this.this$0) {
               final SecuritySetViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("update_question", var1);
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<Void>, Unit>(this.this$0) {
               final SecuritySetViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<Void> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("update_question", var1);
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
      BaseViewModel.execute$default(var6, var4, true, false, (Pair[])(new Pair[]{var5, var7}), var8, 4, (Object)null);
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"},
      d2 = {"Lcom/tpln/desktop_login/viewmodel/SecuritySetViewModel$Companion;", "", "()V", "QUESTION_LIST", "", "UPDATEQUESTION", "desktop_login_release"},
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
