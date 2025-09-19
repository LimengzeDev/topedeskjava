package com.googlecode.mp4parser.authoring.tracks.h265;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.FileDataSourceImpl;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.builder.DefaultMp4Builder;
import com.googlecode.mp4parser.authoring.tracks.AbstractH26XTrack;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.util.ByteBufferByteChannel;
import com.mp4parser.iso14496.part15.HevcConfigurationBox;
import com.mp4parser.iso14496.part15.HevcDecoderConfigurationRecord;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class H265TrackImpl extends AbstractH26XTrack implements H265NalUnitTypes {
   ArrayList<ByteBuffer> pps = new ArrayList();
   ArrayList<Sample> samples = new ArrayList();
   ArrayList<ByteBuffer> sps = new ArrayList();
   SampleDescriptionBox stsd;
   ArrayList<ByteBuffer> vps = new ArrayList();

   public H265TrackImpl(DataSource var1) throws IOException {
      super(var1);
      ArrayList var3 = new ArrayList();
      AbstractH26XTrack.LookAhead var9 = new AbstractH26XTrack.LookAhead(var1);
      boolean[] var5 = new boolean[1];
      boolean[] var10 = new boolean[]{true};

      while(true) {
         ByteBuffer var7 = this.findNextNal(var9);
         if (var7 == null) {
            this.stsd = this.createSampleDescriptionBox();
            this.decodingTimes = new long[this.samples.size()];
            this.getTrackMetaData().setTimescale(25L);
            Arrays.fill(this.decodingTimes, 1L);
            return;
         }

         H265NalUnitHeader var8 = getNalUnitHeader(var7);
         if (var5[0]) {
            if (this.isVcl(var8)) {
               if ((var7.get(2) & -128) != 0) {
                  this.wrapUp(var3, var5, var10);
               }
            } else {
               switch (var8.nalUnitType) {
                  case 32:
                  case 33:
                  case 34:
                  case 35:
                  case 36:
                  case 37:
                  case 39:
                  case 41:
                  case 42:
                  case 43:
                  case 44:
                  case 48:
                  case 49:
                  case 50:
                  case 51:
                  case 52:
                  case 53:
                  case 54:
                  case 55:
                     this.wrapUp(var3, var5, var10);
                  case 38:
                  case 40:
                  case 45:
                  case 46:
                  case 47:
               }
            }
         }

         int var2 = var8.nalUnitType;
         if (var2 != 39) {
            switch (var2) {
               case 32:
                  var7.position(2);
                  this.vps.add(var7.slice());
                  System.err.println("Stored VPS");
                  break;
               case 33:
                  var7.position(2);
                  this.sps.add(var7.slice());
                  var7.position(1);
                  new SequenceParameterSetRbsp(Channels.newInputStream(new ByteBufferByteChannel(var7.slice())));
                  System.err.println("Stored SPS");
                  break;
               case 34:
                  var7.position(2);
                  this.pps.add(var7.slice());
                  System.err.println("Stored PPS");
            }
         } else {
            new SEIMessage(new BitReaderBuffer(var7.slice()));
         }

         switch (var8.nalUnitType) {
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
               break;
            default:
               PrintStream var6 = System.err;
               StringBuilder var4 = new StringBuilder("Adding ");
               var4.append(var8.nalUnitType);
               var6.println(var4.toString());
               var3.add(var7);
         }

         if (this.isVcl(var8)) {
            var2 = var8.nalUnitType;
            if (var2 != 19 && var2 != 20) {
               var10[0] = false;
            } else {
               var10[0] &= true;
            }
         }

         var5[0] |= this.isVcl(var8);
      }
   }

   private SampleDescriptionBox createSampleDescriptionBox() {
      this.stsd = new SampleDescriptionBox();
      VisualSampleEntry var1 = new VisualSampleEntry("hvc1");
      var1.setDataReferenceIndex(1);
      var1.setDepth(24);
      var1.setFrameCount(1);
      var1.setHorizresolution(72.0);
      var1.setVertresolution(72.0);
      var1.setWidth(640);
      var1.setHeight(480);
      var1.setCompressorname("HEVC Coding");
      HevcConfigurationBox var2 = new HevcConfigurationBox();
      HevcDecoderConfigurationRecord.Array var3 = new HevcDecoderConfigurationRecord.Array();
      var3.array_completeness = true;
      var3.nal_unit_type = 33;
      var3.nalUnits = new ArrayList();
      Iterator var4 = this.sps.iterator();

      ByteBuffer var5;
      while(var4.hasNext()) {
         var5 = (ByteBuffer)var4.next();
         var3.nalUnits.add(toArray(var5));
      }

      HevcDecoderConfigurationRecord.Array var8 = new HevcDecoderConfigurationRecord.Array();
      var8.array_completeness = true;
      var8.nal_unit_type = 34;
      var8.nalUnits = new ArrayList();
      Iterator var6 = this.pps.iterator();

      while(var6.hasNext()) {
         var5 = (ByteBuffer)var6.next();
         var8.nalUnits.add(toArray(var5));
      }

      HevcDecoderConfigurationRecord.Array var7 = new HevcDecoderConfigurationRecord.Array();
      var7.array_completeness = true;
      var7.nal_unit_type = 34;
      var7.nalUnits = new ArrayList();
      var6 = this.vps.iterator();

      while(var6.hasNext()) {
         var5 = (ByteBuffer)var6.next();
         var7.nalUnits.add(toArray(var5));
      }

      var2.getArrays().addAll(Arrays.asList(var3, var7, var8));
      var1.addBox(var2);
      this.stsd.addBox(var1);
      return this.stsd;
   }

   public static H265NalUnitHeader getNalUnitHeader(ByteBuffer var0) {
      var0.position(0);
      int var1 = IsoTypeReader.readUInt16(var0);
      H265NalUnitHeader var2 = new H265NalUnitHeader();
      var2.forbiddenZeroFlag = ('耀' & var1) >> 15;
      var2.nalUnitType = (var1 & 32256) >> 9;
      var2.nuhLayerId = (var1 & 504) >> 3;
      var2.nuhTemporalIdPlusOne = var1 & 7;
      return var2;
   }

   public static void main(String[] var0) throws IOException {
      H265TrackImpl var2 = new H265TrackImpl(new FileDataSourceImpl("c:\\content\\test-UHD-HEVC_01_FMV_Med_track1.hvc"));
      Movie var1 = new Movie();
      var1.addTrack(var2);
      (new DefaultMp4Builder()).build(var1).writeContainer((new FileOutputStream("output.mp4")).getChannel());
   }

   public String getHandler() {
      return "vide";
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return null;
   }

   public List<Sample> getSamples() {
      return this.samples;
   }

   boolean isVcl(H265NalUnitHeader var1) {
      return var1.nalUnitType >= 0 && var1.nalUnitType <= 31;
   }

   public void wrapUp(List<ByteBuffer> var1, boolean[] var2, boolean[] var3) {
      this.samples.add(this.createSampleObject(var1));
      PrintStream var5 = System.err;
      StringBuilder var4 = new StringBuilder("Create AU from ");
      var4.append(var1.size());
      var4.append(" NALs");
      var5.print(var4.toString());
      if (var3[0]) {
         System.err.println("  IDR");
      } else {
         System.err.println();
      }

      var2[0] = false;
      var3[0] = true;
      var1.clear();
   }
}
