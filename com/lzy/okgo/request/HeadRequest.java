package com.lzy.okgo.request;

import com.lzy.okgo.model.HttpMethod;
import com.lzy.okgo.request.base.NoBodyRequest;
import okhttp3.Request;
import okhttp3.RequestBody;

public class HeadRequest<T> extends NoBodyRequest<T, HeadRequest<T>> {
   public HeadRequest(String var1) {
      super(var1);
   }

   public Request generateRequest(RequestBody var1) {
      return this.generateRequestBuilder(var1).head().url(this.url).tag(this.tag).build();
   }

   public HttpMethod getMethod() {
      return HttpMethod.HEAD;
   }
}
