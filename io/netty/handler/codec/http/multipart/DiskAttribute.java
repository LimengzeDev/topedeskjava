package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelException;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;

public class DiskAttribute extends AbstractDiskHttpData implements Attribute {
   public static String baseDirectory;
   public static boolean deleteOnExitTemporaryFile;
   public static final String postfix = ".att";
   public static final String prefix = "Attr_";

   public DiskAttribute(String var1) {
      this(var1, HttpConstants.DEFAULT_CHARSET);
   }

   public DiskAttribute(String var1, long var2) {
      this(var1, var2, HttpConstants.DEFAULT_CHARSET);
   }

   public DiskAttribute(String var1, long var2, Charset var4) {
      super(var1, var4, var2);
   }

   public DiskAttribute(String var1, String var2) throws IOException {
      this(var1, var2, HttpConstants.DEFAULT_CHARSET);
   }

   public DiskAttribute(String var1, String var2, Charset var3) throws IOException {
      super(var1, var3, 0L);
      this.setValue(var2);
   }

   public DiskAttribute(String var1, Charset var2) {
      super(var1, var2, 0L);
   }

   public void addContent(ByteBuf var1, boolean var2) throws IOException {
      long var3 = this.size + (long)var1.readableBytes();
      this.checkSize(var3);
      if (this.definedSize > 0L && this.definedSize < var3) {
         this.definedSize = var3;
      }

      super.addContent(var1, var2);
   }

   public int compareTo(Attribute var1) {
      return this.getName().compareToIgnoreCase(var1.getName());
   }

   public int compareTo(InterfaceHttpData var1) {
      if (var1 instanceof Attribute) {
         return this.compareTo((Attribute)var1);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot compare ");
         var2.append(this.getHttpDataType());
         var2.append(" with ");
         var2.append(var1.getHttpDataType());
         throw new ClassCastException(var2.toString());
      }
   }

   public Attribute copy() {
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

   public Attribute duplicate() {
      ByteBuf var1 = this.content();
      if (var1 != null) {
         var1 = var1.duplicate();
      } else {
         var1 = null;
      }

      return this.replace(var1);
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof Attribute)) {
         return false;
      } else {
         Attribute var2 = (Attribute)var1;
         return this.getName().equalsIgnoreCase(var2.getName());
      }
   }

   protected String getBaseDirectory() {
      return baseDirectory;
   }

   protected String getDiskFilename() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getName());
      var1.append(".att");
      return var1.toString();
   }

   public InterfaceHttpData.HttpDataType getHttpDataType() {
      return InterfaceHttpData.HttpDataType.Attribute;
   }

   protected String getPostfix() {
      return ".att";
   }

   protected String getPrefix() {
      return "Attr_";
   }

   public String getValue() throws IOException {
      return new String(this.get(), this.getCharset());
   }

   public int hashCode() {
      return this.getName().hashCode();
   }

   public Attribute replace(ByteBuf var1) {
      DiskAttribute var2 = new DiskAttribute(this.getName());
      var2.setCharset(this.getCharset());
      if (var1 != null) {
         try {
            var2.setContent(var1);
         } catch (IOException var3) {
            throw new ChannelException(var3);
         }
      }

      return var2;
   }

   public Attribute retain() {
      super.retain();
      return this;
   }

   public Attribute retain(int var1) {
      super.retain(var1);
      return this;
   }

   public Attribute retainedDuplicate() {
      ByteBuf var1 = this.content();
      if (var1 != null) {
         var1 = var1.retainedDuplicate();

         try {
            Attribute var2 = this.replace(var1);
            return var2;
         } finally {
            var1.release();
         }
      } else {
         return this.replace((ByteBuf)null);
      }
   }

   public void setValue(String var1) throws IOException {
      Objects.requireNonNull(var1, "value");
      byte[] var2 = var1.getBytes(this.getCharset());
      this.checkSize((long)var2.length);
      ByteBuf var3 = Unpooled.wrappedBuffer(var2);
      if (this.definedSize > 0L) {
         this.definedSize = (long)var3.readableBytes();
      }

      this.setContent(var3);
   }

   public String toString() {
      StringBuilder var1;
      try {
         var1 = new StringBuilder();
         var1.append(this.getName());
         var1.append('=');
         var1.append(this.getValue());
         String var4 = var1.toString();
         return var4;
      } catch (IOException var3) {
         var1 = new StringBuilder();
         var1.append(this.getName());
         var1.append('=');
         var1.append(var3);
         return var1.toString();
      }
   }

   public Attribute touch() {
      super.touch();
      return this;
   }

   public Attribute touch(Object var1) {
      super.touch(var1);
      return this;
   }
}
