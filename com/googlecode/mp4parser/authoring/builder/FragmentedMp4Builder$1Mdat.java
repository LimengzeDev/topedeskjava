package com.googlecode.mp4parser.authoring.builder;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Iterator;

class FragmentedMp4Builder$1Mdat implements Box {
   Container parent;
   long size_;
   final FragmentedMp4Builder this$0;
   private final long val$endSample;
   private final long val$startSample;
   private final Track val$track;

   FragmentedMp4Builder$1Mdat(FragmentedMp4Builder var1, long var2, long var4, Track var6) {
      this.this$0 = var1;
      this.val$startSample = var2;
      this.val$endSample = var4;
      this.val$track = var6;
      this.size_ = -1L;
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      ByteBuffer var2 = ByteBuffer.allocate(8);
      IsoTypeWriter.writeUInt32(var2, (long)CastUtils.l2i(this.getSize()));
      var2.put(IsoFile.fourCCtoBytes(this.getType()));
      var2.rewind();
      var1.write(var2);
      Iterator var3 = this.this$0.getSamples(this.val$startSample, this.val$endSample, this.val$track).iterator();

      while(var3.hasNext()) {
         ((Sample)var3.next()).writeTo(var1);
      }

   }

   public long getOffset() {
      throw new RuntimeException("Doesn't have any meaning for programmatically created boxes");
   }

   public Container getParent() {
      return this.parent;
   }

   public long getSize() {
      long var1 = this.size_;
      if (var1 != -1L) {
         return var1;
      } else {
         var1 = 8L;

         for(Iterator var3 = this.this$0.getSamples(this.val$startSample, this.val$endSample, this.val$track).iterator(); var3.hasNext(); var1 += ((Sample)var3.next()).getSize()) {
         }

         this.size_ = var1;
         return var1;
      }
   }

   public String getType() {
      return "mdat";
   }

   public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
   }

   public void setParent(Container var1) {
      this.parent = var1;
   }
}
