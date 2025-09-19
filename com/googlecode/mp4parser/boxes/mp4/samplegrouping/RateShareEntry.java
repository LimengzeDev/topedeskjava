package com.googlecode.mp4parser.boxes.mp4.samplegrouping;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class RateShareEntry extends GroupEntry {
   public static final String TYPE = "rash";
   private short discardPriority;
   private List<Entry> entries = new LinkedList();
   private int maximumBitrate;
   private int minimumBitrate;
   private short operationPointCut;
   private short targetRateShare;

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         RateShareEntry var2 = (RateShareEntry)var1;
         if (this.discardPriority != var2.discardPriority) {
            return false;
         } else if (this.maximumBitrate != var2.maximumBitrate) {
            return false;
         } else if (this.minimumBitrate != var2.minimumBitrate) {
            return false;
         } else if (this.operationPointCut != var2.operationPointCut) {
            return false;
         } else if (this.targetRateShare != var2.targetRateShare) {
            return false;
         } else {
            List var3 = this.entries;
            List var4 = var2.entries;
            if (var3 != null) {
               if (!var3.equals(var4)) {
                  return false;
               }
            } else if (var4 != null) {
               return false;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public ByteBuffer get() {
      int var1 = this.operationPointCut;
      if (var1 == 1) {
         var1 = 13;
      } else {
         var1 = var1 * 6 + 11;
      }

      ByteBuffer var3 = ByteBuffer.allocate(var1);
      var3.putShort(this.operationPointCut);
      if (this.operationPointCut == 1) {
         var3.putShort(this.targetRateShare);
      } else {
         Iterator var2 = this.entries.iterator();

         while(var2.hasNext()) {
            Entry var4 = (Entry)var2.next();
            var3.putInt(var4.getAvailableBitrate());
            var3.putShort(var4.getTargetRateShare());
         }
      }

      var3.putInt(this.maximumBitrate);
      var3.putInt(this.minimumBitrate);
      IsoTypeWriter.writeUInt8(var3, this.discardPriority);
      var3.rewind();
      return var3;
   }

   public short getDiscardPriority() {
      return this.discardPriority;
   }

   public List<Entry> getEntries() {
      return this.entries;
   }

   public int getMaximumBitrate() {
      return this.maximumBitrate;
   }

   public int getMinimumBitrate() {
      return this.minimumBitrate;
   }

   public short getOperationPointCut() {
      return this.operationPointCut;
   }

   public short getTargetRateShare() {
      return this.targetRateShare;
   }

   public String getType() {
      return "rash";
   }

   public int hashCode() {
      short var2 = this.operationPointCut;
      short var3 = this.targetRateShare;
      List var4 = this.entries;
      int var1;
      if (var4 != null) {
         var1 = var4.hashCode();
      } else {
         var1 = 0;
      }

      return ((((var2 * 31 + var3) * 31 + var1) * 31 + this.maximumBitrate) * 31 + this.minimumBitrate) * 31 + this.discardPriority;
   }

   public void parse(ByteBuffer var1) {
      short var2 = var1.getShort();
      this.operationPointCut = var2;
      int var3 = var2;
      if (var2 == 1) {
         this.targetRateShare = var1.getShort();
      } else {
         while(var3 > 0) {
            this.entries.add(new Entry(CastUtils.l2i(IsoTypeReader.readUInt32(var1)), var1.getShort()));
            --var3;
         }
      }

      this.maximumBitrate = CastUtils.l2i(IsoTypeReader.readUInt32(var1));
      this.minimumBitrate = CastUtils.l2i(IsoTypeReader.readUInt32(var1));
      this.discardPriority = (short)IsoTypeReader.readUInt8(var1);
   }

   public void setDiscardPriority(short var1) {
      this.discardPriority = var1;
   }

   public void setEntries(List<Entry> var1) {
      this.entries = var1;
   }

   public void setMaximumBitrate(int var1) {
      this.maximumBitrate = var1;
   }

   public void setMinimumBitrate(int var1) {
      this.minimumBitrate = var1;
   }

   public void setOperationPointCut(short var1) {
      this.operationPointCut = var1;
   }

   public void setTargetRateShare(short var1) {
      this.targetRateShare = var1;
   }

   public static class Entry {
      int availableBitrate;
      short targetRateShare;

      public Entry(int var1, short var2) {
         this.availableBitrate = var1;
         this.targetRateShare = var2;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Entry var2 = (Entry)var1;
            if (this.availableBitrate != var2.availableBitrate) {
               return false;
            } else {
               return this.targetRateShare == var2.targetRateShare;
            }
         } else {
            return false;
         }
      }

      public int getAvailableBitrate() {
         return this.availableBitrate;
      }

      public short getTargetRateShare() {
         return this.targetRateShare;
      }

      public int hashCode() {
         return this.availableBitrate * 31 + this.targetRateShare;
      }

      public void setAvailableBitrate(int var1) {
         this.availableBitrate = var1;
      }

      public void setTargetRateShare(short var1) {
         this.targetRateShare = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("{availableBitrate=");
         var1.append(this.availableBitrate);
         var1.append(", targetRateShare=");
         var1.append(this.targetRateShare);
         var1.append('}');
         return var1.toString();
      }
   }
}
