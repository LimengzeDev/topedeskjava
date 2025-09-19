package com.coremedia.iso.boxes.mdat;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.DataSource;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public final class MediaDataBox implements Box {
   public static final String TYPE = "mdat";
   private DataSource dataSource;
   private long offset;
   Container parent;
   private long size;

   private static void transfer(DataSource var0, long var1, long var3, WritableByteChannel var5) throws IOException {
      for(long var6 = 0L; var6 < var3; var6 += var0.transferTo(var1 + var6, Math.min(67076096L, var3 - var6), var5)) {
      }

   }

   public void getBox(WritableByteChannel var1) throws IOException {
      transfer(this.dataSource, this.offset, this.size, var1);
   }

   public long getOffset() {
      return this.offset;
   }

   public Container getParent() {
      return this.parent;
   }

   public long getSize() {
      return this.size;
   }

   public String getType() {
      return "mdat";
   }

   public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
      this.offset = var1.position() - (long)var2.remaining();
      this.dataSource = var1;
      this.size = (long)var2.remaining() + var3;
      var1.position(var1.position() + var3);
   }

   public void setParent(Container var1) {
      this.parent = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("MediaDataBox{size=");
      var1.append(this.size);
      var1.append('}');
      return var1.toString();
   }
}
