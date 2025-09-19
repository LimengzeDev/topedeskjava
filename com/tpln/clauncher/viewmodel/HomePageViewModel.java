package com.tpln.clauncher.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.android.deskclock.provider.Alarm;
import com.tpln.clauncher.bean.CheckControllModel;
import com.tpln.clauncher.bean.DailyPlanItem;
import com.tpln.clauncher.bean.PayInfoBean;
import com.tpln.clauncher.databinding.LayoutAppItemAllBinding;
import com.tpln.clauncher.databinding.MainItemDailyPlanBinding;
import com.tpln.clauncher.repository.HomePageRepository;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.L;
import com.tpln.core.utils.LDBus;
import com.tpln.desktop_login.bean.ApplicationItem;
import com.tpln.desktop_login.bean.EditionVO;
import com.tpln.desktop_login.bean.FunctionSwitchBean;
import com.tpln.desktop_login.utils.BlackFuncUtil;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.RequestBody;

@Metadata(
   d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 K2\u00020\u0001:\u0001KB\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u00103\u001a\u000204J\u0006\u00105\u001a\u000204J\u0010\u00106\u001a\u0002042\b\b\u0002\u00107\u001a\u00020\u001cJ\u0010\u00108\u001a\u0002042\b\b\u0002\u00107\u001a\u00020\u001cJ\u0006\u00109\u001a\u000204J\u0006\u0010:\u001a\u000204J\u0006\u0010;\u001a\u000204J\u001e\u0010<\u001a\u0002042\u0006\u0010=\u001a\u00020#2\u0006\u0010>\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u001cJ\u0006\u0010@\u001a\u000204J\u0006\u0010A\u001a\u000204J\u0010\u0010B\u001a\u0002042\b\b\u0002\u00107\u001a\u00020\u001cJ\u0006\u0010C\u001a\u000204J7\u0010D\u001a\u0002042*\u0010E\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020H0G0F\"\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020H0G¢\u0006\u0002\u0010IJ\u0006\u0010J\u001a\u000204R(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR>\u0010\r\u001a&\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f \u0010*\u0012\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f\u0018\u00010\u00110\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\fR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001d\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u000e0)¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010-\u001a\u00020.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006L"},
   d2 = {"Lcom/tpln/clauncher/viewmodel/HomePageViewModel;", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "mainPageRepository", "Lcom/tpln/clauncher/repository/HomePageRepository;", "(Lcom/tpln/clauncher/repository/HomePageRepository;)V", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/desktop_login/bean/ApplicationItem;", "Lcom/tpln/clauncher/databinding/LayoutAppItemAllBinding;", "getAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "setAdapter", "(Lcom/tpln/view/adapter/BaseRVSimpleAdapter;)V", "alarmList", "", "Lcom/android/deskclock/provider/Alarm;", "kotlin.jvm.PlatformType", "", "getAlarmList", "()Ljava/util/List;", "setAlarmList", "(Ljava/util/List;)V", "dailyPlanAdapter", "Lcom/tpln/clauncher/bean/DailyPlanItem;", "Lcom/tpln/clauncher/databinding/MainItemDailyPlanBinding;", "getDailyPlanAdapter", "setDailyPlanAdapter", "isFirstStart", "", "()Z", "setFirstStart", "(Z)V", "isUploadLocation", "setUploadLocation", "lastTime", "", "getLastTime", "()Ljava/lang/String;", "setLastTime", "(Ljava/lang/String;)V", "liveDataBlackFuncListConfig", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tpln/desktop_login/bean/FunctionSwitchBean;", "getLiveDataBlackFuncListConfig", "()Landroidx/lifecycle/MutableLiveData;", "requestTime", "", "getRequestTime", "()J", "setRequestTime", "(J)V", "checkEnglishPower", "", "checkFlashLetterPower", "closeRenewPopup", "showLoading", "getAppList", "getAppStatus", "getBlackFuncListConfig", "getChineseTime", "getDailyPlan", "date", "updateView", "addClock", "getPayInfo", "getRechargePayInfo", "getRenewPopup", "getSouGouVersion", "insertLocationRecord", "pair", "", "Lkotlin/Pair;", "", "([Lkotlin/Pair;)V", "locationIsRecord", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class HomePageViewModel extends BaseViewModel {
   public static final String APP_LIST = "desktop_app_list";
   public static final String APP_STATUS = "app_status";
   public static final String CHINESE_TIME = "chinese_time";
   public static final String CLOSE_RENEW_POPUP = "close_renew_popup";
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String DAILY_PLAN_LIST = "daily_plan_list";
   public static final String ENGLISH_POWER = "ENGLISH_POWER";
   public static final String FLASH_LETTER_POWER = "FLASH_LETTER_POWER";
   public static final String GET_RENEW_POPUP = "get_renew_popup";
   public static final String LOCATION_INSERT = "LOCATION_INSERT";
   public static final String LOCATION_IS_RECORD = "LOCATION_IS_RECORD";
   public static final String PAY_INFO = "pay_info";
   public static final String RECHARGE_PAY_INFO = "recharge_pay_info";
   public static final String SOUGOU_VERSION = "sougou_version";
   public static final String add_clock_data = "add_clock_data";
   private BaseRVSimpleAdapter<ApplicationItem, LayoutAppItemAllBinding> adapter;
   private List<Alarm> alarmList;
   private BaseRVSimpleAdapter<DailyPlanItem, MainItemDailyPlanBinding> dailyPlanAdapter;
   private boolean isFirstStart;
   private boolean isUploadLocation;
   private String lastTime;
   private final MutableLiveData<List<FunctionSwitchBean>> liveDataBlackFuncListConfig;
   private final HomePageRepository mainPageRepository;
   private long requestTime;

   public HomePageViewModel() {
      this((HomePageRepository)null, 1, (DefaultConstructorMarker)null);
   }

   public HomePageViewModel(HomePageRepository var1) {
      Intrinsics.checkNotNullParameter(var1, "mainPageRepository");
      super();
      this.mainPageRepository = var1;
      this.isFirstStart = true;
      this.alarmList = Collections.synchronizedList((List)(new ArrayList()));
      this.lastTime = "";
      this.liveDataBlackFuncListConfig = new MutableLiveData();
   }

   // $FF: synthetic method
   public HomePageViewModel(HomePageRepository var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = new HomePageRepository();
      }

      this(var1);
   }

   // $FF: synthetic method
   public static void closeRenewPopup$default(HomePageViewModel var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.closeRenewPopup(var1);
   }

   // $FF: synthetic method
   public static void getAppList$default(HomePageViewModel var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.getAppList(var1);
   }

   // $FF: synthetic method
   public static void getRenewPopup$default(HomePageViewModel var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.getRenewPopup(var1);
   }

   public final void checkEnglishPower() {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final HomePageViewModel this$0;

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
               HomePageViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var7 = var6.mainPageRepository;
               Continuation var17 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.checkEnglishPower(var9, var17);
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
                  var4.setLiveData("ENGLISH_POWER", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(Map.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("ENGLISH_POWER", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = Map.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("ENGLISH_POWER", var1);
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

   public final void checkFlashLetterPower() {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final HomePageViewModel this$0;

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
               HomePageViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var7 = var6.mainPageRepository;
               Continuation var17 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.checkFlashLetterPower(var9, var17);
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
                  var4.setLiveData("FLASH_LETTER_POWER", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(Map.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("FLASH_LETTER_POWER", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = Map.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("FLASH_LETTER_POWER", var1);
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

   public final void closeRenewPopup(boolean var1) {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, false, var1, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final HomePageViewModel this$0;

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
               HomePageViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var7 = var6.mainPageRepository;
               Continuation var17 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.closeRenewPopup(var9, var17);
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
                  var4.setLiveData("close_renew_popup", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(Object.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("close_renew_popup", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = Object.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("close_renew_popup", var1);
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
      }), 8, (Object)null);
   }

   public final BaseRVSimpleAdapter<ApplicationItem, LayoutAppItemAllBinding> getAdapter() {
      return this.adapter;
   }

   public final List<Alarm> getAlarmList() {
      return this.alarmList;
   }

   public final void getAppList(boolean var1) {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, false, var1, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final HomePageViewModel this$0;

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
               HomePageViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var7 = var6.mainPageRepository;
               Continuation var17 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getAppList(var9, var17);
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
                  var4.setLiveData("desktop_app_list", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(List.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("desktop_app_list", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = List.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("desktop_app_list", var1);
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
      }), 8, (Object)null);
   }

   public final void getAppStatus() {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final HomePageViewModel this$0;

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
               HomePageViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var7 = var6.mainPageRepository;
               Continuation var17 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getAppStatus(var9, var17);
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
                  var4.setLiveData("app_status", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(List.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("app_status", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = List.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("app_status", var1);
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

   public final void getBlackFuncListConfig() {
      BaseViewModel.execute$default((BaseViewModel)this, (Integer)null, false, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final HomePageViewModel this$0;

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
               RequestBody var6 = (RequestBody)this.L$0;
               var2 = TPSKV.INSTANCE.getRegisterSource();
               Integer var9;
               if (var2 != -1) {
                  var9 = Boxing.boxInt(var2);
               } else {
                  var9 = null;
               }

               HomePageViewModel var7 = this.this$0;
               var4 = (BaseViewModel)var7;
               HomePageRepository var15 = var7.mainPageRepository;
               Continuation var8 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var15.getBlackFuncListConfig(var6, var9, var8);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var10 = (Result)var1;
            Function1 var13 = (Function1)(new Function1<Result.Success<List<FunctionSwitchBean>>, Unit>(this.this$0) {
               final HomePageViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Success<List<FunctionSwitchBean>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  BlackFuncUtil var4 = BlackFuncUtil.INSTANCE;
                  List var3 = (List)var1.getData();
                  List var2 = var3;
                  if (var3 == null) {
                     var2 = (List)(new ArrayList());
                  }

                  var4.refreshBlackFuncListConfig(var2);
                  this.this$0.getLiveDataBlackFuncListConfig().setValue(var1.getData());
               }
            });
            Function1 var14 = (Function1)(new Function1<Result.Error<List<FunctionSwitchBean>>, Unit>(this.this$0) {
               final HomePageViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<List<FunctionSwitchBean>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.getLiveDataBlackFuncListConfig().setValue((List)(new ArrayList()));
               }
            });
            Function1 var16 = (Function1)(new Function1<Result.NoData, Unit>(this.this$0) {
               final HomePageViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.NoData var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  BlackFuncUtil.INSTANCE.refreshBlackFuncListConfig((List)(new ArrayList()));
                  this.this$0.getLiveDataBlackFuncListConfig().setValue((List)(new ArrayList()));
               }
            });
            String var18 = (String)null;
            Integer var19 = (Integer)null;
            if (var10 instanceof Result.NoData) {
               Result.NoData var20 = (Result.NoData)var10;
               var20.setDrawable((Integer)null);
               var20.setText((Integer)null);
               Unit var17 = (Unit)var16.invoke(var10);
            }

            boolean var3 = var10 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var10).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var10);
            Unit var11;
            if (var3) {
               Result.Success var12 = (Result.Success)var10;
               var12.getData();
               var12.setDismissLoading(true);
               var11 = (Unit)var13.invoke(var10);
            } else if (var10 instanceof Result.Error) {
               var11 = (Unit)var14.invoke(var10);
            } else if (var10 instanceof Result.NoNet) {
               var11 = (Unit)var14.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      }), 11, (Object)null);
   }

   public final void getChineseTime() {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final HomePageViewModel this$0;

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
               HomePageViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var7 = var6.mainPageRepository;
               Continuation var17 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getChineseTime(var9, var17);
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
                  var4.setLiveData("chinese_time", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(CheckControllModel.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("chinese_time", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = CheckControllModel.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("chinese_time", var1);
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

   public final void getDailyPlan(String var1, boolean var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "date");
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, false, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, var2, var3, (Continuation)null) {
         final boolean $addClock;
         final String $date;
         final boolean $updateView;
         Object L$0;
         int label;
         final HomePageViewModel this$0;

         {
            this.this$0 = var1;
            this.$date = var2;
            this.$updateView = var3;
            this.$addClock = var4;
         }

         public final Object invoke(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            return (new <anonymous constructor>(this.this$0, this.$date, this.$updateView, this.$addClock, var3)).invokeSuspend(Unit.INSTANCE);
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
               HomePageViewModel var9 = this.this$0;
               var4 = (BaseViewModel)var9;
               HomePageRepository var7 = var9.mainPageRepository;
               String var6 = this.$date;
               Continuation var10 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getDailyPlanList(var6, var10);
               if (var1 == var5) {
                  return var5;
               }
            }

            Result var11 = (Result)var1;
            Function1 var14 = (Function1)(new Function1<Result.Success<List<? extends DailyPlanItem>>, Unit>(this.$updateView, this.this$0, this.$date, this.$addClock) {
               final boolean $addClock;
               final String $date;
               final boolean $updateView;
               final HomePageViewModel this$0;

               {
                  this.$updateView = var1;
                  this.this$0 = var2;
                  this.$date = var3;
                  this.$addClock = var4;
               }

               public final void invoke(Result.Success<List<DailyPlanItem>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  if (this.$updateView) {
                     this.this$0.setLastTime(this.$date);
                     this.this$0.setLiveData("daily_plan_list", var1);
                  }

                  if (this.$addClock) {
                     LDBus var3 = LDBus.INSTANCE;
                     List var2 = (List)var1.getData();
                     List var4 = var2;
                     if (var2 == null) {
                        var4 = CollectionsKt.emptyList();
                     }

                     var3.sendSpecial("add_clock_data", var4);
                  }

               }
            });
            Function1 var15 = (Function1)(new Function1<Result.Error<List<? extends DailyPlanItem>>, Unit>(this.this$0) {
               final HomePageViewModel this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Result.Error<List<DailyPlanItem>> var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLiveData("daily_plan_list", var1);
               }
            });
            Function1 var16 = (Function1)(new Function1<Result.NoData, Unit>(this.this$0, this.$date, this.$addClock) {
               final boolean $addClock;
               final String $date;
               final HomePageViewModel this$0;

               {
                  this.this$0 = var1;
                  this.$date = var2;
                  this.$addClock = var3;
               }

               public final void invoke(Result.NoData var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.setLastTime(this.$date);
                  this.this$0.setLiveData("daily_plan_list", var1);
                  if (this.$addClock) {
                     LDBus.INSTANCE.sendSpecial("add_clock_data", CollectionsKt.emptyList());
                  }

               }
            });
            String var8 = (String)null;
            Integer var18 = (Integer)null;
            if (var11 instanceof Result.NoData) {
               Result.NoData var19 = (Result.NoData)var11;
               var19.setDrawable((Integer)null);
               var19.setText((Integer)null);
               Unit var17 = (Unit)var16.invoke(var11);
            }

            boolean var3 = var11 instanceof Result.Success;
            if (var3) {
               ((Result.Success)var11).setDismissLoading(true);
            }

            var4.setLiveData("state_livedata_key", var11);
            Unit var12;
            if (var3) {
               Result.Success var13 = (Result.Success)var11;
               var13.getData();
               var13.setDismissLoading(true);
               var12 = (Unit)var14.invoke(var11);
            } else if (var11 instanceof Result.Error) {
               var12 = (Unit)var15.invoke(var11);
            } else if (var11 instanceof Result.NoNet) {
               var12 = (Unit)var15.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
            }

            return Unit.INSTANCE;
         }
      }), 8, (Object)null);
   }

   public final BaseRVSimpleAdapter<DailyPlanItem, MainItemDailyPlanBinding> getDailyPlanAdapter() {
      return this.dailyPlanAdapter;
   }

   public final String getLastTime() {
      return this.lastTime;
   }

   public final MutableLiveData<List<FunctionSwitchBean>> getLiveDataBlackFuncListConfig() {
      return this.liveDataBlackFuncListConfig;
   }

   public final void getPayInfo() {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final HomePageViewModel this$0;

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
               HomePageViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var7 = var6.mainPageRepository;
               Continuation var17 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getPayInfo(var9, var17);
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
                  var4.setLiveData("pay_info", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(PayInfoBean.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("pay_info", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = PayInfoBean.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("pay_info", var1);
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

   public final void getRechargePayInfo() {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, true, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final HomePageViewModel this$0;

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
               HomePageViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var7 = var6.mainPageRepository;
               Continuation var17 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.getPayInfo(var9, var17);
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
                  var4.setLiveData("recharge_pay_info", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(PayInfoBean.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("recharge_pay_info", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = PayInfoBean.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("recharge_pay_info", var1);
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

   public final void getRenewPopup(boolean var1) {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, false, var1, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final HomePageViewModel this$0;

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
               HomePageViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var17 = var6.mainPageRepository;
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var17.getRenewPopup(var9, var7);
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
                  var4.setLiveData("get_renew_popup", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(Object.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("get_renew_popup", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = Object.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("get_renew_popup", var1);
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
      }), 8, (Object)null);
   }

   public final long getRequestTime() {
      return this.requestTime;
   }

   public final void getSouGouVersion() {
      BaseViewModel.execute$default((BaseViewModel)this, 2131821010, false, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final HomePageViewModel this$0;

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
               HomePageViewModel var8 = this.this$0;
               var4 = (BaseViewModel)var8;
               HomePageRepository var9 = var8.mainPageRepository;
               Continuation var6 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var9.getSouGouVersion(var6);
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
                  var4.setLiveData("sougou_version", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(EditionVO.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("sougou_version", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = EditionVO.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("sougou_version", var1);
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

   public final void insertLocationRecord(Pair<String, ? extends Object>... var1) {
      Intrinsics.checkNotNullParameter(var1, "pair");
      this.execute(2131821010, false, false, (Pair[])Arrays.copyOf(var1, var1.length), (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final HomePageViewModel this$0;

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
               HomePageViewModel var6 = this.this$0;
               var4 = (BaseViewModel)var6;
               HomePageRepository var7 = var6.mainPageRepository;
               Continuation var17 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var1 = var7.insertLocationRecord(var9, var17);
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
                  var4.setLiveData("LOCATION_INSERT", var1);
                  if (var1 != null) {
                     return Unit.INSTANCE;
                  }
               }

               try {
                  if (Intrinsics.areEqual(Object.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var11 = new ArrayList();
                     var4.setLiveData("LOCATION_INSERT", (List)var11);
                  } else {
                     L.d("data null 反射创建对象");
                     Constructor var12 = Object.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                     var12.setAccessible(true);
                     var1 = var12.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                     var4.setLiveData("LOCATION_INSERT", var1);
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
      }));
   }

   public final boolean isFirstStart() {
      return this.isFirstStart;
   }

   public final boolean isUploadLocation() {
      return this.isUploadLocation;
   }

   public final void locationIsRecord() {
      if (System.currentTimeMillis() - this.requestTime >= 60000L) {
         this.requestTime = System.currentTimeMillis();
         BaseViewModel.execute$default((BaseViewModel)this, 2131821010, false, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
            Object L$0;
            int label;
            final HomePageViewModel this$0;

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
                  HomePageViewModel var8 = this.this$0;
                  var4 = (BaseViewModel)var8;
                  HomePageRepository var6 = var8.mainPageRepository;
                  Continuation var9 = (Continuation)this;
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = var6.locationIsRecord(var9);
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
                     var4.setLiveData("LOCATION_IS_RECORD", var1);
                     if (var1 != null) {
                        return Unit.INSTANCE;
                     }
                  }

                  try {
                     if (Intrinsics.areEqual(Boolean.class, List.class)) {
                        L.d("data 集合 null 创建空数组");
                        ArrayList var11 = new ArrayList();
                        var4.setLiveData("LOCATION_IS_RECORD", (List)var11);
                     } else {
                        L.d("data null 反射创建对象");
                        Constructor var12 = Boolean.class.getDeclaredConstructor();
                        Intrinsics.checkNotNullExpressionValue(var12, "declaredConstructor");
                        var12.setAccessible(true);
                        var1 = var12.newInstance();
                        Intrinsics.checkNotNullExpressionValue(var1, "declaredConstructor.newInstance()");
                        var4.setLiveData("LOCATION_IS_RECORD", var1);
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
   }

   public final void setAdapter(BaseRVSimpleAdapter<ApplicationItem, LayoutAppItemAllBinding> var1) {
      this.adapter = var1;
   }

   public final void setAlarmList(List<Alarm> var1) {
      this.alarmList = var1;
   }

   public final void setDailyPlanAdapter(BaseRVSimpleAdapter<DailyPlanItem, MainItemDailyPlanBinding> var1) {
      this.dailyPlanAdapter = var1;
   }

   public final void setFirstStart(boolean var1) {
      this.isFirstStart = var1;
   }

   public final void setLastTime(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.lastTime = var1;
   }

   public final void setRequestTime(long var1) {
      this.requestTime = var1;
   }

   public final void setUploadLocation(boolean var1) {
      this.isUploadLocation = var1;
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"},
      d2 = {"Lcom/tpln/clauncher/viewmodel/HomePageViewModel$Companion;", "", "()V", "APP_LIST", "", "APP_STATUS", "CHINESE_TIME", "CLOSE_RENEW_POPUP", "DAILY_PLAN_LIST", "ENGLISH_POWER", "FLASH_LETTER_POWER", "GET_RENEW_POPUP", "LOCATION_INSERT", "LOCATION_IS_RECORD", "PAY_INFO", "RECHARGE_PAY_INFO", "SOUGOU_VERSION", "add_clock_data", "app_tclRelease"},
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
