package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.DecoderConfigDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.SLConfigDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class MP3TrackImpl extends AbstractTrack {
   private static final int[] BIT_RATE;
   private static final int ES_OBJECT_TYPE_INDICATION = 107;
   private static final int ES_STREAM_TYPE = 5;
   private static final int MPEG_L3 = 1;
   private static final int MPEG_V1 = 3;
   private static final int SAMPLES_PER_FRAME = 1152;
   private static final int[] SAMPLE_RATE;
   long avgBitRate;
   private final DataSource dataSource;
   private long[] durations;
   MP3Header firstHeader;
   long maxBitRate;
   SampleDescriptionBox sampleDescriptionBox;
   private List<Sample> samples;
   TrackMetaData trackMetaData;

   static {
      int[] var0 = new int[]{44100, 48000, 32000, 0};
      SAMPLE_RATE = var0;
      var0 = new int[]{0, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 0};
      BIT_RATE = var0;
   }

   public MP3TrackImpl(DataSource var1) throws IOException {
      this(var1, "eng");
   }

   public MP3TrackImpl(DataSource var1, String var2) throws IOException {
      super(var1.toString());
      this.trackMetaData = new TrackMetaData();
      this.dataSource = var1;
      this.samples = new LinkedList();
      MP3Header var19 = this.readSamples(var1);
      this.firstHeader = var19;
      double var3 = (double)var19.sampleRate / 1152.0;
      double var7 = (double)this.samples.size() / var3;
      LinkedList var16 = new LinkedList();
      Iterator var20 = this.samples.iterator();
      long var11 = 0L;

      while(true) {
         int var9;
         long var13;
         do {
            boolean var15 = var20.hasNext();
            var9 = 0;
            if (!var15) {
               this.avgBitRate = (long)((int)((double)(var11 * 8L) / var7));
               this.sampleDescriptionBox = new SampleDescriptionBox();
               AudioSampleEntry var21 = new AudioSampleEntry("mp4a");
               var21.setChannelCount(this.firstHeader.channelCount);
               var21.setSampleRate((long)this.firstHeader.sampleRate);
               var21.setDataReferenceIndex(1);
               var21.setSampleSize(16);
               ESDescriptorBox var23 = new ESDescriptorBox();
               ESDescriptor var24 = new ESDescriptor();
               var24.setEsId(0);
               SLConfigDescriptor var18 = new SLConfigDescriptor();
               var18.setPredefined(2);
               var24.setSlConfigDescriptor(var18);
               DecoderConfigDescriptor var25 = new DecoderConfigDescriptor();
               var25.setObjectTypeIndication(107);
               var25.setStreamType(5);
               var25.setMaxBitRate(this.maxBitRate);
               var25.setAvgBitRate(this.avgBitRate);
               var24.setDecoderConfigDescriptor(var25);
               var23.setData(var24.serialize());
               var21.addBox(var23);
               this.sampleDescriptionBox.addBox(var21);
               this.trackMetaData.setCreationTime(new Date());
               this.trackMetaData.setModificationTime(new Date());
               this.trackMetaData.setLanguage(var2);
               this.trackMetaData.setVolume(1.0F);
               this.trackMetaData.setTimescale((long)this.firstHeader.sampleRate);
               long[] var22 = new long[this.samples.size()];
               this.durations = var22;
               Arrays.fill(var22, 1152L);
               return;
            }

            int var10 = (int)((Sample)var20.next()).getSize();
            var13 = var11 + (long)var10;
            var16.add(var10);

            while((double)var16.size() > var3) {
               var16.pop();
            }

            var11 = var13;
         } while(var16.size() != (int)var3);

         for(Iterator var17 = var16.iterator(); var17.hasNext(); var9 += (Integer)var17.next()) {
         }

         double var5 = (double)var9 * 8.0 / (double)var16.size() * var3;
         var11 = var13;
         if (var5 > (double)this.maxBitRate) {
            this.maxBitRate = (long)((int)var5);
            var11 = var13;
         }
      }
   }

   private MP3Header readMP3Header(DataSource var1) throws IOException {
      MP3Header var4 = new MP3Header(this);
      ByteBuffer var5 = ByteBuffer.allocate(4);

      while(var5.position() < 4) {
         if (var1.read(var5) == -1) {
            return null;
         }
      }

      byte var3 = var5.get(0);
      byte var2 = 2;
      if (var3 == 84 && var5.get(1) == 65 && var5.get(2) == 71) {
         return null;
      } else {
         BitReaderBuffer var6 = new BitReaderBuffer((ByteBuffer)var5.rewind());
         if (var6.readBits(11) == 2047) {
            var4.mpegVersion = var6.readBits(2);
            if (var4.mpegVersion == 3) {
               var4.layer = var6.readBits(2);
               if (var4.layer == 1) {
                  var4.protectionAbsent = var6.readBits(1);
                  var4.bitRateIndex = var6.readBits(4);
                  var4.bitRate = BIT_RATE[var4.bitRateIndex];
                  if (var4.bitRate != 0) {
                     var4.sampleFrequencyIndex = var6.readBits(2);
                     var4.sampleRate = SAMPLE_RATE[var4.sampleFrequencyIndex];
                     if (var4.sampleRate != 0) {
                        var4.padding = var6.readBits(1);
                        var6.readBits(1);
                        var4.channelMode = var6.readBits(2);
                        if (var4.channelMode == 3) {
                           var2 = 1;
                        }

                        var4.channelCount = var2;
                        return var4;
                     } else {
                        throw new IOException("Unexpected (reserved) sample rate frequency");
                     }
                  } else {
                     throw new IOException("Unexpected (free/bad) bit rate");
                  }
               } else {
                  throw new IOException("Expected Layer III");
               }
            } else {
               throw new IOException("Expected MPEG Version 1 (ISO/IEC 11172-3)");
            }
         } else {
            throw new IOException("Expected Start Word 0x7ff");
         }
      }
   }

   private MP3Header readSamples(DataSource var1) throws IOException {
      MP3Header var5 = null;

      while(true) {
         long var2 = var1.position();
         MP3Header var6 = this.readMP3Header(var1);
         if (var6 == null) {
            return var5;
         }

         MP3Header var4 = var5;
         if (var5 == null) {
            var4 = var6;
         }

         var1.position(var2);
         ByteBuffer var7 = ByteBuffer.allocate(var6.getFrameLength());
         var1.read(var7);
         var7.rewind();
         this.samples.add(new SampleImpl(var7));
         var5 = var4;
      }
   }

   public void close() throws IOException {
      this.dataSource.close();
   }

   public String getHandler() {
      return "soun";
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.sampleDescriptionBox;
   }

   public long[] getSampleDurations() {
      return this.durations;
   }

   public List<Sample> getSamples() {
      return this.samples;
   }

   public TrackMetaData getTrackMetaData() {
      return this.trackMetaData;
   }

   public String toString() {
      return "MP3TrackImpl";
   }

   class MP3Header {
      int bitRate;
      int bitRateIndex;
      int channelCount;
      int channelMode;
      int layer;
      int mpegVersion;
      int padding;
      int protectionAbsent;
      int sampleFrequencyIndex;
      int sampleRate;
      final MP3TrackImpl this$0;

      MP3Header(MP3TrackImpl var1) {
         this.this$0 = var1;
      }

      int getFrameLength() {
         return this.bitRate * 144 / this.sampleRate + this.padding;
      }
   }
}
