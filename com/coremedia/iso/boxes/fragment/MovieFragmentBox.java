package com.coremedia.iso.boxes.fragment;

import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.DataSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MovieFragmentBox extends AbstractContainerBox {
   public static final String TYPE = "moof";

   public MovieFragmentBox() {
      super("moof");
   }

   public DataSource getFileChannel() {
      return this.dataSource;
   }

   public List<Long> getSyncSamples(SampleDependencyTypeBox var1) {
      ArrayList var4 = new ArrayList();
      Iterator var5 = var1.getEntries().iterator();

      for(long var2 = 1L; var5.hasNext(); ++var2) {
         if (((SampleDependencyTypeBox.Entry)var5.next()).getSampleDependsOn() == 2) {
            var4.add(var2);
         }
      }

      return var4;
   }

   public int getTrackCount() {
      return this.getBoxes(TrackFragmentBox.class, false).size();
   }

   public List<TrackFragmentHeaderBox> getTrackFragmentHeaderBoxes() {
      return this.getBoxes(TrackFragmentHeaderBox.class, true);
   }

   public long[] getTrackNumbers() {
      int var1 = 0;
      List var2 = this.getBoxes(TrackFragmentBox.class, false);

      long[] var3;
      for(var3 = new long[var2.size()]; var1 < var2.size(); ++var1) {
         var3[var1] = ((TrackFragmentBox)var2.get(var1)).getTrackFragmentHeaderBox().getTrackId();
      }

      return var3;
   }

   public List<TrackRunBox> getTrackRunBoxes() {
      return this.getBoxes(TrackRunBox.class, true);
   }
}
