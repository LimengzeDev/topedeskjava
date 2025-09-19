package io.netty.handler.codec.http;

import io.netty.util.internal.ObjectUtil;
import java.util.Objects;

public abstract class DefaultHttpMessage extends DefaultHttpObject implements HttpMessage {
   private static final int HASH_CODE_PRIME = 31;
   private final HttpHeaders headers;
   private HttpVersion version;

   protected DefaultHttpMessage(HttpVersion var1) {
      this(var1, true, false);
   }

   protected DefaultHttpMessage(HttpVersion var1, HttpHeaders var2) {
      this.version = (HttpVersion)ObjectUtil.checkNotNull(var1, "version");
      this.headers = (HttpHeaders)ObjectUtil.checkNotNull(var2, "headers");
   }

   protected DefaultHttpMessage(HttpVersion var1, boolean var2, boolean var3) {
      Object var4;
      if (var3) {
         var4 = new CombinedHttpHeaders(var2);
      } else {
         var4 = new DefaultHttpHeaders(var2);
      }

      this(var1, (HttpHeaders)var4);
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof DefaultHttpMessage;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         DefaultHttpMessage var4 = (DefaultHttpMessage)var1;
         var2 = var3;
         if (this.headers().equals(var4.headers())) {
            var2 = var3;
            if (this.protocolVersion().equals(var4.protocolVersion())) {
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
   public HttpVersion getProtocolVersion() {
      return this.protocolVersion();
   }

   public int hashCode() {
      return ((this.headers.hashCode() + 31) * 31 + this.version.hashCode()) * 31 + super.hashCode();
   }

   public HttpHeaders headers() {
      return this.headers;
   }

   public HttpVersion protocolVersion() {
      return this.version;
   }

   public HttpMessage setProtocolVersion(HttpVersion var1) {
      Objects.requireNonNull(var1, "version");
      this.version = var1;
      return this;
   }
}
