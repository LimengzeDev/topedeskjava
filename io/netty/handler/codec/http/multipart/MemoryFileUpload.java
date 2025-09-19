package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelException;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;

public class MemoryFileUpload extends AbstractMemoryHttpData implements FileUpload {
   private String contentTransferEncoding;
   private String contentType;
   private String filename;

   public MemoryFileUpload(String var1, String var2, String var3, String var4, Charset var5, long var6) {
      super(var1, var5, var6);
      this.setFilename(var2);
      this.setContentType(var3);
      this.setContentTransferEncoding(var4);
   }

   public int compareTo(FileUpload var1) {
      return FileUploadUtil.compareTo(this, var1);
   }

   public int compareTo(InterfaceHttpData var1) {
      if (var1 instanceof FileUpload) {
         return this.compareTo((FileUpload)var1);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot compare ");
         var2.append(this.getHttpDataType());
         var2.append(" with ");
         var2.append(var1.getHttpDataType());
         throw new ClassCastException(var2.toString());
      }
   }

   public FileUpload copy() {
      ByteBuf var2 = this.content();
      ByteBuf var1 = var2;
      if (var2 != null) {
         var1 = var2.copy();
      }

      return this.replace(var1);
   }

   public FileUpload duplicate() {
      ByteBuf var2 = this.content();
      ByteBuf var1 = var2;
      if (var2 != null) {
         var1 = var2.duplicate();
      }

      return this.replace(var1);
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof FileUpload && FileUploadUtil.equals(this, (FileUpload)var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public String getContentTransferEncoding() {
      return this.contentTransferEncoding;
   }

   public String getContentType() {
      return this.contentType;
   }

   public String getFilename() {
      return this.filename;
   }

   public InterfaceHttpData.HttpDataType getHttpDataType() {
      return InterfaceHttpData.HttpDataType.FileUpload;
   }

   public int hashCode() {
      return FileUploadUtil.hashCode(this);
   }

   public FileUpload replace(ByteBuf var1) {
      MemoryFileUpload var2 = new MemoryFileUpload(this.getName(), this.getFilename(), this.getContentType(), this.getContentTransferEncoding(), this.getCharset(), this.size);
      if (var1 != null) {
         try {
            var2.setContent(var1);
            return var2;
         } catch (IOException var3) {
            throw new ChannelException(var3);
         }
      } else {
         return var2;
      }
   }

   public FileUpload retain() {
      super.retain();
      return this;
   }

   public FileUpload retain(int var1) {
      super.retain(var1);
      return this;
   }

   public FileUpload retainedDuplicate() {
      ByteBuf var1 = this.content();
      if (var1 != null) {
         var1 = var1.retainedDuplicate();

         try {
            FileUpload var2 = this.replace(var1);
            return var2;
         } finally {
            var1.release();
         }
      } else {
         return this.replace((ByteBuf)null);
      }
   }

   public void setContentTransferEncoding(String var1) {
      this.contentTransferEncoding = var1;
   }

   public void setContentType(String var1) {
      Objects.requireNonNull(var1, "contentType");
      this.contentType = var1;
   }

   public void setFilename(String var1) {
      Objects.requireNonNull(var1, "filename");
      this.filename = var1;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append(HttpHeaderNames.CONTENT_DISPOSITION);
      var2.append(": ");
      var2.append(HttpHeaderValues.FORM_DATA);
      var2.append("; ");
      var2.append(HttpHeaderValues.NAME);
      var2.append("=\"");
      var2.append(this.getName());
      var2.append("\"; ");
      var2.append(HttpHeaderValues.FILENAME);
      var2.append("=\"");
      var2.append(this.filename);
      var2.append("\"\r\n");
      var2.append(HttpHeaderNames.CONTENT_TYPE);
      var2.append(": ");
      var2.append(this.contentType);
      Charset var3 = this.getCharset();
      String var1 = "\r\n";
      if (var3 != null) {
         StringBuilder var4 = new StringBuilder();
         var4.append("; ");
         var4.append(HttpHeaderValues.CHARSET);
         var4.append('=');
         var4.append(this.getCharset().name());
         var4.append("\r\n");
         var1 = var4.toString();
      }

      var2.append(var1);
      var2.append(HttpHeaderNames.CONTENT_LENGTH);
      var2.append(": ");
      var2.append(this.length());
      var2.append("\r\nCompleted: ");
      var2.append(this.isCompleted());
      var2.append("\r\nIsInMemory: ");
      var2.append(this.isInMemory());
      return var2.toString();
   }

   public FileUpload touch() {
      super.touch();
      return this;
   }

   public FileUpload touch(Object var1) {
      super.touch(var1);
      return this;
   }
}
