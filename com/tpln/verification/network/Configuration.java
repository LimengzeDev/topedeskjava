package com.tpln.verification.network;

import android.content.Context;
import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory;
import com.squareup.moshi.Moshi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import okhttp3.logging.HttpLoggingInterceptor.Level;
import retrofit2.CallAdapter;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;

@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"},
   d2 = {"Lcom/tpln/verification/network/Configuration;", "", "()V", "server", "Lcom/tpln/verification/network/ServerApi;", "getServer", "()Lcom/tpln/verification/network/ServerApi;", "setServer", "(Lcom/tpln/verification/network/ServerApi;)V", "token", "", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "cx", "Landroid/content/Context;", "url", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class Configuration {
   public static final Configuration INSTANCE = new Configuration();
   public static ServerApi server;
   private static String token = "";

   private Configuration() {
   }

   public final ServerApi getServer() {
      ServerApi var1 = server;
      if (var1 != null) {
         return var1;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("server");
         throw null;
      }
   }

   public final ServerApi getServer(Context var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "cx");
      Intrinsics.checkNotNullParameter(var2, "url");
      Moshi var3 = (new Moshi.Builder()).add(new BigDecimalAdapter()).build();
      HttpLoggingInterceptor var4 = new HttpLoggingInterceptor((HttpLoggingInterceptor.Logger)null, 1, (DefaultConstructorMarker)null);
      var4.level(Level.BODY);
      OkHttpClient var5 = (new OkHttpClient.Builder()).addInterceptor((Interceptor)(new CommonInterceptor(var1))).addInterceptor((Interceptor)var4).build();
      Object var6 = (new Retrofit.Builder()).client(var5).addConverterFactory((Converter.Factory)MoshiConverterFactory.create(var3)).addCallAdapterFactory((CallAdapter.Factory)CoroutineCallAdapterFactory.Companion.create()).baseUrl(var2).build().create(ServerApi.class);
      Intrinsics.checkNotNullExpressionValue(var6, "Builder()\n            .client(httpClient)\n            .addConverterFactory(MoshiConverterFactory.create(m))\n            .addCallAdapterFactory(CoroutineCallAdapterFactory())\n            .baseUrl(url)\n            .build()\n            .create(ServerApi::class.java)");
      return (ServerApi)var6;
   }

   public final String getToken() {
      return token;
   }

   public final void setServer(ServerApi var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      server = var1;
   }

   public final void setToken(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      token = var1;
   }
}
