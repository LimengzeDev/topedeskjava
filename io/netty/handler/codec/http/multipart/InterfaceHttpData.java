package io.netty.handler.codec.http.multipart;

import io.netty.util.ReferenceCounted;

public interface InterfaceHttpData extends Comparable<InterfaceHttpData>, ReferenceCounted {
   HttpDataType getHttpDataType();

   String getName();

   InterfaceHttpData retain();

   InterfaceHttpData retain(int var1);

   InterfaceHttpData touch();

   InterfaceHttpData touch(Object var1);

   public static enum HttpDataType {
      private static final HttpDataType[] $VALUES;
      Attribute,
      FileUpload,
      InternalAttribute;

      static {
         HttpDataType var0 = new HttpDataType("Attribute", 0);
         Attribute = var0;
         HttpDataType var1 = new HttpDataType("FileUpload", 1);
         FileUpload = var1;
         HttpDataType var2 = new HttpDataType("InternalAttribute", 2);
         InternalAttribute = var2;
         $VALUES = new HttpDataType[]{var0, var1, var2};
      }
   }
}
