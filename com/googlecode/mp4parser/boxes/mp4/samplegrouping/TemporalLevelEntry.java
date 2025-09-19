package com.googlecode.mp4parser.boxes.mp4.samplegrouping;

import java.nio.ByteBuffer;

public class TemporalLevelEntry extends GroupEntry {
   public static final String TYPE = "tele";
   private boolean levelIndependentlyDecodable;
   private short reserved;

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         TemporalLevelEntry var2 = (TemporalLevelEntry)var1;
         if (this.levelIndependentlyDecodable != var2.levelIndependentlyDecodable) {
            return false;
         } else {
            return this.reserved == var2.reserved;
         }
      } else {
         return false;
      }
   }

   public ByteBuffer get() {
      ByteBuffer var2 = ByteBuffer.allocate(1);
      short var1;
      if (this.levelIndependentlyDecodable) {
         var1 = 128;
      } else {
         var1 = 0;
      }

      var2.put((byte)var1);
      var2.rewind();
      return var2;
   }

   public String getType() {
      return "tele";
   }

   public int hashCode() {
      return this.levelIndependentlyDecodable * 31 + this.reserved;
   }

   public boolean isLevelIndependentlyDecodable() {
      return this.levelIndependentlyDecodable;
   }

   public void parse(ByteBuffer var1) {
      boolean var2;
      if ((var1.get() & 128) == 128) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.levelIndependentlyDecodable = var2;
   }

   public void setLevelIndependentlyDecodable(boolean var1) {
      this.levelIndependentlyDecodable = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("TemporalLevelEntry");
      var1.append("{levelIndependentlyDecodable=");
      var1.append(this.levelIndependentlyDecodable);
      var1.append('}');
      return var1.toString();
   }
}
