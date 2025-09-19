package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractContainerBox;
import java.util.Iterator;
import java.util.List;

public class TrackBox extends AbstractContainerBox {
   public static final String TYPE = "trak";
   private SampleTableBox sampleTableBox;

   public TrackBox() {
      super("trak");
   }

   public MediaBox getMediaBox() {
      Iterator var1 = this.getBoxes().iterator();

      while(var1.hasNext()) {
         Box var2 = (Box)var1.next();
         if (var2 instanceof MediaBox) {
            return (MediaBox)var2;
         }
      }

      return null;
   }

   public SampleTableBox getSampleTableBox() {
      SampleTableBox var1 = this.sampleTableBox;
      if (var1 != null) {
         return var1;
      } else {
         MediaBox var2 = this.getMediaBox();
         if (var2 != null) {
            MediaInformationBox var3 = var2.getMediaInformationBox();
            if (var3 != null) {
               var1 = var3.getSampleTableBox();
               this.sampleTableBox = var1;
               return var1;
            }
         }

         return null;
      }
   }

   public TrackHeaderBox getTrackHeaderBox() {
      Iterator var2 = this.getBoxes().iterator();

      while(var2.hasNext()) {
         Box var1 = (Box)var2.next();
         if (var1 instanceof TrackHeaderBox) {
            return (TrackHeaderBox)var1;
         }
      }

      return null;
   }

   public void setBoxes(List<Box> var1) {
      super.setBoxes(var1);
      this.sampleTableBox = null;
   }
}
