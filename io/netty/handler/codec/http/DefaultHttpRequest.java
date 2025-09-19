package io.netty.handler.codec.http;

import io.netty.util.internal.ObjectUtil;
import java.util.Objects;

public class DefaultHttpRequest extends DefaultHttpMessage implements HttpRequest {
   private static final int HASH_CODE_PRIME = 31;
   private HttpMethod method;
   private String uri;

   public DefaultHttpRequest(HttpVersion var1, HttpMethod var2, String var3) {
      this(var1, var2, var3, true);
   }

   public DefaultHttpRequest(HttpVersion var1, HttpMethod var2, String var3, HttpHeaders var4) {
      super(var1, var4);
      this.method = (HttpMethod)ObjectUtil.checkNotNull(var2, "method");
      this.uri = (String)ObjectUtil.checkNotNull(var3, "uri");
   }

   public DefaultHttpRequest(HttpVersion var1, HttpMethod var2, String var3, boolean var4) {
      super(var1, var4, false);
      this.method = (HttpMethod)ObjectUtil.checkNotNull(var2, "method");
      this.uri = (String)ObjectUtil.checkNotNull(var3, "uri");
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof DefaultHttpRequest;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         DefaultHttpRequest var4 = (DefaultHttpRequest)var1;
         var2 = var3;
         if (this.method().equals(var4.method())) {
            var2 = var3;
            if (this.uri().equalsIgnoreCase(var4.uri())) {
               var2 = var3;
               if (super.equals(var1)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   @Deprecated
   public HttpMethod getMethod() {
      return this.method();
   }

   @Deprecated
   public String getUri() {
      return this.uri();
   }

   public int hashCode() {
      return ((this.method.hashCode() + 31) * 31 + this.uri.hashCode()) * 31 + super.hashCode();
   }

   public HttpMethod method() {
      return this.method;
   }

   public HttpRequest setMethod(HttpMethod var1) {
      Objects.requireNonNull(var1, "method");
      this.method = var1;
      return this;
   }

   public HttpRequest setProtocolVersion(HttpVersion var1) {
      super.setProtocolVersion(var1);
      return this;
   }

   public HttpRequest setUri(String var1) {
      Objects.requireNonNull(var1, "uri");
      this.uri = var1;
      return this;
   }

   public String toString() {
      return HttpMessageUtil.appendRequest(new StringBuilder(256), this).toString();
   }

   public String uri() {
      return this.uri;
   }
}
