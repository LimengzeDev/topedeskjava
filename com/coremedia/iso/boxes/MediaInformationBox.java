package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractContainerBox;
import java.util.Iterator;

public class MediaInformationBox extends AbstractContainerBox {
   public static final String TYPE = "minf";

   public MediaInformationBox() {
      super("minf");
   }

   public AbstractMediaHeaderBox getMediaHeaderBox() {
      Iterator var2 = this.getBoxes().iterator();

      while(var2.hasNext()) {
         Box var1 = (Box)var2.next();
         if (var1 instanceof AbstractMediaHeaderBox) {
            return (AbstractMediaHeaderBox)var1;
         }
      }

      return null;
   }

   public SampleTableBox getSampleTableBox() {
      Iterator var2 = this.getBoxes().iterator();

      while(var2.hasNext()) {
         Box var1 = (Box)var2.next();
         if (var1 instanceof SampleTableBox) {
            return (SampleTableBox)var1;
         }
      }

      return null;
   }
}
