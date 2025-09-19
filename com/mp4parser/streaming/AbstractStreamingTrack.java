package com.mp4parser.streaming;

import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.TrackHeaderBox;
import java.util.HashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public abstract class AbstractStreamingTrack implements StreamingTrack {
   protected BlockingQueue<StreamingSample> samples = new ArrayBlockingQueue(1000);
   protected SampleDescriptionBox stsd;
   protected TrackHeaderBox tkhd;
   protected HashMap<Class<? extends TrackExtension>, TrackExtension> trackExtensions = new HashMap();

   public AbstractStreamingTrack() {
      TrackHeaderBox var1 = new TrackHeaderBox();
      this.tkhd = var1;
      var1.setTrackId(1L);
   }

   public void addTrackExtension(TrackExtension var1) {
      this.trackExtensions.put(var1.getClass(), var1);
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.stsd;
   }

   public BlockingQueue<StreamingSample> getSamples() {
      return this.samples;
   }

   public <T extends TrackExtension> T getTrackExtension(Class<T> var1) {
      return (TrackExtension)this.trackExtensions.get(var1);
   }

   public TrackHeaderBox getTrackHeaderBox() {
      return this.tkhd;
   }

   public boolean hasMoreSamples() {
      return false;
   }

   public void removeTrackExtension(Class<? extends TrackExtension> var1) {
      this.trackExtensions.remove(var1);
   }
}
