package com.mp4parser.iso14496.part15;

import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import java.nio.ByteBuffer;

public class TemporalSubLayerSampleGroup extends GroupEntry {
   public static final String TYPE = "tsas";
   int i;

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 != null && this.getClass() == var1.getClass();
      }
   }

   public ByteBuffer get() {
      return ByteBuffer.allocate(0);
   }

   public String getType() {
      return "tsas";
   }

   public int hashCode() {
      return 41;
   }

   public void parse(ByteBuffer var1) {
   }
}
