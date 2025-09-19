package com.googlecode.mp4parser.authoring;

import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public class SampleImpl implements Sample {
   private ByteBuffer[] data;
   private final long offset;
   private final Container parent;
   private final long size;

   public SampleImpl(long var1, long var3, Container var5) {
      this.offset = var1;
      this.size = var3;
      this.data = null;
      this.parent = var5;
   }

   public SampleImpl(long var1, long var3, ByteBuffer var5) {
      this.offset = var1;
      this.size = var3;
      this.data = new ByteBuffer[]{var5};
      this.parent = null;
   }

   public SampleImpl(ByteBuffer var1) {
      this.offset = -1L;
      this.size = (long)var1.limit();
      this.data = new ByteBuffer[]{var1};
      this.parent = null;
   }

   public SampleImpl(ByteBuffer[] var1) {
      this.offset = -1L;
      int var4 = var1.length;
      int var2 = 0;

      int var3;
      for(var3 = 0; var2 < var4; ++var2) {
         var3 += var1[var2].remaining();
      }

      this.size = (long)var3;
      this.data = var1;
      this.parent = null;
   }

   public ByteBuffer asByteBuffer() {
      this.ensureData();
      ByteBuffer var4 = ByteBuffer.wrap(new byte[CastUtils.l2i(this.size)]);
      ByteBuffer[] var3 = this.data;
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var4.put(var3[var1].duplicate());
      }

      var4.rewind();
      return var4;
   }

   protected void ensureData() {
      if (this.data == null) {
         Container var1 = this.parent;
         if (var1 != null) {
            try {
               this.data = new ByteBuffer[]{var1.getByteBuffer(this.offset, this.size)};
            } catch (IOException var3) {
               StringBuilder var2 = new StringBuilder("couldn't read sample ");
               var2.append(this);
               throw new RuntimeException(var2.toString(), var3);
            }
         } else {
            StringBuilder var4 = new StringBuilder("Missing parent container, can't read sample ");
            var4.append(this);
            throw new RuntimeException(var4.toString());
         }
      }
   }

   public long getSize() {
      return this.size;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SampleImpl");
      var1.append("{offset=");
      var1.append(this.offset);
      var1.append("{size=");
      var1.append(this.size);
      var1.append('}');
      return var1.toString();
   }

   public void writeTo(WritableByteChannel var1) throws IOException {
      this.ensureData();
      ByteBuffer[] var4 = this.data;
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var1.write(var4[var2].duplicate());
      }

   }
}
