package retrofit2;

import java.io.IOException;
import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

final class OkHttpCall<T> implements Call<T> {
   private final Object[] args;
   private final okhttp3.Call.Factory callFactory;
   private volatile boolean canceled;
   @Nullable
   private Throwable creationFailure;
   private boolean executed;
   @Nullable
   private okhttp3.Call rawCall;
   private final RequestFactory requestFactory;
   private final Converter<ResponseBody, T> responseConverter;

   OkHttpCall(RequestFactory var1, Object[] var2, okhttp3.Call.Factory var3, Converter<ResponseBody, T> var4) {
      this.requestFactory = var1;
      this.args = var2;
      this.callFactory = var3;
      this.responseConverter = var4;
   }

   private okhttp3.Call createRawCall() throws IOException {
      okhttp3.Call var1 = this.callFactory.newCall(this.requestFactory.create(this.args));
      Objects.requireNonNull(var1, "Call.Factory returned null.");
      return var1;
   }

   public void cancel() {
      // $FF: Couldn't be decompiled
   }

   public OkHttpCall<T> clone() {
      return new OkHttpCall(this.requestFactory, this.args, this.callFactory, this.responseConverter);
   }

   public void enqueue(Callback<T> var1) {
      Utils.checkNotNull(var1, "callback == null");
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label466: {
         okhttp3.Call var4;
         Throwable var5;
         label461: {
            try {
               if (!this.executed) {
                  this.executed = true;
                  var4 = this.rawCall;
                  var5 = this.creationFailure;
                  break label461;
               }
            } catch (Throwable var47) {
               var10000 = var47;
               var10001 = false;
               break label466;
            }

            try {
               IllegalStateException var48 = new IllegalStateException("Already executed.");
               throw var48;
            } catch (Throwable var46) {
               var10000 = var46;
               var10001 = false;
               break label466;
            }
         }

         okhttp3.Call var2 = var4;
         Throwable var3 = var5;
         if (var4 == null) {
            var2 = var4;
            var3 = var5;
            if (var5 == null) {
               label449: {
                  try {
                     var2 = this.createRawCall();
                     this.rawCall = var2;
                  } catch (Throwable var45) {
                     var3 = var45;

                     try {
                        Utils.throwIfFatal(var3);
                        this.creationFailure = var3;
                     } catch (Throwable var44) {
                        var10000 = var44;
                        var10001 = false;
                        break label466;
                     }

                     var2 = var4;
                     break label449;
                  }

                  var3 = var5;
               }
            }
         }

         try {
            ;
         } catch (Throwable var43) {
            var10000 = var43;
            var10001 = false;
            break label466;
         }

         if (var3 != null) {
            var1.onFailure(this, var3);
            return;
         }

         if (this.canceled) {
            var2.cancel();
         }

         var2.enqueue(new okhttp3.Callback(this, var1) {
            final OkHttpCall this$0;
            final Callback val$callback;

            {
               this.this$0 = var1;
               this.val$callback = var2;
            }

            private void callFailure(Throwable var1) {
               try {
                  this.val$callback.onFailure(this.this$0, var1);
               } catch (Throwable var3) {
                  Utils.throwIfFatal(var3);
                  var3.printStackTrace();
                  return;
               }

            }

            public void onFailure(okhttp3.Call var1, IOException var2) {
               this.callFailure(var2);
            }

            public void onResponse(okhttp3.Call var1, okhttp3.Response var2) {
               Response var9;
               try {
                  var9 = this.this$0.parseResponse(var2);
               } catch (Throwable var7) {
                  Utils.throwIfFatal(var7);
                  this.callFailure(var7);
                  return;
               }

               try {
                  this.val$callback.onResponse(this.this$0, var9);
               } catch (Throwable var8) {
                  Utils.throwIfFatal(var8);
                  var8.printStackTrace();
                  return;
               }

            }
         });
         return;
      }

      while(true) {
         Throwable var49 = var10000;

         try {
            throw var49;
         } catch (Throwable var42) {
            var10000 = var42;
            var10001 = false;
            continue;
         }
      }
   }

   public Response<T> execute() throws IOException {
      // $FF: Couldn't be decompiled
   }

   public boolean isCanceled() {
      boolean var2 = this.canceled;
      boolean var1 = true;
      if (var2) {
         return true;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label232: {
            okhttp3.Call var3;
            try {
               var3 = this.rawCall;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label232;
            }

            label220: {
               if (var3 != null) {
                  try {
                     if (var3.isCanceled()) {
                        break label220;
                     }
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label232;
                  }
               }

               var1 = false;
            }

            label213:
            try {
               return var1;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label213;
            }
         }

         while(true) {
            Throwable var24 = var10000;

            try {
               throw var24;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public boolean isExecuted() {
      synchronized(this){}

      boolean var1;
      try {
         var1 = this.executed;
      } finally {
         ;
      }

      return var1;
   }

   Response<T> parseResponse(okhttp3.Response var1) throws IOException {
      ResponseBody var3 = var1.body();
      okhttp3.Response var4 = var1.newBuilder().body(new NoContentResponseBody(var3.contentType(), var3.contentLength())).build();
      int var2 = var4.code();
      if (var2 >= 200 && var2 < 300) {
         if (var2 != 204 && var2 != 205) {
            ExceptionCatchingResponseBody var10 = new ExceptionCatchingResponseBody(var3);

            try {
               Response var11 = Response.success(this.responseConverter.convert(var10), var4);
               return var11;
            } catch (RuntimeException var7) {
               var10.throwIfCaught();
               throw var7;
            }
         } else {
            var3.close();
            return Response.success((Object)null, (okhttp3.Response)var4);
         }
      } else {
         Response var9;
         try {
            var9 = Response.error(Utils.buffer(var3), var4);
         } finally {
            var3.close();
         }

         return var9;
      }
   }

   public Request request() {
      // $FF: Couldn't be decompiled
   }

   static final class ExceptionCatchingResponseBody extends ResponseBody {
      private final ResponseBody delegate;
      private final BufferedSource delegateSource;
      @Nullable
      IOException thrownException;

      ExceptionCatchingResponseBody(ResponseBody var1) {
         this.delegate = var1;
         this.delegateSource = Okio.buffer((Source)(new ForwardingSource(this, var1.source()) {
            final ExceptionCatchingResponseBody this$0;

            {
               this.this$0 = var1;
            }

            public long read(Buffer var1, long var2) throws IOException {
               try {
                  var2 = super.read(var1, var2);
                  return var2;
               } catch (IOException var4) {
                  this.this$0.thrownException = var4;
                  throw var4;
               }
            }
         }));
      }

      public void close() {
         this.delegate.close();
      }

      public long contentLength() {
         return this.delegate.contentLength();
      }

      public MediaType contentType() {
         return this.delegate.contentType();
      }

      public BufferedSource source() {
         return this.delegateSource;
      }

      void throwIfCaught() throws IOException {
         IOException var1 = this.thrownException;
         if (var1 != null) {
            throw var1;
         }
      }
   }

   static final class NoContentResponseBody extends ResponseBody {
      private final long contentLength;
      @Nullable
      private final MediaType contentType;

      NoContentResponseBody(@Nullable MediaType var1, long var2) {
         this.contentType = var1;
         this.contentLength = var2;
      }

      public long contentLength() {
         return this.contentLength;
      }

      public MediaType contentType() {
         return this.contentType;
      }

      public BufferedSource source() {
         throw new IllegalStateException("Cannot read raw response body of a converted body.");
      }
   }
}
