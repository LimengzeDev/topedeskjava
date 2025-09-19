package com.tpln.network.retrofit;

import com.tpln.network.entity.BaseModel;
import io.reactivex.observers.DisposableObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u0000 \u0012*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002:\u0001\u0012B\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0002\u0010\bB\u0015\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0016\u0010\u000f\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0014R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"},
   d2 = {"Lcom/tpln/network/retrofit/HttpObserver;", "T", "Lio/reactivex/observers/DisposableObserver;", "Lcom/tpln/network/entity/BaseModel;", "isAllErrorResponse", "", "listener", "Lcom/tpln/network/retrofit/OnServerResponseListener;", "(ZLcom/tpln/network/retrofit/OnServerResponseListener;)V", "(Lcom/tpln/network/retrofit/OnServerResponseListener;)V", "onComplete", "", "onError", "e", "", "onNext", "t", "onStart", "Companion", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HttpObserver<T> extends DisposableObserver<BaseModel<T>> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static int RESPONSE_LOG_OUT1;
   private static int RESPONSE_LOG_RETRY;
   private static int RESPONSE_OK;
   private static String TAG = "HttpObserver";
   private OnServerResponseListener<T> listener;

   public HttpObserver(OnServerResponseListener<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      this(true, var1);
   }

   public HttpObserver(boolean var1, OnServerResponseListener<T> var2) {
      Intrinsics.checkNotNullParameter(var2, "listener");
      super();
      new BaseModel(0L, (String)null, 0L, (String)null, (Object)null, (String)null, (String)null, (String)null, (String)null, false, 0, 0, 4095, (DefaultConstructorMarker)null);
      this.listener = var2;
   }

   public void onComplete() {
   }

   public void onError(Throwable var1) {
      Intrinsics.checkNotNullParameter(var1, "e");
      OnServerResponseListener var2 = this.listener;
      if (var2 != null) {
         var2.onError(var1);
      }

   }

   public void onNext(BaseModel<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "t");
      OnServerResponseListener var2 = this.listener;
      if (var2 != null) {
         var2.onSuccess(var1);
      }

   }

   protected void onStart() {
      OnServerResponseListener var1 = this.listener;
      if (var1 != null) {
         var1.onStart();
      }

   }

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"},
      d2 = {"Lcom/tpln/network/retrofit/HttpObserver$Companion;", "", "()V", "RESPONSE_LOG_OUT1", "", "getRESPONSE_LOG_OUT1", "()I", "setRESPONSE_LOG_OUT1", "(I)V", "RESPONSE_LOG_RETRY", "getRESPONSE_LOG_RETRY", "setRESPONSE_LOG_RETRY", "RESPONSE_OK", "getRESPONSE_OK", "setRESPONSE_OK", "TAG", "", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "network_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final int getRESPONSE_LOG_OUT1() {
         return HttpObserver.RESPONSE_LOG_OUT1;
      }

      public final int getRESPONSE_LOG_RETRY() {
         return HttpObserver.RESPONSE_LOG_RETRY;
      }

      public final int getRESPONSE_OK() {
         return HttpObserver.RESPONSE_OK;
      }

      public final String getTAG() {
         return HttpObserver.TAG;
      }

      public final void setRESPONSE_LOG_OUT1(int var1) {
         HttpObserver.RESPONSE_LOG_OUT1 = var1;
      }

      public final void setRESPONSE_LOG_RETRY(int var1) {
         HttpObserver.RESPONSE_LOG_RETRY = var1;
      }

      public final void setRESPONSE_OK(int var1) {
         HttpObserver.RESPONSE_OK = var1;
      }

      public final void setTAG(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         HttpObserver.TAG = var1;
      }
   }
}
