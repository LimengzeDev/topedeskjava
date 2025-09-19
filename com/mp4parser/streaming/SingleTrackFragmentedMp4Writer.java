package com.mp4parser.streaming;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.DataEntryUrlBox;
import com.coremedia.iso.boxes.DataInformationBox;
import com.coremedia.iso.boxes.DataReferenceBox;
import com.coremedia.iso.boxes.FileTypeBox;
import com.coremedia.iso.boxes.HandlerBox;
import com.coremedia.iso.boxes.HintMediaHeaderBox;
import com.coremedia.iso.boxes.MediaBox;
import com.coremedia.iso.boxes.MediaHeaderBox;
import com.coremedia.iso.boxes.MediaInformationBox;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.MovieHeaderBox;
import com.coremedia.iso.boxes.NullMediaHeaderBox;
import com.coremedia.iso.boxes.SampleSizeBox;
import com.coremedia.iso.boxes.SampleTableBox;
import com.coremedia.iso.boxes.SampleToChunkBox;
import com.coremedia.iso.boxes.SoundMediaHeaderBox;
import com.coremedia.iso.boxes.StaticChunkOffsetBox;
import com.coremedia.iso.boxes.SubtitleMediaHeaderBox;
import com.coremedia.iso.boxes.TimeToSampleBox;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.VideoMediaHeaderBox;
import com.coremedia.iso.boxes.fragment.MovieExtendsBox;
import com.coremedia.iso.boxes.fragment.MovieExtendsHeaderBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentHeaderBox;
import com.coremedia.iso.boxes.fragment.SampleFlags;
import com.coremedia.iso.boxes.fragment.TrackExtendsBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBaseMediaDecodeTimeBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox;
import com.mp4parser.streaming.extensions.CencEncryptTrackExtension;
import com.mp4parser.streaming.extensions.CompositionTimeSampleExtension;
import com.mp4parser.streaming.extensions.CompositionTimeTrackExtension;
import com.mp4parser.streaming.extensions.SampleFlagsSampleExtension;
import com.mp4parser.streaming.extensions.SampleFlagsTrackExtension;
import com.mp4parser.streaming.extensions.TrackIdTrackExtension;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class SingleTrackFragmentedMp4Writer implements StreamingMp4Writer {
   static final boolean $assertionsDisabled = false;
   CompositionTimeTrackExtension compositionTimeTrackExtension;
   Date creationTime;
   private long currentFragmentStartTime = 0L;
   private long currentTime = 0L;
   List<StreamingSample> fragment = new ArrayList();
   private final OutputStream outputStream;
   SampleFlagsTrackExtension sampleDependencyTrackExtension;
   private long sequenceNumber;
   StreamingTrack source;

   public SingleTrackFragmentedMp4Writer(StreamingTrack var1, OutputStream var2) {
      this.source = var1;
      this.outputStream = var2;
      this.creationTime = new Date();
      this.compositionTimeTrackExtension = (CompositionTimeTrackExtension)var1.getTrackExtension(CompositionTimeTrackExtension.class);
      this.sampleDependencyTrackExtension = (SampleFlagsTrackExtension)var1.getTrackExtension(SampleFlagsTrackExtension.class);
   }

   private void consumeSample(StreamingSample var1, WritableByteChannel var2) throws IOException {
      SampleExtension[] var7 = var1.getExtensions();
      int var4 = var7.length;
      SampleFlagsSampleExtension var5 = null;

      SampleFlagsSampleExtension var6;
      for(int var3 = 0; var3 < var4; var5 = var6) {
         SampleExtension var8 = var7[var3];
         if (var8 instanceof SampleFlagsSampleExtension) {
            var6 = (SampleFlagsSampleExtension)var8;
         } else {
            var6 = var5;
            if (var8 instanceof CompositionTimeSampleExtension) {
               CompositionTimeSampleExtension var9 = (CompositionTimeSampleExtension)var8;
               var6 = var5;
            }
         }

         ++var3;
      }

      this.currentTime += var1.getDuration();
      this.fragment.add(var1);
      if (this.currentTime > this.currentFragmentStartTime + this.source.getTimescale() * 3L && this.fragment.size() > 0 && (this.sampleDependencyTrackExtension == null || var5 == null || var5.isSyncSample())) {
         this.createMoof().getBox(var2);
         this.createMdat().getBox(var2);
         this.currentFragmentStartTime = this.currentTime;
         this.fragment.clear();
      }

   }

   private Box createMdat() {
      return new WriteOnlyBox(this, "mdat") {
         final SingleTrackFragmentedMp4Writer this$0;

         {
            this.this$0 = var1;
         }

         public void getBox(WritableByteChannel var1) throws IOException {
            ArrayList var4 = new ArrayList();
            Iterator var5 = this.this$0.fragment.iterator();

            long var2;
            ByteBuffer var6;
            for(var2 = 8L; var5.hasNext(); var2 += (long)var6.remaining()) {
               var6 = ((StreamingSample)var5.next()).getContent();
               var4.add(var6);
            }

            ByteBuffer var7 = ByteBuffer.allocate(8);
            IsoTypeWriter.writeUInt32(var7, var2);
            var7.put(IsoFile.fourCCtoBytes(this.getType()));
            var1.write((ByteBuffer)var7.rewind());
            Iterator var8 = var4.iterator();

            while(var8.hasNext()) {
               var1.write((ByteBuffer)var8.next());
            }

         }

         public long getSize() {
            Iterator var3 = this.this$0.fragment.iterator();

            long var1;
            for(var1 = 8L; var3.hasNext(); var1 += (long)((StreamingSample)var3.next()).getContent().remaining()) {
            }

            return var1;
         }
      };
   }

   private void createMfhd(long var1, MovieFragmentBox var3) {
      MovieFragmentHeaderBox var4 = new MovieFragmentHeaderBox();
      var4.setSequenceNumber(var1);
      var3.addBox(var4);
   }

   private Box createMoof() {
      MovieFragmentBox var2 = new MovieFragmentBox();
      this.createMfhd(this.sequenceNumber, var2);
      this.createTraf(this.sequenceNumber, var2);
      TrackRunBox var1 = (TrackRunBox)var2.getTrackRunBoxes().get(0);
      var1.setDataOffset(1);
      var1.setDataOffset((int)(var2.getSize() + 8L));
      return var2;
   }

   private void createTraf(long var1, MovieFragmentBox var3) {
      TrackFragmentBox var4 = new TrackFragmentBox();
      var3.addBox(var4);
      this.createTfhd(var4);
      this.createTfdt(var4);
      this.createTrun(var4);
      this.source.getTrackExtension(CencEncryptTrackExtension.class);
   }

   public void close() {
   }

   protected DataInformationBox createDinf() {
      DataInformationBox var3 = new DataInformationBox();
      DataReferenceBox var1 = new DataReferenceBox();
      var3.addBox(var1);
      DataEntryUrlBox var2 = new DataEntryUrlBox();
      var2.setFlags(1);
      var1.addBox(var2);
      return var3;
   }

   public Box createFtyp() {
      LinkedList var1 = new LinkedList();
      var1.add("isom");
      var1.add("iso6");
      var1.add("avc1");
      return new FileTypeBox("isom", 0L, var1);
   }

   protected Box createMdhd() {
      MediaHeaderBox var1 = new MediaHeaderBox();
      var1.setCreationTime(this.creationTime);
      var1.setModificationTime(this.creationTime);
      var1.setDuration(0L);
      var1.setTimescale(this.source.getTimescale());
      var1.setLanguage(this.source.getLanguage());
      return var1;
   }

   protected Box createMdia() {
      MediaBox var1 = new MediaBox();
      var1.addBox(this.createMdhd());
      var1.addBox(this.createMdiaHdlr());
      var1.addBox(this.createMinf());
      return var1;
   }

   protected Box createMdiaHdlr() {
      HandlerBox var1 = new HandlerBox();
      var1.setHandlerType(this.source.getHandler());
      return var1;
   }

   protected Box createMinf() {
      MediaInformationBox var1 = new MediaInformationBox();
      if (this.source.getHandler().equals("vide")) {
         var1.addBox(new VideoMediaHeaderBox());
      } else if (this.source.getHandler().equals("soun")) {
         var1.addBox(new SoundMediaHeaderBox());
      } else if (this.source.getHandler().equals("text")) {
         var1.addBox(new NullMediaHeaderBox());
      } else if (this.source.getHandler().equals("subt")) {
         var1.addBox(new SubtitleMediaHeaderBox());
      } else if (this.source.getHandler().equals("hint")) {
         var1.addBox(new HintMediaHeaderBox());
      } else if (this.source.getHandler().equals("sbtl")) {
         var1.addBox(new NullMediaHeaderBox());
      }

      var1.addBox(this.createDinf());
      var1.addBox(this.createStbl());
      return var1;
   }

   protected Box createMoov() {
      MovieBox var1 = new MovieBox();
      var1.addBox(this.createMvhd());
      var1.addBox(this.createTrak());
      var1.addBox(this.createMvex());
      return var1;
   }

   protected Box createMvex() {
      MovieExtendsBox var2 = new MovieExtendsBox();
      MovieExtendsHeaderBox var1 = new MovieExtendsHeaderBox();
      var1.setVersion(1);
      var1.setFragmentDuration(0L);
      var2.addBox(var1);
      var2.addBox(this.createTrex());
      return var2;
   }

   protected Box createMvhd() {
      MovieHeaderBox var1 = new MovieHeaderBox();
      var1.setVersion(1);
      var1.setCreationTime(this.creationTime);
      var1.setModificationTime(this.creationTime);
      var1.setDuration(0L);
      var1.setTimescale(this.source.getTimescale());
      var1.setNextTrackId(2L);
      return var1;
   }

   protected Box createStbl() {
      SampleTableBox var1 = new SampleTableBox();
      var1.addBox(this.source.getSampleDescriptionBox());
      var1.addBox(new TimeToSampleBox());
      var1.addBox(new SampleToChunkBox());
      var1.addBox(new SampleSizeBox());
      var1.addBox(new StaticChunkOffsetBox());
      return var1;
   }

   protected void createTfdt(TrackFragmentBox var1) {
      TrackFragmentBaseMediaDecodeTimeBox var2 = new TrackFragmentBaseMediaDecodeTimeBox();
      var2.setVersion(1);
      var2.setBaseMediaDecodeTime(this.currentFragmentStartTime);
      var1.addBox(var2);
   }

   protected void createTfhd(TrackFragmentBox var1) {
      TrackFragmentHeaderBox var3 = new TrackFragmentHeaderBox();
      var3.setDefaultSampleFlags(new SampleFlags());
      var3.setBaseDataOffset(-1L);
      TrackIdTrackExtension var2 = (TrackIdTrackExtension)this.source.getTrackExtension(TrackIdTrackExtension.class);
      if (var2 != null) {
         var3.setTrackId(var2.getTrackId());
      } else {
         var3.setTrackId(1L);
      }

      var3.setDefaultBaseIsMoof(true);
      var1.addBox(var3);
   }

   protected Box createTrak() {
      TrackBox var1 = new TrackBox();
      var1.addBox(this.source.getTrackHeaderBox());
      var1.addBox(this.createMdia());
      return var1;
   }

   protected Box createTrex() {
      TrackExtendsBox var1 = new TrackExtendsBox();
      var1.setTrackId(this.source.getTrackHeaderBox().getTrackId());
      var1.setDefaultSampleDescriptionIndex(1L);
      var1.setDefaultSampleDuration(0L);
      var1.setDefaultSampleSize(0L);
      SampleFlags var2 = new SampleFlags();
      if ("soun".equals(this.source.getHandler()) || "subt".equals(this.source.getHandler())) {
         var2.setSampleDependsOn(2);
         var2.setSampleIsDependedOn(2);
      }

      var1.setDefaultSampleFlags(var2);
      return var1;
   }

   protected void createTrun(TrackFragmentBox var1) {
      TrackRunBox var7 = new TrackRunBox();
      boolean var3 = true;
      var7.setVersion(1);
      var7.setSampleDurationPresent(true);
      var7.setSampleSizePresent(true);
      ArrayList var10 = new ArrayList(this.fragment.size());
      boolean var2;
      if (this.source.getTrackExtension(CompositionTimeTrackExtension.class) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      var7.setSampleCompositionTimeOffsetPresent(var2);
      if (this.source.getTrackExtension(SampleFlagsTrackExtension.class) != null) {
         var2 = var3;
      } else {
         var2 = false;
      }

      var7.setSampleFlagsPresent(var2);

      TrackRunBox.Entry var9;
      for(Iterator var8 = this.fragment.iterator(); var8.hasNext(); var10.add(var9)) {
         StreamingSample var6 = (StreamingSample)var8.next();
         var9 = new TrackRunBox.Entry();
         var9.setSampleSize((long)var6.getContent().remaining());
         if (var2) {
            SampleFlagsSampleExtension var5 = (SampleFlagsSampleExtension)StreamingSampleHelper.getSampleExtension(var6, SampleFlagsSampleExtension.class);
            SampleFlags var4 = new SampleFlags();
            var4.setIsLeading(var5.getIsLeading());
            var4.setSampleIsDependedOn(var5.getSampleIsDependedOn());
            var4.setSampleDependsOn(var5.getSampleDependsOn());
            var4.setSampleHasRedundancy(var5.getSampleHasRedundancy());
            var4.setSampleIsDifferenceSample(var5.isSampleIsNonSyncSample());
            var4.setSamplePaddingValue(var5.getSamplePaddingValue());
            var4.setSampleDegradationPriority(var5.getSampleDegradationPriority());
            var9.setSampleFlags(var4);
         }

         var9.setSampleDuration(var6.getDuration());
         if (var7.isSampleCompositionTimeOffsetPresent()) {
            var9.setSampleCompositionTimeOffset(((CompositionTimeSampleExtension)StreamingSampleHelper.getSampleExtension(var6, CompositionTimeSampleExtension.class)).getCompositionTimeOffset());
         }
      }

      var7.setEntries(var10);
      var1.addBox(var7);
   }

   public void write() throws IOException {
      WritableByteChannel var1 = Channels.newChannel(this.outputStream);
      this.createFtyp().getBox(var1);
      this.createMoov().getBox(var1);

      do {
         while(true) {
            InterruptedException var10000;
            label34: {
               boolean var10001;
               StreamingSample var2;
               try {
                  var2 = (StreamingSample)this.source.getSamples().poll(100L, TimeUnit.MILLISECONDS);
               } catch (InterruptedException var4) {
                  var10000 = var4;
                  var10001 = false;
                  break label34;
               }

               if (var2 == null) {
                  break;
               }

               try {
                  this.consumeSample(var2, var1);
                  continue;
               } catch (InterruptedException var3) {
                  var10000 = var3;
                  var10001 = false;
               }
            }

            InterruptedException var5 = var10000;
            var5.printStackTrace();
            break;
         }
      } while(this.source.hasMoreSamples());

   }
}
