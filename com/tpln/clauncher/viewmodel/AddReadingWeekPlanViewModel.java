package com.tpln.clauncher.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tpln.clauncher.bean.PopWindowBean;
import com.tpln.clauncher.repository.WeekPlanRepository;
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
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000b0\nJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
   d2 = {"Lcom/tpln/clauncher/viewmodel/AddReadingWeekPlanViewModel;", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "repository", "Lcom/tpln/clauncher/repository/WeekPlanRepository;", "(Lcom/tpln/clauncher/repository/WeekPlanRepository;)V", "getPopWindow", "", "type", "", "getPopWindowResult", "Landroidx/lifecycle/LiveData;", "Lkotlin/Pair;", "", "updatePopWindow", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AddReadingWeekPlanViewModel extends BaseViewModel {
   private final WeekPlanRepository repository;

   public AddReadingWeekPlanViewModel() {
      this((WeekPlanRepository)null, 1, (DefaultConstructorMarker)null);
   }

   public AddReadingWeekPlanViewModel(WeekPlanRepository var1) {
      Intrinsics.checkNotNullParameter(var1, "repository");
      super();
      this.repository = var1;
   }

   // $FF: synthetic method
   public AddReadingWeekPlanViewModel(WeekPlanRepository var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = new WeekPlanRepository();
      }

      this(var1);
   }

   public final void getPopWindow(int var1) {
      BaseViewModel var4 = (BaseViewModel)this;
      Pair var3 = TuplesKt.to("type", var1);
      Function3 var2 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
         final int $type;
         Object L$0;
         int label;
         final AddReadingWeekPlanViewModel this$0;

         {
            this.this$0 = var1;
            this.$type = var2;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            Function3 var4 = new <anonymous constructor>(this.this$0, this.$type, var3);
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
               AddReadingWeekPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               WeekPlanRepository var7 = var6.repository;
               Continuation var13 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getPopWindow(var8, var13);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var12 = (Result)var1;
            Function1 var9 = (Function1)(new Function1<Result.Success<PopWindowBean>, Unit>(this.this$0, this.$type) {
               final int $type;
               final AddReadingWeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
                  this.$type = var2;
               }

               public final void invoke(Result.Success<PopWindowBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  AddReadingWeekPlanViewModel var4 = this.this$0;
                  int var2 = this.$type;
                  PopWindowBean var5 = (PopWindowBean)var1.getData();
                  boolean var3;
                  if (var5 != null) {
                     var3 = var5.getShowPopWindow();
                  } else {
                     var3 = false;
                  }

                  var4.setLiveData("get_pop_window", new Pair(var2, var3));
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<PopWindowBean>, Unit>(this.this$0, this.$type) {
               final int $type;
               final AddReadingWeekPlanViewModel this$0;

               {
                  this.this$0 = var1;
                  this.$type = var2;
               }

               public final void invoke(Result.Error<PopWindowBean> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("get_pop_window", new Pair(this.$type, false));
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
      BaseViewModel.execute$default(var4, 2131821010, true, false, new Pair[]{var3}, var2, 4, (Object)null);
   }

   public final LiveData<Pair<Integer, Boolean>> getPopWindowResult() {
      BaseViewModel var2 = (BaseViewModel)this;
      if (var2.getMData().get("get_pop_window") != null) {
         var2.getMData().remove("get_pop_window");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("get_pop_window", var1);
      return (LiveData)var1;
   }

   public final void updatePopWindow(int var1) {
      BaseViewModel var4 = (BaseViewModel)this;
      Pair var2 = TuplesKt.to("type", var1);
      Function3 var3 = (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final AddReadingWeekPlanViewModel this$0;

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
               AddReadingWeekPlanViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               WeekPlanRepository var13 = var6.repository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var13.updatePopWindow(var8, var7);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var9 = (Result)var1;
            Function1 var12 = (Function1)null.INSTANCE;
            Function1 var14 = (Function1)null.INSTANCE;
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
               if (var12 != null) {
                  var11.setDismissLoading(true);
                  var10 = (Unit)var12.invoke(var9);
               }
            } else if (var9 instanceof Result.Error) {
               if (var14 != null) {
                  var10 = (Unit)var14.invoke(var9);
               }
            } else if (var9 instanceof Result.NoNet && var14 != null) {
               var10 = (Unit)var14.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      });
      BaseViewModel.execute$default(var4, 2131821010, true, false, new Pair[]{var2}, var3, 4, (Object)null);
   }
}
