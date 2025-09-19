package com.googlecode.mp4parser.boxes.mp4.samplegrouping;

import java.nio.ByteBuffer;

public class RollRecoveryEntry extends GroupEntry {
   public static final String TYPE = "roll";
   private short rollDistance;

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         RollRecoveryEntry var2 = (RollRecoveryEntry)var1;
         return this.rollDistance == var2.rollDistance;
      } else {
         return false;
      }
   }

   public ByteBuffer get() {
      ByteBuffer var1 = ByteBuffer.allocate(2);
      var1.putShort(this.rollDistance);
      var1.rewind();
      return var1;
   }

   public short getRollDistance() {
      return this.rollDistance;
   }

   public String getType() {
      return "roll";
   }

   public int hashCode() {
      return this.rollDistance;
   }

   public void parse(ByteBuffer var1) {
      this.rollDistance = var1.getShort();
   }

   public void setRollDistance(short var1) {
      this.rollDistance = var1;
   }
}
