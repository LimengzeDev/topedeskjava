package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import java.io.IOException;

public interface Attribute extends HttpData {
   Attribute copy();

   Attribute duplicate();

   String getValue() throws IOException;

   Attribute replace(ByteBuf var1);

   Attribute retain();

   Attribute retain(int var1);

   Attribute retainedDuplicate();

   void setValue(String var1) throws IOException;

   Attribute touch();

   Attribute touch(Object var1);
}
