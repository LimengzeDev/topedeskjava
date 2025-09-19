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
import com.googlecode.mp4parser.boxes.AC3SpecificBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class AC3TrackImpl extends AbstractTrack {
   static int[][][][] bitRateAndFrameSizeTable;
   private final DataSource dataSource;
   private long[] duration;
   private SampleDescriptionBox sampleDescriptionBox;
   private List<Sample> samples;
   private TrackMetaData trackMetaData;

   static {
      int[][][][] var0 = new int[19][2][3][2];
      bitRateAndFrameSizeTable = var0;
      var0[0][0][0][0] = 32;
      var0[0][1][0][0] = 32;
      var0[0][0][0][1] = 64;
      var0[0][1][0][1] = 64;
      var0[1][0][0][0] = 40;
      var0[1][1][0][0] = 40;
      var0[1][0][0][1] = 80;
      var0[1][1][0][1] = 80;
      var0[2][0][0][0] = 48;
      var0[2][1][0][0] = 48;
      var0[2][0][0][1] = 96;
      var0[2][1][0][1] = 96;
      var0[3][0][0][0] = 56;
      var0[3][1][0][0] = 56;
      var0[3][0][0][1] = 112;
      var0[3][1][0][1] = 112;
      var0[4][0][0][0] = 64;
      var0[4][1][0][0] = 64;
      var0[4][0][0][1] = 128;
      var0[4][1][0][1] = 128;
      var0[5][0][0][0] = 80;
      var0[5][1][0][0] = 80;
      var0[5][0][0][1] = 160;
      var0[5][1][0][1] = 160;
      var0[6][0][0][0] = 96;
      var0[6][1][0][0] = 96;
      var0[6][0][0][1] = 192;
      var0[6][1][0][1] = 192;
      var0[7][0][0][0] = 112;
      var0[7][1][0][0] = 112;
      var0[7][0][0][1] = 224;
      var0[7][1][0][1] = 224;
      var0[8][0][0][0] = 128;
      var0[8][1][0][0] = 128;
      var0[8][0][0][1] = 256;
      var0[8][1][0][1] = 256;
      var0[9][0][0][0] = 160;
      var0[9][1][0][0] = 160;
      var0[9][0][0][1] = 320;
      var0[9][1][0][1] = 320;
      var0[10][0][0][0] = 192;
      var0[10][1][0][0] = 192;
      var0[10][0][0][1] = 384;
      var0[10][1][0][1] = 384;
      var0[11][0][0][0] = 224;
      var0[11][1][0][0] = 224;
      var0[11][0][0][1] = 448;
      var0[11][1][0][1] = 448;
      var0[12][0][0][0] = 256;
      var0[12][1][0][0] = 256;
      var0[12][0][0][1] = 512;
      var0[12][1][0][1] = 512;
      var0[13][0][0][0] = 320;
      var0[13][1][0][0] = 320;
      var0[13][0][0][1] = 640;
      var0[13][1][0][1] = 640;
      var0[14][0][0][0] = 384;
      var0[14][1][0][0] = 384;
      var0[14][0][0][1] = 768;
      var0[14][1][0][1] = 768;
      var0[15][0][0][0] = 448;
      var0[15][1][0][0] = 448;
      var0[15][0][0][1] = 896;
      var0[15][1][0][1] = 896;
      var0[16][0][0][0] = 512;
      var0[16][1][0][0] = 512;
      var0[16][0][0][1] = 1024;
      var0[16][1][0][1] = 1024;
      var0[17][0][0][0] = 576;
      var0[17][1][0][0] = 576;
      var0[17][0][0][1] = 1152;
      var0[17][1][0][1] = 1152;
      var0[18][0][0][0] = 640;
      var0[18][1][0][0] = 640;
      var0[18][0][0][1] = 1280;
      var0[18][1][0][1] = 1280;
      var0[0][0][1][0] = 32;
      var0[0][1][1][0] = 32;
      var0[0][0][1][1] = 69;
      var0[0][1][1][1] = 70;
      var0[1][0][1][0] = 40;
      var0[1][1][1][0] = 40;
      var0[1][0][1][1] = 87;
      var0[1][1][1][1] = 88;
      var0[2][0][1][0] = 48;
      var0[2][1][1][0] = 48;
      var0[2][0][1][1] = 104;
      var0[2][1][1][1] = 105;
      var0[3][0][1][0] = 56;
      var0[3][1][1][0] = 56;
      var0[3][0][1][1] = 121;
      var0[3][1][1][1] = 122;
      var0[4][0][1][0] = 64;
      var0[4][1][1][0] = 64;
      var0[4][0][1][1] = 139;
      var0[4][1][1][1] = 140;
      var0[5][0][1][0] = 80;
      var0[5][1][1][0] = 80;
      var0[5][0][1][1] = 174;
      var0[5][1][1][1] = 175;
      var0[6][0][1][0] = 96;
      var0[6][1][1][0] = 96;
      var0[6][0][1][1] = 208;
      var0[6][1][1][1] = 209;
      var0[7][0][1][0] = 112;
      var0[7][1][1][0] = 112;
      var0[7][0][1][1] = 243;
      var0[7][1][1][1] = 244;
      var0[8][0][1][0] = 128;
      var0[8][1][1][0] = 128;
      var0[8][0][1][1] = 278;
      var0[8][1][1][1] = 279;
      var0[9][0][1][0] = 160;
      var0[9][1][1][0] = 160;
      var0[9][0][1][1] = 348;
      var0[9][1][1][1] = 349;
      var0[10][0][1][0] = 192;
      var0[10][1][1][0] = 192;
      var0[10][0][1][1] = 417;
      var0[10][1][1][1] = 418;
      var0[11][0][1][0] = 224;
      var0[11][1][1][0] = 224;
      var0[11][0][1][1] = 487;
      var0[11][1][1][1] = 488;
      var0[12][0][1][0] = 256;
      var0[12][1][1][0] = 256;
      var0[12][0][1][1] = 557;
      var0[12][1][1][1] = 558;
      var0[13][0][1][0] = 320;
      var0[13][1][1][0] = 320;
      var0[13][0][1][1] = 696;
      var0[13][1][1][1] = 697;
      var0[14][0][1][0] = 384;
      var0[14][1][1][0] = 384;
      var0[14][0][1][1] = 835;
      var0[14][1][1][1] = 836;
      var0[15][0][1][0] = 448;
      var0[15][1][1][0] = 448;
      var0[15][0][1][1] = 975;
      var0[15][1][1][1] = 975;
      var0[16][0][1][0] = 512;
      var0[16][1][1][0] = 512;
      var0[16][0][1][1] = 1114;
      var0[16][1][1][1] = 1115;
      var0[17][0][1][0] = 576;
      var0[17][1][1][0] = 576;
      var0[17][0][1][1] = 1253;
      var0[17][1][1][1] = 1254;
      var0[18][0][1][0] = 640;
      var0[18][1][1][0] = 640;
      var0[18][0][1][1] = 1393;
      var0[18][1][1][1] = 1394;
      var0[0][0][2][0] = 32;
      var0[0][1][2][0] = 32;
      var0[0][0][2][1] = 96;
      var0[0][1][2][1] = 96;
      var0[1][0][2][0] = 40;
      var0[1][1][2][0] = 40;
      var0[1][0][2][1] = 120;
      var0[1][1][2][1] = 120;
      var0[2][0][2][0] = 48;
      var0[2][1][2][0] = 48;
      var0[2][0][2][1] = 144;
      var0[2][1][2][1] = 144;
      var0[3][0][2][0] = 56;
      var0[3][1][2][0] = 56;
      var0[3][0][2][1] = 168;
      var0[3][1][2][1] = 168;
      var0[4][0][2][0] = 64;
      var0[4][1][2][0] = 64;
      var0[4][0][2][1] = 192;
      var0[4][1][2][1] = 192;
      var0[5][0][2][0] = 80;
      var0[5][1][2][0] = 80;
      var0[5][0][2][1] = 240;
      var0[5][1][2][1] = 240;
      var0[6][0][2][0] = 96;
      var0[6][1][2][0] = 96;
      var0[6][0][2][1] = 288;
      var0[6][1][2][1] = 288;
      var0[7][0][2][0] = 112;
      var0[7][1][2][0] = 112;
      var0[7][0][2][1] = 336;
      var0[7][1][2][1] = 336;
      var0[8][0][2][0] = 128;
      var0[8][1][2][0] = 128;
      var0[8][0][2][1] = 384;
      var0[8][1][2][1] = 384;
      var0[9][0][2][0] = 160;
      var0[9][1][2][0] = 160;
      var0[9][0][2][1] = 480;
      var0[9][1][2][1] = 480;
      var0[10][0][2][0] = 192;
      var0[10][1][2][0] = 192;
      var0[10][0][2][1] = 576;
      var0[10][1][2][1] = 576;
      var0[11][0][2][0] = 224;
      var0[11][1][2][0] = 224;
      var0[11][0][2][1] = 672;
      var0[11][1][2][1] = 672;
      var0[12][0][2][0] = 256;
      var0[12][1][2][0] = 256;
      var0[12][0][2][1] = 768;
      var0[12][1][2][1] = 768;
      var0[13][0][2][0] = 320;
      var0[13][1][2][0] = 320;
      var0[13][0][2][1] = 960;
      var0[13][1][2][1] = 960;
      var0[14][0][2][0] = 384;
      var0[14][1][2][0] = 384;
      var0[14][0][2][1] = 1152;
      var0[14][1][2][1] = 1152;
      var0[15][0][2][0] = 448;
      var0[15][1][2][0] = 448;
      var0[15][0][2][1] = 1344;
      var0[15][1][2][1] = 1344;
      var0[16][0][2][0] = 512;
      var0[16][1][2][0] = 512;
      var0[16][0][2][1] = 1536;
      var0[16][1][2][1] = 1536;
      var0[17][0][2][0] = 576;
      var0[17][1][2][0] = 576;
      var0[17][0][2][1] = 1728;
      var0[17][1][2][1] = 1728;
      var0[18][0][2][0] = 640;
      var0[18][1][2][0] = 640;
      var0[18][0][2][1] = 1920;
      var0[18][1][2][1] = 1920;
   }

   public AC3TrackImpl(DataSource var1) throws IOException {
      this(var1, "eng");
   }

   public AC3TrackImpl(DataSource var1, String var2) throws IOException {
      super(var1.toString());
      TrackMetaData var3 = new TrackMetaData();
      this.trackMetaData = var3;
      this.dataSource = var1;
      var3.setLanguage(var2);
      this.samples = this.readSamples();
      this.sampleDescriptionBox = new SampleDescriptionBox();
      AudioSampleEntry var4 = this.createAudioSampleEntry();
      this.sampleDescriptionBox.addBox(var4);
      this.trackMetaData.setCreationTime(new Date());
      this.trackMetaData.setModificationTime(new Date());
      this.trackMetaData.setLanguage(var2);
      this.trackMetaData.setTimescale(var4.getSampleRate());
      this.trackMetaData.setVolume(1.0F);
   }

   private AudioSampleEntry createAudioSampleEntry() throws IOException {
      BitReaderBuffer var8 = new BitReaderBuffer(((Sample)this.samples.get(0)).asByteBuffer());
      if (var8.readBits(16) == 2935) {
         var8.readBits(16);
         int var3 = var8.readBits(2);
         int var1;
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 != 2) {
                  throw new RuntimeException("Unsupported Sample Rate");
               }

               var1 = 32000;
            } else {
               var1 = 44100;
            }
         } else {
            var1 = 48000;
         }

         int var5 = var8.readBits(6);
         int var6 = var8.readBits(5);
         int var7 = var8.readBits(3);
         int var4 = var8.readBits(3);
         if (var6 != 16) {
            int var2;
            if (var6 == 9) {
               var2 = var1 / 2;
            } else {
               var2 = var1;
               if (var6 != 8) {
                  if (var6 != 6) {
                     throw new RuntimeException("Unsupported bsid");
                  }

                  var2 = var1;
               }
            }

            if (var4 != 1 && (var4 & 1) == 1) {
               var8.readBits(2);
            }

            if ((var4 & 4) != 0) {
               var8.readBits(2);
            }

            if (var4 == 2) {
               var8.readBits(2);
            }

            switch (var4) {
               case 0:
               case 1:
               case 2:
               case 3:
               case 4:
               case 5:
               case 6:
               case 7:
                  var1 = var8.readBits(1);
                  AudioSampleEntry var9 = new AudioSampleEntry("ac-3");
                  var9.setChannelCount(2);
                  var9.setSampleRate((long)var2);
                  var9.setDataReferenceIndex(1);
                  var9.setSampleSize(16);
                  AC3SpecificBox var10 = new AC3SpecificBox();
                  var10.setAcmod(var4);
                  var10.setBitRateCode(var5 >> 1);
                  var10.setBsid(var6);
                  var10.setBsmod(var7);
                  var10.setFscod(var3);
                  var10.setLfeon(var1);
                  var10.setReserved(0);
                  var9.addBox(var10);
                  return var9;
               default:
                  throw new RuntimeException("Unsupported acmod");
            }
         } else {
            throw new RuntimeException("You cannot read E-AC-3 track with AC3TrackImpl.class - user EC3TrackImpl.class");
         }
      } else {
         throw new RuntimeException("Stream doesn't seem to be AC3");
      }
   }

   private int getFrameSize(int var1, int var2) {
      int var3 = var1 >>> 1;
      var1 &= 1;
      if (var3 <= 18 && var1 <= 1 && var2 <= 2) {
         return bitRateAndFrameSizeTable[var3][var1][var2][1] * 2;
      } else {
         throw new RuntimeException("Cannot determine framesize of current sample");
      }
   }

   private List<Sample> readSamples() throws IOException {
      ByteBuffer var7 = ByteBuffer.allocate(5);
      ArrayList var6 = new ArrayList();

      while(-1 != this.dataSource.read(var7)) {
         int var1 = this.getFrameSize(var7.get(4) & 63, var7.get(4) >> 6);
         long var2 = this.dataSource.position();
         long var4 = (long)var1;
         var6.add(new AC3TrackImpl$1SampleImpl(this, var2 - 5L, var4, this.dataSource));
         DataSource var8 = this.dataSource;
         var8.position(var8.position() - 5L + var4);
         var7.rewind();
      }

      long[] var9 = new long[var6.size()];
      this.duration = var9;
      Arrays.fill(var9, 1536L);
      return var6;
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
      synchronized(this){}

      long[] var1;
      try {
         var1 = this.duration;
      } finally {
         ;
      }

      return var1;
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
}
