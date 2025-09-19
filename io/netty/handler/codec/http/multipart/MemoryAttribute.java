package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelException;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;

public class MemoryAttribute extends AbstractMemoryHttpData implements Attribute {
   public MemoryAttribute(String var1) {
      this(var1, HttpConstants.DEFAULT_CHARSET);
   }

   public MemoryAttribute(String var1, long var2) {
      this(var1, var2, HttpConstants.DEFAULT_CHARSET);
   }

   public MemoryAttribute(String var1, long var2, Charset var4) {
      super(var1, var4, var2);
   }

   public MemoryAttribute(String var1, String var2) throws IOException {
      this(var1, var2, HttpConstants.DEFAULT_CHARSET);
   }

   public MemoryAttribute(String var1, String var2, Charset var3) throws IOException {
      super(var1, var3, 0L);
      this.setValue(var2);
   }

   public MemoryAttribute(String var1, Charset var2) {
      super(var1, var2, 0L);
   }

   public void addContent(ByteBuf var1, boolean var2) throws IOException {
      int var3 = var1.readableBytes();
      long var6 = this.size;
      long var4 = (long)var3;
      this.checkSize(var6 + var4);
      if (this.definedSize > 0L && this.definedSize < this.size + var4) {
         this.definedSize = this.size + var4;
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

   public InterfaceHttpData.HttpDataType getHttpDataType() {
      return InterfaceHttpData.HttpDataType.Attribute;
   }

   public String getValue() {
      return this.getByteBuf().toString(this.getCharset());
   }

   public int hashCode() {
      return this.getName().hashCode();
   }

   public Attribute replace(ByteBuf var1) {
      MemoryAttribute var2 = new MemoryAttribute(this.getName());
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
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getName());
      var1.append('=');
      var1.append(this.getValue());
      return var1.toString();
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
