package com.googlecode.mp4parser.boxes.mp4.samplegrouping;

import java.nio.ByteBuffer;

public class VisualRandomAccessEntry extends GroupEntry {
   public static final String TYPE = "rap ";
   private short numLeadingSamples;
   private boolean numLeadingSamplesKnown;

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         VisualRandomAccessEntry var2 = (VisualRandomAccessEntry)var1;
         if (this.numLeadingSamples != var2.numLeadingSamples) {
            return false;
         } else {
            return this.numLeadingSamplesKnown == var2.numLeadingSamplesKnown;
         }
      } else {
         return false;
      }
   }

   public ByteBuffer get() {
      ByteBuffer var2 = ByteBuffer.allocate(1);
      short var1;
      if (this.numLeadingSamplesKnown) {
         var1 = 128;
      } else {
         var1 = 0;
      }

      var2.put((byte)(var1 | this.numLeadingSamples & 127));
      var2.rewind();
      return var2;
   }

   public short getNumLeadingSamples() {
      return this.numLeadingSamples;
   }

   public String getType() {
      return "rap ";
   }

   public int hashCode() {
      return this.numLeadingSamplesKnown * 31 + this.numLeadingSamples;
   }

   public boolean isNumLeadingSamplesKnown() {
      return this.numLeadingSamplesKnown;
   }

   public void parse(ByteBuffer var1) {
      byte var2 = var1.get();
      boolean var3;
      if ((var2 & 128) == 128) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.numLeadingSamplesKnown = var3;
      this.numLeadingSamples = (short)(var2 & 127);
   }

   public void setNumLeadingSamples(short var1) {
      this.numLeadingSamples = var1;
   }

   public void setNumLeadingSamplesKnown(boolean var1) {
      this.numLeadingSamplesKnown = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("VisualRandomAccessEntry");
      var1.append("{numLeadingSamplesKnown=");
      var1.append(this.numLeadingSamplesKnown);
      var1.append(", numLeadingSamples=");
      var1.append(this.numLeadingSamples);
      var1.append('}');
      return var1.toString();
   }
}
