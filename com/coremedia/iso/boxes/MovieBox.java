package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractContainerBox;
import java.util.Iterator;
import java.util.List;

public class MovieBox extends AbstractContainerBox {
   public static final String TYPE = "moov";

   public MovieBox() {
      super("moov");
   }

   public MovieHeaderBox getMovieHeaderBox() {
      Iterator var1 = this.getBoxes().iterator();

      while(var1.hasNext()) {
         Box var2 = (Box)var1.next();
         if (var2 instanceof MovieHeaderBox) {
            return (MovieHeaderBox)var2;
         }
      }

      return null;
   }

   public int getTrackCount() {
      return this.getBoxes(TrackBox.class).size();
   }

   public long[] getTrackNumbers() {
      List var3 = this.getBoxes(TrackBox.class);
      long[] var2 = new long[var3.size()];

      for(int var1 = 0; var1 < var3.size(); ++var1) {
         var2[var1] = ((TrackBox)var3.get(var1)).getTrackHeaderBox().getTrackId();
      }

      return var2;
   }
}
