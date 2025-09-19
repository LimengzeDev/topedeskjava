package com.lzy.okgo.request.base;

import com.lzy.okgo.utils.HttpUtils;
import okhttp3.RequestBody;

public abstract class NoBodyRequest<T, R extends NoBodyRequest> extends Request<T, R> {
   private static final long serialVersionUID = 1200621102761691196L;

   public NoBodyRequest(String var1) {
      super(var1);
   }

   public RequestBody generateRequestBody() {
      return null;
   }

   protected okhttp3.Request.Builder generateRequestBuilder(RequestBody var1) {
      this.url = HttpUtils.createUrlFromParams(this.baseUrl, this.params.urlParamsMap);
      return HttpUtils.appendHeaders(new okhttp3.Request.Builder(), this.headers);
   }
}
