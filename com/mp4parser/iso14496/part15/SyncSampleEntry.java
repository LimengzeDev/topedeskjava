package com.mp4parser.iso14496.part15;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import java.nio.ByteBuffer;

public class SyncSampleEntry extends GroupEntry {
   public static final String TYPE = "sync";
   int nalUnitType;
   int reserved;

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         SyncSampleEntry var2 = (SyncSampleEntry)var1;
         if (this.nalUnitType != var2.nalUnitType) {
            return false;
         } else {
            return this.reserved == var2.reserved;
         }
      } else {
         return false;
      }
   }

   public ByteBuffer get() {
      ByteBuffer var1 = ByteBuffer.allocate(1);
      IsoTypeWriter.writeUInt8(var1, this.nalUnitType + (this.reserved << 6));
      return (ByteBuffer)var1.rewind();
   }

   public int getNalUnitType() {
      return this.nalUnitType;
   }

   public int getReserved() {
      return this.reserved;
   }

   public String getType() {
      return "sync";
   }

   public int hashCode() {
      return this.reserved * 31 + this.nalUnitType;
   }

   public void parse(ByteBuffer var1) {
      int var2 = IsoTypeReader.readUInt8(var1);
      this.reserved = (var2 & 192) >> 6;
      this.nalUnitType = var2 & 63;
   }

   public void setNalUnitType(int var1) {
      this.nalUnitType = var1;
   }

   public void setReserved(int var1) {
      this.reserved = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("SyncSampleEntry{reserved=");
      var1.append(this.reserved);
      var1.append(", nalUnitType=");
      var1.append(this.nalUnitType);
      var1.append('}');
      return var1.toString();
   }
}
