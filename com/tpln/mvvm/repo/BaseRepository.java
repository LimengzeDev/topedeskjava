package com.tpln.mvvm.repo;

import com.tpln.network.entity.Result;
import com.tpln.network.retrofit.RetrofitToolFactory;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.HttpException;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J(\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000eH\u0016JE\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0010\"\b\b\u0001\u0010\u0001*\u00020\u00022\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00100\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J;\u0010\u0015\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0001\u0010\u0001*\u00020\u00022\u001c\u0010\u0011\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0014R\u001b\u0010\u0006\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"},
   d2 = {"Lcom/tpln/mvvm/repo/BaseRepository;", "T", "", "clz", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "api", "getApi", "()Ljava/lang/Object;", "api$delegate", "Lkotlin/Lazy;", "provideHeaders", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "safeApiCall", "Lcom/tpln/network/entity/Result;", "call", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "safeApiCallSpecial", "mvvm_release"},
   k = 1,
   mv = {1, 4, 0}
)
public class BaseRepository<T> {
   private final Lazy api$delegate;
   private final Class<T> clz;

   public BaseRepository(Class<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "clz");
      super();
      this.clz = var1;
      this.api$delegate = LazyKt.lazy((Function0)(new Function0<T>(this) {
         final BaseRepository this$0;

         {
            this.this$0 = var1;
         }

         public final T invoke() {
            return RetrofitToolFactory.Companion.getInstance(this.this$0.provideHeaders()).getService(this.this$0.clz);
         }
      }));
   }

   public final T getApi() {
      return this.api$delegate.getValue();
   }

   public HashMap<String, String> provideHeaders() {
      return null;
   }

   public final <T> Object safeApiCall(Function1<? super Continuation<? super Result<? extends T>>, ? extends Object> var1, Continuation<? super Result<? extends T>> var2) {
      Object var14;
      label73: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var14 = var4;
               break label73;
            }
         }

         var14 = new ContinuationImpl(this, var2) {
            Object L$0;
            Object L$1;
            int label;
            Object result;
            final BaseRepository this$0;

            {
               this.this$0 = var1;
            }

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.safeApiCall((Function1)null, this);
            }
         };
      }

      Exception var10000;
      Result var17;
      label89: {
         CancellationException var20;
         label65: {
            Object var18 = ((<undefinedtype>)var14).result;
            Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var3 = ((<undefinedtype>)var14).label;
            Object var13;
            boolean var10001;
            if (var3 != 0) {
               if (var3 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var1 = (Function1)((<undefinedtype>)var14).L$1;
               BaseRepository var12 = (BaseRepository)((<undefinedtype>)var14).L$0;

               try {
                  ResultKt.throwOnFailure(var18);
               } catch (CancellationException var10) {
                  var20 = var10;
                  var10001 = false;
                  break label65;
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label89;
               }

               var13 = var18;
            } else {
               ResultKt.throwOnFailure(var18);

               try {
                  ((<undefinedtype>)var14).L$0 = this;
                  ((<undefinedtype>)var14).L$1 = var1;
                  ((<undefinedtype>)var14).label = 1;
                  var14 = var1.invoke(var14);
               } catch (CancellationException var8) {
                  var20 = var8;
                  var10001 = false;
                  break label65;
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label89;
               }

               var13 = var14;
               if (var14 == var5) {
                  return var5;
               }
            }

            try {
               var17 = (Result)var13;
               return var17;
            } catch (CancellationException var6) {
               var20 = var6;
               var10001 = false;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label89;
            }
         }

         CancellationException var19 = var20;
         var19.printStackTrace();
         var17 = (Result)Result.Cancel.INSTANCE;
         return var17;
      }

      Exception var15 = var10000;
      var15.printStackTrace();
      Result.Error var16;
      if (!(var15 instanceof UnknownHostException) && !(var15 instanceof HttpException) && !(var15 instanceof SocketTimeoutException)) {
         var16 = new Result.Error((Throwable)null, var15.getMessage(), (Object)null, -1000L, 5, (DefaultConstructorMarker)null);
      } else {
         var16 = new Result.Error((Throwable)null, (String)null, (Object)null, -1001L, 7, (DefaultConstructorMarker)null);
      }

      var17 = (Result)var16;
      return var17;
   }

   public final <T> Object safeApiCallSpecial(Function1<? super Continuation<? super T>, ? extends Object> var1, Continuation<? super T> var2) {
      Object var10;
      label46: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var10 = var4;
               break label46;
            }
         }

         var10 = new ContinuationImpl(this, var2) {
            Object L$0;
            Object L$1;
            int label;
            Object result;
            final BaseRepository this$0;

            {
               this.this$0 = var1;
            }

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.safeApiCallSpecial((Function1)null, this);
            }
         };
      }

      Object var12 = ((<undefinedtype>)var10).result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var3 = ((<undefinedtype>)var10).label;
      Object var9;
      Exception var10000;
      boolean var10001;
      if (var3 != 0) {
         label60: {
            if (var3 != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            var1 = (Function1)((<undefinedtype>)var10).L$1;
            BaseRepository var8 = (BaseRepository)((<undefinedtype>)var10).L$0;

            try {
               ResultKt.throwOnFailure(var12);
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label60;
            }

            var9 = var12;
            return var9;
         }
      } else {
         label61: {
            ResultKt.throwOnFailure(var12);

            try {
               ((<undefinedtype>)var10).L$0 = this;
               ((<undefinedtype>)var10).L$1 = var1;
               ((<undefinedtype>)var10).label = 1;
               var10 = var1.invoke(var10);
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label61;
            }

            var9 = var10;
            if (var10 == var5) {
               return var5;
            }

            return var9;
         }
      }

      Exception var11 = var10000;
      var11.printStackTrace();
      var9 = null;
      return var9;
   }
}
