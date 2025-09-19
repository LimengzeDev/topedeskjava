package com.googlecode.mp4parser.boxes.threegpp26244;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitWriterBuffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class SegmentIndexBox extends AbstractFullBox {
   public static final String TYPE = "sidx";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_10;
   private static final JoinPoint.StaticPart ajc$tjp_11;
   private static final JoinPoint.StaticPart ajc$tjp_12;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private static final JoinPoint.StaticPart ajc$tjp_9;
   long earliestPresentationTime;
   List<Entry> entries = new ArrayList();
   long firstOffset;
   long referenceId;
   int reserved;
   long timeScale;

   static {
      ajc$preClinit();
   }

   public SegmentIndexBox() {
      super("sidx");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("SegmentIndexBox.java", SegmentIndexBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntries", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "", "", "", "java.util.List"), 128);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEntries", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "java.util.List", "entries", "", "void"), 132);
      ajc$tjp_10 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getReserved", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "", "", "", "int"), 168);
      ajc$tjp_11 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setReserved", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "int", "reserved", "", "void"), 172);
      ajc$tjp_12 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "", "", "", "java.lang.String"), 298);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getReferenceId", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "", "", "", "long"), 136);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setReferenceId", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "long", "referenceId", "", "void"), 140);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getTimeScale", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "", "", "", "long"), 144);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setTimeScale", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "long", "timeScale", "", "void"), 148);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEarliestPresentationTime", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "", "", "", "long"), 152);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEarliestPresentationTime", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "long", "earliestPresentationTime", "", "void"), 156);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getFirstOffset", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "", "", "", "long"), 160);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setFirstOffset", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "long", "firstOffset", "", "void"), 164);
   }

   protected void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.referenceId = IsoTypeReader.readUInt32(var1);
      this.timeScale = IsoTypeReader.readUInt32(var1);
      if (this.getVersion() == 0) {
         this.earliestPresentationTime = IsoTypeReader.readUInt32(var1);
         this.firstOffset = IsoTypeReader.readUInt32(var1);
      } else {
         this.earliestPresentationTime = IsoTypeReader.readUInt64(var1);
         this.firstOffset = IsoTypeReader.readUInt64(var1);
      }

      this.reserved = IsoTypeReader.readUInt16(var1);
      int var3 = IsoTypeReader.readUInt16(var1);

      for(int var2 = 0; var2 < var3; ++var2) {
         BitReaderBuffer var5 = new BitReaderBuffer(var1);
         Entry var4 = new Entry();
         var4.setReferenceType((byte)var5.readBits(1));
         var4.setReferencedSize(var5.readBits(31));
         var4.setSubsegmentDuration(IsoTypeReader.readUInt32(var1));
         var5 = new BitReaderBuffer(var1);
         var4.setStartsWithSap((byte)var5.readBits(1));
         var4.setSapType((byte)var5.readBits(3));
         var4.setSapDeltaTime(var5.readBits(28));
         this.entries.add(var4);
      }

   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeUInt32(var1, this.referenceId);
      IsoTypeWriter.writeUInt32(var1, this.timeScale);
      if (this.getVersion() == 0) {
         IsoTypeWriter.writeUInt32(var1, this.earliestPresentationTime);
         IsoTypeWriter.writeUInt32(var1, this.firstOffset);
      } else {
         IsoTypeWriter.writeUInt64(var1, this.earliestPresentationTime);
         IsoTypeWriter.writeUInt64(var1, this.firstOffset);
      }

      IsoTypeWriter.writeUInt16(var1, this.reserved);
      IsoTypeWriter.writeUInt16(var1, this.entries.size());
      Iterator var2 = this.entries.iterator();

      while(var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         BitWriterBuffer var4 = new BitWriterBuffer(var1);
         var4.writeBits(var3.getReferenceType(), 1);
         var4.writeBits(var3.getReferencedSize(), 31);
         IsoTypeWriter.writeUInt32(var1, var3.getSubsegmentDuration());
         var4 = new BitWriterBuffer(var1);
         var4.writeBits(var3.getStartsWithSap(), 1);
         var4.writeBits(var3.getSapType(), 3);
         var4.writeBits(var3.getSapDeltaTime(), 28);
      }

   }

   protected long getContentSize() {
      byte var1;
      if (this.getVersion() == 0) {
         var1 = 8;
      } else {
         var1 = 16;
      }

      return 12L + (long)var1 + 2L + 2L + (long)(this.entries.size() * 12);
   }

   public long getEarliestPresentationTime() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.earliestPresentationTime;
   }

   public List<Entry> getEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.entries;
   }

   public long getFirstOffset() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.firstOffset;
   }

   public long getReferenceId() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.referenceId;
   }

   public int getReserved() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_10, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.reserved;
   }

   public long getTimeScale() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.timeScale;
   }

   public void setEarliestPresentationTime(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_7, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.earliestPresentationTime = var1;
   }

   public void setEntries(List<Entry> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.entries = var1;
   }

   public void setFirstOffset(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_9, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.firstOffset = var1;
   }

   public void setReferenceId(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.referenceId = var1;
   }

   public void setReserved(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_11, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.reserved = var1;
   }

   public void setTimeScale(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_5, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.timeScale = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_12, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("SegmentIndexBox{entries=");
      var2.append(this.entries);
      var2.append(", referenceId=");
      var2.append(this.referenceId);
      var2.append(", timeScale=");
      var2.append(this.timeScale);
      var2.append(", earliestPresentationTime=");
      var2.append(this.earliestPresentationTime);
      var2.append(", firstOffset=");
      var2.append(this.firstOffset);
      var2.append(", reserved=");
      var2.append(this.reserved);
      var2.append('}');
      return var2.toString();
   }

   public static class Entry {
      byte referenceType;
      int referencedSize;
      int sapDeltaTime;
      byte sapType;
      byte startsWithSap;
      long subsegmentDuration;

      public Entry() {
      }

      public Entry(int var1, int var2, long var3, boolean var5, int var6, int var7) {
         this.referenceType = (byte)var1;
         this.referencedSize = var2;
         this.subsegmentDuration = var3;
         this.startsWithSap = (byte)var5;
         this.sapType = (byte)var6;
         this.sapDeltaTime = var7;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Entry var2 = (Entry)var1;
            if (this.referenceType != var2.referenceType) {
               return false;
            } else if (this.referencedSize != var2.referencedSize) {
               return false;
            } else if (this.sapDeltaTime != var2.sapDeltaTime) {
               return false;
            } else if (this.sapType != var2.sapType) {
               return false;
            } else if (this.startsWithSap != var2.startsWithSap) {
               return false;
            } else {
               return this.subsegmentDuration == var2.subsegmentDuration;
            }
         } else {
            return false;
         }
      }

      public byte getReferenceType() {
         return this.referenceType;
      }

      public int getReferencedSize() {
         return this.referencedSize;
      }

      public int getSapDeltaTime() {
         return this.sapDeltaTime;
      }

      public byte getSapType() {
         return this.sapType;
      }

      public byte getStartsWithSap() {
         return this.startsWithSap;
      }

      public long getSubsegmentDuration() {
         return this.subsegmentDuration;
      }

      public int hashCode() {
         byte var1 = this.referenceType;
         int var2 = this.referencedSize;
         long var3 = this.subsegmentDuration;
         return ((((var1 * 31 + var2) * 31 + (int)(var3 ^ var3 >>> 32)) * 31 + this.startsWithSap) * 31 + this.sapType) * 31 + this.sapDeltaTime;
      }

      public void setReferenceType(byte var1) {
         this.referenceType = var1;
      }

      public void setReferencedSize(int var1) {
         this.referencedSize = var1;
      }

      public void setSapDeltaTime(int var1) {
         this.sapDeltaTime = var1;
      }

      public void setSapType(byte var1) {
         this.sapType = var1;
      }

      public void setStartsWithSap(byte var1) {
         this.startsWithSap = var1;
      }

      public void setSubsegmentDuration(long var1) {
         this.subsegmentDuration = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("Entry{referenceType=");
         var1.append(this.referenceType);
         var1.append(", referencedSize=");
         var1.append(this.referencedSize);
         var1.append(", subsegmentDuration=");
         var1.append(this.subsegmentDuration);
         var1.append(", startsWithSap=");
         var1.append(this.startsWithSap);
         var1.append(", sapType=");
         var1.append(this.sapType);
         var1.append(", sapDeltaTime=");
         var1.append(this.sapDeltaTime);
         var1.append('}');
         return var1.toString();
      }
   }
}
