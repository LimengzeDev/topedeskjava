package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.Request;

final class DefaultCallAdapterFactory extends CallAdapter.Factory {
   @Nullable
   private final Executor callbackExecutor;

   DefaultCallAdapterFactory(@Nullable Executor var1) {
      this.callbackExecutor = var1;
   }

   @Nullable
   public CallAdapter<?, ?> get(Type var1, Annotation[] var2, Retrofit var3) {
      Class var4 = getRawType(var1);
      var3 = null;
      if (var4 != Call.class) {
         return null;
      } else if (var1 instanceof ParameterizedType) {
         Type var6 = Utils.getParameterUpperBound(0, (ParameterizedType)var1);
         Executor var5;
         if (Utils.isAnnotationPresent(var2, SkipCallbackExecutor.class)) {
            var5 = var3;
         } else {
            var5 = this.callbackExecutor;
         }

         return new CallAdapter<Object, Call<?>>(this, var6, var5) {
            final DefaultCallAdapterFactory this$0;
            final Executor val$executor;
            final Type val$responseType;

            {
               this.this$0 = var1;
               this.val$responseType = var2;
               this.val$executor = var3;
            }

            public Call<Object> adapt(Call<Object> var1) {
               Executor var2 = this.val$executor;
               if (var2 != null) {
                  var1 = new ExecutorCallbackCall(var2, (Call)var1);
               }

               return (Call)var1;
            }

            public Type responseType() {
               return this.val$responseType;
            }
         };
      } else {
         throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
      }
   }

   static final class ExecutorCallbackCall<T> implements Call<T> {
      final Executor callbackExecutor;
      final Call<T> delegate;

      ExecutorCallbackCall(Executor var1, Call<T> var2) {
         this.callbackExecutor = var1;
         this.delegate = var2;
      }

      public void cancel() {
         this.delegate.cancel();
      }

      public Call<T> clone() {
         return new ExecutorCallbackCall(this.callbackExecutor, this.delegate.clone());
      }

      public void enqueue(Callback<T> var1) {
         Utils.checkNotNull(var1, "callback == null");
         this.delegate.enqueue(new Callback<T>(this, var1) {
            final ExecutorCallbackCall this$0;
            final Callback val$callback;

            {
               this.this$0 = var1;
               this.val$callback = var2;
            }

            public void onFailure(Call<T> var1, Throwable var2) {
               this.this$0.callbackExecutor.execute(new Runnable(this, var2) {
                  final <undefinedtype> this$1;
                  final Throwable val$t;

                  {
                     this.this$1 = var1;
                     this.val$t = var2;
                  }

                  public void run() {
                     this.this$1.val$callback.onFailure(this.this$1.this$0, this.val$t);
                  }
               });
            }

            public void onResponse(Call<T> var1, Response<T> var2) {
               this.this$0.callbackExecutor.execute(new Runnable(this, var2) {
                  final <undefinedtype> this$1;
                  final Response val$response;

                  {
                     this.this$1 = var1;
                     this.val$response = var2;
                  }

                  public void run() {
                     if (this.this$1.this$0.delegate.isCanceled()) {
                        this.this$1.val$callback.onFailure(this.this$1.this$0, new IOException("Canceled"));
                     } else {
                        this.this$1.val$callback.onResponse(this.this$1.this$0, this.val$response);
                     }

                  }
               });
            }
         });
      }

      public Response<T> execute() throws IOException {
         return this.delegate.execute();
      }

      public boolean isCanceled() {
         return this.delegate.isCanceled();
      }

      public boolean isExecuted() {
         return this.delegate.isExecuted();
      }

      public Request request() {
         return this.delegate.request();
      }
   }
}
