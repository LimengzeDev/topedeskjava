package com.tpln.network.detection.service;

import com.tpln.network.entity.BaseModel;
import com.tpln.network.entity.OSSAuthMode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J/\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0016\b\u0001\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"},
   d2 = {"Lcom/tpln/network/detection/service/DetectionService;", "", "detection", "Lcom/tpln/network/entity/BaseModel;", "requestBody", "", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUploadOssToken", "Lcom/tpln/network/entity/OSSAuthMode;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface DetectionService {
   @Headers({"apiServiceBusName:detection"})
   @POST("/log/collect")
   Object detection(@Body Map<String, String> var1, Continuation<? super BaseModel<Object>> var2);

   @Headers({"apiServiceBusName:detection"})
   @POST("/tope-student-web/log/push/getOssToken")
   Object getUploadOssToken(Continuation<? super BaseModel<OSSAuthMode>> var1);
}
