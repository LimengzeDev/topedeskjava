package com.googlecode.mp4parser.authoring.builder;

import com.googlecode.mp4parser.authoring.Track;
import java.util.Map;

public class StaticFragmentIntersectionFinderImpl implements Fragmenter {
   Map<Track, long[]> sampleNumbers;

   public StaticFragmentIntersectionFinderImpl(Map<Track, long[]> var1) {
      this.sampleNumbers = var1;
   }

   public long[] sampleNumbers(Track var1) {
      return (long[])this.sampleNumbers.get(var1);
   }
}
