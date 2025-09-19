package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

public interface HttpData extends InterfaceHttpData, ByteBufHolder {
   void addContent(ByteBuf var1, boolean var2) throws IOException;

   void checkSize(long var1) throws IOException;

   HttpData copy();

   long definedLength();

   void delete();

   HttpData duplicate();

   byte[] get() throws IOException;

   ByteBuf getByteBuf() throws IOException;

   Charset getCharset();

   ByteBuf getChunk(int var1) throws IOException;

   File getFile() throws IOException;

   long getMaxSize();

   String getString() throws IOException;

   String getString(Charset var1) throws IOException;

   boolean isCompleted();

   boolean isInMemory();

   long length();

   boolean renameTo(File var1) throws IOException;

   HttpData replace(ByteBuf var1);

   HttpData retain();

   HttpData retain(int var1);

   HttpData retainedDuplicate();

   void setCharset(Charset var1);

   void setContent(ByteBuf var1) throws IOException;

   void setContent(File var1) throws IOException;

   void setContent(InputStream var1) throws IOException;

   void setMaxSize(long var1);

   HttpData touch();

   HttpData touch(Object var1);
}
