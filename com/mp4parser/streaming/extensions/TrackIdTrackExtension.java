package com.mp4parser.streaming.extensions;

import com.mp4parser.streaming.TrackExtension;

public class TrackIdTrackExtension implements TrackExtension {
   private long trackId = 1L;

   public TrackIdTrackExtension(long var1) {
      this.trackId = var1;
   }

   public long getTrackId() {
      return this.trackId;
   }
}
