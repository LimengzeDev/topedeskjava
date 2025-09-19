package io.netty.handler.codec.http;

import java.util.Set;

@Deprecated
public interface Cookie extends io.netty.handler.codec.http.cookie.Cookie {
   @Deprecated
   String comment();

   @Deprecated
   String commentUrl();

   @Deprecated
   String getComment();

   @Deprecated
   String getCommentUrl();

   @Deprecated
   String getDomain();

   @Deprecated
   long getMaxAge();

   @Deprecated
   String getName();

   @Deprecated
   String getPath();

   @Deprecated
   Set<Integer> getPorts();

   @Deprecated
   String getValue();

   @Deprecated
   int getVersion();

   @Deprecated
   boolean isDiscard();

   @Deprecated
   long maxAge();

   @Deprecated
   Set<Integer> ports();

   @Deprecated
   void setComment(String var1);

   @Deprecated
   void setCommentUrl(String var1);

   @Deprecated
   void setDiscard(boolean var1);

   @Deprecated
   void setMaxAge(long var1);

   @Deprecated
   void setPorts(Iterable<Integer> var1);

   @Deprecated
   void setPorts(int... var1);

   @Deprecated
   void setVersion(int var1);

   @Deprecated
   int version();
}
