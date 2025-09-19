package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.AudioSpecificConfig;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.DecoderConfigDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.SLConfigDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class AACTrackImpl extends AbstractTrack {
   static Map<Integer, String> audioObjectTypes;
   public static Map<Integer, Integer> samplingFrequencyIndexMap;
   long avgBitRate;
   int bufferSizeDB;
   private DataSource dataSource;
   long[] decTimes;
   AdtsHeader firstHeader;
   private String lang;
   long maxBitRate;
   SampleDescriptionBox sampleDescriptionBox;
   private List<Sample> samples;
   TrackMetaData trackMetaData;

   static {
      HashMap var1 = new HashMap();
      audioObjectTypes = var1;
      Integer var0 = 1;
      var1.put(var0, "AAC Main");
      Map var2 = audioObjectTypes;
      Integer var16 = 2;
      var2.put(var16, "AAC LC (Low Complexity)");
      Map var3 = audioObjectTypes;
      Integer var17 = 3;
      var3.put(var17, "AAC SSR (Scalable Sample Rate)");
      Map var4 = audioObjectTypes;
      Integer var18 = 4;
      var4.put(var18, "AAC LTP (Long Term Prediction)");
      Map var5 = audioObjectTypes;
      Integer var19 = 5;
      var5.put(var19, "SBR (Spectral Band Replication)");
      Map var6 = audioObjectTypes;
      Integer var20 = 6;
      var6.put(var20, "AAC Scalable");
      Map var7 = audioObjectTypes;
      Integer var21 = 7;
      var7.put(var21, "TwinVQ");
      Map var8 = audioObjectTypes;
      Integer var22 = 8;
      var8.put(var22, "CELP (Code Excited Linear Prediction)");
      Map var9 = audioObjectTypes;
      Integer var23 = 9;
      var9.put(var23, "HXVC (Harmonic Vector eXcitation Coding)");
      Map var10 = audioObjectTypes;
      Integer var24 = 10;
      var10.put(var24, "Reserved");
      Map var11 = audioObjectTypes;
      Integer var25 = 11;
      var11.put(var25, "Reserved");
      audioObjectTypes.put(12, "TTSI (Text-To-Speech Interface)");
      audioObjectTypes.put(13, "Main Synthesis");
      audioObjectTypes.put(14, "Wavetable Synthesis");
      audioObjectTypes.put(15, "General MIDI");
      audioObjectTypes.put(16, "Algorithmic Synthesis and Audio Effects");
      audioObjectTypes.put(17, "ER (Error Resilient) AAC LC");
      audioObjectTypes.put(18, "Reserved");
      audioObjectTypes.put(19, "ER AAC LTP");
      audioObjectTypes.put(20, "ER AAC Scalable");
      audioObjectTypes.put(21, "ER TwinVQ");
      audioObjectTypes.put(22, "ER BSAC (Bit-Sliced Arithmetic Coding)");
      audioObjectTypes.put(23, "ER AAC LD (Low Delay)");
      audioObjectTypes.put(24, "ER CELP");
      audioObjectTypes.put(25, "ER HVXC");
      audioObjectTypes.put(26, "ER HILN (Harmonic and Individual Lines plus Noise)");
      audioObjectTypes.put(27, "ER Parametric");
      audioObjectTypes.put(28, "SSC (SinuSoidal Coding)");
      audioObjectTypes.put(29, "PS (Parametric Stereo)");
      audioObjectTypes.put(30, "MPEG Surround");
      audioObjectTypes.put(31, "(Escape value)");
      audioObjectTypes.put(32, "Layer-1");
      audioObjectTypes.put(33, "Layer-2");
      audioObjectTypes.put(34, "Layer-3");
      audioObjectTypes.put(35, "DST (Direct Stream Transfer)");
      audioObjectTypes.put(36, "ALS (Audio Lossless)");
      audioObjectTypes.put(37, "SLS (Scalable LosslesS)");
      audioObjectTypes.put(38, "SLS non-core");
      audioObjectTypes.put(39, "ER AAC ELD (Enhanced Low Delay)");
      audioObjectTypes.put(40, "SMR (Symbolic Music Representation) Simple");
      audioObjectTypes.put(41, "SMR Main");
      audioObjectTypes.put(42, "USAC (Unified Speech and Audio Coding) (no SBR)");
      audioObjectTypes.put(43, "SAOC (Spatial Audio Object Coding)");
      audioObjectTypes.put(44, "LD MPEG Surround");
      audioObjectTypes.put(45, "USAC");
      HashMap var13 = new HashMap();
      samplingFrequencyIndexMap = var13;
      Integer var12 = 96000;
      Integer var26 = 0;
      var13.put(var12, var26);
      Map var14 = samplingFrequencyIndexMap;
      Integer var27 = 88200;
      var14.put(var27, var0);
      Map var15 = samplingFrequencyIndexMap;
      Integer var28 = 64000;
      var15.put(var28, var16);
      samplingFrequencyIndexMap.put(48000, var17);
      samplingFrequencyIndexMap.put(44100, var18);
      samplingFrequencyIndexMap.put(32000, var19);
      samplingFrequencyIndexMap.put(24000, var20);
      samplingFrequencyIndexMap.put(22050, var21);
      samplingFrequencyIndexMap.put(16000, var22);
      samplingFrequencyIndexMap.put(12000, var23);
      samplingFrequencyIndexMap.put(11025, var24);
      samplingFrequencyIndexMap.put(8000, var25);
      samplingFrequencyIndexMap.put(var26, var12);
      samplingFrequencyIndexMap.put(var0, var27);
      samplingFrequencyIndexMap.put(var16, var28);
      samplingFrequencyIndexMap.put(var17, 48000);
      samplingFrequencyIndexMap.put(var18, 44100);
      samplingFrequencyIndexMap.put(var19, 32000);
      samplingFrequencyIndexMap.put(var20, 24000);
      samplingFrequencyIndexMap.put(var21, 22050);
      samplingFrequencyIndexMap.put(var22, 16000);
      samplingFrequencyIndexMap.put(var23, 12000);
      samplingFrequencyIndexMap.put(var24, 11025);
      samplingFrequencyIndexMap.put(var25, 8000);
   }

   public AACTrackImpl(DataSource var1) throws IOException {
      this(var1, "eng");
   }

   public AACTrackImpl(DataSource var1, String var2) throws IOException {
      super(var1.toString());
      this.trackMetaData = new TrackMetaData();
      this.lang = "eng";
      this.lang = var2;
      this.dataSource = var1;
      this.samples = new ArrayList();
      AdtsHeader var20 = this.readSamples(var1);
      this.firstHeader = var20;
      double var3 = (double)var20.sampleRate / 1024.0;
      double var7 = (double)this.samples.size() / var3;
      LinkedList var17 = new LinkedList();
      Iterator var16 = this.samples.iterator();
      long var12 = 0L;

      while(true) {
         int var9;
         long var14;
         do {
            boolean var11 = var16.hasNext();
            var9 = 0;
            if (!var11) {
               this.avgBitRate = (long)((int)((double)(var12 * 8L) / var7));
               this.bufferSizeDB = 1536;
               this.sampleDescriptionBox = new SampleDescriptionBox();
               AudioSampleEntry var22 = new AudioSampleEntry("mp4a");
               if (this.firstHeader.channelconfig == 7) {
                  var22.setChannelCount(8);
               } else {
                  var22.setChannelCount(this.firstHeader.channelconfig);
               }

               var22.setSampleRate((long)this.firstHeader.sampleRate);
               var22.setDataReferenceIndex(1);
               var22.setSampleSize(16);
               ESDescriptorBox var25 = new ESDescriptorBox();
               ESDescriptor var24 = new ESDescriptor();
               var24.setEsId(0);
               SLConfigDescriptor var18 = new SLConfigDescriptor();
               var18.setPredefined(2);
               var24.setSlConfigDescriptor(var18);
               DecoderConfigDescriptor var26 = new DecoderConfigDescriptor();
               var26.setObjectTypeIndication(64);
               var26.setStreamType(5);
               var26.setBufferSizeDB(this.bufferSizeDB);
               var26.setMaxBitRate(this.maxBitRate);
               var26.setAvgBitRate(this.avgBitRate);
               AudioSpecificConfig var19 = new AudioSpecificConfig();
               var19.setOriginalAudioObjectType(2);
               var19.setSamplingFrequencyIndex(this.firstHeader.sampleFrequencyIndex);
               var19.setChannelConfiguration(this.firstHeader.channelconfig);
               var26.setAudioSpecificInfo(var19);
               var24.setDecoderConfigDescriptor(var26);
               var25.setEsDescriptor(var24);
               var22.addBox(var25);
               this.sampleDescriptionBox.addBox(var22);
               this.trackMetaData.setCreationTime(new Date());
               this.trackMetaData.setModificationTime(new Date());
               this.trackMetaData.setLanguage(var2);
               this.trackMetaData.setVolume(1.0F);
               this.trackMetaData.setTimescale((long)this.firstHeader.sampleRate);
               long[] var23 = new long[this.samples.size()];
               this.decTimes = var23;
               Arrays.fill(var23, 1024L);
               return;
            }

            int var10 = (int)((Sample)var16.next()).getSize();
            var14 = var12 + (long)var10;
            var17.add(var10);

            while((double)var17.size() > var3) {
               var17.pop();
            }

            var12 = var14;
         } while(var17.size() != (int)var3);

         for(Iterator var21 = var17.iterator(); var21.hasNext(); var9 += (Integer)var21.next()) {
         }

         double var5 = (double)var9 * 8.0 / (double)var17.size() * var3;
         var12 = var14;
         if (var5 > (double)this.maxBitRate) {
            this.maxBitRate = (long)((int)var5);
            var12 = var14;
         }
      }
   }

   private AdtsHeader readADTSHeader(DataSource var1) throws IOException {
      AdtsHeader var2 = new AdtsHeader(this);
      ByteBuffer var3 = ByteBuffer.allocate(7);

      while(var3.position() < 7) {
         if (var1.read(var3) == -1) {
            return null;
         }
      }

      BitReaderBuffer var4 = new BitReaderBuffer((ByteBuffer)var3.rewind());
      if (var4.readBits(12) == 4095) {
         var2.mpegVersion = var4.readBits(1);
         var2.layer = var4.readBits(2);
         var2.protectionAbsent = var4.readBits(1);
         var2.profile = var4.readBits(2) + 1;
         var2.sampleFrequencyIndex = var4.readBits(4);
         var2.sampleRate = (Integer)samplingFrequencyIndexMap.get(var2.sampleFrequencyIndex);
         var4.readBits(1);
         var2.channelconfig = var4.readBits(3);
         var2.original = var4.readBits(1);
         var2.home = var4.readBits(1);
         var2.copyrightedStream = var4.readBits(1);
         var2.copyrightStart = var4.readBits(1);
         var2.frameLength = var4.readBits(13);
         var2.bufferFullness = var4.readBits(11);
         var2.numAacFramesPerAdtsFrame = var4.readBits(2) + 1;
         if (var2.numAacFramesPerAdtsFrame == 1) {
            if (var2.protectionAbsent == 0) {
               var1.read(ByteBuffer.allocate(2));
            }

            return var2;
         } else {
            throw new IOException("This muxer can only work with 1 AAC frame per ADTS frame");
         }
      } else {
         throw new IOException("Expected Start Word 0xfff");
      }
   }

   private AdtsHeader readSamples(DataSource var1) throws IOException {
      AdtsHeader var7 = null;

      while(true) {
         AdtsHeader var8 = this.readADTSHeader(var1);
         if (var8 == null) {
            return var7;
         }

         AdtsHeader var6 = var7;
         if (var7 == null) {
            var6 = var8;
         }

         long var4 = var1.position();
         long var2 = (long)(var8.frameLength - var8.getSize());
         this.samples.add(new Sample(this, var4, var2) {
            final AACTrackImpl this$0;
            private final long val$currentPosition;
            private final long val$frameSize;

            {
               this.this$0 = var1;
               this.val$currentPosition = var2;
               this.val$frameSize = var4;
            }

            public ByteBuffer asByteBuffer() {
               try {
                  ByteBuffer var1 = this.this$0.dataSource.map(this.val$currentPosition, this.val$frameSize);
                  return var1;
               } catch (IOException var2) {
                  throw new RuntimeException(var2);
               }
            }

            public long getSize() {
               return this.val$frameSize;
            }

            public void writeTo(WritableByteChannel var1) throws IOException {
               this.this$0.dataSource.transferTo(this.val$currentPosition, this.val$frameSize, var1);
            }
         });
         var1.position(var1.position() + (long)var8.frameLength - (long)var8.getSize());
         var7 = var6;
      }
   }

   public void close() throws IOException {
      this.dataSource.close();
   }

   public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
      return null;
   }

   public String getHandler() {
      return "soun";
   }

   public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
      return null;
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.sampleDescriptionBox;
   }

   public long[] getSampleDurations() {
      return this.decTimes;
   }

   public List<Sample> getSamples() {
      return this.samples;
   }

   public SubSampleInformationBox getSubsampleInformationBox() {
      return null;
   }

   public long[] getSyncSamples() {
      return null;
   }

   public TrackMetaData getTrackMetaData() {
      return this.trackMetaData;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("AACTrackImpl{sampleRate=");
      var1.append(this.firstHeader.sampleRate);
      var1.append(", channelconfig=");
      var1.append(this.firstHeader.channelconfig);
      var1.append('}');
      return var1.toString();
   }

   class AdtsHeader {
      int bufferFullness;
      int channelconfig;
      int copyrightStart;
      int copyrightedStream;
      int frameLength;
      int home;
      int layer;
      int mpegVersion;
      int numAacFramesPerAdtsFrame;
      int original;
      int profile;
      int protectionAbsent;
      int sampleFrequencyIndex;
      int sampleRate;
      final AACTrackImpl this$0;

      AdtsHeader(AACTrackImpl var1) {
         this.this$0 = var1;
      }

      int getSize() {
         byte var1;
         if (this.protectionAbsent == 0) {
            var1 = 2;
         } else {
            var1 = 0;
         }

         return var1 + 7;
      }
   }
}
