package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class SampleToChunkBox extends AbstractFullBox {
   public static final String TYPE = "stsc";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   List<Entry> entries = Collections.emptyList();

   static {
      ajc$preClinit();
   }

   public SampleToChunkBox() {
      super("stsc");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("SampleToChunkBox.java", SampleToChunkBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "", "java.util.List"), 47);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEntries", "com.coremedia.iso.boxes.SampleToChunkBox", "java.util.List", "entries", "", "void"), 51);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.SampleToChunkBox", "", "", "", "java.lang.String"), 84);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "blowup", "com.coremedia.iso.boxes.SampleToChunkBox", "int", "chunkCount", "", "[J"), 95);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      int var3 = CastUtils.l2i(IsoTypeReader.readUInt32(var1));
      this.entries = new ArrayList(var3);

      for(int var2 = 0; var2 < var3; ++var2) {
         this.entries.add(new Entry(IsoTypeReader.readUInt32(var1), IsoTypeReader.readUInt32(var1), IsoTypeReader.readUInt32(var1)));
      }

   }

   public long[] blowup(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      long[] var4 = new long[var1];
      LinkedList var6 = new LinkedList(this.entries);
      Collections.reverse(var6);
      Iterator var5 = var6.iterator();

      Entry var3;
      Entry var7;
      for(var7 = (Entry)var5.next(); var1 > 1; var7 = var3) {
         var4[var1 - 1] = var7.getSamplesPerChunk();
         var3 = var7;
         if ((long)var1 == var7.getFirstChunk()) {
            var3 = (Entry)var5.next();
         }

         --var1;
      }

      var4[0] = var7.getSamplesPerChunk();
      return var4;
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeUInt32(var1, (long)this.entries.size());
      Iterator var2 = this.entries.iterator();

      while(var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         IsoTypeWriter.writeUInt32(var1, var3.getFirstChunk());
         IsoTypeWriter.writeUInt32(var1, var3.getSamplesPerChunk());
         IsoTypeWriter.writeUInt32(var1, var3.getSampleDescriptionIndex());
      }

   }

   protected long getContentSize() {
      return (long)(this.entries.size() * 12 + 8);
   }

   public List<Entry> getEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.entries;
   }

   public void setEntries(List<Entry> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.entries = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("SampleToChunkBox[entryCount=");
      var2.append(this.entries.size());
      var2.append("]");
      return var2.toString();
   }

   public static class Entry {
      long firstChunk;
      long sampleDescriptionIndex;
      long samplesPerChunk;

      public Entry(long var1, long var3, long var5) {
         this.firstChunk = var1;
         this.samplesPerChunk = var3;
         this.sampleDescriptionIndex = var5;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Entry var2 = (Entry)var1;
            if (this.firstChunk != var2.firstChunk) {
               return false;
            } else if (this.sampleDescriptionIndex != var2.sampleDescriptionIndex) {
               return false;
            } else {
               return this.samplesPerChunk == var2.samplesPerChunk;
            }
         } else {
            return false;
         }
      }

      public long getFirstChunk() {
         return this.firstChunk;
      }

      public long getSampleDescriptionIndex() {
         return this.sampleDescriptionIndex;
      }

      public long getSamplesPerChunk() {
         return this.samplesPerChunk;
      }

      public int hashCode() {
         long var3 = this.firstChunk;
         int var2 = (int)(var3 ^ var3 >>> 32);
         var3 = this.samplesPerChunk;
         int var1 = (int)(var3 ^ var3 >>> 32);
         var3 = this.sampleDescriptionIndex;
         return (var2 * 31 + var1) * 31 + (int)(var3 ^ var3 >>> 32);
      }

      public void setFirstChunk(long var1) {
         this.firstChunk = var1;
      }

      public void setSampleDescriptionIndex(long var1) {
         this.sampleDescriptionIndex = var1;
      }

      public void setSamplesPerChunk(long var1) {
         this.samplesPerChunk = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("Entry{firstChunk=");
         var1.append(this.firstChunk);
         var1.append(", samplesPerChunk=");
         var1.append(this.samplesPerChunk);
         var1.append(", sampleDescriptionIndex=");
         var1.append(this.sampleDescriptionIndex);
         var1.append('}');
         return var1.toString();
      }
   }
}
