package com.mp4parser.streaming.extensions;

import com.mp4parser.streaming.SampleExtension;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class SampleFlagsSampleExtension implements SampleExtension {
   public static Map<Long, SampleFlagsSampleExtension> pool = Collections.synchronizedMap(new HashMap());
   private byte isLeading;
   private int sampleDegradationPriority;
   private byte sampleDependsOn;
   private byte sampleHasRedundancy;
   private byte sampleIsDependedOn;
   private boolean sampleIsNonSyncSample;
   private byte samplePaddingValue;

   public static SampleFlagsSampleExtension create(byte var0, byte var1, byte var2, byte var3, byte var4, boolean var5, int var6) {
      long var7 = (long)((var1 << 2) + var0 + (var2 << 4) + (var3 << 6)) + (long)(var4 << 8) + (long)(var6 << 11) + (long)(var5 << 27);
      SampleFlagsSampleExtension var10 = (SampleFlagsSampleExtension)pool.get(var7);
      SampleFlagsSampleExtension var9 = var10;
      if (var10 == null) {
         var9 = new SampleFlagsSampleExtension();
         var9.isLeading = var0;
         var9.sampleDependsOn = var1;
         var9.sampleIsDependedOn = var2;
         var9.sampleHasRedundancy = var3;
         var9.samplePaddingValue = var4;
         var9.sampleIsNonSyncSample = (boolean)var5;
         var9.sampleDegradationPriority = var6;
         pool.put(var7, var9);
      }

      return var9;
   }

   public byte getIsLeading() {
      return this.isLeading;
   }

   public int getSampleDegradationPriority() {
      return this.sampleDegradationPriority;
   }

   public byte getSampleDependsOn() {
      return this.sampleDependsOn;
   }

   public byte getSampleHasRedundancy() {
      return this.sampleHasRedundancy;
   }

   public byte getSampleIsDependedOn() {
      return this.sampleIsDependedOn;
   }

   public byte getSamplePaddingValue() {
      return this.samplePaddingValue;
   }

   public boolean isSampleIsNonSyncSample() {
      return this.sampleIsNonSyncSample;
   }

   public boolean isSyncSample() {
      return this.sampleIsNonSyncSample ^ true;
   }

   public void setIsLeading(byte var1) {
      this.isLeading = var1;
   }

   public void setSampleDegradationPriority(int var1) {
      this.sampleDegradationPriority = var1;
   }

   public void setSampleDependsOn(byte var1) {
      this.sampleDependsOn = var1;
   }

   public void setSampleHasRedundancy(byte var1) {
      this.sampleHasRedundancy = var1;
   }

   public void setSampleIsDependedOn(byte var1) {
      this.sampleIsDependedOn = var1;
   }

   public void setSampleIsNonSyncSample(boolean var1) {
      this.sampleIsNonSyncSample = var1;
   }

   public void setSamplePaddingValue(byte var1) {
      this.samplePaddingValue = var1;
   }
}
