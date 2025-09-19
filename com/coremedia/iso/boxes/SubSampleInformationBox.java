package com.coremedia.iso.boxes;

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
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class SubSampleInformationBox extends AbstractFullBox {
   public static final String TYPE = "subs";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private List<SubSampleEntry> entries = new ArrayList();

   static {
      ajc$preClinit();
   }

   public SubSampleInformationBox() {
      super("subs");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("SubSampleInformationBox.java", SubSampleInformationBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntries", "com.coremedia.iso.boxes.SubSampleInformationBox", "", "", "", "java.util.List"), 50);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEntries", "com.coremedia.iso.boxes.SubSampleInformationBox", "java.util.List", "entries", "", "void"), 54);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.SubSampleInformationBox", "", "", "", "java.lang.String"), 124);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      long var7 = IsoTypeReader.readUInt32(var1);

      for(int var2 = 0; (long)var2 < var7; ++var2) {
         SubSampleEntry var10 = new SubSampleEntry();
         var10.setSampleDelta(IsoTypeReader.readUInt32(var1));
         int var4 = IsoTypeReader.readUInt16(var1);

         for(int var3 = 0; var3 < var4; ++var3) {
            SubSampleEntry.SubsampleEntry var9 = new SubSampleEntry.SubsampleEntry();
            long var5;
            if (this.getVersion() == 1) {
               var5 = IsoTypeReader.readUInt32(var1);
            } else {
               var5 = (long)IsoTypeReader.readUInt16(var1);
            }

            var9.setSubsampleSize(var5);
            var9.setSubsamplePriority(IsoTypeReader.readUInt8(var1));
            var9.setDiscardable(IsoTypeReader.readUInt8(var1));
            var9.setReserved(IsoTypeReader.readUInt32(var1));
            var10.getSubsampleEntries().add(var9);
         }

         this.entries.add(var10);
      }

   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeUInt32(var1, (long)this.entries.size());
      Iterator var2 = this.entries.iterator();

      while(var2.hasNext()) {
         SubSampleEntry var3 = (SubSampleEntry)var2.next();
         IsoTypeWriter.writeUInt32(var1, var3.getSampleDelta());
         IsoTypeWriter.writeUInt16(var1, var3.getSubsampleCount());
         Iterator var5 = var3.getSubsampleEntries().iterator();

         while(var5.hasNext()) {
            SubSampleEntry.SubsampleEntry var4 = (SubSampleEntry.SubsampleEntry)var5.next();
            if (this.getVersion() == 1) {
               IsoTypeWriter.writeUInt32(var1, var4.getSubsampleSize());
            } else {
               IsoTypeWriter.writeUInt16(var1, CastUtils.l2i(var4.getSubsampleSize()));
            }

            IsoTypeWriter.writeUInt8(var1, var4.getSubsamplePriority());
            IsoTypeWriter.writeUInt8(var1, var4.getDiscardable());
            IsoTypeWriter.writeUInt32(var1, var4.getReserved());
         }
      }

   }

   protected long getContentSize() {
      Iterator var4 = this.entries.iterator();
      long var2 = 8L;

      while(var4.hasNext()) {
         SubSampleEntry var5 = (SubSampleEntry)var4.next();
         var2 = var2 + 4L + 2L;

         for(int var1 = 0; var1 < var5.getSubsampleEntries().size(); ++var1) {
            if (this.getVersion() == 1) {
               var2 += 4L;
            } else {
               var2 += 2L;
            }

            var2 = var2 + 2L + 4L;
         }
      }

      return var2;
   }

   public List<SubSampleEntry> getEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.entries;
   }

   public void setEntries(List<SubSampleEntry> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.entries = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("SubSampleInformationBox{entryCount=");
      var2.append(this.entries.size());
      var2.append(", entries=");
      var2.append(this.entries);
      var2.append('}');
      return var2.toString();
   }

   public static class SubSampleEntry {
      private long sampleDelta;
      private List<SubsampleEntry> subsampleEntries = new ArrayList();

      public long getSampleDelta() {
         return this.sampleDelta;
      }

      public int getSubsampleCount() {
         return this.subsampleEntries.size();
      }

      public List<SubsampleEntry> getSubsampleEntries() {
         return this.subsampleEntries;
      }

      public void setSampleDelta(long var1) {
         this.sampleDelta = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("SampleEntry{sampleDelta=");
         var1.append(this.sampleDelta);
         var1.append(", subsampleCount=");
         var1.append(this.subsampleEntries.size());
         var1.append(", subsampleEntries=");
         var1.append(this.subsampleEntries);
         var1.append('}');
         return var1.toString();
      }

      public static class SubsampleEntry {
         private int discardable;
         private long reserved;
         private int subsamplePriority;
         private long subsampleSize;

         public int getDiscardable() {
            return this.discardable;
         }

         public long getReserved() {
            return this.reserved;
         }

         public int getSubsamplePriority() {
            return this.subsamplePriority;
         }

         public long getSubsampleSize() {
            return this.subsampleSize;
         }

         public void setDiscardable(int var1) {
            this.discardable = var1;
         }

         public void setReserved(long var1) {
            this.reserved = var1;
         }

         public void setSubsamplePriority(int var1) {
            this.subsamplePriority = var1;
         }

         public void setSubsampleSize(long var1) {
            this.subsampleSize = var1;
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder("SubsampleEntry{subsampleSize=");
            var1.append(this.subsampleSize);
            var1.append(", subsamplePriority=");
            var1.append(this.subsamplePriority);
            var1.append(", discardable=");
            var1.append(this.discardable);
            var1.append(", reserved=");
            var1.append(this.reserved);
            var1.append('}');
            return var1.toString();
         }
      }
   }
}
