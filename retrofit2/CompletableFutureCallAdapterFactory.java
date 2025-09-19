package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;

final class CompletableFutureCallAdapterFactory extends CallAdapter.Factory {
   static final CallAdapter.Factory INSTANCE = new CompletableFutureCallAdapterFactory();

   @Nullable
   public CallAdapter<?, ?> get(Type var1, Annotation[] var2, Retrofit var3) {
      if (getRawType(var1) != CompletableFuture.class) {
         return null;
      } else if (var1 instanceof ParameterizedType) {
         var1 = getParameterUpperBound(0, (ParameterizedType)var1);
         if (getRawType(var1) != Response.class) {
            return new BodyCallAdapter(var1);
         } else if (var1 instanceof ParameterizedType) {
            return new ResponseCallAdapter(getParameterUpperBound(0, (ParameterizedType)var1));
         } else {
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
         }
      } else {
         throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
      }
   }

   private static final class BodyCallAdapter<R> implements CallAdapter<R, CompletableFuture<R>> {
      private final Type responseType;

      BodyCallAdapter(Type var1) {
         this.responseType = var1;
      }

      public CompletableFuture<R> adapt(Call<R> var1) {
         CompletableFuture var2 = new CompletableFuture<R>(this, var1) {
            final BodyCallAdapter this$0;
            final Call val$call;

            {
               this.this$0 = var1;
               this.val$call = var2;
            }

            public boolean cancel(boolean var1) {
               if (var1) {
                  this.val$call.cancel();
               }

               return super.cancel(var1);
            }
         };
         var1.enqueue(new Callback<R>(this, var2) {
            final BodyCallAdapter this$0;
            final CompletableFuture val$future;

            {
               this.this$0 = var1;
               this.val$future = var2;
            }

            public void onFailure(Call<R> var1, Throwable var2) {
               this.val$future.completeExceptionally(var2);
            }

            public void onResponse(Call<R> var1, Response<R> var2) {
               if (var2.isSuccessful()) {
                  this.val$future.complete(var2.body());
               } else {
                  this.val$future.completeExceptionally(new HttpException(var2));
               }

            }
         });
         return var2;
      }

      public Type responseType() {
         return this.responseType;
      }
   }

   private static final class ResponseCallAdapter<R> implements CallAdapter<R, CompletableFuture<Response<R>>> {
      private final Type responseType;

      ResponseCallAdapter(Type var1) {
         this.responseType = var1;
      }

      public CompletableFuture<Response<R>> adapt(Call<R> var1) {
         CompletableFuture var2 = new CompletableFuture<Response<R>>(this, var1) {
            final ResponseCallAdapter this$0;
            final Call val$call;

            {
               this.this$0 = var1;
               this.val$call = var2;
            }

            public boolean cancel(boolean var1) {
               if (var1) {
                  this.val$call.cancel();
               }

               return super.cancel(var1);
            }
         };
         var1.enqueue(new Callback<R>(this, var2) {
            final ResponseCallAdapter this$0;
            final CompletableFuture val$future;

            {
               this.this$0 = var1;
               this.val$future = var2;
            }

            public void onFailure(Call<R> var1, Throwable var2) {
               this.val$future.completeExceptionally(var2);
            }

            public void onResponse(Call<R> var1, Response<R> var2) {
               this.val$future.complete(var2);
            }
         });
         return var2;
      }

      public Type responseType() {
         return this.responseType;
      }
   }
}
