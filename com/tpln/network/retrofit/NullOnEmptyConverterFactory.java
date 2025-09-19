package com.tpln.network.retrofit;

import com.tpln.network.entity.BaseModel;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J5\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016¢\u0006\u0002\u0010\r¨\u0006\u000e"},
   d2 = {"Lcom/tpln/network/retrofit/NullOnEmptyConverterFactory;", "Lretrofit2/Converter$Factory;", "()V", "responseBodyConverter", "Lretrofit2/Converter;", "Lokhttp3/ResponseBody;", "type", "Ljava/lang/reflect/Type;", "annotations", "", "", "retrofit", "Lretrofit2/Retrofit;", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/Converter;", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class NullOnEmptyConverterFactory extends Converter.Factory {
   // $FF: synthetic method
   public static Object $r8$lambda$j7UWjr_eRpl5qQGzBrZUmofvaiM/* $FF was: $r8$lambda$j7UWjr-eRpl5qQGzBrZUmofvaiM*/(Converter var0, ResponseBody var1) {
      return responseBodyConverter$lambda-0(var0, var1);
   }

   private static final Object responseBodyConverter$lambda_0/* $FF was: responseBodyConverter$lambda-0*/(Converter var0, ResponseBody var1) {
      Intrinsics.checkNotNullParameter(var0, "$delegate");
      Object var2;
      if (var1.contentLength() == 0L) {
         var2 = new BaseModel(0L, (String)null, 0L, (String)null, (Object)null, (String)null, (String)null, (String)null, (String)null, false, 0, 0, 4095, (DefaultConstructorMarker)null);
      } else {
         var2 = var0.convert(var1);
      }

      return var2;
   }

   public Converter<ResponseBody, ?> responseBodyConverter(Type var1, Annotation[] var2, Retrofit var3) {
      Intrinsics.checkNotNullParameter(var1, "type");
      Intrinsics.checkNotNullParameter(var2, "annotations");
      Intrinsics.checkNotNullParameter(var3, "retrofit");
      Converter var4 = var3.nextResponseBodyConverter((Converter.Factory)this, var1, var2);
      Intrinsics.checkNotNullExpressionValue(var4, "retrofit.nextResponseBod…(this, type, annotations)");
      return new NullOnEmptyConverterFactory$$ExternalSyntheticLambda0(var4);
   }
}
