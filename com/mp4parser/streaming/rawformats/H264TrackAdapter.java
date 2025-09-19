package com.mp4parser.streaming.rawformats;

import com.googlecode.mp4parser.FileDataSourceImpl;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.tracks.h264.H264TrackImpl;
import com.mp4parser.streaming.AbstractStreamingTrack;
import com.mp4parser.streaming.MultiTrackFragmentedMp4Writer;
import com.mp4parser.streaming.SampleExtension;
import com.mp4parser.streaming.StreamingSample;
import com.mp4parser.streaming.StreamingTrack;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;

public class H264TrackAdapter extends AbstractStreamingTrack {
   H264TrackImpl h264Track;

   public H264TrackAdapter(H264TrackImpl var1) throws InterruptedException {
      this.h264Track = var1;
      this.samples = new ArrayBlockingQueue(100, true);
      (new Thread(this) {
         final H264TrackAdapter this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            try {
               this.this$0.parse();
            } catch (InterruptedException var2) {
               var2.printStackTrace();
            }

         }
      }).start();
      this.stsd = var1.getSampleDescriptionBox();
   }

   public static void main(String[] var0) throws IOException, InterruptedException {
      H264TrackAdapter var1 = new H264TrackAdapter(new H264TrackImpl(new FileDataSourceImpl("c:\\content\\big_buck_bunny_1080p_h264-2min.h264")));
      FileOutputStream var2 = new FileOutputStream("output.mp4");
      (new MultiTrackFragmentedMp4Writer(new StreamingTrack[]{var1}, var2)).write();
   }

   public String getHandler() {
      return this.h264Track.getHandler();
   }

   public String getLanguage() {
      return this.h264Track.getTrackMetaData().getLanguage();
   }

   public long getTimescale() {
      return this.h264Track.getTrackMetaData().getTimescale();
   }

   public void parse() throws InterruptedException {
      List var4 = this.h264Track.getSamples();

      for(int var1 = 0; var1 < var4.size(); ++var1) {
         PrintStream var6 = System.err;
         StringBuilder var5 = new StringBuilder("Jo! ");
         var5.append(var1);
         var5.append(" of ");
         var5.append(var4.size());
         var6.println(var5.toString());
         long var2 = this.h264Track.getSampleDurations()[var1];
         Sample var7 = (Sample)var4.get(var1);
         this.samples.put(new StreamingSample(this, var7, var2) {
            final H264TrackAdapter this$0;
            private final long val$duration;
            private final Sample val$sample;

            {
               this.this$0 = var1;
               this.val$sample = var2;
               this.val$duration = var3;
            }

            public ByteBuffer getContent() {
               return this.val$sample.asByteBuffer().duplicate();
            }

            public long getDuration() {
               return this.val$duration;
            }

            public SampleExtension[] getExtensions() {
               return new SampleExtension[0];
            }
         });
      }

      System.err.println("Jo!");
   }
}
