package com.tpln.network.retrofit;

import com.tpln.network.RequestServiceExec;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import okhttp3.OkHttpClient;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B1\b\u0002\u0012(\b\u0002\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\f\u001a\u00020\u000bH\u0002J\u001f\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\t¢\u0006\u0002\u0010\u0010R\u001e\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/tpln/network/retrofit/RetrofitToolFactory;", "", "headers", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "(Ljava/util/HashMap;)V", "_pools", "", "Ljava/lang/Class;", "mRetrofit", "Lretrofit2/Retrofit;", "getRetrofit", "getService", "T", "clazz", "(Ljava/lang/Class;)Ljava/lang/Object;", "Companion", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class RetrofitToolFactory {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static volatile RetrofitToolFactory instance;
   private final Map<Class<?>, Object> _pools;
   private Retrofit mRetrofit;

   private RetrofitToolFactory(HashMap<String, String> var1) {
      this._pools = (Map)(new HashMap());
      OkHttpClient var3 = RequestServiceExec.Companion.getInstance().createHttpClient(var1).newBuilder().build();
      String var2 = HostChangeInterceptor.Companion.getDEFAULT_HOST();
      String var4 = var2;
      if (var2 == null) {
         var4 = "";
      }

      Retrofit var5 = (new Retrofit.Builder()).client(var3).addConverterFactory((Converter.Factory)(new NullOnEmptyConverterFactory())).addConverterFactory((Converter.Factory)GsonConverterFactory.create()).baseUrl(var4).build();
      Intrinsics.checkNotNullExpressionValue(var5, "Builder()\n              …\n                .build()");
      this.mRetrofit = var5;
   }

   // $FF: synthetic method
   RetrofitToolFactory(HashMap var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   // $FF: synthetic method
   public RetrofitToolFactory(HashMap var1, DefaultConstructorMarker var2) {
      this(var1);
   }

   private final Retrofit getRetrofit() {
      Retrofit var2 = this.mRetrofit;
      Retrofit var1 = var2;
      if (var2 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mRetrofit");
         var1 = null;
      }

      return var1;
   }

   public final <T> T getService(Class<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "clazz");
      return this._pools.containsKey(var1) ? this._pools.get(var1) : this.getRetrofit().create(var1);
   }

   @Metadata(
      d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0005\u001a\u00020\u00042(\b\u0002\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\r"},
      d2 = {"Lcom/tpln/network/retrofit/RetrofitToolFactory$Companion;", "", "()V", "instance", "Lcom/tpln/network/retrofit/RetrofitToolFactory;", "getInstance", "()Lcom/tpln/network/retrofit/RetrofitToolFactory;", "setInstance", "(Lcom/tpln/network/retrofit/RetrofitToolFactory;)V", "headers", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "network_release"},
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

      // $FF: synthetic method
      public static RetrofitToolFactory getInstance$default(Companion var0, HashMap var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = null;
         }

         return var0.getInstance(var1);
      }

      public final RetrofitToolFactory getInstance() {
         return RetrofitToolFactory.instance;
      }

      public final RetrofitToolFactory getInstance(HashMap<String, String> var1) {
         if (this.getInstance() == null) {
            KClass var2 = Reflection.getOrCreateKotlinClass(RetrofitToolFactory.class);
            synchronized(var2){}

            try {
               if (RetrofitToolFactory.Companion.getInstance() == null) {
                  Companion var3 = RetrofitToolFactory.Companion;
                  RetrofitToolFactory var4 = new RetrofitToolFactory(var1, (DefaultConstructorMarker)null);
                  var3.setInstance(var4);
               }

               Unit var7 = Unit.INSTANCE;
            } finally {
               ;
            }
         }

         RetrofitToolFactory var8 = this.getInstance();
         Intrinsics.checkNotNull(var8);
         return var8;
      }

      public final void setInstance(RetrofitToolFactory var1) {
         RetrofitToolFactory.instance = var1;
      }
   }
}
