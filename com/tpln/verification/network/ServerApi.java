package com.tpln.verification.network;

import com.tpln.verification.model.CaptchaCheckIt;
import com.tpln.verification.model.CaptchaCheckOt;
import com.tpln.verification.model.CaptchaGetIt;
import com.tpln.verification.model.CaptchaGetOt;
import com.tpln.verification.model.Input;
import com.tpln.verification.model.WordCaptchaGetIt;
import kotlin.Metadata;
import kotlinx.coroutines.Deferred;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u00032\b\b\u0001\u0010\u0007\u001a\u00020\bH'J$\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00050\u00040\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u000bH'J$\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00050\u00040\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u000bH'¨\u0006\u000e"},
   d2 = {"Lcom/tpln/verification/network/ServerApi;", "", "checkAsync", "Lkotlinx/coroutines/Deferred;", "Lretrofit2/Response;", "Lcom/tpln/verification/model/Input;", "Lcom/tpln/verification/model/CaptchaCheckIt;", "body", "Lcom/tpln/verification/model/CaptchaCheckOt;", "getAsync", "Lcom/tpln/verification/model/CaptchaGetIt;", "Lcom/tpln/verification/model/CaptchaGetOt;", "getWordCaptchaAsync", "Lcom/tpln/verification/model/WordCaptchaGetIt;", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public interface ServerApi {
   @POST("verification/check")
   Deferred<Response<Input<CaptchaCheckIt>>> checkAsync(@Body CaptchaCheckOt var1);

   @POST("verification/get")
   Deferred<Response<Input<CaptchaGetIt>>> getAsync(@Body CaptchaGetOt var1);

   @POST("verification/get")
   Deferred<Response<Input<WordCaptchaGetIt>>> getWordCaptchaAsync(@Body CaptchaGetOt var1);
}
