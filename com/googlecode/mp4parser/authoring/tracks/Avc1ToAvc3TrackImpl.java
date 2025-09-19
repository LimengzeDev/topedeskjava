package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriterVariable;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.MemoryDataSourceImpl;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.WrappingTrack;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Path;
import com.mp4parser.iso14496.part15.AvcConfigurationBox;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Avc1ToAvc3TrackImpl extends WrappingTrack {
   AvcConfigurationBox avcC;
   List<Sample> samples;
   SampleDescriptionBox stsd;

   public Avc1ToAvc3TrackImpl(Track var1) throws IOException {
      super(var1);
      if ("avc1".equals(var1.getSampleDescriptionBox().getSampleEntry().getType())) {
         ByteArrayOutputStream var2 = new ByteArrayOutputStream();
         var1.getSampleDescriptionBox().getBox(Channels.newChannel(var2));
         SampleDescriptionBox var3 = (SampleDescriptionBox)Path.getPath((Container)(new IsoFile(new MemoryDataSourceImpl(var2.toByteArray()))), "stsd");
         this.stsd = var3;
         ((VisualSampleEntry)var3.getSampleEntry()).setType("avc3");
         this.avcC = (AvcConfigurationBox)Path.getPath((AbstractContainerBox)this.stsd, "avc./avcC");
         this.samples = new ReplaceSyncSamplesList(this, var1.getSamples());
      } else {
         throw new RuntimeException("Only avc1 tracks can be converted to avc3 tracks");
      }
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.stsd;
   }

   public List<Sample> getSamples() {
      return this.samples;
   }

   private class ReplaceSyncSamplesList extends AbstractList<Sample> {
      List<Sample> parentSamples;
      final Avc1ToAvc3TrackImpl this$0;

      public ReplaceSyncSamplesList(Avc1ToAvc3TrackImpl var1, List var2) {
         this.this$0 = var1;
         this.parentSamples = var2;
      }

      public Sample get(int var1) {
         if (Arrays.binarySearch(this.this$0.getSyncSamples(), (long)(var1 + 1)) >= 0) {
            int var2 = this.this$0.avcC.getLengthSizeMinusOne() + 1;
            return new Sample(this, ByteBuffer.allocate(var2), var2, (Sample)this.parentSamples.get(var1)) {
               final ReplaceSyncSamplesList this$1;
               private final ByteBuffer val$buf;
               private final int val$len;
               private final Sample val$orignalSample;

               {
                  this.this$1 = var1;
                  this.val$buf = var2;
                  this.val$len = var3;
                  this.val$orignalSample = var4;
               }

               public ByteBuffer asByteBuffer() {
                  Iterator var3 = this.this$1.this$0.avcC.getSequenceParameterSets().iterator();

                  int var1;
                  byte[] var2;
                  for(var1 = 0; var3.hasNext(); var1 += this.val$len + var2.length) {
                     var2 = (byte[])var3.next();
                  }

                  byte[] var7;
                  for(Iterator var5 = this.this$1.this$0.avcC.getSequenceParameterSetExts().iterator(); var5.hasNext(); var1 += this.val$len + var7.length) {
                     var7 = (byte[])var5.next();
                  }

                  for(var3 = this.this$1.this$0.avcC.getPictureParameterSets().iterator(); var3.hasNext(); var1 += this.val$len + var2.length) {
                     var2 = (byte[])var3.next();
                  }

                  ByteBuffer var6 = ByteBuffer.allocate(CastUtils.l2i(this.val$orignalSample.getSize()) + var1);
                  Iterator var4 = this.this$1.this$0.avcC.getSequenceParameterSets().iterator();

                  while(var4.hasNext()) {
                     var7 = (byte[])var4.next();
                     IsoTypeWriterVariable.write((long)var7.length, var6, this.val$len);
                     var6.put(var7);
                  }

                  var4 = this.this$1.this$0.avcC.getSequenceParameterSetExts().iterator();

                  while(var4.hasNext()) {
                     var7 = (byte[])var4.next();
                     IsoTypeWriterVariable.write((long)var7.length, var6, this.val$len);
                     var6.put(var7);
                  }

                  var4 = this.this$1.this$0.avcC.getPictureParameterSets().iterator();

                  while(var4.hasNext()) {
                     var7 = (byte[])var4.next();
                     IsoTypeWriterVariable.write((long)var7.length, var6, this.val$len);
                     var6.put(var7);
                  }

                  var6.put(this.val$orignalSample.asByteBuffer());
                  return (ByteBuffer)var6.rewind();
               }

               public long getSize() {
                  Iterator var2 = this.this$1.this$0.avcC.getSequenceParameterSets().iterator();

                  int var1;
                  byte[] var3;
                  for(var1 = 0; var2.hasNext(); var1 += this.val$len + var3.length) {
                     var3 = (byte[])var2.next();
                  }

                  byte[] var4;
                  for(Iterator var5 = this.this$1.this$0.avcC.getSequenceParameterSetExts().iterator(); var5.hasNext(); var1 += this.val$len + var4.length) {
                     var4 = (byte[])var5.next();
                  }

                  for(var2 = this.this$1.this$0.avcC.getPictureParameterSets().iterator(); var2.hasNext(); var1 += this.val$len + var3.length) {
                     var3 = (byte[])var2.next();
                  }

                  return this.val$orignalSample.getSize() + (long)var1;
               }

               public void writeTo(WritableByteChannel var1) throws IOException {
                  Iterator var2 = this.this$1.this$0.avcC.getSequenceParameterSets().iterator();

                  while(var2.hasNext()) {
                     byte[] var3 = (byte[])var2.next();
                     IsoTypeWriterVariable.write((long)var3.length, (ByteBuffer)this.val$buf.rewind(), this.val$len);
                     var1.write((ByteBuffer)this.val$buf.rewind());
                     var1.write(ByteBuffer.wrap(var3));
                  }

                  Iterator var5 = this.this$1.this$0.avcC.getSequenceParameterSetExts().iterator();

                  byte[] var4;
                  while(var5.hasNext()) {
                     var4 = (byte[])var5.next();
                     IsoTypeWriterVariable.write((long)var4.length, (ByteBuffer)this.val$buf.rewind(), this.val$len);
                     var1.write((ByteBuffer)this.val$buf.rewind());
                     var1.write(ByteBuffer.wrap(var4));
                  }

                  var5 = this.this$1.this$0.avcC.getPictureParameterSets().iterator();

                  while(var5.hasNext()) {
                     var4 = (byte[])var5.next();
                     IsoTypeWriterVariable.write((long)var4.length, (ByteBuffer)this.val$buf.rewind(), this.val$len);
                     var1.write((ByteBuffer)this.val$buf.rewind());
                     var1.write(ByteBuffer.wrap(var4));
                  }

                  this.val$orignalSample.writeTo(var1);
               }
            };
         } else {
            return (Sample)this.parentSamples.get(var1);
         }
      }

      public int size() {
         return this.parentSamples.size();
      }
   }
}
