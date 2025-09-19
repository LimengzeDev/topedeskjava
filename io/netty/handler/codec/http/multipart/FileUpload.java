package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;

public interface FileUpload extends HttpData {
   FileUpload copy();

   FileUpload duplicate();

   String getContentTransferEncoding();

   String getContentType();

   String getFilename();

   FileUpload replace(ByteBuf var1);

   FileUpload retain();

   FileUpload retain(int var1);

   FileUpload retainedDuplicate();

   void setContentTransferEncoding(String var1);

   void setContentType(String var1);

   void setFilename(String var1);

   FileUpload touch();

   FileUpload touch(Object var1);
}
