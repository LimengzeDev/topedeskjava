package com.tpln.mvvm.viewmodel;

import com.tpln.core.utils.L;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.mvvm.bean.PageState;
import com.tpln.network.entity.Result;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.RequestBody;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 .*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001.B\u0005¢\u0006\u0002\u0010\u0004J9\u0010\u0014\u001a\u00020\u00152,\b\u0002\u0010\u0016\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00180\u0017\"\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0018¢\u0006\u0002\u0010\u0019J)\u0010\u001a\u001a\u00020\u00152\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\tH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\tH&J\u0006\u0010\u001f\u001a\u00020\u0015J\u0006\u0010 \u001a\u00020\u0015J\u0006\u0010!\u001a\u00020\u0015J)\u0010\"\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010#2\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010&J!\u0010'\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010#2\u0006\u0010(\u001a\u00020)H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010*J)\u0010+\u001a\u00020\u00152\b\b\u0001\u0010,\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010-R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006/"},
   d2 = {"Lcom/tpln/mvvm/viewmodel/PageViewModel;", "T", "", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "()V", "otherParams", "", "", "pageIndex", "", "getPageIndex", "()I", "setPageIndex", "(I)V", "pageState", "Lcom/tpln/mvvm/bean/PageState;", "getPageState", "()Lcom/tpln/mvvm/bean/PageState;", "setPageState", "(Lcom/tpln/mvvm/bean/PageState;)V", "addParams", "", "pair", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)V", "checkPostGet", "emptyText", "emptyImage", "(Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPageSize", "inCreaseIndex", "loadMore", "refresh", "remoteApiByGet", "Lcom/tpln/network/entity/Result;", "pageNo", "pageSize", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remoteApiByPost", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startLoad", "showLoading", "(ILjava/lang/Integer;Ljava/lang/Integer;)V", "Companion", "mvvm_release"},
   k = 1,
   mv = {1, 4, 0}
)
public abstract class PageViewModel<T> extends BaseViewModel {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String page_key = "page_key";
   private Map<String, ? extends Object> otherParams;
   private int pageIndex = 1;
   private PageState pageState;

   public PageViewModel() {
      this.pageState = (PageState)PageState.Start.INSTANCE;
      this.otherParams = (Map)(new HashMap());
   }

   // $FF: synthetic method
   public static void addParams$default(PageViewModel var0, Pair[] var1, int var2, Object var3) {
      if (var3 == null) {
         if ((var2 & 1) != 0) {
            var1 = new Pair[0];
         }

         var0.addParams(var1);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addParams");
      }
   }

   // $FF: synthetic method
   static Object checkPostGet$default(PageViewModel var0, Integer var1, Integer var2, Continuation var3, int var4, Object var5) {
      if (var5 == null) {
         if ((var4 & 1) != 0) {
            var1 = (Integer)null;
            var1 = null;
         }

         if ((var4 & 2) != 0) {
            var2 = (Integer)null;
            var2 = null;
         }

         return var0.checkPostGet(var1, var2, var3);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkPostGet");
      }
   }

   // $FF: synthetic method
   static Object remoteApiByGet$suspendImpl(PageViewModel var0, int var1, int var2, Continuation var3) {
      return null;
   }

   // $FF: synthetic method
   static Object remoteApiByPost$suspendImpl(PageViewModel var0, RequestBody var1, Continuation var2) {
      return null;
   }

   public final void addParams(Pair<String, ? extends Object>... var1) {
      Intrinsics.checkNotNullParameter(var1, "pair");
      this.otherParams = MapsKt.toMap(var1);
   }

   // $FF: synthetic method
   final Object checkPostGet(Integer var1, Integer var2, Continuation<? super Unit> var3) {
      Object var6;
      label55: {
         if (var3 instanceof <undefinedtype>) {
            var6 = (<undefinedtype>)var3;
            if ((((<undefinedtype>)var6).label & Integer.MIN_VALUE) != 0) {
               ((<undefinedtype>)var6).label += Integer.MIN_VALUE;
               break label55;
            }
         }

         var6 = new ContinuationImpl(this, var3) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            Object result;
            final PageViewModel this$0;

            {
               this.this$0 = var1;
            }

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.checkPostGet((Integer)null, (Integer)null, this);
            }
         };
      }

      Object var7;
      PageViewModel var13;
      label58: {
         var7 = ((<undefinedtype>)var6).result;
         Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var4 = ((<undefinedtype>)var6).label;
         Object var8;
         PageViewModel var10;
         Integer var12;
         if (var4 != 0) {
            if (var4 != 1) {
               if (var4 != 2) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var13 = (PageViewModel)((<undefinedtype>)var6).L$4;
               Result var11 = (Result)((<undefinedtype>)var6).L$3;
               var2 = (Integer)((<undefinedtype>)var6).L$2;
               var1 = (Integer)((<undefinedtype>)var6).L$1;
               PageViewModel var16 = (PageViewModel)((<undefinedtype>)var6).L$0;
               ResultKt.throwOnFailure(var7);
               break label58;
            }

            var2 = (Integer)((<undefinedtype>)var6).L$2;
            var12 = (Integer)((<undefinedtype>)var6).L$1;
            var10 = (PageViewModel)((<undefinedtype>)var6).L$0;
            ResultKt.throwOnFailure(var7);
            var8 = var7;
         } else {
            ResultKt.throwOnFailure(var7);
            L.dl("tp-mvvm", "checkPostGet 发起请求");
            RequestBody var14 = this.getJsonParams(JsonUtil.INSTANCE.toJson(MapsKt.plus(MapsKt.mapOf(new Pair[]{TuplesKt.to("pageNo", Boxing.boxInt(this.pageIndex)), TuplesKt.to("pageSize", Boxing.boxInt(this.getPageSize()))}), this.otherParams)));
            ((<undefinedtype>)var6).L$0 = this;
            ((<undefinedtype>)var6).L$1 = var1;
            ((<undefinedtype>)var6).L$2 = var2;
            ((<undefinedtype>)var6).label = 1;
            var8 = this.remoteApiByPost(var14, (Continuation)var6);
            if (var8 == var9) {
               return var9;
            }

            var12 = var1;
            var10 = this;
         }

         Result var17 = (Result)var8;
         L.dl("tp-mvvm", "checkPostGet 接受数据");
         if (var17 != null) {
            if (var17 instanceof Result.NoData) {
               Result.NoData var21 = (Result.NoData)var17;
               var21.setDrawable(var2);
               var21.setText(var12);
            }

            var10.setLiveData("page_key", var17);
            if (var17 != null) {
               return Unit.INSTANCE;
            }
         }

         PageViewModel var22 = (PageViewModel)var10;
         var4 = var10.pageIndex;
         int var5 = var10.getPageSize();
         ((<undefinedtype>)var6).L$0 = var10;
         ((<undefinedtype>)var6).L$1 = var12;
         ((<undefinedtype>)var6).L$2 = var2;
         ((<undefinedtype>)var6).L$3 = var17;
         ((<undefinedtype>)var6).L$4 = var10;
         ((<undefinedtype>)var6).label = 2;
         var7 = var10.remoteApiByGet(var4, var5, (Continuation)var6);
         if (var7 == var9) {
            return var9;
         }

         Integer var18 = var12;
         var13 = var10;
         var1 = var18;
      }

      Result var19 = (Result)var7;
      if (var19 != null) {
         if (var19 instanceof Result.NoData) {
            Result.NoData var20 = (Result.NoData)var19;
            var20.setDrawable(var2);
            var20.setText(var1);
         }

         var13.setLiveData("page_key", var19);
         Unit var15 = Unit.INSTANCE;
      }

      return Unit.INSTANCE;
   }

   public final int getPageIndex() {
      return this.pageIndex;
   }

   public abstract int getPageSize();

   public final PageState getPageState() {
      return this.pageState;
   }

   public final void inCreaseIndex() {
      ++this.pageIndex;
   }

   public final void loadMore() {
      this.pageState = (PageState)PageState.LoadMore.INSTANCE;
      if (this.pageIndex == 1) {
         this.pageState = (PageState)PageState.Start.INSTANCE;
      }

      BaseViewModel.execute$default(this, (Integer)null, false, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         Object L$1;
         int label;
         private CoroutineScope p$;
         private RequestBody p$0;
         final PageViewModel this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            Intrinsics.checkNotNullParameter(var1, "$this$create");
            Intrinsics.checkNotNullParameter(var2, "it");
            Intrinsics.checkNotNullParameter(var3, "continuation");
            Function3 var4 = new <anonymous constructor>(this.this$0, var3);
            var4.p$ = var1;
            var4.p$0 = var2;
            return var4;
         }

         public final Object invoke(Object var1, Object var2, Object var3) {
            return ((<undefinedtype>)this.create((CoroutineScope)var1, (RequestBody)var2, (Continuation)var3)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               RequestBody var7 = (RequestBody)this.L$1;
               CoroutineScope var8 = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               CoroutineScope var4 = this.p$;
               RequestBody var5 = this.p$0;
               PageViewModel var6 = this.this$0;
               this.L$0 = var4;
               this.L$1 = var5;
               this.label = 1;
               if (PageViewModel.checkPostGet$default(var6, (Integer)null, (Integer)null, this, 3, (Object)null) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }), 11, (Object)null);
   }

   public final void refresh() {
      this.pageState = (PageState)PageState.Refresh.INSTANCE;
      this.pageIndex = 1;
      BaseViewModel.execute$default(this, (Integer)null, false, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         Object L$1;
         int label;
         private CoroutineScope p$;
         private RequestBody p$0;
         final PageViewModel this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            Intrinsics.checkNotNullParameter(var1, "$this$create");
            Intrinsics.checkNotNullParameter(var2, "it");
            Intrinsics.checkNotNullParameter(var3, "continuation");
            Function3 var4 = new <anonymous constructor>(this.this$0, var3);
            var4.p$ = var1;
            var4.p$0 = var2;
            return var4;
         }

         public final Object invoke(Object var1, Object var2, Object var3) {
            return ((<undefinedtype>)this.create((CoroutineScope)var1, (RequestBody)var2, (Continuation)var3)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               RequestBody var7 = (RequestBody)this.L$1;
               CoroutineScope var8 = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               CoroutineScope var5 = this.p$;
               RequestBody var4 = this.p$0;
               PageViewModel var6 = this.this$0;
               this.L$0 = var5;
               this.L$1 = var4;
               this.label = 1;
               if (PageViewModel.checkPostGet$default(var6, (Integer)null, (Integer)null, this, 3, (Object)null) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }), 11, (Object)null);
   }

   public Object remoteApiByGet(int var1, int var2, Continuation<? super Result<? extends T>> var3) {
      return remoteApiByGet$suspendImpl(this, var1, var2, var3);
   }

   public Object remoteApiByPost(RequestBody var1, Continuation<? super Result<? extends T>> var2) {
      return remoteApiByPost$suspendImpl(this, var1, var2);
   }

   public final void setPageIndex(int var1) {
      this.pageIndex = var1;
   }

   public final void setPageState(PageState var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.pageState = var1;
   }

   public final void startLoad(int var1, Integer var2, Integer var3) {
      this.pageState = (PageState)PageState.Start.INSTANCE;
      BaseViewModel.execute$default(this, var1, false, false, (Object)null, (Function3)(new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var2, var3, (Continuation)null) {
         final Integer $emptyImage;
         final Integer $emptyText;
         Object L$0;
         Object L$1;
         int label;
         private CoroutineScope p$;
         private RequestBody p$0;
         final PageViewModel this$0;

         {
            this.this$0 = var1;
            this.$emptyText = var2;
            this.$emptyImage = var3;
         }

         public final Continuation<Unit> create(CoroutineScope var1, RequestBody var2, Continuation<? super Unit> var3) {
            Intrinsics.checkNotNullParameter(var1, "$this$create");
            Intrinsics.checkNotNullParameter(var2, "it");
            Intrinsics.checkNotNullParameter(var3, "continuation");
            Function3 var4 = new <anonymous constructor>(this.this$0, this.$emptyText, this.$emptyImage, var3);
            var4.p$ = var1;
            var4.p$0 = var2;
            return var4;
         }

         public final Object invoke(Object var1, Object var2, Object var3) {
            return ((<undefinedtype>)this.create((CoroutineScope)var1, (RequestBody)var2, (Continuation)var3)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               RequestBody var9 = (RequestBody)this.L$1;
               CoroutineScope var10 = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               CoroutineScope var8 = this.p$;
               RequestBody var7 = this.p$0;
               PageViewModel var6 = this.this$0;
               Integer var5 = this.$emptyText;
               Integer var4 = this.$emptyImage;
               this.L$0 = var8;
               this.L$1 = var7;
               this.label = 1;
               if (var6.checkPostGet(var5, var4, this) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }), 14, (Object)null);
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"},
      d2 = {"Lcom/tpln/mvvm/viewmodel/PageViewModel$Companion;", "", "()V", "page_key", "", "mvvm_release"},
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
