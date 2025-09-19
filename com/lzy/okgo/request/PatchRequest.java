package com.lzy.okgo.request;

import com.lzy.okgo.model.HttpMethod;
import com.lzy.okgo.request.base.BodyRequest;
import okhttp3.Request;
import okhttp3.RequestBody;

public class PatchRequest<T> extends BodyRequest<T, PatchRequest<T>> {
   public PatchRequest(String var1) {
      super(var1);
   }

   public Request generateRequest(RequestBody var1) {
      return this.generateRequestBuilder(var1).patch(var1).url(this.url).tag(this.tag).build();
   }

   public HttpMethod getMethod() {
      return HttpMethod.PATCH;
   }
}
