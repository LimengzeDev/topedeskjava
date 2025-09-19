package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.common.utils.CaseInsensitiveHashMap;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

abstract class HttpMessage {
   private InputStream content;
   private long contentLength;
   private Map<String, String> headers = new CaseInsensitiveHashMap();
   private String stringBody;

   public void addHeader(String var1, String var2) {
      this.headers.put(var1, var2);
   }

   public void close() throws IOException {
      InputStream var1 = this.content;
      if (var1 != null) {
         var1.close();
         this.content = null;
      }

   }

   public InputStream getContent() {
      return this.content;
   }

   public long getContentLength() {
      return this.contentLength;
   }

   public Map<String, String> getHeaders() {
      return this.headers;
   }

   public String getStringBody() {
      return this.stringBody;
   }

   public void setContent(InputStream var1) {
      this.content = var1;
   }

   public void setContentLength(long var1) {
      this.contentLength = var1;
   }

   public void setHeaders(Map<String, String> var1) {
      if (this.headers == null) {
         this.headers = new CaseInsensitiveHashMap();
      }

      Map var2 = this.headers;
      if (var2 != null && var2.size() > 0) {
         this.headers.clear();
      }

      this.headers.putAll(var1);
   }

   public void setStringBody(String var1) {
      this.stringBody = var1;
   }
}
