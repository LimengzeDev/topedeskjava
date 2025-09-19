package com.googlecode.mp4parser;

import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public class MemoryDataSourceImpl implements DataSource {
   ByteBuffer data;

   public MemoryDataSourceImpl(ByteBuffer var1) {
      this.data = var1;
   }

   public MemoryDataSourceImpl(byte[] var1) {
      this.data = ByteBuffer.wrap(var1);
   }

   public void close() throws IOException {
   }

   public ByteBuffer map(long var1, long var3) throws IOException {
      int var5 = this.data.position();
      this.data.position(CastUtils.l2i(var1));
      ByteBuffer var6 = this.data.slice();
      var6.limit(CastUtils.l2i(var3));
      this.data.position(var5);
      return var6;
   }

   public long position() throws IOException {
      return (long)this.data.position();
   }

   public void position(long var1) throws IOException {
      this.data.position(CastUtils.l2i(var1));
   }

   public int read(ByteBuffer var1) throws IOException {
      if (this.data.remaining() == 0 && var1.remaining() != 0) {
         return -1;
      } else {
         int var2 = Math.min(var1.remaining(), this.data.remaining());
         if (var1.hasArray()) {
            var1.put(this.data.array(), this.data.position(), var2);
            var1 = this.data;
            var1.position(var1.position() + var2);
         } else {
            byte[] var3 = new byte[var2];
            this.data.get(var3);
            var1.put(var3);
         }

         return var2;
      }
   }

   public long size() throws IOException {
      return (long)this.data.capacity();
   }

   public long transferTo(long var1, long var3, WritableByteChannel var5) throws IOException {
      return (long)var5.write((ByteBuffer)((ByteBuffer)this.data.position(CastUtils.l2i(var1))).slice().limit(CastUtils.l2i(var3)));
   }
}
