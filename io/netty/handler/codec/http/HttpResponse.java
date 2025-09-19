package io.netty.handler.codec.http;

public interface HttpResponse extends HttpMessage {
   @Deprecated
   HttpResponseStatus getStatus();

   HttpResponse setProtocolVersion(HttpVersion var1);

   HttpResponse setStatus(HttpResponseStatus var1);

   HttpResponseStatus status();
}
