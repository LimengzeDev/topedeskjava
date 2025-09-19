package com.coremedia.iso.boxes.mdat;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.fragment.MovieExtendsBox;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.samples.DefaultMp4SampleList;
import com.googlecode.mp4parser.authoring.samples.FragmentedMp4SampleList;
import java.util.AbstractList;
import java.util.List;

public class SampleList extends AbstractList<Sample> {
   List<Sample> samples;

   public SampleList(TrackBox var1, IsoFile... var2) {
      Container var3 = ((Box)var1.getParent()).getParent();
      if (var1.getParent().getBoxes(MovieExtendsBox.class).isEmpty()) {
         if (var2.length > 0) {
            throw new RuntimeException("The TrackBox comes from a standard MP4 file. Only use the additionalFragments param if you are dealing with ( fragmented MP4 files AND additional fragments in standalone files )");
         }

         this.samples = new DefaultMp4SampleList(var1.getTrackHeaderBox().getTrackId(), var3);
      } else {
         this.samples = new FragmentedMp4SampleList(var1.getTrackHeaderBox().getTrackId(), var3, var2);
      }

   }

   public Sample get(int var1) {
      return (Sample)this.samples.get(var1);
   }

   public int size() {
      return this.samples.size();
   }
}
