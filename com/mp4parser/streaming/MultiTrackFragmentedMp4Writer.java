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
import com.googlecode.mp4parser.util.Math;
import com.googlecode.mp4parser.util.Mp4Arrays;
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
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MultiTrackFragmentedMp4Writer implements StreamingMp4Writer {
   static final boolean $assertionsDisabled = false;
   CompositionTimeTrackExtension compositionTimeTrackExtension;
   Date creationTime;
   private long currentFragmentStartTime = 0L;
   private long currentTime = 0L;
   Map<StreamingTrack, List<StreamingSample>> fragmentBuffers = new HashMap();
   private final OutputStream outputStream;
   SampleFlagsTrackExtension sampleDependencyTrackExtension;
   private long sequenceNumber = 1L;
   StreamingTrack[] source;

   public MultiTrackFragmentedMp4Writer(StreamingTrack[] var1, OutputStream var2) {
      this.source = var1;
      this.outputStream = var2;
      this.creationTime = new Date();
      HashSet var10 = new HashSet();
      int var5 = var1.length;
      byte var4 = 0;

      int var3;
      StreamingTrack var8;
      for(var3 = 0; var3 < var5; ++var3) {
         var8 = var1[var3];
         if (var8.getTrackExtension(TrackIdTrackExtension.class) != null && var10.contains(((TrackIdTrackExtension)var8.getTrackExtension(TrackIdTrackExtension.class)).getTrackId())) {
            throw new RuntimeException("There may not be two tracks with the same trackID within one file");
         }
      }

      var5 = var1.length;

      for(var3 = var4; var3 < var5; ++var3) {
         var8 = var1[var3];
         if (var8.getTrackExtension(TrackIdTrackExtension.class) != null) {
            ArrayList var9 = new ArrayList(var10);
            Collections.sort(var9);
            long var6;
            if (var9.size() > 0) {
               var6 = (Long)var9.get(var9.size() - 1) + 1L;
            } else {
               var6 = 1L;
            }

            var8.addTrackExtension(new TrackIdTrackExtension(var6));
         }
      }

   }

   private void consumeSample(StreamingTrack var1, StreamingSample var2) throws IOException {
      synchronized(this){}
      SampleFlagsSampleExtension var11 = null;

      Throwable var10000;
      label655: {
         int var4;
         SampleExtension[] var13;
         boolean var10001;
         try {
            var13 = var2.getExtensions();
            var4 = var13.length;
         } catch (Throwable var70) {
            var10000 = var70;
            var10001 = false;
            break label655;
         }

         SampleFlagsSampleExtension var12;
         for(int var3 = 0; var3 < var4; var11 = var12) {
            SampleExtension var14 = var13[var3];

            label657: {
               try {
                  if (var14 instanceof SampleFlagsSampleExtension) {
                     var12 = (SampleFlagsSampleExtension)var14;
                     break label657;
                  }
               } catch (Throwable var69) {
                  var10000 = var69;
                  var10001 = false;
                  break label655;
               }

               var12 = var11;

               try {
                  if (!(var14 instanceof CompositionTimeSampleExtension)) {
                     break label657;
                  }

                  CompositionTimeSampleExtension var73 = (CompositionTimeSampleExtension)var14;
               } catch (Throwable var68) {
                  var10000 = var68;
                  var10001 = false;
                  break label655;
               }

               var12 = var11;
            }

            ++var3;
         }

         long var5;
         long var7;
         long var9;
         try {
            this.currentTime += var2.getDuration();
            ((List)this.fragmentBuffers.get(var1)).add(var2);
            var7 = this.currentTime;
            var9 = this.currentFragmentStartTime;
            var5 = var1.getTimescale();
         } catch (Throwable var67) {
            var10000 = var67;
            var10001 = false;
            break label655;
         }

         Long.signum(var5);
         if (var7 <= var9 + var5 * 3L) {
            return;
         }

         label621: {
            try {
               if (this.fragmentBuffers.size() <= 0) {
                  return;
               }

               if (this.sampleDependencyTrackExtension == null) {
                  break label621;
               }
            } catch (Throwable var66) {
               var10000 = var66;
               var10001 = false;
               break label655;
            }

            if (var11 != null) {
               try {
                  if (!var11.isSyncSample()) {
                     return;
                  }
               } catch (Throwable var65) {
                  var10000 = var65;
                  var10001 = false;
                  break label655;
               }
            }
         }

         label613:
         try {
            WritableByteChannel var72 = Channels.newChannel(this.outputStream);
            this.createMoof(var1).getBox(var72);
            this.createMdat(var1).getBox(var72);
            this.currentFragmentStartTime = this.currentTime;
            this.fragmentBuffers.clear();
            return;
         } catch (Throwable var64) {
            var10000 = var64;
            var10001 = false;
            break label613;
         }
      }

      Throwable var71 = var10000;
      throw var71;
   }

   private Box createMdat(StreamingTrack var1) {
      return new WriteOnlyBox(this, "mdat", var1) {
         final MultiTrackFragmentedMp4Writer this$0;
         private final StreamingTrack val$streamingTrack;

         {
            this.this$0 = var1;
            this.val$streamingTrack = var3;
         }

         public void getBox(WritableByteChannel var1) throws IOException {
            ArrayList var4 = new ArrayList();
            Iterator var5 = ((List)this.this$0.fragmentBuffers.get(this.val$streamingTrack)).iterator();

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
            Iterator var3 = ((List)this.this$0.fragmentBuffers.get(this.val$streamingTrack)).iterator();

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

   private Box createMoof(StreamingTrack var1) {
      MovieFragmentBox var2 = new MovieFragmentBox();
      this.createMfhd(this.sequenceNumber, var2);
      this.createTraf(var1, var2);
      TrackRunBox var3 = (TrackRunBox)var2.getTrackRunBoxes().get(0);
      var3.setDataOffset(1);
      var3.setDataOffset((int)(var2.getSize() + 8L));
      ++this.sequenceNumber;
      return var2;
   }

   private void createTraf(StreamingTrack var1, MovieFragmentBox var2) {
      TrackFragmentBox var3 = new TrackFragmentBox();
      var2.addBox(var3);
      this.createTfhd(var1, var3);
      this.createTfdt(var3);
      this.createTrun(var1, var3);
      var1.getTrackExtension(CencEncryptTrackExtension.class);
   }

   public void close() {
   }

   protected DataInformationBox createDinf() {
      DataInformationBox var2 = new DataInformationBox();
      DataReferenceBox var1 = new DataReferenceBox();
      var2.addBox(var1);
      DataEntryUrlBox var3 = new DataEntryUrlBox();
      var3.setFlags(1);
      var1.addBox(var3);
      return var2;
   }

   public Box createFtyp() {
      LinkedList var1 = new LinkedList();
      var1.add("isom");
      var1.add("iso6");
      var1.add("avc1");
      return new FileTypeBox("isom", 0L, var1);
   }

   protected Box createMdhd(StreamingTrack var1) {
      MediaHeaderBox var2 = new MediaHeaderBox();
      var2.setCreationTime(this.creationTime);
      var2.setModificationTime(this.creationTime);
      var2.setDuration(0L);
      var2.setTimescale(var1.getTimescale());
      var2.setLanguage(var1.getLanguage());
      return var2;
   }

   protected Box createMdia(StreamingTrack var1) {
      MediaBox var2 = new MediaBox();
      var2.addBox(this.createMdhd(var1));
      var2.addBox(this.createMdiaHdlr(var1));
      var2.addBox(this.createMinf(var1));
      return var2;
   }

   protected Box createMdiaHdlr(StreamingTrack var1) {
      HandlerBox var2 = new HandlerBox();
      var2.setHandlerType(var1.getHandler());
      return var2;
   }

   protected Box createMinf(StreamingTrack var1) {
      MediaInformationBox var2 = new MediaInformationBox();
      if (var1.getHandler().equals("vide")) {
         var2.addBox(new VideoMediaHeaderBox());
      } else if (var1.getHandler().equals("soun")) {
         var2.addBox(new SoundMediaHeaderBox());
      } else if (var1.getHandler().equals("text")) {
         var2.addBox(new NullMediaHeaderBox());
      } else if (var1.getHandler().equals("subt")) {
         var2.addBox(new SubtitleMediaHeaderBox());
      } else if (var1.getHandler().equals("hint")) {
         var2.addBox(new HintMediaHeaderBox());
      } else if (var1.getHandler().equals("sbtl")) {
         var2.addBox(new NullMediaHeaderBox());
      }

      var2.addBox(this.createDinf());
      var2.addBox(this.createStbl(var1));
      return var2;
   }

   protected Box createMoov() {
      MovieBox var4 = new MovieBox();
      var4.addBox(this.createMvhd());
      StreamingTrack[] var3 = this.source;
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var4.addBox(this.createTrak(var3[var1]));
      }

      var4.addBox(this.createMvex());
      return var4;
   }

   protected Box createMvex() {
      MovieExtendsBox var3 = new MovieExtendsBox();
      MovieExtendsHeaderBox var4 = new MovieExtendsHeaderBox();
      var4.setVersion(1);
      var4.setFragmentDuration(0L);
      var3.addBox(var4);
      StreamingTrack[] var5 = this.source;
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3.addBox(this.createTrex(var5[var1]));
      }

      return var3;
   }

   protected Box createMvhd() {
      MovieHeaderBox var4 = new MovieHeaderBox();
      var4.setVersion(1);
      var4.setCreationTime(this.creationTime);
      var4.setModificationTime(this.creationTime);
      var4.setDuration(0L);
      long[] var3 = new long[0];
      StreamingTrack[] var5 = this.source;
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Mp4Arrays.copyOfAndAppend(var3, var5[var1].getTimescale());
      }

      var4.setTimescale(Math.lcm(var3));
      var4.setNextTrackId(2L);
      return var4;
   }

   protected Box createStbl(StreamingTrack var1) {
      SampleTableBox var2 = new SampleTableBox();
      var2.addBox(var1.getSampleDescriptionBox());
      var2.addBox(new TimeToSampleBox());
      var2.addBox(new SampleToChunkBox());
      var2.addBox(new SampleSizeBox());
      var2.addBox(new StaticChunkOffsetBox());
      return var2;
   }

   protected void createTfdt(TrackFragmentBox var1) {
      TrackFragmentBaseMediaDecodeTimeBox var2 = new TrackFragmentBaseMediaDecodeTimeBox();
      var2.setVersion(1);
      var2.setBaseMediaDecodeTime(this.currentFragmentStartTime);
      var1.addBox(var2);
   }

   protected void createTfhd(StreamingTrack var1, TrackFragmentBox var2) {
      TrackFragmentHeaderBox var3 = new TrackFragmentHeaderBox();
      var3.setDefaultSampleFlags(new SampleFlags());
      var3.setBaseDataOffset(-1L);
      var3.setTrackId(((TrackIdTrackExtension)var1.getTrackExtension(TrackIdTrackExtension.class)).getTrackId());
      var3.setDefaultBaseIsMoof(true);
      var2.addBox(var3);
   }

   protected Box createTrak(StreamingTrack var1) {
      TrackBox var2 = new TrackBox();
      var2.addBox(var1.getTrackHeaderBox());
      var2.addBox(var1.getTrackHeaderBox());
      var2.addBox(this.createMdia(var1));
      return var2;
   }

   protected Box createTrex(StreamingTrack var1) {
      TrackExtendsBox var2 = new TrackExtendsBox();
      var2.setTrackId(var1.getTrackHeaderBox().getTrackId());
      var2.setDefaultSampleDescriptionIndex(1L);
      var2.setDefaultSampleDuration(0L);
      var2.setDefaultSampleSize(0L);
      SampleFlags var3 = new SampleFlags();
      if ("soun".equals(var1.getHandler()) || "subt".equals(var1.getHandler())) {
         var3.setSampleDependsOn(2);
         var3.setSampleIsDependedOn(2);
      }

      var2.setDefaultSampleFlags(var3);
      return var2;
   }

   protected void createTrun(StreamingTrack var1, TrackFragmentBox var2) {
      TrackRunBox var6 = new TrackRunBox();
      boolean var4 = true;
      var6.setVersion(1);
      var6.setSampleDurationPresent(true);
      var6.setSampleSizePresent(true);
      ArrayList var5 = new ArrayList(this.fragmentBuffers.size());
      boolean var3;
      if (var1.getTrackExtension(CompositionTimeTrackExtension.class) != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      var6.setSampleCompositionTimeOffsetPresent(var3);
      if (var1.getTrackExtension(SampleFlagsTrackExtension.class) != null) {
         var3 = var4;
      } else {
         var3 = false;
      }

      var6.setSampleFlagsPresent(var3);

      TrackRunBox.Entry var11;
      for(Iterator var10 = ((List)this.fragmentBuffers.get(var1)).iterator(); var10.hasNext(); var5.add(var11)) {
         StreamingSample var9 = (StreamingSample)var10.next();
         var11 = new TrackRunBox.Entry();
         var11.setSampleSize((long)var9.getContent().remaining());
         if (var3) {
            SampleFlagsSampleExtension var7 = (SampleFlagsSampleExtension)StreamingSampleHelper.getSampleExtension(var9, SampleFlagsSampleExtension.class);
            SampleFlags var8 = new SampleFlags();
            var8.setIsLeading(var7.getIsLeading());
            var8.setSampleIsDependedOn(var7.getSampleIsDependedOn());
            var8.setSampleDependsOn(var7.getSampleDependsOn());
            var8.setSampleHasRedundancy(var7.getSampleHasRedundancy());
            var8.setSampleIsDifferenceSample(var7.isSampleIsNonSyncSample());
            var8.setSamplePaddingValue(var7.getSamplePaddingValue());
            var8.setSampleDegradationPriority(var7.getSampleDegradationPriority());
            var11.setSampleFlags(var8);
         }

         var11.setSampleDuration(var9.getDuration());
         if (var6.isSampleCompositionTimeOffsetPresent()) {
            var11.setSampleCompositionTimeOffset(((CompositionTimeSampleExtension)StreamingSampleHelper.getSampleExtension(var9, CompositionTimeSampleExtension.class)).getCompositionTimeOffset());
         }
      }

      var6.setEntries(var5);
      var2.addBox(var6);
   }

   public void write() throws IOException {
      WritableByteChannel var3 = Channels.newChannel(this.outputStream);
      this.createFtyp().getBox(var3);
      this.createMoov().getBox(var3);
      ExecutorService var5 = Executors.newFixedThreadPool(this.source.length);
      StreamingTrack[] var4 = this.source;
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var5.submit(new ConsumeSamplesCallable(this, var4[var1]));
      }

   }

   class ConsumeSamplesCallable implements Callable {
      private StreamingTrack streamingTrack;
      final MultiTrackFragmentedMp4Writer this$0;

      public ConsumeSamplesCallable(MultiTrackFragmentedMp4Writer var1, StreamingTrack var2) {
         this.this$0 = var1;
         this.streamingTrack = var2;
      }

      public Object call() throws Exception {
         label31:
         do {
            InterruptedException var10000;
            while(true) {
               StreamingSample var1;
               boolean var10001;
               try {
                  var1 = (StreamingSample)this.streamingTrack.getSamples().poll(100L, TimeUnit.MILLISECONDS);
               } catch (InterruptedException var3) {
                  var10000 = var3;
                  var10001 = false;
                  break;
               }

               if (var1 == null) {
                  continue label31;
               }

               try {
                  this.this$0.consumeSample(this.streamingTrack, var1);
               } catch (InterruptedException var2) {
                  var10000 = var2;
                  var10001 = false;
                  break;
               }
            }

            InterruptedException var4 = var10000;
            var4.printStackTrace();
         } while(this.streamingTrack.hasMoreSamples());

         return null;
      }
   }
}
