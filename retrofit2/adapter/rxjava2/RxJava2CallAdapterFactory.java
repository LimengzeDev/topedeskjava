package retrofit2.adapter.rxjava2;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import javax.annotation.Nullable;
import retrofit2.CallAdapter;
import retrofit2.Response;
import retrofit2.Retrofit;

public final class RxJava2CallAdapterFactory extends CallAdapter.Factory {
   private final boolean isAsync;
   @Nullable
   private final Scheduler scheduler;

   private RxJava2CallAdapterFactory(@Nullable Scheduler var1, boolean var2) {
      this.scheduler = var1;
      this.isAsync = var2;
   }

   public static RxJava2CallAdapterFactory create() {
      return new RxJava2CallAdapterFactory((Scheduler)null, false);
   }

   public static RxJava2CallAdapterFactory createAsync() {
      return new RxJava2CallAdapterFactory((Scheduler)null, true);
   }

   public static RxJava2CallAdapterFactory createWithScheduler(Scheduler var0) {
      Objects.requireNonNull(var0, "scheduler == null");
      return new RxJava2CallAdapterFactory(var0, false);
   }

   @Nullable
   public CallAdapter<?, ?> get(Type var1, Annotation[] var2, Retrofit var3) {
      Class var9 = getRawType(var1);
      if (var9 == Completable.class) {
         return new RxJava2CallAdapter(Void.class, this.scheduler, this.isAsync, false, true, false, false, false, true);
      } else {
         boolean var5;
         if (var9 == Flowable.class) {
            var5 = true;
         } else {
            var5 = false;
         }

         boolean var6;
         if (var9 == Single.class) {
            var6 = true;
         } else {
            var6 = false;
         }

         boolean var7;
         if (var9 == Maybe.class) {
            var7 = true;
         } else {
            var7 = false;
         }

         if (var9 != Observable.class && !var5 && !var6 && !var7) {
            return null;
         } else if (!(var1 instanceof ParameterizedType)) {
            String var10;
            if (!var5) {
               if (!var6) {
                  if (var7) {
                     var10 = "Maybe";
                  } else {
                     var10 = "Observable";
                  }
               } else {
                  var10 = "Single";
               }
            } else {
               var10 = "Flowable";
            }

            StringBuilder var11 = new StringBuilder();
            var11.append(var10);
            var11.append(" return type must be parameterized as ");
            var11.append(var10);
            var11.append("<Foo> or ");
            var11.append(var10);
            var11.append("<? extends Foo>");
            throw new IllegalStateException(var11.toString());
         } else {
            var1 = getParameterUpperBound(0, (ParameterizedType)var1);
            var9 = getRawType(var1);
            boolean var4;
            boolean var8;
            if (var9 == Response.class) {
               if (!(var1 instanceof ParameterizedType)) {
                  throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
               }

               var1 = getParameterUpperBound(0, (ParameterizedType)var1);
               var4 = false;
            } else {
               if (var9 != Result.class) {
                  var4 = false;
                  var8 = true;
                  return new RxJava2CallAdapter(var1, this.scheduler, this.isAsync, var4, var8, var5, var6, var7, false);
               }

               if (!(var1 instanceof ParameterizedType)) {
                  throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
               }

               var1 = getParameterUpperBound(0, (ParameterizedType)var1);
               var4 = true;
            }

            var8 = false;
            return new RxJava2CallAdapter(var1, this.scheduler, this.isAsync, var4, var8, var5, var6, var7, false);
         }
      }
   }
}
