package com.tpln.network.retrofit;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.Url;

@Metadata(
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"},
   d2 = {"Lcom/tpln/network/retrofit/AnalyzeDNSService;", "", "getDNS", "Lcom/tpln/network/retrofit/NetworkDNSModel;", "url", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface AnalyzeDNSService {
   @GET
   @Headers({"Content-Type:application/json; charset=utf-8"})
   Object getDNS(@Url String var1, Continuation<? super NetworkDNSModel> var2);
}
