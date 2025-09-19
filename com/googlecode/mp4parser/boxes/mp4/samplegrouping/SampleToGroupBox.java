package com.googlecode.mp4parser.boxes.mp4.samplegrouping;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class SampleToGroupBox extends AbstractFullBox {
   public static final String TYPE = "sbgp";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   List<Entry> entries = new LinkedList();
   private String groupingType;
   private String groupingTypeParameter;

   static {
      ajc$preClinit();
   }

   public SampleToGroupBox() {
      super("sbgp");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("SampleToGroupBox.java", SampleToGroupBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getGroupingType", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleToGroupBox", "", "", "", "java.lang.String"), 150);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setGroupingType", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleToGroupBox", "java.lang.String", "groupingType", "", "void"), 154);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getGroupingTypeParameter", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleToGroupBox", "", "", "", "java.lang.String"), 158);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setGroupingTypeParameter", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleToGroupBox", "java.lang.String", "groupingTypeParameter", "", "void"), 162);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntries", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleToGroupBox", "", "", "", "java.util.List"), 166);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEntries", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleToGroupBox", "java.util.List", "entries", "", "void"), 170);
   }

   protected void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.groupingType = IsoTypeReader.read4cc(var1);
      if (this.getVersion() == 1) {
         this.groupingTypeParameter = IsoTypeReader.read4cc(var1);
      }

      for(long var2 = IsoTypeReader.readUInt32(var1); var2 > 0L; --var2) {
         this.entries.add(new Entry((long)CastUtils.l2i(IsoTypeReader.readUInt32(var1)), CastUtils.l2i(IsoTypeReader.readUInt32(var1))));
      }

   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      var1.put(this.groupingType.getBytes());
      if (this.getVersion() == 1) {
         var1.put(this.groupingTypeParameter.getBytes());
      }

      IsoTypeWriter.writeUInt32(var1, (long)this.entries.size());
      Iterator var3 = this.entries.iterator();

      while(var3.hasNext()) {
         Entry var2 = (Entry)var3.next();
         IsoTypeWriter.writeUInt32(var1, var2.getSampleCount());
         IsoTypeWriter.writeUInt32(var1, (long)var2.getGroupDescriptionIndex());
      }

   }

   protected long getContentSize() {
      int var1;
      if (this.getVersion() == 1) {
         var1 = this.entries.size() * 8 + 16;
      } else {
         var1 = this.entries.size() * 8 + 12;
      }

      return (long)var1;
   }

   public List<Entry> getEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.entries;
   }

   public String getGroupingType() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.groupingType;
   }

   public String getGroupingTypeParameter() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.groupingTypeParameter;
   }

   public void setEntries(List<Entry> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.entries = var1;
   }

   public void setGroupingType(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.groupingType = var1;
   }

   public void setGroupingTypeParameter(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.groupingTypeParameter = var1;
   }

   public static class Entry {
      private int groupDescriptionIndex;
      private long sampleCount;

      public Entry(long var1, int var3) {
         this.sampleCount = var1;
         this.groupDescriptionIndex = var3;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Entry var2 = (Entry)var1;
            if (this.groupDescriptionIndex != var2.groupDescriptionIndex) {
               return false;
            } else {
               return this.sampleCount == var2.sampleCount;
            }
         } else {
            return false;
         }
      }

      public int getGroupDescriptionIndex() {
         return this.groupDescriptionIndex;
      }

      public long getSampleCount() {
         return this.sampleCount;
      }

      public int hashCode() {
         long var1 = this.sampleCount;
         return (int)(var1 ^ var1 >>> 32) * 31 + this.groupDescriptionIndex;
      }

      public void setGroupDescriptionIndex(int var1) {
         this.groupDescriptionIndex = var1;
      }

      public void setSampleCount(long var1) {
         this.sampleCount = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("Entry{sampleCount=");
         var1.append(this.sampleCount);
         var1.append(", groupDescriptionIndex=");
         var1.append(this.groupDescriptionIndex);
         var1.append('}');
         return var1.toString();
      }
   }
}
