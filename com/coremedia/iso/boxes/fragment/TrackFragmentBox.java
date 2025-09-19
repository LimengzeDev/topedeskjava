package com.coremedia.iso.boxes.fragment;

import com.coremedia.iso.boxes.Box;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.annotations.DoNotParseDetail;
import java.util.Iterator;

public class TrackFragmentBox extends AbstractContainerBox {
   public static final String TYPE = "traf";

   public TrackFragmentBox() {
      super("traf");
   }

   @DoNotParseDetail
   public TrackFragmentHeaderBox getTrackFragmentHeaderBox() {
      Iterator var1 = this.getBoxes().iterator();

      while(var1.hasNext()) {
         Box var2 = (Box)var1.next();
         if (var2 instanceof TrackFragmentHeaderBox) {
            return (TrackFragmentHeaderBox)var2;
         }
      }

      return null;
   }
}
