package com.googlecode.mp4parser.authoring.tracks.mjpeg;

import com.coremedia.iso.Hex;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Edit;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ObjectDescriptorFactory;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.nio.channels.FileChannel.MapMode;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.imageio.ImageIO;

public class OneJpegPerIframe extends AbstractTrack {
   File[] jpegs;
   long[] sampleDurations;
   SampleDescriptionBox stsd;
   long[] syncSamples;
   TrackMetaData trackMetaData = new TrackMetaData();

   public OneJpegPerIframe(String var1, File[] var2, Track var3) throws IOException {
      super(var1);
      this.jpegs = var2;
      if (var3.getSyncSamples().length != var2.length) {
         StringBuilder var25 = new StringBuilder("Number of sync samples doesn't match the number of stills (");
         var25.append(var3.getSyncSamples().length);
         var25.append(" vs. ");
         var25.append(var2.length);
         var25.append(")");
         throw new RuntimeException(var25.toString());
      } else {
         BufferedImage var19 = ImageIO.read(var2[0]);
         this.trackMetaData.setWidth((double)var19.getWidth());
         this.trackMetaData.setHeight((double)var19.getHeight());
         this.trackMetaData.setTimescale(var3.getTrackMetaData().getTimescale());
         long[] var20 = var3.getSampleDurations();
         long[] var18 = var3.getSyncSamples();
         this.sampleDurations = new long[var18.length];
         long var16 = 0L;
         boolean var11 = true;
         long var12 = 0L;
         int var8 = 1;

         int var9;
         int var10;
         for(var9 = 1; var8 < var20.length; var9 = var10) {
            var10 = var9;
            long var14 = var12;
            if (var9 < var18.length) {
               var10 = var9;
               var14 = var12;
               if ((long)var8 == var18[var9]) {
                  this.sampleDurations[var9 - 1] = var12;
                  var10 = var9 + 1;
                  var14 = 0L;
               }
            }

            var12 = var14 + var20[var8];
            ++var8;
         }

         var20 = this.sampleDurations;
         var20[var20.length - 1] = var12;
         this.stsd = new SampleDescriptionBox();
         VisualSampleEntry var28 = new VisualSampleEntry("mp4v");
         this.stsd.addBox(var28);
         ESDescriptorBox var21 = new ESDescriptorBox();
         var21.setData(ByteBuffer.wrap(Hex.decodeHex("038080801B000100048080800D6C11000000000A1CB4000A1CB4068080800102")));
         var21.setEsDescriptor((ESDescriptor)ObjectDescriptorFactory.createFrom(-1, ByteBuffer.wrap(Hex.decodeHex("038080801B000100048080800D6C11000000000A1CB4000A1CB4068080800102"))));
         var28.addBox(var21);
         this.syncSamples = new long[var2.length];
         var8 = 0;

         while(true) {
            var20 = this.syncSamples;
            if (var8 >= var20.length) {
               Iterator var23 = var3.getEdits().iterator();
               double var4 = 0.0;
               boolean var26 = true;
               boolean var27 = var11;

               while(var23.hasNext()) {
                  Edit var22 = (Edit)var23.next();
                  if (var22.getMediaTime() == -1L && !var27) {
                     throw new RuntimeException("Cannot accept edit list for processing (1)");
                  }

                  if (var22.getMediaTime() >= 0L && !var26) {
                     throw new RuntimeException("Cannot accept edit list for processing (2)");
                  }

                  if (var22.getMediaTime() == -1L) {
                     var4 += var22.getSegmentDuration();
                  } else {
                     var4 -= (double)var22.getMediaTime() / (double)var22.getTimeScale();
                     var26 = false;
                     var27 = false;
                  }
               }

               double var6 = var4;
               if (var3.getCompositionTimeEntries() != null) {
                  var6 = var4;
                  if (var3.getCompositionTimeEntries().size() > 0) {
                     int[] var24 = CompositionTimeToSample.blowupCompositionTimes(var3.getCompositionTimeEntries());
                     var8 = 0;

                     for(var12 = var16; var8 < var24.length && var8 < 50; ++var8) {
                        var24[var8] = (int)((long)var24[var8] + var12);
                        var12 += var3.getSampleDurations()[var8];
                     }

                     Arrays.sort(var24);
                     var6 = var4 + (double)var24[0] / (double)var3.getTrackMetaData().getTimescale();
                  }
               }

               if (var6 < 0.0) {
                  this.getEdits().add(new Edit((long)(-var6 * (double)this.getTrackMetaData().getTimescale()), this.getTrackMetaData().getTimescale(), 1.0, (double)this.getDuration() / (double)this.getTrackMetaData().getTimescale()));
               } else if (var6 > 0.0) {
                  this.getEdits().add(new Edit(-1L, this.getTrackMetaData().getTimescale(), 1.0, var6));
                  this.getEdits().add(new Edit(0L, this.getTrackMetaData().getTimescale(), 1.0, (double)this.getDuration() / (double)this.getTrackMetaData().getTimescale()));
               }

               return;
            }

            var9 = var8 + 1;
            var20[var8] = (long)var9;
            var8 = var9;
         }
      }
   }

   public void close() throws IOException {
   }

   public String getHandler() {
      return "vide";
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.stsd;
   }

   public long[] getSampleDurations() {
      return this.sampleDurations;
   }

   public List<Sample> getSamples() {
      return new AbstractList<Sample>(this) {
         final OneJpegPerIframe this$0;

         {
            this.this$0 = var1;
         }

         public Sample get(int var1) {
            return new Sample(this, var1) {
               ByteBuffer sample;
               final <undefinedtype> this$1;
               private final int val$index;

               {
                  this.this$1 = var1;
                  this.val$index = var2;
                  this.sample = null;
               }

               public ByteBuffer asByteBuffer() {
                  if (this.sample == null) {
                     try {
                        RandomAccessFile var1 = new RandomAccessFile(this.this$1.this$0.jpegs[this.val$index], "r");
                        this.sample = var1.getChannel().map(MapMode.READ_ONLY, 0L, var1.length());
                     } catch (IOException var2) {
                        throw new RuntimeException(var2);
                     }
                  }

                  return this.sample;
               }

               public long getSize() {
                  return this.this$1.this$0.jpegs[this.val$index].length();
               }

               public void writeTo(WritableByteChannel var1) throws IOException {
                  RandomAccessFile var2 = new RandomAccessFile(this.this$1.this$0.jpegs[this.val$index], "r");
                  var2.getChannel().transferTo(0L, var2.length(), var1);
                  var2.close();
               }
            };
         }

         public int size() {
            return this.this$0.jpegs.length;
         }
      };
   }

   public long[] getSyncSamples() {
      return this.syncSamples;
   }

   public TrackMetaData getTrackMetaData() {
      return this.trackMetaData;
   }
}
