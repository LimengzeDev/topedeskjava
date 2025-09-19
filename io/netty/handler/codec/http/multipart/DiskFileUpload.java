package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelException;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;

public class DiskFileUpload extends AbstractDiskHttpData implements FileUpload {
   public static String baseDirectory;
   public static boolean deleteOnExitTemporaryFile;
   public static final String postfix = ".tmp";
   public static final String prefix = "FUp_";
   private String contentTransferEncoding;
   private String contentType;
   private String filename;

   public DiskFileUpload(String var1, String var2, String var3, String var4, Charset var5, long var6) {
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
      ByteBuf var1 = this.content();
      if (var1 != null) {
         var1 = var1.copy();
      } else {
         var1 = null;
      }

      return this.replace(var1);
   }

   protected boolean deleteOnExit() {
      return deleteOnExitTemporaryFile;
   }

   public FileUpload duplicate() {
      ByteBuf var1 = this.content();
      if (var1 != null) {
         var1 = var1.duplicate();
      } else {
         var1 = null;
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

   protected String getBaseDirectory() {
      return baseDirectory;
   }

   public String getContentTransferEncoding() {
      return this.contentTransferEncoding;
   }

   public String getContentType() {
      return this.contentType;
   }

   protected String getDiskFilename() {
      return "upload";
   }

   public String getFilename() {
      return this.filename;
   }

   public InterfaceHttpData.HttpDataType getHttpDataType() {
      return InterfaceHttpData.HttpDataType.FileUpload;
   }

   protected String getPostfix() {
      return ".tmp";
   }

   protected String getPrefix() {
      return "FUp_";
   }

   public int hashCode() {
      return FileUploadUtil.hashCode(this);
   }

   public FileUpload replace(ByteBuf var1) {
      DiskFileUpload var2 = new DiskFileUpload(this.getName(), this.getFilename(), this.getContentType(), this.getContentTransferEncoding(), this.getCharset(), this.size);
      if (var1 != null) {
         try {
            var2.setContent(var1);
         } catch (IOException var3) {
            throw new ChannelException(var3);
         }
      }

      return var2;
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
      File var1;
      try {
         var1 = this.getFile();
      } catch (IOException var5) {
         var1 = null;
      }

      StringBuilder var3 = new StringBuilder();
      var3.append(HttpHeaderNames.CONTENT_DISPOSITION);
      var3.append(": ");
      var3.append(HttpHeaderValues.FORM_DATA);
      var3.append("; ");
      var3.append(HttpHeaderValues.NAME);
      var3.append("=\"");
      var3.append(this.getName());
      var3.append("\"; ");
      var3.append(HttpHeaderValues.FILENAME);
      var3.append("=\"");
      var3.append(this.filename);
      var3.append("\"\r\n");
      var3.append(HttpHeaderNames.CONTENT_TYPE);
      var3.append(": ");
      var3.append(this.contentType);
      Charset var4 = this.getCharset();
      String var2 = "\r\n";
      if (var4 != null) {
         StringBuilder var7 = new StringBuilder();
         var7.append("; ");
         var7.append(HttpHeaderValues.CHARSET);
         var7.append('=');
         var7.append(this.getCharset().name());
         var7.append("\r\n");
         var2 = var7.toString();
      }

      var3.append(var2);
      var3.append(HttpHeaderNames.CONTENT_LENGTH);
      var3.append(": ");
      var3.append(this.length());
      var3.append("\r\nCompleted: ");
      var3.append(this.isCompleted());
      var3.append("\r\nIsInMemory: ");
      var3.append(this.isInMemory());
      var3.append("\r\nRealFile: ");
      String var6;
      if (var1 != null) {
         var6 = var1.getAbsolutePath();
      } else {
         var6 = "null";
      }

      var3.append(var6);
      var3.append(" DefaultDeleteAfter: ");
      var3.append(deleteOnExitTemporaryFile);
      return var3.toString();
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
