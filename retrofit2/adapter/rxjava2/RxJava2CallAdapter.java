package retrofit2.adapter.rxjava2;

import io.reactivex.BackpressureStrategy;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import retrofit2.Call;
import retrofit2.CallAdapter;

final class RxJava2CallAdapter<R> implements CallAdapter<R, Object> {
   private final boolean isAsync;
   private final boolean isBody;
   private final boolean isCompletable;
   private final boolean isFlowable;
   private final boolean isMaybe;
   private final boolean isResult;
   private final boolean isSingle;
   private final Type responseType;
   @Nullable
   private final Scheduler scheduler;

   RxJava2CallAdapter(Type var1, @Nullable Scheduler var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9) {
      this.responseType = var1;
      this.scheduler = var2;
      this.isAsync = var3;
      this.isResult = var4;
      this.isBody = var5;
      this.isFlowable = var6;
      this.isSingle = var7;
      this.isMaybe = var8;
      this.isCompletable = var9;
   }

   public Object adapt(Call<R> var1) {
      Object var2;
      if (this.isAsync) {
         var2 = new CallEnqueueObservable(var1);
      } else {
         var2 = new CallExecuteObservable(var1);
      }

      Object var4;
      if (this.isResult) {
         var4 = new ResultObservable((Observable)var2);
      } else {
         var4 = var2;
         if (this.isBody) {
            var4 = new BodyObservable((Observable)var2);
         }
      }

      Scheduler var3 = this.scheduler;
      var2 = var4;
      if (var3 != null) {
         var2 = ((Observable)var4).subscribeOn(var3);
      }

      if (this.isFlowable) {
         return ((Observable)var2).toFlowable(BackpressureStrategy.LATEST);
      } else if (this.isSingle) {
         return ((Observable)var2).singleOrError();
      } else if (this.isMaybe) {
         return ((Observable)var2).singleElement();
      } else {
         return this.isCompletable ? ((Observable)var2).ignoreElements() : RxJavaPlugins.onAssembly((Observable)var2);
      }
   }

   public Type responseType() {
      return this.responseType;
   }
}
