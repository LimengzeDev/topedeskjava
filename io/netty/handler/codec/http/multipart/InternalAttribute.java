package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.AbstractReferenceCounted;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

final class InternalAttribute extends AbstractReferenceCounted implements InterfaceHttpData {
   private final Charset charset;
   private int size;
   private final List<ByteBuf> value = new ArrayList();

   InternalAttribute(Charset var1) {
      this.charset = var1;
   }

   public void addValue(String var1) {
      Objects.requireNonNull(var1, "value");
      ByteBuf var2 = Unpooled.copiedBuffer((CharSequence)var1, this.charset);
      this.value.add(var2);
      this.size += var2.readableBytes();
   }

   public void addValue(String var1, int var2) {
      Objects.requireNonNull(var1, "value");
      ByteBuf var3 = Unpooled.copiedBuffer((CharSequence)var1, this.charset);
      this.value.add(var2, var3);
      this.size += var3.readableBytes();
   }

   public int compareTo(InterfaceHttpData var1) {
      if (var1 instanceof InternalAttribute) {
         return this.compareTo((InternalAttribute)var1);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot compare ");
         var2.append(this.getHttpDataType());
         var2.append(" with ");
         var2.append(var1.getHttpDataType());
         throw new ClassCastException(var2.toString());
      }
   }

   public int compareTo(InternalAttribute var1) {
      return this.getName().compareToIgnoreCase(var1.getName());
   }

   protected void deallocate() {
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof InternalAttribute)) {
         return false;
      } else {
         InternalAttribute var2 = (InternalAttribute)var1;
         return this.getName().equalsIgnoreCase(var2.getName());
      }
   }

   public InterfaceHttpData.HttpDataType getHttpDataType() {
      return InterfaceHttpData.HttpDataType.InternalAttribute;
   }

   public String getName() {
      return "InternalAttribute";
   }

   public int hashCode() {
      return this.getName().hashCode();
   }

   public InterfaceHttpData retain() {
      Iterator var1 = this.value.iterator();

      while(var1.hasNext()) {
         ((ByteBuf)var1.next()).retain();
      }

      return this;
   }

   public InterfaceHttpData retain(int var1) {
      Iterator var2 = this.value.iterator();

      while(var2.hasNext()) {
         ((ByteBuf)var2.next()).retain(var1);
      }

      return this;
   }

   public void setValue(String var1, int var2) {
      Objects.requireNonNull(var1, "value");
      ByteBuf var4 = Unpooled.copiedBuffer((CharSequence)var1, this.charset);
      ByteBuf var3 = (ByteBuf)this.value.set(var2, var4);
      if (var3 != null) {
         this.size -= var3.readableBytes();
         var3.release();
      }

      this.size += var4.readableBytes();
   }

   public int size() {
      return this.size;
   }

   public ByteBuf toByteBuf() {
      return Unpooled.compositeBuffer().addComponents((Iterable)this.value).writerIndex(this.size()).readerIndex(0);
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      Iterator var1 = this.value.iterator();

      while(var1.hasNext()) {
         var2.append(((ByteBuf)var1.next()).toString(this.charset));
      }

      return var2.toString();
   }

   public InterfaceHttpData touch() {
      Iterator var1 = this.value.iterator();

      while(var1.hasNext()) {
         ((ByteBuf)var1.next()).touch();
      }

      return this;
   }

   public InterfaceHttpData touch(Object var1) {
      Iterator var2 = this.value.iterator();

      while(var2.hasNext()) {
         ((ByteBuf)var2.next()).touch(var1);
      }

      return this;
   }
}
