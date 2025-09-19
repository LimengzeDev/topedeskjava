package io.netty.handler.codec.http;

public interface HttpRequest extends HttpMessage {
   @Deprecated
   HttpMethod getMethod();

   @Deprecated
   String getUri();

   HttpMethod method();

   HttpRequest setMethod(HttpMethod var1);

   HttpRequest setProtocolVersion(HttpVersion var1);

   HttpRequest setUri(String var1);

   String uri();
}
