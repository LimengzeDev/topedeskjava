package com.googlecode.mp4parser.authoring.samples;

import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.SampleSizeBox;
import com.coremedia.iso.boxes.SampleToChunkBox;
import com.coremedia.iso.boxes.TrackBox;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Logger;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class DefaultMp4SampleList extends AbstractList<Sample> {
   private static final Logger LOG = Logger.getLogger(DefaultMp4SampleList.class);
   SoftReference<ByteBuffer>[] cache = null;
   int[] chunkNumsStartSampleNum;
   long[] chunkOffsets;
   long[] chunkSizes;
   int lastChunk;
   long[][] sampleOffsetsWithinChunks;
   SampleSizeBox ssb;
   Container topLevel;
   TrackBox trackBox = null;

   public DefaultMp4SampleList(long var1, Container var3) {
      byte var10 = 0;
      this.lastChunk = 0;
      this.topLevel = var3;
      Iterator var17 = ((MovieBox)var3.getBoxes(MovieBox.class).get(0)).getBoxes(TrackBox.class).iterator();

      while(var17.hasNext()) {
         TrackBox var16 = (TrackBox)var17.next();
         if (var16.getTrackHeaderBox().getTrackId() == var1) {
            this.trackBox = var16;
         }
      }

      TrackBox var18 = this.trackBox;
      if (var18 == null) {
         StringBuilder var24 = new StringBuilder("This MP4 does not contain track ");
         var24.append(var1);
         throw new RuntimeException(var24.toString());
      } else {
         long[] var19 = var18.getSampleTableBox().getChunkOffsetBox().getChunkOffsets();
         this.chunkOffsets = var19;
         this.chunkSizes = new long[var19.length];
         SoftReference[] var20 = new SoftReference[var19.length];
         this.cache = var20;
         Arrays.fill(var20, new SoftReference((Object)null));
         this.sampleOffsetsWithinChunks = new long[this.chunkOffsets.length][];
         this.ssb = this.trackBox.getSampleTableBox().getSampleSizeBox();
         List var21 = this.trackBox.getSampleTableBox().getSampleToChunkBox().getEntries();
         SampleToChunkBox.Entry[] var22 = (SampleToChunkBox.Entry[])var21.toArray(new SampleToChunkBox.Entry[var21.size()]);
         SampleToChunkBox.Entry var25 = var22[0];
         long var14 = var25.getFirstChunk();
         int var4 = CastUtils.l2i(var25.getSamplesPerChunk());
         int var13 = this.size();
         int var5 = 0;
         int var8 = 1;
         int var6 = 0;
         int var7 = 1;

         int var9;
         int var11;
         int var12;
         do {
            var11 = var5 + 1;
            var5 = var4;
            var1 = var14;
            var9 = var8;
            if ((long)var11 == var14) {
               if (var22.length > var8) {
                  var25 = var22[var8];
                  var5 = CastUtils.l2i(var25.getSamplesPerChunk());
                  var1 = var25.getFirstChunk();
                  var9 = var8 + 1;
                  var6 = var4;
               } else {
                  var5 = -1;
                  var1 = Long.MAX_VALUE;
                  var6 = var4;
                  var9 = var8;
               }
            }

            this.sampleOffsetsWithinChunks[var11 - 1] = new long[var6];
            var12 = var7 + var6;
            var4 = var5;
            var5 = var11;
            var14 = var1;
            var8 = var9;
            var7 = var12;
         } while(var12 <= var13);

         this.chunkNumsStartSampleNum = new int[var11 + 1];
         var25 = var22[0];
         var14 = var25.getFirstChunk();
         var4 = CastUtils.l2i(var25.getSamplesPerChunk());
         var5 = 0;
         var7 = 1;
         var8 = 1;
         var6 = 0;

         while(true) {
            int[] var26 = this.chunkNumsStartSampleNum;
            var11 = var5 + 1;
            var26[var5] = var7;
            var5 = var4;
            var1 = var14;
            var9 = var8;
            if ((long)var11 == var14) {
               if (var22.length > var8) {
                  var25 = var22[var8];
                  var5 = CastUtils.l2i(var25.getSamplesPerChunk());
                  var1 = var25.getFirstChunk();
                  var9 = var8 + 1;
                  var6 = var4;
               } else {
                  var5 = -1;
                  var1 = Long.MAX_VALUE;
                  var6 = var4;
                  var9 = var8;
               }
            }

            var8 = var7 + var6;
            if (var8 > var13) {
               this.chunkNumsStartSampleNum[var11] = Integer.MAX_VALUE;
               var1 = 0L;
               var4 = 1;

               for(var5 = var10; (long)var4 <= this.ssb.getSampleCount(); ++var4) {
                  while(var4 == this.chunkNumsStartSampleNum[var5]) {
                     ++var5;
                     var1 = 0L;
                  }

                  long[] var27 = this.chunkSizes;
                  var7 = var5 - 1;
                  var14 = var27[var7];
                  SampleSizeBox var23 = this.ssb;
                  var6 = var4 - 1;
                  var27[var7] = var14 + var23.getSampleSizeAtIndex(var6);
                  this.sampleOffsetsWithinChunks[var7][var4 - this.chunkNumsStartSampleNum[var7]] = var1;
                  var1 += this.ssb.getSampleSizeAtIndex(var6);
               }

               return;
            }

            var4 = var5;
            var5 = var11;
            var14 = var1;
            var7 = var8;
            var8 = var9;
         }
      }
   }

   // $FF: synthetic method
   static Logger access$1() {
      return LOG;
   }

   public Sample get(int var1) {
      if ((long)var1 < this.ssb.getSampleCount()) {
         return new SampleImpl(this, var1);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   int getChunkForSample(int var1) {
      synchronized(this){}
      ++var1;

      Throwable var10000;
      label526: {
         int var2;
         int[] var4;
         boolean var10001;
         try {
            var4 = this.chunkNumsStartSampleNum;
            var2 = this.lastChunk;
         } catch (Throwable var60) {
            var10000 = var60;
            var10001 = false;
            break label526;
         }

         int var3;
         if (var1 >= var4[var2]) {
            var3 = var4[var2 + 1];
            if (var1 < var3) {
               return var2;
            }
         }

         if (var1 < var4[var2]) {
            label506: {
               try {
                  this.lastChunk = 0;
               } catch (Throwable var56) {
                  var10000 = var56;
                  var10001 = false;
                  break label506;
               }

               while(true) {
                  try {
                     var4 = this.chunkNumsStartSampleNum;
                     var3 = this.lastChunk;
                  } catch (Throwable var55) {
                     var10000 = var55;
                     var10001 = false;
                     break;
                  }

                  var2 = var4[var3 + 1];
                  if (var2 > var1) {
                     return var3;
                  }

                  try {
                     this.lastChunk = var3 + 1;
                  } catch (Throwable var54) {
                     var10000 = var54;
                     var10001 = false;
                     break;
                  }
               }
            }
         } else {
            label517: {
               try {
                  this.lastChunk = var2 + 1;
               } catch (Throwable var59) {
                  var10000 = var59;
                  var10001 = false;
                  break label517;
               }

               while(true) {
                  try {
                     var4 = this.chunkNumsStartSampleNum;
                     var3 = this.lastChunk;
                  } catch (Throwable var58) {
                     var10000 = var58;
                     var10001 = false;
                     break;
                  }

                  var2 = var4[var3 + 1];
                  if (var2 > var1) {
                     return var3;
                  }

                  try {
                     this.lastChunk = var3 + 1;
                  } catch (Throwable var57) {
                     var10000 = var57;
                     var10001 = false;
                     break;
                  }
               }
            }
         }
      }

      Throwable var61 = var10000;
      throw var61;
   }

   public int size() {
      return CastUtils.l2i(this.trackBox.getSampleTableBox().getSampleSizeBox().getSampleCount());
   }

   class SampleImpl implements Sample {
      private int index;
      final DefaultMp4SampleList this$0;

      public SampleImpl(DefaultMp4SampleList var1, int var2) {
         this.this$0 = var1;
         this.index = var2;
      }

      public ByteBuffer asByteBuffer() {
         // $FF: Couldn't be decompiled
      }

      public long getSize() {
         return this.this$0.ssb.getSampleSizeAtIndex(this.index);
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("Sample(index: ");
         var1.append(this.index);
         var1.append(" size: ");
         var1.append(this.this$0.ssb.getSampleSizeAtIndex(this.index));
         var1.append(")");
         return var1.toString();
      }

      public void writeTo(WritableByteChannel var1) throws IOException {
         var1.write(this.asByteBuffer());
      }
   }
}
