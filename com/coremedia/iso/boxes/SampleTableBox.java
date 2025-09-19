package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractContainerBox;
import java.util.Iterator;

public class SampleTableBox extends AbstractContainerBox {
   public static final String TYPE = "stbl";
   private SampleToChunkBox sampleToChunkBox;

   public SampleTableBox() {
      super("stbl");
   }

   public ChunkOffsetBox getChunkOffsetBox() {
      Iterator var1 = this.getBoxes().iterator();

      while(var1.hasNext()) {
         Box var2 = (Box)var1.next();
         if (var2 instanceof ChunkOffsetBox) {
            return (ChunkOffsetBox)var2;
         }
      }

      return null;
   }

   public CompositionTimeToSample getCompositionTimeToSample() {
      Iterator var2 = this.getBoxes().iterator();

      while(var2.hasNext()) {
         Box var1 = (Box)var2.next();
         if (var1 instanceof CompositionTimeToSample) {
            return (CompositionTimeToSample)var1;
         }
      }

      return null;
   }

   public SampleDependencyTypeBox getSampleDependencyTypeBox() {
      Iterator var2 = this.getBoxes().iterator();

      while(var2.hasNext()) {
         Box var1 = (Box)var2.next();
         if (var1 instanceof SampleDependencyTypeBox) {
            return (SampleDependencyTypeBox)var1;
         }
      }

      return null;
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      Iterator var1 = this.getBoxes().iterator();

      while(var1.hasNext()) {
         Box var2 = (Box)var1.next();
         if (var2 instanceof SampleDescriptionBox) {
            return (SampleDescriptionBox)var2;
         }
      }

      return null;
   }

   public SampleSizeBox getSampleSizeBox() {
      Iterator var1 = this.getBoxes().iterator();

      while(var1.hasNext()) {
         Box var2 = (Box)var1.next();
         if (var2 instanceof SampleSizeBox) {
            return (SampleSizeBox)var2;
         }
      }

      return null;
   }

   public SampleToChunkBox getSampleToChunkBox() {
      SampleToChunkBox var1 = this.sampleToChunkBox;
      if (var1 != null) {
         return var1;
      } else {
         Iterator var3 = this.getBoxes().iterator();

         while(var3.hasNext()) {
            Box var2 = (Box)var3.next();
            if (var2 instanceof SampleToChunkBox) {
               var1 = (SampleToChunkBox)var2;
               this.sampleToChunkBox = var1;
               return var1;
            }
         }

         return null;
      }
   }

   public SyncSampleBox getSyncSampleBox() {
      Iterator var1 = this.getBoxes().iterator();

      while(var1.hasNext()) {
         Box var2 = (Box)var1.next();
         if (var2 instanceof SyncSampleBox) {
            return (SyncSampleBox)var2;
         }
      }

      return null;
   }

   public TimeToSampleBox getTimeToSampleBox() {
      Iterator var2 = this.getBoxes().iterator();

      while(var2.hasNext()) {
         Box var1 = (Box)var2.next();
         if (var1 instanceof TimeToSampleBox) {
            return (TimeToSampleBox)var1;
         }
      }

      return null;
   }
}
