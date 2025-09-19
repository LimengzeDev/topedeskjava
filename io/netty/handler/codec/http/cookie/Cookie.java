package io.netty.handler.codec.http.cookie;

public interface Cookie extends Comparable<Cookie> {
   long UNDEFINED_MAX_AGE = Long.MIN_VALUE;

   String domain();

   boolean isHttpOnly();

   boolean isSecure();

   long maxAge();

   String name();

   String path();

   void setDomain(String var1);

   void setHttpOnly(boolean var1);

   void setMaxAge(long var1);

   void setPath(String var1);

   void setSecure(boolean var1);

   void setValue(String var1);

   void setWrap(boolean var1);

   String value();

   boolean wrap();
}
