package com.coremedia.iso.boxes.fragment;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class TrackRunBox extends AbstractFullBox {
   public static final String TYPE = "trun";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_10;
   private static final JoinPoint.StaticPart ajc$tjp_11;
   private static final JoinPoint.StaticPart ajc$tjp_12;
   private static final JoinPoint.StaticPart ajc$tjp_13;
   private static final JoinPoint.StaticPart ajc$tjp_14;
   private static final JoinPoint.StaticPart ajc$tjp_15;
   private static final JoinPoint.StaticPart ajc$tjp_16;
   private static final JoinPoint.StaticPart ajc$tjp_17;
   private static final JoinPoint.StaticPart ajc$tjp_18;
   private static final JoinPoint.StaticPart ajc$tjp_19;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private static final JoinPoint.StaticPart ajc$tjp_9;
   private int dataOffset;
   private List<Entry> entries = new ArrayList();
   private SampleFlags firstSampleFlags;

   static {
      ajc$preClinit();
   }

   public TrackRunBox() {
      super("trun");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("TrackRunBox.java", TrackRunBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntries", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "java.util.List"), 57);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDataOffset", "com.coremedia.iso.boxes.fragment.TrackRunBox", "int", "dataOffset", "", "void"), 120);
      ajc$tjp_10 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDataOffsetPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "boolean", "v", "", "void"), 267);
      ajc$tjp_11 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setSampleSizePresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "boolean", "v", "", "void"), 275);
      ajc$tjp_12 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setSampleDurationPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "boolean", "v", "", "void"), 283);
      ajc$tjp_13 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setSampleFlagsPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "boolean", "v", "", "void"), 292);
      ajc$tjp_14 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setSampleCompositionTimeOffsetPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "boolean", "v", "", "void"), 300);
      ajc$tjp_15 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDataOffset", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "int"), 309);
      ajc$tjp_16 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getFirstSampleFlags", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "com.coremedia.iso.boxes.fragment.SampleFlags"), 313);
      ajc$tjp_17 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setFirstSampleFlags", "com.coremedia.iso.boxes.fragment.TrackRunBox", "com.coremedia.iso.boxes.fragment.SampleFlags", "firstSampleFlags", "", "void"), 317);
      ajc$tjp_18 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "java.lang.String"), 327);
      ajc$tjp_19 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEntries", "com.coremedia.iso.boxes.fragment.TrackRunBox", "java.util.List", "entries", "", "void"), 342);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSampleCompositionTimeOffsets", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "[J"), 129);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSampleCount", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "long"), 238);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "isDataOffsetPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "boolean"), 242);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "isFirstSampleFlagsPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "boolean"), 246);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "isSampleSizePresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "boolean"), 251);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "isSampleDurationPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "boolean"), 255);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "isSampleFlagsPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "boolean"), 259);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "isSampleCompositionTimeOffsetPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "boolean"), 263);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      long var3 = IsoTypeReader.readUInt32(var1);
      if ((this.getFlags() & 1) == 1) {
         this.dataOffset = CastUtils.l2i(IsoTypeReader.readUInt32(var1));
      } else {
         this.dataOffset = -1;
      }

      if ((this.getFlags() & 4) == 4) {
         this.firstSampleFlags = new SampleFlags(var1);
      }

      for(int var2 = 0; (long)var2 < var3; ++var2) {
         Entry var5 = new Entry();
         if ((this.getFlags() & 256) == 256) {
            var5.sampleDuration = IsoTypeReader.readUInt32(var1);
         }

         if ((this.getFlags() & 512) == 512) {
            var5.sampleSize = IsoTypeReader.readUInt32(var1);
         }

         if ((this.getFlags() & 1024) == 1024) {
            var5.sampleFlags = new SampleFlags(var1);
         }

         if ((this.getFlags() & 2048) == 2048) {
            var5.sampleCompositionTimeOffset = (long)var1.getInt();
         }

         this.entries.add(var5);
      }

   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeUInt32(var1, (long)this.entries.size());
      int var2 = this.getFlags();
      if ((var2 & 1) == 1) {
         IsoTypeWriter.writeUInt32(var1, (long)this.dataOffset);
      }

      if ((var2 & 4) == 4) {
         this.firstSampleFlags.getContent(var1);
      }

      Iterator var3 = this.entries.iterator();

      while(var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         if ((var2 & 256) == 256) {
            IsoTypeWriter.writeUInt32(var1, var4.sampleDuration);
         }

         if ((var2 & 512) == 512) {
            IsoTypeWriter.writeUInt32(var1, var4.sampleSize);
         }

         if ((var2 & 1024) == 1024) {
            var4.sampleFlags.getContent(var1);
         }

         if ((var2 & 2048) == 2048) {
            if (this.getVersion() == 0) {
               IsoTypeWriter.writeUInt32(var1, var4.sampleCompositionTimeOffset);
            } else {
               var1.putInt((int)var4.sampleCompositionTimeOffset);
            }
         }
      }

   }

   protected long getContentSize() {
      int var1 = this.getFlags();
      long var2;
      if ((var1 & 1) == 1) {
         var2 = 12L;
      } else {
         var2 = 8L;
      }

      long var6 = var2;
      if ((var1 & 4) == 4) {
         var6 = var2 + 4L;
      }

      long var4 = 0L;
      if ((var1 & 256) == 256) {
         var4 = 4L;
      }

      var2 = var4;
      if ((var1 & 512) == 512) {
         var2 = var4 + 4L;
      }

      var4 = var2;
      if ((var1 & 1024) == 1024) {
         var4 = var2 + 4L;
      }

      var2 = var4;
      if ((var1 & 2048) == 2048) {
         var2 = var4 + 4L;
      }

      return var6 + var2 * (long)this.entries.size();
   }

   public int getDataOffset() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_15, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.dataOffset;
   }

   public List<Entry> getEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.entries;
   }

   public SampleFlags getFirstSampleFlags() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_16, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.firstSampleFlags;
   }

   public long[] getSampleCompositionTimeOffsets() {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var3);
      if (!this.isSampleCompositionTimeOffsetPresent()) {
         return null;
      } else {
         int var2 = this.entries.size();
         long[] var4 = new long[var2];

         for(int var1 = 0; var1 < var2; ++var1) {
            var4[var1] = ((Entry)this.entries.get(var1)).getSampleCompositionTimeOffset();
         }

         return var4;
      }
   }

   public long getSampleCount() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_3, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return (long)this.entries.size();
   }

   public boolean isDataOffsetPresent() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return (this.getFlags() & 1) == 1;
   }

   public boolean isFirstSampleFlagsPresent() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_5, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return (this.getFlags() & 4) == 4;
   }

   public boolean isSampleCompositionTimeOffsetPresent() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_9, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return (this.getFlags() & 2048) == 2048;
   }

   public boolean isSampleDurationPresent() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_7, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return (this.getFlags() & 256) == 256;
   }

   public boolean isSampleFlagsPresent() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return (this.getFlags() & 1024) == 1024;
   }

   public boolean isSampleSizePresent() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return (this.getFlags() & 512) == 512;
   }

   public void setDataOffset(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      if (var1 == -1) {
         this.setFlags(this.getFlags() & 16777214);
      } else {
         this.setFlags(this.getFlags() | 1);
      }

      this.dataOffset = var1;
   }

   public void setDataOffsetPresent(boolean var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_10, this, this, Conversions.booleanObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      if (var1) {
         this.setFlags(this.getFlags() | 1);
      } else {
         this.setFlags(this.getFlags() & 16777214);
      }

   }

   public void setEntries(List<Entry> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_19, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.entries = var1;
   }

   public void setFirstSampleFlags(SampleFlags var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_17, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      if (var1 == null) {
         this.setFlags(this.getFlags() & 16777211);
      } else {
         this.setFlags(this.getFlags() | 4);
      }

      this.firstSampleFlags = var1;
   }

   public void setSampleCompositionTimeOffsetPresent(boolean var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_14, this, this, Conversions.booleanObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      if (var1) {
         this.setFlags(this.getFlags() | 2048);
      } else {
         this.setFlags(this.getFlags() & 16775167);
      }

   }

   public void setSampleDurationPresent(boolean var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_12, this, this, Conversions.booleanObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      if (var1) {
         this.setFlags(this.getFlags() | 256);
      } else {
         this.setFlags(this.getFlags() & 16776959);
      }

   }

   public void setSampleFlagsPresent(boolean var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_13, this, this, Conversions.booleanObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      if (var1) {
         this.setFlags(this.getFlags() | 1024);
      } else {
         this.setFlags(this.getFlags() & 16776191);
      }

   }

   public void setSampleSizePresent(boolean var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_11, this, this, Conversions.booleanObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      if (var1) {
         this.setFlags(this.getFlags() | 512);
      } else {
         this.setFlags(this.getFlags() & 16776703);
      }

   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_18, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder();
      var2.append("TrackRunBox");
      var2.append("{sampleCount=");
      var2.append(this.entries.size());
      var2.append(", dataOffset=");
      var2.append(this.dataOffset);
      var2.append(", dataOffsetPresent=");
      var2.append(this.isDataOffsetPresent());
      var2.append(", sampleSizePresent=");
      var2.append(this.isSampleSizePresent());
      var2.append(", sampleDurationPresent=");
      var2.append(this.isSampleDurationPresent());
      var2.append(", sampleFlagsPresentPresent=");
      var2.append(this.isSampleFlagsPresent());
      var2.append(", sampleCompositionTimeOffsetPresent=");
      var2.append(this.isSampleCompositionTimeOffsetPresent());
      var2.append(", firstSampleFlags=");
      var2.append(this.firstSampleFlags);
      var2.append('}');
      return var2.toString();
   }

   public static class Entry {
      private long sampleCompositionTimeOffset;
      private long sampleDuration;
      private SampleFlags sampleFlags;
      private long sampleSize;

      public Entry() {
      }

      public Entry(long var1, long var3, SampleFlags var5, int var6) {
         this.sampleDuration = var1;
         this.sampleSize = var3;
         this.sampleFlags = var5;
         this.sampleCompositionTimeOffset = (long)var6;
      }

      public long getSampleCompositionTimeOffset() {
         return this.sampleCompositionTimeOffset;
      }

      public long getSampleDuration() {
         return this.sampleDuration;
      }

      public SampleFlags getSampleFlags() {
         return this.sampleFlags;
      }

      public long getSampleSize() {
         return this.sampleSize;
      }

      public void setSampleCompositionTimeOffset(int var1) {
         this.sampleCompositionTimeOffset = (long)var1;
      }

      public void setSampleDuration(long var1) {
         this.sampleDuration = var1;
      }

      public void setSampleFlags(SampleFlags var1) {
         this.sampleFlags = var1;
      }

      public void setSampleSize(long var1) {
         this.sampleSize = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("Entry{duration=");
         var1.append(this.sampleDuration);
         var1.append(", size=");
         var1.append(this.sampleSize);
         var1.append(", dlags=");
         var1.append(this.sampleFlags);
         var1.append(", compTimeOffset=");
         var1.append(this.sampleCompositionTimeOffset);
         var1.append('}');
         return var1.toString();
      }
   }
}
