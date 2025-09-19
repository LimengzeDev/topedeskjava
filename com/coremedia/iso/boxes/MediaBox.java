package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractContainerBox;
import java.util.Iterator;

public class MediaBox extends AbstractContainerBox {
   public static final String TYPE = "mdia";

   public MediaBox() {
      super("mdia");
   }

   public HandlerBox getHandlerBox() {
      Iterator var1 = this.getBoxes().iterator();

      while(var1.hasNext()) {
         Box var2 = (Box)var1.next();
         if (var2 instanceof HandlerBox) {
            return (HandlerBox)var2;
         }
      }

      return null;
   }

   public MediaHeaderBox getMediaHeaderBox() {
      Iterator var2 = this.getBoxes().iterator();

      while(var2.hasNext()) {
         Box var1 = (Box)var2.next();
         if (var1 instanceof MediaHeaderBox) {
            return (MediaHeaderBox)var1;
         }
      }

      return null;
   }

   public MediaInformationBox getMediaInformationBox() {
      Iterator var2 = this.getBoxes().iterator();

      while(var2.hasNext()) {
         Box var1 = (Box)var2.next();
         if (var1 instanceof MediaInformationBox) {
            return (MediaInformationBox)var1;
         }
      }

      return null;
   }
}
