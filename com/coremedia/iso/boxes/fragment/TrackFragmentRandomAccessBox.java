package com.coremedia.iso.boxes.fragment;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeReaderVariable;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.IsoTypeWriterVariable;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class TrackFragmentRandomAccessBox extends AbstractFullBox {
   public static final String TYPE = "tfra";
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
   private List<Entry> entries = Collections.emptyList();
   private int lengthSizeOfSampleNum = 2;
   private int lengthSizeOfTrafNum = 2;
   private int lengthSizeOfTrunNum = 2;
   private int reserved;
   private long trackId;

   static {
      ajc$preClinit();
   }

   public TrackFragmentRandomAccessBox() {
      super("tfra");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("TrackFragmentRandomAccessBox.java", TrackFragmentRandomAccessBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setTrackId", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "long", "trackId", "", "void"), 145);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLengthSizeOfTrafNum", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "int", "lengthSizeOfTrafNum", "", "void"), 149);
      ajc$tjp_10 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntries", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", "java.util.List"), 185);
      ajc$tjp_11 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEntries", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "java.util.List", "entries", "", "void"), 189);
      ajc$tjp_12 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", "java.lang.String"), 290);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLengthSizeOfTrunNum", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "int", "lengthSizeOfTrunNum", "", "void"), 153);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLengthSizeOfSampleNum", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "int", "lengthSizeOfSampleNum", "", "void"), 157);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getTrackId", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", "long"), 161);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getReserved", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", "int"), 165);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLengthSizeOfTrafNum", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", "int"), 169);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLengthSizeOfTrunNum", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", "int"), 173);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLengthSizeOfSampleNum", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", "int"), 177);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getNumberOfEntries", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", "long"), 181);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.trackId = IsoTypeReader.readUInt32(var1);
      long var3 = IsoTypeReader.readUInt32(var1);
      this.reserved = (int)(var3 >> 6);
      this.lengthSizeOfTrafNum = ((int)(63L & var3) >> 4) + 1;
      this.lengthSizeOfTrunNum = ((int)(12L & var3) >> 2) + 1;
      this.lengthSizeOfSampleNum = (int)(var3 & 3L) + 1;
      var3 = IsoTypeReader.readUInt32(var1);
      this.entries = new ArrayList();

      for(int var2 = 0; (long)var2 < var3; ++var2) {
         Entry var5 = new Entry();
         if (this.getVersion() == 1) {
            var5.time = IsoTypeReader.readUInt64(var1);
            var5.moofOffset = IsoTypeReader.readUInt64(var1);
         } else {
            var5.time = IsoTypeReader.readUInt32(var1);
            var5.moofOffset = IsoTypeReader.readUInt32(var1);
         }

         var5.trafNumber = IsoTypeReaderVariable.read(var1, this.lengthSizeOfTrafNum);
         var5.trunNumber = IsoTypeReaderVariable.read(var1, this.lengthSizeOfTrunNum);
         var5.sampleNumber = IsoTypeReaderVariable.read(var1, this.lengthSizeOfSampleNum);
         this.entries.add(var5);
      }

   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeUInt32(var1, this.trackId);
      IsoTypeWriter.writeUInt32(var1, (long)(this.reserved << 6) | (long)((this.lengthSizeOfTrafNum - 1 & 3) << 4) | (long)((this.lengthSizeOfTrunNum - 1 & 3) << 2) | (long)(this.lengthSizeOfSampleNum - 1 & 3));
      IsoTypeWriter.writeUInt32(var1, (long)this.entries.size());
      Iterator var2 = this.entries.iterator();

      while(var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         if (this.getVersion() == 1) {
            IsoTypeWriter.writeUInt64(var1, var3.time);
            IsoTypeWriter.writeUInt64(var1, var3.moofOffset);
         } else {
            IsoTypeWriter.writeUInt32(var1, var3.time);
            IsoTypeWriter.writeUInt32(var1, var3.moofOffset);
         }

         IsoTypeWriterVariable.write(var3.trafNumber, var1, this.lengthSizeOfTrafNum);
         IsoTypeWriterVariable.write(var3.trunNumber, var1, this.lengthSizeOfTrunNum);
         IsoTypeWriterVariable.write(var3.sampleNumber, var1, this.lengthSizeOfSampleNum);
      }

   }

   protected long getContentSize() {
      int var1;
      if (this.getVersion() == 1) {
         var1 = this.entries.size() * 16;
      } else {
         var1 = this.entries.size() * 8;
      }

      return 16L + (long)var1 + (long)(this.lengthSizeOfTrafNum * this.entries.size()) + (long)(this.lengthSizeOfTrunNum * this.entries.size()) + (long)(this.lengthSizeOfSampleNum * this.entries.size());
   }

   public List<Entry> getEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_10, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return Collections.unmodifiableList(this.entries);
   }

   public int getLengthSizeOfSampleNum() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.lengthSizeOfSampleNum;
   }

   public int getLengthSizeOfTrafNum() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.lengthSizeOfTrafNum;
   }

   public int getLengthSizeOfTrunNum() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_7, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.lengthSizeOfTrunNum;
   }

   public long getNumberOfEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_9, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return (long)this.entries.size();
   }

   public int getReserved() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_5, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.reserved;
   }

   public long getTrackId() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.trackId;
   }

   public void setEntries(List<Entry> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_11, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.entries = var1;
   }

   public void setLengthSizeOfSampleNum(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.lengthSizeOfSampleNum = var1;
   }

   public void setLengthSizeOfTrafNum(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.lengthSizeOfTrafNum = var1;
   }

   public void setLengthSizeOfTrunNum(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_2, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.lengthSizeOfTrunNum = var1;
   }

   public void setTrackId(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_0, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.trackId = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_12, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("TrackFragmentRandomAccessBox{trackId=");
      var2.append(this.trackId);
      var2.append(", entries=");
      var2.append(this.entries);
      var2.append('}');
      return var2.toString();
   }

   public static class Entry {
      private long moofOffset;
      private long sampleNumber;
      private long time;
      private long trafNumber;
      private long trunNumber;

      public Entry() {
      }

      public Entry(long var1, long var3, long var5, long var7, long var9) {
         this.moofOffset = var3;
         this.sampleNumber = var9;
         this.time = var1;
         this.trafNumber = var5;
         this.trunNumber = var7;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Entry var2 = (Entry)var1;
            if (this.moofOffset != var2.moofOffset) {
               return false;
            } else if (this.sampleNumber != var2.sampleNumber) {
               return false;
            } else if (this.time != var2.time) {
               return false;
            } else if (this.trafNumber != var2.trafNumber) {
               return false;
            } else {
               return this.trunNumber == var2.trunNumber;
            }
         } else {
            return false;
         }
      }

      public long getMoofOffset() {
         return this.moofOffset;
      }

      public long getSampleNumber() {
         return this.sampleNumber;
      }

      public long getTime() {
         return this.time;
      }

      public long getTrafNumber() {
         return this.trafNumber;
      }

      public long getTrunNumber() {
         return this.trunNumber;
      }

      public int hashCode() {
         long var5 = this.time;
         int var2 = (int)(var5 ^ var5 >>> 32);
         var5 = this.moofOffset;
         int var1 = (int)(var5 ^ var5 >>> 32);
         var5 = this.trafNumber;
         int var3 = (int)(var5 ^ var5 >>> 32);
         var5 = this.trunNumber;
         int var4 = (int)(var5 ^ var5 >>> 32);
         var5 = this.sampleNumber;
         return (((var2 * 31 + var1) * 31 + var3) * 31 + var4) * 31 + (int)(var5 ^ var5 >>> 32);
      }

      public void setMoofOffset(long var1) {
         this.moofOffset = var1;
      }

      public void setSampleNumber(long var1) {
         this.sampleNumber = var1;
      }

      public void setTime(long var1) {
         this.time = var1;
      }

      public void setTrafNumber(long var1) {
         this.trafNumber = var1;
      }

      public void setTrunNumber(long var1) {
         this.trunNumber = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("Entry{time=");
         var1.append(this.time);
         var1.append(", moofOffset=");
         var1.append(this.moofOffset);
         var1.append(", trafNumber=");
         var1.append(this.trafNumber);
         var1.append(", trunNumber=");
         var1.append(this.trunNumber);
         var1.append(", sampleNumber=");
         var1.append(this.sampleNumber);
         var1.append('}');
         return var1.toString();
      }
   }
}
