package com.tpln.network.retrofit;

import okhttp3.ResponseBody;
import retrofit2.Converter;

// $FF: synthetic class
public final class NullOnEmptyConverterFactory$$ExternalSyntheticLambda0 implements Converter {
   public final Converter f$0;

   // $FF: synthetic method
   public NullOnEmptyConverterFactory$$ExternalSyntheticLambda0(Converter var1) {
      this.f$0 = var1;
   }

   public final Object convert(Object var1) {
      return NullOnEmptyConverterFactory.$r8$lambda$j7UWjr-eRpl5qQGzBrZUmofvaiM(this.f$0, (ResponseBody)var1);
   }
}
