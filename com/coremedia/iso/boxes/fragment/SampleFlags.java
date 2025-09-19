package com.coremedia.iso.boxes.fragment;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.nio.ByteBuffer;

public class SampleFlags {
   private byte isLeading;
   private byte reserved;
   private int sampleDegradationPriority;
   private byte sampleDependsOn;
   private byte sampleHasRedundancy;
   private byte sampleIsDependedOn;
   private boolean sampleIsDifferenceSample;
   private byte samplePaddingValue;

   public SampleFlags() {
   }

   public SampleFlags(ByteBuffer var1) {
      long var3 = IsoTypeReader.readUInt32(var1);
      this.reserved = (byte)((int)((-268435456L & var3) >> 28));
      this.isLeading = (byte)((int)((201326592L & var3) >> 26));
      this.sampleDependsOn = (byte)((int)((50331648L & var3) >> 24));
      this.sampleIsDependedOn = (byte)((int)((12582912L & var3) >> 22));
      this.sampleHasRedundancy = (byte)((int)((3145728L & var3) >> 20));
      this.samplePaddingValue = (byte)((int)((917504L & var3) >> 17));
      boolean var2;
      if ((65536L & var3) >> 16 > 0L) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.sampleIsDifferenceSample = var2;
      this.sampleDegradationPriority = (int)(var3 & 65535L);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         SampleFlags var2 = (SampleFlags)var1;
         if (this.isLeading != var2.isLeading) {
            return false;
         } else if (this.reserved != var2.reserved) {
            return false;
         } else if (this.sampleDegradationPriority != var2.sampleDegradationPriority) {
            return false;
         } else if (this.sampleDependsOn != var2.sampleDependsOn) {
            return false;
         } else if (this.sampleHasRedundancy != var2.sampleHasRedundancy) {
            return false;
         } else if (this.sampleIsDependedOn != var2.sampleIsDependedOn) {
            return false;
         } else if (this.sampleIsDifferenceSample != var2.sampleIsDifferenceSample) {
            return false;
         } else {
            return this.samplePaddingValue == var2.samplePaddingValue;
         }
      } else {
         return false;
      }
   }

   public void getContent(ByteBuffer var1) {
      IsoTypeWriter.writeUInt32(var1, (long)(this.reserved << 28) | 0L | (long)(this.isLeading << 26) | (long)(this.sampleDependsOn << 24) | (long)(this.sampleIsDependedOn << 22) | (long)(this.sampleHasRedundancy << 20) | (long)(this.samplePaddingValue << 17) | (long)(this.sampleIsDifferenceSample << 16) | (long)this.sampleDegradationPriority);
   }

   public byte getIsLeading() {
      return this.isLeading;
   }

   public int getReserved() {
      return this.reserved;
   }

   public int getSampleDegradationPriority() {
      return this.sampleDegradationPriority;
   }

   public int getSampleDependsOn() {
      return this.sampleDependsOn;
   }

   public int getSampleHasRedundancy() {
      return this.sampleHasRedundancy;
   }

   public int getSampleIsDependedOn() {
      return this.sampleIsDependedOn;
   }

   public int getSamplePaddingValue() {
      return this.samplePaddingValue;
   }

   public int hashCode() {
      return ((((((this.reserved * 31 + this.isLeading) * 31 + this.sampleDependsOn) * 31 + this.sampleIsDependedOn) * 31 + this.sampleHasRedundancy) * 31 + this.samplePaddingValue) * 31 + this.sampleIsDifferenceSample) * 31 + this.sampleDegradationPriority;
   }

   public boolean isSampleIsDifferenceSample() {
      return this.sampleIsDifferenceSample;
   }

   public void setIsLeading(byte var1) {
      this.isLeading = var1;
   }

   public void setReserved(int var1) {
      this.reserved = (byte)var1;
   }

   public void setSampleDegradationPriority(int var1) {
      this.sampleDegradationPriority = var1;
   }

   public void setSampleDependsOn(int var1) {
      this.sampleDependsOn = (byte)var1;
   }

   public void setSampleHasRedundancy(int var1) {
      this.sampleHasRedundancy = (byte)var1;
   }

   public void setSampleIsDependedOn(int var1) {
      this.sampleIsDependedOn = (byte)var1;
   }

   public void setSampleIsDifferenceSample(boolean var1) {
      this.sampleIsDifferenceSample = var1;
   }

   public void setSamplePaddingValue(int var1) {
      this.samplePaddingValue = (byte)var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("SampleFlags{reserved=");
      var1.append(this.reserved);
      var1.append(", isLeading=");
      var1.append(this.isLeading);
      var1.append(", depOn=");
      var1.append(this.sampleDependsOn);
      var1.append(", isDepOn=");
      var1.append(this.sampleIsDependedOn);
      var1.append(", hasRedundancy=");
      var1.append(this.sampleHasRedundancy);
      var1.append(", padValue=");
      var1.append(this.samplePaddingValue);
      var1.append(", isDiffSample=");
      var1.append(this.sampleIsDifferenceSample);
      var1.append(", degradPrio=");
      var1.append(this.sampleDegradationPriority);
      var1.append('}');
      return var1.toString();
   }
}
