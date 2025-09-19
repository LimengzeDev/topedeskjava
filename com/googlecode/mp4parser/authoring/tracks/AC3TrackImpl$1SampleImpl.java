package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.Sample;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

class AC3TrackImpl$1SampleImpl implements Sample {
   private final DataSource dataSource;
   private final long size;
   private final long start;
   final AC3TrackImpl this$0;

   public AC3TrackImpl$1SampleImpl(AC3TrackImpl var1, long var2, long var4, DataSource var6) {
      this.this$0 = var1;
      this.start = var2;
      this.size = var4;
      this.dataSource = var6;
   }

   public ByteBuffer asByteBuffer() {
      try {
         ByteBuffer var1 = this.dataSource.map(this.start, this.size);
         return var1;
      } catch (IOException var2) {
         throw new RuntimeException(var2);
      }
   }

   public long getSize() {
      return this.size;
   }

   public void writeTo(WritableByteChannel var1) throws IOException {
      this.dataSource.transferTo(this.start, this.size, var1);
   }
}
