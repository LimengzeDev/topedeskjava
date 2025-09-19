package io.netty.handler.codec.http.multipart;

import io.netty.handler.codec.http.HttpContent;
import java.util.List;

public interface InterfaceHttpPostRequestDecoder {
   void cleanFiles();

   InterfaceHttpData currentPartialHttpData();

   void destroy();

   InterfaceHttpData getBodyHttpData(String var1);

   List<InterfaceHttpData> getBodyHttpDatas();

   List<InterfaceHttpData> getBodyHttpDatas(String var1);

   int getDiscardThreshold();

   boolean hasNext();

   boolean isMultipart();

   InterfaceHttpData next();

   InterfaceHttpPostRequestDecoder offer(HttpContent var1);

   void removeHttpDataFromClean(InterfaceHttpData var1);

   void setDiscardThreshold(int var1);
}
