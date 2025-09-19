package com.alibaba.sdk.android.oss.internal;

import okhttp3.Response;

public class ResponseMessage extends HttpMessage {
   private RequestMessage request;
   private Response response;
   private int statusCode;

   public RequestMessage getRequest() {
      return this.request;
   }

   public Response getResponse() {
      return this.response;
   }

   public int getStatusCode() {
      return this.statusCode;
   }

   public void setRequest(RequestMessage var1) {
      this.request = var1;
   }

   public void setResponse(Response var1) {
      this.response = var1;
   }

   public void setStatusCode(int var1) {
      this.statusCode = var1;
   }
}
