package com.tpln.mvvm.viewmodel;

import android.os.Looper;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.network.entity.Result;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import okhttp3.MediaType;
import okhttp3.RequestBody;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 I2\u00020\u0001:\u0001IB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0011\u001a\u00020\u00122\u000e\b\b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0086\bø\u0001\u0000Ju\u0010\u0011\u001a\u00020\u00122\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001b23\u0010\u0013\u001a/\b\u0001\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001c¢\u0006\u0002\b ø\u0001\u0001¢\u0006\u0002\u0010!J\u0006\u0010\"\u001a\u00020\u0012Ji\u0010#\u001a\u00020\u00122\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2-\u0010\u0013\u001a)\b\u0001\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001c¢\u0006\u0002\b ø\u0001\u0001¢\u0006\u0002\u0010$J\u0089\u0001\u0010#\u001a\u00020\u00122\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182*\u0010%\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0'0&\"\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0'2-\u0010\u0013\u001a)\b\u0001\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001c¢\u0006\u0002\b ø\u0001\u0001¢\u0006\u0002\u0010(J\u001c\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014Jj\u0010,\u001a\u00020\u00122\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00142(\u0010\u0013\u001a$\u0012 \u0012\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0/0\u001f\u0012\u0006\u0012\u0004\u0018\u00010\r0.0\u001bø\u0001\u0001¢\u0006\u0002\u00100J\u000e\u00101\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u000bJ\u001f\u00103\u001a\b\u0012\u0004\u0012\u0002H40\f\"\u0006\b\u0000\u00104\u0018\u00012\u0006\u00105\u001a\u00020\u000bH\u0086\bJ\b\u00106\u001a\u00020\u0012H\u0014J\u000e\u00107\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u000bJ\u0018\u00108\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\rH\u0007J\u0095\u0001\u0010:\u001a\u00020\u0012\"\n\b\u0000\u00104\u0018\u0001*\u00020\r2\f\u00109\u001a\b\u0012\u0004\u0012\u0002H40/2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010>\u001a\u00020\u00182\u001c\b\n\u0010?\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H40@\u0012\u0004\u0012\u00020\u0012\u0018\u00010.2\u001c\b\n\u0010A\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H40B\u0012\u0004\u0012\u00020\u0012\u0018\u00010.H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010CJ\u009f\u0001\u0010:\u001a\u00020\u0012\"\n\b\u0000\u00104\u0018\u0001*\u00020\r2\f\u00109\u001a\b\u0012\u0004\u0012\u0002H40/2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010>\u001a\u00020\u00182\b\b\u0002\u0010D\u001a\u00020\u00182\u001c\b\n\u0010?\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H40@\u0012\u0004\u0012\u00020\u0012\u0018\u00010.2\u001c\b\n\u0010A\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H40B\u0012\u0004\u0012\u00020\u0012\u0018\u00010.H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010EJ·\u0001\u0010:\u001a\u00020\u0012\"\n\b\u0000\u00104\u0018\u0001*\u00020\r2\f\u00109\u001a\b\u0012\u0004\u0012\u0002H40/2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010>\u001a\u00020\u00182\b\b\u0002\u0010D\u001a\u00020\u00182\u001c\b\n\u0010?\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H40@\u0012\u0004\u0012\u00020\u0012\u0018\u00010.2\u001c\b\n\u0010A\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H40B\u0012\u0004\u0012\u00020\u0012\u0018\u00010.2\u0016\b\n\u0010F\u001a\u0010\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u0012\u0018\u00010.H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010HR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR9\u0010\t\u001a*\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\nj\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f`\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0005\b\u009920\u0001\n\u0002\b\u0019¨\u0006J"},
   d2 = {"Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "job", "Lkotlinx/coroutines/Job;", "getJob", "()Lkotlinx/coroutines/Job;", "setJob", "(Lkotlinx/coroutines/Job;)V", "mData", "Ljava/util/HashMap;", "", "Landroidx/lifecycle/MutableLiveData;", "", "Lkotlin/collections/HashMap;", "getMData", "()Ljava/util/HashMap;", "async", "", "block", "Lkotlin/Function0;", "loadingStr", "", "showLoadingByDialog", "", "isShowLoading", "params", "", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Lokhttp3/RequestBody;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Integer;ZZLjava/util/List;Lkotlin/jvm/functions/Function3;)V", "cancel", "execute", "(Ljava/lang/Integer;ZZLjava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "pair", "", "Lkotlin/Pair;", "(Ljava/lang/Integer;ZZ[Lkotlin/Pair;Lkotlin/jvm/functions/Function3;)V", "executeAtTime", "delay", "", "executeMultiBlock", "done", "Lkotlin/Function1;", "Lcom/tpln/network/entity/Result;", "(Ljava/lang/Integer;ZZLkotlin/jvm/functions/Function0;Ljava/util/List;)V", "getJsonParams", "jsonParams", "getLiveData", "T", "key", "onCleared", "removeLiveData", "setLiveData", "data", "setResult", "successKey", "emptyText", "emptyImage", "checkErrorEmptyStyle", "successBlock", "Lcom/tpln/network/entity/Result$Success;", "errorBlock", "Lcom/tpln/network/entity/Result$Error;", "(Lcom/tpln/network/entity/Result;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "successNeedDismissLoading", "(Lcom/tpln/network/entity/Result;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "noDataBlock", "Lcom/tpln/network/entity/Result$NoData;", "(Lcom/tpln/network/entity/Result;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Companion", "mvvm_release"},
   k = 1,
   mv = {1, 4, 0}
)
public abstract class BaseViewModel extends ViewModel {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String STATE_KEY = "state_livedata_key";
   private Job job;
   private final HashMap<String, MutableLiveData<Object>> mData = new HashMap();

   // $FF: synthetic method
   public static void async$default(BaseViewModel var0, Integer var1, boolean var2, boolean var3, List var4, Function3 var5, int var6, Object var7) {
      if (var7 == null) {
         if ((var6 & 1) != 0) {
            var1 = (Integer)null;
            var1 = null;
         }

         if ((var6 & 2) != 0) {
            var2 = false;
         }

         if ((var6 & 4) != 0) {
            var3 = true;
         }

         if ((var6 & 8) != 0) {
            var4 = (List)null;
            var4 = null;
         }

         var0.async(var1, var2, var3, var4, var5);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: async");
      }
   }

   // $FF: synthetic method
   public static void execute$default(BaseViewModel var0, Integer var1, boolean var2, boolean var3, Object var4, Function3 var5, int var6, Object var7) {
      if (var7 == null) {
         if ((var6 & 1) != 0) {
            var1 = (Integer)null;
            var1 = null;
         }

         if ((var6 & 2) != 0) {
            var2 = false;
         }

         if ((var6 & 4) != 0) {
            var3 = true;
         }

         if ((var6 & 8) != 0) {
            var4 = null;
         }

         var0.execute(var1, var2, var3, var4, var5);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
      }
   }

   // $FF: synthetic method
   public static void execute$default(BaseViewModel var0, Integer var1, boolean var2, boolean var3, Pair[] var4, Function3 var5, int var6, Object var7) {
      if (var7 == null) {
         if ((var6 & 1) != 0) {
            var1 = null;
            Integer var8 = (Integer)null;
         }

         if ((var6 & 2) != 0) {
            var2 = false;
         }

         if ((var6 & 4) != 0) {
            var3 = true;
         }

         var0.execute(var1, var2, var3, var4, var5);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
      }
   }

   // $FF: synthetic method
   public static void executeMultiBlock$default(BaseViewModel var0, Integer var1, boolean var2, boolean var3, Function0 var4, List var5, int var6, Object var7) {
      if (var7 == null) {
         if ((var6 & 1) != 0) {
            var1 = (Integer)null;
            var1 = null;
         }

         if ((var6 & 2) != 0) {
            var2 = false;
         }

         if ((var6 & 4) != 0) {
            var3 = true;
         }

         if ((var6 & 8) != 0) {
            var4 = (Function0)null;
            var4 = null;
         }

         var0.executeMultiBlock(var1, var2, var3, var4, var5);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeMultiBlock");
      }
   }

   // $FF: synthetic method
   public static void setResult$default(BaseViewModel var0, Result var1, String var2, Integer var3, Integer var4, boolean var5, Function1 var6, Function1 var7, int var8, Object var9) {
      if (var9 != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setResult");
      } else {
         Object var10 = null;
         if ((var8 & 2) != 0) {
            var2 = (String)null;
            var2 = null;
         }

         Integer var21;
         if ((var8 & 4) != 0) {
            var3 = (Integer)null;
            var21 = null;
         } else {
            var21 = var3;
         }

         if ((var8 & 8) != 0) {
            var3 = (Integer)null;
            var4 = null;
         }

         if ((var8 & 16) != 0) {
            var5 = true;
         }

         Function1 var14;
         if ((var8 & 32) != 0) {
            var14 = (Function1)null;
            var14 = null;
         } else {
            var14 = var6;
         }

         if ((var8 & 64) != 0) {
            var6 = (Function1)null;
            var6 = (Function1)var10;
         } else {
            var6 = var7;
         }

         Intrinsics.checkNotNullParameter(var1, "data");
         if (var1 instanceof Result.NoData) {
            Result.NoData var17 = (Result.NoData)var1;
            var17.setDrawable(var4);
            var17.setText(var21);
         }

         if (var5) {
            if (var1 instanceof Result.Success) {
               ((Result.Success)var1).setDismissLoading(true);
            }

            Unit var15 = Unit.INSTANCE;
            var0.setLiveData("state_livedata_key", var1);
         }

         Unit var12;
         if (var1 instanceof Result.Success) {
            Result.Success var16;
            label83: {
               var16 = (Result.Success)var1;
               Object var18 = var16.getData();
               if (var18 != null) {
                  if (var2 != null) {
                     var0.setLiveData(var2, var18);
                  }

                  if (var18 != null) {
                     break label83;
                  }
               }

               if (var2 != null) {
                  try {
                     Intrinsics.reifiedOperationMarker(4, "T");
                     if (Intrinsics.areEqual(Object.class, List.class)) {
                        L.d("data 集合 null 创建空数组");
                        ArrayList var19 = new ArrayList();
                        var0.setLiveData(var2, (List)var19);
                     } else {
                        L.d("data null 反射创建对象");
                        Intrinsics.reifiedOperationMarker(4, "T");
                        Constructor var20 = Object.class.getDeclaredConstructor();
                        Intrinsics.checkNotNullExpressionValue(var20, "declaredConstructor");
                        var20.setAccessible(true);
                        var18 = var20.newInstance();
                        Intrinsics.checkNotNullExpressionValue(var18, "declaredConstructor.newInstance()");
                        var0.setLiveData(var2, var18);
                     }
                  } catch (Exception var11) {
                     L.d("data null 抛异常");
                     Result.Error var13 = new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null);
                     var0.setLiveData("state_livedata_key", var13);
                     if (var6 != null) {
                        var12 = (Unit)var6.invoke(var13);
                     }

                     L.e("=============================解析");
                     return;
                  }

                  var12 = Unit.INSTANCE;
               }
            }

            if (var14 != null) {
               var16.setDismissLoading(true);
               var12 = Unit.INSTANCE;
               var12 = (Unit)var14.invoke(var1);
            }
         } else if (var1 instanceof Result.Error) {
            if (var6 != null) {
               var12 = (Unit)var6.invoke(var1);
            }
         } else if (var1 instanceof Result.NoNet && var6 != null) {
            var12 = (Unit)var6.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
         }

      }
   }

   // $FF: synthetic method
   public static void setResult$default(BaseViewModel var0, Result var1, String var2, Integer var3, Integer var4, boolean var5, boolean var6, Function1 var7, Function1 var8, int var9, Object var10) {
      if (var10 == null) {
         Object var11 = null;
         if ((var9 & 2) != 0) {
            var2 = (String)null;
            var2 = null;
         }

         if ((var9 & 4) != 0) {
            var3 = (Integer)null;
            var3 = null;
         }

         Integer var22;
         if ((var9 & 8) != 0) {
            var4 = (Integer)null;
            var22 = null;
         } else {
            var22 = var4;
         }

         if ((var9 & 16) != 0) {
            var5 = true;
         }

         if ((var9 & 32) != 0) {
            var6 = true;
         }

         Function1 var16;
         if ((var9 & 64) != 0) {
            var16 = (Function1)null;
            var16 = null;
         } else {
            var16 = var7;
         }

         if ((var9 & 128) != 0) {
            var7 = (Function1)null;
            var7 = (Function1)var11;
         } else {
            var7 = var8;
         }

         Intrinsics.checkNotNullParameter(var1, "data");
         if (var1 instanceof Result.NoData) {
            Result.NoData var18 = (Result.NoData)var1;
            var18.setDrawable(var22);
            var18.setText(var3);
         }

         if (var5) {
            if (var1 instanceof Result.Success) {
               ((Result.Success)var1).setDismissLoading(var6);
            }

            Unit var15 = Unit.INSTANCE;
            var0.setLiveData("state_livedata_key", var1);
         }

         Unit var13;
         if (var1 instanceof Result.Success) {
            Result.Success var17;
            label85: {
               var17 = (Result.Success)var1;
               Object var19 = var17.getData();
               if (var19 != null) {
                  if (var2 != null) {
                     var0.setLiveData(var2, var19);
                  }

                  if (var19 != null) {
                     break label85;
                  }
               }

               if (var2 != null) {
                  try {
                     Intrinsics.reifiedOperationMarker(4, "T");
                     if (Intrinsics.areEqual(Object.class, List.class)) {
                        L.d("data 集合 null 创建空数组");
                        ArrayList var20 = new ArrayList();
                        var0.setLiveData(var2, (List)var20);
                     } else {
                        L.d("data null 反射创建对象");
                        Intrinsics.reifiedOperationMarker(4, "T");
                        Constructor var21 = Object.class.getDeclaredConstructor();
                        Intrinsics.checkNotNullExpressionValue(var21, "declaredConstructor");
                        var21.setAccessible(true);
                        var19 = var21.newInstance();
                        Intrinsics.checkNotNullExpressionValue(var19, "declaredConstructor.newInstance()");
                        var0.setLiveData(var2, var19);
                     }
                  } catch (Exception var12) {
                     L.d("data null 抛异常");
                     Result.Error var14 = new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null);
                     var0.setLiveData("state_livedata_key", var14);
                     if (var7 != null) {
                        var13 = (Unit)var7.invoke(var14);
                     }

                     L.e("=============================解析");
                     return;
                  }

                  var13 = Unit.INSTANCE;
               }
            }

            if (var16 != null) {
               var17.setDismissLoading(var6);
               var13 = Unit.INSTANCE;
               var13 = (Unit)var16.invoke(var1);
            }
         } else if (var1 instanceof Result.Error) {
            if (var7 != null) {
               var13 = (Unit)var7.invoke(var1);
            }
         } else if (var1 instanceof Result.NoNet && var7 != null) {
            var13 = (Unit)var7.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
         }

      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setResult");
      }
   }

   // $FF: synthetic method
   public static void setResult$default(BaseViewModel var0, Result var1, String var2, Integer var3, Integer var4, boolean var5, boolean var6, Function1 var7, Function1 var8, Function1 var9, int var10, Object var11) {
      if (var11 != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setResult");
      } else {
         Object var13 = null;
         if ((var10 & 2) != 0) {
            var2 = (String)null;
            var2 = null;
         }

         Integer var25;
         if ((var10 & 4) != 0) {
            var3 = (Integer)null;
            var25 = null;
         } else {
            var25 = var3;
         }

         Integer var12;
         if ((var10 & 8) != 0) {
            var3 = (Integer)null;
            var12 = null;
         } else {
            var12 = var4;
         }

         if ((var10 & 16) != 0) {
            var5 = true;
         }

         if ((var10 & 32) != 0) {
            var6 = true;
         }

         Function1 var17;
         if ((var10 & 64) != 0) {
            var17 = (Function1)null;
            var17 = null;
         } else {
            var17 = var7;
         }

         Function1 var18;
         if ((var10 & 128) != 0) {
            var18 = (Function1)null;
            var18 = null;
         } else {
            var18 = var8;
         }

         if ((var10 & 256) != 0) {
            var7 = (Function1)null;
            var7 = (Function1)var13;
         } else {
            var7 = var9;
         }

         Intrinsics.checkNotNullParameter(var1, "data");
         Unit var20;
         if (var1 instanceof Result.NoData) {
            Result.NoData var19 = (Result.NoData)var1;
            var19.setDrawable(var12);
            var19.setText(var25);
            if (var7 != null) {
               var20 = (Unit)var7.invoke(var1);
            }
         }

         if (var5) {
            if (var1 instanceof Result.Success) {
               ((Result.Success)var1).setDismissLoading(var6);
            }

            var20 = Unit.INSTANCE;
            var0.setLiveData("state_livedata_key", var1);
         }

         Unit var15;
         if (var1 instanceof Result.Success) {
            Result.Success var23;
            label94: {
               var23 = (Result.Success)var1;
               Object var21 = var23.getData();
               if (var21 != null) {
                  if (var2 != null) {
                     var0.setLiveData(var2, var21);
                  }

                  if (var21 != null) {
                     break label94;
                  }
               }

               if (var2 != null) {
                  try {
                     Intrinsics.reifiedOperationMarker(4, "T");
                     if (Intrinsics.areEqual(Object.class, List.class)) {
                        L.d("data 集合 null 创建空数组");
                        ArrayList var22 = new ArrayList();
                        var0.setLiveData(var2, (List)var22);
                     } else {
                        L.d("data null 反射创建对象");
                        Intrinsics.reifiedOperationMarker(4, "T");
                        Constructor var24 = Object.class.getDeclaredConstructor();
                        Intrinsics.checkNotNullExpressionValue(var24, "declaredConstructor");
                        var24.setAccessible(true);
                        var21 = var24.newInstance();
                        Intrinsics.checkNotNullExpressionValue(var21, "declaredConstructor.newInstance()");
                        var0.setLiveData(var2, var21);
                     }
                  } catch (Exception var14) {
                     L.d("data null 抛异常");
                     Result.Error var16 = new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null);
                     var0.setLiveData("state_livedata_key", var16);
                     if (var18 != null) {
                        var15 = (Unit)var18.invoke(var16);
                     }

                     L.e("=============================解析");
                     return;
                  }

                  var15 = Unit.INSTANCE;
               }
            }

            if (var17 != null) {
               var23.setDismissLoading(var6);
               var15 = Unit.INSTANCE;
               var15 = (Unit)var17.invoke(var1);
            }
         } else if (var1 instanceof Result.Error) {
            if (var18 != null) {
               var15 = (Unit)var18.invoke(var1);
            }
         } else if (var1 instanceof Result.NoNet && var18 != null) {
            var15 = (Unit)var18.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
         }

      }
   }

   public final void async(Integer var1, boolean var2, boolean var3, List<Object> var4, Function3<? super CoroutineScope, ? super List<RequestBody>, ? super Continuation<? super Unit>, ? extends Object> var5) {
      Intrinsics.checkNotNullParameter(var5, "block");
      this.job = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var2, var3, var1, var4, var5, (Continuation)null) {
         final Function3 $block;
         final boolean $isShowLoading;
         final Integer $loadingStr;
         final List $params;
         final boolean $showLoadingByDialog;
         Object L$0;
         Object L$1;
         int label;
         private CoroutineScope p$;
         final BaseViewModel this$0;

         {
            this.this$0 = var1;
            this.$showLoadingByDialog = var2;
            this.$isShowLoading = var3;
            this.$loadingStr = var4;
            this.$params = var5;
            this.$block = var6;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Intrinsics.checkNotNullParameter(var2, "completion");
            Function2 var3 = new <anonymous constructor>(this.this$0, this.$showLoadingByDialog, this.$isShowLoading, this.$loadingStr, this.$params, this.$block, var2);
            var3.p$ = (CoroutineScope)var1;
            return var3;
         }

         public final Object invoke(Object var1, Object var2) {
            return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               List var8 = (List)this.L$1;
               CoroutineScope var9 = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               CoroutineScope var7 = this.p$;
               if (!NetworkUtilsKt.isNetConnected() && this.$showLoadingByDialog) {
                  this.this$0.setLiveData("state_livedata_key", new Result.NoNet(this.$showLoadingByDialog));
               } else {
                  if (this.$isShowLoading) {
                     this.this$0.setLiveData("state_livedata_key", new Result.Loading(this.$loadingStr, this.$showLoadingByDialog));
                  }

                  List var4 = (List)(new ArrayList());
                  List var5 = this.$params;
                  if (var5 != null) {
                     Iterator var6 = ((Iterable)var5).iterator();

                     while(var6.hasNext()) {
                        Object var10 = var6.next();
                        var4.add(this.this$0.getJsonParams(JsonUtil.INSTANCE.toJson(var10)));
                     }
                  }

                  Function3 var11 = this.$block;
                  this.L$0 = var7;
                  this.L$1 = var4;
                  this.label = 1;
                  if (var11.invoke(var7, var4, this) == var3) {
                     return var3;
                  }
               }
            }

            return Unit.INSTANCE;
         }
      }), 3, (Object)null);
   }

   public final void async(Function0<Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "block");
      BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, (Continuation)null) {
         final Function0 $block;
         int label;
         private CoroutineScope p$;

         public {
            this.$block = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Intrinsics.checkNotNullParameter(var2, "completion");
            Function2 var3 = new <anonymous constructor>(this.$block, var2);
            var3.p$ = (CoroutineScope)var1;
            return var3;
         }

         public final Object invoke(Object var1, Object var2) {
            return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               this.$block.invoke();
               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 2, (Object)null);
   }

   public final void cancel() {
      Job var1 = this.job;
      if (var1 != null) {
         Job.DefaultImpls.cancel$default(var1, (CancellationException)null, 1, (Object)null);
      }

   }

   public final void execute(Integer var1, boolean var2, boolean var3, Object var4, Function3<? super CoroutineScope, ? super RequestBody, ? super Continuation<? super Unit>, ? extends Object> var5) {
      Intrinsics.checkNotNullParameter(var5, "block");
      this.job = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var2, var3, var1, var5, var4, (Continuation)null) {
         final Function3 $block;
         final boolean $isShowLoading;
         final Integer $loadingStr;
         final Object $params;
         final boolean $showLoadingByDialog;
         Object L$0;
         int label;
         private CoroutineScope p$;
         final BaseViewModel this$0;

         {
            this.this$0 = var1;
            this.$showLoadingByDialog = var2;
            this.$isShowLoading = var3;
            this.$loadingStr = var4;
            this.$block = var5;
            this.$params = var6;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Intrinsics.checkNotNullParameter(var2, "completion");
            Function2 var3 = new <anonymous constructor>(this.this$0, this.$showLoadingByDialog, this.$isShowLoading, this.$loadingStr, this.$block, this.$params, var2);
            var3.p$ = (CoroutineScope)var1;
            return var3;
         }

         public final Object invoke(Object var1, Object var2) {
            return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               CoroutineScope var7 = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               CoroutineScope var4 = this.p$;
               if (!NetworkUtilsKt.isNetConnected() && this.$showLoadingByDialog) {
                  this.this$0.setLiveData("state_livedata_key", new Result.NoNet(this.$showLoadingByDialog));
               } else {
                  if (this.$isShowLoading) {
                     this.this$0.setLiveData("state_livedata_key", new Result.Loading(this.$loadingStr, this.$showLoadingByDialog));
                  }

                  Function3 var6 = this.$block;
                  RequestBody var5 = this.this$0.getJsonParams(JsonUtil.INSTANCE.toJson(this.$params));
                  this.L$0 = var4;
                  this.label = 1;
                  if (var6.invoke(var4, var5, this) == var3) {
                     return var3;
                  }
               }
            }

            return Unit.INSTANCE;
         }
      }), 3, (Object)null);
   }

   public final void execute(Integer var1, boolean var2, boolean var3, Pair<String, ? extends Object>[] var4, Function3<? super CoroutineScope, ? super RequestBody, ? super Continuation<? super Unit>, ? extends Object> var5) {
      Intrinsics.checkNotNullParameter(var4, "pair");
      Intrinsics.checkNotNullParameter(var5, "block");
      this.execute(var1, var2, var3, (Object)MapsKt.hashMapOf((Pair[])Arrays.copyOf(var4, var4.length)), var5);
   }

   public final void executeAtTime(long var1, Function0<Unit> var3) {
      Intrinsics.checkNotNullParameter(var3, "block");
      this.job = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, var3, (Continuation)null) {
         final Function0 $block;
         final long $delay;
         Object L$0;
         int label;
         private CoroutineScope p$;

         {
            this.$delay = var1;
            this.$block = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Intrinsics.checkNotNullParameter(var2, "completion");
            Function2 var3 = new <anonymous constructor>(this.$delay, this.$block, var2);
            var3.p$ = (CoroutineScope)var1;
            return var3;
         }

         public final Object invoke(Object var1, Object var2) {
            return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            CoroutineScope var8;
            if (var2 != 0) {
               CoroutineScope var5;
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var5 = (CoroutineScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  return Unit.INSTANCE;
               }

               var5 = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure(var1);
               var8 = var5;
            } else {
               ResultKt.throwOnFailure(var1);
               var8 = this.p$;
               long var3 = this.$delay;
               this.L$0 = var8;
               this.label = 1;
               if (DelayKt.delay(var3, this) == var6) {
                  return var6;
               }
            }

            CoroutineContext var9 = (CoroutineContext)Dispatchers.getMain();
            Function2 var7 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
               int label;
               private CoroutineScope p$;
               final <undefinedtype> this$0;

               {
                  this.this$0 = var1;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  Intrinsics.checkNotNullParameter(var2, "completion");
                  Function2 var3 = new <anonymous constructor>(this.this$0, var2);
                  var3.p$ = (CoroutineScope)var1;
                  return var3;
               }

               public final Object invoke(Object var1, Object var2) {
                  return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     this.this$0.$block.invoke();
                     return Unit.INSTANCE;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            });
            this.L$0 = var8;
            this.label = 2;
            if (BuildersKt.withContext(var9, var7, this) == var6) {
               return var6;
            } else {
               return Unit.INSTANCE;
            }
         }
      }), 2, (Object)null);
   }

   public final void executeMultiBlock(Integer var1, boolean var2, boolean var3, Function0<Unit> var4, List<Function1<Continuation<? super Result<? extends Object>>, Object>> var5) {
      Intrinsics.checkNotNullParameter(var5, "block");
      this.job = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var2, var3, var1, var5, var4, (Continuation)null) {
         final List $block;
         final Function0 $done;
         final boolean $isShowLoading;
         final Integer $loadingStr;
         final boolean $showLoadingByDialog;
         Object L$0;
         Object L$1;
         Object L$2;
         Object L$3;
         Object L$4;
         Object L$5;
         int label;
         private CoroutineScope p$;
         final BaseViewModel this$0;

         {
            this.this$0 = var1;
            this.$showLoadingByDialog = var2;
            this.$isShowLoading = var3;
            this.$loadingStr = var4;
            this.$block = var5;
            this.$done = var6;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Intrinsics.checkNotNullParameter(var2, "completion");
            Function2 var3 = new <anonymous constructor>(this.this$0, this.$showLoadingByDialog, this.$isShowLoading, this.$loadingStr, this.$block, this.$done, var2);
            var3.p$ = (CoroutineScope)var1;
            return var3;
         }

         public final Object invoke(Object var1, Object var2) {
            return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            List var4;
            Iterator var5;
            Iterable var9;
            CoroutineScope var13;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               Deferred var3 = (Deferred)this.L$5;
               var5 = (Iterator)this.L$3;
               Iterable var6 = (Iterable)this.L$2;
               var4 = (List)this.L$1;
               var13 = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure(var1);
               var9 = var6;
            } else {
               ResultKt.throwOnFailure(var1);
               var13 = this.p$;
               if (!NetworkUtilsKt.isNetConnected() && this.$showLoadingByDialog) {
                  this.this$0.setLiveData("state_livedata_key", new Result.NoNet(this.$showLoadingByDialog));
                  return Unit.INSTANCE;
               }

               if (this.$isShowLoading) {
                  this.this$0.setLiveData("state_livedata_key", new Result.Loading(this.$loadingStr, this.$showLoadingByDialog));
               }

               var4 = (List)(new ArrayList());
               Iterator var10 = ((Iterable)this.$block).iterator();

               while(var10.hasNext()) {
                  var4.add(BuildersKt.async$default(var13, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Result<? extends Object>>, Object>((Function1)var10.next(), (Continuation)null) {
                     final Function1 $it;
                     Object L$0;
                     int label;
                     private CoroutineScope p$;

                     {
                        this.$it = var1;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        Intrinsics.checkNotNullParameter(var2, "completion");
                        Function2 var3 = new <anonymous constructor>(this.$it, var2);
                        var3.p$ = (CoroutineScope)var1;
                        return var3;
                     }

                     public final Object invoke(Object var1, Object var2) {
                        return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int var2 = this.label;
                        if (var2 != 0) {
                           if (var2 != 1) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           CoroutineScope var3 = (CoroutineScope)this.L$0;
                           ResultKt.throwOnFailure(var1);
                        } else {
                           ResultKt.throwOnFailure(var1);
                           CoroutineScope var5 = this.p$;
                           Function1 var6 = this.$it;
                           this.L$0 = var5;
                           this.label = 1;
                           Object var7 = var6.invoke(this);
                           var1 = var7;
                           if (var7 == var4) {
                              return var4;
                           }
                        }

                        return var1;
                     }
                  }), 3, (Object)null));
               }

               var9 = (Iterable)var4;
               var5 = var9.iterator();
            }

            while(true) {
               if (!var5.hasNext()) {
                  BaseViewModel var11 = this.this$0;
                  Result.Success var15 = new Result.Success((Object)null, (String)null, 3, (DefaultConstructorMarker)null);
                  var15.setDismissLoading(true);
                  Unit var16 = Unit.INSTANCE;
                  var11.setLiveData("state_livedata_key", var15);
                  Function0 var12 = this.$done;
                  if (var12 != null) {
                     Unit var14 = (Unit)var12.invoke();
                  }
                  break;
               }

               Object var8 = var5.next();
               Deferred var17 = (Deferred)var8;
               this.L$0 = var13;
               this.L$1 = var4;
               this.L$2 = var9;
               this.L$3 = var5;
               this.L$4 = var8;
               this.L$5 = var17;
               this.label = 1;
               if (var17.await(this) == var7) {
                  return var7;
               }
            }

            return Unit.INSTANCE;
         }
      }), 3, (Object)null);
   }

   public final Job getJob() {
      return this.job;
   }

   public final RequestBody getJsonParams(String var1) {
      Intrinsics.checkNotNullParameter(var1, "jsonParams");
      return RequestBody.Companion.create(var1, MediaType.Companion.parse("application/json; charset=utf-8"));
   }

   // $FF: synthetic method
   public final <T> MutableLiveData<T> getLiveData(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      if (this.getMData().get(var1) != null) {
         this.getMData().remove(var1);
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)this.getMData()).put(var1, var2);
      return var2;
   }

   public final HashMap<String, MutableLiveData<Object>> getMData() {
      return this.mData;
   }

   protected void onCleared() {
      super.onCleared();
      this.mData.clear();
      CoroutineScopeKt.cancel$default(ViewModelKt.getViewModelScope(this), (CancellationException)null, 1, (Object)null);
   }

   public final void removeLiveData(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      if (this.mData.get(var1) != null) {
         this.mData.remove(var1);
      }

   }

   public final void setJob(Job var1) {
      this.job = var1;
   }

   public final void setLiveData(String var1, Object var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      Intrinsics.checkNotNullParameter(var2, "data");
      Looper var3;
      if (this.mData.get(var1) != null) {
         var3 = Looper.getMainLooper();
         Intrinsics.checkNotNullExpressionValue(var3, "Looper.getMainLooper()");
         MutableLiveData var4;
         if (var3.getThread() == Thread.currentThread()) {
            var4 = (MutableLiveData)this.mData.get(var1);
            if (var4 != null) {
               var4.setValue(var2);
            }
         } else {
            var4 = (MutableLiveData)this.mData.get(var1);
            if (var4 != null) {
               var4.postValue(var2);
            }
         }
      } else {
         var3 = Looper.getMainLooper();
         Intrinsics.checkNotNullExpressionValue(var3, "Looper.getMainLooper()");
         if (var3.getThread() == Thread.currentThread()) {
            ((Map)this.mData).put(var1, new MutableLiveData(var2));
         } else {
            ArchTaskExecutor.getInstance().postToMainThread((Runnable)(new Runnable(this, var1, var2) {
               final Object $data;
               final String $key;
               final BaseViewModel this$0;

               {
                  this.this$0 = var1;
                  this.$key = var2;
                  this.$data = var3;
               }

               public final void run() {
                  ((Map)this.this$0.getMData()).put(this.$key, new MutableLiveData(this.$data));
               }
            }));
         }
      }

   }

   // $FF: synthetic method
   public final <T> void setResult(Result<? extends T> var1, String var2, Integer var3, Integer var4, boolean var5, Function1<? super Result.Success<T>, Unit> var6, Function1<? super Result.Error<T>, Unit> var7) {
      Intrinsics.checkNotNullParameter(var1, "data");
      if (var1 instanceof Result.NoData) {
         Result.NoData var8 = (Result.NoData)var1;
         var8.setDrawable(var4);
         var8.setText(var3);
      }

      if (var5) {
         if (var1 instanceof Result.Success) {
            ((Result.Success)var1).setDismissLoading(true);
         }

         Unit var13 = Unit.INSTANCE;
         this.setLiveData("state_livedata_key", var1);
      }

      Unit var11;
      if (var1 instanceof Result.Success) {
         Unit var12;
         Result.Success var14;
         label59: {
            var14 = (Result.Success)var1;
            Object var15 = var14.getData();
            if (var15 != null) {
               if (var2 != null) {
                  this.setLiveData(var2, var15);
               }

               if (var15 != null) {
                  break label59;
               }
            }

            BaseViewModel var16 = (BaseViewModel)this;
            if (var2 != null) {
               try {
                  Intrinsics.reifiedOperationMarker(4, "T");
                  if (Intrinsics.areEqual(Object.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var17 = new ArrayList();
                     this.setLiveData(var2, (List)var17);
                  } else {
                     L.d("data null 反射创建对象");
                     Intrinsics.reifiedOperationMarker(4, "T");
                     Constructor var18 = Object.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var18, "declaredConstructor");
                     var18.setAccessible(true);
                     var15 = var18.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var15, "declaredConstructor.newInstance()");
                     this.setLiveData(var2, var15);
                  }
               } catch (Exception var9) {
                  L.d("data null 抛异常");
                  Result.Error var10 = new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null);
                  this.setLiveData("state_livedata_key", var10);
                  if (var7 != null) {
                     var11 = (Unit)var7.invoke(var10);
                  }

                  L.e("=============================解析");
                  return;
               }

               var12 = Unit.INSTANCE;
            }
         }

         if (var6 != null) {
            var14.setDismissLoading(true);
            var12 = Unit.INSTANCE;
            var11 = (Unit)var6.invoke(var1);
         }
      } else if (var1 instanceof Result.Error) {
         if (var7 != null) {
            var11 = (Unit)var7.invoke(var1);
         }
      } else if (var1 instanceof Result.NoNet && var7 != null) {
         var11 = (Unit)var7.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
      }

   }

   // $FF: synthetic method
   public final <T> void setResult(Result<? extends T> var1, String var2, Integer var3, Integer var4, boolean var5, boolean var6, Function1<? super Result.Success<T>, Unit> var7, Function1<? super Result.Error<T>, Unit> var8) {
      Intrinsics.checkNotNullParameter(var1, "data");
      if (var1 instanceof Result.NoData) {
         Result.NoData var9 = (Result.NoData)var1;
         var9.setDrawable(var4);
         var9.setText(var3);
      }

      if (var5) {
         if (var1 instanceof Result.Success) {
            ((Result.Success)var1).setDismissLoading(var6);
         }

         Unit var14 = Unit.INSTANCE;
         this.setLiveData("state_livedata_key", var1);
      }

      Unit var12;
      if (var1 instanceof Result.Success) {
         Unit var13;
         Result.Success var15;
         label59: {
            var15 = (Result.Success)var1;
            Object var16 = var15.getData();
            if (var16 != null) {
               if (var2 != null) {
                  this.setLiveData(var2, var16);
               }

               if (var16 != null) {
                  break label59;
               }
            }

            BaseViewModel var17 = (BaseViewModel)this;
            if (var2 != null) {
               try {
                  Intrinsics.reifiedOperationMarker(4, "T");
                  if (Intrinsics.areEqual(Object.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var18 = new ArrayList();
                     this.setLiveData(var2, (List)var18);
                  } else {
                     L.d("data null 反射创建对象");
                     Intrinsics.reifiedOperationMarker(4, "T");
                     Constructor var19 = Object.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var19, "declaredConstructor");
                     var19.setAccessible(true);
                     var16 = var19.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var16, "declaredConstructor.newInstance()");
                     this.setLiveData(var2, var16);
                  }
               } catch (Exception var10) {
                  L.d("data null 抛异常");
                  Result.Error var11 = new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null);
                  this.setLiveData("state_livedata_key", var11);
                  if (var8 != null) {
                     var12 = (Unit)var8.invoke(var11);
                  }

                  L.e("=============================解析");
                  return;
               }

               var13 = Unit.INSTANCE;
            }
         }

         if (var7 != null) {
            var15.setDismissLoading(var6);
            var13 = Unit.INSTANCE;
            var12 = (Unit)var7.invoke(var1);
         }
      } else if (var1 instanceof Result.Error) {
         if (var8 != null) {
            var12 = (Unit)var8.invoke(var1);
         }
      } else if (var1 instanceof Result.NoNet && var8 != null) {
         var12 = (Unit)var8.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
      }

   }

   // $FF: synthetic method
   public final <T> void setResult(Result<? extends T> var1, String var2, Integer var3, Integer var4, boolean var5, boolean var6, Function1<? super Result.Success<T>, Unit> var7, Function1<? super Result.Error<T>, Unit> var8, Function1<? super Result.NoData, Unit> var9) {
      Intrinsics.checkNotNullParameter(var1, "data");
      Unit var15;
      if (var1 instanceof Result.NoData) {
         Result.NoData var10 = (Result.NoData)var1;
         var10.setDrawable(var4);
         var10.setText(var3);
         if (var9 != null) {
            var15 = (Unit)var9.invoke(var1);
         }
      }

      if (var5) {
         if (var1 instanceof Result.Success) {
            ((Result.Success)var1).setDismissLoading(var6);
         }

         var15 = Unit.INSTANCE;
         this.setLiveData("state_livedata_key", var1);
      }

      Unit var13;
      if (var1 instanceof Result.Success) {
         Unit var14;
         Result.Success var16;
         label60: {
            var16 = (Result.Success)var1;
            Object var17 = var16.getData();
            if (var17 != null) {
               if (var2 != null) {
                  this.setLiveData(var2, var17);
               }

               if (var17 != null) {
                  break label60;
               }
            }

            BaseViewModel var18 = (BaseViewModel)this;
            if (var2 != null) {
               try {
                  Intrinsics.reifiedOperationMarker(4, "T");
                  if (Intrinsics.areEqual(Object.class, List.class)) {
                     L.d("data 集合 null 创建空数组");
                     ArrayList var19 = new ArrayList();
                     this.setLiveData(var2, (List)var19);
                  } else {
                     L.d("data null 反射创建对象");
                     Intrinsics.reifiedOperationMarker(4, "T");
                     Constructor var20 = Object.class.getDeclaredConstructor();
                     Intrinsics.checkNotNullExpressionValue(var20, "declaredConstructor");
                     var20.setAccessible(true);
                     var17 = var20.newInstance();
                     Intrinsics.checkNotNullExpressionValue(var17, "declaredConstructor.newInstance()");
                     this.setLiveData(var2, var17);
                  }
               } catch (Exception var11) {
                  L.d("data null 抛异常");
                  Result.Error var12 = new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null);
                  this.setLiveData("state_livedata_key", var12);
                  if (var8 != null) {
                     var13 = (Unit)var8.invoke(var12);
                  }

                  L.e("=============================解析");
                  return;
               }

               var14 = Unit.INSTANCE;
            }
         }

         if (var7 != null) {
            var16.setDismissLoading(var6);
            var14 = Unit.INSTANCE;
            var13 = (Unit)var7.invoke(var1);
         }
      } else if (var1 instanceof Result.Error) {
         if (var8 != null) {
            var13 = (Unit)var8.invoke(var1);
         }
      } else if (var1 instanceof Result.NoNet && var8 != null) {
         var13 = (Unit)var8.invoke(new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null));
      }

   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"},
      d2 = {"Lcom/tpln/mvvm/viewmodel/BaseViewModel$Companion;", "", "()V", "STATE_KEY", "", "mvvm_release"},
      k = 1,
      mv = {1, 4, 0}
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
