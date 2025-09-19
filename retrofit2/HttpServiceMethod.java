package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import kotlin.coroutines.Continuation;
import okhttp3.ResponseBody;

abstract class HttpServiceMethod<ResponseT, ReturnT> extends ServiceMethod<ReturnT> {
   private final okhttp3.Call.Factory callFactory;
   private final RequestFactory requestFactory;
   private final Converter<ResponseBody, ResponseT> responseConverter;

   HttpServiceMethod(RequestFactory var1, okhttp3.Call.Factory var2, Converter<ResponseBody, ResponseT> var3) {
      this.requestFactory = var1;
      this.callFactory = var2;
      this.responseConverter = var3;
   }

   private static <ResponseT, ReturnT> CallAdapter<ResponseT, ReturnT> createCallAdapter(Retrofit var0, Method var1, Type var2, Annotation[] var3) {
      try {
         CallAdapter var5 = var0.callAdapter(var2, var3);
         return var5;
      } catch (RuntimeException var4) {
         throw Utils.methodError(var1, var4, "Unable to create call adapter for %s", var2);
      }
   }

   private static <ResponseT> Converter<ResponseBody, ResponseT> createResponseConverter(Retrofit var0, Method var1, Type var2) {
      Annotation[] var3 = var1.getAnnotations();

      try {
         Converter var5 = var0.responseBodyConverter(var2, var3);
         return var5;
      } catch (RuntimeException var4) {
         throw Utils.methodError(var1, var4, "Unable to create converter for %s", var2);
      }
   }

   static <ResponseT, ReturnT> HttpServiceMethod<ResponseT, ReturnT> parseAnnotations(Retrofit var0, Method var1, RequestFactory var2) {
      boolean var4 = var2.isKotlinSuspendFunction;
      Annotation[] var6 = var1.getAnnotations();
      boolean var3;
      Object var11;
      if (var4) {
         Type[] var5 = var1.getGenericParameterTypes();
         Type var10 = Utils.getParameterLowerBound(0, (ParameterizedType)var5[var5.length - 1]);
         if (Utils.getRawType(var10) == Response.class && var10 instanceof ParameterizedType) {
            var10 = Utils.getParameterUpperBound(0, (ParameterizedType)var10);
            var3 = true;
         } else {
            var3 = false;
         }

         var11 = new Utils.ParameterizedTypeImpl((Type)null, Call.class, new Type[]{var10});
         var6 = SkipCallbackExecutorImpl.ensurePresent(var6);
      } else {
         var11 = var1.getGenericReturnType();
         var3 = false;
      }

      CallAdapter var13 = createCallAdapter(var0, var1, (Type)var11, var6);
      Type var12 = var13.responseType();
      if (var12 != okhttp3.Response.class) {
         if (var12 != Response.class) {
            if (var2.httpMethod.equals("HEAD") && !Void.class.equals(var12)) {
               throw Utils.methodError(var1, "HEAD method must use Void as response type.");
            } else {
               Converter var9 = createResponseConverter(var0, var1, var12);
               okhttp3.Call.Factory var8 = var0.callFactory;
               if (!var4) {
                  return new CallAdapted(var2, var8, var9, var13);
               } else {
                  return (HttpServiceMethod)(var3 ? new SuspendForResponse(var2, var8, var9, var13) : new SuspendForBody(var2, var8, var9, var13, false));
               }
            }
         } else {
            throw Utils.methodError(var1, "Response must include generic type (e.g., Response<String>)");
         }
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append("'");
         var7.append(Utils.getRawType(var12).getName());
         var7.append("' is not a valid response body type. Did you mean ResponseBody?");
         throw Utils.methodError(var1, var7.toString());
      }
   }

   @Nullable
   protected abstract ReturnT adapt(Call<ResponseT> var1, Object[] var2);

   @Nullable
   final ReturnT invoke(Object[] var1) {
      return this.adapt(new OkHttpCall(this.requestFactory, var1, this.callFactory, this.responseConverter), var1);
   }

   static final class CallAdapted<ResponseT, ReturnT> extends HttpServiceMethod<ResponseT, ReturnT> {
      private final CallAdapter<ResponseT, ReturnT> callAdapter;

      CallAdapted(RequestFactory var1, okhttp3.Call.Factory var2, Converter<ResponseBody, ResponseT> var3, CallAdapter<ResponseT, ReturnT> var4) {
         super(var1, var2, var3);
         this.callAdapter = var4;
      }

      protected ReturnT adapt(Call<ResponseT> var1, Object[] var2) {
         return this.callAdapter.adapt(var1);
      }
   }

   static final class SuspendForBody<ResponseT> extends HttpServiceMethod<ResponseT, Object> {
      private final CallAdapter<ResponseT, Call<ResponseT>> callAdapter;
      private final boolean isNullable;

      SuspendForBody(RequestFactory var1, okhttp3.Call.Factory var2, Converter<ResponseBody, ResponseT> var3, CallAdapter<ResponseT, Call<ResponseT>> var4, boolean var5) {
         super(var1, var2, var3);
         this.callAdapter = var4;
         this.isNullable = var5;
      }

      protected Object adapt(Call<ResponseT> var1, Object[] var2) {
         var1 = (Call)this.callAdapter.adapt(var1);
         Continuation var4 = (Continuation)var2[var2.length - 1];
         Object var3;
         if (this.isNullable) {
            var3 = KotlinExtensions.awaitNullable(var1, var4);
         } else {
            var3 = KotlinExtensions.await(var1, var4);
         }

         return var3;
      }
   }

   static final class SuspendForResponse<ResponseT> extends HttpServiceMethod<ResponseT, Object> {
      private final CallAdapter<ResponseT, Call<ResponseT>> callAdapter;

      SuspendForResponse(RequestFactory var1, okhttp3.Call.Factory var2, Converter<ResponseBody, ResponseT> var3, CallAdapter<ResponseT, Call<ResponseT>> var4) {
         super(var1, var2, var3);
         this.callAdapter = var4;
      }

      protected Object adapt(Call<ResponseT> var1, Object[] var2) {
         return KotlinExtensions.awaitResponse((Call)this.callAdapter.adapt(var1), (Continuation)var2[var2.length - 1]);
      }
   }
}
