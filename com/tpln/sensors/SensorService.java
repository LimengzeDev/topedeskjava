package com.tpln.sensors;

import com.tpln.network.entity.BaseModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Url;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH§@ø\u0001\u0000¢\u0006\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"},
   d2 = {"Lcom/tpln/sensors/SensorService;", "", "commonPointToKafka", "Lcom/tpln/network/entity/BaseModel;", "Ljava/lang/Void;", "url", "", "requestBody", "Lokhttp3/RequestBody;", "(Ljava/lang/String;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sensors_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface SensorService {
   @Headers({"Content-Type:application/json; charset=utf-8"})
   @POST
   Object commonPointToKafka(@Url String var1, @Body RequestBody var2, Continuation<? super BaseModel<Void>> var3);
}
