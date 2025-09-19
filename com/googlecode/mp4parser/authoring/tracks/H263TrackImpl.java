package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.Hex;
import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.FileDataSourceImpl;
import com.googlecode.mp4parser.MultiFileDataSourceImpl;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.authoring.builder.DefaultMp4Builder;
import com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.DecoderConfigDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.DecoderSpecificInfo;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.SLConfigDescriptor;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Mp4Arrays;
import com.googlecode.mp4parser.util.Path;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

public class H263TrackImpl extends AbstractH26XTrack {
   private static Logger LOG = Logger.getLogger(ESDescriptor.class.getName());
   int BINARY = 1;
   int BINARY_ONLY = 2;
   int GRAYSCALE = 3;
   int RECTANGULAR = 0;
   boolean esdsComplete = false;
   List<ByteBuffer> esdsStuff = new ArrayList();
   int fixed_vop_time_increment = -1;
   List<Sample> samples = new ArrayList();
   SampleDescriptionBox stsd;
   int vop_time_increment_resolution = 0;

   public H263TrackImpl(DataSource var1) throws IOException {
      super(var1, false);
      AbstractH26XTrack.LookAhead var13 = new AbstractH26XTrack.LookAhead(var1);
      ArrayList var14 = new ArrayList();
      VisualSampleEntry var18 = new VisualSampleEntry("mp4v");
      SampleDescriptionBox var15 = new SampleDescriptionBox();
      this.stsd = var15;
      var15.addBox(var18);
      long var7 = 0L;
      int var2 = 0;
      long var9 = -1L;

      while(true) {
         ByteBuffer var16 = this.findNextNal(var13);
         if (var16 == null) {
            this.decodingTimes = Mp4Arrays.copyOfAndAppend(this.decodingTimes, this.decodingTimes[this.decodingTimes.length - 1]);
            ESDescriptor var19 = new ESDescriptor();
            var19.setEsId(1);
            DecoderConfigDescriptor var28 = new DecoderConfigDescriptor();
            var28.setObjectTypeIndication(32);
            var28.setStreamType(4);
            DecoderSpecificInfo var24 = new DecoderSpecificInfo();
            Sample var27 = this.createSampleObject(this.esdsStuff);
            byte[] var20 = new byte[CastUtils.l2i(var27.getSize())];
            var27.asByteBuffer().get(var20);
            var24.setData(var20);
            var28.setDecoderSpecificInfo(var24);
            var19.setDecoderConfigDescriptor(var28);
            SLConfigDescriptor var21 = new SLConfigDescriptor();
            var21.setPredefined(2);
            var19.setSlConfigDescriptor(var21);
            ESDescriptorBox var22 = new ESDescriptorBox();
            var22.setEsDescriptor(var19);
            var18.addBox(var22);
            this.trackMetaData.setTimescale((long)this.vop_time_increment_resolution);
            return;
         }

         ByteBuffer var23 = var16.duplicate();
         int var4 = IsoTypeReader.readUInt8(var16);
         int var3;
         long var5;
         long var11;
         if (var4 != 176 && var4 != 181 && var4 != 0 && var4 != 32 && var4 != 178) {
            if (var4 == 179) {
               this.esdsComplete = true;
               var3 = (new BitReaderBuffer(var16)).readBits(18);
               var5 = (long)((var3 & 63) + (var3 >>> 7 & 63) * 60 + (var3 >>> 13 & 31) * 60 * 60);
               this.stss.add(this.samples.size() + 1);
               var14.add(var23);
               var3 = var2;
               var11 = var9;
            } else {
               if (var4 != 182) {
                  throw new RuntimeException("Got start code I don't know. Ask Sebastian via mp4parser mailing list what to do");
               }

               BitReaderBuffer var25 = new BitReaderBuffer(var16);
               var25.readBits(2);

               while(var25.readBool()) {
                  ++var7;
               }

               var25.readBool();

               for(var3 = 0; this.vop_time_increment_resolution >= 1 << var3; ++var3) {
               }

               var3 = var25.readBits(var3);
               var4 = this.vop_time_increment_resolution;
               var11 = (long)var4 * var7 + (long)(var3 % var4);
               if (var9 != -1L) {
                  this.decodingTimes = Mp4Arrays.copyOfAndAppend(this.decodingTimes, var11 - var9);
               }

               PrintStream var17 = System.err;
               StringBuilder var26 = new StringBuilder("Frame increment: ");
               var26.append(var11 - var9);
               var26.append(" vop time increment: ");
               var26.append(var3);
               var26.append(" last_sync_point: ");
               var5 = var7;
               var26.append(var7);
               var26.append(" time_code: ");
               var26.append(var11);
               var17.println(var26.toString());
               var14.add(var23);
               this.samples.add(this.createSampleObject(var14));
               var14.clear();
               var3 = var2;
            }
         } else {
            var5 = var7;
            var3 = var2;
            var11 = var9;
            if (!this.esdsComplete) {
               this.esdsStuff.add(var23);
               if (var4 == 32) {
                  this.parse0x20Unit(var16, var2, var18);
                  var5 = var7;
                  var3 = var2;
                  var11 = var9;
               } else {
                  var5 = var7;
                  var3 = var2;
                  var11 = var9;
                  if (var4 == 181) {
                     var3 = this.parse0x05Unit(var16);
                     var11 = var9;
                     var5 = var7;
                  }
               }
            }
         }

         var7 = var5;
         var2 = var3;
         var9 = var11;
      }
   }

   public static void main(String[] var0) throws IOException {
      FileDataSourceImpl var2 = new FileDataSourceImpl("C:\\content\\bbb.h263");
      Movie var1 = new Movie();
      var1.addTrack(new H263TrackImpl(var2));
      (new DefaultMp4Builder()).build(var1).writeContainer(Channels.newChannel(new FileOutputStream("output.mp4")));
   }

   public static void main1(String[] var0) throws IOException {
      File[] var2 = (new File("C:\\dev\\mp4parser\\frames")).listFiles();
      Arrays.sort(var2);
      Movie var1 = new Movie();
      var1.addTrack(new H263TrackImpl(new MultiFileDataSourceImpl(var2)));
      (new DefaultMp4Builder()).build(var1).writeContainer(Channels.newChannel(new FileOutputStream("output.mp4")));
   }

   public static void main2(String[] var0) throws IOException {
      ESDescriptorBox var2 = (ESDescriptorBox)Path.getPath((Container)(new IsoFile("C:\\content\\bbb.mp4")), "/moov[0]/trak[0]/mdia[0]/minf[0]/stbl[0]/stsd[0]/mp4v[0]/esds[0]");
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      var2.getBox(Channels.newChannel(var1));
      System.err.println(Hex.encodeHex(var1.toByteArray()));
      System.err.println(var2.getEsDescriptor());
      var1 = new ByteArrayOutputStream();
      var2.getBox(Channels.newChannel(var1));
      System.err.println(Hex.encodeHex(var1.toByteArray()));
   }

   private int parse0x05Unit(ByteBuffer var1) {
      BitReaderBuffer var3 = new BitReaderBuffer(var1);
      int var2;
      if (var3.readBool()) {
         var2 = var3.readBits(4);
         var3.readBits(3);
      } else {
         var2 = 0;
      }

      return var2;
   }

   private void parse0x20Unit(ByteBuffer var1, int var2, VisualSampleEntry var3) {
      BitReaderBuffer var5 = new BitReaderBuffer(var1);
      var5.readBool();
      var5.readBits(8);
      if (var5.readBool()) {
         var2 = var5.readBits(4);
         var5.readBits(3);
      }

      if (var5.readBits(4) == 15) {
         var5.readBits(8);
         var5.readBits(8);
      }

      if (var5.readBool()) {
         var5.readBits(2);
         var5.readBool();
         if (var5.readBool()) {
            throw new RuntimeException("Implemented when needed");
         }
      }

      int var4 = var5.readBits(2);
      if (var4 == this.GRAYSCALE && var2 != 1) {
         var5.readBits(4);
      }

      var5.readBool();
      this.vop_time_increment_resolution = var5.readBits(16);
      var5.readBool();
      if (var5.readBool()) {
         LOG.info("Fixed Frame Rate");

         for(var2 = 0; this.vop_time_increment_resolution >= 1 << var2; ++var2) {
         }

         this.fixed_vop_time_increment = var5.readBits(var2);
      }

      if (var4 != this.BINARY_ONLY) {
         if (var4 == this.RECTANGULAR) {
            var5.readBool();
            var3.setWidth(var5.readBits(13));
            var5.readBool();
            var3.setHeight(var5.readBits(13));
            var5.readBool();
         }

      } else {
         throw new RuntimeException("Please implmenet me");
      }
   }

   protected Sample createSampleObject(List<? extends ByteBuffer> var1) {
      byte[] var4 = new byte[]{0, 0, 1};
      ByteBuffer var6 = ByteBuffer.wrap(var4);
      ByteBuffer[] var5 = new ByteBuffer[var1.size() * 2];

      for(int var2 = 0; var2 < var1.size(); ++var2) {
         int var3 = var2 * 2;
         var5[var3] = var6;
         var5[var3 + 1] = (ByteBuffer)var1.get(var2);
      }

      return new SampleImpl(var5);
   }

   public String getHandler() {
      return "vide";
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.stsd;
   }

   public List<Sample> getSamples() {
      return this.samples;
   }
}
